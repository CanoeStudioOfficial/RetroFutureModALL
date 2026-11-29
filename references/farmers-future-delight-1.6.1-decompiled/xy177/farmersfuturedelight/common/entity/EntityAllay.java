/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.enchantment.EnchantmentHelper
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.MoverType
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAISwimming
 *  net.minecraft.entity.ai.EntityFlyHelper
 *  net.minecraft.entity.ai.EntityMoveHelper$Action
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.passive.EntityFlying
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.pathfinding.FlyingNodeProcessor
 *  net.minecraft.pathfinding.PathFinder
 *  net.minecraft.pathfinding.PathNavigate
 *  net.minecraft.pathfinding.PathNavigateFlying
 *  net.minecraft.pathfinding.PathNodeType
 *  net.minecraft.pathfinding.PathPoint
 *  net.minecraft.potion.PotionUtils
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EntitySelectors
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.GameType
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.event.ForgeEventFactory
 *  net.minecraftforge.items.ItemHandlerHelper
 */
package xy177.farmersfuturedelight.common.entity;

import java.util.List;
import java.util.Objects;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityFlyHelper;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.passive.EntityFlying;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.FlyingNodeProcessor;
import net.minecraft.pathfinding.PathFinder;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.PathNavigateFlying;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.potion.PotionUtils;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.GameType;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.items.ItemHandlerHelper;
import xy177.farmersfuturedelight.common.FFDAllayJukeboxes;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.vibration.FFDVibrations;
import xy177.farmersfuturedelight.common.vibration.SculkVibrationQueue;

