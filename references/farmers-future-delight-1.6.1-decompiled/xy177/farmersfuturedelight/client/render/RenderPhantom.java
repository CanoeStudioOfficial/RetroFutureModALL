/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.GlStateManager$DestFactor
 *  net.minecraft.client.renderer.GlStateManager$SourceFactor
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.entity.RenderLiving
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.client.model.ModelPhantom;
import xy177.farmersfuturedelight.common.entity.EntityPhantom;

@SideOnly(value=Side.CLIENT)
public class RenderPhantom
extends RenderLiving<EntityPhantom> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/phantom/phantom.png");
    private static final ResourceLocation EYES = new ResourceLocation("farmers_future_delight", "textures/entity/phantom/phantom_eyes.png");

    public RenderPhantom(RenderManager manager) {
        super(manager, (ModelBase)new ModelPhantom(), 0.75f);
        this.func_177094_a(new EyesLayer(this));
    }

    protected ResourceLocation getEntityTexture(EntityPhantom entity) {
        return TEXTURE;
    }

    protected void applyRotations(EntityPhantom phantom, float ageInTicks, float rotationYaw, float partialTicks) {
        super.func_77043_a((EntityLivingBase)phantom, ageInTicks, rotationYaw, partialTicks);
        GlStateManager.func_179114_b((float)phantom.getRenderPitch(partialTicks), (float)1.0f, (float)0.0f, (float)0.0f);
    }

    protected void preRenderCallback(EntityPhantom phantom, float partialTickTime) {
        float scale = 1.0f + 0.15f * (float)phantom.getPhantomSize();
        GlStateManager.func_179152_a((float)scale, (float)scale, (float)scale);
        GlStateManager.func_179109_b((float)0.0f, (float)1.3125f, (float)0.1875f);
    }

    private static final class EyesLayer
    implements LayerRenderer<EntityPhantom> {
        private final RenderPhantom renderer;

        private EyesLayer(RenderPhantom renderer) {
            this.renderer = renderer;
        }

        public void doRenderLayer(EntityPhantom phantom, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
            this.renderer.func_110776_a(EYES);
            GlStateManager.func_179147_l();
            GlStateManager.func_187401_a((GlStateManager.SourceFactor)GlStateManager.SourceFactor.ONE, (GlStateManager.DestFactor)GlStateManager.DestFactor.ONE);
            GlStateManager.func_179140_f();
            GlStateManager.func_179132_a((!phantom.func_82150_aj() ? 1 : 0) != 0);
            OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)61680.0f, (float)0.0f);
            GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            Minecraft.func_71410_x().field_71460_t.func_191514_d(true);
            this.renderer.func_177087_b().func_78088_a((Entity)phantom, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
            Minecraft.func_71410_x().field_71460_t.func_191514_d(false);
            int packedLight = phantom.func_70070_b();
            OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)(packedLight % 65536), (float)(packedLight / 65536));
            GlStateManager.func_179132_a((boolean)true);
            GlStateManager.func_179145_e();
            GlStateManager.func_179084_k();
        }

        public boolean func_177142_b() {
            return false;
        }
    }
}

