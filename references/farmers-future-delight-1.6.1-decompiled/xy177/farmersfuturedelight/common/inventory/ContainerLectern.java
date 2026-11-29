/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.inventory.Container
 *  net.minecraft.inventory.IContainerListener
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.inventory.InventoryBasic
 *  net.minecraft.inventory.Slot
 *  net.minecraft.item.ItemStack
 */
package xy177.farmersfuturedelight.common.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import xy177.farmersfuturedelight.common.tile.TileEntityLectern;

public class ContainerLectern
extends Container {
    private final TileEntityLectern lectern;
    private final InventoryBasic book = new InventoryBasic("lectern_book", false, 1);
    private int page;
    private int lastPage = -1;

    public ContainerLectern(TileEntityLectern lectern) {
        this.lectern = lectern;
        this.book.func_70299_a(0, lectern.getBook().func_77946_l());
        this.page = lectern.getPage();
        this.func_75146_a(new Slot((IInventory)this.book, 0, -1000, -1000){

            public boolean func_75214_a(ItemStack stack) {
                return false;
            }

            public boolean func_82869_a(EntityPlayer player) {
                return false;
            }
        });
    }

    public boolean func_75145_c(EntityPlayer player) {
        return this.lectern.isUsableByPlayer(player) && !this.lectern.getBook().func_190926_b();
    }

    public boolean func_75140_a(EntityPlayer player, int button) {
        if (!this.func_75145_c(player)) {
            return false;
        }
        if (button >= 100) {
            this.lectern.setPage(button - 100);
        } else if (button == 1 || button == 2) {
            this.lectern.setPage(this.lectern.getPage() + (button == 1 ? -1 : 1));
        } else if (button == 3 && player.field_71075_bZ.field_75099_e) {
            ItemStack removed = this.lectern.removeBook();
            if (!removed.func_190926_b() && !player.field_71071_by.func_70441_a(removed)) {
                player.func_71019_a(removed, false);
            }
        } else {
            return false;
        }
        this.func_75142_b();
        return true;
    }

    public ItemStack getBook() {
        return this.book.func_70301_a(0);
    }

    public int getPage() {
        return this.page;
    }

    public void func_75132_a(IContainerListener listener) {
        super.func_75132_a(listener);
        listener.func_71112_a((Container)this, 0, this.lectern.getPage());
    }

    public void func_75142_b() {
        if (!this.lectern.func_145831_w().field_72995_K) {
            this.book.func_70299_a(0, this.lectern.getBook().func_77946_l());
            this.page = this.lectern.getPage();
        }
        super.func_75142_b();
        if (this.lastPage != this.page) {
            for (IContainerListener listener : this.field_75149_d) {
                listener.func_71112_a((Container)this, 0, this.page);
            }
            this.lastPage = this.page;
        }
    }

    public void func_75137_b(int id, int value) {
        if (id == 0) {
            this.page = value;
        }
    }

    public ItemStack func_82846_b(EntityPlayer player, int index) {
        return ItemStack.field_190927_a;
    }
}

