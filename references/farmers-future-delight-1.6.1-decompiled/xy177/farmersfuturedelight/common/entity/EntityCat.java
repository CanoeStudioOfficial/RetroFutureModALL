/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityAgeable
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.IEntityLivingData
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAITasks$EntityAITaskEntry
 *  net.minecraft.entity.ai.EntityAITempt
 *  net.minecraft.entity.passive.EntityAnimal
 *  net.minecraft.entity.passive.EntityOcelot
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Biomes
 *  net.minecraft.init.Items
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.inventory.Container
 *  net.minecraft.inventory.InventoryCrafting
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.CraftingManager
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.world.DifficultyInstance
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.event.ForgeEventFactory
 */
package xy177.farmersfuturedelight.common.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAITasks;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Biomes;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.ForgeEventFactory;
import xy177.farmersfuturedelight.common.FFDEntityLootTables;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.entity.ai.EntityAICatRelaxOnOwner;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class EntityCat
extends EntityOcelot {
    private static final DataParameter<Integer> COLLAR_COLOR = EntityDataManager.func_187226_a(EntityCat.class, (DataSerializer)DataSerializers.field_187192_b);
    private static final DataParameter<Boolean> LYING_WITH_OWNER = EntityDataManager.func_187226_a(EntityCat.class, (DataSerializer)DataSerializers.field_187198_h);
    private static final DataParameter<Boolean> RELAX_STATE_ONE = EntityDataManager.func_187226_a(EntityCat.class, (DataSerializer)DataSerializers.field_187198_h);
    private static final DataParameter<Boolean> ROYAL_SOUND = EntityDataManager.func_187226_a(EntityCat.class, (DataSerializer)DataSerializers.field_187198_h);
    private static final String[] COMMON_VARIANTS = new String[]{"tabby", "black", "red", "siamese", "british_shorthair", "calico", "persian", "ragdoll", "white", "jellie"};
    private float lieDownAmount;
    private float previousLieDownAmount;
    private float lieDownTailAmount;
    private float previousLieDownTailAmount;
    private float relaxStateOneAmount;
    private float previousRelaxStateOneAmount;

    public EntityCat(World world) {
        super(world);
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new EntityAICatRelaxOnOwner(this));
        if (!world.field_72995_K) {
            this.field_70180_af.func_187227_b(ROYAL_SOUND, (Object)this.field_70146_Z.nextBoolean());
        }
    }

    protected ResourceLocation func_184647_J() {
        return FFDEntityLootTables.CAT;
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(COLLAR_COLOR, (Object)EnumDyeColor.RED.func_176767_b());
        this.field_70180_af.func_187214_a(LYING_WITH_OWNER, (Object)false);
        this.field_70180_af.func_187214_a(RELAX_STATE_ONE, (Object)false);
        this.field_70180_af.func_187214_a(ROYAL_SOUND, (Object)false);
    }

    public IEntityLivingData func_180482_a(DifficultyInstance difficulty, IEntityLivingData livingData) {
        IEntityLivingData result = super.func_180482_a(difficulty, livingData);
        if (this.isWitchHutPosition()) {
            this.func_70912_b(COMMON_VARIANTS.length);
        } else {
            int variantCount = COMMON_VARIANTS.length + (this.field_70170_p.func_130001_d() >= 0.9f ? 1 : 0);
            this.func_70912_b(this.field_70146_Z.nextInt(variantCount));
        }
        return result;
    }

    public void func_70912_b(int variant) {
        super.func_70912_b(Math.max(0, Math.min(COMMON_VARIANTS.length, variant)));
    }

    public String getVariantName() {
        int variant = this.func_70913_u();
        return variant == COMMON_VARIANTS.length ? "all_black" : COMMON_VARIANTS[Math.max(0, Math.min(COMMON_VARIANTS.length - 1, variant))];
    }

    public EnumDyeColor getCollarColor() {
        return EnumDyeColor.func_176766_a((int)((Integer)this.field_70180_af.func_187225_a(COLLAR_COLOR)));
    }

    public void setCollarColor(EnumDyeColor color) {
        this.field_70180_af.func_187227_b(COLLAR_COLOR, (Object)color.func_176767_b());
    }

    public boolean isLyingWithOwner() {
        return (Boolean)this.field_70180_af.func_187225_a(LYING_WITH_OWNER);
    }

    public void setLyingWithOwner(boolean lying) {
        this.field_70180_af.func_187227_b(LYING_WITH_OWNER, (Object)lying);
    }

    public boolean isRelaxStateOne() {
        return (Boolean)this.field_70180_af.func_187225_a(RELAX_STATE_ONE);
    }

    public void setRelaxStateOne(boolean relaxing) {
        this.field_70180_af.func_187227_b(RELAX_STATE_ONE, (Object)relaxing);
    }

    public float getLieDownAmount(float partialTicks) {
        return this.previousLieDownAmount + (this.lieDownAmount - this.previousLieDownAmount) * partialTicks;
    }

    public float getLieDownTailAmount(float partialTicks) {
        return this.previousLieDownTailAmount + (this.lieDownTailAmount - this.previousLieDownTailAmount) * partialTicks;
    }

    public float getRelaxStateOneAmount(float partialTicks) {
        return this.previousRelaxStateOneAmount + (this.relaxStateOneAmount - this.previousRelaxStateOneAmount) * partialTicks;
    }

    public void func_70071_h_() {
        super.func_70071_h_();
        if (!this.field_70170_p.field_72995_K) {
            if (!this.func_70909_n() && this.field_70173_aa % 100 == 0) {
                for (EntityAITasks.EntityAITaskEntry task : this.field_70714_bg.field_75782_a) {
                    if (!(task.field_75733_a instanceof EntityAITempt) || !((EntityAITempt)task.field_75733_a).func_75277_f()) continue;
                    this.func_184185_a(this.catSound(FFDSounds.CAT_BEG_FOR_FOOD, FFDSounds.BABY_CAT_BEG_FOR_FOOD), 1.0f, 1.0f);
                    break;
                }
            }
            if ((this.isLyingWithOwner() || this.isRelaxStateOne()) && this.field_70173_aa % 5 == 0) {
                this.func_184185_a(this.catSound(FFDSounds.CAT_PURR, FFDSounds.BABY_CAT_PURR), 0.6f + 0.4f * (this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()), 1.0f);
            }
        }
        this.previousLieDownAmount = this.lieDownAmount;
        this.previousLieDownTailAmount = this.lieDownTailAmount;
        this.previousRelaxStateOneAmount = this.relaxStateOneAmount;
        this.lieDownAmount = EntityCat.approach(this.lieDownAmount, this.isLyingWithOwner() ? 1.0f : 0.0f, this.isLyingWithOwner() ? 0.15f : 0.22f);
        this.lieDownTailAmount = EntityCat.approach(this.lieDownTailAmount, this.isLyingWithOwner() ? 1.0f : 0.0f, this.isLyingWithOwner() ? 0.08f : 0.13f);
        this.relaxStateOneAmount = EntityCat.approach(this.relaxStateOneAmount, this.isRelaxStateOne() ? 1.0f : 0.0f, this.isRelaxStateOne() ? 0.1f : 0.13f);
    }

    public boolean func_70906_o() {
        return super.func_70906_o();
    }

    private SoundEvent catSound(SoundEvent adult, SoundEvent baby) {
        return this.func_70631_g_() ? baby : ((Boolean)this.field_70180_af.func_187225_a(ROYAL_SOUND) != false ? FFDSounds.royalCatSound(adult) : adult);
    }

    protected SoundEvent func_184639_G() {
        if (!this.func_70909_n()) {
            return this.catSound(FFDSounds.CAT_STRAY_AMBIENT, FFDSounds.BABY_CAT_STRAY_AMBIENT);
        }
        if (this.func_70880_s()) {
            return this.catSound(FFDSounds.CAT_PURR, FFDSounds.BABY_CAT_PURR);
        }
        return this.field_70146_Z.nextInt(4) == 0 ? this.catSound(FFDSounds.CAT_PURREOW, FFDSounds.BABY_CAT_PURREOW) : this.catSound(FFDSounds.CAT_AMBIENT, FFDSounds.BABY_CAT_AMBIENT);
    }

    protected SoundEvent func_184601_bQ(DamageSource source) {
        return this.catSound(FFDSounds.CAT_HURT, FFDSounds.BABY_CAT_HURT);
    }

    protected SoundEvent func_184615_bR() {
        return this.catSound(FFDSounds.CAT_DEATH, FFDSounds.BABY_CAT_DEATH);
    }

    protected float func_70599_aP() {
        return 1.0f;
    }

    public int func_70627_aG() {
        return 120;
    }

    public void func_184185_a(SoundEvent sound, float volume, float pitch) {
        if (sound == SoundEvents.field_189106_R) {
            sound = this.catSound(FFDSounds.CAT_HISS, FFDSounds.BABY_CAT_HISS);
        }
        super.func_184185_a(sound, volume, pitch);
    }

    private void playEatingSound() {
        this.func_184185_a(this.catSound(FFDSounds.CAT_EAT, FFDSounds.BABY_CAT_EAT), 1.0f, 1.0f);
    }

    public boolean func_184645_a(EntityPlayer player, EnumHand hand) {
        EnumDyeColor color;
        ItemStack held = player.func_184586_b(hand);
        if (!this.func_70909_n() && this.func_70877_b(held)) {
            if (!this.field_70170_p.field_72995_K) {
                boolean tamed;
                this.playEatingSound();
                if (!player.field_71075_bZ.field_75098_d) {
                    held.func_190918_g(1);
                }
                boolean bl = tamed = this.field_70146_Z.nextInt(3) == 0 && !ForgeEventFactory.onAnimalTame((EntityAnimal)this, (EntityPlayer)player);
                if (tamed) {
                    this.func_193101_c(player);
                    this.field_70911_d.func_75270_a(true);
                    this.func_70661_as().func_75499_g();
                    if (player instanceof EntityPlayerMP) {
                        FFDAdvancements.tamedCat((EntityPlayerMP)player, this.getVariantName());
                    }
                }
                this.field_70170_p.func_72960_a((Entity)this, (byte)(tamed ? 7 : 6));
                this.func_110163_bv();
            }
            return true;
        }
        if (this.func_70909_n() && this.func_152114_e((EntityLivingBase)player) && this.func_70877_b(held) && this.func_110143_aJ() < this.func_110138_aP()) {
            if (!this.field_70170_p.field_72995_K) {
                this.playEatingSound();
                this.func_70691_i(2.0f);
                if (!player.field_71075_bZ.field_75098_d) {
                    held.func_190918_g(1);
                }
            }
            return true;
        }
        if (this.func_70909_n() && this.func_152114_e((EntityLivingBase)player) && held.func_77973_b() == Items.field_151100_aR && (color = EnumDyeColor.func_176766_a((int)(15 - held.func_77960_j()))) != this.getCollarColor()) {
            this.setCollarColor(color);
            if (!player.field_71075_bZ.field_75098_d) {
                held.func_190918_g(1);
            }
            return true;
        }
        int variant = this.func_70913_u();
        boolean wasTamed = this.func_70909_n();
        boolean feeding = this.func_70877_b(held);
        boolean interacted = super.func_184645_a(player, hand);
        if (!this.field_70170_p.field_72995_K && feeding && interacted) {
            this.playEatingSound();
        }
        this.func_70912_b(variant);
        if (!this.field_70170_p.field_72995_K && !wasTamed && this.func_70909_n() && this.func_152114_e((EntityLivingBase)player) && player instanceof EntityPlayerMP) {
            FFDAdvancements.tamedCat((EntityPlayerMP)player, this.getVariantName());
        }
        return interacted;
    }

    public boolean func_70877_b(ItemStack stack) {
        return stack.func_77973_b() == Items.field_151115_aP && (stack.func_77960_j() == 0 || stack.func_77960_j() == 1);
    }

    public void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74778_a("sound_variant", (Boolean)this.field_70180_af.func_187225_a(ROYAL_SOUND) != false ? "minecraft:royal" : "minecraft:classic");
        compound.func_74774_a("CollarColor", (byte)this.getCollarColor().func_176767_b());
    }

    public void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.field_70180_af.func_187227_b(ROYAL_SOUND, (Object)"minecraft:royal".equals(compound.func_74779_i("sound_variant")));
        int color = compound.func_150297_b("CollarColor", 99) ? compound.func_74771_c("CollarColor") & 0xFF : EnumDyeColor.RED.func_176767_b();
        this.setCollarColor(EnumDyeColor.func_176766_a((int)color));
    }

    public EntityCat createChild(EntityAgeable mate) {
        if (!(mate instanceof EntityCat)) {
            return null;
        }
        EntityCat partner = (EntityCat)mate;
        EntityCat child = new EntityCat(this.field_70170_p);
        EntityCat selected = this.field_70146_Z.nextBoolean() ? this : partner;
        child.func_70912_b(selected.func_70913_u());
        if (this.func_70909_n()) {
            child.func_184754_b(this.func_184753_b());
            child.func_70903_f(true);
            child.setCollarColor(this.mixCollarColors(this.getCollarColor(), partner.getCollarColor()));
        }
        return child;
    }

    public boolean func_70878_b(EntityAnimal otherAnimal) {
        return this.func_70909_n() && otherAnimal instanceof EntityCat && ((EntityCat)otherAnimal).func_70909_n() && super.func_70878_b(otherAnimal);
    }

    private static float approach(float value, float target, float step) {
        if (value < target) {
            return Math.min(target, value + step);
        }
        return Math.max(target, value - step);
    }

    private EnumDyeColor mixCollarColors(EnumDyeColor first, EnumDyeColor second) {
        InventoryCrafting inventory = new InventoryCrafting(new Container(){

            public boolean func_75145_c(EntityPlayer player) {
                return false;
            }
        }, 2, 1);
        inventory.func_70299_a(0, this.dyeStack(first));
        inventory.func_70299_a(1, this.dyeStack(second));
        ItemStack result = CraftingManager.func_82787_a((InventoryCrafting)inventory, (World)this.field_70170_p);
        EnumDyeColor mixed = this.getDyeColor(result);
        return mixed == null ? (this.field_70146_Z.nextBoolean() ? first : second) : mixed;
    }

    private ItemStack dyeStack(EnumDyeColor color) {
        switch (color) {
            case WHITE: {
                return new ItemStack(FFDItems.WHITE_DYE);
            }
            case BLACK: {
                return new ItemStack(FFDItems.BLACK_DYE);
            }
            case BLUE: {
                return new ItemStack(FFDItems.BLUE_DYE);
            }
            case BROWN: {
                return new ItemStack(FFDItems.BROWN_DYE);
            }
        }
        return new ItemStack(Items.field_151100_aR, 1, 15 - color.func_176767_b());
    }

    private EnumDyeColor getDyeColor(ItemStack stack) {
        if (stack.func_190926_b()) {
            return null;
        }
        if (stack.func_77973_b() == FFDItems.WHITE_DYE) {
            return EnumDyeColor.WHITE;
        }
        if (stack.func_77973_b() == FFDItems.BLACK_DYE) {
            return EnumDyeColor.BLACK;
        }
        if (stack.func_77973_b() == FFDItems.BLUE_DYE) {
            return EnumDyeColor.BLUE;
        }
        if (stack.func_77973_b() == FFDItems.BROWN_DYE) {
            return EnumDyeColor.BROWN;
        }
        if (stack.func_77973_b() == Items.field_151100_aR) {
            return EnumDyeColor.func_176766_a((int)(15 - stack.func_77960_j()));
        }
        return null;
    }

    private boolean isWitchHutPosition() {
        if (!(this.field_70170_p instanceof WorldServer) || this.field_70170_p.func_180494_b(this.func_180425_c()) != Biomes.field_76780_h) {
            return false;
        }
        return ((WorldServer)this.field_70170_p).func_72863_F().func_193413_a(this.field_70170_p, "Temple", this.func_180425_c());
    }
}

