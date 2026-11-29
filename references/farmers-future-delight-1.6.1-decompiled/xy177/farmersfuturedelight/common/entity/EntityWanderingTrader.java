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
 *  net.minecraft.entity.IMerchant
 *  net.minecraft.entity.INpc
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIAvoidEntity
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAILookIdle
 *  net.minecraft.entity.ai.EntityAIMoveTowardsRestriction
 *  net.minecraft.entity.ai.EntityAIPanic
 *  net.minecraft.entity.ai.EntityAISwimming
 *  net.minecraft.entity.ai.EntityAIWanderAvoidWater
 *  net.minecraft.entity.ai.EntityAIWatchClosest
 *  net.minecraft.entity.item.EntityXPOrb
 *  net.minecraft.entity.monster.EntityEvoker
 *  net.minecraft.entity.monster.EntityIllusionIllager
 *  net.minecraft.entity.monster.EntityVex
 *  net.minecraft.entity.monster.EntityVindicator
 *  net.minecraft.entity.monster.EntityZombie
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Items
 *  net.minecraft.init.PotionTypes
 *  net.minecraft.inventory.ContainerMerchant
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.pathfinding.PathNavigateGround
 *  net.minecraft.pathfinding.PathNodeType
 *  net.minecraft.potion.PotionType
 *  net.minecraft.potion.PotionUtils
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.village.MerchantRecipe
 *  net.minecraft.village.MerchantRecipeList
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.entity;

import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IMerchant;
import net.minecraft.entity.INpc;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWanderAvoidWater;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.monster.EntityEvoker;
import net.minecraft.entity.monster.EntityIllusionIllager;
import net.minecraft.entity.monster.EntityVex;
import net.minecraft.entity.monster.EntityVindicator;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Items;
import net.minecraft.init.PotionTypes;
import net.minecraft.inventory.ContainerMerchant;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.potion.PotionType;
import net.minecraft.potion.PotionUtils;
import net.minecraft.stats.StatList;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.entity.EntityPillager;
import xy177.farmersfuturedelight.common.registry.FFDMerchantMenus;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.registry.FFDTradeConfiguration;
import xy177.farmersfuturedelight.common.registry.FFDWanderingTraderTrades;

