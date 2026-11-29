/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;
import xy177.farmersfuturedelight.common.entity.EntityPanda;

public class LayerPandaHeldItem
implements LayerRenderer<EntityPanda> {
    public void doRenderLayer(EntityPanda panda, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        ItemStack stack = panda.func_184614_ca();
        if (stack.func_190926_b() || !panda.isSitting() || panda.isScared()) {
            return;
        }
        GlStateManager.func_179094_E();
        float itemHeight = 1.4f;
        float itemDepth = -0.6f;
        if (panda.isEating()) {
            float movement = MathHelper.func_76126_a((float)(ageInTicks * 0.6f));
            itemDepth -= 0.2f * movement + 0.2f;
            itemHeight -= 0.09f * movement;
        }
        GlStateManager.func_179109_b((float)0.1f, (float)itemHeight, (float)itemDepth);
        Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.GROUND);
        GlStateManager.func_179121_F();
    }

    public boolean func_177142_b() {
        return false;
    }
}

