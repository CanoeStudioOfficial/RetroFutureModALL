/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockCrops
 *  net.minecraft.block.BlockDoublePlant
 *  net.minecraft.block.BlockDoublePlant$EnumBlockHalf
 *  net.minecraft.block.BlockDoublePlant$EnumPlantType
 *  net.minecraft.block.BlockFlower
 *  net.minecraft.block.BlockStem
 *  net.minecraft.block.IGrowable
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyInteger
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityAgeable
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.EnumCreatureAttribute
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIAttackMelee
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAIFollowParent
 *  net.minecraft.entity.ai.EntityAIHurtByTarget
 *  net.minecraft.entity.ai.EntityAILookIdle
 *  net.minecraft.entity.ai.EntityAIMate
 *  net.minecraft.entity.ai.EntityAINearestAttackableTarget
 *  net.minecraft.entity.ai.EntityAISwimming
 *  net.minecraft.entity.ai.EntityAIWatchClosest
 *  net.minecraft.entity.ai.EntityFlyHelper
 *  net.minecraft.entity.ai.EntityMoveHelper$Action
 *  net.minecraft.entity.ai.RandomPositionGenerator
 *  net.minecraft.entity.passive.EntityAnimal
 *  net.minecraft.entity.passive.EntityFlying
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.MobEffects
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.pathfinding.FlyingNodeProcessor
 *  net.minecraft.pathfinding.Path
 *  net.minecraft.pathfinding.PathFinder
 *  net.minecraft.pathfinding.PathNavigate
 *  net.minecraft.pathfinding.PathNavigateFlying
 *  net.minecraft.pathfinding.PathNodeType
 *  net.minecraft.pathfinding.PathPoint
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EntityDamageSource
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.EnumDifficulty
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 */
package xy177.farmersfuturedelight.common.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCrops;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.BlockStem;
import net.minecraft.block.IGrowable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIFollowParent;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.EntityFlyHelper;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityFlying;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.MobEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.FlyingNodeProcessor;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathFinder;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.PathNavigateFlying;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.potion.PotionEffect;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.FFDNeutralAnger;
import xy177.farmersfuturedelight.common.block.BlockCaveVinesBase;
import xy177.farmersfuturedelight.common.block.BlockFutureFlower;
import xy177.farmersfuturedelight.common.block.BlockSweetBerryBush;
import xy177.farmersfuturedelight.common.entity.BeePollinationTargets;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.tile.TileEntityBeehive;
import xy177.farmersfuturedelight.common.worldgen.FFDLushCaveBlockProvider;

