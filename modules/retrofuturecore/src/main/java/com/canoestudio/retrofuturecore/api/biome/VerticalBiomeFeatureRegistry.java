package com.canoestudio.retrofuturecore.api.biome;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

import net.minecraft.util.ResourceLocation;

public final class VerticalBiomeFeatureRegistry {
    private static final Map<ResourceLocation,
            Map<VerticalBiomeDefinition.Stage,
                    List<Consumer<VerticalBiomeGenerationContext>>>>
            FEATURES = new ConcurrentHashMap<>();

    private VerticalBiomeFeatureRegistry() {
    }

    public static void register(ResourceLocation biome,
                                VerticalBiomeDefinition.Stage stage,
                                Consumer<VerticalBiomeGenerationContext> feature) {
        Objects.requireNonNull(biome, "biome");
        Objects.requireNonNull(stage, "stage");
        Objects.requireNonNull(feature, "feature");
        FEATURES.computeIfAbsent(biome,
                        ignored -> new ConcurrentHashMap<>())
                .computeIfAbsent(stage,
                        ignored -> Collections.synchronizedList(
                                new ArrayList<>()))
                .add(feature);
    }

    public static List<Consumer<VerticalBiomeGenerationContext>> get(
            ResourceLocation biome, VerticalBiomeDefinition.Stage stage) {
        Map<VerticalBiomeDefinition.Stage,
                List<Consumer<VerticalBiomeGenerationContext>>> stages =
                FEATURES.get(biome);
        if (stages == null) {
            return Collections.emptyList();
        }
        List<Consumer<VerticalBiomeGenerationContext>> features =
                stages.get(stage);
        return features == null ? Collections.emptyList()
                : new ArrayList<>(features);
    }
}
