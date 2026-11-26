package com.canoestudio.retrofuturecore.common.world.biome;

import java.util.LinkedHashMap;
import java.util.Map;

import com.canoestudio.retrofuturecore.api.biome.VerticalBiomeDefinition;
import com.canoestudio.retrofuturecore.api.biome.VerticalBiomeSample;
import com.canoestudio.retrofuturecore.common.world.terrain.RFCModernWorldgenData;
import com.canoestudio.retrofuturecore.common.world.terrain.RFCNoiseRouter;

public final class RFCVerticalBiomeSampler {
    private static final int MAX_CACHED_CHUNKS = 256;
    private static final double[] TEMPERATURE_THRESHOLDS = {
            -0.45D, -0.15D, 0.2D, 0.55D
    };
    private static final double[] HUMIDITY_THRESHOLDS = {
            -0.35D, -0.1D, 0.1D, 0.3D
    };
    private static final double[] EROSION_THRESHOLDS = {
            -0.78D, -0.375D, -0.2225D, 0.05D, 0.45D, 0.55D
    };
    private static final double COAST_START = -0.19D;
    private static final double NEAR_INLAND_START = -0.11D;
    private static final double MID_INLAND_START = 0.03D;
    private static final double FAR_INLAND_START = 0.3D;

    private static final double VALLEY_END = 0.05D;
    private static final double LOW_END = 0.26666668D;
    private static final double MID_END = 0.4D;
    private static final double HIGH_END = 0.56666666D;
    private static final double PEAK_END = 0.7666667D;
    private static final double OUTER_HIGH_END = 0.93333334D;

    private final RFCNoiseRouter router;
    private final RFCModernWorldgenData worldgenData;
    private final Map<Long, RFCVerticalBiomeData> chunkCache =
            new LinkedHashMap<Long, RFCVerticalBiomeData>(MAX_CACHED_CHUNKS, 0.75F, true) {
                @Override
                protected boolean removeEldestEntry(Map.Entry<Long, RFCVerticalBiomeData> eldest) {
                    return size() > MAX_CACHED_CHUNKS;
                }
            };

    public RFCVerticalBiomeSampler(RFCModernWorldgenData worldgenData) {
        this.worldgenData = worldgenData;
        router = worldgenData.router();
    }

    public RFCVerticalBiomeData sampleChunk(int chunkX, int chunkZ) {
        long key = chunkKey(chunkX, chunkZ);
        synchronized (chunkCache) {
            RFCVerticalBiomeData cached = chunkCache.get(key);
            if (cached != null) {
                return cached;
            }
        }
        RFCVerticalBiomeData generated = generateChunk(chunkX, chunkZ);
        synchronized (chunkCache) {
            RFCVerticalBiomeData cached = chunkCache.get(key);
            if (cached != null) {
                return cached;
            }
            chunkCache.put(key, generated);
        }
        return generated;
    }

    public RFCVerticalBiome sampleNoiseBiome(int quartX, int quartY, int quartZ) {
        return sampleAtBlock(quartX * RFCVerticalBiomeData.CELL_SIZE,
                quartY * RFCVerticalBiomeData.CELL_SIZE,
                quartZ * RFCVerticalBiomeData.CELL_SIZE);
    }

    private RFCVerticalBiomeData generateChunk(int chunkX, int chunkZ) {
        int[] sampled = new int[RFCVerticalBiomeData.ENTRY_COUNT];
        int startX = chunkX << 4;
        int startZ = chunkZ << 4;
        for (int cellX = 0; cellX < RFCVerticalBiomeData.CELLS_X; cellX++) {
            int blockX = startX + cellX * RFCVerticalBiomeData.CELL_SIZE;
            for (int cellZ = 0; cellZ < RFCVerticalBiomeData.CELLS_Z; cellZ++) {
                int blockZ = startZ + cellZ * RFCVerticalBiomeData.CELL_SIZE;
                ColumnClimate climate = sampleColumnClimate(blockX, blockZ);
                for (int cellY = 0; cellY < RFCVerticalBiomeData.CELLS_Y; cellY++) {
                    int blockY = RFCModernWorldgenData.MIN_Y
                            + cellY * RFCVerticalBiomeData.CELL_SIZE;
                    sampled[RFCVerticalBiomeData.index(cellX, cellY, cellZ)] =
                            sampleAtBlock(blockX, blockY, blockZ, climate).id();
                }
            }
        }
        return new RFCVerticalBiomeData(sampled);
    }

