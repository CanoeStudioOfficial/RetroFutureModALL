/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiButtonLanguage
 *  net.minecraft.client.gui.GuiIngameMenu
 *  net.minecraft.client.gui.GuiLanguage
 *  net.minecraft.client.gui.GuiMainMenu
 *  net.minecraft.client.gui.GuiOptions
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.client.settings.KeyBinding
 *  net.minecraftforge.client.event.GuiScreenEvent$ActionPerformedEvent$Pre
 *  net.minecraftforge.client.event.GuiScreenEvent$DrawScreenEvent$Post
 *  net.minecraftforge.client.event.GuiScreenEvent$InitGuiEvent$Post
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.fml.client.registry.ClientRegistry
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.InputEvent$KeyInputEvent
 */
package xy177.farmersfuturedelight.client.friends;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiButtonLanguage;
import net.minecraft.client.gui.GuiIngameMenu;
import net.minecraft.client.gui.GuiLanguage;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import xy177.farmersfuturedelight.client.friends.FFDFriendsClient;
import xy177.farmersfuturedelight.client.friends.FFDFriendsService;
import xy177.farmersfuturedelight.client.friends.FFDFriendsWidgets;
import xy177.farmersfuturedelight.client.gui.FFDGuiAccessibility;
import xy177.farmersfuturedelight.client.gui.FFDGuiFriendsSettings;
import xy177.farmersfuturedelight.common.FFDConfig;

public final class FFDFriendsMenu {
    private static final int FRIENDS = 19771;
    private static final int ACCESSIBILITY = 19772;
    private static final int SETTINGS = 19773;
    private static final KeyBinding OPEN = new KeyBinding("key.ffd.friends", 24, "key.categories.misc");
    private static boolean installed;

    private FFDFriendsMenu() {
    }

    public static void install() {
        if (installed) {
            return;
        }
        installed = true;
        FFDFriendsClient.INSTANCE.install();
        ClientRegistry.registerKeyBinding((KeyBinding)OPEN);
        MinecraftForge.EVENT_BUS.register((Object)new FFDFriendsMenu());
    }

    @SubscribeEvent(priority=EventPriority.LOW)
    public void layout(GuiScreenEvent.InitGuiEvent.Post event) {
        GuiScreen screen = event.getGui();
        List buttons = event.getButtonList();
        if (screen.getClass() == GuiOptions.class) {
            GuiButton done = null;
            for (GuiButton button : buttons) {
                if (button.field_146127_k != 200) continue;
                done = button;
            }
            if (done == null) {
                return;
            }
            int x = done.field_146128_h + done.field_146120_f + 4;
            int y = done.field_146129_i;
            if (x + 20 > screen.field_146294_l) {
                return;
            }
            for (GuiButton button : buttons) {
                if (!button.field_146125_m || !this.overlap(button, x, y, 20, 20)) continue;
                return;
            }
            buttons.add(new FFDFriendsWidgets.MenuButton(19773, x, y, 20, I18n.func_135052_a((String)"ffd.friends.settings", (Object[])new Object[0]), "friends", 16, 16));
            return;
        }
        if (!FFDConfig.modernMenuVisuals) {
            return;
        }
        if (screen.getClass() == GuiMainMenu.class) {
            GuiButton language = null;
            GuiButton options = null;
            GuiButton quit = null;
            for (GuiButton button : buttons) {
                if (button.field_146127_k == 5 && button instanceof GuiButtonLanguage) {
                    language = button;
                }
                if (button.field_146127_k == 0 && button.getClass() == GuiButton.class) {
                    options = button;
                }
                if (button.field_146127_k != 4 || button.getClass() != GuiButton.class) continue;
                quit = button;
            }
            if (language == null || options == null || quit == null || options.field_146129_i != quit.field_146129_i) {
                return;
            }
            int x = screen.field_146294_l / 2 - 34;
            int y = screen.field_146295_m / 4 + (Minecraft.func_71410_x().func_71355_q() ? 96 : 120);
            for (GuiButton button : buttons) {
                if (button == language || button == options || button == quit || !button.field_146125_m || !this.overlap(button, x, y, 68, 20) && !this.overlap(button, options.field_146128_h, y + 24, options.field_146120_f, options.field_146121_g) && !this.overlap(button, quit.field_146128_h, y + 24, quit.field_146120_f, quit.field_146121_g)) continue;
                return;
            }
            options.field_146129_i = y + 24;
            quit.field_146129_i = y + 24;
            buttons.remove(language);
            buttons.add(new FFDFriendsWidgets.MenuButton(19771, x, y, 20, FFDFriendsWidgets.text("gui.friends.open", new Object[0]), "friends", 16, 16));
            buttons.add(new FFDFriendsWidgets.MenuButton(5, x + 24, y, 20, I18n.func_135052_a((String)"options.language", (Object[])new Object[0]), "language", 16, 16));
            buttons.add(new FFDFriendsWidgets.MenuButton(19772, x + 48, y, 20, I18n.func_135052_a((String)"ffd.options.accessibility", (Object[])new Object[0]), "accessibility", 16, 16));
        } else if (screen.getClass() == GuiIngameMenu.class) {
            int x = 8;
            int y = screen.field_146295_m - 32;
            for (GuiButton button : buttons) {
                if (!button.field_146125_m || !this.overlap(button, x, y, 20, 20)) continue;
                return;
            }
            buttons.add(new FFDFriendsWidgets.MenuButton(19771, x, y, 20, FFDFriendsWidgets.text("gui.friends.open", new Object[0]), "friends", 16, 16));
        }
    }

