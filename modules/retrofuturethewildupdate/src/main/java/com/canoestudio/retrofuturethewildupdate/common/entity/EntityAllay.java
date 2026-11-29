/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.enchantment.EnchantmentHelper
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.MoverType
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAISwimming
 *  net.minecraft.entity.ai.EntityFlyHelper
 *  net.minecraft.entity.ai.EntityMoveHelper$Action
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.passive.EntityFlying
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.pathfinding.FlyingNodeProcessor
 *  net.minecraft.pathfinding.PathFinder
 *  net.minecraft.pathfinding.PathNavigate
 *  net.minecraft.pathfinding.PathNavigateFlying
 *  net.minecraft.pathfinding.PathNodeType
 *  net.minecraft.pathfinding.PathPoint
 *  net.minecraft.potion.PotionUtils
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EntitySelectors
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.GameType
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.event.ForgeEventFactory
 *  net.minecraftforge.items.ItemHandlerHelper
 */
package com.canoestudio.retrofuturethewildupdate.common.entity;

import java.util.List;
import java.util.Objects;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityFlyHelper;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.passive.EntityFlying;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.FlyingNodeProcessor;
import net.minecraft.pathfinding.PathFinder;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.PathNavigateFlying;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.potion.PotionUtils;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.GameType;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.items.ItemHandlerHelper;
import com.canoestudio.retrofuturethewildupdate.WildAllayJukeboxes;
import com.canoestudio.retrofuturethewildupdate.WildAdvancements;
import com.canoestudio.retrofuturethewildupdate.WildItems;
import com.canoestudio.retrofuturethewildupdate.WildSounds;
import com.canoestudio.retrofuturethewildupdate.common.vibration.WildVibrations;
import com.canoestudio.retrofuturethewildupdate.common.vibration.SculkVibrationQueue;

