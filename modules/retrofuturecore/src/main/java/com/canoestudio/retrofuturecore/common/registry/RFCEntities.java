package com.canoestudio.retrofuturecore.common.registry;

import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;

import net.minecraft.block.material.Material;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.init.Biomes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.common.util.EnumHelper;

import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.api.lushcave.LushCavesContentSupport;
import com.canoestudio.retrofuturecore.common.RFCCompat;
import com.canoestudio.retrofuturecore.common.RFCConfig;
import com.canoestudio.retrofuturecore.common.entity.EntityGoat;
import com.canoestudio.retrofuturecore.common.entity.EntityGlowSquid;
import com.canoestudio.retrofuturecore.api.village.VillageContentSupport;

public final class RFCEntities {
    public static final EnumCreatureType UNDERGROUND_WATER_CREATURE =
            EnumHelper.addCreatureType("RFC_UNDERGROUND_WATER_CREATURE",
                    EntityGlowSquid.class, 5, Material.WATER, true, false);
    public static final ResourceLocation GLOW_SQUID_ID =
            new ResourceLocation(LushCavesContentSupport.MODID, "glow_squid");
    public static final ResourceLocation AXOLOTL_ID =
            new ResourceLocation(LushCavesContentSupport.MODID, "axolotl");
    public static final ResourceLocation GOAT_ID =
            new ResourceLocation(LushCavesContentSupport.MODID, "goat");
    public static final ResourceLocation BEE_ID =
            new ResourceLocation(
                    com.canoestudio.retrofuturecore.api.buzzybees
                            .BuzzyBeesContentSupport.MODID,
                    "bee");
    public static final ResourceLocation PHANTOM_ID =
            new ResourceLocation(RetrofutureCore.MODID, "phantom");
    public static final ResourceLocation GLOW_ITEM_FRAME_ID =
            new ResourceLocation(LushCavesContentSupport.MODID, "glow_item_frame");
    private static final String NETHER_UPDATE = com.canoestudio.retrofuturecore.api.netherupdate
            .NetherUpdateContentSupport.MODID;
    public static final ResourceLocation PIGLIN_ID = new ResourceLocation(NETHER_UPDATE, "piglin");
    public static final ResourceLocation PIGLIN_BRUTE_ID =
            new ResourceLocation(NETHER_UPDATE, "piglin_brute");
    public static final ResourceLocation STRIDER_ID =
            new ResourceLocation(NETHER_UPDATE, "strider");
    public static final ResourceLocation HOGLIN_ID =
            new ResourceLocation(NETHER_UPDATE, "hoglin");
    public static final ResourceLocation ZOGLIN_ID =
            new ResourceLocation(NETHER_UPDATE, "zoglin");
    public static final ResourceLocation CAT_ID =
            new ResourceLocation(VillageContentSupport.MODID, "cat");
    public static final ResourceLocation FOX_ID =
            new ResourceLocation(VillageContentSupport.MODID, "fox");
    public static final ResourceLocation PANDA_ID =
            new ResourceLocation(VillageContentSupport.MODID, "panda");
    public static final ResourceLocation PILLAGER_ID =
            new ResourceLocation(VillageContentSupport.MODID, "pillager");
    public static final ResourceLocation RAVAGER_ID =
            new ResourceLocation(VillageContentSupport.MODID, "ravager");
    public static final ResourceLocation WANDERING_TRADER_ID =
            new ResourceLocation(VillageContentSupport.MODID, "wandering_trader");
    public static final ResourceLocation TRADER_LLAMA_ID =
            new ResourceLocation(VillageContentSupport.MODID, "trader_llama");
    public static final ResourceLocation CROSSBOW_ARROW_ID =
            new ResourceLocation(VillageContentSupport.MODID, "crossbow_arrow");
    private RFCEntities() {
    }

    public static void registerSpawns() {
        registerSquidSpawns();
    }

    public static boolean isGlowSquidEnabled() {
        return RFCCompat.isEnabled(RFCConfig.glowSquidMode, RFCCompat.Feature.GLOW_SQUID);
    }

    public static boolean isAxolotlEnabled() {
        return RFCItems.isAxolotlEnabled();
    }

    public static boolean isGoatEnabled() {
        return RFCItems.isGoatEnabled();
    }

    public static boolean isPhantomEnabled() {
        return RFCItems.isPhantomEnabled();
    }

