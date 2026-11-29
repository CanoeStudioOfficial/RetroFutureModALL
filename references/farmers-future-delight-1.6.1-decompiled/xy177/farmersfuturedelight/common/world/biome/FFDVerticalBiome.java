/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.biome.Biome
 *  net.minecraftforge.common.BiomeDictionary
 *  net.minecraftforge.common.BiomeDictionary$Type
 */
package xy177.farmersfuturedelight.common.world.biome;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import xy177.farmersfuturedelight.api.biome.VerticalBiomeClimate;
import xy177.farmersfuturedelight.api.biome.VerticalBiomeDefinition;
import xy177.farmersfuturedelight.api.biome.VerticalBiomeRegistry;
import xy177.farmersfuturedelight.common.registry.FFDBiomes;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeGeneration;

public final class FFDVerticalBiome {
    private static final List<FFDVerticalBiome> BY_ID = new ArrayList<FFDVerticalBiome>();
    private static final Map<ResourceLocation, FFDVerticalBiome> BY_NAME = new LinkedHashMap<ResourceLocation, FFDVerticalBiome>();
    private static volatile FFDVerticalBiome[] samplingEntries = new FFDVerticalBiome[0];
    private static volatile FFDVerticalBiome[] featureEntries = new FFDVerticalBiome[0];
    private static boolean frozen;
    public static final FFDVerticalBiome NONE;
    public static final FFDVerticalBiome LUSH_CAVES;
    public static final FFDVerticalBiome DRIPSTONE_CAVES;
    public static final FFDVerticalBiome MEADOW;
    public static final FFDVerticalBiome GROVE;
    public static final FFDVerticalBiome SNOWY_SLOPES;
    public static final FFDVerticalBiome JAGGED_PEAKS;
    public static final FFDVerticalBiome FROZEN_PEAKS;
    public static final FFDVerticalBiome STONY_PEAKS;
    public static final FFDVerticalBiome NETHER_WASTES;
    public static final FFDVerticalBiome SOUL_SAND_VALLEY;
    public static final FFDVerticalBiome CRIMSON_FOREST;
    public static final FFDVerticalBiome WARPED_FOREST;
    public static final FFDVerticalBiome BASALT_DELTAS;
    public static final FFDVerticalBiome DEEP_DARK;
    private final int id;
    private final VerticalBiomeDefinition definition;

    private FFDVerticalBiome(int id, VerticalBiomeDefinition definition) {
        this.id = id;
        this.definition = definition;
    }

    private static FFDVerticalBiome empty() {
        FFDVerticalBiome result = new FFDVerticalBiome(0, null);
        BY_ID.add(result);
        return result;
    }

    private static ResourceLocation id(String path) {
        return new ResourceLocation("farmers_future_delight", path);
    }

    private static FFDVerticalBiome mountain(String path) {
        return FFDVerticalBiome.builtin(VerticalBiomeDefinition.builder(FFDVerticalBiome.id(path)).category(VerticalBiomeDefinition.Category.MOUNTAIN).build());
    }

    private static FFDVerticalBiome nether(String path, double temperature, double humidity, double offset) {
        return FFDVerticalBiome.builtin(VerticalBiomeDefinition.builder(FFDVerticalBiome.id(path)).category(VerticalBiomeDefinition.Category.NETHER).selectionRule(sample -> {
            if (sample.getDimension() != -1) {
                return Double.POSITIVE_INFINITY;
            }
            double deltaTemperature = sample.getTemperature() - temperature;
            double deltaHumidity = sample.getHumidity() - humidity;
            return deltaTemperature * deltaTemperature + deltaHumidity * deltaHumidity + offset * offset;
        }).build());
    }

    private static FFDVerticalBiome builtin(VerticalBiomeDefinition definition) {
        VerticalBiomeRegistry.register(definition);
        return FFDVerticalBiome.byRegistryName(definition.getRegistryName());
    }

    public static synchronized void register(VerticalBiomeDefinition definition) {
        if (frozen) {
            throw new IllegalStateException("Vertical biome registration has finished");
        }
        ResourceLocation name = definition.getRegistryName();
        if (BY_NAME.containsKey(name)) {
            throw new IllegalArgumentException("Duplicate vertical biome ID: " + name);
        }
        FFDVerticalBiome biome = new FFDVerticalBiome(BY_ID.size(), definition);
        BY_ID.add(biome);
        BY_NAME.put(name, biome);
        ArrayList<FFDVerticalBiome> samples = new ArrayList<FFDVerticalBiome>();
        ArrayList<FFDVerticalBiome> features = new ArrayList<FFDVerticalBiome>();
        block0: for (FFDVerticalBiome entry2 : BY_NAME.values()) {
            if (entry2.definition.getSelectionRule() != null) {
                samples.add(entry2);
            }
            for (VerticalBiomeDefinition.Stage stage : VerticalBiomeDefinition.Stage.values()) {
                if (entry2.definition.getFeature(stage) == null) continue;
                features.add(entry2);
                continue block0;
            }
        }
        samples.sort(Comparator.comparing(entry -> entry.registryName().toString()));
        features.sort(Comparator.comparing(entry -> entry.registryName().toString()));
        samplingEntries = samples.toArray(new FFDVerticalBiome[0]);
        featureEntries = features.toArray(new FFDVerticalBiome[0]);
    }

    public static synchronized void freeze() {
        frozen = true;
    }

    public int id() {
        return this.id;
    }

    public VerticalBiomeDefinition definition() {
        return this.definition;
    }

    public ResourceLocation registryName() {
        return this.definition == null ? null : this.definition.getRegistryName();
    }

    public String registryPath() {
        return this.definition == null ? null : this.registryName().func_110623_a();
    }

