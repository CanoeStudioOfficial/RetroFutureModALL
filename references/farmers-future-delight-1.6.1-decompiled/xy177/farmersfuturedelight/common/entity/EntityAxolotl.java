/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  javax.annotation.Nullable
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityAgeable
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityList
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.IEntityLivingData
 *  net.minecraft.entity.MoverType
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIAttackMelee
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAIFollowParent
 *  net.minecraft.entity.ai.EntityAIHurtByTarget
 *  net.minecraft.entity.ai.EntityAILookIdle
 *  net.minecraft.entity.ai.EntityAIMate
 *  net.minecraft.entity.ai.EntityAINearestAttackableTarget
 *  net.minecraft.entity.ai.EntityAIWander
 *  net.minecraft.entity.ai.EntityAIWatchClosest
 *  net.minecraft.entity.ai.EntityMoveHelper
 *  net.minecraft.entity.ai.EntityMoveHelper$Action
 *  net.minecraft.entity.monster.EntityGuardian
 *  net.minecraft.entity.passive.EntityAnimal
 *  net.minecraft.entity.passive.EntitySquid
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.init.MobEffects
 *  net.minecraft.item.ItemMonsterPlacer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.pathfinding.Path
 *  net.minecraft.pathfinding.PathNavigateGround
 *  net.minecraft.pathfinding.PathNavigateSwimmer
 *  net.minecraft.pathfinding.PathNodeType
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.DifficultyInstance
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.entity;

import com.google.common.base.Predicate;
import java.util.Locale;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIFollowParent;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.pathfinding.PathNavigateSwimmer;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.entity.EntityAbstractFish;
import xy177.farmersfuturedelight.common.entity.EntityDrowned;
import xy177.farmersfuturedelight.common.entity.EntityGlowSquid;
import xy177.farmersfuturedelight.common.registry.FFDEntities;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.worldgen.MapGenLushCaves;

