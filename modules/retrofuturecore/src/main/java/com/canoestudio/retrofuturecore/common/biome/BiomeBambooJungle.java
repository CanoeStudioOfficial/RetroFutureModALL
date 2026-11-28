package com.canoestudio.retrofuturecore.common.biome;

import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeJungle;
import com.canoestudio.retrofuturecore.RetrofutureCore;

public final class BiomeBambooJungle extends BiomeJungle {
    public BiomeBambooJungle() {
        super(false, new Biome.BiomeProperties("Bamboo Jungle")
                .setTemperature(0.95F)
                .setRainfall(0.9F)
                .setWaterColor(0x3F76E4));
        setRegistryName(com.canoestudio.retrofuturecore.api.village.VillageContentSupport.MODID, "bamboo_jungle");
    }
}
