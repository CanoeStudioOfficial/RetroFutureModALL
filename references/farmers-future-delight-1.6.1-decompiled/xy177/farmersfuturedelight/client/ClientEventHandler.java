/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.audio.ISound
 *  net.minecraft.client.audio.SoundManager
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.gui.GuiChat
 *  net.minecraft.client.gui.GuiDownloadTerrain
 *  net.minecraft.client.gui.GuiGameOver
 *  net.minecraft.client.gui.GuiMainMenu
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.GuiScreenBook
 *  net.minecraft.client.gui.GuiScreenWorking
 *  net.minecraft.client.gui.GuiSleepMP
 *  net.minecraft.client.gui.ScaledResolution
 *  net.minecraft.client.gui.inventory.GuiEditSign
 *  net.minecraft.client.gui.inventory.GuiInventory
 *  net.minecraft.client.model.ModelIllager
 *  net.minecraft.client.model.ModelIronGolem
 *  net.minecraft.client.multiplayer.PlayerControllerMP
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.GlStateManager$FogMode
 *  net.minecraft.client.renderer.ItemRenderer
 *  net.minecraft.client.renderer.block.model.IBakedModel
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType
 *  net.minecraft.client.renderer.block.model.ModelResourceLocation
 *  net.minecraft.client.renderer.block.statemap.BlockStateMapper
 *  net.minecraft.client.renderer.color.BlockColors
 *  net.minecraft.client.renderer.color.IBlockColor
 *  net.minecraft.client.renderer.entity.RenderEvoker
 *  net.minecraft.client.renderer.entity.RenderHorse
 *  net.minecraft.client.renderer.entity.RenderIllusionIllager
 *  net.minecraft.client.renderer.entity.RenderLivingBase
 *  net.minecraft.client.renderer.entity.RenderVindicator
 *  net.minecraft.client.renderer.entity.layers.LayerCustomHead
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.monster.EntityEvoker
 *  net.minecraft.entity.monster.EntityIllusionIllager
 *  net.minecraft.entity.monster.EntityIronGolem
 *  net.minecraft.entity.monster.EntityVindicator
 *  net.minecraft.entity.passive.EntityHorse
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.init.MobEffects
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemBow
 *  net.minecraft.item.ItemStack
 *  net.minecraft.network.Packet
 *  net.minecraft.network.play.client.CPacketClientStatus
 *  net.minecraft.network.play.client.CPacketClientStatus$State
 *  net.minecraft.tileentity.TileEntitySign
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumHandSide
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.Timer
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.RayTraceResult$Type
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.biome.BiomeColorHelper
 *  net.minecraftforge.client.event.ColorHandlerEvent$Block
 *  net.minecraftforge.client.event.ColorHandlerEvent$Item
 *  net.minecraftforge.client.event.EntityViewRenderEvent$FogColors
 *  net.minecraftforge.client.event.EntityViewRenderEvent$RenderFogEvent
 *  net.minecraftforge.client.event.FOVUpdateEvent
 *  net.minecraftforge.client.event.GuiOpenEvent
 *  net.minecraftforge.client.event.InputUpdateEvent
 *  net.minecraftforge.client.event.ModelBakeEvent
 *  net.minecraftforge.client.event.RenderGameOverlayEvent$ElementType
 *  net.minecraftforge.client.event.RenderGameOverlayEvent$Post
 *  net.minecraftforge.client.event.RenderGameOverlayEvent$Pre
 *  net.minecraftforge.client.event.RenderGameOverlayEvent$Text
 *  net.minecraftforge.client.event.RenderHandEvent
 *  net.minecraftforge.client.event.RenderLivingEvent$Post
 *  net.minecraftforge.client.event.RenderLivingEvent$Pre
 *  net.minecraftforge.client.event.RenderSpecificHandEvent
 *  net.minecraftforge.client.event.TextureStitchEvent$Pre
 *  net.minecraftforge.client.event.sound.PlaySoundSourceEvent
 *  net.minecraftforge.client.model.IModel
 *  net.minecraftforge.client.model.ModelLoader
 *  net.minecraftforge.client.model.ModelLoaderRegistry
 *  net.minecraftforge.event.entity.EntityJoinWorldEvent
 *  net.minecraftforge.fluids.Fluid
 *  net.minecraftforge.fluids.FluidRegistry
 *  net.minecraftforge.fluids.FluidStack
 *  net.minecraftforge.fml.common.Loader
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$ClientTickEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$RenderTickEvent
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  net.minecraftforge.fml.relauncher.Side
 *  org.apache.logging.log4j.LogManager
 *  paulscode.sound.SoundSystem
 */
