package com.canoestudio.retrofuturenetherupdate;

import com.canoestudio.retrofuturecore.common.RFCConfig;
import com.canoestudio.retrofuturecore.common.entity.EntityHoglin;
import com.canoestudio.retrofuturecore.common.entity.EntityPiglin;
import com.canoestudio.retrofuturecore.common.entity.EntityPiglinBrute;
import com.canoestudio.retrofuturecore.common.entity.EntityStrider;
import com.canoestudio.retrofuturecore.common.entity.EntityZoglin;
import com.canoestudio.retrofuturecore.common.registry.RFCEntities;
import com.canoestudio.retrofuturecore.common.world.nether.NetherSpawns;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntitySpawnPlacementRegistry;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class NetherEntities {
    public static final ResourceLocation PIGLIN_ID = RFCEntities.PIGLIN_ID;
    public static final ResourceLocation PIGLIN_BRUTE_ID = RFCEntities.PIGLIN_BRUTE_ID;
    public static final ResourceLocation STRIDER_ID = RFCEntities.STRIDER_ID;
    public static final ResourceLocation HOGLIN_ID = RFCEntities.HOGLIN_ID;
    public static final ResourceLocation ZOGLIN_ID = RFCEntities.ZOGLIN_ID;

    private NetherEntities() {
    }

    @SubscribeEvent
    public static void register(RegistryEvent.Register<EntityEntry> event) {
        List<EntityEntry> entries = new ArrayList<>();
        if (RFCConfig.piglinMode != RFCConfig.FeatureMode.DISABLED) {
            entries.add(entity(PIGLIN_ID, EntityPiglin.class, "piglin", 25,
                    0x995F40, 0xF9F3A4));
            EntitySpawnPlacementRegistry.setPlacementType(EntityPiglin.class,
                    EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (RFCConfig.piglinBruteMode != RFCConfig.FeatureMode.DISABLED) {
            entries.add(entity(PIGLIN_BRUTE_ID, EntityPiglinBrute.class, "piglin_brute",
                    26, 0x592A10, 0xF9F3A4));
        }
        if (RFCConfig.striderMode != RFCConfig.FeatureMode.DISABLED) {
            entries.add(entity(STRIDER_ID, EntityStrider.class, "strider", 24,
                    0x9C3436, 0x4D494D));
            EntitySpawnPlacementRegistry.setPlacementType(EntityStrider.class,
                    NetherSpawns.lavaPlacement());
        }
        if (RFCConfig.hoglinMode != RFCConfig.FeatureMode.DISABLED) {
            entries.add(entity(HOGLIN_ID, EntityHoglin.class, "hoglin", 22,
                    0xC66E55, 0x5F6464));
            EntitySpawnPlacementRegistry.setPlacementType(EntityHoglin.class,
                    EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        if (RFCConfig.zoglinMode != RFCConfig.FeatureMode.DISABLED) {
            entries.add(entity(ZOGLIN_ID, EntityZoglin.class, "zoglin", 23,
                    0xC66E55, 0xE6E6E6));
            EntitySpawnPlacementRegistry.setPlacementType(EntityZoglin.class,
                    EntityLiving.SpawnPlacementType.ON_GROUND);
        }
        event.getRegistry().registerAll(entries.toArray(new EntityEntry[0]));
    }

    private static <E extends Entity> EntityEntry entity(ResourceLocation id,
            Class<? extends E> type, String name, int networkId, int primaryEgg,
            int secondaryEgg) {
        return EntityEntryBuilder.<E>create()
                .entity(type)
                .id(id, networkId)
                .name(Tags.MOD_ID + "." + name)
                .tracker(80, 3, true)
                .egg(primaryEgg, secondaryEgg)
                .build();
    }
}
