/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockDoublePlant
 *  net.minecraft.block.BlockDoublePlant$EnumBlockHalf
 *  net.minecraft.block.BlockDoublePlant$EnumPlantType
 *  net.minecraft.block.BlockFlower
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.BlockNewLeaf
 *  net.minecraft.block.BlockNewLog
 *  net.minecraft.block.BlockOldLeaf
 *  net.minecraft.block.BlockOldLog
 *  net.minecraft.block.BlockPlanks$EnumType
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.chunk.IChunkProvider
 *  net.minecraft.world.gen.IChunkGenerator
 *  net.minecraft.world.gen.NoiseGeneratorPerlin
 *  net.minecraftforge.common.BiomeDictionary
 *  net.minecraftforge.common.BiomeDictionary$Type
 *  net.minecraftforge.fml.common.IWorldGenerator
 */
package xy177.farmersfuturedelight.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockNewLeaf;
import net.minecraft.block.BlockNewLog;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.gen.NoiseGeneratorPerlin;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.fml.common.IWorldGenerator;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.biome.BiomeModernOcean;
import xy177.farmersfuturedelight.common.block.BlockBeehive;
import xy177.farmersfuturedelight.common.block.BlockFutureFlower;
import xy177.farmersfuturedelight.common.block.BlockKelpHead;
import xy177.farmersfuturedelight.common.block.BlockSeaPickle;
import xy177.farmersfuturedelight.common.block.BlockSweetBerryBush;
import xy177.farmersfuturedelight.common.block.WaterloggedPlantFluid;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDEntities;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.tile.TileEntityBeehive;
import xy177.farmersfuturedelight.common.world.nether.NetherApiCompat;
import xy177.farmersfuturedelight.common.worldgen.BeeNestLeaves;
import xy177.farmersfuturedelight.common.worldgen.FFDModernStructures;
import xy177.farmersfuturedelight.common.worldgen.FFDOceanStructures;
import xy177.farmersfuturedelight.common.worldgen.MapGenFFDRuinedPortal;
import xy177.farmersfuturedelight.common.worldgen.WorldGenAncientDebris;
import xy177.farmersfuturedelight.common.worldgen.WorldGenBlackstoneOre;
import xy177.farmersfuturedelight.common.worldgen.WorldGenCherryGrove;
import xy177.farmersfuturedelight.common.worldgen.WorldGenCoralReefs;
import xy177.farmersfuturedelight.common.worldgen.WorldGenLegacyAmethystGeodes;
import xy177.farmersfuturedelight.common.worldgen.WorldGenMangroveSwamp;
import xy177.farmersfuturedelight.common.worldgen.WorldGenModernFlowers;
import xy177.farmersfuturedelight.common.worldgen.WorldGenModernIcebergs;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public class FFDWorldGenerator
implements IWorldGenerator {
    private static final int WORLDGEN_FLAGS = 18;
    private static final NoiseGeneratorPerlin KELP_NOISE = new NoiseGeneratorPerlin(new Random(2345L), 1);
    private final WorldGenLegacyAmethystGeodes legacyGeodes = new WorldGenLegacyAmethystGeodes();
    private final WorldGenAncientDebris ancientDebris = new WorldGenAncientDebris();
    private final WorldGenBlackstoneOre blackstoneOre = new WorldGenBlackstoneOre();

    public void generate(Random random, int chunkX, int chunkZ, World world, IChunkGenerator chunkGenerator, IChunkProvider chunkProvider) {
        if (NetherApiCompat.isWorld(world)) {
            NetherApiCompat.decorate(world, random, chunkX, chunkZ);
        }
        if (world.field_73011_w.getDimension() == -1 && FFDItems.isNetheriteEnabled() && FFDItems.isBlockRegistered(FFDBlocks.ANCIENT_DEBRIS)) {
            this.ancientDebris.generate(world, chunkX, chunkZ);
        }
        if (world.field_73011_w.getDimension() == -1 && FFDItems.isBlackstoneEnabled() && FFDItems.isBlockRegistered(FFDBlocks.BLACKSTONE)) {
            this.blackstoneOre.generate(world, random, chunkX, chunkZ);
            return;
        }
        if (world.field_73011_w.getDimension() != 0) {
            return;
        }
        try (FFDHeightHooks.WorldgenHeightScope ignored = FFDHeightHooks.enterExtendedWorldgenHeight();
             WaterloggedPlantFluid.WorldgenScope ignoredFluid = WaterloggedPlantFluid.enterWorldgen();){
            BlockPos chunkOrigin = new BlockPos(chunkX * 16, 0, chunkZ * 16);
            Biome biome = world.func_180494_b(chunkOrigin);
            WorldGenCherryGrove.generate(world, chunkX, chunkZ);
            WorldGenMangroveSwamp.generate(world, chunkX, chunkZ);
            Random flowerRandom = new Random(world.func_72905_C() ^ (long)chunkX * 341873128712L ^ (long)chunkZ * 132897987541L);
            WorldGenModernFlowers.generate(flowerRandom, chunkX, chunkZ, world, world.func_180494_b(chunkOrigin.func_177982_a(8, 0, 8)));
            FFDOceanStructures.generate(world, chunkX, chunkZ);
            MapGenFFDRuinedPortal.generate(world, chunkX, chunkZ);
            FFDModernStructures.generate(world, chunkX, chunkZ);
            if (!FFDHeightHooks.isExtended(world)) {
                new WorldGenModernIcebergs(world.func_72905_C()).generate(world, chunkX, chunkZ);
                this.legacyGeodes.generate(world, chunkX, chunkZ);
            }
            if (FFDItems.isBlockRegistered((Block)FFDBlocks.SWEET_BERRY_BUSH) && BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.CONIFEROUS)) {
                int rarity;
                int n = rarity = BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.SNOWY) ? FFDConfig.sweetBerryRareRarity : FFDConfig.sweetBerryCommonRarity;
                if (random.nextInt(rarity) == 0) {
                    FFDWorldGenerator.generateSweetBerryPatch(random, chunkX, chunkZ, world, BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.SNOWY));
                }
            }
            Biome aquaticBiome = world.func_180494_b(new BlockPos(chunkX * 16 + 8, 0, chunkZ * 16 + 8));
            WorldGenCoralReefs.generate(random, chunkX, chunkZ, world);
            if (FFDItems.isBlockRegistered((Block)FFDBlocks.KELP) && BiomeDictionary.hasType((Biome)aquaticBiome, (BiomeDictionary.Type)BiomeDictionary.Type.OCEAN) && !FFDWorldGenerator.isFrozenOcean(aquaticBiome) && !FFDWorldGenerator.isWarmOceanOnly(aquaticBiome)) {
                this.generateKelp(random, chunkX, chunkZ, world, aquaticBiome);
            }
            SeagrassSettings seagrass = FFDWorldGenerator.getSeagrassSettings(aquaticBiome);
            if (FFDItems.isBlockRegistered((Block)FFDBlocks.SEAGRASS) && seagrass != null && !FFDWorldGenerator.isFrozenOcean(aquaticBiome)) {
                this.generateSeagrass(random, chunkX, chunkZ, world, seagrass);
            }
            if (FFDItems.isBlockRegistered((Block)FFDBlocks.SEA_PICKLE) && WorldGenCoralReefs.isWarmOceanClimate(world, chunkX * 16 + 8, chunkZ * 16 + 8) && random.nextInt(FFDConfig.seaPickleRarity) == 0) {
                this.generateSeaPickles(random, chunkX, chunkZ, world);
            }
            if (seagrass != null) {
                for (int x = chunkX - 1; x <= chunkX + 1; ++x) {
                    for (int z = chunkZ - 1; z <= chunkZ + 1; ++z) {
                        Chunk chunk = chunkProvider.func_186026_b(x, z);
                        if (chunk == null) continue;
                        chunk.func_177421_e(false);
                    }
                }
            }
        }
    }

    private static void generateSweetBerryPatch(Random random, int chunkX, int chunkZ, World world, boolean snowy) {
        int baseZ;
        int baseX = chunkX * 16 + random.nextInt(16);
        Biome baseBiome = world.func_180494_b(new BlockPos(baseX, 0, baseZ = chunkZ * 16 + random.nextInt(16)));
        if (!BiomeDictionary.hasType((Biome)baseBiome, (BiomeDictionary.Type)BiomeDictionary.Type.CONIFEROUS) || BiomeDictionary.hasType((Biome)baseBiome, (BiomeDictionary.Type)BiomeDictionary.Type.SNOWY) != snowy) {
            return;
        }
        int baseY = world.func_189649_b(baseX, baseZ);
        for (int attempt = 0; attempt < FFDConfig.sweetBerryPatchAttempts; ++attempt) {
            BlockPos pos = new BlockPos(baseX + FFDWorldGenerator.triangleOffset(random, FFDConfig.sweetBerryHorizontalOffset), baseY + FFDWorldGenerator.triangleOffset(random, FFDConfig.sweetBerryVerticalOffset), baseZ + FFDWorldGenerator.triangleOffset(random, FFDConfig.sweetBerryHorizontalOffset));
            if (!FFDWorldGenerator.isInChunk(pos, chunkX, chunkZ) || !world.func_175623_d(pos) || world.func_180495_p(pos.func_177977_b()).func_177230_c() != Blocks.field_150349_c) continue;
            world.func_180501_a(pos, FFDBlocks.SWEET_BERRY_BUSH.func_176223_P().func_177226_a((IProperty)BlockSweetBerryBush.AGE, (Comparable)Integer.valueOf(3)), 18);
        }
    }

    private static boolean isVerticalLog(World world, BlockPos pos) {
        if (!FFDWorldGenerator.isTreeLog(world, pos)) {
            return false;
        }
        IBlockState state = world.func_180495_p(pos);
        IProperty axis = state.func_177230_c().func_176194_O().func_185920_a("axis");
        return axis == null || "y".equalsIgnoreCase(((Comparable)state.func_177228_b().get((Object)axis)).toString());
    }

    private static boolean isTreeLog(World world, BlockPos pos) {
        return world.func_180495_p(pos).func_177230_c().isWood((IBlockAccess)world, pos);
    }

    private static boolean hasLeavesNearby(World world, BlockPos trunkTop, int chunkX, int chunkZ) {
        return FFDWorldGenerator.hasLeavesNearby(world, trunkTop, chunkX, chunkZ, true);
    }

    private static boolean hasLeavesNearby(World world, BlockPos trunkTop, int chunkX, int chunkZ, boolean restrictToChunk) {
        IBlockState trunk = world.func_180495_p(trunkTop);
        for (BlockPos.MutableBlockPos pos : BlockPos.func_177975_b((BlockPos)trunkTop.func_177982_a(-2, 0, -2), (BlockPos)trunkTop.func_177982_a(2, 4, 2))) {
            IBlockState leaves;
            if (restrictToChunk && !FFDWorldGenerator.isInChunk((BlockPos)pos, chunkX, chunkZ) || !(leaves = world.func_180495_p((BlockPos)pos)).func_177230_c().isLeaves(leaves, (IBlockAccess)world, (BlockPos)pos) || !BeeNestLeaves.matches(leaves) || !FFDWorldGenerator.sameVanillaTree(trunk, leaves)) continue;
            return true;
        }
        return false;
    }

    private static boolean sameVanillaTree(IBlockState trunk, IBlockState leaves) {
        BlockPlanks.EnumType logType;
        Object object = trunk.func_177230_c() == Blocks.field_150364_r ? (BlockPlanks.EnumType)trunk.func_177229_b((IProperty)BlockOldLog.field_176301_b) : (logType = trunk.func_177230_c() == Blocks.field_150363_s ? (BlockPlanks.EnumType)trunk.func_177229_b((IProperty)BlockNewLog.field_176300_b) : null);
        BlockPlanks.EnumType leafType = leaves.func_177230_c() == Blocks.field_150362_t ? (BlockPlanks.EnumType)leaves.func_177229_b((IProperty)BlockOldLeaf.field_176239_P) : (leaves.func_177230_c() == Blocks.field_150361_u ? (BlockPlanks.EnumType)leaves.func_177229_b((IProperty)BlockNewLeaf.field_176240_P) : null);
        return logType == null || leafType == null || logType == leafType;
    }

    private static boolean placeBeeNest(Random random, World world, BlockPos trunkTop, int chunkX, int chunkZ) {
        return FFDWorldGenerator.placeBeeNest(random, world, trunkTop, chunkX, chunkZ, true);
    }

    private static boolean placeBeeNest(Random random, World world, BlockPos trunkTop, int chunkX, int chunkZ, boolean restrictToChunk) {
        EnumFacing[] directions = new EnumFacing[]{EnumFacing.SOUTH, EnumFacing.WEST, EnumFacing.EAST};
        for (int depth = 0; depth < 4; ++depth) {
            BlockPos trunk = trunkTop.func_177979_c(depth);
            if (!FFDWorldGenerator.isVerticalLog(world, trunk)) continue;
            int start = random.nextInt(directions.length);
            for (int index = 0; index < directions.length; ++index) {
                EnumFacing placementSide = directions[(start + index) % directions.length];
                BlockPos nestPos = trunk.func_177972_a(placementSide);
                BlockPos entrancePos = nestPos.func_177972_a(EnumFacing.SOUTH);
                if (restrictToChunk && (!FFDWorldGenerator.isInChunk(nestPos, chunkX, chunkZ) || !FFDWorldGenerator.isInChunk(entrancePos, chunkX, chunkZ)) || !world.func_175623_d(nestPos) || !world.func_175623_d(entrancePos)) continue;
                world.func_180501_a(nestPos, FFDBlocks.BEE_NEST.func_176223_P().func_177226_a((IProperty)BlockBeehive.FACING, (Comparable)EnumFacing.SOUTH), 18);
                TileEntity tile = world.func_175625_s(nestPos);
                if (tile instanceof TileEntityBeehive) {
                    int count = FFDConfig.beeNestMinBees + random.nextInt(FFDConfig.beeNestMaxBees - FFDConfig.beeNestMinBees + 1);
                    ((TileEntityBeehive)tile).addNewBees(count, random);
                }
                return true;
            }
        }
        return false;
    }

    public static boolean tryAddSaplingBeeNest(Random random, World world, BlockPos trunkBase) {
        return FFDWorldGenerator.tryAddSaplingBeeNest(random, world, trunkBase, FFDWorldGenerator.hasNearbyFlower(world, trunkBase));
    }

    public static boolean tryAddSaplingBeeNest(Random random, World world, BlockPos trunkBase, boolean hadFlowers) {
        if (world.field_72995_K || !FFDItems.isBlockRegistered(FFDBlocks.BEE_NEST) || !FFDEntities.isLocalBeeEnabled()) {
            return false;
        }
        IBlockState trunk = world.func_180495_p(trunkBase);
        if (!FFDWorldGenerator.isOakOrBirchLog(trunk) || !hadFlowers || random.nextFloat() >= 0.05f) {
            return false;
        }
        BlockPos trunkTop = trunkBase;
        while (trunkTop.func_177956_o() + 1 < FFDHeightHooks.maxYExclusive(world) && FFDWorldGenerator.isVerticalLog(world, trunkTop.func_177984_a())) {
            trunkTop = trunkTop.func_177984_a();
        }
        if (!FFDWorldGenerator.hasLeavesNearby(world, trunkTop, 0, 0, false)) {
            return false;
        }
        int lowestLeaves = trunkTop.func_177956_o() + 1;
        ArrayList<BlockPos> logs = new ArrayList<BlockPos>();
        BlockPos trunkPos = trunkBase;
        while (trunkPos.func_177956_o() <= trunkTop.func_177956_o()) {
            if (FFDWorldGenerator.isVerticalLog(world, trunkPos)) {
                logs.add(trunkPos);
                for (BlockPos leafPos : BlockPos.func_177980_a((BlockPos)trunkPos.func_177982_a(-2, 0, -2), (BlockPos)trunkPos.func_177982_a(2, 1, 2))) {
                    IBlockState leaves = world.func_180495_p(leafPos);
                    if (!leaves.func_177230_c().isLeaves(leaves, (IBlockAccess)world, leafPos) || !BeeNestLeaves.matches(leaves) || !FFDWorldGenerator.sameVanillaTree(trunk, leaves)) continue;
                    lowestLeaves = Math.min(lowestLeaves, leafPos.func_177956_o());
                }
            }
            trunkPos = trunkPos.func_177984_a();
        }
        int nestY = Math.max(lowestLeaves - 1, trunkBase.func_177956_o() + 1);
        ArrayList<BlockPos> candidates = new ArrayList<BlockPos>();
        for (BlockPos log : logs) {
            if (log.func_177956_o() != nestY) continue;
            candidates.add(log.func_177968_d());
            candidates.add(log.func_177976_e());
            candidates.add(log.func_177974_f());
        }
        Collections.shuffle(candidates, random);
        for (BlockPos candidate : candidates) {
            if (!world.func_175623_d(candidate) || !world.func_175623_d(candidate.func_177968_d()) || !world.func_180501_a(candidate, FFDBlocks.BEE_NEST.func_176223_P().func_177226_a((IProperty)BlockBeehive.FACING, (Comparable)EnumFacing.SOUTH), 18)) continue;
            TileEntity tile = world.func_175625_s(candidate);
            if (tile instanceof TileEntityBeehive) {
                int count = FFDConfig.beeNestMinBees + random.nextInt(FFDConfig.beeNestMaxBees - FFDConfig.beeNestMinBees + 1);
                ((TileEntityBeehive)tile).addNewBees(count, random);
            }
            return true;
        }
        return false;
    }

    private static boolean isOakOrBirchLog(IBlockState state) {
        if (state.func_177230_c() != Blocks.field_150364_r) {
            return false;
        }
        BlockPlanks.EnumType type = (BlockPlanks.EnumType)state.func_177229_b((IProperty)BlockOldLog.field_176301_b);
        return type == BlockPlanks.EnumType.OAK || type == BlockPlanks.EnumType.BIRCH;
    }

    public static boolean hasNearbyFlower(World world, BlockPos origin) {
        for (BlockPos flowerPos : BlockPos.func_177980_a((BlockPos)origin.func_177982_a(-2, -1, -2), (BlockPos)origin.func_177982_a(2, 1, 2))) {
            BlockDoublePlant.EnumPlantType type;
            IBlockState flower = world.func_180495_p(flowerPos);
            Block block = flower.func_177230_c();
            if (block instanceof BlockFlower || BlockFutureFlower.isFlower(block)) {
                return true;
            }
            if (!(block instanceof BlockDoublePlant)) continue;
            if (flower.func_177229_b((IProperty)BlockDoublePlant.field_176492_b) == BlockDoublePlant.EnumBlockHalf.UPPER) {
                flower = world.func_180495_p(flowerPos.func_177977_b());
            }
            if (flower.func_177230_c() != block || (type = (BlockDoublePlant.EnumPlantType)flower.func_177229_b((IProperty)BlockDoublePlant.field_176493_a)) == BlockDoublePlant.EnumPlantType.GRASS || type == BlockDoublePlant.EnumPlantType.FERN) continue;
            return true;
        }
        return false;
    }

    public static boolean addGuaranteedBeeNest(Random random, World world, BlockPos trunkBase) {
        if (!FFDItems.isBlockRegistered(FFDBlocks.BEE_NEST) || !FFDWorldGenerator.isVerticalLog(world, trunkBase)) {
            return false;
        }
        BlockPos trunkTop = trunkBase;
        while (trunkTop.func_177956_o() + 1 < FFDHeightHooks.maxYExclusive(world) && FFDWorldGenerator.isVerticalLog(world, trunkTop.func_177984_a())) {
            trunkTop = trunkTop.func_177984_a();
        }
        if (!FFDWorldGenerator.hasLeavesNearby(world, trunkTop, trunkBase.func_177958_n() >> 4, trunkBase.func_177952_p() >> 4)) {
            return false;
        }
        return FFDWorldGenerator.placeBeeNest(random, world, trunkTop, trunkBase.func_177958_n() >> 4, trunkBase.func_177952_p() >> 4);
    }

    private void generateKelp(Random random, int chunkX, int chunkZ, World world, Biome biome) {
        int ratio = FFDWorldGenerator.isWarmOcean(biome) ? FFDConfig.kelpWarmNoiseRatio : FFDConfig.kelpColdNoiseRatio;
        double noise = KELP_NOISE.func_151601_a((double)chunkX * 16.0 / (double)FFDConfig.kelpNoiseScale, (double)chunkZ * 16.0 / (double)FFDConfig.kelpNoiseScale);
        int attempts = (int)Math.ceil(noise * (double)ratio);
        for (int attempt = 0; attempt < attempts; ++attempt) {
            BlockPos pos;
            int z;
            int x = chunkX * 16 + random.nextInt(16);
            Biome candidateBiome = world.func_180494_b(new BlockPos(x, 0, z = chunkZ * 16 + random.nextInt(16)));
            if (!BiomeDictionary.hasType((Biome)candidateBiome, (BiomeDictionary.Type)BiomeDictionary.Type.OCEAN) || FFDWorldGenerator.isFrozenOcean(candidateBiome) || FFDWorldGenerator.isWarmOcean(candidateBiome) != FFDWorldGenerator.isWarmOcean(biome) || (pos = FFDWorldGenerator.findWaterPlantBase(world, x, z)) == null || pos.func_177956_o() <= FFDHeightHooks.minY(world) || !FFDWorldGenerator.isSourceWater(world, pos) || !FFDWorldGenerator.isSourceWater(world, pos.func_177984_a()) || !FFDBlocks.KELP.func_176196_c(world, pos)) continue;
            int requestedBodyHeight = FFDConfig.kelpWorldgenMaxBodyHeight <= 0 ? 0 : 1 + random.nextInt(FFDConfig.kelpWorldgenMaxBodyHeight);
            int waterCells = 0;
            BlockPos cursor = pos;
            while (waterCells < requestedBodyHeight + 1 && FFDWorldGenerator.isSourceWater(world, cursor) && FFDWorldGenerator.isSourceWater(world, cursor.func_177984_a())) {
                ++waterCells;
                cursor = cursor.func_177984_a();
            }
            int bodyHeight = Math.min(requestedBodyHeight, waterCells - 1);
            if (bodyHeight < 0) continue;
            for (int i = 0; i < bodyHeight; ++i) {
                world.func_180501_a(pos.func_177981_b(i), FFDBlocks.KELP_PLANT.func_176223_P(), 18);
            }
            world.func_180501_a(pos.func_177981_b(bodyHeight), BlockKelpHead.stateForAgeValue(random.nextInt(23)), 18);
        }
    }

    private static boolean isSourceWater(World world, BlockPos pos) {
        IBlockState state = world.func_180495_p(pos);
        return (state.func_177230_c() == Blocks.field_150355_j || state.func_177230_c() == Blocks.field_150358_i) && (Integer)state.func_177229_b((IProperty)BlockLiquid.field_176367_b) == 0;
    }

    private static BlockPos findWaterPlantBase(World world, int x, int z) {
        BlockPos cursor = world.func_175672_r(new BlockPos(x, 0, z));
        int minY = FFDHeightHooks.minY(world);
        while (cursor.func_177956_o() > minY && !FFDWorldGenerator.isSourceWater(world, cursor)) {
            if (world.func_180495_p(cursor).func_185904_a() != Material.field_151586_h) {
                return null;
            }
            cursor = cursor.func_177977_b();
        }
        if (!FFDWorldGenerator.isSourceWater(world, cursor)) {
            return null;
        }
        while (cursor.func_177956_o() > minY && FFDWorldGenerator.isSourceWater(world, cursor.func_177977_b())) {
            cursor = cursor.func_177977_b();
        }
        return cursor;
    }

    private static boolean isWarmOcean(Biome biome) {
        if (biome instanceof BiomeModernOcean) {
            BiomeModernOcean.Type type = ((BiomeModernOcean)biome).getType();
            return type == BiomeModernOcean.Type.WARM || type == BiomeModernOcean.Type.LUKEWARM || type == BiomeModernOcean.Type.DEEP_LUKEWARM;
        }
        return biome.func_185353_n() > 0.5f;
    }

    private static boolean isWarmOceanOnly(Biome biome) {
        return biome instanceof BiomeModernOcean && ((BiomeModernOcean)biome).getType() == BiomeModernOcean.Type.WARM;
    }

    private void generateSeagrass(Random random, int chunkX, int chunkZ, World world, SeagrassSettings settings) {
        int baseX = chunkX * 16 + random.nextInt(16);
        int baseZ = chunkZ * 16 + random.nextInt(16);
        for (int attempt = 0; attempt < settings.attempts; ++attempt) {
            BlockPos pos;
            Biome candidateBiome;
            SeagrassSettings candidateSettings;
            int z;
            int x = baseX + FFDWorldGenerator.triangleOffset(random, 7);
            if (!FFDWorldGenerator.isInChunk(x, z = baseZ + FFDWorldGenerator.triangleOffset(random, 7), chunkX, chunkZ) || (candidateSettings = FFDWorldGenerator.getSeagrassSettings(candidateBiome = world.func_180494_b(new BlockPos(x, 0, z)))) == null || FFDWorldGenerator.isFrozenOcean(candidateBiome) || candidateSettings.type != settings.type || (pos = FFDWorldGenerator.findWaterPlantBase(world, x, z)) == null || !FFDWorldGenerator.isSourceWater(world, pos) || !FFDBlocks.SEAGRASS.func_176196_c(world, pos)) continue;
            if (random.nextInt(100) < settings.tallPercent) {
                if (!FFDBlocks.TALL_SEAGRASS.func_176196_c(world, pos)) continue;
                FFDBlocks.TALL_SEAGRASS.placeAt(world, pos, 18);
                continue;
            }
            world.func_180501_a(pos, FFDBlocks.SEAGRASS.func_176223_P(), 18);
        }
    }

    private static SeagrassSettings getSeagrassSettings(Biome biome) {
        if (BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.RIVER)) {
            return new SeagrassSettings(SeagrassType.RIVER, FFDConfig.seagrassRiverAttempts, FFDConfig.seagrassRiverTallPercent);
        }
        if (BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.SWAMP)) {
            return new SeagrassSettings(SeagrassType.SWAMP, FFDConfig.seagrassSwampAttempts, FFDConfig.seagrassSwampTallPercent);
        }
        if (!BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.OCEAN)) {
            return null;
        }
        boolean deep = biome.getRegistryName() != null && biome.getRegistryName().func_110623_a().contains("deep");
        boolean cold = biome.func_185353_n() < 0.5f || biome.getRegistryName() != null && biome.getRegistryName().func_110623_a().contains("cold");
        boolean warm = FFDWorldGenerator.isWarmOcean(biome);
        if (deep && warm) {
            return new SeagrassSettings(SeagrassType.DEEP_WARM, FFDConfig.seagrassDeepWarmAttempts, FFDConfig.seagrassDeepWarmTallPercent);
        }
        if (deep && cold) {
            return new SeagrassSettings(SeagrassType.DEEP_COLD, FFDConfig.seagrassDeepColdAttempts, FFDConfig.seagrassDeepColdTallPercent);
        }
        if (deep) {
            return new SeagrassSettings(SeagrassType.DEEP, FFDConfig.seagrassDeepAttempts, FFDConfig.seagrassDeepTallPercent);
        }
        if (warm) {
            return new SeagrassSettings(SeagrassType.WARM, FFDConfig.seagrassWarmAttempts, FFDConfig.seagrassWarmTallPercent);
        }
        if (cold) {
            return new SeagrassSettings(SeagrassType.COLD, FFDConfig.seagrassColdAttempts, FFDConfig.seagrassColdTallPercent);
        }
        return new SeagrassSettings(SeagrassType.NORMAL, FFDConfig.seagrassNormalAttempts, FFDConfig.seagrassNormalTallPercent);
    }

    private void generateSeaPickles(Random random, int chunkX, int chunkZ, World world) {
        int baseX = chunkX * 16 + random.nextInt(16);
        int baseZ = chunkZ * 16 + random.nextInt(16);
        for (int attempt = 0; attempt < FFDConfig.seaPickleWorldgenAttempts; ++attempt) {
            BlockPos pos;
            int z;
            int x = baseX + FFDWorldGenerator.triangleOffset(random, FFDConfig.seaPickleWorldgenOffsetRadius);
            if (!FFDWorldGenerator.isInChunk(x, z = baseZ + FFDWorldGenerator.triangleOffset(random, FFDConfig.seaPickleWorldgenOffsetRadius), chunkX, chunkZ) || (pos = FFDWorldGenerator.findWaterPlantBase(world, x, z)) == null || !FFDWorldGenerator.isSourceWater(world, pos) || !BlockSeaPickle.isSeaPickleBiome(world.func_180494_b(pos)) || !FFDBlocks.SEA_PICKLE.func_176196_c(world, pos)) continue;
            world.func_180501_a(pos, FFDBlocks.SEA_PICKLE.func_176223_P().func_177226_a((IProperty)BlockSeaPickle.PICKLES, (Comparable)Integer.valueOf(random.nextInt(4) + 1)).func_177226_a((IProperty)BlockSeaPickle.WATERLOGGED, (Comparable)Boolean.valueOf(true)), 18);
        }
    }

    private static boolean isInChunk(BlockPos pos, int chunkX, int chunkZ) {
        return FFDWorldGenerator.isInChunk(pos.func_177958_n(), pos.func_177952_p(), chunkX, chunkZ);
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
        return biome.getRegistryName().func_110623_a().contains("frozen");
    }

    private static enum SeagrassType {
        WARM,
        NORMAL,
        COLD,
        RIVER,
        SWAMP,
        DEEP_WARM,
        DEEP,
        DEEP_COLD;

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
}

