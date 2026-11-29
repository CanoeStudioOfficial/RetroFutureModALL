package com.canoestudio.retrofuturetrailsandtales.world;

import java.util.Random;

import com.canoestudio.retrofuturecore.common.world.biome.RFCModernBiomeProvider;
import com.canoestudio.retrofuturecore.common.worldgen.RFCLushCaveBlockProvider;
import com.canoestudio.retrofuturetrailsandtales.TrailsBlocks;
import com.canoestudio.retrofuturetrailsandtales.block.TrailsBambooBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

public final class WorldGenTrailsBamboo {
    private static final TrailsSimplexNoise COUNT_NOISE =
            new TrailsSimplexNoise(new Random(2345L));

    private WorldGenTrailsBamboo() {
    }

    public static void generate(World world, int chunkX, int chunkZ) {
        if (!(world.getBiomeProvider() instanceof RFCModernBiomeProvider)) {
            return;
        }
        int originX = chunkX << 4;
        int originZ = chunkZ << 4;
        double noise = COUNT_NOISE.sample(originX / 80.0D, originZ / 80.0D);
        int attempts = Math.max(0, MathHelper.ceil((noise + 0.3D) * 160.0D));
        Random random = new Random(world.getSeed()
                ^ (long) chunkX * 341873128712L
                ^ (long) chunkZ * 132897987541L);
        for (int attempt = 0; attempt < attempts; attempt++) {
            int x = originX + random.nextInt(16);
            int z = originZ + random.nextInt(16);
            BlockPos base = findBase(world, x, z);
            if (base == null
                    || world.getBiome(base) != TrailsBiomes.BAMBOO_JUNGLE
                    || !TrailsBlocks.BAMBOO.canPlaceBlockAt(world, base)) {
                continue;
            }
            int height = 5 + random.nextInt(12);
            if (random.nextFloat() < 0.2F) {
                placePodzolPatch(world, base, random);
            }
            placeColumn(world, base, height);
        }
    }

    private static BlockPos findBase(World world, int x, int z) {
        int surfaceY = world.getHeight(x, z);
        int minimumY = Math.max(RFCHeightValue.minimumY(world), surfaceY - 64);
        for (int y = surfaceY; y >= minimumY; y--) {
            BlockPos base = new BlockPos(x, y, z);
            if (world.isAirBlock(base)
                    && TrailsBambooBlock.supportsBamboo(
                            world.getBlockState(base.down()))) {
                return base;
            }
        }
        return null;
    }

    private static void placePodzolPatch(World world, BlockPos center,
                                         Random random) {
        int radius = 1 + random.nextInt(4);
        for (int x = center.getX() - radius;
                x <= center.getX() + radius; x++) {
            for (int z = center.getZ() - radius;
                    z <= center.getZ() + radius; z++) {
                int offsetX = x - center.getX();
                int offsetZ = z - center.getZ();
                BlockPos ground = new BlockPos(x, world.getHeight(x, z) - 1, z);
                if (offsetX * offsetX + offsetZ * offsetZ > radius * radius
                        || !isPodzolReplaceable(world, ground)) {
                    continue;
                }
                world.setBlockState(ground, Blocks.DIRT.getDefaultState()
                        .withProperty(BlockDirt.VARIANT,
                                BlockDirt.DirtType.PODZOL), 2);
            }
        }
    }

    private static boolean isPodzolReplaceable(World world, BlockPos pos) {
        IBlockState state = world.getBlockState(pos);
        Block block = state.getBlock();
        RFCLushCaveBlockProvider provider = RFCLushCaveBlockProvider.get();
        return block == Blocks.GRASS || block == Blocks.DIRT
                || block == Blocks.GRAVEL
                || provider.isMossBlock(state)
                || provider.isRootedDirt(state);
    }

    private static void placeColumn(World world, BlockPos base, int height) {
        int placed = 0;
        BlockPos top = base;
        while (placed < height && world.isAirBlock(top)) {
            world.setBlockState(top, bambooState("none", 0), 2);
            placed++;
            top = top.up();
        }
        if (placed >= 3) {
            world.setBlockState(top, bambooState("large", 1), 2);
            world.setBlockState(top.down(), bambooState("large", 0), 2);
            world.setBlockState(top.down(2), bambooState("small", 0), 2);
        }
    }

    private static IBlockState bambooState(String leaves, int stage) {
        IBlockState state = TrailsBlocks.BAMBOO.getDefaultState()
                .withProperty(TrailsBambooBlock.AGE, 1);
        for (IProperty<?> property : state.getPropertyKeys()) {
            if ("leaves".equals(property.getName())) {
                state = withProperty(state, property, leaves);
            } else if ("stage".equals(property.getName())) {
                state = withProperty(state, property, Integer.toString(stage));
            }
        }
        return state;
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static IBlockState withProperty(IBlockState state,
                                            IProperty property,
                                            String value) {
        for (Object allowed : property.getAllowedValues()) {
            if (value.equals(property.getName((Comparable) allowed))) {
                return state.withProperty(property, (Comparable) allowed);
            }
        }
        return state;
    }

    private static final class RFCHeightValue {
        private static int minimumY(World world) {
            return com.canoestudio.retrofuturecore.core.RFCHeightHooks
                    .minY(world);
        }
    }
}
