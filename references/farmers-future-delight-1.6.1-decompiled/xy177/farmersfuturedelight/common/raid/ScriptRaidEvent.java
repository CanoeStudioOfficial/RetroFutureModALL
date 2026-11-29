/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  crafttweaker.annotations.ZenRegister
 *  crafttweaker.api.minecraft.CraftTweakerMC
 *  crafttweaker.api.player.IPlayer
 *  crafttweaker.api.world.IBlockPos
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.util.math.BlockPos
 *  stanhebben.zenscript.annotations.ZenClass
 *  stanhebben.zenscript.annotations.ZenGetter
 */
package xy177.farmersfuturedelight.common.raid;

import crafttweaker.annotations.ZenRegister;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.world.IBlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.BlockPos;
import stanhebben.zenscript.annotations.ZenClass;
import stanhebben.zenscript.annotations.ZenGetter;
import xy177.farmersfuturedelight.api.raid.RaidEventContext;

@ZenRegister
@ZenClass(value="mods.farmersfuturedelight.RaidEvent")
public final class ScriptRaidEvent {
    private final EntityPlayerMP player;
    private final RaidEventContext context;
    private final String phase;
    private final int wave;
    private final String result;

    ScriptRaidEvent(EntityPlayerMP player, RaidEventContext context, String phase, int wave, String result) {
        this.player = player;
        this.context = context;
        this.phase = phase;
        this.wave = wave;
        this.result = result;
    }

    @ZenGetter(value="player")
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer((EntityPlayer)this.player);
    }

    @ZenGetter(value="id")
    public String getId() {
        return this.context.getEventId().toString();
    }

    @ZenGetter(value="instanceId")
    public String getInstanceId() {
        return this.context.getInstanceId().toString();
    }

    @ZenGetter(value="wave")
    public int getWave() {
        return this.wave;
    }

    @ZenGetter(value="phase")
    public String getPhase() {
        return this.phase;
    }

    @ZenGetter(value="result")
    public String getResult() {
        return this.result;
    }

    @ZenGetter(value="elapsedTicks")
    public long getElapsedTicks() {
        return this.context.getActiveTicks();
    }

    @ZenGetter(value="center")
    public IBlockPos getCenter() {
        return CraftTweakerMC.getIBlockPos((BlockPos)this.context.getCenter());
    }
}

