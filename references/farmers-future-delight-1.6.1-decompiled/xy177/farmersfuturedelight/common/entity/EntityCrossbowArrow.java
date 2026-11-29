/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityList
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.entity.projectile.EntityTippedArrow
 *  net.minecraft.init.Items
 *  net.minecraft.init.MobEffects
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.EntitySelectors
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.registry.IEntityAdditionalSpawnData
 */
package xy177.farmersfuturedelight.common.entity;

import com.google.common.base.Predicate;
import io.netty.buffer.ByteBuf;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityTippedArrow;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.registry.IEntityAdditionalSpawnData;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.entity.EntityPhantom;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class EntityCrossbowArrow
extends EntityTippedArrow
implements IEntityAdditionalSpawnData {
    private final Set<Integer> piercedEntityIds = new HashSet<Integer>();
    private final Set<UUID> killedEntityIds = new HashSet<UUID>();
    private final Set<ResourceLocation> killedEntityTypes = new HashSet<ResourceLocation>();
    private int killedPhantoms;
    private ItemStack projectileStack = new ItemStack(Items.field_151032_g);
    private int piercingLevel;
    private boolean spectral;

    public EntityCrossbowArrow(World world) {
        super(world);
    }

    public EntityCrossbowArrow(World world, EntityLivingBase shooter, ItemStack projectile, int piercingLevel) {
        super(world, shooter);
        this.projectileStack = projectile.func_77946_l();
        this.projectileStack.func_190920_e(1);
        this.piercingLevel = Math.max(0, Math.min(4, piercingLevel));
        boolean bl = this.spectral = projectile.func_77973_b() == Items.field_185166_h;
        if (projectile.func_77973_b() == Items.field_185167_i) {
            this.func_184555_a(projectile);
        }
    }

    protected ItemStack func_184550_j() {
        return this.projectileStack.func_77946_l();
    }

    public boolean isSpectralArrow() {
        return this.spectral;
    }

    public void func_70071_h_() {
        super.func_70071_h_();
        if (this.field_70170_p.field_72995_K && this.spectral && !this.field_70254_i) {
            this.field_70170_p.func_175688_a(EnumParticleTypes.SPELL, this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.0, 0.0, 0.0, new int[0]);
        }
    }

    public void writeSpawnData(ByteBuf buffer) {
        ByteBufUtils.writeItemStack((ByteBuf)buffer, (ItemStack)this.projectileStack);
        buffer.writeInt(this.piercingLevel);
        buffer.writeBoolean(this.spectral);
        buffer.writeInt(this.field_70250_c == null ? -1 : this.field_70250_c.func_145782_y());
        buffer.writeDouble(this.field_70159_w);
        buffer.writeDouble(this.field_70181_x);
        buffer.writeDouble(this.field_70179_y);
    }

    public void readSpawnData(ByteBuf buffer) {
        this.projectileStack = ByteBufUtils.readItemStack((ByteBuf)buffer);
        this.piercingLevel = Math.max(0, Math.min(4, buffer.readInt()));
        this.spectral = buffer.readBoolean();
        int shooterId = buffer.readInt();
        Entity entity = this.field_70250_c = shooterId < 0 ? null : this.field_70170_p.func_73045_a(shooterId);
        if (this.projectileStack.func_77973_b() == Items.field_185167_i) {
            this.func_184555_a(this.projectileStack);
        }
        this.func_70016_h(buffer.readDouble(), buffer.readDouble(), buffer.readDouble());
    }

    public void func_184185_a(SoundEvent sound, float volume, float pitch) {
        super.func_184185_a(sound == SoundEvents.field_187731_t ? FFDSounds.CROSSBOW_HIT : sound, volume, pitch);
    }

    protected void func_184548_a(EntityLivingBase target) {
        super.func_184548_a(target);
        if (this.spectral) {
            target.func_70690_d(new PotionEffect(MobEffects.field_188423_x, 200, 0));
        }
    }

    protected Entity func_184551_a(Vec3d start, Vec3d end) {
        AxisAlignedBB bounds = this.func_174813_aQ().func_72321_a(this.field_70159_w, this.field_70181_x, this.field_70179_y).func_186662_g(1.0);
        Predicate targets = entity -> EntitySelectors.field_180132_d.apply(entity) && entity.func_70089_S() && entity.func_70067_L();
        List entities = this.field_70170_p.func_175674_a((Entity)this, bounds, targets);
        Entity nearest = null;
        double nearestDistance = 0.0;
        for (Entity entity2 : entities) {
            RayTraceResult intercept;
            if (entity2 == this.field_70250_c && this.field_70173_aa < 5 || this.piercedEntityIds.contains(entity2.func_145782_y()) || (intercept = entity2.func_174813_aQ().func_186662_g((double)0.3f).func_72327_a(start, end)) == null) continue;
            double distance = start.func_72436_e(intercept.field_72307_f);
            if (nearest != null && !(distance < nearestDistance)) continue;
            nearest = entity2;
            nearestDistance = distance;
        }
        return nearest;
    }

    protected void func_184549_a(RayTraceResult result) {
        if (result.field_72308_g == null) {
            this.piercedEntityIds.clear();
            super.func_184549_a(result);
            return;
        }
        if (this.piercingLevel <= 0) {
            boolean wasAlive = result.field_72308_g.func_70089_S();
            super.func_184549_a(result);
            this.recordKill(result.field_72308_g, wasAlive);
            return;
        }
        if (this.piercedEntityIds.size() >= this.piercingLevel + 1) {
            this.func_70106_y();
            return;
        }
        Entity target = result.field_72308_g;
        boolean wasAlive = target.func_70089_S();
        this.piercedEntityIds.add(target.func_145782_y());
        super.func_184549_a(result);
        this.recordKill(target, wasAlive);
        if (this.field_70128_L) {
            this.field_70128_L = false;
        }
    }

    private void recordKill(Entity target, boolean wasAlive) {
        if (this.field_70170_p.field_72995_K || !(this.field_70250_c instanceof EntityPlayerMP) || !wasAlive || target.func_70089_S() || !this.killedEntityIds.add(target.func_110124_au())) {
            return;
        }
        ResourceLocation type = EntityList.func_191301_a((Entity)target);
        if (type != null) {
            this.killedEntityTypes.add(type);
        }
        if (target instanceof EntityPhantom) {
            ++this.killedPhantoms;
        }
        EntityPlayerMP player = (EntityPlayerMP)this.field_70250_c;
        if (this.killedPhantoms >= 2) {
            FFDAdvancements.TWO_BIRDS_ONE_ARROW.trigger(player);
        }
        if (this.killedEntityTypes.size() >= 5) {
            FFDAdvancements.ARBALISTIC.trigger(player);
        }
    }

    public void func_70014_b(NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74782_a("CrossbowProjectile", (NBTBase)this.projectileStack.func_77955_b(new NBTTagCompound()));
        compound.func_74768_a("CrossbowPiercing", this.piercingLevel);
        compound.func_74757_a("CrossbowSpectral", this.spectral);
    }

    public void func_70037_a(NBTTagCompound compound) {
        super.func_70037_a(compound);
        if (compound.func_150297_b("CrossbowProjectile", 10)) {
            this.projectileStack = new ItemStack(compound.func_74775_l("CrossbowProjectile"));
        }
        this.piercingLevel = Math.max(0, Math.min(4, compound.func_74762_e("CrossbowPiercing")));
        this.spectral = compound.func_74767_n("CrossbowSpectral");
        this.piercedEntityIds.clear();
        this.killedEntityIds.clear();
        this.killedEntityTypes.clear();
        this.killedPhantoms = 0;
    }
}

