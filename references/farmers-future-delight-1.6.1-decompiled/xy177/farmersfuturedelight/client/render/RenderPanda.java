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
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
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
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.client.render.LayerPandaHeldItem;
import xy177.farmersfuturedelight.client.render.ModelPanda;
import xy177.farmersfuturedelight.common.entity.EntityPanda;

@SideOnly(value=Side.CLIENT)
public class RenderPanda
extends RenderLiving<EntityPanda> {
    private final ModelPanda adultModel;
    private final ModelPanda babyModel = new ModelPanda(true);

    public RenderPanda(RenderManager manager) {
        this(manager, new ModelPanda());
    }

    private RenderPanda(RenderManager manager, ModelPanda model) {
        super(manager, (ModelBase)model, 0.9f);
        this.adultModel = model;
        this.func_177094_a(new LayerPandaHeldItem());
    }

    public void doRender(EntityPanda entity, double xPosition, double yPosition, double zPosition, float entityYaw, float partialTicks) {
        this.field_77045_g = entity.func_70631_g_() ? this.babyModel : this.adultModel;
        super.func_76986_a((EntityLiving)entity, xPosition, yPosition, zPosition, entityYaw, partialTicks);
    }

    protected void applyRotations(EntityPanda entity, float ageInTicks, float rotationYaw, float partialTicks) {
        float onBack;
        super.func_77043_a((EntityLivingBase)entity, ageInTicks, rotationYaw, partialTicks);
        int rollPosition = entity.getRollTicks();
        if (rollPosition > 0 && rollPosition < 32) {
            float height;
            int phase = rollPosition / 8;
            float angle = (float)phase * 90.0f + (float)(rollPosition - phase * 8) * 90.0f / 7.0f;
            if (rollPosition + 1 < (phase + 1) * 8) {
                angle += partialTicks * 90.0f / 7.0f;
            }
            float f = height = entity.func_70631_g_() ? 0.3f : 0.8f;
            float translation = phase == 0 ? (height + 0.2f) * angle / 90.0f : (phase == 1 ? height + 0.2f + (height - 0.2f) * (angle - 90.0f) / 90.0f : (phase == 2 ? height + height * (270.0f - angle) / 90.0f : height * (360.0f - angle) / 90.0f));
            GlStateManager.func_179109_b((float)0.0f, (float)translation, (float)0.0f);
            GlStateManager.func_179114_b((float)(-angle), (float)1.0f, (float)0.0f, (float)0.0f);
        }
        float pitch = entity.field_70127_C + (entity.field_70125_A - entity.field_70127_C) * partialTicks;
        float sitting = entity.getSitAmount(partialTicks);
        if (sitting > 0.0f) {
            GlStateManager.func_179109_b((float)0.0f, (float)(0.8f * sitting), (float)0.0f);
            GlStateManager.func_179114_b((float)(pitch + 90.0f * sitting), (float)1.0f, (float)0.0f, (float)0.0f);
            GlStateManager.func_179109_b((float)0.0f, (float)(-sitting), (float)0.0f);
            if (entity.isScared()) {
                GlStateManager.func_179114_b((float)(MathHelper.func_76134_b((float)(ageInTicks * 1.25f)) * (float)Math.PI * 0.05f), (float)0.0f, (float)1.0f, (float)0.0f);
                if (entity.func_70631_g_()) {
                    GlStateManager.func_179109_b((float)0.0f, (float)0.8f, (float)0.55f);
                }
            }
        }
        if ((onBack = entity.getOnBackAmount(partialTicks)) > 0.0f) {
            GlStateManager.func_179109_b((float)0.0f, (float)((entity.func_70631_g_() ? 0.5f : 1.3f) * onBack), (float)0.0f);
            GlStateManager.func_179114_b((float)(pitch + 180.0f * onBack), (float)1.0f, (float)0.0f, (float)0.0f);
        }
    }

    protected ResourceLocation getEntityTexture(EntityPanda panda) {
        String variant = panda.getVariantTextureName();
        String texture = panda.func_70631_g_() ? (variant.isEmpty() ? "panda_baby" : variant + "_panda_baby") : "panda" + (variant.isEmpty() ? "" : "_" + variant);
        return new ResourceLocation("farmers_future_delight", "textures/entity/panda/" + texture + ".png");
    }
}

