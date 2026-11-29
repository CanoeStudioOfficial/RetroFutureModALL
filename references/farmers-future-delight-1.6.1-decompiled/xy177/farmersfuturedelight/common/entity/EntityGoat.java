/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockLog
 *  net.minecraft.block.BlockLog$EnumAxis
 *  net.minecraft.block.BlockStone
 *  net.minecraft.block.BlockStone$EnumType
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityAgeable
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.IEntityLivingData
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAIFollowParent
 *  net.minecraft.entity.ai.EntityAILookIdle
 *  net.minecraft.entity.ai.EntityAIMate
 *  net.minecraft.entity.ai.EntityAIPanic
 *  net.minecraft.entity.ai.EntityAISwimming
 *  net.minecraft.entity.ai.EntityAITempt
 *  net.minecraft.entity.ai.EntityAIWander
 *  net.minecraft.entity.ai.EntityAIWatchClosest
 *  net.minecraft.entity.ai.attributes.IAttributeInstance
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.passive.EntityAnimal
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.pathfinding.PathNavigateGround
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.DifficultyInstance
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.entity;

import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLog;
import net.minecraft.block.BlockStone;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIFollowParent;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.entity.ai.EntityAIGoatLongJump;
import xy177.farmersfuturedelight.common.entity.ai.EntityAIGoatRam;
import xy177.farmersfuturedelight.common.item.ItemGoatHorn;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.worldgen.FFDModernStoneProvider;

