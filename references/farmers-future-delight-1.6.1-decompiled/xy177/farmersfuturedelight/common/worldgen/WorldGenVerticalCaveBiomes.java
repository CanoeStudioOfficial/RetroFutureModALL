/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.longs.Long2ObjectMap$Entry
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockDoublePlant
 *  net.minecraft.block.BlockDoublePlant$EnumBlockHalf
 *  net.minecraft.block.BlockDoublePlant$EnumPlantType
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.BlockLog
 *  net.minecraft.block.BlockLog$EnumAxis
 *  net.minecraft.block.BlockOldLog
 *  net.minecraft.block.BlockPlanks$EnumType
 *  net.minecraft.block.BlockTallGrass
 *  net.minecraft.block.BlockTallGrass$EnumType
 *  net.minecraft.block.BlockVine
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Plane
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.world.gen.NoiseGeneratorPerlin
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.worldgen;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Base64;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.function.BiFunction;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockLog;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.BlockTallGrass;
import net.minecraft.block.BlockVine;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.gen.NoiseGeneratorPerlin;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.api.biome.VerticalBiomeDefinition;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.block.BlockGlowLichen;
import xy177.farmersfuturedelight.common.block.BlockPointedDripstone;
import xy177.farmersfuturedelight.common.block.BlockSculkVein;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.vibration.SculkSpread;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeData;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeGeneration;
import xy177.farmersfuturedelight.common.world.noise.FFDXoroshiroRandom;
import xy177.farmersfuturedelight.common.worldgen.FFDLushCaveBlockProvider;
import xy177.farmersfuturedelight.common.worldgen.FFDModernStoneProvider;
import xy177.farmersfuturedelight.common.worldgen.FFDWorldgenFeatureProfiler;

public final class WorldGenVerticalCaveBiomes {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Large Dripstone Trace");
    private static final boolean TRACE_LARGE_DRIPSTONE = Boolean.getBoolean("ffd.worldgen.traceLargeDripstone");
    private static final EnumFacing[] DIRECTIONS = EnumFacing.values();
    private static final EnumFacing[] LICHEN_DIRECTIONS = WorldGenVerticalCaveBiomes.createLichenDirections();
    private static final EnumFacing[] SCULK_VEIN_DIRECTIONS = new EnumFacing[]{EnumFacing.UP, EnumFacing.DOWN, EnumFacing.NORTH, EnumFacing.EAST, EnumFacing.SOUTH, EnumFacing.WEST};
    private static final int MIN_Y = -64;
    private static final int MAX_Y = 319;
    private static final int FEATURE_MAX_Y = 256;
    private static final int MIN_SURFACE_DEPTH = 8;
    private static final int LARGE_DRIPSTONE_HORIZONTAL_REACH = 16;
    private static final int DRIPSTONE_CLUSTER_HORIZONTAL_REACH = 8;
    private static final int POINTED_DRIPSTONE_HORIZONTAL_REACH = 13;
    private static final int SCULK_PATCH_CURSOR_COUNT = 10;
    private static final int SCULK_PATCH_CHARGE = 32;
    private static final int SCULK_PATCH_ATTEMPTS = 64;
    private static final int SCULK_PATCH_RADIUS = 12;
    private static final int SCULK_FEATURE_REACH = 15;
    private static final int LOCAL_MODIFICATIONS_STEP = 2;
    private static final int UNDERGROUND_DECORATION_STEP = 7;
    private static final int VEGETAL_DECORATION_STEP = 9;
    private static final int LARGE_DRIPSTONE_INDEX = 3;
    private static final int DRIPSTONE_CLUSTER_INDEX = 4;
    private static final int POINTED_DRIPSTONE_INDEX = 5;
    private static final int GLOW_LICHEN_INDEX = 0;
    private static final int LUSH_TALL_GRASS_INDEX = 29;
    private static final int LUSH_CEILING_INDEX = 30;
    private static final int LUSH_VINES_INDEX = 31;
    private static final int LUSH_CLAY_INDEX = 32;
    private static final int LUSH_FLOOR_INDEX = 33;
    private static final int LUSH_AZALEA_INDEX = 34;
    private static final int LUSH_SPORE_INDEX = 35;
    private static final int LUSH_CLASSIC_VINE_INDEX = 36;
    private final long worldSeed;
    private final FFDModernStoneProvider stones;
    private final long decorationXScale;
    private final long decorationZScale;
    private final NoiseGeneratorPerlin biomeInfoNoise;
    private static final BlockPos[] SCULK_MOVEMENT_OFFSETS = WorldGenVerticalCaveBiomes.sculkMovementOffsets();

    public WorldGenVerticalCaveBiomes(long worldSeed, FFDModernStoneProvider stones) {
        this.worldSeed = worldSeed;
        this.stones = stones;
        FFDXoroshiroRandom decorationRandom = new FFDXoroshiroRandom(worldSeed);
        this.decorationXScale = decorationRandom.nextLong() | 1L;
        this.decorationZScale = decorationRandom.nextLong() | 1L;
        this.biomeInfoNoise = new NoiseGeneratorPerlin(new Random(2345L), 1);
    }

    public void generateLocalModifications(int chunkX, int chunkZ, FFDVerticalBiomeData biomes, Access access) {
        FFDVerticalBiomeGeneration.generate(this, this.worldSeed, chunkX, chunkZ, biomes, access, VerticalBiomeDefinition.Stage.LOCAL_MODIFICATIONS);
        if (!FFDItems.isDripstoneEnabled()) {
            return;
        }
        int sourceRadius = WorldGenVerticalCaveBiomes.sourceChunkRadius(16);
        for (int sourceChunkX = chunkX - sourceRadius; sourceChunkX <= chunkX + sourceRadius; ++sourceChunkX) {
            for (int sourceChunkZ = chunkZ - sourceRadius; sourceChunkZ <= chunkZ + sourceRadius; ++sourceChunkZ) {
                this.placeLargeDripstone(sourceChunkX, sourceChunkZ, chunkX, chunkZ, access);
            }
        }
    }

    public void generateUndergroundDecoration(int chunkX, int chunkZ, FFDVerticalBiomeData biomes, Access access) {
        FFDVerticalBiomeGeneration.generate(this, this.worldSeed, chunkX, chunkZ, biomes, access, VerticalBiomeDefinition.Stage.UNDERGROUND_DECORATION);
        if (!FFDItems.isDripstoneEnabled()) {
            return;
        }
        int horizontalReach = Math.max(8, 13);
        int sourceRadius = WorldGenVerticalCaveBiomes.sourceChunkRadius(horizontalReach);
        for (int sourceChunkX = chunkX - sourceRadius; sourceChunkX <= chunkX + sourceRadius; ++sourceChunkX) {
            for (int sourceChunkZ = chunkZ - sourceRadius; sourceChunkZ <= chunkZ + sourceRadius; ++sourceChunkZ) {
                this.placeDripstoneClusters(sourceChunkX, sourceChunkZ, chunkX, chunkZ, access);
                this.placePointedDripstone(sourceChunkX, sourceChunkZ, chunkX, chunkZ, access);
            }
        }
    }

    public void generateVegetation(int chunkX, int chunkZ, FFDVerticalBiomeData biomes, Access access) {
        FFDVerticalBiomeGeneration.generate(this, this.worldSeed, chunkX, chunkZ, biomes, access, VerticalBiomeDefinition.Stage.VEGETATION);
    }

    public void generateDeepDarkSculk(int chunkX, int chunkZ, Access access, BiFunction<Integer, Integer, Random> sourceRandom) {
        int sourceRadius = WorldGenVerticalCaveBiomes.sourceChunkRadius(16);
        int minX = (chunkX << 4) - 1;
        int minZ = (chunkZ << 4) - 1;
        SculkPlanningAccess planning = null;
        Long2ObjectOpenHashMap placements = null;
        for (int sourceX = chunkX - sourceRadius; sourceX <= chunkX + sourceRadius; ++sourceX) {
            for (int sourceZ = chunkZ - sourceRadius; sourceZ <= chunkZ + sourceRadius; ++sourceZ) {
                if (!access.containsPlanningBiome(sourceX, sourceZ, FFDVerticalBiome.DEEP_DARK)) continue;
                if (planning == null) {
                    planning = new SculkPlanningAccess(access);
                    placements = new Long2ObjectOpenHashMap();
                }
                this.placeSculkFeatures(sourceX, sourceZ, planning, sourceRandom.apply(sourceX, sourceZ));
                for (Long2ObjectMap.Entry change : planning.changes.long2ObjectEntrySet()) {
                    long key;
                    BlockPos pos;
                    IBlockState state = (IBlockState)change.getValue();
                    if (WorldGenVerticalCaveBiomes.isPlantSpace(state) || (pos = BlockPos.func_177969_a((long)(key = change.getLongKey()))).func_177958_n() < minX || pos.func_177958_n() > minX + 17 || pos.func_177952_p() < minZ || pos.func_177952_p() > minZ + 17) continue;
                    IBlockState previous = (IBlockState)placements.get(key);
                    if (previous == null) {
                        placements.put(key, (Object)state);
                        continue;
                    }
                    if (!(previous.func_177230_c() instanceof BlockSculkVein)) continue;
                    int mask = BlockSculkVein.mask(state);
                    placements.put(key, (Object)(mask == 0 ? state : BlockSculkVein.stateFor(BlockSculkVein.mask(previous) | mask, false)));
                }
                planning.changes.clear();
            }
        }
        if (placements != null) {
            this.applySculkPlacements(access, placements);
        }
    }

    private void applySculkPlacements(Access access, Long2ObjectOpenHashMap<IBlockState> placements) {
        for (Long2ObjectMap.Entry entry : placements.long2ObjectEntrySet()) {
            if (((IBlockState)entry.getValue()).func_177230_c() != FFDBlocks.SCULK) continue;
            BlockPos pos = BlockPos.func_177969_a((long)entry.getLongKey());
            int x = pos.func_177958_n();
            int y = pos.func_177956_o();
            int z = pos.func_177952_p();
            if (!access.isTargetChunk(x, z) || !this.isSculkSubstrate(access.getState(x, y, z))) continue;
            access.setState(x, y, z, (IBlockState)entry.getValue());
        }
        for (Long2ObjectMap.Entry entry : placements.long2ObjectEntrySet()) {
            boolean wet;
            IBlockState state = (IBlockState)entry.getValue();
            Block block = state.func_177230_c();
            if (block == FFDBlocks.SCULK) continue;
            BlockPos pos = BlockPos.func_177969_a((long)entry.getLongKey());
            int x = pos.func_177958_n();
            int y = pos.func_177956_o();
            int z = pos.func_177952_p();
            if (!access.isTargetChunk(x, z)) continue;
            IBlockState existing = access.getState(x, y, z);
            boolean sourceWater = WorldGenVerticalCaveBiomes.isSourceWater(existing);
            boolean bl = wet = sourceWater || WaterloggedBlockApi.isWaterlogged(existing);
            if (block instanceof BlockSculkVein) {
                if (!WorldGenVerticalCaveBiomes.canSpreadSculkVeinInto(existing)) continue;
                int mask = BlockSculkVein.mask(state);
                int faces = BlockSculkVein.mask(existing);
                for (EnumFacing face : DIRECTIONS) {
                    if ((mask & BlockSculkVein.bit(face)) == 0) continue;
                    BlockPos support = pos.func_177972_a(face);
                    int sx = support.func_177958_n();
                    int sy = support.func_177956_o();
                    int sz = support.func_177952_p();
                    IBlockState neighbor = access.isTargetChunk(sx, sz) ? null : (IBlockState)placements.get(support.func_177986_g());
                    Block supportBlock = (neighbor == null ? access.getState(sx, sy, sz) : neighbor).func_177230_c();
                    if (supportBlock == FFDBlocks.SCULK || supportBlock == FFDBlocks.SCULK_CATALYST || supportBlock == Blocks.field_180384_M || access.getFaceShape(sx, sy, sz, face.func_176734_d()) != BlockFaceShape.SOLID) continue;
                    faces |= BlockSculkVein.bit(face);
                }
                if (faces == BlockSculkVein.mask(existing)) continue;
                state = BlockSculkVein.stateFor(faces, wet);
            } else {
                if (!WorldGenVerticalCaveBiomes.canSculkVeinOccupy(existing)) continue;
                if (block == FFDBlocks.SCULK_CATALYST) {
                    if (access.getFaceShape(x, y - 1, z, EnumFacing.UP) != BlockFaceShape.SOLID) {
                        continue;
                    }
                } else {
                    if (access.getState(x, y - 1, z).func_177230_c() != FFDBlocks.SCULK) continue;
                    state = state.func_177226_a((IProperty)WaterloggedBlockApi.UNIVERSAL_WATERLOGGED, (Comparable)Boolean.valueOf(wet));
                }
            }
            access.setState(x, y, z, state);
            if (!sourceWater || block == FFDBlocks.SCULK_CATALYST) continue;
            access.markFluidUpdate(x, y, z);
        }
    }

    private void placeSculkFeatures(int chunkX, int chunkZ, SculkPlanningAccess access, Random random) {
        int attempt;
        int startX = chunkX << 4;
        int startZ = chunkZ << 4;
        Random veinRandom = new Random(random.nextLong());
        Random patchRandom = new Random(random.nextLong());
        int veinAttempts = WorldGenVerticalCaveBiomes.between(veinRandom, 204, 250);
        for (attempt = 0; attempt < veinAttempts; ++attempt) {
            int targetX = startX + veinRandom.nextInt(16);
            int targetZ = startZ + veinRandom.nextInt(16);
            int targetY = WorldGenVerticalCaveBiomes.sampleFeatureY(veinRandom);
            if (access.getBiome(targetX, targetY, targetZ) != FFDVerticalBiome.DEEP_DARK || !WorldGenVerticalCaveBiomes.isPlantSpace(access.getState(targetX, targetY, targetZ))) continue;
            this.placeSculkVeinFeature(access, targetX, targetY, targetZ, veinRandom);
        }
        for (attempt = 0; attempt < 256; ++attempt) {
            int originX = startX + patchRandom.nextInt(16);
            int originZ = startZ + patchRandom.nextInt(16);
            int originY = WorldGenVerticalCaveBiomes.sampleFeatureY(patchRandom);
            this.seedSculkPatch(access, originX, originY, originZ, patchRandom);
        }
    }

    private void placeSculkVeinFeature(SculkPlanningAccess access, int originX, int originY, int originZ, Random random) {
        EnumFacing[] searchDirections = (EnumFacing[])SCULK_VEIN_DIRECTIONS.clone();
        WorldGenVerticalCaveBiomes.shuffle(searchDirections, searchDirections.length, random);
        if (this.attachSculkVein(access, originX, originY, originZ, searchDirections, random)) {
            return;
        }
        for (EnumFacing search : searchDirections) {
            int targetZ;
            int targetY;
            EnumFacing[] placementDirections = WorldGenVerticalCaveBiomes.shuffledDirectionsExcept(search.func_176734_d(), random);
            int targetX = originX + search.func_82601_c();
            if (!this.attachSculkVein(access, targetX, targetY = originY + search.func_96559_d(), targetZ = originZ + search.func_82599_e(), placementDirections, random)) continue;
            return;
        }
    }

    private boolean attachSculkVein(SculkPlanningAccess access, int blockX, int blockY, int blockZ, EnumFacing[] directions, Random random) {
        if (!WorldGenVerticalCaveBiomes.validY(blockY)) {
            return false;
        }
        IBlockState existing = access.getState(blockX, blockY, blockZ);
        if (!WorldGenVerticalCaveBiomes.canSculkVeinOccupy(existing)) {
            return false;
        }
        for (EnumFacing face : directions) {
            if (!this.isSculkVeinSupport(access.getState(blockX + face.func_82601_c(), blockY + face.func_96559_d(), blockZ + face.func_82599_e()))) continue;
            if (!this.addSculkVeinFace(access, blockX, blockY, blockZ, face, existing)) {
                return false;
            }
            if (random.nextFloat() < 1.0f) {
                int faces = BlockSculkVein.mask(access.getState(blockX, blockY, blockZ));
                EnumFacing[] spreadDirections = (EnumFacing[])DIRECTIONS.clone();
                WorldGenVerticalCaveBiomes.shuffle(spreadDirections, spreadDirections.length, random);
                for (EnumFacing direction : spreadDirections) {
                    if (this.spreadSculkVein(access, blockX, blockY, blockZ, face, direction, faces)) break;
                }
            }
            return true;
        }
        return false;
    }

