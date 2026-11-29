package com.canoestudio.retrofuturebundlesofbravery;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID, value = Side.CLIENT)
public final class BundleClientProxy extends BundleCommonProxy {
    @SubscribeEvent
    public static void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation(BundleItems.BUNDLE, 0,
                new ModelResourceLocation(Tags.MOD_ID + ":bundle", "inventory"));
        EnumDyeColor[] colors = EnumDyeColor.values();
        for (int meta = 1; meta <= colors.length; meta++) {
            String color = BundleClientEvents.modelName(meta);
            ModelLoader.setCustomModelResourceLocation(BundleItems.BUNDLE, meta,
                    new ModelResourceLocation(Tags.MOD_ID + ":" + color,
                            "inventory"));
        }
    }
}
