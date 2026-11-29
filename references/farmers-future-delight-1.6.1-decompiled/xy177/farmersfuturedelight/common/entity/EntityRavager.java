/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.EnumCreatureAttribute
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIAttackMelee
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAIHurtByTarget
 *  net.minecraft.entity.ai.EntityAILookIdle
 *  net.minecraft.entity.ai.EntityAINearestAttackableTarget
 *  net.minecraft.entity.ai.EntityAISwimming
 *  net.minecraft.entity.ai.EntityAIWander
 *  net.minecraft.entity.ai.EntityAIWatchClosest
 *  net.minecraft.entity.item.EntityArmorStand
 *  net.minecraft.entity.item.EntityBoat
 *  net.minecraft.entity.monster.AbstractIllager
 *  net.minecraft.entity.monster.EntityIronGolem
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.EnumAction
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.datafix.DataFixer
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 */
package xy177.farmersfuturedelight.common.entity;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.monster.AbstractIllager;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.datafix.DataFixer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class EntityRavager
extends AbstractIllager {
    private static final DataParameter<Integer> ATTACK_TICK = EntityDataManager.func_187226_a(EntityRavager.class, (DataSerializer)DataSerializers.field_187192_b);
    private static final DataParameter<Integer> STUN_TICK = EntityDataManager.func_187226_a(EntityRavager.class, (DataSerializer)DataSerializers.field_187192_b);
    private static final DataParameter<Integer> ROAR_TICK = EntityDataManager.func_187226_a(EntityRavager.class, (DataSerializer)DataSerializers.field_187192_b);

    public EntityRavager(World world) {
        super(world);
        this.func_70105_a(1.95f, 2.2f);
        this.field_70138_W = 1.0f;
        this.field_70728_aV = 20;
    }

    public static void registerFixesRavager(DataFixer fixer) {
        EntityLiving.func_189752_a((DataFixer)fixer, EntityRavager.class);
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(ATTACK_TICK, (Object)0);
        this.field_70180_af.func_187214_a(STUN_TICK, (Object)0);
        this.field_70180_af.func_187214_a(ROAR_TICK, (Object)0);
    }

    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new EntityAIAttackMelee((EntityCreature)this, 1.0, true));
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new EntityAIWander((EntityCreature)this, 0.4));
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityPlayer.class, 6.0f));
        this.field_70714_bg.func_75776_a(10, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityLivingBase.class, 8.0f));
        this.field_70714_bg.func_75776_a(11, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, true, new Class[]{AbstractIllager.class}));
        this.field_70715_bh.func_75776_a(3, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, EntityPlayer.class, true));
        this.field_70715_bh.func_75776_a(4, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, EntityVillager.class, 0, true, false, villager -> !villager.func_70631_g_()));
        this.field_70715_bh.func_75776_a(4, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, EntityIronGolem.class, true));
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(100.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.3);
        this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a(0.75);
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(12.0);
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(32.0);
    }

    protected void func_70619_bc() {
        super.func_70619_bc();
        boolean riddenByRaider = false;
        for (Entity passenger : this.func_184188_bt()) {
            if (!(passenger instanceof EntityLiving) || ((EntityLiving)passenger).func_70668_bt() != EnumCreatureAttribute.ILLAGER) continue;
            riddenByRaider = true;
            break;
        }
        this.field_70714_bg.func_188527_a(1, riddenByRaider);
        this.field_70714_bg.func_188527_a(2, riddenByRaider);
        this.field_70714_bg.func_188527_a(4, riddenByRaider && (!this.func_184218_aH() || !(this.func_184187_bx() instanceof EntityBoat)));
        this.field_70715_bh.func_188527_a(8, riddenByRaider);
    }

    public boolean func_70685_l(Entity entity) {
        return this.getStunTick() <= 0 && this.getRoarTick() <= 0 && super.func_70685_l(entity);
    }

    public boolean func_184191_r(Entity entity) {
        if (super.func_184191_r(entity)) {
            return true;
        }
        return entity instanceof EntityLivingBase && ((EntityLivingBase)entity).func_70668_bt() == EnumCreatureAttribute.ILLAGER && this.func_96124_cp() == null && entity.func_96124_cp() == null;
    }

    public void func_70071_h_() {
        super.func_70071_h_();
        if (!this.func_70089_S()) {
            return;
        }
        if (this.field_70170_p.field_72995_K) {
            if (this.getStunTick() > 0 && this.field_70146_Z.nextInt(6) == 0) {
                double x = this.field_70165_t - (double)this.field_70130_N * Math.sin((double)this.field_70761_aq * Math.PI / 180.0) + (this.field_70146_Z.nextDouble() * 0.6 - 0.3);
                double y = this.field_70163_u + (double)this.field_70131_O - 0.3;
                double z = this.field_70161_v + (double)this.field_70130_N * Math.cos((double)this.field_70761_aq * Math.PI / 180.0) + (this.field_70146_Z.nextDouble() * 0.6 - 0.3);
                this.field_70170_p.func_175688_a(EnumParticleTypes.SPELL_MOB, x, y, z, 0.498, 0.514, 0.573, new int[0]);
            }
            return;
        }
        this.updateMovementSpeed();
        if (this.isImmobile()) {
            this.field_70159_w = 0.0;
            this.field_70179_y = 0.0;
            this.func_70661_as().func_75499_g();
        }
        this.destroyLeavesOnCollision();
        if (this.getRoarTick() > 0) {
            this.setRoarTick(this.getRoarTick() - 1);
            if (this.getRoarTick() == 10) {
                this.roar();
            }
        }
        if (this.getAttackTick() > 0) {
            this.setAttackTick(this.getAttackTick() - 1);
        }
        if (this.getStunTick() > 0) {
            this.setStunTick(this.getStunTick() - 1);
            if (this.getStunTick() == 0) {
                this.func_184185_a(FFDSounds.RAVAGER_ROAR, 1.0f, 1.0f);
                this.setRoarTick(20);
            }
        }
    }

    private void updateMovementSpeed() {
        double targetSpeed = this.isImmobile() ? 0.0 : (this.func_70638_az() == null ? 0.3 : 0.35);
        double currentSpeed = this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111125_b();
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(currentSpeed + (targetSpeed - currentSpeed) * 0.1);
    }

    private void destroyLeavesOnCollision() {
        if (!this.field_70123_F || !this.field_70170_p.func_82736_K().func_82766_b("mobGriefing")) {
            return;
        }
        AxisAlignedBB box = this.func_174813_aQ().func_186662_g(0.2);
        int minX = MathHelper.func_76128_c((double)box.field_72340_a);
        int minY = MathHelper.func_76128_c((double)box.field_72338_b);
        int minZ = MathHelper.func_76128_c((double)box.field_72339_c);
        int maxX = MathHelper.func_76128_c((double)box.field_72336_d);
        int maxY = MathHelper.func_76128_c((double)box.field_72337_e);
        int maxZ = MathHelper.func_76128_c((double)box.field_72334_f);
        boolean destroyed = false;
        for (int x = minX; x <= maxX; ++x) {
            for (int y = minY; y <= maxY; ++y) {
                for (int z = minZ; z <= maxZ; ++z) {
                    BlockPos pos = new BlockPos(x, y, z);
                    IBlockState state = this.field_70170_p.func_180495_p(pos);
                    if (!state.func_177230_c().isLeaves(state, (IBlockAccess)this.field_70170_p, pos)) continue;
                    destroyed = this.field_70170_p.func_175655_b(pos, true) || destroyed;
                }
            }
        }
        if (!destroyed && this.field_70122_E) {
            this.field_70767_i.func_75660_a();
        }
    }

    private boolean isImmobile() {
        return this.getAttackTick() > 0 || this.getStunTick() > 0 || this.getRoarTick() > 0;
    }

    public boolean func_70601_bi() {
        return super.func_70601_bi() && !this.field_70170_p.func_72953_d(this.func_174813_aQ());
    }

    private void roar() {
        if (!(this.field_70170_p instanceof WorldServer)) {
            return;
        }
        boolean mobGriefing = this.field_70170_p.func_82736_K().func_82766_b("mobGriefing");
        AxisAlignedBB box = this.func_174813_aQ().func_186662_g(4.0);
        for (EntityLivingBase target : this.field_70170_p.func_72872_a(EntityLivingBase.class, box)) {
            if (target == this || !target.func_70089_S() || mobGriefing && target instanceof EntityArmorStand) continue;
            if (!(target instanceof AbstractIllager)) {
                target.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)this), 6.0f);
            }
            if (target instanceof EntityPlayer) continue;
            this.applyStrongKnockback((Entity)target);
        }
        this.field_70170_p.func_72960_a((Entity)this, (byte)69);
    }

    private void applyStrongKnockback(Entity target) {
        double dx = target.field_70165_t - this.field_70165_t;
        double dz = target.field_70161_v - this.field_70161_v;
        double distance = Math.max(dx * dx + dz * dz, 0.001);
        target.func_70024_g(dx / distance * 4.0, 0.2, dz / distance * 4.0);
        target.field_70133_I = true;
    }

    public void applyClientRoarKnockback(Entity target) {
        if (target != this && target.func_70089_S()) {
            this.applyStrongKnockback(target);
        }
    }

    private void setAttackTick(int value) {
        this.field_70180_af.func_187227_b(ATTACK_TICK, (Object)value);
    }

    public int getAttackTick() {
        return (Integer)this.field_70180_af.func_187225_a(ATTACK_TICK);
    }

    private void setStunTick(int value) {
        this.field_70180_af.func_187227_b(STUN_TICK, (Object)value);
    }

    public int getStunTick() {
        return (Integer)this.field_70180_af.func_187225_a(STUN_TICK);
    }

    private void setRoarTick(int value) {
        this.field_70180_af.func_187227_b(ROAR_TICK, (Object)value);
    }

    public int getRoarTick() {
        return (Integer)this.field_70180_af.func_187225_a(ROAR_TICK);
    }

    public boolean canBeLeader() {
        return false;
    }

    public SoundEvent getCelebrateSound() {
        return FFDSounds.RAVAGER_CELEBRATE;
    }

    public boolean func_70652_k(Entity target) {
        this.setAttackTick(10);
        this.field_70170_p.func_72960_a((Entity)this, (byte)4);
        this.func_184185_a(FFDSounds.RAVAGER_ATTACK, 1.0f, 1.0f);
        boolean shieldBlocked = this.isShieldBlocking(target);
        boolean attacked = super.func_70652_k(target);
        if (attacked && !shieldBlocked && target instanceof EntityLivingBase) {
            EntityLivingBase victim = (EntityLivingBase)target;
            victim.func_70653_a((Entity)this, 1.5f, this.field_70165_t - victim.field_70165_t, this.field_70161_v - victim.field_70161_v);
        }
        if (attacked && shieldBlocked && this.getRoarTick() == 0 && target instanceof EntityLivingBase) {
            EntityLivingBase defender = (EntityLivingBase)target;
            if (this.field_70146_Z.nextBoolean()) {
                this.setStunTick(40);
                this.func_184185_a(FFDSounds.RAVAGER_STUNNED, 1.0f, 1.0f);
                this.field_70170_p.func_72960_a((Entity)this, (byte)39);
                defender.func_70653_a((Entity)this, 1.0f, this.field_70165_t - defender.field_70165_t, this.field_70161_v - defender.field_70161_v);
            } else {
                this.applyStrongKnockback((Entity)defender);
            }
            defender.field_70133_I = true;
        }
        return attacked;
    }

    private boolean isShieldBlocking(Entity target) {
        if (!(target instanceof EntityLivingBase)) {
            return false;
        }
        EntityLivingBase defender = (EntityLivingBase)target;
        ItemStack active = defender.func_184607_cu();
        if (!defender.func_184585_cz() || active.func_190926_b() || active.func_77975_n() != EnumAction.BLOCK) {
            return false;
        }
        Vec3d look = defender.func_70040_Z();
        double dx = this.field_70165_t - defender.field_70165_t;
        double dz = this.field_70161_v - defender.field_70161_v;
        double length = Math.sqrt(dx * dx + dz * dz);
        return length > 0.0 && (look.field_72450_a * dx + look.field_72449_c * dz) / length >= 0.0;
    }

    public void func_70103_a(byte id) {
        if (id == 4) {
            this.setAttackTick(10);
        } else if (id == 39) {
            this.setStunTick(40);
        } else if (id == 69) {
            this.addRoarParticles();
            FarmerFutureDelight.proxy.handleRavagerRoar(this);
        }
        super.func_70103_a(id);
    }

    private void addRoarParticles() {
        Vec3d center = this.func_174813_aQ().func_189972_c();
        for (int i = 0; i < 40; ++i) {
            this.field_70170_p.func_175688_a(EnumParticleTypes.EXPLOSION_NORMAL, center.field_72450_a, center.field_72448_b, center.field_72449_c, this.field_70146_Z.nextGaussian() * 0.2, this.field_70146_Z.nextGaussian() * 0.2, this.field_70146_Z.nextGaussian() * 0.2, new int[0]);
        }
    }

    public void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74768_a("AttackTick", this.getAttackTick());
        compound.func_74768_a("StunTick", this.getStunTick());
        compound.func_74768_a("RoarTick", this.getRoarTick());
    }

    public void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.setAttackTick(compound.func_74762_e("AttackTick"));
        this.setStunTick(compound.func_74762_e("StunTick"));
        this.setRoarTick(compound.func_74762_e("RoarTick"));
    }

    protected SoundEvent func_184639_G() {
        return FFDSounds.RAVAGER_AMBIENT;
    }

    protected SoundEvent func_184601_bQ(DamageSource source) {
        return FFDSounds.RAVAGER_HURT;
    }

    protected SoundEvent func_184615_bR() {
        return FFDSounds.RAVAGER_DEATH;
    }

    protected void func_180429_a(BlockPos pos, Block block) {
        this.func_184185_a(FFDSounds.RAVAGER_STEP, 0.15f, 1.0f);
    }

    public ResourceLocation func_184647_J() {
        return new ResourceLocation("farmers_future_delight", "entities/ravager");
    }
}

