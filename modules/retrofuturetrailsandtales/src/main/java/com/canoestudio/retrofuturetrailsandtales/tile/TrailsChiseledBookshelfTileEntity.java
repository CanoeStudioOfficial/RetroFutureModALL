package com.canoestudio.retrofuturetrailsandtales.tile;

import com.canoestudio.retrofuturetrailsandtales.block.TrailsChiseledBookshelfBlock;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;

public final class TrailsChiseledBookshelfTileEntity extends TileEntity {
    private final NonNullList<ItemStack> books =
            NonNullList.withSize(6, ItemStack.EMPTY);
    private int lastSlot = -1;
    private int clientOccupied;

    public static boolean isBook(ItemStack stack) {
        return !stack.isEmpty()
                && (stack.getItem() == Items.BOOK
                        || stack.getItem() == Items.WRITABLE_BOOK
                        || stack.getItem() == Items.WRITTEN_BOOK
                        || stack.getItem() == Items.ENCHANTED_BOOK
                        || stack.getItem() == Items.KNOWLEDGE_BOOK);
    }

    public boolean insert(int slot, ItemStack stack) {
        if (slot < 0 || slot >= books.size() || !books.get(slot).isEmpty()
                || !isBook(stack)) {
            return false;
        }
        ItemStack book = stack.copy();
        book.setCount(1);
        books.set(slot, book);
        lastSlot = slot;
        changed();
        return true;
    }

    public ItemStack take(int slot) {
        if (slot < 0 || slot >= books.size() || books.get(slot).isEmpty()) {
            return ItemStack.EMPTY;
        }
        ItemStack result = books.get(slot);
        books.set(slot, ItemStack.EMPTY);
        lastSlot = slot;
        changed();
        return result;
    }

    public boolean isOccupied(int slot) {
        if (world != null && world.isRemote) {
            return (clientOccupied & 1 << slot) != 0;
        }
        return slot >= 0 && slot < books.size() && !books.get(slot).isEmpty();
    }

    public int comparatorPower() {
        return lastSlot + 1;
    }

    private void changed() {
        markDirty();
        if (world != null && !world.isRemote) {
            IBlockState state = world.getBlockState(pos);
            world.notifyBlockUpdate(pos, state, state, 3);
            world.notifyNeighborsOfStateChange(pos, getBlockType(), false);
        }
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound) {
        super.writeToNBT(compound);
        NBTTagCompound items = new NBTTagCompound();
        for (int slot = 0; slot < books.size(); ++slot) {
            if (!books.get(slot).isEmpty()) {
                items.setTag("Slot" + slot,
                        books.get(slot).writeToNBT(new NBTTagCompound()));
            }
        }
        compound.setTag("Books", items);
        compound.setInteger("LastSlot", lastSlot);
        return compound;
    }

    @Override
    public void readFromNBT(NBTTagCompound compound) {
        super.readFromNBT(compound);
        NBTTagCompound items = compound.getCompoundTag("Books");
        for (int slot = 0; slot < books.size(); ++slot) {
            items.setTag("Slot" + slot,
                    items.hasKey("Slot" + slot)
                            ? items.getTag("Slot" + slot) : new NBTTagCompound());
            ItemStack stack = new ItemStack(items.getCompoundTag("Slot" + slot));
            books.set(slot, isBook(stack) ? stack : ItemStack.EMPTY);
        }
        lastSlot = compound.getInteger("LastSlot");
    }

    @Override
    public NBTTagCompound getUpdateTag() {
        NBTTagCompound tag = super.getUpdateTag();
        int occupied = 0;
        for (int slot = 0; slot < books.size(); ++slot) {
            if (!books.get(slot).isEmpty()) {
                occupied |= 1 << slot;
            }
        }
        tag.setInteger("Occupied", occupied);
        return tag;
    }

    @Override
    public SPacketUpdateTileEntity getUpdatePacket() {
        return new SPacketUpdateTileEntity(pos, 0, getUpdateTag());
    }

    @Override
    public void onDataPacket(NetworkManager network,
                             SPacketUpdateTileEntity packet) {
        clientOccupied = packet.getNbtCompound().getInteger("Occupied");
        if (world != null) {
            world.notifyBlockUpdate(pos, world.getBlockState(pos),
                    world.getBlockState(pos), 3);
        }
    }

    public void dropAll(net.minecraft.world.World world, BlockPos pos) {
        for (ItemStack book : books) {
            if (!book.isEmpty()) {
                net.minecraft.inventory.InventoryHelper.spawnItemStack(world,
                        pos.getX(), pos.getY(), pos.getZ(), book);
            }
        }
    }
}
