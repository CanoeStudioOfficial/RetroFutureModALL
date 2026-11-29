/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.biome.Biome$BiomeProperties
 *  net.minecraft.world.biome.BiomeHell
 */
package xy177.farmersfuturedelight.common.registry;

import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeHell;
import xy177.farmersfuturedelight.common.biome.BiomeBambooJungle;
import xy177.farmersfuturedelight.common.biome.BiomeCrimsonForest;
import xy177.farmersfuturedelight.common.biome.BiomeModernCherryGrove;
import xy177.farmersfuturedelight.common.biome.BiomeModernMangroveSwamp;
import xy177.farmersfuturedelight.common.biome.BiomeModernMountain;
import xy177.farmersfuturedelight.common.biome.BiomeModernOcean;
import xy177.farmersfuturedelight.common.biome.BiomeWarpedForest;
import xy177.farmersfuturedelight.common.world.biome.FFDModernBiomeResolver;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;

public final class FFDBiomes {
    public static final Biome BAMBOO_JUNGLE = new BiomeBambooJungle();
    public static final Biome CHERRY_GROVE = new BiomeModernCherryGrove();
    public static final Biome MANGROVE_SWAMP = new BiomeModernMangroveSwamp();
    public static final Biome CRIMSON_FOREST = new BiomeCrimsonForest();
    public static final Biome WARPED_FOREST = new BiomeWarpedForest();
    public static final Biome SOUL_SAND_VALLEY = FFDBiomes.netherBiome("soul_sand_valley", "Soul Sand Valley");
    public static final Biome BASALT_DELTAS = FFDBiomes.netherBiome("basalt_deltas", "Basalt Deltas");
    public static final Biome MEADOW = new BiomeModernMountain("meadow", "Meadow", 0.5f, 0.8f, 8103167, 937679, false, BiomeModernMountain.SpawnProfile.MEADOW);
    public static final Biome GROVE = new BiomeModernMountain("grove", "Grove", -0.2f, 0.8f, 8495359, 4159204, true, BiomeModernMountain.SpawnProfile.GROVE);
    public static final Biome SNOWY_SLOPES = new BiomeModernMountain("snowy_slopes", "Snowy Slopes", -0.3f, 0.9f, 8560639, 4159204, true, BiomeModernMountain.SpawnProfile.SNOWY_SLOPES);
    public static final Biome JAGGED_PEAKS = new BiomeModernMountain("jagged_peaks", "Jagged Peaks", -0.7f, 0.9f, 8756735, 4159204, true, BiomeModernMountain.SpawnProfile.EMPTY);
    public static final Biome FROZEN_PEAKS = new BiomeModernMountain("frozen_peaks", "Frozen Peaks", -0.7f, 0.9f, 8756735, 4159204, true, BiomeModernMountain.SpawnProfile.EMPTY);
    public static final Biome STONY_PEAKS = new BiomeModernMountain("stony_peaks", "Stony Peaks", 1.0f, 0.3f, 7776511, 4159204, false, BiomeModernMountain.SpawnProfile.EMPTY);
    public static final BiomeModernOcean WARM_OCEAN = new BiomeModernOcean("warm_ocean", "Warm Ocean", BiomeModernOcean.Type.WARM, 4445678, 270131);
    public static final BiomeModernOcean LUKEWARM_OCEAN = new BiomeModernOcean("lukewarm_ocean", "Lukewarm Ocean", BiomeModernOcean.Type.LUKEWARM, 4566514, 267827);
    public static final BiomeModernOcean COLD_OCEAN = new BiomeModernOcean("cold_ocean", "Cold Ocean", BiomeModernOcean.Type.COLD, 4020182, 329011);
    public static final BiomeModernOcean FROZEN_OCEAN = new BiomeModernOcean("frozen_ocean", "Frozen Ocean", BiomeModernOcean.Type.FROZEN, 3750089, 329011);
    public static final BiomeModernOcean DEEP_LUKEWARM_OCEAN = new BiomeModernOcean("deep_lukewarm_ocean", "Deep Lukewarm Ocean", BiomeModernOcean.Type.DEEP_LUKEWARM, 4566514, 267827);
    public static final BiomeModernOcean DEEP_COLD_OCEAN = new BiomeModernOcean("deep_cold_ocean", "Deep Cold Ocean", BiomeModernOcean.Type.DEEP_COLD, 4020182, 329011);
    public static final BiomeModernOcean DEEP_FROZEN_OCEAN = new BiomeModernOcean("deep_frozen_ocean", "Deep Frozen Ocean", BiomeModernOcean.Type.DEEP_FROZEN, 3750089, 329011);
    public static final Biome[] MOUNTAIN_BIOMES = new Biome[]{MEADOW, GROVE, SNOWY_SLOPES, JAGGED_PEAKS, FROZEN_PEAKS, STONY_PEAKS};
    public static final Biome[] OCEAN_BIOMES = new Biome[]{WARM_OCEAN, LUKEWARM_OCEAN, COLD_OCEAN, FROZEN_OCEAN, DEEP_LUKEWARM_OCEAN, DEEP_COLD_OCEAN, DEEP_FROZEN_OCEAN};
    public static final Biome[] MODERN_WATER_BIOMES = new Biome[]{CHERRY_GROVE, MANGROVE_SWAMP, MEADOW, GROVE, SNOWY_SLOPES, JAGGED_PEAKS, FROZEN_PEAKS, STONY_PEAKS, WARM_OCEAN, LUKEWARM_OCEAN, COLD_OCEAN, FROZEN_OCEAN, DEEP_LUKEWARM_OCEAN, DEEP_COLD_OCEAN, DEEP_FROZEN_OCEAN};

