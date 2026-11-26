package com.canoestudio.retrofuturecore.core;

import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class RFCWeather2CompatHooks {
    private RFCWeather2CompatHooks() {
    }

    public static IBlockState getLoadedBlockState(World world, BlockPos pos) {
        if (!RFCHeightHooks.isExtended(world) || world.isBlockLoaded(pos, false)) {
            return world.getBlockState(pos);
        }
        return Blocks.AIR.getDefaultState();
    }
}