    private void spreadSculkVeins(SculkPlanningAccess access, int blockX, int blockY, int blockZ, int sourceFaces) {
        for (EnumFacing startingFace : DIRECTIONS) {
            if (sourceFaces >= 0 && (sourceFaces & BlockSculkVein.bit(startingFace)) == 0) continue;
            for (EnumFacing direction : DIRECTIONS) {
                this.spreadSculkVein(access, blockX, blockY, blockZ, startingFace, direction, sourceFaces);
            }
        }
    }

    private boolean spreadSculkVein(SculkPlanningAccess access, int blockX, int blockY, int blockZ, EnumFacing startingFace, EnumFacing direction, int sourceFaces) {
        int neighborZ;
        int neighborY;
        if (direction.func_176740_k() == startingFace.func_176740_k() || sourceFaces >= 0 && (sourceFaces & BlockSculkVein.bit(direction)) != 0) {
            return false;
        }
        if (this.spreadSculkVeinFace(access, blockX, blockY, blockZ, direction, blockX, blockY, blockZ)) {
            return true;
        }
        int neighborX = blockX + direction.func_82601_c();
        return this.spreadSculkVeinFace(access, blockX, blockY, blockZ, startingFace, neighborX, neighborY = blockY + direction.func_96559_d(), neighborZ = blockZ + direction.func_82599_e()) || this.spreadSculkVeinFace(access, blockX, blockY, blockZ, direction.func_176734_d(), neighborX + startingFace.func_82601_c(), neighborY + startingFace.func_96559_d(), neighborZ + startingFace.func_82599_e());
    }

    private boolean spreadSculkVeinFace(SculkPlanningAccess access, int sourceX, int sourceY, int sourceZ, EnumFacing face, int blockX, int blockY, int blockZ) {
        int obstructionZ;
        int obstructionY;
        int obstructionX;
        if (!WorldGenVerticalCaveBiomes.validY(blockY)) {
            return false;
        }
        IBlockState existing = access.getState(blockX, blockY, blockZ);
        if (!WorldGenVerticalCaveBiomes.canSpreadSculkVeinInto(existing)) {
            return false;
        }
        Block support = access.getState(blockX + face.func_82601_c(), blockY + face.func_96559_d(), blockZ + face.func_82599_e()).func_177230_c();
        if (support == FFDBlocks.SCULK || support == FFDBlocks.SCULK_CATALYST || support == Blocks.field_180384_M) {
            return false;
        }
        if (Math.abs(sourceX - blockX) + Math.abs(sourceY - blockY) + Math.abs(sourceZ - blockZ) == 2 && access.isSolid(obstructionX = sourceX - face.func_82601_c(), obstructionY = sourceY - face.func_96559_d(), obstructionZ = sourceZ - face.func_82599_e())) {
            return false;
        }
        return this.addSculkVeinFace(access, blockX, blockY, blockZ, face, existing);
    }

    private static EnumFacing[] shuffledDirectionsExcept(EnumFacing excluded, Random random) {
        EnumFacing[] directions = new EnumFacing[SCULK_VEIN_DIRECTIONS.length - 1];
        int index = 0;
        for (EnumFacing direction : SCULK_VEIN_DIRECTIONS) {
            if (direction == excluded) continue;
            directions[index++] = direction;
        }
        WorldGenVerticalCaveBiomes.shuffle(directions, directions.length, random);
        return directions;
    }

    private boolean addSculkVeinFace(SculkPlanningAccess access, int blockX, int blockY, int blockZ, EnumFacing face, IBlockState existing) {
        int faces = BlockSculkVein.mask(existing);
        int nextFace = BlockSculkVein.bit(face);
        int supportX = blockX + face.func_82601_c();
        int supportY = blockY + face.func_96559_d();
        int supportZ = blockZ + face.func_82599_e();
        if ((faces & nextFace) != 0 || !access.isSolid(supportX, supportY, supportZ)) {
            return false;
        }
        access.setState(blockX, blockY, blockZ, BlockSculkVein.stateFor(faces | nextFace, WorldGenVerticalCaveBiomes.isSourceWater(existing) || WaterloggedBlockApi.isWaterlogged(existing)));
        return true;
    }

    private static boolean canSculkVeinOccupy(IBlockState state) {
        return WorldGenVerticalCaveBiomes.isPlantSpace(state) || state.func_177230_c() instanceof BlockSculkVein;
    }

    private static boolean canSpreadSculkVeinInto(IBlockState state) {
        Material material = state.func_185904_a();
        return WorldGenVerticalCaveBiomes.canSculkVeinOccupy(state) || material.func_76222_j() && !material.func_76224_d() && material != Material.field_151581_o && !WaterloggedBlockApi.isWaterlogged(state);
    }

    private void seedSculkPatch(SculkPlanningAccess access, int originX, int originY, int originZ, Random random) {
        if (access.getBiome(originX, originY, originZ) != FFDVerticalBiome.DEEP_DARK) {
            return;
        }
        if (!this.canSpreadSculkFrom(access, originX, originY, originZ)) {
            return;
        }
        ArrayList<SculkWorldgenCursor> cursors = new ArrayList<SculkWorldgenCursor>(10);
        for (int index = 0; index < 10; ++index) {
            cursors.add(new SculkWorldgenCursor(originX, originY, originZ, 32));
        }
        for (int attempt = 0; attempt < 64 && !cursors.isEmpty(); ++attempt) {
            Iterator iterator = cursors.iterator();
            while (iterator.hasNext()) {
                SculkWorldgenCursor cursor = (SculkWorldgenCursor)iterator.next();
                cursor.update(access, originX, originY, originZ, random);
                if (cursor.charge > 0) continue;
                iterator.remove();
            }
        }
        this.placeSculkCatalyst(access, originX, originY, originZ, random);
    }

    private void placeSculkCatalyst(SculkPlanningAccess access, int x, int y, int z, Random random) {
        if (random.nextFloat() < 0.5f && WorldGenVerticalCaveBiomes.validY(y) && WorldGenVerticalCaveBiomes.validY(y - 1) && access.isSolid(x, y - 1, z)) {
            access.setState(x, y, z, FFDBlocks.SCULK_CATALYST.func_176223_P());
        }
    }

    private boolean canSpreadSculkFrom(SculkPlanningAccess access, int x, int y, int z) {
        IBlockState state = access.getState(x, y, z);
        if (WorldGenVerticalCaveBiomes.isSculkBehavior(state)) {
            return true;
        }
        if (!WorldGenVerticalCaveBiomes.isPlantSpace(state)) {
            return false;
        }
        for (EnumFacing direction : DIRECTIONS) {
            int supportZ;
            int supportY;
            int supportX = x + direction.func_82601_c();
            if (!access.isSolid(supportX, supportY = y + direction.func_96559_d(), supportZ = z + direction.func_82599_e())) continue;
            return true;
        }
        return false;
    }

    private static boolean isSculkBehavior(IBlockState state) {
        Block block = state.func_177230_c();
        return block == FFDBlocks.SCULK || block instanceof BlockSculkVein;
    }

    private static BlockPos[] sculkMovementOffsets() {
        ArrayList<BlockPos> offsets = new ArrayList<BlockPos>(18);
        for (int z = -1; z <= 1; ++z) {
            for (int y = -1; y <= 1; ++y) {
                for (int x = -1; x <= 1; ++x) {
                    int distance = Math.abs(x) + Math.abs(y) + Math.abs(z);
                    if (distance != 1 && distance != 2) continue;
                    offsets.add(new BlockPos(x, y, z));
                }
            }
        }
        return offsets.toArray(new BlockPos[0]);
    }

    private static boolean movementUnobstructed(SculkPlanningAccess access, int x, int y, int z, BlockPos offset) {
        EnumFacing second;
        EnumFacing first;
        if (Math.abs(offset.func_177958_n()) + Math.abs(offset.func_177956_o()) + Math.abs(offset.func_177952_p()) == 1) {
            return true;
        }
        EnumFacing enumFacing = offset.func_177958_n() == 0 ? null : (first = offset.func_177958_n() > 0 ? EnumFacing.EAST : EnumFacing.WEST);
        EnumFacing enumFacing2 = offset.func_177956_o() == 0 ? null : (second = offset.func_177956_o() > 0 ? EnumFacing.UP : EnumFacing.DOWN);
        EnumFacing third = offset.func_177952_p() == 0 ? null : (offset.func_177952_p() > 0 ? EnumFacing.SOUTH : EnumFacing.NORTH);
        return WorldGenVerticalCaveBiomes.isOpenMovementFace(access, x, y, z, first) || WorldGenVerticalCaveBiomes.isOpenMovementFace(access, x, y, z, second) || WorldGenVerticalCaveBiomes.isOpenMovementFace(access, x, y, z, third);
    }

    private static boolean isOpenMovementFace(SculkPlanningAccess access, int x, int y, int z, EnumFacing direction) {
        int targetZ;
        int targetY;
        if (direction == null) {
            return false;
        }
        int targetX = x + direction.func_82601_c();
        return !access.isSolid(targetX, targetY = y + direction.func_96559_d(), targetZ = z + direction.func_82599_e());
    }

