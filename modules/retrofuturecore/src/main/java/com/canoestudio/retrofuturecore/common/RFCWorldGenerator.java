package com.canoestudio.retrofuturecore.common;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.BlockNewLeaf;
import net.minecraft.block.BlockNewLog;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.NoiseGeneratorPerlin;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.fml.common.IWorldGenerator;
import com.canoestudio.retrofuturecore.common.block.BlockBeehive;
import com.canoestudio.retrofuturecore.common.block.BlockKelpHead;
import com.canoestudio.retrofuturecore.common.block.BlockSeaPickle;
import com.canoestudio.retrofuturecore.common.block.BlockSweetBerryBush;
import com.canoestudio.retrofuturecore.common.block.WaterloggedPlantFluid;
import com.canoestudio.retrofuturecore.common.biome.BiomeModernOcean;
import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import com.canoestudio.retrofuturecore.common.tile.TileEntityBeehive;
import com.canoestudio.retrofuturecore.common.worldgen.WorldGenCoralReefs;
import com.canoestudio.retrofuturecore.common.worldgen.WorldGenModernIcebergs;
import com.canoestudio.retrofuturecore.common.worldgen.WorldGenModernFlowers;
import com.canoestudio.retrofuturecore.common.worldgen.WorldGenLegacyAmethystGeodes;
import com.canoestudio.retrofuturecore.common.worldgen.WorldGenAncientDebris;
import com.canoestudio.retrofuturecore.common.worldgen.WorldGenBlackstoneOre;
import com.canoestudio.retrofuturecore.common.worldgen.RFCOceanStructures;
import com.canoestudio.retrofuturecore.common.worldgen.BeeNestLeaves;
import com.canoestudio.retrofuturecore.core.RFCHeightHooks;

public class RFCWorldGenerator implements IWorldGenerator {
    private static final int WORLDGEN_FLAGS = 2 | 16;
    private static final NoiseGeneratorPerlin KELP_NOISE =
            new NoiseGeneratorPerlin(new Random(2345L), 1);
    private final WorldGenLegacyAmethystGeodes legacyGeodes = new WorldGenLegacyAmethystGeodes();
    private final WorldGenAncientDebris ancientDebris = new WorldGenAncientDebris();
    private final WorldGenBlackstoneOre blackstoneOre = new WorldGenBlackstoneOre();

