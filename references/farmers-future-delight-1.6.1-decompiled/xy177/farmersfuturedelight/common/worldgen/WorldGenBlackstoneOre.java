/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.BlockNetherrack
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.gen.feature.WorldGenMinable
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.Random;
import net.minecraft.block.BlockNetherrack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenMinable;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;

public final class WorldGenBlackstoneOre {
    private static final int COUNT = 2;
    private static final int SIZE = 33;
    private static final int MIN_Y = 5;
    private static final int MAX_Y = 31;

    public void generate(World world, Random random, int chunkX, int chunkZ) {
        IBlockState target = FFDBlocks.BLACKSTONE.func_176223_P();
        WorldGenMinable generator = new WorldGenMinable(target, 33, state -> state.func_177230_c() == Blocks.field_150424_aL || state.func_177230_c() instanceof BlockNetherrack);
        for (int attempt = 0; attempt < 2; ++attempt) {
            int x = chunkX * 16 + random.nextInt(16);
            int y = 5 + random.nextInt(27);
            int z = chunkZ * 16 + random.nextInt(16);
            generator.func_180709_b(world, random, new BlockPos(x, y, z));
        }
    }
}

