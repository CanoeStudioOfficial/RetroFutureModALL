/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.api.biome;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.ToDoubleFunction;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import xy177.farmersfuturedelight.api.biome.VerticalBiomeGenerationContext;
import xy177.farmersfuturedelight.api.biome.VerticalBiomeSample;

public final class VerticalBiomeDefinition {
    private final ResourceLocation registryName;
    private final String translationKey;
    private final Category category;
    private final int priority;
    private final ToDoubleFunction<VerticalBiomeSample> selectionRule;
    private final Map<Stage, Consumer<VerticalBiomeGenerationContext>> features;

    private VerticalBiomeDefinition(Builder builder) {
        this.registryName = builder.registryName;
        this.translationKey = builder.translationKey;
        this.category = builder.category;
        this.priority = builder.priority;
        this.selectionRule = builder.selectionRule;
        this.features = Collections.unmodifiableMap(new EnumMap(builder.features));
    }

    public static Builder builder(ResourceLocation registryName) {
        return new Builder(registryName);
    }

    public ResourceLocation getRegistryName() {
        return this.registryName;
    }

    public String getTranslationKey() {
        return this.translationKey;
    }

    public Category getCategory() {
        return this.category;
    }

    public int getPriority() {
        return this.priority;
    }

    @Nullable
    public ToDoubleFunction<VerticalBiomeSample> getSelectionRule() {
        return this.selectionRule;
    }

    @Nullable
    public Consumer<VerticalBiomeGenerationContext> getFeature(Stage stage) {
        return this.features.get((Object)stage);
    }

    public static final class Builder {
        private final ResourceLocation registryName;
        private String translationKey;
        private Category category = Category.CAVE;
        private int priority;
        private ToDoubleFunction<VerticalBiomeSample> selectionRule;
        private final Map<Stage, Consumer<VerticalBiomeGenerationContext>> features = new EnumMap<Stage, Consumer<VerticalBiomeGenerationContext>>(Stage.class);

        private Builder(ResourceLocation registryName) {
            this.registryName = Objects.requireNonNull(registryName, "registryName");
            if (registryName.toString().length() > 256) {
                throw new IllegalArgumentException("Vertical biome ID exceeds 256 characters");
            }
            this.translationKey = "biome." + registryName.func_110624_b() + "." + registryName.func_110623_a();
        }

        public Builder translationKey(String value) {
            if (Objects.requireNonNull(value, "translationKey").isEmpty()) {
                throw new IllegalArgumentException("Translation key must contain text");
            }
            this.translationKey = value;
            return this;
        }

        public Builder category(Category value) {
            this.category = Objects.requireNonNull(value, "category");
            return this;
        }

        public Builder priority(int value) {
            this.priority = value;
            return this;
        }

        public Builder selectionRule(ToDoubleFunction<VerticalBiomeSample> value) {
            this.selectionRule = Objects.requireNonNull(value, "selectionRule");
            return this;
        }

        public Builder feature(Stage stage, Consumer<VerticalBiomeGenerationContext> value) {
            this.features.put(Objects.requireNonNull(stage, "stage"), Objects.requireNonNull(value, "feature"));
            return this;
        }

        public VerticalBiomeDefinition build() {
            return new VerticalBiomeDefinition(this);
        }
    }

    public static enum Stage {
        LOCAL_MODIFICATIONS,
        UNDERGROUND_DECORATION,
        VEGETATION;

    }

    public static enum Category {
        CAVE,
        SURFACE,
        MOUNTAIN,
        NETHER;

    }
}

