package com.canoestudio.retrofuturetrailsandtales.tile;

import javax.annotation.Nullable;

import com.canoestudio.retrofuturetrailsandtales.block.TrailsChiseledBookshelfBlock;
import com.canoestudio.retrofuturetrailsandtales.TrailsVibrations;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Items;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.ItemStackHandler;

public final class TrailsChiseledBookshelfTileEntity extends TileEntity {
    private final NonNullList<ItemStack> books =
            NonNullList.withSize(6, ItemStack.EMPTY);
    private int lastSlot = -1;
    private volatile int clientOccupied;
    private final ItemStackHandler inventory =
            new ItemStackHandler(books) {
                @Override
                public int getSlotLimit(int slot) {
                    return 1;
                }

                @Override
                public ItemStack insertItem(int slot, ItemStack stack,
                                            boolean simulate) {
                    return isBook(stack)
                            ? super.insertItem(slot, stack, simulate)
                            : stack;
                }

                @Override
                protected void onContentsChanged(int slot) {
                    lastSlot = slot;
                    markDirty();
                    if (world != null && !world.isRemote) {
                        IBlockState state = world.getBlockState(pos);
                        world.notifyBlockUpdate(pos, state, state, 2);
                        TrailsVibrations.emit(world,
                                TrailsVibrations.Event.BLOCK_CHANGE,
                                pos, null, state);
                    }
                }
            };

    public static boolean isBook(ItemStack stack) {
        return !stack.isEmpty()
                && (stack.getItem() == Items.BOOK
                        || stack.getItem() == Items.WRITABLE_BOOK
                        || stack.getItem() == Items.WRITTEN_BOOK
                        || stack.getItem() == Items.ENCHANTED_BOOK
                        || stack.getItem() == Items.KNOWLEDGE_BOOK);
    }

    public boolean insert(int slot, ItemStack stack) {
        if (!isBook(stack)) {
            return false;
        }
        ItemStack book = stack.copy();
        book.setCount(1);
        return inventory.insertItem(slot, book, false).isEmpty();
    }

    public ItemStack take(int slot) {
        return inventory.extractItem(slot, 1, false);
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

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound) {
        super.writeToNBT(compound);
        ItemStackHelper.saveAllItems(compound, books);
        compound.setInteger("LastSlot", lastSlot);
        return compound;
    }

    @Override
    public void readFromNBT(NBTTagCompound compound) {
        super.readFromNBT(compound);
        books.clear();
        ItemStackHelper.loadAllItems(compound, books);
        for (int slot = 0; slot < books.size(); ++slot) {
            ItemStack stack = books.get(slot);
            if (isBook(stack)) {
                stack.setCount(1);
            } else {
                books.set(slot, ItemStack.EMPTY);
            }
        }
        int slot = compound.hasKey("LastSlot", 99)
                ? compound.getInteger("LastSlot") : -1;
        lastSlot = slot >= 0 && slot < 6 ? slot : -1;
    }

    @Override
    public NBTTagCompound getUpdateTag() {
        NBTTagCompound tag = super.writeToNBT(new NBTTagCompound());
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
        handleUpdateTag(packet.getNbtCompound());
    }

    @Override
    public void handleUpdateTag(NBTTagCompound compound) {
        super.readFromNBT(compound);
        clientOccupied = compound.getInteger("Occupied");
        if (world != null) {
            world.markBlockRangeForRenderUpdate(pos, pos);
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

    @Override
    public boolean hasCapability(Capability<?> capability,
                                 @Nullable EnumFacing side) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY
                || super.hasCapability(capability, side);
    }

    @Override
    public <T> T getCapability(Capability<T> capability,
                               @Nullable EnumFacing side) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast(
                    inventory);
        }
        return super.getCapability(capability, side);
    }
}
