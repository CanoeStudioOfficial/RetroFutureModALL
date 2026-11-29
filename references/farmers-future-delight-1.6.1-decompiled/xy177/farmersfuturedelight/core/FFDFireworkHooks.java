/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.item.EntityFireworkRocket
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.network.datasync.EntityDataManager$DataEntry
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.RayTraceResult$Type
 *  net.minecraft.util.math.Vec3d
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.event.entity.ProjectileImpactEvent
 *  net.minecraftforge.fml.common.eventhandler.Event
 */
package xy177.farmersfuturedelight.core;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import net.minecraftforge.fml.common.eventhandler.Event;

public final class FFDFireworkHooks {
    private static final String PENDING_HIT = "ffdFireworkPendingHit";
    private static final String LEFT_OWNER = "ffdFireworkLeftOwner";
    private static final DataParameter<Boolean> SHOT_AT_ANGLE = EntityDataManager.func_187226_a(EntityFireworkRocket.class, (DataSerializer)DataSerializers.field_187198_h);
    private static Method explosionDamageMethod;

    private FFDFireworkHooks() {
    }

    public static void initialize() {
    }

    public static void register(EntityFireworkRocket rocket) {
        rocket.func_184212_Q().func_187214_a(SHOT_AT_ANGLE, (Object)false);
    }

    public static void setShotAtAngle(EntityFireworkRocket rocket, boolean angled) {
        rocket.func_184212_Q().func_187227_b(SHOT_AT_ANGLE, (Object)angled);
    }

    public static void setShooter(EntityFireworkRocket rocket, EntityLivingBase shooter) {
        rocket.getEntityData().func_74778_a("ffdFireworkShooter", shooter.func_110124_au().toString());
    }

    public static Entity getShooter(EntityFireworkRocket rocket) {
        String uuid = rocket.getEntityData().func_74779_i("ffdFireworkShooter");
        if (uuid.isEmpty()) {
            return null;
        }
        for (Entity entity : rocket.field_70170_p.field_72996_f) {
            if (!uuid.equals(entity.func_110124_au().toString())) continue;
            return entity;
        }
        return null;
    }

    public static boolean isShotAtAngle(EntityFireworkRocket rocket) {
        return (Boolean)rocket.func_184212_Q().func_187225_a(SHOT_AT_ANGLE);
    }

    public static double horizontalAcceleration(double original, EntityFireworkRocket rocket) {
        return FFDFireworkHooks.isShotAtAngle(rocket) ? 1.0 : original;
    }

    public static double verticalAcceleration(double original, EntityFireworkRocket rocket) {
        return FFDFireworkHooks.isShotAtAngle(rocket) ? 0.0 : original;
    }

    public static void onFlightMove(EntityFireworkRocket rocket) {
        if (rocket.field_70170_p.field_72995_K || rocket.func_191511_j()) {
            return;
        }
        rocket.getEntityData().func_74768_a(PENDING_HIT, FFDFireworkHooks.findFlightHit(rocket));
    }

    public static void onAttachedFlight(EntityFireworkRocket rocket) {
        if (rocket.field_70170_p.field_72995_K || !rocket.func_191511_j()) {
            return;
        }
        rocket.getEntityData().func_74768_a(PENDING_HIT, FFDFireworkHooks.findFlightHit(rocket));
    }

    public static boolean finishFlightMove(EntityFireworkRocket rocket) {
        if (rocket.field_70170_p.field_72995_K) {
            return false;
        }
        NBTTagCompound data = rocket.getEntityData();
        int hit = data.func_74762_e(PENDING_HIT);
        data.func_82580_o(PENDING_HIT);
        if (hit != 2) {
            return false;
        }
        rocket.func_70107_b(data.func_74769_h("ffdFireworkHitX"), data.func_74769_h("ffdFireworkHitY"), data.func_74769_h("ffdFireworkHitZ"));
        rocket.field_70170_p.func_72960_a((Entity)rocket, (byte)17);
        FFDFireworkHooks.invokeExplosionDamage(rocket);
        rocket.func_70106_y();
        return true;
    }

