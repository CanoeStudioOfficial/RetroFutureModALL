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
 */
package xy177.farmersfuturedelight.common.world;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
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
import xy177.farmersfuturedelight.common.world.terrain.FFDBiomeTerrainBridge;
import xy177.farmersfuturedelight.common.world.terrain.FFDDensityFunction;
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

public final class ChunkGeneratorExtended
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
    private final DensityGridCache densityGridCache;
    private final FFDModernSurfaceRules surfaceRules;
    private final FFDVerticalBiomeSampler verticalBiomeSampler;
    private final long biomeZoomSeed;
    private final double[] densityScratch = new double[98304];
    private final RegionGenerationCache regionGenerationCache = new RegionGenerationCache();
    private final SurfaceHeightCache surfaceHeightCache = new SurfaceHeightCache();
    private final Map<Long, int[]> pendingFluidUpdates = new HashMap<Long, int[]>();
    private Biome[] biomes;

    public ChunkGeneratorExtended(World world, long seed, boolean mapFeaturesEnabled, String generatorOptions) {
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
        FFDModernBiomeResolver resolver = biomeProvider != null ? biomeProvider.resolver() : new FFDModernBiomeResolver(this.worldgenData, seed);
        this.terrainBridge = new FFDBiomeTerrainBridge(resolver);
        this.modernIcebergs = new WorldGenModernIcebergs(seed, resolver);
        this.densityGridCache = new DensityGridCache(this.worldgenData.finalDensityComponents());
        this.modernOreVeins = new WorldGenModernOreVeins(this.worldgenData, this.modernStones);
        this.modernFossils = new WorldGenModernFossils(seed, this.modernStones);
        this.verticalBiomeSampler = new FFDVerticalBiomeSampler(this.worldgenData);
        this.biomeZoomSeed = FFDVerticalBiomeZoomer.obfuscateSeed(seed);
        this.surfaceRules = new FFDModernSurfaceRules(world, this.worldgenData, this.verticalBiomeSampler, this.modernStones);
        FFDStructureHooks.installModernGenerators((ChunkGeneratorOverworld)this, world, this);
        world.func_181544_b(63);
    }

    @Override
    public int estimateModernSurfaceHeight(int x, int z) {
        return this.worldgenData.preliminarySurfaceLevel(x, z);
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
        GenerationRegion region = new GenerationRegion(this.regionGenerationCache, this.worldgenData, this.densityGridCache, this.modernCarvers);
        TerrainSample sample = region.sample(blockX >> 4, blockZ >> 4);
        DensitySampler densitySampler = sample.densitySampler;
        densitySampler.getClass();
        DensitySampler.Column column = densitySampler.new DensitySampler.Column(blockX & 0xF, blockZ & 0xF);
        IBlockState[] states = new IBlockState[384];
        for (int offset = 0; offset < states.length; ++offset) {
            int height = -64 + offset;
            states[offset] = sample.baseStateForDensity(blockX, height, blockZ, column.sample(height), this.surfaceRules);
        }
        return states;
    }

    private int structureHeight(int blockX, int blockZ, FFDStructureBeard beard, boolean solid) {
        GenerationRegion region = new GenerationRegion(this.regionGenerationCache, this.worldgenData, this.densityGridCache, this.modernCarvers);
        TerrainSample sample = region.sample(blockX >> 4, blockZ >> 4);
        DensitySampler densitySampler = sample.densitySampler;
        densitySampler.getClass();
        DensitySampler.Column column = densitySampler.new DensitySampler.Column(blockX & 0xF, blockZ & 0xF);
        for (int height = 319; height >= -64; --height) {
            Material material = sample.baseStateForDensity(blockX, height, blockZ, column.sample(height) + (double)beard.sample(blockX, height, blockZ), this.surfaceRules).func_185904_a();
            if (!(solid ? material.func_76230_c() : material != Material.field_151579_a)) continue;
            return height + 1;
        }
        return -64;
    }

    public Chunk func_185932_a(int chunkX, int chunkZ) {
        long profileChunkStart;
        long profileStageStart = profileChunkStart = FFDWorldgenProfiler.ENABLED ? System.nanoTime() : 0L;
        long[] profileStages = FFDWorldgenProfiler.ENABLED ? new long[12] : null;
        final Chunk chunk = new Chunk(this.world, chunkX, chunkZ);
        ExtendedChunkBuffer baseTerrain = new ExtendedChunkBuffer(this.world);
        GenerationRegion generationRegion = new GenerationRegion(this.regionGenerationCache, this.worldgenData, this.densityGridCache, this.modernCarvers);
        final TerrainSample terrainSample = generationRegion.sample(chunkX, chunkZ);
        final FFDModernAquifer aquifer = terrainSample.aquifer;
        final int startX = chunkX << 4;
        final int startZ = chunkZ << 4;
        DensitySampler densitySampler = terrainSample.densitySampler;
        densitySampler.fill(this.densityScratch);
        final FFDStructureBeard structureBeard = FFDModernStructures.prepareTerrain(this.world, this, chunkX, chunkZ);
        if (FFDWorldgenProfiler.ENABLED) {
            profileStages[0] = System.nanoTime() - profileStageStart;
            profileStageStart = System.nanoTime();
        }
        WorldGenModernOreVeins.Sampler oreVeinSampler = this.modernOreVeins.sampler(startX, startZ);
        final ArrayList<Integer> fluidUpdates = new ArrayList<Integer>();
        final int[] oceanFloorY = new int[256];
        Arrays.fill(oceanFloorY, -65);
        for (int localX = 0; localX < 16; ++localX) {
            int worldX = startX + localX;
            for (int localZ = 0; localZ < 16; ++localZ) {
                int worldZ = startZ + localZ;
                for (int y = -64; y < 320; ++y) {
                    double density = this.densityScratch[ChunkGeneratorExtended.densityIndex(localX, y, localZ)] + (double)structureBeard.sample(worldX, y, worldZ);
                    IBlockState substance = aquifer.computeSubstance(worldX, y, worldZ, density);
                    IBlockState state = substance;
                    if (state == null) {
                        state = oreVeinSampler.stateAt(worldX, y, worldZ);
                    }
                    if (state == null) {
                        IBlockState iBlockState = state = y < 0 ? this.surfaceRules.stoneStateAt(worldX, y, worldZ) : STONE;
                    }
                    if (state.func_185904_a().func_76220_a()) {
                        oceanFloorY[localZ * 16 + localX] = y;
                    }
                    if (aquifer.shouldScheduleFluidUpdate() && ChunkGeneratorExtended.isFluid(state)) {
                        fluidUpdates.add(FFDHeightHooks.packLocalBlockChange(localX, y, localZ));
                    }
                    if (ChunkGeneratorExtended.isAir(state)) continue;
                    baseTerrain.set(localX, y, localZ, state);
                }
            }
        }
        if (structureBeard.isEmpty()) {
            terrainSample.rememberSurfaceHeights(oceanFloorY);
        }
        if (FFDWorldgenProfiler.ENABLED) {
            profileStages[1] = System.nanoTime() - profileStageStart;
            profileStageStart = System.nanoTime();
        }
        this.biomes = this.world.func_72959_q().func_76933_b(this.biomes, startX, startZ, 16, 16);
        baseTerrain.commitTo(chunk);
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
            public IBlockState getState(int localX, int y, int localZ) {
                return chunk.func_177435_g(new BlockPos(startX + localX, y, startZ + localZ));
            }

            @Override
            public void setState(int localX, int y, int localZ, IBlockState state) {
                ChunkGeneratorExtended.this.setDirect(chunk, localX, y, localZ, state);
            }

            @Override
            public IBlockState carveState(int localX, int y, int localZ) {
                return aquifer.computeSubstance(startX + localX, y, startZ + localZ, 0.0);
            }

            @Override
            public boolean shouldScheduleFluidUpdate() {
                return aquifer.shouldScheduleFluidUpdate();
            }

            @Override
            public void scheduleFluidUpdate(int localX, int y, int localZ) {
                fluidUpdates.add(FFDHeightHooks.packLocalBlockChange(localX, y, localZ));
            }

            @Override
            public int surfaceY(int localX, int localZ) {
                return structureBeard.isEmpty() ? terrainSample.surfaceY(localX, localZ, ChunkGeneratorExtended.this.surfaceRules) : oceanFloorY[localZ * 16 + localX];
            }
        });
        if (FFDWorldgenProfiler.ENABLED) {
            profileStages[4] = System.nanoTime() - profileStageStart;
            profileStageStart = System.nanoTime();
        }
        ChunkGeneratorExtended.recomputeOceanFloor(chunk, oceanFloorY);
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
        FFDVerticalBiomeManager.put(this.world, chunkX, chunkZ, verticalBiomes);
        this.rememberFluidUpdates(chunkX, chunkZ, fluidUpdates);
        byte[] biomeIds = chunk.func_76605_m();
        for (int i = 0; i < biomeIds.length; ++i) {
            biomeIds[i] = (byte)Biome.func_185362_a((Biome)this.biomes[i]);
        }
        long profileStructureStart = FFDWorldgenProfiler.ENABLED ? System.nanoTime() : 0L;
        super.func_180514_a(chunk, chunkX, chunkZ);
        long profileStructureNanos = FFDWorldgenProfiler.ENABLED ? System.nanoTime() - profileStructureStart : 0L;
        long profileSkylightStart = FFDWorldgenProfiler.ENABLED ? System.nanoTime() : 0L;
        chunk.func_76603_b();
        if (FFDWorldgenProfiler.ENABLED) {
            long profileSkylightNanos = System.nanoTime() - profileSkylightStart;
            profileStages[11] = System.nanoTime() - profileStageStart;
            FFDWorldgenProfiler.record(System.nanoTime() - profileChunkStart, profileStages, profileStructureNanos, profileSkylightNanos);
        }
        return chunk;
    }

    private void generateModernOres(final Chunk chunk, final int chunkX, final int chunkZ, final GenerationRegion generationRegion) {
        final int startX = chunkX << 4;
        final int startZ = chunkZ << 4;
        this.modernOres.generateChunk(chunkX, chunkZ, new WorldGenModernOres.Access(){

            @Override
            public IBlockState getState(int x, int y, int z) {
                if (y < -64 || y >= 320) {
                    return Blocks.field_150350_a.func_176223_P();
                }
                if (x >> 4 == chunkX && z >> 4 == chunkZ) {
                    return chunk.func_177435_g(new BlockPos(x, y, z));
                }
                int sampleChunkX = x >> 4;
                int sampleChunkZ = z >> 4;
                TerrainSample sample = generationRegion.sample(sampleChunkX, sampleChunkZ);
                return sample.baseStateAt(x - (sampleChunkX << 4), y, z - (sampleChunkZ << 4), x, z, ChunkGeneratorExtended.this.surfaceRules);
            }

            @Override
            public void setState(int x, int y, int z, IBlockState state) {
                ChunkGeneratorExtended.this.setDirect(chunk, x & 0xF, y, z & 0xF, state);
            }

            @Override
            public Biome getBiome(int x, int z) {
                if (x >= startX && x < startX + 16 && z >= startZ && z < startZ + 16) {
                    return ChunkGeneratorExtended.this.biomes[(z - startZ) * 16 + x - startX];
                }
                return ChunkGeneratorExtended.this.world.func_72959_q().func_180631_a(new BlockPos(x, 0, z));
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
            public IBlockState getState(int x, int y, int z) {
                if (y < -64 || y >= 320) {
                    return Blocks.field_150350_a.func_176223_P();
                }
                if (x >> 4 == chunkX && z >> 4 == chunkZ) {
                    return chunk.func_177435_g(new BlockPos(x, y, z));
                }
                int sampleChunkX = x >> 4;
                int sampleChunkZ = z >> 4;
                TerrainSample sample = generationRegion.sample(sampleChunkX, sampleChunkZ);
                return sample.baseStateAt(x - (sampleChunkX << 4), y, z - (sampleChunkZ << 4), x, z, ChunkGeneratorExtended.this.surfaceRules);
            }

            @Override
            public void setState(int x, int y, int z, IBlockState state) {
                ChunkGeneratorExtended.this.setDirect(chunk, x & 0xF, y, z & 0xF, state);
            }

            @Override
            public int surfaceY(int x, int z) {
                int sampleChunkX = x >> 4;
                int sampleChunkZ = z >> 4;
                TerrainSample sample = generationRegion.sample(sampleChunkX, sampleChunkZ);
                return sample.surfaceY(x - (sampleChunkX << 4), z - (sampleChunkZ << 4), ChunkGeneratorExtended.this.surfaceRules);
            }

            @Override
            public boolean isBelowSurface(int x, int y, int z) {
                int sampleChunkX = x >> 4;
                int sampleChunkZ = z >> 4;
                TerrainSample sample = generationRegion.sample(sampleChunkX, sampleChunkZ);
                return sample.isBelowSurface(x & 0xF, y, z & 0xF, ChunkGeneratorExtended.this.surfaceRules);
            }

            @Override
            public BlockFaceShape getFaceShape(int x, int y, int z, EnumFacing face) {
                BlockPos pos = new BlockPos(x, y, z);
                return this.getState(x, y, z).func_193401_d((IBlockAccess)ChunkGeneratorExtended.this.world, pos, face);
            }
        });
    }

    private void generateAmethystGeodes(final Chunk chunk, final int chunkX, final int chunkZ, final List<Integer> fluidUpdates, final GenerationRegion generationRegion) {
        this.amethystGeodes.generateChunk(chunkX, chunkZ, new WorldGenAmethystGeodes.Access(){

            @Override
            public IBlockState getState(BlockPos pos) {
                int y = pos.func_177956_o();
                if (y < -64 || y >= 320) {
                    return Blocks.field_150350_a.func_176223_P();
                }
                if (this.isTargetChunk(pos)) {
                    return chunk.func_177435_g(pos);
                }
                int sampleChunkX = pos.func_177958_n() >> 4;
                int sampleChunkZ = pos.func_177952_p() >> 4;
                TerrainSample sample = generationRegion.sample(sampleChunkX, sampleChunkZ);
                return sample.baseStateAt(pos.func_177958_n() - (sampleChunkX << 4), y, pos.func_177952_p() - (sampleChunkZ << 4), pos.func_177958_n(), pos.func_177952_p(), ChunkGeneratorExtended.this.surfaceRules);
            }

            @Override
            public boolean isTargetChunk(BlockPos pos) {
                return pos.func_177958_n() >> 4 == chunkX && pos.func_177952_p() >> 4 == chunkZ;
            }

            @Override
            public void setState(BlockPos pos, IBlockState state) {
                ChunkGeneratorExtended.this.setDirect(chunk, pos.func_177958_n() & 0xF, pos.func_177956_o(), pos.func_177952_p() & 0xF, state);
            }

            @Override
            public void markFluidUpdate(BlockPos pos) {
                fluidUpdates.add(FFDHeightHooks.packLocalBlockChange(pos.func_177958_n() & 0xF, pos.func_177956_o(), pos.func_177952_p() & 0xF));
            }
        });
    }

    private NeighborAwareCaveAccess caveBiomeAccess(final Chunk chunk, final int chunkX, final int chunkZ, FFDVerticalBiomeData verticalBiomes, final List<Integer> fluidUpdates, final int[] oceanFloorY, final GenerationRegion generationRegion, final Set<Integer> generatedGlowLichen) {
        final HashMap decorationOverlay = new HashMap();
        HashMap<Long, FFDVerticalBiomeData> verticalBiomeCache = new HashMap<Long, FFDVerticalBiomeData>();
        verticalBiomeCache.put(ChunkGeneratorExtended.chunkKey(chunkX, chunkZ), verticalBiomes);
        final LongFunction<FFDVerticalBiomeData> biomesAt = key -> verticalBiomeCache.computeIfAbsent(key, location -> this.verticalBiomeSampler.sampleChunk(location.intValue(), (int)(location >> 32)));
        final FFDVerticalBiomeZoomer.Source verticalBiomeSource = (quartX, quartY, quartZ) -> {
            int sampleChunkX = Math.floorDiv(quartX, 4);
            int sampleChunkZ = Math.floorDiv(quartZ, 4);
            FFDVerticalBiomeData data = (FFDVerticalBiomeData)biomesAt.apply(ChunkGeneratorExtended.chunkKey(sampleChunkX, sampleChunkZ));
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
            public IBlockState getState(int x, int y, int z) {
                if (y < -64 || y >= 320) {
                    return Blocks.field_150350_a.func_176223_P();
                }
                IBlockState overlayState = (IBlockState)decorationOverlay.get(ChunkGeneratorExtended.blockKey(x, y, z));
                if (overlayState != null) {
                    return overlayState;
                }
                if (this.isTargetChunk(x, z)) {
                    return ChunkGeneratorExtended.getDirect(chunk, x & 0xF, y, z & 0xF);
                }
                int sampleChunkX = x >> 4;
                int sampleChunkZ = z >> 4;
                TerrainSample sample = this.sampleAt(sampleChunkX, sampleChunkZ);
                int localX = x - (sampleChunkX << 4);
                int localZ = z - (sampleChunkZ << 4);
                return this.postCarverNeighbors ? sample.postCarverStateAt(localX, y, localZ, x, z, ChunkGeneratorExtended.this.surfaceRules) : sample.baseStateAt(localX, y, localZ, x, z, ChunkGeneratorExtended.this.surfaceRules);
            }

            @Override
            public IBlockState getPlanningState(int x, int y, int z) {
                if (y < -64 || y >= 320) {
                    return Blocks.field_150350_a.func_176223_P();
                }
                int sampleChunkX = x >> 4;
                int sampleChunkZ = z >> 4;
                TerrainSample sample = this.sampleAt(sampleChunkX, sampleChunkZ);
                return sample.postCarverStateAt(x - (sampleChunkX << 4), y, z - (sampleChunkZ << 4), x, z, ChunkGeneratorExtended.this.surfaceRules);
            }

            @Override
            public BlockFaceShape getFaceShape(int x, int y, int z, EnumFacing face) {
                BlockPos pos = new BlockPos(x, y, z);
                return this.getState(x, y, z).func_193401_d((IBlockAccess)ChunkGeneratorExtended.this.world, pos, face);
            }

            @Override
            public boolean isTargetChunk(int x, int z) {
                return x >> 4 == chunkX && z >> 4 == chunkZ;
            }

            @Override
            public FFDVerticalBiome getBiome(int x, int y, int z) {
                return FFDVerticalBiomeZoomer.getBiome(ChunkGeneratorExtended.this.biomeZoomSeed, x, y, z, verticalBiomeSource);
            }

            @Override
            public boolean containsPlanningBiome(int sourceChunkX, int sourceChunkZ, FFDVerticalBiome biome) {
                return ((FFDVerticalBiomeData)biomesAt.apply(ChunkGeneratorExtended.chunkKey(sourceChunkX, sourceChunkZ))).contains(biome);
            }

            @Override
            public void setState(int x, int y, int z, IBlockState state) {
                if (y < -64 || y >= 320) {
                    return;
                }
                decorationOverlay.put(ChunkGeneratorExtended.blockKey(x, y, z), state);
                if (this.isTargetChunk(x, z)) {
                    int packed = FFDHeightHooks.packLocalBlockChange(x & 0xF, y, z & 0xF);
                    if (BlockGlowLichen.isGlowLichen(state)) {
                        generatedGlowLichen.add(packed);
                    } else {
                        generatedGlowLichen.remove(packed);
                    }
                    ChunkGeneratorExtended.this.setDirect(chunk, x & 0xF, y, z & 0xF, state);
                }
            }

            @Override
            public void markFluidUpdate(int x, int y, int z) {
                if (this.isTargetChunk(x, z)) {
                    fluidUpdates.add(FFDHeightHooks.packLocalBlockChange(x & 0xF, y, z & 0xF));
                }
            }

            @Override
            public int getOceanFloorY(int x, int z) {
                if (this.isTargetChunk(x, z)) {
                    return oceanFloorY[(z & 0xF) * 16 + (x & 0xF)];
                }
                return ChunkGeneratorExtended.this.surfaceHeightCache.getOrCompute(ChunkGeneratorExtended.this.worldgenData, x, z);
            }

            @Override
            public int getPlanningOceanFloorY(int x, int z) {
                int sampleChunkX = x >> 4;
                int sampleChunkZ = z >> 4;
                TerrainSample sample = this.sampleAt(sampleChunkX, sampleChunkZ);
                return sample.surfaceY(x - (sampleChunkX << 4), z - (sampleChunkZ << 4), ChunkGeneratorExtended.this.surfaceRules);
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
            int y = WorldGenModernCarvers.blockYAt(carvedIndex);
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
            if (y > -64 && !carvedPositions.get(carvedIndex - 256)) {
                int floor = carvedIndex - 256;
                candidates.set(floor);
                floors.set(floor);
            }
            if (y < 319 && !carvedPositions.get(carvedIndex + 256)) {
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
            int y = (index >> 8) + -64;
            int x = startX + localX;
            int z = startZ + localZ;
            long operationStart = sampleTiming ? System.nanoTime() : 0L;
            IBlockState current = access.getState(x, y, z);
            if (!this.isCaveSurfaceBase(current, x, y, z)) {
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
                double patch = this.worldgenData.samplePatchNoise(x, y, z);
                if (sampleTiming) {
                    patchNanos += System.nanoTime() - operationStart;
                }
                IBlockState replacement = null;
                boolean bl = floor ? patch > -0.12 : (ceiling ? patch > -0.08 : (biomeReplacementPossible = patch > 0.3));
                if (biomeReplacementPossible) {
                    ++biomeQueries;
                    operationStart = sampleTiming ? System.nanoTime() : 0L;
                    FFDVerticalBiome biome = access.getBiome(x, y, z);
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
                if (replacement == null && y < 32 && tuff != null && patch > 0.3) {
                    replacement = tuff;
                }
                if (replacement == null && floor) {
                    ++fallbackQueries;
                    operationStart = sampleTiming ? System.nanoTime() : 0L;
                    double gravel = this.worldgenData.sampleGravelLayerNoise(x, y, z);
                    if (gravel > 0.62) {
                        replacement = Blocks.field_150351_n.func_176223_P();
                    } else if (this.worldgenData.sampleSurfaceSecondaryNoise(x, y, z) < -0.5) {
                        replacement = Blocks.field_150346_d.func_176223_P();
                    }
                    if (sampleTiming) {
                        fallbackNanos += System.nanoTime() - operationStart;
                    }
                }
                if (replacement != null && replacement.func_177230_c() != current.func_177230_c()) {
                    access.setState(x, y, z, replacement);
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
            int y;
            int edgeOffset = entry >> 9;
            int neighborLocalX = xAxis ? neighborEdge : edgeOffset;
            IBlockState neighborState = sample.carvedStateAt(neighborLocalX, y = (entry & 0x1FF) - 63, neighborLocalZ = xAxis ? edgeOffset : neighborEdge, worldX = xAxis ? neighborStartX : neighborStartX + edgeOffset, worldZ = xAxis ? neighborStartZ + edgeOffset : neighborStartZ, this.surfaceRules);
            if (neighborState == null || !ChunkGeneratorExtended.isCaveOpening(neighborState)) continue;
            int targetX = xAxis ? targetEdge : edgeOffset;
            int targetZ = xAxis ? edgeOffset : targetEdge;
            candidates.set(ChunkGeneratorExtended.caveSurfaceIndex(targetX, y, targetZ));
        }
    }

    private boolean isCaveSurfaceBase(IBlockState state, int x, int y, int z) {
        Block block = state.func_177230_c();
        return block == Blocks.field_150348_b || this.modernStones.isDeepBase(state) || block == this.surfaceRules.stoneStateAt(x, y, z).func_177230_c();
    }

    private static boolean isCaveOpening(IBlockState state) {
        return state.func_185904_a() == Material.field_151579_a || state.func_185904_a() == Material.field_151586_h || state.func_185904_a() == Material.field_151587_i;
    }

    @Nullable
    private IBlockState caveTuffState() {
        return this.modernStones.tuff();
    }

    private static int caveSurfaceIndex(int localX, int y, int localZ) {
        return ((y - -64) * 16 + localZ) * 16 + localX;
    }

    private void validateGeneratedGlowLichen(WorldGenVerticalCaveBiomes.Access access, Set<Integer> generatedGlowLichen, int chunkX, int chunkZ) {
        for (int packed : new ArrayList<Integer>(generatedGlowLichen)) {
            int oldMask;
            int z;
            int localX = packed >> 12 & 0xF;
            int localZ = packed >> 8 & 0xF;
            int x = (chunkX << 4) + localX;
            int y = FFDHeightHooks.unpackLocalBlockY(packed);
            IBlockState state = access.getState(x, y, z = (chunkZ << 4) + localZ);
            if (!BlockGlowLichen.isGlowLichen(state)) continue;
            int validMask = oldMask = BlockGlowLichen.getFaceMask(state);
            for (EnumFacing face : DIRECTIONS) {
                EnumFacing supportFace;
                if ((validMask & BlockGlowLichen.faceBit(face)) == 0) continue;
                int supportX = x + face.func_176730_m().func_177958_n();
                int supportY = y + face.func_176730_m().func_177956_o();
                int supportZ = z + face.func_176730_m().func_177952_p();
                BlockPos supportPos = new BlockPos(supportX, supportY, supportZ);
                IBlockState support = access.getState(supportX, supportY, supportZ);
                if (support.isSideSolid((IBlockAccess)this.world, supportPos, supportFace = face.func_176734_d()) || access.getFaceShape(supportX, supportY, supportZ, supportFace) == BlockFaceShape.SOLID) continue;
                validMask &= ~BlockGlowLichen.faceBit(face);
            }
            if (validMask == oldMask) continue;
            boolean waterlogged = BlockGlowLichen.isWaterlogged(state);
            access.setState(x, y, z, BlockGlowLichen.stateFor(validMask, waterlogged));
            if (!waterlogged || validMask != 0) continue;
            access.markFluidUpdate(x, y, z);
        }
    }

    private void clearLegacyBedrockLayer(Chunk chunk, DensitySampler densitySampler, FFDModernAquifer aquifer, FFDStructureBeard structureBeard, int startX, int startZ, @Nullable List<Integer> fluidUpdates) {
        for (int localX = 0; localX < 16; ++localX) {
            for (int localZ = 0; localZ < 16; ++localZ) {
                for (int y = 0; y < 5; ++y) {
                    BlockPos pos = new BlockPos(startX + localX, y, startZ + localZ);
                    if (chunk.func_177435_g(pos).func_177230_c() != Blocks.field_150357_h) continue;
                    double density = densitySampler.sample(localX, y, localZ) + (double)structureBeard.sample(pos.func_177958_n(), y, pos.func_177952_p());
                    IBlockState substance = aquifer.computeSubstance(pos.func_177958_n(), y, pos.func_177952_p(), density);
                    IBlockState replacement = substance == null ? this.surfaceRules.stoneStateAt(pos.func_177958_n(), y, pos.func_177952_p()) : substance;
                    this.setDirect(chunk, localX, y, localZ, replacement);
                    if (fluidUpdates == null || !aquifer.shouldScheduleFluidUpdate() || !ChunkGeneratorExtended.isFluid(replacement)) continue;
                    fluidUpdates.add(FFDHeightHooks.packLocalBlockChange(localX, y, localZ));
                }
            }
        }
    }

    private List<Integer> clearLegacyBedrockAfterPopulate(Chunk chunk, int chunkX, int chunkZ) {
        ArrayList<Integer> fluidUpdates = new ArrayList<Integer>();
        int startX = chunkX << 4;
        int startZ = chunkZ << 4;
        if (!ChunkGeneratorExtended.hasLegacyBedrock(chunk, startX, startZ)) {
            return fluidUpdates;
        }
        TerrainSample terrainSample = this.terrainSample(chunkX, chunkZ);
        DensitySampler densitySampler = terrainSample.densitySampler;
        FFDModernAquifer aquifer = terrainSample.aquifer;
        FFDStructureBeard structureBeard = FFDModernStructures.prepareTerrain(this.world, this, chunkX, chunkZ);
        this.clearLegacyBedrockLayer(chunk, densitySampler, aquifer, structureBeard, startX, startZ, fluidUpdates);
        chunk.func_76630_e();
        return fluidUpdates;
    }

    private void rememberFluidUpdates(int chunkX, int chunkZ, List<Integer> updates) {
        long key = ChunkGeneratorExtended.chunkKey(chunkX, chunkZ);
        if (updates.isEmpty()) {
            this.pendingFluidUpdates.remove(key);
            return;
        }
        int[] packed = new int[updates.size()];
        for (int i = 0; i < packed.length; ++i) {
            packed[i] = updates.get(i);
        }
        this.pendingFluidUpdates.put(key, packed);
    }

    private void scheduleFluidUpdates(Chunk chunk, int chunkX, int chunkZ) {
        int[] updates = this.pendingFluidUpdates.remove(ChunkGeneratorExtended.chunkKey(chunkX, chunkZ));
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
        int y = FFDHeightHooks.unpackLocalBlockY(packed);
        BlockPos pos = new BlockPos((chunkX << 4) + localX, y, (chunkZ << 4) + localZ);
        IBlockState state = chunk.func_177435_g(pos);
        Block block = state.func_177230_c();
        if (block == Blocks.field_150355_j || block == Blocks.field_150353_l) {
            BlockDynamicLiquid flowing = block == Blocks.field_150355_j ? Blocks.field_150358_i : Blocks.field_150356_k;
            this.setDirect(chunk, localX, y, localZ, flowing.func_176223_P().func_177226_a((IProperty)BlockLiquid.field_176367_b, state.func_177229_b((IProperty)BlockLiquid.field_176367_b)));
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

    private static long blockKey(int x, int y, int z) {
        return ((long)x & 0x3FFFFFFL) << 38 | ((long)z & 0x3FFFFFFL) << 12 | (long)y & 0xFFFL;
    }

    private static IBlockState getDirect(Chunk chunk, int localX, int y, int localZ) {
        int index = FFDHeightHooks.storageIndex(y, chunk.func_177412_p());
        ExtendedBlockStorage[] storage = chunk.func_76587_i();
        if (index < 0 || index >= storage.length) {
            return Blocks.field_150350_a.func_176223_P();
        }
        ExtendedBlockStorage section = storage[index];
        return section == Chunk.field_186036_a ? Blocks.field_150350_a.func_176223_P() : section.func_177485_a(localX, y & 0xF, localZ);
    }

    private static boolean hasLegacyBedrock(Chunk chunk, int startX, int startZ) {
        for (int localX = 0; localX < 16; ++localX) {
            for (int localZ = 0; localZ < 16; ++localZ) {
                for (int y = 0; y < 5; ++y) {
                    if (chunk.func_177435_g(new BlockPos(startX + localX, y, startZ + localZ)).func_177230_c() != Blocks.field_150357_h) continue;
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
                for (int y = 319; y >= -64; --y) {
                    if (!chunk.func_177435_g(new BlockPos(localX, y, localZ)).func_185904_a().func_76220_a()) continue;
                    found = y;
                    break;
                }
                oceanFloorY[localZ * 16 + localX] = found;
            }
        }
    }

    private static boolean isFluid(IBlockState state) {
        return state != null && ChunkGeneratorExtended.isFluid(state.func_177230_c());
    }

    private static boolean isFluid(Block block) {
        return block == Blocks.field_150355_j || block == Blocks.field_150358_i || block == Blocks.field_150353_l || block == Blocks.field_150356_k;
    }

    private static int densityIndex(int localX, int y, int localZ) {
        return (localX * 16 + localZ) * 384 + y - -64;
    }

    private TerrainSample terrainSample(int chunkX, int chunkZ) {
        return this.regionGenerationCache.get(this.worldgenData, this.densityGridCache, this.modernCarvers, chunkX, chunkZ);
    }

    private void setDirect(Chunk chunk, int localX, int y, int localZ, IBlockState state) {
        int index = FFDHeightHooks.storageIndex(y, this.world);
        ExtendedBlockStorage[] storage = chunk.func_76587_i();
        if (index < 0 || index >= storage.length) {
            return;
        }
        ExtendedBlockStorage section = storage[index];
        if (section == Chunk.field_186036_a) {
            storage[index] = section = new ExtendedBlockStorage(y >> 4 << 4, this.world.field_73011_w.func_191066_m());
        }
        section.func_177484_a(localX, y & 0xF, localZ, state);
    }

    public void func_185931_b(int x, int z) {
        this.modernIcebergs.generate(this.world, x, z);
        try (FFDHeightHooks.WorldgenHeightScope ignored = FFDHeightHooks.enterLegacyWorldgenHeight();){
            super.func_185931_b(x, z);
        }
        WorldGenModernBamboo.generate(this.world, x, z);
        this.mountainBiomes.generate(this.world, x, z);
        this.modernFossils.generateChunk(this.world, x, z);
        Chunk chunk = this.world.func_72964_e(x, z);
        List<Integer> restoredFluidUpdates = this.clearLegacyBedrockAfterPopulate(chunk, x, z);
        this.scheduleFluidUpdates(chunk, x, z);
        this.scheduleFluidUpdates(chunk, x, z, restoredFluidUpdates);
        this.validateGeneratedVines(x, z);
        MapGenFFDAncientCity.populate(this.world, x, z);
        GlowLichenSupport.validatePopulatedRegion(this.world, x, z);
    }

    private void validateGeneratedVines(int chunkX, int chunkZ) {
        int startX = (chunkX << 4) + 8;
        int startZ = (chunkZ << 4) + 8;
        if (!this.world.func_175707_a(new BlockPos(startX - 1, -64, startZ - 1), new BlockPos(startX + 16, -64, startZ + 16))) {
            return;
        }
        for (int x = startX; x < startX + 16; ++x) {
            for (int z = startZ; z < startZ + 16; ++z) {
                Chunk chunk = this.world.func_72964_e(x >> 4, z >> 4);
                for (int y = 319; y >= -64; --y) {
                    BlockPos pos;
                    IBlockState state = ChunkGeneratorExtended.getDirect(chunk, x & 0xF, y, z & 0xF);
                    if (state.func_177230_c() != Blocks.field_150395_bd || !FFDVerticalBiomeManager.isBiome(this.world, pos = new BlockPos(x, y, z), FFDVerticalBiome.LUSH_CAVES)) continue;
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

    public boolean func_185933_a(Chunk chunk, int x, int z) {
        return super.func_185933_a(chunk, x, z);
    }

    @Nullable
    public BlockPos func_180513_a(World world, String structureName, BlockPos position, boolean findUnexplored) {
        return super.func_180513_a(world, structureName, position, findUnexplored);
    }

    public void func_180514_a(Chunk chunk, int x, int z) {
        super.func_180514_a(chunk, x, z);
    }

    public boolean func_193414_a(World world, String structureName, BlockPos pos) {
        return super.func_193414_a(world, structureName, pos);
    }

    private static final class DensityGridCache {
        private static final int MAX_NODES = 32768;
        private static final int MAIN = 0;
        private static final int NOODLE_TOGGLE = 1;
        private static final int NOODLE_THICKNESS = 2;
        private static final int NOODLE_RIDGE_A = 3;
        private static final int NOODLE_RIDGE_B = 4;
        private final FFDDensityFunction[] functions;
        private final Map<Long, DensityNode> nodes = new LinkedHashMap<Long, DensityNode>(32768, 0.75f, true){

            @Override
            protected boolean removeEldestEntry(Map.Entry<Long, DensityNode> eldest) {
                return this.size() > 32768;
            }
        };

        private DensityGridCache(FFDModernWorldgenData.FinalDensityComponents components) {
            this.functions = new FFDDensityFunction[]{components.main(), components.noodleToggle(), components.noodleThickness(), components.noodleRidgeA(), components.noodleRidgeB()};
        }

        private synchronized double sample(int field, int x, int y, int z) {
            long key = DensityGridCache.gridKey(x, y, z);
            DensityNode node = this.nodes.get(key);
            if (node == null) {
                node = new DensityNode();
                this.nodes.put(key, node);
            }
            int mask = 1 << field;
            if ((node.sampledMask & mask) == 0) {
                ((DensityNode)node).values[field] = this.functions[field].sample(x, y, z);
                DensityNode densityNode = node;
                densityNode.sampledMask = densityNode.sampledMask | mask;
            }
            return node.values[field];
        }

        private static long gridKey(int x, int y, int z) {
            long gridX = (long)Math.floorDiv(x, 4) & 0x1FFFFFFL;
            long gridZ = (long)Math.floorDiv(z, 4) & 0x1FFFFFFL;
            long gridY = (long)Math.floorDiv(y - -64, 8) & 0x3FL;
            return gridX << 31 | gridZ << 6 | gridY;
        }

        private static final class DensityNode {
            private final double[] values = new double[5];
            private int sampledMask;

            private DensityNode() {
            }
        }
    }

    private static final class SurfaceHeightCache {
        private static final int CAPACITY = 262144;
        private static final int MASK = 262143;
        private final long[] keys = new long[262144];
        private final int[] values = new int[262144];
        private final boolean[] occupied = new boolean[262144];

        private SurfaceHeightCache() {
        }

        private int getOrCompute(FFDModernWorldgenData data, int x, int z) {
            long key = (long)x & 0xFFFFFFFFL | (long)z << 32;
            int index = SurfaceHeightCache.index(key);
            if (this.occupied[index] && this.keys[index] == key) {
                return this.values[index];
            }
            int value = data.preliminarySurfaceLevel(x, z);
            this.occupied[index] = true;
            this.keys[index] = key;
            this.values[index] = value;
            return value;
        }

        private static int index(long key) {
            long mixed = key ^ key >>> 33;
            mixed *= -49064778989728563L;
            mixed ^= mixed >>> 33;
            return (int)mixed & 0x3FFFF;
        }
    }

    private static final class DensitySampler {
        private static final int GRID_X = 5;
        private static final int GRID_Y = 49;
        private static final int GRID_Z = 5;
        private final Grid main;
        private final Grid noodleToggle;
        private final Grid noodleThickness;
        private final Grid noodleRidgeA;
        private final Grid noodleRidgeB;

        private DensitySampler(DensityGridCache sharedCache, int startX, int startZ) {
            this.main = new Grid(sharedCache, 0, startX, startZ);
            this.noodleToggle = new Grid(sharedCache, 1, startX, startZ);
            this.noodleThickness = new Grid(sharedCache, 2, startX, startZ);
            this.noodleRidgeA = new Grid(sharedCache, 3, startX, startZ);
            this.noodleRidgeB = new Grid(sharedCache, 4, startX, startZ);
        }

        private double sample(int localX, int y, int localZ) {
            return this.sampleAtY(localX, y, localZ);
        }

        private void fill(double[] target) {
            for (int cellX = 0; cellX < 4; ++cellX) {
                for (int cellZ = 0; cellZ < 4; ++cellZ) {
                    for (int cellY = 0; cellY < 48; ++cellY) {
                        this.fillCell(target, cellX, cellY, cellZ);
                    }
                }
            }
        }

        private void fillCell(double[] target, int cellX, int cellY, int cellZ) {
            double main000 = this.main.value(cellX, cellY, cellZ);
            double main100 = this.main.value(cellX + 1, cellY, cellZ);
            double main010 = this.main.value(cellX, cellY + 1, cellZ);
            double main110 = this.main.value(cellX + 1, cellY + 1, cellZ);
            double main001 = this.main.value(cellX, cellY, cellZ + 1);
            double main101 = this.main.value(cellX + 1, cellY, cellZ + 1);
            double main011 = this.main.value(cellX, cellY + 1, cellZ + 1);
            double main111 = this.main.value(cellX + 1, cellY + 1, cellZ + 1);
            double toggle000 = this.noodleToggle.value(cellX, cellY, cellZ);
            double toggle100 = this.noodleToggle.value(cellX + 1, cellY, cellZ);
            double toggle010 = this.noodleToggle.value(cellX, cellY + 1, cellZ);
            double toggle110 = this.noodleToggle.value(cellX + 1, cellY + 1, cellZ);
            double toggle001 = this.noodleToggle.value(cellX, cellY, cellZ + 1);
            double toggle101 = this.noodleToggle.value(cellX + 1, cellY, cellZ + 1);
            double toggle011 = this.noodleToggle.value(cellX, cellY + 1, cellZ + 1);
            double toggle111 = this.noodleToggle.value(cellX + 1, cellY + 1, cellZ + 1);
            boolean detailsLoaded = false;
            double thickness000 = 0.0;
            double thickness100 = 0.0;
            double thickness010 = 0.0;
            double thickness110 = 0.0;
            double thickness001 = 0.0;
            double thickness101 = 0.0;
            double thickness011 = 0.0;
            double thickness111 = 0.0;
            double ridgeA000 = 0.0;
            double ridgeA100 = 0.0;
            double ridgeA010 = 0.0;
            double ridgeA110 = 0.0;
            double ridgeA001 = 0.0;
            double ridgeA101 = 0.0;
            double ridgeA011 = 0.0;
            double ridgeA111 = 0.0;
            double ridgeB000 = 0.0;
            double ridgeB100 = 0.0;
            double ridgeB010 = 0.0;
            double ridgeB110 = 0.0;
            double ridgeB001 = 0.0;
            double ridgeB101 = 0.0;
            double ridgeB011 = 0.0;
            double ridgeB111 = 0.0;
            int baseX = cellX * 4;
            int baseY = -64 + cellY * 8;
            int baseZ = cellZ * 4;
            for (int offsetX = 0; offsetX < 4; ++offsetX) {
                double fx = (double)offsetX / 4.0;
                for (int offsetZ = 0; offsetZ < 4; ++offsetZ) {
                    double fz = (double)offsetZ / 4.0;
                    for (int offsetY = 0; offsetY < 8; ++offsetY) {
                        double density;
                        double fy = (double)offsetY / 8.0;
                        double mainValue = DensitySampler.interpolate(main000, main100, main010, main110, main001, main101, main011, main111, fx, fy, fz);
                        double toggle = DensitySampler.interpolate(toggle000, toggle100, toggle010, toggle110, toggle001, toggle101, toggle011, toggle111, fx, fy, fz);
                        if (toggle >= -1000000.0 && toggle < 0.0) {
                            density = FFDModernWorldgenData.FinalDensityComponents.combine(mainValue, toggle, 0.0, 0.0, 0.0);
                        } else {
                            if (!detailsLoaded) {
                                thickness000 = this.noodleThickness.value(cellX, cellY, cellZ);
                                thickness100 = this.noodleThickness.value(cellX + 1, cellY, cellZ);
                                thickness010 = this.noodleThickness.value(cellX, cellY + 1, cellZ);
                                thickness110 = this.noodleThickness.value(cellX + 1, cellY + 1, cellZ);
                                thickness001 = this.noodleThickness.value(cellX, cellY, cellZ + 1);
                                thickness101 = this.noodleThickness.value(cellX + 1, cellY, cellZ + 1);
                                thickness011 = this.noodleThickness.value(cellX, cellY + 1, cellZ + 1);
                                thickness111 = this.noodleThickness.value(cellX + 1, cellY + 1, cellZ + 1);
                                ridgeA000 = this.noodleRidgeA.value(cellX, cellY, cellZ);
                                ridgeA100 = this.noodleRidgeA.value(cellX + 1, cellY, cellZ);
                                ridgeA010 = this.noodleRidgeA.value(cellX, cellY + 1, cellZ);
                                ridgeA110 = this.noodleRidgeA.value(cellX + 1, cellY + 1, cellZ);
                                ridgeA001 = this.noodleRidgeA.value(cellX, cellY, cellZ + 1);
                                ridgeA101 = this.noodleRidgeA.value(cellX + 1, cellY, cellZ + 1);
                                ridgeA011 = this.noodleRidgeA.value(cellX, cellY + 1, cellZ + 1);
                                ridgeA111 = this.noodleRidgeA.value(cellX + 1, cellY + 1, cellZ + 1);
                                ridgeB000 = this.noodleRidgeB.value(cellX, cellY, cellZ);
                                ridgeB100 = this.noodleRidgeB.value(cellX + 1, cellY, cellZ);
                                ridgeB010 = this.noodleRidgeB.value(cellX, cellY + 1, cellZ);
                                ridgeB110 = this.noodleRidgeB.value(cellX + 1, cellY + 1, cellZ);
                                ridgeB001 = this.noodleRidgeB.value(cellX, cellY, cellZ + 1);
                                ridgeB101 = this.noodleRidgeB.value(cellX + 1, cellY, cellZ + 1);
                                ridgeB011 = this.noodleRidgeB.value(cellX, cellY + 1, cellZ + 1);
                                ridgeB111 = this.noodleRidgeB.value(cellX + 1, cellY + 1, cellZ + 1);
                                detailsLoaded = true;
                            }
                            density = FFDModernWorldgenData.FinalDensityComponents.combine(mainValue, toggle, DensitySampler.interpolate(thickness000, thickness100, thickness010, thickness110, thickness001, thickness101, thickness011, thickness111, fx, fy, fz), DensitySampler.interpolate(ridgeA000, ridgeA100, ridgeA010, ridgeA110, ridgeA001, ridgeA101, ridgeA011, ridgeA111, fx, fy, fz), DensitySampler.interpolate(ridgeB000, ridgeB100, ridgeB010, ridgeB110, ridgeB001, ridgeB101, ridgeB011, ridgeB111, fx, fy, fz));
                        }
                        target[ChunkGeneratorExtended.densityIndex((int)(baseX + offsetX), (int)(baseY + offsetY), (int)(baseZ + offsetZ))] = density;
                    }
                }
            }
        }

        private double sampleAtY(int localX, double sampleY, int localZ) {
            int cellX = Math.min(localX / 4, 3);
            int cellY = Math.min(Math.max((int)Math.floor((sampleY - -64.0) / 8.0), 0), 47);
            int cellZ = Math.min(localZ / 4, 3);
            int x0 = cellX * 4;
            int y0 = -64 + cellY * 8;
            int z0 = cellZ * 4;
            double fx = (double)(localX - x0) / 4.0;
            double fy = (sampleY - (double)y0) / 8.0;
            double fz = (double)(localZ - z0) / 4.0;
            double mainValue = DensitySampler.interpolate(this.main, cellX, cellY, cellZ, fx, fy, fz);
            double toggle = DensitySampler.interpolate(this.noodleToggle, cellX, cellY, cellZ, fx, fy, fz);
            if (toggle >= -1000000.0 && toggle < 0.0) {
                return FFDModernWorldgenData.FinalDensityComponents.combine(mainValue, toggle, 0.0, 0.0, 0.0);
            }
            return FFDModernWorldgenData.FinalDensityComponents.combine(mainValue, toggle, DensitySampler.interpolate(this.noodleThickness, cellX, cellY, cellZ, fx, fy, fz), DensitySampler.interpolate(this.noodleRidgeA, cellX, cellY, cellZ, fx, fy, fz), DensitySampler.interpolate(this.noodleRidgeB, cellX, cellY, cellZ, fx, fy, fz));
        }

        private static double interpolate(Grid grid, int cellX, int cellY, int cellZ, double fx, double fy, double fz) {
            double x00 = DensitySampler.lerp(fx, grid.value(cellX, cellY, cellZ), grid.value(cellX + 1, cellY, cellZ));
            double x10 = DensitySampler.lerp(fx, grid.value(cellX, cellY + 1, cellZ), grid.value(cellX + 1, cellY + 1, cellZ));
            double x01 = DensitySampler.lerp(fx, grid.value(cellX, cellY, cellZ + 1), grid.value(cellX + 1, cellY, cellZ + 1));
            double x11 = DensitySampler.lerp(fx, grid.value(cellX, cellY + 1, cellZ + 1), grid.value(cellX + 1, cellY + 1, cellZ + 1));
            return DensitySampler.lerp(fz, DensitySampler.lerp(fy, x00, x10), DensitySampler.lerp(fy, x01, x11));
        }

        private static double interpolate(double v000, double v100, double v010, double v110, double v001, double v101, double v011, double v111, double fx, double fy, double fz) {
            double x00 = DensitySampler.lerp(fx, v000, v100);
            double x10 = DensitySampler.lerp(fx, v010, v110);
            double x01 = DensitySampler.lerp(fx, v001, v101);
            double x11 = DensitySampler.lerp(fx, v011, v111);
            return DensitySampler.lerp(fz, DensitySampler.lerp(fy, x00, x10), DensitySampler.lerp(fy, x01, x11));
        }

        private static int index(int cellX, int cellY, int cellZ) {
            return (cellY * 5 + cellZ) * 5 + cellX;
        }

        private static double lerp(double amount, double first, double second) {
            return first + amount * (second - first);
        }

        private static final class Grid {
            private final double[] values = new double[1225];
            private final boolean[] sampled = new boolean[this.values.length];
            private final DensityGridCache sharedCache;
            private final int field;
            private final int startX;
            private final int startZ;

            private Grid(DensityGridCache sharedCache, int field, int startX, int startZ) {
                this.sharedCache = sharedCache;
                this.field = field;
                this.startX = startX;
                this.startZ = startZ;
            }

            private double value(int cellX, int cellY, int cellZ) {
                int index = DensitySampler.index(cellX, cellY, cellZ);
                if (!this.sampled[index]) {
                    this.sampled[index] = true;
                    this.values[index] = this.sharedCache.sample(this.field, this.startX + cellX * 4, -64 + cellY * 8, this.startZ + cellZ * 4);
                }
                return this.values[index];
            }
        }

        private final class Column {
            private final int cellX;
            private final int cellZ;
            private final double fractionX;
            private final double fractionZ;
            private final double[] corners = new double[20];
            private int cellY = Integer.MIN_VALUE;
            private int sampledFields;

            private Column(int localX, int localZ) {
                this.cellX = Math.min(localX / 4, 3);
                this.cellZ = Math.min(localZ / 4, 3);
                this.fractionX = (double)(localX - this.cellX * 4) / 4.0;
                this.fractionZ = (double)(localZ - this.cellZ * 4) / 4.0;
            }

            private double sample(int y) {
                int nextCellY = Math.min(Math.max(Math.floorDiv(y - -64, 8), 0), 47);
                if (this.cellY != nextCellY) {
                    this.cellY = nextCellY;
                    this.sampledFields = 0;
                }
                double fractionY = (double)(y - (-64 + this.cellY * 8)) / 8.0;
                double mainValue = this.interpolate(DensitySampler.this.main, 0, fractionY);
                double toggle = this.interpolate(DensitySampler.this.noodleToggle, 1, fractionY);
                if (toggle >= -1000000.0 && toggle < 0.0) {
                    return FFDModernWorldgenData.FinalDensityComponents.combine(mainValue, toggle, 0.0, 0.0, 0.0);
                }
                return FFDModernWorldgenData.FinalDensityComponents.combine(mainValue, toggle, this.interpolate(DensitySampler.this.noodleThickness, 2, fractionY), this.interpolate(DensitySampler.this.noodleRidgeA, 3, fractionY), this.interpolate(DensitySampler.this.noodleRidgeB, 4, fractionY));
            }

            private double interpolate(Grid grid, int field, double fractionY) {
                int offset = field * 4;
                int mask = 1 << field;
                if ((this.sampledFields & mask) == 0) {
                    this.corners[offset] = DensitySampler.lerp(this.fractionX, grid.value(this.cellX, this.cellY, this.cellZ), grid.value(this.cellX + 1, this.cellY, this.cellZ));
                    this.corners[offset + 1] = DensitySampler.lerp(this.fractionX, grid.value(this.cellX, this.cellY + 1, this.cellZ), grid.value(this.cellX + 1, this.cellY + 1, this.cellZ));
                    this.corners[offset + 2] = DensitySampler.lerp(this.fractionX, grid.value(this.cellX, this.cellY, this.cellZ + 1), grid.value(this.cellX + 1, this.cellY, this.cellZ + 1));
                    this.corners[offset + 3] = DensitySampler.lerp(this.fractionX, grid.value(this.cellX, this.cellY + 1, this.cellZ + 1), grid.value(this.cellX + 1, this.cellY + 1, this.cellZ + 1));
                    this.sampledFields |= mask;
                }
                return DensitySampler.lerp(this.fractionZ, DensitySampler.lerp(fractionY, this.corners[offset], this.corners[offset + 1]), DensitySampler.lerp(fractionY, this.corners[offset + 2], this.corners[offset + 3]));
            }
        }
    }

    private static final class RegionGenerationCache {
        private static final int MAX_ENTRIES = 128;
        private final LinkedHashMap<Long, TerrainSample> samples = new LinkedHashMap<Long, TerrainSample>(128, 0.75f, true){

            @Override
            protected boolean removeEldestEntry(Map.Entry<Long, TerrainSample> eldest) {
                return this.size() > 128;
            }
        };

        private RegionGenerationCache() {
        }

        private synchronized TerrainSample get(FFDModernWorldgenData data, DensityGridCache densityGridCache, WorldGenModernCarvers modernCarvers, int chunkX, int chunkZ) {
            long key = ChunkGeneratorExtended.chunkKey(chunkX, chunkZ);
            TerrainSample sample = this.samples.get(key);
            if (sample == null) {
                sample = new TerrainSample(data, densityGridCache, modernCarvers, chunkX, chunkZ);
                this.samples.put(key, sample);
            }
            return sample;
        }
    }

    private static final class GenerationRegion {
        private final RegionGenerationCache sharedCache;
        private final FFDModernWorldgenData data;
        private final DensityGridCache densityGridCache;
        private final WorldGenModernCarvers modernCarvers;
        private final Map<Long, TerrainSample> localSamples = new HashMap<Long, TerrainSample>();

        private GenerationRegion(RegionGenerationCache sharedCache, FFDModernWorldgenData data, DensityGridCache densityGridCache, WorldGenModernCarvers modernCarvers) {
            this.sharedCache = sharedCache;
            this.data = data;
            this.densityGridCache = densityGridCache;
            this.modernCarvers = modernCarvers;
        }

        private TerrainSample sample(int chunkX, int chunkZ) {
            long key = ChunkGeneratorExtended.chunkKey(chunkX, chunkZ);
            TerrainSample sample = this.localSamples.get(key);
            if (sample == null) {
                sample = this.sharedCache.get(this.data, this.densityGridCache, this.modernCarvers, chunkX, chunkZ);
                this.localSamples.put(key, sample);
            }
            return sample;
        }
    }

    private static final class TerrainSample {
        private final DensitySampler densitySampler;
        private final FFDModernAquifer aquifer;
        private final WorldGenModernCarvers modernCarvers;
        private final int chunkX;
        private final int chunkZ;
        private final int[] surfaceHeights = new int[256];
        private final int[] surfaceLowerBounds = new int[256];
        private final int[] surfaceUpperBounds = new int[256];
        private WorldGenModernCarvers.CarvingMask carvingMask;

        private TerrainSample(FFDModernWorldgenData data, DensityGridCache densityGridCache, WorldGenModernCarvers modernCarvers, int chunkX, int chunkZ) {
            this.densitySampler = new DensitySampler(densityGridCache, chunkX << 4, chunkZ << 4);
            this.aquifer = new FFDModernAquifer(data, chunkX, chunkZ);
            this.modernCarvers = modernCarvers;
            this.chunkX = chunkX;
            this.chunkZ = chunkZ;
            Arrays.fill(this.surfaceHeights, Integer.MIN_VALUE);
            Arrays.fill(this.surfaceLowerBounds, -65);
            Arrays.fill(this.surfaceUpperBounds, 319);
        }

        private IBlockState baseStateAt(int localX, int y, int localZ, int worldX, int worldZ, FFDModernSurfaceRules surfaceRules) {
            return this.baseStateForDensity(worldX, y, worldZ, this.densitySampler.sample(localX, y, localZ), surfaceRules);
        }

        private IBlockState baseStateForDensity(int worldX, int y, int worldZ, double density, FFDModernSurfaceRules surfaceRules) {
            IBlockState substance = this.aquifer.computeSubstance(worldX, y, worldZ, density);
            return substance == null ? surfaceRules.stoneStateAt(worldX, y, worldZ) : substance;
        }

        private IBlockState postCarverStateAt(int localX, int y, int localZ, int worldX, int worldZ, FFDModernSurfaceRules surfaceRules) {
            IBlockState carved = this.carvedStateAt(localX, y, localZ, worldX, worldZ, surfaceRules);
            if (carved != null) {
                return carved;
            }
            return this.baseStateAt(localX, y, localZ, worldX, worldZ, surfaceRules);
        }

        @Nullable
        private IBlockState carvedStateAt(int localX, int y, int localZ, int worldX, int worldZ, FFDModernSurfaceRules surfaceRules) {
            if (!this.carvingMask().contains(localX, y, localZ) || y > this.surfaceY(localX, localZ, surfaceRules) - 4) {
                return null;
            }
            return this.aquifer.computeSubstance(worldX, y, worldZ, 0.0);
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
            DensitySampler densitySampler = this.densitySampler;
            densitySampler.getClass();
            DensitySampler.Column column = densitySampler.new DensitySampler.Column(localX & 0xF, localZ & 0xF);
            for (int y = 319; y >= -64; --y) {
                if (!this.baseStateForDensity(worldX, y, worldZ, column.sample(y), surfaceRules).func_185904_a().func_76220_a()) continue;
                found = y;
                break;
            }
            this.surfaceHeights[index] = found;
            return found;
        }

        private boolean isBelowSurface(int localX, int y, int localZ, FFDModernSurfaceRules surfaceRules) {
            int index = (localZ & 0xF) * 16 + (localX & 0xF);
            int cached = this.surfaceHeights[index];
            if (cached != Integer.MIN_VALUE) {
                return y <= cached - 2;
            }
            int threshold = y + 2;
            if (threshold <= this.surfaceLowerBounds[index]) {
                return true;
            }
            if (threshold > this.surfaceUpperBounds[index]) {
                return false;
            }
            int worldX = (this.chunkX << 4) + (localX & 0xF);
            int worldZ = (this.chunkZ << 4) + (localZ & 0xF);
            DensitySampler densitySampler = this.densitySampler;
            densitySampler.getClass();
            DensitySampler.Column column = densitySampler.new DensitySampler.Column(localX & 0xF, localZ & 0xF);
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

    private static final class ExtendedChunkBuffer {
        private final World world;
        private final ExtendedBlockStorage[] sections;

        private ExtendedChunkBuffer(World world) {
            this.world = world;
            this.sections = new ExtendedBlockStorage[FFDHeightHooks.sectionCount(world)];
        }

        private void set(int localX, int y, int localZ, IBlockState state) {
            int index = FFDHeightHooks.storageIndex(y, this.world);
            if (index < 0 || index >= this.sections.length) {
                return;
            }
            ExtendedBlockStorage section = this.sections[index];
            if (section == null) {
                this.sections[index] = section = new ExtendedBlockStorage(FFDHeightHooks.sectionBaseYForStorageIndex(index, this.world), this.world.field_73011_w.func_191066_m());
            }
            section.func_177484_a(localX, y & 0xF, localZ, state);
        }

        private void commitTo(Chunk chunk) {
            ExtendedBlockStorage[] target = chunk.func_76587_i();
            int count = Math.min(target.length, this.sections.length);
            for (int index = 0; index < count; ++index) {
                ExtendedBlockStorage section = this.sections[index];
                if (section == null) continue;
                target[index] = section;
            }
        }
    }

    private static interface NeighborAwareCaveAccess
    extends WorldGenVerticalCaveBiomes.Access {
        public void setPostCarverNeighbors(boolean var1);
    }
}

