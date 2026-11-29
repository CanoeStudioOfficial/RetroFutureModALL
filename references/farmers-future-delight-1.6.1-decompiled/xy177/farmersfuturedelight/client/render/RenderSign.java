/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockStandingSign
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.gui.GuiUtilRenderComponents
 *  net.minecraft.client.model.ModelSign
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.tileentity.TileEntitySign
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.text.ITextComponent
 */
package xy177.farmersfuturedelight.client.render;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockStandingSign;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiUtilRenderComponents;
import net.minecraft.client.model.ModelSign;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
import xy177.farmersfuturedelight.client.SignTextRendering;
import xy177.farmersfuturedelight.common.FFDSignText;
import xy177.farmersfuturedelight.common.block.BlockHangingSign;
import xy177.farmersfuturedelight.common.block.IBlockWoodSign;

public class RenderSign
extends TileEntitySpecialRenderer<TileEntitySign> {
    private static final ResourceLocation SIGN_TEXTURE = new ResourceLocation("textures/entity/sign.png");
    private final ModelSign model = new ModelSign();

    public void render(TileEntitySign sign, double x, double y, double z, float partialTicks, int destroyStage, float alpha) {
        Block block = sign.func_145838_q();
        if (block instanceof BlockHangingSign) {
            if (destroyStage >= 0) {
                return;
            }
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b((double)(x + 0.5), (double)(y + 0.3125), (double)(z + 0.5));
            int rotation = ((BlockHangingSign)block).rotationSegment(sign.func_145831_w().func_180495_p(sign.func_174877_v()));
            GlStateManager.func_179114_b((float)((float)(-rotation) * 22.5f), (float)0.0f, (float)1.0f, (float)0.0f);
            GlStateManager.func_179132_a((boolean)false);
            this.drawTextSide(sign, sign.field_145915_a, this.func_147498_b(), false, true);
            this.drawTextSide(sign, FFDSignText.getBackText(sign), this.func_147498_b(), true, true);
            GlStateManager.func_179132_a((boolean)true);
            GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            GlStateManager.func_179121_F();
            return;
        }
        GlStateManager.func_179094_E();
        if (block instanceof BlockStandingSign) {
            GlStateManager.func_179109_b((float)((float)x + 0.5f), (float)((float)y + 0.5f), (float)((float)z + 0.5f));
            GlStateManager.func_179114_b((float)(-((float)(sign.func_145832_p() * 360)) / 16.0f), (float)0.0f, (float)1.0f, (float)0.0f);
            this.model.field_78165_b.field_78806_j = true;
        } else {
            int metadata = sign.func_145832_p();
            float rotation = metadata == 2 ? 180.0f : (metadata == 4 ? 90.0f : (metadata == 5 ? -90.0f : 0.0f));
            GlStateManager.func_179109_b((float)((float)x + 0.5f), (float)((float)y + 0.5f), (float)((float)z + 0.5f));
            GlStateManager.func_179114_b((float)(-rotation), (float)0.0f, (float)1.0f, (float)0.0f);
            GlStateManager.func_179109_b((float)0.0f, (float)-0.3125f, (float)-0.4375f);
            this.model.field_78165_b.field_78806_j = false;
        }
        if (destroyStage >= 0) {
            this.func_147499_a(field_178460_a[destroyStage]);
            GlStateManager.func_179128_n((int)5890);
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a((float)4.0f, (float)2.0f, (float)1.0f);
            GlStateManager.func_179109_b((float)0.0625f, (float)0.0625f, (float)0.0625f);
            GlStateManager.func_179128_n((int)5888);
        } else {
            this.func_147499_a(block instanceof IBlockWoodSign ? new ResourceLocation("farmers_future_delight", "textures/entity/signs/" + ((IBlockWoodSign)block).getWoodName() + ".png") : SIGN_TEXTURE);
        }
        GlStateManager.func_179091_B();
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a((float)0.6666667f, (float)-0.6666667f, (float)-0.6666667f);
        this.model.func_78164_a();
        GlStateManager.func_179121_F();
        FontRenderer font = this.func_147498_b();
        GlStateManager.func_179132_a((boolean)false);
        if (destroyStage < 0) {
            this.drawTextSide(sign, sign.field_145915_a, font, false, false);
            if (sign.getTileData().func_74764_b("backText1")) {
                ITextComponent[] backText = FFDSignText.getBackText(sign);
                this.drawTextSide(sign, backText, font, true, false);
            }
        }
        GlStateManager.func_179132_a((boolean)true);
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GlStateManager.func_179121_F();
        if (destroyStage >= 0) {
            GlStateManager.func_179128_n((int)5890);
            GlStateManager.func_179121_F();
            GlStateManager.func_179128_n((int)5888);
        }
    }

    private void drawTextSide(TileEntitySign sign, ITextComponent[] lines, FontRenderer font, boolean back, boolean hanging) {
        int packed;
        GlStateManager.func_179094_E();
        if (back) {
            GlStateManager.func_179114_b((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
        }
        GlStateManager.func_179109_b((float)0.0f, (float)(hanging ? 0.0f : 0.33333334f), (float)(hanging ? 0.073f : 0.046666667f));
        float scale = hanging ? 0.0140625f : 0.010416667f;
        GlStateManager.func_179152_a((float)scale, (float)(-scale), (float)scale);
        GlStateManager.func_187432_a((float)0.0f, (float)0.0f, (float)(back ? 0.010416667f : -0.010416667f));
        boolean glowing = FFDSignText.isGlowing(sign, back);
        int color = FFDSignText.getTextColor(sign, back);
        Entity camera = Minecraft.func_71410_x().func_175606_aa();
        boolean outline = color == 0 || camera != null && camera.func_174818_b(sign.func_174877_v()) < 256.0;
        int n = packed = sign.func_145831_w() == null ? 0 : sign.func_145831_w().func_175626_b(sign.func_174877_v(), 0);
        if (glowing) {
            GlStateManager.func_179140_f();
            OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)240.0f, (float)240.0f);
        }
        for (int line = 0; line < lines.length; ++line) {
            String value;
            if (lines[line] == null) continue;
            ITextComponent text = FFDSignText.getRenderText(sign, lines[line], back);
            List split = GuiUtilRenderComponents.func_178908_a((ITextComponent)text, (int)(hanging ? 60 : 90), (FontRenderer)font, (boolean)false, (boolean)true);
            String string = value = split != null && !split.isEmpty() ? ((ITextComponent)split.get(0)).func_150254_d() : "";
            if (!back && line == sign.field_145918_i) {
                value = "> " + value + " <";
            }
            SignTextRendering.draw(font, value, -font.func_78256_a(value) / 2, hanging ? line * 9 - 18 : line * 10 - lines.length * 5, color, glowing, outline);
        }
        if (glowing) {
            OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)(packed % 65536), (float)(packed / 65536));
            GlStateManager.func_179145_e();
        }
        GlStateManager.func_179121_F();
    }
}

