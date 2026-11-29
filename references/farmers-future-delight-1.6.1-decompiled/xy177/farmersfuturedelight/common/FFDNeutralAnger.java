/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.monster.EntityEnderman
 *  net.minecraft.entity.monster.EntityIronGolem
 *  net.minecraft.entity.monster.EntityPigZombie
 *  net.minecraft.entity.monster.EntityPolarBear
 *  net.minecraft.entity.passive.EntityWolf
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.world.EnumDifficulty
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.event.entity.living.LivingDeathEvent
 *  net.minecraftforge.event.entity.living.LivingEvent$LivingUpdateEvent
 *  net.minecraftforge.event.entity.living.LivingHurtEvent
 *  net.minecraftforge.event.entity.living.LivingSetAttackTargetEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.ReflectionHelper
 */
package xy177.farmersfuturedelight.common;

import java.lang.reflect.Field;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntityPolarBear;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.living.LivingSetAttackTargetEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import xy177.farmersfuturedelight.common.FFDPiglinEvents;
import xy177.farmersfuturedelight.common.FFDPortingGameRules;
import xy177.farmersfuturedelight.common.entity.EntityBee;
import xy177.farmersfuturedelight.common.entity.EntityPiglin;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDNeutralAnger {
    private static final String DATA = "FFDNeutralAnger";
    private static final Field PIG_TIME = ReflectionHelper.findField(EntityPigZombie.class, (String)"angerLevel", (String)"field_70837_d");
    private static final Field PIG_TARGET = ReflectionHelper.findField(EntityPigZombie.class, (String)"angerTargetUUID", (String)"field_175459_bn");
    private static final ThreadLocal<Boolean> UPDATING = ThreadLocal.withInitial(() -> false);

    private FFDNeutralAnger() {
    }

    private static boolean supported(EntityLivingBase entity) {
        return entity instanceof EntityPigZombie && FFDPiglinEvents.modernZombified() || entity instanceof EntityEnderman || entity instanceof EntityPolarBear || entity instanceof EntityIronGolem || entity instanceof EntityBee || entity instanceof EntityWolf && !((EntityWolf)entity).func_70909_n();
    }

    private static NBTTagCompound data(EntityLiving entity) {
        NBTTagCompound root = entity.getEntityData();
        if (!root.func_150297_b(DATA, 10)) {
            root.func_74782_a(DATA, (NBTBase)new NBTTagCompound());
        }
        return root.func_74775_l(DATA);
    }

    public static int remaining(EntityLiving entity) {
        try {
            if (entity instanceof EntityPigZombie) {
                return PIG_TIME.getInt(entity);
            }
            if (entity instanceof EntityBee) {
                return ((EntityBee)entity).getAnger();
            }
            return FFDNeutralAnger.data(entity).func_74762_e("Time");
        }
        catch (IllegalAccessException exception) {
            throw new IllegalStateException(exception);
        }
    }

    public static UUID target(EntityLiving entity) {
        try {
            if (entity instanceof EntityPigZombie) {
                return (UUID)PIG_TARGET.get(entity);
            }
            if (entity instanceof EntityBee) {
                return ((EntityBee)entity).getAngerTarget();
            }
            return FFDNeutralAnger.data(entity).func_186855_b("Target") ? FFDNeutralAnger.data(entity).func_186857_a("Target") : null;
        }
        catch (IllegalAccessException exception) {
            throw new IllegalStateException(exception);
        }
    }

    private static void state(EntityLiving entity, int time, UUID target) {
        time = Math.max(0, time);
        try {
            if (entity instanceof EntityPigZombie) {
                PIG_TIME.setInt(entity, time);
                PIG_TARGET.set(entity, target);
            } else if (entity instanceof EntityBee) {
                ((EntityBee)entity).setAnger(time);
                ((EntityBee)entity).setAngerTarget(target);
            } else {
                NBTTagCompound data = FFDNeutralAnger.data(entity);
                data.func_74768_a("Time", time);
                if (target == null) {
                    data.func_82580_o("Target");
                } else {
                    data.func_186854_a("Target", target);
                }
                if (entity instanceof EntityWolf) {
                    ((EntityWolf)entity).func_70916_h(time > 0);
                }
            }
        }
        catch (IllegalAccessException exception) {
            throw new IllegalStateException(exception);
        }
    }

    private static boolean rule(EntityLiving entity, String name) {
        FFDPortingGameRules.ensure(entity.field_70170_p.func_82736_K());
        return entity.field_70170_p.func_82736_K().func_82766_b(name);
    }

    public static boolean universal(EntityLiving entity) {
        return FFDNeutralAnger.remaining(entity) > 0 && FFDNeutralAnger.target(entity) == null && FFDNeutralAnger.data(entity).func_74767_n("Universal") && FFDNeutralAnger.rule(entity, "minecraft:universal_anger");
    }

    private static boolean validPlayer(EntityLiving entity, EntityPlayer player) {
        return player.func_70089_S() && !player.func_175149_v() && !player.field_71075_bZ.field_75098_d && entity.field_70170_p.func_175659_aa() != EnumDifficulty.PEACEFUL && (!(entity instanceof EntityIronGolem) || !((EntityIronGolem)entity).func_70850_q());
    }

    private static void attackTarget(EntityLiving entity, EntityLivingBase target) {
        boolean previous = UPDATING.get();
        UPDATING.set(true);
        try {
            entity.func_70604_c(null);
            entity.func_70624_b(target);
        }
        finally {
            UPDATING.set(previous);
        }
    }

    public static void stop(EntityLiving entity) {
        FFDNeutralAnger.attackTarget(entity, null);
        FFDNeutralAnger.state(entity, 0, null);
        entity.getEntityData().func_82580_o(DATA);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void attacked(LivingHurtEvent event) {
        EntityLivingBase victim = event.getEntityLiving();
        if (victim.field_70170_p.field_72995_K || !(victim instanceof EntityLiving) || !FFDNeutralAnger.supported(victim) || !(event.getSource().func_76346_g() instanceof EntityPlayer)) {
            return;
        }
        EntityLiving entity = (EntityLiving)victim;
        EntityPlayer player = (EntityPlayer)event.getSource().func_76346_g();
        if (!FFDNeutralAnger.validPlayer(entity, player) || !FFDNeutralAnger.rule(entity, "minecraft:universal_anger")) {
            return;
        }
        FFDNeutralAnger.makeUniversal(entity);
        if (entity instanceof EntityEnderman) {
            return;
        }
        double range = entity.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111126_e();
        for (EntityLiving ally : entity.field_70170_p.func_72872_a(EntityLiving.class, entity.func_174813_aQ().func_72314_b(range, 10.0, range))) {
            if (ally == entity || ally.getClass() != entity.getClass() || !FFDNeutralAnger.supported((EntityLivingBase)ally) || !FFDNeutralAnger.validPlayer(ally, player)) continue;
            FFDNeutralAnger.makeUniversal(ally);
        }
    }

    private static void makeUniversal(EntityLiving entity) {
        FFDNeutralAnger.attackTarget(entity, null);
        FFDNeutralAnger.data(entity).func_74757_a("Universal", true);
        FFDNeutralAnger.state(entity, 400 + entity.func_70681_au().nextInt(400), null);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void targeting(LivingSetAttackTargetEvent event) {
        EntityLivingBase living = event.getEntityLiving();
        if (UPDATING.get().booleanValue() || living.field_70170_p.field_72995_K || !(living instanceof EntityLiving) || !FFDNeutralAnger.supported(living) || event.getTarget() == null) {
            return;
        }
        EntityLiving entity = (EntityLiving)living;
        EntityLivingBase candidate = event.getTarget();
        if (!(candidate instanceof EntityPlayer)) {
            return;
        }
        if (candidate instanceof EntityPlayer && !FFDNeutralAnger.validPlayer(entity, (EntityPlayer)candidate)) {
            FFDNeutralAnger.stop(entity);
            return;
        }
        UUID previous = FFDNeutralAnger.target(entity);
        if (FFDNeutralAnger.remaining(entity) > 0 && previous != null && !previous.equals(candidate.func_110124_au()) && entity.func_70643_av() != candidate) {
            FFDNeutralAnger.attackTarget(entity, null);
            return;
        }
        boolean universal = candidate instanceof EntityPlayer && FFDNeutralAnger.rule(entity, "minecraft:universal_anger");
        UUID chosen = universal ? null : candidate.func_110124_au();
        int time = FFDNeutralAnger.remaining(entity);
        if (time <= 0 || !universal && !candidate.func_110124_au().equals(previous)) {
            time = 400 + entity.func_70681_au().nextInt(400);
        }
        FFDNeutralAnger.state(entity, time, chosen);
        FFDNeutralAnger.data(entity).func_74757_a("Universal", universal);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void tick(LivingEvent.LivingUpdateEvent event) {
        boolean nativeTimer;
        Entity remembered;
        EntityLivingBase living = event.getEntityLiving();
        if (living.field_70170_p.field_72995_K || !(living instanceof EntityLiving) || !FFDNeutralAnger.supported(living)) {
            return;
        }
        EntityLiving entity = (EntityLiving)living;
        if (entity.func_175446_cd()) {
            return;
        }
        if (FFDNeutralAnger.rule(entity, "minecraft:universal_anger") && entity.func_70643_av() instanceof EntityPlayer && FFDNeutralAnger.target(entity) != null) {
            FFDNeutralAnger.makeUniversal(entity);
        }
        int time = FFDNeutralAnger.remaining(entity);
        UUID angryAt = FFDNeutralAnger.target(entity);
        EntityLivingBase current = entity.func_70638_az();
        if (current != null && (!current.func_70089_S() || current instanceof EntityPlayer && !FFDNeutralAnger.validPlayer(entity, (EntityPlayer)current))) {
            boolean universalTarget;
            boolean rememberedPlayer = current instanceof EntityPlayer && angryAt != null && angryAt.equals(current.func_110124_au());
            boolean bl = universalTarget = FFDNeutralAnger.data(entity).func_74767_n("Universal") && angryAt == null;
            if (!current.func_70089_S() && (rememberedPlayer || universalTarget) && !FFDNeutralAnger.rule(entity, "minecraft:forgive_dead_players")) {
                FFDNeutralAnger.attackTarget(entity, null);
            } else if (universalTarget && !current.func_70089_S()) {
                FFDNeutralAnger.attackTarget(entity, null);
            } else {
                FFDNeutralAnger.stop(entity);
            }
            current = null;
        }
        if (time <= 0) {
            if (angryAt != null || FFDNeutralAnger.data(entity).func_74767_n("Universal")) {
                FFDNeutralAnger.stop(entity);
            }
            return;
        }
        if (angryAt != null && entity.field_70170_p instanceof WorldServer && (remembered = ((WorldServer)entity.field_70170_p).func_175733_a(angryAt)) instanceof EntityPlayer && ((EntityPlayer)remembered).func_70089_S() && !FFDNeutralAnger.validPlayer(entity, (EntityPlayer)remembered)) {
            FFDNeutralAnger.stop(entity);
            return;
        }
        boolean bl = nativeTimer = entity instanceof EntityPigZombie || entity instanceof EntityBee;
        if (!nativeTimer) {
            FFDNeutralAnger.state(entity, time - 1, angryAt);
        }
        if (FFDNeutralAnger.remaining(entity) == 0) {
            FFDNeutralAnger.stop(entity);
            return;
        }
        if (FFDNeutralAnger.data(entity).func_74767_n("Universal")) {
            if (FFDNeutralAnger.rule(entity, "minecraft:universal_anger")) {
                FFDNeutralAnger.state(entity, FFDNeutralAnger.remaining(entity), null);
            } else if (current != null) {
                entity.getEntityData().func_82580_o(DATA);
                FFDNeutralAnger.state(entity, FFDNeutralAnger.remaining(entity), current.func_110124_au());
            } else {
                FFDNeutralAnger.stop(entity);
                return;
            }
        }
        if (current == null && entity.field_70173_aa % 20 == 0) {
            EntityPlayer nearest = null;
            double range = entity.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111126_e();
            for (EntityPlayer player : entity.field_70170_p.field_73010_i) {
                if (!FFDNeutralAnger.validPlayer(entity, player) || entity.func_70068_e((Entity)player) > range * range || !entity.func_70635_at().func_75522_a((Entity)player) || !FFDNeutralAnger.universal(entity) && !player.func_110124_au().equals(FFDNeutralAnger.target(entity)) || nearest != null && !(entity.func_70068_e((Entity)player) < entity.func_70068_e((Entity)nearest))) continue;
                nearest = player;
            }
            if (nearest != null) {
                FFDNeutralAnger.attackTarget(entity, nearest);
            }
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void died(LivingDeathEvent event) {
        if (!(event.getEntityLiving() instanceof EntityPlayer) || event.getEntityLiving().field_70170_p.field_72995_K) {
            return;
        }
        EntityPlayer player = (EntityPlayer)event.getEntityLiving();
        FFDPortingGameRules.ensure(player.field_70170_p.func_82736_K());
        if (!player.field_70170_p.func_82736_K().func_82766_b("minecraft:forgive_dead_players")) {
            return;
        }
        for (Entity raw : player.field_70170_p.field_72996_f) {
            if (!(raw instanceof EntityLiving)) continue;
            EntityLiving entity = (EntityLiving)raw;
            if (FFDNeutralAnger.supported((EntityLivingBase)entity) && player.func_110124_au().equals(FFDNeutralAnger.target(entity))) {
                FFDNeutralAnger.stop(entity);
            }
            if (!(entity instanceof EntityPiglin)) continue;
            ((EntityPiglin)entity).forgivePlayer(player);
        }
    }
}

