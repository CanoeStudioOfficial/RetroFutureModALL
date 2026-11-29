/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  javax.annotation.Nullable
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityBodyHelper
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.EnumCreatureAttribute
 *  net.minecraft.entity.IEntityLivingData
 *  net.minecraft.entity.MoverType
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityMoveHelper
 *  net.minecraft.entity.monster.EntityMob
 *  net.minecraft.entity.passive.EntityOcelot
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.DamageSource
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
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.entity;

import com.google.common.base.Predicate;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityBodyHelper;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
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
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDEntityLootTables;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class EntityPhantom
extends EntityMob {
    private static final DataParameter<Integer> SIZE = EntityDataManager.func_187226_a(EntityPhantom.class, (DataSerializer)DataSerializers.field_187192_b);
    private static final float BASE_WIDTH = 0.9f;
    private static final float BASE_HEIGHT = 0.5f;
    private static final float FLAP_DEGREES_PER_TICK = 7.448451f;
    private static final int TICKS_PER_FLAP = MathHelper.func_76123_f((float)24.166098f);
    private Vec3d moveTargetPoint = Vec3d.field_186680_a;
    @Nullable
    private BlockPos anchorPoint;
    private AttackPhase attackPhase = AttackPhase.CIRCLE;

    public EntityPhantom(World world) {
        super(world);
        this.func_70105_a(0.9f, 0.5f);
        this.func_189654_d(true);
        this.field_70728_aV = 5;
        this.field_70765_h = new PhantomMoveHelper(this);
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(SIZE, (Object)0);
    }

    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new PhantomAttackStrategyGoal(this));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new PhantomSweepAttackGoal(this));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new PhantomCircleAroundAnchorGoal(this));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new PhantomAttackPlayerTargetGoal(this));
    }

    protected EntityBodyHelper func_184650_s() {
        return new PhantomBodyHelper(this);
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(20.0);
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(6.0);
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(64.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.1);
    }

    public IEntityLivingData func_180482_a(DifficultyInstance difficulty, @Nullable IEntityLivingData livingData) {
        this.anchorPoint = this.func_180425_c().func_177981_b(5);
        this.setPhantomSize(0);
        return super.func_180482_a(difficulty, livingData);
    }

    public void func_70636_d() {
        super.func_70636_d();
        if (!this.field_70170_p.field_72995_K) {
            this.burnInDaylight();
            return;
        }
        float animation = MathHelper.func_76134_b((float)((float)(this.getUniqueFlapTickOffset() + this.field_70173_aa) * 7.448451f * ((float)Math.PI / 180) + (float)Math.PI));
        float nextAnimation = MathHelper.func_76134_b((float)((float)(this.getUniqueFlapTickOffset() + this.field_70173_aa + 1) * 7.448451f * ((float)Math.PI / 180) + (float)Math.PI));
        if (animation > 0.0f && nextAnimation <= 0.0f) {
            this.field_70170_p.func_184134_a(this.field_70165_t, this.field_70163_u, this.field_70161_v, FFDSounds.PHANTOM_FLAP, this.func_184176_by(), 0.95f + this.field_70146_Z.nextFloat() * 0.05f, 0.95f + this.field_70146_Z.nextFloat() * 0.05f, false);
        }
        float width = this.field_70130_N * 1.48f;
        float xOffset = MathHelper.func_76134_b((float)(this.field_70177_z * ((float)Math.PI / 180))) * width;
        float zOffset = MathHelper.func_76126_a((float)(this.field_70177_z * ((float)Math.PI / 180))) * width;
        float yOffset = (0.3f + animation * 0.45f) * this.field_70131_O * 2.5f;
        this.field_70170_p.func_175688_a(EnumParticleTypes.TOWN_AURA, this.field_70165_t + (double)xOffset, this.field_70163_u + (double)yOffset, this.field_70161_v + (double)zOffset, 0.0, 0.0, 0.0, new int[0]);
        this.field_70170_p.func_175688_a(EnumParticleTypes.TOWN_AURA, this.field_70165_t - (double)xOffset, this.field_70163_u + (double)yOffset, this.field_70161_v - (double)zOffset, 0.0, 0.0, 0.0, new int[0]);
    }

    public void func_191986_a(float strafe, float vertical, float forward) {
        if (this.func_70090_H()) {
            this.func_191958_b(strafe, vertical, forward, 0.02f);
            this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
            this.field_70159_w *= 0.8;
            this.field_70181_x *= 0.8;
            this.field_70179_y *= 0.8;
        } else if (this.func_180799_ab()) {
            this.func_191958_b(strafe, vertical, forward, 0.02f);
            this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
            this.field_70159_w *= 0.5;
            this.field_70181_x *= 0.5;
            this.field_70179_y *= 0.5;
        } else {
            this.func_191958_b(strafe, vertical, forward, 0.2f);
            this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
            this.field_70159_w *= 0.91;
            this.field_70181_x *= 0.91;
            this.field_70179_y *= 0.91;
        }
    }

    public void func_180430_e(float distance, float damageMultiplier) {
    }

    public boolean func_70617_f_() {
        return false;
    }

    public boolean func_70648_aU() {
        return true;
    }

    public EnumCreatureAttribute func_70668_bt() {
        return EnumCreatureAttribute.UNDEAD;
    }

    public boolean func_70112_a(double distance) {
        return true;
    }

    public SoundCategory func_184176_by() {
        return SoundCategory.HOSTILE;
    }

    protected SoundEvent func_184639_G() {
        return FFDSounds.PHANTOM_AMBIENT;
    }

    protected SoundEvent func_184601_bQ(DamageSource source) {
        return FFDSounds.PHANTOM_HURT;
    }

    protected SoundEvent func_184615_bR() {
        return FFDSounds.PHANTOM_DEATH;
    }

    protected ResourceLocation func_184647_J() {
        return FFDEntityLootTables.PHANTOM;
    }

    public void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        if (this.anchorPoint != null) {
            compound.func_74768_a("AX", this.anchorPoint.func_177958_n());
            compound.func_74768_a("AY", this.anchorPoint.func_177956_o());
            compound.func_74768_a("AZ", this.anchorPoint.func_177952_p());
        }
        compound.func_74768_a("Size", this.getPhantomSize());
    }

    public void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.anchorPoint = compound.func_150297_b("AX", 3) && compound.func_150297_b("AY", 3) && compound.func_150297_b("AZ", 3) ? new BlockPos(compound.func_74762_e("AX"), compound.func_74762_e("AY"), compound.func_74762_e("AZ")) : null;
        this.setPhantomSize(compound.func_74762_e("Size"));
    }

    public void func_184206_a(DataParameter<?> key) {
        if (SIZE.equals(key)) {
            this.updatePhantomSizeInfo();
        }
        super.func_184206_a(key);
    }

    public int getPhantomSize() {
        return (Integer)this.field_70180_af.func_187225_a(SIZE);
    }

    public void setPhantomSize(int size) {
        this.field_70180_af.func_187227_b(SIZE, (Object)MathHelper.func_76125_a((int)size, (int)0, (int)64));
        this.updatePhantomSizeInfo();
    }

    public int getUniqueFlapTickOffset() {
        return this.func_145782_y() * 3;
    }

    public float getRenderPitch(float partialTicks) {
        float pitch = this.field_70127_C + (this.field_70125_A - this.field_70127_C) * partialTicks;
        if (Math.abs(pitch) > 0.01f) {
            return MathHelper.func_76131_a((float)pitch, (float)-90.0f, (float)90.0f);
        }
        double movementX = this.field_70165_t - this.field_70169_q;
        double movementY = this.field_70163_u - this.field_70167_r;
        double movementZ = this.field_70161_v - this.field_70166_s;
        double horizontal = Math.sqrt(movementX * movementX + movementZ * movementZ);
        if (horizontal <= 1.0E-5 || Math.abs(movementY) <= 1.0E-5) {
            return pitch;
        }
        return MathHelper.func_76131_a((float)((float)(MathHelper.func_181159_b((double)movementY, (double)horizontal) * 57.2957763671875)), (float)-90.0f, (float)90.0f);
    }

    private void updatePhantomSizeInfo() {
        float scale = 1.0f + 0.15f * (float)this.getPhantomSize();
        this.func_70105_a(0.9f * scale, 0.5f * scale);
        if (this.func_110148_a(SharedMonsterAttributes.field_111264_e) != null) {
            this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(6.0 + (double)this.getPhantomSize());
        }
    }

    private void burnInDaylight() {
        if (!(this.func_70089_S() && this.field_70170_p.field_73011_w.func_191066_m() && this.field_70170_p.func_72935_r())) {
            return;
        }
        float brightness = this.func_70013_c();
        BlockPos eyePos = new BlockPos(this.field_70165_t, this.field_70163_u + (double)this.func_70047_e(), this.field_70161_v);
        if (brightness <= 0.5f || this.field_70146_Z.nextFloat() * 30.0f >= (brightness - 0.4f) * 2.0f || this.func_70026_G() || !this.field_70170_p.func_175678_i(eyePos)) {
            return;
        }
        ItemStack head = this.func_184582_a(EntityEquipmentSlot.HEAD);
        if (head.func_190926_b()) {
            this.func_70015_d(8);
            return;
        }
        if (head.func_77984_f()) {
            head.func_77964_b(head.func_77952_i() + this.field_70146_Z.nextInt(2));
            if (head.func_77952_i() >= head.func_77958_k()) {
                this.func_70669_a(head);
                this.func_184201_a(EntityEquipmentSlot.HEAD, ItemStack.field_190927_a);
            }
        }
    }

    private boolean canAttackTarget(EntityLivingBase target, double range) {
        EntityPlayer player;
        if (target == null || target == this || !target.func_70089_S() || this.func_184191_r((Entity)target) || !this.func_70685_l((Entity)target)) {
            return false;
        }
        if (target instanceof EntityPlayer && ((player = (EntityPlayer)target).func_175149_v() || player.func_184812_l_())) {
            return false;
        }
        return range < 0.0 || this.func_70068_e((Entity)target) <= range * range;
    }

    private static final class PhantomAttackPlayerTargetGoal
    extends EntityAIBase {
        private final EntityPhantom phantom;
        private int nextScanTick = 20;

        private PhantomAttackPlayerTargetGoal(EntityPhantom phantom) {
            this.phantom = phantom;
        }

        public boolean func_75250_a() {
            if (this.nextScanTick > 0) {
                --this.nextScanTick;
                return false;
            }
            this.nextScanTick = 60;
            AxisAlignedBB searchBox = this.phantom.func_174813_aQ().func_72314_b(16.0, 64.0, 16.0);
            List players = this.phantom.field_70170_p.func_175647_a(EntityPlayer.class, searchBox, (Predicate)new Predicate<EntityPlayer>(){

                public boolean apply(@Nullable EntityPlayer player) {
                    return player != null && phantom.canAttackTarget((EntityLivingBase)player, 64.0);
                }
            });
            if (players.isEmpty()) {
                return false;
            }
            Collections.sort(players, new Comparator<EntityPlayer>(){

                @Override
                public int compare(EntityPlayer first, EntityPlayer second) {
                    return Double.compare(second.field_70163_u, first.field_70163_u);
                }
            });
            this.phantom.func_70624_b((EntityLivingBase)players.get(0));
            return true;
        }

        public boolean func_75253_b() {
            return this.phantom.canAttackTarget(this.phantom.func_70638_az(), -1.0);
        }
    }

    private static final class PhantomCircleAroundAnchorGoal
    extends PhantomMoveTargetGoal {
        private float angle;
        private float distance;
        private float heightOffset;
        private float clockwise;

        private PhantomCircleAroundAnchorGoal(EntityPhantom phantom) {
            super(phantom);
        }

        public boolean func_75250_a() {
            return this.phantom.func_70638_az() == null || this.phantom.attackPhase == AttackPhase.CIRCLE;
        }

        public void func_75249_e() {
            this.distance = 5.0f + this.phantom.field_70146_Z.nextFloat() * 10.0f;
            this.heightOffset = -4.0f + this.phantom.field_70146_Z.nextFloat() * 9.0f;
            this.clockwise = this.phantom.field_70146_Z.nextBoolean() ? 1.0f : -1.0f;
            this.selectNext();
        }

        public void func_75246_d() {
            if (this.phantom.field_70146_Z.nextInt(350) == 0) {
                this.heightOffset = -4.0f + this.phantom.field_70146_Z.nextFloat() * 9.0f;
            }
            if (this.phantom.field_70146_Z.nextInt(250) == 0) {
                this.distance += 1.0f;
                if (this.distance > 15.0f) {
                    this.distance = 5.0f;
                    this.clockwise = -this.clockwise;
                }
            }
            if (this.phantom.field_70146_Z.nextInt(450) == 0) {
                this.angle = this.phantom.field_70146_Z.nextFloat() * ((float)Math.PI * 2);
                this.selectNext();
            }
            if (this.touchingTarget()) {
                this.selectNext();
            }
            if (((EntityPhantom)this.phantom).moveTargetPoint.field_72448_b < this.phantom.field_70163_u && !this.phantom.field_70170_p.func_175623_d(this.phantom.func_180425_c().func_177977_b())) {
                this.heightOffset = Math.max(1.0f, this.heightOffset);
                this.selectNext();
            }
            if (((EntityPhantom)this.phantom).moveTargetPoint.field_72448_b > this.phantom.field_70163_u && !this.phantom.field_70170_p.func_175623_d(this.phantom.func_180425_c().func_177984_a())) {
                this.heightOffset = Math.min(-1.0f, this.heightOffset);
                this.selectNext();
            }
        }

        private void selectNext() {
            if (this.phantom.anchorPoint == null) {
                this.phantom.anchorPoint = this.phantom.func_180425_c();
            }
            this.angle += this.clockwise * 15.0f * ((float)Math.PI / 180);
            this.phantom.moveTargetPoint = new Vec3d((Vec3i)this.phantom.anchorPoint).func_72441_c((double)(this.distance * MathHelper.func_76134_b((float)this.angle)), (double)(-4.0f + this.heightOffset), (double)(this.distance * MathHelper.func_76126_a((float)this.angle)));
        }
    }

    private static final class PhantomSweepAttackGoal
    extends PhantomMoveTargetGoal {
        private boolean scaredOfCat;
        private int catSearchTick;

        private PhantomSweepAttackGoal(EntityPhantom phantom) {
            super(phantom);
        }

        public boolean func_75250_a() {
            return this.phantom.func_70638_az() != null && this.phantom.attackPhase == AttackPhase.SWOOP;
        }

        public boolean func_75253_b() {
            EntityLivingBase target = this.phantom.func_70638_az();
            if (!this.phantom.canAttackTarget(target, -1.0) || !this.func_75250_a()) {
                return false;
            }
            if (this.phantom.field_70173_aa > this.catSearchTick) {
                this.catSearchTick = this.phantom.field_70173_aa + 20;
                List cats = this.phantom.field_70170_p.func_175647_a(EntityOcelot.class, this.phantom.func_174813_aQ().func_186662_g(16.0), (Predicate)new Predicate<EntityOcelot>(){

                    public boolean apply(@Nullable EntityOcelot cat) {
                        return cat != null && cat.func_70089_S();
                    }
                });
                for (EntityOcelot cat : cats) {
                    cat.func_184185_a(SoundEvents.field_189106_R, 1.0f, 1.0f);
                }
                this.scaredOfCat = !cats.isEmpty();
            }
            return !this.scaredOfCat;
        }

        public void func_75251_c() {
            this.phantom.func_70624_b(null);
            this.phantom.attackPhase = AttackPhase.CIRCLE;
        }

        public void func_75246_d() {
            EntityLivingBase target = this.phantom.func_70638_az();
            if (target == null) {
                return;
            }
            this.phantom.moveTargetPoint = new Vec3d(target.field_70165_t, target.func_174813_aQ().field_72338_b + (double)target.field_70131_O * 0.5, target.field_70161_v);
            if (this.phantom.func_174813_aQ().func_186662_g(0.2).func_72326_a(target.func_174813_aQ())) {
                if (this.phantom.func_70652_k((Entity)target)) {
                    this.phantom.func_184185_a(FFDSounds.PHANTOM_BITE, 0.3f, 0.95f + this.phantom.field_70146_Z.nextFloat() * 0.1f);
                }
                this.phantom.attackPhase = AttackPhase.CIRCLE;
            } else if (this.phantom.field_70123_F || this.phantom.field_70737_aN > 0) {
                this.phantom.attackPhase = AttackPhase.CIRCLE;
            }
        }
    }

    private static final class PhantomAttackStrategyGoal
    extends EntityAIBase {
        private final EntityPhantom phantom;
        private int nextSweepTick;

        private PhantomAttackStrategyGoal(EntityPhantom phantom) {
            this.phantom = phantom;
        }

        public boolean func_75250_a() {
            return this.phantom.canAttackTarget(this.phantom.func_70638_az(), -1.0);
        }

        public void func_75249_e() {
            this.nextSweepTick = 10;
            this.phantom.attackPhase = AttackPhase.CIRCLE;
            this.setAnchorAboveTarget();
        }

        public void func_75251_c() {
            if (this.phantom.anchorPoint != null) {
                BlockPos top = this.phantom.field_70170_p.func_175645_m(this.phantom.anchorPoint);
                this.phantom.anchorPoint = top.func_177981_b(10 + this.phantom.field_70146_Z.nextInt(20));
            }
        }

        public void func_75246_d() {
            if (this.phantom.attackPhase != AttackPhase.CIRCLE) {
                return;
            }
            --this.nextSweepTick;
            if (this.nextSweepTick <= 0) {
                this.phantom.attackPhase = AttackPhase.SWOOP;
                this.setAnchorAboveTarget();
                this.nextSweepTick = (8 + this.phantom.field_70146_Z.nextInt(4)) * 20;
                this.phantom.func_184185_a(FFDSounds.PHANTOM_SWOOP, 10.0f, 0.95f + this.phantom.field_70146_Z.nextFloat() * 0.1f);
            }
        }

        private void setAnchorAboveTarget() {
            EntityLivingBase target = this.phantom.func_70638_az();
            if (target == null || this.phantom.anchorPoint == null) {
                return;
            }
            BlockPos anchor = target.func_180425_c().func_177981_b(20 + this.phantom.field_70146_Z.nextInt(20));
            if (anchor.func_177956_o() < this.phantom.field_70170_p.func_181545_F()) {
                anchor = new BlockPos(anchor.func_177958_n(), this.phantom.field_70170_p.func_181545_F() + 1, anchor.func_177952_p());
            }
            this.phantom.anchorPoint = anchor;
        }
    }

    private static abstract class PhantomMoveTargetGoal
    extends EntityAIBase {
        protected final EntityPhantom phantom;

        private PhantomMoveTargetGoal(EntityPhantom phantom) {
            this.phantom = phantom;
            this.func_75248_a(1);
        }

        protected boolean touchingTarget() {
            return this.phantom.moveTargetPoint.func_186679_c(this.phantom.field_70165_t, this.phantom.field_70163_u, this.phantom.field_70161_v) < 4.0;
        }
    }

    private static final class PhantomBodyHelper
    extends EntityBodyHelper {
        private final EntityPhantom phantom;

        private PhantomBodyHelper(EntityPhantom phantom) {
            super((EntityLivingBase)phantom);
            this.phantom = phantom;
        }

        public void func_75664_a() {
            this.phantom.field_70759_as = this.phantom.field_70761_aq;
            this.phantom.field_70761_aq = this.phantom.field_70177_z;
        }
    }

    private static final class PhantomMoveHelper
    extends EntityMoveHelper {
        private final EntityPhantom phantom;
        private float speed = 0.1f;

        private PhantomMoveHelper(EntityPhantom phantom) {
            super((EntityLiving)phantom);
            this.phantom = phantom;
        }

        public void func_75641_c() {
            float pitch;
            if (this.phantom.field_70123_F) {
                this.phantom.field_70177_z += 180.0f;
                this.speed = 0.1f;
            }
            double dx = ((EntityPhantom)this.phantom).moveTargetPoint.field_72450_a - this.phantom.field_70165_t;
            double dy = ((EntityPhantom)this.phantom).moveTargetPoint.field_72448_b - this.phantom.field_70163_u;
            double dz = ((EntityPhantom)this.phantom).moveTargetPoint.field_72449_c - this.phantom.field_70161_v;
            double horizontalDistance = Math.sqrt(dx * dx + dz * dz);
            if (Math.abs(horizontalDistance) <= (double)1.0E-5f) {
                return;
            }
            double verticalScale = 1.0 - Math.abs(dy * 0.7) / horizontalDistance;
            horizontalDistance = Math.sqrt((dx *= verticalScale) * dx + (dz *= verticalScale) * dz);
            double distance = Math.sqrt(dx * dx + dz * dz + dy * dy);
            if (horizontalDistance <= (double)1.0E-5f || distance <= (double)1.0E-5f) {
                return;
            }
            float previousYaw = this.phantom.field_70177_z;
            float targetAngle = (float)MathHelper.func_181159_b((double)dz, (double)dx);
            float current = MathHelper.func_76142_g((float)(this.phantom.field_70177_z + 90.0f));
            float target = MathHelper.func_76142_g((float)(targetAngle * 57.295776f));
            this.phantom.field_70761_aq = this.phantom.field_70177_z = PhantomMoveHelper.approachDegrees(current, target, 4.0f) - 90.0f;
            this.speed = Math.abs(MathHelper.func_76142_g((float)(previousYaw - this.phantom.field_70177_z))) < 3.0f ? PhantomMoveHelper.approach(this.speed, 1.8f, 0.005f * (1.8f / this.speed)) : PhantomMoveHelper.approach(this.speed, 0.2f, 0.025f);
            this.phantom.field_70125_A = pitch = (float)(-(MathHelper.func_181159_b((double)(-dy), (double)horizontalDistance) * 57.295776));
            float moveAngle = this.phantom.field_70177_z + 90.0f;
            double targetX = (double)(this.speed * MathHelper.func_76134_b((float)(moveAngle * ((float)Math.PI / 180)))) * Math.abs(dx / distance);
            double targetZ = (double)(this.speed * MathHelper.func_76126_a((float)(moveAngle * ((float)Math.PI / 180)))) * Math.abs(dz / distance);
            double targetY = (double)(this.speed * MathHelper.func_76126_a((float)(pitch * ((float)Math.PI / 180)))) * Math.abs(dy / distance);
            this.phantom.field_70159_w += (targetX - this.phantom.field_70159_w) * 0.2;
            this.phantom.field_70181_x += (targetY - this.phantom.field_70181_x) * 0.2;
            this.phantom.field_70179_y += (targetZ - this.phantom.field_70179_y) * 0.2;
        }

        private static float approach(float current, float target, float step) {
            if (current < target) {
                return Math.min(current + step, target);
            }
            return Math.max(current - step, target);
        }

        private static float approachDegrees(float current, float target, float step) {
            return PhantomMoveHelper.approach(current, current + MathHelper.func_76142_g((float)(target - current)), step);
        }
    }

    private static enum AttackPhase {
        CIRCLE,
        SWOOP;

    }
}

