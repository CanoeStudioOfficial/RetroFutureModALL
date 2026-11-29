package com.canoestudio.retrofuturetrailsandtales.block;

import java.util.Random;

import com.canoestudio.retrofuturetrailsandtales.TrailsItems;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCrops;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public final class TrailsPitcherCropBlock extends BlockCrops {
    public static final PropertyEnum<BlockDoublePlant.EnumBlockHalf> HALF =
            PropertyEnum.create("half", BlockDoublePlant.EnumBlockHalf.class);
    private static final PropertyInteger STAGE =
            PropertyInteger.create("age", 0, 4);

    public TrailsPitcherCropBlock() {
        setDefaultState(blockState.getBaseState().withProperty(STAGE, 0)
                .withProperty(HALF, BlockDoublePlant.EnumBlockHalf.LOWER));
    }

    @Override
    protected PropertyInteger getAgeProperty() {
        return STAGE;
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new BlockStateContainer(this, STAGE, HALF);
    }

    @Override
    public int getMaxAge() {
        return 4;
    }

    @Override
    public IBlockState getStateFromMeta(int meta) {
        return getDefaultState().withProperty(STAGE, Math.min(meta & 7, 4))
                .withProperty(HALF, (meta & 8) == 0
                        ? BlockDoublePlant.EnumBlockHalf.LOWER
                        : BlockDoublePlant.EnumBlockHalf.UPPER);
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return state.getValue(STAGE)
                | (state.getValue(HALF) == BlockDoublePlant.EnumBlockHalf.UPPER
                        ? 8 : 0);
    }

    @Override
    protected Item getSeed() {
        return TrailsItems.PITCHER_POD;
    }

    @Override
    protected Item getCrop() {
        return Item.getItemFromBlock(
                com.canoestudio.retrofuturetrailsandtales.TrailsBlocks
                        .PITCHER_PLANT);
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess world,
                                        BlockPos pos) {
        return FULL_BLOCK_AABB;
    }

    @Override
    public boolean canBlockStay(World world, BlockPos pos, IBlockState state) {
        if (state.getValue(HALF) == BlockDoublePlant.EnumBlockHalf.UPPER) {
            IBlockState below = world.getBlockState(pos.down());
            return below.getBlock() == this
                    && below.getValue(HALF)
                            == BlockDoublePlant.EnumBlockHalf.LOWER;
        }
        return super.canBlockStay(world, pos, state);
    }

    @Override
    public void updateTick(World world, BlockPos pos, IBlockState state,
                           Random random) {
        if (state.getValue(HALF) != BlockDoublePlant.EnumBlockHalf.LOWER
                || !canBlockStay(world, pos, state)) {
            if (state.getValue(HALF)
                    == BlockDoublePlant.EnumBlockHalf.LOWER) {
                dropBlockAsItem(world, pos, state, 0);
                world.setBlockToAir(pos);
            }
            return;
        }
        int age = getAge(state);
        if (age >= getMaxAge() || world.getLightFromNeighbors(pos.up()) < 9
                && !world.canSeeSky(pos.up())) {
            return;
        }
        float growth = getGrowthChance(this, world, pos);
        if (random.nextInt((int) (25.0F / growth) + 1) != 0) {
            return;
        }
        int next = age + 1;
        if (next >= 3) {
            IBlockState above = world.getBlockState(pos.up());
            if (above.getBlock() != Blocks.AIR && above.getBlock() != this) {
                return;
            }
            world.setBlockState(pos.up(), getDefaultState()
                    .withProperty(STAGE, next)
                    .withProperty(HALF,
                            BlockDoublePlant.EnumBlockHalf.UPPER), 2);
        }
        world.setBlockState(pos, state.withProperty(STAGE, next), 2);
    }

    @Override
    public void breakBlock(World world, BlockPos pos, IBlockState state) {
        if (state.getValue(HALF) == BlockDoublePlant.EnumBlockHalf.LOWER) {
            BlockPos above = pos.up();
            if (world.getBlockState(above).getBlock() == this) {
                world.setBlockToAir(above);
            }
        } else if (world.getBlockState(pos.down()).getBlock() == this) {
            world.setBlockToAir(pos.down());
        }
        super.breakBlock(world, pos, state);
    }

    @Override
    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world,
                         BlockPos pos, IBlockState state, int fortune) {
        if (state.getValue(HALF) == BlockDoublePlant.EnumBlockHalf.LOWER) {
            drops.add(new ItemStack(isMaxAge(state) ? getCrop() : getSeed()));
        }
    }
}
