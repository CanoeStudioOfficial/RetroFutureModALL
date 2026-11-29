/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.collect.Multimap
 *  javax.annotation.Nullable
 *  net.minecraft.block.material.Material
 *  net.minecraft.enchantment.EnchantmentHelper
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityList
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.IEntityLivingData
 *  net.minecraft.entity.IRangedAttackMob
 *  net.minecraft.entity.MoverType
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIAttackRanged
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAIBreakDoor
 *  net.minecraft.entity.ai.EntityAIHurtByTarget
 *  net.minecraft.entity.ai.EntityAILookIdle
 *  net.minecraft.entity.ai.EntityAIMoveToBlock
 *  net.minecraft.entity.ai.EntityAINearestAttackableTarget
 *  net.minecraft.entity.ai.EntityAIWander
 *  net.minecraft.entity.ai.EntityAIWatchClosest
 *  net.minecraft.entity.ai.EntityAIZombieAttack
 *  net.minecraft.entity.ai.EntityLookHelper
 *  net.minecraft.entity.ai.EntityMoveHelper
 *  net.minecraft.entity.ai.EntityMoveHelper$Action
 *  net.minecraft.entity.ai.RandomPositionGenerator
 *  net.minecraft.entity.ai.attributes.AttributeModifier
 *  net.minecraft.entity.ai.attributes.IAttribute
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.monster.EntityIronGolem
 *  net.minecraft.entity.monster.EntityZombie
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Biomes
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.inventory.EntityEquipmentSlot$Type
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.pathfinding.Path
 *  net.minecraft.pathfinding.PathNavigate
 *  net.minecraft.pathfinding.PathNavigateGround
 *  net.minecraft.pathfinding.PathNavigateSwimmer
 *  net.minecraft.pathfinding.PathNodeType
 *  net.minecraft.pathfinding.PathPoint
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.scoreboard.ScorePlayerTeam
 *  net.minecraft.scoreboard.Team
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.DifficultyInstance
 *  net.minecraft.world.EnumDifficulty
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraftforge.common.BiomeDictionary
 *  net.minecraftforge.common.BiomeDictionary$Type
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 */
package xy177.farmersfuturedelight.common.entity;

import com.google.common.base.Predicate;
import com.google.common.collect.Multimap;
import java.util.ArrayList;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.material.Material;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackRanged;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIBreakDoor;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMoveToBlock;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.EntityAIZombieAttack;
import net.minecraft.entity.ai.EntityLookHelper;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Biomes;
import net.minecraft.init.Items;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.pathfinding.PathNavigateSwimmer;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.potion.PotionEffect;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import xy177.farmersfuturedelight.common.FFDPowderSnowEvents;
import xy177.farmersfuturedelight.common.entity.EntityTrident;
import xy177.farmersfuturedelight.common.entity.EntityTurtle;
import xy177.farmersfuturedelight.common.registry.FFDEntities;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeManager;

