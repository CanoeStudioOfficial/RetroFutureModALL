/*
 * Decompiled with CFR 0.152.
 */
package xy177.farmersfuturedelight.common.world.biome;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import xy177.farmersfuturedelight.common.world.biome.FFDModernBiomeResolver;

final class FFDModernSurfaceBiomeMap {
    private static final Range FULL = FFDModernSurfaceBiomeMap.range(-1.0f, 1.0f);
    private static final Range[] TEMPERATURES = FFDModernSurfaceBiomeMap.ranges(-1.0f, -0.45f, -0.15f, 0.2f, 0.55f, 1.0f);
    private static final Range[] HUMIDITIES = FFDModernSurfaceBiomeMap.ranges(-1.0f, -0.35f, -0.1f, 0.1f, 0.3f, 1.0f);
    private static final Range[] EROSIONS = FFDModernSurfaceBiomeMap.ranges(-1.0f, -0.78f, -0.375f, -0.2225f, 0.05f, 0.45f, 0.55f, 1.0f);
    private static final Range[] CONTINENTALNESS = new Range[]{FFDModernSurfaceBiomeMap.range(-0.19f, -0.11f), FFDModernSurfaceBiomeMap.range(-0.11f, 0.03f), FFDModernSurfaceBiomeMap.range(0.03f, 0.3f), FFDModernSurfaceBiomeMap.range(0.3f, 1.0f)};
    private static final float[] WEIRDNESS_BOUNDARIES = new float[]{-1.0f, -0.93333334f, -0.7666667f, -0.56666666f, -0.4f, -0.26666668f, -0.05f, 0.05f, 0.26666668f, 0.4f, 0.56666666f, 0.7666667f, 0.93333334f, 1.0f};
    private static final Range[] WEIRDNESS = FFDModernSurfaceBiomeMap.ranges(WEIRDNESS_BOUNDARIES);
    private static final Range MUSHROOM_FIELDS = FFDModernSurfaceBiomeMap.range(-1.2f, -1.05f);
    private static final Range DEEP_OCEAN = FFDModernSurfaceBiomeMap.range(-1.05f, -0.455f);
    private static final Range OCEAN = FFDModernSurfaceBiomeMap.range(-0.455f, -0.19f);
    private static final Range COAST = CONTINENTALNESS[0];
    private static final Range INLAND = FFDModernSurfaceBiomeMap.range(-0.11f, 0.55f);
    private static final Range NEAR_INLAND = CONTINENTALNESS[1];
    private static final Range MID_INLAND = CONTINENTALNESS[2];
    private static final Range FAR_INLAND = CONTINENTALNESS[3];
    private static final Range FROZEN = TEMPERATURES[0];
    private static final Range UNFROZEN = FFDModernSurfaceBiomeMap.span(TEMPERATURES[1], TEMPERATURES[4]);
    private static final FFDModernBiomeResolver.ModernBiome[][] OCEANS = new FFDModernBiomeResolver.ModernBiome[][]{{FFDModernBiomeResolver.ModernBiome.DEEP_FROZEN_OCEAN, FFDModernBiomeResolver.ModernBiome.DEEP_COLD_OCEAN, FFDModernBiomeResolver.ModernBiome.DEEP_OCEAN, FFDModernBiomeResolver.ModernBiome.DEEP_LUKEWARM_OCEAN, FFDModernBiomeResolver.ModernBiome.WARM_OCEAN}, {FFDModernBiomeResolver.ModernBiome.FROZEN_OCEAN, FFDModernBiomeResolver.ModernBiome.COLD_OCEAN, FFDModernBiomeResolver.ModernBiome.OCEAN, FFDModernBiomeResolver.ModernBiome.LUKEWARM_OCEAN, FFDModernBiomeResolver.ModernBiome.WARM_OCEAN}};
    private static final FFDModernBiomeResolver.ModernBiome[][] MIDDLE_BIOMES = new FFDModernBiomeResolver.ModernBiome[][]{{FFDModernBiomeResolver.ModernBiome.SNOWY_PLAINS, FFDModernBiomeResolver.ModernBiome.SNOWY_PLAINS, FFDModernBiomeResolver.ModernBiome.SNOWY_PLAINS, FFDModernBiomeResolver.ModernBiome.SNOWY_TAIGA, FFDModernBiomeResolver.ModernBiome.TAIGA}, {FFDModernBiomeResolver.ModernBiome.PLAINS, FFDModernBiomeResolver.ModernBiome.PLAINS, FFDModernBiomeResolver.ModernBiome.FOREST, FFDModernBiomeResolver.ModernBiome.TAIGA, FFDModernBiomeResolver.ModernBiome.OLD_GROWTH_SPRUCE_TAIGA}, {FFDModernBiomeResolver.ModernBiome.FLOWER_FOREST, FFDModernBiomeResolver.ModernBiome.PLAINS, FFDModernBiomeResolver.ModernBiome.FOREST, FFDModernBiomeResolver.ModernBiome.BIRCH_FOREST, FFDModernBiomeResolver.ModernBiome.DARK_FOREST}, {FFDModernBiomeResolver.ModernBiome.SAVANNA, FFDModernBiomeResolver.ModernBiome.SAVANNA, FFDModernBiomeResolver.ModernBiome.FOREST, FFDModernBiomeResolver.ModernBiome.JUNGLE, FFDModernBiomeResolver.ModernBiome.JUNGLE}, {FFDModernBiomeResolver.ModernBiome.DESERT, FFDModernBiomeResolver.ModernBiome.DESERT, FFDModernBiomeResolver.ModernBiome.DESERT, FFDModernBiomeResolver.ModernBiome.DESERT, FFDModernBiomeResolver.ModernBiome.DESERT}};
    private static final FFDModernBiomeResolver.ModernBiome[][] MIDDLE_VARIANTS = new FFDModernBiomeResolver.ModernBiome[][]{{FFDModernBiomeResolver.ModernBiome.ICE_SPIKES, null, FFDModernBiomeResolver.ModernBiome.SNOWY_TAIGA, null, null}, {FFDModernBiomeResolver.ModernBiome.DAPPLED_FOREST, null, null, null, FFDModernBiomeResolver.ModernBiome.OLD_GROWTH_PINE_TAIGA}, {FFDModernBiomeResolver.ModernBiome.SUNFLOWER_PLAINS, null, null, FFDModernBiomeResolver.ModernBiome.OLD_GROWTH_BIRCH_FOREST, null}, {null, null, FFDModernBiomeResolver.ModernBiome.PLAINS, FFDModernBiomeResolver.ModernBiome.SPARSE_JUNGLE, FFDModernBiomeResolver.ModernBiome.BAMBOO_JUNGLE}, {null, null, null, null, null}};
    private static final FFDModernBiomeResolver.ModernBiome[][] PLATEAU_BIOMES = new FFDModernBiomeResolver.ModernBiome[][]{{FFDModernBiomeResolver.ModernBiome.SNOWY_PLAINS, FFDModernBiomeResolver.ModernBiome.SNOWY_PLAINS, FFDModernBiomeResolver.ModernBiome.SNOWY_PLAINS, FFDModernBiomeResolver.ModernBiome.SNOWY_TAIGA, FFDModernBiomeResolver.ModernBiome.SNOWY_TAIGA}, {FFDModernBiomeResolver.ModernBiome.MEADOW, FFDModernBiomeResolver.ModernBiome.MEADOW, FFDModernBiomeResolver.ModernBiome.FOREST, FFDModernBiomeResolver.ModernBiome.TAIGA, FFDModernBiomeResolver.ModernBiome.OLD_GROWTH_SPRUCE_TAIGA}, {FFDModernBiomeResolver.ModernBiome.MEADOW, FFDModernBiomeResolver.ModernBiome.MEADOW, FFDModernBiomeResolver.ModernBiome.MEADOW, FFDModernBiomeResolver.ModernBiome.MEADOW, FFDModernBiomeResolver.ModernBiome.PALE_GARDEN}, {FFDModernBiomeResolver.ModernBiome.SAVANNA_PLATEAU, FFDModernBiomeResolver.ModernBiome.SAVANNA_PLATEAU, FFDModernBiomeResolver.ModernBiome.FOREST, FFDModernBiomeResolver.ModernBiome.FOREST, FFDModernBiomeResolver.ModernBiome.JUNGLE}, {FFDModernBiomeResolver.ModernBiome.BADLANDS, FFDModernBiomeResolver.ModernBiome.BADLANDS, FFDModernBiomeResolver.ModernBiome.BADLANDS, FFDModernBiomeResolver.ModernBiome.WOODED_BADLANDS, FFDModernBiomeResolver.ModernBiome.WOODED_BADLANDS}};
    private static final FFDModernBiomeResolver.ModernBiome[][] PLATEAU_VARIANTS = new FFDModernBiomeResolver.ModernBiome[][]{{FFDModernBiomeResolver.ModernBiome.ICE_SPIKES, null, null, null, null}, {FFDModernBiomeResolver.ModernBiome.CHERRY_GROVE, null, FFDModernBiomeResolver.ModernBiome.MEADOW, FFDModernBiomeResolver.ModernBiome.MEADOW, FFDModernBiomeResolver.ModernBiome.OLD_GROWTH_PINE_TAIGA}, {FFDModernBiomeResolver.ModernBiome.CHERRY_GROVE, FFDModernBiomeResolver.ModernBiome.CHERRY_GROVE, FFDModernBiomeResolver.ModernBiome.FOREST, FFDModernBiomeResolver.ModernBiome.BIRCH_FOREST, null}, {null, null, null, null, null}, {FFDModernBiomeResolver.ModernBiome.ERODED_BADLANDS, FFDModernBiomeResolver.ModernBiome.ERODED_BADLANDS, null, null, null}};
    private static final FFDModernBiomeResolver.ModernBiome[][] SHATTERED_BIOMES = new FFDModernBiomeResolver.ModernBiome[][]{{FFDModernBiomeResolver.ModernBiome.WINDSWEPT_GRAVELLY_HILLS, FFDModernBiomeResolver.ModernBiome.WINDSWEPT_GRAVELLY_HILLS, FFDModernBiomeResolver.ModernBiome.WINDSWEPT_HILLS, FFDModernBiomeResolver.ModernBiome.WINDSWEPT_FOREST, FFDModernBiomeResolver.ModernBiome.WINDSWEPT_FOREST}, {FFDModernBiomeResolver.ModernBiome.WINDSWEPT_GRAVELLY_HILLS, FFDModernBiomeResolver.ModernBiome.WINDSWEPT_GRAVELLY_HILLS, FFDModernBiomeResolver.ModernBiome.WINDSWEPT_HILLS, FFDModernBiomeResolver.ModernBiome.WINDSWEPT_FOREST, FFDModernBiomeResolver.ModernBiome.WINDSWEPT_FOREST}, {FFDModernBiomeResolver.ModernBiome.WINDSWEPT_HILLS, FFDModernBiomeResolver.ModernBiome.WINDSWEPT_HILLS, FFDModernBiomeResolver.ModernBiome.WINDSWEPT_HILLS, FFDModernBiomeResolver.ModernBiome.WINDSWEPT_FOREST, FFDModernBiomeResolver.ModernBiome.WINDSWEPT_FOREST}, {null, null, null, null, null}, {null, null, null, null, null}};
    private static final List<Entry> ENTRIES = FFDModernSurfaceBiomeMap.buildEntries();
    private static final RTree INDEX = RTree.access$000(ENTRIES);

