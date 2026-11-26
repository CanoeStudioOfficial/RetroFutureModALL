package com.canoestudio.retrofuturecore.common.world.terrain;

import com.canoestudio.retrofuturecore.common.world.biome.RFCModernBiomeResolver;

public final class RFCBiomeTerrainBridge {
    private final RFCModernBiomeResolver resolver;

    public RFCBiomeTerrainBridge(RFCModernBiomeResolver resolver) {
        this.resolver = resolver;
    }

    public boolean matchesModernBiome(int blockX, int blockZ, String target) {
        return resolver.matches(resolver.sampleFuzzy(blockX, blockZ), target);
    }
}
