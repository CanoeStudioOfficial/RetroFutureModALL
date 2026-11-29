/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.HashCommon
 *  net.minecraft.init.Biomes
 *  net.minecraft.world.biome.Biome
 *  net.minecraftforge.common.BiomeDictionary
 *  net.minecraftforge.common.BiomeDictionary$Type
 */
package xy177.farmersfuturedelight.common.world.biome;

import it.unimi.dsi.fastutil.HashCommon;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.init.Biomes;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import xy177.farmersfuturedelight.common.biome.BiomeModernOcean;
import xy177.farmersfuturedelight.common.registry.FFDBiomes;
import xy177.farmersfuturedelight.common.world.biome.FFDBiomeCandidateSelector;
import xy177.farmersfuturedelight.common.world.biome.FFDModernSurfaceBiomeMap;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeZoomer;
import xy177.farmersfuturedelight.common.world.terrain.FFDModernWorldgenData;
import xy177.farmersfuturedelight.common.world.terrain.FFDNoiseRouter;

public final class FFDModernBiomeResolver {
    private static final int SAMPLE_STEP = 4;
    private static final int MAX_CACHE_ENTRIES = 32768;
    private static final Map<Biome, Set<BiomeDictionary.Type>> BIOME_TYPES = new ConcurrentHashMap<Biome, Set<BiomeDictionary.Type>>();
    private static final int[] COAST_CHECK_OFFSETS = new int[]{-32, 0, 32, 0, 0, -32, 0, 32, -24, -24, -24, 24, 24, -24, 24, 24};
    private final FFDModernWorldgenData data;
    private final FFDNoiseRouter router;
    private final long zoomSeed;
    private final boolean stableTies;
    private final Map<Long, Sample> cache = new LinkedHashMap<Long, Sample>(32768, 0.75f, true){

        @Override
        protected boolean removeEldestEntry(Map.Entry<Long, Sample> eldest) {
            return this.size() > 32768;
        }
    };

    public FFDModernBiomeResolver(FFDModernWorldgenData data) {
        this(data, 0L);
    }

    public FFDModernBiomeResolver(FFDModernWorldgenData data, long worldSeed) {
        this(data, worldSeed, false);
    }

