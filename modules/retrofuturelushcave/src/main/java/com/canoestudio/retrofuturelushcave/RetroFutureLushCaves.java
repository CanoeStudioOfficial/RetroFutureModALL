package com.canoestudio.retrofuturelushcave;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import com.canoestudio.retrofuturelushcave.world.deep.RFCDeepCaves;

@Mod(modid = Tags.MOD_ID, name = Tags.MOD_NAME, version = Tags.VERSION,
        acceptedMinecraftVersions = "[1.12.2]",
        dependencies = "required-after:retrofuturecore")
public final class RetroFutureLushCaves {
    @SidedProxy(
            clientSide = "com.canoestudio.retrofuturelushcave.LushCavesClientProxy",
            serverSide = "com.canoestudio.retrofuturelushcave.LushCavesCommonProxy")
    public static LushCavesCommonProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        RFCDeepCaves.register(event.getModConfigurationDirectory());
        proxy.preInit(event);
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        LushCavesTileEntities.register();
        LushCavesEntities.registerSpawns();
        proxy.init(event);
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        proxy.postInit(event);
    }
}
