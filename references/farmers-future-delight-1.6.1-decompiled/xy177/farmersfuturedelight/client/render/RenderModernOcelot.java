/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.client.renderer.entity.RenderLivingBase
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.entity.RenderOcelot
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.passive.EntityOcelot
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.client.event.RenderLivingEvent$Pre
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 */
package xy177.farmersfuturedelight.client.render;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderOcelot;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import xy177.farmersfuturedelight.client.render.FFDRenderLayerBridge;
import xy177.farmersfuturedelight.client.render.ModelCat;
import xy177.farmersfuturedelight.common.FFDConfig;

public final class RenderModernOcelot
extends RenderOcelot {
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/cat/ocelot.png");
    private static RenderModernOcelot renderer;
    private final FFDRenderLayerBridge<EntityOcelot> externalLayers = new FFDRenderLayerBridge();

    private RenderModernOcelot(RenderManager manager) {
        super(manager);
        this.field_77045_g = new ModelCat();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static void renderOcelot(RenderLivingEvent.Pre<?> event) {
        if (FFDConfig.catMode == FFDConfig.FeatureMode.DISABLED || event.getRenderer().getClass() != RenderOcelot.class) {
            return;
        }
        List layers = (List)ObfuscationReflectionHelper.getPrivateValue(RenderLivingBase.class, (Object)event.getRenderer(), (String)"field_177097_h");
        for (LayerRenderer layer : layers) {
            if (layer.getClass().getName().startsWith("net.minecraft.client.renderer.entity.") || FFDRenderLayerBridge.supports(layer)) continue;
            return;
        }
        if (renderer == null) {
            renderer = new RenderModernOcelot(Minecraft.func_71410_x().func_175598_ae());
        }
        if (!RenderModernOcelot.renderer.externalLayers.synchronize((RenderLivingBase<EntityOcelot>)renderer, layers, RenderModernOcelot.renderer.field_177097_h)) {
            return;
        }
        if (!FFDRenderLayerBridge.cancelOriginalRender(event)) {
            return;
        }
        renderer.func_188297_a((Boolean)ObfuscationReflectionHelper.getPrivateValue(Render.class, (Object)event.getRenderer(), (String)"field_188301_f"));
        try {
            renderer.func_76986_a((EntityLiving)((EntityOcelot)event.getEntity()), event.getX(), event.getY(), event.getZ(), event.getEntity().field_70177_z, event.getPartialRenderTick());
        }
        finally {
            renderer.func_188297_a(false);
        }
    }

    protected ResourceLocation func_110775_a(EntityOcelot entity) {
        return entity.func_70909_n() ? super.func_110775_a(entity) : TEXTURE;
    }
}