    @Override
    public void generate(Random random, int chunkX, int chunkZ, World world,
                         net.minecraft.world.gen.IChunkGenerator chunkGenerator,
                         net.minecraft.world.chunk.IChunkProvider chunkProvider) {
        if (world.provider.getDimension() == -1 && RFCItems.isNetheriteEnabled()
                && RFCItems.isBlockRegistered(RFCBlocks.ANCIENT_DEBRIS)) {
            ancientDebris.generate(world, chunkX, chunkZ);
        }
        if (world.provider.getDimension() == -1 && RFCItems.isBlackstoneEnabled()
                && RFCItems.isBlockRegistered(RFCBlocks.BLACKSTONE)) {
            blackstoneOre.generate(world, random, chunkX, chunkZ);
            return;
        }
        if (world.provider.getDimension() != 0) {
            return;
        }
        try (RFCHeightHooks.WorldgenHeightScope ignored = RFCHeightHooks.enterExtendedWorldgenHeight();
             WaterloggedPlantFluid.WorldgenScope ignoredFluid = WaterloggedPlantFluid.enterWorldgen()) {
            BlockPos chunkOrigin = new BlockPos(chunkX * 16, 0, chunkZ * 16);
            Biome biome = world.getBiome(chunkOrigin);
            Random flowerRandom = new Random(world.getSeed()
                    ^ ((long) chunkX * 341873128712L) ^ ((long) chunkZ * 132897987541L));
            WorldGenModernFlowers.generate(flowerRandom, chunkX, chunkZ, world,
                    world.getBiome(chunkOrigin.add(8, 0, 8)));
            RFCOceanStructures.generate(world, chunkX, chunkZ);
            com.canoestudio.retrofuturecore.common.worldgen.MapGenRFCRuinedPortal.generate(world, chunkX, chunkZ);
            com.canoestudio.retrofuturecore.common.worldgen.RFCModernStructures.generate(world, chunkX, chunkZ);
            if (!RFCHeightHooks.isExtended(world)) {
                new WorldGenModernIcebergs(world.getSeed()).generate(world, chunkX, chunkZ);
                legacyGeodes.generate(world, chunkX, chunkZ);
            }
            if (RFCItems.isBlockRegistered(RFCBlocks.SWEET_BERRY_BUSH)
                    && BiomeDictionary.hasType(biome, BiomeDictionary.Type.CONIFEROUS)) {
                int rarity = BiomeDictionary.hasType(biome, BiomeDictionary.Type.SNOWY)
                        ? RFCConfig.sweetBerryRareRarity : RFCConfig.sweetBerryCommonRarity;
                if (random.nextInt(rarity) == 0) {
                    generateSweetBerryPatch(random, chunkX, chunkZ, world,
                            BiomeDictionary.hasType(biome, BiomeDictionary.Type.SNOWY));
                }
            }

            Biome aquaticBiome = world.getBiome(new BlockPos(chunkX * 16 + 8, 0, chunkZ * 16 + 8));
            WorldGenCoralReefs.generate(random, chunkX, chunkZ, world);
            if (RFCItems.isBlockRegistered(RFCBlocks.KELP)
                    && BiomeDictionary.hasType(aquaticBiome, BiomeDictionary.Type.OCEAN)
                    && !isFrozenOcean(aquaticBiome) && !isWarmOceanOnly(aquaticBiome)) {
                generateKelp(random, chunkX, chunkZ, world, aquaticBiome);
            }

            SeagrassSettings seagrass = getSeagrassSettings(aquaticBiome);
            if (RFCItems.isBlockRegistered(RFCBlocks.SEAGRASS)
                    && seagrass != null && !isFrozenOcean(aquaticBiome)) {
                generateSeagrass(random, chunkX, chunkZ, world, seagrass);
            }

            if (RFCItems.isBlockRegistered(RFCBlocks.SEA_PICKLE)
                    && WorldGenCoralReefs.isWarmOceanClimate(world,
                    chunkX * 16 + 8, chunkZ * 16 + 8)
                    && random.nextInt(RFCConfig.seaPickleRarity) == 0) {
                generateSeaPickles(random, chunkX, chunkZ, world);
            }

            if (seagrass != null) {
                for (int x = chunkX - 1; x <= chunkX + 1; x++) {
                    for (int z = chunkZ - 1; z <= chunkZ + 1; z++) {
                        net.minecraft.world.chunk.Chunk chunk = chunkProvider.getLoadedChunk(x, z);
                        if (chunk != null) {
                            chunk.setLightPopulated(false);
                        }
                    }
                }
            }
        }
    }

    private static void generateSweetBerryPatch(Random random, int chunkX, int chunkZ, World world,
                                                boolean snowy) {
        int baseX = chunkX * 16 + random.nextInt(16);
        int baseZ = chunkZ * 16 + random.nextInt(16);
        Biome baseBiome = world.getBiome(new BlockPos(baseX, 0, baseZ));
        if (!BiomeDictionary.hasType(baseBiome, BiomeDictionary.Type.CONIFEROUS)
                || BiomeDictionary.hasType(baseBiome, BiomeDictionary.Type.SNOWY) != snowy) {
            return;
        }
        int baseY = world.getHeight(baseX, baseZ);
        for (int attempt = 0; attempt < RFCConfig.sweetBerryPatchAttempts; attempt++) {
            BlockPos pos = new BlockPos(
                    baseX + triangleOffset(random, RFCConfig.sweetBerryHorizontalOffset),
                    baseY + triangleOffset(random, RFCConfig.sweetBerryVerticalOffset),
                    baseZ + triangleOffset(random, RFCConfig.sweetBerryHorizontalOffset));
            if (isInChunk(pos, chunkX, chunkZ) && world.isAirBlock(pos)
                    && world.getBlockState(pos.down()).getBlock() == Blocks.GRASS) {
                world.setBlockState(pos, RFCBlocks.SWEET_BERRY_BUSH.getDefaultState()
                        .withProperty(BlockSweetBerryBush.AGE, 3), WORLDGEN_FLAGS);
            }
        }
    }