    private RFCVerticalBiome sampleAtBlock(int blockX, int blockY, int blockZ) {
        return sampleAtBlock(blockX, blockY, blockZ, sampleColumnClimate(blockX, blockZ));
    }

    private RFCVerticalBiome sampleAtBlock(int blockX, int blockY, int blockZ,
                                           ColumnClimate climate) {
        if (blockY < RFCModernWorldgenData.MIN_Y
                || blockY >= RFCModernWorldgenData.MIN_Y + RFCModernWorldgenData.HEIGHT) {
            return RFCVerticalBiome.NONE;
        }
        climate.blockY = blockY;
        climate.depthSampled = false;
        RFCVerticalBiome selected = climate.surfaceBiome;
        double bestFitness = Double.POSITIVE_INFINITY;
        int priority = Integer.MIN_VALUE;
        for (RFCVerticalBiome biome : RFCVerticalBiome.samplingEntries()) {
            VerticalBiomeDefinition definition = biome.definition();
            if (definition.getCategory() == VerticalBiomeDefinition.Category.NETHER) continue;
            double fitness = definition.getSelectionRule().applyAsDouble(climate);
            if (!Double.isFinite(fitness) || fitness < 0.0D) {
                continue;
            }
            double depth = climate.getDepth();
            double surfaceFitness = Math.min(square(depth), square(depth - 1.0D));
            if (fitness < surfaceFitness && (definition.getPriority() > priority
                    || definition.getPriority() == priority && fitness < bestFitness)) {
                bestFitness = fitness;
                priority = definition.getPriority();
                selected = biome;
            }
        }
        return selected;
    }

    private ColumnClimate sampleColumnClimate(int blockX, int blockZ) {
        double temperature = quantize(router.temperature.sample(blockX, 0, blockZ));
        double humidity = quantize(router.vegetation.sample(blockX, 0, blockZ));
        double continentalness = quantize(router.continents.sample(blockX, 0, blockZ));
        double erosion = quantize(router.erosion.sample(blockX, 0, blockZ));
        double weirdness = quantize(router.ridges.sample(blockX, 0, blockZ));
        return new ColumnClimate(blockX, blockZ, temperature, humidity,
                continentalness, erosion, weirdness,
                worldgenData.preliminarySurfaceLevel(blockX, blockZ),
                sampleSurfaceBiome(temperature, humidity, continentalness, erosion, weirdness));
    }

    private static long chunkKey(int chunkX, int chunkZ) {
        return chunkX & 0xFFFFFFFFL | (long) chunkZ << 32;
    }

    private static RFCVerticalBiome sampleSurfaceBiome(double temperature, double humidity,
                                                        double continentalness, double erosion,
                                                        double weirdness) {
        if (continentalness < COAST_START) {
            return RFCVerticalBiome.NONE;
        }

        int temperatureIndex = index(temperature, TEMPERATURE_THRESHOLDS);
        int humidityIndex = index(humidity, HUMIDITY_THRESHOLDS);
        int erosionIndex = index(erosion, EROSION_THRESHOLDS);
        int continentalnessIndex = continentalnessIndex(continentalness);
        Slice slice = slice(weirdness);

        switch (slice) {
            case PEAKS:
                return samplePeaks(temperatureIndex, humidityIndex, continentalnessIndex,
                        erosionIndex, weirdness);
            case HIGH:
                return sampleHigh(temperatureIndex, humidityIndex, continentalnessIndex,
                        erosionIndex, weirdness);
            case MID:
                return sampleMid(temperatureIndex, humidityIndex, continentalnessIndex,
                        erosionIndex, weirdness);
            case LOW:
                return sampleLow(temperatureIndex, humidityIndex, continentalnessIndex,
                        erosionIndex, weirdness);
            default:
                return RFCVerticalBiome.NONE;
        }
    }

