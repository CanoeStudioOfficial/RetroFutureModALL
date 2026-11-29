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
 *  net.minecraft.entity.IEntityLivingData
 *  net.minecraft.entity.MoverType
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAILookIdle
 *  net.minecraft.entity.ai.EntityAIPanic
 *  net.minecraft.entity.ai.EntityAITempt
 *  net.minecraft.entity.ai.EntityAIWander
 *  net.minecraft.entity.item.EntityXPOrb
 *  net.minecraft.entity.monster.EntitySlime
 *  net.minecraft.entity.passive.EntityAnimal
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.pathfinding.PathNavigate
 *  net.minecraft.pathfinding.PathNavigateGround
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.DifficultyInstance
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.biome.Biome
 *  net.minecraftforge.common.BiomeDictionary
 *  net.minecraftforge.common.BiomeDictionary$Type
 */
package com.canoestudio.retrofuturethewildupdate.common.entity;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.stats.StatList;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import com.canoestudio.retrofuturethewildupdate.WildLootTables;
import com.canoestudio.retrofuturethewildupdate.WildBlocks;
import com.canoestudio.retrofuturethewildupdate.WildSounds;

public final class EntityFrog
extends EntityAnimal {
    public static final int IDLE = 0;
    public static final int CROAK = 1;
    public static final int TONGUE = 2;
    public static final int JUMP = 3;
    private static final DataParameter<Byte> VARIANT = EntityDataManager.createKey(EntityFrog.class, (DataSerializer)DataSerializers.BYTE);
    private static final DataParameter<Byte> ACTION = EntityDataManager.createKey(EntityFrog.class, (DataSerializer)DataSerializers.BYTE);
    private static final Set<String> COLD_BIOMES = new HashSet<String>(Arrays.asList("ice_flats", "ice_mountains", "mutated_ice_flats", "cold_beach", "cold_taiga", "cold_taiga_hills", "mutated_cold_taiga", "frozen_river", "frozen_ocean", "snowy_plains", "snowy_taiga", "ice_spikes", "snowy_beach", "deep_frozen_ocean", "snowy_slopes", "frozen_peaks", "jagged_peaks", "grove", "deep_dark", "ice_caves"));
    private boolean pregnant;
    private int actionUntil;
    private int animationStart;
    private int idleSwimStart = -1;
    private int jumpCooldown;

    public EntityFrog(World world) {
        super(world);
        this.setSize(0.5f, 0.5f);
        this.stepHeight = 1.0f;
        this.jumpCooldown = 100 + this.rand.nextInt(41);
    }

    protected void entityInit() {
        super.entityInit();
        this.dataManager.register(VARIANT, ((byte)Variant.TEMPERATE.ordinal()));
        this.dataManager.register(ACTION, (byte) 0);
    }

    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(10.0);
        this.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.25);
    }

    protected void initEntityAI() {
        this.tasks.addTask(0, (EntityAIBase)new EntityAIPanic((EntityCreature)this, 1.6));
        this.tasks.addTask(1, (EntityAIBase)new MateGoal());
        this.tasks.addTask(2, (EntityAIBase)new LaySpawnGoal());
        this.tasks.addTask(3, (EntityAIBase)new EntityAITempt((EntityCreature)this, 1.25, Items.SLIME_BALL, false));
        this.tasks.addTask(4, (EntityAIBase)new HuntGoal());
        this.tasks.addTask(5, (EntityAIBase)new LongJumpGoal());
        this.tasks.addTask(6, (EntityAIBase)new EntityAIWander((EntityCreature)this, 1.0));
        this.tasks.addTask(7, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
    }

    protected PathNavigate createNavigator(World world) {
        PathNavigateGround navigator = new PathNavigateGround((EntityLiving)this, world);
        navigator.setCanSwim(true);
        return navigator;
    }

    public void travel(float strafe, float vertical, float forward) {
        if (this.isServerWorld() && this.isInWater()) {
            this.moveRelative(strafe, vertical, forward, 0.025f);
            this.move(MoverType.SELF, this.motionX, this.motionY, this.motionZ);
            this.motionX *= 0.9;
            this.motionY *= 0.9;
            this.motionZ *= 0.9;
        } else {
            super.travel(strafe, vertical, forward);
        }
    }

    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.world.isRemote) {
            if (this.isInWater() && this.limbSwingAmount <= 1.0E-5f) {
                if (this.idleSwimStart < 0) {
                    this.idleSwimStart = this.ticksExisted;
                }
            } else {
                this.idleSwimStart = -1;
            }
            return;
        }
        if (this.jumpCooldown > 0 && this.onGround && !this.isInWater()) {
            --this.jumpCooldown;
        }
        if (this.getFrogAction() != 0 && this.ticksExisted >= this.actionUntil) {
            this.dataManager.set(ACTION, (byte) 0);
        } else if (this.getFrogAction() == 3 && (this.onGround || this.isInWater()) && this.ticksExisted - this.animationStart > 3) {
            this.dataManager.set(ACTION, (byte) 0);
            this.playSound(WildSounds.FROG_STEP, 1.0f, 1.0f);
        }
    }

    public boolean canBreatheUnderwater() {
        return true;
    }

    public void fall(float distance, float multiplier) {
        super.fall(Math.max(0.0f, distance - 5.0f), multiplier);
    }

    public float getEyeHeight() {
        return 0.375f;
    }

    public boolean isBreedingItem(ItemStack stack) {
        return stack.getItem() == Items.SLIME_BALL;
    }

    public boolean canMateWith(EntityAnimal other) {
        return !this.pregnant && other instanceof EntityFrog && !((EntityFrog)other).pregnant && super.canMateWith(other);
    }

    public EntityFrog createChild(EntityAgeable mate) {
        return null;
    }

    public boolean getCanSpawnHere() {
        Block floor = this.world.getBlockState(this.getPosition().down()).getBlock();
        return (floor == Blocks.GRASS || floor == WildBlocks.MUD || floor == WildBlocks.MANGROVE_ROOTS || floor == WildBlocks.MUDDY_MANGROVE_ROOTS) && this.world.getLight(this.getPosition()) > 8;
    }

    @Nullable
    public IEntityLivingData onInitialSpawn(DifficultyInstance difficulty, @Nullable IEntityLivingData spawnData) {
        this.setVariant(Variant.forBiome(this.world.getBiome(this.getPosition())));
        return super.onInitialSpawn(difficulty, spawnData);
    }

    public void notifyDataManagerChange(DataParameter<?> parameter) {
        super.notifyDataManagerChange(parameter);
        if (ACTION.equals(parameter)) {
            this.animationStart = this.ticksExisted;
        }
    }

    private void startAction(int action, int duration) {
        this.actionUntil = this.ticksExisted + duration;
        this.dataManager.set(ACTION, ((byte)action));
    }

    public int getFrogAction() {
        return ((Byte)this.dataManager.get(ACTION)).byteValue();
    }

    public float getActionTicks(float partialTicks) {
        return (float)(this.ticksExisted - this.animationStart) + partialTicks;
    }

    public float getIdleSwimTicks(float partialTicks) {
        return this.idleSwimStart < 0 ? -1.0f : (float)(this.ticksExisted - this.idleSwimStart) + partialTicks;
    }

    public Variant getVariant() {
        return Variant.values()[(Byte)this.dataManager.get(VARIANT)];
    }

    public void setVariant(Variant variant) {
        this.dataManager.set(VARIANT, ((byte)variant.ordinal()));
    }

    public void writeEntityToNBT(NBTTagCompound data) {
        super.writeEntityToNBT(data);
        data.setString("Variant", this.getVariant().id);
        data.setBoolean("IsPregnant", this.pregnant);
    }

    public void readEntityFromNBT(NBTTagCompound data) {
        super.readEntityFromNBT(data);
        this.setVariant(Variant.byName(data.getString("Variant")));
        this.pregnant = data.getBoolean("IsPregnant");
    }

    protected ResourceLocation getLootTable() {
        return WildLootTables.FROG;
    }

    public void playLivingSound() {
        if (!this.isInWater() && this.onGround && this.getFrogAction() == 0 && this.getNavigator().noPath()) {
            this.startAction(1, 60);
            super.playLivingSound();
        }
    }

    protected SoundEvent getAmbientSound() {
        return WildSounds.FROG_AMBIENT;
    }

    protected SoundEvent getDeathSound() {
        return WildSounds.FROG_DEATH;
    }

    protected SoundEvent getHurtSound(DamageSource source) {
        return WildSounds.FROG_HURT;
    }

    protected void playStepSound(BlockPos pos, Block block) {
        this.playSound(WildSounds.FROG_STEP, 0.15f, 1.0f);
    }

    private final class LongJumpGoal
    extends EntityAIBase {
        private Vec3d launch;

        private LongJumpGoal() {
            this.setMutexBits(3);
        }

        public boolean shouldExecute() {
            if (EntityFrog.this.jumpCooldown > 0 || !EntityFrog.this.onGround || EntityFrog.this.isInWater() || EntityFrog.this.isInLava() || EntityFrog.this.isInLove() || EntityFrog.this.pregnant || EntityFrog.this.getFrogAction() == 2 || EntityFrog.this.world.getBlockState(EntityFrog.this.getPosition().down()).getBlock() == WildBlocks.HONEY_BLOCK) {
                return false;
            }
            EntityFrog.this.jumpCooldown = 100 + EntityFrog.this.rand.nextInt(41);
            BlockPos origin = EntityFrog.this.getPosition();
            for (int attempt = 0; attempt < 16; ++attempt) {
                BlockPos landing = origin.add(EntityFrog.this.rand.nextInt(9) - 4, EntityFrog.this.rand.nextInt(5) - 2, EntityFrog.this.rand.nextInt(9) - 4);
                if (origin.distanceSq((Vec3i)landing) < 4.0 || !EntityFrog.this.world.isBlockLoaded(landing) || !EntityFrog.this.world.isAirBlock(landing) || !EntityFrog.this.world.isSideSolid(landing.down(), EnumFacing.UP)) continue;
                double vertical = (double)landing.getY() - EntityFrog.this.posY;
                double rise = Math.max(1.2, vertical + 0.6);
                double velocity = Math.sqrt(rise * 0.16);
                double duration = (velocity + Math.sqrt(velocity * velocity - 0.16 * vertical)) / 0.08;
                double horizontalX = ((double)landing.getX() + 0.5 - EntityFrog.this.posX) / duration;
                double horizontalZ = ((double)landing.getZ() + 0.5 - EntityFrog.this.posZ) / duration;
                AxisAlignedBB bounds = EntityFrog.this.getEntityBoundingBox();
                boolean clear = true;
                int frame = 1;
                while ((double)frame < duration) {
                    if (!EntityFrog.this.world.getCollisionBoxes((Entity)EntityFrog.this, bounds.offset(horizontalX * (double)frame, velocity * (double)frame - 0.04 * (double)frame * (double)frame, horizontalZ * (double)frame)).isEmpty()) {
                        clear = false;
                        break;
                    }
                    ++frame;
                }
                if (!clear) continue;
                this.launch = new Vec3d(horizontalX * 1.12, velocity, horizontalZ * 1.12);
                return true;
            }
            return false;
        }

        public void startExecuting() {
            EntityFrog.this.getNavigator().clearPath();
            EntityFrog.this.renderYawOffset = EntityFrog.this.rotationYaw = (float)Math.toDegrees(MathHelper.atan2((double)(-this.launch.x), (double)this.launch.z));
            EntityFrog.this.rotationYawHead = EntityFrog.this.rotationYaw;
            EntityFrog.this.motionX = this.launch.x;
            EntityFrog.this.motionY = this.launch.y;
            EntityFrog.this.motionZ = this.launch.z;
            EntityFrog.this.isAirBorne = true;
            EntityFrog.this.startAction(3, 40);
            EntityFrog.this.playSound(WildSounds.FROG_LONG_JUMP, 1.0f, 1.0f);
        }

        public boolean shouldContinueExecuting() {
            return EntityFrog.this.getFrogAction() == 3;
        }
    }

    private final class HuntGoal
    extends EntityAIBase {
        private EntitySlime prey;
        private int cooldown;
        private int time;
        private int tongueTicks;

        private HuntGoal() {
            this.setMutexBits(3);
        }

        public boolean shouldExecute() {
            if (EntityFrog.this.ticksExisted < this.cooldown || EntityFrog.this.isInLove() || EntityFrog.this.pregnant) {
                return false;
            }
            this.cooldown = EntityFrog.this.ticksExisted + 20;
            List<EntitySlime> candidates = EntityFrog.this.world.getEntitiesWithinAABB(
                    EntitySlime.class, EntityFrog.this.getEntityBoundingBox().grow(10.0D),
                    target -> target.isEntityAlive() && target.getSlimeSize() == 1
                            && EntityFrog.this.getDistanceSq(target) <= 100.0D
                            && EntityFrog.this.canEntityBeSeen(target));
            this.prey = candidates.stream()
                    .min(Comparator.comparingDouble(EntityFrog.this::getDistanceSq))
                    .orElse(null);
            return this.prey != null;
        }

        public boolean shouldContinueExecuting() {
            return this.time < 100 && (this.tongueTicks > 0 ? this.tongueTicks < 12 : this.prey.isEntityAlive() && this.prey.getSlimeSize() == 1);
        }

        public void updateTask() {
            ++this.time;
            if (this.tongueTicks == 0) {
                EntityFrog.this.getLookHelper().setLookPositionWithEntity((Entity)this.prey, 45.0f, 45.0f);
                if (EntityFrog.this.getDistanceSq((Entity)this.prey) < 3.0625 && EntityFrog.this.canEntityBeSeen((Entity)this.prey)) {
                    EntityFrog.this.getNavigator().clearPath();
                    EntityFrog.this.startAction(2, 12);
                    EntityFrog.this.playSound(WildSounds.FROG_TONGUE, 2.0f, 1.0f);
                    this.tongueTicks = 1;
                    Vec3d pull = new Vec3d(EntityFrog.this.posX - this.prey.posX, EntityFrog.this.posY - this.prey.posY, EntityFrog.this.posZ - this.prey.posZ).normalize();
                    this.prey.motionX = pull.x * 0.75;
                    this.prey.motionY = pull.y * 0.75;
                    this.prey.motionZ = pull.z * 0.75;
                } else if (this.time % 10 == 1) {
                    EntityFrog.this.getNavigator().tryMoveToEntityLiving((Entity)this.prey, 1.25);
                }
                return;
            }
            if (++this.tongueTicks == 8 && this.prey.isEntityAlive()) {
                EntityFrog.this.playSound(WildSounds.FROG_EAT, 2.0f, 1.0f);
                this.prey.attackEntityFrom(DamageSource.causeMobDamage((EntityLivingBase)EntityFrog.this), 10.0f);
                if (!this.prey.isEntityAlive()) {
                    this.prey.setDead();
                }
            }
        }

        public void resetTask() {
            this.cooldown = EntityFrog.this.ticksExisted + 100;
            this.time = 0;
            this.tongueTicks = 0;
            this.prey = null;
            EntityFrog.this.getNavigator().clearPath();
        }
    }

    private final class LaySpawnGoal
    extends EntityAIBase {
        private BlockPos spawn;
        private int retryAt;
        private int time;

        private LaySpawnGoal() {
            this.setMutexBits(3);
        }

        public boolean shouldExecute() {
            if (!EntityFrog.this.pregnant || EntityFrog.this.ticksExisted < this.retryAt) {
                return false;
            }
            this.retryAt = EntityFrog.this.ticksExisted + 40;
            double bestDistance = Double.MAX_VALUE;
            BlockPos origin = EntityFrog.this.getPosition();
            BlockPos shore = null;
            for (BlockPos candidate : BlockPos.getAllInBoxMutable((BlockPos)origin.add(-8, -2, -8), (BlockPos)origin.add(8, 2, 8))) {
                BlockPos eggs;
                double distance = origin.distanceSq((Vec3i)candidate);
                if (distance >= bestDistance || !EntityFrog.this.world.isBlockLoaded(candidate) || !EntityFrog.this.world.isAirBlock(candidate) || !EntityFrog.this.world.isSideSolid(candidate.down(), EnumFacing.UP) || (eggs = this.findEggPosition(candidate)) == null) continue;
                bestDistance = distance;
                shore = candidate.toImmutable();
                this.spawn = eggs;
            }
            return shore != null && (origin.equals(shore) || EntityFrog.this.getNavigator().tryMoveToXYZ((double)shore.getX() + 0.5, (double)shore.getY(), (double)shore.getZ() + 0.5, 1.0));
        }

        @Nullable
        private BlockPos findEggPosition(BlockPos feet) {
            for (EnumFacing side : EnumFacing.HORIZONTALS) {
                BlockPos water;
                AxisAlignedBB collision;
                BlockPos eggs = feet.offset(side);
                if (!EntityFrog.this.world.isBlockLoaded(eggs) || !WildBlocks.FROGSPAWN.canPlaceBlockAt(EntityFrog.this.world, eggs) || (collision = EntityFrog.this.world.getBlockState(water = eggs.down()).getCollisionBoundingBox((IBlockAccess)EntityFrog.this.world, water)) != Block.NULL_AABB && !(collision.maxY < 1.0)) continue;
                return eggs;
            }
            return null;
        }

        public boolean shouldContinueExecuting() {
            return EntityFrog.this.pregnant && this.time < 160 && WildBlocks.FROGSPAWN.canPlaceBlockAt(EntityFrog.this.world, this.spawn);
        }

        public void updateTask() {
            BlockPos eggs;
            ++this.time;
            if (EntityFrog.this.onGround && !EntityFrog.this.isInWater() && (eggs = this.findEggPosition(EntityFrog.this.getPosition())) != null && EntityFrog.this.world.setBlockState(eggs, WildBlocks.FROGSPAWN.getDefaultState(), 3)) {
                EntityFrog.this.pregnant = false;
                EntityFrog.this.world.playSound(null, EntityFrog.this.posX, EntityFrog.this.posY, EntityFrog.this.posZ, WildSounds.FROG_LAY_SPAWN, SoundCategory.BLOCKS, 1.0f, 1.0f);
            }
        }

        public void resetTask() {
            EntityFrog.this.getNavigator().clearPath();
            this.time = 0;
        }
    }

    private final class MateGoal
    extends EntityAIBase {
        private EntityFrog mate;
        private int courtship;

        private MateGoal() {
            this.setMutexBits(3);
        }

        public boolean shouldExecute() {
            if (!EntityFrog.this.isInLove() || EntityFrog.this.pregnant) {
                return false;
            }
            this.mate = EntityFrog.this.world.getEntitiesWithinAABB(EntityFrog.class, EntityFrog.this.getEntityBoundingBox().grow(8.0), EntityFrog.this::canMateWith).stream().min(Comparator.comparingDouble(arg_0 -> ((EntityFrog)EntityFrog.this).getDistanceSq(arg_0))).orElse(null);
            return this.mate != null;
        }

        public boolean shouldContinueExecuting() {
            return this.mate.isEntityAlive() && EntityFrog.this.canMateWith(this.mate) && this.courtship < 60;
        }

        public void updateTask() {
            EntityFrog.this.getLookHelper().setLookPositionWithEntity((Entity)this.mate, 30.0f, 30.0f);
            EntityFrog.this.getNavigator().tryMoveToEntityLiving((Entity)this.mate, 1.0);
            if (++this.courtship == 60 && EntityFrog.this.getDistanceSq((Entity)this.mate) < 9.0) {
                EntityPlayerMP player;
                EntityPlayerMP entityPlayerMP = player = EntityFrog.this.getLoveCause() == null ? this.mate.getLoveCause() : EntityFrog.this.getLoveCause();
                if (player != null) {
                    player.addStat(StatList.ANIMALS_BRED);
                }
                EntityFrog.this.pregnant = true;
                EntityFrog.this.resetInLove();
                this.mate.resetInLove();
                EntityFrog.this.setGrowingAge(6000);
                this.mate.setGrowingAge(6000);
                ((WorldServer)EntityFrog.this.world).spawnParticle(EnumParticleTypes.HEART, EntityFrog.this.posX, EntityFrog.this.posY + (double)EntityFrog.this.height, EntityFrog.this.posZ, 7, (double)EntityFrog.this.width / 2.0, (double)EntityFrog.this.height / 2.0, (double)EntityFrog.this.width / 2.0, 0.0, new int[0]);
                if (EntityFrog.this.world.getGameRules().getBoolean("doMobLoot")) {
                    EntityFrog.this.world.spawnEntity((Entity)new EntityXPOrb(EntityFrog.this.world, EntityFrog.this.posX, EntityFrog.this.posY, EntityFrog.this.posZ, 1 + EntityFrog.this.rand.nextInt(7)));
                }
            }
        }

        public void resetTask() {
            this.mate = null;
            this.courtship = 0;
        }
    }

    public static enum Variant {
        TEMPERATE("temperate"),
        WARM("warm"),
        COLD("cold");

        public final String id;

        private Variant(String id) {
            this.id = id;
        }

        private static Variant byName(String name) {
            for (Variant variant : Variant.values()) {
                if (!variant.id.equals(name)) continue;
                return variant;
            }
            return TEMPERATE;
        }

        public static Variant forBiome(Biome biome) {
            String name = biome.getRegistryName() == null ? "" : biome.getRegistryName().getPath();
            Set types = BiomeDictionary.getTypes((Biome)biome);
            if (COLD_BIOMES.contains(name) || types.contains(BiomeDictionary.Type.END)) {
                return COLD;
            }
            if ("mangrove_swamp".equals(name) || "warm_ocean".equals(name) || "desert".equals(name) || "desert_hills".equals(name) || "mutated_desert".equals(name) || name.startsWith("mesa") || types.contains(BiomeDictionary.Type.JUNGLE) || types.contains(BiomeDictionary.Type.SAVANNA) || types.contains(BiomeDictionary.Type.NETHER)) {
                return WARM;
            }
            return TEMPERATE;
        }
    }
}

