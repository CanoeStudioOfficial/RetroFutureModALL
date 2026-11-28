package com.canoestudio.retrofuturecore.common.biome;

import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeHell;

import com.canoestudio.retrofuturecore.RetrofutureCore;

public class BiomeCrimsonForest extends BiomeHell {
    public BiomeCrimsonForest() {
        super(new Biome.BiomeProperties("Crimson Forest")
                .setTemperature(2.0F)
                .setRainfall(0.0F)
                .setRainDisabled());
        setRegistryName(com.canoestudio.retrofuturecore.api.netherupdate
                .NetherUpdateContentSupport.MODID, "crimson_forest");
    }
}
