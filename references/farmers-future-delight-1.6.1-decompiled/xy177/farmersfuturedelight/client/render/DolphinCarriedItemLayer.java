/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType
 *  net.minecraft.client.renderer.entity.RenderLivingBase
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;
import xy177.farmersfuturedelight.common.entity.EntityDolphin;

public class DolphinCarriedItemLayer
implements LayerRenderer<EntityDolphin> {
    private final RenderLivingBase<?> renderer;

    public DolphinCarriedItemLayer(RenderLivingBase<?> renderer) {
        this.renderer = renderer;
    }

    public void doRenderLayer(EntityDolphin dolphin, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        ItemStack stack = dolphin.func_184582_a(EntityEquipmentSlot.MAINHAND);
        if (stack.func_190926_b()) {
            return;
        }
        GlStateManager.func_179094_E();
        float pitch = MathHelper.func_76135_e((float)dolphin.field_70125_A) / 60.0f;
        if (dolphin.field_70125_A < 0.0f) {
            GlStateManager.func_179109_b((float)0.0f, (float)(1.0f - pitch * 0.5f), (float)(-1.0f + pitch * 0.5f));
        } else {
            GlStateManager.func_179109_b((float)0.0f, (float)(1.0f + pitch * 0.8f), (float)(-1.0f + pitch * 0.2f));
        }
        Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.GROUND);
        GlStateManager.func_179121_F();
    }

    public boolean func_177142_b() {
        return false;
    }
}

