/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockDoublePlant$EnumPlantType
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.gen.NoiseGeneratorPerlin
 *  net.minecraft.world.gen.feature.WorldGenBigTree
 *  net.minecraft.world.gen.feature.WorldGenBirchTree
 *  net.minecraft.world.gen.feature.WorldGenPumpkin
 *  net.minecraft.world.gen.feature.WorldGenTaiga1
 *  net.minecraft.world.gen.feature.WorldGenTaiga2
 *  net.minecraft.world.gen.feature.WorldGenerator
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.NoiseGeneratorPerlin;
import net.minecraft.world.gen.feature.WorldGenBigTree;
import net.minecraft.world.gen.feature.WorldGenBirchTree;
import net.minecraft.world.gen.feature.WorldGenPumpkin;
import net.minecraft.world.gen.feature.WorldGenTaiga1;
import net.minecraft.world.gen.feature.WorldGenTaiga2;
import net.minecraft.world.gen.feature.WorldGenerator;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeManager;
import xy177.farmersfuturedelight.common.worldgen.BeeNestTreeGeneration;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class WorldGenModernMountainBiomes {
    private static final int WORLDGEN_FLAGS = 18;
    private static final long RANDOM_SALT = 5570765058989967694L;
    private final long worldSeed;
    private final NoiseGeneratorPerlin biomeInfoNoise;
    private final NoiseGeneratorPerlin meadowFlowerNoise;
    private final NoiseGeneratorPerlin temperatureNoise;

    public WorldGenModernMountainBiomes(long worldSeed) {
        this.worldSeed = worldSeed;
        this.biomeInfoNoise = new NoiseGeneratorPerlin(new Random(2345L), 1);
        this.meadowFlowerNoise = new NoiseGeneratorPerlin(new Random(25214906180L), 1);
        this.temperatureNoise = new NoiseGeneratorPerlin(new Random(1234L), 1);
    }

    public void generate(World world, int chunkX, int chunkZ) {
        Random random = this.chunkRandom(chunkX, chunkZ);
        this.generateMeadow(world, random, chunkX, chunkZ);
        this.generateGrove(world, random, chunkX, chunkZ);
        this.freezeTopLayer(world, chunkX, chunkZ);
    }

    private void generateMeadow(World world, Random random, int chunkX, int chunkZ) {
        int treeZ;
        int treeX;
        BlockPos treePos;
        int startX = chunkX << 4;
        int startZ = chunkZ << 4;
        double noise = this.biomeInfoNoise.func_151601_a((double)startX / 200.0, (double)startZ / 200.0);
        if (noise > -0.8 && random.nextInt(32) < 7) {
            this.generatePlantPatch(world, random, startX, startZ, 96, 7, 3, FFDVerticalBiome.MEADOW, Blocks.field_150398_cm.func_176203_a(2));
        }
        int grassGroups = noise < -0.8 ? 5 : 10;
        for (int group = 0; group < grassGroups; ++group) {
            this.generatePlantPatch(world, random, startX, startZ, 16, 7, 3, FFDVerticalBiome.MEADOW, Blocks.field_150329_H.func_176203_a(1));
        }
        int flowerX = startX + random.nextInt(16);
        int flowerZ = startZ + random.nextInt(16);
        BlockPos flowerOrigin = WorldGenModernMountainBiomes.surfacePosition(world, flowerX, flowerZ);
        for (int attempt = 0; attempt < 96; ++attempt) {
            BlockPos pos = flowerOrigin.func_177982_a(WorldGenModernMountainBiomes.triangle(random, 6), WorldGenModernMountainBiomes.triangle(random, 2), WorldGenModernMountainBiomes.triangle(random, 6));
            if (!WorldGenModernMountainBiomes.isInChunk(pos, chunkX, chunkZ)) continue;
            this.placeMeadowPlant(world, pos);
        }
        if (random.nextInt(100) == 0 && WorldGenModernMountainBiomes.isSurfaceBiome(world, treePos = WorldGenModernMountainBiomes.surfacePosition(world, treeX = startX + 4 + random.nextInt(8), treeZ = startZ + 4 + random.nextInt(8)), FFDVerticalBiome.MEADOW) && WorldGenModernMountainBiomes.canGrowTreeOn(world.func_180495_p(treePos.func_177977_b()))) {
            WorldGenBigTree tree;
            IBlockState snow = WorldGenModernMountainBiomes.removeSnowLayer(world, treePos);
            Object object = tree = random.nextBoolean() ? new WorldGenBigTree(false) : new WorldGenBirchTree(false, true);
            if (!BeeNestTreeGeneration.generate((WorldGenerator)tree, world, random, treePos, 1.0f)) {
                WorldGenModernMountainBiomes.restoreSnowLayer(world, treePos, snow);
            }
        }
    }

    private void generateGrove(World world, Random random, int chunkX, int chunkZ) {
        int z;
        int x;
        BlockPos pos;
        FFDVerticalBiome biome;
        int startX = chunkX << 4;
        int startZ = chunkZ << 4;
        int treeCount = 10 + (random.nextInt(10) == 0 ? 1 : 0);
        for (int attempt = 0; attempt < treeCount; ++attempt) {
            WorldGenTaiga2 tree;
            IBlockState surface;
            int z2;
            int x2 = startX + 4 + random.nextInt(8);
            BlockPos treePos = WorldGenModernMountainBiomes.surfacePosition(world, x2, z2 = startZ + 4 + random.nextInt(8));
            if (!WorldGenModernMountainBiomes.isSurfaceBiome(world, treePos, FFDVerticalBiome.GROVE) || !WorldGenModernMountainBiomes.isSnowSurface(surface = world.func_180495_p(treePos.func_177977_b()))) continue;
            IBlockState snow = WorldGenModernMountainBiomes.removeSnowLayer(world, treePos);
            world.func_180501_a(treePos.func_177977_b(), Blocks.field_150346_d.func_176223_P(), 18);
            Object object = tree = random.nextInt(3) == 0 ? new WorldGenTaiga2(false) : new WorldGenTaiga1();
            if (tree.func_180709_b(world, random, treePos)) continue;
            world.func_180501_a(treePos.func_177977_b(), surface, 18);
            WorldGenModernMountainBiomes.restoreSnowLayer(world, treePos, snow);
        }
        if (random.nextInt(300) == 0 && ((biome = WorldGenModernMountainBiomes.surfaceBiome(world, (pos = WorldGenModernMountainBiomes.surfacePosition(world, x = startX + random.nextInt(16), z = startZ + random.nextInt(16))).func_177977_b())) == FFDVerticalBiome.GROVE || biome == FFDVerticalBiome.SNOWY_SLOPES) && world.func_180495_p(pos.func_177977_b()).func_177230_c() == Blocks.field_150349_c) {
            new WorldGenPumpkin().func_180709_b(world, random, pos);
        }
    }

    private void freezeTopLayer(World world, int chunkX, int chunkZ) {
        int startX = chunkX << 4;
        int startZ = chunkZ << 4;
        for (int offsetX = 0; offsetX < 16; ++offsetX) {
            for (int offsetZ = 0; offsetZ < 16; ++offsetZ) {
                BlockPos top = WorldGenModernMountainBiomes.surfacePosition(world, startX + offsetX, startZ + offsetZ);
                FFDVerticalBiome biome = WorldGenModernMountainBiomes.surfaceBiome(world, top.func_177977_b());
                if (!biome.isMountain()) continue;
                BlockPos surface = top.func_177977_b();
                IBlockState state = world.func_180495_p(surface);
                if (this.temperatureAt(biome, top) >= 0.15) {
                    WorldGenModernMountainBiomes.clearSnowLayer(world, top);
                    if (state.func_177230_c() != Blocks.field_150432_aD) continue;
                    world.func_180501_a(surface, Blocks.field_150355_j.func_176223_P(), 18);
                    continue;
                }
                if (state.func_177230_c() == Blocks.field_150355_j && (Integer)state.func_177229_b((IProperty)BlockLiquid.field_176367_b) == 0) {
                    world.func_180501_a(surface, Blocks.field_150432_aD.func_176223_P(), 18);
                }
                if (!world.func_175623_d(top) || !Blocks.field_150431_aC.func_176196_c(world, top)) continue;
                world.func_180501_a(top, Blocks.field_150431_aC.func_176223_P(), 18);
            }
        }
    }

    private void generatePlantPatch(World world, Random random, int startX, int startZ, int attempts, int horizontalOffset, int verticalOffset, FFDVerticalBiome biome, IBlockState plant) {
        int originX = startX + random.nextInt(16);
        int originZ = startZ + random.nextInt(16);
        BlockPos origin = WorldGenModernMountainBiomes.surfacePosition(world, originX, originZ);
        for (int attempt = 0; attempt < attempts; ++attempt) {
            BlockPos pos = origin.func_177982_a(WorldGenModernMountainBiomes.triangle(random, horizontalOffset), WorldGenModernMountainBiomes.triangle(random, verticalOffset), WorldGenModernMountainBiomes.triangle(random, horizontalOffset));
            if (!WorldGenModernMountainBiomes.isInChunk(pos, startX >> 4, startZ >> 4) || !WorldGenModernMountainBiomes.isSurfaceBiome(world, pos, biome)) continue;
            WorldGenModernMountainBiomes.placePlant(world, pos, plant);
        }
    }

    private void placeMeadowPlant(World world, BlockPos pos) {
        IBlockState state;
        if (!WorldGenModernMountainBiomes.isSurfaceBiome(world, pos, FFDVerticalBiome.MEADOW)) {
            return;
        }
        double noise = this.meadowFlowerNoise.func_151601_a((double)pos.func_177958_n() / 8.0, (double)pos.func_177952_p() / 8.0);
        int selection = Math.floorMod((int)Math.floor((noise + 1.0) * 4.0), 7);
        switch (selection) {
            case 0: {
                state = Blocks.field_150329_H.func_176203_a(1);
                break;
            }
            case 1: {
                state = Blocks.field_150328_O.func_176203_a(2);
                break;
            }
            case 2: {
                state = Blocks.field_150328_O.func_176203_a(0);
                break;
            }
            case 3: {
                state = Blocks.field_150328_O.func_176203_a(3);
                break;
            }
            case 4: {
                state = Blocks.field_150327_N.func_176223_P();
                break;
            }
            case 5: {
                state = Blocks.field_150328_O.func_176203_a(8);
                break;
            }
            default: {
                state = Blocks.field_150329_H.func_176203_a(1);
            }
        }
        WorldGenModernMountainBiomes.placePlant(world, pos, state);
    }

    private static void placePlant(World world, BlockPos pos, IBlockState state) {
        IBlockState replaced = world.func_180495_p(pos);
        if (!world.func_175623_d(pos) && replaced.func_177230_c() != Blocks.field_150431_aC || !WorldGenModernMountainBiomes.canSupportPlant(world.func_180495_p(pos.func_177977_b()))) {
            return;
        }
        IBlockState snow = WorldGenModernMountainBiomes.removeSnowLayer(world, pos);
        if (!state.func_177230_c().func_176196_c(world, pos)) {
            WorldGenModernMountainBiomes.restoreSnowLayer(world, pos, snow);
            return;
        }
        if (state.func_177230_c() == Blocks.field_150398_cm) {
            if (!world.func_175623_d(pos.func_177984_a())) {
                WorldGenModernMountainBiomes.restoreSnowLayer(world, pos, snow);
                return;
            }
            Blocks.field_150398_cm.func_176491_a(world, pos, BlockDoublePlant.EnumPlantType.GRASS, 18);
            return;
        }
        if (!world.func_180501_a(pos, state, 18)) {
            WorldGenModernMountainBiomes.restoreSnowLayer(world, pos, snow);
        }
    }

    private static boolean canSupportPlant(IBlockState state) {
        return state.func_177230_c() == Blocks.field_150349_c || state.func_177230_c() == Blocks.field_150346_d;
    }

    private static boolean canGrowTreeOn(IBlockState state) {
        return WorldGenModernMountainBiomes.canSupportPlant(state);
    }

    private static void clearSnowLayer(World world, BlockPos pos) {
        if (world.func_180495_p(pos).func_177230_c() == Blocks.field_150431_aC) {
            world.func_180501_a(pos, Blocks.field_150350_a.func_176223_P(), 18);
        }
    }

    private static IBlockState removeSnowLayer(World world, BlockPos pos) {
        IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() == Blocks.field_150431_aC && world.func_180501_a(pos, Blocks.field_150350_a.func_176223_P(), 18)) {
            return state;
        }
        return null;
    }

    private static void restoreSnowLayer(World world, BlockPos pos, IBlockState state) {
        if (state != null && world.func_175623_d(pos)) {
            world.func_180501_a(pos, state, 18);
        }
    }

    private static boolean isSnowSurface(IBlockState state) {
        Block powderSnow = FFDItems.effectiveBlock(FFDBlocks.POWDER_SNOW);
        return state.func_177230_c() == Blocks.field_150433_aE || powderSnow != null && state.func_177230_c() == powderSnow;
    }

    private static boolean isSurfaceBiome(World world, BlockPos airPos, FFDVerticalBiome biome) {
        return WorldGenModernMountainBiomes.surfaceBiome(world, airPos.func_177977_b()) == biome;
    }

    private static FFDVerticalBiome surfaceBiome(World world, BlockPos pos) {
        FFDVerticalBiome sampled = FFDVerticalBiomeManager.getBiome(world, pos);
        if (!sampled.isMountain()) {
            return sampled;
        }
        Biome legacyBiome = world.func_180494_b(pos);
        return FFDVerticalBiome.adaptSurface(sampled, legacyBiome, pos);
    }

    private static BlockPos surfacePosition(World world, int x, int z) {
        int y = FFDHeightHooks.getWorldHeight(world, x, z);
        y = Math.max(FFDHeightHooks.minY(world) + 1, Math.min(FFDHeightHooks.maxYExclusive(world) - 1, y));
        return new BlockPos(x, y, z);
    }

    private Random chunkRandom(int chunkX, int chunkZ) {
        Random random = new Random(this.worldSeed);
        long xSeed = random.nextLong() / 2L * 2L + 1L;
        long zSeed = random.nextLong() / 2L * 2L + 1L;
        random.setSeed((long)chunkX * xSeed + (long)chunkZ * zSeed ^ this.worldSeed ^ 0x4D4F554E5441494EL);
        return random;
    }

    private static int triangle(Random random, int radius) {
        return random.nextInt(radius + 1) - random.nextInt(radius + 1);
    }

    private static boolean isInChunk(BlockPos pos, int chunkX, int chunkZ) {
        return pos.func_177958_n() >> 4 == chunkX && pos.func_177952_p() >> 4 == chunkZ;
    }

    private double temperatureAt(FFDVerticalBiome biome, BlockPos pos) {
        double temperature;
        if (biome == FFDVerticalBiome.MEADOW) {
            temperature = 0.5;
        } else if (biome == FFDVerticalBiome.GROVE) {
            temperature = -0.2;
        } else if (biome == FFDVerticalBiome.SNOWY_SLOPES) {
            temperature = -0.3;
        } else if (biome == FFDVerticalBiome.JAGGED_PEAKS || biome == FFDVerticalBiome.FROZEN_PEAKS) {
            temperature = -0.7;
        } else if (biome == FFDVerticalBiome.STONY_PEAKS) {
            temperature = 1.0;
        } else {
            return 1.0;
        }
        int snowLevel = 80;
        if (pos.func_177956_o() <= snowLevel) {
            return temperature;
        }
        double noise = this.temperatureNoise.func_151601_a((double)pos.func_177958_n() / 8.0, (double)pos.func_177952_p() / 8.0) * 8.0;
        return temperature - (noise + (double)pos.func_177956_o() - (double)snowLevel) * 0.05 / 40.0;
    }
}

