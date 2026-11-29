package com.canoestudio.retrofuturetrailsandtales.block;

import java.util.Locale;
import java.util.Random;

import com.canoestudio.retrofuturetrailsandtales.TrailsBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.IGrowable;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public final class TrailsBambooBlock extends Block implements IGrowable {
    public static final PropertyInteger AGE = PropertyInteger.create("age", 0, 1);
    public static final PropertyInteger STAGE = PropertyInteger.create("stage", 0, 1);
    public static final PropertyEnum<Leaves> LEAVES =
            PropertyEnum.create("leaves", Leaves.class);
    private static final AxisAlignedBB SMALL =
            new AxisAlignedBB(0.3125D, 0.0D, 0.3125D,
                    0.6875D, 1.0D, 0.6875D);
    private static final AxisAlignedBB LARGE =
            new AxisAlignedBB(0.1875D, 0.0D, 0.1875D,
                    0.8125D, 1.0D, 0.8125D);
    private static final AxisAlignedBB COLLISION =
            new AxisAlignedBB(0.40625D, 0.0D, 0.40625D,
                    0.59375D, 1.0D, 0.59375D);

    public TrailsBambooBlock() {
        super(Material.WOOD);
        setSoundType(SoundType.PLANT);
        setHardness(1.0F);
        setLightOpacity(0);
        setTickRandomly(true);
        setDefaultState(blockState.getBaseState().withProperty(AGE, 0)
                .withProperty(LEAVES, Leaves.NONE).withProperty(STAGE, 0));
    }

    public static boolean supportsBamboo(IBlockState state) {
        Block block = state.getBlock();
        return block == TrailsBlocks.BAMBOO
                || block == TrailsBlocks.BAMBOO_SAPLING
                || block == Blocks.DIRT || block == Blocks.GRASS
                || block == Blocks.SAND || block == Blocks.GRAVEL
                || block == Blocks.MYCELIUM;
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new BlockStateContainer(this, AGE, LEAVES, STAGE);
    }

    @Override
    public IBlockState getStateFromMeta(int meta) {
        return getDefaultState().withProperty(AGE, meta & 1)
                .withProperty(LEAVES,
                        Leaves.values()[Math.min(meta >> 1 & 3, 2)])
                .withProperty(STAGE, meta >> 3 & 1);
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return state.getValue(AGE) | state.getValue(LEAVES).ordinal() << 1
                | state.getValue(STAGE) << 3;
    }

    @Override
    public IBlockState getStateForPlacement(World world, BlockPos pos,
                                            EnumFacing face, float hitX,
                                            float hitY, float hitZ, int meta,
                                            EntityLivingBase placer,
                                            EnumHand hand) {
        IBlockState below = world.getBlockState(pos.down());
        if (below.getBlock() == TrailsBlocks.BAMBOO) {
            return getDefaultState().withProperty(AGE,
                    below.getValue(AGE));
        }
        return getDefaultState();
    }

    @Override
    public boolean canPlaceBlockAt(World world, BlockPos pos) {
        return super.canPlaceBlockAt(world, pos)
                && supportsBamboo(world.getBlockState(pos.down()));
    }

    @Override
    public boolean canPlaceBlockOnSide(World world, BlockPos pos,
                                       EnumFacing side) {
        return canPlaceBlockAt(world, pos);
    }

    @Override
    public void neighborChanged(IBlockState state, World world, BlockPos pos,
                                Block neighbor, BlockPos fromPos) {
        if (!supportsBamboo(world.getBlockState(pos.down()))) {
            world.scheduleUpdate(pos, this, 1);
        }
    }

    @Override
    public void updateTick(World world, BlockPos pos, IBlockState state,
                           Random random) {
        if (!supportsBamboo(world.getBlockState(pos.down()))) {
            dropBlockAsItem(world, pos, state, 0);
            world.setBlockToAir(pos);
            return;
        }
        if (state.getValue(STAGE) == 0 && random.nextInt(3) == 0
                && world.isAirBlock(pos.up())) {
            int height = count(world, pos, EnumFacing.DOWN) + 1;
            if (height < 16) {
                grow(world, pos, state, random, height);
            }
        }
    }

    private static int count(IBlockAccess world, BlockPos pos,
                             EnumFacing direction) {
        int height = 0;
        while (height < 16
                && world.getBlockState(pos.offset(direction, height + 1))
                        .getBlock() == TrailsBlocks.BAMBOO) {
            ++height;
        }
        return height;
    }

    private void grow(World world, BlockPos pos, IBlockState state,
                      Random random, int height) {
        IBlockState below = world.getBlockState(pos.down());
        Leaves leaves = Leaves.NONE;
        if (height >= 1) {
            leaves = below.getBlock() == this
                    && below.getValue(LEAVES) != Leaves.NONE
                            ? Leaves.LARGE : Leaves.SMALL;
        }
        world.setBlockState(pos.up(), getDefaultState()
                .withProperty(AGE, height > 1 ? 1 : state.getValue(AGE))
                .withProperty(LEAVES, leaves)
                .withProperty(STAGE, height >= 15 ? 1 : 0), 3);
    }

    @Override
    public boolean canGrow(World world, BlockPos pos, IBlockState state,
                           boolean client) {
        BlockPos top = pos.up(count(world, pos, EnumFacing.UP));
        return count(world, pos, EnumFacing.UP)
                + count(world, pos, EnumFacing.DOWN) + 1 < 16
                && world.isAirBlock(top.up());
    }

    @Override
    public boolean canUseBonemeal(World world, Random random, BlockPos pos,
                                  IBlockState state) {
        return true;
    }

    @Override
    public void grow(World world, Random random, BlockPos pos,
                     IBlockState state) {
        int above = count(world, pos, EnumFacing.UP);
        int height = above + count(world, pos, EnumFacing.DOWN) + 1;
        for (int amount = 1 + random.nextInt(2); amount > 0; --amount) {
            BlockPos top = pos.up(above);
            if (height >= 16 || !world.isAirBlock(top.up())) {
                return;
            }
            grow(world, top, world.getBlockState(top), random, height);
            ++above;
            ++height;
        }
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess world,
                                        BlockPos pos) {
        return state.getValue(LEAVES) == Leaves.LARGE ? LARGE : SMALL;
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(IBlockState state,
                                                  IBlockAccess world,
                                                  BlockPos pos) {
        return COLLISION;
    }

    @Override
    public Item getItemDropped(IBlockState state, Random random, int fortune) {
        return Item.getItemFromBlock(this);
    }

    @Override
    public ItemStack getItem(World world, BlockPos pos, IBlockState state) {
        return new ItemStack(this);
    }

    @Override
    public Block.EnumOffsetType getOffsetType() {
        return Block.EnumOffsetType.XZ;
    }

    @Override
    public BlockRenderLayer getRenderLayer() {
        return BlockRenderLayer.CUTOUT;
    }

    @Override
    public boolean isOpaqueCube(IBlockState state) {
        return false;
    }

    @Override
    public boolean isFullCube(IBlockState state) {
        return false;
    }

    public enum Leaves implements IStringSerializable {
        NONE,
        SMALL,
        LARGE;

        @Override
        public String getName() {
            return name().toLowerCase(Locale.ROOT);
        }
    }
}
