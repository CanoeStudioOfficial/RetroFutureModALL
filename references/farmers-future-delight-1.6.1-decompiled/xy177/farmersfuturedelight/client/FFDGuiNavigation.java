/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiOptionSlider
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.chat.NarratorChatListener
 *  net.minecraft.util.text.ChatType
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraftforge.client.event.GuiScreenEvent$ActionPerformedEvent$Post
 *  net.minecraftforge.client.event.GuiScreenEvent$ActionPerformedEvent$Pre
 *  net.minecraftforge.client.event.GuiScreenEvent$DrawScreenEvent$Post
 *  net.minecraftforge.client.event.GuiScreenEvent$InitGuiEvent$Post
 *  net.minecraftforge.client.event.GuiScreenEvent$KeyboardInputEvent$Pre
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.eventhandler.Event
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.Side
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.input.Keyboard
 */
package xy177.farmersfuturedelight.client;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiOptionSlider;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.chat.NarratorChatListener;
import net.minecraft.util.text.ChatType;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class FFDGuiNavigation {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD GUI Navigation");
    private static final Set<String> SUPPORTED_SCREENS = new HashSet<String>(Arrays.asList("net.minecraft.client.gui.GuiMainMenu", "net.minecraft.client.gui.GuiIngameMenu", "net.minecraft.client.gui.GuiCreateWorld", "net.minecraft.client.gui.GuiOptions", "net.minecraft.client.gui.GuiVideoSettings", "net.minecraft.client.gui.GuiScreenOptionsSounds", "net.minecraft.client.gui.GuiCustomizeSkin", "xy177.farmersfuturedelight.client.gui.FFDGuiFriendsSettings"));
    private static final Map<GuiScreen, FocusState> STATES = new WeakHashMap<GuiScreen, FocusState>();
    private static Method actionPerformed;

    private FFDGuiNavigation() {
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void initialize(GuiScreenEvent.InitGuiEvent.Post event) {
        if (SUPPORTED_SCREENS.contains(event.getGui().getClass().getName())) {
            STATES.put(event.getGui(), new FocusState(event.getButtonList()));
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void handleKeyboard(GuiScreenEvent.KeyboardInputEvent.Pre event) {
        GuiButton button;
        FocusState state = STATES.get(event.getGui());
        if (state == null || !Keyboard.getEventKeyState()) {
            return;
        }
        int key = Keyboard.getEventKey();
        if (key == 15 || state.keyboardFocus && (key == 200 || key == 208)) {
            int direction = key == 200 || key == 15 && (Keyboard.isKeyDown((int)42) || Keyboard.isKeyDown((int)54)) ? -1 : 1;
            state.move(direction);
            event.setCanceled(true);
        } else if (state.keyboardFocus && (key == 28 || key == 156 || key == 57) && (button = state.focusedButton()) != null && !(button instanceof GuiOptionSlider)) {
            FFDGuiNavigation.activate(event.getGui(), state.buttons, button);
            event.setCanceled(true);
        }
    }

    private static void activate(GuiScreen screen, List<GuiButton> buttons, GuiButton button) {
        GuiScreenEvent.ActionPerformedEvent.Pre event = new GuiScreenEvent.ActionPerformedEvent.Pre(screen, button, buttons);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            return;
        }
        try {
            if (actionPerformed == null) {
                actionPerformed = ObfuscationReflectionHelper.findMethod(GuiScreen.class, (String)"func_146284_a", Void.TYPE, (Class[])new Class[]{GuiButton.class});
            }
            GuiButton active = event.getButton();
            active.func_146113_a(Minecraft.func_71410_x().func_147118_V());
            actionPerformed.invoke((Object)screen, active);
            if (Minecraft.func_71410_x().field_71462_r == screen) {
                MinecraftForge.EVENT_BUS.post((Event)new GuiScreenEvent.ActionPerformedEvent.Post(screen, active, buttons));
            }
        }
        catch (IllegalAccessException | RuntimeException | InvocationTargetException exception) {
            LOGGER.warn("Could not activate focused GUI button", (Throwable)exception);
        }
    }

    @SubscribeEvent
    public static void drawFocus(GuiScreenEvent.DrawScreenEvent.Post event) {
        GuiButton focused;
        FocusState state = STATES.get(event.getGui());
        if (state == null) {
            return;
        }
        if (event.getMouseX() != state.lastMouseX || event.getMouseY() != state.lastMouseY) {
            state.lastMouseX = event.getMouseX();
            state.lastMouseY = event.getMouseY();
            for (int index = 0; index < state.buttons.size(); ++index) {
                GuiButton button = (GuiButton)state.buttons.get(index);
                if (!button.field_146125_m || !button.field_146124_l || event.getMouseX() < button.field_146128_h || event.getMouseX() >= button.field_146128_h + button.field_146120_f || event.getMouseY() < button.field_146129_i || event.getMouseY() >= button.field_146129_i + button.field_146121_g) continue;
                if (state.index != index) {
                    state.index = index;
                    FFDGuiNavigation.narrate(button);
                }
                state.keyboardFocus = false;
                break;
            }
        }
        if ((focused = state.focusedButton()) != null && state.keyboardFocus) {
            int color = -1;
            Gui.func_73734_a((int)(focused.field_146128_h - 1), (int)(focused.field_146129_i - 1), (int)(focused.field_146128_h + focused.field_146120_f + 1), (int)focused.field_146129_i, (int)color);
            Gui.func_73734_a((int)(focused.field_146128_h - 1), (int)(focused.field_146129_i + focused.field_146121_g), (int)(focused.field_146128_h + focused.field_146120_f + 1), (int)(focused.field_146129_i + focused.field_146121_g + 1), (int)color);
            Gui.func_73734_a((int)(focused.field_146128_h - 1), (int)focused.field_146129_i, (int)focused.field_146128_h, (int)(focused.field_146129_i + focused.field_146121_g), (int)color);
            Gui.func_73734_a((int)(focused.field_146128_h + focused.field_146120_f), (int)focused.field_146129_i, (int)(focused.field_146128_h + focused.field_146120_f + 1), (int)(focused.field_146129_i + focused.field_146121_g), (int)color);
        }
    }

    private static void narrate(GuiButton button) {
        NarratorChatListener.field_193643_a.func_192576_a(ChatType.SYSTEM, (ITextComponent)new TextComponentString(button.field_146126_j));
    }

    private static final class FocusState {
        private final List<GuiButton> buttons;
        private int index = -1;
        private int lastMouseX = Integer.MIN_VALUE;
        private int lastMouseY = Integer.MIN_VALUE;
        private boolean keyboardFocus;

        private FocusState(List<GuiButton> buttons) {
            this.buttons = buttons;
        }

        private GuiButton focusedButton() {
            if (this.index < 0 || this.index >= this.buttons.size()) {
                return null;
            }
            GuiButton button = this.buttons.get(this.index);
            return button.field_146124_l && button.field_146125_m ? button : null;
        }

        private void move(int direction) {
            if (this.buttons.isEmpty()) {
                return;
            }
            if (this.index < 0) {
                this.index = direction > 0 ? -1 : 0;
            }
            for (int attempt = 0; attempt < this.buttons.size(); ++attempt) {
                this.index = Math.floorMod(this.index + direction, this.buttons.size());
                GuiButton focused = this.focusedButton();
                if (focused == null) continue;
                this.keyboardFocus = true;
                FFDGuiNavigation.narrate(focused);
                return;
            }
        }
    }
}

