/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.MoverType
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityMoveHelper
 *  net.minecraft.entity.ai.EntityMoveHelper$Action
 *  net.minecraft.entity.passive.EntityWaterMob
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.pathfinding.Path
 *  net.minecraft.pathfinding.PathNavigate
 *  net.minecraft.pathfinding.PathNavigateSwimmer
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.World
 */
package com.canoestudio.retrofuturethewildupdate.common.entity;

import javax.annotation.Nullable;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.passive.EntityWaterMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.PathNavigateSwimmer;
import net.minecraft.stats.StatList;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import com.canoestudio.retrofuturethewildupdate.WildAdvancements;
import com.canoestudio.retrofuturethewildupdate.common.entity.IFishBucketEntity;
import com.canoestudio.retrofuturethewildupdate.WildSounds;

public abstract class EntityAbstractFish
extends EntityWaterMob
implements IFishBucketEntity {
    private static final DataParameter<Boolean> FROM_BUCKET = EntityDataManager.createKey(EntityAbstractFish.class, (DataSerializer)DataSerializers.BOOLEAN);

    protected EntityAbstractFish(World world) {
        super(world);
        this.moveHelper = new FishMoveHelper(this);
    }

    protected void entityInit() {
        super.entityInit();
        this.dataManager.register(FROM_BUCKET, false);
    }

    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(3.0);
    }

    protected void initEntityAI() {
        this.tasks.addTask(0, (EntityAIBase)new FishPanicGoal(this));
        this.tasks.addTask(2, (EntityAIBase)new FishAvoidPlayerGoal(this));
        this.tasks.addTask(4, (EntityAIBase)new FishSwimGoal(this));
    }

    protected PathNavigate createNavigator(World world) {
        return new PathNavigateSwimmer((EntityLiving)this, world);
    }

    public void travel(float strafe, float vertical, float forward) {
        if (this.isServerWorld() && this.isInWater()) {
            this.moveRelative(strafe, vertical, forward, 0.01f);
            this.move(MoverType.SELF, this.motionX, this.motionY, this.motionZ);
            this.motionX *= 0.9;
            this.motionY *= 0.9;
            this.motionZ *= 0.9;
            if (this.getAttackTarget() == null) {
                this.motionY -= 0.005;
            }
        } else {
            super.travel(strafe, vertical, forward);
        }
    }

    public void onLivingUpdate() {
        if (!this.isInWater() && this.onGround && this.collidedVertically) {
            this.motionY += 0.4;
            this.motionX += (double)((this.rand.nextFloat() * 2.0f - 1.0f) * 0.05f);
            this.motionZ += (double)((this.rand.nextFloat() * 2.0f - 1.0f) * 0.05f);
            this.onGround = false;
            this.isAirBorne = true;
            this.playSound(this.getFlopSound(), this.getSoundVolume(), this.getSoundPitch());
        }
        super.onLivingUpdate();
    }

    public boolean processInteract(EntityPlayer player, EnumHand hand) {
        ItemStack held = player.getHeldItem(hand);
        if (held.getItem() != Items.WATER_BUCKET || !this.isEntityAlive()) {
            return super.processInteract(player, hand);
        }
        ItemStack bucket = this.getBucketStack();
        if (bucket.isEmpty()) {
            return super.processInteract(player, hand);
        }
        this.writeToBucket(bucket);
        this.playSound(this.getBucketPickupSound(), 1.0f, 1.0f);
        if (!this.world.isRemote) {
            held.shrink(1);
            if (held.isEmpty()) {
                player.setHeldItem(hand, bucket);
            } else if (!player.inventory.addItemStackToInventory(bucket)) {
                player.dropItem(bucket, false);
            }
            player.addStat(StatList.getObjectUseStats((Item)Items.WATER_BUCKET));
            if (player instanceof EntityPlayerMP) {
                this.onBucketCapture((EntityPlayerMP)player);
            }
            this.setDead();
        }
        return true;
    }

    protected SoundEvent getBucketPickupSound() {
        return WildSounds.BUCKET_FILL_FISH;
    }

    protected boolean triggersTacticalFishing() {
        return true;
    }

    protected void onBucketCapture(EntityPlayerMP player) {
        if (this.triggersTacticalFishing()) {
            WildAdvancements.TACTICAL_FISHING.trigger(player);
        }
    }

    protected void writeToBucket(ItemStack bucket) {
        if (this.hasCustomName()) {
            bucket.setStackDisplayName(this.getCustomNameTag());
        }
        NBTTagCompound entityTag = bucket.getOrCreateSubCompound("EntityTag");
        if (this.isAIDisabled()) {
            entityTag.setBoolean("NoAI", true);
        }
        if (this.isSilent()) {
            entityTag.setBoolean("Silent", true);
        }
        if (this.hasNoGravity()) {
            entityTag.setBoolean("NoGravity", true);
        }
        if (this.isGlowing()) {
            entityTag.setBoolean("Glowing", true);
        }
        if (this.getIsInvulnerable()) {
            entityTag.setBoolean("Invulnerable", true);
        }
        if (this.isNoDespawnRequired()) {
            entityTag.setBoolean("PersistenceRequired", true);
        }
        entityTag.setFloat("Health", this.getHealth());
    }

    @Override
    public void readFromBucket(ItemStack bucket) {
        if (bucket.hasDisplayName()) {
            this.setCustomNameTag(bucket.getDisplayName());
        }
        this.setFromBucket(true);
        if (bucket.hasTagCompound() && bucket.getTagCompound().hasKey("EntityTag", 10)) {
            NBTTagCompound entityTag = bucket.getTagCompound().getCompoundTag("EntityTag");
            if (entityTag.hasKey("CustomName", 8)) {
                this.setCustomNameTag(entityTag.getString("CustomName"));
            }
            if (entityTag.hasKey("NoAI", 1)) {
                this.setNoAI(entityTag.getBoolean("NoAI"));
            }
            if (entityTag.hasKey("Silent", 1)) {
                this.setSilent(entityTag.getBoolean("Silent"));
            }
            if (entityTag.hasKey("NoGravity", 1)) {
                this.setNoGravity(entityTag.getBoolean("NoGravity"));
            }
            if (entityTag.hasKey("Glowing", 1)) {
                this.setGlowing(entityTag.getBoolean("Glowing"));
            }
            if (entityTag.hasKey("Invulnerable", 1)) {
                this.setEntityInvulnerable(entityTag.getBoolean("Invulnerable"));
            }
            if (entityTag.getBoolean("PersistenceRequired")) {
                this.enablePersistence();
            }
            if (entityTag.hasKey("Health", 99)) {
                this.setHealth(entityTag.getFloat("Health"));
            }
        }
        this.enablePersistence();
    }

    public boolean isFromBucket() {
        return (Boolean)this.dataManager.get(FROM_BUCKET);
    }

    public void setFromBucket(boolean fromBucket) {
        this.dataManager.set(FROM_BUCKET, fromBucket);
    }

    public void writeEntityToNBT(NBTTagCompound compound) {
        super.writeEntityToNBT(compound);
        compound.setBoolean("FromBucket", this.isFromBucket());
    }

    public void readEntityFromNBT(NBTTagCompound compound) {
        super.readEntityFromNBT(compound);
        this.setFromBucket(compound.getBoolean("FromBucket"));
        if (this.isFromBucket()) {
            this.enablePersistence();
        }
    }

    protected boolean canDespawn() {
        return !this.isFromBucket() && !this.hasCustomName();
    }

    public int getMaxSpawnedInChunk() {
        return 8;
    }

    public boolean getCanSpawnHere() {
        BlockPos pos = new BlockPos((Entity)this);
        int seaLevel = this.world.getSeaLevel();
        return pos.getY() >= seaLevel - 13 && pos.getY() <= seaLevel && this.world.getBlockState(pos).getMaterial() == Material.WATER && this.world.getBlockState(pos.down()).getMaterial() == Material.WATER && this.world.getBlockState(pos.up()).getBlock() == Blocks.WATER && super.getCanSpawnHere() && this.isNotColliding();
    }

    public float getEyeHeight() {
        return this.height * 0.65f;
    }

    protected boolean canRandomSwim() {
        return true;
    }

    protected abstract ItemStack getBucketStack();

    protected abstract SoundEvent getFlopSound();

    protected SoundEvent getSwimSound() {
        return WildSounds.FISH_SWIM;
    }

    @Nullable
    private static Vec3d findRandomWaterTarget(EntityAbstractFish fish, int horizontal, int vertical) {
        BlockPos origin = fish.getPosition();
        for (int attempt = 0; attempt < 20; ++attempt) {
            BlockPos candidate = origin.add(fish.rand.nextInt(horizontal * 2 + 1) - horizontal, fish.rand.nextInt(vertical * 2 + 1) - vertical, fish.rand.nextInt(horizontal * 2 + 1) - horizontal);
            if (fish.world.getBlockState(candidate).getMaterial() != Material.WATER) continue;
            return new Vec3d((Vec3i)candidate).add(0.5, 0.5, 0.5);
        }
        return null;
    }

    @Nullable
    private static Vec3d findWaterTargetAway(EntityAbstractFish fish, Vec3d source, int horizontal, int vertical) {
        BlockPos origin = fish.getPosition();
        double awayX = fish.posX - source.x;
        double awayZ = fish.posZ - source.z;
        double currentDistance = fish.getDistanceSq(source.x, source.y, source.z);
        for (int attempt = 0; attempt < 10; ++attempt) {
            double distance;
            BlockPos candidate;
            int offsetX = fish.rand.nextInt(horizontal * 2 + 1) - horizontal;
            int offsetY = fish.rand.nextInt(vertical * 2 + 1) - vertical;
            int offsetZ = fish.rand.nextInt(horizontal * 2 + 1) - horizontal;
            if ((double)offsetX * awayX + (double)offsetZ * awayZ < 0.0 || fish.world.getBlockState(candidate = origin.add(offsetX, offsetY, offsetZ)).getMaterial() != Material.WATER || !((distance = candidate.distanceSq(source.x, source.y, source.z)) >= currentDistance)) continue;
            return new Vec3d((Vec3i)candidate).add(0.5, 0.5, 0.5);
        }
        return null;
    }

    @Nullable
    private static EntityPlayer findPlayerToAvoid(EntityAbstractFish fish) {
        EntityPlayer closest = null;
        double closestDistance = 64.0;
        for (EntityPlayer candidate : fish.world.playerEntities) {
            double distance = fish.getDistanceSq((Entity)candidate);
            if (distance > closestDistance || candidate.isCreative() || candidate.isSpectator() || fish.isOnSameTeam((Entity)candidate) || !fish.getEntitySenses().canSee((Entity)candidate)) continue;
            closest = candidate;
            closestDistance = distance;
        }
        return closest;
    }

    private static final class FishSwimGoal
    extends EntityAIBase {
        private final EntityAbstractFish fish;
        @Nullable
        private Path path;

        private FishSwimGoal(EntityAbstractFish fish) {
            this.fish = fish;
            this.setMutexBits(1);
        }

        public boolean shouldExecute() {
            if (!this.fish.isInWater() || !this.fish.canRandomSwim() || this.fish.rand.nextInt(40) != 0) {
                return false;
            }
            Vec3d target = EntityAbstractFish.findRandomWaterTarget(this.fish, 10, 7);
            if (target == null) {
                return false;
            }
            this.path = this.fish.getNavigator().getPathToXYZ(target.x, target.y, target.z);
            return this.path != null;
        }

        public boolean shouldContinueExecuting() {
            return this.fish.isInWater() && this.fish.canRandomSwim() && !this.fish.getNavigator().noPath();
        }

        public void startExecuting() {
            this.fish.getNavigator().setPath(this.path, 1.0);
        }

        public void resetTask() {
            this.path = null;
        }
    }

    private static final class FishMoveHelper
    extends EntityMoveHelper {
        private final EntityAbstractFish fish;

        private FishMoveHelper(EntityAbstractFish fish) {
            super((EntityLiving)fish);
            this.fish = fish;
        }

        public void onUpdateMoveHelper() {
            if (this.fish.isInsideOfMaterial(Material.WATER)) {
                this.fish.motionY += 0.005;
            }
            if (this.action == EntityMoveHelper.Action.MOVE_TO && !this.fish.getNavigator().noPath()) {
                double distance;
                double x = this.posX - this.fish.posX;
                double y = this.posY - this.fish.posY;
                double z = this.posZ - this.fish.posZ;
                float targetSpeed = (float)(this.speed * this.fish.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).getAttributeValue());
                this.fish.setAIMoveSpeed(this.fish.getAIMoveSpeed() + (targetSpeed - this.fish.getAIMoveSpeed()) * 0.125f);
                if (y != 0.0 && (distance = Math.sqrt(x * x + y * y + z * z)) > 1.0E-5) {
                    this.fish.motionY += (double)this.fish.getAIMoveSpeed() * (y / distance) * 0.1;
                }
                if (x != 0.0 || z != 0.0) {
                    float yaw = (float)(MathHelper.atan2((double)z, (double)x) * 180.0 / Math.PI) - 90.0f;
                    this.fish.renderYawOffset = this.fish.rotationYaw = this.limitAngle(this.fish.rotationYaw, yaw, 90.0f);
                }
            } else {
                this.fish.setAIMoveSpeed(0.0f);
            }
        }
    }

    private static final class FishAvoidPlayerGoal
    extends EntityAIBase {
        private final EntityAbstractFish fish;
        @Nullable
        private EntityPlayer player;
        @Nullable
        private Path path;

        private FishAvoidPlayerGoal(EntityAbstractFish fish) {
            this.fish = fish;
            this.setMutexBits(1);
        }

        public boolean shouldExecute() {
            this.player = EntityAbstractFish.findPlayerToAvoid(this.fish);
            if (this.player == null) {
                return false;
            }
            Vec3d target = EntityAbstractFish.findWaterTargetAway(this.fish, new Vec3d(this.player.posX, this.player.posY, this.player.posZ), 16, 7);
            if (target == null || this.player.getDistanceSq(target.x, target.y, target.z) < this.player.getDistanceSq((Entity)this.fish)) {
                return false;
            }
            this.path = this.fish.getNavigator().getPathToXYZ(target.x, target.y, target.z);
            return this.path != null;
        }

        public boolean shouldContinueExecuting() {
            return this.player != null && !this.fish.getNavigator().noPath();
        }

        public void startExecuting() {
            this.fish.getNavigator().setPath(this.path, 1.6);
        }

        public void updateTask() {
            this.fish.getNavigator().setSpeed(this.fish.getDistanceSq((Entity)this.player) < 49.0 ? 1.4 : 1.6);
        }

        public void resetTask() {
            this.player = null;
            this.path = null;
        }
    }

    private static final class FishPanicGoal
    extends EntityAIBase {
        private final EntityAbstractFish fish;
        @Nullable
        private Path path;

        private FishPanicGoal(EntityAbstractFish fish) {
            this.fish = fish;
            this.setMutexBits(1);
        }

        public boolean shouldExecute() {
            if (this.fish.getRevengeTarget() == null && !this.fish.isBurning()) {
                return false;
            }
            Vec3d target = EntityAbstractFish.findRandomWaterTarget(this.fish, 5, 4);
            if (target == null) {
                return false;
            }
            this.path = this.fish.getNavigator().getPathToXYZ(target.x, target.y, target.z);
            return this.path != null;
        }

        public boolean shouldContinueExecuting() {
            return !this.fish.getNavigator().noPath();
        }

        public void startExecuting() {
            this.fish.getNavigator().setPath(this.path, 1.25);
        }

        public void resetTask() {
            this.path = null;
        }
    }
}

