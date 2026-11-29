/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAISwimming
 *  net.minecraft.entity.ai.RandomPositionGenerator
 *  net.minecraft.entity.item.EntityArmorStand
 *  net.minecraft.entity.monster.EntityMob
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.pathfinding.PathNavigateGround
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EntityDamageSource
 *  net.minecraft.util.EnumBlockRenderType
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 */
package com.canoestudio.retrofuturethewildupdate.common.entity;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import com.canoestudio.retrofuturethewildupdate.WildLootTables;
import com.canoestudio.retrofuturethewildupdate.WildNetwork;
import com.canoestudio.retrofuturethewildupdate.potion.PotionDarkness;
import com.canoestudio.retrofuturethewildupdate.WildSounds;
import com.canoestudio.retrofuturethewildupdate.common.vibration.WildVibrations;
import com.canoestudio.retrofuturethewildupdate.common.vibration.SculkVibrationQueue;
import com.canoestudio.retrofuturethewildupdate.WildHeightHooks;

public final class EntityWarden
extends EntityMob
implements WildVibrations.Receiver {
    private static final DataParameter<Byte> ACTION = EntityDataManager.createKey(EntityWarden.class, (DataSerializer)DataSerializers.BYTE);
    private static final DataParameter<Integer> ACTION_START = EntityDataManager.createKey(EntityWarden.class, (DataSerializer)DataSerializers.VARINT);
    private static final DataParameter<Integer> ANGER = EntityDataManager.createKey(EntityWarden.class, (DataSerializer)DataSerializers.VARINT);
    private static final int ANGRY = 80;
    private static final int MAX_ANGER = 150;
    private static final int DIG_COOLDOWN = 1200;
    private static final int SONIC_WINDUP = 34;
    private static final double SONIC_HORIZONTAL_RANGE = 15.0;
    private static final double SONIC_VERTICAL_RANGE = 20.0;
    private static final float BODY_WIDTH = 0.9f;
    private static final float BODY_HEIGHT = 2.9f;
    private final Map<UUID, Integer> anger = new HashMap<UUID, Integer>();
    private final SculkVibrationQueue vibrations = new SculkVibrationQueue();
    private BlockPos receiverPosition;
    private BlockPos disturbance;
    private long disturbanceEnds;
    private long vibrationReady;
    private long recentProjectileEnds;
    private long touchReady;
    private long actionEnds;
    private long digReady;
    private long meleeReady;
    private long sonicReady;
    private boolean sonicReleased;
    private UUID attackTargetId;
    private long sniffReady;
    private long nextWalk;
    private int heartAnimation;
    private int previousHeartAnimation;
    private int tendrilAnimation;
    private int previousTendrilAnimation;

    public EntityWarden(World world) {
        super(world);
        this.setSize(0.9f, 2.9f);
        this.stepHeight = 1.0f;
        this.isImmuneToFire = true;
        this.experienceValue = 5;
        ((PathNavigateGround)this.getNavigator()).setCanSwim(true);
        this.digReady = world.getTotalWorldTime() + 1200L;
        this.sniffReady = world.getTotalWorldTime() + 100L + (long)this.rand.nextInt(81);
    }

    protected void initEntityAI() {
        this.tasks.addTask(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
    }

    protected void entityInit() {
        super.entityInit();
        this.dataManager.register(ACTION, ((byte)Action.IDLE.ordinal()));
        this.dataManager.register(ACTION_START, 0);
        this.dataManager.register(ANGER, 0);
    }

    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(500.0);
        this.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.3);
        this.getEntityAttribute(SharedMonsterAttributes.KNOCKBACK_RESISTANCE).setBaseValue(1.0);
        this.getEntityAttribute(SharedMonsterAttributes.ATTACK_DAMAGE).setBaseValue(30.0);
        this.getEntityAttribute(SharedMonsterAttributes.FOLLOW_RANGE).setBaseValue(24.0);
    }

    public static boolean tryEmerge(WorldServer world, BlockPos origin) {
        if (EntityWarden.hasNearbyWarden(world, origin)) {
            return false;
        }
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        block0: for (int attempt = 0; attempt < 20; ++attempt) {
            int blockX = origin.getX() + world.rand.nextInt(11) - 5;
            int blockZ = origin.getZ() + world.rand.nextInt(11) - 5;
            for (int blockY = origin.getY() + 6; blockY >= origin.getY() - 6; --blockY) {
                AxisAlignedBB bounds;
                cursor.setPos(blockX, blockY, blockZ);
                BlockPos below = cursor.down();
                if (!world.isBlockLoaded((BlockPos)cursor, false)
                        || !world.getWorldBorder().contains((BlockPos)cursor)
                        || WildHeightHooks.isOutsideBuildHeight(world, below)
                        || WildHeightHooks.isOutsideBuildHeight(world, cursor.up(2))
                        || world.getBlockState(below).getBlockFaceShape(world, below,
                                EnumFacing.UP) != BlockFaceShape.SOLID
                        || !world.getCollisionBoxes(null,
                                bounds = new AxisAlignedBB(blockX + 0.05D, blockY,
                                        blockZ + 0.05D, blockX + 0.95D, blockY + 2.9D,
                                        blockZ + 0.95D)).isEmpty()
                        || world.containsAnyLiquid(bounds)
                        || !world.checkNoEntityCollision(bounds)) continue;
                EntityWarden warden = new EntityWarden((World)world);
                warden.setLocationAndAngles((double)blockX + 0.5, blockY, (double)blockZ + 0.5, world.rand.nextFloat() * 360.0f, 0.0f);
                warden.onInitialSpawn(world.getDifficultyForLocation((BlockPos)cursor), null);
                warden.begin(Action.EMERGING, world.getTotalWorldTime());
                if (!world.spawnEntity((Entity)warden)) continue block0;
                warden.playSound(WildSounds.WARDEN_EMERGE, 5.0f, 1.0f);
                return true;
            }
        }
        return false;
    }

    public static boolean hasNearbyWarden(WorldServer world, BlockPos origin) {
        return !world.getEntitiesWithinAABB(EntityWarden.class, new AxisAlignedBB(origin).grow(23.5), Entity::isEntityAlive).isEmpty();
    }

    public boolean getCanSpawnHere() {
        return false;
    }

    protected boolean canDespawn() {
        return false;
    }

    private boolean canTarget(@Nullable Entity entity) {
        if (!(entity instanceof EntityLivingBase) || entity.world != this.world || !entity.isEntityAlive() || entity instanceof EntityWarden || entity instanceof EntityArmorStand || entity.isEntityInvulnerable(DamageSource.GENERIC) || this.isOnSameTeam(entity) || !this.world.getWorldBorder().contains(entity.getEntityBoundingBox())) {
            return false;
        }
        return !(entity instanceof EntityPlayer) || !((EntityPlayer)entity).isSpectator() && !((EntityPlayer)entity).capabilities.disableDamage;
    }

    protected void updateAITasks() {
        EntityLivingBase target;
        Action action;
        SculkVibrationQueue.Signal signal;
        super.updateAITasks();
        if (!(this.world instanceof WorldServer)) {
            return;
        }
        WorldServer server = (WorldServer)this.world;
        long now = this.world.getTotalWorldTime();
        this.trackReceiver();
        if ((this.ticksExisted + this.getEntityId()) % 120 == 0) {
            PotionDarkness.applyAround(server, this.getPositionVector(), (Entity)this, 20);
        }
        if (this.ticksExisted % 20 == 0) {
            this.decayAnger(server);
        }
        if ((signal = this.vibrations.tick(server, this.vibrationPosition())) != null && !this.isBurrowing()) {
            this.hear(server, signal, now);
        }
        if ((action = this.getAction()) != Action.IDLE) {
            if (action == Action.SONIC && !this.sonicReleased && now >= this.actionEnds - (long)(Action.SONIC.duration - 34) && now < this.actionEnds) {
                this.sonicReleased = true;
                this.sonicStrike(this.getAttackTarget());
            }
            if (now < this.actionEnds) {
                if (action == Action.ROARING || action == Action.SONIC) {
                    this.face(this.getAttackTarget());
                }
                if (action != Action.MELEE) {
                    return;
                }
            } else {
                if (action == Action.DIGGING) {
                    this.setDead();
                    return;
                }
                this.begin(Action.IDLE, now);
                if (action == Action.SNIFFING) {
                    this.finishSniff(now);
                }
                if (action == Action.SONIC) {
                    this.sonicReady = now + 40L;
                }
            }
        }
        if (!this.validAttackTarget(target = this.getAttackTarget())) {
            EntityLivingBase suspect;
            if (target != null) {
                this.setAttackTarget(null);
            }
            if ((suspect = this.angryTarget(server)) != null) {
                this.setAttackTarget(suspect);
                this.face(suspect);
                this.begin(Action.ROARING, now);
                this.playSound(WildSounds.WARDEN_ROAR, 3.0f, 1.0f);
                return;
            }
            this.investigate(now);
            return;
        }
        this.digReady = now + 1200L;
        this.fight(target, now);
    }

    private void fight(EntityLivingBase target, long now) {
        this.face(target);
        double reach = this.width * 2.0f;
        if (this.getDistanceSq((Entity)target) <= reach * reach + (double)target.width && this.getEntitySenses().canSee((Entity)target)) {
            this.getNavigator().clearPath();
            if (now >= this.meleeReady) {
                this.meleeReady = now + 18L;
                this.sonicReady = now + 200L;
                this.begin(Action.MELEE, now);
                this.attackEntityAsMob((Entity)target);
                this.playSound(WildSounds.WARDEN_ATTACK, 1.0f, 1.0f);
            }
        } else if (now >= this.sonicReady && this.inSonicRange(target)) {
            this.begin(Action.SONIC, now);
            this.playSound(WildSounds.WARDEN_SONIC_CHARGE, 3.0f, 1.0f);
        } else if (now >= this.nextWalk) {
            this.nextWalk = now + 8L;
            this.getNavigator().tryMoveToEntityLiving((Entity)target, 1.2);
        }
    }

    public void setAttackTarget(@Nullable EntityLivingBase target) {
        if (target != this.getAttackTarget()) {
            super.setAttackTarget(target);
            UUID uUID = this.attackTargetId = target == null ? null : target.getUniqueID();
            if (target != null) {
                this.sonicReady = this.world.getTotalWorldTime() + 200L;
            }
        }
    }

    @Nullable
    public EntityLivingBase getAttackTarget() {
        EntityLivingBase target = super.getAttackTarget();
        if (target != null || this.attackTargetId == null || !(this.world instanceof WorldServer)) {
            return target;
        }
        Entity resolved = ((WorldServer)this.world).getEntityFromUuid(this.attackTargetId);
        if (!(resolved instanceof EntityLivingBase)) {
            return null;
        }
        super.setAttackTarget((EntityLivingBase)resolved);
        return (EntityLivingBase)resolved;
    }

    private void investigate(long now) {
        if (!this.hasCustomName() && now >= this.digReady) {
            if (!this.getNavigator().noPath() || !this.onGround && !this.isInWater() && !this.isInLava()) {
                return;
            }
            if (this.isInWater() || this.isInLava()) {
                this.playSound(WildSounds.WARDEN_AGITATED, 5.0f, 1.0f);
                this.setDead();
            } else {
                this.begin(Action.DIGGING, now);
                this.playSound(WildSounds.WARDEN_DIG, 5.0f, 1.0f);
            }
            return;
        }
        if (this.disturbance != null) {
            if (now >= this.disturbanceEnds || this.disturbance.distanceSq(this.posX, this.posY, this.posZ) < 2.0) {
                this.disturbance = null;
            } else {
                if (now >= this.nextWalk) {
                    this.nextWalk = now + 10L;
                    this.getNavigator().tryMoveToXYZ((double)this.disturbance.getX() + 0.5, (double)this.disturbance.getY(), (double)this.disturbance.getZ() + 0.5, 0.7);
                }
                return;
            }
        }
        if (now >= this.sniffReady && this.nearestLiving(24.0, 24.0) != null) {
            this.begin(Action.SNIFFING, now);
            this.playSound(WildSounds.WARDEN_SNIFF, 5.0f, 1.0f);
            return;
        }
        if (this.getNavigator().noPath() && now >= this.nextWalk) {
            this.nextWalk = now + 30L + (long)this.rand.nextInt(41);
            Vec3d destination = RandomPositionGenerator.findRandomTarget((EntityCreature)this, (int)8, (int)5);
            if (destination != null) {
                this.getNavigator().tryMoveToXYZ(destination.x, destination.y, destination.z, 0.5);
            }
        }
    }

    private void finishSniff(long now) {
        this.sniffReady = now + 100L + (long)this.rand.nextInt(101);
        EntityLivingBase nearby = this.nearestLiving(6.0, 20.0);
        if (nearby != null) {
            this.addAnger((Entity)nearby, 35);
            this.remember(nearby.getPosition(), now);
        }
    }

    @Nullable
    private EntityLivingBase nearestLiving(double horizontal, double vertical) {
        AxisAlignedBB search = this.getEntityBoundingBox().grow(horizontal, vertical, horizontal);
        List<EntityLivingBase> entities = this.world.getEntitiesWithinAABB(
                EntityLivingBase.class, search, this::canTarget);
        EntityLivingBase nearest = null;
        double best = Double.MAX_VALUE;
        for (EntityLivingBase entity : entities) {
            double distance = this.getDistanceSq((Entity)entity);
            if (!(distance < best)) continue;
            best = distance;
            nearest = entity;
        }
        return nearest;
    }

    private void face(@Nullable EntityLivingBase target) {
        if (target != null) {
            this.getLookHelper().setLookPositionWithEntity((Entity)target, 30.0f, 30.0f);
        }
    }

    public boolean attackEntityAsMob(Entity target) {
        EntityPlayer player = target instanceof EntityPlayer ? (EntityPlayer) target : null;
        boolean shielded = player != null && player.isActiveItemStackBlocking()
                && player.getActiveItemStack().getItem() == Items.SHIELD
                && new Vec3d(this.posX - player.posX, 0.0D,
                        this.posZ - player.posZ).dotProduct(player.getLookVec()) > 0.0D;
        boolean attacked = super.attackEntityAsMob(target);
        if (shielded) {
            player.getCooldownTracker().setCooldown(Items.SHIELD, 100);
            player.resetActiveHand();
            this.world.setEntityState(player, (byte) 30);
        }
        if (attacked && target instanceof EntityLivingBase) {
            ((EntityLivingBase) target).knockBack(this, 1.5F,
                    this.posX - target.posX, this.posZ - target.posZ);
        }
        return attacked;
    }

    private boolean inSonicRange(EntityLivingBase target) {
        double deltaX = target.posX - this.posX;
        double deltaZ = target.posZ - this.posZ;
        return deltaX * deltaX + deltaZ * deltaZ <= 225.0 && Math.abs(target.posY - this.posY) <= 20.0;
    }

    private void sonicStrike(@Nullable EntityLivingBase target) {
        if (!this.canTarget((Entity)target) || !this.inSonicRange(target)) {
            return;
        }
        Vec3d start = this.getPositionVector().add(0.0, 1.6, 0.0);
        Vec3d direction = target.getPositionEyes(1.0f).subtract(start);
        WildNetwork.sendSonicBoom(this.world, start, direction);
        this.playSound(WildSounds.WARDEN_SONIC_BOOM, 3.0f, 1.0f);
        DamageSource hit = new EntityDamageSource("sonic_boom", (Entity)this).setDamageBypassesArmor().setDamageIsAbsolute().setDifficultyScaled();
        if (target.attackEntityFrom(hit, 10.0f)) {
            Vec3d normal = direction.normalize();
            double factor = 1.0 - target.getEntityAttribute(SharedMonsterAttributes.KNOCKBACK_RESISTANCE).getAttributeValue();
            target.addVelocity(normal.x * 2.5 * factor, normal.y * 0.5 * factor, normal.z * 2.5 * factor);
        }
    }

    public boolean attackEntityFrom(DamageSource source, float amount) {
        if (this.isBurrowing() && !source.canHarmInCreative()) {
            return false;
        }
        boolean attacked = super.attackEntityFrom(source, amount);
        Entity attacker = source.getTrueSource();
        if (!this.world.isRemote && attacked && this.isEntityAlive() && !this.isAIDisabled() && this.canTarget(attacker)) {
            this.addAnger(attacker, 100);
            if (this.getAttackTarget() == null && (attacker == source.getImmediateSource() || this.getDistanceSq(attacker) < 25.0)) {
                this.setAttackTarget((EntityLivingBase)attacker);
            }
        }
        return attacked;
    }

    public void applyEntityCollision(Entity other) {
        if (this.isBurrowing()) {
            return;
        }
        super.applyEntityCollision(other);
        long now = this.world.getTotalWorldTime();
        if (!this.world.isRemote && !this.isAIDisabled() && now >= this.touchReady && this.canTarget(other)) {
            this.touchReady = now + 20L;
            this.addAnger(other, 35);
            if (this.getAttackTarget() == null) {
                this.remember(other.getPosition(), now);
            }
        }
    }

    private void addAnger(@Nullable Entity entity, int amount) {
        if (!this.canTarget(entity)) {
            return;
        }
        UUID id = entity.getUniqueID();
        this.anger.put(id, Math.min(150, this.anger.getOrDefault(id, 0) + amount));
        this.digReady = this.world.getTotalWorldTime() + 1200L;
        this.syncAnger();
    }

    private void decayAnger(WorldServer world) {
        Iterator<Map.Entry<UUID, Integer>> entries = this.anger.entrySet().iterator();
        while (entries.hasNext()) {
            Map.Entry<UUID, Integer> entry = entries.next();
            Entity entity = world.getEntityFromUuid(entry.getKey());
            int remaining = entry.getValue() - 1;
            if (remaining <= 0 || entity != null && !this.canTarget(entity)) {
                entries.remove();
                continue;
            }
            entry.setValue(remaining);
        }
        this.syncAnger();
    }

    private void syncAnger() {
        int maximum = 0;
        for (int value : this.anger.values()) {
            maximum = Math.max(maximum, value);
        }
        this.dataManager.set(ANGER, maximum);
    }

    private boolean validAttackTarget(@Nullable EntityLivingBase target) {
        return this.canTarget((Entity)target) && this.anger.getOrDefault(target.getUniqueID(), 0) >= 80 && this.getDistanceSq((Entity)target) <= 1600.0;
    }

    @Nullable
    private EntityLivingBase angryTarget(WorldServer world) {
        EntityLivingBase best = null;
        int highest = 79;
        for (Map.Entry<UUID, Integer> entry : this.anger.entrySet()) {
            Entity entity;
            if (entry.getValue() < 80 || !this.canTarget(entity = world.getEntityFromUuid(entry.getKey())) || this.getDistanceSq(entity) > 1600.0) continue;
            boolean player = entity instanceof EntityPlayer;
            boolean bestPlayer = best instanceof EntityPlayer;
            if (best != null && (!player || bestPlayer) && (player != bestPlayer || entry.getValue() <= highest)) continue;
            highest = entry.getValue();
            best = (EntityLivingBase)entity;
        }
        return best;
    }

    private void hear(WorldServer world, SculkVibrationQueue.Signal signal, long now) {
        this.vibrationReady = now + 40L;
        world.setEntityState((Entity)this, (byte)61);
        this.playSound(WildSounds.WARDEN_TENDRIL_CLICKS, 5.0f, this.getSoundPitch());
        Entity heard = signal.source(world);
        BlockPos suspicious = new BlockPos(signal.origin);
        if (signal.event == WildVibrations.Event.PROJECTILE_LAND) {
            if (this.canTarget(heard) && this.getDistanceSq(heard) < 900.0) {
                boolean repeated = now < this.recentProjectileEnds;
                this.addAnger(heard, repeated ? 35 : 10);
                if (repeated) {
                    suspicious = heard.getPosition();
                }
            }
            this.recentProjectileEnds = now + 100L;
        } else {
            this.addAnger(heard, 35);
        }
        if (this.getAttackTarget() == null && this.getAngerLevel() < 80) {
            this.remember(suspicious, now);
        }
    }

    private void remember(BlockPos pos, long now) {
        if (!this.world.getWorldBorder().contains(pos)) {
            return;
        }
        this.disturbance = pos.toImmutable();
        this.disturbanceEnds = now + 100L;
        this.digReady = now + 1200L;
        this.nextWalk = now;
    }

    @Override
    public BlockPos vibrationPosition() {
        return new BlockPos(this.posX, this.posY + (double)this.getEyeHeight(), this.posZ);
    }

    @Override
    public int vibrationRadius() {
        return 16;
    }

    @Override
    public boolean canTriggerAvoidVibration() {
        return this.isEntityAlive() && this.vibrations.canReceive();
    }

    @Override
    public boolean accepts(WildVibrations.Event event, int frequency, BlockPos origin, @Nullable Entity source) {
        return event != WildVibrations.Event.FLAP && this.isEntityAlive() && !this.isAIDisabled() && !this.isBurrowing() && this.world.getTotalWorldTime() >= this.vibrationReady && this.vibrations.canReceive() && this.world.getWorldBorder().contains(origin) && (!(source instanceof EntityLivingBase) || this.canTarget(source));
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

    public void onUpdate() {
        super.onUpdate();
        if (!this.world.isRemote || !this.isEntityAlive()) {
            return;
        }
        int heartbeatInterval = 40 - MathHelper.floor((float)(30.0f * Math.min(1.0f, (float)this.getAngerLevel() / 80.0f)));
        if (this.ticksExisted % heartbeatInterval == 0) {
            this.heartAnimation = 10;
            if (!this.isSilent()) {
                this.world.playSound(this.posX, this.posY, this.posZ, WildSounds.WARDEN_HEARTBEAT, this.getSoundCategory(), 5.0f, this.getSoundPitch(), false);
            }
        }
        this.previousHeartAnimation = this.heartAnimation;
        this.previousTendrilAnimation = this.tendrilAnimation;
        if (this.heartAnimation > 0) {
            --this.heartAnimation;
        }
        if (this.tendrilAnimation > 0) {
            --this.tendrilAnimation;
        }
        if (this.isBurrowing() && this.getActionAge(0.0f) < 90.0f) {
            this.spawnBurrowingParticles();
        }
    }

    private void spawnBurrowingParticles() {
        IBlockState floor = this.world.getBlockState(new BlockPos(this.posX, this.posY - 0.2, this.posZ));
        if (floor.getRenderType() == EnumBlockRenderType.INVISIBLE) {
            return;
        }
        int stateId = Block.getStateId((IBlockState)floor);
        for (int index = 0; index < 30; ++index) {
            this.world.spawnParticle(EnumParticleTypes.BLOCK_CRACK, this.posX + (this.rand.nextDouble() - 0.5) * 1.4, this.posY, this.posZ + (this.rand.nextDouble() - 0.5) * 1.4, 0.0, 0.0, 0.0, new int[]{stateId});
        }
    }

    public void handleStatusUpdate(byte status) {
        if (status == 61) {
            this.tendrilAnimation = 10;
        } else {
            super.handleStatusUpdate(status);
        }
    }

    public float getTendrilAnimation(float partialTicks) {
        return ((float)this.previousTendrilAnimation + (float)(this.tendrilAnimation - this.previousTendrilAnimation) * partialTicks) * 0.1f;
    }

    public int getAngerLevel() {
        return (Integer)this.dataManager.get(ANGER);
    }

    public float getHeartAnimation(float partialTicks) {
        return ((float)this.previousHeartAnimation + (float)(this.heartAnimation - this.previousHeartAnimation) * partialTicks) * 0.1f;
    }

    public Action getAction() {
        return Action.VALUES[(Byte)this.dataManager.get(ACTION)];
    }

    public float getActionAge(float partialTicks) {
        int elapsed = (int)this.world.getTotalWorldTime() - (Integer)this.dataManager.get(ACTION_START);
        return Math.max(0.0f, (float)elapsed + partialTicks);
    }

    private boolean isBurrowing() {
        Action action = this.getAction();
        return action == Action.EMERGING || action == Action.DIGGING;
    }

    private void begin(Action action, long now) {
        this.dataManager.set(ACTION, ((byte)action.ordinal()));
        this.dataManager.set(ACTION_START, ((int)now));
        long l = this.actionEnds = action == Action.IDLE ? 0L : now + (long)action.duration;
        if (action == Action.SONIC) {
            this.sonicReleased = false;
        }
        this.updateBodySize();
        if (action != Action.IDLE && action != Action.MELEE) {
            this.getNavigator().clearPath();
        }
    }

    public void notifyDataManagerChange(DataParameter<?> parameter) {
        super.notifyDataManagerChange(parameter);
        if (ACTION.equals(parameter)) {
            this.updateBodySize();
        }
    }

    private void updateBodySize() {
        this.setSize(0.9f, this.isBurrowing() ? 1.0f : 2.9f);
    }

    public boolean canBePushed() {
        return !this.isBurrowing() && super.canBePushed();
    }

    public boolean startRiding(Entity vehicle, boolean force) {
        return false;
    }

    public float getEyeHeight() {
        return this.isBurrowing() ? 0.85f : 2.5f;
    }

    protected ResourceLocation getLootTable() {
        return WildLootTables.WARDEN;
    }

    protected SoundEvent getAmbientSound() {
        if (this.getAction() != Action.IDLE) {
            return null;
        }
        return this.getAngerLevel() >= 80 ? WildSounds.WARDEN_ANGRY : (this.getAngerLevel() >= 40 ? WildSounds.WARDEN_LISTENING_ANGRY : WildSounds.WARDEN_AMBIENT);
    }

    protected SoundEvent getHurtSound(DamageSource source) {
        return WildSounds.WARDEN_HURT;
    }

    protected SoundEvent getDeathSound() {
        return WildSounds.WARDEN_DEATH;
    }

    protected void playStepSound(BlockPos pos, Block block) {
        if (!this.isBurrowing()) {
            this.playSound(WildSounds.WARDEN_STEP, 1.0f, 1.0f);
        }
    }

    public void writeEntityToNBT(NBTTagCompound tag) {
        super.writeEntityToNBT(tag);
        tag.setLong("DigReady", this.digReady);
        tag.setLong("SniffReady", this.sniffReady);
        tag.setLong("VibrationReady", this.vibrationReady);
        tag.setLong("RecentProjectileEnds", this.recentProjectileEnds);
        tag.setLong("SonicReady", this.sonicReady);
        tag.setBoolean("SonicReleased", this.sonicReleased);
        if (this.attackTargetId != null) {
            tag.setUniqueId("AttackTarget", this.attackTargetId);
        }
        tag.setLong("ActionEnds", this.actionEnds);
        tag.setInteger("ActionStart", ((Integer)this.dataManager.get(ACTION_START)).intValue());
        tag.setString("Action", this.getAction().name());
        if (this.disturbance != null) {
            tag.setLong("Disturbance", this.disturbance.toLong());
            tag.setLong("DisturbanceEnds", this.disturbanceEnds);
        }
        NBTTagList suspects = new NBTTagList();
        for (Map.Entry<UUID, Integer> entry : this.anger.entrySet()) {
            NBTTagCompound suspect = new NBTTagCompound();
            suspect.setUniqueId("Id", entry.getKey());
            suspect.setInteger("Anger", entry.getValue().intValue());
            suspects.appendTag((NBTBase)suspect);
        }
        tag.setTag("Suspects", (NBTBase)suspects);
        tag.setTag("Vibrations", (NBTBase)this.vibrations.write());
    }

    public void readEntityFromNBT(NBTTagCompound tag) {
        super.readEntityFromNBT(tag);
        if (tag.hasKey("DigReady")) {
            this.digReady = tag.getLong("DigReady");
        }
        if (tag.hasKey("SniffReady")) {
            this.sniffReady = tag.getLong("SniffReady");
        }
        this.vibrationReady = tag.getLong("VibrationReady");
        this.recentProjectileEnds = tag.getLong("RecentProjectileEnds");
        this.sonicReady = tag.getLong("SonicReady");
        this.sonicReleased = tag.getBoolean("SonicReleased");
        this.attackTargetId = tag.hasUniqueId("AttackTarget") ? tag.getUniqueId("AttackTarget") : null;
        this.actionEnds = tag.getLong("ActionEnds");
        this.dataManager.set(ACTION, ((byte)Action.read(tag.getString("Action")).ordinal()));
        this.dataManager.set(ACTION_START, tag.getInteger("ActionStart"));
        this.updateBodySize();
        this.disturbance = tag.hasKey("Disturbance") ? BlockPos.fromLong((long)tag.getLong("Disturbance")) : null;
        this.disturbanceEnds = tag.getLong("DisturbanceEnds");
        this.anger.clear();
        NBTTagList suspects = tag.getTagList("Suspects", 10);
        for (int index = 0; index < suspects.tagCount(); ++index) {
            NBTTagCompound suspect = suspects.getCompoundTagAt(index);
            if (!suspect.hasUniqueId("Id") || suspect.getInteger("Anger") <= 0) continue;
            this.anger.put(suspect.getUniqueId("Id"), Math.min(150, suspect.getInteger("Anger")));
        }
        this.syncAnger();
        this.vibrations.read(tag.getCompoundTag("Vibrations"));
    }

    public static enum Action {
        IDLE(0),
        EMERGING(134),
        DIGGING(100),
        SNIFFING(84),
        ROARING(84),
        MELEE(18),
        SONIC(60);

        private static final Action[] VALUES;
        private final int duration;

        private Action(int duration) {
            this.duration = duration;
        }

        private static Action read(String name) {
            for (Action action : VALUES) {
                if (!action.name().equals(name)) continue;
                return action;
            }
            return IDLE;
        }

        static {
            VALUES = Action.values();
        }
    }
}