public class EntityWanderingTrader
extends EntityAgeable
implements IMerchant,
INpc {
    private EntityPlayer customer;
    private MerchantRecipeList offers;
    private int despawnDelay;
    private BlockPos wanderTarget;
    private boolean hasTraded;
    private String tradeProfileKey = "";

    public EntityWanderingTrader(World world) {
        super(world);
        this.func_70105_a(0.6f, 1.95f);
        ((PathNavigateGround)this.func_70661_as()).func_179693_d(true);
        ((PathNavigateGround)this.func_70661_as()).func_179688_b(true);
        this.func_184644_a(PathNodeType.DANGER_FIRE, 16.0f);
        this.func_184644_a(PathNodeType.DAMAGE_FIRE, -1.0f);
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(20.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.7);
    }

    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new DrinkGoal());
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new TradeGoal());
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIAvoidEntity((EntityCreature)this, EntityZombie.class, 8.0f, 0.5, 0.5));
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIAvoidEntity((EntityCreature)this, EntityEvoker.class, 12.0f, 0.5, 0.5));
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIAvoidEntity((EntityCreature)this, EntityVindicator.class, 8.0f, 0.5, 0.5));
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIAvoidEntity((EntityCreature)this, EntityVex.class, 8.0f, 0.5, 0.5));
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIAvoidEntity((EntityCreature)this, EntityPillager.class, 15.0f, 0.5, 0.5));
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIAvoidEntity((EntityCreature)this, EntityIllusionIllager.class, 12.0f, 0.5, 0.5));
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIPanic((EntityCreature)this, 0.5));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new WanderTargetGoal());
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new EntityAIMoveTowardsRestriction((EntityCreature)this, 0.35));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAIWanderAvoidWater((EntityCreature)this, 0.35));
        this.field_70714_bg.func_75776_a(9, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityPlayer.class, 3.0f, 1.0f));
        this.field_70714_bg.func_75776_a(10, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityLiving.class, 8.0f));
        this.field_70714_bg.func_75776_a(10, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
    }

    @Nullable
    public EntityAgeable func_90011_a(EntityAgeable mate) {
        return null;
    }

    public boolean func_184652_a(EntityPlayer player) {
        return false;
    }

    protected boolean func_70692_ba() {
        return false;
    }

    public boolean func_184645_a(EntityPlayer player, EnumHand hand) {
        if (player.func_184586_b(hand).func_77973_b() == Items.field_151063_bx || !this.func_70089_S() || this.func_70631_g_() || this.customer != null) {
            return super.func_184645_a(player, hand);
        }
        if (hand == EnumHand.MAIN_HAND) {
            player.func_71029_a(StatList.field_188074_H);
        }
        if (!this.field_70170_p.field_72995_K && !this.func_70934_b(player).isEmpty()) {
            this.func_70932_a_(player);
            player.func_180472_a((IMerchant)this);
        }
        return true;
    }

    public void func_70932_a_(@Nullable EntityPlayer player) {
        this.customer = player;
    }

    @Nullable
    public EntityPlayer func_70931_l_() {
        return this.customer;
    }

    public MerchantRecipeList func_70934_b(EntityPlayer player) {
        if (this.offers == null) {
            this.offers = FFDWanderingTraderTrades.create(this.field_70146_Z);
            FFDTradeConfiguration.applyWanderingTrader(this.offers, 1, this.field_70146_Z, (EntityLivingBase)this);
            this.tradeProfileKey = FFDTradeConfiguration.getWanderingTraderProfileKey();
        }
        return this.offers;
    }

    public void func_70930_a(@Nullable MerchantRecipeList recipes) {
        this.offers = recipes;
    }

    public void func_70933_a(MerchantRecipe recipe) {
        recipe.func_77399_f();
        this.hasTraded = true;
        this.field_70757_a = -this.func_70627_aG();
        this.func_184185_a(FFDSounds.WANDERING_TRADER_YES, this.func_70599_aP(), this.func_70647_i());
        if (!this.field_70170_p.field_72995_K && recipe.func_180322_j()) {
            this.field_70170_p.func_72838_d((Entity)new EntityXPOrb(this.field_70170_p, this.field_70165_t, this.field_70163_u + 0.5, this.field_70161_v, 3 + this.field_70146_Z.nextInt(4)));
        }
        if (this.customer instanceof EntityPlayerMP) {
            FFDMerchantMenus.send((EntityPlayerMP)this.customer);
        }
    }

    public void func_110297_a_(ItemStack stack) {
        if (!this.field_70170_p.field_72995_K && this.field_70757_a > -this.func_70627_aG() + 20) {
            this.field_70757_a = -this.func_70627_aG();
            this.func_184185_a(stack.func_190926_b() ? FFDSounds.WANDERING_TRADER_NO : FFDSounds.WANDERING_TRADER_YES, this.func_70599_aP(), this.func_70647_i());
        }
    }

    public World func_190670_t_() {
        return this.field_70170_p;
    }

    public BlockPos func_190671_u_() {
        return this.func_180425_c();
    }

    public int getDespawnDelay() {
        return this.despawnDelay;
    }

    public void setDespawnDelay(int ticks) {
        this.despawnDelay = ticks;
    }

    public void setWanderTarget(@Nullable BlockPos target) {
        this.wanderTarget = target == null ? null : target.func_185334_h();
    }

    @Nullable
    public BlockPos getWanderTarget() {
        return this.wanderTarget;
    }

    public void func_70636_d() {
        super.func_70636_d();
        if (!this.field_70170_p.field_72995_K && this.despawnDelay > 0 && this.customer == null && --this.despawnDelay == 0) {
            this.func_70106_y();
        }
    }

    public void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74768_a("DespawnDelay", this.despawnDelay);
        compound.func_74757_a("HasTraded", this.hasTraded);
        compound.func_74778_a("TradeProfile", this.tradeProfileKey);
        if (this.offers != null) {
            compound.func_74782_a("Offers", (NBTBase)this.offers.func_77202_a());
        }
        if (this.wanderTarget != null) {
            compound.func_74772_a("WanderTarget", this.wanderTarget.func_177986_g());
        }
    }

    public void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.despawnDelay = compound.func_74762_e("DespawnDelay");
        this.hasTraded = compound.func_74767_n("HasTraded");
        this.offers = compound.func_150297_b("Offers", 10) ? new MerchantRecipeList(compound.func_74775_l("Offers")) : null;
        this.tradeProfileKey = compound.func_74779_i("TradeProfile");
        if (this.offers != null) {
            for (MerchantRecipe recipe : this.offers) {
                this.hasTraded |= recipe.func_180321_e() > 0;
            }
        }
        if (this.offers != null && !this.hasTraded && FFDTradeConfiguration.shouldUpdateExistingUntradedVillagers() && !this.tradeProfileKey.equals(FFDTradeConfiguration.getWanderingTraderProfileKey())) {
            this.offers = null;
        }
        this.wanderTarget = compound.func_150297_b("WanderTarget", 99) ? BlockPos.func_177969_a((long)compound.func_74763_f("WanderTarget")) : null;
        this.func_70873_a(Math.max(0, this.func_70874_b()));
    }

    protected SoundEvent func_184639_G() {
        return this.customer == null ? FFDSounds.WANDERING_TRADER_AMBIENT : FFDSounds.WANDERING_TRADER_TRADE;
    }

    protected SoundEvent func_184601_bQ(DamageSource damage) {
        return FFDSounds.WANDERING_TRADER_HURT;
    }

    protected SoundEvent func_184615_bR() {
        return FFDSounds.WANDERING_TRADER_DEATH;
    }

    public void func_70645_a(DamageSource source) {
        super.func_70645_a(source);
        this.func_70932_a_(null);
    }

    protected void func_184584_a(ItemStack stack, int particleCount) {
        if (stack.func_77973_b() == Items.field_151117_aB || stack.func_77973_b() == Items.field_151068_bn) {
            this.func_184185_a(stack.func_77973_b() == Items.field_151117_aB ? FFDSounds.WANDERING_TRADER_DRINK_MILK : FFDSounds.WANDERING_TRADER_DRINK_POTION, 0.5f, 0.9f + this.field_70146_Z.nextFloat() * 0.1f);
        } else {
            super.func_184584_a(stack, particleCount);
        }
    }

    private final class WanderTargetGoal
    extends EntityAIBase {
        private WanderTargetGoal() {
            this.func_75248_a(1);
        }

        public boolean func_75250_a() {
            return EntityWanderingTrader.this.wanderTarget != null && EntityWanderingTrader.this.func_174831_c(EntityWanderingTrader.this.wanderTarget) >= 4.0;
        }

        public void func_75246_d() {
            BlockPos position;
            if (EntityWanderingTrader.this.wanderTarget == null || !EntityWanderingTrader.this.func_70661_as().func_75500_f()) {
                return;
            }
            Vec3d target = new Vec3d((Vec3i)EntityWanderingTrader.this.wanderTarget);
            if (EntityWanderingTrader.this.func_174831_c(EntityWanderingTrader.this.wanderTarget) >= 100.0) {
                target = target.func_178788_d(EntityWanderingTrader.this.func_174791_d()).func_72432_b().func_186678_a(10.0).func_178787_e(EntityWanderingTrader.this.func_174791_d());
            }
            if (EntityWanderingTrader.this.field_70170_p.func_175667_e(position = new BlockPos(target))) {
                EntityWanderingTrader.this.func_70661_as().func_75492_a(target.field_72450_a, target.field_72448_b, target.field_72449_c, 0.35);
            }
        }

        public void func_75251_c() {
            EntityWanderingTrader.this.setWanderTarget(null);
            EntityWanderingTrader.this.func_70661_as().func_75499_g();
        }
    }

    private final class DrinkGoal
    extends EntityAIBase {
        private boolean milk;
        private boolean wasInvisible;

        private DrinkGoal() {
        }

        public boolean func_75250_a() {
            return EntityWanderingTrader.this.field_70170_p.func_72935_r() == EntityWanderingTrader.this.func_82150_aj();
        }

        public void func_75249_e() {
            this.milk = EntityWanderingTrader.this.field_70170_p.func_72935_r();
            this.wasInvisible = EntityWanderingTrader.this.func_82150_aj();
            EntityWanderingTrader.this.func_184611_a(EnumHand.MAIN_HAND, this.milk ? new ItemStack(Items.field_151117_aB) : PotionUtils.func_185188_a((ItemStack)new ItemStack((Item)Items.field_151068_bn), (PotionType)PotionTypes.field_185236_h));
            EntityWanderingTrader.this.func_184598_c(EnumHand.MAIN_HAND);
        }

        public boolean func_75253_b() {
            return EntityWanderingTrader.this.func_184587_cr();
        }

        public void func_75251_c() {
            EntityWanderingTrader.this.func_184602_cy();
            EntityWanderingTrader.this.func_184611_a(EnumHand.MAIN_HAND, ItemStack.field_190927_a);
            if (this.wasInvisible != EntityWanderingTrader.this.func_82150_aj()) {
                EntityWanderingTrader.this.func_184185_a(EntityWanderingTrader.this.func_82150_aj() ? FFDSounds.WANDERING_TRADER_DISAPPEARED : FFDSounds.WANDERING_TRADER_REAPPEARED, 1.0f, 0.9f + EntityWanderingTrader.this.field_70146_Z.nextFloat() * 0.2f);
            }
        }
    }

    private final class TradeGoal
    extends EntityAIBase {
        private TradeGoal() {
            this.func_75248_a(3);
        }

        public boolean func_75250_a() {
            return EntityWanderingTrader.this.func_70089_S() && !EntityWanderingTrader.this.func_70090_H() && EntityWanderingTrader.this.field_70122_E && !EntityWanderingTrader.this.field_70133_I && EntityWanderingTrader.this.customer != null && EntityWanderingTrader.this.customer.func_70089_S() && ((EntityWanderingTrader)EntityWanderingTrader.this).customer.field_70170_p == EntityWanderingTrader.this.field_70170_p && EntityWanderingTrader.this.func_70068_e((Entity)EntityWanderingTrader.this.customer) <= 16.0 && ((EntityWanderingTrader)EntityWanderingTrader.this).customer.field_71070_bA instanceof ContainerMerchant;
        }

        public void func_75249_e() {
            EntityWanderingTrader.this.func_70661_as().func_75499_g();
        }

        public void func_75246_d() {
            if (EntityWanderingTrader.this.customer != null) {
                EntityWanderingTrader.this.func_70671_ap().func_75651_a((Entity)EntityWanderingTrader.this.customer, 10.0f, (float)EntityWanderingTrader.this.func_70646_bf());
            }
        }

        public void func_75251_c() {
            EntityWanderingTrader.this.func_70932_a_(null);
        }
    }
}

