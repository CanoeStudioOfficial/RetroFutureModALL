package com.canoestudio.retrofuturevillageandpillage;

import com.canoestudio.retrofuturecore.api.village.VillageGameplayBridge;
import com.canoestudio.retrofuturecore.common.registry.RFCVillagerHomes;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(modid = Tags.MOD_ID, name = Tags.MOD_NAME, version = Tags.VERSION,
        acceptedMinecraftVersions = "[1.12.2]",
        dependencies = "required-after:retrofuturecore;"
                + "required-after:retrofutureupdateaquatic")
public final class RetroFutureVillageAndPillage {
    @SidedProxy(clientSide = "com.canoestudio.retrofuturevillageandpillage.VillageClientProxy",
            serverSide = "com.canoestudio.retrofuturevillageandpillage.VillageCommonProxy")
    public static VillageCommonProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        VillageGameplayBridge.install(RFCVillagerHomes::wakeSleepingVillager);
        proxy.preInit(event);
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        VillageTileEntities.register();
        VillageEntities.registerSpawns();
        proxy.init(event);
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        proxy.postInit(event);
    }
}
