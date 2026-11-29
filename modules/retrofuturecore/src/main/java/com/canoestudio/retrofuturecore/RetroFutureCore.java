package com.canoestudio.retrofuturecore;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import net.minecraftforge.fml.common.event.FMLModIdMappingEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.event.FMLServerStartedEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import com.canoestudio.retrofuturecore.common.RFCConfig;
import com.canoestudio.retrofuturecore.common.RFCAxolotlSpawner;
import com.canoestudio.retrofuturecore.common.RFCDispenserBehaviors;
import com.canoestudio.retrofuturecore.common.RFCWorldGenerator;
import com.canoestudio.retrofuturecore.core.RFCGameplayHooks;
import com.canoestudio.retrofuturecore.common.advancement.RFCAdvancements;
import com.canoestudio.retrofuturecore.common.registry.RFCEntities;
import com.canoestudio.retrofuturecore.common.registry.RFCRecipes;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import com.canoestudio.retrofuturecore.common.registry.RFCCustomRawOres;
import com.canoestudio.retrofuturecore.common.registry.RFCCustomDeepslateOres;
import com.canoestudio.retrofuturecore.common.registry.RFCCustomStrippedWoods;
import com.canoestudio.retrofuturecore.common.registry.RFCDeepslateOreCompat;
import com.canoestudio.retrofuturecore.common.registry.RFCRawOreCompat;
import com.canoestudio.retrofuturecore.common.registry.RFCRawOreOreDictionaryCompat;
import com.canoestudio.retrofuturecore.common.registry.RFCTileEntities;
import com.canoestudio.retrofuturecore.common.network.RFCNetwork;
import com.canoestudio.retrofuturecore.api.WaterloggedBlockApi;
import com.canoestudio.retrofuturecore.api.RFCThemeAvailability;
import com.canoestudio.retrofuturecore.common.world.RFCWorldTypes;
import com.canoestudio.retrofuturecore.common.world.biome.RFCVerticalBiomeManager;
import com.canoestudio.retrofuturecore.common.fluid.RFCFluidloggedData;
import com.canoestudio.retrofuturecore.common.command.CommandLocateBiome;
import com.canoestudio.retrofuturecore.common.command.CommandTeamMsg;
import com.canoestudio.retrofuturecore.common.command.CommandSpectate;
import com.canoestudio.retrofuturecore.common.command.CommandCompatibility;
import com.canoestudio.retrofuturecore.common.command.CommandRawOre;
import com.canoestudio.retrofuturecore.common.command.CommandStrippedWood;
import com.canoestudio.retrofuturecore.core.RFCCoreCompat;
import com.canoestudio.retrofuturecore.core.RFCHeightHooks;
import com.canoestudio.retrofuturecore.proxy.CommonProxy;

@Mod(modid = RetrofutureCore.MODID, name = RetrofutureCore.NAME, version = RetrofutureCore.VERSION,
        acceptedMinecraftVersions = "[1.12.2]", dependencies = "before:jei")
public class RetrofutureCore {
    public static final String MODID = "retrofuturecore";
    public static final String NAME = "RetrofutureCore";
    public static final String VERSION = "1.6.0";

    @Mod.Instance(MODID)
    public static RetrofutureCore instance;

