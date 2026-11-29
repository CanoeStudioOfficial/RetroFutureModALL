/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.InventoryCrafting
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.ItemArmor
 *  net.minecraft.item.ItemArmor$ArmorMaterial
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.RecipesArmorDyes
 *  net.minecraft.world.World
 *  net.minecraftforge.oredict.DyeUtils
 */
package xy177.farmersfuturedelight.common.registry;

import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.RecipesArmorDyes;
import net.minecraft.world.World;
import net.minecraftforge.oredict.DyeUtils;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.item.ItemLeatherHorseArmor;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public final class FFDRecipeArmorDyes
extends RecipesArmorDyes {
    private static final int[] DYE_COLORS = new int[]{0xF9FFFE, 16351261, 13061821, 3847130, 16701501, 8439583, 15961002, 4673362, 0x9D9D97, 1481884, 8991416, 3949738, 8606770, 6192150, 11546150, 0x1D1D21};
    private final boolean horseArmor;

    public FFDRecipeArmorDyes(boolean horseArmor) {
        this.horseArmor = horseArmor;
    }

    public boolean func_77569_a(InventoryCrafting inventory, World world) {
        return !this.func_77572_b(inventory).func_190926_b();
    }

    public ItemStack func_77572_b(InventoryCrafting inventory) {
        ItemStack output = ItemStack.field_190927_a;
        int red = 0;
        int green = 0;
        int blue = 0;
        int brightness = 0;
        int samples = 0;
        boolean hasDye = false;
        for (int slot = 0; slot < inventory.func_70302_i_(); ++slot) {
            int color;
            ItemStack stack = inventory.func_70301_a(slot);
            if (stack.func_190926_b()) continue;
            if (this.isArmor(stack)) {
                if (!output.func_190926_b()) {
                    return ItemStack.field_190927_a;
                }
                output = stack.func_77946_l();
                output.func_190920_e(1);
                if (this.horseArmor) {
                    if (!ItemLeatherHorseArmor.hasColor(stack)) continue;
                    color = ItemLeatherHorseArmor.getColor(stack);
                } else {
                    ItemArmor armor = (ItemArmor)stack.func_77973_b();
                    if (!armor.func_82816_b_(stack)) continue;
                    color = armor.func_82814_b(stack);
                }
            } else {
                EnumDyeColor dye = FFDRecipeArmorDyes.dyeColor(stack);
                if (dye == null) {
                    return ItemStack.field_190927_a;
                }
                color = DYE_COLORS[dye.func_176765_a()];
                hasDye = true;
            }
            int colorRed = color >> 16 & 0xFF;
            int colorGreen = color >> 8 & 0xFF;
            int colorBlue = color & 0xFF;
            red += colorRed;
            green += colorGreen;
            blue += colorBlue;
            brightness += Math.max(colorRed, Math.max(colorGreen, colorBlue));
            ++samples;
        }
        if (output.func_190926_b() || !hasDye) {
            return ItemStack.field_190927_a;
        }
        float averageBrightness = (float)brightness / (float)samples;
        int maximum = Math.max(red /= samples, Math.max(green /= samples, blue /= samples));
        if (maximum > 0) {
            red = (int)((float)red * averageBrightness / (float)maximum);
            green = (int)((float)green * averageBrightness / (float)maximum);
            blue = (int)((float)blue * averageBrightness / (float)maximum);
        }
        int result = red << 16 | green << 8 | blue;
        if (this.horseArmor) {
            ItemLeatherHorseArmor.setColor(output, result);
        } else {
            ((ItemArmor)output.func_77973_b()).func_82813_b(output, result);
        }
        return output;
    }

    private boolean isArmor(ItemStack stack) {
        if (this.horseArmor) {
            return stack.func_77973_b() == FFDItems.LEATHER_HORSE_ARMOR;
        }
        return stack.func_77973_b() instanceof ItemArmor && ((ItemArmor)stack.func_77973_b()).func_82812_d() == ItemArmor.ArmorMaterial.LEATHER;
    }

    private static EnumDyeColor dyeColor(ItemStack stack) {
        EnumDyeColor color;
        if (!(stack.func_77973_b() != Items.field_151100_aR || FFDConfig.legacyDyeCompatibility || (color = EnumDyeColor.func_176766_a((int)stack.func_77960_j())) != EnumDyeColor.WHITE && color != EnumDyeColor.BLACK && color != EnumDyeColor.BLUE && color != EnumDyeColor.BROWN)) {
            return null;
        }
        return DyeUtils.colorFromStack((ItemStack)stack).orElse(null);
    }
}

