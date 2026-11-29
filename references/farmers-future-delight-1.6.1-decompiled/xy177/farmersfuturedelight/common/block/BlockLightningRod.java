/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockDirectional
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.Mirror
 *  net.minecraft.util.Rotation
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.Explosion
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.property.ExtendedBlockState
 */
package xy177.farmersfuturedelight.common.block;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.WeakHashMap;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirectional;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.property.ExtendedBlockState;
import xy177.farmersfuturedelight.api.IWaterloggableBlock;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.block.CopperWeathering;
import xy177.farmersfuturedelight.common.block.IWeatheringCopper;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockLightningRod
extends BlockDirectional
implements IWeatheringCopper,
IWaterloggableBlock {
    public static final PropertyBool POWERED = PropertyBool.func_177716_a((String)"powered");
    private static final AxisAlignedBB SHAPE_X = new AxisAlignedBB(0.0, 0.375, 0.375, 1.0, 0.625, 0.625);
    private static final AxisAlignedBB SHAPE_Y = new AxisAlignedBB(0.375, 0.0, 0.375, 0.625, 1.0, 0.625);
    private static final AxisAlignedBB SHAPE_Z = new AxisAlignedBB(0.375, 0.375, 0.0, 0.625, 0.625, 1.0);
    private static final Map<World, Map<Long, Long>> POWER_EXPIRY = new WeakHashMap<World, Map<Long, Long>>();
    private final CopperWeathering.WeatherState weatherState;
    private final boolean waxed;
    private final boolean waterlogged;

    public BlockLightningRod(String name, CopperWeathering.WeatherState weatherState, boolean waxed) {
        this(name, weatherState, waxed, false);
    }

    public BlockLightningRod(String name, CopperWeathering.WeatherState weatherState, boolean waxed, boolean waterlogged) {
        super(Material.field_151573_f);
        this.weatherState = weatherState;
        this.waxed = waxed;
        this.waterlogged = waterlogged;
        this.setRegistryName("farmers_future_delight", waterlogged ? name + "_waterlogged" : name);
        this.func_149663_c("farmers_future_delight." + name);
        if (!waterlogged) {
            this.func_149647_a(FFDCreativeTab.INSTANCE);
        }
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)field_176387_N, (Comparable)EnumFacing.UP).func_177226_a((IProperty)POWERED, (Comparable)Boolean.valueOf(false)));
        this.func_149711_c(3.0f);
        this.func_149752_b(2.0f);
        this.func_149672_a(FFDSounds.COPPER);
        this.setHarvestLevel("pickaxe", 1);
        this.func_149675_a(!waxed && weatherState != CopperWeathering.WeatherState.OXIDIZED);
    }

    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
        IBlockState state = this.func_176223_P().func_177226_a((IProperty)field_176387_N, (Comparable)facing).func_177226_a((IProperty)POWERED, (Comparable)Boolean.valueOf(false));
        return this.setWaterloggedState(state, WaterloggedBlockApi.containsWater((IBlockAccess)world, pos));
    }

    public void onLightningStrike(World world, BlockPos pos, IBlockState state) {
        if (world.field_72995_K) {
            return;
        }
        IBlockState powered = state.func_177226_a((IProperty)POWERED, (Comparable)Boolean.valueOf(true));
        world.func_180501_a(pos, powered, 3);
        this.updateNeighbors(world, pos, powered);
        BlockLightningRod.rememberPowerExpiry(world, pos, world.func_82737_E() + 8L);
        world.func_175684_a(pos, powered.func_177230_c(), 8);
        BlockLightningRod.spawnSparks(world, pos, powered, 8);
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        IBlockState current;
        if (!world.field_72995_K && ((Boolean)state.func_177229_b((IProperty)POWERED)).booleanValue()) {
            long remaining = BlockLightningRod.getPowerExpiry(world, pos) - world.func_82737_E();
            if (remaining > 0L) {
                world.func_175684_a(pos, (Block)this, (int)Math.min(Integer.MAX_VALUE, remaining));
            } else {
                IBlockState unpowered = state.func_177226_a((IProperty)POWERED, (Comparable)Boolean.valueOf(false));
                world.func_180501_a(pos, unpowered, 3);
                this.updateNeighbors(world, pos, unpowered);
                BlockLightningRod.clearPowerExpiry(world, pos);
            }
        }
        if ((current = world.func_180495_p(pos)).func_177230_c() == this && this.isWaterloggedState(current)) {
            WaterloggedBlockApi.updateTick(world, pos, current);
        }
    }

    public void func_180645_a(World world, BlockPos pos, IBlockState state, Random random) {
        CopperWeathering.tryWeather(world, pos, state, random);
    }

    public void func_180655_c(IBlockState state, World world, BlockPos pos, Random random) {
        if (!world.func_72911_I() || (long)random.nextInt(200) > world.func_82737_E() % 200L || pos.func_177956_o() != world.func_189649_b(pos.func_177958_n(), pos.func_177952_p()) - 1) {
            return;
        }
        BlockLightningRod.spawnSparks(world, pos, state, 1 + random.nextInt(2));
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        if (((Boolean)state.func_177229_b((IProperty)POWERED)).booleanValue() && !world.func_184145_b(pos, (Block)this)) {
            if (BlockLightningRod.getPowerExpiry(world, pos) <= world.func_82737_E()) {
                BlockLightningRod.rememberPowerExpiry(world, pos, world.func_82737_E() + 8L);
            }
            world.func_175684_a(pos, (Block)this, 8);
        }
        WaterloggedBlockApi.onBlockAdded(world, pos, (Block)this);
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
        WaterloggedBlockApi.onNeighborChanged(world, pos, (Block)this);
    }

    public void func_180663_b(World world, BlockPos pos, IBlockState state) {
        if (((Boolean)state.func_177229_b((IProperty)POWERED)).booleanValue()) {
            this.updateNeighbors(world, pos, state);
        }
        super.func_180663_b(world, pos, state);
    }

    private void updateNeighbors(World world, BlockPos pos, IBlockState state) {
        EnumFacing behind = ((EnumFacing)state.func_177229_b((IProperty)field_176387_N)).func_176734_d();
        world.func_175685_c(pos.func_177972_a(behind), (Block)this, false);
    }

    private static void rememberPowerExpiry(World world, BlockPos pos, long tick) {
        Map<Long, Long> positions = POWER_EXPIRY.get(world);
        if (positions == null) {
            positions = new HashMap<Long, Long>();
            POWER_EXPIRY.put(world, positions);
        }
        positions.put(pos.func_177986_g(), tick);
    }

    private static long getPowerExpiry(World world, BlockPos pos) {
        Map<Long, Long> positions = POWER_EXPIRY.get(world);
        Long tick = positions == null ? null : positions.get(pos.func_177986_g());
        return tick == null ? Long.MIN_VALUE : tick;
    }

    private static void clearPowerExpiry(World world, BlockPos pos) {
        Map<Long, Long> positions = POWER_EXPIRY.get(world);
        if (positions != null) {
            positions.remove(pos.func_177986_g());
            if (positions.isEmpty()) {
                POWER_EXPIRY.remove(world);
            }
        }
    }

    private static void spawnSparks(World world, BlockPos pos, IBlockState state, int count) {
        EnumFacing.Axis axis = ((EnumFacing)state.func_177229_b((IProperty)field_176387_N)).func_176740_k();
        Random random = world.field_73012_v;
        for (int i = 0; i < count; ++i) {
            double x = (double)pos.func_177958_n() + 0.5 + (axis == EnumFacing.Axis.X ? random.nextDouble() - 0.5 : (random.nextDouble() - 0.5) * 0.25);
            double y = (double)pos.func_177956_o() + 0.5 + (axis == EnumFacing.Axis.Y ? random.nextDouble() - 0.5 : (random.nextDouble() - 0.5) * 0.25);
            double z = (double)pos.func_177952_p() + 0.5 + (axis == EnumFacing.Axis.Z ? random.nextDouble() - 0.5 : (random.nextDouble() - 0.5) * 0.25);
            world.func_175688_a(EnumParticleTypes.FIREWORKS_SPARK, x, y, z, 0.0, 0.0, 0.0, new int[0]);
        }
    }

    public int func_180656_a(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side) {
        return (Boolean)state.func_177229_b((IProperty)POWERED) != false ? 15 : 0;
    }

    public int func_176211_b(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side) {
        return (Boolean)state.func_177229_b((IProperty)POWERED) != false && state.func_177229_b((IProperty)field_176387_N) == side ? 15 : 0;
    }

    public boolean func_149744_f(IBlockState state) {
        return true;
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
        switch (((EnumFacing)state.func_177229_b((IProperty)field_176387_N)).func_176740_k()) {
            case X: {
                return SHAPE_X;
            }
            case Z: {
                return SHAPE_Z;
            }
        }
        return SHAPE_Y;
    }

    public boolean func_149662_c(IBlockState state) {
        return false;
    }

    public boolean func_149686_d(IBlockState state) {
        return false;
    }

    public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }

    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }

    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT || this.isWaterloggedState(state) && layer == BlockRenderLayer.TRANSLUCENT;
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return Item.func_150898_a((Block)this.dryVariant());
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        Item item = this.func_180660_a(state, world.field_73012_v, 0);
        return item == null ? ItemStack.field_190927_a : new ItemStack(item);
    }

    public IBlockState func_176203_a(int meta) {
        EnumFacing facing = EnumFacing.func_82600_a((int)(meta & 7));
        return this.func_176223_P().func_177226_a((IProperty)field_176387_N, (Comparable)facing).func_177226_a((IProperty)POWERED, (Comparable)Boolean.valueOf((meta & 8) != 0));
    }

    public int func_176201_c(IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)field_176387_N)).func_176745_a() | ((Boolean)state.func_177229_b((IProperty)POWERED) != false ? 8 : 0);
    }

    public IBlockState func_185499_a(IBlockState state, Rotation rotation) {
        return state.func_177226_a((IProperty)field_176387_N, (Comparable)rotation.func_185831_a((EnumFacing)state.func_177229_b((IProperty)field_176387_N)));
    }

    public IBlockState func_185471_a(IBlockState state, Mirror mirror) {
        return state.func_185907_a(mirror.func_185800_a((EnumFacing)state.func_177229_b((IProperty)field_176387_N)));
    }

    protected BlockStateContainer func_180661_e() {
        return new ExtendedBlockState((Block)this, new IProperty[]{field_176387_N, POWERED}, WaterloggedBlockApi.extendedProperties());
    }

    public IBlockState getExtendedState(IBlockState state, IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.getExtendedState(state, world, pos);
    }

    public Material func_149688_o(IBlockState state) {
        return this.isWaterloggedState(state) ? Material.field_151586_h : super.func_149688_o(state);
    }

    @Override
    public boolean isWaterloggedState(IBlockState state) {
        return state.func_177230_c() == this && this.waterlogged;
    }

    @Override
    public IBlockState setWaterloggedState(IBlockState state, boolean waterlogged) {
        BlockLightningRod target = this.variant(waterlogged);
        return target.func_176223_P().func_177226_a((IProperty)field_176387_N, state.func_177229_b((IProperty)field_176387_N)).func_177226_a((IProperty)POWERED, state.func_177229_b((IProperty)POWERED));
    }

    private BlockLightningRod dryVariant() {
        return this.variant(false);
    }

    private BlockLightningRod variant(boolean waterlogged) {
        int index = this.weatherState.ordinal();
        if (this.waxed) {
            return waterlogged ? FFDBlocks.WAXED_LIGHTNING_RODS_WATERLOGGED[index] : FFDBlocks.WAXED_LIGHTNING_RODS[index];
        }
        return waterlogged ? FFDBlocks.LIGHTNING_RODS_WATERLOGGED[index] : FFDBlocks.LIGHTNING_RODS[index];
    }

    public boolean removedByPlayer(IBlockState state, World world, BlockPos pos, EntityPlayer player, boolean willHarvest) {
        this.func_176208_a(world, pos, state, player);
        return WaterloggedBlockApi.restoreFluid(world, pos, state, world.field_72995_K ? 11 : 3);
    }

    public void onBlockExploded(World world, BlockPos pos, Explosion explosion) {
        IBlockState state = world.func_180495_p(pos);
        this.func_176226_b(world, pos, state, 0);
        WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
        this.func_180652_a(world, pos, explosion);
    }

    public Vec3d func_176197_a(World world, BlockPos pos, Entity entity, Vec3d motion) {
        return WaterloggedBlockApi.modifyAcceleration(world, pos, entity, motion);
    }

    @Override
    public CopperWeathering.WeatherState getWeatherState() {
        return this.weatherState;
    }

    @Override
    public boolean isWaxed() {
        return this.waxed;
    }
}

