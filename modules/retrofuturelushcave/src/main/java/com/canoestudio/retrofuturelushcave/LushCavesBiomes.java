package com.canoestudio.retrofuturelushcave;

import com.canoestudio.retrofuturecore.common.registry.RFCBiomes;
import net.minecraft.world.biome.Biome;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class LushCavesBiomes {
    private LushCavesBiomes() {
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void register(RegistryEvent.Register<Biome> event) {
        event.getRegistry().registerAll(RFCBiomes.MOUNTAIN_BIOMES);
        BiomeDictionary.addTypes(RFCBiomes.MEADOW, BiomeDictionary.Type.MOUNTAIN,
                BiomeDictionary.Type.PLAINS, BiomeDictionary.Type.LUSH);
        BiomeDictionary.addTypes(RFCBiomes.GROVE, BiomeDictionary.Type.MOUNTAIN,
                BiomeDictionary.Type.FOREST, BiomeDictionary.Type.CONIFEROUS,
                BiomeDictionary.Type.COLD, BiomeDictionary.Type.SNOWY);
        BiomeDictionary.addTypes(RFCBiomes.SNOWY_SLOPES, BiomeDictionary.Type.MOUNTAIN,
                BiomeDictionary.Type.COLD, BiomeDictionary.Type.SNOWY,
                BiomeDictionary.Type.SPARSE);
        BiomeDictionary.addTypes(RFCBiomes.JAGGED_PEAKS, BiomeDictionary.Type.MOUNTAIN,
                BiomeDictionary.Type.COLD, BiomeDictionary.Type.SNOWY,
                BiomeDictionary.Type.SPARSE);
        BiomeDictionary.addTypes(RFCBiomes.FROZEN_PEAKS, BiomeDictionary.Type.MOUNTAIN,
                BiomeDictionary.Type.COLD, BiomeDictionary.Type.SNOWY,
                BiomeDictionary.Type.SPARSE);
        BiomeDictionary.addTypes(RFCBiomes.STONY_PEAKS, BiomeDictionary.Type.MOUNTAIN,
                BiomeDictionary.Type.HOT, BiomeDictionary.Type.DRY,
                BiomeDictionary.Type.SPARSE);
    }

    @SubscribeEvent
    public static void remapLegacyIds(RegistryEvent.MissingMappings<Biome> event) {
        for (RegistryEvent.MissingMappings.Mapping<Biome> mapping : event.getAllMappings()) {
            if (!"farmers_future_delight".equals(mapping.key.getNamespace())
                    && !"retrofuturecore".equals(mapping.key.getNamespace())) {
                continue;
            }
            Biome target = ForgeRegistries.BIOMES.getValue(
                    new ResourceLocation(Tags.MOD_ID, mapping.key.getPath()));
            if (target != null) {
                mapping.remap(target);
            }
        }
    }
}
