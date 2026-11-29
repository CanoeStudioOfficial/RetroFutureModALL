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
 *  net.minecraft.entity.MoverType
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAILookIdle
 *  net.minecraft.entity.ai.EntityAIPanic
 *  net.minecraft.entity.ai.EntityAITempt
 *  net.minecraft.entity.ai.EntityAIWander
 *  net.minecraft.entity.item.EntityXPOrb
 *  net.minecraft.entity.monster.EntitySlime
 *  net.minecraft.entity.passive.EntityAnimal
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.pathfinding.PathNavigate
 *  net.minecraft.pathfinding.PathNavigateGround
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.DifficultyInstance
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.biome.Biome
 *  net.minecraftforge.common.BiomeDictionary
 *  net.minecraftforge.common.BiomeDictionary$Type
 */
package xy177.farmersfuturedelight.common.entity;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.stats.StatList;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import xy177.farmersfuturedelight.common.FFDEntityLootTables;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class EntityFrog
extends EntityAnimal {
    public static final int IDLE = 0;
    public static final int CROAK = 1;
    public static final int TONGUE = 2;
    public static final int JUMP = 3;
    private static final DataParameter<Byte> VARIANT = EntityDataManager.func_187226_a(EntityFrog.class, (DataSerializer)DataSerializers.field_187191_a);
    private static final DataParameter<Byte> ACTION = EntityDataManager.func_187226_a(EntityFrog.class, (DataSerializer)DataSerializers.field_187191_a);
    private static final Set<String> COLD_BIOMES = new HashSet<String>(Arrays.asList("ice_flats", "ice_mountains", "mutated_ice_flats", "cold_beach", "cold_taiga", "cold_taiga_hills", "mutated_cold_taiga", "frozen_river", "frozen_ocean", "snowy_plains", "snowy_taiga", "ice_spikes", "snowy_beach", "deep_frozen_ocean", "snowy_slopes", "frozen_peaks", "jagged_peaks", "grove", "deep_dark", "ice_caves"));
    private boolean pregnant;
    private int actionUntil;
    private int animationStart;
    private int idleSwimStart = -1;
    private int jumpCooldown;

    public EntityFrog(World world) {
        super(world);
        this.func_70105_a(0.5f, 0.5f);
        this.field_70138_W = 1.0f;
        this.jumpCooldown = 100 + this.field_70146_Z.nextInt(41);
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(VARIANT, (Object)((byte)Variant.TEMPERATE.ordinal()));
        this.field_70180_af.func_187214_a(ACTION, (Object)0);
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(10.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.25);
    }

    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAIPanic((EntityCreature)this, 1.6));
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new MateGoal());
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new LaySpawnGoal());
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new EntityAITempt((EntityCreature)this, 1.25, Items.field_151123_aH, false));
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new HuntGoal());
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new LongJumpGoal());
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new EntityAIWander((EntityCreature)this, 1.0));
        this.field_70714_bg.func_75776_a(7, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
    }

    protected PathNavigate func_175447_b(World world) {
        PathNavigateGround navigator = new PathNavigateGround((EntityLiving)this, world);
        navigator.func_179693_d(true);
        return navigator;
    }

    public void func_191986_a(float strafe, float vertical, float forward) {
        if (this.func_70613_aW() && this.func_70090_H()) {
            this.func_191958_b(strafe, vertical, forward, 0.025f);
            this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
            this.field_70159_w *= 0.9;
            this.field_70181_x *= 0.9;
            this.field_70179_y *= 0.9;
        } else {
            super.func_191986_a(strafe, vertical, forward);
        }
    }

    public void func_70636_d() {
        super.func_70636_d();
        if (this.field_70170_p.field_72995_K) {
            if (this.func_70090_H() && this.field_70721_aZ <= 1.0E-5f) {
                if (this.idleSwimStart < 0) {
                    this.idleSwimStart = this.field_70173_aa;
                }
            } else {
                this.idleSwimStart = -1;
            }
            return;
        }
        if (this.jumpCooldown > 0 && this.field_70122_E && !this.func_70090_H()) {
            --this.jumpCooldown;
        }
        if (this.getFrogAction() != 0 && this.field_70173_aa >= this.actionUntil) {
            this.field_70180_af.func_187227_b(ACTION, (Object)0);
        } else if (this.getFrogAction() == 3 && (this.field_70122_E || this.func_70090_H()) && this.field_70173_aa - this.animationStart > 3) {
            this.field_70180_af.func_187227_b(ACTION, (Object)0);
            this.func_184185_a(FFDSounds.FROG_STEP, 1.0f, 1.0f);
        }
    }

    public boolean func_70648_aU() {
        return true;
    }

    public void func_180430_e(float distance, float multiplier) {
        super.func_180430_e(Math.max(0.0f, distance - 5.0f), multiplier);
    }

    public float func_70047_e() {
        return 0.375f;
    }

    public boolean func_70877_b(ItemStack stack) {
        return stack.func_77973_b() == Items.field_151123_aH;
    }

    public boolean func_70878_b(EntityAnimal other) {
        return !this.pregnant && other instanceof EntityFrog && !((EntityFrog)other).pregnant && super.func_70878_b(other);
    }

    public EntityFrog createChild(EntityAgeable mate) {
        return null;
    }

    public boolean func_70601_bi() {
        Block floor = this.field_70170_p.func_180495_p(this.func_180425_c().func_177977_b()).func_177230_c();
        return (floor == Blocks.field_150349_c || floor == FFDBlocks.MUD || floor == FFDBlocks.MANGROVE_ROOTS || floor == FFDBlocks.MUDDY_MANGROVE_ROOTS) && this.field_70170_p.func_175699_k(this.func_180425_c()) > 8;
    }

    @Nullable
    public IEntityLivingData func_180482_a(DifficultyInstance difficulty, @Nullable IEntityLivingData spawnData) {
        this.setVariant(Variant.forBiome(this.field_70170_p.func_180494_b(this.func_180425_c())));
        return super.func_180482_a(difficulty, spawnData);
    }

    public void func_184206_a(DataParameter<?> parameter) {
        super.func_184206_a(parameter);
        if (ACTION.equals(parameter)) {
            this.animationStart = this.field_70173_aa;
        }
    }

    private void startAction(int action, int duration) {
        this.actionUntil = this.field_70173_aa + duration;
        this.field_70180_af.func_187227_b(ACTION, (Object)((byte)action));
    }

    public int getFrogAction() {
        return ((Byte)this.field_70180_af.func_187225_a(ACTION)).byteValue();
    }

    public float getActionTicks(float partialTicks) {
        return (float)(this.field_70173_aa - this.animationStart) + partialTicks;
    }

    public float getIdleSwimTicks(float partialTicks) {
        return this.idleSwimStart < 0 ? -1.0f : (float)(this.field_70173_aa - this.idleSwimStart) + partialTicks;
    }

    public Variant getVariant() {
        return Variant.values()[(Byte)this.field_70180_af.func_187225_a(VARIANT)];
    }

    public void setVariant(Variant variant) {
        this.field_70180_af.func_187227_b(VARIANT, (Object)((byte)variant.ordinal()));
    }

    public void func_70014_b(NBTTagCompound data) {
        super.func_70014_b(data);
        data.func_74778_a("Variant", this.getVariant().id);
        data.func_74757_a("IsPregnant", this.pregnant);
    }

    public void func_70037_a(NBTTagCompound data) {
        super.func_70037_a(data);
        this.setVariant(Variant.byName(data.func_74779_i("Variant")));
        this.pregnant = data.func_74767_n("IsPregnant");
    }

    protected ResourceLocation func_184647_J() {
        return FFDEntityLootTables.FROG;
    }

    public void func_70642_aH() {
        if (!this.func_70090_H() && this.field_70122_E && this.getFrogAction() == 0 && this.func_70661_as().func_75500_f()) {
            this.startAction(1, 60);
            super.func_70642_aH();
        }
    }

    protected SoundEvent func_184639_G() {
        return FFDSounds.FROG_AMBIENT;
    }

    protected SoundEvent func_184615_bR() {
        return FFDSounds.FROG_DEATH;
    }

    protected SoundEvent func_184601_bQ(DamageSource source) {
        return FFDSounds.FROG_HURT;
    }

    protected void func_180429_a(BlockPos pos, Block block) {
        this.func_184185_a(FFDSounds.FROG_STEP, 0.15f, 1.0f);
    }

    private final class LongJumpGoal
    extends EntityAIBase {
        private Vec3d launch;

        private LongJumpGoal() {
            this.func_75248_a(3);
        }

        public boolean func_75250_a() {
            if (EntityFrog.this.jumpCooldown > 0 || !EntityFrog.this.field_70122_E || EntityFrog.this.func_70090_H() || EntityFrog.this.func_180799_ab() || EntityFrog.this.func_70880_s() || EntityFrog.this.pregnant || EntityFrog.this.getFrogAction() == 2 || EntityFrog.this.field_70170_p.func_180495_p(EntityFrog.this.func_180425_c().func_177977_b()).func_177230_c() == FFDBlocks.HONEY_BLOCK) {
                return false;
            }
            EntityFrog.this.jumpCooldown = 100 + EntityFrog.this.field_70146_Z.nextInt(41);
            BlockPos origin = EntityFrog.this.func_180425_c();
            for (int attempt = 0; attempt < 16; ++attempt) {
                BlockPos landing = origin.func_177982_a(EntityFrog.this.field_70146_Z.nextInt(9) - 4, EntityFrog.this.field_70146_Z.nextInt(5) - 2, EntityFrog.this.field_70146_Z.nextInt(9) - 4);
                if (origin.func_177951_i((Vec3i)landing) < 4.0 || !EntityFrog.this.field_70170_p.func_175667_e(landing) || !EntityFrog.this.field_70170_p.func_175623_d(landing) || !EntityFrog.this.field_70170_p.isSideSolid(landing.func_177977_b(), EnumFacing.UP)) continue;
                double vertical = (double)landing.func_177956_o() - EntityFrog.this.field_70163_u;
                double rise = Math.max(1.2, vertical + 0.6);
                double velocity = Math.sqrt(rise * 0.16);
                double duration = (velocity + Math.sqrt(velocity * velocity - 0.16 * vertical)) / 0.08;
                double horizontalX = ((double)landing.func_177958_n() + 0.5 - EntityFrog.this.field_70165_t) / duration;
                double horizontalZ = ((double)landing.func_177952_p() + 0.5 - EntityFrog.this.field_70161_v) / duration;
                AxisAlignedBB bounds = EntityFrog.this.func_174813_aQ();
                boolean clear = true;
                int frame = 1;
                while ((double)frame < duration) {
                    if (!EntityFrog.this.field_70170_p.func_184144_a((Entity)EntityFrog.this, bounds.func_72317_d(horizontalX * (double)frame, velocity * (double)frame - 0.04 * (double)frame * (double)frame, horizontalZ * (double)frame)).isEmpty()) {
                        clear = false;
                        break;
                    }
                    ++frame;
                }
                if (!clear) continue;
                this.launch = new Vec3d(horizontalX * 1.12, velocity, horizontalZ * 1.12);
                return true;
            }
            return false;
        }

        public void func_75249_e() {
            EntityFrog.this.func_70661_as().func_75499_g();
            EntityFrog.this.field_70761_aq = EntityFrog.this.field_70177_z = (float)Math.toDegrees(MathHelper.func_181159_b((double)(-this.launch.field_72450_a), (double)this.launch.field_72449_c));
            EntityFrog.this.field_70759_as = EntityFrog.this.field_70177_z;
            EntityFrog.this.func_70016_h(this.launch.field_72450_a, this.launch.field_72448_b, this.launch.field_72449_c);
            EntityFrog.this.field_70160_al = true;
            EntityFrog.this.startAction(3, 40);
            EntityFrog.this.func_184185_a(FFDSounds.FROG_LONG_JUMP, 1.0f, 1.0f);
        }

        public boolean func_75253_b() {
            return EntityFrog.this.getFrogAction() == 3;
        }
    }

    private final class HuntGoal
    extends EntityAIBase {
        private EntitySlime prey;
        private int cooldown;
        private int time;
        private int tongueTicks;

        private HuntGoal() {
            this.func_75248_a(3);
        }

        public boolean func_75250_a() {
            if (EntityFrog.this.field_70173_aa < this.cooldown || EntityFrog.this.func_70880_s() || EntityFrog.this.pregnant) {
                return false;
            }
            this.cooldown = EntityFrog.this.field_70173_aa + 20;
            List candidates = EntityFrog.this.field_70170_p.func_175647_a(EntitySlime.class, EntityFrog.this.func_174813_aQ().func_186662_g(10.0), target -> target.func_70089_S() && target.func_70809_q() == 1 && EntityFrog.this.func_70068_e((Entity)target) <= 100.0 && EntityFrog.this.func_70685_l((Entity)target));
            this.prey = candidates.stream().min(Comparator.comparingDouble(arg_0 -> ((EntityFrog)EntityFrog.this).func_70068_e(arg_0))).orElse(null);
            return this.prey != null;
        }

        public boolean func_75253_b() {
            return this.time < 100 && (this.tongueTicks > 0 ? this.tongueTicks < 12 : this.prey.func_70089_S() && this.prey.func_70809_q() == 1);
        }

        public void func_75246_d() {
            ++this.time;
            if (this.tongueTicks == 0) {
                EntityFrog.this.func_70671_ap().func_75651_a((Entity)this.prey, 45.0f, 45.0f);
                if (EntityFrog.this.func_70068_e((Entity)this.prey) < 3.0625 && EntityFrog.this.func_70685_l((Entity)this.prey)) {
                    EntityFrog.this.func_70661_as().func_75499_g();
                    EntityFrog.this.startAction(2, 12);
                    EntityFrog.this.func_184185_a(FFDSounds.FROG_TONGUE, 2.0f, 1.0f);
                    this.tongueTicks = 1;
                    Vec3d pull = new Vec3d(EntityFrog.this.field_70165_t - this.prey.field_70165_t, EntityFrog.this.field_70163_u - this.prey.field_70163_u, EntityFrog.this.field_70161_v - this.prey.field_70161_v).func_72432_b();
                    this.prey.func_70016_h(pull.field_72450_a * 0.75, pull.field_72448_b * 0.75, pull.field_72449_c * 0.75);
                } else if (this.time % 10 == 1) {
                    EntityFrog.this.func_70661_as().func_75497_a((Entity)this.prey, 1.25);
                }
                return;
            }
            if (++this.tongueTicks == 8 && this.prey.func_70089_S()) {
                EntityFrog.this.func_184185_a(FFDSounds.FROG_EAT, 2.0f, 1.0f);
                this.prey.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)EntityFrog.this), 10.0f);
                if (!this.prey.func_70089_S()) {
                    this.prey.func_70106_y();
                }
            }
        }

        public void func_75251_c() {
            this.cooldown = EntityFrog.this.field_70173_aa + 100;
            this.time = 0;
            this.tongueTicks = 0;
            this.prey = null;
            EntityFrog.this.func_70661_as().func_75499_g();
        }
    }

    private final class LaySpawnGoal
    extends EntityAIBase {
        private BlockPos spawn;
        private int retryAt;
        private int time;

        private LaySpawnGoal() {
            this.func_75248_a(3);
        }

        public boolean func_75250_a() {
            if (!EntityFrog.this.pregnant || EntityFrog.this.field_70173_aa < this.retryAt) {
                return false;
            }
            this.retryAt = EntityFrog.this.field_70173_aa + 40;
            double bestDistance = Double.MAX_VALUE;
            BlockPos origin = EntityFrog.this.func_180425_c();
            BlockPos shore = null;
            for (BlockPos candidate : BlockPos.func_177975_b((BlockPos)origin.func_177982_a(-8, -2, -8), (BlockPos)origin.func_177982_a(8, 2, 8))) {
                BlockPos eggs;
                double distance = origin.func_177951_i((Vec3i)candidate);
                if (distance >= bestDistance || !EntityFrog.this.field_70170_p.func_175667_e(candidate) || !EntityFrog.this.field_70170_p.func_175623_d(candidate) || !EntityFrog.this.field_70170_p.isSideSolid(candidate.func_177977_b(), EnumFacing.UP) || (eggs = this.findEggPosition(candidate)) == null) continue;
                bestDistance = distance;
                shore = candidate.func_185334_h();
                this.spawn = eggs;
            }
            return shore != null && (origin.equals(shore) || EntityFrog.this.func_70661_as().func_75492_a((double)shore.func_177958_n() + 0.5, (double)shore.func_177956_o(), (double)shore.func_177952_p() + 0.5, 1.0));
        }

        @Nullable
        private BlockPos findEggPosition(BlockPos feet) {
            for (EnumFacing side : EnumFacing.field_176754_o) {
                BlockPos water;
                AxisAlignedBB collision;
                BlockPos eggs = feet.func_177972_a(side);
                if (!EntityFrog.this.field_70170_p.func_175667_e(eggs) || !FFDBlocks.FROGSPAWN.func_176196_c(EntityFrog.this.field_70170_p, eggs) || (collision = EntityFrog.this.field_70170_p.func_180495_p(water = eggs.func_177977_b()).func_185890_d((IBlockAccess)EntityFrog.this.field_70170_p, water)) != Block.field_185506_k && !(collision.field_72337_e < 1.0)) continue;
                return eggs;
            }
            return null;
        }

        public boolean func_75253_b() {
            return EntityFrog.this.pregnant && this.time < 160 && FFDBlocks.FROGSPAWN.func_176196_c(EntityFrog.this.field_70170_p, this.spawn);
        }

        public void func_75246_d() {
            BlockPos eggs;
            ++this.time;
            if (EntityFrog.this.field_70122_E && !EntityFrog.this.func_70090_H() && (eggs = this.findEggPosition(EntityFrog.this.func_180425_c())) != null && EntityFrog.this.field_70170_p.func_180501_a(eggs, FFDBlocks.FROGSPAWN.func_176223_P(), 3)) {
                EntityFrog.this.pregnant = false;
                EntityFrog.this.field_70170_p.func_184148_a(null, EntityFrog.this.field_70165_t, EntityFrog.this.field_70163_u, EntityFrog.this.field_70161_v, FFDSounds.FROG_LAY_SPAWN, SoundCategory.BLOCKS, 1.0f, 1.0f);
            }
        }

        public void func_75251_c() {
            EntityFrog.this.func_70661_as().func_75499_g();
            this.time = 0;
        }
    }

    private final class MateGoal
    extends EntityAIBase {
        private EntityFrog mate;
        private int courtship;

        private MateGoal() {
            this.func_75248_a(3);
        }

        public boolean func_75250_a() {
            if (!EntityFrog.this.func_70880_s() || EntityFrog.this.pregnant) {
                return false;
            }
            this.mate = EntityFrog.this.field_70170_p.func_175647_a(EntityFrog.class, EntityFrog.this.func_174813_aQ().func_186662_g(8.0), EntityFrog.this::func_70878_b).stream().min(Comparator.comparingDouble(arg_0 -> ((EntityFrog)EntityFrog.this).func_70068_e(arg_0))).orElse(null);
            return this.mate != null;
        }

        public boolean func_75253_b() {
            return this.mate.func_70089_S() && EntityFrog.this.func_70878_b(this.mate) && this.courtship < 60;
        }

        public void func_75246_d() {
            EntityFrog.this.func_70671_ap().func_75651_a((Entity)this.mate, 30.0f, 30.0f);
            EntityFrog.this.func_70661_as().func_75497_a((Entity)this.mate, 1.0);
            if (++this.courtship == 60 && EntityFrog.this.func_70068_e((Entity)this.mate) < 9.0) {
                EntityPlayerMP player;
                EntityPlayerMP entityPlayerMP = player = EntityFrog.this.func_191993_do() == null ? this.mate.func_191993_do() : EntityFrog.this.func_191993_do();
                if (player != null) {
                    player.func_71029_a(StatList.field_151186_x);
                }
                EntityFrog.this.pregnant = true;
                EntityFrog.this.func_70875_t();
                this.mate.func_70875_t();
                EntityFrog.this.func_70873_a(6000);
                this.mate.func_70873_a(6000);
                ((WorldServer)EntityFrog.this.field_70170_p).func_175739_a(EnumParticleTypes.HEART, EntityFrog.this.field_70165_t, EntityFrog.this.field_70163_u + (double)EntityFrog.this.field_70131_O, EntityFrog.this.field_70161_v, 7, (double)EntityFrog.this.field_70130_N / 2.0, (double)EntityFrog.this.field_70131_O / 2.0, (double)EntityFrog.this.field_70130_N / 2.0, 0.0, new int[0]);
                if (EntityFrog.this.field_70170_p.func_82736_K().func_82766_b("doMobLoot")) {
                    EntityFrog.this.field_70170_p.func_72838_d((Entity)new EntityXPOrb(EntityFrog.this.field_70170_p, EntityFrog.this.field_70165_t, EntityFrog.this.field_70163_u, EntityFrog.this.field_70161_v, 1 + EntityFrog.this.field_70146_Z.nextInt(7)));
                }
            }
        }

        public void func_75251_c() {
            this.mate = null;
            this.courtship = 0;
        }
    }

    public static enum Variant {
        TEMPERATE("temperate"),
        WARM("warm"),
        COLD("cold");

        public final String id;

        private Variant(String id) {
            this.id = id;
        }

        private static Variant byName(String name) {
            for (Variant variant : Variant.values()) {
                if (!variant.id.equals(name)) continue;
                return variant;
            }
            return TEMPERATE;
        }

        public static Variant forBiome(Biome biome) {
            String name = biome.getRegistryName() == null ? "" : biome.getRegistryName().func_110623_a();
            Set types = BiomeDictionary.getTypes((Biome)biome);
            if (COLD_BIOMES.contains(name) || types.contains(BiomeDictionary.Type.END)) {
                return COLD;
            }
            if ("mangrove_swamp".equals(name) || "warm_ocean".equals(name) || "desert".equals(name) || "desert_hills".equals(name) || "mutated_desert".equals(name) || name.startsWith("mesa") || types.contains(BiomeDictionary.Type.JUNGLE) || types.contains(BiomeDictionary.Type.SAVANNA) || types.contains(BiomeDictionary.Type.NETHER)) {
                return WARM;
            }
            return TEMPERATE;
        }
    }
}

