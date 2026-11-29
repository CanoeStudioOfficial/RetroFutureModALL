/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.inventory.Container
 *  net.minecraft.inventory.IContainerListener
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.inventory.InventoryBasic
 *  net.minecraft.inventory.Slot
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.FMLCommonHandler
 */
package xy177.farmersfuturedelight.common.inventory;

import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.FMLCommonHandler;
import xy177.farmersfuturedelight.api.WorkstationRecipes;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.inventory.ContainerWorkstation;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class ContainerSmithingTable
extends ContainerWorkstation {
    private final InventoryPlayer playerInventory;
    private final World world;
    private final BlockPos pos;
    private final InventoryBasic inputs = new InventoryBasic("smithing", false, 3);
    private final InventoryBasic output = new InventoryBasic("smithing_result", false, 1);
    private ResourceLocation outputRecipe;
    private boolean recipeError;
    private boolean lastRecipeError;

    public ContainerSmithingTable(InventoryPlayer playerInventory, World world, BlockPos pos) {
        super(4);
        this.playerInventory = playerInventory;
        this.world = world;
        this.pos = pos.func_185334_h();
        for (int index = 0; index < 3; ++index) {
            final int inputIndex = index;
            this.func_75146_a(new Slot((IInventory)this.inputs, index, 8 + index * 18, 48){

                public boolean func_75214_a(ItemStack stack) {
                    return ContainerSmithingTable.this.isValidInput(inputIndex, stack);
                }

                public void func_75218_e() {
                    super.func_75218_e();
                    ContainerSmithingTable.this.refreshResult();
                }
            });
        }
        this.func_75146_a(new OutputSlot(playerInventory.field_70458_d));
        for (int row = 0; row < 3; ++row) {
            for (int column = 0; column < 9; ++column) {
                this.func_75146_a(new Slot((IInventory)playerInventory, column + row * 9 + 9, 8 + column * 18, 84 + row * 18));
            }
        }
        for (int column = 0; column < 9; ++column) {
            this.func_75146_a(new Slot((IInventory)playerInventory, column, 8 + column * 18, 142));
        }
    }

    public void func_75132_a(IContainerListener listener) {
        super.func_75132_a(listener);
        listener.func_71112_a((Container)this, 0, this.recipeError ? 1 : 0);
    }

    public void func_75142_b() {
        this.refreshResult();
        super.func_75142_b();
        if (this.lastRecipeError != this.recipeError) {
            for (IContainerListener listener : this.field_75149_d) {
                listener.func_71112_a((Container)this, 0, this.recipeError ? 1 : 0);
            }
            this.lastRecipeError = this.recipeError;
        }
    }

    public void func_75137_b(int id, int value) {
        if (id == 0) {
            this.recipeError = value != 0;
        }
    }

    public boolean hasRecipeError() {
        return this.recipeError;
    }

    public boolean func_75145_c(EntityPlayer player) {
        return this.world.func_180495_p(this.pos).func_177230_c() == FFDBlocks.SMITHING_TABLE && player.func_70092_e((double)this.pos.func_177958_n() + 0.5, (double)this.pos.func_177956_o() + 0.5, (double)this.pos.func_177952_p() + 0.5) <= 64.0;
    }

    public boolean func_94530_a(ItemStack stack, Slot slot) {
        return slot.field_75224_c != this.output && super.func_94530_a(stack, slot);
    }

    public boolean func_94531_b(Slot slot) {
        return slot.field_75222_d != 3 && super.func_94531_b(slot);
    }

    public ItemStack func_82846_b(EntityPlayer player, int index) {
        if (index < 0 || index >= this.field_75151_b.size()) {
            return ItemStack.field_190927_a;
        }
        Slot slot = (Slot)this.field_75151_b.get(index);
        if (!slot.func_75216_d()) {
            return ItemStack.field_190927_a;
        }
        ItemStack stack = slot.func_75211_c();
        ItemStack original = stack.func_77946_l();
        if (index == 3) {
            if (!this.func_75135_a(stack, 4, 40, true)) {
                return ItemStack.field_190927_a;
            }
            slot.func_75220_a(stack, original);
            slot.func_190901_a(player, original);
        } else if (index < 3) {
            if (!this.func_75135_a(stack, 4, 40, true)) {
                return ItemStack.field_190927_a;
            }
        } else if (this.mergeInputStack(stack)) {
            slot.func_75218_e();
        } else if (index < 31 ? !this.func_75135_a(stack, 31, 40, false) : !this.func_75135_a(stack, 4, 31, false)) {
            return ItemStack.field_190927_a;
        }
        if (stack.func_190926_b()) {
            slot.func_75215_d(ItemStack.field_190927_a);
        } else {
            slot.func_75218_e();
        }
        if (stack.func_190916_E() == original.func_190916_E()) {
            return ItemStack.field_190927_a;
        }
        if (index != 3) {
            slot.func_190901_a(player, stack);
        }
        return original;
    }

    public void func_75134_a(EntityPlayer player) {
        super.func_75134_a(player);
        if (!player.field_70170_p.field_72995_K) {
            this.func_193327_a(player, player.field_70170_p, (IInventory)this.inputs);
            this.output.func_174888_l();
        }
    }

    private boolean mergeInputStack(ItemStack stack) {
        for (int index = 0; index < this.inputs.func_70302_i_(); ++index) {
            if (!this.isValidInput(index, stack) || !this.func_75135_a(stack, index, index + 1, false)) continue;
            return true;
        }
        return false;
    }

    private boolean isValidInput(int index, ItemStack stack) {
        if (stack.func_190926_b()) {
            return false;
        }
        for (WorkstationRecipes.Recipe recipe : WorkstationRecipes.getRecipes(WorkstationRecipes.Type.SMITHING)) {
            if (!recipe.getIngredients().get(index).apply(stack)) continue;
            return true;
        }
        return false;
    }

    private void refreshResult() {
        if (this.world.field_72995_K) {
            return;
        }
        ArrayList<ItemStack> stacks = new ArrayList<ItemStack>();
        for (int index = 0; index < this.inputs.func_70302_i_(); ++index) {
            stacks.add(this.inputs.func_70301_a(index));
        }
        WorkstationRecipes.Recipe recipe = WorkstationRecipes.find(WorkstationRecipes.Type.SMITHING, stacks);
        ItemStack result = recipe == null ? ItemStack.field_190927_a : recipe.assemble(stacks);
        this.outputRecipe = result.func_190926_b() ? null : recipe.getId();
        this.output.func_70299_a(0, result);
        this.recipeError = !this.inputs.func_70301_a(0).func_190926_b() && !this.inputs.func_70301_a(1).func_190926_b() && !this.inputs.func_70301_a(2).func_190926_b() && result.func_190926_b();
    }

    private final class OutputSlot
    extends Slot {
        private final EntityPlayer player;

        private OutputSlot(EntityPlayer player) {
            super((IInventory)ContainerSmithingTable.this.output, 0, 98, 48);
            this.player = player;
        }

        public boolean func_75214_a(ItemStack stack) {
            return false;
        }

        public boolean func_82869_a(EntityPlayer player) {
            return !this.func_75211_c().func_190926_b() && ContainerSmithingTable.this.func_75145_c(player);
        }

        public ItemStack func_190901_a(EntityPlayer player, ItemStack stack) {
            ItemStack crafted = stack.func_77946_l();
            if (!player.field_70170_p.field_72995_K) {
                ResourceLocation recipeId = ContainerSmithingTable.this.outputRecipe;
                for (int index = 0; index < ContainerSmithingTable.this.inputs.func_70302_i_(); ++index) {
                    if (ContainerSmithingTable.this.inputs.func_70301_a(index).func_190926_b()) continue;
                    ContainerSmithingTable.this.inputs.func_70298_a(index, 1);
                }
                crafted.func_77980_a(player.field_70170_p, player, 1);
                FMLCommonHandler.instance().firePlayerCraftingEvent(this.player, crafted, (IInventory)ContainerSmithingTable.this.inputs);
                if (recipeId != null && player instanceof EntityPlayerMP) {
                    FFDAdvancements.SMITHING_RECIPE_CRAFTED.trigger((EntityPlayerMP)player, recipeId.toString());
                }
                ContainerSmithingTable.this.world.func_184133_a(null, ContainerSmithingTable.this.pos, FFDSounds.SMITHING_TABLE_USE, SoundCategory.BLOCKS, 1.0f, 0.9f + ((ContainerSmithingTable)ContainerSmithingTable.this).world.field_73012_v.nextFloat() * 0.1f);
            }
            ContainerSmithingTable.this.refreshResult();
            return super.func_190901_a(player, stack);
        }
    }
}

