/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.advancements.CriteriaTriggers
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityAgeable
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAILookIdle
 *  net.minecraft.entity.ai.EntityAIPanic
 *  net.minecraft.entity.ai.EntityAISwimming
 *  net.minecraft.entity.ai.EntityAITempt
 *  net.minecraft.entity.ai.EntityAIWanderAvoidWater
 *  net.minecraft.entity.ai.EntityAIWatchClosest
 *  net.minecraft.entity.ai.RandomPositionGenerator
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.item.EntityXPOrb
 *  net.minecraft.entity.passive.EntityAnimal
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.pathfinding.Path
 *  net.minecraft.pathfinding.PathPoint
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.storage.loot.LootContext
 *  net.minecraft.world.storage.loot.LootContext$Builder
 */
package xy177.farmersfuturedelight.common.entity;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;
import javax.annotation.Nullable;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWanderAvoidWater;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.stats.StatList;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.loot.LootContext;
import xy177.farmersfuturedelight.common.FFDEntityLootTables;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.vibration.FFDVibrations;
import xy177.farmersfuturedelight.common.worldgen.FFDLushCaveBlockProvider;

public final class EntitySniffer
extends EntityAnimal {
    public static final int BABY_AGE = -48000;
    private static final int DIG_COOLDOWN = 9600;
    private static final int EXPLORED_LIMIT = 21;
    private static final DataParameter<Byte> ACTION = EntityDataManager.func_187226_a(EntitySniffer.class, (DataSerializer)DataSerializers.field_187191_a);
    private final Deque<DigSite> explored = new ArrayDeque<DigSite>();
    private EntityAITempt temptation;
    private int animationStart;
    private int digCooldown;

    public EntitySniffer(World world) {
        super(world);
        this.func_98054_a(false);
        this.field_70138_W = 1.0f;
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(ACTION, (Object)((byte)Action.IDLE.ordinal()));
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(14.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.1);
    }

    protected void func_184651_r() {
        this.temptation = new EntityAITempt((EntityCreature)this, 1.25, FFDItems.TORCHFLOWER_SEEDS, false);
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIPanic((EntityCreature)this, 2.0));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new MateGoal());
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)this.temptation);
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new ForageGoal());
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new EntityAIWanderAvoidWater((EntityCreature)this, 1.0));
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityPlayer.class, 6.0f));
        this.field_70714_bg.func_75776_a(7, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
    }

    public void func_98054_a(boolean child) {
        this.func_70105_a(1.9f, this.getAction() == Action.DIGGING ? 1.35f : 1.75f);
        super.func_98054_a(child);
    }

    public float func_70047_e() {
        float eyeHeight = this.getAction() == Action.DIGGING ? 0.81f : 1.05f;
        return this.func_70631_g_() ? eyeHeight * 0.5f : eyeHeight;
    }

    public boolean func_70877_b(ItemStack stack) {
        return stack.func_77973_b() == FFDItems.TORCHFLOWER_SEEDS;
    }

    public EntitySniffer createChild(EntityAgeable mate) {
        EntitySniffer child = new EntitySniffer(this.field_70170_p);
        child.func_70873_a(-48000);
        return child;
    }

    public boolean func_184645_a(EntityPlayer player, EnumHand hand) {
        boolean feeding = this.func_70877_b(player.func_184586_b(hand)) && (this.func_70631_g_() || this.func_70874_b() == 0 && !this.func_70880_s());
        boolean interacted = super.func_184645_a(player, hand);
        if (interacted && feeding && !this.field_70170_p.field_72995_K) {
            this.func_184185_a(FFDSounds.SNIFFER_EAT, 1.0f, this.func_70647_i());
            if (this.func_70631_g_() && player instanceof EntityPlayerMP) {
                FFDAdvancements.FEED_SNIFFLET.trigger((EntityPlayerMP)player);
            }
        }
        return interacted;
    }

    protected SoundEvent func_184639_G() {
        return this.getAction() == Action.IDLE ? FFDSounds.SNIFFER_IDLE : null;
    }

    protected SoundEvent func_184601_bQ(DamageSource source) {
        return FFDSounds.SNIFFER_HURT;
    }

    protected SoundEvent func_184615_bR() {
        return FFDSounds.SNIFFER_DEATH;
    }

    protected void func_180429_a(BlockPos pos, Block block) {
        this.func_184185_a(FFDSounds.SNIFFER_STEP, 0.15f, 1.0f);
    }

    public Action getAction() {
        return Action.VALUES[(Byte)this.field_70180_af.func_187225_a(ACTION)];
    }

    public float getActionTicks(float partialTicks) {
        return (float)(this.field_70173_aa - this.animationStart) + partialTicks;
    }

    public void func_184206_a(DataParameter<?> parameter) {
        super.func_184206_a(parameter);
        if (ACTION.equals(parameter)) {
            this.animationStart = this.field_70173_aa;
            this.func_98054_a(this.func_70631_g_());
        }
    }

    public void func_70636_d() {
        if (!this.field_70170_p.field_72995_K && this.digCooldown > 0) {
            --this.digCooldown;
        }
        super.func_70636_d();
        if (this.field_70170_p.field_72995_K && this.getAction() == Action.DIGGING) {
            this.showDiggingParticles();
        }
    }

    private void showDiggingParticles() {
        float elapsed = this.getActionTicks(0.0f);
        if (elapsed <= 34.0f || elapsed >= 120.0f) {
            return;
        }
        BlockPos ground = this.headGround();
        IBlockState state = this.field_70170_p.func_180495_p(ground);
        int stateId = Block.func_176210_f((IBlockState)state);
        for (int count = 0; count < 30; ++count) {
            this.field_70170_p.func_175688_a(EnumParticleTypes.BLOCK_CRACK, (double)ground.func_177958_n() + 0.5, (double)ground.func_177956_o() + 0.85, (double)ground.func_177952_p() + 0.5, (this.field_70146_Z.nextDouble() - 0.5) * 0.2, 0.0, (this.field_70146_Z.nextDouble() - 0.5) * 0.2, new int[]{stateId});
        }
    }

    private BlockPos headGround() {
        float radians = this.field_70761_aq * (float)Math.PI / 180.0f;
        return new BlockPos(this.field_70165_t - (double)MathHelper.func_76126_a((float)radians) * 2.25, this.field_70163_u + 0.2, this.field_70161_v + (double)MathHelper.func_76134_b((float)radians) * 2.25).func_177977_b();
    }

    private boolean canDig(BlockPos pos) {
        if (!this.field_70170_p.func_175667_e(pos) || !this.field_70170_p.func_175723_af().func_177746_a(pos)) {
            return false;
        }
        IBlockState state = this.field_70170_p.func_180495_p(pos);
        Block block = state.func_177230_c();
        if (block != Blocks.field_150349_c && block != Blocks.field_150346_d && block != FFDBlocks.MUD && block != FFDBlocks.MUDDY_MANGROVE_ROOTS && !FFDLushCaveBlockProvider.get().isRootedDirt(state) && !FFDLushCaveBlockProvider.get().isMossBlock(state)) {
            return false;
        }
        for (DigSite site : this.explored) {
            if (site.dimension != this.field_71093_bK || !site.pos.equals((Object)pos)) continue;
            return false;
        }
        return true;
    }

    private void uncoverSeeds(BlockPos pos) {
        WorldServer server = (WorldServer)this.field_70170_p;
        LootContext context = new LootContext.Builder(server).func_186472_a((Entity)this).func_186471_a();
        for (ItemStack loot : server.func_184146_ak().func_186521_a(FFDEntityLootTables.SNIFFER_DIGGING).func_186462_a(this.field_70146_Z, context)) {
            EntityItem item = new EntityItem(this.field_70170_p, (double)pos.func_177958_n(), (double)pos.func_177956_o() + 1.0, (double)pos.func_177952_p(), loot);
            item.func_174869_p();
            this.field_70170_p.func_72838_d((Entity)item);
        }
        this.func_184185_a(FFDSounds.SNIFFER_DROP_SEED, 1.0f, 1.0f);
    }

    private void rememberDigSite(BlockPos pos) {
        this.explored.addFirst(new DigSite(this.field_71093_bK, pos));
        if (this.explored.size() > 21) {
            this.explored.removeLast();
        }
    }

    public void func_70014_b(NBTTagCompound data) {
        super.func_70014_b(data);
        data.func_74768_a("DigCooldown", this.digCooldown);
        NBTTagList sites = new NBTTagList();
        for (DigSite site : this.explored) {
            NBTTagCompound entry = new NBTTagCompound();
            entry.func_74768_a("Dimension", site.dimension);
            entry.func_74772_a("Position", site.pos.func_177986_g());
            sites.func_74742_a((NBTBase)entry);
        }
        data.func_74782_a("ExploredSites", (NBTBase)sites);
    }

    public void func_70037_a(NBTTagCompound data) {
        super.func_70037_a(data);
        this.digCooldown = MathHelper.func_76125_a((int)data.func_74762_e("DigCooldown"), (int)0, (int)9600);
        this.explored.clear();
        NBTTagList sites = data.func_150295_c("ExploredSites", 10);
        for (int index = 0; index < Math.min(sites.func_74745_c(), 21); ++index) {
            NBTTagCompound entry = sites.func_150305_b(index);
            this.explored.addLast(new DigSite(entry.func_74762_e("Dimension"), BlockPos.func_177969_a((long)entry.func_74763_f("Position"))));
        }
    }

    private final class ForageGoal
    extends EntityAIBase {
        private int nextAttempt;
        private int phaseTicks;
        private int duration;
        private BlockPos digGround;

        private ForageGoal() {
            this.func_75248_a(3);
        }

        private boolean canForage() {
            return !EntitySniffer.this.func_70090_H() && !EntitySniffer.this.func_70880_s() && !EntitySniffer.this.func_184218_aH() && !EntitySniffer.this.func_184207_aI() && !EntitySniffer.this.func_110167_bD() && !EntitySniffer.this.temptation.func_75277_f() && !EntitySniffer.this.func_70027_ad() && EntitySniffer.this.field_70737_aN == 0;
        }

        public boolean func_75250_a() {
            return EntitySniffer.this.field_70173_aa >= this.nextAttempt && EntitySniffer.this.field_70122_E && this.canForage() && EntitySniffer.this.field_70146_Z.nextInt(20) == 0;
        }

        public boolean func_75253_b() {
            return EntitySniffer.this.getAction() != Action.IDLE && this.canForage();
        }

        public void func_75249_e() {
            EntitySniffer.this.func_70661_as().func_75499_g();
            if (!EntitySniffer.this.func_70631_g_() && EntitySniffer.this.digCooldown == 0 && EntitySniffer.this.field_70146_Z.nextBoolean()) {
                this.transition(Action.SNIFFING, 40 + EntitySniffer.this.field_70146_Z.nextInt(41), FFDSounds.SNIFFER_SNIFFING);
            } else {
                this.transition(Action.SCENTING, 40 + EntitySniffer.this.field_70146_Z.nextInt(41), FFDSounds.SNIFFER_SCENTING);
            }
        }

        public void func_75246_d() {
            ++this.phaseTicks;
            switch (EntitySniffer.this.getAction()) {
                case SNIFFING: {
                    if (this.phaseTicks < this.duration) break;
                    this.beginSearch();
                    break;
                }
                case SEARCHING: {
                    if (this.phaseTicks % 40 == 1) {
                        EntitySniffer.this.func_184185_a(FFDSounds.SNIFFER_SEARCHING, 1.0f, 1.0f);
                    }
                    if (EntitySniffer.this.func_70661_as().func_75500_f() && EntitySniffer.this.field_70122_E) {
                        this.digGround = EntitySniffer.this.headGround();
                        if (EntitySniffer.this.canDig(this.digGround)) {
                            this.transition(Action.DIGGING, 160 + EntitySniffer.this.field_70146_Z.nextInt(21), FFDSounds.SNIFFER_DIGGING);
                            break;
                        }
                        this.transition(Action.IDLE, 0, null);
                        break;
                    }
                    if (this.phaseTicks < this.duration) break;
                    this.transition(Action.IDLE, 0, null);
                    break;
                }
                case DIGGING: {
                    if (!(EntitySniffer.this.field_70122_E && this.digGround.equals((Object)EntitySniffer.this.headGround()) && EntitySniffer.this.canDig(this.digGround))) {
                        this.transition(Action.IDLE, 0, null);
                    } else if (this.phaseTicks == 120) {
                        EntitySniffer.this.uncoverSeeds(this.digGround);
                    } else if (this.phaseTicks >= this.duration) {
                        EntitySniffer.this.digCooldown = 9600;
                        this.transition(Action.RISING, 40, FFDSounds.SNIFFER_DIGGING_STOP);
                    } else if (this.phaseTicks > 34 && this.phaseTicks < 120 && this.phaseTicks % 10 == 0) {
                        IBlockState ground = EntitySniffer.this.field_70170_p.func_180495_p(this.digGround);
                        EntitySniffer.this.func_184185_a(ground.func_177230_c().getSoundType(ground, EntitySniffer.this.field_70170_p, this.digGround, (Entity)EntitySniffer.this).func_185846_f(), 0.5f, 0.5f);
                    }
                    if (EntitySniffer.this.getAction() != Action.DIGGING || this.phaseTicks % 10 != 0) break;
                    FFDVibrations.emit(EntitySniffer.this.field_70170_p, FFDVibrations.Event.ENTITY_ACTION, this.digGround.func_177984_a(), (Entity)EntitySniffer.this, null);
                    break;
                }
                case RISING: {
                    if (this.phaseTicks < this.duration) break;
                    EntitySniffer.this.rememberDigSite(new BlockPos(EntitySniffer.this.field_70165_t, EntitySniffer.this.field_70163_u - 0.2, EntitySniffer.this.field_70161_v));
                    this.transition(Action.HAPPY, 40 + EntitySniffer.this.field_70146_Z.nextInt(61), FFDSounds.SNIFFER_HAPPY);
                    break;
                }
                case SCENTING: 
                case HAPPY: {
                    if (this.phaseTicks < this.duration) break;
                    this.transition(Action.IDLE, 0, null);
                    break;
                }
            }
        }

        private void beginSearch() {
            for (int attempt = 0; attempt < 5; ++attempt) {
                PathPoint end;
                Path path;
                BlockPos pos;
                Vec3d target = RandomPositionGenerator.func_75463_a((EntityCreature)EntitySniffer.this, (int)(10 + 2 * attempt), (int)3);
                if (target == null || !EntitySniffer.this.canDig((pos = new BlockPos(target)).func_177977_b()) || (path = EntitySniffer.this.func_70661_as().func_179680_a(pos)) == null || (end = path.func_75870_c()) == null || !pos.equals((Object)new BlockPos(end.field_75839_a, end.field_75837_b, end.field_75838_c)) || !EntitySniffer.this.func_70661_as().func_75484_a(path, 1.25)) continue;
                this.transition(Action.SEARCHING, 600, null);
                return;
            }
            this.transition(Action.IDLE, 0, null);
        }

        private void transition(Action action, int length, @Nullable SoundEvent sound) {
            EntitySniffer.this.field_70180_af.func_187227_b(ACTION, (Object)((byte)action.ordinal()));
            this.phaseTicks = 0;
            this.duration = length;
            if (sound != null) {
                EntitySniffer.this.func_184185_a(sound, 1.0f, EntitySniffer.this.func_70631_g_() ? 1.3f : 1.0f);
            }
        }

        public void func_75251_c() {
            EntitySniffer.this.func_70661_as().func_75499_g();
            this.digGround = null;
            this.nextAttempt = EntitySniffer.this.field_70173_aa + 40 + EntitySniffer.this.field_70146_Z.nextInt(61);
            this.transition(Action.IDLE, 0, null);
        }
    }

    private final class MateGoal
    extends EntityAIBase {
        private EntitySniffer mate;
        private int courtship;

        private MateGoal() {
            this.func_75248_a(3);
        }

        public boolean func_75250_a() {
            if (!EntitySniffer.this.func_70880_s()) {
                return false;
            }
            this.mate = EntitySniffer.this.field_70170_p.func_175647_a(EntitySniffer.class, EntitySniffer.this.func_174813_aQ().func_186662_g(8.0), arg_0 -> ((EntitySniffer)EntitySniffer.this).func_70878_b(arg_0)).stream().min(Comparator.comparingDouble(arg_0 -> ((EntitySniffer)EntitySniffer.this).func_70068_e(arg_0))).orElse(null);
            return this.mate != null;
        }

        public boolean func_75253_b() {
            return this.mate.func_70089_S() && EntitySniffer.this.func_70878_b(this.mate) && this.courtship < 60;
        }

        public void func_75246_d() {
            EntityPlayerMP player;
            EntitySniffer.this.func_70671_ap().func_75651_a((Entity)this.mate, 10.0f, (float)EntitySniffer.this.func_70646_bf());
            EntitySniffer.this.func_70661_as().func_75497_a((Entity)this.mate, 1.0);
            if (++this.courtship != 60 || EntitySniffer.this.func_70068_e((Entity)this.mate) >= 9.0) {
                return;
            }
            EntityPlayerMP entityPlayerMP = player = EntitySniffer.this.func_191993_do() != null ? EntitySniffer.this.func_191993_do() : this.mate.func_191993_do();
            if (player != null) {
                player.func_71029_a(StatList.field_151186_x);
                CriteriaTriggers.field_192134_n.func_192168_a(player, (EntityAnimal)EntitySniffer.this, (EntityAnimal)this.mate, null);
            }
            EntitySniffer.this.func_70873_a(6000);
            this.mate.func_70873_a(6000);
            EntitySniffer.this.func_70875_t();
            this.mate.func_70875_t();
            EntitySniffer.this.func_70099_a(new ItemStack(FFDItems.SNIFFER_EGG), 0.0f);
            EntitySniffer.this.func_184185_a(FFDSounds.SNIFFER_EGG_PLOP, 1.0f, 0.5f + (EntitySniffer.this.field_70146_Z.nextFloat() - EntitySniffer.this.field_70146_Z.nextFloat()) * 0.2f);
            EntitySniffer.this.field_70170_p.func_72960_a((Entity)EntitySniffer.this, (byte)18);
            if (EntitySniffer.this.field_70170_p.func_82736_K().func_82766_b("doMobLoot")) {
                EntitySniffer.this.field_70170_p.func_72838_d((Entity)new EntityXPOrb(EntitySniffer.this.field_70170_p, EntitySniffer.this.field_70165_t, EntitySniffer.this.field_70163_u, EntitySniffer.this.field_70161_v, 1 + EntitySniffer.this.field_70146_Z.nextInt(7)));
            }
        }

        public void func_75251_c() {
            this.mate = null;
            this.courtship = 0;
        }
    }

    private static final class DigSite {
        private final int dimension;
        private final BlockPos pos;

        private DigSite(int dimension, BlockPos pos) {
            this.dimension = dimension;
            this.pos = pos;
        }
    }

    public static enum Action {
        IDLE,
        SCENTING,
        SNIFFING,
        SEARCHING,
        DIGGING,
        RISING,
        HAPPY;

        private static final Action[] VALUES;

        static {
            VALUES = Action.values();
        }
    }
}

