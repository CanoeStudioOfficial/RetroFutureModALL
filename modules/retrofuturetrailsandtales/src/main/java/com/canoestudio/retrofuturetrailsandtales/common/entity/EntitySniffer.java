/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.advancements.CriteriaTriggers
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityAgeable
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAILookIdle
 *  net.minecraft.entity.ai.EntityAIPanic
 *  net.minecraft.entity.ai.EntityAISwimming
 *  net.minecraft.entity.ai.EntityAITempt
 *  net.minecraft.entity.ai.EntityAIWanderAvoidWater
 *  net.minecraft.entity.ai.EntityAIWatchClosest
 *  net.minecraft.entity.ai.RandomPositionGenerator
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.item.EntityXPOrb
 *  net.minecraft.entity.passive.EntityAnimal
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.pathfinding.Path
 *  net.minecraft.pathfinding.PathPoint
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.storage.loot.LootContext
 *  net.minecraft.world.storage.loot.LootContext$Builder
 */
package com.canoestudio.retrofuturetrailsandtales.common.entity;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;
import javax.annotation.Nullable;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWanderAvoidWater;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.stats.StatList;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.loot.LootContext;
import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import com.canoestudio.retrofuturetrailsandtales.TrailsAdvancements;
import com.canoestudio.retrofuturetrailsandtales.TrailsItems;
import com.canoestudio.retrofuturetrailsandtales.TrailsLootTables;
import com.canoestudio.retrofuturetrailsandtales.TrailsSounds;
import com.canoestudio.retrofuturetrailsandtales.TrailsVibrations;