    private static boolean isVerticalLog(World world, BlockPos pos) {
        if (!isTreeLog(world, pos)) {
            return false;
        }
        IBlockState state = world.getBlockState(pos);
        IProperty<?> axis = state.getBlock().getBlockState().getProperty("axis");
        return axis == null || "y".equalsIgnoreCase(state.getProperties().get(axis).toString());
    }

    private static boolean isTreeLog(World world, BlockPos pos) {
        return world.getBlockState(pos).getBlock().isWood(world, pos);
    }

    private static boolean hasLeavesNearby(World world, BlockPos trunkTop, int chunkX, int chunkZ) {
        return hasLeavesNearby(world, trunkTop, chunkX, chunkZ, true);
    }

    private static boolean hasLeavesNearby(World world, BlockPos trunkTop, int chunkX,
                                           int chunkZ, boolean restrictToChunk) {
        IBlockState trunk = world.getBlockState(trunkTop);
        for (BlockPos.MutableBlockPos pos : BlockPos.getAllInBoxMutable(trunkTop.add(-2, 0, -2),
                trunkTop.add(2, 4, 2))) {
            if (restrictToChunk && !isInChunk(pos, chunkX, chunkZ)) {
                continue;
            }
            IBlockState leaves = world.getBlockState(pos);
            if (leaves.getBlock().isLeaves(leaves, world, pos)
                    && BeeNestLeaves.matches(leaves) && sameVanillaTree(trunk, leaves)) {
                return true;
            }
        }
        return false;
    }

    private static boolean sameVanillaTree(IBlockState trunk, IBlockState leaves) {
        BlockPlanks.EnumType logType = trunk.getBlock() == Blocks.LOG
                ? trunk.getValue(BlockOldLog.VARIANT) : trunk.getBlock() == Blocks.LOG2
                ? trunk.getValue(BlockNewLog.VARIANT) : null;
        BlockPlanks.EnumType leafType = leaves.getBlock() == Blocks.LEAVES
                ? leaves.getValue(BlockOldLeaf.VARIANT) : leaves.getBlock() == Blocks.LEAVES2
                ? leaves.getValue(BlockNewLeaf.VARIANT) : null;
        return logType == null || leafType == null || logType == leafType;
    }

    private static boolean placeBeeNest(Random random, World world, BlockPos trunkTop,
                                        int chunkX, int chunkZ) {
        return placeBeeNest(random, world, trunkTop, chunkX, chunkZ, true);
    }

    private static boolean placeBeeNest(Random random, World world, BlockPos trunkTop,
                                        int chunkX, int chunkZ, boolean restrictToChunk) {
        EnumFacing[] directions = {EnumFacing.SOUTH, EnumFacing.WEST, EnumFacing.EAST};
        for (int depth = 0; depth < 4; depth++) {
            BlockPos trunk = trunkTop.down(depth);
            if (!isVerticalLog(world, trunk)) {
                continue;
            }
            int start = random.nextInt(directions.length);
            for (int index = 0; index < directions.length; index++) {
                EnumFacing placementSide = directions[(start + index) % directions.length];
                BlockPos nestPos = trunk.offset(placementSide);
                BlockPos entrancePos = nestPos.offset(EnumFacing.SOUTH);
                if ((restrictToChunk && (!isInChunk(nestPos, chunkX, chunkZ)
                        || !isInChunk(entrancePos, chunkX, chunkZ)))
                        || !world.isAirBlock(nestPos) || !world.isAirBlock(entrancePos)) {
                    continue;
                }
                world.setBlockState(nestPos, RFCBlocks.BEE_NEST.getDefaultState()
                        .withProperty(BlockBeehive.FACING, EnumFacing.SOUTH), WORLDGEN_FLAGS);
                TileEntity tile = world.getTileEntity(nestPos);
                if (tile instanceof TileEntityBeehive) {
                    int count = RFCConfig.beeNestMinBees + random.nextInt(
                            RFCConfig.beeNestMaxBees - RFCConfig.beeNestMinBees + 1);
                    ((TileEntityBeehive) tile).addNewBees(count, random);
                }
                return true;
            }
        }
        return false;
    }

