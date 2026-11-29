/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.ModelBiped
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType
 *  net.minecraft.client.renderer.entity.RenderLivingBase
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumHandSide
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.math.MathHelper;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public final class FFDClientSpyglassHooks {
    private FFDClientSpyglassHooks() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static boolean renderHeldToEye(RenderLivingBase<?> renderer, EntityLivingBase entity, ItemStack stack, EnumHandSide side) {
        EnumHandSide activeSide;
        if (!(entity instanceof EntityPlayer) || stack.func_190926_b() || stack.func_77973_b() != FFDItems.SPYGLASS || !entity.func_184587_cr() || entity.func_184605_cv() <= 0 || entity.func_184607_cu().func_77973_b() != FFDItems.SPYGLASS || entity.func_70678_g(Minecraft.func_71410_x().func_184121_ak()) >= 1.0E-5f || !(renderer.func_177087_b() instanceof ModelBiped)) {
            return false;
        }
        EnumHandSide enumHandSide = activeSide = entity.func_184600_cs() == EnumHand.MAIN_HAND ? entity.func_184591_cq() : entity.func_184591_cq().func_188468_a();
        if (side != activeSide) {
            return false;
        }
        ModelRenderer head = ((ModelBiped)renderer.func_177087_b()).field_78116_c;
        float pitch = head.field_78795_f;
        GlStateManager.func_179094_E();
        try {
            if (entity.func_70093_af()) {
                GlStateManager.func_179109_b((float)0.0f, (float)0.2f, (float)0.0f);
            }
            head.field_78795_f = MathHelper.func_76131_a((float)pitch, (float)-0.5235988f, (float)1.5707964f);
            head.func_78794_c(0.0625f);
            GlStateManager.func_179109_b((float)0.0f, (float)-0.25f, (float)0.0f);
            GlStateManager.func_179114_b((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
            GlStateManager.func_179152_a((float)0.625f, (float)-0.625f, (float)-0.625f);
            GlStateManager.func_179109_b((float)((side == EnumHandSide.LEFT ? -2.5f : 2.5f) / 16.0f), (float)-0.0625f, (float)0.0f);
            Minecraft.func_71410_x().func_175597_ag().func_187462_a(entity, stack, ItemCameraTransforms.TransformType.HEAD, side == EnumHandSide.LEFT);
            boolean bl = true;
            return bl;
        }
        finally {
            head.field_78795_f = pitch;
            GlStateManager.func_179121_F();
        }
    }
}

