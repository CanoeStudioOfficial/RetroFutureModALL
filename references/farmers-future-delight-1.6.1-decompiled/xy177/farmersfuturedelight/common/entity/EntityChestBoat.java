/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.inventory.InventoryHelper
 *  net.minecraft.inventory.ItemStackHelper
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.NonNullList
 *  net.minecraft.world.World
 *  net.minecraftforge.common.capabilities.Capability
 *  net.minecraftforge.common.util.ITeleporter
 *  net.minecraftforge.items.CapabilityItemHandler
 *  net.minecraftforge.items.wrapper.InvWrapper
 */
package xy177.farmersfuturedelight.common.entity;

import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.util.ITeleporter;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.wrapper.InvWrapper;
import xy177.farmersfuturedelight.common.entity.EntityFutureBoat;

public final class EntityChestBoat
extends EntityFutureBoat
implements IInventory {
    private final NonNullList<ItemStack> items = NonNullList.func_191197_a((int)27, (Object)ItemStack.field_190927_a);
    private final InvWrapper itemHandler = new InvWrapper((IInventory)this);
    private boolean transferring;

    public EntityChestBoat(World world) {
        super(world);
    }

    @Override
    protected EntityFutureBoat.Wood defaultWood() {
        return EntityFutureBoat.Wood.OAK;
    }

    @Override
    public boolean hasChest() {
        return true;
    }

    protected boolean func_184219_q(Entity passenger) {
        return this.func_184188_bt().isEmpty();
    }

    public boolean func_184230_a(EntityPlayer player, EnumHand hand) {
        if (player.func_70093_af() || !this.func_184219_q((Entity)player)) {
            this.openStorage(player);
            return true;
        }
        return super.func_184230_a(player, hand);
    }

    public void openStorage(EntityPlayer player) {
        if (!this.field_70170_p.field_72995_K && this.func_70300_a(player)) {
            player.func_71007_a((IInventory)this);
        }
    }

    public void func_70106_y() {
        if (!(this.field_70170_p.field_72995_K || this.field_70128_L || this.transferring)) {
            InventoryHelper.func_180176_a((World)this.field_70170_p, (Entity)this, (IInventory)this);
        }
        super.func_70106_y();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public Entity changeDimension(int dimension, ITeleporter teleporter) {
        this.transferring = true;
        try {
            Entity entity = super.changeDimension(dimension, teleporter);
            return entity;
        }
        finally {
            this.transferring = false;
        }
    }

    @Override
    protected void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        ItemStackHelper.func_191282_a((NBTTagCompound)compound, this.items);
    }

    @Override
    protected void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.items.clear();
        ItemStackHelper.func_191283_b((NBTTagCompound)compound, this.items);
    }

    public int func_70302_i_() {
        return this.items.size();
    }

    public boolean func_191420_l() {
        for (ItemStack stack : this.items) {
            if (stack.func_190926_b()) continue;
            return false;
        }
        return true;
    }

    public ItemStack func_70301_a(int index) {
        return (ItemStack)this.items.get(index);
    }

    public ItemStack func_70298_a(int index, int count) {
        return ItemStackHelper.func_188382_a(this.items, (int)index, (int)count);
    }

    public ItemStack func_70304_b(int index) {
        return ItemStackHelper.func_188383_a(this.items, (int)index);
    }

    public void func_70299_a(int index, ItemStack stack) {
        this.items.set(index, (Object)stack);
        if (!stack.func_190926_b() && stack.func_190916_E() > this.func_70297_j_()) {
            stack.func_190920_e(this.func_70297_j_());
        }
    }

    public int func_70297_j_() {
        return 64;
    }

    public boolean func_70300_a(EntityPlayer player) {
        return this.func_70089_S() && player.field_70170_p == this.field_70170_p && player.func_70068_e((Entity)this) <= 64.0;
    }

    public boolean func_94041_b(int index, ItemStack stack) {
        return true;
    }

    public void func_174888_l() {
        this.items.clear();
    }

    public void func_70296_d() {
    }

    public void func_174889_b(EntityPlayer player) {
    }

    public void func_174886_c(EntityPlayer player) {
    }

    public int func_174887_a_(int id) {
        return 0;
    }

    public void func_174885_b(int id, int value) {
    }

    public int func_174890_g() {
        return 0;
    }

    public boolean hasCapability(Capability<?> capability, @Nullable EnumFacing side) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability(capability, side);
    }

    @Nullable
    public <T> T getCapability(Capability<T> capability, @Nullable EnumFacing side) {
        return (T)(capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY ? CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)this.itemHandler) : super.getCapability(capability, side));
    }
}

