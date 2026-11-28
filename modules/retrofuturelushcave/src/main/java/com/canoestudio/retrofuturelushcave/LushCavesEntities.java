package com.canoestudio.retrofuturelushcave;

import com.canoestudio.retrofuturecore.common.RFCConfig;
import com.canoestudio.retrofuturecore.common.entity.EntityAxolotl;
import com.canoestudio.retrofuturecore.common.entity.EntityGlowItemFrame;
import com.canoestudio.retrofuturecore.common.entity.EntityGlowSquid;
import com.canoestudio.retrofuturecore.common.entity.EntityGoat;
import com.canoestudio.retrofuturecore.common.registry.RFCBiomes;
import com.canoestudio.retrofuturecore.common.registry.RFCEntities;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class LushCavesEntities {
    private LushCavesEntities() {
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void register(RegistryEvent.Register<EntityEntry> event) {
        List<EntityEntry> entities = new ArrayList<>();
        if (RFCEntities.isLocalGlowSquidEnabled()) {
            entities.add(entity(RFCEntities.GLOW_SQUID_ID, EntityGlowSquid.class,
                    "glow_squid", 0, 64, 1, 0x095B71, 0x85F1FF));
            net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(
                    EntityGlowSquid.class, EntityLiving.SpawnPlacementType.IN_WATER);
        }
        if (RFCEntities.isLocalAxolotlEnabled()) {
            entities.add(entity(RFCEntities.AXOLOTL_ID, EntityAxolotl.class,
                    "axolotl", 5, 80, 3, 0xFBC1E3, 0xA62D74));
            net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(
                    EntityAxolotl.class, EntityLiving.SpawnPlacementType.IN_WATER);
        }
        if (RFCEntities.isLocalGoatEnabled()) {
            entities.add(entity(RFCEntities.GOAT_ID, EntityGoat.class,
                    "goat", 6, 80, 3, 0xAFAFAD, 0x876C57));
            net.minecraft.entity.EntitySpawnPlacementRegistry.setPlacementType(
                    EntityGoat.class, EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (RFCEntities.isLocalGlowItemFrameEnabled()) {
            entities.add(entity(RFCEntities.GLOW_ITEM_FRAME_ID,
                    EntityGlowItemFrame.class, "glow_item_frame", 4, 64, 1));
        }
        event.getRegistry().registerAll(entities.toArray(new EntityEntry[0]));
    }

    @SubscribeEvent
    public static void remapLegacyIds(RegistryEvent.MissingMappings<EntityEntry> event) {
        for (RegistryEvent.MissingMappings.Mapping<EntityEntry> mapping
                : event.getAllMappings()) {
            if (!"farmers_future_delight".equals(mapping.key.getNamespace())
                    && !"retrofuturecore".equals(mapping.key.getNamespace())) {
                continue;
            }
            EntityEntry target = ForgeRegistries.ENTITIES.getValue(
                    new ResourceLocation(Tags.MOD_ID, mapping.key.getPath()));
            if (target != null) {
                mapping.remap(target);
            }
        }
    }

    public static void registerSpawns() {
        if (RFCEntities.isLocalGlowSquidEnabled() && RFCConfig.glowSquidSpawnWeight > 0) {
            Set<Biome> overworld = new LinkedHashSet<>();
            for (Biome biome : ForgeRegistries.BIOMES) {
                Set<BiomeDictionary.Type> types = BiomeDictionary.getTypes(biome);
                if (biome != net.minecraft.init.Biomes.VOID
                        && !types.contains(BiomeDictionary.Type.NETHER)
                        && !types.contains(BiomeDictionary.Type.END)
                        && !types.contains(BiomeDictionary.Type.VOID)) {
                    overworld.add(biome);
                }
            }
            EntityRegistry.addSpawn(EntityGlowSquid.class, RFCConfig.glowSquidSpawnWeight,
                    RFCConfig.glowSquidMinGroupSize, RFCConfig.glowSquidMaxGroupSize,
                    RFCEntities.UNDERGROUND_WATER_CREATURE,
                    overworld.toArray(new Biome[0]));
        }
        if (RFCEntities.isLocalGoatEnabled() && RFCConfig.goatSpawnWeight > 0) {
            EntityRegistry.addSpawn(EntityGoat.class, RFCConfig.goatSpawnWeight,
                    RFCConfig.goatMinGroupSize, RFCConfig.goatMaxGroupSize,
                    EnumCreatureType.CREATURE, RFCBiomes.SNOWY_SLOPES,
                    RFCBiomes.JAGGED_PEAKS, RFCBiomes.FROZEN_PEAKS);
        }
    }

    private static <E extends Entity> EntityEntry entity(ResourceLocation id,
                                                         Class<? extends E> type,
                                                         String name, int networkId,
                                                         int trackingRange,
                                                         int updateFrequency) {
        return EntityEntryBuilder.<E>create().entity(type).id(id, networkId)
                .name(Tags.MOD_ID + "." + name)
                .tracker(trackingRange, updateFrequency, true).build();
    }

    private static <E extends Entity> EntityEntry entity(ResourceLocation id,
                                                         Class<? extends E> type,
                                                         String name, int networkId,
                                                         int trackingRange,
                                                         int updateFrequency,
                                                         int primaryEgg,
                                                         int secondaryEgg) {
        return EntityEntryBuilder.<E>create().entity(type).id(id, networkId)
                .name(Tags.MOD_ID + "." + name)
                .tracker(trackingRange, updateFrequency, true)
                .egg(primaryEgg, secondaryEgg).build();
    }
}
