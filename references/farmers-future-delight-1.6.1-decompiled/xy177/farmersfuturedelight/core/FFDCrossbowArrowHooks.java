/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityList
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.entity.projectile.EntityArrow
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.nbt.NBTTagString
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.network.datasync.DataSerializer
 *  net.minecraft.network.datasync.DataSerializers
 *  net.minecraft.network.datasync.EntityDataManager
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.world.WorldServer
 */
package xy177.farmersfuturedelight.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.SoundEvents;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.WorldServer;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.entity.EntityPhantom;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class FFDCrossbowArrowHooks {
    private static final String TAG = "FFDCrossbow";
    private static final DataParameter<Byte> CROSSBOW = EntityDataManager.func_187226_a(EntityArrow.class, (DataSerializer)DataSerializers.field_187191_a);
    private static final Map<EntityArrow, Shot> SHOTS = Collections.synchronizedMap(new WeakHashMap());

    private FFDCrossbowArrowHooks() {
    }

    public static void initialize() {
    }

    public static void register(EntityArrow arrow) {
        arrow.func_184212_Q().func_187214_a(CROSSBOW, (Object)0);
    }

    public static void configure(EntityArrow arrow, int piercing) {
        arrow.func_184212_Q().func_187227_b(CROSSBOW, (Object)((byte)(Math.max(0, Math.min(4, piercing)) + 1)));
        Shot shot = new Shot();
        shot.shooter = arrow.field_70250_c == null ? null : arrow.field_70250_c.func_110124_au();
        SHOTS.put(arrow, shot);
    }

    public static boolean isCrossbow(EntityArrow arrow) {
        return (Byte)arrow.func_184212_Q().func_187225_a(CROSSBOW) != 0;
    }

    public static int piercing(EntityArrow arrow) {
        return Math.max(0, (Byte)arrow.func_184212_Q().func_187225_a(CROSSBOW) - 1);
    }

    public static EnumParticleTypes spectralParticle(EntityArrow arrow, EnumParticleTypes original) {
        return FFDCrossbowArrowHooks.isCrossbow(arrow) ? EnumParticleTypes.SPELL : original;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static Shot shot(EntityArrow arrow) {
        Map<EntityArrow, Shot> map = SHOTS;
        synchronized (map) {
            return SHOTS.computeIfAbsent(arrow, ignored -> new Shot());
        }
    }

    public static List<Entity> filterTargets(List<Entity> targets, EntityArrow arrow) {
        if (FFDCrossbowArrowHooks.piercing(arrow) == 0) {
            return targets;
        }
        Shot shot = FFDCrossbowArrowHooks.shot(arrow);
        if (shot.pierced.isEmpty()) {
            return targets;
        }
        ArrayList<Entity> remaining = new ArrayList<Entity>(targets);
        remaining.removeIf(entity -> shot.pierced.contains(entity.func_110124_au()));
        return remaining;
    }

    public static boolean beginHit(EntityArrow arrow, RayTraceResult hit) {
        if (!FFDCrossbowArrowHooks.isCrossbow(arrow)) {
            return true;
        }
        Shot shot = FFDCrossbowArrowHooks.shot(arrow);
        if (hit.field_72308_g == null) {
            shot.pierced.clear();
            return true;
        }
        if (FFDCrossbowArrowHooks.piercing(arrow) > 0) {
            if (shot.pierced.contains(hit.field_72308_g.func_110124_au())) {
                return false;
            }
            if (shot.pierced.size() >= FFDCrossbowArrowHooks.piercing(arrow) + 1) {
                arrow.func_70106_y();
                return false;
            }
            shot.pierced.add(hit.field_72308_g.func_110124_au());
        }
        shot.targetWasAlive = hit.field_72308_g.func_70089_S();
        return true;
    }

    public static void discardAfterHit(EntityArrow arrow) {
        if (FFDCrossbowArrowHooks.piercing(arrow) == 0) {
            arrow.func_70106_y();
        }
    }

    public static void finishHit(EntityArrow arrow, RayTraceResult hit) {
        if (!FFDCrossbowArrowHooks.isCrossbow(arrow) || arrow.field_70170_p.field_72995_K || hit.field_72308_g == null || !(arrow.field_70250_c instanceof EntityPlayerMP)) {
            return;
        }
        Shot shot = FFDCrossbowArrowHooks.shot(arrow);
        Entity target = hit.field_72308_g;
        if (!shot.targetWasAlive || target.func_70089_S() || !shot.killed.add(target.func_110124_au())) {
            return;
        }
        ResourceLocation type = EntityList.func_191301_a((Entity)target);
        if (type != null) {
            shot.killedTypes.add(type);
        }
        if (target instanceof EntityPhantom) {
            shot.killedPhantoms++;
        }
        EntityPlayerMP player = (EntityPlayerMP)arrow.field_70250_c;
        if (shot.killedPhantoms >= 2) {
            FFDAdvancements.TWO_BIRDS_ONE_ARROW.trigger(player);
        }
        if (shot.killedTypes.size() >= 5) {
            FFDAdvancements.ARBALISTIC.trigger(player);
        }
    }

    public static void playHitSound(EntityArrow arrow, SoundEvent sound, float volume, float pitch) {
        arrow.func_184185_a(FFDCrossbowArrowHooks.isCrossbow(arrow) && sound == SoundEvents.field_187731_t ? FFDSounds.CROSSBOW_HIT : sound, volume, pitch);
    }

    public static void tick(EntityArrow arrow) {
        if (!FFDCrossbowArrowHooks.isCrossbow(arrow) || arrow.field_70170_p.field_72995_K || arrow.field_70250_c != null || !(arrow.field_70170_p instanceof WorldServer)) {
            return;
        }
        Shot shot = FFDCrossbowArrowHooks.shot(arrow);
        if (shot.shooter != null) {
            arrow.field_70250_c = ((WorldServer)arrow.field_70170_p).func_175733_a(shot.shooter);
        }
    }

    public static void write(EntityArrow arrow, NBTTagCompound compound) {
        if (!FFDCrossbowArrowHooks.isCrossbow(arrow)) {
            return;
        }
        Shot shot = FFDCrossbowArrowHooks.shot(arrow);
        NBTTagCompound data = new NBTTagCompound();
        data.func_74768_a("Piercing", FFDCrossbowArrowHooks.piercing(arrow));
        if (shot.shooter != null) {
            data.func_186854_a("Shooter", shot.shooter);
        }
        data.func_74782_a("Pierced", (NBTBase)FFDCrossbowArrowHooks.strings(shot.pierced));
        data.func_74782_a("Killed", (NBTBase)FFDCrossbowArrowHooks.strings(shot.killed));
        data.func_74782_a("KilledTypes", (NBTBase)FFDCrossbowArrowHooks.strings(shot.killedTypes));
        data.func_74768_a("KilledPhantoms", shot.killedPhantoms);
        compound.func_74782_a(TAG, (NBTBase)data);
    }

    public static void read(EntityArrow arrow, NBTTagCompound compound) {
        SHOTS.remove(arrow);
        if (!compound.func_150297_b(TAG, 10)) {
            arrow.func_184212_Q().func_187227_b(CROSSBOW, (Object)0);
            return;
        }
        NBTTagCompound data = compound.func_74775_l(TAG);
        FFDCrossbowArrowHooks.configure(arrow, data.func_74762_e("Piercing"));
        Shot shot = FFDCrossbowArrowHooks.shot(arrow);
        if (data.func_186855_b("Shooter")) {
            shot.shooter = data.func_186857_a("Shooter");
        }
        FFDCrossbowArrowHooks.readUuids(data.func_150295_c("Pierced", 8), shot.pierced);
        FFDCrossbowArrowHooks.readUuids(data.func_150295_c("Killed", 8), shot.killed);
        NBTTagList types = data.func_150295_c("KilledTypes", 8);
        for (int index = 0; index < types.func_74745_c() && index < 5; ++index) {
            shot.killedTypes.add(new ResourceLocation(types.func_150307_f(index)));
        }
        shot.killedPhantoms = Math.max(0, Math.min(5, data.func_74762_e("KilledPhantoms")));
    }

    private static NBTTagList strings(Iterable<?> values) {
        NBTTagList list = new NBTTagList();
        for (Object value : values) {
            list.func_74742_a((NBTBase)new NBTTagString(value.toString()));
        }
        return list;
    }

    private static void readUuids(NBTTagList list, Set<UUID> values) {
        for (int index = 0; index < list.func_74745_c() && index < 5; ++index) {
            try {
                values.add(UUID.fromString(list.func_150307_f(index)));
                continue;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                // empty catch block
            }
        }
    }

    private static final class Shot {
        private final Set<UUID> pierced = new HashSet<UUID>();
        private final Set<UUID> killed = new HashSet<UUID>();
        private final Set<ResourceLocation> killedTypes = new HashSet<ResourceLocation>();
        private UUID shooter;
        private int killedPhantoms;
        private boolean targetWasAlive;

        private Shot() {
        }
    }
}

