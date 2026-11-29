package com.canoestudio.retrofuturebundlesofbravery;

import com.canoestudio.retrofuturebundlesofbravery.item.ItemBundle;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.item.ItemStack;
import java.util.List;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID, value = Side.CLIENT)
public final class BundleClientProxy extends BundleCommonProxy {
    @SubscribeEvent
    public static void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation(BundleItems.BUNDLE, 0,
                new ModelResourceLocation(Tags.MOD_ID + ":bundle", "inventory"));
        EnumDyeColor[] colors = EnumDyeColor.values();
        for (int meta = 1; meta <= colors.length; meta++) {
            String color = colors[meta - 1] == EnumDyeColor.SILVER
                    ? "light_gray" : colors[meta - 1].getName();
            ModelLoader.setCustomModelResourceLocation(BundleItems.BUNDLE, meta,
                    new ModelResourceLocation(Tags.MOD_ID + ":" + color + "_bundle",
                            "inventory"));
        }
    }

    @SubscribeEvent
    public static void tooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        if (!ItemBundle.isBundle(stack)) {
            return;
        }
        List<String> tooltip = event.getToolTip();
        java.util.List<ItemStack> contents = ItemBundle.contents(stack);
        if (contents.isEmpty()) {
            tooltip.add(TextFormatting.GRAY + I18n.format(
                    "item.retrofuturebundlesofbravery.bundle.empty.description"));
            return;
        }
        int itemCount = 0;
        for (ItemStack stored : contents) {
            itemCount += stored.getCount();
        }
        tooltip.add(TextFormatting.GRAY + I18n.format(
                "item.retrofuturebundlesofbravery.bundle.capacity",
                itemCount, 64));
        for (ItemStack stored : contents) {
            tooltip.add(TextFormatting.DARK_GRAY + " - "
                    + stored.getDisplayName() + " x" + stored.getCount());
        }
    }
}