    private boolean hasSculkSubstrateAccess(SculkPlanningAccess access, BlockPos pos) {
        IBlockState state = access.getState(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        int faces = BlockSculkVein.mask(state);
        for (EnumFacing face : DIRECTIONS) {
            int supportZ;
            int supportY;
            int supportX;
            IBlockState support;
            if ((faces & BlockSculkVein.bit(face)) == 0 || !this.isSculkVeinSupport(support = access.getState(supportX = pos.func_177958_n() + face.func_82601_c(), supportY = pos.func_177956_o() + face.func_96559_d(), supportZ = pos.func_177952_p() + face.func_82599_e())) && !SculkSpread.isReplaceableSubstrate(support)) continue;
            return true;
        }
        return false;
    }

    private void dischargeSculkVein(SculkPlanningAccess access, int x, int y, int z) {
        int mask;
        if (!WorldGenVerticalCaveBiomes.validY(y)) {
            return;
        }
        IBlockState state = access.getState(x, y, z);
        int remaining = mask = BlockSculkVein.mask(state);
        for (EnumFacing face : DIRECTIONS) {
            if ((remaining & BlockSculkVein.bit(face)) == 0 || access.getState(x + face.func_82601_c(), y + face.func_96559_d(), z + face.func_82599_e()).func_177230_c() != FFDBlocks.SCULK) continue;
            remaining &= ~BlockSculkVein.bit(face);
        }
        if (remaining == mask) {
            return;
        }
        if (remaining == 0) {
            boolean wet = WaterloggedBlockApi.isWaterlogged(state);
            access.setState(x, y, z, wet ? Blocks.field_150355_j.func_176223_P() : Blocks.field_150350_a.func_176223_P());
        } else {
            access.setState(x, y, z, BlockSculkVein.stateFor(remaining, WaterloggedBlockApi.isWaterlogged(state)));
        }
    }

    private boolean isSculkSubstrate(IBlockState state) {
        return this.isSculkVeinSupport(state) || SculkSpread.isWorldgenSubstrate(state);
    }

    private boolean isSculkVeinSupport(IBlockState state) {
        Block block = state.func_177230_c();
        return SculkSpread.isNaturalStone(state) || this.stones.isDeepBase(state) || this.stones.isDripstoneBlock(state) || block == FFDBlocks.DEEPSLATE || block == FFDBlocks.CALCITE || block == FFDBlocks.TUFF || block == FFDBlocks.DRIPSTONE_BLOCK;
    }

    public void generateLushVegetation(int chunkX, int chunkZ, FFDVerticalBiomeData biomes, Access access) {
        int sourceChunkZ;
        int sourceChunkX;
        Access featureAccess;
        long profileStageStart = FFDWorldgenFeatureProfiler.ENABLED ? System.nanoTime() : 0L;
        long[] profileStages = FFDWorldgenFeatureProfiler.ENABLED ? new long[9] : null;
        ProfiledAccess profiledAccess = FFDWorldgenFeatureProfiler.ENABLED ? new ProfiledAccess(access) : null;
        Access access2 = featureAccess = profiledAccess == null ? access : profiledAccess;
        if (FFDItems.isGlowLichenEnabled()) {
            if (profiledAccess != null) {
                profiledAccess.stage(0);
            }
            int glowLichenReach = FFDConfig.lushCaveGlowLichenSearchRange + 1;
            int glowLichenSourceRadius = WorldGenVerticalCaveBiomes.sourceChunkRadius(glowLichenReach);
            for (sourceChunkX = chunkX - glowLichenSourceRadius; sourceChunkX <= chunkX + glowLichenSourceRadius; ++sourceChunkX) {
                for (sourceChunkZ = chunkZ - glowLichenSourceRadius; sourceChunkZ <= chunkZ + glowLichenSourceRadius; ++sourceChunkZ) {
                    this.placeGlowLichen(sourceChunkX, sourceChunkZ, chunkX, chunkZ, featureAccess);
                }
            }
        }
        if (FFDWorldgenFeatureProfiler.ENABLED) {
            profileStages[0] = System.nanoTime() - profileStageStart;
            profileStageStart = System.nanoTime();
        }
        if (!FFDItems.isLushCaveEnabled()) {
            if (FFDWorldgenFeatureProfiler.ENABLED) {
                FFDWorldgenFeatureProfiler.recordVegetation(profileStages, profiledAccess == null ? null : profiledAccess.finish());
            }
            return;
        }
        int tallGrassSourceRadius = WorldGenVerticalCaveBiomes.sourceChunkRadius(FFDConfig.lushCaveTallGrassHorizontalOffset);
        if (profiledAccess != null) {
            profiledAccess.stage(1);
        }
        for (int sourceChunkX2 = chunkX - tallGrassSourceRadius; sourceChunkX2 <= chunkX + tallGrassSourceRadius; ++sourceChunkX2) {
            for (int sourceChunkZ2 = chunkZ - tallGrassSourceRadius; sourceChunkZ2 <= chunkZ + tallGrassSourceRadius; ++sourceChunkZ2) {
                this.placeSurfaceTallGrass(sourceChunkX2, sourceChunkZ2, chunkX, chunkZ, featureAccess);
            }
        }
        if (FFDWorldgenFeatureProfiler.ENABLED) {
            profileStages[1] = System.nanoTime() - profileStageStart;
            profileStageStart = System.nanoTime();
        }
        int lushSourceRadius = WorldGenVerticalCaveBiomes.sourceChunkRadius(WorldGenVerticalCaveBiomes.lushHorizontalReach());
        if (WorldGenVerticalCaveBiomes.lushBlocks().hasMoss()) {
            if (profiledAccess != null) {
                profiledAccess.stage(2);
            }
            for (sourceChunkX = chunkX - lushSourceRadius; sourceChunkX <= chunkX + lushSourceRadius; ++sourceChunkX) {
                for (sourceChunkZ = chunkZ - lushSourceRadius; sourceChunkZ <= chunkZ + lushSourceRadius; ++sourceChunkZ) {
                    this.placeCeilingMoss(sourceChunkX, sourceChunkZ, chunkX, chunkZ, featureAccess);
                }
            }
        }
        if (FFDWorldgenFeatureProfiler.ENABLED) {
            profileStages[2] = System.nanoTime() - profileStageStart;
            profileStageStart = System.nanoTime();
        }
        if (WorldGenVerticalCaveBiomes.lushBlocks().hasCaveVines()) {
            if (profiledAccess != null) {
                profiledAccess.stage(3);
            }
            this.placeCaveVines(chunkX, chunkZ, biomes, featureAccess);
        }
        if (FFDWorldgenFeatureProfiler.ENABLED) {
            profileStages[3] = System.nanoTime() - profileStageStart;
            profileStageStart = System.nanoTime();
        }
        if (profiledAccess != null) {
            profiledAccess.stage(4);
        }
        for (sourceChunkX = chunkX - lushSourceRadius; sourceChunkX <= chunkX + lushSourceRadius; ++sourceChunkX) {
            for (sourceChunkZ = chunkZ - lushSourceRadius; sourceChunkZ <= chunkZ + lushSourceRadius; ++sourceChunkZ) {
                this.placeLushClay(sourceChunkX, sourceChunkZ, chunkX, chunkZ, featureAccess);
            }
        }
        if (FFDWorldgenFeatureProfiler.ENABLED) {
            profileStages[4] = System.nanoTime() - profileStageStart;
            profileStageStart = System.nanoTime();
        }
        if (WorldGenVerticalCaveBiomes.lushBlocks().hasMoss()) {
            if (profiledAccess != null) {
                profiledAccess.stage(5);
            }
            for (sourceChunkX = chunkX - lushSourceRadius; sourceChunkX <= chunkX + lushSourceRadius; ++sourceChunkX) {
                for (sourceChunkZ = chunkZ - lushSourceRadius; sourceChunkZ <= chunkZ + lushSourceRadius; ++sourceChunkZ) {
                    this.placeFloorMoss(sourceChunkX, sourceChunkZ, chunkX, chunkZ, featureAccess);
                }
            }
        }
        if (FFDWorldgenFeatureProfiler.ENABLED) {
            profileStages[5] = System.nanoTime() - profileStageStart;
            profileStageStart = System.nanoTime();
        }
        if (WorldGenVerticalCaveBiomes.lushBlocks().hasAzalea()) {
            if (profiledAccess != null) {
                profiledAccess.stage(6);
            }
            for (sourceChunkX = chunkX - lushSourceRadius; sourceChunkX <= chunkX + lushSourceRadius; ++sourceChunkX) {
                for (sourceChunkZ = chunkZ - lushSourceRadius; sourceChunkZ <= chunkZ + lushSourceRadius; ++sourceChunkZ) {
                    this.placeRootedAzaleaTrees(sourceChunkX, sourceChunkZ, chunkX, chunkZ, featureAccess);
                }
            }
        }
        if (FFDWorldgenFeatureProfiler.ENABLED) {
            profileStages[6] = System.nanoTime() - profileStageStart;
            profileStageStart = System.nanoTime();
        }
        if (WorldGenVerticalCaveBiomes.lushBlocks().hasSporeBlossom()) {
            if (profiledAccess != null) {
                profiledAccess.stage(7);
            }
            this.placeSporeBlossoms(chunkX, chunkZ, biomes, featureAccess);
        }
        if (FFDWorldgenFeatureProfiler.ENABLED) {
            profileStages[7] = System.nanoTime() - profileStageStart;
            profileStageStart = System.nanoTime();
        }
        if (profiledAccess != null) {
            profiledAccess.stage(8);
        }
        this.placeClassicVines(chunkX, chunkZ, biomes, featureAccess);
        if (FFDWorldgenFeatureProfiler.ENABLED) {
            profileStages[8] = System.nanoTime() - profileStageStart;
            FFDWorldgenFeatureProfiler.recordVegetation(profileStages, profiledAccess == null ? null : profiledAccess.finish());
        }
    }

    private void placeLargeDripstone(int sourceChunkX, int sourceChunkZ, int targetChunkX, int targetChunkZ, Access access) {
        Random sourceRandom = this.randomForFeature(sourceChunkX, sourceChunkZ, 3, 2);
        int attempts = WorldGenVerticalCaveBiomes.between(sourceRandom, FFDConfig.dripstoneLargeMinAttempts, FFDConfig.dripstoneLargeMaxAttempts);
        for (int attempt = 0; attempt < attempts; ++attempt) {
            LargeDripstonePlan plan;
            int x = (sourceChunkX << 4) + sourceRandom.nextInt(16);
            int y = WorldGenVerticalCaveBiomes.sampleFeatureY(sourceRandom);
            int z = (sourceChunkZ << 4) + sourceRandom.nextInt(16);
            long attemptSeed = sourceRandom.nextLong();
            if (!WorldGenVerticalCaveBiomes.intersectsTargetChunk(x, z, 16, targetChunkX, targetChunkZ) || access.getBiome(x, y, z) != FFDVerticalBiome.DRIPSTONE_CAVES || !WorldGenVerticalCaveBiomes.isPlanningUnderground(access, x, y, z) || (plan = this.planLargeDripstone(access, x, y, z, new FeatureRandom(attemptSeed))) == null) continue;
            LargeDripstonePlacement placement = plan.place(access);
            if (!TRACE_LARGE_DRIPSTONE) continue;
            LOGGER.info("FFD_LARGE_DRIPSTONE source={},{} attempt={} target={},{} fingerprint={} parameters={} expected={} writes={} bits={} downBits={} upBits={}", new Object[]{sourceChunkX, sourceChunkZ, attempt, targetChunkX, targetChunkZ, Long.toUnsignedString(plan.fingerprint, 16), plan.parameters(), placement.expected.cardinality(), placement.writes, Base64.getEncoder().encodeToString(placement.expected.toByteArray()), WorldGenVerticalCaveBiomes.encodeTraceBits(placement.stalactiteExpected), WorldGenVerticalCaveBiomes.encodeTraceBits(placement.stalagmiteExpected)});
        }
    }

    private LargeDripstonePlan planLargeDripstone(Access access, int x, int y, int z, Random random) {
        if (!WorldGenVerticalCaveBiomes.isEmptyOrWater(access.getPlanningState(x, y, z))) {
            return null;
        }
        Column column = this.scanPlanningColumn(access, x, y, z, 30, true);
        if (column == null || column.floor == Integer.MIN_VALUE || column.ceiling == Integer.MIN_VALUE || column.height() < 4) {
            return null;
        }
        int maxRadius = WorldGenVerticalCaveBiomes.clamp((int)((float)column.height() * 0.33f), 3, 16);
        if (maxRadius < 3) {
            return null;
        }
        int radius = WorldGenVerticalCaveBiomes.between(random, 3, maxRadius);
        double stalactiteBluntness = WorldGenVerticalCaveBiomes.randomBetween(random, 0.3, 0.9);
        double stalagmiteBluntness = WorldGenVerticalCaveBiomes.randomBetween(random, 0.4, 1.0);
        double stalactiteScale = WorldGenVerticalCaveBiomes.randomBetween(random, 0.4, 2.0);
        double stalagmiteScale = WorldGenVerticalCaveBiomes.randomBetween(random, 0.4, 2.0);
        WindOffset wind = radius >= 4 && stalactiteBluntness >= 0.6 && stalagmiteBluntness >= 0.6 ? new WindOffset(y, random, radius) : WindOffset.NONE;
        LargeDripstone stalactite = this.fitLargeDripstone(access, x, column.ceiling - 1, z, false, radius, stalactiteBluntness, stalactiteScale, random.nextLong(), wind);
        LargeDripstone stalagmite = this.fitLargeDripstone(access, x, column.floor + 1, z, true, radius, stalagmiteBluntness, stalagmiteScale, random.nextLong(), wind);
        return stalactite == null && stalagmite == null ? null : new LargeDripstonePlan(stalactite, stalagmite, wind);
    }

    private LargeDripstone fitLargeDripstone(Access access, int rootX, int rootY, int rootZ, boolean pointingUp, int originalRadius, double bluntness, double scale, long placementSeed, WindOffset wind) {
        for (int radius = originalRadius; radius > 1; radius /= 2) {
            int candidateY = rootY;
            int tries = Math.min(10, WorldGenVerticalCaveBiomes.largeDripstoneHeightAt(0.0f, radius, scale, bluntness));
            for (int attempt = 0; attempt < tries; ++attempt) {
                int[] offset = wind.offset(rootX, candidateY, rootZ);
                if (WorldGenVerticalCaveBiomes.isLava(access.getPlanningState(offset[0], offset[1], offset[2]))) {
                    return null;
                }
                if (WorldGenVerticalCaveBiomes.circleEmbedded(access, offset[0], offset[1], offset[2], radius)) {
                    return new LargeDripstone(rootX, candidateY, rootZ, pointingUp, radius, bluntness, scale, placementSeed);
                }
                candidateY += pointingUp ? -1 : 1;
            }
        }
        return null;
    }

    private void placeDripstoneClusters(int sourceChunkX, int sourceChunkZ, int targetChunkX, int targetChunkZ, Access access) {
        Random random = this.randomForFeature(sourceChunkX, sourceChunkZ, 4, 7);
        int attempts = WorldGenVerticalCaveBiomes.between(random, FFDConfig.dripstoneClusterMinAttempts, FFDConfig.dripstoneClusterMaxAttempts);
        for (int attempt = 0; attempt < attempts; ++attempt) {
            int x = (sourceChunkX << 4) + random.nextInt(16);
            int y = WorldGenVerticalCaveBiomes.sampleFeatureY(random);
            int z = (sourceChunkZ << 4) + random.nextInt(16);
            if (!WorldGenVerticalCaveBiomes.intersectsTargetChunk(x, z, 8, targetChunkX, targetChunkZ) || access.getBiome(x, y, z) != FFDVerticalBiome.DRIPSTONE_CAVES || !WorldGenVerticalCaveBiomes.isUnderground(access, x, y, z) || !WorldGenVerticalCaveBiomes.isEmptyOrWater(access.getState(x, y, z))) continue;
            int clusterHeight = WorldGenVerticalCaveBiomes.between(random, 3, 6);
            float wetness = WorldGenVerticalCaveBiomes.clampedGaussian(random, 0.1f, 0.3f, 0.1f, 0.9f);
            float density = WorldGenVerticalCaveBiomes.randomBetween(random, 0.3f, 0.7f);
            int radiusX = WorldGenVerticalCaveBiomes.between(random, 2, 8);
            int radiusZ = WorldGenVerticalCaveBiomes.between(random, 2, 8);
            for (int dx = -radiusX; dx <= radiusX; ++dx) {
                for (int dz = -radiusZ; dz <= radiusZ; ++dz) {
                    int columnX = x + dx;
                    int columnZ = z + dz;
                    double chance = WorldGenVerticalCaveBiomes.dripstoneChance(radiusX, radiusZ, dx, dz);
                    this.placeDripstoneClusterColumn(access, columnX, y, columnZ, dx, dz, clusterHeight, density, wetness, chance, random);
                }
            }
        }
    }

    private void placeDripstoneClusterColumn(Access access, int x, int y, int z, int dx, int dz, int clusterHeight, float density, float wetness, double chance, Random random) {
        boolean merge;
        Column column = this.scanColumn(access, x, y, z, 12, false);
        if (column == null || column.floor == Integer.MIN_VALUE && column.ceiling == Integer.MIN_VALUE) {
            return;
        }
        if (column.floor != Integer.MIN_VALUE && random.nextFloat() < wetness && this.canPlaceDripstonePool(access, x, column.floor, z)) {
            access.setState(x, column.floor, z, Blocks.field_150355_j.func_176223_P());
            access.markFluidUpdate(x, column.floor, z);
            --column.floor;
        }
        int stalactiteHeight = 0;
        if (column.ceiling != Integer.MIN_VALUE && random.nextDouble() < chance && !WorldGenVerticalCaveBiomes.isLava(access.getState(x, column.ceiling, z))) {
            this.replaceWithDripstone(access, x, column.ceiling, z, WorldGenVerticalCaveBiomes.between(random, 2, 4), EnumFacing.UP);
            int maxHeight = column.floor == Integer.MIN_VALUE ? clusterHeight : Math.min(clusterHeight, column.ceiling - column.floor);
            stalactiteHeight = WorldGenVerticalCaveBiomes.sampleClusterHeight(random, dx, dz, density, maxHeight);
        }
        int stalagmiteHeight = 0;
        if (column.floor != Integer.MIN_VALUE && random.nextDouble() < chance && !WorldGenVerticalCaveBiomes.isLava(access.getState(x, column.floor, z))) {
            this.replaceWithDripstone(access, x, column.floor, z, WorldGenVerticalCaveBiomes.between(random, 2, 4), EnumFacing.DOWN);
            stalagmiteHeight = column.ceiling == Integer.MIN_VALUE ? WorldGenVerticalCaveBiomes.sampleClusterHeight(random, dx, dz, density, clusterHeight) : Math.max(0, stalactiteHeight + WorldGenVerticalCaveBiomes.between(random, -1, 1));
        }
        int actualStalactite = stalactiteHeight;
        int actualStalagmite = stalagmiteHeight;
        if (column.floor != Integer.MIN_VALUE && column.ceiling != Integer.MIN_VALUE && column.ceiling - stalactiteHeight <= column.floor + stalagmiteHeight) {
            int lowestBottom = Math.max(column.ceiling - stalactiteHeight, column.floor + 1);
            int highestTop = Math.min(column.floor + stalagmiteHeight, column.ceiling - 1);
            int stalactiteBottom = WorldGenVerticalCaveBiomes.between(random, lowestBottom, highestTop + 1);
            int stalagmiteTop = stalactiteBottom - 1;
            actualStalactite = column.ceiling - stalactiteBottom;
            actualStalagmite = stalagmiteTop - column.floor;
        }
        boolean bl = merge = random.nextBoolean() && actualStalactite > 0 && actualStalagmite > 0 && column.height() != Integer.MIN_VALUE && actualStalactite + actualStalagmite == column.height();
        if (column.ceiling != Integer.MIN_VALUE) {
            this.growPointedDripstone(access, x, column.ceiling - 1, z, EnumFacing.DOWN, actualStalactite, merge);
        }
        if (column.floor != Integer.MIN_VALUE) {
            this.growPointedDripstone(access, x, column.floor + 1, z, EnumFacing.UP, actualStalagmite, merge);
        }
    }

    private void placePointedDripstone(int sourceChunkX, int sourceChunkZ, int targetChunkX, int targetChunkZ, Access access) {
        Random random = this.randomForFeature(sourceChunkX, sourceChunkZ, 5, 7);
        int attempts = WorldGenVerticalCaveBiomes.between(random, FFDConfig.dripstonePointedMinAttempts, FFDConfig.dripstonePointedMaxAttempts);
        for (int attempt = 0; attempt < attempts; ++attempt) {
            int originX = (sourceChunkX << 4) + random.nextInt(16);
            int originY = WorldGenVerticalCaveBiomes.sampleFeatureY(random);
            int originZ = (sourceChunkZ << 4) + random.nextInt(16);
            if (!WorldGenVerticalCaveBiomes.intersectsTargetChunk(originX, originZ, 13, targetChunkX, targetChunkZ)) continue;
            int placements = WorldGenVerticalCaveBiomes.between(random, 1, 5);
            for (int placement = 0; placement < placements; ++placement) {
                int x = originX + WorldGenVerticalCaveBiomes.clampedGaussianInt(random, 0.0, 3.0, -10, 10);
                int y = originY + WorldGenVerticalCaveBiomes.clampedGaussianInt(random, 0.0, 0.6, -2, 2);
                int z = originZ + WorldGenVerticalCaveBiomes.clampedGaussianInt(random, 0.0, 3.0, -10, 10);
                if (!WorldGenVerticalCaveBiomes.validY(y) || access.getBiome(x, y, z) != FFDVerticalBiome.DRIPSTONE_CAVES || !WorldGenVerticalCaveBiomes.isUnderground(access, x, y, z)) continue;
                boolean floor = random.nextBoolean();
                EnumFacing searchDirection = floor ? EnumFacing.DOWN : EnumFacing.UP;
                EnumFacing tipDirection = searchDirection.func_176734_d();
                int airY = WorldGenVerticalCaveBiomes.findAirAtSurface(access, x, y, z, searchDirection, 12, true);
                if (airY == Integer.MIN_VALUE || !WorldGenVerticalCaveBiomes.isUnderground(access, x, airY, z)) continue;
                int supportY = airY + searchDirection.func_176730_m().func_177956_o();
                this.createDripstoneBasePatch(access, x, supportY, z, random);
                int height = random.nextFloat() < 0.2f && WorldGenVerticalCaveBiomes.isEmptyOrWater(access.getState(x, airY + tipDirection.func_176730_m().func_177956_o(), z)) ? 2 : 1;
                this.growPointedDripstone(access, x, airY, z, tipDirection, height, false);
            }
        }
    }

    private void placeGlowLichen(int sourceChunkX, int sourceChunkZ, int targetChunkX, int targetChunkZ, Access access) {
        Random random = this.randomForFeature(sourceChunkX, sourceChunkZ, 0, 9);
        int attempts = WorldGenVerticalCaveBiomes.between(random, FFDConfig.lushCaveGlowLichenMinAttempts, FFDConfig.lushCaveGlowLichenMaxAttempts);
        for (int attempt = 0; attempt < attempts; ++attempt) {
            int x = (sourceChunkX << 4) + random.nextInt(16);
            int y = WorldGenVerticalCaveBiomes.sampleFeatureY(random);
            int z = (sourceChunkZ << 4) + random.nextInt(16);
            if (!WorldGenVerticalCaveBiomes.intersectsTargetChunk(x, z, FFDConfig.lushCaveGlowLichenSearchRange + 1, targetChunkX, targetChunkZ) || y > access.getOceanFloorY(x, z) - FFDConfig.glowLichenSurfaceOffset) continue;
            this.placeGlowLichenFeature(access, x, y, z, random);
        }
    }

    private void placeGlowLichenFeature(Access access, int originX, int originY, int originZ, Random random) {
        if (!WorldGenVerticalCaveBiomes.canLichenOccupy(access.getState(originX, originY, originZ))) {
            return;
        }
        EnumFacing[] searchDirections = WorldGenVerticalCaveBiomes.shuffledLichenDirections(random);
        if (this.tryPlaceLichen(access, originX, originY, originZ, searchDirections, searchDirections.length, random)) {
            return;
        }
        EnumFacing[] placements = new EnumFacing[LICHEN_DIRECTIONS.length];
        block0: for (EnumFacing search : searchDirections) {
            int placementCount = 0;
            EnumFacing excluded = search.func_176734_d();
            for (EnumFacing direction : LICHEN_DIRECTIONS) {
                if (direction == excluded) continue;
                placements[placementCount++] = direction;
            }
            WorldGenVerticalCaveBiomes.shuffle(placements, placementCount, random);
            for (int distance = 1; distance <= FFDConfig.lushCaveGlowLichenSearchRange; ++distance) {
                int x = originX + search.func_176730_m().func_177958_n() * distance;
                int y = originY + search.func_176730_m().func_177956_o() * distance;
                int z = originZ + search.func_176730_m().func_177952_p() * distance;
                if (!WorldGenVerticalCaveBiomes.validY(y) || !WorldGenVerticalCaveBiomes.canLichenOccupy(access.getState(x, y, z))) continue block0;
                if (!this.tryPlaceLichen(access, x, y, z, placements, placementCount, random)) continue;
                return;
            }
        }
    }

    private boolean tryPlaceLichen(Access access, int x, int y, int z, EnumFacing[] directions, int directionCount, Random random) {
        for (int index = 0; index < directionCount; ++index) {
            EnumFacing face = directions[index];
            int supportX = x + face.func_176730_m().func_177958_n();
            int supportY = y + face.func_176730_m().func_177956_o();
            int supportZ = z + face.func_176730_m().func_177952_p();
            if (!WorldGenVerticalCaveBiomes.validY(supportY) || !this.isLichenSupport(access.getState(supportX, supportY, supportZ))) continue;
            IBlockState oldState = access.getState(x, y, z);
            int mask = BlockGlowLichen.getFaceMask(oldState) | BlockGlowLichen.faceBit(face);
            boolean waterlogged = BlockGlowLichen.isGlowLichen(oldState) ? BlockGlowLichen.isWaterlogged(oldState) : WorldGenVerticalCaveBiomes.isSourceWater(oldState);
            access.setState(x, y, z, BlockGlowLichen.stateFor(mask, waterlogged));
            if (waterlogged) {
                access.markFluidUpdate(x, y, z);
            }
            if (random.nextFloat() < FFDConfig.lushCaveGlowLichenSpreadChance) {
                this.spreadLichen(access, x, y, z, face, random);
            }
            return true;
        }
        return false;
    }

    private void spreadLichen(Access access, int x, int y, int z, EnumFacing sourceFace, Random random) {
        EnumFacing[] directions = (EnumFacing[])DIRECTIONS.clone();
        WorldGenVerticalCaveBiomes.shuffle(directions, directions.length, random);
        for (EnumFacing direction : directions) {
            if (direction.func_176740_k() == sourceFace.func_176740_k() || !this.trySpreadLichen(access, x, y, z, direction) && !this.trySpreadLichen(access, x + direction.func_176730_m().func_177958_n(), y + direction.func_176730_m().func_177956_o(), z + direction.func_176730_m().func_177952_p(), sourceFace) && !this.trySpreadLichen(access, x + direction.func_176730_m().func_177958_n() + sourceFace.func_176730_m().func_177958_n(), y + direction.func_176730_m().func_177956_o() + sourceFace.func_176730_m().func_177956_o(), z + direction.func_176730_m().func_177952_p() + sourceFace.func_176730_m().func_177952_p(), sourceFace.func_176734_d())) continue;
            return;
        }
    }

    private boolean trySpreadLichen(Access access, int x, int y, int z, EnumFacing face) {
        if (!WorldGenVerticalCaveBiomes.validY(y)) {
            return false;
        }
        IBlockState oldState = access.getState(x, y, z);
        if (!WorldGenVerticalCaveBiomes.canLichenOccupy(oldState) || BlockGlowLichen.hasFace(oldState, face)) {
            return false;
        }
        int supportX = x + face.func_176730_m().func_177958_n();
        int supportY = y + face.func_176730_m().func_177956_o();
        int supportZ = z + face.func_176730_m().func_177952_p();
        if (!WorldGenVerticalCaveBiomes.validY(supportY) || !this.isLichenSupport(access.getState(supportX, supportY, supportZ))) {
            return false;
        }
        boolean waterlogged = BlockGlowLichen.isGlowLichen(oldState) ? BlockGlowLichen.isWaterlogged(oldState) : WorldGenVerticalCaveBiomes.isSourceWater(oldState);
        access.setState(x, y, z, BlockGlowLichen.stateFor(BlockGlowLichen.getFaceMask(oldState) | BlockGlowLichen.faceBit(face), waterlogged));
        if (waterlogged) {
            access.markFluidUpdate(x, y, z);
        }
        return true;
    }

    private void placeCeilingMoss(int sourceChunkX, int sourceChunkZ, int targetChunkX, int targetChunkZ, Access access) {
        Random random = this.randomForFeature(sourceChunkX, sourceChunkZ, 30, 9);
        for (int attempt = 0; attempt < FFDConfig.lushCaveMossCeilingAttempts; ++attempt) {
            int airY;
            int reach;
            int z;
            int x = (sourceChunkX << 4) + random.nextInt(16);
            if (!WorldGenVerticalCaveBiomes.intersectsTargetChunk(x, z = (sourceChunkZ << 4) + random.nextInt(16), reach = FFDConfig.lushCaveMossPatchMaxRadius + 1, targetChunkX, targetChunkZ) || (airY = WorldGenVerticalCaveBiomes.findAirAtSurface(access, x, WorldGenVerticalCaveBiomes.sampleFeatureY(random), z, EnumFacing.UP, 12, false)) == Integer.MIN_VALUE || !WorldGenVerticalCaveBiomes.isLushCaveUnderground(access, x, airY, z)) continue;
            this.placeCeilingMossPatch(access, x, airY, z, random);
        }
    }

    private void placeSurfaceTallGrass(int sourceChunkX, int sourceChunkZ, int targetChunkX, int targetChunkZ, Access access) {
        int sourceX = sourceChunkX << 4;
        int sourceZ = sourceChunkZ << 4;
        double noise = this.biomeInfoNoise.func_151601_a((double)sourceX / 200.0, (double)sourceZ / 200.0);
        if (noise < (double)FFDConfig.lushCaveTallGrassNoiseThreshold) {
            return;
        }
        Random random = this.randomForFeature(sourceChunkX, sourceChunkZ, 29, 9);
        int offset = FFDConfig.lushCaveTallGrassHorizontalOffset;
        for (int candidate = 0; candidate < FFDConfig.lushCaveTallGrassAboveNoiseCount; ++candidate) {
            int originY;
            int originZ;
            int originX;
            if (random.nextInt(FFDConfig.lushCaveTallGrassRarity) != 0 || !WorldGenVerticalCaveBiomes.intersectsTargetChunk(originX = sourceX + random.nextInt(16), originZ = sourceZ + random.nextInt(16), offset, targetChunkX, targetChunkZ) || !WorldGenVerticalCaveBiomes.validY(originY = access.getOceanFloorY(originX, originZ) + 1) || !WorldGenVerticalCaveBiomes.isLushCaveUnderground(access, originX, originY, originZ)) continue;
            for (int attempt = 0; attempt < FFDConfig.lushCaveTallGrassPatchAttempts; ++attempt) {
                int x = originX + WorldGenVerticalCaveBiomes.triangle(random, FFDConfig.lushCaveTallGrassHorizontalOffset);
                int y = originY + WorldGenVerticalCaveBiomes.triangle(random, FFDConfig.lushCaveTallGrassVerticalOffset);
                int z = originZ + WorldGenVerticalCaveBiomes.triangle(random, FFDConfig.lushCaveTallGrassHorizontalOffset);
                WorldGenVerticalCaveBiomes.placeTallGrass(access, x, y, z);
            }
        }
    }

    private void placeCeilingMossPatch(Access access, int originX, int airY, int originZ, Random random) {
        int radiusX = WorldGenVerticalCaveBiomes.between(random, FFDConfig.lushCaveMossPatchMinRadius, FFDConfig.lushCaveMossPatchMaxRadius) + 1;
        int radiusZ = WorldGenVerticalCaveBiomes.between(random, FFDConfig.lushCaveMossPatchMinRadius, FFDConfig.lushCaveMossPatchMaxRadius) + 1;
        HashSet<BlockPos> vegetation = new HashSet<BlockPos>();
        for (int dx = -radiusX; dx <= radiusX; ++dx) {
            for (int dz = -radiusZ; dz <= radiusZ; ++dz) {
                int groundY;
                int z;
                int x;
                int surfaceY;
                if (!WorldGenVerticalCaveBiomes.usePatchColumn(dx, dz, radiusX, radiusZ, random, FFDConfig.lushCaveMossEdgeColumnChance) || (surfaceY = WorldGenVerticalCaveBiomes.findSurfaceNear(access, x = originX + dx, airY, z = originZ + dz, EnumFacing.UP, FFDConfig.lushCaveMossPatchVerticalRange)) == Integer.MIN_VALUE || !WorldGenVerticalCaveBiomes.isUnderground(access, x, surfaceY, z) || !this.isMossReplaceable(access.getState(x, surfaceY + 1, z))) continue;
                int depth = WorldGenVerticalCaveBiomes.between(random, FFDConfig.lushCaveMossCeilingMinDepth, FFDConfig.lushCaveMossCeilingMaxDepth);
                boolean placed = false;
                for (int offset = 1; offset <= depth && surfaceY + offset <= 319 && this.isMossReplaceable(access.getState(x, groundY = surfaceY + offset, z)); ++offset) {
                    access.setState(x, groundY, z, WorldGenVerticalCaveBiomes.lushBlocks().mossBlock());
                    placed = true;
                }
                if (!placed) continue;
                vegetation.add(new BlockPos(x, surfaceY, z));
            }
        }
        if (WorldGenVerticalCaveBiomes.lushBlocks().hasCaveVines()) {
            for (BlockPos pos : vegetation) {
                if (!(random.nextFloat() < FFDConfig.lushCaveMossCeilingVineChance)) continue;
                this.placeCaveVineColumn(access, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), random.nextInt(6) < 5 ? random.nextInt(4) : 1 + random.nextInt(7), random);
            }
        }
    }

