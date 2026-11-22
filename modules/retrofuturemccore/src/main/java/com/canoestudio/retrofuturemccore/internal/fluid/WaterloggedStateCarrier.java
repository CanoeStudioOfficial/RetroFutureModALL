package com.canoestudio.retrofuturemccore.internal.fluid;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

/** Hidden registry block used when a host block has no free legacy metadata. */
public final class WaterloggedStateCarrier extends Block {
    public WaterloggedStateCarrier() {
        super(Material.AIR);
        setBlockUnbreakable();
        setLightOpacity(0);
        setCreativeTab(null);
    }

    @Override
    public boolean isAir(IBlockState state, IBlockAccess world, BlockPos pos) {
        return true;
    }

    @Override
    public EnumBlockRenderType getRenderType(IBlockState state) {
        return EnumBlockRenderType.INVISIBLE;
    }

    @Override
    public boolean isReplaceable(IBlockAccess world, BlockPos pos) {
        return true;
    }
}
