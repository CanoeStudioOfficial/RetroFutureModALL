package com.canoestudio.retrofuturecore.asm;

import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;

import javax.annotation.Nullable;
import java.util.Map;

@IFMLLoadingPlugin.Name("RetroFutureCore")
@IFMLLoadingPlugin.MCVersion("1.12.2")
@IFMLLoadingPlugin.TransformerExclusions("com.canoestudio.retrofuturecore.asm.")
@IFMLLoadingPlugin.SortingIndex(1500)
public final class RetroFutureCorePlugin implements IFMLLoadingPlugin {

    static final String[] TRANSFORMERS = {
            WaterTravelTransformer.class.getName(),
            PlayerSprintTransformer.class.getName(),
            BipedAnglesTransformer.class.getName(),
            PlayerRotationsTransformer.class.getName(),
            CameraHeightTransformer.class.getName(),
            CameraTerrainTransformer.class.getName(),
            TitlePanoramaTransformer.class.getName(),
            DebugKeysTransformer.class.getName(),
            BiomeSearchTransformer.class.getName(),
            VillageBiomeTransformer.class.getName(),
            LayerRulesTransformer.class.getName(),
            ScreenPatchesTransformer.class.getName(),
            ChunkRebuildsTransformer.class.getName(),
            WaterloggableTransformer.class.getName(),
            BuiltinWaterTransformer.class.getName(),
            ActiniumWaterTransformer.class.getName(),
            ExtendedFluidStatesTransformer.class.getName(),
            FluidDisplaceTransformer.class.getName(),
            QuarkCandlesTransformer.class.getName(),
            MenuFramerateTransformer.class.getName(),
            SlotHighlightTransformer.class.getName(),
            InventoryPreviewTransformer.class.getName(),
            SunriseTransformer.class.getName(),
            CloudTimeTransformer.class.getName(),
            CloudDistanceTransformer.class.getName(),
            WeatherRadiusTransformer.class.getName(),
            ChunkFadeTransformer.class.getName(),
            TitleLogoTransformer.class.getName(),
            DebugBindsTransformer.class.getName(),
            MenuBackgroundTransformer.class.getName(),
            EyeHeightTransformer.class.getName(),
            MapIconTransformer.class.getName(),
            PaneTorchTransformer.class.getName(),
            SpawnListSwitchTransformer.class.getName(),
            GroundSpawnTransformer.class.getName(),
            SpawnPrecheckTransformer.class.getName(),
            TickTransformer.class.getName(),
            JukeboxSignalTransformer.class.getName(),
            FullscreenTransformer.class.getName(),
            BiomeColorTransformer.class.getName(),
            BiomeBlendTransformer.class.getName(),
            MapFacingTransformer.class.getName(),
            ModListLogoTransformer.class.getName(),
            SimulationTransformer.class.getName(),
            CreativeTabsTransformer.class.getName(),
            NotificationTimeTransformer.class.getName(),
            QuitShortcutsTransformer.class.getName(),
            SoundDeviceTransformer.class.getName(),
            LightmapTransformer.class.getName(),
            RecipeToastTransformer.class.getName(),
            RenderChunkMoveTransformer.class.getName(),
            DistortionTransformer.class.getName(),
            LookVersionsTransformer.class.getName(),
            SilentSoundsTransformer.class.getName(),
            ElytraLookUpTransformer.class.getName(),
            GameEventSourcesTransformer.class.getName(),
            PistonTransformer.class.getName(),
            SleepTransformer.class.getName(),
            CursorShapesTransformer.class.getName(),
            CrashReportTransformer.class.getName(),
            GameRuleNamesTransformer.class.getName(),
            TileIdsTransformer.class.getName(),
            StructureSaveTransformer.class.getName(),
            WorldLoadWaitTransformer.class.getName(),
            ArrowShapesTransformer.class.getName(),
            AttributesTransformer.class.getName(),
            SpawnEggAliasTransformer.class.getName(),
            ItemMyHoldTransformer.class.getName(),
            TextureEdgeTransformer.class.getName(),
            AtlasPaddingTransformer.class.getName(),
            SubscriberOrderTransformer.class.getName(),
            ItemBlockTransformer.class.getName(),
    };

    @Override
    public String[] getASMTransformerClass() {
        return TRANSFORMERS.clone();
    }

    @Nullable
    @Override
    public String getModContainerClass() {
        return null;
    }

    @Nullable
    @Override
    public String getSetupClass() {
        return null;
    }

    @Override
    public void injectData(Map<String, Object> data) {
        // Nothing here touches FMLCommonHandler: its class makes Forge's EventBus, and loading EventBus before mixins
        // are prepared breaks mods with a mixin on it (Aqua Acrobatics: "MixinTargetAlreadyLoadedException", the
        // game never starts). The crash report section is registered in the mod's constructor.
    }

    @Nullable
    @Override
    public String getAccessTransformerClass() {
        return null;
    }
}
