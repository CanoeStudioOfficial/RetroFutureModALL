package com.canoestudio.retrofuturecore.worldgen;

import com.canoestudio.retrofuturecore.waterlog.Waterlogging;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class GroundSpawnHooks {

    private GroundSpawnHooks() {
    }

    public static boolean feet(boolean valid, World world, BlockPos pos) {
        return valid && !Waterlogging.hasWater(world, pos);
    }

    public static boolean head(boolean valid, World world, BlockPos pos) {
        return valid && !Waterlogging.hasWater(world, pos.up());
    }
}