public class EntityAllay
extends EntityLiving
implements EntityFlying,
WildVibrations.Receiver {
    private static final DataParameter<Boolean> DANCING = EntityDataManager.createKey(EntityAllay.class, (DataSerializer)DataSerializers.BOOLEAN);
    private static final DataParameter<Boolean> CAN_DUPLICATE = EntityDataManager.createKey(EntityAllay.class, (DataSerializer)DataSerializers.BOOLEAN);
    private static final String LIKED_PLAYER_TAG = "LikedPlayer";
    private static final String NOTE_BLOCK_TAG = "NoteBlock";
    private static final String NOTE_BLOCK_DIMENSION_TAG = "NoteBlockDimension";
    private static final String NOTE_BLOCK_TICKS_TAG = "NoteBlockTicks";
    private static final String DUPLICATE_COOLDOWN_TAG = "DuplicateCooldown";
    private static final String COLLECTED_ITEMS_TAG = "CollectedItems";
    private static final String PICKUP_COOLDOWN_TAG = "PickupCooldown";
    private static final String VIBRATIONS_TAG = "Vibrations";
    private static final float[] THROW_PITCHES = new float[]{0.5625f, 0.625f, 0.75f, 0.9375f, 1.0f, 1.0f, 1.125f, 1.25f, 1.5f, 1.875f, 2.0f, 2.25f, 2.5f, 3.0f, 3.75f, 4.0f};
    private final SculkVibrationQueue vibrations = new SculkVibrationQueue();
    private ItemStack collectedItems = ItemStack.EMPTY;
    private int duplicateCooldown;
    private int noteBlockDimension;
    private int noteBlockTicks;
    private int pickupCooldown;
    private int panicTicks;
    private int nextHurtScan;
    private boolean hurtByPanicSource;
    private double leashAngularMomentum;
    private int nextItemScan;
    private int nextLookTick;
    private int idleUntil;
    private int nextNavigationRepathTick;
    private int deliveryUntil;
    private boolean followingRecipient;
    private float holdingItemAnimation;
    private float previousHoldingItemAnimation;
    private float dancingAnimationTicks;
    private float spinningAnimationTicks;
    private float previousSpinningAnimationTicks;
    @Nullable
    private UUID likedPlayer;
    @Nullable
    private BlockPos deliveryPosition;
    @Nullable
    private EntityPlayer deliveryPlayer;
    @Nullable
    private BlockPos receiverPosition;
    @Nullable
    private BlockPos noteBlockPos;
    @Nullable
    private BlockPos jukeboxPos;
    @Nullable
    private BlockPos navigationPositionTarget;
    @Nullable
    private Entity navigationEntityTarget;
    @Nullable
    private EntityItem itemTarget;
    @Nullable
    private EntityLivingBase lookTarget;

    public EntityAllay(World world) {
        super(world);
        this.moveHelper = new EntityFlyHelper(this){

            public void onUpdateMoveHelper() {
                this.entity.setNoGravity(true);
                if (this.action != EntityMoveHelper.Action.MOVE_TO) {
                    this.entity.setMoveVertical(0.0f);
                    this.entity.setMoveForward(0.0f);
                    return;
                }
                this.action = EntityMoveHelper.Action.WAIT;
                double dx = this.posX - this.entity.posX;
                double dy = this.posY - this.entity.posY;
                double dz = this.posZ - this.entity.posZ;
                if (dx * dx + dy * dy + dz * dz < 2.500000277905201E-7) {
                    this.entity.setMoveVertical(0.0f);
                    this.entity.setMoveForward(0.0f);
                    return;
                }
                float yaw = (float)(MathHelper.atan2((double)dz, (double)dx) * 57.2957763671875) - 90.0f;
                this.entity.rotationYaw = this.limitAngle(this.entity.rotationYaw, yaw, 90.0f);
                float movementSpeed = (float)(this.speed * this.entity.getEntityAttribute(this.entity.onGround ? SharedMonsterAttributes.MOVEMENT_SPEED : SharedMonsterAttributes.FLYING_SPEED).getAttributeValue());
                this.entity.setAIMoveSpeed(movementSpeed);
                double horizontalDistance = Math.sqrt(dx * dx + dz * dz);
                if (Math.abs(dy) > 1.0E-5 || horizontalDistance > 1.0E-5) {
                    float pitch = (float)(-(MathHelper.atan2((double)dy, (double)horizontalDistance) * 57.2957763671875));
                    this.entity.rotationPitch = this.limitAngle(this.entity.rotationPitch, pitch, 20.0f);
                    this.entity.setMoveVertical(dy > 0.0 ? movementSpeed : -movementSpeed);
                }
            }
        };
        this.setNoGravity(true);
        this.nextItemScan = this.rand.nextInt(20) + 1;
        this.nextHurtScan = this.rand.nextInt(20) + 1;
        this.nextLookTick = 30 + this.rand.nextInt(31);
        this.setSize(0.35f, 0.6f);
        this.setDropChance(EntityEquipmentSlot.MAINHAND, 1.0f);
    }

    protected void entityInit() {
        super.entityInit();
        this.dataManager.register(DANCING, false);
        this.dataManager.register(CAN_DUPLICATE, true);
    }

    protected void initEntityAI() {
        this.tasks.addTask(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
    }

    protected PathNavigate createNavigator(World world) {
        PathNavigateFlying navigator = new PathNavigateFlying(this, world){

            protected PathFinder getPathFinder() {
                this.nodeProcessor = new AllayFlyingNodeProcessor();
                return new PathFinder(this.nodeProcessor);
            }

            protected void pathFollow() {
                boolean atWaypoint;
                Vec3d position = this.getEntityPosition();
                int index = this.currentPath.getCurrentPathIndex();
                PathPoint node = this.currentPath.getPathPointFromIndex(index);
                Vec3d waypoint = this.currentPath.getVectorFromIndex((Entity)this.entity, index);
                float horizontalReach = 0.75f - this.entity.width * 0.5f;
                Vec3d offset = waypoint.subtract(position);
                boolean bl = atWaypoint = Math.abs(offset.x) < (double)horizontalReach && Math.abs(offset.y) < 1.0 && Math.abs(offset.z) < (double)horizontalReach;
                if (atWaypoint || this.canAdvance(node, index, position, waypoint, offset)) {
                    this.currentPath.incrementPathIndex();
                }
                this.checkForStuck(position);
            }

            private boolean canAdvance(PathPoint node, int index, Vec3d position, Vec3d waypoint, Vec3d offset) {
                double distance = offset.lengthSquared();
                if (index + 1 >= this.currentPath.getCurrentPathLength() || distance >= 4.0 || node.nodeType == PathNodeType.DANGER_FIRE || node.nodeType == PathNodeType.DANGER_OTHER || node.nodeType == PathNodeType.DANGER_CACTUS) {
                    return false;
                }
                if (this.world.rayTraceBlocks(position, waypoint.add(0.0, (double)this.entity.height * 0.5, 0.0), true, false, false) == null) {
                    return true;
                }
                Vec3d next = this.currentPath.getVectorFromIndex((Entity)this.entity, index + 1).subtract(position);
                return (next.lengthSquared() < distance || distance < 0.5) && next.dotProduct(offset) < 0.0;
            }
        };
        navigator.setCanOpenDoors(false);
        navigator.setCanEnterDoors(true);
        navigator.setCanFloat(true);
        return navigator;
    }

    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getAttributeMap().registerAttribute(SharedMonsterAttributes.FLYING_SPEED);
        this.getAttributeMap().registerAttribute(SharedMonsterAttributes.ATTACK_DAMAGE).setBaseValue(2.0);
        this.getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(20.0);
        this.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.1);
        this.getEntityAttribute(SharedMonsterAttributes.FLYING_SPEED).setBaseValue(0.1);
        this.getEntityAttribute(SharedMonsterAttributes.FOLLOW_RANGE).setBaseValue(48.0);
    }

    public void travel(float strafe, float vertical, float forward) {
        if (this.isServerWorld() || this.canPassengerSteer()) {
            boolean inFluid;
            boolean bl = inFluid = this.isInWater() || this.isInLava();
            float drag = this.isInLava() ? 0.5f : (this.isInWater() ? 0.8f : 0.91f);
            this.moveRelative(strafe, vertical, forward, inFluid ? 0.02f : this.getAIMoveSpeed());
            this.move(MoverType.SELF, this.motionX, this.motionY, this.motionZ);
            this.motionX *= (double)drag;
            this.motionY *= (double)drag;
            this.motionZ *= (double)drag;
        }
        this.prevLimbSwingAmount = this.limbSwingAmount;
        double dx = this.posX - this.prevPosX;
        double dy = this.posY - this.prevPosY;
        double dz = this.posZ - this.prevPosZ;
        float swing = Math.min(1.0f, MathHelper.sqrt((double)(dx * dx + dy * dy + dz * dz)) * 4.0f);
        this.limbSwingAmount += (swing - this.limbSwingAmount) * 0.4f;
        this.limbSwing += this.limbSwingAmount;
    }

    public void onLivingUpdate() {
        SculkVibrationQueue.Signal signal;
        if (!this.world.isRemote && this.pickupCooldown > 0) {
            --this.pickupCooldown;
        }
        super.onLivingUpdate();
        this.previousHoldingItemAnimation = this.holdingItemAnimation;
        this.holdingItemAnimation = MathHelper.clamp((float)(this.holdingItemAnimation + (this.hasCarriedItem() ? 0.2f : -0.2f)), (float)0.0f, (float)1.0f);
        if (this.world.isRemote) {
            this.updateClientAnimationState();
            return;
        }
        if (this.ticksExisted % 10 == 0 && this.isEntityAlive() && this.getHealth() < this.getMaxHealth()) {
            this.heal(1.0f);
        }
        if (this.duplicateCooldown > 0 && --this.duplicateCooldown == 0) {
            this.dataManager.set(CAN_DUPLICATE, true);
        }
        if (this.noteBlockTicks > 0) {
            --this.noteBlockTicks;
        }
        if (this.ticksExisted % 20 == 0) {
            this.updateDanceState();
        }
        if (!this.isEntityAlive()) {
            return;
        }
        if (!this.isAIDisabled()) {
            this.collectNearbyItems();
            this.trackReceiver();
        }
        if ((signal = this.vibrations.tick((WorldServer)this.world, this.vibrationPosition())) != null) {
            this.hearNoteBlock(new BlockPos(signal.origin));
        }
    }

    protected void updateAITasks() {
        boolean startedDelivery;
        BlockPos recipient;
        EntityPlayer owner;
        if (!this.isEntityAlive()) {
            return;
        }
        if (this.noteBlockPos != null && !this.hasValidNoteBlock()) {
            this.noteBlockPos = null;
            this.noteBlockTicks = 0;
        }
        this.updateItemTarget();
        if (this.updatePanic()) {
            return;
        }
        owner = this.noteBlockPos == null ? this.getLikedPlayer() : null;
        recipient = this.noteBlockPos == null
                ? (owner == null ? null : owner.getPosition())
                : this.noteBlockPos.up();
        Vec3d aim = recipient == null ? null : (owner == null ? WildVibrations.center(recipient) : owner.getPositionEyes(1.0f));
        boolean pursuingItem = this.itemTarget != null && this.pickupCooldown == 0 && this.getDistanceSq((Entity)this.itemTarget) < 1024.0 && this.world.getWorldBorder().contains(this.itemTarget.getPosition());
        boolean canDeliver = aim != null && !this.collectedItems.isEmpty();
        boolean bl = startedDelivery = canDeliver && this.deliveryUntil == 0;
        if (startedDelivery) {
            this.stopNavigation();
            this.followingRecipient = false;
            this.deliveryUntil = this.ticksExisted + 20;
            this.deliveryPosition = recipient;
            this.deliveryPlayer = owner;
        }
        if (!canDeliver || this.ticksExisted > this.deliveryUntil) {
            this.deliveryUntil = 0;
        } else if (this.vibrationLocation().squareDistanceTo(aim) < 9.0) {
            this.throwCollectedItem(aim);
        }
        if (!canDeliver && aim != null && this.getPositionVector().squareDistanceTo(aim) >= 256.0 && this.followRecipient(recipient, aim)) {
            return;
        }
        if (!startedDelivery && pursuingItem) {
            this.followingRecipient = false;
            this.getLookHelper().setLookPositionWithEntity((Entity)this.itemTarget, 45.0f, 90.0f);
            this.navigateToEntity((Entity)this.itemTarget, 1.75);
            return;
        }
        if (this.deliveryPosition != null && (startedDelivery || !this.getNavigator().noPath())) {
            this.updateDeliveryPath();
            return;
        }
        if (!canDeliver && aim != null && this.followingRecipient && this.followRecipient(recipient, aim)) {
            return;
        }
        if (this.navigationEntityTarget != null && !this.getNavigator().noPath()) {
            return;
        }
        this.followingRecipient = false;
        if (this.navigationEntityTarget != null || this.navigationPositionTarget != null) {
            this.stopNavigation();
        }
        this.updateIdle();
    }

    protected float getSoundVolume() {
        return 0.4f;
    }

    protected void playStepSound(BlockPos pos, Block block) {
    }

    protected void updateFallState(double y, boolean grounded, IBlockState state, BlockPos pos) {
    }

    protected boolean canDespawn() {
        return false;
    }

    protected SoundEvent getAmbientSound() {
        return this.hasCarriedItem() ? WildSounds.ALLAY_AMBIENT_WITH_ITEM : WildSounds.ALLAY_AMBIENT_WITHOUT_ITEM;
    }

    protected SoundEvent getHurtSound(DamageSource source) {
        return WildSounds.ALLAY_HURT;
    }

    protected SoundEvent getDeathSound() {
        return WildSounds.ALLAY_DEATH;
    }

    public boolean attackEntityFrom(DamageSource source, float amount) {
        if (this.isLikedPlayer(source.getTrueSource())) {
            return false;
        }
        return super.attackEntityFrom(source, amount);
    }

    protected void updateLeashedState() {
        super.updateLeashedState();
        Entity holder = this.getLeashHolder();
        if (!this.getLeashed() || holder == null || holder.world != this.world) {
            this.leashAngularMomentum = 0.0;
            return;
        }
        double distance = this.getDistance(holder);
        if (distance > 12.0) {
            this.clearLeashed(true, this.world.getGameRules().getBoolean("doEntityDrops"));
            return;
        }
        if (distance > 6.0 - (double)holder.width - (double)this.width) {
            Vec3d attachment = new Vec3d(0.0, (double)this.height * 0.5, (double)this.width * 0.5).rotateYaw(-this.rotationYaw * ((float)Math.PI / 180));
            Vec3d offset = holder.getPositionVector().add(0.0, (double)holder.height * 0.5, 0.0).subtract(this.getPositionVector().add(attachment));
            double length = offset.length();
            if (length >= 6.0) {
                Vec3d force = offset.scale((length - 6.0) / length);
                this.leashAngularMomentum += 10.0 * (attachment.z * force.x - attachment.x * force.z);
                Vec3d velocity = new Vec3d(this.motionX, this.motionY, this.motionZ);
                if (velocity.dotProduct(force) >= 0.0) {
                    force = force.scale(0.3);
                }
                this.motionX += force.x * 0.8 + (holder.motionX - this.motionX) * 0.11;
                this.motionY += force.y * 0.2 + (holder.motionY - this.motionY) * 0.11;
                this.motionZ += force.z * 0.8 + (holder.motionZ - this.motionZ) * 0.11;
            }
        }
        this.rotationYaw -= (float)this.leashAngularMomentum;
        this.leashAngularMomentum *= this.onGround ? (double)(this.world.getBlockState((BlockPos)this.getPosition().down()).getBlock().slipperiness * 0.91f) : (this.isInWater() || this.isInLava() ? (double)0.8f : (double)0.91f);
    }

    public boolean isOnSameTeam(Entity other) {
        return this.isLikedPlayer(other) || super.isOnSameTeam(other);
    }

    private boolean isLikedPlayer(@Nullable Entity other) {
        return this.likedPlayer != null && other instanceof EntityPlayer && this.likedPlayer.equals(other.getUniqueID());
    }

    protected void dropEquipment(boolean recentlyHit, int lootingModifier) {
        ItemStack sample = this.getHeldItemMainhand();
        this.setCarriedItem(ItemStack.EMPTY);
        super.dropEquipment(recentlyHit, lootingModifier);
        if (!sample.isEmpty() && !EnchantmentHelper.hasVanishingCurse((ItemStack)sample)) {
            this.entityDropItem(sample, 0.0f);
        }
        if (!this.collectedItems.isEmpty()) {
            this.entityDropItem(this.collectedItems, 0.0f);
            this.collectedItems = ItemStack.EMPTY;
        }
    }

    public boolean canPickUpLoot() {
        return false;
    }

    public boolean processInteract(EntityPlayer player, EnumHand hand) {
        Item amethystShard;
        ItemStack held = player.getHeldItem(hand);
        Item item = amethystShard = WildItems.isAmethystEnabled() ? WildItems.effectiveItem(WildItems.AMETHYST_SHARD) : null;
        if (!held.isEmpty() && amethystShard != null && held.getItem() == amethystShard && this.isDancing() && ((Boolean)this.dataManager.get(CAN_DUPLICATE)).booleanValue()) {
            if (!this.world.isRemote) {
                this.duplicate(player, held);
            }
            return true;
        }
        ItemStack carried = this.getHeldItemMainhand();
        if (hand == EnumHand.MAIN_HAND && held.isEmpty() && !carried.isEmpty()) {
            if (!this.world.isRemote) {
                this.setCarriedItem(ItemStack.EMPTY);
                this.swingArm(EnumHand.MAIN_HAND);
                ItemHandlerHelper.giveItemToPlayer((EntityPlayer)player, (ItemStack)carried);
                if (!this.collectedItems.isEmpty() && this.spawnDelivery(this.collectedItems, this.getPositionVector(), 0.3, 0.3, 0.3, 0.3)) {
                    this.collectedItems = ItemStack.EMPTY;
                }
                this.playSound(WildSounds.ALLAY_ITEM_TAKEN, 2.0f, 1.0f);
                this.likedPlayer = null;
                this.itemTarget = null;
                this.deliveryUntil = 0;
                this.stopNavigation();
            }
            return true;
        }
        if (!held.isEmpty() && carried.isEmpty()) {
            if (!this.world.isRemote) {
                ItemStack given = held.copy();
                given.setCount(1);
                this.setCarriedItem(given);
                if (!player.capabilities.isCreativeMode) {
                    held.shrink(1);
                }
                this.likedPlayer = player.getUniqueID();
                this.itemTarget = null;
                this.stopNavigation();
                this.playSound(WildSounds.ALLAY_ITEM_GIVEN, 2.0f, 1.0f);
            }
            return true;
        }
        return false;
    }

    private boolean isMatchingSample(ItemStack stack) {
        ItemStack sample = this.getHeldItemMainhand();
        if (sample.isEmpty() || stack.isEmpty() || sample.getItem() != stack.getItem() || sample.getHasSubtypes() && sample.getMetadata() != stack.getMetadata()) {
            return false;
        }
        return sample.getItem() != Items.POTIONITEM && sample.getItem() != Items.SPLASH_POTION && sample.getItem() != Items.LINGERING_POTION && sample.getItem() != Items.TIPPED_ARROW || EntityAllay.samePotion(sample, stack);
    }

    public boolean isDancing() {
        return (Boolean)this.dataManager.get(DANCING);
    }

    public float getHoldingItemAnimation(float partialTicks) {
        return this.previousHoldingItemAnimation + (this.holdingItemAnimation - this.previousHoldingItemAnimation) * partialTicks;
    }

    public boolean isSpinning() {
        return this.dancingAnimationTicks % 55.0f < 15.0f;
    }

    public float getSpinningProgress(float partialTicks) {
        float progress = this.previousSpinningAnimationTicks + (this.spinningAnimationTicks - this.previousSpinningAnimationTicks) * partialTicks;
        return MathHelper.clamp((float)(progress / 15.0f), (float)0.0f, (float)1.0f);
    }

    private void updateClientAnimationState() {
        if (this.isDancing()) {
            this.dancingAnimationTicks += 1.0f;
            this.previousSpinningAnimationTicks = this.spinningAnimationTicks;
            this.spinningAnimationTicks = MathHelper.clamp((float)(this.spinningAnimationTicks + (this.isSpinning() ? 1.0f : -1.0f)), (float)0.0f, (float)15.0f);
        } else {
            this.dancingAnimationTicks = 0.0f;
            this.spinningAnimationTicks = 0.0f;
            this.previousSpinningAnimationTicks = 0.0f;
        }
    }

    private boolean hasValidNoteBlock() {
        return this.noteBlockPos != null && this.noteBlockTicks > 0 && this.isNearBoundNoteBlock() && this.world.getBlockState(this.noteBlockPos).getBlock() == Blocks.NOTEBLOCK;
    }

    private boolean isNearBoundNoteBlock() {
        BlockPos pos = this.getPosition();
        return this.noteBlockDimension == this.world.provider.getDimension() && Math.abs(pos.getX() - this.noteBlockPos.getX()) <= 1024 && Math.abs(pos.getY() - this.noteBlockPos.getY()) <= 1024 && Math.abs(pos.getZ() - this.noteBlockPos.getZ()) <= 1024;
    }

    private void hearNoteBlock(BlockPos position) {
        if (this.noteBlockPos == null || this.noteBlockDimension == this.world.provider.getDimension() && this.noteBlockPos.equals(position)) {
            this.noteBlockPos = position.toImmutable();
            this.noteBlockDimension = this.world.provider.getDimension();
            this.noteBlockTicks = 600;
        }
    }

    @Override
    public BlockPos vibrationPosition() {
        return new BlockPos(this.vibrationLocation());
    }

    @Override
    public Vec3d vibrationLocation() {
        return new Vec3d(this.posX, this.posY + (double)this.getEyeHeight(), this.posZ);
    }

    @Override
    public int vibrationRadius() {
        return 16;
    }

    @Override
    public boolean accepts(WildVibrations.Event event, int frequency, BlockPos origin, @Nullable Entity source) {
        return event == WildVibrations.Event.NOTE_BLOCK_PLAY && this.isEntityAlive() && !this.isAIDisabled() && this.vibrations.canReceive() && this.world.getWorldBorder().contains(origin) && (this.noteBlockPos == null || this.noteBlockPos.equals(origin) && this.isNearBoundNoteBlock());
    }

    @Override
    public void offer(WildVibrations.Event event, int frequency, Vec3d origin, @Nullable Entity source, float distance, long tick) {
        this.vibrations.offer(event, frequency, origin, source, distance, tick);
    }

    private void trackReceiver() {
        BlockPos pos = this.vibrationPosition();
        if (this.receiverPosition != null && this.receiverPosition.getX() >> 4 == pos.getX() >> 4 && this.receiverPosition.getZ() >> 4 == pos.getZ() >> 4) {
            return;
        }
        this.untrackReceiver();
        WildVibrations.track(this.world, this);
        this.receiverPosition = pos;
    }

    private void untrackReceiver() {
        if (this.receiverPosition != null) {
            WildVibrations.untrack(this.world, this, this.receiverPosition);
            this.receiverPosition = null;
        }
    }

    public void onAddedToWorld() {
        super.onAddedToWorld();
        if (!this.world.isRemote && !this.isAIDisabled()) {
            this.trackReceiver();
        }
    }

    public void onRemovedFromWorld() {
        this.untrackReceiver();
        super.onRemovedFromWorld();
    }

    public void setDead() {
        this.untrackReceiver();
        super.setDead();
    }

    public void setJukeboxPlaying(BlockPos position, boolean playing) {
        if (this.world.isRemote || this.isAIDisabled() || !this.isEntityAlive()) {
            return;
        }
        if (playing) {
            if (this.panicTicks == 0 && !this.isDancing()) {
                this.jukeboxPos = position.toImmutable();
                this.dataManager.set(DANCING, true);
            }
        } else if (position.equals(this.jukeboxPos)) {
            this.jukeboxPos = null;
            this.dataManager.set(DANCING, false);
        }
    }

    private void duplicate(EntityPlayer player, ItemStack shard) {
        EntityAllay copy = new EntityAllay(this.world);
        copy.setPosition(this.posX, this.posY, this.posZ);
        copy.enablePersistence();
        copy.setDuplicateCooldown(6000);
        if (!this.world.spawnEntity((Entity)copy)) {
            return;
        }
        this.setDuplicateCooldown(6000);
        if (!player.capabilities.isCreativeMode) {
            shard.shrink(1);
        }
        this.playSound(WildSounds.AMETHYST_BLOCK_CHIME, 2.0f, 1.0f);
        this.world.setEntityState((Entity)this, (byte)18);
    }

    private void setDuplicateCooldown(int ticks) {
        this.duplicateCooldown = Math.max(0, ticks);
        this.dataManager.set(CAN_DUPLICATE, this.duplicateCooldown == 0);
    }

    public void handleStatusUpdate(byte id) {
        if (id == 18) {
            for (int index = 0; index < 3; ++index) {
                double x = this.posX + (this.rand.nextDouble() - 0.5) * (double)this.width;
                double y = this.posY + this.rand.nextDouble() * (double)this.height;
                double z = this.posZ + (this.rand.nextDouble() - 0.5) * (double)this.width;
                this.world.spawnParticle(EnumParticleTypes.HEART, x, y, z, this.rand.nextGaussian() * 0.02, this.rand.nextGaussian() * 0.02, this.rand.nextGaussian() * 0.02, new int[0]);
            }
            return;
        }
        super.handleStatusUpdate(id);
    }

    private void updateDanceState() {
        if (this.jukeboxPos != null && (this.getDistanceSqToCenter(this.jukeboxPos) >= 100.0 || !WildAllayJukeboxes.isPlaying(this.world, this.jukeboxPos))) {
            this.jukeboxPos = null;
            this.dataManager.set(DANCING, false);
        }
    }

    private void updateItemTarget() {
        if (this.ticksExisted >= this.nextItemScan) {
            this.itemTarget = this.hasCarriedItem() && ForgeEventFactory.getMobGriefingEvent((World)this.world, (Entity)this) ? this.findMatchingItem() : null;
            this.nextItemScan = this.ticksExisted + 20;
        }
    }

    private void collectNearbyItems() {
        if (this.pickupCooldown > 0 || !this.hasCarriedItem() || !ForgeEventFactory.getMobGriefingEvent((World)this.world, (Entity)this)) {
            return;
        }
        List<EntityItem> nearby = this.world.getEntitiesWithinAABB(EntityItem.class,
                this.getEntityBoundingBox().grow(1.0D),
                item -> !item.cannotPickup() && this.canCollect(item));
        for (EntityItem item2 : nearby) {
            this.collect(item2);
        }
    }

    @Nullable
    private EntityItem findMatchingItem() {
        List<EntityItem> items = this.world.getEntitiesWithinAABB(EntityItem.class,
                this.getEntityBoundingBox().grow(32.0D, 16.0D, 32.0D),
                this::canCollect);
        EntityItem closest = null;
        double closestDistance = 1024.0;
        Vec3d eye = this.vibrationLocation();
        for (EntityItem item : items) {
            double distance = this.getDistanceSq((Entity)item);
            if (!(distance < closestDistance) || this.world.rayTraceBlocks(eye, item.getPositionEyes(1.0f), false, true, false) != null) continue;
            closestDistance = distance;
            closest = item;
        }
        return closest;
    }

    private boolean canCollect(EntityItem item) {
        if (!item.isEntityAlive()) {
            return false;
        }
        ItemStack stack = item.getItem();
        if (!this.isMatchingSample(stack)) {
            return false;
        }
        return this.collectedItems.isEmpty() || this.collectedItems.getCount() < this.collectedItems.getMaxStackSize() && ItemHandlerHelper.canItemStacksStack((ItemStack)this.collectedItems, (ItemStack)stack);
    }

    private static boolean samePotion(ItemStack sample, ItemStack stack) {
        if (PotionUtils.getPotionFromItem((ItemStack)sample) != PotionUtils.getPotionFromItem((ItemStack)stack) || !PotionUtils.getFullEffectsFromItem((ItemStack)sample).equals(PotionUtils.getFullEffectsFromItem((ItemStack)stack))) {
            return false;
        }
        NBTTagCompound sampleTag = sample.getTagCompound();
        NBTTagCompound stackTag = stack.getTagCompound();
        return Objects.equals(sampleTag == null ? null : sampleTag.getTag("CustomPotionColor"), stackTag == null ? null : stackTag.getTag("CustomPotionColor"));
    }

    private void collect(EntityItem item) {
        if (!this.canCollect(item)) {
            return;
        }
        ItemStack dropped = item.getItem();
        int amount = Math.min(dropped.getMaxStackSize() - this.collectedItems.getCount(), dropped.getCount());
        this.onItemPickup((Entity)item, amount);
        if (this.collectedItems.isEmpty()) {
            this.collectedItems = dropped.splitStack(amount);
        } else {
            this.collectedItems.grow(amount);
            dropped.shrink(amount);
        }
        if (dropped.isEmpty()) {
            item.setDead();
        } else {
            item.setItem(dropped);
        }
    }

    private void updateDeliveryPath() {
        BlockPos target = this.deliveryPlayer == null ? this.deliveryPosition : this.deliveryPlayer.getPosition();
        this.lookAt(this.deliveryPlayer == null ? WildVibrations.center(target) : this.deliveryPlayer.getPositionEyes(1.0f));
        this.navigateToPosition(target, 2.25, 3);
    }

    private boolean followRecipient(BlockPos recipient, Vec3d aim) {
        if (this.followingRecipient ? this.distanceToBlock(recipient) <= 4 : this.getPositionVector().squareDistanceTo(aim) < 256.0) {
            return false;
        }
        if (this.navigationEntityTarget != null || this.deliveryPosition != null) {
            this.stopNavigation();
        }
        this.followingRecipient = true;
        this.lookAt(aim);
        this.navigateToPosition(recipient, 2.25, 4);
        return true;
    }

    private void lookAt(Vec3d aim) {
        this.getLookHelper().setLookPosition(aim.x, aim.y, aim.z, 45.0f, 90.0f);
    }

    private void updateIdle() {
        BlockPos target;
        if (!(this.lookTarget == null || this.lookTarget.isEntityAlive() && this.getEntitySenses().canSee((Entity)this.lookTarget))) {
            this.lookTarget = null;
        }
        if (this.ticksExisted >= this.nextLookTick) {
            this.nextLookTick = this.ticksExisted + 30 + this.rand.nextInt(31);
            this.lookTarget = null;
            double closest = 36.0;
            for (EntityLivingBase candidate : this.world.getEntitiesWithinAABB(EntityLivingBase.class, this.getEntityBoundingBox().grow(6.0), entity -> entity != this && entity.isEntityAlive() && EntitySelectors.NOT_SPECTATING.apply(entity))) {
                double distance = this.getDistanceSq((Entity)candidate);
                if (!(distance <= closest) || !this.getEntitySenses().canSee((Entity)candidate)) continue;
                closest = distance;
                this.lookTarget = candidate;
            }
        }
        if (this.lookTarget != null) {
            this.lookAt(this.lookTarget.getPositionEyes(1.0f));
        }
        if (!this.getNavigator().noPath() || this.ticksExisted < this.idleUntil) {
            return;
        }
        int action = this.rand.nextInt(5);
        if (action >= 2 && action < 4 && this.lookTarget != null && this.distanceToBlock(target = this.lookTarget.getPosition()) > 3) {
            this.getNavigator().tryMoveToXYZ((double)target.getX() + 0.5, (double)target.getY(), (double)target.getZ() + 0.5, 1.0);
            return;
        }
        if (action == 4 || action >= 2 && this.rand.nextInt(3) == 0) {
            this.idleUntil = this.ticksExisted + 30 + this.rand.nextInt(31);
            return;
        }
        Vec3d view = this.getLook(0.0f);
        double facing = Math.atan2(view.z, view.x);
        for (int attempt = 0; attempt < 10; ++attempt) {
            BlockPos target2;
            double angle = facing + (2.0 * this.rand.nextDouble() - 1.0) * Math.PI / 2.0;
            double distance = Math.sqrt(this.rand.nextDouble()) * Math.sqrt(2.0) * 10.0;
            double x = Math.cos(angle) * distance;
            double z = Math.sin(angle) * distance;
            if (Math.abs(x) > 10.0 || Math.abs(z) > 10.0 || !this.world.isBlockLoaded(target2 = new BlockPos(this.posX + x, this.posY + (double)this.rand.nextInt(15) - 9.0, this.posZ + z)) || !this.world.getWorldBorder().contains(target2)) continue;
            while (target2.getY() < this.world.getActualHeight() && this.world.getBlockState(target2).getMaterial().isSolid()) {
                target2 = target2.up();
            }
            if (target2.getY() >= this.world.getActualHeight() || this.distanceToBlock(target2) == 0 || !this.getNavigator().tryMoveToXYZ((double)target2.getX() + 0.5, (double)target2.getY(), (double)target2.getZ() + 0.5, 1.0)) continue;
            return;
        }
    }

    private boolean updatePanic() {
        if (this.ticksExisted >= this.nextHurtScan) {
            this.hurtByPanicSource = EntityAllay.causesPanic(this.getLastDamageSource());
            this.nextHurtScan = this.ticksExisted + 20;
        }
        if (this.panicTicks == 0) {
            if (!this.hurtByPanicSource) {
                return false;
            }
            this.panicTicks = 100 + this.rand.nextInt(21);
            this.followingRecipient = false;
            this.stopNavigation();
        }
        --this.panicTicks;
        this.dataManager.set(DANCING, false);
        if (this.getNavigator().noPath()) {
            BlockPos target;
            BlockPos blockPos = target = this.isBurning() ? this.nearestPanicWater() : null;
            if (target == null) {
                target = this.randomPanicPosition();
            }
            if (target != null) {
                this.getNavigator().tryMoveToXYZ((double)target.getX() + 0.5, (double)target.getY(), (double)target.getZ() + 0.5, 2.5);
            }
        }
        return true;
    }

    private static boolean causesPanic(@Nullable DamageSource source) {
        if (source == null) {
            return false;
        }
        if (source.isExplosion() || source.isProjectile()) {
            return true;
        }
        switch (source.getDamageType()) {
            case "inFire": 
            case "onFire": 
            case "lightningBolt": 
            case "lava": 
            case "hotFloor": 
            case "cactus": 
            case "freeze": 
            case "dragonBreath": 
            case "fireball": 
            case "thrown": 
            case "indirectMagic": 
            case "magic": 
            case "mob": 
            case "player": 
            case "wither": 
            case "witherSkull": 
            case "sting": 
            case "sonic_boom": 
            case "trident": 
            case "wind_charge": 
            case "mace_smash": {
                return true;
            }
        }
        return false;
    }

    @Nullable
    private BlockPos nearestPanicWater() {
        BlockPos origin = this.getPosition();
        if (this.world.getBlockState(origin).getCollisionBoundingBox((IBlockAccess)this.world, origin) != null) {
            return null;
        }
        BlockPos nearest = null;
        int distance = 6;
        for (BlockPos candidate : BlockPos.getAllInBoxMutable((BlockPos)origin.add(-5, -1, -5), (BlockPos)origin.add(5, 1, 5))) {
            int candidateDistance = this.distanceToBlock(candidate);
            if (candidateDistance >= distance || !this.world.isBlockLoaded(candidate) || this.world.getBlockState(candidate).getMaterial() != Material.WATER) continue;
            nearest = candidate.toImmutable();
            distance = candidateDistance;
        }
        return nearest;
    }

    @Nullable
    private BlockPos randomPanicPosition() {
        for (int attempt = 0; attempt < 10; ++attempt) {
            BlockPos target = this.getPosition().add(this.rand.nextInt(11) - 5, this.rand.nextInt(9) - 4, this.rand.nextInt(11) - 5);
            if (!this.world.isBlockLoaded(target) || !this.world.getWorldBorder().contains(target)) continue;
            while (target.getY() < this.world.getActualHeight() && this.world.getBlockState(target).getMaterial().isSolid()) {
                target = target.up();
            }
            Material material = this.world.getBlockState(target).getMaterial();
            if (target.getY() >= this.world.getActualHeight() || material.isLiquid() || material == Material.FIRE) continue;
            return target;
        }
        return null;
    }

    private void navigateToEntity(Entity target, double speed) {
        if (this.navigationEntityTarget != target) {
            this.stopNavigation();
        }
        this.navigateToPosition(target.getPosition(), speed, 0);
        this.navigationEntityTarget = target;
    }

    private void navigateToPosition(BlockPos target, double speed, int closeEnough) {
        this.getNavigator().setSpeed(speed);
        if (this.distanceToBlock(target) <= closeEnough) {
            this.stopNavigation();
        } else if (this.navigationPositionTarget == null || this.navigationPositionTarget.distanceSq((Vec3i)target) > 4.0 || this.getNavigator().noPath() && this.ticksExisted >= this.nextNavigationRepathTick) {
            this.getNavigator().tryMoveToXYZ((double)target.getX() + 0.5, (double)target.getY(), (double)target.getZ() + 0.5, speed);
            this.navigationPositionTarget = target;
            this.nextNavigationRepathTick = this.ticksExisted + 10;
        }
    }

    private int distanceToBlock(BlockPos target) {
        BlockPos pos = this.getPosition();
        return Math.abs(pos.getX() - target.getX()) + Math.abs(pos.getY() - target.getY()) + Math.abs(pos.getZ() - target.getZ());
    }

    private void stopNavigation() {
        this.getNavigator().clearPath();
        this.clearNavigationTargetCache();
    }

    private void clearNavigationTargetCache() {
        this.deliveryPosition = null;
        this.deliveryPlayer = null;
        this.navigationEntityTarget = null;
        this.navigationPositionTarget = null;
        this.nextNavigationRepathTick = this.ticksExisted;
    }

    private void throwCollectedItem(Vec3d target) {
        ItemStack single = this.collectedItems.copy();
        single.setCount(1);
        if (this.spawnDelivery(single, target.add(0.0, 1.0, 0.0), 0.2, 0.3, 0.2, 0.2)) {
            EntityPlayer owner;
            if (single.getItem() == Items.CAKE && this.world.getBlockState(new BlockPos(target).down()).getBlock() == Blocks.NOTEBLOCK && (owner = this.getLikedPlayer()) instanceof EntityPlayerMP) {
                WildAdvancements.ALLAY_DELIVER_CAKE_TO_NOTE_BLOCK.trigger((EntityPlayerMP)owner);
            }
            this.collectedItems.shrink(1);
            if (this.collectedItems.isEmpty()) {
                this.collectedItems = ItemStack.EMPTY;
            }
            this.pickupCooldown = 60;
            if (this.world.getTotalWorldTime() % 7L == 0L && this.rand.nextDouble() < 0.9) {
                this.playSound(WildSounds.ALLAY_ITEM_THROWN, 1.0f, THROW_PITCHES[this.rand.nextInt(THROW_PITCHES.length)]);
            }
        }
    }

    private boolean spawnDelivery(ItemStack stack, Vec3d target, double velocityX, double velocityY, double velocityZ, double eyeOffset) {
        Vec3d spawnPosition = new Vec3d(this.posX, this.posY + (double)this.getEyeHeight() - eyeOffset, this.posZ);
        EntityItem dropped = new EntityItem(this.world, spawnPosition.x, spawnPosition.y, spawnPosition.z, stack);
        Vec3d direction = target.subtract(this.getPositionVector()).normalize();
        dropped.motionX = direction.x * velocityX;
        dropped.motionY = direction.y * velocityY;
        dropped.motionZ = direction.z * velocityZ;
        dropped.setThrower(this.getUniqueID().toString());
        dropped.setDefaultPickupDelay();
        return this.world.spawnEntity((Entity)dropped);
    }

    private void setCarriedItem(ItemStack stack) {
        this.setItemStackToSlot(EntityEquipmentSlot.MAINHAND, stack);
    }

    private boolean hasCarriedItem() {
        return !this.getHeldItemMainhand().isEmpty();
    }

    @Nullable
    private EntityPlayer getLikedPlayer() {
        if (this.likedPlayer == null) {
            return null;
        }
        EntityPlayer player = this.world.getPlayerEntityByUUID(this.likedPlayer);
        if (!(player instanceof EntityPlayerMP) || !player.isEntityAlive() || this.getDistanceSq((Entity)player) >= 4096.0) {
            return null;
        }
        GameType gameType = ((EntityPlayerMP)player).interactionManager.getGameType();
        return gameType.isSurvivalOrAdventure() || gameType.isCreative() ? player : null;
    }

    public void writeEntityToNBT(NBTTagCompound compound) {
        super.writeEntityToNBT(compound);
        if (this.likedPlayer != null) {
            compound.setUniqueId(LIKED_PLAYER_TAG, this.likedPlayer);
        }
        if (this.noteBlockPos != null) {
            compound.setLong(NOTE_BLOCK_TAG, this.noteBlockPos.toLong());
            compound.setInteger(NOTE_BLOCK_DIMENSION_TAG, this.noteBlockDimension);
        }
        compound.setInteger(NOTE_BLOCK_TICKS_TAG, this.noteBlockTicks);
        compound.setInteger(DUPLICATE_COOLDOWN_TAG, this.duplicateCooldown);
        compound.setInteger(PICKUP_COOLDOWN_TAG, this.pickupCooldown);
        compound.setTag(VIBRATIONS_TAG, (NBTBase)this.vibrations.write());
        compound.setTag(COLLECTED_ITEMS_TAG, (NBTBase)this.collectedItems.writeToNBT(new NBTTagCompound()));
    }

    public void readEntityFromNBT(NBTTagCompound compound) {
        ItemStack sample;
        super.readEntityFromNBT(compound);
        this.likedPlayer = compound.hasUniqueId(LIKED_PLAYER_TAG) ? compound.getUniqueId(LIKED_PLAYER_TAG) : null;
        this.noteBlockPos = compound.hasKey(NOTE_BLOCK_TAG, 4) ? BlockPos.fromLong((long)compound.getLong(NOTE_BLOCK_TAG)) : null;
        this.noteBlockDimension = compound.hasKey(NOTE_BLOCK_DIMENSION_TAG, 3) ? compound.getInteger(NOTE_BLOCK_DIMENSION_TAG) : this.world.provider.getDimension();
        this.noteBlockTicks = compound.getInteger(NOTE_BLOCK_TICKS_TAG);
        this.pickupCooldown = compound.getInteger(PICKUP_COOLDOWN_TAG);
        this.vibrations.read(compound.getCompoundTag(VIBRATIONS_TAG));
        this.setDuplicateCooldown(compound.getInteger(DUPLICATE_COOLDOWN_TAG));
        this.collectedItems = compound.hasKey(COLLECTED_ITEMS_TAG, 10) ? new ItemStack(compound.getCompoundTag(COLLECTED_ITEMS_TAG)) : ((sample = this.getHeldItemMainhand()).isEmpty() || sample.getCount() <= 1 ? ItemStack.EMPTY : sample.splitStack(sample.getCount() - 1));
    }

    private static final class FlightPathPoint
    extends PathPoint {
        private FlightPathPoint(int x, int y, int z) {
            super(x, y, z);
        }

        public float distanceManhattan(PathPoint point) {
            return this.distanceTo(point);
        }
    }

    private static final class AllayFlyingNodeProcessor
    extends FlyingNodeProcessor {
        private AllayFlyingNodeProcessor() {
        }

        public int findPathOptions(PathPoint[] options, PathPoint current, PathPoint target, float range) {
            int count = 0;
            count = this.addPathOption(options, count, current.x, current.y, current.z + 1, target, range);
            count = this.addPathOption(options, count, current.x - 1, current.y, current.z, target, range);
            count = this.addPathOption(options, count, current.x + 1, current.y, current.z, target, range);
            count = this.addPathOption(options, count, current.x, current.y, current.z - 1, target, range);
            count = this.addPathOption(options, count, current.x, current.y + 1, current.z, target, range);
            count = this.addPathOption(options, count, current.x, current.y - 1, current.z, target, range);
            return count;
        }

        private int addPathOption(PathPoint[] options, int count, int x, int y, int z, PathPoint target, float range) {
            PathPoint point = this.openPoint(x, y, z);
            if (point == null || point.visited || point.distanceTo(target) >= range) {
                return count;
            }
            options[count] = point;
            return count + 1;
        }

        public PathPoint getStart() {
            return this.flightPoint(super.getStart());
        }

        public PathPoint getPathPointToCoords(double x, double y, double z) {
            return this.flightPoint(super.getPathPointToCoords(x, y, z));
        }

        protected PathPoint openPoint(int x, int y, int z) {
            return this.flightPoint(super.openPoint(x, y, z));
        }

        private PathPoint flightPoint(@Nullable PathPoint point) {
            if (point == null || point instanceof FlightPathPoint) {
                return point;
            }
            FlightPathPoint flightPoint = new FlightPathPoint(point.x, point.y, point.z);
            flightPoint.nodeType = point.nodeType;
            flightPoint.costMalus = point.costMalus;
            this.pointMap.addKey(PathPoint.makeHash((int)point.x, (int)point.y, (int)point.z), flightPoint);
            return flightPoint;
        }
    }
}

