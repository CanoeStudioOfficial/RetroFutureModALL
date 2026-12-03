package com.canoestudio.retrofuturelushcave.world.deep;

import net.minecraft.init.Biomes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.DimensionType;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.biome.BiomeProviderSingle;
import net.minecraft.world.gen.IChunkGenerator;

public final class RFCWorldProviderDeepCaves extends WorldProvider {
    @Override
    protected void init() {
        biomeProvider = new BiomeProviderSingle(Biomes.PLAINS);
        hasSkyLight = false;
    }

    @Override
    public IChunkGenerator createChunkGenerator() {
        return new RFCChunkGeneratorDeepCaves(world);
    }

    @Override
    public DimensionType getDimensionType() {
        return RFCDeepCaves.type();
    }

    @Override
    public BlockPos getSpawnCoordinate() {
        return RFCDeepCaves.ENTRANCE;
    }

    @Override
    public String getSaveFolder() {
        return "RFC_Deep_Caves";
    }

    @Override
    public int getActualHeight() {
        return RFCDeepCaves.TOP + 1;
    }

    @Override
    public int getHeight() {
        return getActualHeight();
    }

    @Override
    public boolean isSurfaceWorld() {
        return false;
    }

    @Override
    public boolean canRespawnHere() {
        return false;
    }
}
