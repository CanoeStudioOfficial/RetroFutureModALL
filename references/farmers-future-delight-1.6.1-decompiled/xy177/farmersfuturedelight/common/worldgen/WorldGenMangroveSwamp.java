/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraftforge.event.terraingen.DecorateBiomeEvent$Decorate$EventType
 *  net.minecraftforge.event.terraingen.TerrainGen
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import net.minecraftforge.event.terraingen.TerrainGen;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDBiomes;
import xy177.farmersfuturedelight.common.worldgen.WorldGenMangroveTree;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class WorldGenMangroveSwamp {
    private WorldGenMangroveSwamp() {
    }

    public static void generate(World world, int chunkX, int chunkZ) {
        BlockPos origin;
        if (!FFDConfig.legacyMangroveSwampGeneration && !FFDHeightHooks.isExtended(world) || !WorldGenMangroveSwamp.containsSwamp(world, chunkX, chunkZ)) {
            return;
        }
        Random random = new Random(world.func_72905_C() ^ 0x28929A6589DB3CA9L ^ (long)chunkX * 341873128712L ^ (long)chunkZ * 132897987541L);
        if (!TerrainGen.decorate((World)world, (Random)random, (BlockPos)(origin = new BlockPos(chunkX << 4, 0, chunkZ << 4)), (DecorateBiomeEvent.Decorate.EventType)DecorateBiomeEvent.Decorate.EventType.TREE)) {
            return;
        }
        int startX = origin.func_177958_n() + 8;
        int startZ = origin.func_177952_p() + 8;
        for (int attempt = 0; attempt < 25; ++attempt) {
            int z;
            int x = startX + random.nextInt(16);
            BlockPos base = new BlockPos(x, world.func_189649_b(x, z = startZ + random.nextInt(16)), z);
            if (world.func_180494_b(base) != FFDBiomes.MANGROVE_SWAMP) continue;
            int depth = 0;
            while (depth <= 5 && !world.func_180495_p(base.func_177977_b()).func_185904_a().func_76230_c() && base.func_177956_o() > FFDHeightHooks.minY(world)) {
                if (world.func_180495_p(base = base.func_177977_b()).func_185904_a() != Material.field_151586_h) continue;
                ++depth;
            }
            if (depth > 5) continue;
            WorldGenMangroveTree.generate(world, random, base, random.nextFloat() < 0.85f);
        }
    }

    private static boolean containsSwamp(World world, int chunkX, int chunkZ) {
        int mangroveId = Biome.func_185362_a((Biome)FFDBiomes.MANGROVE_SWAMP);
        for (int dx = 0; dx <= 1; ++dx) {
            for (int dz = 0; dz <= 1; ++dz) {
                Chunk chunk = world.func_72863_F().func_186026_b(chunkX + dx, chunkZ + dz);
                if (chunk == null) continue;
                for (byte id : chunk.func_76605_m()) {
                    if ((id & 0xFF) != mangroveId) continue;
                    return true;
                }
            }
        }
        return false;
    }
}

