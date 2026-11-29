/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.client.model.ModelBook
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.block.properties.IProperty;
import net.minecraft.client.model.ModelBook;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import xy177.farmersfuturedelight.common.block.BlockLectern;
import xy177.farmersfuturedelight.common.tile.TileEntityLectern;

public class RenderLecternBook
extends TileEntitySpecialRenderer<TileEntityLectern> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("textures/entity/enchanting_table_book.png");
    private final ModelBook model = new ModelBook();

    public void render(TileEntityLectern tile, double x, double y, double z, float partialTicks, int destroyStage, float alpha) {
        if (tile.getBook().func_190926_b()) {
            return;
        }
        this.func_147499_a(TEXTURE);
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b((double)(x + 0.5), (double)(y + 1.0625), (double)(z + 0.5));
        EnumFacing facing = (EnumFacing)tile.func_145831_w().func_180495_p(tile.func_174877_v()).func_177229_b((IProperty)BlockLectern.FACING);
        GlStateManager.func_179114_b((float)(-facing.func_176746_e().func_185119_l()), (float)0.0f, (float)1.0f, (float)0.0f);
        GlStateManager.func_179114_b((float)67.5f, (float)0.0f, (float)0.0f, (float)1.0f);
        GlStateManager.func_179137_b((double)0.0, (double)-0.125, (double)0.0);
        this.model.func_78088_a(null, 0.0f, 0.1f, 0.9f, 1.2f, 0.0f, 0.0625f);
        GlStateManager.func_179121_F();
    }
}

