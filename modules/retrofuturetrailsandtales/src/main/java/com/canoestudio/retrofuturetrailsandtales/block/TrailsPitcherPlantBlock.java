package com.canoestudio.retrofuturetrailsandtales.block;

import com.canoestudio.retrofuturetrailsandtales.TrailsBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public final class TrailsPitcherPlantBlock extends BlockBush {
    private static final AxisAlignedBB LOWER =
            TrailsPitcherCropBlock.column(10, 0, 16);
    private static final AxisAlignedBB UPPER =
            TrailsPitcherCropBlock.column(10, 0, 15);

    public TrailsPitcherPlantBlock() {
        setDefaultState(blockState.getBaseState().withProperty(
                TrailsPitcherCropBlock.HALF,
                BlockDoublePlant.EnumBlockHalf.LOWER));
        setTickRandomly(false);
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new BlockStateContainer(this, TrailsPitcherCropBlock.HALF);
    }

    @Override
    public IBlockState getStateFromMeta(int meta) {
        return getDefaultState().withProperty(TrailsPitcherCropBlock.HALF,
                (meta & 1) == 0
                        ? BlockDoublePlant.EnumBlockHalf.LOWER
                        : BlockDoublePlant.EnumBlockHalf.UPPER);
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return state.getValue(TrailsPitcherCropBlock.HALF)
                == BlockDoublePlant.EnumBlockHalf.UPPER ? 1 : 0;
    }

    @Override
    public boolean canPlaceBlockAt(World world, BlockPos pos) {
        return pos.getY() + 1 < world.getHeight()
                && world.isAirBlock(pos.up())
                && super.canPlaceBlockAt(world, pos);
    }

    @Override
    public void onBlockPlacedBy(World world, BlockPos pos, IBlockState state,
                                EntityLivingBase placer, ItemStack stack) {
        if (!world.isRemote) {
            world.setBlockState(pos.up(), state.withProperty(
                    TrailsPitcherCropBlock.HALF,
                    BlockDoublePlant.EnumBlockHalf.UPPER), 3);
        }
    }

    @Override
    public boolean canBlockStay(World world, BlockPos pos,
                                IBlockState state) {
        if (state.getValue(TrailsPitcherCropBlock.HALF)
                == BlockDoublePlant.EnumBlockHalf.UPPER) {
            return TrailsPitcherCropBlock.isHalf(
                    world.getBlockState(pos.down()), this,
                    BlockDoublePlant.EnumBlockHalf.LOWER);
        }
        return super.canBlockStay(world, pos, state)
                && TrailsPitcherCropBlock.isHalf(
                world.getBlockState(pos.up()), this,
                BlockDoublePlant.EnumBlockHalf.UPPER);
    }

    @Override
    public void onBlockHarvested(World world, BlockPos pos,
                                 IBlockState state,
                                 EntityPlayer player) {
        if (player.capabilities.isCreativeMode
                && state.getValue(TrailsPitcherCropBlock.HALF)
                == BlockDoublePlant.EnumBlockHalf.UPPER
                && TrailsPitcherCropBlock.isHalf(
                world.getBlockState(pos.down()), this,
                BlockDoublePlant.EnumBlockHalf.LOWER)) {
            world.setBlockToAir(pos.down());
        }
        super.onBlockHarvested(world, pos, state, player);
    }

    @Override
    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world,
                         BlockPos pos, IBlockState state, int fortune) {
        if (state.getValue(TrailsPitcherCropBlock.HALF)
                == BlockDoublePlant.EnumBlockHalf.LOWER) {
            drops.add(new ItemStack(TrailsBlocks.PITCHER_PLANT));
        }
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state,
                                        IBlockAccess world, BlockPos pos) {
        return state.getValue(TrailsPitcherCropBlock.HALF)
                == BlockDoublePlant.EnumBlockHalf.UPPER
                ? UPPER : LOWER;
    }

    @Override
    public BlockRenderLayer getRenderLayer() {
        return BlockRenderLayer.CUTOUT;
    }
}
