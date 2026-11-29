/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.world.noise.FFDFlowerNoise;
import xy177.farmersfuturedelight.common.world.noise.FFDSimplexNoise;

public final class WorldGenModernFlowers {
    private static final FFDFlowerNoise FLOWER_NOISE = new FFDFlowerNoise(2345L);
    private static final FFDSimplexNoise BIOME_NOISE = new FFDSimplexNoise(new Random(2345L));

    private WorldGenModernFlowers() {
    }

    public static void generate(Random random, int chunkX, int chunkZ, World world, Biome biome) {
        Block cornflower = FFDItems.effectiveBlock((Block)FFDBlocks.CORNFLOWER);
        Block lily = FFDItems.effectiveBlock((Block)FFDBlocks.LILY_OF_THE_VALLEY);
        if (WorldGenModernFlowers.isFlowerForest(biome)) {
            WorldGenModernFlowers.generateFlowerForest(random, chunkX, chunkZ, world, cornflower, lily);
            return;
        }
        if (cornflower != null) {
            WorldGenModernFlowers.generateCornflowers(random, chunkX, chunkZ, world, biome, cornflower);
        }
        if (lily != null) {
            WorldGenModernFlowers.generateLilies(random, chunkX, chunkZ, world, biome, lily);
        }
    }

    private static void generateCornflowers(Random random, int chunkX, int chunkZ, World world, Biome biome, Block flower) {
        String biomePath;
        String string = biomePath = biome.getRegistryName() == null ? "" : biome.getRegistryName().func_110623_a();
        if (WorldGenModernFlowers.isPlains(biome, biomePath)) {
            int noiseCount = (double)((float)BIOME_NOISE.sample((double)chunkX * 16.0 / 200.0, (double)chunkZ * 16.0 / 200.0)) < -0.8 ? 15 : 4;
            for (int count = 0; count < noiseCount; ++count) {
                if (!(random.nextFloat() < 0.03125f)) continue;
                BlockPos origin = WorldGenModernFlowers.chunkOrigin(random, chunkX, chunkZ, world);
                WorldGenModernFlowers.generatePatch(random, origin, chunkX, chunkZ, world, flower, 64, 6, 2, Selection.PLAINS);
            }
            return;
        }
    }

    private static void generateFlowerForest(Random random, int chunkX, int chunkZ, World world, Block cornflower, Block lily) {
        if (cornflower == null && lily == null) {
            return;
        }
        for (int count = 0; count < 3; ++count) {
            if (!(random.nextFloat() < 0.5f)) continue;
            BlockPos origin = WorldGenModernFlowers.chunkOrigin(random, chunkX, chunkZ, world);
            WorldGenModernFlowers.generateFlowerForestPatch(random, origin, chunkX, chunkZ, world, cornflower, lily);
        }
        if (lily != null && random.nextFloat() < 0.14285715f) {
            BlockPos origin = WorldGenModernFlowers.chunkOrigin(random, chunkX, chunkZ, world);
            int placements = Math.max(0, Math.min(3, random.nextInt(5) - 1));
            WorldGenModernFlowers.generateForestLilySelectors(random, origin, chunkX, chunkZ, world, placements, lily);
        }
    }

    private static void generateLilies(Random random, int chunkX, int chunkZ, World world, Biome biome, Block flower) {
        String biomePath;
        String string = biomePath = biome.getRegistryName() == null ? "" : biome.getRegistryName().func_110623_a();
        if (!WorldGenModernFlowers.isModernForest(biome, biomePath)) {
            return;
        }
        if (random.nextFloat() < 0.14285715f) {
            BlockPos origin = WorldGenModernFlowers.chunkOrigin(random, chunkX, chunkZ, world);
            int selectorCount = Math.max(0, Math.min(1, random.nextInt(5) - 3));
            WorldGenModernFlowers.generateForestLilySelectors(random, origin, chunkX, chunkZ, world, selectorCount, flower);
        }
    }

    private static void generateForestLilySelectors(Random random, BlockPos origin, int chunkX, int chunkZ, World world, int placements, Block flower) {
        for (int placement = 0; placement < placements; ++placement) {
            if (random.nextInt(4) == 3) {
                WorldGenModernFlowers.generatePatch(random, origin, chunkX, chunkZ, world, flower, 96, 7, 3, Selection.ALWAYS);
                continue;
            }
            for (int attempt = 0; attempt < 96; ++attempt) {
                WorldGenModernFlowers.triangleOffset(random, 7);
                WorldGenModernFlowers.triangleOffset(random, 3);
                WorldGenModernFlowers.triangleOffset(random, 7);
            }
        }
    }

