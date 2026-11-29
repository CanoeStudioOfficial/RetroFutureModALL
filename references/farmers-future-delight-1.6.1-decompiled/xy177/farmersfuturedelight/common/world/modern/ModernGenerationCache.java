/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.cache.Cache
 *  com.google.common.cache.CacheBuilder
 *  it.unimi.dsi.fastutil.HashCommon
 */
package xy177.farmersfuturedelight.common.world.modern;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import it.unimi.dsi.fastutil.HashCommon;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import xy177.farmersfuturedelight.common.world.modern.ModernNeighborStates;
import xy177.farmersfuturedelight.common.world.modern.ModernNodeCache;
import xy177.farmersfuturedelight.common.world.modern.ModernNoiseChunk;
import xy177.farmersfuturedelight.common.world.modern.ModernNoiseContext;

final class ModernGenerationCache {
    private final Cache<Long, ModernNoiseChunk> noise = CacheBuilder.newBuilder().maximumSize(256L).build();
    private final ModernNodeCache nodes = new ModernNodeCache();
    private final Cache<Long, Integer> heights = CacheBuilder.newBuilder().maximumSize(65536L).build();
    private final Cache<Long, ModernNeighborStates> states = CacheBuilder.newBuilder().maximumSize(256L).build();

    ModernGenerationCache() {
    }

    ModernNoiseChunk noise(ModernNoiseContext context, int chunkX, int chunkZ) {
        long key = HashCommon.mix((long)((long)chunkX & 0xFFFFFFFFL | (long)chunkZ << 32));
        try {
            return (ModernNoiseChunk)this.noise.get((Object)key, () -> new ModernNoiseChunk(context, chunkX, chunkZ));
        }
        catch (ExecutionException exception) {
            throw new IllegalStateException("Cannot sample modern noise at " + chunkX + "," + chunkZ, exception.getCause());
        }
    }

    double[] node(long key) {
        return this.nodes.get(key);
    }

    void rememberNode(long key, double[] values) {
        this.nodes.put(key, values);
    }

    int preliminaryHeight(ModernNoiseContext context, int blockX, int blockZ) {
        long key = HashCommon.mix((long)((long)blockX & 0xFFFFFFFFL | (long)blockZ << 32));
        Integer height = (Integer)this.heights.getIfPresent((Object)key);
        if (height == null) {
            height = context.data.preliminarySurfaceLevel(blockX, blockZ);
            this.heights.asMap().putIfAbsent(key, height);
        }
        return height;
    }

    ModernNeighborStates states(int chunkX, int chunkZ) {
        long key = HashCommon.mix((long)((long)chunkX & 0xFFFFFFFFL | (long)chunkZ << 32));
        try {
            return (ModernNeighborStates)this.states.get((Object)key, ModernNeighborStates::new);
        }
        catch (ExecutionException exception) {
            throw new IllegalStateException("Cannot cache modern neighbor terrain at " + chunkX + "," + chunkZ, exception.getCause());
        }
    }

    void clear() {
        this.noise.invalidateAll();
        this.nodes.clear();
        this.heights.invalidateAll();
        this.states.invalidateAll();
    }

    void statistics(Map<String, Long> result) {
        result.put("cachedNoise", this.noise.size());
        result.put("cachedNodes", Long.valueOf(this.nodes.size()));
        result.put("cachedHeights", this.heights.size());
        long stateCount = 0L;
        long sectionCount = 0L;
        for (ModernNeighborStates cached : this.states.asMap().values()) {
            stateCount += (long)cached.populatedStates();
            sectionCount += (long)cached.allocatedSections();
        }
        result.put("cachedStates", stateCount);
        result.put("cachedStateChunks", this.states.size());
        result.put("cachedStateSections", sectionCount);
    }
}

