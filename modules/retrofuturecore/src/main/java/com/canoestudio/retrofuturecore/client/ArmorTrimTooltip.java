package com.canoestudio.retrofuturecore.client;

import java.util.Arrays;

import net.minecraft.client.resources.I18n;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

import com.canoestudio.retrofuturecore.RetroFutureCore;
import com.canoestudio.retrofuturecore.api.ArmorTrims;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;

@Mod.EventBusSubscriber(modid = RetroFutureCore.MODID, value = Side.CLIENT)
public final class ArmorTrimTooltip {
    private static final int[] CHAT_RGB = {
            0x000000, 0x0000AA, 0x00AA00, 0x00AAAA,
            0xAA0000, 0xAA00AA, 0xFFAA00, 0xAAAAAA,
            0x555555, 0x5555FF, 0x55FF55, 0x55FFFF,
            0xFF5555, 0xFF55FF, 0xFFFF55, 0xFFFFFF
    };
    private static final String TEXT =
            "item." + RetroFutureCore.MODID + ".smithing_template";

    private ArmorTrimTooltip() {
    }

    @SubscribeEvent
    public static void tooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        if (event.getToolTip().isEmpty()) {
            return;
        }
        if (stack.getItem() ==
                RFCItems.NETHERITE_UPGRADE_SMITHING_TEMPLATE) {
            event.getToolTip().addAll(1, Arrays.asList(
                    TextFormatting.GRAY + I18n.format(TEXT),
                    "",
                    TextFormatting.GRAY + I18n.format(TEXT + ".applies_to"),
                    TextFormatting.BLUE + " " + I18n.format(
                            TEXT + ".netherite_upgrade.applies_to"),
                    TextFormatting.GRAY + I18n.format(TEXT + ".ingredients"),
                    TextFormatting.BLUE + " " + I18n.format(
                            TEXT + ".netherite_upgrade.ingredients")));
            return;
        }
        if (ArmorTrims.getArmor(stack) == null) {
            return;
        }
        NBTTagCompound tag = stack.getTagCompound();
        if (tag == null || (tag.getInteger("HideFlags") & 0x80) != 0) {
            return;
        }
        ArmorTrims.Trim trim = ArmorTrims.getTrim(stack);
        if (trim == null) {
            return;
        }
        String patternKey = ArmorTrims.getPatternTranslationKey(trim.pattern);
        ArmorTrims.Material material =
                ArmorTrims.getMaterial(trim.material);
        if (patternKey == null || material == null) {
            return;
        }
        TextFormatting color = nearest(material.color);
        event.getToolTip().addAll(1, Arrays.asList(
                TextFormatting.GRAY + I18n.format(TEXT + ".upgrade"),
                color + " " + I18n.format(patternKey),
                color + " " + I18n.format(material.translationKey)));
    }

    private static TextFormatting nearest(int rgb) {
        TextFormatting best = TextFormatting.WHITE;
        int distance = Integer.MAX_VALUE;
        for (TextFormatting format : TextFormatting.values()) {
            int index = format.getColorIndex();
            if (index < 1 || index >= CHAT_RGB.length) {
                continue;
            }
            int candidate = CHAT_RGB[index];
            int dr = (rgb >> 16) - (candidate >> 16);
            int dg = (rgb >> 8 & 0xFF) - (candidate >> 8 & 0xFF);
            int db = (rgb & 0xFF) - (candidate & 0xFF);
            int comparison = dr * dr + dg * dg + db * db;
            if (comparison < distance) {
                best = format;
                distance = comparison;
            }
        }
        return best;
    }
}
