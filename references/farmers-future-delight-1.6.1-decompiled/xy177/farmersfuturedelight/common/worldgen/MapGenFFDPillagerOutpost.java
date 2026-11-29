/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.init.Biomes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.gen.structure.MapGenStructure
 *  net.minecraft.world.gen.structure.StructureStart
 *  net.minecraftforge.common.BiomeDictionary
 *  net.minecraftforge.common.BiomeDictionary$Type
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.Random;
import java.util.function.IntBinaryOperator;
import net.minecraft.init.Biomes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.gen.structure.StructureStart;
import net.minecraftforge.common.BiomeDictionary;
import xy177.farmersfuturedelight.common.registry.FFDBiomes;
import xy177.farmersfuturedelight.common.worldgen.FFDJigsawStructureStart;
import xy177.farmersfuturedelight.common.worldgen.FFDModernVillageGenerator;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureBeard;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureTerrain;

public final class MapGenFFDPillagerOutpost
extends MapGenStructure {
    private static final int SPACING = 32;
    private static final int SEPARATION = 8;
    private static final int SALT = 165745296;

    public String func_143025_a() {
        return "FFDPillagerOutpost";
    }

    protected boolean func_75047_a(int chunkX, int chunkZ) {
        int regionX = Math.floorDiv(chunkX, 32);
        int regionZ = Math.floorDiv(chunkZ, 32);
        Random placement = new Random((long)regionX * 341873128712L + (long)regionZ * 132897987541L + this.field_75039_c.func_72905_C() + 165745296L);
        int candidateX = regionX * 32 + placement.nextInt(24);
        int candidateZ = regionZ * 32 + placement.nextInt(24);
        if (candidateX != chunkX || candidateZ != chunkZ) {
            return false;
        }
        Random frequency = new Random((long)(chunkX >> 4 ^ chunkZ >> 4 << 4) ^ this.field_75039_c.func_72905_C());
        frequency.nextInt();
        if (frequency.nextInt(5) != 0) {
            return false;
        }
        for (int nearbyX = chunkX - 10; nearbyX <= chunkX + 10; ++nearbyX) {
            for (int nearbyZ = chunkZ - 10; nearbyZ <= chunkZ + 10; ++nearbyZ) {
                if (!FFDModernVillageGenerator.isPlacementChunk(this.field_75039_c.func_72905_C(), nearbyX, nearbyZ)) continue;
                return false;
            }
        }
        Biome biome = this.field_75039_c.func_72959_q().func_180631_a(new BlockPos(chunkX * 16 + 8, 0, chunkZ * 16 + 8));
        return biome == Biomes.field_76769_d || biome == Biomes.field_76772_c || biome == Biomes.field_150588_X || biome == Biomes.field_76774_n || biome == Biomes.field_76768_g || biome == FFDBiomes.GROVE || biome == FFDBiomes.MEADOW || BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.MOUNTAIN);
    }

    protected StructureStart func_75049_b(int chunkX, int chunkZ) {
        WorldServer server = (WorldServer)this.field_75039_c;
        IntBinaryOperator heights = FFDStructureTerrain.heights(server);
        if (heights == null) {
            throw new IllegalArgumentException("Unsupported outpost terrain generator");
        }
        return new FFDJigsawStructureStart(server, this.field_75038_b, chunkX, chunkZ, new ResourceLocation("farmers_future_delight", "pillager_outpost/base_plates"), 7, this.func_143025_a(), heights, false);
    }

    public BlockPos func_180706_b(World level, BlockPos position, boolean unexplored) {
        this.field_75039_c = level;
        return MapGenFFDPillagerOutpost.func_191069_a((World)level, (MapGenStructure)this, (BlockPos)position, (int)32, (int)8, (int)165745296, (boolean)false, (int)100, (boolean)unexplored);
    }

    void addTerrain(int chunkX, int chunkZ, FFDStructureBeard.Builder builder) {
        for (int nearbyX = chunkX - this.field_75040_a; nearbyX <= chunkX + this.field_75040_a; ++nearbyX) {
            for (int nearbyZ = chunkZ - this.field_75040_a; nearbyZ <= chunkZ + this.field_75040_a; ++nearbyZ) {
                StructureStart start = (StructureStart)this.field_75053_d.get(ChunkPos.func_77272_a((int)nearbyX, (int)nearbyZ));
                if (!(start instanceof FFDJigsawStructureStart)) continue;
                ((FFDJigsawStructureStart)start).addTerrain(builder);
            }
        }
    }
}

