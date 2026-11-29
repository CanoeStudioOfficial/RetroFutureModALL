package com.canoestudio.retrofuturethewildupdate.block;

import com.canoestudio.retrofuturethewildupdate.WildSounds;
import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public final class WildSculkBlock extends Block {
    private final int experience;

    public WildSculkBlock(int experience) {
        super(Material.GROUND, MapColor.BLACK);
        this.experience = experience;
        setHardness(0.2F);
        setResistance(0.33333334F);
        setSoundType(WildSounds.SCULK);
        setHarvestLevel("hoe", 0);
    }

    @Override
    public boolean canSilkHarvest(World world, BlockPos pos,
                                  IBlockState state, EntityPlayer player) {
        return true;
    }

    @Override
    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world,
                         BlockPos pos, IBlockState state, int fortune) {
    }

    @Override
    public int getExpDrop(IBlockState state, IBlockAccess world, BlockPos pos,
                          int fortune) {
        return experience;
    }
}
