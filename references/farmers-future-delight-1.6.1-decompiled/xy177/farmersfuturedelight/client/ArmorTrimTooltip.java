/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.text.TextFormatting
 *  net.minecraftforge.event.entity.player.ItemTooltipEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.client;

import java.util.Arrays;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import xy177.farmersfuturedelight.api.ArmorTrims;
import xy177.farmersfuturedelight.common.registry.FFDArmorTrims;
import xy177.farmersfuturedelight.common.registry.FFDItems;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class ArmorTrimTooltip {
    private static final int[] CHAT_RGB = new int[]{0, 170, 43520, 43690, 0xAA0000, 0xAA00AA, 0xFFAA00, 0xAAAAAA, 0x555555, 0x5555FF, 0x55FF55, 0x55FFFF, 0xFF5555, 0xFF55FF, 0xFFFF55, 0xFFFFFF};

    private ArmorTrimTooltip() {
    }

    @SubscribeEvent
    public static void tooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        if (event.getToolTip().isEmpty()) {
            return;
        }
        if (stack.func_77973_b() == FFDItems.NETHERITE_UPGRADE_SMITHING_TEMPLATE) {
            event.getToolTip().addAll(1, Arrays.asList(TextFormatting.GRAY + I18n.func_135052_a((String)"item.farmers_future_delight.smithing_template", (Object[])new Object[0]), "", TextFormatting.GRAY + I18n.func_135052_a((String)"item.farmers_future_delight.smithing_template.applies_to", (Object[])new Object[0]), TextFormatting.BLUE + " " + I18n.func_135052_a((String)"item.farmers_future_delight.smithing_template.netherite_upgrade.applies_to", (Object[])new Object[0]), TextFormatting.GRAY + I18n.func_135052_a((String)"item.farmers_future_delight.smithing_template.ingredients", (Object[])new Object[0]), TextFormatting.BLUE + " " + I18n.func_135052_a((String)"item.farmers_future_delight.smithing_template.netherite_upgrade.ingredients", (Object[])new Object[0])));
            return;
        }
        if (ArmorTrims.getArmor(stack) == null) {
            return;
        }
        NBTTagCompound tag = stack.func_77978_p();
        if (tag == null || (tag.func_74762_e("HideFlags") & 0x80) != 0) {
            return;
        }
        ArmorTrims.Trim trim = ArmorTrims.getTrim(stack);
        if (trim == null) {
            return;
        }
        FFDArmorTrims.Template template = FFDArmorTrims.getTemplate(trim.pattern);
        ArmorTrims.Material material = ArmorTrims.getMaterial(trim.material);
        if (template == null || material == null) {
            return;
        }
        TextFormatting color = ArmorTrimTooltip.nearest(material.color);
        event.getToolTip().addAll(1, Arrays.asList(TextFormatting.GRAY + I18n.func_135052_a((String)"item.farmers_future_delight.smithing_template.upgrade", (Object[])new Object[0]), color + " " + I18n.func_135052_a((String)template.translationKey(), (Object[])new Object[0]), color + " " + I18n.func_135052_a((String)material.translationKey, (Object[])new Object[0])));
    }

    private static TextFormatting nearest(int rgb) {
        TextFormatting best = TextFormatting.WHITE;
        int distance = Integer.MAX_VALUE;
        for (TextFormatting format : TextFormatting.values()) {
            int db;
            int dg;
            int candidate;
            int dr;
            int comparison;
            int index = format.func_175746_b();
            if (index < 1 || index >= CHAT_RGB.length || (comparison = (dr = (rgb >> 16) - ((candidate = CHAT_RGB[index]) >> 16)) * dr + (dg = (rgb >> 8 & 0xFF) - (candidate >> 8 & 0xFF)) * dg + (db = (rgb & 0xFF) - (candidate & 0xFF)) * db) >= distance) continue;
            best = format;
            distance = comparison;
        }
        return best;
    }
}