public class EntityAllay
extends EntityLiving
implements EntityFlying,
FFDVibrations.Receiver {
    private static final DataParameter<Boolean> DANCING = EntityDataManager.func_187226_a(EntityAllay.class, (DataSerializer)DataSerializers.field_187198_h);
    private static final DataParameter<Boolean> CAN_DUPLICATE = EntityDataManager.func_187226_a(EntityAllay.class, (DataSerializer)DataSerializers.field_187198_h);
    private static final String LIKED_PLAYER_TAG = "LikedPlayer";
    private static final String NOTE_BLOCK_TAG = "NoteBlock";
    private static final String NOTE_BLOCK_DIMENSION_TAG = "NoteBlockDimension";
    private static final String NOTE_BLOCK_TICKS_TAG = "NoteBlockTicks";
    private static final String DUPLICATE_COOLDOWN_TAG = "DuplicateCooldown";
    private static final String COLLECTED_ITEMS_TAG = "CollectedItems";
    private static final String PICKUP_COOLDOWN_TAG = "PickupCooldown";
    private static final String VIBRATIONS_TAG = "Vibrations";
    private static final float[] THROW_PITCHES = new float[]{0.5625f, 0.625f, 0.75f, 0.9375f, 1.0f, 1.0f, 1.125f, 1.25f, 1.5f, 1.875f, 2.0f, 2.25f, 2.5f, 3.0f, 3.75f, 4.0f};
    private final SculkVibrationQueue vibrations = new SculkVibrationQueue();
    private ItemStack collectedItems = ItemStack.field_190927_a;
    private int duplicateCooldown;
    private int noteBlockDimension;
    private int noteBlockTicks;
    private int pickupCooldown;
    private int panicTicks;
    private int nextHurtScan;
    private boolean hurtByPanicSource;
    private double leashAngularMomentum;
    private int nextItemScan;
    private int nextLookTick;
    private int idleUntil;
    private int nextNavigationRepathTick;
    private int deliveryUntil;
    private boolean followingRecipient;
    private float holdingItemAnimation;
    private float previousHoldingItemAnimation;
    private float dancingAnimationTicks;
    private float spinningAnimationTicks;
    private float previousSpinningAnimationTicks;
    @Nullable
    private UUID likedPlayer;
    @Nullable
    private BlockPos deliveryPosition;
    @Nullable
    private EntityPlayer deliveryPlayer;
    @Nullable
    private BlockPos receiverPosition;
    @Nullable
    private BlockPos noteBlockPos;
    @Nullable
    private BlockPos jukeboxPos;
    @Nullable
    private BlockPos navigationPositionTarget;
    @Nullable
    private Entity navigationEntityTarget;
    @Nullable
    private EntityItem itemTarget;
    @Nullable
    private EntityLivingBase lookTarget;

    public EntityAllay(World world) {
        super(world);
        this.field_70765_h = new EntityFlyHelper(this){

            public void func_75641_c() {
                this.field_75648_a.func_189654_d(true);
                if (this.field_188491_h != EntityMoveHelper.Action.MOVE_TO) {
                    this.field_75648_a.func_70657_f(0.0f);
                    this.field_75648_a.func_191989_p(0.0f);
                    return;
                }
                this.field_188491_h = EntityMoveHelper.Action.WAIT;
                double dx = this.field_75646_b - this.field_75648_a.field_70165_t;
                double dy = this.field_75647_c - this.field_75648_a.field_70163_u;
                double dz = this.field_75644_d - this.field_75648_a.field_70161_v;
                if (dx * dx + dy * dy + dz * dz < 2.500000277905201E-7) {
                    this.field_75648_a.func_70657_f(0.0f);
                    this.field_75648_a.func_191989_p(0.0f);
                    return;
                }
                float yaw = (float)(MathHelper.func_181159_b((double)dz, (double)dx) * 57.2957763671875) - 90.0f;
                this.field_75648_a.field_70177_z = this.func_75639_a(this.field_75648_a.field_70177_z, yaw, 90.0f);
                float movementSpeed = (float)(this.field_75645_e * this.field_75648_a.func_110148_a(this.field_75648_a.field_70122_E ? SharedMonsterAttributes.field_111263_d : SharedMonsterAttributes.field_193334_e).func_111126_e());
                this.field_75648_a.func_70659_e(movementSpeed);
                double horizontalDistance = Math.sqrt(dx * dx + dz * dz);
                if (Math.abs(dy) > 1.0E-5 || horizontalDistance > 1.0E-5) {
                    float pitch = (float)(-(MathHelper.func_181159_b((double)dy, (double)horizontalDistance) * 57.2957763671875));
                    this.field_75648_a.field_70125_A = this.func_75639_a(this.field_75648_a.field_70125_A, pitch, 20.0f);
                    this.field_75648_a.func_70657_f(dy > 0.0 ? movementSpeed : -movementSpeed);
                }
            }
        };
        this.func_189654_d(true);
        this.nextItemScan = this.field_70146_Z.nextInt(20) + 1;
        this.nextHurtScan = this.field_70146_Z.nextInt(20) + 1;
        this.nextLookTick = 30 + this.field_70146_Z.nextInt(31);
        this.func_70105_a(0.35f, 0.6f);
        this.func_184642_a(EntityEquipmentSlot.MAINHAND, 1.0f);
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(DANCING, (Object)false);
        this.field_70180_af.func_187214_a(CAN_DUPLICATE, (Object)true);
    }

    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
    }

    protected PathNavigate func_175447_b(World world) {
        PathNavigateFlying navigator = new PathNavigateFlying(this, world){

            protected PathFinder func_179679_a() {
                this.field_179695_a = new AllayFlyingNodeProcessor();
                return new PathFinder(this.field_179695_a);
            }

            protected void func_75508_h() {
                boolean atWaypoint;
                Vec3d position = this.func_75502_i();
                int index = this.field_75514_c.func_75873_e();
                PathPoint node = this.field_75514_c.func_75877_a(index);
                Vec3d waypoint = this.field_75514_c.func_75881_a((Entity)this.field_75515_a, index);
                float horizontalReach = 0.75f - this.field_75515_a.field_70130_N * 0.5f;
                Vec3d offset = waypoint.func_178788_d(position);
                boolean bl = atWaypoint = Math.abs(offset.field_72450_a) < (double)horizontalReach && Math.abs(offset.field_72448_b) < 1.0 && Math.abs(offset.field_72449_c) < (double)horizontalReach;
                if (atWaypoint || this.canAdvance(node, index, position, waypoint, offset)) {
                    this.field_75514_c.func_75875_a();
                }
                this.func_179677_a(position);
            }

            private boolean canAdvance(PathPoint node, int index, Vec3d position, Vec3d waypoint, Vec3d offset) {
                double distance = offset.func_189985_c();
                if (index + 1 >= this.field_75514_c.func_75874_d() || distance >= 4.0 || node.field_186287_m == PathNodeType.DANGER_FIRE || node.field_186287_m == PathNodeType.DANGER_OTHER || node.field_186287_m == PathNodeType.DANGER_CACTUS) {
                    return false;
                }
                if (this.field_75513_b.func_147447_a(position, waypoint.func_72441_c(0.0, (double)this.field_75515_a.field_70131_O * 0.5, 0.0), true, false, false) == null) {
                    return true;
                }
                Vec3d next = this.field_75514_c.func_75881_a((Entity)this.field_75515_a, index + 1).func_178788_d(position);
                return (next.func_189985_c() < distance || distance < 0.5) && next.func_72430_b(offset) < 0.0;
            }
        };
        navigator.func_192879_a(false);
        navigator.func_192878_b(true);
        navigator.func_192877_c(true);
        return navigator;
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_193334_e);
        this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e).func_111128_a(2.0);
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(20.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.1);
        this.func_110148_a(SharedMonsterAttributes.field_193334_e).func_111128_a(0.1);
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(48.0);
    }

    public void func_191986_a(float strafe, float vertical, float forward) {
        if (this.func_70613_aW() || this.func_184186_bw()) {
            boolean inFluid;
            boolean bl = inFluid = this.func_70090_H() || this.func_180799_ab();
            float drag = this.func_180799_ab() ? 0.5f : (this.func_70090_H() ? 0.8f : 0.91f);
            this.func_191958_b(strafe, vertical, forward, inFluid ? 0.02f : this.func_70689_ay());
            this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
            this.field_70159_w *= (double)drag;
            this.field_70181_x *= (double)drag;
            this.field_70179_y *= (double)drag;
        }
        this.field_184618_aE = this.field_70721_aZ;
        double dx = this.field_70165_t - this.field_70169_q;
        double dy = this.field_70163_u - this.field_70167_r;
        double dz = this.field_70161_v - this.field_70166_s;
        float swing = Math.min(1.0f, MathHelper.func_76133_a((double)(dx * dx + dy * dy + dz * dz)) * 4.0f);
        this.field_70721_aZ += (swing - this.field_70721_aZ) * 0.4f;
        this.field_184619_aG += this.field_70721_aZ;
    }

    public void func_70636_d() {
        SculkVibrationQueue.Signal signal;
        if (!this.field_70170_p.field_72995_K && this.pickupCooldown > 0) {
            --this.pickupCooldown;
        }
        super.func_70636_d();
        this.previousHoldingItemAnimation = this.holdingItemAnimation;
        this.holdingItemAnimation = MathHelper.func_76131_a((float)(this.holdingItemAnimation + (this.hasCarriedItem() ? 0.2f : -0.2f)), (float)0.0f, (float)1.0f);
        if (this.field_70170_p.field_72995_K) {
            this.updateClientAnimationState();
            return;
        }
        if (this.field_70173_aa % 10 == 0 && this.func_70089_S() && this.func_110143_aJ() < this.func_110138_aP()) {
            this.func_70691_i(1.0f);
        }
        if (this.duplicateCooldown > 0 && --this.duplicateCooldown == 0) {
            this.field_70180_af.func_187227_b(CAN_DUPLICATE, (Object)true);
        }
        if (this.noteBlockTicks > 0) {
            --this.noteBlockTicks;
        }
        if (this.field_70173_aa % 20 == 0) {
            this.updateDanceState();
        }
        if (!this.func_70089_S()) {
            return;
        }
        if (!this.func_175446_cd()) {
            this.collectNearbyItems();
            this.trackReceiver();
        }
        if ((signal = this.vibrations.tick((WorldServer)this.field_70170_p, this.vibrationPosition())) != null) {
            this.hearNoteBlock(new BlockPos(signal.origin));
        }
    }

    protected void func_70619_bc() {
        boolean startedDelivery;
        BlockPos recipient;
        EntityPlayer owner;
        if (!this.func_70089_S()) {
            return;
        }
        if (this.noteBlockPos != null && !this.hasValidNoteBlock()) {
            this.noteBlockPos = null;
            this.noteBlockTicks = 0;
        }
        this.updateItemTarget();
        if (this.updatePanic()) {
            return;
        }
        EntityPlayer entityPlayer = owner = this.noteBlockPos == null ? this.getLikedPlayer() : null;
        BlockPos blockPos = this.noteBlockPos == null ? (owner == null ? null : owner.func_180425_c()) : (recipient = this.noteBlockPos.func_177984_a());
        Vec3d aim = recipient == null ? null : (owner == null ? FFDVibrations.center(recipient) : owner.func_174824_e(1.0f));
        boolean pursuingItem = this.itemTarget != null && this.pickupCooldown == 0 && this.func_70068_e((Entity)this.itemTarget) < 1024.0 && this.field_70170_p.func_175723_af().func_177746_a(this.itemTarget.func_180425_c());
        boolean canDeliver = aim != null && !this.collectedItems.func_190926_b();
        boolean bl = startedDelivery = canDeliver && this.deliveryUntil == 0;
        if (startedDelivery) {
            this.stopNavigation();
            this.followingRecipient = false;
            this.deliveryUntil = this.field_70173_aa + 20;
            this.deliveryPosition = recipient;
            this.deliveryPlayer = owner;
        }
        if (!canDeliver || this.field_70173_aa > this.deliveryUntil) {
            this.deliveryUntil = 0;
        } else if (this.vibrationLocation().func_72436_e(aim) < 9.0) {
            this.throwCollectedItem(aim);
        }
        if (!canDeliver && aim != null && this.func_174791_d().func_72436_e(aim) >= 256.0 && this.followRecipient(recipient, aim)) {
            return;
        }
        if (!startedDelivery && pursuingItem) {
            this.followingRecipient = false;
            this.func_70671_ap().func_75651_a((Entity)this.itemTarget, 45.0f, 90.0f);
            this.navigateToEntity((Entity)this.itemTarget, 1.75);
            return;
        }
        if (this.deliveryPosition != null && (startedDelivery || !this.func_70661_as().func_75500_f())) {
            this.updateDeliveryPath();
            return;
        }
        if (!canDeliver && aim != null && this.followingRecipient && this.followRecipient(recipient, aim)) {
            return;
        }
        if (this.navigationEntityTarget != null && !this.func_70661_as().func_75500_f()) {
            return;
        }
        this.followingRecipient = false;
        if (this.navigationEntityTarget != null || this.navigationPositionTarget != null) {
            this.stopNavigation();
        }
        this.updateIdle();
    }

    protected float func_70599_aP() {
        return 0.4f;
    }

    protected void func_180429_a(BlockPos pos, Block block) {
    }

    protected void func_184231_a(double y, boolean grounded, IBlockState state, BlockPos pos) {
    }

    protected boolean func_70692_ba() {
        return false;
    }

    protected SoundEvent func_184639_G() {
        return this.hasCarriedItem() ? FFDSounds.ALLAY_AMBIENT_WITH_ITEM : FFDSounds.ALLAY_AMBIENT_WITHOUT_ITEM;
    }

    protected SoundEvent func_184601_bQ(DamageSource source) {
        return FFDSounds.ALLAY_HURT;
    }

    protected SoundEvent func_184615_bR() {
        return FFDSounds.ALLAY_DEATH;
    }

    public boolean func_70097_a(DamageSource source, float amount) {
        if (this.isLikedPlayer(source.func_76346_g())) {
            return false;
        }
        return super.func_70097_a(source, amount);
    }

    protected void func_110159_bB() {
        super.func_110159_bB();
        Entity holder = this.func_110166_bE();
        if (!this.func_110167_bD() || holder == null || holder.field_70170_p != this.field_70170_p) {
            this.leashAngularMomentum = 0.0;
            return;
        }
        double distance = this.func_70032_d(holder);
        if (distance > 12.0) {
            this.func_110160_i(true, this.field_70170_p.func_82736_K().func_82766_b("doEntityDrops"));
            return;
        }
        if (distance > 6.0 - (double)holder.field_70130_N - (double)this.field_70130_N) {
            Vec3d attachment = new Vec3d(0.0, (double)this.field_70131_O * 0.5, (double)this.field_70130_N * 0.5).func_178785_b(-this.field_70177_z * ((float)Math.PI / 180));
            Vec3d offset = holder.func_174791_d().func_72441_c(0.0, (double)holder.field_70131_O * 0.5, 0.0).func_178788_d(this.func_174791_d().func_178787_e(attachment));
            double length = offset.func_72433_c();
            if (length >= 6.0) {
                Vec3d force = offset.func_186678_a((length - 6.0) / length);
                this.leashAngularMomentum += 10.0 * (attachment.field_72449_c * force.field_72450_a - attachment.field_72450_a * force.field_72449_c);
                Vec3d velocity = new Vec3d(this.field_70159_w, this.field_70181_x, this.field_70179_y);
                if (velocity.func_72430_b(force) >= 0.0) {
                    force = force.func_186678_a(0.3);
                }
                this.field_70159_w += force.field_72450_a * 0.8 + (holder.field_70159_w - this.field_70159_w) * 0.11;
                this.field_70181_x += force.field_72448_b * 0.2 + (holder.field_70181_x - this.field_70181_x) * 0.11;
                this.field_70179_y += force.field_72449_c * 0.8 + (holder.field_70179_y - this.field_70179_y) * 0.11;
            }
        }
        this.field_70177_z -= (float)this.leashAngularMomentum;
        this.leashAngularMomentum *= this.field_70122_E ? (double)(this.field_70170_p.func_180495_p((BlockPos)this.func_180425_c().func_177977_b()).func_177230_c().field_149765_K * 0.91f) : (this.func_70090_H() || this.func_180799_ab() ? (double)0.8f : (double)0.91f);
    }

    public boolean func_184191_r(Entity other) {
        return this.isLikedPlayer(other) || super.func_184191_r(other);
    }

    private boolean isLikedPlayer(@Nullable Entity other) {
        return this.likedPlayer != null && other instanceof EntityPlayer && this.likedPlayer.equals(other.func_110124_au());
    }

    protected void func_82160_b(boolean recentlyHit, int lootingModifier) {
        ItemStack sample = this.func_184614_ca();
        this.setCarriedItem(ItemStack.field_190927_a);
        super.func_82160_b(recentlyHit, lootingModifier);
        if (!sample.func_190926_b() && !EnchantmentHelper.func_190939_c((ItemStack)sample)) {
            this.func_70099_a(sample, 0.0f);
        }
        if (!this.collectedItems.func_190926_b()) {
            this.func_70099_a(this.collectedItems, 0.0f);
            this.collectedItems = ItemStack.field_190927_a;
        }
    }

    public boolean func_98052_bS() {
        return false;
    }

    public boolean func_184645_a(EntityPlayer player, EnumHand hand) {
        Item amethystShard;
        ItemStack held = player.func_184586_b(hand);
        Item item = amethystShard = FFDItems.isAmethystEnabled() ? FFDItems.effectiveItem(FFDItems.AMETHYST_SHARD) : null;
        if (!held.func_190926_b() && amethystShard != null && held.func_77973_b() == amethystShard && this.isDancing() && ((Boolean)this.field_70180_af.func_187225_a(CAN_DUPLICATE)).booleanValue()) {
            if (!this.field_70170_p.field_72995_K) {
                this.duplicate(player, held);
            }
            return true;
        }
        ItemStack carried = this.func_184614_ca();
        if (hand == EnumHand.MAIN_HAND && held.func_190926_b() && !carried.func_190926_b()) {
            if (!this.field_70170_p.field_72995_K) {
                this.setCarriedItem(ItemStack.field_190927_a);
                this.func_184609_a(EnumHand.MAIN_HAND);
                ItemHandlerHelper.giveItemToPlayer((EntityPlayer)player, (ItemStack)carried);
                if (!this.collectedItems.func_190926_b() && this.spawnDelivery(this.collectedItems, this.func_174791_d(), 0.3, 0.3, 0.3, 0.3)) {
                    this.collectedItems = ItemStack.field_190927_a;
                }
                this.func_184185_a(FFDSounds.ALLAY_ITEM_TAKEN, 2.0f, 1.0f);
                this.likedPlayer = null;
                this.itemTarget = null;
                this.deliveryUntil = 0;
                this.stopNavigation();
            }
            return true;
        }
        if (!held.func_190926_b() && carried.func_190926_b()) {
            if (!this.field_70170_p.field_72995_K) {
                ItemStack given = held.func_77946_l();
                given.func_190920_e(1);
                this.setCarriedItem(given);
                if (!player.field_71075_bZ.field_75098_d) {
                    held.func_190918_g(1);
                }
                this.likedPlayer = player.func_110124_au();
                this.itemTarget = null;
                this.stopNavigation();
                this.func_184185_a(FFDSounds.ALLAY_ITEM_GIVEN, 2.0f, 1.0f);
            }
            return true;
        }
        return false;
    }

    private boolean isMatchingSample(ItemStack stack) {
        ItemStack sample = this.func_184614_ca();
        if (sample.func_190926_b() || stack.func_190926_b() || sample.func_77973_b() != stack.func_77973_b() || sample.func_77981_g() && sample.func_77960_j() != stack.func_77960_j()) {
            return false;
        }
        return sample.func_77973_b() != Items.field_151068_bn && sample.func_77973_b() != Items.field_185155_bH && sample.func_77973_b() != Items.field_185156_bI && sample.func_77973_b() != Items.field_185167_i || EntityAllay.samePotion(sample, stack);
    }

    public boolean isDancing() {
        return (Boolean)this.field_70180_af.func_187225_a(DANCING);
    }

    public float getHoldingItemAnimation(float partialTicks) {
        return this.previousHoldingItemAnimation + (this.holdingItemAnimation - this.previousHoldingItemAnimation) * partialTicks;
    }

    public boolean isSpinning() {
        return this.dancingAnimationTicks % 55.0f < 15.0f;
    }

    public float getSpinningProgress(float partialTicks) {
        float progress = this.previousSpinningAnimationTicks + (this.spinningAnimationTicks - this.previousSpinningAnimationTicks) * partialTicks;
        return MathHelper.func_76131_a((float)(progress / 15.0f), (float)0.0f, (float)1.0f);
    }

    private void updateClientAnimationState() {
        if (this.isDancing()) {
            this.dancingAnimationTicks += 1.0f;
            this.previousSpinningAnimationTicks = this.spinningAnimationTicks;
            this.spinningAnimationTicks = MathHelper.func_76131_a((float)(this.spinningAnimationTicks + (this.isSpinning() ? 1.0f : -1.0f)), (float)0.0f, (float)15.0f);
        } else {
            this.dancingAnimationTicks = 0.0f;
            this.spinningAnimationTicks = 0.0f;
            this.previousSpinningAnimationTicks = 0.0f;
        }
    }

    private boolean hasValidNoteBlock() {
        return this.noteBlockPos != null && this.noteBlockTicks > 0 && this.isNearBoundNoteBlock() && this.field_70170_p.func_180495_p(this.noteBlockPos).func_177230_c() == Blocks.field_150323_B;
    }

    private boolean isNearBoundNoteBlock() {
        BlockPos pos = this.func_180425_c();
        return this.noteBlockDimension == this.field_70170_p.field_73011_w.getDimension() && Math.abs(pos.func_177958_n() - this.noteBlockPos.func_177958_n()) <= 1024 && Math.abs(pos.func_177956_o() - this.noteBlockPos.func_177956_o()) <= 1024 && Math.abs(pos.func_177952_p() - this.noteBlockPos.func_177952_p()) <= 1024;
    }

    private void hearNoteBlock(BlockPos position) {
        if (this.noteBlockPos == null || this.noteBlockDimension == this.field_70170_p.field_73011_w.getDimension() && this.noteBlockPos.equals((Object)position)) {
            this.noteBlockPos = position.func_185334_h();
            this.noteBlockDimension = this.field_70170_p.field_73011_w.getDimension();
            this.noteBlockTicks = 600;
        }
    }

    @Override
    public BlockPos vibrationPosition() {
        return new BlockPos(this.vibrationLocation());
    }

    @Override
    public Vec3d vibrationLocation() {
        return new Vec3d(this.field_70165_t, this.field_70163_u + (double)this.func_70047_e(), this.field_70161_v);
    }

    @Override
    public int vibrationRadius() {
        return 16;
    }

    @Override
    public boolean accepts(FFDVibrations.Event event, int frequency, BlockPos origin, @Nullable Entity source) {
        return event == FFDVibrations.Event.NOTE_BLOCK_PLAY && this.func_70089_S() && !this.func_175446_cd() && this.vibrations.canReceive() && this.field_70170_p.func_175723_af().func_177746_a(origin) && (this.noteBlockPos == null || this.noteBlockPos.equals((Object)origin) && this.isNearBoundNoteBlock());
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

    public void setJukeboxPlaying(BlockPos position, boolean playing) {
        if (this.field_70170_p.field_72995_K || this.func_175446_cd() || !this.func_70089_S()) {
            return;
        }
        if (playing) {
            if (this.panicTicks == 0 && !this.isDancing()) {
                this.jukeboxPos = position.func_185334_h();
                this.field_70180_af.func_187227_b(DANCING, (Object)true);
            }
        } else if (position.equals((Object)this.jukeboxPos)) {
            this.jukeboxPos = null;
            this.field_70180_af.func_187227_b(DANCING, (Object)false);
        }
    }

    private void duplicate(EntityPlayer player, ItemStack shard) {
        EntityAllay copy = new EntityAllay(this.field_70170_p);
        copy.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        copy.func_110163_bv();
        copy.setDuplicateCooldown(6000);
        if (!this.field_70170_p.func_72838_d((Entity)copy)) {
            return;
        }
        this.setDuplicateCooldown(6000);
        if (!player.field_71075_bZ.field_75098_d) {
            shard.func_190918_g(1);
        }
        this.func_184185_a(FFDSounds.AMETHYST_BLOCK_CHIME, 2.0f, 1.0f);
        this.field_70170_p.func_72960_a((Entity)this, (byte)18);
    }

    private void setDuplicateCooldown(int ticks) {
        this.duplicateCooldown = Math.max(0, ticks);
        this.field_70180_af.func_187227_b(CAN_DUPLICATE, (Object)(this.duplicateCooldown == 0 ? 1 : 0));
    }

    public void func_70103_a(byte id) {
        if (id == 18) {
            for (int index = 0; index < 3; ++index) {
                double x = this.field_70165_t + (this.field_70146_Z.nextDouble() - 0.5) * (double)this.field_70130_N;
                double y = this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O;
                double z = this.field_70161_v + (this.field_70146_Z.nextDouble() - 0.5) * (double)this.field_70130_N;
                this.field_70170_p.func_175688_a(EnumParticleTypes.HEART, x, y, z, this.field_70146_Z.nextGaussian() * 0.02, this.field_70146_Z.nextGaussian() * 0.02, this.field_70146_Z.nextGaussian() * 0.02, new int[0]);
            }
            return;
        }
        super.func_70103_a(id);
    }

    private void updateDanceState() {
        if (this.jukeboxPos != null && (this.func_174831_c(this.jukeboxPos) >= 100.0 || !FFDAllayJukeboxes.isPlaying(this.field_70170_p, this.jukeboxPos))) {
            this.jukeboxPos = null;
            this.field_70180_af.func_187227_b(DANCING, (Object)false);
        }
    }

    private void updateItemTarget() {
        if (this.field_70173_aa >= this.nextItemScan) {
            this.itemTarget = this.hasCarriedItem() && ForgeEventFactory.getMobGriefingEvent((World)this.field_70170_p, (Entity)this) ? this.findMatchingItem() : null;
            this.nextItemScan = this.field_70173_aa + 20;
        }
    }

    private void collectNearbyItems() {
        if (this.pickupCooldown > 0 || !this.hasCarriedItem() || !ForgeEventFactory.getMobGriefingEvent((World)this.field_70170_p, (Entity)this)) {
            return;
        }
        List nearby = this.field_70170_p.func_175647_a(EntityItem.class, this.func_174813_aQ().func_186662_g(1.0), item -> !item.func_174874_s() && this.canCollect((EntityItem)item));
        for (EntityItem item2 : nearby) {
            this.collect(item2);
        }
    }

    @Nullable
    private EntityItem findMatchingItem() {
        List items = this.field_70170_p.func_175647_a(EntityItem.class, this.func_174813_aQ().func_72314_b(32.0, 16.0, 32.0), this::canCollect);
        EntityItem closest = null;
        double closestDistance = 1024.0;
        Vec3d eye = this.vibrationLocation();
        for (EntityItem item : items) {
            double distance = this.func_70068_e((Entity)item);
            if (!(distance < closestDistance) || this.field_70170_p.func_147447_a(eye, item.func_174824_e(1.0f), false, true, false) != null) continue;
            closestDistance = distance;
            closest = item;
        }
        return closest;
    }

    private boolean canCollect(EntityItem item) {
        if (!item.func_70089_S()) {
            return false;
        }
        ItemStack stack = item.func_92059_d();
        if (!this.isMatchingSample(stack)) {
            return false;
        }
        return this.collectedItems.func_190926_b() || this.collectedItems.func_190916_E() < this.collectedItems.func_77976_d() && ItemHandlerHelper.canItemStacksStack((ItemStack)this.collectedItems, (ItemStack)stack);
    }

    private static boolean samePotion(ItemStack sample, ItemStack stack) {
        if (PotionUtils.func_185191_c((ItemStack)sample) != PotionUtils.func_185191_c((ItemStack)stack) || !PotionUtils.func_185190_b((ItemStack)sample).equals(PotionUtils.func_185190_b((ItemStack)stack))) {
            return false;
        }
        NBTTagCompound sampleTag = sample.func_77978_p();
        NBTTagCompound stackTag = stack.func_77978_p();
        return Objects.equals(sampleTag == null ? null : sampleTag.func_74781_a("CustomPotionColor"), stackTag == null ? null : stackTag.func_74781_a("CustomPotionColor"));
    }

    private void collect(EntityItem item) {
        if (!this.canCollect(item)) {
            return;
        }
        ItemStack dropped = item.func_92059_d();
        int amount = Math.min(dropped.func_77976_d() - this.collectedItems.func_190916_E(), dropped.func_190916_E());
        this.func_71001_a((Entity)item, amount);
        if (this.collectedItems.func_190926_b()) {
            this.collectedItems = dropped.func_77979_a(amount);
        } else {
            this.collectedItems.func_190917_f(amount);
            dropped.func_190918_g(amount);
        }
        if (dropped.func_190926_b()) {
            item.func_70106_y();
        } else {
            item.func_92058_a(dropped);
        }
    }

    private void updateDeliveryPath() {
        BlockPos target = this.deliveryPlayer == null ? this.deliveryPosition : this.deliveryPlayer.func_180425_c();
        this.lookAt(this.deliveryPlayer == null ? FFDVibrations.center(target) : this.deliveryPlayer.func_174824_e(1.0f));
        this.navigateToPosition(target, 2.25, 3);
    }

    private boolean followRecipient(BlockPos recipient, Vec3d aim) {
        if (this.followingRecipient ? this.distanceToBlock(recipient) <= 4 : this.func_174791_d().func_72436_e(aim) < 256.0) {
            return false;
        }
        if (this.navigationEntityTarget != null || this.deliveryPosition != null) {
            this.stopNavigation();
        }
        this.followingRecipient = true;
        this.lookAt(aim);
        this.navigateToPosition(recipient, 2.25, 4);
        return true;
    }

    private void lookAt(Vec3d aim) {
        this.func_70671_ap().func_75650_a(aim.field_72450_a, aim.field_72448_b, aim.field_72449_c, 45.0f, 90.0f);
    }

    private void updateIdle() {
        BlockPos target;
        if (!(this.lookTarget == null || this.lookTarget.func_70089_S() && this.func_70635_at().func_75522_a((Entity)this.lookTarget))) {
            this.lookTarget = null;
        }
        if (this.field_70173_aa >= this.nextLookTick) {
            this.nextLookTick = this.field_70173_aa + 30 + this.field_70146_Z.nextInt(31);
            this.lookTarget = null;
            double closest = 36.0;
            for (EntityLivingBase candidate : this.field_70170_p.func_175647_a(EntityLivingBase.class, this.func_174813_aQ().func_186662_g(6.0), entity -> entity != this && entity.func_70089_S() && EntitySelectors.field_180132_d.apply(entity))) {
                double distance = this.func_70068_e((Entity)candidate);
                if (!(distance <= closest) || !this.func_70635_at().func_75522_a((Entity)candidate)) continue;
                closest = distance;
                this.lookTarget = candidate;
            }
        }
        if (this.lookTarget != null) {
            this.lookAt(this.lookTarget.func_174824_e(1.0f));
        }
        if (!this.func_70661_as().func_75500_f() || this.field_70173_aa < this.idleUntil) {
            return;
        }
        int action = this.field_70146_Z.nextInt(5);
        if (action >= 2 && action < 4 && this.lookTarget != null && this.distanceToBlock(target = this.lookTarget.func_180425_c()) > 3) {
            this.func_70661_as().func_75492_a((double)target.func_177958_n() + 0.5, (double)target.func_177956_o(), (double)target.func_177952_p() + 0.5, 1.0);
            return;
        }
        if (action == 4 || action >= 2 && this.field_70146_Z.nextInt(3) == 0) {
            this.idleUntil = this.field_70173_aa + 30 + this.field_70146_Z.nextInt(31);
            return;
        }
        Vec3d view = this.func_70676_i(0.0f);
        double facing = Math.atan2(view.field_72449_c, view.field_72450_a);
        for (int attempt = 0; attempt < 10; ++attempt) {
            BlockPos target2;
            double angle = facing + (2.0 * this.field_70146_Z.nextDouble() - 1.0) * Math.PI / 2.0;
            double distance = Math.sqrt(this.field_70146_Z.nextDouble()) * Math.sqrt(2.0) * 10.0;
            double x = Math.cos(angle) * distance;
            double z = Math.sin(angle) * distance;
            if (Math.abs(x) > 10.0 || Math.abs(z) > 10.0 || !this.field_70170_p.func_175667_e(target2 = new BlockPos(this.field_70165_t + x, this.field_70163_u + (double)this.field_70146_Z.nextInt(15) - 9.0, this.field_70161_v + z)) || !this.field_70170_p.func_175723_af().func_177746_a(target2)) continue;
            while (target2.func_177956_o() < this.field_70170_p.func_72940_L() && this.field_70170_p.func_180495_p(target2).func_185904_a().func_76220_a()) {
                target2 = target2.func_177984_a();
            }
            if (target2.func_177956_o() >= this.field_70170_p.func_72940_L() || this.distanceToBlock(target2) == 0 || !this.func_70661_as().func_75492_a((double)target2.func_177958_n() + 0.5, (double)target2.func_177956_o(), (double)target2.func_177952_p() + 0.5, 1.0)) continue;
            return;
        }
    }

    private boolean updatePanic() {
        if (this.field_70173_aa >= this.nextHurtScan) {
            this.hurtByPanicSource = EntityAllay.causesPanic(this.func_189748_bU());
            this.nextHurtScan = this.field_70173_aa + 20;
        }
        if (this.panicTicks == 0) {
            if (!this.hurtByPanicSource) {
                return false;
            }
            this.panicTicks = 100 + this.field_70146_Z.nextInt(21);
            this.followingRecipient = false;
            this.stopNavigation();
        }
        --this.panicTicks;
        this.field_70180_af.func_187227_b(DANCING, (Object)false);
        if (this.func_70661_as().func_75500_f()) {
            BlockPos target;
            BlockPos blockPos = target = this.func_70027_ad() ? this.nearestPanicWater() : null;
            if (target == null) {
                target = this.randomPanicPosition();
            }
            if (target != null) {
                this.func_70661_as().func_75492_a((double)target.func_177958_n() + 0.5, (double)target.func_177956_o(), (double)target.func_177952_p() + 0.5, 2.5);
            }
        }
        return true;
    }

    private static boolean causesPanic(@Nullable DamageSource source) {
        if (source == null) {
            return false;
        }
        if (source.func_94541_c() || source.func_76352_a()) {
            return true;
        }
        switch (source.func_76355_l()) {
            case "inFire": 
            case "onFire": 
            case "lightningBolt": 
            case "lava": 
            case "hotFloor": 
            case "cactus": 
            case "freeze": 
            case "dragonBreath": 
            case "fireball": 
            case "thrown": 
            case "indirectMagic": 
            case "magic": 
            case "mob": 
            case "player": 
            case "wither": 
            case "witherSkull": 
            case "sting": 
            case "sonic_boom": 
            case "trident": 
            case "wind_charge": 
            case "mace_smash": {
                return true;
            }
        }
        return false;
    }

    @Nullable
    private BlockPos nearestPanicWater() {
        BlockPos origin = this.func_180425_c();
        if (this.field_70170_p.func_180495_p(origin).func_185890_d((IBlockAccess)this.field_70170_p, origin) != null) {
            return null;
        }
        BlockPos nearest = null;
        int distance = 6;
        for (BlockPos candidate : BlockPos.func_177975_b((BlockPos)origin.func_177982_a(-5, -1, -5), (BlockPos)origin.func_177982_a(5, 1, 5))) {
            int candidateDistance = this.distanceToBlock(candidate);
            if (candidateDistance >= distance || !this.field_70170_p.func_175667_e(candidate) || this.field_70170_p.func_180495_p(candidate).func_185904_a() != Material.field_151586_h) continue;
            nearest = candidate.func_185334_h();
            distance = candidateDistance;
        }
        return nearest;
    }

    @Nullable
    private BlockPos randomPanicPosition() {
        for (int attempt = 0; attempt < 10; ++attempt) {
            BlockPos target = this.func_180425_c().func_177982_a(this.field_70146_Z.nextInt(11) - 5, this.field_70146_Z.nextInt(9) - 4, this.field_70146_Z.nextInt(11) - 5);
            if (!this.field_70170_p.func_175667_e(target) || !this.field_70170_p.func_175723_af().func_177746_a(target)) continue;
            while (target.func_177956_o() < this.field_70170_p.func_72940_L() && this.field_70170_p.func_180495_p(target).func_185904_a().func_76220_a()) {
                target = target.func_177984_a();
            }
            Material material = this.field_70170_p.func_180495_p(target).func_185904_a();
            if (target.func_177956_o() >= this.field_70170_p.func_72940_L() || material.func_76224_d() || material == Material.field_151581_o) continue;
            return target;
        }
        return null;
    }

    private void navigateToEntity(Entity target, double speed) {
        if (this.navigationEntityTarget != target) {
            this.stopNavigation();
        }
        this.navigateToPosition(target.func_180425_c(), speed, 0);
        this.navigationEntityTarget = target;
    }

    private void navigateToPosition(BlockPos target, double speed, int closeEnough) {
        this.func_70661_as().func_75489_a(speed);
        if (this.distanceToBlock(target) <= closeEnough) {
            this.stopNavigation();
        } else if (this.navigationPositionTarget == null || this.navigationPositionTarget.func_177951_i((Vec3i)target) > 4.0 || this.func_70661_as().func_75500_f() && this.field_70173_aa >= this.nextNavigationRepathTick) {
            this.func_70661_as().func_75492_a((double)target.func_177958_n() + 0.5, (double)target.func_177956_o(), (double)target.func_177952_p() + 0.5, speed);
            this.navigationPositionTarget = target;
            this.nextNavigationRepathTick = this.field_70173_aa + 10;
        }
    }

    private int distanceToBlock(BlockPos target) {
        BlockPos pos = this.func_180425_c();
        return Math.abs(pos.func_177958_n() - target.func_177958_n()) + Math.abs(pos.func_177956_o() - target.func_177956_o()) + Math.abs(pos.func_177952_p() - target.func_177952_p());
    }

    private void stopNavigation() {
        this.func_70661_as().func_75499_g();
        this.clearNavigationTargetCache();
    }

    private void clearNavigationTargetCache() {
        this.deliveryPosition = null;
        this.deliveryPlayer = null;
        this.navigationEntityTarget = null;
        this.navigationPositionTarget = null;
        this.nextNavigationRepathTick = this.field_70173_aa;
    }

    private void throwCollectedItem(Vec3d target) {
        ItemStack single = this.collectedItems.func_77946_l();
        single.func_190920_e(1);
        if (this.spawnDelivery(single, target.func_72441_c(0.0, 1.0, 0.0), 0.2, 0.3, 0.2, 0.2)) {
            EntityPlayer owner;
            if (single.func_77973_b() == Items.field_151105_aU && this.field_70170_p.func_180495_p(new BlockPos(target).func_177977_b()).func_177230_c() == Blocks.field_150323_B && (owner = this.getLikedPlayer()) instanceof EntityPlayerMP) {
                FFDAdvancements.ALLAY_DELIVER_CAKE_TO_NOTE_BLOCK.trigger((EntityPlayerMP)owner);
            }
            this.collectedItems.func_190918_g(1);
            if (this.collectedItems.func_190926_b()) {
                this.collectedItems = ItemStack.field_190927_a;
            }
            this.pickupCooldown = 60;
            if (this.field_70170_p.func_82737_E() % 7L == 0L && this.field_70146_Z.nextDouble() < 0.9) {
                this.func_184185_a(FFDSounds.ALLAY_ITEM_THROWN, 1.0f, THROW_PITCHES[this.field_70146_Z.nextInt(THROW_PITCHES.length)]);
            }
        }
    }

    private boolean spawnDelivery(ItemStack stack, Vec3d target, double velocityX, double velocityY, double velocityZ, double eyeOffset) {
        Vec3d spawnPosition = new Vec3d(this.field_70165_t, this.field_70163_u + (double)this.func_70047_e() - eyeOffset, this.field_70161_v);
        EntityItem dropped = new EntityItem(this.field_70170_p, spawnPosition.field_72450_a, spawnPosition.field_72448_b, spawnPosition.field_72449_c, stack);
        Vec3d direction = target.func_178788_d(this.func_174791_d()).func_72432_b();
        dropped.field_70159_w = direction.field_72450_a * velocityX;
        dropped.field_70181_x = direction.field_72448_b * velocityY;
        dropped.field_70179_y = direction.field_72449_c * velocityZ;
        dropped.func_145799_b(this.func_110124_au().toString());
        dropped.func_174869_p();
        return this.field_70170_p.func_72838_d((Entity)dropped);
    }

    private void setCarriedItem(ItemStack stack) {
        this.func_184201_a(EntityEquipmentSlot.MAINHAND, stack);
    }

    private boolean hasCarriedItem() {
        return !this.func_184614_ca().func_190926_b();
    }

    @Nullable
    private EntityPlayer getLikedPlayer() {
        if (this.likedPlayer == null) {
            return null;
        }
        EntityPlayer player = this.field_70170_p.func_152378_a(this.likedPlayer);
        if (!(player instanceof EntityPlayerMP) || !player.func_70089_S() || this.func_70068_e((Entity)player) >= 4096.0) {
            return null;
        }
        GameType gameType = ((EntityPlayerMP)player).field_71134_c.func_73081_b();
        return gameType.func_77144_e() || gameType.func_77145_d() ? player : null;
    }

    public void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        if (this.likedPlayer != null) {
            compound.func_186854_a(LIKED_PLAYER_TAG, this.likedPlayer);
        }
        if (this.noteBlockPos != null) {
            compound.func_74772_a(NOTE_BLOCK_TAG, this.noteBlockPos.func_177986_g());
            compound.func_74768_a(NOTE_BLOCK_DIMENSION_TAG, this.noteBlockDimension);
        }
        compound.func_74768_a(NOTE_BLOCK_TICKS_TAG, this.noteBlockTicks);
        compound.func_74768_a(DUPLICATE_COOLDOWN_TAG, this.duplicateCooldown);
        compound.func_74768_a(PICKUP_COOLDOWN_TAG, this.pickupCooldown);
        compound.func_74782_a(VIBRATIONS_TAG, (NBTBase)this.vibrations.write());
        compound.func_74782_a(COLLECTED_ITEMS_TAG, (NBTBase)this.collectedItems.func_77955_b(new NBTTagCompound()));
    }

    public void func_70037_a(NBTTagCompound compound) {
        ItemStack sample;
        super.func_70037_a(compound);
        this.likedPlayer = compound.func_186855_b(LIKED_PLAYER_TAG) ? compound.func_186857_a(LIKED_PLAYER_TAG) : null;
        this.noteBlockPos = compound.func_150297_b(NOTE_BLOCK_TAG, 4) ? BlockPos.func_177969_a((long)compound.func_74763_f(NOTE_BLOCK_TAG)) : null;
        this.noteBlockDimension = compound.func_150297_b(NOTE_BLOCK_DIMENSION_TAG, 3) ? compound.func_74762_e(NOTE_BLOCK_DIMENSION_TAG) : this.field_70170_p.field_73011_w.getDimension();
        this.noteBlockTicks = compound.func_74762_e(NOTE_BLOCK_TICKS_TAG);
        this.pickupCooldown = compound.func_74762_e(PICKUP_COOLDOWN_TAG);
        this.vibrations.read(compound.func_74775_l(VIBRATIONS_TAG));
        this.setDuplicateCooldown(compound.func_74762_e(DUPLICATE_COOLDOWN_TAG));
        this.collectedItems = compound.func_150297_b(COLLECTED_ITEMS_TAG, 10) ? new ItemStack(compound.func_74775_l(COLLECTED_ITEMS_TAG)) : ((sample = this.func_184614_ca()).func_190926_b() || sample.func_190916_E() <= 1 ? ItemStack.field_190927_a : sample.func_77979_a(sample.func_190916_E() - 1));
    }

    private static final class FlightPathPoint
    extends PathPoint {
        private FlightPathPoint(int x, int y, int z) {
            super(x, y, z);
        }

        public float func_186281_c(PathPoint point) {
            return this.func_75829_a(point);
        }
    }

    private static final class AllayFlyingNodeProcessor
    extends FlyingNodeProcessor {
        private AllayFlyingNodeProcessor() {
        }

        public int func_186320_a(PathPoint[] options, PathPoint current, PathPoint target, float range) {
            int count = 0;
            count = this.addPathOption(options, count, current.field_75839_a, current.field_75837_b, current.field_75838_c + 1, target, range);
            count = this.addPathOption(options, count, current.field_75839_a - 1, current.field_75837_b, current.field_75838_c, target, range);
            count = this.addPathOption(options, count, current.field_75839_a + 1, current.field_75837_b, current.field_75838_c, target, range);
            count = this.addPathOption(options, count, current.field_75839_a, current.field_75837_b, current.field_75838_c - 1, target, range);
            count = this.addPathOption(options, count, current.field_75839_a, current.field_75837_b + 1, current.field_75838_c, target, range);
            count = this.addPathOption(options, count, current.field_75839_a, current.field_75837_b - 1, current.field_75838_c, target, range);
            return count;
        }

        private int addPathOption(PathPoint[] options, int count, int x, int y, int z, PathPoint target, float range) {
            PathPoint point = this.func_176159_a(x, y, z);
            if (point == null || point.field_75842_i || point.func_75829_a(target) >= range) {
                return count;
            }
            options[count] = point;
            return count + 1;
        }

        public PathPoint func_186318_b() {
            return this.flightPoint(super.func_186318_b());
        }

        public PathPoint func_186325_a(double x, double y, double z) {
            return this.flightPoint(super.func_186325_a(x, y, z));
        }

        protected PathPoint func_176159_a(int x, int y, int z) {
            return this.flightPoint(super.func_176159_a(x, y, z));
        }

        private PathPoint flightPoint(@Nullable PathPoint point) {
            if (point == null || point instanceof FlightPathPoint) {
                return point;
            }
            FlightPathPoint flightPoint = new FlightPathPoint(point.field_75839_a, point.field_75837_b, point.field_75838_c);
            flightPoint.field_186287_m = point.field_186287_m;
            flightPoint.field_186286_l = point.field_186286_l;
            this.field_176167_b.func_76038_a(PathPoint.func_75830_a((int)point.field_75839_a, (int)point.field_75837_b, (int)point.field_75838_c), (Object)flightPoint);
            return flightPoint;
        }
    }
}

