package com.canoestudio.retrofuturecore.client.model;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.registry.RFCRaidContent;

@Mod.EventBusSubscriber(modid = com.canoestudio.retrofuturecore.api.village.VillageContentSupport.MODID, value = Side.CLIENT)
public final class RaidItemModels {
    private RaidItemModels() {
    }

    @SubscribeEvent
    public static void register(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation(RFCRaidContent.OMINOUS_BOTTLE, 0,
                new ModelResourceLocation(RFCRaidContent.OMINOUS_BOTTLE.getRegistryName(), "inventory"));
    }
}
