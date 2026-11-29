/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityAgeable
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.IEntityLivingData
 *  net.minecraft.entity.MoverType
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIAttackMelee
 *  net.minecraft.entity.ai.EntityAIAvoidEntity
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAIHurtByTarget
 *  net.minecraft.entity.ai.EntityAILookIdle
 *  net.minecraft.entity.ai.EntityAIWatchClosest
 *  net.minecraft.entity.ai.EntityLookHelper
 *  net.minecraft.entity.ai.EntityMoveHelper
 *  net.minecraft.entity.ai.EntityMoveHelper$Action
 *  net.minecraft.entity.ai.RandomPositionGenerator
 *  net.minecraft.entity.item.EntityBoat
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.monster.EntityGuardian
 *  net.minecraft.entity.passive.IAnimals
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.pathfinding.PathNavigate
 *  net.minecraft.pathfinding.PathNavigateSwimmer
 *  net.minecraft.pathfinding.PathNodeType
 *  net.minecraft.potion.Potion
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.DifficultyInstance
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 */
package xy177.farmersfuturedelight.common.entity;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.EntityLookHelper;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.entity.passive.IAnimals;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.PathNavigateSwimmer;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import xy177.farmersfuturedelight.common.FFDEntityLootTables;
import xy177.farmersfuturedelight.common.entity.FFDAgeLock;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDEntities;
import xy177.farmersfuturedelight.common.registry.FFDPotions;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.worldgen.FFDOceanStructureLocator;
import xy177.farmersfuturedelight.core.FFDGameplayHooks;