    private FFDModernSurfaceBiomeMap() {
    }

    static long quantize(double value) {
        return (long)((float)value * 10000.0f);
    }

    static long quantizeWeirdness(double value) {
        float sampled = (float)value;
        long quantized = FFDModernSurfaceBiomeMap.quantize(sampled);
        for (int i = 1; i < WEIRDNESS_BOUNDARIES.length - 1; ++i) {
            float boundary = WEIRDNESS_BOUNDARIES[i];
            if (quantized != FFDModernSurfaceBiomeMap.quantize(boundary)) continue;
            if (sampled > boundary) {
                return quantized + 1L;
            }
            if (!(sampled < boundary)) continue;
            return quantized - 1L;
        }
        return quantized;
    }

    static double unquantize(long value) {
        return (double)value / 10000.0;
    }

    static FFDModernBiomeResolver.ModernBiome select(long temperature, long humidity, long continentalness, long erosion, long weirdness) {
        return FFDModernSurfaceBiomeMap.select(temperature, humidity, continentalness, erosion, weirdness, false);
    }

    static FFDModernBiomeResolver.ModernBiome select(long temperature, long humidity, long continentalness, long erosion, long weirdness, boolean stableTies) {
        int temperatureIndex = FFDModernSurfaceBiomeMap.index(temperature, TEMPERATURES);
        if (continentalness <= MUSHROOM_FIELDS.max) {
            return FFDModernBiomeResolver.ModernBiome.MUSHROOM_FIELDS;
        }
        if (continentalness <= DEEP_OCEAN.max) {
            return OCEANS[0][temperatureIndex];
        }
        if (continentalness <= OCEAN.max) {
            return OCEANS[1][temperatureIndex];
        }
        return FFDModernSurfaceBiomeMap.INDEX.nearest(temperature, humidity, continentalness, erosion, weirdness, stableTies);
    }

