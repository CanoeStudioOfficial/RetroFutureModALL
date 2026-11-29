/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumFacing
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.block.properties.IProperty;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import xy177.farmersfuturedelight.common.block.BlockCampfire;
import xy177.farmersfuturedelight.common.tile.TileEntityCampfire;

public class RenderCampfireContents
extends TileEntitySpecialRenderer<TileEntityCampfire> {
    public void render(TileEntityCampfire tile, double x, double y, double z, float partialTicks, int destroyStage, float alpha) {
        ItemStack[] items = tile.getRenderItems();
        EnumFacing facing = (EnumFacing)tile.func_145831_w().func_180495_p(tile.func_174877_v()).func_177229_b((IProperty)BlockCampfire.FACING);
        for (int slot = 0; slot < items.length; ++slot) {
            ItemStack stack = items[slot];
            if (stack.func_190926_b()) continue;
            EnumFacing direction = EnumFacing.func_176731_b((int)(slot + facing.func_176736_b() & 3));
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b((double)(x + 0.5), (double)(y + 0.44921875), (double)(z + 0.5));
            GlStateManager.func_179114_b((float)(-direction.func_185119_l()), (float)0.0f, (float)1.0f, (float)0.0f);
            GlStateManager.func_179114_b((float)90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
            GlStateManager.func_179109_b((float)-0.3125f, (float)-0.3125f, (float)0.0f);
            GlStateManager.func_179152_a((float)0.375f, (float)0.375f, (float)0.375f);
            Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.FIXED);
            GlStateManager.func_179121_F();
        }
    }
}

