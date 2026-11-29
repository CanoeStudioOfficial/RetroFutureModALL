/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.entity.RenderLiving
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.util.ResourceLocation
 */
package com.canoestudio.retrofuturetrailsandtales.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.ResourceLocation;
import com.canoestudio.retrofuturetrailsandtales.client.model.ModelCamel;
import com.canoestudio.retrofuturetrailsandtales.common.entity.EntityCamel;

public final class RenderCamel
extends RenderLiving<EntityCamel> {
    private static final ResourceLocation ADULT = RenderCamel.texture("camel/camel.png");
    private static final ResourceLocation BABY = RenderCamel.texture("camel/camel_baby.png");
    private static final ResourceLocation SADDLE = RenderCamel.texture("equipment/camel_saddle/saddle.png");
    private final ModelCamel adult;
    private final ModelCamel baby = new ModelCamel(true);

    public RenderCamel(RenderManager manager) {
        super(manager, (ModelBase)new ModelCamel(false), 0.7f);
        this.adult = (ModelCamel)this.mainModel;
        this.addLayer(new SaddleLayer());
    }

    private static ResourceLocation texture(String path) {
        return new ResourceLocation("retrofuturetrailsandtales", "textures/entity/" + path);
    }

    public void doRender(EntityCamel entity, double x, double y, double z, float yaw, float partialTicks) {
        this.mainModel = entity.isChild() ? this.baby : this.adult;
        this.shadowSize = entity.isChild() ? 0.42f : 0.7f;
        super.doRender(entity, x, y, z, yaw, partialTicks);
    }

    protected ResourceLocation getEntityTexture(EntityCamel entity) {
        return entity.isChild() ? BABY : ADULT;
    }

    private final class SaddleLayer
    implements LayerRenderer<EntityCamel> {
        private SaddleLayer() {
        }

        public void doRenderLayer(EntityCamel entity, float limbSwing, float limbSwingAmount, float partialTicks, float age, float yaw, float pitch, float scale) {
            if (entity.isChild() || entity.isInvisible() || !entity.isHorseSaddled()) {
                return;
            }
            RenderCamel.this.bindTexture(SADDLE);
            RenderCamel.this.adult.renderEquipment(entity, age, yaw, pitch, scale);
        }

        public boolean shouldCombineTextures() {
            return false;
        }
    }
}

