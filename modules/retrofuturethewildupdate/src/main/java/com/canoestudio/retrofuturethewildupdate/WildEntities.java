package com.canoestudio.retrofuturethewildupdate;

import com.canoestudio.retrofuturethewildupdate.common.entity.EntityAllay;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityChestBoat;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityFrog;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityFutureBoat;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityTadpole;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityWarden;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntitySpawnPlacementRegistry;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.init.Biomes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import com.canoestudio.retrofuturethewildupdate.biome.WildMangroveSwampBiome;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class WildEntities {
    public static final ResourceLocation ALLAY_ID = id("allay");
    public static final ResourceLocation FROG_ID = id("frog");
    public static final ResourceLocation TADPOLE_ID = id("tadpole");
    public static final ResourceLocation WARDEN_ID = id("warden");
    public static final ResourceLocation BOAT_ID = id("boat");
    public static final ResourceLocation CHEST_BOAT_ID = id("chest_boat");

    private WildEntities() {
    }

    @SubscribeEvent
    public static void register(RegistryEvent.Register<EntityEntry> event) {
        event.getRegistry().registerAll(
                entity(ALLAY_ID, EntityAllay.class, "allay", 28, 64, 3,
                        11138035, 7361700),
                entity(FROG_ID, EntityFrog.class, "frog", 29, 80, 3,
                        13661252, 16762748),
                entity(TADPOLE_ID, EntityTadpole.class, "tadpole", 30, 80, 3,
                        7164733, 1444352),
                entity(WARDEN_ID, EntityWarden.class, "warden", 31, 80, 3,
                        1001033, 3790560),
                entityNoEgg(BOAT_ID, EntityFutureBoat.class, "boat",
                        240, 80, 3),
                entityNoEgg(CHEST_BOAT_ID, EntityChestBoat.class,
                        "chest_boat", 241, 80, 3));
        EntitySpawnPlacementRegistry.setPlacementType(EntityTadpole.class,
                EntityLiving.SpawnPlacementType.IN_WATER);
        EntitySpawnPlacementRegistry.setPlacementType(EntityFrog.class,
                EntityLiving.SpawnPlacementType.ON_GROUND);
    }

    public static void registerSpawns() {
        for (Biome biome : ForgeRegistries.BIOMES) {
            ResourceLocation name = biome.getRegistryName();
            if (name == null) {
                continue;
            }
            if (biome == Biomes.SWAMPLAND
                    || biome instanceof WildMangroveSwampBiome) {
                EntityRegistry.addSpawn(EntityFrog.class, 10, 2, 5,
                        EnumCreatureType.CREATURE, biome);
            }
        }
    }

    public static boolean isLocalAllayEnabled() {
        return true;
    }

    public static boolean isLocalFrogEnabled() {
        return true;
    }

    public static boolean isLocalTadpoleEnabled() {
        return true;
    }

    public static boolean isLocalWardenEnabled() {
        return true;
    }

    private static <E extends Entity> EntityEntry entity(ResourceLocation id,
            Class<? extends E> type, String name, int networkId, int trackingRange,
            int updateFrequency, int primaryEgg, int secondaryEgg) {
        return EntityEntryBuilder.<E>create()
                .entity(type)
                .id(id, networkId)
                .name(Tags.MOD_ID + "." + name)
                .tracker(trackingRange, updateFrequency, true)
                .egg(primaryEgg, secondaryEgg)
                .build();
    }

    private static ResourceLocation id(String path) {
        return new ResourceLocation(Tags.MOD_ID, path);
    }

    private static <E extends Entity> EntityEntry entityNoEgg(
            ResourceLocation id, Class<? extends E> type, String name,
            int networkId, int trackingRange, int updateFrequency) {
        return EntityEntryBuilder.<E>create()
                .entity(type)
                .id(id, networkId)
                .name(Tags.MOD_ID + "." + name)
                .tracker(trackingRange, updateFrequency, true)
                .build();
    }
}