    @SidedProxy(clientSide = "com.canoestudio.retrofuturecore.proxy.ClientProxy",
            serverSide = "com.canoestudio.retrofuturecore.proxy.CommonProxy")
    public static CommonProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        if (net.minecraftforge.fml.common.Loader.isModLoaded("crafttweaker")) {
            com.canoestudio.retrofuturecore.common.registry.RFCFutureScriptCompat.register();
        }
        RFCWorldTypes.register();
        com.canoestudio.retrofuturecore.common.RFCBlockLootTables.registerConditions();
        com.canoestudio.retrofuturecore.common.RFCFishing.register();
        RFCConfig.load(event.getSuggestedConfigurationFile());
        com.canoestudio.retrofuturecore.common.registry.RFCWorkstationDefaults.configure(
                event.getSuggestedConfigurationFile().getParentFile());
        com.canoestudio.retrofuturecore.common.raid.RaidEventConfiguration.configure(
                event.getSuggestedConfigurationFile().getParentFile());
        com.canoestudio.retrofuturecore.common.raid.RaiderSpawnConfiguration.configure(
                event.getSuggestedConfigurationFile().getParentFile());
        if (RFCThemeAvailability.lushCaves()) {
            RFCCustomRawOres.load(event.getSuggestedConfigurationFile().getParentFile());
            RFCCustomDeepslateOres.load(event.getSuggestedConfigurationFile().getParentFile());
        }
        RFCCustomStrippedWoods.load(event.getSuggestedConfigurationFile().getParentFile());
        if (RFCThemeAvailability.lushCaves()) {
            FMLCommonHandler.instance().bus().register(RFCAxolotlSpawner.class);
        }
        RFCGameplayHooks.applyModernBlockProperties();
        RFCNetwork.init();
        com.canoestudio.retrofuturecore.common.registry.RFCStats.init();
        com.canoestudio.retrofuturecore.common.command.RFCForcedChunks.register();
        net.minecraftforge.fml.common.network.NetworkRegistry.INSTANCE.registerGuiHandler(this,
                new com.canoestudio.retrofuturecore.common.network.RFCGuiHandler());
        RFCAdvancements.init();
        com.canoestudio.retrofuturecore.common.advancement.RFCCookingRecipeAdvancements.init();
        RFCTileEntities.register();
        com.canoestudio.retrofuturecore.common.RFCEntityLootTables.register();
        MinecraftForge.EVENT_BUS.register(RFCVerticalBiomeManager.class);
        MinecraftForge.EVENT_BUS.register(RFCFluidloggedData.class);
        MinecraftForge.EVENT_BUS.register(com.canoestudio.retrofuturecore.common.fluid.RFCStoredFluidStates.class);
        MinecraftForge.EVENT_BUS.register(com.canoestudio.retrofuturecore.common.fluid.RFCFluidMigration.class);
        MinecraftForge.EVENT_BUS.register(
                com.canoestudio.retrofuturecore.common.scheduler.RFCFunctionScheduler.class);
        MinecraftForge.TERRAIN_GEN_BUS.register(com.canoestudio.retrofuturecore.common.worldgen.RFCWorldgenEvents.class);
        MinecraftForge.ORE_GEN_BUS.register(com.canoestudio.retrofuturecore.common.worldgen.RFCWorldgenEvents.class);
        com.canoestudio.retrofuturecore.common.worldgen.RFCModernStructures
                .init();
        proxy.preInit(event);
        GameRegistry.registerWorldGenerator(new RFCWorldGenerator(), 0);
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        WaterloggedBlockApi.initializeUniversalStateMappings();
        RFCCoreCompat.validateCaveBiomesHeightRange(
                RFCHeightHooks.MIN_Y, RFCHeightHooks.MAX_Y_EXCLUSIVE);
        RFCCoreCompat.validateDepthsUpdateHeightRange(
                RFCHeightHooks.MIN_Y, RFCHeightHooks.MAX_Y_EXCLUSIVE);
        proxy.init();
        RFCDispenserBehaviors.register();
        RFCRecipes.init();
        RFCEntities.registerSpawns();
    }

    @Mod.EventHandler
    public void idMapping(FMLModIdMappingEvent event) {
        WaterloggedBlockApi.initializeUniversalStateMappings();
    }

    @Mod.EventHandler
    public void loadComplete(FMLLoadCompleteEvent event) {
        if (RFCThemeAvailability.nether()) {
            com.canoestudio.retrofuturecore.common.RFCNetherUpdateGameplay
                    .updateEndermanBlocks();
        }
        com.canoestudio.retrofuturecore.common.raid.RaiderSpawnConfiguration.load();
        MinecraftForge.EVENT_BUS.post(
                new com.canoestudio.retrofuturecore.api.biome.VerticalBiomeRegistrationEvent());
        com.canoestudio.retrofuturecore.common.world.biome.RFCVerticalBiome.freeze();
        com.canoestudio.retrofuturecore.common.registry.RFCWorkstationDefaults.finishLoading();
        if (RFCThemeAvailability.village()) {
            com.canoestudio.retrofuturecore.common.raid.RaidEventConfiguration.finishLoading(
                    com.canoestudio.retrofuturecore.common.raid.RFCRaidManager
                            .defaultDefinitions());
        }
        if (RFCThemeAvailability.lushCaves()) {
            RFCRawOreOreDictionaryCompat.register();
            RFCDeepslateOreCompat.registerOreDictionary();
            RFCDeepslateOreCompat.registerRecipes();
            RFCRawOreCompat.register();
        }
    }

    @Mod.EventHandler
    public void serverStarting(FMLServerStartingEvent event) {
        net.minecraft.command.ICommand recipeCommand = event.getServer().getCommandManager()
                .getCommands().get("recipe");
        if (recipeCommand != null) {
            event.registerServerCommand(
                    new com.canoestudio.retrofuturecore.common.command.CommandCookingRecipe(recipeCommand));
        }
        if (!event.getServer().getCommandManager().getCommands().containsKey("teammsg")
                && !event.getServer().getCommandManager().getCommands().containsKey("tm")) {
            event.registerServerCommand(new CommandTeamMsg());
        }
        if (!event.getServer().getCommandManager().getCommands().containsKey("spectate")) {
            event.registerServerCommand(new CommandSpectate());
        }
        if (!event.getServer().getCommandManager().getCommands().containsKey("schedule")) {
            event.registerServerCommand(new com.canoestudio.retrofuturecore.common.command.CommandSchedule());
        }
        if (!event.getServer().getCommandManager().getCommands().containsKey("data")) {
            event.registerServerCommand(new com.canoestudio.retrofuturecore.common.command.CommandData());
        }
        if (!event.getServer().getCommandManager().getCommands().containsKey("loot")) {
            event.registerServerCommand(new com.canoestudio.retrofuturecore.common.command.CommandLoot());
        }
        if (!event.getServer().getCommandManager().getCommands().containsKey("tag")) {
            event.registerServerCommand(new com.canoestudio.retrofuturecore.common.command.CommandTag());
        }
        if (!event.getServer().getCommandManager().getCommands().containsKey("forceload")) {
            event.registerServerCommand(new com.canoestudio.retrofuturecore.common.command.CommandForceLoad());
        }
        event.registerServerCommand(new CommandLocateBiome());
        event.registerServerCommand(new CommandCompatibility());
        event.registerServerCommand(new CommandRawOre());
        event.registerServerCommand(new CommandStrippedWood());
        event.registerServerCommand(new com.canoestudio.retrofuturecore.common.command.CommandFluidMigration());
    }

    @Mod.EventHandler
    public void serverStarted(FMLServerStartedEvent event) {
        net.minecraft.server.MinecraftServer server = FMLCommonHandler.instance()
                .getMinecraftServerInstance();
        if (server != null) {
            server.getFunctionManager().reload();
        }
    }
}
