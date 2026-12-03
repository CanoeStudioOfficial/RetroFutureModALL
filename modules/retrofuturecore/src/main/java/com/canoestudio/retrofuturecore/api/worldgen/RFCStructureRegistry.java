package com.canoestudio.retrofuturecore.api.worldgen;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

import javax.annotation.Nullable;

import com.canoestudio.retrofuturecore.common.worldgen.RFCStructureBeard;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class RFCStructureRegistry {
    private static final List<RFCStructureProvider> PROVIDERS =
            new CopyOnWriteArrayList<>();

    private RFCStructureRegistry() {
    }

    public static void register(RFCStructureProvider provider) {
        Objects.requireNonNull(provider, "provider");
        for (RFCStructureProvider existing : PROVIDERS) {
            if (existing.id().equals(provider.id())) {
                throw new IllegalArgumentException(
                        "Duplicate structure provider " + provider.id());
            }
        }
        PROVIDERS.add(provider);
    }

    public static List<RFCStructureProvider> providers() {
        return Collections.unmodifiableList(PROVIDERS);
    }

    public static int addTerrain(World world, int chunkX, int chunkZ,
                                 RFCStructureBeard.Builder builder) {
        int radius = 0;
        for (RFCStructureProvider provider : PROVIDERS) {
            provider.addTerrain(world, chunkX, chunkZ, builder);
            radius = Math.max(radius, provider.terrainRadius());
        }
        return radius;
    }

    public static void populate(World world, int chunkX, int chunkZ) {
        for (RFCStructureProvider provider : PROVIDERS) {
            provider.populate(world, chunkX, chunkZ);
        }
    }

    @Nullable
    public static RFCStructureProvider matching(String name) {
        for (RFCStructureProvider provider : PROVIDERS) {
            if (provider.matches(name)) {
                return provider;
            }
        }
        return null;
    }

    @Nullable
    public static BlockPos locate(World world, String name, BlockPos origin,
                                  boolean unexplored) {
        RFCStructureProvider provider = matching(name);
        return provider == null ? null
                : provider.locate(world, origin, unexplored);
    }

    @Nullable
    public static Boolean isInside(World world, String name,
                                   BlockPos position) {
        RFCStructureProvider provider = matching(name);
        return provider == null ? null : provider.isInside(world, position);
    }
}