package xy177.farmersfuturedelight.client;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.SoundManager;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiDownloadTerrain;
import net.minecraft.client.gui.GuiGameOver;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiScreenBook;
import net.minecraft.client.gui.GuiScreenWorking;
import net.minecraft.client.gui.GuiSleepMP;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.inventory.GuiEditSign;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.model.ModelIllager;
import net.minecraft.client.model.ModelIronGolem;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ItemRenderer;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.BlockStateMapper;
import net.minecraft.client.renderer.color.BlockColors;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.client.renderer.entity.RenderEvoker;
import net.minecraft.client.renderer.entity.RenderHorse;
import net.minecraft.client.renderer.entity.RenderIllusionIllager;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.renderer.entity.RenderVindicator;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityEvoker;
import net.minecraft.entity.monster.EntityIllusionIllager;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityVindicator;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.CPacketClientStatus;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Timer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeColorHelper;
import net.minecraftforge.client.event.ColorHandlerEvent;
import net.minecraftforge.client.event.EntityViewRenderEvent;
import net.minecraftforge.client.event.FOVUpdateEvent;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraftforge.client.event.InputUpdateEvent;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.client.event.RenderHandEvent;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.client.event.RenderSpecificHandEvent;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.client.event.sound.PlaySoundSourceEvent;
import net.minecraftforge.client.model.IModel;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;
import org.apache.logging.log4j.LogManager;
import paulscode.sound.SoundSystem;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.client.FFDClientGameRules;
import xy177.farmersfuturedelight.client.FFDClientSwimmingHooks;
import xy177.farmersfuturedelight.client.FFDDownloadTerrainScreen;
import xy177.farmersfuturedelight.client.FFDLoadingScreenRenderer;
import xy177.farmersfuturedelight.client.GuiSignEditor;
import xy177.farmersfuturedelight.client.GuiWritableBookEditor;
import xy177.farmersfuturedelight.client.ModernWaterRendering;
import xy177.farmersfuturedelight.client.chat.FFDChatScreen;
import xy177.farmersfuturedelight.client.chat.FFDSleepChatScreen;
import xy177.farmersfuturedelight.client.model.CustomDeepslateOreModelLoader;
import xy177.farmersfuturedelight.client.model.CustomRawOreModelLoader;
import xy177.farmersfuturedelight.client.model.CustomStrippedWoodModelLoader;
import xy177.farmersfuturedelight.client.model.SignParticleBakedModel;
import xy177.farmersfuturedelight.client.model.SpyglassBakedModel;
import xy177.farmersfuturedelight.client.model.TridentBakedModel;
import xy177.farmersfuturedelight.client.model.WaterloggedPlantBakedModel;
import xy177.farmersfuturedelight.client.particle.ParticleCherryLeaf;
import xy177.farmersfuturedelight.client.particle.ParticleSculk;
import xy177.farmersfuturedelight.client.particle.ParticleVibration;
import xy177.farmersfuturedelight.client.render.LayerIronGolemCracks;
import xy177.farmersfuturedelight.client.render.LayerLeatherHorseArmor;
import xy177.farmersfuturedelight.client.sound.MovingSoundBee;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.FFDPowderSnowEvents;
import xy177.farmersfuturedelight.common.FFDRiptide;
import xy177.farmersfuturedelight.common.FFDSignText;
import xy177.farmersfuturedelight.common.entity.EntityBee;
import xy177.farmersfuturedelight.common.entity.EntityCamel;
import xy177.farmersfuturedelight.common.entity.EntityChestBoat;
import xy177.farmersfuturedelight.common.item.ItemCrossbow;
import xy177.farmersfuturedelight.common.item.ItemLeatherHorseArmor;
import xy177.farmersfuturedelight.common.network.FFDNetwork;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDCustomDeepslateOres;
import xy177.farmersfuturedelight.common.registry.FFDCustomRawOres;
import xy177.farmersfuturedelight.common.registry.FFDCustomStrippedWoods;
import xy177.farmersfuturedelight.common.registry.FFDDeepslateOreCompat;
import xy177.farmersfuturedelight.common.registry.FFDEntities;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeManager;
import xy177.farmersfuturedelight.common.world.nether.NetherApiCompat;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class ClientEventHandler {
    private static final int MANGROVE_LEAF_ITEM_COLOR = 9619016;
    private static final ResourceLocation CAMEL_JUMP_BACKGROUND = new ResourceLocation("farmers_future_delight", "textures/gui/sprites/hud/jump_bar_background.png");
    private static final ResourceLocation CAMEL_JUMP_PROGRESS = new ResourceLocation("farmers_future_delight", "textures/gui/sprites/hud/jump_bar_progress.png");
    private static final ResourceLocation CAMEL_JUMP_COOLDOWN = new ResourceLocation("farmers_future_delight", "textures/gui/sprites/hud/jump_bar_cooldown.png");
    private static final ResourceLocation SPYGLASS_SCOPE = ClientEventHandler.id("textures/misc/spyglass_scope.png");
    private static final ResourceLocation POWDER_SNOW_OUTLINE = ClientEventHandler.id("textures/misc/powder_snow_outline.png");
    private static final ResourceLocation FROZEN_HEART_ICONS = ClientEventHandler.id("textures/gui/icons_frozen.png");
    private static float scopeScale = 0.5f;
    private static Float savedMouseSensitivity;
    private static final Map<EntityLivingBase, float[]> FROZEN_ROTATIONS;
    private static final Map<RenderLivingBase<?>, Boolean> HORSE_ARMOR_RENDERERS;
    private static final Map<RenderLivingBase<?>, Boolean> IRON_GOLEM_CRACK_RENDERERS;
    private static final Map<RenderLivingBase<?>, Boolean> ILLAGER_HEAD_RENDERERS;

    private ClientEventHandler() {
    }

    @SubscribeEvent
    public static void adjustHoneyDripAttenuation(PlaySoundSourceEvent event) {
        SoundSystem system;
        if (FFDSounds.BEEHIVE_DRIP.func_187503_a().equals((Object)event.getSound().func_147650_b()) && (system = (SoundSystem)ObfuscationReflectionHelper.getPrivateValue(SoundManager.class, (Object)event.getManager(), (String)"field_148620_e")) != null) {
            system.setDistOrRoll(event.getUuid(), 8.0f * Math.max(1.0f, event.getSound().func_147653_e()));
        }
    }

    @SubscribeEvent
    public static void updateSwimmingInput(InputUpdateEvent event) {
        FFDClientSwimmingHooks.updateSwimmingInput(event);
    }

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public static void handleImmediateRespawn(GuiOpenEvent event) {
        Minecraft minecraft = Minecraft.func_71410_x();
        if (FFDClientGameRules.immediateRespawn() && event.getGui() instanceof GuiGameOver && minecraft.field_71439_g != null && minecraft.field_71439_g.field_71174_a != null) {
            minecraft.field_71439_g.field_71174_a.func_147297_a((Packet)new CPacketClientStatus(CPacketClientStatus.State.PERFORM_RESPAWN));
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void clearImmediateRespawnWithoutWorld(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            Minecraft minecraft = Minecraft.func_71410_x();
            if (minecraft.field_71441_e == null && minecraft.field_71462_r instanceof GuiMainMenu) {
                FFDClientGameRules.setImmediateRespawn(false);
            }
        }
    }

    @SubscribeEvent
    public static void replaceTerrainLoadingScreen(GuiOpenEvent event) {
        if (!FFDConfig.modernWorldLoadingScreen) {
            return;
        }
        Minecraft minecraft = Minecraft.func_71410_x();
        if (event.getGui() != null && (event.getGui().getClass() == GuiDownloadTerrain.class || event.getGui().getClass() == GuiScreenWorking.class && minecraft.field_71461_s instanceof FFDLoadingScreenRenderer)) {
            event.setGui((GuiScreen)new FFDDownloadTerrainScreen());
            return;
        }
        if (event.getGui() == null && minecraft.field_71462_r instanceof FFDDownloadTerrainScreen) {
            FFDDownloadTerrainScreen screen = (FFDDownloadTerrainScreen)minecraft.field_71462_r;
            if (minecraft.field_71441_e != null && minecraft.field_71439_g != null && screen.holdUntilChunksReady()) {
                event.setCanceled(true);
            }
        }
    }

    @SubscribeEvent
    public static void hideScreenOverlay(RenderGameOverlayEvent.Pre event) {
        GuiScreen screen = Minecraft.func_71410_x().field_71462_r;
        if (event.getType() == RenderGameOverlayEvent.ElementType.ALL && (screen instanceof GuiSignEditor || screen instanceof FFDDownloadTerrainScreen || FFDConfig.modernMenuVisuals && screen instanceof GuiDownloadTerrain)) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void replaceChatScreen(GuiOpenEvent event) {
        if (!FFDConfig.isCommandCompletionEnabled()) {
            return;
        }
        GuiScreen screen = event.getGui();
        if (screen instanceof FFDChatScreen || screen instanceof FFDSleepChatScreen) {
            return;
        }
        if (screen instanceof GuiSleepMP) {
            event.setGui((GuiScreen)new FFDSleepChatScreen());
        } else if (screen instanceof GuiChat) {
            event.setGui((GuiScreen)new FFDChatScreen((GuiChat)screen));
        }
    }

    @SubscribeEvent
    public static void openRiddenChestBoat(GuiOpenEvent event) {
        Minecraft minecraft = Minecraft.func_71410_x();
        if (event.getGui() instanceof GuiInventory && minecraft.field_71462_r == null && minecraft.field_71439_g != null && minecraft.field_71439_g.func_184187_bx() instanceof EntityChestBoat) {
            event.setCanceled(true);
            FFDNetwork.openChestBoatInventory();
        }
    }

    @SubscribeEvent
    public static void replaceSignEditor(GuiOpenEvent event) {
        if (!(event.getGui() instanceof GuiEditSign)) {
            return;
        }
        GuiEditSign screen = (GuiEditSign)event.getGui();
        TileEntitySign sign = (TileEntitySign)ObfuscationReflectionHelper.getPrivateValue(GuiEditSign.class, (Object)screen, (String)"field_146848_f");
        if (sign != null) {
            event.setGui((GuiScreen)new GuiSignEditor(sign, FFDSignText.isBackSide(sign, (EntityPlayer)Minecraft.func_71410_x().field_71439_g)));
        }
    }

    @SubscribeEvent
    public static void onWritableBookGuiOpen(GuiOpenEvent event) {
        if (event.getGui() == null || event.getGui().getClass() != GuiScreenBook.class) {
            return;
        }
        GuiScreenBook screen = (GuiScreenBook)event.getGui();
        try {
            boolean writable = (Boolean)ObfuscationReflectionHelper.getPrivateValue(GuiScreenBook.class, (Object)screen, (String)"field_146475_i");
            ItemStack book = (ItemStack)ObfuscationReflectionHelper.getPrivateValue(GuiScreenBook.class, (Object)screen, (String)"field_146474_h");
            EntityPlayer player = (EntityPlayer)ObfuscationReflectionHelper.getPrivateValue(GuiScreenBook.class, (Object)screen, (String)"field_146468_g");
            if (writable && book.func_77973_b() == Items.field_151099_bA) {
                event.setGui((GuiScreen)new GuiWritableBookEditor(player, book));
            }
        }
        catch (RuntimeException exception) {
            LogManager.getLogger((String)"FFD Client").warn("Could not replace writable-book editor", (Throwable)exception);
        }
    }

    @SubscribeEvent
    public static void startBeeSound(EntityJoinWorldEvent event) {
        if (event.getWorld().field_72995_K && event.getEntity() instanceof EntityBee) {
            Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)new MovingSoundBee((EntityBee)event.getEntity()));
        }
    }

    @SubscribeEvent
    public static void stitchParticles(TextureStitchEvent.Pre event) {
        ParticleVibration.stitchSprites(event.getMap());
        ParticleSculk.stitchSprites(event.getMap());
        event.getMap().func_174942_a(ClientEventHandler.id("block/powder_snow"));
        event.getMap().func_174942_a(ClientEventHandler.id("particle/glow"));
        event.getMap().func_174942_a(ClientEventHandler.id("particle/soul_fire_flame"));
        for (int frame = 0; frame < 11; ++frame) {
            event.getMap().func_174942_a(ClientEventHandler.id("particle/soul_" + frame));
        }
        event.getMap().func_174942_a(ClientEventHandler.id("particle/drip_hang"));
        event.getMap().func_174942_a(ClientEventHandler.id("particle/drip_fall"));
        event.getMap().func_174942_a(ClientEventHandler.id("particle/age_lock_glint"));
        ParticleCherryLeaf.stitchSprites(event.getMap());
        event.getMap().func_174942_a(ClientEventHandler.id("particle/glint"));
        event.getMap().func_174942_a(ClientEventHandler.id("particle/drip_land"));
        event.getMap().func_174942_a(ClientEventHandler.id("particle/bubble"));
        for (int index = 0; index < 12; ++index) {
            event.getMap().func_174942_a(ClientEventHandler.id("particle/big_smoke_" + index));
        }
        event.getMap().func_174942_a(ClientEventHandler.id("entity/conduit/break_particle"));
        for (int i = 0; i < 8; ++i) {
            event.getMap().func_174942_a(ClientEventHandler.id("particle/generic_" + i));
        }
        if (FFDEntities.isLocalGlowItemFrameEnabled()) {
            event.getMap().func_174942_a(ClientEventHandler.id("block/glow_item_frame"));
        }
    }

    @SubscribeEvent
    public static void bakeWaterloggedPlantModels(ModelBakeEvent event) {
        String[] woods;
        ModelResourceLocation handLocation;
        ModelResourceLocation flatLocation;
        BlockStateMapper mapper = event.getModelManager().func_174954_c().func_178120_a();
        HashSet waterloggedModels = new HashSet();
        for (Block block : WaterloggedBlockApi.renderedBlocks()) {
            waterloggedModels.addAll(mapper.func_188181_b(block).values());
        }
        for (ModelResourceLocation location : new ArrayList(event.getModelRegistry().func_148742_b())) {
            IBakedModel model;
            if ("inventory".equals(location.func_177518_c()) || !WaterloggedBlockApi.isRenderedModel((ResourceLocation)location) && !waterloggedModels.contains(location) || (model = (IBakedModel)event.getModelRegistry().func_82594_a((Object)location)) == null || model instanceof WaterloggedPlantBakedModel) continue;
            event.getModelRegistry().func_82595_a((Object)location, (Object)new WaterloggedPlantBakedModel(model));
        }
        if (FFDItems.isItemRegistered(FFDItems.SPYGLASS)) {
            flatLocation = new ModelResourceLocation("farmers_future_delight:spyglass", "inventory");
            handLocation = new ModelResourceLocation("farmers_future_delight:spyglass_in_hand", "inventory");
            IBakedModel flat = (IBakedModel)event.getModelRegistry().func_82594_a((Object)flatLocation);
            IBakedModel hand = (IBakedModel)event.getModelRegistry().func_82594_a((Object)handLocation);
            if (flat != null && hand != null) {
                event.getModelRegistry().func_82595_a((Object)flatLocation, (Object)new SpyglassBakedModel(flat, hand));
            }
        }
        if (FFDItems.isItemRegistered(FFDItems.TRIDENT)) {
            flatLocation = new ModelResourceLocation("farmers_future_delight:trident", "inventory");
            handLocation = new ModelResourceLocation("farmers_future_delight:trident_in_hand", "inventory");
            ModelResourceLocation throwingLocation = new ModelResourceLocation("farmers_future_delight:trident_throwing", "inventory");
            IBakedModel flat = (IBakedModel)event.getModelRegistry().func_82594_a((Object)flatLocation);
            IBakedModel hand = (IBakedModel)event.getModelRegistry().func_82594_a((Object)handLocation);
            IBakedModel throwing = (IBakedModel)event.getModelRegistry().func_82594_a((Object)throwingLocation);
            if (flat != null && hand != null && throwing != null) {
                event.getModelRegistry().func_82595_a((Object)flatLocation, (Object)new TridentBakedModel(flat, hand, throwing));
            }
        }
        for (String wood : woods = new String[]{"spruce", "birch", "jungle", "acacia", "dark_oak", "crimson", "warped"}) {
            TextureAtlasSprite particle = event.getModelManager().func_174952_b().func_110572_b((wood.equals("crimson") || wood.equals("warped") ? new ResourceLocation("farmers_future_delight", "block/" + wood + "_planks") : new ResourceLocation("minecraft", "blocks/planks_" + (wood.equals("dark_oak") ? "big_oak" : wood))).toString());
            for (String suffix : new String[]{"_sign", "_wall_sign"}) {
                ResourceLocation id = new ResourceLocation("farmers_future_delight", wood + suffix);
                for (ModelResourceLocation location : event.getModelRegistry().func_148742_b()) {
                    IBakedModel model;
                    if (!location.func_110624_b().equals(id.func_110624_b()) || !location.func_110623_a().equals(id.func_110623_a()) || (model = (IBakedModel)event.getModelRegistry().func_82594_a((Object)location)) == null) continue;
                    event.getModelRegistry().func_82595_a((Object)location, (Object)new SignParticleBakedModel(model, particle));
                }
            }
        }
        if (FFDEntities.isLocalGlowItemFrameEnabled()) {
            ClientEventHandler.bakeGlowFrameModel(event, "glow_item_frame", "glow_item_frame", "normal");
            ClientEventHandler.bakeGlowFrameModel(event, "glow_item_frame_map", "glow_item_frame_map", "map");
        }
    }

    private static void bakeGlowFrameModel(ModelBakeEvent event, String sourceModel, String targetModel, String variant) {
        IModel model = ModelLoaderRegistry.getModelOrMissing((ResourceLocation)ClientEventHandler.id("block/" + sourceModel));
        IBakedModel baked = model.bake(model.getDefaultState(), DefaultVertexFormats.field_176600_a, ModelLoader.defaultTextureGetter());
        event.getModelRegistry().func_82595_a((Object)new ModelResourceLocation("farmers_future_delight:" + targetModel, variant), (Object)baked);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void registerWaterColors(ColorHandlerEvent.Block event) {
        ModernWaterRendering.registerWaterBlockColors(event);
        if (FFDItems.isBlockRegistered((Block)FFDBlocks.MANGROVE_LEAVES)) {
            event.getBlockColors().func_186722_a((state, world, pos, tintIndex) -> {
                if (tintIndex != 0) {
                    return 0xFFFFFF;
                }
                return world == null || pos == null ? 9619016 : BiomeColorHelper.func_180287_b((IBlockAccess)world, (BlockPos)pos);
            }, new Block[]{FFDBlocks.MANGROVE_LEAVES});
        }
        ClientEventHandler.registerWaterColor(event, ForgeRegistries.BLOCKS.getValuesCollection().toArray(new Block[0]));
        ArrayList<Block> customBlocks = new ArrayList<Block>();
        for (FFDCustomRawOres.Entry entry : FFDCustomRawOres.entries()) {
            if (!entry.isBlockRegistered()) continue;
            customBlocks.add(entry.block());
        }
        if (!customBlocks.isEmpty()) {
            event.getBlockColors().func_186722_a((state, world, pos, tintIndex) -> {
                FFDCustomRawOres.Entry entry = FFDCustomRawOres.find(state.func_177230_c());
                return entry == null ? 0xFFFFFF : CustomRawOreModelLoader.INSTANCE.color(entry, true, tintIndex);
            }, customBlocks.toArray(new Block[0]));
        }
        ArrayList<Block> customStrippedWoodBlocks = new ArrayList<Block>();
        for (FFDCustomStrippedWoods.Entry entry : FFDCustomStrippedWoods.entries()) {
            if (!entry.isEnabled()) continue;
            if (entry.logBlock() != null && entry.isLogRegistered()) {
                customStrippedWoodBlocks.add(entry.logBlock());
            }
            if (entry.woodBlock() == null || !entry.isWoodRegistered()) continue;
            customStrippedWoodBlocks.add(entry.woodBlock());
        }
        if (!customStrippedWoodBlocks.isEmpty()) {
            event.getBlockColors().func_186722_a((state, world, pos, tintIndex) -> {
                FFDCustomStrippedWoods.Entry entry = FFDCustomStrippedWoods.find(state.func_177230_c());
                return entry == null ? 0xFFFFFF : CustomStrippedWoodModelLoader.INSTANCE.color(entry, tintIndex);
            }, customStrippedWoodBlocks.toArray(new Block[0]));
        }
        ArrayList<Block> arrayList = new ArrayList<Block>();
        for (FFDDeepslateOreCompat.EntryView entry : FFDDeepslateOreCompat.clientEntries()) {
            arrayList.add(entry.block());
        }
        if (!arrayList.isEmpty()) {
            event.getBlockColors().func_186722_a((state, world, pos, tintIndex) -> {
                FFDCustomDeepslateOres.Entry custom = FFDCustomDeepslateOres.find(state.func_177230_c());
                return custom == null ? FFDDeepslateOreCompat.color(state.func_177230_c(), tintIndex) : CustomDeepslateOreModelLoader.INSTANCE.color(custom, tintIndex);
            }, arrayList.toArray(new Block[0]));
        }
    }

    @SubscribeEvent
    public static void registerCustomRawOreItemColors(ColorHandlerEvent.Item event) {
        if (FFDItems.isItemRegistered(FFDItems.MANGROVE_LEAVES)) {
            event.getItemColors().func_186730_a((stack, tintIndex) -> tintIndex == 0 ? 9619016 : 0xFFFFFF, new Item[]{FFDItems.MANGROVE_LEAVES});
        }
        if (FFDItems.isItemRegistered(FFDItems.LEATHER_HORSE_ARMOR)) {
            event.getItemColors().func_186730_a((stack, tintIndex) -> tintIndex == 0 ? ItemLeatherHorseArmor.getColor(stack) : 0xFFFFFF, new Item[]{FFDItems.LEATHER_HORSE_ARMOR});
        }
        ArrayList<Item> customItems = new ArrayList<Item>();
        for (FFDCustomRawOres.Entry entry : FFDCustomRawOres.entries()) {
            if (!entry.isRegistered()) continue;
            customItems.add(entry.item());
            customItems.add(entry.blockItem());
        }
        if (!customItems.isEmpty()) {
            event.getItemColors().func_186730_a((stack, tintIndex) -> {
                FFDCustomRawOres.Entry entry = FFDCustomRawOres.find(stack.func_77973_b());
                return entry == null ? 0xFFFFFF : CustomRawOreModelLoader.INSTANCE.color(entry, stack.func_77973_b() == entry.blockItem(), tintIndex);
            }, customItems.toArray(new Item[0]));
        }
        ArrayList<Item> customStrippedWoodItems = new ArrayList<Item>();
        for (FFDCustomStrippedWoods.Entry entry : FFDCustomStrippedWoods.entries()) {
            if (!entry.isEnabled()) continue;
            if (entry.logItem() != null && entry.isLogRegistered()) {
                customStrippedWoodItems.add(entry.logItem());
            }
            if (entry.woodItem() == null || !entry.isWoodRegistered()) continue;
            customStrippedWoodItems.add(entry.woodItem());
        }
        if (!customStrippedWoodItems.isEmpty()) {
            event.getItemColors().func_186730_a((stack, tintIndex) -> {
                FFDCustomStrippedWoods.Entry entry = FFDCustomStrippedWoods.find(stack.func_77973_b());
                return entry == null ? 0xFFFFFF : CustomStrippedWoodModelLoader.INSTANCE.color(entry, tintIndex);
            }, customStrippedWoodItems.toArray(new Item[0]));
        }
        ArrayList<Item> arrayList = new ArrayList<Item>();
        for (FFDDeepslateOreCompat.EntryView entry : FFDDeepslateOreCompat.clientEntries()) {
            arrayList.add(entry.item());
        }
        if (!arrayList.isEmpty()) {
            event.getItemColors().func_186730_a((stack, tintIndex) -> {
                FFDCustomDeepslateOres.Entry custom = FFDCustomDeepslateOres.find(stack.func_77973_b());
                return custom == null ? FFDDeepslateOreCompat.color(stack.func_77973_b(), tintIndex) : CustomDeepslateOreModelLoader.INSTANCE.color(custom, tintIndex);
            }, arrayList.toArray(new Item[0]));
        }
    }

    private static void registerWaterColor(ColorHandlerEvent.Block event, Block ... candidates) {
        ArrayList<Block> registered = new ArrayList<Block>();
        for (Block block : candidates) {
            ResourceLocation registryName = block.getRegistryName();
            if (registryName == null || ForgeRegistries.BLOCKS.getValue(registryName) != block) continue;
            registered.add(block);
        }
        if (!registered.isEmpty()) {
            BlockColors blockColors = event.getBlockColors();
            IdentityHashMap<Block, IBlockColor> originalHandlers = new IdentityHashMap<Block, IBlockColor>();
            Map handlers = (Map)ObfuscationReflectionHelper.getPrivateValue(BlockColors.class, (Object)blockColors, (String[])new String[]{"blockColorMap", "field_186725_a"});
            for (Block block : registered) {
                IBlockColor original = (IBlockColor)handlers.get(block.delegate);
                if (original == null) continue;
                originalHandlers.put(block, original);
            }
            blockColors.func_186722_a((state, world, pos, tintIndex) -> {
                if (tintIndex == 0x464644) {
                    return ClientEventHandler.waterColor(state, world, pos, tintIndex);
                }
                IBlockColor original = (IBlockColor)originalHandlers.get(state.func_177230_c());
                return original == null ? 0xFFFFFF : original.func_186720_a(state, world, pos, tintIndex);
            }, registered.toArray(new Block[0]));
        }
    }

    @SubscribeEvent
    public static void modifySpyglassFov(FOVUpdateEvent event) {
        Minecraft minecraft = Minecraft.func_71410_x();
        if (event.getEntity() == minecraft.field_71439_g && ClientEventHandler.isUsingSpyglass() && minecraft.field_71474_y.field_74320_O == 0) {
            event.setNewfov(0.1f);
        }
    }

    @SubscribeEvent
    public static void adjustSpyglassMouseSpeed(TickEvent.RenderTickEvent event) {
        Minecraft minecraft = Minecraft.func_71410_x();
        if (event.phase == TickEvent.Phase.START) {
            if (savedMouseSensitivity == null && ClientEventHandler.isUsingSpyglass() && minecraft.field_71474_y.field_74320_O == 0) {
                savedMouseSensitivity = Float.valueOf(minecraft.field_71474_y.field_74341_c);
                float base = savedMouseSensitivity.floatValue() * 0.6f + 0.2f;
                minecraft.field_71474_y.field_74341_c = (base * 0.5f - 0.2f) / 0.6f;
            }
        } else if (savedMouseSensitivity != null) {
            minecraft.field_71474_y.field_74341_c = savedMouseSensitivity.floatValue();
            savedMouseSensitivity = null;
        }
    }

    @SubscribeEvent
    public static void hideSpyglassHand(RenderHandEvent event) {
        if (ClientEventHandler.isUsingSpyglass() && Minecraft.func_71410_x().field_71474_y.field_74320_O == 0) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public static void renderUsingGoatHorn(RenderSpecificHandEvent event) {
        Minecraft minecraft = Minecraft.func_71410_x();
        if (minecraft.field_71439_g == null || event.getItemStack().func_190926_b() || event.getItemStack().func_77973_b() != FFDItems.GOAT_HORN || !minecraft.field_71439_g.func_184587_cr() || minecraft.field_71439_g.func_184605_cv() <= 0 || minecraft.field_71439_g.func_184600_cs() != event.getHand()) {
            return;
        }
        EnumHandSide side = event.getHand() == EnumHand.MAIN_HAND ? minecraft.field_71439_g.func_184591_cq() : minecraft.field_71439_g.func_184591_cq().func_188468_a();
        boolean right = side == EnumHandSide.RIGHT;
        GlStateManager.func_179094_E();
        minecraft.func_175597_ag().func_187462_a((EntityLivingBase)minecraft.field_71439_g, event.getItemStack(), right ? ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND : ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, !right);
        GlStateManager.func_179121_F();
        event.setCanceled(true);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @SubscribeEvent
    public static void renderBrushing(RenderSpecificHandEvent event) {
        Minecraft minecraft = Minecraft.func_71410_x();
        ItemStack brush = event.getItemStack();
        if (minecraft.field_71439_g == null || brush.func_77973_b() != FFDItems.BRUSH || !minecraft.field_71439_g.func_184587_cr() || minecraft.field_71439_g.func_184600_cs() != event.getHand() || minecraft.field_71439_g.func_184605_cv() <= 0 || minecraft.field_71476_x == null || minecraft.field_71476_x.field_72313_a != RayTraceResult.Type.BLOCK) {
            return;
        }
        EnumHandSide side = event.getHand() == EnumHand.MAIN_HAND ? minecraft.field_71439_g.func_184591_cq() : minecraft.field_71439_g.func_184591_cq().func_188468_a();
        boolean right = side == EnumHandSide.RIGHT;
        int sign = right ? 1 : -1;
        float cycle = ((float)(minecraft.field_71439_g.func_184605_cv() % 10) + 1.0f - event.getPartialTicks()) / 10.0f;
        float sweep = -15.0f + 75.0f * MathHelper.func_76134_b((float)((1.0f - cycle) * ((float)Math.PI * 2)));
        GlStateManager.func_179094_E();
        try {
            GlStateManager.func_179109_b((float)((float)sign * 0.56f), (float)(-0.52f - event.getEquipProgress() * 0.6f), (float)-0.72f);
            GlStateManager.func_179137_b((double)(right ? -0.25 : 0.1), (double)(right ? 0.22 : 0.83), (double)0.35);
            GlStateManager.func_179114_b((float)-80.0f, (float)1.0f, (float)0.0f, (float)0.0f);
            GlStateManager.func_179114_b((float)((float)sign * 90.0f), (float)0.0f, (float)1.0f, (float)0.0f);
            GlStateManager.func_179114_b((float)sweep, (float)1.0f, (float)0.0f, (float)0.0f);
            if (!right) {
                GlStateManager.func_179137_b((double)-0.3, (double)0.22, (double)0.35);
            }
            minecraft.func_175597_ag().func_187462_a((EntityLivingBase)minecraft.field_71439_g, brush, right ? ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND : ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, !right);
        }
        finally {
            GlStateManager.func_179121_F();
        }
        event.setCanceled(true);
    }

    public static EnumActionResult useItemInAir(PlayerControllerMP controller, EntityPlayer player, World world, EnumHand hand) {
        return player.func_184586_b(hand).func_77973_b() == FFDItems.BRUSH ? EnumActionResult.PASS : controller.func_187101_a(player, world, hand);
    }

    public static void swingRightClick(EntityPlayerSP player, EnumHand hand) {
        if (player.func_184586_b(hand).func_77973_b() != FFDItems.BRUSH) {
            player.func_184609_a(hand);
        }
    }

    public static void resetRightClickEquipProgress(ItemRenderer renderer, EnumHand hand) {
        ItemStack stack = Minecraft.func_71410_x().field_71439_g.func_184586_b(hand);
        if (stack.func_77973_b() != FFDItems.BRUSH) {
            renderer.func_187460_a(hand);
        }
    }

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public static void renderCrossbow(RenderSpecificHandEvent event) {
        boolean holdsCrossbow;
        Minecraft minecraft = Minecraft.func_71410_x();
        if (minecraft.field_71439_g == null) {
            return;
        }
        ItemStack mainHand = minecraft.field_71439_g.func_184614_ca();
        ItemStack offHand = minecraft.field_71439_g.func_184592_cb();
        boolean bl = holdsCrossbow = mainHand.func_77973_b() instanceof ItemCrossbow || offHand.func_77973_b() instanceof ItemCrossbow;
        if (!holdsCrossbow) {
            return;
        }
        EnumHand visibleHand = null;
        if (minecraft.field_71439_g.func_184587_cr()) {
            ItemStack active = minecraft.field_71439_g.func_184607_cu();
            if (active.func_77973_b() instanceof ItemCrossbow || active.func_77973_b() instanceof ItemBow) {
                visibleHand = minecraft.field_71439_g.func_184600_cs();
            } else if (minecraft.field_71439_g.func_184600_cs() == EnumHand.MAIN_HAND && offHand.func_77973_b() instanceof ItemCrossbow && ItemCrossbow.isCharged(offHand)) {
                visibleHand = EnumHand.MAIN_HAND;
            }
        } else if (mainHand.func_77973_b() instanceof ItemCrossbow && ItemCrossbow.isCharged(mainHand)) {
            visibleHand = EnumHand.MAIN_HAND;
        }
        if (visibleHand != null && event.getHand() != visibleHand) {
            event.setCanceled(true);
            return;
        }
        ItemStack stack = event.getItemStack();
        if (!(stack.func_77973_b() instanceof ItemCrossbow)) {
            return;
        }
        EnumHandSide side = event.getHand() == EnumHand.MAIN_HAND ? minecraft.field_71439_g.func_184591_cq() : minecraft.field_71439_g.func_184591_cq().func_188468_a();
        boolean charging = minecraft.field_71439_g.func_184587_cr() && minecraft.field_71439_g.func_184605_cv() > 0 && minecraft.field_71439_g.func_184600_cs() == event.getHand() && !ItemCrossbow.isCharged(stack);
        GlStateManager.func_179094_E();
        ClientEventHandler.applyCrossbowTransform(side, event.getEquipProgress(), event.getSwingProgress(), event.getPartialTicks(), event.getHand() == EnumHand.MAIN_HAND, ItemCrossbow.isCharged(stack), charging, stack.func_77988_m(), minecraft.field_71439_g.func_184605_cv(), ItemCrossbow.getChargeDuration(stack));
        boolean right = side == EnumHandSide.RIGHT;
        minecraft.func_175597_ag().func_187462_a((EntityLivingBase)minecraft.field_71439_g, stack, right ? ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND : ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, !right);
        GlStateManager.func_179121_F();
        event.setCanceled(true);
    }

    public static void applyCrossbowTransform(EnumHandSide side, float equipProgress, float swingProgress, float partialTicks, boolean mainHand, boolean charged, boolean charging, int useDuration, int useRemaining, int chargeDuration) {
        int direction = side == EnumHandSide.RIGHT ? 1 : -1;
        GlStateManager.func_179109_b((float)((float)direction * 0.56f), (float)(-0.52f + equipProgress * -0.6f), (float)-0.72f);
        if (charging) {
            GlStateManager.func_179109_b((float)((float)direction * -0.4785682f), (float)-0.094387f, (float)0.05731531f);
            GlStateManager.func_179114_b((float)-11.935f, (float)1.0f, (float)0.0f, (float)0.0f);
            GlStateManager.func_179114_b((float)((float)direction * 65.3f), (float)0.0f, (float)1.0f, (float)0.0f);
            GlStateManager.func_179114_b((float)((float)direction * -9.785f), (float)0.0f, (float)0.0f, (float)1.0f);
            float timeHeld = (float)useDuration - ((float)useRemaining - partialTicks + 1.0f);
            float power = Math.min(1.0f, timeHeld / (float)chargeDuration);
            if (power > 0.1f) {
                float shake = MathHelper.func_76126_a((float)((timeHeld - 0.1f) * 1.3f)) * (power - 0.1f);
                GlStateManager.func_179109_b((float)0.0f, (float)(shake * 0.004f), (float)0.0f);
            }
            GlStateManager.func_179109_b((float)0.0f, (float)0.0f, (float)(power * 0.04f));
            GlStateManager.func_179152_a((float)1.0f, (float)1.0f, (float)(1.0f + power * 0.2f));
            GlStateManager.func_179114_b((float)((float)direction * -45.0f), (float)0.0f, (float)1.0f, (float)0.0f);
        } else {
            float rootSwing = MathHelper.func_76129_c((float)swingProgress);
            GlStateManager.func_179109_b((float)((float)direction * -0.4f * MathHelper.func_76126_a((float)(rootSwing * (float)Math.PI))), (float)(0.2f * MathHelper.func_76126_a((float)(rootSwing * ((float)Math.PI * 2)))), (float)(-0.2f * MathHelper.func_76126_a((float)(swingProgress * (float)Math.PI))));
            float yawSwing = MathHelper.func_76126_a((float)(swingProgress * swingProgress * (float)Math.PI));
            GlStateManager.func_179114_b((float)((float)direction * (45.0f + yawSwing * -20.0f)), (float)0.0f, (float)1.0f, (float)0.0f);
            float rollSwing = MathHelper.func_76126_a((float)(rootSwing * (float)Math.PI));
            GlStateManager.func_179114_b((float)((float)direction * rollSwing * -20.0f), (float)0.0f, (float)0.0f, (float)1.0f);
            GlStateManager.func_179114_b((float)(rollSwing * -80.0f), (float)1.0f, (float)0.0f, (float)0.0f);
            GlStateManager.func_179114_b((float)((float)direction * -45.0f), (float)0.0f, (float)1.0f, (float)0.0f);
            if (charged && swingProgress < 0.001f && mainHand) {
                GlStateManager.func_179109_b((float)((float)direction * -0.641864f), (float)0.0f, (float)0.0f);
                GlStateManager.func_179114_b((float)((float)direction * 10.0f), (float)0.0f, (float)1.0f, (float)0.0f);
            }
        }
    }

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public static void renderChargingTrident(RenderSpecificHandEvent event) {
        Minecraft minecraft = Minecraft.func_71410_x();
        ItemStack stack = event.getItemStack();
        if (minecraft.field_71439_g == null || stack.func_190926_b()) {
            return;
        }
        if (stack.func_77973_b() == FFDItems.TRIDENT && minecraft.field_71439_g.func_184587_cr() && minecraft.field_71439_g.func_184605_cv() > 0 && minecraft.field_71439_g.func_184600_cs() == event.getHand()) {
            EnumHandSide side = event.getHand() == EnumHand.MAIN_HAND ? minecraft.field_71439_g.func_184591_cq() : minecraft.field_71439_g.func_184591_cq().func_188468_a();
            boolean right = side == EnumHandSide.RIGHT;
            GlStateManager.func_179094_E();
            ClientEventHandler.applyChargingTridentTransform(side, event.getEquipProgress(), event.getPartialTicks(), stack.func_77988_m(), minecraft.field_71439_g.func_184605_cv());
            minecraft.func_175597_ag().func_187462_a((EntityLivingBase)minecraft.field_71439_g, stack, right ? ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND : ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, !right);
            GlStateManager.func_179121_F();
            event.setCanceled(true);
            return;
        }
        if (FFDRiptide.isActive((EntityPlayer)minecraft.field_71439_g)) {
            EnumHandSide side = event.getHand() == EnumHand.MAIN_HAND ? minecraft.field_71439_g.func_184591_cq() : minecraft.field_71439_g.func_184591_cq().func_188468_a();
            boolean right = side == EnumHandSide.RIGHT;
            GlStateManager.func_179094_E();
            ClientEventHandler.applyRiptideTransform(side, event.getEquipProgress());
            minecraft.func_175597_ag().func_187462_a((EntityLivingBase)minecraft.field_71439_g, stack, right ? ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND : ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, !right);
            GlStateManager.func_179121_F();
            event.setCanceled(true);
            return;
        }
    }

    private static void applyRiptideTransform(EnumHandSide side, float equipProgress) {
        int direction = side == EnumHandSide.RIGHT ? 1 : -1;
        GlStateManager.func_179109_b((float)((float)direction * 0.56f), (float)(-0.52f + equipProgress * -0.6f), (float)-0.72f);
        GlStateManager.func_179109_b((float)((float)direction * -0.4f), (float)0.8f, (float)0.3f);
        GlStateManager.func_179114_b((float)((float)direction * 65.0f), (float)0.0f, (float)1.0f, (float)0.0f);
        GlStateManager.func_179114_b((float)((float)direction * -85.0f), (float)0.0f, (float)0.0f, (float)1.0f);
    }

    public static void applyChargingTridentTransform(EnumHandSide side, float equipProgress, float partialTicks, int useDuration, int useRemaining) {
        int direction = side == EnumHandSide.RIGHT ? 1 : -1;
        GlStateManager.func_179109_b((float)((float)direction * 0.56f), (float)(-0.52f + equipProgress * -0.6f), (float)-0.72f);
        GlStateManager.func_179109_b((float)((float)direction * -0.5f), (float)0.7f, (float)0.1f);
        GlStateManager.func_179114_b((float)-55.0f, (float)1.0f, (float)0.0f, (float)0.0f);
        GlStateManager.func_179114_b((float)((float)direction * 35.3f), (float)0.0f, (float)1.0f, (float)0.0f);
        GlStateManager.func_179114_b((float)((float)direction * -9.785f), (float)0.0f, (float)0.0f, (float)1.0f);
        float timeHeld = (float)useDuration - ((float)useRemaining - partialTicks + 1.0f);
        float power = Math.min(timeHeld / 10.0f, 1.0f);
        if (power > 0.1f) {
            float shake = MathHelper.func_76126_a((float)((timeHeld - 0.1f) * 1.3f)) * (power - 0.1f);
            GlStateManager.func_179109_b((float)0.0f, (float)(shake * 0.004f), (float)0.0f);
        }
        GlStateManager.func_179109_b((float)0.0f, (float)0.0f, (float)(power * 0.2f));
        GlStateManager.func_179152_a((float)1.0f, (float)1.0f, (float)(1.0f + power * 0.2f));
        GlStateManager.func_179114_b((float)((float)direction * 45.0f), (float)0.0f, (float)-1.0f, (float)0.0f);
    }

    @SubscribeEvent
    public static void hideSpyglassCrosshair(RenderGameOverlayEvent.Pre event) {
        if (event.getType() == RenderGameOverlayEvent.ElementType.CROSSHAIRS && ClientEventHandler.isUsingSpyglass() && Minecraft.func_71410_x().field_71474_y.field_74320_O == 0) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void renderSpyglassScope(RenderGameOverlayEvent.Post event) {
        if (event.getType() != RenderGameOverlayEvent.ElementType.ALL) {
            return;
        }
        if (!ClientEventHandler.isUsingSpyglass() || Minecraft.func_71410_x().field_71474_y.field_74320_O != 0) {
            scopeScale = 0.5f;
            return;
        }
        Timer timer = (Timer)ObfuscationReflectionHelper.getPrivateValue(Minecraft.class, (Object)Minecraft.func_71410_x(), (String[])new String[]{"timer", "field_71428_T"});
        scopeScale += (1.125f - scopeScale) * MathHelper.func_76131_a((float)(0.5f * timer.field_194148_c), (float)0.0f, (float)1.0f);
        ScaledResolution resolution = event.getResolution();
        int screenWidth = resolution.func_78326_a();
        int screenHeight = resolution.func_78328_b();
        int size = (int)((float)Math.min(screenWidth, screenHeight) * scopeScale);
        int left = (screenWidth - size) / 2;
        int top = (screenHeight - size) / 2;
        int right = left + size;
        int bottom = top + size;
        GlStateManager.func_179097_i();
        GlStateManager.func_179147_l();
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(SPYGLASS_SCOPE);
        Gui.func_152125_a((int)left, (int)top, (float)0.0f, (float)0.0f, (int)256, (int)256, (int)size, (int)size, (float)256.0f, (float)256.0f);
        Gui.func_73734_a((int)0, (int)bottom, (int)screenWidth, (int)screenHeight, (int)-16777216);
        Gui.func_73734_a((int)0, (int)0, (int)screenWidth, (int)top, (int)-16777216);
        Gui.func_73734_a((int)0, (int)top, (int)left, (int)bottom, (int)-16777216);
        Gui.func_73734_a((int)right, (int)top, (int)screenWidth, (int)bottom, (int)-16777216);
        GlStateManager.func_179126_j();
    }

    @SubscribeEvent
    public static void renderPowderSnowFreeze(RenderGameOverlayEvent.Post event) {
        Minecraft minecraft = Minecraft.func_71410_x();
        if (event.getType() != RenderGameOverlayEvent.ElementType.ALL || minecraft.field_71439_g == null) {
            return;
        }
        float frozen = FFDPowderSnowEvents.getFrozenPercent((EntityLivingBase)minecraft.field_71439_g);
        if (frozen <= 0.0f) {
            return;
        }
        ScaledResolution resolution = event.getResolution();
        GlStateManager.func_179097_i();
        GlStateManager.func_179147_l();
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)frozen);
        minecraft.func_110434_K().func_110577_a(POWDER_SNOW_OUTLINE);
        Gui.func_152125_a((int)0, (int)0, (float)0.0f, (float)0.0f, (int)256, (int)256, (int)resolution.func_78326_a(), (int)resolution.func_78328_b(), (float)256.0f, (float)256.0f);
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GlStateManager.func_179126_j();
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void renderCamelJumpBar(RenderGameOverlayEvent.Pre event) {
        if (event.getType() != RenderGameOverlayEvent.ElementType.JUMPBAR) {
            return;
        }
        Minecraft minecraft = Minecraft.func_71410_x();
        if (minecraft.field_71439_g == null || !(minecraft.field_71439_g.func_184187_bx() instanceof EntityCamel)) {
            return;
        }
        EntityCamel camel = (EntityCamel)minecraft.field_71439_g.func_184187_bx();
        if (camel.func_184179_bs() != minecraft.field_71439_g) {
            return;
        }
        int width = 182;
        int left = (event.getResolution().func_78326_a() - width) / 2;
        int top = event.getResolution().func_78328_b() - 29;
        boolean cooling = camel.getDashCooldown() > 0;
        minecraft.func_110434_K().func_110577_a(cooling ? CAMEL_JUMP_COOLDOWN : CAMEL_JUMP_BACKGROUND);
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        Gui.func_146110_a((int)left, (int)top, (float)0.0f, (float)0.0f, (int)width, (int)5, (float)width, (float)5.0f);
        int filled = MathHelper.func_76125_a((int)MathHelper.func_76141_d((float)(minecraft.field_71439_g.func_110319_bJ() * (float)width)), (int)0, (int)width);
        if (!cooling && filled > 0) {
            minecraft.func_110434_K().func_110577_a(CAMEL_JUMP_PROGRESS);
            Gui.func_146110_a((int)left, (int)top, (float)0.0f, (float)0.0f, (int)filled, (int)5, (float)width, (float)5.0f);
        }
        minecraft.func_110434_K().func_110577_a(Gui.field_110324_m);
        event.setCanceled(true);
    }

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public static void bindFrozenHeartIconsBeforeMantle(RenderGameOverlayEvent.Pre event) {
        if (Loader.isModLoaded((String)"mantle")) {
            ClientEventHandler.bindFrozenHeartTexture(event);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void bindFrozenHeartIcons(RenderGameOverlayEvent.Pre event) {
        if (!Loader.isModLoaded((String)"mantle")) {
            ClientEventHandler.bindFrozenHeartTexture(event);
        }
    }

    private static void bindFrozenHeartTexture(RenderGameOverlayEvent.Pre event) {
        Minecraft minecraft = Minecraft.func_71410_x();
        if (event.getType() == RenderGameOverlayEvent.ElementType.HEALTH && minecraft.field_71439_g != null && FFDPowderSnowEvents.getFrozenPercent((EntityLivingBase)minecraft.field_71439_g) >= 1.0f && !minecraft.field_71439_g.func_70644_a(MobEffects.field_76436_u) && !minecraft.field_71439_g.func_70644_a(MobEffects.field_82731_v)) {
            minecraft.func_110434_K().func_110577_a(FROZEN_HEART_ICONS);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST, receiveCanceled=true)
    public static void beginFrozenShake(RenderLivingEvent.Pre<?> event) {
        if (event.isCanceled()) {
            return;
        }
        EntityLivingBase entity = event.getEntity();
        if (FFDPowderSnowEvents.getFrozenPercent(entity) < 1.0f && !entity.getEntityData().func_74767_n("farmers_future_delight.drownedConverting")) {
            return;
        }
        float[] rotation = new float[]{entity.field_70760_ar, entity.field_70761_aq};
        FROZEN_ROTATIONS.put(entity, rotation);
        float shake = (float)(Math.cos(Math.floor((float)entity.field_70173_aa + event.getPartialRenderTick()) * 3.25) * Math.PI * 0.4);
        entity.field_70760_ar += shake;
        entity.field_70761_aq += shake;
    }

    @SubscribeEvent
    public static void addHorseArmorLayer(RenderLivingEvent.Pre<?> event) {
        if (!(event.getEntity() instanceof EntityHorse) || !(event.getRenderer() instanceof RenderHorse) || HORSE_ARMOR_RENDERERS.containsKey(event.getRenderer())) {
            return;
        }
        RenderLivingBase renderer = event.getRenderer();
        renderer.func_177094_a((LayerRenderer)new LayerLeatherHorseArmor(renderer));
        HORSE_ARMOR_RENDERERS.put(renderer, Boolean.TRUE);
    }

    @SubscribeEvent
    public static void addIronGolemCrackLayer(RenderLivingEvent.Pre<?> event) {
        if (!(event.getEntity() instanceof EntityIronGolem) || IRON_GOLEM_CRACK_RENDERERS.containsKey(event.getRenderer()) || !(event.getRenderer().func_177087_b() instanceof ModelIronGolem)) {
            return;
        }
        RenderLivingBase renderer = event.getRenderer();
        renderer.func_177094_a((LayerRenderer)new LayerIronGolemCracks(renderer));
        IRON_GOLEM_CRACK_RENDERERS.put(renderer, Boolean.TRUE);
    }

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public static void endFrozenShake(RenderLivingEvent.Post<?> event) {
        float[] rotation = FROZEN_ROTATIONS.remove(event.getEntity());
        if (rotation != null) {
            event.getEntity().field_70760_ar = rotation[0];
            event.getEntity().field_70761_aq = rotation[1];
        }
    }

    @SubscribeEvent
    public static void addIllagerHeadLayer(RenderLivingEvent.Pre<?> event) {
        Class<?> entityClass = event.getEntity().getClass();
        if (entityClass != EntityEvoker.class && entityClass != EntityVindicator.class && entityClass != EntityIllusionIllager.class) {
            return;
        }
        RenderLivingBase renderer = event.getRenderer();
        if (!(renderer.func_177087_b() instanceof ModelIllager) || ILLAGER_HEAD_RENDERERS.containsKey(renderer)) {
            return;
        }
        Class<?> rendererClass = renderer.getClass();
        if (rendererClass != RenderEvoker.class && rendererClass != RenderVindicator.class && rendererClass != RenderIllusionIllager.class) {
            return;
        }
        renderer.func_177094_a((LayerRenderer)new LayerCustomHead(((ModelIllager)renderer.func_177087_b()).field_191217_a));
        ILLAGER_HEAD_RENDERERS.put(renderer, Boolean.TRUE);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void updateVerticalBiomeDebug(RenderGameOverlayEvent.Text event) {
        Minecraft minecraft = Minecraft.func_71410_x();
        if (!minecraft.field_71474_y.field_74330_P || minecraft.field_71441_e == null || minecraft.field_71439_g == null || minecraft.func_189648_am()) {
            return;
        }
        Entity camera = minecraft.func_175606_aa();
        if (camera == null) {
            return;
        }
        BlockPos pos = new BlockPos(camera.field_70165_t, camera.func_174813_aQ().field_72338_b, camera.field_70161_v);
        if (!minecraft.field_71441_e.func_175667_e(pos)) {
            return;
        }
        FFDVerticalBiome vertical = FFDVerticalBiomeManager.getBiome((World)minecraft.field_71441_e, pos);
        if (vertical == FFDVerticalBiome.NONE && minecraft.field_71441_e.field_73011_w.getDimension() == -1 && (vertical = NetherApiCompat.verticalBiome((World)minecraft.field_71441_e, pos)) == FFDVerticalBiome.NETHER_WASTES) {
            return;
        }
        if (vertical == FFDVerticalBiome.NONE) {
            return;
        }
        ArrayList lines = event.getLeft();
        String verticalId = vertical.registryName().toString();
        String verticalName = I18n.func_135052_a((String)vertical.definition().getTranslationKey(), (Object[])new Object[0]);
        String line = I18n.func_135052_a((String)"debug.farmers_future_delight.biome", (Object[])new Object[]{verticalName, verticalId});
        int biomeLine = ClientEventHandler.findBiomeLine(lines);
        if (biomeLine >= 0) {
            lines.set(biomeLine, line);
        } else {
            lines.add(line);
            biomeLine = lines.size() - 1;
        }
        if (vertical.isCave()) {
            Biome surface = minecraft.field_71441_e.func_180494_b(pos);
            ResourceLocation surfaceId = surface.getRegistryName();
            String surfaceName = surface.func_185359_l();
            lines.add(biomeLine + 1, I18n.func_135052_a((String)"debug.farmers_future_delight.biome_2d", (Object[])new Object[]{surfaceName, surfaceId == null ? "unknown" : surfaceId.toString()}));
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void renderPowderSnowFogColor(EntityViewRenderEvent.FogColors event) {
        if (event.getState().func_177230_c() != FFDBlocks.POWDER_SNOW) {
            return;
        }
        event.setRed(0.62352943f);
        event.setGreen(0.73333335f);
        event.setBlue(0.8f);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void renderPowderSnowFog(EntityViewRenderEvent.RenderFogEvent event) {
        if (event.getState().func_177230_c() != FFDBlocks.POWDER_SNOW) {
            return;
        }
        boolean spectator = event.getEntity() instanceof EntityPlayer && ((EntityPlayer)event.getEntity()).func_175149_v();
        GlStateManager.func_187430_a((GlStateManager.FogMode)GlStateManager.FogMode.LINEAR);
        GlStateManager.func_179102_b((float)(spectator ? -8.0f : 0.0f));
        GlStateManager.func_179153_c((float)(spectator ? event.getFarPlaneDistance() * 0.5f : 2.0f));
    }

    private static boolean isUsingSpyglass() {
        Minecraft minecraft = Minecraft.func_71410_x();
        if (minecraft.field_71439_g == null || !minecraft.field_71439_g.func_184587_cr()) {
            return false;
        }
        ItemStack active = minecraft.field_71439_g.func_184607_cu();
        return !active.func_190926_b() && active.func_77973_b() == FFDItems.SPYGLASS;
    }

    private static int findBiomeLine(List<String> lines) {
        for (int index = 0; index < lines.size(); ++index) {
            String line = lines.get(index);
            if (line == null || !line.startsWith("Biome: ")) continue;
            return index;
        }
        return -1;
    }

    private static int waterColor(IBlockState state, IBlockAccess world, BlockPos pos, int tintIndex) {
        if (tintIndex != 0x464644 || world == null || pos == null) {
            return 0xFFFFFF;
        }
        Fluid fluid = WaterloggedBlockApi.getContainedFluid(world, pos);
        if (fluid != null && fluid != FluidRegistry.WATER) {
            int color = world instanceof World ? fluid.getColor((World)world, pos) : fluid.getColor(new FluidStack(fluid, 1000));
            return color & 0xFFFFFF;
        }
        return ModernWaterRendering.getWaterColor(world, pos);
    }

    private static ResourceLocation id(String path) {
        return new ResourceLocation("farmers_future_delight", path);
    }

    static {
        FROZEN_ROTATIONS = new IdentityHashMap<EntityLivingBase, float[]>();
        HORSE_ARMOR_RENDERERS = new WeakHashMap();
        IRON_GOLEM_CRACK_RENDERERS = new WeakHashMap();
        ILLAGER_HEAD_RENDERERS = new WeakHashMap();
    }
}

