package com.canoestudio.retrofuturebuzzybees;

import com.canoestudio.retrofuturecore.common.entity.EntityBee;
import com.canoestudio.retrofuturecore.common.registry.RFCEntities;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class BuzzyEntities {
    private BuzzyEntities() {
    }

    @SubscribeEvent
    public static void register(RegistryEvent.Register<EntityEntry> event) {
        if (!RFCEntities.isLocalBeeEnabled()) {
            return;
        }
        event.getRegistry().register(EntityEntryBuilder.<EntityBee>create()
                .entity(EntityBee.class)
                .id(RFCEntities.BEE_ID, 2)
                .name(Tags.MOD_ID + ".bee")
                .tracker(64, 3, true)
                .egg(0xE5D5A0, 0xA45E32)
                .build());
    }
}
