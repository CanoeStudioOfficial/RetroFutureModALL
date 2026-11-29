/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.util.text.TextFormatting
 */
package xy177.farmersfuturedelight.common.raid;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import xy177.farmersfuturedelight.api.raid.RaidEventCallbacks;
import xy177.farmersfuturedelight.api.raid.RaidEventDefinition;
import xy177.farmersfuturedelight.api.raid.RaidEventRegistry;
import xy177.farmersfuturedelight.common.raid.FFDRaidManager;
import xy177.farmersfuturedelight.common.raid.RaidDefaults;
import xy177.farmersfuturedelight.common.raid.RaidInstance;
import xy177.farmersfuturedelight.common.raid.RaidScriptEvents;

public final class RaidScriptRuntime {
    private static final Map<EntityPlayerMP, Map<String, Long>> ERRORS = new WeakHashMap<EntityPlayerMP, Map<String, Long>>();

    private RaidScriptRuntime() {
    }

    public static void error(EntityPlayerMP player, String message) {
        long now;
        Map messages = ERRORS.computeIfAbsent(player, key -> new HashMap());
        Long previous = messages.put(message, now = player.func_71121_q().func_82737_E());
        if (previous == null || now - previous >= 100L) {
            TextComponentString text = new TextComponentString("[FFD] " + message);
            text.func_150256_b().func_150238_a(TextFormatting.RED);
            player.func_145747_a((ITextComponent)text);
        }
    }

    private static ResourceLocation identifier(@Nullable String id) {
        return id == null || id.isEmpty() ? null : RaidEventDefinition.identifier(id);
    }

    public static List<String> events(EntityPlayerMP player, @Nullable String id) {
        ArrayList<String> result = new ArrayList<String>();
        try {
            for (RaidInstance instance : FFDRaidManager.forPlayer(player, RaidScriptRuntime.identifier(id))) {
                result.add(instance.definition.getId().toString());
            }
        }
        catch (IllegalArgumentException exception) {
            RaidScriptRuntime.error(player, exception.getMessage());
        }
        return result;
    }

    private static List<RaidInstance> instances(EntityPlayerMP player, @Nullable String id) {
        try {
            return FFDRaidManager.forPlayer(player, RaidScriptRuntime.identifier(id));
        }
        catch (IllegalArgumentException exception) {
            RaidScriptRuntime.error(player, exception.getMessage());
            return Collections.emptyList();
        }
    }

    public static boolean start(EntityPlayerMP player, String id) {
        try {
            ResourceLocation key = RaidEventDefinition.identifier(id);
            RaidEventDefinition definition = RaidEventRegistry.get(key);
            if (definition == null) {
                RaidScriptRuntime.error(player, "Unknown raid event " + id);
                return false;
            }
            if (RaidScriptEvents.isDispatching()) {
                RaidScriptEvents.defer(player.func_71121_q(), () -> RaidScriptRuntime.start(player, id));
                return true;
            }
            return FFDRaidManager.trigger(player.func_71121_q(), key, definition.getTrigger().getType(), player.func_180425_c(), player.func_110124_au(), Math.max(definition.getTrigger().getMinOmenLevel(), key.equals((Object)RaidDefaults.ID) ? 1 : 0)) != null;
        }
        catch (IllegalArgumentException exception) {
            RaidScriptRuntime.error(player, exception.getMessage());
            return false;
        }
    }

    public static boolean inRaid(EntityPlayerMP player, @Nullable String id) {
        return !RaidScriptRuntime.instances(player, id).isEmpty();
    }

    public static int wave(EntityPlayerMP player, @Nullable String id) {
        List<RaidInstance> instances = RaidScriptRuntime.instances(player, id);
        return instances.isEmpty() ? 0 : instances.get(0).displayedWave();
    }

