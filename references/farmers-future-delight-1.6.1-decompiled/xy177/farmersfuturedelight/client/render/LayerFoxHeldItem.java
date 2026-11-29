/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.item.ItemStack
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.item.ItemStack;
import xy177.farmersfuturedelight.client.render.ModelFox;
import xy177.farmersfuturedelight.client.render.RenderFox;
import xy177.farmersfuturedelight.common.entity.EntityFox;

public class LayerFoxHeldItem
implements LayerRenderer<EntityFox> {
    private final RenderFox renderer;

    public LayerFoxHeldItem(RenderFox renderer) {
        this.renderer = renderer;
    }

    public void doRenderLayer(EntityFox fox, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        ItemStack stack = fox.func_184614_ca();
        if (stack.func_190926_b()) {
            return;
        }
        GlStateManager.func_179094_E();
        ModelFox model = (ModelFox)this.renderer.func_177087_b();
        GlStateManager.func_179109_b((float)(model.head.field_78800_c * scale), (float)(model.head.field_78797_d * scale), (float)(model.head.field_78798_e * scale));
        if (fox.func_70631_g_()) {
            GlStateManager.func_179152_a((float)0.75f, (float)0.75f, (float)0.75f);
        }
        GlStateManager.func_179114_b((float)(fox.getInterestedAngle(partialTicks) * 19.8f), (float)0.0f, (float)0.0f, (float)1.0f);
        GlStateManager.func_179114_b((float)netHeadYaw, (float)0.0f, (float)1.0f, (float)0.0f);
        GlStateManager.func_179114_b((float)headPitch, (float)1.0f, (float)0.0f, (float)0.0f);
        if (fox.isSleeping()) {
            GlStateManager.func_179109_b((float)(fox.func_70631_g_() ? 0.4f : 0.46f), (float)0.26f, (float)(fox.func_70631_g_() ? 0.15f : 0.22f));
        } else {
            GlStateManager.func_179109_b((float)0.06f, (float)(fox.func_70631_g_() ? 0.26f : 0.27f), (float)-0.5f);
        }
        GlStateManager.func_179114_b((float)90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
        if (fox.isSleeping()) {
            GlStateManager.func_179114_b((float)90.0f, (float)0.0f, (float)0.0f, (float)1.0f);
        }
        Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.GROUND);
        GlStateManager.func_179121_F();
    }

    public boolean func_177142_b() {
        return false;
    }
}

