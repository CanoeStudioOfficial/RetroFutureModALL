/*
 * Decompiled with CFR 0.152.
 */
package xy177.farmersfuturedelight.common.world.biome;

import java.util.LinkedHashMap;
import java.util.Map;
import xy177.farmersfuturedelight.api.biome.VerticalBiomeDefinition;
import xy177.farmersfuturedelight.api.biome.VerticalBiomeSample;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeData;
import xy177.farmersfuturedelight.common.world.terrain.FFDModernWorldgenData;
import xy177.farmersfuturedelight.common.world.terrain.FFDNoiseRouter;

public final class FFDVerticalBiomeSampler {
    private static final int MAX_CACHED_CHUNKS = 256;
    private static final double[] TEMPERATURE_THRESHOLDS = new double[]{-0.45, -0.15, 0.2, 0.55};
    private static final double[] HUMIDITY_THRESHOLDS = new double[]{-0.35, -0.1, 0.1, 0.3};
    private static final double[] EROSION_THRESHOLDS = new double[]{-0.78, -0.375, -0.2225, 0.05, 0.45, 0.55};
    private static final double COAST_START = -0.19;
    private static final double NEAR_INLAND_START = -0.11;
    private static final double MID_INLAND_START = 0.03;
    private static final double FAR_INLAND_START = 0.3;
    private static final double VALLEY_END = 0.05;
    private static final double LOW_END = 0.26666668;
    private static final double MID_END = 0.4;
    private static final double HIGH_END = 0.56666666;
    private static final double PEAK_END = 0.7666667;
    private static final double OUTER_HIGH_END = 0.93333334;
    private final FFDNoiseRouter router;
    private final FFDModernWorldgenData worldgenData;
    private final Map<Long, FFDVerticalBiomeData> chunkCache = new LinkedHashMap<Long, FFDVerticalBiomeData>(256, 0.75f, true){

        @Override
        protected boolean removeEldestEntry(Map.Entry<Long, FFDVerticalBiomeData> eldest) {
            return this.size() > 256;
        }
    };