public class EntityGoat
extends EntityAnimal {
    private static final float MAX_HEAD_YAW = 15.0f;
    private static final DataParameter<Boolean> SCREAMING = EntityDataManager.func_187226_a(EntityGoat.class, (DataSerializer)DataSerializers.field_187198_h);
    private static final DataParameter<Boolean> LEFT_HORN = EntityDataManager.func_187226_a(EntityGoat.class, (DataSerializer)DataSerializers.field_187198_h);
    private static final DataParameter<Boolean> RIGHT_HORN = EntityDataManager.func_187226_a(EntityGoat.class, (DataSerializer)DataSerializers.field_187198_h);
    private static final DataParameter<Boolean> LONG_JUMPING = EntityDataManager.func_187226_a(EntityGoat.class, (DataSerializer)DataSerializers.field_187198_h);
    private boolean loweringHead;
    private int lowerHeadTick;
    private int ramCooldown;
    private int longJumpCooldown;

    public EntityGoat(World world) {
        super(world);
        this.func_70105_a(0.9f, 1.3f);
        this.field_70138_W = 1.0f;
        if (this.func_70661_as() instanceof PathNavigateGround) {
            ((PathNavigateGround)this.func_70661_as()).func_179693_d(true);
        }
        this.ramCooldown = this.nextRamCooldown();
        this.longJumpCooldown = this.nextLongJumpCooldown();
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(SCREAMING, (Object)false);
        this.field_70180_af.func_187214_a(LEFT_HORN, (Object)true);
        this.field_70180_af.func_187214_a(RIGHT_HORN, (Object)true);
        this.field_70180_af.func_187214_a(LONG_JUMPING, (Object)false);
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e);
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(10.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.2);
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(2.0);
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(16.0);
    }

    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIPanic((EntityCreature)this, 2.0));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAIGoatRam(this));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new EntityAIMate((EntityAnimal)this, 1.0));
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new EntityAITempt((EntityCreature)this, 1.25, Items.field_151015_O, false));
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new EntityAIFollowParent((EntityAnimal)this, 1.25));
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new EntityAIGoatLongJump(this));
        this.field_70714_bg.func_75776_a(7, (EntityAIBase)new EntityAIWander((EntityCreature)this, 1.0));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityPlayer.class, 6.0f));
        this.field_70714_bg.func_75776_a(9, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
    }

    public void func_70636_d() {
        super.func_70636_d();
        this.func_70034_d(this.field_70759_as);
        this.lowerHeadTick += this.loweringHead ? 1 : -2;
        this.lowerHeadTick = MathHelper.func_76125_a((int)this.lowerHeadTick, (int)0, (int)20);
        if (!this.field_70170_p.field_72995_K) {
            if (this.ramCooldown > 0) {
                --this.ramCooldown;
            }
            if (this.longJumpCooldown > 0) {
                --this.longJumpCooldown;
            }
        }
    }

    public void func_70034_d(float rotation) {
        float delta = MathHelper.func_76142_g((float)(rotation - this.field_70761_aq));
        super.func_70034_d(this.field_70761_aq + MathHelper.func_76131_a((float)delta, (float)-15.0f, (float)15.0f));
    }

    protected float func_110146_f(float bodyYaw, float distance) {
        float result = super.func_110146_f(bodyYaw, distance);
        float delta = MathHelper.func_76142_g((float)(this.field_70759_as - this.field_70761_aq));
        this.field_70759_as = this.field_70761_aq + MathHelper.func_76131_a((float)delta, (float)-15.0f, (float)15.0f);
        return result;
    }

    @Nullable
    public IEntityLivingData func_180482_a(DifficultyInstance difficulty, @Nullable IEntityLivingData livingData) {
        IEntityLivingData result = super.func_180482_a(difficulty, livingData);
        this.setScreaming(this.field_70146_Z.nextFloat() < FFDConfig.goatScreamingChance);
        this.setRamCooldown(this.nextRamCooldown());
        this.setLongJumpCooldown(this.nextLongJumpCooldown());
        if (!this.func_70631_g_() && this.field_70146_Z.nextFloat() < FFDConfig.goatSingleHornChance) {
            if (this.field_70146_Z.nextBoolean()) {
                this.setLeftHorn(false);
            } else {
                this.setRightHorn(false);
            }
        }
        this.updateAttackDamage();
        return result;
    }

    @Nullable
    public EntityGoat createChild(EntityAgeable mate) {
        EntityGoat child = new EntityGoat(this.field_70170_p);
        EntityGoat selectedParent = this.field_70146_Z.nextBoolean() ? this : (mate instanceof EntityGoat ? (EntityGoat)mate : this);
        child.setScreaming(selectedParent.isScreaming() || this.field_70146_Z.nextFloat() < FFDConfig.goatScreamingChance);
        child.setLeftHorn(true);
        child.setRightHorn(true);
        return child;
    }

    public boolean func_70877_b(ItemStack stack) {
        return !stack.func_190926_b() && stack.func_77973_b() == Items.field_151015_O;
    }

    public boolean func_184645_a(EntityPlayer player, EnumHand hand) {
        ItemStack held = player.func_184586_b(hand);
        if (!this.func_70631_g_() && held.func_77973_b() == Items.field_151133_ar) {
            this.func_184185_a(this.getMilkingSound(), 1.0f, 1.0f);
            if (!this.field_70170_p.field_72995_K) {
                if (!player.field_71075_bZ.field_75098_d) {
                    held.func_190918_g(1);
                }
                ItemStack milk = new ItemStack(Items.field_151117_aB);
                if (held.func_190926_b()) {
                    player.func_184611_a(hand, milk);
                } else if (!player.field_71071_by.func_70441_a(milk)) {
                    player.func_71019_a(milk, false);
                }
            }
            return true;
        }
        boolean food = this.func_70877_b(held);
        boolean interacted = super.func_184645_a(player, hand);
        if (interacted && food) {
            this.func_184185_a(this.isScreaming() ? FFDSounds.GOAT_SCREAMING_EAT : FFDSounds.GOAT_EAT, 1.0f, 0.8f + this.field_70146_Z.nextFloat() * 0.4f);
        }
        return interacted;
    }

    public void func_98054_a(boolean child) {
        this.updateSize(child, this.isLongJumping());
        this.updateAttackDamage();
    }

    protected void func_175500_n() {
        super.func_175500_n();
        this.updateAttackDamage();
    }

    private void updateAttackDamage() {
        IAttributeInstance attackDamage = this.func_110148_a(SharedMonsterAttributes.field_111264_e);
        if (attackDamage != null) {
            attackDamage.func_111128_a(this.func_70631_g_() ? 1.0 : 2.0);
        }
    }

    private void updateSize(boolean child, boolean longJumping) {
        float scale = longJumping ? 0.7f : 1.0f;
        this.func_70105_a((child ? 0.45f : 0.9f) * scale, (child ? 0.65f : 1.3f) * scale);
    }

    public float func_70047_e() {
        return this.field_70131_O * 0.85f;
    }

    public void func_180430_e(float distance, float damageMultiplier) {
        if (damageMultiplier <= 0.0f) {
            super.func_180430_e(distance, damageMultiplier);
            return;
        }
        super.func_180430_e(Math.max(0.0f, distance - 10.0f / damageMultiplier), damageMultiplier);
    }

    protected void func_70628_a(boolean wasRecentlyHit, int lootingModifier) {
    }

    protected SoundEvent func_184639_G() {
        return this.isScreaming() ? FFDSounds.GOAT_SCREAMING_AMBIENT : FFDSounds.GOAT_AMBIENT;
    }

    protected SoundEvent func_184601_bQ(DamageSource source) {
        return this.isScreaming() ? FFDSounds.GOAT_SCREAMING_HURT : FFDSounds.GOAT_HURT;
    }

    protected SoundEvent func_184615_bR() {
        return this.isScreaming() ? FFDSounds.GOAT_SCREAMING_DEATH : FFDSounds.GOAT_DEATH;
    }

    protected void func_180429_a(BlockPos pos, Block block) {
        this.func_184185_a(FFDSounds.GOAT_STEP, 0.15f, 1.0f);
    }

    private SoundEvent getMilkingSound() {
        return this.isScreaming() ? FFDSounds.GOAT_SCREAMING_MILK : FFDSounds.GOAT_MILK;
    }

    public SoundEvent getLongJumpSound() {
        return this.isScreaming() ? FFDSounds.GOAT_SCREAMING_LONG_JUMP : FFDSounds.GOAT_LONG_JUMP;
    }

    public SoundEvent getPrepareRamSound() {
        return this.isScreaming() ? FFDSounds.GOAT_SCREAMING_PREPARE_RAM : FFDSounds.GOAT_PREPARE_RAM;
    }

    public SoundEvent getRamImpactSound() {
        return this.isScreaming() ? FFDSounds.GOAT_SCREAMING_RAM_IMPACT : FFDSounds.GOAT_RAM_IMPACT;
    }

    public float getGoatVoicePitch() {
        return this.func_70647_i();
    }

    public boolean isScreaming() {
        return (Boolean)this.field_70180_af.func_187225_a(SCREAMING);
    }

    public void setScreaming(boolean screaming) {
        this.field_70180_af.func_187227_b(SCREAMING, (Object)screaming);
    }

    public boolean hasLeftHorn() {
        return (Boolean)this.field_70180_af.func_187225_a(LEFT_HORN);
    }

    public void setLeftHorn(boolean present) {
        this.field_70180_af.func_187227_b(LEFT_HORN, (Object)present);
    }

    public boolean hasRightHorn() {
        return (Boolean)this.field_70180_af.func_187225_a(RIGHT_HORN);
    }

    public void setRightHorn(boolean present) {
        this.field_70180_af.func_187227_b(RIGHT_HORN, (Object)present);
    }

    public boolean isLongJumping() {
        return (Boolean)this.field_70180_af.func_187225_a(LONG_JUMPING);
    }

    public void setLongJumping(boolean longJumping) {
        if ((Boolean)this.field_70180_af.func_187225_a(LONG_JUMPING) != longJumping) {
            this.field_70180_af.func_187227_b(LONG_JUMPING, (Object)longJumping);
        }
        this.updateSize(this.func_70631_g_(), longJumping);
    }

    public void func_184206_a(DataParameter<?> key) {
        super.func_184206_a(key);
        if (LONG_JUMPING.equals(key)) {
            this.updateSize(this.func_70631_g_(), this.isLongJumping());
        }
    }

    public void setLoweringHead(boolean lowering) {
        if (this.loweringHead == lowering) {
            return;
        }
        this.loweringHead = lowering;
        if (!this.field_70170_p.field_72995_K) {
            this.field_70170_p.func_72960_a((Entity)this, lowering ? (byte)58 : 59);
        }
    }

    public void func_70103_a(byte id) {
        if (id == 58) {
            this.loweringHead = true;
        } else if (id == 59) {
            this.loweringHead = false;
        } else {
            super.func_70103_a(id);
        }
    }

    public float getRammingXHeadRot() {
        float maximum = this.func_70631_g_() ? 52.5f : 30.0f;
        return (float)this.lowerHeadTick / 20.0f * maximum * ((float)Math.PI / 180);
    }

    public ItemStack createHorn() {
        int base = this.isScreaming() ? 4 : 0;
        int instrument = base + new Random(this.func_110124_au().hashCode()).nextInt(4);
        return new ItemStack(FFDItems.GOAT_HORN, 1, ItemGoatHorn.normalizeInstrument(instrument));
    }

    public boolean dropHorn() {
        if (this.func_70631_g_() || !this.hasLeftHorn() && !this.hasRightHorn()) {
            return false;
        }
        if (!this.hasLeftHorn()) {
            this.setRightHorn(false);
        } else if (!this.hasRightHorn()) {
            this.setLeftHorn(false);
        } else if (this.field_70146_Z.nextBoolean()) {
            this.setLeftHorn(false);
        } else {
            this.setRightHorn(false);
        }
        EntityItem item = new EntityItem(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, this.createHorn());
        item.field_70159_w = -0.2 + this.field_70146_Z.nextDouble() * 0.4;
        item.field_70181_x = 0.3 + this.field_70146_Z.nextDouble() * 0.4;
        item.field_70179_y = -0.2 + this.field_70146_Z.nextDouble() * 0.4;
        this.field_70170_p.func_72838_d((Entity)item);
        return true;
    }

    public boolean canSnapHornOn(IBlockState state) {
        Block block = state.func_177230_c();
        if (block == Blocks.field_150364_r || block == Blocks.field_150363_s) {
            return state.func_177229_b((IProperty)BlockLog.field_176299_a) != BlockLog.EnumAxis.NONE;
        }
        if (block == Blocks.field_150348_b) {
            return state.func_177229_b((IProperty)BlockStone.field_176247_a) == BlockStone.EnumType.STONE;
        }
        if (block == Blocks.field_150403_cj || block == Blocks.field_150366_p || block == Blocks.field_150365_q || block == Blocks.field_150412_bA || block == FFDBlocks.COPPER_ORE) {
            return true;
        }
        ResourceLocation name = block.getRegistryName();
        if (name == null) {
            return false;
        }
        switch (name.func_110623_a()) {
            case "mangrove_log": 
            case "cherry_log": 
            case "pale_oak_log": 
            case "poplar_log": {
                return true;
            }
            case "copper_ore": {
                IBlockState copper = FFDModernStoneProvider.get().normalCopperOre();
                return copper != null && copper.func_177230_c() == block;
            }
        }
        return false;
    }

    public int getRamCooldown() {
        return this.ramCooldown;
    }

    public void setRamCooldown(int ticks) {
        this.ramCooldown = Math.max(0, ticks);
    }

    public int nextRamCooldown() {
        return this.isScreaming() ? this.randomRange(FFDConfig.screamingGoatRamCooldownMinTicks, FFDConfig.screamingGoatRamCooldownMaxTicks) : this.randomRange(FFDConfig.goatRamCooldownMinTicks, FFDConfig.goatRamCooldownMaxTicks);
    }

    public int failedRamCooldown() {
        return this.isScreaming() ? FFDConfig.screamingGoatRamCooldownMinTicks : FFDConfig.goatRamCooldownMinTicks;
    }

    public int getLongJumpCooldown() {
        return this.longJumpCooldown;
    }

    public void setLongJumpCooldown(int ticks) {
        this.longJumpCooldown = Math.max(0, ticks);
    }

    public int nextLongJumpCooldown() {
        return this.randomRange(FFDConfig.goatLongJumpCooldownMinTicks, FFDConfig.goatLongJumpCooldownMaxTicks);
    }

    private int randomRange(int minimum, int maximum) {
        int normalizedMaximum = Math.max(minimum, maximum);
        return minimum + this.field_70146_Z.nextInt(normalizedMaximum - minimum + 1);
    }

    public boolean func_70601_bi() {
        if (!FFDItems.isGoatEnabled()) {
            return false;
        }
        BlockPos pos = new BlockPos((Entity)this);
        IBlockState below = this.field_70170_p.func_180495_p(pos.func_177977_b());
        Block block = below.func_177230_c();
        boolean validSurface = block == Blocks.field_150349_c || block == Blocks.field_150346_d || block == Blocks.field_150348_b || block == Blocks.field_150433_aE || block == Blocks.field_150431_aC || block == Blocks.field_150403_cj || block == Blocks.field_150351_n;
        return validSurface && this.field_70170_p.func_175699_k(pos) > 8 && this.field_70170_p.func_72855_b(this.func_174813_aQ()) && this.field_70170_p.func_184144_a((Entity)this, this.func_174813_aQ()).isEmpty();
    }

    public int func_70641_bl() {
        return Math.max(1, FFDConfig.goatMaxGroupSize);
    }

    public void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74757_a("IsScreamingGoat", this.isScreaming());
        compound.func_74757_a("HasLeftHorn", this.hasLeftHorn());
        compound.func_74757_a("HasRightHorn", this.hasRightHorn());
        compound.func_74768_a("RamCooldown", this.ramCooldown);
        compound.func_74768_a("LongJumpCooldown", this.longJumpCooldown);
    }

    public void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.setScreaming(compound.func_74767_n("IsScreamingGoat"));
        this.setLeftHorn(!compound.func_74764_b("HasLeftHorn") || compound.func_74767_n("HasLeftHorn"));
        this.setRightHorn(!compound.func_74764_b("HasRightHorn") || compound.func_74767_n("HasRightHorn"));
        this.setRamCooldown(compound.func_150297_b("RamCooldown", 99) ? compound.func_74762_e("RamCooldown") : this.nextRamCooldown());
        this.setLongJumpCooldown(compound.func_150297_b("LongJumpCooldown", 99) ? compound.func_74762_e("LongJumpCooldown") : this.nextLongJumpCooldown());
        this.setLongJumping(false);
        this.setLoweringHead(false);
        this.updateAttackDamage();
    }
}

