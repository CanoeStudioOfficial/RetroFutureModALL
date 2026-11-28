package com.canoestudio.retrofuturebuzzybees;

import com.canoestudio.retrofuturecore.client.render.RenderBee;
import com.canoestudio.retrofuturecore.common.entity.EntityBee;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID, value = Side.CLIENT)
public final class BuzzyClientProxy extends BuzzyCommonProxy {
    @Override
    public void preInit(FMLPreInitializationEvent event) {
        RenderingRegistry.registerEntityRenderingHandler(EntityBee.class, RenderBee::new);
    }

    @SubscribeEvent
    public static void onModelRegistry(ModelRegistryEvent event) {
        if (!RFCItems.isHoneyEnabled()) {
            return;
        }
        Item[] items = {RFCItems.HONEY_BOTTLE, RFCItems.HONEYCOMB,
                RFCItems.HONEY_BLOCK, RFCItems.HONEYCOMB_BLOCK,
                RFCItems.BEE_NEST, RFCItems.BEEHIVE};
        for (Item item : items) {
            if (item.getRegistryName() != null) {
                ModelLoader.setCustomModelResourceLocation(item, 0,
                        new ModelResourceLocation(item.getRegistryName(), "inventory"));
            }
        }
    }
}
