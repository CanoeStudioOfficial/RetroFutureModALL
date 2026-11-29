/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.client.util.ITooltipFlag
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.text.TextFormatting
 *  net.minecraft.util.text.translation.I18n
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.common.item;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.common.FFDCreativeTab;

public final class ItemArmorTrimTemplate
extends Item {
    public static final String TEXT = "item.farmers_future_delight.smithing_template";
    public final ResourceLocation pattern;

    public ItemArmorTrimTemplate(String name) {
        String path = name + "_armor_trim_smithing_template";
        this.pattern = new ResourceLocation("minecraft", name);
        this.setRegistryName("farmers_future_delight", path);
        this.func_77655_b("farmers_future_delight." + path);
        this.func_77637_a(FFDCreativeTab.INSTANCE);
    }

    @SideOnly(value=Side.CLIENT)
    public void func_77624_a(ItemStack stack, @Nullable World world, List<String> lines, ITooltipFlag flag) {
        lines.add(TextFormatting.GRAY + I18n.func_74838_a((String)TEXT));
        lines.add("");
        lines.add(TextFormatting.GRAY + I18n.func_74838_a((String)"item.farmers_future_delight.smithing_template.applies_to"));
        lines.add(TextFormatting.BLUE + " " + I18n.func_74838_a((String)"item.farmers_future_delight.smithing_template.armor_trim.applies_to"));
        lines.add(TextFormatting.GRAY + I18n.func_74838_a((String)"item.farmers_future_delight.smithing_template.ingredients"));
        lines.add(TextFormatting.BLUE + " " + I18n.func_74838_a((String)"item.farmers_future_delight.smithing_template.armor_trim.ingredients"));
    }
}