    private static Biome netherBiome(String path, String name) {
        BiomeHell biome = new BiomeHell(new Biome.BiomeProperties(name).func_185410_a(2.0f).func_185395_b(0.0f).func_185396_a());
        return (Biome)biome.setRegistryName("farmers_future_delight", path);
    }

    public static Biome forModernBiome(FFDModernBiomeResolver.ModernBiome biome) {
        switch (biome) {
            case BAMBOO_JUNGLE: {
                return BAMBOO_JUNGLE;
            }
            case CHERRY_GROVE: {
                return CHERRY_GROVE;
            }
            case MANGROVE_SWAMP: {
                return MANGROVE_SWAMP;
            }
            case WARM_OCEAN: {
                return WARM_OCEAN;
            }
            case LUKEWARM_OCEAN: {
                return LUKEWARM_OCEAN;
            }
            case COLD_OCEAN: {
                return COLD_OCEAN;
            }
            case FROZEN_OCEAN: {
                return FROZEN_OCEAN;
            }
            case DEEP_LUKEWARM_OCEAN: {
                return DEEP_LUKEWARM_OCEAN;
            }
            case DEEP_COLD_OCEAN: {
                return DEEP_COLD_OCEAN;
            }
            case DEEP_FROZEN_OCEAN: {
                return DEEP_FROZEN_OCEAN;
            }
            case MEADOW: {
                return MEADOW;
            }
            case GROVE: {
                return GROVE;
            }
            case SNOWY_SLOPES: {
                return SNOWY_SLOPES;
            }
            case JAGGED_PEAKS: {
                return JAGGED_PEAKS;
            }
            case FROZEN_PEAKS: {
                return FROZEN_PEAKS;
            }
            case STONY_PEAKS: {
                return STONY_PEAKS;
            }
        }
        return null;
    }

    public static Biome forModernMountainBiome(FFDModernBiomeResolver.ModernBiome biome) {
        Biome resolved = FFDBiomes.forModernBiome(biome);
        return resolved instanceof BiomeModernMountain ? resolved : null;
    }

    public static Biome forVerticalBiome(FFDVerticalBiome biome) {
        if (biome == FFDVerticalBiome.MEADOW) {
            return MEADOW;
        }
        if (biome == FFDVerticalBiome.GROVE) {
            return GROVE;
        }
        if (biome == FFDVerticalBiome.SNOWY_SLOPES) {
            return SNOWY_SLOPES;
        }
        if (biome == FFDVerticalBiome.JAGGED_PEAKS) {
            return JAGGED_PEAKS;
        }
        if (biome == FFDVerticalBiome.FROZEN_PEAKS) {
            return FROZEN_PEAKS;
        }
        return biome == FFDVerticalBiome.STONY_PEAKS ? STONY_PEAKS : null;
    }

    private FFDBiomes() {
    }
}

