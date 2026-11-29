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
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.ResourceLocation;
import xy177.farmersfuturedelight.client.model.ModelCamel;
import xy177.farmersfuturedelight.common.entity.EntityCamel;

public final class RenderCamel
extends RenderLiving<EntityCamel> {
    private static final ResourceLocation ADULT = RenderCamel.texture("camel/camel.png");
    private static final ResourceLocation BABY = RenderCamel.texture("camel/camel_baby.png");
    private static final ResourceLocation SADDLE = RenderCamel.texture("equipment/camel_saddle/saddle.png");
    private final ModelCamel adult;
    private final ModelCamel baby = new ModelCamel(true);

    public RenderCamel(RenderManager manager) {
        super(manager, (ModelBase)new ModelCamel(false), 0.7f);
        this.adult = (ModelCamel)this.field_77045_g;
        this.func_177094_a(new SaddleLayer());
    }

    private static ResourceLocation texture(String path) {
        return new ResourceLocation("farmers_future_delight", "textures/entity/" + path);
    }

    public void doRender(EntityCamel entity, double x, double y, double z, float yaw, float partialTicks) {
        this.field_77045_g = entity.func_70631_g_() ? this.baby : this.adult;
        this.field_76989_e = entity.func_70631_g_() ? 0.42f : 0.7f;
        super.func_76986_a((EntityLiving)entity, x, y, z, yaw, partialTicks);
    }

    protected ResourceLocation getEntityTexture(EntityCamel entity) {
        return entity.func_70631_g_() ? BABY : ADULT;
    }

    private final class SaddleLayer
    implements LayerRenderer<EntityCamel> {
        private SaddleLayer() {
        }

        public void doRenderLayer(EntityCamel entity, float limbSwing, float limbSwingAmount, float partialTicks, float age, float yaw, float pitch, float scale) {
            if (entity.func_70631_g_() || entity.func_82150_aj() || !entity.func_110257_ck()) {
                return;
            }
            RenderCamel.this.func_110776_a(SADDLE);
            RenderCamel.this.adult.renderEquipment(entity, age, yaw, pitch, scale);
        }

        public boolean func_177142_b() {
            return false;
        }
    }
}

