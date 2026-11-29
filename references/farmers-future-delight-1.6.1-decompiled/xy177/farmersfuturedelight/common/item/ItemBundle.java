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
package xy177.farmersfuturedelight.common.item;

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
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class ItemBundle
extends Item {
    private static final int CAPACITY = 64;
    private static final int MAX_PREVIEW_STACKS = 12;
    private static final int USE_DURATION = 200;
    private static final double ROUNDING = 1.0E-8;
    private static final String ITEMS = "Items";
    private static final String SELECTION = "SelectedItem";

    public ItemBundle() {
        this.func_77625_d(1);
        this.func_77627_a(true);
    }

    public static boolean isBundle(ItemStack stack) {
        return !stack.func_190926_b() && stack.func_77973_b() instanceof ItemBundle;
    }

    public String func_77667_c(ItemStack stack) {
        int color = stack.func_77960_j() - 1;
        return color >= 0 && color < 16 ? this.func_77658_a() + "." + EnumDyeColor.func_176764_b((int)color).func_176610_l() : this.func_77658_a();
    }

    public void func_150895_a(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            for (int color = 0; color <= 16; ++color) {
                items.add((Object)new ItemStack((Item)this, 1, color));
            }
        }
    }

    public static List<ItemStack> contents(ItemStack bundle) {
        ArrayList<ItemStack> stacks = new ArrayList<ItemStack>();
        NBTTagCompound tag = bundle.func_77978_p();
        if (tag != null) {
            NBTTagList items = tag.func_150295_c(ITEMS, 10);
            for (int index = 0; index < items.func_74745_c(); ++index) {
                ItemStack stack = new ItemStack(items.func_150305_b(index));
                if (stack.func_190926_b()) continue;
                stacks.add(stack);
            }
        }
        return stacks;
    }

    private static void saveContents(ItemStack bundle, List<ItemStack> stacks, int selected) {
        NBTTagCompound tag = bundle.func_77978_p();
        if (stacks.isEmpty()) {
            if (tag != null) {
                tag.func_82580_o(ITEMS);
                tag.func_82580_o(SELECTION);
                if (tag.func_82582_d()) {
                    bundle.func_77982_d(null);
                }
            }
            return;
        }
        if (tag == null) {
            tag = new NBTTagCompound();
            bundle.func_77982_d(tag);
        }
        NBTTagList items = new NBTTagList();
        for (ItemStack stack : stacks) {
            items.func_74742_a((NBTBase)stack.func_77955_b(new NBTTagCompound()));
        }
        tag.func_74782_a(ITEMS, (NBTBase)items);
        ItemBundle.setSelection(tag, selected);
    }

    private static double unitWeight(ItemStack stack) {
        if (ItemBundle.isBundle(stack)) {
            return 4.0 + ItemBundle.weight(ItemBundle.contents(stack));
        }
        NBTTagCompound blockData = stack.func_179543_a("BlockEntityTag");
        if (blockData != null && blockData.func_150295_c("Bees", 10).func_74745_c() > 0) {
            return 64.0;
        }
        return 64.0 / (double)MathHelper.func_76125_a((int)stack.func_77976_d(), (int)1, (int)64);
    }

    private static double weight(List<ItemStack> stacks) {
        double total = 0.0;
        for (ItemStack stack : stacks) {
            total += ItemBundle.unitWeight(stack) * (double)stack.func_190916_E();
        }
        return total;
    }

    private static int insertable(List<ItemStack> stacks, ItemStack stack) {
        if (stack.func_190926_b() || Block.func_149634_a((Item)stack.func_77973_b()) instanceof BlockShulkerBox) {
            return 0;
        }
        return MathHelper.func_76125_a((int)MathHelper.func_76128_c((double)((64.0 - ItemBundle.weight(stacks) + 1.0E-8) / ItemBundle.unitWeight(stack))), (int)0, (int)stack.func_190916_E());
    }

    private static void insert(ItemStack bundle, List<ItemStack> stacks, ItemStack stack, int count) {
        int selection = ItemBundle.selected(bundle, stacks.size());
        for (int index = 0; index < stacks.size(); ++index) {
            ItemStack stored = stacks.get(index);
            if (!ItemStack.func_179545_c((ItemStack)stored, (ItemStack)stack) || !ItemStack.func_77970_a((ItemStack)stored, (ItemStack)stack) || stored.func_190916_E() + count > stored.func_77976_d()) continue;
            stacks.remove(index);
            stored.func_190917_f(count);
            stacks.add(0, stored);
            ItemBundle.saveContents(bundle, stacks, selection);
            return;
        }
        ItemStack stored = stack.func_77946_l();
        stored.func_190920_e(count);
        stacks.add(0, stored);
        ItemBundle.saveContents(bundle, stacks, selection);
    }

    private static ItemStack remove(ItemStack bundle, List<ItemStack> stacks, int index, int count) {
        ItemStack stored = stacks.get(index);
        ItemStack extracted = stored.func_77979_a(count);
        stacks.remove(index);
        if (!stored.func_190926_b()) {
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
        return MathHelper.func_76125_a((int)MathHelper.func_76128_c((double)((ItemBundle.weight(stacks) + 1.0E-8) * 94.0 / 64.0)), (int)0, (int)94);
    }

    public static int selected(ItemStack bundle, int size) {
        NBTTagCompound tag = bundle.func_77978_p();
        if (tag == null || !tag.func_150297_b(SELECTION, 3)) {
            return -1;
        }
        int selected = tag.func_74762_e(SELECTION);
        return selected >= 0 && selected < ItemBundle.previewSize(size) ? selected : -1;
    }

    public static ItemStack selectedStack(ItemStack bundle) {
        if (!(ItemBundle.isBundle(bundle) && bundle.func_77942_o() && bundle.func_77978_p().func_150297_b(SELECTION, 3))) {
            return ItemStack.field_190927_a;
        }
        List<ItemStack> stacks = ItemBundle.contents(bundle);
        int index = ItemBundle.selected(bundle, stacks.size());
        return index < 0 ? ItemStack.field_190927_a : stacks.get(index);
    }

    public static boolean select(ItemStack bundle, int index) {
        if (!ItemBundle.isBundle(bundle)) {
            return false;
        }
        NBTTagCompound tag = bundle.func_77978_p();
        if (tag == null || index < -1) {
            return false;
        }
        if (index < 0 ? !tag.func_74764_b(SELECTION) : index >= ItemBundle.previewSize(ItemBundle.contents(bundle).size()) || tag.func_150297_b(SELECTION, 3) && tag.func_74762_e(SELECTION) == index) {
            return false;
        }
        ItemBundle.setSelection(tag, index);
        return true;
    }

    private static void setSelection(NBTTagCompound tag, int index) {
        if (index < 0) {
            tag.func_82580_o(SELECTION);
        } else {
            tag.func_74768_a(SELECTION, index);
        }
    }

    private static int selectedOrFirst(ItemStack bundle, int size) {
        int selected = ItemBundle.selected(bundle, size);
        return selected < 0 ? 0 : selected;
    }

    @Nullable
    public static ItemStack handleSlotClick(Container container, int slotNumber, int button, ClickType type, EntityPlayer player) {
        List<ItemStack> stacks;
        if (player.func_175149_v() || slotNumber < 0 || slotNumber >= container.field_75151_b.size()) {
            return null;
        }
        Slot slot = container.func_75139_a(slotNumber);
        ItemStack cursor = player.field_71071_by.func_70445_o();
        ItemStack target = slot.func_75211_c();
        if ((type == ClickType.QUICK_MOVE || type == ClickType.SWAP) && ItemBundle.select(target, -1)) {
            slot.func_75218_e();
        }
        if (type != ClickType.PICKUP || button != 0 && button != 1) {
            return null;
        }
        if (ItemBundle.isBundle(cursor)) {
            stacks = ItemBundle.contents(cursor);
            if (button == 0 && !target.func_190926_b()) {
                int count = ItemBundle.insertable(stacks, target);
                if (count > 0 && slot.func_82869_a(player) && (count == target.func_190916_E() || slot.func_75214_a(target))) {
                    ItemStack taken = slot.func_75209_a(count);
                    if (!taken.func_190926_b()) {
                        ItemBundle.insert(cursor, stacks, taken, taken.func_190916_E());
                        slot.func_190901_a(player, taken);
                        ItemBundle.playSound(player, FFDSounds.BUNDLE_INSERT);
                    }
                } else {
                    ItemBundle.playSound(player, FFDSounds.BUNDLE_INSERT_FAIL);
                }
                return ItemStack.field_190927_a;
            }
            if (button == 1 && target.func_190926_b()) {
                if (!stacks.isEmpty()) {
                    int count;
                    int index = ItemBundle.selectedOrFirst(cursor, stacks.size());
                    ItemStack first = stacks.get(index);
                    int n = count = slot.func_75214_a(first) ? Math.min(first.func_190916_E(), slot.func_178170_b(first)) : 0;
                    if (count > 0) {
                        boolean wholeStack = count == first.func_190916_E();
                        slot.func_75215_d(ItemBundle.remove(cursor, stacks, index, count));
                        if (wholeStack) {
                            ItemBundle.playSound(player, FFDSounds.BUNDLE_REMOVE_ONE);
                        }
                    } else {
                        ItemBundle.select(cursor, -1);
                    }
                }
                return ItemStack.field_190927_a;
            }
        }
        if (ItemBundle.isBundle(target)) {
            if (button == 0 && cursor.func_190926_b() && ItemBundle.select(target, -1)) {
                slot.func_75218_e();
            }
            stacks = ItemBundle.contents(target);
            if (button == 0 && !cursor.func_190926_b()) {
                int count;
                int n = count = slot.func_82869_a(player) && slot.func_75214_a(target) ? ItemBundle.insertable(stacks, cursor) : 0;
                if (count > 0) {
                    ItemBundle.insert(target, stacks, cursor, count);
                    cursor.func_190918_g(count);
                    slot.func_75218_e();
                    ItemBundle.playSound(player, FFDSounds.BUNDLE_INSERT);
                } else {
                    ItemBundle.playSound(player, FFDSounds.BUNDLE_INSERT_FAIL);
                }
                return ItemStack.field_190927_a;
            }
            if (button == 1 && cursor.func_190926_b()) {
                if (!stacks.isEmpty() && slot.func_82869_a(player) && slot.func_75214_a(target)) {
                    int index = ItemBundle.selectedOrFirst(target, stacks.size());
                    player.field_71071_by.func_70437_b(ItemBundle.remove(target, stacks, index, stacks.get(index).func_190916_E()));
                    slot.func_75218_e();
                    ItemBundle.playSound(player, FFDSounds.BUNDLE_REMOVE_ONE);
                } else if (ItemBundle.select(target, -1)) {
                    slot.func_75218_e();
                }
                return ItemStack.field_190927_a;
            }
            if (ItemBundle.select(target, -1)) {
                slot.func_75218_e();
            }
        }
        return null;
    }

    private static void playSound(EntityPlayer player, SoundEvent sound) {
        if (!player.field_70170_p.field_72995_K) {
            boolean transfer = sound != FFDSounds.BUNDLE_INSERT_FAIL;
            player.field_70170_p.func_184148_a(null, player.field_70165_t, player.field_70163_u, player.field_70161_v, sound, SoundCategory.PLAYERS, transfer ? 0.8f : 1.0f, transfer ? 0.8f + player.field_70170_p.field_73012_v.nextFloat() * 0.4f : 1.0f);
        }
    }

    public ActionResult<ItemStack> func_77659_a(World world, EntityPlayer player, EnumHand hand) {
        player.func_184598_c(hand);
        return new ActionResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
    }

    public int func_77626_a(ItemStack stack) {
        return 200;
    }

    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return slotChanged || oldStack.func_77973_b() != newStack.func_77973_b() || oldStack.func_77960_j() != newStack.func_77960_j();
    }

    public boolean canContinueUsing(ItemStack oldStack, ItemStack newStack) {
        return ItemStack.func_179545_c((ItemStack)oldStack, (ItemStack)newStack);
    }

    public void onUsingTick(ItemStack bundle, EntityLivingBase living, int remaining) {
        if (living.field_70170_p.field_72995_K || !(living instanceof EntityPlayer) || remaining != 200 && (remaining >= 190 || remaining % 2 != 0)) {
            return;
        }
        List<ItemStack> stacks = ItemBundle.contents(bundle);
        if (stacks.isEmpty()) {
            return;
        }
        EntityPlayer player = (EntityPlayer)living;
        int index = ItemBundle.selectedOrFirst(bundle, stacks.size());
        if (player.func_146097_a(stacks.get(index), true, false) != null) {
            stacks.remove(index);
            ItemBundle.saveContents(bundle, stacks, -1);
            ItemBundle.playSound(player, FFDSounds.BUNDLE_REMOVE_ONE);
            ItemBundle.playSound(player, FFDSounds.BUNDLE_DROP_CONTENTS);
            player.func_71029_a(StatList.func_188057_b((Item)this));
        }
    }

    public boolean showDurabilityBar(ItemStack stack) {
        return !ItemBundle.contents(stack).isEmpty();
    }

    public double getDurabilityForDisplay(ItemStack stack) {
        double fullness = MathHelper.func_151237_a((double)(ItemBundle.weight(ItemBundle.contents(stack)) / 64.0), (double)0.0, (double)1.0);
        return 1.0 - (double)(1 + MathHelper.func_76128_c((double)(12.0 * fullness))) / 13.0;
    }

    public int getRGBDurabilityForDisplay(ItemStack stack) {
        return ItemBundle.weight(ItemBundle.contents(stack)) >= 63.99999999 ? 0xFF5454 : 7374847;
    }
}

