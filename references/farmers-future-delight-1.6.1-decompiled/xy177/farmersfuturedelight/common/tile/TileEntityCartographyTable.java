/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.inventory.ItemStackHelper
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemMap
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraft.world.World
 *  net.minecraft.world.storage.MapData
 */
package xy177.farmersfuturedelight.common.tile;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.NonNullList;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;
import net.minecraft.world.storage.MapData;
import xy177.farmersfuturedelight.common.item.FFDMapItemAccess;
import xy177.farmersfuturedelight.common.item.FFDMapLockData;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class TileEntityCartographyTable
extends TileEntity
implements IInventory {
    public static final int NONE = 0;
    public static final int SCALE = 1;
    public static final int DUPLICATE = 2;
    public static final int LOCK = 3;
    private NonNullList<ItemStack> items = NonNullList.func_191197_a((int)2, (Object)ItemStack.field_190927_a);

    public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }

    public int getOperation() {
        ItemStack map = (ItemStack)this.items.get(0);
        ItemStack additional = (ItemStack)this.items.get(1);
        if (this.field_145850_b == null || map.func_190926_b() || !(map.func_77973_b() instanceof ItemMap)) {
            return 0;
        }
        MapData data = ((ItemMap)map.func_77973_b()).func_77873_a(map, this.field_145850_b);
        if (data == null) {
            return 0;
        }
        boolean locked = FFDMapLockData.isLocked(this.field_145850_b, map, data);
        if (additional.func_77973_b() == Items.field_151121_aF && !locked && data.field_76197_d < 4) {
            return 1;
        }
        if (additional.func_77973_b() == Items.field_151148_bJ) {
            return 2;
        }
        if (additional.func_77973_b() == Item.func_150898_a((Block)Blocks.field_150410_aZ) && !locked) {
            return 3;
        }
        return 0;
    }

    public MapData getMapData() {
        ItemStack map = (ItemStack)this.items.get(0);
        if (this.field_145850_b == null || map.func_190926_b() || !(map.func_77973_b() instanceof ItemMap)) {
            return null;
        }
        return ((ItemMap)map.func_77973_b()).func_77873_a(map, this.field_145850_b);
    }

    public ItemStack getResult() {
        int operation = this.getOperation();
        if (operation == 0) {
            return ItemStack.field_190927_a;
        }
        ItemStack result = ((ItemStack)this.items.get(0)).func_77946_l();
        result.func_190920_e(operation == 2 ? 2 : 1);
        return result;
    }

    public boolean takeResult(ItemStack result) {
        if (this.field_145850_b == null || this.field_145850_b.field_72995_K || result.func_190926_b()) {
            return false;
        }
        int operation = this.getOperation();
        if (operation == 0) {
            return false;
        }
        if (operation == 1) {
            FFDMapItemAccess.scaleMap(result, this.field_145850_b);
        } else if (operation == 3) {
            FFDMapLockData.lockCopy(this.field_145850_b, result);
        }
        ((ItemStack)this.items.get(0)).func_190918_g(1);
        ((ItemStack)this.items.get(1)).func_190918_g(1);
        if (((ItemStack)this.items.get(0)).func_190926_b()) {
            this.items.set(0, (Object)ItemStack.field_190927_a);
        }
        if (((ItemStack)this.items.get(1)).func_190926_b()) {
            this.items.set(1, (Object)ItemStack.field_190927_a);
        }
        this.func_70296_d();
        this.field_145850_b.func_184133_a(null, this.field_174879_c, FFDSounds.CARTOGRAPHY_TABLE_TAKE_RESULT, SoundCategory.BLOCKS, 1.0f, 1.0f);
        return true;
    }

    public void dropContents() {
        for (int index = 0; index < this.items.size(); ++index) {
            ItemStack stack = (ItemStack)this.items.get(index);
            if (stack.func_190926_b()) continue;
            this.field_145850_b.func_72838_d((Entity)new EntityItem(this.field_145850_b, (double)this.field_174879_c.func_177958_n() + 0.5, (double)this.field_174879_c.func_177956_o() + 0.5, (double)this.field_174879_c.func_177952_p() + 0.5, stack.func_77946_l()));
            this.items.set(index, (Object)ItemStack.field_190927_a);
        }
    }

    public boolean func_70300_a(EntityPlayer player) {
        return this.field_145850_b != null && this.field_145850_b.func_175625_s(this.field_174879_c) == this && player.func_70092_e((double)this.field_174879_c.func_177958_n() + 0.5, (double)this.field_174879_c.func_177956_o() + 0.5, (double)this.field_174879_c.func_177952_p() + 0.5) <= 64.0;
    }

    public int func_70302_i_() {
        return 2;
    }

    public boolean func_191420_l() {
        return ((ItemStack)this.items.get(0)).func_190926_b() && ((ItemStack)this.items.get(1)).func_190926_b();
    }

    public ItemStack func_70301_a(int index) {
        return index >= 0 && index < this.items.size() ? (ItemStack)this.items.get(index) : ItemStack.field_190927_a;
    }

    public ItemStack func_70298_a(int index, int count) {
        if (index < 0 || index >= this.items.size()) {
            return ItemStack.field_190927_a;
        }
        ItemStack result = ItemStackHelper.func_188382_a(this.items, (int)index, (int)count);
        if (!result.func_190926_b()) {
            this.func_70296_d();
        }
        return result;
    }

    public ItemStack func_70304_b(int index) {
        if (index < 0 || index >= this.items.size()) {
            return ItemStack.field_190927_a;
        }
        ItemStack result = ItemStackHelper.func_188383_a(this.items, (int)index);
        if (!result.func_190926_b()) {
            this.func_70296_d();
        }
        return result;
    }

    public void func_70299_a(int index, ItemStack stack) {
        if (index < 0 || index >= this.items.size()) {
            return;
        }
        this.items.set(index, (Object)(stack.func_190926_b() ? ItemStack.field_190927_a : stack));
        if (!stack.func_190926_b() && stack.func_190916_E() > this.func_70297_j_()) {
            stack.func_190920_e(this.func_70297_j_());
        }
        this.func_70296_d();
    }

    public int func_70297_j_() {
        return 64;
    }

    public void func_70296_d() {
        super.func_70296_d();
        if (this.field_145850_b != null && this.field_145850_b.func_175625_s(this.field_174879_c) == this) {
            this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 3);
        }
    }

    public String func_70005_c_() {
        return "container.farmers_future_delight.cartography_table";
    }

    public boolean func_145818_k_() {
        return false;
    }

    public ITextComponent func_145748_c_() {
        return new TextComponentTranslation(this.func_70005_c_(), new Object[0]);
    }

    public boolean func_94041_b(int index, ItemStack stack) {
        if (index == 0) {
            return this.field_145850_b != null && stack.func_77973_b() instanceof ItemMap && ((ItemMap)stack.func_77973_b()).func_77873_a(stack, this.field_145850_b) != null;
        }
        return index == 1 && (stack.func_77973_b() == Items.field_151121_aF || stack.func_77973_b() == Items.field_151148_bJ || stack.func_77973_b() == Item.func_150898_a((Block)Blocks.field_150410_aZ));
    }

    public int func_174887_a_(int id) {
        return 0;
    }

    public void func_174885_b(int id, int value) {
    }

    public int func_174890_g() {
        return 0;
    }

    public void func_174888_l() {
        this.items.set(0, (Object)ItemStack.field_190927_a);
        this.items.set(1, (Object)ItemStack.field_190927_a);
        this.func_70296_d();
    }

    public void func_174889_b(EntityPlayer player) {
    }

    public void func_174886_c(EntityPlayer player) {
    }

    public void func_145839_a(NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.items = NonNullList.func_191197_a((int)2, (Object)ItemStack.field_190927_a);
        ItemStackHelper.func_191283_b((NBTTagCompound)tag, this.items);
    }

    public NBTTagCompound func_189515_b(NBTTagCompound tag) {
        super.func_189515_b(tag);
        ItemStackHelper.func_191282_a((NBTTagCompound)tag, this.items);
        return tag;
    }
}

