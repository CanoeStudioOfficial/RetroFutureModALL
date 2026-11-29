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
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.item.ItemStack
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
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.client.model.ModelAllay;
import xy177.farmersfuturedelight.common.entity.EntityAllay;

@SideOnly(value=Side.CLIENT)
public class RenderAllay
extends RenderLiving<EntityAllay> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/allay/allay.png");
    private final ModelAllay model;

    public RenderAllay(RenderManager manager) {
        this(manager, new ModelAllay());
    }

    private RenderAllay(RenderManager manager, ModelAllay model) {
        super(manager, (ModelBase)model, 0.4f);
        this.model = model;
        this.func_177094_a(new HeldItemLayer());
    }

    protected ResourceLocation getEntityTexture(EntityAllay entity) {
        return TEXTURE;
    }

    private final class HeldItemLayer
    implements LayerRenderer<EntityAllay> {
        private HeldItemLayer() {
        }

        public void doRenderLayer(EntityAllay entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
            ItemStack stack = entity.func_184614_ca();
            if (stack.func_190926_b()) {
                return;
            }
            GlStateManager.func_179094_E();
            RenderAllay.this.model.postRenderHoldingArm(scale);
            GlStateManager.func_179109_b((float)0.0f, (float)0.0625f, (float)0.1875f);
            GlStateManager.func_179114_b((float)(RenderAllay.this.model.getRightArmRotateAngleX() * 57.29578f), (float)1.0f, (float)0.0f, (float)0.0f);
            GlStateManager.func_179152_a((float)0.7f, (float)0.7f, (float)0.7f);
            GlStateManager.func_179109_b((float)0.0625f, (float)0.0f, (float)0.0f);
            GlStateManager.func_179114_b((float)-90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
            GlStateManager.func_179114_b((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
            GlStateManager.func_179109_b((float)0.0625f, (float)0.125f, (float)-0.625f);
            Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND);
            GlStateManager.func_179121_F();
        }

        public boolean func_177142_b() {
            return false;
        }
    }
}

