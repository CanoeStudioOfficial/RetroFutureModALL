/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.InventoryCrafting
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.IRecipe
 *  net.minecraft.item.crafting.Ingredient
 *  net.minecraft.item.crafting.RecipesBanners$RecipeAddPattern
 *  net.minecraft.util.NonNullList
 *  net.minecraft.world.World
 *  net.minecraftforge.registries.IForgeRegistryEntry$Impl
 */
package xy177.farmersfuturedelight.common.registry;

import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.crafting.RecipesBanners;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import net.minecraftforge.registries.IForgeRegistryEntry;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public final class FFDRecipeLegacyDyeGate
extends IForgeRegistryEntry.Impl<IRecipe>
implements IRecipe {
    private final IRecipe delegate;

    public FFDRecipeLegacyDyeGate(IRecipe delegate) {
        this.delegate = delegate;
    }

    public boolean func_77569_a(InventoryCrafting inventory, World world) {
        return this.isEnabled() && FFDRecipeLegacyDyeGate.allowsLegacyDyes(inventory) && this.delegate.func_77569_a(inventory, world);
    }

    public ItemStack func_77572_b(InventoryCrafting inventory) {
        return this.isEnabled() && FFDRecipeLegacyDyeGate.allowsLegacyDyes(inventory) ? this.delegate.func_77572_b(inventory) : ItemStack.field_190927_a;
    }

    public boolean func_194133_a(int width, int height) {
        return this.delegate.func_194133_a(width, height);
    }

    public ItemStack func_77571_b() {
        return this.delegate.func_77571_b();
    }

    public NonNullList<ItemStack> func_179532_b(InventoryCrafting inventory) {
        return this.delegate.func_179532_b(inventory);
    }

    public NonNullList<Ingredient> func_192400_c() {
        return this.delegate.func_192400_c();
    }

    public boolean func_192399_d() {
        return this.delegate.func_192399_d();
    }

    public String func_193358_e() {
        return this.delegate.func_193358_e();
    }

    private static boolean allowsLegacyDyes(InventoryCrafting inventory) {
        for (int slot = 0; slot < inventory.func_70302_i_(); ++slot) {
            if (FFDRecipeLegacyDyeGate.allowsDye(inventory.func_70301_a(slot))) continue;
            return false;
        }
        return true;
    }

    static boolean allowsDye(ItemStack stack) {
        return FFDConfig.legacyDyeCompatibility || stack.func_77973_b() != Items.field_151100_aR || !FFDRecipeLegacyDyeGate.isSeparatedColor(stack.func_77960_j());
    }

    private boolean isEnabled() {
        return !(this.delegate instanceof RecipesBanners.RecipeAddPattern) || !FFDItems.isItemRegistered(FFDItems.LOOM);
    }

    private static boolean isSeparatedColor(int metadata) {
        return metadata == EnumDyeColor.WHITE.func_176767_b() || metadata == EnumDyeColor.BLACK.func_176767_b() || metadata == EnumDyeColor.BLUE.func_176767_b() || metadata == EnumDyeColor.BROWN.func_176767_b();
    }
}

