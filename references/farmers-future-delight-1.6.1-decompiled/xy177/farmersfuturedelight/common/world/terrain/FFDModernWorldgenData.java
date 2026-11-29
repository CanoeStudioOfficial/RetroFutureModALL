/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  it.unimi.dsi.fastutil.HashCommon
 */
package xy177.farmersfuturedelight.common.world.terrain;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import it.unimi.dsi.fastutil.HashCommon;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import xy177.farmersfuturedelight.common.world.noise.FFDBlendedNoise;
import xy177.farmersfuturedelight.common.world.noise.FFDNormalNoise;
import xy177.farmersfuturedelight.common.world.noise.FFDXoroshiroRandom;
import xy177.farmersfuturedelight.common.world.terrain.FFDDensityFunction;
import xy177.farmersfuturedelight.common.world.terrain.FFDEndIslandDensity;
import xy177.farmersfuturedelight.common.world.terrain.FFDNoiseRouter;

public final class FFDModernWorldgenData {
    public static final int MIN_Y = -64;
    public static final int HEIGHT = 384;
    public static final int SEA_LEVEL = 63;
    public static final int CELL_WIDTH = 4;
    public static final int CELL_HEIGHT = 8;
    private static final String RESOURCE_ROOT = "/assets/farmers_future_delight/worldgen/26_3/";
    private final FFDXoroshiroRandom.PositionalFactory positionalRandom;
    private final long worldSeed;
    private final Map<String, FFDNormalNoise> noises = new HashMap<String, FFDNormalNoise>();
    private final Map<String, FFDDensityFunction> densityFunctions = new HashMap<String, FFDDensityFunction>();
    private final Map<Long, Integer> finalSurfaceCache;
    private final FinalDensityComponents finalDensityComponents;
    private final VeinDensityComponents veinDensityComponents;
    private final FFDNoiseRouter router;
    private final FFDNormalNoise patchNoise;
    private final FFDNormalNoise gravelLayerNoise;
    private final FFDNormalNoise surfaceSecondaryNoise;

    public FFDModernWorldgenData(long seed) {
        this(seed, 0);
    }

    public FFDModernWorldgenData(long seed, final int surfaceCacheLimit) {
        if (surfaceCacheLimit < 0) {
            throw new IllegalArgumentException("Surface cache limit must be nonnegative");
        }
        this.finalSurfaceCache = surfaceCacheLimit == 0 ? new HashMap<Long, Integer>() : new LinkedHashMap<Long, Integer>(surfaceCacheLimit, 0.75f, true){

            @Override
            protected boolean removeEldestEntry(Map.Entry<Long, Integer> eldest) {
                return this.size() > surfaceCacheLimit;
            }
        };
        this.worldSeed = seed;
        this.positionalRandom = new FFDXoroshiroRandom(seed).forkPositional();
        JsonObject settings = this.loadJson("noise_settings/overworld.json").getAsJsonObject();
        JsonObject routerJson = settings.getAsJsonObject("noise_router");
        this.finalDensityComponents = this.parseFinalDensityComponents(routerJson.get("final_density"));
        this.veinDensityComponents = this.parseVeinDensityComponents(routerJson);
        this.router = new FFDNoiseRouter(this.parse(routerJson.get("barrier")), this.parse(routerJson.get("fluid_level_floodedness")), this.parse(routerJson.get("fluid_level_spread")), this.parse(routerJson.get("lava")), this.parse(routerJson.get("temperature")), this.parse(routerJson.get("vegetation")), this.parse(routerJson.get("continents")), this.parse(routerJson.get("erosion")), this.parse(routerJson.get("depth")), this.parse(routerJson.get("ridges")), this.parse(routerJson.get("preliminary_surface_level")), this.finalDensityComponents.function(), this.veinDensityComponents.toggleFunction(), this.veinDensityComponents.ridgedFunction(), this.veinDensityComponents.gap());
        this.patchNoise = this.noise("minecraft:patch");
        this.gravelLayerNoise = this.noise("minecraft:gravel_layer");
        this.surfaceSecondaryNoise = this.noise("minecraft:surface_secondary");
    }

    public FFDNoiseRouter router() {
        return this.router;
    }

    public long worldSeed() {
        return this.worldSeed;
    }

    public FinalDensityComponents finalDensityComponents() {
        return this.finalDensityComponents;
    }

    public VeinDensityComponents veinDensityComponents() {
        return this.veinDensityComponents;
    }

    public FFDXoroshiroRandom.PositionalFactory positionalFactory(String id) {
        return this.positionalRandom.fromHashOf(FFDModernWorldgenData.normalizeId(id)).forkPositional();
    }

