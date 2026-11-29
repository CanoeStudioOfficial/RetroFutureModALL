package com.canoestudio.retrofuturebundlesofbravery;

import com.canoestudio.retrofuturecore.core.RFCBundleHooks;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public class BundleCommonProxy {
    public void preInit(FMLPreInitializationEvent event) {
        BundleNetwork.init();
        RFCBundleHooks.setHandler(new BundleInteraction());
    }

    public void init(FMLInitializationEvent event) {
        for (EnumDyeColor color : EnumDyeColor.values()) {
            ForgeRegistries.RECIPES.register(new BundleDyeRecipe(color));
        }
    }

    public void postInit(FMLPostInitializationEvent event) {
    }
}
