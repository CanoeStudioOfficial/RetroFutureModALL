/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.block.properties.IProperty;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import xy177.farmersfuturedelight.client.model.ModelPiglin;
import xy177.farmersfuturedelight.common.block.BlockPiglinHead;
import xy177.farmersfuturedelight.common.tile.TileEntityPiglinHead;

public final class RenderPiglinHead
extends TileEntitySpecialRenderer<TileEntityPiglinHead> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/piglin/piglin.png");
    private final ModelPiglin model = new ModelPiglin(false);

    public void render(TileEntityPiglinHead tile, double x, double y, double z, float partialTicks, int destroyStage, float alpha) {
        EnumFacing face = (EnumFacing)tile.func_145831_w().func_180495_p(tile.func_174877_v()).func_177229_b((IProperty)BlockPiglinHead.FACING);
        float yaw = face == EnumFacing.UP ? (float)tile.getRotation() * 22.5f : (float)(face.func_176736_b() + 2 & 3) * 90.0f;
        GlStateManager.func_179094_E();
        if (face == EnumFacing.UP) {
            GlStateManager.func_179137_b((double)(x + 0.5), (double)y, (double)(z + 0.5));
        } else {
            GlStateManager.func_179137_b((double)(x + 0.5 - (double)face.func_82601_c() * 0.24), (double)(y + 0.25), (double)(z + 0.5 - (double)face.func_82599_e() * 0.24));
        }
        if (destroyStage >= 0) {
            this.func_147499_a(field_178460_a[destroyStage]);
            GlStateManager.func_179128_n((int)5890);
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a((float)4.0f, (float)4.0f, (float)1.0f);
            GlStateManager.func_179128_n((int)5888);
        } else {
            this.func_147499_a(TEXTURE);
        }
        RenderPiglinHead.draw(this.model, yaw, tile.animationProgress(partialTicks));
        if (destroyStage >= 0) {
            GlStateManager.func_179128_n((int)5890);
            GlStateManager.func_179121_F();
            GlStateManager.func_179128_n((int)5888);
        }
        GlStateManager.func_179121_F();
    }

    private static void draw(ModelPiglin model, float yaw, float animation) {
        GlStateManager.func_179152_a((float)-1.0f, (float)-1.0f, (float)1.0f);
        GlStateManager.func_179091_B();
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        model.renderHead(yaw, animation);
        GlStateManager.func_179101_C();
    }

    public static final class ItemRenderer
    extends TileEntityItemStackRenderer {
        private final ModelPiglin model = new ModelPiglin(false);

        public void func_192838_a(ItemStack stack, float partialTicks) {
            Minecraft.func_71410_x().func_110434_K().func_110577_a(TEXTURE);
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)0.5f, (float)0.0f, (float)0.5f);
            RenderPiglinHead.draw(this.model, 180.0f, 0.0f);
            GlStateManager.func_179121_F();
        }
    }
}