    public FFDXoroshiroRandom positionalRandomAt(int x, int y, int z) {
        return this.positionalRandom.at(x, y, z);
    }

    public FFDXoroshiroRandom randomFromHashOf(String id) {
        return this.positionalRandom.fromHashOf(FFDModernWorldgenData.normalizeId(id));
    }

    public double sampleNoise(String id, int x, int y, int z) {
        return this.noise(id).sample(x, y, z);
    }

    public double samplePatchNoise(int x, int y, int z) {
        return this.patchNoise.sample(x, y, z);
    }

    public double sampleGravelLayerNoise(int x, int y, int z) {
        return this.gravelLayerNoise.sample(x, y, z);
    }

    public double sampleSurfaceSecondaryNoise(int x, int y, int z) {
        return this.surfaceSecondaryNoise.sample(x, y, z);
    }

    public int preliminarySurfaceLevel(int x, int z) {
        return (int)Math.floor(this.router.preliminarySurfaceLevel.sample(x, 0, z));
    }

    public int finalDensitySurfaceLevel(int x, int z) {
        int cacheZ;
        int cacheX = Math.floorDiv(x, 4) * 4;
        long key = HashCommon.mix((long)((long)cacheX & 0xFFFFFFFFL | (long)(cacheZ = Math.floorDiv(z, 4) * 4) << 32));
        Integer cached = this.finalSurfaceCache.get(key);
        if (cached != null) {
            return cached;
        }
        int upper = 319;
        int sampled = Integer.MIN_VALUE;
        for (int y = upper - Math.floorMod(upper, 8); y >= -64; y -= 8) {
            if (!(this.router.finalDensity.sample(cacheX, y, cacheZ) > 0.0)) continue;
            sampled = y;
            break;
        }
        if (sampled == Integer.MIN_VALUE) {
            this.finalSurfaceCache.put(key, -65);
            return -65;
        }
        this.finalSurfaceCache.put(key, sampled);
        return sampled;
    }

    public FFDDensityFunction densityFunction(String id) {
        String normalized = FFDModernWorldgenData.normalizeId(id);
        FFDDensityFunction cached = this.densityFunctions.get(normalized);
        if (cached != null) {
            return cached;
        }
        FFDDensityFunction parsed = this.parse(this.loadJson("density_function/" + FFDModernWorldgenData.pathOf(normalized) + ".json"));
        this.densityFunctions.put(normalized, parsed);
        return parsed;
    }

    private FFDNormalNoise noise(String id) {
        String normalized = FFDModernWorldgenData.normalizeId(id);
        FFDNormalNoise cached = this.noises.get(normalized);
        if (cached != null) {
            return cached;
        }
        JsonObject json = this.loadJson("noise/" + FFDModernWorldgenData.pathOf(normalized) + ".json").getAsJsonObject();
        JsonArray values = json.getAsJsonArray("amplitudes");
        double[] amplitudes = new double[values.size()];
        for (int i = 0; i < values.size(); ++i) {
            amplitudes[i] = values.get(i).getAsDouble();
        }
        FFDNormalNoise created = new FFDNormalNoise(this.positionalRandom.fromHashOf(normalized), json.get("firstOctave").getAsInt(), amplitudes);
        this.noises.put(normalized, created);
        return created;
    }

