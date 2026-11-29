/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EnumCreatureType
 *  net.minecraft.entity.passive.EntitySquid
 *  net.minecraft.init.Biomes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.biome.Biome
 *  net.minecraftforge.common.BiomeDictionary
 *  net.minecraftforge.common.BiomeDictionary$Type
 *  net.minecraftforge.common.util.EnumHelper
 *  net.minecraftforge.fml.common.registry.EntityRegistry
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.init.Biomes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.entity.EntityCamel;
import xy177.farmersfuturedelight.common.entity.EntityCod;
import xy177.farmersfuturedelight.common.entity.EntityDolphin;
import xy177.farmersfuturedelight.common.entity.EntityDrowned;
import xy177.farmersfuturedelight.common.entity.EntityFox;
import xy177.farmersfuturedelight.common.entity.EntityFrog;
import xy177.farmersfuturedelight.common.entity.EntityGlowSquid;
import xy177.farmersfuturedelight.common.entity.EntityGoat;
import xy177.farmersfuturedelight.common.entity.EntityPanda;
import xy177.farmersfuturedelight.common.entity.EntityPufferfish;
import xy177.farmersfuturedelight.common.entity.EntitySalmon;
import xy177.farmersfuturedelight.common.entity.EntityTropicalFish;
import xy177.farmersfuturedelight.common.entity.EntityTurtle;
import xy177.farmersfuturedelight.common.registry.FFDBiomes;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public final class FFDEntities {
    public static final EnumCreatureType UNDERGROUND_WATER_CREATURE = EnumHelper.addCreatureType((String)"FFD_UNDERGROUND_WATER_CREATURE", EntityGlowSquid.class, (int)5, (Material)Material.field_151586_h, (boolean)true, (boolean)false);
    public static final ResourceLocation GLOW_SQUID_ID = new ResourceLocation("farmers_future_delight", "glow_squid");
    public static final ResourceLocation TURTLE_ID = new ResourceLocation("farmers_future_delight", "turtle");
    public static final ResourceLocation AXOLOTL_ID = new ResourceLocation("farmers_future_delight", "axolotl");
    public static final ResourceLocation GOAT_ID = new ResourceLocation("farmers_future_delight", "goat");
    public static final ResourceLocation BEE_ID = new ResourceLocation("farmers_future_delight", "bee");
    public static final ResourceLocation PHANTOM_ID = new ResourceLocation("farmers_future_delight", "phantom");
    public static final ResourceLocation ALLAY_ID = new ResourceLocation("farmers_future_delight", "allay");
    public static final ResourceLocation FROG_ID = new ResourceLocation("farmers_future_delight", "frog");
    public static final ResourceLocation TADPOLE_ID = new ResourceLocation("farmers_future_delight", "tadpole");
    public static final ResourceLocation WARDEN_ID = new ResourceLocation("farmers_future_delight", "warden");
    public static final ResourceLocation SNIFFER_ID = new ResourceLocation("farmers_future_delight", "sniffer");
    public static final ResourceLocation CAMEL_ID = new ResourceLocation("farmers_future_delight", "camel");
    public static final ResourceLocation GLOW_ITEM_FRAME_ID = new ResourceLocation("farmers_future_delight", "glow_item_frame");
    public static final ResourceLocation COD_ID = new ResourceLocation("farmers_future_delight", "cod");
    public static final ResourceLocation SALMON_ID = new ResourceLocation("farmers_future_delight", "salmon");
    public static final ResourceLocation PUFFERFISH_ID = new ResourceLocation("farmers_future_delight", "pufferfish");
    public static final ResourceLocation TROPICAL_FISH_ID = new ResourceLocation("farmers_future_delight", "tropical_fish");
    public static final ResourceLocation DOLPHIN_ID = new ResourceLocation("farmers_future_delight", "dolphin");
    public static final ResourceLocation DROWNED_ID = new ResourceLocation("farmers_future_delight", "drowned");
    public static final ResourceLocation CAT_ID = new ResourceLocation("farmers_future_delight", "cat");
    public static final ResourceLocation FOX_ID = new ResourceLocation("farmers_future_delight", "fox");
    public static final ResourceLocation PIGLIN_ID = new ResourceLocation("farmers_future_delight", "piglin");
    public static final ResourceLocation PIGLIN_BRUTE_ID = new ResourceLocation("farmers_future_delight", "piglin_brute");
    public static final ResourceLocation STRIDER_ID = new ResourceLocation("farmers_future_delight", "strider");
    public static final ResourceLocation HOGLIN_ID = new ResourceLocation("farmers_future_delight", "hoglin");
    public static final ResourceLocation ZOGLIN_ID = new ResourceLocation("farmers_future_delight", "zoglin");
    public static final ResourceLocation PANDA_ID = new ResourceLocation("farmers_future_delight", "panda");
    public static final ResourceLocation PILLAGER_ID = new ResourceLocation("farmers_future_delight", "pillager");
    public static final ResourceLocation RAVAGER_ID = new ResourceLocation("farmers_future_delight", "ravager");
    public static final ResourceLocation WANDERING_TRADER_ID = new ResourceLocation("farmers_future_delight", "wandering_trader");
    public static final ResourceLocation TRADER_LLAMA_ID = new ResourceLocation("farmers_future_delight", "trader_llama");
    public static final ResourceLocation TRIDENT_ID = new ResourceLocation("farmers_future_delight", "trident");
    public static final ResourceLocation CROSSBOW_ARROW_ID = new ResourceLocation("farmers_future_delight", "crossbow_arrow");

    private FFDEntities() {
    }

    public static void registerSpawns() {
        EntityRegistry.addSpawn(EntityCamel.class, (int)1, (int)1, (int)1, (EnumCreatureType)EnumCreatureType.CREATURE, (Biome[])new Biome[]{Biomes.field_76769_d, Biomes.field_76786_s, Biomes.field_185442_R});
        EntityRegistry.addSpawn(EntityFrog.class, (int)10, (int)2, (int)5, (EnumCreatureType)EnumCreatureType.CREATURE, (Biome[])new Biome[]{Biomes.field_76780_h, FFDBiomes.MANGROVE_SWAMP});
        FFDEntities.registerSquidSpawns();
        if (FFDEntities.isLocalGlowSquidEnabled() && FFDConfig.glowSquidSpawnWeight > 0) {
            LinkedHashSet<Biome> overworld = new LinkedHashSet<Biome>();
            for (Biome biome : ForgeRegistries.BIOMES) {
                Set types = BiomeDictionary.getTypes((Biome)biome);
                if (biome == Biomes.field_185440_P || types.contains(BiomeDictionary.Type.NETHER) || types.contains(BiomeDictionary.Type.END) || types.contains(BiomeDictionary.Type.VOID)) continue;
                overworld.add(biome);
            }
            EntityRegistry.addSpawn(EntityGlowSquid.class, (int)FFDConfig.glowSquidSpawnWeight, (int)FFDConfig.glowSquidMinGroupSize, (int)FFDConfig.glowSquidMaxGroupSize, (EnumCreatureType)UNDERGROUND_WATER_CREATURE, (Biome[])overworld.toArray(new Biome[0]));
        }
        if (FFDEntities.isLocalTurtleEnabled() && FFDConfig.turtleSpawnWeight > 0) {
            EntityRegistry.addSpawn(EntityTurtle.class, (int)FFDConfig.turtleSpawnWeight, (int)FFDConfig.turtleMinGroupSize, (int)FFDConfig.turtleMaxGroupSize, (EnumCreatureType)EnumCreatureType.CREATURE, (Biome[])new Biome[]{Biomes.field_76787_r});
        }
        if (FFDEntities.isLocalGoatEnabled() && FFDConfig.goatSpawnWeight > 0) {
            EntityRegistry.addSpawn(EntityGoat.class, (int)FFDConfig.goatSpawnWeight, (int)FFDConfig.goatMinGroupSize, (int)FFDConfig.goatMaxGroupSize, (EnumCreatureType)EnumCreatureType.CREATURE, (Biome[])new Biome[]{FFDBiomes.SNOWY_SLOPES, FFDBiomes.JAGGED_PEAKS, FFDBiomes.FROZEN_PEAKS});
        }
        FFDEntities.registerFishSpawns();
        FFDEntities.registerDolphinSpawns();
        FFDEntities.registerDrownedSpawns();
        FFDEntities.registerFoxSpawns();
        FFDEntities.registerPandaSpawns();
    }

    public static boolean isGlowSquidEnabled() {
        return FFDCompat.isEnabled(FFDConfig.glowSquidMode, FFDCompat.Feature.GLOW_SQUID);
    }

    public static boolean isTurtleEnabled() {
        return FFDItems.isTurtleEnabled();
    }

    public static boolean isAxolotlEnabled() {
        return FFDItems.isAxolotlEnabled();
    }

    public static boolean isGoatEnabled() {
        return FFDItems.isGoatEnabled();
    }

    public static boolean isPhantomEnabled() {
        return FFDItems.isPhantomEnabled();
    }

    public static boolean isLocalGlowSquidEnabled() {
        return FFDCompat.isLocalEntityEnabled(FFDConfig.glowSquidMode, FFDCompat.Feature.GLOW_SQUID, GLOW_SQUID_ID, "glow_squid");
    }

    public static boolean isLocalTurtleEnabled() {
        return FFDCompat.isLocalEntityEnabled(FFDConfig.turtleMode, FFDCompat.Feature.TURTLE, TURTLE_ID, "turtle");
    }

    public static boolean isLocalAxolotlEnabled() {
        return FFDCompat.isLocalEntityEnabled(FFDConfig.axolotlMode, FFDCompat.Feature.AXOLOTL, AXOLOTL_ID, "axolotl");
    }

    public static boolean isLocalGoatEnabled() {
        return FFDCompat.isEnabled(FFDConfig.goatMode);
    }

    public static boolean isLocalBeeEnabled() {
        return FFDCompat.isLocalEntityEnabled(FFDConfig.honeyMode, FFDCompat.Feature.HONEY, BEE_ID, "bee");
    }

    public static boolean isLocalPhantomEnabled() {
        return FFDCompat.isLocalEntityEnabled(FFDConfig.phantomMode, FFDCompat.Feature.PHANTOM, PHANTOM_ID, "phantom");
    }

    public static boolean isLocalAllayEnabled() {
        return FFDCompat.isLocalEntityEnabled(FFDConfig.allayMode, FFDCompat.Feature.ALLAY, ALLAY_ID, "allay");
    }

    public static boolean isLocalGlowItemFrameEnabled() {
        return FFDCompat.isLocalEntityEnabled(FFDConfig.glowItemFrameMode, FFDCompat.Feature.GLOW_ITEM_FRAME, GLOW_ITEM_FRAME_ID, "glow_item_frame");
    }

    public static boolean isLocalCodEnabled() {
        return FFDCompat.isLocalEntityEnabled(FFDConfig.fishMode, FFDCompat.Feature.FISH, COD_ID, "cod");
    }

    public static boolean isLocalSalmonEnabled() {
        return FFDCompat.isLocalEntityEnabled(FFDConfig.fishMode, FFDCompat.Feature.FISH, SALMON_ID, "salmon");
    }

    public static boolean isLocalPufferfishEnabled() {
        return FFDCompat.isLocalEntityEnabled(FFDConfig.fishMode, FFDCompat.Feature.FISH, PUFFERFISH_ID, "pufferfish");
    }

    public static boolean isLocalTropicalFishEnabled() {
        return FFDCompat.isLocalEntityEnabled(FFDConfig.fishMode, FFDCompat.Feature.FISH, TROPICAL_FISH_ID, "tropical_fish");
    }

    public static boolean isLocalDolphinEnabled() {
        return FFDCompat.isLocalEntityEnabled(FFDConfig.dolphinMode, FFDCompat.Feature.DOLPHIN, DOLPHIN_ID, "dolphin");
    }

    public static boolean isDrownedEnabled() {
        return FFDCompat.isEnabled(FFDConfig.drownedMode, FFDCompat.Feature.DROWNED);
    }

    public static boolean isLocalDrownedEnabled() {
        return FFDCompat.isLocalEntityEnabled(FFDConfig.drownedMode, FFDCompat.Feature.DROWNED, DROWNED_ID, "drowned");
    }

    public static boolean isLocalCatEnabled() {
        return FFDCompat.isLocalEntityEnabled(FFDConfig.catMode, FFDCompat.Feature.CAT, CAT_ID, "cat");
    }

    public static boolean isLocalWanderingTraderEnabled() {
        return FFDCompat.isLocalEntityEnabled(FFDConfig.wanderingTraderMode, FFDCompat.Feature.WANDERING_TRADER, WANDERING_TRADER_ID, "wandering_trader");
    }

    public static boolean isLocalTraderLlamaEnabled() {
        return FFDCompat.isLocalEntityEnabled(FFDConfig.wanderingTraderMode, FFDCompat.Feature.WANDERING_TRADER, TRADER_LLAMA_ID, "trader_llama");
    }

    public static boolean isLocalFoxEnabled() {
        return FFDCompat.isLocalEntityEnabled(FFDConfig.foxMode, FFDCompat.Feature.FOX, FOX_ID, "fox");
    }

    public static boolean isLocalPiglinEnabled() {
        return FFDCompat.isLocalEntityEnabled(FFDConfig.piglinMode, FFDCompat.Feature.PIGLIN, PIGLIN_ID, "piglin");
    }

    public static boolean isLocalPiglinBruteEnabled() {
        return FFDCompat.isLocalEntityEnabled(FFDConfig.piglinBruteMode, FFDCompat.Feature.PIGLIN_BRUTE, PIGLIN_BRUTE_ID, "piglin_brute");
    }

    public static boolean isLocalStriderEnabled() {
        return FFDCompat.isLocalEntityEnabled(FFDConfig.striderMode, FFDCompat.Feature.STRIDER, STRIDER_ID, "strider");
    }

    public static boolean isLocalHoglinEnabled() {
        return FFDCompat.isLocalEntityEnabled(FFDConfig.hoglinMode, FFDCompat.Feature.HOGLIN, HOGLIN_ID, "hoglin");
    }

    public static boolean isLocalZoglinEnabled() {
        return FFDCompat.isLocalEntityEnabled(FFDConfig.zoglinMode, FFDCompat.Feature.ZOGLIN, ZOGLIN_ID, "zoglin");
    }

    public static boolean isLocalPandaEnabled() {
        return FFDCompat.isLocalEntityEnabled(FFDConfig.pandaMode, FFDCompat.Feature.PANDA, PANDA_ID, "panda");
    }

    public static boolean isLocalPillagerEnabled() {
        return FFDItems.isLocalCrossbowEnabled() && FFDCompat.isLocalEntityEnabled(FFDConfig.pillagerMode, FFDCompat.Feature.PILLAGER, PILLAGER_ID, "pillager");
    }

    public static boolean isLocalRavagerEnabled() {
        return FFDCompat.isLocalEntityEnabled(FFDConfig.ravagerMode, FFDCompat.Feature.RAVAGER, RAVAGER_ID, "ravager");
    }

    public static boolean isLocalTridentProjectileEnabled() {
        return FFDEntities.isLocalDrownedEnabled() || FFDItems.isTridentEnabled();
    }

    private static void registerSquidSpawns() {
        for (Biome biome : ForgeRegistries.BIOMES) {
            boolean warm;
            ResourceLocation id = biome.getRegistryName();
            if (id == null || !"minecraft".equals(id.func_110624_b()) && !"farmers_future_delight".equals(id.func_110624_b())) continue;
            EntityRegistry.removeSpawn(EntitySquid.class, (EnumCreatureType)EnumCreatureType.WATER_CREATURE, (Biome[])new Biome[]{biome});
            Set types = BiomeDictionary.getTypes((Biome)biome);
            String path = id.func_110623_a().toLowerCase(Locale.ROOT);
            if (types.contains(BiomeDictionary.Type.RIVER) || biome == Biomes.field_76781_i || biome == Biomes.field_76777_m) {
                EntityRegistry.addSpawn(EntitySquid.class, (int)2, (int)1, (int)4, (EnumCreatureType)EnumCreatureType.WATER_CREATURE, (Biome[])new Biome[]{biome});
                continue;
            }
            if (!types.contains(BiomeDictionary.Type.OCEAN) && biome != Biomes.field_76771_b && biome != Biomes.field_150575_M && biome != Biomes.field_76776_l) continue;
            boolean deep = path.contains("deep") || biome == Biomes.field_150575_M;
            boolean lukewarm = path.contains("lukewarm");
            boolean frozen = path.contains("frozen") || biome == Biomes.field_76776_l || types.contains(BiomeDictionary.Type.SNOWY);
            boolean cold = path.contains("cold") || types.contains(BiomeDictionary.Type.COLD);
            boolean bl = warm = path.contains("warm") || types.contains(BiomeDictionary.Type.HOT);
            int weight = lukewarm ? (deep ? 8 : 10) : (frozen ? 1 : (cold ? 3 : (warm ? 10 : 1)));
            int min = warm && !lukewarm && !frozen && !cold ? 4 : 1;
            int max = lukewarm && !deep ? 2 : 4;
            EntityRegistry.addSpawn(EntitySquid.class, (int)weight, (int)min, (int)max, (EnumCreatureType)EnumCreatureType.WATER_CREATURE, (Biome[])new Biome[]{biome});
        }
    }

    private static void registerFishSpawns() {
        LinkedHashSet<Biome> neutralOceans = new LinkedHashSet<Biome>();
        LinkedHashSet<Biome> coldOceans = new LinkedHashSet<Biome>();
        LinkedHashSet<Biome> frozenOceans = new LinkedHashSet<Biome>();
        LinkedHashSet<Biome> shallowWarmOceans = new LinkedHashSet<Biome>();
        LinkedHashSet deepWarmOceans = new LinkedHashSet();
        LinkedHashSet<Biome> shallowLukewarmOceans = new LinkedHashSet<Biome>();
        LinkedHashSet<Biome> deepLukewarmOceans = new LinkedHashSet<Biome>();
        LinkedHashSet<Biome> rivers = new LinkedHashSet<Biome>();
        for (Biome biome : ForgeRegistries.BIOMES) {
            boolean warm;
            boolean river;
            ResourceLocation id = biome.getRegistryName();
            String path = id == null ? "" : id.func_110623_a().toLowerCase(Locale.ROOT);
            Set types = BiomeDictionary.getTypes((Biome)biome);
            boolean ocean = types.contains(BiomeDictionary.Type.OCEAN) || biome == Biomes.field_76771_b || biome == Biomes.field_150575_M || biome == Biomes.field_76776_l;
            boolean bl = river = types.contains(BiomeDictionary.Type.RIVER) || biome == Biomes.field_76781_i || biome == Biomes.field_76777_m;
            if (river) {
                rivers.add(biome);
            }
            if (!ocean) continue;
            boolean deep = path.contains("deep") || biome == Biomes.field_150575_M;
            boolean lukewarm = path.contains("lukewarm");
            boolean frozen = path.contains("frozen") || biome == Biomes.field_76776_l || types.contains(BiomeDictionary.Type.SNOWY);
            boolean cold = path.contains("cold") || types.contains(BiomeDictionary.Type.COLD);
            boolean bl2 = warm = path.contains("warm") || types.contains(BiomeDictionary.Type.HOT);
            if (lukewarm) {
                (deep ? deepLukewarmOceans : shallowLukewarmOceans).add(biome);
                continue;
            }
            if (frozen) {
                frozenOceans.add(biome);
                continue;
            }
            if (cold) {
                coldOceans.add(biome);
                continue;
            }
            if (warm) {
                (deep ? deepWarmOceans : shallowWarmOceans).add(biome);
                continue;
            }
            neutralOceans.add(biome);
        }
        if (FFDEntities.isLocalCodEnabled()) {
            FFDEntities.addSpawn(EntityCod.class, 10, 3, 6, neutralOceans);
            FFDEntities.addSpawn(EntityCod.class, 15, 3, 6, coldOceans);
            FFDEntities.addSpawn(EntityCod.class, 15, 3, 6, shallowLukewarmOceans);
            FFDEntities.addSpawn(EntityCod.class, 8, 3, 6, deepLukewarmOceans);
        }
        if (FFDEntities.isLocalSalmonEnabled()) {
            FFDEntities.addSpawn(EntitySalmon.class, 15, 1, 5, coldOceans);
            FFDEntities.addSpawn(EntitySalmon.class, 15, 1, 5, frozenOceans);
            FFDEntities.addSpawn(EntitySalmon.class, 5, 1, 5, rivers);
        }
        if (FFDEntities.isLocalPufferfishEnabled()) {
            FFDEntities.addSpawn(EntityPufferfish.class, 15, 1, 3, shallowWarmOceans);
            FFDEntities.addSpawn(EntityPufferfish.class, 5, 1, 3, shallowLukewarmOceans);
            FFDEntities.addSpawn(EntityPufferfish.class, 5, 1, 3, deepLukewarmOceans);
        }
        if (FFDEntities.isLocalTropicalFishEnabled()) {
            LinkedHashSet<Biome> tropical = new LinkedHashSet<Biome>(shallowWarmOceans);
            tropical.addAll(deepWarmOceans);
            tropical.addAll(shallowLukewarmOceans);
            tropical.addAll(deepLukewarmOceans);
            tropical.add(FFDBiomes.MANGROVE_SWAMP);
            FFDEntities.addSpawn(EntityTropicalFish.class, 25, 8, 8, tropical);
        }
    }

    private static void registerDolphinSpawns() {
        if (!FFDEntities.isLocalDolphinEnabled() || FFDConfig.dolphinSpawnWeight <= 0) {
            return;
        }
        LinkedHashSet<Biome> neutral = new LinkedHashSet<Biome>();
        LinkedHashSet<Biome> warm = new LinkedHashSet<Biome>();
        for (Biome biome : ForgeRegistries.BIOMES) {
            ResourceLocation id = biome.getRegistryName();
            String path = id == null ? "" : id.func_110623_a().toLowerCase(Locale.ROOT);
            Set types = BiomeDictionary.getTypes((Biome)biome);
            boolean ocean = types.contains(BiomeDictionary.Type.OCEAN) || biome == Biomes.field_76771_b || biome == Biomes.field_150575_M || biome == Biomes.field_76776_l;
            if (!ocean || path.contains("frozen") || path.contains("cold") || biome == Biomes.field_76776_l || types.contains(BiomeDictionary.Type.SNOWY) || types.contains(BiomeDictionary.Type.COLD)) continue;
            if (path.contains("warm") || path.contains("lukewarm") || types.contains(BiomeDictionary.Type.HOT)) {
                warm.add(biome);
                continue;
            }
            neutral.add(biome);
        }
        FFDEntities.addSpawn(EntityDolphin.class, FFDConfig.dolphinSpawnWeight, FFDConfig.dolphinMinGroupSize, FFDConfig.dolphinMaxGroupSize, neutral);
        FFDEntities.addSpawn(EntityDolphin.class, FFDConfig.dolphinSpawnWeight * 2, FFDConfig.dolphinMinGroupSize, FFDConfig.dolphinMaxGroupSize, warm);
    }

    private static void registerDrownedSpawns() {
        if (!FFDEntities.isLocalDrownedEnabled()) {
            return;
        }
        LinkedHashSet<Biome> oceans = new LinkedHashSet<Biome>();
        LinkedHashSet<Biome> rivers = new LinkedHashSet<Biome>();
        LinkedHashSet<Biome> frozenRivers = new LinkedHashSet<Biome>();
        for (Biome biome : ForgeRegistries.BIOMES) {
            ResourceLocation id = biome.getRegistryName();
            String path = id == null ? "" : id.func_110623_a().toLowerCase(Locale.ROOT);
            Set types = BiomeDictionary.getTypes((Biome)biome);
            if (types.contains(BiomeDictionary.Type.RIVER) || biome == Biomes.field_76781_i || biome == Biomes.field_76777_m) {
                if (biome == Biomes.field_76777_m || path.contains("frozen") || types.contains(BiomeDictionary.Type.SNOWY)) {
                    frozenRivers.add(biome);
                    continue;
                }
                rivers.add(biome);
                continue;
            }
            if (!types.contains(BiomeDictionary.Type.OCEAN) && biome != Biomes.field_76771_b && biome != Biomes.field_150575_M && biome != Biomes.field_76776_l) continue;
            oceans.add(biome);
        }
        FFDEntities.addMonsterSpawn(EntityDrowned.class, FFDConfig.drownedOceanSpawnWeight, oceans);
        FFDEntities.addMonsterSpawn(EntityDrowned.class, FFDConfig.drownedRiverSpawnWeight, rivers);
        FFDEntities.addMonsterSpawn(EntityDrowned.class, FFDConfig.drownedFrozenRiverSpawnWeight, frozenRivers);
    }

    private static void registerFoxSpawns() {
        if (!FFDEntities.isLocalFoxEnabled()) {
            return;
        }
        LinkedHashSet<Biome> taigas = new LinkedHashSet<Biome>();
        taigas.add(Biomes.field_76768_g);
        taigas.add(Biomes.field_150584_S);
        taigas.add(Biomes.field_150590_f);
        taigas.add(Biomes.field_185431_ac);
        EntityRegistry.addSpawn(EntityFox.class, (int)8, (int)2, (int)4, (EnumCreatureType)EnumCreatureType.CREATURE, (Biome[])taigas.toArray(new Biome[0]));
    }

    private static void registerPandaSpawns() {
        if (FFDEntities.isLocalPandaEnabled() && FFDItems.isBambooEnabled()) {
            EntityRegistry.addSpawn(EntityPanda.class, (int)1, (int)1, (int)2, (EnumCreatureType)EnumCreatureType.CREATURE, (Biome[])new Biome[]{Biomes.field_76782_w});
            EntityRegistry.addSpawn(EntityPanda.class, (int)80, (int)1, (int)2, (EnumCreatureType)EnumCreatureType.CREATURE, (Biome[])new Biome[]{FFDBiomes.BAMBOO_JUNGLE});
        }
    }

    private static void addSpawn(Class<? extends EntityLiving> type, int weight, int min, int max, Set<Biome> biomes) {
        if (!biomes.isEmpty()) {
            EntityRegistry.addSpawn(type, (int)weight, (int)min, (int)max, (EnumCreatureType)EnumCreatureType.WATER_CREATURE, (Biome[])biomes.toArray(new Biome[0]));
        }
    }

    private static void addMonsterSpawn(Class<? extends EntityLiving> type, int weight, Set<Biome> biomes) {
        if (weight > 0 && !biomes.isEmpty()) {
            EntityRegistry.addSpawn(type, (int)weight, (int)1, (int)1, (EnumCreatureType)EnumCreatureType.MONSTER, (Biome[])biomes.toArray(new Biome[0]));
        }
    }
}

