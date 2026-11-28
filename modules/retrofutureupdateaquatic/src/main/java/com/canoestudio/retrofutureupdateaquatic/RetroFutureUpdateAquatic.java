package com.canoestudio.retrofutureupdateaquatic;

import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import com.canoestudio.retrofuturecore.common.AquaticWorldGenerator;
import com.canoestudio.retrofuturecore.common.worldgen.RFCOceanStructures;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(modid = Tags.MOD_ID, name = Tags.MOD_NAME, version = Tags.VERSION,
        acceptedMinecraftVersions = "[1.12.2]",
        dependencies = "required-after:retrofuturecore")
public final class RetroFutureUpdateAquatic {
    @SidedProxy(clientSide = "com.canoestudio.retrofutureupdateaquatic.AquaticClientProxy",
            serverSide = "com.canoestudio.retrofutureupdateaquatic.AquaticCommonProxy")
    public static AquaticCommonProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        AquaticGameplayEvents.installBridges();
        AquaticEntityLootTables.register();
        proxy.preInit(event);
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        AquaticTileEntities.register();
        AquaticEntities.registerSpawns();
        RFCOceanStructures.init();
        proxy.init(event);
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        GameRegistry.registerWorldGenerator(new AquaticWorldGenerator(), 0);
    }
}
