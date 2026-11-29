/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 */
package xy177.farmersfuturedelight.common.world.modern;

import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.world.modern.ModernGenerationCache;
import xy177.farmersfuturedelight.common.world.modern.ModernGenerationInput;
import xy177.farmersfuturedelight.common.world.modern.ModernNoiseChunk;
import xy177.farmersfuturedelight.common.world.modern.ModernProtoChunk;
import xy177.farmersfuturedelight.common.world.modern.ModernTerrainPipeline;
import xy177.farmersfuturedelight.common.world.noise.FFDXoroshiroRandom;
import xy177.farmersfuturedelight.common.world.terrain.FFDDensityFunction;
import xy177.farmersfuturedelight.common.world.terrain.FFDModernAquifer;
import xy177.farmersfuturedelight.common.world.terrain.FFDModernWorldgenData;
import xy177.farmersfuturedelight.common.worldgen.FFDModernStoneProvider;
import xy177.farmersfuturedelight.common.worldgen.WorldGenModernOreVeins;

public final class ModernNoiseContext {
    final FFDModernWorldgenData data;
    final WorldGenModernOreVeins veins;
    private final long seed;
    final boolean deepCaves;
    private final FFDModernStoneProvider stones;
    final ModernGenerationCache cache;
    private ModernTerrainPipeline pipeline;
    private final FFDDensityFunction[] fields;
    private final FFDXoroshiroRandom.PositionalFactory deepslateRandom;
    private final IBlockState deepslate;
    private final int transitionMinimum;
    private final int transitionMaximum;
    private final FFDXoroshiroRandom.PositionalFactory bedrockRandom;
    private final Long2ObjectLinkedOpenHashMap<double[]> nodes = new Long2ObjectLinkedOpenHashMap(32768);

    public ModernNoiseContext(long seed, FFDModernStoneProvider stones) {
        this(seed, stones, new ModernGenerationCache(), false);
    }

    ModernNoiseContext(long seed, FFDModernStoneProvider stones, ModernGenerationCache cache, boolean deepCaves) {
        this.seed = seed;
        this.stones = stones;
        this.cache = cache;
        this.deepCaves = deepCaves;
        this.data = new FFDModernWorldgenData(seed, 32768);
        this.veins = new WorldGenModernOreVeins(this.data, stones);
        FFDModernWorldgenData.FinalDensityComponents components = this.data.finalDensityComponents();
        this.fields = new FFDDensityFunction[]{components.main(), components.noodleToggle(), components.noodleThickness(), components.noodleRidgeA(), components.noodleRidgeB()};
        this.deepslateRandom = this.data.positionalFactory("minecraft:deepslate");
        this.bedrockRandom = deepCaves ? this.data.positionalFactory("minecraft:bedrock_floor") : null;
        this.deepslate = stones.deepslate();
        this.transitionMinimum = FFDConfig.deepslateTransitionMinY;
        this.transitionMaximum = FFDConfig.deepslateTransitionMaxY;
    }

    double[] node(int blockX, int blockY, int blockZ) {
        long gridY;
        long gridZ;
        long gridX = (long)Math.floorDiv(blockX, 4) & 0x1FFFFFFL;
        long key = gridX << 31 | (gridZ = (long)Math.floorDiv(blockZ, 4) & 0x1FFFFFFL) << 6 | (gridY = (long)Math.floorDiv(blockY - -64, 8) & 0x3FL);
        double[] result = (double[])this.nodes.get(key);
        if (result != null) {
            return result;
        }
        result = this.cache.node(key);
        if (result == null) {
            result = new double[this.fields.length];
            for (int field = 0; field < this.fields.length; ++field) {
                result[field] = this.fields[field].sample(blockX, blockY, blockZ);
            }
            this.cache.rememberNode(key, result);
        }
        this.nodes.put(key, (Object)result);
        if (this.nodes.size() > 32768) {
            this.nodes.removeFirst();
        }
        return result;
    }

    public ModernNoiseChunk sample(int chunkX, int chunkZ) {
        return this.cache.noise(this, chunkX, chunkZ);
    }

    void finish(ModernProtoChunk prepared, ModernGenerationInput input, boolean skylight) {
        if (this.pipeline == null) {
            this.pipeline = new ModernTerrainPipeline(this.seed, this, this.stones);
        }
        this.pipeline.finish(prepared, input, skylight);
    }

    IBlockState deepCavesBoundary(int blockX, int blockY, int blockZ) {
        if (blockY >= 62) {
            return blockY <= 64 ? Blocks.field_150357_h.func_176223_P() : Blocks.field_150350_a.func_176223_P();
        }
        int floorDepth = blockY - -64;
        return floorDepth == 0 || floorDepth > 0 && floorDepth < 5 && (double)this.bedrockRandom.at(blockX, blockY, blockZ).nextFloat() < (double)(5 - floorDepth) / 5.0 ? Blocks.field_150357_h.func_176223_P() : null;
    }

    int preliminaryHeight(int blockX, int blockZ) {
        return this.cache.preliminaryHeight(this, blockX, blockZ);
    }

    FFDModernAquifer aquifer(int chunkX, int chunkZ) {
        return new FFDModernAquifer(this.data, chunkX, chunkZ, this::preliminaryHeight);
    }

    IBlockState stoneAt(int blockX, int blockY, int blockZ) {
        if (this.deepslate == null) {
            return Blocks.field_150348_b.func_176223_P();
        }
        if (blockY <= this.transitionMinimum) {
            return this.deepslate;
        }
        if (blockY >= this.transitionMaximum || this.transitionMaximum <= this.transitionMinimum) {
            return Blocks.field_150348_b.func_176223_P();
        }
        double probability = (double)(this.transitionMaximum - blockY) / (double)(this.transitionMaximum - this.transitionMinimum);
        return (double)this.deepslateRandom.at(blockX, blockY, blockZ).nextFloat() < probability ? this.deepslate : Blocks.field_150348_b.func_176223_P();
    }
}