    private static RFCVerticalBiome samplePeaks(int temperature, int humidity,
                                                 int continentalness, int erosion,
                                                 double weirdness) {
        if (erosion == 0) {
            return pickPeak(temperature, weirdness);
        }
        if (erosion == 1) {
            return continentalness >= Continentalness.MID.ordinal()
                    ? pickPeak(temperature, weirdness)
                    : temperature == 0 ? pickSlope(temperature, humidity, weirdness)
                    : RFCVerticalBiome.NONE;
        }
        if (erosion == 2 && continentalness >= Continentalness.MID.ordinal()
                || erosion == 3 && continentalness == Continentalness.FAR.ordinal()) {
            return pickPlateau(temperature, humidity, weirdness);
        }
        return RFCVerticalBiome.NONE;
    }

    private static RFCVerticalBiome sampleHigh(int temperature, int humidity,
                                                int continentalness, int erosion,
                                                double weirdness) {
        if (erosion == 0) {
            if (continentalness == Continentalness.NEAR.ordinal()) {
                return pickSlope(temperature, humidity, weirdness);
            }
            if (continentalness >= Continentalness.MID.ordinal()) {
                return pickPeak(temperature, weirdness);
            }
        } else if (erosion == 1) {
            if (continentalness == Continentalness.NEAR.ordinal() && temperature == 0
                    || continentalness >= Continentalness.MID.ordinal()) {
                return pickSlope(temperature, humidity, weirdness);
            }
        } else if (erosion == 2 && continentalness >= Continentalness.MID.ordinal()
                || erosion == 3 && continentalness == Continentalness.FAR.ordinal()) {
            return pickPlateau(temperature, humidity, weirdness);
        }
        return RFCVerticalBiome.NONE;
    }

    private static RFCVerticalBiome sampleMid(int temperature, int humidity,
                                               int continentalness, int erosion,
                                               double weirdness) {
        if (erosion == 0 && continentalness >= Continentalness.NEAR.ordinal()) {
            return pickSlope(temperature, humidity, weirdness);
        }
        if (erosion == 1) {
            if (temperature == 0 && continentalness >= Continentalness.NEAR.ordinal()) {
                return pickSlope(temperature, humidity, weirdness);
            }
            if (continentalness == Continentalness.FAR.ordinal()) {
                return pickPlateau(temperature, humidity, weirdness);
            }
        }
        if (erosion == 2 && continentalness == Continentalness.FAR.ordinal()) {
            return pickPlateau(temperature, humidity, weirdness);
        }
        return RFCVerticalBiome.NONE;
    }

    private static RFCVerticalBiome sampleLow(int temperature, int humidity,
                                               int continentalness, int erosion,
                                               double weirdness) {
        return temperature == 0 && erosion <= 1
                && continentalness >= Continentalness.MID.ordinal()
                ? pickSlope(temperature, humidity, weirdness)
                : RFCVerticalBiome.NONE;
    }

    private static RFCVerticalBiome pickPeak(int temperature, double weirdness) {
        if (temperature <= 2) {
            return weirdness < 0.0D
                    ? RFCVerticalBiome.JAGGED_PEAKS : RFCVerticalBiome.FROZEN_PEAKS;
        }
        return temperature == 3 ? RFCVerticalBiome.STONY_PEAKS : RFCVerticalBiome.NONE;
    }

    private static RFCVerticalBiome pickSlope(int temperature, int humidity,
                                               double weirdness) {
        if (temperature >= 3) {
            return pickPlateau(temperature, humidity, weirdness);
        }
        return humidity <= 1
                ? RFCVerticalBiome.SNOWY_SLOPES : RFCVerticalBiome.GROVE;
    }

