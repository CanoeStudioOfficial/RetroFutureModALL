package com.canoestudio.retrofuturecore.common.world.biome;

import net.minecraft.init.Biomes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import com.canoestudio.retrofuturecore.common.registry.RFCBiomes;
import com.canoestudio.retrofuturecore.core.RFCHeightHooks;

public final class RFCBiomeCompatibility {
    private RFCBiomeCompatibility() {
    }

    public static boolean isKnown(ResourceLocation biomeId) {
        return ForgeRegistries.BIOMES.containsKey(biomeId)
                || RFCVerticalBiome.byRegistryName(biomeId) != RFCVerticalBiome.NONE
                || "minecraft".equals(biomeId.getNamespace())
                && verticalBiome(biomeId.getPath()) != RFCVerticalBiome.NONE;
    }

    public static boolean matches(World world, BlockPos position, ResourceLocation biomeId) {
        boolean verticalCaves = RFCHeightHooks.isExtended(world)
                || com.canoestudio.retrofuturecore.api.world.RFCDeepCavesSupport
                        .isDeepCaves(world);
        if (verticalCaves
                && RFCVerticalBiome.byRegistryName(biomeId) != RFCVerticalBiome.NONE) {
            RFCVerticalBiome vertical = RFCVerticalBiomeManager.getBiome(world, position);
            if (biomeId.equals(vertical.registryName())) {
                return true;
            }
        }
        Biome actual = world.getBiome(position);
        ResourceLocation actualId = Biome.REGISTRY.getNameForObject(actual);
        if (biomeId.equals(actualId) || matchesLegacyBiome(biomeId, actual)) {
            return true;
        }
        if (!"minecraft".equals(biomeId.getNamespace()) || !verticalCaves) {
            return false;
        }
        RFCVerticalBiome vertical = RFCVerticalBiomeManager.getBiome(world, position);
        if (vertical.isMountain()) {
            vertical = RFCVerticalBiome.adaptSurface(vertical, actual, position);
        }
        return vertical != RFCVerticalBiome.NONE
                && "retrofuturecore".equals(vertical.registryName().getNamespace())
                && biomeId.getPath().equals(vertical.registryPath());
    }

    private static boolean matchesLegacyBiome(ResourceLocation expected, Biome actual) {
        if (!"minecraft".equals(expected.getNamespace())) {
            return false;
        }
        switch (expected.getPath()) {
            case "jungle":
                return actual == Biomes.JUNGLE || actual == Biomes.MUTATED_JUNGLE;
            case "sparse_jungle":
                return actual == Biomes.JUNGLE_EDGE || actual == Biomes.MUTATED_JUNGLE_EDGE;
            case "bamboo_jungle":
                return actual == RFCBiomes.BAMBOO_JUNGLE;
            default:
                return false;
        }
    }

    private static RFCVerticalBiome verticalBiome(String path) {
        return RFCVerticalBiome.byRegistryName(
                new ResourceLocation("retrofuturecore", path));
    }
}
