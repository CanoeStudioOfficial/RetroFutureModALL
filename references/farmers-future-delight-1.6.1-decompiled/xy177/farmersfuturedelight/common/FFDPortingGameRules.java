/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.util.DamageSource
 *  net.minecraft.world.GameRules
 *  net.minecraft.world.GameRules$ValueType
 *  net.minecraftforge.event.entity.living.LivingAttackEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.PlayerEvent$PlayerLoggedInEvent
 *  net.minecraftforge.fml.common.gameevent.PlayerEvent$PlayerLoggedOutEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$PlayerTickEvent
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.common;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.DamageSource;
import net.minecraft.world.GameRules;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import xy177.farmersfuturedelight.common.network.FFDNetwork;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDPortingGameRules {
    public static final String SPAWN_PHANTOMS = "minecraft:spawn_phantoms";
    public static final String SPAWN_WARDENS = "minecraft:spawn_wardens";
    public static final String IMMEDIATE_RESPAWN = "minecraft:immediate_respawn";
    public static final String DROWNING_DAMAGE = "minecraft:drowning_damage";
    public static final String FALL_DAMAGE = "minecraft:fall_damage";
    public static final String FIRE_DAMAGE = "minecraft:fire_damage";
    public static final String UNIVERSAL_ANGER = "minecraft:universal_anger";
    public static final String FORGIVE_DEAD_PLAYERS = "minecraft:forgive_dead_players";
    private static final Map<EntityPlayerMP, RuleSnapshot> LAST_SENT = new WeakHashMap<EntityPlayerMP, RuleSnapshot>();

    private FFDPortingGameRules() {
    }

    public static void ensure(GameRules rules) {
        FFDPortingGameRules.ensureBoolean(rules, SPAWN_PHANTOMS, true, "doInsomnia");
        FFDPortingGameRules.ensureBoolean(rules, SPAWN_WARDENS, true, "doWardenSpawning");
        FFDPortingGameRules.ensureBoolean(rules, IMMEDIATE_RESPAWN, false, "doImmediateRespawn");
        FFDPortingGameRules.ensureBoolean(rules, DROWNING_DAMAGE, true, "drowningDamage");
        FFDPortingGameRules.ensureBoolean(rules, FALL_DAMAGE, true, "fallDamage");
        FFDPortingGameRules.ensureBoolean(rules, FIRE_DAMAGE, true, "fireDamage");
        FFDPortingGameRules.ensureBoolean(rules, UNIVERSAL_ANGER, false, "universalAnger");
        FFDPortingGameRules.ensureBoolean(rules, FORGIVE_DEAD_PLAYERS, true, "forgiveDeadPlayers");
    }

    private static void ensureBoolean(GameRules rules, String name, boolean defaultValue, String legacyName) {
        if (rules.func_82765_e(name)) {
            return;
        }
        boolean value = rules.func_82765_e(legacyName) ? rules.func_82766_b(legacyName) : defaultValue;
        rules.func_180262_a(name, Boolean.toString(value), GameRules.ValueType.BOOLEAN_VALUE);
    }

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public static void onPlayerDamage(LivingAttackEvent event) {
        EntityLivingBase entity = event.getEntityLiving();
        if (entity.field_70170_p.field_72995_K || !(entity instanceof EntityPlayer)) {
            return;
        }
        GameRules rules = entity.field_70170_p.func_82736_K();
        FFDPortingGameRules.ensure(rules);
        DamageSource source = event.getSource();
        String type = source.func_76355_l();
        if ("drown".equals(type) && !rules.func_82766_b(DROWNING_DAMAGE) || "fall".equals(type) && !rules.func_82766_b(FALL_DAMAGE) || source.func_76347_k() && !rules.func_82766_b(FIRE_DAMAGE)) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        FFDPortingGameRules.syncImmediateRespawn(event.player, true);
    }

    @SubscribeEvent
    public static void onPlayerLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        if (event.player instanceof EntityPlayerMP) {
            LAST_SENT.remove(event.player);
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.side == Side.SERVER && event.phase == TickEvent.Phase.END && event.player instanceof EntityPlayerMP) {
            FFDPortingGameRules.syncImmediateRespawn(event.player, false);
        }
    }

    private static void syncImmediateRespawn(EntityPlayer player, boolean force) {
        if (!(player instanceof EntityPlayerMP) || player.field_70170_p.field_72995_K) {
            return;
        }
        EntityPlayerMP serverPlayer = (EntityPlayerMP)player;
        GameRules rules = serverPlayer.field_70170_p.func_82736_K();
        FFDPortingGameRules.ensure(rules);
        boolean enabled = rules.func_82766_b(IMMEDIATE_RESPAWN);
        RuleSnapshot previous = LAST_SENT.get(serverPlayer);
        if (!force && previous != null && previous.dimension == serverPlayer.field_71093_bK && previous.enabled == enabled) {
            return;
        }
        LAST_SENT.put(serverPlayer, new RuleSnapshot(serverPlayer.field_71093_bK, enabled));
        FFDNetwork.sendImmediateRespawnRule(serverPlayer, enabled);
    }

    private static final class RuleSnapshot {
        private final int dimension;
        private final boolean enabled;

        private RuleSnapshot(int dimension, boolean enabled) {
            this.dimension = dimension;
            this.enabled = enabled;
        }
    }
}