public class EntityAxolotl
extends EntityAnimal {
    private static final DataParameter<Integer> VARIANT = EntityDataManager.func_187226_a(EntityAxolotl.class, (DataSerializer)DataSerializers.field_187192_b);
    private static final DataParameter<Boolean> PLAYING_DEAD = EntityDataManager.func_187226_a(EntityAxolotl.class, (DataSerializer)DataSerializers.field_187198_h);
    private static final DataParameter<Boolean> FROM_BUCKET = EntityDataManager.func_187226_a(EntityAxolotl.class, (DataSerializer)DataSerializers.field_187198_h);
    private static final int PLAY_DEAD_TICKS = 200;
    private static final int HUNTING_COOLDOWN_TICKS = 2400;
    private static final int MAX_AIR = 6000;
    public static final int BABY_ANIMATION_IDLE_FLOOR = 0;
    public static final int BABY_ANIMATION_IDLE_FLOOR_UNDERWATER = 1;
    public static final int BABY_ANIMATION_IDLE_UNDERWATER = 2;
    public static final int BABY_ANIMATION_SWIM = 3;
    public static final int BABY_ANIMATION_WALK = 4;
    public static final int BABY_ANIMATION_WALK_UNDERWATER = 5;
    public static final int BABY_ANIMATION_PLAY_DEAD = 6;
    private final PathNavigateSwimmer waterNavigator;
    private final PathNavigateGround groundNavigator;
    private boolean usingWaterNavigator;
    private int playingDeadTicks;
    private int huntingCooldown;
    private int previousPlayingDeadAnimationTicks;
    private int playingDeadAnimationTicks;
    private int previousInWaterAnimationTicks;
    private int inWaterAnimationTicks;
    private int previousOnGroundAnimationTicks;
    private int onGroundAnimationTicks;
    private int previousMovingAnimationTicks;
    private int movingAnimationTicks;
    private int babyAnimationState = -1;
    private int babyAnimationStartTick;
    @Nullable
    private EntityLivingBase observedAttackTarget;

    public EntityAxolotl(World world) {
        super(world);
        this.func_70105_a(0.75f, 0.42f);
        this.field_70138_W = 1.0f;
        this.func_184644_a(PathNodeType.WATER, 0.0f);
        this.func_184644_a(PathNodeType.WALKABLE, 0.0f);
        this.waterNavigator = new PathNavigateSwimmer((EntityLiving)this, world);
        this.groundNavigator = new PathNavigateGround((EntityLiving)this, world);
        this.groundNavigator.func_179693_d(true);
        this.field_70699_by = this.groundNavigator;
        this.field_70765_h = new AxolotlMoveHelper(this);
        this.func_70050_g(6000);
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(VARIANT, (Object)Variant.LUCY.id);
        this.field_70180_af.func_187214_a(PLAYING_DEAD, (Object)false);
        this.field_70180_af.func_187214_a(FROM_BUCKET, (Object)false);
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e);
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(14.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.3);
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(2.0);
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(8.0);
    }

    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new PlayDeadGoal(this));
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new AxolotlMeleeGoal(this));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAIMate((EntityAnimal)this, 0.2));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new AxolotlTemptGoal(this));
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new EntityAIFollowParent((EntityAnimal)this, 0.6));
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new FindWaterGoal(this));
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new AxolotlSwimWanderGoal(this, 0.5, 10));
        this.field_70714_bg.func_75776_a(7, (EntityAIBase)new AxolotlLandWanderGoal(this, 0.15, 40));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityPlayer.class, 6.0f));
        this.field_70714_bg.func_75776_a(9, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, false, new Class[0]));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, EntityLivingBase.class, 10, true, false, (Predicate)new Predicate<EntityLivingBase>(){

            public boolean apply(@Nullable EntityLivingBase target) {
                return EntityAxolotl.this.isValidAxolotlTarget(target);
            }
        }));
    }

    public void func_70071_h_() {
        this.updateNavigation();
        super.func_70071_h_();
    }

    public void func_70636_d() {
        super.func_70636_d();
        if (this.field_70170_p.field_72995_K) {
            this.updateClientAnimationStates();
            return;
        }
        if (this.huntingCooldown > 0) {
            --this.huntingCooldown;
        }
        if ((!this.func_70090_H() || this.func_70880_s()) && this.playingDeadTicks > 0) {
            this.playingDeadTicks = 0;
        }
        if (this.playingDeadTicks > 0) {
            --this.playingDeadTicks;
            this.setPlayingDead(true);
            this.func_70624_b(null);
            this.field_70699_by.func_75499_g();
            this.field_70159_w *= 0.8;
            this.field_70181_x *= 0.8;
            this.field_70179_y *= 0.8;
        } else {
            this.setPlayingDead(false);
        }
        this.updateAirSupply();
        this.updateFinishedTarget();
    }

    private void updateClientAnimationStates() {
        boolean moving;
        this.previousPlayingDeadAnimationTicks = this.playingDeadAnimationTicks;
        this.previousInWaterAnimationTicks = this.inWaterAnimationTicks;
        this.previousOnGroundAnimationTicks = this.onGroundAnimationTicks;
        this.previousMovingAnimationTicks = this.movingAnimationTicks;
        boolean playingDead = this.isPlayingDead();
        boolean inWaterState = this.func_70090_H();
        boolean inWater = !playingDead && inWaterState;
        boolean onGroundState = !playingDead && !inWater && this.field_70122_E;
        boolean bl = moving = Math.abs(this.field_70721_aZ) > 1.0E-4f || this.field_70125_A != this.field_70127_C || this.field_70177_z != this.field_70126_B;
        if (this.func_70631_g_()) {
            this.updateBabyAnimationState(playingDead, inWaterState, this.field_70122_E, moving);
        } else {
            this.babyAnimationState = -1;
        }
        this.playingDeadAnimationTicks = EntityAxolotl.updateAnimationTicks(this.playingDeadAnimationTicks, playingDead);
        this.inWaterAnimationTicks = EntityAxolotl.updateAnimationTicks(this.inWaterAnimationTicks, inWater);
        this.onGroundAnimationTicks = EntityAxolotl.updateAnimationTicks(this.onGroundAnimationTicks, onGroundState);
        this.movingAnimationTicks = EntityAxolotl.updateAnimationTicks(this.movingAnimationTicks, moving);
    }

    private void updateBabyAnimationState(boolean playingDead, boolean inWater, boolean grounded, boolean moving) {
        int next = playingDead ? 6 : (moving ? (inWater && !grounded ? 3 : (!inWater && grounded ? 4 : 5)) : (inWater && !grounded ? 2 : (inWater ? 1 : 0)));
        if (this.babyAnimationState != next) {
            this.babyAnimationState = next;
            this.babyAnimationStartTick = this.field_70173_aa;
        }
    }

    private static int updateAnimationTicks(int ticks, boolean active) {
        return active ? Math.min(10, ticks + 1) : Math.max(0, ticks - 1);
    }

    private static float getAnimationFactor(int previousTicks, int currentTicks, float partialTicks) {
        float linear = MathHelper.func_76131_a((float)(((float)previousTicks + (float)(currentTicks - previousTicks) * partialTicks) / 10.0f), (float)0.0f, (float)1.0f);
        return (1.0f - MathHelper.func_76134_b((float)(linear * (float)Math.PI))) * 0.5f;
    }

    public float getPlayingDeadAnimationFactor(float partialTicks) {
        return EntityAxolotl.getAnimationFactor(this.previousPlayingDeadAnimationTicks, this.playingDeadAnimationTicks, partialTicks);
    }

    public float getInWaterAnimationFactor(float partialTicks) {
        return EntityAxolotl.getAnimationFactor(this.previousInWaterAnimationTicks, this.inWaterAnimationTicks, partialTicks);
    }

    public float getOnGroundAnimationFactor(float partialTicks) {
        return EntityAxolotl.getAnimationFactor(this.previousOnGroundAnimationTicks, this.onGroundAnimationTicks, partialTicks);
    }

    public float getMovingAnimationFactor(float partialTicks) {
        return EntityAxolotl.getAnimationFactor(this.previousMovingAnimationTicks, this.movingAnimationTicks, partialTicks);
    }

    public int getBabyAnimationState() {
        return this.babyAnimationState < 0 ? 0 : this.babyAnimationState;
    }

    public float getBabyAnimationTime(float partialTicks) {
        return Math.max(0.0f, (float)this.field_70173_aa + partialTicks - (float)this.babyAnimationStartTick) * 0.05f;
    }

    public int func_70646_bf() {
        return 1;
    }

    private void updateNavigation() {
        if (this.field_70170_p.field_72995_K) {
            return;
        }
        boolean inWater = this.func_70090_H();
        if (inWater == this.usingWaterNavigator) {
            return;
        }
        this.field_70699_by.func_75499_g();
        this.field_70699_by = inWater ? this.waterNavigator : this.groundNavigator;
        this.usingWaterNavigator = inWater;
    }

    private void updateAirSupply() {
        if (this.func_70089_S() && !this.func_70026_G()) {
            this.func_70050_g(this.func_70086_ai() - 1);
            if (this.func_70086_ai() <= -20) {
                this.func_70050_g(0);
                this.func_70097_a(DamageSource.field_76369_e, 2.0f);
            }
        } else {
            this.func_70050_g(6000);
        }
    }

    public void rehydrate() {
        this.func_70050_g(Math.min(6000, this.func_70086_ai() + 1800));
    }

    private void updateFinishedTarget() {
        EntityLivingBase current = this.func_70638_az();
        if (this.observedAttackTarget != null && this.observedAttackTarget != current && !this.observedAttackTarget.func_70089_S()) {
            this.applySupportingEffects(this.observedAttackTarget);
        }
        if (this.observedAttackTarget != null && this.observedAttackTarget != current) {
            this.huntingCooldown = 2400;
        }
        this.observedAttackTarget = current;
    }

    private void applySupportingEffects(EntityLivingBase defeatedTarget) {
        Entity source;
        DamageSource lastDamage = defeatedTarget.func_189748_bU();
        Entity entity = source = lastDamage == null ? null : lastDamage.func_76346_g();
        if (!(source instanceof EntityPlayer) || this.func_70068_e(source) > 400.0) {
            return;
        }
        EntityPlayer player = (EntityPlayer)source;
        PotionEffect regeneration = player.func_70660_b(MobEffects.field_76428_l);
        if (regeneration == null || regeneration.func_76459_b() < 2400) {
            int previous = regeneration == null ? 0 : regeneration.func_76459_b();
            player.func_70690_d(new PotionEffect(MobEffects.field_76428_l, Math.min(2400, previous + 100), 0));
        }
        player.func_184589_d(MobEffects.field_76419_f);
        if (player instanceof EntityPlayerMP) {
            FFDAdvancements.KILL_AXOLOTL_TARGET.trigger((EntityPlayerMP)player);
        }
    }

    public boolean func_70097_a(DamageSource source, float amount) {
        float healthBefore = this.func_110143_aJ();
        boolean shouldPlayDead = !this.func_175446_cd() && this.field_70146_Z.nextInt(3) == 0 && ((float)this.field_70146_Z.nextInt(3) < amount || healthBefore / this.func_110138_aP() < 0.5f) && amount < healthBefore && this.func_70090_H() && (source.func_76346_g() != null || source.func_76364_f() != null) && !this.isPlayingDead();
        boolean hurt = super.func_70097_a(source, amount);
        if (hurt && shouldPlayDead && this.func_70089_S()) {
            this.playingDeadTicks = 200;
            this.setPlayingDead(true);
            this.func_70690_d(new PotionEffect(MobEffects.field_76428_l, 200, 0));
            this.clearAttackersWhilePlayingDead();
        }
        return hurt;
    }

    private void clearAttackersWhilePlayingDead() {
        for (EntityLiving attacker : this.field_70170_p.func_72872_a(EntityLiving.class, this.func_174813_aQ().func_186662_g(64.0))) {
            if (attacker.func_70638_az() != this) continue;
            attacker.func_70624_b(null);
        }
    }

    public boolean func_70652_k(Entity entityIn) {
        if (this.isPlayingDead()) {
            return false;
        }
        this.func_130011_c(entityIn);
        float damage = (float)this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
        boolean attacked = entityIn.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)this), damage);
        if (attacked) {
            this.func_184185_a(FFDSounds.AXOLOTL_ATTACK, 1.0f, 1.0f);
        }
        return attacked;
    }

    public void func_191986_a(float strafe, float vertical, float forward) {
        if (this.func_70613_aW() && this.func_70090_H()) {
            this.func_191958_b(strafe, vertical, forward, 0.1f);
            this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
            this.field_70159_w *= 0.9;
            this.field_70181_x *= 0.9;
            this.field_70179_y *= 0.9;
        } else {
            super.func_191986_a(strafe, vertical, forward);
        }
    }

    public boolean func_70648_aU() {
        return true;
    }

    public boolean func_96092_aw() {
        return false;
    }

    public boolean func_70058_J() {
        return this.field_70170_p.func_72917_a(this.func_174813_aQ(), (Entity)this);
    }

    protected boolean func_70692_ba() {
        return !this.isFromBucket() && !this.func_145818_k_();
    }

    public boolean func_70601_bi() {
        BlockPos pos = new BlockPos((Entity)this);
        return FFDEntities.isAxolotlEnabled() && this.field_70170_p.field_73011_w.getDimension() == 0 && this.field_70170_p.func_180495_p(pos).func_185904_a() == Material.field_151586_h && this.field_70170_p.func_180495_p(pos.func_177977_b()).func_177230_c() == Blocks.field_150435_aG && MapGenLushCaves.isPositionInLushCave(this.field_70170_p, pos) && this.field_70170_p.func_72917_a(this.func_174813_aQ(), (Entity)this) && this.field_70170_p.func_184144_a((Entity)this, this.func_174813_aQ()).isEmpty();
    }

    @Nullable
    public IEntityLivingData func_180482_a(DifficultyInstance difficulty, @Nullable IEntityLivingData livingData) {
        AxolotlGroupData group = livingData instanceof AxolotlGroupData ? (AxolotlGroupData)livingData : new AxolotlGroupData(new Variant[]{Variant.randomCommon(this.field_70146_Z), Variant.randomCommon(this.field_70146_Z)});
        this.setVariant(group.randomVariant(this.field_70146_Z));
        if (group.groupSize >= 2) {
            this.func_70873_a(-24000);
        }
        group.groupSize++;
        super.func_180482_a(difficulty, (IEntityLivingData)group);
        return group;
    }

    @Nullable
    public EntityAxolotl createChild(EntityAgeable ageable) {
        EntityAxolotl baby = new EntityAxolotl(this.field_70170_p);
        Variant childVariant = this.field_70146_Z.nextInt(1200) == 0 ? Variant.BLUE : (ageable instanceof EntityAxolotl && this.field_70146_Z.nextBoolean() ? ((EntityAxolotl)ageable).getVariant() : this.getVariant());
        baby.setVariant(childVariant);
        baby.func_110163_bv();
        return baby;
    }

    public boolean func_70877_b(ItemStack stack) {
        return EntityAxolotl.isTropicalFishBucket(stack);
    }

    public boolean func_184645_a(EntityPlayer player, EnumHand hand) {
        ItemStack held = player.func_184586_b(hand);
        if (held.func_77973_b() == Items.field_151131_as) {
            if (!this.field_70170_p.field_72995_K) {
                this.captureInBucket(player, hand);
            }
            return true;
        }
        boolean bucketFood = EntityAxolotl.isTropicalFishBucket(held);
        boolean interacted = super.func_184645_a(player, hand);
        if (interacted && bucketFood && !this.field_70170_p.field_72995_K && !player.field_71075_bZ.field_75098_d) {
            if (held.func_190926_b()) {
                player.func_184611_a(hand, new ItemStack(Items.field_151131_as));
            } else if (!player.field_71071_by.func_70441_a(new ItemStack(Items.field_151131_as))) {
                player.func_71019_a(new ItemStack(Items.field_151131_as), false);
            }
        }
        return interacted;
    }

    private static boolean isTropicalFishBucket(ItemStack stack) {
        if (stack.func_190926_b() || stack.func_77973_b().getRegistryName() == null) {
            return false;
        }
        ItemStack effective = FFDItems.effectiveStack(FFDItems.TROPICAL_FISH_BUCKET);
        if (!effective.func_190926_b() && stack.func_77973_b() == effective.func_77973_b() && stack.func_77960_j() == effective.func_77960_j()) {
            if (effective.func_77973_b() instanceof ItemMonsterPlacer) {
                ResourceLocation entityId = ItemMonsterPlacer.func_190908_h((ItemStack)effective);
                return entityId != null && entityId.equals((Object)ItemMonsterPlacer.func_190908_h((ItemStack)stack));
            }
            return true;
        }
        String path = stack.func_77973_b().getRegistryName().func_110623_a();
        return "tropical_fish_bucket".equals(path) || "bucket_tropical_fish".equals(path);
    }

    private void captureInBucket(EntityPlayer player, EnumHand hand) {
        ItemStack bucket = FFDItems.effectiveStack(FFDItems.AXOLOTL_BUCKET);
        if (bucket.func_190926_b()) {
            return;
        }
        this.writeToBucket(bucket);
        if (this.func_145818_k_()) {
            bucket.func_151001_c(this.func_95999_t());
        }
        this.func_184185_a(FFDSounds.BUCKET_FILL_AXOLOTL, 1.0f, 1.0f);
        if (player.field_71075_bZ.field_75098_d) {
            if (!player.field_71071_by.func_70441_a(bucket)) {
                player.func_71019_a(bucket, false);
            }
        } else {
            player.func_184611_a(hand, bucket);
        }
        if (player instanceof EntityPlayerMP) {
            FFDAdvancements.AXOLOTL_IN_A_BUCKET.trigger((EntityPlayerMP)player);
        }
        this.func_70106_y();
    }

    public void writeToBucket(ItemStack bucket) {
        NBTTagCompound data = new NBTTagCompound();
        data.func_74768_a("Variant", this.getVariant().id);
        data.func_74768_a("Age", this.func_70874_b());
        data.func_74768_a("HuntingCooldown", this.huntingCooldown);
        data.func_74776_a("Health", this.func_110143_aJ());
        bucket.func_77983_a("BucketEntityTag", (NBTBase)data);
    }

    public void readFromBucket(ItemStack bucket) {
        if (bucket.func_77942_o() && bucket.func_77978_p().func_150297_b("BucketEntityTag", 10)) {
            NBTTagCompound data = bucket.func_77978_p().func_74775_l("BucketEntityTag");
            this.setVariant(Variant.byId(data.func_74762_e("Variant")));
            this.func_70873_a(data.func_74762_e("Age"));
            this.huntingCooldown = Math.max(0, data.func_74762_e("HuntingCooldown"));
            if (data.func_150297_b("Health", 5)) {
                this.func_70606_j(MathHelper.func_76131_a((float)data.func_74760_g("Health"), (float)1.0f, (float)this.func_110138_aP()));
            }
        }
        if (bucket.func_82837_s()) {
            this.func_96094_a(bucket.func_82833_r());
        }
        this.setFromBucket(true);
    }

    public void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74768_a("Variant", this.getVariant().id);
        compound.func_74757_a("FromBucket", this.isFromBucket());
        compound.func_74768_a("PlayingDeadTicks", this.playingDeadTicks);
        compound.func_74768_a("HuntingCooldown", this.huntingCooldown);
    }

    public void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.setVariant(Variant.byId(compound.func_74762_e("Variant")));
        this.setFromBucket(compound.func_74767_n("FromBucket"));
        this.playingDeadTicks = Math.max(0, compound.func_74762_e("PlayingDeadTicks"));
        this.huntingCooldown = Math.max(0, compound.func_74762_e("HuntingCooldown"));
        this.setPlayingDead(this.playingDeadTicks > 0);
    }

    public void func_98054_a(boolean child) {
        this.func_70105_a(child ? 0.375f : 0.75f, child ? 0.21f : 0.42f);
    }

    public Variant getVariant() {
        return Variant.byId((Integer)this.field_70180_af.func_187225_a(VARIANT));
    }

    public void setVariant(Variant variant) {
        this.field_70180_af.func_187227_b(VARIANT, (Object)(variant == null ? Variant.LUCY.id : variant.id));
    }

    public boolean isPlayingDead() {
        return (Boolean)this.field_70180_af.func_187225_a(PLAYING_DEAD);
    }

    private void setPlayingDead(boolean playingDead) {
        if ((Boolean)this.field_70180_af.func_187225_a(PLAYING_DEAD) != playingDead) {
            this.field_70180_af.func_187227_b(PLAYING_DEAD, (Object)playingDead);
        }
    }

    public boolean isFromBucket() {
        return (Boolean)this.field_70180_af.func_187225_a(FROM_BUCKET);
    }

    public void setFromBucket(boolean fromBucket) {
        this.field_70180_af.func_187227_b(FROM_BUCKET, (Object)fromBucket);
        if (fromBucket) {
            this.func_110163_bv();
        }
    }

    public int getHuntingCooldown() {
        return this.huntingCooldown;
    }

    private boolean isValidAxolotlTarget(@Nullable EntityLivingBase target) {
        if (target == null || target == this || target instanceof EntityAxolotl || target instanceof EntityPlayer || !target.func_70089_S() || !target.func_70090_H() || this.func_70068_e((Entity)target) > 64.0 || this.isPlayingDead() || this.func_70880_s()) {
            return false;
        }
        return EntityAxolotl.isAlwaysHostile(target) || this.huntingCooldown <= 0 && EntityAxolotl.isHuntTarget(target);
    }

    private static boolean isAlwaysHostile(EntityLivingBase target) {
        if (target instanceof EntityGuardian || target instanceof EntityDrowned) {
            return true;
        }
        ResourceLocation id = EntityAxolotl.entityId((Entity)target);
        return id != null && "drowned".equals(id.func_110623_a()) && ("futuremc".equals(id.func_110624_b()) || "oe".equals(id.func_110624_b()));
    }

    private static boolean isHuntTarget(EntityLivingBase target) {
        if (target instanceof EntityAbstractFish || target instanceof EntitySquid || target instanceof EntityGlowSquid) {
            return true;
        }
        ResourceLocation id = EntityAxolotl.entityId((Entity)target);
        if (id == null) {
            return false;
        }
        String path = id.func_110623_a();
        return "tropical_fish".equals(path) || "pufferfish".equals(path) || "puffer_fish".equals(path) || "salmon".equals(path) || "cod".equals(path) || "glow_squid".equals(path);
    }

    @Nullable
    private static ResourceLocation entityId(Entity entity) {
        ResourceLocation id = EntityList.func_191301_a((Entity)entity);
        return id == null ? null : new ResourceLocation(id.func_110624_b().toLowerCase(Locale.ROOT), id.func_110623_a().toLowerCase(Locale.ROOT));
    }

    protected SoundEvent func_184639_G() {
        if (this.isPlayingDead()) {
            return null;
        }
        return this.func_70090_H() ? FFDSounds.AXOLOTL_IDLE_WATER : FFDSounds.AXOLOTL_IDLE_AIR;
    }

    protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
        return FFDSounds.AXOLOTL_HURT;
    }

    protected SoundEvent func_184615_bR() {
        return FFDSounds.AXOLOTL_DEATH;
    }

    protected SoundEvent func_184184_Z() {
        return FFDSounds.AXOLOTL_SWIM;
    }

    protected SoundEvent func_184181_aa() {
        return FFDSounds.AXOLOTL_SPLASH;
    }

    private static final class AxolotlLandWanderGoal
    extends EntityAIWander {
        private final EntityAxolotl axolotl;

        private AxolotlLandWanderGoal(EntityAxolotl axolotl, double speed, int chance) {
            super((EntityCreature)axolotl, speed, chance);
            this.axolotl = axolotl;
        }

        public boolean func_75250_a() {
            return !this.axolotl.func_70090_H() && !this.axolotl.isPlayingDead() && super.func_75250_a();
        }

        public boolean func_75253_b() {
            return !this.axolotl.func_70090_H() && !this.axolotl.isPlayingDead() && super.func_75253_b();
        }
    }

    private static final class AxolotlSwimWanderGoal
    extends EntityAIBase {
        private final EntityAxolotl axolotl;
        private final double speed;
        private final int chance;
        @Nullable
        private Path path;

        private AxolotlSwimWanderGoal(EntityAxolotl axolotl, double speed, int chance) {
            this.axolotl = axolotl;
            this.speed = speed;
            this.chance = chance;
            this.func_75248_a(1);
        }

        public boolean func_75250_a() {
            if (!this.axolotl.func_70090_H() || this.axolotl.isPlayingDead() || this.axolotl.field_70146_Z.nextInt(this.chance) != 0) {
                return false;
            }
            BlockPos origin = this.axolotl.func_180425_c();
            for (int attempt = 0; attempt < 20; ++attempt) {
                BlockPos candidate = origin.func_177982_a(this.axolotl.field_70146_Z.nextInt(21) - 10, this.axolotl.field_70146_Z.nextInt(15) - 7, this.axolotl.field_70146_Z.nextInt(21) - 10);
                if (this.axolotl.field_70170_p.func_180495_p(candidate).func_185904_a() != Material.field_151586_h) continue;
                this.path = this.axolotl.field_70699_by.func_179680_a(candidate);
                if (this.path == null) continue;
                return true;
            }
            return false;
        }

        public boolean func_75253_b() {
            return this.axolotl.func_70090_H() && !this.axolotl.isPlayingDead() && !this.axolotl.field_70699_by.func_75500_f();
        }

        public void func_75249_e() {
            this.axolotl.field_70699_by.func_75484_a(this.path, this.speed);
        }

        public void func_75251_c() {
            this.path = null;
        }
    }

    private static final class FindWaterGoal
    extends EntityAIBase {
        private final EntityAxolotl axolotl;
        @Nullable
        private BlockPos target;
        private int ticks;
        private int retryDelay;

        private FindWaterGoal(EntityAxolotl axolotl) {
            this.axolotl = axolotl;
            this.func_75248_a(1);
        }

        public boolean func_75250_a() {
            if (this.axolotl.func_70090_H() || this.axolotl.isPlayingDead()) {
                return false;
            }
            if (this.retryDelay > 0) {
                --this.retryDelay;
                return false;
            }
            this.target = FindWaterGoal.findReachableWater(this.axolotl, 6);
            if (this.target == null) {
                this.retryDelay = 20;
            }
            return this.target != null;
        }

        public void func_75249_e() {
            this.ticks = 0;
            this.moveToWater();
        }

        public boolean func_75253_b() {
            return !this.axolotl.func_70090_H() && !this.axolotl.isPlayingDead() && this.target != null && this.ticks < 600 && this.axolotl.field_70170_p.func_180495_p(this.target).func_185904_a() == Material.field_151586_h;
        }

        public void func_75246_d() {
            ++this.ticks;
            if (this.axolotl.field_70699_by.func_75500_f() || this.ticks % 20 == 0) {
                this.moveToWater();
            }
        }

        public void func_75251_c() {
            this.target = null;
        }

        private void moveToWater() {
            if (this.target != null) {
                this.axolotl.field_70699_by.func_75492_a((double)this.target.func_177958_n() + 0.5, (double)this.target.func_177956_o() + 0.5, (double)this.target.func_177952_p() + 0.5, 0.15);
            }
        }

        @Nullable
        private static BlockPos findReachableWater(EntityAxolotl axolotl, int radius) {
            BlockPos origin = axolotl.func_180425_c();
            BlockPos nearest = null;
            double nearestDistance = Double.MAX_VALUE;
            for (int x = -radius; x <= radius; ++x) {
                for (int y = -2; y <= 2; ++y) {
                    for (int z = -radius; z <= radius; ++z) {
                        double distance;
                        BlockPos candidate = origin.func_177982_a(x, y, z);
                        if (axolotl.field_70170_p.func_180495_p(candidate).func_185904_a() != Material.field_151586_h || !((distance = candidate.func_177951_i((Vec3i)origin)) < nearestDistance)) continue;
                        nearestDistance = distance;
                        nearest = candidate;
                    }
                }
            }
            if (nearest == null) {
                return null;
            }
            Path path = axolotl.field_70699_by.func_179680_a(nearest);
            return path == null ? null : nearest;
        }
    }

    private static final class AxolotlTemptGoal
    extends EntityAIBase {
        private final EntityAxolotl axolotl;
        @Nullable
        private EntityPlayer player;

        private AxolotlTemptGoal(EntityAxolotl axolotl) {
            this.axolotl = axolotl;
            this.func_75248_a(3);
        }

        public boolean func_75250_a() {
            if (this.axolotl.isPlayingDead()) {
                return false;
            }
            this.player = this.axolotl.field_70170_p.func_72890_a((Entity)this.axolotl, 10.0);
            return this.player != null && (this.axolotl.func_70877_b(this.player.func_184614_ca()) || this.axolotl.func_70877_b(this.player.func_184592_cb()));
        }

        public boolean func_75253_b() {
            return this.player != null && this.player.func_70089_S() && this.axolotl.func_70068_e((Entity)this.player) <= 100.0 && (this.axolotl.func_70877_b(this.player.func_184614_ca()) || this.axolotl.func_70877_b(this.player.func_184592_cb()));
        }

        public void func_75251_c() {
            this.player = null;
            this.axolotl.field_70699_by.func_75499_g();
        }

        public void func_75246_d() {
            if (this.player != null) {
                this.axolotl.func_70671_ap().func_75651_a((Entity)this.player, 30.0f, 30.0f);
                this.axolotl.field_70699_by.func_75497_a((Entity)this.player, this.axolotl.func_70090_H() ? 0.5 : 0.15);
            }
        }
    }

    private static final class AxolotlMeleeGoal
    extends EntityAIAttackMelee {
        private final EntityAxolotl axolotl;

        private AxolotlMeleeGoal(EntityAxolotl axolotl) {
            super((EntityCreature)axolotl, 0.6, true);
            this.axolotl = axolotl;
        }

        public boolean func_75250_a() {
            return !this.axolotl.isPlayingDead() && super.func_75250_a();
        }

        public boolean func_75253_b() {
            return !this.axolotl.isPlayingDead() && super.func_75253_b();
        }
    }

    private static final class PlayDeadGoal
    extends EntityAIBase {
        private final EntityAxolotl axolotl;

        private PlayDeadGoal(EntityAxolotl axolotl) {
            this.axolotl = axolotl;
            this.func_75248_a(7);
        }

        public boolean func_75250_a() {
            return this.axolotl.playingDeadTicks > 0;
        }

        public boolean func_75253_b() {
            return this.func_75250_a();
        }

        public void func_75249_e() {
            this.axolotl.field_70699_by.func_75499_g();
            this.axolotl.func_70624_b(null);
        }
    }

    private static final class AxolotlMoveHelper
    extends EntityMoveHelper {
        private final EntityAxolotl axolotl;

        private AxolotlMoveHelper(EntityAxolotl axolotl) {
            super((EntityLiving)axolotl);
            this.axolotl = axolotl;
        }

        public void func_75641_c() {
            if (this.axolotl.isPlayingDead()) {
                this.axolotl.func_70659_e(0.0f);
                this.axolotl.func_191989_p(0.0f);
                return;
            }
            if (this.field_188491_h == EntityMoveHelper.Action.MOVE_TO && this.axolotl.func_70090_H() && !this.axolotl.func_70661_as().func_75500_f()) {
                double dx = this.field_75646_b - this.axolotl.field_70165_t;
                double dy = this.field_75647_c - this.axolotl.field_70163_u;
                double dz = this.field_75644_d - this.axolotl.field_70161_v;
                double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
                if (distance < 1.0E-5) {
                    this.axolotl.func_70659_e(0.0f);
                    return;
                }
                float targetYaw = (float)(MathHelper.func_181159_b((double)dz, (double)dx) * 57.295776) - 90.0f;
                this.axolotl.field_70761_aq = this.axolotl.field_70177_z = this.func_75639_a(this.axolotl.field_70177_z, targetYaw, 85.0f);
                float movement = (float)(this.field_75645_e * this.axolotl.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111126_e());
                this.axolotl.func_70659_e(movement * 0.5f);
                this.axolotl.field_70181_x += (double)this.axolotl.func_70689_ay() * dy / distance * 0.1;
                return;
            }
            super.func_75641_c();
        }
    }

    public static final class AxolotlGroupData
    implements IEntityLivingData {
        private final Variant[] variants;
        private int groupSize;

        private AxolotlGroupData(Variant ... variants) {
            this.variants = variants;
        }

        private Variant randomVariant(Random random) {
            return this.variants[random.nextInt(this.variants.length)];
        }
    }

    public static enum Variant {
        LUCY(0, "lucy", true),
        WILD(1, "wild", true),
        GOLD(2, "gold", true),
        CYAN(3, "cyan", true),
        BLUE(4, "blue", false);

        private final int id;
        private final String name;
        private final boolean common;

        private Variant(int id, String name, boolean common) {
            this.id = id;
            this.name = name;
            this.common = common;
        }

        public int getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public static Variant byId(int id) {
            for (Variant variant : Variant.values()) {
                if (variant.id != id) continue;
                return variant;
            }
            return LUCY;
        }

        private static Variant randomCommon(Random random) {
            Variant[] commonVariants = new Variant[]{LUCY, WILD, GOLD, CYAN};
            return commonVariants[random.nextInt(commonVariants.length)];
        }
    }
}

