package com.canoestudio.retrofuturebundlesofbravery;

import com.canoestudio.retrofuturebundlesofbravery.item.ItemBundle;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import com.canoestudio.retrofuturecore.common.RFCCreativeTabs;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class BundleItems {
    public static final Item BUNDLE = new ItemBundle()
            .setRegistryName(Tags.MOD_ID, "bundle")
            .setTranslationKey(Tags.MOD_ID + ".bundle")
            .setCreativeTab(CreativeTabs.MISC);

    private BundleItems() {
    }

    @SubscribeEvent
    public static void register(RegistryEvent.Register<Item> event) {
        BUNDLE.setCreativeTab(RFCCreativeTabs.forItem(BUNDLE));
        event.getRegistry().register(BUNDLE);
    }
}
