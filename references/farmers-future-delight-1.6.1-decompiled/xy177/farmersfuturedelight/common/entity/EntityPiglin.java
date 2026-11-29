/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityList
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLiving$SpawnPlacementType
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.IEntityLivingData
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIAttackMelee
 *  net.minecraft.entity.ai.EntityAIAvoidEntity
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAILookIdle
 *  net.minecraft.entity.ai.EntityAIOpenDoor
 *  net.minecraft.entity.ai.EntityAISwimming
 *  net.minecraft.entity.ai.EntityAIWander
 *  net.minecraft.entity.ai.EntityAIWatchClosest
 *  net.minecraft.entity.ai.RandomPositionGenerator
 *  net.minecraft.entity.ai.attributes.AttributeModifier
 *  net.minecraft.entity.ai.attributes.IAttributeInstance
 *  net.minecraft.entity.boss.EntityWither
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.monster.EntityMob
 *  net.minecraft.entity.monster.EntityPigZombie
 *  net.minecraft.entity.monster.EntityWitherSkeleton
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.entity.projectile.EntityArrow$PickupStatus
 *  net.minecraft.entity.projectile.EntityTippedArrow
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.init.MobEffects
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.inventory.EntityEquipmentSlot$Type
 *  net.minecraft.inventory.InventoryBasic
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemArmor
 *  net.minecraft.item.ItemArmor$ArmorMaterial
 *  net.minecraft.item.ItemMonsterPlacer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.ItemSword
 *  net.minecraft.item.ItemTool
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.pathfinding.PathNavigateGround
 *  net.minecraft.pathfinding.PathNodeType
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.DifficultyInstance
 *  net.minecraft.world.EnumDifficulty
 *  net.minecraft.world.EnumSkyBlock
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldEntitySpawner
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.storage.loot.LootContext$Builder
 *  net.minecraftforge.event.ForgeEventFactory
 *  net.minecraftforge.oredict.OreDictionary
 */
