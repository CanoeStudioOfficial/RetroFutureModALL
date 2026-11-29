/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.command.ICommand
 *  net.minecraft.server.MinecraftServer
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.fml.common.FMLCommonHandler
 *  net.minecraftforge.fml.common.IWorldGenerator
 *  net.minecraftforge.fml.common.Loader
 *  net.minecraftforge.fml.common.Mod
 *  net.minecraftforge.fml.common.Mod$EventHandler
 *  net.minecraftforge.fml.common.Mod$Instance
 *  net.minecraftforge.fml.common.SidedProxy
 *  net.minecraftforge.fml.common.event.FMLInitializationEvent
 *  net.minecraftforge.fml.common.event.FMLLoadCompleteEvent
 *  net.minecraftforge.fml.common.event.FMLModIdMappingEvent
 *  net.minecraftforge.fml.common.event.FMLPreInitializationEvent
 *  net.minecraftforge.fml.common.event.FMLServerStartedEvent
 *  net.minecraftforge.fml.common.event.FMLServerStartingEvent
 *  net.minecraftforge.fml.common.eventhandler.Event
 *  net.minecraftforge.fml.common.network.IGuiHandler
 *  net.minecraftforge.fml.common.network.NetworkRegistry
 *  net.minecraftforge.fml.common.registry.GameRegistry
 */
package xy177.farmersfuturedelight;

import net.minecraft.command.ICommand;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.IWorldGenerator;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import net.minecraftforge.fml.common.event.FMLModIdMappingEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartedEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.registry.GameRegistry;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.api.biome.VerticalBiomeRegistrationEvent;
import xy177.farmersfuturedelight.common.FFDAxolotlSpawner;
import xy177.farmersfuturedelight.common.FFDBlockLootTables;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.FFDDispenserBehaviors;
import xy177.farmersfuturedelight.common.FFDEntityLootTables;
import xy177.farmersfuturedelight.common.FFDFishing;
import xy177.farmersfuturedelight.common.FFDGameplayEvents;
import xy177.farmersfuturedelight.common.FFDGrowthSounds;
import xy177.farmersfuturedelight.common.FFDNetherUpdateGameplay;
import xy177.farmersfuturedelight.common.FFDWorldGenerator;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.advancement.FFDCookingRecipeAdvancements;
import xy177.farmersfuturedelight.common.command.CommandCompatibility;
import xy177.farmersfuturedelight.common.command.CommandCookingRecipe;
import xy177.farmersfuturedelight.common.command.CommandData;
import xy177.farmersfuturedelight.common.command.CommandFluidMigration;
import xy177.farmersfuturedelight.common.command.CommandForceLoad;
import xy177.farmersfuturedelight.common.command.CommandLocateBiome;
import xy177.farmersfuturedelight.common.command.CommandLoot;
import xy177.farmersfuturedelight.common.command.CommandRawOre;
import xy177.farmersfuturedelight.common.command.CommandSchedule;
import xy177.farmersfuturedelight.common.command.CommandSpectate;
import xy177.farmersfuturedelight.common.command.CommandStrippedWood;
import xy177.farmersfuturedelight.common.command.CommandTag;
import xy177.farmersfuturedelight.common.command.CommandTeamMsg;
import xy177.farmersfuturedelight.common.command.FFDForcedChunks;
import xy177.farmersfuturedelight.common.fluid.FFDFluidMigration;
import xy177.farmersfuturedelight.common.fluid.FFDFluidloggedData;
import xy177.farmersfuturedelight.common.fluid.FFDStoredFluidStates;
import xy177.farmersfuturedelight.common.network.FFDGuiHandler;
import xy177.farmersfuturedelight.common.network.FFDNetwork;
import xy177.farmersfuturedelight.common.raid.FFDRaidManager;
import xy177.farmersfuturedelight.common.raid.RaidEventConfiguration;
import xy177.farmersfuturedelight.common.raid.RaiderSpawnConfiguration;
import xy177.farmersfuturedelight.common.registry.FFDCustomDeepslateOres;
import xy177.farmersfuturedelight.common.registry.FFDCustomRawOres;
import xy177.farmersfuturedelight.common.registry.FFDCustomStrippedWoods;
import xy177.farmersfuturedelight.common.registry.FFDDeepslateOreCompat;
import xy177.farmersfuturedelight.common.registry.FFDEntities;
import xy177.farmersfuturedelight.common.registry.FFDFutureScriptCompat;
import xy177.farmersfuturedelight.common.registry.FFDRawOreCompat;
import xy177.farmersfuturedelight.common.registry.FFDRawOreOreDictionaryCompat;
import xy177.farmersfuturedelight.common.registry.FFDRecipes;
import xy177.farmersfuturedelight.common.registry.FFDStats;
import xy177.farmersfuturedelight.common.registry.FFDTileEntities;
import xy177.farmersfuturedelight.common.registry.FFDWorkstationDefaults;
import xy177.farmersfuturedelight.common.scheduler.FFDFunctionScheduler;
import xy177.farmersfuturedelight.common.world.FFDWorldTypes;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeManager;
import xy177.farmersfuturedelight.common.world.deep.DeepCaves;
import xy177.farmersfuturedelight.common.worldgen.FFDArchaeology;
import xy177.farmersfuturedelight.common.worldgen.FFDOceanStructures;
import xy177.farmersfuturedelight.common.worldgen.FFDWorldgenEvents;
import xy177.farmersfuturedelight.core.FFDCoreCompat;
import xy177.farmersfuturedelight.core.FFDGameplayHooks;
import xy177.farmersfuturedelight.proxy.CommonProxy;

