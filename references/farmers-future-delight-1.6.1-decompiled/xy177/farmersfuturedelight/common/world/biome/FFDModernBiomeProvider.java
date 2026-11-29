/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.HashCommon
 *  javax.annotation.Nullable
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.biome.BiomeProvider
 *  net.minecraft.world.gen.layer.IntCache
 *  net.minecraft.world.storage.WorldInfo
 */
package xy177.farmersfuturedelight.common.world.biome;

import it.unimi.dsi.fastutil.HashCommon;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeProvider;
import net.minecraft.world.gen.layer.IntCache;
import net.minecraft.world.storage.WorldInfo;
import xy177.farmersfuturedelight.common.world.biome.FFDBiomeCandidateSelector;
import xy177.farmersfuturedelight.common.world.biome.FFDModernBiomeResolver;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeZoomer;
import xy177.farmersfuturedelight.common.world.modern.ModernGenerationSettings;
import xy177.farmersfuturedelight.common.world.terrain.FFDModernWorldgenData;

public final class FFDModernBiomeProvider
extends BiomeProvider {
    private static final int MAX_CHUNK_CACHE = 1024;
    private final BiomeProvider legacyProvider;
    private final FFDBiomeCandidateSelector candidateSelector;
    private final FFDModernWorldgenData worldgenData;
    private final FFDModernBiomeResolver resolver;
    private final long zoomSeed;
    private final Map<Long, Biome[]> chunkCache = new LinkedHashMap<Long, Biome[]>(1024, 0.75f, true){

        @Override
        protected boolean removeEldestEntry(Map.Entry<Long, Biome[]> eldest) {
            return this.size() > 1024;
        }
    };

    public FFDModernBiomeProvider(World world) {
        this(new WorldInfo(world.func_72912_H()), world.func_72905_C());
    }

    private FFDModernBiomeProvider(WorldInfo info, long seed) {
        this.legacyProvider = new BiomeProvider(info);
        this.worldgenData = new FFDModernWorldgenData(seed);
        this.resolver = new FFDModernBiomeResolver(this.worldgenData, seed, ModernGenerationSettings.read(info.func_82571_y()) != null);
        this.candidateSelector = new FFDBiomeCandidateSelector(seed);
        this.zoomSeed = FFDVerticalBiomeZoomer.obfuscateSeed(seed);
    }

    public static FFDModernBiomeProvider snapshot(World world) {
        return new FFDModernBiomeProvider(new WorldInfo(world.func_72912_H()), world.func_72905_C());
    }

    public FFDModernWorldgenData worldgenData() {
        return this.worldgenData;
    }

    public FFDModernBiomeResolver resolver() {
        return this.resolver;
    }

    public BiomeProvider legacyProvider() {
        return this.legacyProvider;
    }

    public List<Biome> func_76932_a() {
        return this.candidateSelector.spawnBiomes();
    }

    public Biome func_180631_a(BlockPos pos) {
        return this.resolve(pos.func_177958_n(), pos.func_177952_p());
    }

    public Biome func_180300_a(BlockPos pos, Biome defaultBiome) {
        Biome biome = this.resolve(pos.func_177958_n(), pos.func_177952_p());
        return biome == null ? defaultBiome : biome;
    }

    public float func_76939_a(float temperature, int height) {
        return temperature;
    }

    public Biome[] func_76937_a(@Nullable Biome[] oldBiomeList, int x, int z, int width, int height) {
        IntCache.func_76446_a();
        Biome[] result = oldBiomeList == null || oldBiomeList.length < width * height ? new Biome[width * height] : oldBiomeList;
        for (int index = 0; index < width * height; ++index) {
            int localX = index % width;
            int localZ = index / width;
            int blockX = x + localX << 2;
            int blockZ = z + localZ << 2;
            FFDModernBiomeResolver.Sample sample = this.resolver.sample(blockX, blockZ);
            Biome candidate = this.fixedCandidate(sample, blockX, blockZ);
            result[index] = this.resolver.resolveLegacy(sample, candidate);
        }
        return result;
    }

    public Biome[] func_76933_b(@Nullable Biome[] oldBiomeList, int x, int z, int width, int length) {
        return this.func_76931_a(oldBiomeList, x, z, width, length, true);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public Biome[] func_76931_a(@Nullable Biome[] oldBiomeList, int x, int z, int width, int length, boolean cacheFlag) {
        Biome[] result;
        IntCache.func_76446_a();
        Biome[] biomeArray = result = oldBiomeList == null || oldBiomeList.length < width * length ? new Biome[width * length] : oldBiomeList;
        if (cacheFlag && width == 16 && length == 16 && (x & 0xF) == 0 && (z & 0xF) == 0) {
            long key = FFDModernBiomeProvider.chunkKey(x >> 4, z >> 4);
            Map<Long, Biome[]> map = this.chunkCache;
            synchronized (map) {
                Biome[] cached = this.chunkCache.get(key);
                if (cached != null) {
                    System.arraycopy(cached, 0, result, 0, cached.length);
                    return result;
                }
            }
        }
        for (int index = 0; index < width * length; ++index) {
            int localX = index % width;
            int localZ = index / width;
            int blockX = x + localX;
            int blockZ = z + localZ;
            FFDModernBiomeResolver.Sample sample = this.resolver.sampleFuzzy(blockX, blockZ);
            Biome candidate = this.fixedCandidate(sample, blockX, blockZ);
            result[index] = this.resolver.resolveLegacy(sample, candidate);
        }
        if (cacheFlag && width == 16 && length == 16 && (x & 0xF) == 0 && (z & 0xF) == 0) {
            Biome[] copy = new Biome[result.length];
            System.arraycopy(result, 0, copy, 0, result.length);
            Map<Long, Biome[]> map = this.chunkCache;
            synchronized (map) {
                this.chunkCache.put(FFDModernBiomeProvider.chunkKey(x >> 4, z >> 4), copy);
            }
        }
        return result;
    }

    public boolean func_76940_a(int x, int z, int radius, List<Biome> allowed) {
        int minX = x - radius >> 2;
        int minZ = z - radius >> 2;
        int maxX = x + radius >> 2;
        int maxZ = z + radius >> 2;
        for (int sampleZ = minZ; sampleZ <= maxZ; ++sampleZ) {
            for (int sampleX = minX; sampleX <= maxX; ++sampleX) {
                Biome biome = this.resolve(sampleX << 2, sampleZ << 2);
                if (allowed.contains(biome)) continue;
                return false;
            }
        }
        return true;
    }

    @Nullable
    public BlockPos func_180630_a(int x, int z, int range, List<Biome> allowed, Random random) {
        if (allowed == this.candidateSelector.spawnBiomes()) {
            return this.findSpawnBiomePosition(x, z, range);
        }
        int minX = x - range >> 2;
        int minZ = z - range >> 2;
        int maxX = x + range >> 2;
        int maxZ = z + range >> 2;
        BlockPos found = null;
        int count = 0;
        for (int sampleZ = minZ; sampleZ <= maxZ; ++sampleZ) {
            for (int sampleX = minX; sampleX <= maxX; ++sampleX) {
                int blockX = sampleX << 2;
                int blockZ = sampleZ << 2;
                if (!allowed.contains(this.resolve(blockX, blockZ)) || found != null && random.nextInt(count + 1) != 0) continue;
                found = new BlockPos(blockX, 0, blockZ);
                ++count;
            }
        }
        return found;
    }

    @Nullable
    private BlockPos findSpawnBiomePosition(int centerX, int centerZ, int range) {
        int step = 16;
        for (int radius = 0; radius <= range; radius += 16) {
            int offset;
            if (radius == 0) {
                BlockPos center = this.spawnPosition(centerX, centerZ);
                if (center == null) continue;
                return center;
            }
            for (offset = -radius; offset <= radius; offset += 16) {
                BlockPos north = this.spawnPosition(centerX + offset, centerZ - radius);
                if (north != null) {
                    return north;
                }
                BlockPos south = this.spawnPosition(centerX + offset, centerZ + radius);
                if (south == null) continue;
                return south;
            }
            for (offset = -radius + 16; offset < radius; offset += 16) {
                BlockPos west = this.spawnPosition(centerX - radius, centerZ + offset);
                if (west != null) {
                    return west;
                }
                BlockPos east = this.spawnPosition(centerX + radius, centerZ + offset);
                if (east == null) continue;
                return east;
            }
        }
        return null;
    }

    @Nullable
    private BlockPos spawnPosition(int blockX, int blockZ) {
        FFDModernBiomeResolver.Sample sample = this.resolver.sampleFuzzy(blockX, blockZ);
        FFDModernBiomeResolver.TerrainRole role = sample.role;
        if (role == FFDModernBiomeResolver.TerrainRole.DEEP_OCEAN || role == FFDModernBiomeResolver.TerrainRole.OCEAN || role == FFDModernBiomeResolver.TerrainRole.RIVER) {
            return null;
        }
        Biome biome = this.resolver.resolveLegacy(sample, this.fixedCandidate(sample, blockX, blockZ));
        return this.candidateSelector.spawnBiomes().contains(biome) ? new BlockPos(blockX, 0, blockZ) : null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void func_76938_b() {
        this.legacyProvider.func_76938_b();
        this.candidateSelector.clearCache();
        Map<Long, Biome[]> map = this.chunkCache;
        synchronized (map) {
            this.chunkCache.clear();
        }
    }

    public boolean func_190944_c() {
        return this.legacyProvider.func_190944_c();
    }

    public Biome func_190943_d() {
        return this.legacyProvider.func_190943_d();
    }

    private Biome resolve(int x, int z) {
        FFDModernBiomeResolver.Sample sample = this.resolver.sampleFuzzy(x, z);
        return this.resolver.resolveLegacy(sample, this.fixedCandidate(sample, x, z));
    }

    private Biome fixedCandidate(FFDModernBiomeResolver.Sample sample, int x, int z) {
        Biome fixed;
        if (this.legacyProvider.func_190944_c() && (fixed = this.legacyProvider.func_190943_d()) != null && FFDModernBiomeResolver.isCompatible(sample, fixed)) {
            return fixed;
        }
        return this.candidateSelector.select(sample, sample.sampleX, sample.sampleZ);
    }

    private static long chunkKey(int chunkX, int chunkZ) {
        return HashCommon.mix((long)((long)chunkX & 0xFFFFFFFFL | (long)chunkZ << 32));
    }
}

