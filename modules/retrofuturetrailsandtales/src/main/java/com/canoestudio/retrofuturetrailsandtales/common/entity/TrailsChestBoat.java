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
package com.canoestudio.retrofuturetrailsandtales.common.entity;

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
import com.canoestudio.retrofuturetrailsandtales.common.entity.TrailsFutureBoat;

public final class TrailsChestBoat
extends TrailsFutureBoat
implements IInventory {
    private final NonNullList<ItemStack> items =
            NonNullList.<ItemStack>withSize(27, ItemStack.EMPTY);
    private final InvWrapper itemHandler = new InvWrapper((IInventory)this);
    private boolean transferring;

    public TrailsChestBoat(World world) {
        super(world);
    }

    @Override
    protected TrailsFutureBoat.Wood defaultWood() {
        return TrailsFutureBoat.Wood.OAK;
    }

    @Override
    public boolean hasChest() {
        return true;
    }

    protected boolean canFitPassenger(Entity passenger) {
        return this.getPassengers().isEmpty();
    }

    public boolean processInitialInteract(EntityPlayer player, EnumHand hand) {
        if (player.isSneaking() || !this.canFitPassenger((Entity)player)) {
            this.openStorage(player);
            return true;
        }
        return super.processInitialInteract(player, hand);
    }

    public void openStorage(EntityPlayer player) {
        if (!this.world.isRemote && this.isUsableByPlayer(player)) {
            player.displayGUIChest((IInventory)this);
        }
    }

    public void setDead() {
        if (!(this.world.isRemote || this.isDead || this.transferring)) {
            InventoryHelper.dropInventoryItems((World)this.world, (Entity)this, (IInventory)this);
        }
        super.setDead();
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
    protected void writeEntityToNBT(NBTTagCompound compound) {
        super.writeEntityToNBT(compound);
        ItemStackHelper.saveAllItems((NBTTagCompound)compound, this.items);
    }

    @Override
    protected void readEntityFromNBT(NBTTagCompound compound) {
        super.readEntityFromNBT(compound);
        this.items.clear();
        ItemStackHelper.loadAllItems((NBTTagCompound)compound, this.items);
    }

    public int getSizeInventory() {
        return this.items.size();
    }

    public boolean isEmpty() {
        for (ItemStack stack : this.items) {
            if (stack.isEmpty()) continue;
            return false;
        }
        return true;
    }

    public ItemStack getStackInSlot(int index) {
        return (ItemStack)this.items.get(index);
    }

    public ItemStack decrStackSize(int index, int count) {
        return ItemStackHelper.getAndSplit(this.items, (int)index, (int)count);
    }

    public ItemStack removeStackFromSlot(int index) {
        return ItemStackHelper.getAndRemove(this.items, (int)index);
    }

    public void setInventorySlotContents(int index, ItemStack stack) {
        this.items.set(index, stack);
        if (!stack.isEmpty() && stack.getCount() > this.getInventoryStackLimit()) {
            stack.setCount(this.getInventoryStackLimit());
        }
    }

    public int getInventoryStackLimit() {
        return 64;
    }

    public boolean isUsableByPlayer(EntityPlayer player) {
        return this.isEntityAlive() && player.world == this.world && player.getDistanceSq((Entity)this) <= 64.0;
    }

    public boolean isItemValidForSlot(int index, ItemStack stack) {
        return true;
    }

    public void clear() {
        this.items.clear();
    }

    public void markDirty() {
    }

    public void openInventory(EntityPlayer player) {
    }

    public void closeInventory(EntityPlayer player) {
    }

    public int getField(int id) {
        return 0;
    }

    public void setField(int id, int value) {
    }

    public int getFieldCount() {
        return 0;
    }

    public boolean hasCapability(Capability<?> capability, @Nullable EnumFacing side) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability(capability, side);
    }

    @Nullable
    public <t> t getCapability(Capability<t> capability, @Nullable EnumFacing side) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY
                ? CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast(
                        this.itemHandler)
                : super.getCapability(capability, side);
    }
}

