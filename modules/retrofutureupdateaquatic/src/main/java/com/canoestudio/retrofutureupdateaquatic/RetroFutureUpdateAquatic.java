package com.canoestudio.retrofutureupdateaquatic;

import java.io.File;

import com.canoestudio.retrofuturecore.aquatic.AquaticHookBridge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(modid = Tags.MOD_ID, name = Tags.MOD_NAME, version = Tags.VERSION,
        dependencies = "required-after:retrofuturecore")
public final class RetroFutureUpdateAquatic {
    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        AquaticConfig.load(new File(event.getModConfigurationDirectory(),
                Tags.MOD_ID + ".cfg"));
        AquaticHookBridge.install(new UpdateAquaticHooks());
    }
}
