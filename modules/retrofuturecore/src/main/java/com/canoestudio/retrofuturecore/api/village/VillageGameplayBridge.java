package com.canoestudio.retrofuturecore.api.village;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class VillageGameplayBridge {
    private static WakeVillager wakeVillager = (world, position) -> false;

    private VillageGameplayBridge() {
    }

    public static void install(WakeVillager handler) {
        wakeVillager = handler == null ? (world, position) -> false : handler;
    }

    public static boolean wakeVillager(World world, BlockPos position) {
        return wakeVillager.wake(world, position);
    }

    @FunctionalInterface
    public interface WakeVillager {
        boolean wake(World world, BlockPos position);
    }
}