    public static boolean tryAddSaplingBeeNest(Random random, World world, BlockPos trunkBase) {
        return tryAddSaplingBeeNest(random, world, trunkBase, hasNearbyFlower(world, trunkBase));
    }

    public static boolean tryAddSaplingBeeNest(Random random, World world, BlockPos trunkBase,
                                               boolean hadFlowers) {
        if (world.isRemote || !RFCItems.isBlockRegistered(RFCBlocks.BEE_NEST)
                || !com.canoestudio.retrofuturecore.common.registry.RFCEntities.isLocalBeeEnabled()) {
            return false;
        }
        IBlockState trunk = world.getBlockState(trunkBase);
        if (!isOakOrBirchLog(trunk) || !hadFlowers
                || random.nextFloat() >= 0.05F) {
            return false;
        }
        BlockPos trunkTop = trunkBase;
        while (trunkTop.getY() + 1 < RFCHeightHooks.maxYExclusive(world)
                && isVerticalLog(world, trunkTop.up())) {
            trunkTop = trunkTop.up();
        }
        if (!hasLeavesNearby(world, trunkTop, 0, 0, false)) {
            return false;
        }
        int lowestLeaves = trunkTop.getY() + 1;
        java.util.List<BlockPos> logs = new java.util.ArrayList<>();
        for (BlockPos trunkPos = trunkBase; trunkPos.getY() <= trunkTop.getY();
                trunkPos = trunkPos.up()) {
            if (!isVerticalLog(world, trunkPos)) continue;
            logs.add(trunkPos);
            for (BlockPos leafPos : BlockPos.getAllInBox(trunkPos.add(-2, 0, -2),
                    trunkPos.add(2, 1, 2))) {
                IBlockState leaves = world.getBlockState(leafPos);
                if (leaves.getBlock().isLeaves(leaves, world, leafPos)
                        && BeeNestLeaves.matches(leaves) && sameVanillaTree(trunk, leaves)) {
                    lowestLeaves = Math.min(lowestLeaves, leafPos.getY());
                }
            }
        }
        int nestY = Math.max(lowestLeaves - 1, trunkBase.getY() + 1);
        java.util.List<BlockPos> candidates = new java.util.ArrayList<>();
        for (BlockPos log : logs) {
            if (log.getY() != nestY) continue;
            candidates.add(log.south());
            candidates.add(log.west());
            candidates.add(log.east());
        }
        java.util.Collections.shuffle(candidates, random);
        for (BlockPos candidate : candidates) {
            if (!world.isAirBlock(candidate) || !world.isAirBlock(candidate.south())) continue;
            if (!world.setBlockState(candidate, RFCBlocks.BEE_NEST.getDefaultState()
                    .withProperty(BlockBeehive.FACING, EnumFacing.SOUTH), WORLDGEN_FLAGS)) continue;
            TileEntity tile = world.getTileEntity(candidate);
            if (tile instanceof TileEntityBeehive) {
                int count = RFCConfig.beeNestMinBees + random.nextInt(
                        RFCConfig.beeNestMaxBees - RFCConfig.beeNestMinBees + 1);
                ((TileEntityBeehive) tile).addNewBees(count, random);
            }
            return true;
        }
        return false;
    }

    private static boolean isOakOrBirchLog(IBlockState state) {
        if (state.getBlock() != Blocks.LOG) {
            return false;
        }
        BlockPlanks.EnumType type = state.getValue(BlockOldLog.VARIANT);
        return type == BlockPlanks.EnumType.OAK || type == BlockPlanks.EnumType.BIRCH;
    }

