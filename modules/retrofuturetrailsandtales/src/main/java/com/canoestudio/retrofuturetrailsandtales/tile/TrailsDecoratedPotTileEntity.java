package com.canoestudio.retrofuturetrailsandtales.tile;

import java.util.List;

import com.canoestudio.retrofuturetrailsandtales.TrailsItems;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.MathHelper;

public final class TrailsDecoratedPotTileEntity extends TileEntity {
    private static final String DECORATIONS = "Sherds";
    private ItemStack contents = ItemStack.EMPTY;
    private NonNullList<ItemStack> decorations =
            NonNullList.withSize(4, ItemStack.EMPTY);
    private long wobbleStart = Long.MIN_VALUE;
    private boolean filled;

    public static boolean isDecoration(Item item) {
        return item == Items.BRICK || TrailsItems.isPotterySherd(item);
    }

    public static NonNullList<ItemStack> decorationsFromStack(ItemStack stack) {
        return readDecorations(stack.getSubCompound("BlockEntityTag"));
    }

    public static ItemStack createStack(List<ItemStack> sherds) {
        ItemStack stack = new ItemStack(TrailsItems.DECORATED_POT);
        boolean decorated = false;
        for (ItemStack sherd : sherds) {
            decorated |= !sherd.isEmpty();
        }
        if (decorated) {
            stack.setTagInfo("BlockEntityTag",
                    writeDecorations(new NBTTagCompound(), sherds));
        }
        return stack;
    }

    private static NonNullList<ItemStack> readDecorations(NBTTagCompound tag) {
        NonNullList<ItemStack> result =
                NonNullList.withSize(4, ItemStack.EMPTY);
        if (tag == null) {
            return result;
        }
        NBTTagList entries = tag.getTagList(DECORATIONS, 10);
        for (int side = 0;
                side < Math.min(entries.tagCount(), result.size()); ++side) {
            ItemStack stack = new ItemStack(entries.getCompoundTagAt(side));
            if (stack.isEmpty() || !isDecoration(stack.getItem())) {
                continue;
            }
            stack.setCount(1);
            result.set(side, stack);
        }
        return result;
    }

    private static NBTTagCompound writeDecorations(NBTTagCompound tag,
                                                   List<ItemStack> sherds) {
        NBTTagList entries = new NBTTagList();
        for (ItemStack sherd : sherds) {
            if (sherd.isEmpty()) {
                entries.appendTag(new NBTTagCompound());
            } else {
                ItemStack single = sherd.copy();
                single.setCount(1);
                entries.appendTag(single.writeToNBT(new NBTTagCompound()));
            }
        }
        tag.setTag(DECORATIONS, entries);
        return tag;
    }

    public List<ItemStack> getDecorations() {
        return decorations;
    }

    public void setDecorations(NBTTagCompound tag) {
        decorations = readDecorations(tag);
        markDirty();
    }

    public boolean insert(ItemStack held) {
        if (held.isEmpty()
                || !contents.isEmpty()
                        && (!ItemStack.areItemsEqual(contents, held)
                                || !ItemStack.areItemStackTagsEqual(
                                        contents, held))) {
            return false;
        }
        int limit = Math.min(64, held.getMaxStackSize());
        if (!contents.isEmpty() && contents.getCount() >= limit) {
            return false;
        }
        if (contents.isEmpty()) {
            contents = held.copy();
            contents.setCount(1);
        } else {
            contents.grow(1);
        }
        markDirty();
        return true;
    }

    public ItemStack takeContents() {
        ItemStack result = contents;
        contents = ItemStack.EMPTY;
        markDirty();
        return result;
    }

    public float fullness() {
        return contents.isEmpty() ? 0.0F
                : (float) contents.getCount()
                        / Math.min(64, contents.getMaxStackSize());
    }

    public int comparatorPower() {
        float fullness = fullness();
        return fullness <= 0.0F ? 0 : MathHelper.floor(fullness * 14.0F) + 1;
    }

    public void wobble(boolean inserted) {
        world.addBlockEvent(pos, getBlockType(), 1, inserted ? 1 : 0);
    }

    public float wobbleProgress(float partialTicks) {
        if (wobbleStart == Long.MIN_VALUE) {
            return 1.0F;
        }
        return MathHelper.clamp((world.getTotalWorldTime() - wobbleStart
                + partialTicks) / (filled ? 7.0F : 10.0F), 0.0F, 1.0F);
    }

    public boolean lastInsertionSucceeded() {
        return filled;
    }

    @Override
    public boolean receiveClientEvent(int id, int type) {
        if (id != 1) {
            return super.receiveClientEvent(id, type);
        }
        wobbleStart = world.getTotalWorldTime();
        filled = type != 0;
        return true;
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound) {
        super.writeToNBT(compound);
        if (!contents.isEmpty()) {
            compound.setTag("Item",
                    contents.writeToNBT(new NBTTagCompound()));
        }
        return writeDecorations(compound, decorations);
    }

    @Override
    public void readFromNBT(NBTTagCompound compound) {
        super.readFromNBT(compound);
        contents = compound.hasKey("Item")
                ? new ItemStack(compound.getCompoundTag("Item"))
                : ItemStack.EMPTY;
        decorations = readDecorations(compound);
    }

    @Override
    public NBTTagCompound getUpdateTag() {
        return writeDecorations(super.getUpdateTag(), decorations);
    }

    @Override
    public SPacketUpdateTileEntity getUpdatePacket() {
        return new SPacketUpdateTileEntity(pos, 0, getUpdateTag());
    }

    @Override
    public void onDataPacket(NetworkManager network,
                             SPacketUpdateTileEntity packet) {
        decorations = readDecorations(packet.getNbtCompound());
    }
}
