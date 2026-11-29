/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityBoat
 *  net.minecraft.entity.item.EntityBoat$Type
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraft.world.World
 */
package com.canoestudio.retrofuturetrailsandtales.common.entity;

import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;

public class TrailsFutureBoat
extends EntityBoat {
    private static final DataParameter<Integer> WOOD = EntityDataManager.createKey(TrailsFutureBoat.class, (DataSerializer)DataSerializers.VARINT);

    public TrailsFutureBoat(World world) {
        super(world);
    }

    protected void entityInit() {
        super.entityInit();
        this.dataManager.register(WOOD, this.defaultWood().ordinal());
    }

    protected Wood defaultWood() {
        return Wood.MANGROVE;
    }

    public Wood getWood() {
        int index = (Integer)this.dataManager.get(WOOD);
        return index >= 0 && index < Wood.VALUES.length ? Wood.VALUES[index] : this.defaultWood();
    }

    public void setWood(Wood wood) {
        this.dataManager.set(WOOD, wood.ordinal());
        this.setBoatType(EntityBoat.Type.getTypeFromString((String)wood.name));
    }

    public boolean hasChest() {
        return false;
    }

    public Item getItemBoat() {
        Item item = this.getWood().item(this.hasChest());
        return item == null ? super.getItemBoat() : item;
    }

    public ITextComponent getDisplayName() {
        return this.hasCustomName() ? super.getDisplayName() : new TextComponentTranslation(new ItemStack(this.getItemBoat()).getTranslationKey() + ".name", new Object[0]);
    }

    public ItemStack getPickedResult(RayTraceResult target) {
        return new ItemStack(this.getItemBoat());
    }

    public double getMountedYOffset() {
        return this.getWood() == Wood.BAMBOO ? (double)this.height * 0.8888888888888888 : (double)this.height / 3.0;
    }

    public void updatePassenger(Entity passenger) {
        super.updatePassenger(passenger);
        if (this.isPassenger(passenger) && !this.isDead) {
            Vec3d offset = this.hasChest() ? new Vec3d(0.0, 0.0, 0.15).rotateYaw(-this.rotationYaw * ((float)Math.PI / 180)) : Vec3d.ZERO;
            passenger.setPosition(passenger.posX + offset.x, this.posY + this.getMountedYOffset(), passenger.posZ + offset.z);
        }
    }

    protected void updateFallState(double height, boolean grounded, IBlockState state, BlockPos pos) {
        this.fallDistance = 0.0f;
        super.updateFallState(height, grounded, state, pos);
        this.fallDistance = 0.0f;
    }

    protected void writeEntityToNBT(NBTTagCompound compound) {
        super.writeEntityToNBT(compound);
        compound.setString("Wood", this.getWood().name);
    }

    protected void readEntityFromNBT(NBTTagCompound compound) {
        super.readEntityFromNBT(compound);
        String name = compound.getString("Wood");
        for (Wood wood : Wood.VALUES) {
            if (!wood.name.equals(name)) continue;
            this.setWood(wood);
            return;
        }
        this.setWood(this.defaultWood());
    }

    public static enum Wood {
        OAK("oak", Items.BOAT),
        SPRUCE("spruce", Items.SPRUCE_BOAT),
        BIRCH("birch", Items.BIRCH_BOAT),
        JUNGLE("jungle", Items.JUNGLE_BOAT),
        ACACIA("acacia", Items.ACACIA_BOAT),
        DARK_OAK("dark_oak", Items.DARK_OAK_BOAT),
        MANGROVE("mangrove", null),
        CHERRY("cherry", null),
        BAMBOO("bamboo", null);

        private static final Wood[] VALUES;
        public final String name;
        public final Item legacyBoat;
        private final ResourceLocation texture;
        private final ResourceLocation chestTexture;

        private Wood(String name, Item legacyBoat) {
            this.name = name;
            this.legacyBoat = legacyBoat;
            this.texture = new ResourceLocation("retrofuturetrailsandtales", "textures/entity/boat/" + name + ".png");
            this.chestTexture = new ResourceLocation("retrofuturetrailsandtales", "textures/entity/chest_boat/" + name + ".png");
        }

        public ResourceLocation texture(boolean chest) {
            return chest ? this.chestTexture : this.texture;
        }

        public String path(boolean chest) {
            return this.name + (chest ? "_chest" : "") + (this == BAMBOO ? "_raft" : "_boat");
        }

        public Item item(boolean chest) {
            return !chest && this.legacyBoat != null ? this.legacyBoat : Item.getByNameOrId((String)("retrofuturetrailsandtales:" + this.path(chest)));
        }

        static {
            VALUES = Wood.values();
        }
    }
}

