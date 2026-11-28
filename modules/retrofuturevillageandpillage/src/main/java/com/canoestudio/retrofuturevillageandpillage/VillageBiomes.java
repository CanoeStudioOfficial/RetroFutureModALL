package com.canoestudio.retrofuturevillageandpillage;

import com.canoestudio.retrofuturecore.common.RFCConfig;
import com.canoestudio.retrofuturecore.common.registry.RFCBiomes;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class VillageBiomes {
    public static final Biome BAMBOO_JUNGLE =
            RFCBiomes.BAMBOO_JUNGLE;

    private VillageBiomes() {
    }

    @SubscribeEvent
    public static void register(RegistryEvent.Register<Biome> event) {
        if (RFCConfig.bambooMode != RFCConfig.FeatureMode.DISABLED) {
            event.getRegistry().register(BAMBOO_JUNGLE);
            BiomeDictionary.addTypes(BAMBOO_JUNGLE, BiomeDictionary.Type.JUNGLE,
                    BiomeDictionary.Type.FOREST, BiomeDictionary.Type.HOT,
                    BiomeDictionary.Type.WET);
        }
    }
}
