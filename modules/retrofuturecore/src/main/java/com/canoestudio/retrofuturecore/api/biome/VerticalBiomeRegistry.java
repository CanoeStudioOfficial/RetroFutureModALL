package com.canoestudio.retrofuturecore.api.biome;

import java.util.Collection;
import java.util.Objects;

import javax.annotation.Nullable;

import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import com.canoestudio.retrofuturecore.common.world.biome.RFCVerticalBiome;
import com.canoestudio.retrofuturecore.common.world.biome.RFCVerticalBiomeManager;

public final class VerticalBiomeRegistry {
    private VerticalBiomeRegistry() {
    }

    public static VerticalBiomeDefinition register(VerticalBiomeDefinition definition) {
        RFCVerticalBiome.register(Objects.requireNonNull(definition, "definition"));
        return definition;
    }

    @Nullable
    public static VerticalBiomeDefinition get(ResourceLocation registryName) {
        return RFCVerticalBiome.byRegistryName(registryName).definition();
    }

    public static Collection<VerticalBiomeDefinition> getEntries() {
        return RFCVerticalBiome.definitions();
    }

    @Nullable
    public static VerticalBiomeDefinition getBiome(World world, BlockPos pos) {
        return RFCVerticalBiomeManager.getBiome(world, pos).definition();
    }

    public static boolean isBiome(World world, BlockPos pos, ResourceLocation registryName) {
        VerticalBiomeDefinition biome = getBiome(world, pos);
        return biome != null && biome.getRegistryName().equals(registryName);
    }
}
