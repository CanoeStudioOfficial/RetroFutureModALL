package com.canoestudio.retrofuturevillageandpillage;

import com.canoestudio.retrofuturecore.client.render.RenderBell;
import com.canoestudio.retrofuturecore.client.render.RenderCampfireContents;
import com.canoestudio.retrofuturecore.client.render.RenderCat;
import com.canoestudio.retrofuturecore.client.render.RenderCrossbowArrow;
import com.canoestudio.retrofuturecore.client.render.RenderFox;
import com.canoestudio.retrofuturecore.client.render.RenderLecternBook;
import com.canoestudio.retrofuturecore.client.render.RenderPanda;
import com.canoestudio.retrofuturecore.client.render.RenderPillager;
import com.canoestudio.retrofuturecore.client.render.RenderRavager;
import com.canoestudio.retrofuturecore.client.render.RenderTraderLlama;
import com.canoestudio.retrofuturecore.client.render.RenderWanderingTrader;
import com.canoestudio.retrofuturecore.common.block.BlockBell;
import com.canoestudio.retrofuturecore.common.block.BlockCampfire;
import com.canoestudio.retrofuturecore.common.block.BlockLantern;
import com.canoestudio.retrofuturecore.common.block.BlockLectern;
import com.canoestudio.retrofuturecore.common.block.BlockScaffolding;
import com.canoestudio.retrofuturecore.common.entity.EntityCat;
import com.canoestudio.retrofuturecore.common.entity.EntityCrossbowArrow;
import com.canoestudio.retrofuturecore.common.entity.EntityFox;
import com.canoestudio.retrofuturecore.common.entity.EntityPanda;
import com.canoestudio.retrofuturecore.common.entity.EntityPillager;
import com.canoestudio.retrofuturecore.common.entity.EntityRavager;
import com.canoestudio.retrofuturecore.common.entity.EntityTraderLlama;
import com.canoestudio.retrofuturecore.common.entity.EntityWanderingTrader;
import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import com.canoestudio.retrofuturecore.common.registry.RFCRaidContent;
import com.canoestudio.retrofuturecore.common.tile.TileEntityBell;
import com.canoestudio.retrofuturecore.common.tile.TileEntityCampfire;
import com.canoestudio.retrofuturecore.common.tile.TileEntityLectern;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.StateMap;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID, value = Side.CLIENT)
public final class VillageClientProxy extends VillageCommonProxy {
    @Override
    public void preInit(FMLPreInitializationEvent event) {
        RenderingRegistry.registerEntityRenderingHandler(EntityCat.class, RenderCat::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityFox.class, RenderFox::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityPanda.class, RenderPanda::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityPillager.class, RenderPillager::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityRavager.class, RenderRavager::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityWanderingTrader.class,
                RenderWanderingTrader::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityTraderLlama.class,
                RenderTraderLlama::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityCrossbowArrow.class,
                RenderCrossbowArrow::new);
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityCampfire.class,
                new RenderCampfireContents());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityBell.class, new RenderBell());
        ClientRegistry.bindTileEntitySpecialRenderer(TileEntityLectern.class,
                new RenderLecternBook());
    }

    @SubscribeEvent
    public static void onModelRegistry(ModelRegistryEvent event) {
        Item[] items = {RFCRaidContent.OMINOUS_BOTTLE,
                RFCItems.CAMPFIRE, RFCItems.SMOKER,
                RFCItems.BLAST_FURNACE, RFCItems.BARREL, RFCItems.COMPOSTER,
                RFCItems.STONECUTTER, RFCItems.GRINDSTONE, RFCItems.CARTOGRAPHY_TABLE,
                RFCItems.LOOM, RFCItems.LECTERN, RFCItems.FLETCHING_TABLE,
                RFCItems.SMITHING_TABLE, RFCItems.BELL, RFCItems.JIGSAW,
                RFCItems.LANTERN, RFCItems.BAMBOO, RFCItems.SCAFFOLDING, RFCItems.SWEET_BERRIES,
                RFCItems.CROSSBOW};
        for (Item item : items) {
            ModelLoader.setCustomModelResourceLocation(item, 0,
                    new ModelResourceLocation(item.getRegistryName(), "inventory"));
        }
        ModelBakery.registerItemVariants(RFCItems.CROSSBOW,
                id("crossbow_pulling_0"), id("crossbow_pulling_1"),
                id("crossbow_pulling_2"), id("crossbow_arrow"),
                id("crossbow_firework"));
        ModelLoader.setCustomStateMapper(RFCBlocks.CAMPFIRE, new StateMap.Builder()
                .ignore(BlockCampfire.SIGNAL_FIRE, BlockCampfire.WATERLOGGED).build());
        ModelLoader.setCustomStateMapper(RFCBlocks.SOUL_CAMPFIRE, new StateMap.Builder()
                .ignore(BlockCampfire.SIGNAL_FIRE, BlockCampfire.WATERLOGGED).build());
        ModelLoader.setCustomStateMapper(RFCBlocks.LANTERN, new StateMap.Builder()
                .ignore(BlockLantern.WATERLOGGED).build());
        ModelLoader.setCustomStateMapper(RFCBlocks.SOUL_LANTERN, new StateMap.Builder()
                .ignore(BlockLantern.WATERLOGGED).build());
        ModelLoader.setCustomStateMapper(RFCBlocks.LECTERN, new StateMap.Builder()
                .ignore(BlockLectern.POWERED).build());
        ModelLoader.setCustomStateMapper(RFCBlocks.BELL, new StateMap.Builder()
                .ignore(BlockBell.POWERED).build());
        ModelLoader.setCustomStateMapper(RFCBlocks.SCAFFOLDING, new StateMap.Builder()
                .ignore(BlockScaffolding.DISTANCE, BlockScaffolding.WATERLOGGED).build());
    }

    private static ResourceLocation id(String path) {
        return new ResourceLocation(Tags.MOD_ID, path);
    }
}
