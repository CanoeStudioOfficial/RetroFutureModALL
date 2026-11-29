package com.canoestudio.retrofuturetrailsandtales.block;

import java.util.Random;

import com.canoestudio.retrofuturetrailsandtales.TrailsBlocks;
import net.minecraft.block.BlockBush;
import net.minecraft.block.IGrowable;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public final class TrailsBambooSaplingBlock extends BlockBush
        implements IGrowable {
    private static final AxisAlignedBB SHAPE =
            new AxisAlignedBB(0.25D, 0.0D, 0.25D, 0.75D, 0.75D, 0.75D);

    public TrailsBambooSaplingBlock() {
        super(Material.PLANTS);
        setSoundType(SoundType.PLANT);
        setHardness(1.0F);
        setLightOpacity(0);
        setTickRandomly(true);
    }

    @Override
    protected boolean canSustainBush(IBlockState state) {
        return state.getBlock() == Blocks.GRASS
                || state.getBlock() == Blocks.DIRT
                || state.getBlock() == Blocks.SAND
                || state.getBlock() == Blocks.GRAVEL
                || TrailsBambooBlock.supportsBamboo(state);
    }

    @Override
    public void updateTick(World world, BlockPos pos, IBlockState state,
                           Random random) {
        super.updateTick(world, pos, state, random);
        if (world.getBlockState(pos.up()).getBlock()
                == TrailsBlocks.BAMBOO) {
            world.setBlockState(pos,
                    TrailsBlocks.BAMBOO.getDefaultState(), 3);
        } else if (random.nextInt(3) == 0 && world.isAirBlock(pos.up())) {
            world.setBlockState(pos.up(),
                    TrailsBlocks.BAMBOO.getDefaultState(), 3);
        }
    }

    @Override
    public boolean canGrow(World world, BlockPos pos, IBlockState state,
                           boolean client) {
        return world.isAirBlock(pos.up());
    }

    @Override
    public boolean canUseBonemeal(World world, Random random, BlockPos pos,
                                  IBlockState state) {
        return true;
    }

    @Override
    public void grow(World world, Random random, BlockPos pos,
                     IBlockState state) {
        if (world.isAirBlock(pos.up())) {
            world.setBlockState(pos.up(),
                    TrailsBlocks.BAMBOO.getDefaultState(), 3);
        }
    }

    @Override
    public Item getItemDropped(IBlockState state, Random random, int fortune) {
        return Item.getItemFromBlock(TrailsBlocks.BAMBOO);
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess world,
                                        BlockPos pos) {
        return SHAPE;
    }

    @Override
    public BlockRenderLayer getRenderLayer() {
        return BlockRenderLayer.CUTOUT;
    }
}
