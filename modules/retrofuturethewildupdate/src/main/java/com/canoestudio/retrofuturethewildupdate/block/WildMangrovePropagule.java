package com.canoestudio.retrofuturethewildupdate.block;

import java.util.Random;

import com.canoestudio.retrofuturecore.api.IWaterloggableBlock;
import com.canoestudio.retrofuturecore.api.WaterloggedBlockApi;
import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import com.canoestudio.retrofuturecore.common.worldgen.RFCLushCaveBlockProvider;
import com.canoestudio.retrofuturethewildupdate.WildBlocks;
import com.canoestudio.retrofuturethewildupdate.worldgen.WildMangroveTree;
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
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.event.terraingen.TerrainGen;

public final class WildMangrovePropagule extends BlockBush
        implements IGrowable, IWaterloggableBlock {
    public static final PropertyInteger DEVELOPMENT =
            PropertyInteger.create("development", 0, 6);
    public static final PropertyBool WATERLOGGED =
            PropertyBool.create("waterlogged");
    public static final int MATURE_HANGING = 4;
    private static final double[] MIN_Y =
            {0.8125D, 0.625D, 0.4375D, 0.1875D, 0.0D};
    private static final AxisAlignedBB[] SHAPES =
            new AxisAlignedBB[MIN_Y.length];

    static {
        for (int age = 0; age < MIN_Y.length; age++) {
            SHAPES[age] = new AxisAlignedBB(0.4375D, MIN_Y[age], 0.4375D,
                    0.5625D, 1.0D, 0.5625D);
        }
    }

    public WildMangrovePropagule() {
        super(Material.PLANTS);
        setSoundType(SoundType.PLANT);
        setTickRandomly(true);
        setDefaultState(blockState.getBaseState()
                .withProperty(DEVELOPMENT, 5)
                .withProperty(WATERLOGGED, false));
    }

    public static IBlockState hanging(int age, boolean waterlogged) {
        return WildBlocks.MANGROVE_PROPAGULE.getDefaultState()
                .withProperty(DEVELOPMENT, age)
                .withProperty(WATERLOGGED, waterlogged);
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new ExtendedBlockState(this,
                new IProperty<?>[] {DEVELOPMENT, WATERLOGGED},
                WaterloggedBlockApi.extendedProperties());
    }

    @Override
    public IBlockState getExtendedState(IBlockState state, IBlockAccess world,
                                        BlockPos pos) {
        return WaterloggedBlockApi.getExtendedState(state, world, pos);
    }

    @Override
    public IBlockState getStateFromMeta(int meta) {
        return getDefaultState()
                .withProperty(DEVELOPMENT, Math.min(6, meta >>> 1 & 7))
                .withProperty(WATERLOGGED, (meta & 1) != 0);
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return state.getValue(DEVELOPMENT) << 1
                | (state.getValue(WATERLOGGED) ? 1 : 0);
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state,
                                        IBlockAccess world, BlockPos pos) {
        return SHAPES[Math.min(MATURE_HANGING,
                state.getValue(DEVELOPMENT))];
    }

    @Override
    protected boolean canSustainBush(IBlockState state) {
        Block block = state.getBlock();
        return super.canSustainBush(state)
                || block == Blocks.GRASS || block == Blocks.DIRT
                || block == WildBlocks.MUD
                || block == WildBlocks.MUDDY_MANGROVE_ROOTS
                || block == Blocks.GRAVEL
                || block == RFCBlocks.ROOTED_DIRT
                || RFCLushCaveBlockProvider.get().isMossBlock(state)
                || RFCLushCaveBlockProvider.get().isRootedDirt(state);
    }

    @Override
    public boolean canBlockStay(World world, BlockPos pos, IBlockState state) {
        if (state.getBlock() == this
                && state.getValue(DEVELOPMENT) <= MATURE_HANGING) {
            return world.getBlockState(pos.up()).getBlock()
                    == WildBlocks.MANGROVE_LEAVES;
        }
        return canSustainBush(world.getBlockState(pos.down()))
                || super.canBlockStay(world, pos, state);
    }

    @Override
    public boolean canPlaceBlockAt(World world, BlockPos pos) {
        return canBlockStay(world, pos, getDefaultState())
                && (super.canPlaceBlockAt(world, pos)
                || WaterloggedBlockApi.isWaterSource(world, pos));
    }

    @Override
    public IBlockState getStateForPlacement(World world, BlockPos pos,
                                            EnumFacing face, float hitX,
                                            float hitY, float hitZ, int meta,
                                            EntityLivingBase placer,
                                            EnumHand hand) {
        return getDefaultState().withProperty(WATERLOGGED,
                WaterloggedBlockApi.isWaterSource(world, pos));
    }

    @Override
    public void onBlockAdded(World world, BlockPos pos, IBlockState state) {
        super.onBlockAdded(world, pos, state);
        WaterloggedBlockApi.onBlockAdded(world, pos, this);
    }

    @Override
    public void neighborChanged(IBlockState state, World world, BlockPos pos,
                                Block block, BlockPos fromPos) {
        super.neighborChanged(state, world, pos, block, fromPos);
        WaterloggedBlockApi.onNeighborChanged(world, pos, this);
    }

    @Override
    public void updateTick(World world, BlockPos pos, IBlockState state,
                           Random random) {
        super.updateTick(world, pos, state, random);
        if (world.isRemote || world.getBlockState(pos).getBlock() != this) {
            return;
        }
        WaterloggedBlockApi.updateTick(world, pos, state);
        int development = state.getValue(DEVELOPMENT);
        if (development < MATURE_HANGING
                || development >= 5 && random.nextInt(7) == 0) {
            grow(world, random, pos, state);
        }
    }

    @Override
    public boolean canGrow(World world, BlockPos pos, IBlockState state,
                           boolean client) {
        return state.getValue(DEVELOPMENT) != MATURE_HANGING;
    }

    @Override
    public boolean canUseBonemeal(World world, Random random, BlockPos pos,
                                  IBlockState state) {
        return state.getValue(DEVELOPMENT) < MATURE_HANGING
                || random.nextFloat() < 0.45F;
    }

    @Override
    public void grow(World world, Random random, BlockPos pos,
                     IBlockState state) {
        int development = state.getValue(DEVELOPMENT);
        if (development < MATURE_HANGING || development == 5) {
            world.setBlockState(pos, state.withProperty(DEVELOPMENT,
                    development + 1), 2);
        } else if (development == 6
                && TerrainGen.saplingGrowTree(world, random, pos)) {
            WildMangroveTree.generate(world, random, pos,
                    random.nextInt(20) >= 3);
        }
    }

    @Override
    public Item getItemDropped(IBlockState state, Random random, int fortune) {
        return state.getValue(DEVELOPMENT) < MATURE_HANGING
                ? Item.getItemFromBlock(Blocks.AIR)
                : Item.getItemFromBlock(this);
    }

    @Override
    public Material getMaterial(IBlockState state) {
        return isWaterloggedState(state)
                ? Material.WATER : super.getMaterial(state);
    }

    @Override
    public boolean isWaterloggedState(IBlockState state) {
        return state.getBlock() == this && state.getValue(WATERLOGGED);
    }

    @Override
    public IBlockState setWaterloggedState(IBlockState state,
                                           boolean waterlogged) {
        return state.withProperty(WATERLOGGED, waterlogged);
    }

    @Override
    public BlockRenderLayer getRenderLayer() {
        return BlockRenderLayer.CUTOUT;
    }

    @Override
    public boolean canRenderInLayer(IBlockState state, BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT
                || isWaterloggedState(state)
                && layer == BlockRenderLayer.TRANSLUCENT;
    }

    @Override
    public boolean removedByPlayer(IBlockState state, World world,
                                   BlockPos pos, EntityPlayer player,
                                   boolean willHarvest) {
        onBlockHarvested(world, pos, state, player);
        return WaterloggedBlockApi.restoreFluid(world, pos, state,
                world.isRemote ? 11 : 3);
    }

    @Override
    public void onBlockExploded(World world, BlockPos pos,
                                net.minecraft.world.Explosion explosion) {
        IBlockState state = world.getBlockState(pos);
        dropBlockAsItem(world, pos, state, 0);
        WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
        onExplosionDestroy(world, pos, explosion);
    }

    @Override
    public Vec3d modifyAcceleration(World world, BlockPos pos, Entity entity,
                                    Vec3d motion) {
        return WaterloggedBlockApi.modifyAcceleration(world, pos, entity,
                motion);
    }
}
