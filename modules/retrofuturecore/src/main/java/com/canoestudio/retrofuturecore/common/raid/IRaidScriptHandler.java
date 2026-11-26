package com.canoestudio.retrofuturecore.common.raid;

import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenRegister
@ZenClass("mods.retrofuturecore.IRaidHandler")
@FunctionalInterface
public interface IRaidScriptHandler {
    void handle(ScriptRaidEvent event);
}
