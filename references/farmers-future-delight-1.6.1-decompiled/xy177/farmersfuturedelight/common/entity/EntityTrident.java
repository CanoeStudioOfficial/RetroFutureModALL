/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.enchantment.EnchantmentHelper
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.effect.EntityLightningBolt
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.entity.projectile.EntityArrow
 *  net.minecraft.entity.projectile.EntityArrow$PickupStatus
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.EntityDamageSourceIndirect
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.fml.common.registry.IThrowableEntity
 */
package xy177.farmersfuturedelight.common.entity;

import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.registry.IThrowableEntity;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.registry.FFDEnchantments;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.core.FFDGameplayHooks;

public class EntityTrident
extends EntityArrow
implements IThrowableEntity {
    private static final DataParameter<Byte> LOYALTY = EntityDataManager.func_187226_a(EntityTrident.class, (DataSerializer)DataSerializers.field_187191_a);
    private static final DataParameter<Boolean> RETURNING = EntityDataManager.func_187226_a(EntityTrident.class, (DataSerializer)DataSerializers.field_187198_h);
    private ItemStack tridentStack = new ItemStack(FFDItems.TRIDENT);
    private boolean dealtDamage;
    private int returnTicks;
    private int ownerEntityId = -1;
    private UUID ownerUuid;
    private boolean suppressGroundDespawn;

    public EntityTrident(World world) {
        super(world);
        this.func_70239_b(8.0);
    }

    public EntityTrident(World world, EntityLivingBase shooter, ItemStack stack) {
        super(world, shooter);
        this.tridentStack = stack.func_77946_l();
        this.tridentStack.func_190920_e(1);
        FFDGameplayHooks.captureProjectileCanDestroy((Entity)this, stack);
        this.field_70180_af.func_187227_b(LOYALTY, (Object)EntityTrident.loyaltyByte(stack));
        this.setThrower((Entity)shooter);
        this.func_70239_b(8.0);
    }

    public EntityTrident(World world, double x, double y, double z) {
        super(world, x, y, z);
        this.func_70239_b(8.0);
    }

    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a(LOYALTY, (Object)0);
        this.field_70180_af.func_187214_a(RETURNING, (Object)false);
    }

    public ItemStack getTridentStack() {
        return this.tridentStack.func_77946_l();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void func_70071_h_() {
        boolean advancedFromEmbeddedBlock;
        boolean returnInProgress;
        boolean returning;
        boolean readyToReturn;
        int loyalty = this.getLoyalty();
        if (this.field_184552_b > 4) {
            this.dealtDamage = true;
        }
        Entity owner = this.getThrower();
        boolean bl = readyToReturn = this.dealtDamage || this.isReturning();
        if (loyalty > 0 && readyToReturn && owner != null && !this.isValidOwner(owner)) {
            if (!this.field_70170_p.field_72995_K && this.field_70251_a == EntityArrow.PickupStatus.ALLOWED) {
                this.func_70099_a(this.func_184550_j(), 0.1f);
            }
            this.func_70106_y();
            return;
        }
        boolean bl2 = returning = loyalty > 0 && readyToReturn && owner != null;
        if (returning) {
            double pickupDistance = (double)owner.field_70130_N + 1.0;
            if (!(owner instanceof EntityPlayer) && this.distanceSqToOwnerEye(owner) < pickupDistance * pickupDistance) {
                this.func_70106_y();
                return;
            }
            this.field_70180_af.func_187227_b(RETURNING, (Object)true);
        }
        this.field_70145_X = returnInProgress = loyalty > 0 && (returning || this.isReturning());
        this.func_189654_d(returnInProgress);
        if (returnInProgress) {
            this.field_70254_i = false;
        }
        if (returning) {
            Vec3d direction = new Vec3d(owner.field_70165_t - this.field_70165_t, owner.field_70163_u + (double)owner.func_70047_e() - this.field_70163_u, owner.field_70161_v - this.field_70161_v);
            this.field_70163_u += direction.field_72448_b * 0.015 * (double)loyalty;
            direction = direction.func_72432_b();
            double acceleration = 0.05 * (double)loyalty;
            this.field_70159_w += direction.field_72450_a * acceleration - this.field_70159_w * 0.05;
            this.field_70181_x += direction.field_72448_b * acceleration - this.field_70181_x * 0.05;
            this.field_70179_y += direction.field_72449_c * acceleration - this.field_70179_y * 0.05;
            if (this.returnTicks == 0) {
                this.func_184185_a(FFDSounds.TRIDENT_RETURN, 10.0f, 1.0f);
            }
            ++this.returnTicks;
        }
        float previousYaw = this.field_70177_z;
        float previousPitch = this.field_70125_A;
        Vec3d returnMovement = returnInProgress ? new Vec3d(this.field_70159_w, this.field_70181_x, this.field_70179_y) : null;
        this.suppressGroundDespawn = loyalty > 0 && this.field_70251_a == EntityArrow.PickupStatus.ALLOWED && this.field_70254_i;
        try {
            super.func_70071_h_();
        }
        finally {
            this.suppressGroundDespawn = false;
        }
        boolean bl3 = advancedFromEmbeddedBlock = !this.field_70128_L && returnInProgress && this.field_70254_i;
        if (advancedFromEmbeddedBlock) {
            this.advanceReturnThroughEmbeddedBlock();
        }
        if (!advancedFromEmbeddedBlock && !this.field_70128_L && this.func_70090_H() && !this.field_70254_i) {
            double correction = 1.6500000000000001;
            this.field_70159_w *= correction;
            this.field_70181_x *= correction;
            this.field_70179_y *= correction;
        }
        if (!this.field_70128_L && returnMovement != null) {
            this.updateReturnRotation(previousYaw, previousPitch, returnMovement);
        }
    }

    public void func_70106_y() {
        if (this.suppressGroundDespawn && this.field_70254_i && this.getLoyalty() > 0 && this.field_70251_a == EntityArrow.PickupStatus.ALLOWED) {
            return;
        }
        super.func_70106_y();
    }

    private void advanceReturnThroughEmbeddedBlock() {
        this.field_70254_i = false;
        this.field_184552_b = 0;
        this.field_70165_t += this.field_70159_w;
        this.field_70163_u += this.field_70181_x;
        this.field_70161_v += this.field_70179_y;
        this.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
        this.field_70159_w *= 0.99;
        this.field_70181_x *= 0.99;
        this.field_70179_y *= 0.99;
    }

    private void updateReturnRotation(float previousYaw, float previousPitch, Vec3d movement) {
        this.field_70126_B = previousYaw;
        this.field_70127_C = previousPitch;
        float horizontalSpeed = MathHelper.func_76133_a((double)(movement.field_72450_a * movement.field_72450_a + movement.field_72449_c * movement.field_72449_c));
        this.field_70177_z = (float)(MathHelper.func_181159_b((double)(-movement.field_72450_a), (double)(-movement.field_72449_c)) * 57.29577951308232);
        this.field_70125_A = (float)(MathHelper.func_181159_b((double)movement.field_72448_b, (double)horizontalSpeed) * 57.29577951308232);
        while (this.field_70125_A - this.field_70127_C < -180.0f) {
            this.field_70127_C -= 360.0f;
        }
        while (this.field_70125_A - this.field_70127_C >= 180.0f) {
            this.field_70127_C += 360.0f;
        }
        while (this.field_70177_z - this.field_70126_B < -180.0f) {
            this.field_70126_B -= 360.0f;
        }
        while (this.field_70177_z - this.field_70126_B >= 180.0f) {
            this.field_70126_B += 360.0f;
        }
        this.field_70125_A = this.field_70127_C + (this.field_70125_A - this.field_70127_C) * 0.2f;
        this.field_70177_z = this.field_70126_B + (this.field_70177_z - this.field_70126_B) * 0.2f;
    }

    @Nullable
    protected Entity func_184551_a(Vec3d start, Vec3d end) {
        return this.dealtDamage ? null : super.func_184551_a(start, end);
    }

    protected void func_184549_a(RayTraceResult result) {
        BlockPos pos;
        Entity target = result.field_72308_g;
        if (target == null) {
            if (this.field_70145_X) {
                return;
            }
            boolean silent = this.func_174814_R();
            this.func_174810_b(true);
            super.func_184549_a(result);
            this.func_174810_b(silent);
            this.func_184185_a(FFDSounds.TRIDENT_HIT_GROUND, 1.0f, 1.0f);
            return;
        }
        if (this.dealtDamage) {
            return;
        }
        Entity owner = this.getThrower();
        float damage = 8.0f;
        if (target instanceof EntityLivingBase) {
            damage += FFDEnchantments.getImpalingDamage(this.tridentStack, (EntityLivingBase)target);
        }
        DamageSource source = new EntityDamageSourceIndirect("trident", (Entity)this, (Entity)(owner == null ? this : owner)).func_76349_b();
        this.dealtDamage = true;
        boolean damaged = target.func_70097_a(source, damage);
        if (damaged && owner instanceof EntityPlayerMP) {
            FFDAdvancements.THROW_TRIDENT.trigger((EntityPlayerMP)owner);
        }
        if (damaged && target instanceof EntityLivingBase) {
            EntityLivingBase living = (EntityLivingBase)target;
            if (owner instanceof EntityLivingBase) {
                EnchantmentHelper.func_151384_a((EntityLivingBase)living, (Entity)owner);
                EnchantmentHelper.func_151385_b((EntityLivingBase)((EntityLivingBase)owner), (Entity)living);
            }
            this.func_184548_a(living);
        }
        this.field_70159_w *= -0.01;
        this.field_70181_x *= -0.1;
        this.field_70179_y *= -0.01;
        float volume = 1.0f;
        if (!this.field_70170_p.field_72995_K && this.field_70170_p.func_72911_I() && FFDEnchantments.hasChanneling(this.tridentStack) && this.field_70170_p.func_175678_i(pos = target.func_180425_c())) {
            this.field_70170_p.func_72942_c((Entity)new EntityLightningBolt(this.field_70170_p, (double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o(), (double)pos.func_177952_p() + 0.5, false));
            if (owner instanceof EntityPlayerMP && this.hasVillagerInLightningRange(pos)) {
                FFDAdvancements.VERY_VERY_FRIGHTENING.trigger((EntityPlayerMP)owner);
            }
            volume = 5.0f;
        }
        this.func_184185_a(volume > 1.0f ? FFDSounds.TRIDENT_THUNDER : FFDSounds.TRIDENT_HIT, volume, 1.0f);
    }

    public void func_70100_b_(EntityPlayer player) {
        if (this.field_70170_p.field_72995_K || !this.field_70254_i && !this.field_70145_X || this.field_70249_b > 0) {
            return;
        }
        Entity owner = this.getThrower();
        if (owner != null && !this.isOwner((Entity)player)) {
            return;
        }
        if (this.field_70254_i) {
            super.func_70100_b_(player);
            return;
        }
        if (this.field_70145_X) {
            this.tryPickup(player);
        }
    }

    protected ItemStack func_184550_j() {
        return this.tridentStack.func_77946_l();
    }

    public void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74782_a("Trident", (NBTBase)this.tridentStack.func_77955_b(new NBTTagCompound()));
        compound.func_74757_a("DealtDamage", this.dealtDamage);
        if (this.ownerUuid != null) {
            compound.func_186854_a("Owner", this.ownerUuid);
        }
    }

    public void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        if (compound.func_150297_b("Trident", 10)) {
            this.tridentStack = new ItemStack(compound.func_74775_l("Trident"));
        }
        if (this.tridentStack.func_190926_b()) {
            this.tridentStack = new ItemStack(FFDItems.TRIDENT);
        }
        this.dealtDamage = compound.func_74767_n("DealtDamage");
        this.returnTicks = 0;
        this.ownerUuid = compound.func_186855_b("Owner") ? compound.func_186857_a("Owner") : null;
        this.ownerEntityId = -1;
        this.field_70250_c = null;
        this.field_70180_af.func_187227_b(LOYALTY, (Object)EntityTrident.loyaltyByte(this.tridentStack));
        this.field_70180_af.func_187227_b(RETURNING, (Object)false);
    }

    private int getLoyalty() {
        return (Byte)this.field_70180_af.func_187225_a(LOYALTY) & 0xFF;
    }

    private boolean isReturning() {
        return (Boolean)this.field_70180_af.func_187225_a(RETURNING);
    }

    public boolean func_145770_h(double x, double y, double z) {
        return true;
    }

    @Nullable
    public Entity getThrower() {
        Entity owner;
        if (this.field_70250_c != null && this.field_70250_c.field_70170_p == this.field_70170_p && this.field_70170_p.func_73045_a(this.field_70250_c.func_145782_y()) == this.field_70250_c) {
            return this.field_70250_c;
        }
        this.field_70250_c = null;
        Entity entity = owner = this.ownerEntityId < 0 ? null : this.field_70170_p.func_73045_a(this.ownerEntityId);
        if (owner != null && this.ownerUuid != null && !this.ownerUuid.equals(owner.func_110124_au())) {
            owner = null;
        }
        if (owner == null && this.ownerUuid != null && this.field_70170_p instanceof WorldServer) {
            owner = ((WorldServer)this.field_70170_p).func_175733_a(this.ownerUuid);
        }
        if (owner != null) {
            this.field_70250_c = owner;
            this.ownerEntityId = owner.func_145782_y();
        }
        return owner;
    }

    public void setThrower(@Nullable Entity entity) {
        this.field_70250_c = entity;
        this.ownerEntityId = entity == null ? -1 : entity.func_145782_y();
        this.ownerUuid = entity == null ? null : entity.func_110124_au();
    }

    private boolean isValidOwner(@Nullable Entity owner) {
        return owner != null && owner.func_70089_S() && (!(owner instanceof EntityPlayerMP) || !((EntityPlayerMP)owner).func_175149_v());
    }

    private boolean isOwner(Entity entity) {
        return this.ownerUuid != null ? this.ownerUuid.equals(entity.func_110124_au()) : entity == this.field_70250_c;
    }

    private double distanceSqToOwnerEye(Entity owner) {
        double x = owner.field_70165_t - this.field_70165_t;
        double y = owner.field_70163_u + (double)owner.func_70047_e() - this.field_70163_u;
        double z = owner.field_70161_v - this.field_70161_v;
        return x * x + y * y + z * z;
    }

    private static byte loyaltyByte(ItemStack stack) {
        return (byte)MathHelper.func_76125_a((int)FFDEnchantments.getLoyalty(stack), (int)0, (int)127);
    }

    private void tryPickup(EntityPlayer player) {
        boolean pickedUp;
        if (this.field_70170_p.field_72995_K || this.field_70128_L) {
            return;
        }
        boolean bl = pickedUp = this.field_70251_a == EntityArrow.PickupStatus.CREATIVE_ONLY && player.field_71075_bZ.field_75098_d;
        if (this.field_70251_a == EntityArrow.PickupStatus.ALLOWED) {
            pickedUp = player.field_71071_by.func_70441_a(this.func_184550_j());
        }
        if (pickedUp) {
            player.func_71001_a((Entity)this, 1);
            this.func_70106_y();
        }
    }

    private boolean hasVillagerInLightningRange(BlockPos pos) {
        return !this.field_70170_p.func_72872_a(EntityVillager.class, new AxisAlignedBB((double)pos.func_177958_n() - 3.0, (double)pos.func_177956_o() - 3.0, (double)pos.func_177952_p() - 3.0, (double)pos.func_177958_n() + 4.0, (double)pos.func_177956_o() + 10.0, (double)pos.func_177952_p() + 4.0)).isEmpty();
    }
}

