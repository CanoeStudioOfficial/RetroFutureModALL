package com.canoestudio.retrofuturecore.core;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

public interface RFCRedstoneAccess {
    IBlockState rfc$getWireState(IBlockState state, IBlockAccess world, BlockPos pos);
}
