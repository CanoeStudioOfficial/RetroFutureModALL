package com.canoestudio.retrofuturetrailsandtales.block;

import java.util.Random;

import com.canoestudio.retrofuturetrailsandtales.TrailsBlocks;
import com.canoestudio.retrofuturetrailsandtales.TrailsItems;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCrops;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public final class TrailsTorchflowerCropBlock extends BlockCrops {
    private static final PropertyInteger STAGE =
            PropertyInteger.create("age", 0, 1);
    private static final AxisAlignedBB[] SHAPES = {
            new AxisAlignedBB(0.3125D, 0.0D, 0.3125D, 0.6875D, 0.375D, 0.6875D),
            new AxisAlignedBB(0.3125D, 0.0D, 0.3125D, 0.6875D, 0.625D, 0.6875D)
    };

    @Override
    protected PropertyInteger getAgeProperty() {
        return STAGE;
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new BlockStateContainer(this, STAGE);
    }

    @Override
    public int getMaxAge() {
        return 1;
    }

    @Override
    public IBlockState withAge(int age) {
        return age >= 2 ? TrailsBlocks.TORCHFLOWER.getDefaultState()
                : super.withAge(Math.min(age, 1));
    }

    @Override
    public IBlockState getStateFromMeta(int meta) {
        return getDefaultState().withProperty(STAGE, Math.min(meta, 1));
    }

    @Override
    protected Item getSeed() {
        return TrailsItems.TORCHFLOWER_SEEDS;
    }

    @Override
    protected Item getCrop() {
        return Item.getItemFromBlock(TrailsBlocks.TORCHFLOWER);
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess world,
                                        BlockPos pos) {
        return SHAPES[getAge(state)];
    }

    @Override
    public void updateTick(World world, BlockPos pos, IBlockState state,
                           Random random) {
        if (random.nextInt(3) != 0) {
            super.updateTick(world, pos, state, random);
        }
    }

    @Override
    protected int getBonemealAgeIncrease(World world) {
        return 1;
    }
}
