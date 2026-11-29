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
package xy177.farmersfuturedelight.common.entity;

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
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.vibration.FFDVibrations;

public final class EntityCamel
extends AbstractHorse {
    private static final DataParameter<Integer> POSE = EntityDataManager.func_187226_a(EntityCamel.class, (DataSerializer)DataSerializers.field_187192_b);
    private static final DataParameter<Boolean> DASHING = EntityDataManager.func_187226_a(EntityCamel.class, (DataSerializer)DataSerializers.field_187198_h);
    private static final DataParameter<Integer> DASH_END = EntityDataManager.func_187226_a(EntityCamel.class, (DataSerializer)DataSerializers.field_187192_b);
    public static final int SIT_TICKS = 40;
    public static final int STAND_TICKS = 52;
    private static final int DASH_COOLDOWN = 55;
    private static final float ADULT_HEIGHT = 2.375f;
    private static final float SIT_DROP = 1.43f;
    public static final ResourceLocation LOOT = new ResourceLocation("farmers_future_delight", "entities/camel");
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
        this.func_110234_j(true);
        this.func_98054_a(false);
        this.field_70138_W = 1.5f;
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(POSE, (Object)0);
        this.field_70180_af.func_187214_a(DASHING, (Object)false);
        this.field_70180_af.func_187214_a(DASH_END, (Object)0);
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(32.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.09);
        this.func_110148_a(field_110271_bv).func_111128_a(0.42);
    }

    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIPanic((EntityCreature)this, 2.0));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAIMate((EntityAnimal)this, 1.0, EntityCamel.class));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new EntityAITempt((EntityCreature)this, 2.5, Item.func_150898_a((Block)Blocks.field_150434_aF), false));
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new EntityAIFollowParent((EntityAnimal)this, 2.5));
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new EntityAIWanderAvoidWater((EntityCreature)this, 2.0));
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityPlayer.class, 6.0f));
        this.field_70714_bg.func_75776_a(7, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
    }

    public boolean func_70601_bi() {
        return this.field_70170_p.func_180495_p(new BlockPos((Entity)this).func_177977_b()).func_177230_c() == Blocks.field_150354_m && this.field_70170_p.func_175699_k(new BlockPos((Entity)this)) > 8;
    }

    public boolean func_190685_dA() {
        return !this.func_70631_g_();
    }

    public boolean func_190684_dE() {
        return false;
    }

    public boolean func_70877_b(ItemStack stack) {
        return stack.func_77973_b() == Item.func_150898_a((Block)Blocks.field_150434_aF);
    }

    public boolean func_70878_b(EntityAnimal mate) {
        return mate instanceof EntityCamel && mate != this && this.func_70880_s() && mate.func_70880_s() && !this.func_184207_aI() && !mate.func_184207_aI();
    }

    public EntityAgeable func_90011_a(EntityAgeable mate) {
        return new EntityCamel(this.field_70170_p);
    }

    public boolean func_184645_a(EntityPlayer player, EnumHand hand) {
        ItemStack held = player.func_184586_b(hand);
        if (player.func_70093_af() && !this.func_70631_g_()) {
            this.func_110199_f(player);
            return true;
        }
        if (this.func_70877_b(held)) {
            boolean breed;
            boolean heal = this.func_110143_aJ() < this.func_110138_aP();
            boolean bl = breed = !this.func_70631_g_() && this.func_70874_b() == 0 && !this.func_70880_s();
            if (!(heal || breed || this.func_70631_g_())) {
                return false;
            }
            if (!this.field_70170_p.field_72995_K) {
                if (heal) {
                    this.func_70691_i(2.0f);
                }
                if (breed) {
                    this.func_146082_f(player);
                }
                if (this.func_70631_g_()) {
                    this.func_175501_a((int)((float)(-this.func_70874_b()) * 0.005f), true);
                }
                this.func_184185_a(FFDSounds.CAMEL_EAT, 1.0f, this.func_70647_i());
                FFDVibrations.emit(this.field_70170_p, FFDVibrations.Event.EAT, this.func_180425_c(), (Entity)this, null);
                if (!player.field_71075_bZ.field_75098_d) {
                    held.func_190918_g(1);
                }
            }
            return true;
        }
        if (!this.func_70631_g_() && !this.func_110257_ck() && held.func_77973_b() == Items.field_151141_av) {
            if (!this.field_70170_p.field_72995_K) {
                ItemStack saddle = held.func_77946_l();
                saddle.func_190920_e(1);
                this.field_110296_bG.func_70299_a(0, saddle);
                if (!player.field_71075_bZ.field_75098_d) {
                    held.func_190918_g(1);
                }
            }
            return true;
        }
        if (!this.canFitPassenger()) {
            return false;
        }
        if (!this.field_70170_p.field_72995_K) {
            player.func_184220_m((Entity)this);
        }
        return true;
    }

    public void func_76316_a(IInventory inventory) {
        boolean saddled = this.func_110257_ck();
        this.func_110232_cE();
        if (!this.field_70170_p.field_72995_K && !saddled && this.func_110257_ck()) {
            this.func_184185_a(FFDSounds.CAMEL_SADDLE, 1.0f, 1.0f);
        }
    }

    private boolean canFitPassenger() {
        return !this.func_70631_g_() && this.func_184188_bt().size() < 2 && !this.func_70090_H();
    }

    protected boolean func_184219_q(Entity passenger) {
        return this.canFitPassenger();
    }

    public boolean isSitting() {
        return ((Integer)this.field_70180_af.func_187225_a(POSE) & 1) != 0;
    }

    public int getPoseTicks() {
        int pose = (Integer)this.field_70180_af.func_187225_a(POSE);
        return pose == 0 ? 52 : Math.max(0, this.poseElapsed(pose));
    }

    private int poseElapsed(int pose) {
        int elapsed = (int)this.field_70170_p.func_82737_E() - (pose >>> 1) & Integer.MAX_VALUE;
        return elapsed > 0x3FFFFFFF ? elapsed + Integer.MIN_VALUE : elapsed;
    }

    private void updatePoseAnimation() {
        int pose = (Integer)this.field_70180_af.func_187225_a(POSE);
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
            this.poseAnimationStart = this.field_70173_aa;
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
        int tick = (int)this.field_70170_p.func_82737_E();
        this.field_70180_af.func_187227_b(POSE, (Object)(instantly && !sit ? 0 : tick << 1 | (sit ? 1 : 0)));
        this.func_98054_a(this.func_70631_g_());
        if (sit) {
            this.func_70661_as().func_75499_g();
        }
        if (!this.field_70170_p.field_72995_K) {
            FFDVibrations.emit(this.field_70170_p, FFDVibrations.Event.ENTITY_ACTION, this.func_180425_c(), (Entity)this, null);
        }
        if (!instantly) {
            this.func_184185_a(sit ? FFDSounds.CAMEL_SIT : FFDSounds.CAMEL_STAND, 1.0f, 1.0f);
        }
    }

    private boolean canStand() {
        return this.field_70170_p.func_184144_a((Entity)this, this.func_174813_aQ().func_72321_a(0.0, (double)(this.standingHeight() - this.field_70131_O), 0.0)).isEmpty();
    }

    public void func_70636_d() {
        if (this.field_70170_p.field_72995_K) {
            if (this.idleAnimationDelay-- <= 0) {
                this.idleAnimationStart = this.field_70173_aa;
                this.idleAnimationDelay = 80 + this.field_70146_Z.nextInt(40);
            }
        } else {
            Entity controller = this.func_184179_bs();
            if (this.isSitting() && this.func_70090_H()) {
                this.changePose(false, true);
            } else if (this.isSitting() && !this.isChangingPose() && this.canStand() && (controller instanceof EntityLivingBase && ((EntityLivingBase)controller).field_191988_bg > 0.0f || this.func_110167_bD() || !this.func_70661_as().func_75500_f())) {
                this.changePose(false, false);
            } else if (!(this.isChangingPose() || !this.field_70122_E || this.func_70090_H() || this.func_110167_bD() || this.func_184207_aI() || this.isSitting() && !this.canStand() || !this.func_70661_as().func_75500_f() || this.field_70173_aa < this.nextRestAttempt)) {
                this.changePose(!this.isSitting(), false);
                this.nextRestAttempt = this.field_70173_aa + 400 + this.field_70146_Z.nextInt(400);
            }
            int cooldown = this.getDashCooldown();
            if (this.isDashing() && cooldown < 50 && (this.field_70122_E || this.func_70090_H() || this.func_184218_aH())) {
                this.field_70180_af.func_187227_b(DASHING, (Object)false);
            }
            if (cooldown == 0 && (Integer)this.field_70180_af.func_187225_a(DASH_END) != 0) {
                this.field_70180_af.func_187227_b(DASH_END, (Object)0);
                this.func_184185_a(FFDSounds.CAMEL_DASH_READY, 1.0f, 1.0f);
            }
        }
        super.func_70636_d();
        if (this.field_70170_p.field_72995_K) {
            this.updatePoseAnimation();
            double deltaX = this.field_70165_t - this.field_70169_q;
            double deltaZ = this.field_70161_v - this.field_70166_s;
            float speed = !this.isSitting() && !this.isDashing() ? Math.min(1.0f, MathHelper.func_76133_a((double)(deltaX * deltaX + deltaZ * deltaZ)) * 6.0f) : 0.0f;
            this.previousStrideAmount = this.strideAmount;
            this.strideAmount += (speed - this.strideAmount) * 0.2f;
            this.stride += this.strideAmount;
        }
    }

    public boolean func_70097_a(DamageSource source, float amount) {
        if (!super.func_70097_a(source, amount)) {
            return false;
        }
        if (!this.field_70170_p.field_72995_K && this.isSitting() && this.canStand()) {
            this.changePose(false, true);
        }
        return true;
    }

    protected boolean func_70610_aX() {
        return this.refusesMovement() || super.func_70610_aX();
    }

    public boolean func_82171_bF() {
        return !this.refusesMovement() && this.func_184179_bs() instanceof EntityPlayer;
    }

    public boolean func_184776_b() {
        return !this.refusesMovement() && this.func_110257_ck();
    }

    public void func_110206_u(int strength) {
        if (strength > 0 && this.field_70170_p.field_72995_K && this.func_184186_bw() && this.canStartDash()) {
            this.queuedDash = EntityCamel.dashPower(strength);
        }
    }

    public void func_184775_b(int strength) {
        if (!this.field_70170_p.field_72995_K && this.canStartDash()) {
            this.field_70180_af.func_187227_b(DASH_END, (Object)((int)this.field_70170_p.func_82737_E() + 55));
            this.field_70180_af.func_187227_b(DASHING, (Object)true);
            this.func_184185_a(FFDSounds.CAMEL_DASH, 1.0f, 1.0f);
            FFDVibrations.emit(this.field_70170_p, FFDVibrations.Event.ENTITY_ACTION, this.func_180425_c(), (Entity)this, null);
        }
    }

    private boolean canStartDash() {
        return this.func_184776_b() && this.field_70122_E && this.getDashCooldown() == 0;
    }

    private static float dashPower(int strength) {
        return strength >= 90 ? 1.0f : 0.4f + 0.4f * (float)Math.max(0, strength) / 90.0f;
    }

    public void func_191986_a(float strafe, float vertical, float forward) {
        float power = this.queuedDash;
        this.queuedDash = 0.0f;
        if (this.refusesMovement() && this.field_70122_E) {
            this.field_70179_y = 0.0;
            this.field_70159_w = 0.0;
            super.func_191986_a(0.0f, vertical, 0.0f);
            return;
        }
        Entity controller = this.func_184179_bs();
        if (power > 0.0f && this.field_70170_p.field_72995_K && this.func_184186_bw() && controller instanceof EntityPlayer && this.func_110257_ck() && this.field_70122_E) {
            float yaw = controller.field_70177_z * ((float)Math.PI / 180);
            double momentum = (double)(power * 22.2222f) * this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111126_e();
            this.field_70159_w -= (double)MathHelper.func_76126_a((float)yaw) * momentum;
            this.field_70181_x += (double)(1.4285f * power) * this.func_110215_cj();
            this.field_70179_y += (double)MathHelper.func_76134_b((float)yaw) * momentum;
            this.field_70160_al = true;
            this.predictedDashEnd = (int)this.field_70170_p.func_82737_E() + 55;
        }
        super.func_191986_a(strafe, vertical, forward);
    }

    public void func_70659_e(float speed) {
        Entity controller = this.func_184179_bs();
        super.func_70659_e(controller instanceof EntityPlayer && this.func_110257_ck() && this.getDashCooldown() == 0 && controller.func_70051_ag() ? speed + 0.1f : speed);
    }

    public void func_184232_k(Entity passenger) {
        double offset;
        if (!this.func_184196_w(passenger)) {
            return;
        }
        boolean front = this.func_184188_bt().get(0) == passenger;
        double d = offset = front ? 0.5 : -0.7;
        if (this.func_184188_bt().size() > 1 && passenger instanceof EntityAnimal) {
            offset += 0.2;
        }
        float yaw = this.field_70177_z * ((float)Math.PI / 180);
        passenger.func_70107_b(this.field_70165_t - (double)MathHelper.func_76126_a((float)yaw) * offset, this.field_70163_u + this.passengerHeight(front) + passenger.func_70033_W(), this.field_70161_v + (double)MathHelper.func_76134_b((float)yaw) * offset);
    }

    private double passengerHeight(boolean front) {
        float flex;
        int duration;
        double standing = (double)this.standingHeight() - 0.375;
        boolean sitting = this.isSitting();
        int elapsed = this.getPoseTicks();
        int n = duration = sitting ? 40 : 52;
        float f = sitting ? (front ? 0.5f : 0.1f) : (flex = front ? 0.6f : 0.35f);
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
        return this.func_70631_g_() ? 1.4f : 2.375f;
    }

    public void func_98054_a(boolean child) {
        float standing = child ? 1.4f : 2.375f;
        this.func_70105_a(child ? 0.95f : 1.7f, this.isSitting() ? (child ? 0.425f : standing - 1.43f) : standing);
    }

    public float func_70047_e() {
        return this.isSitting() ? (this.func_70631_g_() ? 0.41f : 0.845f) : (this.func_70631_g_() ? 1.38f : 2.275f);
    }

    public void func_184206_a(DataParameter<?> key) {
        super.func_184206_a(key);
        if (POSE.equals(key)) {
            this.func_98054_a(this.func_70631_g_());
        }
        if (DASHING.equals(key) && this.isDashing()) {
            this.dashAnimationStart = this.field_70173_aa;
        }
        if (DASH_END.equals(key)) {
            this.predictedDashEnd = 0;
        }
    }

    public boolean isDashing() {
        return (Boolean)this.field_70180_af.func_187225_a(DASHING);
    }

    public int dashAnimationStart() {
        return this.dashAnimationStart;
    }

    public int idleAnimationStart() {
        return this.idleAnimationStart;
    }

    public int getDashCooldown() {
        int tick = (int)this.field_70170_p.func_82737_E();
        int end = (Integer)this.field_70180_af.func_187225_a(DASH_END);
        int actual = end == 0 ? 0 : end - tick;
        int predicted = this.predictedDashEnd == 0 ? 0 : this.predictedDashEnd - tick;
        return MathHelper.func_76125_a((int)Math.max(actual, predicted), (int)0, (int)55);
    }

    public float getStride(float partial) {
        return (this.stride - this.strideAmount * (1.0f - partial)) * (this.func_70631_g_() ? 3.0f : 1.0f);
    }

    public float getStrideAmount(float partial) {
        return this.previousStrideAmount + (this.strideAmount - this.previousStrideAmount) * partial;
    }

    protected SoundEvent func_184639_G() {
        return FFDSounds.CAMEL_AMBIENT;
    }

    protected SoundEvent func_184601_bQ(DamageSource source) {
        return FFDSounds.CAMEL_HURT;
    }

    protected SoundEvent func_184615_bR() {
        return FFDSounds.CAMEL_DEATH;
    }

    protected void func_180429_a(BlockPos pos, Block block) {
        this.func_184185_a(block == Blocks.field_150354_m || block == Blocks.field_192444_dS ? FFDSounds.CAMEL_STEP_SAND : FFDSounds.CAMEL_STEP, 1.0f, 1.0f);
    }

    @Nullable
    protected ResourceLocation func_184647_J() {
        return LOOT;
    }

    public void func_70014_b(NBTTagCompound tag) {
        super.func_70014_b(tag);
        tag.func_74768_a("CamelPose", ((Integer)this.field_70180_af.func_187225_a(POSE)).intValue());
    }

    public void func_70037_a(NBTTagCompound tag) {
        super.func_70037_a(tag);
        this.func_110234_j(true);
        this.field_70180_af.func_187227_b(POSE, (Object)tag.func_74762_e("CamelPose"));
        this.func_98054_a(this.func_70631_g_());
    }

    public static enum PoseAnimation {
        NONE,
        SIT_DOWN,
        SITTING,
        STAND_UP;

    }
}