package xy177.farmersfuturedelight.common.entity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIOpenDoor;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntityWitherSkeleton;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityTippedArrow;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;
import net.minecraft.world.WorldEntitySpawner;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.oredict.OreDictionary;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.block.BlockCampfire;
import xy177.farmersfuturedelight.common.entity.EntityHoglin;
import xy177.farmersfuturedelight.common.entity.EntityZoglin;
import xy177.farmersfuturedelight.common.item.ItemCrossbow;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class EntityPiglin
extends EntityMob {
    private static final DataParameter<Boolean> BABY = EntityDataManager.func_187226_a(EntityPiglin.class, (DataSerializer)DataSerializers.field_187198_h);
    private static final DataParameter<Boolean> IMMUNE = EntityDataManager.func_187226_a(EntityPiglin.class, (DataSerializer)DataSerializers.field_187198_h);
    private static final DataParameter<Boolean> CHARGING = EntityDataManager.func_187226_a(EntityPiglin.class, (DataSerializer)DataSerializers.field_187198_h);
    private static final DataParameter<Boolean> ADMIRING = EntityDataManager.func_187226_a(EntityPiglin.class, (DataSerializer)DataSerializers.field_187198_h);
    private static final DataParameter<Boolean> DANCING = EntityDataManager.func_187226_a(EntityPiglin.class, (DataSerializer)DataSerializers.field_187198_h);
    private static final DataParameter<Boolean> AGGRESSIVE = EntityDataManager.func_187226_a(EntityPiglin.class, (DataSerializer)DataSerializers.field_187198_h);
    private static final AttributeModifier BABY_SPEED = new AttributeModifier(UUID.fromString("3a8b5141-74b3-4f65-97c1-b34e851639b5"), "Piglin baby movement", 0.2, 1).func_111168_a(false);
    private final InventoryBasic inventory = new InventoryBasic("Piglin", false, 8);
    private UUID angerTarget;
    private int angerTicks;
    private int admireTicks;
    private int admireDisabledTicks;
    private int retreatTicks;
    private int eatCooldown;
    private int huntCooldown;
    private int danceTicks;
    private int timeInOverworld;
    private int rideCooldown;
    private int rideTicks;
    private boolean cannotHunt;
    private boolean avoidingThreat;
    private int lastActivity;
    private EntityLivingBase retreatTarget;
    private BlockPos repellent;
    private BlockPos home;

    public boolean func_70601_bi() {
        BlockPos pos = this.func_180425_c();
        return this.field_70170_p.func_175659_aa() != EnumDifficulty.PEACEFUL && this.field_70170_p.func_180495_p(pos.func_177977_b()).func_177230_c() != Blocks.field_189878_dg && WorldEntitySpawner.func_180267_a((EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.ON_GROUND, (World)this.field_70170_p, (BlockPos)pos);
    }

    public EntityPiglin(World world) {
        super(world);
        this.func_70105_a(0.6f, 1.95f);
        this.func_98053_h(!this.isBrute());
        if (this.func_70661_as() instanceof PathNavigateGround) {
            ((PathNavigateGround)this.func_70661_as()).func_179691_c(true);
        }
        this.func_184644_a(PathNodeType.DAMAGE_FIRE, -1.0f);
        this.func_184644_a(PathNodeType.DANGER_FIRE, 16.0f);
        this.field_70728_aV = 5;
        this.huntCooldown = 600 + this.field_70146_Z.nextInt(1801);
        this.rideCooldown = 200 + this.field_70146_Z.nextInt(601);
    }

    public boolean isBrute() {
        return false;
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(BABY, (Object)false);
        this.field_70180_af.func_187214_a(IMMUNE, (Object)false);
        this.field_70180_af.func_187214_a(CHARGING, (Object)false);
        this.field_70180_af.func_187214_a(ADMIRING, (Object)false);
        this.field_70180_af.func_187214_a(DANCING, (Object)false);
        this.field_70180_af.func_187214_a(AGGRESSIVE, (Object)false);
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(this.isBrute() ? 50.0 : 16.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.35);
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(this.isBrute() ? 7.0 : 5.0);
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(this.isBrute() ? 12.0 : 16.0);
    }

    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        if (!this.isBrute()) {
            this.field_70714_bg.func_75776_a(1, (EntityAIBase)new FleeGoal());
            this.field_70714_bg.func_75776_a(2, (EntityAIBase)new AdmireGoal());
            this.field_70714_bg.func_75776_a(1, new AvoidThreatGoal(EntityPigZombie.class, 6.0f, false));
            this.field_70714_bg.func_75776_a(1, new AvoidThreatGoal(EntityZoglin.class, 6.0f, false));
            this.field_70714_bg.func_75776_a(1, new AvoidThreatGoal(EntityWitherSkeleton.class, 8.0f, true));
            this.field_70714_bg.func_75776_a(5, (EntityAIBase)new BabyRideGoal());
        }
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new CrossbowGoal());
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new EntityAIAttackMelee((EntityCreature)this, 1.0, true){

            public boolean func_75250_a() {
                return !EntityPiglin.this.func_70631_g_() && !EntityPiglin.this.isAdmiring() && !EntityPiglin.this.hasCrossbow() && super.func_75250_a();
            }

            public boolean func_75253_b() {
                return !EntityPiglin.this.func_70631_g_() && !EntityPiglin.this.isAdmiring() && !EntityPiglin.this.hasCrossbow() && super.func_75253_b();
            }
        });
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new EntityAIOpenDoor((EntityLiving)this, true));
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new EntityAIWander((EntityCreature)this, 0.6));
        this.field_70714_bg.func_75776_a(7, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityPlayer.class, 8.0f));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
    }

    public boolean func_70631_g_() {
        return (Boolean)this.field_70180_af.func_187225_a(BABY);
    }

    public void setBaby(boolean baby) {
        if (this.isBrute()) {
            baby = false;
        }
        this.field_70180_af.func_187227_b(BABY, (Object)baby);
        this.refreshDimensions();
        IAttributeInstance speed = this.func_110148_a(SharedMonsterAttributes.field_111263_d);
        if (baby && !speed.func_180374_a(BABY_SPEED)) {
            speed.func_111121_a(BABY_SPEED);
        } else if (!baby) {
            speed.func_111124_b(BABY_SPEED);
        }
    }

    private void refreshDimensions() {
        this.func_70105_a(this.func_70631_g_() ? 0.49f : 0.6f, this.func_70631_g_() ? 0.98f : 1.95f);
    }

    public void func_184206_a(DataParameter<?> parameter) {
        super.func_184206_a(parameter);
        if (BABY.equals(parameter)) {
            this.refreshDimensions();
        }
    }

    public float func_70047_e() {
        return this.func_70631_g_() ? 0.78f : 1.79f;
    }

    public void setImmuneToZombification(boolean immune) {
        this.field_70180_af.func_187227_b(IMMUNE, (Object)immune);
    }

    public boolean isConverting() {
        return (Boolean)this.field_70180_af.func_187225_a(IMMUNE) == false && !this.func_175446_cd() && this.field_70170_p.field_73011_w.getDimension() != -1;
    }

    public boolean isChargingCrossbow() {
        return (Boolean)this.field_70180_af.func_187225_a(CHARGING);
    }

    public boolean isAdmiring() {
        return (Boolean)this.field_70180_af.func_187225_a(ADMIRING);
    }

    public boolean isDancing() {
        return (Boolean)this.field_70180_af.func_187225_a(DANCING);
    }

    public boolean isAggressive() {
        return (Boolean)this.field_70180_af.func_187225_a(AGGRESSIVE);
    }

    public boolean hasCrossbow() {
        return FFDItems.isCrossbowItem(this.func_184614_ca().func_77973_b());
    }

    public boolean isHoldingMeleeWeapon() {
        ItemStack weapon = this.func_184614_ca();
        return !weapon.func_190926_b() && (weapon.func_77973_b() instanceof ItemSword || weapon.func_77973_b() instanceof ItemTool || !weapon.func_77973_b().getToolClasses(weapon).isEmpty());
    }

    protected void func_70619_bc() {
        if (this.isConverting()) {
            if (++this.timeInOverworld > 300) {
                this.finishConversion();
            }
        } else {
            this.timeInOverworld = 0;
        }
        if (this.admireDisabledTicks > 0) {
            --this.admireDisabledTicks;
        }
        if (this.eatCooldown > 0) {
            --this.eatCooldown;
        }
        if (this.huntCooldown > 0) {
            --this.huntCooldown;
        }
        if (this.retreatTicks > 0) {
            --this.retreatTicks;
        }
        if (this.rideCooldown > 0) {
            --this.rideCooldown;
        }
        if (this.func_70631_g_() && this.func_184218_aH()) {
            Entity vehicle = this.func_184187_bx();
            if (!(--this.rideTicks > 0 && this.retreatTicks <= 0 && vehicle instanceof EntityLivingBase && ((EntityLivingBase)vehicle).func_70631_g_() && vehicle.func_70089_S())) {
                this.func_184210_p();
                this.rideCooldown = 200 + this.field_70146_Z.nextInt(601);
            }
        }
        if (this.danceTicks > 0 && --this.danceTicks == 0) {
            this.field_70180_af.func_187227_b(DANCING, (Object)false);
        }
        if (this.angerTicks > 0 && --this.angerTicks == 0) {
            this.angerTarget = null;
            this.func_70624_b(null);
        }
        if (this.admireTicks > 0 && --this.admireTicks == 0) {
            this.finishAdmiring(true);
        }
        if (this.field_70173_aa % 20 == 0) {
            this.updateAwareness();
        }
        if (this.func_70631_g_() || this.isAdmiring() || this.avoidingThreat || this.retreatTicks > 0 || this.repellent != null && !this.isBrute()) {
            this.func_70624_b(null);
        }
        this.field_70180_af.func_187227_b(AGGRESSIVE, (Object)(this.func_70638_az() != null ? 1 : 0));
        super.func_70619_bc();
        int activity = this.currentActivity();
        if (activity != this.lastActivity) {
            this.lastActivity = activity;
            this.func_184185_a(this.func_184639_G(), this.func_70599_aP(), this.func_70647_i());
        }
    }

    public void forgivePlayer(EntityPlayer player) {
        if (player.func_110124_au().equals(this.angerTarget)) {
            this.angerTarget = null;
            this.angerTicks = 0;
            this.func_70604_c(null);
            this.func_70624_b(null);
        }
    }

    private void updateAwareness() {
        Iterator range2;
        Entity target;
        if (!this.isBrute()) {
            this.findRepellent();
        }
        if (this.func_70638_az() != null && (!this.func_70638_az().func_70089_S() || this.func_70068_e((Entity)this.func_70638_az()) > 1024.0)) {
            this.func_70624_b(null);
        }
        if (this.func_70631_g_() || this.isAdmiring() || this.avoidingThreat || this.retreatTicks > 0 || this.repellent != null && !this.isBrute()) {
            return;
        }
        if (this.func_70638_az() == null && this.angerTarget != null && this.field_70170_p instanceof WorldServer && (target = ((WorldServer)this.field_70170_p).func_175733_a(this.angerTarget)) instanceof EntityLivingBase && this.validTarget((EntityLivingBase)target)) {
            this.func_70624_b((EntityLivingBase)target);
        }
        if (this.func_70638_az() == null) {
            double range2 = this.isBrute() ? 12.0 : 16.0;
            Object nearest = null;
            for (EntityLivingBase target2 : this.field_70170_p.func_175647_a(EntityLivingBase.class, this.func_174813_aQ().func_186662_g(range2), this::validTarget)) {
                if (!(target2 instanceof EntityWitherSkeleton) && !(target2 instanceof EntityWither) && (!(target2 instanceof EntityPlayer) || !this.isBrute() && EntityPiglin.wearsGold(target2)) || this.func_70068_e((Entity)target2) > range2 * range2 || !this.func_70635_at().func_75522_a((Entity)target2) || nearest != null && !(this.func_70068_e((Entity)target2) < this.func_70068_e((Entity)nearest))) continue;
                nearest = target2;
            }
            this.func_70624_b((EntityLivingBase)nearest);
        }
        if (!this.isBrute() && this.func_70638_az() == null && !this.cannotHunt && this.huntCooldown == 0 && (range2 = this.field_70170_p.func_175647_a(EntityHoglin.class, this.func_174813_aQ().func_186662_g(16.0), animal -> animal.canBeHunted() && this.func_70635_at().func_75522_a((Entity)animal)).iterator()).hasNext()) {
            EntityHoglin hoglin = (EntityHoglin)((Object)range2.next());
            this.angerAt((EntityLivingBase)hoglin, false);
            this.huntCooldown = 600 + this.field_70146_Z.nextInt(1801);
            for (EntityPiglin ally : this.field_70170_p.func_72872_a(EntityPiglin.class, this.func_174813_aQ().func_186662_g(16.0))) {
                if (ally.func_70631_g_() || ally.isBrute() || ally.huntCooldown != 0) continue;
                ally.angerAt((EntityLivingBase)hoglin, false);
            }
        }
        if (this.isBrute() && this.func_70638_az() == null && this.home != null && this.func_174818_b(this.home) > 100.0) {
            this.func_70661_as().func_75492_a((double)this.home.func_177958_n() + 0.5, (double)this.home.func_177956_o(), (double)this.home.func_177952_p() + 0.5, 0.6);
        }
        if (!this.isBrute() && this.func_70638_az() == null && !this.isAdmiring() && ForgeEventFactory.getMobGriefingEvent((World)this.field_70170_p, (Entity)this)) {
            EntityItem nearestItem = null;
            for (EntityItem item : this.field_70170_p.func_175647_a(EntityItem.class, this.func_174813_aQ().func_186662_g(8.0), entity -> !entity.field_70128_L && this.wantsItem(entity.func_92059_d()))) {
                if (!this.func_70635_at().func_75522_a((Entity)item) || nearestItem != null && !(this.func_70068_e((Entity)item) < this.func_70068_e((Entity)nearestItem))) continue;
                nearestItem = item;
            }
            if (nearestItem != null) {
                this.func_70661_as().func_75492_a(nearestItem.field_70165_t, nearestItem.field_70163_u, nearestItem.field_70161_v, 1.0);
            }
        }
    }

    private boolean validTarget(EntityLivingBase target) {
        return target != this && target.func_70089_S() && !(target instanceof EntityPiglin) && !this.func_184191_r((Entity)target) && (!(target instanceof EntityPlayer) || !((EntityPlayer)target).func_184812_l_() && !((EntityPlayer)target).func_175149_v());
    }

    public static boolean wearsGold(EntityLivingBase target) {
        for (ItemStack stack : target.func_184193_aE()) {
            if (!(stack.func_77973_b() instanceof ItemArmor) || ((ItemArmor)stack.func_77973_b()).func_82812_d() != ItemArmor.ArmorMaterial.GOLD) continue;
            return true;
        }
        return false;
    }

    public void angerAt(EntityLivingBase target, boolean broadcast) {
        if (!this.validTarget(target)) {
            return;
        }
        this.angerTarget = target.func_110124_au();
        this.angerTicks = 600;
        if (!this.func_70631_g_()) {
            this.func_70624_b(target);
        }
        if (broadcast) {
            for (EntityPiglin ally : this.field_70170_p.func_72872_a(EntityPiglin.class, this.func_174813_aQ().func_186662_g(16.0))) {
                if (ally.func_70631_g_() || ally == this || !ally.func_70635_at().func_75522_a((Entity)target)) continue;
                ally.angerAt(target, false);
            }
        }
    }

    private void findRepellent() {
        this.repellent = null;
        BlockPos center = this.func_180425_c();
        for (BlockPos.MutableBlockPos pos : BlockPos.func_177975_b((BlockPos)new BlockPos(center.func_177958_n() - 8, center.func_177956_o() - 4, center.func_177952_p() - 8), (BlockPos)new BlockPos(center.func_177958_n() + 8, center.func_177956_o() + 4, center.func_177952_p() + 8))) {
            boolean litCampfire;
            if (!this.field_70170_p.func_175667_e((BlockPos)pos)) continue;
            ResourceLocation id = this.field_70170_p.func_180495_p((BlockPos)pos).func_177230_c().getRegistryName();
            boolean bl = litCampfire = this.field_70170_p.func_180495_p((BlockPos)pos).func_177230_c() == FFDBlocks.SOUL_CAMPFIRE && (Boolean)this.field_70170_p.func_180495_p((BlockPos)pos).func_177229_b((IProperty)BlockCampfire.LIT) != false;
            if (id == null || !"soul_fire".equals(id.func_110623_a()) && !"soul_torch".equals(id.func_110623_a()) && !"soul_lantern".equals(id.func_110623_a()) && !litCampfire || this.repellent != null && !(pos.func_177951_i((Vec3i)center) < this.repellent.func_177951_i((Vec3i)center))) continue;
            this.repellent = pos.func_185334_h();
        }
    }

    public static boolean loves(ItemStack stack) {
        if (stack.func_190926_b()) {
            return false;
        }
        if (stack.func_77973_b() instanceof ItemArmor && ((ItemArmor)stack.func_77973_b()).func_82812_d() == ItemArmor.ArmorMaterial.GOLD) {
            return true;
        }
        ResourceLocation name = stack.func_77973_b().getRegistryName();
        if (name == null) {
            return false;
        }
        String path = name.func_110623_a();
        if (path.startsWith("golden_") || path.startsWith("gold_") || path.equals("raw_gold") || path.equals("raw_gold_block") || path.equals("nether_gold_ore") || path.equals("gilded_blackstone") || path.equals("clock") || path.equals("bell") || path.equals("light_weighted_pressure_plate") || path.equals("speckled_melon")) {
            return true;
        }
        for (int ore : OreDictionary.getOreIDs((ItemStack)stack)) {
            String oreName = OreDictionary.getOreName((int)ore);
            if (!oreName.equals("ingotGold") && !oreName.equals("oreGold") && !oreName.equals("blockGold")) continue;
            return true;
        }
        return false;
    }

    private boolean wantsItem(ItemStack stack) {
        if (this.isBrute() || stack.func_190926_b() || this.admireDisabledTicks > 0 && this.func_70638_az() != null) {
            return false;
        }
        if (this.func_70631_g_() && stack.func_77973_b() == Items.field_151116_aA) {
            return false;
        }
        return EntityPiglin.loves(stack) && !this.isAdmiring() || stack.func_77973_b() == Items.field_151074_bl || this.eatCooldown == 0 && (stack.func_77973_b() == Items.field_151147_al || stack.func_77973_b() == Items.field_151157_am) || this.canEquip(stack);
    }

    private boolean canEquip(ItemStack stack) {
        EntityEquipmentSlot slot = EntityLiving.func_184640_d((ItemStack)stack);
        ItemStack current = this.func_184582_a(slot);
        if (stack.func_77973_b() instanceof ItemArmor) {
            return current.func_190926_b() || EntityPiglin.loves(stack) && !EntityPiglin.loves(current) || EntityPiglin.loves(stack) == EntityPiglin.loves(current) && ((ItemArmor)stack.func_77973_b()).field_77879_b > (current.func_77973_b() instanceof ItemArmor ? ((ItemArmor)current.func_77973_b()).field_77879_b : 0);
        }
        return slot == EntityEquipmentSlot.MAINHAND && (stack.func_77973_b() instanceof ItemSword || FFDItems.isCrossbowItem(stack.func_77973_b())) && (current.func_190926_b() || EntityPiglin.loves(stack) && !EntityPiglin.loves(current));
    }

    protected void func_175445_a(EntityItem entity) {
        ItemStack stack = entity.func_92059_d();
        if (!this.wantsItem(stack)) {
            return;
        }
        int count = stack.func_77973_b() == Items.field_151074_bl ? stack.func_190916_E() : 1;
        this.func_71001_a((Entity)entity, count);
        ItemStack taken = stack.func_77979_a(count);
        if (stack.func_190926_b()) {
            entity.func_70106_y();
        }
        this.func_110163_bv();
        if (taken.func_77973_b() == Items.field_151147_al || taken.func_77973_b() == Items.field_151157_am) {
            this.eatCooldown = 200;
            return;
        }
        if (EntityPiglin.loves(taken) && taken.func_77973_b() != Items.field_151074_bl) {
            if (entity.func_145800_j() != null) {
                this.distract(this.field_70170_p.func_72924_a(entity.func_145800_j()));
            }
            this.startAdmiring(taken);
        } else if (!this.equip(taken)) {
            this.store(taken);
        }
    }

    private void distract(EntityPlayer player) {
        if (!this.isBrute() && !this.func_70631_g_() && player instanceof EntityPlayerMP && !EntityPiglin.wearsGold((EntityLivingBase)player)) {
            FFDAdvancements.DISTRACT_PIGLIN.trigger((EntityPlayerMP)player);
        }
    }

    private boolean equip(ItemStack stack) {
        if (!this.canEquip(stack)) {
            return false;
        }
        EntityEquipmentSlot slot = EntityLiving.func_184640_d((ItemStack)stack);
        ItemStack previous = this.func_184582_a(slot);
        if (!previous.func_190926_b()) {
            this.func_70099_a(previous, 0.0f);
        }
        this.func_184201_a(slot, stack);
        this.func_184642_a(slot, 2.0f);
        return true;
    }

    private void store(ItemStack stack) {
        for (int index = 0; index < this.inventory.func_70302_i_() && !stack.func_190926_b(); ++index) {
            ItemStack existing = this.inventory.func_70301_a(index);
            if (existing.func_190926_b()) {
                this.inventory.func_70299_a(index, stack);
                return;
            }
            if (!ItemStack.func_179545_c((ItemStack)existing, (ItemStack)stack) || !ItemStack.func_77970_a((ItemStack)existing, (ItemStack)stack)) continue;
            int count = Math.min(stack.func_190916_E(), existing.func_77976_d() - existing.func_190916_E());
            existing.func_190917_f(count);
            stack.func_190918_g(count);
        }
        if (!stack.func_190926_b()) {
            this.func_70099_a(stack, 0.0f);
        }
    }

    public void startAdmiring(ItemStack stack) {
        if (!this.func_184592_cb().func_190926_b()) {
            this.store(this.func_184592_cb());
        }
        this.func_184611_a(EnumHand.OFF_HAND, stack);
        this.admireTicks = 119;
        this.field_70180_af.func_187227_b(ADMIRING, (Object)true);
        this.func_70661_as().func_75499_g();
    }

    private void finishAdmiring(boolean barter) {
        ItemStack admired = this.func_184592_cb();
        this.func_184611_a(EnumHand.OFF_HAND, ItemStack.field_190927_a);
        this.field_70180_af.func_187227_b(ADMIRING, (Object)false);
        this.admireTicks = 0;
        if (admired.func_190926_b()) {
            return;
        }
        if (!this.func_70631_g_() && admired.func_77973_b() == Items.field_151043_k) {
            if (barter && this.field_70170_p instanceof WorldServer) {
                List gifts = ((WorldServer)this.field_70170_p).func_184146_ak().func_186521_a(new ResourceLocation("farmers_future_delight", "gameplay/piglin_bartering")).func_186462_a(this.field_70146_Z, new LootContext.Builder((WorldServer)this.field_70170_p).func_186472_a((Entity)this).func_186471_a());
                EntityPlayer player = this.field_70170_p.func_72890_a((Entity)this, 16.0);
                Vec3d target = player == null ? this.func_174791_d().func_72441_c((double)(this.field_70146_Z.nextInt(9) - 4), 1.0, (double)(this.field_70146_Z.nextInt(9) - 4)) : player.func_174791_d();
                for (ItemStack gift : gifts) {
                    EntityItem item = new EntityItem(this.field_70170_p, this.field_70165_t, this.field_70163_u + (double)this.func_70047_e() - 0.3, this.field_70161_v, gift);
                    Vec3d direction = target.func_178788_d(this.func_174791_d()).func_72432_b().func_186678_a(0.3);
                    item.field_70159_w = direction.field_72450_a;
                    item.field_70181_x = 0.2;
                    item.field_70179_y = direction.field_72449_c;
                    item.func_174869_p();
                    this.field_70170_p.func_72838_d((Entity)item);
                }
            }
        } else if (!this.equip(admired)) {
            if (this.func_70631_g_() && !EntityPiglin.loves(this.func_184614_ca())) {
                if (!this.func_184614_ca().func_190926_b()) {
                    this.func_70099_a(this.func_184614_ca(), 0.0f);
                }
                this.func_184611_a(EnumHand.MAIN_HAND, admired);
            } else {
                this.store(admired);
            }
        }
    }

    public boolean func_184645_a(EntityPlayer player, EnumHand hand) {
        ResourceLocation type;
        ItemStack offered = player.func_184586_b(hand);
        if (!this.isBrute() && offered.func_77973_b() instanceof ItemMonsterPlacer && (type = EntityList.func_191301_a((Entity)this)) != null && type.equals((Object)ItemMonsterPlacer.func_190908_h((ItemStack)offered))) {
            Entity spawned;
            if (!this.field_70170_p.field_72995_K && (spawned = EntityList.func_188429_b((ResourceLocation)type, (World)this.field_70170_p)) instanceof EntityPiglin) {
                EntityPiglin baby = (EntityPiglin)spawned;
                baby.setBaby(true);
                if (baby.func_70631_g_()) {
                    baby.func_70012_b(this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.0f, 0.0f);
                    if (offered.func_82837_s()) {
                        baby.func_96094_a(offered.func_82833_r());
                    }
                    if (this.field_70170_p.func_72838_d((Entity)baby) && !player.field_71075_bZ.field_75098_d) {
                        offered.func_190918_g(1);
                    }
                }
            }
            return true;
        }
        if (!(this.isBrute() || this.func_70631_g_() || offered.func_77973_b() != Items.field_151043_k || this.admireDisabledTicks != 0 || this.isAdmiring())) {
            if (!this.field_70170_p.field_72995_K) {
                this.distract(player);
                this.startAdmiring(new ItemStack(Items.field_151043_k));
                if (!player.field_71075_bZ.field_75098_d) {
                    offered.func_190918_g(1);
                }
                this.func_110163_bv();
            }
            return true;
        }
        return super.func_184645_a(player, hand);
    }

    public boolean func_70097_a(DamageSource source, float amount) {
        EntityLivingBase attacker;
        boolean hurt = super.func_70097_a(source, amount);
        if (hurt && !this.field_70170_p.field_72995_K && source.func_76346_g() instanceof EntityLivingBase && !((attacker = (EntityLivingBase)source.func_76346_g()) instanceof EntityPiglin)) {
            int piglins;
            int hoglins;
            this.finishAdmiring(false);
            this.danceTicks = 0;
            this.field_70180_af.func_187227_b(DANCING, (Object)false);
            if (attacker instanceof EntityPlayer) {
                this.admireDisabledTicks = 400;
            }
            if (this.func_70631_g_()) {
                this.retreatTarget = attacker;
                this.retreatTicks = 100;
            }
            this.angerAt(attacker, true);
            if (!this.isBrute() && attacker instanceof EntityHoglin && !((EntityHoglin)attacker).isZoglin() && (hoglins = this.field_70170_p.func_175647_a(EntityHoglin.class, this.func_174813_aQ().func_186662_g(16.0), animal -> !animal.func_70631_g_() && !animal.isZoglin()).size()) > (piglins = this.field_70170_p.func_175647_a(EntityPiglin.class, this.func_174813_aQ().func_186662_g(16.0), animal -> !animal.func_70631_g_()).size())) {
                this.retreatTarget = attacker;
                this.retreatTicks = 100 + this.field_70146_Z.nextInt(301);
                this.huntCooldown = 2400;
                this.func_70624_b(null);
            }
        }
        return hurt;
    }

    public void func_70074_a(EntityLivingBase victim) {
        super.func_70074_a(victim);
        if (victim instanceof EntityHoglin && !this.isBrute()) {
            this.huntCooldown = 600 + this.field_70146_Z.nextInt(1801);
            this.func_70624_b(null);
            this.angerTarget = null;
            this.angerTicks = 0;
            if (this.field_70146_Z.nextFloat() < 0.1f) {
                this.danceTicks = 300;
                this.field_70180_af.func_187227_b(DANCING, (Object)true);
            }
        }
    }

    private void finishConversion() {
        ItemStack admired = this.isAdmiring() ? this.func_184592_cb() : ItemStack.field_190927_a;
        EntityPigZombie converted = new EntityPigZombie(this.field_70170_p);
        converted.func_82149_j((Entity)this);
        converted.func_82227_f(this.func_70631_g_());
        converted.func_174810_b(this.func_174814_R());
        converted.func_184224_h(this.func_190530_aW());
        if (this.func_145818_k_()) {
            converted.func_96094_a(this.func_95999_t());
            converted.func_174805_g(this.func_174833_aM());
        }
        if (this.func_104002_bU()) {
            converted.func_110163_bv();
        }
        for (EntityEquipmentSlot slot : EntityEquipmentSlot.values()) {
            converted.func_184201_a(slot, slot == EntityEquipmentSlot.OFFHAND && !admired.func_190926_b() ? ItemStack.field_190927_a : this.func_184582_a(slot).func_77946_l());
            converted.func_184642_a(slot, slot.func_188453_a() == EntityEquipmentSlot.Type.HAND ? this.field_82174_bp[slot.func_188454_b()] : this.field_184655_bs[slot.func_188454_b()]);
        }
        converted.func_70690_d(new PotionEffect(MobEffects.field_76431_k, 200));
        if (this.field_70170_p.func_72838_d((Entity)converted)) {
            if (!admired.func_190926_b()) {
                this.func_184611_a(EnumHand.OFF_HAND, ItemStack.field_190927_a);
                this.func_70099_a(admired, 0.0f);
            }
            for (int index = 0; index < this.inventory.func_70302_i_(); ++index) {
                if (this.inventory.func_70301_a(index).func_190926_b()) continue;
                this.func_70099_a(this.inventory.func_70301_a(index), 0.0f);
            }
            for (Entity passenger : new ArrayList(this.func_184188_bt())) {
                passenger.func_184205_a((Entity)converted, true);
            }
            if (this.func_110167_bD()) {
                converted.func_110162_b(this.func_110166_bE(), true);
            }
            this.func_184185_a(this.isBrute() ? FFDSounds.PIGLIN_BRUTE_CONVERTED_TO_ZOMBIFIED : FFDSounds.PIGLIN_CONVERTED_TO_ZOMBIFIED, 1.0f, 1.0f);
            this.func_70106_y();
        }
    }

    public IEntityLivingData func_180482_a(DifficultyInstance difficulty, @Nullable IEntityLivingData data) {
        IEntityLivingData result = super.func_180482_a(difficulty, data);
        if (!this.isBrute()) {
            this.setBaby(this.field_70146_Z.nextFloat() < 0.2f);
        }
        if (!this.func_70631_g_()) {
            ItemStack weapon;
            ItemStack itemStack = this.isBrute() ? new ItemStack(Items.field_151006_E) : (weapon = this.field_70146_Z.nextBoolean() ? FFDItems.effectiveStack(FFDItems.CROSSBOW) : new ItemStack(Items.field_151010_B));
            if (weapon.func_190926_b()) {
                weapon = new ItemStack(Items.field_151010_B);
            }
            this.func_184611_a(EnumHand.MAIN_HAND, weapon);
            if (!this.isBrute()) {
                for (EntityEquipmentSlot slot : new EntityEquipmentSlot[]{EntityEquipmentSlot.HEAD, EntityEquipmentSlot.CHEST, EntityEquipmentSlot.LEGS, EntityEquipmentSlot.FEET}) {
                    if (!(this.field_70146_Z.nextFloat() < 0.1f)) continue;
                    this.func_184201_a(slot, new ItemStack((Item)(slot == EntityEquipmentSlot.HEAD ? Items.field_151169_ag : (slot == EntityEquipmentSlot.CHEST ? Items.field_151171_ah : (slot == EntityEquipmentSlot.LEGS ? Items.field_151149_ai : Items.field_151151_aj)))));
                }
            }
        }
        if (this.isBrute()) {
            this.func_110163_bv();
            this.home = this.func_180425_c();
        }
        return result;
    }

    protected void func_82160_b(boolean recentlyHit, int looting) {
        super.func_82160_b(recentlyHit, looting);
        for (int index = 0; index < this.inventory.func_70302_i_(); ++index) {
            if (this.inventory.func_70301_a(index).func_190926_b()) continue;
            this.func_70099_a(this.inventory.func_70301_a(index), 0.0f);
        }
    }

    protected boolean func_70814_o() {
        return this.field_70170_p.func_175642_b(EnumSkyBlock.BLOCK, this.func_180425_c()) <= 11;
    }

    protected ResourceLocation func_184647_J() {
        return new ResourceLocation("farmers_future_delight", "entities/" + (this.isBrute() ? "piglin_brute" : "piglin"));
    }

    private int currentActivity() {
        return this.isAdmiring() ? 1 : (this.func_70638_az() != null ? 2 : (this.avoidingThreat || this.retreatTicks > 0 || this.repellent != null ? 3 : (this.isDancing() ? 4 : (this.func_184218_aH() ? 5 : 0))));
    }

    protected SoundEvent func_184639_G() {
        if (this.isBrute()) {
            return this.func_70638_az() == null ? FFDSounds.PIGLIN_BRUTE_AMBIENT : FFDSounds.PIGLIN_BRUTE_ANGRY;
        }
        if (this.func_70638_az() != null) {
            return FFDSounds.PIGLIN_ANGRY;
        }
        if (this.isConverting() || this.avoidingThreat || this.retreatTicks > 0) {
            return FFDSounds.PIGLIN_RETREAT;
        }
        if (this.isAdmiring()) {
            return FFDSounds.PIGLIN_ADMIRING_ITEM;
        }
        if (this.isDancing()) {
            return FFDSounds.PIGLIN_CELEBRATE;
        }
        for (EntityPlayer player2 : this.field_70170_p.func_175647_a(EntityPlayer.class, this.func_174813_aQ().func_186662_g(16.0), player -> !player.func_175149_v())) {
            if (!(this.func_70068_e((Entity)player2) <= 256.0) || !this.func_70635_at().func_75522_a((Entity)player2) || !EntityPiglin.loves(player2.func_184614_ca()) && !EntityPiglin.loves(player2.func_184592_cb())) continue;
            return FFDSounds.PIGLIN_JEALOUS;
        }
        return this.repellent != null ? FFDSounds.PIGLIN_RETREAT : FFDSounds.PIGLIN_AMBIENT;
    }

    protected SoundEvent func_184601_bQ(DamageSource source) {
        return this.isBrute() ? FFDSounds.PIGLIN_BRUTE_HURT : FFDSounds.PIGLIN_HURT;
    }

    protected SoundEvent func_184615_bR() {
        return this.isBrute() ? FFDSounds.PIGLIN_BRUTE_DEATH : FFDSounds.PIGLIN_DEATH;
    }

    protected void func_180429_a(BlockPos pos, Block block) {
        this.func_184185_a(this.isBrute() ? FFDSounds.PIGLIN_BRUTE_STEP : FFDSounds.PIGLIN_STEP, 0.15f, 1.0f);
    }

    public void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74757_a("IsBaby", this.func_70631_g_());
        compound.func_74757_a("IsImmuneToZombification", ((Boolean)this.field_70180_af.func_187225_a(IMMUNE)).booleanValue());
        compound.func_74768_a("TimeInOverworld", this.timeInOverworld);
        compound.func_74757_a("CannotHunt", this.cannotHunt);
        compound.func_74768_a("AngerTime", this.angerTicks);
        if (this.angerTarget != null) {
            compound.func_186854_a("AngryAt", this.angerTarget);
        }
        compound.func_74768_a("AdmireTicks", this.admireTicks);
        compound.func_74768_a("AdmireDisabledTicks", this.admireDisabledTicks);
        compound.func_74768_a("HuntCooldown", this.huntCooldown);
        compound.func_74768_a("EatCooldown", this.eatCooldown);
        compound.func_74768_a("DanceTicks", this.danceTicks);
        compound.func_74768_a("RideCooldown", this.rideCooldown);
        compound.func_74768_a("RideTicks", this.rideTicks);
        if (this.home != null) {
            compound.func_74772_a("Home", this.home.func_177986_g());
        }
        NBTTagList contents = new NBTTagList();
        for (int index = 0; index < this.inventory.func_70302_i_(); ++index) {
            if (this.inventory.func_70301_a(index).func_190926_b()) continue;
            NBTTagCompound stack = this.inventory.func_70301_a(index).func_77955_b(new NBTTagCompound());
            stack.func_74774_a("Slot", (byte)index);
            contents.func_74742_a((NBTBase)stack);
        }
        compound.func_74782_a("Inventory", (NBTBase)contents);
    }

    public void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.setBaby(compound.func_74767_n("IsBaby"));
        this.setImmuneToZombification(compound.func_74767_n("IsImmuneToZombification"));
        this.timeInOverworld = compound.func_74762_e("TimeInOverworld");
        this.cannotHunt = compound.func_74767_n("CannotHunt");
        this.angerTicks = compound.func_74762_e("AngerTime");
        this.angerTarget = compound.func_186855_b("AngryAt") ? compound.func_186857_a("AngryAt") : null;
        this.admireTicks = compound.func_74762_e("AdmireTicks");
        this.admireDisabledTicks = compound.func_74762_e("AdmireDisabledTicks");
        this.field_70180_af.func_187227_b(ADMIRING, (Object)(this.admireTicks > 0 ? 1 : 0));
        if (compound.func_74764_b("HuntCooldown")) {
            this.huntCooldown = compound.func_74762_e("HuntCooldown");
        }
        this.eatCooldown = compound.func_74762_e("EatCooldown");
        this.danceTicks = compound.func_74762_e("DanceTicks");
        this.field_70180_af.func_187227_b(DANCING, (Object)(this.danceTicks > 0 ? 1 : 0));
        if (compound.func_74764_b("RideCooldown")) {
            this.rideCooldown = compound.func_74762_e("RideCooldown");
        }
        this.rideTicks = compound.func_74762_e("RideTicks");
        if (compound.func_74764_b("Home")) {
            this.home = BlockPos.func_177969_a((long)compound.func_74763_f("Home"));
        }
        this.inventory.func_174888_l();
        NBTTagList contents = compound.func_150295_c("Inventory", 10);
        for (int index = 0; index < contents.func_74745_c(); ++index) {
            NBTTagCompound stack = contents.func_150305_b(index);
            int slot = stack.func_74771_c("Slot") & 0xFF;
            if (slot >= this.inventory.func_70302_i_()) continue;
            this.inventory.func_70299_a(slot, new ItemStack(stack));
        }
    }

    private final class CrossbowGoal
    extends EntityAIBase {
        private CrossbowState state = CrossbowState.UNCHARGED;
        private ItemStack chargingWeapon = ItemStack.field_190927_a;
        private int chargingTicks;
        private int attackDelay;

        private CrossbowGoal() {
            this.func_75248_a(3);
        }

        public boolean func_75250_a() {
            return !EntityPiglin.this.func_70631_g_() && !EntityPiglin.this.isAdmiring() && !EntityPiglin.this.avoidingThreat && EntityPiglin.this.retreatTicks == 0 && EntityPiglin.this.hasCrossbow() && EntityPiglin.this.func_70638_az() != null;
        }

        public boolean func_75253_b() {
            return this.func_75250_a();
        }

        public void func_75251_c() {
            EntityPiglin.this.field_70180_af.func_187227_b(CHARGING, (Object)false);
            this.chargingTicks = 0;
            this.attackDelay = 0;
            EntityPiglin.this.func_184602_cy();
            if (this.chargingWeapon.func_77973_b() instanceof ItemCrossbow && this.chargingWeapon.func_77942_o()) {
                this.chargingWeapon.func_77978_p().func_82580_o("ChargedProjectiles");
            }
            this.chargingWeapon = ItemStack.field_190927_a;
            this.state = CrossbowState.UNCHARGED;
        }

        public void func_75246_d() {
            EntityLivingBase target = EntityPiglin.this.func_70638_az();
            if (target == null) {
                return;
            }
            boolean visible = EntityPiglin.this.func_70635_at().func_75522_a((Entity)target);
            double distance = EntityPiglin.this.func_70068_e((Entity)target);
            EntityPiglin.this.func_70671_ap().func_75651_a((Entity)target, 30.0f, 30.0f);
            if (visible && distance < 25.0) {
                EntityPiglin.this.func_70661_as().func_75499_g();
                EntityPiglin.this.func_70605_aq().func_188488_a(-0.75f, 0.0f);
                EntityPiglin.this.field_70177_z = EntityPiglin.this.field_70759_as;
            } else if (distance > 64.0 || !visible) {
                EntityPiglin.this.func_70661_as().func_75497_a((Entity)target, 1.0);
            } else {
                EntityPiglin.this.func_70661_as().func_75499_g();
            }
            ItemStack weapon = EntityPiglin.this.func_184614_ca();
            if (this.state != CrossbowState.UNCHARGED && weapon != this.chargingWeapon) {
                this.func_75251_c();
            }
            if (this.state == CrossbowState.UNCHARGED) {
                if (!visible || distance > 256.0) {
                    return;
                }
                this.chargingWeapon = weapon;
                EntityPiglin.this.func_184598_c(EnumHand.MAIN_HAND);
                EntityPiglin.this.field_70180_af.func_187227_b(CHARGING, (Object)true);
                this.chargingTicks = 0;
                this.state = CrossbowState.CHARGING;
                return;
            }
            if (this.state == CrossbowState.CHARGING) {
                if (!EntityPiglin.this.func_184587_cr()) {
                    this.func_75251_c();
                    return;
                }
                if (++this.chargingTicks < Math.max(5, ItemCrossbow.getChargeDuration(weapon))) {
                    return;
                }
                if (weapon.func_77973_b() instanceof ItemCrossbow && !ItemCrossbow.isCharged(weapon)) {
                    ItemCrossbow.loadProjectileForMob(weapon, new ItemStack(Items.field_151032_g));
                    EntityPiglin.this.func_184185_a(FFDSounds.CROSSBOW_LOADING_END, 1.0f, 1.0f);
                }
                EntityPiglin.this.field_70180_af.func_187227_b(CHARGING, (Object)false);
                EntityPiglin.this.func_184602_cy();
                this.attackDelay = 20 + EntityPiglin.this.field_70146_Z.nextInt(20);
                this.state = CrossbowState.CHARGED;
                return;
            }
            if (this.state == CrossbowState.CHARGED) {
                if (--this.attackDelay == 0) {
                    this.state = CrossbowState.READY_TO_ATTACK;
                }
                return;
            }
            if (!visible || distance > 256.0) {
                return;
            }
            if (weapon.func_77973_b() instanceof ItemCrossbow) {
                ((ItemCrossbow)weapon.func_77973_b()).fireLoadedProjectiles(EntityPiglin.this.field_70170_p, (EntityLivingBase)EntityPiglin.this, weapon, 1.6f);
            } else {
                EntityTippedArrow arrow = new EntityTippedArrow(EntityPiglin.this.field_70170_p, (EntityLivingBase)EntityPiglin.this);
                double directionX = target.field_70165_t - EntityPiglin.this.field_70165_t;
                double directionZ = target.field_70161_v - EntityPiglin.this.field_70161_v;
                arrow.func_70186_c(directionX, target.field_70163_u + (double)target.field_70131_O / 3.0 - arrow.field_70163_u + Math.sqrt(directionX * directionX + directionZ * directionZ) * 0.2, directionZ, 1.6f, (float)(14 - EntityPiglin.this.field_70170_p.func_175659_aa().func_151525_a() * 4));
                arrow.field_70251_a = EntityArrow.PickupStatus.DISALLOWED;
                EntityPiglin.this.field_70170_p.func_72838_d((Entity)arrow);
                weapon.func_77972_a(1, (EntityLivingBase)EntityPiglin.this);
                EntityPiglin.this.func_184185_a(FFDSounds.CROSSBOW_SHOOT, 1.0f, 1.0f);
            }
            this.chargingWeapon = ItemStack.field_190927_a;
            this.state = CrossbowState.UNCHARGED;
        }
    }

    private static enum CrossbowState {
        UNCHARGED,
        CHARGING,
        CHARGED,
        READY_TO_ATTACK;

    }

    private final class AvoidThreatGoal<T extends Entity>
    extends EntityAIAvoidEntity<T> {
        private final boolean babiesOnly;

        private AvoidThreatGoal(Class<T> type, float distance, boolean babiesOnly) {
            super((EntityCreature)EntityPiglin.this, type, distance, 1.0, 1.0);
            this.babiesOnly = babiesOnly;
        }

        public boolean func_75250_a() {
            return (!this.babiesOnly || EntityPiglin.this.func_70631_g_()) && super.func_75250_a();
        }

        public void func_75249_e() {
            EntityPiglin.this.avoidingThreat = true;
            EntityPiglin.this.func_70624_b(null);
            super.func_75249_e();
        }

        public void func_75251_c() {
            EntityPiglin.this.avoidingThreat = false;
            super.func_75251_c();
        }
    }

    private final class FleeGoal
    extends EntityAIBase {
        private Vec3d destination;

        private FleeGoal() {
            this.func_75248_a(3);
        }

        public boolean func_75250_a() {
            Vec3d danger;
            Vec3d vec3d = EntityPiglin.this.retreatTicks > 0 && EntityPiglin.this.retreatTarget != null ? EntityPiglin.this.retreatTarget.func_174791_d() : (danger = EntityPiglin.this.repellent == null ? null : new Vec3d((Vec3i)EntityPiglin.this.repellent));
            if (danger == null) {
                return false;
            }
            this.destination = RandomPositionGenerator.func_75461_b((EntityCreature)EntityPiglin.this, (int)16, (int)7, (Vec3d)danger);
            return this.destination != null;
        }

        public void func_75249_e() {
            EntityPiglin.this.func_70624_b(null);
            EntityPiglin.this.func_70661_as().func_75492_a(this.destination.field_72450_a, this.destination.field_72448_b, this.destination.field_72449_c, 1.0);
        }

        public boolean func_75253_b() {
            return !EntityPiglin.this.func_70661_as().func_75500_f() && (EntityPiglin.this.retreatTicks > 0 || EntityPiglin.this.repellent != null);
        }
    }

    private final class AdmireGoal
    extends EntityAIBase {
        private AdmireGoal() {
            this.func_75248_a(3);
        }

        public boolean func_75250_a() {
            return EntityPiglin.this.isAdmiring();
        }

        public void func_75249_e() {
            EntityPiglin.this.func_70661_as().func_75499_g();
        }

        public void func_75246_d() {
            EntityPiglin.this.field_70125_A = 25.0f;
        }

        public void func_75251_c() {
            EntityPiglin.this.field_70125_A = 0.0f;
        }
    }

    private final class BabyRideGoal
    extends EntityAIBase {
        private Entity carrier;

        private BabyRideGoal() {
            this.func_75248_a(3);
        }

        public boolean func_75250_a() {
            if (!EntityPiglin.this.func_70631_g_() || EntityPiglin.this.func_184218_aH() || EntityPiglin.this.isAdmiring() || EntityPiglin.this.retreatTicks > 0 || EntityPiglin.this.rideCooldown > 0) {
                return false;
            }
            this.carrier = null;
            Iterator iterator = EntityPiglin.this.field_70170_p.func_175647_a(EntityHoglin.class, EntityPiglin.this.func_174813_aQ().func_186662_g(8.0), animal -> animal.func_70631_g_() && !animal.isZoglin() && animal.func_70089_S()).iterator();
            while (iterator.hasNext()) {
                int depth;
                EntityHoglin hoglin;
                EntityHoglin candidate = hoglin = (EntityHoglin)((Object)iterator.next());
                for (depth = 0; !candidate.func_184188_bt().isEmpty() && depth < 3; ++depth) {
                    candidate = (Entity)candidate.func_184188_bt().get(0);
                }
                if (depth >= 3 || candidate == EntityPiglin.this || !(candidate instanceof EntityHoglin) && !(candidate instanceof EntityPiglin) || this.carrier != null && !(EntityPiglin.this.func_70068_e((Entity)candidate) < EntityPiglin.this.func_70068_e(this.carrier))) continue;
                this.carrier = candidate;
            }
            return this.carrier != null;
        }

        public boolean func_75253_b() {
            return this.carrier != null && this.carrier.func_70089_S() && !EntityPiglin.this.func_184218_aH() && EntityPiglin.this.retreatTicks == 0 && EntityPiglin.this.func_70068_e(this.carrier) < 144.0;
        }

        public void func_75246_d() {
            if (EntityPiglin.this.func_70068_e(this.carrier) <= 2.25) {
                if (EntityPiglin.this.func_184220_m(this.carrier)) {
                    EntityPiglin.this.rideTicks = 200 + EntityPiglin.this.field_70146_Z.nextInt(401);
                    EntityPiglin.this.rideCooldown = 200 + EntityPiglin.this.field_70146_Z.nextInt(601);
                    EntityPiglin.this.func_70661_as().func_75499_g();
                }
            } else {
                EntityPiglin.this.func_70661_as().func_75497_a(this.carrier, 0.8);
            }
        }

        public void func_75251_c() {
            this.carrier = null;
        }
    }
}

