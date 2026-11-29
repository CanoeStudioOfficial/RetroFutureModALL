/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.EnumCreatureAttribute
 *  net.minecraft.entity.IEntityLivingData
 *  net.minecraft.entity.IRangedAttackMob
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAIHurtByTarget
 *  net.minecraft.entity.ai.EntityAINearestAttackableTarget
 *  net.minecraft.entity.ai.EntityAISwimming
 *  net.minecraft.entity.ai.EntityAIWander
 *  net.minecraft.entity.ai.EntityAIWatchClosest
 *  net.minecraft.entity.item.EntityBoat
 *  net.minecraft.entity.monster.AbstractIllager
 *  net.minecraft.entity.monster.AbstractIllager$IllagerArmPose
 *  net.minecraft.entity.monster.EntityEvoker
 *  net.minecraft.entity.monster.EntityIronGolem
 *  net.minecraft.entity.monster.EntityVindicator
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.datafix.DataFixer
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.DifficultyInstance
 *  net.minecraft.world.EnumDifficulty
 *  net.minecraft.world.EnumSkyBlock
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.common.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.monster.AbstractIllager;
import net.minecraft.entity.monster.EntityEvoker;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityVindicator;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.datafix.DataFixer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.common.entity.ai.EntityAIPillagerCrossbowAttack;
import xy177.farmersfuturedelight.common.entity.ai.EntityAIPillagerPatrol;
import xy177.farmersfuturedelight.common.item.ItemCrossbow;
import xy177.farmersfuturedelight.common.raid.FFDRaidCaptains;
import xy177.farmersfuturedelight.common.registry.FFDEnchantments;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class EntityPillager
extends AbstractIllager
implements IRangedAttackMob {
    private static final DataParameter<Boolean> CHARGING_CROSSBOW = EntityDataManager.func_187226_a(EntityPillager.class, (DataSerializer)DataSerializers.field_187198_h);
    private BlockPos patrolTarget;
    private boolean patrolling;

    public EntityPillager(World world) {
        super(world);
        this.func_70105_a(0.6f, 1.95f);
        this.func_98053_h(true);
        if (!world.field_72995_K) {
            this.equipCrossbow();
        }
    }

    public static void registerFixesPillager(DataFixer fixer) {
        EntityLiving.func_189752_a((DataFixer)fixer, EntityPillager.class);
    }

    public double func_70033_W() {
        Entity vehicle = this.func_184187_bx();
        if (vehicle instanceof EntityBoat) {
            return (double)vehicle.field_70131_O / 3.0 - 0.6 - vehicle.func_70042_X();
        }
        return super.func_70033_W();
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(CHARGING_CROSSBOW, (Object)false);
    }

    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAIPillagerCrossbowAttack(this, 1.0, 8.0f));
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new EntityAIPillagerPatrol(this));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAIWander((EntityCreature)this, 0.6));
        this.field_70714_bg.func_75776_a(9, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityPlayer.class, 15.0f));
        this.field_70714_bg.func_75776_a(10, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityLivingBase.class, 15.0f));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, true, new Class[]{EntityPillager.class, EntityVindicator.class, EntityEvoker.class}));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, EntityPlayer.class, true));
        this.field_70715_bh.func_75776_a(3, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, EntityVillager.class, false));
        this.field_70715_bh.func_75776_a(3, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, EntityIronGolem.class, true));
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.35);
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(32.0);
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(24.0);
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(5.0);
    }

    protected ResourceLocation func_184647_J() {
        return new ResourceLocation("farmers_future_delight", "entities/pillager");
    }

    protected void func_70619_bc() {
        super.func_70619_bc();
        this.func_193079_a(1, this.func_70638_az() != null);
    }

    protected boolean func_70814_o() {
        return this.field_70170_p.func_175642_b(EnumSkyBlock.BLOCK, this.func_180425_c()) <= 8;
    }

    public boolean func_70601_bi() {
        return this.field_70170_p.func_175659_aa() != EnumDifficulty.PEACEFUL && this.func_70814_o() && this.field_70170_p.func_180495_p(this.func_180425_c().func_177977_b()).func_189884_a((Entity)this);
    }

    protected boolean func_70692_ba() {
        if (!this.patrolling) {
            return super.func_70692_ba();
        }
        EntityPlayer player = this.field_70170_p.func_72890_a((Entity)this, -1.0);
        return player != null && this.func_70068_e((Entity)player) > 16384.0;
    }

    public boolean func_184191_r(Entity entity) {
        if (super.func_184191_r(entity)) {
            return true;
        }
        return entity instanceof EntityLivingBase && ((EntityLivingBase)entity).func_70668_bt() == EnumCreatureAttribute.ILLAGER && this.func_96124_cp() == null && entity.func_96124_cp() == null;
    }

    public IEntityLivingData func_180482_a(DifficultyInstance difficulty, IEntityLivingData livingData) {
        IEntityLivingData result = super.func_180482_a(difficulty, livingData);
        this.equipCrossbow();
        this.func_180481_a(difficulty);
        this.func_180483_b(difficulty);
        FFDRaidCaptains.onInitialSpawn((EntityLiving)this);
        return result;
    }

    protected void func_180481_a(DifficultyInstance difficulty) {
        this.equipCrossbow();
    }

    private void equipCrossbow() {
        Item crossbow = FFDItems.effectiveItem(FFDItems.CROSSBOW);
        if (crossbow != null) {
            this.func_184201_a(EntityEquipmentSlot.MAINHAND, new ItemStack(crossbow));
        }
    }

    protected void func_180483_b(DifficultyInstance difficulty) {
        super.func_180483_b(difficulty);
        ItemStack weapon = this.func_184614_ca();
        if (weapon.func_77973_b() instanceof ItemCrossbow && this.field_70146_Z.nextInt(300) == 0) {
            weapon.func_77966_a(FFDEnchantments.PIERCING, 1);
        }
    }

    public boolean isChargingCrossbow() {
        return (Boolean)this.field_70180_af.func_187225_a(CHARGING_CROSSBOW);
    }

    public void setChargingCrossbow(boolean charging) {
        this.field_70180_af.func_187227_b(CHARGING_CROSSBOW, (Object)charging);
    }

    public void loadCrossbow() {
        ItemStack weapon = this.getCrossbow();
        if (weapon.func_77973_b() instanceof ItemCrossbow) {
            ItemCrossbow.loadProjectileForMob(weapon, new ItemStack(Items.field_151032_g));
        }
    }

    public void fireCrossbow() {
        ItemStack weapon = this.getCrossbow();
        if (weapon.func_77973_b() instanceof ItemCrossbow && ItemCrossbow.isCharged(weapon)) {
            ((ItemCrossbow)weapon.func_77973_b()).fireLoadedProjectiles(this.field_70170_p, (EntityLivingBase)this, weapon, 1.6f);
        }
    }

    private ItemStack getCrossbow() {
        return this.func_184614_ca().func_77973_b() instanceof ItemCrossbow ? this.func_184614_ca() : this.func_184592_cb();
    }

    public void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74757_a("ChargingCrossbow", this.isChargingCrossbow());
        compound.func_74757_a("Patrolling", this.patrolling);
        compound.func_74757_a("PatrolLeader", FFDRaidCaptains.isLeader((EntityLivingBase)this));
        if (this.patrolTarget != null) {
            compound.func_74772_a("FFDPatrolTarget", this.patrolTarget.func_177986_g());
        }
    }

    public void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.setChargingCrossbow(compound.func_74767_n("ChargingCrossbow"));
        this.patrolling = compound.func_74767_n("Patrolling");
        BlockPos blockPos = this.patrolTarget = compound.func_150297_b("FFDPatrolTarget", 99) ? BlockPos.func_177969_a((long)compound.func_74763_f("FFDPatrolTarget")) : null;
        if (compound.func_74764_b("PatrolLeader")) {
            this.getEntityData().func_74757_a("farmers_future_delight:patrol_leader", compound.func_74767_n("PatrolLeader"));
        }
    }

    public BlockPos getPatrolTarget() {
        return this.patrolTarget;
    }

    public void setPatrolTarget(BlockPos target) {
        this.patrolTarget = target.func_185334_h();
        this.patrolling = true;
    }

    public void findPatrolTarget() {
        this.setPatrolTarget(this.func_180425_c().func_177982_a(-500 + this.field_70146_Z.nextInt(1000), 0, -500 + this.field_70146_Z.nextInt(1000)));
    }

    public boolean isPatrolling() {
        return this.patrolling;
    }

    public void setPatrolling(boolean value) {
        this.patrolling = value;
    }

    public void func_82196_d(EntityLivingBase target, float distanceFactor) {
        this.fireCrossbow();
    }

    public void func_184724_a(boolean swingingArms) {
        this.setChargingCrossbow(swingingArms);
    }

    @SideOnly(value=Side.CLIENT)
    public AbstractIllager.IllagerArmPose func_193077_p() {
        return this.isChargingCrossbow() || this.getCrossbow().func_77973_b() instanceof ItemCrossbow ? AbstractIllager.IllagerArmPose.BOW_AND_ARROW : (this.func_70638_az() != null ? AbstractIllager.IllagerArmPose.ATTACKING : AbstractIllager.IllagerArmPose.CROSSED);
    }

    protected SoundEvent func_184639_G() {
        return FFDSounds.PILLAGER_AMBIENT;
    }

    protected SoundEvent func_184615_bR() {
        return FFDSounds.PILLAGER_DEATH;
    }

    protected SoundEvent func_184601_bQ(DamageSource source) {
        return FFDSounds.PILLAGER_HURT;
    }
}

