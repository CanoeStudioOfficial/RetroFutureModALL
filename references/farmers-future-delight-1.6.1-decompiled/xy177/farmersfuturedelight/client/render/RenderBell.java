/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.util.ResourceLocation;
import xy177.farmersfuturedelight.client.render.ModelBell;
import xy177.farmersfuturedelight.common.tile.TileEntityBell;

public class RenderBell
extends TileEntitySpecialRenderer<TileEntityBell> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/bell/bell_body.png");
    private final ModelBell model = new ModelBell();

    public void render(TileEntityBell tile, double x, double y, double z, float partialTicks, int destroyStage, float alpha) {
        this.func_147499_a(TEXTURE);
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b((double)x, (double)y, (double)z);
        this.model.render(tile.getTicks(partialTicks), tile.getDirection(), 0.0625f);
        GlStateManager.func_179121_F();
    }
}

