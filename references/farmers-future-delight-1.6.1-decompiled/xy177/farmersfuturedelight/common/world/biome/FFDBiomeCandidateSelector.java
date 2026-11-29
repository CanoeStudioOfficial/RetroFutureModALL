/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.HashCommon
 *  net.minecraft.init.Biomes
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.biome.BiomeDesert
 *  net.minecraft.world.biome.BiomeHills
 *  net.minecraft.world.biome.BiomeJungle
 *  net.minecraft.world.biome.BiomeMesa
 *  net.minecraft.world.biome.BiomeSavanna
 *  net.minecraft.world.biome.BiomeSnow
 *  net.minecraft.world.biome.BiomeTaiga
 *  net.minecraftforge.common.BiomeDictionary
 *  net.minecraftforge.common.BiomeDictionary$Type
 *  net.minecraftforge.common.BiomeManager
 *  net.minecraftforge.common.BiomeManager$BiomeEntry
 *  net.minecraftforge.common.BiomeManager$BiomeType
 *  net.minecraftforge.fml.common.Loader
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.world.biome;

import it.unimi.dsi.fastutil.HashCommon;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.init.Biomes;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeDesert;
import net.minecraft.world.biome.BiomeHills;
import net.minecraft.world.biome.BiomeJungle;
import net.minecraft.world.biome.BiomeMesa;
import net.minecraft.world.biome.BiomeSavanna;
import net.minecraft.world.biome.BiomeSnow;
import net.minecraft.world.biome.BiomeTaiga;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.common.BiomeManager;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDBiomes;
import xy177.farmersfuturedelight.common.world.biome.FFDModernBiomeResolver;

final class FFDBiomeCandidateSelector {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Biome Candidates");
    private static final int MAX_CELL_CACHE = 32768;
    private static final int DEFAULT_MODDED_WEIGHT = 3;
    private static final int DEFAULT_SPECIAL_WEIGHT = 10;
    private static final int REGION_SIZE = 1024;
    private static final int REGION_CANDIDATES = 12;
    private static final double REGION_JITTER = 0.72;
    private static final long REGION_SHAPE_SALT = 2611923443488327891L;
    private static final long REGION_SELECTION_SALT = 1376283091369227076L;
    private static final double LEGACY_REGION_SCALE = 640.0;
    private static final double LEGACY_REGION_DETAIL_SCALE = 160.0;
    private static final double LEGACY_REGION_DETAIL_STRENGTH = 0.25;
    private static final double LEGACY_REGION_VARIATION = 0.22;
    private static final double WEIGHT_INFLUENCE = 0.045;
    private static final double FALLBACK_BONUS = 0.12;
    private static final double VANILLA_MUTATION_CHANCE = 0.034482758620689655;
    private static final double VANILLA_HILLS_CHANCE = 0.3333333333333333;
    private static final int VANILLA_VARIANT_REGION_SIZE = 128;
    private static final long VANILLA_VARIANT_SALT = -6626703657320631856L;
    private static final long VANILLA_MUTATION_SALT = 589684135938649225L;
    private static final Map<Biome, Family> BIOME_FAMILIES = new ConcurrentHashMap<Biome, Family>();
    private static final double[] TEMPERATURE_MIN = new double[]{-1.0, -0.45, -0.15, 0.2, 0.55};
    private static final double[] TEMPERATURE_MAX = new double[]{-0.45, -0.15, 0.2, 0.55, 1.0};
    private static final double[] HUMIDITY_MIN = new double[]{-1.0, -0.35, -0.1, 0.1, 0.3};
    private static final double[] HUMIDITY_MAX = new double[]{-0.35, -0.1, 0.1, 0.3, 1.0};
    private final long seed;
    private final boolean biomesOPlentyLoaded;
    private final List<Entry> entries;
    private final List<Biome> spawnBiomes;
    private final Entry iceAndFireGlacier;
    private final double iceAndFireGlacierShare;
    private final ThreadLocal<CandidateScratch> candidateScratch = new ThreadLocal<CandidateScratch>(){

        @Override
        protected CandidateScratch initialValue() {
            return new CandidateScratch();
        }
    };
    private final Map<Long, Biome> cellCache = new LinkedHashMap<Long, Biome>(32768, 0.75f, true){

        @Override
        protected boolean removeEldestEntry(Map.Entry<Long, Biome> eldest) {
            return this.size() > 32768;
        }
    };