    private static RFCVerticalBiome pickPlateau(int temperature, int humidity,
                                                 double weirdness) {
        if (weirdness < 0.0D) {
            if (temperature == 1 && humidity <= 1
                    || temperature == 2 && humidity <= 3) {
                return RFCVerticalBiome.MEADOW;
            }
        } else if (temperature == 1 && humidity >= 1 && humidity <= 3) {
            return RFCVerticalBiome.MEADOW;
        }
        return RFCVerticalBiome.NONE;
    }

    private static int index(double value, double[] thresholds) {
        for (int index = 0; index < thresholds.length; index++) {
            if (value < thresholds[index]) {
                return index;
            }
        }
        return thresholds.length;
    }

    private static int continentalnessIndex(double continentalness) {
        if (continentalness < NEAR_INLAND_START) {
            return Continentalness.COAST.ordinal();
        }
        if (continentalness < MID_INLAND_START) {
            return Continentalness.NEAR.ordinal();
        }
        if (continentalness < FAR_INLAND_START) {
            return Continentalness.MID.ordinal();
        }
        return Continentalness.FAR.ordinal();
    }

    private static Slice slice(double weirdness) {
        double absolute = Math.abs(weirdness);
        if (absolute < VALLEY_END) {
            return Slice.VALLEY;
        }
        if (absolute < LOW_END) {
            return Slice.LOW;
        }
        if (absolute < MID_END || absolute >= OUTER_HIGH_END) {
            return Slice.MID;
        }
        if (absolute < HIGH_END || absolute >= PEAK_END) {
            return Slice.HIGH;
        }
        return Slice.PEAKS;
    }

    private static double square(double value) {
        return value * value;
    }

    private double sampleDepth(int blockX, double blockY, int blockZ) {
        int lowerY = (int) Math.floor(blockY);
        int upperY = Math.min(lowerY + 1,
                RFCModernWorldgenData.MIN_Y + RFCModernWorldgenData.HEIGHT - 1);
        double lower = router.depth.sample(blockX, lowerY, blockZ);
        if (upperY == lowerY) {
            return lower;
        }
        double upper = router.depth.sample(blockX, upperY, blockZ);
        return lower + (blockY - lowerY) * (upper - lower);
    }

    private static double quantize(double value) {
        return (long) ((float) value * 10000.0F) / 10000.0D;
    }

    private final class ColumnClimate implements VerticalBiomeSample {
        private final int blockX;
        private final int blockZ;
        private final double temperature;
        private final double humidity;
        private final double continentalness;
        private final double erosion;
        private final double weirdness;
        private final int surfaceY;
        private final RFCVerticalBiome surfaceBiome;
        private int blockY;
        private boolean depthSampled;
        private double depth;

        private ColumnClimate(int blockX, int blockZ, double temperature,
                              double humidity, double continentalness,
                              double erosion, double weirdness, int surfaceY,
                              RFCVerticalBiome surfaceBiome) {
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
        public long getWorldSeed() { return worldgenData.worldSeed(); }

        @Override
        public int getX() { return blockX; }

        @Override
        public int getY() { return blockY; }

        @Override
        public int getZ() { return blockZ; }

        @Override
        public int getSurfaceY() { return surfaceY; }

        @Override
        public double getTemperature() { return temperature; }

        @Override
        public double getHumidity() { return humidity; }

        @Override
        public double getContinentalness() { return continentalness; }

        @Override
        public double getErosion() { return erosion; }

        @Override
        public double getWeirdness() { return weirdness; }

        @Override
        public double getDepth() {
            if (!depthSampled) {
                depth = quantize(sampleDepth(blockX, blockY, blockZ));
                depthSampled = true;
            }
            return depth;
        }
    }

    private enum Continentalness {
        COAST,
        NEAR,
        MID,
        FAR
    }

    private enum Slice {
        VALLEY,
        LOW,
        MID,
        HIGH,
        PEAKS
    }
}
