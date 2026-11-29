/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.inventory.InventoryCrafting
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.IRecipe
 *  net.minecraft.item.crafting.Ingredient
 *  net.minecraft.util.NonNullList
 *  net.minecraft.world.World
 *  net.minecraftforge.common.ForgeHooks
 *  net.minecraftforge.oredict.DyeUtils
 *  net.minecraftforge.registries.IForgeRegistryEntry$Impl
 */
package xy177.farmersfuturedelight.common.registry;

import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.oredict.DyeUtils;
import net.minecraftforge.registries.IForgeRegistryEntry;
import xy177.farmersfuturedelight.common.item.ItemBundle;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDRecipeLegacyDyeGate;
import xy177.farmersfuturedelight.common.registry.FFDRegistryEvents;

public final class RecipeBundleDyeing
extends IForgeRegistryEntry.Impl<IRecipe>
implements IRecipe {
    private final EnumDyeColor color;

    public RecipeBundleDyeing(EnumDyeColor color) {
        this.color = color;
        this.setRegistryName("farmers_future_delight", color == EnumDyeColor.WHITE ? "bundle_dyeing" : "bundle_dyeing_" + color.func_176610_l());
    }

    public boolean func_77569_a(InventoryCrafting inventory, World world) {
        return !this.func_77572_b(inventory).func_190926_b();
    }

    public ItemStack func_77572_b(InventoryCrafting inventory) {
        ItemStack bundle = ItemStack.field_190927_a;
        EnumDyeColor dyeColor = null;
        for (int slot = 0; slot < inventory.func_70302_i_(); ++slot) {
            ItemStack stack = inventory.func_70301_a(slot);
            if (stack.func_190926_b()) continue;
            if (ItemBundle.isBundle(stack) && bundle.func_190926_b()) {
                bundle = stack;
                continue;
            }
            if (dyeColor == null && FFDRecipeLegacyDyeGate.allowsDye(stack)) {
                dyeColor = DyeUtils.colorFromStack((ItemStack)stack).orElse(null);
                if (dyeColor != null) continue;
                return ItemStack.field_190927_a;
            }
            return ItemStack.field_190927_a;
        }
        if (bundle.func_190926_b() || dyeColor != this.color || bundle.func_77960_j() == this.color.func_176765_a() + 1) {
            return ItemStack.field_190927_a;
        }
        ItemStack result = bundle.func_77946_l();
        result.func_190920_e(1);
        result.func_77964_b(this.color.func_176765_a() + 1);
        return result;
    }

    public boolean func_194133_a(int width, int height) {
        return width * height >= 2;
    }

    public ItemStack func_77571_b() {
        return new ItemStack(FFDItems.BUNDLE, 1, this.color.func_176765_a() + 1);
    }

    public NonNullList<Ingredient> func_192400_c() {
        NonNullList ingredients = NonNullList.func_191196_a();
        ItemStack[] bundles = new ItemStack[EnumDyeColor.values().length];
        int index = 0;
        for (int metadata = 0; metadata <= bundles.length; ++metadata) {
            if (metadata == this.color.func_176765_a() + 1) continue;
            bundles[index++] = new ItemStack(FFDItems.BUNDLE, 1, metadata);
        }
        ingredients.add((Object)Ingredient.func_193369_a((ItemStack[])bundles));
        ingredients.add((Object)FFDRegistryEvents.dyeIngredient(this.color));
        return ingredients;
    }

    public NonNullList<ItemStack> func_179532_b(InventoryCrafting inventory) {
        return ForgeHooks.defaultRecipeGetRemainingItems((InventoryCrafting)inventory);
    }

    public boolean func_192399_d() {
        return false;
    }

    public String func_193358_e() {
        return "bundle_dyeing";
    }
}

