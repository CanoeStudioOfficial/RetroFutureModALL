/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.BlockFaceShape
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAISwimming
 *  net.minecraft.entity.ai.RandomPositionGenerator
 *  net.minecraft.entity.item.EntityArmorStand
 *  net.minecraft.entity.monster.EntityMob
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.pathfinding.PathNavigateGround
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EntityDamageSource
 *  net.minecraft.util.EnumBlockRenderType
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 */
package xy177.farmersfuturedelight.common.entity;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import xy177.farmersfuturedelight.common.FFDEntityLootTables;
import xy177.farmersfuturedelight.common.network.FFDNetwork;
import xy177.farmersfuturedelight.common.potion.PotionDarkness;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.vibration.FFDVibrations;
import xy177.farmersfuturedelight.common.vibration.SculkVibrationQueue;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class EntityWarden
extends EntityMob
implements FFDVibrations.Receiver {
    private static final DataParameter<Byte> ACTION = EntityDataManager.func_187226_a(EntityWarden.class, (DataSerializer)DataSerializers.field_187191_a);
    private static final DataParameter<Integer> ACTION_START = EntityDataManager.func_187226_a(EntityWarden.class, (DataSerializer)DataSerializers.field_187192_b);
    private static final DataParameter<Integer> ANGER = EntityDataManager.func_187226_a(EntityWarden.class, (DataSerializer)DataSerializers.field_187192_b);
    private static final int ANGRY = 80;
    private static final int MAX_ANGER = 150;
    private static final int DIG_COOLDOWN = 1200;
    private static final int SONIC_WINDUP = 34;
    private static final double SONIC_HORIZONTAL_RANGE = 15.0;
    private static final double SONIC_VERTICAL_RANGE = 20.0;
    private static final float BODY_WIDTH = 0.9f;
    private static final float BODY_HEIGHT = 2.9f;
    private final Map<UUID, Integer> anger = new HashMap<UUID, Integer>();
    private final SculkVibrationQueue vibrations = new SculkVibrationQueue();
    private BlockPos receiverPosition;
    private BlockPos disturbance;
    private long disturbanceEnds;
    private long vibrationReady;
    private long recentProjectileEnds;
    private long touchReady;
    private long actionEnds;
    private long digReady;
    private long meleeReady;
    private long sonicReady;
    private boolean sonicReleased;
    private UUID attackTargetId;
    private long sniffReady;
    private long nextWalk;
    private int heartAnimation;
    private int previousHeartAnimation;
    private int tendrilAnimation;
    private int previousTendrilAnimation;

    public EntityWarden(World world) {
        super(world);
        this.func_70105_a(0.9f, 2.9f);
        this.field_70138_W = 1.0f;
        this.field_70178_ae = true;
        this.field_70728_aV = 5;
        ((PathNavigateGround)this.func_70661_as()).func_179693_d(true);
        this.digReady = world.func_82737_E() + 1200L;
        this.sniffReady = world.func_82737_E() + 100L + (long)this.field_70146_Z.nextInt(81);
    }

    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(ACTION, (Object)((byte)Action.IDLE.ordinal()));
        this.field_70180_af.func_187214_a(ACTION_START, (Object)0);
        this.field_70180_af.func_187214_a(ANGER, (Object)0);
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(500.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.3);
        this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a(1.0);
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(30.0);
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(24.0);
    }

    public static boolean tryEmerge(WorldServer world, BlockPos origin) {
        if (EntityWarden.hasNearbyWarden(world, origin)) {
            return false;
        }
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        block0: for (int attempt = 0; attempt < 20; ++attempt) {
            int blockX = origin.func_177958_n() + world.field_73012_v.nextInt(11) - 5;
            int blockZ = origin.func_177952_p() + world.field_73012_v.nextInt(11) - 5;
            for (int blockY = origin.func_177956_o() + 6; blockY >= origin.func_177956_o() - 6; --blockY) {
                AxisAlignedBB bounds;
                cursor.func_181079_c(blockX, blockY, blockZ);
                BlockPos below = cursor.func_177977_b();
                if (!world.func_175668_a((BlockPos)cursor, false) || !world.func_175723_af().func_177746_a((BlockPos)cursor) || FFDHeightHooks.isOutsideBuildHeight((World)world, below) || FFDHeightHooks.isOutsideBuildHeight((World)world, cursor.func_177981_b(2)) || world.func_180495_p(below).func_193401_d((IBlockAccess)world, below, EnumFacing.UP) != BlockFaceShape.SOLID || !world.func_184144_a(null, bounds = new AxisAlignedBB((double)blockX + 0.05, (double)blockY, (double)blockZ + 0.05, (double)blockX + 0.95, (double)((float)blockY + 2.9f), (double)blockZ + 0.95)).isEmpty() || world.func_72953_d(bounds) || !world.func_72855_b(bounds)) continue;
                EntityWarden warden = new EntityWarden((World)world);
                warden.func_70012_b((double)blockX + 0.5, blockY, (double)blockZ + 0.5, world.field_73012_v.nextFloat() * 360.0f, 0.0f);
                warden.func_180482_a(world.func_175649_E((BlockPos)cursor), null);
                warden.begin(Action.EMERGING, world.func_82737_E());
                if (!world.func_72838_d((Entity)warden)) continue block0;
                warden.func_184185_a(FFDSounds.WARDEN_EMERGE, 5.0f, 1.0f);
                return true;
            }
        }
        return false;
    }

    public static boolean hasNearbyWarden(WorldServer world, BlockPos origin) {
        return !world.func_175647_a(EntityWarden.class, new AxisAlignedBB(origin).func_186662_g(23.5), Entity::func_70089_S).isEmpty();
    }

    public boolean func_70601_bi() {
        return false;
    }

    protected boolean func_70692_ba() {
        return false;
    }

    private boolean canTarget(@Nullable Entity entity) {
        if (!(entity instanceof EntityLivingBase) || entity.field_70170_p != this.field_70170_p || !entity.func_70089_S() || entity instanceof EntityWarden || entity instanceof EntityArmorStand || entity.func_180431_b(DamageSource.field_76377_j) || this.func_184191_r(entity) || !this.field_70170_p.func_175723_af().func_177743_a(entity.func_174813_aQ())) {
            return false;
        }
        return !(entity instanceof EntityPlayer) || !((EntityPlayer)entity).func_175149_v() && !((EntityPlayer)entity).field_71075_bZ.field_75102_a;
    }

    protected void func_70619_bc() {
        EntityLivingBase target;
        Action action;
        SculkVibrationQueue.Signal signal;
        super.func_70619_bc();
        if (!(this.field_70170_p instanceof WorldServer)) {
            return;
        }
        WorldServer server = (WorldServer)this.field_70170_p;
        long now = this.field_70170_p.func_82737_E();
        this.trackReceiver();
        if ((this.field_70173_aa + this.func_145782_y()) % 120 == 0) {
            PotionDarkness.applyAround(server, this.func_174791_d(), (Entity)this, 20);
        }
        if (this.field_70173_aa % 20 == 0) {
            this.decayAnger(server);
        }
        if ((signal = this.vibrations.tick(server, this.vibrationPosition())) != null && !this.isBurrowing()) {
            this.hear(server, signal, now);
        }
        if ((action = this.getAction()) != Action.IDLE) {
            if (action == Action.SONIC && !this.sonicReleased && now >= this.actionEnds - (long)(Action.SONIC.duration - 34) && now < this.actionEnds) {
                this.sonicReleased = true;
                this.sonicStrike(this.func_70638_az());
            }
            if (now < this.actionEnds) {
                if (action == Action.ROARING || action == Action.SONIC) {
                    this.face(this.func_70638_az());
                }
                if (action != Action.MELEE) {
                    return;
                }
            } else {
                if (action == Action.DIGGING) {
                    this.func_70106_y();
                    return;
                }
                this.begin(Action.IDLE, now);
                if (action == Action.SNIFFING) {
                    this.finishSniff(now);
                }
                if (action == Action.SONIC) {
                    this.sonicReady = now + 40L;
                }
            }
        }
        if (!this.validAttackTarget(target = this.func_70638_az())) {
            EntityLivingBase suspect;
            if (target != null) {
                this.func_70624_b(null);
            }
            if ((suspect = this.angryTarget(server)) != null) {
                this.func_70624_b(suspect);
                this.face(suspect);
                this.begin(Action.ROARING, now);
                this.func_184185_a(FFDSounds.WARDEN_ROAR, 3.0f, 1.0f);
                return;
            }
            this.investigate(now);
            return;
        }
        this.digReady = now + 1200L;
        this.fight(target, now);
    }

    private void fight(EntityLivingBase target, long now) {
        this.face(target);
        double reach = this.field_70130_N * 2.0f;
        if (this.func_70068_e((Entity)target) <= reach * reach + (double)target.field_70130_N && this.func_70635_at().func_75522_a((Entity)target)) {
            this.func_70661_as().func_75499_g();
            if (now >= this.meleeReady) {
                this.meleeReady = now + 18L;
                this.sonicReady = now + 200L;
                this.begin(Action.MELEE, now);
                this.func_70652_k((Entity)target);
                this.func_184185_a(FFDSounds.WARDEN_ATTACK, 1.0f, 1.0f);
            }
        } else if (now >= this.sonicReady && this.inSonicRange(target)) {
            this.begin(Action.SONIC, now);
            this.func_184185_a(FFDSounds.WARDEN_SONIC_CHARGE, 3.0f, 1.0f);
        } else if (now >= this.nextWalk) {
            this.nextWalk = now + 8L;
            this.func_70661_as().func_75497_a((Entity)target, 1.2);
        }
    }

    public void func_70624_b(@Nullable EntityLivingBase target) {
        if (target != this.func_70638_az()) {
            super.func_70624_b(target);
            UUID uUID = this.attackTargetId = target == null ? null : target.func_110124_au();
            if (target != null) {
                this.sonicReady = this.field_70170_p.func_82737_E() + 200L;
            }
        }
    }

    @Nullable
    public EntityLivingBase func_70638_az() {
        EntityLivingBase target = super.func_70638_az();
        if (target != null || this.attackTargetId == null || !(this.field_70170_p instanceof WorldServer)) {
            return target;
        }
        Entity resolved = ((WorldServer)this.field_70170_p).func_175733_a(this.attackTargetId);
        if (!(resolved instanceof EntityLivingBase)) {
            return null;
        }
        super.func_70624_b((EntityLivingBase)resolved);
        return (EntityLivingBase)resolved;
    }

    private void investigate(long now) {
        if (!this.func_145818_k_() && now >= this.digReady) {
            if (!this.func_70661_as().func_75500_f() || !this.field_70122_E && !this.func_70090_H() && !this.func_180799_ab()) {
                return;
            }
            if (this.func_70090_H() || this.func_180799_ab()) {
                this.func_184185_a(FFDSounds.WARDEN_AGITATED, 5.0f, 1.0f);
                this.func_70106_y();
            } else {
                this.begin(Action.DIGGING, now);
                this.func_184185_a(FFDSounds.WARDEN_DIG, 5.0f, 1.0f);
            }
            return;
        }
        if (this.disturbance != null) {
            if (now >= this.disturbanceEnds || this.disturbance.func_177954_c(this.field_70165_t, this.field_70163_u, this.field_70161_v) < 2.0) {
                this.disturbance = null;
            } else {
                if (now >= this.nextWalk) {
                    this.nextWalk = now + 10L;
                    this.func_70661_as().func_75492_a((double)this.disturbance.func_177958_n() + 0.5, (double)this.disturbance.func_177956_o(), (double)this.disturbance.func_177952_p() + 0.5, 0.7);
                }
                return;
            }
        }
        if (now >= this.sniffReady && this.nearestLiving(24.0, 24.0) != null) {
            this.begin(Action.SNIFFING, now);
            this.func_184185_a(FFDSounds.WARDEN_SNIFF, 5.0f, 1.0f);
            return;
        }
        if (this.func_70661_as().func_75500_f() && now >= this.nextWalk) {
            this.nextWalk = now + 30L + (long)this.field_70146_Z.nextInt(41);
            Vec3d destination = RandomPositionGenerator.func_75463_a((EntityCreature)this, (int)8, (int)5);
            if (destination != null) {
                this.func_70661_as().func_75492_a(destination.field_72450_a, destination.field_72448_b, destination.field_72449_c, 0.5);
            }
        }
    }

    private void finishSniff(long now) {
        this.sniffReady = now + 100L + (long)this.field_70146_Z.nextInt(101);
        EntityLivingBase nearby = this.nearestLiving(6.0, 20.0);
        if (nearby != null) {
            this.addAnger((Entity)nearby, 35);
            this.remember(nearby.func_180425_c(), now);
        }
    }

    @Nullable
    private EntityLivingBase nearestLiving(double horizontal, double vertical) {
        AxisAlignedBB search = this.func_174813_aQ().func_72314_b(horizontal, vertical, horizontal);
        List entities = this.field_70170_p.func_175647_a(EntityLivingBase.class, search, this::canTarget);
        EntityLivingBase nearest = null;
        double best = Double.MAX_VALUE;
        for (EntityLivingBase entity : entities) {
            double distance = this.func_70068_e((Entity)entity);
            if (!(distance < best)) continue;
            best = distance;
            nearest = entity;
        }
        return nearest;
    }

    private void face(@Nullable EntityLivingBase target) {
        if (target != null) {
            this.func_70671_ap().func_75651_a((Entity)target, 30.0f, 30.0f);
        }
    }

    /*
     * Unable to fully structure code
     */
    public boolean func_70652_k(Entity target) {
        v0 = player = target instanceof EntityPlayer != false ? (EntityPlayer)target : null;
        if (player == null || !player.func_184585_cz() || player.func_184607_cu().func_77973_b() != Items.field_185159_cQ) ** GOTO lbl-1000
        v1 = new Vec3d(this.field_70165_t - player.field_70165_t, 0.0, this.field_70161_v - player.field_70161_v);
        if (v1.func_72430_b(player.func_70040_Z()) > 0.0) {
            v2 = true;
        } else lbl-1000:
        // 2 sources

        {
            v2 = false;
        }
        shielded = v2;
        attacked = super.func_70652_k(target);
        if (shielded) {
            player.func_184811_cZ().func_185145_a(Items.field_185159_cQ, 100);
            player.func_184602_cy();
            this.field_70170_p.func_72960_a((Entity)player, (byte)30);
        }
        if (attacked && target instanceof EntityLivingBase) {
            ((EntityLivingBase)target).func_70653_a((Entity)this, 1.5f, this.field_70165_t - target.field_70165_t, this.field_70161_v - target.field_70161_v);
        }
        return attacked;
    }

    private boolean inSonicRange(EntityLivingBase target) {
        double deltaX = target.field_70165_t - this.field_70165_t;
        double deltaZ = target.field_70161_v - this.field_70161_v;
        return deltaX * deltaX + deltaZ * deltaZ <= 225.0 && Math.abs(target.field_70163_u - this.field_70163_u) <= 20.0;
    }

    private void sonicStrike(@Nullable EntityLivingBase target) {
        if (!this.canTarget((Entity)target) || !this.inSonicRange(target)) {
            return;
        }
        Vec3d start = this.func_174791_d().func_72441_c(0.0, 1.6, 0.0);
        Vec3d direction = target.func_174824_e(1.0f).func_178788_d(start);
        FFDNetwork.sendSonicBoom(this.field_70170_p, start, direction);
        this.func_184185_a(FFDSounds.WARDEN_SONIC_BOOM, 3.0f, 1.0f);
        DamageSource hit = new EntityDamageSource("sonic_boom", (Entity)this).func_76348_h().func_151518_m().func_76351_m();
        if (target.func_70097_a(hit, 10.0f)) {
            Vec3d normal = direction.func_72432_b();
            double factor = 1.0 - target.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111126_e();
            target.func_70024_g(normal.field_72450_a * 2.5 * factor, normal.field_72448_b * 0.5 * factor, normal.field_72449_c * 2.5 * factor);
        }
    }

    public boolean func_70097_a(DamageSource source, float amount) {
        if (this.isBurrowing() && !source.func_76357_e()) {
            return false;
        }
        boolean attacked = super.func_70097_a(source, amount);
        Entity attacker = source.func_76346_g();
        if (!this.field_70170_p.field_72995_K && attacked && this.func_70089_S() && !this.func_175446_cd() && this.canTarget(attacker)) {
            this.addAnger(attacker, 100);
            if (this.func_70638_az() == null && (attacker == source.func_76364_f() || this.func_70068_e(attacker) < 25.0)) {
                this.func_70624_b((EntityLivingBase)attacker);
            }
        }
        return attacked;
    }

    public void func_70108_f(Entity other) {
        if (this.isBurrowing()) {
            return;
        }
        super.func_70108_f(other);
        long now = this.field_70170_p.func_82737_E();
        if (!this.field_70170_p.field_72995_K && !this.func_175446_cd() && now >= this.touchReady && this.canTarget(other)) {
            this.touchReady = now + 20L;
            this.addAnger(other, 35);
            if (this.func_70638_az() == null) {
                this.remember(other.func_180425_c(), now);
            }
        }
    }

    private void addAnger(@Nullable Entity entity, int amount) {
        if (!this.canTarget(entity)) {
            return;
        }
        UUID id = entity.func_110124_au();
        this.anger.put(id, Math.min(150, this.anger.getOrDefault(id, 0) + amount));
        this.digReady = this.field_70170_p.func_82737_E() + 1200L;
        this.syncAnger();
    }

    private void decayAnger(WorldServer world) {
        Iterator<Map.Entry<UUID, Integer>> entries = this.anger.entrySet().iterator();
        while (entries.hasNext()) {
            Map.Entry<UUID, Integer> entry = entries.next();
            Entity entity = world.func_175733_a(entry.getKey());
            int remaining = entry.getValue() - 1;
            if (remaining <= 0 || entity != null && !this.canTarget(entity)) {
                entries.remove();
                continue;
            }
            entry.setValue(remaining);
        }
        this.syncAnger();
    }

    private void syncAnger() {
        int maximum = 0;
        for (int value : this.anger.values()) {
            maximum = Math.max(maximum, value);
        }
        this.field_70180_af.func_187227_b(ANGER, (Object)maximum);
    }

    private boolean validAttackTarget(@Nullable EntityLivingBase target) {
        return this.canTarget((Entity)target) && this.anger.getOrDefault(target.func_110124_au(), 0) >= 80 && this.func_70068_e((Entity)target) <= 1600.0;
    }

    @Nullable
    private EntityLivingBase angryTarget(WorldServer world) {
        EntityLivingBase best = null;
        int highest = 79;
        for (Map.Entry<UUID, Integer> entry : this.anger.entrySet()) {
            Entity entity;
            if (entry.getValue() < 80 || !this.canTarget(entity = world.func_175733_a(entry.getKey())) || this.func_70068_e(entity) > 1600.0) continue;
            boolean player = entity instanceof EntityPlayer;
            boolean bestPlayer = best instanceof EntityPlayer;
            if (best != null && (!player || bestPlayer) && (player != bestPlayer || entry.getValue() <= highest)) continue;
            highest = entry.getValue();
            best = (EntityLivingBase)entity;
        }
        return best;
    }

    private void hear(WorldServer world, SculkVibrationQueue.Signal signal, long now) {
        this.vibrationReady = now + 40L;
        world.func_72960_a((Entity)this, (byte)61);
        this.func_184185_a(FFDSounds.WARDEN_TENDRIL_CLICKS, 5.0f, this.func_70647_i());
        Entity heard = signal.source(world);
        BlockPos suspicious = new BlockPos(signal.origin);
        if (signal.event == FFDVibrations.Event.PROJECTILE_LAND) {
            if (this.canTarget(heard) && this.func_70068_e(heard) < 900.0) {
                boolean repeated = now < this.recentProjectileEnds;
                this.addAnger(heard, repeated ? 35 : 10);
                if (repeated) {
                    suspicious = heard.func_180425_c();
                }
            }
            this.recentProjectileEnds = now + 100L;
        } else {
            this.addAnger(heard, 35);
        }
        if (this.func_70638_az() == null && this.getAngerLevel() < 80) {
            this.remember(suspicious, now);
        }
    }

    private void remember(BlockPos pos, long now) {
        if (!this.field_70170_p.func_175723_af().func_177746_a(pos)) {
            return;
        }
        this.disturbance = pos.func_185334_h();
        this.disturbanceEnds = now + 100L;
        this.digReady = now + 1200L;
        this.nextWalk = now;
    }

    @Override
    public BlockPos vibrationPosition() {
        return new BlockPos(this.field_70165_t, this.field_70163_u + (double)this.func_70047_e(), this.field_70161_v);
    }

    @Override
    public int vibrationRadius() {
        return 16;
    }

    @Override
    public boolean canTriggerAvoidVibration() {
        return this.func_70089_S() && this.vibrations.canReceive();
    }

    @Override
    public boolean accepts(FFDVibrations.Event event, int frequency, BlockPos origin, @Nullable Entity source) {
        return event != FFDVibrations.Event.FLAP && this.func_70089_S() && !this.func_175446_cd() && !this.isBurrowing() && this.field_70170_p.func_82737_E() >= this.vibrationReady && this.vibrations.canReceive() && this.field_70170_p.func_175723_af().func_177746_a(origin) && (!(source instanceof EntityLivingBase) || this.canTarget(source));
    }

    @Override
    public void offer(FFDVibrations.Event event, int frequency, Vec3d origin, @Nullable Entity source, float distance, long tick) {
        this.vibrations.offer(event, frequency, origin, source, distance, tick);
    }

    private void trackReceiver() {
        BlockPos pos = this.vibrationPosition();
        if (this.receiverPosition != null && this.receiverPosition.func_177958_n() >> 4 == pos.func_177958_n() >> 4 && this.receiverPosition.func_177952_p() >> 4 == pos.func_177952_p() >> 4) {
            return;
        }
        this.untrackReceiver();
        FFDVibrations.track(this.field_70170_p, this);
        this.receiverPosition = pos;
    }

    private void untrackReceiver() {
        if (this.receiverPosition != null) {
            FFDVibrations.untrack(this.field_70170_p, this, this.receiverPosition);
            this.receiverPosition = null;
        }
    }

    public void onAddedToWorld() {
        super.onAddedToWorld();
        if (!this.field_70170_p.field_72995_K && !this.func_175446_cd()) {
            this.trackReceiver();
        }
    }

    public void onRemovedFromWorld() {
        this.untrackReceiver();
        super.onRemovedFromWorld();
    }

    public void func_70106_y() {
        this.untrackReceiver();
        super.func_70106_y();
    }

    public void func_70071_h_() {
        super.func_70071_h_();
        if (!this.field_70170_p.field_72995_K || !this.func_70089_S()) {
            return;
        }
        int heartbeatInterval = 40 - MathHelper.func_76141_d((float)(30.0f * Math.min(1.0f, (float)this.getAngerLevel() / 80.0f)));
        if (this.field_70173_aa % heartbeatInterval == 0) {
            this.heartAnimation = 10;
            if (!this.func_174814_R()) {
                this.field_70170_p.func_184134_a(this.field_70165_t, this.field_70163_u, this.field_70161_v, FFDSounds.WARDEN_HEARTBEAT, this.func_184176_by(), 5.0f, this.func_70647_i(), false);
            }
        }
        this.previousHeartAnimation = this.heartAnimation;
        this.previousTendrilAnimation = this.tendrilAnimation;
        if (this.heartAnimation > 0) {
            --this.heartAnimation;
        }
        if (this.tendrilAnimation > 0) {
            --this.tendrilAnimation;
        }
        if (this.isBurrowing() && this.getActionAge(0.0f) < 90.0f) {
            this.spawnBurrowingParticles();
        }
    }

    private void spawnBurrowingParticles() {
        IBlockState floor = this.field_70170_p.func_180495_p(new BlockPos(this.field_70165_t, this.field_70163_u - 0.2, this.field_70161_v));
        if (floor.func_185901_i() == EnumBlockRenderType.INVISIBLE) {
            return;
        }
        int stateId = Block.func_176210_f((IBlockState)floor);
        for (int index = 0; index < 30; ++index) {
            this.field_70170_p.func_175688_a(EnumParticleTypes.BLOCK_CRACK, this.field_70165_t + (this.field_70146_Z.nextDouble() - 0.5) * 1.4, this.field_70163_u, this.field_70161_v + (this.field_70146_Z.nextDouble() - 0.5) * 1.4, 0.0, 0.0, 0.0, new int[]{stateId});
        }
    }

    public void func_70103_a(byte status) {
        if (status == 61) {
            this.tendrilAnimation = 10;
        } else {
            super.func_70103_a(status);
        }
    }

    public float getTendrilAnimation(float partialTicks) {
        return ((float)this.previousTendrilAnimation + (float)(this.tendrilAnimation - this.previousTendrilAnimation) * partialTicks) * 0.1f;
    }

    public int getAngerLevel() {
        return (Integer)this.field_70180_af.func_187225_a(ANGER);
    }

    public float getHeartAnimation(float partialTicks) {
        return ((float)this.previousHeartAnimation + (float)(this.heartAnimation - this.previousHeartAnimation) * partialTicks) * 0.1f;
    }

    public Action getAction() {
        return Action.VALUES[(Byte)this.field_70180_af.func_187225_a(ACTION)];
    }

    public float getActionAge(float partialTicks) {
        int elapsed = (int)this.field_70170_p.func_82737_E() - (Integer)this.field_70180_af.func_187225_a(ACTION_START);
        return Math.max(0.0f, (float)elapsed + partialTicks);
    }

    private boolean isBurrowing() {
        Action action = this.getAction();
        return action == Action.EMERGING || action == Action.DIGGING;
    }

    private void begin(Action action, long now) {
        this.field_70180_af.func_187227_b(ACTION, (Object)((byte)action.ordinal()));
        this.field_70180_af.func_187227_b(ACTION_START, (Object)((int)now));
        long l = this.actionEnds = action == Action.IDLE ? 0L : now + (long)action.duration;
        if (action == Action.SONIC) {
            this.sonicReleased = false;
        }
        this.updateBodySize();
        if (action != Action.IDLE && action != Action.MELEE) {
            this.func_70661_as().func_75499_g();
        }
    }

    public void func_184206_a(DataParameter<?> parameter) {
        super.func_184206_a(parameter);
        if (ACTION.equals(parameter)) {
            this.updateBodySize();
        }
    }

    private void updateBodySize() {
        this.func_70105_a(0.9f, this.isBurrowing() ? 1.0f : 2.9f);
    }

    public boolean func_70104_M() {
        return !this.isBurrowing() && super.func_70104_M();
    }

    public boolean func_184205_a(Entity vehicle, boolean force) {
        return false;
    }

    public float func_70047_e() {
        return this.isBurrowing() ? 0.85f : 2.5f;
    }

    protected ResourceLocation func_184647_J() {
        return FFDEntityLootTables.WARDEN;
    }

    protected SoundEvent func_184639_G() {
        if (this.getAction() != Action.IDLE) {
            return null;
        }
        return this.getAngerLevel() >= 80 ? FFDSounds.WARDEN_ANGRY : (this.getAngerLevel() >= 40 ? FFDSounds.WARDEN_LISTENING_ANGRY : FFDSounds.WARDEN_AMBIENT);
    }

    protected SoundEvent func_184601_bQ(DamageSource source) {
        return FFDSounds.WARDEN_HURT;
    }

    protected SoundEvent func_184615_bR() {
        return FFDSounds.WARDEN_DEATH;
    }

    protected void func_180429_a(BlockPos pos, Block block) {
        if (!this.isBurrowing()) {
            this.func_184185_a(FFDSounds.WARDEN_STEP, 1.0f, 1.0f);
        }
    }

    public void func_70014_b(NBTTagCompound tag) {
        super.func_70014_b(tag);
        tag.func_74772_a("DigReady", this.digReady);
        tag.func_74772_a("SniffReady", this.sniffReady);
        tag.func_74772_a("VibrationReady", this.vibrationReady);
        tag.func_74772_a("RecentProjectileEnds", this.recentProjectileEnds);
        tag.func_74772_a("SonicReady", this.sonicReady);
        tag.func_74757_a("SonicReleased", this.sonicReleased);
        if (this.attackTargetId != null) {
            tag.func_186854_a("AttackTarget", this.attackTargetId);
        }
        tag.func_74772_a("ActionEnds", this.actionEnds);
        tag.func_74768_a("ActionStart", ((Integer)this.field_70180_af.func_187225_a(ACTION_START)).intValue());
        tag.func_74778_a("Action", this.getAction().name());
        if (this.disturbance != null) {
            tag.func_74772_a("Disturbance", this.disturbance.func_177986_g());
            tag.func_74772_a("DisturbanceEnds", this.disturbanceEnds);
        }
        NBTTagList suspects = new NBTTagList();
        for (Map.Entry<UUID, Integer> entry : this.anger.entrySet()) {
            NBTTagCompound suspect = new NBTTagCompound();
            suspect.func_186854_a("Id", entry.getKey());
            suspect.func_74768_a("Anger", entry.getValue().intValue());
            suspects.func_74742_a((NBTBase)suspect);
        }
        tag.func_74782_a("Suspects", (NBTBase)suspects);
        tag.func_74782_a("Vibrations", (NBTBase)this.vibrations.write());
    }

    public void func_70037_a(NBTTagCompound tag) {
        super.func_70037_a(tag);
        if (tag.func_74764_b("DigReady")) {
            this.digReady = tag.func_74763_f("DigReady");
        }
        if (tag.func_74764_b("SniffReady")) {
            this.sniffReady = tag.func_74763_f("SniffReady");
        }
        this.vibrationReady = tag.func_74763_f("VibrationReady");
        this.recentProjectileEnds = tag.func_74763_f("RecentProjectileEnds");
        this.sonicReady = tag.func_74763_f("SonicReady");
        this.sonicReleased = tag.func_74767_n("SonicReleased");
        this.attackTargetId = tag.func_186855_b("AttackTarget") ? tag.func_186857_a("AttackTarget") : null;
        this.actionEnds = tag.func_74763_f("ActionEnds");
        this.field_70180_af.func_187227_b(ACTION, (Object)((byte)Action.read(tag.func_74779_i("Action")).ordinal()));
        this.field_70180_af.func_187227_b(ACTION_START, (Object)tag.func_74762_e("ActionStart"));
        this.updateBodySize();
        this.disturbance = tag.func_74764_b("Disturbance") ? BlockPos.func_177969_a((long)tag.func_74763_f("Disturbance")) : null;
        this.disturbanceEnds = tag.func_74763_f("DisturbanceEnds");
        this.anger.clear();
        NBTTagList suspects = tag.func_150295_c("Suspects", 10);
        for (int index = 0; index < suspects.func_74745_c(); ++index) {
            NBTTagCompound suspect = suspects.func_150305_b(index);
            if (!suspect.func_186855_b("Id") || suspect.func_74762_e("Anger") <= 0) continue;
            this.anger.put(suspect.func_186857_a("Id"), Math.min(150, suspect.func_74762_e("Anger")));
        }
        this.syncAnger();
        this.vibrations.read(tag.func_74775_l("Vibrations"));
    }

    public static enum Action {
        IDLE(0),
        EMERGING(134),
        DIGGING(100),
        SNIFFING(84),
        ROARING(84),
        MELEE(18),
        SONIC(60);

        private static final Action[] VALUES;
        private final int duration;

        private Action(int duration) {
            this.duration = duration;
        }

        private static Action read(String name) {
            for (Action action : VALUES) {
                if (!action.name().equals(name)) continue;
                return action;
            }
            return IDLE;
        }

        static {
            VALUES = Action.values();
        }
    }
}