    public static FFDVerticalBiome byId(int id) {
        return id >= 0 && id < BY_ID.size() ? BY_ID.get(id) : NONE;
    }

    public static FFDVerticalBiome byRegistryName(ResourceLocation id) {
        FFDVerticalBiome biome = BY_NAME.get(id);
        return biome == null ? NONE : biome;
    }

    public static FFDVerticalBiome[] values() {
        return BY_ID.toArray(new FFDVerticalBiome[0]);
    }

    public static FFDVerticalBiome[] samplingEntries() {
        return samplingEntries;
    }

    public static FFDVerticalBiome[] featureEntries() {
        return featureEntries;
    }

    public static Collection<VerticalBiomeDefinition> definitions() {
        ArrayList<VerticalBiomeDefinition> result = new ArrayList<VerticalBiomeDefinition>();
        for (FFDVerticalBiome biome : BY_NAME.values()) {
            result.add(biome.definition);
        }
        return Collections.unmodifiableList(result);
    }

    public boolean isMountain() {
        return this.definition != null && this.definition.getCategory() == VerticalBiomeDefinition.Category.MOUNTAIN;
    }

    public boolean isCave() {
        return this.definition != null && this.definition.getCategory() == VerticalBiomeDefinition.Category.CAVE;
    }

    public static FFDVerticalBiome adaptSurface(FFDVerticalBiome candidate, Biome legacyBiome, BlockPos pos) {
        boolean hotAndDry;
        if (!candidate.isMountain()) {
            return candidate;
        }
        if (legacyBiome == FFDBiomes.CHERRY_GROVE || BiomeDictionary.hasType((Biome)legacyBiome, (BiomeDictionary.Type)BiomeDictionary.Type.OCEAN) || BiomeDictionary.hasType((Biome)legacyBiome, (BiomeDictionary.Type)BiomeDictionary.Type.RIVER) || BiomeDictionary.hasType((Biome)legacyBiome, (BiomeDictionary.Type)BiomeDictionary.Type.BEACH) || BiomeDictionary.hasType((Biome)legacyBiome, (BiomeDictionary.Type)BiomeDictionary.Type.SWAMP)) {
            return NONE;
        }
        float temperature = legacyBiome.func_180626_a(pos);
        boolean cold = BiomeDictionary.hasType((Biome)legacyBiome, (BiomeDictionary.Type)BiomeDictionary.Type.SNOWY) || BiomeDictionary.hasType((Biome)legacyBiome, (BiomeDictionary.Type)BiomeDictionary.Type.COLD) || temperature < 0.2f;
        boolean bl = hotAndDry = BiomeDictionary.hasType((Biome)legacyBiome, (BiomeDictionary.Type)BiomeDictionary.Type.SANDY) || BiomeDictionary.hasType((Biome)legacyBiome, (BiomeDictionary.Type)BiomeDictionary.Type.HOT) && BiomeDictionary.hasType((Biome)legacyBiome, (BiomeDictionary.Type)BiomeDictionary.Type.DRY) || temperature >= 1.0f;
        if (candidate == GROVE || candidate == SNOWY_SLOPES) {
            return cold ? candidate : (hotAndDry ? NONE : MEADOW);
        }
        if (candidate == JAGGED_PEAKS || candidate == FROZEN_PEAKS) {
            return cold ? candidate : STONY_PEAKS;
        }
        return candidate == MEADOW && hotAndDry ? NONE : candidate;
    }

    static {
        NONE = FFDVerticalBiome.empty();
        LUSH_CAVES = FFDVerticalBiome.builtin(VerticalBiomeDefinition.builder(FFDVerticalBiome.id("lush_caves")).selectionRule(VerticalBiomeClimate.cave().humidity(0.7, 1.0).build()).feature(VerticalBiomeDefinition.Stage.VEGETATION, context -> ((FFDVerticalBiomeGeneration)context).generateLushVegetation()).build());
        DRIPSTONE_CAVES = FFDVerticalBiome.builtin(VerticalBiomeDefinition.builder(FFDVerticalBiome.id("dripstone_caves")).selectionRule(VerticalBiomeClimate.cave().continentalness(0.8, 1.0).build()).build());
        MEADOW = FFDVerticalBiome.mountain("meadow");
        GROVE = FFDVerticalBiome.mountain("grove");
        SNOWY_SLOPES = FFDVerticalBiome.mountain("snowy_slopes");
        JAGGED_PEAKS = FFDVerticalBiome.mountain("jagged_peaks");
        FROZEN_PEAKS = FFDVerticalBiome.mountain("frozen_peaks");
        STONY_PEAKS = FFDVerticalBiome.mountain("stony_peaks");
        NETHER_WASTES = FFDVerticalBiome.nether("nether_wastes", 0.0, 0.0, 0.0);
        SOUL_SAND_VALLEY = FFDVerticalBiome.nether("soul_sand_valley", 0.0, -0.5, 0.0);
        CRIMSON_FOREST = FFDVerticalBiome.nether("crimson_forest", 0.4, 0.0, 0.0);
        WARPED_FOREST = FFDVerticalBiome.nether("warped_forest", 0.0, 0.5, 0.375);
        BASALT_DELTAS = FFDVerticalBiome.nether("basalt_deltas", -0.5, 0.0, 0.175);
        DEEP_DARK = FFDVerticalBiome.builtin(VerticalBiomeDefinition.builder(FFDVerticalBiome.id("deep_dark")).selectionRule(VerticalBiomeClimate.cave().depth(1.1, 1.1).erosion(-1.0, -0.375).build()).feature(VerticalBiomeDefinition.Stage.UNDERGROUND_DECORATION, context -> ((FFDVerticalBiomeGeneration)context).generateDeepDarkSculk()).build());
    }
}