    private static List<Entry> buildEntries() {
        ArrayList<Entry> entries = new ArrayList<Entry>();
        FFDModernSurfaceBiomeMap.addMidSlice(entries, WEIRDNESS[0]);
        FFDModernSurfaceBiomeMap.addHighSlice(entries, WEIRDNESS[1]);
        FFDModernSurfaceBiomeMap.addPeaks(entries, WEIRDNESS[2]);
        FFDModernSurfaceBiomeMap.addHighSlice(entries, WEIRDNESS[3]);
        FFDModernSurfaceBiomeMap.addMidSlice(entries, WEIRDNESS[4]);
        FFDModernSurfaceBiomeMap.addLowSlice(entries, WEIRDNESS[5]);
        FFDModernSurfaceBiomeMap.addValleys(entries, WEIRDNESS[6]);
        FFDModernSurfaceBiomeMap.addLowSlice(entries, WEIRDNESS[7]);
        FFDModernSurfaceBiomeMap.addMidSlice(entries, WEIRDNESS[8]);
        FFDModernSurfaceBiomeMap.addHighSlice(entries, WEIRDNESS[9]);
        FFDModernSurfaceBiomeMap.addPeaks(entries, WEIRDNESS[10]);
        FFDModernSurfaceBiomeMap.addHighSlice(entries, WEIRDNESS[11]);
        FFDModernSurfaceBiomeMap.addMidSlice(entries, WEIRDNESS[12]);
        return entries;
    }

