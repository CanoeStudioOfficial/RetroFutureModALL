package com.canoestudio.retrofutureupdateaquatic;

import com.canoestudio.retrofuturecore.api.client.RFCParticleBridge;
import com.canoestudio.retrofuturecore.client.model.TridentBakedModel;
import com.canoestudio.retrofuturecore.client.particle.ParticleBubbleColumnUp;
import com.canoestudio.retrofuturecore.client.particle.ParticleConduit;
import com.canoestudio.retrofuturecore.client.render.DolphinCarriedItemLayer;
import com.canoestudio.retrofuturecore.client.render.LayerRiptide;
import com.canoestudio.retrofuturecore.client.render.RenderCod;
import com.canoestudio.retrofuturecore.client.render.RenderConduit;
import com.canoestudio.retrofuturecore.client.render.RenderConduitItem;
import com.canoestudio.retrofuturecore.client.render.RenderDolphin;
import com.canoestudio.retrofuturecore.client.render.RenderDrowned;
import com.canoestudio.retrofuturecore.client.render.RenderPufferfish;
import com.canoestudio.retrofuturecore.client.render.RenderSalmon;
import com.canoestudio.retrofuturecore.client.render.RenderTrident;
import com.canoestudio.retrofuturecore.client.render.RenderTridentItem;
import com.canoestudio.retrofuturecore.client.render.RenderTropicalFish;
import com.canoestudio.retrofuturecore.client.render.RenderTurtle;
import com.canoestudio.retrofuturecore.common.block.BlockConduit;
import com.canoestudio.retrofuturecore.common.block.BlockCoralPlant;
import com.canoestudio.retrofuturecore.common.block.BlockCoralWallFan;
import com.canoestudio.retrofuturecore.common.block.BlockFutureSlab;
import com.canoestudio.retrofuturecore.common.block.BlockFutureStairs;
import com.canoestudio.retrofuturecore.common.block.BlockKelp;
import com.canoestudio.retrofuturecore.common.block.BlockKelpYoung;
import com.canoestudio.retrofuturecore.common.block.BlockModernWall;
import com.canoestudio.retrofuturecore.common.entity.EntityCod;
import com.canoestudio.retrofuturecore.common.entity.EntityDolphin;
import com.canoestudio.retrofuturecore.common.entity.EntityDrowned;
import com.canoestudio.retrofuturecore.common.entity.EntityPufferfish;
import com.canoestudio.retrofuturecore.common.entity.EntitySalmon;
import com.canoestudio.retrofuturecore.common.entity.EntityTrident;
import com.canoestudio.retrofuturecore.common.entity.EntityTropicalFish;
import com.canoestudio.retrofuturecore.common.entity.EntityTurtle;
import com.canoestudio.retrofuturecore.common.tile.TileEntityConduit;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.properties.IProperty;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.StateMap;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import com.canoestudio.retrofuturecore.common.block.BlockBubbleColumn;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.world.World;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID, value = Side.CLIENT)
public final class AquaticClientEvents {
    private AquaticClientEvents() {
    }

    public static void preInit(FMLPreInitializationEvent event) {
        RenderingRegistry.registerEntityRenderingHandler(EntityTurtle.class, RenderTurtle::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityCod.class, RenderCod::new);
        RenderingRegistry.registerEntityRenderingHandler(EntitySalmon.class, RenderSalmon::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityPufferfish.class,
                RenderPufferfish::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityTropicalFish.class,
                RenderTropicalFish::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityDolphin.class, RenderDolphin::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityDrowned.class, RenderDrowned::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityTrident.class, RenderTrident::new);
    }