    private FFDDensityFunction parse(JsonElement element) {
        String type;
        if (element.isJsonPrimitive()) {
            if (element.getAsJsonPrimitive().isNumber()) {
                return FFDModernWorldgenData.constant(element.getAsDouble());
            }
            return this.densityFunction(element.getAsString());
        }
        JsonObject json = element.getAsJsonObject();
        switch (type = FFDModernWorldgenData.pathOf(json.get("type").getAsString())) {
            case "abs": {
                return FFDModernWorldgenData.mapped(this.parse(json.get("argument")), MappedType.ABS);
            }
            case "square": {
                return FFDModernWorldgenData.mapped(this.parse(json.get("argument")), MappedType.SQUARE);
            }
            case "cube": {
                return FFDModernWorldgenData.mapped(this.parse(json.get("argument")), MappedType.CUBE);
            }
            case "half_negative": {
                return FFDModernWorldgenData.mapped(this.parse(json.get("argument")), MappedType.HALF_NEGATIVE);
            }
            case "quarter_negative": {
                return FFDModernWorldgenData.mapped(this.parse(json.get("argument")), MappedType.QUARTER_NEGATIVE);
            }
            case "invert": {
                return FFDModernWorldgenData.mapped(this.parse(json.get("argument")), MappedType.INVERT);
            }
            case "squeeze": {
                return FFDModernWorldgenData.mapped(this.parse(json.get("argument")), MappedType.SQUEEZE);
            }
            case "add": {
                return FFDModernWorldgenData.binary(this.parse(json.get("argument1")), this.parse(json.get("argument2")), BinaryType.ADD);
            }
            case "mul": {
                return FFDModernWorldgenData.binary(this.parse(json.get("argument1")), this.parse(json.get("argument2")), BinaryType.MUL);
            }
            case "min": {
                return FFDModernWorldgenData.binary(this.parse(json.get("argument1")), this.parse(json.get("argument2")), BinaryType.MIN);
            }
            case "max": {
                return FFDModernWorldgenData.binary(this.parse(json.get("argument1")), this.parse(json.get("argument2")), BinaryType.MAX);
            }
            case "clamp": {
                return FFDModernWorldgenData.clamp(this.parse(json.get("input")), json.get("min").getAsDouble(), json.get("max").getAsDouble());
            }
            case "range_choice": {
                return FFDModernWorldgenData.rangeChoice(this.parse(json.get("input")), json.get("min_inclusive").getAsDouble(), json.get("max_exclusive").getAsDouble(), this.parse(json.get("when_in_range")), this.parse(json.get("when_out_of_range")));
            }
            case "interval_select": {
                return this.intervalSelect(json);
            }
            case "noise": {
                return this.noiseFunction(json);
            }
            case "shifted_noise": {
                return this.shiftedNoise(json);
            }
            case "shift_a": {
                return this.shift(json.get("argument").getAsString(), true);
            }
            case "shift_b": {
                return this.shift(json.get("argument").getAsString(), false);
            }
            case "old_blended_noise": {
                return this.blendedNoise(json);
            }
            case "y_clamped_gradient": {
                return this.yGradient(json);
            }
            case "spline": {
                return this.parseSpline(json.get("spline"));
            }
            case "find_top_surface": {
                return this.findTopSurface(json);
            }
            case "end_islands": {
                return new FFDEndIslandDensity(this.worldSeed);
            }
            case "blend_alpha": {
                return FFDModernWorldgenData.constant(1.0);
            }
            case "blend_offset": {
                return FFDModernWorldgenData.constant(0.0);
            }
            case "blend_density": {
                return this.parse(json.get("argument"));
            }
            case "cache_2d": {
                return FFDModernWorldgenData.cache2d(this.parse(json.get("argument")));
            }
            case "flat_cache": {
                return FFDModernWorldgenData.flatCache(this.parse(json.get("argument")));
            }
            case "cache_once": {
                return FFDModernWorldgenData.cacheOnce(this.parse(json.get("argument")));
            }
            case "interpolated": {
                return FFDModernWorldgenData.interpolated(this.parse(json.get("argument")));
            }
        }
        throw new IllegalArgumentException("Unsupported 26.3 density function: " + type);
    }

    private FFDDensityFunction noiseFunction(JsonObject json) {
        FFDNormalNoise noise = this.noise(json.get("noise").getAsString());
        double xzScale = json.get("xz_scale").getAsDouble();
        double yScale = json.get("y_scale").getAsDouble();
        return (x, y, z) -> noise.sample((double)x * xzScale, (double)y * yScale, (double)z * xzScale);
    }

    private FinalDensityComponents parseFinalDensityComponents(JsonElement finalDensityJson) {
        JsonObject root = FFDModernWorldgenData.expectType(finalDensityJson, "min");
        JsonObject squeezed = FFDModernWorldgenData.expectType(root.get("argument1"), "squeeze");
        JsonObject mainInterpolated = FFDModernWorldgenData.expectType(squeezed.get("argument"), "interpolated");
        JsonElement noodleReference = root.get("argument2");
        if (noodleReference == null || !noodleReference.isJsonPrimitive() || !noodleReference.getAsJsonPrimitive().isString()) {
            throw new IllegalArgumentException("Expected final density noodle reference");
        }
        String noodleId = FFDModernWorldgenData.normalizeId(noodleReference.getAsString());
        JsonObject noodle = this.loadJson("density_function/" + FFDModernWorldgenData.pathOf(noodleId) + ".json").getAsJsonObject();
        JsonObject toggleInterpolated = FFDModernWorldgenData.expectType(noodle.get("input"), "interpolated");
        JsonObject noodleBody = FFDModernWorldgenData.expectType(noodle.get("when_out_of_range"), "add");
        JsonObject thicknessInterpolated = FFDModernWorldgenData.expectType(noodleBody.get("argument1"), "interpolated");
        JsonObject ridgeScale = FFDModernWorldgenData.expectType(noodleBody.get("argument2"), "mul");
        JsonObject ridgeMaximum = FFDModernWorldgenData.expectType(ridgeScale.get("argument2"), "max");
        JsonObject ridgeAAbsolute = FFDModernWorldgenData.expectType(ridgeMaximum.get("argument1"), "abs");
        JsonObject ridgeBAbsolute = FFDModernWorldgenData.expectType(ridgeMaximum.get("argument2"), "abs");
        JsonObject ridgeAInterpolated = FFDModernWorldgenData.expectType(ridgeAAbsolute.get("argument"), "interpolated");
        JsonObject ridgeBInterpolated = FFDModernWorldgenData.expectType(ridgeBAbsolute.get("argument"), "interpolated");
        return new FinalDensityComponents(this.parse(mainInterpolated.get("argument")), this.parse(toggleInterpolated.get("argument")), this.parse(thicknessInterpolated.get("argument")), this.parse(ridgeAInterpolated.get("argument")), this.parse(ridgeBInterpolated.get("argument")));
    }

