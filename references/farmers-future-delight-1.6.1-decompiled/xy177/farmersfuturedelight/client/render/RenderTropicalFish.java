/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.entity.RenderLiving
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import xy177.farmersfuturedelight.client.model.ModelTropicalFishA;
import xy177.farmersfuturedelight.client.model.ModelTropicalFishB;
import xy177.farmersfuturedelight.client.render.TropicalFishPatternLayer;
import xy177.farmersfuturedelight.common.entity.EntityTropicalFish;

public class RenderTropicalFish
extends RenderLiving<EntityTropicalFish> {
    private final ModelTropicalFishA modelA = new ModelTropicalFishA();
    private final ModelTropicalFishB modelB = new ModelTropicalFishB();

    public RenderTropicalFish(RenderManager manager) {
        super(manager, (ModelBase)new ModelTropicalFishA(), 0.15f);
        this.func_177094_a(new TropicalFishPatternLayer(this));
    }

    public void doRender(EntityTropicalFish entity, double x, double y, double z, float entityYaw, float partialTicks) {
        this.field_77045_g = entity.getShape() == 0 ? this.modelA : this.modelB;
        float[] color = entity.getBaseColorComponents();
        GlStateManager.func_179131_c((float)color[0], (float)color[1], (float)color[2], (float)1.0f);
        super.func_76986_a((EntityLiving)entity, x, y, z, entityYaw, partialTicks);
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
    }

    protected ResourceLocation getEntityTexture(EntityTropicalFish entity) {
        return entity.getBaseTexture();
    }

    protected void applyRotations(EntityTropicalFish entity, float ageInTicks, float rotationYaw, float partialTicks) {
        super.func_77043_a((EntityLivingBase)entity, ageInTicks, rotationYaw, partialTicks);
        GlStateManager.func_179114_b((float)(4.3f * MathHelper.func_76126_a((float)(0.6f * ageInTicks))), (float)0.0f, (float)1.0f, (float)0.0f);
        if (!entity.func_70090_H()) {
            GlStateManager.func_179109_b((float)0.2f, (float)0.1f, (float)0.0f);
            GlStateManager.func_179114_b((float)90.0f, (float)0.0f, (float)0.0f, (float)1.0f);
        }
    }

    public void bindPatternTexture(ResourceLocation texture) {
        this.func_110776_a(texture);
    }

    public ModelBase patternModel(EntityTropicalFish entity) {
        return entity.getShape() == 0 ? new ModelTropicalFishA(0.008f) : new ModelTropicalFishB(0.008f);
    }
}

