package com.canoestudio.retrofuturecore.common.worldgen;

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
import com.canoestudio.retrofuturecore.common.registry.RFCBiomes;

public final class MapGenRFCPillagerOutpost extends MapGenStructure {
    private static final int SPACING = 32;
    private static final int SEPARATION = 8;
    private static final int SALT = 165745296;

    @Override
    public String getStructureName() {
        return "RFCPillagerOutpost";
    }

    @Override
    protected boolean canSpawnStructureAtCoords(int chunkX, int chunkZ) {
        if (!com.canoestudio.retrofuturecore.api.village
                .VillageContentSupport.available()) {
            return false;
        }
        int regionX = Math.floorDiv(chunkX, SPACING);
        int regionZ = Math.floorDiv(chunkZ, SPACING);
        Random placement = new Random((long) regionX * 341873128712L + (long) regionZ * 132897987541L + world.getSeed() + SALT);
        int candidateX = regionX * SPACING + placement.nextInt(SPACING - SEPARATION);
        int candidateZ = regionZ * SPACING + placement.nextInt(SPACING - SEPARATION);
        if (candidateX != chunkX || candidateZ != chunkZ) return false;
        Random frequency = new Random((long) ((chunkX >> 4) ^ (chunkZ >> 4) << 4) ^ world.getSeed());
        frequency.nextInt();
        if (frequency.nextInt(5) != 0) return false;
        for (int nearbyX = chunkX - 10; nearbyX <= chunkX + 10; nearbyX++) {
            for (int nearbyZ = chunkZ - 10; nearbyZ <= chunkZ + 10; nearbyZ++) {
                if (RFCModernVillageGenerator.isPlacementChunk(world.getSeed(), nearbyX, nearbyZ)) return false;
            }
        }
        Biome biome = world.getBiomeProvider().getBiome(new BlockPos(chunkX * 16 + 8, 0, chunkZ * 16 + 8));
        return biome == Biomes.DESERT || biome == Biomes.PLAINS || biome == Biomes.SAVANNA
                || biome == Biomes.ICE_PLAINS || biome == Biomes.TAIGA || biome == RFCBiomes.GROVE
                || biome == RFCBiomes.MEADOW || BiomeDictionary.hasType(biome, BiomeDictionary.Type.MOUNTAIN);
    }

    @Override
    protected StructureStart getStructureStart(int chunkX, int chunkZ) {
        WorldServer server = (WorldServer) world;
        IntBinaryOperator heights = RFCStructureTerrain.heights(server);
        if (heights == null) throw new IllegalArgumentException("Unsupported outpost terrain generator");
        return new RFCJigsawStructureStart(server, rand, chunkX, chunkZ,
                new ResourceLocation(com.canoestudio.retrofuturecore.api.village
                        .VillageContentSupport.MODID, "pillager_outpost/base_plates"),
                7, getStructureName(), heights, false);
    }

    @Override
    public BlockPos getNearestStructurePos(World level, BlockPos position, boolean unexplored) {
        world = level;
        return findNearestStructurePosBySpacing(level, this, position, SPACING, SEPARATION, SALT, false, 100, unexplored);
    }

    int addTerrain(int chunkX, int chunkZ, RFCStructureBeard.Builder builder) {
        for (int nearbyX = chunkX - range; nearbyX <= chunkX + range; nearbyX++) {
            for (int nearbyZ = chunkZ - range; nearbyZ <= chunkZ + range; nearbyZ++) {
                StructureStart start = structureMap.get(ChunkPos.asLong(nearbyX, nearbyZ));
                if (start instanceof RFCJigsawStructureStart) ((RFCJigsawStructureStart) start).addTerrain(builder);
            }
        }
        return range;
    }
}
