/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 */
package com.canoestudio.retrofuturethewildupdate.common.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import com.canoestudio.retrofuturethewildupdate.WildLootTables;
import com.canoestudio.retrofuturethewildupdate.WildAdvancements;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityAbstractFish;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityFrog;
import com.canoestudio.retrofuturethewildupdate.common.entity.WildAgeLock;
import com.canoestudio.retrofuturethewildupdate.WildItems;
import com.canoestudio.retrofuturethewildupdate.WildSounds;

public final class EntityTadpole
extends EntityAbstractFish {
    public static final int GROWTH_TICKS = 24000;
    private int age;

    public EntityTadpole(World world) {
        super(world);
        this.setSize(0.4f, 0.3f);
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(6.0);
    }

    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (!this.world.isRemote && this.isEntityAlive() && !WildAgeLock.isLocked((EntityLivingBase)this)) {
            this.setAge(this.age + 1);
            if (this.age == 24000) {
                this.growUp();
            }
        }
    }

    public boolean isChild() {
        return true;
    }

    @Override
    protected boolean canDespawn() {
        return false;
    }

    @Override
    protected void onBucketCapture(EntityPlayerMP player) {
        WildAdvancements.TADPOLE_IN_A_BUCKET.trigger(player);
    }

    @Override
    public float getEyeHeight() {
        return 0.195f;
    }

    public int getAge() {
        return this.age;
    }

    public void setAge(int age) {
        this.age = MathHelper.clamp((int)age, (int)0, (int)24000);
    }

    private void growUp() {
        EntityFrog frog = new EntityFrog(this.world);
        frog.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, this.rotationPitch);
        frog.onInitialSpawn(this.world.getDifficultyForLocation(frog.getPosition()), null);
        frog.setNoAI(this.isAIDisabled());
        frog.setSilent(this.isSilent());
        frog.setNoGravity(this.hasNoGravity());
        frog.setGlowing(this.isGlowing());
        frog.setEntityInvulnerable(this.getIsInvulnerable());
        if (this.hasCustomName()) {
            frog.setCustomNameTag(this.getCustomNameTag());
            frog.setAlwaysRenderNameTag(this.getAlwaysRenderNameTag());
        }
        frog.enablePersistence();
        if (this.world.spawnEntity((Entity)frog)) {
            this.playSound(WildSounds.TADPOLE_GROW_UP, 0.15f, 1.0f);
            this.setDead();
        }
    }

    @Override
    public boolean processInteract(EntityPlayer player, EnumHand hand) {
        ItemStack held = player.getHeldItem(hand);
        if (held.getItem() == Items.SLIME_BALL && !WildAgeLock.isLocked((EntityLivingBase)this)) {
            if (!this.world.isRemote) {
                if (!player.capabilities.isCreativeMode) {
                    held.shrink(1);
                }
                this.setAge(this.age + 20 * (int)((float)(24000 - this.age) / 20.0f * 0.1f));
                ((WorldServer)this.world).spawnParticle(EnumParticleTypes.VILLAGER_HAPPY, this.posX, this.posY + 0.5, this.posZ, 1, 0.2, 0.1, 0.2, 0.0, new int[0]);
            }
            return true;
        }
        return super.processInteract(player, hand);
    }

    @Override
    protected ItemStack getBucketStack() {
        return new ItemStack(WildItems.TADPOLE_BUCKET);
    }

    @Override
    protected SoundEvent getBucketPickupSound() {
        return WildSounds.BUCKET_FILL_TADPOLE;
    }

    @Override
    protected void writeToBucket(ItemStack bucket) {
        super.writeToBucket(bucket);
        NBTTagCompound data = bucket.getOrCreateSubCompound("EntityTag");
        data.setInteger("Age", this.age);
        data.setBoolean("AgeLocked", WildAgeLock.isLocked((EntityLivingBase)this));
    }

    @Override
    public void readFromBucket(ItemStack bucket) {
        super.readFromBucket(bucket);
        if (bucket.hasTagCompound()) {
            NBTTagCompound data = bucket.getTagCompound().getCompoundTag("EntityTag");
            this.setAge(data.getInteger("Age"));
            WildAgeLock.applyState((EntityLivingBase)this, data.getBoolean("AgeLocked"), 0);
        }
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound data) {
        super.writeEntityToNBT(data);
        data.setInteger("Age", this.age);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound data) {
        super.readEntityFromNBT(data);
        this.setAge(data.getInteger("Age"));
    }

    protected ResourceLocation getLootTable() {
        return WildLootTables.TADPOLE;
    }

    @Override
    protected SoundEvent getFlopSound() {
        return WildSounds.TADPOLE_FLOP;
    }

    protected SoundEvent getDeathSound() {
        return WildSounds.TADPOLE_DEATH;
    }

    protected SoundEvent getHurtSound(DamageSource source) {
        return WildSounds.TADPOLE_HURT;
    }
}

