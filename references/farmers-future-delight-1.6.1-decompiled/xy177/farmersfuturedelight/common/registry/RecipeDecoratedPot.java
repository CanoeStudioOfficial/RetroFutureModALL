/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.InventoryCrafting
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.Ingredient
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.oredict.ShapedOreRecipe
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.Arrays;
import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.ShapedOreRecipe;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.tile.TileEntityDecoratedPot;

public final class RecipeDecoratedPot
extends ShapedOreRecipe {
    public static final ResourceLocation ID = new ResourceLocation("farmers_future_delight", "decorated_pot");

    public RecipeDecoratedPot() {
        super(ID, new ItemStack(FFDItems.DECORATED_POT), new Object[]{" B ", "B B", " B ", Character.valueOf('B'), RecipeDecoratedPot.ingredients()});
        this.setRegistryName(ID);
    }

    private static Ingredient ingredients() {
        ItemStack[] choices = new ItemStack[FFDItems.POTTERY_SHERDS.length + 1];
        choices[0] = new ItemStack(Items.field_151118_aC);
        for (int index = 0; index < FFDItems.POTTERY_SHERDS.length; ++index) {
            choices[index + 1] = new ItemStack(FFDItems.POTTERY_SHERDS[index]);
        }
        return Ingredient.func_193369_a((ItemStack[])choices);
    }

    public ItemStack func_77572_b(InventoryCrafting grid) {
        for (int slot = 0; slot < grid.func_70302_i_(); ++slot) {
            ItemStack back = grid.func_70301_a(slot);
            if (back.func_190926_b()) continue;
            int column = slot % grid.func_174922_i();
            int row = slot / grid.func_174922_i();
            return TileEntityDecoratedPot.createStack(Arrays.asList(back, grid.func_70463_b(column - 1, row + 1), grid.func_70463_b(column + 1, row + 1), grid.func_70463_b(column, row + 2)));
        }
        return ItemStack.field_190927_a;
    }
}

