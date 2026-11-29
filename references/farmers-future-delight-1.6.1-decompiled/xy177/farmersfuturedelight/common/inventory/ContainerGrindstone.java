/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.inventory.InventoryBasic
 *  net.minecraft.inventory.Slot
 *  net.minecraft.item.ItemStack
 */
package xy177.farmersfuturedelight.common.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import xy177.farmersfuturedelight.common.inventory.ContainerWorkstation;
import xy177.farmersfuturedelight.common.tile.TileEntityGrindstone;

public class ContainerGrindstone
extends ContainerWorkstation {
    private final TileEntityGrindstone grindstone;
    private final TileEntityGrindstone source;
    private final InventoryBasic output = new InventoryBasic("grindstone_result", false, 1);

    public ContainerGrindstone(InventoryPlayer playerInventory, TileEntityGrindstone grindstone) {
        super(3);
        this.source = grindstone;
        this.grindstone = new TileEntityGrindstone();
        this.grindstone.func_145834_a(grindstone.func_145831_w());
        this.grindstone.func_174878_a(grindstone.func_174877_v());
        this.func_75146_a(new InputSlot(this.grindstone, 0, 49, 19));
        this.func_75146_a(new InputSlot(this.grindstone, 1, 49, 40));
        this.func_75146_a(new ResultSlot());
        for (int row = 0; row < 3; ++row) {
            for (int column = 0; column < 9; ++column) {
                this.func_75146_a(new Slot((IInventory)playerInventory, column + row * 9 + 9, 8 + column * 18, 84 + row * 18));
            }
        }
        for (int column = 0; column < 9; ++column) {
            this.func_75146_a(new Slot((IInventory)playerInventory, column, 8 + column * 18, 142));
        }
    }

    public boolean func_75145_c(EntityPlayer player) {
        return this.source.func_70300_a(player);
    }

    public TileEntityGrindstone getWorkInventory() {
        return this.grindstone;
    }

    public void func_75142_b() {
        this.refreshResult();
        super.func_75142_b();
    }

    private void refreshResult() {
        if (!this.grindstone.func_145831_w().field_72995_K) {
            this.output.func_70299_a(0, this.grindstone.getResult());
        }
    }

    public boolean func_94530_a(ItemStack stack, Slot slot) {
        return slot.field_75224_c != this.output && super.func_94530_a(stack, slot);
    }

    public boolean func_94531_b(Slot slot) {
        return slot.field_75222_d != 2 && super.func_94531_b(slot);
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
            if (!this.canFitOutput(stack) || !this.func_75135_a(stack, 3, 39, true)) {
                return ItemStack.field_190927_a;
            }
            slot.func_75220_a(stack, original);
            slot.func_190901_a(player, stack);
        } else if (index < 3) {
            if (!this.func_75135_a(stack, 3, 39, true)) {
                return ItemStack.field_190927_a;
            }
        } else {
            if (this.grindstone.func_94041_b(0, stack) && !this.func_75135_a(stack, 0, 2, false)) {
                return ItemStack.field_190927_a;
            }
            if (!this.grindstone.func_94041_b(0, stack) && (index < 30 ? !this.func_75135_a(stack, 30, 39, false) : !this.func_75135_a(stack, 3, 30, false))) {
                return ItemStack.field_190927_a;
            }
        }
        if (stack.func_190926_b()) {
            slot.func_75215_d(ItemStack.field_190927_a);
        } else {
            slot.func_75218_e();
        }
        if (stack.func_190916_E() == original.func_190916_E()) {
            return ItemStack.field_190927_a;
        }
        if (index != 2) {
            slot.func_190901_a(player, stack);
        }
        return original;
    }

    private boolean canFitOutput(ItemStack stack) {
        int remaining = stack.func_190916_E();
        for (int index = 3; index < this.field_75151_b.size(); ++index) {
            Slot slot = (Slot)this.field_75151_b.get(index);
            ItemStack existing = slot.func_75211_c();
            int limit = Math.min(stack.func_77976_d(), slot.func_75219_a());
            if (existing.func_190926_b()) {
                remaining -= limit;
            } else if (ItemStack.func_179545_c((ItemStack)existing, (ItemStack)stack) && ItemStack.func_77970_a((ItemStack)existing, (ItemStack)stack)) {
                remaining -= Math.max(0, limit - existing.func_190916_E());
            }
            if (remaining > 0) continue;
            return true;
        }
        return false;
    }

    public void func_75134_a(EntityPlayer player) {
        super.func_75134_a(player);
        if (!player.field_70170_p.field_72995_K) {
            this.func_193327_a(player, player.field_70170_p, this.grindstone);
            this.output.func_174888_l();
        }
    }

    private class ResultSlot
    extends Slot {
        private ResultSlot() {
            super((IInventory)ContainerGrindstone.this.output, 0, 129, 34);
        }

        public ItemStack func_75209_a(int amount) {
            return super.func_75209_a(this.func_75211_c().func_190916_E());
        }

        public boolean func_75214_a(ItemStack stack) {
            return false;
        }

        public boolean func_82869_a(EntityPlayer player) {
            return player.field_70170_p.field_72995_K || !this.func_75211_c().func_190926_b() && ItemStack.func_77989_b((ItemStack)this.func_75211_c(), (ItemStack)ContainerGrindstone.this.grindstone.getResult());
        }

        public ItemStack func_190901_a(EntityPlayer player, ItemStack stack) {
            ContainerGrindstone.this.grindstone.takeResult(player);
            ContainerGrindstone.this.refreshResult();
            return super.func_190901_a(player, stack);
        }
    }

    private class InputSlot
    extends Slot {
        private final TileEntityGrindstone grindstone;

        private InputSlot(TileEntityGrindstone grindstone, int index, int x, int y) {
            super((IInventory)grindstone, index, x, y);
            this.grindstone = grindstone;
        }

        public boolean func_75214_a(ItemStack stack) {
            return this.grindstone.func_94041_b(this.getSlotIndex(), stack);
        }

        public void func_75218_e() {
            super.func_75218_e();
            ContainerGrindstone.this.refreshResult();
        }
    }
}

