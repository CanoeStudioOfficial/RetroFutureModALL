/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.enchantment.EnchantmentHelper
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityAgeable
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.IEntityLivingData
 *  net.minecraft.entity.MoverType
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAIFollowParent
 *  net.minecraft.entity.ai.EntityAILookIdle
 *  net.minecraft.entity.ai.EntityAIMate
 *  net.minecraft.entity.ai.EntityAIMoveToBlock
 *  net.minecraft.entity.ai.EntityAIPanic
 *  net.minecraft.entity.ai.EntityAITempt
 *  net.minecraft.entity.ai.EntityAIWander
 *  net.minecraft.entity.ai.EntityAIWatchClosest
 *  net.minecraft.entity.ai.attributes.AttributeModifier
 *  net.minecraft.entity.ai.attributes.IAttributeInstance
 *  net.minecraft.entity.monster.EntityPigZombie
 *  net.minecraft.entity.passive.EntityAnimal
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.pathfinding.PathFinder
 *  net.minecraft.pathfinding.PathNavigate
 *  net.minecraft.pathfinding.PathNavigateGround
 *  net.minecraft.pathfinding.PathNodeType
 *  net.minecraft.pathfinding.WalkNodeProcessor
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.DifficultyInstance
 *  net.minecraft.world.EnumDifficulty
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.IShearable
 */
package xy177.farmersfuturedelight.common.entity;

