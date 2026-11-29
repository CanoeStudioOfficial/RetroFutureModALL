/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelOcelot
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.entity.RenderOcelot
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.passive.EntityOcelot
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.model.ModelOcelot;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderOcelot;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.client.render.LayerCatCollar;
import xy177.farmersfuturedelight.client.render.ModelCat;
import xy177.farmersfuturedelight.client.render.ModelCatBaby;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.entity.EntityCat;

@SideOnly(value=Side.CLIENT)
public class RenderCat
extends RenderOcelot {
    private final ModelCat adultModel = new ModelCat();
    private final ModelCatBaby babyModel = new ModelCatBaby();
    private final ModelOcelot legacyBabyModel = new ModelOcelot();

    public RenderCat(RenderManager manager) {
        super(manager);
        this.func_177094_a(new LayerCatCollar());
    }

    public void doRender(EntityOcelot entity, double x, double y, double z, float entityYaw, float partialTicks) {
        this.field_77045_g = entity.func_70631_g_() ? (FFDConfig.modernBabyModels ? this.babyModel : this.legacyBabyModel) : this.adultModel;
        super.func_76986_a((EntityLiving)entity, x, y, z, entityYaw, partialTicks);
    }

    protected void func_77041_b(EntityOcelot entity, float partialTicks) {
        if (!entity.func_70631_g_() || !FFDConfig.modernBabyModels) {
            GlStateManager.func_179152_a((float)0.8f, (float)0.8f, (float)0.8f);
        }
    }

    protected void applyRotations(EntityOcelot entity, float ageInTicks, float rotationYaw, float partialTicks) {
        float lying;
        super.func_77043_a((EntityLivingBase)entity, ageInTicks, rotationYaw, partialTicks);
        if (entity instanceof EntityCat && (lying = ((EntityCat)entity).getLieDownAmount(partialTicks)) > 0.0f) {
            GlStateManager.func_179109_b((float)(0.4f * lying), (float)(0.15f * lying), (float)(0.1f * lying));
            GlStateManager.func_179114_b((float)(90.0f * lying), (float)0.0f, (float)0.0f, (float)1.0f);
        }
    }

    protected ResourceLocation func_110775_a(EntityOcelot entity) {
        if (!(entity instanceof EntityCat)) {
            return super.func_110775_a(entity);
        }
        String variant = "cat_" + ((EntityCat)entity).getVariantName();
        if (entity.func_70631_g_() && FFDConfig.modernBabyModels) {
            variant = variant + "_baby";
        }
        return new ResourceLocation("farmers_future_delight", "textures/entity/cat/" + variant + ".png");
    }
}

