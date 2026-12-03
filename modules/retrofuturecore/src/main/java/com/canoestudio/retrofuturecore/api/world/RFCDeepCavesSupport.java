package com.canoestudio.retrofuturecore.api.world;

import net.minecraft.world.World;

public final class RFCDeepCavesSupport {
    public static final String DIMENSION_TYPE = "retrofuturelushcave:deep_caves";
    public static final int OFFSET = 64;
    public static final int ROOF = 62 + OFFSET;
    public static final int TOP = 64 + OFFSET;

    private RFCDeepCavesSupport() {
    }

    public static boolean isDeepCaves(World world) {
        return world != null && world.provider != null
                && world.provider.getDimensionType() != null
                && DIMENSION_TYPE.equals(world.provider.getDimensionType().getName());
    }
}
