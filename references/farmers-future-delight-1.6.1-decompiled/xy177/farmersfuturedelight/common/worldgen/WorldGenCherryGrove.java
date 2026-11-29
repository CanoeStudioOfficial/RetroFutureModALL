/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.gen.NoiseGeneratorPerlin
 *  net.minecraftforge.event.terraingen.DecorateBiomeEvent$Decorate$EventType
 *  net.minecraftforge.event.terraingen.TerrainGen
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.Random;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.NoiseGeneratorPerlin;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import net.minecraftforge.event.terraingen.TerrainGen;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.block.BlockPinkPetals;
import xy177.farmersfuturedelight.common.registry.FFDBiomes;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.worldgen.BeeNestTreeGeneration;
import xy177.farmersfuturedelight.common.worldgen.WorldGenCherryTree;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class WorldGenCherryGrove {
    private static final NoiseGeneratorPerlin FLOWER_PATCH_NOISE = new NoiseGeneratorPerlin(new Random(2345L), 1);

    private WorldGenCherryGrove() {
    }

    public static void generate(World world, int chunkX, int chunkZ) {
        if (!FFDConfig.legacyCherryGroveGeneration && !FFDHeightHooks.isExtended(world) || !WorldGenCherryGrove.hasCherryGrove(world, chunkX, chunkZ)) {
            return;
        }
        int startX = (chunkX << 4) + 8;
        int startZ = (chunkZ << 4) + 8;
        BlockPos chunkOrigin = new BlockPos(chunkX << 4, 0, chunkZ << 4);
        Random random = new Random(world.func_72905_C() ^ 0xA33EA7D5919B993L ^ (long)chunkX * 341873128712L ^ (long)chunkZ * 132897987541L);
        if (TerrainGen.decorate((World)world, (Random)random, (BlockPos)chunkOrigin, (DecorateBiomeEvent.Decorate.EventType)DecorateBiomeEvent.Decorate.EventType.FLOWERS)) {
            int patches = FLOWER_PATCH_NOISE.func_151601_a((double)startX / 200.0, (double)startZ / 200.0) < -0.8 ? 5 : 10;
            for (int patch = 0; patch < patches; ++patch) {
                BlockPos center = WorldGenCherryGrove.randomSurface(world, random, startX, startZ);
                if (world.func_180494_b(center) != FFDBiomes.CHERRY_GROVE) continue;
                WorldGenCherryGrove.placePetals(world, random, center);
            }
        }
        if (!TerrainGen.decorate((World)world, (Random)random, (BlockPos)chunkOrigin, (DecorateBiomeEvent.Decorate.EventType)DecorateBiomeEvent.Decorate.EventType.TREE)) {
            return;
        }
        int attempts = random.nextInt(10) == 0 ? 11 : 10;
        for (int attempt = 0; attempt < attempts; ++attempt) {
            BlockPos pos = WorldGenCherryGrove.randomSurface(world, random, startX, startZ);
            if (world.func_180494_b(pos) != FFDBiomes.CHERRY_GROVE) continue;
            BeeNestTreeGeneration.generate(WorldGenCherryTree.INSTANCE, world, random, pos, 0.05f);
        }
    }

    private static boolean hasCherryGrove(World world, int chunkX, int chunkZ) {
        int biomeId = Biome.func_185362_a((Biome)FFDBiomes.CHERRY_GROVE);
        if (biomeId < 0) {
            return false;
        }
        for (int dx = 0; dx < 2; ++dx) {
            for (int dz = 0; dz < 2; ++dz) {
                Chunk chunk = world.func_72863_F().func_186026_b(chunkX + dx, chunkZ + dz);
                if (chunk == null) continue;
                for (byte id : chunk.func_76605_m()) {
                    if ((id & 0xFF) != biomeId) continue;
                    return true;
                }
            }
        }
        return false;
    }

    private static BlockPos randomSurface(World world, Random random, int startX, int startZ) {
        int x = startX + random.nextInt(16);
        int z = startZ + random.nextInt(16);
        return new BlockPos(x, world.func_189649_b(x, z), z);
    }

    private static void placePetals(World world, Random random, BlockPos center) {
        for (int attempt = 0; attempt < 96; ++attempt) {
            IBlockState state;
            BlockPos pos = center.func_177982_a(random.nextInt(7) - random.nextInt(7), random.nextInt(3) - random.nextInt(3), random.nextInt(7) - random.nextInt(7));
            if (!world.func_175623_d(pos) || world.func_180494_b(pos) != FFDBiomes.CHERRY_GROVE || !FFDBlocks.PINK_PETALS.func_180671_f(world, pos, state = FFDBlocks.PINK_PETALS.func_176223_P().func_177226_a((IProperty)BlockPinkPetals.FACING, (Comparable)EnumFacing.func_176731_b((int)random.nextInt(4))).func_177226_a((IProperty)BlockPinkPetals.AMOUNT, (Comparable)Integer.valueOf(1 + random.nextInt(4))))) continue;
            world.func_180501_a(pos, state, 18);
        }
    }
}