    private boolean overlap(GuiButton button, int x, int y, int width, int height) {
        return x < button.field_146128_h + button.field_146120_f && x + width > button.field_146128_h && y < button.field_146129_i + button.field_146121_g && y + height > button.field_146129_i;
    }

    @SubscribeEvent
    public void action(GuiScreenEvent.ActionPerformedEvent.Pre event) {
        if (!(event.getGui() instanceof GuiMainMenu || event.getGui() instanceof GuiIngameMenu || event.getGui() instanceof GuiOptions)) {
            return;
        }
        if (!(event.getButton() instanceof FFDFriendsWidgets.Button)) {
            return;
        }
        Minecraft mc = Minecraft.func_71410_x();
        GuiButton button = event.getButton();
        if (button.field_146127_k == 19773) {
            event.setCanceled(true);
            mc.func_147108_a((GuiScreen)new FFDGuiFriendsSettings(event.getGui()));
        } else if (button.field_146127_k == 19771) {
            event.setCanceled(true);
            FFDFriendsClient.INSTANCE.open(event.getGui());
        } else if (button.field_146127_k == 19772) {
            event.setCanceled(true);
            mc.func_147108_a((GuiScreen)new FFDGuiAccessibility(event.getGui()));
        } else if (button.field_146127_k == 5) {
            event.setCanceled(true);
            mc.func_147108_a((GuiScreen)new GuiLanguage(event.getGui(), mc.field_71474_y, mc.func_135016_M()));
        }
    }

    @SubscribeEvent
    public void key(InputEvent.KeyInputEvent event) {
        if (OPEN.func_151468_f() && Minecraft.func_71410_x().field_71462_r == null) {
            FFDFriendsClient.INSTANCE.open(null);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public void hover(GuiScreenEvent.DrawScreenEvent.Post event) {
        GuiScreen screen = event.getGui();
        if (!(screen instanceof GuiMainMenu || screen instanceof GuiIngameMenu || screen instanceof GuiOptions)) {
            return;
        }
        List buttons = (List)ObfuscationReflectionHelper.getPrivateValue(GuiScreen.class, (Object)screen, (String)"field_146292_n");
        for (GuiButton button : buttons) {
            if (!(button instanceof FFDFriendsWidgets.Button)) continue;
            if (button.field_146127_k == 19771) {
                int count;
                FFDFriendsService.Data data = FFDFriendsClient.INSTANCE.data();
                int n = count = data.enabled ? data.incoming.size() + data.outgoing.size() : 0;
                if (count > 0) {
                    String label = count > 5 ? "5+" : Integer.toString(count);
                    int w = Minecraft.func_71410_x().field_71466_p.func_78256_a(label);
                    Gui.func_73734_a((int)(button.field_146128_h + 16 - w / 2), (int)(button.field_146129_i - 4), (int)(button.field_146128_h + 20 + (w + 1) / 2), (int)(button.field_146129_i + 6), (int)-5234656);
                    Minecraft.func_71410_x().field_71466_p.func_78276_b(label, button.field_146128_h + 18 - w / 2, button.field_146129_i - 3, 0xFFFFFF);
                }
            }
            if (!button.field_146125_m || event.getMouseX() < button.field_146128_h || event.getMouseX() >= button.field_146128_h + button.field_146120_f || event.getMouseY() < button.field_146129_i || event.getMouseY() >= button.field_146129_i + button.field_146121_g) continue;
            FFDFriendsWidgets.tooltip(screen, button.field_146127_k == 19771 ? FFDFriendsWidgets.text("gui.friends.open.tooltip", new Object[0]) : button.field_146126_j, event.getMouseX(), event.getMouseY(), button);
        }
    }
}

