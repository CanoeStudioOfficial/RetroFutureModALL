package com.canoestudio.retrofuturenetherupdate;

import com.canoestudio.retrofuturecore.client.render.RenderHoglin;
import com.canoestudio.retrofuturecore.client.render.RenderPiglin;
import com.canoestudio.retrofuturecore.client.render.RenderStrider;
import com.canoestudio.retrofuturecore.common.block.BlockCampfire;
import com.canoestudio.retrofuturecore.common.block.BlockLantern;
import com.canoestudio.retrofuturecore.common.entity.EntityHoglin;
import com.canoestudio.retrofuturecore.common.entity.EntityPiglin;
import com.canoestudio.retrofuturecore.common.entity.EntityPiglinBrute;
import com.canoestudio.retrofuturecore.common.entity.EntityStrider;
import com.canoestudio.retrofuturecore.common.entity.EntityZoglin;
import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.StateMap;
import net.minecraft.item.Item;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID, value = Side.CLIENT)
public final class NetherClientProxy extends NetherCommonProxy {
    @Override
    public void preInit(FMLPreInitializationEvent event) {
        super.preInit(event);
        RenderingRegistry.registerEntityRenderingHandler(EntityPiglin.class,
                RenderPiglin::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityPiglinBrute.class,
                RenderPiglin::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityStrider.class,
                RenderStrider::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityHoglin.class,
                manager -> new RenderHoglin<>(manager));
        RenderingRegistry.registerEntityRenderingHandler(EntityZoglin.class,
                manager -> new RenderHoglin<>(manager));
    }

    @SubscribeEvent
    public static void onModelRegistry(ModelRegistryEvent event) {
        registerItemModel(RFCItems.SOUL_CAMPFIRE);
        registerItemModel(RFCItems.SOUL_LANTERN);
        ModelLoader.setCustomStateMapper(RFCBlocks.SOUL_CAMPFIRE, new StateMap.Builder()
                .ignore(BlockCampfire.SIGNAL_FIRE, BlockCampfire.WATERLOGGED).build());
        ModelLoader.setCustomStateMapper(RFCBlocks.SOUL_LANTERN, new StateMap.Builder()
                .ignore(BlockLantern.WATERLOGGED).build());
    }

    private static void registerItemModel(Item item) {
        if (RFCItems.isItemRegistered(item)) {
            ModelLoader.setCustomModelResourceLocation(item, 0,
                    new ModelResourceLocation(item.getRegistryName(), "inventory"));
        }
    }
}