    FFDBiomeCandidateSelector(long seed) {
        this.seed = seed;
        this.biomesOPlentyLoaded = Loader.isModLoaded((String)"biomesoplenty");
        this.entries = FFDBiomeCandidateSelector.loadEntries();
        this.spawnBiomes = FFDBiomeCandidateSelector.buildSpawnBiomes(this.entries);
        this.iceAndFireGlacier = FFDBiomeCandidateSelector.findIceAndFireGlacier(this.entries);
        this.iceAndFireGlacierShare = FFDBiomeCandidateSelector.sourcePoolShare(this.iceAndFireGlacier == null ? null : this.iceAndFireGlacier.biome);
        LOGGER.info("Loaded {} unified climate-biome candidates for ffd_cac", (Object)this.entries.size());
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    Biome select(FFDModernBiomeResolver.Sample sample, int blockX, int blockZ) {
        int cellX = Math.floorDiv(blockX, 4) * 4;
        int cellZ = Math.floorDiv(blockZ, 4) * 4;
        long key = FFDBiomeCandidateSelector.cellKey(cellX, cellZ);
        Map<Long, Biome> map = this.cellCache;
        synchronized (map) {
            if (this.cellCache.containsKey(key)) {
                return this.cellCache.get(key);
            }
        }
        Biome selected = this.selectUncached(sample, cellX, cellZ);
        Map<Long, Biome> map2 = this.cellCache;
        synchronized (map2) {
            this.cellCache.put(key, selected);
        }
        return selected;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void clearCache() {
        Map<Long, Biome> map = this.cellCache;
        synchronized (map) {
            this.cellCache.clear();
        }
    }

    List<Biome> spawnBiomes() {
        return this.spawnBiomes;
    }

    private Biome selectUncached(FFDModernBiomeResolver.Sample sample, int blockX, int blockZ) {
        if (this.useIceAndFireGlacier(sample, blockX, blockZ)) {
            return this.iceAndFireGlacier.biome;
        }
        Biome exactMountain = FFDBiomes.forModernBiome(sample.biome);
        if (exactMountain != null) {
            return exactMountain;
        }
        Biome fallback = sample.fallbackBiome();
        Family targetFamily = FFDBiomeCandidateSelector.familyOf(sample.biome);
        if (!this.biomesOPlentyLoaded) {
            Biome selected = this.selectLegacy(sample, blockX, blockZ, fallback, targetFamily);
            return this.applyVanillaSubBiomeVariant(sample, selected, blockX, blockZ);
        }
        CandidateScratch scratch = this.candidateScratch.get();
        Entry[] candidates = scratch.entries;
        double[] scores = scratch.scores;
        int candidateCount = 0;
        for (Entry entry : this.entries) {
            int insertion;
            if (!FFDModernBiomeResolver.isCompatible(sample, entry.biome)) continue;
            double score = FFDBiomeCandidateSelector.climateScore(entry, sample, targetFamily, fallback);
            for (insertion = candidateCount; insertion > 0 && score < scores[insertion - 1]; --insertion) {
            }
            if (insertion >= 12) continue;
            int copyLength = Math.min(candidateCount, 11) - insertion;
            if (copyLength > 0) {
                System.arraycopy(candidates, insertion, candidates, insertion + 1, copyLength);
                System.arraycopy(scores, insertion, scores, insertion + 1, copyLength);
            }
            candidates[insertion] = entry;
            scores[insertion] = score;
            if (candidateCount >= 12) continue;
            ++candidateCount;
        }
        if (candidateCount == 0) {
            return this.applyVanillaSubBiomeVariant(sample, fallback, blockX, blockZ);
        }
        long region = this.regionSeed(blockX, blockZ, targetFamily, FFDModernBiomeResolver.temperatureBand(sample.temperature), FFDBiomeCandidateSelector.climateBand(sample.humidity, HUMIDITY_MAX));
        double totalWeight = 0.0;
        for (int i = 0; i < candidateCount; ++i) {
            totalWeight += FFDBiomeCandidateSelector.selectionWeight(candidates[i], scores[i], scores[0]);
        }
        double selectedWeight = FFDBiomeCandidateSelector.unit01(region) * totalWeight;
        for (int i = 0; i < candidateCount; ++i) {
            if (!((selectedWeight -= FFDBiomeCandidateSelector.selectionWeight(candidates[i], scores[i], scores[0])) <= 0.0)) continue;
            Biome selected = candidates[i].biome;
            return this.applyVanillaSubBiomeVariant(sample, selected, blockX, blockZ);
        }
        Biome selected = candidates[candidateCount - 1].biome;
        return this.applyVanillaSubBiomeVariant(sample, selected, blockX, blockZ);
    }

    private Biome selectLegacy(FFDModernBiomeResolver.Sample sample, int blockX, int blockZ, Biome fallback, Family targetFamily) {
        Entry best = null;
        double bestScore = Double.MAX_VALUE;
        for (Entry entry : this.entries) {
            if (!FFDModernBiomeResolver.isCompatible(sample, entry.biome)) continue;
            double score = FFDBiomeCandidateSelector.climateScore(entry, sample, targetFamily, fallback);
            if (!((score -= this.legacyRegionalVariation(entry.salt, blockX, blockZ) * 0.22) < bestScore)) continue;
            bestScore = score;
            best = entry;
        }
        return best == null ? fallback : best.biome;
    }

    private static double climateScore(Entry entry, FFDModernBiomeResolver.Sample sample, Family targetFamily, Biome fallback) {
        double score = entry.profile.fitness(sample, targetFamily);
        score -= entry.weightInfluence;
        if (entry.biome == fallback) {
            score -= 0.12;
        }
        return score;
    }

    private static double selectionWeight(Entry entry, double score, double bestScore) {
        return (double)Math.max(1, entry.weight) / (1.0 + Math.max(0.0, score - bestScore) * 8.0);
    }

    private double legacyRegionalVariation(long salt, int blockX, int blockZ) {
        double broad = this.valueNoise(blockX, blockZ, 640.0, salt);
        double detail = this.valueNoise(blockX, blockZ, 160.0, salt ^ 0x9E3779B97F4A7C15L);
        return (broad + detail * 0.25) / 1.25;
    }

    private double valueNoise(int blockX, int blockZ, double scale, long salt) {
        double latticeX = (double)blockX / scale;
        double latticeZ = (double)blockZ / scale;
        int cellX = (int)Math.floor(latticeX);
        int cellZ = (int)Math.floor(latticeZ);
        double localX = FFDBiomeCandidateSelector.fade(latticeX - (double)cellX);
        double localZ = FFDBiomeCandidateSelector.fade(latticeZ - (double)cellZ);
        double x0 = FFDBiomeCandidateSelector.unitSigned(FFDBiomeCandidateSelector.mix(this.seed ^ salt, cellX, cellZ)) * 2.0;
        double x1 = FFDBiomeCandidateSelector.unitSigned(FFDBiomeCandidateSelector.mix(this.seed ^ salt, cellX + 1, cellZ)) * 2.0;
        double x2 = FFDBiomeCandidateSelector.unitSigned(FFDBiomeCandidateSelector.mix(this.seed ^ salt, cellX, cellZ + 1)) * 2.0;
        double x3 = FFDBiomeCandidateSelector.unitSigned(FFDBiomeCandidateSelector.mix(this.seed ^ salt, cellX + 1, cellZ + 1)) * 2.0;
        return FFDBiomeCandidateSelector.lerp(FFDBiomeCandidateSelector.lerp(x0, x1, localX), FFDBiomeCandidateSelector.lerp(x2, x3, localX), localZ);
    }

    private long regionSeed(int blockX, int blockZ, Family family, int temperature, int humidity) {
        long climate = 0x13198A2E03707344L ^ (long)family.ordinal() * -7046029254386353131L ^ (long)temperature * -4417276706812531889L ^ (long)humidity * 1609587929392839161L;
        return this.regionSeed(blockX, blockZ, 1024, 2611923443488327891L, climate);
    }

    private long regionSeed(int blockX, int blockZ, int regionSize, long shapeSalt, long selectionSalt) {
        int cellX = Math.floorDiv(blockX, regionSize);
        int cellZ = Math.floorDiv(blockZ, regionSize);
        int selectedX = cellX;
        int selectedZ = cellZ;
        double bestDistance = Double.MAX_VALUE;
        for (int offsetX = -1; offsetX <= 1; ++offsetX) {
            for (int offsetZ = -1; offsetZ <= 1; ++offsetZ) {
                double centerZ;
                double deltaZ;
                int candidateX = cellX + offsetX;
                int candidateZ = cellZ + offsetZ;
                long shape = FFDBiomeCandidateSelector.mix(this.seed ^ shapeSalt, candidateX, candidateZ);
                double centerX = ((double)candidateX + 0.5) * (double)regionSize + (FFDBiomeCandidateSelector.unit01(shape) - 0.5) * (double)regionSize * 0.72;
                double deltaX = (double)blockX - centerX;
                double distance = deltaX * deltaX + (deltaZ = (double)blockZ - (centerZ = ((double)candidateZ + 0.5) * (double)regionSize + (FFDBiomeCandidateSelector.unit01(FFDBiomeCandidateSelector.mix(shape ^ shapeSalt, candidateZ, candidateX)) - 0.5) * (double)regionSize * 0.72)) * deltaZ;
                if (!(distance < bestDistance)) continue;
                bestDistance = distance;
                selectedX = candidateX;
                selectedZ = candidateZ;
            }
        }
        return FFDBiomeCandidateSelector.mix(this.seed ^ selectionSalt, selectedX, selectedZ);
    }

    private static List<Entry> loadEntries() {
        LinkedHashMap<Biome, Integer> weights = new LinkedHashMap<Biome, Integer>();
        for (BiomeManager.BiomeType type : BiomeManager.BiomeType.values()) {
            for (BiomeManager.BiomeEntry entry : BiomeManager.getBiomes((BiomeManager.BiomeType)type)) {
                FFDBiomeCandidateSelector.mergeWeight(weights, entry.biome, entry.field_76292_a);
            }
        }
        for (Biome biome : BiomeManager.oceanBiomes) {
            FFDBiomeCandidateSelector.mergeWeight(weights, biome, 10);
        }
        Map<Biome, Integer> bopWeights = FFDBiomeCandidateSelector.loadBiomesOPlentyWeights();
        for (Map.Entry<Biome, Integer> entry : bopWeights.entrySet()) {
            FFDBiomeCandidateSelector.mergeWeight(weights, entry.getKey(), entry.getValue());
        }
        FFDBiomeCandidateSelector.loadConfiguredCandidates(weights);
        FFDBiomeCandidateSelector.loadVanillaSubBiomeCandidates(weights);
        ArrayList<Entry> loaded = new ArrayList<Entry>();
        for (Map.Entry entry : weights.entrySet()) {
            if (!FFDBiomeCandidateSelector.isCandidate((Biome)entry.getKey()) || (Integer)entry.getValue() <= 0) continue;
            loaded.add(new Entry((Biome)entry.getKey(), (Integer)entry.getValue()));
        }
        Collections.sort(loaded, Comparator.comparing(rec$ -> ((Entry)rec$).registryName()));
        return Collections.unmodifiableList(loaded);
    }

    private static void loadVanillaSubBiomeCandidates(Map<Biome, Integer> weights) {
        Biome[] hills = new Biome[]{Biomes.field_76786_s, Biomes.field_76785_t, Biomes.field_76784_u, Biomes.field_76783_v, Biomes.field_76792_x, Biomes.field_150582_Q, Biomes.field_150579_T, Biomes.field_150581_V, Biomes.field_150580_W, Biomes.field_150587_Y, Biomes.field_76775_o};
        Biome[] mutations = new Biome[]{Biomes.field_185441_Q, Biomes.field_185442_R, Biomes.field_185443_S, Biomes.field_185444_T, Biomes.field_150590_f, Biomes.field_150599_m, Biomes.field_185445_W, Biomes.field_185446_X, Biomes.field_185447_Y, Biomes.field_185448_Z, Biomes.field_185429_aa, Biomes.field_185430_ab, Biomes.field_185431_ac, Biomes.field_185432_ad, Biomes.field_185433_ae, Biomes.field_185434_af, Biomes.field_185435_ag, Biomes.field_185436_ah, Biomes.field_185437_ai, Biomes.field_185438_aj, Biomes.field_185439_ak};
        for (Biome biome : hills) {
            FFDBiomeCandidateSelector.mergeWeight(weights, biome, 3);
        }
        for (Biome biome : mutations) {
            FFDBiomeCandidateSelector.mergeWeight(weights, biome, 1);
        }
    }

    private Biome applyVanillaSubBiomeVariant(FFDModernBiomeResolver.Sample sample, Biome selected, int blockX, int blockZ) {
        if (selected == null || FFDBiomeCandidateSelector.isVanillaSubBiome(selected)) {
            return selected;
        }
        long variantSeed = this.regionSeed(blockX, blockZ, 128, -6626703657320631856L, -6626703657320631856L);
        Biome mutation = Biome.func_185356_b((Biome)selected);
        if (mutation != null && FFDModernBiomeResolver.isCompatible(sample, mutation) && FFDBiomeCandidateSelector.unit01(FFDBiomeCandidateSelector.mix(variantSeed ^ 0x82EFA98EC4E6C89L, 0, 0)) < 0.034482758620689655) {
            return mutation;
        }
        Biome hills = FFDBiomeCandidateSelector.vanillaHillsBiome(selected);
        if (hills != null && FFDModernBiomeResolver.isCompatible(sample, hills)) {
            double chance;
            double d = chance = selected == Biomes.field_76772_c ? 0.1111111111111111 : 0.3333333333333333;
            if (FFDBiomeCandidateSelector.unit01(variantSeed) < chance) {
                return hills;
            }
        }
        return selected;
    }

    private static Biome vanillaHillsBiome(Biome biome) {
        if (biome == Biomes.field_76772_c) {
            return Biomes.field_76785_t;
        }
        if (biome == Biomes.field_76769_d) {
            return Biomes.field_76786_s;
        }
        if (biome == Biomes.field_76767_f) {
            return Biomes.field_76785_t;
        }
        if (biome == Biomes.field_150583_P) {
            return Biomes.field_150582_Q;
        }
        if (biome == Biomes.field_76768_g) {
            return Biomes.field_76784_u;
        }
        if (biome == Biomes.field_150578_U) {
            return Biomes.field_150581_V;
        }
        if (biome == Biomes.field_150584_S) {
            return Biomes.field_150579_T;
        }
        if (biome == Biomes.field_76782_w) {
            return Biomes.field_76792_x;
        }
        if (biome == Biomes.field_76774_n) {
            return Biomes.field_76775_o;
        }
        if (biome == Biomes.field_76770_e) {
            return Biomes.field_150580_W;
        }
        if (biome == Biomes.field_150588_X) {
            return Biomes.field_150587_Y;
        }
        return null;
    }

    private static boolean isVanillaSubBiome(Biome biome) {
        return biome == Biomes.field_76786_s || biome == Biomes.field_76785_t || biome == Biomes.field_76784_u || biome == Biomes.field_76783_v || biome == Biomes.field_76792_x || biome == Biomes.field_150582_Q || biome == Biomes.field_150579_T || biome == Biomes.field_150581_V || biome == Biomes.field_150580_W || biome == Biomes.field_150587_Y || biome == Biomes.field_76775_o || biome == Biomes.field_185441_Q || biome == Biomes.field_185442_R || biome == Biomes.field_185443_S || biome == Biomes.field_185444_T || biome == Biomes.field_150590_f || biome == Biomes.field_150599_m || biome == Biomes.field_185445_W || biome == Biomes.field_185446_X || biome == Biomes.field_185447_Y || biome == Biomes.field_185448_Z || biome == Biomes.field_185429_aa || biome == Biomes.field_185430_ab || biome == Biomes.field_185431_ac || biome == Biomes.field_185432_ad || biome == Biomes.field_185433_ae || biome == Biomes.field_185434_af || biome == Biomes.field_185435_ag || biome == Biomes.field_185436_ah || biome == Biomes.field_185437_ai || biome == Biomes.field_185438_aj || biome == Biomes.field_185439_ak;
    }

    private static void loadConfiguredCandidates(Map<Biome, Integer> weights) {
        String[] configuredNames = FFDConfig.cavesAndCliffsAdditionalBiomeCandidates;
        if (configuredNames == null) {
            return;
        }
        for (String configuredName : configuredNames) {
            ResourceLocation name;
            String trimmed;
            String string = trimmed = configuredName == null ? "" : configuredName.trim();
            if (trimmed.isEmpty()) continue;
            try {
                name = new ResourceLocation(trimmed);
            }
            catch (RuntimeException exception) {
                FFDBiomeCandidateSelector.logConfiguredCandidate(trimmed, "invalid registry name");
                continue;
            }
            Biome biome = (Biome)ForgeRegistries.BIOMES.getValue(name);
            if (biome == null) {
                FFDBiomeCandidateSelector.logConfiguredCandidate(trimmed, "biome is not registered");
                continue;
            }
            if (!FFDBiomeCandidateSelector.isCandidate(biome)) {
                FFDBiomeCandidateSelector.logConfiguredCandidate(trimmed, "biome is not eligible for the Overworld candidate pool");
                continue;
            }
            int weight = 3;
            if (BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.RARE)) {
                weight = Math.max(1, weight / 3);
            }
            FFDBiomeCandidateSelector.mergeWeight(weights, biome, weight);
            FFDBiomeCandidateSelector.logConfiguredCandidate(trimmed, "included with weight " + weight);
        }
    }

    private static void logConfiguredCandidate(String name, String decision) {
        if (FFDConfig.logAutoCompatibilityDecisions) {
            LOGGER.info("ffd_cac additional biome candidate {}: {}", (Object)name, (Object)decision);
        }
    }

    private static List<Biome> buildSpawnBiomes(List<Entry> entries) {
        ArrayList<Biome> biomes = new ArrayList<Biome>();
        for (Entry entry : entries) {
            FFDModernBiomeResolver.TerrainRole role = FFDModernBiomeResolver.roleOf(entry.biome);
            if (role == FFDModernBiomeResolver.TerrainRole.OCEAN || role == FFDModernBiomeResolver.TerrainRole.RIVER) continue;
            biomes.add(entry.biome);
        }
        for (Biome biome : FFDBiomes.MOUNTAIN_BIOMES) {
            if (biome == null || biomes.contains(biome)) continue;
            biomes.add(biome);
        }
        return Collections.unmodifiableList(biomes);
    }

    private static void mergeWeight(Map<Biome, Integer> weights, Biome biome, int weight) {
        if (!FFDBiomeCandidateSelector.isCandidate(biome) || weight <= 0) {
            return;
        }
        Integer old = weights.get(biome);
        if (old == null || weight > old) {
            weights.put(biome, weight);
        }
    }

    private static boolean isCandidate(Biome biome) {
        if (biome == null || biome.getRegistryName() == null || FFDBiomeCandidateSelector.isOtherDimensionBiome(biome)) {
            return false;
        }
        ResourceLocation name = biome.getRegistryName();
        if (!"farmers_future_delight".equals(name.func_110624_b())) {
            return true;
        }
        for (Biome mountain : FFDBiomes.MOUNTAIN_BIOMES) {
            if (biome != mountain) continue;
            return false;
        }
        return false;
    }

    private boolean useIceAndFireGlacier(FFDModernBiomeResolver.Sample sample, int blockX, int blockZ) {
        if (this.iceAndFireGlacier == null || this.iceAndFireGlacierShare <= 0.0 || !FFDModernBiomeResolver.isCompatible(sample, this.iceAndFireGlacier.biome)) {
            return false;
        }
        long region = this.regionSeed(blockX, blockZ, Family.GENERIC, 0, 0);
        return FFDBiomeCandidateSelector.unit01(region ^ this.iceAndFireGlacier.salt) < this.iceAndFireGlacierShare;
    }

    private static Entry findIceAndFireGlacier(List<Entry> entries) {
        for (Entry entry : entries) {
            ResourceLocation name = entry.biome.getRegistryName();
            if (name == null || !"iceandfire".equals(name.func_110624_b()) || !"glacier".equalsIgnoreCase(name.func_110623_a())) continue;
            return entry;
        }
        return null;
    }

    private static double sourcePoolShare(Biome target) {
        if (target == null) {
            return 0.0;
        }
        double share = 0.0;
        for (BiomeManager.BiomeType type : BiomeManager.BiomeType.values()) {
            int totalWeight = 0;
            int targetWeight = 0;
            for (BiomeManager.BiomeEntry entry : BiomeManager.getBiomes((BiomeManager.BiomeType)type)) {
                totalWeight += Math.max(0, entry.field_76292_a);
                if (entry.biome != target) continue;
                targetWeight += Math.max(0, entry.field_76292_a);
            }
            if (targetWeight <= 0 || totalWeight <= 0) continue;
            share = Math.max(share, (double)targetWeight / (double)totalWeight);
        }
        return share;
    }

    private static Map<Biome, Integer> loadBiomesOPlentyWeights() {
        if (!Loader.isModLoaded((String)"biomesoplenty")) {
            return Collections.emptyMap();
        }
        try {
            Class<?> climatesClass = Class.forName("biomesoplenty.api.enums.BOPClimates");
            Method valuesMethod = climatesClass.getMethod("values", new Class[0]);
            Field landBiomesField = climatesClass.getDeclaredField("landBiomes");
            landBiomesField.setAccessible(true);
            LinkedHashMap<Biome, Integer> weights = new LinkedHashMap<Biome, Integer>();
            for (Object climate : (Object[])valuesMethod.invoke(null, new Object[0])) {
                for (Object weightedEntry : (List)landBiomesField.get(climate)) {
                    Field biomeField = weightedEntry.getClass().getField("biome");
                    Field weightField = weightedEntry.getClass().getField("weight");
                    Biome biome = (Biome)biomeField.get(weightedEntry);
                    int weight = weightField.getInt(weightedEntry);
                    if (!FFDBiomeCandidateSelector.isCandidate(biome) || weight <= 0) continue;
                    weights.put(biome, weights.getOrDefault(biome, 0) + weight);
                }
            }
            LOGGER.info("Loaded {} Biomes O' Plenty climate weights for ffd_cac", (Object)weights.size());
            return weights;
        }
        catch (LinkageError | ReflectiveOperationException | RuntimeException exception) {
            LOGGER.warn("Could not read optional Biomes O' Plenty biome weights", exception);
            return Collections.emptyMap();
        }
    }

    private static boolean isOtherDimensionBiome(Biome biome) {
        return BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.NETHER) || BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.END) || BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.VOID);
    }

    private static Family familyOf(FFDModernBiomeResolver.ModernBiome biome) {
        switch (biome) {
            case MUSHROOM_FIELDS: {
                return Family.MUSHROOM;
            }
            case DEEP_FROZEN_OCEAN: 
            case DEEP_COLD_OCEAN: 
            case DEEP_OCEAN: 
            case DEEP_LUKEWARM_OCEAN: 
            case WARM_OCEAN: 
            case FROZEN_OCEAN: 
            case COLD_OCEAN: 
            case OCEAN: 
            case LUKEWARM_OCEAN: {
                return Family.OCEAN;
            }
            case FROZEN_RIVER: 
            case RIVER: {
                return Family.RIVER;
            }
            case BEACH: 
            case SNOWY_BEACH: 
            case STONY_SHORE: {
                return Family.COAST;
            }
            case SWAMP: 
            case MANGROVE_SWAMP: {
                return Family.SWAMP;
            }
            case TAIGA: 
            case SNOWY_TAIGA: 
            case OLD_GROWTH_PINE_TAIGA: 
            case OLD_GROWTH_SPRUCE_TAIGA: {
                return Family.TAIGA;
            }
            case FOREST: 
            case FLOWER_FOREST: 
            case BIRCH_FOREST: 
            case OLD_GROWTH_BIRCH_FOREST: 
            case DARK_FOREST: 
            case DAPPLED_FOREST: 
            case PALE_GARDEN: 
            case CHERRY_GROVE: {
                return Family.FOREST;
            }
            case JUNGLE: 
            case SPARSE_JUNGLE: 
            case BAMBOO_JUNGLE: {
                return Family.JUNGLE;
            }
            case SAVANNA: 
            case SAVANNA_PLATEAU: 
            case WINDSWEPT_SAVANNA: {
                return Family.SAVANNA;
            }
            case DESERT: {
                return Family.DESERT;
            }
            case BADLANDS: 
            case WOODED_BADLANDS: 
            case ERODED_BADLANDS: {
                return Family.BADLANDS;
            }
            case WINDSWEPT_GRAVELLY_HILLS: 
            case WINDSWEPT_HILLS: 
            case WINDSWEPT_FOREST: {
                return Family.HILLS;
            }
            case JAGGED_PEAKS: 
            case FROZEN_PEAKS: 
            case STONY_PEAKS: 
            case GROVE: 
            case SNOWY_SLOPES: 
            case MEADOW: {
                return Family.MOUNTAIN;
            }
        }
        return Family.PLAINS;
    }

    private static Family familyOf(Biome biome) {
        return BIOME_FAMILIES.computeIfAbsent(biome, FFDBiomeCandidateSelector::classifyFamily);
    }

    static boolean hasCompatibleFamily(FFDModernBiomeResolver.Sample sample, Biome candidate) {
        boolean stone;
        Family actual;
        Family target = FFDBiomeCandidateSelector.familyOf(sample.biome);
        if (!(target == (actual = FFDBiomeCandidateSelector.familyOf(candidate)) || target.isRelief() && actual.isRelief())) {
            return false;
        }
        if (target == Family.COAST && (stone = candidate.field_76752_A.func_177230_c() == Blocks.field_150348_b || candidate.field_76752_A.func_177230_c() == Blocks.field_150351_n) != (sample.biome == FFDModernBiomeResolver.ModernBiome.STONY_SHORE)) {
            return false;
        }
        if (sample.role == FFDModernBiomeResolver.TerrainRole.LAND || sample.role == FFDModernBiomeResolver.TerrainRole.COAST || sample.role == FFDModernBiomeResolver.TerrainRole.RIVER) {
            Biome fallback = sample.fallbackBiome();
            boolean snowy = candidate.func_150559_j() || FFDModernBiomeResolver.biomeTypes(candidate).contains(BiomeDictionary.Type.SNOWY);
            boolean targetSnowy = fallback.func_150559_j() || FFDModernBiomeResolver.biomeTypes(fallback).contains(BiomeDictionary.Type.SNOWY);
            return snowy == targetSnowy;
        }
        return true;
    }

    private static Family classifyFamily(Biome biome) {
        FFDModernBiomeResolver.TerrainRole role = FFDModernBiomeResolver.roleOf(biome);
        if (role == FFDModernBiomeResolver.TerrainRole.MUSHROOM) {
            return Family.MUSHROOM;
        }
        if (role == FFDModernBiomeResolver.TerrainRole.OCEAN) {
            return Family.OCEAN;
        }
        if (role == FFDModernBiomeResolver.TerrainRole.RIVER) {
            return Family.RIVER;
        }
        if (role == FFDModernBiomeResolver.TerrainRole.COAST) {
            return Family.COAST;
        }
        if (role == FFDModernBiomeResolver.TerrainRole.SWAMP) {
            return Family.SWAMP;
        }
        if (biome instanceof BiomeMesa || BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.MESA)) {
            return Family.BADLANDS;
        }
        if (biome instanceof BiomeHills && biome.getRegistryName() != null && "minecraft".equals(biome.getRegistryName().func_110624_b())) {
            return Family.HILLS;
        }
        if (biome instanceof BiomeJungle || BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.JUNGLE)) {
            return Family.JUNGLE;
        }
        if (biome instanceof BiomeSavanna || BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.SAVANNA)) {
            return Family.SAVANNA;
        }
        if (biome instanceof BiomeTaiga || BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.CONIFEROUS)) {
            return Family.TAIGA;
        }
        if (BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.FOREST)) {
            return Family.FOREST;
        }
        if (biome instanceof BiomeDesert || BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.SANDY)) {
            return Family.DESERT;
        }
        if (biome instanceof BiomeSnow || BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.PLAINS)) {
            return Family.PLAINS;
        }
        if (BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.MOUNTAIN)) {
            return Family.MOUNTAIN;
        }
        if (BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.HILLS)) {
            return Family.HILLS;
        }
        if (biome.field_76752_A.func_177230_c() == Blocks.field_150349_c || biome.field_76752_A.func_177230_c() == Blocks.field_150346_d) {
            return Family.PLAINS;
        }
        return Family.GENERIC;
    }

    private static int humidityBand(Biome biome) {
        if (BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.WET) || BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.LUSH)) {
            return 4;
        }
        if (BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.DRY)) {
            return 0;
        }
        float rainfall = biome.func_76727_i();
        if (rainfall < 0.2f) {
            return 0;
        }
        if (rainfall < 0.4f) {
            return 1;
        }
        if (rainfall < 0.65f) {
            return 2;
        }
        if (rainfall < 0.85f) {
            return 3;
        }
        return 4;
    }

    private static double familyPenalty(Family candidate, Family target) {
        if (candidate == target) {
            return 0.0;
        }
        if (candidate == Family.GENERIC || target == Family.GENERIC) {
            return 0.3;
        }
        if (candidate.isWooded() && target.isWooded()) {
            return 0.18;
        }
        if (candidate.isDry() && target.isDry()) {
            return 0.22;
        }
        if (candidate.isRelief() && target.isRelief()) {
            return 0.15;
        }
        if (candidate == Family.PLAINS && target == Family.FOREST || candidate == Family.FOREST && target == Family.PLAINS) {
            return 0.35;
        }
        return 0.9;
    }

    private static double rangeDistance(double value, double minimum, double maximum) {
        if (value < minimum) {
            return minimum - value;
        }
        return value > maximum ? value - maximum : 0.0;
    }

    private static int climateBand(double value, double[] maximums) {
        for (int index = 0; index < maximums.length; ++index) {
            if (!(value < maximums[index])) continue;
            return index;
        }
        return maximums.length - 1;
    }

    private static double fade(double value) {
        return value * value * value * (value * (value * 6.0 - 15.0) + 10.0);
    }

    private static double lerp(double first, double second, double progress) {
        return first + (second - first) * progress;
    }

    private static double unitSigned(long value) {
        return (double)(value >>> 11) * (double)1.110223E-16f - 0.5;
    }

    private static double unit01(long value) {
        return (double)(value >>> 11) * (double)1.110223E-16f;
    }

    private static long mix(long seed, int x, int z) {
        long value = seed ^ (long)x * 341873128712L ^ (long)z * 132897987541L;
        value ^= value >>> 33;
        value *= -49064778989728563L;
        value ^= value >>> 33;
        return (value *= -4265267296055464877L) ^ value >>> 33;
    }

    private static long stableSalt(ResourceLocation name) {
        long value = -3750763034362895579L;
        String text = name.toString();
        for (int i = 0; i < text.length(); ++i) {
            value ^= (long)text.charAt(i);
            value *= 1099511628211L;
        }
        return value;
    }

    private static long cellKey(int x, int z) {
        return HashCommon.mix((long)((long)x & 0xFFFFFFFFL | (long)z << 32));
    }

    private static final class CandidateScratch {
        private final Entry[] entries = new Entry[12];
        private final double[] scores = new double[12];

        private CandidateScratch() {
        }
    }

    private static final class Entry {
        private final Biome biome;
        private final int weight;
        private final double weightInfluence;
        private final Profile profile;
        private final long salt;

        private Entry(Biome biome, int weight) {
            this.biome = biome;
            this.weight = weight;
            this.weightInfluence = Math.log1p(weight) * 0.045;
            this.profile = new Profile(biome);
            this.salt = FFDBiomeCandidateSelector.stableSalt(biome.getRegistryName());
        }

        private String registryName() {
            return this.biome.getRegistryName().toString();
        }
    }

    private static final class Profile {
        private final Family family;
        private final double temperatureMin;
        private final double temperatureMax;
        private final double humidityMin;
        private final double humidityMax;
        private final double erosionMin;
        private final double erosionMax;
        private final double weirdnessMin;
        private final double weirdnessMax;

        private Profile(Biome biome) {
            this.family = FFDBiomeCandidateSelector.familyOf(biome);
            int temperature = FFDModernBiomeResolver.candidateTemperatureBand(biome);
            int humidity = FFDBiomeCandidateSelector.humidityBand(biome);
            this.temperatureMin = TEMPERATURE_MIN[temperature];
            this.temperatureMax = TEMPERATURE_MAX[temperature];
            this.humidityMin = HUMIDITY_MIN[humidity];
            this.humidityMax = HUMIDITY_MAX[humidity];
            Family relief = BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.MOUNTAIN) ? Family.MOUNTAIN : (BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.HILLS) ? Family.HILLS : this.family);
            switch (relief) {
                case MOUNTAIN: {
                    this.erosionMin = -1.0;
                    this.erosionMax = -0.2225;
                    this.weirdnessMin = 0.4;
                    this.weirdnessMax = 0.93333334;
                    break;
                }
                case HILLS: {
                    this.erosionMin = -0.78;
                    this.erosionMax = 0.05;
                    this.weirdnessMin = 0.26666668;
                    this.weirdnessMax = 0.93333334;
                    break;
                }
                case PLAINS: {
                    this.erosionMin = 0.05;
                    this.erosionMax = 1.0;
                    this.weirdnessMin = 0.0;
                    this.weirdnessMax = 0.56666666;
                    break;
                }
                case SWAMP: {
                    this.erosionMin = 0.45;
                    this.erosionMax = 1.0;
                    this.weirdnessMin = 0.0;
                    this.weirdnessMax = 0.26666668;
                    break;
                }
                case BADLANDS: {
                    this.erosionMin = -0.375;
                    this.erosionMax = 0.55;
                    this.weirdnessMin = 0.05;
                    this.weirdnessMax = 1.0;
                    break;
                }
                default: {
                    this.erosionMin = -1.0;
                    this.erosionMax = 1.0;
                    this.weirdnessMin = 0.0;
                    this.weirdnessMax = 1.0;
                }
            }
        }

        private double fitness(FFDModernBiomeResolver.Sample sample, Family targetFamily) {
            double temperature = FFDBiomeCandidateSelector.rangeDistance(sample.temperature, this.temperatureMin, this.temperatureMax);
            double humidity = FFDBiomeCandidateSelector.rangeDistance(sample.humidity, this.humidityMin, this.humidityMax);
            double erosion = FFDBiomeCandidateSelector.rangeDistance(sample.erosion, this.erosionMin, this.erosionMax);
            double weirdness = FFDBiomeCandidateSelector.rangeDistance(Math.abs(sample.weirdness), this.weirdnessMin, this.weirdnessMax);
            return temperature * temperature * 4.0 + humidity * humidity * 1.75 + erosion * erosion * 1.25 + weirdness * weirdness * 0.75 + FFDBiomeCandidateSelector.familyPenalty(this.family, targetFamily);
        }
    }

    private static enum Family {
        MUSHROOM,
        OCEAN,
        RIVER,
        COAST,
        SWAMP,
        PLAINS,
        FOREST,
        TAIGA,
        JUNGLE,
        SAVANNA,
        DESERT,
        BADLANDS,
        HILLS,
        MOUNTAIN,
        GENERIC;


        boolean isWooded() {
            return this == FOREST || this == TAIGA || this == JUNGLE;
        }

        boolean isDry() {
            return this == SAVANNA || this == DESERT || this == BADLANDS;
        }

        boolean isRelief() {
            return this == HILLS || this == MOUNTAIN;
        }
    }
}

