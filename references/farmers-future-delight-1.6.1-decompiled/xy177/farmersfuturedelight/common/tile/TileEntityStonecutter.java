/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.inventory.ItemStackHelper
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.tile;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.api.WorkstationRecipes;

public class TileEntityStonecutter
extends TileEntity
implements IInventory {
    private NonNullList<ItemStack> items = NonNullList.func_191197_a((int)1, (Object)ItemStack.field_190927_a);
    private int selectedRecipeIndex = -1;

    public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }

    public List<WorkstationRecipes.Recipe> getMatchingRecipes() {
        ItemStack input = (ItemStack)this.items.get(0);
        if (input.func_190926_b()) {
            return Collections.emptyList();
        }
        List<ItemStack> inputs = Collections.singletonList(input);
        ArrayList<WorkstationRecipes.Recipe> matches = new ArrayList<WorkstationRecipes.Recipe>();
        for (WorkstationRecipes.Recipe recipe : WorkstationRecipes.getRecipes(WorkstationRecipes.Type.STONECUTTING)) {
            if (!recipe.matches(inputs)) continue;
            matches.add(recipe);
        }
        return matches;
    }

    public int getSelectedRecipeIndex() {
        List<WorkstationRecipes.Recipe> recipes = this.getMatchingRecipes();
        return this.selectedRecipeIndex >= 0 && this.selectedRecipeIndex < recipes.size() ? this.selectedRecipeIndex : -1;
    }

    public ItemStack getSelectedResult() {
        List<WorkstationRecipes.Recipe> recipes = this.getMatchingRecipes();
        int index = this.getSelectedRecipeIndex();
        return index >= 0 ? recipes.get(index).assemble(Collections.singletonList(this.items.get(0))) : ItemStack.field_190927_a;
    }

    public void selectRecipe(int index) {
        List<WorkstationRecipes.Recipe> recipes = this.getMatchingRecipes();
        if (index >= 0 && index < recipes.size() && this.selectedRecipeIndex != index) {
            this.selectedRecipeIndex = index;
            this.func_70296_d();
        }
    }

    public boolean canSelectRecipe(int index) {
        return index >= 0 && index < this.getMatchingRecipes().size();
    }

    public void consumeInput() {
        if (!this.getSelectedResult().func_190926_b() && !((ItemStack)this.items.get(0)).func_190926_b()) {
            List<WorkstationRecipes.Recipe> recipes;
            ((ItemStack)this.items.get(0)).func_190918_g(1);
            if (((ItemStack)this.items.get(0)).func_190926_b()) {
                this.items.set(0, (Object)ItemStack.field_190927_a);
            }
            if ((recipes = this.getMatchingRecipes()).isEmpty() || this.selectedRecipeIndex >= recipes.size()) {
                this.selectedRecipeIndex = -1;
            }
            this.func_70296_d();
        }
    }

    public int func_70302_i_() {
        return 1;
    }

    public String func_70005_c_() {
        return "container.farmers_future_delight.stonecutter";
    }

    public boolean func_145818_k_() {
        return false;
    }

    public ITextComponent func_145748_c_() {
        return new TextComponentTranslation(this.func_70005_c_(), new Object[0]);
    }

    public String getGuiID() {
        return "farmers_future_delight:stonecutter";
    }

    public boolean func_191420_l() {
        return ((ItemStack)this.items.get(0)).func_190926_b();
    }

    public ItemStack func_70301_a(int index) {
        if (index == 0) {
            return (ItemStack)this.items.get(0);
        }
        return ItemStack.field_190927_a;
    }

    public ItemStack func_70298_a(int index, int count) {
        if (index == 0) {
            ItemStack result = ItemStackHelper.func_188382_a(this.items, (int)0, (int)count);
            if (!result.func_190926_b()) {
                this.func_70296_d();
            }
            return result;
        }
        return ItemStack.field_190927_a;
    }

    public ItemStack func_70304_b(int index) {
        if (index != 0) {
            return ItemStack.field_190927_a;
        }
        ItemStack result = ItemStackHelper.func_188383_a(this.items, (int)0);
        if (!result.func_190926_b()) {
            this.func_70296_d();
        }
        return result;
    }

    public void func_70299_a(int index, ItemStack stack) {
        if (index != 0) {
            return;
        }
        boolean sameItem = ItemStack.func_179545_c((ItemStack)((ItemStack)this.items.get(0)), (ItemStack)stack) && ItemStack.func_77970_a((ItemStack)((ItemStack)this.items.get(0)), (ItemStack)stack);
        this.items.set(0, (Object)(stack.func_190926_b() ? ItemStack.field_190927_a : stack));
        if (!stack.func_190926_b() && stack.func_190916_E() > this.func_70297_j_()) {
            stack.func_190920_e(this.func_70297_j_());
        }
        if (!sameItem) {
            this.selectedRecipeIndex = -1;
        }
        this.func_70296_d();
    }

    public int func_70297_j_() {
        return 64;
    }

    public void func_70296_d() {
        super.func_70296_d();
        if (this.field_145850_b != null && !this.field_145850_b.field_72995_K && this.field_145850_b.func_175625_s(this.field_174879_c) == this) {
            this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 3);
        }
    }

    public boolean func_70300_a(EntityPlayer player) {
        return this.field_145850_b != null && this.field_145850_b.func_175625_s(this.field_174879_c) == this && player.func_70092_e((double)this.field_174879_c.func_177958_n() + 0.5, (double)this.field_174879_c.func_177956_o() + 0.5, (double)this.field_174879_c.func_177952_p() + 0.5) <= 64.0;
    }

    public void func_174889_b(EntityPlayer player) {
    }

    public void func_174886_c(EntityPlayer player) {
    }

    public boolean func_94041_b(int index, ItemStack stack) {
        return index == 0;
    }

    public int func_174887_a_(int id) {
        return id == 0 ? this.selectedRecipeIndex : 0;
    }

    public void func_174885_b(int id, int value) {
        if (id == 0 && (value == -1 || this.canSelectRecipe(value))) {
            this.selectedRecipeIndex = value;
        }
    }

    public int func_174890_g() {
        return 1;
    }

    public void func_174888_l() {
        this.items.set(0, (Object)ItemStack.field_190927_a);
        this.selectedRecipeIndex = -1;
        this.func_70296_d();
    }

    public void func_145839_a(NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.items = NonNullList.func_191197_a((int)1, (Object)ItemStack.field_190927_a);
        ItemStackHelper.func_191283_b((NBTTagCompound)tag, this.items);
        this.selectedRecipeIndex = -1;
    }

    public NBTTagCompound func_189515_b(NBTTagCompound tag) {
        super.func_189515_b(tag);
        ItemStackHelper.func_191282_a((NBTTagCompound)tag, this.items);
        return tag;
    }
}

