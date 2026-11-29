/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.entity.RenderLiving
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import xy177.farmersfuturedelight.client.model.ModelStrider;
import xy177.farmersfuturedelight.common.entity.EntityStrider;

public final class RenderStrider
extends RenderLiving<EntityStrider> {
    private final ModelBase adultModel = new ModelStrider(false, 0.0f);
    private final ModelBase babyModel = new ModelStrider(true, 0.0f);

    public RenderStrider(RenderManager manager) {
        super(manager, (ModelBase)new ModelStrider(false, 0.0f), 0.5f);
        this.func_177094_a(new SaddleLayer());
    }

    public void doRender(EntityStrider entity, double posX, double posY, double posZ, float yaw, float partialTicks) {
        this.field_77045_g = entity.func_70631_g_() ? this.babyModel : this.adultModel;
        this.field_76989_e = entity.func_70631_g_() ? 0.25f : 0.5f;
        super.func_76986_a((EntityLiving)entity, posX, posY, posZ, yaw, partialTicks);
    }

    protected ResourceLocation getEntityTexture(EntityStrider entity) {
        return new ResourceLocation("farmers_future_delight", "textures/entity/strider/strider" + (entity.isCold() ? "_cold" : "") + (entity.func_70631_g_() ? "_baby" : "") + ".png");
    }

    protected void applyRotations(EntityStrider entity, float age, float yaw, float partialTicks) {
        if (entity.isCold()) {
            yaw += (float)(Math.cos((double)age * 3.25) * Math.PI * 0.4);
        }
        super.func_77043_a((EntityLivingBase)entity, age, yaw, partialTicks);
    }

    private final class SaddleLayer
    implements LayerRenderer<EntityStrider> {
        private final ModelBase model = new ModelStrider(false, 0.05f);

        private SaddleLayer() {
        }

        public void doRenderLayer(EntityStrider entity, float swing, float swingAmount, float partialTicks, float age, float headYaw, float pitch, float scale) {
            if (!entity.isSaddled() || entity.func_70631_g_() || entity.func_82150_aj()) {
                return;
            }
            RenderStrider.this.func_110776_a(new ResourceLocation("farmers_future_delight", "textures/entity/equipment/strider_saddle/saddle.png"));
            GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            this.model.func_178686_a(RenderStrider.this.func_177087_b());
            this.model.func_78088_a((Entity)entity, swing, swingAmount, age, headYaw, pitch, scale);
        }

        public boolean func_177142_b() {
            return false;
        }
    }
}

