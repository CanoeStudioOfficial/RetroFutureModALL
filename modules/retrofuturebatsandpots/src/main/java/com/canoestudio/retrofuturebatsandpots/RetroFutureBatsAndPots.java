package com.canoestudio.retrofuturebatsandpots;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(modid = Tags.MOD_ID, name = Tags.MOD_NAME, version = Tags.VERSION,
        acceptedMinecraftVersions = "[1.12.2]",
        dependencies = "required-after:retrofuturecore")
public final class RetroFutureBatsAndPots {
    @SidedProxy(
            clientSide = "com.canoestudio.retrofuturebatsandpots.BatsClientProxy",
            serverSide = "com.canoestudio.retrofuturebatsandpots.BatsCommonProxy")
    public static BatsCommonProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        proxy.preInit(event);
    }
}
