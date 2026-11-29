/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer
 *  net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.tileentity.TileEntity
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import xy177.farmersfuturedelight.client.render.RenderConduit;
import xy177.farmersfuturedelight.common.tile.TileEntityConduit;

public class RenderConduitItem
extends TileEntityItemStackRenderer {
    public void func_192838_a(ItemStack stack, float partialTicks) {
        TileEntityConduit tile = new TileEntityConduit();
        TileEntitySpecialRenderer specialRenderer = TileEntityRendererDispatcher.field_147556_a.func_147547_b((TileEntity)tile);
        RenderConduit renderer = (RenderConduit)specialRenderer;
        renderer.renderItem(partialTicks);
    }
}

