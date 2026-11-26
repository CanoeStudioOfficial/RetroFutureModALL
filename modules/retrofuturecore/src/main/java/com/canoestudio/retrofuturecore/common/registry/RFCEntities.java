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
import com.canoestudio.retrofuturecore.common.RFCCompat;
import com.canoestudio.retrofuturecore.common.RFCConfig;
import com.canoestudio.retrofuturecore.common.entity.EntityGoat;
import com.canoestudio.retrofuturecore.common.entity.EntityGlowSquid;
import com.canoestudio.retrofuturecore.common.entity.EntityTurtle;
import com.canoestudio.retrofuturecore.common.entity.EntityCod;
import com.canoestudio.retrofuturecore.common.entity.EntitySalmon;
import com.canoestudio.retrofuturecore.common.entity.EntityPufferfish;
import com.canoestudio.retrofuturecore.common.entity.EntityTropicalFish;
import com.canoestudio.retrofuturecore.common.entity.EntityDolphin;
import com.canoestudio.retrofuturecore.common.entity.EntityDrowned;
import com.canoestudio.retrofuturecore.common.entity.EntityCat;
import com.canoestudio.retrofuturecore.common.entity.EntityFox;
import com.canoestudio.retrofuturecore.common.entity.EntityPanda;
import com.canoestudio.retrofuturecore.common.entity.EntityPillager;
import com.canoestudio.retrofuturecore.common.entity.EntityRavager;

public final class RFCEntities {
    public static final EnumCreatureType UNDERGROUND_WATER_CREATURE =
            EnumHelper.addCreatureType("RFC_UNDERGROUND_WATER_CREATURE",
                    EntityGlowSquid.class, 5, Material.WATER, true, false);
    public static final ResourceLocation GLOW_SQUID_ID =
            new ResourceLocation(RetrofutureCore.MODID, "glow_squid");
    public static final ResourceLocation TURTLE_ID =
            new ResourceLocation(RetrofutureCore.MODID, "turtle");
    public static final ResourceLocation AXOLOTL_ID =
            new ResourceLocation(RetrofutureCore.MODID, "axolotl");
    public static final ResourceLocation GOAT_ID =
            new ResourceLocation(RetrofutureCore.MODID, "goat");
    public static final ResourceLocation BEE_ID =
            new ResourceLocation(RetrofutureCore.MODID, "bee");
    public static final ResourceLocation PHANTOM_ID =
            new ResourceLocation(RetrofutureCore.MODID, "phantom");
    public static final ResourceLocation GLOW_ITEM_FRAME_ID =
            new ResourceLocation(RetrofutureCore.MODID, "glow_item_frame");
    public static final ResourceLocation COD_ID =
            new ResourceLocation(RetrofutureCore.MODID, "cod");
    public static final ResourceLocation SALMON_ID =
            new ResourceLocation(RetrofutureCore.MODID, "salmon");
    public static final ResourceLocation PUFFERFISH_ID =
            new ResourceLocation(RetrofutureCore.MODID, "pufferfish");
    public static final ResourceLocation TROPICAL_FISH_ID =
            new ResourceLocation(RetrofutureCore.MODID, "tropical_fish");
    public static final ResourceLocation DOLPHIN_ID =
            new ResourceLocation(RetrofutureCore.MODID, "dolphin");
    public static final ResourceLocation DROWNED_ID =
            new ResourceLocation(RetrofutureCore.MODID, "drowned");
    public static final ResourceLocation CAT_ID =
            new ResourceLocation(RetrofutureCore.MODID, "cat");
    public static final ResourceLocation FOX_ID =
            new ResourceLocation(RetrofutureCore.MODID, "fox");
    public static final ResourceLocation PIGLIN_ID = new ResourceLocation(RetrofutureCore.MODID, "piglin");
    public static final ResourceLocation PIGLIN_BRUTE_ID = new ResourceLocation(RetrofutureCore.MODID, "piglin_brute");
    public static final ResourceLocation STRIDER_ID =
            new ResourceLocation(RetrofutureCore.MODID, "strider");
    public static final ResourceLocation HOGLIN_ID =
            new ResourceLocation(RetrofutureCore.MODID, "hoglin");
    public static final ResourceLocation ZOGLIN_ID =
            new ResourceLocation(RetrofutureCore.MODID, "zoglin");
    public static final ResourceLocation PANDA_ID =
            new ResourceLocation(RetrofutureCore.MODID, "panda");
    public static final ResourceLocation PILLAGER_ID =
            new ResourceLocation(RetrofutureCore.MODID, "pillager");
    public static final ResourceLocation RAVAGER_ID =
            new ResourceLocation(RetrofutureCore.MODID, "ravager");
    public static final ResourceLocation WANDERING_TRADER_ID =
            new ResourceLocation(RetrofutureCore.MODID, "wandering_trader");
    public static final ResourceLocation TRADER_LLAMA_ID =
            new ResourceLocation(RetrofutureCore.MODID, "trader_llama");
    public static final ResourceLocation TRIDENT_ID =
            new ResourceLocation(RetrofutureCore.MODID, "trident");
    public static final ResourceLocation CROSSBOW_ARROW_ID =
            new ResourceLocation(RetrofutureCore.MODID, "crossbow_arrow");
    private RFCEntities() {
    }