    private static BlockPos chunkOrigin(Random random, int chunkX, int chunkZ, World world) {
        int x = chunkX * 16 + random.nextInt(16);
        int z = chunkZ * 16 + random.nextInt(16);
        return new BlockPos(x, world.func_189649_b(x, z), z);
    }

    private static void generatePatch(Random random, BlockPos origin, int chunkX, int chunkZ, World world, Block flower, int attempts, int horizontalRadius, int verticalRadius, Selection selection) {
        for (int attempt = 0; attempt < attempts; ++attempt) {
            String candidatePath;
            BlockPos pos;
            int x = origin.func_177958_n() + WorldGenModernFlowers.triangleOffset(random, horizontalRadius);
            int y = origin.func_177956_o() + WorldGenModernFlowers.triangleOffset(random, verticalRadius);
            int z = origin.func_177952_p() + WorldGenModernFlowers.triangleOffset(random, horizontalRadius);
            if (x >> 4 != chunkX || z >> 4 != chunkZ || !world.func_175623_d(pos = new BlockPos(x, y, z))) continue;
            Biome candidateBiome = world.func_180494_b(pos);
            String string = candidatePath = candidateBiome.getRegistryName() == null ? "" : candidateBiome.getRegistryName().func_110623_a();
            if (selection == Selection.PLAINS && !WorldGenModernFlowers.isPlains(candidateBiome, candidatePath) || selection == Selection.ALWAYS && !WorldGenModernFlowers.isModernForest(candidateBiome, candidatePath) && !WorldGenModernFlowers.isFlowerForest(candidateBiome) || !WorldGenModernFlowers.isSelectedFlower(random, pos, selection) || !flower.func_176196_c(world, pos)) continue;
            world.func_180501_a(pos, flower.func_176223_P(), 18);
        }
    }

    private static boolean isSelectedFlower(Random random, BlockPos pos, Selection selection) {
        if (selection == Selection.ALWAYS) {
            return true;
        }
        float noise = FLOWER_NOISE.sample((double)pos.func_177958_n() * (double)0.005f, (double)pos.func_177956_o() * (double)0.005f, (double)pos.func_177952_p() * (double)0.005f);
        if (noise < -0.8f) {
            random.nextInt(4);
            return false;
        }
        return random.nextFloat() < 0.33333334f && random.nextInt(4) == 3;
    }

    private static void generateFlowerForestPatch(Random random, BlockPos origin, int chunkX, int chunkZ, World world, Block cornflower, Block lily) {
        for (int attempt = 0; attempt < 96; ++attempt) {
            Block flower;
            BlockPos pos;
            int x = origin.func_177958_n() + WorldGenModernFlowers.triangleOffset(random, 6);
            int y = origin.func_177956_o() + WorldGenModernFlowers.triangleOffset(random, 2);
            int z = origin.func_177952_p() + WorldGenModernFlowers.triangleOffset(random, 6);
            if (x >> 4 != chunkX || z >> 4 != chunkZ || !world.func_175623_d(pos = new BlockPos(x, y, z)) || !WorldGenModernFlowers.isFlowerForest(world.func_180494_b(pos))) continue;
            float noise = FLOWER_NOISE.sample((double)x * 0.02083333395421505, (double)y * 0.02083333395421505, (double)z * 0.02083333395421505);
            int selected = (int)(Math.max(0.0f, Math.min(0.9999f, (1.0f + noise) / 2.0f)) * 11.0f);
            Object object = selected == 9 ? cornflower : (flower = selected == 10 ? lily : null);
            if (flower == null || !flower.func_176196_c(world, pos)) continue;
            world.func_180501_a(pos, flower.func_176223_P(), 18);
        }
    }

    private static int triangleOffset(Random random, int radius) {
        return random.nextInt(radius + 1) - random.nextInt(radius + 1);
    }

    private static boolean isPlains(Biome biome, String path) {
        return biome.getRegistryName() != null && "minecraft".equals(biome.getRegistryName().func_110624_b()) && ("plains".equals(path) || "mutated_plains".equals(path));
    }

    private static boolean isModernForest(Biome biome, String path) {
        return biome.getRegistryName() != null && "minecraft".equals(biome.getRegistryName().func_110624_b()) && ("forest".equals(path) || "forest_hills".equals(path) || "birch_forest".equals(path) || "birch_forest_hills".equals(path) || "roofed_forest".equals(path) || "mutated_birch_forest".equals(path) || "mutated_birch_forest_hills".equals(path) || "mutated_roofed_forest".equals(path));
    }

    private static boolean isFlowerForest(Biome biome) {
        return biome.getRegistryName() != null && "minecraft".equals(biome.getRegistryName().func_110624_b()) && "mutated_forest".equals(biome.getRegistryName().func_110623_a());
    }

    private static enum Selection {
        ALWAYS,
        PLAINS;

    }
}

