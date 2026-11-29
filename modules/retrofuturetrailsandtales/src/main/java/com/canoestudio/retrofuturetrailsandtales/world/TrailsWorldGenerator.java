package com.canoestudio.retrofuturetrailsandtales.world;

import java.util.Random;

import com.canoestudio.retrofuturetrailsandtales.TrailsBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraftforge.fml.common.IWorldGenerator;

public final class TrailsWorldGenerator implements IWorldGenerator {
    @Override
    public void generate(Random random, int chunkX, int chunkZ, World world,
                         IChunkGenerator chunkGenerator,
                         IChunkProvider chunkProvider) {
        if (world.provider.getDimension() != 0) {
            return;
        }
        int x = chunkX * 16 + 4 + random.nextInt(8);
        int z = chunkZ * 16 + 4 + random.nextInt(8);
        int y = world.getHeight(x, z);
        BlockPos position = new BlockPos(x, y, z);
        Biome biome = world.getBiome(position);
        if (biome == TrailsBiomes.CHERRY_GROVE) {
            if (random.nextFloat() < 0.55F) {
                generateCherryTree(world, random,
                        position.down(findGround(world, position)));
            }
        } else if (biome == TrailsBiomes.BAMBOO_JUNGLE) {
            int clusters = 2 + random.nextInt(4);
            for (int cluster = 0; cluster < clusters; ++cluster) {
                BlockPos bamboo = new BlockPos(x + random.nextInt(9) - 4,
                        y, z + random.nextInt(9) - 4);
                bamboo = bamboo.down(findGround(world, bamboo));
                generateBamboo(world, random, bamboo);
            }
        }
        generateSuspiciousBlock(world, random, position, biome);
    }

    private static int findGround(World world, BlockPos position) {
        for (int offset = 0; offset < 8; ++offset) {
            BlockPos current = position.down(offset);
            IBlockState below = world.getBlockState(current.down());
            if (world.isAirBlock(current)
                    && (below.getBlock() == Blocks.GRASS
                            || below.getBlock() == Blocks.DIRT
                            || below.getBlock() == Blocks.SAND)) {
                return offset;
            }
        }
        return 0;
    }

    private static void generateCherryTree(World world, Random random,
                                           BlockPos base) {
        int height = 6 + random.nextInt(3);
        if (!canReplace(world, base) || base.getY() + height + 3
                >= world.getHeight()) {
            return;
        }
        IBlockState log = TrailsBlocks.CHERRY_LOG.getDefaultState()
                .withProperty(net.minecraft.block.BlockRotatedPillar.AXIS,
                        EnumFacing.Axis.Y);
        for (int y = 0; y < height; ++y) {
            world.setBlockState(base.up(y), log, 2);
        }
        BlockPos crown = base.up(height);
        for (int layer = -1; layer <= 2; ++layer) {
            int radius = layer == 2 ? 1 : layer == 1 ? 2 : 3;
            for (int dx = -radius; dx <= radius; ++dx) {
                for (int dz = -radius; dz <= radius; ++dz) {
                    if (Math.abs(dx) == radius && Math.abs(dz) == radius
                            && random.nextBoolean()) {
                        continue;
                    }
                    BlockPos leaf = crown.add(dx, layer, dz);
                    if (canReplace(world, leaf)) {
                        world.setBlockState(leaf,
                                TrailsBlocks.CHERRY_LEAVES.getDefaultState(),
                                2);
                    }
                }
            }
        }
        if (random.nextBoolean()) {
            BlockPos branch = base.up(height - 2)
                    .offset(EnumFacing.byHorizontalIndex(random.nextInt(4)));
            world.setBlockState(branch, log, 2);
            world.setBlockState(branch.up(),
                    TrailsBlocks.CHERRY_LEAVES.getDefaultState(), 2);
        }
    }

    private static void generateBamboo(World world, Random random,
                                       BlockPos base) {
        if (!TrailsBambooBlockSupport.canGrowOn(world, base)) {
            return;
        }
        int height = 5 + random.nextInt(12);
        for (int y = 0; y < height; ++y) {
            BlockPos current = base.up(y);
            if (!world.isAirBlock(current) || current.getY()
                    >= world.getHeight()) {
                return;
            }
            IBlockState state = TrailsBlocks.BAMBOO.getDefaultState();
            if (y > 0) {
                state = state.withProperty(
                        com.canoestudio.retrofuturetrailsandtales.block
                                .TrailsBambooBlock.AGE,
                        y > 1 ? 1 : 0);
            }
            if (y >= height - 3) {
                state = state.withProperty(
                        com.canoestudio.retrofuturetrailsandtales.block
                                .TrailsBambooBlock.LEAVES,
                        y == height - 1
                                ? com.canoestudio.retrofuturetrailsandtales
                                        .block.TrailsBambooBlock.Leaves.LARGE
                                : com.canoestudio.retrofuturetrailsandtales
                                        .block.TrailsBambooBlock.Leaves.SMALL);
            }
            world.setBlockState(current, state, 2);
        }
    }

    private static void generateSuspiciousBlock(World world, Random random,
                                                BlockPos surface,
                                                Biome biome) {
        if (random.nextInt(32) != 0) {
            return;
        }
        Block target = biome.getTempCategory() == Biome.TempCategory.WARM
                ? TrailsBlocks.SUSPICIOUS_SAND
                : TrailsBlocks.SUSPICIOUS_GRAVEL;
        for (int attempt = 0; attempt < 4; ++attempt) {
            BlockPos pos = surface.down(2 + random.nextInt(8));
            Block block = world.getBlockState(pos).getBlock();
            if (block == Blocks.SAND || block == Blocks.GRAVEL
                    || block == Blocks.STONE) {
                world.setBlockState(pos, target.getDefaultState(), 2);
                return;
            }
        }
    }

    private static boolean canReplace(World world, BlockPos pos) {
        return pos.getY() > 0 && pos.getY() < world.getHeight()
                && (world.isAirBlock(pos)
                        || world.getBlockState(pos).getBlock()
                                == Blocks.LEAVES
                        || world.getBlockState(pos).getBlock()
                                == Blocks.TALLGRASS);
    }

    private static final class TrailsBambooBlockSupport {
        private static boolean canGrowOn(World world, BlockPos base) {
            IBlockState below = world.getBlockState(base.down());
            return below.getBlock() == Blocks.GRASS
                    || below.getBlock() == Blocks.DIRT;
        }
    }
}
