package com.canoestudio.retrofuturetrailsandtales.common;

import java.util.Arrays;

import com.canoestudio.retrofuturetrailsandtales.Tags;
import com.canoestudio.retrofuturetrailsandtales.TrailsItems;
import com.canoestudio.retrofuturetrailsandtales.tile.TrailsDecoratedPotTileEntity;
import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.ShapedOreRecipe;

public final class TrailsDecoratedPotRecipe extends ShapedOreRecipe {
    private static final ResourceLocation ID =
            new ResourceLocation(Tags.MOD_ID, "decorated_pot");

    public TrailsDecoratedPotRecipe() {
        super(ID, new ItemStack(TrailsItems.DECORATED_POT),
                " B ", "B B", " B ", 'B', ingredients());
        setRegistryName(ID);
    }

    private static Ingredient ingredients() {
        ItemStack[] choices = new ItemStack[
                TrailsItems.POTTERY_SHERDS.length + 1];
        choices[0] = new ItemStack(Items.BRICK);
        for (int index = 0; index < TrailsItems.POTTERY_SHERDS.length;
                ++index) {
            choices[index + 1] =
                    new ItemStack(TrailsItems.POTTERY_SHERDS[index]);
        }
        return Ingredient.fromStacks(choices);
    }

    @Override
    public ItemStack getCraftingResult(InventoryCrafting grid) {
        for (int slot = 0; slot < grid.getSizeInventory(); ++slot) {
            ItemStack back = grid.getStackInSlot(slot);
            if (back.isEmpty()) {
                continue;
            }
            int column = slot % grid.getWidth();
            int row = slot / grid.getWidth();
            return TrailsDecoratedPotTileEntity.createStack(Arrays.asList(
                    back,
                    grid.getStackInRowAndColumn(column - 1, row + 1),
                    grid.getStackInRowAndColumn(column + 1, row + 1),
                    grid.getStackInRowAndColumn(column, row + 2)));
        }
        return ItemStack.EMPTY;
    }
}