    public static boolean isLocalGlowSquidEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.glowSquidMode,
                RFCCompat.Feature.GLOW_SQUID, GLOW_SQUID_ID, "glow_squid");
    }

    public static boolean isLocalAxolotlEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.axolotlMode,
                RFCCompat.Feature.AXOLOTL, AXOLOTL_ID, "axolotl");
    }

    public static boolean isLocalGoatEnabled() {
        return RFCCompat.isEnabled(RFCConfig.goatMode);
    }

    public static boolean isLocalBeeEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.honeyMode,
                RFCCompat.Feature.HONEY, BEE_ID, "bee");
    }

    public static boolean isLocalPhantomEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.phantomMode,
                RFCCompat.Feature.PHANTOM, PHANTOM_ID, "phantom");
    }

    public static boolean isLocalGlowItemFrameEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.glowItemFrameMode,
                RFCCompat.Feature.GLOW_ITEM_FRAME, GLOW_ITEM_FRAME_ID,
                "glow_item_frame");
    }

    public static boolean isLocalCatEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.catMode,
                RFCCompat.Feature.CAT, CAT_ID, "cat");
    }

    public static boolean isLocalWanderingTraderEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.wanderingTraderMode,
                RFCCompat.Feature.WANDERING_TRADER, WANDERING_TRADER_ID,
                "wandering_trader");
    }

    public static boolean isLocalTraderLlamaEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.wanderingTraderMode,
                RFCCompat.Feature.WANDERING_TRADER, TRADER_LLAMA_ID, "trader_llama");
    }

    public static boolean isLocalFoxEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.foxMode,
                RFCCompat.Feature.FOX, FOX_ID, "fox");
    }

    public static boolean isLocalPandaEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.pandaMode,
                RFCCompat.Feature.PANDA, PANDA_ID, "panda");
    }

    public static boolean isLocalPillagerEnabled() {
        return RFCItems.isLocalCrossbowEnabled()
                && RFCCompat.isLocalEntityEnabled(RFCConfig.pillagerMode,
                RFCCompat.Feature.PILLAGER, PILLAGER_ID, "pillager");
    }

    public static boolean isLocalRavagerEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.ravagerMode,
                RFCCompat.Feature.RAVAGER, RAVAGER_ID, "ravager");
    }

    public static boolean isLocalPiglinEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.piglinMode, RFCCompat.Feature.PIGLIN, PIGLIN_ID, "piglin");
    }

    public static boolean isLocalPiglinBruteEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.piglinBruteMode, RFCCompat.Feature.PIGLIN_BRUTE, PIGLIN_BRUTE_ID, "piglin_brute");
    }

    public static boolean isLocalStriderEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.striderMode,
                RFCCompat.Feature.STRIDER, STRIDER_ID, "strider");
    }

    public static boolean isLocalHoglinEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.hoglinMode,
                RFCCompat.Feature.HOGLIN, HOGLIN_ID, "hoglin");
    }

    public static boolean isLocalZoglinEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.zoglinMode,
                RFCCompat.Feature.ZOGLIN, ZOGLIN_ID, "zoglin");
    }

    private static void registerSquidSpawns() {
        for (Biome biome : net.minecraftforge.fml.common.registry.ForgeRegistries.BIOMES) {
            ResourceLocation id = biome.getRegistryName();
            if (id == null || !("minecraft".equals(id.getNamespace())
                    || RetrofutureCore.MODID.equals(id.getNamespace()))) {
                continue;
            }
            EntityRegistry.removeSpawn(EntitySquid.class, EnumCreatureType.WATER_CREATURE, biome);
            Set<BiomeDictionary.Type> types = BiomeDictionary.getTypes(biome);
            String path = id.getPath().toLowerCase(Locale.ROOT);
            if (types.contains(BiomeDictionary.Type.RIVER)
                    || biome == Biomes.RIVER || biome == Biomes.FROZEN_RIVER) {
                EntityRegistry.addSpawn(EntitySquid.class, 2, 1, 4,
                        EnumCreatureType.WATER_CREATURE, biome);
                continue;
            }
            if (!types.contains(BiomeDictionary.Type.OCEAN)
                    && biome != Biomes.OCEAN && biome != Biomes.DEEP_OCEAN
                    && biome != Biomes.FROZEN_OCEAN) {
                continue;
            }
            boolean deep = path.contains("deep") || biome == Biomes.DEEP_OCEAN;
            boolean lukewarm = path.contains("lukewarm");
            boolean frozen = path.contains("frozen") || biome == Biomes.FROZEN_OCEAN
                    || types.contains(BiomeDictionary.Type.SNOWY);
            boolean cold = path.contains("cold") || types.contains(BiomeDictionary.Type.COLD);
            boolean warm = path.contains("warm") || types.contains(BiomeDictionary.Type.HOT);
            int weight = lukewarm ? deep ? 8 : 10 : frozen ? 1 : cold ? 3 : warm ? 10 : 1;
            int min = warm && !lukewarm && !frozen && !cold ? 4 : 1;
            int max = lukewarm && !deep ? 2 : 4;
            EntityRegistry.addSpawn(EntitySquid.class, weight, min, max,
                    EnumCreatureType.WATER_CREATURE, biome);
        }
    }

}
