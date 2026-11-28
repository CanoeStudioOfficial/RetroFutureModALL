package com.canoestudio.retrofutureupdateaquatic;

import com.canoestudio.retrofuturecore.common.biome.BiomeModernOcean;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class AquaticBiomes {
    public static final BiomeModernOcean WARM_OCEAN = ocean(
            "warm_ocean", "Warm Ocean", BiomeModernOcean.Type.WARM, 0x43D5EE, 0x041F33);
    public static final BiomeModernOcean LUKEWARM_OCEAN = ocean(
            "lukewarm_ocean", "Lukewarm Ocean", BiomeModernOcean.Type.LUKEWARM,
            0x45ADF2, 0x041633);
    public static final BiomeModernOcean COLD_OCEAN = ocean(
            "cold_ocean", "Cold Ocean", BiomeModernOcean.Type.COLD, 0x3D57D6, 0x050533);
    public static final BiomeModernOcean FROZEN_OCEAN = ocean(
            "frozen_ocean", "Frozen Ocean", BiomeModernOcean.Type.FROZEN, 0x3938C9, 0x050533);
    public static final BiomeModernOcean DEEP_LUKEWARM_OCEAN = ocean(
            "deep_lukewarm_ocean", "Deep Lukewarm Ocean",
            BiomeModernOcean.Type.DEEP_LUKEWARM, 0x45ADF2, 0x041633);
    public static final BiomeModernOcean DEEP_COLD_OCEAN = ocean(
            "deep_cold_ocean", "Deep Cold Ocean", BiomeModernOcean.Type.DEEP_COLD,
            0x3D57D6, 0x050533);
    public static final BiomeModernOcean DEEP_FROZEN_OCEAN = ocean(
            "deep_frozen_ocean", "Deep Frozen Ocean", BiomeModernOcean.Type.DEEP_FROZEN,
            0x3938C9, 0x050533);
    public static final Biome[] OCEANS = {
            WARM_OCEAN, LUKEWARM_OCEAN, COLD_OCEAN, FROZEN_OCEAN,
            DEEP_LUKEWARM_OCEAN, DEEP_COLD_OCEAN, DEEP_FROZEN_OCEAN
    };

    private AquaticBiomes() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void register(RegistryEvent.Register<Biome> event) {
        event.getRegistry().registerAll(OCEANS);
        BiomeDictionary.addTypes(WARM_OCEAN, BiomeDictionary.Type.OCEAN,
                BiomeDictionary.Type.HOT, BiomeDictionary.Type.WET);
        BiomeDictionary.addTypes(LUKEWARM_OCEAN, BiomeDictionary.Type.OCEAN,
                BiomeDictionary.Type.WET);
        BiomeDictionary.addTypes(COLD_OCEAN, BiomeDictionary.Type.OCEAN,
                BiomeDictionary.Type.COLD, BiomeDictionary.Type.WET);
        BiomeDictionary.addTypes(FROZEN_OCEAN, BiomeDictionary.Type.OCEAN,
                BiomeDictionary.Type.COLD, BiomeDictionary.Type.SNOWY,
                BiomeDictionary.Type.WET);
        BiomeDictionary.addTypes(DEEP_LUKEWARM_OCEAN, BiomeDictionary.Type.OCEAN,
                BiomeDictionary.Type.WET);
        BiomeDictionary.addTypes(DEEP_COLD_OCEAN, BiomeDictionary.Type.OCEAN,
                BiomeDictionary.Type.COLD, BiomeDictionary.Type.WET);
        BiomeDictionary.addTypes(DEEP_FROZEN_OCEAN, BiomeDictionary.Type.OCEAN,
                BiomeDictionary.Type.COLD, BiomeDictionary.Type.SNOWY,
                BiomeDictionary.Type.WET);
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

    private static BiomeModernOcean ocean(String name, String display,
                                           BiomeModernOcean.Type type,
                                           int waterColor, int fogColor) {
        return new BiomeModernOcean(Tags.MOD_ID, name, display, type, waterColor, fogColor);
    }
}
