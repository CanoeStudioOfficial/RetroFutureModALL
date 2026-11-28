package com.canoestudio.retrofuturevillageandpillage;

import com.canoestudio.retrofuturecore.common.registry.RFCVillagerTypes;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.VillagerRegistry.VillagerProfession;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class VillageProfessions {
    private VillageProfessions() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void register(RegistryEvent.Register<VillagerProfession> event) {
        if (!event.getRegistry().containsKey(RFCVillagerTypes.MASON)) {
            RFCVillagerTypes.registerProfessions(event);
        }
    }
}