    public static void registerSpawns() {
        registerSquidSpawns();
        if (isLocalGlowSquidEnabled() && RFCConfig.glowSquidSpawnWeight > 0) {
            Set<Biome> overworld = new LinkedHashSet<>();
            for (Biome biome : net.minecraftforge.fml.common.registry.ForgeRegistries.BIOMES) {
                Set<BiomeDictionary.Type> types = BiomeDictionary.getTypes(biome);
                if (biome != Biomes.VOID
                        && !types.contains(BiomeDictionary.Type.NETHER)
                        && !types.contains(BiomeDictionary.Type.END)
                        && !types.contains(BiomeDictionary.Type.VOID)) {
                    overworld.add(biome);
                }
            }
            EntityRegistry.addSpawn(EntityGlowSquid.class,
                    RFCConfig.glowSquidSpawnWeight,
                    RFCConfig.glowSquidMinGroupSize,
                    RFCConfig.glowSquidMaxGroupSize,
                    UNDERGROUND_WATER_CREATURE, overworld.toArray(new Biome[0]));
        }
        if (isLocalTurtleEnabled() && RFCConfig.turtleSpawnWeight > 0) {
            EntityRegistry.addSpawn(EntityTurtle.class,
                    RFCConfig.turtleSpawnWeight,
                    RFCConfig.turtleMinGroupSize,
                    RFCConfig.turtleMaxGroupSize,
                    EnumCreatureType.CREATURE,
                    Biomes.BEACH);
        }
        if (isLocalGoatEnabled() && RFCConfig.goatSpawnWeight > 0) {
            EntityRegistry.addSpawn(EntityGoat.class,
                    RFCConfig.goatSpawnWeight,
                    RFCConfig.goatMinGroupSize,
                    RFCConfig.goatMaxGroupSize,
                    EnumCreatureType.CREATURE,
                    RFCBiomes.SNOWY_SLOPES,
                    RFCBiomes.JAGGED_PEAKS,
                    RFCBiomes.FROZEN_PEAKS);
        }
        registerFishSpawns();
        registerDolphinSpawns();
        registerDrownedSpawns();
        registerFoxSpawns();
        registerPandaSpawns();
    }

    public static boolean isGlowSquidEnabled() {
        return RFCCompat.isEnabled(RFCConfig.glowSquidMode, RFCCompat.Feature.GLOW_SQUID);
    }

    public static boolean isTurtleEnabled() {
        return RFCItems.isTurtleEnabled();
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

    public static boolean isLocalTurtleEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.turtleMode,
                RFCCompat.Feature.TURTLE, TURTLE_ID, "turtle");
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