    public static boolean hasNearbyFlower(World world, BlockPos origin) {
        for (BlockPos flowerPos : BlockPos.getAllInBox(origin.add(-2, -1, -2),
                origin.add(2, 1, 2))) {
            IBlockState flower = world.getBlockState(flowerPos);
            Block block = flower.getBlock();
            if (block instanceof BlockFlower
                    || com.canoestudio.retrofuturecore.common.block.BlockFutureFlower.isFlower(block)) {
                return true;
            }
            if (block instanceof BlockDoublePlant) {
                if (flower.getValue(BlockDoublePlant.HALF) == BlockDoublePlant.EnumBlockHalf.UPPER) {
                    flower = world.getBlockState(flowerPos.down());
                }
                if (flower.getBlock() != block) continue;
                BlockDoublePlant.EnumPlantType type = flower.getValue(BlockDoublePlant.VARIANT);
                if (type != BlockDoublePlant.EnumPlantType.GRASS
                        && type != BlockDoublePlant.EnumPlantType.FERN) return true;
            }
        }
        return false;
    }

    public static boolean addGuaranteedBeeNest(Random random, World world, BlockPos trunkBase) {
        if (!RFCItems.isBlockRegistered(RFCBlocks.BEE_NEST)
                || !isVerticalLog(world, trunkBase)) {
            return false;
        }
        BlockPos trunkTop = trunkBase;
        while (trunkTop.getY() + 1 < RFCHeightHooks.maxYExclusive(world)
                && isVerticalLog(world, trunkTop.up())) {
            trunkTop = trunkTop.up();
        }
        if (!hasLeavesNearby(world, trunkTop, trunkBase.getX() >> 4, trunkBase.getZ() >> 4)) {
            return false;
        }
        return placeBeeNest(random, world, trunkTop,
                trunkBase.getX() >> 4, trunkBase.getZ() >> 4);
    }

    private void generateKelp(Random random, int chunkX, int chunkZ, World world, Biome biome) {
        int ratio = isWarmOcean(biome) ? RFCConfig.kelpWarmNoiseRatio : RFCConfig.kelpColdNoiseRatio;
        double noise = KELP_NOISE.getValue(chunkX * 16.0D / RFCConfig.kelpNoiseScale,
                chunkZ * 16.0D / RFCConfig.kelpNoiseScale);
        int attempts = (int) Math.ceil(noise * ratio);
        for (int attempt = 0; attempt < attempts; attempt++) {
            int x = chunkX * 16 + random.nextInt(16);
            int z = chunkZ * 16 + random.nextInt(16);
            Biome candidateBiome = world.getBiome(new BlockPos(x, 0, z));
            if (!BiomeDictionary.hasType(candidateBiome, BiomeDictionary.Type.OCEAN)
                    || isFrozenOcean(candidateBiome)
                    || isWarmOcean(candidateBiome) != isWarmOcean(biome)) {
                continue;
            }
            BlockPos pos = findWaterPlantBase(world, x, z);
            if (pos == null) {
                continue;
            }
            if (pos.getY() <= RFCHeightHooks.minY(world)
                    || !isSourceWater(world, pos) || !isSourceWater(world, pos.up())
                    || !RFCBlocks.KELP.canPlaceBlockAt(world, pos)) {
                continue;
            }

            int requestedBodyHeight = RFCConfig.kelpWorldgenMaxBodyHeight <= 0 ? 0
                    : 1 + random.nextInt(RFCConfig.kelpWorldgenMaxBodyHeight);
            int waterCells = 0;
            BlockPos cursor = pos;
            while (waterCells < requestedBodyHeight + 1
                    && isSourceWater(world, cursor) && isSourceWater(world, cursor.up())) {
                waterCells++;
                cursor = cursor.up();
            }
            int bodyHeight = Math.min(requestedBodyHeight, waterCells - 1);
            if (bodyHeight < 0) {
                continue;
            }
            for (int i = 0; i < bodyHeight; i++) {
                world.setBlockState(pos.up(i), RFCBlocks.KELP_PLANT.getDefaultState(), WORLDGEN_FLAGS);
            }
            world.setBlockState(pos.up(bodyHeight),
                    BlockKelpHead.stateForAgeValue(random.nextInt(23)), WORLDGEN_FLAGS);
        }
    }

