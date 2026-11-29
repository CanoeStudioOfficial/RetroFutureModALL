/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockDirt
 *  net.minecraft.block.BlockDirt$DirtType
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.block.BlockBamboo;
import xy177.farmersfuturedelight.common.registry.FFDBiomes;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.world.biome.FFDModernBiomeProvider;
import xy177.farmersfuturedelight.common.world.noise.FFDSimplexNoise;
import xy177.farmersfuturedelight.common.worldgen.FFDLushCaveBlockProvider;

public final class WorldGenModernBamboo {
    private static final FFDSimplexNoise COUNT_NOISE = new FFDSimplexNoise(new Random(2345L));

    private WorldGenModernBamboo() {
    }

    public static void generate(World world, int chunkX, int chunkZ) {
        if (!(world.func_72959_q() instanceof FFDModernBiomeProvider) || !FFDItems.isBambooEnabled()) {
            return;
        }
        Block bamboo = FFDItems.effectiveBlock(FFDBlocks.BAMBOO);
        if (bamboo == null) {
            return;
        }
        int originX = chunkX << 4;
        int originZ = chunkZ << 4;
        double noise = COUNT_NOISE.sample((double)originX / 80.0, (double)originZ / 80.0);
        int attempts = Math.max(0, MathHelper.func_76143_f((double)((noise + 0.3) * 160.0)));
        Random random = new Random(world.func_72905_C() ^ (long)chunkX * 341873128712L ^ (long)chunkZ * 132897987541L);
        for (int attempt = 0; attempt < attempts; ++attempt) {
            int z;
            int x = originX + random.nextInt(16);
            BlockPos base = WorldGenModernBamboo.findBase(world, x, z = originZ + random.nextInt(16));
            if (base == null || world.func_180494_b(base) != FFDBiomes.BAMBOO_JUNGLE || !bamboo.func_176196_c(world, base)) continue;
            int height = 5 + random.nextInt(12);
            if (random.nextFloat() < 0.2f) {
                WorldGenModernBamboo.placePodzolPatch(world, base, random);
            }
            WorldGenModernBamboo.placeColumn(world, base, bamboo, height);
        }
    }

    private static BlockPos findBase(World world, int x, int z) {
        int surfaceY = world.func_189649_b(x, z);
        int minimumY = Math.max(0, surfaceY - 64);
        for (int y = surfaceY; y >= minimumY; --y) {
            BlockPos base = new BlockPos(x, y, z);
            if (!world.func_175623_d(base) || !BlockBamboo.supportsBamboo(world.func_180495_p(base.func_177977_b()))) continue;
            return base;
        }
        return null;
    }

    private static void placePodzolPatch(World world, BlockPos center, Random random) {
        int radius = 1 + random.nextInt(4);
        for (int x = center.func_177958_n() - radius; x <= center.func_177958_n() + radius; ++x) {
            for (int z = center.func_177952_p() - radius; z <= center.func_177952_p() + radius; ++z) {
                BlockPos ground;
                int offsetZ;
                int offsetX = x - center.func_177958_n();
                if (offsetX * offsetX + (offsetZ = z - center.func_177952_p()) * offsetZ > radius * radius || !WorldGenModernBamboo.isPodzolReplaceable(world, ground = new BlockPos(x, world.func_189649_b(x, z) - 1, z))) continue;
                world.func_180501_a(ground, Blocks.field_150346_d.func_176223_P().func_177226_a((IProperty)BlockDirt.field_176386_a, (Comparable)BlockDirt.DirtType.PODZOL), 2);
            }
        }
    }

    private static boolean isPodzolReplaceable(World world, BlockPos pos) {
        Block block = world.func_180495_p(pos).func_177230_c();
        FFDLushCaveBlockProvider provider = FFDLushCaveBlockProvider.get();
        return block == Blocks.field_150349_c || block == Blocks.field_150346_d || block == Blocks.field_150391_bh || provider.isMossBlock(world.func_180495_p(pos)) || provider.isRootedDirt(world.func_180495_p(pos));
    }

    private static void placeColumn(World world, BlockPos base, Block bamboo, int height) {
        int placed = 0;
        BlockPos top = base;
        while (placed < height && world.func_175623_d(top)) {
            IBlockState state = WorldGenModernBamboo.bambooState(bamboo, "none", 0);
            world.func_180501_a(top, state, 2);
            ++placed;
            top = top.func_177984_a();
        }
        if (placed >= 3) {
            world.func_180501_a(top, WorldGenModernBamboo.bambooState(bamboo, "large", 1), 2);
            world.func_180501_a(top.func_177977_b(), WorldGenModernBamboo.bambooState(bamboo, "large", 0), 2);
            world.func_180501_a(top.func_177979_c(2), WorldGenModernBamboo.bambooState(bamboo, "small", 0), 2);
        }
    }

    private static IBlockState bambooState(Block bamboo, String leaves, int stage) {
        IBlockState state = bamboo.func_176223_P();
        for (IProperty property : state.func_177227_a()) {
            if ("age".equals(property.func_177701_a())) {
                state = WorldGenModernBamboo.withProperty(state, property, "1");
                continue;
            }
            if ("leaves".equals(property.func_177701_a())) {
                state = WorldGenModernBamboo.withProperty(state, property, leaves);
                continue;
            }
            if (!"stage".equals(property.func_177701_a())) continue;
            state = WorldGenModernBamboo.withProperty(state, property, Integer.toString(stage));
        }
        return state;
    }

    private static IBlockState withProperty(IBlockState state, IProperty property, String value) {
        for (Object allowed : property.func_177700_c()) {
            if (!value.equals(property.func_177702_a((Comparable)allowed))) continue;
            return state.func_177226_a(property, (Comparable)allowed);
        }
        return state;
    }
}

