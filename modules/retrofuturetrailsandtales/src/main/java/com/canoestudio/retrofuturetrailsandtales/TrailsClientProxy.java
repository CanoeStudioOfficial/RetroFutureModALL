package com.canoestudio.retrofuturetrailsandtales;

import com.canoestudio.retrofuturetrailsandtales.client.render.RenderCamel;
import com.canoestudio.retrofuturetrailsandtales.client.render.RenderDecoratedPot;
import com.canoestudio.retrofuturetrailsandtales.client.render.RenderSniffer;
import com.canoestudio.retrofuturetrailsandtales.client.render.RenderTrailsFutureBoat;
import com.canoestudio.retrofuturetrailsandtales.client.render
        .RenderTrailsPiglinHead;
import com.canoestudio.retrofuturetrailsandtales.client.render
        .RenderBrushableContents;
import com.canoestudio.retrofuturetrailsandtales.client.particle
        .ParticleCherryLeaf;
import com.canoestudio.retrofuturetrailsandtales.block.TrailsCherryLeaves;
import com.canoestudio.retrofuturetrailsandtales.block.TrailsCherrySaplingBlock;
import com.canoestudio.retrofuturetrailsandtales.common.entity.EntityCamel;
import com.canoestudio.retrofuturetrailsandtales.common.entity.EntitySniffer;
import com.canoestudio.retrofuturetrailsandtales.common.entity.TrailsChestBoat;
import com.canoestudio.retrofuturetrailsandtales.common.entity.TrailsFutureBoat;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockLeaves;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.StateMap;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.item.Item;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import com.canoestudio.retrofuturecore.client.render.RenderSign;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID, value = Side.CLIENT)
public final class TrailsClientProxy extends TrailsCommonProxy {
    @Override
    public void preInit(FMLPreInitializationEvent event) {
        RenderingRegistry.registerEntityRenderingHandler(EntitySniffer.class,
                RenderSniffer::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityCamel.class,
                RenderCamel::new);
        RenderingRegistry.registerEntityRenderingHandler(
                TrailsFutureBoat.class, RenderTrailsFutureBoat::new);
        RenderingRegistry.registerEntityRenderingHandler(
                TrailsChestBoat.class, RenderTrailsFutureBoat::new);
        ClientRegistry.bindTileEntitySpecialRenderer(
                com.canoestudio.retrofuturetrailsandtales.tile
                        .TrailsDecoratedPotTileEntity.class,
                new RenderDecoratedPot());
        TrailsItems.DECORATED_POT.setTileEntityItemStackRenderer(
                new RenderDecoratedPot.ItemRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer(
                com.canoestudio.retrofuturetrailsandtales.tile
                        .TrailsHangingSignTileEntity.class,
                new RenderSign());
        ClientRegistry.bindTileEntitySpecialRenderer(
                com.canoestudio.retrofuturetrailsandtales.tile
                        .TrailsBrushableTileEntity.class,
                new RenderBrushableContents());
        ClientRegistry.bindTileEntitySpecialRenderer(
                com.canoestudio.retrofuturetrailsandtales.tile
                        .TrailsPiglinHeadTileEntity.class,
                new RenderTrailsPiglinHead());
        TrailsItems.PIGLIN_HEAD.setTileEntityItemStackRenderer(
                new RenderTrailsPiglinHead.ItemRenderer());
    }

    @SubscribeEvent
    public static void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomStateMapper(TrailsBlocks.CHERRY_LEAVES,
                new StateMap.Builder().ignore(BlockLeaves.DECAYABLE,
                        BlockLeaves.CHECK_DECAY,
                        TrailsCherryLeaves.WATERLOGGED).build());
        ModelLoader.setCustomStateMapper(TrailsBlocks.CHERRY_SAPLING,
                new StateMap.Builder().ignore(
                        TrailsCherrySaplingBlock.READY).build());
        ModelLoader.setCustomStateMapper(TrailsBlocks.CHERRY_DOOR,
                new StateMap.Builder().ignore(BlockDoor.POWERED).build());
        ModelLoader.setCustomStateMapper(TrailsBlocks.BAMBOO_DOOR,
                new StateMap.Builder().ignore(BlockDoor.POWERED).build());
        ModelLoader.setCustomStateMapper(TrailsBlocks.CHERRY_FENCE_GATE,
                new StateMap.Builder().ignore(BlockFenceGate.POWERED).build());
        ModelLoader.setCustomStateMapper(TrailsBlocks.BAMBOO_FENCE_GATE,
                new StateMap.Builder().ignore(BlockFenceGate.POWERED).build());
        ModelLoader.setCustomStateMapper(TrailsBlocks.CHERRY_SLAB,
                new StateMap.Builder().ignore(TrailsBlockTypes.TrailsSlab.VARIANT)
                        .build());
        ModelLoader.setCustomStateMapper(TrailsBlocks.BAMBOO_SLAB,
                new StateMap.Builder().ignore(TrailsBlockTypes.TrailsSlab.VARIANT)
                        .build());
        ModelLoader.setCustomStateMapper(TrailsBlocks.BAMBOO_MOSAIC_SLAB,
                new StateMap.Builder().ignore(TrailsBlockTypes.TrailsSlab.VARIANT)
                        .build());
        ModelLoader.setCustomStateMapper(TrailsBlocks.DECORATED_POT,
                new StateMap.Builder().ignore(
                        com.canoestudio.retrofuturetrailsandtales.block
                                .TrailsDecoratedPotBlock.FACING,
                        com.canoestudio.retrofuturetrailsandtales.block
                                .TrailsDecoratedPotBlock.CRACKED,
                        com.canoestudio.retrofuturetrailsandtales.block
                                .TrailsDecoratedPotBlock.WATERLOGGED)
                        .build());
        for (Item item : TrailsItems.all()) {
            if (item.getRegistryName() != null) {
                ModelLoader.setCustomModelResourceLocation(item, 0,
                        new ModelResourceLocation(item.getRegistryName(), "inventory"));
            }
        }
        for (Item item : TrailsArmorTrims.items()) {
            ModelResourceLocation location = new ModelResourceLocation(
                    item.getRegistryName(), "inventory");
            ModelLoader.setCustomModelResourceLocation(item, 0, location);
            com.canoestudio.retrofuturecore.client.model
                    .ArmorTrimItemModels.registerModel(item, location);
        }
    }

    @SubscribeEvent
    public static void stitchParticles(TextureStitchEvent.Pre event) {
        TextureMap map = event.getMap();
        ParticleCherryLeaf.stitchSprites(map);
    }
}
