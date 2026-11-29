/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityAgeable
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAIFollowParent
 *  net.minecraft.entity.ai.EntityAILookIdle
 *  net.minecraft.entity.ai.EntityAIMate
 *  net.minecraft.entity.ai.EntityAIPanic
 *  net.minecraft.entity.ai.EntityAISwimming
 *  net.minecraft.entity.ai.EntityAITempt
 *  net.minecraft.entity.ai.EntityAIWanderAvoidWater
 *  net.minecraft.entity.ai.EntityAIWatchClosest
 *  net.minecraft.entity.passive.AbstractHorse
 *  net.minecraft.entity.passive.EntityAnimal
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.IInventory
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.World
 */
package com.canoestudio.retrofuturetrailsandtales.common.entity;

import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIFollowParent;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWanderAvoidWater;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.passive.AbstractHorse;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import com.canoestudio.retrofuturetrailsandtales.TrailsVibrations;
import com.canoestudio.retrofuturetrailsandtales.TrailsSounds;

public final class EntityCamel
extends AbstractHorse {
    private static final DataParameter<Integer> POSE = EntityDataManager.createKey(EntityCamel.class, (DataSerializer)DataSerializers.VARINT);
    private static final DataParameter<Boolean> DASHING = EntityDataManager.createKey(EntityCamel.class, (DataSerializer)DataSerializers.BOOLEAN);
    private static final DataParameter<Integer> DASH_END = EntityDataManager.createKey(EntityCamel.class, (DataSerializer)DataSerializers.VARINT);
    public static final int SIT_TICKS = 40;
    public static final int STAND_TICKS = 52;
    private static final int DASH_COOLDOWN = 55;
    private static final float ADULT_HEIGHT = 2.375f;
    private static final float SIT_DROP = 1.43f;
    public static final ResourceLocation LOOT = new ResourceLocation("retrofuturetrailsandtales", "entities/camel");
    private PoseAnimation poseAnimation = PoseAnimation.NONE;
    private int poseAnimationStart;
    private int predictedDashEnd;
    private int dashAnimationStart;
    private int idleAnimationStart;
    private int idleAnimationDelay;
    private int nextRestAttempt = 400;
    private float queuedDash;
    private float stride;
    private float strideAmount;
    private float previousStrideAmount;

    public EntityCamel(World world) {
        super(world);
        this.setHorseTamed(true);
        this.setScaleForAge(false);
        this.stepHeight = 1.5f;
    }

    protected void entityInit() {
        super.entityInit();
        this.dataManager.register(POSE, 0);
        this.dataManager.register(DASHING, false);
        this.dataManager.register(DASH_END, 0);
    }

    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(32.0);
        this.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.09);
        this.getEntityAttribute(JUMP_STRENGTH).setBaseValue(0.42);
    }

    protected void initEntityAI() {
        this.tasks.addTask(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.tasks.addTask(1, (EntityAIBase)new EntityAIPanic((EntityCreature)this, 2.0));
        this.tasks.addTask(2, (EntityAIBase)new EntityAIMate((EntityAnimal)this, 1.0, EntityCamel.class));
        this.tasks.addTask(3, (EntityAIBase)new EntityAITempt((EntityCreature)this, 2.5, Item.getItemFromBlock((Block)Blocks.CACTUS), false));
        this.tasks.addTask(4, (EntityAIBase)new EntityAIFollowParent((EntityAnimal)this, 2.5));
        this.tasks.addTask(5, (EntityAIBase)new EntityAIWanderAvoidWater((EntityCreature)this, 2.0));
        this.tasks.addTask(6, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityPlayer.class, 6.0f));
        this.tasks.addTask(7, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
    }

    public boolean getCanSpawnHere() {
        return this.world.getBlockState(new BlockPos((Entity)this).down()).getBlock() == Blocks.SAND && this.world.getLight(new BlockPos((Entity)this)) > 8;
    }

    public boolean canBeSaddled() {
        return !this.isChild();
    }

    public boolean canEatGrass() {
        return false;
    }

    public boolean isBreedingItem(ItemStack stack) {
        return stack.getItem() == Item.getItemFromBlock((Block)Blocks.CACTUS);
    }

    public boolean canMateWith(EntityAnimal mate) {
        return mate instanceof EntityCamel && mate != this && this.isInLove() && mate.isInLove() && !this.isBeingRidden() && !mate.isBeingRidden();
    }

    public EntityAgeable createChild(EntityAgeable mate) {
        return new EntityCamel(this.world);
    }

    public boolean processInteract(EntityPlayer player, EnumHand hand) {
        ItemStack held = player.getHeldItem(hand);
        if (player.isSneaking() && !this.isChild()) {
            this.openGUI(player);
            return true;
        }
        if (this.isBreedingItem(held)) {
            boolean breed;
            boolean heal = this.getHealth() < this.getMaxHealth();
            boolean bl = breed = !this.isChild() && this.getGrowingAge() == 0 && !this.isInLove();
            if (!(heal || breed || this.isChild())) {
                return false;
            }
            if (!this.world.isRemote) {
                if (heal) {
                    this.heal(2.0f);
                }
                if (breed) {
                    this.setInLove(player);
                }
                if (this.isChild()) {
                    this.ageUp((int)((float)(-this.getGrowingAge()) * 0.005f), true);
                }
                this.playSound(TrailsSounds.CAMEL_EAT, 1.0f, this.getSoundPitch());
                TrailsVibrations.emit(this.world, TrailsVibrations.Event.EAT, this.getPosition(), (Entity)this, null);
                if (!player.capabilities.isCreativeMode) {
                    held.shrink(1);
                }
            }
            return true;
        }
        if (!this.isChild() && !this.isHorseSaddled() && held.getItem() == Items.SADDLE) {
            if (!this.world.isRemote) {
                ItemStack saddle = held.copy();
                saddle.setCount(1);
                this.horseChest.setInventorySlotContents(0, saddle);
                if (!player.capabilities.isCreativeMode) {
                    held.shrink(1);
                }
            }
            return true;
        }
        if (!this.canFitPassenger()) {
            return false;
        }
        if (!this.world.isRemote) {
            player.startRiding((Entity)this);
        }
        return true;
    }

    public void onInventoryChanged(IInventory inventory) {
        boolean saddled = this.isHorseSaddled();
        this.updateHorseSlots();
        if (!this.world.isRemote && !saddled && this.isHorseSaddled()) {
            this.playSound(TrailsSounds.CAMEL_SADDLE, 1.0f, 1.0f);
        }
    }

    private boolean canFitPassenger() {
        return !this.isChild() && this.getPassengers().size() < 2 && !this.isInWater();
    }

    protected boolean canFitPassenger(Entity passenger) {
        return this.canFitPassenger();
    }

    public boolean isSitting() {
        return ((Integer)this.dataManager.get(POSE) & 1) != 0;
    }

    public int getPoseTicks() {
        int pose = (Integer)this.dataManager.get(POSE);
        return pose == 0 ? 52 : Math.max(0, this.poseElapsed(pose));
    }

    private int poseElapsed(int pose) {
        int elapsed = (int)this.world.getTotalWorldTime() - (pose >>> 1) & Integer.MAX_VALUE;
        return elapsed > 0x3FFFFFFF ? elapsed + Integer.MIN_VALUE : elapsed;
    }

    private void updatePoseAnimation() {
        int pose = (Integer)this.dataManager.get(POSE);
        PoseAnimation next = PoseAnimation.NONE;
        if (pose != 0) {
            int elapsed = this.poseElapsed(pose);
            if ((pose & 1) != 0) {
                if (elapsed >= 0) {
                    next = elapsed < 40 ? PoseAnimation.SIT_DOWN : PoseAnimation.SITTING;
                }
            } else if (elapsed < 0) {
                next = PoseAnimation.SITTING;
            } else if (elapsed < 52) {
                next = PoseAnimation.STAND_UP;
            }
        }
        if (this.poseAnimation != next) {
            this.poseAnimation = next;
            this.poseAnimationStart = this.ticksExisted;
        }
    }

    public PoseAnimation getPoseAnimation() {
        return this.poseAnimation;
    }

    public float getPoseAnimationTicks(float age) {
        return age - (float)this.poseAnimationStart;
    }

    private boolean isChangingPose() {
        return this.getPoseTicks() < (this.isSitting() ? 40 : 52);
    }

    private boolean refusesMovement() {
        return this.isSitting() || this.isChangingPose();
    }

    private void changePose(boolean sit, boolean instantly) {
        if (sit == this.isSitting() && !instantly) {
            return;
        }
        int tick = (int)this.world.getTotalWorldTime();
        this.dataManager.set(POSE, (instantly && !sit ? 0 : tick << 1 | (sit ? 1 : 0)));
        this.setScaleForAge(this.isChild());
        if (sit) {
            this.getNavigator().clearPath();
        }
        if (!this.world.isRemote) {
            TrailsVibrations.emit(this.world, TrailsVibrations.Event.ENTITY_ACTION, this.getPosition(), (Entity)this, null);
        }
        if (!instantly) {
            this.playSound(sit ? TrailsSounds.CAMEL_SIT : TrailsSounds.CAMEL_STAND, 1.0f, 1.0f);
        }
    }

    private boolean canStand() {
        return this.world.getCollisionBoxes((Entity)this, this.getEntityBoundingBox().expand(0.0, (double)(this.standingHeight() - this.height), 0.0)).isEmpty();
    }

    public void onLivingUpdate() {
        if (this.world.isRemote) {
            if (this.idleAnimationDelay-- <= 0) {
                this.idleAnimationStart = this.ticksExisted;
                this.idleAnimationDelay = 80 + this.rand.nextInt(40);
            }
        } else {
            Entity controller = this.getControllingPassenger();
            if (this.isSitting() && this.isInWater()) {
                this.changePose(false, true);
            } else if (this.isSitting() && !this.isChangingPose() && this.canStand() && (controller instanceof EntityLivingBase && ((EntityLivingBase)controller).moveForward > 0.0f || this.getLeashed() || !this.getNavigator().noPath())) {
                this.changePose(false, false);
            } else if (!(this.isChangingPose() || !this.onGround || this.isInWater() || this.getLeashed() || this.isBeingRidden() || this.isSitting() && !this.canStand() || !this.getNavigator().noPath() || this.ticksExisted < this.nextRestAttempt)) {
                this.changePose(!this.isSitting(), false);
                this.nextRestAttempt = this.ticksExisted + 400 + this.rand.nextInt(400);
            }
            int cooldown = this.getDashCooldown();
            if (this.isDashing() && cooldown < 50 && (this.onGround || this.isInWater() || this.isRiding())) {
                this.dataManager.set(DASHING, false);
            }
            if (cooldown == 0 && (Integer)this.dataManager.get(DASH_END) != 0) {
                this.dataManager.set(DASH_END, 0);
                this.playSound(TrailsSounds.CAMEL_DASH_READY, 1.0f, 1.0f);
            }
        }
        super.onLivingUpdate();
        if (this.world.isRemote) {
            this.updatePoseAnimation();
            double deltaX = this.posX - this.prevPosX;
            double deltaZ = this.posZ - this.prevPosZ;
            float speed = !this.isSitting() && !this.isDashing() ? Math.min(1.0f, MathHelper.sqrt((double)(deltaX * deltaX + deltaZ * deltaZ)) * 6.0f) : 0.0f;
            this.previousStrideAmount = this.strideAmount;
            this.strideAmount += (speed - this.strideAmount) * 0.2f;
            this.stride += this.strideAmount;
        }
    }

    public boolean attackEntityFrom(DamageSource source, float amount) {
        if (!super.attackEntityFrom(source, amount)) {
            return false;
        }
        if (!this.world.isRemote && this.isSitting() && this.canStand()) {
            this.changePose(false, true);
        }
        return true;
    }

    protected boolean isMovementBlocked() {
        return this.refusesMovement() || super.isMovementBlocked();
    }

    public boolean canBeSteered() {
        return !this.refusesMovement() && this.getControllingPassenger() instanceof EntityPlayer;
    }

    public boolean canJump() {
        return !this.refusesMovement() && this.isHorseSaddled();
    }

    public void setJumpPower(int strength) {
        if (strength > 0 && this.world.isRemote && this.canPassengerSteer() && this.canStartDash()) {
            this.queuedDash = EntityCamel.dashPower(strength);
        }
    }

    public void handleStartJump(int strength) {
        if (!this.world.isRemote && this.canStartDash()) {
            this.dataManager.set(DASH_END, ((int)this.world.getTotalWorldTime() + 55));
            this.dataManager.set(DASHING, true);
            this.playSound(TrailsSounds.CAMEL_DASH, 1.0f, 1.0f);
            TrailsVibrations.emit(this.world, TrailsVibrations.Event.ENTITY_ACTION, this.getPosition(), (Entity)this, null);
        }
    }

    private boolean canStartDash() {
        return this.canJump() && this.onGround && this.getDashCooldown() == 0;
    }

    private static float dashPower(int strength) {
        return strength >= 90 ? 1.0f : 0.4f + 0.4f * (float)Math.max(0, strength) / 90.0f;
    }

    public void travel(float strafe, float vertical, float forward) {
        float power = this.queuedDash;
        this.queuedDash = 0.0f;
        if (this.refusesMovement() && this.onGround) {
            this.motionZ = 0.0;
            this.motionX = 0.0;
            super.travel(0.0f, vertical, 0.0f);
            return;
        }
        Entity controller = this.getControllingPassenger();
        if (power > 0.0f && this.world.isRemote && this.canPassengerSteer() && controller instanceof EntityPlayer && this.isHorseSaddled() && this.onGround) {
            float yaw = controller.rotationYaw * ((float)Math.PI / 180);
            double momentum = (double)(power * 22.2222f) * this.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).getAttributeValue();
            this.motionX -= (double)MathHelper.sin((float)yaw) * momentum;
            this.motionY += (double)(1.4285f * power) * this.getHorseJumpStrength();
            this.motionZ += (double)MathHelper.cos((float)yaw) * momentum;
            this.isAirBorne = true;
            this.predictedDashEnd = (int)this.world.getTotalWorldTime() + 55;
        }
        super.travel(strafe, vertical, forward);
    }

    public void setAIMoveSpeed(float speed) {
        Entity controller = this.getControllingPassenger();
        super.setAIMoveSpeed(controller instanceof EntityPlayer && this.isHorseSaddled() && this.getDashCooldown() == 0 && controller.isSprinting() ? speed + 0.1f : speed);
    }

    public void updatePassenger(Entity passenger) {
        double offset;
        if (!this.isPassenger(passenger)) {
            return;
        }
        boolean front = this.getPassengers().get(0) == passenger;
        double d = offset = front ? 0.5 : -0.7;
        if (this.getPassengers().size() > 1 && passenger instanceof EntityAnimal) {
            offset += 0.2;
        }
        float yaw = this.rotationYaw * ((float)Math.PI / 180);
        passenger.setPosition(this.posX - (double)MathHelper.sin((float)yaw) * offset, this.posY + this.passengerHeight(front) + passenger.getYOffset(), this.posZ + (double)MathHelper.cos((float)yaw) * offset);
    }

    private double passengerHeight(boolean front) {
        float flex;
        int duration;
        double standing = (double)this.standingHeight() - 0.375;
        boolean sitting = this.isSitting();
        int elapsed = this.getPoseTicks();
        int n = duration = sitting ? 40 : 52;
        flex = front ? 0.6F : 0.35F;
        float f = sitting ? (front ? 0.5F : 0.1F) : flex;
        int halfway = sitting ? 28 : (front ? 24 : 32);
        double floor = standing - 1.2299999475479126;
        double middle = standing - 1.2299999475479126 * (double)flex;
        if (elapsed >= duration) {
            return sitting ? floor : standing;
        }
        double start = sitting ? standing : floor;
        double end = sitting ? floor : standing;
        return elapsed < halfway ? start + (middle - start) * (double)elapsed / (double)halfway : middle + (end - middle) * (double)(elapsed - halfway) / (double)(duration - halfway);
    }

    private float standingHeight() {
        return this.isChild() ? 1.4f : 2.375f;
    }

    public void setScaleForAge(boolean child) {
        float standing = child ? 1.4f : 2.375f;
        this.setSize(child ? 0.95f : 1.7f, this.isSitting() ? (child ? 0.425f : standing - 1.43f) : standing);
    }

    public float getEyeHeight() {
        return this.isSitting() ? (this.isChild() ? 0.41f : 0.845f) : (this.isChild() ? 1.38f : 2.275f);
    }

    public void notifyDataManagerChange(DataParameter<?> key) {
        super.notifyDataManagerChange(key);
        if (POSE.equals(key)) {
            this.setScaleForAge(this.isChild());
        }
        if (DASHING.equals(key) && this.isDashing()) {
            this.dashAnimationStart = this.ticksExisted;
        }
        if (DASH_END.equals(key)) {
            this.predictedDashEnd = 0;
        }
    }

    public boolean isDashing() {
        return (Boolean)this.dataManager.get(DASHING);
    }

    public int dashAnimationStart() {
        return this.dashAnimationStart;
    }

    public int idleAnimationStart() {
        return this.idleAnimationStart;
    }

    public int getDashCooldown() {
        int tick = (int)this.world.getTotalWorldTime();
        int end = (Integer)this.dataManager.get(DASH_END);
        int actual = end == 0 ? 0 : end - tick;
        int predicted = this.predictedDashEnd == 0 ? 0 : this.predictedDashEnd - tick;
        return MathHelper.clamp((int)Math.max(actual, predicted), (int)0, (int)55);
    }

    public float getStride(float partial) {
        return (this.stride - this.strideAmount * (1.0f - partial)) * (this.isChild() ? 3.0f : 1.0f);
    }

    public float getStrideAmount(float partial) {
        return this.previousStrideAmount + (this.strideAmount - this.previousStrideAmount) * partial;
    }

    protected SoundEvent getAmbientSound() {
        return TrailsSounds.CAMEL_AMBIENT;
    }

    protected SoundEvent getHurtSound(DamageSource source) {
        return TrailsSounds.CAMEL_HURT;
    }

    protected SoundEvent getDeathSound() {
        return TrailsSounds.CAMEL_DEATH;
    }

    protected void playStepSound(BlockPos pos, Block block) {
        this.playSound(block == Blocks.SAND || block == Blocks.CONCRETE_POWDER ? TrailsSounds.CAMEL_STEP_SAND : TrailsSounds.CAMEL_STEP, 1.0f, 1.0f);
    }

    @Nullable
    protected ResourceLocation getLootTable() {
        return LOOT;
    }

    public void writeEntityToNBT(NBTTagCompound tag) {
        super.writeEntityToNBT(tag);
        tag.setInteger("CamelPose", ((Integer)this.dataManager.get(POSE)).intValue());
    }

    public void readEntityFromNBT(NBTTagCompound tag) {
        super.readEntityFromNBT(tag);
        this.setHorseTamed(true);
        this.dataManager.set(POSE, tag.getInteger("CamelPose"));
        this.setScaleForAge(this.isChild());
    }

    public static enum PoseAnimation {
        NONE,
        SIT_DOWN,
        SITTING,
        STAND_UP;

    }
}

