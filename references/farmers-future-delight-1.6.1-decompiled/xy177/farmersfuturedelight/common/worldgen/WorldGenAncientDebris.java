/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.chunk.Chunk
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;

public final class WorldGenAncientDebris {
    private static final int FLAGS = 18;
    private static final long LARGE_SALT = 5700357409661599242L;
    private static final long SMALL_SALT = 7640891576956012809L;

    public void generate(World world, int chunkX, int chunkZ) {
        if (world.field_73011_w.getDimension() != -1) {
            return;
        }
        Chunk targetChunk = world.func_72964_e(chunkX, chunkZ);
        for (int sourceX = chunkX - 1; sourceX <= chunkX + 1; ++sourceX) {
            for (int sourceZ = chunkZ - 1; sourceZ <= chunkZ + 1; ++sourceZ) {
                WorldGenAncientDebris.generateLarge(world, targetChunk, sourceX, sourceZ);
                WorldGenAncientDebris.generateSmall(world, targetChunk, sourceX, sourceZ);
            }
        }
    }

    private static void generateLarge(World world, Chunk targetChunk, int chunkX, int chunkZ) {
        Random random = WorldGenAncientDebris.newRandom(world, chunkX, chunkZ, 5700357409661599242L);
        BlockPos origin = new BlockPos(chunkX * 16 + random.nextInt(16), 8 + random.nextInt(9) + random.nextInt(9), chunkZ * 16 + random.nextInt(16));
        WorldGenAncientDebris.placeScattered(world, targetChunk, random, origin, 3);
    }

    private static void generateSmall(World world, Chunk targetChunk, int chunkX, int chunkZ) {
        Random random = WorldGenAncientDebris.newRandom(world, chunkX, chunkZ, 7640891576956012809L);
        int maximumY = Math.min(119, world.func_72940_L() - 9);
        if (maximumY < 8) {
            return;
        }
        BlockPos origin = new BlockPos(chunkX * 16 + random.nextInt(16), 8 + random.nextInt(maximumY - 7), chunkZ * 16 + random.nextInt(16));
        WorldGenAncientDebris.placeScattered(world, targetChunk, random, origin, 2);
    }

    private static Random newRandom(World world, int chunkX, int chunkZ, long salt) {
        return new Random(world.func_72905_C() ^ (long)chunkX * 341873128712L ^ (long)chunkZ * 132897987541L ^ salt);
    }

    private static void placeScattered(World world, Chunk targetChunk, Random random, BlockPos origin, int size) {
        int placements = random.nextInt(size + 1);
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int index = 0; index < placements; ++index) {
            IBlockState state;
            int offsetX = Math.round((random.nextFloat() - random.nextFloat()) * (float)index);
            int offsetY = Math.round((random.nextFloat() - random.nextFloat()) * (float)index);
            int offsetZ = Math.round((random.nextFloat() - random.nextFloat()) * (float)index);
            pos.func_181079_c(origin.func_177958_n() + offsetX, origin.func_177956_o() + offsetY, origin.func_177952_p() + offsetZ);
            if (pos.func_177958_n() >> 4 != targetChunk.field_76635_g || pos.func_177952_p() >> 4 != targetChunk.field_76647_h || !WorldGenAncientDebris.isNetherBaseStone((state = targetChunk.func_177435_g((BlockPos)pos)).func_177230_c()) || WorldGenAncientDebris.isAirExposed(world, (BlockPos)pos)) continue;
            world.func_180501_a((BlockPos)pos, FFDBlocks.ANCIENT_DEBRIS.func_176223_P(), 18);
        }
    }

    private static boolean isNetherBaseStone(Block block) {
        if (block.getRegistryName() == null) {
            return false;
        }
        if (!"minecraft".equals(block.getRegistryName().func_110624_b())) {
            return false;
        }
        String path = block.getRegistryName().func_110623_a();
        return "netherrack".equals(path) || "basalt".equals(path) || "blackstone".equals(path);
    }

    private static boolean isAirExposed(World world, BlockPos pos) {
        for (EnumFacing facing : EnumFacing.values()) {
            IBlockState state;
            BlockPos neighbor = pos.func_177972_a(facing);
            if (!world.func_175668_a(neighbor, false) || !(state = world.func_180495_p(neighbor)).func_177230_c().isAir(state, (IBlockAccess)world, neighbor)) continue;
            return true;
        }
        return false;
    }
}

