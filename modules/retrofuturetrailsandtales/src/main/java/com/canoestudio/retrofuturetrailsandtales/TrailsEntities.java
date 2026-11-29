package com.canoestudio.retrofuturetrailsandtales;

import com.canoestudio.retrofuturetrailsandtales.common.entity.EntityCamel;
import com.canoestudio.retrofuturetrailsandtales.common.entity.EntitySniffer;
import com.canoestudio.retrofuturetrailsandtales.common.entity.TrailsChestBoat;
import com.canoestudio.retrofuturetrailsandtales.common.entity.TrailsFutureBoat;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntitySpawnPlacementRegistry;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.init.Biomes;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;
import net.minecraftforge.fml.common.registry.EntityRegistry;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class TrailsEntities {
    public static final ResourceLocation SNIFFER_ID = id("sniffer");
    public static final ResourceLocation CAMEL_ID = id("camel");
    public static final ResourceLocation BOAT_ID = id("boat");
    public static final ResourceLocation CHEST_BOAT_ID = id("chest_boat");

    private TrailsEntities() {
    }

    @SubscribeEvent
    public static void register(RegistryEvent.Register<EntityEntry> event) {
        event.getRegistry().registerAll(
                entity(SNIFFER_ID, EntitySniffer.class, "sniffer", 32,
                        0x87261B, 0x25A4A8),
                entity(CAMEL_ID, EntityCamel.class, "camel", 33,
                        0xFCCB69, 0xCB9167),
                vehicle(BOAT_ID, TrailsFutureBoat.class, "boat", 28),
                vehicle(CHEST_BOAT_ID, TrailsChestBoat.class,
                        "chest_boat", 29));
        EntitySpawnPlacementRegistry.setPlacementType(EntitySniffer.class,
                EntityLiving.SpawnPlacementType.ON_GROUND);
        EntitySpawnPlacementRegistry.setPlacementType(EntityCamel.class,
                EntityLiving.SpawnPlacementType.ON_GROUND);
    }

    public static void registerSpawns() {
        EntityRegistry.addSpawn(EntitySniffer.class, 1, 1, 2,
                EnumCreatureType.CREATURE, Biomes.JUNGLE, Biomes.JUNGLE_HILLS);
        EntityRegistry.addSpawn(EntityCamel.class, 1, 1, 2,
                EnumCreatureType.CREATURE, Biomes.DESERT, Biomes.DESERT_HILLS);
    }

    private static <E extends Entity> EntityEntry entity(ResourceLocation id,
            Class<? extends E> type, String name, int networkId, int primary, int secondary) {
        return EntityEntryBuilder.<E>create().entity(type).id(id, networkId)
                .name(Tags.MOD_ID + "." + name).tracker(80, 3, true)
                .egg(primary, secondary).build();
    }

    private static ResourceLocation id(String page) {
        return new ResourceLocation(Tags.MOD_ID, page);
    }

    private static <E extends Entity> EntityEntry vehicle(
            ResourceLocation id, Class<? extends E> type,
            String name, int networkId) {
        return EntityEntryBuilder.<E>create().entity(type)
                .id(id, networkId).name(Tags.MOD_ID + "." + name)
                .tracker(80, 3, true).build();
    }

}