    private void placeFloorMoss(int sourceChunkX, int sourceChunkZ, int targetChunkX, int targetChunkZ, Access access) {
        Random random = this.randomForFeature(sourceChunkX, sourceChunkZ, 33, 9);
        for (int attempt = 0; attempt < FFDConfig.lushCaveMossFloorAttempts; ++attempt) {
            int airY;
            int reach;
            int z;
            int x = (sourceChunkX << 4) + random.nextInt(16);
            if (!WorldGenVerticalCaveBiomes.intersectsTargetChunk(x, z = (sourceChunkZ << 4) + random.nextInt(16), reach = FFDConfig.lushCaveMossPatchMaxRadius + 1, targetChunkX, targetChunkZ) || (airY = WorldGenVerticalCaveBiomes.findAirAtSurface(access, x, WorldGenVerticalCaveBiomes.sampleFeatureY(random), z, EnumFacing.DOWN, 12, false)) == Integer.MIN_VALUE || !WorldGenVerticalCaveBiomes.isLushCaveUnderground(access, x, airY, z)) continue;
            this.placeFloorMossPatch(access, x, airY, z, random);
        }
    }

    private void placeFloorMossPatch(Access access, int originX, int airY, int originZ, Random random) {
        int radiusX = WorldGenVerticalCaveBiomes.between(random, FFDConfig.lushCaveMossPatchMinRadius, FFDConfig.lushCaveMossPatchMaxRadius) + 1;
        int radiusZ = WorldGenVerticalCaveBiomes.between(random, FFDConfig.lushCaveMossPatchMinRadius, FFDConfig.lushCaveMossPatchMaxRadius) + 1;
        HashSet<BlockPos> vegetation = new HashSet<BlockPos>();
        for (int dx = -radiusX; dx <= radiusX; ++dx) {
            for (int dz = -radiusZ; dz <= radiusZ; ++dz) {
                int z;
                int x;
                int surfaceY;
                if (!WorldGenVerticalCaveBiomes.usePatchColumn(dx, dz, radiusX, radiusZ, random, FFDConfig.lushCaveMossEdgeColumnChance) || (surfaceY = WorldGenVerticalCaveBiomes.findSurfaceNear(access, x = originX + dx, airY, z = originZ + dz, EnumFacing.DOWN, FFDConfig.lushCaveMossPatchVerticalRange)) == Integer.MIN_VALUE || !WorldGenVerticalCaveBiomes.isUnderground(access, x, surfaceY, z) || !this.isMossReplaceable(access.getState(x, surfaceY - 1, z))) continue;
                access.setState(x, surfaceY - 1, z, WorldGenVerticalCaveBiomes.lushBlocks().mossBlock());
                vegetation.add(new BlockPos(x, surfaceY, z));
            }
        }
        for (BlockPos pos : vegetation) {
            if (!(random.nextFloat() < FFDConfig.lushCaveMossFloorVegetationChance)) continue;
            WorldGenVerticalCaveBiomes.placeMossVegetation(access, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), random);
        }
    }

    private void placeLushClay(int sourceChunkX, int sourceChunkZ, int targetChunkX, int targetChunkZ, Access access) {
        Random random = this.randomForFeature(sourceChunkX, sourceChunkZ, 32, 9);
        for (int attempt = 0; attempt < FFDConfig.lushCaveClayAttempts; ++attempt) {
            int airY;
            int reach;
            int z;
            int x = (sourceChunkX << 4) + random.nextInt(16);
            if (!WorldGenVerticalCaveBiomes.intersectsTargetChunk(x, z = (sourceChunkZ << 4) + random.nextInt(16), reach = FFDConfig.lushCaveClayPatchMaxRadius + 1, targetChunkX, targetChunkZ) || (airY = WorldGenVerticalCaveBiomes.findAirAtSurface(access, x, WorldGenVerticalCaveBiomes.sampleFeatureY(random), z, EnumFacing.DOWN, 12, false)) == Integer.MIN_VALUE || !WorldGenVerticalCaveBiomes.isLushCaveUnderground(access, x, airY, z)) continue;
            this.placeClayPatch(access, x, airY, z, random);
        }
    }

    private void placeClayPatch(Access access, int originX, int airY, int originZ, Random random) {
        int chance;
        boolean waterPool = random.nextInt(100) < FFDConfig.lushCaveWaterPoolChance;
        int radiusX = WorldGenVerticalCaveBiomes.between(random, FFDConfig.lushCaveClayPatchMinRadius, FFDConfig.lushCaveClayPatchMaxRadius) + 1;
        int radiusZ = WorldGenVerticalCaveBiomes.between(random, FFDConfig.lushCaveClayPatchMinRadius, FFDConfig.lushCaveClayPatchMaxRadius) + 1;
        int verticalRange = waterPool ? FFDConfig.lushCaveWaterClayVerticalRange : FFDConfig.lushCaveDryClayVerticalRange;
        ArrayList<BlockPos> surface = new ArrayList<BlockPos>();
        for (int dx = -radiusX; dx <= radiusX; ++dx) {
            for (int dz = -radiusZ; dz <= radiusZ; ++dz) {
                int depth;
                int groundY;
                int z;
                int x;
                int surfaceY;
                if (!WorldGenVerticalCaveBiomes.usePatchColumn(dx, dz, radiusX, radiusZ, random, FFDConfig.lushCaveClayEdgeColumnChance) || (surfaceY = WorldGenVerticalCaveBiomes.findSurfaceNear(access, x = originX + dx, airY, z = originZ + dz, EnumFacing.DOWN, verticalRange)) == Integer.MIN_VALUE || !WorldGenVerticalCaveBiomes.isUnderground(access, x, surfaceY, z) || !this.placeClayGround(access, x, groundY = surfaceY - 1, z, depth = FFDConfig.lushCaveClayPatchDepth + (random.nextFloat() < FFDConfig.lushCaveClayExtraBottomChance ? 1 : 0))) continue;
                surface.add(new BlockPos(x, groundY, z));
            }
        }
        ArrayList<BlockPos> vegetationSurface = surface;
        if (waterPool) {
            vegetationSurface = new ArrayList();
            for (BlockPos pos : surface) {
                if (WorldGenVerticalCaveBiomes.isClaySurfaceExposed(access, pos)) continue;
                vegetationSurface.add(pos);
            }
            for (BlockPos pos : vegetationSurface) {
                access.setState(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), Blocks.field_150355_j.func_176223_P());
                access.markFluidUpdate(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            }
        }
        int n = chance = waterPool ? FFDConfig.lushCaveWaterDripleafChance : FFDConfig.lushCaveDryDripleafChance;
        if (WorldGenVerticalCaveBiomes.lushBlocks().hasDripleaf() && chance > 0) {
            for (BlockPos pos : vegetationSurface) {
                if (random.nextInt(100) >= chance) continue;
                WorldGenVerticalCaveBiomes.placeDripleaf(access, pos.func_177958_n(), waterPool ? pos.func_177956_o() : pos.func_177956_o() + 1, pos.func_177952_p(), random);
            }
        }
    }

    private void placeCaveVines(int chunkX, int chunkZ, FFDVerticalBiomeData biomes, Access access) {
        Random random = this.randomForFeature(chunkX, chunkZ, 31, 9);
        for (int attempt = 0; attempt < FFDConfig.lushCaveVineAttempts; ++attempt) {
            int x = (chunkX << 4) + random.nextInt(16);
            int z = (chunkZ << 4) + random.nextInt(16);
            int airY = WorldGenVerticalCaveBiomes.findAirAtSurface(access, x, WorldGenVerticalCaveBiomes.sampleFeatureY(random), z, EnumFacing.UP, 12, false);
            if (airY == Integer.MIN_VALUE || !WorldGenVerticalCaveBiomes.isLushCaveUnderground(access, x, airY, z)) continue;
            int distribution = random.nextInt(15);
            int bodyLength = distribution < 2 ? random.nextInt(20) : (distribution < 5 ? random.nextInt(3) : random.nextInt(7));
            this.placeCaveVineColumn(access, x, airY, z, bodyLength, random);
        }
    }

    private void placeCaveVineColumn(Access access, int x, int startY, int z, int bodyLength, Random random) {
        int offset;
        int length = bodyLength + 1;
        int placed = 0;
        for (offset = 0; offset < length && startY - offset >= -64 && WorldGenVerticalCaveBiomes.isAir(access.getState(x, startY - offset, z)); ++offset) {
            ++placed;
        }
        for (offset = 0; offset < placed; ++offset) {
            boolean tip = offset == placed - 1;
            boolean berries = random.nextInt(5) == 0;
            IBlockState state = WorldGenVerticalCaveBiomes.lushBlocks().caveVines(tip, berries);
            access.setState(x, startY - offset, z, state);
        }
    }

    private void placeRootedAzaleaTrees(int sourceChunkX, int sourceChunkZ, int targetChunkX, int targetChunkZ, Access access) {
        Random random = this.randomForFeature(sourceChunkX, sourceChunkZ, 34, 9);
        int attempts = WorldGenVerticalCaveBiomes.between(random, FFDConfig.lushCaveAzaleaTreeMin, FFDConfig.lushCaveAzaleaTreeMax);
        for (int attempt = 0; attempt < attempts; ++attempt) {
            int airY;
            int reach;
            int z;
            int x = (sourceChunkX << 4) + random.nextInt(16);
            if (!WorldGenVerticalCaveBiomes.intersectsTargetChunk(x, z = (sourceChunkZ << 4) + random.nextInt(16), reach = Math.max(8, Math.max(FFDConfig.lushCaveRootRadius, FFDConfig.lushCaveHangingRootRadius) + 3), targetChunkX, targetChunkZ) || (airY = WorldGenVerticalCaveBiomes.findAirAtSurface(access, x, WorldGenVerticalCaveBiomes.sampleFeatureY(random), z, EnumFacing.UP, 12, false)) == Integer.MIN_VALUE || !WorldGenVerticalCaveBiomes.isLushCaveUnderground(access, x, airY, z)) continue;
            this.placeRootedAzaleaTree(access, x, airY, z, random);
        }
    }

    private void placeRootedAzaleaTree(Access access, int originX, int originY, int originZ, Random random) {
        if (!WorldGenVerticalCaveBiomes.isAir(access.getState(originX, originY, originZ))) {
            return;
        }
        int maxY = Math.min(318, originY + FFDConfig.lushCaveRootColumnMaxHeight);
        for (int treeY = originY + 1; treeY <= maxY; ++treeY) {
            if (!WorldGenVerticalCaveBiomes.isAllowedTreePosition(access, originX, treeY, originZ) || !WorldGenVerticalCaveBiomes.hasRequiredTreeSpace(access, originX, treeY, originZ) || !WorldGenVerticalCaveBiomes.placeAzaleaTree(access, originX, treeY, originZ, random)) continue;
            this.placeRootedDirtColumn(access, originX, originY, originZ, treeY - 1, random);
            WorldGenVerticalCaveBiomes.placeHangingRoots(access, originX, originY, originZ, random);
            return;
        }
    }

    private void placeSporeBlossoms(int chunkX, int chunkZ, FFDVerticalBiomeData biomes, Access access) {
        Random random = this.randomForFeature(chunkX, chunkZ, 35, 9);
        for (int attempt = 0; attempt < FFDConfig.lushCaveSporeBlossomAttempts; ++attempt) {
            int x = (chunkX << 4) + random.nextInt(16);
            int z = (chunkZ << 4) + random.nextInt(16);
            int airY = WorldGenVerticalCaveBiomes.findAirAtSurface(access, x, WorldGenVerticalCaveBiomes.sampleFeatureY(random), z, EnumFacing.UP, 12, false);
            if (airY == Integer.MIN_VALUE || !WorldGenVerticalCaveBiomes.isAir(access.getState(x, airY, z)) || !WorldGenVerticalCaveBiomes.isLushCaveUnderground(access, x, airY, z)) continue;
            access.setState(x, airY, z, WorldGenVerticalCaveBiomes.lushBlocks().sporeBlossom());
        }
    }

    private void placeClassicVines(int chunkX, int chunkZ, FFDVerticalBiomeData biomes, Access access) {
        Random random = this.randomForFeature(chunkX, chunkZ, 36, 9);
        block0: for (int attempt = 0; attempt < FFDConfig.lushCaveClassicVineAttempts; ++attempt) {
            int z;
            int y;
            int x = (chunkX << 4) + random.nextInt(16);
            if (!WorldGenVerticalCaveBiomes.isLushCaveUnderground(access, x, y = WorldGenVerticalCaveBiomes.sampleFeatureY(random), z = (chunkZ << 4) + random.nextInt(16)) || !WorldGenVerticalCaveBiomes.isAir(access.getState(x, y, z))) continue;
            for (EnumFacing face : EnumFacing.Plane.HORIZONTAL) {
                int supportZ;
                int supportY;
                int supportX = x + face.func_176730_m().func_177958_n();
                if (access.getFaceShape(supportX, supportY = y + face.func_176730_m().func_177956_o(), supportZ = z + face.func_176730_m().func_177952_p(), face.func_176734_d()) != BlockFaceShape.SOLID) continue;
                access.setState(x, y, z, Blocks.field_150395_bd.func_176223_P().func_177226_a((IProperty)BlockVine.func_176267_a((EnumFacing)face), (Comparable)Boolean.valueOf(true)));
                continue block0;
            }
        }
    }

    private static int findAirAtSurface(Access access, int x, int startY, int z, EnumFacing searchDirection, int maxSteps, boolean allowWater) {
        if (!WorldGenVerticalCaveBiomes.validY(startY) || !WorldGenVerticalCaveBiomes.isSearchSpace(access.getState(x, startY, z), allowWater)) {
            return Integer.MIN_VALUE;
        }
        int y = startY;
        for (int step = 0; step < maxSteps; ++step) {
            int supportY = y + searchDirection.func_176730_m().func_177956_o();
            if (!WorldGenVerticalCaveBiomes.validY(supportY)) {
                return Integer.MIN_VALUE;
            }
            IBlockState support = access.getState(x, supportY, z);
            if (WorldGenVerticalCaveBiomes.isSolid(support)) {
                return y;
            }
            if (!WorldGenVerticalCaveBiomes.isSearchSpace(support, allowWater)) {
                return Integer.MIN_VALUE;
            }
            y = supportY;
        }
        return Integer.MIN_VALUE;
    }

    private static int findSurfaceNear(Access access, int x, int startY, int z, EnumFacing direction, int range) {
        int offset;
        int y = WorldGenVerticalCaveBiomes.clamp(startY, -63, 318);
        for (offset = 0; offset < range && WorldGenVerticalCaveBiomes.validY(y) && WorldGenVerticalCaveBiomes.isAir(access.getState(x, y, z)); ++offset) {
            y += direction.func_176730_m().func_177956_o();
        }
        for (offset = 0; offset < range && WorldGenVerticalCaveBiomes.validY(y) && !WorldGenVerticalCaveBiomes.isAir(access.getState(x, y, z)); ++offset) {
            y -= direction.func_176730_m().func_177956_o();
        }
        int supportY = y + direction.func_176730_m().func_177956_o();
        return WorldGenVerticalCaveBiomes.validY(y) && WorldGenVerticalCaveBiomes.validY(supportY) && WorldGenVerticalCaveBiomes.isAir(access.getState(x, y, z)) && WorldGenVerticalCaveBiomes.isSolid(access.getState(x, supportY, z)) ? y : Integer.MIN_VALUE;
    }

    private Column scanColumn(Access access, int x, int y, int z, int range, boolean requireBaseBoundary) {
        IBlockState state;
        int step;
        if (!WorldGenVerticalCaveBiomes.isEmptyOrWater(access.getState(x, y, z))) {
            return null;
        }
        int floor = Integer.MIN_VALUE;
        int ceiling = Integer.MIN_VALUE;
        for (step = 1; step <= range && y - step >= -64; ++step) {
            state = access.getState(x, y - step, z);
            if (WorldGenVerticalCaveBiomes.isEmptyOrWater(state)) continue;
            if (requireBaseBoundary && !this.isDripstoneBase(state) && !WorldGenVerticalCaveBiomes.isLava(state)) break;
            floor = y - step;
            break;
        }
        for (step = 1; step <= range && y + step <= 319; ++step) {
            state = access.getState(x, y + step, z);
            if (WorldGenVerticalCaveBiomes.isEmptyOrWater(state)) continue;
            if (requireBaseBoundary && !this.isDripstoneBase(state) && !WorldGenVerticalCaveBiomes.isLava(state)) break;
            ceiling = y + step;
            break;
        }
        return floor == Integer.MIN_VALUE && ceiling == Integer.MIN_VALUE ? null : new Column(floor, ceiling);
    }

    private Column scanPlanningColumn(Access access, int x, int y, int z, int range, boolean requireBaseBoundary) {
        IBlockState state;
        int step;
        if (!WorldGenVerticalCaveBiomes.isEmptyOrWater(access.getPlanningState(x, y, z))) {
            return null;
        }
        int floor = Integer.MIN_VALUE;
        int ceiling = Integer.MIN_VALUE;
        for (step = 1; step <= range && y - step >= -64; ++step) {
            state = access.getPlanningState(x, y - step, z);
            if (WorldGenVerticalCaveBiomes.isEmptyOrWater(state)) continue;
            if (requireBaseBoundary && !this.isDripstoneBase(state) && !WorldGenVerticalCaveBiomes.isLava(state)) break;
            floor = y - step;
            break;
        }
        for (step = 1; step <= range && y + step <= 319; ++step) {
            state = access.getPlanningState(x, y + step, z);
            if (WorldGenVerticalCaveBiomes.isEmptyOrWater(state)) continue;
            if (requireBaseBoundary && !this.isDripstoneBase(state) && !WorldGenVerticalCaveBiomes.isLava(state)) break;
            ceiling = y + step;
            break;
        }
        return floor == Integer.MIN_VALUE && ceiling == Integer.MIN_VALUE ? null : new Column(floor, ceiling);
    }

    private boolean canPlaceDripstonePool(Access access, int x, int y, int z) {
        IBlockState state = access.getState(x, y, z);
        if (WorldGenVerticalCaveBiomes.isSourceWater(state) || this.stones.isDripstoneBlock(state) || this.stones.isPointedDripstone(state) || WorldGenVerticalCaveBiomes.isSourceWater(access.getState(x, y + 1, z))) {
            return false;
        }
        for (EnumFacing facing : EnumFacing.Plane.HORIZONTAL) {
            if (this.canBorderWater(access.getState(x + facing.func_176730_m().func_177958_n(), y, z + facing.func_176730_m().func_177952_p()))) continue;
            return false;
        }
        return this.canBorderWater(access.getState(x, y - 1, z));
    }

    private boolean canBorderWater(IBlockState state) {
        return this.isDripstoneBase(state) || WorldGenVerticalCaveBiomes.isSourceWater(state);
    }

    private static int sampleClusterHeight(Random random, int dx, int dz, float density, int maxHeight) {
        if (maxHeight <= 0 || random.nextFloat() > density) {
            return 0;
        }
        int distance = Math.abs(dx) + Math.abs(dz);
        double mean = WorldGenVerticalCaveBiomes.clampedMap(distance, 0.0, 8.0, (double)maxHeight / 2.0, 0.0);
        return (int)WorldGenVerticalCaveBiomes.clampedGaussian(random, (float)mean, 3.0f, 0.0f, maxHeight);
    }

    private static double dripstoneChance(int radiusX, int radiusZ, int dx, int dz) {
        int distance = Math.min(radiusX - Math.abs(dx), radiusZ - Math.abs(dz));
        return WorldGenVerticalCaveBiomes.clampedMap(distance, 0.0, 3.0, 0.1, 1.0);
    }

    private void replaceWithDripstone(Access access, int x, int y, int z, int count, EnumFacing direction) {
        for (int offset = 0; offset < count; ++offset) {
            int targetY = y + direction.func_176730_m().func_177956_o() * offset;
            if (!WorldGenVerticalCaveBiomes.validY(targetY) || !this.isDripstoneReplaceable(access.getState(x, targetY, z))) {
                return;
            }
            access.setState(x, targetY, z, this.stones.dripstoneBlock());
        }
    }

    private void createDripstoneBasePatch(Access access, int x, int y, int z, Random random) {
        this.placeDripstoneBase(access, x, y, z);
        for (EnumFacing facing : EnumFacing.Plane.HORIZONTAL) {
            if (random.nextFloat() > 0.7f) continue;
            int x2 = x + facing.func_176730_m().func_177958_n();
            int y2 = y + facing.func_176730_m().func_177956_o();
            int z2 = z + facing.func_176730_m().func_177952_p();
            this.placeDripstoneBase(access, x2, y2, z2);
            if (random.nextFloat() > 0.5f) continue;
            EnumFacing spread2 = DIRECTIONS[random.nextInt(DIRECTIONS.length)];
            int x3 = x2 + spread2.func_176730_m().func_177958_n();
            int y3 = y2 + spread2.func_176730_m().func_177956_o();
            int z3 = z2 + spread2.func_176730_m().func_177952_p();
            this.placeDripstoneBase(access, x3, y3, z3);
            if (!(random.nextFloat() <= 0.5f)) continue;
            EnumFacing spread3 = DIRECTIONS[random.nextInt(DIRECTIONS.length)];
            this.placeDripstoneBase(access, x3 + spread3.func_176730_m().func_177958_n(), y3 + spread3.func_176730_m().func_177956_o(), z3 + spread3.func_176730_m().func_177952_p());
        }
    }

    private void placeDripstoneBase(Access access, int x, int y, int z) {
        if (WorldGenVerticalCaveBiomes.validY(y) && this.isDripstoneReplaceable(access.getState(x, y, z))) {
            access.setState(x, y, z, this.stones.dripstoneBlock());
        }
    }

    private void growPointedDripstone(Access access, int x, int y, int z, EnumFacing direction, int height, boolean mergedTip) {
        if (height <= 0 || !this.isDripstoneBase(access.getState(x - direction.func_176730_m().func_177958_n(), y - direction.func_176730_m().func_177956_o(), z - direction.func_176730_m().func_177952_p()))) {
            return;
        }
        ArrayList<BlockPointedDripstone.Thickness> states = new ArrayList<BlockPointedDripstone.Thickness>();
        if (height >= 3) {
            states.add(BlockPointedDripstone.Thickness.BASE);
            for (int i = 0; i < height - 3; ++i) {
                states.add(BlockPointedDripstone.Thickness.MIDDLE);
            }
        }
        if (height >= 2) {
            states.add(BlockPointedDripstone.Thickness.FRUSTUM);
        }
        states.add(mergedTip ? BlockPointedDripstone.Thickness.TIP_MERGE : BlockPointedDripstone.Thickness.TIP);
        for (int index = 0; index < states.size(); ++index) {
            int targetX = x + direction.func_176730_m().func_177958_n() * index;
            int targetY = y + direction.func_176730_m().func_177956_o() * index;
            int targetZ = z + direction.func_176730_m().func_177952_p() * index;
            if (!WorldGenVerticalCaveBiomes.validY(targetY) || !WorldGenVerticalCaveBiomes.isAir(access.getState(targetX, targetY, targetZ))) {
                return;
            }
            IBlockState pointed = this.stones.pointedDripstone(direction, ((BlockPointedDripstone.Thickness)((Object)states.get(index))).func_176610_l());
            if (pointed == null) {
                return;
            }
            access.setState(targetX, targetY, targetZ, pointed);
        }
    }

    private static void placeMossVegetation(Access access, int x, int y, int z, Random random) {
        if (!WorldGenVerticalCaveBiomes.isAir(access.getState(x, y, z))) {
            return;
        }
        int choice = random.nextInt(96);
        if (choice < 4) {
            if (WorldGenVerticalCaveBiomes.lushBlocks().hasAzalea()) {
                access.setState(x, y, z, WorldGenVerticalCaveBiomes.lushBlocks().azalea(true));
            }
        } else if (choice < 11) {
            if (WorldGenVerticalCaveBiomes.lushBlocks().hasAzalea()) {
                access.setState(x, y, z, WorldGenVerticalCaveBiomes.lushBlocks().azalea(false));
            }
        } else if (choice < 36) {
            access.setState(x, y, z, WorldGenVerticalCaveBiomes.lushBlocks().mossCarpet());
        } else if (choice < 86) {
            access.setState(x, y, z, Blocks.field_150329_H.func_176223_P().func_177226_a((IProperty)BlockTallGrass.field_176497_a, (Comparable)BlockTallGrass.EnumType.GRASS));
        } else if (y + 1 <= 319 && WorldGenVerticalCaveBiomes.isAir(access.getState(x, y + 1, z))) {
            access.setState(x, y, z, Blocks.field_150398_cm.func_176223_P().func_177226_a((IProperty)BlockDoublePlant.field_176493_a, (Comparable)BlockDoublePlant.EnumPlantType.GRASS).func_177226_a((IProperty)BlockDoublePlant.field_176492_b, (Comparable)BlockDoublePlant.EnumBlockHalf.LOWER));
            access.setState(x, y + 1, z, Blocks.field_150398_cm.func_176223_P().func_177226_a((IProperty)BlockDoublePlant.field_176493_a, (Comparable)BlockDoublePlant.EnumPlantType.GRASS).func_177226_a((IProperty)BlockDoublePlant.field_176492_b, (Comparable)BlockDoublePlant.EnumBlockHalf.UPPER));
        }
    }

    private static void placeTallGrass(Access access, int x, int y, int z) {
        if (!(WorldGenVerticalCaveBiomes.validY(y) && WorldGenVerticalCaveBiomes.validY(y + 1) && WorldGenVerticalCaveBiomes.isAir(access.getState(x, y, z)) && WorldGenVerticalCaveBiomes.isAir(access.getState(x, y + 1, z)) && WorldGenVerticalCaveBiomes.supportsVegetation(access.getState(x, y - 1, z)))) {
            return;
        }
        access.setState(x, y, z, Blocks.field_150398_cm.func_176223_P().func_177226_a((IProperty)BlockDoublePlant.field_176493_a, (Comparable)BlockDoublePlant.EnumPlantType.GRASS).func_177226_a((IProperty)BlockDoublePlant.field_176492_b, (Comparable)BlockDoublePlant.EnumBlockHalf.LOWER));
        access.setState(x, y + 1, z, Blocks.field_150398_cm.func_176223_P().func_177226_a((IProperty)BlockDoublePlant.field_176493_a, (Comparable)BlockDoublePlant.EnumPlantType.GRASS).func_177226_a((IProperty)BlockDoublePlant.field_176492_b, (Comparable)BlockDoublePlant.EnumBlockHalf.UPPER));
    }

    private static boolean supportsVegetation(IBlockState state) {
        Block block = state.func_177230_c();
        return block == Blocks.field_150349_c || block == Blocks.field_150346_d || block == Blocks.field_150391_bh || block == Blocks.field_150458_ak || WorldGenVerticalCaveBiomes.lushBlocks().isMossBlock(state) || WorldGenVerticalCaveBiomes.lushBlocks().isRootedDirt(state);
    }

    private boolean placeClayGround(Access access, int x, int y, int z, int depth) {
        boolean placed = false;
        for (int offset = 0; offset < depth && y - offset >= -64; ++offset) {
            int groundY = y - offset;
            IBlockState state = access.getState(x, groundY, z);
            if (state.func_177230_c() == Blocks.field_150435_aG) {
                return true;
            }
            if (!this.isLushGroundReplaceable(state)) {
                return placed;
            }
            access.setState(x, groundY, z, Blocks.field_150435_aG.func_176223_P());
            placed = true;
        }
        return placed;
    }

    private static boolean isClaySurfaceExposed(Access access, BlockPos pos) {
        if (!WorldGenVerticalCaveBiomes.isSolid(access.getState(pos.func_177958_n(), pos.func_177956_o() - 1, pos.func_177952_p()))) {
            return true;
        }
        for (EnumFacing face : EnumFacing.Plane.HORIZONTAL) {
            if (WorldGenVerticalCaveBiomes.isSolid(access.getState(pos.func_177958_n() + face.func_176730_m().func_177958_n(), pos.func_177956_o(), pos.func_177952_p() + face.func_176730_m().func_177952_p()))) continue;
            return true;
        }
        return false;
    }

    private static void placeDripleaf(Access access, int x, int baseY, int z, Random random) {
        int offset;
        int stemHeight;
        if (!(WorldGenVerticalCaveBiomes.validY(baseY) && WorldGenVerticalCaveBiomes.isDripleafGround(access.getState(x, baseY - 1, z)) && WorldGenVerticalCaveBiomes.isPlantSpace(access.getState(x, baseY, z)))) {
            return;
        }
        EnumFacing facing = EnumFacing.func_176731_b((int)random.nextInt(4));
        if (random.nextInt(5) == 0) {
            if (baseY + 1 > 319 || !WorldGenVerticalCaveBiomes.isPlantSpace(access.getState(x, baseY + 1, z))) {
                return;
            }
            IBlockState lowerOld = access.getState(x, baseY, z);
            IBlockState upperOld = access.getState(x, baseY + 1, z);
            IBlockState lower = WorldGenVerticalCaveBiomes.lushBlocks().smallDripleaf(facing, BlockDoublePlant.EnumBlockHalf.LOWER, WorldGenVerticalCaveBiomes.isSourceWater(lowerOld));
            IBlockState upper = WorldGenVerticalCaveBiomes.lushBlocks().smallDripleaf(facing, BlockDoublePlant.EnumBlockHalf.UPPER, WorldGenVerticalCaveBiomes.isSourceWater(upperOld));
            access.setState(x, baseY, z, lower);
            access.setState(x, baseY + 1, z, upper);
            if (WorldGenVerticalCaveBiomes.isSourceWater(lowerOld)) {
                access.markFluidUpdate(x, baseY, z);
            }
            if (WorldGenVerticalCaveBiomes.isSourceWater(upperOld)) {
                access.markFluidUpdate(x, baseY + 1, z);
            }
            return;
        }
        int n = stemHeight = random.nextInt(3) < 2 ? random.nextInt(5) : 0;
        if (baseY + stemHeight > 319) {
            return;
        }
        for (offset = 0; offset <= stemHeight; ++offset) {
            if (WorldGenVerticalCaveBiomes.isPlantSpace(access.getState(x, baseY + offset, z))) continue;
            return;
        }
        for (offset = 0; offset < stemHeight; ++offset) {
            IBlockState oldState = access.getState(x, baseY + offset, z);
            boolean waterlogged = WorldGenVerticalCaveBiomes.isSourceWater(oldState);
            access.setState(x, baseY + offset, z, WorldGenVerticalCaveBiomes.lushBlocks().bigDripleafStem(facing, waterlogged));
            if (!waterlogged) continue;
            access.markFluidUpdate(x, baseY + offset, z);
        }
        IBlockState oldHead = access.getState(x, baseY + stemHeight, z);
        boolean waterloggedHead = WorldGenVerticalCaveBiomes.isSourceWater(oldHead);
        access.setState(x, baseY + stemHeight, z, WorldGenVerticalCaveBiomes.lushBlocks().bigDripleaf(facing, waterloggedHead));
        if (waterloggedHead) {
            access.markFluidUpdate(x, baseY + stemHeight, z);
        }
    }

    private static boolean isAllowedTreePosition(Access access, int x, int y, int z) {
        return WorldGenVerticalCaveBiomes.validY(y) && WorldGenVerticalCaveBiomes.isTreeReplaceable(access.getState(x, y, z)) && WorldGenVerticalCaveBiomes.supportsVegetation(access.getState(x, y - 1, z));
    }

    private static boolean hasRequiredTreeSpace(Access access, int x, int treeY, int z) {
        for (int offset = 1; offset <= FFDConfig.lushCaveRequiredVerticalSpaceForTree; ++offset) {
            int y = treeY + offset;
            if (y > 319) {
                return false;
            }
            IBlockState state = access.getState(x, y, z);
            if (WorldGenVerticalCaveBiomes.isAir(state) || offset + 1 <= FFDConfig.lushCaveAllowedVerticalWaterForTree && state.func_185904_a() == Material.field_151586_h) continue;
            return false;
        }
        return true;
    }

    private static boolean placeAzaleaTree(Access access, int baseX, int baseY, int baseZ, Random random) {
        int height = 4 + random.nextInt(3);
        EnumFacing bend = EnumFacing.func_176731_b((int)random.nextInt(4));
        ArrayList<BlockPos> logs = new ArrayList<BlockPos>();
        ArrayList<BlockPos> foliagePoints = new ArrayList<BlockPos>();
        BlockPos cursor = new BlockPos(baseX, baseY, baseZ);
        int logHeight = height - 1;
        for (int index = 0; index <= logHeight; ++index) {
            if (index + 1 >= logHeight + random.nextInt(2)) {
                cursor = cursor.func_177972_a(bend);
            }
            logs.add(cursor);
            if (index >= 3) {
                foliagePoints.add(cursor);
            }
            cursor = cursor.func_177984_a();
        }
        int bendLength = 1 + random.nextInt(2);
        for (int index = 0; index <= bendLength; ++index) {
            logs.add(cursor);
            foliagePoints.add(cursor);
            cursor = cursor.func_177972_a(bend);
        }
        for (BlockPos log : logs) {
            if (WorldGenVerticalCaveBiomes.validY(log.func_177956_o()) && WorldGenVerticalCaveBiomes.isTreeReplaceable(access.getState(log.func_177958_n(), log.func_177956_o(), log.func_177952_p()))) continue;
            return false;
        }
        if (WorldGenVerticalCaveBiomes.lushBlocks().hasRootedDirt()) {
            access.setState(baseX, baseY - 1, baseZ, WorldGenVerticalCaveBiomes.lushBlocks().rootedDirt());
        }
        for (BlockPos log : logs) {
            access.setState(log.func_177958_n(), log.func_177956_o(), log.func_177952_p(), WorldGenVerticalCaveBiomes.oakLog());
        }
        for (BlockPos foliage : foliagePoints) {
            WorldGenVerticalCaveBiomes.placeRandomFoliage(access, random, foliage);
        }
        return true;
    }

    private static void placeRandomFoliage(Access access, Random random, BlockPos origin) {
        for (int attempt = 0; attempt < 50; ++attempt) {
            int x = origin.func_177958_n() + random.nextInt(3) - random.nextInt(3);
            int y = origin.func_177956_o() + random.nextInt(2) - random.nextInt(2);
            int z = origin.func_177952_p() + random.nextInt(3) - random.nextInt(3);
            if (!WorldGenVerticalCaveBiomes.validY(y) || !WorldGenVerticalCaveBiomes.isTreeReplaceable(access.getState(x, y, z))) continue;
            access.setState(x, y, z, WorldGenVerticalCaveBiomes.lushBlocks().azaleaLeaves(random.nextInt(4) == 0));
        }
    }

    private void placeRootedDirtColumn(Access access, int originX, int originY, int originZ, int targetY, Random random) {
        if (!WorldGenVerticalCaveBiomes.lushBlocks().hasRootedDirt()) {
            return;
        }
        for (int y = originY; y < targetY; ++y) {
            for (int attempt = 0; attempt < FFDConfig.lushCaveRootPlacementAttempts; ++attempt) {
                int z;
                int x = originX + random.nextInt(FFDConfig.lushCaveRootRadius) - random.nextInt(FFDConfig.lushCaveRootRadius);
                if (!this.isRootReplaceable(access.getState(x, y, z = originZ + random.nextInt(FFDConfig.lushCaveRootRadius) - random.nextInt(FFDConfig.lushCaveRootRadius)))) continue;
                access.setState(x, y, z, WorldGenVerticalCaveBiomes.lushBlocks().rootedDirt());
            }
        }
    }

    private static void placeHangingRoots(Access access, int originX, int originY, int originZ, Random random) {
        if (!WorldGenVerticalCaveBiomes.lushBlocks().hasHangingRoots()) {
            return;
        }
        for (int attempt = 0; attempt < FFDConfig.lushCaveHangingRootPlacementAttempts; ++attempt) {
            int x = originX + random.nextInt(FFDConfig.lushCaveHangingRootRadius) - random.nextInt(FFDConfig.lushCaveHangingRootRadius);
            int y = originY + random.nextInt(FFDConfig.lushCaveHangingRootsVerticalSpan) - random.nextInt(FFDConfig.lushCaveHangingRootsVerticalSpan);
            int z = originZ + random.nextInt(FFDConfig.lushCaveHangingRootRadius) - random.nextInt(FFDConfig.lushCaveHangingRootRadius);
            if (!WorldGenVerticalCaveBiomes.validY(y) || !WorldGenVerticalCaveBiomes.isAir(access.getState(x, y, z)) || !WorldGenVerticalCaveBiomes.isSolid(access.getState(x, y + 1, z))) continue;
            access.setState(x, y, z, WorldGenVerticalCaveBiomes.lushBlocks().hangingRoots());
        }
    }

    private static boolean usePatchColumn(int dx, int dz, int radiusX, int radiusZ, Random random, float edgeChance) {
        boolean zEdge;
        boolean xEdge = dx == -radiusX || dx == radiusX;
        boolean bl = zEdge = dz == -radiusZ || dz == radiusZ;
        if (xEdge && zEdge) {
            return false;
        }
        return !xEdge && !zEdge || random.nextFloat() <= edgeChance;
    }

    private static EnumFacing[] createLichenDirections() {
        EnumFacing[] directions = new EnumFacing[5];
        directions[0] = EnumFacing.UP;
        int index = 1;
        for (EnumFacing facing : EnumFacing.Plane.HORIZONTAL) {
            directions[index++] = facing;
        }
        return directions;
    }

    private static EnumFacing[] shuffledLichenDirections(Random random) {
        EnumFacing[] directions = (EnumFacing[])LICHEN_DIRECTIONS.clone();
        WorldGenVerticalCaveBiomes.shuffle(directions, directions.length, random);
        return directions;
    }

    private static void shuffle(EnumFacing[] directions, int length, Random random) {
        for (int index = length; index > 1; --index) {
            int swap = random.nextInt(index);
            EnumFacing value = directions[index - 1];
            directions[index - 1] = directions[swap];
            directions[swap] = value;
        }
    }

    private static boolean canLichenOccupy(IBlockState state) {
        return WorldGenVerticalCaveBiomes.isAir(state) || WorldGenVerticalCaveBiomes.isSourceWater(state) || BlockGlowLichen.isGlowLichen(state);
    }

    private boolean isLichenSupport(IBlockState state) {
        Block block = state.func_177230_c();
        return this.isBaseStone(state) || this.stones.isDripstoneBlock(state) || block == FFDBlocks.CALCITE || block == FFDBlocks.TUFF;
    }

    private boolean isMossReplaceable(IBlockState state) {
        Block block = state.func_177230_c();
        return this.isBaseStone(state) || block == Blocks.field_150346_d || block == Blocks.field_150349_c || block == Blocks.field_150391_bh || WorldGenVerticalCaveBiomes.lushBlocks().isMossBlock(state) || WorldGenVerticalCaveBiomes.lushBlocks().isRootedDirt(state) || WorldGenVerticalCaveBiomes.lushBlocks().isCaveVine(state);
    }

    private boolean isLushGroundReplaceable(IBlockState state) {
        Block block = state.func_177230_c();
        return this.isMossReplaceable(state) || block == Blocks.field_150435_aG || block == Blocks.field_150354_m || block == Blocks.field_150351_n;
    }

    private static boolean isDripleafGround(IBlockState state) {
        Block block = state.func_177230_c();
        return block == Blocks.field_150349_c || block == Blocks.field_150346_d || block == Blocks.field_150435_aG || block == Blocks.field_150391_bh || block == Blocks.field_150458_ak || WorldGenVerticalCaveBiomes.lushBlocks().isMossBlock(state) || WorldGenVerticalCaveBiomes.lushBlocks().isRootedDirt(state);
    }

    private boolean isRootReplaceable(IBlockState state) {
        Block block = state.func_177230_c();
        return this.isBaseStone(state) || block == Blocks.field_150346_d || block == Blocks.field_150349_c || block == Blocks.field_150354_m || block == Blocks.field_150351_n || block == Blocks.field_150435_aG || block == Blocks.field_150405_ch || block == Blocks.field_150406_ce || block == Blocks.field_150433_aE || block == Blocks.field_150391_bh || WorldGenVerticalCaveBiomes.lushBlocks().isMossBlock(state) || WorldGenVerticalCaveBiomes.lushBlocks().isRootedDirt(state) || block == FFDBlocks.POWDER_SNOW;
    }

    private static boolean isTreeReplaceable(IBlockState state) {
        Material material = state.func_185904_a();
        return material == Material.field_151579_a || material == Material.field_151585_k || material == Material.field_151582_l || material == Material.field_151584_j || material == Material.field_151586_h || state.func_177230_c() == Blocks.field_150431_aC || WorldGenVerticalCaveBiomes.lushBlocks().isHangingRoots(state) || WorldGenVerticalCaveBiomes.lushBlocks().isCaveVine(state);
    }

    private boolean isDripstoneReplaceable(IBlockState state) {
        return this.isBaseStone(state);
    }

    private boolean isDripstoneBase(IBlockState state) {
        return this.stones.isDripstoneBlock(state) || this.isDripstoneReplaceable(state);
    }

    private boolean isBaseStone(IBlockState state) {
        Block block = state.func_177230_c();
        return block == Blocks.field_150348_b || this.stones.isDeepBase(state);
    }

    private static boolean isPlantSpace(IBlockState state) {
        return WorldGenVerticalCaveBiomes.isAir(state) || WorldGenVerticalCaveBiomes.isSourceWater(state);
    }

    private static FFDLushCaveBlockProvider lushBlocks() {
        return FFDLushCaveBlockProvider.get();
    }

    private static boolean isSearchSpace(IBlockState state, boolean allowWater) {
        return WorldGenVerticalCaveBiomes.isAir(state) || allowWater && WorldGenVerticalCaveBiomes.isSourceWater(state);
    }

    private static boolean isEmptyOrWater(IBlockState state) {
        return WorldGenVerticalCaveBiomes.isAir(state) || WorldGenVerticalCaveBiomes.isSourceWater(state);
    }

    private static boolean isAir(IBlockState state) {
        return state == null || state.func_185904_a() == Material.field_151579_a;
    }

    private static boolean isSolid(IBlockState state) {
        return state != null && state.func_185904_a().func_76220_a();
    }

    private static boolean isLava(IBlockState state) {
        Block block = state.func_177230_c();
        return block == Blocks.field_150353_l || block == Blocks.field_150356_k;
    }

    private static boolean isSourceWater(IBlockState state) {
        if (state == null || state.func_185904_a() != Material.field_151586_h || !state.func_177227_a().contains(BlockLiquid.field_176367_b)) {
            return false;
        }
        return (Integer)state.func_177229_b((IProperty)BlockLiquid.field_176367_b) == 0;
    }

    private static boolean validY(int y) {
        return y >= -64 && y <= 319;
    }

    private static int sampleFeatureY(Random random) {
        return WorldGenVerticalCaveBiomes.between(random, -64, 256);
    }

    private static boolean isUnderground(Access access, int x, int y, int z) {
        return y <= access.getOceanFloorY(x, z) - 8;
    }

    private static boolean isPlanningUnderground(Access access, int x, int y, int z) {
        return y <= access.getPlanningOceanFloorY(x, z) - 8;
    }

    private static boolean isLushCaveUnderground(Access access, int x, int y, int z) {
        return access.getBiome(x, y, z) == FFDVerticalBiome.LUSH_CAVES && WorldGenVerticalCaveBiomes.isUnderground(access, x, y, z);
    }

    private static boolean intersectsTargetChunk(int x, int z, int radius, int targetChunkX, int targetChunkZ) {
        int minX = targetChunkX << 4;
        int minZ = targetChunkZ << 4;
        int maxX = minX + 15;
        int maxZ = minZ + 15;
        return x + radius >= minX && x - radius <= maxX && z + radius >= minZ && z - radius <= maxZ;
    }

    private static int lushHorizontalReach() {
        int mossReach = FFDConfig.lushCaveMossPatchMaxRadius + 1;
        int clayReach = FFDConfig.lushCaveClayPatchMaxRadius + 1;
        int rootReach = Math.max(8, Math.max(FFDConfig.lushCaveRootRadius, FFDConfig.lushCaveHangingRootRadius) + 3);
        return Math.max(mossReach, Math.max(clayReach, rootReach));
    }

    private static int sourceChunkRadius(int horizontalReach) {
        return (Math.max(0, horizontalReach) + 15) / 16;
    }

    private Random randomForFeature(int chunkX, int chunkZ, int featureIndex, int decorationStep) {
        long blockX = (long)chunkX << 4;
        long blockZ = (long)chunkZ << 4;
        long decorationSeed = blockX * this.decorationXScale + blockZ * this.decorationZScale ^ this.worldSeed;
        return new FeatureRandom(decorationSeed + (long)featureIndex + 10000L * (long)decorationStep);
    }

    private static int between(Random random, int min, int max) {
        return min + random.nextInt(max - min + 1);
    }

    private static int triangle(Random random, int radius) {
        return radius <= 0 ? 0 : random.nextInt(radius + 1) - random.nextInt(radius + 1);
    }

    private static float randomBetween(Random random, float min, float max) {
        return min + random.nextFloat() * (max - min);
    }

    private static double randomBetween(Random random, double min, double max) {
        return min + random.nextDouble() * (max - min);
    }

    private static float clampedGaussian(Random random, float mean, float deviation, float min, float max) {
        return (float)WorldGenVerticalCaveBiomes.clamp((double)mean + random.nextGaussian() * (double)deviation, min, max);
    }

    private static int clampedGaussianInt(Random random, double mean, double deviation, int min, int max) {
        return WorldGenVerticalCaveBiomes.clamp((int)Math.round(mean + random.nextGaussian() * deviation), min, max);
    }

    private static double clampedMap(double value, double fromMin, double fromMax, double toMin, double toMax) {
        if (fromMin == fromMax) {
            return toMin;
        }
        double amount = WorldGenVerticalCaveBiomes.clamp((value - fromMin) / (fromMax - fromMin), 0.0, 1.0);
        return toMin + amount * (toMax - toMin);
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    private static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }

    private static int dripstoneBitIndex(int x, int y, int z) {
        return ((y - -64) * 16 + (z & 0xF)) * 16 + (x & 0xF);
    }

    private static int largeDripstoneHeightAt(float distance, int radius, double scale, double bluntness) {
        return (int)WorldGenVerticalCaveBiomes.speleothemHeight(distance, radius, scale, bluntness);
    }

    private static long fingerprint(long hash, long value) {
        return (hash ^= value) * 1099511628211L;
    }

    private static long fingerprint(long hash, LargeDripstone dripstone) {
        if (dripstone == null) {
            return WorldGenVerticalCaveBiomes.fingerprint(hash, 0L);
        }
        hash = WorldGenVerticalCaveBiomes.fingerprint(hash, 1L);
        hash = WorldGenVerticalCaveBiomes.fingerprint(hash, dripstone.rootX);
        hash = WorldGenVerticalCaveBiomes.fingerprint(hash, dripstone.rootY);
        hash = WorldGenVerticalCaveBiomes.fingerprint(hash, dripstone.rootZ);
        hash = WorldGenVerticalCaveBiomes.fingerprint(hash, dripstone.pointingUp ? 1L : 0L);
        hash = WorldGenVerticalCaveBiomes.fingerprint(hash, dripstone.radius);
        hash = WorldGenVerticalCaveBiomes.fingerprint(hash, Double.doubleToLongBits(dripstone.bluntness));
        hash = WorldGenVerticalCaveBiomes.fingerprint(hash, Double.doubleToLongBits(dripstone.scale));
        return WorldGenVerticalCaveBiomes.fingerprint(hash, dripstone.placementSeed);
    }

    private static IBlockState oakLog() {
        return Blocks.field_150364_r.func_176223_P().func_177226_a((IProperty)BlockOldLog.field_176301_b, (Comparable)BlockPlanks.EnumType.OAK).func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)BlockLog.EnumAxis.Y);
    }

    private static String encodeTraceBits(BitSet bits) {
        return bits == null ? "" : Base64.getEncoder().encodeToString(bits.toByteArray());
    }

    private static boolean circleEmbedded(Access access, int centerX, int centerY, int centerZ, int radius) {
        if (WorldGenVerticalCaveBiomes.isAir(access.getPlanningState(centerX, centerY, centerZ)) || WorldGenVerticalCaveBiomes.isSourceWater(access.getPlanningState(centerX, centerY, centerZ)) || WorldGenVerticalCaveBiomes.isLava(access.getPlanningState(centerX, centerY, centerZ))) {
            return false;
        }
        float increment = 6.0f / (float)radius;
        float angle = 0.0f;
        while ((double)angle < Math.PI * 2) {
            int z;
            int x = centerX + (int)(Math.cos(angle) * (double)radius);
            IBlockState state = access.getPlanningState(x, centerY, z = centerZ + (int)(Math.sin(angle) * (double)radius));
            if (WorldGenVerticalCaveBiomes.isAir(state) || WorldGenVerticalCaveBiomes.isSourceWater(state) || WorldGenVerticalCaveBiomes.isLava(state)) {
                return false;
            }
            angle += increment;
        }
        return true;
    }

    private static double speleothemHeight(double distance, double radius, double scale, double bluntness) {
        distance = Math.max(distance, bluntness);
        double ratio = distance / radius * 0.384;
        double part1 = 0.75 * Math.pow(ratio, 1.3333333333333333);
        double part2 = Math.pow(ratio, 0.6666666666666666);
        double part3 = Math.log(ratio) / 3.0;
        double relative = Math.max(scale * (part1 - part2 - part3), 0.0);
        return relative / 0.384 * radius;
    }

    static /* synthetic */ boolean access$5000() {
        return TRACE_LARGE_DRIPSTONE;
    }

    private static final class WindOffset {
        static final WindOffset NONE = new WindOffset();
        private final int originY;
        private final double speedX;
        private final double speedZ;
        private final int maxOffset;
        private final boolean enabled;

        WindOffset(int originY, Random random, int radius) {
            this.originY = originY;
            float speed = WorldGenVerticalCaveBiomes.randomBetween(random, 0.0f, 0.3f);
            float angle = WorldGenVerticalCaveBiomes.randomBetween(random, 0.0f, (float)Math.PI);
            this.speedX = Math.cos(angle) * (double)speed;
            this.speedZ = Math.sin(angle) * (double)speed;
            this.maxOffset = 16 - radius;
            this.enabled = true;
        }

        private WindOffset() {
            this.originY = 0;
            this.speedX = 0.0;
            this.speedZ = 0.0;
            this.maxOffset = 0;
            this.enabled = false;
        }

        int[] offset(int x, int y, int z) {
            if (!this.enabled) {
                return new int[]{x, y, z};
            }
            int dy = this.originY - y;
            int dx = WorldGenVerticalCaveBiomes.clamp((int)Math.floor(this.speedX * (double)dy), -this.maxOffset, this.maxOffset);
            int dz = WorldGenVerticalCaveBiomes.clamp((int)Math.floor(this.speedZ * (double)dy), -this.maxOffset, this.maxOffset);
            return new int[]{x + dx, y, z + dz};
        }

        String describe() {
            return this.originY + "," + Long.toUnsignedString(Double.doubleToLongBits(this.speedX), 16) + "," + Long.toUnsignedString(Double.doubleToLongBits(this.speedZ), 16) + "," + this.maxOffset;
        }
    }

    private final class LargeDripstone {
        private final int rootX;
        private final int rootY;
        private final int rootZ;
        private final boolean pointingUp;
        private final int radius;
        private final double bluntness;
        private final double scale;
        private final long placementSeed;

        LargeDripstone(int rootX, int rootY, int rootZ, boolean pointingUp, int radius, double bluntness, double scale, long placementSeed) {
            this.rootX = rootX;
            this.rootY = rootY;
            this.rootZ = rootZ;
            this.pointingUp = pointingUp;
            this.radius = radius;
            this.bluntness = bluntness;
            this.scale = scale;
            this.placementSeed = placementSeed;
        }

        void place(Access access, WindOffset wind, LargeDripstonePlacement result, BitSet traceExpected) {
            FeatureRandom random = new FeatureRandom(this.placementSeed);
            for (int dx = -this.radius; dx <= this.radius; ++dx) {
                block1: for (int dz = -this.radius; dz <= this.radius; ++dz) {
                    float currentRadius = (float)Math.sqrt(dx * dx + dz * dz);
                    int height = this.heightAt(currentRadius);
                    if (currentRadius > (float)this.radius || height <= 0) continue;
                    if (((Random)random).nextFloat() < 0.2f) {
                        height = (int)((float)height * WorldGenVerticalCaveBiomes.randomBetween(random, 0.8f, 1.0f));
                    }
                    int x = this.rootX + dx;
                    int y = this.rootY;
                    int z = this.rootZ + dz;
                    boolean leftStone = false;
                    int surfaceY = access.getPlanningOceanFloorY(x, z);
                    for (int step = 0; step < height && WorldGenVerticalCaveBiomes.validY(y) && (!this.pointingUp || y < surfaceY); y += this.pointingUp ? 1 : -1, ++step) {
                        int[] offset = wind.offset(x, y, z);
                        IBlockState state = access.getPlanningState(offset[0], offset[1], offset[2]);
                        if (WorldGenVerticalCaveBiomes.isAir(state) || WorldGenVerticalCaveBiomes.isSourceWater(state) || WorldGenVerticalCaveBiomes.isLava(state)) {
                            IBlockState actual;
                            leftStone = true;
                            if (!access.isTargetChunk(offset[0], offset[2])) continue;
                            int bitIndex = WorldGenVerticalCaveBiomes.dripstoneBitIndex(offset[0], offset[1], offset[2]);
                            result.expected.set(bitIndex);
                            if (traceExpected != null) {
                                traceExpected.set(bitIndex);
                            }
                            if (!WorldGenVerticalCaveBiomes.isAir(actual = access.getState(offset[0], offset[1], offset[2])) && !WorldGenVerticalCaveBiomes.isSourceWater(actual) && !WorldGenVerticalCaveBiomes.isLava(actual)) continue;
                            access.setState(offset[0], offset[1], offset[2], WorldGenVerticalCaveBiomes.this.stones.dripstoneBlock());
                            result.writes++;
                            continue;
                        }
                        if (leftStone && WorldGenVerticalCaveBiomes.this.isBaseStone(state)) continue block1;
                    }
                }
            }
        }

        private int heightAt(float distance) {
            return WorldGenVerticalCaveBiomes.largeDripstoneHeightAt(distance, this.radius, this.scale, this.bluntness);
        }

        private String describe() {
            return this.rootX + "," + this.rootY + "," + this.rootZ + "," + (this.pointingUp ? "up" : "down") + "," + this.radius + "," + Long.toUnsignedString(Double.doubleToLongBits(this.bluntness), 16) + "," + Long.toUnsignedString(Double.doubleToLongBits(this.scale), 16) + "," + Long.toUnsignedString(this.placementSeed, 16);
        }
    }

    private static final class LargeDripstonePlacement {
        private final BitSet expected = new BitSet(98304);
        private final BitSet stalactiteExpected = WorldGenVerticalCaveBiomes.access$5000() ? new BitSet(98304) : null;
        private final BitSet stalagmiteExpected = WorldGenVerticalCaveBiomes.access$5000() ? new BitSet(98304) : null;
        private int writes;

        private LargeDripstonePlacement() {
        }
    }

    private final class LargeDripstonePlan {
        private final LargeDripstone stalactite;
        private final LargeDripstone stalagmite;
        private final WindOffset wind;
        private final long fingerprint;

        private LargeDripstonePlan(LargeDripstone stalactite, LargeDripstone stalagmite, WindOffset wind) {
            this.stalactite = stalactite;
            this.stalagmite = stalagmite;
            this.wind = wind;
            long hash = -3750763034362895579L;
            hash = WorldGenVerticalCaveBiomes.fingerprint(hash, stalactite);
            hash = WorldGenVerticalCaveBiomes.fingerprint(hash, stalagmite);
            hash = WorldGenVerticalCaveBiomes.fingerprint(hash, wind.originY);
            hash = WorldGenVerticalCaveBiomes.fingerprint(hash, Double.doubleToLongBits(wind.speedX));
            hash = WorldGenVerticalCaveBiomes.fingerprint(hash, Double.doubleToLongBits(wind.speedZ));
            this.fingerprint = hash = WorldGenVerticalCaveBiomes.fingerprint(hash, wind.maxOffset);
        }

        private LargeDripstonePlacement place(Access access) {
            LargeDripstonePlacement result = new LargeDripstonePlacement();
            if (this.stalactite != null) {
                this.stalactite.place(access, this.wind, result, result.stalactiteExpected);
            }
            if (this.stalagmite != null) {
                this.stalagmite.place(access, this.wind, result, result.stalagmiteExpected);
            }
            return result;
        }

        private String parameters() {
            return "wind:" + this.wind.describe() + ";down:" + this.describe(this.stalactite) + ";up:" + this.describe(this.stalagmite);
        }

        private String describe(LargeDripstone dripstone) {
            return dripstone == null ? "none" : dripstone.describe();
        }
    }

    private static final class Column {
        int floor;
        final int ceiling;

        Column(int floor, int ceiling) {
            this.floor = floor;
            this.ceiling = ceiling;
        }

        int height() {
            return this.floor == Integer.MIN_VALUE || this.ceiling == Integer.MIN_VALUE ? Integer.MIN_VALUE : this.ceiling - this.floor - 1;
        }
    }

    public static interface Access {
        public IBlockState getState(int var1, int var2, int var3);

        default public IBlockState getPlanningState(int x, int y, int z) {
            return this.getState(x, y, z);
        }

        public BlockFaceShape getFaceShape(int var1, int var2, int var3, EnumFacing var4);

        public boolean isTargetChunk(int var1, int var2);

        public FFDVerticalBiome getBiome(int var1, int var2, int var3);

        default public boolean containsPlanningBiome(int chunkX, int chunkZ, FFDVerticalBiome biome) {
            return true;
        }

        public void setState(int var1, int var2, int var3, IBlockState var4);

        public void markFluidUpdate(int var1, int var2, int var3);

        public int getOceanFloorY(int var1, int var2);

        default public int getPlanningOceanFloorY(int x, int z) {
            return this.getOceanFloorY(x, z);
        }
    }

    private static final class ProfiledAccess
    implements Access {
        private static final int COUNTERS_PER_STAGE = 8;
        private final Access delegate;
        private final long[] counts = new long[72];
        private final Set<Long> uniqueNeighborReads = new HashSet<Long>();
        private final Set<Long> uniqueFloorQueries = new HashSet<Long>();
        private int offset;

        private ProfiledAccess(Access delegate) {
            this.delegate = delegate;
        }

        private void stage(int stage) {
            this.flushUniqueCounts();
            this.offset = stage * 8;
        }

        private long[] finish() {
            this.flushUniqueCounts();
            return this.counts;
        }

        private void flushUniqueCounts() {
            int n = this.offset + 6;
            this.counts[n] = this.counts[n] + (long)this.uniqueNeighborReads.size();
            int n2 = this.offset + 7;
            this.counts[n2] = this.counts[n2] + (long)this.uniqueFloorQueries.size();
            this.uniqueNeighborReads.clear();
            this.uniqueFloorQueries.clear();
        }

        @Override
        public IBlockState getState(int x, int y, int z) {
            boolean target = this.delegate.isTargetChunk(x, z);
            int n = this.offset + (target ? 0 : 1);
            this.counts[n] = this.counts[n] + 1L;
            if (!(target || this.offset != 0 && this.offset != 16)) {
                this.uniqueNeighborReads.add(ProfiledAccess.profileBlockKey(x, y, z));
            }
            return this.delegate.getState(x, y, z);
        }

        @Override
        public IBlockState getPlanningState(int x, int y, int z) {
            return this.delegate.getPlanningState(x, y, z);
        }

        @Override
        public BlockFaceShape getFaceShape(int x, int y, int z, EnumFacing face) {
            int n = this.offset + 2;
            this.counts[n] = this.counts[n] + 1L;
            return this.delegate.getFaceShape(x, y, z, face);
        }

        @Override
        public boolean isTargetChunk(int x, int z) {
            return this.delegate.isTargetChunk(x, z);
        }

        @Override
        public FFDVerticalBiome getBiome(int x, int y, int z) {
            int n = this.offset + 3;
            this.counts[n] = this.counts[n] + 1L;
            return this.delegate.getBiome(x, y, z);
        }

        @Override
        public void setState(int x, int y, int z, IBlockState state) {
            int n = this.offset + 5;
            this.counts[n] = this.counts[n] + 1L;
            this.delegate.setState(x, y, z, state);
        }

        @Override
        public void markFluidUpdate(int x, int y, int z) {
            this.delegate.markFluidUpdate(x, y, z);
        }

        @Override
        public int getOceanFloorY(int x, int z) {
            int n = this.offset + 4;
            this.counts[n] = this.counts[n] + 1L;
            if (this.offset == 0 || this.offset == 16) {
                this.uniqueFloorQueries.add((long)x & 0xFFFFFFFFL | (long)z << 32);
            }
            return this.delegate.getOceanFloorY(x, z);
        }

        @Override
        public int getPlanningOceanFloorY(int x, int z) {
            return this.delegate.getPlanningOceanFloorY(x, z);
        }

        private static long profileBlockKey(int x, int y, int z) {
            return ((long)x & 0x3FFFFFFL) << 38 | ((long)z & 0x3FFFFFFL) << 12 | (long)y & 0xFFFL;
        }
    }

    private static final class FeatureRandom
    extends Random {
        private static final long serialVersionUID = 1L;
        private FFDXoroshiroRandom source;
        private double nextGaussian;
        private boolean hasNextGaussian;

        FeatureRandom(long seed) {
            super(seed);
        }

        @Override
        public synchronized void setSeed(long seed) {
            this.source = new FFDXoroshiroRandom(seed);
            this.hasNextGaussian = false;
        }

        @Override
        protected int next(int bits) {
            return (int)(this.source.nextLong() >>> 64 - bits);
        }

        @Override
        public int nextInt() {
            return this.source.nextInt();
        }

        @Override
        public int nextInt(int bound) {
            return this.source.nextInt(bound);
        }

        @Override
        public long nextLong() {
            return this.source.nextLong();
        }

        @Override
        public boolean nextBoolean() {
            return this.source.nextBoolean();
        }

        @Override
        public float nextFloat() {
            return this.source.nextFloat();
        }

        @Override
        public double nextDouble() {
            return this.source.nextDouble();
        }

        @Override
        public synchronized double nextGaussian() {
            double y;
            double x;
            double radiusSquared;
            if (this.hasNextGaussian) {
                this.hasNextGaussian = false;
                return this.nextGaussian;
            }
            while ((radiusSquared = (x = 2.0 * this.nextDouble() - 1.0) * x + (y = 2.0 * this.nextDouble() - 1.0) * y) >= 1.0 || radiusSquared == 0.0) {
            }
            double multiplier = Math.sqrt(-2.0 * Math.log(radiusSquared) / radiusSquared);
            this.nextGaussian = y * multiplier;
            this.hasNextGaussian = true;
            return x * multiplier;
        }
    }

    private final class SculkWorldgenCursor {
        private int x;
        private int y;
        private int z;
        private int charge;
        private int delay;
        private int previousFaces = -1;

        private SculkWorldgenCursor(int x, int y, int z, int charge) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.charge = charge;
        }

        private void update(SculkPlanningAccess access, int originX, int originY, int originZ, Random random) {
            if (this.charge <= 0) {
                return;
            }
            if (this.delay > 0) {
                --this.delay;
                return;
            }
            IBlockState state = access.getState(this.x, this.y, this.z);
            if (state.func_177230_c() instanceof BlockSculkVein) {
                WorldGenVerticalCaveBiomes.this.spreadSculkVeins(access, this.x, this.y, this.z, BlockSculkVein.mask(state));
            } else if (state.func_177230_c() == FFDBlocks.SCULK || this.previousFaces == 0) {
                WorldGenVerticalCaveBiomes.this.spreadSculkVeins(access, this.x, this.y, this.z, -1);
            } else if (WorldGenVerticalCaveBiomes.isPlantSpace(state)) {
                for (EnumFacing face : DIRECTIONS) {
                    if (this.previousFaces < 0) {
                        WorldGenVerticalCaveBiomes.this.spreadSculkVeinFace(access, this.x, this.y, this.z, face, this.x, this.y, this.z);
                        continue;
                    }
                    if ((this.previousFaces & BlockSculkVein.bit(face)) == 0) continue;
                    WorldGenVerticalCaveBiomes.this.addSculkVeinFace(access, this.x, this.y, this.z, face, access.getState(this.x, this.y, this.z));
                }
            }
            state = access.getState(this.x, this.y, this.z);
            if (state.func_177230_c() instanceof BlockSculkVein) {
                if (this.replaceSculkSubstrate(access, this.x, this.y, this.z, BlockSculkVein.mask(state), random)) {
                    --this.charge;
                } else if (random.nextInt(5) == 0) {
                    this.charge /= 2;
                }
            } else if (state.func_177230_c() == FFDBlocks.SCULK) {
                this.useSculkCharge(access, originX, originY, originZ, random);
            }
            if (this.charge <= 0) {
                WorldGenVerticalCaveBiomes.this.dischargeSculkVein(access, this.x, this.y, this.z);
                return;
            }
            BlockPos target = this.movementTarget(access, originX, originZ, random);
            if (target == null) {
                WorldGenVerticalCaveBiomes.this.dischargeSculkVein(access, this.x, this.y, this.z);
                this.charge = 0;
                return;
            }
            WorldGenVerticalCaveBiomes.this.dischargeSculkVein(access, this.x, this.y, this.z);
            this.x = target.func_177958_n();
            this.y = target.func_177956_o();
            this.z = target.func_177952_p();
            this.previousFaces = BlockSculkVein.mask(access.getState(this.x, this.y, this.z));
            this.delay = 1;
        }

        private boolean replaceSculkSubstrate(SculkPlanningAccess access, int veinX, int veinY, int veinZ, int faces, Random random) {
            EnumFacing[] supportFaces = (EnumFacing[])DIRECTIONS.clone();
            WorldGenVerticalCaveBiomes.shuffle(supportFaces, supportFaces.length, random);
            for (EnumFacing face : supportFaces) {
                if ((faces & BlockSculkVein.bit(face)) == 0) continue;
                int supportX = veinX + face.func_82601_c();
                int supportY = veinY + face.func_96559_d();
                int supportZ = veinZ + face.func_82599_e();
                if (!WorldGenVerticalCaveBiomes.validY(supportY) || !WorldGenVerticalCaveBiomes.this.isSculkSubstrate(access.getState(supportX, supportY, supportZ))) continue;
                access.setState(supportX, supportY, supportZ, FFDBlocks.SCULK.func_176223_P());
                WorldGenVerticalCaveBiomes.this.spreadSculkVeins(access, supportX, supportY, supportZ, -1);
                for (EnumFacing adjacent : DIRECTIONS) {
                    if (adjacent == face.func_176734_d()) continue;
                    WorldGenVerticalCaveBiomes.this.dischargeSculkVein(access, supportX + adjacent.func_82601_c(), supportY + adjacent.func_96559_d(), supportZ + adjacent.func_82599_e());
                }
                return true;
            }
            return false;
        }

        private void useSculkCharge(SculkPlanningAccess access, int originX, int originY, int originZ, Random random) {
            if (random.nextInt(5) != 0) {
                return;
            }
            int dx = this.x - originX;
            int dy = this.y - originY;
            int dz = this.z - originZ;
            double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
            if (distance < 1.0 || !this.canPlaceSculkGrowth(access, this.x, this.y, this.z)) {
                if (random.nextInt(10) != 0) {
                    return;
                }
                if (distance < 1.0) {
                    --this.charge;
                } else {
                    double falloff = (distance - 1.0) / 23.0;
                    double factor = Math.min(1.0, falloff * falloff);
                    this.charge -= Math.max(1, (int)((double)this.charge * factor * 0.5));
                }
                return;
            }
            if (random.nextInt(50) < this.charge) {
                int growthY = this.y + 1;
                if (!WorldGenVerticalCaveBiomes.validY(growthY)) {
                    this.charge = Math.max(0, this.charge - 50);
                    return;
                }
                IBlockState above = access.getState(this.x, growthY, this.z);
                boolean waterlogged = WorldGenVerticalCaveBiomes.isSourceWater(above);
                IBlockState growth = SculkSpread.growth(random, true, waterlogged);
                access.setState(this.x, growthY, this.z, growth);
            }
            this.charge = Math.max(0, this.charge - 50);
        }

        private boolean canPlaceSculkGrowth(SculkPlanningAccess access, int blockX, int blockY, int blockZ) {
            if (!WorldGenVerticalCaveBiomes.isPlantSpace(access.getState(blockX, blockY + 1, blockZ))) {
                return false;
            }
            int inhibitors = 0;
            for (int xOffset = -4; xOffset <= 4; ++xOffset) {
                for (int yOffset = 0; yOffset <= 2; ++yOffset) {
                    for (int zOffset = -4; zOffset <= 4; ++zOffset) {
                        Block block = access.getState(blockX + xOffset, blockY + yOffset, blockZ + zOffset).func_177230_c();
                        if (block != FFDBlocks.SCULK_SENSOR && block != FFDBlocks.SCULK_SHRIEKER || ++inhibitors <= 2) continue;
                        return false;
                    }
                }
            }
            return true;
        }

        private BlockPos movementTarget(SculkPlanningAccess access, int originX, int originZ, Random random) {
            ArrayList offsets = new ArrayList(SCULK_MOVEMENT_OFFSETS.length);
            Collections.addAll(offsets, SCULK_MOVEMENT_OFFSETS);
            Collections.shuffle(offsets, random);
            BlockPos result = null;
            for (BlockPos offset : offsets) {
                int targetX = this.x + offset.func_177958_n();
                int targetY = this.y + offset.func_177956_o();
                int targetZ = this.z + offset.func_177952_p();
                int dx = targetX - originX;
                int dz = targetZ - originZ;
                if (!WorldGenVerticalCaveBiomes.validY(targetY) || dx * dx + dz * dz > 144 || !WorldGenVerticalCaveBiomes.isSculkBehavior(access.getState(targetX, targetY, targetZ)) || !WorldGenVerticalCaveBiomes.movementUnobstructed(access, this.x, this.y, this.z, offset) || !WorldGenVerticalCaveBiomes.this.hasSculkSubstrateAccess(access, result = new BlockPos(targetX, targetY, targetZ))) continue;
                break;
            }
            return result;
        }
    }

    private static final class SculkPlanningAccess {
        private final Access terrain;
        private final Long2ObjectOpenHashMap<IBlockState> changes = new Long2ObjectOpenHashMap();
        private final Long2ObjectOpenHashMap<IBlockState> base = new Long2ObjectOpenHashMap();
        private final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        private SculkPlanningAccess(Access terrain) {
            this.terrain = terrain;
        }

        private IBlockState getState(int x, int y, int z) {
            if (!WorldGenVerticalCaveBiomes.validY(y)) {
                return Blocks.field_150350_a.func_176223_P();
            }
            long key = this.pos.func_181079_c(x, y, z).func_177986_g();
            IBlockState state = (IBlockState)this.changes.get(key);
            if (state == null && (state = (IBlockState)this.base.get(key)) == null) {
                state = this.terrain.getPlanningState(x, y, z);
                this.base.put(key, (Object)state);
            }
            return state;
        }

        private boolean isSolid(int x, int y, int z) {
            return this.getState(x, y, z).func_185917_h();
        }

        private FFDVerticalBiome getBiome(int x, int y, int z) {
            return this.terrain.getBiome(x, y, z);
        }

        private void setState(int x, int y, int z, IBlockState state) {
            this.changes.put(this.pos.func_181079_c(x, y, z).func_177986_g(), (Object)state);
        }
    }
}

