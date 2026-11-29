package com.canoestudio.retrofuturetrailsandtales.block;

import java.util.Random;

import net.minecraft.block.BlockWallSign;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import com.canoestudio.retrofuturecore.common.block.IBlockWoodSign;

public final class TrailsWoodWallSign extends BlockWallSign
        implements IBlockWoodSign {
    private final String woodName;

    public TrailsWoodWallSign(String woodName) {
        this.woodName = woodName;
        setHardness(1.0F);
        setSoundType(SoundType.WOOD);
    }

    @Override
    public String getWoodName() {
        return woodName;
    }

    @Override
    public boolean canPlaceBlockOnSide(World world, BlockPos pos,
                                       EnumFacing facing) {
        return facing.getAxis().isHorizontal()
                && world.getBlockState(pos.offset(facing.getOpposite()))
                .getMaterial().isSolid()
                && super.canPlaceBlockAt(world, pos);
    }

    @Override
    public Item getItemDropped(IBlockState state, Random random,
                               int fortune) {
        return Item.getByNameOrId(com.canoestudio
                .retrofuturetrailsandtales.Tags.MOD_ID
                + ":" + woodName + "_sign");
    }

    @Override
    public ItemStack getPickBlock(IBlockState state,
                                  net.minecraft.util.math.RayTraceResult target,
                                  World world, BlockPos pos,
                                  net.minecraft.entity.player.EntityPlayer player) {
        return new ItemStack(getItemDropped(state, world.rand, 0));
    }
}
