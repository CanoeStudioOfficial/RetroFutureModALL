package com.canoestudio.retrofuturecore.api.worldgen;

import java.util.Collection;
import java.util.Collections;
import java.util.Random;

import javax.annotation.Nullable;

import com.canoestudio.retrofuturecore.common.worldgen.RFCStructureBeard;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public interface RFCStructureProvider {
    String id();

    boolean matches(String name);

    void addTerrain(World world, int chunkX, int chunkZ,
                    RFCStructureBeard.Builder builder);

    default void populate(World world, int chunkX, int chunkZ) {
    }

    default int terrainRadius() {
        return 0;
    }

    @Nullable
    BlockPos locate(World world, BlockPos origin, boolean unexplored);

    boolean isInside(World world, BlockPos position);

    default Collection<String> locateNames() {
        return Collections.emptyList();
    }

    default boolean supportsJigsawFeature(ResourceLocation feature) {
        return false;
    }

    default int jigsawFeatureRadius(ResourceLocation feature) {
        return 8;
    }

    default boolean placeJigsawFeature(World world, ResourceLocation feature,
                                       BlockPos origin, Random random) {
        return false;
    }
}
