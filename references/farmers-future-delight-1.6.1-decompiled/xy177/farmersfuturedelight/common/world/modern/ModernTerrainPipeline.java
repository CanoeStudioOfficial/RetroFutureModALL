/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.biome.Biome
 */
package xy177.farmersfuturedelight.common.world.modern;

import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.function.LongFunction;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.biome.Biome;
import xy177.farmersfuturedelight.common.block.BlockGlowLichen;
import xy177.farmersfuturedelight.common.world.biome.FFDModernBiomeResolver;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeData;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeSampler;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeZoomer;
import xy177.farmersfuturedelight.common.world.modern.ModernGenerationInput;
import xy177.farmersfuturedelight.common.world.modern.ModernNeighborStates;
import xy177.farmersfuturedelight.common.world.modern.ModernNoiseChunk;
import xy177.farmersfuturedelight.common.world.modern.ModernNoiseContext;
import xy177.farmersfuturedelight.common.world.modern.ModernProtoChunk;
import xy177.farmersfuturedelight.common.world.modern.ModernSurfaceStage;
import xy177.farmersfuturedelight.common.world.modern.ModernTerrainBuffer;
import xy177.farmersfuturedelight.common.world.modern.ModernTerrainProfiler;
import xy177.farmersfuturedelight.common.world.terrain.FFDBiomeTerrainBridge;
import xy177.farmersfuturedelight.common.world.terrain.FFDModernAquifer;
import xy177.farmersfuturedelight.common.world.terrain.FFDModernWorldgenData;
import xy177.farmersfuturedelight.common.worldgen.FFDLushCaveBlockProvider;
import xy177.farmersfuturedelight.common.worldgen.FFDModernStoneProvider;
import xy177.farmersfuturedelight.common.worldgen.WorldGenAmethystGeodes;
import xy177.farmersfuturedelight.common.worldgen.WorldGenModernCarvers;
import xy177.farmersfuturedelight.common.worldgen.WorldGenModernOres;
import xy177.farmersfuturedelight.common.worldgen.WorldGenUnderwaterMagma;
import xy177.farmersfuturedelight.common.worldgen.WorldGenVerticalCaveBiomes;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class ModernTerrainPipeline {
    private static final IBlockState STONE = Blocks.field_150348_b.func_176223_P();
    private static final IBlockState WATER = Blocks.field_150355_j.func_176223_P();
    private static final EnumFacing[] DIRECTIONS = EnumFacing.values();
    private static final int PRELIMINARY_HEIGHT_CHUNKS = 128;
    private final WorldGenAmethystGeodes amethystGeodes;
    private final WorldGenModernOres modernOres;
    private final WorldGenUnderwaterMagma underwaterMagma;
    private final WorldGenVerticalCaveBiomes caveBiomes;
    private final WorldGenModernCarvers modernCarvers;
    private final FFDModernStoneProvider modernStones;
    private final FFDLushCaveBlockProvider lushBlocks;
    private final FFDModernWorldgenData worldgenData;
    private final FFDBiomeTerrainBridge terrainBridge;
    private final ModernSurfaceStage surfaceRules;
    private final FFDVerticalBiomeSampler verticalBiomeSampler;
    private final long biomeZoomSeed;
    private final ModernNoiseContext noiseContext;
    private Biome[] biomes;
    private final Long2ObjectLinkedOpenHashMap<TerrainSample> terrainSamples = new Long2ObjectLinkedOpenHashMap(128);
    private final Long2ObjectLinkedOpenHashMap<int[]> preliminaryHeights = new Long2ObjectLinkedOpenHashMap(128);

    ModernTerrainPipeline(long seed, ModernNoiseContext context, FFDModernStoneProvider stones) {
        this.noiseContext = context;
        this.worldgenData = context.data;
        this.modernStones = stones;
        this.lushBlocks = FFDLushCaveBlockProvider.get();
        this.amethystGeodes = new WorldGenAmethystGeodes(seed);
        this.modernOres = new WorldGenModernOres(seed, stones);
        this.underwaterMagma = new WorldGenUnderwaterMagma(seed);
        this.caveBiomes = new WorldGenVerticalCaveBiomes(seed, stones);
        this.modernCarvers = new WorldGenModernCarvers(seed);
        this.verticalBiomeSampler = new FFDVerticalBiomeSampler(this.worldgenData);
        this.terrainBridge = new FFDBiomeTerrainBridge(new FFDModernBiomeResolver(this.worldgenData, seed, true));
        this.surfaceRules = new ModernSurfaceStage(seed, this.worldgenData, this.verticalBiomeSampler, stones, this.noiseContext::preliminaryHeight);
        this.biomeZoomSeed = FFDVerticalBiomeZoomer.obfuscateSeed(seed);
    }

    void finish(ModernProtoChunk prepared, ModernGenerationInput input, boolean skylight) {
        long stageStart = ModernTerrainPipeline.beginStage();
        int chunkX = input.chunkX;
        int chunkZ = input.chunkZ;
        final int startX = chunkX << 4;
        final int startZ = chunkZ << 4;
        final ModernTerrainBuffer chunk = new ModernTerrainBuffer(prepared.sections(), input, skylight);
        TerrainSample terrainSample = this.remember(prepared.noise);
        terrainSample.rememberSurfaceHeights(prepared.surfaceHeights());
        final FFDModernAquifer aquifer = terrainSample.aquifer();
        GenerationRegion generationRegion = new GenerationRegion();
        final int[] oceanFloorY = prepared.surfaceHeights();
        final ArrayList<Integer> fluidUpdates = new ArrayList<Integer>();
        for (int packed : prepared.fluidUpdates()) {
            fluidUpdates.add(packed);
        }
        this.biomes = input.biomes();
        FFDVerticalBiomeData verticalBiomes = this.verticalBiomeSampler.sampleChunk(chunkX, chunkZ);
        if (!this.noiseContext.deepCaves) {
            this.surfaceRules.apply(chunk, this.biomes, verticalBiomes, this.terrainBridge, startX, startZ);
        }
        ModernTerrainProfiler.record(0, System.nanoTime() - stageStart);
        stageStart = ModernTerrainPipeline.beginStage();
        BitSet carvedPositions = this.modernCarvers.generate(chunkX, chunkZ, new WorldGenModernCarvers.Access(){

            @Override
            public IBlockState getState(int localX, int blockY, int localZ) {
                return chunk.stateAt(localX, blockY, localZ);
            }

            @Override
            public void setState(int localX, int blockY, int localZ, IBlockState state) {
                chunk.setState(localX, blockY, localZ, state);
            }

            @Override
            public IBlockState carveState(int localX, int blockY, int localZ) {
                if (((ModernTerrainPipeline)ModernTerrainPipeline.this).noiseContext.deepCaves && blockY >= ModernTerrainPipeline.this.noiseContext.preliminaryHeight(startX + localX, startZ + localZ)) {
                    return null;
                }
                return aquifer.computeSubstance(startX + localX, blockY, startZ + localZ, 0.0);
            }

            @Override
            public boolean shouldScheduleFluidUpdate() {
                return aquifer.shouldScheduleFluidUpdate();
            }

            @Override
            public void scheduleFluidUpdate(int localX, int blockY, int localZ) {
                fluidUpdates.add(FFDHeightHooks.packLocalBlockChange(localX, blockY, localZ));
            }

            @Override
            public int surfaceY(int localX, int localZ) {
                return oceanFloorY[localZ * 16 + localX];
            }
        });
        ModernTerrainProfiler.record(1, System.nanoTime() - stageStart);
        stageStart = ModernTerrainPipeline.beginStage();
        ModernTerrainPipeline.recomputeOceanFloor(chunk, oceanFloorY);
        if (!this.noiseContext.deepCaves) {
            this.clearLegacyBedrock(chunk, prepared.noise, aquifer, startX, startZ, fluidUpdates);
        }
        HashSet<Integer> generatedGlowLichen = new HashSet<Integer>();
        NeighborAwareCaveAccess caveAccess = this.caveBiomeAccess(chunk, chunkX, chunkZ, verticalBiomes, fluidUpdates, oceanFloorY, generationRegion, generatedGlowLichen);
        chunk.setNeighborReader(caveAccess::getState);
        this.applyPostCarverCaveSurfaces(carvedPositions, caveAccess, chunkX, chunkZ, generationRegion);
        ModernTerrainProfiler.record(2, System.nanoTime() - stageStart);
        stageStart = ModernTerrainPipeline.beginStage();
        this.generateAmethystGeodes(chunk, chunkX, chunkZ, fluidUpdates, generationRegion);
        this.caveBiomes.generateLocalModifications(chunkX, chunkZ, verticalBiomes, caveAccess);
        ModernTerrainProfiler.record(3, System.nanoTime() - stageStart);
        stageStart = ModernTerrainPipeline.beginStage();
        this.generateModernOres(chunk, chunkX, chunkZ, generationRegion);
        this.generateUnderwaterMagma(chunk, chunkX, chunkZ, generationRegion);
        ModernTerrainProfiler.record(4, System.nanoTime() - stageStart);
        stageStart = ModernTerrainPipeline.beginStage();
        this.caveBiomes.generateUndergroundDecoration(chunkX, chunkZ, verticalBiomes, caveAccess);
        ModernTerrainProfiler.record(5, System.nanoTime() - stageStart);
        stageStart = ModernTerrainPipeline.beginStage();
        caveAccess.setPostCarverNeighbors(false);
        this.caveBiomes.generateVegetation(chunkX, chunkZ, verticalBiomes, caveAccess);
        caveAccess.setPostCarverNeighbors(true);
        this.validateGeneratedGlowLichen(chunk, caveAccess, generatedGlowLichen, chunkX, chunkZ);
        ModernTerrainProfiler.record(6, System.nanoTime() - stageStart);
        prepared.completeTerrain(verticalBiomes, fluidUpdates);
    }

    private static long beginStage() {
        if (Thread.currentThread().isInterrupted()) {
            throw new CancellationException("Modern terrain generation interrupted");
        }
        return System.nanoTime();
    }

    private void generateModernOres(final ModernTerrainBuffer chunk, final int chunkX, final int chunkZ, final GenerationRegion generationRegion) {
        final int startX = chunkX << 4;
        final int startZ = chunkZ << 4;
        this.modernOres.generateChunk(chunkX, chunkZ, new WorldGenModernOres.Access(){

            @Override
            public IBlockState getState(int blockX, int blockY, int blockZ) {
                if (blockY < -64 || blockY >= 320) {
                    return Blocks.field_150350_a.func_176223_P();
                }
                if (blockX >> 4 == chunkX && blockZ >> 4 == chunkZ) {
                    return chunk.stateAt(blockX, blockY, blockZ);
                }
                int sampleChunkX = blockX >> 4;
                int sampleChunkZ = blockZ >> 4;
                TerrainSample sample = generationRegion.sample(sampleChunkX, sampleChunkZ);
                return sample.baseStateAt(blockX - (sampleChunkX << 4), blockY, blockZ - (sampleChunkZ << 4), blockX, blockZ, ModernTerrainPipeline.this.surfaceRules);
            }

            @Override
            public void setState(int blockX, int blockY, int blockZ, IBlockState state) {
                ModernTerrainPipeline.this.setDirect(chunk, blockX & 0xF, blockY, blockZ & 0xF, state);
            }

            @Override
            public Biome getBiome(int blockX, int blockZ) {
                if (blockX >= startX && blockX < startX + 16 && blockZ >= startZ && blockZ < startZ + 16) {
                    return ModernTerrainPipeline.this.biomes[(blockZ - startZ) * 16 + blockX - startX];
                }
                return chunk.func_180494_b(new BlockPos(blockX, 0, blockZ));
            }

            @Override
            public int targetMinX() {
                return startX;
            }

            @Override
            public int targetMaxX() {
                return startX + 15;
            }

            @Override
            public int targetMinZ() {
                return startZ;
            }

            @Override
            public int targetMaxZ() {
                return startZ + 15;
            }
        });
    }

    private void generateUnderwaterMagma(final ModernTerrainBuffer chunk, final int chunkX, final int chunkZ, final GenerationRegion generationRegion) {
        this.underwaterMagma.generateChunk(chunkX, chunkZ, new WorldGenUnderwaterMagma.Access(){

            @Override
            public IBlockState getState(int blockX, int blockY, int blockZ) {
                if (blockY < -64 || blockY >= 320) {
                    return Blocks.field_150350_a.func_176223_P();
                }
                if (blockX >> 4 == chunkX && blockZ >> 4 == chunkZ) {
                    return chunk.stateAt(blockX, blockY, blockZ);
                }
                int sampleChunkX = blockX >> 4;
                int sampleChunkZ = blockZ >> 4;
                TerrainSample sample = generationRegion.sample(sampleChunkX, sampleChunkZ);
                return sample.baseStateAt(blockX - (sampleChunkX << 4), blockY, blockZ - (sampleChunkZ << 4), blockX, blockZ, ModernTerrainPipeline.this.surfaceRules);
            }

            @Override
            public void setState(int blockX, int blockY, int blockZ, IBlockState state) {
                ModernTerrainPipeline.this.setDirect(chunk, blockX & 0xF, blockY, blockZ & 0xF, state);
            }

            @Override
            public int surfaceY(int blockX, int blockZ) {
                int sampleChunkX = blockX >> 4;
                int sampleChunkZ = blockZ >> 4;
                TerrainSample sample = generationRegion.sample(sampleChunkX, sampleChunkZ);
                return sample.surfaceY(blockX - (sampleChunkX << 4), blockZ - (sampleChunkZ << 4), ModernTerrainPipeline.this.surfaceRules);
            }

            @Override
            public boolean isBelowSurface(int blockX, int blockY, int blockZ) {
                int sampleChunkX = blockX >> 4;
                int sampleChunkZ = blockZ >> 4;
                TerrainSample sample = generationRegion.sample(sampleChunkX, sampleChunkZ);
                return sample.isBelowSurface(blockX & 0xF, blockY, blockZ & 0xF, ModernTerrainPipeline.this.surfaceRules);
            }

            @Override
            public BlockFaceShape getFaceShape(int blockX, int blockY, int blockZ, EnumFacing face) {
                BlockPos pos = new BlockPos(blockX, blockY, blockZ);
                return this.getState(blockX, blockY, blockZ).func_193401_d((IBlockAccess)chunk, pos, face);
            }
        });
    }

    private void generateAmethystGeodes(final ModernTerrainBuffer chunk, final int chunkX, final int chunkZ, final List<Integer> fluidUpdates, final GenerationRegion generationRegion) {
        this.amethystGeodes.generateChunk(chunkX, chunkZ, new WorldGenAmethystGeodes.Access(){

            @Override
            public IBlockState getState(BlockPos pos) {
                int blockY = pos.func_177956_o();
                if (blockY < -64 || blockY >= 320) {
                    return Blocks.field_150350_a.func_176223_P();
                }
                if (this.isTargetChunk(pos)) {
                    return chunk.func_180495_p(pos);
                }
                int sampleChunkX = pos.func_177958_n() >> 4;
                int sampleChunkZ = pos.func_177952_p() >> 4;
                TerrainSample sample = generationRegion.sample(sampleChunkX, sampleChunkZ);
                return sample.baseStateAt(pos.func_177958_n() - (sampleChunkX << 4), blockY, pos.func_177952_p() - (sampleChunkZ << 4), pos.func_177958_n(), pos.func_177952_p(), ModernTerrainPipeline.this.surfaceRules);
            }

            @Override
            public boolean isTargetChunk(BlockPos pos) {
                return pos.func_177958_n() >> 4 == chunkX && pos.func_177952_p() >> 4 == chunkZ;
            }

            @Override
            public void setState(BlockPos pos, IBlockState state) {
                ModernTerrainPipeline.this.setDirect(chunk, pos.func_177958_n() & 0xF, pos.func_177956_o(), pos.func_177952_p() & 0xF, state);
            }

            @Override
            public void markFluidUpdate(BlockPos pos) {
                fluidUpdates.add(FFDHeightHooks.packLocalBlockChange(pos.func_177958_n() & 0xF, pos.func_177956_o(), pos.func_177952_p() & 0xF));
            }
        });
    }

    private NeighborAwareCaveAccess caveBiomeAccess(final ModernTerrainBuffer chunk, final int chunkX, final int chunkZ, FFDVerticalBiomeData verticalBiomes, final List<Integer> fluidUpdates, final int[] oceanFloorY, final GenerationRegion generationRegion, final Set<Integer> generatedGlowLichen) {
        final Long2ObjectOpenHashMap decorationOverlay = new Long2ObjectOpenHashMap();
        Long2ObjectOpenHashMap verticalBiomeCache = new Long2ObjectOpenHashMap();
        verticalBiomeCache.put(ModernTerrainPipeline.chunkKey(chunkX, chunkZ), (Object)verticalBiomes);
        final LongFunction<FFDVerticalBiomeData> biomesAt = key -> {
            FFDVerticalBiomeData data = (FFDVerticalBiomeData)verticalBiomeCache.get(key);
            if (data == null) {
                data = this.verticalBiomeSampler.sampleChunk((int)key, (int)(key >> 32));
                verticalBiomeCache.put(key, (Object)data);
            }
            return data;
        };
        final FFDVerticalBiomeZoomer.Source verticalBiomeSource = (quartX, quartY, quartZ) -> {
            int sampleChunkX = Math.floorDiv(quartX, 4);
            int sampleChunkZ = Math.floorDiv(quartZ, 4);
            FFDVerticalBiomeData data = (FFDVerticalBiomeData)biomesAt.apply(ModernTerrainPipeline.chunkKey(sampleChunkX, sampleChunkZ));
            return data.get(quartX * 4, quartY * 4, quartZ * 4);
        };
        return new NeighborAwareCaveAccess(){
            private boolean postCarverNeighbors = true;
            private int lastSampleChunkX = Integer.MIN_VALUE;
            private int lastSampleChunkZ = Integer.MIN_VALUE;
            private TerrainSample lastSample;
            private int lastHeightChunkX;
            private int lastHeightChunkZ;
            private int[] lastHeightColumns;

            @Override
            public void setPostCarverNeighbors(boolean enabled) {
                this.postCarverNeighbors = enabled;
            }

            @Override
            public IBlockState getState(int blockX, int blockY, int blockZ) {
                if (blockY < -64 || blockY >= 320) {
                    return Blocks.field_150350_a.func_176223_P();
                }
                IBlockState overlayState = (IBlockState)decorationOverlay.get(ModernTerrainPipeline.blockKey(blockX, blockY, blockZ));
                if (overlayState != null) {
                    return overlayState;
                }
                if (this.isTargetChunk(blockX, blockZ)) {
                    return ModernTerrainPipeline.getDirect(chunk, blockX & 0xF, blockY, blockZ & 0xF);
                }
                int sampleChunkX = blockX >> 4;
                int sampleChunkZ = blockZ >> 4;
                TerrainSample sample = this.sampleAt(sampleChunkX, sampleChunkZ);
                int localX = blockX - (sampleChunkX << 4);
                int localZ = blockZ - (sampleChunkZ << 4);
                return this.postCarverNeighbors ? sample.postCarverStateAt(localX, blockY, localZ, blockX, blockZ, ModernTerrainPipeline.this.surfaceRules) : sample.baseStateAt(localX, blockY, localZ, blockX, blockZ, ModernTerrainPipeline.this.surfaceRules);
            }

            @Override
            public IBlockState getPlanningState(int blockX, int blockY, int blockZ) {
                if (blockY < -64 || blockY >= 320) {
                    return Blocks.field_150350_a.func_176223_P();
                }
                int sampleChunkX = blockX >> 4;
                int sampleChunkZ = blockZ >> 4;
                TerrainSample sample = this.sampleAt(sampleChunkX, sampleChunkZ);
                return sample.postCarverStateAt(blockX - (sampleChunkX << 4), blockY, blockZ - (sampleChunkZ << 4), blockX, blockZ, ModernTerrainPipeline.this.surfaceRules);
            }

            @Override
            public BlockFaceShape getFaceShape(int blockX, int blockY, int blockZ, EnumFacing face) {
                BlockPos pos = new BlockPos(blockX, blockY, blockZ);
                return this.getState(blockX, blockY, blockZ).func_193401_d((IBlockAccess)chunk, pos, face);
            }

            @Override
            public boolean isTargetChunk(int blockX, int blockZ) {
                return blockX >> 4 == chunkX && blockZ >> 4 == chunkZ;
            }

            @Override
            public FFDVerticalBiome getBiome(int blockX, int blockY, int blockZ) {
                return FFDVerticalBiomeZoomer.getBiome(ModernTerrainPipeline.this.biomeZoomSeed, blockX, blockY, blockZ, verticalBiomeSource);
            }

            @Override
            public boolean containsPlanningBiome(int sourceChunkX, int sourceChunkZ, FFDVerticalBiome biome) {
                return ((FFDVerticalBiomeData)biomesAt.apply(ModernTerrainPipeline.chunkKey(sourceChunkX, sourceChunkZ))).contains(biome);
            }

            @Override
            public void setState(int blockX, int blockY, int blockZ, IBlockState state) {
                if (blockY < -64 || blockY >= 320 || ((ModernTerrainPipeline)ModernTerrainPipeline.this).noiseContext.deepCaves && ModernTerrainPipeline.this.noiseContext.deepCavesBoundary(blockX, blockY, blockZ) != null) {
                    return;
                }
                decorationOverlay.put(ModernTerrainPipeline.blockKey(blockX, blockY, blockZ), (Object)state);
                if (this.isTargetChunk(blockX, blockZ)) {
                    int packed = FFDHeightHooks.packLocalBlockChange(blockX & 0xF, blockY, blockZ & 0xF);
                    if (BlockGlowLichen.isGlowLichen(state)) {
                        generatedGlowLichen.add(packed);
                    } else {
                        generatedGlowLichen.remove(packed);
                    }
                    ModernTerrainPipeline.this.setDirect(chunk, blockX & 0xF, blockY, blockZ & 0xF, state);
                }
            }

            @Override
            public void markFluidUpdate(int blockX, int blockY, int blockZ) {
                if (this.isTargetChunk(blockX, blockZ)) {
                    fluidUpdates.add(FFDHeightHooks.packLocalBlockChange(blockX & 0xF, blockY, blockZ & 0xF));
                }
            }

            @Override
            public int getOceanFloorY(int blockX, int blockZ) {
                int height;
                int heightChunkX = blockX >> 4;
                int heightChunkZ = blockZ >> 4;
                int index = (blockZ & 0xF) * 16 + (blockX & 0xF);
                if (heightChunkX == chunkX && heightChunkZ == chunkZ) {
                    return oceanFloorY[index];
                }
                if (this.lastHeightColumns == null || this.lastHeightChunkX != heightChunkX || this.lastHeightChunkZ != heightChunkZ) {
                    long key = ModernTerrainPipeline.chunkKey(heightChunkX, heightChunkZ);
                    this.lastHeightColumns = (int[])ModernTerrainPipeline.this.preliminaryHeights.getAndMoveToLast(key);
                    if (this.lastHeightColumns == null) {
                        this.lastHeightColumns = ModernTerrainPipeline.this.preliminaryHeights.size() >= 128 ? (int[])ModernTerrainPipeline.this.preliminaryHeights.removeFirst() : new int[256];
                        Arrays.fill(this.lastHeightColumns, Integer.MIN_VALUE);
                        ModernTerrainPipeline.this.preliminaryHeights.putAndMoveToLast(key, (Object)this.lastHeightColumns);
                    }
                    this.lastHeightChunkX = heightChunkX;
                    this.lastHeightChunkZ = heightChunkZ;
                }
                if ((height = this.lastHeightColumns[index]) == Integer.MIN_VALUE) {
                    this.lastHeightColumns[index] = height = ModernTerrainPipeline.this.noiseContext.preliminaryHeight(blockX, blockZ);
                }
                return height;
            }

            @Override
            public int getPlanningOceanFloorY(int blockX, int blockZ) {
                int sampleChunkX = blockX >> 4;
                int sampleChunkZ = blockZ >> 4;
                TerrainSample sample = this.sampleAt(sampleChunkX, sampleChunkZ);
                return sample.surfaceY(blockX - (sampleChunkX << 4), blockZ - (sampleChunkZ << 4), ModernTerrainPipeline.this.surfaceRules);
            }

            private TerrainSample sampleAt(int sampleChunkX, int sampleChunkZ) {
                if (this.lastSample == null || sampleChunkX != this.lastSampleChunkX || sampleChunkZ != this.lastSampleChunkZ) {
                    this.lastSampleChunkX = sampleChunkX;
                    this.lastSampleChunkZ = sampleChunkZ;
                    this.lastSample = generationRegion.sample(sampleChunkX, sampleChunkZ);
                }
                return this.lastSample;
            }
        };
    }

    private void applyPostCarverCaveSurfaces(BitSet carvedPositions, WorldGenVerticalCaveBiomes.Access access, int chunkX, int chunkZ, GenerationRegion generationRegion) {
        boolean profile = ModernTerrainProfiler.ENABLED;
        long buildStart = profile ? System.nanoTime() : 0L;
        BitSet candidates = new BitSet(98304);
        BitSet floors = new BitSet(98304);
        BitSet ceilings = new BitSet(98304);
        int startX = chunkX << 4;
        int startZ = chunkZ << 4;
        int carvedIndex = carvedPositions.nextSetBit(0);
        while (carvedIndex >= 0) {
            int localX = WorldGenModernCarvers.localXAt(carvedIndex);
            int localZ = WorldGenModernCarvers.localZAt(carvedIndex);
            int blockY = WorldGenModernCarvers.blockYAt(carvedIndex);
            if (localX > 0 && !carvedPositions.get(carvedIndex - 1)) {
                candidates.set(carvedIndex - 1);
            }
            if (localX < 15 && !carvedPositions.get(carvedIndex + 1)) {
                candidates.set(carvedIndex + 1);
            }
            if (localZ > 0 && !carvedPositions.get(carvedIndex - 16)) {
                candidates.set(carvedIndex - 16);
            }
            if (localZ < 15 && !carvedPositions.get(carvedIndex + 16)) {
                candidates.set(carvedIndex + 16);
            }
            if (blockY > -64 && !carvedPositions.get(carvedIndex - 256)) {
                int floor = carvedIndex - 256;
                candidates.set(floor);
                floors.set(floor);
            }
            if (blockY < 319 && !carvedPositions.get(carvedIndex + 256)) {
                int ceiling = carvedIndex + 256;
                candidates.set(ceiling);
                ceilings.set(ceiling);
            }
            carvedIndex = carvedPositions.nextSetBit(carvedIndex + 1);
        }
        this.addCrossChunkCarverWalls(candidates, generationRegion, chunkX - 1, chunkZ, 15, true, 0, startX - 1, startZ);
        this.addCrossChunkCarverWalls(candidates, generationRegion, chunkX + 1, chunkZ, 0, true, 15, startX + 16, startZ);
        this.addCrossChunkCarverWalls(candidates, generationRegion, chunkX, chunkZ - 1, 15, false, 0, startX, startZ - 1);
        this.addCrossChunkCarverWalls(candidates, generationRegion, chunkX, chunkZ + 1, 0, false, 15, startX, startZ + 16);
        long buildNanos = profile ? System.nanoTime() - buildStart : 0L;
        IBlockState tuff = this.caveTuffState();
        IBlockState dripstone = this.modernStones.dripstoneBlock();
        long stateNanos = 0L;
        long patchNanos = 0L;
        long biomeNanos = 0L;
        long fallbackNanos = 0L;
        int candidateCount = 0;
        int baseCount = 0;
        int biomeQueries = 0;
        int fallbackQueries = 0;
        int writes = 0;
        int index = candidates.nextSetBit(0);
        while (index >= 0) {
            boolean sampleTiming = profile && (candidateCount++ & 0xF) == 0;
            int localX = index & 0xF;
            int localZ = index >> 4 & 0xF;
            int blockY = (index >> 8) + -64;
            int blockX = startX + localX;
            int blockZ = startZ + localZ;
            long operationStart = sampleTiming ? System.nanoTime() : 0L;
            IBlockState current = access.getState(blockX, blockY, blockZ);
            if (!this.isCaveSurfaceBase(current, blockX, blockY, blockZ)) {
                if (sampleTiming) {
                    stateNanos += System.nanoTime() - operationStart;
                }
            } else {
                boolean biomeReplacementPossible;
                if (sampleTiming) {
                    stateNanos += System.nanoTime() - operationStart;
                }
                ++baseCount;
                boolean floor = floors.get(index);
                boolean ceiling = ceilings.get(index);
                operationStart = sampleTiming ? System.nanoTime() : 0L;
                double patch = this.worldgenData.samplePatchNoise(blockX, blockY, blockZ);
                if (sampleTiming) {
                    patchNanos += System.nanoTime() - operationStart;
                }
                IBlockState replacement = null;
                boolean bl = floor ? patch > -0.12 : (ceiling ? patch > -0.08 : (biomeReplacementPossible = patch > 0.3));
                if (biomeReplacementPossible) {
                    ++biomeQueries;
                    operationStart = sampleTiming ? System.nanoTime() : 0L;
                    FFDVerticalBiome biome = access.getBiome(blockX, blockY, blockZ);
                    if (sampleTiming) {
                        biomeNanos += System.nanoTime() - operationStart;
                    }
                    if (biome == FFDVerticalBiome.LUSH_CAVES) {
                        if (floor && patch > -0.12 && this.lushBlocks.hasMoss()) {
                            replacement = this.lushBlocks.mossBlock();
                        } else if ((ceiling || !floor) && patch > 0.34 && this.lushBlocks.hasRootedDirt()) {
                            replacement = this.lushBlocks.rootedDirt();
                        }
                    } else if (biome == FFDVerticalBiome.DRIPSTONE_CAVES && dripstone != null) {
                        double threshold;
                        double d = threshold = floor || ceiling ? -0.08 : 0.3;
                        if (patch > threshold) {
                            replacement = dripstone;
                        }
                    }
                }
                if (replacement == null && blockY < 32 && tuff != null && patch > 0.3) {
                    replacement = tuff;
                }
                if (replacement == null && floor) {
                    ++fallbackQueries;
                    operationStart = sampleTiming ? System.nanoTime() : 0L;
                    double gravel = this.worldgenData.sampleGravelLayerNoise(blockX, blockY, blockZ);
                    if (gravel > 0.62) {
                        replacement = Blocks.field_150351_n.func_176223_P();
                    } else if (this.worldgenData.sampleSurfaceSecondaryNoise(blockX, blockY, blockZ) < -0.5) {
                        replacement = Blocks.field_150346_d.func_176223_P();
                    }
                    if (sampleTiming) {
                        fallbackNanos += System.nanoTime() - operationStart;
                    }
                }
                if (replacement != null && replacement.func_177230_c() != current.func_177230_c()) {
                    access.setState(blockX, blockY, blockZ, replacement);
                    ++writes;
                }
            }
            index = candidates.nextSetBit(index + 1);
        }
        if (profile) {
            ModernTerrainProfiler.recordCaveSurface(buildNanos, stateNanos * 16L, patchNanos * 16L, biomeNanos * 16L, fallbackNanos * 16L, candidateCount, baseCount, biomeQueries, fallbackQueries, writes);
        }
    }

    private void addCrossChunkCarverWalls(BitSet candidates, GenerationRegion generationRegion, int neighborChunkX, int neighborChunkZ, int neighborEdge, boolean xAxis, int targetEdge, int neighborStartX, int neighborStartZ) {
        int[] entries;
        TerrainSample sample = generationRegion.sample(neighborChunkX, neighborChunkZ);
        WorldGenModernCarvers.CarvingMask mask = sample.carvingMask();
        for (int entry : entries = mask.edgeEntries(neighborEdge, xAxis)) {
            int worldZ;
            int worldX;
            int neighborLocalZ;
            int blockY;
            int edgeOffset = entry >> 9;
            int neighborLocalX = xAxis ? neighborEdge : edgeOffset;
            IBlockState neighborState = sample.carvedStateAt(neighborLocalX, blockY = (entry & 0x1FF) - 63, neighborLocalZ = xAxis ? edgeOffset : neighborEdge, worldX = xAxis ? neighborStartX : neighborStartX + edgeOffset, worldZ = xAxis ? neighborStartZ + edgeOffset : neighborStartZ, this.surfaceRules);
            if (neighborState == null || !ModernTerrainPipeline.isCaveOpening(neighborState)) continue;
            int targetX = xAxis ? targetEdge : edgeOffset;
            int targetZ = xAxis ? edgeOffset : targetEdge;
            candidates.set(ModernTerrainPipeline.caveSurfaceIndex(targetX, blockY, targetZ));
        }
    }

    private boolean isCaveSurfaceBase(IBlockState state, int blockX, int blockY, int blockZ) {
        Block block = state.func_177230_c();
        return block == Blocks.field_150348_b || this.modernStones.isDeepBase(state) || block == this.surfaceRules.stoneStateAt(blockX, blockY, blockZ).func_177230_c();
    }

    private static boolean isCaveOpening(IBlockState state) {
        return state.func_185904_a() == Material.field_151579_a || state.func_185904_a() == Material.field_151586_h || state.func_185904_a() == Material.field_151587_i;
    }

    @Nullable
    private IBlockState caveTuffState() {
        return this.modernStones.tuff();
    }

    private static int caveSurfaceIndex(int localX, int blockY, int localZ) {
        return ((blockY - -64) * 16 + localZ) * 16 + localX;
    }

    private void validateGeneratedGlowLichen(ModernTerrainBuffer chunk, WorldGenVerticalCaveBiomes.Access access, Set<Integer> generatedGlowLichen, int chunkX, int chunkZ) {
        for (int packed : new ArrayList<Integer>(generatedGlowLichen)) {
            int oldMask;
            int blockZ;
            int localX = packed >> 12 & 0xF;
            int localZ = packed >> 8 & 0xF;
            int blockX = (chunkX << 4) + localX;
            int blockY = FFDHeightHooks.unpackLocalBlockY(packed);
            IBlockState state = access.getState(blockX, blockY, blockZ = (chunkZ << 4) + localZ);
            if (!BlockGlowLichen.isGlowLichen(state)) continue;
            int validMask = oldMask = BlockGlowLichen.getFaceMask(state);
            for (EnumFacing face : DIRECTIONS) {
                EnumFacing supportFace;
                if ((validMask & BlockGlowLichen.faceBit(face)) == 0) continue;
                int supportX = blockX + face.func_176730_m().func_177958_n();
                int supportY = blockY + face.func_176730_m().func_177956_o();
                int supportZ = blockZ + face.func_176730_m().func_177952_p();
                BlockPos supportPos = new BlockPos(supportX, supportY, supportZ);
                IBlockState support = access.getState(supportX, supportY, supportZ);
                if (support.isSideSolid((IBlockAccess)chunk, supportPos, supportFace = face.func_176734_d()) || access.getFaceShape(supportX, supportY, supportZ, supportFace) == BlockFaceShape.SOLID) continue;
                validMask &= ~BlockGlowLichen.faceBit(face);
            }
            if (validMask == oldMask) continue;
            boolean waterlogged = BlockGlowLichen.isWaterlogged(state);
            access.setState(blockX, blockY, blockZ, BlockGlowLichen.stateFor(validMask, waterlogged));
            if (!waterlogged || validMask != 0) continue;
            access.markFluidUpdate(blockX, blockY, blockZ);
        }
    }

    private static long chunkKey(int chunkX, int chunkZ) {
        return (long)chunkX & 0xFFFFFFFFL | (long)chunkZ << 32;
    }

    private void clearLegacyBedrock(ModernTerrainBuffer chunk, ModernNoiseChunk noise, FFDModernAquifer aquifer, int startX, int startZ, List<Integer> fluidUpdates) {
        for (int localX = 0; localX < 16; ++localX) {
            for (int localZ = 0; localZ < 16; ++localZ) {
                for (int blockY = 0; blockY < 5; ++blockY) {
                    if (chunk.stateAt(localX, blockY, localZ).func_177230_c() != Blocks.field_150357_h) continue;
                    int blockX = startX + localX;
                    int blockZ = startZ + localZ;
                    IBlockState state = aquifer.computeSubstance(blockX, blockY, blockZ, noise.sample(localX, blockY, localZ));
                    chunk.setState(localX, blockY, localZ, state == null ? this.surfaceRules.stoneStateAt(blockX, blockY, blockZ) : state);
                    if (!aquifer.shouldScheduleFluidUpdate() || state == null || !ModernTerrainPipeline.isFluid(state)) continue;
                    fluidUpdates.add(FFDHeightHooks.packLocalBlockChange(localX, blockY, localZ));
                }
            }
        }
    }

    private static long blockKey(int blockX, int blockY, int blockZ) {
        return ((long)blockX & 0x3FFFFFFL) << 38 | ((long)blockZ & 0x3FFFFFFL) << 12 | (long)blockY & 0xFFFL;
    }

    private static IBlockState getDirect(ModernTerrainBuffer chunk, int localX, int blockY, int localZ) {
        return chunk.stateAt(localX, blockY, localZ);
    }

    private static boolean isAir(IBlockState state) {
        return state == null || state.func_177230_c() == Blocks.field_150350_a;
    }

    private static void recomputeOceanFloor(ModernTerrainBuffer chunk, int[] oceanFloorY) {
        for (int localX = 0; localX < 16; ++localX) {
            for (int localZ = 0; localZ < 16; ++localZ) {
                int found = -65;
                for (int blockY = 319; blockY >= -64; --blockY) {
                    if (!chunk.stateAt(localX, blockY, localZ).func_185904_a().func_76220_a()) continue;
                    found = blockY;
                    break;
                }
                oceanFloorY[localZ * 16 + localX] = found;
            }
        }
    }

    private static boolean isFluid(IBlockState state) {
        return state != null && ModernTerrainPipeline.isFluid(state.func_177230_c());
    }

    private static boolean isFluid(Block block) {
        return block == Blocks.field_150355_j || block == Blocks.field_150358_i || block == Blocks.field_150353_l || block == Blocks.field_150356_k;
    }

    private static int densityIndex(int localX, int blockY, int localZ) {
        return (localX * 16 + localZ) * 384 + blockY - -64;
    }

    private TerrainSample terrainSample(int chunkX, int chunkZ) {
        long key = ModernTerrainPipeline.chunkKey(chunkX, chunkZ);
        TerrainSample sample = (TerrainSample)this.terrainSamples.getAndMoveToLast(key);
        if (sample == null) {
            sample = this.remember(this.noiseContext.sample(chunkX, chunkZ));
        }
        return sample;
    }

    private TerrainSample remember(ModernNoiseChunk noise) {
        long key = ModernTerrainPipeline.chunkKey(noise.chunkX, noise.chunkZ);
        TerrainSample cached = (TerrainSample)this.terrainSamples.getAndMoveToLast(key);
        if (cached != null) {
            return cached;
        }
        TerrainSample sample = new TerrainSample(this.noiseContext, noise, this.modernCarvers, noise.chunkX, noise.chunkZ);
        this.terrainSamples.put(key, (Object)sample);
        if (this.terrainSamples.size() > 128) {
            this.terrainSamples.removeFirst();
        }
        return sample;
    }

    private void setDirect(ModernTerrainBuffer chunk, int localX, int blockY, int localZ, IBlockState state) {
        if (this.noiseContext.deepCaves && (blockY >= 62 || chunk.stateAt(localX, blockY, localZ).func_177230_c() == Blocks.field_150357_h)) {
            return;
        }
        chunk.setState(localX, blockY, localZ, state);
    }

    private static final class TerrainSample {
        private final ModernNoiseContext context;
        private final ModernNeighborStates baseStates;
        private final ModernNoiseChunk densitySampler;
        private FFDModernAquifer aquifer;
        private final WorldGenModernCarvers modernCarvers;
        private final int chunkX;
        private final int chunkZ;
        private final int[] surfaceHeights = new int[256];
        private final int[] surfaceLowerBounds = new int[256];
        private final int[] surfaceUpperBounds = new int[256];
        private final ModernNoiseChunk.Column[] densityColumns = new ModernNoiseChunk.Column[256];
        private WorldGenModernCarvers.CarvingMask carvingMask;

        private TerrainSample(ModernNoiseContext context, ModernNoiseChunk noise, WorldGenModernCarvers modernCarvers, int chunkX, int chunkZ) {
            this.context = context;
            this.baseStates = context.cache.states(chunkX, chunkZ);
            this.densitySampler = noise;
            this.modernCarvers = modernCarvers;
            this.chunkX = chunkX;
            this.chunkZ = chunkZ;
            Arrays.fill(this.surfaceHeights, Integer.MIN_VALUE);
            Arrays.fill(this.surfaceLowerBounds, -65);
            Arrays.fill(this.surfaceUpperBounds, 319);
        }

        private IBlockState baseStateAt(int localX, int blockY, int localZ, int worldX, int worldZ, ModernSurfaceStage surfaceRules) {
            IBlockState state = this.baseStates.get(localX, blockY, localZ);
            if (state == null) {
                state = this.baseStateForDensity(worldX, blockY, worldZ, this.densityColumn(localX, localZ).sample(blockY), surfaceRules);
                this.baseStates.remember(localX, blockY, localZ, state);
            }
            return state;
        }

        private ModernNoiseChunk.Column densityColumn(int localX, int localZ) {
            int index = (localZ & 0xF) * 16 + (localX & 0xF);
            ModernNoiseChunk.Column column = this.densityColumns[index];
            if (column == null) {
                this.densityColumns[index] = column = this.densitySampler.column(localX & 0xF, localZ & 0xF);
            }
            return column;
        }

        private IBlockState baseStateForDensity(int worldX, int blockY, int worldZ, double density, ModernSurfaceStage surfaceRules) {
            IBlockState substance;
            if (this.context.deepCaves) {
                IBlockState boundary = this.context.deepCavesBoundary(worldX, blockY, worldZ);
                if (boundary != null) {
                    return boundary;
                }
                if (blockY >= this.context.preliminaryHeight(worldX, worldZ)) {
                    return this.context.stoneAt(worldX, blockY, worldZ);
                }
            }
            return (substance = this.aquifer().computeSubstance(worldX, blockY, worldZ, density)) == null ? surfaceRules.stoneStateAt(worldX, blockY, worldZ) : substance;
        }

        private IBlockState postCarverStateAt(int localX, int blockY, int localZ, int worldX, int worldZ, ModernSurfaceStage surfaceRules) {
            IBlockState carved = this.carvedStateAt(localX, blockY, localZ, worldX, worldZ, surfaceRules);
            if (carved != null) {
                return carved;
            }
            return this.baseStateAt(localX, blockY, localZ, worldX, worldZ, surfaceRules);
        }

        @Nullable
        private IBlockState carvedStateAt(int localX, int blockY, int localZ, int worldX, int worldZ, ModernSurfaceStage surfaceRules) {
            if (this.context.deepCaves && (this.context.deepCavesBoundary(worldX, blockY, worldZ) != null || blockY >= this.context.preliminaryHeight(worldX, worldZ)) || !this.carvingMask().contains(localX, blockY, localZ) || blockY > this.surfaceY(localX, localZ, surfaceRules) - 4) {
                return null;
            }
            return this.aquifer().computeSubstance(worldX, blockY, worldZ, 0.0);
        }

        private FFDModernAquifer aquifer() {
            if (this.aquifer == null) {
                this.aquifer = this.context.aquifer(this.chunkX, this.chunkZ);
            }
            return this.aquifer;
        }

        private int surfaceY(int localX, int localZ, ModernSurfaceStage surfaceRules) {
            int index = (localZ & 0xF) * 16 + (localX & 0xF);
            int cached = this.surfaceHeights[index];
            if (cached != Integer.MIN_VALUE) {
                return cached;
            }
            int worldX = (this.chunkX << 4) + (localX & 0xF);
            int worldZ = (this.chunkZ << 4) + (localZ & 0xF);
            int found = -65;
            ModernNoiseChunk.Column column = this.densityColumn(localX, localZ);
            for (int blockY = 319; blockY >= -64; --blockY) {
                if (!this.baseStateForDensity(worldX, blockY, worldZ, column.sample(blockY), surfaceRules).func_185904_a().func_76220_a()) continue;
                found = blockY;
                break;
            }
            this.surfaceHeights[index] = found;
            return found;
        }

        private boolean isBelowSurface(int localX, int blockY, int localZ, ModernSurfaceStage surfaceRules) {
            int index = (localZ & 0xF) * 16 + (localX & 0xF);
            int cached = this.surfaceHeights[index];
            if (cached != Integer.MIN_VALUE) {
                return blockY <= cached - 2;
            }
            int threshold = blockY + 2;
            if (threshold <= this.surfaceLowerBounds[index]) {
                return true;
            }
            if (threshold > this.surfaceUpperBounds[index]) {
                return false;
            }
            int worldX = (this.chunkX << 4) + (localX & 0xF);
            int worldZ = (this.chunkZ << 4) + (localZ & 0xF);
            ModernNoiseChunk.Column column = this.densityColumn(localX, localZ);
            for (int sampleY = threshold; sampleY <= this.surfaceUpperBounds[index]; ++sampleY) {
                if (!this.baseStateForDensity(worldX, sampleY, worldZ, column.sample(sampleY), surfaceRules).func_185904_a().func_76220_a()) continue;
                this.surfaceLowerBounds[index] = sampleY;
                if (sampleY == this.surfaceUpperBounds[index]) {
                    this.surfaceHeights[index] = sampleY;
                }
                return true;
            }
            this.surfaceUpperBounds[index] = threshold - 1;
            if (this.surfaceUpperBounds[index] == this.surfaceLowerBounds[index]) {
                this.surfaceHeights[index] = this.surfaceLowerBounds[index];
            }
            return false;
        }

        private void rememberSurfaceHeights(int[] heights) {
            System.arraycopy(heights, 0, this.surfaceHeights, 0, Math.min(heights.length, this.surfaceHeights.length));
        }

        private WorldGenModernCarvers.CarvingMask carvingMask() {
            if (this.carvingMask == null) {
                this.carvingMask = this.modernCarvers.maskForChunk(this.chunkX, this.chunkZ);
            }
            return this.carvingMask;
        }
    }

    private final class GenerationRegion {
        private final Long2ObjectOpenHashMap<TerrainSample> local = new Long2ObjectOpenHashMap();

        private GenerationRegion() {
        }

        private TerrainSample sample(int chunkX, int chunkZ) {
            long key = ModernTerrainPipeline.chunkKey(chunkX, chunkZ);
            TerrainSample sample = (TerrainSample)this.local.get(key);
            if (sample == null) {
                sample = ModernTerrainPipeline.this.terrainSample(chunkX, chunkZ);
                this.local.put(key, (Object)sample);
            }
            return sample;
        }
    }

    private static interface NeighborAwareCaveAccess
    extends WorldGenVerticalCaveBiomes.Access {
        public void setPostCarverNeighbors(boolean var1);
    }
}

