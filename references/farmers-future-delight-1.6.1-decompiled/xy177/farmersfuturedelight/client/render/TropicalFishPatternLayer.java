/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import xy177.farmersfuturedelight.client.model.ModelTropicalFishA;
import xy177.farmersfuturedelight.client.model.ModelTropicalFishB;
import xy177.farmersfuturedelight.client.render.RenderTropicalFish;
import xy177.farmersfuturedelight.common.entity.EntityTropicalFish;

public class TropicalFishPatternLayer
implements LayerRenderer<EntityTropicalFish> {
    private final RenderTropicalFish renderer;
    private final ModelTropicalFishA modelA = new ModelTropicalFishA(0.008f);
    private final ModelTropicalFishB modelB = new ModelTropicalFishB(0.008f);

    public TropicalFishPatternLayer(RenderTropicalFish renderer) {
        this.renderer = renderer;
    }

    public void doRenderLayer(EntityTropicalFish entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        if (entity.func_82150_aj()) {
            return;
        }
        ModelBase model = entity.getShape() == 0 ? this.modelA : this.modelB;
        this.renderer.bindPatternTexture(entity.getPatternTexture());
        float[] color = entity.getPatternColorComponents();
        GlStateManager.func_179131_c((float)color[0], (float)color[1], (float)color[2], (float)1.0f);
        model.func_178686_a(this.renderer.func_177087_b());
        model.func_78086_a((EntityLivingBase)entity, limbSwing, limbSwingAmount, partialTicks);
        model.func_78088_a((Entity)entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
    }

    public boolean func_177142_b() {
        return true;
    }
}

