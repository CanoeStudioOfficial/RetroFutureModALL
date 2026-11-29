/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockDynamicLiquid
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.BlockVine
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Plane
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.chunk.storage.ExtendedBlockStorage
 *  net.minecraft.world.gen.ChunkGeneratorOverworld
 *  org.apache.logging.log4j.LogManager
 */
package xy177.farmersfuturedelight.common.world;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.LongFunction;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDynamicLiquid;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockVine;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.world.gen.ChunkGeneratorOverworld;
import org.apache.logging.log4j.LogManager;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.block.BlockGlowLichen;
import xy177.farmersfuturedelight.common.world.FFDWorldgenProfiler;
import xy177.farmersfuturedelight.common.world.FFDWorldgenTerrain;
import xy177.farmersfuturedelight.common.world.biome.FFDModernBiomeProvider;
import xy177.farmersfuturedelight.common.world.biome.FFDModernBiomeResolver;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeData;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeManager;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeSampler;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeZoomer;
import xy177.farmersfuturedelight.common.world.modern.ModernGenerationInput;
import xy177.farmersfuturedelight.common.world.modern.ModernGenerationLifecycle;
import xy177.farmersfuturedelight.common.world.modern.ModernGenerationScheduler;
import xy177.farmersfuturedelight.common.world.modern.ModernGenerationSettings;
import xy177.farmersfuturedelight.common.world.modern.ModernNoiseChunk;
import xy177.farmersfuturedelight.common.world.modern.ModernNoiseContext;
import xy177.farmersfuturedelight.common.world.modern.ModernProtoChunk;
import xy177.farmersfuturedelight.common.world.modern.ModernSectionContents;
import xy177.farmersfuturedelight.common.world.terrain.FFDBiomeTerrainBridge;
import xy177.farmersfuturedelight.common.world.terrain.FFDModernAquifer;
import xy177.farmersfuturedelight.common.world.terrain.FFDModernSurfaceRules;
import xy177.farmersfuturedelight.common.world.terrain.FFDModernWorldgenData;
import xy177.farmersfuturedelight.common.worldgen.FFDLushCaveBlockProvider;
import xy177.farmersfuturedelight.common.worldgen.FFDModernStoneProvider;
import xy177.farmersfuturedelight.common.worldgen.FFDModernStructures;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureBeard;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureHooks;
import xy177.farmersfuturedelight.common.worldgen.GlowLichenSupport;
import xy177.farmersfuturedelight.common.worldgen.MapGenFFDAncientCity;
import xy177.farmersfuturedelight.common.worldgen.MapGenLushCaves;
import xy177.farmersfuturedelight.common.worldgen.WorldGenAmethystGeodes;
import xy177.farmersfuturedelight.common.worldgen.WorldGenModernBamboo;
import xy177.farmersfuturedelight.common.worldgen.WorldGenModernCarvers;
import xy177.farmersfuturedelight.common.worldgen.WorldGenModernFossils;
import xy177.farmersfuturedelight.common.worldgen.WorldGenModernIcebergs;
import xy177.farmersfuturedelight.common.worldgen.WorldGenModernMountainBiomes;
import xy177.farmersfuturedelight.common.worldgen.WorldGenModernOreVeins;
import xy177.farmersfuturedelight.common.worldgen.WorldGenModernOres;
import xy177.farmersfuturedelight.common.worldgen.WorldGenUnderwaterMagma;
import xy177.farmersfuturedelight.common.worldgen.WorldGenVerticalCaveBiomes;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class ChunkGeneratorModern
extends ChunkGeneratorOverworld
implements FFDWorldgenTerrain {
    private static final IBlockState STONE = Blocks.field_150348_b.func_176223_P();
    private static final IBlockState WATER = Blocks.field_150355_j.func_176223_P();
    private static final EnumFacing[] DIRECTIONS = EnumFacing.values();
    private final World world;
    private final WorldGenAmethystGeodes amethystGeodes;
    private final WorldGenModernOreVeins modernOreVeins;
    private final WorldGenModernFossils modernFossils;
    private final WorldGenModernOres modernOres;
    private final WorldGenUnderwaterMagma underwaterMagma;
    private final WorldGenVerticalCaveBiomes caveBiomes;
    private final WorldGenModernCarvers modernCarvers;
    private final WorldGenModernIcebergs modernIcebergs;
    private final WorldGenModernMountainBiomes mountainBiomes;
    private final FFDModernStoneProvider modernStones;
    private final FFDLushCaveBlockProvider lushBlocks;
    private final FFDModernWorldgenData worldgenData;
    private final FFDBiomeTerrainBridge terrainBridge;
    private final FFDModernSurfaceRules surfaceRules;
    private final FFDVerticalBiomeSampler verticalBiomeSampler;
    private final long biomeZoomSeed;
    private final Map<Long, int[]> pendingFluidUpdates = new HashMap<Long, int[]>();
    private final Map<Long, Integer> preliminaryHeights = new LinkedHashMap<Long, Integer>(32768, 0.75f, true){

        @Override
        protected boolean removeEldestEntry(Map.Entry<Long, Integer> eldest) {
            return this.size() > 32768;
        }
    };
    private Biome[] biomes;
    private long structureTerrainChunks;
    private final ModernNoiseContext noiseContext;
    private final ModernGenerationScheduler scheduler;
    private final Map<Long, TerrainSample> terrainSamples = new LinkedHashMap<Long, TerrainSample>(128, 0.75f, true){

        @Override
        protected boolean removeEldestEntry(Map.Entry<Long, TerrainSample> eldest) {
            return this.size() > 128;
        }
    };

    public ChunkGeneratorModern(World world, long seed, boolean mapFeaturesEnabled, String generatorOptions, ModernGenerationSettings settings) {
        super(world, seed, mapFeaturesEnabled, generatorOptions);
        this.world = world;
        this.amethystGeodes = new WorldGenAmethystGeodes(seed);
        this.modernStones = new FFDModernStoneProvider();
        this.lushBlocks = FFDLushCaveBlockProvider.get();
        this.modernOres = new WorldGenModernOres(seed, this.modernStones);
        this.underwaterMagma = new WorldGenUnderwaterMagma(seed);
        this.caveBiomes = new WorldGenVerticalCaveBiomes(seed, this.modernStones);
        this.modernCarvers = new WorldGenModernCarvers(seed);
        this.mountainBiomes = new WorldGenModernMountainBiomes(seed);
        FFDModernBiomeProvider biomeProvider = world.func_72959_q() instanceof FFDModernBiomeProvider ? (FFDModernBiomeProvider)world.func_72959_q() : null;
        this.worldgenData = biomeProvider != null ? biomeProvider.worldgenData() : new FFDModernWorldgenData(seed);
        FFDModernBiomeResolver resolver = biomeProvider != null ? biomeProvider.resolver() : new FFDModernBiomeResolver(this.worldgenData, seed, true);
        this.terrainBridge = new FFDBiomeTerrainBridge(resolver);
        this.modernIcebergs = new WorldGenModernIcebergs(seed, resolver);
        this.modernOreVeins = new WorldGenModernOreVeins(this.worldgenData, this.modernStones);
        this.modernFossils = new WorldGenModernFossils(seed, this.modernStones);
        this.verticalBiomeSampler = new FFDVerticalBiomeSampler(this.worldgenData);
        this.biomeZoomSeed = FFDVerticalBiomeZoomer.obfuscateSeed(seed);
        this.surfaceRules = new FFDModernSurfaceRules(world, this.worldgenData, this.verticalBiomeSampler, this.modernStones);
        this.noiseContext = new ModernNoiseContext(seed, this.modernStones);
        this.scheduler = new ModernGenerationScheduler(seed, world.field_73011_w.func_191066_m(), this.modernStones, settings, this::generationInput);
        ModernGenerationLifecycle.attach(world, this.scheduler);
        LogManager.getLogger((String)"FFD Modern Worldgen").info("Using {} with workers={}, lookahead={}, capacity={}", (Object)"modern_v1", (Object)settings.workers, (Object)settings.lookahead, (Object)settings.capacity);
        FFDStructureHooks.installModernGenerators((ChunkGeneratorOverworld)this, world, this);
        world.func_181544_b(63);
    }

    @Override
    public int estimateModernSurfaceHeight(int blockX, int blockZ) {
        return this.worldgenData.preliminarySurfaceLevel(blockX, blockZ);
    }

    private ModernGenerationInput generationInput(int chunkX, int chunkZ) {
        int radius = WorldGenModernOres.originRadius();
        int width = (radius * 2 + 1) * 16;
        Biome[] snapshot = new Biome[width * width];
        for (int offsetZ = -radius; offsetZ <= radius; ++offsetZ) {
            for (int offsetX = -radius; offsetX <= radius; ++offsetX) {
                Biome[] tile = this.world.func_72959_q().func_76933_b(null, chunkX + offsetX << 4, chunkZ + offsetZ << 4, 16, 16);
                for (int localZ = 0; localZ < 16; ++localZ) {
                    System.arraycopy(tile, localZ * 16, snapshot, ((offsetZ + radius) * 16 + localZ) * width + (offsetX + radius) * 16, 16);
                }
            }
        }
        return new ModernGenerationInput(chunkX, chunkZ, radius, snapshot);
    }

    @Override
    public int structureSurfaceHeight(int blockX, int blockZ) {
        return this.structureSurfaceHeight(blockX, blockZ, FFDStructureBeard.EMPTY);
    }

    @Override
    public int structureSurfaceHeight(int blockX, int blockZ, FFDStructureBeard beard) {
        return this.structureHeight(blockX, blockZ, beard, false);
    }

    @Override
    public int structureFloorHeight(int blockX, int blockZ) {
        return this.structureHeight(blockX, blockZ, FFDStructureBeard.EMPTY, true);
    }

    @Override
    public IBlockState[] structureBaseColumn(int blockX, int blockZ) {
        TerrainSample sample = new GenerationRegion().sample(blockX >> 4, blockZ >> 4);
        ModernNoiseChunk.Column column = sample.densitySampler.column(blockX & 0xF, blockZ & 0xF);
        IBlockState[] states = new IBlockState[384];
        for (int offset = 0; offset < states.length; ++offset) {
            int height = -64 + offset;
            states[offset] = sample.baseStateForDensity(blockX, height, blockZ, column.sample(height), this.surfaceRules);
        }
        return states;
    }

    private int structureHeight(int blockX, int blockZ, FFDStructureBeard beard, boolean solid) {
        GenerationRegion region = new GenerationRegion();
        TerrainSample sample = region.sample(blockX >> 4, blockZ >> 4);
        ModernNoiseChunk.Column column = sample.densitySampler.column(blockX & 0xF, blockZ & 0xF);
        for (int height = 319; height >= -64; --height) {
            Material material = sample.baseStateForDensity(blockX, height, blockZ, column.sample(height) + (double)beard.sample(blockX, height, blockZ), this.surfaceRules).func_185904_a();
            if (!(solid ? material.func_76230_c() : material != Material.field_151579_a)) continue;
            return height + 1;
        }
        return -64;
    }

    public Chunk func_185932_a(int chunkX, int chunkZ) {
        int[] oceanFloorY;
        long profileChunkStart;
        long profileStageStart = profileChunkStart = FFDWorldgenProfiler.ENABLED ? System.nanoTime() : 0L;
        long[] profileStages = FFDWorldgenProfiler.ENABLED ? new long[12] : null;
        ModernProtoChunk prepared = this.scheduler.take(chunkX, chunkZ);
        this.scheduler.prefetch(chunkX, chunkZ);
        final Chunk chunk = new Chunk(this.world, chunkX, chunkZ);
        final TerrainSample terrainSample = this.remember(prepared.noise);
        final FFDModernAquifer aquifer = terrainSample.aquifer;
        ModernNoiseChunk densitySampler = prepared.noise;
        GenerationRegion generationRegion = new GenerationRegion();
        final int startX = chunkX << 4;
        final int startZ = chunkZ << 4;
        final FFDStructureBeard structureBeard = FFDModernStructures.prepareTerrain(this.world, this, chunkX, chunkZ);
        if (!structureBeard.isEmpty()) {
            ++this.structureTerrainChunks;
        }
        if (FFDWorldgenProfiler.ENABLED) {
            profileStages[0] = System.nanoTime() - profileStageStart;
            profileStageStart = System.nanoTime();
        }
        final ArrayList<Integer> fluidUpdates = new ArrayList<Integer>();
        if (structureBeard.isEmpty() && prepared.hasTerrain()) {
            prepared.commitTo(chunk);
            terrainSample.rememberSurfaceHeights(prepared.surfaceHeights());
            for (int packed : prepared.fluidUpdates()) {
                fluidUpdates.add(packed);
            }
            this.biomes = this.world.func_72959_q().func_76933_b(this.biomes, startX, startZ, 16, 16);
            return this.finishChunk(chunk, chunkX, chunkZ, prepared.verticalBiomes(), fluidUpdates, profileChunkStart, profileStages);
        }
        if (structureBeard.isEmpty()) {
            prepared.commitTo(chunk);
            oceanFloorY = prepared.surfaceHeights();
            for (int packed : prepared.fluidUpdates()) {
                fluidUpdates.add(packed);
            }
            terrainSample.rememberSurfaceHeights(oceanFloorY);
        } else {
            oceanFloorY = new int[256];
            Arrays.fill(oceanFloorY, -65);
            WorldGenModernOreVeins.Sampler oreVeins = this.modernOreVeins.sampler(startX, startZ);
            for (int localX = 0; localX < 16; ++localX) {
                for (int localZ = 0; localZ < 16; ++localZ) {
                    ModernNoiseChunk.Column column = densitySampler.column(localX, localZ);
                    for (int blockY = -64; blockY < 320; ++blockY) {
                        int blockX = startX + localX;
                        int blockZ = startZ + localZ;
                        IBlockState state = aquifer.computeSubstance(blockX, blockY, blockZ, column.sample(blockY) + (double)structureBeard.sample(blockX, blockY, blockZ));
                        if (state == null) {
                            state = oreVeins.stateAt(blockX, blockY, blockZ);
                        }
                        if (state == null) {
                            IBlockState iBlockState = state = blockY < 0 ? this.surfaceRules.stoneStateAt(blockX, blockY, blockZ) : STONE;
                        }
                        if (state.func_185904_a().func_76220_a()) {
                            oceanFloorY[localZ * 16 + localX] = blockY;
                        }
                        if (aquifer.shouldScheduleFluidUpdate() && ChunkGeneratorModern.isFluid(state)) {
                            fluidUpdates.add(FFDHeightHooks.packLocalBlockChange(localX, blockY, localZ));
                        }
                        if (ChunkGeneratorModern.isAir(state)) continue;
                        this.setDirect(chunk, localX, blockY, localZ, state);
                    }
                }
            }
        }
        this.biomes = this.world.func_72959_q().func_76933_b(this.biomes, startX, startZ, 16, 16);
        if (FFDWorldgenProfiler.ENABLED) {
            profileStages[1] = System.nanoTime() - profileStageStart;
            profileStageStart = System.nanoTime();
        }
        FFDVerticalBiomeData verticalBiomes = this.verticalBiomeSampler.sampleChunk(chunkX, chunkZ);
        if (FFDWorldgenProfiler.ENABLED) {
            profileStages[2] = System.nanoTime() - profileStageStart;
            profileStageStart = System.nanoTime();
        }
        this.surfaceRules.apply(chunk, this.biomes, verticalBiomes, this.terrainBridge, startX, startZ);
        if (FFDWorldgenProfiler.ENABLED) {
            profileStages[3] = System.nanoTime() - profileStageStart;
            profileStageStart = System.nanoTime();
        }
        BitSet carvedPositions = this.modernCarvers.generate(chunkX, chunkZ, new WorldGenModernCarvers.Access(){

            @Override
            public IBlockState getState(int localX, int blockY, int localZ) {
                return chunk.func_177435_g(new BlockPos(startX + localX, blockY, startZ + localZ));
            }

            @Override
            public void setState(int localX, int blockY, int localZ, IBlockState state) {
                ChunkGeneratorModern.this.setDirect(chunk, localX, blockY, localZ, state);
            }

            @Override
            public IBlockState carveState(int localX, int blockY, int localZ) {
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
                return structureBeard.isEmpty() ? terrainSample.surfaceY(localX, localZ, ChunkGeneratorModern.this.surfaceRules) : oceanFloorY[localZ * 16 + localX];
            }
        });
        if (FFDWorldgenProfiler.ENABLED) {
            profileStages[4] = System.nanoTime() - profileStageStart;
            profileStageStart = System.nanoTime();
        }
        ChunkGeneratorModern.recomputeOceanFloor(chunk, oceanFloorY);
        this.clearLegacyBedrockLayer(chunk, densitySampler, aquifer, structureBeard, startX, startZ, fluidUpdates);
        HashSet<Integer> generatedGlowLichen = new HashSet<Integer>();
        NeighborAwareCaveAccess caveAccess = this.caveBiomeAccess(chunk, chunkX, chunkZ, verticalBiomes, fluidUpdates, oceanFloorY, generationRegion, generatedGlowLichen);
        this.applyPostCarverCaveSurfaces(carvedPositions, caveAccess, chunkX, chunkZ, generationRegion);
        if (FFDWorldgenProfiler.ENABLED) {
            profileStages[5] = System.nanoTime() - profileStageStart;
            profileStageStart = System.nanoTime();
        }
        this.generateAmethystGeodes(chunk, chunkX, chunkZ, fluidUpdates, generationRegion);
        if (FFDWorldgenProfiler.ENABLED) {
            profileStages[6] = System.nanoTime() - profileStageStart;
            profileStageStart = System.nanoTime();
        }
        this.caveBiomes.generateLocalModifications(chunkX, chunkZ, verticalBiomes, caveAccess);
        if (FFDWorldgenProfiler.ENABLED) {
            profileStages[7] = System.nanoTime() - profileStageStart;
            profileStageStart = System.nanoTime();
        }
        this.generateModernOres(chunk, chunkX, chunkZ, generationRegion);
        if (FFDWorldgenProfiler.ENABLED) {
            profileStages[8] = System.nanoTime() - profileStageStart;
            profileStageStart = System.nanoTime();
        }
        this.generateUnderwaterMagma(chunk, chunkX, chunkZ, generationRegion);
        if (FFDWorldgenProfiler.ENABLED) {
            profileStages[9] = System.nanoTime() - profileStageStart;
            profileStageStart = System.nanoTime();
        }
        this.caveBiomes.generateUndergroundDecoration(chunkX, chunkZ, verticalBiomes, caveAccess);
        if (FFDWorldgenProfiler.ENABLED) {
            profileStages[10] = System.nanoTime() - profileStageStart;
            profileStageStart = System.nanoTime();
        }
        caveAccess.setPostCarverNeighbors(false);
        this.caveBiomes.generateVegetation(chunkX, chunkZ, verticalBiomes, caveAccess);
        caveAccess.setPostCarverNeighbors(true);
        this.validateGeneratedGlowLichen(caveAccess, generatedGlowLichen, chunkX, chunkZ);
        if (FFDWorldgenProfiler.ENABLED) {
            profileStages[11] = System.nanoTime() - profileStageStart;
            profileStageStart = System.nanoTime();
        }
        return this.finishChunk(chunk, chunkX, chunkZ, verticalBiomes, fluidUpdates, profileChunkStart, profileStages);
    }

    private Chunk finishChunk(Chunk chunk, int chunkX, int chunkZ, FFDVerticalBiomeData verticalBiomes, List<Integer> fluidUpdates, long profileChunkStart, long[] profileStages) {
        long finalizeStart = FFDWorldgenProfiler.ENABLED ? System.nanoTime() : 0L;
        FFDVerticalBiomeManager.put(this.world, chunkX, chunkZ, verticalBiomes);
        this.rememberFluidUpdates(chunkX, chunkZ, fluidUpdates);
        byte[] biomeIds = chunk.func_76605_m();
        for (int index = 0; index < biomeIds.length; ++index) {
            biomeIds[index] = (byte)Biome.func_185362_a((Biome)this.biomes[index]);
        }
        long profileStructureStart = FFDWorldgenProfiler.ENABLED ? System.nanoTime() : 0L;
        super.func_180514_a(chunk, chunkX, chunkZ);
        long profileStructureNanos = FFDWorldgenProfiler.ENABLED ? System.nanoTime() - profileStructureStart : 0L;
        long profileSkylightStart = FFDWorldgenProfiler.ENABLED ? System.nanoTime() : 0L;
        chunk.func_76603_b();
        if (FFDWorldgenProfiler.ENABLED) {
            long profileSkylightNanos = System.nanoTime() - profileSkylightStart;
            profileStages[11] = profileStages[11] + (System.nanoTime() - finalizeStart);
            FFDWorldgenProfiler.record(System.nanoTime() - profileChunkStart, profileStages, profileStructureNanos, profileSkylightNanos);
        }
        return chunk;
    }

    private void generateModernOres(final Chunk chunk, final int chunkX, final int chunkZ, final GenerationRegion generationRegion) {
        final int startX = chunkX << 4;
        final int startZ = chunkZ << 4;
        this.modernOres.generateChunk(chunkX, chunkZ, new WorldGenModernOres.Access(){

            @Override
            public IBlockState getState(int blockX, int blockY, int blockZ) {
                if (blockY < -64 || blockY >= 320) {
                    return Blocks.field_150350_a.func_176223_P();
                }
                if (blockX >> 4 == chunkX && blockZ >> 4 == chunkZ) {
                    return chunk.func_177435_g(new BlockPos(blockX, blockY, blockZ));
                }
                int sampleChunkX = blockX >> 4;
                int sampleChunkZ = blockZ >> 4;
                TerrainSample sample = generationRegion.sample(sampleChunkX, sampleChunkZ);
                return sample.baseStateAt(blockX - (sampleChunkX << 4), blockY, blockZ - (sampleChunkZ << 4), blockX, blockZ, ChunkGeneratorModern.this.surfaceRules);
            }

            @Override
            public void setState(int blockX, int blockY, int blockZ, IBlockState state) {
                ChunkGeneratorModern.this.setDirect(chunk, blockX & 0xF, blockY, blockZ & 0xF, state);
            }

            @Override
            public Biome getBiome(int blockX, int blockZ) {
                if (blockX >= startX && blockX < startX + 16 && blockZ >= startZ && blockZ < startZ + 16) {
                    return ChunkGeneratorModern.this.biomes[(blockZ - startZ) * 16 + blockX - startX];
                }
                return ChunkGeneratorModern.this.world.func_72959_q().func_180631_a(new BlockPos(blockX, 0, blockZ));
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

    private void generateUnderwaterMagma(final Chunk chunk, final int chunkX, final int chunkZ, final GenerationRegion generationRegion) {
        this.underwaterMagma.generateChunk(chunkX, chunkZ, new WorldGenUnderwaterMagma.Access(){

            @Override
            public IBlockState getState(int blockX, int blockY, int blockZ) {
                if (blockY < -64 || blockY >= 320) {
                    return Blocks.field_150350_a.func_176223_P();
                }
                if (blockX >> 4 == chunkX && blockZ >> 4 == chunkZ) {
                    return chunk.func_177435_g(new BlockPos(blockX, blockY, blockZ));
                }
                int sampleChunkX = blockX >> 4;
                int sampleChunkZ = blockZ >> 4;
                TerrainSample sample = generationRegion.sample(sampleChunkX, sampleChunkZ);
                return sample.baseStateAt(blockX - (sampleChunkX << 4), blockY, blockZ - (sampleChunkZ << 4), blockX, blockZ, ChunkGeneratorModern.this.surfaceRules);
            }

            @Override
            public void setState(int blockX, int blockY, int blockZ, IBlockState state) {
                ChunkGeneratorModern.this.setDirect(chunk, blockX & 0xF, blockY, blockZ & 0xF, state);
            }

            @Override
            public int surfaceY(int blockX, int blockZ) {
                int sampleChunkX = blockX >> 4;
                int sampleChunkZ = blockZ >> 4;
                TerrainSample sample = generationRegion.sample(sampleChunkX, sampleChunkZ);
                return sample.surfaceY(blockX - (sampleChunkX << 4), blockZ - (sampleChunkZ << 4), ChunkGeneratorModern.this.surfaceRules);
            }

            @Override
            public boolean isBelowSurface(int blockX, int blockY, int blockZ) {
                int sampleChunkX = blockX >> 4;
                int sampleChunkZ = blockZ >> 4;
                TerrainSample sample = generationRegion.sample(sampleChunkX, sampleChunkZ);
                return sample.isBelowSurface(blockX & 0xF, blockY, blockZ & 0xF, ChunkGeneratorModern.this.surfaceRules);
            }

            @Override
            public BlockFaceShape getFaceShape(int blockX, int blockY, int blockZ, EnumFacing face) {
                BlockPos pos = new BlockPos(blockX, blockY, blockZ);
                return this.getState(blockX, blockY, blockZ).func_193401_d((IBlockAccess)ChunkGeneratorModern.this.world, pos, face);
            }
        });
    }

    private void generateAmethystGeodes(final Chunk chunk, final int chunkX, final int chunkZ, final List<Integer> fluidUpdates, final GenerationRegion generationRegion) {
        this.amethystGeodes.generateChunk(chunkX, chunkZ, new WorldGenAmethystGeodes.Access(){

            @Override
            public IBlockState getState(BlockPos pos) {
                int blockY = pos.func_177956_o();
                if (blockY < -64 || blockY >= 320) {
                    return Blocks.field_150350_a.func_176223_P();
                }
                if (this.isTargetChunk(pos)) {
                    return chunk.func_177435_g(pos);
                }
                int sampleChunkX = pos.func_177958_n() >> 4;
                int sampleChunkZ = pos.func_177952_p() >> 4;
                TerrainSample sample = generationRegion.sample(sampleChunkX, sampleChunkZ);
                return sample.baseStateAt(pos.func_177958_n() - (sampleChunkX << 4), blockY, pos.func_177952_p() - (sampleChunkZ << 4), pos.func_177958_n(), pos.func_177952_p(), ChunkGeneratorModern.this.surfaceRules);
            }

            @Override
            public boolean isTargetChunk(BlockPos pos) {
                return pos.func_177958_n() >> 4 == chunkX && pos.func_177952_p() >> 4 == chunkZ;
            }

            @Override
            public void setState(BlockPos pos, IBlockState state) {
                ChunkGeneratorModern.this.setDirect(chunk, pos.func_177958_n() & 0xF, pos.func_177956_o(), pos.func_177952_p() & 0xF, state);
            }

            @Override
            public void markFluidUpdate(BlockPos pos) {
                fluidUpdates.add(FFDHeightHooks.packLocalBlockChange(pos.func_177958_n() & 0xF, pos.func_177956_o(), pos.func_177952_p() & 0xF));
            }
        });
    }

    private NeighborAwareCaveAccess caveBiomeAccess(final Chunk chunk, final int chunkX, final int chunkZ, FFDVerticalBiomeData verticalBiomes, final List<Integer> fluidUpdates, final int[] oceanFloorY, final GenerationRegion generationRegion, final Set<Integer> generatedGlowLichen) {
        final HashMap decorationOverlay = new HashMap();
        final HashMap neighborStateCache = new HashMap();
        HashMap<Long, FFDVerticalBiomeData> verticalBiomeCache = new HashMap<Long, FFDVerticalBiomeData>();
        verticalBiomeCache.put(ChunkGeneratorModern.chunkKey(chunkX, chunkZ), verticalBiomes);
        final LongFunction<FFDVerticalBiomeData> biomesAt = key -> verticalBiomeCache.computeIfAbsent(key, location -> this.verticalBiomeSampler.sampleChunk(location.intValue(), (int)(location >> 32)));
        final FFDVerticalBiomeZoomer.Source verticalBiomeSource = (quartX, quartY, quartZ) -> {
            int sampleChunkX = Math.floorDiv(quartX, 4);
            int sampleChunkZ = Math.floorDiv(quartZ, 4);
            FFDVerticalBiomeData data = (FFDVerticalBiomeData)biomesAt.apply(ChunkGeneratorModern.chunkKey(sampleChunkX, sampleChunkZ));
            return data.get(quartX * 4, quartY * 4, quartZ * 4);
        };
        return new NeighborAwareCaveAccess(){
            private boolean postCarverNeighbors = true;
            private int lastSampleChunkX = Integer.MIN_VALUE;
            private int lastSampleChunkZ = Integer.MIN_VALUE;
            private TerrainSample lastSample;

            @Override
            public void setPostCarverNeighbors(boolean enabled) {
                this.postCarverNeighbors = enabled;
            }

            @Override
            public IBlockState getState(int blockX, int blockY, int blockZ) {
                if (blockY < -64 || blockY >= 320) {
                    return Blocks.field_150350_a.func_176223_P();
                }
                IBlockState overlayState = (IBlockState)decorationOverlay.get(ChunkGeneratorModern.blockKey(blockX, blockY, blockZ));
                if (overlayState != null) {
                    return overlayState;
                }
                if (this.isTargetChunk(blockX, blockZ)) {
                    return ChunkGeneratorModern.getDirect(chunk, blockX & 0xF, blockY, blockZ & 0xF);
                }
                int sampleChunkX = blockX >> 4;
                int sampleChunkZ = blockZ >> 4;
                TerrainSample sample = this.sampleAt(sampleChunkX, sampleChunkZ);
                int localX = blockX - (sampleChunkX << 4);
                int localZ = blockZ - (sampleChunkZ << 4);
                if (this.postCarverNeighbors) {
                    return sample.postCarverStateAt(localX, blockY, localZ, blockX, blockZ, ChunkGeneratorModern.this.surfaceRules);
                }
                long key = ChunkGeneratorModern.blockKey(blockX, blockY, blockZ);
                IBlockState cachedState = (IBlockState)neighborStateCache.get(key);
                if (cachedState != null) {
                    return cachedState;
                }
                IBlockState state = sample.baseStateAt(localX, blockY, localZ, blockX, blockZ, ChunkGeneratorModern.this.surfaceRules);
                neighborStateCache.put(key, state);
                return state;
            }

            @Override
            public IBlockState getPlanningState(int blockX, int blockY, int blockZ) {
                if (blockY < -64 || blockY >= 320) {
                    return Blocks.field_150350_a.func_176223_P();
                }
                int sampleChunkX = blockX >> 4;
                int sampleChunkZ = blockZ >> 4;
                TerrainSample sample = this.sampleAt(sampleChunkX, sampleChunkZ);
                return sample.postCarverStateAt(blockX - (sampleChunkX << 4), blockY, blockZ - (sampleChunkZ << 4), blockX, blockZ, ChunkGeneratorModern.this.surfaceRules);
            }

            @Override
            public BlockFaceShape getFaceShape(int blockX, int blockY, int blockZ, EnumFacing face) {
                BlockPos pos = new BlockPos(blockX, blockY, blockZ);
                return this.getState(blockX, blockY, blockZ).func_193401_d((IBlockAccess)ChunkGeneratorModern.this.world, pos, face);
            }

            @Override
            public boolean isTargetChunk(int blockX, int blockZ) {
                return blockX >> 4 == chunkX && blockZ >> 4 == chunkZ;
            }

            @Override
            public FFDVerticalBiome getBiome(int blockX, int blockY, int blockZ) {
                return FFDVerticalBiomeZoomer.getBiome(ChunkGeneratorModern.this.biomeZoomSeed, blockX, blockY, blockZ, verticalBiomeSource);
            }

            @Override
            public boolean containsPlanningBiome(int sourceChunkX, int sourceChunkZ, FFDVerticalBiome biome) {
                return ((FFDVerticalBiomeData)biomesAt.apply(ChunkGeneratorModern.chunkKey(sourceChunkX, sourceChunkZ))).contains(biome);
            }

            @Override
            public void setState(int blockX, int blockY, int blockZ, IBlockState state) {
                if (blockY < -64 || blockY >= 320) {
                    return;
                }
                decorationOverlay.put(ChunkGeneratorModern.blockKey(blockX, blockY, blockZ), state);
                if (this.isTargetChunk(blockX, blockZ)) {
                    int packed = FFDHeightHooks.packLocalBlockChange(blockX & 0xF, blockY, blockZ & 0xF);
                    if (BlockGlowLichen.isGlowLichen(state)) {
                        generatedGlowLichen.add(packed);
                    } else {
                        generatedGlowLichen.remove(packed);
                    }
                    ChunkGeneratorModern.this.setDirect(chunk, blockX & 0xF, blockY, blockZ & 0xF, state);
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
                if (this.isTargetChunk(blockX, blockZ)) {
                    return oceanFloorY[(blockZ & 0xF) * 16 + (blockX & 0xF)];
                }
                long key = ChunkGeneratorModern.chunkKey(blockX, blockZ);
                Integer height = (Integer)ChunkGeneratorModern.this.preliminaryHeights.get(key);
                if (height == null) {
                    height = ChunkGeneratorModern.this.worldgenData.preliminarySurfaceLevel(blockX, blockZ);
                    ChunkGeneratorModern.this.preliminaryHeights.put(key, height);
                }
                return height;
            }

            @Override
            public int getPlanningOceanFloorY(int blockX, int blockZ) {
                int sampleChunkX = blockX >> 4;
                int sampleChunkZ = blockZ >> 4;
                TerrainSample sample = this.sampleAt(sampleChunkX, sampleChunkZ);
                return sample.surfaceY(blockX - (sampleChunkX << 4), blockZ - (sampleChunkZ << 4), ChunkGeneratorModern.this.surfaceRules);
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
        boolean profile = FFDWorldgenProfiler.ENABLED;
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
            FFDWorldgenProfiler.recordCaveSurface(buildNanos, stateNanos * 16L, patchNanos * 16L, biomeNanos * 16L, fallbackNanos * 16L, candidateCount, baseCount, biomeQueries, fallbackQueries, writes);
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
            if (neighborState == null || !ChunkGeneratorModern.isCaveOpening(neighborState)) continue;
            int targetX = xAxis ? targetEdge : edgeOffset;
            int targetZ = xAxis ? edgeOffset : targetEdge;
            candidates.set(ChunkGeneratorModern.caveSurfaceIndex(targetX, blockY, targetZ));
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

    private void validateGeneratedGlowLichen(WorldGenVerticalCaveBiomes.Access access, Set<Integer> generatedGlowLichen, int chunkX, int chunkZ) {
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
                if (support.isSideSolid((IBlockAccess)this.world, supportPos, supportFace = face.func_176734_d()) || access.getFaceShape(supportX, supportY, supportZ, supportFace) == BlockFaceShape.SOLID) continue;
                validMask &= ~BlockGlowLichen.faceBit(face);
            }
            if (validMask == oldMask) continue;
            boolean waterlogged = BlockGlowLichen.isWaterlogged(state);
            access.setState(blockX, blockY, blockZ, BlockGlowLichen.stateFor(validMask, waterlogged));
            if (!waterlogged || validMask != 0) continue;
            access.markFluidUpdate(blockX, blockY, blockZ);
        }
    }

    private void clearLegacyBedrockLayer(Chunk chunk, ModernNoiseChunk densitySampler, FFDModernAquifer aquifer, FFDStructureBeard structureBeard, int startX, int startZ, @Nullable List<Integer> fluidUpdates) {
        for (int localX = 0; localX < 16; ++localX) {
            for (int localZ = 0; localZ < 16; ++localZ) {
                for (int blockY = 0; blockY < 5; ++blockY) {
                    BlockPos pos = new BlockPos(startX + localX, blockY, startZ + localZ);
                    if (chunk.func_177435_g(pos).func_177230_c() != Blocks.field_150357_h) continue;
                    double density = densitySampler.sample(localX, blockY, localZ) + (double)structureBeard.sample(pos.func_177958_n(), blockY, pos.func_177952_p());
                    IBlockState substance = aquifer.computeSubstance(pos.func_177958_n(), blockY, pos.func_177952_p(), density);
                    IBlockState replacement = substance == null ? this.surfaceRules.stoneStateAt(pos.func_177958_n(), blockY, pos.func_177952_p()) : substance;
                    this.setDirect(chunk, localX, blockY, localZ, replacement);
                    if (fluidUpdates == null || !aquifer.shouldScheduleFluidUpdate() || !ChunkGeneratorModern.isFluid(replacement)) continue;
                    fluidUpdates.add(FFDHeightHooks.packLocalBlockChange(localX, blockY, localZ));
                }
            }
        }
    }

    private List<Integer> clearLegacyBedrockAfterPopulate(Chunk chunk, int chunkX, int chunkZ) {
        ArrayList<Integer> fluidUpdates = new ArrayList<Integer>();
        int startX = chunkX << 4;
        int startZ = chunkZ << 4;
        if (!ChunkGeneratorModern.hasLegacyBedrock(chunk, startX, startZ)) {
            return fluidUpdates;
        }
        TerrainSample terrainSample = this.terrainSample(chunkX, chunkZ);
        ModernNoiseChunk densitySampler = terrainSample.densitySampler;
        FFDModernAquifer aquifer = terrainSample.aquifer;
        FFDStructureBeard structureBeard = FFDModernStructures.prepareTerrain(this.world, this, chunkX, chunkZ);
        this.clearLegacyBedrockLayer(chunk, densitySampler, aquifer, structureBeard, startX, startZ, fluidUpdates);
        chunk.func_76630_e();
        return fluidUpdates;
    }

    private void rememberFluidUpdates(int chunkX, int chunkZ, List<Integer> updates) {
        long key = ChunkGeneratorModern.chunkKey(chunkX, chunkZ);
        if (updates.isEmpty()) {
            this.pendingFluidUpdates.remove(key);
            return;
        }
        int[] packed = new int[updates.size()];
        for (int index = 0; index < packed.length; ++index) {
            packed[index] = updates.get(index);
        }
        this.pendingFluidUpdates.put(key, packed);
    }

    private void scheduleFluidUpdates(Chunk chunk, int chunkX, int chunkZ) {
        int[] updates = this.pendingFluidUpdates.remove(ChunkGeneratorModern.chunkKey(chunkX, chunkZ));
        if (updates == null) {
            return;
        }
        boolean changed = false;
        for (int packed : updates) {
            changed |= this.scheduleFluidUpdate(chunk, chunkX, chunkZ, packed);
        }
        if (changed) {
            chunk.func_76630_e();
        }
    }

    private void scheduleFluidUpdates(Chunk chunk, int chunkX, int chunkZ, List<Integer> updates) {
        boolean changed = false;
        for (int packed : updates) {
            changed |= this.scheduleFluidUpdate(chunk, chunkX, chunkZ, packed);
        }
        if (changed) {
            chunk.func_76630_e();
        }
    }

    private boolean scheduleFluidUpdate(Chunk chunk, int chunkX, int chunkZ, int packed) {
        int localX = packed >> 12 & 0xF;
        int localZ = packed >> 8 & 0xF;
        int blockY = FFDHeightHooks.unpackLocalBlockY(packed);
        BlockPos pos = new BlockPos((chunkX << 4) + localX, blockY, (chunkZ << 4) + localZ);
        IBlockState state = chunk.func_177435_g(pos);
        Block block = state.func_177230_c();
        if (block == Blocks.field_150355_j || block == Blocks.field_150353_l) {
            BlockDynamicLiquid flowing = block == Blocks.field_150355_j ? Blocks.field_150358_i : Blocks.field_150356_k;
            this.setDirect(chunk, localX, blockY, localZ, flowing.func_176223_P().func_177226_a((IProperty)BlockLiquid.field_176367_b, state.func_177229_b((IProperty)BlockLiquid.field_176367_b)));
            this.world.func_175684_a(pos, (Block)flowing, flowing.func_149738_a(this.world));
            return true;
        }
        if (block == Blocks.field_150358_i || block == Blocks.field_150356_k) {
            this.world.func_175684_a(pos, block, block.func_149738_a(this.world));
        } else if (WaterloggedBlockApi.isWaterlogged(state)) {
            this.world.func_175684_a(pos, block, 5);
        }
        return false;
    }

    private static long chunkKey(int chunkX, int chunkZ) {
        return (long)chunkX & 0xFFFFFFFFL | (long)chunkZ << 32;
    }

    private static long blockKey(int blockX, int blockY, int blockZ) {
        return ((long)blockX & 0x3FFFFFFL) << 38 | ((long)blockZ & 0x3FFFFFFL) << 12 | (long)blockY & 0xFFFL;
    }

    private static IBlockState getDirect(Chunk chunk, int localX, int blockY, int localZ) {
        int index = FFDHeightHooks.storageIndex(blockY, chunk.func_177412_p());
        ExtendedBlockStorage[] storage = chunk.func_76587_i();
        if (index < 0 || index >= storage.length) {
            return Blocks.field_150350_a.func_176223_P();
        }
        ExtendedBlockStorage section = storage[index];
        return section == Chunk.field_186036_a ? Blocks.field_150350_a.func_176223_P() : section.func_177485_a(localX, blockY & 0xF, localZ);
    }

    private static boolean hasLegacyBedrock(Chunk chunk, int startX, int startZ) {
        for (int localX = 0; localX < 16; ++localX) {
            for (int localZ = 0; localZ < 16; ++localZ) {
                for (int blockY = 0; blockY < 5; ++blockY) {
                    if (chunk.func_177435_g(new BlockPos(startX + localX, blockY, startZ + localZ)).func_177230_c() != Blocks.field_150357_h) continue;
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean isAir(IBlockState state) {
        return state == null || state.func_177230_c() == Blocks.field_150350_a;
    }

    private static void recomputeOceanFloor(Chunk chunk, int[] oceanFloorY) {
        for (int localX = 0; localX < 16; ++localX) {
            for (int localZ = 0; localZ < 16; ++localZ) {
                int found = -65;
                for (int blockY = 319; blockY >= -64; --blockY) {
                    if (!chunk.func_177435_g(new BlockPos(localX, blockY, localZ)).func_185904_a().func_76220_a()) continue;
                    found = blockY;
                    break;
                }
                oceanFloorY[localZ * 16 + localX] = found;
            }
        }
    }

    private static boolean isFluid(IBlockState state) {
        return state != null && ChunkGeneratorModern.isFluid(state.func_177230_c());
    }

    private static boolean isFluid(Block block) {
        return block == Blocks.field_150355_j || block == Blocks.field_150358_i || block == Blocks.field_150353_l || block == Blocks.field_150356_k;
    }

    private static int densityIndex(int localX, int blockY, int localZ) {
        return (localX * 16 + localZ) * 384 + blockY - -64;
    }

    private TerrainSample terrainSample(int chunkX, int chunkZ) {
        long key = ChunkGeneratorModern.chunkKey(chunkX, chunkZ);
        TerrainSample sample = this.terrainSamples.get(key);
        if (sample == null) {
            sample = this.remember(this.noiseContext.sample(chunkX, chunkZ));
        }
        return sample;
    }

    private TerrainSample remember(ModernNoiseChunk noise) {
        TerrainSample sample = new TerrainSample(this.worldgenData, noise, this.modernCarvers, noise.chunkX, noise.chunkZ);
        this.terrainSamples.put(ChunkGeneratorModern.chunkKey(noise.chunkX, noise.chunkZ), sample);
        return sample;
    }

    public Map<String, Long> generationStatistics() {
        Map<String, Long> result = this.scheduler.statistics();
        result.put("structureTerrainChunks", this.structureTerrainChunks);
        return result;
    }

    private void setDirect(Chunk chunk, int localX, int blockY, int localZ, IBlockState state) {
        int index = FFDHeightHooks.storageIndex(blockY, this.world);
        ExtendedBlockStorage[] storage = chunk.func_76587_i();
        if (index < 0 || index >= storage.length) {
            return;
        }
        ExtendedBlockStorage section = storage[index];
        if (section == Chunk.field_186036_a) {
            storage[index] = section = new ExtendedBlockStorage(blockY >> 4 << 4, this.world.field_73011_w.func_191066_m());
        }
        section.func_177484_a(localX, blockY & 0xF, localZ, state);
    }

    public void func_185931_b(int blockX, int blockZ) {
        this.modernIcebergs.generate(this.world, blockX, blockZ);
        try (FFDHeightHooks.WorldgenHeightScope ignored = FFDHeightHooks.enterLegacyWorldgenHeight();){
            super.func_185931_b(blockX, blockZ);
        }
        WorldGenModernBamboo.generate(this.world, blockX, blockZ);
        this.mountainBiomes.generate(this.world, blockX, blockZ);
        this.modernFossils.generateChunk(this.world, blockX, blockZ);
        Chunk chunk = this.world.func_72964_e(blockX, blockZ);
        List<Integer> restoredFluidUpdates = this.clearLegacyBedrockAfterPopulate(chunk, blockX, blockZ);
        this.scheduleFluidUpdates(chunk, blockX, blockZ);
        this.scheduleFluidUpdates(chunk, blockX, blockZ, restoredFluidUpdates);
        this.validateGeneratedVines(blockX, blockZ);
        MapGenFFDAncientCity.populate(this.world, blockX, blockZ);
        GlowLichenSupport.validatePopulatedRegion(this.world, blockX, blockZ);
    }

    private void validateGeneratedVines(int chunkX, int chunkZ) {
        int startX = (chunkX << 4) + 8;
        int startZ = (chunkZ << 4) + 8;
        if (!this.world.func_175707_a(new BlockPos(startX - 1, -64, startZ - 1), new BlockPos(startX + 16, -64, startZ + 16))) {
            return;
        }
        IdentityHashMap<Chunk, boolean[]> sectionsWithVines = new IdentityHashMap<Chunk, boolean[]>();
        for (int blockX = startX; blockX < startX + 16; ++blockX) {
            for (int blockZ = startZ; blockZ < startZ + 16; ++blockZ) {
                Chunk chunk = this.world.func_72964_e(blockX >> 4, blockZ >> 4);
                boolean[] scanSections = sectionsWithVines.computeIfAbsent(chunk, current -> {
                    boolean[] matches = new boolean[24];
                    ExtendedBlockStorage[] storage = current.func_76587_i();
                    for (int logical = 0; logical < matches.length; ++logical) {
                        int index = FFDHeightHooks.storageIndex(-64 + (logical << 4), this.world);
                        matches[logical] = index >= 0 && index < storage.length && ModernSectionContents.mayContain(storage[index], state -> state.func_177230_c() == Blocks.field_150395_bd);
                    }
                    return matches;
                });
                for (int blockY = 319; blockY >= -64; --blockY) {
                    BlockPos pos;
                    if (!scanSections[blockY - -64 >> 4]) {
                        blockY &= 0xFFFFFFF0;
                        continue;
                    }
                    IBlockState state = ChunkGeneratorModern.getDirect(chunk, blockX & 0xF, blockY, blockZ & 0xF);
                    if (state.func_177230_c() != Blocks.field_150395_bd || !FFDVerticalBiomeManager.isBiome(this.world, pos = new BlockPos(blockX, blockY, blockZ), FFDVerticalBiome.LUSH_CAVES)) continue;
                    IBlockState validState = state;
                    IBlockState above = this.world.func_180495_p(pos.func_177984_a());
                    for (EnumFacing face : EnumFacing.Plane.HORIZONTAL) {
                        if (!((Boolean)state.func_177229_b((IProperty)BlockVine.func_176267_a((EnumFacing)face))).booleanValue() || MapGenLushCaves.isClassicVineSupport((IBlockAccess)this.world, pos.func_177972_a(face), face.func_176734_d()) || above.func_177230_c() == Blocks.field_150395_bd && ((Boolean)above.func_177229_b((IProperty)BlockVine.func_176267_a((EnumFacing)face))).booleanValue()) continue;
                        validState = validState.func_177226_a((IProperty)BlockVine.func_176267_a((EnumFacing)face), (Comparable)Boolean.valueOf(false));
                    }
                    if (BlockVine.func_176268_d((IBlockState)validState) == 0) {
                        validState = Blocks.field_150350_a.func_176223_P();
                    }
                    if (validState == state) continue;
                    this.world.func_180501_a(pos, validState, 2);
                }
            }
        }
    }

    public boolean func_185933_a(Chunk chunk, int blockX, int blockZ) {
        return super.func_185933_a(chunk, blockX, blockZ);
    }

    @Nullable
    public BlockPos func_180513_a(World world, String structureName, BlockPos position, boolean findUnexplored) {
        return super.func_180513_a(world, structureName, position, findUnexplored);
    }

    public void func_180514_a(Chunk chunk, int blockX, int blockZ) {
        super.func_180514_a(chunk, blockX, blockZ);
    }

    public boolean func_193414_a(World world, String structureName, BlockPos pos) {
        return super.func_193414_a(world, structureName, pos);
    }

    private static final class TerrainSample {
        private final ModernNoiseChunk densitySampler;
        private final FFDModernAquifer aquifer;
        private final WorldGenModernCarvers modernCarvers;
        private final int chunkX;
        private final int chunkZ;
        private final int[] surfaceHeights = new int[256];
        private final int[] surfaceLowerBounds = new int[256];
        private final int[] surfaceUpperBounds = new int[256];
        private WorldGenModernCarvers.CarvingMask carvingMask;

        private TerrainSample(FFDModernWorldgenData data, ModernNoiseChunk noise, WorldGenModernCarvers modernCarvers, int chunkX, int chunkZ) {
            this.densitySampler = noise;
            this.aquifer = new FFDModernAquifer(data, chunkX, chunkZ);
            this.modernCarvers = modernCarvers;
            this.chunkX = chunkX;
            this.chunkZ = chunkZ;
            Arrays.fill(this.surfaceHeights, Integer.MIN_VALUE);
            Arrays.fill(this.surfaceLowerBounds, -65);
            Arrays.fill(this.surfaceUpperBounds, 319);
        }

        private IBlockState baseStateAt(int localX, int blockY, int localZ, int worldX, int worldZ, FFDModernSurfaceRules surfaceRules) {
            return this.baseStateForDensity(worldX, blockY, worldZ, this.densitySampler.sample(localX, blockY, localZ), surfaceRules);
        }

        private IBlockState baseStateForDensity(int worldX, int blockY, int worldZ, double density, FFDModernSurfaceRules surfaceRules) {
            IBlockState substance = this.aquifer.computeSubstance(worldX, blockY, worldZ, density);
            return substance == null ? surfaceRules.stoneStateAt(worldX, blockY, worldZ) : substance;
        }

        private IBlockState postCarverStateAt(int localX, int blockY, int localZ, int worldX, int worldZ, FFDModernSurfaceRules surfaceRules) {
            IBlockState carved = this.carvedStateAt(localX, blockY, localZ, worldX, worldZ, surfaceRules);
            if (carved != null) {
                return carved;
            }
            return this.baseStateAt(localX, blockY, localZ, worldX, worldZ, surfaceRules);
        }

        @Nullable
        private IBlockState carvedStateAt(int localX, int blockY, int localZ, int worldX, int worldZ, FFDModernSurfaceRules surfaceRules) {
            if (!this.carvingMask().contains(localX, blockY, localZ) || blockY > this.surfaceY(localX, localZ, surfaceRules) - 4) {
                return null;
            }
            return this.aquifer.computeSubstance(worldX, blockY, worldZ, 0.0);
        }

        private int surfaceY(int localX, int localZ, FFDModernSurfaceRules surfaceRules) {
            int index = (localZ & 0xF) * 16 + (localX & 0xF);
            int cached = this.surfaceHeights[index];
            if (cached != Integer.MIN_VALUE) {
                return cached;
            }
            int worldX = (this.chunkX << 4) + (localX & 0xF);
            int worldZ = (this.chunkZ << 4) + (localZ & 0xF);
            int found = -65;
            ModernNoiseChunk.Column column = this.densitySampler.column(localX & 0xF, localZ & 0xF);
            for (int blockY = 319; blockY >= -64; --blockY) {
                if (!this.baseStateForDensity(worldX, blockY, worldZ, column.sample(blockY), surfaceRules).func_185904_a().func_76220_a()) continue;
                found = blockY;
                break;
            }
            this.surfaceHeights[index] = found;
            return found;
        }

        private boolean isBelowSurface(int localX, int blockY, int localZ, FFDModernSurfaceRules surfaceRules) {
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
            ModernNoiseChunk.Column column = this.densitySampler.column(localX & 0xF, localZ & 0xF);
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
        private final Map<Long, TerrainSample> local = new HashMap<Long, TerrainSample>();

        private GenerationRegion() {
        }

        private TerrainSample sample(int chunkX, int chunkZ) {
            long key = ChunkGeneratorModern.chunkKey(chunkX, chunkZ);
            TerrainSample sample = this.local.get(key);
            if (sample == null) {
                sample = ChunkGeneratorModern.this.terrainSample(chunkX, chunkZ);
                this.local.put(key, sample);
            }
            return sample;
        }
    }

    private static interface NeighborAwareCaveAccess
    extends WorldGenVerticalCaveBiomes.Access {
        public void setPostCarverNeighbors(boolean var1);
    }
}

