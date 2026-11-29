/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.entity.RenderSquid
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.passive.EntitySquid
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSquid;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.util.ResourceLocation;
import xy177.farmersfuturedelight.client.model.ModelGlowSquidBaby;
import xy177.farmersfuturedelight.common.entity.EntityGlowSquid;

public class RenderGlowSquid
extends RenderSquid {
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/glow_squid.png");
    private static final ResourceLocation BABY_TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/glow_squid_baby.png");
    private final ModelBase adultModel;
    private final ModelBase babyModel = new ModelGlowSquidBaby();

    public RenderGlowSquid(RenderManager renderManager) {
        super(renderManager);
        this.adultModel = this.field_77045_g;
    }

    public void doRender(EntitySquid entity, double x, double y, double z, float entityYaw, float partialTicks) {
        EntityGlowSquid squid = (EntityGlowSquid)entity;
        this.field_77045_g = squid.func_70631_g_() ? this.babyModel : this.adultModel;
        this.field_76989_e = 0.7f;
        super.func_76986_a((EntityLiving)entity, x, y, z, entityYaw, partialTicks);
    }

    protected void func_77043_a(EntitySquid entity, float ageInTicks, float rotationYaw, float partialTicks) {
        float pitch = entity.field_70862_e + (entity.field_70861_d - entity.field_70862_e) * partialTicks;
        float yaw = entity.field_70860_g + (entity.field_70859_f - entity.field_70860_g) * partialTicks;
        boolean child = entity instanceof EntityGlowSquid && ((EntityGlowSquid)entity).func_70631_g_();
        GlStateManager.func_179109_b((float)0.0f, (float)(child ? 0.25f : 0.5f), (float)0.0f);
        GlStateManager.func_179114_b((float)(180.0f - rotationYaw), (float)0.0f, (float)1.0f, (float)0.0f);
        GlStateManager.func_179114_b((float)pitch, (float)1.0f, (float)0.0f, (float)0.0f);
        GlStateManager.func_179114_b((float)yaw, (float)0.0f, (float)1.0f, (float)0.0f);
        GlStateManager.func_179109_b((float)0.0f, (float)(child ? -0.6f : -1.2f), (float)0.0f);
    }

    protected ResourceLocation func_110775_a(EntitySquid entity) {
        return entity instanceof EntityGlowSquid && ((EntityGlowSquid)entity).func_70631_g_() ? BABY_TEXTURE : TEXTURE;
    }
}

