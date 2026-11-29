/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.settings.KeyBinding
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.math.MathHelper
 *  net.minecraftforge.common.config.Configuration
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.InputEvent$KeyInputEvent
 *  net.minecraftforge.fml.common.gameevent.InputEvent$MouseInputEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$ClientTickEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.client;

import java.io.File;
import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class FFDClientOptions {
    private static Configuration configuration;
    private static float textBackgroundOpacity;
    private static boolean backgroundForChatOnly;
    private static boolean toggleSneak;
    private static boolean toggleSprint;
    private static int menuBackgroundBlur;
    private static boolean sneakHeld;
    private static boolean sprintHeld;
    private static boolean sneaking;
    private static boolean sprinting;
    private static boolean inputSuspended;
    private static boolean restoreSneakAfterSuspension;
    private static boolean restoreSprintAfterSuspension;
    private static EntityPlayer lastPlayer;

    private FFDClientOptions() {
    }

    private static void load() {
        if (configuration != null) {
            return;
        }
        configuration = new Configuration(new File(Minecraft.func_71410_x().field_71412_D, "config/farmers_future_delight/client-options.cfg"));
        configuration.load();
        textBackgroundOpacity = configuration.getFloat("textBackgroundOpacity", "accessibility", 0.5f, 0.0f, 1.0f, "");
        backgroundForChatOnly = configuration.getBoolean("backgroundForChatOnly", "accessibility", true, "");
        toggleSneak = configuration.getBoolean("toggleSneak", "controls", false, "");
        toggleSprint = configuration.getBoolean("toggleSprint", "controls", false, "");
        menuBackgroundBlur = configuration.getInt("menuBackgroundBlur", "menus", 5, 0, 10, "");
        if (configuration.hasChanged()) {
            configuration.save();
        }
    }

    public static float textBackgroundOpacity() {
        FFDClientOptions.load();
        return textBackgroundOpacity;
    }

    public static boolean backgroundForChatOnly() {
        FFDClientOptions.load();
        return backgroundForChatOnly;
    }

    public static boolean toggleSneak() {
        FFDClientOptions.load();
        return toggleSneak;
    }

    public static boolean toggleSprint() {
        FFDClientOptions.load();
        return toggleSprint;
    }

    public static void setTextBackgroundOpacity(float opacity) {
        FFDClientOptions.load();
        textBackgroundOpacity = MathHelper.func_76131_a((float)opacity, (float)0.0f, (float)1.0f);
        configuration.get("accessibility", "textBackgroundOpacity", 0.5).set((double)textBackgroundOpacity);
    }

    public static void setBackgroundForChatOnly(boolean chatOnly) {
        FFDClientOptions.load();
        backgroundForChatOnly = chatOnly;
        configuration.get("accessibility", "backgroundForChatOnly", true).set(chatOnly);
    }

    public static void setToggleSneak(boolean enabled) {
        FFDClientOptions.load();
        toggleSneak = enabled;
        sneaking = false;
        restoreSneakAfterSuspension = false;
        sneakHeld = Minecraft.func_71410_x().field_71474_y.field_74311_E.func_151470_d();
        configuration.get("controls", "toggleSneak", false).set(enabled);
    }

    public static void setToggleSprint(boolean enabled) {
        FFDClientOptions.load();
        toggleSprint = enabled;
        sprinting = false;
        restoreSprintAfterSuspension = false;
        sprintHeld = Minecraft.func_71410_x().field_71474_y.field_151444_V.func_151470_d();
        configuration.get("controls", "toggleSprint", false).set(enabled);
    }

    public static void save() {
        FFDClientOptions.load();
        if (configuration.hasChanged()) {
            configuration.save();
        }
    }

    public static int menuBackgroundBlur() {
        FFDClientOptions.load();
        return menuBackgroundBlur;
    }

    public static void setMenuBackgroundBlur(int radius) {
        FFDClientOptions.load();
        menuBackgroundBlur = MathHelper.func_76125_a((int)radius, (int)0, (int)10);
        configuration.get("menus", "menuBackgroundBlur", 5).set(menuBackgroundBlur);
        FFDClientOptions.save();
    }

    public static int chatBackgroundColor(int unfadedTextAlpha) {
        return (int)((float)MathHelper.func_76125_a((int)unfadedTextAlpha, (int)0, (int)255) * FFDClientOptions.textBackgroundOpacity()) << 24;
    }

    public static int textBackgroundColor(int originalColor) {
        return FFDClientOptions.backgroundForChatOnly() ? originalColor : (int)(255.0f * FFDClientOptions.textBackgroundOpacity()) << 24;
    }

    public static boolean effectiveKeyState(KeyBinding binding) {
        Minecraft minecraft = Minecraft.func_71410_x();
        boolean held = binding.func_151470_d();
        if (binding != minecraft.field_71474_y.field_74311_E && binding != minecraft.field_71474_y.field_151444_V) {
            return held;
        }
        FFDClientOptions.load();
        if (minecraft.field_71439_g == null || minecraft.field_71462_r != null || !minecraft.field_71415_G) {
            if (!inputSuspended) {
                restoreSneakAfterSuspension = sneaking && minecraft.field_71474_y.field_74311_E.func_151463_i() >= 0;
                restoreSprintAfterSuspension = sprinting && minecraft.field_71474_y.field_151444_V.func_151463_i() >= 0;
                sneaking = false;
                sprinting = false;
            }
            inputSuspended = true;
            return false;
        }
        if (inputSuspended) {
            sneaking = restoreSneakAfterSuspension;
            sprinting = restoreSprintAfterSuspension;
            restoreSneakAfterSuspension = false;
            restoreSprintAfterSuspension = false;
            sneakHeld = minecraft.field_71474_y.field_74311_E.func_151470_d();
            sprintHeld = minecraft.field_71474_y.field_151444_V.func_151470_d();
            inputSuspended = false;
        }
        if (binding == minecraft.field_71474_y.field_74311_E) {
            if (held && !sneakHeld && toggleSneak) {
                sneaking = !sneaking;
            }
            sneakHeld = held;
            return toggleSneak ? sneaking : held;
        }
        if (held && !sprintHeld && toggleSprint) {
            sprinting = !sprinting;
        }
        sprintHeld = held;
        return toggleSprint ? sprinting : held;
    }

    @SubscribeEvent
    public static void updateKeyboard(InputEvent.KeyInputEvent event) {
        FFDClientOptions.updateKeys();
    }

    @SubscribeEvent
    public static void updateMouse(InputEvent.MouseInputEvent event) {
        FFDClientOptions.updateKeys();
    }

    private static void updateKeys() {
        Minecraft minecraft = Minecraft.func_71410_x();
        if (minecraft.field_71474_y != null) {
            FFDClientOptions.effectiveKeyState(minecraft.field_71474_y.field_74311_E);
            FFDClientOptions.effectiveKeyState(minecraft.field_71474_y.field_151444_V);
        }
    }

    @SubscribeEvent
    public static void resetOnWorldChange(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.START) {
            return;
        }
        Minecraft minecraft = Minecraft.func_71410_x();
        if (lastPlayer != minecraft.field_71439_g || minecraft.field_71439_g != null && !minecraft.field_71439_g.func_70089_S()) {
            sneaking = false;
            sprinting = false;
            sneakHeld = false;
            sprintHeld = false;
            inputSuspended = true;
            restoreSneakAfterSuspension = false;
            restoreSprintAfterSuspension = false;
            lastPlayer = minecraft.field_71439_g;
        }
    }

    static {
        textBackgroundOpacity = 0.5f;
        backgroundForChatOnly = true;
        menuBackgroundBlur = 5;
        inputSuspended = true;
    }
}

