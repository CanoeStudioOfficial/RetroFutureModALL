package com.canoestudio.retrofuturetrailsandtales.world;

import java.util.Random;

import com.canoestudio.retrofuturecore.common.worldgen.BeeNestTreeGeneration;
import com.canoestudio.retrofuturecore.core.RFCHeightHooks;
import com.canoestudio.retrofuturetrailsandtales.TrailsBlocks;
import com.canoestudio.retrofuturetrailsandtales.block.TrailsPinkPetalsBlock;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.NoiseGeneratorPerlin;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import net.minecraftforge.event.terraingen.TerrainGen;

public final class WorldGenTrailsCherryGrove {
    private static final NoiseGeneratorPerlin FLOWER_PATCH_NOISE =
            new NoiseGeneratorPerlin(new Random(2345L), 1);

    private WorldGenTrailsCherryGrove() {
    }

    public static void generate(World world, int chunkX, int chunkZ) {
        if (!RFCHeightHooks.isExtended(world)
                || !hasCherryGrove(world, chunkX, chunkZ)) {
            return;
        }
        int startX = (chunkX << 4) + 8;
        int startZ = (chunkZ << 4) + 8;
        BlockPos chunkOrigin = new BlockPos(chunkX << 4, 0, chunkZ << 4);
        Random random = new Random(world.getSeed()
                ^ 0xA33EA7D5919B993L
                ^ (long) chunkX * 341873128712L
                ^ (long) chunkZ * 132897987541L);
        if (TerrainGen.decorate(world, random, chunkOrigin,
                DecorateBiomeEvent.Decorate.EventType.FLOWERS)) {
            int patches = FLOWER_PATCH_NOISE.getValue(
                    startX / 200.0D, startZ / 200.0D) < -0.8D ? 5 : 10;
            for (int patch = 0; patch < patches; patch++) {
                BlockPos center = randomSurface(world, random, startX, startZ);
                if (world.getBiome(center) == TrailsBiomes.CHERRY_GROVE) {
                    placePetals(world, random, center);
                }
            }
        }
        if (!TerrainGen.decorate(world, random, chunkOrigin,
                DecorateBiomeEvent.Decorate.EventType.TREE)) {
            return;
        }
        int attempts = random.nextInt(10) == 0 ? 11 : 10;
        for (int attempt = 0; attempt < attempts; attempt++) {
            BlockPos pos = randomSurface(world, random, startX, startZ);
            if (world.getBiome(pos) == TrailsBiomes.CHERRY_GROVE) {
                BeeNestTreeGeneration.generate(
                        WorldGenTrailsCherryTree.INSTANCE, world, random,
                        pos, 0.05F);
            }
        }
    }

    private static boolean hasCherryGrove(World world, int chunkX,
                                          int chunkZ) {
        int biomeId = Biome.getIdForBiome(TrailsBiomes.CHERRY_GROVE);
        if (biomeId < 0) {
            return false;
        }
        for (int dx = 0; dx < 2; dx++) {
            for (int dz = 0; dz < 2; dz++) {
                Chunk chunk = world.getChunkProvider()
                        .getLoadedChunk(chunkX + dx, chunkZ + dz);
                if (chunk == null) {
                    continue;
                }
                for (byte id : chunk.getBiomeArray()) {
                    if ((id & 0xFF) == biomeId) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static BlockPos randomSurface(World world, Random random,
                                          int startX, int startZ) {
        int x = startX + random.nextInt(16);
        int z = startZ + random.nextInt(16);
        return new BlockPos(x, world.getHeight(x, z), z);
    }

    private static void placePetals(World world, Random random,
                                    BlockPos center) {
        for (int attempt = 0; attempt < 96; attempt++) {
            BlockPos pos = center.add(random.nextInt(7) - random.nextInt(7),
                    random.nextInt(3) - random.nextInt(3),
                    random.nextInt(7) - random.nextInt(7));
            if (!world.isAirBlock(pos)
                    || world.getBiome(pos) != TrailsBiomes.CHERRY_GROVE) {
                continue;
            }
            IBlockState state = TrailsBlocks.PINK_PETALS.getDefaultState()
                    .withProperty(TrailsPinkPetalsBlock.FACING,
                            EnumFacing.byHorizontalIndex(random.nextInt(4)))
                    .withProperty(TrailsPinkPetalsBlock.AMOUNT,
                            1 + random.nextInt(4));
            if (TrailsBlocks.PINK_PETALS.canPlaceBlockAt(world, pos)) {
                world.setBlockState(pos, state, 18);
            }
        }
    }
}
