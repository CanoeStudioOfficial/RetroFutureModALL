/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  crafttweaker.annotations.ZenRegister
 *  stanhebben.zenscript.annotations.ZenClass
 */
package xy177.farmersfuturedelight.common.raid;

import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;
import xy177.farmersfuturedelight.common.raid.ScriptRaidEvent;

@ZenRegister
@ZenClass(value="mods.farmersfuturedelight.IRaidHandler")
@FunctionalInterface
public interface IRaidScriptHandler {
    public void handle(ScriptRaidEvent var1);
}

