/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.properties.PropertyInteger
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.Explosion
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.property.ExtendedBlockState
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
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
import xy177.farmersfuturedelight.common.block.BlockAbstractCandle;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockCandle
extends BlockAbstractCandle
implements IWaterloggableBlock {
    public static final PropertyInteger CANDLES = PropertyInteger.func_177719_a((String)"candles", (int)1, (int)4);
    public static final PropertyBool WATERLOGGED = PropertyBool.func_177716_a((String)"waterlogged");
    private static final AxisAlignedBB[] SHAPES = new AxisAlignedBB[]{new AxisAlignedBB(0.4375, 0.0, 0.4375, 0.5625, 0.375, 0.5625), new AxisAlignedBB(0.3125, 0.0, 0.375, 0.6875, 0.375, 0.5625), new AxisAlignedBB(0.3125, 0.0, 0.375, 0.625, 0.375, 0.6875), new AxisAlignedBB(0.3125, 0.0, 0.3125, 0.6875, 0.375, 0.625)};
    private static final Vec3d[][] PARTICLE_OFFSETS = new Vec3d[][]{{BlockCandle.vec(8.0, 8.0, 8.0)}, {BlockCandle.vec(6.0, 7.0, 8.0), BlockCandle.vec(10.0, 8.0, 7.0)}, {BlockCandle.vec(8.0, 5.0, 10.0), BlockCandle.vec(6.0, 7.0, 8.0), BlockCandle.vec(9.0, 8.0, 7.0)}, {BlockCandle.vec(7.0, 5.0, 9.0), BlockCandle.vec(10.0, 7.0, 9.0), BlockCandle.vec(6.0, 7.0, 6.0), BlockCandle.vec(9.0, 8.0, 6.0)}};

    public BlockCandle(String name) {
        super(Material.field_151594_q);
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.1f);
        this.func_149672_a(FFDSounds.CANDLE);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)CANDLES, (Comparable)Integer.valueOf(1)).func_177226_a((IProperty)LIT, (Comparable)Boolean.valueOf(false)).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(false)));
    }

    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
        return this.func_176223_P().func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(WaterloggedBlockApi.containsWater((IBlockAccess)world, pos)));
    }

    public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        return this.handleLightingInteraction(world, pos, state, player, hand);
    }

    @Override
    public boolean canLight(IBlockState state) {
        return super.canLight(state) && (Boolean)state.func_177229_b((IProperty)WATERLOGGED) == false;
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        return FFDItems.isCandleEnabled() && BlockCandle.canStay(world, pos);
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
        if (!world.field_72995_K && !BlockCandle.canStay(world, pos)) {
            this.func_176226_b(world, pos, state, 0);
            WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
        } else {
            WaterloggedBlockApi.onNeighborChanged(world, pos, this);
        }
    }

    private static boolean canStay(World world, BlockPos pos) {
        IBlockState below = world.func_180495_p(pos.func_177977_b());
        return below.isSideSolid((IBlockAccess)world, pos.func_177977_b(), EnumFacing.UP) || below.func_177230_c().canPlaceTorchOnTop(below, (IBlockAccess)world, pos.func_177977_b());
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
        return SHAPES[(Integer)state.func_177229_b((IProperty)CANDLES) - 1];
    }

    public AxisAlignedBB func_180646_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return this.func_185496_a(state, world, pos);
    }

    @Override
    protected Vec3d[] getParticleOffsets(IBlockState state) {
        return PARTICLE_OFFSETS[(Integer)state.func_177229_b((IProperty)CANDLES) - 1];
    }

    @Override
    protected int getCandleCount(IBlockState state) {
        return (Integer)state.func_177229_b((IProperty)CANDLES);
    }

    public Item func_180660_a(IBlockState state, Random rand, int fortune) {
        return FFDItems.isCandleEnabled() ? Item.func_150898_a((Block)this) : Items.field_190931_a;
    }

    public int quantityDropped(IBlockState state, int fortune, Random random) {
        return FFDItems.isCandleEnabled() ? (Integer)state.func_177229_b((IProperty)CANDLES) : 0;
    }

    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
        Item item = Item.func_150898_a((Block)this);
        if (FFDItems.isCandleEnabled() && item != Items.field_190931_a) {
            drops.add((Object)new ItemStack(item, ((Integer)state.func_177229_b((IProperty)CANDLES)).intValue()));
        }
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        return new ItemStack(Item.func_150898_a((Block)this));
    }

    public int func_176201_c(IBlockState state) {
        return (Integer)state.func_177229_b((IProperty)CANDLES) - 1 | ((Boolean)state.func_177229_b((IProperty)LIT) != false ? 4 : 0) | ((Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false ? 8 : 0);
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)CANDLES, (Comparable)Integer.valueOf((meta & 3) + 1)).func_177226_a((IProperty)LIT, (Comparable)Boolean.valueOf((meta & 4) != 0)).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf((meta & 8) != 0));
    }

    protected BlockStateContainer func_180661_e() {
        return new ExtendedBlockState((Block)this, new IProperty[]{CANDLES, LIT, WATERLOGGED}, WaterloggedBlockApi.extendedProperties());
    }

    public IBlockState getExtendedState(IBlockState state, IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.getExtendedState(state, world, pos);
    }

    public Material func_149688_o(IBlockState state) {
        return this.isWaterloggedState(state) ? Material.field_151586_h : super.func_149688_o(state);
    }

    @Override
    public boolean isWaterloggedState(IBlockState state) {
        return state.func_177230_c() == this && (Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false;
    }

    @Override
    public IBlockState setWaterloggedState(IBlockState state, boolean waterlogged) {
        return state.func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(waterlogged)).func_177226_a((IProperty)LIT, (Comparable)(waterlogged ? Boolean.valueOf(false) : (Boolean)state.func_177229_b((IProperty)LIT)));
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        super.func_176213_c(world, pos, state);
        WaterloggedBlockApi.onBlockAdded(world, pos, this);
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        super.func_180650_b(world, pos, state, random);
        if (this.isWaterloggedState(state)) {
            WaterloggedBlockApi.updateTick(world, pos, state);
        }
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

    @Override
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }

    @Override
    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT || this.isWaterloggedState(state) && layer == BlockRenderLayer.TRANSLUCENT;
    }

    public boolean func_176225_a(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side) {
        if (this.isWaterloggedState(state) && WaterloggedBlockApi.containsWater(world, pos.func_177972_a(side))) {
            return false;
        }
        return super.func_176225_a(state, world, pos, side);
    }

    public Vec3d func_176197_a(World world, BlockPos pos, Entity entity, Vec3d motion) {
        return WaterloggedBlockApi.modifyAcceleration(world, pos, entity, motion);
    }

    private static Vec3d vec(double x, double y, double z) {
        return new Vec3d(x / 16.0, y / 16.0, z / 16.0);
    }
}

