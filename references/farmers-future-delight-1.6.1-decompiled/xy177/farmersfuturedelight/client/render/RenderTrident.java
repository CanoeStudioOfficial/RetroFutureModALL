/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.culling.ICamera
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.AxisAlignedBB
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import xy177.farmersfuturedelight.client.model.ModelTrident;
import xy177.farmersfuturedelight.common.entity.EntityTrident;

public class RenderTrident
extends Render<EntityTrident> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/trident.png");
    private final ModelTrident model = new ModelTrident();

    public RenderTrident(RenderManager manager) {
        super(manager);
    }

    public boolean shouldRender(EntityTrident trident, ICamera camera, double camX, double camY, double camZ) {
        AxisAlignedBB bounds = trident.func_174813_aQ().func_186662_g(1.5);
        return trident.func_145770_h(camX, camY, camZ) && (trident.field_70158_ak || camera.func_78546_a(bounds));
    }

    public void doRender(EntityTrident trident, double x, double y, double z, float entityYaw, float partialTicks) {
        this.func_180548_c((Entity)trident);
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)((float)x), (float)((float)y), (float)((float)z));
        GlStateManager.func_179114_b((float)(trident.field_70126_B + (trident.field_70177_z - trident.field_70126_B) * partialTicks - 90.0f), (float)0.0f, (float)1.0f, (float)0.0f);
        GlStateManager.func_179114_b((float)(trident.field_70127_C + (trident.field_70125_A - trident.field_70127_C) * partialTicks + 90.0f), (float)0.0f, (float)0.0f, (float)1.0f);
        this.model.render();
        GlStateManager.func_179121_F();
        super.func_76986_a((Entity)trident, x, y, z, entityYaw, partialTicks);
    }

    protected ResourceLocation getEntityTexture(EntityTrident entity) {
        return TEXTURE;
    }
}

