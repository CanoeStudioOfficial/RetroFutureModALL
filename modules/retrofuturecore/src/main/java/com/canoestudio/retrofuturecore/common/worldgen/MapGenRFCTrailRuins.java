package com.canoestudio.retrofuturecore.common.worldgen;

import java.util.Random;
import java.util.function.IntBinaryOperator;

import net.minecraft.init.Biomes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.gen.structure.StructureStart;

public final class MapGenRFCTrailRuins extends MapGenStructure {
    private static final String NAME = "RFCTrailRuins";
    private static final ResourceLocation START_POOL =
            new ResourceLocation("minecraft:trail_ruins/tower");
    private static final int SPACING = 34;
    private static final int SEPARATION = 8;
    private static final int SALT = 83469867;

    public MapGenRFCTrailRuins() {
        range = 7;
    }

    @Override
    public String getStructureName() {
        return NAME;
    }

    @Override
    protected boolean canSpawnStructureAtCoords(int chunkX, int chunkZ) {
        int regionX = Math.floorDiv(chunkX, SPACING);
        int regionZ = Math.floorDiv(chunkZ, SPACING);
        Random placement = new Random(world.getSeed()
                + (long) regionX * 341873128712L
                + (long) regionZ * 132897987541L + SALT);
        if (chunkX != regionX * SPACING + placement.nextInt(26)
                || chunkZ != regionZ * SPACING
                + placement.nextInt(26)) {
            return false;
        }
        Biome biome = world.getBiomeProvider().getBiome(
                new BlockPos(chunkX * 16 + 8, 0, chunkZ * 16 + 8));
        return biome == Biomes.DESERT
                || biome == Biomes.FOREST
                || biome == Biomes.BIRCH_FOREST
                || biome == Biomes.ROOFED_FOREST
                || biome == Biomes.TAIGA
                || biome == Biomes.SWAMPLAND
                || biome == Biomes.JUNGLE
                || biome == Biomes.JUNGLE_HILLS
                || biome == Biomes.JUNGLE_EDGE
                || biome == Biomes.MUTATED_JUNGLE
                || biome == Biomes.MUTATED_JUNGLE_EDGE
                || biome == Biomes.MUTATED_BIRCH_FOREST
                || biome == Biomes.MUTATED_FOREST;
    }

    @Override
    protected StructureStart getStructureStart(int chunkX, int chunkZ) {
        WorldServer server = (WorldServer) world;
        IntBinaryOperator heights = RFCStructureTerrain.heights(server);
        if (heights == null) {
            return new RFCJigsawStructureStart();
        }
        int height = heights.applyAsInt(
                chunkX * 16 + 8, chunkZ * 16 + 8) - 15 + 1;
        try {
            return new RFCJigsawStructureStart(server, rand,
                    chunkX, chunkZ, START_POOL, 7, NAME,
                    height, 128);
        } catch (IllegalArgumentException invalidTemplate) {
            return new RFCJigsawStructureStart();
        }
    }

    @Override
    public BlockPos getNearestStructurePos(World level,
                                           BlockPos position,
                                           boolean unexplored) {
        world = level;
        return findNearestStructurePosBySpacing(level, this,
                position, SPACING, SEPARATION, SALT,
                false, 100, unexplored);
    }

    int addTerrain(int chunkX, int chunkZ,
                   RFCStructureBeard.Builder builder) {
        for (int nearbyX = chunkX - range;
                nearbyX <= chunkX + range; nearbyX++) {
            for (int nearbyZ = chunkZ - range;
                    nearbyZ <= chunkZ + range; nearbyZ++) {
                StructureStart start = structureMap.get(
                        net.minecraft.util.math.ChunkPos.asLong(
                                nearbyX, nearbyZ));
                if (start instanceof RFCJigsawStructureStart) {
                    ((RFCJigsawStructureStart) start)
                            .addTerrain(builder);
                }
            }
        }
        return range;
    }
}
