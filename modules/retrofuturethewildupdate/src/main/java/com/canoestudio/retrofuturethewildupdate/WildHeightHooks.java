package com.canoestudio.retrofuturethewildupdate;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class WildHeightHooks {
    private WildHeightHooks() {
    }

    public static boolean isOutsideBuildHeight(World world, BlockPos pos) {
        return pos.getY() < 0 || pos.getY() >= world.getHeight();
    }
}
