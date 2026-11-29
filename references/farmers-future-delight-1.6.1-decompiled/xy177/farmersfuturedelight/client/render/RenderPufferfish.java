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
import xy177.farmersfuturedelight.client.model.ModelPufferfish;
import xy177.farmersfuturedelight.common.entity.EntityPufferfish;

public class RenderPufferfish
extends RenderLiving<EntityPufferfish> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/fish/pufferfish.png");
    private final ModelBase[] models = new ModelBase[]{new ModelPufferfish(0), new ModelPufferfish(1), new ModelPufferfish(2)};

    public RenderPufferfish(RenderManager manager) {
        super(manager, (ModelBase)new ModelPufferfish(2), 0.1f);
    }

    public void doRender(EntityPufferfish entity, double x, double y, double z, float entityYaw, float partialTicks) {
        int state = entity.getPuffState();
        this.field_77045_g = this.models[state];
        this.field_76989_e = 0.1f + 0.1f * (float)state;
        super.func_76986_a((EntityLiving)entity, x, y, z, entityYaw, partialTicks);
    }

    protected ResourceLocation getEntityTexture(EntityPufferfish entity) {
        return TEXTURE;
    }

    protected void applyRotations(EntityPufferfish entity, float ageInTicks, float rotationYaw, float partialTicks) {
        GlStateManager.func_179109_b((float)0.0f, (float)(MathHelper.func_76134_b((float)(ageInTicks * 0.05f)) * 0.08f), (float)0.0f);
        super.func_77043_a((EntityLivingBase)entity, ageInTicks, rotationYaw, partialTicks);
    }
}