    private static JsonObject expectType(JsonElement element, String expectedType) {
        if (element == null || !element.isJsonObject()) {
            throw new IllegalArgumentException("Expected density function object: " + expectedType);
        }
        JsonObject object = element.getAsJsonObject();
        JsonElement type = object.get("type");
        if (type == null || !expectedType.equals(FFDModernWorldgenData.pathOf(type.getAsString()))) {
            throw new IllegalArgumentException("Expected density function " + expectedType);
        }
        return object;
    }

    private VeinDensityComponents parseVeinDensityComponents(JsonObject routerJson) {
        JsonObject toggleInterpolated = FFDModernWorldgenData.expectType(routerJson.get("vein_toggle"), "interpolated");
        JsonObject ridged = FFDModernWorldgenData.expectType(routerJson.get("vein_ridged"), "add");
        double ridgedOffset = ridged.get("argument1").getAsDouble();
        JsonObject ridgeMaximum = FFDModernWorldgenData.expectType(ridged.get("argument2"), "max");
        JsonObject ridgeAAbsolute = FFDModernWorldgenData.expectType(ridgeMaximum.get("argument1"), "abs");
        JsonObject ridgeBAbsolute = FFDModernWorldgenData.expectType(ridgeMaximum.get("argument2"), "abs");
        JsonObject ridgeAInterpolated = FFDModernWorldgenData.expectType(ridgeAAbsolute.get("argument"), "interpolated");
        JsonObject ridgeBInterpolated = FFDModernWorldgenData.expectType(ridgeBAbsolute.get("argument"), "interpolated");
        return new VeinDensityComponents(this.parse(toggleInterpolated.get("argument")), this.parse(ridgeAInterpolated.get("argument")), this.parse(ridgeBInterpolated.get("argument")), this.parse(routerJson.get("vein_gap")), ridgedOffset);
    }

    private FFDDensityFunction shiftedNoise(JsonObject json) {
        FFDDensityFunction shiftX = this.parse(json.get("shift_x"));
        FFDDensityFunction shiftY = this.parse(json.get("shift_y"));
        FFDDensityFunction shiftZ = this.parse(json.get("shift_z"));
        FFDNormalNoise noise = this.noise(json.get("noise").getAsString());
        double xzScale = json.get("xz_scale").getAsDouble();
        double yScale = json.get("y_scale").getAsDouble();
        return (x, y, z) -> noise.sample((double)x * xzScale + shiftX.sample(x, y, z), (double)y * yScale + shiftY.sample(x, y, z), (double)z * xzScale + shiftZ.sample(x, y, z));
    }

    private FFDDensityFunction shift(String noiseId, boolean shiftA) {
        FFDNormalNoise noise = this.noise(noiseId);
        if (shiftA) {
            return (x, y, z) -> noise.sample((double)x * 0.25, 0.0, (double)z * 0.25) * 4.0;
        }
        return (x, y, z) -> noise.sample((double)z * 0.25, (double)x * 0.25, 0.0) * 4.0;
    }

    private FFDDensityFunction blendedNoise(JsonObject json) {
        FFDBlendedNoise noise = new FFDBlendedNoise(this.positionalRandom.fromHashOf("minecraft:terrain"), json.get("xz_scale").getAsDouble(), json.get("y_scale").getAsDouble(), json.get("xz_factor").getAsDouble(), json.get("y_factor").getAsDouble(), json.get("smear_scale_multiplier").getAsDouble());
        return noise::sample;
    }

