/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockShulkerBox
 *  net.minecraft.inventory.InventoryCrafting
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.Item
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

import net.minecraft.block.Block;
import net.minecraft.block.BlockShulkerBox;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.oredict.DyeUtils;
import net.minecraftforge.registries.IForgeRegistryEntry;
import xy177.farmersfuturedelight.common.registry.FFDRegistryEvents;

public final class RecipeShulkerBoxDyeing
extends IForgeRegistryEntry.Impl<IRecipe>
implements IRecipe {
    private final EnumDyeColor color;

    public RecipeShulkerBoxDyeing(EnumDyeColor color) {
        this.color = color;
    }

    public boolean func_77569_a(InventoryCrafting inventory, World world) {
        return !this.func_77572_b(inventory).func_190926_b();
    }

    public ItemStack func_77572_b(InventoryCrafting inventory) {
        ItemStack box = ItemStack.field_190927_a;
        EnumDyeColor dyeColor = null;
        Block targetBlock = BlockShulkerBox.func_190952_a((EnumDyeColor)this.color);
        for (int slot = 0; slot < inventory.func_70302_i_(); ++slot) {
            ItemStack stack = inventory.func_70301_a(slot);
            if (stack.func_190926_b()) continue;
            Block inputBlock = Block.func_149634_a((Item)stack.func_77973_b());
            if (inputBlock instanceof BlockShulkerBox && box.func_190926_b()) {
                if (inputBlock == targetBlock) {
                    return ItemStack.field_190927_a;
                }
                box = stack;
                continue;
            }
            if (dyeColor == null) {
                dyeColor = DyeUtils.colorFromStack((ItemStack)stack).orElse(null);
                if (dyeColor != null) continue;
                return ItemStack.field_190927_a;
            }
            return ItemStack.field_190927_a;
        }
        if (box.func_190926_b() || dyeColor != this.color) {
            return ItemStack.field_190927_a;
        }
        ItemStack result = this.func_77571_b();
        if (box.func_77942_o()) {
            result.func_77982_d(box.func_77978_p().func_74737_b());
        }
        return result;
    }

    public boolean func_194133_a(int width, int height) {
        return width * height >= 2;
    }

    public ItemStack func_77571_b() {
        return new ItemStack(BlockShulkerBox.func_190952_a((EnumDyeColor)this.color));
    }

    public NonNullList<Ingredient> func_192400_c() {
        NonNullList ingredients = NonNullList.func_191196_a();
        ItemStack[] boxes = new ItemStack[EnumDyeColor.values().length - 1];
        int index = 0;
        for (EnumDyeColor sourceColor : EnumDyeColor.values()) {
            if (sourceColor == this.color) continue;
            boxes[index++] = new ItemStack(BlockShulkerBox.func_190952_a((EnumDyeColor)sourceColor));
        }
        ingredients.add((Object)Ingredient.func_193369_a((ItemStack[])boxes));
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
        return "shulker_box_dyeing";
    }
}

