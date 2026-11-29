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
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.client.render.LayerFoxHeldItem;
import xy177.farmersfuturedelight.client.render.ModelFox;
import xy177.farmersfuturedelight.common.entity.EntityFox;

@SideOnly(value=Side.CLIENT)
public class RenderFox
extends RenderLiving<EntityFox> {
    private final ModelFox adultModel;
    private final ModelFox babyModel = new ModelFox(true);

    public RenderFox(RenderManager manager) {
        this(manager, new ModelFox());
    }

    private RenderFox(RenderManager manager, ModelFox model) {
        super(manager, (ModelBase)model, 0.4f);
        this.adultModel = model;
        this.func_177094_a(new LayerFoxHeldItem(this));
    }

    public void doRender(EntityFox entity, double xPosition, double yPosition, double zPosition, float entityYaw, float partialTicks) {
        this.field_77045_g = entity.func_70631_g_() ? this.babyModel : this.adultModel;
        super.func_76986_a((EntityLiving)entity, xPosition, yPosition, zPosition, entityYaw, partialTicks);
    }

    protected void applyRotations(EntityFox entity, float ageInTicks, float rotationYaw, float partialTicks) {
        super.func_77043_a((EntityLivingBase)entity, ageInTicks, rotationYaw, partialTicks);
        if (entity.isPouncing()) {
            float pitch = entity.field_70127_C + (entity.field_70125_A - entity.field_70127_C) * partialTicks;
            GlStateManager.func_179114_b((float)(-pitch), (float)1.0f, (float)0.0f, (float)0.0f);
        }
    }

    protected ResourceLocation getEntityTexture(EntityFox fox) {
        String texture;
        String string = texture = fox.isSnowVariant() ? "fox_snow" : "fox";
        if (fox.isSleeping()) {
            texture = texture + "_sleep";
        }
        if (fox.func_70631_g_()) {
            texture = texture + "_baby";
        }
        return new ResourceLocation("farmers_future_delight", "textures/entity/fox/" + texture + ".png");
    }
}

