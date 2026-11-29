package com.canoestudio.retrofuturetrailsandtales;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public final class TrailsVibrations {
    public enum Event {
        EAT,
        ENTITY_ACTION
    }

    private TrailsVibrations() {
    }

    public static void emit(World world, Event event, BlockPos pos, Entity source,
                            Object state) {
    }

    public static void emit(World world, Event event, Vec3d pos, Entity source,
                            Object state) {
    }
}
