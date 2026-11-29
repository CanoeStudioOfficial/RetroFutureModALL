/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Axis
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.util.EnumFacing;
import xy177.farmersfuturedelight.common.block.BlockSuspiciousSediment;
import xy177.farmersfuturedelight.common.tile.TileEntityBrushable;

public final class RenderBrushableContents
extends TileEntitySpecialRenderer<TileEntityBrushable> {
    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void render(TileEntityBrushable tile, double x, double y, double z, float partialTicks, int destroyStage, float alpha) {
        double offsetY;
        double offsetX;
        EnumFacing face = tile.visibleFace();
        if (face == null || tile.visibleItem().func_190926_b()) {
            return;
        }
        IBlockState state = tile.func_145831_w().func_180495_p(tile.func_174877_v());
        if (!(state.func_177230_c() instanceof BlockSuspiciousSediment)) {
            return;
        }
        int dusted = (Integer)state.func_177229_b((IProperty)BlockSuspiciousSediment.DUSTED);
        if (dusted == 0) {
            return;
        }
        double offset = 0.075 * (double)dusted;
        double positive = 0.73 + offset;
        double negative = 0.25 - offset;
        double d = face == EnumFacing.EAST ? positive : (offsetX = face == EnumFacing.WEST ? negative : 0.5);
        double d2 = face == EnumFacing.UP ? positive + 0.02 : (offsetY = face == EnumFacing.DOWN ? negative + 0.02 : 0.5);
        double offsetZ = face == EnumFacing.SOUTH ? positive : (face == EnumFacing.NORTH ? negative : 0.5);
        int light = tile.func_145831_w().func_175626_b(tile.func_174877_v().func_177972_a(face), 0);
        float previousLightX = OpenGlHelper.lastBrightnessX;
        float previousLightY = OpenGlHelper.lastBrightnessY;
        GlStateManager.func_179094_E();
        try {
            OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)(light & 0xFFFF), (float)(light >> 16));
            GlStateManager.func_179137_b((double)(x + offsetX), (double)(y + offsetY), (double)(z + offsetZ));
            GlStateManager.func_179114_b((float)(face.func_176740_k() == EnumFacing.Axis.X ? 176.0f : 86.0f), (float)0.0f, (float)1.0f, (float)0.0f);
            GlStateManager.func_179152_a((float)0.5f, (float)0.5f, (float)0.5f);
            Minecraft.func_71410_x().func_175599_af().func_181564_a(tile.visibleItem(), ItemCameraTransforms.TransformType.FIXED);
        }
        finally {
            GlStateManager.func_179121_F();
            OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)previousLightX, (float)previousLightY);
        }
    }
}

