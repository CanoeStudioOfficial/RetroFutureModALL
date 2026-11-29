package com.canoestudio.retrofuturethewildupdate;

import java.util.Random;

import com.canoestudio.retrofuturecore.core.RFCHeightHooks;
import com.canoestudio.retrofuturethewildupdate.worldgen.WildMangroveTree;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import net.minecraftforge.event.terraingen.TerrainGen;

public final class WildMangroveGeneration {
    private WildMangroveGeneration() {
    }

    public static void generate(World world, int chunkX, int chunkZ) {
        if (!RFCHeightHooks.isExtended(world)
                || !containsSwamp(world, chunkX, chunkZ)) {
            return;
        }
        Random random = new Random(world.getSeed()
                ^ 0x28929A6589DB3CA9L
                ^ (long) chunkX * 341873128712L
                ^ (long) chunkZ * 132897987541L);
        BlockPos origin = new BlockPos(chunkX << 4, 0, chunkZ << 4);
        if (!TerrainGen.decorate(world, random, origin,
                DecorateBiomeEvent.Decorate.EventType.TREE)) {
            return;
        }
        int startX = origin.getX() + 8;
        int startZ = origin.getZ() + 8;
        for (int attempt = 0; attempt < 25; attempt++) {
            int x = startX + random.nextInt(16);
            int z = startZ + random.nextInt(16);
            BlockPos top = world.getTopSolidOrLiquidBlock(
                    new BlockPos(x, 0, z));
            BlockPos base = top;
            if (world.getBiome(base) != WildBiomes.MANGROVE_SWAMP) {
                continue;
            }
            int depth = 0;
            while (depth <= 5
                    && !world.getBlockState(base.down()).getMaterial()
                    .isSolid()
                    && base.getY() > RFCHeightHooks.minY(world)) {
                base = base.down();
                if (world.getBlockState(base).getMaterial()
                        == Material.WATER) {
                    depth++;
                }
            }
            if (depth > 5) {
                continue;
            }
            WildMangroveTree.generate(world, random, base,
                    random.nextFloat() < 0.85F);
        }
    }

    private static boolean containsSwamp(World world, int chunkX,
                                         int chunkZ) {
        int mangroveId = Biome.getIdForBiome(WildBiomes.MANGROVE_SWAMP);
        for (int dx = 0; dx <= 1; dx++) {
            for (int dz = 0; dz <= 1; dz++) {
                Chunk chunk = world.getChunkProvider().getLoadedChunk(
                        chunkX + dx, chunkZ + dz);
                if (chunk == null) {
                    continue;
                }
                for (byte id : chunk.getBiomeArray()) {
                    if ((id & 0xFF) == mangroveId) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