    public static boolean isLocalCodEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.fishMode,
                RFCCompat.Feature.FISH, COD_ID, "cod");
    }

    public static boolean isLocalSalmonEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.fishMode,
                RFCCompat.Feature.FISH, SALMON_ID, "salmon");
    }

    public static boolean isLocalPufferfishEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.fishMode,
                RFCCompat.Feature.FISH, PUFFERFISH_ID, "pufferfish");
    }

    public static boolean isLocalTropicalFishEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.fishMode,
                RFCCompat.Feature.FISH, TROPICAL_FISH_ID, "tropical_fish");
    }

    public static boolean isLocalDolphinEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.dolphinMode,
                RFCCompat.Feature.DOLPHIN, DOLPHIN_ID, "dolphin");
    }

    public static boolean isDrownedEnabled() {
        return RFCCompat.isEnabled(RFCConfig.drownedMode, RFCCompat.Feature.DROWNED);
    }

    public static boolean isLocalDrownedEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.drownedMode,
                RFCCompat.Feature.DROWNED, DROWNED_ID, "drowned");
    }

    public static boolean isLocalCatEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.catMode,
                RFCCompat.Feature.CAT, CAT_ID, "cat");
    }

    public static boolean isLocalWanderingTraderEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.wanderingTraderMode,
                RFCCompat.Feature.WANDERING_TRADER, WANDERING_TRADER_ID, "wandering_trader");
    }

    public static boolean isLocalTraderLlamaEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.wanderingTraderMode,
                RFCCompat.Feature.WANDERING_TRADER, TRADER_LLAMA_ID, "trader_llama");
    }

    public static boolean isLocalFoxEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.foxMode,
                RFCCompat.Feature.FOX, FOX_ID, "fox");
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

    public static boolean isLocalTridentProjectileEnabled() {
        return isLocalDrownedEnabled() || RFCItems.isTridentEnabled();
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

    private static void registerFishSpawns() {
        Set<Biome> neutralOceans = new LinkedHashSet<>();
        Set<Biome> coldOceans = new LinkedHashSet<>();
        Set<Biome> frozenOceans = new LinkedHashSet<>();
        Set<Biome> shallowWarmOceans = new LinkedHashSet<>();
        Set<Biome> deepWarmOceans = new LinkedHashSet<>();
        Set<Biome> shallowLukewarmOceans = new LinkedHashSet<>();
        Set<Biome> deepLukewarmOceans = new LinkedHashSet<>();
        Set<Biome> rivers = new LinkedHashSet<>();
        for (Biome biome : net.minecraftforge.fml.common.registry.ForgeRegistries.BIOMES) {
            ResourceLocation id = biome.getRegistryName();
            String path = id == null ? "" : id.getPath().toLowerCase(Locale.ROOT);
            Set<BiomeDictionary.Type> types = BiomeDictionary.getTypes(biome);
            boolean ocean = types.contains(BiomeDictionary.Type.OCEAN)
                    || biome == Biomes.OCEAN || biome == Biomes.DEEP_OCEAN
                    || biome == Biomes.FROZEN_OCEAN;
            boolean river = types.contains(BiomeDictionary.Type.RIVER)
                    || biome == Biomes.RIVER || biome == Biomes.FROZEN_RIVER;
            if (river) {
                rivers.add(biome);
            }
            if (!ocean) {
                continue;
            }
            boolean deep = path.contains("deep") || biome == Biomes.DEEP_OCEAN;
            boolean lukewarm = path.contains("lukewarm");
            boolean frozen = path.contains("frozen") || biome == Biomes.FROZEN_OCEAN
                    || types.contains(BiomeDictionary.Type.SNOWY);
            boolean cold = path.contains("cold") || types.contains(BiomeDictionary.Type.COLD);
            boolean warm = path.contains("warm") || types.contains(BiomeDictionary.Type.HOT);
            if (lukewarm) {
                (deep ? deepLukewarmOceans : shallowLukewarmOceans).add(biome);
            } else if (frozen) {
                frozenOceans.add(biome);
            } else if (cold) {
                coldOceans.add(biome);
            } else if (warm) {
                (deep ? deepWarmOceans : shallowWarmOceans).add(biome);
            } else {
                neutralOceans.add(biome);
            }
        }
        if (isLocalCodEnabled()) {
            addSpawn(EntityCod.class, 10, 3, 6, neutralOceans);
            addSpawn(EntityCod.class, 15, 3, 6, coldOceans);
            addSpawn(EntityCod.class, 15, 3, 6, shallowLukewarmOceans);
            addSpawn(EntityCod.class, 8, 3, 6, deepLukewarmOceans);
        }
        if (isLocalSalmonEnabled()) {
            addSpawn(EntitySalmon.class, 15, 1, 5, coldOceans);
            addSpawn(EntitySalmon.class, 15, 1, 5, frozenOceans);
            addSpawn(EntitySalmon.class, 5, 1, 5, rivers);
        }
        if (isLocalPufferfishEnabled()) {
            addSpawn(EntityPufferfish.class, 15, 1, 3, shallowWarmOceans);
            addSpawn(EntityPufferfish.class, 5, 1, 3, shallowLukewarmOceans);
            addSpawn(EntityPufferfish.class, 5, 1, 3, deepLukewarmOceans);
        }
        if (isLocalTropicalFishEnabled()) {
            Set<Biome> tropical = new LinkedHashSet<>(shallowWarmOceans);
            tropical.addAll(deepWarmOceans);
            tropical.addAll(shallowLukewarmOceans);
            tropical.addAll(deepLukewarmOceans);
            addSpawn(EntityTropicalFish.class, 25, 8, 8, tropical);
        }
    }

    private static void registerDolphinSpawns() {
        if (!isLocalDolphinEnabled() || RFCConfig.dolphinSpawnWeight <= 0) {
            return;
        }
        Set<Biome> neutral = new LinkedHashSet<>();
        Set<Biome> warm = new LinkedHashSet<>();
        for (Biome biome : net.minecraftforge.fml.common.registry.ForgeRegistries.BIOMES) {
            ResourceLocation id = biome.getRegistryName();
            String path = id == null ? "" : id.getPath().toLowerCase(Locale.ROOT);
            Set<BiomeDictionary.Type> types = BiomeDictionary.getTypes(biome);
            boolean ocean = types.contains(BiomeDictionary.Type.OCEAN)
                    || biome == Biomes.OCEAN || biome == Biomes.DEEP_OCEAN
                    || biome == Biomes.FROZEN_OCEAN;
            if (!ocean || path.contains("frozen") || path.contains("cold")
                    || biome == Biomes.FROZEN_OCEAN
                    || types.contains(BiomeDictionary.Type.SNOWY)
                    || types.contains(BiomeDictionary.Type.COLD)) {
                continue;
            }
            if (path.contains("warm") || path.contains("lukewarm")
                    || types.contains(BiomeDictionary.Type.HOT)) {
                warm.add(biome);
            } else {
                neutral.add(biome);
            }
        }
        addSpawn(EntityDolphin.class, RFCConfig.dolphinSpawnWeight,
                RFCConfig.dolphinMinGroupSize, RFCConfig.dolphinMaxGroupSize, neutral);
        addSpawn(EntityDolphin.class, RFCConfig.dolphinSpawnWeight * 2,
                RFCConfig.dolphinMinGroupSize, RFCConfig.dolphinMaxGroupSize, warm);
    }

    private static void registerDrownedSpawns() {
        if (!isLocalDrownedEnabled()) {
            return;
        }
        Set<Biome> oceans = new LinkedHashSet<>();
        Set<Biome> rivers = new LinkedHashSet<>();
        Set<Biome> frozenRivers = new LinkedHashSet<>();
        for (Biome biome : net.minecraftforge.fml.common.registry.ForgeRegistries.BIOMES) {
            ResourceLocation id = biome.getRegistryName();
            String path = id == null ? "" : id.getPath().toLowerCase(Locale.ROOT);
            Set<BiomeDictionary.Type> types = BiomeDictionary.getTypes(biome);
            if (types.contains(BiomeDictionary.Type.RIVER)
                    || biome == Biomes.RIVER || biome == Biomes.FROZEN_RIVER) {
                if (biome == Biomes.FROZEN_RIVER || path.contains("frozen")
                        || types.contains(BiomeDictionary.Type.SNOWY)) {
                    frozenRivers.add(biome);
                } else {
                    rivers.add(biome);
                }
            } else if (types.contains(BiomeDictionary.Type.OCEAN)
                    || biome == Biomes.OCEAN || biome == Biomes.DEEP_OCEAN
                    || biome == Biomes.FROZEN_OCEAN) {
                oceans.add(biome);
            }
        }
        addMonsterSpawn(EntityDrowned.class, RFCConfig.drownedOceanSpawnWeight, oceans);
        addMonsterSpawn(EntityDrowned.class, RFCConfig.drownedRiverSpawnWeight, rivers);
        addMonsterSpawn(EntityDrowned.class, RFCConfig.drownedFrozenRiverSpawnWeight, frozenRivers);
    }

    private static void registerFoxSpawns() {
        if (!isLocalFoxEnabled()) {
            return;
        }
        Set<Biome> taigas = new LinkedHashSet<>();
        taigas.add(Biomes.TAIGA);
        taigas.add(Biomes.COLD_TAIGA);
        taigas.add(Biomes.MUTATED_TAIGA);
        taigas.add(Biomes.MUTATED_TAIGA_COLD);
        EntityRegistry.addSpawn(EntityFox.class, 8, 2, 4,
                EnumCreatureType.CREATURE, taigas.toArray(new Biome[0]));
    }

    private static void registerPandaSpawns() {
        if (isLocalPandaEnabled() && RFCItems.isBambooEnabled()) {
            EntityRegistry.addSpawn(EntityPanda.class, 1, 1, 2,
                    EnumCreatureType.CREATURE, Biomes.JUNGLE);
            EntityRegistry.addSpawn(EntityPanda.class, 80, 1, 2,
                    EnumCreatureType.CREATURE, RFCBiomes.BAMBOO_JUNGLE);
        }
    }

    private static void addSpawn(Class<? extends net.minecraft.entity.EntityLiving> type,
                                 int weight, int min, int max, Set<Biome> biomes) {
        if (!biomes.isEmpty()) {
            EntityRegistry.addSpawn(type, weight, min, max, EnumCreatureType.WATER_CREATURE,
                    biomes.toArray(new Biome[0]));
        }
    }

    private static void addMonsterSpawn(Class<? extends net.minecraft.entity.EntityLiving> type,
                                        int weight, Set<Biome> biomes) {
        if (weight > 0 && !biomes.isEmpty()) {
            EntityRegistry.addSpawn(type, weight, 1, 1, EnumCreatureType.MONSTER,
                    biomes.toArray(new Biome[0]));
        }
    }
}
