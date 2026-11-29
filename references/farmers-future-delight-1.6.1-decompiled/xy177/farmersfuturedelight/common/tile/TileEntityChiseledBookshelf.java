/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.ItemStackHelper
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.NetworkManager
 *  net.minecraft.network.play.server.SPacketUpdateTileEntity
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.NonNullList
 *  net.minecraftforge.common.capabilities.Capability
 *  net.minecraftforge.items.CapabilityItemHandler
 *  net.minecraftforge.items.ItemStackHandler
 */
package xy177.farmersfuturedelight.common.tile;

import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Items;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.NonNullList;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import xy177.farmersfuturedelight.common.vibration.FFDVibrations;

public final class TileEntityChiseledBookshelf
extends TileEntity {
    private static final int SLOTS = 6;
    private int lastSlot = -1;
    private volatile int clientOccupied;
    private final NonNullList<ItemStack> books = NonNullList.func_191197_a((int)6, (Object)ItemStack.field_190927_a);
    private final ItemStackHandler inventory = new ItemStackHandler(this.books){

        public int getSlotLimit(int slot) {
            return 1;
        }

        public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
            return TileEntityChiseledBookshelf.isBook(stack) ? super.insertItem(slot, stack, simulate) : stack;
        }

        protected void onContentsChanged(int slot) {
            TileEntityChiseledBookshelf.this.lastSlot = slot;
            TileEntityChiseledBookshelf.this.func_70296_d();
            if (TileEntityChiseledBookshelf.this.field_145850_b != null && !((TileEntityChiseledBookshelf)TileEntityChiseledBookshelf.this).field_145850_b.field_72995_K) {
                IBlockState state = TileEntityChiseledBookshelf.this.field_145850_b.func_180495_p(TileEntityChiseledBookshelf.this.field_174879_c);
                TileEntityChiseledBookshelf.this.field_145850_b.func_184138_a(TileEntityChiseledBookshelf.this.field_174879_c, state, state, 2);
                FFDVibrations.emit(TileEntityChiseledBookshelf.this.field_145850_b, FFDVibrations.Event.BLOCK_CHANGE, TileEntityChiseledBookshelf.this.field_174879_c, null, state);
            }
        }
    };

    public static boolean isBook(ItemStack stack) {
        Item item = stack.func_77973_b();
        return item == Items.field_151122_aG || item == Items.field_151099_bA || item == Items.field_151164_bB || item == Items.field_151134_bR || item == Items.field_192397_db;
    }

    public boolean insert(int slot, ItemStack stack) {
        if (!TileEntityChiseledBookshelf.isBook(stack)) {
            return false;
        }
        ItemStack book = stack.func_77946_l();
        book.func_190920_e(1);
        return this.inventory.insertItem(slot, book, false).func_190926_b();
    }

    public ItemStack take(int slot) {
        return this.inventory.extractItem(slot, 1, false);
    }

    public boolean isOccupied(int slot) {
        return this.field_145850_b != null && this.field_145850_b.field_72995_K ? (this.clientOccupied & 1 << slot) != 0 : !((ItemStack)this.books.get(slot)).func_190926_b();
    }

    public int comparatorPower() {
        return this.lastSlot + 1;
    }

    public boolean hasCapability(Capability<?> capability, @Nullable EnumFacing side) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability(capability, side);
    }

    public <T> T getCapability(Capability<T> capability, @Nullable EnumFacing side) {
        return (T)(capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY ? CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)this.inventory) : super.getCapability(capability, side));
    }

    public NBTTagCompound func_189515_b(NBTTagCompound tag) {
        super.func_189515_b(tag);
        ItemStackHelper.func_191282_a((NBTTagCompound)tag, this.books);
        tag.func_74768_a("LastSlot", this.lastSlot);
        return tag;
    }

    public void func_145839_a(NBTTagCompound tag) {
        int slot;
        super.func_145839_a(tag);
        this.books.clear();
        ItemStackHelper.func_191283_b((NBTTagCompound)tag, this.books);
        for (slot = 0; slot < 6; ++slot) {
            ItemStack stack = (ItemStack)this.books.get(slot);
            if (!TileEntityChiseledBookshelf.isBook(stack)) {
                this.books.set(slot, (Object)ItemStack.field_190927_a);
                continue;
            }
            stack.func_190920_e(1);
        }
        slot = tag.func_150297_b("LastSlot", 99) ? tag.func_74762_e("LastSlot") : -1;
        this.lastSlot = slot >= 0 && slot < 6 ? slot : -1;
    }

    public NBTTagCompound func_189517_E_() {
        NBTTagCompound tag = super.func_189515_b(new NBTTagCompound());
        int occupied = 0;
        for (int slot = 0; slot < 6; ++slot) {
            if (((ItemStack)this.books.get(slot)).func_190926_b()) continue;
            occupied |= 1 << slot;
        }
        tag.func_74768_a("Occupied", occupied);
        return tag;
    }

    public void handleUpdateTag(NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.clientOccupied = tag.func_74762_e("Occupied");
        if (this.field_145850_b != null) {
            this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
        }
    }

    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, 0, this.func_189517_E_());
    }

    public void onDataPacket(NetworkManager network, SPacketUpdateTileEntity packet) {
        this.handleUpdateTag(packet.func_148857_g());
    }
}

