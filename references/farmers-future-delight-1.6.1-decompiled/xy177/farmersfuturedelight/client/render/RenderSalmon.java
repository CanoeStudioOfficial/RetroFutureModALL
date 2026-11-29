/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.entity.RenderLiving
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import xy177.farmersfuturedelight.client.model.ModelSalmon;
import xy177.farmersfuturedelight.common.entity.EntitySalmon;

public class RenderSalmon
extends RenderLiving<EntitySalmon> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/fish/salmon.png");

    public RenderSalmon(RenderManager manager) {
        super(manager, (ModelBase)new ModelSalmon(), 0.4f);
    }

    protected ResourceLocation getEntityTexture(EntitySalmon entity) {
        return TEXTURE;
    }

    protected void applyRotations(EntitySalmon entity, float ageInTicks, float rotationYaw, float partialTicks) {
        super.func_77043_a((EntityLivingBase)entity, ageInTicks, rotationYaw, partialTicks);
        float amplitude = entity.func_70090_H() ? 1.0f : 1.3f;
        float speed = entity.func_70090_H() ? 1.0f : 1.7f;
        GlStateManager.func_179114_b((float)(amplitude * 4.3f * MathHelper.func_76126_a((float)(speed * 0.6f * ageInTicks))), (float)0.0f, (float)1.0f, (float)0.0f);
        if (!entity.func_70090_H()) {
            GlStateManager.func_179109_b((float)0.2f, (float)0.1f, (float)0.0f);
            GlStateManager.func_179114_b((float)90.0f, (float)0.0f, (float)0.0f, (float)1.0f);
        }
    }

    protected void preRenderCallback(EntitySalmon entity, float partialTickTime) {
        float scale = entity.getSalmonScale();
        GlStateManager.func_179152_a((float)scale, (float)scale, (float)scale);
    }
}