    private static boolean isSourceWater(World world, BlockPos pos) {
        IBlockState state = world.getBlockState(pos);
        return (state.getBlock() == Blocks.WATER || state.getBlock() == Blocks.FLOWING_WATER)
                && state.getValue(BlockLiquid.LEVEL) == 0;
    }

    private static BlockPos findWaterPlantBase(World world, int x, int z) {
        BlockPos cursor = world.getTopSolidOrLiquidBlock(new BlockPos(x, 0, z));
        int minY = RFCHeightHooks.minY(world);
        while (cursor.getY() > minY && !isSourceWater(world, cursor)) {
            if (world.getBlockState(cursor).getMaterial() != Material.WATER) {
                return null;
            }
            cursor = cursor.down();
        }
        if (!isSourceWater(world, cursor)) {
            return null;
        }
        while (cursor.getY() > minY && isSourceWater(world, cursor.down())) {
            cursor = cursor.down();
        }
        return cursor;
    }

    private static boolean isWarmOcean(Biome biome) {
        if (biome instanceof BiomeModernOcean) {
            BiomeModernOcean.Type type = ((BiomeModernOcean) biome).getType();
            return type == BiomeModernOcean.Type.WARM
                    || type == BiomeModernOcean.Type.LUKEWARM
                    || type == BiomeModernOcean.Type.DEEP_LUKEWARM;
        }
        return biome.getDefaultTemperature() > 0.5F;
    }

    private static boolean isWarmOceanOnly(Biome biome) {
        return biome instanceof BiomeModernOcean
                && ((BiomeModernOcean) biome).getType() == BiomeModernOcean.Type.WARM;
    }

    private void generateSeagrass(Random random, int chunkX, int chunkZ, World world,
                                  SeagrassSettings settings) {
        int baseX = chunkX * 16 + random.nextInt(16);
        int baseZ = chunkZ * 16 + random.nextInt(16);
        for (int attempt = 0; attempt < settings.attempts; attempt++) {
            int x = baseX + triangleOffset(random, 7);
            int z = baseZ + triangleOffset(random, 7);
            if (!isInChunk(x, z, chunkX, chunkZ)) {
                continue;
            }
            Biome candidateBiome = world.getBiome(new BlockPos(x, 0, z));
            SeagrassSettings candidateSettings = getSeagrassSettings(candidateBiome);
            if (candidateSettings == null || isFrozenOcean(candidateBiome)
                    || candidateSettings.type != settings.type) {
                continue;
            }
            BlockPos pos = findWaterPlantBase(world, x, z);
            if (pos == null) {
                continue;
            }
            if (!isSourceWater(world, pos) || !RFCBlocks.SEAGRASS.canPlaceBlockAt(world, pos)) {
                continue;
            }
            if (random.nextInt(100) < settings.tallPercent) {
                if (RFCBlocks.TALL_SEAGRASS.canPlaceBlockAt(world, pos)) {
                    RFCBlocks.TALL_SEAGRASS.placeAt(world, pos, WORLDGEN_FLAGS);
                }
            } else {
                world.setBlockState(pos, RFCBlocks.SEAGRASS.getDefaultState(), WORLDGEN_FLAGS);
            }
        }
    }

