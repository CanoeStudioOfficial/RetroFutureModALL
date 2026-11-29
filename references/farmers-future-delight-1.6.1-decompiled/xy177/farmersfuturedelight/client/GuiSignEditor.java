/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockWallSign
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.GuiTextField
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.tileentity.TileEntitySign
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextFormatting
 *  org.lwjgl.input.Keyboard
 */
package xy177.farmersfuturedelight.client;

import net.minecraft.block.Block;
import net.minecraft.block.BlockWallSign;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextFormatting;
import org.lwjgl.input.Keyboard;
import xy177.farmersfuturedelight.client.GuiModernButton;
import xy177.farmersfuturedelight.client.GuiModernTextSelection;
import xy177.farmersfuturedelight.client.SignTextRendering;
import xy177.farmersfuturedelight.common.FFDSignText;
import xy177.farmersfuturedelight.common.block.IBlockWoodSign;
import xy177.farmersfuturedelight.common.network.FFDNetwork;
import xy177.farmersfuturedelight.common.network.PacketSignText;
import xy177.farmersfuturedelight.common.tile.TileEntityHangingSign;

public final class GuiSignEditor
extends GuiScreen {
    private static final float TEXT_SCALE = 0.9765628f;
    private final TileEntitySign sign;
    private final boolean back;
    private final boolean hanging;
    private final String[] text = new String[4];
    private final TextFormatting[] colors = new TextFormatting[4];
    private final GuiTextField[] fields = new GuiTextField[4];
    private int line;
    private int updateCount;
    private boolean sent;

    public GuiSignEditor(TileEntitySign sign, boolean back) {
        this.sign = sign;
        this.back = back;
        this.hanging = sign instanceof TileEntityHangingSign;
        ITextComponent[] components = back ? FFDSignText.getBackText(sign) : sign.field_145915_a;
        for (int index = 0; index < this.text.length; ++index) {
            ITextComponent component = components[index];
            this.text[index] = component == null ? "" : component.func_150260_c();
            this.colors[index] = component == null ? null : component.func_150256_b().func_150215_a();
        }
    }

    public void func_73866_w_() {
        Keyboard.enableRepeatEvents((boolean)true);
        this.field_146292_n.clear();
        this.field_146292_n.add(new GuiModernButton(0, this.field_146294_l / 2 - 75, this.field_146295_m - 26, 150, I18n.func_135052_a((String)"gui.done", (Object[])new Object[0])));
        for (int index = 0; index < this.fields.length; ++index) {
            int lineWidth = this.hanging ? 60 : 90;
            GuiTextField field = new GuiTextField(index, this.field_146289_q, 0, 0, lineWidth, 10);
            field.func_146203_f(90);
            field.func_175205_a(value -> this.field_146289_q.func_78256_a(value) <= lineWidth);
            field.func_146180_a(this.text[index]);
            field.func_146195_b(index == this.line);
            this.fields[index] = field;
        }
    }

    public void func_73876_c() {
        ++this.updateCount;
        if (this.field_146297_k.field_71439_g == null || this.sign.func_145837_r() || this.field_146297_k.field_71439_g.func_174818_b(this.sign.func_174877_v()) > 64.0) {
            this.field_146297_k.func_147108_a(null);
        }
    }

    protected void func_146284_a(GuiButton button) {
        if (button.field_146127_k == 0) {
            this.field_146297_k.func_147108_a(null);
        }
    }

    protected void func_73869_a(char typedChar, int keyCode) {
        if (keyCode == 1) {
            this.field_146297_k.func_147108_a(null);
        } else if (keyCode == 200 || keyCode == 208 || keyCode == 28 || keyCode == 156) {
            this.fields[this.line].func_146195_b(false);
            this.line = this.line + (keyCode == 200 ? -1 : 1) & 3;
            this.fields[this.line].func_146195_b(true);
            this.fields[this.line].func_146202_e();
            this.updateCount = 0;
        } else {
            this.fields[this.line].func_146201_a(typedChar, keyCode);
            this.text[this.line] = this.fields[this.line].func_146179_b();
            this.updateCount = 0;
        }
    }

    public void func_146281_b() {
        Keyboard.enableRepeatEvents((boolean)false);
        if (!this.sent) {
            this.sent = true;
            FFDNetwork.sendSignText(new PacketSignText(this.sign.func_174877_v(), this.back, this.text));
        }
    }

    public boolean func_73868_f() {
        return false;
    }

    public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
        this.func_146276_q_();
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a((String)(this.hanging ? "hanging_sign.edit" : "gui.farmers_future_delight.sign.edit"), (Object[])new Object[0]), this.field_146294_l / 2, 12, 0xFFFFFF);
        Block block = this.field_146297_k.field_71441_e.func_180495_p(this.sign.func_174877_v()).func_177230_c();
        String wood = block instanceof IBlockWoodSign ? ((IBlockWoodSign)block).getWoodName() : "oak";
        this.field_146297_k.func_110434_K().func_110577_a(new ResourceLocation("farmers_future_delight", "textures/gui/" + (this.hanging ? "hanging_signs/" : "signs/") + wood + ".png"));
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)((float)this.field_146294_l / 2.0f), (float)((float)this.field_146295_m / 2.0f), (float)0.0f);
        if (this.hanging) {
            GlStateManager.func_179152_a((float)4.5f, (float)4.5f, (float)1.0f);
            GuiSignEditor.func_146110_a((int)-8, (int)-16, (float)0.0f, (float)0.0f, (int)16, (int)16, (float)16.0f, (float)16.0f);
        } else {
            GlStateManager.func_179152_a((float)3.9f, (float)3.9f, (float)1.0f);
            GuiSignEditor.func_146110_a((int)-12, (int)-13, (float)0.0f, (float)0.0f, (int)24, (int)(block instanceof BlockWallSign ? 12 : 26), (float)24.0f, (float)26.0f);
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)((float)this.field_146294_l / 2.0f), (float)((float)this.field_146295_m / 2.0f - (this.hanging ? 0.0f : 26.0f)), (float)0.0f);
        if (!this.hanging) {
            GlStateManager.func_179152_a((float)0.9765628f, (float)0.9765628f, (float)1.0f);
        }
        for (int index = 0; index < this.text.length; ++index) {
            int left = -this.field_146289_q.func_78256_a(this.text[index]) / 2;
            int top = this.hanging ? index * 9 - 40 : index * 10 - 20;
            boolean glowing = FFDSignText.isGlowing(this.sign, this.back);
            int dyeColor = FFDSignText.getTextColor(this.sign, this.back);
            int color = glowing ? dyeColor : SignTextRendering.darkColor(dyeColor, false);
            SignTextRendering.draw(this.field_146289_q, this.text[index], left, top, dyeColor, glowing, true);
            if (index != this.line) continue;
            int cursor = this.fields[index].func_146198_h();
            int selection = this.fields[index].func_146186_n();
            int cursorX = left + this.field_146289_q.func_78256_a(this.text[index].substring(0, cursor));
            if (this.updateCount / 6 % 2 == 0) {
                if (cursor < this.text[index].length()) {
                    GuiSignEditor.func_73734_a((int)cursorX, (int)top, (int)(cursorX + 1), (int)(top + 10), (int)(0xFF000000 | color));
                } else {
                    this.field_146289_q.func_78276_b("_", cursorX, top, color);
                }
            }
            if (cursor == selection) continue;
            int selectionX = left + this.field_146289_q.func_78256_a(this.text[index].substring(0, selection));
            GuiModernTextSelection.draw(Math.min(cursorX, selectionX), top, Math.max(cursorX, selectionX), top + 10);
        }
        GlStateManager.func_179121_F();
        super.func_73863_a(mouseX, mouseY, partialTicks);
    }
}