public class EntityDolphin
extends EntityAgeable
implements IAnimals {
    private static final int MAX_AIR = 4800;
    private static final DataParameter<BlockPos> TREASURE_POS = EntityDataManager.func_187226_a(EntityDolphin.class, (DataSerializer)DataSerializers.field_187200_j);
    private static final DataParameter<Boolean> GOT_FISH = EntityDataManager.func_187226_a(EntityDolphin.class, (DataSerializer)DataSerializers.field_187198_h);
    private static final DataParameter<Integer> MOISTNESS = EntityDataManager.func_187226_a(EntityDolphin.class, (DataSerializer)DataSerializers.field_187192_b);
    private int playCooldown;

    public EntityDolphin(World world) {
        super(world);
        this.func_70105_a(0.9f, 0.6f);
        this.func_184644_a(PathNodeType.WATER, 0.0f);
        this.field_70765_h = new DolphinMoveHelper(this);
        ObfuscationReflectionHelper.setPrivateValue(EntityLiving.class, (Object)((Object)this), (Object)((Object)new DolphinLookHelper(this)), (String)"field_70749_g");
        this.func_98053_h(true);
    }

    @Nullable
    public EntityAgeable func_90011_a(EntityAgeable ageable) {
        return new EntityDolphin(this.field_70170_p);
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(TREASURE_POS, (Object)BlockPos.field_177992_a);
        this.field_70180_af.func_187214_a(GOT_FISH, (Object)false);
        this.field_70180_af.func_187214_a(MOISTNESS, (Object)2400);
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(10.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(1.2);
        this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e);
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(3.0);
    }

    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new DolphinBreathGoal(this));
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new DolphinFindWaterGoal(this));
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new DolphinTreasureGoal(this));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new DolphinSwimWithPlayerGoal(this, 4.0));
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new DolphinSwimGoal(this, 1.0, 10));
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityPlayer.class, 6.0f));
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new DolphinJumpGoal(this, 10));
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new EntityAIAttackMelee((EntityCreature)this, 1.2, true));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new DolphinPlayGoal(this));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new DolphinFollowBoatGoal(this));
        this.field_70714_bg.func_75776_a(9, (EntityAIBase)new EntityAIAvoidEntity((EntityCreature)this, EntityGuardian.class, 8.0f, 1.0, 1.0));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, true, new Class[]{EntityGuardian.class}));
    }

    protected PathNavigate func_175447_b(World world) {
        return new PathNavigateSwimmer((EntityLiving)this, world);
    }

    public void func_191986_a(float strafe, float vertical, float forward) {
        if (this.func_70613_aW() && this.func_70090_H()) {
            this.func_191958_b(strafe, vertical, forward, this.func_70689_ay());
            this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
            this.field_70159_w *= 0.9;
            this.field_70181_x *= 0.9;
            this.field_70179_y *= 0.9;
            if (this.func_70638_az() == null) {
                this.field_70181_x -= 0.005;
            }
        } else {
            super.func_191986_a(strafe, vertical, forward);
        }
    }

    public void func_70636_d() {
        super.func_70636_d();
        if (!FFDGameplayHooks.isSubmergedForBreathing((EntityLivingBase)this, Material.field_151586_h)) {
            this.func_70050_g(4800);
        }
        if (this.func_70026_G()) {
            this.setMoistness(2400);
        } else {
            this.setMoistness(this.getMoistness() - 1);
            if (this.getMoistness() <= 0) {
                this.func_70097_a(DamageSource.field_76369_e, 1.0f);
            }
            if (this.field_70122_E) {
                this.field_70181_x += 0.5;
                this.field_70159_w += (double)((this.field_70146_Z.nextFloat() * 2.0f - 1.0f) * 0.2f);
                this.field_70179_y += (double)((this.field_70146_Z.nextFloat() * 2.0f - 1.0f) * 0.2f);
                this.field_70177_z = this.field_70146_Z.nextFloat() * 360.0f;
                this.field_70122_E = false;
                this.field_70160_al = true;
            }
        }
        if (this.field_70170_p.field_72995_K && this.func_70090_H() && this.field_70159_w * this.field_70159_w + this.field_70181_x * this.field_70181_x + this.field_70179_y * this.field_70179_y > 0.03) {
            Vec3d look = this.func_70676_i(0.0f);
            float sideX = MathHelper.func_76134_b((float)(this.field_70177_z * ((float)Math.PI / 180))) * 0.3f;
            float sideZ = MathHelper.func_76126_a((float)(this.field_70177_z * ((float)Math.PI / 180))) * 0.3f;
            float back = 1.2f - this.field_70146_Z.nextFloat() * 0.7f;
            for (int i = 0; i < 2; ++i) {
                this.field_70170_p.func_175688_a(EnumParticleTypes.WATER_WAKE, this.field_70165_t - look.field_72450_a * (double)back + (double)sideX, this.field_70163_u - look.field_72448_b, this.field_70161_v - look.field_72449_c * (double)back + (double)sideZ, 0.0, 0.0, 0.0, new int[0]);
                this.field_70170_p.func_175688_a(EnumParticleTypes.WATER_WAKE, this.field_70165_t - look.field_72450_a * (double)back - (double)sideX, this.field_70163_u - look.field_72448_b, this.field_70161_v - look.field_72449_c * (double)back - (double)sideZ, 0.0, 0.0, 0.0, new int[0]);
            }
        }
    }

    public boolean func_70648_aU() {
        return false;
    }

    public boolean func_70652_k(Entity entity) {
        if (this.func_70631_g_()) {
            return false;
        }
        boolean attacked = entity.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)this), (float)this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e());
        if (attacked) {
            this.func_174815_a((EntityLivingBase)this, entity);
            this.func_184185_a(FFDSounds.DOLPHIN_ATTACK, 1.0f, 1.0f);
        }
        return attacked;
    }

    public boolean func_184645_a(EntityPlayer player, EnumHand hand) {
        ItemStack held = player.func_184586_b(hand);
        if (EntityDolphin.isFish(held)) {
            if (this.func_70631_g_() && FFDAgeLock.isLocked((EntityLivingBase)this)) {
                return false;
            }
            this.func_184185_a(FFDSounds.DOLPHIN_EAT, 1.0f, 1.0f);
            if (this.func_70631_g_()) {
                this.func_175501_a((int)((float)(-this.func_70874_b() / 20) * 0.1f), true);
            } else {
                this.setGotFish(true);
            }
            if (!player.field_71075_bZ.field_75098_d) {
                held.func_190918_g(1);
            }
            return true;
        }
        return super.func_184645_a(player, hand);
    }

    public boolean func_70601_bi() {
        BlockPos pos = new BlockPos((Entity)this);
        return FFDEntities.isLocalDolphinEnabled() && pos.func_177956_o() > 45 && pos.func_177956_o() < this.field_70170_p.func_181545_F() && this.field_70170_p.func_180495_p(pos).func_185904_a() == Material.field_151586_h && this.field_70170_p.func_180495_p(pos.func_177984_a()).func_185904_a() == Material.field_151586_h && this.func_70058_J();
    }

    public boolean func_70058_J() {
        return this.field_70170_p.func_72917_a(this.func_174813_aQ(), (Entity)this);
    }

    @Nullable
    public IEntityLivingData func_180482_a(DifficultyInstance difficulty, @Nullable IEntityLivingData livingData) {
        DolphinGroupData groupData = livingData instanceof DolphinGroupData ? (DolphinGroupData)livingData : new DolphinGroupData();
        this.func_70050_g(4800);
        this.field_70125_A = 0.0f;
        if (groupData.groupSize > 0 && this.field_70146_Z.nextFloat() <= 0.1f) {
            this.func_70873_a(-24000);
        }
        groupData.groupSize++;
        return super.func_180482_a(difficulty, (IEntityLivingData)groupData);
    }

    public int func_70641_bl() {
        return 2;
    }

    protected ResourceLocation func_184647_J() {
        return FFDEntityLootTables.DOLPHIN;
    }

    protected SoundEvent func_184639_G() {
        return this.func_70090_H() ? FFDSounds.DOLPHIN_AMBIENT_WATER : FFDSounds.DOLPHIN_AMBIENT;
    }

    protected SoundEvent func_184601_bQ(DamageSource source) {
        return FFDSounds.DOLPHIN_HURT;
    }

    protected SoundEvent func_184615_bR() {
        return FFDSounds.DOLPHIN_DEATH;
    }

    protected SoundEvent func_184184_Z() {
        return FFDSounds.DOLPHIN_SWIM;
    }

    protected SoundEvent func_184181_aa() {
        return FFDSounds.DOLPHIN_SPLASH;
    }

    public float func_70047_e() {
        return this.func_70631_g_() ? 0.09375f : 0.3f;
    }

    public void func_98054_a(boolean child) {
        this.func_98055_j(child ? 0.65f : 1.0f);
    }

    public int func_70646_bf() {
        return 1;
    }

    public int func_184649_cE() {
        return 1;
    }

    public boolean func_184652_a(EntityPlayer player) {
        return true;
    }

    public void func_70103_a(byte id) {
        if (id == 38) {
            for (int i = 0; i < 7; ++i) {
                this.field_70170_p.func_175688_a(EnumParticleTypes.VILLAGER_HAPPY, this.field_70165_t + (double)(this.field_70146_Z.nextFloat() * this.field_70130_N * 2.0f) - (double)this.field_70130_N, this.field_70163_u + (double)0.2f + (double)(this.field_70146_Z.nextFloat() * this.field_70131_O), this.field_70161_v + (double)(this.field_70146_Z.nextFloat() * this.field_70130_N * 2.0f) - (double)this.field_70130_N, this.field_70146_Z.nextGaussian() * 0.01, this.field_70146_Z.nextGaussian() * 0.01, this.field_70146_Z.nextGaussian() * 0.01, new int[0]);
            }
        } else {
            super.func_70103_a(id);
        }
    }

    public BlockPos getTreasurePos() {
        return (BlockPos)this.field_70180_af.func_187225_a(TREASURE_POS);
    }

    public void setTreasurePos(BlockPos pos) {
        this.field_70180_af.func_187227_b(TREASURE_POS, (Object)pos);
    }

    public boolean hasFish() {
        return (Boolean)this.field_70180_af.func_187225_a(GOT_FISH);
    }

    public void setGotFish(boolean gotFish) {
        this.field_70180_af.func_187227_b(GOT_FISH, (Object)gotFish);
    }

    public int getMoistness() {
        return (Integer)this.field_70180_af.func_187225_a(MOISTNESS);
    }

    public void setMoistness(int moistness) {
        this.field_70180_af.func_187227_b(MOISTNESS, (Object)moistness);
    }

    public void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        BlockPos treasure = this.getTreasurePos();
        compound.func_74768_a("TreasurePosX", treasure.func_177958_n());
        compound.func_74768_a("TreasurePosY", treasure.func_177956_o());
        compound.func_74768_a("TreasurePosZ", treasure.func_177952_p());
        compound.func_74757_a("GotFish", this.hasFish());
        compound.func_74768_a("Moistness", this.getMoistness());
    }

    public void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.setTreasurePos(new BlockPos(compound.func_74762_e("TreasurePosX"), compound.func_74762_e("TreasurePosY"), compound.func_74762_e("TreasurePosZ")));
        this.setGotFish(compound.func_74767_n("GotFish"));
        this.setMoistness(compound.func_150297_b("Moistness", 99) ? compound.func_74762_e("Moistness") : 2400);
    }

    @Nullable
    public EntityItem throwItem(ItemStack stack) {
        if (stack.func_190926_b()) {
            return null;
        }
        EntityItem item = new EntityItem(this.field_70170_p, this.field_70165_t, this.field_70163_u - 0.3 + (double)this.func_70047_e(), this.field_70161_v, stack);
        item.func_174867_a(40);
        item.func_145799_b(this.func_70005_c_());
        float velocity = 0.3f;
        item.field_70159_w = -MathHelper.func_76126_a((float)(this.field_70177_z * ((float)Math.PI / 180))) * MathHelper.func_76134_b((float)(this.field_70125_A * ((float)Math.PI / 180))) * velocity;
        item.field_70181_x = MathHelper.func_76126_a((float)(this.field_70125_A * ((float)Math.PI / 180))) * velocity * 1.5f;
        item.field_70179_y = MathHelper.func_76134_b((float)(this.field_70177_z * ((float)Math.PI / 180))) * MathHelper.func_76134_b((float)(this.field_70125_A * ((float)Math.PI / 180))) * velocity;
        float angle = this.field_70146_Z.nextFloat() * ((float)Math.PI * 2);
        float spread = 0.02f * this.field_70146_Z.nextFloat();
        item.field_70159_w += (double)(MathHelper.func_76134_b((float)angle) * spread);
        item.field_70179_y += (double)(MathHelper.func_76126_a((float)angle) * spread);
        this.field_70170_p.func_72838_d((Entity)item);
        return item;
    }

    private static boolean isFish(ItemStack stack) {
        return !stack.func_190926_b() && (stack.func_77973_b() == Items.field_151115_aP || stack.func_77973_b() == Items.field_179566_aV);
    }

    private static boolean isWater(World world, BlockPos pos) {
        return world.func_180495_p(pos).func_185904_a() == Material.field_151586_h;
    }

    private static boolean isWaterPath(EntityDolphin dolphin, BlockPos pos) {
        return dolphin.field_70170_p.func_180495_p(pos).func_185904_a() == Material.field_151586_h;
    }

    @Nullable
    private static Vec3d findWaterToward(EntityDolphin dolphin, BlockPos target, int horizontal, int vertical) {
        BlockPos origin = dolphin.func_180425_c();
        Vec3d best = null;
        double bestDistance = origin.func_177951_i((Vec3i)target);
        for (int attempt = 0; attempt < 30; ++attempt) {
            double distance;
            BlockPos candidate = origin.func_177982_a(dolphin.field_70146_Z.nextInt(horizontal * 2 + 1) - horizontal, dolphin.field_70146_Z.nextInt(vertical * 2 + 1) - vertical, dolphin.field_70146_Z.nextInt(horizontal * 2 + 1) - horizontal);
            if (!EntityDolphin.isWater(dolphin.field_70170_p, candidate) || !((distance = candidate.func_177951_i((Vec3i)target)) < bestDistance)) continue;
            bestDistance = distance;
            best = new Vec3d((double)candidate.func_177958_n() + 0.5, (double)candidate.func_177956_o() + 0.5, (double)candidate.func_177952_p() + 0.5);
        }
        return best;
    }

    private static final class DolphinJumpGoal
    extends EntityAIBase {
        private final EntityDolphin dolphin;
        private final int chance;
        private boolean breached;

        private DolphinJumpGoal(EntityDolphin dolphin, int chance) {
            this.dolphin = dolphin;
            this.chance = chance;
            this.func_75248_a(5);
        }

        public boolean func_75250_a() {
            int[] distances;
            if (this.dolphin.field_70146_Z.nextInt(this.chance) != 0) {
                return false;
            }
            EnumFacing facing = this.dolphin.func_174811_aO();
            BlockPos origin = this.dolphin.func_180425_c();
            int x = facing.func_82601_c();
            int z = facing.func_82599_e();
            for (int distance : distances = new int[]{0, 1, 4, 5, 6, 7}) {
                BlockPos water = origin.func_177982_a(x * distance, 0, z * distance);
                if (EntityDolphin.isWater(this.dolphin.field_70170_p, water) && this.dolphin.field_70170_p.func_175623_d(water.func_177984_a()) && this.dolphin.field_70170_p.func_175623_d(water.func_177981_b(2))) continue;
                return false;
            }
            return true;
        }

        public boolean func_75253_b() {
            return !(this.dolphin.field_70181_x * this.dolphin.field_70181_x < 0.03 && this.dolphin.field_70125_A != 0.0f && Math.abs(this.dolphin.field_70125_A) < 10.0f && this.dolphin.func_70090_H() || this.dolphin.field_70122_E);
        }

        public boolean func_75252_g() {
            return false;
        }

        public void func_75249_e() {
            EnumFacing facing = this.dolphin.func_174811_aO();
            this.dolphin.field_70159_w += (double)facing.func_82601_c() * 0.6;
            this.dolphin.field_70181_x += 0.7;
            this.dolphin.field_70179_y += (double)facing.func_82599_e() * 0.6;
            this.dolphin.func_70661_as().func_75499_g();
            this.breached = false;
        }

        public void func_75246_d() {
            boolean alreadyBreached = this.breached;
            if (!alreadyBreached) {
                this.breached = this.dolphin.func_70090_H();
            }
            if (this.breached && !alreadyBreached) {
                this.dolphin.func_184185_a(FFDSounds.DOLPHIN_JUMP, 1.0f, 1.0f);
            }
            if (this.dolphin.field_70181_x * this.dolphin.field_70181_x < 0.03 && this.dolphin.field_70125_A != 0.0f) {
                this.dolphin.field_70125_A = DolphinJumpGoal.limitAngle(this.dolphin.field_70125_A, 0.0f, 0.2f);
            } else if (this.dolphin.field_70159_w * this.dolphin.field_70159_w + this.dolphin.field_70181_x * this.dolphin.field_70181_x + this.dolphin.field_70179_y * this.dolphin.field_70179_y > 1.0E-10) {
                double horizontal = Math.sqrt(this.dolphin.field_70159_w * this.dolphin.field_70159_w + this.dolphin.field_70179_y * this.dolphin.field_70179_y);
                double pitch = Math.atan2(-this.dolphin.field_70181_x, horizontal) * 57.29577951308232;
                this.dolphin.field_70125_A = (float)pitch;
            }
        }

        public void func_75251_c() {
            this.dolphin.field_70125_A = 0.0f;
        }

        private static float limitAngle(float current, float target, float maximum) {
            float difference = MathHelper.func_76142_g((float)(target - current));
            return current + MathHelper.func_76131_a((float)difference, (float)(-maximum), (float)maximum);
        }
    }

    private static final class DolphinFollowBoatGoal
    extends EntityAIBase {
        private final EntityDolphin dolphin;
        private EntityBoat boat;
        private EntityLivingBase passenger;
        private BoatGoal boatGoal;
        private int updateCountdown;

        private DolphinFollowBoatGoal(EntityDolphin dolphin) {
            this.dolphin = dolphin;
            this.func_75248_a(1);
        }

        public boolean func_75250_a() {
            if (this.passenger != null && DolphinFollowBoatGoal.hasMovementInput(this.passenger)) {
                return true;
            }
            List boats = this.dolphin.field_70170_p.func_175647_a(EntityBoat.class, this.dolphin.func_174813_aQ().func_186662_g(5.0), candidate -> candidate != null && candidate.func_70089_S() && candidate.func_184179_bs() instanceof EntityLivingBase && DolphinFollowBoatGoal.hasMovementInput((EntityLivingBase)candidate.func_184179_bs()));
            if (boats.isEmpty()) {
                return false;
            }
            this.boat = (EntityBoat)boats.get(0);
            this.passenger = (EntityLivingBase)this.boat.func_184179_bs();
            return true;
        }

        public boolean func_75253_b() {
            return this.boat != null && this.boat.func_70089_S() && this.passenger != null && this.boat.func_184179_bs() == this.passenger && DolphinFollowBoatGoal.hasMovementInput(this.passenger);
        }

        public void func_75249_e() {
            this.updateCountdown = 0;
            this.boatGoal = BoatGoal.GO_TO_BOAT;
        }

        public void func_75251_c() {
            this.boat = null;
            this.passenger = null;
            this.boatGoal = null;
            this.dolphin.func_70661_as().func_75499_g();
        }

        public void func_75246_d() {
            boolean moving = DolphinFollowBoatGoal.hasMovementInput(this.passenger);
            float acceleration = this.boatGoal == BoatGoal.GO_IN_BOAT_DIRECTION ? (moving ? 0.18f : 0.0f) : 0.135f;
            this.dolphin.func_191958_b(this.dolphin.field_70702_br, this.dolphin.field_70701_bs, this.dolphin.field_191988_bg, acceleration);
            this.dolphin.func_70091_d(MoverType.SELF, this.dolphin.field_70159_w, this.dolphin.field_70181_x, this.dolphin.field_70179_y);
            if (--this.updateCountdown > 0) {
                return;
            }
            this.updateCountdown = 10;
            if (this.boatGoal == BoatGoal.GO_TO_BOAT) {
                BlockPos target = new BlockPos((Entity)this.passenger).func_177972_a(this.passenger.func_174811_aO().func_176734_d()).func_177977_b();
                this.dolphin.func_70661_as().func_75492_a((double)target.func_177958_n(), (double)target.func_177956_o(), (double)target.func_177952_p(), 1.0);
                if (this.dolphin.func_70068_e((Entity)this.passenger) < 16.0) {
                    this.updateCountdown = 0;
                    this.boatGoal = BoatGoal.GO_IN_BOAT_DIRECTION;
                }
            } else {
                BlockPos target = new BlockPos((Entity)this.passenger).func_177967_a(this.passenger.func_174811_aO(), 10).func_177977_b();
                this.dolphin.func_70661_as().func_75492_a((double)target.func_177958_n(), (double)target.func_177956_o(), (double)target.func_177952_p(), 1.0);
                if (this.dolphin.func_70068_e((Entity)this.passenger) > 144.0) {
                    this.updateCountdown = 0;
                    this.boatGoal = BoatGoal.GO_TO_BOAT;
                }
            }
        }

        private static boolean hasMovementInput(EntityLivingBase entity) {
            return entity != null && (Math.abs(entity.field_70702_br) > 0.0f || Math.abs(entity.field_191988_bg) > 0.0f);
        }

        private static enum BoatGoal {
            GO_TO_BOAT,
            GO_IN_BOAT_DIRECTION;

        }
    }

    private static final class DolphinPlayGoal
    extends EntityAIBase {
        private final EntityDolphin dolphin;

        private DolphinPlayGoal(EntityDolphin dolphin) {
            this.dolphin = dolphin;
        }

        public boolean func_75250_a() {
            if (this.dolphin.playCooldown > this.dolphin.field_70173_aa) {
                return false;
            }
            return !this.nearbyItems().isEmpty() || !this.dolphin.func_184582_a(EntityEquipmentSlot.MAINHAND).func_190926_b();
        }

        public void func_75249_e() {
            List<EntityItem> items = this.nearbyItems();
            if (!items.isEmpty()) {
                this.dolphin.func_70661_as().func_75497_a((Entity)items.get(0), 1.2);
                this.dolphin.func_184185_a(FFDSounds.DOLPHIN_PLAY, 1.0f, 1.0f);
            }
            this.dolphin.playCooldown = 0;
        }

        public void func_75246_d() {
            ItemStack held = this.dolphin.func_184582_a(EntityEquipmentSlot.MAINHAND);
            if (!held.func_190926_b()) {
                this.dolphin.throwItem(held);
                this.dolphin.func_184201_a(EntityEquipmentSlot.MAINHAND, ItemStack.field_190927_a);
                return;
            }
            List<EntityItem> items = this.nearbyItems();
            if (items.isEmpty()) {
                return;
            }
            EntityItem item = items.get(0);
            if (this.dolphin.func_70068_e((Entity)item) <= 2.25) {
                this.dolphin.func_184201_a(EntityEquipmentSlot.MAINHAND, item.func_92059_d());
                item.func_70106_y();
            } else {
                this.dolphin.func_70661_as().func_75497_a((Entity)item, 1.2);
            }
        }

        public void func_75251_c() {
            ItemStack held = this.dolphin.func_184582_a(EntityEquipmentSlot.MAINHAND);
            if (!held.func_190926_b()) {
                this.dolphin.throwItem(held);
                this.dolphin.func_184201_a(EntityEquipmentSlot.MAINHAND, ItemStack.field_190927_a);
                this.dolphin.playCooldown = this.dolphin.field_70173_aa + this.dolphin.field_70146_Z.nextInt(100);
            }
        }

        private List<EntityItem> nearbyItems() {
            AxisAlignedBB area = this.dolphin.func_174813_aQ().func_186662_g(8.0);
            return this.dolphin.field_70170_p.func_175647_a(EntityItem.class, area, item -> item != null && !item.func_174874_s() && item.func_70089_S() && item.func_70090_H());
        }
    }

    private static final class DolphinTreasureGoal
    extends EntityAIBase {
        private final EntityDolphin dolphin;
        private boolean failed;

        private DolphinTreasureGoal(EntityDolphin dolphin) {
            this.dolphin = dolphin;
            this.func_75248_a(3);
        }

        public boolean func_75250_a() {
            return this.dolphin.hasFish() && this.dolphin.func_70086_ai() >= 100;
        }

        public boolean func_75253_b() {
            BlockPos treasure = this.dolphin.getTreasurePos();
            return this.dolphin.func_70092_e(treasure.func_177958_n(), this.dolphin.field_70163_u, treasure.func_177952_p()) > 16.0 && !this.failed && this.dolphin.func_70086_ai() >= 100;
        }

        public void func_75249_e() {
            this.failed = false;
            this.dolphin.func_70661_as().func_75499_g();
            BlockPos treasure = FFDOceanStructureLocator.findDolphinTreasure(this.dolphin.field_70170_p, this.dolphin.func_180425_c(), 50);
            if (treasure == null) {
                this.failed = true;
            } else {
                this.dolphin.setTreasurePos(treasure);
                this.dolphin.field_70170_p.func_72960_a((Entity)this.dolphin, (byte)38);
            }
        }

        public void func_75246_d() {
            BlockPos treasure = this.dolphin.getTreasurePos();
            if (this.dolphin.func_70661_as().func_75500_f()) {
                Vec3d target = EntityDolphin.findWaterToward(this.dolphin, treasure, 16, 4);
                if (target == null) {
                    this.failed = true;
                    return;
                }
                this.dolphin.func_70661_as().func_75492_a(target.field_72450_a, target.field_72448_b, target.field_72449_c, 1.3);
            }
            if (this.dolphin.field_70146_Z.nextInt(80) == 0) {
                this.dolphin.field_70170_p.func_72960_a((Entity)this.dolphin, (byte)38);
            }
        }

        public void func_75251_c() {
            BlockPos treasure = this.dolphin.getTreasurePos();
            if (this.failed || this.dolphin.func_70092_e(treasure.func_177958_n(), this.dolphin.field_70163_u, treasure.func_177952_p()) <= 16.0) {
                this.dolphin.setGotFish(false);
            }
        }
    }

    private static final class DolphinSwimWithPlayerGoal
    extends EntityAIBase {
        private final EntityDolphin dolphin;
        private final double speed;
        private EntityPlayer player;

        private DolphinSwimWithPlayerGoal(EntityDolphin dolphin, double speed) {
            this.dolphin = dolphin;
            this.speed = speed;
            this.func_75248_a(3);
        }

        public boolean func_75250_a() {
            this.player = this.dolphin.field_70170_p.func_72890_a((Entity)this.dolphin, 10.0);
            return DolphinSwimWithPlayerGoal.isSwimming(this.player) && this.dolphin.func_70638_az() != this.player;
        }

        public boolean func_75253_b() {
            return DolphinSwimWithPlayerGoal.isSwimming(this.player) && this.dolphin.func_70068_e((Entity)this.player) < 256.0;
        }

        public void func_75249_e() {
            this.applyGrace();
        }

        public void func_75246_d() {
            this.dolphin.func_70671_ap().func_75651_a((Entity)this.player, (float)(this.dolphin.func_184649_cE() + 20), (float)this.dolphin.func_70646_bf());
            if (this.dolphin.func_70068_e((Entity)this.player) < 6.25) {
                this.dolphin.func_70661_as().func_75499_g();
            } else {
                this.dolphin.func_70661_as().func_75497_a((Entity)this.player, this.speed);
            }
            if (DolphinSwimWithPlayerGoal.isSwimming(this.player) && this.player.field_70170_p.field_73012_v.nextInt(6) == 0) {
                this.applyGrace();
            }
        }

        public void func_75251_c() {
            this.player = null;
            this.dolphin.func_70661_as().func_75499_g();
        }

        private void applyGrace() {
            Potion grace = FFDPotions.effectiveDolphinsGrace();
            if (this.player != null && grace != null) {
                this.player.func_70690_d(new PotionEffect(grace, 100));
            }
        }

        private static boolean isSwimming(EntityPlayer player) {
            return player != null && !player.func_175149_v() && (FFDGameplayHooks.isSwimming(player) || !FFDGameplayHooks.isSwimmingSystemEnabled() && player.func_70051_ag() && player.func_70090_H());
        }
    }

    private static final class DolphinSwimGoal
    extends EntityAIBase {
        private final EntityDolphin dolphin;
        private final double speed;
        private final int chance;
        private Vec3d target;

        private DolphinSwimGoal(EntityDolphin dolphin, double speed, int chance) {
            this.dolphin = dolphin;
            this.speed = speed;
            this.chance = chance;
            this.func_75248_a(1);
        }

        public boolean func_75250_a() {
            if (!this.dolphin.func_70090_H() || this.dolphin.field_70146_Z.nextInt(this.chance) != 0) {
                return false;
            }
            Vec3d target = RandomPositionGenerator.func_75463_a((EntityCreature)this.dolphin, (int)10, (int)7);
            int attempt = 0;
            while (target != null && !EntityDolphin.isWaterPath(this.dolphin, new BlockPos(target)) && attempt++ < 10) {
                target = RandomPositionGenerator.func_75463_a((EntityCreature)this.dolphin, (int)10, (int)7);
            }
            if (target == null || !EntityDolphin.isWaterPath(this.dolphin, new BlockPos(target))) {
                return false;
            }
            this.target = target;
            return true;
        }

        public boolean func_75253_b() {
            return this.dolphin.func_70090_H() && !this.dolphin.func_70661_as().func_75500_f();
        }

        public void func_75249_e() {
            this.dolphin.func_70661_as().func_75492_a(this.target.field_72450_a, this.target.field_72448_b, this.target.field_72449_c, this.speed);
        }

        public void func_75251_c() {
            this.target = null;
        }
    }

    private static final class DolphinFindWaterGoal
    extends EntityAIBase {
        private final EntityDolphin dolphin;
        private BlockPos target;

        private DolphinFindWaterGoal(EntityDolphin dolphin) {
            this.dolphin = dolphin;
            this.func_75248_a(1);
        }

        public boolean func_75250_a() {
            if (!this.dolphin.field_70122_E || this.dolphin.func_70090_H()) {
                return false;
            }
            BlockPos origin = this.dolphin.func_180425_c();
            for (int x = -2; x <= 2; ++x) {
                for (int y = -2; y <= 0; ++y) {
                    for (int z = -2; z <= 2; ++z) {
                        BlockPos candidate = origin.func_177982_a(x, y, z);
                        if (!EntityDolphin.isWater(this.dolphin.field_70170_p, candidate)) continue;
                        this.target = candidate;
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean func_75253_b() {
            return this.target != null && this.dolphin.field_70122_E && !this.dolphin.func_70090_H();
        }

        public void func_75249_e() {
            if (this.target != null) {
                this.dolphin.func_70605_aq().func_75642_a((double)this.target.func_177958_n(), (double)this.target.func_177956_o(), (double)this.target.func_177952_p(), 1.0);
            }
        }

        public void func_75251_c() {
            this.target = null;
            this.dolphin.func_70661_as().func_75499_g();
        }
    }

    private static final class DolphinBreathGoal
    extends EntityAIBase {
        private final EntityDolphin dolphin;
        private BlockPos target;

        private DolphinBreathGoal(EntityDolphin dolphin) {
            this.dolphin = dolphin;
            this.func_75248_a(3);
        }

        public boolean func_75250_a() {
            return this.dolphin.func_70086_ai() < 140;
        }

        public boolean func_75253_b() {
            return this.dolphin.func_70086_ai() < 140;
        }

        public void func_75249_e() {
            this.dolphin.func_70661_as().func_75499_g();
            DolphinBreathGoal.findBreathingPos(this.dolphin);
        }

        public void func_75246_d() {
            DolphinBreathGoal.findBreathingPos(this.dolphin);
            this.dolphin.func_191958_b(this.dolphin.field_70702_br, this.dolphin.field_70701_bs, this.dolphin.field_191988_bg, 0.02f);
            this.dolphin.func_70091_d(MoverType.SELF, this.dolphin.field_70159_w, this.dolphin.field_70181_x, this.dolphin.field_70179_y);
        }

        public void func_75251_c() {
            this.target = null;
        }

        @Nullable
        private static void findBreathingPos(EntityDolphin dolphin) {
            int minX = MathHelper.func_76128_c((double)(dolphin.field_70165_t - 1.0));
            int minY = MathHelper.func_76128_c((double)dolphin.field_70163_u);
            int minZ = MathHelper.func_76128_c((double)(dolphin.field_70161_v - 1.0));
            int maxX = MathHelper.func_76128_c((double)(dolphin.field_70165_t + 1.0));
            int maxY = MathHelper.func_76128_c((double)(dolphin.field_70163_u + 8.0));
            int maxZ = MathHelper.func_76128_c((double)(dolphin.field_70161_v + 1.0));
            BlockPos target = null;
            for (int x = minX; x <= maxX && target == null; ++x) {
                block1: for (int y = minY; y <= maxY && target == null; ++y) {
                    for (int z = minZ; z <= maxZ; ++z) {
                        BlockPos candidate = new BlockPos(x, y, z);
                        IBlockState state = dolphin.field_70170_p.func_180495_p(candidate);
                        if (state.func_185904_a() != Material.field_151579_a && state.func_177230_c() != FFDBlocks.BUBBLE_COLUMN || !state.func_177230_c().func_176205_b((IBlockAccess)dolphin.field_70170_p, candidate)) continue;
                        target = candidate;
                        continue block1;
                    }
                }
            }
            if (target == null) {
                target = new BlockPos(dolphin.field_70165_t, dolphin.field_70163_u + 8.0, dolphin.field_70161_v);
            }
            dolphin.func_70661_as().func_75492_a((double)target.func_177958_n(), (double)target.func_177956_o() + 1.0, (double)target.func_177952_p(), 1.0);
        }
    }

    private static final class DolphinGroupData
    implements IEntityLivingData {
        private int groupSize;

        private DolphinGroupData() {
        }
    }

    private static final class DolphinLookHelper
    extends EntityLookHelper {
        private final EntityDolphin dolphin;
        private double targetX;
        private double targetY;
        private double targetZ;
        private float maxYawChange;
        private float maxPitchChange;
        private boolean looking;

        private DolphinLookHelper(EntityDolphin dolphin) {
            super((EntityLiving)dolphin);
            this.dolphin = dolphin;
        }

        public void func_75651_a(Entity entity, float deltaYaw, float deltaPitch) {
            this.targetX = entity.field_70165_t;
            this.targetY = entity instanceof EntityLivingBase ? entity.field_70163_u + (double)entity.func_70047_e() : (entity.func_174813_aQ().field_72338_b + entity.func_174813_aQ().field_72337_e) * 0.5;
            this.targetZ = entity.field_70161_v;
            this.maxYawChange = deltaYaw;
            this.maxPitchChange = deltaPitch;
            this.looking = true;
        }

        public void func_75650_a(double x, double y, double z, float deltaYaw, float deltaPitch) {
            this.targetX = x;
            this.targetY = y;
            this.targetZ = z;
            this.maxYawChange = deltaYaw;
            this.maxPitchChange = deltaPitch;
            this.looking = true;
        }

        public void func_75649_a() {
            if (this.looking) {
                this.looking = false;
                double x = this.targetX - this.dolphin.field_70165_t;
                double y = this.targetY - (this.dolphin.field_70163_u + (double)this.dolphin.func_70047_e());
                double z = this.targetZ - this.dolphin.field_70161_v;
                double horizontal = Math.sqrt(x * x + z * z);
                float yaw = (float)(MathHelper.func_181159_b((double)z, (double)x) * 57.295776) - 70.0f;
                float pitch = (float)(-(MathHelper.func_181159_b((double)y, (double)horizontal) * 57.295776)) + 10.0f;
                this.dolphin.field_70759_as = DolphinLookHelper.rotateTowards(this.dolphin.field_70759_as, yaw, this.maxYawChange);
                this.dolphin.field_70125_A = DolphinLookHelper.rotateTowards(this.dolphin.field_70125_A, pitch, this.maxPitchChange);
            } else {
                if (this.dolphin.func_70661_as().func_75500_f()) {
                    this.dolphin.field_70125_A = DolphinLookHelper.rotateTowards(this.dolphin.field_70125_A, 0.0f, 5.0f);
                }
                this.dolphin.field_70759_as = DolphinLookHelper.rotateTowards(this.dolphin.field_70759_as, this.dolphin.field_70761_aq, 10.0f);
            }
            float difference = MathHelper.func_76142_g((float)(this.dolphin.field_70759_as - this.dolphin.field_70761_aq));
            if (difference < -10.0f) {
                this.dolphin.field_70761_aq -= 4.0f;
            } else if (difference > 10.0f) {
                this.dolphin.field_70761_aq += 4.0f;
            }
        }

        private static float rotateTowards(float current, float target, float maximum) {
            float difference = MathHelper.func_76142_g((float)(target - current));
            return current + MathHelper.func_76131_a((float)difference, (float)(-maximum), (float)maximum);
        }
    }

    private static final class DolphinMoveHelper
    extends EntityMoveHelper {
        private final EntityDolphin dolphin;

        private DolphinMoveHelper(EntityDolphin dolphin) {
            super((EntityLiving)dolphin);
            this.dolphin = dolphin;
        }

        public void func_75641_c() {
            if (this.dolphin.func_70090_H()) {
                this.dolphin.field_70181_x += 0.005;
            }
            if (this.field_188491_h == EntityMoveHelper.Action.MOVE_TO && !this.dolphin.func_70661_as().func_75500_f()) {
                double x = this.field_75646_b - this.dolphin.field_70165_t;
                double y = this.field_75647_c - this.dolphin.field_70163_u;
                double z = this.field_75644_d - this.dolphin.field_70161_v;
                double squared = x * x + y * y + z * z;
                if (squared < 2.5E-7) {
                    this.dolphin.func_70659_e(0.0f);
                    return;
                }
                double horizontal = Math.sqrt(x * x + z * z);
                float yaw = (float)(MathHelper.func_181159_b((double)z, (double)x) * 57.295776) - 90.0f;
                this.dolphin.field_70761_aq = this.dolphin.field_70177_z = this.func_75639_a(this.dolphin.field_70177_z, yaw, 10.0f);
                this.dolphin.field_70759_as = this.dolphin.field_70177_z;
                float speed = (float)(this.field_75645_e * this.dolphin.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111126_e());
                if (this.dolphin.func_70090_H()) {
                    this.dolphin.func_70659_e(speed * 0.02f);
                    float pitch = -((float)(MathHelper.func_181159_b((double)y, (double)horizontal) * 57.295776));
                    pitch = MathHelper.func_76131_a((float)MathHelper.func_76142_g((float)pitch), (float)-85.0f, (float)85.0f);
                    this.dolphin.field_70125_A = this.func_75639_a(this.dolphin.field_70125_A, pitch, 5.0f);
                    float pitchCos = MathHelper.func_76134_b((float)(this.dolphin.field_70125_A * ((float)Math.PI / 180)));
                    float pitchSin = MathHelper.func_76126_a((float)(this.dolphin.field_70125_A * ((float)Math.PI / 180)));
                    this.dolphin.field_191988_bg = pitchCos * speed;
                    this.dolphin.field_70701_bs = -pitchSin * speed;
                } else {
                    this.dolphin.func_70659_e(speed * 0.1f);
                }
            } else {
                this.dolphin.func_70659_e(0.0f);
                this.dolphin.field_70702_br = 0.0f;
                this.dolphin.field_70701_bs = 0.0f;
                this.dolphin.field_191988_bg = 0.0f;
            }
        }
    }
}

