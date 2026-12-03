package com.canoestudio.retrofuturecore.common.world.modern;

import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import com.canoestudio.retrofuturecore.common.RFCConfig;
import com.canoestudio.retrofuturecore.common.world.noise.RFCXoroshiroRandom;
import com.canoestudio.retrofuturecore.common.world.terrain.RFCDensityFunction;
import com.canoestudio.retrofuturecore.common.world.terrain.RFCModernWorldgenData;
import com.canoestudio.retrofuturecore.common.worldgen.RFCModernStoneProvider;
import com.canoestudio.retrofuturecore.common.worldgen.WorldGenModernOreVeins;

public final class ModernNoiseContext {
    final RFCModernWorldgenData data;
    final WorldGenModernOreVeins veins;
    private final long seed;
    final boolean deepCaves;
    private final RFCModernStoneProvider stones;
    final ModernGenerationCache cache;
    private ModernTerrainPipeline pipeline;
    private final RFCDensityFunction[] fields;
    private final RFCXoroshiroRandom.PositionalFactory deepslateRandom;
    private final IBlockState deepslate;
    private final int transitionMinimum;
    private final int transitionMaximum;
    private final RFCXoroshiroRandom.PositionalFactory bedrockRandom;
    private final Long2ObjectLinkedOpenHashMap<double[]> nodes = new Long2ObjectLinkedOpenHashMap<>(32768);

    public ModernNoiseContext(long seed, RFCModernStoneProvider stones) {
        this(seed, stones, new ModernGenerationCache(), false);
    }

    ModernNoiseContext(long seed, RFCModernStoneProvider stones,
                       ModernGenerationCache cache, boolean deepCaves) {
        this.seed = seed;
        this.stones = stones;
        this.cache = cache;
        this.deepCaves = deepCaves;
        data = new RFCModernWorldgenData(seed, 32768);
        veins = new WorldGenModernOreVeins(data, stones);
        RFCModernWorldgenData.FinalDensityComponents components = data.finalDensityComponents();
        fields = new RFCDensityFunction[] {components.main(), components.noodleToggle(),
                components.noodleThickness(), components.noodleRidgeA(), components.noodleRidgeB()};
        deepslateRandom = data.positionalFactory("minecraft:deepslate");
        bedrockRandom = deepCaves
                ? data.positionalFactory("minecraft:bedrock_floor") : null;
        deepslate = stones.deepslate();
        transitionMinimum = RFCConfig.deepslateTransitionMinY;
        transitionMaximum = RFCConfig.deepslateTransitionMaxY;
    }

    double[] node(int blockX, int blockY, int blockZ) {
        long gridX = Math.floorDiv(blockX, RFCModernWorldgenData.CELL_WIDTH) & 0x1FFFFFFL;
        long gridZ = Math.floorDiv(blockZ, RFCModernWorldgenData.CELL_WIDTH) & 0x1FFFFFFL;
        long gridY = Math.floorDiv(blockY - RFCModernWorldgenData.MIN_Y, RFCModernWorldgenData.CELL_HEIGHT) & 0x3FL;
        long key = gridX << 31 | gridZ << 6 | gridY;
        double[] result = nodes.get(key);
        if (result != null) return result;
        result = cache.node(key);
        if (result == null) {
            result = new double[fields.length];
            for (int field = 0; field < fields.length; field++) {
                result[field] = fields[field].sample(blockX, blockY, blockZ);
            }
            cache.rememberNode(key, result);
        }
        nodes.put(key, result);
        if (nodes.size() > 32768) nodes.removeFirst();
        return result;
    }

    public ModernNoiseChunk sample(int chunkX, int chunkZ) {
        return cache.noise(this, chunkX, chunkZ);
    }

    void finish(ModernProtoChunk prepared, ModernGenerationInput input, boolean skylight,
                RFCChunkLoadProgress progress, int progressIndex) {
        if (pipeline == null) pipeline = new ModernTerrainPipeline(seed, this, stones);
        pipeline.finish(prepared, input, skylight, progress, progressIndex);
    }

    IBlockState deepCavesBoundary(int blockX, int blockY, int blockZ) {
        if (blockY >= ModernProtoChunk.DEEP_CAVES_ROOF) {
            return blockY <= ModernProtoChunk.DEEP_CAVES_TOP
                    ? Blocks.BEDROCK.getDefaultState() : Blocks.AIR.getDefaultState();
        }
        int floorDepth = blockY - RFCModernWorldgenData.MIN_Y;
        return floorDepth == 0 || floorDepth > 0 && floorDepth < 5
                && bedrockRandom.at(blockX, blockY, blockZ).nextFloat()
                        < (5 - floorDepth) / 5.0D
                ? Blocks.BEDROCK.getDefaultState() : null;
    }

    int preliminaryHeight(int blockX, int blockZ) {
        return cache.preliminaryHeight(this, blockX, blockZ);
    }

    com.canoestudio.retrofuturecore.common.world.terrain.RFCModernAquifer aquifer(int chunkX, int chunkZ) {
        return new com.canoestudio.retrofuturecore.common.world.terrain.RFCModernAquifer(
                data, chunkX, chunkZ, this::preliminaryHeight);
    }

    IBlockState stoneAt(int blockX, int blockY, int blockZ) {
        if (deepslate == null) return Blocks.STONE.getDefaultState();
        if (blockY <= transitionMinimum) return deepslate;
        if (blockY >= transitionMaximum || transitionMaximum <= transitionMinimum) return Blocks.STONE.getDefaultState();
        double probability = (transitionMaximum - blockY) / (double) (transitionMaximum - transitionMinimum);
        return deepslateRandom.at(blockX, blockY, blockZ).nextFloat() < probability
                ? deepslate : Blocks.STONE.getDefaultState();
    }
}
