package com.canoestudio.retrofutureupdateaquatic;

import com.canoestudio.retrofuturecore.common.RFCCompat;
import com.canoestudio.retrofuturecore.common.RFCConfig;
import com.canoestudio.retrofuturecore.common.entity.EntityCod;
import com.canoestudio.retrofuturecore.common.entity.EntityDolphin;
import com.canoestudio.retrofuturecore.common.entity.EntityDrowned;
import com.canoestudio.retrofuturecore.common.entity.EntityPufferfish;
import com.canoestudio.retrofuturecore.common.entity.EntitySalmon;
import com.canoestudio.retrofuturecore.common.entity.EntityTrident;
import com.canoestudio.retrofuturecore.common.entity.EntityTropicalFish;
import com.canoestudio.retrofuturecore.common.entity.EntityTurtle;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import java.util.LinkedHashSet;
import java.util.Set;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntitySpawnPlacementRegistry;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.init.Biomes;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class AquaticEntities {
    public static final ResourceLocation COD_ID = id("cod");
    public static final ResourceLocation SALMON_ID = id("salmon");
    public static final ResourceLocation PUFFERFISH_ID = id("pufferfish");
    public static final ResourceLocation TROPICAL_FISH_ID = id("tropical_fish");
    public static final ResourceLocation DOLPHIN_ID = id("dolphin");
    public static final ResourceLocation DROWNED_ID = id("drowned");
    public static final ResourceLocation TRIDENT_ID = id("trident");
    public static final ResourceLocation TURTLE_ID = id("turtle");

    private AquaticEntities() {
    }

    @SubscribeEvent
    public static void register(RegistryEvent.Register<EntityEntry> event) {
        if (isLocalCodEnabled()) {
            event.getRegistry().register(entity(COD_ID, EntityCod.class, "cod",
                    7, 64, 3, 0xC1A76A, 0xE5D5EB));
            waterPlacement(EntityCod.class);
        }
        if (isLocalSalmonEnabled()) {
            event.getRegistry().register(entity(SALMON_ID, EntitySalmon.class, "salmon",
                    8, 64, 3, 0xA02E30, 0x0E1215));
            waterPlacement(EntitySalmon.class);
        }
        if (isLocalPufferfishEnabled()) {
            event.getRegistry().register(entity(PUFFERFISH_ID, EntityPufferfish.class,
                    "pufferfish", 9, 64, 3, 0xF6A25A, 0x37C9D2));
            waterPlacement(EntityPufferfish.class);
        }
        if (isLocalTropicalFishEnabled()) {
            event.getRegistry().register(entity(TROPICAL_FISH_ID, EntityTropicalFish.class,
                    "tropical_fish", 10, 64, 3, 0xEF6915, 0xFFF9EF));
            waterPlacement(EntityTropicalFish.class);
        }
        if (isLocalDolphinEnabled()) {
            event.getRegistry().register(entity(DOLPHIN_ID, EntityDolphin.class, "dolphin",
                    11, 80, 3, 0x223B4D, 0xF9F9F9));
            waterPlacement(EntityDolphin.class);
        }
        if (isLocalDrownedEnabled()) {
            event.getRegistry().register(entity(DROWNED_ID, EntityDrowned.class, "drowned",
                    12, 80, 3, 0x8FF1D7, 0x799C65));
            waterPlacement(EntityDrowned.class);
        }
        if (isLocalTridentProjectileEnabled()) {
            event.getRegistry().register(entity(TRIDENT_ID, EntityTrident.class, "trident",
                    13, 64, 10));
        }
        if (isLocalTurtleEnabled()) {
            event.getRegistry().register(entity(TURTLE_ID, EntityTurtle.class, "turtle",
                    1, 80, 3, 0x3B6C55, 0xA6E8AD));
            EntitySpawnPlacementRegistry.setPlacementType(EntityTurtle.class,
                    EntityLiving.SpawnPlacementType.ON_GROUND);
        }
    }

    public static void registerSpawns() {
        if (isLocalTurtleEnabled() && RFCConfig.turtleSpawnWeight > 0) {
            EntityRegistry.addSpawn(EntityTurtle.class, RFCConfig.turtleSpawnWeight,
                    RFCConfig.turtleMinGroupSize, RFCConfig.turtleMaxGroupSize,
                    EnumCreatureType.CREATURE, Biomes.BEACH);
        }
        Set<Biome> oceans = new LinkedHashSet<>();
        Set<Biome> warmOceans = new LinkedHashSet<>();
        Set<Biome> rivers = new LinkedHashSet<>();
        for (Biome biome : ForgeRegistries.BIOMES) {
            ResourceLocation name = biome.getRegistryName();
            if (name == null) {
                continue;
            }
            String path = name.getPath();
            if (path.contains("ocean")) {
                oceans.add(biome);
                if (path.contains("warm")) {
                    warmOceans.add(biome);
                }
            } else if (path.contains("river")) {
                rivers.add(biome);
            }
        }
        if (isLocalCodEnabled() && !oceans.isEmpty()) {
            addSpawn(EntityCod.class, 10, 3, 6, oceans);
        }
        if (isLocalSalmonEnabled()) {
            if (!oceans.isEmpty()) {
                addSpawn(EntitySalmon.class, 10, 1, 5, oceans);
            }
            if (!rivers.isEmpty()) {
                addSpawn(EntitySalmon.class, 5, 1, 5, rivers);
            }
        }
        if (isLocalPufferfishEnabled() && !warmOceans.isEmpty()) {
            addSpawn(EntityPufferfish.class, 10, 1, 3, warmOceans);
        }
        if (isLocalTropicalFishEnabled() && !warmOceans.isEmpty()) {
            addSpawn(EntityTropicalFish.class, 25, 8, 8, warmOceans);
        }
        if (isLocalDolphinEnabled() && !oceans.isEmpty()) {
            addSpawn(EntityDolphin.class, RFCConfig.dolphinSpawnWeight,
                    RFCConfig.dolphinMinGroupSize, RFCConfig.dolphinMaxGroupSize, oceans);
        }
        if (isLocalDrownedEnabled()) {
            addMonsterSpawn(EntityDrowned.class, RFCConfig.drownedOceanSpawnWeight, oceans);
            addMonsterSpawn(EntityDrowned.class, RFCConfig.drownedRiverSpawnWeight, rivers);
        }
    }

    public static boolean isLocalTurtleEnabled() {
        return RFCCompat.isLocalEntityEnabled(RFCConfig.turtleMode,
                RFCCompat.Feature.TURTLE, TURTLE_ID, "turtle");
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

    public static boolean isLocalTridentProjectileEnabled() {
        return isLocalDrownedEnabled() || RFCItems.isTridentEnabled();
    }

    private static void addSpawn(Class<? extends EntityLiving> type, int weight,
                                 int min, int max, Set<Biome> biomes) {
        for (Biome biome : biomes) {
            EntityRegistry.addSpawn(type, weight, min, max,
                    EnumCreatureType.WATER_CREATURE, biome);
        }
    }

    private static void addMonsterSpawn(Class<? extends EntityLiving> type, int weight,
                                        Set<Biome> biomes) {
        for (Biome biome : biomes) {
            EntityRegistry.addSpawn(type, weight, 1, 1,
                    EnumCreatureType.MONSTER, biome);
        }
    }

    private static void waterPlacement(Class<? extends EntityLiving> type) {
        EntitySpawnPlacementRegistry.setPlacementType(type,
                EntityLiving.SpawnPlacementType.IN_WATER);
    }

    private static <E extends Entity> EntityEntry entity(
            ResourceLocation id, Class<? extends E> type, String name, int networkId,
            int trackingRange, int updateFrequency) {
        return EntityEntryBuilder.<E>create().entity(type).id(id, networkId)
                .name(Tags.MOD_ID + "." + name)
                .tracker(trackingRange, updateFrequency, true).build();
    }

    private static <E extends Entity> EntityEntry entity(
            ResourceLocation id, Class<? extends E> type, String name, int networkId,
            int trackingRange, int updateFrequency, int primaryEgg, int secondaryEgg) {
        return EntityEntryBuilder.<E>create().entity(type).id(id, networkId)
                .name(Tags.MOD_ID + "." + name)
                .tracker(trackingRange, updateFrequency, true)
                .egg(primaryEgg, secondaryEgg).build();
    }

    private static ResourceLocation id(String path) {
        return new ResourceLocation(Tags.MOD_ID, path);
    }
}