public class EntityBee
extends EntityAnimal
implements EntityFlying {
    private static final DataParameter<Byte> FLAGS = EntityDataManager.func_187226_a(EntityBee.class, (DataSerializer)DataSerializers.field_187191_a);
    private static final DataParameter<Integer> ANGER = EntityDataManager.func_187226_a(EntityBee.class, (DataSerializer)DataSerializers.field_187192_b);
    private static final int FLAG_NECTAR = 1;
    private static final int FLAG_STUNG = 2;
    private static final int FLAG_POLLINATING = 4;
    private static final int FLAG_ROLLING = 8;
    private int ticksSinceSting;
    private int underWaterTicks;
    private int ticksSincePollination;
    private int cannotEnterHiveTicks;
    private int cropsGrownSincePollination;
    private int remainingCooldownBeforeLocatingNewHive;
    private int remainingCooldownBeforeLocatingNewFlower;
    private float rollAmount;
    private float previousRollAmount;
    @Nullable
    private BlockPos flowerPos;
    @Nullable
    private BlockPos hivePos;
    @Nullable
    private UUID angerTarget;
    private BeePollinateGoal pollinateGoal;
    private BeeGoToHiveGoal goToHiveGoal;

    public EntityBee(World worldIn) {
        super(worldIn);
        this.field_70765_h = new BeeMoveHelper(this);
        this.func_189654_d(true);
        this.func_70105_a(0.7f, 0.6f);
        this.func_184644_a(PathNodeType.DANGER_FIRE, -1.0f);
        this.func_184644_a(PathNodeType.DAMAGE_FIRE, -1.0f);
        this.func_184644_a(PathNodeType.WATER, -1.0f);
        this.func_184644_a(PathNodeType.FENCE, -1.0f);
        this.remainingCooldownBeforeLocatingNewFlower = 20 + this.field_70146_Z.nextInt(41);
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(FLAGS, (Object)0);
        this.field_70180_af.func_187214_a(ANGER, (Object)0);
    }

    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new BeeAttackGoal(this));
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new BeeEnterHiveGoal(this));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAIMate((EntityAnimal)this, 1.0));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new BeeTemptGoal(this));
        this.pollinateGoal = new BeePollinateGoal(this);
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)this.pollinateGoal);
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new EntityAIFollowParent((EntityAnimal)this, 1.25));
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new BeeLocateHiveGoal(this));
        this.goToHiveGoal = new BeeGoToHiveGoal(this);
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)this.goToHiveGoal);
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new BeeGoToKnownFlowerGoal(this));
        this.field_70714_bg.func_75776_a(7, (EntityAIBase)new BeeGrowCropGoal(this));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new BeeWanderGoal(this));
        this.field_70714_bg.func_75776_a(9, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.field_70714_bg.func_75776_a(10, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityPlayer.class, 8.0f));
        this.field_70714_bg.func_75776_a(11, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new BeeHurtByTarget(this));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new BeeTargetGoal(this));
    }

    protected PathNavigate func_175447_b(World worldIn) {
        return new PathNavigateFlying((EntityLiving)this, worldIn){

            protected PathFinder func_179679_a() {
                this.field_179695_a = new BeeFlyingNodeProcessor();
                return new PathFinder(this.field_179695_a);
            }
        };
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_193334_e);
        this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e);
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(10.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.3);
        this.func_110148_a(SharedMonsterAttributes.field_193334_e).func_111128_a(0.6);
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(2.0);
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(48.0);
    }

    public void func_70636_d() {
        EntityLivingBase attackTarget;
        super.func_70636_d();
        this.updateRollAmount();
        if (this.field_70170_p.field_72995_K) {
            if (this.hasNectar() && this.cropsGrownSincePollination < 10 && this.field_70146_Z.nextFloat() < 0.05f) {
                int count = 1 + this.field_70146_Z.nextInt(2);
                for (int i = 0; i < count; ++i) {
                    FarmerFutureDelight.proxy.spawnFallingNectarParticle(this.field_70170_p, this.field_70165_t - 0.3 + this.field_70146_Z.nextDouble() * 0.6, this.field_70163_u + (double)this.field_70131_O * 0.5, this.field_70161_v - 0.3 + this.field_70146_Z.nextDouble() * 0.6);
                }
            }
            return;
        }
        if (this.cannotEnterHiveTicks > 0) {
            --this.cannotEnterHiveTicks;
        }
        if (this.remainingCooldownBeforeLocatingNewHive > 0) {
            --this.remainingCooldownBeforeLocatingNewHive;
        }
        if (this.remainingCooldownBeforeLocatingNewFlower > 0) {
            --this.remainingCooldownBeforeLocatingNewFlower;
        }
        if (this.field_70173_aa % 20 == 0 && this.hivePos != null && !this.isHiveValid()) {
            this.dropHive();
        }
        if (this.hasStung()) {
            ++this.ticksSinceSting;
            if (this.ticksSinceSting % 5 == 0 && this.field_70146_Z.nextInt(MathHelper.func_76125_a((int)(1200 - this.ticksSinceSting), (int)1, (int)1200)) == 0) {
                this.func_70097_a(DamageSource.field_76377_j, this.func_110143_aJ());
            }
        }
        int n = this.underWaterTicks = this.func_70090_H() ? this.underWaterTicks + 1 : 0;
        if (this.underWaterTicks > 20) {
            this.func_70097_a(DamageSource.field_76369_e, 1.0f);
        }
        if ((attackTarget = this.func_70638_az()) != null && !EntityBee.canBecomeAngryAt(attackTarget)) {
            this.stopBeingAngry();
            attackTarget = null;
        }
        this.setRolling(this.getAnger() > 0 && !this.hasStung() && attackTarget != null && attackTarget.func_70068_e((Entity)this) < 4.0);
        if (this.getAnger() > 0) {
            this.setAnger(this.getAnger() - 1);
            if (this.getAnger() == 0) {
                this.stopBeingAngry();
            } else if (this.func_70638_az() == null && this.angerTarget != null && this.field_70173_aa % 20 == 0) {
                this.restoreAngerTarget();
            }
        }
        if (!this.hasNectar()) {
            ++this.ticksSincePollination;
        }
    }

    public boolean func_70652_k(Entity target) {
        boolean hit = target.func_70097_a((DamageSource)EntityBee.causeBeeDamage(this), (float)this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e());
        if (!hit) {
            return false;
        }
        if (target instanceof EntityLivingBase) {
            int seconds;
            int n = this.field_70170_p.func_175659_aa() == EnumDifficulty.HARD ? 18 : (seconds = this.field_70170_p.func_175659_aa() == EnumDifficulty.NORMAL ? 10 : 0);
            if (seconds > 0) {
                ((EntityLivingBase)target).func_70690_d(new PotionEffect(MobEffects.field_76436_u, seconds * 20));
            }
        }
        this.setHasStung(true);
        this.stopBeingAngry();
        this.func_184185_a(FFDSounds.BEE_STING, 1.0f, 1.0f);
        return true;
    }

    public boolean func_70097_a(DamageSource source, float amount) {
        boolean hurt = super.func_70097_a(source, amount);
        Entity attacker = source.func_76346_g();
        if (hurt) {
            this.setPollinating(false);
        }
        if (hurt && attacker instanceof EntityLivingBase && !this.hasStung()) {
            EntityLivingBase livingAttacker = (EntityLivingBase)attacker;
            if (EntityBee.canBecomeAngryAt(livingAttacker)) {
                this.setBeeAttacker(livingAttacker, 400 + this.field_70146_Z.nextInt(380));
            } else if (this.func_70643_av() == livingAttacker) {
                this.func_70604_c(null);
            }
        }
        return hurt;
    }

    public boolean setBeeAttacker(EntityLivingBase target, int duration) {
        if (!EntityBee.canBecomeAngryAt(target)) {
            return false;
        }
        this.angerTarget = target.func_110124_au();
        this.setAnger(duration);
        this.func_70604_c(target);
        this.func_70624_b(target);
        return true;
    }

    public UUID getAngerTarget() {
        return this.angerTarget;
    }

    public void setAngerTarget(UUID target) {
        this.angerTarget = target;
    }

    private void restoreAngerTarget() {
        EntityPlayer player = this.field_70170_p.func_152378_a(this.angerTarget);
        if (player != null) {
            if (player.func_70089_S() && EntityBee.canBecomeAngryAt((EntityLivingBase)player)) {
                this.func_70624_b((EntityLivingBase)player);
            } else if (!EntityBee.canBecomeAngryAt((EntityLivingBase)player)) {
                this.stopBeingAngry();
            }
            return;
        }
        for (EntityLivingBase candidate : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_186662_g(48.0))) {
            if (!candidate.func_70089_S() || !this.angerTarget.equals(candidate.func_110124_au())) continue;
            this.func_70624_b(candidate);
            return;
        }
    }

    private static boolean canBecomeAngryAt(@Nullable EntityLivingBase target) {
        if (target == null) {
            return false;
        }
        if (target instanceof EntityPlayer) {
            EntityPlayer player = (EntityPlayer)target;
            return !player.field_71075_bZ.field_75098_d && !player.func_175149_v();
        }
        return true;
    }

    private void stopBeingAngry() {
        this.setAnger(0);
        this.angerTarget = null;
        this.func_70604_c(null);
        this.func_70624_b(null);
    }

    public boolean canEnterHive() {
        TileEntity tile = this.hivePos == null ? null : this.field_70170_p.func_175625_s(this.hivePos);
        return this.wantsToEnterHive() && tile instanceof TileEntityBeehive && !this.isTooFarAway(this.hivePos) && !((TileEntityBeehive)tile).isFireNearby() && !((TileEntityBeehive)tile).isFullOfBees();
    }

    private boolean wantsToEnterHive() {
        return this.cannotEnterHiveTicks <= 0 && !this.isPollinating() && !this.hasStung() && this.func_70638_az() == null && (this.hasNectar() || !this.field_70170_p.func_72935_r() || this.field_70170_p.func_72896_J() || this.ticksSincePollination > 3600);
    }

    public void onHoneyDelivered() {
        this.setHasNectar(false);
        this.setPollinating(false);
        this.ticksSincePollination = 0;
        this.cropsGrownSincePollination = 0;
    }

    public boolean hasNectar() {
        return this.hasBeeFlag(1);
    }

    public void setHasNectar(boolean hasNectar) {
        this.setBeeFlag(1, hasNectar);
        if (hasNectar) {
            this.ticksSincePollination = 0;
        }
        if (!hasNectar) {
            this.setPollinating(false);
        }
    }

    public boolean hasStung() {
        return this.hasBeeFlag(2);
    }

    public void setHasStung(boolean hasStung) {
        this.setBeeFlag(2, hasStung);
    }

    public boolean isPollinating() {
        return this.hasBeeFlag(4);
    }

    public void setPollinating(boolean pollinating) {
        this.setBeeFlag(4, pollinating);
    }

    public float getRollAmount(float partialTicks) {
        return this.previousRollAmount + (this.rollAmount - this.previousRollAmount) * partialTicks;
    }

    private boolean isRolling() {
        return this.hasBeeFlag(8);
    }

    private void setRolling(boolean rolling) {
        this.setBeeFlag(8, rolling);
    }

    private void updateRollAmount() {
        this.previousRollAmount = this.rollAmount;
        this.rollAmount = this.isRolling() ? Math.min(1.0f, this.rollAmount + 0.2f) : Math.max(0.0f, this.rollAmount - 0.24f);
    }

    public int getAnger() {
        return (Integer)this.field_70180_af.func_187225_a(ANGER);
    }

    public void setAnger(int anger) {
        this.field_70180_af.func_187227_b(ANGER, (Object)Math.max(0, anger));
    }

    @Nullable
    public BlockPos getHivePos() {
        return this.hivePos;
    }

    public void setHivePos(@Nullable BlockPos hivePos) {
        this.hivePos = hivePos == null ? null : hivePos.func_185334_h();
    }

    @Nullable
    public BlockPos getFlowerPos() {
        return this.flowerPos;
    }

    public void setFlowerPos(@Nullable BlockPos flowerPos) {
        this.flowerPos = flowerPos == null ? null : flowerPos.func_185334_h();
    }

    public void setCannotEnterHiveTicks(int ticks) {
        this.cannotEnterHiveTicks = Math.max(0, ticks);
    }

    private boolean isHiveValid() {
        return this.hivePos != null && !this.isTooFarAway(this.hivePos) && this.field_70170_p.func_175625_s(this.hivePos) instanceof TileEntityBeehive;
    }

    private void dropHive() {
        this.hivePos = null;
        this.remainingCooldownBeforeLocatingNewHive = 200;
    }

    private void dropFlower() {
        this.flowerPos = null;
        this.remainingCooldownBeforeLocatingNewFlower = 20 + this.field_70146_Z.nextInt(41);
    }

    public boolean func_70877_b(ItemStack stack) {
        Block block = Block.func_149634_a((Item)stack.func_77973_b());
        if (block instanceof BlockDoublePlant) {
            BlockDoublePlant.EnumPlantType type = BlockDoublePlant.EnumPlantType.func_176938_a((int)(stack.func_77960_j() & 7));
            return type == BlockDoublePlant.EnumPlantType.SUNFLOWER || type == BlockDoublePlant.EnumPlantType.SYRINGA || type == BlockDoublePlant.EnumPlantType.ROSE || type == BlockDoublePlant.EnumPlantType.PAEONIA;
        }
        return block != Blocks.field_150350_a && EntityBee.isBeeAttractiveBlock(block.func_176203_a(stack.func_77960_j()));
    }

    public boolean func_184645_a(EntityPlayer player, EnumHand hand) {
        ItemStack held = player.func_184586_b(hand);
        if (held.func_77973_b() instanceof ItemBlock && ((ItemBlock)held.func_77973_b()).func_179223_d() == FFDItems.effectiveBlock((Block)FFDBlocks.WITHER_ROSE) && this.func_70877_b(held)) {
            if (!player.field_71075_bZ.field_75098_d) {
                held.func_190918_g(1);
            }
            if (!this.field_70170_p.field_72995_K) {
                this.func_70690_d(new PotionEffect(MobEffects.field_82731_v, 40));
            }
            return true;
        }
        return super.func_184645_a(player, hand);
    }

    public EntityAgeable func_90011_a(EntityAgeable ageable) {
        return new EntityBee(this.field_70170_p);
    }

    protected SoundEvent func_184639_G() {
        return null;
    }

    protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
        return FFDSounds.BEE_HURT;
    }

    protected SoundEvent func_184615_bR() {
        return FFDSounds.BEE_DEATH;
    }

    protected float func_70599_aP() {
        return 0.4f;
    }

    public float func_70047_e() {
        return this.func_70631_g_() ? 0.175f : 0.35f;
    }

    public void func_180430_e(float distance, float damageMultiplier) {
    }

    public void func_191986_a(float strafe, float vertical, float forward) {
        boolean airMovement = !this.func_70090_H() && !this.func_180799_ab() && !this.func_184613_cA();
        super.func_191986_a(strafe, vertical, forward);
        if (airMovement) {
            this.field_70181_x *= 0.9285714372601521;
        }
    }

    protected void func_184231_a(double y, boolean onGroundIn, IBlockState state, BlockPos pos) {
    }

    public EnumCreatureAttribute func_70668_bt() {
        return EnumCreatureAttribute.ARTHROPOD;
    }

    public void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        EntityBee.writePos(compound, "HivePos", this.hivePos);
        EntityBee.writePos(compound, "FlowerPos", this.flowerPos);
        compound.func_74757_a("HasNectar", this.hasNectar());
        compound.func_74757_a("HasStung", this.hasStung());
        compound.func_74768_a("TicksSincePollination", this.ticksSincePollination);
        compound.func_74768_a("CannotEnterHiveTicks", this.cannotEnterHiveTicks);
        compound.func_74768_a("CropsGrownSincePollination", this.cropsGrownSincePollination);
        compound.func_74768_a("Anger", this.getAnger());
        if (this.angerTarget != null) {
            compound.func_186854_a("AngerTarget", this.angerTarget);
        }
    }

    public void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.hivePos = EntityBee.readPos(compound, "HivePos");
        this.flowerPos = EntityBee.readPos(compound, "FlowerPos");
        this.setHasNectar(compound.func_74767_n("HasNectar"));
        this.setHasStung(compound.func_74767_n("HasStung"));
        this.ticksSincePollination = compound.func_74762_e("TicksSincePollination");
        this.cannotEnterHiveTicks = compound.func_74762_e("CannotEnterHiveTicks");
        this.cropsGrownSincePollination = compound.func_74762_e("CropsGrownSincePollination");
        this.setAnger(compound.func_74762_e("Anger"));
        this.angerTarget = compound.func_186855_b("AngerTarget") ? compound.func_186857_a("AngerTarget") : null;
    }

    private boolean hasBeeFlag(int flag) {
        return ((Byte)this.field_70180_af.func_187225_a(FLAGS) & flag) != 0;
    }

    private void setBeeFlag(int flag, boolean value) {
        byte flags = (Byte)this.field_70180_af.func_187225_a(FLAGS);
        flags = value ? (byte)(flags | flag) : (byte)(flags & ~flag);
        this.field_70180_af.func_187227_b(FLAGS, (Object)flags);
    }

    private boolean isFlowerValid(BlockPos pos) {
        BlockDoublePlant.EnumPlantType type;
        IBlockState state = this.field_70170_p.func_180495_p(pos);
        if (state.func_177230_c() instanceof BlockDoublePlant && ((type = (BlockDoublePlant.EnumPlantType)state.func_177229_b((IProperty)BlockDoublePlant.field_176493_a)) == BlockDoublePlant.EnumPlantType.SUNFLOWER ? state.func_177229_b((IProperty)BlockDoublePlant.field_176492_b) == BlockDoublePlant.EnumBlockHalf.UPPER : type == BlockDoublePlant.EnumPlantType.SYRINGA || type == BlockDoublePlant.EnumPlantType.ROSE || type == BlockDoublePlant.EnumPlantType.PAEONIA)) {
            return true;
        }
        return EntityBee.isBeeAttractiveBlock(state);
    }

    private static boolean isBeeAttractiveBlock(IBlockState state) {
        Block block = state.func_177230_c();
        return block instanceof BlockFlower || BlockFutureFlower.isFlower(block) || block == Blocks.field_185766_cS || FFDLushCaveBlockProvider.get().isFloweringAzalea(state) || FFDLushCaveBlockProvider.get().isSporeBlossom(state) || BeePollinationTargets.matches(state);
    }

    @Nullable
    private BlockPos findNearestFlower(int radius) {
        BlockPos origin = this.func_180425_c();
        ArrayList<BlockPos> candidates = new ArrayList<BlockPos>();
        for (BlockPos.MutableBlockPos pos : BlockPos.func_177975_b((BlockPos)origin.func_177982_a(-radius, -radius, -radius), (BlockPos)origin.func_177982_a(radius, radius, radius))) {
            int manhattan = Math.abs(pos.func_177958_n() - origin.func_177958_n()) + Math.abs(pos.func_177956_o() - origin.func_177956_o()) + Math.abs(pos.func_177952_p() - origin.func_177952_p());
            if (manhattan > radius || !this.isFlowerValid((BlockPos)pos)) continue;
            candidates.add(pos.func_185334_h());
        }
        candidates.sort((first, second) -> Double.compare(first.func_177951_i((Vec3i)origin), second.func_177951_i((Vec3i)origin)));
        for (BlockPos candidate : candidates) {
            if (!this.canReach(candidate)) continue;
            return candidate;
        }
        return null;
    }

    private boolean canReach(BlockPos target) {
        if (this.field_70170_p.func_184143_b(this.func_174813_aQ().func_72317_d((double)target.func_177958_n() + 0.5 - this.field_70165_t, (double)target.func_177956_o() + 0.6 - this.field_70163_u, (double)target.func_177952_p() + 0.5 - this.field_70161_v))) {
            return false;
        }
        if (target.equals((Object)this.func_180425_c())) {
            return true;
        }
        Path path = this.func_70661_as().func_179680_a(target);
        PathPoint end = path == null ? null : path.func_75870_c();
        return end != null && end.field_75839_a == target.func_177958_n() && end.field_75837_b == target.func_177956_o() && end.field_75838_c == target.func_177952_p();
    }

    @Nullable
    private BlockPos findNearestHive(int radius) {
        return this.findNearestHive(radius, null);
    }

    @Nullable
    private BlockPos findNearestHive(int radius, @Nullable List<BlockPos> excluded) {
        BlockPos origin = this.func_180425_c();
        BlockPos closest = null;
        double closestDistance = Double.MAX_VALUE;
        double maxDistanceSq = radius * radius;
        ArrayList<TileEntityBeehive> candidates = new ArrayList<TileEntityBeehive>();
        for (TileEntity tile : this.field_70170_p.field_147482_g) {
            if (!(tile instanceof TileEntityBeehive) || tile.func_145837_r() || tile.func_174877_v().func_177951_i((Vec3i)origin) > maxDistanceSq || excluded != null && excluded.contains(tile.func_174877_v())) continue;
            candidates.add((TileEntityBeehive)tile);
        }
        for (TileEntityBeehive hive : candidates) {
            double distance = hive.func_174877_v().func_177951_i((Vec3i)origin);
            if (hive.func_145837_r() || !(distance < closestDistance) || hive.isFullOfBees() || hive.isFireNearby()) continue;
            closest = hive.func_174877_v().func_185334_h();
            closestDistance = distance;
        }
        return closest;
    }

    private void moveTo(BlockPos target, double speed) {
        this.func_70661_as().func_75492_a((double)target.func_177958_n() + 0.5, (double)target.func_177956_o() + 0.5, (double)target.func_177952_p() + 0.5, speed);
    }

    private void moveToFlower(BlockPos target, double speed) {
        this.func_70661_as().func_75492_a((double)target.func_177958_n() + 0.5, (double)target.func_177956_o() + 0.6, (double)target.func_177952_p() + 0.5, speed);
    }

    private boolean isTooFarAway(BlockPos target) {
        return target == null || target.func_177951_i((Vec3i)this.func_180425_c()) >= 2304.0;
    }

    private void growNearbyCrops() {
        if (!this.hasNectar() || this.cropsGrownSincePollination >= 10 || this.field_70146_Z.nextInt(30) != 0 || this.hivePos == null || !(this.field_70170_p.func_175625_s(this.hivePos) instanceof TileEntityBeehive)) {
            return;
        }
        BlockPos origin = this.func_180425_c();
        for (int y = 1; y <= 2; ++y) {
            BlockPos pos = origin.func_177979_c(y);
            IBlockState state = this.field_70170_p.func_180495_p(pos);
            Block block = state.func_177230_c();
            if (!EntityBee.isVanillaBeeGrowable(block)) continue;
            IBlockState grown = EntityBee.growOneStage(state);
            if (grown != null) {
                this.field_70170_p.func_180501_a(pos, grown, 3);
            } else {
                if (!(block instanceof BlockCaveVinesBase) || !(block instanceof IGrowable) || !((IGrowable)block).func_176473_a(this.field_70170_p, pos, state, false)) continue;
                ((IGrowable)block).func_176474_b(this.field_70170_p, this.field_70146_Z, pos, state);
            }
            if (this.field_70170_p instanceof WorldServer) {
                ((WorldServer)this.field_70170_p).func_175739_a(EnumParticleTypes.VILLAGER_HAPPY, (double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.5, (double)pos.func_177952_p() + 0.5, 15, 0.5, 0.5, 0.5, 0.0, new int[0]);
            }
            ++this.cropsGrownSincePollination;
        }
    }

    private static boolean isVanillaBeeGrowable(Block block) {
        return block instanceof BlockCrops || block instanceof BlockStem || block instanceof BlockSweetBerryBush || block instanceof BlockCaveVinesBase;
    }

    @Nullable
    private static IBlockState growOneStage(IBlockState state) {
        for (IProperty property : state.func_177227_a()) {
            if (!(property instanceof PropertyInteger) || !"age".equals(property.func_177701_a())) continue;
            PropertyInteger age = (PropertyInteger)property;
            int current = (Integer)state.func_177229_b((IProperty)age);
            int maximum = 0;
            for (Integer allowed : age.func_177700_c()) {
                maximum = Math.max(maximum, allowed);
            }
            return current < maximum ? state.func_177226_a((IProperty)age, (Comparable)Integer.valueOf(current + 1)) : null;
        }
        return null;
    }

    private static void writePos(NBTTagCompound compound, String key, @Nullable BlockPos pos) {
        if (pos == null) {
            return;
        }
        NBTTagCompound posTag = new NBTTagCompound();
        posTag.func_74768_a("X", pos.func_177958_n());
        posTag.func_74768_a("Y", pos.func_177956_o());
        posTag.func_74768_a("Z", pos.func_177952_p());
        compound.func_74782_a(key, (NBTBase)posTag);
    }

    @Nullable
    private static BlockPos readPos(NBTTagCompound compound, String key) {
        if (!compound.func_150297_b(key, 10)) {
            return null;
        }
        NBTTagCompound posTag = compound.func_74775_l(key);
        return new BlockPos(posTag.func_74762_e("X"), posTag.func_74762_e("Y"), posTag.func_74762_e("Z"));
    }

    public static EntityDamageSource causeBeeDamage(EntityBee bee) {
        EntityDamageSource damage = new EntityDamageSource("bee_sting", (Entity)bee);
        return damage;
    }

    private static final class BeeWanderGoal
    extends EntityAIBase {
        private final EntityBee bee;

        private BeeWanderGoal(EntityBee bee) {
            this.bee = bee;
            this.func_75248_a(1);
        }

        public boolean func_75250_a() {
            return this.bee.func_70661_as().func_75500_f() && this.bee.field_70146_Z.nextInt(10) == 0;
        }

        public boolean func_75253_b() {
            return !this.bee.func_70661_as().func_75500_f();
        }

        public void func_75249_e() {
            int threshold = this.bee.hivePos != null || this.bee.flowerPos != null ? 24 : 32;
            Vec3d target = this.bee.isHiveValid() && this.bee.func_174831_c(this.bee.hivePos) >= (double)(threshold * threshold) ? RandomPositionGenerator.func_75464_a((EntityCreature)this.bee, (int)8, (int)7, (Vec3d)new Vec3d((Vec3i)this.bee.hivePos).func_72441_c(0.5, 0.5, 0.5)) : RandomPositionGenerator.func_75463_a((EntityCreature)this.bee, (int)8, (int)7);
            if (target != null) {
                this.bee.func_70661_as().func_75492_a(target.field_72450_a, target.field_72448_b, target.field_72449_c, 1.0);
            }
        }
    }

    private static final class BeeGrowCropGoal
    extends EntityAIBase {
        private final EntityBee bee;

        private BeeGrowCropGoal(EntityBee bee) {
            this.bee = bee;
        }

        public boolean func_75250_a() {
            return this.bee.getAnger() == 0 && this.bee.cropsGrownSincePollination < 10 && this.bee.field_70146_Z.nextFloat() >= 0.3f && this.bee.hasNectar() && this.bee.isHiveValid();
        }

        public boolean func_75253_b() {
            return this.func_75250_a();
        }

        public void func_75246_d() {
            this.bee.growNearbyCrops();
        }
    }

    private static final class BeeGoToKnownFlowerGoal
    extends EntityAIBase {
        private final EntityBee bee;
        private int travellingTicks;

        private BeeGoToKnownFlowerGoal(EntityBee bee) {
            this.bee = bee;
            this.func_75248_a(1);
        }

        public boolean func_75250_a() {
            return this.bee.getAnger() == 0 && this.bee.flowerPos != null && this.bee.ticksSincePollination > 600 && !this.bee.isTooFarAway(this.bee.flowerPos) && this.bee.func_174831_c(this.bee.flowerPos) >= 4.0;
        }

        public boolean func_75253_b() {
            return this.func_75250_a();
        }

        public void func_75249_e() {
            this.travellingTicks = 0;
        }

        public void func_75251_c() {
            this.travellingTicks = 0;
            this.bee.func_70661_as().func_75499_g();
        }

        public void func_75246_d() {
            if (this.bee.flowerPos == null || ++this.travellingTicks > 2400 || !this.bee.isFlowerValid(this.bee.flowerPos) || this.bee.isTooFarAway(this.bee.flowerPos)) {
                this.bee.dropFlower();
                return;
            }
            if (!this.bee.func_70661_as().func_75500_f()) {
                return;
            }
            Vec3d target = RandomPositionGenerator.func_75464_a((EntityCreature)this.bee, (int)6, (int)8, (Vec3d)new Vec3d((Vec3i)this.bee.flowerPos).func_72441_c(0.5, 0.6, 0.5));
            if (target != null) {
                this.bee.func_70661_as().func_75492_a(target.field_72450_a, target.field_72448_b, target.field_72449_c, 1.0);
            }
        }
    }

    private static final class BeeGoToHiveGoal
    extends EntityAIBase {
        private final EntityBee bee;
        private final List<BlockPos> blacklistedTargets = new ArrayList<BlockPos>();
        private int travellingTicks;
        private int stuckTicks;
        @Nullable
        private Path lastPath;

        private BeeGoToHiveGoal(EntityBee bee) {
            this.bee = bee;
            this.func_75248_a(1);
        }

        public boolean func_75250_a() {
            return this.bee.getAnger() == 0 && this.bee.hivePos != null && this.bee.isHiveValid() && this.bee.wantsToEnterHive() && this.bee.func_174831_c(this.bee.hivePos) >= 4.0;
        }

        public boolean func_75253_b() {
            return this.func_75250_a();
        }

        public void func_75249_e() {
            this.travellingTicks = 0;
            this.stuckTicks = 0;
            this.lastPath = null;
        }

        public void func_75251_c() {
            this.bee.func_70661_as().func_75499_g();
            this.travellingTicks = 0;
            this.stuckTicks = 0;
            this.lastPath = null;
        }

        public void func_75246_d() {
            if (this.bee.hivePos == null || ++this.travellingTicks > 2400) {
                this.dropAndBlacklistHive();
                return;
            }
            double distanceSq = this.bee.func_174831_c(this.bee.hivePos);
            if (!this.bee.func_70661_as().func_75500_f()) {
                return;
            }
            if (distanceSq < 256.0) {
                if (!this.bee.func_70661_as().func_75492_a((double)this.bee.hivePos.func_177958_n() + 0.5, (double)this.bee.hivePos.func_177956_o() + 0.5, (double)this.bee.hivePos.func_177952_p() + 0.5, 1.0)) {
                    this.dropAndBlacklistHive();
                    return;
                }
                Path path = this.bee.func_70661_as().func_75505_d();
                if (this.lastPath != null && path != null && path.func_75876_a(this.lastPath)) {
                    if (++this.stuckTicks > 60) {
                        this.bee.dropHive();
                        this.stuckTicks = 0;
                    }
                } else {
                    this.lastPath = path;
                    this.stuckTicks = 0;
                }
                return;
            }
            Vec3d target = RandomPositionGenerator.func_75464_a((EntityCreature)this.bee, (int)6, (int)8, (Vec3d)new Vec3d((Vec3i)this.bee.hivePos).func_72441_c(0.5, 0.5, 0.5));
            if (target != null) {
                this.bee.func_70661_as().func_75492_a(target.field_72450_a, target.field_72448_b, target.field_72449_c, 1.0);
            }
        }

        private void dropAndBlacklistHive() {
            if (this.bee.hivePos != null) {
                this.blacklistedTargets.add(this.bee.hivePos.func_185334_h());
                while (this.blacklistedTargets.size() > 3) {
                    this.blacklistedTargets.remove(0);
                }
            }
            this.bee.dropHive();
        }
    }

    private static final class BeeLocateHiveGoal
    extends EntityAIBase {
        private final EntityBee bee;

        private BeeLocateHiveGoal(EntityBee bee) {
            this.bee = bee;
        }

        public boolean func_75250_a() {
            return this.bee.getAnger() == 0 && this.bee.remainingCooldownBeforeLocatingNewHive <= 0 && this.bee.hivePos == null && this.bee.wantsToEnterHive();
        }

        public boolean func_75253_b() {
            return false;
        }

        public void func_75249_e() {
            this.bee.remainingCooldownBeforeLocatingNewHive = 200;
            List blacklist = this.bee.goToHiveGoal == null ? null : this.bee.goToHiveGoal.blacklistedTargets;
            this.bee.hivePos = this.bee.findNearestHive(20, blacklist);
            if (this.bee.hivePos == null && blacklist != null && !blacklist.isEmpty()) {
                blacklist.clear();
                this.bee.hivePos = this.bee.findNearestHive(20);
            }
        }
    }

    private static final class BeePollinateGoal
    extends EntityAIBase {
        private final EntityBee bee;
        private int successfulPollinatingTicks;
        private int pollinatingTicks;
        private int lastSoundTick;
        private boolean pollinating;
        @Nullable
        private Vec3d hoverPos;

        private BeePollinateGoal(EntityBee bee) {
            this.bee = bee;
            this.func_75248_a(1);
        }

        public boolean func_75250_a() {
            if (this.bee.getAnger() > 0 || this.bee.remainingCooldownBeforeLocatingNewFlower > 0 || this.bee.hasNectar() || this.bee.field_70170_p.func_72896_J()) {
                return false;
            }
            this.bee.flowerPos = this.bee.findNearestFlower(5);
            if (this.bee.flowerPos == null) {
                this.bee.dropFlower();
                return false;
            }
            this.bee.moveToFlower(this.bee.flowerPos, 1.2);
            return true;
        }

        public boolean func_75253_b() {
            if (!this.pollinating || this.bee.getAnger() > 0 || this.bee.flowerPos == null || !this.bee.isFlowerValid(this.bee.flowerPos) || this.bee.field_70170_p.func_72896_J() || this.pollinatingTicks > 600) {
                return false;
            }
            return this.successfulPollinatingTicks <= 400 || this.bee.field_70146_Z.nextFloat() < 0.2f;
        }

        public void func_75249_e() {
            this.successfulPollinatingTicks = 0;
            this.pollinatingTicks = 0;
            this.lastSoundTick = 0;
            this.pollinating = true;
            this.hoverPos = null;
            this.bee.setPollinating(true);
            this.bee.ticksSincePollination = 0;
        }

        public void func_75251_c() {
            if (this.successfulPollinatingTicks > 400) {
                this.bee.setHasNectar(true);
            }
            this.pollinating = false;
            this.hoverPos = null;
            this.bee.setPollinating(false);
            this.bee.func_70661_as().func_75499_g();
            this.bee.remainingCooldownBeforeLocatingNewFlower = 200;
        }

        public void func_75246_d() {
            boolean changeHover;
            double z;
            double y;
            if (this.bee.flowerPos == null) {
                return;
            }
            if (++this.pollinatingTicks > 600) {
                this.bee.dropFlower();
                this.pollinating = false;
                this.bee.setPollinating(false);
                return;
            }
            double x = (double)this.bee.flowerPos.func_177958_n() + 0.5;
            if (this.bee.func_70092_e(x, y = (double)this.bee.flowerPos.func_177956_o() + 0.6, z = (double)this.bee.flowerPos.func_177952_p() + 0.5) > 1.0) {
                this.hoverPos = new Vec3d(x, y, z);
                this.moveToHoverPos();
                return;
            }
            if (this.hoverPos == null) {
                this.hoverPos = new Vec3d(x, y, z);
            }
            this.bee.func_70661_as().func_75499_g();
            boolean arrived = this.bee.func_70092_e(this.hoverPos.field_72450_a, this.hoverPos.field_72448_b, this.hoverPos.field_72449_c) <= 0.01;
            boolean bl = changeHover = arrived && this.bee.field_70146_Z.nextInt(25) == 0;
            if (changeHover) {
                this.hoverPos = new Vec3d(x + (double)((this.bee.field_70146_Z.nextFloat() * 2.0f - 1.0f) * 0.33333334f), y, z + (double)((this.bee.field_70146_Z.nextFloat() * 2.0f - 1.0f) * 0.33333334f));
            }
            if (!arrived || changeHover) {
                this.moveToHoverPos();
            } else {
                this.bee.func_70605_aq().field_188491_h = EntityMoveHelper.Action.WAIT;
            }
            if (arrived) {
                this.bee.func_70671_ap().func_75650_a(x, y, z, 10.0f, (float)this.bee.func_70646_bf());
            }
            ++this.successfulPollinatingTicks;
            if (this.bee.field_70146_Z.nextFloat() < 0.05f && this.successfulPollinatingTicks > this.lastSoundTick + 60) {
                this.lastSoundTick = this.successfulPollinatingTicks;
                this.bee.func_184185_a(FFDSounds.BEE_POLLINATE, 1.0f, 1.0f);
            }
        }

        private void moveToHoverPos() {
            this.bee.func_70605_aq().func_75642_a(this.hoverPos.field_72450_a, this.hoverPos.field_72448_b, this.hoverPos.field_72449_c, 0.35);
        }
    }

    private static final class BeeTemptGoal
    extends EntityAIBase {
        private final EntityBee bee;
        @Nullable
        private EntityPlayer player;
        private int cooldown;

        private BeeTemptGoal(EntityBee bee) {
            this.bee = bee;
            this.func_75248_a(3);
        }

        public boolean func_75250_a() {
            if (this.cooldown > 0) {
                --this.cooldown;
                return false;
            }
            this.player = this.bee.field_70170_p.func_72890_a((Entity)this.bee, 10.0);
            return this.player != null && (this.bee.func_70877_b(this.player.func_184614_ca()) || this.bee.func_70877_b(this.player.func_184592_cb()));
        }

        public boolean func_75253_b() {
            return this.func_75250_a();
        }

        public void func_75251_c() {
            this.player = null;
            this.bee.func_70661_as().func_75499_g();
            this.cooldown = 100;
        }

        public void func_75246_d() {
            if (this.player == null) {
                return;
            }
            this.bee.func_70671_ap().func_75651_a((Entity)this.player, (float)this.bee.func_184649_cE() + 20.0f, (float)this.bee.func_70646_bf());
            if (this.bee.func_70068_e((Entity)this.player) < 6.25) {
                this.bee.func_70661_as().func_75499_g();
            } else {
                this.bee.func_70661_as().func_75497_a((Entity)this.player, 1.25);
            }
        }
    }

    private static final class BeeEnterHiveGoal
    extends EntityAIBase {
        private final EntityBee bee;

        private BeeEnterHiveGoal(EntityBee bee) {
            this.bee = bee;
            this.func_75248_a(3);
        }

        public boolean func_75250_a() {
            if (this.bee.getAnger() > 0 || this.bee.hivePos == null || !this.bee.wantsToEnterHive() || this.bee.func_174831_c(this.bee.hivePos) >= 4.0) {
                return false;
            }
            TileEntity tile = this.bee.field_70170_p.func_175625_s(this.bee.hivePos);
            if (!(tile instanceof TileEntityBeehive)) {
                this.bee.dropHive();
                return false;
            }
            if (((TileEntityBeehive)tile).isFullOfBees()) {
                this.bee.dropHive();
                return false;
            }
            return !((TileEntityBeehive)tile).isFireNearby();
        }

        public boolean func_75253_b() {
            return false;
        }

        public void func_75249_e() {
            TileEntity tile = this.bee.field_70170_p.func_175625_s(this.bee.hivePos);
            if (tile instanceof TileEntityBeehive) {
                ((TileEntityBeehive)tile).tryEnterHive(this.bee, this.bee.hasNectar());
            }
        }
    }

    private static final class BeeTargetGoal
    extends EntityAINearestAttackableTarget<EntityPlayer> {
        private final EntityBee bee;

        private BeeTargetGoal(EntityBee bee) {
            super((EntityCreature)bee, EntityPlayer.class, 10, true, false, player -> (bee.angerTarget != null && bee.angerTarget.equals(player.func_110124_au()) || FFDNeutralAnger.universal((EntityLiving)bee)) && EntityBee.canBecomeAngryAt((EntityLivingBase)player));
            this.bee = bee;
        }

        public boolean func_75250_a() {
            return this.bee.getAnger() > 0 && !this.bee.hasStung() && super.func_75250_a();
        }

        public boolean func_75253_b() {
            return this.bee.getAnger() > 0 && !this.bee.hasStung() && EntityBee.canBecomeAngryAt(this.bee.func_70638_az()) && super.func_75253_b();
        }
    }

    private static final class BeeAttackGoal
    extends EntityAIAttackMelee {
        private final EntityBee bee;

        private BeeAttackGoal(EntityBee bee) {
            super((EntityCreature)bee, 1.4, true);
            this.bee = bee;
        }

        public boolean func_75250_a() {
            return this.bee.getAnger() > 0 && !this.bee.hasStung() && EntityBee.canBecomeAngryAt(this.bee.func_70638_az()) && super.func_75250_a();
        }

        public boolean func_75253_b() {
            return this.bee.getAnger() > 0 && !this.bee.hasStung() && EntityBee.canBecomeAngryAt(this.bee.func_70638_az()) && super.func_75253_b();
        }
    }

    private static final class BeeHurtByTarget
    extends EntityAIHurtByTarget {
        private final EntityBee bee;

        private BeeHurtByTarget(EntityBee bee) {
            super((EntityCreature)bee, true, new Class[0]);
            this.bee = bee;
        }

        public boolean func_75250_a() {
            return EntityBee.canBecomeAngryAt(this.bee.func_70643_av()) && super.func_75250_a();
        }

        public void func_75249_e() {
            super.func_75249_e();
            EntityLivingBase target = this.bee.func_70638_az();
            if (target != null && this.bee.getAnger() <= 0) {
                this.bee.setBeeAttacker(target, 400 + this.bee.field_70146_Z.nextInt(380));
            }
        }

        protected void func_179446_a(EntityCreature creatureIn, EntityLivingBase target) {
            if (creatureIn instanceof EntityBee && creatureIn.func_70685_l((Entity)target)) {
                EntityBee other = (EntityBee)creatureIn;
                other.setBeeAttacker(target, 400 + other.field_70146_Z.nextInt(380));
            }
        }
    }

    private static final class BeeMoveHelper
    extends EntityFlyHelper {
        private BeeMoveHelper(EntityBee bee) {
            super((EntityLiving)bee);
        }

        public void func_75641_c() {
            this.field_75648_a.func_189654_d(true);
            if (this.field_188491_h != EntityMoveHelper.Action.MOVE_TO) {
                this.field_75648_a.func_70657_f(0.0f);
                this.field_75648_a.func_191989_p(0.0f);
                return;
            }
            this.field_188491_h = EntityMoveHelper.Action.WAIT;
            double dx = this.field_75646_b - this.field_75648_a.field_70165_t;
            double dy = this.field_75647_c - this.field_75648_a.field_70163_u;
            double dz = this.field_75644_d - this.field_75648_a.field_70161_v;
            if (dx * dx + dy * dy + dz * dz < 2.500000277905201E-7) {
                this.field_75648_a.func_70657_f(0.0f);
                this.field_75648_a.func_191989_p(0.0f);
                return;
            }
            float yaw = (float)(MathHelper.func_181159_b((double)dz, (double)dx) * 57.29577951308232) - 90.0f;
            this.field_75648_a.field_70177_z = this.func_75639_a(this.field_75648_a.field_70177_z, yaw, 90.0f);
            float movementSpeed = (float)(this.field_75645_e * this.field_75648_a.func_110148_a(this.field_75648_a.field_70122_E ? SharedMonsterAttributes.field_111263_d : SharedMonsterAttributes.field_193334_e).func_111126_e());
            this.field_75648_a.func_70659_e(movementSpeed);
            double horizontalDistance = Math.sqrt(dx * dx + dz * dz);
            if (Math.abs(dy) > 1.0E-5 || horizontalDistance > 1.0E-5) {
                float pitch = (float)(-(MathHelper.func_181159_b((double)dy, (double)horizontalDistance) * 57.29577951308232));
                this.field_75648_a.field_70125_A = this.func_75639_a(this.field_75648_a.field_70125_A, pitch, 20.0f);
                this.field_75648_a.func_70657_f(dy > 0.0 ? movementSpeed : -movementSpeed);
            }
        }
    }

    private static final class BeeFlyingNodeProcessor
    extends FlyingNodeProcessor {
        private BeeFlyingNodeProcessor() {
        }

        public int func_186320_a(PathPoint[] options, PathPoint current, PathPoint target, float maxDistance) {
            int count = super.func_186320_a(options, current, target, maxDistance);
            int valid = 0;
            for (int index = 0; index < count; ++index) {
                PathPoint next = options[index];
                int steps = Math.abs(current.field_75839_a - next.field_75839_a) + Math.abs(current.field_75837_b - next.field_75837_b) + Math.abs(current.field_75838_c - next.field_75838_c);
                if (steps > 1 && this.field_186326_b.field_70170_p.func_184143_b(this.field_186326_b.func_174813_aQ().func_72317_d((double)(current.field_75839_a + next.field_75839_a + 1) * 0.5 - this.field_186326_b.field_70165_t, (double)(current.field_75837_b + next.field_75837_b) * 0.5 - this.field_186326_b.field_70163_u, (double)(current.field_75838_c + next.field_75838_c + 1) * 0.5 - this.field_186326_b.field_70161_v))) continue;
                options[valid++] = next;
            }
            return valid;
        }
    }
}

