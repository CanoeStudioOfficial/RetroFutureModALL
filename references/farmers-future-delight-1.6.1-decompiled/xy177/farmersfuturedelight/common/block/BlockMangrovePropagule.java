/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockBush
 *  net.minecraft.block.IGrowable
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.properties.PropertyInteger
 *  net.minecraft.block.state.BlockStateContainer
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.Explosion
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.property.ExtendedBlockState
 *  net.minecraftforge.event.terraingen.TerrainGen
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.IGrowable;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Explosion;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.event.terraingen.TerrainGen;
import xy177.farmersfuturedelight.api.IWaterloggableBlock;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.worldgen.FFDLushCaveBlockProvider;
import xy177.farmersfuturedelight.common.worldgen.WorldGenMangroveTree;

public final class BlockMangrovePropagule
extends BlockBush
implements IGrowable,
IWaterloggableBlock {
    public static final PropertyInteger DEVELOPMENT = PropertyInteger.func_177719_a((String)"development", (int)0, (int)6);
    public static final PropertyBool WATERLOGGED = PropertyBool.func_177716_a((String)"waterlogged");
    public static final int MATURE_HANGING = 4;
    private static final int PLANTED = 5;
    private static final int READY = 6;
    private static final double[] MIN_Y = new double[]{0.8125, 0.625, 0.4375, 0.1875, 0.0};
    private static final AxisAlignedBB[] SHAPES = new AxisAlignedBB[MIN_Y.length];

    public BlockMangrovePropagule() {
        this.setRegistryName("farmers_future_delight", "mangrove_propagule");
        this.func_149663_c("farmers_future_delight.mangrove_propagule");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.0f);
        this.func_149672_a(SoundType.field_185850_c);
        this.func_149675_a(true);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)DEVELOPMENT, (Comparable)Integer.valueOf(5)).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(false)));
    }

    protected BlockStateContainer func_180661_e() {
        return new ExtendedBlockState((Block)this, new IProperty[]{DEVELOPMENT, WATERLOGGED}, WaterloggedBlockApi.extendedProperties());
    }

    public IBlockState getExtendedState(IBlockState state, IBlockAccess world, BlockPos pos) {
        return WaterloggedBlockApi.getExtendedState(state, world, pos);
    }

    public int func_176201_c(IBlockState state) {
        return (Integer)state.func_177229_b((IProperty)DEVELOPMENT) << 1 | ((Boolean)state.func_177229_b((IProperty)WATERLOGGED) != false ? 1 : 0);
    }

    public IBlockState func_176203_a(int meta) {
        return this.func_176223_P().func_177226_a((IProperty)DEVELOPMENT, (Comparable)Integer.valueOf(Math.min(6, meta >>> 1 & 7))).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf((meta & 1) != 0));
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return SHAPES[Math.min(4, (Integer)state.func_177229_b((IProperty)DEVELOPMENT))];
    }

    protected boolean func_185514_i(IBlockState state) {
        Block block = state.func_177230_c();
        return super.func_185514_i(state) || block == Blocks.field_150435_aG || block == FFDBlocks.MUD || block == FFDBlocks.MUDDY_MANGROVE_ROOTS || block == Blocks.field_150391_bh || FFDLushCaveBlockProvider.get().isMossBlock(state) || FFDLushCaveBlockProvider.get().isRootedDirt(state);
    }

    public boolean func_180671_f(World world, BlockPos pos, IBlockState state) {
        if (state.func_177230_c() == this && (Integer)state.func_177229_b((IProperty)DEVELOPMENT) <= 4) {
            return world.func_180495_p(pos.func_177984_a()).func_177230_c() == FFDBlocks.MANGROVE_LEAVES;
        }
        return this.func_185514_i(world.func_180495_p(pos.func_177977_b())) || super.func_180671_f(world, pos, state);
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        return this.func_180671_f(world, pos, this.func_176223_P()) && (super.func_176196_c(world, pos) || WaterloggedBlockApi.isWaterSource((IBlockAccess)world, pos));
    }

    public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
        return this.func_176223_P().func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(WaterloggedBlockApi.isWaterSource((IBlockAccess)world, pos)));
    }

    public IBlockState hanging(int age, boolean waterlogged) {
        return this.func_176223_P().func_177226_a((IProperty)DEVELOPMENT, (Comparable)Integer.valueOf(age)).func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(waterlogged));
    }

    protected void func_176475_e(World world, BlockPos pos, IBlockState state) {
        if (!world.field_72995_K && !this.func_180671_f(world, pos, state)) {
            this.func_176226_b(world, pos, state, 0);
            WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
        }
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        super.func_176213_c(world, pos, state);
        WaterloggedBlockApi.onBlockAdded(world, pos, (Block)this);
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block block, BlockPos source) {
        super.func_189540_a(state, world, pos, block, source);
        WaterloggedBlockApi.onNeighborChanged(world, pos, (Block)this);
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        super.func_180650_b(world, pos, state, random);
        if (world.field_72995_K || world.func_180495_p(pos).func_177230_c() != this) {
            return;
        }
        WaterloggedBlockApi.updateTick(world, pos, state);
        if ((Integer)state.func_177229_b((IProperty)DEVELOPMENT) < 4 || (Integer)state.func_177229_b((IProperty)DEVELOPMENT) >= 5 && random.nextInt(7) == 0) {
            this.func_176474_b(world, random, pos, state);
        }
    }

    public boolean func_176473_a(World world, BlockPos pos, IBlockState state, boolean client) {
        return (Integer)state.func_177229_b((IProperty)DEVELOPMENT) != 4;
    }

    public boolean func_180670_a(World world, Random random, BlockPos pos, IBlockState state) {
        return (Integer)state.func_177229_b((IProperty)DEVELOPMENT) < 4 || random.nextFloat() < 0.45f;
    }

    public void func_176474_b(World world, Random random, BlockPos pos, IBlockState state) {
        int development = (Integer)state.func_177229_b((IProperty)DEVELOPMENT);
        if (development < 4 || development == 5) {
            world.func_180501_a(pos, state.func_177226_a((IProperty)DEVELOPMENT, (Comparable)Integer.valueOf(development + 1)), 2);
        } else if (development == 6 && TerrainGen.saplingGrowTree((World)world, (Random)random, (BlockPos)pos)) {
            WorldGenMangroveTree.generate(world, random, pos, random.nextInt(20) >= 3);
        }
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return (Integer)state.func_177229_b((IProperty)DEVELOPMENT) < 4 ? Items.field_190931_a : Item.func_150898_a((Block)this);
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
        return state.func_177226_a((IProperty)WATERLOGGED, (Comparable)Boolean.valueOf(waterlogged));
    }

    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT || this.isWaterloggedState(state) && layer == BlockRenderLayer.TRANSLUCENT;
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

    static {
        for (int age = 0; age < MIN_Y.length; ++age) {
            BlockMangrovePropagule.SHAPES[age] = new AxisAlignedBB(0.4375, MIN_Y[age], 0.4375, 0.5625, 1.0, 0.5625);
        }
    }
}