    public FFDModernBiomeResolver(FFDModernWorldgenData data, long worldSeed, boolean stableTies) {
        this.data = data;
        this.stableTies = stableTies;
        this.router = data.router();
        this.zoomSeed = FFDVerticalBiomeZoomer.obfuscateSeed(worldSeed);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public Sample sample(int blockX, int blockZ) {
        int x = Math.floorDiv(blockX, 4) * 4;
        int z = Math.floorDiv(blockZ, 4) * 4;
        long key = FFDModernBiomeResolver.key(x, z);
        Map<Long, Sample> map = this.cache;
        synchronized (map) {
            Sample cached = this.cache.get(key);
            if (cached != null) {
                return cached;
            }
        }
        long temperatureValue = FFDModernSurfaceBiomeMap.quantize(this.router.temperature.sample(x, 0, z));
        long humidityValue = FFDModernSurfaceBiomeMap.quantize(this.router.vegetation.sample(x, 0, z));
        long continentalnessValue = FFDModernSurfaceBiomeMap.quantize(this.router.continents.sample(x, 0, z));
        long erosionValue = FFDModernSurfaceBiomeMap.quantize(this.router.erosion.sample(x, 0, z));
        long weirdnessValue = FFDModernSurfaceBiomeMap.quantizeWeirdness(this.router.ridges.sample(x, 0, z));
        double temperature = FFDModernSurfaceBiomeMap.unquantize(temperatureValue);
        double humidity = FFDModernSurfaceBiomeMap.unquantize(humidityValue);
        double continentalness = FFDModernSurfaceBiomeMap.unquantize(continentalnessValue);
        double erosion = FFDModernSurfaceBiomeMap.unquantize(erosionValue);
        double weirdness = FFDModernSurfaceBiomeMap.unquantize(weirdnessValue);
        ModernBiome biome = FFDModernSurfaceBiomeMap.select(temperatureValue, humidityValue, continentalnessValue, erosionValue, weirdnessValue, this.stableTies);
        if (biome.isCoast() && !this.isValidCoast(x, z, biome)) {
            long inlandContinentalness = Math.max(continentalnessValue, FFDModernSurfaceBiomeMap.quantize(0.03));
            biome = FFDModernSurfaceBiomeMap.select(temperatureValue, humidityValue, inlandContinentalness, erosionValue, weirdnessValue, this.stableTies);
        }
        TerrainRole role = FFDModernBiomeResolver.roleFor(biome);
        Sample created = new Sample(temperature, humidity, continentalness, erosion, weirdness, biome, role, x, z);
        Map<Long, Sample> map2 = this.cache;
        synchronized (map2) {
            Sample cached = this.cache.get(key);
            if (cached != null) {
                return cached;
            }
            this.cache.put(key, created);
        }
        return created;
    }

    public Sample sampleFuzzy(int blockX, int blockZ) {
        long quart = FFDVerticalBiomeZoomer.nearestQuartXZ(this.zoomSeed, blockX, 63, blockZ);
        int quartX = (int)(quart >> 32);
        int quartZ = (int)quart;
        return this.sample(quartX * 4, quartZ * 4);
    }

    public Biome resolveLegacy(Sample sample, Biome candidate) {
        Biome modern = FFDBiomes.forModernBiome(sample.biome);
        if (modern instanceof BiomeModernOcean) {
            if (candidate != null && !(candidate instanceof BiomeModernOcean) && candidate != Biomes.field_76771_b && candidate != Biomes.field_150575_M && candidate != Biomes.field_76776_l && FFDModernBiomeResolver.isCompatible(sample, candidate)) {
                return candidate;
            }
            return modern;
        }
        if (modern != null) {
            return FFDModernBiomeResolver.isIceAndFireGlacier(candidate) && FFDModernBiomeResolver.isCompatible(sample, candidate) ? candidate : modern;
        }
        if (candidate != null && FFDModernBiomeResolver.isCompatible(sample, candidate)) {
            return FFDModernBiomeResolver.resolveTaigaVariant(sample, candidate);
        }
        return sample.fallbackBiome();
    }

    private static Biome resolveTaigaVariant(Sample sample, Biome candidate) {
        boolean oldGrowth;
        boolean giant = candidate == Biomes.field_150578_U || candidate == Biomes.field_150581_V || candidate == Biomes.field_185432_ad || candidate == Biomes.field_185433_ae;
        boolean ordinary = candidate == Biomes.field_76768_g || candidate == Biomes.field_76784_u || candidate == Biomes.field_150590_f || candidate == Biomes.field_150584_S || candidate == Biomes.field_150579_T || candidate == Biomes.field_185431_ac;
        boolean bl = oldGrowth = sample.biome == ModernBiome.OLD_GROWTH_PINE_TAIGA || sample.biome == ModernBiome.OLD_GROWTH_SPRUCE_TAIGA;
        if (!(giant || ordinary || oldGrowth && candidate.getRegistryName() != null && "minecraft".equals(candidate.getRegistryName().func_110624_b()))) {
            return candidate;
        }
        boolean hills = candidate == Biomes.field_76784_u || candidate == Biomes.field_150579_T || candidate == Biomes.field_150581_V || candidate == Biomes.field_185433_ae;
        switch (sample.biome) {
            case OLD_GROWTH_PINE_TAIGA: {
                return hills ? Biomes.field_150581_V : Biomes.field_150578_U;
            }
            case OLD_GROWTH_SPRUCE_TAIGA: {
                return hills ? Biomes.field_185433_ae : Biomes.field_185432_ad;
            }
            case TAIGA: {
                return giant ? (hills ? Biomes.field_76784_u : Biomes.field_76768_g) : candidate;
            }
            case SNOWY_TAIGA: {
                return giant ? (hills ? Biomes.field_150579_T : Biomes.field_150584_S) : candidate;
            }
        }
        return candidate;
    }

    private static boolean isIceAndFireGlacier(Biome biome) {
        if (biome == null || biome.getRegistryName() == null) {
            return false;
        }
        return "iceandfire".equals(biome.getRegistryName().func_110624_b()) && "glacier".equalsIgnoreCase(biome.getRegistryName().func_110623_a());
    }

    public boolean matches(Sample sample, String target) {
        String normalized;
        String string = normalized = target.indexOf(58) >= 0 ? target : "minecraft:" + target;
        if (normalized.equals(sample.biome.id)) {
            return true;
        }
        if ("minecraft:ocean".equals(normalized)) {
            return sample.role == TerrainRole.OCEAN || sample.role == TerrainRole.DEEP_OCEAN;
        }
        if ("minecraft:river".equals(normalized)) {
            return sample.role == TerrainRole.RIVER && !sample.biome.id.endsWith("frozen_river");
        }
        if ("minecraft:frozen_river".equals(normalized)) {
            return sample.biome == ModernBiome.FROZEN_RIVER;
        }
        if ("minecraft:beach".equals(normalized)) {
            return sample.biome == ModernBiome.BEACH;
        }
        if ("minecraft:swamp".equals(normalized) || "minecraft:mangrove_swamp".equals(normalized)) {
            return sample.role == TerrainRole.SWAMP;
        }
        return false;
    }

    public static TerrainRole roleOf(Biome biome) {
        if (biome == null) {
            return TerrainRole.LAND;
        }
        if (biome == Biomes.field_76789_p || biome == Biomes.field_76788_q) {
            return TerrainRole.MUSHROOM;
        }
        Set<BiomeDictionary.Type> types = FFDModernBiomeResolver.biomeTypes(biome);
        if (types.contains(BiomeDictionary.Type.MUSHROOM)) {
            return TerrainRole.MUSHROOM;
        }
        if (types.contains(BiomeDictionary.Type.OCEAN)) {
            return TerrainRole.OCEAN;
        }
        if (types.contains(BiomeDictionary.Type.RIVER)) {
            return TerrainRole.RIVER;
        }
        if (types.contains(BiomeDictionary.Type.BEACH)) {
            return TerrainRole.COAST;
        }
        if (types.contains(BiomeDictionary.Type.SWAMP)) {
            return TerrainRole.SWAMP;
        }
        return TerrainRole.LAND;
    }

    static Set<BiomeDictionary.Type> biomeTypes(Biome biome) {
        return BIOME_TYPES.computeIfAbsent(biome, BiomeDictionary::getTypes);
    }

    static boolean isCompatible(Sample sample, Biome candidate) {
        int modernTemperature;
        TerrainRole candidateRole = FFDModernBiomeResolver.roleOf(candidate);
        if (sample.role == TerrainRole.MUSHROOM) {
            if (candidateRole != TerrainRole.MUSHROOM) {
                return false;
            }
        } else if (sample.role == TerrainRole.DEEP_OCEAN || sample.role == TerrainRole.OCEAN) {
            if (candidateRole != TerrainRole.OCEAN) {
                return false;
            }
        } else if (sample.role == TerrainRole.RIVER) {
            if (candidateRole != TerrainRole.RIVER) {
                return false;
            }
        } else if (sample.role == TerrainRole.COAST) {
            boolean sandy = FFDModernBiomeResolver.biomeTypes(candidate).contains(BiomeDictionary.Type.SANDY);
            if (!(candidateRole == TerrainRole.COAST || sample.biome == ModernBiome.DESERT && sandy)) {
                return false;
            }
        } else if (sample.role == TerrainRole.SWAMP ? candidateRole != TerrainRole.SWAMP : candidateRole != TerrainRole.LAND) {
            return false;
        }
        if (!FFDModernBiomeResolver.isIceAndFireGlacier(candidate) && !FFDBiomeCandidateSelector.hasCompatibleFamily(sample, candidate)) {
            return false;
        }
        if (!(sample.biome != ModernBiome.FROZEN_OCEAN && sample.biome != ModernBiome.DEEP_FROZEN_OCEAN || FFDModernBiomeResolver.biomeTypes(candidate).contains(BiomeDictionary.Type.COLD) || FFDModernBiomeResolver.biomeTypes(candidate).contains(BiomeDictionary.Type.SNOWY))) {
            return false;
        }
        int candidateTemperature = FFDModernBiomeResolver.candidateTemperatureBand(candidate);
        return Math.abs(candidateTemperature - (modernTemperature = FFDModernBiomeResolver.temperatureBand(sample.temperature))) <= 1;
    }

    private boolean isValidCoast(int x, int z, ModernBiome biome) {
        int maximumSurface = 63 + (biome == ModernBiome.STONY_SHORE ? 20 : 8);
        if (this.data.preliminarySurfaceLevel(x, z) > maximumSurface) {
            return false;
        }
        for (int index = 0; index < COAST_CHECK_OFFSETS.length; index += 2) {
            if (!(this.router.continents.sample(x + COAST_CHECK_OFFSETS[index], 0, z + COAST_CHECK_OFFSETS[index + 1]) <= -0.19)) continue;
            return true;
        }
        return false;
    }

    private static TerrainRole roleFor(ModernBiome biome) {
        if (biome == ModernBiome.MUSHROOM_FIELDS) {
            return TerrainRole.MUSHROOM;
        }
        if (biome.isDeepOcean()) {
            return TerrainRole.DEEP_OCEAN;
        }
        if (biome.isOcean()) {
            return TerrainRole.OCEAN;
        }
        if (biome.isRiver()) {
            return TerrainRole.RIVER;
        }
        if (biome.isSwamp()) {
            return TerrainRole.SWAMP;
        }
        if (biome.isCoast()) {
            return TerrainRole.COAST;
        }
        return TerrainRole.LAND;
    }

    static int temperatureBand(double value) {
        return FFDModernBiomeResolver.index(value, new double[]{-0.45, -0.15, 0.2, 0.55});
    }

    static int candidateTemperatureBand(Biome biome) {
        boolean dry;
        Set<BiomeDictionary.Type> types = FFDModernBiomeResolver.biomeTypes(biome);
        if (types.contains(BiomeDictionary.Type.SNOWY)) {
            return 0;
        }
        if (types.contains(BiomeDictionary.Type.COLD)) {
            return 1;
        }
        boolean hot = types.contains(BiomeDictionary.Type.HOT);
        boolean bl = dry = types.contains(BiomeDictionary.Type.DRY) || types.contains(BiomeDictionary.Type.SANDY);
        if (hot && dry) {
            return 4;
        }
        if (hot) {
            return 3;
        }
        float temperature = biome.func_185353_n();
        if (temperature < 0.15f) {
            return 0;
        }
        if (temperature < 0.4f) {
            return 1;
        }
        if (temperature < 1.0f) {
            return 2;
        }
        return temperature < 1.5f ? 3 : 4;
    }

    private static int index(double value, double[] thresholds) {
        for (int i = 0; i < thresholds.length; ++i) {
            if (!(value < thresholds[i])) continue;
            return i;
        }
        return thresholds.length;
    }

    private static long key(int x, int z) {
        return HashCommon.mix((long)((long)x & 0xFFFFFFFFL | (long)z << 32));
    }

    public final class Sample {
        public final double temperature;
        public final double humidity;
        public final double continentalness;
        public final double erosion;
        public final double weirdness;
        public final ModernBiome biome;
        public final TerrainRole role;
        public final int sampleX;
        public final int sampleZ;

        private Sample(double temperature, double humidity, double continentalness, double erosion, double weirdness, ModernBiome biome, TerrainRole role, int sampleX, int sampleZ) {
            this.temperature = temperature;
            this.humidity = humidity;
            this.continentalness = continentalness;
            this.erosion = erosion;
            this.weirdness = weirdness;
            this.biome = biome;
            this.role = role;
            this.sampleX = sampleX;
            this.sampleZ = sampleZ;
        }

        public String modernId() {
            return this.biome.id;
        }

        public Biome fallbackBiome() {
            switch (this.biome) {
                case MUSHROOM_FIELDS: {
                    return Biomes.field_76789_p;
                }
                case DEEP_FROZEN_OCEAN: {
                    return Biomes.field_76776_l;
                }
                case DEEP_COLD_OCEAN: 
                case DEEP_OCEAN: 
                case DEEP_LUKEWARM_OCEAN: 
                case WARM_OCEAN: {
                    return Biomes.field_150575_M;
                }
                case FROZEN_OCEAN: 
                case COLD_OCEAN: {
                    return Biomes.field_76776_l;
                }
                case OCEAN: 
                case LUKEWARM_OCEAN: {
                    return Biomes.field_76771_b;
                }
                case SNOWY_PLAINS: 
                case ICE_SPIKES: {
                    return Biomes.field_76774_n;
                }
                case SNOWY_TAIGA: {
                    return Biomes.field_150584_S;
                }
                case TAIGA: {
                    return Biomes.field_76768_g;
                }
                case OLD_GROWTH_SPRUCE_TAIGA: {
                    return Biomes.field_185432_ad;
                }
                case OLD_GROWTH_PINE_TAIGA: {
                    return Biomes.field_150578_U;
                }
                case FOREST: 
                case FLOWER_FOREST: 
                case DAPPLED_FOREST: 
                case BIRCH_FOREST: 
                case OLD_GROWTH_BIRCH_FOREST: 
                case CHERRY_GROVE: {
                    return Biomes.field_76767_f;
                }
                case DARK_FOREST: 
                case PALE_GARDEN: {
                    return Biomes.field_150585_R;
                }
                case SAVANNA: 
                case WINDSWEPT_SAVANNA: {
                    return Biomes.field_150588_X;
                }
                case SAVANNA_PLATEAU: {
                    return Biomes.field_150587_Y;
                }
                case JUNGLE: 
                case SPARSE_JUNGLE: 
                case BAMBOO_JUNGLE: {
                    return Biomes.field_76782_w;
                }
                case DESERT: {
                    return Biomes.field_76769_d;
                }
                case BADLANDS: 
                case ERODED_BADLANDS: {
                    return Biomes.field_150589_Z;
                }
                case WOODED_BADLANDS: {
                    return Biomes.field_150607_aa;
                }
                case STONY_SHORE: {
                    return Biomes.field_150576_N;
                }
                case SWAMP: 
                case MANGROVE_SWAMP: {
                    return Biomes.field_76780_h;
                }
                case BEACH: {
                    return Biomes.field_76787_r;
                }
                case SNOWY_BEACH: {
                    return Biomes.field_150577_O;
                }
                case FROZEN_RIVER: {
                    return Biomes.field_76777_m;
                }
                case RIVER: {
                    return Biomes.field_76781_i;
                }
                case JAGGED_PEAKS: 
                case STONY_PEAKS: 
                case WINDSWEPT_GRAVELLY_HILLS: 
                case WINDSWEPT_HILLS: 
                case WINDSWEPT_FOREST: {
                    return Biomes.field_76770_e;
                }
                case FROZEN_PEAKS: 
                case GROVE: 
                case SNOWY_SLOPES: 
                case MEADOW: {
                    return Biomes.field_76775_o;
                }
            }
            return Biomes.field_76772_c;
        }
    }

    public static enum ModernBiome {
        MUSHROOM_FIELDS("minecraft:mushroom_fields"),
        DEEP_FROZEN_OCEAN("minecraft:deep_frozen_ocean"),
        DEEP_COLD_OCEAN("minecraft:deep_cold_ocean"),
        DEEP_OCEAN("minecraft:deep_ocean"),
        DEEP_LUKEWARM_OCEAN("minecraft:deep_lukewarm_ocean"),
        WARM_OCEAN("minecraft:warm_ocean"),
        FROZEN_OCEAN("minecraft:frozen_ocean"),
        COLD_OCEAN("minecraft:cold_ocean"),
        OCEAN("minecraft:ocean"),
        LUKEWARM_OCEAN("minecraft:lukewarm_ocean"),
        SNOWY_PLAINS("minecraft:snowy_plains"),
        SNOWY_TAIGA("minecraft:snowy_taiga"),
        TAIGA("minecraft:taiga"),
        PLAINS("minecraft:plains"),
        FOREST("minecraft:forest"),
        OLD_GROWTH_SPRUCE_TAIGA("minecraft:old_growth_spruce_taiga"),
        FLOWER_FOREST("minecraft:flower_forest"),
        BIRCH_FOREST("minecraft:birch_forest"),
        DARK_FOREST("minecraft:dark_forest"),
        SAVANNA("minecraft:savanna"),
        JUNGLE("minecraft:jungle"),
        DESERT("minecraft:desert"),
        ICE_SPIKES("minecraft:ice_spikes"),
        DAPPLED_FOREST("minecraft:dappled_forest"),
        OLD_GROWTH_PINE_TAIGA("minecraft:old_growth_pine_taiga"),
        SUNFLOWER_PLAINS("minecraft:sunflower_plains"),
        OLD_GROWTH_BIRCH_FOREST("minecraft:old_growth_birch_forest"),
        SPARSE_JUNGLE("minecraft:sparse_jungle"),
        BAMBOO_JUNGLE("minecraft:bamboo_jungle"),
        MEADOW("minecraft:meadow"),
        PALE_GARDEN("minecraft:pale_garden"),
        SAVANNA_PLATEAU("minecraft:savanna_plateau"),
        BADLANDS("minecraft:badlands"),
        WOODED_BADLANDS("minecraft:wooded_badlands"),
        CHERRY_GROVE("minecraft:cherry_grove"),
        ERODED_BADLANDS("minecraft:eroded_badlands"),
        WINDSWEPT_GRAVELLY_HILLS("minecraft:windswept_gravelly_hills"),
        WINDSWEPT_HILLS("minecraft:windswept_hills"),
        WINDSWEPT_FOREST("minecraft:windswept_forest"),
        STONY_SHORE("minecraft:stony_shore"),
        SWAMP("minecraft:swamp"),
        MANGROVE_SWAMP("minecraft:mangrove_swamp"),
        BEACH("minecraft:beach"),
        SNOWY_BEACH("minecraft:snowy_beach"),
        WINDSWEPT_SAVANNA("minecraft:windswept_savanna"),
        FROZEN_RIVER("minecraft:frozen_river"),
        RIVER("minecraft:river"),
        JAGGED_PEAKS("minecraft:jagged_peaks"),
        FROZEN_PEAKS("minecraft:frozen_peaks"),
        STONY_PEAKS("minecraft:stony_peaks"),
        GROVE("minecraft:grove"),
        SNOWY_SLOPES("minecraft:snowy_slopes");

        private final String id;

        private ModernBiome(String id) {
            this.id = id;
        }

        public String id() {
            return this.id;
        }

        public boolean isOcean() {
            return this.name().contains("OCEAN") && !this.isDeepOcean();
        }

        public boolean isDeepOcean() {
            return this.name().startsWith("DEEP_");
        }

        public boolean isRiver() {
            return this == RIVER || this == FROZEN_RIVER;
        }

        public boolean isSwamp() {
            return this == SWAMP || this == MANGROVE_SWAMP;
        }

        public boolean isCoast() {
            return this == BEACH || this == SNOWY_BEACH || this == STONY_SHORE;
        }
    }

    public static enum TerrainRole {
        MUSHROOM,
        DEEP_OCEAN,
        OCEAN,
        RIVER,
        COAST,
        SWAMP,
        LAND;

    }
}

