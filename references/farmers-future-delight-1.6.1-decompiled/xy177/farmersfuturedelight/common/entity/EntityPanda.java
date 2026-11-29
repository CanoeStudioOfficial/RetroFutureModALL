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
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIAttackMelee
 *  net.minecraft.entity.ai.EntityAIAvoidEntity
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAIFollowParent
 *  net.minecraft.entity.ai.EntityAIHurtByTarget
 *  net.minecraft.entity.ai.EntityAILookIdle
 *  net.minecraft.entity.ai.EntityAIMate
 *  net.minecraft.entity.ai.EntityAIPanic
 *  net.minecraft.entity.ai.EntityAISwimming
 *  net.minecraft.entity.ai.EntityAITempt
 *  net.minecraft.entity.ai.EntityAIWander
 *  net.minecraft.entity.ai.EntityAIWatchClosest
 *  net.minecraft.entity.ai.EntityMoveHelper
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.monster.EntityMob
 *  net.minecraft.entity.passive.EntityAnimal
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
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.DifficultyInstance
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.storage.loot.LootContext
 *  net.minecraft.world.storage.loot.LootContext$Builder
 */
package xy177.farmersfuturedelight.common.entity;

import java.util.List;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIFollowParent;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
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
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.loot.LootContext;
import xy177.farmersfuturedelight.common.FFDEntityLootTables;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class EntityPanda
extends EntityAnimal {
    private static final DataParameter<Byte> MAIN_GENE = EntityDataManager.func_187226_a(EntityPanda.class, (DataSerializer)DataSerializers.field_187191_a);
    private static final DataParameter<Byte> HIDDEN_GENE = EntityDataManager.func_187226_a(EntityPanda.class, (DataSerializer)DataSerializers.field_187191_a);
    private static final DataParameter<Byte> FLAGS = EntityDataManager.func_187226_a(EntityPanda.class, (DataSerializer)DataSerializers.field_187191_a);
    private static final DataParameter<Integer> EAT_TICKS = EntityDataManager.func_187226_a(EntityPanda.class, (DataSerializer)DataSerializers.field_187192_b);
    private static final DataParameter<Integer> SNEEZE_TICKS = EntityDataManager.func_187226_a(EntityPanda.class, (DataSerializer)DataSerializers.field_187192_b);
    private static final DataParameter<Integer> UNHAPPY_TICKS = EntityDataManager.func_187226_a(EntityPanda.class, (DataSerializer)DataSerializers.field_187192_b);
    private static final int SNEEZING = 2;
    private static final int ROLLING = 4;
    private static final int SITTING = 8;
    private static final int ON_BACK = 16;
    private int rollTicks;
    private double rollMotionX;
    private double rollMotionZ;
    private float sitAmount;
    private float previousSitAmount;
    private float onBackAmount;
    private float previousOnBackAmount;
    private float rollAmount;
    private float previousRollAmount;
    private boolean gotBamboo;
    private boolean didBite;

    protected ResourceLocation func_184647_J() {
        return FFDEntityLootTables.PANDA;
    }

    public EntityPanda(World world) {
        super(world);
        this.func_70105_a(1.3f, 1.25f);
        this.field_70765_h = new EntityMoveHelper((EntityLiving)this){

            public void func_75641_c() {
                if (EntityPanda.this.canPerformAction()) {
                    super.func_75641_c();
                } else {
                    EntityPanda.this.func_191989_p(0.0f);
                    EntityPanda.this.func_184646_p(0.0f);
                    EntityPanda.this.func_70659_e(0.0f);
                }
            }
        };
        Item bamboo = FFDItems.effectiveItem(FFDItems.BAMBOO);
        if (bamboo != null) {
            this.field_70714_bg.func_75776_a(4, (EntityAIBase)new EntityAITempt((EntityCreature)this, 1.0, bamboo, false){

                public boolean func_75250_a() {
                    return EntityPanda.this.canPerformAction() && super.func_75250_a();
                }

                public boolean func_75253_b() {
                    return EntityPanda.this.canPerformAction() && super.func_75253_b();
                }
            });
        }
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(MAIN_GENE, (Object)((byte)Gene.NORMAL.id));
        this.field_70180_af.func_187214_a(HIDDEN_GENE, (Object)((byte)Gene.NORMAL.id));
        this.field_70180_af.func_187214_a(FLAGS, (Object)0);
        this.field_70180_af.func_187214_a(EAT_TICKS, (Object)0);
        this.field_70180_af.func_187214_a(SNEEZE_TICKS, (Object)0);
        this.field_70180_af.func_187214_a(UNHAPPY_TICKS, (Object)0);
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e);
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(20.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.15);
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(6.0);
    }

    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new PandaPanicGoal(this, 2.0));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new PandaMateGoal(this));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new PandaAttackGoal(this, 1.2, true));
        this.field_70714_bg.func_75776_a(5, new PandaAvoidGoal(this, EntityPlayer.class, 8.0f, 2.0, 2.0));
        this.field_70714_bg.func_75776_a(5, new PandaAvoidGoal(this, EntityMob.class, 4.0f, 2.0, 2.0));
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new PandaEatGoal(this));
        this.field_70714_bg.func_75776_a(7, (EntityAIBase)new PandaLieGoal(this));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new PandaSneezeGoal(this));
        this.field_70714_bg.func_75776_a(9, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityPlayer.class, 6.0f));
        this.field_70714_bg.func_75776_a(10, (EntityAIBase)new EntityAIWander((EntityCreature)this, 1.0));
        this.field_70714_bg.func_75776_a(11, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.field_70714_bg.func_75776_a(12, (EntityAIBase)new PandaRollGoal(this));
        this.field_70714_bg.func_75776_a(13, (EntityAIBase)new EntityAIFollowParent((EntityAnimal)this, 1.25));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new PandaHurtByTargetGoal(this));
    }

    public IEntityLivingData func_180482_a(DifficultyInstance difficulty, @Nullable IEntityLivingData livingData) {
        IEntityLivingData result = super.func_180482_a(difficulty, livingData);
        this.setMainGene(Gene.random(this.field_70146_Z));
        this.setHiddenGene(Gene.random(this.field_70146_Z));
        this.updateGeneAttributes();
        return result;
    }

    public void func_70636_d() {
        this.previousSitAmount = this.sitAmount;
        this.previousOnBackAmount = this.onBackAmount;
        this.previousRollAmount = this.rollAmount;
        super.func_70636_d();
        if (this.isRolling()) {
            this.updateRoll();
        } else {
            this.rollTicks = 0;
        }
        if (this.isSitting()) {
            this.field_70125_A = 0.0f;
        }
        if (!this.field_70170_p.field_72995_K) {
            int unhappy;
            if (this.isWorried()) {
                if (this.field_70170_p.func_72911_I() && !this.func_70090_H()) {
                    this.sit(true);
                    this.setEating(false);
                } else if (!this.isEating()) {
                    this.sit(false);
                }
            }
            if (this.func_70638_az() == null) {
                this.gotBamboo = false;
                this.didBite = false;
            }
            if ((unhappy = this.getUnhappyTicks()) > 0) {
                this.setUnhappyTicks(unhappy - 1);
                if (unhappy == 29 || unhappy == 14) {
                    this.playPandaSound(FFDSounds.PANDA_CANT_BREED);
                }
            }
            if (this.isSneezing()) {
                int ticks = this.getSneezeTicks() + 1;
                this.setSneezeTicks(ticks);
                if (ticks == 1) {
                    this.playPandaSound(FFDSounds.PANDA_PRE_SNEEZE);
                } else if (ticks > 20) {
                    this.setPandaFlag(2, false);
                    this.setSneezeTicks(0);
                    this.finishSneeze();
                }
            }
            this.updateEating();
        } else if (this.isEating() && this.getEatTicks() % 5 == 0) {
            this.spawnEatingParticles();
        }
        this.sitAmount = EntityPanda.approach(this.sitAmount, this.isSitting() ? 1.0f : 0.0f, this.isSitting() ? 0.15f : 0.19f);
        this.onBackAmount = EntityPanda.approach(this.onBackAmount, this.isOnBack() ? 1.0f : 0.0f, this.isOnBack() ? 0.15f : 0.19f);
        this.rollAmount = EntityPanda.approach(this.rollAmount, this.isRolling() ? 1.0f : 0.0f, this.isRolling() ? 0.15f : 0.19f);
    }

    private void updateEating() {
        ItemStack held = this.func_184614_ca();
        if (!this.isEating() && this.isSitting() && !this.isScared() && !held.func_190926_b() && this.field_70146_Z.nextInt(80) == 1) {
            this.setEating(true);
        } else if (held.func_190926_b() || !this.isSitting()) {
            this.setEating(false);
        }
        if (!this.isEating()) {
            return;
        }
        int ticks = this.getEatTicks() + 1;
        this.setEatTicks(ticks);
        if (ticks % 5 == 0) {
            this.playPandaSound(FFDSounds.PANDA_EAT);
            if (this.field_70170_p.field_72995_K) {
                this.spawnEatingParticles();
            }
        }
        if (ticks > 80 && !this.field_70170_p.field_72995_K && this.field_70146_Z.nextInt(20) == 1) {
            if (ticks > 100 && this.isGroundFood(held)) {
                this.func_184201_a(EntityEquipmentSlot.MAINHAND, ItemStack.field_190927_a);
                this.sit(false);
            }
            this.setEating(false);
            this.setEatTicks(0);
        }
    }

    private void updateRoll() {
        ++this.rollTicks;
        if (this.rollTicks > 32) {
            this.setPandaFlag(4, false);
            return;
        }
        if (!this.field_70170_p.field_72995_K) {
            if (this.rollTicks == 1) {
                float yaw = this.field_70177_z * ((float)Math.PI / 180);
                double speed = this.func_70631_g_() ? 0.1 : 0.2;
                this.rollMotionX = (double)(-MathHelper.func_76126_a((float)yaw)) * speed;
                this.rollMotionZ = (double)MathHelper.func_76134_b((float)yaw) * speed;
                this.field_70159_w += this.rollMotionX;
                this.field_70179_y += this.rollMotionZ;
                this.field_70181_x = 0.27;
            } else if (this.rollTicks == 7 || this.rollTicks == 15 || this.rollTicks == 23) {
                this.rollMotionX = 0.0;
                this.rollMotionZ = 0.0;
                this.field_70159_w = 0.0;
                this.field_70179_y = 0.0;
                if (this.field_70122_E) {
                    this.field_70181_x = 0.27;
                }
            } else {
                this.field_70159_w = this.rollMotionX;
                this.field_70179_y = this.rollMotionZ;
            }
            this.field_70133_I = true;
        }
    }

    private void finishSneeze() {
        if (!this.field_70170_p.field_72995_K) {
            this.field_70170_p.func_72960_a((Entity)this, (byte)20);
            this.playPandaSound(FFDSounds.PANDA_SNEEZE);
            AxisAlignedBB area = this.func_174813_aQ().func_186662_g(10.0);
            for (EntityPanda panda : this.field_70170_p.func_72872_a(EntityPanda.class, area)) {
                if (panda.func_70631_g_() || !panda.field_70122_E || panda.func_70090_H() || !panda.canPerformAction()) continue;
                panda.field_70767_i.func_75660_a();
            }
            WorldServer server = (WorldServer)this.field_70170_p;
            LootContext context = new LootContext.Builder(server).func_186472_a((Entity)this).func_186471_a();
            for (ItemStack gift : server.func_184146_ak().func_186521_a(FFDEntityLootTables.PANDA_SNEEZE).func_186462_a(this.field_70146_Z, context)) {
                this.func_70099_a(gift, 0.0f);
            }
        }
    }

    public void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74774_a("MainGene", ((Byte)this.field_70180_af.func_187225_a(MAIN_GENE)).byteValue());
        compound.func_74774_a("HiddenGene", ((Byte)this.field_70180_af.func_187225_a(HIDDEN_GENE)).byteValue());
    }

    public void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.field_70180_af.func_187227_b(MAIN_GENE, (Object)EntityPanda.normalizeGene(compound.func_74771_c("MainGene")));
        this.field_70180_af.func_187227_b(HIDDEN_GENE, (Object)EntityPanda.normalizeGene(compound.func_74771_c("HiddenGene")));
        this.updateGeneAttributes();
    }

    @Nullable
    public EntityPanda createChild(EntityAgeable mate) {
        if (!(mate instanceof EntityPanda)) {
            return null;
        }
        EntityPanda other = (EntityPanda)mate;
        EntityPanda child = new EntityPanda(this.field_70170_p);
        if (this.field_70146_Z.nextBoolean()) {
            child.setMainGene(EntityPanda.randomGene(this));
            child.setHiddenGene(EntityPanda.randomGene(other));
        } else {
            child.setMainGene(EntityPanda.randomGene(other));
            child.setHiddenGene(EntityPanda.randomGene(this));
        }
        if (this.field_70146_Z.nextInt(32) == 0) {
            child.setMainGene(Gene.random(this.field_70146_Z));
        }
        if (this.field_70146_Z.nextInt(32) == 0) {
            child.setHiddenGene(Gene.random(this.field_70146_Z));
        }
        child.updateGeneAttributes();
        return child;
    }

    public boolean func_70877_b(ItemStack stack) {
        return this.isBambooStack(stack);
    }

    public boolean isPandaFood(ItemStack stack) {
        return this.isBambooStack(stack);
    }

    private boolean isBambooStack(ItemStack stack) {
        ItemStack bamboo = FFDItems.effectiveStack(FFDItems.BAMBOO);
        return !stack.func_190926_b() && !bamboo.func_190926_b() && ItemStack.func_179545_c((ItemStack)stack, (ItemStack)bamboo);
    }

    private boolean isGroundFood(ItemStack stack) {
        return this.isBambooStack(stack) || !stack.func_190926_b() && stack.func_77973_b() == Items.field_151105_aU;
    }

    private void spawnEatingParticles() {
        ItemStack held = this.func_184614_ca();
        if (held.func_190926_b()) {
            return;
        }
        for (int i = 0; i < 6; ++i) {
            Vec3d velocity = new Vec3d(((double)this.field_70146_Z.nextFloat() - 0.5) * 0.1, (double)this.field_70146_Z.nextFloat() * 0.1 + 0.1, ((double)this.field_70146_Z.nextFloat() - 0.5) * 0.1).func_178789_a(-this.field_70125_A * ((float)Math.PI / 180)).func_178785_b(-this.field_70177_z * ((float)Math.PI / 180));
            Vec3d position = new Vec3d(((double)this.field_70146_Z.nextFloat() - 0.5) * 0.8, (double)(-this.field_70146_Z.nextFloat()) * 0.6 - 0.3, 1.0 + ((double)this.field_70146_Z.nextFloat() - 0.5) * 0.4).func_178785_b(-this.field_70761_aq * ((float)Math.PI / 180)).func_72441_c(this.field_70165_t, this.field_70163_u + (double)this.func_70047_e() + 1.0, this.field_70161_v);
            this.field_70170_p.func_175688_a(EnumParticleTypes.ITEM_CRACK, position.field_72450_a, position.field_72448_b, position.field_72449_c, velocity.field_72450_a, velocity.field_72448_b + 0.05, velocity.field_72449_c, new int[]{Item.func_150891_b((Item)held.func_77973_b()), held.func_77960_j()});
        }
    }

    public boolean func_184645_a(EntityPlayer player, EnumHand hand) {
        ItemStack held = player.func_184586_b(hand);
        if (this.isScared()) {
            return true;
        }
        if (this.isOnBack()) {
            this.setPandaFlag(16, false);
            return true;
        }
        if (!this.isPandaFood(held)) {
            return super.func_184645_a(player, hand);
        }
        if (this.func_70631_g_()) {
            if (!this.field_70170_p.field_72995_K) {
                int growth = Math.max(1, (int)((float)(-this.func_70874_b()) * 0.1f));
                this.func_70873_a(Math.min(0, this.func_70874_b() + growth));
                this.consume(player, hand, held);
            }
            return true;
        }
        if (this.isBambooStack(held) && !this.func_70880_s()) {
            if (this.func_70638_az() != null && !this.field_70170_p.field_72995_K) {
                this.gotBamboo = true;
            }
            return super.func_184645_a(player, hand);
        }
        if (this.isSitting() || this.func_70090_H() || this.field_70170_p.field_72995_K) {
            return true;
        }
        this.tryToSit();
        this.setEating(true);
        ItemStack current = this.func_184614_ca();
        if (!current.func_190926_b() && !player.field_71075_bZ.field_75098_d) {
            this.func_70099_a(current, 0.0f);
        }
        this.func_184201_a(EntityEquipmentSlot.MAINHAND, new ItemStack(held.func_77973_b(), 1));
        this.consume(player, hand, held);
        return true;
    }

    private void consume(EntityPlayer player, EnumHand hand, ItemStack stack) {
        if (!player.field_71075_bZ.field_75098_d) {
            stack.func_190918_g(1);
        }
    }

    private void tryToSit() {
        if (!this.func_70090_H()) {
            this.func_191989_p(0.0f);
            this.func_70661_as().func_75499_g();
            this.sit(true);
        }
    }

    public Gene getMainGene() {
        return Gene.byId(((Byte)this.field_70180_af.func_187225_a(EntityPanda.MAIN_GENE)).byteValue());
    }

    public void setMainGene(Gene gene) {
        this.field_70180_af.func_187227_b(MAIN_GENE, (Object)((byte)gene.id));
        this.updateGeneAttributes();
    }

    public Gene getHiddenGene() {
        return Gene.byId(((Byte)this.field_70180_af.func_187225_a(EntityPanda.HIDDEN_GENE)).byteValue());
    }

    public void setHiddenGene(Gene gene) {
        this.field_70180_af.func_187227_b(HIDDEN_GENE, (Object)((byte)gene.id));
        this.updateGeneAttributes();
    }

    public Gene getVariant() {
        Gene main = this.getMainGene();
        return main.recessive && main != this.getHiddenGene() ? Gene.NORMAL : main;
    }

    public String getVariantTextureName() {
        switch (this.getVariant()) {
            case LAZY: {
                return "lazy";
            }
            case WORRIED: {
                return "worried";
            }
            case PLAYFUL: {
                return "playful";
            }
            case BROWN: {
                return "brown";
            }
            case WEAK: {
                return "weak";
            }
            case AGGRESSIVE: {
                return "aggressive";
            }
        }
        return "";
    }

    public boolean isLazy() {
        return this.getVariant() == Gene.LAZY;
    }

    public boolean isWorried() {
        return this.getVariant() == Gene.WORRIED;
    }

    public boolean isPlayful() {
        return this.getVariant() == Gene.PLAYFUL;
    }

    public boolean isBrown() {
        return this.getVariant() == Gene.BROWN;
    }

    public boolean isWeak() {
        return this.getVariant() == Gene.WEAK;
    }

    public boolean isRolling() {
        return this.hasPandaFlag(4);
    }

    public boolean isAggressive() {
        return this.getVariant() == Gene.AGGRESSIVE;
    }

    public boolean isScared() {
        return this.isWorried() && this.field_70170_p.func_72911_I();
    }

    public boolean isSneezing() {
        return this.hasPandaFlag(2);
    }

    public boolean isSitting() {
        return this.hasPandaFlag(8);
    }

    public boolean isOnBack() {
        return this.hasPandaFlag(16);
    }

    public boolean isEating() {
        return (Integer)this.field_70180_af.func_187225_a(EAT_TICKS) > 0;
    }

    public int getUnhappyTicks() {
        return (Integer)this.field_70180_af.func_187225_a(UNHAPPY_TICKS);
    }

    public int getSneezeTicks() {
        return (Integer)this.field_70180_af.func_187225_a(SNEEZE_TICKS);
    }

    public int getEatTicks() {
        return (Integer)this.field_70180_af.func_187225_a(EAT_TICKS);
    }

    public void setEatTicks(int value) {
        this.field_70180_af.func_187227_b(EAT_TICKS, (Object)value);
    }

    public void sit(boolean value) {
        this.setPandaFlag(8, value);
    }

    public void setEating(boolean value) {
        this.field_70180_af.func_187227_b(EAT_TICKS, (Object)(value ? 1 : 0));
    }

    public void setUnhappyTicks(int value) {
        this.field_70180_af.func_187227_b(UNHAPPY_TICKS, (Object)value);
    }

    public void setSneezeTicks(int value) {
        this.field_70180_af.func_187227_b(SNEEZE_TICKS, (Object)value);
    }

    public boolean canPerformAction() {
        return !this.isOnBack() && !this.isScared() && !this.isEating() && !this.hasPandaFlag(4) && !this.isSitting();
    }

    public void roll(boolean value) {
        this.setPandaFlag(4, value);
    }

    public float getSitAmount(float partialTicks) {
        return this.previousSitAmount + (this.sitAmount - this.previousSitAmount) * partialTicks;
    }

    public float getOnBackAmount(float partialTicks) {
        return this.previousOnBackAmount + (this.onBackAmount - this.previousOnBackAmount) * partialTicks;
    }

    public float getRollAmount(float partialTicks) {
        return this.previousRollAmount + (this.rollAmount - this.previousRollAmount) * partialTicks;
    }

    public int getRollTicks() {
        return this.rollTicks;
    }

    public boolean func_184652_a(EntityPlayer player) {
        return false;
    }

    public boolean func_70652_k(Entity target) {
        boolean hit = super.func_70652_k(target);
        if (hit) {
            if (!this.isAggressive()) {
                this.didBite = true;
            }
            this.playPandaSound(FFDSounds.PANDA_BITE);
        }
        return hit;
    }

    public boolean func_70097_a(DamageSource source, float amount) {
        this.sit(false);
        return super.func_70097_a(source, amount);
    }

    public void func_70103_a(byte id) {
        if (id == 20) {
            this.field_70170_p.func_175688_a(EnumParticleTypes.CLOUD, this.field_70165_t - (double)(MathHelper.func_76126_a((float)(this.field_70761_aq * ((float)Math.PI / 180))) * (this.field_70130_N + 1.0f) * 0.5f), this.func_174824_e((float)1.0f).field_72448_b - 0.1, this.field_70161_v + (double)(MathHelper.func_76134_b((float)(this.field_70761_aq * ((float)Math.PI / 180))) * (this.field_70130_N + 1.0f) * 0.5f), this.field_70159_w, 0.0, this.field_70179_y, new int[0]);
        } else {
            super.func_70103_a(id);
        }
    }

    @Nullable
    protected SoundEvent func_184639_G() {
        return this.isAggressive() ? FFDSounds.PANDA_AGGRESSIVE_AMBIENT : (this.isWorried() ? FFDSounds.PANDA_WORRIED_AMBIENT : FFDSounds.PANDA_AMBIENT);
    }

    @Nullable
    protected SoundEvent func_184601_bQ(DamageSource source) {
        return FFDSounds.PANDA_HURT;
    }

    @Nullable
    protected SoundEvent func_184615_bR() {
        return FFDSounds.PANDA_DEATH;
    }

    protected void func_180429_a(BlockPos pos, Block block) {
        this.func_184185_a(FFDSounds.PANDA_STEP, 0.15f, 1.0f);
    }

    private void playPandaSound(SoundEvent sound) {
        this.func_184185_a(sound, 1.0f, 0.9f + this.field_70146_Z.nextFloat() * 0.2f);
    }

    private boolean hasPandaFlag(int flag) {
        return ((Byte)this.field_70180_af.func_187225_a(FLAGS) & flag) != 0;
    }

    private void setPandaFlag(int flag, boolean value) {
        byte current = (Byte)this.field_70180_af.func_187225_a(FLAGS);
        this.field_70180_af.func_187227_b(FLAGS, (Object)((byte)(value ? current | flag : current & ~flag)));
    }

    private void updateGeneAttributes() {
        if (this.func_110148_a(SharedMonsterAttributes.field_111267_a) == null) {
            return;
        }
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(this.isWeak() ? 10.0 : 20.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(this.isLazy() ? 0.07 : 0.15);
    }

    private static byte normalizeGene(byte gene) {
        return gene >= 0 && gene < Gene.values().length ? gene : (byte)0;
    }

    private static Gene randomGene(EntityPanda panda) {
        return panda.field_70146_Z.nextBoolean() ? panda.getMainGene() : panda.getHiddenGene();
    }

    private static float approach(float value, float target, float step) {
        return value < target ? Math.min(target, value + step) : Math.max(target, value - step);
    }

    private boolean hasBambooNearby() {
        Block bamboo = FFDItems.effectiveBlock(FFDBlocks.BAMBOO);
        if (bamboo == null) {
            return false;
        }
        BlockPos origin = this.func_180425_c();
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (int y = 0; y < 3; ++y) {
            for (int x = -7; x <= 7; ++x) {
                for (int z = -7; z <= 7; ++z) {
                    cursor.func_181079_c(origin.func_177958_n() + x, origin.func_177956_o() + y, origin.func_177952_p() + z);
                    if (this.field_70170_p.func_180495_p((BlockPos)cursor).func_177230_c() != bamboo) continue;
                    return true;
                }
            }
        }
        return false;
    }

    private static class PandaHurtByTargetGoal
    extends EntityAIHurtByTarget {
        private final EntityPanda panda;

        private PandaHurtByTargetGoal(EntityPanda panda) {
            super((EntityCreature)panda, true, new Class[0]);
            this.panda = panda;
        }

        public boolean func_75253_b() {
            if (this.panda.gotBamboo || this.panda.didBite) {
                this.panda.func_70624_b(null);
                return false;
            }
            return super.func_75253_b();
        }
    }

    private static class PandaSneezeGoal
    extends EntityAIBase {
        private final EntityPanda panda;

        private PandaSneezeGoal(EntityPanda panda) {
            this.panda = panda;
        }

        public boolean func_75250_a() {
            if (!this.panda.func_70631_g_() || !this.panda.canPerformAction()) {
                return false;
            }
            return this.panda.field_70146_Z.nextInt(this.panda.isWeak() ? 500 : 6000) == 1;
        }

        public boolean func_75253_b() {
            return false;
        }

        public void func_75249_e() {
            this.panda.setPandaFlag(2, true);
        }
    }

    private static class PandaLieGoal
    extends EntityAIBase {
        private final EntityPanda panda;
        private int cooldown;

        private PandaLieGoal(EntityPanda panda) {
            this.panda = panda;
        }

        public boolean func_75250_a() {
            return this.panda.field_70173_aa >= this.cooldown && this.panda.isLazy() && this.panda.canPerformAction() && this.panda.field_70146_Z.nextInt(400) == 1;
        }

        public boolean func_75253_b() {
            return !this.panda.func_70090_H() && this.panda.field_70146_Z.nextInt(2000) != 1;
        }

        public void func_75249_e() {
            this.panda.setPandaFlag(16, true);
        }

        public void func_75251_c() {
            this.panda.setPandaFlag(16, false);
            this.cooldown = this.panda.field_70173_aa + 200;
        }
    }

    private static class PandaRollGoal
    extends EntityAIBase {
        private final EntityPanda panda;

        private PandaRollGoal(EntityPanda panda) {
            this.panda = panda;
            this.func_75248_a(7);
        }

        public boolean func_75250_a() {
            int zStep;
            if (!this.panda.func_70631_g_() && !this.panda.isPlayful() || !this.panda.field_70122_E || !this.panda.canPerformAction()) {
                return false;
            }
            float angle = this.panda.field_70177_z * ((float)Math.PI / 180);
            int xStep = Math.abs(MathHelper.func_76126_a((float)angle)) > 0.5f ? (int)Math.signum(-MathHelper.func_76126_a((float)angle)) : 0;
            int n = zStep = Math.abs(MathHelper.func_76134_b((float)angle)) > 0.5f ? (int)Math.signum(MathHelper.func_76134_b((float)angle)) : 0;
            if (this.panda.field_70170_p.func_175623_d(this.panda.func_180425_c().func_177982_a(xStep, -1, zStep))) {
                return true;
            }
            return this.panda.field_70146_Z.nextInt(this.panda.isPlayful() ? 60 : 500) == 1;
        }

        public boolean func_75253_b() {
            return false;
        }

        public void func_75249_e() {
            this.panda.roll(true);
        }

        public boolean func_75252_g() {
            return false;
        }
    }

    private static class PandaEatGoal
    extends EntityAIBase {
        private final EntityPanda panda;
        private EntityItem target;
        private int cooldown;

        private PandaEatGoal(EntityPanda panda) {
            this.panda = panda;
            this.func_75248_a(1);
        }

        public boolean func_75250_a() {
            if (!this.panda.canPerformAction() || this.panda.func_70631_g_() || this.panda.field_70173_aa < this.cooldown) {
                return false;
            }
            if (!this.panda.func_184614_ca().func_190926_b()) {
                return this.panda.isGroundFood(this.panda.func_184614_ca());
            }
            List items = this.panda.field_70170_p.func_175647_a(EntityItem.class, this.panda.func_174813_aQ().func_186662_g(8.0), item -> this.panda.isGroundFood(item.func_92059_d()) && !item.func_174874_s());
            this.target = items.isEmpty() ? null : (EntityItem)items.get(0);
            return this.target != null;
        }

        public boolean func_75253_b() {
            if (this.panda.func_70090_H() || this.panda.isScared()) {
                return false;
            }
            return this.panda.func_184614_ca().func_190926_b() ? this.target != null && this.target.func_70089_S() && this.panda.isGroundFood(this.target.func_92059_d()) : this.panda.isGroundFood(this.panda.func_184614_ca());
        }

        public void func_75249_e() {
            if (this.panda.func_184614_ca().func_190926_b() && this.target != null) {
                this.panda.func_70661_as().func_75497_a((Entity)this.target, 1.2);
            } else {
                this.panda.tryToSit();
                this.panda.setEating(true);
            }
        }

        public void func_75246_d() {
            if (this.panda.func_184614_ca().func_190926_b() && this.target != null && this.target.func_70089_S()) {
                ItemStack pickedUp;
                if (this.panda.func_70068_e((Entity)this.target) < 1.0 && !(pickedUp = this.target.func_92059_d().func_77946_l()).func_190926_b() && this.panda.isGroundFood(pickedUp)) {
                    this.panda.func_71001_a((Entity)this.target, pickedUp.func_190916_E());
                    this.panda.func_184201_a(EntityEquipmentSlot.MAINHAND, pickedUp);
                    this.target.func_70106_y();
                    this.panda.tryToSit();
                    this.panda.setEating(true);
                }
            } else if (!this.panda.func_184614_ca().func_190926_b() && !this.panda.isSitting()) {
                this.panda.tryToSit();
                this.panda.setEating(true);
            }
        }

        public void func_75251_c() {
            ItemStack stack = this.panda.func_184614_ca();
            if (!stack.func_190926_b()) {
                this.panda.func_70099_a(stack, 0.0f);
                this.panda.func_184201_a(EntityEquipmentSlot.MAINHAND, ItemStack.field_190927_a);
                this.cooldown = this.panda.field_70173_aa + (this.panda.isLazy() ? 200 + this.panda.field_70146_Z.nextInt(1000) : 200 + this.panda.field_70146_Z.nextInt(3000));
            }
            this.panda.setEating(false);
            this.panda.sit(false);
            this.target = null;
        }
    }

    private static class PandaAvoidGoal<T extends EntityLivingBase>
    extends EntityAIAvoidEntity<T> {
        private final EntityPanda panda;

        private PandaAvoidGoal(EntityPanda panda, Class<T> target, float distance, double farSpeed, double nearSpeed) {
            super((EntityCreature)panda, target, distance, farSpeed, nearSpeed);
            this.panda = panda;
        }

        public boolean func_75250_a() {
            return this.panda.isWorried() && this.panda.canPerformAction() && super.func_75250_a();
        }
    }

    private static class PandaAttackGoal
    extends EntityAIAttackMelee {
        private final EntityPanda panda;

        private PandaAttackGoal(EntityPanda panda, double speed, boolean longMemory) {
            super((EntityCreature)panda, speed, longMemory);
            this.panda = panda;
        }

        public boolean func_75250_a() {
            return this.panda.canPerformAction() && super.func_75250_a();
        }
    }

    private static class PandaPanicGoal
    extends EntityAIPanic {
        private final EntityPanda panda;

        private PandaPanicGoal(EntityPanda panda, double speed) {
            super((EntityCreature)panda, speed);
            this.panda = panda;
        }

        public boolean func_75253_b() {
            if (this.panda.isSitting()) {
                this.panda.func_70661_as().func_75499_g();
                return false;
            }
            return super.func_75253_b();
        }
    }

    private static class PandaMateGoal
    extends EntityAIMate {
        private final EntityPanda panda;
        private int nextUnhappyTick;

        private PandaMateGoal(EntityPanda panda) {
            super((EntityAnimal)panda, 1.0);
            this.panda = panda;
        }

        public boolean func_75250_a() {
            if (super.func_75250_a() && this.panda.getUnhappyTicks() == 0) {
                if (this.panda.hasBambooNearby()) {
                    return true;
                }
                if (this.panda.field_70173_aa >= this.nextUnhappyTick) {
                    this.panda.setUnhappyTicks(32);
                    this.nextUnhappyTick = this.panda.field_70173_aa + 600;
                }
            }
            return false;
        }
    }

    private static enum Gene {
        NORMAL(0, false),
        LAZY(1, false),
        WORRIED(2, false),
        PLAYFUL(3, false),
        BROWN(4, true),
        WEAK(5, true),
        AGGRESSIVE(6, false);

        private final int id;
        private final boolean recessive;

        private Gene(int id, boolean recessive) {
            this.id = id;
            this.recessive = recessive;
        }

        private static Gene byId(int id) {
            return id >= 0 && id < Gene.values().length ? Gene.values()[id] : NORMAL;
        }

        private static Gene random(Random random) {
            int roll = random.nextInt(16);
            if (roll == 0) {
                return LAZY;
            }
            if (roll == 1) {
                return WORRIED;
            }
            if (roll == 2) {
                return PLAYFUL;
            }
            if (roll == 4) {
                return AGGRESSIVE;
            }
            if (roll >= 5 && roll < 9) {
                return WEAK;
            }
            if (roll == 9 || roll == 10) {
                return BROWN;
            }
            return NORMAL;
        }
    }
}

