/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockDoublePlant
 *  net.minecraft.block.BlockDoublePlant$EnumBlockHalf
 *  net.minecraft.block.BlockDoublePlant$EnumPlantType
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.BlockLog
 *  net.minecraft.block.BlockLog$EnumAxis
 *  net.minecraft.block.BlockOldLog
 *  net.minecraft.block.BlockPlanks$EnumType
 *  net.minecraft.block.BlockShulkerBox
 *  net.minecraft.block.BlockTallGrass
 *  net.minecraft.block.BlockTallGrass$EnumType
 *  net.minecraft.block.BlockVine
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Biomes
 *  net.minecraft.init.Blocks
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Plane
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldType
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.chunk.ChunkPrimer
 *  net.minecraft.world.gen.MapGenBase
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockLog;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.BlockShulkerBox;
import net.minecraft.block.BlockTallGrass;
import net.minecraft.block.BlockVine;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Biomes;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.gen.MapGenBase;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.block.BlockGlowLichen;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeManager;
import xy177.farmersfuturedelight.common.worldgen.FFDLushCaveBlockProvider;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class MapGenLushCaves
extends MapGenBase {
    private static final int REGION_SIZE_CHUNKS = 6;
    private static final int VINE_DENSITY_DIVISOR = 4;
    private static final long CAVERN_SALT = 5500394089734035013L;
    private static final long DECORATION_SALT = 4919412175933625413L;
    private static final long GLOW_LICHEN_SALT = 5137568511283512136L;
    private final MapGenBase originalGenerator;

    public MapGenLushCaves() {
        this(null);
    }

    public MapGenLushCaves(MapGenBase originalGenerator) {
        this.originalGenerator = originalGenerator;
    }

    public void func_186125_a(World worldIn, int chunkX, int chunkZ, ChunkPrimer primer) {
        if (this.originalGenerator != null) {
            this.originalGenerator.func_186125_a(worldIn, chunkX, chunkZ, primer);
        }
        this.generateLushOnly(worldIn, chunkX, chunkZ, primer);
    }

    public void generateLushOnly(World worldIn, int chunkX, int chunkZ, ChunkPrimer primer) {
        if (worldIn.field_73011_w.getDimension() != 0) {
            return;
        }
        List<Cavern> caverns = Collections.emptyList();
        if (FFDItems.isLushCaveEnabled()) {
            caverns = MapGenLushCaves.collectIntersectingCaverns(worldIn.func_72905_C(), chunkX, chunkZ);
            int[] roofLimits = new int[256];
            Arrays.fill(roofLimits, -1);
            for (Cavern cavern : caverns) {
                MapGenLushCaves.carveCavern(primer, chunkX, chunkZ, cavern, roofLimits);
            }
        }
        if (FFDItems.isGlowLichenEnabled()) {
            MapGenLushCaves.decorateGlowLichen(worldIn.func_72905_C(), primer, chunkX, chunkZ);
        }
        if (!caverns.isEmpty()) {
            MapGenLushCaves.decorateCaverns(worldIn.func_72905_C(), primer, chunkX, chunkZ, caverns);
        }
    }

    public static boolean isPositionInLushCave(World world, BlockPos pos) {
        if (world == null || pos == null || world.field_73011_w.getDimension() != 0 || !FFDItems.isLushCaveEnabled()) {
            return false;
        }
        if (FFDHeightHooks.isExtended(world)) {
            return FFDVerticalBiomeManager.isBiome(world, pos, FFDVerticalBiome.LUSH_CAVES);
        }
        List<Cavern> caverns = MapGenLushCaves.collectIntersectingCaverns(world.func_72905_C(), Math.floorDiv(pos.func_177958_n(), 16), Math.floorDiv(pos.func_177952_p(), 16));
        return MapGenLushCaves.containsCavern(caverns, (double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.5, (double)pos.func_177952_p() + 0.5);
    }

    private static List<Cavern> collectIntersectingCaverns(long worldSeed, int chunkX, int chunkZ) {
        ArrayList<Cavern> caverns = new ArrayList<Cavern>();
        int maxReachChunks = (FFDConfig.lushCaveMaxRegionRadius + FFDConfig.lushCaveMaxRadius + 15) / 16 + 1;
        int regionReach = maxReachChunks / 6 + 1;
        int baseRegionX = Math.floorDiv(chunkX, 6);
        int baseRegionZ = Math.floorDiv(chunkZ, 6);
        for (int regionX = baseRegionX - regionReach; regionX <= baseRegionX + regionReach; ++regionX) {
            for (int regionZ = baseRegionZ - regionReach; regionZ <= baseRegionZ + regionReach; ++regionZ) {
                Random random = MapGenLushCaves.regionRandom(worldSeed, regionX, regionZ, 5500394089734035013L);
                if (random.nextInt(FFDConfig.lushCaveRegionRarity) != 0) continue;
                for (int index = 0; index < FFDConfig.lushCaveCavernsPerRegion; ++index) {
                    int minimumCenterY;
                    int horizontalRadius = MapGenLushCaves.between(random, FFDConfig.lushCaveMinRadius, FFDConfig.lushCaveMaxRadius);
                    int verticalRadius = MapGenLushCaves.between(random, FFDConfig.lushCaveMinVerticalRadius, FFDConfig.lushCaveMaxVerticalRadius);
                    int regionRadius = MapGenLushCaves.between(random, FFDConfig.lushCaveMinRegionRadius, FFDConfig.lushCaveMaxRegionRadius);
                    int centerX = regionX * 6 * 16 + random.nextInt(96);
                    int centerZ = regionZ * 6 * 16 + random.nextInt(96);
                    int verticalReach = (int)Math.ceil((double)verticalRadius * 1.5);
                    int maximumCenterY = FFDConfig.lushCaveMaxY - verticalReach;
                    int centerY = maximumCenterY >= (minimumCenterY = FFDConfig.lushCaveMinY + verticalReach) ? MapGenLushCaves.between(random, minimumCenterY, maximumCenterY) : (FFDConfig.lushCaveMinY + FFDConfig.lushCaveMaxY) / 2;
                    Cavern cavern = new Cavern(centerX, centerY, centerZ, horizontalRadius, verticalRadius, regionRadius, random);
                    if (!cavern.intersectsChunk(chunkX, chunkZ)) continue;
                    caverns.add(cavern);
                }
            }
        }
        return caverns;
    }

    private static void carveCavern(ChunkPrimer primer, int chunkX, int chunkZ, Cavern cavern, int[] roofLimits) {
        if (!cavern.carvingIntersectsChunk(chunkX, chunkZ)) {
            return;
        }
        int chunkMinX = chunkX * 16;
        int chunkMinZ = chunkZ * 16;
        int startX = Math.max(chunkMinX, cavern.carvingMinX() - 1);
        int endX = Math.min(chunkMinX + 15, cavern.carvingMaxX() + 1);
        int startZ = Math.max(chunkMinZ, cavern.carvingMinZ() - 1);
        int endZ = Math.min(chunkMinZ + 15, cavern.carvingMaxZ() + 1);
        int startY = Math.max(1, cavern.carvingMinY() - 1);
        int endY = Math.min(254, cavern.carvingMaxY() + 1);
        for (int worldX = startX; worldX <= endX; ++worldX) {
            int localX = worldX - chunkMinX;
            for (int worldZ = startZ; worldZ <= endZ; ++worldZ) {
                int localZ = worldZ - chunkMinZ;
                int column = localX << 4 | localZ;
                boolean covered = roofLimits[column] < 0 && endY <= 250 && primer.func_177856_a(localX, endY + 5, localZ).func_185904_a().func_76220_a();
                for (int y = startY; y <= endY; ++y) {
                    IBlockState state;
                    if (!covered && roofLimits[column] >= 0 && y > roofLimits[column] || !cavern.shouldCarve((double)worldX + 0.5, (double)y + 0.5, (double)worldZ + 0.5)) continue;
                    if (!covered && roofLimits[column] < 0) {
                        roofLimits[column] = MapGenLushCaves.findOceanFloor(primer, localX, localZ) - 5;
                    }
                    if (!covered && y > roofLimits[column] || !MapGenLushCaves.canCarve(state = primer.func_177856_a(localX, y, localZ))) continue;
                    primer.func_177855_a(localX, y, localZ, Blocks.field_150350_a.func_176223_P());
                }
            }
        }
    }

    private static void decorateCaverns(long worldSeed, ChunkPrimer primer, int chunkX, int chunkZ, List<Cavern> caverns) {
        int floorY;
        int localZ;
        int localX;
        int attempt;
        int localZ2;
        int localX2;
        int attempt2;
        Random random = MapGenLushCaves.regionRandom(worldSeed, chunkX, chunkZ, 4919412175933625413L);
        FFDLushCaveBlockProvider lushBlocks = MapGenLushCaves.lushBlocks();
        if (lushBlocks.hasMoss()) {
            for (attempt2 = 0; attempt2 < FFDConfig.lushCaveMossCeilingAttempts; ++attempt2) {
                localX2 = random.nextInt(16);
                int ceilingY = MapGenLushCaves.findCeiling(primer, caverns, chunkX, chunkZ, localX2, localZ2 = random.nextInt(16), MapGenLushCaves.sampleY(random));
                if (ceilingY < 0) continue;
                MapGenLushCaves.placeCeilingMossPatch(primer, caverns, chunkX, chunkZ, localX2, ceilingY, localZ2, random);
            }
        }
        if (lushBlocks.hasCaveVines()) {
            int vineAttempts = (FFDConfig.lushCaveVineAttempts + 4 - 1) / 4;
            for (attempt = 0; attempt < vineAttempts; ++attempt) {
                localX = random.nextInt(16);
                int vineY = MapGenLushCaves.findCeiling(primer, caverns, chunkX, chunkZ, localX, localZ = random.nextInt(16), MapGenLushCaves.sampleY(random));
                if (vineY < 0) continue;
                MapGenLushCaves.placeCaveVines(primer, localX, vineY, localZ, random);
            }
        }
        for (attempt2 = 0; attempt2 < FFDConfig.lushCaveClayAttempts; ++attempt2) {
            localX2 = random.nextInt(16);
            floorY = MapGenLushCaves.findFloor(primer, caverns, chunkX, chunkZ, localX2, localZ2 = random.nextInt(16), MapGenLushCaves.sampleY(random));
            if (floorY < 0) continue;
            MapGenLushCaves.placeClayPatch(primer, caverns, chunkX, chunkZ, localX2, floorY, localZ2, random);
        }
        if (lushBlocks.hasMoss()) {
            for (attempt2 = 0; attempt2 < FFDConfig.lushCaveMossFloorAttempts; ++attempt2) {
                localX2 = random.nextInt(16);
                floorY = MapGenLushCaves.findFloor(primer, caverns, chunkX, chunkZ, localX2, localZ2 = random.nextInt(16), MapGenLushCaves.sampleY(random));
                if (floorY < 0) continue;
                MapGenLushCaves.placeFloorMossPatch(primer, caverns, chunkX, chunkZ, localX2, floorY, localZ2, random);
            }
        }
        if (lushBlocks.hasAzalea()) {
            int attempts = MapGenLushCaves.between(random, FFDConfig.lushCaveAzaleaTreeMin, FFDConfig.lushCaveAzaleaTreeMax);
            for (attempt = 0; attempt < attempts; ++attempt) {
                localX = random.nextInt(16);
                int rootY = MapGenLushCaves.findCeiling(primer, caverns, chunkX, chunkZ, localX, localZ = random.nextInt(16), MapGenLushCaves.sampleY(random));
                if (rootY < 0) continue;
                MapGenLushCaves.placeRootedAzaleaTree(primer, caverns, chunkX, chunkZ, localX, rootY, localZ, random);
            }
        }
        if (lushBlocks.hasSporeBlossom()) {
            for (attempt2 = 0; attempt2 < FFDConfig.lushCaveSporeBlossomAttempts; ++attempt2) {
                localX2 = random.nextInt(16);
                int blossomY = MapGenLushCaves.findCeiling(primer, caverns, chunkX, chunkZ, localX2, localZ2 = random.nextInt(16), MapGenLushCaves.sampleY(random));
                if (blossomY < 0 || !MapGenLushCaves.isAir(primer.func_177856_a(localX2, blossomY, localZ2))) continue;
                primer.func_177855_a(localX2, blossomY, localZ2, lushBlocks.sporeBlossom());
            }
        }
        for (attempt2 = 0; attempt2 < FFDConfig.lushCaveClassicVineAttempts; ++attempt2) {
            MapGenLushCaves.placeClassicVine(primer, caverns, chunkX, chunkZ, random.nextInt(16), MapGenLushCaves.sampleY(random), random.nextInt(16));
        }
    }

    private static void decorateGlowLichen(long worldSeed, ChunkPrimer primer, int chunkX, int chunkZ) {
        Random random = MapGenLushCaves.regionRandom(worldSeed, chunkX, chunkZ, 5137568511283512136L);
        int attempts = MapGenLushCaves.between(random, FFDConfig.lushCaveGlowLichenMinAttempts, FFDConfig.lushCaveGlowLichenMaxAttempts);
        for (int attempt = 0; attempt < attempts; ++attempt) {
            int y = random.nextInt(256);
            int x = random.nextInt(16);
            int z = random.nextInt(16);
            int oceanFloor = MapGenLushCaves.findOceanFloor(primer, x, z);
            if (y <= 0 || y >= 255 || y > oceanFloor - FFDConfig.glowLichenSurfaceOffset) continue;
            MapGenLushCaves.placeGlowLichenFeature(primer, null, chunkX, chunkZ, x, y, z, random);
        }
    }

    private static int findOceanFloor(ChunkPrimer primer, int x, int z) {
        for (int y = 255; y > 0; --y) {
            if (!primer.func_177856_a(x, y, z).func_185904_a().func_76220_a()) continue;
            return y;
        }
        return 0;
    }

    private static void placeGlowLichenFeature(ChunkPrimer primer, List<Cavern> caverns, int chunkX, int chunkZ, int originX, int originY, int originZ, Random random) {
        if (!MapGenLushCaves.isInsideGenerationScope(caverns, chunkX, chunkZ, originX, originY, originZ) || !MapGenLushCaves.canLichenOccupy(primer.func_177856_a(originX, originY, originZ))) {
            return;
        }
        List<EnumFacing> searchDirections = MapGenLushCaves.lichenWorldgenDirections();
        Collections.shuffle(searchDirections, random);
        if (MapGenLushCaves.tryPlaceGeneratedLichen(primer, caverns, chunkX, chunkZ, originX, originY, originZ, searchDirections, random)) {
            return;
        }
        block0: for (EnumFacing searchDirection : searchDirections) {
            List<EnumFacing> placementDirections = MapGenLushCaves.lichenWorldgenDirections();
            placementDirections.remove(searchDirection.func_176734_d());
            Collections.shuffle(placementDirections, random);
            for (int distance = 1; distance <= FFDConfig.lushCaveGlowLichenSearchRange; ++distance) {
                IBlockState state;
                int x = originX + searchDirection.func_176730_m().func_177958_n() * distance;
                int y = originY + searchDirection.func_176730_m().func_177956_o() * distance;
                int z = originZ + searchDirection.func_176730_m().func_177952_p() * distance;
                if (!MapGenLushCaves.inChunk(x, z) || y <= 0 || y >= 255 || !MapGenLushCaves.isInsideGenerationScope(caverns, chunkX, chunkZ, x, y, z) || !MapGenLushCaves.canLichenOccupy(state = primer.func_177856_a(x, y, z))) continue block0;
                if (!MapGenLushCaves.tryPlaceGeneratedLichen(primer, caverns, chunkX, chunkZ, x, y, z, placementDirections, random)) continue;
                return;
            }
        }
    }

    private static boolean tryPlaceGeneratedLichen(ChunkPrimer primer, List<Cavern> caverns, int chunkX, int chunkZ, int x, int y, int z, List<EnumFacing> placementDirections, Random random) {
        for (EnumFacing face : placementDirections) {
            int supportX = x + face.func_176730_m().func_177958_n();
            int supportY = y + face.func_176730_m().func_177956_o();
            int supportZ = z + face.func_176730_m().func_177952_p();
            if (!MapGenLushCaves.inChunk(supportX, supportZ) || supportY <= 0 || supportY >= 255 || !MapGenLushCaves.isLichenWorldgenSupport(primer.func_177856_a(supportX, supportY, supportZ))) continue;
            IBlockState oldState = primer.func_177856_a(x, y, z);
            int mask = BlockGlowLichen.getFaceMask(oldState) | BlockGlowLichen.faceBit(face);
            boolean waterlogged = BlockGlowLichen.isGlowLichen(oldState) ? BlockGlowLichen.isWaterlogged(oldState) : MapGenLushCaves.isSourceWater(oldState);
            primer.func_177855_a(x, y, z, BlockGlowLichen.stateFor(mask, waterlogged));
            if (random.nextFloat() < FFDConfig.lushCaveGlowLichenSpreadChance) {
                MapGenLushCaves.spreadGeneratedLichen(primer, caverns, chunkX, chunkZ, x, y, z, face, random);
            }
            return true;
        }
        return false;
    }

    private static void spreadGeneratedLichen(ChunkPrimer primer, List<Cavern> caverns, int chunkX, int chunkZ, int x, int y, int z, EnumFacing sourceFace, Random random) {
        ArrayList directions = new ArrayList();
        Collections.addAll(directions, EnumFacing.values());
        Collections.shuffle(directions, random);
        for (EnumFacing direction : directions) {
            if (direction.func_176740_k() == sourceFace.func_176740_k() || !MapGenLushCaves.tryPlaceSpreadLichen(primer, caverns, chunkX, chunkZ, x, y, z, direction) && !MapGenLushCaves.tryPlaceSpreadLichen(primer, caverns, chunkX, chunkZ, x + direction.func_176730_m().func_177958_n(), y + direction.func_176730_m().func_177956_o(), z + direction.func_176730_m().func_177952_p(), sourceFace) && !MapGenLushCaves.tryPlaceSpreadLichen(primer, caverns, chunkX, chunkZ, x + direction.func_176730_m().func_177958_n() + sourceFace.func_176730_m().func_177958_n(), y + direction.func_176730_m().func_177956_o() + sourceFace.func_176730_m().func_177956_o(), z + direction.func_176730_m().func_177952_p() + sourceFace.func_176730_m().func_177952_p(), direction.func_176734_d())) continue;
            return;
        }
    }

    private static boolean tryPlaceSpreadLichen(ChunkPrimer primer, List<Cavern> caverns, int chunkX, int chunkZ, int x, int y, int z, EnumFacing face) {
        if (!MapGenLushCaves.inChunk(x, z) || y <= 0 || y >= 255 || !MapGenLushCaves.isInsideGenerationScope(caverns, chunkX, chunkZ, x, y, z)) {
            return false;
        }
        IBlockState oldState = primer.func_177856_a(x, y, z);
        if (!MapGenLushCaves.canLichenOccupy(oldState) || BlockGlowLichen.hasFace(oldState, face)) {
            return false;
        }
        int supportX = x + face.func_176730_m().func_177958_n();
        int supportY = y + face.func_176730_m().func_177956_o();
        int supportZ = z + face.func_176730_m().func_177952_p();
        if (!MapGenLushCaves.inChunk(supportX, supportZ) || supportY <= 0 || supportY >= 255 || !MapGenLushCaves.isSolidGround(primer.func_177856_a(supportX, supportY, supportZ))) {
            return false;
        }
        boolean waterlogged = BlockGlowLichen.isGlowLichen(oldState) ? BlockGlowLichen.isWaterlogged(oldState) : MapGenLushCaves.isSourceWater(oldState);
        primer.func_177855_a(x, y, z, BlockGlowLichen.stateFor(BlockGlowLichen.getFaceMask(oldState) | BlockGlowLichen.faceBit(face), waterlogged));
        return true;
    }

    private static List<EnumFacing> lichenWorldgenDirections() {
        ArrayList<EnumFacing> directions = new ArrayList<EnumFacing>();
        directions.add(EnumFacing.UP);
        for (EnumFacing face : EnumFacing.Plane.HORIZONTAL) {
            directions.add(face);
        }
        return directions;
    }

    private static boolean canLichenOccupy(IBlockState state) {
        return MapGenLushCaves.isAir(state) || MapGenLushCaves.isSourceWater(state) || BlockGlowLichen.isGlowLichen(state);
    }

    private static boolean isLichenWorldgenSupport(IBlockState state) {
        return state.func_177230_c() == Blocks.field_150348_b;
    }

    private static void placeClassicVine(ChunkPrimer primer, List<Cavern> caverns, int chunkX, int chunkZ, int x, int y, int z) {
        if (!MapGenLushCaves.isInsideCavern(caverns, chunkX, chunkZ, x, y, z) || !MapGenLushCaves.isAir(primer.func_177856_a(x, y, z))) {
            return;
        }
        PrimerBlockAccess access = new PrimerBlockAccess(primer);
        for (EnumFacing face : EnumFacing.Plane.HORIZONTAL) {
            int supportZ;
            int supportX = x + face.func_176730_m().func_177958_n();
            if (!MapGenLushCaves.inChunk(supportX, supportZ = z + face.func_176730_m().func_177952_p()) || !MapGenLushCaves.isClassicVineSupport(access, new BlockPos(supportX, y, supportZ), face.func_176734_d())) continue;
            primer.func_177855_a(x, y, z, Blocks.field_150395_bd.func_176223_P().func_177226_a((IProperty)BlockVine.func_176267_a((EnumFacing)face), (Comparable)Boolean.valueOf(true)));
            return;
        }
    }

    public static boolean isClassicVineSupport(IBlockAccess access, BlockPos pos, EnumFacing supportFace) {
        IBlockState state = access.func_180495_p(pos);
        Block block = state.func_177230_c();
        return state.func_193401_d(access, pos, supportFace) == BlockFaceShape.SOLID && !(block instanceof BlockShulkerBox) && block != Blocks.field_150461_bJ && block != Blocks.field_150383_bp && block != Blocks.field_150359_w && block != Blocks.field_150399_cn && block != Blocks.field_150331_J && block != Blocks.field_150320_F && block != Blocks.field_150332_K && block != Blocks.field_150415_aT;
    }

    private static boolean isInsideCavern(List<Cavern> caverns, int chunkX, int chunkZ, int localX, int y, int localZ) {
        return MapGenLushCaves.containsCavern(caverns, (double)(chunkX * 16 + localX) + 0.5, (double)y + 0.5, (double)(chunkZ * 16 + localZ) + 0.5);
    }

    private static boolean isInsideGenerationScope(List<Cavern> caverns, int chunkX, int chunkZ, int localX, int y, int localZ) {
        return caverns == null || MapGenLushCaves.isInsideCavern(caverns, chunkX, chunkZ, localX, y, localZ);
    }

    private static int findFloor(ChunkPrimer primer, List<Cavern> caverns, int chunkX, int chunkZ, int localX, int localZ, int startY) {
        int y;
        int worldX = chunkX * 16 + localX;
        int worldZ = chunkZ * 16 + localZ;
        for (int step = 0; step <= 12 && (y = startY - step) > 1; ++step) {
            if (!MapGenLushCaves.containsCavern(caverns, (double)worldX + 0.5, (double)y + 0.5, (double)worldZ + 0.5) || !MapGenLushCaves.isAir(primer.func_177856_a(localX, y, localZ)) || !MapGenLushCaves.isSolidGround(primer.func_177856_a(localX, y - 1, localZ))) continue;
            return y;
        }
        return -1;
    }

    private static int findCeiling(ChunkPrimer primer, List<Cavern> caverns, int chunkX, int chunkZ, int localX, int localZ, int startY) {
        int y;
        int worldX = chunkX * 16 + localX;
        int worldZ = chunkZ * 16 + localZ;
        for (int step = 0; step <= 12 && (y = startY + step) < 254; ++step) {
            if (!MapGenLushCaves.containsCavern(caverns, (double)worldX + 0.5, (double)y + 0.5, (double)worldZ + 0.5) || !MapGenLushCaves.isAir(primer.func_177856_a(localX, y, localZ)) || !MapGenLushCaves.isSolidGround(primer.func_177856_a(localX, y + 1, localZ))) continue;
            return y;
        }
        return -1;
    }

    private static void placeCeilingMossPatch(ChunkPrimer primer, List<Cavern> caverns, int chunkX, int chunkZ, int localX, int airY, int localZ, Random random) {
        int radiusX = MapGenLushCaves.between(random, FFDConfig.lushCaveMossPatchMinRadius, FFDConfig.lushCaveMossPatchMaxRadius) + 1;
        int radiusZ = MapGenLushCaves.between(random, FFDConfig.lushCaveMossPatchMinRadius, FFDConfig.lushCaveMossPatchMaxRadius) + 1;
        for (int offsetX = -radiusX; offsetX <= radiusX; ++offsetX) {
            for (int offsetZ = -radiusZ; offsetZ <= radiusZ; ++offsetZ) {
                int groundY;
                int surfaceY;
                int z;
                int x;
                if (!MapGenLushCaves.usePatchColumn(offsetX, offsetZ, radiusX, radiusZ, random) || !MapGenLushCaves.inChunk(x = localX + offsetX, z = localZ + offsetZ) || (surfaceY = MapGenLushCaves.findCeilingNear(primer, caverns, chunkX, chunkZ, x, z, airY, FFDConfig.lushCaveMossPatchVerticalRange)) < 0 || !MapGenLushCaves.isMossReplaceable(primer.func_177856_a(x, surfaceY + 1, z))) continue;
                int depth = MapGenLushCaves.between(random, FFDConfig.lushCaveMossCeilingMinDepth, FFDConfig.lushCaveMossCeilingMaxDepth);
                boolean placedGround = false;
                for (int offset = 1; offset <= depth && surfaceY + offset < 255 && MapGenLushCaves.isMossReplaceable(primer.func_177856_a(x, groundY = surfaceY + offset, z)); ++offset) {
                    primer.func_177855_a(x, groundY, z, MapGenLushCaves.lushBlocks().mossBlock());
                    placedGround = true;
                }
                if (!placedGround || !MapGenLushCaves.lushBlocks().hasCaveVines() || !(random.nextFloat() < FFDConfig.lushCaveMossCeilingVineChance / 4.0f)) continue;
                MapGenLushCaves.placeCaveVinesInMoss(primer, x, surfaceY, z, random);
            }
        }
    }

    private static void placeCaveVines(ChunkPrimer primer, int localX, int startY, int localZ, Random random) {
        int distribution = random.nextInt(15);
        int bodyLength = distribution < 2 ? random.nextInt(20) : (distribution < 5 ? random.nextInt(3) : random.nextInt(7));
        MapGenLushCaves.placeCaveVineColumn(primer, localX, startY, localZ, bodyLength, random);
    }

    private static void placeCaveVinesInMoss(ChunkPrimer primer, int localX, int startY, int localZ, Random random) {
        int bodyLength = random.nextInt(6) < 5 ? random.nextInt(4) : 1 + random.nextInt(7);
        MapGenLushCaves.placeCaveVineColumn(primer, localX, startY, localZ, bodyLength, random);
    }

    private static void placeCaveVineColumn(ChunkPrimer primer, int localX, int startY, int localZ, int bodyLength, Random random) {
        int offset;
        int length = bodyLength + 1;
        int placed = 0;
        for (offset = 0; offset < length && startY - offset > 1 && MapGenLushCaves.isAir(primer.func_177856_a(localX, startY - offset, localZ)); ++offset) {
            ++placed;
        }
        for (offset = 0; offset < placed; ++offset) {
            boolean tip = offset == placed - 1;
            boolean berries = random.nextInt(5) == 0;
            IBlockState state = MapGenLushCaves.lushBlocks().caveVines(tip, berries);
            primer.func_177855_a(localX, startY - offset, localZ, state);
        }
    }

    private static void placeClayPatch(ChunkPrimer primer, List<Cavern> caverns, int chunkX, int chunkZ, int localX, int floorY, int localZ, Random random) {
        int dripleafChance;
        boolean waterlogged = random.nextInt(100) < FFDConfig.lushCaveWaterPoolChance;
        int radiusX = MapGenLushCaves.between(random, FFDConfig.lushCaveClayPatchMinRadius, FFDConfig.lushCaveClayPatchMaxRadius) + 1;
        int radiusZ = MapGenLushCaves.between(random, FFDConfig.lushCaveClayPatchMinRadius, FFDConfig.lushCaveClayPatchMaxRadius) + 1;
        int verticalRange = waterlogged ? FFDConfig.lushCaveWaterClayVerticalRange : FFDConfig.lushCaveDryClayVerticalRange;
        ArrayList<BlockPos> surface = new ArrayList<BlockPos>();
        for (int offsetX = -radiusX; offsetX <= radiusX; ++offsetX) {
            for (int offsetZ = -radiusZ; offsetZ <= radiusZ; ++offsetZ) {
                int depth;
                int groundY;
                int airY;
                int z;
                int x;
                if (!MapGenLushCaves.usePatchColumn(offsetX, offsetZ, radiusX, radiusZ, random, FFDConfig.lushCaveClayEdgeColumnChance) || !MapGenLushCaves.inChunk(x = localX + offsetX, z = localZ + offsetZ) || (airY = MapGenLushCaves.findFloorNear(primer, caverns, chunkX, chunkZ, x, z, floorY, verticalRange)) < 0 || !MapGenLushCaves.placeClayGround(primer, x, groundY = airY - 1, z, depth = FFDConfig.lushCaveClayPatchDepth + (random.nextFloat() < FFDConfig.lushCaveClayExtraBottomChance ? 1 : 0))) continue;
                surface.add(new BlockPos(x, groundY, z));
            }
        }
        ArrayList<BlockPos> vegetationSurface = surface;
        if (waterlogged) {
            vegetationSurface = new ArrayList();
            for (BlockPos pos : surface) {
                if (MapGenLushCaves.isClaySurfaceExposed(primer, pos)) continue;
                vegetationSurface.add(pos);
            }
            for (BlockPos pos : vegetationSurface) {
                primer.func_177855_a(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), Blocks.field_150355_j.func_176223_P());
            }
        }
        int n = dripleafChance = waterlogged ? FFDConfig.lushCaveWaterDripleafChance : FFDConfig.lushCaveDryDripleafChance;
        if (MapGenLushCaves.lushBlocks().hasDripleaf() && dripleafChance > 0) {
            for (BlockPos pos : vegetationSurface) {
                if (random.nextInt(100) >= dripleafChance) continue;
                MapGenLushCaves.placeDripleaf(primer, pos.func_177958_n(), waterlogged ? pos.func_177956_o() : pos.func_177956_o() + 1, pos.func_177952_p(), random);
            }
        }
    }

    private static boolean placeClayGround(ChunkPrimer primer, int x, int y, int z, int depth) {
        boolean placed = false;
        for (int offset = 0; offset < depth && y - offset > 0; ++offset) {
            int groundY = y - offset;
            IBlockState state = primer.func_177856_a(x, groundY, z);
            if (state.func_177230_c() == Blocks.field_150435_aG) {
                return true;
            }
            if (!MapGenLushCaves.isLushGroundReplaceable(state)) {
                return placed;
            }
            primer.func_177855_a(x, groundY, z, Blocks.field_150435_aG.func_176223_P());
            placed = true;
        }
        return placed;
    }

    private static boolean isClaySurfaceExposed(ChunkPrimer primer, BlockPos pos) {
        if (pos.func_177956_o() <= 0 || !MapGenLushCaves.isSolidGround(primer.func_177856_a(pos.func_177958_n(), pos.func_177956_o() - 1, pos.func_177952_p()))) {
            return true;
        }
        for (EnumFacing face : EnumFacing.Plane.HORIZONTAL) {
            int z;
            int x = pos.func_177958_n() + face.func_176730_m().func_177958_n();
            if (MapGenLushCaves.inChunk(x, z = pos.func_177952_p() + face.func_176730_m().func_177952_p()) && MapGenLushCaves.isSolidGround(primer.func_177856_a(x, pos.func_177956_o(), z))) continue;
            return true;
        }
        return false;
    }

    private static void placeFloorMossPatch(ChunkPrimer primer, List<Cavern> caverns, int chunkX, int chunkZ, int localX, int floorY, int localZ, Random random) {
        int radiusX = MapGenLushCaves.between(random, FFDConfig.lushCaveMossPatchMinRadius, FFDConfig.lushCaveMossPatchMaxRadius) + 1;
        int radiusZ = MapGenLushCaves.between(random, FFDConfig.lushCaveMossPatchMinRadius, FFDConfig.lushCaveMossPatchMaxRadius) + 1;
        for (int offsetX = -radiusX; offsetX <= radiusX; ++offsetX) {
            for (int offsetZ = -radiusZ; offsetZ <= radiusZ; ++offsetZ) {
                int surfaceY;
                int z;
                int x;
                if (!MapGenLushCaves.usePatchColumn(offsetX, offsetZ, radiusX, radiusZ, random) || !MapGenLushCaves.inChunk(x = localX + offsetX, z = localZ + offsetZ) || (surfaceY = MapGenLushCaves.findFloorNear(primer, caverns, chunkX, chunkZ, x, z, floorY, FFDConfig.lushCaveMossPatchVerticalRange)) < 0 || !MapGenLushCaves.isMossReplaceable(primer.func_177856_a(x, surfaceY - 1, z))) continue;
                primer.func_177855_a(x, surfaceY - 1, z, MapGenLushCaves.lushBlocks().mossBlock());
                if (!(random.nextFloat() < FFDConfig.lushCaveMossFloorVegetationChance)) continue;
                MapGenLushCaves.placeMossVegetation(primer, x, surfaceY, z, random);
            }
        }
    }

    private static boolean usePatchColumn(int offsetX, int offsetZ, int radiusX, int radiusZ, Random random) {
        return MapGenLushCaves.usePatchColumn(offsetX, offsetZ, radiusX, radiusZ, random, FFDConfig.lushCaveMossEdgeColumnChance);
    }

    private static boolean usePatchColumn(int offsetX, int offsetZ, int radiusX, int radiusZ, Random random, float edgeChance) {
        boolean zEdge;
        boolean xEdge = offsetX == -radiusX || offsetX == radiusX;
        boolean bl = zEdge = offsetZ == -radiusZ || offsetZ == radiusZ;
        if (xEdge && zEdge) {
            return false;
        }
        return !xEdge && !zEdge || random.nextFloat() <= edgeChance;
    }

    private static int findFloorNear(ChunkPrimer primer, List<Cavern> caverns, int chunkX, int chunkZ, int localX, int localZ, int startY, int range) {
        int offset;
        int y = startY;
        for (offset = 0; offset < range && y > 1 && MapGenLushCaves.isAir(primer.func_177856_a(localX, y, localZ)); --y, ++offset) {
        }
        for (offset = 0; offset < range && y < 254 && !MapGenLushCaves.isAir(primer.func_177856_a(localX, y, localZ)); ++y, ++offset) {
        }
        return y > 1 && y < 255 && MapGenLushCaves.isAir(primer.func_177856_a(localX, y, localZ)) && MapGenLushCaves.isSolidGround(primer.func_177856_a(localX, y - 1, localZ)) && MapGenLushCaves.isInsideCavern(caverns, chunkX, chunkZ, localX, y, localZ) ? y : -1;
    }

    private static int findCeilingNear(ChunkPrimer primer, List<Cavern> caverns, int chunkX, int chunkZ, int localX, int localZ, int startY, int range) {
        int offset;
        int y = startY;
        for (offset = 0; offset < range && y < 254 && MapGenLushCaves.isAir(primer.func_177856_a(localX, y, localZ)); ++y, ++offset) {
        }
        for (offset = 0; offset < range && y > 1 && !MapGenLushCaves.isAir(primer.func_177856_a(localX, y, localZ)); --y, ++offset) {
        }
        return y > 0 && y < 254 && MapGenLushCaves.isAir(primer.func_177856_a(localX, y, localZ)) && MapGenLushCaves.isSolidGround(primer.func_177856_a(localX, y + 1, localZ)) && MapGenLushCaves.isInsideCavern(caverns, chunkX, chunkZ, localX, y, localZ) ? y : -1;
    }

    private static void placeMossVegetation(ChunkPrimer primer, int localX, int y, int localZ, Random random) {
        if (!MapGenLushCaves.isAir(primer.func_177856_a(localX, y, localZ))) {
            return;
        }
        int choice = random.nextInt(96);
        if (choice < 4) {
            if (MapGenLushCaves.lushBlocks().hasAzalea()) {
                primer.func_177855_a(localX, y, localZ, MapGenLushCaves.lushBlocks().azalea(true));
            }
        } else if (choice < 11) {
            if (MapGenLushCaves.lushBlocks().hasAzalea()) {
                primer.func_177855_a(localX, y, localZ, MapGenLushCaves.lushBlocks().azalea(false));
            }
        } else if (choice < 36) {
            primer.func_177855_a(localX, y, localZ, MapGenLushCaves.lushBlocks().mossCarpet());
        } else if (choice < 86) {
            primer.func_177855_a(localX, y, localZ, Blocks.field_150329_H.func_176223_P().func_177226_a((IProperty)BlockTallGrass.field_176497_a, (Comparable)BlockTallGrass.EnumType.GRASS));
        } else if (y + 1 < 255 && MapGenLushCaves.isAir(primer.func_177856_a(localX, y + 1, localZ))) {
            primer.func_177855_a(localX, y, localZ, Blocks.field_150398_cm.func_176223_P().func_177226_a((IProperty)BlockDoublePlant.field_176493_a, (Comparable)BlockDoublePlant.EnumPlantType.GRASS).func_177226_a((IProperty)BlockDoublePlant.field_176492_b, (Comparable)BlockDoublePlant.EnumBlockHalf.LOWER));
            primer.func_177855_a(localX, y + 1, localZ, Blocks.field_150398_cm.func_176223_P().func_177226_a((IProperty)BlockDoublePlant.field_176493_a, (Comparable)BlockDoublePlant.EnumPlantType.GRASS).func_177226_a((IProperty)BlockDoublePlant.field_176492_b, (Comparable)BlockDoublePlant.EnumBlockHalf.UPPER));
        }
    }

    private static boolean isMossReplaceable(IBlockState state) {
        Block block = state.func_177230_c();
        return block == Blocks.field_150348_b || block == Blocks.field_150346_d || block == Blocks.field_150349_c || block == Blocks.field_150391_bh || MapGenLushCaves.lushBlocks().isMossBlock(state) || MapGenLushCaves.lushBlocks().isRootedDirt(state) || MapGenLushCaves.lushBlocks().isCaveVine(state);
    }

    private static boolean isLushGroundReplaceable(IBlockState state) {
        Block block = state.func_177230_c();
        return block == Blocks.field_150348_b || block == Blocks.field_150346_d || block == Blocks.field_150349_c || block == Blocks.field_150391_bh || block == Blocks.field_150435_aG || block == Blocks.field_150354_m || block == Blocks.field_150351_n || MapGenLushCaves.lushBlocks().isMossBlock(state) || MapGenLushCaves.lushBlocks().isRootedDirt(state);
    }

    private static void placeDripleaf(ChunkPrimer primer, int localX, int baseY, int localZ, Random random) {
        int offset;
        int stemHeight;
        if (!MapGenLushCaves.isDripleafGround(primer.func_177856_a(localX, baseY - 1, localZ)) || !MapGenLushCaves.isPlantSpace(primer.func_177856_a(localX, baseY, localZ))) {
            return;
        }
        EnumFacing facing = EnumFacing.func_176731_b((int)random.nextInt(4));
        if (random.nextInt(5) == 0) {
            if (!MapGenLushCaves.isPlantSpace(primer.func_177856_a(localX, baseY + 1, localZ))) {
                return;
            }
            IBlockState lower = MapGenLushCaves.lushBlocks().smallDripleaf(facing, BlockDoublePlant.EnumBlockHalf.LOWER, MapGenLushCaves.isSourceWater(primer.func_177856_a(localX, baseY, localZ)));
            IBlockState upper = MapGenLushCaves.lushBlocks().smallDripleaf(facing, BlockDoublePlant.EnumBlockHalf.UPPER, MapGenLushCaves.isSourceWater(primer.func_177856_a(localX, baseY + 1, localZ)));
            primer.func_177855_a(localX, baseY, localZ, lower);
            primer.func_177855_a(localX, baseY + 1, localZ, upper);
            return;
        }
        int n = stemHeight = random.nextInt(3) < 2 ? random.nextInt(5) : 0;
        if (baseY + stemHeight >= 255) {
            return;
        }
        for (offset = 0; offset <= stemHeight; ++offset) {
            if (MapGenLushCaves.isPlantSpace(primer.func_177856_a(localX, baseY + offset, localZ))) continue;
            return;
        }
        for (offset = 0; offset < stemHeight; ++offset) {
            IBlockState oldState = primer.func_177856_a(localX, baseY + offset, localZ);
            primer.func_177855_a(localX, baseY + offset, localZ, MapGenLushCaves.lushBlocks().bigDripleafStem(facing, MapGenLushCaves.isSourceWater(oldState)));
        }
        IBlockState oldHead = primer.func_177856_a(localX, baseY + stemHeight, localZ);
        primer.func_177855_a(localX, baseY + stemHeight, localZ, MapGenLushCaves.lushBlocks().bigDripleaf(facing, MapGenLushCaves.isSourceWater(oldHead)));
    }

    private static void placeRootedAzaleaTree(ChunkPrimer primer, List<Cavern> caverns, int chunkX, int chunkZ, int originX, int originY, int originZ, Random random) {
        if (!MapGenLushCaves.isAir(primer.func_177856_a(originX, originY, originZ))) {
            return;
        }
        int maxY = Math.min(254, originY + FFDConfig.lushCaveRootColumnMaxHeight);
        for (int treeY = originY + 1; treeY <= maxY; ++treeY) {
            if (!MapGenLushCaves.isAllowedTreePosition(primer, originX, treeY, originZ) || !MapGenLushCaves.hasRequiredTreeSpace(primer, originX, treeY, originZ) || !MapGenLushCaves.placeAzaleaTree(primer, originX, treeY, originZ, random)) continue;
            MapGenLushCaves.placeRootedDirtColumn(primer, originX, originY, originZ, treeY - 1, random);
            MapGenLushCaves.placeHangingRoots(primer, caverns, chunkX, chunkZ, originX, originY, originZ, random);
            return;
        }
    }

    private static boolean isAllowedTreePosition(ChunkPrimer primer, int localX, int y, int localZ) {
        return y > 0 && y < 255 && MapGenLushCaves.isTreeReplaceable(primer.func_177856_a(localX, y, localZ)) && MapGenLushCaves.isAzaleaGround(primer.func_177856_a(localX, y - 1, localZ));
    }

    private static boolean hasRequiredTreeSpace(ChunkPrimer primer, int localX, int treeY, int localZ) {
        for (int offset = 1; offset <= FFDConfig.lushCaveRequiredVerticalSpaceForTree; ++offset) {
            int blocksAboveGround;
            int y = treeY + offset;
            if (y >= 255) {
                return false;
            }
            IBlockState state = primer.func_177856_a(localX, y, localZ);
            if (MapGenLushCaves.isAir(state) || (blocksAboveGround = offset + 1) <= FFDConfig.lushCaveAllowedVerticalWaterForTree && state.func_185904_a() == Material.field_151586_h) continue;
            return false;
        }
        return true;
    }

    private static boolean placeAzaleaTree(ChunkPrimer primer, int baseX, int baseY, int baseZ, Random random) {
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
        for (BlockPos logPos : logs) {
            if (MapGenLushCaves.inChunk(logPos.func_177958_n(), logPos.func_177952_p()) && logPos.func_177956_o() > 0 && logPos.func_177956_o() < 255 && MapGenLushCaves.isTreeReplaceable(primer.func_177856_a(logPos.func_177958_n(), logPos.func_177956_o(), logPos.func_177952_p()))) continue;
            return false;
        }
        if (MapGenLushCaves.lushBlocks().hasRootedDirt()) {
            primer.func_177855_a(baseX, baseY - 1, baseZ, MapGenLushCaves.lushBlocks().rootedDirt());
        }
        for (BlockPos logPos : logs) {
            primer.func_177855_a(logPos.func_177958_n(), logPos.func_177956_o(), logPos.func_177952_p(), MapGenLushCaves.oakLog());
        }
        for (BlockPos foliagePoint : foliagePoints) {
            MapGenLushCaves.placeRandomFoliage(primer, random, foliagePoint);
        }
        return true;
    }

    private static void placeRandomFoliage(ChunkPrimer primer, Random random, BlockPos origin) {
        for (int attempt = 0; attempt < 50; ++attempt) {
            int x = origin.func_177958_n() + random.nextInt(3) - random.nextInt(3);
            int y = origin.func_177956_o() + random.nextInt(2) - random.nextInt(2);
            int z = origin.func_177952_p() + random.nextInt(3) - random.nextInt(3);
            if (!MapGenLushCaves.inChunk(x, z) || y <= 0 || y >= 255 || !MapGenLushCaves.isTreeReplaceable(primer.func_177856_a(x, y, z))) continue;
            IBlockState leaves = MapGenLushCaves.lushBlocks().azaleaLeaves(random.nextInt(4) == 0);
            primer.func_177855_a(x, y, z, leaves);
        }
    }

    private static void placeRootedDirtColumn(ChunkPrimer primer, int originX, int originY, int originZ, int targetY, Random random) {
        if (!MapGenLushCaves.lushBlocks().hasRootedDirt()) {
            return;
        }
        for (int y = originY; y < targetY; ++y) {
            for (int attempt = 0; attempt < FFDConfig.lushCaveRootPlacementAttempts; ++attempt) {
                int z;
                int x = originX + random.nextInt(FFDConfig.lushCaveRootRadius) - random.nextInt(FFDConfig.lushCaveRootRadius);
                if (!MapGenLushCaves.inChunk(x, z = originZ + random.nextInt(FFDConfig.lushCaveRootRadius) - random.nextInt(FFDConfig.lushCaveRootRadius)) || !MapGenLushCaves.isRootReplaceable(primer.func_177856_a(x, y, z))) continue;
                primer.func_177855_a(x, y, z, MapGenLushCaves.lushBlocks().rootedDirt());
            }
        }
    }

    private static void placeHangingRoots(ChunkPrimer primer, List<Cavern> caverns, int chunkX, int chunkZ, int originX, int originY, int originZ, Random random) {
        if (!MapGenLushCaves.lushBlocks().hasHangingRoots()) {
            return;
        }
        for (int attempt = 0; attempt < FFDConfig.lushCaveHangingRootPlacementAttempts; ++attempt) {
            int worldZ;
            int worldX;
            int x = originX + random.nextInt(FFDConfig.lushCaveHangingRootRadius) - random.nextInt(FFDConfig.lushCaveHangingRootRadius);
            int y = originY + random.nextInt(FFDConfig.lushCaveHangingRootsVerticalSpan) - random.nextInt(FFDConfig.lushCaveHangingRootsVerticalSpan);
            int z = originZ + random.nextInt(FFDConfig.lushCaveHangingRootRadius) - random.nextInt(FFDConfig.lushCaveHangingRootRadius);
            if (!MapGenLushCaves.inChunk(x, z) || y <= 0 || y >= 254 || !MapGenLushCaves.isAir(primer.func_177856_a(x, y, z)) || !MapGenLushCaves.isSolidGround(primer.func_177856_a(x, y + 1, z)) || !MapGenLushCaves.containsCavern(caverns, (double)(worldX = chunkX * 16 + x) + 0.5, (double)y + 0.5, (double)(worldZ = chunkZ * 16 + z) + 0.5)) continue;
            primer.func_177855_a(x, y, z, MapGenLushCaves.lushBlocks().hangingRoots());
        }
    }

    private static boolean canCarve(IBlockState state) {
        Block block = state.func_177230_c();
        return block == Blocks.field_150348_b || block == Blocks.field_150346_d || block == Blocks.field_150349_c || block == Blocks.field_150351_n || block == Blocks.field_150435_aG || block == Blocks.field_150354_m || block == Blocks.field_150322_A || block == Blocks.field_180395_cM;
    }

    private static boolean isSolidGround(IBlockState state) {
        return state.func_185904_a().func_76220_a();
    }

    private static boolean isDripleafGround(IBlockState state) {
        Block block = state.func_177230_c();
        return block == Blocks.field_150349_c || block == Blocks.field_150346_d || block == Blocks.field_150435_aG || block == Blocks.field_150391_bh || block == Blocks.field_150458_ak || MapGenLushCaves.lushBlocks().isMossBlock(state) || MapGenLushCaves.lushBlocks().isRootedDirt(state);
    }

    private static boolean isRootReplaceable(IBlockState state) {
        Block block = state.func_177230_c();
        return block == Blocks.field_150348_b || block == Blocks.field_150346_d || block == Blocks.field_150349_c || block == Blocks.field_150354_m || block == Blocks.field_150351_n || block == Blocks.field_150435_aG || block == Blocks.field_150405_ch || block == Blocks.field_150406_ce || block == Blocks.field_150433_aE || block == Blocks.field_150391_bh || MapGenLushCaves.lushBlocks().isMossBlock(state) || MapGenLushCaves.lushBlocks().isRootedDirt(state);
    }

    private static boolean isTreeReplaceable(IBlockState state) {
        Material material = state.func_185904_a();
        return material == Material.field_151579_a || material == Material.field_151585_k || material == Material.field_151582_l || material == Material.field_151584_j || material == Material.field_151586_h || state.func_177230_c() == Blocks.field_150431_aC || MapGenLushCaves.lushBlocks().isHangingRoots(state) || MapGenLushCaves.lushBlocks().isCaveVine(state);
    }

    private static boolean isPlantSpace(IBlockState state) {
        return MapGenLushCaves.isAir(state) || state.func_177230_c() == Blocks.field_150355_j || state.func_177230_c() == Blocks.field_150358_i;
    }

    private static boolean isAzaleaGround(IBlockState state) {
        Block block = state.func_177230_c();
        return block == Blocks.field_150349_c || block == Blocks.field_150346_d || block == Blocks.field_150391_bh || block == Blocks.field_150458_ak || block == Blocks.field_150435_aG || MapGenLushCaves.lushBlocks().isMossBlock(state) || MapGenLushCaves.lushBlocks().isRootedDirt(state);
    }

    private static FFDLushCaveBlockProvider lushBlocks() {
        return FFDLushCaveBlockProvider.get();
    }

    private static boolean isSourceWater(IBlockState state) {
        return state.func_185904_a() == Material.field_151586_h && state.func_177227_a().contains(BlockLiquid.field_176367_b) && (Integer)state.func_177229_b((IProperty)BlockLiquid.field_176367_b) == 0;
    }

    private static boolean isAir(IBlockState state) {
        return state.func_185904_a() == Material.field_151579_a;
    }

    private static boolean containsCavern(List<Cavern> caverns, double x, double y, double z) {
        for (Cavern cavern : caverns) {
            if (!cavern.contains(x, y, z)) continue;
            return true;
        }
        return false;
    }

    private static boolean inChunk(int localX, int localZ) {
        return localX >= 0 && localX < 16 && localZ >= 0 && localZ < 16;
    }

    private static int sampleY(Random random) {
        return MapGenLushCaves.between(random, FFDConfig.lushCaveMinY, FFDConfig.lushCaveMaxY);
    }

    private static int between(Random random, int minimum, int maximum) {
        return minimum + random.nextInt(maximum - minimum + 1);
    }

    private static Random regionRandom(long worldSeed, int x, int z, long salt) {
        long seed = worldSeed ^ salt;
        seed ^= (long)x * 341873128712L;
        return new Random(seed ^= (long)z * 132897987541L);
    }

    private static IBlockState oakLog() {
        return Blocks.field_150364_r.func_176223_P().func_177226_a((IProperty)BlockOldLog.field_176301_b, (Comparable)BlockPlanks.EnumType.OAK).func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)BlockLog.EnumAxis.Y);
    }

    private static final class Cavern {
        private final Lobe[] chambers;
        private final Tunnel[] tunnels;
        private final int regionCenterX;
        private final int regionCenterZ;
        private final double regionRadiusX;
        private final double regionRadiusZ;
        private final double regionRotationSin;
        private final double regionRotationCos;
        private final double boundaryPhaseX;
        private final double boundaryPhaseZ;
        private final int minX;
        private final int maxX;
        private final int minY;
        private final int maxY;
        private final int minZ;
        private final int maxZ;
        private final int carvingMinX;
        private final int carvingMaxX;
        private final int carvingMinY;
        private final int carvingMaxY;
        private final int carvingMinZ;
        private final int carvingMaxZ;

        private Cavern(int centerX, int centerY, int centerZ, int horizontalRadius, int verticalRadius, int regionRadius, Random random) {
            this.regionCenterX = centerX;
            this.regionCenterZ = centerZ;
            this.regionRadiusX = (double)regionRadius * (0.88 + random.nextDouble() * 0.24);
            this.regionRadiusZ = (double)regionRadius * (0.88 + random.nextDouble() * 0.24);
            double rotation = random.nextDouble() * Math.PI * 2.0;
            this.regionRotationSin = Math.sin(rotation);
            this.regionRotationCos = Math.cos(rotation);
            this.boundaryPhaseX = random.nextDouble() * Math.PI * 2.0;
            this.boundaryPhaseZ = random.nextDouble() * Math.PI * 2.0;
            ArrayList<Lobe> generatedChambers = new ArrayList<Lobe>();
            ArrayList<Tunnel> generatedTunnels = new ArrayList<Tunnel>();
            generatedChambers.add(new Lobe(centerX, centerY, centerZ, Math.max(6, horizontalRadius), verticalRadius, Math.max(6, (int)Math.round((double)horizontalRadius * (0.82 + random.nextDouble() * 0.28)))));
            int branchCount = MapGenLushCaves.between(random, FFDConfig.lushCaveMinBranches, FFDConfig.lushCaveMaxBranches);
            double baseAngle = random.nextDouble() * Math.PI * 2.0;
            int minCenterY = FFDConfig.lushCaveMinY + verticalRadius;
            int maxCenterY = FFDConfig.lushCaveMaxY - verticalRadius;
            for (int branch = 0; branch < branchCount; ++branch) {
                double angle = baseAngle + Math.PI * 2 * (double)branch / (double)branchCount + (random.nextDouble() - 0.5) * 0.55;
                int allowedLength = Math.max(8, (int)Math.floor((double)regionRadius * 0.78));
                int maximumLength = Math.min(FFDConfig.lushCaveMaxBranchLength, allowedLength);
                int minimumLength = Math.min(FFDConfig.lushCaveMinBranchLength, maximumLength);
                int length = MapGenLushCaves.between(random, minimumLength, maximumLength);
                double bend = (random.nextDouble() - 0.5) * (double)length * 0.36;
                double perpendicularX = -Math.sin(angle);
                double perpendicularZ = Math.cos(angle);
                double middleX = (double)centerX + Math.cos(angle) * (double)length * 0.48 + perpendicularX * bend;
                double middleZ = (double)centerZ + Math.sin(angle) * (double)length * 0.48 + perpendicularZ * bend;
                double endX = (double)centerX + Math.cos(angle) * (double)length;
                double endZ = (double)centerZ + Math.sin(angle) * (double)length;
                int verticalRange = Math.max(2, Math.min(10, (FFDConfig.lushCaveMaxY - FFDConfig.lushCaveMinY) / 4));
                int endY = Cavern.clamp(centerY + random.nextInt(verticalRange * 2 + 1) - verticalRange, minCenterY, maxCenterY);
                int middleY = Cavern.clamp((centerY + endY) / 2 + random.nextInt(5) - 2, minCenterY, maxCenterY);
                int tunnelRadius = MapGenLushCaves.between(random, FFDConfig.lushCaveMinTunnelRadius, FFDConfig.lushCaveMaxTunnelRadius);
                generatedTunnels.add(new Tunnel(centerX, centerY, centerZ, middleX, middleY, middleZ, tunnelRadius + 1, tunnelRadius));
                generatedTunnels.add(new Tunnel(middleX, middleY, middleZ, endX, endY, endZ, tunnelRadius, Math.max(2, tunnelRadius - 1)));
                int endRadius = Math.max(5, (int)Math.round((double)horizontalRadius * (0.65 + random.nextDouble() * 0.35)));
                int endVerticalRadius = Math.max(4, (int)Math.round((double)verticalRadius * (0.7 + random.nextDouble() * 0.25)));
                generatedChambers.add(new Lobe((int)Math.round(endX), endY, (int)Math.round(endZ), endRadius, endVerticalRadius, Math.max(5, (int)Math.round((double)endRadius * (0.8 + random.nextDouble() * 0.35)))));
                if (branch % 2 != 0) continue;
                int middleRadius = Math.max(4, endRadius - 2);
                generatedChambers.add(new Lobe((int)Math.round(middleX), middleY, (int)Math.round(middleZ), middleRadius, Math.max(3, endVerticalRadius - 2), middleRadius));
            }
            this.chambers = generatedChambers.toArray(new Lobe[0]);
            this.tunnels = generatedTunnels.toArray(new Tunnel[0]);
            int foundMinX = Integer.MAX_VALUE;
            int foundMaxX = Integer.MIN_VALUE;
            int foundMinY = Integer.MAX_VALUE;
            int foundMaxY = Integer.MIN_VALUE;
            int foundMinZ = Integer.MAX_VALUE;
            int foundMaxZ = Integer.MIN_VALUE;
            for (Lobe chamber : this.chambers) {
                foundMinX = Math.min(foundMinX, chamber.minX());
                foundMaxX = Math.max(foundMaxX, chamber.maxX());
                foundMinY = Math.min(foundMinY, chamber.minY());
                foundMaxY = Math.max(foundMaxY, chamber.maxY());
                foundMinZ = Math.min(foundMinZ, chamber.minZ());
                foundMaxZ = Math.max(foundMaxZ, chamber.maxZ());
            }
            for (Tunnel tunnel : this.tunnels) {
                foundMinX = Math.min(foundMinX, tunnel.minX());
                foundMaxX = Math.max(foundMaxX, tunnel.maxX());
                foundMinY = Math.min(foundMinY, tunnel.minY());
                foundMaxY = Math.max(foundMaxY, tunnel.maxY());
                foundMinZ = Math.min(foundMinZ, tunnel.minZ());
                foundMaxZ = Math.max(foundMaxZ, tunnel.maxZ());
            }
            this.carvingMinX = foundMinX;
            this.carvingMaxX = foundMaxX;
            this.carvingMinY = foundMinY;
            this.carvingMaxY = foundMaxY;
            this.carvingMinZ = foundMinZ;
            this.carvingMaxZ = foundMaxZ;
            int horizontalReach = (int)Math.ceil(Math.max(this.regionRadiusX, this.regionRadiusZ) * 1.18);
            this.minX = centerX - horizontalReach;
            this.maxX = centerX + horizontalReach;
            this.minY = FFDConfig.lushCaveMinY;
            this.maxY = FFDConfig.lushCaveMaxY;
            this.minZ = centerZ - horizontalReach;
            this.maxZ = centerZ + horizontalReach;
        }

        private boolean intersectsChunk(int chunkX, int chunkZ) {
            int chunkMinX = chunkX * 16;
            int chunkMinZ = chunkZ * 16;
            return this.maxX >= chunkMinX && this.minX <= chunkMinX + 15 && this.maxZ >= chunkMinZ && this.minZ <= chunkMinZ + 15;
        }

        private boolean carvingIntersectsChunk(int chunkX, int chunkZ) {
            int chunkMinX = chunkX * 16;
            int chunkMinZ = chunkZ * 16;
            return this.carvingMaxX >= chunkMinX && this.carvingMinX <= chunkMinX + 15 && this.carvingMaxZ >= chunkMinZ && this.carvingMinZ <= chunkMinZ + 15;
        }

        private boolean contains(double x, double y, double z) {
            if (y < (double)this.minY || y > (double)this.maxY) {
                return false;
            }
            double offsetX = x - (double)this.regionCenterX;
            double offsetZ = z - (double)this.regionCenterZ;
            double rotatedX = offsetX * this.regionRotationCos + offsetZ * this.regionRotationSin;
            double normalizedX = rotatedX / this.regionRadiusX;
            double rotatedZ = -offsetX * this.regionRotationSin + offsetZ * this.regionRotationCos;
            double normalizedZ = rotatedZ / this.regionRadiusZ;
            double boundary = 1.0 + Math.sin(x * 0.065 + this.boundaryPhaseX) * 0.08 + Math.sin(z * 0.057 + this.boundaryPhaseZ) * 0.07;
            return normalizedX * normalizedX + normalizedZ * normalizedZ <= boundary * boundary;
        }

        private boolean shouldCarve(double x, double y, double z) {
            for (Lobe lobe : this.chambers) {
                if (!lobe.contains(x, y, z)) continue;
                return true;
            }
            for (Tunnel tunnel : this.tunnels) {
                if (!tunnel.contains(x, y, z)) continue;
                return true;
            }
            return false;
        }

        private static int clamp(int value, int minimum, int maximum) {
            if (maximum < minimum) {
                return (minimum + maximum) / 2;
            }
            return Math.max(minimum, Math.min(maximum, value));
        }

        private int minX() {
            return this.minX;
        }

        private int maxX() {
            return this.maxX;
        }

        private int minY() {
            return this.minY;
        }

        private int maxY() {
            return this.maxY;
        }

        private int minZ() {
            return this.minZ;
        }

        private int maxZ() {
            return this.maxZ;
        }

        private int carvingMinX() {
            return this.carvingMinX;
        }

        private int carvingMaxX() {
            return this.carvingMaxX;
        }

        private int carvingMinY() {
            return this.carvingMinY;
        }

        private int carvingMaxY() {
            return this.carvingMaxY;
        }

        private int carvingMinZ() {
            return this.carvingMinZ;
        }

        private int carvingMaxZ() {
            return this.carvingMaxZ;
        }

        private static final class Tunnel {
            private final double startX;
            private final double startY;
            private final double startZ;
            private final double deltaX;
            private final double deltaY;
            private final double deltaZ;
            private final double lengthSquared;
            private final double startRadius;
            private final double endRadius;

            private Tunnel(double startX, double startY, double startZ, double endX, double endY, double endZ, double startRadius, double endRadius) {
                this.startX = startX;
                this.startY = startY;
                this.startZ = startZ;
                this.deltaX = endX - startX;
                this.deltaY = endY - startY;
                this.deltaZ = endZ - startZ;
                this.lengthSquared = this.deltaX * this.deltaX + this.deltaY * this.deltaY + this.deltaZ * this.deltaZ;
                this.startRadius = startRadius;
                this.endRadius = endRadius;
            }

            private boolean contains(double x, double y, double z) {
                double relativeX = x - this.startX;
                double relativeY = y - this.startY;
                double relativeZ = z - this.startZ;
                double progress = this.lengthSquared <= 0.0 ? 0.0 : (relativeX * this.deltaX + relativeY * this.deltaY + relativeZ * this.deltaZ) / this.lengthSquared;
                progress = Math.max(0.0, Math.min(1.0, progress));
                double nearestX = this.startX + this.deltaX * progress;
                double nearestY = this.startY + this.deltaY * progress;
                double nearestZ = this.startZ + this.deltaZ * progress;
                double radius = this.startRadius + (this.endRadius - this.startRadius) * progress;
                double horizontalX = (x - nearestX) / radius;
                double vertical = (y - nearestY) / Math.max(2.0, radius * 0.72);
                double horizontalZ = (z - nearestZ) / radius;
                return horizontalX * horizontalX + vertical * vertical + horizontalZ * horizontalZ < 1.0;
            }

            private int minX() {
                return (int)Math.floor(Math.min(this.startX, this.startX + this.deltaX) - Math.max(this.startRadius, this.endRadius));
            }

            private int maxX() {
                return (int)Math.ceil(Math.max(this.startX, this.startX + this.deltaX) + Math.max(this.startRadius, this.endRadius));
            }

            private int minY() {
                return (int)Math.floor(Math.min(this.startY, this.startY + this.deltaY) - Math.max(this.startRadius, this.endRadius));
            }

            private int maxY() {
                return (int)Math.ceil(Math.max(this.startY, this.startY + this.deltaY) + Math.max(this.startRadius, this.endRadius));
            }

            private int minZ() {
                return (int)Math.floor(Math.min(this.startZ, this.startZ + this.deltaZ) - Math.max(this.startRadius, this.endRadius));
            }

            private int maxZ() {
                return (int)Math.ceil(Math.max(this.startZ, this.startZ + this.deltaZ) + Math.max(this.startRadius, this.endRadius));
            }
        }

        private static final class Lobe {
            private final int centerX;
            private final int centerY;
            private final int centerZ;
            private final int radiusX;
            private final int radiusY;
            private final int radiusZ;

            private Lobe(int centerX, int centerY, int centerZ, int radiusX, int radiusY, int radiusZ) {
                this.centerX = centerX;
                this.centerY = centerY;
                this.centerZ = centerZ;
                this.radiusX = radiusX;
                this.radiusY = radiusY;
                this.radiusZ = radiusZ;
            }

            private boolean contains(double x, double y, double z) {
                double normalizedX = (x - (double)this.centerX) / (double)this.radiusX;
                double normalizedY = (y - (double)this.centerY) / (double)this.radiusY;
                double normalizedZ = (z - (double)this.centerZ) / (double)this.radiusZ;
                return normalizedX * normalizedX + normalizedY * normalizedY + normalizedZ * normalizedZ < 1.0;
            }

            private int minX() {
                return this.centerX - this.radiusX;
            }

            private int maxX() {
                return this.centerX + this.radiusX;
            }

            private int minY() {
                return this.centerY - this.radiusY;
            }

            private int maxY() {
                return this.centerY + this.radiusY;
            }

            private int minZ() {
                return this.centerZ - this.radiusZ;
            }

            private int maxZ() {
                return this.centerZ + this.radiusZ;
            }
        }
    }

    private static final class PrimerBlockAccess
    implements IBlockAccess {
        private final ChunkPrimer primer;

        private PrimerBlockAccess(ChunkPrimer primer) {
            this.primer = primer;
        }

        public TileEntity func_175625_s(BlockPos pos) {
            return null;
        }

        public int func_175626_b(BlockPos pos, int lightValue) {
            return 0;
        }

        public IBlockState func_180495_p(BlockPos pos) {
            return MapGenLushCaves.inChunk(pos.func_177958_n(), pos.func_177952_p()) && pos.func_177956_o() >= 0 && pos.func_177956_o() < 256 ? this.primer.func_177856_a(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p()) : Blocks.field_150350_a.func_176223_P();
        }

        public boolean func_175623_d(BlockPos pos) {
            IBlockState state = this.func_180495_p(pos);
            return state.func_177230_c().isAir(state, (IBlockAccess)this, pos);
        }

        public Biome func_180494_b(BlockPos pos) {
            return Biomes.field_76772_c;
        }

        public int func_175627_a(BlockPos pos, EnumFacing direction) {
            return 0;
        }

        public WorldType func_175624_G() {
            return WorldType.field_77137_b;
        }

        public boolean isSideSolid(BlockPos pos, EnumFacing side, boolean defaultValue) {
            IBlockState state = this.func_180495_p(pos);
            return state.isSideSolid((IBlockAccess)this, pos, side);
        }
    }
}

