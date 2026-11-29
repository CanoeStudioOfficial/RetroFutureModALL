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
 *  net.minecraft.inventory.Slot
 *  net.minecraft.inventory.SlotFurnaceFuel
 *  net.minecraft.item.ItemStack
 *  net.minecraftforge.fml.common.FMLCommonHandler
 */
package xy177.farmersfuturedelight.common.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.SlotFurnaceFuel;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.FMLCommonHandler;
import xy177.farmersfuturedelight.common.tile.TileEntityCookingFurnace;

public class ContainerCookingFurnace
extends Container {
    private final TileEntityCookingFurnace furnace;
    private final int[] fields = new int[4];

    public ContainerCookingFurnace(InventoryPlayer playerInventory, TileEntityCookingFurnace furnace) {
        this.furnace = furnace;
        this.func_75146_a(new Slot((IInventory)furnace, 0, 56, 17));
        this.func_75146_a((Slot)new SlotFurnaceFuel((IInventory)furnace, 1, 56, 53));
        this.func_75146_a(new OutputSlot(playerInventory.field_70458_d, furnace));
        for (int row = 0; row < 3; ++row) {
            for (int column = 0; column < 9; ++column) {
                this.func_75146_a(new Slot((IInventory)playerInventory, column + row * 9 + 9, 8 + column * 18, 84 + row * 18));
            }
        }
        for (int column = 0; column < 9; ++column) {
            this.func_75146_a(new Slot((IInventory)playerInventory, column, 8 + column * 18, 142));
        }
    }

    public TileEntityCookingFurnace getFurnace() {
        return this.furnace;
    }

    public void func_75132_a(IContainerListener listener) {
        super.func_75132_a(listener);
        listener.func_175173_a((Container)this, (IInventory)this.furnace);
    }

    public void func_75142_b() {
        super.func_75142_b();
        for (int index = 0; index < this.fields.length; ++index) {
            int value = this.furnace.func_174887_a_(index);
            if (this.fields[index] == value) continue;
            for (IContainerListener listener : this.field_75149_d) {
                listener.func_71112_a((Container)this, index, value);
            }
            this.fields[index] = value;
        }
    }

    public void func_75137_b(int index, int value) {
        this.furnace.func_174885_b(index, value);
    }

    public boolean func_75145_c(EntityPlayer player) {
        return this.furnace.func_70300_a(player);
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
        if (index == 2) {
            if (!this.func_75135_a(stack, 3, 39, true)) {
                return ItemStack.field_190927_a;
            }
            slot.func_75220_a(stack, original);
        } else if (index < 3 ? !this.func_75135_a(stack, 3, 39, false) : (this.furnace.getRecipe(stack) != null ? !this.func_75135_a(stack, 0, 1, false) : (TileEntityCookingFurnace.getFuelTime(stack) > 0 ? !this.func_75135_a(stack, 1, 2, false) : (index < 30 ? !this.func_75135_a(stack, 30, 39, false) : !this.func_75135_a(stack, 3, 30, false))))) {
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
        slot.func_190901_a(player, stack);
        return original;
    }

    private static class OutputSlot
    extends Slot {
        private final EntityPlayer player;
        private final TileEntityCookingFurnace furnace;
        private int removed;

        private OutputSlot(EntityPlayer player, TileEntityCookingFurnace furnace) {
            super((IInventory)furnace, 2, 116, 35);
            this.player = player;
            this.furnace = furnace;
        }

        public boolean func_75214_a(ItemStack stack) {
            return false;
        }

        public ItemStack func_75209_a(int amount) {
            this.removed += Math.min(amount, this.func_75211_c().func_190916_E());
            return super.func_75209_a(amount);
        }

        protected void func_75210_a(ItemStack stack, int amount) {
            this.removed += amount;
        }

        public ItemStack func_190901_a(EntityPlayer player, ItemStack stack) {
            stack.func_77980_a(player.field_70170_p, player, this.removed);
            if (!player.field_70170_p.field_72995_K) {
                if (player instanceof EntityPlayerMP) {
                    this.furnace.grantUsedRecipes((EntityPlayerMP)player);
                }
                this.furnace.releaseExperience(player.field_70165_t, player.field_70163_u + 0.5, player.field_70161_v + 0.5);
                FMLCommonHandler.instance().firePlayerSmeltedEvent(this.player, stack);
            }
            this.removed = 0;
            return super.func_190901_a(player, stack);
        }
    }
}

