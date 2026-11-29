package com.canoestudio.retrofuturebundlesofbravery;

import com.canoestudio.retrofuturebundlesofbravery.item.ItemBundle;
import com.canoestudio.retrofuturecore.common.registry.RFCRecipeLegacyDyeGate;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.registries.IForgeRegistryEntry;

public final class BundleDyeRecipe
        extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe {
    private final EnumDyeColor color;

    public BundleDyeRecipe(EnumDyeColor color) {
        this.color = color;
        setRegistryName(Tags.MOD_ID, color == EnumDyeColor.WHITE
                ? "bundle_dyeing" : "bundle_dyeing_" + color.getName());
    }

    @Override
    public boolean matches(InventoryCrafting inventory, World world) {
        return !getCraftingResult(inventory).isEmpty();
    }

    @Override
    public ItemStack getCraftingResult(InventoryCrafting inventory) {
        ItemStack bundle = ItemStack.EMPTY;
        EnumDyeColor dye = null;
        for (int slot = 0; slot < inventory.getSizeInventory(); ++slot) {
            ItemStack stack = inventory.getStackInSlot(slot);
            if (stack.isEmpty()) {
                continue;
            }
            if (ItemBundle.isBundle(stack) && bundle.isEmpty()) {
                bundle = stack;
            } else if (dye == null && RFCRecipeLegacyDyeGate.allowsDye(stack)) {
                dye = net.minecraftforge.oredict.DyeUtils.colorFromStack(stack)
                        .orElse(null);
                if (dye == null) {
                    return ItemStack.EMPTY;
                }
            } else {
                return ItemStack.EMPTY;
            }
        }
        if (bundle.isEmpty() || dye != color
                || bundle.getMetadata() == color.getMetadata() + 1) {
            return ItemStack.EMPTY;
        }
        ItemStack result = bundle.copy();
        result.setCount(1);
        result.setItemDamage(color.getMetadata() + 1);
        return result;
    }

    @Override
    public boolean canFit(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public ItemStack getRecipeOutput() {
        return new ItemStack(BundleItems.BUNDLE, 1, color.getMetadata() + 1);
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> ingredients = NonNullList.create();
        ItemStack[] bundles = new ItemStack[17];
        int index = 0;
        for (int metadata = 0; metadata <= 16; ++metadata) {
            if (metadata != color.getMetadata() + 1) {
                bundles[index++] = new ItemStack(
                        BundleItems.BUNDLE, 1, metadata);
            }
        }
        ingredients.add(Ingredient.fromStacks(bundles));
        ingredients.add(RFCRecipeLegacyDyeGate.dyeIngredient(color));
        return ingredients;
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(
            InventoryCrafting inventory) {
        return ForgeHooks.defaultRecipeGetRemainingItems(inventory);
    }

    @Override
    public boolean isDynamic() {
        return false;
    }

    @Override
    public String getGroup() {
        return "bundle_dyeing";
    }
}