import com.google.common.collect.Sets;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIFollowParent;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.ai.EntityAIMoveToBlock;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.PathFinder;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.pathfinding.WalkNodeProcessor;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.IShearable;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class EntityStrider
extends EntityAnimal
implements IShearable {
    private static final DataParameter<Boolean> SADDLED = EntityDataManager.func_187226_a(EntityStrider.class, (DataSerializer)DataSerializers.field_187198_h);
    private static final DataParameter<Boolean> COLD = EntityDataManager.func_187226_a(EntityStrider.class, (DataSerializer)DataSerializers.field_187198_h);
    private static final DataParameter<Integer> BOOST_TIME = EntityDataManager.func_187226_a(EntityStrider.class, (DataSerializer)DataSerializers.field_187192_b);
    private static final AttributeModifier COLD_SPEED = new AttributeModifier(UUID.fromString("96d4e5bf-502d-4b07-b0f7-c8683ef4adef"), "Strider cold movement", -0.34, 1).func_111168_a(false);
    private ItemStack saddle = ItemStack.field_190927_a;
    private boolean boosting;
    private int boostTicks;
    private int boostDuration;

    public EntityStrider(World world) {
        super(world);
        this.func_70105_a(0.9f, 1.7f);
        this.field_70178_ae = true;
        this.field_70138_W = 1.0f;
        this.func_184644_a(PathNodeType.WATER, -1.0f);
        this.func_184644_a(PathNodeType.LAVA, 0.0f);
        this.func_184644_a(PathNodeType.DAMAGE_FIRE, 0.0f);
        this.func_184644_a(PathNodeType.DANGER_FIRE, 0.0f);
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(SADDLED, (Object)false);
        this.field_70180_af.func_187214_a(COLD, (Object)false);
        this.field_70180_af.func_187214_a(BOOST_TIME, (Object)0);
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(20.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.175);
    }

    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIPanic((EntityCreature)this, 1.65));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAIMate((EntityAnimal)this, 1.0));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new EntityAITempt((EntityCreature)this, 1.4, false, (Set)Sets.newHashSet((Object[])new Item[]{FFDItems.WARPED_FUNGUS, FFDItems.WARPED_FUNGUS_ON_A_STICK})));
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new EntityAIMoveToBlock((EntityCreature)this, 1.0, 8){

            protected boolean func_179488_a(World world, BlockPos pos) {
                return world.func_180495_p(pos).func_185904_a() == Material.field_151587_i && world.func_175623_d(pos.func_177984_a());
            }

            public boolean func_75250_a() {
                return !EntityStrider.this.func_180799_ab() && super.func_75250_a();
            }

            public boolean func_75253_b() {
                return !EntityStrider.this.func_180799_ab() && super.func_75253_b();
            }
        });
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new EntityAIFollowParent((EntityAnimal)this, 1.0));
        this.field_70714_bg.func_75776_a(7, (EntityAIBase)new EntityAIWander((EntityCreature)this, 1.0, 60));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityPlayer.class, 8.0f));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
    }

    protected PathNavigate func_175447_b(World world) {
        return new PathNavigateGround((EntityLiving)this, world){

            protected PathFinder func_179679_a() {
                this.field_179695_a = new WalkNodeProcessor(){

                    public PathNodeType func_186330_a(IBlockAccess blocks, int posX, int posY, int posZ) {
                        PathNodeType type = super.func_186330_a(blocks, posX, posY, posZ);
                        return type == PathNodeType.LAVA ? PathNodeType.WALKABLE : type;
                    }
                };
                this.field_179695_a.func_186317_a(true);
                return new PathFinder(this.field_179695_a);
            }

            protected boolean func_75485_k() {
                return EntityStrider.this.func_180799_ab() || super.func_75485_k();
            }
        };
    }

    public void func_98054_a(boolean baby) {
        this.func_70105_a(baby ? 0.45f : 0.9f, baby ? 0.85f : 1.7f);
        this.func_98055_j(1.0f);
    }

    public float func_70047_e() {
        return this.func_70631_g_() ? 0.4375f : 1.445f;
    }

    public boolean isCold() {
        return (Boolean)this.field_70180_af.func_187225_a(COLD);
    }

    public void setCold(boolean cold) {
        this.field_70180_af.func_187227_b(COLD, (Object)cold);
        IAttributeInstance movement = this.func_110148_a(SharedMonsterAttributes.field_111263_d);
        if (movement == null) {
            return;
        }
        if (cold && !movement.func_180374_a(COLD_SPEED)) {
            movement.func_111121_a(COLD_SPEED);
        } else if (!cold) {
            movement.func_111124_b(COLD_SPEED);
        }
    }

    public boolean isSaddled() {
        return (Boolean)this.field_70180_af.func_187225_a(SADDLED);
    }

    public void equipSaddle(ItemStack stack) {
        this.saddle = stack.func_77946_l();
        if (!this.saddle.func_190926_b()) {
            this.saddle.func_190920_e(1);
        }
        this.field_70180_af.func_187227_b(SADDLED, (Object)(!this.saddle.func_190926_b() ? 1 : 0));
        if (!this.saddle.func_190926_b()) {
            this.func_184185_a(FFDSounds.STRIDER_SADDLE, 0.5f, 1.0f);
        }
    }

    public ItemStack removeSaddle() {
        ItemStack previous = this.saddle;
        this.saddle = ItemStack.field_190927_a;
        this.field_70180_af.func_187227_b(SADDLED, (Object)false);
        return previous;
    }

    public boolean isShearable(ItemStack tool, IBlockAccess blocks, BlockPos pos) {
        return this.isSaddled() && !this.func_184207_aI() && !EnchantmentHelper.func_190938_b((ItemStack)this.saddle);
    }

    public List<ItemStack> onSheared(ItemStack tool, IBlockAccess blocks, BlockPos pos, int fortune) {
        if (this.field_70170_p.field_72995_K || !this.isShearable(tool, blocks, pos)) {
            return Collections.emptyList();
        }
        this.func_184185_a(SoundEvents.field_187763_eJ, 1.0f, 1.0f);
        return Collections.singletonList(this.removeSaddle());
    }

    public void func_70636_d() {
        if (!this.field_70170_p.field_72995_K && !this.func_175446_cd()) {
            boolean warmRider = this.func_184187_bx() instanceof EntityStrider && !((EntityStrider)this.func_184187_bx()).isCold();
            BlockPos pos = new BlockPos((Entity)this);
            this.setCold(!this.func_180799_ab() && this.field_70170_p.func_180495_p(pos).func_185904_a() != Material.field_151587_i && this.field_70170_p.func_180495_p(pos.func_177977_b()).func_185904_a() != Material.field_151587_i && !warmRider);
        }
        super.func_70636_d();
        if (!this.field_70170_p.field_72995_K && this.func_70026_G()) {
            this.func_70097_a(DamageSource.field_76369_e, 1.0f);
        }
        if (this.func_180799_ab()) {
            this.field_70143_R = 0.0f;
            if (this.field_70170_p.field_72995_K && !this.func_184186_bw()) {
                return;
            }
            BlockPos lava = new BlockPos(this.field_70165_t, this.func_174813_aQ().field_72338_b, this.field_70161_v);
            if (this.field_70170_p.func_180495_p(lava.func_177984_a()).func_185904_a() == Material.field_151587_i || this.field_70163_u < (double)lava.func_177956_o() + 0.5) {
                this.field_70159_w *= 0.5;
                this.field_70181_x = this.field_70181_x * 0.5 + 0.05;
                this.field_70179_y *= 0.5;
            } else {
                this.field_70122_E = true;
            }
        }
    }

    public void func_70091_d(MoverType type, double moveX, double moveY, double moveZ) {
        boolean supported = false;
        if (moveY < 0.0 && !this.field_70145_X) {
            BlockPos lava = new BlockPos(this.field_70165_t + moveX, this.func_174813_aQ().field_72338_b - 0.05, this.field_70161_v + moveZ);
            double surface = (double)lava.func_177956_o() + 0.5;
            if (this.field_70170_p.func_180495_p(lava).func_185904_a() == Material.field_151587_i && this.field_70170_p.func_180495_p(lava.func_177984_a()).func_185904_a() != Material.field_151587_i && this.field_70163_u >= surface - 1.0E-4 && this.field_70163_u + moveY <= surface) {
                moveY = surface - this.field_70163_u;
                supported = true;
            }
        }
        super.func_70091_d(type, moveX, moveY, moveZ);
        if (supported) {
            this.field_70122_E = true;
            this.field_70181_x = 0.0;
            this.field_70143_R = 0.0f;
        }
    }

    public boolean func_70027_ad() {
        return false;
    }

    public boolean func_70097_a(DamageSource source, float amount) {
        return !source.func_76347_k() && super.func_70097_a(source, amount);
    }

    public void func_180430_e(float distance, float multiplier) {
        if (!this.func_180799_ab()) {
            super.func_180430_e(distance, multiplier);
        }
    }

    public boolean func_82171_bF() {
        Entity passenger = this.func_184179_bs();
        return this.isSaddled() && passenger instanceof EntityPlayer && (EntityStrider.isSteeringItem(((EntityPlayer)passenger).func_184614_ca()) || EntityStrider.isSteeringItem(((EntityPlayer)passenger).func_184592_cb()));
    }

    private static boolean isSteeringItem(ItemStack stack) {
        ItemStack rod = FFDItems.effectiveStack(FFDItems.WARPED_FUNGUS_ON_A_STICK);
        return !stack.func_190926_b() && !rod.func_190926_b() && stack.func_77973_b() == rod.func_77973_b();
    }

    @Nullable
    public Entity func_184179_bs() {
        return this.func_184188_bt().isEmpty() ? null : (Entity)this.func_184188_bt().get(0);
    }

    protected boolean func_184219_q(Entity passenger) {
        return !this.func_184207_aI() && !this.areEyesInLava();
    }

    private boolean areEyesInLava() {
        return this.field_70170_p.func_180495_p(new BlockPos(this.field_70165_t, this.field_70163_u + (double)this.func_70047_e(), this.field_70161_v)).func_185904_a() == Material.field_151587_i;
    }

    public double func_70042_X() {
        return (this.func_70631_g_() ? 0.65625 : 1.275) + (this.func_184207_aI() ? 0.12 * (double)MathHelper.func_76134_b((float)(this.field_184619_aG * 1.5f)) * 2.0 * (double)Math.min(0.25f, this.field_70721_aZ) : 0.0);
    }

    public void func_191986_a(float strafe, float vertical, float forward) {
        if (this.func_184207_aI() && this.func_82171_bF()) {
            Entity rider = this.func_184179_bs();
            this.field_70126_B = this.field_70177_z = rider.field_70177_z;
            this.field_70125_A = rider.field_70125_A * 0.5f;
            this.func_70101_b(this.field_70177_z, this.field_70125_A);
            this.field_70761_aq = this.field_70177_z;
            this.field_70759_as = this.field_70177_z;
            if (this.boosting && this.boostTicks++ > this.boostDuration) {
                this.boosting = false;
            }
            if (this.func_184186_bw()) {
                float speed = (float)this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111126_e() * (this.isCold() ? 0.35f : 0.55f);
                if (this.boosting) {
                    speed += speed * 1.15f * MathHelper.func_76126_a((float)((float)this.boostTicks / (float)this.boostDuration * (float)Math.PI));
                }
                this.func_70659_e(speed);
                this.travelStrider(0.0f, 0.0f, 1.0f);
            } else {
                this.field_70159_w = 0.0;
                this.field_70181_x = 0.0;
                this.field_70179_y = 0.0;
            }
        } else {
            this.travelStrider(strafe, vertical, forward);
        }
    }

    private void travelStrider(float strafe, float vertical, float forward) {
        if (!this.func_180799_ab()) {
            super.func_191986_a(strafe, vertical, forward);
            return;
        }
        if (this.func_70613_aW() || this.func_184186_bw()) {
            this.func_191958_b(strafe, vertical, forward, this.func_70689_ay());
            this.field_70181_x -= 0.08;
            this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
            this.field_70159_w *= 0.546;
            this.field_70179_y *= 0.546;
            this.field_70181_x *= 0.98;
        }
        this.field_184618_aE = this.field_70721_aZ;
        float movement = Math.min(1.0f, MathHelper.func_76133_a((double)((this.field_70165_t - this.field_70169_q) * (this.field_70165_t - this.field_70169_q) + (this.field_70161_v - this.field_70166_s) * (this.field_70161_v - this.field_70166_s))) * 4.0f);
        this.field_70721_aZ += (movement - this.field_70721_aZ) * 0.4f;
        this.field_184619_aG += this.field_70721_aZ;
    }

    public boolean boost() {
        if (this.boosting) {
            return false;
        }
        this.boosting = true;
        this.boostTicks = 0;
        this.boostDuration = this.field_70146_Z.nextInt(841) + 140;
        this.field_70180_af.func_187227_b(BOOST_TIME, (Object)this.boostDuration);
        return true;
    }

    public void func_184206_a(DataParameter<?> parameter) {
        if (BOOST_TIME.equals(parameter) && this.field_70170_p.field_72995_K) {
            this.boosting = true;
            this.boostTicks = 0;
            this.boostDuration = (Integer)this.field_70180_af.func_187225_a(BOOST_TIME);
        }
        super.func_184206_a(parameter);
    }

    public boolean func_184645_a(EntityPlayer player, EnumHand hand) {
        ItemStack held = player.func_184586_b(hand);
        boolean food = this.func_70877_b(held);
        if (!food && this.isSaddled() && !this.func_184207_aI() && !player.func_70093_af()) {
            if (!this.field_70170_p.field_72995_K) {
                player.func_184220_m((Entity)this);
            }
            return true;
        }
        if (super.func_184645_a(player, hand)) {
            if (food) {
                this.func_184185_a(FFDSounds.STRIDER_EAT, 1.0f, 1.0f + (this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.2f);
            }
            return true;
        }
        if (held.func_77973_b() == Items.field_151141_av && !this.func_70631_g_() && !this.isSaddled()) {
            if (!this.field_70170_p.field_72995_K) {
                this.equipSaddle(held);
                if (!player.field_71075_bZ.field_75098_d) {
                    held.func_190918_g(1);
                }
            }
            return true;
        }
        return false;
    }

    public boolean func_70877_b(ItemStack stack) {
        ItemStack food = FFDItems.effectiveStack(FFDItems.WARPED_FUNGUS);
        return !stack.func_190926_b() && !food.func_190926_b() && ItemStack.func_179545_c((ItemStack)stack, (ItemStack)food);
    }

    public EntityAgeable func_90011_a(EntityAgeable partner) {
        return new EntityStrider(this.field_70170_p);
    }

    public float func_180484_a(BlockPos pos) {
        return this.field_70170_p.func_180495_p(pos).func_185904_a() == Material.field_151587_i ? 10.0f : (this.func_180799_ab() ? Float.NEGATIVE_INFINITY : 0.0f);
    }

    public boolean func_70601_bi() {
        BlockPos surface = new BlockPos((Entity)this);
        while (this.field_70170_p.func_180495_p(surface).func_185904_a() == Material.field_151587_i) {
            surface = surface.func_177984_a();
        }
        return this.field_70170_p.func_175623_d(surface) && this.field_70170_p.func_72917_a(this.func_174813_aQ(), (Entity)this);
    }

    public IEntityLivingData func_180482_a(DifficultyInstance difficulty, @Nullable IEntityLivingData data) {
        if (data instanceof SpawnData && this.field_70146_Z.nextFloat() < 0.5f) {
            this.func_70873_a(-24000);
        }
        if (!this.func_70631_g_() && this.field_70146_Z.nextInt(30) == 0 && this.field_70170_p.func_175659_aa() != EnumDifficulty.PEACEFUL) {
            EntityPigZombie rider = new EntityPigZombie(this.field_70170_p);
            rider.func_82149_j((Entity)this);
            rider.func_180482_a(difficulty, null);
            rider.func_184611_a(EnumHand.MAIN_HAND, FFDItems.effectiveStack(FFDItems.WARPED_FUNGUS_ON_A_STICK));
            this.equipSaddle(new ItemStack(Items.field_151141_av));
            this.field_70170_p.func_72838_d((Entity)rider);
            rider.func_184205_a((Entity)this, true);
        } else if (!this.func_70631_g_() && this.field_70146_Z.nextInt(10) == 0) {
            EntityStrider child = new EntityStrider(this.field_70170_p);
            child.func_70873_a(-24000);
            child.func_82149_j((Entity)this);
            this.field_70170_p.func_72838_d((Entity)child);
            child.func_184205_a((Entity)this, true);
        }
        super.func_180482_a(difficulty, data);
        return data == null ? new SpawnData() : data;
    }

    protected void func_82160_b(boolean recentlyHit, int looting) {
        super.func_82160_b(recentlyHit, looting);
        if (!this.saddle.func_190926_b()) {
            this.func_70099_a(this.removeSaddle(), 0.0f);
        }
    }

    protected void func_184610_a(boolean recentlyHit, int looting, DamageSource source) {
        if (!this.func_70631_g_()) {
            super.func_184610_a(recentlyHit, looting, source);
        }
    }

    protected SoundEvent func_184639_G() {
        return FFDSounds.STRIDER_AMBIENT;
    }

    protected SoundEvent func_184601_bQ(DamageSource source) {
        return FFDSounds.STRIDER_HURT;
    }

    protected SoundEvent func_184615_bR() {
        return FFDSounds.STRIDER_DEATH;
    }

    protected void func_180429_a(BlockPos pos, Block block) {
        this.func_184185_a(this.func_180799_ab() ? FFDSounds.STRIDER_STEP_LAVA : FFDSounds.STRIDER_STEP, 1.0f, 1.0f);
    }

    protected ResourceLocation func_184647_J() {
        return new ResourceLocation("farmers_future_delight", "entities/strider");
    }

    public void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74757_a("Saddle", this.isSaddled());
        compound.func_74757_a("Suffocating", this.isCold());
        if (!this.saddle.func_190926_b()) {
            compound.func_74782_a("SaddleItem", (NBTBase)this.saddle.func_77955_b(new NBTTagCompound()));
        }
    }

    public void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.saddle = compound.func_150297_b("SaddleItem", 10) ? new ItemStack(compound.func_74775_l("SaddleItem")) : (compound.func_74767_n("Saddle") ? new ItemStack(Items.field_151141_av) : ItemStack.field_190927_a);
        this.field_70180_af.func_187227_b(SADDLED, (Object)(!this.saddle.func_190926_b() ? 1 : 0));
        this.setCold(compound.func_74767_n("Suffocating"));
    }

    private static final class SpawnData
    implements IEntityLivingData {
        private SpawnData() {
        }
    }
}

