package com.canoestudio.retrofuturetrailsandtales.item;

import java.util.List;

import javax.annotation.Nullable;

import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import com.canoestudio.retrofuturecore.api.IArmorTrimTemplate;
import com.canoestudio.retrofuturetrailsandtales.Tags;

public final class ItemArmorTrimTemplate extends Item
        implements IArmorTrimTemplate {
    public static final String TEXT =
            "item." + Tags.MOD_ID + ".smithing_template";
    public final ResourceLocation pattern;

    public ItemArmorTrimTemplate(String name) {
        String path = name + "_armor_trim_smithing_template";
        pattern = new ResourceLocation("minecraft", name);
        setRegistryName(Tags.MOD_ID, path);
        setTranslationKey(Tags.MOD_ID + "." + path);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(ItemStack stack, @Nullable World world,
                               List<String> lines, ITooltipFlag flag) {
        lines.add(TextFormatting.GRAY + I18n.format(TEXT));
        lines.add("");
        lines.add(TextFormatting.GRAY + I18n.format(TEXT + ".applies_to"));
        lines.add(TextFormatting.BLUE + " "
                + I18n.format(TEXT + ".armor_trim.applies_to"));
        lines.add(TextFormatting.GRAY + I18n.format(TEXT + ".ingredients"));
        lines.add(TextFormatting.BLUE + " "
                + I18n.format(TEXT + ".armor_trim.ingredients"));
    }
}