    private FFDDensityFunction intervalSelect(JsonObject json) {
        FFDDensityFunction input = this.parse(json.get("input"));
        JsonArray thresholdJson = json.getAsJsonArray("thresholds");
        double[] thresholds = new double[thresholdJson.size()];
        for (int i = 0; i < thresholds.length; ++i) {
            thresholds[i] = thresholdJson.get(i).getAsDouble();
        }
        JsonArray functionJson = json.getAsJsonArray("functions");
        FFDDensityFunction[] functions = new FFDDensityFunction[functionJson.size()];
        for (int i = 0; i < functions.length; ++i) {
            functions[i] = this.parse(functionJson.get(i));
        }
        if (functions.length != thresholds.length + 1) {
            throw new IllegalArgumentException("Interval select needs one more function than threshold");
        }
        return (x, y, z) -> {
            double value = input.sample(x, y, z);
            for (int i = 0; i < thresholds.length; ++i) {
                if (!(value < thresholds[i])) continue;
                return functions[i].sample(x, y, z);
            }
            return functions[functions.length - 1].sample(x, y, z);
        };
    }

    private FFDDensityFunction yGradient(JsonObject json) {
        int fromY = json.get("from_y").getAsInt();
        int toY = json.get("to_y").getAsInt();
        double fromValue = json.get("from_value").getAsDouble();
        double toValue = json.get("to_value").getAsDouble();
        return (x, y, z) -> FFDModernWorldgenData.clampedMap(y, fromY, toY, fromValue, toValue);
    }

    private FFDDensityFunction findTopSurface(JsonObject json) {
        FFDDensityFunction density = this.parse(json.get("density"));
        FFDDensityFunction upperBound = this.parse(json.get("upper_bound"));
        int lowerBound = json.get("lower_bound").getAsInt();
        int cellHeight = json.get("cell_height").getAsInt();
        ThreadLocal<TopSurfaceCache> cache = ThreadLocal.withInitial(() -> new TopSurfaceCache());
        return (x, y, z) -> {
            int result;
            TopSurfaceCache cached = (TopSurfaceCache)cache.get();
            if (cached.valid && cached.x == x && cached.z == z) {
                return cached.value;
            }
            int topY = (int)Math.floor(upperBound.sample(x, y, z) / (double)cellHeight) * cellHeight;
            if (topY <= lowerBound) {
                result = lowerBound;
            } else {
                result = lowerBound;
                for (int sampleY = topY; sampleY >= lowerBound; sampleY -= cellHeight) {
                    if (!(density.sample(x, sampleY, z) > 0.0)) continue;
                    result = sampleY;
                    break;
                }
            }
            cached.valid = true;
            cached.x = x;
            cached.z = z;
            cached.value = result;
            return result;
        };
    }

    private FFDDensityFunction parseSpline(JsonElement element) {
        Spline spline = this.parseSplineValue(element);
        return spline::sample;
    }

    private Spline parseSplineValue(JsonElement element) {
        if (element.isJsonPrimitive()) {
            float value = element.getAsFloat();
            return (x, y, z) -> value;
        }
        JsonObject json = element.getAsJsonObject();
        FFDDensityFunction coordinate = this.parse(json.get("coordinate"));
        JsonArray points = json.getAsJsonArray("points");
        float[] locations = new float[points.size()];
        float[] derivatives = new float[points.size()];
        ArrayList<Spline> values = new ArrayList<Spline>(points.size());
        for (int i = 0; i < points.size(); ++i) {
            JsonObject point = points.get(i).getAsJsonObject();
            locations[i] = point.get("location").getAsFloat();
            derivatives[i] = point.get("derivative").getAsFloat();
            values.add(this.parseSplineValue(point.get("value")));
        }
        return (x, y, z) -> FFDModernWorldgenData.sampleSpline((float)coordinate.sample(x, y, z), locations, derivatives, values, x, y, z);
    }

    private static float sampleSpline(float input, float[] locations, float[] derivatives, List<Spline> values, int x, int y, int z) {
        int start = -1;
        while (start + 1 < locations.length && input >= locations[start + 1]) {
            ++start;
        }
        int last = locations.length - 1;
        if (start < 0) {
            return FFDModernWorldgenData.linearExtend(input, locations, values.get(0).sample(x, y, z), derivatives, 0);
        }
        if (start == last) {
            return FFDModernWorldgenData.linearExtend(input, locations, values.get(last).sample(x, y, z), derivatives, last);
        }
        float firstX = locations[start];
        float secondX = locations[start + 1];
        float amount = (input - firstX) / (secondX - firstX);
        float firstY = values.get(start).sample(x, y, z);
        float secondY = values.get(start + 1).sample(x, y, z);
        float delta = secondX - firstX;
        float firstCurve = derivatives[start] * delta - (secondY - firstY);
        float secondCurve = -derivatives[start + 1] * delta + (secondY - firstY);
        return FFDModernWorldgenData.lerp(amount, firstY, secondY) + amount * (1.0f - amount) * FFDModernWorldgenData.lerp(amount, firstCurve, secondCurve);
    }