@Mod(modid="farmers_future_delight", name="Farmer's Future Delight", version="1.6.1", acceptedMinecraftVersions="[1.12.2]", dependencies="before:jei")
public class FarmerFutureDelight {
    public static final String MODID = "farmers_future_delight";
    public static final String NAME = "Farmer's Future Delight";
    public static final String VERSION = "1.6.1";
    @Mod.Instance(value="farmers_future_delight")
    public static FarmerFutureDelight instance;
    @SidedProxy(clientSide="xy177.farmersfuturedelight.proxy.ClientProxy", serverSide="xy177.farmersfuturedelight.proxy.CommonProxy")
    public static CommonProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        if (Loader.isModLoaded((String)"crafttweaker")) {
            FFDFutureScriptCompat.register();
        }
        FFDWorldTypes.register();
        FFDBlockLootTables.registerConditions();
        FFDFishing.register();
        FFDConfig.load(event.getSuggestedConfigurationFile());
        DeepCaves.register(event.getModConfigurationDirectory());
        FFDWorkstationDefaults.configure(event.getSuggestedConfigurationFile().getParentFile());
        RaidEventConfiguration.configure(event.getSuggestedConfigurationFile().getParentFile());
        RaiderSpawnConfiguration.configure(event.getSuggestedConfigurationFile().getParentFile());
        FFDCustomRawOres.load(event.getSuggestedConfigurationFile().getParentFile());
        FFDCustomDeepslateOres.load(event.getSuggestedConfigurationFile().getParentFile());
        FFDCustomStrippedWoods.load(event.getSuggestedConfigurationFile().getParentFile());
        FMLCommonHandler.instance().bus().register(FFDAxolotlSpawner.class);
        FFDGameplayHooks.applyModernBlockProperties();
        FFDNetwork.init();
        FFDStats.init();
        FFDForcedChunks.register();
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)this, (IGuiHandler)new FFDGuiHandler());
        FFDAdvancements.init();
        FFDCookingRecipeAdvancements.init();
        FFDTileEntities.register();
        FFDOceanStructures.init();
        FFDArchaeology.registerLootTables();
        FFDEntityLootTables.register();
        MinecraftForge.EVENT_BUS.register(FFDVerticalBiomeManager.class);
        MinecraftForge.EVENT_BUS.register(FFDFluidloggedData.class);
        MinecraftForge.EVENT_BUS.register(FFDStoredFluidStates.class);
        MinecraftForge.EVENT_BUS.register(FFDFluidMigration.class);
        MinecraftForge.EVENT_BUS.register(FFDFunctionScheduler.class);
        MinecraftForge.TERRAIN_GEN_BUS.register(FFDWorldgenEvents.class);
        MinecraftForge.ORE_GEN_BUS.register(FFDWorldgenEvents.class);
        proxy.preInit(event);
        GameRegistry.registerWorldGenerator((IWorldGenerator)new FFDWorldGenerator(), (int)0);
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        WaterloggedBlockApi.initializeUniversalStateMappings();
        FFDCoreCompat.validateCaveBiomesHeightRange(-64, 320);
        FFDCoreCompat.validateDepthsUpdateHeightRange(-64, 320);
        proxy.init();
        FFDGrowthSounds.initialize();
        FFDDispenserBehaviors.register();
        FFDRecipes.init();
        FFDGameplayEvents.registerSeedFoods();
        FFDEntities.registerSpawns();
    }

    @Mod.EventHandler
    public void idMapping(FMLModIdMappingEvent event) {
        WaterloggedBlockApi.initializeUniversalStateMappings();
    }

    @Mod.EventHandler
    public void loadComplete(FMLLoadCompleteEvent event) {
        FFDNetherUpdateGameplay.updateEndermanBlocks();
        RaiderSpawnConfiguration.load();
        MinecraftForge.EVENT_BUS.post((Event)new VerticalBiomeRegistrationEvent());
        FFDVerticalBiome.freeze();
        FFDWorkstationDefaults.finishLoading();
        RaidEventConfiguration.finishLoading(FFDRaidManager.defaultDefinitions());
        FFDRawOreOreDictionaryCompat.register();
        FFDDeepslateOreCompat.registerOreDictionary();
        FFDDeepslateOreCompat.registerRecipes();
        FFDRawOreCompat.register();
    }

    @Mod.EventHandler
    public void serverStarting(FMLServerStartingEvent event) {
        ICommand recipeCommand = (ICommand)event.getServer().func_71187_D().func_71555_a().get("recipe");
        if (recipeCommand != null) {
            event.registerServerCommand((ICommand)new CommandCookingRecipe(recipeCommand));
        }
        if (!event.getServer().func_71187_D().func_71555_a().containsKey("teammsg") && !event.getServer().func_71187_D().func_71555_a().containsKey("tm")) {
            event.registerServerCommand((ICommand)new CommandTeamMsg());
        }
        if (!event.getServer().func_71187_D().func_71555_a().containsKey("spectate")) {
            event.registerServerCommand((ICommand)new CommandSpectate());
        }
        if (!event.getServer().func_71187_D().func_71555_a().containsKey("schedule")) {
            event.registerServerCommand((ICommand)new CommandSchedule());
        }
        if (!event.getServer().func_71187_D().func_71555_a().containsKey("data")) {
            event.registerServerCommand((ICommand)new CommandData());
        }
        if (!event.getServer().func_71187_D().func_71555_a().containsKey("loot")) {
            event.registerServerCommand((ICommand)new CommandLoot());
        }
        if (!event.getServer().func_71187_D().func_71555_a().containsKey("tag")) {
            event.registerServerCommand((ICommand)new CommandTag());
        }
        if (!event.getServer().func_71187_D().func_71555_a().containsKey("forceload")) {
            event.registerServerCommand((ICommand)new CommandForceLoad());
        }
        event.registerServerCommand((ICommand)new CommandLocateBiome());
        event.registerServerCommand((ICommand)new CommandCompatibility());
        event.registerServerCommand((ICommand)new CommandRawOre());
        event.registerServerCommand((ICommand)new CommandStrippedWood());
        event.registerServerCommand((ICommand)new CommandFluidMigration());
    }

    @Mod.EventHandler
    public void serverStarted(FMLServerStartedEvent event) {
        MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server != null) {
            server.func_193030_aL().func_193059_f();
        }
    }
}