public class EntityDrowned
extends EntityZombie
implements IRangedAttackMob {
    private static final ResourceLocation LOOT = new ResourceLocation("farmers_future_delight", "entities/drowned");
    private static final String SUBMERGED_TICKS_TAG = "farmers_future_delight.drownedSubmergedTicks";
    private static final String CONVERSION_TICKS_TAG = "farmers_future_delight.drownedConversionTicks";
    private final PathNavigateSwimmer waterNavigator;
    private final PathNavigateGround groundNavigator;
    private final EntityAIBreakDoor breakDoorTask;
    private boolean breakDoorsEnabled;
    private boolean swimmingUp;
    private float swimAmount;
    private float previousSwimAmount;
    private boolean wasInPowderSnow;

    public EntityDrowned(World world) {
        super(world);
        this.field_70138_W = 1.0f;
        this.field_70765_h = new DrownedMoveHelper(this);
        ObfuscationReflectionHelper.setPrivateValue(EntityLiving.class, (Object)((Object)this), (Object)((Object)new DrownedLookHelper(this)), (String[])new String[]{"field_70749_g", "lookHelper"});
        this.func_184644_a(PathNodeType.WATER, 0.0f);
        this.waterNavigator = new PathNavigateSwimmer((EntityLiving)this, world);
        this.groundNavigator = new PathNavigateGround((EntityLiving)this, world);
        this.field_70699_by = this.groundNavigator;
        this.breakDoorTask = new DrownedBreakDoor(this);
    }

    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new GoToWater((EntityCreature)this, 1.0));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new TridentAttack(this, 1.0, 40, 10.0f));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new DrownedAttack(this, 1.0, false));
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new GoToBeach(this, 1.0));
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new SwimUp(this, 1.0, this.field_70170_p.func_181545_F()));
        this.field_70714_bg.func_75776_a(7, (EntityAIBase)new EntityAIWander((EntityCreature)this, 1.0));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityPlayer.class, 8.0f));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, true, new Class[]{EntityDrowned.class}));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, EntityPlayer.class, 10, true, false, (Predicate)new PlayerTarget(this)));
        this.field_70715_bh.func_75776_a(3, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, EntityVillager.class, false));
        this.field_70715_bh.func_75776_a(3, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, EntityIronGolem.class, true));
        this.field_70715_bh.func_75776_a(5, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, EntityTurtle.class, 10, true, false, (Predicate)new Predicate<EntityTurtle>(){

            public boolean apply(@Nullable EntityTurtle turtle) {
                return turtle != null && turtle.func_70631_g_() && !turtle.func_70090_H();
            }
        }));
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(35.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.23f);
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(3.0);
        this.func_110148_a(SharedMonsterAttributes.field_188791_g).func_111128_a(2.0);
    }

    public void func_70636_d() {
        boolean inPowderSnow;
        boolean bl = inPowderSnow = FFDItems.isPowderSnowEnabled() && FFDPowderSnowEvents.isInsidePowderSnow((EntityLivingBase)this);
        if (!this.field_70170_p.field_72995_K) {
            boolean swimming = this.func_70090_H() && this.wantsToSwim();
            this.field_70699_by = swimming ? this.waterNavigator : this.groundNavigator;
            this.func_70052_a(4, swimming);
            this.updateDaylightBurning(inPowderSnow || this.wasInPowderSnow);
        }
        super.func_70636_d();
        this.previousSwimAmount = this.swimAmount;
        this.swimAmount = this.func_70083_f(4) ? Math.min(1.0f, this.swimAmount + 0.09f) : Math.max(0.0f, this.swimAmount - 0.09f);
        this.wasInPowderSnow = inPowderSnow;
    }

    public void func_191986_a(float strafe, float vertical, float forward) {
        if (!this.field_70170_p.field_72995_K && this.func_70090_H() && this.wantsToSwim()) {
            this.func_191958_b(strafe, vertical, forward, 0.01f);
            this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
            this.field_70159_w *= 0.9;
            this.field_70181_x *= 0.9;
            this.field_70179_y *= 0.9;
        } else {
            super.func_191986_a(strafe, vertical, forward);
        }
    }

    public boolean isSwimmingInWater() {
        return this.func_70090_H() && this.wantsToSwim();
    }

    public float getSwimAmount(float partialTicks) {
        return this.previousSwimAmount + (this.swimAmount - this.previousSwimAmount) * partialTicks;
    }

    private boolean wantsToSwim() {
        if (this.swimmingUp) {
            return true;
        }
        EntityLivingBase target = this.func_70638_az();
        return target != null && target.func_70090_H();
    }

    public boolean canAttackTarget(@Nullable EntityLivingBase target) {
        return target != null && (!this.field_70170_p.func_72935_r() || target.func_70090_H());
    }

    public boolean func_70648_aU() {
        return true;
    }

    protected boolean func_190730_o() {
        return false;
    }

    private void updateDaylightBurning(boolean powderSnowProtected) {
        if (!this.func_70089_S() || !this.field_70170_p.func_72935_r() || this.func_70026_G() || powderSnowProtected) {
            return;
        }
        float brightness = this.func_70013_c();
        BlockPos eyePos = new BlockPos(this.field_70165_t, this.field_70163_u + (double)this.func_70047_e(), this.field_70161_v);
        if (brightness <= 0.5f || this.field_70146_Z.nextFloat() * 30.0f >= (brightness - 0.4f) * 2.0f || !this.field_70170_p.func_175678_i(eyePos)) {
            return;
        }
        ItemStack head = this.func_184582_a(EntityEquipmentSlot.HEAD);
        if (!head.func_190926_b()) {
            if (head.func_77984_f()) {
                head.func_77964_b(head.func_77952_i() + this.field_70146_Z.nextInt(2));
                if (head.func_77952_i() >= head.func_77958_k()) {
                    this.func_70669_a(head);
                    this.func_184201_a(EntityEquipmentSlot.HEAD, ItemStack.field_190927_a);
                }
            }
            return;
        }
        this.func_70015_d(8);
    }

    public boolean func_146072_bX() {
        return this.breakDoorsEnabled;
    }

    public void func_146070_a(boolean enabled) {
        if (this.groundNavigator == null || this.breakDoorsEnabled == enabled) {
            return;
        }
        this.breakDoorsEnabled = enabled;
        this.groundNavigator.func_179688_b(enabled);
        if (enabled) {
            this.field_70714_bg.func_75776_a(1, (EntityAIBase)this.breakDoorTask);
        } else {
            this.field_70714_bg.func_85156_a((EntityAIBase)this.breakDoorTask);
        }
    }

    public boolean func_70601_bi() {
        boolean river;
        BlockPos pos = new BlockPos(this.field_70165_t, this.func_174813_aQ().field_72338_b, this.field_70161_v);
        if (this.field_70170_p.func_175659_aa() == EnumDifficulty.PEACEFUL || this.field_70170_p.func_180495_p(pos).func_185904_a() != Material.field_151586_h || this.field_70170_p.func_180495_p(pos.func_177977_b()).func_185904_a() != Material.field_151586_h || !this.func_70814_o() || !this.func_70058_J()) {
            return false;
        }
        Biome biome = this.field_70170_p.func_180494_b(pos);
        boolean bl = river = biome == Biomes.field_76781_i || biome == Biomes.field_76777_m || BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.RIVER);
        if (river) {
            return this.field_70146_Z.nextInt(15) == 0;
        }
        return this.func_174813_aQ().field_72338_b < (double)(this.field_70170_p.func_181545_F() - 5) && this.field_70146_Z.nextInt(40) == 0;
    }

    public void func_146071_k(boolean child) {
        this.field_70130_N = child ? 0.49f : 0.6f;
        this.field_70131_O = child ? 0.98f : 1.95f;
        this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
    }

    public float func_70047_e() {
        return this.func_70631_g_() ? 0.775f : 1.74f;
    }

    public int func_70641_bl() {
        return FFDVerticalBiomeManager.isBiome(this.field_70170_p, this.func_180425_c(), FFDVerticalBiome.DRIPSTONE_CAVES) ? 4 : 1;
    }

    public boolean func_70058_J() {
        return this.field_70170_p.func_184144_a((Entity)this, this.func_174813_aQ()).isEmpty() && this.field_70170_p.func_72917_a(this.func_174813_aQ(), (Entity)this);
    }

    @Nullable
    public IEntityLivingData func_180482_a(DifficultyInstance difficulty, @Nullable IEntityLivingData livingData) {
        ItemStack shell;
        livingData = super.func_180482_a(difficulty, livingData);
        if (this.func_184592_cb().func_190926_b() && this.field_70146_Z.nextFloat() < 0.03f && !(shell = FFDItems.effectiveStack(FFDItems.NAUTILUS_SHELL)).func_190926_b()) {
            this.func_184201_a(EntityEquipmentSlot.OFFHAND, shell);
            this.func_184642_a(EntityEquipmentSlot.OFFHAND, 2.0f);
        }
        return livingData;
    }

    protected void func_180481_a(DifficultyInstance difficulty) {
        if (this.field_70146_Z.nextFloat() > 0.9f) {
            ItemStack trident;
            if (this.field_70146_Z.nextInt(16) < 10 && !(trident = FFDItems.effectiveStack(FFDItems.TRIDENT)).func_190926_b()) {
                this.func_184201_a(EntityEquipmentSlot.MAINHAND, trident);
                return;
            }
            this.func_184201_a(EntityEquipmentSlot.MAINHAND, new ItemStack((Item)Items.field_151112_aM));
        }
    }

    protected boolean func_175448_a(ItemStack stack) {
        return super.func_175448_a(stack);
    }

    protected void func_175445_a(EntityItem itemEntity) {
        double dropChance;
        EntityEquipmentSlot slot;
        ItemStack held;
        ItemStack stack = itemEntity.func_92059_d();
        if (!this.canReplaceCurrentItem(stack, held = this.func_184582_a(slot = EntityDrowned.func_184640_d((ItemStack)stack)), slot) || !this.func_175448_a(stack)) {
            return;
        }
        double d = dropChance = slot.func_188453_a() == EntityEquipmentSlot.Type.HAND ? (double)this.field_82174_bp[slot.func_188454_b()] : (double)this.field_184655_bs[slot.func_188454_b()];
        if (!held.func_190926_b() && (double)(this.field_70146_Z.nextFloat() - 0.1f) < dropChance) {
            this.func_70099_a(held, 0.0f);
        }
        this.func_184201_a(slot, stack);
        this.func_184642_a(slot, 2.0f);
        this.func_110163_bv();
        this.func_71001_a((Entity)itemEntity, stack.func_190916_E());
        itemEntity.func_70106_y();
    }

    private boolean canReplaceCurrentItem(ItemStack stack, ItemStack held, EntityEquipmentSlot slot) {
        if (held.func_190926_b()) {
            return true;
        }
        if (held.func_77973_b() == FFDItems.effectiveItem(FFDItems.NAUTILUS_SHELL)) {
            return false;
        }
        if (slot == EntityEquipmentSlot.MAINHAND) {
            double oldDamage;
            boolean oldTrident;
            boolean newTrident = FFDItems.isTridentStack(stack);
            if (newTrident != (oldTrident = FFDItems.isTridentStack(held))) {
                return newTrident;
            }
            double newDamage = this.equipmentAttribute(stack, SharedMonsterAttributes.field_111264_e, slot);
            return newDamage != (oldDamage = this.equipmentAttribute(held, SharedMonsterAttributes.field_111264_e, slot)) ? newDamage > oldDamage : this.canReplaceEqualItem(stack, held);
        }
        if (slot.func_188453_a() == EntityEquipmentSlot.Type.ARMOR) {
            double oldToughness;
            double oldArmor;
            if (EnchantmentHelper.func_190938_b((ItemStack)held)) {
                return false;
            }
            double newArmor = this.equipmentAttribute(stack, SharedMonsterAttributes.field_188791_g, slot);
            if (newArmor != (oldArmor = this.equipmentAttribute(held, SharedMonsterAttributes.field_188791_g, slot))) {
                return newArmor > oldArmor;
            }
            double newToughness = this.equipmentAttribute(stack, SharedMonsterAttributes.field_189429_h, slot);
            return newToughness != (oldToughness = this.equipmentAttribute(held, SharedMonsterAttributes.field_189429_h, slot)) ? newToughness > oldToughness : this.canReplaceEqualItem(stack, held);
        }
        return false;
    }

    private boolean canReplaceEqualItem(ItemStack stack, ItemStack held) {
        int oldEnchantments;
        int newEnchantments = EnchantmentHelper.func_82781_a((ItemStack)stack).size();
        if (newEnchantments != (oldEnchantments = EnchantmentHelper.func_82781_a((ItemStack)held).size())) {
            return newEnchantments > oldEnchantments;
        }
        if (stack.func_77952_i() != held.func_77952_i()) {
            return stack.func_77952_i() < held.func_77952_i();
        }
        return stack.func_82837_s() && !held.func_82837_s();
    }

    private double equipmentAttribute(ItemStack stack, IAttribute attribute, EntityEquipmentSlot slot) {
        double base = this.func_110148_a(attribute) == null ? 0.0 : this.func_110148_a(attribute).func_111125_b();
        Multimap modifiers = stack.func_111283_C(slot);
        double value = base;
        for (AttributeModifier modifier : modifiers.get((Object)attribute.func_111108_a())) {
            if (modifier.func_111169_c() != 0) continue;
            value += modifier.func_111164_d();
        }
        double valueWithAdditions = value;
        for (AttributeModifier modifier : modifiers.get((Object)attribute.func_111108_a())) {
            if (modifier.func_111169_c() != 1) continue;
            valueWithAdditions += value * modifier.func_111164_d();
        }
        for (AttributeModifier modifier : modifiers.get((Object)attribute.func_111108_a())) {
            if (modifier.func_111169_c() != 2) continue;
            valueWithAdditions *= 1.0 + modifier.func_111164_d();
        }
        return valueWithAdditions;
    }

    public void func_82196_d(EntityLivingBase target, float distanceFactor) {
        ItemStack held = this.func_184614_ca();
        EntityTrident trident = new EntityTrident(this.field_70170_p, (EntityLivingBase)this, held);
        double x = target.field_70165_t - this.field_70165_t;
        double y = target.func_174813_aQ().field_72338_b + (double)(target.field_70131_O / 3.0f) - trident.field_70163_u;
        double z = target.field_70161_v - this.field_70161_v;
        double horizontal = MathHelper.func_76133_a((double)(x * x + z * z));
        trident.func_70186_c(x, y + horizontal * 0.2, z, 1.6f, 14 - this.field_70170_p.func_175659_aa().func_151525_a() * 4);
        this.func_184185_a(FFDSounds.DROWNED_SHOOT, 1.0f, 1.0f / (this.func_70681_au().nextFloat() * 0.4f + 0.8f));
        this.field_70170_p.func_72838_d((Entity)trident);
    }

    public void func_184724_a(boolean swingingArms) {
        this.func_184733_a(swingingArms);
    }

    @Nullable
    protected ResourceLocation func_184647_J() {
        return LOOT;
    }

    protected SoundEvent func_184639_G() {
        return this.func_70090_H() ? FFDSounds.DROWNED_AMBIENT_WATER : FFDSounds.DROWNED_AMBIENT;
    }

    protected SoundEvent func_184601_bQ(DamageSource source) {
        return this.func_70090_H() ? FFDSounds.DROWNED_HURT_WATER : FFDSounds.DROWNED_HURT;
    }

    protected SoundEvent func_184615_bR() {
        return this.func_70090_H() ? FFDSounds.DROWNED_DEATH_WATER : FFDSounds.DROWNED_DEATH;
    }

    protected SoundEvent func_190731_di() {
        return FFDSounds.DROWNED_STEP;
    }

    protected SoundEvent func_184184_Z() {
        return FFDSounds.DROWNED_SWIM;
    }

    public static boolean convertFrom(EntityZombie zombie) {
        if (zombie.field_70170_p.field_72995_K || zombie.field_70128_L) {
            return false;
        }
        EntityDrowned drowned = new EntityDrowned(zombie.field_70170_p);
        drowned.func_82149_j((Entity)zombie);
        drowned.field_70159_w = zombie.field_70159_w;
        drowned.field_70181_x = zombie.field_70181_x;
        drowned.field_70179_y = zombie.field_70179_y;
        drowned.field_70143_R = zombie.field_70143_R;
        drowned.field_70737_aN = zombie.field_70737_aN;
        drowned.field_70172_ad = zombie.field_70172_ad;
        drowned.field_70122_E = zombie.field_70122_E;
        drowned.field_70761_aq = zombie.field_70761_aq;
        drowned.field_70759_as = zombie.field_70759_as;
        drowned.func_110149_m(zombie.func_110139_bj());
        for (PotionEffect effect : zombie.func_70651_bq()) {
            drowned.func_70690_d(new PotionEffect(effect));
        }
        drowned.func_98053_h(zombie.func_98052_bS());
        drowned.func_184641_n(zombie.func_184638_cS());
        drowned.func_82227_f(zombie.func_70631_g_());
        drowned.func_94061_f(zombie.func_175446_cd());
        drowned.func_146070_a(zombie.func_146072_bX());
        if (zombie.func_104002_bU()) {
            drowned.func_110163_bv();
        }
        if (zombie.func_145818_k_()) {
            drowned.func_96094_a(zombie.func_95999_t());
            drowned.func_174805_g(zombie.func_174833_aM());
        }
        drowned.func_174810_b(zombie.func_174814_R());
        drowned.func_189654_d(zombie.func_189652_ae());
        drowned.func_184224_h(zombie.func_190530_aW());
        drowned.field_71088_bW = zombie.field_71088_bW;
        if (zombie.func_70027_ad()) {
            drowned.func_70015_d(1);
        }
        for (String tag : zombie.func_184216_O()) {
            drowned.func_184211_a(tag);
        }
        NBTTagCompound customData = zombie.getEntityData().func_74737_b();
        customData.func_82580_o(SUBMERGED_TICKS_TAG);
        customData.func_82580_o(CONVERSION_TICKS_TAG);
        drowned.getEntityData().func_179237_a(customData);
        NBTTagCompound saved = new NBTTagCompound();
        zombie.func_70014_b(saved);
        NBTTagList handChances = saved.func_150295_c("HandDropChances", 5);
        NBTTagList armorChances = saved.func_150295_c("ArmorDropChances", 5);
        for (EntityEquipmentSlot slot : EntityEquipmentSlot.values()) {
            NBTTagList chances;
            ItemStack stack = zombie.func_184582_a(slot);
            if (!stack.func_190926_b()) {
                drowned.func_184201_a(slot, stack.func_77946_l());
            }
            NBTTagList nBTTagList = chances = slot.func_188453_a() == EntityEquipmentSlot.Type.HAND ? handChances : armorChances;
            if (slot.func_188454_b() >= chances.func_74745_c()) continue;
            drowned.func_184642_a(slot, chances.func_150308_e(slot.func_188454_b()));
        }
        Entity passenger = zombie.func_184188_bt().isEmpty() ? null : (Entity)zombie.func_184188_bt().get(0);
        Entity vehicle = zombie.func_184187_bx();
        Entity leashHolder = zombie.func_110167_bD() ? zombie.func_110166_bE() : null;
        Team team = zombie.func_96124_cp();
        if (!zombie.field_70170_p.func_72838_d((Entity)drowned)) {
            return false;
        }
        if (passenger != null) {
            passenger.func_184210_p();
            passenger.func_184205_a((Entity)drowned, true);
        }
        if (vehicle != null) {
            zombie.func_184210_p();
            drowned.func_184205_a(vehicle, true);
        }
        if (leashHolder != null) {
            zombie.func_110160_i(false, false);
            drowned.func_110162_b(leashHolder, true);
        }
        if (team instanceof ScorePlayerTeam) {
            ScorePlayerTeam scoreTeam = (ScorePlayerTeam)team;
            zombie.field_70170_p.func_96441_U().func_151392_a(drowned.func_189512_bd(), scoreTeam.func_96661_b());
            zombie.field_70170_p.func_96441_U().func_96512_b(zombie.func_189512_bd(), scoreTeam);
        }
        zombie.func_70106_y();
        return true;
    }

    public static boolean convertFrom(EntityLivingBase source, ResourceLocation targetId) {
        if (source instanceof EntityZombie && FFDEntities.DROWNED_ID.equals((Object)targetId)) {
            return EntityDrowned.convertFrom((EntityZombie)source);
        }
        if (source.field_70170_p.field_72995_K || source.field_70128_L || targetId == null) {
            return false;
        }
        ResourceLocation sourceId = EntityList.func_191301_a((Entity)source);
        if (targetId.equals((Object)sourceId)) {
            return false;
        }
        Entity converted = EntityList.func_188429_b((ResourceLocation)targetId, (World)source.field_70170_p);
        if (!(converted instanceof EntityLivingBase)) {
            return false;
        }
        NBTTagCompound customData = source.getEntityData().func_74737_b();
        customData.func_82580_o(SUBMERGED_TICKS_TAG);
        customData.func_82580_o(CONVERSION_TICKS_TAG);
        NBTTagCompound entityData = source.func_189511_e(new NBTTagCompound());
        entityData.func_82580_o("UUIDMost");
        entityData.func_82580_o("UUIDLeast");
        entityData.func_82580_o("Attributes");
        entityData.func_82580_o("Passengers");
        entityData.func_74782_a("ForgeData", (NBTBase)customData);
        converted.func_70020_e(entityData);
        ((EntityLivingBase)converted).func_70606_j(Math.min(source.func_110143_aJ(), ((EntityLivingBase)converted).func_110138_aP()));
        converted.func_82149_j((Entity)source);
        converted.field_70159_w = source.field_70159_w;
        converted.field_70181_x = source.field_70181_x;
        converted.field_70179_y = source.field_70179_y;
        ArrayList passengers = new ArrayList(source.func_184188_bt());
        Entity vehicle = source.func_184187_bx();
        Entity leashHolder = source instanceof EntityLiving && ((EntityLiving)source).func_110167_bD() ? ((EntityLiving)source).func_110166_bE() : null;
        Team team = source.func_96124_cp();
        if (!source.field_70170_p.func_72838_d(converted)) {
            return false;
        }
        for (Entity passenger : passengers) {
            passenger.func_184210_p();
            passenger.func_184205_a(converted, true);
        }
        if (vehicle != null) {
            source.func_184210_p();
            converted.func_184205_a(vehicle, true);
        }
        if (leashHolder != null && converted instanceof EntityLiving) {
            ((EntityLiving)source).func_110160_i(false, false);
            ((EntityLiving)converted).func_110162_b(leashHolder, true);
        }
        if (team instanceof ScorePlayerTeam) {
            ScorePlayerTeam scoreTeam = (ScorePlayerTeam)team;
            source.field_70170_p.func_96441_U().func_151392_a(converted.func_189512_bd(), scoreTeam.func_96661_b());
            source.field_70170_p.func_96441_U().func_96512_b(source.func_189512_bd(), scoreTeam);
        }
        source.func_70106_y();
        return true;
    }

    private boolean nearNavigatorTarget() {
        Path path = this.func_70661_as().func_75505_d();
        if (path == null) {
            return false;
        }
        PathPoint point = path.func_75870_c();
        return point != null && this.func_70092_e(point.field_75839_a, point.field_75837_b, point.field_75838_c) < 4.0;
    }

    private static final class DrownedMoveHelper
    extends EntityMoveHelper {
        private final EntityDrowned drowned;

        private DrownedMoveHelper(EntityDrowned drowned) {
            super((EntityLiving)drowned);
            this.drowned = drowned;
        }

        public void func_75641_c() {
            EntityLivingBase target = this.drowned.func_70638_az();
            if (this.drowned.wantsToSwim() && this.drowned.func_70090_H()) {
                if (target != null && target.field_70163_u > this.drowned.field_70163_u || this.drowned.swimmingUp) {
                    this.drowned.field_70181_x += 0.002;
                }
                if (this.field_188491_h != EntityMoveHelper.Action.MOVE_TO || this.drowned.func_70661_as().func_75500_f()) {
                    this.drowned.func_70659_e(0.0f);
                    return;
                }
                double x = this.field_75646_b - this.drowned.field_70165_t;
                double y = this.field_75647_c - this.drowned.field_70163_u;
                double z = this.field_75644_d - this.drowned.field_70161_v;
                double distance = Math.sqrt(x * x + y * y + z * z);
                float yaw = (float)(MathHelper.func_181159_b((double)z, (double)x) * 57.295776) - 90.0f;
                this.drowned.field_70761_aq = this.drowned.field_70177_z = this.func_75639_a(this.drowned.field_70177_z, yaw, 90.0f);
                float desired = (float)(this.field_75645_e * this.drowned.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111126_e());
                this.drowned.func_70659_e(this.drowned.func_70689_ay() + (desired - this.drowned.func_70689_ay()) * 0.125f);
                this.drowned.field_70181_x += (double)this.drowned.func_70689_ay() * (y /= distance) * 0.1;
                this.drowned.field_70159_w += (double)this.drowned.func_70689_ay() * x * 0.005;
                this.drowned.field_70179_y += (double)this.drowned.func_70689_ay() * z * 0.005;
            } else {
                if (!this.drowned.field_70122_E) {
                    this.drowned.field_70181_x -= 0.008;
                }
                super.func_75641_c();
            }
        }
    }

    private static final class DrownedLookHelper
    extends EntityLookHelper {
        private int remainingTicks;
        private float deltaYaw;
        private float deltaPitch;

        private DrownedLookHelper(EntityDrowned drowned) {
            super((EntityLiving)drowned);
        }

        public void func_75651_a(Entity entity, float yaw, float pitch) {
            super.func_75651_a(entity, yaw, pitch);
            this.remainingTicks = 2;
            this.deltaYaw = yaw;
            this.deltaPitch = pitch;
        }

        public void func_75650_a(double x, double y, double z, float yaw, float pitch) {
            super.func_75650_a(x, y, z, yaw, pitch);
            this.remainingTicks = 2;
            this.deltaYaw = yaw;
            this.deltaPitch = pitch;
        }

        public void func_75649_a() {
            if (this.remainingTicks > 0) {
                --this.remainingTicks;
                super.func_75650_a(this.func_180423_e(), this.func_180422_f(), this.func_180421_g(), this.deltaYaw, this.deltaPitch);
            }
            super.func_75649_a();
        }

        public boolean func_180424_b() {
            return this.remainingTicks > 0;
        }
    }

    private static final class SwimUp
    extends EntityAIBase {
        private final EntityDrowned drowned;
        private final double speed;
        private final int seaLevel;
        private boolean blocked;

        private SwimUp(EntityDrowned drowned, double speed, int seaLevel) {
            this.drowned = drowned;
            this.speed = speed;
            this.seaLevel = seaLevel;
        }

        public boolean func_75250_a() {
            return !this.drowned.field_70170_p.func_72935_r() && this.drowned.func_70090_H() && this.drowned.field_70163_u < (double)(this.seaLevel - 2);
        }

        public boolean func_75253_b() {
            return this.func_75250_a() && !this.blocked;
        }

        public void func_75249_e() {
            this.drowned.swimmingUp = true;
            this.blocked = false;
        }

        public void func_75251_c() {
            this.drowned.swimmingUp = false;
        }

        public void func_75246_d() {
            if (this.drowned.field_70163_u < (double)(this.seaLevel - 1) && (this.drowned.func_70661_as().func_75500_f() || this.drowned.nearNavigatorTarget())) {
                Vec3d target = RandomPositionGenerator.func_75464_a((EntityCreature)this.drowned, (int)4, (int)8, (Vec3d)new Vec3d(this.drowned.field_70165_t, (double)(this.seaLevel - 1), this.drowned.field_70161_v));
                if (target == null) {
                    this.blocked = true;
                } else {
                    this.drowned.func_70661_as().func_75492_a(target.field_72450_a, target.field_72448_b, target.field_72449_c, this.speed);
                }
            }
        }
    }

    private static final class GoToBeach
    extends EntityAIMoveToBlock {
        private final EntityDrowned drowned;

        private GoToBeach(EntityDrowned drowned, double speed) {
            super((EntityCreature)drowned, speed, 8);
            this.drowned = drowned;
        }

        public boolean func_75250_a() {
            return !this.drowned.field_70170_p.func_72935_r() && this.drowned.func_70090_H() && this.drowned.field_70163_u >= (double)(this.drowned.field_70170_p.func_181545_F() - 3) && super.func_75250_a();
        }

        public void func_75249_e() {
            this.drowned.swimmingUp = false;
            this.drowned.field_70699_by = (PathNavigate)this.drowned.groundNavigator;
            super.func_75249_e();
        }

        protected boolean func_179488_a(World world, BlockPos pos) {
            BlockPos above = pos.func_177984_a();
            return world.func_175623_d(above) && world.func_175623_d(above.func_177984_a()) && world.func_180495_p(pos).isSideSolid((IBlockAccess)world, pos, EnumFacing.UP);
        }
    }

    private static final class GoToWater
    extends EntityAIBase {
        private final EntityCreature creature;
        private final double speed;
        private double x;
        private double y;
        private double z;

        private GoToWater(EntityCreature creature, double speed) {
            this.creature = creature;
            this.speed = speed;
            this.func_75248_a(1);
        }

        public boolean func_75250_a() {
            if (!this.creature.field_70170_p.func_72935_r() || this.creature.func_70090_H()) {
                return false;
            }
            Vec3d target = this.findWater();
            if (target == null) {
                return false;
            }
            this.x = target.field_72450_a;
            this.y = target.field_72448_b;
            this.z = target.field_72449_c;
            return true;
        }

        public boolean func_75253_b() {
            return !this.creature.func_70661_as().func_75500_f();
        }

        public void func_75249_e() {
            this.creature.func_70661_as().func_75492_a(this.x, this.y, this.z, this.speed);
        }

        @Nullable
        private Vec3d findWater() {
            Random random = this.creature.func_70681_au();
            BlockPos origin = new BlockPos(this.creature.field_70165_t, this.creature.func_174813_aQ().field_72338_b, this.creature.field_70161_v);
            for (int i = 0; i < 10; ++i) {
                BlockPos pos = origin.func_177982_a(random.nextInt(20) - 10, 2 - random.nextInt(8), random.nextInt(20) - 10);
                if (this.creature.field_70170_p.func_180495_p(pos).func_185904_a() != Material.field_151586_h) continue;
                return new Vec3d((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p());
            }
            return null;
        }
    }

    private static final class PlayerTarget
    implements Predicate<EntityPlayer> {
        private final EntityDrowned drowned;

        private PlayerTarget(EntityDrowned drowned) {
            this.drowned = drowned;
        }

        public boolean apply(@Nullable EntityPlayer player) {
            return this.drowned.canAttackTarget((EntityLivingBase)player);
        }
    }

    private static final class TridentAttack
    extends EntityAIAttackRanged {
        private final EntityDrowned drowned;

        private TridentAttack(EntityDrowned drowned, double speed, int interval, float radius) {
            super((IRangedAttackMob)drowned, speed, interval, radius);
            this.drowned = drowned;
        }

        public boolean func_75250_a() {
            return FFDItems.isTridentStack(this.drowned.func_184614_ca()) && super.func_75250_a();
        }

        public void func_75249_e() {
            super.func_75249_e();
            this.drowned.func_184733_a(true);
            this.drowned.func_184598_c(EnumHand.MAIN_HAND);
        }

        public void func_75251_c() {
            super.func_75251_c();
            this.drowned.func_184602_cy();
            this.drowned.func_184733_a(false);
        }
    }

    private static final class DrownedAttack
    extends EntityAIZombieAttack {
        private final EntityDrowned drowned;

        private DrownedAttack(EntityDrowned drowned, double speed, boolean longMemory) {
            super((EntityZombie)drowned, speed, longMemory);
            this.drowned = drowned;
        }

        public boolean func_75250_a() {
            return super.func_75250_a() && this.drowned.canAttackTarget(this.drowned.func_70638_az());
        }

        public boolean func_75253_b() {
            return super.func_75253_b() && this.drowned.canAttackTarget(this.drowned.func_70638_az());
        }
    }

    private static final class DrownedBreakDoor
    extends EntityAIBreakDoor {
        private DrownedBreakDoor(EntityDrowned drowned) {
            super((EntityLiving)drowned);
        }

        public boolean func_75250_a() {
            return this.field_75356_a.func_70661_as() instanceof PathNavigateGround && super.func_75250_a();
        }

        public boolean func_75253_b() {
            return this.field_75356_a.func_70661_as() instanceof PathNavigateGround && super.func_75253_b();
        }
    }
}

