package com.canoestudio.retrofuturetrailsandtales.client.render;

import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.util.EnumFacing;

import com.canoestudio.retrofuturetrailsandtales.block
        .TrailsSuspiciousBlock;
import com.canoestudio.retrofuturetrailsandtales.tile
        .TrailsBrushableTileEntity;

public final class RenderBrushableContents
        extends TileEntitySpecialRenderer<TrailsBrushableTileEntity> {
    @Override
    public void render(TrailsBrushableTileEntity tile, double x,
                       double y, double z, float partialTicks,
                       int destroyStage, float alpha) {
        EnumFacing face = tile.visibleFace();
        if (face == null || tile.visibleItem().isEmpty()
                || tile.getWorld() == null) {
            return;
        }
        IBlockState state = tile.getWorld().getBlockState(tile.getPos());
        if (!(state.getBlock() instanceof TrailsSuspiciousBlock)) {
            return;
        }
        int dusted = state.getValue(TrailsSuspiciousBlock.DUSTED);
        if (dusted == 0) {
            return;
        }
        double offset = 0.075D * dusted;
        double positive = 0.73D + offset;
        double negative = 0.25D - offset;
        double offsetX = face == EnumFacing.EAST ? positive
                : face == EnumFacing.WEST ? negative : 0.5D;
        double offsetY = face == EnumFacing.UP ? positive + 0.02D
                : face == EnumFacing.DOWN ? negative + 0.02D : 0.5D;
        double offsetZ = face == EnumFacing.SOUTH ? positive
                : face == EnumFacing.NORTH ? negative : 0.5D;
        int light = tile.getWorld().getCombinedLight(
                tile.getPos().offset(face), 0);
        float previousLightX = OpenGlHelper.lastBrightnessX;
        float previousLightY = OpenGlHelper.lastBrightnessY;
        GlStateManager.pushMatrix();
        try {
            OpenGlHelper.setLightmapTextureCoords(
                    OpenGlHelper.lightmapTexUnit,
                    light & 65535, light >> 16);
            GlStateManager.translate(x + offsetX, y + offsetY,
                    z + offsetZ);
            GlStateManager.rotate(face.getAxis() == EnumFacing.Axis.X
                    ? 176.0F : 86.0F, 0.0F, 1.0F, 0.0F);
            GlStateManager.scale(0.5F, 0.5F, 0.5F);
            Minecraft.getMinecraft().getRenderItem().renderItem(
                    tile.visibleItem(),
                    ItemCameraTransforms.TransformType.FIXED);
        } finally {
            GlStateManager.popMatrix();
            OpenGlHelper.setLightmapTextureCoords(
                    OpenGlHelper.lightmapTexUnit,
                    previousLightX, previousLightY);
        }
    }
}
