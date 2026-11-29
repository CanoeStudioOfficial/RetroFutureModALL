/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.network.NetHandlerPlayClient
 *  net.minecraft.client.renderer.EntityRenderer
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.Style
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraft.util.text.TextFormatting
 *  net.minecraft.world.GameType
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$ClientTickEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.relauncher.Side
 *  org.lwjgl.input.Keyboard
 */
package xy177.farmersfuturedelight.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.GameType;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import org.lwjgl.input.Keyboard;
import xy177.farmersfuturedelight.client.GuiGameModeSwitcher;
import xy177.farmersfuturedelight.common.FFDConfig;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class FFDGameModeSwitcher {
    private static NetHandlerPlayClient connection;
    private static GameType currentMode;
    private static GameType previousMode;
    private static boolean closedDebugScreen;

    private FFDGameModeSwitcher() {
    }

    public static boolean handleDebugKey(int key) {
        if (key != 62 || !FFDConfig.isGameModeSwitcherEnabled()) {
            return false;
        }
        Minecraft minecraft = Minecraft.func_71410_x();
        if (minecraft.field_71441_e == null || minecraft.field_71439_g == null || minecraft.field_71462_r != null) {
            return true;
        }
        if (FFDGameModeSwitcher.canSwitch(minecraft)) {
            FFDGameModeSwitcher.trackMode(minecraft);
            GameType selected = previousMode != null ? previousMode : (currentMode == GameType.CREATIVE ? GameType.SURVIVAL : GameType.CREATIVE);
            minecraft.func_147108_a((GuiScreen)new GuiGameModeSwitcher(selected));
        } else {
            minecraft.field_71456_v.func_146158_b().func_146227_a(new TextComponentString("").func_150257_a(new TextComponentTranslation("debug.prefix", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.YELLOW).func_150227_a(Boolean.valueOf(true)))).func_150258_a(" ").func_150257_a((ITextComponent)new TextComponentTranslation("debug.farmers_future_delight.gamemodes.error", new Object[0])));
        }
        return true;
    }

    static boolean canSwitch(Minecraft minecraft) {
        return FFDConfig.isGameModeSwitcherEnabled() && minecraft.field_71441_e != null && minecraft.field_71439_g != null && minecraft.field_71442_b != null && minecraft.func_147114_u() != null && minecraft.field_71439_g.func_70003_b(2, "gamemode");
    }

    public static void toggleShader(EntityRenderer renderer) {
        if (!FFDConfig.isGameModeSwitcherEnabled() || !Keyboard.isKeyDown((int)61)) {
            renderer.func_175071_c();
        }
    }

    static void screenClosed() {
        closedDebugScreen = true;
    }

    public static boolean consumeDebugRelease() {
        if (!closedDebugScreen || Keyboard.isKeyDown((int)61)) {
            return false;
        }
        closedDebugScreen = false;
        return true;
    }

    @SubscribeEvent
    public static void trackMode(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            FFDGameModeSwitcher.trackMode(Minecraft.func_71410_x());
        }
    }

    private static void trackMode(Minecraft minecraft) {
        GameType mode;
        NetHandlerPlayClient active = minecraft.func_147114_u();
        GameType gameType = mode = minecraft.field_71442_b == null ? null : minecraft.field_71442_b.func_178889_l();
        if (connection != active || minecraft.field_71439_g == null) {
            connection = active;
            currentMode = mode;
            previousMode = null;
            return;
        }
        if (currentMode != mode) {
            previousMode = currentMode;
            currentMode = mode;
        }
    }
}

