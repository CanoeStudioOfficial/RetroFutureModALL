/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.launchwrapper.IClassTransformer
 *  net.minecraftforge.fml.common.asm.transformers.deobf.FMLDeobfuscatingRemapper
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.objectweb.asm.ClassReader
 *  org.objectweb.asm.ClassVisitor
 *  org.objectweb.asm.ClassWriter
 *  org.objectweb.asm.MethodVisitor
 *  org.objectweb.asm.Opcodes
 *  org.objectweb.asm.Type
 *  org.objectweb.asm.tree.AbstractInsnNode
 *  org.objectweb.asm.tree.AnnotationNode
 *  org.objectweb.asm.tree.ClassNode
 *  org.objectweb.asm.tree.FieldInsnNode
 *  org.objectweb.asm.tree.FieldNode
 *  org.objectweb.asm.tree.FrameNode
 *  org.objectweb.asm.tree.IincInsnNode
 *  org.objectweb.asm.tree.InsnList
 *  org.objectweb.asm.tree.InsnNode
 *  org.objectweb.asm.tree.IntInsnNode
 *  org.objectweb.asm.tree.JumpInsnNode
 *  org.objectweb.asm.tree.LabelNode
 *  org.objectweb.asm.tree.LdcInsnNode
 *  org.objectweb.asm.tree.LineNumberNode
 *  org.objectweb.asm.tree.MethodInsnNode
 *  org.objectweb.asm.tree.MethodNode
 *  org.objectweb.asm.tree.TableSwitchInsnNode
 *  org.objectweb.asm.tree.TryCatchBlockNode
 *  org.objectweb.asm.tree.TypeInsnNode
 *  org.objectweb.asm.tree.VarInsnNode
 */
package xy177.farmersfuturedelight.core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.launchwrapper.IClassTransformer;
import net.minecraftforge.fml.common.asm.transformers.deobf.FMLDeobfuscatingRemapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.IincInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.IntInsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.LineNumberNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TableSwitchInsnNode;
import org.objectweb.asm.tree.TryCatchBlockNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.FFDLodestoneCompass;
import xy177.farmersfuturedelight.common.registry.FFDRawOreDropHooks;
import xy177.farmersfuturedelight.common.worldgen.FFDMineshaftHooks;
import xy177.farmersfuturedelight.core.FFDAgeLockTransformer;
import xy177.farmersfuturedelight.core.FFDArchaeologyTransformer;
import xy177.farmersfuturedelight.core.FFDBedHooks;
import xy177.farmersfuturedelight.core.FFDBraveryClientTransformer;
import xy177.farmersfuturedelight.core.FFDBraveryTransformer;
import xy177.farmersfuturedelight.core.FFDClientHeightHooks;
import xy177.farmersfuturedelight.core.FFDCoreCompat;
import xy177.farmersfuturedelight.core.FFDEnderPearlTransformer;
import xy177.farmersfuturedelight.core.FFDGameplayHooks;
import xy177.farmersfuturedelight.core.FFDHeightHooks;
import xy177.farmersfuturedelight.core.FFDHorseSoundTransformer;
import xy177.farmersfuturedelight.core.FFDNetherUpdateTransformer;
import xy177.farmersfuturedelight.core.FFDNuclearHeightTransformer;
import xy177.farmersfuturedelight.core.FFDOcelotSoundTransformer;
import xy177.farmersfuturedelight.core.FFDPulsarHooks;
import xy177.farmersfuturedelight.core.FFDRenderGlobalAccess;
import xy177.farmersfuturedelight.core.FFDTrailsRulesTransformer;
import xy177.farmersfuturedelight.core.FFDTreeGenerationTransformer;
import xy177.farmersfuturedelight.core.FFDViewFrustumAccess;
import xy177.farmersfuturedelight.core.FFDWeather2CompatHooks;

public final class FFDHeightTransformer
implements IClassTransformer {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Height Core");
    private static final String HOOKS = Type.getInternalName(FFDHeightHooks.class);
    private static final String GAMEPLAY_HOOKS = Type.getInternalName(FFDGameplayHooks.class);
    private static final String TRAILS_RULES = "xy177/farmersfuturedelight/core/FFDTrailsRules";
    private static final String FIREWORK_HOOKS = "xy177/farmersfuturedelight/core/FFDFireworkHooks";
    private static final String CROSSBOW_ARROW_HOOKS = "xy177/farmersfuturedelight/core/FFDCrossbowArrowHooks";
    private static final String SQUID_AGE_HOOKS = "xy177/farmersfuturedelight/core/FFDSquidAgeHooks";
    private static final String SQUID_BEHAVIOR_HOOKS = "xy177/farmersfuturedelight/core/FFDSquidBehaviorHooks";
    private static final String CLIENT_HOOKS = Type.getInternalName(FFDClientHeightHooks.class);
    private static final String CLIENT_SWIMMING_HOOKS = "xy177/farmersfuturedelight/client/FFDClientSwimmingHooks";
    private static final String MO_BENDS_COMPAT = "xy177/farmersfuturedelight/client/FFDMoBendsCompat";
    private static final String CLIENT_OPTIONS = "xy177/farmersfuturedelight/client/FFDClientOptions";
    private static final String CLIENT_BUBBLE_COLUMN_HOOKS = "xy177/farmersfuturedelight/client/FFDClientBubbleColumnHooks";
    private static final String COMPOSTER_HOOKS = "xy177/farmersfuturedelight/client/FFDComposterClientHooks";
    private static final String PULSAR_HOOKS = Type.getInternalName(FFDPulsarHooks.class);
    private static final String MINESHAFT_HOOKS = Type.getInternalName(FFDMineshaftHooks.class);
    private static final String WEATHER2_HOOKS = Type.getInternalName(FFDWeather2CompatHooks.class);
    private static final String RAW_ORE_DROP_HOOKS = Type.getInternalName(FFDRawOreDropHooks.class);
    private static final String VIEW_FRUSTUM_ACCESS = Type.getInternalName(FFDViewFrustumAccess.class);
    private static final String RENDER_GLOBAL_ACCESS = Type.getInternalName(FFDRenderGlobalAccess.class);
    private static final String CONFIG = Type.getInternalName(FFDConfig.class);
    private static final String STORAGE = "net/minecraft/world/chunk/storage/ExtendedBlockStorage";
    private static final String CAVE_BIOMES_EXTENDED_WORLD_TYPE = "net/celestiald/cavebiomes/api/IExtendedHeightWorldType";
    private static final boolean CAVE_BIOMES_HEIGHT_CORE = FFDCoreCompat.isCaveBiomesApiPresent();
    private static final boolean DEPTHS_UPDATE_HEIGHT_CORE = FFDCoreCompat.isDepthsUpdateHeightCorePresent();
    private static final boolean CAVES_NOT_CLIFFS = FFDCoreCompat.isCavesNotCliffsPresent();
    private static final Set<String> WORLD_CLASS = FFDHeightTransformer.names("net.minecraft.world.World");
    private static final Set<String> DYNAMIC_LIGHTS_CLASS = FFDHeightTransformer.names("atomicstryker.dynamiclights.client.DynamicLights");
    private static final Set<String> COMMAND_BASE_CLASS = FFDHeightTransformer.names("net.minecraft.command.CommandBase");
    private static final Set<String> HEIGHT_BOUNDED_COMMAND_CLASSES = FFDHeightTransformer.names("net.minecraft.command.CommandFill", "net.minecraft.command.CommandClone", "net.minecraft.command.CommandCompare");
    private static final Set<String> WORLD_PROVIDER_CLASS = FFDHeightTransformer.names("net.minecraft.world.WorldProvider");
    private static final Set<String> WORLD_SERVER_CLASS = FFDHeightTransformer.names("net.minecraft.world.WorldServer");
    private static final Set<String> WORLD_ENTITY_SPAWNER_CLASS = FFDHeightTransformer.names("net.minecraft.world.WorldEntitySpawner");
    private static final Set<String> BLOCK_CLASS = FFDHeightTransformer.names("net.minecraft.block.Block");
    private static final Set<String> BLOCK_FENCE_CLASS = FFDHeightTransformer.names("net.minecraft.block.BlockFence");
    private static final Set<String> ITEM_BLOCK_CLASS = FFDHeightTransformer.names("net.minecraft.item.ItemBlock");
    private static final Set<String> BLOCK_STATE_CONTAINER_CLASS = FFDHeightTransformer.names("net.minecraft.block.state.BlockStateContainer");
    private static final Set<String> STATE_MAPPER_BASE_CLASS = FFDHeightTransformer.names("net.minecraft.client.renderer.block.statemap.StateMapperBase");
    private static final Set<String> BLOCK_PISTON_BASE_CLASS = FFDHeightTransformer.names("net.minecraft.block.BlockPistonBase");
    private static final Set<String> BLOCK_PISTON_STRUCTURE_HELPER_CLASS = FFDHeightTransformer.names("net.minecraft.block.state.BlockPistonStructureHelper");
    private static final Set<String> TILE_ENTITY_PISTON_CLASS = FFDHeightTransformer.names("net.minecraft.tileentity.TileEntityPiston");
    private static final Set<String> BLOCK_FALLING_CLASS = FFDHeightTransformer.names("net.minecraft.block.BlockFalling");
    private static final Set<String> BLOCK_DRAGON_EGG_CLASS = FFDHeightTransformer.names("net.minecraft.block.BlockDragonEgg");
    private static final Set<String> BLOCK_PORTAL_CLASS = FFDHeightTransformer.names("net.minecraft.block.BlockPortal");
    private static final Set<String> BLOCK_PORTAL_SIZE_CLASS = FFDHeightTransformer.names("net.minecraft.block.BlockPortal$Size");
    private static final Set<String> BLOCK_MUSHROOM_CLASS = FFDHeightTransformer.names("net.minecraft.block.BlockMushroom");
    private static final Set<String> BLOCK_LILY_PAD_CLASS = FFDHeightTransformer.names("net.minecraft.block.BlockLilyPad");
    private static final Set<String> BLOCK_GRASS_CLASS = FFDHeightTransformer.names("net.minecraft.block.BlockGrass");
    private static final Set<String> BLOCK_FARMLAND_CLASS = FFDHeightTransformer.names("net.minecraft.block.BlockFarmland");
    private static final Set<String> SNOWY_GROUND_CLASS = FFDHeightTransformer.names("net.minecraft.block.BlockDirt", "net.minecraft.block.BlockMycelium");
    private static final Set<String> ITEM_DYE_CLASS = FFDHeightTransformer.names("net.minecraft.item.ItemDye");
    private static final Set<String> ITEM_SEEDS_CLASS = FFDHeightTransformer.names("net.minecraft.item.ItemSeeds", "net.minecraft.item.ItemSeedFood");
    private static final Set<String> BLOCK_LIQUID_CLASS = FFDHeightTransformer.names("net.minecraft.block.BlockLiquid");
    private static final Set<String> BLOCK_DYNAMIC_LIQUID_CLASS = FFDHeightTransformer.names("net.minecraft.block.BlockDynamicLiquid");
    private static final Set<String> BLOCK_STATIC_LIQUID_CLASS = FFDHeightTransformer.names("net.minecraft.block.BlockStaticLiquid");
    private static final Set<String> FORGE_BLOCK_FLUID_BASE_CLASS = FFDHeightTransformer.names("net.minecraftforge.fluids.BlockFluidBase");
    private static final Set<String> FORGE_BLOCK_FLUID_CLASSIC_CLASS = FFDHeightTransformer.names("net.minecraftforge.fluids.BlockFluidClassic");
    private static final Set<String> BLOCK_FLUID_RENDERER_CLASS = FFDHeightTransformer.names("net.minecraft.client.renderer.BlockFluidRenderer");
    private static final Set<String> BLOCK_RENDERER_DISPATCHER_CLASS = FFDHeightTransformer.names("net.minecraft.client.renderer.BlockRendererDispatcher");
    private static final Set<String> FLUIDLOGGED_FLUID_STATE_CLASS = FFDHeightTransformer.names("git.jbredwards.fluidlogged_api.api.util.FluidState");
    private static final Set<String> BLOCK_CHORUS_FLOWER_CLASS = FFDHeightTransformer.names("net.minecraft.block.BlockChorusFlower");
    private static final Set<String> EXPLOSION_CLASS = FFDHeightTransformer.names("net.minecraft.world.Explosion");
    private static final Set<String> PATH_NAVIGATE_GROUND_CLASS = FFDHeightTransformer.names("net.minecraft.pathfinding.PathNavigateGround");
    private static final Set<String> PATH_FINDER_CLASS = FFDHeightTransformer.names("net.minecraft.pathfinding.PathFinder");
    private static final Set<String> WALK_NODE_PROCESSOR_CLASS = FFDHeightTransformer.names("net.minecraft.pathfinding.WalkNodeProcessor");
    private static final Set<String> ENTITY_LIVING_BASE_CLASS = FFDHeightTransformer.names("net.minecraft.entity.EntityLivingBase");
    private static final Set<String> ENTITY_PLAYER_CLASS = FFDHeightTransformer.names("net.minecraft.entity.player.EntityPlayer");
    private static final Set<String> ENTITY_PLAYER_SP_CLASS = FFDHeightTransformer.names("net.minecraft.client.entity.EntityPlayerSP");
    private static final Set<String> MOVEMENT_INPUT_CLASS = FFDHeightTransformer.names("net.minecraft.util.MovementInputFromOptions");
    private static final Set<String> GUI_NEW_CHAT_CLASS = FFDHeightTransformer.names("net.minecraft.client.gui.GuiNewChat");
    private static final Set<String> GUI_INGAME_CLASS = FFDHeightTransformer.names("net.minecraft.client.gui.GuiIngame");
    private static final Set<String> ENTITY_RENDERER_CLASS = FFDHeightTransformer.names("net.minecraft.client.renderer.EntityRenderer");
    private static final Set<String> MODEL_BIPED_CLASS = FFDHeightTransformer.names("net.minecraft.client.model.ModelBiped");
    private static final Set<String> RENDER_PLAYER_CLASS = FFDHeightTransformer.names("net.minecraft.client.renderer.entity.RenderPlayer");
    private static final Set<String> LAYER_HELD_ITEM_CLASS = FFDHeightTransformer.names("net.minecraft.client.renderer.entity.layers.LayerHeldItem");
    private static final Set<String> ENTITY_BAT_CLASS = FFDHeightTransformer.names("net.minecraft.entity.passive.EntityBat");
    private static final Set<String> ENTITY_SHULKER_CLASS = FFDHeightTransformer.names("net.minecraft.entity.monster.EntityShulker");
    private static final Set<String> ENTITY_ARROW_CLASS = FFDHeightTransformer.names("net.minecraft.entity.projectile.EntityArrow");
    private static final Set<String> ITEM_ARROW_CLASS = FFDHeightTransformer.names("net.minecraft.item.ItemArrow");
    private static final Set<String> ENTITY_XP_ORB_CLASS = FFDHeightTransformer.names("net.minecraft.entity.item.EntityXPOrb");
    private static final Set<String> CHUNK_CLASS = FFDHeightTransformer.names("net.minecraft.world.chunk.Chunk");
    private static final Set<String> EMPTY_CHUNK_CLASS = FFDHeightTransformer.names("net.minecraft.world.chunk.EmptyChunk");
    private static final Set<String> ENTITY_CLASS = FFDHeightTransformer.names("net.minecraft.entity.Entity");
    private static final Set<String> BOAT_CLASS = FFDHeightTransformer.names("net.minecraft.entity.item.EntityBoat");
    private static final Set<String> RENDER_BOAT_CLASS = FFDHeightTransformer.names("net.minecraft.client.renderer.entity.RenderBoat");
    private static final Set<String> RENDER_MOOSHROOM_CLASS = FFDHeightTransformer.names("net.minecraft.client.renderer.entity.RenderMooshroom", "net.minecraft.client.renderer.entity.layers.LayerMooshroomMushroom");
    private static final Set<String> MINECART_CLASS = FFDHeightTransformer.names("net.minecraft.entity.item.EntityMinecart");
    private static final Set<String> FALLING_BLOCK_CLASS = FFDHeightTransformer.names("net.minecraft.entity.item.EntityFallingBlock");
    private static final Set<String> REALISTIC_PHYSICS_CHUNK_CLASS = FFDHeightTransformer.names("xbigellx.realisticphysics.internal.level.chunk.RPChunk");
    private static final Set<String> REALISTIC_PHYSICS_LEVEL_CLASS = FFDHeightTransformer.names("xbigellx.realisticphysics.internal.level.RPLevel");
    private static final Set<String> REALISTIC_PHYSICS_QUEUE_CLASS = FFDHeightTransformer.names("xbigellx.realisticphysics.internal.util.PriorityChunkQueue");
    private static final Set<String> REALISTIC_PHYSICS_TASK_CLASS = FFDHeightTransformer.names("xbigellx.rbp.internal.physics.task.BlockPhysicsTask");
    private static final Set<String> REALISTIC_PHYSICS_SCHEDULER_CLASS = FFDHeightTransformer.names("xbigellx.rbp.internal.physics.BlockOperationScheduler");
    private static final Set<String> CAULDRON_CLASS = FFDHeightTransformer.names("net.minecraft.block.BlockCauldron");
    private static final Set<String> JUKEBOX_CLASS = FFDHeightTransformer.names("net.minecraft.block.BlockJukebox");
    private static final Set<String> COMPASS_BASE_ITEM_CLASS = FFDHeightTransformer.names("net.minecraft.item.Item");
    private static final Set<String> BEACON_TILE_ENTITY_CLASS = FFDHeightTransformer.names("net.minecraft.tileentity.TileEntityBeacon");
    private static final Set<String> PLAYER_MP_CLASS = FFDHeightTransformer.names("net.minecraft.entity.player.EntityPlayerMP");
    private static final Set<String> PLAYER_LIST_CLASS = FFDHeightTransformer.names("net.minecraft.server.management.PlayerList");
    private static final Set<String> TELEPORTER_CLASS = FFDHeightTransformer.names("net.minecraft.world.Teleporter");
    private static final Set<String> CHUNK_CACHE_CLASS = FFDHeightTransformer.names("net.minecraft.world.ChunkCache");
    private static final Set<String> ANVIL_CLASS = FFDHeightTransformer.names("net.minecraft.world.chunk.storage.AnvilChunkLoader");
    private static final Set<String> CHUNK_PACKET_CLASS = FFDHeightTransformer.names("net.minecraft.network.play.server.SPacketChunkData");
    private static final Set<String> NET_HANDLER_PLAY_SERVER_CLASS = FFDHeightTransformer.names("net.minecraft.network.NetHandlerPlayServer");
    private static final Set<String> VIEW_FRUSTUM_CLASS = FFDHeightTransformer.names("net.minecraft.client.renderer.ViewFrustum");
    private static final Set<String> RENDER_GLOBAL_CLASS = FFDHeightTransformer.names("net.minecraft.client.renderer.RenderGlobal");
    private static final Set<String> RENDER_CHUNK_CLASS = FFDHeightTransformer.names("net.minecraft.client.renderer.chunk.RenderChunk");
    private static final Set<String> MINECRAFT_CLIENT_CLASS = FFDHeightTransformer.names("net.minecraft.client.Minecraft");
    private static final Set<String> GUI_SCREEN_BOOK_CLASS = FFDHeightTransformer.names("net.minecraft.client.gui.GuiScreenBook");
    private static final Set<String> OPTIFINE_RENDER_CHUNK_UTILS_CLASS = FFDHeightTransformer.names("net.optifine.util.RenderChunkUtils");
    private static final Set<String> OPTIFINE_SHADER_VERTEX_BUILDER_CLASS = FFDHeightTransformer.names("net.optifine.shaders.SVertexBuilder");
    private static final Set<String> OPTIFINE_CLEAR_WATER_CLASS = FFDHeightTransformer.names("net.optifine.ClearWater");
    private static final Set<String> HWYLA_BLOCK_HUD_CLASSES = FFDHeightTransformer.names("mcp.mobius.waila.addons.core.HUDHandlerBlocks");
    private static final Set<String> PLAYER_CHUNK_ENTRY_CLASS = FFDHeightTransformer.names("net.minecraft.server.management.PlayerChunkMapEntry");
    private static final Set<String> PLAYER_CHUNK_MAP_CLASS = FFDHeightTransformer.names("net.minecraft.server.management.PlayerChunkMap");
    private static final Set<String> STRONGHOLD_GENERATOR_CLASS = FFDHeightTransformer.names("net.minecraft.world.gen.structure.MapGenStronghold");
    private static final Set<String> MULTI_BLOCK_PACKET_CLASS = FFDHeightTransformer.names("net.minecraft.network.play.server.SPacketMultiBlockChange");
    private static final Set<String> MULTI_BLOCK_DATA_CLASS = FFDHeightTransformer.names("net.minecraft.network.play.server.SPacketMultiBlockChange$BlockUpdateData");
    private static final Set<String> STRUCTURE_START_CLASS = FFDHeightTransformer.names("net.minecraft.world.gen.structure.StructureStart");
    private static final Set<String> ANCIENT_WARFARE_BUILDER_CLASSES = FFDHeightTransformer.names("net.shadowmage.ancientwarfare.structure.template.build.StructureBuilder");
    private static final Set<String> ANCIENT_WARFARE_WORLD_STRUCTURE_GENERATOR_CLASSES = FFDHeightTransformer.names("net.shadowmage.ancientwarfare.structure.worldgen.WorldStructureGenerator");
    private static final Set<String> ANCIENT_WARFARE_SMOOTHING_MATRIX_CLASSES = FFDHeightTransformer.names("net.shadowmage.ancientwarfare.structure.template.build.validation.border.SmoothingMatrix");
    private static final Set<String> ANCIENT_WARFARE_QUARRY_CLASSES = FFDHeightTransformer.names("net.shadowmage.ancientwarfare.automation.tile.worksite.WorkSiteQuarry");
    private static final Set<String> MINER_GOLEMS_MINER_AI_CLASSES = FFDHeightTransformer.names("wolforce.minergolems.entities.ai.MinerAI_7_FindAndBreakBlock");
    private static final Set<String> ICE_AND_FIRE_WORLDGEN_EVENTS_CLASSES = FFDHeightTransformer.names("com.github.alexthe666.iceandfire.event.WorldGenEvents");
    private static final Set<String> DEEPER_DEPTHS_STRUCTURE_GENERATOR_CLASSES = FFDHeightTransformer.names("com.deeperdepths.common.world.chambers.WorldGenTrialChambers", "com.deeperdepths.common.world.ancient_cities.WorldGenAncientCities");
    private static final Set<String> FORGE_HOOKS_CLIENT_CLASS = FFDHeightTransformer.names("net.minecraftforge.client.ForgeHooksClient");
    private static final Set<String> OPTIMIZED_WORLD_RENDERER_CLASSES = FFDHeightTransformer.names("org.taumc.celeritas.impl.render.terrain.CeleritasWorldRenderer", "com.dhj.actinium.render.terrain.ActiniumWorldRenderer");
    private static final Set<String> OPTIMIZED_SECTION_MANAGER_CLASSES = FFDHeightTransformer.names("org.taumc.celeritas.impl.render.terrain.VintageRenderSectionManager", "com.dhj.actinium.render.terrain.VintageRenderSectionManager");
    private static final Set<String> OPTIMIZED_WORLD_SLICE_CLASSES = FFDHeightTransformer.names("org.taumc.celeritas.impl.world.WorldSlice", "com.dhj.actinium.world.WorldSlice");
    private static final Set<String> OPTIMIZED_CLONED_SECTION_CLASSES = FFDHeightTransformer.names("org.taumc.celeritas.impl.world.cloned.ClonedChunkSection", "com.dhj.actinium.world.cloned.ClonedChunkSection");
    private static final Set<String> PULSAR_WORLD_UTIL_CLASSES = FFDHeightTransformer.names("com.sumirelabs.pulsar.util.WorldUtil");
    private static final Set<String> VINTAGE_FIX_CHUNK_MIXIN_CLASSES = FFDHeightTransformer.names("org.embeddedt.vintagefix.mixin.chunk_access.ChunkMixin");
    private static final Set<String> STELLAR_CORE_WORLD_POS_MIXIN_CLASSES = FFDHeightTransformer.names("github.kasuminova.stellarcore.mixin.minecraft.world_pos_judgement.MixinWorld");
    private static final Set<String> NOTHIRIUM_WORLD_UTIL_CLASSES = FFDHeightTransformer.names("meldexun.nothirium.mc.util.WorldUtil");
    private static final Set<String> NOTHIRIUM_RENDER_CHUNK_CLASSES = FFDHeightTransformer.names("meldexun.nothirium.mc.renderer.chunk.RenderChunk");
    private static final Set<String> NOTHIRIUM_RENDER_MANAGER_CLASSES = FFDHeightTransformer.names("meldexun.nothirium.mc.renderer.ChunkRenderManager");
    private static final Set<String> NOTHIRIUM_COMPILE_TASK_CLASSES = FFDHeightTransformer.names("meldexun.nothirium.mc.renderer.chunk.RenderChunkTaskCompile");
    private static final Set<String> NOTHIRIUM_VERTICAL_DIRECTION_CLASSES = FFDHeightTransformer.names("meldexun.nothirium.util.Direction$1", "meldexun.nothirium.util.Direction$2");
    private static final Set<String> DISTANT_HORIZONS_CHUNK_WRAPPER_CLASSES = FFDHeightTransformer.names("com.seibel.distanthorizons.common.wrappers.chunk.ChunkWrapper");
    private static final Set<String> DISTANT_HORIZONS_LEVEL_WRAPPER_CLASSES = FFDHeightTransformer.names("com.seibel.distanthorizons.common.wrappers.world.ClientLevelWrapper", "com.seibel.distanthorizons.common.wrappers.world.ServerLevelWrapper");
    private static final Set<String> NETHER_API_CHUNK_GENERATOR_CLASSES = FFDHeightTransformer.names("git.jbredwards.nether_api.mod.common.world.gen.ChunkGeneratorNether");
    private static final Set<String> WEATHER2_STORM_CLASSES = FFDHeightTransformer.names("weather2.weathersystem.storm.StormObject");
    private static final Set<String> YUNG_MINESHAFT_PIECE_CLASSES = FFDHeightTransformer.names("com.yungnickyoung.minecraft.bettermineshafts.world.generator.pieces.MineshaftPiece");
    private static final Set<String> DEADLY_WORLD_CONFIG_PROPERTY_CLASSES = FFDHeightTransformer.names("fathertoast.deadlyworld.config.Config$PropertyCategory");
    private static final Set<String> DEADLY_WORLD_FEATURE_GENERATOR_CLASSES = FFDHeightTransformer.names("fathertoast.deadlyworld.featuregen.FeatureGenerator");
    private static final Set<String> DEADLY_WORLD_FLOOR_FEATURE_CLASSES = FFDHeightTransformer.names("fathertoast.deadlyworld.featuregen.WorldGenFloorFeature");
    private static final Set<String> DEADLY_WORLD_ORE_GENERATOR_CLASSES = FFDHeightTransformer.names("fathertoast.deadlyworld.oregen.OreGenerator");
    private static final Set<String> CORPSE_ENTITY_CLASSES = FFDHeightTransformer.names("de.maxhenkel.corpse.entities.EntityCorpse");
    private static final Set<String> LYCANITES_RANDOM_SPAWN_LOCATION_CLASSES = FFDHeightTransformer.names("com.lycanitesmobs.core.spawner.location.RandomSpawnLocation");
    private static final Set<String> LYCANITES_BLOCK_SPAWN_LOCATION_CLASSES = FFDHeightTransformer.names("com.lycanitesmobs.core.spawner.location.BlockSpawnLocation");
    private static final Set<String> FORGIVING_VOID_CLASSES = FFDHeightTransformer.names("net.blay09.mods.forgivingvoid.ForgivingVoid");
    private static final Set<String> UNFORGIVING_VOID_CLASSES = FFDHeightTransformer.names("the_fireplace.unforgivingvoid.UnforgivingVoid");
    private static final Set<String> TAIGA_GENERATOR_CLASSES = FFDHeightTransformer.names("com.sosnitzka.taiga.util.Generator");
    private static final Set<String> HBM_BEDROCK_ORE_CLASSES = FFDHeightTransformer.names("com.hbm.world.feature.BedrockOre");
    private static final Set<String> HBM_BEDROCK_OIL_CLASSES = FFDHeightTransformer.names("com.hbm.world.feature.BedrockOilDeposit");
    private static final Map<String, String> PULSAR_DEV_MIXIN_TARGETS = FFDHeightTransformer.pulsarDevMixinTargets();
    private static final Map<String, String> PULSAR_DEV_METHOD_NAMES = FFDHeightTransformer.pulsarDevMethodNames();
    private static final Map<String, String> PULSAR_DEV_FIELD_NAMES = FFDHeightTransformer.pulsarDevFieldNames();
    private static final Map<String, String> PULSAR_DEV_CLASS_METHOD_NAMES = FFDHeightTransformer.pulsarDevClassMethodNames();
    private static final Map<String, String> PULSAR_DEV_CLASS_FIELD_NAMES = FFDHeightTransformer.pulsarDevClassFieldNames();
    private static final Set<String> XAERO_WRITER_CLASSES = FFDHeightTransformer.names("xaero.common.minimap.write.MinimapWriter", "xaero.map.MapWriter");
    private static final Set<String> XAERO_CAVE_START_CLASSES = FFDHeightTransformer.names("xaero.map.misc.CaveStartCalculator");
    private static final Set<String> XAERO_MAP_PROCESSOR_CLASSES = FFDHeightTransformer.names("xaero.map.MapProcessor");
    private static final Set<String> XAERO_WORLD_DATA_READER_CLASSES = FFDHeightTransformer.names("xaero.map.file.worldsave.WorldDataReader");
    private static final Set<String> XAERO_MAP_SAVE_LOAD_CLASSES = FFDHeightTransformer.names("xaero.map.file.MapSaveLoad");
    private static final Set<String> XAERO_MINIMAP_TILE_CLASSES = FFDHeightTransformer.names("xaero.common.minimap.region.MinimapTile");
    private static final Set<String> XAERO_MAP_TILE_CHUNK_CLASSES = FFDHeightTransformer.names("xaero.map.region.MapTileChunk");
    private static final Set<String> XAERO_MAP_BLOCK_CLASSES = FFDHeightTransformer.names("xaero.map.region.MapBlock");
    private static final Set<String> XAERO_CAVE_OPTIONS_CLASSES = FFDHeightTransformer.names("xaero.map.gui.GuiCaveModeOptions");
    private static final Set<String> VOXELMAP_MAP_CLASSES = FFDHeightTransformer.names("com.mamiyaotaru.voxelmap.Map");
    private static final Set<String> VOXELMAP_DATA_CLASSES = FFDHeightTransformer.names("com.mamiyaotaru.voxelmap.persistent.CompressibleMapData");
    private static final Set<String> VOXELMAP_WAYPOINT_GUI_CLASSES = FFDHeightTransformer.names("com.mamiyaotaru.voxelmap.gui.GuiWaypoints");
    private static final Set<String> VOXELMAP_PERSISTENT_GUI_CLASSES = FFDHeightTransformer.names("com.mamiyaotaru.voxelmap.persistent.GuiPersistentMap");
    private static final Set<String> VOXELMAP_COMMAND_CLASSES = FFDHeightTransformer.names("com.mamiyaotaru.voxelmap.util.CommandUtils");
    private static final Set<String> FFD_WORLD_TYPE_CLASS = FFDHeightTransformer.names("xy177.farmersfuturedelight.common.world.WorldTypeExtended");
    private static final Set<String> CAVE_BIOMES_OWNED_HEIGHT_CLASSES = FFDHeightTransformer.names("net.minecraft.world.World", "net.minecraft.command.CommandBase", "net.minecraft.command.CommandFill", "net.minecraft.command.CommandClone", "net.minecraft.command.CommandCompare", "net.minecraft.world.WorldEntitySpawner", "net.minecraft.world.chunk.Chunk", "net.minecraft.entity.Entity", "net.minecraft.entity.item.EntityMinecart", "net.minecraft.entity.item.EntityFallingBlock", "net.minecraft.entity.player.EntityPlayerMP", "net.minecraft.server.management.PlayerList", "net.minecraft.world.Teleporter", "net.minecraft.world.ChunkCache", "net.minecraft.world.chunk.storage.AnvilChunkLoader", "net.minecraft.network.play.server.SPacketChunkData", "net.minecraft.client.renderer.ViewFrustum", "net.minecraft.client.renderer.RenderGlobal", "net.minecraft.server.management.PlayerChunkMapEntry", "net.minecraft.network.play.server.SPacketMultiBlockChange", "net.minecraft.network.play.server.SPacketMultiBlockChange$BlockUpdateData");
    private static final Set<String> DEPTHS_UPDATE_OWNED_HEIGHT_CLASSES = FFDHeightTransformer.names("net.minecraft.world.World", "net.minecraft.world.WorldEntitySpawner", "net.minecraft.entity.Entity", "net.minecraft.entity.item.EntityFallingBlock", "net.minecraft.world.ChunkCache", "net.minecraft.world.chunk.storage.AnvilChunkLoader", "net.minecraft.network.play.server.SPacketChunkData", "net.minecraft.client.renderer.ViewFrustum", "net.minecraft.client.renderer.RenderGlobal", "net.minecraft.server.management.PlayerChunkMapEntry", "net.minecraft.network.play.server.SPacketMultiBlockChange", "net.minecraft.network.play.server.SPacketMultiBlockChange$BlockUpdateData");

    private static Set<String> names(String ... names) {
        return new HashSet<String>(Arrays.asList(names));
    }

    private static Map<String, String> pulsarDevMixinTargets() {
        HashMap<String, String> result = new HashMap<String, String>();
        result.put("com.sumirelabs.pulsar.mixin.MixinBlockFaceLight", "net/minecraft/block/Block");
        result.put("com.sumirelabs.pulsar.mixin.MixinBlockModelRendererLight", "net/minecraft/client/renderer/BlockModelRenderer");
        result.put("com.sumirelabs.pulsar.mixin.MixinBlockRenderLight", "net/minecraft/block/Block");
        result.put("com.sumirelabs.pulsar.mixin.MixinBlockSlabFaceLight", "net/minecraft/block/BlockSlab");
        result.put("com.sumirelabs.pulsar.mixin.MixinBlockStairsFaceLight", "net/minecraft/block/BlockStairs");
        result.put("com.sumirelabs.pulsar.mixin.MixinBlockStateImplementation", "net/minecraft/block/state/BlockStateContainer$StateImplementation");
        result.put("com.sumirelabs.pulsar.mixin.MixinCeleritasWorldSlice", "org/taumc/celeritas/impl/world/WorldSlice");
        result.put("com.sumirelabs.pulsar.mixin.MixinChunk", "net/minecraft/world/chunk/Chunk");
        result.put("com.sumirelabs.pulsar.mixin.MixinChunkCacheRenderLight", "net/minecraft/world/ChunkCache");
        result.put("com.sumirelabs.pulsar.mixin.MixinChunkSectionChanges", "net/minecraft/world/chunk/Chunk");
        result.put("com.sumirelabs.pulsar.mixin.MixinChunkVanillaLighting", "net/minecraft/world/chunk/Chunk");
        result.put("com.sumirelabs.pulsar.mixin.MixinPlayerChunkMapEntry", "net/minecraft/server/management/PlayerChunkMapEntry");
        result.put("com.sumirelabs.pulsar.mixin.MixinRenderJSONPaintingLight", "git/jbredwards/jsonpaintings/mod/client/RenderJSONPainting");
        result.put("com.sumirelabs.pulsar.mixin.MixinRenderPaintingLight", "net/minecraft/client/renderer/entity/RenderPainting");
        result.put("com.sumirelabs.pulsar.mixin.MixinSPacketChunkData", "net/minecraft/network/play/server/SPacketChunkData");
        result.put("com.sumirelabs.pulsar.mixin.MixinWorld", "net/minecraft/world/World");
        result.put("com.sumirelabs.pulsar.mixin.MixinWorldEntitySpawner", "net/minecraft/world/WorldEntitySpawner");
        result.put("com.sumirelabs.pulsar.mixin.MixinWorldRenderLight", "net/minecraft/world/World");
        result.put("com.sumirelabs.pulsar.mixin.MixinWorldServer", "net/minecraft/world/WorldServer");
        return result;
    }

    private static Map<String, String> pulsarDevMethodNames() {
        HashMap<String, String> result = new HashMap<String, String>();
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/block/Block", "getPackedLightmapCoords", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)I", "func_185484_c");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/block/Block", "getAmbientOcclusionLightValue", "(Lnet/minecraft/block/state/IBlockState;)F", "func_185485_f");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/chunk/Chunk", "getBlockStorageArray", "()[Lnet/minecraft/world/chunk/storage/ExtendedBlockStorage;", "func_76587_i");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/chunk/Chunk", "getLightFor", "(Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I", "func_177413_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/chunk/Chunk", "onLoad", "()V", "func_76631_c");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/chunk/Chunk", "onUnload", "()V", "func_76623_d");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/chunk/Chunk", "read", "(Lnet/minecraft/network/PacketBuffer;IZ)V", "func_186033_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/chunk/Chunk", "setBlockState", "(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;)Lnet/minecraft/block/state/IBlockState;", "func_177436_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/chunk/Chunk", "getTopFilledSegment", "()I", "func_76625_h");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/chunk/Chunk", "getBlockState", "(III)Lnet/minecraft/block/state/IBlockState;", "func_186032_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/chunk/Chunk", "markDirty", "()V", "func_76630_e");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/chunk/Chunk", "generateSkylightMap", "()V", "func_76603_b");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/chunk/Chunk", "relightBlock", "(III)V", "func_76615_h");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/chunk/Chunk", "recheckGaps", "(Z)V", "func_150803_c");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/chunk/Chunk", "enqueueRelightChecks", "()V", "func_76594_o");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/chunk/Chunk", "checkLight", "()V", "func_150809_p");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/ChunkCache", "getLightFor", "(Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I", "func_175628_b");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/ChunkCache", "getBlockState", "(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;", "func_180495_p");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/ChunkCache", "getLightForExt", "(Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I", "func_175629_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/server/management/PlayerChunkMapEntry", "sendToPlayers", "()Z", "func_187272_b");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/client/renderer/entity/RenderPainting", "renderPainting", "(Lnet/minecraft/entity/item/EntityPainting;IIII)V", "func_77010_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/client/renderer/BufferBuilder", "begin", "(ILnet/minecraft/client/renderer/vertex/VertexFormat;)V", "func_181668_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/client/renderer/BufferBuilder", "pos", "(DDD)Lnet/minecraft/client/renderer/BufferBuilder;", "func_181662_b");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/client/renderer/BufferBuilder", "normal", "(FFF)Lnet/minecraft/client/renderer/BufferBuilder;", "func_181663_c");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/client/renderer/BufferBuilder", "lightmap", "(II)Lnet/minecraft/client/renderer/BufferBuilder;", "func_187314_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/block/state/IBlockState", "getBlock", "()Lnet/minecraft/block/Block;", "func_177230_c");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/block/state/IBlockState", "getValue", "(Lnet/minecraft/block/properties/IProperty;)Ljava/lang/Comparable;", "func_177229_b");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/block/state/IBlockState", "getLightValue", "()I", "func_185906_d");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/block/state/IBlockState", "useNeighborBrightness", "()Z", "func_185916_f");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/block/state/IBlockState", "isBlockNormalCube", "()Z", "func_185898_k");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/block/BlockSlab", "isFullCube", "(Lnet/minecraft/block/state/IBlockState;)Z", "func_149686_d");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/util/EnumFacing", "getAxis", "()Lnet/minecraft/util/EnumFacing$Axis;", "func_176740_k");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/util/EnumFacing", "getXOffset", "()I", "func_82601_c");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/util/EnumFacing", "getYOffset", "()I", "func_96559_d");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/util/EnumFacing", "getZOffset", "()I", "func_82599_e");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/util/math/BlockPos", "getX", "()I", "func_177958_n");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/util/math/BlockPos", "getY", "()I", "func_177956_o");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/util/math/BlockPos", "getZ", "()I", "func_177952_p");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/util/math/BlockPos", "offset", "(Lnet/minecraft/util/EnumFacing;)Lnet/minecraft/util/math/BlockPos;", "func_177972_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/IBlockAccess", "getCombinedLight", "(Lnet/minecraft/util/math/BlockPos;I)I", "func_175626_b");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/World", "markBlocksDirtyVertical", "(IIII)V", "func_72975_g");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/WorldProvider", "hasSkyLight", "()Z", "func_191066_m");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/chunk/Chunk", "getWorld", "()Lnet/minecraft/world/World;", "func_177412_p");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/chunk/NibbleArray", "getData", "()[B", "func_177481_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/chunk/NibbleArray", "set", "(IIII)V", "func_76581_a");
        FFDHeightTransformer.putPulsarMethod(result, STORAGE, "getBlockLight", "()Lnet/minecraft/world/chunk/NibbleArray;", "func_76661_k");
        FFDHeightTransformer.putPulsarMethod(result, STORAGE, "getSkyLight", "()Lnet/minecraft/world/chunk/NibbleArray;", "func_76671_l");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/World", "checkLightFor", "(Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)Z", "func_180500_c");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/World", "getLightFor", "(Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I", "func_175642_b");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/World", "getBlockState", "(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;", "func_180495_p");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/World", "getLightFromNeighborsFor", "(Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I", "func_175705_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/WorldEntitySpawner", "findChunksForSpawning", "(Lnet/minecraft/world/WorldServer;ZZZ)I", "func_77192_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/WorldServer", "tick", "()V", "func_72835_b");
        return result;
    }

    private static Map<String, String> pulsarDevFieldNames() {
        HashMap<String, String> result = new HashMap<String, String>();
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/world/chunk/Chunk", "x", "I", "field_76635_g");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/world/chunk/Chunk", "z", "I", "field_76647_h");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/world/chunk/Chunk", "isLightPopulated", "Z", "field_150814_l");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/world/chunk/Chunk", "isTerrainPopulated", "Z", "field_76646_k");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/world/chunk/Chunk", "heightMap", "[I", "field_76634_f");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/world/chunk/Chunk", "precipitationHeightMap", "[I", "field_76638_b");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/world/chunk/Chunk", "heightMapMinimum", "I", "field_82912_p");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/world/chunk/Chunk", "world", "Lnet/minecraft/world/World;", "field_76637_e");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/server/management/PlayerChunkMapEntry", "chunk", "Lnet/minecraft/world/chunk/Chunk;", "field_187286_f");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/world/WorldEntitySpawner", "eligibleChunksForSpawning", "Ljava/util/Set;", "field_77193_b");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/block/BlockSlab", "HALF", "Lnet/minecraft/block/properties/PropertyEnum;", "field_176554_a");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/block/BlockStairs", "HALF", "Lnet/minecraft/block/properties/PropertyEnum;", "field_176308_b");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/util/EnumFacing", "VALUES", "[Lnet/minecraft/util/EnumFacing;", "field_82609_l");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/util/math/ChunkPos", "x", "I", "field_77276_a");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/util/math/ChunkPos", "z", "I", "field_77275_b");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/world/EnumSkyBlock", "defaultLightValue", "I", "field_77198_c");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/world/World", "isRemote", "Z", "field_72995_K");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/world/World", "provider", "Lnet/minecraft/world/WorldProvider;", "field_73011_w");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/world/chunk/Chunk", "NULL_BLOCK_STORAGE", "Lnet/minecraft/world/chunk/storage/ExtendedBlockStorage;", "field_186036_a");
        return result;
    }

    private static Map<String, String> pulsarDevClassMethodNames() {
        HashMap<String, String> result = new HashMap<String, String>();
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/block/Block", "getDefaultState", "()Lnet/minecraft/block/state/IBlockState;", "func_176223_P");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/block/Block", "getMetaFromState", "(Lnet/minecraft/block/state/IBlockState;)I", "func_176201_c");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/block/Block", "getStateFromMeta", "(I)Lnet/minecraft/block/state/IBlockState;", "func_176203_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/block/state/IBlockState", "getBlock", "()Lnet/minecraft/block/Block;", "func_177230_c");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/block/state/IBlockState", "getLightOpacity", "()I", "func_185891_c");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/block/state/IBlockState", "getLightValue", "()I", "func_185906_d");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/block/state/IBlockState", "isFullCube", "()Z", "func_185917_h");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/client/Minecraft", "getIntegratedServer", "()Lnet/minecraft/server/integrated/IntegratedServer;", "func_71401_C");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/client/Minecraft", "getMinecraft", "()Lnet/minecraft/client/Minecraft;", "func_71410_x");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/client/renderer/vertex/VertexFormat", "addElement", "(Lnet/minecraft/client/renderer/vertex/VertexFormatElement;)Lnet/minecraft/client/renderer/vertex/VertexFormat;", "func_181721_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/command/ICommandSender", "getEntityWorld", "()Lnet/minecraft/world/World;", "func_130014_f_");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/command/ICommandSender", "sendMessage", "(Lnet/minecraft/util/text/ITextComponent;)V", "func_145747_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/nbt/NBTTagCompound", "getByte", "(Ljava/lang/String;)B", "func_74771_c");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/nbt/NBTTagCompound", "getByteArray", "(Ljava/lang/String;)[B", "func_74770_j");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/nbt/NBTTagCompound", "getCompoundTag", "(Ljava/lang/String;)Lnet/minecraft/nbt/NBTTagCompound;", "func_74775_l");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/nbt/NBTTagCompound", "getInteger", "(Ljava/lang/String;)I", "func_74762_e");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/nbt/NBTTagCompound", "getTagList", "(Ljava/lang/String;I)Lnet/minecraft/nbt/NBTTagList;", "func_150295_c");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/nbt/NBTTagCompound", "hasKey", "(Ljava/lang/String;I)Z", "func_150297_b");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/nbt/NBTTagCompound", "setByte", "(Ljava/lang/String;B)V", "func_74774_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/nbt/NBTTagCompound", "setByteArray", "(Ljava/lang/String;[B)V", "func_74773_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/nbt/NBTTagCompound", "setInteger", "(Ljava/lang/String;I)V", "func_74768_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/nbt/NBTTagCompound", "setTag", "(Ljava/lang/String;Lnet/minecraft/nbt/NBTBase;)V", "func_74782_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/nbt/NBTTagList", "appendTag", "(Lnet/minecraft/nbt/NBTBase;)V", "func_74742_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/nbt/NBTTagList", "getCompoundTagAt", "(I)Lnet/minecraft/nbt/NBTTagCompound;", "func_150305_b");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/nbt/NBTTagList", "tagCount", "()I", "func_74745_c");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/server/MinecraftServer", "addScheduledTask", "(Ljava/lang/Runnable;)Lcom/google/common/util/concurrent/ListenableFuture;", "func_152344_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/server/MinecraftServer", "getWorld", "(I)Lnet/minecraft/world/WorldServer;", "func_71218_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/server/management/PlayerChunkMap", "getEntry", "(II)Lnet/minecraft/server/management/PlayerChunkMapEntry;", "func_187301_b");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/server/management/PlayerChunkMapEntry", "sendPacket", "(Lnet/minecraft/network/Packet;)V", "func_187267_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/util/math/BlockPos$MutableBlockPos", "setPos", "(III)Lnet/minecraft/util/math/BlockPos$MutableBlockPos;", "func_181079_c");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/util/math/BlockPos", "down", "()Lnet/minecraft/util/math/BlockPos;", "func_177977_b");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/util/math/BlockPos", "east", "()Lnet/minecraft/util/math/BlockPos;", "func_177974_f");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/util/math/BlockPos", "getX", "()I", "func_177958_n");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/util/math/BlockPos", "getY", "()I", "func_177956_o");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/util/math/BlockPos", "getZ", "()I", "func_177952_p");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/util/math/BlockPos", "north", "()Lnet/minecraft/util/math/BlockPos;", "func_177978_c");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/util/math/BlockPos", "south", "()Lnet/minecraft/util/math/BlockPos;", "func_177968_d");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/util/math/BlockPos", "up", "()Lnet/minecraft/util/math/BlockPos;", "func_177984_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/util/math/BlockPos", "west", "()Lnet/minecraft/util/math/BlockPos;", "func_177976_e");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/util/math/MathHelper", "floor", "(D)I", "func_76128_c");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/World", "getCombinedLight", "(Lnet/minecraft/util/math/BlockPos;I)I", "func_175626_b");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/World", "getMinecraftServer", "()Lnet/minecraft/server/MinecraftServer;", "func_73046_m");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/World", "markBlockRangeForRenderUpdate", "(IIIIII)V", "func_147458_c");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/WorldProvider", "hasSkyLight", "()Z", "func_191066_m");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/WorldServer", "getPlayerChunkMap", "()Lnet/minecraft/server/management/PlayerChunkMap;", "func_184164_w");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/biome/Biome", "getBiomeForId", "(I)Lnet/minecraft/world/biome/Biome;", "func_185357_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/chunk/Chunk", "getBlockStorageArray", "()[Lnet/minecraft/world/chunk/storage/ExtendedBlockStorage;", "func_76587_i");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/chunk/Chunk", "getWorld", "()Lnet/minecraft/world/World;", "func_177412_p");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/chunk/NibbleArray", "get", "(III)I", "func_76582_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/chunk/NibbleArray", "getData", "()[B", "func_177481_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraft/world/chunk/NibbleArray", "set", "(IIII)V", "func_76581_a");
        FFDHeightTransformer.putPulsarMethod(result, STORAGE, "get", "(III)Lnet/minecraft/block/state/IBlockState;", "func_177485_a");
        FFDHeightTransformer.putPulsarMethod(result, STORAGE, "getBlockLight", "()Lnet/minecraft/world/chunk/NibbleArray;", "func_76661_k");
        FFDHeightTransformer.putPulsarMethod(result, STORAGE, "getSkyLight", "()Lnet/minecraft/world/chunk/NibbleArray;", "func_76671_l");
        FFDHeightTransformer.putPulsarMethod(result, STORAGE, "isEmpty", "()Z", "func_76663_a");
        FFDHeightTransformer.putPulsarMethod(result, "net/minecraftforge/client/ClientCommandHandler", "registerCommand", "(Lnet/minecraft/command/ICommand;)Lnet/minecraft/command/ICommand;", "func_71560_a");
        FFDHeightTransformer.putPulsarMethod(result, "com/sumirelabs/pulsar/command/CommandPulsar", "execute", "(Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/command/ICommandSender;[Ljava/lang/String;)V", "func_184881_a");
        FFDHeightTransformer.putPulsarMethod(result, "com/sumirelabs/pulsar/command/CommandPulsar", "getName", "()Ljava/lang/String;", "func_71517_b");
        FFDHeightTransformer.putPulsarMethod(result, "com/sumirelabs/pulsar/command/CommandPulsar", "getRequiredPermissionLevel", "()I", "func_82362_a");
        FFDHeightTransformer.putPulsarMethod(result, "com/sumirelabs/pulsar/command/CommandPulsar", "getTabCompletions", "(Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/command/ICommandSender;[Ljava/lang/String;Lnet/minecraft/util/math/BlockPos;)Ljava/util/List;", "func_184883_a");
        FFDHeightTransformer.putPulsarMethod(result, "com/sumirelabs/pulsar/command/CommandPulsar", "getUsage", "(Lnet/minecraft/command/ICommandSender;)Ljava/lang/String;", "func_71518_a");
        FFDHeightTransformer.putPulsarMethod(result, "com/sumirelabs/pulsar/command/CommandPulsarClient", "checkPermission", "(Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/command/ICommandSender;)Z", "func_184882_a");
        FFDHeightTransformer.putPulsarMethod(result, "com/sumirelabs/pulsar/command/CommandPulsarClient", "execute", "(Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/command/ICommandSender;[Ljava/lang/String;)V", "func_184881_a");
        FFDHeightTransformer.putPulsarMethod(result, "com/sumirelabs/pulsar/command/CommandPulsarClient", "getName", "()Ljava/lang/String;", "func_71517_b");
        FFDHeightTransformer.putPulsarMethod(result, "com/sumirelabs/pulsar/command/CommandPulsarClient", "getRequiredPermissionLevel", "()I", "func_82362_a");
        FFDHeightTransformer.putPulsarMethod(result, "com/sumirelabs/pulsar/command/CommandPulsarClient", "getUsage", "(Lnet/minecraft/command/ICommandSender;)Ljava/lang/String;", "func_71518_a");
        FFDHeightTransformer.putPulsarMethod(result, "com/sumirelabs/pulsar/light/engine/FaceOcclusion$FakeBlockAccess", "getBiome", "(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/world/biome/Biome;", "func_180494_b");
        FFDHeightTransformer.putPulsarMethod(result, "com/sumirelabs/pulsar/light/engine/FaceOcclusion$FakeBlockAccess", "getBlockState", "(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;", "func_180495_p");
        FFDHeightTransformer.putPulsarMethod(result, "com/sumirelabs/pulsar/light/engine/FaceOcclusion$FakeBlockAccess", "getCombinedLight", "(Lnet/minecraft/util/math/BlockPos;I)I", "func_175626_b");
        FFDHeightTransformer.putPulsarMethod(result, "com/sumirelabs/pulsar/light/engine/FaceOcclusion$FakeBlockAccess", "getStrongPower", "(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing;)I", "func_175627_a");
        FFDHeightTransformer.putPulsarMethod(result, "com/sumirelabs/pulsar/light/engine/FaceOcclusion$FakeBlockAccess", "getTileEntity", "(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/tileentity/TileEntity;", "func_175625_s");
        FFDHeightTransformer.putPulsarMethod(result, "com/sumirelabs/pulsar/light/engine/FaceOcclusion$FakeBlockAccess", "getWorldType", "()Lnet/minecraft/world/WorldType;", "func_175624_G");
        FFDHeightTransformer.putPulsarMethod(result, "com/sumirelabs/pulsar/light/engine/FaceOcclusion$FakeBlockAccess", "isAirBlock", "(Lnet/minecraft/util/math/BlockPos;)Z", "func_175623_d");
        return result;
    }

    private static Map<String, String> pulsarDevClassFieldNames() {
        HashMap<String, String> result = new HashMap<String, String>();
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/client/Minecraft", "gameSettings", "Lnet/minecraft/client/settings/GameSettings;", "field_71474_y");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/client/Minecraft", "player", "Lnet/minecraft/client/entity/EntityPlayerSP;", "field_71439_g");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/client/Minecraft", "world", "Lnet/minecraft/client/multiplayer/WorldClient;", "field_71441_e");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/client/renderer/vertex/DefaultVertexFormats", "NORMAL_3B", "Lnet/minecraft/client/renderer/vertex/VertexFormatElement;", "field_181717_q");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/client/renderer/vertex/DefaultVertexFormats", "PADDING_1B", "Lnet/minecraft/client/renderer/vertex/VertexFormatElement;", "field_181718_r");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/client/renderer/vertex/DefaultVertexFormats", "POSITION_3F", "Lnet/minecraft/client/renderer/vertex/VertexFormatElement;", "field_181713_m");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/client/renderer/vertex/DefaultVertexFormats", "TEX_2F", "Lnet/minecraft/client/renderer/vertex/VertexFormatElement;", "field_181715_o");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/client/renderer/vertex/DefaultVertexFormats", "TEX_2S", "Lnet/minecraft/client/renderer/vertex/VertexFormatElement;", "field_181716_p");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/client/settings/GameSettings", "ambientOcclusion", "I", "field_74348_k");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/entity/item/EntityPainting$EnumArt", "sizeX", "I", "field_75703_B");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/entity/item/EntityPainting$EnumArt", "sizeY", "I", "field_75704_C");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/entity/item/EntityPainting", "art", "Lnet/minecraft/entity/item/EntityPainting$EnumArt;", "field_70522_e");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/entity/item/EntityPainting", "facingDirection", "Lnet/minecraft/util/EnumFacing;", "field_174860_b");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/entity/item/EntityPainting", "posX", "D", "field_70165_t");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/entity/item/EntityPainting", "posY", "D", "field_70163_u");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/entity/item/EntityPainting", "posZ", "D", "field_70161_v");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/entity/item/EntityPainting", "world", "Lnet/minecraft/world/World;", "field_70170_p");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/entity/player/EntityPlayer", "dimension", "I", "field_71093_bK");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/entity/player/EntityPlayerMP", "posX", "D", "field_70165_t");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/entity/player/EntityPlayerMP", "posZ", "D", "field_70161_v");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/init/Blocks", "AIR", "Lnet/minecraft/block/Block;", "field_150350_a");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/util/math/BlockPos", "ORIGIN", "Lnet/minecraft/util/math/BlockPos;", "field_177992_a");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/world/World", "isRemote", "Z", "field_72995_K");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/world/World", "provider", "Lnet/minecraft/world/WorldProvider;", "field_73011_w");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/world/WorldType", "DEFAULT", "Lnet/minecraft/world/WorldType;", "field_77137_b");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/world/chunk/Chunk", "x", "I", "field_76635_g");
        FFDHeightTransformer.putPulsarField(result, "net/minecraft/world/chunk/Chunk", "z", "I", "field_76647_h");
        return result;
    }

    private static void putPulsarMethod(Map<String, String> result, String owner, String name, String desc, String mappedName) {
        result.put(FFDHeightTransformer.pulsarMemberKey(owner, name, desc), mappedName);
        String nameOnlyKey = FFDHeightTransformer.pulsarMemberKey(owner, name, "");
        String previous = result.get(nameOnlyKey);
        if (previous == null || previous.equals(mappedName)) {
            result.put(nameOnlyKey, mappedName);
        }
    }

    private static void putPulsarField(Map<String, String> result, String owner, String name, String desc, String mappedName) {
        result.put(FFDHeightTransformer.pulsarMemberKey(owner, name, desc), mappedName);
    }

    private static String pulsarMemberKey(String owner, String name, String desc) {
        return owner + '#' + name + desc;
    }

    public byte[] transform(String name, final String transformedName, byte[] basicClass) {
        if (basicClass == null) {
            return null;
        }
        if ("mcjty.theoneprobe.apiimpl.providers.DefaultProbeInfoEntityProvider".equals(transformedName) || "mcjty.theoneprobe.apiimpl.providers.DefaultProbeInfoProvider".equals(transformedName) || "mcp.mobius.waila.addons.core.PluginCore".equals(transformedName) || "mcp.mobius.waila.addons.minecraft.HUDHandlerVillager".equals(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformProbeProviders(bytes);
                }
            });
        }
        if (FFDTreeGenerationTransformer.handles(transformedName)) {
            basicClass = FFDTreeGenerationTransformer.transform(transformedName, basicClass);
        }
        if (FFDArchaeologyTransformer.handles(transformedName)) {
            basicClass = FFDArchaeologyTransformer.transform(basicClass);
        }
        if (FFDBraveryClientTransformer.handles(transformedName)) {
            basicClass = FFDBraveryClientTransformer.transform(basicClass);
        }
        if (FFDBraveryTransformer.handles(transformedName)) {
            basicClass = FFDBraveryTransformer.transform(basicClass);
        }
        if (FFDEnderPearlTransformer.handles(transformedName)) {
            basicClass = FFDEnderPearlTransformer.transform(basicClass);
        }
        if (FFDTrailsRulesTransformer.handles(transformedName)) {
            basicClass = FFDTrailsRulesTransformer.transform(basicClass);
        }
        if (VINTAGE_FIX_CHUNK_MIXIN_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformVintageFixChunkMixin(bytes);
                }
            });
        }
        if (STELLAR_CORE_WORLD_POS_MIXIN_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformStellarCoreWorldPosMixin(bytes);
                }
            });
        }
        if (NOTHIRIUM_WORLD_UTIL_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformNothiriumWorldUtil(bytes);
                }
            });
        }
        if (NOTHIRIUM_RENDER_CHUNK_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformNothiriumRenderChunk(bytes);
                }
            });
        }
        if (NOTHIRIUM_RENDER_MANAGER_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformNothiriumRenderManager(bytes);
                }
            });
        }
        if (NOTHIRIUM_COMPILE_TASK_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformNothiriumCompileTask(bytes);
                }
            });
        }
        if (NOTHIRIUM_VERTICAL_DIRECTION_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformNothiriumVerticalDirection(transformedName, bytes);
                }
            });
        }
        if (DISTANT_HORIZONS_CHUNK_WRAPPER_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformDistantHorizonsChunkWrapper(bytes);
                }
            });
        }
        if (DISTANT_HORIZONS_LEVEL_WRAPPER_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformDistantHorizonsLevelWrapper(transformedName, bytes);
                }
            });
        }
        if (NETHER_API_CHUNK_GENERATOR_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformNetherApiChunkGenerator(bytes);
                }
            });
        }
        if (WEATHER2_STORM_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformWeather2StormObject(bytes);
                }
            });
        }
        if (YUNG_MINESHAFT_PIECE_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformYungMineshaftPiece(bytes);
                }
            });
        }
        if (DEADLY_WORLD_CONFIG_PROPERTY_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformDeadlyWorldConfigProperty(bytes);
                }
            });
        }
        if (DEADLY_WORLD_FEATURE_GENERATOR_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformDeadlyWorldFeatureGenerator(bytes);
                }
            });
        }
        if (DEADLY_WORLD_FLOOR_FEATURE_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformDeadlyWorldFloorFeature(bytes);
                }
            });
        }
        if (DEADLY_WORLD_ORE_GENERATOR_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformDeadlyWorldOreGenerator(bytes);
                }
            });
        }
        if (CORPSE_ENTITY_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformCorpseEntity(bytes);
                }
            });
        }
        if (LYCANITES_RANDOM_SPAWN_LOCATION_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformLycanitesRandomSpawnLocation(bytes);
                }
            });
        }
        if (LYCANITES_BLOCK_SPAWN_LOCATION_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformLycanitesBlockSpawnLocation(bytes);
                }
            });
        }
        if (FORGIVING_VOID_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformForgivingVoid(bytes);
                }
            });
        }
        if (UNFORGIVING_VOID_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformUnforgivingVoid(bytes);
                }
            });
        }
        if (TAIGA_GENERATOR_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformTaigaGenerator(bytes);
                }
            });
        }
        if (FFDNuclearHeightTransformer.supports(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDNuclearHeightTransformer.transform(bytes);
                }
            });
        }
        if (HBM_BEDROCK_ORE_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformHbmBedrockOre(bytes);
                }
            });
        }
        if (HBM_BEDROCK_OIL_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformHbmBedrockOilDeposit(bytes);
                }
            });
        }
        if (DEEPER_DEPTHS_STRUCTURE_GENERATOR_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformDeeperDepthsStructureGenerator(bytes);
                }
            });
        }
        if (OPTIFINE_SHADER_VERTEX_BUILDER_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformOptiFineShaderVertexBuilder(bytes);
                }
            });
        }
        if (OPTIFINE_CLEAR_WATER_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformOptiFineClearWater(bytes);
                }
            });
        }
        if (HWYLA_BLOCK_HUD_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformHwylaBlockHud(bytes);
                }
            });
        }
        if (FLUIDLOGGED_FLUID_STATE_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformFluidloggedFluidState(bytes);
                }
            });
        }
        if (REALISTIC_PHYSICS_CHUNK_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformRealisticPhysicsChunk(bytes);
                }
            });
        }
        if (REALISTIC_PHYSICS_LEVEL_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformRealisticPhysicsLevel(bytes);
                }
            });
        }
        if (REALISTIC_PHYSICS_QUEUE_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformRealisticPhysicsQueue(bytes);
                }
            });
        }
        if (REALISTIC_PHYSICS_TASK_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformRealisticPhysicsTask(bytes);
                }
            });
        }
        if (REALISTIC_PHYSICS_SCHEDULER_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformRealisticPhysicsScheduler(bytes);
                }
            });
        }
        if (PULSAR_DEV_MIXIN_TARGETS.containsKey(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformPulsarDevMixin(transformedName, bytes);
                }
            });
        }
        if (transformedName != null && transformedName.startsWith("com.sumirelabs.pulsar.")) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    byte[] transformed = FFDHeightTransformer.transformPulsarDevClass(transformedName, bytes);
                    return PULSAR_WORLD_UTIL_CLASSES.contains(transformedName) ? FFDHeightTransformer.transformPulsarWorldUtil(transformed) : transformed;
                }
            });
        }
        if (FFD_WORLD_TYPE_CLASS.contains(transformedName) && CAVE_BIOMES_HEIGHT_CORE) {
            return FFDHeightTransformer.transformFfdWorldTypeForCaveBiomes(basicClass);
        }
        if (ENTITY_CLASS.contains(transformedName) && (CAVE_BIOMES_HEIGHT_CORE || DEPTHS_UPDATE_HEIGHT_CORE)) {
            return FFDHeightTransformer.transformEntityGameplayOnly(basicClass);
        }
        if ("net.minecraft.entity.item.EntityItem".equals(transformedName)) {
            return FFDHeightTransformer.transformItemBuoyancy(basicClass);
        }
        if ("net.minecraft.block.BlockStem".equals(transformedName) || "net.minecraft.world.gen.feature.WorldGenPumpkin".equals(transformedName)) {
            return FFDHeightTransformer.transformUncarvedPumpkin(basicClass);
        }
        if ("net.minecraft.world.gen.ChunkGeneratorOverworld".equals(transformedName)) {
            return FFDHeightTransformer.transformOverworldStructures(basicClass);
        }
        if ("net.minecraft.world.WorldProviderHell".equals(transformedName)) {
            return FFDHeightTransformer.transformNetherProvider(basicClass);
        }
        if ("biomesoplenty.common.world.ChunkGeneratorOverworldBOP".equals(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformBiomesOPlentyStructures(bytes);
                }
            });
        }
        if (CAVE_BIOMES_HEIGHT_CORE) {
            if (WORLD_PROVIDER_CLASS.contains(transformedName)) {
                return FFDHeightTransformer.transformWorldProviderCloudOnly(basicClass);
            }
            if (WORLD_SERVER_CLASS.contains(transformedName)) {
                return FFDHeightTransformer.transformWorldServerGameplayOnly(basicClass);
            }
            if (CAVE_BIOMES_OWNED_HEIGHT_CLASSES.contains(transformedName)) {
                return basicClass;
            }
        }
        if (DEPTHS_UPDATE_HEIGHT_CORE) {
            if (WORLD_PROVIDER_CLASS.contains(transformedName)) {
                return FFDHeightTransformer.transformWorldProviderCloudOnly(basicClass);
            }
            if (CHUNK_CLASS.contains(transformedName)) {
                return FFDHeightTransformer.transformChunkLegacyWorldgenOnly(basicClass);
            }
            if (DEPTHS_UPDATE_OWNED_HEIGHT_CLASSES.contains(transformedName)) {
                return basicClass;
            }
        }
        if (DYNAMIC_LIGHTS_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformDynamicLights(basicClass);
        }
        if (WORLD_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformWorld(basicClass);
        }
        if (MINECRAFT_CLIENT_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformMinecraftClient(basicClass);
        }
        if (GUI_SCREEN_BOOK_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformGuiScreenBook(basicClass);
        }
        if ("net.minecraft.client.gui.GuiScreenBook$NextPageButton".equals(transformedName)) {
            return FFDHeightTransformer.transformBookPageButton(basicClass);
        }
        if (BLOCK_FLUID_RENDERER_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformBlockFluidRenderer(basicClass);
        }
        if (FORGE_BLOCK_FLUID_BASE_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformForgeBlockFluidBase(bytes);
                }
            });
        }
        if (FORGE_BLOCK_FLUID_CLASSIC_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformForgeBlockFluidClassic(bytes);
                }
            });
        }
        if (BLOCK_RENDERER_DISPATCHER_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformBlockRendererDispatcher(basicClass);
        }
        if (ENTITY_PLAYER_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformEntityPlayer(basicClass);
        }
        if (ENTITY_PLAYER_SP_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformEntityPlayerSP(basicClass);
        }
        if (MOVEMENT_INPUT_CLASS.contains(transformedName)) {
            ClassNode node = FFDHeightTransformer.read(basicClass);
            MethodNode input = FFDHeightTransformer.findMethod(node, "updatePlayerMoveState", "func_78898_a", "()V");
            FFDHeightTransformer.require(FFDHeightTransformer.patchToggleKeys(input) > 0, "Missing movement input key checks");
            return FFDHeightTransformer.write(node);
        }
        if (GUI_NEW_CHAT_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformChatTextBackground(basicClass);
        }
        if (GUI_INGAME_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformHudTextBackground(basicClass);
        }
        if (ENTITY_RENDERER_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformEntityRendererSwimmingCamera(basicClass);
        }
        if (MODEL_BIPED_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformModelBiped(basicClass);
        }
        if ("goblinbob.mobends.standard.animation.bit.biped.item.BipedActionController".equals(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformMoBendsItemActions(bytes);
                }
            });
        }
        if ("goblinbob.mobends.core.data.LivingEntityData".equals(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformMoBendsBowChecks(bytes);
                }
            });
        }
        if ("goblinbob.mobends.core.mutators.Mutator".equals(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformMoBendsAnimations(bytes);
                }
            });
        }
        if ("goblinbob.mobends.standard.client.renderer.entity.layers.LayerCustomHeldItem".equals(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformHeldSpyglass(bytes);
                }
            });
        }
        if ("goblinbob.mobends.standard.animation.controller.PlayerController".equals(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformMoBendsSwimming(bytes);
                }
            });
        }
        if (RENDER_PLAYER_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformRenderPlayerSwimming(basicClass);
        }
        if (LAYER_HELD_ITEM_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformHeldSpyglass(basicClass);
        }
        if (COMMAND_BASE_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformCommandBase(basicClass);
        }
        if (HEIGHT_BOUNDED_COMMAND_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformHeightBoundedCommand(basicClass, "net.minecraft.command.CommandFill".equals(transformedName) ? 1 : 2);
        }
        if ("net.minecraft.server.MinecraftServer".equals(transformedName)) {
            return FFDHeightTransformer.transformMinecraftServer(basicClass);
        }
        if (NET_HANDLER_PLAY_SERVER_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformNetHandlerPlayServer(basicClass);
        }
        if (WORLD_PROVIDER_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformWorldProvider(basicClass);
        }
        if (WORLD_SERVER_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformWorldServer(basicClass);
        }
        if (WORLD_ENTITY_SPAWNER_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformWorldEntitySpawner(basicClass);
        }
        if ("net.minecraft.world.biome.Biome".equals(transformedName)) {
            return FFDHeightTransformer.transformBiomeCreatureTypeSwitch(basicClass);
        }
        if (BLOCK_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformBlock(basicClass);
        }
        if ("net.minecraft.block.BlockSponge".equals(transformedName)) {
            return FFDHeightTransformer.transformSpongePlacement(basicClass);
        }
        if ("net.minecraft.block.BlockNote".equals(transformedName)) {
            return FFDHeightTransformer.transformNoteBlock(basicClass);
        }
        if ("net.minecraft.tileentity.TileEntityNote".equals(transformedName)) {
            return FFDHeightTransformer.transformNoteTile(basicClass);
        }
        if (BLOCK_FENCE_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformBlockFence(basicClass);
        }
        if (ITEM_BLOCK_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformItemBlock(basicClass);
        }
        if ("net.minecraft.item.ItemLilyPad".equals(transformedName)) {
            return FFDHeightTransformer.transformLilyPadItem(basicClass);
        }
        if ("net.minecraft.item.ItemFood".equals(transformedName)) {
            return FFDHeightTransformer.transformItemFood(basicClass);
        }
        if ("net.minecraft.item.ItemSoup".equals(transformedName)) {
            return FFDHeightTransformer.transformItemSoup(basicClass);
        }
        if ("net.minecraft.inventory.Container".equals(transformedName)) {
            return FFDHeightTransformer.transformBundleContainer(basicClass);
        }
        if ("net.minecraft.item.ItemMap".equals(transformedName)) {
            return FFDHeightTransformer.transformItemMap(basicClass);
        }
        if ("net.minecraft.world.storage.MapData".equals(transformedName)) {
            return FFDHeightTransformer.transformMapDecorationData(basicClass);
        }
        if ("net.minecraft.world.storage.MapData$MapInfo".equals(transformedName)) {
            return FFDHeightTransformer.transformMapViewer(basicClass);
        }
        if ("net.minecraft.client.gui.MapItemRenderer".equals(transformedName)) {
            return FFDHeightTransformer.transformMapDecorationRenderer(basicClass);
        }
        if ("net.minecraft.item.ItemBanner".equals(transformedName)) {
            return FFDHeightTransformer.transformStructureBannerItem(basicClass);
        }
        if ("net.minecraft.tileentity.TileEntityBanner".equals(transformedName)) {
            return FFDHeightTransformer.transformStructureBannerTile(basicClass);
        }
        if ("net.minecraft.command.CommandLocate".equals(transformedName)) {
            return FFDHeightTransformer.transformLocateCommand(basicClass);
        }
        if ("net.minecraft.entity.item.EntityFireworkRocket".equals(transformedName)) {
            return FFDHeightTransformer.transformFireworkRocket(basicClass);
        }
        if ("net.minecraft.item.ItemFirework".equals(transformedName)) {
            return FFDHeightTransformer.transformItemFirework(basicClass);
        }
        if ("net.minecraft.item.ItemTippedArrow".equals(transformedName) || "net.minecraft.item.ItemSpectralArrow".equals(transformedName)) {
            return FFDHeightTransformer.transformItemArrowSubtype(basicClass, transformedName);
        }
        if ("net.minecraft.item.ItemShears".equals(transformedName)) {
            return FFDHeightTransformer.transformItemShears(basicClass);
        }
        if ("net.minecraft.block.BlockLeaves".equals(transformedName)) {
            return FFDHeightTransformer.transformBlockLeaves(basicClass);
        }
        if (BLOCK_STATE_CONTAINER_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformBlockStateContainer(basicClass);
        }
        if (STATE_MAPPER_BASE_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformStateMapperBase(basicClass);
        }
        if (BLOCK_PISTON_BASE_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformPistonBase(basicClass);
        }
        if (BLOCK_PISTON_STRUCTURE_HELPER_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformPistonStructureHelper(basicClass);
        }
        if (TILE_ENTITY_PISTON_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformPistonEntityMovement(basicClass);
        }
        if (BLOCK_FALLING_CLASS.contains(transformedName)) {
            if (DEPTHS_UPDATE_HEIGHT_CORE) {
                LOGGER.info("Delegated BlockFalling lower build-height bounds to Depths Update");
                return basicClass;
            }
            return FFDHeightTransformer.transformFallingBlockLogic(basicClass);
        }
        if (BLOCK_DRAGON_EGG_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformDragonEgg(basicClass);
        }
        if (BLOCK_PORTAL_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformBlockPortal(basicClass);
        }
        if (BLOCK_PORTAL_SIZE_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformPortalSize(basicClass);
        }
        if (BLOCK_MUSHROOM_CLASS.contains(transformedName)) {
            if (CAVES_NOT_CLIFFS) {
                LOGGER.info("Delegated mushroom support to Caves Not Cliffs");
                return basicClass;
            }
            return FFDHeightTransformer.transformMushroom(basicClass);
        }
        if (BLOCK_LILY_PAD_CLASS.contains(transformedName)) {
            if (CAVES_NOT_CLIFFS) {
                LOGGER.info("Delegated lily-pad support to Caves Not Cliffs");
                return basicClass;
            }
            return FFDHeightTransformer.transformLilyPad(basicClass);
        }
        if (BLOCK_GRASS_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformGrass(basicClass);
        }
        if (BLOCK_FARMLAND_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformFarmland(basicClass);
        }
        if (SNOWY_GROUND_CLASS.contains(transformedName)) {
            ClassNode node = FFDHeightTransformer.read(basicClass);
            FFDHeightTransformer.patchPowderSnowCover(node);
            return FFDHeightTransformer.write(node);
        }
        if (ITEM_DYE_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformUnderwaterBonemeal(basicClass);
        }
        if (ITEM_SEEDS_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformSeedPlantingSound(basicClass);
        }
        if (BLOCK_LIQUID_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformLiquid(basicClass);
        }
        if ("net.minecraft.block.BlockSoulSand".equals(transformedName)) {
            ClassNode node = FFDHeightTransformer.read(basicClass);
            MethodNode collide = FFDHeightTransformer.findMethod(node, "onEntityCollidedWithBlock", "func_180634_a", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/entity/Entity;)V");
            LabelNode vanilla = new LabelNode();
            collide.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 4), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/FFDNetherMaterials", "ignoreSoulSand", "(Lnet/minecraft/entity/Entity;)Z", false), new JumpInsnNode(153, vanilla), new InsnNode(177), vanilla, new FrameNode(3, 0, null, 0, null)}));
            return FFDHeightTransformer.write(node);
        }
        if (BLOCK_DYNAMIC_LIQUID_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformDynamicLiquid(basicClass);
        }
        if (BLOCK_STATIC_LIQUID_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformStaticLiquid(basicClass);
        }
        if (BLOCK_CHORUS_FLOWER_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformChorusFlower(basicClass);
        }
        if (EXPLOSION_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformExplosion(basicClass);
        }
        if (ENTITY_SHULKER_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformShulker(basicClass);
        }
        if (ENTITY_ARROW_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformEntityArrow(basicClass);
        }
        if ("net.minecraft.entity.projectile.EntitySpectralArrow".equals(transformedName)) {
            return FFDHeightTransformer.transformEntitySpectralArrow(basicClass);
        }
        if (ITEM_ARROW_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformItemArrow(basicClass);
        }
        if (PATH_NAVIGATE_GROUND_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformPathNavigateGround(basicClass);
        }
        if (PATH_FINDER_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformPathFinder(basicClass);
        }
        if (WALK_NODE_PROCESSOR_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformWalkNodeProcessor(basicClass);
        }
        if ("net.minecraft.entity.EntityLiving".equals(transformedName)) {
            return FFDHeightTransformer.transformEntityLiving(basicClass);
        }
        if ("net.minecraft.entity.ai.EntityAITarget".equals(transformedName)) {
            return FFDHeightTransformer.transformAITarget(basicClass);
        }
        if (ENTITY_LIVING_BASE_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformEntityLivingBase(basicClass);
        }
        if ("net.minecraft.entity.passive.EntityVillager".equals(transformedName)) {
            return FFDHeightTransformer.transformVillagerTrades(basicClass);
        }
        if ("net.minecraft.entity.passive.EntityVillager$ListEnchantedBookForEmeralds".equals(transformedName)) {
            return FFDHeightTransformer.transformImplicitEnchantmentSources(basicClass, true, "(Lnet/minecraft/entity/IMerchant;Lnet/minecraft/village/MerchantRecipeList;Ljava/util/Random;)V");
        }
        if ("net.minecraft.world.storage.loot.functions.EnchantRandomly".equals(transformedName)) {
            return FFDHeightTransformer.transformImplicitEnchantmentSources(basicClass, false, "(Lnet/minecraft/item/ItemStack;Ljava/util/Random;Lnet/minecraft/world/storage/loot/LootContext;)Lnet/minecraft/item/ItemStack;");
        }
        if ("net.minecraft.enchantment.EnchantmentHelper".equals(transformedName)) {
            return FFDHeightTransformer.transformImplicitEnchantmentSources(basicClass, false, "(ILnet/minecraft/item/ItemStack;Z)Ljava/util/List;");
        }
        if ("net.minecraft.village.Village".equals(transformedName)) {
            return FFDHeightTransformer.transformVillageGolems(basicClass);
        }
        if ("net.minecraft.entity.monster.EntityZombie".equals(transformedName)) {
            return FFDHeightTransformer.transformVillagerConversion(basicClass, false);
        }
        if ("net.minecraft.entity.monster.EntityZombieVillager".equals(transformedName)) {
            return FFDHeightTransformer.transformVillagerConversion(basicClass, true);
        }
        if ("net.minecraft.entity.monster.EntityPigZombie".equals(transformedName)) {
            return FFDHeightTransformer.transformZombifiedPiglin(basicClass);
        }
        if ("net.minecraft.entity.passive.EntitySquid".equals(transformedName)) {
            return FFDHeightTransformer.transformSquid(basicClass);
        }
        if ("net.minecraft.entity.EntityAgeable".equals(transformedName)) {
            return FFDAgeLockTransformer.transform(basicClass);
        }
        if ("net.minecraft.entity.passive.EntityAnimal".equals(transformedName)) {
            return FFDAgeLockTransformer.transformAnimalFeeding(basicClass);
        }
        if ("net.minecraft.entity.passive.AbstractHorse".equals(transformedName) || "net.minecraft.entity.passive.EntityLlama".equals(transformedName)) {
            return FFDAgeLockTransformer.transformHorseFeeding(basicClass);
        }
        if ("net.minecraft.entity.passive.EntityHorse".equals(transformedName)) {
            return FFDHorseSoundTransformer.transformArmor(basicClass);
        }
        if ("net.minecraft.entity.passive.EntityOcelot".equals(transformedName)) {
            return FFDOcelotSoundTransformer.transform(basicClass);
        }
        if (ENTITY_BAT_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformEntityBat(basicClass);
        }
        if (ENTITY_XP_ORB_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformExperienceOrb(basicClass);
        }
        if (CHUNK_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformChunk(basicClass);
        }
        if (EMPTY_CHUNK_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformEmptyChunk(basicClass);
        }
        if (ENTITY_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformEntity(basicClass);
        }
        if (BOAT_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformBoat(basicClass);
        }
        if (RENDER_BOAT_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformRenderBoat(basicClass);
        }
        if (RENDER_MOOSHROOM_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformRenderMooshroom(basicClass);
        }
        if (MINECART_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformMinecart(basicClass);
        }
        if (FALLING_BLOCK_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformFallingBlock(basicClass);
        }
        if (CAULDRON_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformCauldron(basicClass);
        }
        if (JUKEBOX_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformJukebox(basicClass);
        }
        if ("net.minecraft.entity.projectile.EntityFishHook".equals(transformedName)) {
            ClassNode node = FFDHeightTransformer.read(basicClass);
            FFDNetherUpdateTransformer.fishing(node);
            return FFDHeightTransformer.write(node);
        }
        if ("net.minecraft.block.BlockRedstoneWire".equals(transformedName)) {
            ClassNode node = FFDHeightTransformer.read(basicClass);
            FFDNetherUpdateTransformer.redstone(node);
            return FFDHeightTransformer.write(node);
        }
        if ("net.minecraft.tileentity.TileEntityLockableLoot".equals(transformedName)) {
            ClassNode node = FFDHeightTransformer.read(basicClass);
            FFDNetherUpdateTransformer.containerLoot(node);
            return FFDHeightTransformer.write(node);
        }
        if (COMPASS_BASE_ITEM_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformCompassBaseItem(basicClass);
        }
        if (BEACON_TILE_ENTITY_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformBeaconTileEntity(basicClass);
        }
        if (PLAYER_MP_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformPlayerMP(basicClass);
        }
        if (PLAYER_LIST_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformPlayerList(basicClass);
        }
        if (TELEPORTER_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformTeleporter(basicClass);
        }
        if (CHUNK_CACHE_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformChunkCache(basicClass);
        }
        if (ANVIL_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformAnvilChunkLoader(basicClass);
        }
        if (CHUNK_PACKET_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformChunkPacket(basicClass);
        }
        if (VIEW_FRUSTUM_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformViewFrustum(basicClass);
        }
        if (RENDER_GLOBAL_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformRenderGlobal(basicClass);
        }
        if (RENDER_CHUNK_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformRenderChunk(basicClass);
        }
        if (OPTIFINE_RENDER_CHUNK_UTILS_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformOptiFineRenderChunkUtils(basicClass);
        }
        if (PLAYER_CHUNK_ENTRY_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformPlayerChunkMapEntry(basicClass);
        }
        if (PLAYER_CHUNK_MAP_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformModernPlayerChunkMap(basicClass);
        }
        if (STRONGHOLD_GENERATOR_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformModernStrongholdPreparation(basicClass);
        }
        if (MULTI_BLOCK_PACKET_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformMultiBlockPacket(basicClass);
        }
        if (MULTI_BLOCK_DATA_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformMultiBlockData(basicClass);
        }
        if (STRUCTURE_START_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformStructureStart(basicClass);
        }
        if (ANCIENT_WARFARE_BUILDER_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformAncientWarfareStructureBuilder(bytes);
                }
            });
        }
        if (ANCIENT_WARFARE_WORLD_STRUCTURE_GENERATOR_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformAncientWarfareWorldStructureGenerator(bytes);
                }
            });
        }
        if (ANCIENT_WARFARE_SMOOTHING_MATRIX_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformAncientWarfareSmoothingMatrix(bytes);
                }
            });
        }
        if (ANCIENT_WARFARE_QUARRY_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformAncientWarfareQuarry(bytes);
                }
            });
        }
        if (MINER_GOLEMS_MINER_AI_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformMinerGolemsMinerAi(bytes);
                }
            });
        }
        if (ICE_AND_FIRE_WORLDGEN_EVENTS_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformIceAndFireWorldgenEvents(bytes);
                }
            });
        }
        if (FORGE_HOOKS_CLIENT_CLASS.contains(transformedName)) {
            return FFDHeightTransformer.transformForgeHooksClient(basicClass);
        }
        if (OPTIMIZED_WORLD_RENDERER_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptimizedWorldRenderer(basicClass);
        }
        if (OPTIMIZED_SECTION_MANAGER_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptimizedSectionManager(basicClass);
        }
        if (OPTIMIZED_WORLD_SLICE_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptimizedWorldSlice(basicClass);
        }
        if (OPTIMIZED_CLONED_SECTION_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptimizedClonedSection(basicClass);
        }
        if (XAERO_WRITER_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformXaeroWriter(transformedName, bytes);
                }
            });
        }
        if (XAERO_CAVE_START_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformXaeroCaveStartCalculator(bytes);
                }
            });
        }
        if (XAERO_MAP_PROCESSOR_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformXaeroMapProcessor(bytes);
                }
            });
        }
        if (XAERO_WORLD_DATA_READER_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformXaeroWorldDataReader(bytes);
                }
            });
        }
        if (XAERO_MAP_SAVE_LOAD_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformXaeroMapSaveLoad(bytes);
                }
            });
        }
        if (XAERO_MINIMAP_TILE_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformXaeroMinimapTile(bytes);
                }
            });
        }
        if (XAERO_MAP_TILE_CHUNK_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformXaeroMapTileChunk(bytes);
                }
            });
        }
        if (XAERO_MAP_BLOCK_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformXaeroMapBlock(bytes);
                }
            });
        }
        if (XAERO_CAVE_OPTIONS_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformXaeroCaveOptions(bytes);
                }
            });
        }
        if (VOXELMAP_MAP_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformVoxelMap(bytes);
                }
            });
        }
        if (VOXELMAP_DATA_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformVoxelMapData(bytes);
                }
            });
        }
        if (VOXELMAP_WAYPOINT_GUI_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformVoxelMapWaypointTeleport(bytes, "func_146284_a", "(Lnet/minecraft/client/gui/GuiButton;)V");
                }
            });
        }
        if (VOXELMAP_PERSISTENT_GUI_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformVoxelMapWaypointTeleport(bytes, "popupAction", "(Lcom/mamiyaotaru/voxelmap/gui/overridden/Popup;I)V");
                }
            });
        }
        if (VOXELMAP_COMMAND_CLASSES.contains(transformedName)) {
            return FFDHeightTransformer.transformOptionalCompat(transformedName, basicClass, new OptionalTransformer(){

                @Override
                public byte[] transform(byte[] bytes) {
                    return FFDHeightTransformer.transformVoxelMapWaypointTeleport(bytes, "teleport", "(Ljava/lang/String;)V");
                }
            });
        }
        return basicClass;
    }

    private static byte[] transformOptionalCompat(String className, byte[] basicClass, OptionalTransformer transformer) {
        try {
            return transformer.transform(basicClass);
        }
        catch (RuntimeException exception) {
            LOGGER.warn("Skipping optional height compatibility for {}", (Object)className, (Object)exception);
            return basicClass;
        }
    }

    private static byte[] transformForgivingVoid(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "onPlayerTick", "onPlayerTick", "(Lnet/minecraftforge/fml/common/gameevent/TickEvent$PlayerTickEvent;)V");
        int patched = FFDHeightTransformer.patchVoidTriggerYReads(method, "net/blay09/mods/forgivingvoid/ModConfig");
        FFDHeightTransformer.require(patched == 2, "Expected two Forgiving Void triggerAtY reads, patched " + patched);
        LOGGER.info("Patched Forgiving Void trigger height for extended-height worlds");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformUnforgivingVoid(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "onPlayerTick", "onPlayerTick", "(Lnet/minecraftforge/fml/common/gameevent/TickEvent$PlayerTickEvent;)V");
        int patched = FFDHeightTransformer.patchVoidTriggerYReads(method, "the_fireplace/unforgivingvoid/UnforgivingVoid$ConfigValues");
        FFDHeightTransformer.require(patched == 1, "Expected one Unforgiving Void triggerAtY read, patched " + patched);
        LOGGER.info("Patched Unforgiving Void trigger height for extended-height worlds");
        return FFDHeightTransformer.write(node);
    }

    private static int patchVoidTriggerYReads(MethodNode method, String configOwner) {
        int patched = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            if (instruction instanceof FieldInsnNode && instruction.getOpcode() == 178) {
                FieldInsnNode field = (FieldInsnNode)instruction;
                if (configOwner.equals(field.owner) && "triggerAtY".equals(field.name) && "I".equals(field.desc)) {
                    InsnList replacement = new InsnList();
                    replacement.add((AbstractInsnNode)new VarInsnNode(25, 0));
                    replacement.add((AbstractInsnNode)new FieldInsnNode(180, "net/minecraftforge/fml/common/gameevent/TickEvent$PlayerTickEvent", "player", "Lnet/minecraft/entity/player/EntityPlayer;"));
                    replacement.add((AbstractInsnNode)new FieldInsnNode(178, field.owner, field.name, field.desc));
                    replacement.add((AbstractInsnNode)new MethodInsnNode(184, HOOKS, "adjustVoidTriggerY", "(Lnet/minecraft/entity/Entity;I)I", false));
                    method.instructions.insertBefore(instruction, replacement);
                    method.instructions.remove(instruction);
                    ++patched;
                }
            }
            instruction = next;
        }
        return patched;
    }

    private static byte[] transformFfdWorldTypeForCaveBiomes(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        if (!node.interfaces.contains(CAVE_BIOMES_EXTENDED_WORLD_TYPE)) {
            node.interfaces.add(CAVE_BIOMES_EXTENDED_WORLD_TYPE);
        }
        LOGGER.info("Delegating ffd_cac height storage, networking, saving, and rendering to CaveBiomesAPI");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformFluidloggedFluidState(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        String owner = "git/jbredwards/fluidlogged_api/api/util/FluidState";
        MethodNode ofState = FFDHeightTransformer.findMethod(node, "of", "of", "(Lnet/minecraft/block/state/IBlockState;)L" + owner + ";");
        ofState.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "fluidloggedApiFluidState", "(Lnet/minecraft/block/state/IBlockState;)Lnet/minecraft/block/state/IBlockState;", false), new VarInsnNode(58, 0)}));
        MethodNode predicate = FFDHeightTransformer.findMethod(node, "lambda$buildFluidLevelLookup$0", "lambda$buildFluidLevelLookup$0", "(Lnet/minecraft/block/state/IBlockState;)Z");
        int patched = 0;
        for (AbstractInsnNode instruction = predicate.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            MethodInsnNode call;
            if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 182 || !owner.equals(call.owner) || !"getLevel".equals(call.name) || !"()I".equals(call.desc)) continue;
            LabelNode nonEmpty = new LabelNode();
            predicate.instructions.insertBefore((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new InsnNode(89), new MethodInsnNode(182, owner, "isEmpty", "()Z", false), new JumpInsnNode(153, nonEmpty), new InsnNode(87), new InsnNode(3), new InsnNode(172), nonEmpty, new FrameNode(4, 0, null, 1, new Object[]{owner})}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one Fluidlogged API fluid-level predicate call, patched " + patched);
        LOGGER.info("Patched Fluidlogged API mixed-state fluid lookup");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformLycanitesRandomSpawnLocation(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode randomY = FFDHeightTransformer.findMethod(node, "getRandomYCoord", "getRandomYCoord", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)I");
        int patchedLowerBound = 0;
        for (AbstractInsnNode instruction = randomY.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            AbstractInsnNode lowerBound;
            MethodInsnNode call;
            if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 184 || !"java/lang/Math".equals(call.owner) || !"max".equals(call.name) || !"(II)I".equals(call.desc) || !FFDHeightTransformer.isIntConstant(lowerBound = FFDHeightTransformer.previousReal((AbstractInsnNode)call), 0)) continue;
            randomY.instructions.insertBefore(lowerBound, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, HOOKS, "minY", "(Lnet/minecraft/world/World;)I", false)}));
            randomY.instructions.remove(lowerBound);
            ++patchedLowerBound;
        }
        FFDHeightTransformer.require(patchedLowerBound == 1, "Expected one Lycanites random-spawn lower bound, patched " + patchedLowerBound);
        MethodNode ground = FFDHeightTransformer.findMethod(node, "posHasGround", "posHasGround", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z");
        int patchedFloorCheck = 0;
        for (AbstractInsnNode instruction = ground.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            MethodInsnNode getYCall;
            AbstractInsnNode getY;
            if (!(instruction instanceof JumpInsnNode) || instruction.getOpcode() != 154 || !((getY = FFDHeightTransformer.previousReal(instruction)) instanceof MethodInsnNode) || (getYCall = (MethodInsnNode)getY).getOpcode() != 182 || !"net/minecraft/util/math/BlockPos".equals(getYCall.owner) || !"getY".equals(getYCall.name) && !"func_177956_o".equals(getYCall.name) || !"()I".equals(getYCall.desc)) continue;
            JumpInsnNode jump = (JumpInsnNode)instruction;
            ground.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, HOOKS, "minY", "(Lnet/minecraft/world/World;)I", false), new JumpInsnNode(160, jump.label)}));
            ground.instructions.remove(instruction);
            ++patchedFloorCheck;
        }
        FFDHeightTransformer.require(patchedFloorCheck == 1, "Expected one Lycanites ground-floor check, patched " + patchedFloorCheck);
        LOGGER.info("Patched Lycanites custom spawn locations for extended world height");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformTaigaGenerator(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "generateOreDescending", "generateOreDescending", "(Ljava/util/List;Lnet/minecraft/block/state/IBlockState;Ljava/util/Random;" + "II Lnet/minecraft/world/World;III)V".replace(" ", ""));
        method.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 5), new MethodInsnNode(184, HOOKS, "beginTaigaEezoWorldgen", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;)V", false), new VarInsnNode(21, 7), new VarInsnNode(25, 1), new VarInsnNode(25, 5), new MethodInsnNode(184, HOOKS, "adjustTaigaEezoMinY", "(ILnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;)I", false), new VarInsnNode(54, 7), new VarInsnNode(21, 8), new VarInsnNode(25, 1), new VarInsnNode(25, 5), new MethodInsnNode(184, HOOKS, "adjustTaigaEezoMaxY", "(ILnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;)I", false), new VarInsnNode(54, 8)}));
        int returns = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 177) continue;
            method.instructions.insertBefore(instruction, (AbstractInsnNode)new MethodInsnNode(184, HOOKS, "endExtendedWorldgenHeight", "()V", false));
            ++returns;
        }
        FFDHeightTransformer.require(returns == 1, "Expected one TAIGA descending-ore return, patched " + returns);
        LOGGER.info("Patched TAIGA zero-ore generation for extended world height");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformHbmBedrockOre(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode spawning = FFDHeightTransformer.findMethodByName(node, "checkSpawningConditions");
        int originY = FFDHeightTransformer.patchHbmOriginY(spawning);
        FFDHeightTransformer.require(originY == 1, "Expected one HBM bedrock-ore origin Y, patched " + originY);
        MethodNode generation = FFDHeightTransformer.findMethodByName(node, "executeOriginalLogic");
        int positions = FFDHeightTransformer.patchHbmMutableSetPosY(generation, 1);
        FFDHeightTransformer.require(positions == 2, "Expected two HBM bedrock-ore Y positions, patched " + positions);
        LOGGER.info("Patched HBM bedrock ore generation for extended world height");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformHbmBedrockOilDeposit(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode generation = FFDHeightTransformer.findMethodByName(node, "postGenerate");
        int positions = FFDHeightTransformer.patchHbmMutableSetPosY(generation, 1);
        FFDHeightTransformer.require(positions == 1, "Expected one HBM bedrock-oil Y position, patched " + positions);
        LOGGER.info("Patched HBM bedrock oil generation for extended world height");
        return FFDHeightTransformer.write(node);
    }

    private static int patchHbmOriginY(MethodNode method) {
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            MethodInsnNode call;
            if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 184 || !"com/hbm/lib/Library".equals(call.owner) || !"getBlockPosY".equals(call.name) || !"(J)I".equals(call.desc)) continue;
            method.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new InsnNode(95), new MethodInsnNode(184, HOOKS, "hbmBedrockY", "(Lnet/minecraft/world/World;I)I", false)}));
            ++patched;
        }
        return patched;
    }

    private static int patchHbmMutableSetPosY(MethodNode method, int worldLocal) {
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            AbstractInsnNode z;
            AbstractInsnNode y;
            MethodInsnNode call;
            if (!(instruction instanceof MethodInsnNode) || !FFDHeightTransformer.isHbmMutableSetPos(call = (MethodInsnNode)instruction) || (y = FFDHeightTransformer.previousReal(z = FFDHeightTransformer.previousReal((AbstractInsnNode)call))) == null) continue;
            method.instructions.insertBefore(y, (AbstractInsnNode)new VarInsnNode(25, worldLocal));
            method.instructions.insert(y, (AbstractInsnNode)new MethodInsnNode(184, HOOKS, "hbmBedrockY", "(Lnet/minecraft/world/World;I)I", false));
            ++patched;
        }
        return patched;
    }

    private static boolean isHbmMutableSetPos(MethodInsnNode call) {
        boolean deobfuscatedOwner = "net/minecraft/util/math/BlockPos$MutableBlockPos".equals(call.owner) && ("(III)Lnet/minecraft/util/math/BlockPos$MutableBlockPos;".equals(call.desc) || "(III)Lnet/minecraft/util/math/BlockPos;".equals(call.desc));
        boolean obfuscatedOwner = "et".equals(call.owner) && "(III)Let;".equals(call.desc);
        return !(call.getOpcode() != 182 || !deobfuscatedOwner && !obfuscatedOwner || !"setPos".equals(call.name) && !"func_181079_c".equals(call.name) && !"a".equals(call.name));
    }

    private static byte[] transformLycanitesBlockSpawnLocation(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode positions = FFDHeightTransformer.findMethod(node, "getSpawnPositions", "getSpawnPositions", "(Lnet/minecraft/world/World;Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/util/math/BlockPos;)Ljava/util/List;");
        int patched = 0;
        for (AbstractInsnNode instruction = positions.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            AbstractInsnNode store;
            if (!FFDHeightTransformer.isIntConstant(instruction, 0) || !((store = FFDHeightTransformer.nextReal(instruction)) instanceof VarInsnNode) || store.getOpcode() != 54) continue;
            AbstractInsnNode loadThis = FFDHeightTransformer.nextReal(store);
            AbstractInsnNode yMinField = FFDHeightTransformer.nextReal(loadThis);
            if (!(loadThis instanceof VarInsnNode) || loadThis.getOpcode() != 25 || ((VarInsnNode)loadThis).var != 0 || !(yMinField instanceof FieldInsnNode) || yMinField.getOpcode() != 180 || !"I".equals(((FieldInsnNode)yMinField).desc) || !"yMin".equals(((FieldInsnNode)yMinField).name)) continue;
            positions.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, HOOKS, "minY", "(Lnet/minecraft/world/World;)I", false)}));
            positions.instructions.remove(instruction);
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one Lycanites block-spawn lower bound, patched " + patched);
        LOGGER.info("Patched Lycanites block-based spawn locations for extended world height");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformWeather2StormObject(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.require("weather2/weathersystem/storm/StormObject".equals(node.name), "Unexpected Weather2 storm class");
        MethodNode method = FFDHeightTransformer.findMethod(node, "tickProgression", "tickProgression", "()V");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            MethodInsnNode call;
            if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 182 || !"net/minecraft/world/World".equals(call.owner) || !"(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;".equals(call.desc) || !"getBlockState".equals(call.name) && !"func_180495_p".equals(call.name)) continue;
            call.setOpcode(184);
            call.owner = WEATHER2_HOOKS;
            call.name = "getLoadedBlockState";
            call.desc = "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;";
            call.itf = false;
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one Weather2 storm block-state lookup, patched " + patched);
        LOGGER.info("Patched Weather2 storm sampling to avoid synchronous FFD chunk generation");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformYungMineshaftPiece(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "generateLeg", "generateLeg", "(Lnet/minecraft/world/World;Ljava/util/Random;Lnet/minecraft/world/gen/structure/StructureBoundingBox;IILcom/yungnickyoung/minecraft/bettermineshafts/util/BlockSetSelector;)V");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            AbstractInsnNode previous;
            if (!(instruction instanceof JumpInsnNode) || instruction.getOpcode() != 158 || !((previous = FFDHeightTransformer.previousReal(instruction)) instanceof MethodInsnNode) || !"(I)I".equals(((MethodInsnNode)previous).desc)) continue;
            method.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, HOOKS, "minY", "(Lnet/minecraft/world/World;)I", false)}));
            JumpInsnNode branch = (JumpInsnNode)instruction;
            method.instructions.set(instruction, (AbstractInsnNode)new JumpInsnNode(164, branch.label));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one YUNG mineshaft leg lower bound, patched " + patched);
        LOGGER.info("Patched YUNG mineshaft leg lower build-height bound");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformDeadlyWorldConfigProperty(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "cprop", "cprop", "(Ljava/lang/String;ILjava/lang/String;[I)Lnet/minecraftforge/common/config/Property;");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            MethodInsnNode call;
            if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 182 || !"net/minecraftforge/common/config/Configuration".equals(call.owner) || !"get".equals(call.name) || !"(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;II)".concat("Lnet/minecraftforge/common/config/Property;").equals(call.desc)) continue;
            call.setOpcode(184);
            call.owner = HOOKS;
            call.name = "deadlyWorldHeightProperty";
            call.desc = "(Lnet/minecraftforge/common/config/Configuration;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;II)Lnet/minecraftforge/common/config/Property;";
            call.itf = false;
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one Deadly World height config range, patched " + patched);
        LOGGER.info("Patched Deadly World configured height lower bounds");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformDeadlyWorldFeatureGenerator(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode pre = FFDHeightTransformer.findMethod(node, "prePopulateChunk", "prePopulateChunk", "(Lnet/minecraftforge/event/terraingen/PopulateChunkEvent$Pre;)V");
        MethodNode post = FFDHeightTransformer.findMethod(node, "postPopulateChunk", "postPopulateChunk", "(Lnet/minecraftforge/event/terraingen/PopulateChunkEvent$Post;)V");
        int patched = FFDHeightTransformer.wrapDeadlyWorldEvent(pre, "net/minecraftforge/event/terraingen/PopulateChunkEvent") + FFDHeightTransformer.wrapDeadlyWorldEvent(post, "net/minecraftforge/event/terraingen/PopulateChunkEvent");
        FFDHeightTransformer.require(patched == 2, "Expected two Deadly World feature event scopes, patched " + patched);
        LOGGER.info("Patched Deadly World feature generation for extended height");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformDeadlyWorldOreGenerator(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode pre = FFDHeightTransformer.findMethod(node, "preOreGen", "preOreGen", "(Lnet/minecraftforge/event/terraingen/DecorateBiomeEvent$Pre;)V");
        MethodNode post = FFDHeightTransformer.findMethod(node, "postOreGen", "postOreGen", "(Lnet/minecraftforge/event/terraingen/DecorateBiomeEvent$Post;)V");
        int patched = FFDHeightTransformer.wrapDeadlyWorldEvent(pre, "net/minecraftforge/event/terraingen/DecorateBiomeEvent") + FFDHeightTransformer.wrapDeadlyWorldEvent(post, "net/minecraftforge/event/terraingen/DecorateBiomeEvent");
        FFDHeightTransformer.require(patched == 2, "Expected two Deadly World ore event scopes, patched " + patched);
        LOGGER.info("Patched Deadly World ore generation for extended height");
        return FFDHeightTransformer.write(node);
    }

    private static int wrapDeadlyWorldEvent(MethodNode method, String eventOwner) {
        method.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(182, eventOwner, "getWorld", "()Lnet/minecraft/world/World;", false), new MethodInsnNode(184, HOOKS, "beginDeadlyWorldGeneration", "(Lnet/minecraft/world/World;)V", false)}));
        int returns = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 177) continue;
            method.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new MethodInsnNode(184, HOOKS, "endExtendedWorldgenHeight", "()V", false)}));
            ++returns;
        }
        FFDHeightTransformer.require(returns == 1, "Expected one Deadly World event return, patched " + returns);
        return 1;
    }

    private static byte[] transformDeadlyWorldFloorFeature(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "generate", "generate", "(Lfathertoast/deadlyworld/config/Config;Lfathertoast/deadlyworld/config/TargetBlock$TargetMap;Lnet/minecraft/world/World;Ljava/util/Random;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/BlockPos;");
        method.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 3), new MethodInsnNode(184, HOOKS, "beginDeadlyWorldGeneration", "(Lnet/minecraft/world/World;)V", false)}));
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!FFDHeightTransformer.isIntConstant(instruction, 5)) continue;
            AbstractInsnNode previous = FFDHeightTransformer.previousReal(instruction);
            AbstractInsnNode branch = FFDHeightTransformer.nextReal(instruction);
            if (!(previous instanceof MethodInsnNode) || !FFDHeightTransformer.isBlockPosCoordinateGetter(previous) || !(branch instanceof JumpInsnNode) || branch.getOpcode() != 164) continue;
            method.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 3), new MethodInsnNode(184, HOOKS, "deadlyWorldFloorMinY", "(Lnet/minecraft/world/World;)I", false)}));
            method.instructions.remove(instruction);
            ++patched;
        }
        int returns = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 176) continue;
            method.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new MethodInsnNode(184, HOOKS, "endExtendedWorldgenHeight", "()V", false)}));
            ++returns;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one Deadly World floor scan lower bound, patched " + patched);
        FFDHeightTransformer.require(returns == 2, "Expected two Deadly World floor-feature returns, patched " + returns);
        LOGGER.info("Patched Deadly World floor-feature lower build-height bound");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformCorpseEntity(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode create = FFDHeightTransformer.findMethod(node, "createFromDeath", "createFromDeath", "(Lnet/minecraft/entity/player/EntityPlayer;Lde/maxhenkel/corpse/Death;)Lde/maxhenkel/corpse/entities/EntityCorpse;");
        int createPatched = 0;
        AbstractInsnNode instruction = create.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            if (instruction.getOpcode() == 14) {
                create.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, HOOKS, "corpseMinY", "(Lnet/minecraft/entity/Entity;)D", false)}));
                create.instructions.remove(instruction);
                ++createPatched;
            }
            instruction = next;
        }
        FFDHeightTransformer.require(createPatched == 2, "Expected two Corpse creation lower bounds, patched " + createPatched);
        MethodNode update = FFDHeightTransformer.findMethod(node, "onUpdate", "func_70071_h_", "()V");
        int comparePatched = 0;
        int teleportPatched = 0;
        AbstractInsnNode instruction2 = update.instructions.getFirst();
        while (instruction2 != null) {
            AbstractInsnNode next = instruction2.getNext();
            if (instruction2.getOpcode() == 14) {
                boolean teleportY;
                AbstractInsnNode previous = FFDHeightTransformer.previousReal(instruction2);
                AbstractInsnNode following = FFDHeightTransformer.nextReal(instruction2);
                boolean positionComparison = previous instanceof FieldInsnNode && previous.getOpcode() == 180 && "D".equals(((FieldInsnNode)previous).desc) && following != null && (following.getOpcode() == 152 || following.getOpcode() == 151);
                boolean bl = teleportY = previous instanceof FieldInsnNode && previous.getOpcode() == 180 && "D".equals(((FieldInsnNode)previous).desc) && following != null && following.getOpcode() == 25;
                if (positionComparison || teleportY) {
                    update.instructions.insertBefore(instruction2, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, HOOKS, "corpseMinY", "(Lnet/minecraft/entity/Entity;)D", false)}));
                    update.instructions.remove(instruction2);
                    if (positionComparison) {
                        ++comparePatched;
                    } else {
                        ++teleportPatched;
                    }
                }
            }
            instruction2 = next;
        }
        FFDHeightTransformer.require(comparePatched == 2, "Expected two Corpse update lower-bound comparisons, patched " + comparePatched);
        FFDHeightTransformer.require(teleportPatched == 1, "Expected one Corpse update lower-bound teleport, patched " + teleportPatched);
        LOGGER.info("Patched Corpse negative-height placement and updates");
        return FFDHeightTransformer.write(node);
    }

    public static void repairMixedHeightOverrides(Object target) {
        MethodNode method;
        ClassNode node = (ClassNode)target;
        if ("net/minecraft/world/World".equals(node.name)) {
            MethodNode method2 = FFDHeightTransformer.findMethodOptional(node, "isOutsideBuildHeight", "func_189509_E", "(Lnet/minecraft/util/math/BlockPos;)Z");
            if (method2 != null && FFDHeightTransformer.isMergedFrom(method2, "github.kasuminova.stellarcore.mixin.minecraft.world_pos_judgement.MixinWorld")) {
                FFDHeightTransformer.replace(method2, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(184, HOOKS, "isOutsideBuildHeight", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z", false), new InsnNode(172)}));
                LOGGER.info("Restored extended-height bounds after StellarCore mixins");
            }
        } else if ("net/minecraft/world/chunk/Chunk".equals(node.name) && (method = FFDHeightTransformer.findMethodOptional(node, "getBlockState", "func_186032_a", "(III)Lnet/minecraft/block/state/IBlockState;")) != null && FFDHeightTransformer.isMergedFrom(method, "org.embeddedt.vintagefix.mixin.chunk_access.ChunkMixin")) {
            FFDHeightTransformer.replace(method, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(21, 1), new VarInsnNode(21, 2), new VarInsnNode(21, 3), new MethodInsnNode(184, HOOKS, "getBlockState", "(Lnet/minecraft/world/chunk/Chunk;III)Lnet/minecraft/block/state/IBlockState;", false), new InsnNode(176)}));
            LOGGER.info("Restored extended-height block access after VintageFix mixins");
        }
    }

    private static boolean isMergedFrom(MethodNode method, String mixin) {
        AnnotationNode annotation = FFDHeightTransformer.findAnnotation(method.visibleAnnotations, "Lorg/spongepowered/asm/mixin/transformer/meta/MixinMerged;");
        if (annotation == null) {
            annotation = FFDHeightTransformer.findAnnotation(method.invisibleAnnotations, "Lorg/spongepowered/asm/mixin/transformer/meta/MixinMerged;");
        }
        if (annotation == null || annotation.values == null) {
            return false;
        }
        int index = 0;
        while (index + 1 < annotation.values.size()) {
            if ("mixin".equals(annotation.values.get(index))) {
                return mixin.equals(annotation.values.get(index + 1));
            }
            index += 2;
        }
        return false;
    }

    private static byte[] transformStellarCoreWorldPosMixin(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.require("github/kasuminova/stellarcore/mixin/minecraft/world_pos_judgement/MixinWorld".equals(node.name), "Unexpected StellarCore world-position mixin class");
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "isOutsideBuildHeight", "func_189509_E", "(Lnet/minecraft/util/math/BlockPos;)Z"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new TypeInsnNode(192, "net/minecraft/world/World"), new VarInsnNode(25, 1), new MethodInsnNode(184, HOOKS, "isOutsideBuildHeight", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z", false), new InsnNode(172)}));
        LOGGER.info("Patched StellarCore world-position bounds for extended height");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformVintageFixChunkMixin(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.require("org/embeddedt/vintagefix/mixin/chunk_access/ChunkMixin".equals(node.name), "Unexpected VintageFix ChunkMixin class");
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getBlockState", "func_186032_a", "(III)Lnet/minecraft/block/state/IBlockState;"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new TypeInsnNode(192, "net/minecraft/world/chunk/Chunk"), new VarInsnNode(21, 1), new VarInsnNode(21, 2), new VarInsnNode(21, 3), new MethodInsnNode(184, HOOKS, "getBlockState", "(Lnet/minecraft/world/chunk/Chunk;III)Lnet/minecraft/block/state/IBlockState;", false), new InsnNode(176)}));
        LOGGER.info("Patched VintageFix 0.7.0 ChunkMixin for FFD height storage");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformNothiriumWorldUtil(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.require("meldexun/nothirium/mc/util/WorldUtil".equals(node.name), "Unexpected Nothirium WorldUtil class");
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getSection", "getSection", "(Lnet/minecraft/world/World;III)Lnet/minecraft/world/chunk/storage/ExtendedBlockStorage;"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(21, 1), new VarInsnNode(21, 2), new VarInsnNode(21, 3), new MethodInsnNode(184, CLIENT_HOOKS, "getNothiriumSection", "(Lnet/minecraft/world/World;III)Lnet/minecraft/world/chunk/storage/ExtendedBlockStorage;", false), new InsnNode(176)}));
        LOGGER.info("Patched Nothirium WorldUtil section lookup for signed height");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformNothiriumRenderChunk(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.require("meldexun/nothirium/mc/renderer/chunk/RenderChunk".equals(node.name), "Unexpected Nothirium RenderChunk class");
        LabelNode outsideWorld = new LabelNode();
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "markDirty", "markDirty", "()V"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(182, node.name, "getSectionY", "()I", false), new MethodInsnNode(184, CLIENT_HOOKS, "isNothiriumSectionInWorld", "(I)Z", false), new JumpInsnNode(153, outsideWorld), new VarInsnNode(25, 0), new MethodInsnNode(183, "meldexun/nothirium/renderer/chunk/AbstractRenderChunk", "markDirty", "()V", false), new InsnNode(177), outsideWorld, new FrameNode(3, 0, null, 0, null), new VarInsnNode(25, 0), new MethodInsnNode(182, node.name, "getVisibility", "()Lmeldexun/nothirium/util/VisibilitySet;", false), new MethodInsnNode(182, "meldexun/nothirium/util/VisibilitySet", "setAllVisible", "()V", false), new InsnNode(177)}));
        LOGGER.info("Patched Nothirium RenderChunk dirty marking for signed height");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformNothiriumRenderManager(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.require("meldexun/nothirium/mc/renderer/ChunkRenderManager".equals(node.name), "Unexpected Nothirium ChunkRenderManager class");
        MethodNode allChanged = FFDHeightTransformer.findMethod(node, "allChanged", "allChanged", "()V");
        int patchedInit = 0;
        for (AbstractInsnNode instruction = allChanged.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode) || instruction.getOpcode() != 185 || !"init".equals(((MethodInsnNode)instruction).name) || !"(III)V".equals(((MethodInsnNode)instruction).desc)) continue;
            AbstractInsnNode zLoad = FFDHeightTransformer.previousReal(instruction);
            AbstractInsnNode yLoad = FFDHeightTransformer.previousReal(zLoad);
            AbstractInsnNode xLoad = FFDHeightTransformer.previousReal(yLoad);
            FFDHeightTransformer.require(xLoad instanceof VarInsnNode && yLoad instanceof VarInsnNode && zLoad instanceof VarInsnNode && xLoad.getOpcode() == 21 && yLoad.getOpcode() == 21 && zLoad.getOpcode() == 21, "Unexpected Nothirium render-grid init shape");
            int renderDistanceLocal = ((VarInsnNode)xLoad).var;
            InsnList replacement = FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(21, renderDistanceLocal), new MethodInsnNode(184, CLIENT_HOOKS, "nothiriumVerticalRenderDistance", "(I)I", false)});
            allChanged.instructions.insertBefore(yLoad, replacement);
            allChanged.instructions.remove(yLoad);
            ++patchedInit;
            break;
        }
        FFDHeightTransformer.require(patchedInit == 1, "Expected one Nothirium render-grid init, patched " + patchedInit);
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "totalSections", "totalSections", "()I"), FFDHeightTransformer.list(new AbstractInsnNode[]{new MethodInsnNode(184, "net/minecraft/client/Minecraft", "func_71410_x", "()Lnet/minecraft/client/Minecraft;", false), new FieldInsnNode(180, "net/minecraft/client/Minecraft", "field_71474_y", "Lnet/minecraft/client/settings/GameSettings;"), new FieldInsnNode(180, "net/minecraft/client/settings/GameSettings", "field_151451_c", "I"), new MethodInsnNode(184, CLIENT_HOOKS, "nothiriumTotalSections", "(I)I", false), new InsnNode(172)}));
        LOGGER.info("Patched Nothirium render-grid height and section count");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformNothiriumCompileTask(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.require("meldexun/nothirium/mc/renderer/chunk/RenderChunkTaskCompile".equals(node.name), "Unexpected Nothirium RenderChunkTaskCompile class");
        MethodNode compile = FFDHeightTransformer.findMethod(node, "compileSection", "compileSection", "()Lmeldexun/nothirium/api/renderer/chunk/RenderChunkTaskResult;");
        FieldInsnNode queueField = null;
        for (AbstractInsnNode instruction = compile.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof FieldInsnNode) || instruction.getOpcode() != 178 || !"Ljava/util/concurrent/BlockingQueue;".equals(((FieldInsnNode)instruction).desc)) continue;
            queueField = (FieldInsnNode)instruction;
            break;
        }
        FFDHeightTransformer.require(queueField != null, "Missing Nothirium compile buffer queue");
        LabelNode permitAcquired = new LabelNode();
        compile.instructions.insertBefore((AbstractInsnNode)queueField, FFDHeightTransformer.list(new AbstractInsnNode[]{new MethodInsnNode(184, CLIENT_HOOKS, "acquireNothiriumBufferPermit", "()Z", false), new JumpInsnNode(154, permitAcquired), new FieldInsnNode(178, "meldexun/nothirium/api/renderer/chunk/RenderChunkTaskResult", "CANCELLED", "Lmeldexun/nothirium/api/renderer/chunk/RenderChunkTaskResult;"), new InsnNode(176), permitAcquired, new FrameNode(3, 0, null, 0, null)}));
        MethodNode freeBuffer = FFDHeightTransformer.findMethod(node, "freeBuffer", "freeBuffer", "(Lnet/minecraft/client/renderer/RegionRenderCacheBuilder;)V");
        int patchedRelease = 0;
        for (AbstractInsnNode instruction = freeBuffer.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode) || !"java/util/concurrent/BlockingQueue".equals(((MethodInsnNode)instruction).owner) || !"add".equals(((MethodInsnNode)instruction).name) || !"(Ljava/lang/Object;)Z".equals(((MethodInsnNode)instruction).desc)) continue;
            MethodInsnNode replacement = (MethodInsnNode)instruction;
            replacement.setOpcode(184);
            replacement.owner = CLIENT_HOOKS;
            replacement.name = "releaseNothiriumBuffer";
            replacement.desc = "(Ljava/util/concurrent/BlockingQueue;Lnet/minecraft/client/renderer/RegionRenderCacheBuilder;)V";
            replacement.itf = false;
            AbstractInsnNode pop = FFDHeightTransformer.nextReal((AbstractInsnNode)replacement);
            FFDHeightTransformer.require(pop != null && pop.getOpcode() == 87, "Missing Nothirium buffer queue result discard");
            freeBuffer.instructions.remove(pop);
            ++patchedRelease;
        }
        FFDHeightTransformer.require(patchedRelease == 1, "Expected one Nothirium compile buffer release, patched " + patchedRelease);
        LOGGER.info("Patched Nothirium compile buffers with bounded direct-memory permits");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformNothiriumVerticalDirection(String className, byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.require(className.replace('.', '/').equals(node.name), "Unexpected Nothirium Direction class");
        MethodNode method = FFDHeightTransformer.findMethod(node, "isFaceCulled", "isFaceCulled", "(Lmeldexun/nothirium/api/renderer/chunk/IRenderChunk;DDD)Z");
        if (className.endsWith("$1")) {
            int patched = 0;
            for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
                if (!(instruction instanceof IntInsnNode) || instruction.getOpcode() != 16 || ((IntInsnNode)instruction).operand != 16) continue;
                method.instructions.insertBefore(instruction, (AbstractInsnNode)new MethodInsnNode(184, CLIENT_HOOKS, "currentWorldMaxSectionYExclusive", "()I", false));
                method.instructions.remove(instruction);
                ++patched;
                break;
            }
            FFDHeightTransformer.require(patched == 1, "Expected one Nothirium upper section boundary, patched " + patched);
        } else {
            int patched = 0;
            for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
                if (!(instruction instanceof JumpInsnNode) || instruction.getOpcode() != 156) continue;
                method.instructions.insertBefore(instruction, (AbstractInsnNode)new MethodInsnNode(184, CLIENT_HOOKS, "currentWorldMinSectionY", "()I", false));
                ((JumpInsnNode)instruction).setOpcode(162);
                ++patched;
                break;
            }
            FFDHeightTransformer.require(patched == 1, "Expected one Nothirium lower section boundary, patched " + patched);
        }
        LOGGER.info("Patched Nothirium vertical face culling for {}", (Object)node.name);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformDistantHorizonsChunkWrapper(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.require("com/seibel/distanthorizons/common/wrappers/chunk/ChunkWrapper".equals(node.name), "Unexpected Distant Horizons ChunkWrapper class");
        String chunkDesc = "Lnet/minecraft/world/chunk/Chunk;";
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getHeight", "getHeight", "(" + chunkDesc + ")I"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, HOOKS, "maxYInclusive", "(" + chunkDesc + ")I", false), new InsnNode(172)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getInclusiveMinBuildHeight", "getInclusiveMinBuildHeight", "(" + chunkDesc + ")I"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, HOOKS, "minY", "(" + chunkDesc + ")I", false), new InsnNode(172)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getExclusiveMaxBuildHeight", "getExclusiveMaxBuildHeight", "(" + chunkDesc + ")I"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, HOOKS, "maxYExclusive", "(" + chunkDesc + ")I", false), new InsnNode(172)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getMinNonEmptyHeight", "getMinNonEmptyHeight", "()I"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, "chunk", chunkDesc), new MethodInsnNode(184, HOOKS, "distantHorizonsMinNonEmptyHeight", "(" + chunkDesc + ")I", false), new InsnNode(172)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getMaxNonEmptyHeight", "getMaxNonEmptyHeight", "()I"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, "chunk", chunkDesc), new MethodInsnNode(184, HOOKS, "distantHorizonsMaxNonEmptyHeight", "(" + chunkDesc + ")I", false), new InsnNode(172)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getChunkSectionMinHeight", "getChunkSectionMinHeight", "(I)I"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(21, 1), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, "chunk", chunkDesc), new MethodInsnNode(184, HOOKS, "sectionBaseYForChunkIndex", "(I" + chunkDesc + ")I", false), new InsnNode(172)}));
        LOGGER.info("Patched Distant Horizons chunk height and storage ordering");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformDistantHorizonsLevelWrapper(String className, byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.require(className.replace('.', '/').equals(node.name), "Unexpected Distant Horizons level wrapper class");
        FieldNode levelField = null;
        for (FieldNode field : node.fields) {
            if (!"level".equals(field.name) || !field.desc.startsWith("Lnet/minecraft/")) continue;
            levelField = field;
            break;
        }
        FFDHeightTransformer.require(levelField != null, "Missing Distant Horizons wrapped level field");
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getMinHeight", "getMinHeight", "()I"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, levelField.name, levelField.desc), new MethodInsnNode(184, HOOKS, "minY", "(Lnet/minecraft/world/World;)I", false), new InsnNode(172)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getMaxHeight", "getMaxHeight", "()I"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, levelField.name, levelField.desc), new MethodInsnNode(184, HOOKS, "maxYExclusive", "(Lnet/minecraft/world/World;)I", false), new InsnNode(172)}));
        LOGGER.info("Patched Distant Horizons level height for {}", (Object)node.name);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformNetherApiChunkGenerator(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        int patched = 0;
        for (MethodNode method : node.methods) {
            for (AbstractInsnNode[] instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
                if (!(instruction instanceof MethodInsnNode)) continue;
                MethodInsnNode call = (MethodInsnNode)instruction;
                if (!"getActualHeight".equals(call.name) && !"func_72940_L".equals(call.name) || !"()I".equals(call.desc)) continue;
                method.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, HOOKS, "netherApiGenerationHeight", "(Lnet/minecraft/world/World;)I", false));
                ++patched;
            }
        }
        FFDHeightTransformer.require(patched == 3, "Expected three Nether API generation-height calls, patched " + patched);
        String hooks = "xy177/farmersfuturedelight/common/world/nether/NetherApiCompat";
        MethodNode locate = FFDHeightTransformer.findMethod(node, "getNearestStructurePos", "func_180513_a", "(Lnet/minecraft/world/World;Ljava/lang/String;Lnet/minecraft/util/math/BlockPos;Z)Lnet/minecraft/util/math/BlockPos;");
        for (AbstractInsnNode instruction : locate.instructions.toArray()) {
            if (instruction.getOpcode() != 176) continue;
            locate.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(25, 3), new VarInsnNode(21, 4), new MethodInsnNode(184, hooks, "locateStructure", "(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/world/World;Ljava/lang/String;Lnet/minecraft/util/math/BlockPos;Z)Lnet/minecraft/util/math/BlockPos;", false)}));
        }
        MethodNode inside = FFDHeightTransformer.findMethod(node, "isInsideStructure", "func_193414_a", "(Lnet/minecraft/world/World;Ljava/lang/String;Lnet/minecraft/util/math/BlockPos;)Z");
        for (AbstractInsnNode instruction : inside.instructions.toArray()) {
            if (instruction.getOpcode() != 172) continue;
            inside.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(25, 3), new MethodInsnNode(184, hooks, "isInsideStructure", "(ZLnet/minecraft/world/World;Ljava/lang/String;Lnet/minecraft/util/math/BlockPos;)Z", false)}));
        }
        MethodNode spawns = FFDHeightTransformer.findMethod(node, "getPossibleCreatures", "func_177458_a", "(Lnet/minecraft/entity/EnumCreatureType;Lnet/minecraft/util/math/BlockPos;)Ljava/util/List;");
        int spawnCalls = 0;
        for (AbstractInsnNode instruction : spawns.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/world/biome/Biome".equals(call.owner) || !"getSpawnableList".equals(call.name) && !"func_76747_a".equals(call.name) || !"(Lnet/minecraft/entity/EnumCreatureType;)Ljava/util/List;".equals(call.desc)) continue;
            spawns.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, hooks, "getBiomeSpawns", "(Lnet/minecraft/world/biome/Biome;Lnet/minecraft/entity/EnumCreatureType;)Ljava/util/List;", false));
            ++spawnCalls;
        }
        FFDHeightTransformer.require(spawnCalls == 1, "Expected one Nether API biome spawn-list call, patched " + spawnCalls);
        LOGGER.info("Patched Nether API generation height, FFD structure queries and biome spawns");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformForgeHooksClient(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "getSkyBlendColour", "getSkyBlendColour", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)I");
        LabelNode smoothBlend = new LabelNode();
        method.instructions.insertBefore(method.instructions.getFirst(), FFDHeightTransformer.list(new AbstractInsnNode[]{new FieldInsnNode(178, CONFIG, "smoothBiomeSkyColors", "Z"), new JumpInsnNode(154, smoothBlend), new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(184, CLIENT_HOOKS, "getDirectBiomeSkyColour", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)I", false), new InsnNode(172), smoothBlend, new FrameNode(3, 0, null, 0, null)}));
        LOGGER.info("Patched optional biome sky-color blending");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformBoat(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "checkInWater", "func_184446_u", "()Z");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof LdcInsnNode) || !Double.valueOf(Double.MIN_VALUE).equals(((LdcInsnNode)instruction).cst)) continue;
            ((LdcInsnNode)instruction).cst = Double.NEGATIVE_INFINITY;
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one boat water-level sentinel, patched " + patched);
        MethodNode update = FFDHeightTransformer.findMethod(node, "onUpdate", "func_70071_h_", "()V");
        int pickupChecks = 0;
        for (AbstractInsnNode instruction : update.instructions.toArray()) {
            if (!(instruction instanceof TypeInsnNode) || instruction.getOpcode() != 193 || !"net/minecraft/entity/passive/EntityWaterMob".equals(((TypeInsnNode)instruction).desc)) continue;
            update.instructions.set(instruction, (AbstractInsnNode)new MethodInsnNode(184, GAMEPLAY_HOOKS, "cannotBePickedUpByBoat", "(Lnet/minecraft/entity/Entity;)Z", false));
            ++pickupChecks;
        }
        FFDHeightTransformer.require(pickupChecks == 1, "Expected one boat automatic pickup check, patched " + pickupChecks);
        LOGGER.info("Patched boat water-level detection for negative heights");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformRenderBoat(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "setupRotation", "func_188311_a", "(Lnet/minecraft/entity/item/EntityBoat;FF)V");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/client/renderer/GlStateManager".equals(call.owner) || !"(FFF)V".equals(call.desc) || !"scale".equals(call.name) && !"func_179152_a".equals(call.name)) continue;
            method.instructions.insertBefore((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(23, 3), new MethodInsnNode(184, CLIENT_BUBBLE_COLUMN_HOOKS, "applyBoatRotation", "(Lnet/minecraft/entity/item/EntityBoat;F)V", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one boat render scale call, patched " + patched);
        LOGGER.info("Patched boat bubble-column rocking render");
        return FFDHeightTransformer.writeWithFrames(node);
    }

    private static byte[] transformRenderMooshroom(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        if (node.name.endsWith("/LayerMooshroomMushroom")) {
            int mushrooms = 0;
            for (MethodNode layerMethod : node.methods) {
                for (AbstractInsnNode instruction = layerMethod.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
                    FieldInsnNode field;
                    if (!(instruction instanceof FieldInsnNode) || (field = (FieldInsnNode)instruction).getOpcode() != 178 || !"net/minecraft/init/Blocks".equals(field.owner) || !"RED_MUSHROOM".equals(field.name) && !"field_150337_Q".equals(field.name)) continue;
                    layerMethod.instructions.insert((AbstractInsnNode)field, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, "xy177/farmersfuturedelight/client/FFDClientMooshroomHooks", "getMushroom", "(Lnet/minecraft/block/BlockBush;Lnet/minecraft/entity/passive/EntityMooshroom;)Lnet/minecraft/block/BlockBush;", false)}));
                    ++mushrooms;
                }
            }
            FFDHeightTransformer.require(mushrooms == 3, "Expected three mooshroom mushrooms, patched " + mushrooms);
            return FFDHeightTransformer.writeWithFrames(node);
        }
        MethodNode constructor = FFDHeightTransformer.findMethod(node, "<init>", "<init>", "(Lnet/minecraft/client/renderer/entity/RenderManager;)V");
        int models = 0;
        for (AbstractInsnNode instruction = constructor.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction instanceof TypeInsnNode && instruction.getOpcode() == 187 && "net/minecraft/client/model/ModelCow".equals(((TypeInsnNode)instruction).desc)) {
                ((TypeInsnNode)instruction).desc = "xy177/farmersfuturedelight/client/model/ModelMooshroom";
                ++models;
                continue;
            }
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/client/model/ModelCow".equals(call.owner) || !"<init>".equals(call.name)) continue;
            call.owner = "xy177/farmersfuturedelight/client/model/ModelMooshroom";
        }
        FFDHeightTransformer.require(models == 1, "Expected one mooshroom model, patched " + models);
        MethodNode method = FFDHeightTransformer.findMethod(node, "getEntityTexture", "func_110775_a", "(Lnet/minecraft/entity/passive/EntityMooshroom;)Lnet/minecraft/util/ResourceLocation;");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 176) continue;
            method.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new InsnNode(95), new MethodInsnNode(184, "xy177/farmersfuturedelight/client/FFDClientMooshroomHooks", "getTexture", "(Lnet/minecraft/entity/passive/EntityMooshroom;Lnet/minecraft/util/ResourceLocation;)Lnet/minecraft/util/ResourceLocation;", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one mooshroom texture return, patched " + patched);
        LOGGER.info("Patched mooshroom variant texture selection");
        return FFDHeightTransformer.writeWithFrames(node);
    }

    private static byte[] transformOptimizedWorldRenderer(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode minimum = FFDHeightTransformer.findMethodOptional(node, "getMinimumBuildHeight", "getMinimumBuildHeight", "()I");
        MethodNode maximum = FFDHeightTransformer.findMethodOptional(node, "getMaximumBuildHeight", "getMaximumBuildHeight", "()I");
        if (minimum == null && maximum == null) {
            LOGGER.info("Optimized renderer {} delegates build height to its section manager", (Object)node.name);
            return basicClass;
        }
        FFDHeightTransformer.require(minimum != null && maximum != null, "Expected matching optimized renderer build-height methods");
        FieldInsnNode worldField = null;
        for (AbstractInsnNode instruction = maximum.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof FieldInsnNode) || instruction.getOpcode() != 180) continue;
            worldField = (FieldInsnNode)instruction;
            break;
        }
        FFDHeightTransformer.require(worldField != null, "Missing optimized renderer world field");
        FFDHeightTransformer.replace(minimum, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, worldField.owner, worldField.name, worldField.desc), new TypeInsnNode(192, "net/minecraft/world/World"), new MethodInsnNode(184, HOOKS, "minY", "(Lnet/minecraft/world/World;)I", false), new InsnNode(172)}));
        LOGGER.info("Patched optimized renderer minimum build height for {}", (Object)node.name);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformOptimizedSectionManager(byte[] basicClass) {
        MethodInsnNode call;
        AbstractInsnNode instruction;
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode create = null;
        for (MethodNode method : node.methods) {
            if (!"create".equals(method.name) || (method.access & 8) == 0 || !method.desc.endsWith(")L" + node.name + ";")) continue;
            create = method;
            break;
        }
        FFDHeightTransformer.require(create != null, "Missing optimized section-manager factory");
        int rangesPatched = 0;
        int rangeCallsPatched = 0;
        for (instruction = create.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode) || instruction.getOpcode() != 184) continue;
            call = (MethodInsnNode)instruction;
            if (!"com/dhj/actinium/compat/depthsupdate/DepthsUpdateCompat".equals(call.owner) || !"(Lnet/minecraft/world/World;)I".equals(call.desc)) continue;
            if ("getMinSection".equals(call.name)) {
                call.owner = HOOKS;
                call.name = "minSectionY";
                ++rangeCallsPatched;
                continue;
            }
            if (!"getMaxSection".equals(call.name)) continue;
            call.owner = HOOKS;
            call.name = "maxSectionYExclusive";
            ++rangeCallsPatched;
        }
        FFDHeightTransformer.require(rangeCallsPatched == 0 || rangeCallsPatched == 2, "Expected both optimized renderer section-range calls, patched " + rangeCallsPatched);
        if (rangeCallsPatched == 2) {
            rangesPatched = 1;
        }
        for (instruction = create.instructions.getFirst(); rangesPatched == 0 && instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode) || instruction.getOpcode() != 183) continue;
            call = (MethodInsnNode)instruction;
            if (!node.name.equals(call.owner) || !"<init>".equals(call.name) || !call.desc.endsWith(";II)V")) continue;
            AbstractInsnNode maximum = FFDHeightTransformer.previousReal(instruction);
            AbstractInsnNode minimum = FFDHeightTransformer.previousReal(maximum);
            FFDHeightTransformer.require(minimum != null && minimum.getOpcode() == 3, "Missing optimized renderer minimum-section constant");
            FFDHeightTransformer.require(maximum instanceof IntInsnNode && maximum.getOpcode() == 16 && ((IntInsnNode)maximum).operand == 16, "Missing optimized renderer maximum-section constant");
            create.instructions.insertBefore(minimum, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, HOOKS, "minSectionY", "(Lnet/minecraft/world/World;)I", false)}));
            create.instructions.remove(minimum);
            create.instructions.insertBefore(maximum, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, HOOKS, "maxSectionYExclusive", "(Lnet/minecraft/world/World;)I", false)}));
            create.instructions.remove(maximum);
            ++rangesPatched;
        }
        FFDHeightTransformer.require(rangesPatched == 1, "Expected one optimized renderer section range, patched " + rangesPatched);
        MethodNode empty = FFDHeightTransformer.findMethod(node, "isSectionVisuallyEmpty", "isSectionVisuallyEmpty", "(III)Z");
        FieldInsnNode worldField = null;
        for (AbstractInsnNode instruction2 = empty.instructions.getFirst(); instruction2 != null; instruction2 = instruction2.getNext()) {
            if (!(instruction2 instanceof FieldInsnNode) || instruction2.getOpcode() != 180 || !"Lnet/minecraft/client/multiplayer/WorldClient;".equals(((FieldInsnNode)instruction2).desc)) continue;
            worldField = (FieldInsnNode)instruction2;
            break;
        }
        FFDHeightTransformer.require(worldField != null, "Missing optimized section-manager world field");
        FFDHeightTransformer.replace(empty, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, worldField.owner, worldField.name, worldField.desc), new VarInsnNode(21, 1), new VarInsnNode(21, 2), new VarInsnNode(21, 3), new MethodInsnNode(184, HOOKS, "isSectionVisuallyEmpty", "(Lnet/minecraft/world/World;III)Z", false), new InsnNode(172)}));
        LOGGER.info("Patched optimized render section range and storage lookup for {}", (Object)node.name);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformOptimizedWorldSlice(byte[] basicClass) {
        AbstractInsnNode instruction;
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode prepare = null;
        for (MethodNode method : node.methods) {
            if (!"prepare".equals(method.name) || (method.access & 8) == 0) continue;
            prepare = method;
            break;
        }
        FFDHeightTransformer.require(prepare != null, "Missing optimized world-slice prepare method");
        int patched = 0;
        for (instruction = prepare.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode) || instruction.getOpcode() != 184) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"com/dhj/actinium/compat/depthsupdate/DepthsUpdateCompat".equals(call.owner) || !"toStorageIndex".equals(call.name) || !"(Lnet/minecraft/world/World;I)I".equals(call.desc)) continue;
            call.owner = HOOKS;
            call.name = "storageIndexForSectionY";
            ++patched;
        }
        for (instruction = prepare.instructions.getFirst(); patched == 0 && instruction != null; instruction = instruction.getNext()) {
            AbstractInsnNode store;
            if (!(instruction instanceof MethodInsnNode) || !"y".equals(((MethodInsnNode)instruction).name) || !"()I".equals(((MethodInsnNode)instruction).desc) || !((store = FFDHeightTransformer.nextReal(instruction)) instanceof VarInsnNode) || store.getOpcode() != 54) continue;
            int sectionY = ((VarInsnNode)store).var;
            AbstractInsnNode lowerLoad = FFDHeightTransformer.nextReal(store);
            AbstractInsnNode lowerJump = FFDHeightTransformer.nextReal(lowerLoad);
            AbstractInsnNode upperLoad = FFDHeightTransformer.nextReal(lowerJump);
            AbstractInsnNode storageLoad = FFDHeightTransformer.nextReal(upperLoad);
            AbstractInsnNode storageLength = FFDHeightTransformer.nextReal(storageLoad);
            AbstractInsnNode upperJump = FFDHeightTransformer.nextReal(storageLength);
            if (!(lowerLoad instanceof VarInsnNode) || lowerLoad.getOpcode() != 21 || ((VarInsnNode)lowerLoad).var != sectionY || !(lowerJump instanceof JumpInsnNode) || lowerJump.getOpcode() != 155 || !(upperLoad instanceof VarInsnNode) || upperLoad.getOpcode() != 21 || ((VarInsnNode)upperLoad).var != sectionY || !(storageLoad instanceof VarInsnNode) || storageLoad.getOpcode() != 25 || storageLength.getOpcode() != 190 || !(upperJump instanceof JumpInsnNode) || upperJump.getOpcode() != 161) continue;
            prepare.instructions.insert(store, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(21, sectionY), new VarInsnNode(25, 0), new MethodInsnNode(184, HOOKS, "storageIndexForSectionY", "(ILnet/minecraft/world/World;)I", false), new VarInsnNode(54, sectionY)}));
            ++patched;
            break;
        }
        if (patched == 0) {
            for (instruction = prepare.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
                AbstractInsnNode index;
                if (instruction.getOpcode() != 50 || !((index = FFDHeightTransformer.previousReal(instruction)) instanceof MethodInsnNode) || !"y".equals(((MethodInsnNode)index).name) || !"()I".equals(((MethodInsnNode)index).desc)) continue;
                prepare.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, HOOKS, "storageIndexForSectionY", "(ILnet/minecraft/world/World;)I", false)}));
                ++patched;
            }
        }
        FFDHeightTransformer.require(patched == 1, "Expected one optimized world-slice storage lookup, patched " + patched);
        LOGGER.info("Patched optimized world-slice section mapping for {}", (Object)node.name);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformOptimizedClonedSection(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        String legacyDescriptor = "(Lnet/minecraft/world/chunk/Chunk;I)Lnet/minecraft/world/chunk/storage/ExtendedBlockStorage;";
        MethodNode method = FFDHeightTransformer.findMethodOptional(node, "getChunkSection", "getChunkSection", legacyDescriptor);
        int chunkLocal = 0;
        int sectionLocal = 1;
        if (method == null) {
            method = FFDHeightTransformer.findMethodOptional(node, "getChunkSection", "getChunkSection", "(Lnet/minecraft/world/World;Lnet/minecraft/world/chunk/Chunk;I)Lnet/minecraft/world/chunk/storage/ExtendedBlockStorage;");
            chunkLocal = 1;
            sectionLocal = 2;
        }
        FFDHeightTransformer.require(method != null, "Missing optimized cloned-section storage method");
        FFDHeightTransformer.replace(method, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, chunkLocal), new VarInsnNode(21, sectionLocal), new MethodInsnNode(184, HOOKS, "getStorageForSectionY", "(Lnet/minecraft/world/chunk/Chunk;I)Lnet/minecraft/world/chunk/storage/ExtendedBlockStorage;", false), new InsnNode(176)}));
        LOGGER.info("Patched optimized cloned-section storage mapping for {}", (Object)node.name);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformPulsarWorldUtil(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "getHeightContext", "getHeightContext", "(Lnet/minecraft/world/World;)Lcom/sumirelabs/pulsar/util/WorldHeightContext;");
        FFDHeightTransformer.replace(method, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, PULSAR_HOOKS, "getHeightContext", "(Lnet/minecraft/world/World;)Ljava/lang/Object;", false), new TypeInsnNode(192, "com/sumirelabs/pulsar/util/WorldHeightContext"), new InsnNode(176)}));
        LOGGER.info("Patched Pulsar height-context integration");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformPulsarDevClass(String className, byte[] basicClass) {
        if (FFDHeightTransformer.classMajorVersion(basicClass) != 69) {
            return basicClass;
        }
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.require(node.name.equals(className.replace('.', '/')), "Unexpected Pulsar class structure for " + className);
        int definitions = 0;
        int methodCalls = 0;
        int fieldAccesses = 0;
        for (MethodNode method : node.methods) {
            String mappedDefinition = FFDHeightTransformer.mapPulsarDevClassMethod(node.name, method.name, method.desc);
            if (!mappedDefinition.equals(method.name)) {
                method.name = mappedDefinition;
                ++definitions;
            }
            for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
                String mapped;
                if (instruction instanceof MethodInsnNode) {
                    MethodInsnNode call = (MethodInsnNode)instruction;
                    mapped = FFDHeightTransformer.mapPulsarDevClassMethod(call.owner, call.name, call.desc);
                    if (mapped.equals(call.name)) continue;
                    call.name = mapped;
                    ++methodCalls;
                    continue;
                }
                if (!(instruction instanceof FieldInsnNode)) continue;
                FieldInsnNode access = (FieldInsnNode)instruction;
                mapped = FFDHeightTransformer.mapPulsarDevClassField(access.owner, access.name, access.desc);
                if (mapped.equals(access.name)) continue;
                access.name = mapped;
                ++fieldAccesses;
            }
        }
        int patched = definitions + methodCalls + fieldAccesses;
        if (patched == 0) {
            return basicClass;
        }
        LOGGER.info("Remapped Pulsar 0.2.4-dev class {}: {} definitions, {} method calls, {} field accesses", (Object)className, (Object)definitions, (Object)methodCalls, (Object)fieldAccesses);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformPulsarDevMixin(String className, byte[] basicClass) {
        String mapped;
        if (FFDHeightTransformer.classMajorVersion(basicClass) != 69) {
            return basicClass;
        }
        ClassNode node = FFDHeightTransformer.read(basicClass);
        String targetOwner = PULSAR_DEV_MIXIN_TARGETS.get(className);
        FFDHeightTransformer.require(targetOwner != null && node.name.equals(className.replace('.', '/')), "Unexpected Pulsar mixin class structure for " + className);
        int definitions = 0;
        int annotations = 0;
        int instructions = 0;
        for (FieldNode field : node.fields) {
            if (!FFDHeightTransformer.hasPulsarMixinAnnotation(field.visibleAnnotations, "Lorg/spongepowered/asm/mixin/Shadow;") || (mapped = FFDHeightTransformer.mapPulsarField(targetOwner, field.name, field.desc)).equals(field.name)) continue;
            field.name = mapped;
            ++definitions;
        }
        for (MethodNode method : node.methods) {
            if ((FFDHeightTransformer.hasPulsarMixinAnnotation(method.visibleAnnotations, "Lorg/spongepowered/asm/mixin/Shadow;") || FFDHeightTransformer.hasPulsarMixinAnnotation(method.visibleAnnotations, "Lorg/spongepowered/asm/mixin/Overwrite;")) && !(mapped = FFDHeightTransformer.mapPulsarMethod(targetOwner, method.name, method.desc)).equals(method.name)) {
                method.name = mapped;
                ++definitions;
            }
            annotations += FFDHeightTransformer.remapPulsarMixinAnnotations(method.visibleAnnotations, targetOwner);
            annotations += FFDHeightTransformer.remapPulsarMixinAnnotations(method.invisibleAnnotations, targetOwner);
            for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
                String mapped2;
                String owner;
                if (instruction instanceof MethodInsnNode) {
                    MethodInsnNode call = (MethodInsnNode)instruction;
                    owner = node.name.equals(call.owner) ? targetOwner : call.owner;
                    mapped2 = FFDHeightTransformer.mapPulsarMethod(owner, call.name, call.desc);
                    if (mapped2.equals(call.name)) continue;
                    call.name = mapped2;
                    ++instructions;
                    continue;
                }
                if (!(instruction instanceof FieldInsnNode)) continue;
                FieldInsnNode access = (FieldInsnNode)instruction;
                owner = node.name.equals(access.owner) ? targetOwner : access.owner;
                mapped2 = FFDHeightTransformer.mapPulsarField(owner, access.name, access.desc);
                if (mapped2.equals(access.name)) continue;
                access.name = mapped2;
                ++instructions;
            }
        }
        int patched = definitions + annotations + instructions;
        if (patched == 0) {
            return basicClass;
        }
        LOGGER.info("Remapped Pulsar 0.2.4-dev mixin {}: {} definitions, {} selectors, {} member accesses", (Object)className, (Object)definitions, (Object)annotations, (Object)instructions);
        return FFDHeightTransformer.write(node);
    }

    private static int remapPulsarMixinAnnotations(List<AnnotationNode> annotations, String targetOwner) {
        if (annotations == null) {
            return 0;
        }
        int patched = 0;
        for (AnnotationNode annotation : annotations) {
            patched += FFDHeightTransformer.remapPulsarMixinAnnotation(annotation, targetOwner);
        }
        return patched;
    }

    private static int remapPulsarMixinAnnotation(AnnotationNode annotation, String targetOwner) {
        if (annotation.values == null || !FFDHeightTransformer.pulsarAnnotationRemaps(annotation)) {
            return 0;
        }
        int patched = 0;
        for (int index = 0; index < annotation.values.size(); index += 2) {
            String key = (String)annotation.values.get(index);
            Object value = annotation.values.get(index + 1);
            if ("method".equals(key)) {
                patched += FFDHeightTransformer.remapPulsarMixinSelectorValue(annotation.values, index + 1, value, targetOwner);
                continue;
            }
            if ("target".equals(key)) {
                patched += FFDHeightTransformer.remapPulsarMixinSelectorValue(annotation.values, index + 1, value, targetOwner);
                continue;
            }
            if (value instanceof AnnotationNode) {
                patched += FFDHeightTransformer.remapPulsarMixinAnnotation((AnnotationNode)value, targetOwner);
                continue;
            }
            if (!(value instanceof List)) continue;
            for (Object entry : (List)value) {
                if (!(entry instanceof AnnotationNode)) continue;
                patched += FFDHeightTransformer.remapPulsarMixinAnnotation((AnnotationNode)entry, targetOwner);
            }
        }
        return patched;
    }

    private static int remapPulsarMixinSelectorValue(List<Object> annotationValues, int valueIndex, Object value, String targetOwner) {
        if (value instanceof String) {
            String selector = (String)value;
            String mapped = FFDHeightTransformer.remapPulsarMixinSelector(selector, targetOwner);
            if (!mapped.equals(selector)) {
                annotationValues.set(valueIndex, mapped);
                return 1;
            }
            return 0;
        }
        if (!(value instanceof List)) {
            return 0;
        }
        int patched = 0;
        List entries = (List)value;
        for (int index = 0; index < entries.size(); ++index) {
            String selector;
            String mapped;
            Object entry = entries.get(index);
            if (!(entry instanceof String) || (mapped = FFDHeightTransformer.remapPulsarMixinSelector(selector = (String)entry, targetOwner)).equals(selector)) continue;
            entries.set(index, mapped);
            ++patched;
        }
        return patched;
    }

    private static String remapPulsarMixinSelector(String selector, String targetOwner) {
        if (selector == null || selector.startsWith("<")) {
            return selector;
        }
        if (selector.startsWith("L")) {
            String name;
            int ownerEnd = selector.indexOf(59);
            int methodStart = selector.indexOf(40, ownerEnd + 1);
            if (ownerEnd < 2 || methodStart < 0) {
                return selector;
            }
            String owner = selector.substring(1, ownerEnd);
            String mapped = FFDHeightTransformer.mapPulsarMethod(owner, name = selector.substring(ownerEnd + 1, methodStart), selector.substring(methodStart));
            return mapped.equals(name) ? selector : selector.substring(0, ownerEnd + 1) + mapped + selector.substring(methodStart);
        }
        int methodStart = selector.indexOf(40);
        String name = methodStart < 0 ? selector : selector.substring(0, methodStart);
        String desc = methodStart < 0 ? "" : selector.substring(methodStart);
        String mapped = FFDHeightTransformer.mapPulsarMethod(targetOwner, name, desc);
        return mapped.equals(name) ? selector : mapped + desc;
    }

    private static boolean pulsarAnnotationRemaps(AnnotationNode annotation) {
        if (annotation.values == null) {
            return true;
        }
        for (int index = 0; index < annotation.values.size(); index += 2) {
            if (!"remap".equals(annotation.values.get(index))) continue;
            return !Boolean.FALSE.equals(annotation.values.get(index + 1));
        }
        return true;
    }

    private static boolean hasPulsarMixinAnnotation(List<AnnotationNode> annotations, String desc) {
        if (annotations == null) {
            return false;
        }
        for (AnnotationNode annotation : annotations) {
            if (!desc.equals(annotation.desc)) continue;
            return true;
        }
        return false;
    }

    private static String mapPulsarMethod(String owner, String name, String desc) {
        String mapped = PULSAR_DEV_METHOD_NAMES.get(FFDHeightTransformer.pulsarMemberKey(owner, name, desc));
        if (mapped == null && desc.length() == 0) {
            mapped = PULSAR_DEV_METHOD_NAMES.get(FFDHeightTransformer.pulsarMemberKey(owner, name, ""));
        }
        return mapped == null ? name : mapped;
    }

    private static String mapPulsarField(String owner, String name, String desc) {
        String mapped = PULSAR_DEV_FIELD_NAMES.get(FFDHeightTransformer.pulsarMemberKey(owner, name, desc));
        return mapped == null ? name : mapped;
    }

    private static String mapPulsarDevClassMethod(String owner, String name, String desc) {
        String mapped = PULSAR_DEV_CLASS_METHOD_NAMES.get(FFDHeightTransformer.pulsarMemberKey(owner, name, desc));
        return mapped == null ? name : mapped;
    }

    private static String mapPulsarDevClassField(String owner, String name, String desc) {
        String mapped = PULSAR_DEV_CLASS_FIELD_NAMES.get(FFDHeightTransformer.pulsarMemberKey(owner, name, desc));
        return mapped == null ? name : mapped;
    }

    private static int classMajorVersion(byte[] bytes) {
        return (bytes[6] & 0xFF) << 8 | bytes[7] & 0xFF;
    }

    private static byte[] transformXaeroWriter(String className, byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "getSectionBasedHeight", "getSectionBasedHeight", "(Lnet/minecraft/world/chunk/Chunk;I)I");
        FFDHeightTransformer.replace(method, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(21, 2), new MethodInsnNode(184, HOOKS, "getSectionBasedHeight", "(Lnet/minecraft/world/chunk/Chunk;I)I", false), new InsnNode(172)}));
        if ("xaero.common.minimap.write.MinimapWriter".equals(className)) {
            MethodNode getCaving = FFDHeightTransformer.findMethod(node, "getCaving", "getCaving", "(DDDLnet/minecraft/world/World;)I");
            FFDHeightTransformer.patchXaeroCaveDetector(getCaving, 7);
            MethodNode loadBlockColor = FFDHeightTransformer.findMethodByName(node, "loadBlockColor");
            FFDHeightTransformer.patchXaeroLowYFloor(loadBlockColor, 2, false);
            MethodNode findBlock = FFDHeightTransformer.findMethodByName(node, "findBlock");
            FFDHeightTransformer.patchXaeroMaxYConstants(findBlock, 1, 1);
        } else {
            MethodNode writeChunk = FFDHeightTransformer.findMethodByName(node, "writeChunk");
            FFDHeightTransformer.patchXaeroLowYFloor(writeChunk, 1, true);
            int decodedHeights = FFDHeightTransformer.patchXaeroWorldMapEffectiveHeights(writeChunk, 13);
            FFDHeightTransformer.require(decodedHeights > 0, "Missing Xaero world-map effective-height reads");
            MethodNode loadPixel = FFDHeightTransformer.findMethodByName(node, "loadPixel");
            FFDHeightTransformer.patchXaeroMaxYConstants(loadPixel, 1, 1);
        }
        LOGGER.info("Patched Xaero extended cave-height handling for {}", (Object)node.name);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformXaeroCaveStartCalculator(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "getCaving", "getCaving", "(DDDLnet/minecraft/world/World;)I");
        FFDHeightTransformer.patchXaeroCaveDetector(method, 7);
        LOGGER.info("Patched Xaero world-map cave detector for {}", (Object)node.name);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformXaeroMapProcessor(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "updateCaveStart", "updateCaveStart", "()V");
        String worldField = FFDHeightTransformer.findReferencedField(method, node.name, "Lnet/minecraft/client/multiplayer/WorldClient;");
        int patched = 0;
        int newCaveStartLocal = -1;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            MethodInsnNode clamp;
            if (!(instruction instanceof MethodInsnNode) || (clamp = (MethodInsnNode)instruction).getOpcode() != 184 || !"(III)I".equals(clamp.desc) || !"func_76125_a".equals(clamp.name) && !"clamp".equals(clamp.name)) continue;
            AbstractInsnNode subtract = FFDHeightTransformer.previousReal((AbstractInsnNode)clamp);
            AbstractInsnNode one = FFDHeightTransformer.previousReal(subtract);
            AbstractInsnNode getHeight = FFDHeightTransformer.previousReal(one);
            AbstractInsnNode worldGet = FFDHeightTransformer.previousReal(getHeight);
            AbstractInsnNode loadThis = FFDHeightTransformer.previousReal(worldGet);
            AbstractInsnNode lowerZero = FFDHeightTransformer.previousReal(loadThis);
            FFDHeightTransformer.require(subtract != null && subtract.getOpcode() == 100, "Unexpected Xaero cave clamp upper bound");
            FFDHeightTransformer.require(FFDHeightTransformer.isIntConstant(one, 1) && getHeight instanceof MethodInsnNode, "Unexpected Xaero cave clamp height lookup");
            FFDHeightTransformer.require(worldGet instanceof FieldInsnNode && ((FieldInsnNode)worldGet).name.equals(worldField) && loadThis != null && loadThis.getOpcode() == 25 && FFDHeightTransformer.isIntConstant(lowerZero, 0), "Unexpected Xaero cave clamp lower bound");
            AbstractInsnNode store = FFDHeightTransformer.nextReal((AbstractInsnNode)clamp);
            FFDHeightTransformer.require(store instanceof VarInsnNode && store.getOpcode() == 54, "Unexpected Xaero cave-start result local");
            FFDHeightTransformer.replaceIntConstantWithWorldHook(method, lowerZero, 0, worldField, "Lnet/minecraft/client/multiplayer/WorldClient;", "minY");
            method.instructions.insertBefore(getHeight, (AbstractInsnNode)new MethodInsnNode(184, HOOKS, "maxYInclusive", "(Lnet/minecraft/world/World;)I", false));
            method.instructions.remove(getHeight);
            method.instructions.remove(one);
            method.instructions.remove(subtract);
            newCaveStartLocal = ((VarInsnNode)store).var;
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1 && newCaveStartLocal >= 0, "Expected one Xaero cave-start clamp, patched " + patched);
        int configuredCaveStartLocal = -1;
        int isMapScreenLocal = -1;
        int detectedCaveStartLocal = -1;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction instanceof FieldInsnNode) {
                FieldInsnNode field = (FieldInsnNode)instruction;
                if (instruction.getOpcode() == 178 && "CAVE_MODE_START".equals(field.name)) {
                    configuredCaveStartLocal = FFDHeightTransformer.findNextIntStore(instruction, 8);
                }
            }
            if (instruction instanceof TypeInsnNode && instruction.getOpcode() == 193 && "xaero/map/gui/GuiMap".equals(((TypeInsnNode)instruction).desc)) {
                isMapScreenLocal = FFDHeightTransformer.findNextIntStore(instruction, 16);
            }
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"xaero/map/misc/CaveStartCalculator".equals(call.owner) || !"getCaving".equals(call.name) || !"(DDDLnet/minecraft/world/World;)I".equals(call.desc)) continue;
            detectedCaveStartLocal = FFDHeightTransformer.findNextIntStore(instruction, 4);
        }
        int automaticPreparationPatched = 0;
        int automaticResultPatched = 0;
        if (configuredCaveStartLocal >= 0 && isMapScreenLocal >= 0 && detectedCaveStartLocal >= 0) {
            for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
                if (instruction instanceof JumpInsnNode && instruction.getOpcode() == 160) {
                    AbstractInsnNode minimum = FFDHeightTransformer.previousReal(instruction);
                    AbstractInsnNode caveStartLoad = FFDHeightTransformer.previousReal(minimum);
                    AbstractInsnNode fallthrough = FFDHeightTransformer.nextReal(instruction);
                    if (FFDHeightTransformer.isIntConstant(minimum, Integer.MIN_VALUE) && caveStartLoad instanceof VarInsnNode && caveStartLoad.getOpcode() == 21 && ((VarInsnNode)caveStartLoad).var == newCaveStartLocal && fallthrough instanceof MethodInsnNode && "java/lang/System".equals(((MethodInsnNode)fallthrough).owner) && "currentTimeMillis".equals(((MethodInsnNode)fallthrough).name)) {
                        method.instructions.insertBefore(caveStartLoad, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(21, newCaveStartLocal), new VarInsnNode(21, isMapScreenLocal), new VarInsnNode(21, configuredCaveStartLocal), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, worldField, "Lnet/minecraft/client/multiplayer/WorldClient;"), new MethodInsnNode(184, CLIENT_HOOKS, "prepareXaeroFullMapAutoCaveStart", "(IZILnet/minecraft/world/World;)I", false), new VarInsnNode(54, newCaveStartLocal)}));
                        ++automaticPreparationPatched;
                    }
                }
                if (!(instruction instanceof FieldInsnNode) || instruction.getOpcode() != 180) continue;
                FieldInsnNode field = (FieldInsnNode)instruction;
                AbstractInsnNode store = FFDHeightTransformer.nextReal(instruction);
                if (!"localCaveMode".equals(field.name) || !"I".equals(field.desc) || !(store instanceof VarInsnNode) || store.getOpcode() != 54 || ((VarInsnNode)store).var != newCaveStartLocal) continue;
                method.instructions.insertBefore(store, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(21, isMapScreenLocal), new VarInsnNode(21, configuredCaveStartLocal), new VarInsnNode(21, detectedCaveStartLocal), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, worldField, "Lnet/minecraft/client/multiplayer/WorldClient;"), new MethodInsnNode(184, CLIENT_HOOKS, "resolveXaeroFullMapCaveStart", "(IZIILnet/minecraft/world/World;)I", false)}));
                ++automaticResultPatched;
            }
        }
        if (automaticPreparationPatched != 1 || automaticResultPatched != 1) {
            LOGGER.warn("Xaero full-map automatic cave-state patch incomplete for {}: new={}, configured={}, screen={}, detected={}, preparation={}, result={}", (Object)node.name, (Object)newCaveStartLocal, (Object)configuredCaveStartLocal, (Object)isMapScreenLocal, (Object)detectedCaveStartLocal, (Object)automaticPreparationPatched, (Object)automaticResultPatched);
        } else {
            LOGGER.info("Patched Xaero world-map automatic cave-state ownership for {}", (Object)node.name);
        }
        LOGGER.info("Patched Xaero world-map cave-start range for {}", (Object)node.name);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformXaeroWorldDataReader(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "buildTile", "buildTile", "(Lnet/minecraft/nbt/NBTTagCompound;Lxaero/map/region/MapTile;Lxaero/map/region/MapTileChunk;IIIIIIZZLnet/minecraft/world/World;Lxaero/map/world/MapDimensionTypeInfo;Z)Z");
        FFDHeightTransformer.patchXaeroLowYFloor(method, 12, true);
        FFDHeightTransformer.patchXaeroMaxYConstants(method, 12, 2);
        int sectionOrderingPatched = 0;
        int dimensionHeightPatched = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            if (instruction instanceof MethodInsnNode) {
                MethodInsnNode call = (MethodInsnNode)instruction;
                AbstractInsnNode tagType = FFDHeightTransformer.previousReal(instruction);
                AbstractInsnNode tagName = FFDHeightTransformer.previousReal(tagType);
                AbstractInsnNode store = FFDHeightTransformer.nextReal(instruction);
                if ("net/minecraft/nbt/NBTTagCompound".equals(call.owner) && "(Ljava/lang/String;I)Lnet/minecraft/nbt/NBTTagList;".equals(call.desc) && FFDHeightTransformer.isIntConstant(tagType, 10) && tagName instanceof LdcInsnNode && "Sections".equals(((LdcInsnNode)tagName).cst) && store instanceof VarInsnNode && store.getOpcode() == 58) {
                    int sectionsLocal = ((VarInsnNode)store).var;
                    method.instructions.insert(store, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, sectionsLocal), new VarInsnNode(25, 12), new MethodInsnNode(184, HOOKS, "sortXaeroWorldMapSections", "(Lnet/minecraft/nbt/NBTTagList;Lnet/minecraft/world/World;)Lnet/minecraft/nbt/NBTTagList;", false), new VarInsnNode(58, sectionsLocal)}));
                    ++sectionOrderingPatched;
                }
                if ("xaero/map/world/MapDimensionTypeInfo".equals(call.owner) && "getHeight".equals(call.name) && "()I".equals(call.desc)) {
                    AbstractInsnNode one = FFDHeightTransformer.nextReal(instruction);
                    AbstractInsnNode subtract = FFDHeightTransformer.nextReal(one);
                    FFDHeightTransformer.require(FFDHeightTransformer.isIntConstant(one, 1) && subtract != null && subtract.getOpcode() == 100, "Unexpected Xaero saved-world height expression");
                    method.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new InsnNode(87), new VarInsnNode(25, 12), new MethodInsnNode(184, HOOKS, "maxYInclusive", "(Lnet/minecraft/world/World;)I", false)}));
                    method.instructions.remove(instruction);
                    method.instructions.remove(one);
                    method.instructions.remove(subtract);
                    ++dimensionHeightPatched;
                }
            }
            instruction = next;
        }
        FFDHeightTransformer.require(dimensionHeightPatched == 1, "Expected one Xaero saved-world dimension height, patched " + dimensionHeightPatched);
        FFDHeightTransformer.require(sectionOrderingPatched == 1, "Expected one Xaero saved-world section ordering, patched " + sectionOrderingPatched);
        LOGGER.info("Patched Xaero saved-world cave scanning for {}", (Object)node.name);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformXaeroMapSaveLoad(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "getCacheFolder", "getCacheFolder", "(Ljava/nio/file/Path;)Ljava/nio/file/Path;");
        String mapProcessorField = FFDHeightTransformer.findField(node, "Lxaero/map/MapProcessor;");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            AbstractInsnNode resolve = FFDHeightTransformer.nextReal(instruction);
            if (!"java/lang/StringBuilder".equals(call.owner) || !"toString".equals(call.name) || !"()Ljava/lang/String;".equals(call.desc) || !(resolve instanceof MethodInsnNode) || !"java/nio/file/Path".equals(((MethodInsnNode)resolve).owner) || !"resolve".equals(((MethodInsnNode)resolve).name) || !"(Ljava/lang/String;)Ljava/nio/file/Path;".equals(((MethodInsnNode)resolve).desc)) continue;
            method.instructions.insert(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, mapProcessorField, "Lxaero/map/MapProcessor;"), new MethodInsnNode(182, "xaero/map/MapProcessor", "getWorld", "()Lnet/minecraft/client/multiplayer/WorldClient;", false), new MethodInsnNode(184, CLIENT_HOOKS, "resolveXaeroCacheFolderName", "(Ljava/lang/String;Lnet/minecraft/world/World;)Ljava/lang/String;", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one Xaero cache-folder namespace, patched " + patched);
        LOGGER.info("Patched Xaero extended-height cache namespace for {}", (Object)node.name);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformXaeroMinimapTile(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "getHeight", "getHeight", "(II)I");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 172) continue;
            method.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, "caveLevel", "I"), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, "X", "I"), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, "Z", "I"), new VarInsnNode(21, 1), new VarInsnNode(21, 2), new MethodInsnNode(184, CLIENT_HOOKS, "decodeXaeroMinimapHeight", "(IIIIII)I", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one Xaero minimap height return, patched " + patched);
        LOGGER.info("Patched Xaero minimap cached-height decoding for {}", (Object)node.name);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformXaeroMapTileChunk(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethodByName(node, "updateBuffers");
        int worldLocal = -1;
        int tileLocal = -1;
        int xLocal = -1;
        int zLocal = -1;
        int caveStartLocal = -1;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if ("xaero/map/MapProcessor".equals(call.owner) && "getWorld".equals(call.name) && "()Lnet/minecraft/client/multiplayer/WorldClient;".equals(call.desc)) {
                AbstractInsnNode store = FFDHeightTransformer.nextReal(instruction);
                FFDHeightTransformer.require(store instanceof VarInsnNode && store.getOpcode() == 58, "Unexpected Xaero world-map world local");
                worldLocal = ((VarInsnNode)store).var;
            }
            if ("xaero/map/region/MapTile".equals(call.owner) && "getWrittenCaveStart".equals(call.name) && "()I".equals(call.desc)) {
                AbstractInsnNode tileLoad = FFDHeightTransformer.previousReal(instruction);
                AbstractInsnNode store = FFDHeightTransformer.nextReal(instruction);
                FFDHeightTransformer.require(tileLoad instanceof VarInsnNode && tileLoad.getOpcode() == 25 && store instanceof VarInsnNode && store.getOpcode() == 54, "Unexpected Xaero cave-start local");
                tileLocal = ((VarInsnNode)tileLoad).var;
                caveStartLocal = ((VarInsnNode)store).var;
            }
            if (!"xaero/map/region/MapTile".equals(call.owner) || !"getBlock".equals(call.name) || !"(II)Lxaero/map/region/MapBlock;".equals(call.desc)) continue;
            AbstractInsnNode zLoad = FFDHeightTransformer.previousReal(instruction);
            AbstractInsnNode xLoad = FFDHeightTransformer.previousReal(zLoad);
            FFDHeightTransformer.require(xLoad instanceof VarInsnNode && xLoad.getOpcode() == 21 && zLoad instanceof VarInsnNode && zLoad.getOpcode() == 21, "Unexpected Xaero world-map pixel locals");
            xLocal = ((VarInsnNode)xLoad).var;
            zLocal = ((VarInsnNode)zLoad).var;
        }
        FFDHeightTransformer.require(worldLocal >= 0 && tileLocal >= 0 && caveStartLocal >= 0 && xLocal >= 0 && zLocal >= 0, "Missing Xaero world-map height decoding locals");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"xaero/map/region/texture/RegionTexture".equals(call.owner) && !"xaero/map/region/texture/LeafRegionTexture".equals(call.owner) || !"getHeight".equals(call.name) && !"getTopHeight".equals(call.name) || !"(II)I".equals(call.desc)) continue;
            method.instructions.insert(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(21, caveStartLocal), new VarInsnNode(25, worldLocal), new VarInsnNode(25, tileLocal), new MethodInsnNode(182, "xaero/map/region/MapTile", "getChunkX", "()I", false), new VarInsnNode(25, tileLocal), new MethodInsnNode(182, "xaero/map/region/MapTile", "getChunkZ", "()I", false), new VarInsnNode(21, xLocal), new VarInsnNode(21, zLocal), new MethodInsnNode(184, HOOKS, "decodeXaeroWorldMapHeightAt", "(IILnet/minecraft/world/World;IIII)I", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 2, "Expected two Xaero world-map height reads, patched " + patched);
        LOGGER.info("Patched Xaero world-map cached-height decoding for {}", (Object)node.name);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformXaeroMapBlock(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethodByName(node, "fixHeightType");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            boolean textureHeight;
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            boolean mapBlockHeight = "xaero/map/region/MapBlock".equals(call.owner) && "getEffectiveHeight".equals(call.name) && call.desc.endsWith(")I");
            boolean bl = textureHeight = "xaero/map/region/texture/LeafRegionTexture".equals(call.owner) && "getHeight".equals(call.name) && "(II)I".equals(call.desc);
            if (!mapBlockHeight && !textureHeight) continue;
            method.instructions.insert(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(21, 8), new MethodInsnNode(184, HOOKS, "decodeXaeroHeightNearReference", "(II)I", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 5, "Expected five Xaero world-map slope heights, patched " + patched);
        LOGGER.info("Patched Xaero world-map extended surface slopes for {}", (Object)node.name);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformXaeroCaveOptions(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethodByName(node, "createSlider");
        int patched = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            if (!FFDHeightTransformer.isIntConstant(instruction, 255)) {
                instruction = next;
                continue;
            }
            AbstractInsnNode maxStore = FFDHeightTransformer.nextReal(instruction);
            AbstractInsnNode minStore = FFDHeightTransformer.previousReal(instruction);
            AbstractInsnNode minZero = FFDHeightTransformer.previousReal(minStore);
            if (!(maxStore instanceof VarInsnNode && maxStore.getOpcode() == 54 && minStore instanceof VarInsnNode && minStore.getOpcode() == 54 && FFDHeightTransformer.isIntConstant(minZero, 0))) {
                instruction = next;
                continue;
            }
            method.instructions.insertBefore(minZero, (AbstractInsnNode)new MethodInsnNode(184, CLIENT_HOOKS, "currentWorldMinY", "()I", false));
            method.instructions.remove(minZero);
            method.instructions.insertBefore(instruction, (AbstractInsnNode)new MethodInsnNode(184, CLIENT_HOOKS, "currentWorldMaxYInclusive", "()I", false));
            method.instructions.remove(instruction);
            ++patched;
            instruction = next;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one Xaero cave slider range, patched " + patched);
        LOGGER.info("Patched Xaero cave-mode slider world-height range for {}", (Object)node.name);
        return FFDHeightTransformer.write(node);
    }

    private static void patchXaeroCaveDetector(MethodNode method, int worldLocal) {
        AbstractInsnNode instruction;
        int yLocal = -1;
        int topLocal = -1;
        int lowerBoundPatched = 0;
        for (instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            MethodInsnNode call;
            if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 184 || !"java/lang/Math".equals(call.owner) || !"max".equals(call.name) || !"(II)I".equals(call.desc)) continue;
            AbstractInsnNode lowerZero = FFDHeightTransformer.previousReal(instruction);
            AbstractInsnNode store = FFDHeightTransformer.nextReal(instruction);
            if (!FFDHeightTransformer.isIntConstant(lowerZero, 0) || !(store instanceof VarInsnNode) || store.getOpcode() != 54) continue;
            FFDHeightTransformer.replaceIntConstantWithWorldHook(method, lowerZero, worldLocal, "minY");
            yLocal = ((VarInsnNode)store).var;
            ++lowerBoundPatched;
            break;
        }
        FFDHeightTransformer.require(lowerBoundPatched == 1 && yLocal >= 0, "Missing Xaero cave detector lower bound");
        for (instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof VarInsnNode) || instruction.getOpcode() != 21 || ((VarInsnNode)instruction).var != yLocal) continue;
            AbstractInsnNode bottomStore = FFDHeightTransformer.nextReal(instruction);
            AbstractInsnNode minusOne = FFDHeightTransformer.nextReal(bottomStore);
            AbstractInsnNode topStore = FFDHeightTransformer.nextReal(minusOne);
            if (!(bottomStore instanceof VarInsnNode) || bottomStore.getOpcode() != 54 || !FFDHeightTransformer.isIntConstant(minusOne, -1) || !(topStore instanceof VarInsnNode) || topStore.getOpcode() != 54) continue;
            topLocal = ((VarInsnNode)topStore).var;
            break;
        }
        FFDHeightTransformer.require(topLocal >= 0, "Missing Xaero cave detector top local");
        int zeroComparisonsPatched = 0;
        for (AbstractInsnNode instruction2 = method.instructions.getFirst(); instruction2 != null; instruction2 = instruction2.getNext()) {
            int variable;
            AbstractInsnNode load;
            if (!(instruction2 instanceof JumpInsnNode) || instruction2.getOpcode() != 156 || !((load = FFDHeightTransformer.previousReal(instruction2)) instanceof VarInsnNode) || load.getOpcode() != 21 || (variable = ((VarInsnNode)load).var) != yLocal && variable != topLocal) continue;
            method.instructions.insertBefore(instruction2, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, worldLocal), new MethodInsnNode(184, HOOKS, "minY", "(Lnet/minecraft/world/World;)I", false)}));
            ((JumpInsnNode)instruction2).setOpcode(162);
            ++zeroComparisonsPatched;
        }
        FFDHeightTransformer.require(zeroComparisonsPatched == 2, "Expected two Xaero cave detector lower comparisons, patched " + zeroComparisonsPatched);
        FFDHeightTransformer.patchXaeroMaxYConstants(method, worldLocal, 3);
        int playerSectionLocal = -1;
        for (AbstractInsnNode instruction3 = method.instructions.getFirst(); instruction3 != null; instruction3 = instruction3.getNext()) {
            if (instruction3.getOpcode() != 122) continue;
            AbstractInsnNode four = FFDHeightTransformer.previousReal(instruction3);
            AbstractInsnNode loadY = FFDHeightTransformer.previousReal(four);
            AbstractInsnNode store = FFDHeightTransformer.nextReal(instruction3);
            if (!FFDHeightTransformer.isIntConstant(four, 4) || !(loadY instanceof VarInsnNode) || loadY.getOpcode() != 21 || ((VarInsnNode)loadY).var != yLocal || !(store instanceof VarInsnNode) || store.getOpcode() != 54) continue;
            method.instructions.insertBefore(four, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, worldLocal), new MethodInsnNode(184, HOOKS, "storageIndex", "(ILnet/minecraft/world/World;)I", false)}));
            method.instructions.remove(four);
            method.instructions.remove(instruction3);
            playerSectionLocal = ((VarInsnNode)store).var;
            break;
        }
        FFDHeightTransformer.require(playerSectionLocal >= 0, "Missing Xaero cave detector section index");
        int loopSectionLocal = -1;
        for (AbstractInsnNode instruction4 = method.instructions.getFirst(); instruction4 != null; instruction4 = instruction4.getNext()) {
            AbstractInsnNode store;
            if (!(instruction4 instanceof VarInsnNode) || instruction4.getOpcode() != 21 || ((VarInsnNode)instruction4).var != playerSectionLocal || !((store = FFDHeightTransformer.nextReal(instruction4)) instanceof VarInsnNode) || store.getOpcode() != 54) continue;
            loopSectionLocal = ((VarInsnNode)store).var;
            break;
        }
        FFDHeightTransformer.require(loopSectionLocal >= 0, "Missing Xaero cave detector section loop");
        int sectionYPatched = 0;
        AbstractInsnNode instruction5 = method.instructions.getFirst();
        while (instruction5 != null) {
            AbstractInsnNode next = instruction5.getNext();
            if (instruction5.getOpcode() == 120) {
                AbstractInsnNode four = FFDHeightTransformer.previousReal(instruction5);
                AbstractInsnNode loadSection = FFDHeightTransformer.previousReal(four);
                if (FFDHeightTransformer.isIntConstant(four, 4) && loadSection instanceof VarInsnNode && loadSection.getOpcode() == 21 && ((VarInsnNode)loadSection).var == loopSectionLocal) {
                    method.instructions.insertBefore(four, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, worldLocal), new MethodInsnNode(184, HOOKS, "sectionMinYForStorageIndex", "(ILnet/minecraft/world/World;)I", false)}));
                    method.instructions.remove(four);
                    method.instructions.remove(instruction5);
                    ++sectionYPatched;
                }
            }
            instruction5 = next;
        }
        FFDHeightTransformer.require(sectionYPatched == 2, "Expected two Xaero cave detector section heights, patched " + sectionYPatched);
    }

    private static void patchXaeroLowYFloor(MethodNode method, int worldLocal, boolean patchInitialValue) {
        int lowYLocal = -1;
        AbstractInsnNode clampAssignment = null;
        JumpInsnNode comparison = null;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof JumpInsnNode) || instruction.getOpcode() != 156) continue;
            AbstractInsnNode load = FFDHeightTransformer.previousReal(instruction);
            AbstractInsnNode zero = FFDHeightTransformer.nextReal(instruction);
            AbstractInsnNode store = FFDHeightTransformer.nextReal(zero);
            if (!(load instanceof VarInsnNode) || load.getOpcode() != 21 || !FFDHeightTransformer.isIntConstant(zero, 0) || !(store instanceof VarInsnNode) || store.getOpcode() != 54 || ((VarInsnNode)load).var != ((VarInsnNode)store).var) continue;
            lowYLocal = ((VarInsnNode)load).var;
            comparison = (JumpInsnNode)instruction;
            clampAssignment = zero;
            break;
        }
        FFDHeightTransformer.require(lowYLocal >= 0 && comparison != null, "Missing Xaero cave scan lower-bound clamp in " + method.name);
        method.instructions.insertBefore(comparison, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, worldLocal), new MethodInsnNode(184, HOOKS, "minY", "(Lnet/minecraft/world/World;)I", false)}));
        comparison.setOpcode(162);
        FFDHeightTransformer.replaceIntConstantWithWorldHook(method, clampAssignment, worldLocal, "minY");
        if (!patchInitialValue) {
            return;
        }
        AbstractInsnNode initialValue = null;
        for (AbstractInsnNode instruction = comparison.getPrevious(); instruction != null; instruction = instruction.getPrevious()) {
            AbstractInsnNode value;
            if (!(instruction instanceof VarInsnNode) || instruction.getOpcode() != 54 || ((VarInsnNode)instruction).var != lowYLocal || !FFDHeightTransformer.isIntConstant(value = FFDHeightTransformer.previousReal(instruction), 0)) continue;
            initialValue = value;
            break;
        }
        FFDHeightTransformer.require(initialValue != null, "Missing Xaero initial cave scan lower bound");
        FFDHeightTransformer.replaceIntConstantWithWorldHook(method, initialValue, worldLocal, "minY");
    }

    private static void patchXaeroMaxYConstants(MethodNode method, int worldLocal, int expected) {
        int patched = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            if (FFDHeightTransformer.isIntConstant(instruction, 255) && (FFDHeightTransformer.nextReal(instruction) == null || FFDHeightTransformer.nextReal(instruction).getOpcode() != 126)) {
                FFDHeightTransformer.replaceIntConstantWithWorldHook(method, instruction, worldLocal, "maxYInclusive");
                ++patched;
            }
            instruction = next;
        }
        FFDHeightTransformer.require(patched == expected, "Expected " + expected + " Xaero max-Y constants in " + method.name + ", patched " + patched);
    }

    private static int patchXaeroWorldMapEffectiveHeights(MethodNode method, int caveStartLocal) {
        int surfaceReferenceLocal = -1;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/world/chunk/Chunk".equals(call.owner) || !"getHeightValue".equals(call.name) && !"func_76611_b".equals(call.name) || !"(II)I".equals(call.desc)) continue;
            AbstractInsnNode store = FFDHeightTransformer.nextReal(instruction);
            FFDHeightTransformer.require(store instanceof VarInsnNode && store.getOpcode() == 54, "Unexpected Xaero world-map surface height local");
            call.setOpcode(184);
            call.owner = HOOKS;
            call.name = "getXaeroSurfaceHeight";
            call.desc = "(Lnet/minecraft/world/chunk/Chunk;II)I";
            call.itf = false;
            surfaceReferenceLocal = ((VarInsnNode)store).var;
            break;
        }
        FFDHeightTransformer.require(surfaceReferenceLocal >= 0, "Missing Xaero world-map surface height local");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"xaero/map/region/MapBlock".equals(call.owner) || !"getEffectiveHeight".equals(call.name) || !call.desc.endsWith(")I")) continue;
            method.instructions.insert(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(21, caveStartLocal), new VarInsnNode(21, surfaceReferenceLocal), new MethodInsnNode(184, HOOKS, "decodeXaeroWorldMapHeight", "(III)I", false)}));
            ++patched;
        }
        return patched;
    }

    private static void replaceIntConstantWithWorldHook(MethodNode method, AbstractInsnNode constant, int worldLocal, String hook) {
        method.instructions.insertBefore(constant, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, worldLocal), new MethodInsnNode(184, HOOKS, hook, "(Lnet/minecraft/world/World;)I", false)}));
        method.instructions.remove(constant);
    }

    private static void replaceIntConstantWithWorldHook(MethodNode method, AbstractInsnNode constant, int thisLocal, String worldField, String worldDesc, String hook) {
        method.instructions.insertBefore(constant, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, thisLocal), new FieldInsnNode(180, "xaero/map/MapProcessor", worldField, worldDesc), new MethodInsnNode(184, HOOKS, hook, "(Lnet/minecraft/world/World;)I", false)}));
        method.instructions.remove(constant);
    }

    private static byte[] transformVoxelMap(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode newWorld = FFDHeightTransformer.findMethod(node, "newWorld", "newWorld", "(Lnet/minecraft/world/World;)V");
        newWorld.instructions.insertBefore(newWorld.instructions.getFirst(), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, HOOKS, "setVoxelMapWorld", "(Lnet/minecraft/world/World;)V", false), new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(184, HOOKS, "maxYExclusive", "(Lnet/minecraft/world/World;)I", false), new FieldInsnNode(181, node.name, "worldHeight", "I")}));
        MethodNode blockHeight = FFDHeightTransformer.findMethod(node, "getBlockHeight", "getBlockHeight", "(ZZLnet/minecraft/world/World;II)I");
        FFDHeightTransformer.replace(blockHeight, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(21, 1), new VarInsnNode(21, 2), new VarInsnNode(25, 3), new VarInsnNode(21, 4), new VarInsnNode(21, 5), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, "lastY", "I"), new MethodInsnNode(184, HOOKS, "getVoxelMapBlockHeight", "(ZZLnet/minecraft/world/World;III)I", false), new InsnNode(172)}));
        MethodNode seafloor = FFDHeightTransformer.findMethod(node, "getSeafloorHeight", "getSeafloorHeight", "(Lnet/minecraft/world/World;III)[I");
        FFDHeightTransformer.replace(seafloor, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(21, 2), new VarInsnNode(21, 3), new VarInsnNode(21, 4), new MethodInsnNode(184, HOOKS, "getVoxelMapSeafloorHeight", "(Lnet/minecraft/world/World;III)[I", false), new InsnNode(176)}));
        int clamps = FFDHeightTransformer.patchVoxelMapHeightClamps(node);
        FFDHeightTransformer.require(clamps == 3, "Expected three VoxelMap world-height clamps, patched " + clamps);
        LOGGER.info("Patched VoxelMap live-map height scans and bounds");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformVoxelMapData(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.patchVoxelMapDataGetter(node, "getHeight", 0);
        FFDHeightTransformer.patchVoxelMapDataGetter(node, "getOceanFloorHeight", 4);
        FFDHeightTransformer.patchVoxelMapDataGetter(node, "getTransparentHeight", 8);
        FFDHeightTransformer.patchVoxelMapDataGetter(node, "getFoliageHeight", 12);
        FFDHeightTransformer.patchVoxelMapDataSetter(node, "setHeight", 0);
        FFDHeightTransformer.patchVoxelMapDataSetter(node, "setOceanFloorHeight", 4);
        FFDHeightTransformer.patchVoxelMapDataSetter(node, "setTransparentHeight", 8);
        FFDHeightTransformer.patchVoxelMapDataSetter(node, "setFoliageHeight", 12);
        LOGGER.info("Patched VoxelMap persistent height encoding for extended worlds");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformVoxelMapWaypointTeleport(byte[] basicClass, String methodName, String methodDesc) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, methodName, methodName, methodDesc);
        int patched = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            if (instruction instanceof MethodInsnNode) {
                MethodInsnNode getY = (MethodInsnNode)instruction;
                AbstractInsnNode fallbackJump = FFDHeightTransformer.nextReal((AbstractInsnNode)getY);
                if (getY.getOpcode() == 182 && "com/mamiyaotaru/voxelmap/util/Waypoint".equals(getY.owner) && "getY".equals(getY.name) && "()I".equals(getY.desc) && fallbackJump instanceof JumpInsnNode && fallbackJump.getOpcode() == 158) {
                    JumpInsnNode oldJump = (JumpInsnNode)fallbackJump;
                    method.instructions.insertBefore((AbstractInsnNode)oldJump, FFDHeightTransformer.list(new AbstractInsnNode[]{new MethodInsnNode(184, CLIENT_HOOKS, "shouldUseVoxelMapWaypointFallback", "(I)Z", false), new JumpInsnNode(154, oldJump.label)}));
                    method.instructions.remove((AbstractInsnNode)oldJump);
                    ++patched;
                }
            }
            instruction = next;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one VoxelMap waypoint teleport height fallback in " + node.name + "." + methodName + ", patched " + patched);
        LOGGER.info("Patched VoxelMap waypoint teleport height in {}", (Object)node.name);
        return FFDHeightTransformer.write(node);
    }

    private static void patchVoxelMapDataGetter(ClassNode node, String name, int bit) {
        MethodNode method = FFDHeightTransformer.findMethod(node, name, name, "(II)I");
        FFDHeightTransformer.replace(method, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(21, 1), new VarInsnNode(21, 2), new IntInsnNode(16, bit), new MethodInsnNode(182, node.name, "getData", "(III)B", false), new IntInsnNode(17, 255), new InsnNode(126), new MethodInsnNode(184, HOOKS, "decodeVoxelMapHeight", "(I)I", false), new InsnNode(172)}));
    }

    private static void patchVoxelMapDataSetter(ClassNode node, String name, int bit) {
        MethodNode method = FFDHeightTransformer.findMethod(node, name, name, "(III)V");
        FFDHeightTransformer.replace(method, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(21, 1), new VarInsnNode(21, 2), new IntInsnNode(16, bit), new VarInsnNode(21, 3), new MethodInsnNode(184, HOOKS, "encodeVoxelMapHeight", "(I)I", false), new InsnNode(145), new MethodInsnNode(182, node.name, "setData", "(IIIB)V", false), new InsnNode(177)}));
    }

    private static int patchVoxelMapHeightClamps(ClassNode node) {
        int patched = 0;
        for (MethodNode method : node.methods) {
            AbstractInsnNode instruction = method.instructions.getFirst();
            while (instruction != null) {
                AbstractInsnNode next = instruction.getNext();
                if (!(instruction instanceof MethodInsnNode) || instruction.getOpcode() != 184) {
                    instruction = next;
                    continue;
                }
                MethodInsnNode max = (MethodInsnNode)instruction;
                if (!("java/lang/Math".equals(max.owner) && "max".equals(max.name) && "(II)I".equals(max.desc))) {
                    instruction = next;
                    continue;
                }
                AbstractInsnNode zero = FFDHeightTransformer.previousReal(instruction);
                AbstractInsnNode minimum = FFDHeightTransformer.previousReal(zero);
                if (!(zero != null && zero.getOpcode() == 3 && minimum instanceof MethodInsnNode && "java/lang/Math".equals(((MethodInsnNode)minimum).owner) && "min".equals(((MethodInsnNode)minimum).name) && "(II)I".equals(((MethodInsnNode)minimum).desc))) {
                    instruction = next;
                    continue;
                }
                InsnList replacement = new InsnList();
                int worldLocal = FFDHeightTransformer.findWorldArgumentLocal(method);
                if (worldLocal >= 0) {
                    replacement.add((AbstractInsnNode)new VarInsnNode(25, worldLocal));
                } else {
                    replacement.add((AbstractInsnNode)new VarInsnNode(25, 0));
                    replacement.add((AbstractInsnNode)new FieldInsnNode(180, node.name, "world", "Lnet/minecraft/world/World;"));
                }
                replacement.add((AbstractInsnNode)new MethodInsnNode(184, HOOKS, "clampYToWorld", "(ILnet/minecraft/world/World;)I", false));
                method.instructions.insertBefore(zero, replacement);
                method.instructions.remove(zero);
                method.instructions.remove(instruction);
                ++patched;
                instruction = next;
            }
        }
        return patched;
    }

    private static int findWorldArgumentLocal(MethodNode method) {
        Type[] arguments = Type.getArgumentTypes((String)method.desc);
        int local = (method.access & 8) == 0 ? 1 : 0;
        for (Type argument : arguments) {
            if ("Lnet/minecraft/world/World;".equals(argument.getDescriptor())) {
                return local;
            }
            local += argument.getSize();
        }
        return -1;
    }

    private static byte[] transformOverworldStructures(byte[] basicClass) {
        AbstractInsnNode instruction;
        ClassNode node = FFDHeightTransformer.read(basicClass);
        String hooks = "xy177/farmersfuturedelight/common/worldgen/FFDStructureHooks";
        MethodNode generate = FFDHeightTransformer.findMethod(node, "generateChunk", "func_185932_a", "(II)Lnet/minecraft/world/chunk/Chunk;");
        int patched = 0;
        for (AbstractInsnNode instruction2 = generate.instructions.getFirst(); instruction2 != null; instruction2 = instruction2.getNext()) {
            AbstractInsnNode argument;
            if (!(instruction2 instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction2;
            if (!"setBlocksInChunk".equals(call.name) && !"func_185976_a".equals(call.name) || !"(IILnet/minecraft/world/chunk/ChunkPrimer;)V".equals(call.desc)) continue;
            for (argument = call.getPrevious(); argument != null && argument.getOpcode() < 0; argument = argument.getPrevious()) {
            }
            FFDHeightTransformer.require(argument instanceof VarInsnNode && argument.getOpcode() == 25, "Missing terrain primer argument");
            int primer = ((VarInsnNode)argument).var;
            generate.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(21, 1), new VarInsnNode(21, 2), new VarInsnNode(25, primer), new MethodInsnNode(184, hooks, "applyLegacyTerrain", "(Lnet/minecraft/world/gen/ChunkGeneratorOverworld;IILnet/minecraft/world/chunk/ChunkPrimer;)V", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one overworld base-terrain call, patched " + patched);
        MethodNode locate = FFDHeightTransformer.findMethod(node, "getNearestStructurePos", "func_180513_a", "(Lnet/minecraft/world/World;Ljava/lang/String;Lnet/minecraft/util/math/BlockPos;Z)Lnet/minecraft/util/math/BlockPos;");
        MethodNode inside = FFDHeightTransformer.findMethod(node, "isInsideStructure", "func_193414_a", "(Lnet/minecraft/world/World;Ljava/lang/String;Lnet/minecraft/util/math/BlockPos;)Z");
        for (instruction = locate.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 176) continue;
            locate.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(25, 3), new VarInsnNode(21, 4), new MethodInsnNode(184, hooks, "locate", "(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/world/World;Ljava/lang/String;Lnet/minecraft/util/math/BlockPos;Z)Lnet/minecraft/util/math/BlockPos;", false)}));
        }
        for (instruction = inside.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 172) continue;
            inside.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(25, 3), new MethodInsnNode(184, hooks, "isInside", "(ZLnet/minecraft/world/World;Ljava/lang/String;Lnet/minecraft/util/math/BlockPos;)Z", false)}));
        }
        LOGGER.info("Patched modern structure terrain, location and containment into overworld generation");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformBiomesOPlentyStructures(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        String hooks = "xy177/farmersfuturedelight/common/worldgen/FFDStructureHooks";
        MethodNode locate = FFDHeightTransformer.findMethod(node, "getNearestStructurePos", "func_180513_a", "(Lnet/minecraft/world/World;Ljava/lang/String;Lnet/minecraft/util/math/BlockPos;Z)Lnet/minecraft/util/math/BlockPos;");
        MethodNode inside = FFDHeightTransformer.findMethod(node, "isInsideStructure", "func_193414_a", "(Lnet/minecraft/world/World;Ljava/lang/String;Lnet/minecraft/util/math/BlockPos;)Z");
        int locateReturns = 0;
        for (AbstractInsnNode instruction : locate.instructions.toArray()) {
            if (instruction.getOpcode() != 176) continue;
            locate.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(25, 3), new VarInsnNode(21, 4), new MethodInsnNode(184, hooks, "locate", "(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/world/World;Ljava/lang/String;Lnet/minecraft/util/math/BlockPos;Z)Lnet/minecraft/util/math/BlockPos;", false)}));
            ++locateReturns;
        }
        int insideReturns = 0;
        for (AbstractInsnNode instruction : inside.instructions.toArray()) {
            if (instruction.getOpcode() != 172) continue;
            inside.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(25, 3), new MethodInsnNode(184, hooks, "isInside", "(ZLnet/minecraft/world/World;Ljava/lang/String;Lnet/minecraft/util/math/BlockPos;)Z", false)}));
            ++insideReturns;
        }
        FFDHeightTransformer.require(locateReturns == 1, "Expected one Biomes O' Plenty structure-locate return, patched " + locateReturns);
        FFDHeightTransformer.require(insideReturns > 0, "Expected Biomes O' Plenty structure-containment returns, patched " + insideReturns);
        LOGGER.info("Patched Biomes O' Plenty structure location and containment");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformStructureStart(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "generateStructure", "func_75068_a", "(Lnet/minecraft/world/World;Ljava/util/Random;Lnet/minecraft/world/gen/structure/StructureBoundingBox;)V");
        method.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(25, 3), new MethodInsnNode(184, HOOKS, "beginCompatStructure", "(Lnet/minecraft/world/gen/structure/StructureStart;Lnet/minecraft/world/World;Lnet/minecraft/world/gen/structure/StructureBoundingBox;)V", false)}));
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 177) continue;
            method.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(25, 3), new MethodInsnNode(184, MINESHAFT_HOOKS, "addModernMineshaftSupports", "(Lnet/minecraft/world/gen/structure/StructureStart;Lnet/minecraft/world/World;Lnet/minecraft/world/gen/structure/StructureBoundingBox;)V", false), new MethodInsnNode(184, HOOKS, "endExtendedWorldgenHeight", "()V", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one structure generation return, patched " + patched);
        LOGGER.info("Patched completed mineshafts with support columns and hanging chains");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformAncientWarfareStructureBuilder(byte[] basicClass) {
        JumpInsnNode jump;
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode placeBlock = FFDHeightTransformer.findMethod(node, "placeBlock", "placeBlock", "(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;I)Z");
        int blockLowerBounds = 0;
        for (AbstractInsnNode instruction = placeBlock.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            AbstractInsnNode jumpNode;
            if (!(instruction instanceof MethodInsnNode) || instruction.getOpcode() != 182) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/util/math/BlockPos".equals(call.owner) || !"()I".equals(call.desc) || !"getY".equals(call.name) && !"func_177956_o".equals(call.name) || !((jumpNode = FFDHeightTransformer.nextReal(instruction)) instanceof JumpInsnNode) || jumpNode.getOpcode() != 158) continue;
            placeBlock.instructions.insertBefore(jumpNode, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, "world", "Lnet/minecraft/world/World;"), new MethodInsnNode(184, HOOKS, "minY", "(Lnet/minecraft/world/World;)I", false)}));
            JumpInsnNode jump2 = (JumpInsnNode)jumpNode;
            placeBlock.instructions.set((AbstractInsnNode)jump2, (AbstractInsnNode)new JumpInsnNode(161, jump2.label));
            ++blockLowerBounds;
            break;
        }
        FFDHeightTransformer.require(blockLowerBounds == 1, "Expected one Ancient Warfare StructureBuilder lower bound, patched " + blockLowerBounds);
        MethodNode placeRule = FFDHeightTransformer.findMethod(node, "placeRule", "placeRule", "(Lnet/shadowmage/ancientwarfare/structure/api/TemplateRule;)V");
        int ruleLowerBounds = 0;
        for (AbstractInsnNode instruction = placeRule.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            AbstractInsnNode jumpNode;
            if (!(instruction instanceof MethodInsnNode) || instruction.getOpcode() != 182) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/util/math/BlockPos".equals(call.owner) || !"()I".equals(call.desc) || !"getY".equals(call.name) && !"func_177956_o".equals(call.name) || !((jumpNode = FFDHeightTransformer.nextReal(instruction)) instanceof JumpInsnNode) || jumpNode.getOpcode() != 157) continue;
            placeRule.instructions.insertBefore(jumpNode, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, "world", "Lnet/minecraft/world/World;"), new MethodInsnNode(184, HOOKS, "minY", "(Lnet/minecraft/world/World;)I", false)}));
            jump = (JumpInsnNode)jumpNode;
            placeRule.instructions.set((AbstractInsnNode)jump, (AbstractInsnNode)new JumpInsnNode(162, jump.label));
            ++ruleLowerBounds;
            break;
        }
        FFDHeightTransformer.require(ruleLowerBounds == 1, "Expected one Ancient Warfare StructureBuilder rule lower bound, patched " + ruleLowerBounds);
        MethodNode topSolid = FFDHeightTransformer.findMethod(node, "isTopBlockSolid", "isTopBlockSolid", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z");
        int topSolidLowerBounds = 0;
        for (AbstractInsnNode instruction = topSolid.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof JumpInsnNode) || instruction.getOpcode() != 155) continue;
            topSolid.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, HOOKS, "minY", "(Lnet/minecraft/world/World;)I", false)}));
            jump = (JumpInsnNode)instruction;
            topSolid.instructions.set((AbstractInsnNode)jump, (AbstractInsnNode)new JumpInsnNode(161, jump.label));
            ++topSolidLowerBounds;
            break;
        }
        FFDHeightTransformer.require(topSolidLowerBounds == 1, "Expected one Ancient Warfare top-solid lower bound, patched " + topSolidLowerBounds);
        LOGGER.info("Patched Ancient Warfare structure placement for extended lower height");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformAncientWarfareWorldStructureGenerator(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "getTargetY", "getTargetY", "(Lnet/minecraft/world/World;IIZI)I");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof JumpInsnNode) || instruction.getOpcode() != 158) continue;
            method.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, HOOKS, "minY", "(Lnet/minecraft/world/World;)I", false)}));
            JumpInsnNode jump = (JumpInsnNode)instruction;
            method.instructions.set((AbstractInsnNode)jump, (AbstractInsnNode)new JumpInsnNode(161, jump.label));
            ++patched;
            break;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one Ancient Warfare target-Y lower bound, patched " + patched);
        LOGGER.info("Patched Ancient Warfare target-Y scan for extended lower height");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformAncientWarfareSmoothingMatrix(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "decorate", "decorate", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)V");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/world/biome/Biome".equals(call.owner) || !"(Lnet/minecraft/world/World;Ljava/util/Random;".concat("Lnet/minecraft/util/math/BlockPos;)V").equals(call.desc) || !"decorate".equals(call.name) && !"func_180624_a".equals(call.name)) continue;
            call.setOpcode(184);
            call.owner = "xy177/farmersfuturedelight/core/FFDHeightHooks";
            call.name = "decorateBiome";
            call.desc = "(Lnet/minecraft/world/biome/Biome;Lnet/minecraft/world/World;Ljava/util/Random;Lnet/minecraft/util/math/BlockPos;)V";
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one Ancient Warfare biome decoration call, patched " + patched);
        LOGGER.info("Patched Ancient Warfare biome decoration for legacy height assumptions");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformAncientWarfareQuarry(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "harvestBlock", "harvestBlock", "(Lnet/minecraft/util/math/BlockPos;)Z");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            MethodInsnNode call;
            if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 184 || !"net/minecraftforge/event/ForgeEventFactory".equals(call.owner) || !"fireBlockHarvesting".equals(call.name) || !"(Ljava/util/List;Lnet/minecraft/world/World;".concat("Lnet/minecraft/util/math/BlockPos;").concat("Lnet/minecraft/block/state/IBlockState;IFZ").concat("Lnet/minecraft/entity/player/EntityPlayer;)F").equals(call.desc)) continue;
            AbstractInsnNode pop = FFDHeightTransformer.nextReal((AbstractInsnNode)call);
            FFDHeightTransformer.require(pop != null && pop.getOpcode() == 87, "Unexpected Ancient Warfare quarry harvesting result");
            method.instructions.insert(pop, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 4), new VarInsnNode(25, 0), new MethodInsnNode(182, node.name, "getFortune", "()I", false), new MethodInsnNode(184, RAW_ORE_DROP_HOOKS, "convertMachineDrops", "(Lnet/minecraft/util/NonNullList;I)Lnet/minecraft/util/NonNullList;", false), new VarInsnNode(58, 4)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one Ancient Warfare quarry harvesting hook, patched " + patched);
        LOGGER.info("Patched Ancient Warfare quarry raw ore drops");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformMinerGolemsMinerAi(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "mine", "mine", "(Lnet/minecraft/util/math/BlockPos;Z)V");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            MethodInsnNode call;
            if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 182 || !"net/minecraft/block/Block".equals(call.owner) || !"getDrops".equals(call.name) || !"(Lnet/minecraft/util/NonNullList;Lnet/minecraft/world/IBlockAccess;".concat("Lnet/minecraft/util/math/BlockPos;").concat("Lnet/minecraft/block/state/IBlockState;I)V").equals(call.desc)) continue;
            method.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 5), new InsnNode(3), new MethodInsnNode(184, RAW_ORE_DROP_HOOKS, "convertMachineDrops", "(Lnet/minecraft/util/NonNullList;I)Lnet/minecraft/util/NonNullList;", false), new VarInsnNode(58, 5)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one Miner Golems mining hook, patched " + patched);
        LOGGER.info("Patched Miner Golems raw ore drops");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformIceAndFireWorldgenEvents(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "degradeSurface", "degradeSurface", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/BlockPos;");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            AbstractInsnNode jumpNode;
            if (instruction.getOpcode() != 4 || !((jumpNode = FFDHeightTransformer.nextReal(instruction)) instanceof JumpInsnNode) || jumpNode.getOpcode() != 164) continue;
            method.instructions.remove(instruction);
            method.instructions.insertBefore(jumpNode, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, HOOKS, "minY", "(Lnet/minecraft/world/World;)I", false)}));
            ++patched;
            break;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one Ice and Fire degradeSurface lower bound, patched " + patched);
        MethodNode generate = FFDHeightTransformer.findMethod(node, "generate", "generate", "(Ljava/util/Random;IILnet/minecraft/world/World;Lnet/minecraft/world/gen/IChunkGenerator;Lnet/minecraft/world/chunk/IChunkProvider;)V");
        int worldLocal = FFDHeightTransformer.findWorldArgumentLocal(generate);
        FFDHeightTransformer.require(worldLocal >= 0, "Could not find Ice and Fire world argument");
        generate.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, worldLocal), new MethodInsnNode(184, HOOKS, "beginIceAndFireWorldgen", "(Lnet/minecraft/world/World;)V", false)}));
        int returnsPatched = 0;
        for (AbstractInsnNode instruction = generate.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 177) continue;
            generate.instructions.insertBefore(instruction, (AbstractInsnNode)new MethodInsnNode(184, HOOKS, "endExtendedWorldgenHeight", "()V", false));
            ++returnsPatched;
        }
        FFDHeightTransformer.require(returnsPatched >= 1, "Expected Ice and Fire worldgen returns, patched " + returnsPatched);
        LOGGER.info("Patched Ice and Fire world generation for extended height");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformDeeperDepthsStructureGenerator(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode generate = FFDHeightTransformer.findMethod(node, "generate", "func_180709_b", "(Lnet/minecraft/world/World;Ljava/util/Random;Lnet/minecraft/util/math/BlockPos;)Z");
        generate.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, HOOKS, "beginDeeperDepthsStructure", "(Lnet/minecraft/world/World;)V", false)}));
        int returnsPatched = 0;
        for (AbstractInsnNode instruction = generate.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 172) continue;
            generate.instructions.insertBefore(instruction, (AbstractInsnNode)new MethodInsnNode(184, HOOKS, "endExtendedWorldgenHeight", "()V", false));
            ++returnsPatched;
        }
        FFDHeightTransformer.require(returnsPatched >= 1, "Expected Deeper Depths structure generator returns, patched " + returnsPatched);
        LOGGER.info("Patched Deeper Depths structure generation for extended height");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformCommandBase(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "parseBlockPos", "func_175757_a", "(Lnet/minecraft/command/ICommandSender;[Ljava/lang/String;IZ)Lnet/minecraft/util/math/BlockPos;");
        FFDHeightTransformer.replace(method, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(21, 2), new VarInsnNode(21, 3), new MethodInsnNode(184, HOOKS, "parseBlockPos", "(Lnet/minecraft/command/ICommandSender;[Ljava/lang/String;IZ)Lnet/minecraft/util/math/BlockPos;", false), new InsnNode(176)}));
        LOGGER.info("Patched command coordinate parsing for extended build height");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformNetHandlerPlayServer(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        int diggingPatched = FFDHeightTransformer.patchPlayerBuildLimitCalls(FFDHeightTransformer.findMethod(node, "processPlayerDigging", "func_147345_a", "(Lnet/minecraft/network/play/client/CPacketPlayerDigging;)V"));
        int usePatched = FFDHeightTransformer.patchPlayerBuildLimitCalls(FFDHeightTransformer.findMethod(node, "processTryUseItemOnBlock", "func_184337_a", "(Lnet/minecraft/network/play/client/CPacketPlayerTryUseItemOnBlock;)V"));
        int bookEditPatched = FFDHeightTransformer.patchBookPageValidation(FFDHeightTransformer.findMethod(node, "processCustomPayload", "func_147349_a", "(Lnet/minecraft/network/play/client/CPacketCustomPayload;)V"));
        FFDHeightTransformer.require(diggingPatched == 1 && usePatched == 3, "Unexpected player build-limit calls: digging=" + diggingPatched + ", use=" + usePatched);
        FFDHeightTransformer.require(bookEditPatched == 2, "Expected two book page validations, patched " + bookEditPatched);
        String playerType = "Lnet/minecraft/entity/player/EntityPlayerMP;";
        MethodNode entityAction = FFDHeightTransformer.findMethod(node, "processEntityAction", "func_147357_a", "(Lnet/minecraft/network/play/client/CPacketEntityAction;)V");
        FFDHeightTransformer.patchMountJumpControl(entityAction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, FFDHeightTransformer.findField(node, playerType), playerType)}));
        LOGGER.info("Patched player block digging and placement build limits");
        LOGGER.info("Patched server book edit validation for the 100-page limit");
        return FFDHeightTransformer.write(node);
    }

    private static int patchBookPageValidation(MethodNode method) {
        int patched = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            if (!(instruction instanceof MethodInsnNode)) {
                instruction = next;
                continue;
            }
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (184 != call.getOpcode() || !"(Lnet/minecraft/nbt/NBTTagCompound;)Z".equals(call.desc)) {
                instruction = next;
                continue;
            }
            if ("net/minecraft/item/ItemWritableBook".equals(call.owner)) {
                method.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, GAMEPLAY_HOOKS, "isWritableBookEditValid", call.desc, false));
                ++patched;
            } else if ("net/minecraft/item/ItemWrittenBook".equals(call.owner)) {
                method.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, GAMEPLAY_HOOKS, "isWrittenBookSignValid", call.desc, false));
                ++patched;
            }
            instruction = next;
        }
        return patched;
    }

    private static byte[] transformBookPageButton(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        boolean mapped = node.methods.stream().anyMatch(method -> method.name.startsWith("func_"));
        MethodNode sound = new MethodNode(1, mapped ? "func_146113_a" : "playPressSound", "(Lnet/minecraft/client/audio/SoundHandler;)V", null, null);
        sound.instructions.add((AbstractInsnNode)new VarInsnNode(25, 1));
        sound.instructions.add((AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/client/GuiWritableBookEditor", "playPageTurn", "(Lnet/minecraft/client/audio/SoundHandler;)V", false));
        sound.instructions.add((AbstractInsnNode)new InsnNode(177));
        node.methods.add(sound);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformGuiScreenBook(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode addPage = FFDHeightTransformer.findMethod(node, "addNewPage", "func_146461_i", "()V");
        int pageCountPatched = 0;
        for (AbstractInsnNode instruction = addPage.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof IntInsnNode) || instruction.getOpcode() != 16 || ((IntInsnNode)instruction).operand != 50) continue;
            addPage.instructions.set(instruction, (AbstractInsnNode)new IntInsnNode(16, 100));
            ++pageCountPatched;
        }
        MethodNode insertText = FFDHeightTransformer.findMethod(node, "pageInsertIntoCurrent", "func_146459_b", "(Ljava/lang/String;)V");
        int pageLengthPatched = 0;
        for (AbstractInsnNode instruction = insertText.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof IntInsnNode) || instruction.getOpcode() != 17 || ((IntInsnNode)instruction).operand != 256) continue;
            insertText.instructions.set(instruction, (AbstractInsnNode)new IntInsnNode(17, 1024));
            ++pageLengthPatched;
        }
        FFDHeightTransformer.require(pageCountPatched == 1 && pageLengthPatched == 1, "Unexpected book editor limits: pageCount=" + pageCountPatched + ", pageLength=" + pageLengthPatched);
        LOGGER.info("Raised writable-book editor limits to 100 pages and 1024 characters per page");
        return FFDHeightTransformer.write(node);
    }

    private static int patchPlayerBuildLimitCalls(MethodNode method) {
        int worldLocal = -1;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            AbstractInsnNode store;
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/server/MinecraftServer".equals(call.owner) || !"getWorld".equals(call.name) && !"func_71218_a".equals(call.name) || !"(I)Lnet/minecraft/world/WorldServer;".equals(call.desc) || !((store = FFDHeightTransformer.nextReal((AbstractInsnNode)call)) instanceof VarInsnNode) || store.getOpcode() != 58) continue;
            worldLocal = ((VarInsnNode)store).var;
            break;
        }
        if (worldLocal < 0) {
            throw new IllegalStateException("Could not locate player world local in " + method.name);
        }
        int patched = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            if (instruction instanceof MethodInsnNode) {
                MethodInsnNode call = (MethodInsnNode)instruction;
                if ("net/minecraft/server/MinecraftServer".equals(call.owner) && ("getBuildLimit".equals(call.name) || "func_71207_Z".equals(call.name)) && "()I".equals(call.desc)) {
                    InsnList replacement = FFDHeightTransformer.list(new AbstractInsnNode[]{new InsnNode(87), new VarInsnNode(25, worldLocal), new MethodInsnNode(184, HOOKS, "playerBuildLimit", "(Lnet/minecraft/world/World;)I", false)});
                    method.instructions.insertBefore((AbstractInsnNode)call, replacement);
                    method.instructions.remove((AbstractInsnNode)call);
                    ++patched;
                }
            }
            instruction = next;
        }
        return patched;
    }

    private static byte[] transformCauldron(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "fillWithRain", "func_176224_k", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)V");
        LabelNode vanilla = new LabelNode();
        method.instructions.insertBefore(method.instructions.getFirst(), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, GAMEPLAY_HOOKS, "handleCauldronPrecipitation", "(Lnet/minecraft/block/BlockCauldron;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z", false), new JumpInsnNode(153, vanilla), new InsnNode(177), vanilla, new FrameNode(3, 0, null, 0, null)}));
        LOGGER.info("Patched cauldron precipitation for rain and powder snow");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformJukebox(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "getComparatorInputOverride", "func_180641_l", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)I");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 172 || FFDHeightTransformer.previousReal(instruction).getOpcode() == 3) continue;
            method.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 2), new VarInsnNode(25, 3), new MethodInsnNode(184, GAMEPLAY_HOOKS, "adjustJukeboxComparatorOutput", "(ILnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)I", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched >= 1, "Expected at least one occupied-jukebox comparator return, patched " + patched);
        LOGGER.info("Patched jukebox comparator output for modern music discs");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformBeaconTileEntity(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        List<String> booleanFields = FFDHeightTransformer.findFields(node, "Z");
        FFDHeightTransformer.require(booleanFields.size() == 1, "Expected one existing beacon boolean field, found " + booleanFields.size());
        String activeField = booleanFields.get(0);
        String previousField = "ffdPreviousActive";
        FFDHeightTransformer.require(node.fields.stream().noneMatch(field -> previousField.equals(field.name)), "Duplicate beacon activity field");
        node.fields.add(new FieldNode(4098, previousField, "Z", null, null));
        MethodNode update = FFDHeightTransformer.findMethod(node, "update", "func_73660_a", "()V");
        int updateHooks = FFDHeightTransformer.insertBeforeReturns(update, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 0), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, activeField, "Z"), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, previousField, "Z"), new MethodInsnNode(184, GAMEPLAY_HOOKS, "updateBeaconSounds", "(Lnet/minecraft/tileentity/TileEntityBeacon;ZZ)Z", false), new FieldInsnNode(181, node.name, previousField, "Z")}));
        FFDHeightTransformer.require(updateHooks == 1, "Expected one beacon update return, patched " + updateHooks);
        MethodNode setField = FFDHeightTransformer.findMethod(node, "setField", "func_174885_b", "(II)V");
        int fieldHooks = FFDHeightTransformer.insertBeforeReturns(setField, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(21, 1), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, activeField, "Z"), new MethodInsnNode(184, GAMEPLAY_HOOKS, "handleBeaconFieldUpdate", "(Lnet/minecraft/tileentity/TileEntityBeacon;IZ)V", false)}));
        FFDHeightTransformer.require(fieldHooks == 1, "Expected one beacon field-update return, patched " + fieldHooks);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformBlockFence(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode connect = FFDHeightTransformer.findMethod(node, "canConnectTo", "func_176524_e", "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing;)Z");
        int materials = 0;
        for (AbstractInsnNode instruction = connect.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/block/state/IBlockState".equals(call.owner) || !"getMaterial".equals(call.name) && !"func_185904_a".equals(call.name) || !"()Lnet/minecraft/block/material/Material;".equals(call.desc)) continue;
            call.setOpcode(184);
            call.owner = GAMEPLAY_HOOKS;
            call.name = "blockReplacementMaterial";
            call.desc = "(Lnet/minecraft/block/state/IBlockState;)Lnet/minecraft/block/material/Material;";
            call.itf = false;
            ++materials;
        }
        FFDHeightTransformer.require(materials == 1, "Expected one fence connection material, patched " + materials);
        MethodNode attachmentException = FFDHeightTransformer.findMethod(node, "isExcepBlockForAttachWithPiston", "func_194142_e", "(Lnet/minecraft/block/Block;)Z");
        for (AbstractInsnNode instruction : attachmentException.instructions.toArray()) {
            if (instruction.getOpcode() != 172) continue;
            attachmentException.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "isFenceConnectionException", "(ZLnet/minecraft/block/Block;)Z", false)}));
        }
        LOGGER.info("Patched fence connections for waterlogged states and plain pumpkins");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformBlock(byte[] basicClass) {
        MethodNode exploded;
        int explosions;
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode metadata = FFDHeightTransformer.findMethod(node, "getMetaFromState", "func_176201_c", "(Lnet/minecraft/block/state/IBlockState;)I");
        LabelNode originalMetadata = new LabelNode();
        metadata.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, GAMEPLAY_HOOKS, "hasOnlyUniversalWaterloggedProperty", "(Lnet/minecraft/block/state/IBlockState;)Z", false), new JumpInsnNode(153, originalMetadata), new InsnNode(3), new InsnNode(172), originalMetadata, new FrameNode(3, 0, null, 0, null)}));
        MethodNode replaceable = FFDHeightTransformer.findMethod(node, "isReplaceable", "func_176200_f", "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Z");
        int replacementMaterials = 0;
        boolean externalFluidloggedBlock = FFDCoreCompat.isFluidloggedBlockPluginPresent();
        if (!externalFluidloggedBlock) {
            for (AbstractInsnNode instruction = replaceable.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
                if (!(instruction instanceof MethodInsnNode)) continue;
                MethodInsnNode call = (MethodInsnNode)instruction;
                if (!"getMaterial".equals(call.name) && !"func_185904_a".equals(call.name) || !"()Lnet/minecraft/block/material/Material;".equals(call.desc)) continue;
                call.setOpcode(184);
                call.owner = GAMEPLAY_HOOKS;
                call.name = "blockReplacementMaterial";
                call.desc = "(Lnet/minecraft/block/state/IBlockState;)Lnet/minecraft/block/material/Material;";
                call.itf = false;
                ++replacementMaterials;
            }
        }
        if (externalFluidloggedBlock) {
            LOGGER.info("Preserved Fluidlogged API Block replacement hook");
        } else {
            FFDHeightTransformer.require(replacementMaterials == 1, "Expected one block replacement material, patched " + replacementMaterials);
        }
        MethodNode canSustainPlant = FFDHeightTransformer.findMethod(node, "canSustainPlant", "canSustainPlant", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing;Lnet/minecraftforge/common/IPlantable;)Z");
        FFDHeightTransformer.patchPlantWaterLevel(canSustainPlant, 2, 3, false);
        MethodNode getStateId = FFDHeightTransformer.findMethod(node, "getStateId", "func_176210_f", "(Lnet/minecraft/block/state/IBlockState;)I");
        int stateIds = 0;
        for (AbstractInsnNode instruction = getStateId.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 172) continue;
            getStateId.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "encodeUniversalWaterloggedStateId", "(ILnet/minecraft/block/state/IBlockState;)I", false)}));
            ++stateIds;
        }
        FFDHeightTransformer.require(stateIds == 1, "Expected one Block state-id return, patched " + stateIds);
        MethodNode getStateById = FFDHeightTransformer.findMethod(node, "getStateById", "func_176220_d", "(I)Lnet/minecraft/block/state/IBlockState;");
        int decodedStateIds = 0;
        for (AbstractInsnNode instruction = getStateById.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 176) continue;
            getStateById.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(21, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "decodeUniversalWaterloggedStateId", "(Lnet/minecraft/block/state/IBlockState;I)Lnet/minecraft/block/state/IBlockState;", false)}));
            ++decodedStateIds;
        }
        FFDHeightTransformer.require(decodedStateIds == 1, "Expected one Block state-id decode return, patched " + decodedStateIds);
        LabelNode vanillaStateId = new LabelNode();
        getStateById.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new InsnNode(1), new VarInsnNode(21, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "decodeUniversalWaterloggedStateId", "(Lnet/minecraft/block/state/IBlockState;I)Lnet/minecraft/block/state/IBlockState;", false), new InsnNode(89), new JumpInsnNode(198, vanillaStateId), new InsnNode(176), vanillaStateId, new FrameNode(4, 0, null, 1, new Object[]{"net/minecraft/block/state/IBlockState"}), new InsnNode(87)}));
        MethodNode renderLayer = FFDHeightTransformer.findMethod(node, "canRenderInLayer", "canRenderInLayer", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/util/BlockRenderLayer;)Z");
        int renderLayers = 0;
        for (AbstractInsnNode instruction = renderLayer.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 172) continue;
            renderLayer.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, CLIENT_HOOKS, "canRenderWaterloggedLayer", "(ZLnet/minecraft/block/state/IBlockState;Lnet/minecraft/util/BlockRenderLayer;)Z", false)}));
            ++renderLayers;
        }
        FFDHeightTransformer.require(renderLayers >= 1, "Expected at least one Block render-layer return, patched " + renderLayers);
        MethodNode removedByPlayer = FFDHeightTransformer.findMethod(node, "removedByPlayer", "removedByPlayer", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/entity/player/EntityPlayer;Z)Z");
        int removals = 0;
        int harvests = 0;
        for (AbstractInsnNode instruction = removedByPlayer.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (node.name.equals(call.owner) && ("onBlockHarvested".equals(call.name) || "func_176208_a".equals(call.name)) && "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;".concat("Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/entity/player/EntityPlayer;)V").equals(call.desc)) {
                LabelNode originalRemoval = new LabelNode();
                removedByPlayer.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 2), new VarInsnNode(25, 3), new MethodInsnNode(184, "xy177/farmersfuturedelight/api/WaterloggedBlockApi", "isWaterlogged", "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Z", false), new JumpInsnNode(153, originalRemoval), new VarInsnNode(25, 2), new VarInsnNode(25, 3), new VarInsnNode(25, 1), new MethodInsnNode(184, GAMEPLAY_HOOKS, "removeWaterloggedBlockByPlayer", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;)Z", false), new InsnNode(172), originalRemoval, new FrameNode(3, 0, null, 0, null)}));
                ++harvests;
            }
            if (!"net/minecraft/world/World".equals(call.owner) || !"setBlockState".equals(call.name) && !"func_180501_a".equals(call.name) || !"(Lnet/minecraft/util/math/BlockPos;".concat("Lnet/minecraft/block/state/IBlockState;I)Z").equals(call.desc)) continue;
            ++removals;
        }
        FFDHeightTransformer.require(harvests == 1, "Expected one Block harvest callback, patched " + harvests);
        if (!externalFluidloggedBlock) {
            FFDHeightTransformer.require(removals == 1, "Expected one Block removal state change, patched " + removals);
        }
        FFDHeightTransformer.require((explosions = FFDHeightTransformer.redirectSetBlockToAir(exploded = FFDHeightTransformer.findMethod(node, "onBlockExploded", "onBlockExploded", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/world/Explosion;)V"))) == 1, "Expected one Block explosion state change, patched " + explosions);
        MethodNode method = FFDHeightTransformer.findMethod(node, "getPlayerRelativeBlockHardness", "func_180647_a", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)F");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 174) continue;
            method.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(25, 3), new VarInsnNode(25, 4), new MethodInsnNode(184, GAMEPLAY_HOOKS, "adjustInfestedBlockBreakProgress", "(FLnet/minecraft/block/state/IBlockState;Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)F", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one Block break-progress return, patched " + patched);
        LOGGER.info("Patched universal waterlogged state ids, rendering, removal, and break progress");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformBlockLeaves(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode destroy = FFDHeightTransformer.findMethod(node, "destroy", "func_176235_d", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)V");
        int decay = FFDHeightTransformer.redirectSetBlockToAir(destroy);
        FFDHeightTransformer.require(decay == 1, "Expected one BlockLeaves decay state change, patched " + decay);
        return FFDHeightTransformer.write(node);
    }

    private static int redirectSetBlockToAir(MethodNode method) {
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/world/World".equals(call.owner) || !"setBlockToAir".equals(call.name) && !"func_175698_g".equals(call.name) || !"(Lnet/minecraft/util/math/BlockPos;)Z".equals(call.desc)) continue;
            call.setOpcode(184);
            call.owner = GAMEPLAY_HOOKS;
            call.name = "setBlockToAirRestoringFluid";
            call.desc = "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z";
            call.itf = false;
            ++patched;
        }
        return patched;
    }

    private static byte[] transformItemShears(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "onBlockStartBreak", "onBlockStartBreak", "(Lnet/minecraft/item/ItemStack;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/entity/player/EntityPlayer;)Z");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/world/World".equals(call.owner) || !"setBlockState".equals(call.name) && !"func_180501_a".equals(call.name) || !"(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;I)Z".equals(call.desc)) continue;
            call.setOpcode(184);
            call.owner = GAMEPLAY_HOOKS;
            call.name = "setBlockStateAfterShearing";
            call.desc = "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;I)Z";
            call.itf = false;
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one shears removal hook, patched " + patched);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformItemBlock(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "onItemUse", "func_180614_a", "(Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumHand;Lnet/minecraft/util/EnumFacing;FFF)Lnet/minecraft/util/EnumActionResult;");
        String placementDescriptor = "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing;FFFILnet/minecraft/entity/EntityLivingBase;Lnet/minecraft/util/EnumHand;)Lnet/minecraft/block/state/IBlockState;";
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/block/Block".equals(call.owner) || !"getStateForPlacement".equals(call.name) && !"func_180642_a".equals(call.name) || !placementDescriptor.equals(call.desc)) continue;
            method.instructions.insert(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 2), new VarInsnNode(25, 3), new MethodInsnNode(184, GAMEPLAY_HOOKS, "waterlogPlacedBlockState", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one ItemBlock placement-state hook, patched " + patched);
        MethodNode placement = FFDHeightTransformer.findMethod(node, "placeBlockAt", "placeBlockAt", "(Lnet/minecraft/item/ItemStack;Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing;FFFLnet/minecraft/block/state/IBlockState;)Z");
        int stateLocal = placement.maxLocals++;
        int flagsLocal = placement.maxLocals++;
        int stateTagHooks = 0;
        for (AbstractInsnNode instruction = placement.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/world/World".equals(call.owner) || !"setBlockState".equals(call.name) && !"func_180501_a".equals(call.name) || !"(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;I)Z".equals(call.desc)) continue;
            placement.instructions.insertBefore((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(54, flagsLocal), new VarInsnNode(58, stateLocal), new VarInsnNode(25, 1), new VarInsnNode(25, stateLocal), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/FFDItemBlockStateTag", "applyItemStateTag", "(Lnet/minecraft/item/ItemStack;Lnet/minecraft/block/state/IBlockState;)Lnet/minecraft/block/state/IBlockState;", false), new VarInsnNode(21, flagsLocal)}));
            ++stateTagHooks;
        }
        FFDHeightTransformer.require(stateTagHooks == 1, "Expected one ItemBlock state-tag placement hook, patched " + stateTagHooks);
        LOGGER.info("Patched ItemBlock waterlogging and item-state placement hooks");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformBlockStateContainer(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode constructor = FFDHeightTransformer.findMethod(node, "<init>", "<init>", "(Lnet/minecraft/block/Block;[Lnet/minecraft/block/properties/IProperty;Lcom/google/common/collect/ImmutableMap;)V");
        constructor.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, GAMEPLAY_HOOKS, "appendUniversalWaterloggedProperty", "(Lnet/minecraft/block/Block;[Lnet/minecraft/block/properties/IProperty;)[Lnet/minecraft/block/properties/IProperty;", false), new VarInsnNode(58, 2)}));
        LOGGER.info("Patched compatible block state containers for universal waterlogging");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformStateMapperBase(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "getPropertyString", "func_178131_a", "(Ljava/util/Map;)Ljava/lang/String;");
        method.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, GAMEPLAY_HOOKS, "withoutUniversalWaterloggedProperty", "(Ljava/util/Map;)Ljava/util/Map;", false), new VarInsnNode(58, 1)}));
        LOGGER.info("Patched model-state lookup for universal waterlogging");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformDynamicLiquid(byte[] basicClass) {
        AbstractInsnNode instruction;
        if (FFDCoreCompat.isFluidloggedBlockPluginPresent()) {
            LOGGER.info("Preserved Fluidlogged API BlockDynamicLiquid flow hook");
            return basicClass;
        }
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "isBlocked", "func_176372_g", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;)Z");
        int patched = 0;
        for (AbstractInsnNode instruction2 = method.instructions.getFirst(); instruction2 != null; instruction2 = instruction2.getNext()) {
            if (instruction2.getOpcode() != 172) continue;
            method.instructions.insertBefore(instruction2, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 3), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, GAMEPLAY_HOOKS, "blocksFlowingWater", "(Lnet/minecraft/block/Block;Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z", false), new InsnNode(128)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched > 0, "Missing BlockDynamicLiquid isBlocked returns");
        int levelReads = 0;
        for (MethodNode candidate : node.methods) {
            instruction = candidate.instructions.getFirst();
            while (instruction != null) {
                AbstractInsnNode next = instruction.getNext();
                if (instruction instanceof MethodInsnNode) {
                    MethodInsnNode call = (MethodInsnNode)instruction;
                    if (("getValue".equals(call.name) || "func_177229_b".equals(call.name)) && "(Lnet/minecraft/block/properties/IProperty;)Ljava/lang/Comparable;".equals(call.desc)) {
                        candidate.instructions.set(instruction, (AbstractInsnNode)new MethodInsnNode(184, GAMEPLAY_HOOKS, "getLiquidLevelValue", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/block/properties/IProperty;)Ljava/lang/Comparable;", false));
                        ++levelReads;
                    }
                }
                instruction = next;
            }
        }
        FFDHeightTransformer.require(levelReads > 0, "Missing BlockDynamicLiquid fluid-level reads");
        MethodNode adjacent = FFDHeightTransformer.findMethod(node, "checkAdjacentBlock", "func_176371_a", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;I)I");
        int adjacentDepthReads = 0;
        for (instruction = adjacent.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"getDepth".equals(call.name) && !"func_189542_i".equals(call.name) || !"(Lnet/minecraft/block/state/IBlockState;)I".equals(call.desc)) continue;
            adjacent.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, GAMEPLAY_HOOKS, "waterloggedLiquidDepth", "(ILnet/minecraft/block/Block;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)I", false)}));
            ++adjacentDepthReads;
        }
        FFDHeightTransformer.require(adjacentDepthReads == 1, "Expected one adjacent liquid-depth sample, found " + adjacentDepthReads);
        String adjacentDescriptor = "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;ILnet/minecraft/util/math/BlockPos;)I";
        MethodNode shapedAdjacent = new MethodNode(1, "ffd$checkWaterloggedAdjacent", adjacentDescriptor, null, null);
        LabelNode open = new LabelNode();
        shapedAdjacent.instructions.add(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(25, 4), new VarInsnNode(25, 2), new MethodInsnNode(184, GAMEPLAY_HOOKS, "isWaterloggedFlowOccluded", "(Lnet/minecraft/block/Block;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/BlockPos;)Z", false), new JumpInsnNode(153, open), new VarInsnNode(21, 3), new InsnNode(172), open, new FrameNode(3, 0, null, 0, null), new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(21, 3), new MethodInsnNode(182, node.name, adjacent.name, adjacent.desc, false), new InsnNode(172)}));
        node.methods.add(shapedAdjacent);
        MethodNode tick = FFDHeightTransformer.findMethod(node, "updateTick", "func_180650_b", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;Ljava/util/Random;)V");
        int neighborReads = 0;
        int aboveReads = 0;
        for (AbstractInsnNode instruction3 = tick.instructions.getFirst(); instruction3 != null; instruction3 = instruction3.getNext()) {
            if (!(instruction3 instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction3;
            if (call.name.equals(adjacent.name) && call.desc.equals(adjacent.desc)) {
                tick.instructions.insertBefore((AbstractInsnNode)call, (AbstractInsnNode)new VarInsnNode(25, 2));
                call.name = shapedAdjacent.name;
                call.desc = adjacentDescriptor;
                ++neighborReads;
                continue;
            }
            if (!"getDepth".equals(call.name) && !"func_189542_i".equals(call.name) || !"(Lnet/minecraft/block/state/IBlockState;)I".equals(call.desc)) continue;
            tick.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, GAMEPLAY_HOOKS, "waterloggedDepthAbove", "(ILnet/minecraft/block/Block;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)I", false)}));
            ++aboveReads;
        }
        FFDHeightTransformer.require(neighborReads == 1 && aboveReads == 1, "Expected liquid neighbor and above samples, found " + neighborReads + "/" + aboveReads);
        LOGGER.info("Patched flowing-water interaction with waterloggable blocks at {} returns", (Object)patched);
        LOGGER.info("Patched {} BlockDynamicLiquid fluid-level reads for universal waterlogging", (Object)levelReads);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformLiquid(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode mixing = FFDHeightTransformer.findMethod(node, "checkForMixing", "func_176365_e", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;)Z");
        LabelNode legacyMixing = new LabelNode();
        mixing.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(25, 3), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/FFDNetherMaterials", "basalt", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;)Z", false), new JumpInsnNode(153, legacyMixing), new InsnNode(4), new InsnNode(172), legacyMixing, new FrameNode(3, 0, null, 0, null)}));
        MethodNode method = FFDHeightTransformer.findMethod(node, "getDepth", "func_189542_i", "(Lnet/minecraft/block/state/IBlockState;)I");
        LabelNode vanilla = new LabelNode();
        method.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, GAMEPLAY_HOOKS, "isWaterloggedStateForLiquid", "(Lnet/minecraft/block/state/IBlockState;)Z", false), new JumpInsnNode(153, vanilla), new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "waterloggedLiquidDepth", "(Lnet/minecraft/block/Block;)I", false), new InsnNode(172), vanilla, new FrameNode(3, 0, null, 0, null)}));
        MethodNode height = FFDHeightTransformer.findMethod(node, "getBlockLiquidHeight", "func_190973_f", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)F");
        height.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "fluidloggedApiFluidState", "(Lnet/minecraft/block/state/IBlockState;)Lnet/minecraft/block/state/IBlockState;", false), new VarInsnNode(58, 0)}));
        MethodNode side = FFDHeightTransformer.findMethodOptional(node, "shouldSideBeRendered", "func_176225_a", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing;)Z");
        if (side != null) {
            for (AbstractInsnNode instruction = side.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
                if (instruction.getOpcode() != 172) continue;
                side.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(25, 3), new VarInsnNode(25, 4), new MethodInsnNode(184, CLIENT_HOOKS, "fluidSideVisible", "(ZLnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing;)Z", false)}));
            }
        }
        LOGGER.info("Patched liquid depth, surface height and internal fluidlogged faces");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformForgeBlockFluidBase(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode displace = FFDHeightTransformer.findMethod(node, "canDisplace", "canDisplace", "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Z");
        LabelNode regularDisplace = new LabelNode();
        displace.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, GAMEPLAY_HOOKS, "protectContainedHost", "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Z", false), new JumpInsnNode(153, regularDisplace), new InsnNode(3), new InsnNode(172), regularDisplace, new FrameNode(3, 0, null, 0, null)}));
        MethodNode effective = FFDHeightTransformer.findMethod(node, "getEffectiveQuanta", "getEffectiveQuanta", "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)I");
        LabelNode normal = new LabelNode();
        effective.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, GAMEPLAY_HOOKS, "isContainedFluidSource", "(Lnet/minecraft/block/Block;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Z", false), new JumpInsnNode(153, normal), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, "quantaPerBlock", "I"), new InsnNode(172), normal, new FrameNode(3, 0, null, 0, null)}));
        MethodNode vertical = FFDHeightTransformer.findMethod(node, "hasVerticalFlow", "hasVerticalFlow", "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Z");
        int verticalReturns = 0;
        for (AbstractInsnNode instruction = vertical.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 172) continue;
            vertical.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, "densityDir", "I"), new MethodInsnNode(184, GAMEPLAY_HOOKS, "hasContainedFluidAlongDensity", "(Lnet/minecraft/block/Block;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;I)Z", false), new InsnNode(128)}));
            ++verticalReturns;
        }
        FFDHeightTransformer.require(verticalReturns == 1, "Expected one Forge vertical-fluid return, found " + verticalReturns);
        LOGGER.info("Patched Forge fluid quanta and vertical source lookup for fluidlogged blocks");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformForgeBlockFluidClassic(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode quanta = FFDHeightTransformer.findMethod(node, "getQuantaValue", "getQuantaValue", "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)I");
        for (AbstractInsnNode instruction = quanta.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 172) continue;
            quanta.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, "quantaPerBlock", "I"), new MethodInsnNode(184, GAMEPLAY_HOOKS, "containedFluidQuanta", "(ILnet/minecraft/block/Block;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;I)I", false)}));
        }
        MethodNode source = FFDHeightTransformer.findMethod(node, "isSourceBlock", "isSourceBlock", "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Z");
        LabelNode normal = new LabelNode();
        source.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, GAMEPLAY_HOOKS, "isContainedFluidSource", "(Lnet/minecraft/block/Block;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Z", false), new JumpInsnNode(153, normal), new InsnNode(4), new InsnNode(172), normal, new FrameNode(3, 0, null, 0, null)}));
        LOGGER.info("Patched Forge classic-fluid source lookup for fluidlogged blocks");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformPistonStructureHelper(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "addBranchingBlocks", "func_177250_b", "(Lnet/minecraft/util/math/BlockPos;)Z");
        String worldField = FFDHeightTransformer.findField(node, "Lnet/minecraft/world/World;");
        String moveDirectionField = FFDHeightTransformer.findField(node, "Lnet/minecraft/util/EnumFacing;");
        MethodNode line = FFDHeightTransformer.findMethod(node, "addBlockLine", "func_177251_a", "(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing;)Z");
        String addBlockLine = line.name;
        boolean mcp = "addBranchingBlocks".equals(method.name);
        String getAxis = mcp ? "getAxis" : "func_176740_k";
        String offset = mcp ? "offset" : "func_177972_a";
        String getBlockState = mcp ? "getBlockState" : "func_180495_p";
        int previousState = line.maxLocals++;
        int stateSlot = -1;
        int reads = 0;
        int pushes = 0;
        int pullHooks = 0;
        for (AbstractInsnNode instruction : line.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (call.owner.equals("net/minecraft/world/World") && call.name.equals(getBlockState)) {
                if (++reads == 1) {
                    AbstractInsnNode store;
                    for (store = call.getNext(); store != null && store.getOpcode() < 0; store = store.getNext()) {
                    }
                    FFDHeightTransformer.require(store instanceof VarInsnNode && store.getOpcode() == 58, "Expected piston line state local");
                    stateSlot = ((VarInsnNode)store).var;
                } else if (reads == 2) {
                    line.instructions.insertBefore((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, stateSlot), new VarInsnNode(58, previousState)}));
                }
            }
            if (!call.owner.equals("net/minecraft/block/BlockPistonBase") || !call.name.equals("canPush") && !call.name.equals("func_185646_a") || ++pushes != 2) continue;
            line.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, previousState), new VarInsnNode(25, stateSlot), new MethodInsnNode(184, GAMEPLAY_HOOKS, "canPistonPullBlock", "(ZLnet/minecraft/block/state/IBlockState;Lnet/minecraft/block/state/IBlockState;)Z", false)}));
            ++pullHooks;
        }
        FFDHeightTransformer.require(pullHooks == 1, "Expected one piston backward adhesion hook");
        String helper = node.name;
        method.instructions.clear();
        if (method.tryCatchBlocks != null) {
            method.tryCatchBlocks.clear();
        }
        if (method.localVariables != null) {
            method.localVariables.clear();
        }
        LabelNode loop = new LabelNode();
        LabelNode skipBranch = new LabelNode();
        LabelNode done = new LabelNode();
        method.instructions.add((AbstractInsnNode)new MethodInsnNode(184, "net/minecraft/util/EnumFacing", "values", "()[Lnet/minecraft/util/EnumFacing;", false));
        method.instructions.add((AbstractInsnNode)new VarInsnNode(58, 2));
        method.instructions.add((AbstractInsnNode)new InsnNode(3));
        method.instructions.add((AbstractInsnNode)new VarInsnNode(54, 3));
        method.instructions.add((AbstractInsnNode)loop);
        method.instructions.add((AbstractInsnNode)new VarInsnNode(21, 3));
        method.instructions.add((AbstractInsnNode)new VarInsnNode(25, 2));
        method.instructions.add((AbstractInsnNode)new InsnNode(190));
        method.instructions.add((AbstractInsnNode)new JumpInsnNode(162, done));
        method.instructions.add((AbstractInsnNode)new VarInsnNode(25, 2));
        method.instructions.add((AbstractInsnNode)new VarInsnNode(21, 3));
        method.instructions.add((AbstractInsnNode)new InsnNode(50));
        method.instructions.add((AbstractInsnNode)new VarInsnNode(58, 4));
        method.instructions.add((AbstractInsnNode)new VarInsnNode(25, 4));
        method.instructions.add((AbstractInsnNode)new MethodInsnNode(182, "net/minecraft/util/EnumFacing", getAxis, "()Lnet/minecraft/util/EnumFacing$Axis;", false));
        method.instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
        method.instructions.add((AbstractInsnNode)new FieldInsnNode(180, helper, moveDirectionField, "Lnet/minecraft/util/EnumFacing;"));
        method.instructions.add((AbstractInsnNode)new MethodInsnNode(182, "net/minecraft/util/EnumFacing", getAxis, "()Lnet/minecraft/util/EnumFacing$Axis;", false));
        method.instructions.add((AbstractInsnNode)new JumpInsnNode(165, skipBranch));
        method.instructions.add((AbstractInsnNode)new VarInsnNode(25, 1));
        method.instructions.add((AbstractInsnNode)new VarInsnNode(25, 4));
        method.instructions.add((AbstractInsnNode)new MethodInsnNode(182, "net/minecraft/util/math/BlockPos", offset, "(Lnet/minecraft/util/EnumFacing;)Lnet/minecraft/util/math/BlockPos;", false));
        method.instructions.add((AbstractInsnNode)new VarInsnNode(58, 5));
        method.instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
        method.instructions.add((AbstractInsnNode)new FieldInsnNode(180, helper, worldField, "Lnet/minecraft/world/World;"));
        method.instructions.add((AbstractInsnNode)new VarInsnNode(25, 1));
        method.instructions.add((AbstractInsnNode)new MethodInsnNode(182, "net/minecraft/world/World", getBlockState, "(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;", false));
        method.instructions.add((AbstractInsnNode)new VarInsnNode(58, 6));
        method.instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
        method.instructions.add((AbstractInsnNode)new FieldInsnNode(180, helper, worldField, "Lnet/minecraft/world/World;"));
        method.instructions.add((AbstractInsnNode)new VarInsnNode(25, 5));
        method.instructions.add((AbstractInsnNode)new MethodInsnNode(182, "net/minecraft/world/World", getBlockState, "(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;", false));
        method.instructions.add((AbstractInsnNode)new VarInsnNode(58, 7));
        method.instructions.add((AbstractInsnNode)new VarInsnNode(25, 6));
        method.instructions.add((AbstractInsnNode)new VarInsnNode(25, 7));
        method.instructions.add((AbstractInsnNode)new MethodInsnNode(184, GAMEPLAY_HOOKS, "canPistonBlocksStick", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/block/state/IBlockState;)Z", false));
        method.instructions.add((AbstractInsnNode)new JumpInsnNode(153, skipBranch));
        method.instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
        method.instructions.add((AbstractInsnNode)new VarInsnNode(25, 5));
        method.instructions.add((AbstractInsnNode)new VarInsnNode(25, 4));
        method.instructions.add((AbstractInsnNode)new MethodInsnNode(182, helper, addBlockLine, "(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing;)Z", false));
        LabelNode continueLoop = new LabelNode();
        method.instructions.add((AbstractInsnNode)new JumpInsnNode(154, continueLoop));
        method.instructions.add((AbstractInsnNode)new InsnNode(3));
        method.instructions.add((AbstractInsnNode)new InsnNode(172));
        method.instructions.add((AbstractInsnNode)continueLoop);
        method.instructions.add((AbstractInsnNode)skipBranch);
        method.instructions.add((AbstractInsnNode)new IincInsnNode(3, 1));
        method.instructions.add((AbstractInsnNode)new JumpInsnNode(167, loop));
        method.instructions.add((AbstractInsnNode)done);
        method.instructions.add((AbstractInsnNode)new InsnNode(4));
        method.instructions.add((AbstractInsnNode)new InsnNode(172));
        method.maxLocals = 8;
        method.maxStack = 5;
        LOGGER.info("Patched piston branching to keep honey and slime blocks separate");
        return FFDHeightTransformer.writeWithFrames(node);
    }

    private static byte[] transformPistonEntityMovement(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode update = FFDHeightTransformer.findMethod(node, "update", "func_73660_a", "()V");
        MethodNode collisions = FFDHeightTransformer.findMethod(node, "moveCollidedEntities", "func_184322_i", "(F)V");
        boolean mcp = "update".equals(update.name);
        String progress = mcp ? "progress" : "field_145873_m";
        String state = FFDHeightTransformer.findField(node, "Lnet/minecraft/block/state/IBlockState;");
        String movingEntity = FFDHeightTransformer.findField(node, "Ljava/lang/ThreadLocal;");
        int accelerations = 0;
        for (AbstractInsnNode instruction = collisions.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"isStickyBlock".equals(call.name) || !"(Lnet/minecraft/block/state/IBlockState;)Z".equals(call.desc)) continue;
            collisions.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, state, "Lnet/minecraft/block/state/IBlockState;"), new MethodInsnNode(184, GAMEPLAY_HOOKS, "pistonAcceleratesEntities", "(ZLnet/minecraft/block/state/IBlockState;)Z", false)}));
            ++accelerations;
        }
        int movements = 0;
        for (AbstractInsnNode instruction = update.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            int nextProgress;
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!call.owner.equals(node.name) || !call.name.equals(collisions.name) || !"(F)V".equals(call.desc)) continue;
            ++update.maxLocals;
            update.instructions.insertBefore((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new InsnNode(89), new VarInsnNode(56, nextProgress)}));
            update.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, progress, "F"), new VarInsnNode(23, nextProgress), new FieldInsnNode(178, node.name, movingEntity, "Ljava/lang/ThreadLocal;"), new MethodInsnNode(184, GAMEPLAY_HOOKS, "moveHoneyPistonEntities", "(Lnet/minecraft/tileentity/TileEntityPiston;FFLjava/lang/ThreadLocal;)V", false)}));
            ++movements;
        }
        FFDHeightTransformer.require(accelerations == 1 && movements == 1, "Expected piston acceleration and movement hooks, found " + accelerations + "/" + movements);
        LOGGER.info("Patched honey piston entity transport without slime acceleration");
        return FFDHeightTransformer.writeWithFrames(node);
    }

    private static byte[] transformPistonBase(byte[] basicClass) {
        MethodInsnNode call;
        AbstractInsnNode instruction;
        ClassNode node = FFDHeightTransformer.read(basicClass);
        if (!CAVE_BIOMES_HEIGHT_CORE) {
            MethodNode canPush = FFDHeightTransformer.findMethod(node, "canPush", "func_185646_a", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing;ZLnet/minecraft/util/EnumFacing;)Z");
            int lowerBounds = 0;
            for (instruction = canPush.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
                AbstractInsnNode next;
                if (!(instruction instanceof MethodInsnNode)) continue;
                call = (MethodInsnNode)instruction;
                if (!"net/minecraft/util/math/BlockPos".equals(call.owner) || !"()I".equals(call.desc) || !"getY".equals(call.name) && !"func_177956_o".equals(call.name) || !((next = FFDHeightTransformer.nextReal(instruction)) instanceof JumpInsnNode) || next.getOpcode() != 155 && next.getOpcode() != 153) continue;
                canPush.instructions.insertBefore(next, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, HOOKS, "minY", "(Lnet/minecraft/world/World;)I", false)}));
                ((JumpInsnNode)next).setOpcode(next.getOpcode() == 155 ? 161 : 159);
                ++lowerBounds;
            }
            FFDHeightTransformer.require(lowerBounds == 2, "Expected two piston lower build-height comparisons, patched " + lowerBounds);
        }
        MethodNode method = FFDHeightTransformer.findMethod(node, "doMove", "func_176319_a", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing;Z)Z");
        int patched = 0;
        for (instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            call = (MethodInsnNode)instruction;
            if (!"(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;".concat("Lnet/minecraft/block/state/IBlockState;FI)V").equals(call.desc) || !"dropBlockAsItemWithChance".equals(call.name) && !"func_180653_a".equals(call.name)) continue;
            AbstractInsnNode stateLoad = FFDHeightTransformer.previousReal(FFDHeightTransformer.previousReal(FFDHeightTransformer.previousReal(instruction)));
            AbstractInsnNode positionLoad = FFDHeightTransformer.previousReal(stateLoad);
            FFDHeightTransformer.require(stateLoad instanceof VarInsnNode && stateLoad.getOpcode() == 25 && positionLoad instanceof VarInsnNode && positionLoad.getOpcode() == 25, "Missing piston destroy position/state arguments");
            method.instructions.insert(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, ((VarInsnNode)positionLoad).var), new VarInsnNode(25, ((VarInsnNode)stateLoad).var), new MethodInsnNode(184, GAMEPLAY_HOOKS, "spawnPistonDestroyParticles", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;)V", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one piston destroy loop, patched " + patched);
        LOGGER.info("Patched piston-destroyed block particles");
        if (CAVE_BIOMES_HEIGHT_CORE) {
            LOGGER.info("Delegated piston build-height bounds to CaveBiomesAPI");
        } else {
            LOGGER.info("Patched piston build-height bounds");
        }
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformFallingBlockLogic(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "checkFallable", "func_176503_e", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)V");
        int patched = FFDHeightTransformer.patchDynamicLowerBounds(method, 1, 2, 3);
        FFDHeightTransformer.require(patched == 3, "Expected three BlockFalling lower bounds, patched " + patched);
        LOGGER.info("Patched BlockFalling lower build-height bounds");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformDragonEgg(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "checkFall", "func_180683_d", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)V");
        int patched = FFDHeightTransformer.patchDynamicLowerBounds(method, 1, 2, 3);
        FFDHeightTransformer.require(patched == 3, "Expected three BlockDragonEgg lower bounds, patched " + patched);
        LOGGER.info("Patched BlockDragonEgg lower build-height bounds");
        return FFDHeightTransformer.write(node);
    }

    private static int patchDynamicLowerBounds(MethodNode method, int worldLocal, int posLocal, int expected) {
        int patched = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode jump;
            AbstractInsnNode next = instruction.getNext();
            if (instruction instanceof MethodInsnNode && "net/minecraft/util/math/BlockPos".equals(((MethodInsnNode)instruction).owner) && "()I".equals(((MethodInsnNode)instruction).desc) && ("getY".equals(((MethodInsnNode)instruction).name) || "func_177956_o".equals(((MethodInsnNode)instruction).name)) && (jump = FFDHeightTransformer.nextReal(instruction)) instanceof JumpInsnNode && (jump.getOpcode() == 155 || jump.getOpcode() == 158)) {
                int opcode = jump.getOpcode() == 155 ? 161 : 164;
                method.instructions.insertBefore(jump, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, worldLocal), new MethodInsnNode(184, HOOKS, "minY", "(Lnet/minecraft/world/World;)I", false)}));
                ((JumpInsnNode)jump).setOpcode(opcode);
                ++patched;
            }
            instruction = next;
        }
        return patched;
    }

    private static byte[] transformBlockPortal(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode update = FFDHeightTransformer.findMethod(node, "updateTick", "func_180650_b", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;Ljava/util/Random;)V");
        int patched = FFDHeightTransformer.patchDynamicLowerBounds(update, 1, 2, 1);
        FFDHeightTransformer.require(patched == 1, "Expected one portal lower bound, patched " + patched);
        LOGGER.info("Patched portal lower build-height bounds");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformPortalSize(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode constructor = FFDHeightTransformer.findMethod(node, "<init>", "<init>", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing$Axis;)V");
        int patched = FFDHeightTransformer.patchDynamicLowerBounds(constructor, 1, 2, 1);
        FFDHeightTransformer.require(patched == 1, "Expected one portal-size lower bound, patched " + patched);
        LOGGER.info("Patched portal-size lower build-height bound");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformMushroom(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "canBlockStay", "func_180671_f", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;)Z");
        int[] patched = FFDHeightTransformer.patchDynamicWorldBounds(method, 1);
        FFDHeightTransformer.require(patched[0] == 1 && patched[1] == 1, "Expected mushroom min/max bounds, patched " + patched[0] + "/" + patched[1]);
        LOGGER.info("Patched mushroom build-height bounds");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformLilyPad(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "canBlockStay", "func_180671_f", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;)Z");
        int[] patched = FFDHeightTransformer.patchDynamicWorldBounds(method, 1);
        FFDHeightTransformer.require(patched[0] == 1 && patched[1] == 1, "Expected lily-pad min/max bounds, patched " + patched[0] + "/" + patched[1]);
        FFDHeightTransformer.patchPlantWaterLevel(method, 1, 2, true);
        LOGGER.info("Patched lily-pad build-height bounds and fluid support");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformLilyPadItem(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "onItemRightClick", "func_77659_a", "(Lnet/minecraft/world/World;Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/util/EnumHand;)Lnet/minecraft/util/ActionResult;");
        FFDHeightTransformer.patchPlantWaterLevel(method, 1, 6, false);
        return FFDHeightTransformer.write(node);
    }

    private static void patchPlantWaterLevel(MethodNode method, int worldLocal, int posLocal, boolean aboveSupport) {
        int patched = 0;
        int external = 0;
        String fluidState = "git/jbredwards/fluidlogged_api/api/util/FluidState";
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            AbstractInsnNode lookup;
            if (instruction instanceof MethodInsnNode && instruction.getOpcode() == 184) {
                MethodInsnNode lookup2 = (MethodInsnNode)instruction;
                AbstractInsnNode next = FFDHeightTransformer.nextReal((AbstractInsnNode)lookup2);
                if (fluidState.equals(lookup2.owner) && "of".equals(lookup2.name) && ("(Lnet/minecraft/block/state/IBlockState;)L" + fluidState + ";").equals(lookup2.desc) && next instanceof MethodInsnNode && next.getOpcode() == 182) {
                    MethodInsnNode level = (MethodInsnNode)next;
                    if (fluidState.equals(level.owner) && "getLevel".equals(level.name) && "()I".equals(level.desc)) {
                        ++external;
                    }
                }
            }
            if (!(instruction instanceof FieldInsnNode) || instruction.getOpcode() != 178) continue;
            FieldInsnNode level = (FieldInsnNode)instruction;
            if (!"net/minecraft/block/BlockLiquid".equals(level.owner) || !"LEVEL".equals(level.name) && !"field_176367_b".equals(level.name) || !((lookup = FFDHeightTransformer.nextReal((AbstractInsnNode)level)) instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)lookup;
            if (!"net/minecraft/block/state/IBlockState".equals(call.owner) || !"(Lnet/minecraft/block/properties/IProperty;)Ljava/lang/Comparable;".equals(call.desc)) continue;
            method.instructions.insertBefore((AbstractInsnNode)level, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, worldLocal), new VarInsnNode(25, posLocal), new InsnNode(aboveSupport ? 4 : 3)}));
            method.instructions.remove((AbstractInsnNode)level);
            call.setOpcode(184);
            call.owner = GAMEPLAY_HOOKS;
            call.name = "plantWaterLevel";
            call.desc = "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;Z)Ljava/lang/Integer;";
            call.itf = false;
            instruction = call;
            ++patched;
        }
        FFDHeightTransformer.require(patched + external == 1, "Expected one plant water-level lookup in " + method.name + ", patched " + patched + ", handled by Fluidlogged API " + external);
    }

    private static int[] patchDynamicWorldBounds(MethodNode method, int worldLocal) {
        int minPatched = 0;
        int maxPatched = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            if (instruction instanceof MethodInsnNode && "net/minecraft/util/math/BlockPos".equals(((MethodInsnNode)instruction).owner) && "()I".equals(((MethodInsnNode)instruction).desc) && ("getY".equals(((MethodInsnNode)instruction).name) || "func_177956_o".equals(((MethodInsnNode)instruction).name))) {
                AbstractInsnNode operand = FFDHeightTransformer.nextReal(instruction);
                if (operand instanceof JumpInsnNode && operand.getOpcode() == 155) {
                    method.instructions.insertBefore(operand, (AbstractInsnNode)new VarInsnNode(25, worldLocal));
                    method.instructions.insertBefore(operand, (AbstractInsnNode)new MethodInsnNode(184, HOOKS, "minY", "(Lnet/minecraft/world/World;)I", false));
                    ((JumpInsnNode)operand).setOpcode(161);
                    ++minPatched;
                    instruction = next;
                    continue;
                }
                AbstractInsnNode jump = FFDHeightTransformer.nextReal(operand);
                if (FFDHeightTransformer.isIntConstant(operand, 0) && jump instanceof JumpInsnNode && jump.getOpcode() == 161) {
                    method.instructions.insertBefore(operand, (AbstractInsnNode)new VarInsnNode(25, worldLocal));
                    method.instructions.insertBefore(operand, (AbstractInsnNode)new MethodInsnNode(184, HOOKS, "minY", "(Lnet/minecraft/world/World;)I", false));
                    method.instructions.remove(operand);
                    ++minPatched;
                } else if (FFDHeightTransformer.isIntConstant(operand, 256) && jump instanceof JumpInsnNode && (jump.getOpcode() == 162 || jump.getOpcode() == 161)) {
                    method.instructions.insertBefore(operand, (AbstractInsnNode)new VarInsnNode(25, worldLocal));
                    method.instructions.insertBefore(operand, (AbstractInsnNode)new MethodInsnNode(184, HOOKS, "maxYExclusive", "(Lnet/minecraft/world/World;)I", false));
                    method.instructions.remove(operand);
                    ++maxPatched;
                }
            }
            instruction = next;
        }
        return new int[]{minPatched, maxPatched};
    }

    private static byte[] transformGrass(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.patchPowderSnowCover(node);
        MethodNode method = FFDHeightTransformer.findMethod(node, "updateTick", "func_180650_b", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;Ljava/util/Random;)V");
        int[] patched = FFDHeightTransformer.patchDynamicWorldBounds(method, 1);
        FFDHeightTransformer.require(patched[0] == 1 && patched[1] == 1, "Expected grass min/max bounds, patched " + patched[0] + "/" + patched[1]);
        boolean bukkitEvents = false;
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (instruction.getOpcode() != 187 || !(instruction instanceof TypeInsnNode) || !"org/bukkit/event/block/BlockFadeEvent".equals(((TypeInsnNode)instruction).desc)) continue;
            bukkitEvents = true;
        }
        int loadedChecks = 0;
        int stateWrites = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            MethodInsnNode call;
            if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 182 || !"net/minecraft/world/World".equals(call.owner)) continue;
            if (("isAreaLoaded".equals(call.name) || "func_175697_a".equals(call.name)) && "(Lnet/minecraft/util/math/BlockPos;I)Z".equals(call.desc)) {
                if (!bukkitEvents) {
                    method.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, GAMEPLAY_HOOKS, "canTickGrass", "(ZLnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z", false)}));
                }
                ++loadedChecks;
                continue;
            }
            if (!"setBlockState".equals(call.name) && !"func_175656_a".equals(call.name) || !"(Lnet/minecraft/util/math/BlockPos;".concat("Lnet/minecraft/block/state/IBlockState;)Z").equals(call.desc)) continue;
            call.setOpcode(184);
            call.owner = GAMEPLAY_HOOKS;
            call.name = "setGrassTickState";
            call.desc = "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;)Z";
            call.itf = false;
            ++stateWrites;
        }
        if (bukkitEvents) {
            FFDHeightTransformer.patchBukkitGrassTick(method);
        }
        FFDHeightTransformer.require(loadedChecks == 1 && stateWrites == (bukkitEvents ? 0 : 2), "Expected grass loaded check/state writes, patched " + loadedChecks + "/" + stateWrites);
        LOGGER.info("Patched grass spread build-height bounds and fluid survival");
        return FFDHeightTransformer.write(node);
    }

    private static void patchBukkitGrassTick(MethodNode method) {
        AbstractInsnNode lightStart = null;
        JumpInsnNode decayBranch = null;
        TypeInsnNode spread = null;
        MethodInsnNode spreadUpdate = null;
        JumpInsnNode spreadBranch = null;
        int stateWrites = 0;
        boolean beforeFade = true;
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (instruction instanceof TypeInsnNode && instruction.getOpcode() == 187) {
                String type = ((TypeInsnNode)instruction).desc;
                if ("org/bukkit/event/block/BlockFadeEvent".equals(type)) {
                    beforeFade = false;
                } else if ("org/bukkit/event/block/BlockSpreadEvent".equals(type)) {
                    spread = (TypeInsnNode)instruction;
                }
            }
            if (beforeFade && instruction instanceof JumpInsnNode) {
                decayBranch = (JumpInsnNode)instruction;
            }
            if (spread == null && !beforeFade && instruction instanceof JumpInsnNode) {
                spreadBranch = (JumpInsnNode)instruction;
            }
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (lightStart == null && "net/minecraft/world/World".equals(call.owner) && ("getLightFromNeighbors".equals(call.name) || "func_175671_l".equals(call.name)) && "(Lnet/minecraft/util/math/BlockPos;)I".equals(call.desc)) {
                lightStart = FFDHeightTransformer.previousReal(FFDHeightTransformer.previousReal(FFDHeightTransformer.previousReal((AbstractInsnNode)call)));
            }
            if (!"org/bukkit/block/BlockState".equals(call.owner) || !"update".equals(call.name) || !"(Z)Z".equals(call.desc)) continue;
            ++stateWrites;
            if (spread == null) continue;
            spreadUpdate = call;
        }
        FFDHeightTransformer.require(lightStart instanceof VarInsnNode && lightStart.getOpcode() == 25 && ((VarInsnNode)lightStart).var == 1 && decayBranch != null && decayBranch.getOpcode() == 164, "Missing Bukkit grass decay branch");
        FFDHeightTransformer.require(stateWrites == 2 && spread != null && spreadUpdate != null && spreadBranch != null && method.instructions.indexOf((AbstractInsnNode)spreadBranch.label) > method.instructions.indexOf(spreadUpdate), "Expected two Bukkit grass state writes, found " + stateWrites);
        AbstractInsnNode snapshot = FFDHeightTransformer.nextReal(FFDHeightTransformer.nextReal(spread));
        AbstractInsnNode result = FFDHeightTransformer.nextReal(spreadUpdate);
        FFDHeightTransformer.require(snapshot instanceof VarInsnNode && snapshot.getOpcode() == 25 && result != null && result.getOpcode() == 87, "Missing Bukkit grass spread snapshot/update result");
        int snapshotLocal = ((VarInsnNode)snapshot).var;
        LabelNode decay = new LabelNode();
        method.instructions.insert((AbstractInsnNode)decayBranch, FFDHeightTransformer.list(new AbstractInsnNode[]{decay, new FrameNode(3, 0, null, 0, null)}));
        method.instructions.insertBefore(lightStart, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, GAMEPLAY_HOOKS, "grassNeedsDecay", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z", false), new JumpInsnNode(154, decay)}));
        InsnList guard = FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1)});
        for (String coordinate : new String[]{"getX", "getY", "getZ"}) {
            guard.add((AbstractInsnNode)new VarInsnNode(25, snapshotLocal));
            guard.add((AbstractInsnNode)new MethodInsnNode(185, "org/bukkit/block/BlockState", coordinate, "()I", true));
        }
        guard.add((AbstractInsnNode)new MethodInsnNode(184, GAMEPLAY_HOOKS, "canGrassSpreadAt", "(Lnet/minecraft/world/World;III)Z", false));
        guard.add((AbstractInsnNode)new JumpInsnNode(153, spreadBranch.label));
        method.instructions.insertBefore((AbstractInsnNode)spread, guard);
    }

    private static byte[] transformFarmland(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode added = FFDHeightTransformer.findMethod(node, "onBlockAdded", "func_176213_c", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;)V");
        int solidChecks = 0;
        for (MethodNode method : new MethodNode[]{added, FFDHeightTransformer.findMethod(node, "neighborChanged", "func_189540_a", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/Block;Lnet/minecraft/util/math/BlockPos;)V")}) {
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                MethodInsnNode call;
                if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 182 || !"net/minecraft/block/material/Material".equals(call.owner) || !"isSolid".equals(call.name) && !"func_76220_a".equals(call.name) || !"()Z".equals(call.desc)) continue;
                InsnList arguments = new InsnList();
                arguments.add((AbstractInsnNode)new VarInsnNode(25, method == added ? 1 : 2));
                arguments.add((AbstractInsnNode)new VarInsnNode(25, method == added ? 2 : 3));
                method.instructions.insertBefore((AbstractInsnNode)call, arguments);
                method.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, GAMEPLAY_HOOKS, "farmlandShouldTurnToDirt", "(Lnet/minecraft/block/material/Material;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z", false));
                ++solidChecks;
            }
        }
        FFDHeightTransformer.require(solidChecks == 2, "Expected two farmland solid checks, patched " + solidChecks);
        MethodNode hasCrops = FFDHeightTransformer.findMethod(node, "hasCrops", "func_176529_d", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z");
        LabelNode originalCropCheck = new LabelNode();
        hasCrops.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, GAMEPLAY_HOOKS, "farmlandHasMaintainingBlock", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z", false), new JumpInsnNode(153, originalCropCheck), new InsnNode(4), new InsnNode(172), originalCropCheck}));
        MethodNode method = FFDHeightTransformer.findMethod(node, "hasWater", "func_176530_e", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            boolean foamfixLookup;
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            boolean blockLookup = call.getOpcode() == 182 && "net/minecraft/world/World".equals(call.owner) && ("getBlockState".equals(call.name) || "func_180495_p".equals(call.name)) && "(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;".equals(call.desc);
            boolean fluidloggedLookup = call.getOpcode() == 184 && "git/jbredwards/fluidlogged_api/api/util/FluidloggedUtils".equals(call.owner) && "getFluidOrReal".equals(call.name) && "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;".equals(call.desc);
            boolean bl = foamfixLookup = call.getOpcode() == 184 && "pl/asie/foamfix/ghostbuster/GhostBusterSafeAccessors".equals(call.owner) && "getBlockState".equals(call.name) && "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;".equals(call.desc);
            if (!blockLookup && !fluidloggedLookup && !foamfixLookup) continue;
            method.instructions.insertBefore((AbstractInsnNode)call, (AbstractInsnNode)new InsnNode(92));
            method.instructions.insert((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, GAMEPLAY_HOOKS, "farmlandFluidState", "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;)Lnet/minecraft/block/state/IBlockState;", false));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one farmland fluid lookup, patched " + patched);
        LOGGER.info("Patched farmland maintenance and fluid lookup");
        return FFDHeightTransformer.writeWithFrames(node);
    }

    private static void patchPowderSnowCover(ClassNode node) {
        MethodNode method = FFDHeightTransformer.findMethod(node, "getActualState", "func_176221_a", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/block/state/IBlockState".equals(call.owner) || !"getBlock".equals(call.name) && !"func_177230_c".equals(call.name) || !"()Lnet/minecraft/block/Block;".equals(call.desc)) continue;
            method.instructions.insert((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, GAMEPLAY_HOOKS, "snowCoverBlock", "(Lnet/minecraft/block/Block;)Lnet/minecraft/block/Block;", false));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one snow-cover block lookup in " + node.name + ", patched " + patched);
    }

    private static byte[] transformUnderwaterBonemeal(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "onItemUse", "func_180614_a", "(Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumHand;Lnet/minecraft/util/EnumFacing;FFF)Lnet/minecraft/util/EnumActionResult;");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 176) continue;
            method.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(25, 3), new VarInsnNode(25, 4), new VarInsnNode(25, 5), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/FFDUnderwaterBonemeal", "onItemUse", "(Lnet/minecraft/util/EnumActionResult;Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumHand;Lnet/minecraft/util/EnumFacing;)Lnet/minecraft/util/EnumActionResult;", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched > 0, "Expected dye interaction returns for underwater bonemeal");
        MethodNode bonemeal = FFDHeightTransformer.findMethod(node, "applyBonemeal", "applyBonemeal", "(Lnet/minecraft/item/ItemStack;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/util/EnumHand;)Z");
        int soundReturns = 0;
        for (AbstractInsnNode instruction = bonemeal.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 172) continue;
            bonemeal.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/FFDGrowthSounds", "onBonemeal", "(ZLnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z", false)}));
            ++soundReturns;
        }
        FFDHeightTransformer.require(soundReturns > 0, "Expected bonemeal result returns for growth sound");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformSeedPlantingSound(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "onItemUse", "func_180614_a", "(Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumHand;Lnet/minecraft/util/EnumFacing;FFF)Lnet/minecraft/util/EnumActionResult;");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/world/World".equals(call.owner) || !"setBlockState".equals(call.name) && !"func_175656_a".equals(call.name) && !"func_180501_a".equals(call.name) || !"(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;)Z".equals(call.desc) && !"(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;I)Z".equals(call.desc)) continue;
            method.instructions.insert(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 2), new VarInsnNode(25, 3), new VarInsnNode(25, 1), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/FFDGrowthSounds", "onPlant", "(ZLnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/entity/player/EntityPlayer;)Z", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one seed placement for planting sound, patched " + patched);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformStaticLiquid(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "updateTick", "func_180650_b", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;Ljava/util/Random;)V");
        int[] updatePatched = FFDHeightTransformer.patchDynamicWorldBounds(method, 1);
        MethodNode burn = FFDHeightTransformer.findMethod(node, "getCanBlockBurn", "func_176368_m", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z");
        int[] burnPatched = FFDHeightTransformer.patchDynamicWorldBounds(burn, 1);
        boolean fluidloggedBurn = FFDHeightTransformer.isFluidloggedStaticLiquidBurnHook(burn);
        FFDHeightTransformer.require(updatePatched[0] == 2 && updatePatched[1] == 1, "Expected static-liquid update min/max bounds, patched " + updatePatched[0] + "/" + updatePatched[1]);
        FFDHeightTransformer.require(burnPatched[0] == 1 && burnPatched[1] == 1 || burnPatched[0] == 0 && burnPatched[1] == 0 && fluidloggedBurn, "Expected static-liquid burn min/max bounds, patched " + burnPatched[0] + "/" + burnPatched[1]);
        LOGGER.info("Patched static-liquid fire checks build-height bounds");
        return FFDHeightTransformer.write(node);
    }

    private static boolean isFluidloggedStaticLiquidBurnHook(MethodNode method) {
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            MethodInsnNode call;
            if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 184 || !"git/jbredwards/fluidlogged_api/mod/asm/plugins/vanilla/block/PluginBlockStaticLiquid$Hooks".equals(call.owner) || !"getCanBlockBurn".equals(call.name) || !"(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z".equals(call.desc)) continue;
            return true;
        }
        return false;
    }

    private static byte[] transformChorusFlower(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "updateTick", "func_180650_b", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;Ljava/util/Random;)V");
        int[] patched = FFDHeightTransformer.patchDynamicWorldBounds(method, 1);
        FFDHeightTransformer.require(patched[0] == 0 && patched[1] == 1, "Expected one chorus-flower upper bound, patched " + patched[0] + "/" + patched[1]);
        LOGGER.info("Patched chorus-flower build-height bounds");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformExplosion(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "doExplosionB", "func_77279_a", "(Z)V");
        String sourceField = FFDHeightTransformer.findField(node, "Lnet/minecraft/entity/Entity;");
        String worldField = FFDHeightTransformer.findField(node, "Lnet/minecraft/world/World;");
        int patched = 0;
        int fortuneLocal = method.maxLocals++;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/block/Block".equals(call.owner) || !"dropBlockAsItemWithChance".equals(call.name) && !"func_180653_a".equals(call.name) || !call.desc.endsWith("FI)V")) continue;
            method.instructions.insertBefore((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(54, fortuneLocal), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, sourceField, "Lnet/minecraft/entity/Entity;"), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, worldField, "Lnet/minecraft/world/World;"), new MethodInsnNode(184, GAMEPLAY_HOOKS, "explosionDropChance", "(FLnet/minecraft/entity/Entity;Lnet/minecraft/world/World;)F", false), new VarInsnNode(21, fortuneLocal)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one explosion block-drop chance, patched " + patched);
        LOGGER.info("Patched TNT explosion block-drop decay rule");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformPathFinder(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        String budgetField = "ffd$navigationBudget";
        String routines = "xy177/farmersfuturedelight/common/registry/FFDVillagerRoutines";
        String point = "net/minecraft/pathfinding/PathPoint";
        node.fields.add(new FieldNode(4098, budgetField, "I", null, null));
        MethodNode prepare = FFDHeightTransformer.findMethod(node, "findPath", "func_186334_a", "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/entity/EntityLiving;DDDF)Lnet/minecraft/pathfinding/Path;");
        prepare.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 2), new VarInsnNode(23, 9), new MethodInsnNode(184, routines, "navigationBudget", "(Lnet/minecraft/entity/EntityLiving;F)I", false), new FieldInsnNode(181, node.name, budgetField, "I")}));
        MethodNode search = FFDHeightTransformer.findMethod(node, "findPath", "func_186335_a", "(L" + point + ";L" + point + ";F)Lnet/minecraft/pathfinding/Path;");
        int budgets = 0;
        int steps = 0;
        AbstractInsnNode instruction = search.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            if (instruction instanceof IntInsnNode && ((IntInsnNode)instruction).operand == 200) {
                search.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, budgetField, "I")}));
                search.instructions.remove(instruction);
                ++budgets;
            } else if (instruction instanceof MethodInsnNode) {
                MethodInsnNode invocation = (MethodInsnNode)instruction;
                if (point.equals(invocation.owner) && ("distanceManhattan".equals(invocation.name) || "func_186281_c".equals(invocation.name)) && FFDHeightTransformer.nextReal(instruction).getOpcode() == 56) {
                    search.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, budgetField, "I"), new MethodInsnNode(184, routines, "navigationStep", "(L" + point + ";L" + point + ";I)F", false)}));
                    search.instructions.remove(instruction);
                    ++steps;
                }
            }
            instruction = next;
        }
        FFDHeightTransformer.require(budgets == 1 && steps == 1, "Expected one path budget and one path-step metric, patched " + budgets + "/" + steps);
        LOGGER.info("Patched villager path-search budget and step distance");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformPathNavigateGround(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "getPathToPos", "func_179680_a", "(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/pathfinding/Path;");
        int patched = FFDHeightTransformer.patchPathNavigateLowerBounds(method, node.name, 2);
        FFDHeightTransformer.require(patched == 2, "Expected two ground-navigation lower bounds, patched " + patched);
        MethodNode pathableY = FFDHeightTransformer.findMethod(node, "getPathablePosY", "func_179687_p", "()I");
        FieldInsnNode entityField = FFDHeightTransformer.findReferencedFieldInstruction(pathableY, "Lnet/minecraft/entity/EntityLiving;");
        int rounded = 0;
        AbstractInsnNode instruction = pathableY.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            if (instruction.getOpcode() == 142) {
                pathableY.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, entityField.owner, entityField.name, entityField.desc), new MethodInsnNode(184, HOOKS, "pathableY", "(DLnet/minecraft/entity/Entity;)I", false)}));
                pathableY.instructions.remove(instruction);
                ++rounded;
            }
            instruction = next;
        }
        FFDHeightTransformer.require(rounded == 3, "Expected three ground-navigation Y conversions, patched " + rounded);
        MethodNode pathFollow = new MethodNode(4, "getPathToPos".equals(method.name) ? "pathFollow" : "func_75508_h", "()V", null, null);
        pathFollow.instructions.add(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, entityField.owner, entityField.name, entityField.desc), new MethodInsnNode(184, GAMEPLAY_HOOKS, "advanceWaterSinkingPath", "(Lnet/minecraft/entity/EntityLiving;)V", false), new VarInsnNode(25, 0), new MethodInsnNode(183, node.superName, pathFollow.name, "()V", false), new InsnNode(177)}));
        node.methods.add(pathFollow);
        MethodNode searchRange = new MethodNode(1, "getPathToPos".equals(method.name) ? "getPathSearchRange" : "func_111269_d", "()F", null, null);
        searchRange.instructions.add(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, entityField.owner, entityField.name, entityField.desc), new VarInsnNode(25, 0), new MethodInsnNode(183, node.superName, searchRange.name, "()F", false), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/registry/FFDVillagerRoutines", "navigationRange", "(Lnet/minecraft/entity/EntityLiving;F)F", false), new InsnNode(174)}));
        node.methods.add(searchRange);
        LOGGER.info("Patched ground-navigation lower bounds and negative-Y rounding");
        return FFDHeightTransformer.write(node);
    }

    private static int patchPathNavigateLowerBounds(MethodNode method, String owner, int expected) {
        FieldInsnNode worldField = FFDHeightTransformer.findReferencedFieldInstruction(method, "Lnet/minecraft/world/World;");
        int patched = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode jump;
            AbstractInsnNode next = instruction.getNext();
            if (instruction instanceof MethodInsnNode && "net/minecraft/util/math/BlockPos".equals(((MethodInsnNode)instruction).owner) && "()I".equals(((MethodInsnNode)instruction).desc) && ("getY".equals(((MethodInsnNode)instruction).name) || "func_177956_o".equals(((MethodInsnNode)instruction).name)) && (jump = FFDHeightTransformer.nextReal(instruction)) instanceof JumpInsnNode && (jump.getOpcode() == 158 || jump.getOpcode() == 155)) {
                int opcode = jump.getOpcode() == 158 ? 164 : 161;
                method.instructions.insertBefore(jump, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, worldField.owner, worldField.name, worldField.desc), new MethodInsnNode(184, HOOKS, "minY", "(Lnet/minecraft/world/World;)I", false)}));
                ((JumpInsnNode)jump).setOpcode(opcode);
                if (++patched == expected) break;
            }
            instruction = next;
        }
        return patched;
    }

    private static byte[] transformWalkNodeProcessor(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        String pathMinYField = "ffd$pathMinY";
        node.fields.add(new FieldNode(2, pathMinYField, "I", null, null));
        MethodNode init = FFDHeightTransformer.findMethod(node, "init", "func_186315_a", "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/entity/EntityLiving;)V");
        init.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 2), new MethodInsnNode(184, HOOKS, "minY", "(Lnet/minecraft/entity/Entity;)I", false), new FieldInsnNode(181, node.name, pathMinYField, "I")}));
        MethodNode method = FFDHeightTransformer.findMethod(node, "getStart", "func_186318_b", "()Lnet/minecraft/pathfinding/PathPoint;");
        int patched = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode jump;
            AbstractInsnNode next = instruction.getNext();
            if (instruction instanceof MethodInsnNode && "net/minecraft/util/math/BlockPos".equals(((MethodInsnNode)instruction).owner) && "()I".equals(((MethodInsnNode)instruction).desc) && ("getY".equals(((MethodInsnNode)instruction).name) || "func_177956_o".equals(((MethodInsnNode)instruction).name)) && (jump = FFDHeightTransformer.nextReal(instruction)) instanceof JumpInsnNode && jump.getOpcode() == 158) {
                method.instructions.insertBefore(jump, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, pathMinYField, "I")}));
                ((JumpInsnNode)jump).setOpcode(164);
                ++patched;
            }
            instruction = next;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one walk-node lower build-height bound, patched " + patched);
        MethodNode safePoint = FFDHeightTransformer.findMethod(node, "getSafePoint", "func_186332_a", "(IIIIDLnet/minecraft/util/EnumFacing;)Lnet/minecraft/pathfinding/PathPoint;");
        int safePointPatched = 0;
        AbstractInsnNode instruction2 = safePoint.instructions.getFirst();
        while (instruction2 != null) {
            AbstractInsnNode next = instruction2.getNext();
            AbstractInsnNode jump = FFDHeightTransformer.nextReal(instruction2);
            if (instruction2 instanceof VarInsnNode && instruction2.getOpcode() == 21 && ((VarInsnNode)instruction2).var == 2 && jump instanceof JumpInsnNode && jump.getOpcode() == 158) {
                safePoint.instructions.insertBefore(jump, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, pathMinYField, "I")}));
                ((JumpInsnNode)jump).setOpcode(164);
                ++safePointPatched;
            }
            instruction2 = next;
        }
        FFDHeightTransformer.require(safePointPatched == 1, "Expected one safe-point lower build-height bound, patched " + safePointPatched);
        boolean mcp = "init".equals(init.name);
        String pathPoint = "net/minecraft/pathfinding/PathPoint";
        String pointDescriptor = "L" + pathPoint + ";";
        MethodNode sinkingPoint = new MethodNode(4098, "ffd$waterSinkingPoint", "(" + pointDescriptor + ")" + pointDescriptor, null, null);
        LabelNode unchangedPoint = new LabelNode();
        sinkingPoint.instructions.add(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new JumpInsnNode(198, unchangedPoint), new VarInsnNode(25, 1), new VarInsnNode(25, 0), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, mcp ? "blockaccess" : "field_176169_a", "Lnet/minecraft/world/IBlockAccess;"), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, mcp ? "entity" : "field_186326_b", "Lnet/minecraft/entity/EntityLiving;"), new MethodInsnNode(184, GAMEPLAY_HOOKS, "waterSinkingPathY", "(" + pointDescriptor + "Lnet/minecraft/pathfinding/WalkNodeProcessor;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/entity/EntityLiving;)I", false), new VarInsnNode(54, 2), new VarInsnNode(21, 2), new VarInsnNode(25, 1), new FieldInsnNode(180, pathPoint, mcp ? "y" : "field_75837_b", "I"), new JumpInsnNode(159, unchangedPoint), new VarInsnNode(25, 0), new VarInsnNode(25, 1), new FieldInsnNode(180, pathPoint, mcp ? "x" : "field_75839_a", "I"), new VarInsnNode(21, 2), new VarInsnNode(25, 1), new FieldInsnNode(180, pathPoint, mcp ? "z" : "field_75838_c", "I"), new MethodInsnNode(182, node.name, mcp ? "openPoint" : "func_176159_a", "(III)" + pointDescriptor, false), new VarInsnNode(58, 3), new VarInsnNode(25, 3), new FieldInsnNode(178, "net/minecraft/pathfinding/PathNodeType", "WATER", "Lnet/minecraft/pathfinding/PathNodeType;"), new FieldInsnNode(181, pathPoint, mcp ? "nodeType" : "field_186287_m", "Lnet/minecraft/pathfinding/PathNodeType;"), new VarInsnNode(25, 3), new VarInsnNode(25, 3), new FieldInsnNode(180, pathPoint, mcp ? "costMalus" : "field_186286_l", "F"), new VarInsnNode(25, 1), new FieldInsnNode(180, pathPoint, mcp ? "costMalus" : "field_186286_l", "F"), new MethodInsnNode(184, "java/lang/Math", "max", "(FF)F", false), new FieldInsnNode(181, pathPoint, mcp ? "costMalus" : "field_186286_l", "F"), new VarInsnNode(25, 3), new InsnNode(176), unchangedPoint, new FrameNode(3, 0, null, 0, null), new VarInsnNode(25, 1), new InsnNode(176)}));
        node.methods.add(sinkingPoint);
        for (AbstractInsnNode instruction3 = safePoint.instructions.getFirst(); instruction3 != null; instruction3 = instruction3.getNext()) {
            if (instruction3.getOpcode() != 176) continue;
            safePoint.instructions.insertBefore(instruction3, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new InsnNode(95), new MethodInsnNode(183, node.name, sinkingPoint.name, sinkingPoint.desc, false)}));
        }
        MethodNode pathNodeType = FFDHeightTransformer.findMethod(node, "getPathNodeType", "func_186330_a", "(Lnet/minecraft/world/IBlockAccess;III)Lnet/minecraft/pathfinding/PathNodeType;");
        int pathNodeTypePatched = 0;
        AbstractInsnNode instruction4 = pathNodeType.instructions.getFirst();
        while (instruction4 != null) {
            AbstractInsnNode next = instruction4.getNext();
            AbstractInsnNode previous = FFDHeightTransformer.previousReal(instruction4);
            AbstractInsnNode jump = FFDHeightTransformer.nextReal(instruction4);
            if (instruction4.getOpcode() == 4 && previous instanceof VarInsnNode && previous.getOpcode() == 21 && ((VarInsnNode)previous).var == 3 && jump instanceof JumpInsnNode && jump.getOpcode() == 161) {
                pathNodeType.instructions.insertBefore(instruction4, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, pathMinYField, "I"), new InsnNode(4), new InsnNode(96)}));
                pathNodeType.instructions.remove(instruction4);
                ++pathNodeTypePatched;
            }
            instruction4 = next;
        }
        FFDHeightTransformer.require(pathNodeTypePatched == 1, "Expected one path-node floor lookup bound, patched " + pathNodeTypePatched);
        LOGGER.info("Patched walk-node lower build-height bounds");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformSquid(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode update = FFDHeightTransformer.findMethod(node, "onLivingUpdate", "func_70636_d", "()V");
        boolean mcp = "onLivingUpdate".equals(update.name);
        String squid = "Lnet/minecraft/entity/passive/EntitySquid;";
        String skipTravelField = "ffdSkipInterpolatedTravel";
        node.fields.add(new FieldNode(4098, skipTravelField, "Z", null, null));
        MethodNode clinit = FFDHeightTransformer.findMethodOptional(node, "<clinit>", "<clinit>", "()V");
        if (clinit == null) {
            clinit = new MethodNode(8, "<clinit>", "()V", null, null);
            clinit.instructions.add((AbstractInsnNode)new InsnNode(177));
            node.methods.add(clinit);
        }
        FFDHeightTransformer.insertBeforeReturns(clinit, FFDHeightTransformer.list(new AbstractInsnNode[]{new MethodInsnNode(184, SQUID_AGE_HOOKS, "initialize", "()V", false)}));
        String[] mcpNames = new String[]{"entityInit", "writeEntityToNBT", "readEntityFromNBT", "notifyDataManagerChange", "onInitialSpawn", "processInteract", "isChild"};
        String[] srgNames = new String[]{"func_70088_a", "func_70014_b", "func_70037_a", "func_184206_a", "func_180482_a", "func_184645_a", "func_70631_g_"};
        String[] descriptors = new String[]{"()V", "(Lnet/minecraft/nbt/NBTTagCompound;)V", "(Lnet/minecraft/nbt/NBTTagCompound;)V", "(Lnet/minecraft/network/datasync/DataParameter;)V", "(Lnet/minecraft/world/DifficultyInstance;Lnet/minecraft/entity/IEntityLivingData;)Lnet/minecraft/entity/IEntityLivingData;", "(Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/util/EnumHand;)Z", "()Z"};
        for (int i = 0; i < mcpNames.length; ++i) {
            FFDHeightTransformer.require(FFDHeightTransformer.findMethodOptional(node, mcpNames[i], srgNames[i], descriptors[i]) == null, "Unexpected squid age override " + mcpNames[i]);
            String string = mcp ? mcpNames[i] : srgNames[i];
            MethodNode method = new MethodNode(i == 0 ? 4 : 1, string, descriptors[i], null, null);
            node.methods.add(method);
            method.instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
            if (i <= 4) {
                if (i > 0) {
                    method.instructions.add((AbstractInsnNode)new VarInsnNode(25, 1));
                }
                if (i == 4) {
                    method.instructions.add((AbstractInsnNode)new VarInsnNode(25, 2));
                }
                method.instructions.add((AbstractInsnNode)new MethodInsnNode(183, node.superName, string, descriptors[i], false));
                method.instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
            }
            if (i == 0) {
                method.instructions.add((AbstractInsnNode)new MethodInsnNode(184, SQUID_AGE_HOOKS, "register", "(" + squid + ")V", false));
            } else if (i == 1 || i == 2) {
                method.instructions.add((AbstractInsnNode)new VarInsnNode(25, 1));
                method.instructions.add((AbstractInsnNode)new MethodInsnNode(184, SQUID_AGE_HOOKS, i == 1 ? "write" : "read", "(" + squid + "Lnet/minecraft/nbt/NBTTagCompound;)V", false));
            } else if (i == 3) {
                LabelNode done = new LabelNode();
                method.instructions.add(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, SQUID_AGE_HOOKS, "ageChanged", "(" + squid + "Lnet/minecraft/network/datasync/DataParameter;)Z", false), new JumpInsnNode(153, done), new VarInsnNode(25, 0), new VarInsnNode(25, 0), new MethodInsnNode(184, SQUID_AGE_HOOKS, "size", "(" + squid + ")F", false), new InsnNode(89), new MethodInsnNode(182, node.name, mcp ? "setSize" : "func_70105_a", "(FF)V", false), done, new FrameNode(3, 0, null, 0, null)}));
            } else if (i == 4) {
                method.instructions.add((AbstractInsnNode)new MethodInsnNode(184, SQUID_AGE_HOOKS, "spawn", "(Lnet/minecraft/entity/IEntityLivingData;" + squid + ")Lnet/minecraft/entity/IEntityLivingData;", false));
            } else if (i == 5) {
                method.instructions.add(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, SQUID_AGE_HOOKS, "interact", "(" + squid + "Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/util/EnumHand;)Z", false)}));
            } else {
                method.instructions.add((AbstractInsnNode)new MethodInsnNode(184, SQUID_AGE_HOOKS, "isChild", "(" + squid + ")Z", false));
            }
            method.instructions.add((AbstractInsnNode)new InsnNode(i < 4 ? 177 : (i == 4 ? 176 : 172)));
        }
        int ageUpdates = 0;
        for (AbstractInsnNode abstractInsnNode : update.instructions.toArray()) {
            if (!(abstractInsnNode instanceof MethodInsnNode) || abstractInsnNode.getOpcode() != 183 || !update.name.equals(((MethodInsnNode)abstractInsnNode).name) || !"()V".equals(((MethodInsnNode)abstractInsnNode).desc)) continue;
            update.instructions.insertBefore(abstractInsnNode, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 0), new VarInsnNode(25, 0), new FieldInsnNode(180, "net/minecraft/entity/EntityLivingBase", mcp ? "newPosRotationIncrements" : "field_70716_bi", "I"), new MethodInsnNode(184, SQUID_BEHAVIOR_HOOKS, "shouldSkipInterpolatedTravel", "(" + squid + "I)Z", false), new FieldInsnNode(181, node.name, skipTravelField, "Z")}));
            update.instructions.insert(abstractInsnNode, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, SQUID_AGE_HOOKS, "tick", "(" + squid + ")V", false)}));
            ++ageUpdates;
        }
        FFDHeightTransformer.require(ageUpdates == 1, "Expected one squid parent update, patched " + ageUpdates);
        MethodNode methodNode = FFDHeightTransformer.findMethod(node, "travel", "func_191986_a", "(FFF)V");
        LabelNode normalTravel = new LabelNode();
        methodNode.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, skipTravelField, "Z"), new JumpInsnNode(153, normalTravel), new VarInsnNode(25, 0), new InsnNode(3), new FieldInsnNode(181, node.name, skipTravelField, "Z"), new InsnNode(177), normalTravel, new FrameNode(3, 0, null, 0, null)}));
        MethodNode eye = FFDHeightTransformer.findMethod(node, "getEyeHeight", "func_70047_e", "()F");
        for (AbstractInsnNode instruction : eye.instructions.toArray()) {
            if (instruction.getOpcode() != 174) continue;
            eye.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, SQUID_AGE_HOOKS, "eyeHeight", "(F" + squid + ")F", false)}));
        }
        MethodNode methodNode2 = FFDHeightTransformer.findMethod(node, "initEntityAI", "func_184651_r", "()V");
        FFDHeightTransformer.require(FFDHeightTransformer.insertBeforeReturns(methodNode2, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, SQUID_BEHAVIOR_HOOKS, "register", "(" + squid + ")V", false)})) == 1, "Expected one squid goal setup exit");
        MethodNode canSpawn = FFDHeightTransformer.findMethod(node, "getCanSpawnHere", "func_70601_bi", "()Z");
        FFDHeightTransformer.replace(canSpawn, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, SQUID_BEHAVIOR_HOOKS, "canSpawn", "(" + squid + ")Z", false), new InsnNode(172)}));
        String attackName = mcp ? "attackEntityFrom" : "func_70097_a";
        String attackDesc = "(Lnet/minecraft/util/DamageSource;F)Z";
        FFDHeightTransformer.require(FFDHeightTransformer.findMethodOptional(node, "attackEntityFrom", "func_70097_a", attackDesc) == null, "Unexpected squid damage override");
        MethodNode attack = new MethodNode(1, attackName, attackDesc, null, null);
        node.methods.add(attack);
        attack.instructions.add(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(23, 2), new MethodInsnNode(183, node.superName, attackName, attackDesc, false), new VarInsnNode(25, 0), new MethodInsnNode(184, SQUID_BEHAVIOR_HOOKS, "hurt", "(Z" + squid + ")Z", false), new InsnNode(172)}));
        MethodNode status = FFDHeightTransformer.findMethodOptional(node, "handleStatusUpdate", "func_70103_a", "(B)V");
        if (status != null) {
            LabelNode original = new LabelNode();
            status.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(21, 1), new MethodInsnNode(184, SQUID_BEHAVIOR_HOOKS, "handleInk", "(" + squid + "B)Z", false), new JumpInsnNode(153, original), new InsnNode(177), original, new FrameNode(3, 0, null, 0, null)}));
        }
        LOGGER.info("Patched squid age, spawning, metadata, NBT, goals, ink and client motion");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformZombifiedPiglin(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode eye = FFDHeightTransformer.findMethodOptional(node, "getEyeHeight", "func_70047_e", "()F");
        if (eye != null) {
            for (AbstractInsnNode instruction : eye.instructions.toArray()) {
                if (instruction.getOpcode() != 174) continue;
                eye.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/FFDPiglinEvents", "eyeHeight", "(FLnet/minecraft/entity/monster/EntityPigZombie;)F", false)}));
            }
            return FFDHeightTransformer.write(node);
        }
        boolean mcp = node.methods.stream().anyMatch(method -> "initEntityAI".equals(method.name));
        eye = new MethodNode(1, mcp ? "getEyeHeight" : "func_70047_e", "()F", null, null);
        eye.instructions.add(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(183, node.superName, eye.name, "()F", false), new VarInsnNode(25, 0), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/FFDPiglinEvents", "eyeHeight", "(FLnet/minecraft/entity/monster/EntityPigZombie;)F", false), new InsnNode(174)}));
        eye.maxStack = 2;
        eye.maxLocals = 1;
        node.methods.add(eye);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformVillageGolems(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode tick = FFDHeightTransformer.findMethod(node, "tick", "func_75560_a", "(I)V");
        int patched = 0;
        for (AbstractInsnNode instruction : tick.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"java/util/Random".equals(call.owner) || !"nextInt".equals(call.name) || !"(I)I".equals(call.desc) || !FFDHeightTransformer.isIntConstant(FFDHeightTransformer.previousReal(instruction), 7000)) continue;
            tick.instructions.insert(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/registry/FFDVillagerGolems", "legacySpawnRoll", "(ILnet/minecraft/village/Village;)I", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one legacy village golem roll, patched " + patched);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformVillagerConversion(byte[] basicClass, boolean curing) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = curing ? FFDHeightTransformer.findMethod(node, "finishConversion", "func_190738_dp", "()V") : FFDHeightTransformer.findMethod(node, "onKillEntity", "func_70074_a", "(Lnet/minecraft/entity/EntityLivingBase;)V");
        int patched = 0;
        int initialized = 0;
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            boolean bukkitSpawn;
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (curing && "net/minecraft/entity/passive/EntityVillager".equals(call.owner) && ("finalizeMobSpawn".equals(call.name) || "func_190672_a".equals(call.name)) && "(Lnet/minecraft/world/DifficultyInstance;Lnet/minecraft/entity/IEntityLivingData;Z)Lnet/minecraft/entity/IEntityLivingData;".equals(call.desc)) {
                method.instructions.insertBefore((AbstractInsnNode)call, (AbstractInsnNode)new VarInsnNode(25, 0));
                call.setOpcode(184);
                call.owner = "xy177/farmersfuturedelight/common/registry/FFDVillagerConversion";
                call.name = "initializeCure";
                call.desc = "(Lnet/minecraft/entity/passive/EntityVillager;Lnet/minecraft/world/DifficultyInstance;Lnet/minecraft/entity/IEntityLivingData;ZLnet/minecraft/entity/monster/EntityZombieVillager;)Lnet/minecraft/entity/IEntityLivingData;";
                ++initialized;
                continue;
            }
            boolean bl = bukkitSpawn = ("addEntity".equals(call.name) || "spawnEntity".equals(call.name)) && "(Lnet/minecraft/entity/Entity;Lorg/bukkit/event/entity/CreatureSpawnEvent$SpawnReason;)Z".equals(call.desc);
            if (!bukkitSpawn && (!"spawnEntity".equals(call.name) && !"func_72838_d".equals(call.name) || !"(Lnet/minecraft/entity/Entity;)Z".equals(call.desc))) continue;
            InsnList callback = new InsnList();
            if (bukkitSpawn) {
                callback.add((AbstractInsnNode)new InsnNode(95));
            }
            callback.add((AbstractInsnNode)new VarInsnNode(25, curing ? 0 : 1));
            callback.add((AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/common/registry/FFDVillagerConversion", curing ? "onCure" : "onInfection", "(Lnet/minecraft/entity/Entity;" + (curing ? "Lnet/minecraft/entity/monster/EntityZombieVillager;" : "Lnet/minecraft/entity/EntityLivingBase;") + ")Lnet/minecraft/entity/Entity;", false));
            if (bukkitSpawn) {
                callback.add((AbstractInsnNode)new InsnNode(95));
            }
            method.instructions.insertBefore(instruction, callback);
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one villager conversion spawn, patched " + patched);
        FFDHeightTransformer.require(initialized == (curing ? 1 : 0), "Unexpected villager cure initialization count " + initialized);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformProbeProviders(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        String hooks = "xy177/farmersfuturedelight/common/compat/FFDProbeCompat";
        boolean nativeCauldronInfo = node.methods.stream().anyMatch(method -> "showCauldron".equals(method.name));
        block0: for (MethodNode method2 : node.methods) {
            if ("register".equals(method2.name) && "(Lmcp/mobius/waila/api/IWailaRegistrar;)V".equals(method2.desc)) {
                for (AbstractInsnNode instruction : method2.instructions.toArray()) {
                    if (instruction.getOpcode() != 177) continue;
                    method2.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new FieldInsnNode(178, "mcp/mobius/waila/addons/core/HUDHandlerBlocks", "INSTANCE", "Lmcp/mobius/waila/api/IWailaDataProvider;"), new LdcInsnNode((Object)Type.getObjectType((String)"xy177/farmersfuturedelight/common/tile/TileEntityBeehive")), new MethodInsnNode(185, "mcp/mobius/waila/api/IWailaRegistrar", "registerNBTProvider", "(Lmcp/mobius/waila/api/IWailaDataProvider;Ljava/lang/Class;)V", true)}));
                }
                continue;
            }
            if ("addProbeEntityInfo".equals(method2.name)) {
                int professionBranches = 0;
                for (AbstractInsnNode instruction : method2.instructions.toArray()) {
                    if (instruction.getOpcode() != 193 || !"net/minecraft/entity/passive/EntityVillager".equals(((TypeInsnNode)instruction).desc)) continue;
                    method2.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 2), new MethodInsnNode(184, hooks, "legacyVillagerInfo", "(Lnet/minecraft/entity/Entity;Ljava/lang/Object;)Z", false)}));
                    method2.instructions.remove(instruction);
                    ++professionBranches;
                }
                if (professionBranches != 0) continue;
                for (AbstractInsnNode instruction = method2.instructions.getLast(); instruction != null; instruction = instruction.getPrevious()) {
                    if (instruction.getOpcode() != 177) continue;
                    method2.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 5), new VarInsnNode(25, 2), new MethodInsnNode(184, hooks, "legacyVillagerInfo", "(Lnet/minecraft/entity/Entity;Ljava/lang/Object;)Z", false), new InsnNode(87)}));
                    continue block0;
                }
                continue;
            }
            if ("getWailaBody".equals(method2.name) && method2.desc.startsWith("(Lnet/minecraft/entity/Entity;")) {
                LabelNode fallback = new LabelNode();
                method2.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, hooks, "wailaVillager", "(Lnet/minecraft/entity/Entity;Ljava/util/List;)Ljava/util/List;", false), new InsnNode(89), new JumpInsnNode(198, fallback), new InsnNode(176), fallback, new FrameNode(4, 0, null, 1, new Object[]{"java/util/List"}), new InsnNode(87)}));
                continue;
            }
            if ("showCauldron".equals(method2.name)) {
                LabelNode vanilla = new LabelNode();
                method2.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, hooks, "cauldron", "(Ljava/lang/Object;Lnet/minecraft/block/state/IBlockState;)Z", false), new JumpInsnNode(153, vanilla), new InsnNode(177), vanilla, new FrameNode(3, 0, null, 0, null)}));
                continue;
            }
            if (!"addProbeInfo".equals(method2.name)) continue;
            method2.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 2), new VarInsnNode(25, 4), new VarInsnNode(25, 5), new VarInsnNode(25, 6), new InsnNode(nativeCauldronInfo ? 4 : 3), new MethodInsnNode(184, hooks, "blockInfo", "(Ljava/lang/Object;Lnet/minecraft/world/World;Lnet/minecraft/block/state/IBlockState;Ljava/lang/Object;Z)V", false)}));
        }
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformImplicitEnchantmentSources(byte[] basicClass, boolean trade, String descriptor) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        String registry = "net/minecraft/util/registry/RegistryNamespaced";
        String original = trade ? "(Ljava/util/Random;)Ljava/lang/Object;" : "()Ljava/util/Iterator;";
        for (MethodNode method : node.methods) {
            if (!descriptor.equals(method.desc)) continue;
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                AbstractInsnNode receiver;
                if (!(instruction instanceof MethodInsnNode) || instruction.getOpcode() != 182) continue;
                MethodInsnNode call = (MethodInsnNode)instruction;
                if (!registry.equals(call.owner) || !original.equals(call.desc) || !((receiver = FFDHeightTransformer.previousReal((AbstractInsnNode)(trade ? FFDHeightTransformer.previousReal((AbstractInsnNode)call) : call))) instanceof FieldInsnNode) || receiver.getOpcode() != 178 || !"net/minecraft/enchantment/Enchantment".equals(((FieldInsnNode)receiver).owner)) continue;
                method.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/common/enchantment/EnchantmentSwiftSneak", trade ? "randomTrade" : "discoverable", "(L" + registry + ";" + original.substring(1), false));
                return FFDHeightTransformer.write(node);
            }
        }
        return basicClass;
    }

    private static byte[] transformVillagerTrades(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        String hooks = "xy177/farmersfuturedelight/common/registry/FFDVillagerRestocking";
        String villager = "Lnet/minecraft/entity/passive/EntityVillager;";
        String compound = "Lnet/minecraft/nbt/NBTTagCompound;";
        String recipes = "Lnet/minecraft/village/MerchantRecipeList;";
        MethodNode trade = FFDHeightTransformer.findMethod(node, "useRecipe", "func_70933_a", "(Lnet/minecraft/village/MerchantRecipe;)V");
        MethodNode updateAiTasks = FFDHeightTransformer.findMethod(node, "updateAITasks", "func_70619_bc", "()V");
        int vanillaRestockChecks = 0;
        for (AbstractInsnNode abstractInsnNode : updateAiTasks.instructions.toArray()) {
            AbstractInsnNode condition;
            if (!(abstractInsnNode instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)abstractInsnNode;
            if (!"isTrading".equals(call.name) && !"func_70940_q".equals(call.name) || !"()Z".equals(call.desc)) continue;
            AbstractInsnNode receiver = FFDHeightTransformer.previousReal((AbstractInsnNode)call);
            for (condition = call.getNext(); condition != null && condition.getOpcode() < 0; condition = condition.getNext()) {
            }
            FFDHeightTransformer.require(receiver instanceof VarInsnNode && receiver.getOpcode() == 25 && ((VarInsnNode)receiver).var == 0, "Expected villager receiver before vanilla trade refresh check");
            FFDHeightTransformer.require(condition instanceof JumpInsnNode && condition.getOpcode() == 154, "Expected vanilla trade refresh guard to skip to the next updateAITasks section");
            InsnList skipModernRestock = new InsnList();
            skipModernRestock.add((AbstractInsnNode)new VarInsnNode(25, 0));
            skipModernRestock.add((AbstractInsnNode)new MethodInsnNode(184, hooks, "isManaged", "(" + villager + ")Z", false));
            skipModernRestock.add((AbstractInsnNode)new JumpInsnNode(154, ((JumpInsnNode)condition).label));
            updateAiTasks.instructions.insertBefore(receiver, skipModernRestock);
            ++vanillaRestockChecks;
        }
        FFDHeightTransformer.require(vanillaRestockChecks == 1, "Expected one vanilla villager trade refresh check, patched " + vanillaRestockChecks);
        MethodNode removed = FFDHeightTransformer.findMethodOptional(node, "setDead", "func_70106_y", "()V");
        if (removed == null) {
            removed = new MethodNode(1, "useRecipe".equals(trade.name) ? "setDead" : "func_70106_y", "()V", null, null);
            removed.instructions.add(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(183, node.superName, removed.name, "()V", false), new InsnNode(177)}));
            removed.maxStack = 1;
            removed.maxLocals = 1;
            node.methods.add(removed);
        }
        removed.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/registry/FFDVillagerRoutines", "onRemoved", "(" + villager + ")V", false)}));
        String stateHooks = "xy177/farmersfuturedelight/common/registry/FFDVillagerTypes";
        MethodNode eyeHeight = FFDHeightTransformer.findMethod(node, "getEyeHeight", "func_70047_e", "()F");
        for (AbstractInsnNode instruction : eyeHeight.instructions.toArray()) {
            if (instruction.getOpcode() != 174) continue;
            eyeHeight.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, stateHooks, "eyeHeight", "(F" + villager + ")F", false)}));
        }
        MethodNode methodNode = FFDHeightTransformer.findMethod(node, "getDisplayName", "func_145748_c_", "()Lnet/minecraft/util/text/ITextComponent;");
        LabelNode legacyName = new LabelNode();
        methodNode.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, stateHooks, "displayName", "(" + villager + ")Lnet/minecraft/util/text/ITextComponent;", false), new InsnNode(89), new JumpInsnNode(198, legacyName), new InsnNode(176), legacyName, new FrameNode(4, 0, null, 1, new Object[]{"net/minecraft/util/text/ITextComponent"}), new InsnNode(87)}));
        MethodNode professionSetter = FFDHeightTransformer.findMethod(node, "setProfession", "func_70938_b", "(I)V");
        professionSetter.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/registry/FFDProfessionWorkstations", "onExplicitProfession", "(" + villager + ")V", false)}));
        MethodNode initialize = FFDHeightTransformer.findMethod(node, "finalizeMobSpawn", "func_190672_a", "(Lnet/minecraft/world/DifficultyInstance;Lnet/minecraft/entity/IEntityLivingData;Z)Lnet/minecraft/entity/IEntityLivingData;");
        int randomProfessionCalls = 0;
        for (AbstractInsnNode instruction : initialize.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            AbstractInsnNode[] call = (AbstractInsnNode[])instruction;
            if (!"net/minecraftforge/fml/common/registry/VillagerRegistry".equals(call.owner) || !"setRandomProfession".equals(call.name) || !("(" + villager + "Ljava/util/Random;)V").equals(call.desc)) continue;
            call.owner = "xy177/farmersfuturedelight/common/registry/FFDProfessionWorkstations";
            ++randomProfessionCalls;
        }
        FFDHeightTransformer.require(randomProfessionCalls == 1, "Expected one villager random profession initialization, patched " + randomProfessionCalls);
        LabelNode legacy = new LabelNode();
        InsnList intercept = new InsnList();
        intercept.add((AbstractInsnNode)new VarInsnNode(25, 0));
        intercept.add((AbstractInsnNode)new VarInsnNode(25, 1));
        intercept.add((AbstractInsnNode)new MethodInsnNode(184, hooks, "useRecipe", "(" + villager + "Lnet/minecraft/village/MerchantRecipe;)Z", false));
        intercept.add((AbstractInsnNode)new JumpInsnNode(153, legacy));
        intercept.add((AbstractInsnNode)new InsnNode(177));
        intercept.add((AbstractInsnNode)legacy);
        intercept.add((AbstractInsnNode)new FrameNode(3, 0, null, 0, null));
        trade.instructions.insert(intercept);
        MethodNode populate = FFDHeightTransformer.findMethod(node, "populateBuyingList", "func_175554_cu", "()V");
        int cureCareerSelections = 0;
        for (AbstractInsnNode instruction : populate.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            AbstractInsnNode[] call = (AbstractInsnNode[])instruction;
            if (!"net/minecraftforge/fml/common/registry/VillagerRegistry$VillagerProfession".equals(call.owner) || !"getRandomCareer".equals(call.name) || !"(Ljava/util/Random;)I".equals(call.desc)) continue;
            populate.instructions.insertBefore((AbstractInsnNode)call, (AbstractInsnNode)new VarInsnNode(25, 0));
            call.setOpcode(184);
            call.owner = "xy177/farmersfuturedelight/common/registry/FFDVillagerConversion";
            call.name = "selectCureCareer";
            call.desc = "(Lnet/minecraftforge/fml/common/registry/VillagerRegistry$VillagerProfession;Ljava/util/Random;" + villager + ")I";
            ++cureCareerSelections;
        }
        FFDHeightTransformer.require(cureCareerSelections == 1, "Expected one villager career selection, patched " + cureCareerSelections);
        LabelNode oldPopulation = new LabelNode();
        InsnList modernPopulation = new InsnList();
        LabelNode curePopulation = new LabelNode();
        modernPopulation.add((AbstractInsnNode)new VarInsnNode(25, 0));
        modernPopulation.add((AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/common/registry/FFDVillagerConversion", "preserveCureOffers", "(" + villager + ")Z", false));
        modernPopulation.add((AbstractInsnNode)new JumpInsnNode(153, curePopulation));
        modernPopulation.add((AbstractInsnNode)new InsnNode(177));
        modernPopulation.add((AbstractInsnNode)curePopulation);
        modernPopulation.add((AbstractInsnNode)new FrameNode(3, 0, null, 0, null));
        modernPopulation.add((AbstractInsnNode)new VarInsnNode(25, 0));
        modernPopulation.add((AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/common/registry/FFDVillagerConversion", "useLegacyCureOffers", "(" + villager + ")Z", false));
        modernPopulation.add((AbstractInsnNode)new JumpInsnNode(154, oldPopulation));
        modernPopulation.add((AbstractInsnNode)new VarInsnNode(25, 0));
        modernPopulation.add((AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/common/registry/FFDModernVillagerTrades", "populate", "(" + villager + ")Z", false));
        modernPopulation.add((AbstractInsnNode)new JumpInsnNode(153, oldPopulation));
        modernPopulation.add((AbstractInsnNode)new InsnNode(177));
        modernPopulation.add((AbstractInsnNode)oldPopulation);
        modernPopulation.add((AbstractInsnNode)new FrameNode(3, 0, null, 0, null));
        populate.instructions.insert(modernPopulation);
        MethodNode offers = FFDHeightTransformer.findMethod(node, "getRecipes", "func_70934_b", "(Lnet/minecraft/entity/player/EntityPlayer;)" + recipes);
        for (AbstractInsnNode instruction : offers.instructions.toArray()) {
            if (instruction.getOpcode() != 176) continue;
            InsnList wrap = new InsnList();
            wrap.add((AbstractInsnNode)new VarInsnNode(25, 0));
            wrap.add((AbstractInsnNode)new InsnNode(95));
            wrap.add((AbstractInsnNode)new MethodInsnNode(184, hooks, "wrapOffers", "(" + villager + recipes + ")" + recipes, false));
            offers.instructions.insertBefore(instruction, wrap);
        }
        MethodNode customer = FFDHeightTransformer.findMethod(node, "setCustomer", "func_70932_a_", "(Lnet/minecraft/entity/player/EntityPlayer;)V");
        for (AbstractInsnNode instruction : customer.instructions.toArray()) {
            if (instruction.getOpcode() != 177) continue;
            InsnList callback = new InsnList();
            callback.add((AbstractInsnNode)new VarInsnNode(25, 0));
            callback.add((AbstractInsnNode)new MethodInsnNode(184, hooks, "onCustomerChanged", "(" + villager + ")V", false));
            customer.instructions.insertBefore(instruction, callback);
        }
        String[] names = new String[]{"readEntityFromNBT", "writeEntityToNBT"};
        String[] srg = new String[]{"func_70037_a", "func_70014_b"};
        String[] callbacks = new String[]{"readVillager", "writeVillager"};
        for (int index = 0; index < names.length; ++index) {
            MethodNode method = FFDHeightTransformer.findMethod(node, names[index], srg[index], "(" + compound + ")V");
            if (index == 0) {
                method.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, hooks, "prepareRead", "(" + compound + ")V", false)}));
            }
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if (instruction.getOpcode() != 177) continue;
                InsnList callback = new InsnList();
                callback.add((AbstractInsnNode)new VarInsnNode(25, 0));
                callback.add((AbstractInsnNode)new VarInsnNode(25, 1));
                callback.add((AbstractInsnNode)new MethodInsnNode(184, hooks, callbacks[index], "(" + villager + compound + ")V", false));
                method.instructions.insertBefore(instruction, callback);
            }
        }
        String[] foodMethods = new String[]{"hasEnoughFoodToBreed", "canAbondonItems", "wantsMoreFood"};
        String[] foodSrg = new String[]{"func_175553_cp", "func_175555_cq", "func_175557_cr"};
        String[] foodCallbacks = new String[]{"hasEnoughFood", "hasExcessFood", "wantsMoreFood"};
        for (int index = 0; index < foodMethods.length; ++index) {
            MethodNode method = FFDHeightTransformer.findMethod(node, foodMethods[index], foodSrg[index], "()Z");
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                if (instruction.getOpcode() != 172) continue;
                method.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/registry/FFDVillagerWork", foodCallbacks[index], "(Z" + villager + ")Z", false)}));
            }
        }
        MethodNode ambient = FFDHeightTransformer.findMethod(node, "getAmbientSound", "func_184639_G", "()Lnet/minecraft/util/SoundEvent;");
        for (AbstractInsnNode instruction : ambient.instructions.toArray()) {
            if (instruction.getOpcode() != 176) continue;
            ambient.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/registry/FFDVillagerWork", "ambientSound", "(Lnet/minecraft/util/SoundEvent;" + villager + ")Lnet/minecraft/util/SoundEvent;", false)}));
        }
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformEntityLiving(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "despawnEntity", "func_70623_bb", "()V");
        LabelNode natural = new LabelNode();
        method.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/raid/FFDRaidManager", "isParticipant", "(Lnet/minecraft/entity/EntityLivingBase;)Z", false), new JumpInsnNode(153, natural), new InsnNode(177), natural, new FrameNode(3, 0, null, 0, null)}));
        LOGGER.info("Patched raid participants against natural distance despawning");
        MethodNode setAttackTarget = FFDHeightTransformer.findMethod(node, "setAttackTarget", "func_70624_b", "(Lnet/minecraft/entity/EntityLivingBase;)V");
        FFDHeightTransformer.insertIllagerTargetGuard(setAttackTarget, "ignores", 177, new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1)});
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformAITarget(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode suitable = FFDHeightTransformer.findMethod(node, "isSuitableTarget", "func_179445_a", "(Lnet/minecraft/entity/EntityLiving;Lnet/minecraft/entity/EntityLivingBase;ZZ)Z");
        FFDHeightTransformer.insertIllagerTargetGuard(suitable, "ignores", 172, new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1)});
        MethodNode continuation = FFDHeightTransformer.findMethod(node, "shouldContinueExecuting", "func_75253_b", "()Z");
        String creature = "Lnet/minecraft/entity/EntityCreature;";
        String living = "Lnet/minecraft/entity/EntityLivingBase;";
        FFDHeightTransformer.insertIllagerTargetGuard(continuation, "ignoresCurrent", 172, new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, FFDHeightTransformer.findField(node, creature), creature), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, FFDHeightTransformer.findField(node, living), living)});
        return FFDHeightTransformer.write(node);
    }

    private static void insertIllagerTargetGuard(MethodNode method, String hook, int returnOpcode, AbstractInsnNode ... arguments) {
        LabelNode allowed = new LabelNode();
        InsnList guard = FFDHeightTransformer.list(arguments);
        guard.add((AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/common/entity/ai/FFDIllagerTargets", hook, "(Lnet/minecraft/entity/EntityLiving;Lnet/minecraft/entity/EntityLivingBase;)Z", false));
        guard.add((AbstractInsnNode)new JumpInsnNode(153, allowed));
        if (returnOpcode == 172) {
            guard.add((AbstractInsnNode)new InsnNode(3));
        }
        guard.add((AbstractInsnNode)new InsnNode(returnOpcode));
        guard.add((AbstractInsnNode)allowed);
        guard.add((AbstractInsnNode)new FrameNode(3, 0, null, 0, null));
        method.instructions.insert(guard);
    }

    private static byte[] transformEntityLivingBase(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "attemptTeleport", "func_184595_k", "(DDD)Z");
        int patched = FFDHeightTransformer.patchDynamicLowerBounds(method, 15, 8, 1);
        FFDHeightTransformer.require(patched == 1, "Expected one entity-teleport lower build-height bound, patched " + patched);
        FFDHeightTransformer.patchPowderSnowJump(node);
        FFDHeightTransformer.patchConduitPowerBreathing(node);
        FFDHeightTransformer.patchAirRecovery(node);
        FFDHeightTransformer.patchDolphinsGraceWaterDrag(node);
        FFDHeightTransformer.patchJumpClimbing(node);
        FFDHeightTransformer.patchWaterSinking(node);
        FFDHeightTransformer.patchSweetBerryHurtStatus(node);
        FFDNetherUpdateTransformer.knockBack(node);
        LOGGER.info("Patched entity teleport lower build-height bound, powder-snow jump, conduit breathing and dolphins-grace water drag");
        return FFDHeightTransformer.write(node);
    }

    private static void patchWaterSinking(ClassNode node) {
        MethodNode jump = FFDHeightTransformer.findMethod(node, "handleJumpWater", "func_70629_bd", "()V");
        int impulses = 0;
        for (AbstractInsnNode instruction : jump.instructions.toArray()) {
            if (!(instruction instanceof LdcInsnNode) || !Double.valueOf(0.04f).equals(((LdcInsnNode)instruction).cst)) continue;
            jump.instructions.insert(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "waterJumpImpulse", "(DLnet/minecraft/entity/EntityLivingBase;)D", false)}));
            ++impulses;
        }
        FFDHeightTransformer.require(impulses == 1, "Expected one water jump impulse, patched " + impulses);
        MethodNode travel = FFDHeightTransformer.findMethod(node, "travel", "func_191986_a", "(FFF)V");
        LdcInsnNode waterGravity = null;
        for (AbstractInsnNode instruction : travel.instructions.toArray()) {
            if (!(instruction instanceof LdcInsnNode) || !Double.valueOf(0.02).equals(((LdcInsnNode)instruction).cst)) continue;
            waterGravity = (LdcInsnNode)instruction;
        }
        FFDHeightTransformer.require(waterGravity != null, "Missing water gravity");
        travel.instructions.insert((AbstractInsnNode)waterGravity, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "waterSinkingGravity", "(DLnet/minecraft/entity/EntityLivingBase;)D", false)}));
    }

    private static byte[] transformItemBuoyancy(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode update = FFDHeightTransformer.findMethod(node, "onUpdate", "func_70071_h_", "()V");
        FFDHeightTransformer.transformNetheriteItemFireProtection(node, update);
        for (AbstractInsnNode instruction : update.instructions.toArray()) {
            MethodInsnNode call;
            if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 184 || !"com/creativemd/itemphysic/physics/ServerPhysic".equals(call.owner) || !"updatePre".equals(call.name) || !"(Lnet/minecraft/entity/item/EntityItem;)Z".equals(call.desc)) continue;
            LOGGER.info("Preserved ItemPhysic item physics without adding duplicate water buoyancy");
            return FFDHeightTransformer.writeWithFrames(node);
        }
        FFDHeightTransformer.transformNetheriteItemLavaBounce(update);
        int patched = 0;
        for (AbstractInsnNode instruction : update.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"hasNoGravity".equals(call.name) && !"func_189652_ae".equals(call.name) || !"()Z".equals(call.desc)) continue;
            update.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "itemWaterBuoyancy", "(ZLnet/minecraft/entity/item/EntityItem;)Z", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one item gravity check, patched " + patched);
        return FFDHeightTransformer.writeWithFrames(node);
    }

    private static void transformNetheriteItemFireProtection(ClassNode node, MethodNode update) {
        update.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "updateNetheriteItemFireImmunity", "(Lnet/minecraft/entity/item/EntityItem;)V", false)}));
        boolean deobfuscated = "onUpdate".equals(update.name);
        String changedName = deobfuscated ? "notifyDataManagerChange" : "func_184206_a";
        String changedDescriptor = "(Lnet/minecraft/network/datasync/DataParameter;)V";
        MethodNode changed = null;
        for (MethodNode method : node.methods) {
            if (!changedName.equals(method.name) || !changedDescriptor.equals(method.desc)) continue;
            changed = method;
            break;
        }
        if (changed == null) {
            changed = new MethodNode(1, changedName, changedDescriptor, null, null);
            changed.instructions.add(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(183, node.superName, changedName, changedDescriptor, false), new InsnNode(177)}));
            node.methods.add(changed);
        }
        for (AbstractInsnNode instruction : changed.instructions.toArray()) {
            if (instruction.getOpcode() != 177) continue;
            changed.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "updateNetheriteItemFireImmunity", "(Lnet/minecraft/entity/item/EntityItem;)V", false)}));
        }
        MethodNode attack = FFDHeightTransformer.findMethod(node, "attackEntityFrom", "func_70097_a", "(Lnet/minecraft/util/DamageSource;F)Z");
        LabelNode notNetheriteFireDamage = new LabelNode();
        attack.instructions.insertBefore(attack.instructions.getFirst(), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(184, GAMEPLAY_HOOKS, "cancelNetheriteItemFireDamage", "(Lnet/minecraft/entity/item/EntityItem;Lnet/minecraft/util/DamageSource;)Z", false), new JumpInsnNode(153, notNetheriteFireDamage), new InsnNode(3), new InsnNode(172), notNetheriteFireDamage}));
    }

    private static void transformNetheriteItemLavaBounce(MethodNode update) {
        int lavaChecksPatched = 0;
        boolean foundLavaMaterial = false;
        for (AbstractInsnNode instruction : update.instructions.toArray()) {
            if (instruction instanceof FieldInsnNode) {
                FieldInsnNode field = (FieldInsnNode)instruction;
                if (field.getOpcode() != 178 || !"net/minecraft/block/material/Material".equals(field.owner) || !"LAVA".equals(field.name) && !"field_151587_i".equals(field.name) || !"Lnet/minecraft/block/material/Material;".equals(field.desc)) continue;
                foundLavaMaterial = true;
                continue;
            }
            if (foundLavaMaterial && instruction instanceof JumpInsnNode) {
                JumpInsnNode jump = (JumpInsnNode)instruction;
                if (jump.getOpcode() != 166) continue;
                update.instructions.insert((AbstractInsnNode)jump, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "isNetheriteItemEntity", "(Lnet/minecraft/entity/item/EntityItem;)Z", false), new JumpInsnNode(154, jump.label)}));
                ++lavaChecksPatched;
                break;
            }
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            boolean fluidloggedWorldCall = call.getOpcode() == 182 && "net/minecraft/world/World".equals(call.owner) && ("isMaterialInBB".equals(call.name) || "func_72875_a".equals(call.name)) && "(Lnet/minecraft/util/math/AxisAlignedBB;Lnet/minecraft/block/material/Material;)Z".equals(call.desc);
            boolean fluidloggedRedirectCall = call.getOpcode() == 184 && "git/jbredwards/fluidlogged_api/mod/asm/transformers/TransformerMethodRedirects$Hooks".equals(call.owner) && "isMaterialInBB".equals(call.name) && "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/AxisAlignedBB;Lnet/minecraft/block/material/Material;Ljava/lang/Object;)Z".equals(call.desc);
            AbstractInsnNode next = instruction.getNext();
            if (!fluidloggedWorldCall && !fluidloggedRedirectCall || !(next instanceof JumpInsnNode) || next.getOpcode() != 153) continue;
            JumpInsnNode jump = (JumpInsnNode)next;
            update.instructions.insert((AbstractInsnNode)jump, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "isNetheriteItemEntity", "(Lnet/minecraft/entity/item/EntityItem;)Z", false), new JumpInsnNode(154, jump.label)}));
            ++lavaChecksPatched;
            LOGGER.info("Preserved Fluidlogged API item lava movement hook");
            break;
        }
        FFDHeightTransformer.require(lavaChecksPatched == 1, "Expected one item lava movement check, patched " + lavaChecksPatched);
    }

    private static byte[] transformUncarvedPumpkin(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        int patched = 0;
        for (MethodNode method : node.methods) {
            boolean stem = "getActualState".equals(method.name) || "func_176221_a".equals(method.name) || "updateTick".equals(method.name) || "func_180650_b".equals(method.name);
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                FieldInsnNode field;
                if (stem && instruction instanceof FieldInsnNode && (field = (FieldInsnNode)instruction).getOpcode() == 180 && node.name.equals(field.owner) && "Lnet/minecraft/block/Block;".equals(field.desc)) {
                    method.instructions.insert((AbstractInsnNode)field, (AbstractInsnNode)new MethodInsnNode(184, GAMEPLAY_HOOKS, "pumpkinStemFruit", "(Lnet/minecraft/block/Block;)Lnet/minecraft/block/Block;", false));
                    ++patched;
                }
                if (!node.name.endsWith("/WorldGenPumpkin") || !(instruction instanceof MethodInsnNode)) continue;
                MethodInsnNode call = (MethodInsnNode)instruction;
                if (!"setBlockState".equals(call.name) && !"func_180501_a".equals(call.name) || !"(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;I)Z".equals(call.desc)) continue;
                method.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, GAMEPLAY_HOOKS, "generateUncarvedPumpkin", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;I)Z", false));
                ++patched;
            }
        }
        FFDHeightTransformer.require(patched == (node.name.endsWith("/BlockStem") ? 3 : 1), "Unexpected pumpkin growth patch count " + patched);
        return FFDHeightTransformer.write(node);
    }

    private static void patchSweetBerryHurtStatus(ClassNode node) {
        MethodNode attack = FFDHeightTransformer.findMethod(node, "attackEntityFrom", "func_70097_a", "(Lnet/minecraft/util/DamageSource;F)Z");
        int packets = 0;
        for (AbstractInsnNode instruction : attack.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"setEntityState".equals(call.name) && !"func_72960_a".equals(call.name) || !"(Lnet/minecraft/entity/Entity;B)V".equals(call.desc)) continue;
            attack.instructions.insertBefore((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(184, GAMEPLAY_HOOKS, "sweetBerryHurtStatus", "(BLnet/minecraft/entity/EntityLivingBase;Lnet/minecraft/util/DamageSource;)B", false)}));
            ++packets;
        }
        FFDHeightTransformer.require(packets == 3, "Expected three living hurt-status packets, patched " + packets);
        MethodNode status = FFDHeightTransformer.findMethodOptional(node, "handleStatusUpdate", "func_70103_a", "(B)V");
        if (status == null) {
            return;
        }
        int branches = 0;
        int sounds = 0;
        for (AbstractInsnNode instruction : status.instructions.toArray()) {
            AbstractInsnNode previous;
            if (instruction.getOpcode() == 5 && (previous = FFDHeightTransformer.previousReal(instruction)) instanceof VarInsnNode && previous.getOpcode() == 21 && ((VarInsnNode)previous).var == 1) {
                status.instructions.insert(previous, (AbstractInsnNode)new MethodInsnNode(184, GAMEPLAY_HOOKS, "normalizeSweetBerryHurtStatus", "(B)B", false));
                ++branches;
            }
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"getHurtSound".equals(call.name) && !"func_184601_bQ".equals(call.name) || !"(Lnet/minecraft/util/DamageSource;)Lnet/minecraft/util/SoundEvent;".equals(call.desc)) continue;
            status.instructions.insertBefore((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(21, 1), new MethodInsnNode(184, GAMEPLAY_HOOKS, "sweetBerryHurtSource", "(Lnet/minecraft/util/DamageSource;B)Lnet/minecraft/util/DamageSource;", false)}));
            ++sounds;
        }
        FFDHeightTransformer.require(branches == 1 && sounds == 1, "Expected one berry hurt-status branch and sound, patched " + branches + "/" + sounds);
    }

    private static void patchJumpClimbing(ClassNode node) {
        AbstractInsnNode instruction;
        MethodNode method = FFDHeightTransformer.findMethod(node, "travel", "func_191986_a", "(FFF)V");
        String jumpingField = null;
        for (FieldNode field : node.fields) {
            if (!"Z".equals(field.desc) || !"isJumping".equals(field.name) && !"field_70703_bu".equals(field.name)) continue;
            jumpingField = field.name;
            break;
        }
        FFDHeightTransformer.require(jumpingField != null, "Missing EntityLivingBase jumping field");
        method.instructions.insertBefore(method.instructions.getFirst(), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(23, 2), new MethodInsnNode(184, GAMEPLAY_HOOKS, "waterSinkingVertical", "(Lnet/minecraft/entity/EntityLivingBase;F)F", false), new VarInsnNode(56, 2)}));
        int patched = 0;
        for (instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            FieldInsnNode collision;
            if (!(instruction instanceof FieldInsnNode) || (collision = (FieldInsnNode)instruction).getOpcode() != 180 || !"Z".equals(collision.desc) || !"collidedHorizontally".equals(collision.name) && !"field_70123_F".equals(collision.name)) continue;
            AbstractInsnNode branch = FFDHeightTransformer.nextReal((AbstractInsnNode)collision);
            boolean alreadyJumping = false;
            if (branch instanceof JumpInsnNode && branch.getOpcode() == 154) {
                AbstractInsnNode load = FFDHeightTransformer.nextReal(branch);
                AbstractInsnNode jumping = FFDHeightTransformer.nextReal(load);
                AbstractInsnNode jumpBranch = FFDHeightTransformer.nextReal(jumping);
                if (!(load instanceof VarInsnNode) || load.getOpcode() != 25 || ((VarInsnNode)load).var != 0 || !(jumping instanceof FieldInsnNode) || jumping.getOpcode() != 180 || !node.name.equals(((FieldInsnNode)jumping).owner) || !jumpingField.equals(((FieldInsnNode)jumping).name) || !"Z".equals(((FieldInsnNode)jumping).desc) || !(jumpBranch instanceof JumpInsnNode) || jumpBranch.getOpcode() != 153 || FFDHeightTransformer.nextReal((AbstractInsnNode)((JumpInsnNode)branch).label) != FFDHeightTransformer.nextReal(jumpBranch)) continue;
                branch = jumpBranch;
                alreadyJumping = true;
            }
            if (!(branch instanceof JumpInsnNode) || branch.getOpcode() != 153) continue;
            boolean followedByClimbable = false;
            int lookahead = 0;
            for (AbstractInsnNode i = branch.getNext(); i != null && lookahead++ < 8; i = i.getNext()) {
                if (i instanceof MethodInsnNode && i.getOpcode() == 182 && ("isOnLadder".equals(((MethodInsnNode)i).name) || "func_70617_f_".equals(((MethodInsnNode)i).name)) && "()Z".equals(((MethodInsnNode)i).desc)) {
                    AbstractInsnNode ladderBranch = FFDHeightTransformer.nextReal(i);
                    followedByClimbable = !alreadyJumping || ladderBranch instanceof JumpInsnNode && ladderBranch.getOpcode() == 153 && ((JumpInsnNode)ladderBranch).label == ((JumpInsnNode)branch).label;
                    break;
                }
                if (i instanceof JumpInsnNode || i.getOpcode() == 172) break;
            }
            if (!followedByClimbable) continue;
            if (!alreadyJumping && !FFDCoreCompat.isFutureMcCorePresent()) {
                method.instructions.insert((AbstractInsnNode)collision, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, jumpingField, "Z"), new InsnNode(128)}));
            }
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one ladder jump condition, patched " + patched);
        for (instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"isSneaking".equals(call.name) && !"func_70093_af".equals(call.name) || !"()Z".equals(call.desc)) continue;
            method.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "holdClimbingPosition", "(ZLnet/minecraft/entity/EntityLivingBase;)Z", false)}));
        }
    }

    private static void patchConduitPowerBreathing(ClassNode node) {
        MethodNode method = FFDHeightTransformer.findMethod(node, "onEntityUpdate", "func_70030_z", "()V");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            AbstractInsnNode previous;
            MethodInsnNode call;
            if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 182 || !"isPotionActive".equals(call.name) && !"func_70644_a".equals(call.name) || !"(Lnet/minecraft/potion/Potion;)Z".equals(call.desc) || !((previous = FFDHeightTransformer.previousReal(instruction)) instanceof FieldInsnNode) || previous.getOpcode() != 178) continue;
            FieldInsnNode field = (FieldInsnNode)previous;
            if (!"WATER_BREATHING".equals(field.name) && !"field_76427_o".equals(field.name)) continue;
            call.setOpcode(184);
            call.owner = GAMEPLAY_HOOKS;
            call.name = "hasWaterBreathingOrConduit";
            call.desc = "(Lnet/minecraft/entity/EntityLivingBase;Lnet/minecraft/potion/Potion;)Z";
            call.itf = false;
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one conduit breathing branch, patched " + patched);
    }

    private static void patchAirRecovery(ClassNode node) {
        MethodNode method = FFDHeightTransformer.findMethod(node, "onEntityUpdate", "func_70030_z", "()V");
        int submerged = 0;
        int recovery = 0;
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (instruction instanceof MethodInsnNode) {
                AbstractInsnNode previous;
                MethodInsnNode call = (MethodInsnNode)instruction;
                if (("isInsideOfMaterial".equals(call.name) || "func_70055_a".equals(call.name)) && "(Lnet/minecraft/block/material/Material;)Z".equals(call.desc) && (previous = FFDHeightTransformer.previousReal((AbstractInsnNode)call)) instanceof FieldInsnNode && ("WATER".equals(((FieldInsnNode)previous).name) || "field_151586_h".equals(((FieldInsnNode)previous).name))) {
                    method.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "updateBreathingInWater", "(ZLnet/minecraft/entity/EntityLivingBase;)Z", false)}));
                    ++submerged;
                }
            }
            if (!(instruction instanceof IntInsnNode) || ((IntInsnNode)instruction).operand != 300) continue;
            method.instructions.insert(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "recoverAirSupply", "(ILnet/minecraft/entity/EntityLivingBase;)I", false)}));
            ++recovery;
        }
        FFDHeightTransformer.require(submerged == 1 && recovery == 1, "Expected one submerged check and air recovery, patched " + submerged + "/" + recovery);
        LOGGER.info("Patched bubble-column breathing and player air recovery");
    }

    private static void patchDolphinsGraceWaterDrag(ClassNode node) {
        MethodNode method = FFDHeightTransformer.findMethod(node, "travel", "func_191986_a", "(FFF)V");
        int dragLocal = -1;
        AbstractInsnNode waterMoveRelative = null;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (call.getOpcode() == 182 && node.name.equals(call.owner) && ("getWaterSlowDown".equals(call.name) || "func_189749_co".equals(call.name)) && "()F".equals(call.desc)) {
                AbstractInsnNode store = FFDHeightTransformer.nextReal((AbstractInsnNode)call);
                FFDHeightTransformer.require(store instanceof VarInsnNode && store.getOpcode() == 56, "Missing water drag local");
                dragLocal = ((VarInsnNode)store).var;
                continue;
            }
            if (dragLocal < 0 || call.getOpcode() != 182 || !node.name.equals(call.owner) || !"moveRelative".equals(call.name) && !"func_191958_b".equals(call.name) || !"(FFFF)V".equals(call.desc)) continue;
            waterMoveRelative = call;
            break;
        }
        FFDHeightTransformer.require(dragLocal >= 0 && waterMoveRelative != null, "Missing water movement drag branch");
        AbstractInsnNode receiver = waterMoveRelative;
        for (int i = 0; i < 5; ++i) {
            receiver = FFDHeightTransformer.previousReal(receiver);
        }
        FFDHeightTransformer.require(receiver instanceof VarInsnNode && receiver.getOpcode() == 25 && ((VarInsnNode)receiver).var == 0, "Unexpected water moveRelative receiver");
        method.instructions.insertBefore(receiver, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(23, dragLocal), new MethodInsnNode(184, GAMEPLAY_HOOKS, "dolphinsGraceWaterDrag", "(Lnet/minecraft/entity/EntityLivingBase;F)F", false), new VarInsnNode(56, dragLocal)}));
    }

    private static byte[] transformEntityPlayer(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.transformPlayerSleep(node);
        MethodNode canEat = FFDHeightTransformer.findMethod(node, "canEat", "func_71043_e", "(Z)Z");
        int foodReturns = 0;
        for (AbstractInsnNode instruction : canEat.instructions.toArray()) {
            if (instruction.getOpcode() != 172) continue;
            canEat.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "canEatFood", "(ZLnet/minecraft/entity/player/EntityPlayer;)Z", false)}));
            ++foodReturns;
        }
        FFDHeightTransformer.require(foodReturns > 0, "Missing player food eligibility return");
        MethodNode updateSize = FFDHeightTransformer.findMethod(node, "updateSize", "func_184808_cD", "()V");
        int crouchHeightsPatched = 0;
        for (AbstractInsnNode instruction : updateSize.instructions.toArray()) {
            if (!(instruction instanceof LdcInsnNode) || !Float.valueOf(1.65f).equals(((LdcInsnNode)instruction).cst)) continue;
            updateSize.instructions.insert(instruction, (AbstractInsnNode)new MethodInsnNode(184, GAMEPLAY_HOOKS, "crouchingHeight", "(F)F", false));
            ++crouchHeightsPatched;
        }
        FFDHeightTransformer.require(crouchHeightsPatched == 1, "Expected one player crouching height, patched " + crouchHeightsPatched);
        int crouchPoseCallsPatched = 0;
        for (AbstractInsnNode abstractInsnNode : updateSize.instructions.toArray()) {
            MethodInsnNode call;
            if (!(abstractInsnNode instanceof MethodInsnNode) || (call = (MethodInsnNode)abstractInsnNode).getOpcode() != 182 || !node.name.equals(call.owner) || !"isSneaking".equals(call.name) && !"func_70093_af".equals(call.name) || !"()Z".equals(call.desc)) continue;
            updateSize.instructions.insert((AbstractInsnNode)call, (AbstractInsnNode)new VarInsnNode(25, 0));
            updateSize.instructions.insert(call.getNext(), (AbstractInsnNode)new MethodInsnNode(184, GAMEPLAY_HOOKS, "shouldUseCrouchingPose", "(ZLnet/minecraft/entity/player/EntityPlayer;)Z", false));
            ++crouchPoseCallsPatched;
        }
        FFDHeightTransformer.require(crouchPoseCallsPatched == 1, "Expected one player crouching-pose check, patched " + crouchPoseCallsPatched);
        updateSize.instructions.insertBefore(updateSize.instructions.getFirst(), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "updateSwimmingState", "(Lnet/minecraft/entity/player/EntityPlayer;)V", false)}));
        int sizePatched = 0;
        for (AbstractInsnNode instruction = updateSize.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            MethodInsnNode call;
            if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 182 || !node.name.equals(call.owner) || !"isElytraFlying".equals(call.name) && !"func_184613_cA".equals(call.name) || !"()Z".equals(call.desc)) continue;
            updateSize.instructions.insert(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "useSwimmingSize", "(Lnet/minecraft/entity/player/EntityPlayer;)Z", false), new InsnNode(128)}));
            ++sizePatched;
        }
        FFDHeightTransformer.require(sizePatched == 1, "Expected one player swimming-size branch, patched " + sizePatched);
        MethodNode eyeHeight = FFDHeightTransformer.findMethod(node, "getEyeHeight", "func_70047_e", "()F");
        int eyeHeightPatched = 0;
        for (AbstractInsnNode abstractInsnNode : eyeHeight.instructions.toArray()) {
            if (abstractInsnNode.getOpcode() != 174) continue;
            eyeHeight.instructions.insertBefore(abstractInsnNode, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "playerEyeHeight", "(FLnet/minecraft/entity/player/EntityPlayer;)F", false)}));
            ++eyeHeightPatched;
        }
        FFDHeightTransformer.require(eyeHeightPatched > 0, "Missing player eye-height return");
        MethodNode methodNode = FFDHeightTransformer.findMethod(node, "travel", "func_191986_a", "(FFF)V");
        LabelNode vanillaTravel = new LabelNode();
        methodNode.instructions.insertBefore(methodNode.instructions.getFirst(), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(23, 1), new VarInsnNode(23, 2), new VarInsnNode(23, 3), new MethodInsnNode(184, GAMEPLAY_HOOKS, "handleSwimmingTravel", "(Lnet/minecraft/entity/player/EntityPlayer;FFF)Z", false), new JumpInsnNode(153, vanillaTravel), new InsnNode(177), vanillaTravel, new FrameNode(3, 0, null, 0, null)}));
        MethodNode hurtSound = FFDHeightTransformer.findMethod(node, "getHurtSound", "func_184601_bQ", "(Lnet/minecraft/util/DamageSource;)Lnet/minecraft/util/SoundEvent;");
        for (AbstractInsnNode instruction : hurtSound.instructions.toArray()) {
            if (instruction.getOpcode() != 176) continue;
            hurtSound.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, GAMEPLAY_HOOKS, "playerHurtSound", "(Lnet/minecraft/util/SoundEvent;Lnet/minecraft/util/DamageSource;)Lnet/minecraft/util/SoundEvent;", false)}));
        }
        MethodNode methodNode2 = FFDHeightTransformer.findMethod(node, "getSwimSound", "func_184184_Z", "()Lnet/minecraft/util/SoundEvent;");
        for (AbstractInsnNode instruction : methodNode2.instructions.toArray()) {
            if (instruction.getOpcode() != 176) continue;
            methodNode2.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new MethodInsnNode(184, GAMEPLAY_HOOKS, "playerSwimSound", "(Lnet/minecraft/util/SoundEvent;)Lnet/minecraft/util/SoundEvent;", false)}));
        }
        MethodNode splashSound = FFDHeightTransformer.findMethod(node, "getSplashSound", "func_184181_aa", "()Lnet/minecraft/util/SoundEvent;");
        for (AbstractInsnNode instruction : splashSound.instructions.toArray()) {
            if (instruction.getOpcode() != 176) continue;
            splashSound.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "playerSplashSound", "(Lnet/minecraft/util/SoundEvent;Lnet/minecraft/entity/player/EntityPlayer;)Lnet/minecraft/util/SoundEvent;", false)}));
        }
        LOGGER.info("Patched player swimming state, size, travel and water sounds");
        return FFDHeightTransformer.write(node);
    }

    private static void transformPlayerSleep(ClassNode node) {
        MethodNode sleep = FFDHeightTransformer.findMethod(node, "trySleep", "func_180469_a", "(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/entity/player/EntityPlayer$SleepResult;");
        String hooks = "xy177/farmersfuturedelight/core/FFDBedHooks";
        int events = 0;
        int ranges = 0;
        int bounds = 0;
        int monsters = 0;
        int results = 0;
        for (AbstractInsnNode instruction : sleep.instructions.toArray()) {
            if (instruction.getOpcode() == 176) {
                sleep.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/FFDPhantomSpawner", "onSleepResult", "(Lnet/minecraft/entity/player/EntityPlayer$SleepResult;Lnet/minecraft/entity/player/EntityPlayer;)Lnet/minecraft/entity/player/EntityPlayer$SleepResult;", false)}));
                ++results;
                continue;
            }
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if ("net/minecraftforge/event/ForgeEventFactory".equals(call.owner) && "onPlayerSleepInBed".equals(call.name)) {
                sleep.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(184, hooks, "prepareSleep", "(Lnet/minecraft/entity/player/EntityPlayer$SleepResult;Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/entity/player/EntityPlayer$SleepResult;", false)}));
                ++events;
                continue;
            }
            if (node.name.equals(call.owner) && "(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing;)Z".equals(call.desc)) {
                sleep.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(184, hooks, "bedInRange", "(ZLnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/util/math/BlockPos;)Z", false)}));
                ++ranges;
                continue;
            }
            if ("net/minecraft/util/math/AxisAlignedBB".equals(call.owner) && "<init>".equals(call.name) && "(DDDDDD)V".equals(call.desc)) {
                sleep.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(184, hooks, "monsterBounds", "(Lnet/minecraft/util/math/AxisAlignedBB;Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/AxisAlignedBB;", false)}));
                ++bounds;
                continue;
            }
            if (!"java/util/List".equals(call.owner) || !"isEmpty".equals(call.name) || !"()Z".equals(call.desc)) continue;
            sleep.instructions.insertBefore((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1)}));
            sleep.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, hooks, "noMonsters", "(Ljava/util/List;Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/util/math/BlockPos;)Z", false));
            ++monsters;
        }
        FFDHeightTransformer.require(events == 1 && ranges == 1 && bounds == 1 && monsters == 1 && results > 0, "Unexpected player bed hooks " + events + "/" + ranges + "/" + bounds + "/" + monsters + "/" + results);
    }

    private static byte[] transformNoteBlock(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        String hooks = "xy177/farmersfuturedelight/core/FFDNoteBlockHooks";
        MethodNode received = FFDHeightTransformer.findMethod(node, "eventReceived", "func_189539_a", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;II)Z");
        LabelNode normal = new LabelNode();
        received.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(25, 3), new VarInsnNode(21, 4), new VarInsnNode(21, 5), new MethodInsnNode(184, hooks, "playHead", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;II)I", false), new InsnNode(89), new JumpInsnNode(155, normal), new InsnNode(172), normal, new FrameNode(4, 0, null, 1, new Object[]{Opcodes.INTEGER}), new InsnNode(87)}));
        MethodNode activate = FFDHeightTransformer.findMethod(node, "onBlockActivated", "func_180639_a", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/util/EnumHand;Lnet/minecraft/util/EnumFacing;FFF)Z");
        LabelNode tune = new LabelNode();
        activate.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 4), new VarInsnNode(25, 5), new VarInsnNode(25, 6), new MethodInsnNode(184, hooks, "placeHead", "(Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/util/EnumHand;Lnet/minecraft/util/EnumFacing;)Z", false), new JumpInsnNode(153, tune), new InsnNode(3), new InsnNode(172), tune, new FrameNode(3, 0, null, 0, null)}));
        int patched = 0;
        for (AbstractInsnNode instruction : received.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!node.name.equals(call.owner) || !"(I)Lnet/minecraft/util/SoundEvent;".equals(call.desc)) continue;
            received.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 2), new VarInsnNode(25, 3), new VarInsnNode(21, 4), new MethodInsnNode(184, hooks, "instrument", "(Lnet/minecraft/util/SoundEvent;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;I)Lnet/minecraft/util/SoundEvent;", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Unexpected note block instrument calls " + patched);
        LOGGER.info("Patched six modern note block instruments preserving Forge play events");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformNoteTile(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode trigger = FFDHeightTransformer.findMethod(node, "triggerNote", "func_175108_a", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)V");
        for (AbstractInsnNode instruction : trigger.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/block/state/IBlockState".equals(call.owner) || !"()Lnet/minecraft/block/material/Material;".equals(call.desc)) continue;
            trigger.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/core/FFDNoteBlockHooks", "topMaterial", "(Lnet/minecraft/block/state/IBlockState;)Lnet/minecraft/block/material/Material;", false));
            return FFDHeightTransformer.write(node);
        }
        return basicClass;
    }

    private static byte[] transformFireworkRocket(byte[] basicClass) {
        ClassNode node = new ClassNode(327680);
        new ClassReader(basicClass).accept((ClassVisitor)node, 8);
        MethodNode clinit = FFDHeightTransformer.findMethod(node, "<clinit>", "<clinit>", "()V");
        FFDHeightTransformer.insertBeforeReturns(clinit, FFDHeightTransformer.list(new AbstractInsnNode[]{new MethodInsnNode(184, FIREWORK_HOOKS, "initialize", "()V", false)}));
        MethodNode init = FFDHeightTransformer.findMethod(node, "entityInit", "func_70088_a", "()V");
        FFDHeightTransformer.insertBeforeReturns(init, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, FIREWORK_HOOKS, "register", "(Lnet/minecraft/entity/item/EntityFireworkRocket;)V", false)}));
        MethodNode itemInit = FFDHeightTransformer.findMethod(node, "<init>", "<init>", "(Lnet/minecraft/world/World;DDDLnet/minecraft/item/ItemStack;)V");
        FFDHeightTransformer.insertBeforeReturns(itemInit, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 8), new MethodInsnNode(184, GAMEPLAY_HOOKS, "captureProjectileCanDestroy", "(Lnet/minecraft/entity/Entity;Lnet/minecraft/item/ItemStack;)V", false)}));
        MethodNode shooterInit = FFDHeightTransformer.findMethod(node, "<init>", "<init>", "(Lnet/minecraft/world/World;Lnet/minecraft/item/ItemStack;Lnet/minecraft/entity/EntityLivingBase;)V");
        FFDHeightTransformer.insertBeforeReturns(shooterInit, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 3), new MethodInsnNode(184, FIREWORK_HOOKS, "setShooter", "(Lnet/minecraft/entity/item/EntityFireworkRocket;Lnet/minecraft/entity/EntityLivingBase;)V", false)}));
        String[] mcpNames = new String[]{"writeEntityToNBT", "readEntityFromNBT"};
        String[] srgNames = new String[]{"func_70014_b", "func_70037_a"};
        for (int index = 0; index < mcpNames.length; ++index) {
            MethodNode data = FFDHeightTransformer.findMethod(node, mcpNames[index], srgNames[index], "(Lnet/minecraft/nbt/NBTTagCompound;)V");
            for (AbstractInsnNode instruction : data.instructions.toArray()) {
                if (!(instruction instanceof FrameNode)) continue;
                FrameNode frame = (FrameNode)instruction;
                ArrayList arrayList = frame.local = frame.local == null ? new ArrayList() : new ArrayList(frame.local);
                while (frame.local.size() < 2) {
                    frame.local.add(Opcodes.TOP);
                }
                frame.local.set(0, node.name);
                frame.local.set(1, "net/minecraft/nbt/NBTTagCompound");
            }
            FFDHeightTransformer.insertBeforeReturns(data, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(184, FIREWORK_HOOKS, index == 0 ? "write" : "read", "(Lnet/minecraft/entity/item/EntityFireworkRocket;Lnet/minecraft/nbt/NBTTagCompound;)V", false)}));
        }
        MethodNode update = FFDHeightTransformer.findMethod(node, "onUpdate", "func_70071_h_", "()V");
        int movement = 0;
        for (AbstractInsnNode instruction : update.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"move".equals(call.name) && !"func_70091_d".equals(call.name) || !"(Lnet/minecraft/entity/MoverType;DDD)V".equals(call.desc)) continue;
            update.instructions.insertBefore((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, FIREWORK_HOOKS, "onFlightMove", "(Lnet/minecraft/entity/item/EntityFireworkRocket;)V", false)}));
            ++movement;
        }
        FFDHeightTransformer.require(movement == 1, "Expected one firework flight movement, patched " + movement);
        MethodInsnNode attachedPositionCall = null;
        for (AbstractInsnNode instruction : update.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/entity/Entity".equals(call.owner) && !node.name.equals(call.owner) || !"setPosition".equals(call.name) && !"func_70107_b".equals(call.name) && !"a".equals(call.name) || !"(DDD)V".equals(call.desc)) continue;
            FFDHeightTransformer.require(attachedPositionCall == null, "Multiple attached firework position updates");
            attachedPositionCall = call;
        }
        FFDHeightTransformer.require(attachedPositionCall != null, "Missing attached firework position update");
        int attachedVelocity = 0;
        for (AbstractInsnNode instruction = attachedPositionCall.getNext(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof FieldInsnNode)) continue;
            FieldInsnNode field = (FieldInsnNode)instruction;
            if (instruction.getOpcode() != 181 || !"D".equals(field.desc) || !"net/minecraft/entity/Entity".equals(field.owner) && !node.name.equals(field.owner) || !"motionZ".equals(field.name) && !"field_70179_y".equals(field.name) && !"c".equals(field.name)) continue;
            update.instructions.insert((AbstractInsnNode)field, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, FIREWORK_HOOKS, "onAttachedFlight", "(Lnet/minecraft/entity/item/EntityFireworkRocket;)V", false)}));
            ++attachedVelocity;
            break;
        }
        FFDHeightTransformer.require(attachedVelocity == 1, "Expected attached firework velocity update, patched " + attachedVelocity);
        int ageRead = 0;
        for (AbstractInsnNode instruction : update.instructions.toArray()) {
            if (!(instruction instanceof FieldInsnNode)) continue;
            FieldInsnNode field = (FieldInsnNode)instruction;
            if (instruction.getOpcode() != 180 || !"I".equals(field.desc) || !node.name.equals(field.owner) || !"fireworkAge".equals(field.name) && !"field_92056_a".equals(field.name) && !"c".equals(field.name)) continue;
            LabelNode continueUpdate = new LabelNode();
            update.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, FIREWORK_HOOKS, "finishFlightMove", "(Lnet/minecraft/entity/item/EntityFireworkRocket;)Z", false), new JumpInsnNode(153, continueUpdate), new InsnNode(177), continueUpdate, new FrameNode(3, 0, null, 0, null)}));
            ++ageRead;
            break;
        }
        FFDHeightTransformer.require(ageRead == 1, "Expected firework age read after movement, patched " + ageRead);
        int horizontal = 0;
        int vertical = 0;
        for (AbstractInsnNode instruction : update.instructions.toArray()) {
            String hook;
            if (!(instruction instanceof LdcInsnNode)) continue;
            Object constant = ((LdcInsnNode)instruction).cst;
            if (Double.valueOf(1.15).equals(constant)) {
                hook = "horizontalAcceleration";
                ++horizontal;
            } else {
                if (!Double.valueOf(0.04).equals(constant)) continue;
                hook = "verticalAcceleration";
                ++vertical;
            }
            update.instructions.insert(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, FIREWORK_HOOKS, hook, "(DLnet/minecraft/entity/item/EntityFireworkRocket;)D", false)}));
        }
        FFDHeightTransformer.require(horizontal == 2 && vertical == 1, "Unexpected firework acceleration constants " + horizontal + "/" + vertical);
        LOGGER.info("Patched directional firework motion, collision, synchronization and persistence");
        return FFDHeightTransformer.writeWithFrames(node);
    }

    private static byte[] transformSpongePlacement(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode added = FFDHeightTransformer.findMethod(node, "onBlockAdded", "func_176213_c", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;)V");
        LabelNode absorb = new LabelNode();
        added.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(25, 3), new MethodInsnNode(184, GAMEPLAY_HOOKS, "dryPlacedSponge", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;)Z", false), new JumpInsnNode(153, absorb), new InsnNode(177), absorb, new FrameNode(3, 0, null, 0, null)}));
        LOGGER.info("Patched wet sponge drying in evaporating dimensions");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformStructureBannerItem(byte[] basicClass) {
        ClassNode node = new ClassNode(327680);
        new ClassReader(basicClass).accept((ClassVisitor)node, 8);
        String hooks = "xy177/farmersfuturedelight/common/worldgen/FFDStructureBanners";
        String stack = "Lnet/minecraft/item/ItemStack;";
        String rarity = "Lnet/minecraft/item/EnumRarity;";
        MethodNode name = FFDHeightTransformer.findMethod(node, "getItemStackDisplayName", "func_77653_i", "(" + stack + ")Ljava/lang/String;");
        FFDHeightTransformer.normalizeFrameLocals(node, name, "net/minecraft/item/ItemStack");
        for (AbstractInsnNode instruction : name.instructions.toArray()) {
            if (instruction.getOpcode() != 176) continue;
            name.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, hooks, "itemName", "(Ljava/lang/String;" + stack + ")Ljava/lang/String;", false)}));
        }
        String rarityName = name.name.startsWith("func_") ? "func_77613_e" : "getRarity";
        MethodNode existing = FFDHeightTransformer.findMethodOptional(node, "getRarity", "func_77613_e", "(" + stack + ")" + rarity);
        if (existing == null) {
            existing = new MethodNode(1, rarityName, "(" + stack + ")" + rarity, null, null);
            existing.instructions.add(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(183, node.superName, rarityName, "(" + stack + ")" + rarity, false), new InsnNode(176)}));
            node.methods.add(existing);
        }
        for (AbstractInsnNode instruction : existing.instructions.toArray()) {
            if (instruction.getOpcode() != 176) continue;
            existing.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, hooks, "rarity", "(" + rarity + stack + ")" + rarity, false)}));
        }
        FFDHeightTransformer.normalizeFrameLocals(node, existing, "net/minecraft/item/ItemStack");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformStructureBannerTile(byte[] basicClass) {
        ClassNode node = new ClassNode(327680);
        new ClassReader(basicClass).accept((ClassVisitor)node, 8);
        String hooks = "xy177/farmersfuturedelight/common/worldgen/FFDStructureBanners";
        String banner = "Lnet/minecraft/tileentity/TileEntityBanner;";
        String stack = "Lnet/minecraft/item/ItemStack;";
        String component = "Lnet/minecraft/util/text/ITextComponent;";
        MethodNode display = FFDHeightTransformer.findMethod(node, "getDisplayName", "func_145748_c_", "()" + component);
        FFDHeightTransformer.normalizeFrameLocals(node, display, new Object[0]);
        for (AbstractInsnNode instruction : display.instructions.toArray()) {
            if (instruction.getOpcode() != 176) continue;
            display.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, hooks, "blockName", "(" + component + banner + ")" + component, false)}));
        }
        MethodNode item = FFDHeightTransformer.findMethod(node, "getItem", "func_190615_l", "()" + stack);
        FFDHeightTransformer.normalizeFrameLocals(node, item, new Object[0]);
        for (AbstractInsnNode instruction : item.instructions.toArray()) {
            if (instruction.getOpcode() != 176) continue;
            item.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, hooks, "dropped", "(" + stack + banner + ")" + stack, false)}));
        }
        MethodNode placed = FFDHeightTransformer.findMethod(node, "setItemValues", "func_175112_a", "(" + stack + "Z)V");
        FFDHeightTransformer.normalizeFrameLocals(node, placed, "net/minecraft/item/ItemStack", Opcodes.INTEGER);
        for (AbstractInsnNode instruction : placed.instructions.toArray()) {
            if (instruction.getOpcode() != 177) continue;
            placed.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(184, hooks, "placed", "(" + banner + stack + ")V", false)}));
        }
        return FFDHeightTransformer.write(node);
    }

    private static void normalizeFrameLocals(ClassNode node, MethodNode method, Object ... arguments) {
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (!(instruction instanceof FrameNode)) continue;
            FrameNode frame = (FrameNode)instruction;
            ArrayList arrayList = frame.local = frame.local == null ? new ArrayList() : new ArrayList(frame.local);
            while (frame.local.size() < arguments.length + 1) {
                frame.local.add(Opcodes.TOP);
            }
            frame.local.set(0, node.name);
            for (int index = 0; index < arguments.length; ++index) {
                frame.local.set(index + 1, arguments[index]);
            }
        }
    }

    private static byte[] transformMapDecorationData(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        String access = "xy177/farmersfuturedelight/common/item/FFDMapDecorationData";
        String hooks = "xy177/farmersfuturedelight/common/item/FFDMapDecorations";
        String compound = "Lnet/minecraft/nbt/NBTTagCompound;";
        node.interfaces.add(access);
        FFDHeightTransformer.addMapDataField(node, "ffd$decorations", "Decorations", compound);
        FFDHeightTransformer.addMapDataField(node, "ffd$banners", "Banners", "Lxy177/farmersfuturedelight/common/item/FFDMapBanners;");
        MethodNode readData = FFDHeightTransformer.findMethod(node, "readFromNBT", "func_76184_a", "(" + compound + ")V");
        for (AbstractInsnNode instruction : readData.instructions.toArray()) {
            if (instruction.getOpcode() != 177) continue;
            readData.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(184, hooks, "read", "(Lnet/minecraft/world/storage/MapData;" + compound + ")V", false)}));
        }
        MethodNode writeData = FFDHeightTransformer.findMethod(node, "writeToNBT", "func_189551_b", "(" + compound + ")" + compound);
        for (AbstractInsnNode instruction : writeData.instructions.toArray()) {
            if (instruction.getOpcode() != 176) continue;
            writeData.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, hooks, "write", "(" + compound + "Lnet/minecraft/world/storage/MapData;)" + compound, false)}));
        }
        MethodNode packet = FFDHeightTransformer.findMethod(node, "getMapPacket", "func_176052_a", "(Lnet/minecraft/item/ItemStack;Lnet/minecraft/world/World;Lnet/minecraft/entity/player/EntityPlayer;)Lnet/minecraft/network/Packet;");
        for (AbstractInsnNode instruction : packet.instructions.toArray()) {
            if (instruction.getOpcode() != 176) continue;
            packet.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 3), new MethodInsnNode(184, hooks, "sync", "(Lnet/minecraft/network/Packet;Lnet/minecraft/world/storage/MapData;Lnet/minecraft/entity/player/EntityPlayer;)Lnet/minecraft/network/Packet;", false)}));
        }
        MethodNode update = FFDHeightTransformer.findMethod(node, "updateDecorations", "func_191095_a", "(Lnet/minecraft/world/storage/MapDecoration$Type;Lnet/minecraft/world/World;Ljava/lang/String;DDD)V");
        LabelNode vanillaUpdate = new LabelNode();
        update.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 2), new VarInsnNode(25, 3), new VarInsnNode(24, 4), new VarInsnNode(24, 6), new VarInsnNode(24, 8), new MethodInsnNode(184, hooks, "updateTarget", "(Lnet/minecraft/world/storage/MapData;Lnet/minecraft/world/World;Ljava/lang/String;DDD)Z", false), new JumpInsnNode(153, vanillaUpdate), new InsnNode(177), vanillaUpdate, new FrameNode(3, 0, null, 0, null)}));
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformMapViewer(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        String player = "Lnet/minecraft/entity/player/EntityPlayer;";
        FieldNode viewer = node.fields.stream().filter(field -> player.equals(field.desc)).findFirst().orElseThrow(() -> new IllegalStateException("Missing map viewer field"));
        MethodNode packet = FFDHeightTransformer.findMethod(node, "getPacket", "func_176101_a", "(Lnet/minecraft/item/ItemStack;)Lnet/minecraft/network/Packet;");
        int patched = 0;
        for (AbstractInsnNode instruction : packet.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"java/util/Map".equals(call.owner) || !"values".equals(call.name)) continue;
            AbstractInsnNode field2 = FFDHeightTransformer.previousReal((AbstractInsnNode)call);
            FFDHeightTransformer.require(field2 instanceof FieldInsnNode && field2.getOpcode() == 180, "Missing map decoration field before values");
            packet.instructions.insertBefore(field2, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, viewer.name, viewer.desc), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/item/FFDMapDecorations", "visibleDecorations", "(Lnet/minecraft/world/storage/MapData;" + player + ")Ljava/util/Collection;", false)}));
            packet.instructions.remove(field2);
            packet.instructions.remove((AbstractInsnNode)call);
            ++patched;
        }
        FFDHeightTransformer.require(patched == 2, "Expected two map decoration collections, patched " + patched);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformBundleContainer(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        String clickType = "Lnet/minecraft/inventory/ClickType;";
        String player = "Lnet/minecraft/entity/player/EntityPlayer;";
        String stack = "Lnet/minecraft/item/ItemStack;";
        MethodNode click = FFDHeightTransformer.findMethod(node, "slotClick", "func_184996_a", "(II" + clickType + player + ")" + stack);
        LabelNode vanilla = new LabelNode();
        click.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(21, 1), new VarInsnNode(21, 2), new VarInsnNode(25, 3), new VarInsnNode(25, 4), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/item/ItemBundle", "handleSlotClick", "(Lnet/minecraft/inventory/Container;II" + clickType + player + ")" + stack, false), new InsnNode(89), new JumpInsnNode(198, vanilla), new InsnNode(176), vanilla, new FrameNode(4, 0, null, 1, new Object[]{"net/minecraft/item/ItemStack"}), new InsnNode(87)}));
        return FFDHeightTransformer.write(node);
    }

    private static void addMapDataField(ClassNode node, String field, String property, String descriptor) {
        node.fields.add(new FieldNode(2, field, descriptor, null, null));
        MethodNode getter = new MethodNode(1, "ffd$get" + property, "()" + descriptor, null, null);
        getter.instructions.add(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, field, descriptor), new InsnNode(176)}));
        node.methods.add(getter);
        MethodNode setter = new MethodNode(1, "ffd$set" + property, "(" + descriptor + ")V", null, null);
        setter.instructions.add(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new FieldInsnNode(181, node.name, field, descriptor), new InsnNode(177)}));
        node.methods.add(setter);
    }

    private static byte[] transformMapDecorationRenderer(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode render = FFDHeightTransformer.findMethod(node, "renderMap", "func_148250_a", "(Lnet/minecraft/world/storage/MapData;Z)V");
        String renderer = "xy177/farmersfuturedelight/client/FFDMapDecorationRenderer";
        render.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, renderer, "prepare", "(Lnet/minecraft/world/storage/MapData;)V", false)}));
        for (AbstractInsnNode instruction : render.instructions.toArray()) {
            if (instruction.getOpcode() != 177) continue;
            render.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, renderer, "renderBannerLabels", "(Lnet/minecraft/world/storage/MapData;)V", false)}));
        }
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformLocateCommand(byte[] basicClass) {
        ClassNode node = new ClassNode(327680);
        new ClassReader(basicClass).accept((ClassVisitor)node, 8);
        String hooks = "xy177/farmersfuturedelight/common/worldgen/FFDStructureHooks";
        MethodNode execute = FFDHeightTransformer.findMethod(node, "execute", "func_184881_a", "(Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/command/ICommandSender;[Ljava/lang/String;)V");
        execute.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 3), new MethodInsnNode(184, hooks, "locateArguments", "([Ljava/lang/String;)[Ljava/lang/String;", false), new VarInsnNode(58, 3)}));
        String lookup = "(Ljava/lang/String;Lnet/minecraft/util/math/BlockPos;Z)Lnet/minecraft/util/math/BlockPos;";
        for (AbstractInsnNode instruction : execute.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!call.name.equals("findNearestStructure") && !call.name.equals("func_190528_a") || !lookup.equals(call.desc)) continue;
            execute.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, hooks, "locateFromCommand", "(Lnet/minecraft/world/World;" + lookup.substring(1), false));
        }
        MethodNode complete = FFDHeightTransformer.findMethod(node, "getTabCompletions", "func_184883_a", "(Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/command/ICommandSender;[Ljava/lang/String;Lnet/minecraft/util/math/BlockPos;)Ljava/util/List;");
        for (AbstractInsnNode instruction : complete.instructions.toArray()) {
            if (instruction instanceof FrameNode) {
                FrameNode frame = (FrameNode)instruction;
                ArrayList arrayList = frame.local = frame.local == null ? new ArrayList() : new ArrayList(frame.local);
                while (frame.local.size() < 5) {
                    frame.local.add(Opcodes.TOP);
                }
                frame.local.set(0, node.name);
                frame.local.set(1, "net/minecraft/server/MinecraftServer");
                frame.local.set(2, "net/minecraft/command/ICommandSender");
                frame.local.set(3, "[Ljava/lang/String;");
                frame.local.set(4, "net/minecraft/util/math/BlockPos");
            }
            if (instruction.getOpcode() != 176) continue;
            complete.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 3), new MethodInsnNode(184, hooks, "completeLocate", "(Ljava/util/List;[Ljava/lang/String;)Ljava/util/List;", false)}));
        }
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformItemMap(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode update = FFDHeightTransformer.findMethod(node, "updateMapData", "func_77872_a", "(Lnet/minecraft/world/World;Lnet/minecraft/entity/Entity;Lnet/minecraft/world/storage/MapData;)V");
        LabelNode continueUpdate = new LabelNode();
        update.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 3), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/item/FFDMapLockData", "shouldSkipUpdate", "(Lnet/minecraft/world/World;Lnet/minecraft/world/storage/MapData;)Z", false), new JumpInsnNode(153, continueUpdate), new InsnNode(177), continueUpdate, new FrameNode(3, 0, null, 0, null)}));
        int samples = 0;
        for (AbstractInsnNode instruction : update.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/world/chunk/Chunk".equals(call.owner) || !"getHeightValue".equals(call.name) && !"func_76611_b".equals(call.name) || !"(II)I".equals(call.desc)) continue;
            update.instructions.insertBefore((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 3)}));
            update.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/common/item/FFDMapBanners", "sampleHeight", "(Lnet/minecraft/world/chunk/Chunk;IILnet/minecraft/world/World;Lnet/minecraft/world/storage/MapData;)I", false));
            ++samples;
        }
        FFDHeightTransformer.require(samples == 1, "Expected one map terrain sampling hook, patched " + samples);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformItemFood(byte[] basicClass) {
        ClassNode node = new ClassNode(327680);
        new ClassReader(basicClass).accept((ClassVisitor)node, 8);
        MethodNode finish = FFDHeightTransformer.findMethod(node, "onItemUseFinish", "func_77654_b", "(Lnet/minecraft/item/ItemStack;Lnet/minecraft/world/World;Lnet/minecraft/entity/EntityLivingBase;)Lnet/minecraft/item/ItemStack;");
        int patched = 0;
        for (AbstractInsnNode instruction : finish.instructions.toArray()) {
            MethodInsnNode call;
            if (instruction instanceof FrameNode) {
                FrameNode frame = (FrameNode)instruction;
                ArrayList arrayList = frame.local = frame.local == null ? new ArrayList() : new ArrayList(frame.local);
                while (frame.local.size() < 4) {
                    frame.local.add(Opcodes.TOP);
                }
                frame.local.set(0, node.name);
                frame.local.set(1, "net/minecraft/item/ItemStack");
                frame.local.set(2, "net/minecraft/world/World");
                frame.local.set(3, "net/minecraft/entity/EntityLivingBase");
            }
            if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 182 || !"net/minecraft/item/ItemStack".equals(call.owner) || !"shrink".equals(call.name) && !"func_190918_g".equals(call.name) || !"(I)V".equals(call.desc)) continue;
            finish.instructions.insertBefore((AbstractInsnNode)call, (AbstractInsnNode)new VarInsnNode(25, 3));
            finish.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, GAMEPLAY_HOOKS, "consumeFood", "(Lnet/minecraft/item/ItemStack;ILnet/minecraft/entity/EntityLivingBase;)V", false));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one food consumption, patched " + patched);
        LOGGER.info("Patched creative food consumption");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformItemSoup(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode finish = FFDHeightTransformer.findMethod(node, "onItemUseFinish", "func_77654_b", "(Lnet/minecraft/item/ItemStack;Lnet/minecraft/world/World;Lnet/minecraft/entity/EntityLivingBase;)Lnet/minecraft/item/ItemStack;");
        int patched = 0;
        for (AbstractInsnNode instruction : finish.instructions.toArray()) {
            if (instruction.getOpcode() != 176) continue;
            finish.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 3), new MethodInsnNode(184, GAMEPLAY_HOOKS, "foodRemainder", "(Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemStack;Lnet/minecraft/entity/EntityLivingBase;)Lnet/minecraft/item/ItemStack;", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched > 0, "Missing soup remainder return");
        LOGGER.info("Patched creative soup remainder");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformEntityPlayerSP(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.patchMountJumpControl(FFDHeightTransformer.findMethod(node, "isRidingHorse", "func_110317_t", "()Z"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0)}));
        MethodNode method = FFDHeightTransformer.findMethod(node, "onLivingUpdate", "func_70636_d", "()V");
        FFDHeightTransformer.require(FFDHeightTransformer.patchToggleKeys(method) > 0, "Missing local player key checks");
        int patched = FFDHeightTransformer.insertBeforeReturns(method, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, CLIENT_SWIMMING_HOOKS, "updateLocalPlayer", "(Lnet/minecraft/client/entity/EntityPlayerSP;)V", false)}));
        FFDHeightTransformer.require(patched > 0, "Missing EntityPlayerSP onLivingUpdate return");
        LOGGER.info("Patched local swimming input and sprint state");
        return FFDHeightTransformer.write(node);
    }

    private static void patchMountJumpControl(MethodNode method, InsnList rider) {
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/entity/IJumpingMount".equals(call.owner) || !"()Z".equals(call.desc)) continue;
            method.instructions.insertBefore((AbstractInsnNode)call, rider);
            method.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, GAMEPLAY_HOOKS, "canControlMountJump", "(Lnet/minecraft/entity/IJumpingMount;Lnet/minecraft/entity/player/EntityPlayer;)Z", false));
            return;
        }
        LOGGER.warn("Mount jump control call absent in {}", (Object)method.name);
    }

    private static int patchToggleKeys(MethodNode method) {
        int patched = 0;
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/client/settings/KeyBinding".equals(call.owner) || !"isKeyDown".equals(call.name) && !"func_151470_d".equals(call.name) || !"()Z".equals(call.desc)) continue;
            call.setOpcode(184);
            call.owner = CLIENT_OPTIONS;
            call.name = "effectiveKeyState";
            call.desc = "(Lnet/minecraft/client/settings/KeyBinding;)Z";
            call.itf = false;
            ++patched;
        }
        return patched;
    }

    private static byte[] transformChatTextBackground(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode draw = FFDHeightTransformer.findMethod(node, "drawChat", "func_146230_a", "(I)V");
        int backgroundAlpha = draw.maxLocals++;
        int alphaCaptures = 0;
        for (AbstractInsnNode instruction : draw.instructions.toArray()) {
            if (instruction.getOpcode() != 139 || FFDHeightTransformer.previousReal(instruction).getOpcode() != 106) continue;
            AbstractInsnNode opacity = FFDHeightTransformer.previousReal(FFDHeightTransformer.previousReal(instruction));
            AbstractInsnNode conversion = FFDHeightTransformer.previousReal(opacity);
            AbstractInsnNode alpha = FFDHeightTransformer.previousReal(conversion);
            if (opacity.getOpcode() != 23 || conversion.getOpcode() != 134 || !(alpha instanceof VarInsnNode) || alpha.getOpcode() != 21) continue;
            draw.instructions.insertBefore(alpha, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(21, ((VarInsnNode)alpha).var), new VarInsnNode(54, backgroundAlpha)}));
            ++alphaCaptures;
        }
        FFDHeightTransformer.require(alphaCaptures == 1, "Expected one unfaded chat alpha, found " + alphaCaptures);
        int backgrounds = 0;
        for (AbstractInsnNode instruction : draw.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"drawRect".equals(call.name) && !"func_73734_a".equals(call.name) || !"(IIIII)V".equals(call.desc)) continue;
            draw.instructions.insertBefore((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new InsnNode(87), new VarInsnNode(21, backgroundAlpha), new MethodInsnNode(184, CLIENT_OPTIONS, "chatBackgroundColor", "(I)I", false)}));
            ++backgrounds;
            break;
        }
        FFDHeightTransformer.require(backgrounds == 1, "Missing chat line background");
        return FFDHeightTransformer.writeWithFrames(node);
    }

    private static byte[] transformHudTextBackground(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode scoreboard = FFDHeightTransformer.findMethod(node, "renderScoreboard", "func_180475_a", "(Lnet/minecraft/scoreboard/ScoreObjective;Lnet/minecraft/client/gui/ScaledResolution;)V");
        int backgrounds = 0;
        for (AbstractInsnNode instruction : scoreboard.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"drawRect".equals(call.name) && !"func_73734_a".equals(call.name) || !"(IIIII)V".equals(call.desc)) continue;
            scoreboard.instructions.insertBefore((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, CLIENT_OPTIONS, "textBackgroundColor", "(I)I", false));
            ++backgrounds;
        }
        FFDHeightTransformer.require(backgrounds > 0, "Missing scoreboard text backgrounds");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformEntityRendererSwimmingCamera(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "orientCamera", "func_78467_g", "(F)V");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            AbstractInsnNode entityLoad = FFDHeightTransformer.previousReal((AbstractInsnNode)call);
            if (call.getOpcode() == 184 && "me/paulf/wings/server/asm/WingsHooks".equals(call.owner) && "onGetCameraEyeHeight".equals(call.name) && "(Lnet/minecraft/entity/Entity;F)F".equals(call.desc)) {
                AbstractInsnNode partialTicksLoad = entityLoad;
                if (!(partialTicksLoad instanceof VarInsnNode) || partialTicksLoad.getOpcode() != 23 || ((VarInsnNode)partialTicksLoad).var != 1) continue;
                entityLoad = FFDHeightTransformer.previousReal(partialTicksLoad);
            } else if (!"getEyeHeight".equals(call.name) && !"func_70047_e".equals(call.name) || !"()F".equals(call.desc)) continue;
            AbstractInsnNode eyeHeightStore = FFDHeightTransformer.nextReal((AbstractInsnNode)call);
            if (!(entityLoad instanceof VarInsnNode) || entityLoad.getOpcode() != 25 || !(eyeHeightStore instanceof VarInsnNode) || eyeHeightStore.getOpcode() != 56) continue;
            int entityLocal = ((VarInsnNode)entityLoad).var;
            int eyeHeightLocal = ((VarInsnNode)eyeHeightStore).var;
            method.instructions.insert(eyeHeightStore, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, entityLocal), new VarInsnNode(23, eyeHeightLocal), new VarInsnNode(23, 1), new MethodInsnNode(184, CLIENT_SWIMMING_HOOKS, "smoothCameraEyeHeight", "(Lnet/minecraft/entity/Entity;FF)F", false), new VarInsnNode(56, eyeHeightLocal)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one camera eye-height lookup, patched " + patched);
        MethodNode worldPass = FFDHeightTransformer.findMethod(node, "renderWorldPass", "func_175068_a", "(IFJ)V");
        int outlineChecks = 0;
        for (AbstractInsnNode instruction = worldPass.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"isInsideOfMaterial".equals(call.name) && !"func_70055_a".equals(call.name) || !"(Lnet/minecraft/block/material/Material;)Z".equals(call.desc)) continue;
            if (!FFDCoreCompat.isFutureMcBlockOutlinePresent()) {
                call.setOpcode(184);
                call.owner = CLIENT_HOOKS;
                call.name = "hideBlockOutlineInMaterial";
                call.desc = "(Lnet/minecraft/entity/Entity;Lnet/minecraft/block/material/Material;)Z";
                call.itf = false;
            }
            ++outlineChecks;
        }
        FFDHeightTransformer.require(outlineChecks == 1 || outlineChecks == 0 && FFDHeightTransformer.hasExternalBlockOutline(worldPass), "Expected one underwater block-outline check, patched " + outlineChecks);
        MethodNode fov = FFDHeightTransformer.findMethod(node, "getFOVModifier", "func_78481_a", "(FZ)F");
        int fovReturns = 0;
        for (AbstractInsnNode instruction = fov.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 174) continue;
            fov.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(21, 2), new MethodInsnNode(184, CLIENT_HOOKS, "refreshTerrainFov", "(FZ)F", false)}));
            ++fovReturns;
        }
        FFDHeightTransformer.require(fovReturns > 0, "Missing camera FOV return");
        FFDHeightTransformer.patchConduitLightmap(node);
        FFDHeightTransformer.patchDarknessLightmap(node);
        LOGGER.info("Patched first-person swimming camera transition");
        return FFDHeightTransformer.writeWithFrames(node);
    }

    private static void patchConduitLightmap(ClassNode node) {
        String waterRenderer = "xy177/farmersfuturedelight/client/ModernWaterRendering";
        MethodNode lightmap = FFDHeightTransformer.findMethod(node, "updateLightmap", "func_78472_g", "(F)V");
        int patched = 0;
        for (AbstractInsnNode instruction = lightmap.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            int playerLocal;
            AbstractInsnNode test;
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            AbstractInsnNode potion = FFDHeightTransformer.previousReal((AbstractInsnNode)call);
            if (!"isPotionActive".equals(call.name) && !"func_70644_a".equals(call.name) || !"(Lnet/minecraft/potion/Potion;)Z".equals(call.desc) || !(potion instanceof FieldInsnNode) || !"NIGHT_VISION".equals(((FieldInsnNode)potion).name) && !"field_76439_r".equals(((FieldInsnNode)potion).name) || !((test = FFDHeightTransformer.nextReal((AbstractInsnNode)call)) instanceof JumpInsnNode) || test.getOpcode() != 153) continue;
            JumpInsnNode nightVisionCheck = (JumpInsnNode)test;
            LabelNode skipVision = nightVisionCheck.label;
            LabelNode checkConduit = new LabelNode();
            LabelNode applyVision = new LabelNode();
            ++lightmap.maxLocals;
            lightmap.instructions.insertBefore(potion, FFDHeightTransformer.list(new AbstractInsnNode[]{new InsnNode(89), new VarInsnNode(58, playerLocal)}));
            nightVisionCheck.label = checkConduit;
            lightmap.instructions.insert((AbstractInsnNode)nightVisionCheck, (AbstractInsnNode)applyVision);
            lightmap.instructions.insertBefore((AbstractInsnNode)skipVision, FFDHeightTransformer.list(new AbstractInsnNode[]{new JumpInsnNode(167, skipVision), checkConduit, new VarInsnNode(25, playerLocal), new MethodInsnNode(184, waterRenderer, "conduitLightmapVision", "(Lnet/minecraft/entity/EntityLivingBase;)F", false), new InsnNode(11), new InsnNode(149), new JumpInsnNode(157, applyVision)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched > 0, "Missing lightmap night-vision check");
        MethodNode brightness = FFDHeightTransformer.findMethod(node, "getNightVisionBrightness", "func_180438_a", "(Lnet/minecraft/entity/EntityLivingBase;F)F");
        boolean named = "getNightVisionBrightness".equals(brightness.name);
        LabelNode vanilla = new LabelNode();
        brightness.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new FieldInsnNode(178, "net/minecraft/init/MobEffects", named ? "NIGHT_VISION" : "field_76439_r", "Lnet/minecraft/potion/Potion;"), new MethodInsnNode(182, "net/minecraft/entity/EntityLivingBase", named ? "isPotionActive" : "func_70644_a", "(Lnet/minecraft/potion/Potion;)Z", false), new JumpInsnNode(154, vanilla), new VarInsnNode(25, 1), new MethodInsnNode(184, waterRenderer, "conduitLightmapVision", "(Lnet/minecraft/entity/EntityLivingBase;)F", false), new InsnNode(174), vanilla}));
        LOGGER.info("Patched conduit-power lightmap vision");
    }

    private static void patchDarknessLightmap(ClassNode node) {
        MethodNode lightmap = FFDHeightTransformer.findMethod(node, "updateLightmap", "func_78472_g", "(F)V");
        FieldNode colors = null;
        for (FieldNode field : node.fields) {
            if (!"[I".equals(field.desc) || !"lightmapColors".equals(field.name) && !"field_78504_Q".equals(field.name)) continue;
            colors = field;
            break;
        }
        if (colors == null) {
            return;
        }
        for (AbstractInsnNode instruction = lightmap.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/client/renderer/texture/DynamicTexture".equals(call.owner) || !"()V".equals(call.desc) || !"updateDynamicTexture".equals(call.name) && !"func_110564_a".equals(call.name)) continue;
            lightmap.instructions.insertBefore((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, colors.name, colors.desc), new VarInsnNode(23, 1), new MethodInsnNode(184, "xy177/farmersfuturedelight/client/DarknessClientEffects", "dimLightmap", "([IF)V", false)}));
            LOGGER.info("Patched darkness lightmap intensity");
        }
    }

    private static byte[] transformMoBendsItemActions(byte[] basicClass) {
        String[] fields;
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode action = FFDHeightTransformer.findMethod(node, "getAction", "getAction", "(Lnet/minecraft/entity/EntityLivingBase;Lnet/minecraft/item/ItemStack;)Lnet/minecraft/client/model/ModelBiped$ArmPose;");
        FFDHeightTransformer.replaceMoBendsItemUseActions(action);
        MethodNode method = FFDHeightTransformer.findMethod(node, "perform", "perform", "(Lgoblinbob/mobends/standard/data/BipedEntityData;Lnet/minecraft/util/EnumHandSide;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/Item;)V");
        LabelNode original = new LabelNode();
        InsnList hook = FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 1), new MethodInsnNode(182, "goblinbob/mobends/standard/data/BipedEntityData", "getEntity", "()Lnet/minecraft/entity/EntityLivingBase;", false), new MethodInsnNode(184, MO_BENDS_COMPAT, "hasCustomPose", "(Ljava/lang/Object;Lnet/minecraft/entity/EntityLivingBase;)Z", false), new JumpInsnNode(153, original), new VarInsnNode(25, 0), new MethodInsnNode(182, node.name, "clearAction", "()V", false)});
        for (String name : fields = new String[]{"currentUseActionType", "currentAttackActionType", "actionBit"}) {
            FieldNode field = node.fields.stream().filter(candidate -> name.equals(candidate.name)).findFirst().orElseThrow(() -> new IllegalStateException("Missing Mo' Bends field " + name));
            hook.add(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new InsnNode(1), new FieldInsnNode(181, node.name, field.name, field.desc)}));
        }
        hook.add((AbstractInsnNode)new InsnNode(177));
        hook.add((AbstractInsnNode)original);
        method.instructions.insert(hook);
        LOGGER.info("Patched Mo' Bends modern item actions");
        return FFDHeightTransformer.writeWithFrames(node);
    }

    private static byte[] transformMoBendsBowChecks(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "isDrawingBow", "isDrawingBow", "()Z");
        FFDHeightTransformer.replaceMoBendsItemUseActions(method);
        LOGGER.info("Patched Mo' Bends modern item bow checks");
        return FFDHeightTransformer.write(node);
    }

    private static void replaceMoBendsItemUseActions(MethodNode method) {
        int patched = 0;
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/item/ItemStack".equals(call.owner) || !"getItemUseAction".equals(call.name) && !"func_77975_n".equals(call.name) || !"()Lnet/minecraft/item/EnumAction;".equals(call.desc)) continue;
            call.setOpcode(184);
            call.owner = MO_BENDS_COMPAT;
            call.name = "getItemUseAction";
            call.desc = "(Lnet/minecraft/item/ItemStack;)Lnet/minecraft/item/EnumAction;";
            call.itf = false;
            ++patched;
        }
        FFDHeightTransformer.require(patched > 0, "Missing Mo' Bends item use action in " + method.name);
    }

    private static byte[] transformMoBendsAnimations(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "performAnimations", "performAnimations", "(Lgoblinbob/mobends/core/data/LivingEntityData;Ljava/lang/String;Lnet/minecraft/client/renderer/entity/RenderLivingBase;F)V");
        int patched = FFDHeightTransformer.insertBeforeReturns(method, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 1), new MethodInsnNode(182, "goblinbob/mobends/core/data/LivingEntityData", "getEntity", "()Lnet/minecraft/entity/EntityLivingBase;", false), new VarInsnNode(23, 4), new MethodInsnNode(184, MO_BENDS_COMPAT, "applyPose", "(Ljava/lang/Object;Lnet/minecraft/entity/EntityLivingBase;F)V", false)}));
        FFDHeightTransformer.require(patched > 0, "Missing Mo' Bends animation return");
        LOGGER.info("Patched Mo' Bends player pose integration");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformMoBendsSwimming(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "perform", "perform", "(Lgoblinbob/mobends/standard/data/PlayerData;)Ljava/util/Collection;");
        int patched = 0;
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"getTicksElytraFlying".equals(call.name) && !"func_184599_cB".equals(call.name) || !"()I".equals(call.desc)) continue;
            call.setOpcode(184);
            call.owner = MO_BENDS_COMPAT;
            call.name = "getElytraFlyingTicks";
            call.desc = "(Lnet/minecraft/entity/EntityLivingBase;)I";
            call.itf = false;
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one Mo' Bends elytra check, patched " + patched);
        LOGGER.info("Patched Mo' Bends swimming pose priority");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformModelBiped(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "setRotationAngles", "func_78087_a", "(FFFFFFLnet/minecraft/entity/Entity;)V");
        int limbSwingLocal = method.maxLocals;
        int limbSwingAmountLocal = limbSwingLocal + 1;
        int ageInTicksLocal = limbSwingLocal + 2;
        int entityLocal = limbSwingLocal + 3;
        method.maxLocals += 4;
        InsnList savedArguments = FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(23, 1), new VarInsnNode(56, limbSwingLocal), new VarInsnNode(23, 2), new VarInsnNode(56, limbSwingAmountLocal), new VarInsnNode(23, 3), new VarInsnNode(56, ageInTicksLocal), new VarInsnNode(25, 7), new VarInsnNode(58, entityLocal)});
        AbstractInsnNode insertionPoint = method.instructions.getFirst();
        while (insertionPoint instanceof LabelNode || insertionPoint instanceof LineNumberNode || insertionPoint instanceof FrameNode) {
            insertionPoint = insertionPoint.getNext();
        }
        if (insertionPoint == null) {
            method.instructions.add(savedArguments);
        } else {
            method.instructions.insertBefore(insertionPoint, savedArguments);
        }
        int patched = FFDHeightTransformer.insertBeforeReturns(method, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(23, limbSwingLocal), new VarInsnNode(23, limbSwingAmountLocal), new VarInsnNode(23, ageInTicksLocal), new VarInsnNode(25, entityLocal), new MethodInsnNode(184, CLIENT_SWIMMING_HOOKS, "applyModelPose", "(Lnet/minecraft/client/model/ModelBiped;FFFLnet/minecraft/entity/Entity;)V", false)}));
        FFDHeightTransformer.require(patched > 0, "Missing ModelBiped setRotationAngles return");
        LOGGER.info("Patched player swimming model animation");
        return FFDHeightTransformer.writeWithFrames(node);
    }

    private static byte[] transformRenderPlayerSwimming(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode visibility = FFDHeightTransformer.findMethod(node, "setModelVisibilities", "func_177137_d", "(Lnet/minecraft/client/entity/AbstractClientPlayer;)V");
        int crouchingChecksPatched = 0;
        for (AbstractInsnNode instruction : visibility.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"isSneaking".equals(call.name) && !"func_70093_af".equals(call.name) || !"()Z".equals(call.desc)) continue;
            visibility.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, GAMEPLAY_HOOKS, "shouldUseCrouchingModelPose", "(ZLnet/minecraft/entity/Entity;)Z", false)}));
            ++crouchingChecksPatched;
        }
        FFDHeightTransformer.require(crouchingChecksPatched == 1, "Expected one player model crouching check, patched " + crouchingChecksPatched);
        MethodNode rotations = FFDHeightTransformer.findMethod(node, "applyRotations", "func_77043_a", "(Lnet/minecraft/client/entity/AbstractClientPlayer;FFF)V");
        int elytraChecksPatched = 0;
        for (AbstractInsnNode instruction : rotations.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"isElytraFlying".equals(call.name) && !"func_184613_cA".equals(call.name) || !"()Z".equals(call.desc)) continue;
            call.setOpcode(184);
            call.owner = GAMEPLAY_HOOKS;
            call.name = "shouldUseElytraPose";
            call.desc = "(Lnet/minecraft/entity/EntityLivingBase;)Z";
            call.itf = false;
            ++elytraChecksPatched;
        }
        FFDHeightTransformer.require(elytraChecksPatched == 1, "Expected one player elytra-pose check, patched " + elytraChecksPatched);
        int rotationPatched = FFDHeightTransformer.insertBeforeReturns(rotations, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(23, 4), new MethodInsnNode(184, CLIENT_SWIMMING_HOOKS, "applyPlayerRotations", "(Lnet/minecraft/client/entity/AbstractClientPlayer;F)V", false)}));
        FFDHeightTransformer.require(rotationPatched > 0, "Missing RenderPlayer applyRotations return");
        int armMethods = 0;
        String[] names = new String[]{"renderRightArm", "renderLeftArm"};
        String[] srgNames = new String[]{"func_177138_b", "func_177139_c"};
        for (int index = 0; index < names.length; ++index) {
            MethodNode arm = FFDHeightTransformer.findMethod(node, names[index], srgNames[index], "(Lnet/minecraft/client/entity/AbstractClientPlayer;)V");
            arm.instructions.insertBefore(arm.instructions.getFirst(), FFDHeightTransformer.list(new AbstractInsnNode[]{new MethodInsnNode(184, CLIENT_SWIMMING_HOOKS, "beginFirstPersonArm", "()V", false)}));
            int returns = FFDHeightTransformer.insertBeforeReturns(arm, FFDHeightTransformer.list(new AbstractInsnNode[]{new MethodInsnNode(184, CLIENT_SWIMMING_HOOKS, "endFirstPersonArm", "()V", false)}));
            FFDHeightTransformer.require(returns > 0, "Missing RenderPlayer arm-render return");
            ++armMethods;
        }
        FFDHeightTransformer.require(armMethods == 2, "Expected two RenderPlayer arm methods");
        LOGGER.info("Patched player swimming body rotation and first-person arms");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformHeldSpyglass(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "renderHeldItem", "func_188358_a", "(Lnet/minecraft/entity/EntityLivingBase;Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/renderer/block/model/ItemCameraTransforms$TransformType;Lnet/minecraft/util/EnumHandSide;)V");
        FieldNode renderer = null;
        for (FieldNode field : node.fields) {
            if (!"Lnet/minecraft/client/renderer/entity/RenderLivingBase;".equals(field.desc)) continue;
            renderer = field;
            break;
        }
        FFDHeightTransformer.require(renderer != null, "Missing held item layer renderer");
        LabelNode vanilla = new LabelNode();
        method.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, renderer.name, renderer.desc), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(25, 4), new MethodInsnNode(184, "xy177/farmersfuturedelight/client/FFDClientSpyglassHooks", "renderHeldToEye", "(Lnet/minecraft/client/renderer/entity/RenderLivingBase;Lnet/minecraft/entity/EntityLivingBase;Lnet/minecraft/item/ItemStack;Lnet/minecraft/util/EnumHandSide;)Z", false), new JumpInsnNode(153, vanilla), new InsnNode(177), vanilla}));
        LOGGER.info("Patched third-person spyglass held-to-eye rendering");
        return FFDHeightTransformer.writeWithFrames(node);
    }

    private static boolean hasExternalBlockOutline(MethodNode method) {
        boolean fluidloggedRenderer = FFDCoreCompat.isFluidloggedEntityRendererPluginPresent();
        if (!FFDCoreCompat.isFutureMcBlockOutlinePresent() && !fluidloggedRenderer) {
            return false;
        }
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof JumpInsnNode) || instruction.getOpcode() != 198) continue;
            AbstractInsnNode hit = FFDHeightTransformer.previousReal(instruction);
            AbstractInsnNode entity = FFDHeightTransformer.nextReal(instruction);
            if (fluidloggedRenderer && FFDHeightTransformer.isIntConstant(entity, 0)) {
                AbstractInsnNode materialBranch = FFDHeightTransformer.nextReal(entity);
                if (!(materialBranch instanceof JumpInsnNode) || materialBranch.getOpcode() != 154 || ((JumpInsnNode)materialBranch).label != ((JumpInsnNode)instruction).label) continue;
                entity = FFDHeightTransformer.nextReal(materialBranch);
            }
            AbstractInsnNode cast = FFDHeightTransformer.nextReal(entity);
            if (!(hit instanceof FieldInsnNode) || hit.getOpcode() != 180 || !"Lnet/minecraft/util/math/RayTraceResult;".equals(((FieldInsnNode)hit).desc) || !"objectMouseOver".equals(((FieldInsnNode)hit).name) && !"field_71476_x".equals(((FieldInsnNode)hit).name) || !(entity instanceof VarInsnNode) || entity.getOpcode() != 25 || !(cast instanceof TypeInsnNode) || cast.getOpcode() != 192 || !"net/minecraft/entity/player/EntityPlayer".equals(((TypeInsnNode)cast).desc)) continue;
            for (AbstractInsnNode cursor = cast.getNext(); cursor != null && cursor != ((JumpInsnNode)instruction).label; cursor = cursor.getNext()) {
                MethodInsnNode call;
                if (!(cursor instanceof MethodInsnNode) || (call = (MethodInsnNode)cursor).getOpcode() != 182 || !"net/minecraft/client/renderer/RenderGlobal".equals(call.owner) || !"drawSelectionBox".equals(call.name) && !"func_72731_b".equals(call.name) || !"(Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/util/math/RayTraceResult;IF)V".equals(call.desc)) continue;
                return true;
            }
        }
        return false;
    }

    private static byte[] transformEntityBat(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "updateAITasks", "func_70619_bc", "()V");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            MethodInsnNode call;
            if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 182 || !"net/minecraft/util/math/BlockPos".equals(call.owner) || !"getY".equals(call.name) && !"func_177956_o".equals(call.name) || !"()I".equals(call.desc)) continue;
            AbstractInsnNode one = FFDHeightTransformer.nextReal((AbstractInsnNode)call);
            AbstractInsnNode branch = FFDHeightTransformer.nextReal(one);
            if (!FFDHeightTransformer.isIntConstant(one, 1) || !(branch instanceof JumpInsnNode) || branch.getOpcode() != 162) continue;
            method.instructions.insertBefore(one, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, HOOKS, "batFlightMinTargetY", "(Lnet/minecraft/entity/Entity;)I", false)}));
            method.instructions.remove(one);
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one bat flight-target lower bound, patched " + patched);
        MethodNode spawn = FFDHeightTransformer.findMethod(node, "getCanSpawnHere", "func_70601_bi", "()Z");
        LabelNode checkGround = new LabelNode();
        FFDHeightTransformer.replace(spawn, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "canBatSpawn", "(Lnet/minecraft/entity/passive/EntityBat;)Z", false), new JumpInsnNode(154, checkGround), new InsnNode(3), new InsnNode(172), checkGround, new FrameNode(3, 0, null, 0, null), new VarInsnNode(25, 0), new MethodInsnNode(183, node.superName, spawn.name, "()Z", false), new InsnNode(172)}));
        LOGGER.info("Patched bat flight and spawn height bounds");
        return FFDHeightTransformer.write(node);
    }

    private static void patchPowderSnowJump(ClassNode node) {
        MethodNode method = FFDHeightTransformer.findMethod(node, "onLivingUpdate", "func_70636_d", "()V");
        AbstractInsnNode jumpSection = null;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof LdcInsnNode) || !"jump".equals(((LdcInsnNode)instruction).cst)) continue;
            jumpSection = instruction;
            break;
        }
        FFDHeightTransformer.require(jumpSection != null, "Could not find EntityLivingBase jump profiler section");
        FieldInsnNode jumpingField = null;
        for (AbstractInsnNode instruction = jumpSection.getNext(); !(instruction == null || instruction instanceof LdcInsnNode && "travel".equals(((LdcInsnNode)instruction).cst)); instruction = instruction.getNext()) {
            if (!(instruction instanceof FieldInsnNode) || instruction.getOpcode() != 180 || !"Z".equals(((FieldInsnNode)instruction).desc)) continue;
            jumpingField = (FieldInsnNode)instruction;
            break;
        }
        FFDHeightTransformer.require(jumpingField != null, "Could not find EntityLivingBase jumping field");
        AbstractInsnNode entityLoad = FFDHeightTransformer.previousReal(jumpingField);
        FFDHeightTransformer.require(entityLoad instanceof VarInsnNode && entityLoad.getOpcode() == 25 && ((VarInsnNode)entityLoad).var == 0, "Unexpected EntityLivingBase jumping-field load pattern");
        AbstractInsnNode falseJump = FFDHeightTransformer.nextReal(jumpingField);
        FFDHeightTransformer.require(falseJump instanceof JumpInsnNode && falseJump.getOpcode() == 153, "Unexpected EntityLivingBase jumping branch pattern");
        method.instructions.insert(falseJump, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "handlePowderSnowJump", "(Lnet/minecraft/entity/EntityLivingBase;)V", false)}));
    }

    private static byte[] transformEntityArrow(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "onUpdate", "func_70071_h_", "()V");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            MethodInsnNode call;
            if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 182 || !"(Lnet/minecraft/util/math/RayTraceResult;)V".equals(call.desc) || !"onHit".equals(call.name) && !"func_184549_a".equals(call.name)) continue;
            method.instructions.insertBefore((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new InsnNode(92), new MethodInsnNode(184, GAMEPLAY_HOOKS, "onArrowImpact", "(Lnet/minecraft/entity/projectile/EntityArrow;Lnet/minecraft/util/math/RayTraceResult;)V", false)}));
            ++patched;
        }
        if (patched == 0) {
            LOGGER.warn("Skipped candle ignition arrow-impact hook because no compatible EntityArrow.onHit call was found");
        } else {
            FFDHeightTransformer.require(patched == 1, "Expected one accepted arrow-impact hook, patched " + patched);
            LOGGER.info("Patched candle ignition after arrow-impact event cancellation");
        }
        MethodNode clinit = FFDHeightTransformer.findMethod(node, "<clinit>", "<clinit>", "()V");
        FFDHeightTransformer.insertBeforeReturns(clinit, FFDHeightTransformer.list(new AbstractInsnNode[]{new MethodInsnNode(184, CROSSBOW_ARROW_HOOKS, "initialize", "()V", false)}));
        MethodNode init = FFDHeightTransformer.findMethod(node, "entityInit", "func_70088_a", "()V");
        FFDHeightTransformer.insertBeforeReturns(init, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, CROSSBOW_ARROW_HOOKS, "register", "(Lnet/minecraft/entity/projectile/EntityArrow;)V", false)}));
        method.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, CROSSBOW_ARROW_HOOKS, "tick", "(Lnet/minecraft/entity/projectile/EntityArrow;)V", false)}));
        String[] mcpNames = new String[]{"writeEntityToNBT", "readEntityFromNBT"};
        String[] srgNames = new String[]{"func_70014_b", "func_70037_a"};
        String[] hooks = new String[]{"write", "read"};
        for (int index = 0; index < hooks.length; ++index) {
            MethodNode data = FFDHeightTransformer.findMethod(node, mcpNames[index], srgNames[index], "(Lnet/minecraft/nbt/NBTTagCompound;)V");
            FFDHeightTransformer.insertBeforeReturns(data, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(184, CROSSBOW_ARROW_HOOKS, hooks[index], "(Lnet/minecraft/entity/projectile/EntityArrow;Lnet/minecraft/nbt/NBTTagCompound;)V", false)}));
        }
        MethodNode find = FFDHeightTransformer.findMethod(node, "findEntityOnPath", "func_184551_a", "(Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/entity/Entity;");
        int targetLists = 0;
        for (AbstractInsnNode abstractInsnNode : find.instructions.toArray()) {
            if (!(abstractInsnNode instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)abstractInsnNode;
            if (!"getEntitiesInAABBexcluding".equals(call.name) && !"func_175674_a".equals(call.name) || !call.desc.endsWith("Ljava/util/List;")) continue;
            find.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, CROSSBOW_ARROW_HOOKS, "filterTargets", "(Ljava/util/List;Lnet/minecraft/entity/projectile/EntityArrow;)Ljava/util/List;", false)}));
            ++targetLists;
        }
        FFDHeightTransformer.require(targetLists == 1, "Expected one native arrow target list, patched " + targetLists);
        MethodNode hit = FFDHeightTransformer.findMethod(node, "onHit", "func_184549_a", "(Lnet/minecraft/util/math/RayTraceResult;)V");
        int discards = 0;
        int sounds = 0;
        for (AbstractInsnNode instruction : hit.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (("setDead".equals(call.name) || "func_70106_y".equals(call.name)) && "()V".equals(call.desc) && discards++ == 0) {
                hit.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, CROSSBOW_ARROW_HOOKS, "discardAfterHit", "(Lnet/minecraft/entity/projectile/EntityArrow;)V", false));
                continue;
            }
            if (!"playSound".equals(call.name) && !"func_184185_a".equals(call.name) || !"(Lnet/minecraft/util/SoundEvent;FF)V".equals(call.desc)) continue;
            hit.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, CROSSBOW_ARROW_HOOKS, "playHitSound", "(Lnet/minecraft/entity/projectile/EntityArrow;Lnet/minecraft/util/SoundEvent;FF)V", false));
            ++sounds;
        }
        FFDHeightTransformer.require(discards == 2 && sounds == 2, "Unexpected native arrow impact calls: discards=" + discards + ", sounds=" + sounds);
        FFDHeightTransformer.insertBeforeReturns(hit, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(184, CROSSBOW_ARROW_HOOKS, "finishHit", "(Lnet/minecraft/entity/projectile/EntityArrow;Lnet/minecraft/util/math/RayTraceResult;)V", false)}));
        LabelNode labelNode = new LabelNode();
        hit.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(184, CROSSBOW_ARROW_HOOKS, "beginHit", "(Lnet/minecraft/entity/projectile/EntityArrow;Lnet/minecraft/util/math/RayTraceResult;)Z", false), new JumpInsnNode(154, labelNode), new InsnNode(177), labelNode, new FrameNode(3, 0, null, 0, null)}));
        LOGGER.info("Patched native arrow crossbow metadata, piercing, sounds and saved state");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformEntitySpectralArrow(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "onUpdate", "func_70071_h_", "()V");
        int patched = 0;
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            FieldInsnNode field;
            if (!(instruction instanceof FieldInsnNode) || (field = (FieldInsnNode)instruction).getOpcode() != 178 || !"net/minecraft/util/EnumParticleTypes".equals(field.owner) || !"SPELL_INSTANT".equals(field.name)) continue;
            method.instructions.insert((AbstractInsnNode)field, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new InsnNode(95), new MethodInsnNode(184, CROSSBOW_ARROW_HOOKS, "spectralParticle", "(Lnet/minecraft/entity/projectile/EntityArrow;Lnet/minecraft/util/EnumParticleTypes;)Lnet/minecraft/util/EnumParticleTypes;", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one spectral arrow particle, patched " + patched);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformItemArrow(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "createArrow", "func_185052_a", "(Lnet/minecraft/world/World;Lnet/minecraft/item/ItemStack;Lnet/minecraft/entity/EntityLivingBase;)Lnet/minecraft/entity/projectile/EntityArrow;");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 176) continue;
            method.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new InsnNode(89), new VarInsnNode(25, 2), new MethodInsnNode(184, GAMEPLAY_HOOKS, "captureProjectileCanDestroy", "(Lnet/minecraft/entity/Entity;Lnet/minecraft/item/ItemStack;)V", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one ItemArrow.createArrow return, patched " + patched);
        LOGGER.info("Captured adventure block permissions from arrow ammunition");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformItemArrowSubtype(byte[] basicClass, String transformedName) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "createArrow", "func_185052_a", "(Lnet/minecraft/world/World;Lnet/minecraft/item/ItemStack;Lnet/minecraft/entity/EntityLivingBase;)Lnet/minecraft/entity/projectile/EntityArrow;");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 176) continue;
            method.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new InsnNode(89), new VarInsnNode(25, 2), new MethodInsnNode(184, GAMEPLAY_HOOKS, "captureProjectileCanDestroy", "(Lnet/minecraft/entity/Entity;Lnet/minecraft/item/ItemStack;)V", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one arrow factory return in " + transformedName + ", patched " + patched);
        LOGGER.info("Captured adventure block permissions from " + transformedName);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformItemFirework(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "onItemUse", "func_180614_a", "(Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumHand;Lnet/minecraft/util/EnumFacing;FFF)Lnet/minecraft/util/EnumActionResult;");
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"spawnEntity".equals(call.name) && !"func_72838_d".equals(call.name) || !"(Lnet/minecraft/entity/Entity;)Z".equals(call.desc)) continue;
            method.instructions.insertBefore((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new InsnNode(89), new TypeInsnNode(192, "net/minecraft/entity/item/EntityFireworkRocket"), new VarInsnNode(25, 1), new MethodInsnNode(184, FIREWORK_HOOKS, "setShooter", "(Lnet/minecraft/entity/item/EntityFireworkRocket;Lnet/minecraft/entity/EntityLivingBase;)V", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one placed firework spawn, patched " + patched);
        LOGGER.info("Captured player ownership for placed fireworks");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformShulker(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "attackEntityFrom", "func_70097_a", "(Lnet/minecraft/util/DamageSource;F)Z");
        LabelNode modernBulletPath = new LabelNode();
        int redirected = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof JumpInsnNode) || instruction.getOpcode() != 156 && instruction.getOpcode() != 154) continue;
            ((JumpInsnNode)instruction).label = modernBulletPath;
            ++redirected;
        }
        FFDHeightTransformer.require(redirected == 2, "Expected two shulker teleport-skip branches, patched " + redirected);
        MethodNode teleport = FFDHeightTransformer.findMethod(node, "tryTeleportToNewPosition", "func_184689_o", "()Z");
        int teleportPatched = FFDHeightTransformer.patchEntityLowerBounds(teleport);
        FFDHeightTransformer.require(teleportPatched == 1, "Expected one shulker teleport lower bound, patched " + teleportPatched);
        method.instructions.add(FFDHeightTransformer.list(new AbstractInsnNode[]{modernBulletPath, new FrameNode(3, 0, null, 0, null), new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(184, GAMEPLAY_HOOKS, "handleShulkerBulletHit", "(Lnet/minecraft/entity/monster/EntityShulker;Lnet/minecraft/util/DamageSource;)V", false), new InsnNode(4), new InsnNode(172)}));
        LOGGER.info("Patched shulker-bullet duplication");
        return FFDHeightTransformer.write(node);
    }

    private static int patchEntityLowerBounds(MethodNode method) {
        int patched = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode jump;
            AbstractInsnNode next = instruction.getNext();
            if (instruction instanceof MethodInsnNode && "net/minecraft/util/math/BlockPos".equals(((MethodInsnNode)instruction).owner) && "()I".equals(((MethodInsnNode)instruction).desc) && ("getY".equals(((MethodInsnNode)instruction).name) || "func_177956_o".equals(((MethodInsnNode)instruction).name)) && (jump = FFDHeightTransformer.nextReal(instruction)) instanceof JumpInsnNode && (jump.getOpcode() == 155 || jump.getOpcode() == 158)) {
                int opcode = jump.getOpcode() == 158 ? 164 : 161;
                method.instructions.insertBefore(jump, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, HOOKS, "minY", "(Lnet/minecraft/entity/Entity;)I", false)}));
                ((JumpInsnNode)jump).setOpcode(opcode);
                ++patched;
            }
            instruction = next;
        }
        return patched;
    }

    private static byte[] transformExperienceOrb(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode update = FFDHeightTransformer.findMethod(node, "onUpdate", "func_70071_h_", "()V");
        int updatePatched = 0;
        for (AbstractInsnNode instruction = update.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            MethodInsnNode call;
            if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 183 || !"net/minecraft/entity/Entity".equals(call.owner) || !"()V".equals(call.desc) || !"onUpdate".equals(call.name) && !"func_70071_h_".equals(call.name)) continue;
            update.instructions.insert(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "mergeNearbyExperienceOrbs", "(Lnet/minecraft/entity/item/EntityXPOrb;)V", false)}));
            ++updatePatched;
        }
        MethodNode pickup = FFDHeightTransformer.findMethod(node, "onCollideWithPlayer", "func_70100_b_", "(Lnet/minecraft/entity/player/EntityPlayer;)V");
        int pickupPatched = 0;
        AbstractInsnNode instruction = pickup.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            if (instruction instanceof MethodInsnNode) {
                MethodInsnNode call = (MethodInsnNode)instruction;
                if ("()V".equals(call.desc) && ("setDead".equals(call.name) || "func_70106_y".equals(call.name))) {
                    pickup.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, GAMEPLAY_HOOKS, "finishExperienceOrbPickup", "(Lnet/minecraft/entity/item/EntityXPOrb;)V", false));
                    ++pickupPatched;
                }
            }
            instruction = next;
        }
        FFDHeightTransformer.require(updatePatched == 1, "Expected one experience-orb update hook, patched " + updatePatched);
        FFDHeightTransformer.require(pickupPatched == 1, "Expected one experience-orb pickup hook, patched " + pickupPatched);
        LOGGER.info("Patched experience-orb merging and counted pickup");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformHeightBoundedCommand(byte[] basicClass, int expectedBounds) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "execute", "func_184881_a", "(Lnet/minecraft/server/MinecraftServer;Lnet/minecraft/command/ICommandSender;[Ljava/lang/String;)V");
        int minPatched = 0;
        int maxPatched = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            if (instruction instanceof JumpInsnNode && instruction.getOpcode() == 155 && FFDHeightTransformer.isCommandHeightValue(FFDHeightTransformer.previousReal(instruction), true)) {
                JumpInsnNode jump = (JumpInsnNode)instruction;
                method.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 2), new MethodInsnNode(184, HOOKS, "minCommandY", "(Lnet/minecraft/command/ICommandSender;)I", false), new JumpInsnNode(161, jump.label)}));
                method.instructions.remove(instruction);
                ++minPatched;
            } else if (instruction instanceof IntInsnNode && instruction.getOpcode() == 17 && ((IntInsnNode)instruction).operand == 256 && FFDHeightTransformer.nextReal(instruction) instanceof JumpInsnNode && (FFDHeightTransformer.nextReal(instruction).getOpcode() == 162 || FFDHeightTransformer.nextReal(instruction).getOpcode() == 161) && FFDHeightTransformer.isCommandHeightValue(FFDHeightTransformer.previousReal(instruction), false)) {
                method.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 2), new MethodInsnNode(184, HOOKS, "maxCommandY", "(Lnet/minecraft/command/ICommandSender;)I", false)}));
                method.instructions.remove(instruction);
                ++maxPatched;
            }
            instruction = next;
        }
        FFDHeightTransformer.require(minPatched == expectedBounds && maxPatched == expectedBounds, "Expected " + expectedBounds + " command min/max height pairs, patched " + minPatched + "/" + maxPatched + " in " + node.name);
        LOGGER.info("Patched {} command height bounds", (Object)node.name);
        return FFDHeightTransformer.write(node);
    }

    private static boolean isCommandHeightValue(AbstractInsnNode instruction, boolean minimum) {
        if (instruction instanceof MethodInsnNode) {
            MethodInsnNode method = (MethodInsnNode)instruction;
            return "net/minecraft/util/math/BlockPos".equals(method.owner) && "()I".equals(method.desc) && ("getY".equals(method.name) || "func_177956_o".equals(method.name));
        }
        if (instruction instanceof FieldInsnNode) {
            FieldInsnNode field = (FieldInsnNode)instruction;
            return "net/minecraft/world/gen/structure/StructureBoundingBox".equals(field.owner) && "I".equals(field.desc) && (minimum ? "minY".equals(field.name) || "field_78895_b".equals(field.name) : "maxY".equals(field.name) || "field_78894_e".equals(field.name));
        }
        return false;
    }

    private static void patchModernRawLightNeighbors(MethodNode method) {
        MethodInsnNode retain = null;
        int emission = -1;
        int opacity = -1;
        int facingLoops = 0;
        int neighborReads = 0;
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            AbstractInsnNode following = FFDHeightTransformer.nextReal((AbstractInsnNode)call);
            if (GAMEPLAY_HOOKS.equals(call.owner) && "getFluidloggedLightValue".equals(call.name) && following instanceof VarInsnNode && following.getOpcode() == 54) {
                emission = ((VarInsnNode)following).var;
            }
            if ("net/minecraft/block/Block".equals(call.owner) && ("getLightOpacity".equals(call.name) || "func_149717_k".equals(call.name)) && "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)I".equals(call.desc) && following instanceof VarInsnNode && following.getOpcode() == 54) {
                opacity = ((VarInsnNode)following).var;
            }
            if (!"net/minecraft/util/math/BlockPos$PooledMutableBlockPos".equals(call.owner) || !"()Lnet/minecraft/util/math/BlockPos$PooledMutableBlockPos;".equals(call.desc)) continue;
            if (retain != null) {
                return;
            }
            retain = call;
        }
        if (retain == null || emission < 0 || opacity < 0) {
            return;
        }
        for (AbstractInsnNode instruction = retain.getNext(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if ("net/minecraft/util/EnumFacing".equals(call.owner) && "values".equals(call.name) && "()[Lnet/minecraft/util/EnumFacing;".equals(call.desc)) {
                ++facingLoops;
                continue;
            }
            if ("net/minecraft/world/World".equals(call.owner) && ("getLightFor".equals(call.name) || "func_175642_b".equals(call.name)) && "(Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I".equals(call.desc)) {
                ++neighborReads;
                continue;
            }
            if ("net/minecraft/util/math/BlockPos$PooledMutableBlockPos".equals(call.owner)) continue;
            return;
        }
        if (facingLoops != 1 || neighborReads != 1) {
            return;
        }
        LabelNode fallback = new LabelNode();
        method.instructions.insertBefore((AbstractInsnNode)retain, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(21, emission), new VarInsnNode(21, opacity), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/world/modern/ModernLightAccess", "neighborLight", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/world/EnumSkyBlock;II)I", false), new InsnNode(89), new JumpInsnNode(155, fallback), new InsnNode(172), fallback, new FrameNode(4, 0, null, 1, new Object[]{Opcodes.INTEGER}), new InsnNode(87)}));
        LOGGER.info("Patched scoped World raw-light neighbor access");
    }

    private static byte[] transformWorld(byte[] basicClass) {
        MethodInsnNode call;
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode mayPlace = FFDHeightTransformer.findMethod(node, "mayPlace", "func_190527_a", "(Lnet/minecraft/block/Block;Lnet/minecraft/util/math/BlockPos;ZLnet/minecraft/util/EnumFacing;Lnet/minecraft/entity/Entity;)Z");
        int replacementChecks = 0;
        for (AbstractInsnNode instruction = mayPlace.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 172) continue;
            mayPlace.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 2), new MethodInsnNode(184, GAMEPLAY_HOOKS, "canReplaceFluidloggedBlock", "(ZLnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z", false)}));
            ++replacementChecks;
        }
        FFDHeightTransformer.require(replacementChecks > 0, "Expected World block replacement checks");
        MethodNode checkLightFor = FFDHeightTransformer.findMethod(node, "checkLightFor", "func_180500_c", "(Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)Z");
        for (AbstractInsnNode instruction : checkLightFor.instructions.toArray()) {
            AbstractInsnNode value;
            if (instruction.getOpcode() != 172 || (value = FFDHeightTransformer.previousReal(instruction)) == null || value.getOpcode() != 3) continue;
            checkLightFor.instructions.insertBefore(value, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/world/nether/NetherChunkLighting", "defer", "(Lnet/minecraft/world/World;Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)V", false)}));
        }
        MethodNode rawLight = FFDHeightTransformer.findMethod(node, "getRawLight", "func_175638_a", "(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/world/EnumSkyBlock;)I");
        int fluidloggedLightValues = 0;
        boolean externalFluidloggedLight = false;
        for (AbstractInsnNode instruction = rawLight.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            int dynamicLight;
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodNode[] call2 = (MethodNode[])instruction;
            if (call2.getOpcode() == 184 && "git/jbredwards/fluidlogged_api/mod/asm/plugins/vanilla/world/PluginWorld$Hooks".equals(call2.owner) && "getRawLight".equals(call2.name) && "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;".concat("Lnet/minecraft/world/EnumSkyBlock;)I").equals(call2.desc)) {
                externalFluidloggedLight = true;
            }
            int blockLight = "net/minecraft/block/Block".equals(call2.owner) && "getLightValue".equals(call2.name) && "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)I".equals(call2.desc) ? 1 : 0;
            int n = dynamicLight = call2.getOpcode() == 184 && "atomicstryker/dynamiclights/client/DynamicLights".equals(call2.owner) && "getLightValue".equals(call2.name) && "(Lnet/minecraft/block/Block;Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)I".equals(call2.desc) ? 1 : 0;
            if (blockLight == 0 && dynamicLight == 0) continue;
            rawLight.instructions.insert((AbstractInsnNode)call2, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(184, GAMEPLAY_HOOKS, "getFluidloggedLightValue", "(ILnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)I", false)}));
            ++fluidloggedLightValues;
        }
        if (externalFluidloggedLight && fluidloggedLightValues == 0) {
            LOGGER.info("Preserved Fluidlogged API World raw-light hook");
        } else {
            FFDHeightTransformer.require(fluidloggedLightValues == 1, "Expected one World fluidlogged light value, patched " + fluidloggedLightValues);
        }
        int scopedLightReads = 0;
        for (MethodNode lighting : new MethodNode[]{rawLight, checkLightFor}) {
            for (AbstractInsnNode instruction : lighting.instructions.toArray()) {
                boolean sky;
                if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 182 || !"net/minecraft/world/World".equals(call.owner)) continue;
                boolean state = ("getBlockState".equals(call.name) || "func_180495_p".equals(call.name)) && "(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;".equals(call.desc);
                boolean bl = sky = ("canSeeSky".equals(call.name) || "func_175678_i".equals(call.name)) && "(Lnet/minecraft/util/math/BlockPos;)Z".equals(call.desc);
                if (!state && !sky) continue;
                call.setOpcode(184);
                call.owner = "xy177/farmersfuturedelight/common/world/modern/ModernLightAccess";
                call.name = state ? "state" : "skyVisible";
                call.desc = "(Lnet/minecraft/world/World;" + call.desc.substring(1);
                call.itf = false;
                ++scopedLightReads;
            }
        }
        LOGGER.info("Patched {} scoped World block-state and sky reads", (Object)scopedLightReads);
        FFDHeightTransformer.patchModernRawLightNeighbors(rawLight);
        MethodNode method = FFDHeightTransformer.findMethod(node, "isOutsideBuildHeight", "func_189509_E", "(Lnet/minecraft/util/math/BlockPos;)Z");
        FFDHeightTransformer.replace(method, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(184, HOOKS, "isOutsideBuildHeight", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Z", false), new InsnNode(172)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "isAreaLoaded", "func_175663_a", "(IIIIIIZ)Z"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(21, 1), new VarInsnNode(21, 2), new VarInsnNode(21, 3), new VarInsnNode(21, 4), new VarInsnNode(21, 5), new VarInsnNode(21, 6), new VarInsnNode(21, 7), new MethodInsnNode(184, HOOKS, "isAreaLoaded", "(Lnet/minecraft/world/World;IIIIIIZ)Z", false), new InsnNode(172)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getLight", "func_175699_k", "(Lnet/minecraft/util/math/BlockPos;)I"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(184, HOOKS, "getWorldLight", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)I", false), new InsnNode(172)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getLight", "func_175721_c", "(Lnet/minecraft/util/math/BlockPos;Z)I"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(21, 2), new MethodInsnNode(184, HOOKS, "getWorldLight", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Z)I", false), new InsnNode(172)}));
        MethodNode neighborLight = FFDHeightTransformer.findMethodOptional(node, "getLightFromNeighborsFor", "func_175705_a", "(Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I");
        if (neighborLight != null) {
            FFDHeightTransformer.replace(neighborLight, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, HOOKS, "getWorldLightFromNeighborsFor", "(Lnet/minecraft/world/World;Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I", false), new InsnNode(172)}));
        }
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getLightFor", "func_175642_b", "(Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, HOOKS, "getWorldLightFor", "(Lnet/minecraft/world/World;Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I", false), new InsnNode(172)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getHeight", "func_189649_b", "(II)I"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(21, 1), new VarInsnNode(21, 2), new MethodInsnNode(184, HOOKS, "getWorldHeight", "(Lnet/minecraft/world/World;II)I", false), new InsnNode(172)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getChunksLowestHorizon", "func_82734_g", "(II)I"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(21, 1), new VarInsnNode(21, 2), new MethodInsnNode(184, HOOKS, "getChunksLowestHorizon", "(Lnet/minecraft/world/World;II)I", false), new InsnNode(172)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getTopSolidOrLiquidBlock", "func_175672_r", "(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/BlockPos;"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(184, HOOKS, "getTopSolidOrLiquidBlock", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/BlockPos;", false), new InsnNode(176)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "canBlockFreezeBody", "canBlockFreezeBody", "(Lnet/minecraft/util/math/BlockPos;Z)Z"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(21, 2), new MethodInsnNode(184, HOOKS, "canBlockFreezeBody", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Z)Z", false), new InsnNode(172)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "canSnowAtBody", "canSnowAtBody", "(Lnet/minecraft/util/math/BlockPos;Z)Z"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(21, 2), new MethodInsnNode(184, HOOKS, "canSnowAtBody", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Z)Z", false), new InsnNode(172)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getHeight", "func_72800_K", "()I"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, HOOKS, "maxYExclusive", "(Lnet/minecraft/world/World;)I", false), new InsnNode(172)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getActualHeight", "func_72940_L", "()I"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, HOOKS, "maxYExclusive", "(Lnet/minecraft/world/World;)I", false), new InsnNode(172)}));
        MethodNode materialAcceleration = FFDHeightTransformer.findMethod(node, "handleMaterialAcceleration", "func_72918_a", "(Lnet/minecraft/util/math/AxisAlignedBB;Lnet/minecraft/block/material/Material;Lnet/minecraft/entity/Entity;)Z");
        int insideMaterialPatched = 0;
        int accelerationPatched = 0;
        if (!externalFluidloggedLight) {
            AbstractInsnNode instruction = materialAcceleration.instructions.getFirst();
            while (instruction != null) {
                AbstractInsnNode next = instruction.getNext();
                if (instruction instanceof MethodInsnNode) {
                    MethodInsnNode call3 = (MethodInsnNode)instruction;
                    if ("net/minecraft/block/Block".equals(call3.owner) && "isEntityInsideMaterial".equals(call3.name) && "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/entity/Entity;DLnet/minecraft/block/material/Material;Z)Ljava/lang/Boolean;".equals(call3.desc)) {
                        materialAcceleration.instructions.insert(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 16), new VarInsnNode(25, 0), new VarInsnNode(25, 12), new VarInsnNode(25, 2), new MethodInsnNode(184, GAMEPLAY_HOOKS, "isEntityInsideWaterloggedMaterial", "(Ljava/lang/Boolean;Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/material/Material;)Ljava/lang/Boolean;", false)}));
                        ++insideMaterialPatched;
                    } else if ("net/minecraft/block/Block".equals(call3.owner) && ("modifyAcceleration".equals(call3.name) || "func_176197_a".equals(call3.name)) && "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/entity/Entity;Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/util/math/Vec3d;".equals(call3.desc)) {
                        materialAcceleration.instructions.insertBefore(instruction, (AbstractInsnNode)new VarInsnNode(25, 2));
                        call3.setOpcode(184);
                        call3.owner = GAMEPLAY_HOOKS;
                        call3.name = "modifyWaterloggedAcceleration";
                        call3.desc = "(Lnet/minecraft/block/Block;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/entity/Entity;Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/block/material/Material;)Lnet/minecraft/util/math/Vec3d;";
                        call3.itf = false;
                        ++accelerationPatched;
                    }
                }
                instruction = next;
            }
        }
        if (externalFluidloggedLight) {
            LOGGER.info("Preserved Fluidlogged API material-collision hooks");
        } else {
            FFDHeightTransformer.require(insideMaterialPatched == 1, "Expected one World material-inside hook, patched " + insideMaterialPatched);
            FFDHeightTransformer.require(accelerationPatched == 2, "Expected two World material-acceleration hooks, patched " + accelerationPatched);
        }
        MethodNode materialInBox = FFDHeightTransformer.findMethod(node, "isMaterialInBB", "func_72875_a", "(Lnet/minecraft/util/math/AxisAlignedBB;Lnet/minecraft/block/material/Material;)Z");
        int materialInBoxPatched = 0;
        if (!externalFluidloggedLight) {
            for (AbstractInsnNode instruction = materialInBox.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
                if (!(instruction instanceof MethodInsnNode)) continue;
                call = (MethodInsnNode)instruction;
                if (!"net/minecraft/block/Block".equals(call.owner) || !"isAABBInsideMaterial".equals(call.name) || !"(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/AxisAlignedBB;Lnet/minecraft/block/material/Material;)Ljava/lang/Boolean;".equals(call.desc)) continue;
                materialInBox.instructions.insert(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 13), new VarInsnNode(25, 0), new VarInsnNode(25, 9), new VarInsnNode(25, 2), new MethodInsnNode(184, GAMEPLAY_HOOKS, "isAABBInsideFluidloggedMaterial", "(Ljava/lang/Boolean;Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/material/Material;)Ljava/lang/Boolean;", false)}));
                ++materialInBoxPatched;
            }
        }
        if (!externalFluidloggedLight) {
            FFDHeightTransformer.require(materialInBoxPatched == 1, "Expected one World material-box hook, patched " + materialInBoxPatched);
        }
        MethodNode neighborChanged = FFDHeightTransformer.findMethod(node, "neighborChanged", "func_190524_a", "(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/Block;Lnet/minecraft/util/math/BlockPos;)V");
        int waterloggedNeighborChanges = 0;
        for (AbstractInsnNode instruction = neighborChanged.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call4 = (MethodInsnNode)instruction;
            if (!"neighborChanged".equals(call4.name) && !"func_189546_a".equals(call4.name) || !"(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;".concat("Lnet/minecraft/block/Block;Lnet/minecraft/util/math/BlockPos;)V").equals(call4.desc)) continue;
            neighborChanged.instructions.insert((AbstractInsnNode)call4, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(184, GAMEPLAY_HOOKS, "handleUniversalWaterloggedNeighborChanged", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)V", false)}));
            ++waterloggedNeighborChanges;
        }
        FFDHeightTransformer.require(waterloggedNeighborChanges == 1, "Expected one World waterlogged-neighbor hook, patched " + waterloggedNeighborChanges);
        FFDHeightTransformer.addPublicBridgeCopy(node, checkLightFor, "ffd$checkLightFor");
        LOGGER.info("Patched World build-height and light bounds");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformDynamicLights(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethodOptional(node, "getLightValue", "getLightValue", "(Lnet/minecraft/block/Block;Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)I");
        if (method == null) {
            return basicClass;
        }
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/block/Block".equals(call.owner) || !"getLightValue".equals(call.name) || !"(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)I".equals(call.desc)) continue;
            method.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 2), new VarInsnNode(25, 3), new MethodInsnNode(184, GAMEPLAY_HOOKS, "getFluidloggedLightValue", "(ILnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)I", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one Dynamic Lights block light value, patched " + patched);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformChunkCache(byte[] basicClass) {
        MethodNode lightFor;
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode constructor = FFDHeightTransformer.findMethod(node, "<init>", "<init>", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/BlockPos;I)V");
        int chunkReads = 0;
        for (AbstractInsnNode instruction : constructor.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"getChunkFromChunkCoords".equals(call.name) && !"func_72964_e".equals(call.name) && !FMLDeobfuscatingRemapper.INSTANCE.mapMethodName(call.owner, "func_72964_e", call.desc).equals(call.name) || !"(II)Lnet/minecraft/world/chunk/Chunk;".equals(call.desc)) continue;
            constructor.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/common/world/modern/ModernGenerationLifecycle", "cachedChunk", "(Lnet/minecraft/world/World;II)Lnet/minecraft/world/chunk/Chunk;", false));
            ++chunkReads;
        }
        FFDHeightTransformer.require(chunkReads == 1, "Expected one ChunkCache chunk acquisition, patched " + chunkReads);
        String worldField = FFDHeightTransformer.findField(node, "Lnet/minecraft/world/World;");
        String chunkArrayField = FFDHeightTransformer.findField(node, "[[Lnet/minecraft/world/chunk/Chunk;");
        List<String> intFields = FFDHeightTransformer.findFields(node, "I");
        FFDHeightTransformer.require(intFields.size() == 2, "Expected two ChunkCache integer fields, found " + intFields.size());
        String chunkXField = intFields.get(0);
        String chunkZField = intFields.get(1);
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getBlockState", "func_180495_p", "(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, worldField, "Lnet/minecraft/world/World;"), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, chunkXField, "I"), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, chunkZField, "I"), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, chunkArrayField, "[[Lnet/minecraft/world/chunk/Chunk;"), new VarInsnNode(25, 1), new MethodInsnNode(184, HOOKS, "getChunkCacheBlockState", "(Lnet/minecraft/world/World;II[[Lnet/minecraft/world/chunk/Chunk;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;", false), new InsnNode(176)}));
        MethodNode lightForExt = FFDHeightTransformer.findMethodOptional(node, "getLightForExt", "func_175629_a", "(Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I");
        if (lightForExt != null) {
            FFDHeightTransformer.replace(lightForExt, FFDHeightTransformer.list(FFDHeightTransformer.loadChunkCacheFields(node.name, worldField, chunkXField, chunkZField, chunkArrayField), new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, HOOKS, "getChunkCacheLightForExt", "(Lnet/minecraft/world/World;II[[Lnet/minecraft/world/chunk/Chunk;Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I", false), new InsnNode(172)}));
            FFDHeightTransformer.addPublicBridgeCopy(node, lightForExt, "ffd$getLightForExt");
        }
        if ((lightFor = FFDHeightTransformer.findMethodOptional(node, "getLightFor", "func_175628_b", "(Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I")) != null) {
            FFDHeightTransformer.replace(lightFor, FFDHeightTransformer.list(FFDHeightTransformer.loadChunkCacheFields(node.name, worldField, chunkXField, chunkZField, chunkArrayField), new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, HOOKS, "getChunkCacheLightFor", "(Lnet/minecraft/world/World;II[[Lnet/minecraft/world/chunk/Chunk;Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I", false), new InsnNode(172)}));
        }
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "isSideSolid", "isSideSolid", "(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing;Z)Z"), FFDHeightTransformer.list(FFDHeightTransformer.loadChunkCacheFields(node.name, worldField, chunkXField, chunkZField, chunkArrayField), new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(21, 3), new MethodInsnNode(184, HOOKS, "isChunkCacheSideSolid", "(Lnet/minecraft/world/World;II[[Lnet/minecraft/world/chunk/Chunk;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/EnumFacing;Z)Z", false), new InsnNode(172)}));
        MethodNode isExtended = new MethodNode(4097, "ffd$isExtended", "()Z", null, null);
        isExtended.instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
        isExtended.instructions.add((AbstractInsnNode)new FieldInsnNode(180, node.name, worldField, "Lnet/minecraft/world/World;"));
        isExtended.instructions.add((AbstractInsnNode)new MethodInsnNode(184, HOOKS, "isExtended", "(Lnet/minecraft/world/World;)Z", false));
        isExtended.instructions.add((AbstractInsnNode)new InsnNode(172));
        node.methods.add(isExtended);
        LOGGER.info("Patched ChunkCache for extended block and light access");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformPlayerChunkMapEntry(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        String changedBlocks = FFDHeightTransformer.findField(node, "[S");
        String chunkField = FFDHeightTransformer.findField(node, "Lnet/minecraft/world/chunk/Chunk;");
        for (FieldNode field : node.fields) {
            if (!changedBlocks.equals(field.name)) continue;
            field.desc = "[I";
        }
        for (MethodNode method : node.methods) {
            AbstractInsnNode instruction = method.instructions.getFirst();
            while (instruction != null) {
                AbstractInsnNode next = instruction.getNext();
                if (instruction instanceof FieldInsnNode) {
                    FieldInsnNode field = (FieldInsnNode)instruction;
                    if (node.name.equals(field.owner) && changedBlocks.equals(field.name)) {
                        field.desc = "[I";
                    }
                } else if (instruction instanceof IntInsnNode && instruction.getOpcode() == 188 && ((IntInsnNode)instruction).operand == 9) {
                    ((IntInsnNode)instruction).operand = 10;
                } else if (instruction.getOpcode() == 53) {
                    method.instructions.set(instruction, (AbstractInsnNode)new InsnNode(46));
                } else if (instruction.getOpcode() == 86) {
                    method.instructions.set(instruction, (AbstractInsnNode)new InsnNode(79));
                } else if (instruction instanceof MethodInsnNode) {
                    MethodInsnNode call = (MethodInsnNode)instruction;
                    if ("java/util/Arrays".equals(call.owner) && "copyOf".equals(call.name) && "([SI)[S".equals(call.desc)) {
                        call.desc = "([II)[I";
                    } else if ("net/minecraft/network/play/server/SPacketMultiBlockChange".equals(call.owner) && "<init>".equals(call.name) && "(I[SLnet/minecraft/world/chunk/Chunk;)V".equals(call.desc)) {
                        call.desc = "(I[ILnet/minecraft/world/chunk/Chunk;)V";
                    }
                }
                instruction = next;
            }
        }
        MethodNode blockChanged = FFDHeightTransformer.findMethod(node, "blockChanged", "func_187265_a", "(III)V");
        FFDHeightTransformer.patchChangedSectionFilter(blockChanged, node.name, chunkField);
        FFDHeightTransformer.patchPackedBlockChange(blockChanged);
        MethodNode update = FFDHeightTransformer.findMethod(node, "update", "func_187280_d", "()V");
        FFDHeightTransformer.patchPackedYReads(update);
        MethodNode provide = FFDHeightTransformer.findMethod(node, "providePlayerChunk", "func_187268_a", "(Z)Z");
        int prepared = 0;
        for (AbstractInsnNode instruction : provide.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/world/gen/ChunkProviderServer".equals(call.owner) || !"provideChunk".equals(call.name) && !"func_186025_d".equals(call.name) || !"(II)Lnet/minecraft/world/chunk/Chunk;".equals(call.desc)) continue;
            provide.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/common/world/modern/ModernGenerationLifecycle", "providePlayerChunk", "(Lnet/minecraft/world/gen/ChunkProviderServer;II)Lnet/minecraft/world/chunk/Chunk;", false));
            ++prepared;
        }
        FFDHeightTransformer.require(prepared == 1, "Expected one player chunk generation call, patched " + prepared);
        LOGGER.info("Patched PlayerChunkMapEntry for signed-height block changes");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformModernPlayerChunkMap(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        String worldField = FFDHeightTransformer.findField(node, "Lnet/minecraft/world/WorldServer;");
        MethodNode tick = FFDHeightTransformer.findMethod(node, "tick", "func_72693_b", "()V");
        MethodNode create = FFDHeightTransformer.findMethod(node, "getOrCreateEntry", "func_187302_c", "(II)Lnet/minecraft/server/management/PlayerChunkMapEntry;");
        ArrayList<String> pendingFields = new ArrayList<String>();
        for (AbstractInsnNode instruction : create.instructions.toArray()) {
            FieldInsnNode field;
            if (!(instruction instanceof FieldInsnNode) || (field = (FieldInsnNode)instruction).getOpcode() != 180 || !"Ljava/util/List;".equals(field.desc) || pendingFields.contains(field.name)) continue;
            pendingFields.add(field.name);
        }
        FFDHeightTransformer.require(pendingFields.size() == 3, "Expected player entry and pending lists");
        tick.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, worldField, "Lnet/minecraft/world/WorldServer;"), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, (String)pendingFields.get(1), "Ljava/util/List;"), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, (String)pendingFields.get(2), "Ljava/util/List;"), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/world/modern/ModernGenerationLifecycle", "beginPlayerTick", "(Lnet/minecraft/world/WorldServer;Ljava/util/List;Ljava/util/List;)V", false)}));
        LOGGER.info("Patched player chunk preparation for the modern generation scheduler");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformMinecraftServer(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode stop = FFDHeightTransformer.findMethod(node, "stopServer", "func_71260_j", "()V");
        stop.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/compat/FFDMekanismQIOCompat", "stopRemainingServices", "(Lnet/minecraft/server/MinecraftServer;)V", false)}));
        MethodNode prepare = FFDHeightTransformer.findMethodOptional(node, "initialWorldChunkLoad", "func_71222_d", "()V");
        if (prepare == null) {
            return FFDHeightTransformer.write(node);
        }
        LabelNode fallback = new LabelNode();
        prepare.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/world/modern/ModernSpawnPreparation", "prepare", "(Lnet/minecraft/server/MinecraftServer;)Z", false), new JumpInsnNode(153, fallback), new InsnNode(177), fallback, new FrameNode(3, 0, null, 0, null)}));
        LOGGER.info("Patched initial world loading for the modern generation scheduler");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformModernStrongholdPreparation(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode spawn = FFDHeightTransformer.findMethod(node, "canSpawnStructureAtCoords", "func_75047_a", "(II)Z");
        MethodNode positions = FFDHeightTransformer.findMethod(node, "generatePositions", "func_189104_c", "()V");
        FieldInsnNode worldField = null;
        for (AbstractInsnNode instruction : positions.instructions.toArray()) {
            FieldInsnNode field;
            if (!(instruction instanceof FieldInsnNode) || (field = (FieldInsnNode)instruction).getOpcode() != 180 || !"Lnet/minecraft/world/World;".equals(field.desc)) continue;
            worldField = field;
            break;
        }
        FFDHeightTransformer.require(worldField != null, "Expected the stronghold world field");
        String checkedField = FFDHeightTransformer.findField(node, "Z");
        String distanceField = FFDHeightTransformer.findField(node, "D");
        String coordinatesField = FFDHeightTransformer.findField(node, "[Lnet/minecraft/util/math/ChunkPos;");
        String spreadField = FFDHeightTransformer.findField(node, "I");
        LabelNode fallback = new LabelNode();
        spawn.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 0), new FieldInsnNode(180, worldField.owner, worldField.name, worldField.desc), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, checkedField, "Z"), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, distanceField, "D"), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, coordinatesField, "[Lnet/minecraft/util/math/ChunkPos;"), new InsnNode(190), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, spreadField, "I"), new VarInsnNode(21, 1), new VarInsnNode(21, 2), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/world/modern/ModernStructurePreparation", "skipStronghold", "(Lnet/minecraft/world/gen/structure/MapGenStronghold;Lnet/minecraft/world/World;ZDIIII)Z", false), new JumpInsnNode(153, fallback), new InsnNode(3), new InsnNode(172), fallback, new FrameNode(3, 0, null, 0, null)}));
        FieldInsnNode structuresField = null;
        MethodInsnNode initialize = null;
        for (AbstractInsnNode instruction : positions.instructions.toArray()) {
            if (instruction instanceof FieldInsnNode) {
                FieldInsnNode field = (FieldInsnNode)instruction;
                if (field.getOpcode() != 180 || !field.desc.contains("Long2ObjectMap")) continue;
                structuresField = field;
                continue;
            }
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"(Lnet/minecraft/world/World;)V".equals(call.desc)) continue;
            initialize = call;
        }
        FFDHeightTransformer.require(structuresField != null && initialize != null, "Expected stronghold saved-position initialization");
        LabelNode originalPositions = new LabelNode();
        positions.instructions.insert((AbstractInsnNode)initialize, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 0), new FieldInsnNode(180, worldField.owner, worldField.name, worldField.desc), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, coordinatesField, "[Lnet/minecraft/util/math/ChunkPos;"), new VarInsnNode(25, 0), new FieldInsnNode(180, structuresField.owner, structuresField.name, structuresField.desc), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, distanceField, "D"), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, spreadField, "I"), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/world/modern/ModernStructurePreparation", "applyPositions", "(Lnet/minecraft/world/gen/structure/MapGenStronghold;Lnet/minecraft/world/World;[Lnet/minecraft/util/math/ChunkPos;Ljava/util/Map;DI)Z", false), new JumpInsnNode(153, originalPositions), new InsnNode(177), originalPositions, new FrameNode(3, 0, null, 0, null)}));
        LOGGER.info("Patched stronghold preparation for the modern generation scheduler");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformNetherProvider(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "createChunkGenerator", "func_186060_c", "()Lnet/minecraft/world/gen/IChunkGenerator;");
        int replaced = 0;
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (instruction.getOpcode() == 187 && instruction instanceof TypeInsnNode && "net/minecraft/world/gen/ChunkGeneratorHell".equals(((TypeInsnNode)instruction).desc)) {
                AbstractInsnNode duplicate = instruction.getNext();
                FFDHeightTransformer.require(duplicate.getOpcode() == 89, "Expected Nether generator constructor duplicate");
                method.instructions.remove(duplicate);
                method.instructions.remove(instruction);
                continue;
            }
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/world/gen/ChunkGeneratorHell".equals(call.owner) || !"<init>".equals(call.name)) continue;
            method.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/common/world/nether/NetherGeneration", "create", "(Lnet/minecraft/world/World;ZJ)Lnet/minecraft/world/gen/IChunkGenerator;", false));
            ++replaced;
        }
        FFDHeightTransformer.require(replaced == 1, "Expected one Nether generator factory, found " + replaced);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformWorldProvider(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        String worldField = FFDHeightTransformer.findField(node, "Lnet/minecraft/world/World;");
        FFDHeightTransformer.patchProviderHeightReturn(FFDHeightTransformer.findMethod(node, "getHeight", "getHeight", "()I"), node.name, worldField);
        FFDHeightTransformer.patchProviderHeightReturn(FFDHeightTransformer.findMethod(node, "getActualHeight", "getActualHeight", "()I"), node.name, worldField);
        MethodNode cloudHeight = FFDHeightTransformer.findMethodOptional(node, "getCloudHeight", "func_76571_f", "()F");
        if (cloudHeight != null) {
            FFDHeightTransformer.patchProviderCloudHeightReturn(cloudHeight, node.name, worldField);
        }
        LOGGER.info("Patched WorldProvider height and optional cloud-height reporting");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformWorldProviderCloudOnly(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        String worldField = FFDHeightTransformer.findField(node, "Lnet/minecraft/world/World;");
        MethodNode cloudHeight = FFDHeightTransformer.findMethodOptional(node, "getCloudHeight", "func_76571_f", "()F");
        if (cloudHeight != null) {
            FFDHeightTransformer.patchProviderCloudHeightReturn(cloudHeight, node.name, worldField);
        }
        LOGGER.info("Delegated WorldProvider height to CaveBiomesAPI and retained cloud-height configuration");
        return FFDHeightTransformer.write(node);
    }

    private static void patchProviderHeightReturn(MethodNode method, String owner, String worldField) {
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 172) continue;
            method.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, owner, worldField, "Lnet/minecraft/world/World;"), new MethodInsnNode(184, HOOKS, "adjustProviderHeight", "(ILnet/minecraft/world/World;)I", false)}));
        }
    }

    private static void patchProviderCloudHeightReturn(MethodNode method, String owner, String worldField) {
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 174) continue;
            method.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, owner, worldField, "Lnet/minecraft/world/World;"), new MethodInsnNode(184, GAMEPLAY_HOOKS, "adjustCloudHeight", "(FLnet/minecraft/world/World;)F", false)}));
        }
    }

    private static byte[] transformWorldServer(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getPendingBlockUpdates", "func_72920_a", "(Lnet/minecraft/world/chunk/Chunk;Z)Ljava/util/List;"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(21, 2), new MethodInsnNode(184, HOOKS, "getPendingBlockUpdates", "(Lnet/minecraft/world/WorldServer;Lnet/minecraft/world/chunk/Chunk;Z)Ljava/util/List;", false), new InsnNode(176)}));
        FFDHeightTransformer.patchWorldServerGameplay(node);
        LOGGER.info("Patched WorldServer pending ticks, sleeping percentage, and lightning behavior");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformWorldServerGameplayOnly(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.patchWorldServerGameplay(node);
        LOGGER.info("Delegated WorldServer height handling to CaveBiomesAPI and retained gameplay rules");
        return FFDHeightTransformer.write(node);
    }

    private static void patchWorldServerGameplay(ClassNode node) {
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "areAllPlayersAsleep", "func_73056_e", "()Z"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "hasEnoughFullySleepingPlayers", "(Lnet/minecraft/world/WorldServer;)Z", false), new InsnNode(172)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "adjustPosToNearbyEntity", "func_175736_a", "(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/BlockPos;"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new InsnNode(2), new MethodInsnNode(184, GAMEPLAY_HOOKS, "findLightningTarget", "(Lnet/minecraft/world/WorldServer;Lnet/minecraft/util/math/BlockPos;I)Lnet/minecraft/util/math/BlockPos;", false), new InsnNode(176)}));
        FFDHeightTransformer.patchLightningRodSkeletonTrap(FFDHeightTransformer.findMethod(node, "updateBlocks", "func_147456_g", "()V"));
        int waterloggedTicks = 0;
        for (MethodNode method : node.methods) {
            for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
                if (!(instruction instanceof MethodInsnNode)) continue;
                MethodInsnNode call = (MethodInsnNode)instruction;
                if (!"net/minecraft/block/Block".equals(call.owner) || !"updateTick".equals(call.name) && !"func_180650_b".equals(call.name) || !"(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;".concat("Lnet/minecraft/block/state/IBlockState;Ljava/util/Random;)V").equals(call.desc)) continue;
                call.setOpcode(184);
                call.owner = GAMEPLAY_HOOKS;
                call.name = "updateBlockTickWithWaterlogging";
                call.desc = "(Lnet/minecraft/block/Block;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;Ljava/util/Random;)V";
                call.itf = false;
                ++waterloggedTicks;
            }
        }
        FFDHeightTransformer.require(waterloggedTicks == 2, "Expected two WorldServer waterlogged tick calls, patched " + waterloggedTicks);
    }

    private static void patchLightningRodSkeletonTrap(MethodNode method) {
        int strikePosLocal = -1;
        AbstractInsnNode skeletonHorseNew = null;
        LabelNode normalLightningLabel = null;
        int lightningBoltNews = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            AbstractInsnNode cursor;
            if (instruction instanceof MethodInsnNode) {
                AbstractInsnNode store;
                MethodInsnNode call = (MethodInsnNode)instruction;
                if (("adjustPosToNearbyEntity".equals(call.name) || "func_175736_a".equals(call.name)) && "(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/BlockPos;".equals(call.desc) && (store = FFDHeightTransformer.nextReal(instruction)) instanceof VarInsnNode && store.getOpcode() == 58) {
                    strikePosLocal = ((VarInsnNode)store).var;
                }
            }
            if (!(instruction instanceof TypeInsnNode) || instruction.getOpcode() != 187) continue;
            String desc = ((TypeInsnNode)instruction).desc;
            if ("net/minecraft/entity/passive/EntitySkeletonHorse".equals(desc)) {
                skeletonHorseNew = instruction;
                continue;
            }
            if (skeletonHorseNew == null || !"net/minecraft/entity/effect/EntityLightningBolt".equals(desc) || ++lightningBoltNews != 2) continue;
            for (cursor = instruction.getPrevious(); cursor != null && !(cursor instanceof LabelNode); cursor = cursor.getPrevious()) {
            }
            normalLightningLabel = (LabelNode)cursor;
            break;
        }
        if (strikePosLocal < 0 || skeletonHorseNew == null || normalLightningLabel == null) {
            throw new IllegalStateException("Missing WorldServer lightning skeleton-trap pattern");
        }
        method.instructions.insertBefore(skeletonHorseNew, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, strikePosLocal), new MethodInsnNode(184, GAMEPLAY_HOOKS, "isLightningRodStrikeTarget", "(Lnet/minecraft/world/WorldServer;Lnet/minecraft/util/math/BlockPos;)Z", false), new JumpInsnNode(154, normalLightningLabel)}));
    }

    private static byte[] transformBiomeCreatureTypeSwitch(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "getSpawnableList", "func_76747_a", "(Lnet/minecraft/entity/EnumCreatureType;)Ljava/util/List;");
        AbstractInsnNode arrayRead = null;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 46) continue;
            AbstractInsnNode ordinal = FFDHeightTransformer.previousReal(instruction);
            AbstractInsnNode branch = FFDHeightTransformer.nextReal(instruction);
            if (!(ordinal instanceof MethodInsnNode) || !"net/minecraft/entity/EnumCreatureType".equals(((MethodInsnNode)ordinal).owner) || !"ordinal".equals(((MethodInsnNode)ordinal).name) || !"()I".equals(((MethodInsnNode)ordinal).desc) || !(branch instanceof TableSwitchInsnNode)) continue;
            TableSwitchInsnNode cases = (TableSwitchInsnNode)branch;
            FFDHeightTransformer.require(cases.min > 0 || cases.max < 0, "Biome creature-type switch must reserve zero for the default branch");
            FFDHeightTransformer.require(arrayRead == null, "Multiple biome creature-type switch array reads");
            arrayRead = instruction;
        }
        FFDHeightTransformer.require(arrayRead != null, "Missing biome creature-type switch array read");
        method.instructions.set(arrayRead, (AbstractInsnNode)new MethodInsnNode(184, GAMEPLAY_HOOKS, "biomeCreatureTypeSwitch", "([II)I", false));
        LOGGER.info("Patched biome spawn lists for late-added creature types");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformWorldEntitySpawner(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        int spawnInitializers = 0;
        for (MethodNode method : node.methods) {
            for (AbstractInsnNode instruction : method.instructions.toArray()) {
                int entityLocal;
                int difficultyLocal;
                int dataLocal;
                MethodInsnNode call;
                if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 182 || !"net/minecraft/entity/EntityLiving".equals(call.owner) || !"onInitialSpawn".equals(call.name) && !"func_180482_a".equals(call.name) || !"(Lnet/minecraft/world/DifficultyInstance;Lnet/minecraft/entity/IEntityLivingData;)Lnet/minecraft/entity/IEntityLivingData;".equals(call.desc)) continue;
                ++method.maxLocals;
                ++method.maxLocals;
                ++method.maxLocals;
                method.instructions.insertBefore((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(58, dataLocal), new VarInsnNode(58, difficultyLocal), new VarInsnNode(58, entityLocal), new VarInsnNode(25, dataLocal), new MethodInsnNode(184, GAMEPLAY_HOOKS, "prepareNaturalSpawnGroupData", "(Lnet/minecraft/entity/IEntityLivingData;)Lnet/minecraft/entity/IEntityLivingData;", false), new VarInsnNode(58, dataLocal), new VarInsnNode(25, entityLocal), new VarInsnNode(25, difficultyLocal), new VarInsnNode(25, dataLocal)}));
                method.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, entityLocal), new InsnNode(95), new MethodInsnNode(184, GAMEPLAY_HOOKS, "finishNaturalSpawn", "(Lnet/minecraft/entity/EntityLiving;Lnet/minecraft/entity/IEntityLivingData;)Lnet/minecraft/entity/IEntityLivingData;", false)}));
                ++spawnInitializers;
            }
        }
        FFDHeightTransformer.require(spawnInitializers == 2, "Expected two natural-spawn group initializers, patched " + spawnInitializers);
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getRandomChunkPosition", "func_180621_a", "(Lnet/minecraft/world/World;II)Lnet/minecraft/util/math/BlockPos;"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(21, 1), new VarInsnNode(21, 2), new MethodInsnNode(184, HOOKS, "getRandomChunkPosition", "(Lnet/minecraft/world/World;II)Lnet/minecraft/util/math/BlockPos;", false), new InsnNode(176)}));
        MethodNode optifineRandomPosition = FFDHeightTransformer.findMethodOptional(node, "getRandomChunkPosition", null, "(Lnet/minecraft/world/World;IILnet/optifine/BlockPosM;)Lnet/optifine/BlockPosM;");
        if (optifineRandomPosition != null) {
            FFDHeightTransformer.prependExtendedWorldBranch(optifineRandomPosition, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0)}), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(21, 1), new VarInsnNode(21, 2), new MethodInsnNode(184, HOOKS, "getRandomChunkPosition", "(Lnet/minecraft/world/World;II)Lnet/minecraft/util/math/BlockPos;", false), new VarInsnNode(58, 4), new VarInsnNode(25, 3), new VarInsnNode(25, 4), new MethodInsnNode(182, "net/minecraft/util/math/BlockPos", "func_177958_n", "()I", false), new VarInsnNode(25, 4), new MethodInsnNode(182, "net/minecraft/util/math/BlockPos", "func_177956_o", "()I", false), new VarInsnNode(25, 4), new MethodInsnNode(182, "net/minecraft/util/math/BlockPos", "func_177952_p", "()I", false), new MethodInsnNode(182, "net/optifine/BlockPosM", "setXyz", "(III)V", false), new VarInsnNode(25, 3), new InsnNode(176)}));
        }
        LOGGER.info("Patched natural-spawn group ages and vertical range{}", (Object)(optifineRandomPosition == null ? "" : " and OptiFine sampler"));
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformEmptyChunk(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getHeightValue", "func_76611_b", "(II)I"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, HOOKS, "minY", "(Lnet/minecraft/world/chunk/Chunk;)I", false), new InsnNode(172)}));
        LOGGER.info("Patched EmptyChunk height floor");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformEntity(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.patchPowderSnowMovement(node);
        FFDHeightTransformer.patchLavaCurrent(node);
        FFDHeightTransformer.patchEntityDoubleConstant(FFDHeightTransformer.findMethod(node, "onEntityUpdate", "func_70030_z", "()V"), -64.0, "outOfWorldThreshold");
        MethodNode prepareSpawn = FFDHeightTransformer.findMethodOptional(node, "preparePlayerToSpawn", "func_70065_x", "()V");
        if (prepareSpawn != null) {
            FFDHeightTransformer.replace(prepareSpawn, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, HOOKS, "prepareEntityToSpawn", "(Lnet/minecraft/entity/Entity;)V", false), new InsnNode(177)}));
        }
        LOGGER.info("Patched Entity void threshold and powder-snow movement");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformEntityGameplayOnly(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.patchPowderSnowMovement(node);
        FFDHeightTransformer.patchLavaCurrent(node);
        LOGGER.info("Patched Entity powder-snow movement while external height core owns bounds");
        return FFDHeightTransformer.write(node);
    }

    private static void patchLavaCurrent(ClassNode node) {
        MethodNode method = FFDHeightTransformer.findMethod(node, "onEntityUpdate", "func_70030_z", "()V");
        int patched = 0;
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"handleWaterMovement".equals(call.name) && !"func_70072_I".equals(call.name) || !"()Z".equals(call.desc)) continue;
            method.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "applyLavaCurrent", "(Lnet/minecraft/entity/Entity;)V", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one entity lava-current hook, patched " + patched);
    }

    private static void patchPowderSnowMovement(ClassNode node) {
        MethodNode move = FFDHeightTransformer.findMethod(node, "move", "func_70091_d", "(Lnet/minecraft/entity/MoverType;DDD)V");
        int climbingSteps = 0;
        int wadingSteps = 0;
        int groundedStepLocal = -1;
        int sneakingSteps = 0;
        for (AbstractInsnNode instruction : move.instructions.toArray()) {
            FieldInsnNode field;
            if (instruction instanceof MethodInsnNode) {
                MethodInsnNode call = (MethodInsnNode)instruction;
                if (("isInWater".equals(call.name) || "func_70090_H".equals(call.name)) && "()Z".equals(call.desc) && FFDHeightTransformer.nextReal((AbstractInsnNode)call) instanceof JumpInsnNode && FFDHeightTransformer.nextReal((AbstractInsnNode)call).getOpcode() == 153) {
                    LabelNode dry = ((JumpInsnNode)FFDHeightTransformer.nextReal((AbstractInsnNode)call)).label;
                    AbstractInsnNode receiver = FFDHeightTransformer.nextReal((AbstractInsnNode)dry);
                    AbstractInsnNode pos = FFDHeightTransformer.nextReal(receiver);
                    AbstractInsnNode load = FFDHeightTransformer.nextReal(pos);
                    if (receiver instanceof VarInsnNode && receiver.getOpcode() == 25 && ((VarInsnNode)receiver).var == 0 && pos instanceof VarInsnNode && pos.getOpcode() == 25 && load instanceof VarInsnNode && load.getOpcode() == 25 && FFDHeightTransformer.nextReal(load) instanceof MethodInsnNode) {
                        MethodInsnNode footstep = (MethodInsnNode)FFDHeightTransformer.nextReal(load);
                        if ("playStepSound".equals(footstep.name) || "func_180429_a".equals(footstep.name)) {
                            AbstractInsnNode beforeWater = FFDHeightTransformer.previousReal((AbstractInsnNode)call);
                            if (groundedStepLocal >= 0 && beforeWater instanceof VarInsnNode && beforeWater.getOpcode() == 25 && ((VarInsnNode)beforeWater).var == 0) {
                                move.instructions.insertBefore(beforeWater, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(21, groundedStepLocal), new VarInsnNode(24, 4), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/vibration/FFDVibrationEvents", "onSneakingMovementStep", "(Lnet/minecraft/entity/Entity;ZD)V", false)}));
                                ++sneakingSteps;
                            }
                            move.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, ((VarInsnNode)load).var), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/entity/FFDHorseSounds", "useSwimSound", "(ZLnet/minecraft/entity/Entity;Lnet/minecraft/block/Block;)Z", false)}));
                            AbstractInsnNode swimExit = FFDHeightTransformer.previousReal((AbstractInsnNode)dry);
                            AbstractInsnNode sound = FFDHeightTransformer.previousReal(swimExit);
                            if (swimExit != null && swimExit.getOpcode() == 167 && sound instanceof MethodInsnNode) {
                                MethodInsnNode play = (MethodInsnNode)sound;
                                if (("playSound".equals(play.name) || "func_184185_a".equals(play.name)) && "(Lnet/minecraft/util/SoundEvent;FF)V".equals(play.desc)) {
                                    move.instructions.insert(sound, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, ((VarInsnNode)pos).var), new MethodInsnNode(184, TRAILS_RULES, "playMuffledWadingStep", "(Lnet/minecraft/entity/Entity;Lnet/minecraft/util/math/BlockPos;)V", false)}));
                                    ++wadingSteps;
                                }
                            }
                        }
                    }
                }
            }
            if (instruction instanceof FieldInsnNode && instruction.getOpcode() == 180) {
                AbstractInsnNode store;
                field = (FieldInsnNode)instruction;
                AbstractInsnNode after = FFDHeightTransformer.nextReal((AbstractInsnNode)field);
                if (node.name.equals(field.owner) && ("stepHeight".equals(field.name) || "field_70138_W".equals(field.name)) && "F".equals(field.desc) && after != null && after.getOpcode() == 11 && (store = FFDHeightTransformer.previousReal(FFDHeightTransformer.previousReal((AbstractInsnNode)field))) instanceof VarInsnNode && store.getOpcode() == 54) {
                    groundedStepLocal = ((VarInsnNode)store).var;
                }
            }
            if (!(instruction instanceof FieldInsnNode) || instruction.getOpcode() != 178) continue;
            field = (FieldInsnNode)instruction;
            if (!"net/minecraft/init/Blocks".equals(field.owner) || !"LADDER".equals(field.name) && !"field_150468_ap".equals(field.name)) continue;
            AbstractInsnNode branch = FFDHeightTransformer.nextReal((AbstractInsnNode)field);
            FFDHeightTransformer.require(branch instanceof JumpInsnNode && branch.getOpcode() == 165, "Unexpected climb step comparison");
            move.instructions.insert((AbstractInsnNode)field, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, GAMEPLAY_HOOKS, "isClimbableStep", "(Lnet/minecraft/block/Block;Lnet/minecraft/block/Block;Lnet/minecraft/entity/Entity;)Z", false)}));
            ((JumpInsnNode)branch).setOpcode(154);
            ++climbingSteps;
        }
        FFDHeightTransformer.require(climbingSteps == 1, "Expected one climb step comparison, patched " + climbingSteps);
        if (wadingSteps != 1) {
            LOGGER.warn("Expected one wading footstep hook, patched {}", (Object)wadingSteps);
        }
        if (sneakingSteps != 1) {
            LOGGER.warn("Expected one sneaking footstep hook, patched {}", (Object)sneakingSteps);
        }
        MethodNode step = FFDHeightTransformer.findMethod(node, "playStepSound", "func_180429_a", "(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/Block;)V");
        LabelNode unlayered = new LabelNode();
        step.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/vibration/FFDVibrationEvents", "onStep", "(Lnet/minecraft/entity/Entity;Lnet/minecraft/util/math/BlockPos;)V", false), new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(184, TRAILS_RULES, "playLayeredStep", "(Lnet/minecraft/entity/Entity;Lnet/minecraft/util/math/BlockPos;)Z", false), new JumpInsnNode(153, unlayered), new InsnNode(177), unlayered, new FrameNode(3, 0, null, 0, null)}));
        for (AbstractInsnNode instruction : step.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"getStepSound".equals(call.name) && !"func_185844_d".equals(call.name)) continue;
            step.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 2), new MethodInsnNode(184, GAMEPLAY_HOOKS, "climbingStepSound", "(Lnet/minecraft/util/SoundEvent;Lnet/minecraft/block/Block;)Lnet/minecraft/util/SoundEvent;", false)}));
        }
        int berryMultiplier = Math.max(move.maxLocals, 8);
        move.maxLocals = berryMultiplier + 2;
        int berryMovement = 0;
        for (AbstractInsnNode instruction : move.instructions.toArray()) {
            FieldInsnNode field;
            if (!(instruction instanceof FieldInsnNode) || (field = (FieldInsnNode)instruction).getOpcode() != 180 || !"isInWeb".equals(field.name) && !"field_70134_J".equals(field.name)) continue;
            move.instructions.insertBefore(FFDHeightTransformer.previousReal((AbstractInsnNode)field), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(184, GAMEPLAY_HOOKS, "consumeSweetBerrySlowdown", "(Lnet/minecraft/entity/Entity;Lnet/minecraft/entity/MoverType;)D", false), new VarInsnNode(57, berryMultiplier), new VarInsnNode(24, 2), new VarInsnNode(24, berryMultiplier), new InsnNode(107), new VarInsnNode(57, 2), new VarInsnNode(24, 4), new VarInsnNode(24, berryMultiplier), new MethodInsnNode(184, GAMEPLAY_HOOKS, "sweetBerryVerticalMultiplier", "(D)D", false), new InsnNode(107), new VarInsnNode(57, 4), new VarInsnNode(24, 6), new VarInsnNode(24, berryMultiplier), new InsnNode(107), new VarInsnNode(57, 6)}));
            ++berryMovement;
        }
        FFDHeightTransformer.require(berryMovement == 1, "Expected one berry movement entry, patched " + berryMovement);
        int multiplierLocal = Math.max(move.maxLocals, 8);
        move.maxLocals = multiplierLocal + 2;
        move.instructions.insertBefore(move.instructions.getFirst(), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(184, GAMEPLAY_HOOKS, "powderSnowHorizontalMovementMultiplier", "(Lnet/minecraft/entity/Entity;Lnet/minecraft/entity/MoverType;)D", false), new VarInsnNode(57, multiplierLocal), new VarInsnNode(24, 2), new VarInsnNode(24, multiplierLocal), new InsnNode(107), new VarInsnNode(57, 2), new VarInsnNode(24, 4), new LdcInsnNode((Object)6.0), new LdcInsnNode((Object)5.0), new VarInsnNode(24, multiplierLocal), new InsnNode(107), new InsnNode(103), new InsnNode(107), new VarInsnNode(57, 4), new VarInsnNode(24, 6), new VarInsnNode(24, multiplierLocal), new InsnNode(107), new VarInsnNode(57, 6), new VarInsnNode(25, 0), new VarInsnNode(24, multiplierLocal), new MethodInsnNode(184, GAMEPLAY_HOOKS, "finishPowderSnowMovement", "(Lnet/minecraft/entity/Entity;D)V", false)}));
    }

    private static byte[] transformMinecart(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.patchEntityDoubleConstant(FFDHeightTransformer.findMethod(node, "onUpdate", "func_70071_h_", "()V"), -64.0, "outOfWorldThreshold");
        LOGGER.info("Patched minecart void threshold");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformRealisticPhysicsChunk(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        String chunkField = FFDHeightTransformer.findField(node, "Lnet/minecraft/world/chunk/Chunk;");
        MethodNode getSection = FFDHeightTransformer.findMethod(node, "getSection", "getSection", "(I)Lxbigellx/realisticphysics/internal/level/chunk/RPChunkSectionAccessor;");
        getSection.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, chunkField, "Lnet/minecraft/world/chunk/Chunk;"), new VarInsnNode(21, 1), new MethodInsnNode(184, HOOKS, "realisticPhysicsStorageIndex", "(Lnet/minecraft/world/chunk/Chunk;I)I", false), new VarInsnNode(54, 1)}));
        MethodNode fromSection = FFDHeightTransformer.findMethod(node, "getSectionIndexFromSectionY", "getSectionIndexFromSectionY", "(I)I");
        FFDHeightTransformer.replace(fromSection, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, chunkField, "Lnet/minecraft/world/chunk/Chunk;"), new VarInsnNode(21, 1), new MethodInsnNode(184, HOOKS, "realisticPhysicsSectionIndex", "(Lnet/minecraft/world/chunk/Chunk;I)I", false), new InsnNode(172)}));
        MethodNode toSection = FFDHeightTransformer.findMethod(node, "getSectionYFromSectionIndex", "getSectionYFromSectionIndex", "(I)I");
        FFDHeightTransformer.replace(toSection, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, chunkField, "Lnet/minecraft/world/chunk/Chunk;"), new VarInsnNode(21, 1), new MethodInsnNode(184, HOOKS, "realisticPhysicsSectionY", "(Lnet/minecraft/world/chunk/Chunk;I)I", false), new InsnNode(172)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getMinSection", "getMinSection", "()I"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, chunkField, "Lnet/minecraft/world/chunk/Chunk;"), new MethodInsnNode(184, HOOKS, "realisticPhysicsMinSection", "(Lnet/minecraft/world/chunk/Chunk;)I", false), new InsnNode(172)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getMaxSection", "getMaxSection", "()I"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, chunkField, "Lnet/minecraft/world/chunk/Chunk;"), new MethodInsnNode(184, HOOKS, "realisticPhysicsMaxSection", "(Lnet/minecraft/world/chunk/Chunk;)I", false), new InsnNode(172)}));
        LOGGER.info("Patched Realistic Physics section coordinate mapping");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformRealisticPhysicsLevel(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        String worldField = FFDHeightTransformer.findField(node, "Lnet/minecraft/world/World;");
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getMinSection", "getMinSection", "()I"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, worldField, "Lnet/minecraft/world/World;"), new MethodInsnNode(184, HOOKS, "realisticPhysicsMinSection", "(Lnet/minecraft/world/World;)I", false), new InsnNode(172)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getMaxSection", "getMaxSection", "()I"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, worldField, "Lnet/minecraft/world/World;"), new MethodInsnNode(184, HOOKS, "realisticPhysicsMaxSection", "(Lnet/minecraft/world/World;)I", false), new InsnNode(172)}));
        MethodNode constructor = FFDHeightTransformer.findMethod(node, "<init>", "<init>", "(Lnet/minecraft/world/World;Lxbigellx/realisticphysics/internal/level/chunk/RPChunkContainer;Lxbigellx/realisticphysics/internal/level/RPLevelPhysics;)V");
        int patched = 0;
        for (AbstractInsnNode instruction = constructor.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            MethodInsnNode height;
            if (!(instruction instanceof MethodInsnNode) || (height = (MethodInsnNode)instruction).getOpcode() != 182 || !"net/minecraft/world/World".equals(height.owner) || !"()I".equals(height.desc) || !"func_72940_L".equals(height.name) && !"getHeight".equals(height.name)) continue;
            AbstractInsnNode loadWorldField = FFDHeightTransformer.previousReal((AbstractInsnNode)height);
            AbstractInsnNode loadSelf = FFDHeightTransformer.previousReal(loadWorldField);
            AbstractInsnNode one = FFDHeightTransformer.nextReal((AbstractInsnNode)height);
            AbstractInsnNode subtract = FFDHeightTransformer.nextReal(one);
            AbstractInsnNode min = FFDHeightTransformer.previousReal(loadSelf);
            if (!(loadWorldField instanceof FieldInsnNode) || loadWorldField.getOpcode() != 180 || !worldField.equals(((FieldInsnNode)loadWorldField).name) || !(loadSelf instanceof VarInsnNode) || loadSelf.getOpcode() != 25 || ((VarInsnNode)loadSelf).var != 0 || min == null || min.getOpcode() != 3 || one == null || one.getOpcode() != 4 || subtract == null || subtract.getOpcode() != 100) continue;
            constructor.instructions.insertBefore(min, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, worldField, "Lnet/minecraft/world/World;"), new MethodInsnNode(184, HOOKS, "realisticPhysicsMinY", "(Lnet/minecraft/world/World;)I", false)}));
            constructor.instructions.remove(min);
            AbstractInsnNode after = subtract.getNext();
            constructor.instructions.insertBefore(loadSelf, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, worldField, "Lnet/minecraft/world/World;"), new MethodInsnNode(184, HOOKS, "realisticPhysicsMaxY", "(Lnet/minecraft/world/World;)I", false)}));
            AbstractInsnNode remove = loadSelf;
            while (remove != after) {
                AbstractInsnNode next = remove.getNext();
                constructor.instructions.remove(remove);
                remove = next;
            }
            ++patched;
            break;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one Realistic Physics dimension height mapping, patched " + patched);
        LOGGER.info("Patched Realistic Physics level and dimension height mapping");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformRealisticPhysicsQueue(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "poll", "poll", "(Lnet/minecraft/entity/player/EntityPlayer;Z)Ljava/lang/Object;");
        AbstractInsnNode start = method.instructions.getFirst();
        AbstractInsnNode end = null;
        for (AbstractInsnNode instruction = start; instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof VarInsnNode) || instruction.getOpcode() != 54 || ((VarInsnNode)instruction).var != 3) continue;
            end = instruction;
            break;
        }
        FFDHeightTransformer.require(end != null, "Missing Realistic Physics player section local");
        AbstractInsnNode after = end.getNext();
        InsnList replacement = FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, HOOKS, "realisticPhysicsPlayerSectionIndex", "(Lnet/minecraft/entity/player/EntityPlayer;)I", false), new VarInsnNode(54, 3)});
        method.instructions.insertBefore(start, replacement);
        AbstractInsnNode instruction = start;
        while (instruction != after) {
            AbstractInsnNode next = instruction.getNext();
            method.instructions.remove(instruction);
            instruction = next;
        }
        LOGGER.info("Patched Realistic Physics player queue priority mapping");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformRealisticPhysicsTask(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "chunkSection", "chunkSection", "()I");
        String levelOwner = "xbigellx/rbp/internal/physics/task/PhysicsTaskBase";
        FFDHeightTransformer.replace(method, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, levelOwner, "level", "Lxbigellx/rbp/internal/level/RBPLevel;"), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, "pos", "Lnet/minecraft/util/math/BlockPos;"), new MethodInsnNode(182, "xbigellx/rbp/internal/level/RBPLevel", "getChunk", "(Lnet/minecraft/util/math/BlockPos;)Lxbigellx/realisticphysics/internal/level/chunk/RPChunkAccessor;", false), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, "pos", "Lnet/minecraft/util/math/BlockPos;"), new MethodInsnNode(185, "xbigellx/realisticphysics/internal/level/chunk/RPChunkAccessor", "getSectionIndex", "(Lnet/minecraft/util/math/BlockPos;)I", true), new InsnNode(172)}));
        LOGGER.info("Patched Realistic Block Physics task section mapping");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformRealisticPhysicsScheduler(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        int patched = 0;
        for (MethodNode method : node.methods) {
            for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
                AbstractInsnNode start;
                MethodInsnNode blockContextCall;
                AbstractInsnNode yStore;
                if (!(instruction instanceof MethodInsnNode)) continue;
                MethodInsnNode yCall = (MethodInsnNode)instruction;
                if (!"net/minecraft/util/math/BlockPos".equals(yCall.owner) || !"()I".equals(yCall.desc) || !"func_177956_o".equals(yCall.name) && !"getY".equals(yCall.name)) continue;
                AbstractInsnNode shift = FFDHeightTransformer.nextReal((AbstractInsnNode)yCall);
                AbstractInsnNode abstractInsnNode = yStore = shift == null ? null : FFDHeightTransformer.nextReal(shift);
                if (shift == null || shift.getOpcode() != 7 || yStore == null || yStore.getOpcode() != 122 || !((yStore = FFDHeightTransformer.nextReal(yStore)) instanceof VarInsnNode) || yStore.getOpcode() != 54) continue;
                AbstractInsnNode sectionYLoad = FFDHeightTransformer.nextReal(yStore);
                AbstractInsnNode loadLevel = FFDHeightTransformer.nextReal(sectionYLoad);
                AbstractInsnNode levelField = FFDHeightTransformer.nextReal(loadLevel);
                AbstractInsnNode minCall = FFDHeightTransformer.nextReal(levelField);
                AbstractInsnNode subtract = FFDHeightTransformer.nextReal(minCall);
                AbstractInsnNode sectionStore = FFDHeightTransformer.nextReal(subtract);
                if (!(sectionYLoad instanceof VarInsnNode) || sectionYLoad.getOpcode() != 21 || ((VarInsnNode)sectionYLoad).var != ((VarInsnNode)yStore).var || !(loadLevel instanceof VarInsnNode) || loadLevel.getOpcode() != 25 || ((VarInsnNode)loadLevel).var != 0 || !(levelField instanceof FieldInsnNode) || levelField.getOpcode() != 180 || !"level".equals(((FieldInsnNode)levelField).name) || !(minCall instanceof MethodInsnNode) || minCall.getOpcode() != 182 || !"getMinSection".equals(((MethodInsnNode)minCall).name) || !"()I".equals(((MethodInsnNode)minCall).desc) || subtract.getOpcode() != 100 || !(sectionStore instanceof VarInsnNode) || sectionStore.getOpcode() != 54) continue;
                AbstractInsnNode blockContextNode = FFDHeightTransformer.previousReal(FFDHeightTransformer.previousReal((AbstractInsnNode)yCall));
                MethodInsnNode methodInsnNode = blockContextCall = blockContextNode instanceof MethodInsnNode ? (MethodInsnNode)blockContextNode : null;
                if (blockContextCall == null || blockContextCall.getOpcode() != 184 || !blockContextCall.name.startsWith("access$000") || !((start = FFDHeightTransformer.previousReal((AbstractInsnNode)blockContextCall)) instanceof VarInsnNode) || start.getOpcode() != 25 || ((VarInsnNode)start).var != 16) continue;
                AbstractInsnNode after = sectionStore.getNext();
                InsnList replacement = FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 16), new MethodInsnNode(184, blockContextCall.owner, blockContextCall.name, blockContextCall.desc, false), new MethodInsnNode(182, "xbigellx/realisticphysics/internal/level/block/RPBlockContext", "pos", "()Lnet/minecraft/util/math/BlockPos;", false), new MethodInsnNode(182, "net/minecraft/util/math/BlockPos", "func_177956_o", "()I", false), new InsnNode(7), new InsnNode(122), new VarInsnNode(54, ((VarInsnNode)yStore).var), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, "level", "Lxbigellx/rbp/internal/level/RBPLevel;"), new VarInsnNode(25, 16), new MethodInsnNode(184, blockContextCall.owner, blockContextCall.name, blockContextCall.desc, false), new MethodInsnNode(182, "xbigellx/realisticphysics/internal/level/block/RPBlockContext", "pos", "()Lnet/minecraft/util/math/BlockPos;", false), new MethodInsnNode(182, "xbigellx/rbp/internal/level/RBPLevel", "getChunk", "(Lnet/minecraft/util/math/BlockPos;)Lxbigellx/realisticphysics/internal/level/chunk/RPChunkAccessor;", false), new VarInsnNode(25, 16), new MethodInsnNode(184, blockContextCall.owner, blockContextCall.name, blockContextCall.desc, false), new MethodInsnNode(182, "xbigellx/realisticphysics/internal/level/block/RPBlockContext", "pos", "()Lnet/minecraft/util/math/BlockPos;", false), new MethodInsnNode(185, "xbigellx/realisticphysics/internal/level/chunk/RPChunkAccessor", "getSectionIndex", "(Lnet/minecraft/util/math/BlockPos;)I", true), new VarInsnNode(54, ((VarInsnNode)sectionStore).var)});
                method.instructions.insertBefore(start, replacement);
                AbstractInsnNode remove = start;
                while (remove != after) {
                    AbstractInsnNode next = remove.getNext();
                    method.instructions.remove(remove);
                    remove = next;
                }
                ++patched;
                break;
            }
            if (patched <= 0) continue;
            break;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one Realistic Block Physics retry section mapping, patched " + patched);
        LOGGER.info("Patched Realistic Block Physics retry section mapping");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformFallingBlock(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "onUpdate", "func_70071_h_", "()V");
        int patchedMin = 0;
        int patchedMax = 0;
        ArrayList<MethodInsnNode> yCalls = new ArrayList<MethodInsnNode>();
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode) || !"net/minecraft/util/math/BlockPos".equals(((MethodInsnNode)instruction).owner) || !"()I".equals(((MethodInsnNode)instruction).desc)) continue;
            yCalls.add((MethodInsnNode)instruction);
        }
        for (MethodInsnNode yCall : yCalls) {
            AbstractInsnNode constant = FFDHeightTransformer.nextReal((AbstractInsnNode)yCall);
            if (constant != null && constant.getOpcode() == 4) {
                method.instructions.insertBefore(constant, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, HOOKS, "fallingBlockMinY", "(Lnet/minecraft/entity/Entity;)I", false)}));
                method.instructions.remove(constant);
                ++patchedMin;
                continue;
            }
            if (!(constant instanceof IntInsnNode) || constant.getOpcode() != 17 || ((IntInsnNode)constant).operand != 256) continue;
            method.instructions.insertBefore(constant, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, HOOKS, "fallingBlockMaxY", "(Lnet/minecraft/entity/Entity;)I", false)}));
            method.instructions.remove(constant);
            ++patchedMax;
        }
        FFDHeightTransformer.require(patchedMin == 1 && patchedMax == 1, "Expected falling-block min/max bounds, patched " + patchedMin + "/" + patchedMax);
        LOGGER.info("Patched falling-block vertical lifetime bounds");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformPlayerMP(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        int patched = 0;
        for (MethodNode method : node.methods) {
            if (!"<init>".equals(method.name)) continue;
            patched += FFDHeightTransformer.patchLoadedEntityDoubleConstant(method, 255.0, "playerSpawnCeiling");
        }
        FFDHeightTransformer.require(patched == 1, "Expected one player spawn ceiling, patched " + patched);
        LOGGER.info("Patched player spawn collision ceiling");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformPlayerList(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode recreate = FFDHeightTransformer.findMethod(node, "recreatePlayerEntity", "func_72368_a", "(Lnet/minecraft/entity/player/EntityPlayerMP;IZ)Lnet/minecraft/entity/player/EntityPlayerMP;");
        int patched = FFDHeightTransformer.patchLoadedEntityDoubleConstant(recreate, 256.0, "playerTransferCeiling");
        FFDHeightTransformer.patchAnchorRespawn(recreate);
        for (MethodNode method : node.methods) {
            if (!"moveToWorld".equals(method.name) || !"(Lnet/minecraft/entity/player/EntityPlayerMP;IZLorg/bukkit/Location;Z)".concat("Lnet/minecraft/entity/player/EntityPlayerMP;").equals(method.desc)) continue;
            patched += FFDHeightTransformer.patchLoadedEntityDoubleConstant(method, 256.0, "playerTransferCeiling");
        }
        FFDHeightTransformer.require(patched == 1 || patched == 2, "Expected one or two player transfer ceilings, patched " + patched);
        LOGGER.info("Patched player transfer collision ceiling");
        return FFDHeightTransformer.write(node);
    }

    private static void patchAnchorRespawn(MethodNode method) {
        String bedHooks = Type.getInternalName(FFDBedHooks.class);
        for (AbstractInsnNode instruction : method.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if ("getBedLocation".equals(call.name) && "(I)Lnet/minecraft/util/math/BlockPos;".equals(call.desc)) {
                InsnList select = new InsnList();
                select.add((AbstractInsnNode)new InsnNode(95));
                select.add((AbstractInsnNode)new InsnNode(90));
                select.add((AbstractInsnNode)new InsnNode(95));
                select.add((AbstractInsnNode)new MethodInsnNode(184, bedHooks, "anchorRespawnDimension", "(Lnet/minecraft/entity/player/EntityPlayerMP;I)I", false));
                select.add((AbstractInsnNode)new InsnNode(89));
                select.add((AbstractInsnNode)new VarInsnNode(54, 2));
                method.instructions.insertBefore((AbstractInsnNode)call, select);
                method.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, bedHooks, "respawnPosition", "(Lnet/minecraft/entity/player/EntityPlayerMP;I)Lnet/minecraft/util/math/BlockPos;", false));
                continue;
            }
            if (("getBedSpawnLocation".equals(call.name) || "func_180467_0".equals(call.name) || "func_180467_a".equals(call.name)) && "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Z)Lnet/minecraft/util/math/BlockPos;".equals(call.desc)) {
                InsnList context = new InsnList();
                context.add((AbstractInsnNode)new VarInsnNode(25, 1));
                context.add((AbstractInsnNode)new VarInsnNode(21, 3));
                method.instructions.insertBefore((AbstractInsnNode)call, context);
                method.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, bedHooks, "findRespawn", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;ZLnet/minecraft/entity/player/EntityPlayerMP;Z)Lnet/minecraft/util/math/BlockPos;", false));
                continue;
            }
            if (!"setLocationAndAngles".equals(call.name) && !"func_70012_b".equals(call.name) || !"(DDDFF)V".equals(call.desc)) continue;
            method.instructions.insertBefore((AbstractInsnNode)call, (AbstractInsnNode)new VarInsnNode(25, 1));
            method.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, bedHooks, "placeRespawn", "(Lnet/minecraft/entity/player/EntityPlayerMP;DDDFFLnet/minecraft/entity/player/EntityPlayerMP;)V", false));
        }
    }

    private static byte[] transformCompassBaseItem(byte[] basicClass) {
        InsnList hook;
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDNetherUpdateTransformer.item(node);
        MethodNode lookup = FFDHeightTransformer.findMethod(node, "getByNameOrId", "func_111206_d", "(Ljava/lang/String;)Lnet/minecraft/item/Item;");
        InsnList normalizeId = new InsnList();
        normalizeId.add((AbstractInsnNode)new VarInsnNode(25, 0));
        normalizeId.add((AbstractInsnNode)new MethodInsnNode(184, "xy177/farmersfuturedelight/common/registry/FFDLegacySmoothStoneSlabMigration", "normalizeItemId", "(Ljava/lang/String;)Ljava/lang/String;", false));
        normalizeId.add((AbstractInsnNode)new VarInsnNode(58, 0));
        lookup.instructions.insert(normalizeId);
        String hooks = Type.getInternalName(FFDLodestoneCompass.class);
        MethodNode name = FFDHeightTransformer.findMethod(node, "getUnlocalizedName", "func_77667_c", "(Lnet/minecraft/item/ItemStack;)Ljava/lang/String;");
        MethodNode foil = FFDHeightTransformer.findMethodOptional(node, "hasEffect", "func_77636_d", "(Lnet/minecraft/item/ItemStack;)Z");
        for (AbstractInsnNode instruction : name.instructions.toArray()) {
            if (instruction.getOpcode() != 176) continue;
            hook = new InsnList();
            hook.add((AbstractInsnNode)new VarInsnNode(25, 1));
            hook.add((AbstractInsnNode)new MethodInsnNode(184, hooks, "name", "(Ljava/lang/String;Lnet/minecraft/item/ItemStack;)Ljava/lang/String;", false));
            name.instructions.insertBefore(instruction, hook);
        }
        if (foil != null) {
            for (AbstractInsnNode instruction : foil.instructions.toArray()) {
                if (instruction.getOpcode() != 172) continue;
                hook = new InsnList();
                hook.add((AbstractInsnNode)new VarInsnNode(25, 1));
                hook.add((AbstractInsnNode)new MethodInsnNode(184, hooks, "foil", "(ZLnet/minecraft/item/ItemStack;)Z", false));
                foil.instructions.insertBefore(instruction, hook);
            }
        }
        MethodNode update = FFDHeightTransformer.findMethod(node, "onUpdate", "func_77663_a", "(Lnet/minecraft/item/ItemStack;Lnet/minecraft/world/World;Lnet/minecraft/entity/Entity;IZ)V");
        InsnList hook2 = new InsnList();
        hook2.add((AbstractInsnNode)new VarInsnNode(25, 1));
        hook2.add((AbstractInsnNode)new VarInsnNode(25, 2));
        hook2.add((AbstractInsnNode)new VarInsnNode(25, 3));
        hook2.add((AbstractInsnNode)new MethodInsnNode(184, hooks, "tick", "(Lnet/minecraft/item/ItemStack;Lnet/minecraft/world/World;Lnet/minecraft/entity/Entity;)V", false));
        update.instructions.insert(hook2);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformTeleporter(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        String worldField = FFDHeightTransformer.findField(node, "Lnet/minecraft/world/WorldServer;");
        MethodNode placeExisting = FFDHeightTransformer.findMethodOptional(node, "findPortal", "findPortal", "(DDDI)Lnet/minecraft/util/math/BlockPos;");
        if (placeExisting == null) {
            placeExisting = FFDHeightTransformer.findMethod(node, "placeInExistingPortal", "func_180620_b", "(Lnet/minecraft/entity/Entity;F)Z");
        }
        FFDHeightTransformer.patchBlockPosLowerBound(placeExisting, node.name, worldField);
        MethodNode makePortal = FFDHeightTransformer.findMethodOptional(node, "createPortal", "createPortal", "(DDDI)Z");
        if (makePortal == null) {
            makePortal = FFDHeightTransformer.findMethod(node, "makePortal", "func_85188_a", "(Lnet/minecraft/entity/Entity;)Z");
        }
        FFDHeightTransformer.patchPortalVerticalSearch(makePortal, node.name, worldField);
        int existingHeightCalls = FFDHeightTransformer.patchPortalSearchHeight(placeExisting);
        int newPortalHeightCalls = FFDHeightTransformer.patchPortalSearchHeight(makePortal);
        FFDHeightTransformer.require(existingHeightCalls == 1 && newPortalHeightCalls == 3, "Unexpected portal height calls: existing=" + existingHeightCalls + ", new=" + newPortalHeightCalls);
        LOGGER.info("Patched portal search for extended lower and dimension-specific upper height");
        return FFDHeightTransformer.write(node);
    }

    private static int patchPortalSearchHeight(MethodNode method) {
        int patched = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            if (instruction instanceof MethodInsnNode) {
                MethodInsnNode call = (MethodInsnNode)instruction;
                if (("getActualHeight".equals(call.name) || "func_72940_L".equals(call.name)) && "()I".equals(call.desc)) {
                    method.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, HOOKS, "portalSearchHeight", "(Lnet/minecraft/world/World;)I", false));
                    ++patched;
                }
            }
            instruction = next;
        }
        return patched;
    }

    private static void patchEntityDoubleConstant(MethodNode method, double value, String hookName) {
        int patched = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            if (instruction instanceof LdcInsnNode && Double.valueOf(value).equals(((LdcInsnNode)instruction).cst)) {
                method.instructions.insert(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, HOOKS, hookName, "(DLnet/minecraft/entity/Entity;)D", false)}));
                ++patched;
            }
            instruction = next;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one " + hookName + " constant, patched " + patched);
    }

    private static int patchLoadedEntityDoubleConstant(MethodNode method, double value, String hookName) {
        int patched = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            if (instruction instanceof LdcInsnNode && Double.valueOf(value).equals(((LdcInsnNode)instruction).cst)) {
                AbstractInsnNode field = FFDHeightTransformer.previousReal(instruction);
                AbstractInsnNode load = FFDHeightTransformer.previousReal(field);
                FFDHeightTransformer.require(field instanceof FieldInsnNode && field.getOpcode() == 180 && load instanceof VarInsnNode && load.getOpcode() == 25, "Missing entity load before " + hookName);
                method.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, ((VarInsnNode)load).var), new MethodInsnNode(184, HOOKS, hookName, "(Lnet/minecraft/entity/Entity;)D", false)}));
                method.instructions.remove(instruction);
                ++patched;
            }
            instruction = next;
        }
        return patched;
    }

    private static byte[] transformMultiBlockPacket(byte[] basicClass) {
        MethodInsnNode call;
        AbstractInsnNode instruction;
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.replaceFrameType(node, "[S", "[I");
        MethodNode constructor = FFDHeightTransformer.findMethod(node, "<init>", "<init>", "(I[SLnet/minecraft/world/chunk/Chunk;)V");
        constructor.desc = "(I[ILnet/minecraft/world/chunk/Chunk;)V";
        MethodInsnNode readVarInt = null;
        MethodInsnNode writeVarInt = null;
        MethodNode read = FFDHeightTransformer.findMethod(node, "readPacketData", "func_148837_a", "(Lnet/minecraft/network/PacketBuffer;)V");
        MethodNode write = FFDHeightTransformer.findMethod(node, "writePacketData", "func_148840_b", "(Lnet/minecraft/network/PacketBuffer;)V");
        for (instruction = read.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            call = (MethodInsnNode)instruction;
            if (!"net/minecraft/network/PacketBuffer".equals(call.owner) || !"readVarInt".equals(call.name) && !"func_150792_a".equals(call.name)) continue;
            readVarInt = call;
            break;
        }
        for (instruction = write.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            call = (MethodInsnNode)instruction;
            if (!"net/minecraft/network/PacketBuffer".equals(call.owner) || !"writeVarInt".equals(call.name) && !"func_150787_b".equals(call.name)) continue;
            writeVarInt = call;
            break;
        }
        FFDHeightTransformer.require(readVarInt != null, "Missing PacketBuffer.readVarInt call");
        FFDHeightTransformer.require(writeVarInt != null, "Missing PacketBuffer.writeVarInt call");
        int arrayLoads = 0;
        int shortReads = 0;
        int shortWrites = 0;
        int constructorCalls = 0;
        int offsetCalls = 0;
        for (MethodNode method : node.methods) {
            AbstractInsnNode instruction2 = method.instructions.getFirst();
            while (instruction2 != null) {
                AbstractInsnNode next = instruction2.getNext();
                if (instruction2.getOpcode() == 53) {
                    method.instructions.set(instruction2, (AbstractInsnNode)new InsnNode(46));
                    ++arrayLoads;
                } else if (instruction2 instanceof MethodInsnNode) {
                    MethodInsnNode call2 = (MethodInsnNode)instruction2;
                    if ("net/minecraft/network/PacketBuffer".equals(call2.owner) && "()S".equals(call2.desc)) {
                        call2.name = readVarInt.name;
                        call2.desc = readVarInt.desc;
                        ++shortReads;
                    } else if ("net/minecraft/network/PacketBuffer".equals(call2.owner) && "(I)Lio/netty/buffer/ByteBuf;".equals(call2.desc) && ("writeShort".equals(call2.name) || "writeShort".equals(call2.name))) {
                        call2.name = writeVarInt.name;
                        call2.desc = writeVarInt.desc;
                        ++shortWrites;
                    }
                    if ("net/minecraft/network/play/server/SPacketMultiBlockChange$BlockUpdateData".equals(call2.owner) && "<init>".equals(call2.name) && call2.desc.contains(";S")) {
                        call2.desc = call2.desc.replace(";S", ";I");
                        ++constructorCalls;
                    } else if ("net/minecraft/network/play/server/SPacketMultiBlockChange$BlockUpdateData".equals(call2.owner) && "()S".equals(call2.desc)) {
                        call2.desc = "()I";
                        ++offsetCalls;
                    }
                }
                instruction2 = next;
            }
        }
        FFDHeightTransformer.require(arrayLoads == 1, "Expected one multi-block short array load, patched " + arrayLoads);
        FFDHeightTransformer.require(shortReads == 1, "Expected one multi-block short read, patched " + shortReads);
        FFDHeightTransformer.require(shortWrites == 1, "Expected one multi-block short write, patched " + shortWrites);
        FFDHeightTransformer.require(constructorCalls == 2, "Expected two multi-block data constructors, patched " + constructorCalls);
        FFDHeightTransformer.require(offsetCalls == 1, "Expected one multi-block offset getter, patched " + offsetCalls);
        LOGGER.info("Patched multi-block packet to VarInt offsets");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformMultiBlockData(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        String offsetField = FFDHeightTransformer.findField(node, "S");
        for (Object field : node.fields) {
            if (!offsetField.equals(((FieldNode)field).name)) continue;
            ((FieldNode)field).desc = "I";
        }
        int constructors = 0;
        for (MethodNode method : node.methods) {
            if ("<init>".equals(method.name) && method.desc.contains(";S")) {
                method.desc = method.desc.replace(";S", ";I");
                ++constructors;
            } else if (("getOffset".equals(method.name) || "func_180089_b".equals(method.name)) && "()S".equals(method.desc)) {
                method.desc = "()I";
            }
            for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
                if (!(instruction instanceof FieldInsnNode)) continue;
                FieldInsnNode field = (FieldInsnNode)instruction;
                if (!node.name.equals(field.owner) || !offsetField.equals(field.name)) continue;
                field.desc = "I";
            }
        }
        FFDHeightTransformer.require(constructors == 2, "Expected two BlockUpdateData constructors, patched " + constructors);
        MethodNode getPos = FFDHeightTransformer.findMethod(node, "getPos", "func_180090_a", "()Lnet/minecraft/util/math/BlockPos;");
        int offsetReads = 0;
        int yReads = 0;
        AbstractInsnNode instruction = getPos.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = FFDHeightTransformer.nextReal(instruction);
            if (instruction instanceof FieldInsnNode) {
                FieldInsnNode field = (FieldInsnNode)instruction;
                if (node.name.equals(field.owner) && offsetField.equals(field.name) && ++offsetReads == 2 && next instanceof IntInsnNode && next.getOpcode() == 17 && ((IntInsnNode)next).operand == 255 && FFDHeightTransformer.nextReal(next) != null && FFDHeightTransformer.nextReal(next).getOpcode() == 126) {
                    AbstractInsnNode and = FFDHeightTransformer.nextReal(next);
                    AbstractInsnNode after = and.getNext();
                    getPos.instructions.insert(instruction, (AbstractInsnNode)new MethodInsnNode(184, HOOKS, "unpackLocalBlockY", "(I)I", false));
                    getPos.instructions.remove(and);
                    getPos.instructions.remove(next);
                    ++yReads;
                    instruction = after;
                    continue;
                }
            }
            instruction = instruction.getNext();
        }
        FFDHeightTransformer.require(yReads == 1, "Expected one BlockUpdateData Y decode, patched " + yReads);
        LOGGER.info("Patched BlockUpdateData for signed 12-bit Y");
        return FFDHeightTransformer.write(node);
    }

    private static void patchChangedSectionFilter(MethodNode method, String owner, String chunkField) {
        int patched = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode after;
            AbstractInsnNode shift = instruction.getNext();
            AbstractInsnNode abstractInsnNode = after = shift == null ? null : shift.getNext();
            if (instruction.getOpcode() == 7 && shift != null && shift.getOpcode() == 122 && after != null && after.getOpcode() == 120) {
                InsnList replacement = FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, owner, chunkField, "Lnet/minecraft/world/chunk/Chunk;"), new MethodInsnNode(184, HOOKS, "storageIndexForChunk", "(ILnet/minecraft/world/chunk/Chunk;)I", false)});
                method.instructions.insertBefore(instruction, replacement);
                method.instructions.remove(shift);
                method.instructions.remove(instruction);
                ++patched;
                instruction = after;
                continue;
            }
            instruction = instruction.getNext();
        }
        FFDHeightTransformer.require(patched == 1, "Expected one changed-section mapping, patched " + patched);
    }

    private static void patchPackedBlockChange(MethodNode method) {
        AbstractInsnNode end = null;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 147) continue;
            end = instruction;
            break;
        }
        FFDHeightTransformer.require(end != null, "Missing packed block-change I2S");
        AbstractInsnNode start = end;
        for (int i = 0; !(i >= 20 || start == null || start instanceof VarInsnNode && start.getOpcode() == 21 && ((VarInsnNode)start).var == 1); start = start.getPrevious(), ++i) {
        }
        FFDHeightTransformer.require(start != null && start.getOpcode() == 21, "Missing packed block-change expression start");
        method.instructions.insertBefore(start, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(21, 1), new VarInsnNode(21, 2), new VarInsnNode(21, 3), new MethodInsnNode(184, HOOKS, "packLocalBlockChange", "(III)I", false)}));
        AbstractInsnNode cursor = start;
        while (cursor != null) {
            AbstractInsnNode next = cursor.getNext();
            method.instructions.remove(cursor);
            if (cursor == end) break;
            cursor = next;
        }
    }

    private static void patchPackedYReads(MethodNode method) {
        int patched = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode mask = FFDHeightTransformer.nextReal(instruction);
            AbstractInsnNode and = FFDHeightTransformer.nextReal(mask);
            if (instruction.getOpcode() == 46 && mask instanceof IntInsnNode && mask.getOpcode() == 17 && ((IntInsnNode)mask).operand == 255 && and != null && and.getOpcode() == 126) {
                method.instructions.insert(instruction, (AbstractInsnNode)new MethodInsnNode(184, HOOKS, "unpackLocalBlockY", "(I)I", false));
                AbstractInsnNode after = and.getNext();
                method.instructions.remove(and);
                method.instructions.remove(mask);
                ++patched;
                instruction = after;
                continue;
            }
            instruction = instruction.getNext();
        }
        FFDHeightTransformer.require(patched == 2 || patched == 3, "Expected two or three PlayerChunkMapEntry Y decodes, patched " + patched);
    }

    private static byte[] transformChunk(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode setState = FFDHeightTransformer.findMethod(node, "setBlockState", "func_177436_a", "(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;)Lnet/minecraft/block/state/IBlockState;");
        for (AbstractInsnNode instruction = setState.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 176) continue;
            setState.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/fluid/FFDStoredFluidStates", "changed", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/chunk/Chunk;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;)Lnet/minecraft/block/state/IBlockState;", false)}));
        }
        FFDHeightTransformer.patchChunkConstructor(node);
        MethodNode precipitationHeight = FFDHeightTransformer.findMethod(node, "getPrecipitationHeight", "func_177440_h", "(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/BlockPos;");
        String precipitationField = FFDHeightTransformer.findReferencedField(precipitationHeight, node.name, "[I");
        MethodNode resetRelight = FFDHeightTransformer.findMethod(node, "resetRelightChecks", "func_76613_n", "()V");
        String queuedLightChecksField = FFDHeightTransformer.findReferencedField(resetRelight, node.name, "I");
        FFDHeightTransformer.patchInitialRelightCheckCount(node, queuedLightChecksField);
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getTopFilledSegment", "func_76625_h", "()I"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, HOOKS, "getTopFilledSegment", "(Lnet/minecraft/world/chunk/Chunk;)I", false), new InsnNode(172)}));
        MethodNode clientHeightMap = FFDHeightTransformer.findMethodOptional(node, "generateHeightMap", "func_76590_a", "()V");
        if (clientHeightMap != null) {
            FFDHeightTransformer.replace(clientHeightMap, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, precipitationField, "[I"), new MethodInsnNode(184, HOOKS, "generateHeightMap", "(Lnet/minecraft/world/chunk/Chunk;[I)V", false), new InsnNode(177)}));
        }
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "generateSkylightMap", "func_76603_b", "()V"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, precipitationField, "[I"), new MethodInsnNode(184, HOOKS, "generateSkylightMap", "(Lnet/minecraft/world/chunk/Chunk;[I)V", false), new InsnNode(177)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "relightBlock", "func_76615_h", "(III)V"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(21, 1), new VarInsnNode(21, 2), new VarInsnNode(21, 3), new MethodInsnNode(184, HOOKS, "relightBlock", "(Lnet/minecraft/world/chunk/Chunk;III)V", false), new InsnNode(177)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getBlockState", "func_186032_a", "(III)Lnet/minecraft/block/state/IBlockState;"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(21, 1), new VarInsnNode(21, 2), new VarInsnNode(21, 3), new MethodInsnNode(184, HOOKS, "getBlockState", "(Lnet/minecraft/world/chunk/Chunk;III)Lnet/minecraft/block/state/IBlockState;", false), new InsnNode(176)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getLightFor", "func_177413_a", "(Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new MethodInsnNode(184, HOOKS, "getLightFor", "(Lnet/minecraft/world/chunk/Chunk;Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;)I", false), new InsnNode(172)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "setLightFor", "func_177431_a", "(Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;I)V"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(21, 3), new MethodInsnNode(184, HOOKS, "setLightFor", "(Lnet/minecraft/world/chunk/Chunk;Lnet/minecraft/world/EnumSkyBlock;Lnet/minecraft/util/math/BlockPos;I)V", false), new InsnNode(177)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getLightSubtracted", "func_177443_a", "(Lnet/minecraft/util/math/BlockPos;I)I"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(21, 2), new MethodInsnNode(184, HOOKS, "getLightSubtracted", "(Lnet/minecraft/world/chunk/Chunk;Lnet/minecraft/util/math/BlockPos;I)I", false), new InsnNode(172)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getLastExtendedBlockStorage", "func_186031_y", "()Lnet/minecraft/world/chunk/storage/ExtendedBlockStorage;"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, HOOKS, "getTopStorage", "(Lnet/minecraft/world/chunk/Chunk;)Lnet/minecraft/world/chunk/storage/ExtendedBlockStorage;", false), new InsnNode(176)}));
        FFDHeightTransformer.replace(precipitationHeight, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, precipitationField, "[I"), new VarInsnNode(25, 1), new MethodInsnNode(184, HOOKS, "getPrecipitationHeight", "(Lnet/minecraft/world/chunk/Chunk;[ILnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/BlockPos;", false), new InsnNode(176)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "isEmptyBetween", "func_76606_c", "(II)Z"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(21, 1), new VarInsnNode(21, 2), new MethodInsnNode(184, HOOKS, "isEmptyBetween", "(Lnet/minecraft/world/chunk/Chunk;II)Z", false), new InsnNode(172)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "enqueueRelightChecks", "func_76594_o", "()V"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 0), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, queuedLightChecksField, "I"), new MethodInsnNode(184, HOOKS, "enqueueRelightChecks", "(Lnet/minecraft/world/chunk/Chunk;I)I", false), new FieldInsnNode(181, node.name, queuedLightChecksField, "I"), new InsnNode(177)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "checkLight", "func_150811_f", "(II)Z"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(21, 1), new VarInsnNode(21, 2), new MethodInsnNode(184, HOOKS, "checkChunkColumnLight", "(Lnet/minecraft/world/chunk/Chunk;II)Z", false), new InsnNode(172)}));
        FFDHeightTransformer.patchChunkEntitySections(node);
        FFDHeightTransformer.patchChunkPacketRead(node);
        FFDHeightTransformer.patchStorageCoordinateIndices(node);
        FFDHeightTransformer.patchLegacyWorldGeneratorHeight(node);
        MethodNode initialLight = FFDHeightTransformer.findMethod(node, "checkLight", "func_150809_p", "()V");
        FFDHeightTransformer.addPublicBridgeCopy(node, initialLight, "ffd$checkLight");
        node.interfaces.add("xy177/farmersfuturedelight/core/FFDChunkLightingAccess");
        FFDHeightTransformer.replace(initialLight, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/world/modern/ModernChunkLighting", "checkInitial", "(Lnet/minecraft/world/chunk/Chunk;)V", false), new InsnNode(177)}));
        FFDHeightTransformer.addPublicBridgeCopy(node, FFDHeightTransformer.findMethod(node, "recheckGaps", "func_150803_c", "(Z)V"), "ffd$recheckGaps");
        LOGGER.info("Patched Chunk section storage, height maps, precipitation, relighting and legacy worldgen height");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformChunkLegacyWorldgenOnly(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.patchLegacyWorldGeneratorHeight(node);
        LOGGER.info("Delegating chunk height storage to Depths Update while retaining the 0..255 Forge worldgen bridge");
        return FFDHeightTransformer.write(node);
    }

    private static void patchLegacyWorldGeneratorHeight(ClassNode node) {
        String descriptor = "(IILnet/minecraft/world/World;Lnet/minecraft/world/gen/IChunkGenerator;Lnet/minecraft/world/chunk/IChunkProvider;)V";
        int patched = 0;
        int alreadyBridged = 0;
        for (MethodNode method : node.methods) {
            for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
                if (!(instruction instanceof MethodInsnNode)) continue;
                MethodInsnNode call = (MethodInsnNode)instruction;
                if (call.getOpcode() == 184 && HOOKS.equals(call.owner) && "generateLegacyWorld".equals(call.name) && descriptor.equals(call.desc)) {
                    ++alreadyBridged;
                    continue;
                }
                if (call.getOpcode() != 184 || !"net/minecraftforge/fml/common/registry/GameRegistry".equals(call.owner) || !"generateWorld".equals(call.name) || !descriptor.equals(call.desc)) continue;
                call.owner = HOOKS;
                call.name = "generateLegacyWorld";
                call.itf = false;
                ++patched;
            }
        }
        FFDHeightTransformer.require(patched + alreadyBridged <= 1, "Expected at most one Forge world-generator bridge in Chunk, found " + (patched + alreadyBridged));
        if (patched == 1) {
            LOGGER.info("Patched legacy worldgen bridge for Depths Update");
        } else if (alreadyBridged > 0) {
            LOGGER.info("Preserved existing legacy worldgen bridge for Depths Update");
        } else {
            LOGGER.warn("Skipped legacy worldgen bridge for Depths Update because the Chunk class has no canonical Forge world-generator call");
        }
    }

    private static byte[] transformViewFrustum(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        String worldField = FFDHeightTransformer.findField(node, "Lnet/minecraft/world/World;");
        FFDHeightTransformer.patchViewFrustumCount(node, worldField);
        FFDHeightTransformer.patchViewFrustumYPositions(node, worldField);
        FFDHeightTransformer.patchViewFrustumSectionLookup(node, worldField);
        FFDHeightTransformer.addViewFrustumAccessBridge(node);
        LOGGER.info("Patched ViewFrustum for 24 render sections");
        return FFDHeightTransformer.write(node);
    }

    private static void addViewFrustumAccessBridge(ClassNode node) {
        if (!node.interfaces.contains(VIEW_FRUSTUM_ACCESS)) {
            node.interfaces.add(VIEW_FRUSTUM_ACCESS);
        }
        MethodNode target = FFDHeightTransformer.findMethod(node, "getRenderChunk", "func_178161_a", "(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/client/renderer/chunk/RenderChunk;");
        MethodNode bridge = new MethodNode(4097, "ffd$getRenderChunk", "(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/client/renderer/chunk/RenderChunk;", null, null);
        bridge.instructions.add(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new MethodInsnNode(182, node.name, target.name, target.desc, false), new InsnNode(176)}));
        node.methods.add(bridge);
    }

    private static byte[] transformRenderGlobal(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.addRenderGlobalAccessBridge(node);
        MethodNode renderEntities = FFDHeightTransformer.findMethod(node, "renderEntities", "func_180446_a", "(Lnet/minecraft/entity/Entity;Lnet/minecraft/client/renderer/culling/ICamera;F)V");
        FFDHeightTransformer.patchRenderGlobalEntitySection(renderEntities);
        MethodNode getOffset = FFDHeightTransformer.findMethodOptional(node, "getRenderChunkOffset", "func_181562_a", "(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/client/renderer/chunk/RenderChunk;Lnet/minecraft/util/EnumFacing;)Lnet/minecraft/client/renderer/chunk/RenderChunk;");
        String worldField = FFDHeightTransformer.findField(node, "Lnet/minecraft/client/multiplayer/WorldClient;");
        String viewFrustumField = FFDHeightTransformer.findField(node, "Lnet/minecraft/client/renderer/ViewFrustum;");
        if (getOffset != null) {
            String renderDistanceField = FFDHeightTransformer.findReferencedField(getOffset, node.name, "I");
            FFDHeightTransformer.replace(getOffset, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, worldField, "Lnet/minecraft/client/multiplayer/WorldClient;"), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, viewFrustumField, "Lnet/minecraft/client/renderer/ViewFrustum;"), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, renderDistanceField, "I"), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(25, 3), new MethodInsnNode(184, CLIENT_HOOKS, "getRenderChunkOffset", "(Lnet/minecraft/world/World;Lnet/minecraft/client/renderer/ViewFrustum;ILnet/minecraft/util/math/BlockPos;Lnet/minecraft/client/renderer/chunk/RenderChunk;Lnet/minecraft/util/EnumFacing;)Lnet/minecraft/client/renderer/chunk/RenderChunk;", false), new InsnNode(176)}));
        } else {
            MethodNode optifineOffset = FFDHeightTransformer.findMethodOptional(node, "getRenderChunkOffset", null, "(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/client/renderer/chunk/RenderChunk;Lnet/minecraft/util/EnumFacing;ZI)Lnet/minecraft/client/renderer/chunk/RenderChunk;");
            FFDHeightTransformer.require(optifineOffset != null, "Missing vanilla and OptiFine RenderGlobal getRenderChunkOffset methods");
            FFDHeightTransformer.patchOptiFineRenderGlobalMaxChunkY(node, worldField);
            LOGGER.info("Preserving OptiFine RenderGlobal neighbor lookup; its height ceiling is patched in setupTerrain");
        }
        MethodNode markRange = FFDHeightTransformer.findMethod(node, "markBlockRangeForRenderUpdate", "func_147585_a", "(IIIIII)V");
        FFDHeightTransformer.replace(markRange, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, worldField, "Lnet/minecraft/client/multiplayer/WorldClient;"), new VarInsnNode(25, 0), new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, viewFrustumField, "Lnet/minecraft/client/renderer/ViewFrustum;"), new VarInsnNode(21, 1), new VarInsnNode(21, 2), new VarInsnNode(21, 3), new VarInsnNode(21, 4), new VarInsnNode(21, 5), new VarInsnNode(21, 6), new MethodInsnNode(184, CLIENT_HOOKS, "markBlockRangeForRenderUpdate", "(Lnet/minecraft/world/World;Lnet/minecraft/client/renderer/RenderGlobal;Lnet/minecraft/client/renderer/ViewFrustum;IIIIII)V", false), new InsnNode(177)}));
        FFDHeightTransformer.patchRenderGlobalEntityHeightBounds(renderEntities, node.name, worldField);
        FFDHeightTransformer.patchRenderGlobalFallbackLayers(node, worldField);
        FFDHeightTransformer.patchWorldBorderHeight(node, worldField);
        MethodNode playEvent = FFDHeightTransformer.findMethod(node, "playEvent", "func_180439_a", "(Lnet/minecraft/entity/player/EntityPlayer;ILnet/minecraft/util/math/BlockPos;I)V");
        LabelNode vanillaPlayEvent = new LabelNode();
        playEvent.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(21, 2), new VarInsnNode(25, 3), new VarInsnNode(21, 4), new MethodInsnNode(184, COMPOSTER_HOOKS, "handleWorldEvent", "(Lnet/minecraft/entity/player/EntityPlayer;ILnet/minecraft/util/math/BlockPos;I)Z", false), new JumpInsnNode(153, vanillaPlayEvent), new InsnNode(177), vanillaPlayEvent, new FrameNode(3, 0, null, 0, null)}));
        int decodedDestroyStates = 0;
        int destroyParticles = 0;
        for (AbstractInsnNode instruction = playEvent.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if ("net/minecraft/block/Block".equals(call.owner) && ("getStateFromMeta".equals(call.name) || "func_176203_a".equals(call.name)) && "(I)Lnet/minecraft/block/state/IBlockState;".equals(call.desc)) {
                playEvent.instructions.insertBefore((AbstractInsnNode)call, (AbstractInsnNode)new VarInsnNode(21, 4));
                call.setOpcode(184);
                call.owner = CLIENT_HOOKS;
                call.name = "waterloggedDestroyParticleState";
                call.desc = "(Lnet/minecraft/block/Block;II)Lnet/minecraft/block/state/IBlockState;";
                call.itf = false;
                ++decodedDestroyStates;
                continue;
            }
            if (!"net/minecraft/client/particle/ParticleManager".equals(call.owner) || !"addBlockDestroyEffects".equals(call.name) && !"func_180533_a".equals(call.name) || !"(Lnet/minecraft/util/math/BlockPos;".concat("Lnet/minecraft/block/state/IBlockState;)V").equals(call.desc)) continue;
            playEvent.instructions.insertBefore((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(21, 4), new MethodInsnNode(184, CLIENT_HOOKS, "waterloggedDestroyParticleState", "(Lnet/minecraft/block/state/IBlockState;I)Lnet/minecraft/block/state/IBlockState;", false)}));
            ++destroyParticles;
        }
        FFDHeightTransformer.require(decodedDestroyStates == 1, "Expected one RenderGlobal destroy-particle decode, patched " + decodedDestroyStates);
        FFDHeightTransformer.require(destroyParticles == 1, "Expected one RenderGlobal destroy-particle state, patched " + destroyParticles);
        LOGGER.info("Patched RenderGlobal entity sections, traversal, invalidation, borders, and waterlogged particles");
        return FFDHeightTransformer.write(node);
    }

    private static void patchOptiFineRenderGlobalMaxChunkY(ClassNode node, String worldField) {
        AbstractInsnNode store;
        MethodNode setupTerrain = FFDHeightTransformer.findMethod(node, "setupTerrain", "func_174970_a", "(Lnet/minecraft/entity/Entity;DLnet/minecraft/client/renderer/culling/ICamera;IZ)V");
        MethodInsnNode dynamic = null;
        VarInsnNode dynamicStore = null;
        for (AbstractInsnNode instruction = setupTerrain.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            MethodInsnNode call;
            if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 184 || !"net/optifine/render/ChunkVisibility".equals(call.owner) || !"getMaxChunkY".equals(call.name) || !"(Lnet/minecraft/world/World;Lnet/minecraft/entity/Entity;I)I".equals(call.desc)) continue;
            FFDHeightTransformer.require(dynamic == null, "Multiple OptiFine dynamic chunk-height calls");
            store = FFDHeightTransformer.nextReal((AbstractInsnNode)call);
            FFDHeightTransformer.require(store instanceof VarInsnNode && store.getOpcode() == 54, "Missing OptiFine dynamic chunk-height local");
            dynamic = call;
            dynamicStore = (VarInsnNode)store;
        }
        FFDHeightTransformer.require(dynamic != null && dynamicStore != null, "Missing OptiFine dynamic chunk-height call");
        AbstractInsnNode defaultHeight = null;
        for (AbstractInsnNode instruction = setupTerrain.instructions.getFirst(); instruction != dynamic; instruction = instruction.getNext()) {
            if (!FFDHeightTransformer.isIntConstant(instruction, 256) || !((store = FFDHeightTransformer.nextReal(instruction)) instanceof VarInsnNode) || store.getOpcode() != 54 || ((VarInsnNode)store).var != dynamicStore.var) continue;
            FFDHeightTransformer.require(defaultHeight == null, "Multiple OptiFine default chunk heights");
            defaultHeight = instruction;
        }
        FFDHeightTransformer.require(defaultHeight != null, "Missing OptiFine default chunk height");
        setupTerrain.instructions.insert(defaultHeight, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, worldField, "Lnet/minecraft/client/multiplayer/WorldClient;"), new MethodInsnNode(184, CLIENT_HOOKS, "optiFineDefaultMaxChunkY", "(ILnet/minecraft/world/World;)I", false)}));
        setupTerrain.instructions.insert((AbstractInsnNode)dynamic, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, worldField, "Lnet/minecraft/client/multiplayer/WorldClient;"), new MethodInsnNode(184, CLIENT_HOOKS, "optiFineDynamicMaxChunkY", "(ILnet/minecraft/world/World;)I", false)}));
    }

    private static void addRenderGlobalAccessBridge(ClassNode node) {
        if (!node.interfaces.contains(RENDER_GLOBAL_ACCESS)) {
            node.interfaces.add(RENDER_GLOBAL_ACCESS);
        }
        MethodNode target = FFDHeightTransformer.findMethod(node, "markBlocksForUpdate", "func_184385_a", "(IIIIIIZ)V");
        FFDHeightTransformer.require(FFDHeightTransformer.findMethodOptional(node, "ffd$markBlocksForUpdate", "ffd$markBlocksForUpdate", target.desc) == null, "Duplicate RenderGlobal block-update bridge");
        MethodNode bridge = new MethodNode(327680, 4097, "ffd$markBlocksForUpdate", target.desc, null, null);
        bridge.instructions.add((AbstractInsnNode)new VarInsnNode(25, 0));
        for (int local = 1; local <= 7; ++local) {
            bridge.instructions.add((AbstractInsnNode)new VarInsnNode(21, local));
        }
        bridge.instructions.add((AbstractInsnNode)new MethodInsnNode(183, node.name, target.name, target.desc, false));
        bridge.instructions.add((AbstractInsnNode)new InsnNode(177));
        node.methods.add(bridge);
    }

    private static byte[] transformMinecraftClient(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode use = FFDHeightTransformer.findMethod(node, "rightClickMouse", "func_147121_ag", "()V");
        String itemUse = "xy177/farmersfuturedelight/client/ClientEventHandler";
        for (AbstractInsnNode instruction : use.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if ((call.name.equals("processRightClick") || call.name.equals("func_187101_a")) && call.owner.equals("net/minecraft/client/multiplayer/PlayerControllerMP")) {
                use.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, itemUse, "useItemInAir", "(L" + call.owner + ";" + call.desc.substring(1), false));
                continue;
            }
            if ((call.name.equals("resetEquippedProgress") || call.name.equals("func_187460_a")) && call.owner.equals("net/minecraft/client/renderer/ItemRenderer")) {
                use.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, itemUse, "resetRightClickEquipProgress", "(L" + call.owner + ";" + call.desc.substring(1), false));
                continue;
            }
            if (!call.name.equals("swingArm") && !call.name.equals("func_184609_a") || !call.owner.equals("net/minecraft/client/entity/EntityPlayerSP")) continue;
            use.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, itemUse, "swingRightClick", "(L" + call.owner + ";" + call.desc.substring(1), false));
        }
        String gameModeSwitcher = "xy177/farmersfuturedelight/client/FFDGameModeSwitcher";
        MethodNode debugKey = FFDHeightTransformer.findMethod(node, "processKeyF3", "func_184122_c", "(I)Z");
        LabelNode originalDebugKey = new LabelNode();
        debugKey.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(21, 1), new MethodInsnNode(184, gameModeSwitcher, "handleDebugKey", "(I)Z", false), new JumpInsnNode(153, originalDebugKey), new InsnNode(4), new InsnNode(172), originalDebugKey, new FrameNode(3, 0, null, 0, null)}));
        MethodNode keyboard = FFDHeightTransformer.findMethod(node, "runTickKeyboard", "func_184118_az", "()V");
        String debugActionField = "field_184129_aV";
        for (FieldNode field : node.fields) {
            if (!field.name.equals("actionKeyF3")) continue;
            debugActionField = field.name;
        }
        int shaderCalls = 0;
        AbstractInsnNode instruction = keyboard.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            if (instruction instanceof MethodInsnNode) {
                MethodInsnNode call = (MethodInsnNode)instruction;
                if (call.owner.equals("net/minecraft/client/renderer/EntityRenderer") && (call.name.equals("switchUseShader") || call.name.equals("func_175071_c")) && call.desc.equals("()V")) {
                    keyboard.instructions.set((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, gameModeSwitcher, "toggleShader", "(Lnet/minecraft/client/renderer/EntityRenderer;)V", false));
                    ++shaderCalls;
                }
            }
            if (instruction.getOpcode() == 177) {
                LabelNode keepDebugAction = new LabelNode();
                keyboard.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new MethodInsnNode(184, gameModeSwitcher, "consumeDebugRelease", "()Z", false), new JumpInsnNode(153, keepDebugAction), new VarInsnNode(25, 0), new InsnNode(3), new FieldInsnNode(181, node.name, debugActionField, "Z"), keepDebugAction, new FrameNode(3, 0, null, 0, null)}));
            }
            instruction = next;
        }
        FFDHeightTransformer.require(shaderCalls == 1, "Missing Minecraft F4 shader toggle");
        MethodNode launchIntegratedServer = FFDHeightTransformer.findMethod(node, "launchIntegratedServer", "func_71371_a", "(Ljava/lang/String;Ljava/lang/String;Lnet/minecraft/world/WorldSettings;)V");
        LabelNode loadStart = new LabelNode();
        LabelNode loadEnd = new LabelNode();
        launchIntegratedServer.instructions.insertBefore(launchIntegratedServer.instructions.getFirst(), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 3), new MethodInsnNode(184, CLIENT_HOOKS, "prepareIntegratedConnection", "(Lnet/minecraft/world/WorldSettings;)V", false), new VarInsnNode(25, 0), new MethodInsnNode(184, CLIENT_HOOKS, "beginIntegratedWorldLoad", "(Lnet/minecraft/client/Minecraft;)V", false), loadStart}));
        int returns = 0;
        AbstractInsnNode instruction2 = launchIntegratedServer.instructions.getFirst();
        while (instruction2 != null) {
            AbstractInsnNode next = instruction2.getNext();
            if (instruction2 instanceof MethodInsnNode) {
                MethodInsnNode call = (MethodInsnNode)instruction2;
                if (call.owner.equals("java/lang/Thread") && call.name.equals("sleep") && call.desc.equals("(J)V")) {
                    launchIntegratedServer.instructions.insertBefore((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, CLIENT_HOOKS, "waitIntegratedWorldLoad", "(J)J", false));
                }
            }
            if (instruction2.getOpcode() == 177) {
                launchIntegratedServer.instructions.insertBefore(instruction2, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, CLIENT_HOOKS, "endIntegratedWorldLoad", "(Lnet/minecraft/client/Minecraft;)V", false)}));
                ++returns;
            }
            instruction2 = next;
        }
        FFDHeightTransformer.require(returns > 0, "Missing Minecraft integrated-world load return");
        int exceptionLocal = launchIntegratedServer.maxLocals++;
        launchIntegratedServer.instructions.add(FFDHeightTransformer.list(new AbstractInsnNode[]{loadEnd, new FrameNode(0, 4, new Object[]{node.name, "java/lang/String", "java/lang/String", "net/minecraft/world/WorldSettings"}, 1, new Object[]{"java/lang/Throwable"}), new VarInsnNode(58, exceptionLocal), new VarInsnNode(25, 0), new MethodInsnNode(184, CLIENT_HOOKS, "cancelIntegratedWorldLoad", "(Lnet/minecraft/client/Minecraft;)V", false), new VarInsnNode(25, exceptionLocal), new InsnNode(191)}));
        launchIntegratedServer.tryCatchBlocks.add(new TryCatchBlockNode(loadStart, loadEnd, loadEnd, null));
        MethodNode resize = FFDHeightTransformer.findMethod(node, "resize", "func_71370_a", "(II)V");
        for (AbstractInsnNode instruction3 = resize.instructions.getFirst(); instruction3 != null; instruction3 = instruction3.getNext()) {
            if (instruction3.getOpcode() != 177) continue;
            resize.instructions.insertBefore(instruction3, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, CLIENT_HOOKS, "resizeIntegratedWorldLoad", "(Lnet/minecraft/client/Minecraft;)V", false)}));
        }
        LOGGER.info("Scoped loading renderer to integrated-world loading");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformBlockRendererDispatcher(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode render = FFDHeightTransformer.findMethod(node, "renderBlock", "func_175018_a", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/client/renderer/BufferBuilder;)Z");
        LabelNode normal = new LabelNode();
        render.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 3), new VarInsnNode(25, 2), new MethodInsnNode(184, CLIENT_HOOKS, "isWaterloggedSpecialRender", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Z", false), new JumpInsnNode(153, normal), new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(25, 3), new VarInsnNode(25, 4), new MethodInsnNode(184, CLIENT_HOOKS, "renderWaterloggedSpecial", "(Lnet/minecraft/client/renderer/BlockRendererDispatcher;Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/client/renderer/BufferBuilder;)Z", false), new InsnNode(172), normal, new FrameNode(3, 0, null, 0, null)}));
        int extended = 0;
        for (AbstractInsnNode instruction = render.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"getExtendedState".equals(call.name) || !"(Lnet/minecraft/block/state/IBlockState;".concat("Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;").equals(call.desc)) continue;
            render.instructions.insertBefore((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new InsnNode(95), new VarInsnNode(25, 1), new MethodInsnNode(184, CLIENT_HOOKS, "modeledLiquidRenderAccess", "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/block/state/IBlockState;)Lnet/minecraft/world/IBlockAccess;", false), new InsnNode(95)}));
            render.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 3), new VarInsnNode(25, 2), new MethodInsnNode(184, CLIENT_HOOKS, "extendedWaterloggedRenderState", "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;", false)}));
            ++extended;
        }
        FFDHeightTransformer.require(extended == 1, "Expected one dispatcher extended-state call, found " + extended);
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformBlockFluidRenderer(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        String waterRenderer = "xy177/farmersfuturedelight/client/ModernWaterRendering";
        MethodNode sprites = FFDHeightTransformer.findMethod(node, "initAtlasSprites", "func_178268_a", "()V");
        int spriteLookups = 0;
        for (AbstractInsnNode instruction : sprites.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"getAtlasSprite".equals(call.name) && !"func_110572_b".equals(call.name) || !"(Ljava/lang/String;)Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;".equals(call.desc)) continue;
            sprites.instructions.insertBefore((AbstractInsnNode)call, (AbstractInsnNode)new MethodInsnNode(184, waterRenderer, "waterTexture", "(Ljava/lang/String;)Ljava/lang/String;", false));
            ++spriteLookups;
        }
        FFDHeightTransformer.require(spriteLookups >= 4, "Missing fluid renderer atlas sprite lookups");
        boolean fluidloggedRenderer = FFDCoreCompat.isFluidloggedRendererPluginPresent();
        int fluidStateReads = 0;
        for (MethodNode method : node.methods) {
            for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
                if (!(instruction instanceof MethodInsnNode)) continue;
                MethodInsnNode call = (MethodInsnNode)instruction;
                if (("getBlockState".equals(call.name) || "func_180495_p".equals(call.name)) && "net/minecraft/world/IBlockAccess".equals(call.owner) && "(Lnet/minecraft/util/math/BlockPos;)".concat("Lnet/minecraft/block/state/IBlockState;").equals(call.desc)) {
                    call.setOpcode(184);
                    call.owner = CLIENT_HOOKS;
                    call.name = "fluidRenderState";
                    call.desc = "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;";
                    call.itf = false;
                    ++fluidStateReads;
                    continue;
                }
                if (("getMaterial".equals(call.name) || "func_185904_a".equals(call.name)) && "()Lnet/minecraft/block/material/Material;".equals(call.desc) && (!fluidloggedRenderer || !"getFluidHeight".equals(method.name) && !"func_178269_a".equals(method.name))) {
                    call.setOpcode(184);
                    call.owner = CLIENT_HOOKS;
                    call.name = "renderedFluidMaterial";
                    call.desc = "(Lnet/minecraft/block/state/IBlockState;)Lnet/minecraft/block/material/Material;";
                    call.itf = false;
                    continue;
                }
                if (!"getValue".equals(call.name) && !"func_177229_b".equals(call.name) || !"(Lnet/minecraft/block/properties/IProperty;)Ljava/lang/Comparable;".equals(call.desc)) continue;
                call.setOpcode(184);
                call.owner = GAMEPLAY_HOOKS;
                call.name = "getLiquidLevelValue";
                call.desc = "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/block/properties/IProperty;)Ljava/lang/Comparable;";
                call.itf = false;
            }
        }
        FFDHeightTransformer.require(fluidStateReads >= 2, "Expected fluid renderer block-state reads, patched " + fluidStateReads);
        MethodNode renderFluid = FFDHeightTransformer.findMethod(node, "renderFluid", "func_178270_a", "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/client/renderer/BufferBuilder;)Z");
        FFDHeightTransformer.patchWaterTopFaceOcclusion(node, renderFluid);
        int colorLocal = -1;
        boolean optiFineFluidColor = false;
        for (AbstractInsnNode instruction = renderFluid.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (call.getOpcode() == 184 && "net/optifine/CustomColors".equals(call.owner) && "getFluidColor".equals(call.name) && "(Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/util/math/BlockPos;Lnet/optifine/render/RenderEnv;)I".equals(call.desc)) {
                FFDHeightTransformer.require(!optiFineFluidColor, "Multiple OptiFine fluid color lookups");
                optiFineFluidColor = true;
                renderFluid.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(25, 3), new MethodInsnNode(184, waterRenderer, "renderedWaterColor", "(ILnet/minecraft/world/IBlockAccess;Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/util/math/BlockPos;)I", false)}));
            }
            if (call.getOpcode() != 182 || !"net/minecraft/client/renderer/color/BlockColors".equals(call.owner) || !"colorMultiplier".equals(call.name) && !"func_186724_a".equals(call.name) || !"(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;I)I".equals(call.desc)) continue;
            AbstractInsnNode store = FFDHeightTransformer.nextReal((AbstractInsnNode)call);
            FFDHeightTransformer.require(store instanceof VarInsnNode && store.getOpcode() == 54, "Missing fluid color local");
            FFDHeightTransformer.require(colorLocal < 0, "Multiple fluid color locals");
            colorLocal = ((VarInsnNode)store).var;
            renderFluid.instructions.insert((AbstractInsnNode)call, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(25, 3), new MethodInsnNode(184, waterRenderer, "renderedWaterColor", "(ILnet/minecraft/world/IBlockAccess;Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/util/math/BlockPos;)I", false)}));
        }
        if (optiFineFluidColor) {
            FFDHeightTransformer.require(colorLocal < 0, "Mixed vanilla and OptiFine fluid color lookups");
            LOGGER.info("Preserved OptiFine fluid face colors with waterlogged material support");
            return FFDHeightTransformer.write(node);
        }
        FFDHeightTransformer.require(colorLocal >= 0, "Missing fluid color multiplier");
        int patched = 0;
        for (AbstractInsnNode instruction = renderFluid.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            AbstractInsnNode alpha;
            AbstractInsnNode blue;
            AbstractInsnNode green;
            AbstractInsnNode red;
            MethodInsnNode call;
            if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 182 || !"net/minecraft/client/renderer/BufferBuilder".equals(call.owner) || !"color".equals(call.name) && !"func_181666_a".equals(call.name) || !"(FFFF)Lnet/minecraft/client/renderer/BufferBuilder;".equals(call.desc) || !FFDHeightTransformer.isFloatConstant(red = FFDHeightTransformer.previousReal(green = FFDHeightTransformer.previousReal(blue = FFDHeightTransformer.previousReal(alpha = FFDHeightTransformer.previousReal((AbstractInsnNode)call)))), 0.5f) || !FFDHeightTransformer.isFloatConstant(green, 0.5f) || !FFDHeightTransformer.isFloatConstant(blue, 0.5f) || !FFDHeightTransformer.isFloatConstant(alpha, 1.0f)) continue;
            renderFluid.instructions.insert(red, FFDHeightTransformer.fluidBottomColorHook(colorLocal, 16));
            renderFluid.instructions.insert(green, FFDHeightTransformer.fluidBottomColorHook(colorLocal, 8));
            renderFluid.instructions.insert(blue, FFDHeightTransformer.fluidBottomColorHook(colorLocal, 0));
            ++patched;
        }
        FFDHeightTransformer.require(patched == 4, "Expected four fluid bottom-face colors, patched " + patched);
        LOGGER.info("Patched modern water color on fluid bottom faces");
        return FFDHeightTransformer.write(node);
    }

    private static void patchWaterTopFaceOcclusion(ClassNode node, MethodNode renderFluid) {
        int topFaceLocal = -1;
        int[] cornerHeights = new int[4];
        int cornerCount = 0;
        for (AbstractInsnNode instruction : renderFluid.instructions.toArray()) {
            AbstractInsnNode load;
            if (instruction instanceof MethodInsnNode) {
                MethodInsnNode call = (MethodInsnNode)instruction;
                AbstractInsnNode store = FFDHeightTransformer.nextReal((AbstractInsnNode)call);
                if (("shouldSideBeRendered".equals(call.name) || "func_185894_c".equals(call.name)) && FFDHeightTransformer.previousReal((AbstractInsnNode)call) instanceof FieldInsnNode && store instanceof VarInsnNode && store.getOpcode() == 54) {
                    FieldInsnNode face = (FieldInsnNode)FFDHeightTransformer.previousReal((AbstractInsnNode)call);
                    if (!"net/minecraft/util/EnumFacing".equals(face.owner) || !"UP".equals(face.name)) continue;
                    topFaceLocal = ((VarInsnNode)store).var;
                    continue;
                }
                if (!node.name.equals(call.owner) || !"getFluidHeight".equals(call.name) && !"func_178269_a".equals(call.name) || !(store instanceof VarInsnNode) || store.getOpcode() != 56 || cornerCount >= cornerHeights.length) continue;
                cornerHeights[cornerCount++] = ((VarInsnNode)store).var;
                continue;
            }
            if (instruction.getOpcode() != 153 || topFaceLocal < 0 || cornerCount != cornerHeights.length || !((load = FFDHeightTransformer.previousReal(instruction)) instanceof VarInsnNode) || load.getOpcode() != 21 || ((VarInsnNode)load).var != topFaceLocal) continue;
            InsnList occlusion = FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(25, 3)});
            for (int cornerHeight : cornerHeights) {
                occlusion.add((AbstractInsnNode)new VarInsnNode(23, cornerHeight));
            }
            occlusion.add((AbstractInsnNode)new MethodInsnNode(184, CLIENT_HOOKS, "waterTopFaceVisible", "(ZLnet/minecraft/world/IBlockAccess;Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/util/math/BlockPos;FFFF)Z", false));
            renderFluid.instructions.insertBefore(instruction, occlusion);
            LOGGER.info("Patched water top-face occlusion");
            return;
        }
        LOGGER.warn("Could not locate the water top-face branch in the active fluid renderer");
    }

    private static InsnList fluidBottomColorHook(int colorLocal, int shift) {
        return FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(21, colorLocal), new IntInsnNode(16, shift), new VarInsnNode(25, 2), new MethodInsnNode(184, CLIENT_HOOKS, "fluidBottomColorComponent", "(FIILnet/minecraft/block/state/IBlockState;)F", false)});
    }

    private static byte[] transformOptiFineClearWater(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode update = FFDHeightTransformer.findMethod(node, "updateWaterOpacity", "updateWaterOpacity", "(Lnet/minecraft/client/settings/GameSettings;Lnet/minecraft/world/World;)V");
        int patched = 0;
        for (AbstractInsnNode instruction = update.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 6 || !(FFDHeightTransformer.nextReal(instruction) instanceof VarInsnNode) || FFDHeightTransformer.nextReal(instruction).getOpcode() != 54) continue;
            update.instructions.set(instruction, (AbstractInsnNode)new InsnNode(4));
            ++patched;
            break;
        }
        FFDHeightTransformer.require(patched == 1, "Missing OptiFine legacy water opacity");
        LOGGER.info("Preserved modern water opacity across OptiFine clear-water updates");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformOptiFineRenderChunkUtils(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode countBlocks = null;
        for (MethodNode method : node.methods) {
            if (!"getCountBlocks".equals(method.name) || !method.desc.endsWith(")I")) continue;
            FFDHeightTransformer.require(countBlocks == null, "Multiple OptiFine RenderChunkUtils getCountBlocks methods");
            countBlocks = method;
        }
        FFDHeightTransformer.require(countBlocks != null, "Missing OptiFine RenderChunkUtils getCountBlocks method");
        int found = 0;
        int patched = 0;
        for (AbstractInsnNode instruction = countBlocks.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 122) continue;
            AbstractInsnNode four = FFDHeightTransformer.previousReal(instruction);
            AbstractInsnNode getter = FFDHeightTransformer.previousReal(four);
            if (!FFDHeightTransformer.isPushFour(four) || !FFDHeightTransformer.isBlockPosCoordinateGetter(getter) || ++found != 1) continue;
            countBlocks.instructions.insert(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new MethodInsnNode(184, CLIENT_HOOKS, "storageIndexForClientSectionY", "(I)I", false)}));
            ++patched;
        }
        FFDHeightTransformer.require(found == 1 && patched == 1, "Expected one OptiFine RenderChunkUtils section lookup, found " + found + ", patched " + patched);
        LOGGER.info("Patched OptiFine RenderChunkUtils section lookup");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformOptiFineShaderVertexBuilder(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode pushEntity = null;
        for (MethodNode method : node.methods) {
            if (!"pushEntity".equals(method.name) || (method.access & 8) == 0 || !FFDHeightTransformer.isOptiFineShaderEntityPushDescriptor(method.desc)) continue;
            FFDHeightTransformer.require(pushEntity == null, "Multiple OptiFine shader entity-state methods");
            pushEntity = method;
        }
        FFDHeightTransformer.require(pushEntity != null, "Missing OptiFine shader entity-state method");
        MethodInsnNode blockAliasCall = null;
        for (AbstractInsnNode instruction = pushEntity.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            MethodInsnNode call;
            if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 184 || !"net/optifine/shaders/BlockAliases".equals(call.owner) || !"(II)I".equals(call.desc) || !"getBlockAliasId".equals(call.name) && !"getMappedBlockId".equals(call.name)) continue;
            FFDHeightTransformer.require(blockAliasCall == null, "Multiple OptiFine shader block-alias lookups");
            blockAliasCall = call;
        }
        FFDHeightTransformer.require(blockAliasCall != null, "Missing OptiFine shader block-alias lookup");
        pushEntity.instructions.insertBefore(pushEntity.instructions.getFirst(), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, CLIENT_HOOKS, "shaderWaterloggedState", "(Lnet/minecraft/block/state/IBlockState;)Lnet/minecraft/block/state/IBlockState;", false), new VarInsnNode(58, 0)}));
        pushEntity.instructions.insert((AbstractInsnNode)blockAliasCall, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new InsnNode(95), new MethodInsnNode(184, CLIENT_HOOKS, "shaderBlockAlias", "(Lnet/minecraft/block/state/IBlockState;I)I", false)}));
        LOGGER.info("Patched OptiFine shader material identity and modded block aliases");
        return FFDHeightTransformer.write(node);
    }

    private static boolean isOptiFineShaderEntityPushDescriptor(String desc) {
        return "(Lawt;Let;Lamy;Lbuk;)V".equals(desc) || "(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/client/renderer/BufferBuilder;)V".equals(desc);
    }

    private static byte[] transformHwylaBlockHud(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        FFDHeightTransformer.require("mcp/mobius/waila/addons/core/HUDHandlerBlocks".equals(node.name), "Unexpected HWYLA block HUD class");
        String descriptor = "(Lnet/minecraft/item/ItemStack;Ljava/util/List;Lmcp/mobius/waila/api/IWailaDataAccessor;Lmcp/mobius/waila/api/IWailaConfigHandler;)Ljava/util/List;";
        FFDHeightTransformer.patchHwylaLiquidCheck(FFDHeightTransformer.findMethod(node, "getWailaHead", "getWailaHead", descriptor));
        FFDHeightTransformer.patchHwylaLiquidCheck(FFDHeightTransformer.findMethod(node, "getWailaTail", "getWailaTail", descriptor));
        MethodNode body = FFDHeightTransformer.findMethod(node, "getWailaBody", "getWailaBody", descriptor);
        LabelNode vanilla = new LabelNode();
        body.instructions.insert(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 3), new MethodInsnNode(185, "mcp/mobius/waila/api/IWailaDataAccessor", "getTileEntity", "()Lnet/minecraft/tileentity/TileEntity;", true), new TypeInsnNode(193, "xy177/farmersfuturedelight/common/tile/TileEntityBeehive"), new JumpInsnNode(153, vanilla), new VarInsnNode(25, 2), new VarInsnNode(25, 3), new MethodInsnNode(185, "mcp/mobius/waila/api/IWailaDataAccessor", "getNBTData", "()Lnet/minecraft/nbt/NBTTagCompound;", true), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/compat/FFDProbeCompat", "wailaBeehive", "(Ljava/util/List;Lnet/minecraft/nbt/NBTTagCompound;)Ljava/util/List;", false), new InsnNode(87), vanilla, new FrameNode(3, 0, null, 0, null)}));
        MethodNode nbt = new MethodNode(1, "getNBTData", "(Lnet/minecraft/entity/player/EntityPlayerMP;Lnet/minecraft/tileentity/TileEntity;Lnet/minecraft/nbt/NBTTagCompound;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/nbt/NBTTagCompound;", null, null);
        nbt.instructions.add(FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 2), new VarInsnNode(25, 3), new MethodInsnNode(184, "xy177/farmersfuturedelight/common/compat/FFDProbeCompat", "wailaBeehiveData", "(Lnet/minecraft/tileentity/TileEntity;Lnet/minecraft/nbt/NBTTagCompound;)Lnet/minecraft/nbt/NBTTagCompound;", false), new InsnNode(176)}));
        node.methods.add(nbt);
        LOGGER.info("Patched HWYLA labels for FFD waterlogged blocks and beehive information");
        return FFDHeightTransformer.write(node);
    }

    private static void patchHwylaLiquidCheck(MethodNode method) {
        MethodInsnNode isLiquid = null;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            MethodInsnNode call;
            if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 182 || !"net/minecraft/block/material/Material".equals(call.owner) || !"()Z".equals(call.desc) || !"isLiquid".equals(call.name) && !"func_76224_d".equals(call.name)) continue;
            FFDHeightTransformer.require(isLiquid == null, "Multiple HWYLA liquid checks in " + method.name);
            isLiquid = call;
        }
        FFDHeightTransformer.require(isLiquid != null, "Missing HWYLA liquid check in " + method.name);
        method.instructions.insert((AbstractInsnNode)isLiquid, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 3), new MethodInsnNode(185, "mcp/mobius/waila/api/IWailaDataAccessor", "getBlockState", "()Lnet/minecraft/block/state/IBlockState;", true), new MethodInsnNode(184, CLIENT_HOOKS, "hwylaTreatAsLiquid", "(ZLnet/minecraft/block/state/IBlockState;)Z", false)}));
    }

    private static byte[] transformRenderChunk(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        for (MethodNode method : node.methods) {
            for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
                if (!(instruction instanceof MethodInsnNode)) continue;
                MethodInsnNode call = (MethodInsnNode)instruction;
                if (!"canRenderInLayer".equals(call.name) || !"(Lnet/minecraft/block/state/IBlockState;".concat("Lnet/minecraft/util/BlockRenderLayer;)Z").equals(call.desc)) continue;
                call.setOpcode(184);
                call.owner = CLIENT_HOOKS;
                call.name = "canRenderWaterloggedBlockLayer";
                call.desc = "(Lnet/minecraft/block/Block;Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/util/BlockRenderLayer;)Z";
                call.itf = false;
            }
        }
        MethodNode preRender = FFDHeightTransformer.findMethodOptional(node, "preRenderBlocks", "func_178573_a", "(Lnet/minecraft/client/renderer/BufferBuilder;Lnet/minecraft/util/math/BlockPos;)V");
        if (preRender == null) {
            preRender = FFDHeightTransformer.findMethodOptional(node, "a", "a", "(Lbuk;Let;)V");
        }
        if (preRender == null || !FFDHeightTransformer.callsOptiFineRenderRegions(preRender)) {
            return FFDHeightTransformer.write(node);
        }
        int alignedCoordinates = 0;
        int patchedY = 0;
        for (AbstractInsnNode instruction = preRender.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 120) continue;
            AbstractInsnNode shiftBits = FFDHeightTransformer.previousReal(instruction);
            AbstractInsnNode shiftRight = FFDHeightTransformer.previousReal(shiftBits);
            if (!(shiftBits instanceof VarInsnNode) || shiftBits.getOpcode() != 21 || shiftRight == null || shiftRight.getOpcode() != 122 || ++alignedCoordinates != 2) continue;
            preRender.instructions.insert(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new InsnNode(87), new InsnNode(3)}));
            ++patchedY;
        }
        FFDHeightTransformer.require(alignedCoordinates == 3 && patchedY == 1, "Expected three OptiFine render-region coordinate alignments, found " + alignedCoordinates + ", patched Y " + patchedY);
        LOGGER.info("Patched OptiFine render-region Y origin for extended-height sections");
        return FFDHeightTransformer.write(node);
    }

    private static boolean callsOptiFineRenderRegions(MethodNode method) {
        int calls = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            MethodInsnNode call;
            if (!(instruction instanceof MethodInsnNode) || (call = (MethodInsnNode)instruction).getOpcode() != 184 || !"Config".equals(call.owner) || !"isRenderRegions".equals(call.name) || !"()Z".equals(call.desc)) continue;
            ++calls;
        }
        FFDHeightTransformer.require(calls <= 1, "Multiple OptiFine render-region checks in " + method.name);
        return calls == 1;
    }

    private static void patchRenderGlobalEntityHeightBounds(MethodNode method, String owner, String worldField) {
        int minPatched = 0;
        int maxPatched = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            AbstractInsnNode previous = FFDHeightTransformer.previousReal(instruction);
            if (instruction.getOpcode() == 14 && FFDHeightTransformer.isEntityPosYField(previous)) {
                method.instructions.insertBefore(instruction, FFDHeightTransformer.loadClientWorldAndCall(owner, worldField, HOOKS, "minY", "(Lnet/minecraft/world/World;)I", 135));
                method.instructions.remove(instruction);
                ++minPatched;
            } else if (instruction instanceof LdcInsnNode && Double.valueOf(256.0).equals(((LdcInsnNode)instruction).cst) && FFDHeightTransformer.isEntityPosYField(previous)) {
                method.instructions.insertBefore(instruction, FFDHeightTransformer.loadClientWorldAndCall(owner, worldField, HOOKS, "maxYExclusive", "(Lnet/minecraft/world/World;)I", 135));
                method.instructions.remove(instruction);
                ++maxPatched;
            }
            instruction = next;
        }
        FFDHeightTransformer.require(minPatched == 1 && maxPatched == 1, "Expected one RenderGlobal entity min/max height pair, patched " + minPatched + "/" + maxPatched);
    }

    private static boolean isEntityPosYField(AbstractInsnNode instruction) {
        if (!(instruction instanceof FieldInsnNode)) {
            return false;
        }
        FieldInsnNode field = (FieldInsnNode)instruction;
        return field.getOpcode() == 180 && "D".equals(field.desc) && ("posY".equals(field.name) || "field_70163_u".equals(field.name));
    }

    private static InsnList loadClientWorldAndCall(String owner, String worldField, String hookOwner, String hookName, String hookDesc, int conversionOpcode) {
        return FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, owner, worldField, "Lnet/minecraft/client/multiplayer/WorldClient;"), new MethodInsnNode(184, hookOwner, hookName, hookDesc, false), new InsnNode(conversionOpcode)});
    }

    private static void patchRenderGlobalFallbackLayers(ClassNode node, String worldField) {
        MethodNode setupTerrain = FFDHeightTransformer.findMethod(node, "setupTerrain", "func_174970_a", "(Lnet/minecraft/entity/Entity;DLnet/minecraft/client/renderer/culling/ICamera;IZ)V");
        AbstractInsnNode top = null;
        for (AbstractInsnNode instruction = setupTerrain.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof IntInsnNode) || ((IntInsnNode)instruction).operand != 248) continue;
            FFDHeightTransformer.require(top == null, "Multiple RenderGlobal fallback top constants");
            top = instruction;
        }
        FFDHeightTransformer.require(top != null, "Missing RenderGlobal fallback top constant");
        AbstractInsnNode bottom = FFDHeightTransformer.nextReal(top);
        while (!(bottom == null || bottom instanceof IntInsnNode && ((IntInsnNode)bottom).operand == 8)) {
            bottom = FFDHeightTransformer.nextReal(bottom);
        }
        FFDHeightTransformer.require(bottom != null, "Missing RenderGlobal fallback bottom constant");
        setupTerrain.instructions.insertBefore(top, FFDHeightTransformer.clientWorldHook(node.name, worldField, "topRenderSectionCenter", "(Lnet/minecraft/world/World;)I"));
        setupTerrain.instructions.remove(top);
        setupTerrain.instructions.insertBefore(bottom, FFDHeightTransformer.clientWorldHook(node.name, worldField, "bottomRenderSectionCenter", "(Lnet/minecraft/world/World;)I"));
        setupTerrain.instructions.remove(bottom);
    }

    private static void patchWorldBorderHeight(ClassNode node, String worldField) {
        MethodNode method = FFDHeightTransformer.findMethod(node, "renderWorldBorder", "func_180449_a", "(Lnet/minecraft/entity/Entity;F)V");
        int topPatched = 0;
        int bottomPatched = 0;
        int texturePatched = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            if (instruction instanceof LdcInsnNode && Double.valueOf(256.0).equals(((LdcInsnNode)instruction).cst)) {
                method.instructions.insertBefore(instruction, FFDHeightTransformer.clientWorldHook(node.name, worldField, "worldBorderTop", "(Lnet/minecraft/world/World;)D"));
                method.instructions.remove(instruction);
                ++topPatched;
            } else if (instruction.getOpcode() == 14 && bottomPatched < 8) {
                method.instructions.insertBefore(instruction, FFDHeightTransformer.clientWorldHook(node.name, worldField, "worldBorderBottom", "(Lnet/minecraft/world/World;)D"));
                method.instructions.remove(instruction);
                ++bottomPatched;
            } else if (instruction instanceof LdcInsnNode && Float.valueOf(128.0f).equals(((LdcInsnNode)instruction).cst)) {
                method.instructions.insertBefore(instruction, FFDHeightTransformer.clientWorldHook(node.name, worldField, "worldBorderTextureSpan", "(Lnet/minecraft/world/World;)F"));
                method.instructions.remove(instruction);
                ++texturePatched;
            }
            instruction = next;
        }
        FFDHeightTransformer.require(topPatched == 8 && bottomPatched == 8 && texturePatched == 9, "Unexpected world-border height constants: top=" + topPatched + ", bottom=" + bottomPatched + ", texture=" + texturePatched);
    }

    private static InsnList clientWorldHook(String owner, String worldField, String hookName, String hookDesc) {
        return FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, owner, worldField, "Lnet/minecraft/client/multiplayer/WorldClient;"), new MethodInsnNode(184, CLIENT_HOOKS, hookName, hookDesc, false)});
    }

    private static void patchBlockPosLowerBound(MethodNode method, String owner, String worldField) {
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            AbstractInsnNode jumpNode;
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/util/math/BlockPos".equals(call.owner) || !"()I".equals(call.desc) || !"getY".equals(call.name) && !"func_177956_o".equals(call.name) || !((jumpNode = FFDHeightTransformer.nextReal(instruction)) instanceof JumpInsnNode) || jumpNode.getOpcode() != 155) continue;
            method.instructions.insertBefore(jumpNode, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, owner, worldField, "Lnet/minecraft/world/WorldServer;"), new MethodInsnNode(184, HOOKS, "minY", "(Lnet/minecraft/world/World;)I", false)}));
            ((JumpInsnNode)jumpNode).setOpcode(161);
            ++patched;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one portal BlockPos lower bound, patched " + patched);
    }

    private static void patchPortalVerticalSearch(MethodNode method, String owner, String worldField) {
        HashSet<Integer> heightLocals = new HashSet<Integer>();
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"getActualHeight".equals(call.name) && !"func_72940_L".equals(call.name) || !"()I".equals(call.desc)) continue;
            AbstractInsnNode one = FFDHeightTransformer.nextReal(instruction);
            AbstractInsnNode subtract = FFDHeightTransformer.nextReal(one);
            AbstractInsnNode store = FFDHeightTransformer.nextReal(subtract);
            if (one == null || one.getOpcode() != 4 || subtract == null || subtract.getOpcode() != 100 || !(store instanceof VarInsnNode) || store.getOpcode() != 54) continue;
            heightLocals.add(((VarInsnNode)store).var);
        }
        FFDHeightTransformer.require(!heightLocals.isEmpty() && heightLocals.size() <= 2, "Expected one or two reused portal vertical search locals, found " + heightLocals.size());
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            AbstractInsnNode jumpNode;
            if (!(instruction instanceof VarInsnNode) || instruction.getOpcode() != 21 || !heightLocals.contains(((VarInsnNode)instruction).var) || !((jumpNode = FFDHeightTransformer.nextReal(instruction)) instanceof JumpInsnNode) || jumpNode.getOpcode() != 155 && jumpNode.getOpcode() != 158) continue;
            int replacementOpcode = jumpNode.getOpcode() == 155 ? 161 : 164;
            method.instructions.insertBefore(jumpNode, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, owner, worldField, "Lnet/minecraft/world/WorldServer;"), new MethodInsnNode(184, HOOKS, "minY", "(Lnet/minecraft/world/World;)I", false)}));
            ((JumpInsnNode)jumpNode).setOpcode(replacementOpcode);
            ++patched;
        }
        FFDHeightTransformer.require(patched == 4, "Expected four portal lower-bound checks, patched " + patched);
    }

    private static void patchRenderGlobalEntitySection(MethodNode method) {
        int patched = 0;
        block0: for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/world/chunk/Chunk".equals(call.owner) || !"()[Lnet/minecraft/util/ClassInheritanceMultiMap;".equals(call.desc)) continue;
            AbstractInsnNode chunkLoad = FFDHeightTransformer.previousReal(instruction);
            FFDHeightTransformer.require(chunkLoad instanceof VarInsnNode && chunkLoad.getOpcode() == 25, "Missing RenderGlobal chunk local before entity-list access");
            int chunkVar = ((VarInsnNode)chunkLoad).var;
            AbstractInsnNode end = FFDHeightTransformer.advance(instruction, 14);
            for (AbstractInsnNode cursor = instruction.getNext(); cursor != null && cursor != end; cursor = cursor.getNext()) {
                if (cursor.getOpcode() != 108) continue;
                AbstractInsnNode divisor = FFDHeightTransformer.previousReal(cursor);
                AbstractInsnNode after = FFDHeightTransformer.nextReal(cursor);
                if (!(divisor instanceof IntInsnNode) || divisor.getOpcode() != 16 || ((IntInsnNode)divisor).operand != 16 || after == null || after.getOpcode() != 50) continue;
                method.instructions.insert(cursor, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, chunkVar), new MethodInsnNode(184, HOOKS, "entitySectionIndexForChunk", "(ILnet/minecraft/world/chunk/Chunk;)I", false)}));
                ++patched;
                continue block0;
            }
        }
        FFDHeightTransformer.require(patched == 1, "Expected one RenderGlobal entity-section lookup, patched " + patched);
    }

    private static byte[] transformAnvilChunkLoader(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode method = FFDHeightTransformer.findMethod(node, "readChunkFromNBT", "func_75823_a", "(Lnet/minecraft/world/World;Lnet/minecraft/nbt/NBTTagCompound;)Lnet/minecraft/world/chunk/Chunk;");
        int allocations = 0;
        int assignments = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            if (instruction instanceof IntInsnNode && instruction.getOpcode() == 16 && ((IntInsnNode)instruction).operand == 16 && next != null && next.getOpcode() == 189 && STORAGE.equals(((TypeInsnNode)next).desc)) {
                InsnList replacement = new InsnList();
                replacement.add((AbstractInsnNode)new VarInsnNode(25, 1));
                replacement.add((AbstractInsnNode)new MethodInsnNode(184, HOOKS, "sectionCount", "(Lnet/minecraft/world/World;)I", false));
                method.instructions.insertBefore(instruction, replacement);
                method.instructions.remove(instruction);
                ++allocations;
                instruction = next;
                continue;
            }
            if (instruction.getOpcode() == 21 && instruction instanceof VarInsnNode && ((VarInsnNode)instruction).var == 12 && next != null && next.getOpcode() == 25 && next instanceof VarInsnNode && ((VarInsnNode)next).var == 13 && next.getNext() != null && next.getNext().getOpcode() == 83) {
                InsnList mapping = new InsnList();
                mapping.add((AbstractInsnNode)new VarInsnNode(25, 1));
                mapping.add((AbstractInsnNode)new MethodInsnNode(184, HOOKS, "storageIndexForSectionY", "(ILnet/minecraft/world/World;)I", false));
                method.instructions.insert(instruction, mapping);
                ++assignments;
            }
            instruction = next;
        }
        FFDHeightTransformer.require(allocations == 1, "Expected one Anvil section-array allocation, patched " + allocations);
        FFDHeightTransformer.require(assignments == 1, "Expected one Anvil section assignment, patched " + assignments);
        LOGGER.info("Patched Anvil chunk section loading");
        return FFDHeightTransformer.write(node);
    }

    private static byte[] transformChunkPacket(byte[] basicClass) {
        ClassNode node = FFDHeightTransformer.read(basicClass);
        MethodNode constructor = FFDHeightTransformer.findMethod(node, "<init>", "<init>", "(Lnet/minecraft/world/chunk/Chunk;I)V");
        AbstractInsnNode superCall = null;
        for (AbstractInsnNode instruction = constructor.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 183 || !(instruction instanceof MethodInsnNode) || !"java/lang/Object".equals(((MethodInsnNode)instruction).owner) || !"<init>".equals(((MethodInsnNode)instruction).name)) continue;
            superCall = instruction;
            break;
        }
        FFDHeightTransformer.require(superCall != null, "Missing SPacketChunkData super constructor call");
        InsnList normalize = FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new VarInsnNode(21, 2), new MethodInsnNode(184, HOOKS, "normalizeSectionMask", "(Lnet/minecraft/world/chunk/Chunk;I)I", false), new VarInsnNode(54, 2)});
        constructor.instructions.insert(superCall, normalize);
        int fullMasks = 0;
        int tileSections = 0;
        int chunkFrames = 0;
        int repairedChunkFrames = 0;
        AbstractInsnNode instruction = constructor.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            if (instruction instanceof FrameNode) {
                FrameNode frame = (FrameNode)instruction;
                if (frame.type == 0 && frame.local != null && frame.local.size() >= 5 && node.name.equals(frame.local.get(0)) && "java/util/Iterator".equals(frame.local.get(4))) {
                    Object chunkLocal = frame.local.get(1);
                    FFDHeightTransformer.require(Opcodes.TOP.equals(chunkLocal) || "net/minecraft/world/chunk/Chunk".equals(chunkLocal), "Unexpected SPacketChunkData chunk-local frame " + chunkLocal);
                    if (Opcodes.TOP.equals(chunkLocal)) {
                        frame.local.set(1, "net/minecraft/world/chunk/Chunk");
                        ++repairedChunkFrames;
                    }
                    ++chunkFrames;
                }
            }
            if (instruction instanceof LdcInsnNode && Integer.valueOf(65535).equals(((LdcInsnNode)instruction).cst)) {
                InsnList replacement = FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, HOOKS, "fullSectionMask", "(Lnet/minecraft/world/chunk/Chunk;)I", false)});
                constructor.instructions.insertBefore(instruction, replacement);
                constructor.instructions.remove(instruction);
                ++fullMasks;
                instruction = next;
                continue;
            }
            if (instruction.getOpcode() == 7 && next != null && next.getOpcode() == 122) {
                AbstractInsnNode after = next.getNext();
                InsnList replacement = FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, HOOKS, "storageIndexForChunk", "(ILnet/minecraft/world/chunk/Chunk;)I", false)});
                constructor.instructions.insertBefore(instruction, replacement);
                constructor.instructions.remove(next);
                constructor.instructions.remove(instruction);
                ++tileSections;
                instruction = after;
                continue;
            }
            instruction = next;
        }
        FFDHeightTransformer.require(fullMasks == 1, "Expected one SPacketChunkData full mask, patched " + fullMasks);
        FFDHeightTransformer.require(tileSections == 1, "Expected one SPacketChunkData tile section, patched " + tileSections);
        FFDHeightTransformer.require(chunkFrames >= 1, "Expected an SPacketChunkData chunk-local frame, found " + chunkFrames);
        FFDHeightTransformer.require(repairedChunkFrames <= 1, "Expected at most one SPacketChunkData chunk-local repair, patched " + repairedChunkFrames);
        LOGGER.info("Patched full chunk packet for 24 sections");
        return FFDHeightTransformer.write(node);
    }

    private static void patchChunkPacketRead(ClassNode node) {
        MethodNode method = FFDHeightTransformer.findMethodOptional(node, "read", "func_186033_a", "(Lnet/minecraft/network/PacketBuffer;IZ)V");
        if (method == null) {
            return;
        }
        int patched = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode after;
            AbstractInsnNode shift = instruction.getNext();
            AbstractInsnNode abstractInsnNode = after = shift == null ? null : shift.getNext();
            if (instruction.getOpcode() == 7 && shift != null && shift.getOpcode() == 120 && after != null && after.getOpcode() == 21) {
                InsnList replacement = FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, HOOKS, "sectionBaseYForChunkIndex", "(ILnet/minecraft/world/chunk/Chunk;)I", false)});
                method.instructions.insertBefore(instruction, replacement);
                method.instructions.remove(shift);
                method.instructions.remove(instruction);
                ++patched;
                instruction = after;
                continue;
            }
            instruction = instruction.getNext();
        }
        FFDHeightTransformer.require(patched == 1, "Expected one Chunk packet section base, patched " + patched);
    }

    private static void patchChunkEntitySections(ClassNode node) {
        MethodNode addEntity = FFDHeightTransformer.findMethod(node, "addEntity", "func_76612_a", "(Lnet/minecraft/entity/Entity;)V");
        int floorCalls = 0;
        int mapped = 0;
        for (AbstractInsnNode instruction = addEntity.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 184 || !(instruction instanceof MethodInsnNode)) continue;
            MethodInsnNode call = (MethodInsnNode)instruction;
            if (!"net/minecraft/util/math/MathHelper".equals(call.owner) || !"(D)I".equals(call.desc) || ++floorCalls != 3) continue;
            addEntity.instructions.insert(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new MethodInsnNode(184, HOOKS, "entitySectionIndexForChunk", "(ILnet/minecraft/world/chunk/Chunk;)I", false)}));
            ++mapped;
        }
        FFDHeightTransformer.require(mapped == 1, "Expected one Chunk entity section mapping, patched " + mapped);
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getEntitiesWithinAABBForEntity", "func_177414_a", "(Lnet/minecraft/entity/Entity;Lnet/minecraft/util/math/AxisAlignedBB;Ljava/util/List;Lcom/google/common/base/Predicate;)V"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(25, 3), new VarInsnNode(25, 4), new MethodInsnNode(184, HOOKS, "getEntitiesWithinAABBForEntity", "(Lnet/minecraft/world/chunk/Chunk;Lnet/minecraft/entity/Entity;Lnet/minecraft/util/math/AxisAlignedBB;Ljava/util/List;Lcom/google/common/base/Predicate;)V", false), new InsnNode(177)}));
        FFDHeightTransformer.replace(FFDHeightTransformer.findMethod(node, "getEntitiesOfTypeWithinAABB", "func_177430_a", "(Ljava/lang/Class;Lnet/minecraft/util/math/AxisAlignedBB;Ljava/util/List;Lcom/google/common/base/Predicate;)V"), FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new VarInsnNode(25, 1), new VarInsnNode(25, 2), new VarInsnNode(25, 3), new VarInsnNode(25, 4), new MethodInsnNode(184, HOOKS, "getEntitiesOfTypeWithinAABB", "(Lnet/minecraft/world/chunk/Chunk;Ljava/lang/Class;Lnet/minecraft/util/math/AxisAlignedBB;Ljava/util/List;Lcom/google/common/base/Predicate;)V", false), new InsnNode(177)}));
    }

    private static void patchViewFrustumCount(ClassNode node, String worldField) {
        MethodNode method = FFDHeightTransformer.findMethod(node, "setCountChunksXYZ", "func_178159_a", "(I)V");
        int patched = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            if (instruction instanceof IntInsnNode && instruction.getOpcode() == 16 && ((IntInsnNode)instruction).operand == 16 && next instanceof FieldInsnNode && next.getOpcode() == 181) {
                InsnList replacement = FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, worldField, "Lnet/minecraft/world/World;"), new MethodInsnNode(184, HOOKS, "sectionCount", "(Lnet/minecraft/world/World;)I", false)});
                method.instructions.insertBefore(instruction, replacement);
                method.instructions.remove(instruction);
                ++patched;
                instruction = next;
                continue;
            }
            instruction = next;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one ViewFrustum Y count, patched " + patched);
    }

    private static void patchViewFrustumYPositions(ClassNode node, String worldField) {
        MethodNode create = FFDHeightTransformer.findMethod(node, "createRenderChunks", "func_178158_a", "(Lnet/minecraft/client/renderer/chunk/IRenderChunkFactory;)V");
        FFDHeightTransformer.patchNthMultiplyBy16(create, node.name, worldField, 2);
        MethodNode update = FFDHeightTransformer.findMethod(node, "updateChunkPositions", "func_178163_a", "(DD)V");
        FFDHeightTransformer.patchNthMultiplyBy16(update, node.name, worldField, 2);
    }

    private static void patchNthMultiplyBy16(MethodNode method, String owner, String worldField, int ordinal) {
        int found = 0;
        int patched = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            if (instruction instanceof IntInsnNode && instruction.getOpcode() == 16 && ((IntInsnNode)instruction).operand == 16 && next != null && next.getOpcode() == 104 && ++found == ordinal) {
                AbstractInsnNode after = next.getNext();
                InsnList replacement = FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, owner, worldField, "Lnet/minecraft/world/World;"), new MethodInsnNode(184, HOOKS, "sectionBaseYForStorageIndex", "(ILnet/minecraft/world/World;)I", false)});
                method.instructions.insertBefore(instruction, replacement);
                method.instructions.remove(next);
                method.instructions.remove(instruction);
                ++patched;
                instruction = after;
                continue;
            }
            instruction = next;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one ViewFrustum Y position in " + method.name + ", patched " + patched);
    }

    private static void patchViewFrustumSectionLookup(ClassNode node, String worldField) {
        MethodNode getRenderChunk = FFDHeightTransformer.findMethod(node, "getRenderChunk", "func_178161_a", "(Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/client/renderer/chunk/RenderChunk;");
        FFDHeightTransformer.patchNthFloorDiv(getRenderChunk, node.name, worldField, 2);
        MethodNode mark = FFDHeightTransformer.findMethod(node, "markBlocksForUpdate", "func_187474_a", "(IIIIIIZ)V");
        int remainders = 0;
        int patched = 0;
        AbstractInsnNode instruction = mark.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            if (instruction.getOpcode() == 112 && ++remainders == 2) {
                AbstractInsnNode countField = FFDHeightTransformer.previousReal(instruction);
                AbstractInsnNode loadThis = FFDHeightTransformer.previousReal(countField);
                FFDHeightTransformer.require(countField != null && countField.getOpcode() == 180 && loadThis != null && loadThis.getOpcode() == 25, "Unexpected ViewFrustum Y remainder shape");
                InsnList replacement = FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, node.name, worldField, "Lnet/minecraft/world/World;"), new MethodInsnNode(184, CLIENT_HOOKS, "renderSectionIndex", "(IILnet/minecraft/world/World;)I", false)});
                mark.instructions.insertBefore(instruction, replacement);
                mark.instructions.remove(instruction);
                ++patched;
                instruction = next;
                continue;
            }
            instruction = next;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one ViewFrustum update Y lookup, patched " + patched);
    }

    private static void patchNthFloorDiv(MethodNode method, String owner, String worldField, int ordinal) {
        int found = 0;
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            MethodInsnNode call;
            if (instruction.getOpcode() != 184 || !(instruction instanceof MethodInsnNode) || !FFDHeightTransformer.isFloorDivCall(call = (MethodInsnNode)instruction) || ++found != ordinal) continue;
            method.instructions.insert(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, owner, worldField, "Lnet/minecraft/world/World;"), new MethodInsnNode(184, HOOKS, "storageIndexForSectionY", "(ILnet/minecraft/world/World;)I", false)}));
            ++patched;
        }
        if (patched == 0 && found == 0) {
            patched = FFDHeightTransformer.patchNthInlinedFloorDiv(method, owner, worldField, ordinal);
        }
        FFDHeightTransformer.require(patched == 1, "Expected one ViewFrustum floor section lookup, patched " + patched);
    }

    private static int patchNthInlinedFloorDiv(MethodNode method, String owner, String worldField, int ordinal) {
        int found = 0;
        int patched = 0;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (instruction.getOpcode() != 122) continue;
            AbstractInsnNode four = FFDHeightTransformer.previousReal(instruction);
            AbstractInsnNode getter = FFDHeightTransformer.previousReal(four);
            if (!FFDHeightTransformer.isPushFour(four) || !FFDHeightTransformer.isBlockPosCoordinateGetter(getter) || ++found != ordinal) continue;
            method.instructions.insert(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, owner, worldField, "Lnet/minecraft/world/World;"), new MethodInsnNode(184, HOOKS, "storageIndexForSectionY", "(ILnet/minecraft/world/World;)I", false)}));
            ++patched;
        }
        return patched;
    }

    private static boolean isPushFour(AbstractInsnNode instruction) {
        return instruction != null && instruction.getOpcode() == 7;
    }

    private static boolean isIntConstant(AbstractInsnNode instruction, int value) {
        if (instruction == null) {
            return false;
        }
        int opcode = instruction.getOpcode();
        if (value >= -1 && value <= 5) {
            return opcode == 3 + value;
        }
        if (instruction instanceof IntInsnNode) {
            return ((IntInsnNode)instruction).operand == value;
        }
        return instruction instanceof LdcInsnNode && Integer.valueOf(value).equals(((LdcInsnNode)instruction).cst);
    }

    private static boolean isBlockPosCoordinateGetter(AbstractInsnNode instruction) {
        if (!(instruction instanceof MethodInsnNode)) {
            return false;
        }
        MethodInsnNode call = (MethodInsnNode)instruction;
        if (!"()I".equals(call.desc) || call.getOpcode() != 182) {
            return false;
        }
        boolean blockPosOwner = "net/minecraft/util/math/BlockPos".equals(call.owner) || call.owner.endsWith("/BlockPos") || "et".equals(call.owner) || "fq".equals(call.owner);
        return blockPosOwner && ("func_177958_n".equals(call.name) || "func_177956_o".equals(call.name) || "func_177952_p".equals(call.name) || "getX".equals(call.name) || "getY".equals(call.name) || "getZ".equals(call.name) || "p".equals(call.name) || "q".equals(call.name) || "r".equals(call.name));
    }

    private static boolean isFloorDivCall(MethodInsnNode call) {
        if (call.getOpcode() != 184 || !"(II)I".equals(call.desc)) {
            return false;
        }
        return "net/minecraft/util/math/MathHelper".equals(call.owner) || "rk".equals(call.owner) || call.owner.endsWith("/MathHelper");
    }

    private static AbstractInsnNode previousReal(AbstractInsnNode node) {
        AbstractInsnNode cursor;
        AbstractInsnNode abstractInsnNode = cursor = node == null ? null : node.getPrevious();
        while (cursor != null && cursor.getOpcode() < 0) {
            cursor = cursor.getPrevious();
        }
        return cursor;
    }

    private static AbstractInsnNode nextReal(AbstractInsnNode node) {
        AbstractInsnNode cursor;
        AbstractInsnNode abstractInsnNode = cursor = node == null ? null : node.getNext();
        while (cursor != null && cursor.getOpcode() < 0) {
            cursor = cursor.getNext();
        }
        return cursor;
    }

    private static int findNextIntStore(AbstractInsnNode node, int maximumInstructions) {
        AbstractInsnNode cursor = node;
        for (int i = 0; i < maximumInstructions && (cursor = FFDHeightTransformer.nextReal(cursor)) != null; ++i) {
            if (!(cursor instanceof VarInsnNode) || cursor.getOpcode() != 54) continue;
            return ((VarInsnNode)cursor).var;
        }
        return -1;
    }

    private static String findField(ClassNode node, String desc) {
        String result = null;
        for (FieldNode field : node.fields) {
            if (!desc.equals(field.desc)) continue;
            FFDHeightTransformer.require(result == null, "Multiple fields with descriptor " + desc + " in " + node.name);
            result = field.name;
        }
        FFDHeightTransformer.require(result != null, "Missing field with descriptor " + desc + " in " + node.name);
        return result;
    }

    private static List<String> findFields(ClassNode node, String desc) {
        ArrayList<String> result = new ArrayList<String>();
        for (FieldNode field : node.fields) {
            if (!desc.equals(field.desc)) continue;
            result.add(field.name);
        }
        return result;
    }

    private static InsnList loadChunkCacheFields(String owner, String worldField, String chunkXField, String chunkZField, String chunkArrayField) {
        return FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new FieldInsnNode(180, owner, worldField, "Lnet/minecraft/world/World;"), new VarInsnNode(25, 0), new FieldInsnNode(180, owner, chunkXField, "I"), new VarInsnNode(25, 0), new FieldInsnNode(180, owner, chunkZField, "I"), new VarInsnNode(25, 0), new FieldInsnNode(180, owner, chunkArrayField, "[[Lnet/minecraft/world/chunk/Chunk;")});
    }

    private static String findReferencedField(MethodNode method, String owner, String desc) {
        String result = null;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof FieldInsnNode)) continue;
            FieldInsnNode field = (FieldInsnNode)instruction;
            if (!owner.equals(field.owner) || !desc.equals(field.desc)) continue;
            if (result == null) {
                result = field.name;
                continue;
            }
            FFDHeightTransformer.require(result.equals(field.name), "Multiple referenced fields with descriptor " + desc + " in " + method.name);
        }
        FFDHeightTransformer.require(result != null, "Missing referenced field with descriptor " + desc + " in " + method.name);
        return result;
    }

    private static FieldInsnNode findReferencedFieldInstruction(MethodNode method, String desc) {
        FieldInsnNode result = null;
        for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
            FieldInsnNode field;
            if (!(instruction instanceof FieldInsnNode) || (field = (FieldInsnNode)instruction).getOpcode() != 180 || !desc.equals(field.desc)) continue;
            if (result == null) {
                result = field;
                continue;
            }
            FFDHeightTransformer.require(result.owner.equals(field.owner) && result.name.equals(field.name), "Multiple referenced fields with descriptor " + desc + " in " + method.name);
        }
        FFDHeightTransformer.require(result != null, "Missing referenced field with descriptor " + desc + " in " + method.name);
        return result;
    }

    private static void replaceFrameType(ClassNode node, String from, String to) {
        for (MethodNode method : node.methods) {
            for (AbstractInsnNode instruction = method.instructions.getFirst(); instruction != null; instruction = instruction.getNext()) {
                if (!(instruction instanceof FrameNode)) continue;
                FrameNode frame = (FrameNode)instruction;
                FFDHeightTransformer.replaceFrameEntries(frame.local, from, to);
                FFDHeightTransformer.replaceFrameEntries(frame.stack, from, to);
            }
        }
    }

    private static void replaceFrameEntries(List<Object> entries, String from, String to) {
        if (entries == null) {
            return;
        }
        for (int i = 0; i < entries.size(); ++i) {
            if (!from.equals(entries.get(i))) continue;
            entries.set(i, to);
        }
    }

    private static void patchChunkConstructor(ClassNode node) {
        MethodNode constructor = FFDHeightTransformer.findMethod(node, "<init>", "<init>", "(Lnet/minecraft/world/World;II)V");
        int patched = 0;
        AbstractInsnNode instruction = constructor.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode following = instruction.getNext();
            if (!(instruction instanceof IntInsnNode) || instruction.getOpcode() != 16 || ((IntInsnNode)instruction).operand != 16) {
                instruction = following;
                continue;
            }
            AbstractInsnNode next = instruction.getNext();
            if (next == null || next.getOpcode() != 189) {
                instruction = following;
                continue;
            }
            String arrayType = ((TypeInsnNode)next).desc;
            if (!STORAGE.equals(arrayType) && !"net/minecraft/util/ClassInheritanceMultiMap".equals(arrayType)) {
                instruction = following;
                continue;
            }
            InsnList replacement = new InsnList();
            replacement.add((AbstractInsnNode)new VarInsnNode(25, 1));
            replacement.add((AbstractInsnNode)new MethodInsnNode(184, HOOKS, "sectionCount", "(Lnet/minecraft/world/World;)I", false));
            constructor.instructions.insertBefore(instruction, replacement);
            constructor.instructions.remove(instruction);
            ++patched;
            instruction = next;
        }
        FFDHeightTransformer.require(patched == 2, "Expected two Chunk section-array allocations, patched " + patched);
    }

    private static void patchInitialRelightCheckCount(ClassNode node, String queuedLightChecksField) {
        MethodNode constructor = FFDHeightTransformer.findMethod(node, "<init>", "<init>", "(Lnet/minecraft/world/World;II)V");
        int patched = 0;
        AbstractInsnNode instruction = constructor.instructions.getFirst();
        while (instruction != null) {
            FieldInsnNode field;
            AbstractInsnNode next = instruction.getNext();
            AbstractInsnNode following = FFDHeightTransformer.nextReal(instruction);
            if (instruction instanceof IntInsnNode && instruction.getOpcode() == 17 && ((IntInsnNode)instruction).operand == 4096 && following instanceof FieldInsnNode && (field = (FieldInsnNode)following).getOpcode() == 181 && node.name.equals(field.owner) && queuedLightChecksField.equals(field.name)) {
                constructor.instructions.insertBefore(instruction, FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 1), new MethodInsnNode(184, HOOKS, "totalRelightChecks", "(Lnet/minecraft/world/World;)I", false)}));
                constructor.instructions.remove(instruction);
                ++patched;
            }
            instruction = next;
        }
        FFDHeightTransformer.require(patched == 1, "Expected one initial relight-check count, patched " + patched);
    }

    private static void patchStorageCoordinateIndices(ClassNode node) {
        int patched = 0;
        for (MethodNode method : node.methods) {
            if ("read".equals(method.name) || "func_186033_a".equals(method.name)) continue;
            AbstractInsnNode instruction = method.instructions.getFirst();
            while (instruction != null) {
                AbstractInsnNode next = instruction.getNext();
                if (instruction.getOpcode() == 7 && next != null && next.getOpcode() == 122 && FFDHeightTransformer.isStorageArrayIndex(next)) {
                    AbstractInsnNode after = next.getNext();
                    InsnList replacement = new InsnList();
                    replacement.add((AbstractInsnNode)new VarInsnNode(25, 0));
                    replacement.add((AbstractInsnNode)new MethodInsnNode(184, HOOKS, "storageIndexForChunk", "(ILnet/minecraft/world/chunk/Chunk;)I", false));
                    method.instructions.insertBefore(instruction, replacement);
                    method.instructions.remove(next);
                    method.instructions.remove(instruction);
                    ++patched;
                    instruction = after;
                    continue;
                }
                instruction = next;
            }
        }
        FFDHeightTransformer.require(patched == 2, "Expected two Chunk coordinate-to-section accesses, patched " + patched);
    }

    private static boolean isStorageArrayIndex(AbstractInsnNode shift) {
        AbstractInsnNode end = FFDHeightTransformer.advance(shift, 6);
        for (AbstractInsnNode cursor = shift.getNext(); cursor != null && cursor != end; cursor = cursor.getNext()) {
            int opcode = cursor.getOpcode();
            if (opcode == 50 || opcode == 83) {
                return true;
            }
            if (opcode < 0 || opcode == 192 || opcode == 25) continue;
            return false;
        }
        return false;
    }

    private static boolean isFloatConstant(AbstractInsnNode instruction, float value) {
        if (instruction == null) {
            return false;
        }
        if (instruction instanceof LdcInsnNode) {
            Object constant = ((LdcInsnNode)instruction).cst;
            return constant instanceof Float && Float.compare(((Float)constant).floatValue(), value) == 0;
        }
        switch (instruction.getOpcode()) {
            case 11: {
                return Float.compare(value, 0.0f) == 0;
            }
            case 12: {
                return Float.compare(value, 1.0f) == 0;
            }
            case 13: {
                return Float.compare(value, 2.0f) == 0;
            }
        }
        return false;
    }

    private static AbstractInsnNode advance(AbstractInsnNode node, int count) {
        AbstractInsnNode cursor;
        for (cursor = node; cursor != null && count-- > 0; cursor = cursor.getNext()) {
        }
        return cursor;
    }

    private static InsnList loadMixinSelfAsWorld() {
        return FFDHeightTransformer.list(new AbstractInsnNode[]{new VarInsnNode(25, 0), new TypeInsnNode(192, "net/minecraft/world/World")});
    }

    private static void prependExtendedWorldBranch(MethodNode method, InsnList worldLoad, InsnList extendedBody) {
        worldLoad.add((AbstractInsnNode)new MethodInsnNode(184, HOOKS, "isExtended", "(Lnet/minecraft/world/World;)Z", false));
        FFDHeightTransformer.prependConditionBranch(method, worldLoad, extendedBody);
    }

    private static void prependConditionBranch(MethodNode method, InsnList condition, InsnList trueBody) {
        LabelNode original = new LabelNode();
        InsnList prefix = new InsnList();
        prefix.add(condition);
        prefix.add((AbstractInsnNode)new JumpInsnNode(153, original));
        prefix.add(trueBody);
        prefix.add((AbstractInsnNode)original);
        prefix.add((AbstractInsnNode)new FrameNode(3, 0, null, 0, null));
        AbstractInsnNode first = method.instructions.getFirst();
        if (first == null) {
            method.instructions.add(prefix);
        } else {
            method.instructions.insertBefore(first, prefix);
        }
    }

    private static InsnList copy(InsnList source) {
        IdentityHashMap<LabelNode, LabelNode> labels = new IdentityHashMap<LabelNode, LabelNode>();
        for (AbstractInsnNode instruction = source.getFirst(); instruction != null; instruction = instruction.getNext()) {
            if (!(instruction instanceof LabelNode)) continue;
            labels.put((LabelNode)instruction, new LabelNode());
        }
        InsnList result = new InsnList();
        for (AbstractInsnNode instruction = source.getFirst(); instruction != null; instruction = instruction.getNext()) {
            result.add(instruction.clone(labels));
        }
        return result;
    }

    private static int insertBeforeReturns(MethodNode method, InsnList instructions) {
        int patched = 0;
        AbstractInsnNode instruction = method.instructions.getFirst();
        while (instruction != null) {
            AbstractInsnNode next = instruction.getNext();
            if (instruction.getOpcode() == 177) {
                method.instructions.insertBefore(instruction, FFDHeightTransformer.copy(instructions));
                ++patched;
            }
            instruction = next;
        }
        return patched;
    }

    private static void setMixinAnnotationInt(MethodNode method, String desc, String key, int value) {
        AnnotationNode annotation = FFDHeightTransformer.findAnnotation(method.visibleAnnotations, desc);
        if (annotation == null) {
            annotation = FFDHeightTransformer.findAnnotation(method.invisibleAnnotations, desc);
        }
        FFDHeightTransformer.require(annotation != null, "Missing annotation " + desc + " on " + method.name);
        if (annotation.values == null) {
            annotation.values = new ArrayList();
        }
        for (int index = 0; index < annotation.values.size(); index += 2) {
            if (!key.equals(annotation.values.get(index))) continue;
            annotation.values.set(index + 1, value);
            return;
        }
        annotation.values.add(key);
        annotation.values.add(value);
    }

    private static AnnotationNode findAnnotation(List<AnnotationNode> annotations, String desc) {
        if (annotations == null) {
            return null;
        }
        for (AnnotationNode annotation : annotations) {
            if (!desc.equals(annotation.desc)) continue;
            return annotation;
        }
        return null;
    }

    private static void addPublicBridgeCopy(ClassNode node, MethodNode source, String name) {
        FFDHeightTransformer.require(FFDHeightTransformer.findMethodOptional(node, name, name, source.desc) == null, "Duplicate bridge " + node.name + "." + name + source.desc);
        int access = source.access & 0xFFFFFAF9;
        MethodNode bridge = new MethodNode(327680, access |= 0x1001, name, source.desc, source.signature, source.exceptions == null ? null : source.exceptions.toArray(new String[source.exceptions.size()]));
        source.accept((MethodVisitor)bridge);
        node.methods.add(bridge);
    }

    private static ClassNode read(byte[] bytes) {
        ClassNode node = new ClassNode(327680);
        new ClassReader(bytes).accept((ClassVisitor)node, 0);
        return node;
    }

    private static byte[] write(ClassNode node) {
        ClassWriter writer = new ClassWriter(1);
        node.accept((ClassVisitor)writer);
        return writer.toByteArray();
    }

    private static byte[] writeWithFrames(ClassNode node) {
        ClassWriter writer = new ClassWriter(3);
        node.accept((ClassVisitor)writer);
        return writer.toByteArray();
    }

    private static MethodNode findMethod(ClassNode node, String mcpName, String srgName, String desc) {
        MethodNode method = FFDHeightTransformer.findMethodOptional(node, mcpName, srgName, desc);
        if (method != null) {
            return method;
        }
        throw new IllegalStateException("Missing method " + node.name + "." + mcpName + desc);
    }

    private static MethodNode findMethodByName(ClassNode node, String name) {
        MethodNode result = null;
        for (MethodNode method : node.methods) {
            if (!name.equals(method.name)) continue;
            FFDHeightTransformer.require(result == null, "Multiple methods named " + name + " in " + node.name);
            result = method;
        }
        FFDHeightTransformer.require(result != null, "Missing method " + node.name + "." + name);
        return result;
    }

    private static MethodNode findMethodOptional(ClassNode node, String mcpName, String srgName, String desc) {
        for (MethodNode method : node.methods) {
            if (!desc.equals(method.desc) || !mcpName.equals(method.name) && !srgName.equals(method.name)) continue;
            return method;
        }
        if (srgName == null) {
            return null;
        }
        String mappedName = FMLDeobfuscatingRemapper.INSTANCE.mapMethodName(node.name, srgName, desc);
        if (!srgName.equals(mappedName)) {
            for (MethodNode method : node.methods) {
                if (!desc.equals(method.desc) || !mappedName.equals(method.name)) continue;
                return method;
            }
        }
        return null;
    }

    private static void replace(MethodNode method, InsnList instructions) {
        method.instructions.clear();
        method.tryCatchBlocks.clear();
        method.localVariables = null;
        method.instructions.add(instructions);
    }

    private static InsnList list(AbstractInsnNode ... nodes) {
        InsnList list = new InsnList();
        for (AbstractInsnNode node : nodes) {
            list.add(node);
        }
        return list;
    }

    private static InsnList list(InsnList prefix, AbstractInsnNode ... nodes) {
        InsnList list = new InsnList();
        list.add(prefix);
        for (AbstractInsnNode node : nodes) {
            list.add(node);
        }
        return list;
    }

    private static void require(boolean condition, String message) {
        if (!condition) {
            throw new IllegalStateException(message);
        }
    }

    private static interface OptionalTransformer {
        public byte[] transform(byte[] var1);
    }
}