    private static float linearExtend(float input, float[] locations, float value, float[] derivatives, int index) {
        return value + derivatives[index] * (input - locations[index]);
    }

    private static FFDDensityFunction constant(double value) {
        return (x, y, z) -> value;
    }

    private static FFDDensityFunction mapped(FFDDensityFunction input, MappedType type) {
        return (x, y, z) -> type.apply(input.sample(x, y, z));
    }

    private static FFDDensityFunction binary(FFDDensityFunction first, FFDDensityFunction second, BinaryType type) {
        return (x, y, z) -> type.apply(first.sample(x, y, z), second.sample(x, y, z));
    }

    private static FFDDensityFunction clamp(FFDDensityFunction input, double min, double max) {
        return (x, y, z) -> Math.max(min, Math.min(max, input.sample(x, y, z)));
    }

    private static FFDDensityFunction rangeChoice(FFDDensityFunction input, double min, double max, FFDDensityFunction inRange, FFDDensityFunction outOfRange) {
        return (x, y, z) -> {
            double value = input.sample(x, y, z);
            return value >= min && value < max ? inRange.sample(x, y, z) : outOfRange.sample(x, y, z);
        };
    }

    private static FFDDensityFunction cacheOnce(FFDDensityFunction input) {
        ThreadLocal<SampleCache> cache = ThreadLocal.withInitial(() -> new SampleCache());
        return (x, y, z) -> {
            SampleCache value = (SampleCache)cache.get();
            if (value.valid && value.x == x && value.y == y && value.z == z) {
                return value.value;
            }
            value.valid = true;
            value.x = x;
            value.y = y;
            value.z = z;
            value.value = input.sample(x, y, z);
            return value.value;
        };
    }

    private static FFDDensityFunction cache2d(FFDDensityFunction input) {
        ThreadLocal<SampleCache> cache = ThreadLocal.withInitial(() -> new SampleCache());
        return (x, y, z) -> {
            SampleCache value = (SampleCache)cache.get();
            if (value.valid && value.x == x && value.z == z) {
                return value.value;
            }
            value.valid = true;
            value.x = x;
            value.z = z;
            value.value = input.sample(x, 0, z);
            return value.value;
        };
    }

    private static FFDDensityFunction flatCache(FFDDensityFunction input) {
        ThreadLocal<SampleCache> cache = ThreadLocal.withInitial(() -> new SampleCache());
        return (x, y, z) -> {
            int gridX = Math.floorDiv(x, 4) * 4;
            int gridZ = Math.floorDiv(z, 4) * 4;
            SampleCache value = (SampleCache)cache.get();
            if (value.valid && value.x == gridX && value.z == gridZ) {
                return value.value;
            }
            value.valid = true;
            value.x = gridX;
            value.z = gridZ;
            value.value = input.sample(gridX, 0, gridZ);
            return value.value;
        };
    }

