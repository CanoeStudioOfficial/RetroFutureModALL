package com.canoestudio.retrofuturethewildupdate.block;

import java.util.Random;

import com.canoestudio.retrofuturethewildupdate.WildSounds;
import com.canoestudio.retrofuturethewildupdate.tile.WildSculkCatalystTileEntity;
import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public final class WildSculkCatalystBlock extends Block {
    public static final PropertyBool BLOOM = PropertyBool.create("bloom");
    public static final int BLOOM_TICKS = 8;

    public WildSculkCatalystBlock() {
        super(Material.GROUND, MapColor.BLACK);
        setHardness(3.0F);
        setResistance(5.0F);
        setLightLevel(0.4F);
        setSoundType(WildSounds.SCULK_CATALYST);
        setDefaultState(blockState.getBaseState().withProperty(BLOOM, false));
        setHarvestLevel("hoe", 0);
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new BlockStateContainer(this, BLOOM);
    }

    @Override
    public IBlockState getStateFromMeta(int meta) {
        return getDefaultState().withProperty(BLOOM, (meta & 1) != 0);
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return state.getValue(BLOOM) ? 1 : 0;
    }

    @Override
    public boolean hasTileEntity(IBlockState state) {
        return true;
    }

    @Override
    public TileEntity createTileEntity(World world, IBlockState state) {
        return new WildSculkCatalystTileEntity();
    }

    @Override
    public void updateTick(World world, BlockPos pos, IBlockState state, Random random) {
        if (!world.isRemote && state.getValue(BLOOM)) {
            world.setBlockState(pos, state.withProperty(BLOOM, false), 3);
        }
    }

    @Override
    public boolean canSilkHarvest(World world, BlockPos pos, IBlockState state,
                                  EntityPlayer player) {
        return true;
    }

    @Override
    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos,
                         IBlockState state, int fortune) {
    }

    @Override
    public int getExpDrop(IBlockState state, IBlockAccess world, BlockPos pos, int fortune) {
        return 5;
    }
}