    private static void addPeaks(List<Entry> entries, Range weirdness) {
        for (int temperature = 0; temperature < TEMPERATURES.length; ++temperature) {
            for (int humidity = 0; humidity < HUMIDITIES.length; ++humidity) {
                FFDModernBiomeResolver.ModernBiome middle = FFDModernSurfaceBiomeMap.pickMiddle(temperature, humidity, weirdness);
                FFDModernBiomeResolver.ModernBiome middleOrBadlands = FFDModernSurfaceBiomeMap.pickMiddleOrBadlands(temperature, humidity, weirdness);
                FFDModernBiomeResolver.ModernBiome middleBadlandsOrSlope = FFDModernSurfaceBiomeMap.pickMiddleBadlandsOrSlope(temperature, humidity, weirdness);
                FFDModernBiomeResolver.ModernBiome plateau = FFDModernSurfaceBiomeMap.pickPlateau(temperature, humidity, weirdness);
                FFDModernBiomeResolver.ModernBiome shattered = FFDModernSurfaceBiomeMap.pickShattered(temperature, humidity, weirdness);
                FFDModernBiomeResolver.ModernBiome shatteredOrSavanna = FFDModernSurfaceBiomeMap.maybeWindsweptSavanna(temperature, humidity, weirdness, shattered);
                FFDModernBiomeResolver.ModernBiome peak = FFDModernSurfaceBiomeMap.pickPeak(temperature, humidity, weirdness);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(COAST, FAR_INLAND), EROSIONS[0], weirdness, peak);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(COAST, NEAR_INLAND), EROSIONS[1], weirdness, middleBadlandsOrSlope);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(MID_INLAND, FAR_INLAND), EROSIONS[1], weirdness, peak);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(COAST, NEAR_INLAND), FFDModernSurfaceBiomeMap.span(EROSIONS[2], EROSIONS[3]), weirdness, middle);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(MID_INLAND, FAR_INLAND), EROSIONS[2], weirdness, plateau);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, MID_INLAND, EROSIONS[3], weirdness, middleOrBadlands);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FAR_INLAND, EROSIONS[3], weirdness, plateau);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(COAST, FAR_INLAND), EROSIONS[4], weirdness, middle);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(COAST, NEAR_INLAND), EROSIONS[5], weirdness, shatteredOrSavanna);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(MID_INLAND, FAR_INLAND), EROSIONS[5], weirdness, shattered);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(COAST, FAR_INLAND), EROSIONS[6], weirdness, middle);
            }
        }
    }

    private static void addHighSlice(List<Entry> entries, Range weirdness) {
        for (int temperature = 0; temperature < TEMPERATURES.length; ++temperature) {
            for (int humidity = 0; humidity < HUMIDITIES.length; ++humidity) {
                FFDModernBiomeResolver.ModernBiome middle = FFDModernSurfaceBiomeMap.pickMiddle(temperature, humidity, weirdness);
                FFDModernBiomeResolver.ModernBiome middleOrBadlands = FFDModernSurfaceBiomeMap.pickMiddleOrBadlands(temperature, humidity, weirdness);
                FFDModernBiomeResolver.ModernBiome middleBadlandsOrSlope = FFDModernSurfaceBiomeMap.pickMiddleBadlandsOrSlope(temperature, humidity, weirdness);
                FFDModernBiomeResolver.ModernBiome plateau = FFDModernSurfaceBiomeMap.pickPlateau(temperature, humidity, weirdness);
                FFDModernBiomeResolver.ModernBiome shattered = FFDModernSurfaceBiomeMap.pickShattered(temperature, humidity, weirdness);
                FFDModernBiomeResolver.ModernBiome middleOrSavanna = FFDModernSurfaceBiomeMap.maybeWindsweptSavanna(temperature, humidity, weirdness, middle);
                FFDModernBiomeResolver.ModernBiome slope = FFDModernSurfaceBiomeMap.pickSlope(temperature, humidity, weirdness);
                FFDModernBiomeResolver.ModernBiome peak = FFDModernSurfaceBiomeMap.pickPeak(temperature, humidity, weirdness);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, COAST, FFDModernSurfaceBiomeMap.span(EROSIONS[0], EROSIONS[1]), weirdness, middle);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, NEAR_INLAND, EROSIONS[0], weirdness, slope);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(MID_INLAND, FAR_INLAND), EROSIONS[0], weirdness, peak);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, NEAR_INLAND, EROSIONS[1], weirdness, middleBadlandsOrSlope);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(MID_INLAND, FAR_INLAND), EROSIONS[1], weirdness, slope);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(COAST, NEAR_INLAND), FFDModernSurfaceBiomeMap.span(EROSIONS[2], EROSIONS[3]), weirdness, middle);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(MID_INLAND, FAR_INLAND), EROSIONS[2], weirdness, plateau);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, MID_INLAND, EROSIONS[3], weirdness, middleOrBadlands);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FAR_INLAND, EROSIONS[3], weirdness, plateau);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(COAST, FAR_INLAND), EROSIONS[4], weirdness, middle);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(COAST, NEAR_INLAND), EROSIONS[5], weirdness, middleOrSavanna);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(MID_INLAND, FAR_INLAND), EROSIONS[5], weirdness, shattered);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(COAST, FAR_INLAND), EROSIONS[6], weirdness, middle);
            }
        }
    }

    private static void addMidSlice(List<Entry> entries, Range weirdness) {
        FFDModernSurfaceBiomeMap.add(entries, FULL, FULL, COAST, FFDModernSurfaceBiomeMap.span(EROSIONS[0], EROSIONS[2]), weirdness, FFDModernBiomeResolver.ModernBiome.STONY_SHORE);
        FFDModernSurfaceBiomeMap.add(entries, FFDModernSurfaceBiomeMap.span(TEMPERATURES[1], TEMPERATURES[2]), FULL, FFDModernSurfaceBiomeMap.span(NEAR_INLAND, FAR_INLAND), EROSIONS[6], weirdness, FFDModernBiomeResolver.ModernBiome.SWAMP);
        FFDModernSurfaceBiomeMap.add(entries, FFDModernSurfaceBiomeMap.span(TEMPERATURES[3], TEMPERATURES[4]), FULL, FFDModernSurfaceBiomeMap.span(NEAR_INLAND, FAR_INLAND), EROSIONS[6], weirdness, FFDModernBiomeResolver.ModernBiome.MANGROVE_SWAMP);
        for (int temperature = 0; temperature < TEMPERATURES.length; ++temperature) {
            for (int humidity = 0; humidity < HUMIDITIES.length; ++humidity) {
                FFDModernBiomeResolver.ModernBiome middle = FFDModernSurfaceBiomeMap.pickMiddle(temperature, humidity, weirdness);
                FFDModernBiomeResolver.ModernBiome middleOrBadlands = FFDModernSurfaceBiomeMap.pickMiddleOrBadlands(temperature, humidity, weirdness);
                FFDModernBiomeResolver.ModernBiome middleBadlandsOrSlope = FFDModernSurfaceBiomeMap.pickMiddleBadlandsOrSlope(temperature, humidity, weirdness);
                FFDModernBiomeResolver.ModernBiome shattered = FFDModernSurfaceBiomeMap.pickShattered(temperature, humidity, weirdness);
                FFDModernBiomeResolver.ModernBiome plateau = FFDModernSurfaceBiomeMap.pickPlateau(temperature, humidity, weirdness);
                FFDModernBiomeResolver.ModernBiome beach = FFDModernSurfaceBiomeMap.pickBeach(temperature);
                FFDModernBiomeResolver.ModernBiome middleOrSavanna = FFDModernSurfaceBiomeMap.maybeWindsweptSavanna(temperature, humidity, weirdness, middle);
                FFDModernBiomeResolver.ModernBiome shatteredCoast = FFDModernSurfaceBiomeMap.pickShatteredCoast(temperature, humidity, weirdness);
                FFDModernBiomeResolver.ModernBiome slope = FFDModernSurfaceBiomeMap.pickSlope(temperature, humidity, weirdness);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(NEAR_INLAND, FAR_INLAND), EROSIONS[0], weirdness, slope);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(NEAR_INLAND, MID_INLAND), EROSIONS[1], weirdness, middleBadlandsOrSlope);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FAR_INLAND, EROSIONS[1], weirdness, temperature == 0 ? slope : plateau);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, NEAR_INLAND, EROSIONS[2], weirdness, middle);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, MID_INLAND, EROSIONS[2], weirdness, middleOrBadlands);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FAR_INLAND, EROSIONS[2], weirdness, plateau);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(COAST, NEAR_INLAND), EROSIONS[3], weirdness, middle);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(MID_INLAND, FAR_INLAND), EROSIONS[3], weirdness, middleOrBadlands);
                if (weirdness.negative()) {
                    FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, COAST, EROSIONS[4], weirdness, beach);
                    FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(NEAR_INLAND, FAR_INLAND), EROSIONS[4], weirdness, middle);
                } else {
                    FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(COAST, FAR_INLAND), EROSIONS[4], weirdness, middle);
                }
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, COAST, EROSIONS[5], weirdness, shatteredCoast);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, NEAR_INLAND, EROSIONS[5], weirdness, middleOrSavanna);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(MID_INLAND, FAR_INLAND), EROSIONS[5], weirdness, shattered);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, COAST, EROSIONS[6], weirdness, weirdness.negative() ? beach : middle);
                if (temperature != 0) continue;
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(NEAR_INLAND, FAR_INLAND), EROSIONS[6], weirdness, middle);
            }
        }
    }

    private static void addLowSlice(List<Entry> entries, Range weirdness) {
        FFDModernSurfaceBiomeMap.add(entries, FULL, FULL, COAST, FFDModernSurfaceBiomeMap.span(EROSIONS[0], EROSIONS[2]), weirdness, FFDModernBiomeResolver.ModernBiome.STONY_SHORE);
        FFDModernSurfaceBiomeMap.add(entries, FFDModernSurfaceBiomeMap.span(TEMPERATURES[1], TEMPERATURES[2]), FULL, FFDModernSurfaceBiomeMap.span(NEAR_INLAND, FAR_INLAND), EROSIONS[6], weirdness, FFDModernBiomeResolver.ModernBiome.SWAMP);
        FFDModernSurfaceBiomeMap.add(entries, FFDModernSurfaceBiomeMap.span(TEMPERATURES[3], TEMPERATURES[4]), FULL, FFDModernSurfaceBiomeMap.span(NEAR_INLAND, FAR_INLAND), EROSIONS[6], weirdness, FFDModernBiomeResolver.ModernBiome.MANGROVE_SWAMP);
        for (int temperature = 0; temperature < TEMPERATURES.length; ++temperature) {
            for (int humidity = 0; humidity < HUMIDITIES.length; ++humidity) {
                FFDModernBiomeResolver.ModernBiome middle = FFDModernSurfaceBiomeMap.pickMiddle(temperature, humidity, weirdness);
                FFDModernBiomeResolver.ModernBiome middleOrBadlands = FFDModernSurfaceBiomeMap.pickMiddleOrBadlands(temperature, humidity, weirdness);
                FFDModernBiomeResolver.ModernBiome middleBadlandsOrSlope = FFDModernSurfaceBiomeMap.pickMiddleBadlandsOrSlope(temperature, humidity, weirdness);
                FFDModernBiomeResolver.ModernBiome beach = FFDModernSurfaceBiomeMap.pickBeach(temperature);
                FFDModernBiomeResolver.ModernBiome middleOrSavanna = FFDModernSurfaceBiomeMap.maybeWindsweptSavanna(temperature, humidity, weirdness, middle);
                FFDModernBiomeResolver.ModernBiome shatteredCoast = FFDModernSurfaceBiomeMap.pickShatteredCoast(temperature, humidity, weirdness);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, NEAR_INLAND, FFDModernSurfaceBiomeMap.span(EROSIONS[0], EROSIONS[1]), weirdness, middleOrBadlands);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(MID_INLAND, FAR_INLAND), FFDModernSurfaceBiomeMap.span(EROSIONS[0], EROSIONS[1]), weirdness, middleBadlandsOrSlope);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, NEAR_INLAND, FFDModernSurfaceBiomeMap.span(EROSIONS[2], EROSIONS[3]), weirdness, middle);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(MID_INLAND, FAR_INLAND), FFDModernSurfaceBiomeMap.span(EROSIONS[2], EROSIONS[3]), weirdness, middleOrBadlands);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, COAST, FFDModernSurfaceBiomeMap.span(EROSIONS[3], EROSIONS[4]), weirdness, beach);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(NEAR_INLAND, FAR_INLAND), EROSIONS[4], weirdness, middle);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, COAST, EROSIONS[5], weirdness, shatteredCoast);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, NEAR_INLAND, EROSIONS[5], weirdness, middleOrSavanna);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(MID_INLAND, FAR_INLAND), EROSIONS[5], weirdness, middle);
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, COAST, EROSIONS[6], weirdness, beach);
                if (temperature != 0) continue;
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(NEAR_INLAND, FAR_INLAND), EROSIONS[6], weirdness, middle);
            }
        }
    }

    private static void addValleys(List<Entry> entries, Range weirdness) {
        FFDModernSurfaceBiomeMap.add(entries, FROZEN, FULL, COAST, FFDModernSurfaceBiomeMap.span(EROSIONS[0], EROSIONS[1]), weirdness, weirdness.negative() ? FFDModernBiomeResolver.ModernBiome.STONY_SHORE : FFDModernBiomeResolver.ModernBiome.FROZEN_RIVER);
        FFDModernSurfaceBiomeMap.add(entries, UNFROZEN, FULL, COAST, FFDModernSurfaceBiomeMap.span(EROSIONS[0], EROSIONS[1]), weirdness, weirdness.negative() ? FFDModernBiomeResolver.ModernBiome.STONY_SHORE : FFDModernBiomeResolver.ModernBiome.RIVER);
        FFDModernSurfaceBiomeMap.add(entries, FROZEN, FULL, NEAR_INLAND, FFDModernSurfaceBiomeMap.span(EROSIONS[0], EROSIONS[1]), weirdness, FFDModernBiomeResolver.ModernBiome.FROZEN_RIVER);
        FFDModernSurfaceBiomeMap.add(entries, UNFROZEN, FULL, NEAR_INLAND, FFDModernSurfaceBiomeMap.span(EROSIONS[0], EROSIONS[1]), weirdness, FFDModernBiomeResolver.ModernBiome.RIVER);
        FFDModernSurfaceBiomeMap.add(entries, FROZEN, FULL, FFDModernSurfaceBiomeMap.span(COAST, FAR_INLAND), FFDModernSurfaceBiomeMap.span(EROSIONS[2], EROSIONS[5]), weirdness, FFDModernBiomeResolver.ModernBiome.FROZEN_RIVER);
        FFDModernSurfaceBiomeMap.add(entries, UNFROZEN, FULL, FFDModernSurfaceBiomeMap.span(COAST, FAR_INLAND), FFDModernSurfaceBiomeMap.span(EROSIONS[2], EROSIONS[5]), weirdness, FFDModernBiomeResolver.ModernBiome.RIVER);
        FFDModernSurfaceBiomeMap.add(entries, FROZEN, FULL, COAST, EROSIONS[6], weirdness, FFDModernBiomeResolver.ModernBiome.FROZEN_RIVER);
        FFDModernSurfaceBiomeMap.add(entries, UNFROZEN, FULL, COAST, EROSIONS[6], weirdness, FFDModernBiomeResolver.ModernBiome.RIVER);
        FFDModernSurfaceBiomeMap.add(entries, FFDModernSurfaceBiomeMap.span(TEMPERATURES[1], TEMPERATURES[2]), FULL, FFDModernSurfaceBiomeMap.span(INLAND, FAR_INLAND), EROSIONS[6], weirdness, FFDModernBiomeResolver.ModernBiome.SWAMP);
        FFDModernSurfaceBiomeMap.add(entries, FFDModernSurfaceBiomeMap.span(TEMPERATURES[3], TEMPERATURES[4]), FULL, FFDModernSurfaceBiomeMap.span(INLAND, FAR_INLAND), EROSIONS[6], weirdness, FFDModernBiomeResolver.ModernBiome.MANGROVE_SWAMP);
        FFDModernSurfaceBiomeMap.add(entries, FROZEN, FULL, FFDModernSurfaceBiomeMap.span(INLAND, FAR_INLAND), EROSIONS[6], weirdness, FFDModernBiomeResolver.ModernBiome.FROZEN_RIVER);
        for (int temperature = 0; temperature < TEMPERATURES.length; ++temperature) {
            for (int humidity = 0; humidity < HUMIDITIES.length; ++humidity) {
                FFDModernSurfaceBiomeMap.add(entries, temperature, humidity, FFDModernSurfaceBiomeMap.span(MID_INLAND, FAR_INLAND), FFDModernSurfaceBiomeMap.span(EROSIONS[0], EROSIONS[1]), weirdness, FFDModernSurfaceBiomeMap.pickMiddleOrBadlands(temperature, humidity, weirdness));
            }
        }
    }

    private static FFDModernBiomeResolver.ModernBiome pickMiddle(int temperature, int humidity, Range weirdness) {
        if (weirdness.negative()) {
            return MIDDLE_BIOMES[temperature][humidity];
        }
        FFDModernBiomeResolver.ModernBiome variant = MIDDLE_VARIANTS[temperature][humidity];
        return variant == null ? MIDDLE_BIOMES[temperature][humidity] : variant;
    }

    private static FFDModernBiomeResolver.ModernBiome pickMiddleOrBadlands(int temperature, int humidity, Range weirdness) {
        return temperature == 4 ? FFDModernSurfaceBiomeMap.pickBadlands(humidity, weirdness) : FFDModernSurfaceBiomeMap.pickMiddle(temperature, humidity, weirdness);
    }

    private static FFDModernBiomeResolver.ModernBiome pickMiddleBadlandsOrSlope(int temperature, int humidity, Range weirdness) {
        return temperature == 0 ? FFDModernSurfaceBiomeMap.pickSlope(temperature, humidity, weirdness) : FFDModernSurfaceBiomeMap.pickMiddleOrBadlands(temperature, humidity, weirdness);
    }

    private static FFDModernBiomeResolver.ModernBiome maybeWindsweptSavanna(int temperature, int humidity, Range weirdness, FFDModernBiomeResolver.ModernBiome fallback) {
        return temperature > 1 && humidity < 4 && !weirdness.negative() ? FFDModernBiomeResolver.ModernBiome.WINDSWEPT_SAVANNA : fallback;
    }

    private static FFDModernBiomeResolver.ModernBiome pickShatteredCoast(int temperature, int humidity, Range weirdness) {
        FFDModernBiomeResolver.ModernBiome fallback = weirdness.negative() ? FFDModernSurfaceBiomeMap.pickBeach(temperature) : FFDModernSurfaceBiomeMap.pickMiddle(temperature, humidity, weirdness);
        return FFDModernSurfaceBiomeMap.maybeWindsweptSavanna(temperature, humidity, weirdness, fallback);
    }

    private static FFDModernBiomeResolver.ModernBiome pickBeach(int temperature) {
        if (temperature == 0) {
            return FFDModernBiomeResolver.ModernBiome.SNOWY_BEACH;
        }
        return temperature == 4 ? FFDModernBiomeResolver.ModernBiome.DESERT : FFDModernBiomeResolver.ModernBiome.BEACH;
    }

    private static FFDModernBiomeResolver.ModernBiome pickBadlands(int humidity, Range weirdness) {
        if (humidity < 2) {
            return weirdness.negative() ? FFDModernBiomeResolver.ModernBiome.BADLANDS : FFDModernBiomeResolver.ModernBiome.ERODED_BADLANDS;
        }
        return humidity < 3 ? FFDModernBiomeResolver.ModernBiome.BADLANDS : FFDModernBiomeResolver.ModernBiome.WOODED_BADLANDS;
    }

    private static FFDModernBiomeResolver.ModernBiome pickPlateau(int temperature, int humidity, Range weirdness) {
        FFDModernBiomeResolver.ModernBiome variant = PLATEAU_VARIANTS[temperature][humidity];
        return !weirdness.negative() && variant != null ? variant : PLATEAU_BIOMES[temperature][humidity];
    }

    private static FFDModernBiomeResolver.ModernBiome pickPeak(int temperature, int humidity, Range weirdness) {
        if (temperature <= 2) {
            return weirdness.negative() ? FFDModernBiomeResolver.ModernBiome.JAGGED_PEAKS : FFDModernBiomeResolver.ModernBiome.FROZEN_PEAKS;
        }
        return temperature == 3 ? FFDModernBiomeResolver.ModernBiome.STONY_PEAKS : FFDModernSurfaceBiomeMap.pickBadlands(humidity, weirdness);
    }

    private static FFDModernBiomeResolver.ModernBiome pickSlope(int temperature, int humidity, Range weirdness) {
        if (temperature >= 3) {
            return FFDModernSurfaceBiomeMap.pickPlateau(temperature, humidity, weirdness);
        }
        return humidity <= 1 ? FFDModernBiomeResolver.ModernBiome.SNOWY_SLOPES : FFDModernBiomeResolver.ModernBiome.GROVE;
    }

    private static FFDModernBiomeResolver.ModernBiome pickShattered(int temperature, int humidity, Range weirdness) {
        FFDModernBiomeResolver.ModernBiome biome = SHATTERED_BIOMES[temperature][humidity];
        return biome == null ? FFDModernSurfaceBiomeMap.pickMiddle(temperature, humidity, weirdness) : biome;
    }

    private static void add(List<Entry> entries, int temperature, int humidity, Range continentalness, Range erosion, Range weirdness, FFDModernBiomeResolver.ModernBiome biome) {
        FFDModernSurfaceBiomeMap.add(entries, TEMPERATURES[temperature], HUMIDITIES[humidity], continentalness, erosion, weirdness, biome);
    }

    private static void add(List<Entry> entries, Range temperature, Range humidity, Range continentalness, Range erosion, Range weirdness, FFDModernBiomeResolver.ModernBiome biome) {
        entries.add(new Entry(temperature, humidity, continentalness, erosion, weirdness, biome));
    }

    private static int index(long value, Range[] ranges) {
        for (int i = 0; i < ranges.length; ++i) {
            if (value > ranges[i].max) continue;
            return i;
        }
        return ranges.length - 1;
    }

    private static Range[] ranges(float ... boundaries) {
        Range[] ranges = new Range[boundaries.length - 1];
        for (int i = 0; i < ranges.length; ++i) {
            ranges[i] = FFDModernSurfaceBiomeMap.range(boundaries[i], boundaries[i + 1]);
        }
        return ranges;
    }

    private static Range range(float min, float max) {
        return new Range(FFDModernSurfaceBiomeMap.quantize(min), FFDModernSurfaceBiomeMap.quantize(max));
    }

    private static Range span(Range min, Range max) {
        return new Range(min.min, max.max);
    }

    private static final class RTree {
        private static final int DIMENSIONS = 5;
        private static final int CHILDREN_PER_NODE = 6;
        private final Node root;
        private final ThreadLocal<Leaf> lastResult = new ThreadLocal();

        private RTree(Node root) {
            this.root = root;
        }

        private static RTree create(List<Entry> entries) {
            if (entries.isEmpty()) {
                throw new IllegalArgumentException("Need at least one biome parameter entry");
            }
            ArrayList<Node> leaves = new ArrayList<Node>(entries.size());
            for (Entry entry : entries) {
                leaves.add(new Leaf(entry));
            }
            return new RTree(RTree.build(leaves));
        }

        private FFDModernBiomeResolver.ModernBiome nearest(long temperature, long humidity, long continentalness, long erosion, long weirdness, boolean stableTies) {
            long[] target = new long[]{temperature, humidity, continentalness, erosion, weirdness};
            Leaf leaf = this.root.search(target, stableTies ? null : this.lastResult.get());
            if (!stableTies) {
                this.lastResult.set(leaf);
            }
            return leaf.entry.biome;
        }

        private static Node build(List<Node> children) {
            if (children.isEmpty()) {
                throw new IllegalStateException("Need at least one child to build a node");
            }
            if (children.size() == 1) {
                return children.get(0);
            }
            if (children.size() <= 6) {
                Collections.sort(children, Comparator.comparingLong(RTree::totalMagnitude));
                return new SubTree(children);
            }
            long minCost = Long.MAX_VALUE;
            int minDimension = -1;
            List<SubTree> minBuckets = null;
            for (int dimension = 0; dimension < 5; ++dimension) {
                RTree.sort(children, dimension, false);
                List<SubTree> buckets = RTree.bucketize(children);
                long totalCost = 0L;
                for (SubTree bucket : buckets) {
                    totalCost += RTree.cost(bucket.parameterSpace);
                }
                if (totalCost >= minCost) continue;
                minCost = totalCost;
                minDimension = dimension;
                minBuckets = buckets;
            }
            RTree.sort(minBuckets, minDimension, true);
            ArrayList<Node> branches = new ArrayList<Node>(minBuckets.size());
            for (SubTree bucket : minBuckets) {
                ArrayList<Node> bucketChildren = new ArrayList<Node>(bucket.children.length);
                Collections.addAll(bucketChildren, bucket.children);
                branches.add(RTree.build(bucketChildren));
            }
            return new SubTree(branches);
        }

        private static long totalMagnitude(Node node) {
            long total = 0L;
            for (Range range : node.parameterSpace) {
                total += Math.abs((range.min + range.max) / 2L);
            }
            return total;
        }

        private static <T extends Node> void sort(List<T> nodes, int firstDimension, boolean absolute) {
            Collections.sort(nodes, (first, second) -> {
                for (int offset = 0; offset < 5; ++offset) {
                    long secondCenter;
                    int dimension = (firstDimension + offset) % 5;
                    long firstCenter = RTree.center(first.parameterSpace[dimension], absolute);
                    int comparison = Long.compare(firstCenter, secondCenter = RTree.center(second.parameterSpace[dimension], absolute));
                    if (comparison == 0) continue;
                    return comparison;
                }
                return 0;
            });
        }

        private static long center(Range range, boolean absolute) {
            long center = (range.min + range.max) / 2L;
            return absolute ? Math.abs(center) : center;
        }

        private static List<SubTree> bucketize(List<Node> nodes) {
            ArrayList<SubTree> buckets = new ArrayList<SubTree>();
            ArrayList<Node> children = new ArrayList<Node>();
            int expectedChildren = (int)Math.pow(6.0, Math.floor(Math.log((double)nodes.size() - 0.01) / Math.log(6.0)));
            for (Node child : nodes) {
                children.add(child);
                if (children.size() < expectedChildren) continue;
                buckets.add(new SubTree(children));
                children = new ArrayList();
            }
            if (!children.isEmpty()) {
                buckets.add(new SubTree(children));
            }
            return buckets;
        }

        private static long cost(Range[] parameterSpace) {
            long result = 0L;
            for (Range range : parameterSpace) {
                result += Math.abs(range.max - range.min);
            }
            return result;
        }

        private static Range[] buildParameterSpace(List<Node> children) {
            Range[] bounds = new Range[5];
            for (Node child : children) {
                for (int dimension = 0; dimension < 5; ++dimension) {
                    bounds[dimension] = child.parameterSpace[dimension].span(bounds[dimension]);
                }
            }
            return bounds;
        }

        static /* synthetic */ RTree access$000(List x0) {
            return RTree.create(x0);
        }

        private static final class Leaf
        extends Node {
            private final Entry entry;

            private Leaf(Entry entry) {
                super(new Range[]{entry.range(0), entry.range(1), entry.range(2), entry.range(3), entry.range(4)});
                this.entry = entry;
            }

            @Override
            Leaf search(long[] target, Leaf candidate) {
                return this;
            }
        }

        private static final class SubTree
        extends Node {
            private final Node[] children;

            private SubTree(List<Node> children) {
                super(RTree.buildParameterSpace(children));
                this.children = children.toArray(new Node[children.size()]);
            }

            @Override
            Leaf search(long[] target, Leaf candidate) {
                long minDistance = candidate == null ? Long.MAX_VALUE : candidate.distance(target);
                Leaf closest = candidate;
                for (Node child : this.children) {
                    long leafDistance;
                    long childDistance = child.distance(target);
                    if (minDistance <= childDistance) continue;
                    Leaf leaf = child.search(target, closest);
                    long l = leafDistance = child == leaf ? childDistance : leaf.distance(target);
                    if (minDistance <= leafDistance) continue;
                    minDistance = leafDistance;
                    closest = leaf;
                }
                return closest;
            }
        }

        private static abstract class Node {
            final Range[] parameterSpace;

            private Node(Range[] parameterSpace) {
                this.parameterSpace = parameterSpace;
            }

            abstract Leaf search(long[] var1, Leaf var2);

            final long distance(long[] target) {
                long distance = 0L;
                for (int dimension = 0; dimension < 5; ++dimension) {
                    long delta = this.parameterSpace[dimension].distance(target[dimension]);
                    distance += delta * delta;
                }
                return distance;
            }
        }
    }

    private static final class Entry {
        private final Range temperature;
        private final Range humidity;
        private final Range continentalness;
        private final Range erosion;
        private final Range weirdness;
        private final FFDModernBiomeResolver.ModernBiome biome;

        private Entry(Range temperature, Range humidity, Range continentalness, Range erosion, Range weirdness, FFDModernBiomeResolver.ModernBiome biome) {
            this.temperature = temperature;
            this.humidity = humidity;
            this.continentalness = continentalness;
            this.erosion = erosion;
            this.weirdness = weirdness;
            this.biome = biome;
        }

        private Range range(int dimension) {
            switch (dimension) {
                case 0: {
                    return this.temperature;
                }
                case 1: {
                    return this.humidity;
                }
                case 2: {
                    return this.continentalness;
                }
                case 3: {
                    return this.erosion;
                }
            }
            return this.weirdness;
        }
    }

    private static final class Range {
        private final long min;
        private final long max;

        private Range(long min, long max) {
            this.min = min;
            this.max = max;
        }

        private long distance(long value) {
            if (value > this.max) {
                return value - this.max;
            }
            return Math.max(this.min - value, 0L);
        }

        private boolean negative() {
            return this.max < 0L;
        }

        private long middle() {
            return this.min + (this.max - this.min) / 2L;
        }

        private Range span(Range other) {
            if (other == null) {
                return this;
            }
            return new Range(Math.min(this.min, other.min), Math.max(this.max, other.max));
        }
    }
}

