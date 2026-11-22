package com.canoestudio.retrofuturemccore.proxy;

import com.canoestudio.retrofuturemccore.internal.component.RetroComponentEventHandler;
import com.canoestudio.retrofuturemccore.internal.component.RetroEntityComponentsCapability;
import com.canoestudio.retrofuturemccore.internal.event.RetroEventBridge;
import com.canoestudio.retrofuturemccore.api.fluid.RetroFluidCompat;
import com.canoestudio.retrofuturemccore.api.fluid.WaterloggedBlockApi;
import com.canoestudio.retrofuturemccore.internal.gameevent.GameEventWorldCleanupHandler;
import com.canoestudio.retrofuturemccore.internal.fluid.WaterloggedPlantFluidFallbackHandler;
import com.canoestudio.retrofuturemccore.internal.fluid.RetroFluidloggedData;
import com.canoestudio.retrofuturemccore.internal.fluid.RetroStoredFluidStates;
import com.canoestudio.retrofuturemccore.internal.fluid.RetroFluidMigration;
import com.canoestudio.retrofuturemccore.internal.command.RetroCommandFluidMigration;
import com.canoestudio.retrofuturemccore.internal.item.RetroItemUseEventHandler;
import com.canoestudio.retrofuturemccore.RetroFutureMCCore;
import com.canoestudio.retrofuturemccore.network.RetroFutureCoreNetwork;
import com.canoestudio.retrofuturemccore.network.message.MessageSyncEntityComponent;
import com.canoestudio.retrofuturemccore.api.tag.RetroTagJsonLoader;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.nbt.NBTTagCompound;

public class CommonProxy {

    public void preInit(FMLPreInitializationEvent event) {
        RetroFluidCompat.init();
        MinecraftForge.EVENT_BUS.register(RetroFluidloggedData.class);
        MinecraftForge.EVENT_BUS.register(RetroStoredFluidStates.class);
        MinecraftForge.EVENT_BUS.register(RetroFluidMigration.class);
        MinecraftForge.EVENT_BUS.register(this);
        RetroEntityComponentsCapability.register();
        RetroFutureCoreNetwork.registerMessages();
        MinecraftForge.EVENT_BUS.register(new RetroComponentEventHandler());
        MinecraftForge.EVENT_BUS.register(new RetroEventBridge());
        MinecraftForge.EVENT_BUS.register(new GameEventWorldCleanupHandler());
        MinecraftForge.EVENT_BUS.register(new RetroItemUseEventHandler());
        registerFluidIntegration();
    }

    public void handleEntityComponentSync(MessageSyncEntityComponent message) {
    }

    public void handleStoredFluidChunk(int dimension, int chunkX, int chunkZ,
            NBTTagCompound data, boolean replace) {
    }

    public void handleMigrationPrompt(String token, String host, String fluid,
            boolean convertible) {
    }

    public void postInit(FMLPostInitializationEvent event) {
        WaterloggedBlockApi.initializeUniversalStateMappings();
        RetroTagJsonLoader.loadAllActiveModTags();
    }

    @SubscribeEvent
    public void serverStarting(FMLServerStartingEvent event) {
        event.registerServerCommand(new RetroCommandFluidMigration());
    }

    private void registerFluidIntegration() {
        if (!RetroFluidCompat.isFluidloggedAvailable()) {
            MinecraftForge.EVENT_BUS.register(new WaterloggedPlantFluidFallbackHandler());
            RetroFutureMCCore.LOGGER.info("Fluidlogged API not found; using custom water states.");
            return;
        }

        try {
            Class<?> handler = Class.forName(
                "com.canoestudio.retrofuturemccore.internal.fluid.RetroFluidloggedOptionalHandler");
            MinecraftForge.EVENT_BUS.register(handler.getDeclaredConstructor().newInstance());
        } catch (ReflectiveOperationException | LinkageError e) {
            RetroFutureMCCore.LOGGER.warn("Fluidlogged API was detected but its event bridge could not be registered.", e);
        }
    }

}
