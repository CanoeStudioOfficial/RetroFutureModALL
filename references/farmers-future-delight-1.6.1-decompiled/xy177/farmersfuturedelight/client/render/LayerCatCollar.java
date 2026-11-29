/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.ModelOcelot
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.passive.EntityOcelot
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelOcelot;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.client.render.ModelCat;
import xy177.farmersfuturedelight.client.render.ModelCatBaby;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.entity.EntityCat;

@SideOnly(value=Side.CLIENT)
public class LayerCatCollar
implements LayerRenderer<EntityOcelot> {
    private static final ResourceLocation COLLAR_TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/cat/cat_collar.png");
    private static final ResourceLocation BABY_COLLAR_TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/cat/cat_collar_baby.png");
    private final ModelCat adultModel = new ModelCat();
    private final ModelCatBaby babyModel = new ModelCatBaby();
    private final ModelOcelot legacyBabyModel = new ModelOcelot();

    public void doRenderLayer(EntityOcelot entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        boolean modernBaby;
        if (!(entity instanceof EntityCat) || !entity.func_70909_n()) {
            return;
        }
        float[] color = ((EntityCat)entity).getCollarColor().func_193349_f();
        boolean bl = modernBaby = entity.func_70631_g_() && FFDConfig.modernBabyModels;
        ModelCat collarModel = entity.func_70631_g_() ? (modernBaby ? this.babyModel : this.legacyBabyModel) : this.adultModel;
        collarModel.field_78091_s = entity.func_70631_g_();
        collarModel.func_78086_a((EntityLivingBase)entity, limbSwing, limbSwingAmount, partialTicks);
        GlStateManager.func_179131_c((float)color[0], (float)color[1], (float)color[2], (float)1.0f);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(modernBaby ? BABY_COLLAR_TEXTURE : COLLAR_TEXTURE);
        collarModel.func_78088_a((Entity)entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
    }

    public boolean func_177142_b() {
        return false;
    }
}

