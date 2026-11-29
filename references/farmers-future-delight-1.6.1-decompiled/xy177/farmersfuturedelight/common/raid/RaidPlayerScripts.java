/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  crafttweaker.annotations.ZenRegister
 *  crafttweaker.api.minecraft.CraftTweakerMC
 *  crafttweaker.api.player.IPlayer
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  stanhebben.zenscript.annotations.Optional
 *  stanhebben.zenscript.annotations.ZenExpansion
 *  stanhebben.zenscript.annotations.ZenMethod
 */
package xy177.farmersfuturedelight.common.raid;

import crafttweaker.annotations.ZenRegister;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.player.IPlayer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import stanhebben.zenscript.annotations.Optional;
import stanhebben.zenscript.annotations.ZenExpansion;
import stanhebben.zenscript.annotations.ZenMethod;
import xy177.farmersfuturedelight.common.raid.IRaidScriptHandler;
import xy177.farmersfuturedelight.common.raid.RaidEventScripts;
import xy177.farmersfuturedelight.common.raid.RaidScriptRuntime;

@ZenRegister
@ZenExpansion(value="crafttweaker.player.IPlayer")
public final class RaidPlayerScripts {
    private RaidPlayerScripts() {
    }

    private static EntityPlayerMP player(IPlayer input) {
        EntityPlayer player = CraftTweakerMC.getPlayer((IPlayer)input);
        return player instanceof EntityPlayerMP ? (EntityPlayerMP)player : null;
    }

    @ZenMethod
    public static boolean startRaid(IPlayer input, String id) {
        EntityPlayerMP player = RaidPlayerScripts.player(input);
        return player != null && RaidScriptRuntime.start(player, id);
    }

    @ZenMethod
    public static boolean isInRaid(IPlayer input, @Optional String id) {
        EntityPlayerMP player = RaidPlayerScripts.player(input);
        return player != null && RaidScriptRuntime.inRaid(player, id);
    }

    @ZenMethod
    public static boolean isInRaidWave(IPlayer input, String id, int number) {
        return RaidPlayerScripts.isInRaidWave(input, id, number, number);
    }

    @ZenMethod
    public static boolean isInRaidWave(IPlayer input, String id, int minimum, int maximum) {
        EntityPlayerMP player = RaidPlayerScripts.player(input);
        return player != null && RaidScriptRuntime.inWave(player, id, minimum, maximum);
    }

    @ZenMethod
    public static int getRaidWave(IPlayer input, @Optional String id) {
        EntityPlayerMP player = RaidPlayerScripts.player(input);
        return player == null ? 0 : RaidScriptRuntime.wave(player, id);
    }

    @ZenMethod
    public static String[] getRaids(IPlayer input) {
        EntityPlayerMP player = RaidPlayerScripts.player(input);
        return player == null ? new String[]{} : RaidScriptRuntime.events(player, null).toArray(new String[0]);
    }

    @ZenMethod
    public static void endRaidWave(IPlayer input, String id, boolean clear) {
        RaidPlayerScripts.endRaidWave(input, id, clear ? "delete" : "keep");
    }

    @ZenMethod
    public static void endRaidWave(IPlayer input, boolean clear) {
        RaidPlayerScripts.endRaidWave(input, null, clear);
    }

    @ZenMethod
    public static void endRaidWave(IPlayer input, String remaining) {
        RaidPlayerScripts.endRaidWave(input, null, remaining);
    }

    @ZenMethod
    public static void endRaidWave(IPlayer input, String id, String remaining) {
        EntityPlayerMP player = RaidPlayerScripts.player(input);
        if (player != null) {
            RaidScriptRuntime.endWave(player, id, remaining);
        }
    }

    @ZenMethod
    public static void endRaid(IPlayer input, String id, boolean clear, boolean victory) {
        RaidPlayerScripts.endRaid(input, id, clear, victory ? "victory" : "defeat");
    }

    @ZenMethod
    public static void endRaid(IPlayer input, boolean clear, boolean victory) {
        RaidPlayerScripts.endRaid(input, null, clear, victory);
    }

    @ZenMethod
    public static void endRaid(IPlayer input, boolean clear, @Optional String result) {
        RaidPlayerScripts.endRaid(input, null, clear, result);
    }

    @ZenMethod
    public static void endRaid(IPlayer input, String id, boolean clear, @Optional String result) {
        EntityPlayerMP player = RaidPlayerScripts.player(input);
        if (player != null) {
            RaidScriptRuntime.endRaid(player, id, clear, result);
        }
    }

    @ZenMethod
    public static long getRaidElapsedTicks(IPlayer input, @Optional String id, @Optional int number) {
        EntityPlayerMP player = RaidPlayerScripts.player(input);
        return player == null ? 0L : RaidScriptRuntime.elapsed(player, id, number);
    }

    @ZenMethod
    public static long getRaidElapsedTicks(IPlayer input, int number) {
        return RaidPlayerScripts.getRaidElapsedTicks(input, null, number);
    }

    @ZenMethod
    public static void onRaidEnter(IPlayer input, IRaidScriptHandler handler) {
        RaidPlayerScripts.onRaidEnter(input, null, handler);
    }

    @ZenMethod
    public static void onRaidEnter(IPlayer input, String id, IRaidScriptHandler handler) {
        EntityPlayerMP player = RaidPlayerScripts.player(input);
        if (player != null) {
            RaidEventScripts.subscribe(player.func_110124_au(), id, 0, "enter", null, handler);
        }
    }

    @ZenMethod
    public static void onRaidResult(IPlayer input, String result, IRaidScriptHandler handler) {
        RaidPlayerScripts.onRaidResult(input, null, result, handler);
    }

    @ZenMethod
    public static void onRaidResult(IPlayer input, String id, String result, IRaidScriptHandler handler) {
        EntityPlayerMP player = RaidPlayerScripts.player(input);
        if (player != null) {
            RaidEventScripts.subscribe(player.func_110124_au(), id, 0, "result", RaidEventScripts.outcome(result), handler);
        }
    }

    @ZenMethod
    public static void onRaidWave(IPlayer input, int wave, String phase, IRaidScriptHandler handler) {
        RaidPlayerScripts.onRaidWave(input, null, wave, phase, handler);
    }

    @ZenMethod
    public static void onRaidWave(IPlayer input, String id, int wave, String phase, IRaidScriptHandler handler) {
        EntityPlayerMP player = RaidPlayerScripts.player(input);
        if (player != null) {
            RaidEventScripts.subscribe(player.func_110124_au(), id, wave, "start".equals(phase) ? "wave_start" : ("over".equals(phase) ? "wave_end" : phase), null, handler);
        }
    }
}

