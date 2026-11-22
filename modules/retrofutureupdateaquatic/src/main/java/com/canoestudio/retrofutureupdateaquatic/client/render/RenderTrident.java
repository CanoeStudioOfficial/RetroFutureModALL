package com.canoestudio.retrofutureupdateaquatic.client.render;

import com.canoestudio.retrofutureupdateaquatic.RetroFutureUpdateAquatic;
import com.canoestudio.retrofutureupdateaquatic.client.model.ModelTrident;
import com.canoestudio.retrofutureupdateaquatic.entity.EntityThrownTrident;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;

public class RenderTrident extends Render<EntityThrownTrident> {

    private static final ResourceLocation TEXTURE = new ResourceLocation(
        RetroFutureUpdateAquatic.ID, "textures/entity/trident.png");
    private final ModelTrident model = new ModelTrident();

    public RenderTrident(RenderManager manager) {
        super(manager);
    }

    @Override
    public boolean shouldRender(EntityThrownTrident trident, ICamera camera,
            double cameraX, double cameraY, double cameraZ) {
        AxisAlignedBB bounds = trident.getEntityBoundingBox().grow(1.5D);
        return trident.isInRangeToRender3d(cameraX, cameraY, cameraZ)
            && (trident.ignoreFrustumCheck || camera.isBoundingBoxInFrustum(bounds));
    }

    @Override
    public void doRender(EntityThrownTrident trident, double x, double y, double z,
            float entityYaw, float partialTicks) {
        this.bindEntityTexture(trident);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.pushMatrix();
        GlStateManager.translate((float) x, (float) y, (float) z);
        GlStateManager.rotate(trident.prevRotationYaw
            + (trident.rotationYaw - trident.prevRotationYaw) * partialTicks - 90.0F,
            0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(trident.prevRotationPitch
            + (trident.rotationPitch - trident.prevRotationPitch) * partialTicks + 90.0F,
            0.0F, 0.0F, 1.0F);
        this.model.render();
        GlStateManager.popMatrix();
        super.doRender(trident, x, y, z, entityYaw, partialTicks);
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityThrownTrident entity) {
        return TEXTURE;
    }
}
