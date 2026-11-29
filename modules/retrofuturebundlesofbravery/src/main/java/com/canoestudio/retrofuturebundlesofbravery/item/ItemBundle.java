/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockShulkerBox
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.inventory.ClickType
 *  net.minecraft.inventory.Container
 *  net.minecraft.inventory.Slot
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.ActionResult
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.World
 */
package com.canoestudio.retrofuturebundlesofbravery.item;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockShulkerBox;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.stats.StatList;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import com.canoestudio.retrofuturebundlesofbravery.BundleSounds;

public final class ItemBundle
extends Item {
    private static final int CAPACITY = 64;
    private static final int MAX_PREVIEW_STACKS = 12;
    private static final int USE_DURATION = 200;
    private static final double ROUNDING = 1.0E-8;
    private static final String ITEMS = "Items";
    private static final String SELECTION = "SelectedItem";

    public ItemBundle() {
        this.setMaxStackSize(1);
        this.setHasSubtypes(true);
    }

    public static boolean isBundle(ItemStack stack) {
        return !stack.isEmpty() && stack.getItem() instanceof ItemBundle;
    }

    public String getTranslationKey(ItemStack stack) {
        int color = stack.getMetadata() - 1;
        return color >= 0 && color < 16 ? this.getTranslationKey() + "." + EnumDyeColor.byMetadata((int)color).getName() : this.getTranslationKey();
    }

    public void getSubItems(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (this.isInCreativeTab(tab)) {
            for (int color = 0; color <= 16; ++color) {
                items.add(new ItemStack((Item)this, 1, color));
            }
        }
    }

    public static List<ItemStack> contents(ItemStack bundle) {
        ArrayList<ItemStack> stacks = new ArrayList<ItemStack>();
        NBTTagCompound tag = bundle.getTagCompound();
        if (tag != null) {
            NBTTagList items = tag.getTagList(ITEMS, 10);
            for (int index = 0; index < items.tagCount(); ++index) {
                ItemStack stack = new ItemStack(items.getCompoundTagAt(index));
                if (stack.isEmpty()) continue;
                stacks.add(stack);
            }
        }
        return stacks;
    }

    private static void saveContents(ItemStack bundle, List<ItemStack> stacks, int selected) {
        NBTTagCompound tag = bundle.getTagCompound();
        if (stacks.isEmpty()) {
            if (tag != null) {
                tag.removeTag(ITEMS);
                tag.removeTag(SELECTION);
                if (tag.isEmpty()) {
                    bundle.setTagCompound(null);
                }
            }
            return;
        }
        if (tag == null) {
            tag = new NBTTagCompound();
            bundle.setTagCompound(tag);
        }
        NBTTagList items = new NBTTagList();
        for (ItemStack stack : stacks) {
            items.appendTag((NBTBase)stack.writeToNBT(new NBTTagCompound()));
        }
        tag.setTag(ITEMS, (NBTBase)items);
        ItemBundle.setSelection(tag, selected);
    }

    private static double unitWeight(ItemStack stack) {
        if (ItemBundle.isBundle(stack)) {
            return 4.0 + ItemBundle.weight(ItemBundle.contents(stack));
        }
        NBTTagCompound blockData = stack.getSubCompound("BlockEntityTag");
        if (blockData != null && blockData.getTagList("Bees", 10).tagCount() > 0) {
            return 64.0;
        }
        return 64.0 / (double)MathHelper.clamp((int)stack.getMaxStackSize(), (int)1, (int)64);
    }

    private static double weight(List<ItemStack> stacks) {
        double total = 0.0;
        for (ItemStack stack : stacks) {
            total += ItemBundle.unitWeight(stack) * (double)stack.getCount();
        }
        return total;
    }

    private static int insertable(List<ItemStack> stacks, ItemStack stack) {
        if (stack.isEmpty() || Block.getBlockFromItem((Item)stack.getItem()) instanceof BlockShulkerBox) {
            return 0;
        }
        return MathHelper.clamp((int)MathHelper.floor((double)((64.0 - ItemBundle.weight(stacks) + 1.0E-8) / ItemBundle.unitWeight(stack))), (int)0, (int)stack.getCount());
    }

    private static void insert(ItemStack bundle, List<ItemStack> stacks, ItemStack stack, int count) {
        int selection = ItemBundle.selected(bundle, stacks.size());
        for (int index = 0; index < stacks.size(); ++index) {
            ItemStack stored = stacks.get(index);
            if (!ItemStack.areItemsEqual((ItemStack)stored, (ItemStack)stack) || !ItemStack.areItemStackTagsEqual((ItemStack)stored, (ItemStack)stack) || stored.getCount() + count > stored.getMaxStackSize()) continue;
            stacks.remove(index);
            stored.grow(count);
            stacks.add(0, stored);
            ItemBundle.saveContents(bundle, stacks, selection);
            return;
        }
        ItemStack stored = stack.copy();
        stored.setCount(count);
        stacks.add(0, stored);
        ItemBundle.saveContents(bundle, stacks, selection);
    }

    private static ItemStack remove(ItemStack bundle, List<ItemStack> stacks, int index, int count) {
        ItemStack stored = stacks.get(index);
        ItemStack extracted = stored.splitStack(count);
        stacks.remove(index);
        if (!stored.isEmpty()) {
            stacks.add(0, stored);
        }
        ItemBundle.saveContents(bundle, stacks, -1);
        return extracted;
    }

    public static int previewSize(int size) {
        int limit = size <= 12 ? 12 : 11;
        return Math.min(size, limit - (4 - size % 4) % 4);
    }

    public static int progressWidth(List<ItemStack> stacks) {
        return MathHelper.clamp((int)MathHelper.floor((double)((ItemBundle.weight(stacks) + 1.0E-8) * 94.0 / 64.0)), (int)0, (int)94);
    }

    public static int selected(ItemStack bundle, int size) {
        NBTTagCompound tag = bundle.getTagCompound();
        if (tag == null || !tag.hasKey(SELECTION, 3)) {
            return -1;
        }
        int selected = tag.getInteger(SELECTION);
        return selected >= 0 && selected < ItemBundle.previewSize(size) ? selected : -1;
    }

    public static ItemStack selectedStack(ItemStack bundle) {
        if (!(ItemBundle.isBundle(bundle) && bundle.hasTagCompound() && bundle.getTagCompound().hasKey(SELECTION, 3))) {
            return ItemStack.EMPTY;
        }
        List<ItemStack> stacks = ItemBundle.contents(bundle);
        int index = ItemBundle.selected(bundle, stacks.size());
        return index < 0 ? ItemStack.EMPTY : stacks.get(index);
    }

    public static boolean select(ItemStack bundle, int index) {
        if (!ItemBundle.isBundle(bundle)) {
            return false;
        }
        NBTTagCompound tag = bundle.getTagCompound();
        if (tag == null || index < -1) {
            return false;
        }
        if (index < 0 ? !tag.hasKey(SELECTION) : index >= ItemBundle.previewSize(ItemBundle.contents(bundle).size()) || tag.hasKey(SELECTION, 3) && tag.getInteger(SELECTION) == index) {
            return false;
        }
        ItemBundle.setSelection(tag, index);
        return true;
    }

    private static void setSelection(NBTTagCompound tag, int index) {
        if (index < 0) {
            tag.removeTag(SELECTION);
        } else {
            tag.setInteger(SELECTION, index);
        }
    }

    private static int selectedOrFirst(ItemStack bundle, int size) {
        int selected = ItemBundle.selected(bundle, size);
        return selected < 0 ? 0 : selected;
    }

    @Nullable
    public static ItemStack handleSlotClick(Container container, int slotNumber, int button, ClickType type, EntityPlayer player) {
        List<ItemStack> stacks;
        if (player.isSpectator() || slotNumber < 0 || slotNumber >= container.inventorySlots.size()) {
            return null;
        }
        Slot slot = container.getSlot(slotNumber);
        ItemStack cursor = player.inventory.getItemStack();
        ItemStack target = slot.getStack();
        if ((type == ClickType.QUICK_MOVE || type == ClickType.SWAP) && ItemBundle.select(target, -1)) {
            slot.onSlotChanged();
        }
        if (type != ClickType.PICKUP || button != 0 && button != 1) {
            return null;
        }
        if (ItemBundle.isBundle(cursor)) {
            stacks = ItemBundle.contents(cursor);
            if (button == 0 && !target.isEmpty()) {
                int count = ItemBundle.insertable(stacks, target);
                if (count > 0 && slot.canTakeStack(player) && (count == target.getCount() || slot.isItemValid(target))) {
                    ItemStack taken = slot.decrStackSize(count);
                    if (!taken.isEmpty()) {
                        ItemBundle.insert(cursor, stacks, taken, taken.getCount());
                        slot.onTake(player, taken);
                        ItemBundle.playSound(player, BundleSounds.BUNDLE_INSERT);
                    }
                } else {
                    ItemBundle.playSound(player, BundleSounds.BUNDLE_INSERT_FAIL);
                }
                return ItemStack.EMPTY;
            }
            if (button == 1 && target.isEmpty()) {
                if (!stacks.isEmpty()) {
                    int count;
                    int index = ItemBundle.selectedOrFirst(cursor, stacks.size());
                    ItemStack first = stacks.get(index);
                    int n = count = slot.isItemValid(first) ? Math.min(first.getCount(), slot.getItemStackLimit(first)) : 0;
                    if (count > 0) {
                        boolean wholeStack = count == first.getCount();
                        slot.putStack(ItemBundle.remove(cursor, stacks, index, count));
                        if (wholeStack) {
                            ItemBundle.playSound(player, BundleSounds.BUNDLE_REMOVE_ONE);
                        }
                    } else {
                        ItemBundle.select(cursor, -1);
                    }
                }
                return ItemStack.EMPTY;
            }
        }
        if (ItemBundle.isBundle(target)) {
            if (button == 0 && cursor.isEmpty() && ItemBundle.select(target, -1)) {
                slot.onSlotChanged();
            }
            stacks = ItemBundle.contents(target);
            if (button == 0 && !cursor.isEmpty()) {
                int count;
                int n = count = slot.canTakeStack(player) && slot.isItemValid(target) ? ItemBundle.insertable(stacks, cursor) : 0;
                if (count > 0) {
                    ItemBundle.insert(target, stacks, cursor, count);
                    cursor.shrink(count);
                    slot.onSlotChanged();
                    ItemBundle.playSound(player, BundleSounds.BUNDLE_INSERT);
                } else {
                    ItemBundle.playSound(player, BundleSounds.BUNDLE_INSERT_FAIL);
                }
                return ItemStack.EMPTY;
            }
            if (button == 1 && cursor.isEmpty()) {
                if (!stacks.isEmpty() && slot.canTakeStack(player) && slot.isItemValid(target)) {
                    int index = ItemBundle.selectedOrFirst(target, stacks.size());
                    player.inventory.setItemStack(ItemBundle.remove(target, stacks, index, stacks.get(index).getCount()));
                    slot.onSlotChanged();
                    ItemBundle.playSound(player, BundleSounds.BUNDLE_REMOVE_ONE);
                } else if (ItemBundle.select(target, -1)) {
                    slot.onSlotChanged();
                }
                return ItemStack.EMPTY;
            }
            if (ItemBundle.select(target, -1)) {
                slot.onSlotChanged();
            }
        }
        return null;
    }

    private static void playSound(EntityPlayer player, SoundEvent sound) {
        if (!player.world.isRemote) {
            boolean transfer = sound != BundleSounds.BUNDLE_INSERT_FAIL;
            player.world.playSound(null, player.posX, player.posY, player.posZ, sound, SoundCategory.PLAYERS, transfer ? 0.8f : 1.0f, transfer ? 0.8f + player.world.rand.nextFloat() * 0.4f : 1.0f);
        }
    }

    public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand) {
        player.setActiveHand(hand);
        return new ActionResult(EnumActionResult.SUCCESS, player.getHeldItem(hand));
    }

    public int getMaxItemUseDuration(ItemStack stack) {
        return 200;
    }

    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return slotChanged || oldStack.getItem() != newStack.getItem() || oldStack.getMetadata() != newStack.getMetadata();
    }

    public boolean canContinueUsing(ItemStack oldStack, ItemStack newStack) {
        return ItemStack.areItemsEqual((ItemStack)oldStack, (ItemStack)newStack);
    }

    public void onUsingTick(ItemStack bundle, EntityLivingBase living, int remaining) {
        if (living.world.isRemote || !(living instanceof EntityPlayer) || remaining != 200 && (remaining >= 190 || remaining % 2 != 0)) {
            return;
        }
        List<ItemStack> stacks = ItemBundle.contents(bundle);
        if (stacks.isEmpty()) {
            return;
        }
        EntityPlayer player = (EntityPlayer)living;
        int index = ItemBundle.selectedOrFirst(bundle, stacks.size());
        if (player.dropItem(stacks.get(index), true, false) != null) {
            stacks.remove(index);
            ItemBundle.saveContents(bundle, stacks, -1);
            ItemBundle.playSound(player, BundleSounds.BUNDLE_REMOVE_ONE);
            ItemBundle.playSound(player, BundleSounds.BUNDLE_DROP_CONTENTS);
            player.addStat(StatList.getObjectUseStats((Item)this));
        }
    }

    public boolean showDurabilityBar(ItemStack stack) {
        return !ItemBundle.contents(stack).isEmpty();
    }

    public double getDurabilityForDisplay(ItemStack stack) {
        double fullness = MathHelper.clamp((double)(ItemBundle.weight(ItemBundle.contents(stack)) / 64.0), (double)0.0, (double)1.0);
        return 1.0 - (double)(1 + MathHelper.floor((double)(12.0 * fullness))) / 13.0;
    }

    public int getRGBDurabilityForDisplay(ItemStack stack) {
        return ItemBundle.weight(ItemBundle.contents(stack)) >= 63.99999999 ? 0xFF5454 : 7374847;
    }
}