    private static FFDDensityFunction interpolated(FFDDensityFunction input) {
        ThreadLocal<InterpolationCache> cache = ThreadLocal.withInitial(() -> new InterpolationCache());
        return (x, y, z) -> {
            int cellX = Math.floorDiv(x, 4) * 4;
            int cellY = Math.floorDiv(y, 8) * 8;
            int cellZ = Math.floorDiv(z, 4) * 4;
            if (x == cellX && y == cellY && z == cellZ) {
                return input.sample(x, y, z);
            }
            InterpolationCache values = (InterpolationCache)cache.get();
            if (!values.valid || values.x != cellX || values.y != cellY || values.z != cellZ) {
                values.fill(input, cellX, cellY, cellZ);
            }
            double localX = (double)(x - cellX) / 4.0;
            double localY = (double)(y - cellY) / 8.0;
            double localZ = (double)(z - cellZ) / 4.0;
            return FFDModernWorldgenData.lerp(localZ, FFDModernWorldgenData.lerp(localY, FFDModernWorldgenData.lerp(localX, values.samples[0], values.samples[1]), FFDModernWorldgenData.lerp(localX, values.samples[2], values.samples[3])), FFDModernWorldgenData.lerp(localY, FFDModernWorldgenData.lerp(localX, values.samples[4], values.samples[5]), FFDModernWorldgenData.lerp(localX, values.samples[6], values.samples[7])));
        };
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private JsonElement loadJson(String path) {
        String resource = RESOURCE_ROOT + path;
        try (InputStream stream = FFDModernWorldgenData.class.getResourceAsStream(resource);){
            if (stream == null) {
                throw new IllegalArgumentException("Missing bundled 26.3 worldgen resource: " + resource);
            }
            JsonElement jsonElement = new JsonParser().parse((Reader)new InputStreamReader(stream, StandardCharsets.UTF_8));
            return jsonElement;
        }
        catch (IOException exception) {
            throw new IllegalStateException("Failed to read bundled 26.3 worldgen resource: " + resource, exception);
        }
    }

    private static String normalizeId(String id) {
        return id.indexOf(58) >= 0 ? id : "minecraft:" + id;
    }

    private static String pathOf(String id) {
        int separator = id.indexOf(58);
        return separator >= 0 ? id.substring(separator + 1) : id;
    }

    private static double clampedMap(double value, double fromMin, double fromMax, double toMin, double toMax) {
        if (value <= fromMin) {
            return toMin;
        }
        if (value >= fromMax) {
            return toMax;
        }
        return toMin + (value - fromMin) / (fromMax - fromMin) * (toMax - toMin);
    }

    private static float lerp(float amount, float first, float second) {
        return first + amount * (second - first);
    }

    private static double lerp(double amount, double first, double second) {
        return first + amount * (second - first);
    }

    private static enum MappedType {
        ABS,
        SQUARE,
        CUBE,
        HALF_NEGATIVE,
        QUARTER_NEGATIVE,
        INVERT,
        SQUEEZE;


        double apply(double value) {
            switch (this) {
                case ABS: {
                    return Math.abs(value);
                }
                case SQUARE: {
                    return value * value;
                }
                case CUBE: {
                    return value * value * value;
                }
                case HALF_NEGATIVE: {
                    return value > 0.0 ? value : value * 0.5;
                }
                case QUARTER_NEGATIVE: {
                    return value > 0.0 ? value : value * 0.25;
                }
                case INVERT: {
                    return 1.0 / value;
                }
                case SQUEEZE: {
                    double clamped = Math.max(-1.0, Math.min(1.0, value));
                    return clamped * 0.5 - clamped * clamped * clamped / 24.0;
                }
            }
            throw new AssertionError((Object)this);
        }
    }

    private static enum BinaryType {
        ADD,
        MUL,
        MIN,
        MAX;


        double apply(double first, double second) {
            switch (this) {
                case ADD: {
                    return first + second;
                }
                case MUL: {
                    return first == 0.0 ? 0.0 : first * second;
                }
                case MIN: {
                    return Math.min(first, second);
                }
                case MAX: {
                    return Math.max(first, second);
                }
            }
            throw new AssertionError((Object)this);
        }
    }

    private static interface Spline {
        public float sample(int var1, int var2, int var3);
    }

    private static final class InterpolationCache {
        boolean valid;
        int x;
        int y;
        int z;
        final double[] samples = new double[8];

        private InterpolationCache() {
        }

        void fill(FFDDensityFunction input, int x, int y, int z) {
            this.valid = true;
            this.x = x;
            this.y = y;
            this.z = z;
            this.samples[0] = input.sample(x, y, z);
            this.samples[1] = input.sample(x + 4, y, z);
            this.samples[2] = input.sample(x, y + 8, z);
            this.samples[3] = input.sample(x + 4, y + 8, z);
            this.samples[4] = input.sample(x, y, z + 4);
            this.samples[5] = input.sample(x + 4, y, z + 4);
            this.samples[6] = input.sample(x, y + 8, z + 4);
            this.samples[7] = input.sample(x + 4, y + 8, z + 4);
        }
    }

    private static final class TopSurfaceCache {
        boolean valid;
        int x;
        int z;
        int value;

        private TopSurfaceCache() {
        }
    }

    private static final class SampleCache {
        boolean valid;
        int x;
        int y;
        int z;
        double value;

        private SampleCache() {
        }
    }

    public static final class VeinDensityComponents {
        private final FFDDensityFunction toggle;
        private final FFDDensityFunction ridgeA;
        private final FFDDensityFunction ridgeB;
        private final FFDDensityFunction gap;
        private final double ridgedOffset;
        private final FFDDensityFunction toggleFunction;
        private final FFDDensityFunction ridgedFunction;

        private VeinDensityComponents(FFDDensityFunction toggle, FFDDensityFunction ridgeA, FFDDensityFunction ridgeB, FFDDensityFunction gap, double ridgedOffset) {
            this.toggle = toggle;
            this.ridgeA = ridgeA;
            this.ridgeB = ridgeB;
            this.gap = gap;
            this.ridgedOffset = ridgedOffset;
            this.toggleFunction = FFDModernWorldgenData.interpolated(toggle);
            FFDDensityFunction interpolatedRidgeA = FFDModernWorldgenData.interpolated(ridgeA);
            FFDDensityFunction interpolatedRidgeB = FFDModernWorldgenData.interpolated(ridgeB);
            this.ridgedFunction = (x, y, z) -> this.combineRidged(interpolatedRidgeA.sample(x, y, z), interpolatedRidgeB.sample(x, y, z));
        }

        public FFDDensityFunction toggle() {
            return this.toggle;
        }

        public FFDDensityFunction ridgeA() {
            return this.ridgeA;
        }

        public FFDDensityFunction ridgeB() {
            return this.ridgeB;
        }

        public FFDDensityFunction gap() {
            return this.gap;
        }

        public FFDDensityFunction toggleFunction() {
            return this.toggleFunction;
        }

        public FFDDensityFunction ridgedFunction() {
            return this.ridgedFunction;
        }

        public double combineRidged(double ridgeA, double ridgeB) {
            return this.ridgedOffset + Math.max(Math.abs(ridgeA), Math.abs(ridgeB));
        }
    }

    public static final class FinalDensityComponents {
        private final FFDDensityFunction main;
        private final FFDDensityFunction noodleToggle;
        private final FFDDensityFunction noodleThickness;
        private final FFDDensityFunction noodleRidgeA;
        private final FFDDensityFunction noodleRidgeB;
        private final FFDDensityFunction function;

        private FinalDensityComponents(FFDDensityFunction main, FFDDensityFunction noodleToggle, FFDDensityFunction noodleThickness, FFDDensityFunction noodleRidgeA, FFDDensityFunction noodleRidgeB) {
            this.main = main;
            this.noodleToggle = noodleToggle;
            this.noodleThickness = noodleThickness;
            this.noodleRidgeA = noodleRidgeA;
            this.noodleRidgeB = noodleRidgeB;
            FFDDensityFunction interpolatedMain = FFDModernWorldgenData.interpolated(main);
            FFDDensityFunction interpolatedToggle = FFDModernWorldgenData.interpolated(noodleToggle);
            FFDDensityFunction interpolatedThickness = FFDModernWorldgenData.interpolated(noodleThickness);
            FFDDensityFunction interpolatedRidgeA = FFDModernWorldgenData.interpolated(noodleRidgeA);
            FFDDensityFunction interpolatedRidgeB = FFDModernWorldgenData.interpolated(noodleRidgeB);
            this.function = (x, y, z) -> {
                double mainValue = interpolatedMain.sample(x, y, z);
                double toggle = interpolatedToggle.sample(x, y, z);
                if (toggle >= -1000000.0 && toggle < 0.0) {
                    return FinalDensityComponents.combine(mainValue, toggle, 0.0, 0.0, 0.0);
                }
                return FinalDensityComponents.combine(mainValue, toggle, interpolatedThickness.sample(x, y, z), interpolatedRidgeA.sample(x, y, z), interpolatedRidgeB.sample(x, y, z));
            };
        }

        public FFDDensityFunction main() {
            return this.main;
        }

        public FFDDensityFunction noodleToggle() {
            return this.noodleToggle;
        }

        public FFDDensityFunction noodleThickness() {
            return this.noodleThickness;
        }

        public FFDDensityFunction noodleRidgeA() {
            return this.noodleRidgeA;
        }

        public FFDDensityFunction noodleRidgeB() {
            return this.noodleRidgeB;
        }

        public FFDDensityFunction function() {
            return this.function;
        }

        public static double combine(double main, double toggle, double thickness, double ridgeA, double ridgeB) {
            double clampedMain = Math.max(-1.0, Math.min(1.0, main));
            double squeezedMain = clampedMain * 0.5 - clampedMain * clampedMain * clampedMain / 24.0;
            double noodle = toggle >= -1000000.0 && toggle < 0.0 ? 64.0 : thickness + 1.5 * Math.max(Math.abs(ridgeA), Math.abs(ridgeB));
            return Math.min(squeezedMain, noodle);
        }
    }
}

