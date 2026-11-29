package com.canoestudio.retrofuturecore.common.registry;

import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.canoestudio.retrofuturecore.common.RFCConfig;

public final class RFCRecipeLegacyDyeGate extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe {
    private final IRecipe delegate;

    public RFCRecipeLegacyDyeGate(IRecipe delegate) {
        this.delegate = delegate;
    }

    @Override
    public boolean matches(InventoryCrafting inventory, World world) {
        return isEnabled() && allowsLegacyDyes(inventory) && delegate.matches(inventory, world);
    }

    @Override
    public ItemStack getCraftingResult(InventoryCrafting inventory) {
        return isEnabled() && allowsLegacyDyes(inventory)
                ? delegate.getCraftingResult(inventory) : ItemStack.EMPTY;
    }

    @Override
    public boolean canFit(int width, int height) {
        return delegate.canFit(width, height);
    }

    @Override
    public ItemStack getRecipeOutput() {
        return delegate.getRecipeOutput();
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(InventoryCrafting inventory) {
        return delegate.getRemainingItems(inventory);
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        return delegate.getIngredients();
    }

    @Override
    public boolean isDynamic() {
        return delegate.isDynamic();
    }

    @Override
    public String getGroup() {
        return delegate.getGroup();
    }

    private static boolean allowsLegacyDyes(InventoryCrafting inventory) {
        for (int slot = 0; slot < inventory.getSizeInventory(); slot++) {
            if (!allowsDye(inventory.getStackInSlot(slot))) return false;
        }
        return true;
    }

    public static boolean allowsDye(ItemStack stack) {
        return RFCConfig.legacyDyeCompatibility
                || stack.getItem() != Items.DYE
                || !isSeparatedColor(stack.getMetadata());
    }

    public static Ingredient dyeIngredient(EnumDyeColor color) {
        return Ingredient.fromStacks(dyeStack(color), legacyDyeStack(color));
    }

    private static ItemStack dyeStack(EnumDyeColor color) {
        Item item = separatedDyeItem(color);
        return item == null
                ? new ItemStack(Items.DYE, 1, color.getDyeDamage())
                : new ItemStack(item);
    }

    private static ItemStack legacyDyeStack(EnumDyeColor color) {
        return RFCConfig.legacyDyeCompatibility
                ? new ItemStack(Items.DYE, 1, color.getDyeDamage())
                : ItemStack.EMPTY;
    }

    private static Item separatedDyeItem(EnumDyeColor color) {
        if (color == EnumDyeColor.WHITE) return RFCItems.WHITE_DYE;
        if (color == EnumDyeColor.BLACK) return RFCItems.BLACK_DYE;
        if (color == EnumDyeColor.BLUE) return RFCItems.BLUE_DYE;
        if (color == EnumDyeColor.BROWN) return RFCItems.BROWN_DYE;
        return null;
    }

    private boolean isEnabled() {
        return !(delegate instanceof net.minecraft.item.crafting.RecipesBanners.RecipeAddPattern)
                || com.canoestudio.retrofuturecore.api.village.VillageContentSupport
                        .item("loom") == null;
    }

    private static boolean isSeparatedColor(int metadata) {
        return metadata == EnumDyeColor.WHITE.getDyeDamage()
                || metadata == EnumDyeColor.BLACK.getDyeDamage()
                || metadata == EnumDyeColor.BLUE.getDyeDamage()
                || metadata == EnumDyeColor.BROWN.getDyeDamage();
    }

}