public final class EntitySniffer
extends EntityAnimal {
    public static final int BABY_AGE = -48000;
    private static final int DIG_COOLDOWN = 9600;
    private static final int EXPLORED_LIMIT = 21;
    private static final DataParameter<Byte> ACTION = EntityDataManager.createKey(EntitySniffer.class, (DataSerializer)DataSerializers.BYTE);
    private final Deque<DigSite> explored = new ArrayDeque<DigSite>();
    private EntityAITempt temptation;
    private int animationStart;
    private int digCooldown;

    public EntitySniffer(World world) {
        super(world);
        this.setScaleForAge(false);
        this.stepHeight = 1.0f;
    }

    protected void entityInit() {
        super.entityInit();
        this.dataManager.register(ACTION, ((byte)Action.IDLE.ordinal()));
    }

    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(14.0);
        this.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.1);
    }

    protected void initEntityAI() {
        this.temptation = new EntityAITempt((EntityCreature)this, 1.25, TrailsItems.TORCHFLOWER_SEEDS, false);
        this.tasks.addTask(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.tasks.addTask(1, (EntityAIBase)new EntityAIPanic((EntityCreature)this, 2.0));
        this.tasks.addTask(2, (EntityAIBase)new MateGoal());
        this.tasks.addTask(3, (EntityAIBase)this.temptation);
        this.tasks.addTask(4, (EntityAIBase)new ForageGoal());
        this.tasks.addTask(5, (EntityAIBase)new EntityAIWanderAvoidWater((EntityCreature)this, 1.0));
        this.tasks.addTask(6, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityPlayer.class, 6.0f));
        this.tasks.addTask(7, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
    }

    public void setScaleForAge(boolean child) {
        this.setSize(1.9f, this.getAction() == Action.DIGGING ? 1.35f : 1.75f);
        super.setScaleForAge(child);
    }

    public float getEyeHeight() {
        float eyeHeight = this.getAction() == Action.DIGGING ? 0.81f : 1.05f;
        return this.isChild() ? eyeHeight * 0.5f : eyeHeight;
    }

    public boolean isBreedingItem(ItemStack stack) {
        return stack.getItem() == TrailsItems.TORCHFLOWER_SEEDS;
    }

    public EntitySniffer createChild(EntityAgeable mate) {
        EntitySniffer child = new EntitySniffer(this.world);
        child.setGrowingAge(-48000);
        return child;
    }

    public boolean processInteract(EntityPlayer player, EnumHand hand) {
        boolean feeding = this.isBreedingItem(player.getHeldItem(hand)) && (this.isChild() || this.getGrowingAge() == 0 && !this.isInLove());
        boolean interacted = super.processInteract(player, hand);
        if (interacted && feeding && !this.world.isRemote) {
            this.playSound(TrailsSounds.SNIFFER_EAT, 1.0f, this.getSoundPitch());
            if (this.isChild() && player instanceof EntityPlayerMP) {
                TrailsAdvancements.FEED_SNIFFLET.trigger((EntityPlayerMP)player);
            }
        }
        return interacted;
    }

    protected SoundEvent getAmbientSound() {
        return this.getAction() == Action.IDLE ? TrailsSounds.SNIFFER_IDLE : null;
    }

    protected SoundEvent getHurtSound(DamageSource source) {
        return TrailsSounds.SNIFFER_HURT;
    }

    protected SoundEvent getDeathSound() {
        return TrailsSounds.SNIFFER_DEATH;
    }

    protected void playStepSound(BlockPos pos, Block block) {
        this.playSound(TrailsSounds.SNIFFER_STEP, 0.15f, 1.0f);
    }

    public Action getAction() {
        return Action.VALUES[(Byte)this.dataManager.get(ACTION)];
    }

    public float getActionTicks(float partialTicks) {
        return (float)(this.ticksExisted - this.animationStart) + partialTicks;
    }

    public void notifyDataManagerChange(DataParameter<?> parameter) {
        super.notifyDataManagerChange(parameter);
        if (ACTION.equals(parameter)) {
            this.animationStart = this.ticksExisted;
            this.setScaleForAge(this.isChild());
        }
    }

    public void onLivingUpdate() {
        if (!this.world.isRemote && this.digCooldown > 0) {
            --this.digCooldown;
        }
        super.onLivingUpdate();
        if (this.world.isRemote && this.getAction() == Action.DIGGING) {
            this.showDiggingParticles();
        }
    }

    private void showDiggingParticles() {
        float elapsed = this.getActionTicks(0.0f);
        if (elapsed <= 34.0f || elapsed >= 120.0f) {
            return;
        }
        BlockPos ground = this.headGround();
        IBlockState state = this.world.getBlockState(ground);
        int stateId = Block.getStateId((IBlockState)state);
        for (int count = 0; count < 30; ++count) {
            this.world.spawnParticle(EnumParticleTypes.BLOCK_CRACK, (double)ground.getX() + 0.5, (double)ground.getY() + 0.85, (double)ground.getZ() + 0.5, (this.rand.nextDouble() - 0.5) * 0.2, 0.0, (this.rand.nextDouble() - 0.5) * 0.2, new int[]{stateId});
        }
    }

    private BlockPos headGround() {
        float radians = this.renderYawOffset * (float)Math.PI / 180.0f;
        return new BlockPos(this.posX - (double)MathHelper.sin((float)radians) * 2.25, this.posY + 0.2, this.posZ + (double)MathHelper.cos((float)radians) * 2.25).down();
    }

    private boolean canDig(BlockPos pos) {
        if (!this.world.isBlockLoaded(pos) || !this.world.getWorldBorder().contains(pos)) {
            return false;
        }
        IBlockState state = this.world.getBlockState(pos);
        Block block = state.getBlock();
        if (block != Blocks.GRASS && block != Blocks.DIRT
                && block != RFCBlocks.ROOTED_DIRT
                && block != RFCBlocks.MOSS_BLOCK
                && !isWildMud(block)) {
            return false;
        }
        for (DigSite site : this.explored) {
            if (site.dimension != this.dimension || !site.pos.equals(pos)) continue;
            return false;
        }
        return true;
    }

    private static boolean isWildMud(Block block) {
        if (block.getRegistryName() == null
                || !"retrofuturethewildupdate".equals(
                block.getRegistryName().getNamespace())) {
            return false;
        }
        String path = block.getRegistryName().getPath();
        return "mud".equals(path)
                || "muddy_mangrove_roots".equals(path);
    }

    private void uncoverSeeds(BlockPos pos) {
        WorldServer server = (WorldServer)this.world;
        LootContext context = new LootContext.Builder(server).withLootedEntity((Entity)this).build();
        for (ItemStack loot : server.getLootTableManager().getLootTableFromLocation(TrailsLootTables.SNIFFER_DIGGING).generateLootForPools(this.rand, context)) {
            EntityItem item = new EntityItem(this.world, (double)pos.getX(), (double)pos.getY() + 1.0, (double)pos.getZ(), loot);
            item.setDefaultPickupDelay();
            this.world.spawnEntity((Entity)item);
        }
        this.playSound(TrailsSounds.SNIFFER_DROP_SEED, 1.0f, 1.0f);
    }

    private void rememberDigSite(BlockPos pos) {
        this.explored.addFirst(new DigSite(this.dimension, pos));
        if (this.explored.size() > 21) {
            this.explored.removeLast();
        }
    }

    public void writeEntityToNBT(NBTTagCompound data) {
        super.writeEntityToNBT(data);
        data.setInteger("DigCooldown", this.digCooldown);
        NBTTagList sites = new NBTTagList();
        for (DigSite site : this.explored) {
            NBTTagCompound entry = new NBTTagCompound();
            entry.setInteger("Dimension", site.dimension);
            entry.setLong("Position", site.pos.toLong());
            sites.appendTag((NBTBase)entry);
        }
        data.setTag("ExploredSites", (NBTBase)sites);
    }

    public void readEntityFromNBT(NBTTagCompound data) {
        super.readEntityFromNBT(data);
        this.digCooldown = MathHelper.clamp((int)data.getInteger("DigCooldown"), (int)0, (int)9600);
        this.explored.clear();
        NBTTagList sites = data.getTagList("ExploredSites", 10);
        for (int index = 0; index < Math.min(sites.tagCount(), 21); ++index) {
            NBTTagCompound entry = sites.getCompoundTagAt(index);
            this.explored.addLast(new DigSite(entry.getInteger("Dimension"), BlockPos.fromLong((long)entry.getLong("Position"))));
        }
    }

    private final class ForageGoal
    extends EntityAIBase {
        private int nextAttempt;
        private int phaseTicks;
        private int duration;
        private BlockPos digGround;

        private ForageGoal() {
            this.setMutexBits(3);
        }

        private boolean canForage() {
            return !EntitySniffer.this.isInWater() && !EntitySniffer.this.isInLove() && !EntitySniffer.this.isRiding() && !EntitySniffer.this.isBeingRidden() && !EntitySniffer.this.getLeashed() && !EntitySniffer.this.temptation.isRunning() && !EntitySniffer.this.isBurning() && EntitySniffer.this.hurtTime == 0;
        }

        public boolean shouldExecute() {
            return EntitySniffer.this.ticksExisted >= this.nextAttempt && EntitySniffer.this.onGround && this.canForage() && EntitySniffer.this.rand.nextInt(20) == 0;
        }

        public boolean shouldContinueExecuting() {
            return EntitySniffer.this.getAction() != Action.IDLE && this.canForage();
        }

        public void startExecuting() {
            EntitySniffer.this.getNavigator().clearPath();
            if (!EntitySniffer.this.isChild() && EntitySniffer.this.digCooldown == 0 && EntitySniffer.this.rand.nextBoolean()) {
                this.transition(Action.SNIFFING, 40 + EntitySniffer.this.rand.nextInt(41), TrailsSounds.SNIFFER_SNIFFING);
            } else {
                this.transition(Action.SCENTING, 40 + EntitySniffer.this.rand.nextInt(41), TrailsSounds.SNIFFER_SCENTING);
            }
        }

        public void updateTask() {
            ++this.phaseTicks;
            switch (EntitySniffer.this.getAction()) {
                case SNIFFING: {
                    if (this.phaseTicks < this.duration) break;
                    this.beginSearch();
                    break;
                }
                case SEARCHING: {
                    if (this.phaseTicks % 40 == 1) {
                        EntitySniffer.this.playSound(TrailsSounds.SNIFFER_SEARCHING, 1.0f, 1.0f);
                    }
                    if (EntitySniffer.this.getNavigator().noPath() && EntitySniffer.this.onGround) {
                        this.digGround = EntitySniffer.this.headGround();
                        if (EntitySniffer.this.canDig(this.digGround)) {
                            this.transition(Action.DIGGING, 160 + EntitySniffer.this.rand.nextInt(21), TrailsSounds.SNIFFER_DIGGING);
                            break;
                        }
                        this.transition(Action.IDLE, 0, null);
                        break;
                    }
                    if (this.phaseTicks < this.duration) break;
                    this.transition(Action.IDLE, 0, null);
                    break;
                }
                case DIGGING: {
                    if (!(EntitySniffer.this.onGround && this.digGround.equals(EntitySniffer.this.headGround()) && EntitySniffer.this.canDig(this.digGround))) {
                        this.transition(Action.IDLE, 0, null);
                    } else if (this.phaseTicks == 120) {
                        EntitySniffer.this.uncoverSeeds(this.digGround);
                    } else if (this.phaseTicks >= this.duration) {
                        EntitySniffer.this.digCooldown = 9600;
                        this.transition(Action.RISING, 40, TrailsSounds.SNIFFER_DIGGING_STOP);
                    } else if (this.phaseTicks > 34 && this.phaseTicks < 120 && this.phaseTicks % 10 == 0) {
                        IBlockState ground = EntitySniffer.this.world.getBlockState(this.digGround);
                        EntitySniffer.this.playSound(ground.getBlock().getSoundType(ground, EntitySniffer.this.world, this.digGround, (Entity)EntitySniffer.this).getHitSound(), 0.5f, 0.5f);
                    }
                    if (EntitySniffer.this.getAction() != Action.DIGGING || this.phaseTicks % 10 != 0) break;
                    TrailsVibrations.emit(EntitySniffer.this.world, TrailsVibrations.Event.ENTITY_ACTION, this.digGround.up(), (Entity)EntitySniffer.this, null);
                    break;
                }
                case RISING: {
                    if (this.phaseTicks < this.duration) break;
                    EntitySniffer.this.rememberDigSite(new BlockPos(EntitySniffer.this.posX, EntitySniffer.this.posY - 0.2, EntitySniffer.this.posZ));
                    this.transition(Action.HAPPY, 40 + EntitySniffer.this.rand.nextInt(61), TrailsSounds.SNIFFER_HAPPY);
                    break;
                }
                case SCENTING: 
                case HAPPY: {
                    if (this.phaseTicks < this.duration) break;
                    this.transition(Action.IDLE, 0, null);
                    break;
                }
            }
        }

        private void beginSearch() {
            for (int attempt = 0; attempt < 5; ++attempt) {
                PathPoint end;
                Path path;
                BlockPos pos;
                Vec3d target = RandomPositionGenerator.findRandomTarget((EntityCreature)EntitySniffer.this, (int)(10 + 2 * attempt), (int)3);
                if (target == null || !EntitySniffer.this.canDig((pos = new BlockPos(target)).down()) || (path = EntitySniffer.this.getNavigator().getPathToPos(pos)) == null || (end = path.getFinalPathPoint()) == null || !pos.equals(new BlockPos(end.x, end.y, end.z)) || !EntitySniffer.this.getNavigator().setPath(path, 1.25)) continue;
                this.transition(Action.SEARCHING, 600, null);
                return;
            }
            this.transition(Action.IDLE, 0, null);
        }

        private void transition(Action action, int length, @Nullable SoundEvent sound) {
            EntitySniffer.this.dataManager.set(ACTION, ((byte)action.ordinal()));
            this.phaseTicks = 0;
            this.duration = length;
            if (sound != null) {
                EntitySniffer.this.playSound(sound, 1.0f, EntitySniffer.this.isChild() ? 1.3f : 1.0f);
            }
        }

        public void resetTask() {
            EntitySniffer.this.getNavigator().clearPath();
            this.digGround = null;
            this.nextAttempt = EntitySniffer.this.ticksExisted + 40 + EntitySniffer.this.rand.nextInt(61);
            this.transition(Action.IDLE, 0, null);
        }
    }

    private final class MateGoal
    extends EntityAIBase {
        private EntitySniffer mate;
        private int courtship;

        private MateGoal() {
            this.setMutexBits(3);
        }

        public boolean shouldExecute() {
            if (!EntitySniffer.this.isInLove()) {
                return false;
            }
            this.mate = EntitySniffer.this.world.getEntitiesWithinAABB(EntitySniffer.class, EntitySniffer.this.getEntityBoundingBox().grow(8.0), arg_0 -> ((EntitySniffer)EntitySniffer.this).canMateWith(arg_0)).stream().min(Comparator.comparingDouble(arg_0 -> ((EntitySniffer)EntitySniffer.this).getDistanceSq(arg_0))).orElse(null);
            return this.mate != null;
        }

        public boolean shouldContinueExecuting() {
            return this.mate.isEntityAlive() && EntitySniffer.this.canMateWith(this.mate) && this.courtship < 60;
        }

        public void updateTask() {
            EntityPlayerMP player;
            EntitySniffer.this.getLookHelper().setLookPositionWithEntity((Entity)this.mate, 10.0f, (float)EntitySniffer.this.getVerticalFaceSpeed());
            EntitySniffer.this.getNavigator().tryMoveToEntityLiving((Entity)this.mate, 1.0);
            if (++this.courtship != 60 || EntitySniffer.this.getDistanceSq((Entity)this.mate) >= 9.0) {
                return;
            }
            EntityPlayerMP entityPlayerMP = player = EntitySniffer.this.getLoveCause() != null ? EntitySniffer.this.getLoveCause() : this.mate.getLoveCause();
            if (player != null) {
                player.addStat(StatList.ANIMALS_BRED);
                CriteriaTriggers.BRED_ANIMALS.trigger(player, (EntityAnimal)EntitySniffer.this, (EntityAnimal)this.mate, null);
            }
            EntitySniffer.this.setGrowingAge(6000);
            this.mate.setGrowingAge(6000);
            EntitySniffer.this.resetInLove();
            this.mate.resetInLove();
            EntitySniffer.this.entityDropItem(new ItemStack(TrailsItems.SNIFFER_EGG), 0.0f);
            EntitySniffer.this.playSound(TrailsSounds.SNIFFER_EGG_PLOP, 1.0f, 0.5f + (EntitySniffer.this.rand.nextFloat() - EntitySniffer.this.rand.nextFloat()) * 0.2f);
            EntitySniffer.this.world.setEntityState((Entity)EntitySniffer.this, (byte)18);
            if (EntitySniffer.this.world.getGameRules().getBoolean("doMobLoot")) {
                EntitySniffer.this.world.spawnEntity((Entity)new EntityXPOrb(EntitySniffer.this.world, EntitySniffer.this.posX, EntitySniffer.this.posY, EntitySniffer.this.posZ, 1 + EntitySniffer.this.rand.nextInt(7)));
            }
        }

        public void resetTask() {
            this.mate = null;
            this.courtship = 0;
        }
    }

    private static final class DigSite {
        private final int dimension;
        private final BlockPos pos;

        private DigSite(int dimension, BlockPos pos) {
            this.dimension = dimension;
            this.pos = pos;
        }
    }

    public static enum Action {
        IDLE,
        SCENTING,
        SNIFFING,
        SEARCHING,
        DIGGING,
        RISING,
        HAPPY;

        private static final Action[] VALUES;

        static {
            VALUES = Action.values();
        }
    }
}

