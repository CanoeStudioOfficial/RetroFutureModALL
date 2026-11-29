/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.material.Material
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.MoverType
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.EntityAIBase
 *  net.minecraft.entity.ai.EntityMoveHelper
 *  net.minecraft.entity.ai.EntityMoveHelper$Action
 *  net.minecraft.entity.passive.EntityWaterMob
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
 *  net.minecraft.pathfinding.Path
 *  net.minecraft.pathfinding.PathNavigate
 *  net.minecraft.pathfinding.PathNavigateSwimmer
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.entity;

import javax.annotation.Nullable;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.passive.EntityWaterMob;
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
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.PathNavigateSwimmer;
import net.minecraft.stats.StatList;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.entity.IFishBucketEntity;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public abstract class EntityAbstractFish
extends EntityWaterMob
implements IFishBucketEntity {
    private static final DataParameter<Boolean> FROM_BUCKET = EntityDataManager.func_187226_a(EntityAbstractFish.class, (DataSerializer)DataSerializers.field_187198_h);

    protected EntityAbstractFish(World world) {
        super(world);
        this.field_70765_h = new FishMoveHelper(this);
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(FROM_BUCKET, (Object)false);
    }

    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(3.0);
    }

    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new FishPanicGoal(this));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new FishAvoidPlayerGoal(this));
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new FishSwimGoal(this));
    }

    protected PathNavigate func_175447_b(World world) {
        return new PathNavigateSwimmer((EntityLiving)this, world);
    }

    public void func_191986_a(float strafe, float vertical, float forward) {
        if (this.func_70613_aW() && this.func_70090_H()) {
            this.func_191958_b(strafe, vertical, forward, 0.01f);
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
        if (!this.func_70090_H() && this.field_70122_E && this.field_70124_G) {
            this.field_70181_x += 0.4;
            this.field_70159_w += (double)((this.field_70146_Z.nextFloat() * 2.0f - 1.0f) * 0.05f);
            this.field_70179_y += (double)((this.field_70146_Z.nextFloat() * 2.0f - 1.0f) * 0.05f);
            this.field_70122_E = false;
            this.field_70160_al = true;
            this.func_184185_a(this.getFlopSound(), this.func_70599_aP(), this.func_70647_i());
        }
        super.func_70636_d();
    }

    public boolean func_184645_a(EntityPlayer player, EnumHand hand) {
        ItemStack held = player.func_184586_b(hand);
        if (held.func_77973_b() != Items.field_151131_as || !this.func_70089_S()) {
            return super.func_184645_a(player, hand);
        }
        ItemStack bucket = this.getBucketStack();
        if (bucket.func_190926_b()) {
            return super.func_184645_a(player, hand);
        }
        this.writeToBucket(bucket);
        this.func_184185_a(this.getBucketPickupSound(), 1.0f, 1.0f);
        if (!this.field_70170_p.field_72995_K) {
            held.func_190918_g(1);
            if (held.func_190926_b()) {
                player.func_184611_a(hand, bucket);
            } else if (!player.field_71071_by.func_70441_a(bucket)) {
                player.func_71019_a(bucket, false);
            }
            player.func_71029_a(StatList.func_188057_b((Item)Items.field_151131_as));
            if (player instanceof EntityPlayerMP) {
                this.onBucketCapture((EntityPlayerMP)player);
            }
            this.func_70106_y();
        }
        return true;
    }

    protected SoundEvent getBucketPickupSound() {
        return FFDSounds.BUCKET_FILL_FISH;
    }

    protected boolean triggersTacticalFishing() {
        return true;
    }

    protected void onBucketCapture(EntityPlayerMP player) {
        if (this.triggersTacticalFishing()) {
            FFDAdvancements.TACTICAL_FISHING.trigger(player);
        }
    }

    protected void writeToBucket(ItemStack bucket) {
        if (this.func_145818_k_()) {
            bucket.func_151001_c(this.func_95999_t());
        }
        NBTTagCompound entityTag = bucket.func_190925_c("EntityTag");
        if (this.func_175446_cd()) {
            entityTag.func_74757_a("NoAI", true);
        }
        if (this.func_174814_R()) {
            entityTag.func_74757_a("Silent", true);
        }
        if (this.func_189652_ae()) {
            entityTag.func_74757_a("NoGravity", true);
        }
        if (this.func_184202_aL()) {
            entityTag.func_74757_a("Glowing", true);
        }
        if (this.func_190530_aW()) {
            entityTag.func_74757_a("Invulnerable", true);
        }
        if (this.func_104002_bU()) {
            entityTag.func_74757_a("PersistenceRequired", true);
        }
        entityTag.func_74776_a("Health", this.func_110143_aJ());
    }

    @Override
    public void readFromBucket(ItemStack bucket) {
        if (bucket.func_82837_s()) {
            this.func_96094_a(bucket.func_82833_r());
        }
        this.setFromBucket(true);
        if (bucket.func_77942_o() && bucket.func_77978_p().func_150297_b("EntityTag", 10)) {
            NBTTagCompound entityTag = bucket.func_77978_p().func_74775_l("EntityTag");
            if (entityTag.func_150297_b("CustomName", 8)) {
                this.func_96094_a(entityTag.func_74779_i("CustomName"));
            }
            if (entityTag.func_150297_b("NoAI", 1)) {
                this.func_94061_f(entityTag.func_74767_n("NoAI"));
            }
            if (entityTag.func_150297_b("Silent", 1)) {
                this.func_174810_b(entityTag.func_74767_n("Silent"));
            }
            if (entityTag.func_150297_b("NoGravity", 1)) {
                this.func_189654_d(entityTag.func_74767_n("NoGravity"));
            }
            if (entityTag.func_150297_b("Glowing", 1)) {
                this.func_184195_f(entityTag.func_74767_n("Glowing"));
            }
            if (entityTag.func_150297_b("Invulnerable", 1)) {
                this.func_184224_h(entityTag.func_74767_n("Invulnerable"));
            }
            if (entityTag.func_74767_n("PersistenceRequired")) {
                this.func_110163_bv();
            }
            if (entityTag.func_150297_b("Health", 99)) {
                this.func_70606_j(entityTag.func_74760_g("Health"));
            }
        }
        this.func_110163_bv();
    }

    public boolean isFromBucket() {
        return (Boolean)this.field_70180_af.func_187225_a(FROM_BUCKET);
    }

    public void setFromBucket(boolean fromBucket) {
        this.field_70180_af.func_187227_b(FROM_BUCKET, (Object)fromBucket);
    }

    public void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74757_a("FromBucket", this.isFromBucket());
    }

    public void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.setFromBucket(compound.func_74767_n("FromBucket"));
        if (this.isFromBucket()) {
            this.func_110163_bv();
        }
    }

    protected boolean func_70692_ba() {
        return !this.isFromBucket() && !this.func_145818_k_();
    }

    public int func_70641_bl() {
        return 8;
    }

    public boolean func_70601_bi() {
        BlockPos pos = new BlockPos((Entity)this);
        int seaLevel = this.field_70170_p.func_181545_F();
        return pos.func_177956_o() >= seaLevel - 13 && pos.func_177956_o() <= seaLevel && this.field_70170_p.func_180495_p(pos).func_185904_a() == Material.field_151586_h && this.field_70170_p.func_180495_p(pos.func_177977_b()).func_185904_a() == Material.field_151586_h && this.field_70170_p.func_180495_p(pos.func_177984_a()).func_177230_c() == Blocks.field_150355_j && super.func_70601_bi() && this.func_70058_J();
    }

    public float func_70047_e() {
        return this.field_70131_O * 0.65f;
    }

    protected boolean canRandomSwim() {
        return true;
    }

    protected abstract ItemStack getBucketStack();

    protected abstract SoundEvent getFlopSound();

    protected SoundEvent func_184184_Z() {
        return FFDSounds.FISH_SWIM;
    }

    @Nullable
    private static Vec3d findRandomWaterTarget(EntityAbstractFish fish, int horizontal, int vertical) {
        BlockPos origin = fish.func_180425_c();
        for (int attempt = 0; attempt < 20; ++attempt) {
            BlockPos candidate = origin.func_177982_a(fish.field_70146_Z.nextInt(horizontal * 2 + 1) - horizontal, fish.field_70146_Z.nextInt(vertical * 2 + 1) - vertical, fish.field_70146_Z.nextInt(horizontal * 2 + 1) - horizontal);
            if (fish.field_70170_p.func_180495_p(candidate).func_185904_a() != Material.field_151586_h) continue;
            return new Vec3d((Vec3i)candidate).func_72441_c(0.5, 0.5, 0.5);
        }
        return null;
    }

    @Nullable
    private static Vec3d findWaterTargetAway(EntityAbstractFish fish, Vec3d source, int horizontal, int vertical) {
        BlockPos origin = fish.func_180425_c();
        double awayX = fish.field_70165_t - source.field_72450_a;
        double awayZ = fish.field_70161_v - source.field_72449_c;
        double currentDistance = fish.func_70092_e(source.field_72450_a, source.field_72448_b, source.field_72449_c);
        for (int attempt = 0; attempt < 10; ++attempt) {
            double distance;
            BlockPos candidate;
            int offsetX = fish.field_70146_Z.nextInt(horizontal * 2 + 1) - horizontal;
            int offsetY = fish.field_70146_Z.nextInt(vertical * 2 + 1) - vertical;
            int offsetZ = fish.field_70146_Z.nextInt(horizontal * 2 + 1) - horizontal;
            if ((double)offsetX * awayX + (double)offsetZ * awayZ < 0.0 || fish.field_70170_p.func_180495_p(candidate = origin.func_177982_a(offsetX, offsetY, offsetZ)).func_185904_a() != Material.field_151586_h || !((distance = candidate.func_177954_c(source.field_72450_a, source.field_72448_b, source.field_72449_c)) >= currentDistance)) continue;
            return new Vec3d((Vec3i)candidate).func_72441_c(0.5, 0.5, 0.5);
        }
        return null;
    }

    @Nullable
    private static EntityPlayer findPlayerToAvoid(EntityAbstractFish fish) {
        EntityPlayer closest = null;
        double closestDistance = 64.0;
        for (EntityPlayer candidate : fish.field_70170_p.field_73010_i) {
            double distance = fish.func_70068_e((Entity)candidate);
            if (distance > closestDistance || candidate.func_184812_l_() || candidate.func_175149_v() || fish.func_184191_r((Entity)candidate) || !fish.func_70635_at().func_75522_a((Entity)candidate)) continue;
            closest = candidate;
            closestDistance = distance;
        }
        return closest;
    }

    private static final class FishSwimGoal
    extends EntityAIBase {
        private final EntityAbstractFish fish;
        @Nullable
        private Path path;

        private FishSwimGoal(EntityAbstractFish fish) {
            this.fish = fish;
            this.func_75248_a(1);
        }

        public boolean func_75250_a() {
            if (!this.fish.func_70090_H() || !this.fish.canRandomSwim() || this.fish.field_70146_Z.nextInt(40) != 0) {
                return false;
            }
            Vec3d target = EntityAbstractFish.findRandomWaterTarget(this.fish, 10, 7);
            if (target == null) {
                return false;
            }
            this.path = this.fish.func_70661_as().func_75488_a(target.field_72450_a, target.field_72448_b, target.field_72449_c);
            return this.path != null;
        }

        public boolean func_75253_b() {
            return this.fish.func_70090_H() && this.fish.canRandomSwim() && !this.fish.func_70661_as().func_75500_f();
        }

        public void func_75249_e() {
            this.fish.func_70661_as().func_75484_a(this.path, 1.0);
        }

        public void func_75251_c() {
            this.path = null;
        }
    }

    private static final class FishMoveHelper
    extends EntityMoveHelper {
        private final EntityAbstractFish fish;

        private FishMoveHelper(EntityAbstractFish fish) {
            super((EntityLiving)fish);
            this.fish = fish;
        }

        public void func_75641_c() {
            if (this.fish.func_70055_a(Material.field_151586_h)) {
                this.fish.field_70181_x += 0.005;
            }
            if (this.field_188491_h == EntityMoveHelper.Action.MOVE_TO && !this.fish.func_70661_as().func_75500_f()) {
                double distance;
                double x = this.field_75646_b - this.fish.field_70165_t;
                double y = this.field_75647_c - this.fish.field_70163_u;
                double z = this.field_75644_d - this.fish.field_70161_v;
                float targetSpeed = (float)(this.field_75645_e * this.fish.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111126_e());
                this.fish.func_70659_e(this.fish.func_70689_ay() + (targetSpeed - this.fish.func_70689_ay()) * 0.125f);
                if (y != 0.0 && (distance = Math.sqrt(x * x + y * y + z * z)) > 1.0E-5) {
                    this.fish.field_70181_x += (double)this.fish.func_70689_ay() * (y / distance) * 0.1;
                }
                if (x != 0.0 || z != 0.0) {
                    float yaw = (float)(MathHelper.func_181159_b((double)z, (double)x) * 180.0 / Math.PI) - 90.0f;
                    this.fish.field_70761_aq = this.fish.field_70177_z = this.func_75639_a(this.fish.field_70177_z, yaw, 90.0f);
                }
            } else {
                this.fish.func_70659_e(0.0f);
            }
        }
    }

    private static final class FishAvoidPlayerGoal
    extends EntityAIBase {
        private final EntityAbstractFish fish;
        @Nullable
        private EntityPlayer player;
        @Nullable
        private Path path;

        private FishAvoidPlayerGoal(EntityAbstractFish fish) {
            this.fish = fish;
            this.func_75248_a(1);
        }

        public boolean func_75250_a() {
            this.player = EntityAbstractFish.findPlayerToAvoid(this.fish);
            if (this.player == null) {
                return false;
            }
            Vec3d target = EntityAbstractFish.findWaterTargetAway(this.fish, new Vec3d(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v), 16, 7);
            if (target == null || this.player.func_70092_e(target.field_72450_a, target.field_72448_b, target.field_72449_c) < this.player.func_70068_e((Entity)this.fish)) {
                return false;
            }
            this.path = this.fish.func_70661_as().func_75488_a(target.field_72450_a, target.field_72448_b, target.field_72449_c);
            return this.path != null;
        }

        public boolean func_75253_b() {
            return this.player != null && !this.fish.func_70661_as().func_75500_f();
        }

        public void func_75249_e() {
            this.fish.func_70661_as().func_75484_a(this.path, 1.6);
        }

        public void func_75246_d() {
            this.fish.func_70661_as().func_75489_a(this.fish.func_70068_e((Entity)this.player) < 49.0 ? 1.4 : 1.6);
        }

        public void func_75251_c() {
            this.player = null;
            this.path = null;
        }
    }

    private static final class FishPanicGoal
    extends EntityAIBase {
        private final EntityAbstractFish fish;
        @Nullable
        private Path path;

        private FishPanicGoal(EntityAbstractFish fish) {
            this.fish = fish;
            this.func_75248_a(1);
        }

        public boolean func_75250_a() {
            if (this.fish.func_70643_av() == null && !this.fish.func_70027_ad()) {
                return false;
            }
            Vec3d target = EntityAbstractFish.findRandomWaterTarget(this.fish, 5, 4);
            if (target == null) {
                return false;
            }
            this.path = this.fish.func_70661_as().func_75488_a(target.field_72450_a, target.field_72448_b, target.field_72449_c);
            return this.path != null;
        }

        public boolean func_75253_b() {
            return !this.fish.func_70661_as().func_75500_f();
        }

        public void func_75249_e() {
            this.fish.func_70661_as().func_75484_a(this.path, 1.25);
        }

        public void func_75251_c() {
            this.path = null;
        }
    }
}

