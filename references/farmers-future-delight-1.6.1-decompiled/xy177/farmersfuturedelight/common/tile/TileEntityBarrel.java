/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.inventory.Container
 *  net.minecraft.inventory.ContainerChest
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.inventory.ItemStackHelper
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntityLockableLoot
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.tile;

import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntityLockableLoot;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.NonNullList;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.block.BlockBarrel;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class TileEntityBarrel
extends TileEntityLockableLoot {
    private NonNullList<ItemStack> items = NonNullList.func_191197_a((int)27, (Object)ItemStack.field_190927_a);
    private int openers;

    public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }

    public int func_70302_i_() {
        return 27;
    }

    public int func_70297_j_() {
        return 64;
    }

    public boolean func_191420_l() {
        for (ItemStack stack : this.items) {
            if (stack.func_190926_b()) continue;
            return false;
        }
        return true;
    }

    public String func_70005_c_() {
        return this.func_145818_k_() ? this.field_190577_o : "container.farmers_future_delight.barrel";
    }

    public String func_174875_k() {
        return "minecraft:container";
    }

    protected NonNullList<ItemStack> func_190576_q() {
        return this.items;
    }

    public Container func_174876_a(InventoryPlayer inventory, EntityPlayer player) {
        this.func_184281_d(player);
        return new ContainerChest((IInventory)inventory, (IInventory)this, player);
    }

    public void func_145839_a(NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.items = NonNullList.func_191197_a((int)this.func_70302_i_(), (Object)ItemStack.field_190927_a);
        if (!this.func_184283_b(tag)) {
            ItemStackHelper.func_191283_b((NBTTagCompound)tag, this.items);
        }
        if (tag.func_150297_b("CustomName", 8)) {
            this.field_190577_o = tag.func_74779_i("CustomName");
        }
    }

    public NBTTagCompound func_189515_b(NBTTagCompound tag) {
        super.func_189515_b(tag);
        if (!this.func_184282_c(tag)) {
            ItemStackHelper.func_191282_a((NBTTagCompound)tag, this.items);
        }
        if (this.func_145818_k_()) {
            tag.func_74778_a("CustomName", this.field_190577_o);
        }
        return tag;
    }

    public void onLoad() {
        if (!this.field_145850_b.field_72995_K && this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c() instanceof BlockBarrel && ((Boolean)this.field_145850_b.func_180495_p(this.field_174879_c).func_177229_b((IProperty)BlockBarrel.OPEN)).booleanValue()) {
            this.field_145850_b.func_175684_a(this.field_174879_c, this.func_145838_q(), 5);
        }
    }

    public void func_174889_b(EntityPlayer player) {
        if (!(this.field_145850_b == null || this.field_145850_b.field_72995_K || this.func_145837_r() || player.func_175149_v())) {
            this.setOpeners(Math.max(0, this.openers) + 1);
            this.field_145850_b.func_175684_a(this.field_174879_c, this.func_145838_q(), 5);
        }
    }

    public void func_174886_c(EntityPlayer player) {
        if (!(this.field_145850_b == null || this.field_145850_b.field_72995_K || this.func_145837_r() || player.func_175149_v())) {
            this.setOpeners(Math.max(0, this.openers - 1));
        }
    }

    public void recheckOpeners() {
        if (this.field_145850_b.field_72995_K || this.func_145837_r()) {
            return;
        }
        int count = 0;
        for (EntityPlayer player : this.field_145850_b.func_72872_a(EntityPlayer.class, new AxisAlignedBB(this.field_174879_c).func_186662_g(5.0))) {
            if (player.func_175149_v() || !(player.field_71070_bA instanceof ContainerChest) || ((ContainerChest)player.field_71070_bA).func_85151_d() != this) continue;
            ++count;
        }
        this.setOpeners(count);
        if (count > 0) {
            this.field_145850_b.func_175684_a(this.field_174879_c, this.func_145838_q(), 5);
        }
    }

    private void setOpeners(int count) {
        boolean open;
        IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        if (!(state.func_177230_c() instanceof BlockBarrel)) {
            return;
        }
        boolean bl = open = count > 0;
        if ((Boolean)state.func_177229_b((IProperty)BlockBarrel.OPEN) != open) {
            this.playSound(state, open ? FFDSounds.BARREL_OPEN : FFDSounds.BARREL_CLOSE);
            this.field_145850_b.func_180501_a(this.field_174879_c, state.func_177226_a((IProperty)BlockBarrel.OPEN, (Comparable)Boolean.valueOf(open)), 3);
        }
        this.openers = count;
    }

    private void playSound(IBlockState state, SoundEvent sound) {
        EnumFacing direction = (EnumFacing)state.func_177229_b((IProperty)BlockBarrel.FACING);
        this.field_145850_b.func_184148_a(null, (double)this.field_174879_c.func_177958_n() + 0.5 + (double)direction.func_82601_c() * 0.5, (double)this.field_174879_c.func_177956_o() + 0.5 + (double)direction.func_96559_d() * 0.5, (double)this.field_174879_c.func_177952_p() + 0.5 + (double)direction.func_82599_e() * 0.5, sound, SoundCategory.BLOCKS, 0.5f, this.field_145850_b.field_73012_v.nextFloat() * 0.1f + 0.9f);
    }
}

