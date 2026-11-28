package com.canoestudio.retrofuturevillageandpillage;

import com.canoestudio.retrofuturecore.common.RFCCompat;
import com.canoestudio.retrofuturecore.common.RFCConfig;
import com.canoestudio.retrofuturecore.common.registry.RFCEntities;
import com.canoestudio.retrofuturecore.common.entity.EntityCat;
import com.canoestudio.retrofuturecore.common.entity.EntityCrossbowArrow;
import com.canoestudio.retrofuturecore.common.entity.EntityFox;
import com.canoestudio.retrofuturecore.common.entity.EntityPanda;
import com.canoestudio.retrofuturecore.common.entity.EntityPillager;
import com.canoestudio.retrofuturecore.common.entity.EntityRavager;
import com.canoestudio.retrofuturecore.common.entity.EntityTraderLlama;
import com.canoestudio.retrofuturecore.common.entity.EntityWanderingTrader;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EnumCreatureType;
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
public final class VillageEntities {
    public static final ResourceLocation CAT_ID = RFCEntities.CAT_ID;
    public static final ResourceLocation FOX_ID = RFCEntities.FOX_ID;
    public static final ResourceLocation PANDA_ID = RFCEntities.PANDA_ID;
    public static final ResourceLocation PILLAGER_ID = RFCEntities.PILLAGER_ID;
    public static final ResourceLocation RAVAGER_ID = RFCEntities.RAVAGER_ID;
    public static final ResourceLocation WANDERING_TRADER_ID =
            RFCEntities.WANDERING_TRADER_ID;
    public static final ResourceLocation TRADER_LLAMA_ID = RFCEntities.TRADER_LLAMA_ID;
    public static final ResourceLocation CROSSBOW_ARROW_ID = RFCEntities.CROSSBOW_ARROW_ID;

    private VillageEntities() {
    }

    @SubscribeEvent
    public static void register(RegistryEvent.Register<EntityEntry> event) {
        List<EntityEntry> entries = new ArrayList<>();
        if (RFCCompat.isLocalEntityEnabled(RFCConfig.catMode,
                RFCCompat.Feature.CAT, CAT_ID, "cat")) {
            entries.add(entity(CAT_ID, EntityCat.class, "cat", 14, 80, 3,
                    0x3B3834, 0xD6C6A8));
        }
        if (RFCCompat.isLocalEntityEnabled(RFCConfig.foxMode,
                RFCCompat.Feature.FOX, FOX_ID, "fox")) {
            entries.add(entity(FOX_ID, EntityFox.class, "fox", 15, 80, 3,
                    0xC86732, 0xE7E4DD));
        }
        if (RFCCompat.isLocalEntityEnabled(RFCConfig.pandaMode,
                RFCCompat.Feature.PANDA, PANDA_ID, "panda")) {
            entries.add(entity(PANDA_ID, EntityPanda.class, "panda", 16, 80, 3,
                    0xD9D9D9, 0x302B2B));
        }
        if (RFCCompat.isLocalEntityEnabled(RFCConfig.pillagerMode,
                RFCCompat.Feature.PILLAGER, PILLAGER_ID, "pillager")) {
            entries.add(entity(PILLAGER_ID, EntityPillager.class, "pillager", 18, 80, 3,
                    0x532E2E, 0x6D7F82));
        }
        if (RFCCompat.isLocalEntityEnabled(RFCConfig.ravagerMode,
                RFCCompat.Feature.RAVAGER, RAVAGER_ID, "ravager")) {
            entries.add(entity(RAVAGER_ID, EntityRavager.class, "ravager", 19, 80, 3,
                    0x756B5B, 0x463B2E));
        }
        if (RFCCompat.isLocalEntityEnabled(RFCConfig.wanderingTraderMode,
                RFCCompat.Feature.WANDERING_TRADER, WANDERING_TRADER_ID,
                "wandering_trader")) {
            entries.add(entity(WANDERING_TRADER_ID, EntityWanderingTrader.class,
                    "wandering_trader", 20, 80, 3, 0x456296, 0xAB8D50));
        }
        if (RFCCompat.isLocalEntityEnabled(RFCConfig.wanderingTraderMode,
                RFCCompat.Feature.WANDERING_TRADER, TRADER_LLAMA_ID,
                "trader_llama")) {
            entries.add(entity(TRADER_LLAMA_ID, EntityTraderLlama.class,
                    "trader_llama", 21, 80, 3, 0xEAA430, 0x456296));
        }
        entries.add(EntityEntryBuilder.<EntityCrossbowArrow>create()
                .entity(EntityCrossbowArrow.class).id(CROSSBOW_ARROW_ID, 17)
                .name(Tags.MOD_ID + ".crossbow_arrow").tracker(64, 20, false).build());
        event.getRegistry().registerAll(entries.toArray(new EntityEntry[0]));
    }

    public static void registerSpawns() {
        if (RFCConfig.foxMode != RFCConfig.FeatureMode.DISABLED) {
            Set<Biome> taigas = new LinkedHashSet<>();
            taigas.add(Biomes.TAIGA);
            taigas.add(Biomes.COLD_TAIGA);
            taigas.add(Biomes.MUTATED_TAIGA);
            taigas.add(Biomes.MUTATED_TAIGA_COLD);
            EntityRegistry.addSpawn(EntityFox.class, 8, 2, 4,
                    EnumCreatureType.CREATURE, taigas.toArray(new Biome[0]));
        }
        if (RFCConfig.pandaMode != RFCConfig.FeatureMode.DISABLED
                && RFCConfig.bambooMode != RFCConfig.FeatureMode.DISABLED) {
            EntityRegistry.addSpawn(EntityPanda.class, 1, 1, 2,
                    EnumCreatureType.CREATURE, Biomes.JUNGLE);
            Biome bamboo = ForgeRegistries.BIOMES.getValue(
                    new ResourceLocation(Tags.MOD_ID, "bamboo_jungle"));
            if (bamboo != null) {
                EntityRegistry.addSpawn(EntityPanda.class, 80, 1, 2,
                        EnumCreatureType.CREATURE, bamboo);
            }
        }
    }

    private static <E extends Entity> EntityEntry entity(ResourceLocation id,
            Class<? extends E> type, String name, int networkId, int trackingRange,
            int updateFrequency, int primaryEgg, int secondaryEgg) {
        return EntityEntryBuilder.<E>create().entity(type).id(id, networkId)
                .name(Tags.MOD_ID + "." + name)
                .tracker(trackingRange, updateFrequency, true)
                .egg(primaryEgg, secondaryEgg).build();
    }

}
