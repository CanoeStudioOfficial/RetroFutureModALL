/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiChat
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraftforge.fml.relauncher.ReflectionHelper
 *  org.lwjgl.input.Mouse
 */
package xy177.farmersfuturedelight.client.chat;

import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import org.lwjgl.input.Mouse;
import xy177.farmersfuturedelight.client.chat.FFDChatAutocomplete;

public final class FFDChatScreen
extends GuiChat {
    private FFDChatAutocomplete autocomplete;

    public FFDChatScreen(GuiChat source) {
        super(FFDChatScreen.getInitialText(source));
    }

    public void func_73866_w_() {
        super.func_73866_w_();
        this.autocomplete = new FFDChatAutocomplete(this.field_146415_a);
        if (this.field_146415_a.func_146179_b().startsWith("/")) {
            this.autocomplete.requestUpdate();
        }
    }

    public void func_184072_a(String ... completions) {
        if (this.autocomplete != null) {
            this.autocomplete.setCompletions(completions);
        }
    }

    public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
        super.func_73863_a(mouseX, mouseY, partialTicks);
        if (this.autocomplete != null) {
            this.autocomplete.render(mouseX, mouseY, this.field_146289_q);
        }
    }

    public void func_146274_d() throws IOException {
        int mouseX = Mouse.getEventX() * this.field_146294_l / this.field_146297_k.field_71443_c;
        int mouseY = this.field_146295_m - Mouse.getEventY() * this.field_146295_m / this.field_146297_k.field_71440_d - 1;
        int scroll = Mouse.getDWheel() / 120;
        if (scroll != 0 && this.autocomplete != null && !this.autocomplete.onScroll(mouseX, mouseY, -scroll)) {
            if (!FFDChatScreen.func_146272_n()) {
                scroll *= 7;
            }
            this.field_146297_k.field_71456_v.func_146158_b().func_146229_b(scroll);
        }
        super.func_146274_d();
    }

    protected void func_73864_a(int mouseX, int mouseY, int mouseButton) throws IOException {
        if (this.autocomplete != null && this.autocomplete.onClick(mouseX, mouseY)) {
            return;
        }
        super.func_73864_a(mouseX, mouseY, mouseButton);
        if (this.autocomplete != null) {
            this.autocomplete.requestUpdate();
        }
    }

    protected void func_73869_a(char typedChar, int keyCode) throws IOException {
        if (this.autocomplete != null && this.autocomplete.onKeyPress(keyCode)) {
            return;
        }
        if (keyCode == 1) {
            this.field_146297_k.func_147108_a((GuiScreen)null);
            return;
        }
        if (keyCode == 28 || keyCode == 156) {
            String text = this.field_146415_a.func_146179_b().trim();
            if (!text.isEmpty()) {
                this.func_175275_f(text);
            }
            this.field_146297_k.func_147108_a(null);
            return;
        }
        if (keyCode == 200) {
            this.func_146402_a(-1);
            this.autocomplete.requestUpdate();
        } else if (keyCode == 208) {
            this.func_146402_a(1);
            this.autocomplete.requestUpdate();
        } else if (keyCode == 201) {
            this.field_146297_k.field_71456_v.func_146158_b().func_146229_b(this.field_146297_k.field_71456_v.func_146158_b().func_146232_i() - 1);
        } else if (keyCode == 209) {
            this.field_146297_k.field_71456_v.func_146158_b().func_146229_b(-this.field_146297_k.field_71456_v.func_146158_b().func_146232_i() + 1);
        } else {
            this.field_146415_a.func_146201_a(typedChar, keyCode);
            if (this.autocomplete != null) {
                this.autocomplete.requestUpdate();
            }
        }
    }

    private static String getInitialText(GuiChat source) {
        Minecraft minecraft = Minecraft.func_71410_x();
        if (minecraft.field_71462_r == null && minecraft.field_71474_y.field_74323_J.func_151470_d()) {
            return "/";
        }
        String text = (String)ReflectionHelper.getPrivateValue(GuiChat.class, (Object)source, (String)"defaultInputFieldText", (String)"field_146410_g");
        return text == null ? "" : text;
    }
}

