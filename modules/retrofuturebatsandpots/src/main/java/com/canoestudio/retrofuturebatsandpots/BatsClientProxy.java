package com.canoestudio.retrofuturebatsandpots;

import com.canoestudio.retrofuturebatsandpots.client.model.ModelCaveBat;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public final class BatsClientProxy extends BatsCommonProxy {
    @Override
    public void preInit(FMLPreInitializationEvent event) {
        RenderingRegistry.registerEntityRenderingHandler(EntityBat.class,
                manager -> new RenderBat(manager));
    }

    private static final class RenderBat extends RenderLiving<EntityBat> {
        private static final ResourceLocation TEXTURE = new ResourceLocation(
                Tags.MOD_ID, "textures/entity/cave_bat.png");

        private RenderBat(RenderManager manager) {
            super(manager, new ModelCaveBat(), 0.25F);
        }

        @Override
        protected ResourceLocation getEntityTexture(EntityBat entity) {
            return TEXTURE;
        }
    }
}
