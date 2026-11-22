package com.canoestudio.retrofuturemccore.internal.core;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/** Vanilla 1.12.2 height mapping used by the migrated fluid state data. */
public final class RetroHeightHooks {
    private RetroHeightHooks() {
    }

    public static boolean isOutsideBuildHeight(World world, BlockPos pos) {
        return pos.getY() < 0 || pos.getY() >= 256;
    }

    public static int storageIndexForSectionY(int sectionY, World world) {
        return sectionY;
    }
}