    private static SeagrassSettings getSeagrassSettings(Biome biome) {
        if (BiomeDictionary.hasType(biome, BiomeDictionary.Type.RIVER)) {
            return new SeagrassSettings(SeagrassType.RIVER, RFCConfig.seagrassRiverAttempts,
                    RFCConfig.seagrassRiverTallPercent);
        }
        if (BiomeDictionary.hasType(biome, BiomeDictionary.Type.SWAMP)) {
            return new SeagrassSettings(SeagrassType.SWAMP, RFCConfig.seagrassSwampAttempts,
                    RFCConfig.seagrassSwampTallPercent);
        }
        if (!BiomeDictionary.hasType(biome, BiomeDictionary.Type.OCEAN)) {
            return null;
        }

        boolean deep = biome.getRegistryName() != null
                && biome.getRegistryName().getPath().contains("deep");
        boolean cold = biome.getDefaultTemperature() < 0.5F
                || biome.getRegistryName() != null
                && biome.getRegistryName().getPath().contains("cold");
        boolean warm = isWarmOcean(biome);
        if (deep && warm) {
            return new SeagrassSettings(SeagrassType.DEEP_WARM, RFCConfig.seagrassDeepWarmAttempts,
                    RFCConfig.seagrassDeepWarmTallPercent);
        }
        if (deep && cold) {
            return new SeagrassSettings(SeagrassType.DEEP_COLD, RFCConfig.seagrassDeepColdAttempts,
                    RFCConfig.seagrassDeepColdTallPercent);
        }
        if (deep) {
            return new SeagrassSettings(SeagrassType.DEEP, RFCConfig.seagrassDeepAttempts,
                    RFCConfig.seagrassDeepTallPercent);
        }
        if (warm) {
            return new SeagrassSettings(SeagrassType.WARM, RFCConfig.seagrassWarmAttempts,
                    RFCConfig.seagrassWarmTallPercent);
        }
        if (cold) {
            return new SeagrassSettings(SeagrassType.COLD, RFCConfig.seagrassColdAttempts,
                    RFCConfig.seagrassColdTallPercent);
        }
        return new SeagrassSettings(SeagrassType.NORMAL, RFCConfig.seagrassNormalAttempts,
                RFCConfig.seagrassNormalTallPercent);
    }

    private void generateSeaPickles(Random random, int chunkX, int chunkZ, World world) {
        int baseX = chunkX * 16 + random.nextInt(16);
        int baseZ = chunkZ * 16 + random.nextInt(16);
        for (int attempt = 0; attempt < RFCConfig.seaPickleWorldgenAttempts; attempt++) {
            int x = baseX + triangleOffset(random, RFCConfig.seaPickleWorldgenOffsetRadius);
            int z = baseZ + triangleOffset(random, RFCConfig.seaPickleWorldgenOffsetRadius);
            if (!isInChunk(x, z, chunkX, chunkZ)) {
                continue;
            }
            BlockPos pos = findWaterPlantBase(world, x, z);
            if (pos == null) {
                continue;
            }
            if (!isSourceWater(world, pos)
                    || !BlockSeaPickle.isSeaPickleBiome(world.getBiome(pos))
                    || !RFCBlocks.SEA_PICKLE.canPlaceBlockAt(world, pos)) {
                continue;
            }
            world.setBlockState(pos, RFCBlocks.SEA_PICKLE.getDefaultState()
                    .withProperty(BlockSeaPickle.PICKLES, random.nextInt(4) + 1)
                    .withProperty(BlockSeaPickle.WATERLOGGED, true), WORLDGEN_FLAGS);
        }
    }

    private static boolean isInChunk(BlockPos pos, int chunkX, int chunkZ) {
        return isInChunk(pos.getX(), pos.getZ(), chunkX, chunkZ);
    }

    private static boolean isInChunk(int x, int z, int chunkX, int chunkZ) {
        return x >> 4 == chunkX && z >> 4 == chunkZ;
    }

    private static int triangleOffset(Random random, int radius) {
        return radius == 0 ? 0 : random.nextInt(radius + 1) - random.nextInt(radius + 1);
    }

    private static boolean isFrozenOcean(Biome biome) {
        if (biome.getRegistryName() == null) {
            return false;
        }
        return biome.getRegistryName().getPath().contains("frozen");
    }

    private static final class SeagrassSettings {
        private final SeagrassType type;
        private final int attempts;
        private final int tallPercent;

        private SeagrassSettings(SeagrassType type, int attempts, int tallPercent) {
            this.type = type;
            this.attempts = attempts;
            this.tallPercent = tallPercent;
        }
    }

    private enum SeagrassType {
        WARM,
        NORMAL,
        COLD,
        RIVER,
        SWAMP,
        DEEP_WARM,
        DEEP,
        DEEP_COLD
    }
}