    public static boolean inWave(EntityPlayerMP player, String id, int minimum, int maximum) {
        if (minimum <= 0 || maximum < minimum) {
            RaidScriptRuntime.error(player, "Invalid raid wave range " + minimum + ".." + maximum);
            return false;
        }
        if (!RaidScriptRuntime.validateWave(player, id, minimum) || !RaidScriptRuntime.validateWave(player, id, maximum)) {
            return false;
        }
        for (RaidInstance instance : RaidScriptRuntime.instances(player, id)) {
            int wave = instance.displayedWave();
            if (!instance.inWave() || wave < minimum || wave > maximum) continue;
            return true;
        }
        return false;
    }

    public static boolean validateWave(EntityPlayerMP player, String id, int number) {
        try {
            RaidEventDefinition definition = RaidEventRegistry.get(RaidEventDefinition.identifier(id));
            if (definition != null) {
                boolean found;
                boolean bl = definition.getScriptRules() == null ? number > 0 && number <= definition.getWaves(player.field_70170_p.func_175659_aa()).size() + definition.getBonusWaves(player.field_70170_p.func_175659_aa()).size() : (found = definition.getScriptRules().numbers(definition, player.field_70170_p.func_175659_aa(), 255).contains(number));
                if (found) {
                    return true;
                }
            }
            RaidScriptRuntime.error(player, "Undefined raid wave " + id + " / " + number);
        }
        catch (IllegalArgumentException exception) {
            RaidScriptRuntime.error(player, exception.getMessage());
        }
        return false;
    }

    public static long elapsed(EntityPlayerMP player, @Nullable String id, int number) {
        if (number < 0) {
            RaidScriptRuntime.error(player, "Invalid raid wave " + number);
            return 0L;
        }
        List<RaidInstance> instances = RaidScriptRuntime.instances(player, id);
        if (number > 0 && id != null && !id.isEmpty() && !RaidScriptRuntime.validateWave(player, id, number)) {
            return 0L;
        }
        if (instances.isEmpty()) {
            return 0L;
        }
        RaidInstance instance = instances.get(0);
        if (number > 0 && !instance.waveNumbers().contains(number)) {
            RaidScriptRuntime.error(player, "Undefined raid wave " + instance.definition.getId() + " / " + number);
            return 0L;
        }
        return instance.elapsed(number);
    }

    public static void endWave(EntityPlayerMP player, @Nullable String id, String remaining) {
        if (!("delete".equals(remaining) || "keep".equals(remaining) || "add".equals(remaining))) {
            RaidScriptRuntime.error(player, "Remaining mobs must be delete, keep or add");
            return;
        }
        ArrayList<RaidInstance> targets = new ArrayList<RaidInstance>(RaidScriptRuntime.instances(player, id));
        Runnable action = () -> {
            for (RaidInstance instance : targets) {
                instance.endWave(remaining);
            }
        };
        if (RaidScriptEvents.isDispatching()) {
            RaidScriptEvents.defer(player.func_71121_q(), action);
        } else {
            action.run();
        }
    }

    public static void endRaid(EntityPlayerMP player, @Nullable String id, boolean clear, @Nullable String result) {
        RaidEventCallbacks.Outcome outcome;
        if (result == null || result.equals("over")) {
            outcome = RaidEventCallbacks.Outcome.STOPPED;
        } else if (result.equals("victory")) {
            outcome = RaidEventCallbacks.Outcome.VICTORY;
        } else if (result.equals("defeat")) {
            outcome = RaidEventCallbacks.Outcome.DEFEAT;
        } else {
            RaidScriptRuntime.error(player, "Raid result must be victory, defeat or over");
            return;
        }
        ArrayList<RaidInstance> targets = new ArrayList<RaidInstance>(RaidScriptRuntime.instances(player, id));
        Runnable action = () -> {
            for (RaidInstance instance : targets) {
                if (!instance.isOngoing()) continue;
                instance.releaseMembers(clear);
                instance.finish(outcome);
            }
        };
        if (RaidScriptEvents.isDispatching()) {
            RaidScriptEvents.defer(player.func_71121_q(), action);
        } else {
            action.run();
        }
    }
}

