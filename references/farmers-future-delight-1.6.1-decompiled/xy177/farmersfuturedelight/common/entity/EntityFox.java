/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityAgeable
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.IEntityLivingData
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIAttackMelee
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAIHurtByTarget
 *  net.minecraft.entity.ai.EntityAILookIdle
 *  net.minecraft.entity.ai.EntityAIMate
 *  net.minecraft.entity.ai.EntityAINearestAttackableTarget
 *  net.minecraft.entity.ai.EntityAIPanic
 *  net.minecraft.entity.ai.EntityAISwimming
 *  net.minecraft.entity.ai.EntityAIWander
 *  net.minecraft.entity.ai.EntityAIWatchClosest
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.monster.EntityPolarBear
 *  net.minecraft.entity.passive.EntityAnimal
 *  net.minecraft.entity.passive.EntityChicken
 *  net.minecraft.entity.passive.EntityRabbit
 *  net.minecraft.entity.passive.EntityWolf
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Biomes
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.ItemFood
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.world.DifficultyInstance
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 */
package xy177.farmersfuturedelight.common.entity;

import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityPolarBear;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Biomes;
import net.minecraft.init.Items;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import xy177.farmersfuturedelight.common.entity.ai.EntityAIFoxAvoid;
import xy177.farmersfuturedelight.common.entity.ai.EntityAIFoxEatBerries;
import xy177.farmersfuturedelight.common.entity.ai.EntityAIFoxPounce;
import xy177.farmersfuturedelight.common.entity.ai.EntityAIFoxSleep;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class EntityFox
extends EntityAnimal {
    private static final DataParameter<Integer> VARIANT = EntityDataManager.func_187226_a(EntityFox.class, (DataSerializer)DataSerializers.field_187192_b);
    private static final DataParameter<Byte> FLAGS = EntityDataManager.func_187226_a(EntityFox.class, (DataSerializer)DataSerializers.field_187191_a);
    private static final DataParameter<String> TRUSTED_PLAYER_0 = EntityDataManager.func_187226_a(EntityFox.class, (DataSerializer)DataSerializers.field_187194_d);
    private static final DataParameter<String> TRUSTED_PLAYER_1 = EntityDataManager.func_187226_a(EntityFox.class, (DataSerializer)DataSerializers.field_187194_d);
    private static final int SITTING = 1;
    private static final int CROUCHING = 4;
    private static final int INTERESTED = 8;
    private static final int POUNCING = 16;
    private static final int SLEEPING = 32;
    private static final int DEFENDING = 128;
    private int ticksSinceAte;
    private float interestedAngle;
    private float previousInterestedAngle;
    private float crouchAmount;
    private float previousCrouchAmount;

    public EntityFox(World world) {
        super(world);
        this.func_70105_a(0.6f, 0.7f);
        this.func_98053_h(true);
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(VARIANT, (Object)0);
        this.field_70180_af.func_187214_a(FLAGS, (Object)0);
        this.field_70180_af.func_187214_a(TRUSTED_PLAYER_0, (Object)"");
        this.field_70180_af.func_187214_a(TRUSTED_PLAYER_1, (Object)"");
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e);
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(10.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.3);
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(2.0);
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(32.0);
    }

    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIPanic((EntityCreature)this, 2.2));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAIMate((EntityAnimal)this, 1.0));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new EntityAIFoxAvoid(this, EntityPlayer.class, 16.0, 1.6, 1.4, entity -> !this.trusts((EntityLivingBase)entity) && !((EntityPlayer)entity).func_184812_l_() && !((EntityPlayer)entity).func_175149_v()));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new EntityAIFoxAvoid(this, EntityWolf.class, 8.0, 1.6, 1.4, entity -> !((EntityWolf)entity).func_70909_n()));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new EntityAIFoxAvoid(this, EntityPolarBear.class, 8.0, 1.6, 1.4, entity -> true));
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new EntityAIFoxPounce(this));
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new EntityAIAttackMelee((EntityCreature)this, 1.2, true));
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new EntityAIFoxEatBerries(this, 1.2));
        this.field_70714_bg.func_75776_a(7, (EntityAIBase)new EntityAIFoxSleep(this));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAIWander((EntityCreature)this, 1.0));
        this.field_70714_bg.func_75776_a(9, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityPlayer.class, 24.0f));
        this.field_70714_bg.func_75776_a(10, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new FoxHurtByTarget(this));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, EntityChicken.class, false));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, EntityRabbit.class, false));
    }

    public IEntityLivingData func_180482_a(DifficultyInstance difficulty, @Nullable IEntityLivingData livingData) {
        IEntityLivingData result = super.func_180482_a(difficulty, livingData);
        Biome biome = this.field_70170_p.func_180494_b(this.func_180425_c());
        this.setSnowVariant(biome == Biomes.field_150584_S || biome == Biomes.field_185431_ac);
        if (this.field_70146_Z.nextFloat() < 0.2f) {
            float roll = this.field_70146_Z.nextFloat();
            ItemStack held = roll < 0.05f ? new ItemStack(Items.field_151166_bC) : (roll < 0.2f ? new ItemStack(Items.field_151110_aK) : (roll < 0.4f ? new ItemStack(this.field_70146_Z.nextBoolean() ? Items.field_179556_br : Items.field_179555_bs) : (roll < 0.6f ? new ItemStack(Items.field_151015_O) : (roll < 0.8f ? new ItemStack(Items.field_151116_aA) : new ItemStack(Items.field_151008_G)))));
            this.func_184201_a(EntityEquipmentSlot.MAINHAND, held);
            this.func_184642_a(EntityEquipmentSlot.MAINHAND, 2.0f);
        }
        return result;
    }

    public void func_70636_d() {
        super.func_70636_d();
        this.previousInterestedAngle = this.interestedAngle;
        this.interestedAngle = EntityFox.approach(this.interestedAngle, this.isInterested() ? 1.0f : 0.0f, 0.4f);
        this.previousCrouchAmount = this.crouchAmount;
        float f = this.crouchAmount = this.isCrouching() ? Math.min(5.0f, this.crouchAmount + 0.2f) : 0.0f;
        if (!this.field_70170_p.field_72995_K) {
            this.updateHeldFood();
            if (this.func_70638_az() != null || this.func_70090_H() || this.field_70170_p.func_72911_I()) {
                this.setSleeping(false);
                this.setSitting(false);
            }
            if (this.func_70638_az() == null) {
                this.setCrouching(false);
                this.setInterested(false);
            }
        }
    }

    private void updateHeldFood() {
        ItemStack held = this.func_184614_ca();
        if (held.func_190926_b() || !(held.func_77973_b() instanceof ItemFood) || this.func_70638_az() != null || !this.field_70122_E || this.isSleeping()) {
            this.ticksSinceAte = 0;
            return;
        }
        if (++this.ticksSinceAte > 600) {
            ItemStack remaining = held.func_77973_b().func_77654_b(held, this.field_70170_p, (EntityLivingBase)this);
            this.func_184201_a(EntityEquipmentSlot.MAINHAND, remaining);
            this.ticksSinceAte = 0;
        } else if (this.ticksSinceAte > 560 && this.field_70146_Z.nextFloat() < 0.1f) {
            this.playFoxSound(FFDSounds.FOX_EAT);
        }
    }

    public boolean func_70877_b(ItemStack stack) {
        return FFDItems.isSweetBerryEnabled() && this.isSweetBerryStack(stack);
    }

    public boolean isSweetBerryStack(ItemStack stack) {
        ItemStack berries = FFDItems.effectiveStack(FFDItems.SWEET_BERRIES);
        return !stack.func_190926_b() && !berries.func_190926_b() && ItemStack.func_179545_c((ItemStack)stack, (ItemStack)berries);
    }

    @Nullable
    public EntityFox createChild(EntityAgeable mate) {
        if (!(mate instanceof EntityFox)) {
            return null;
        }
        EntityFox child = new EntityFox(this.field_70170_p);
        EntityFox other = (EntityFox)mate;
        child.setSnowVariant(this.field_70146_Z.nextBoolean() ? this.isSnowVariant() : other.isSnowVariant());
        EntityPlayerMP first = this.func_191993_do();
        EntityPlayerMP second = other.func_191993_do();
        if (first != null) {
            child.addTrustedPlayer(first.func_110124_au());
        }
        if (!(second == null || first != null && first.func_110124_au().equals(second.func_110124_au()))) {
            child.addTrustedPlayer(second.func_110124_au());
        }
        return child;
    }

    public boolean func_70878_b(EntityAnimal other) {
        return other instanceof EntityFox && super.func_70878_b(other);
    }

    public boolean func_70097_a(DamageSource source, float amount) {
        boolean damaged;
        EntityLivingBase attacker;
        EntityLivingBase entityLivingBase = attacker = source.func_76346_g() instanceof EntityLivingBase ? (EntityLivingBase)source.func_76346_g() : null;
        if (!this.field_70170_p.field_72995_K && attacker != null && attacker != this && !this.trusts(attacker)) {
            this.setDefending(true);
        }
        if (!(damaged = super.func_70097_a(source, amount))) {
            this.setDefending(false);
        }
        return damaged;
    }

    public void func_70624_b(@Nullable EntityLivingBase target) {
        super.func_70624_b(target);
        if (target == null) {
            this.setDefending(false);
        } else {
            this.setSleeping(false);
            this.setSitting(false);
        }
    }

    public void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74768_a("Variant", this.isSnowVariant() ? 1 : 0);
        compound.func_74757_a("Sleeping", this.isSleeping());
        compound.func_74757_a("Sitting", this.isSitting());
        compound.func_74757_a("Crouching", this.isCrouching());
        compound.func_74778_a("TrustedPlayer0", (String)this.field_70180_af.func_187225_a(TRUSTED_PLAYER_0));
        compound.func_74778_a("TrustedPlayer1", (String)this.field_70180_af.func_187225_a(TRUSTED_PLAYER_1));
    }

    public void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.setSnowVariant(compound.func_74762_e("Variant") == 1);
        this.setSleeping(compound.func_74767_n("Sleeping"));
        this.setSitting(compound.func_74767_n("Sitting"));
        this.setCrouching(compound.func_74767_n("Crouching"));
        this.field_70180_af.func_187227_b(TRUSTED_PLAYER_0, (Object)compound.func_74779_i("TrustedPlayer0"));
        this.field_70180_af.func_187227_b(TRUSTED_PLAYER_1, (Object)compound.func_74779_i("TrustedPlayer1"));
    }

    public boolean isSnowVariant() {
        return (Integer)this.field_70180_af.func_187225_a(VARIANT) == 1;
    }

    public void setSnowVariant(boolean snow) {
        this.field_70180_af.func_187227_b(VARIANT, (Object)(snow ? 1 : 0));
    }

    public boolean isSitting() {
        return this.getFoxFlag(1);
    }

    public void setSitting(boolean value) {
        this.setFoxFlag(1, value);
    }

    public boolean isCrouching() {
        return this.getFoxFlag(4);
    }

    public void setCrouching(boolean value) {
        this.setFoxFlag(4, value);
    }

    public boolean isInterested() {
        return this.getFoxFlag(8);
    }

    public void setInterested(boolean value) {
        this.setFoxFlag(8, value);
    }

    public boolean isPouncing() {
        return this.getFoxFlag(16);
    }

    public void setPouncing(boolean value) {
        this.setFoxFlag(16, value);
    }

    public boolean isSleeping() {
        return this.getFoxFlag(32);
    }

    public void setSleeping(boolean value) {
        this.setFoxFlag(32, value);
    }

    public boolean isDefending() {
        return this.getFoxFlag(128);
    }

    private void setDefending(boolean value) {
        this.setFoxFlag(128, value);
    }

    public float getInterestedAngle(float partialTicks) {
        return this.previousInterestedAngle + (this.interestedAngle - this.previousInterestedAngle) * partialTicks;
    }

    public float getCrouchAmount(float partialTicks) {
        return this.previousCrouchAmount + (this.crouchAmount - this.previousCrouchAmount) * partialTicks;
    }

    public void playFoxSound(SoundEvent sound) {
        this.func_184185_a(sound, 1.0f, 0.8f + this.field_70146_Z.nextFloat() * 0.4f);
    }

    @Nullable
    protected SoundEvent func_184639_G() {
        return FFDSounds.FOX_AMBIENT;
    }

    @Nullable
    protected SoundEvent func_184601_bQ(DamageSource source) {
        return FFDSounds.FOX_HURT;
    }

    @Nullable
    protected SoundEvent func_184615_bR() {
        return FFDSounds.FOX_DEATH;
    }

    public boolean func_70652_k(Entity target) {
        this.func_130011_c(target);
        boolean hit = target.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)this), (float)this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e());
        if (hit) {
            this.func_174815_a((EntityLivingBase)this, target);
            this.playFoxSound(FFDSounds.FOX_BITE);
        }
        return hit;
    }

    protected boolean func_175448_a(ItemStack stack) {
        ItemStack held = this.func_184614_ca();
        return super.func_175448_a(stack) && (held.func_190926_b() || stack.func_77973_b() instanceof ItemFood && !(held.func_77973_b() instanceof ItemFood));
    }

    protected void func_175445_a(EntityItem itemEntity) {
        ItemStack incoming = itemEntity.func_92059_d();
        if (!this.func_175448_a(incoming)) {
            return;
        }
        ItemStack held = this.func_184614_ca();
        if (!held.func_190926_b()) {
            EntityItem spit = this.func_70099_a(held.func_77946_l(), 0.0f);
            if (spit != null) {
                spit.field_70159_w = this.func_70040_Z().field_72450_a * 0.3;
                spit.field_70181_x = 0.1;
                spit.field_70179_y = this.func_70040_Z().field_72449_c * 0.3;
            }
            this.playFoxSound(FFDSounds.FOX_SPIT);
        }
        ItemStack picked = incoming.func_77979_a(1);
        this.func_184201_a(EntityEquipmentSlot.MAINHAND, picked);
        this.func_184642_a(EntityEquipmentSlot.MAINHAND, 2.0f);
        this.func_71001_a((Entity)itemEntity, 1);
        if (incoming.func_190926_b()) {
            itemEntity.func_70106_y();
        }
    }

    public boolean trusts(EntityLivingBase entity) {
        return entity != null && (this.isTrusted((String)this.field_70180_af.func_187225_a(TRUSTED_PLAYER_0), entity) || this.isTrusted((String)this.field_70180_af.func_187225_a(TRUSTED_PLAYER_1), entity));
    }

    public void addTrustedPlayer(UUID uuid) {
        String value = uuid.toString();
        if (((String)this.field_70180_af.func_187225_a(TRUSTED_PLAYER_0)).isEmpty()) {
            this.field_70180_af.func_187227_b(TRUSTED_PLAYER_0, (Object)value);
        } else if (!((String)this.field_70180_af.func_187225_a(TRUSTED_PLAYER_0)).equals(value) && ((String)this.field_70180_af.func_187225_a(TRUSTED_PLAYER_1)).isEmpty()) {
            this.field_70180_af.func_187227_b(TRUSTED_PLAYER_1, (Object)value);
        }
    }

    private boolean isTrusted(String uuid, EntityLivingBase entity) {
        return !uuid.isEmpty() && uuid.equals(entity.func_110124_au().toString());
    }

    private boolean getFoxFlag(int flag) {
        return ((Byte)this.field_70180_af.func_187225_a(FLAGS) & flag) != 0;
    }

    private void setFoxFlag(int flag, boolean value) {
        byte flags = (Byte)this.field_70180_af.func_187225_a(FLAGS);
        this.field_70180_af.func_187227_b(FLAGS, (Object)((byte)(value ? flags | flag : flags & ~flag)));
    }

    private static float approach(float value, float target, float step) {
        return value < target ? Math.min(target, value + step) : Math.max(target, value - step);
    }

    private static final class FoxHurtByTarget
    extends EntityAIHurtByTarget {
        private final EntityFox fox;

        private FoxHurtByTarget(EntityFox fox) {
            super((EntityCreature)fox, true, new Class[0]);
            this.fox = fox;
        }

        public boolean func_75250_a() {
            EntityLivingBase attacker = this.fox.func_70643_av();
            return attacker != null && !this.fox.trusts(attacker) && super.func_75250_a();
        }

        public void func_75249_e() {
            super.func_75249_e();
            this.fox.setDefending(true);
            this.fox.playFoxSound(FFDSounds.FOX_AGGRO);
        }
    }
}