    public FFDVerticalBiomeSampler(FFDModernWorldgenData worldgenData) {
        this.worldgenData = worldgenData;
        this.router = worldgenData.router();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public FFDVerticalBiomeData sampleChunk(int chunkX, int chunkZ) {
        long key = FFDVerticalBiomeSampler.chunkKey(chunkX, chunkZ);
        Map<Long, FFDVerticalBiomeData> map = this.chunkCache;
        synchronized (map) {
            FFDVerticalBiomeData cached = this.chunkCache.get(key);
            if (cached != null) {
                return cached;
            }
        }
        FFDVerticalBiomeData generated = this.generateChunk(chunkX, chunkZ);
        Map<Long, FFDVerticalBiomeData> map2 = this.chunkCache;
        synchronized (map2) {
            FFDVerticalBiomeData cached = this.chunkCache.get(key);
            if (cached != null) {
                return cached;
            }
            this.chunkCache.put(key, generated);
        }
        return generated;
    }

    public FFDVerticalBiome sampleNoiseBiome(int quartX, int quartY, int quartZ) {
        return this.sampleAtBlock(quartX * 4, quartY * 4, quartZ * 4);
    }

    private FFDVerticalBiomeData generateChunk(int chunkX, int chunkZ) {
        int[] sampled = new int[1536];
        int startX = chunkX << 4;
        int startZ = chunkZ << 4;
        for (int cellX = 0; cellX < 4; ++cellX) {
            int blockX = startX + cellX * 4;
            for (int cellZ = 0; cellZ < 4; ++cellZ) {
                int blockZ = startZ + cellZ * 4;
                ColumnClimate climate = this.sampleColumnClimate(blockX, blockZ);
                for (int cellY = 0; cellY < 96; ++cellY) {
                    int blockY = -64 + cellY * 4;
                    sampled[FFDVerticalBiomeData.index((int)cellX, (int)cellY, (int)cellZ)] = this.sampleAtBlock(blockX, blockY, blockZ, climate).id();
                }
            }
        }
        return new FFDVerticalBiomeData(sampled);
    }

    private FFDVerticalBiome sampleAtBlock(int blockX, int blockY, int blockZ) {
        return this.sampleAtBlock(blockX, blockY, blockZ, this.sampleColumnClimate(blockX, blockZ));
    }

    private FFDVerticalBiome sampleAtBlock(int blockX, int blockY, int blockZ, ColumnClimate climate) {
        if (blockY < -64 || blockY >= 320) {
            return FFDVerticalBiome.NONE;
        }
        climate.blockY = blockY;
        climate.depthSampled = false;
        FFDVerticalBiome selected = climate.surfaceBiome;
        double bestFitness = Double.POSITIVE_INFINITY;
        int priority = Integer.MIN_VALUE;
        for (FFDVerticalBiome biome : FFDVerticalBiome.samplingEntries()) {
            double depth;
            double surfaceFitness;
            double fitness;
            VerticalBiomeDefinition definition = biome.definition();
            if (definition.getCategory() == VerticalBiomeDefinition.Category.NETHER || !Double.isFinite(fitness = definition.getSelectionRule().applyAsDouble(climate)) || fitness < 0.0 || !(fitness < (surfaceFitness = Math.min(FFDVerticalBiomeSampler.square(depth = climate.getDepth()), FFDVerticalBiomeSampler.square(depth - 1.0)))) || definition.getPriority() <= priority && (definition.getPriority() != priority || !(fitness < bestFitness))) continue;
            bestFitness = fitness;
            priority = definition.getPriority();
            selected = biome;
        }
        return selected;
    }

    private ColumnClimate sampleColumnClimate(int blockX, int blockZ) {
        double temperature = FFDVerticalBiomeSampler.quantize(this.router.temperature.sample(blockX, 0, blockZ));
        double humidity = FFDVerticalBiomeSampler.quantize(this.router.vegetation.sample(blockX, 0, blockZ));
        double continentalness = FFDVerticalBiomeSampler.quantize(this.router.continents.sample(blockX, 0, blockZ));
        double erosion = FFDVerticalBiomeSampler.quantize(this.router.erosion.sample(blockX, 0, blockZ));
        double weirdness = FFDVerticalBiomeSampler.quantize(this.router.ridges.sample(blockX, 0, blockZ));
        return new ColumnClimate(blockX, blockZ, temperature, humidity, continentalness, erosion, weirdness, this.worldgenData.preliminarySurfaceLevel(blockX, blockZ), FFDVerticalBiomeSampler.sampleSurfaceBiome(temperature, humidity, continentalness, erosion, weirdness));
    }

    private static long chunkKey(int chunkX, int chunkZ) {
        return (long)chunkX & 0xFFFFFFFFL | (long)chunkZ << 32;
    }

    private static FFDVerticalBiome sampleSurfaceBiome(double temperature, double humidity, double continentalness, double erosion, double weirdness) {
        if (continentalness < -0.19) {
            return FFDVerticalBiome.NONE;
        }
        int temperatureIndex = FFDVerticalBiomeSampler.index(temperature, TEMPERATURE_THRESHOLDS);
        int humidityIndex = FFDVerticalBiomeSampler.index(humidity, HUMIDITY_THRESHOLDS);
        int erosionIndex = FFDVerticalBiomeSampler.index(erosion, EROSION_THRESHOLDS);
        int continentalnessIndex = FFDVerticalBiomeSampler.continentalnessIndex(continentalness);
        Slice slice = FFDVerticalBiomeSampler.slice(weirdness);
        switch (slice) {
            case PEAKS: {
                return FFDVerticalBiomeSampler.samplePeaks(temperatureIndex, humidityIndex, continentalnessIndex, erosionIndex, weirdness);
            }
            case HIGH: {
                return FFDVerticalBiomeSampler.sampleHigh(temperatureIndex, humidityIndex, continentalnessIndex, erosionIndex, weirdness);
            }
            case MID: {
                return FFDVerticalBiomeSampler.sampleMid(temperatureIndex, humidityIndex, continentalnessIndex, erosionIndex, weirdness);
            }
            case LOW: {
                return FFDVerticalBiomeSampler.sampleLow(temperatureIndex, humidityIndex, continentalnessIndex, erosionIndex, weirdness);
            }
        }
        return FFDVerticalBiome.NONE;
    }

    private static FFDVerticalBiome samplePeaks(int temperature, int humidity, int continentalness, int erosion, double weirdness) {
        if (erosion == 0) {
            return FFDVerticalBiomeSampler.pickPeak(temperature, weirdness);
        }
        if (erosion == 1) {
            return continentalness >= Continentalness.MID.ordinal() ? FFDVerticalBiomeSampler.pickPeak(temperature, weirdness) : (temperature == 0 ? FFDVerticalBiomeSampler.pickSlope(temperature, humidity, weirdness) : FFDVerticalBiome.NONE);
        }
        if (erosion == 2 && continentalness >= Continentalness.MID.ordinal() || erosion == 3 && continentalness == Continentalness.FAR.ordinal()) {
            return FFDVerticalBiomeSampler.pickPlateau(temperature, humidity, weirdness);
        }
        return FFDVerticalBiome.NONE;
    }

    private static FFDVerticalBiome sampleHigh(int temperature, int humidity, int continentalness, int erosion, double weirdness) {
        if (erosion == 0) {
            if (continentalness == Continentalness.NEAR.ordinal()) {
                return FFDVerticalBiomeSampler.pickSlope(temperature, humidity, weirdness);
            }
            if (continentalness >= Continentalness.MID.ordinal()) {
                return FFDVerticalBiomeSampler.pickPeak(temperature, weirdness);
            }
        } else if (erosion == 1) {
            if (continentalness == Continentalness.NEAR.ordinal() && temperature == 0 || continentalness >= Continentalness.MID.ordinal()) {
                return FFDVerticalBiomeSampler.pickSlope(temperature, humidity, weirdness);
            }
        } else if (erosion == 2 && continentalness >= Continentalness.MID.ordinal() || erosion == 3 && continentalness == Continentalness.FAR.ordinal()) {
            return FFDVerticalBiomeSampler.pickPlateau(temperature, humidity, weirdness);
        }
        return FFDVerticalBiome.NONE;
    }

    private static FFDVerticalBiome sampleMid(int temperature, int humidity, int continentalness, int erosion, double weirdness) {
        if (erosion == 0 && continentalness >= Continentalness.NEAR.ordinal()) {
            return FFDVerticalBiomeSampler.pickSlope(temperature, humidity, weirdness);
        }
        if (erosion == 1) {
            if (temperature == 0 && continentalness >= Continentalness.NEAR.ordinal()) {
                return FFDVerticalBiomeSampler.pickSlope(temperature, humidity, weirdness);
            }
            if (continentalness == Continentalness.FAR.ordinal()) {
                return FFDVerticalBiomeSampler.pickPlateau(temperature, humidity, weirdness);
            }
        }
        if (erosion == 2 && continentalness == Continentalness.FAR.ordinal()) {
            return FFDVerticalBiomeSampler.pickPlateau(temperature, humidity, weirdness);
        }
        return FFDVerticalBiome.NONE;
    }

    private static FFDVerticalBiome sampleLow(int temperature, int humidity, int continentalness, int erosion, double weirdness) {
        return temperature == 0 && erosion <= 1 && continentalness >= Continentalness.MID.ordinal() ? FFDVerticalBiomeSampler.pickSlope(temperature, humidity, weirdness) : FFDVerticalBiome.NONE;
    }

    private static FFDVerticalBiome pickPeak(int temperature, double weirdness) {
        if (temperature <= 2) {
            return weirdness < 0.0 ? FFDVerticalBiome.JAGGED_PEAKS : FFDVerticalBiome.FROZEN_PEAKS;
        }
        return temperature == 3 ? FFDVerticalBiome.STONY_PEAKS : FFDVerticalBiome.NONE;
    }

    private static FFDVerticalBiome pickSlope(int temperature, int humidity, double weirdness) {
        if (temperature >= 3) {
            return FFDVerticalBiomeSampler.pickPlateau(temperature, humidity, weirdness);
        }
        return humidity <= 1 ? FFDVerticalBiome.SNOWY_SLOPES : FFDVerticalBiome.GROVE;
    }

    private static FFDVerticalBiome pickPlateau(int temperature, int humidity, double weirdness) {
        if (weirdness < 0.0 ? temperature == 1 && humidity <= 1 || temperature == 2 && humidity <= 3 : temperature == 1 && humidity >= 1 && humidity <= 3) {
            return FFDVerticalBiome.MEADOW;
        }
        return FFDVerticalBiome.NONE;
    }

    private static int index(double value, double[] thresholds) {
        for (int index = 0; index < thresholds.length; ++index) {
            if (!(value < thresholds[index])) continue;
            return index;
        }
        return thresholds.length;
    }

    private static int continentalnessIndex(double continentalness) {
        if (continentalness < -0.11) {
            return Continentalness.COAST.ordinal();
        }
        if (continentalness < 0.03) {
            return Continentalness.NEAR.ordinal();
        }
        if (continentalness < 0.3) {
            return Continentalness.MID.ordinal();
        }
        return Continentalness.FAR.ordinal();
    }

    private static Slice slice(double weirdness) {
        double absolute = Math.abs(weirdness);
        if (absolute < 0.05) {
            return Slice.VALLEY;
        }
        if (absolute < 0.26666668) {
            return Slice.LOW;
        }
        if (absolute < 0.4 || absolute >= 0.93333334) {
            return Slice.MID;
        }
        if (absolute < 0.56666666 || absolute >= 0.7666667) {
            return Slice.HIGH;
        }
        return Slice.PEAKS;
    }

    private static double square(double value) {
        return value * value;
    }

    private double sampleDepth(int blockX, double blockY, int blockZ) {
        int lowerY = (int)Math.floor(blockY);
        int upperY = Math.min(lowerY + 1, 319);
        double lower = this.router.depth.sample(blockX, lowerY, blockZ);
        if (upperY == lowerY) {
            return lower;
        }
        double upper = this.router.depth.sample(blockX, upperY, blockZ);
        return lower + (blockY - (double)lowerY) * (upper - lower);
    }

    private static double quantize(double value) {
        return (double)((long)((float)value * 10000.0f)) / 10000.0;
    }

    private static enum Slice {
        VALLEY,
        LOW,
        MID,
        HIGH,
        PEAKS;

    }

    private static enum Continentalness {
        COAST,
        NEAR,
        MID,
        FAR;

    }

    private final class ColumnClimate
    implements VerticalBiomeSample {
        private final int blockX;
        private final int blockZ;
        private final double temperature;
        private final double humidity;
        private final double continentalness;
        private final double erosion;
        private final double weirdness;
        private final int surfaceY;
        private final FFDVerticalBiome surfaceBiome;
        private int blockY;
        private boolean depthSampled;
        private double depth;

        private ColumnClimate(int blockX, int blockZ, double temperature, double humidity, double continentalness, double erosion, double weirdness, int surfaceY, FFDVerticalBiome surfaceBiome) {
            this.blockX = blockX;
            this.blockZ = blockZ;
            this.temperature = temperature;
            this.humidity = humidity;
            this.continentalness = continentalness;
            this.erosion = erosion;
            this.weirdness = weirdness;
            this.surfaceY = surfaceY;
            this.surfaceBiome = surfaceBiome;
        }

        @Override
        public long getWorldSeed() {
            return FFDVerticalBiomeSampler.this.worldgenData.worldSeed();
        }

        @Override
        public int getX() {
            return this.blockX;
        }

        @Override
        public int getY() {
            return this.blockY;
        }

        @Override
        public int getZ() {
            return this.blockZ;
        }

        @Override
        public int getSurfaceY() {
            return this.surfaceY;
        }

        @Override
        public double getTemperature() {
            return this.temperature;
        }

        @Override
        public double getHumidity() {
            return this.humidity;
        }

        @Override
        public double getContinentalness() {
            return this.continentalness;
        }

        @Override
        public double getErosion() {
            return this.erosion;
        }

        @Override
        public double getWeirdness() {
            return this.weirdness;
        }

        @Override
        public double getDepth() {
            if (!this.depthSampled) {
                this.depth = FFDVerticalBiomeSampler.quantize(FFDVerticalBiomeSampler.this.sampleDepth(this.blockX, this.blockY, this.blockZ));
                this.depthSampled = true;
            }
            return this.depth;
        }
    }
}

