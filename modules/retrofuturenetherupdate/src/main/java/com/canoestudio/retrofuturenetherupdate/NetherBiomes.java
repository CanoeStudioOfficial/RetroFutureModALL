package com.canoestudio.retrofuturenetherupdate;

import com.canoestudio.retrofuturecore.common.RFCConfig;
import com.canoestudio.retrofuturecore.common.registry.RFCBiomes;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class NetherBiomes {
    private NetherBiomes() {
    }

    @SubscribeEvent
    public static void register(RegistryEvent.Register<Biome> event) {
        if (RFCConfig.crimsonMode != RFCConfig.FeatureMode.DISABLED) {
            event.getRegistry().register(RFCBiomes.CRIMSON_FOREST);
            BiomeDictionary.addTypes(RFCBiomes.CRIMSON_FOREST,
                    BiomeDictionary.Type.NETHER, BiomeDictionary.Type.HOT,
                    BiomeDictionary.Type.DRY, BiomeDictionary.Type.SPOOKY);
        }
        if (RFCConfig.warpedMode != RFCConfig.FeatureMode.DISABLED) {
            event.getRegistry().register(RFCBiomes.WARPED_FOREST);
            BiomeDictionary.addTypes(RFCBiomes.WARPED_FOREST,
                    BiomeDictionary.Type.NETHER, BiomeDictionary.Type.HOT,
                    BiomeDictionary.Type.DRY, BiomeDictionary.Type.SPOOKY);
        }
    }
}
