/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;

public final class GuiModernButton
extends GuiButton {
    public GuiModernButton(int id, int left, int top, int width, String label) {
        super(id, left, top, width, 20, label);
    }

    public void func_191745_a(Minecraft client, int mouseX, int mouseY, float partialTicks) {
        if (!this.field_146125_m) {
            return;
        }
        boolean bl = this.field_146123_n = mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g;
        String suffix = !this.field_146124_l ? "_disabled" : (this.field_146123_n ? "_highlighted" : "");
        client.func_110434_K().func_110577_a(new ResourceLocation("farmers_future_delight", "textures/gui/sprites/widget/button" + suffix + ".png"));
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179120_a((int)770, (int)771, (int)1, (int)0);
        int half = this.field_146120_f / 2;
        GuiModernButton.func_146110_a((int)this.field_146128_h, (int)this.field_146129_i, (float)0.0f, (float)0.0f, (int)half, (int)this.field_146121_g, (float)200.0f, (float)20.0f);
        GuiModernButton.func_146110_a((int)(this.field_146128_h + half), (int)this.field_146129_i, (float)(200 - this.field_146120_f + half), (float)0.0f, (int)(this.field_146120_f - half), (int)this.field_146121_g, (float)200.0f, (float)20.0f);
        this.func_73732_a(client.field_71466_p, this.field_146126_j, this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + (this.field_146121_g - 8) / 2, this.field_146124_l ? 0xFFFFFF : 0xA0A0A0);
        this.func_146119_b(client, mouseX, mouseY);
    }
}

