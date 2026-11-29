/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType
 *  net.minecraft.client.renderer.entity.RenderLiving
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.entity.layers.LayerCustomHead
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.client.render.ModelWanderingTrader;
import xy177.farmersfuturedelight.common.entity.EntityWanderingTrader;

@SideOnly(value=Side.CLIENT)
public class RenderWanderingTrader
extends RenderLiving<EntityWanderingTrader> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/wandering_trader.png");

    public RenderWanderingTrader(RenderManager manager) {
        super(manager, (ModelBase)new ModelWanderingTrader(), 0.5f);
        this.func_177094_a((LayerRenderer)new LayerCustomHead(((ModelWanderingTrader)this.func_177087_b()).field_78191_a));
        this.func_177094_a(new CrossedArmsItemLayer());
    }

    protected ResourceLocation getEntityTexture(EntityWanderingTrader entity) {
        return TEXTURE;
    }

    private final class CrossedArmsItemLayer
    implements LayerRenderer<EntityWanderingTrader> {
        private CrossedArmsItemLayer() {
        }

        public void doRenderLayer(EntityWanderingTrader entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
            if (entity.func_184614_ca().func_190926_b()) {
                return;
            }
            GlStateManager.func_179094_E();
            ((ModelWanderingTrader)RenderWanderingTrader.this.func_177087_b()).field_78190_c.func_78794_c(scale);
            GlStateManager.func_179114_b((float)42.971832f, (float)1.0f, (float)0.0f, (float)0.0f);
            GlStateManager.func_179152_a((float)1.07f, (float)1.07f, (float)1.07f);
            GlStateManager.func_179109_b((float)0.0f, (float)0.13f, (float)-0.34f);
            GlStateManager.func_179114_b((float)180.0f, (float)1.0f, (float)0.0f, (float)0.0f);
            Minecraft.func_71410_x().func_175597_ag().func_178099_a((EntityLivingBase)entity, entity.func_184614_ca(), ItemCameraTransforms.TransformType.GROUND);
            GlStateManager.func_179121_F();
        }

        public boolean func_177142_b() {
            return false;
        }
    }
}

