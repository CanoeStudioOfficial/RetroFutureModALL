package com.canoestudio.retrofuturecore.common.registry;

import net.minecraft.world.biome.Biome;

import com.canoestudio.retrofuturecore.common.biome.BiomeCrimsonForest;
import com.canoestudio.retrofuturecore.common.biome.BiomeModernMountain;
import com.canoestudio.retrofuturecore.common.biome.BiomeBambooJungle;
import com.canoestudio.retrofuturecore.common.biome.BiomeWarpedForest;
import com.canoestudio.retrofuturecore.common.world.biome.RFCModernBiomeResolver;
import com.canoestudio.retrofuturecore.common.world.biome.RFCVerticalBiome;

public final class RFCBiomes {
    public static final Biome BAMBOO_JUNGLE = new BiomeBambooJungle();
    public static final Biome CRIMSON_FOREST = new BiomeCrimsonForest();
    public static final Biome WARPED_FOREST = new BiomeWarpedForest();
    public static final Biome MEADOW = new BiomeModernMountain(
            "meadow", "Meadow", 0.5F, 0.8F, 0x7BA4FF, 0x0E4ECF, false,
            BiomeModernMountain.SpawnProfile.MEADOW);
    public static final Biome GROVE = new BiomeModernMountain(
            "grove", "Grove", -0.2F, 0.8F, 0x81A0FF, 0x3F76E4, true,
            BiomeModernMountain.SpawnProfile.GROVE);
    public static final Biome SNOWY_SLOPES = new BiomeModernMountain(
            "snowy_slopes", "Snowy Slopes", -0.3F, 0.9F, 0x829FFF, 0x3F76E4, true,
            BiomeModernMountain.SpawnProfile.SNOWY_SLOPES);
    public static final Biome JAGGED_PEAKS = new BiomeModernMountain(
            "jagged_peaks", "Jagged Peaks", -0.7F, 0.9F, 0x859DFF, 0x3F76E4, true,
            BiomeModernMountain.SpawnProfile.EMPTY);
    public static final Biome FROZEN_PEAKS = new BiomeModernMountain(
            "frozen_peaks", "Frozen Peaks", -0.7F, 0.9F, 0x859DFF, 0x3F76E4, true,
            BiomeModernMountain.SpawnProfile.EMPTY);
    public static final Biome STONY_PEAKS = new BiomeModernMountain(
            "stony_peaks", "Stony Peaks", 1.0F, 0.3F, 0x76A8FF, 0x3F76E4, false,
            BiomeModernMountain.SpawnProfile.EMPTY);

    public static final Biome[] MOUNTAIN_BIOMES = {
            MEADOW, GROVE, SNOWY_SLOPES, JAGGED_PEAKS, FROZEN_PEAKS, STONY_PEAKS
    };
    public static final Biome[] MODERN_WATER_BIOMES = {
            MEADOW, GROVE, SNOWY_SLOPES, JAGGED_PEAKS, FROZEN_PEAKS, STONY_PEAKS
    };

    public static Biome forModernBiome(RFCModernBiomeResolver.ModernBiome biome) {
        switch (biome) {
            case BAMBOO_JUNGLE:
                return net.minecraftforge.fml.common.registry.ForgeRegistries.BIOMES.getValue(
                        new net.minecraft.util.ResourceLocation(
                                com.canoestudio.retrofuturecore.api.village
                                        .VillageContentSupport.MODID,
                                "bamboo_jungle"));
            case WARM_OCEAN:
                return oceanBiome("warm_ocean");
            case LUKEWARM_OCEAN:
                return oceanBiome("lukewarm_ocean");
            case COLD_OCEAN:
                return oceanBiome("cold_ocean");
            case FROZEN_OCEAN:
                return oceanBiome("frozen_ocean");
            case DEEP_LUKEWARM_OCEAN:
                return oceanBiome("deep_lukewarm_ocean");
            case DEEP_COLD_OCEAN:
                return oceanBiome("deep_cold_ocean");
            case DEEP_FROZEN_OCEAN:
                return oceanBiome("deep_frozen_ocean");
            case MEADOW:
                return MEADOW;
            case GROVE:
                return GROVE;
            case SNOWY_SLOPES:
                return SNOWY_SLOPES;
            case JAGGED_PEAKS:
                return JAGGED_PEAKS;
            case FROZEN_PEAKS:
                return FROZEN_PEAKS;
            case STONY_PEAKS:
                return STONY_PEAKS;
            default:
                return null;
        }
    }

    public static Biome forModernMountainBiome(RFCModernBiomeResolver.ModernBiome biome) {
        Biome resolved = forModernBiome(biome);
        return resolved instanceof BiomeModernMountain ? resolved : null;
    }

    private static Biome oceanBiome(String path) {
        return net.minecraftforge.fml.common.registry.ForgeRegistries.BIOMES.getValue(
                new net.minecraft.util.ResourceLocation("retrofutureupdateaquatic", path));
    }

    public static Biome forVerticalBiome(RFCVerticalBiome biome) {
        if (biome == RFCVerticalBiome.MEADOW) {
            return MEADOW;
        }
        if (biome == RFCVerticalBiome.GROVE) {
            return GROVE;
        }
        if (biome == RFCVerticalBiome.SNOWY_SLOPES) {
            return SNOWY_SLOPES;
        }
        if (biome == RFCVerticalBiome.JAGGED_PEAKS) {
            return JAGGED_PEAKS;
        }
        if (biome == RFCVerticalBiome.FROZEN_PEAKS) {
            return FROZEN_PEAKS;
        }
        return biome == RFCVerticalBiome.STONY_PEAKS ? STONY_PEAKS : null;
    }

    private RFCBiomes() {
    }
}
