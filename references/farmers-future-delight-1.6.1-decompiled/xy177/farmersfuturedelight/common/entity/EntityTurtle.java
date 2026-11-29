/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.advancements.CriteriaTriggers
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityAgeable
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.IEntityLivingData
 *  net.minecraft.entity.MoverType
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityAIMoveToBlock
 *  net.minecraft.entity.ai.EntityAIPanic
 *  net.minecraft.entity.ai.EntityAITempt
 *  net.minecraft.entity.ai.EntityAIWander
 *  net.minecraft.entity.ai.EntityAIWatchClosest
 *  net.minecraft.entity.ai.EntityMoveHelper
 *  net.minecraft.entity.ai.EntityMoveHelper$Action
 *  net.minecraft.entity.ai.RandomPositionGenerator
 *  net.minecraft.entity.effect.EntityLightningBolt
 *  net.minecraft.entity.item.EntityXPOrb
 *  net.minecraft.entity.passive.EntityAnimal
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.pathfinding.PathNavigateGround
 *  net.minecraft.pathfinding.PathNavigateSwimmer
 *  net.minecraft.pathfinding.PathNodeType
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.DifficultyInstance
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.common.entity;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIMoveToBlock;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.pathfinding.PathNavigateSwimmer;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.stats.StatList;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.common.FFDEntityLootTables;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.block.BlockTurtleEgg;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class EntityTurtle
extends EntityAnimal {
    private static final DataParameter<BlockPos> HOME_POS = EntityDataManager.func_187226_a(EntityTurtle.class, (DataSerializer)DataSerializers.field_187200_j);
    private static final DataParameter<Boolean> HAS_EGG = EntityDataManager.func_187226_a(EntityTurtle.class, (DataSerializer)DataSerializers.field_187198_h);
    private static final DataParameter<Boolean> LAYING_EGG = EntityDataManager.func_187226_a(EntityTurtle.class, (DataSerializer)DataSerializers.field_187198_h);
    private final PathNavigateSwimmer waterNavigator;
    private final PathNavigateGround groundNavigator;
    private boolean usingWaterNavigator;
    private boolean goingHome;
    private int layEggCounter;

    public EntityTurtle(World world) {
        super(world);
        this.func_70105_a(1.2f, 0.4f);
        this.field_70138_W = 1.0f;
        this.func_184644_a(PathNodeType.WATER, 0.0f);
        this.func_184644_a(PathNodeType.WALKABLE, 1.0f);
        this.waterNavigator = new PathNavigateSwimmer((EntityLiving)this, world);
        this.groundNavigator = new PathNavigateGround((EntityLiving)this, world);
        this.field_70699_by = this.groundNavigator;
        this.field_70765_h = new TurtleMoveHelper(this);
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(HOME_POS, (Object)BlockPos.field_177992_a);
        this.field_70180_af.func_187214_a(HAS_EGG, (Object)false);
        this.field_70180_af.func_187214_a(LAYING_EGG, (Object)false);
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(30.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.25);
    }

    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new TurtlePanicGoal(this, 1.2));
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new TurtleMateGoal(this, 1.0));
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new TurtleLayEggGoal(this, 1.0));
        Set<Item> seagrassItems = EntityTurtle.getSeagrassItems();
        if (!seagrassItems.isEmpty()) {
            this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAITempt((EntityCreature)this, 1.1, false, seagrassItems));
        }
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new TurtleGoToWaterGoal(this, 1.0));
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new TurtleGoHomeGoal(this, 1.0));
        this.field_70714_bg.func_75776_a(7, (EntityAIBase)new TurtleTravelGoal(this, 1.0));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, EntityPlayer.class, 8.0f));
        this.field_70714_bg.func_75776_a(9, (EntityAIBase)new TurtleLandWanderGoal(this, 1.0, 100));
    }

    public void func_70071_h_() {
        this.updateNavigation();
        super.func_70071_h_();
    }

    private void updateNavigation() {
        if (this.field_70170_p.field_72995_K) {
            return;
        }
        boolean inWater = this.func_70090_H();
        if (inWater == this.usingWaterNavigator) {
            return;
        }
        this.field_70699_by.func_75499_g();
        this.field_70699_by = inWater ? this.waterNavigator : this.groundNavigator;
        this.usingWaterNavigator = inWater;
    }

    public void func_70636_d() {
        BlockPos pos;
        super.func_70636_d();
        if (!this.field_70170_p.field_72995_K && this.func_70089_S() && this.isLayingEgg() && this.layEggCounter >= 1 && this.layEggCounter % 5 == 0 && BlockTurtleEgg.isOnSand((IBlockAccess)this.field_70170_p, pos = this.func_180425_c())) {
            this.field_70170_p.func_175718_b(2001, pos, Block.func_176210_f((IBlockState)this.field_70170_p.func_180495_p(pos.func_177977_b())));
        }
    }

    public void func_191986_a(float strafe, float vertical, float forward) {
        if (this.func_70613_aW() && this.func_70090_H()) {
            this.func_191958_b(strafe, vertical, forward, 0.1f);
            this.func_70091_d(MoverType.SELF, this.field_70159_w, this.field_70181_x, this.field_70179_y);
            this.field_70159_w *= 0.9;
            this.field_70181_x *= 0.9;
            this.field_70179_y *= 0.9;
            if (!(this.func_70638_az() != null || this.goingHome && this.func_174831_c(this.getHomePos()) < 400.0)) {
                this.field_70181_x -= 0.005;
            }
        } else {
            super.func_191986_a(strafe, vertical, forward);
        }
    }

    public boolean func_70648_aU() {
        return true;
    }

    public boolean func_96092_aw() {
        return false;
    }

    public boolean func_184652_a(EntityPlayer player) {
        return false;
    }

    protected boolean func_70692_ba() {
        return false;
    }

    public boolean func_70601_bi() {
        BlockPos pos = new BlockPos((Entity)this);
        return FFDItems.isTurtleEnabled() && pos.func_177956_o() < this.field_70170_p.func_181545_F() + 4 && BlockTurtleEgg.isOnSand((IBlockAccess)this.field_70170_p, pos) && this.field_70170_p.func_175699_k(pos) > 7 && this.field_70170_p.func_72855_b(this.func_174813_aQ()) && this.field_70170_p.func_184144_a((Entity)this, this.func_174813_aQ()).isEmpty();
    }

    @Nullable
    public IEntityLivingData func_180482_a(DifficultyInstance difficulty, @Nullable IEntityLivingData livingData) {
        this.setHomePos(new BlockPos((Entity)this));
        return super.func_180482_a(difficulty, livingData);
    }

    public boolean func_70877_b(ItemStack stack) {
        return EntityTurtle.getSeagrassItems().contains(stack.func_77973_b());
    }

    public boolean func_184645_a(EntityPlayer player, EnumHand hand) {
        if (this.field_70170_p.field_72995_K && this.func_70877_b(player.func_184586_b(hand))) {
            return true;
        }
        if (this.hasEgg() && this.func_70877_b(player.func_184586_b(hand))) {
            return false;
        }
        return super.func_184645_a(player, hand);
    }

    public boolean func_70878_b(EntityAnimal otherAnimal) {
        return !this.hasEgg() && super.func_70878_b(otherAnimal);
    }

    @Nullable
    public EntityTurtle createChild(EntityAgeable ageable) {
        return new EntityTurtle(this.field_70170_p);
    }

    protected void func_175500_n() {
        ItemStack scute;
        super.func_175500_n();
        if (!this.field_70170_p.field_72995_K && FFDItems.isTurtleEnabled() && this.field_70170_p.func_82736_K().func_82766_b("doMobLoot") && !(scute = FFDItems.effectiveStack(FFDItems.TURTLE_SCUTE)).func_190926_b()) {
            this.func_70099_a(scute, 0.0f);
        }
    }

    public void func_98054_a(boolean child) {
        this.func_70105_a(child ? 0.36f : 1.2f, child ? 0.12f : 0.4f);
    }

    protected ResourceLocation func_184647_J() {
        return FFDEntityLootTables.TURTLE;
    }

    public void func_70077_a(EntityLightningBolt lightningBolt) {
        if (!this.field_70170_p.field_72995_K) {
            this.func_70097_a(DamageSource.field_180137_b, Float.MAX_VALUE);
        }
    }

    protected SoundEvent func_184639_G() {
        return !this.func_70090_H() && this.field_70122_E && !this.func_70631_g_() ? FFDSounds.TURTLE_AMBIENT : null;
    }

    protected SoundEvent func_184184_Z() {
        return FFDSounds.TURTLE_SWIM;
    }

    protected SoundEvent func_184601_bQ(DamageSource source) {
        return this.func_70631_g_() ? FFDSounds.TURTLE_BABY_HURT : FFDSounds.TURTLE_HURT;
    }

    protected SoundEvent func_184615_bR() {
        return this.func_70631_g_() ? FFDSounds.TURTLE_BABY_DEATH : FFDSounds.TURTLE_DEATH;
    }

    protected void func_180429_a(BlockPos pos, Block blockIn) {
        this.func_184185_a(this.func_70631_g_() ? FFDSounds.TURTLE_BABY_STEP : FFDSounds.TURTLE_STEP, 0.15f, 1.0f);
    }

    public int func_70627_aG() {
        return 200;
    }

    public float func_70047_e() {
        return this.field_70131_O * 0.5f;
    }

    public void setHomePos(BlockPos pos) {
        this.field_70180_af.func_187227_b(HOME_POS, (Object)pos);
    }

    public BlockPos getHomePos() {
        return (BlockPos)this.field_70180_af.func_187225_a(HOME_POS);
    }

    public boolean hasEgg() {
        return (Boolean)this.field_70180_af.func_187225_a(HAS_EGG);
    }

    public void setHasEgg(boolean hasEgg) {
        this.field_70180_af.func_187227_b(HAS_EGG, (Object)hasEgg);
    }

    public boolean isLayingEgg() {
        return (Boolean)this.field_70180_af.func_187225_a(LAYING_EGG);
    }

    public void setLayingEgg(boolean layingEgg) {
        this.layEggCounter = layingEgg ? 1 : 0;
        this.field_70180_af.func_187227_b(LAYING_EGG, (Object)layingEgg);
    }

    public boolean isGoingHome() {
        return this.goingHome;
    }

    private void setGoingHome(boolean goingHome) {
        this.goingHome = goingHome;
    }

    public void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        BlockPos home = this.getHomePos();
        compound.func_74768_a("HomePosX", home.func_177958_n());
        compound.func_74768_a("HomePosY", home.func_177956_o());
        compound.func_74768_a("HomePosZ", home.func_177952_p());
        compound.func_74757_a("HasEgg", this.hasEgg());
    }

    public void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        if (compound.func_150297_b("HomePosX", 99) && compound.func_150297_b("HomePosY", 99) && compound.func_150297_b("HomePosZ", 99)) {
            this.setHomePos(new BlockPos(compound.func_74762_e("HomePosX"), compound.func_74762_e("HomePosY"), compound.func_74762_e("HomePosZ")));
        } else {
            this.setHomePos(this.func_180425_c());
        }
        this.setHasEgg(compound.func_74767_n("HasEgg"));
    }

    public float func_180484_a(BlockPos pos) {
        if (!this.goingHome && this.field_70170_p.func_180495_p(pos).func_185904_a() == Material.field_151586_h) {
            return 10.0f;
        }
        if (BlockTurtleEgg.isOnSand((IBlockAccess)this.field_70170_p, pos)) {
            return 10.0f;
        }
        return super.func_180484_a(pos);
    }

    private static IBlockState withEggCount(IBlockState state, int eggs) {
        for (IProperty property : state.func_177227_a()) {
            if (!"eggs".equals(property.func_177701_a())) continue;
            return EntityTurtle.withIntegerProperty(state, property, eggs);
        }
        return state;
    }

    private static <T extends Comparable<T>> IBlockState withIntegerProperty(IBlockState state, IProperty<?> rawProperty, int value) {
        IProperty<?> property = rawProperty;
        for (Comparable allowed : property.func_177700_c()) {
            if (!(allowed instanceof Integer) || (Integer)allowed != value) continue;
            return state.func_177226_a(property, allowed);
        }
        return state;
    }

    private static boolean isWaterBlock(World world, BlockPos pos) {
        Block block = world.func_180495_p(pos).func_177230_c();
        return block == Blocks.field_150355_j || block == Blocks.field_150358_i;
    }

    private static Set<Item> getSeagrassItems() {
        LinkedHashSet<Item> items = new LinkedHashSet<Item>();
        EntityTurtle.addRegisteredItem(items, "farmers_future_delight", "seagrass");
        EntityTurtle.addRegisteredItem(items, "oe", "seagrass");
        EntityTurtle.addRegisteredItem(items, "futuremc", "seagrass");
        EntityTurtle.addRegisteredItem(items, "brewinandchewinlegacy", "seagrass");
        return items;
    }

    @Nullable
    public static Item getPrimarySeagrassItem() {
        Set<Item> items = EntityTurtle.getSeagrassItems();
        return items.isEmpty() ? null : items.iterator().next();
    }

    private static void addRegisteredItem(Set<Item> items, String namespace, String path) {
        Item item = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation(namespace, path));
        if (item != null && item != Items.field_190931_a) {
            items.add(item);
        }
    }

    @Nullable
    private static BlockPos findNearestWater(EntityTurtle turtle, int horizontalRadius, int verticalRadius) {
        BlockPos origin = turtle.func_180425_c();
        BlockPos nearest = null;
        double nearestDistance = Double.MAX_VALUE;
        for (int dx = -horizontalRadius; dx <= horizontalRadius; ++dx) {
            for (int dz = -horizontalRadius; dz <= horizontalRadius; ++dz) {
                for (int dy = -verticalRadius; dy <= verticalRadius; ++dy) {
                    double distance;
                    BlockPos candidate = origin.func_177982_a(dx, dy, dz);
                    if (!EntityTurtle.isWaterBlock(turtle.field_70170_p, candidate) || !((distance = candidate.func_177951_i((Vec3i)origin)) < nearestDistance)) continue;
                    nearest = candidate;
                    nearestDistance = distance;
                }
            }
        }
        return nearest;
    }

    private static final class TurtleTravelGoal
    extends EntityAIBase {
        private final EntityTurtle turtle;
        private final double speed;
        @Nullable
        private BlockPos travelPos;
        private boolean stuck;

        private TurtleTravelGoal(EntityTurtle turtle, double speed) {
            this.turtle = turtle;
            this.speed = speed;
            this.func_75248_a(1);
        }

        public boolean func_75250_a() {
            return this.turtle.func_70090_H() && !this.turtle.isGoingHome() && !this.turtle.hasEgg();
        }

        public void func_75249_e() {
            int x = this.turtle.field_70146_Z.nextInt(1025) - 512;
            int y = this.turtle.field_70146_Z.nextInt(9) - 4;
            int z = this.turtle.field_70146_Z.nextInt(1025) - 512;
            if (this.turtle.field_70163_u + (double)y > (double)(this.turtle.field_70170_p.func_181545_F() - 1)) {
                y = 0;
            }
            this.travelPos = new BlockPos(this.turtle.field_70165_t + (double)x, this.turtle.field_70163_u + (double)y, this.turtle.field_70161_v + (double)z);
            this.stuck = false;
        }

        public boolean func_75253_b() {
            return !this.turtle.func_70661_as().func_75500_f() && !this.stuck && !this.turtle.isGoingHome() && !this.turtle.hasEgg() && !this.turtle.func_70880_s();
        }

        public void func_75251_c() {
            this.travelPos = null;
            this.stuck = false;
        }

        public void func_75246_d() {
            if (this.travelPos == null) {
                this.stuck = true;
                return;
            }
            if (this.turtle.func_70661_as().func_75500_f()) {
                Vec3d target = new Vec3d((double)this.travelPos.func_177958_n() + 0.5, (double)this.travelPos.func_177956_o() + 0.5, (double)this.travelPos.func_177952_p() + 0.5);
                Vec3d next = RandomPositionGenerator.func_75464_a((EntityCreature)this.turtle, (int)16, (int)3, (Vec3d)target);
                if (next == null) {
                    next = RandomPositionGenerator.func_75464_a((EntityCreature)this.turtle, (int)8, (int)7, (Vec3d)target);
                }
                if (next != null && !this.turtle.field_70170_p.func_175697_a(new BlockPos(next), 34)) {
                    next = null;
                }
                if (next == null) {
                    this.stuck = true;
                    return;
                }
                this.turtle.func_70661_as().func_75492_a(next.field_72450_a, next.field_72448_b, next.field_72449_c, this.speed);
            }
        }
    }

    private static final class TurtleLandWanderGoal
    extends EntityAIWander {
        private final EntityTurtle turtle;

        private TurtleLandWanderGoal(EntityTurtle turtle, double speed, int chance) {
            super((EntityCreature)turtle, speed, chance);
            this.turtle = turtle;
        }

        public boolean func_75250_a() {
            return !this.turtle.func_70090_H() && !this.turtle.isGoingHome() && !this.turtle.hasEgg() && super.func_75250_a();
        }

        public boolean func_75253_b() {
            return !this.turtle.func_70090_H() && !this.turtle.isGoingHome() && !this.turtle.hasEgg() && super.func_75253_b();
        }
    }

    private static final class TurtleGoToWaterGoal
    extends EntityAIBase {
        private final EntityTurtle turtle;
        private final double speed;
        private BlockPos waterPos;
        private int ticks;
        private int runDelay;

        private TurtleGoToWaterGoal(EntityTurtle turtle, double speed) {
            this.turtle = turtle;
            this.speed = turtle.func_70631_g_() ? 2.0 : speed;
            this.func_75248_a(1);
        }

        public boolean func_75250_a() {
            if (this.turtle.func_70090_H() || this.turtle.hasEgg() || this.turtle.isGoingHome()) {
                return false;
            }
            if (this.runDelay > 0) {
                --this.runDelay;
                return false;
            }
            this.runDelay = 200 + this.turtle.field_70146_Z.nextInt(200);
            this.waterPos = TurtleGoToWaterGoal.findWater(this.turtle, 24);
            return this.waterPos != null;
        }

        public void func_75249_e() {
            this.ticks = 0;
            this.moveToWater();
        }

        public boolean func_75253_b() {
            return !this.turtle.func_70090_H() && this.waterPos != null && this.ticks <= 1200 && EntityTurtle.isWaterBlock(this.turtle.field_70170_p, this.waterPos);
        }

        public void func_75246_d() {
            ++this.ticks;
            if (this.turtle.func_70661_as().func_75500_f() || this.ticks % 160 == 0) {
                this.moveToWater();
            }
        }

        private void moveToWater() {
            this.turtle.func_70661_as().func_75492_a((double)this.waterPos.func_177958_n() + 0.5, (double)this.waterPos.func_177956_o(), (double)this.waterPos.func_177952_p() + 0.5, this.turtle.func_70631_g_() ? 2.0 : this.speed);
        }

        @Nullable
        private static BlockPos findWater(EntityTurtle turtle, int radius) {
            BlockPos origin = turtle.func_180425_c();
            BlockPos nearest = null;
            double nearestDistance = Double.MAX_VALUE;
            for (int dx = -radius; dx <= radius; ++dx) {
                for (int dz = -radius; dz <= radius; ++dz) {
                    for (int dy = -2; dy <= 3; ++dy) {
                        double distance;
                        BlockPos candidate = origin.func_177982_a(dx, dy, dz);
                        if (!EntityTurtle.isWaterBlock(turtle.field_70170_p, candidate) || !((distance = candidate.func_177951_i((Vec3i)origin)) < nearestDistance)) continue;
                        nearestDistance = distance;
                        nearest = candidate;
                    }
                }
            }
            return nearest;
        }
    }

    private static final class TurtleLayEggGoal
    extends EntityAIMoveToBlock {
        private final EntityTurtle turtle;

        private TurtleLayEggGoal(EntityTurtle turtle, double speed) {
            super((EntityCreature)turtle, speed, 16);
            this.turtle = turtle;
            this.func_75248_a(3);
        }

        public boolean func_75250_a() {
            return this.turtle.hasEgg() && this.turtle.func_174831_c(this.turtle.getHomePos()) < 81.0 && super.func_75250_a();
        }

        public boolean func_75253_b() {
            return this.turtle.hasEgg() && this.turtle.func_174831_c(this.turtle.getHomePos()) < 81.0 && super.func_75253_b();
        }

        public void func_75249_e() {
            super.func_75249_e();
        }

        public void func_75251_c() {
            this.turtle.setLayingEgg(false);
            super.func_75251_c();
        }

        public void func_75246_d() {
            super.func_75246_d();
            if (this.turtle.func_70090_H() || this.turtle.func_174831_c(this.field_179494_b) > 1.0) {
                return;
            }
            if (this.turtle.layEggCounter < 1) {
                this.turtle.setLayingEgg(true);
            } else if (this.turtle.layEggCounter > 200) {
                BlockPos eggPos = this.field_179494_b.func_177984_a();
                Block eggBlock = FFDItems.effectiveBlock(FFDBlocks.TURTLE_EGG);
                if (eggBlock == null) {
                    this.turtle.setLayingEgg(false);
                    return;
                }
                this.turtle.field_70170_p.func_184133_a(null, this.turtle.func_180425_c(), FFDSounds.TURTLE_LAY_EGG, SoundCategory.BLOCKS, 0.3f, 0.9f + this.turtle.field_70146_Z.nextFloat() * 0.2f);
                this.turtle.field_70170_p.func_180501_a(eggPos, EntityTurtle.withEggCount(eggBlock.func_176223_P(), this.turtle.field_70146_Z.nextInt(4) + 1), 3);
                this.turtle.setHasEgg(false);
                this.turtle.setLayingEgg(false);
                this.turtle.func_146082_f(null);
            }
            if (this.turtle.isLayingEgg()) {
                this.turtle.layEggCounter++;
            }
        }

        protected boolean func_179488_a(World world, BlockPos pos) {
            return BlockTurtleEgg.isSand((IBlockAccess)world, pos) && world.func_175623_d(pos.func_177984_a());
        }
    }

    private static final class TurtleGoHomeGoal
    extends EntityAIBase {
        private final EntityTurtle turtle;
        private final double speed;
        private int closeToHomeTryTicks;
        private boolean stuck;

        private TurtleGoHomeGoal(EntityTurtle turtle, double speed) {
            this.turtle = turtle;
            this.speed = speed;
            this.func_75248_a(1);
        }

        public boolean func_75250_a() {
            if (this.turtle.func_70631_g_()) {
                return false;
            }
            if (this.turtle.hasEgg()) {
                return true;
            }
            return this.turtle.field_70146_Z.nextInt(700) == 0 && this.turtle.func_174831_c(this.turtle.getHomePos()) > 4096.0;
        }

        public void func_75249_e() {
            this.turtle.setGoingHome(true);
            this.closeToHomeTryTicks = 0;
            this.stuck = false;
        }

        public boolean func_75253_b() {
            return this.turtle.func_174831_c(this.turtle.getHomePos()) > 49.0 && !this.stuck && this.closeToHomeTryTicks <= 600;
        }

        public void func_75246_d() {
            boolean closeToHome;
            BlockPos home = this.turtle.getHomePos();
            boolean bl = closeToHome = this.turtle.func_174831_c(home) < 256.0;
            if (closeToHome) {
                ++this.closeToHomeTryTicks;
            }
            if (this.turtle.func_70661_as().func_75500_f()) {
                Vec3d homeCenter = new Vec3d((double)home.func_177958_n() + 0.5, (double)home.func_177956_o(), (double)home.func_177952_p() + 0.5);
                Vec3d next = RandomPositionGenerator.func_75464_a((EntityCreature)this.turtle, (int)16, (int)3, (Vec3d)homeCenter);
                if (next == null) {
                    next = RandomPositionGenerator.func_75464_a((EntityCreature)this.turtle, (int)8, (int)7, (Vec3d)homeCenter);
                }
                if (next != null && !closeToHome && !EntityTurtle.isWaterBlock(this.turtle.field_70170_p, new BlockPos(next))) {
                    next = RandomPositionGenerator.func_75464_a((EntityCreature)this.turtle, (int)16, (int)5, (Vec3d)homeCenter);
                }
                if (next == null) {
                    this.stuck = true;
                    return;
                }
                this.turtle.func_70661_as().func_75492_a(next.field_72450_a, next.field_72448_b, next.field_72449_c, this.speed);
            }
        }

        public void func_75251_c() {
            this.turtle.setGoingHome(false);
        }
    }

    private static final class TurtleMateGoal
    extends EntityAIBase {
        private final EntityTurtle turtle;
        private final double speed;
        private EntityTurtle mate;
        private int mateTicks;

        private TurtleMateGoal(EntityTurtle turtle, double speed) {
            this.turtle = turtle;
            this.speed = speed;
            this.func_75248_a(3);
        }

        public boolean func_75250_a() {
            if (this.turtle.hasEgg() || !this.turtle.func_70880_s()) {
                return false;
            }
            List turtles = this.turtle.field_70170_p.func_72872_a(EntityTurtle.class, this.turtle.func_174813_aQ().func_186662_g(8.0));
            double nearestDistance = Double.MAX_VALUE;
            EntityTurtle nearest = null;
            for (EntityTurtle candidate : turtles) {
                if (!this.turtle.func_70878_b(candidate) || !(this.turtle.func_70068_e((Entity)candidate) < nearestDistance)) continue;
                nearestDistance = this.turtle.func_70068_e((Entity)candidate);
                nearest = candidate;
            }
            this.mate = nearest;
            return this.mate != null;
        }

        public boolean func_75253_b() {
            return this.mate != null && this.mate.func_70089_S() && this.mate.func_70880_s() && this.mateTicks < 60;
        }

        public void func_75251_c() {
            this.mate = null;
            this.mateTicks = 0;
        }

        public void func_75246_d() {
            this.turtle.func_70671_ap().func_75651_a((Entity)this.mate, (float)this.turtle.func_184649_cE(), (float)this.turtle.func_70646_bf());
            this.turtle.func_70661_as().func_75497_a((Entity)this.mate, this.speed);
            ++this.mateTicks;
            if (this.mateTicks >= 60 && this.turtle.func_70068_e((Entity)this.mate) < 9.0) {
                this.breed();
            }
        }

        private void breed() {
            EntityPlayerMP player = this.turtle.func_191993_do();
            if (player == null) {
                player = this.mate.func_191993_do();
            }
            this.turtle.func_70873_a(6000);
            this.mate.func_70873_a(6000);
            this.turtle.func_70875_t();
            this.mate.func_70875_t();
            this.turtle.setHasEgg(true);
            if (player != null) {
                player.func_71029_a(StatList.field_151186_x);
                CriteriaTriggers.field_192134_n.func_192168_a(player, (EntityAnimal)this.turtle, (EntityAnimal)this.mate, null);
                FFDAdvancements.BRED_TURTLE.trigger(player);
            }
            if (!this.turtle.field_70170_p.field_72995_K && this.turtle.field_70170_p.func_82736_K().func_82766_b("doMobLoot")) {
                this.turtle.field_70170_p.func_72838_d((Entity)new EntityXPOrb(this.turtle.field_70170_p, this.turtle.field_70165_t, this.turtle.field_70163_u, this.turtle.field_70161_v, this.turtle.field_70146_Z.nextInt(7) + 1));
            }
            this.func_75251_c();
        }
    }

    private static final class TurtlePanicGoal
    extends EntityAIPanic {
        private final EntityTurtle turtle;

        private TurtlePanicGoal(EntityTurtle turtle, double speed) {
            super((EntityCreature)turtle, speed);
            this.turtle = turtle;
        }

        public boolean func_75250_a() {
            if (this.turtle.func_70643_av() == null && !this.turtle.func_70027_ad()) {
                return false;
            }
            BlockPos water = EntityTurtle.findNearestWater(this.turtle, 7, 1);
            if (water != null) {
                this.field_75266_c = water.func_177958_n();
                this.field_75263_d = water.func_177956_o();
                this.field_75264_e = water.func_177952_p();
                return true;
            }
            return this.func_190863_f();
        }
    }

    private static final class TurtleMoveHelper
    extends EntityMoveHelper {
        private final EntityTurtle turtle;

        private TurtleMoveHelper(EntityTurtle turtle) {
            super((EntityLiving)turtle);
            this.turtle = turtle;
        }

        public void func_75641_c() {
            if (this.turtle.func_70090_H()) {
                this.turtle.field_70181_x += 0.005;
                if (this.turtle.func_174831_c(this.turtle.getHomePos()) > 256.0) {
                    this.turtle.func_70659_e(Math.max(this.turtle.func_70689_ay() / 2.0f, 0.08f));
                }
                if (this.turtle.func_70631_g_()) {
                    this.turtle.func_70659_e(Math.max(this.turtle.func_70689_ay() / 3.0f, 0.06f));
                }
                if (this.field_188491_h != EntityMoveHelper.Action.MOVE_TO || this.turtle.func_70661_as().func_75500_f()) {
                    this.turtle.func_70659_e(0.0f);
                    return;
                }
            }
            if (this.field_188491_h == EntityMoveHelper.Action.MOVE_TO && this.turtle.func_70090_H() && !this.turtle.func_70661_as().func_75500_f()) {
                double x = this.field_75646_b - this.turtle.field_70165_t;
                double y = this.field_75647_c - this.turtle.field_70163_u;
                double z = this.field_75644_d - this.turtle.field_70161_v;
                double distance = Math.sqrt(x * x + y * y + z * z);
                if (distance < 1.0E-5) {
                    this.turtle.func_70659_e(0.0f);
                    return;
                }
                float yaw = (float)(MathHelper.func_181159_b((double)z, (double)x) * 57.29577951308232) - 90.0f;
                this.turtle.field_70761_aq = this.turtle.field_70177_z = this.func_75639_a(this.turtle.field_70177_z, yaw, 90.0f);
                float desiredSpeed = (float)(this.field_75645_e * this.turtle.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111126_e());
                this.turtle.func_70659_e(this.turtle.func_70689_ay() + (desiredSpeed - this.turtle.func_70689_ay()) * 0.125f);
                this.turtle.field_70181_x += (double)this.turtle.func_70689_ay() * (y /= distance) * 0.1;
            } else if (!this.turtle.func_70090_H()) {
                super.func_75641_c();
                if (this.turtle.field_70122_E) {
                    this.turtle.func_70659_e(Math.max(this.turtle.func_70689_ay() / 2.0f, 0.06f));
                }
            }
        }
    }
}

