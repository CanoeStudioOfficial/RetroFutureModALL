/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityAgeable
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityList
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLiving$SpawnPlacementType
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.EnumCreatureAttribute
 *  net.minecraft.entity.EnumCreatureType
 *  net.minecraft.entity.IEntityLivingData
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIAttackMelee
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAIFollowParent
 *  net.minecraft.entity.ai.EntityAILookIdle
 *  net.minecraft.entity.ai.EntityAIMate
 *  net.minecraft.entity.ai.EntityAINearestAttackableTarget
 *  net.minecraft.entity.ai.EntityAISwimming
 *  net.minecraft.entity.ai.EntityAIWander
 *  net.minecraft.entity.ai.EntityAIWatchClosest
 *  net.minecraft.entity.ai.RandomPositionGenerator
 *  net.minecraft.entity.monster.EntityCreeper
 *  net.minecraft.entity.monster.IMob
 *  net.minecraft.entity.passive.EntityAnimal
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.MobEffects
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.DifficultyInstance
 *  net.minecraft.world.EnumDifficulty
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldEntitySpawner
 *  net.minecraftforge.fml.common.registry.EntityEntry
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.common.entity;

import com.google.common.base.Predicate;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIFollowParent;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import net.minecraft.world.WorldEntitySpawner;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.entity.EntityZoglin;
import xy177.farmersfuturedelight.common.registry.FFDEntities;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class EntityHoglin
extends EntityAnimal
implements IMob {
    private static final DataParameter<Boolean> IMMUNE_TO_ZOMBIFICATION = EntityDataManager.func_187226_a(EntityHoglin.class, (DataSerializer)DataSerializers.field_187198_h);
    private int attackAnimationRemainingTicks;
    private int timeInOverworld;
    private int pacifiedTicks;
    private int retreatTicks;
    private int attackMemoryTicks;
    private boolean cannotBeHunted;
    private EntityLivingBase retreatTarget;
    private BlockPos nearestRepellent;

    public boolean func_70601_bi() {
        BlockPos pos = this.func_180425_c();
        return this.field_70170_p.func_175659_aa() != EnumDifficulty.PEACEFUL && this.field_70170_p.func_180495_p(pos.func_177977_b()).func_177230_c() != Blocks.field_189878_dg && WorldEntitySpawner.func_180267_a((EntityLiving.SpawnPlacementType)EntityLiving.SpawnPlacementType.ON_GROUND, (World)this.field_70170_p, (BlockPos)pos);
    }

    public EntityHoglin(World world) {
        super(world);
        this.func_70105_a(1.3964844f, 1.4f);
        this.field_70728_aV = 5;
    }

    public boolean isZoglin() {
        return false;
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(IMMUNE_TO_ZOMBIFICATION, (Object)false);
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e);
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(40.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.3);
        this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a(0.6);
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(6.0);
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(16.0);
    }

    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        if (!this.isZoglin()) {
            this.field_70714_bg.func_75776_a(1, (EntityAIBase)new RetreatGoal());
            this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAIMate((EntityAnimal)this, 0.6));
            this.field_70714_bg.func_75776_a(4, (EntityAIBase)new EntityAIFollowParent((EntityAnimal)this, 0.6));
        }
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new AttackGoal());
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new EntityAIWander((EntityCreature)this, 0.4));
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityPlayer.class, 8.0f));
        this.field_70714_bg.func_75776_a(7, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAINearestAttackableTarget<EntityLivingBase>((EntityCreature)this, EntityLivingBase.class, 10, true, false, this::canChooseTarget){

            public boolean func_75250_a() {
                return !EntityHoglin.this.isPacified() && !EntityHoglin.this.func_70880_s() && EntityHoglin.this.retreatTicks == 0 && super.func_75250_a();
            }

            public boolean func_75253_b() {
                return !EntityHoglin.this.isPacified() && !EntityHoglin.this.func_70880_s() && EntityHoglin.this.retreatTicks == 0 && super.func_75253_b();
            }
        });
    }

    private boolean canChooseTarget(@Nullable EntityLivingBase target) {
        if (target == null || !target.func_70089_S() || target == this) {
            return false;
        }
        if (target instanceof EntityPlayer && (this.field_70170_p.func_175659_aa() == EnumDifficulty.PEACEFUL || ((EntityPlayer)target).func_184812_l_() || ((EntityPlayer)target).func_175149_v())) {
            return false;
        }
        return this.isZoglin() ? !(target instanceof EntityZoglin || target instanceof EntityCreeper || target.func_184191_r((Entity)this)) : target instanceof EntityPlayer;
    }

    public boolean isCreatureType(EnumCreatureType type, boolean forSpawnCount) {
        return type == EnumCreatureType.MONSTER;
    }

    public void func_98054_a(boolean child) {
        this.func_70105_a(child ? 0.75f : 1.3964844f, child ? 0.85f : 1.4f);
        this.func_98055_j(1.0f);
    }

    public float func_70047_e() {
        return this.func_70631_g_() ? 0.625f : 1.19f;
    }

    public void func_70873_a(int age) {
        super.func_70873_a(age);
        if (this.func_110148_a(SharedMonsterAttributes.field_111264_e) != null) {
            this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(this.func_70631_g_() ? 0.5 : 6.0);
        }
        this.field_70728_aV = this.func_70631_g_() && !this.isZoglin() ? 3 : 5;
    }

    public void func_70636_d() {
        int previousAge = this.func_70874_b();
        super.func_70636_d();
        if (this.isZoglin() && previousAge < 0 && !this.field_70170_p.field_72995_K) {
            this.func_70873_a(previousAge);
        }
        if (this.attackAnimationRemainingTicks > 0) {
            --this.attackAnimationRemainingTicks;
        }
        if (!this.field_70170_p.field_72995_K && this.isZoglin() && this.field_70170_p.func_175659_aa() == EnumDifficulty.PEACEFUL) {
            this.func_70106_y();
        }
    }

    protected void func_70619_bc() {
        if (!this.isZoglin()) {
            if (this.pacifiedTicks > 0) {
                --this.pacifiedTicks;
            }
            if (this.retreatTicks > 0) {
                --this.retreatTicks;
            }
            if (this.field_70173_aa % 20 == 0) {
                this.findRepellent();
            }
            if (this.nearestRepellent != null) {
                this.pacifiedTicks = 200;
            }
            if (this.isPacified() || this.func_70880_s() || this.retreatTicks > 0) {
                this.func_70624_b(null);
            }
            if (this.isConverting()) {
                if (++this.timeInOverworld > 300) {
                    this.finishConversion();
                }
            } else {
                this.timeInOverworld = 0;
            }
        }
        if (this.attackMemoryTicks > 0 && --this.attackMemoryTicks == 0) {
            this.func_70624_b(null);
        }
        super.func_70619_bc();
    }

    public boolean isPacified() {
        return !this.isZoglin() && this.pacifiedTicks > 0;
    }

    public boolean isConverting() {
        return !this.isZoglin() && (Boolean)this.field_70180_af.func_187225_a(IMMUNE_TO_ZOMBIFICATION) == false && !this.func_175446_cd() && this.field_70170_p.field_73011_w.getDimension() != -1;
    }

    public void setImmuneToZombification(boolean immune) {
        this.field_70180_af.func_187227_b(IMMUNE_TO_ZOMBIFICATION, (Object)immune);
    }

    public boolean canBeHunted() {
        return !this.isZoglin() && !this.func_70631_g_() && !this.cannotBeHunted;
    }

    private void findRepellent() {
        this.nearestRepellent = null;
        double closest = Double.MAX_VALUE;
        BlockPos center = new BlockPos((Entity)this);
        for (BlockPos.MutableBlockPos candidate : BlockPos.func_177975_b((BlockPos)center.func_177982_a(-8, -4, -8), (BlockPos)center.func_177982_a(8, 4, 8))) {
            double distance;
            if (!this.field_70170_p.func_175667_e((BlockPos)candidate)) continue;
            Block block = this.field_70170_p.func_180495_p((BlockPos)candidate).func_177230_c();
            ResourceLocation name = block.getRegistryName();
            if (block != Blocks.field_150427_aO && (name == null || !"warped_fungus".equals(name.func_110623_a()) && !"respawn_anchor".equals(name.func_110623_a())) || !((distance = candidate.func_177951_i((Vec3i)center)) < closest)) continue;
            this.nearestRepellent = candidate.func_185334_h();
            closest = distance;
        }
    }

    private void finishConversion() {
        Entity converted;
        EntityEntry entry = (EntityEntry)ForgeRegistries.ENTITIES.getValue(FFDEntities.ZOGLIN_ID);
        if (entry == null && FFDConfig.zoglinMode == FFDConfig.FeatureMode.AUTO) {
            entry = FFDCompat.getExternalEntityEntry(FFDCompat.Feature.ZOGLIN, "zoglin");
        }
        Entity entity = converted = entry == null ? null : entry.newInstance(this.field_70170_p);
        if (!(converted instanceof EntityLiving)) {
            return;
        }
        EntityLiving replacement = (EntityLiving)converted;
        replacement.func_82149_j((Entity)this);
        replacement.func_94061_f(this.func_175446_cd());
        replacement.func_174810_b(this.func_174814_R());
        replacement.func_184224_h(this.func_190530_aW());
        if (this.func_145818_k_()) {
            replacement.func_96094_a(this.func_95999_t());
            replacement.func_174805_g(this.func_174833_aM());
        }
        if (this.func_104002_bU()) {
            replacement.func_110163_bv();
        }
        NBTTagCompound state = new NBTTagCompound();
        replacement.func_70014_b(state);
        state.func_74757_a("IsBaby", this.func_70631_g_());
        state.func_74768_a("Age", this.func_70631_g_() ? -24000 : 0);
        replacement.func_70037_a(state);
        replacement.func_70690_d(new PotionEffect(MobEffects.field_76431_k, 200));
        if (!this.field_70170_p.func_72838_d((Entity)replacement)) {
            return;
        }
        if (this.func_110167_bD()) {
            replacement.func_110162_b(this.func_110166_bE(), true);
        }
        for (Entity passenger : new ArrayList(this.func_184188_bt())) {
            passenger.func_184205_a((Entity)replacement, true);
        }
        this.func_184185_a(FFDSounds.HOGLIN_CONVERTED_TO_ZOMBIFIED, 1.0f, 1.0f);
        this.func_70106_y();
    }

    /*
     * Unable to fully structure code
     */
    public boolean func_70652_k(Entity target) {
        if (!(target instanceof EntityLivingBase)) {
            return false;
        }
        this.attackAnimationRemainingTicks = 10;
        this.field_70170_p.func_72960_a((Entity)this, (byte)4);
        this.func_184185_a(this.isZoglin() != false ? FFDSounds.ZOGLIN_ATTACK : FFDSounds.HOGLIN_ATTACK, 1.0f, 1.0f);
        damage = (float)this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
        if (!this.func_70631_g_() && (int)damage > 0) {
            damage = damage / 2.0f + (float)this.field_70146_Z.nextInt((int)damage);
        }
        if (!(defender = (EntityLivingBase)target).func_184585_cz()) ** GOTO lbl-1000
        v0 = new Vec3d(this.field_70165_t - target.field_70165_t, 0.0, this.field_70161_v - target.field_70161_v);
        if (v0.func_72432_b().func_72430_b(defender.func_70040_Z()) > 0.0) {
            v1 = true;
        } else lbl-1000:
        // 2 sources

        {
            v1 = false;
        }
        blocked = v1;
        hit = target.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)this), damage);
        if (hit) {
            this.func_174815_a((EntityLivingBase)this, target);
            if (!this.func_70631_g_()) {
                this.throwTarget((EntityLivingBase)target);
            }
        } else if (blocked && !this.func_70631_g_() && !defender.func_190530_aW()) {
            this.throwTarget(defender);
        }
        if (!this.isZoglin() && !this.func_70631_g_() && EntityHoglin.isPiglin(target)) {
            herd = this.field_70170_p.func_175647_a(EntityHoglin.class, this.func_174813_aQ().func_186662_g(16.0), (Predicate)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$attackEntityAsMob$0(xy177.farmersfuturedelight.common.entity.EntityHoglin ), (Lxy177/farmersfuturedelight/common/entity/EntityHoglin;)Z)((EntityHoglin)this));
            piglins = this.field_70170_p.func_175647_a(EntityLiving.class, this.func_174813_aQ().func_186662_g(16.0), (Predicate)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$attackEntityAsMob$1(net.minecraft.entity.EntityLiving ), (Lnet/minecraft/entity/EntityLiving;)Z)((EntityHoglin)this)).size();
            if (piglins > herd.size()) {
                for (EntityHoglin nearby : herd) {
                    nearby.retreatTarget = (EntityLivingBase)target;
                    nearby.retreatTicks = 100 + nearby.field_70146_Z.nextInt(301);
                    nearby.func_70624_b(null);
                }
            }
        }
        return hit;
    }

    private static boolean isPiglin(Entity entity) {
        ResourceLocation id = EntityList.func_191301_a((Entity)entity);
        return id != null && "piglin".equals(id.func_110623_a());
    }

    private void throwTarget(EntityLivingBase target) {
        double power = 1.0 - target.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111126_e();
        if (power <= 0.0) {
            return;
        }
        float angle = this.field_70146_Z.nextInt(21) - 10;
        Vec3d direction = new Vec3d(target.field_70165_t - this.field_70165_t, 0.0, target.field_70161_v - this.field_70161_v).func_72432_b().func_186678_a(power * (double)(this.field_70146_Z.nextFloat() * 0.5f + 0.2f)).func_178785_b(angle);
        target.func_70024_g(direction.field_72450_a, power * (double)this.field_70146_Z.nextFloat() * 0.5, direction.field_72449_c);
        target.field_70133_I = true;
    }

    public boolean func_70097_a(DamageSource source, float amount) {
        boolean hurt = super.func_70097_a(source, amount);
        if (!hurt || this.field_70170_p.field_72995_K || !(source.func_76346_g() instanceof EntityLivingBase)) {
            return hurt;
        }
        EntityLivingBase attacker = (EntityLivingBase)source.func_76346_g();
        if (attacker == this || !this.isZoglin() && attacker instanceof EntityHoglin && !((EntityHoglin)attacker).isZoglin() || attacker instanceof EntityPlayer && !this.canChooseTarget(attacker)) {
            return hurt;
        }
        this.pacifiedTicks = 0;
        this.func_70875_t();
        if (this.func_70631_g_() && !this.isZoglin()) {
            this.retreatTarget = attacker;
            this.retreatTicks = 100 + this.field_70146_Z.nextInt(301);
            this.func_70624_b(null);
        } else if (this.isZoglin() || this.retreatTicks == 0 || !EntityHoglin.isPiglin((Entity)attacker)) {
            this.func_70624_b(attacker);
            this.attackMemoryTicks = 200;
            if (!this.isZoglin()) {
                for (EntityHoglin nearby : this.field_70170_p.func_72872_a(EntityHoglin.class, this.func_174813_aQ().func_186662_g(16.0))) {
                    if (nearby.func_70631_g_() || nearby.isZoglin() || nearby.isPacified() || !nearby.func_70635_at().func_75522_a((Entity)attacker)) continue;
                    nearby.func_70624_b(attacker);
                    nearby.attackMemoryTicks = 200;
                }
            }
        }
        return hurt;
    }

    public void func_70103_a(byte status) {
        if (status == 4) {
            this.attackAnimationRemainingTicks = 10;
        } else {
            super.func_70103_a(status);
        }
    }

    public int getAttackAnimationRemainingTicks() {
        return this.attackAnimationRemainingTicks;
    }

    public boolean func_70877_b(ItemStack stack) {
        ItemStack fungus = FFDItems.effectiveStack(FFDItems.CRIMSON_FUNGUS);
        return !this.isZoglin() && !stack.func_190926_b() && !fungus.func_190926_b() && ItemStack.func_179545_c((ItemStack)stack, (ItemStack)fungus);
    }

    public void func_146082_f(EntityPlayer player) {
        if (!this.isZoglin() && !this.isPacified()) {
            super.func_146082_f(player);
        }
    }

    public boolean func_184645_a(EntityPlayer player, EnumHand hand) {
        boolean food = this.func_70877_b(player.func_184586_b(hand));
        if (food && !this.func_70631_g_() && this.isPacified()) {
            return false;
        }
        boolean handled = super.func_184645_a(player, hand);
        if (handled && food && !this.field_70170_p.field_72995_K) {
            this.func_110163_bv();
        }
        return handled;
    }

    public EntityAgeable func_90011_a(EntityAgeable partner) {
        if (this.isZoglin()) {
            return null;
        }
        EntityHoglin child = new EntityHoglin(this.field_70170_p);
        child.func_110163_bv();
        return child;
    }

    public boolean func_184652_a(EntityPlayer player) {
        return !this.func_110167_bD();
    }

    protected boolean func_70692_ba() {
        return !this.func_104002_bU();
    }

    public EnumCreatureAttribute func_70668_bt() {
        return this.isZoglin() ? EnumCreatureAttribute.UNDEAD : EnumCreatureAttribute.UNDEFINED;
    }

    public SoundCategory func_184176_by() {
        return SoundCategory.HOSTILE;
    }

    protected SoundEvent func_184639_G() {
        if (this.isZoglin()) {
            return this.func_70638_az() == null ? FFDSounds.ZOGLIN_AMBIENT : FFDSounds.ZOGLIN_ANGRY;
        }
        if (this.retreatTicks > 0 || this.nearestRepellent != null || this.isConverting()) {
            return FFDSounds.HOGLIN_RETREAT;
        }
        return this.func_70638_az() == null ? FFDSounds.HOGLIN_AMBIENT : FFDSounds.HOGLIN_ANGRY;
    }

    protected SoundEvent func_184601_bQ(DamageSource source) {
        return this.isZoglin() ? FFDSounds.ZOGLIN_HURT : FFDSounds.HOGLIN_HURT;
    }

    protected SoundEvent func_184615_bR() {
        return this.isZoglin() ? FFDSounds.ZOGLIN_DEATH : FFDSounds.HOGLIN_DEATH;
    }

    protected void func_180429_a(BlockPos pos, Block block) {
        this.func_184185_a(this.isZoglin() ? FFDSounds.ZOGLIN_STEP : FFDSounds.HOGLIN_STEP, 0.15f, 1.0f);
    }

    @Nullable
    protected ResourceLocation func_184647_J() {
        return new ResourceLocation("farmers_future_delight", "entities/" + (this.isZoglin() ? "zoglin" : "hoglin"));
    }

    protected boolean func_146066_aG() {
        return true;
    }

    protected int func_70693_a(EntityPlayer player) {
        return this.func_70631_g_() && !this.isZoglin() ? 3 : 5;
    }

    protected void func_184610_a(boolean wasRecentlyHit, int lootingModifier, DamageSource source) {
        if (!this.func_70631_g_() || this.isZoglin()) {
            super.func_184610_a(wasRecentlyHit, lootingModifier, source);
        }
    }

    public IEntityLivingData func_180482_a(DifficultyInstance difficulty, @Nullable IEntityLivingData data) {
        IEntityLivingData result = super.func_180482_a(difficulty, data);
        if (this.field_70146_Z.nextFloat() < 0.2f) {
            this.func_70873_a(-24000);
        }
        return result;
    }

    public void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74757_a("IsImmuneToZombification", ((Boolean)this.field_70180_af.func_187225_a(IMMUNE_TO_ZOMBIFICATION)).booleanValue());
        compound.func_74768_a("TimeInOverworld", this.timeInOverworld);
        compound.func_74757_a("CannotBeHunted", this.cannotBeHunted);
        if (this.isZoglin()) {
            compound.func_74757_a("IsBaby", this.func_70631_g_());
        }
    }

    public void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.setImmuneToZombification(compound.func_74767_n("IsImmuneToZombification"));
        this.timeInOverworld = compound.func_74762_e("TimeInOverworld");
        this.cannotBeHunted = compound.func_74767_n("CannotBeHunted");
        if (this.isZoglin()) {
            this.func_70873_a(compound.func_74767_n("IsBaby") ? -24000 : 0);
        }
    }

    private /* synthetic */ boolean lambda$attackEntityAsMob$1(EntityLiving nearby) {
        return EntityHoglin.isPiglin((Entity)nearby) && !nearby.func_70631_g_() && this.func_70635_at().func_75522_a((Entity)nearby);
    }

    private /* synthetic */ boolean lambda$attackEntityAsMob$0(EntityHoglin nearby) {
        return !nearby.isZoglin() && !nearby.func_70631_g_() && this.func_70635_at().func_75522_a((Entity)nearby);
    }

    private final class RetreatGoal
    extends EntityAIBase {
        private Vec3d destination;

        private RetreatGoal() {
            this.func_75248_a(1);
        }

        public boolean func_75250_a() {
            Vec3d danger;
            Vec3d vec3d = EntityHoglin.this.retreatTicks > 0 && EntityHoglin.this.retreatTarget != null ? EntityHoglin.this.retreatTarget.func_174791_d() : (danger = EntityHoglin.this.nearestRepellent == null ? null : new Vec3d((Vec3i)EntityHoglin.this.nearestRepellent));
            if (danger == null || EntityHoglin.this.func_70092_e(danger.field_72450_a, danger.field_72448_b, danger.field_72449_c) > 225.0) {
                return false;
            }
            this.destination = RandomPositionGenerator.func_75461_b((EntityCreature)EntityHoglin.this, (int)16, (int)7, (Vec3d)danger);
            return this.destination != null;
        }

        public void func_75249_e() {
            EntityHoglin.this.func_70624_b(null);
            EntityHoglin.this.func_70661_as().func_75492_a(this.destination.field_72450_a, this.destination.field_72448_b, this.destination.field_72449_c, EntityHoglin.this.retreatTicks > 0 ? 1.3 : 1.0);
        }

        public boolean func_75253_b() {
            return !EntityHoglin.this.func_70661_as().func_75500_f() && (EntityHoglin.this.retreatTicks > 0 || EntityHoglin.this.nearestRepellent != null);
        }
    }

    private final class AttackGoal
    extends EntityAIAttackMelee {
        private AttackGoal() {
            super((EntityCreature)EntityHoglin.this, 1.0, true);
        }

        public boolean func_75250_a() {
            return !EntityHoglin.this.isPacified() && !EntityHoglin.this.func_70880_s() && EntityHoglin.this.retreatTicks == 0 && super.func_75250_a();
        }

        protected void func_190102_a(EntityLivingBase target, double distance) {
            if (distance <= this.func_179512_a(target) && this.field_75439_d <= 0) {
                this.field_75439_d = EntityHoglin.this.func_70631_g_() ? 15 : 40;
                EntityHoglin.this.func_70652_k((Entity)target);
            }
        }
    }
}