    private static int findFlightHit(EntityFireworkRocket rocket) {
        Vec3d end;
        if (rocket.field_70145_X) {
            return 0;
        }
        Vec3d start = rocket.func_174791_d();
        RayTraceResult blockHit = rocket.field_70170_p.func_147447_a(start, end = start.func_72441_c(rocket.field_70159_w, rocket.field_70181_x, rocket.field_70179_y), false, true, false);
        Vec3d traceEnd = blockHit == null ? end : blockHit.field_72307_f;
        AxisAlignedBB search = rocket.func_174813_aQ().func_72321_a(rocket.field_70159_w, rocket.field_70181_x, rocket.field_70179_y).func_186662_g(1.0);
        double nearestDistance = start.func_72436_e(traceEnd);
        Entity shooter = FFDFireworkHooks.getShooter(rocket);
        boolean leftOwner = FFDFireworkHooks.hasLeftOwner(rocket, shooter, search);
        float margin = Math.max(0.0f, Math.min(0.3f, (float)(rocket.field_70173_aa - 2) / 20.0f));
        List candidates = rocket.field_70170_p.func_72839_b((Entity)rocket, search);
        Vec3d entityHitPosition = null;
        Entity entityHitEntity = null;
        for (Entity candidate : candidates) {
            AxisAlignedBB bounds;
            RayTraceResult entityHit;
            if (candidate.field_70128_L || candidate.field_70145_X || !candidate.func_70067_L() || shooter != null && !leftOwner && FFDFireworkHooks.sharesVehicle(shooter, candidate) || (entityHit = (bounds = candidate.func_174813_aQ().func_186662_g((double)(margin + candidate.func_70111_Y()))).func_72327_a(start, traceEnd)) == null || !(start.func_72436_e(entityHit.field_72307_f) < nearestDistance)) continue;
            nearestDistance = start.func_72436_e(entityHit.field_72307_f);
            entityHitPosition = entityHit.field_72307_f;
            entityHitEntity = candidate;
        }
        if (entityHitPosition != null && entityHitEntity != null) {
            RayTraceResult entityHit = new RayTraceResult(entityHitEntity, entityHitPosition);
            if (MinecraftForge.EVENT_BUS.post((Event)new ProjectileImpactEvent((Entity)rocket, entityHit))) {
                return 0;
            }
            FFDFireworkHooks.storeHit(rocket, entityHitPosition);
            return 2;
        }
        if (blockHit == null || blockHit.field_72313_a != RayTraceResult.Type.BLOCK) {
            return 0;
        }
        ProjectileImpactEvent event = new ProjectileImpactEvent((Entity)rocket, blockHit);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            return 0;
        }
        FFDFireworkHooks.storeHit(rocket, blockHit.field_72307_f);
        return FFDFireworkHooks.hasExplosion(rocket) ? 2 : 1;
    }

    private static void storeHit(EntityFireworkRocket rocket, Vec3d hit) {
        NBTTagCompound data = rocket.getEntityData();
        data.func_74780_a("ffdFireworkHitX", hit.field_72450_a);
        data.func_74780_a("ffdFireworkHitY", hit.field_72448_b);
        data.func_74780_a("ffdFireworkHitZ", hit.field_72449_c);
    }

    private static boolean hasLeftOwner(EntityFireworkRocket rocket, Entity shooter, AxisAlignedBB search) {
        NBTTagCompound data = rocket.getEntityData();
        if (data.func_74767_n(LEFT_OWNER) || shooter == null) {
            data.func_74757_a(LEFT_OWNER, true);
            return true;
        }
        for (Entity candidate : rocket.field_70170_p.func_72839_b((Entity)rocket, search)) {
            if (!FFDFireworkHooks.sharesVehicle(shooter, candidate)) continue;
            return false;
        }
        data.func_74757_a(LEFT_OWNER, true);
        return true;
    }

    private static boolean sharesVehicle(Entity first, Entity second) {
        return FFDFireworkHooks.rootVehicle(first) == FFDFireworkHooks.rootVehicle(second);
    }

    private static Entity rootVehicle(Entity entity) {
        while (entity.func_184218_aH() && entity.func_184187_bx() != null) {
            entity = entity.func_184187_bx();
        }
        return entity;
    }

    private static boolean hasExplosion(EntityFireworkRocket rocket) {
        List entries = rocket.func_184212_Q().func_187231_c();
        if (entries == null) {
            return false;
        }
        for (EntityDataManager.DataEntry entry : entries) {
            NBTTagCompound fireworks;
            Object value = entry.func_187206_b();
            if (!(value instanceof ItemStack) || (fireworks = ((ItemStack)value).func_179543_a("Fireworks")) == null || fireworks.func_150295_c("Explosions", 10).func_74745_c() <= 0) continue;
            return true;
        }
        return false;
    }

    private static void invokeExplosionDamage(EntityFireworkRocket rocket) {
        try {
            if (explosionDamageMethod == null) {
                for (Method method : EntityFireworkRocket.class.getDeclaredMethods()) {
                    if (!Modifier.isPrivate(method.getModifiers()) || method.getReturnType() != Void.TYPE || method.getParameterTypes().length != 0 || !"dealExplosionDamage".equals(method.getName()) && !"func_191510_k".equals(method.getName())) continue;
                    method.setAccessible(true);
                    explosionDamageMethod = method;
                    break;
                }
            }
            if (explosionDamageMethod == null) {
                throw new NoSuchMethodException("EntityFireworkRocket.dealExplosionDamage");
            }
            explosionDamageMethod.invoke((Object)rocket, new Object[0]);
        }
        catch (ReflectiveOperationException exception) {
            throw new IllegalStateException("Could not detonate a firework rocket", exception);
        }
    }

    public static void write(EntityFireworkRocket rocket, NBTTagCompound tag) {
        tag.func_74757_a("ShotAtAngle", FFDFireworkHooks.isShotAtAngle(rocket));
    }

    public static void read(EntityFireworkRocket rocket, NBTTagCompound tag) {
        FFDFireworkHooks.setShotAtAngle(rocket, tag.func_74767_n("ShotAtAngle"));
    }
}