    public static void init(FMLInitializationEvent event) {
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityConduit.class, new RenderConduit());
        AquaticItems.CONDUIT.setTileEntityItemStackRenderer(new RenderConduitItem());
        AquaticItems.TRIDENT.setTileEntityItemStackRenderer(new RenderTridentItem());
        for (RenderPlayer renderer : Minecraft.getMinecraft()
                .getRenderManager().getSkinMap().values()) {
            renderer.addLayer(new LayerRiptide(renderer));
        }
        RFCParticleBridge.install(new RFCParticleBridge.Factory() {
            @Override
            public void spawnConduit(World world, double x, double y,
                                     double z, double motionX, double motionY, double motionZ) {
                Minecraft.getMinecraft().effectRenderer.addEffect(ParticleConduit.create(
                        world, x, y, z, motionX, motionY, motionZ));
            }

            @Override
            public void spawnBubbleColumn(World world, double x, double y,
                                          double z, double motionX, double motionY,
                                          double motionZ) {
                Minecraft.getMinecraft().effectRenderer.addEffect(ParticleBubbleColumnUp.create(
                        world, x, y, z, motionX, motionY, motionZ));
            }
        });
    }

    @SubscribeEvent
    public static void registerModels(ModelRegistryEvent event) {
        registerModel(AquaticItems.KELP, "kelp");
        registerModel(AquaticItems.DRIED_KELP, "dried_kelp");
        registerModel(AquaticItems.DRIED_KELP_BLOCK, "dried_kelp_block");
        registerModel(AquaticItems.SEAGRASS, "seagrass");
        registerModel(AquaticItems.SEA_PICKLE, "sea_pickle");
        registerModels(AquaticItems.CORAL_BLOCK_ITEMS);
        registerModels(AquaticItems.DEAD_CORAL_BLOCK_ITEMS);
        registerModels(AquaticItems.CORAL_ITEMS);
        registerModels(AquaticItems.DEAD_CORAL_ITEMS);
        registerModels(AquaticItems.CORAL_FAN_ITEMS);
        registerModels(AquaticItems.DEAD_CORAL_FAN_ITEMS);
        registerModel(AquaticItems.BLUE_ICE, "blue_ice");
        registerModels(AquaticItems.PRISMARINE_STAIR_ITEMS);
        registerModels(AquaticItems.PRISMARINE_SLAB_ITEMS);
        registerModel(AquaticItems.PRISMARINE_WALL, "prismarine_wall");
        registerModel(AquaticItems.NAUTILUS_SHELL, "nautilus_shell");
        registerModel(AquaticItems.HEART_OF_THE_SEA, "heart_of_the_sea");
        registerModel(AquaticItems.CONDUIT, "conduit");
        registerModel(AquaticItems.TRIDENT, "trident");
        ModelBakery.registerItemVariants(AquaticItems.TRIDENT,
                new ResourceLocation(Tags.MOD_ID, "trident_in_hand"),
                new ResourceLocation(Tags.MOD_ID, "trident_throwing"));
        registerModels(AquaticItems.FISH_BUCKETS);
        registerModel(AquaticItems.TURTLE_EGG, "turtle_egg");
        registerModel(AquaticItems.TURTLE_SCUTE, "turtle_scute");
        registerModel(AquaticItems.TURTLE_HELMET, "turtle_helmet");

        mapper(AquaticBlocks.KELP,
                new StateMap.Builder().ignore(BlockLiquid.LEVEL, BlockKelp.AGE).build());
        mapper(AquaticBlocks.KELP_YOUNG,
                new StateMap.Builder().ignore(BlockLiquid.LEVEL, BlockKelpYoung.AGE).build());
        mapper(AquaticBlocks.KELP_PLANT, new StateMap.Builder().ignore(BlockLiquid.LEVEL).build());
        mapper(AquaticBlocks.SEAGRASS, new StateMap.Builder().ignore(BlockLiquid.LEVEL).build());
        mapper(AquaticBlocks.TALL_SEAGRASS,
                new StateMap.Builder().ignore(BlockLiquid.LEVEL).build());
        mapper(AquaticBlocks.SEA_PICKLE,
                new StateMap.Builder().ignore(BlockLiquid.LEVEL).build());
        mapper(AquaticBlocks.CORALS, BlockCoralPlant.WATERLOGGED);
        mapper(AquaticBlocks.DEAD_CORALS, BlockCoralPlant.WATERLOGGED);
        mapper(AquaticBlocks.CORAL_FANS, BlockCoralPlant.WATERLOGGED);
        mapper(AquaticBlocks.DEAD_CORAL_FANS, BlockCoralPlant.WATERLOGGED);
        mapper(AquaticBlocks.CORAL_WALL_FANS, BlockCoralWallFan.WATERLOGGED);
        mapper(AquaticBlocks.DEAD_CORAL_WALL_FANS, BlockCoralWallFan.WATERLOGGED);
        mapper(AquaticBlocks.CONDUIT,
                new StateMap.Builder().ignore(BlockLiquid.LEVEL,
                        BlockConduit.WATERLOGGED).build());
        mapper(AquaticBlocks.BUBBLE_COLUMN,
                new StateMap.Builder().ignore(
                        BlockBubbleColumn.DRAG).build());
        mapper(AquaticBlocks.PRISMARINE_WALL,
                new StateMap.Builder().ignore(BlockLiquid.LEVEL,
                        BlockModernWall.WATERLOGGED).build());
        for (Block stair : AquaticBlocks.PRISMARINE_STAIRS) {
            mapper(stair, new StateMap.Builder().ignore(BlockLiquid.LEVEL,
                    BlockFutureStairs.WATERLOGGED).build());
        }
        for (Block slab : AquaticBlocks.PRISMARINE_SLABS) {
            mapper(slab, new StateMap.Builder().ignore(BlockLiquid.LEVEL,
                    BlockFutureSlab.WATERLOGGED).build());
        }

    }

    @SubscribeEvent
    public static void bakeModels(ModelBakeEvent event) {
        ModelResourceLocation flatLocation =
                new ModelResourceLocation(Tags.MOD_ID + ":trident", "inventory");
        ModelResourceLocation handLocation =
                new ModelResourceLocation(Tags.MOD_ID + ":trident_in_hand", "inventory");
        ModelResourceLocation throwingLocation =
                new ModelResourceLocation(Tags.MOD_ID + ":trident_throwing", "inventory");
        IBakedModel flat = event.getModelRegistry().getObject(flatLocation);
        IBakedModel hand = event.getModelRegistry().getObject(handLocation);
        IBakedModel throwing = event.getModelRegistry().getObject(throwingLocation);
        if (flat != null && hand != null && throwing != null) {
            event.getModelRegistry().putObject(flatLocation,
                    new TridentBakedModel(flat, hand, throwing));
        }
    }

    @SubscribeEvent
    public static void stitchTextures(TextureStitchEvent.Pre event) {
        event.getMap().registerSprite(new ResourceLocation(Tags.MOD_ID,
                "entity/conduit/break_particle"));
    }

    private static void registerModel(Item item, String path) {
        ModelLoader.setCustomModelResourceLocation(item, 0,
                new ModelResourceLocation(Tags.MOD_ID + ":" + path, "inventory"));
    }

    private static void registerModels(Item[] items) {
        for (Item item : items) {
            if (item.getRegistryName() != null) {
                registerModel(item, item.getRegistryName().getPath());
            }
        }
    }

    private static void mapper(Block[] blocks, IProperty<?> property) {
        for (Block block : blocks) {
            mapper(block, new StateMap.Builder().ignore(BlockLiquid.LEVEL, property).build());
        }
    }

    private static void mapper(Block block, StateMapperBase mapper) {
        ModelLoader.setCustomStateMapper(block, mapper);
    }
}
