package com.canoestudio.retrofuturetrailsandtales;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;

import com.canoestudio.retrofuturetrailsandtales.world.TrailsBiomes;
import com.canoestudio.retrofuturetrailsandtales.world.TrailsWorldGenerator;

@Mod(modid = Tags.MOD_ID, name = Tags.MOD_NAME, version = Tags.VERSION,
        acceptedMinecraftVersions = "[1.12.2]",
        dependencies = "required-after:retrofuturecore")
public final class RetroFutureTrailsAndTales {
    @SidedProxy(clientSide =
            "com.canoestudio.retrofuturetrailsandtales.TrailsClientProxy",
            serverSide =
                    "com.canoestudio.retrofuturetrailsandtales.TrailsCommonProxy")
    public static TrailsCommonProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        proxy.preInit(event);
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        TrailsLootTables.register();
        TrailsEntities.registerSpawns();
        TrailsBiomes.addToOverworld();
        GameRegistry.registerWorldGenerator(new TrailsWorldGenerator(), 10);
        proxy.init(event);
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        proxy.postInit(event);
    }
}
