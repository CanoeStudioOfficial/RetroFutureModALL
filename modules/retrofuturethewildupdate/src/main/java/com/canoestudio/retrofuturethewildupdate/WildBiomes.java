package com.canoestudio.retrofuturethewildupdate;

import com.canoestudio.retrofuturethewildupdate.biome.WildMangroveSwampBiome;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.common.BiomeManager;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class WildBiomes {
    public static final Biome MANGROVE_SWAMP =
            new WildMangroveSwampBiome();

    private WildBiomes() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void register(RegistryEvent.Register<Biome> event) {
        for (Biome biome : event.getRegistry()) {
            ResourceLocation id = biome.getRegistryName();
            if (id != null && id.getPath().contains("mangrove")
                    && !Tags.MOD_ID.equals(id.getNamespace())) {
                return;
            }
        }
        event.getRegistry().register(MANGROVE_SWAMP);
        BiomeDictionary.addTypes(MANGROVE_SWAMP, BiomeDictionary.Type.WET,
                BiomeDictionary.Type.SWAMP, BiomeDictionary.Type.HOT,
                BiomeDictionary.Type.JUNGLE);
        BiomeManager.addBiome(BiomeManager.BiomeType.WARM,
                new BiomeManager.BiomeEntry(MANGROVE_SWAMP, 12));
        BiomeManager.addSpawnBiome(MANGROVE_SWAMP);
    }
}
