/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiOptions
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.chat.NarratorChatListener
 *  net.minecraft.client.settings.GameSettings$Options
 *  net.minecraft.util.text.ChatType
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.util.text.translation.I18n
 *  net.minecraftforge.client.event.GuiScreenEvent$ActionPerformedEvent$Pre
 *  net.minecraftforge.client.event.GuiScreenEvent$InitGuiEvent$Post
 *  net.minecraftforge.fml.client.config.GuiSlider
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.Side
 *  org.lwjgl.input.Keyboard
 */
package xy177.farmersfuturedelight.client.gui;

import java.io.IOException;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.chat.NarratorChatListener;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.text.ChatType;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.translation.I18n;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.client.config.GuiSlider;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import org.lwjgl.input.Keyboard;
import xy177.farmersfuturedelight.client.FFDClientOptions;
import xy177.farmersfuturedelight.client.FFDModernMenus;
import xy177.farmersfuturedelight.common.FFDConfig;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public class FFDGuiAccessibility
extends GuiScreen {
    private static final int OPTIONS_BUTTON_ID = 19001;
    private static final int NARRATOR_BUTTON_ID = 0;
    private static final int TEXT_BACKGROUND_BUTTON_ID = 1;
    private static final int BACKGROUND_SCOPE_BUTTON_ID = 2;
    private static final int SNEAK_BUTTON_ID = 3;
    private static final int SPRINT_BUTTON_ID = 4;
    private static final int DONE_BUTTON_ID = 5;
    private final GuiScreen parent;
    private int focusedButton;

    public FFDGuiAccessibility(GuiScreen parent) {
        this.parent = parent;
    }

    @SubscribeEvent
    public static void addOptionsButton(GuiScreenEvent.InitGuiEvent.Post event) {
        int[] position;
        if (event.getGui() instanceof GuiOptions && (position = FFDGuiAccessibility.findOptionsPosition(event.getGui(), event.getButtonList())) != null) {
            event.getButtonList().add(new GuiButton(19001, position[0], position[1], 150, 20, I18n.func_74838_a((String)"ffd.options.accessibility")));
        }
    }

    private static int[] findOptionsPosition(GuiScreen screen, List<GuiButton> buttons) {
        int centerX = screen.field_146294_l / 2;
        int[] columns = new int[]{centerX - 155, centerX + 5};
        int minimumY = screen.field_146295_m / 6 + 12;
        int maximumY = screen.field_146295_m - 24;
        for (int y = minimumY; y <= maximumY; y += 2) {
            for (int x : columns) {
                if (!FFDGuiAccessibility.isFreePosition(buttons, x, y, 150, 20)) continue;
                return new int[]{x, y};
            }
        }
        int[] edgeColumns = new int[]{5, screen.field_146294_l - 155};
        for (int y = 5; y <= maximumY; y += 2) {
            for (int x : edgeColumns) {
                if (!FFDGuiAccessibility.isFreePosition(buttons, x, y, 150, 20)) continue;
                return new int[]{x, y};
            }
        }
        return null;
    }

    private static boolean isFreePosition(List<GuiButton> buttons, int x, int y, int width, int height) {
        for (GuiButton button : buttons) {
            if (x >= button.field_146128_h + button.field_146120_f || x + width <= button.field_146128_h || y >= button.field_146129_i + button.field_146121_g || y + height <= button.field_146129_i) continue;
            return false;
        }
        return true;
    }

    @SubscribeEvent
    public static void openAccessibilityScreen(GuiScreenEvent.ActionPerformedEvent.Pre event) {
        if (event.getGui() instanceof GuiOptions && event.getButton().field_146127_k == 19001) {
            event.setCanceled(true);
            Minecraft.func_71410_x().func_147108_a((GuiScreen)new FFDGuiAccessibility(event.getGui()));
        }
    }

    public void func_73866_w_() {
        int centerX = this.field_146294_l / 2;
        int firstY = Math.max(34, this.field_146295_m / 6);
        this.field_146292_n.clear();
        this.field_146292_n.add(new GuiButton(0, centerX - 100, firstY, 200, 20, this.field_146297_k.field_71474_y.func_74297_c(GameSettings.Options.NARRATOR)));
        this.field_146292_n.add(new GuiSlider(1, centerX - 155, firstY + 26, 310, 20, I18n.func_74838_a((String)"ffd.options.text_background_opacity") + ": ", "%", 0.0, 100.0, (double)FFDClientOptions.textBackgroundOpacity() * 100.0, false, true, slider -> FFDClientOptions.setTextBackgroundOpacity((float)slider.getValue() / 100.0f)));
        this.field_146292_n.add(new GuiButton(2, centerX - 155, firstY + 52, 310, 20, this.backgroundScopeLabel()));
        this.field_146292_n.add(new GuiButton(3, centerX - 155, firstY + 78, 150, 20, this.inputLabel("key.sneak", FFDClientOptions.toggleSneak())));
        this.field_146292_n.add(new GuiButton(4, centerX + 5, firstY + 78, 150, 20, this.inputLabel("key.sprint", FFDClientOptions.toggleSprint())));
        if (FFDConfig.modernMenuVisuals) {
            this.field_146292_n.add(FFDModernMenus.blurSlider(6, centerX - 155, firstY + 104, 310));
        }
        this.field_146292_n.add(new GuiButton(5, centerX - 100, this.field_146295_m - 28, I18n.func_74838_a((String)"gui.done")));
        this.focusedButton = 0;
        this.narrateFocusedButton();
    }

    protected void func_146284_a(GuiButton button) {
        if (!button.field_146124_l) {
            return;
        }
        if (button.field_146127_k == 0) {
            this.field_146297_k.field_71474_y.func_74306_a(GameSettings.Options.NARRATOR, 1);
            this.field_146297_k.field_71474_y.func_74303_b();
            button.field_146126_j = this.field_146297_k.field_71474_y.func_74297_c(GameSettings.Options.NARRATOR);
        } else if (button.field_146127_k == 2) {
            FFDClientOptions.setBackgroundForChatOnly(!FFDClientOptions.backgroundForChatOnly());
            button.field_146126_j = this.backgroundScopeLabel();
        } else if (button.field_146127_k == 3) {
            FFDClientOptions.setToggleSneak(!FFDClientOptions.toggleSneak());
            button.field_146126_j = this.inputLabel("key.sneak", FFDClientOptions.toggleSneak());
        } else if (button.field_146127_k == 4) {
            FFDClientOptions.setToggleSprint(!FFDClientOptions.toggleSprint());
            button.field_146126_j = this.inputLabel("key.sprint", FFDClientOptions.toggleSprint());
        } else if (button.field_146127_k == 5) {
            this.field_146297_k.func_147108_a(this.parent);
        }
    }

    protected void func_73869_a(char typedChar, int keyCode) throws IOException {
        if (keyCode == 15 && !this.field_146292_n.isEmpty()) {
            int step = Keyboard.isKeyDown((int)42) || Keyboard.isKeyDown((int)54) ? -1 : 1;
            this.moveFocus(step);
            return;
        }
        if (!(keyCode != 200 && keyCode != 208 || this.field_146292_n.isEmpty())) {
            this.moveFocus(keyCode == 208 ? 1 : -1);
            return;
        }
        if ((keyCode == 28 || keyCode == 156 || keyCode == 57) && this.focusedButton < this.field_146292_n.size()) {
            this.func_146284_a((GuiButton)this.field_146292_n.get(this.focusedButton));
            return;
        }
        if (!(this.focusedButton >= this.field_146292_n.size() || ((GuiButton)this.field_146292_n.get((int)this.focusedButton)).field_146127_k != 1 && ((GuiButton)this.field_146292_n.get((int)this.focusedButton)).field_146127_k != 6 || keyCode != 203 && keyCode != 205)) {
            GuiSlider slider = (GuiSlider)this.field_146292_n.get(this.focusedButton);
            double amount = slider.field_146127_k == 6 ? 0.1 : 0.05;
            slider.sliderValue = slider.sliderValue + (keyCode == 205 ? amount : -amount);
            slider.updateSlider();
            this.narrateFocusedButton();
            return;
        }
        super.func_73869_a(typedChar, keyCode);
    }

    protected void func_73864_a(int mouseX, int mouseY, int mouseButton) throws IOException {
        int previousFocus = this.focusedButton;
        for (int index = 0; index < this.field_146292_n.size(); ++index) {
            GuiButton button = (GuiButton)this.field_146292_n.get(index);
            if (!button.field_146125_m || mouseX < button.field_146128_h || mouseX >= button.field_146128_h + button.field_146120_f || mouseY < button.field_146129_i || mouseY >= button.field_146129_i + button.field_146121_g) continue;
            this.focusedButton = index;
            break;
        }
        super.func_73864_a(mouseX, mouseY, mouseButton);
        if (this.focusedButton != previousFocus) {
            this.narrateFocusedButton();
        }
    }

    public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_73732_a(this.field_146289_q, I18n.func_74838_a((String)"ffd.options.accessibility.title"), this.field_146294_l / 2, 20, 0xFFFFFF);
        if (this.focusedButton < this.field_146292_n.size()) {
            GuiButton button = (GuiButton)this.field_146292_n.get(this.focusedButton);
            int color = -1;
            FFDGuiAccessibility.func_73734_a((int)(button.field_146128_h - 2), (int)(button.field_146129_i - 2), (int)(button.field_146128_h + button.field_146120_f + 2), (int)button.field_146129_i, (int)color);
            FFDGuiAccessibility.func_73734_a((int)(button.field_146128_h - 2), (int)(button.field_146129_i + button.field_146121_g), (int)(button.field_146128_h + button.field_146120_f + 2), (int)(button.field_146129_i + button.field_146121_g + 2), (int)color);
            FFDGuiAccessibility.func_73734_a((int)(button.field_146128_h - 2), (int)button.field_146129_i, (int)button.field_146128_h, (int)(button.field_146129_i + button.field_146121_g), (int)color);
            FFDGuiAccessibility.func_73734_a((int)(button.field_146128_h + button.field_146120_f), (int)button.field_146129_i, (int)(button.field_146128_h + button.field_146120_f + 2), (int)(button.field_146129_i + button.field_146121_g), (int)color);
        }
    }

    private void narrateFocusedButton() {
        if (this.focusedButton < this.field_146292_n.size()) {
            NarratorChatListener.field_193643_a.func_192576_a(ChatType.SYSTEM, (ITextComponent)new TextComponentString(((GuiButton)this.field_146292_n.get((int)this.focusedButton)).field_146126_j));
        }
    }

    private void moveFocus(int direction) {
        for (int attempt = 0; attempt < this.field_146292_n.size(); ++attempt) {
            this.focusedButton = (this.focusedButton + direction + this.field_146292_n.size()) % this.field_146292_n.size();
            GuiButton button = (GuiButton)this.field_146292_n.get(this.focusedButton);
            if (!button.field_146125_m || !button.field_146124_l) continue;
            this.narrateFocusedButton();
            return;
        }
    }

    private String backgroundScopeLabel() {
        return I18n.func_74838_a((String)"ffd.options.text_background") + ": " + I18n.func_74838_a((String)(FFDClientOptions.backgroundForChatOnly() ? "ffd.options.text_background.chat" : "ffd.options.text_background.everywhere"));
    }

    private String inputLabel(String key, boolean toggle) {
        return I18n.func_74838_a((String)key) + ": " + I18n.func_74838_a((String)(toggle ? "ffd.options.key.toggle" : "ffd.options.key.hold"));
    }

    public void func_146281_b() {
        FFDClientOptions.save();
        this.field_146297_k.field_71474_y.func_74303_b();
        super.func_146281_b();
    }
}

