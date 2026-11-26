package com.canoestudio.retrofuturecore.common.biome;

import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeHell;

import com.canoestudio.retrofuturecore.RetrofutureCore;

public class BiomeWarpedForest extends BiomeHell {
    public BiomeWarpedForest() {
        super(new Biome.BiomeProperties("Warped Forest")
                .setTemperature(2.0F)
                .setRainfall(0.0F)
                .setRainDisabled());
        setRegistryName(RetrofutureCore.MODID, "warped_forest");
    }
}
