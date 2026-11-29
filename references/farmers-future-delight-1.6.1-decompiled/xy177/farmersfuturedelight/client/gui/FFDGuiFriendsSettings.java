/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiConfirmOpenLink
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.GuiYesNo
 *  net.minecraft.client.resources.I18n
 */
package xy177.farmersfuturedelight.client.gui;

import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;
import java.util.Locale;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiConfirmOpenLink;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.resources.I18n;
import xy177.farmersfuturedelight.client.friends.FFDFriendsClient;
import xy177.farmersfuturedelight.client.friends.FFDFriendsPreferences;
import xy177.farmersfuturedelight.client.friends.FFDFriendsService;
import xy177.farmersfuturedelight.client.friends.FFDFriendsWidgets;
import xy177.farmersfuturedelight.client.gui.FFDGuiFriends;

public final class FFDGuiFriendsSettings
extends GuiScreen {
    private final GuiScreen parent;
    private final FFDFriendsClient client = FFDFriendsClient.INSTANCE;
    private static final String ACCOUNT_SETTINGS = "https://aka.ms/MinecraftJavaXboxPrivacyAndSafety";

    public FFDGuiFriendsSettings(GuiScreen parent) {
        this.parent = parent;
    }

    private static String text(String key, Object ... args) {
        return FFDFriendsWidgets.text(key, args);
    }

    public static void confirmEnabled(GuiScreen parent) {
        Minecraft mc = Minecraft.func_71410_x();
        UUID selected = FFDFriendsClient.INSTANCE.account();
        mc.func_147108_a((GuiScreen)new GuiYesNo((accepted, id) -> {
            mc.func_147108_a(parent);
            if (accepted && selected != null && selected.equals(FFDFriendsClient.INSTANCE.account())) {
                FFDFriendsClient.INSTANCE.settings(true, true);
            }
        }, FFDGuiFriendsSettings.text("options.friendsList.confirm.title", new Object[0]), FFDGuiFriendsSettings.text("options.friendsList.confirm.message", FFDGuiFriendsSettings.text("options.friendsList.confirm.message.link", new Object[0])), FFDGuiFriendsSettings.text("options.friendsList.confirm.turnOn", new Object[0]), I18n.func_135052_a((String)"gui.cancel", (Object[])new Object[0]), 0));
    }

    public void func_73866_w_() {
        this.field_146289_q = FFDFriendsWidgets.font();
        this.field_146292_n.clear();
        int y = Math.max(36, this.field_146295_m / 6);
        for (int i = 0; i < 4; ++i) {
            this.func_189646_b(new FFDFriendsWidgets.Button(i, this.field_146294_l / 2 - 155 + i % 2 * 160, y + i / 2 * 24, 150, ""));
        }
        this.func_189646_b(new FFDFriendsWidgets.Button(4, this.field_146294_l / 2 - 155, y + 56, 310, I18n.func_135052_a((String)"ffd.friends.manage_account", (Object[])new Object[0])));
        this.func_189646_b(new FFDFriendsWidgets.Button(5, this.field_146294_l / 2 - 155, y + 80, 310, I18n.func_135052_a((String)"ffd.friends.disconnect", (Object[])new Object[0])));
        this.func_189646_b(new FFDFriendsWidgets.Button(6, this.field_146294_l / 2 - 100, this.field_146295_m - 28, 200, I18n.func_135052_a((String)"gui.done", (Object[])new Object[0])));
        this.func_73876_c();
    }

    private String toggle(String key, boolean value) {
        return FFDGuiFriendsSettings.text(key, new Object[0]) + ": " + I18n.func_135052_a((String)(value ? "options.on" : "options.off"), (Object[])new Object[0]);
    }

    public void func_73876_c() {
        ((GuiButton)this.field_146292_n.get((int)0)).field_146126_j = this.toggle("options.friendsList", this.client.data().enabled);
        ((GuiButton)this.field_146292_n.get((int)1)).field_146126_j = this.toggle("options.allowFriendRequests", this.client.data().allowRequests);
        ((GuiButton)this.field_146292_n.get((int)2)).field_146126_j = this.toggle("options.inGameNotification", FFDFriendsPreferences.notifications());
        String visibility = (new String[]{"none", "limited", "all"})[FFDFriendsPreferences.sharing()];
        ((GuiButton)this.field_146292_n.get((int)3)).field_146126_j = FFDGuiFriendsSettings.text("options.sharePresence", new Object[0]) + ": " + FFDGuiFriendsSettings.text("options.sharePresence." + visibility, new Object[0]);
        for (int i = 0; i < 4; ++i) {
            ((GuiButton)this.field_146292_n.get((int)i)).field_146124_l = this.client.canAct() && (i == 0 || this.client.data().enabled);
        }
    }

    protected void func_146284_a(GuiButton button) {
        if (!button.field_146124_l) {
            return;
        }
        switch (button.field_146127_k) {
            case 0: {
                if (this.client.data().enabled) {
                    this.client.settings(false, false);
                    break;
                }
                FFDGuiFriendsSettings.confirmEnabled(this);
                break;
            }
            case 1: {
                this.client.settings(this.client.data().enabled, !this.client.data().allowRequests);
                break;
            }
            case 2: {
                FFDFriendsPreferences.notifications(!FFDFriendsPreferences.notifications());
                break;
            }
            case 3: {
                FFDFriendsPreferences.sharing((FFDFriendsPreferences.sharing() + 1) % 3);
                this.client.presenceChanged();
                break;
            }
            case 4: {
                this.field_146297_k.func_147108_a((GuiScreen)new GuiConfirmOpenLink((accepted, id) -> {
                    this.field_146297_k.func_147108_a((GuiScreen)this);
                    if (accepted) {
                        try {
                            Desktop.getDesktop().browse(URI.create(ACCOUNT_SETTINGS));
                        }
                        catch (Exception exception) {
                            // empty catch block
                        }
                    }
                }, ACCOUNT_SETTINGS, 0, true));
                break;
            }
            case 5: {
                this.client.disconnect();
                this.field_146297_k.func_147108_a(this.parent instanceof FFDGuiFriends ? ((FFDGuiFriends)this.parent).previous() : this.parent);
                break;
            }
            case 6: {
                this.field_146297_k.func_147108_a(this.parent);
                break;
            }
        }
        if (this.field_146297_k.field_71462_r == this) {
            this.func_73876_c();
        }
    }

    protected void func_73869_a(char c, int key) throws IOException {
        if (key == 1) {
            this.field_146297_k.func_147108_a(this.parent);
        } else {
            super.func_73869_a(c, key);
        }
    }

    public void func_73863_a(int x, int y, float ticks) {
        FFDFriendsService.Error error;
        this.func_146276_q_();
        this.func_73732_a(this.field_146289_q, FFDGuiFriendsSettings.text("gui.friends.open", new Object[0]) + " - " + I18n.func_135052_a((String)"options.title", (Object[])new Object[0]), this.field_146294_l / 2, 16, 0xFFFFFF);
        FFDFriendsService.Error error2 = error = this.client.error() != null ? this.client.error() : this.client.actionError();
        if (error != null) {
            this.field_146289_q.func_78279_b(I18n.func_135052_a((String)("ffd.friends.error." + error.name().toLowerCase(Locale.ROOT)), (Object[])new Object[0]), this.field_146294_l / 2 - 155, Math.max(36, this.field_146295_m / 6) + 108, 310, 0xFF7777);
        }
        super.func_73863_a(x, y, ticks);
        for (GuiButton button : this.field_146292_n) {
            String key;
            if (!button.field_146125_m || !button.func_146115_a()) continue;
            if (button.field_146127_k == 1) {
                key = "options.allowFriendRequests.tooltip";
            } else if (button.field_146127_k == 2) {
                key = "options.inGameNotification.tooltip";
            } else {
                if (button.field_146127_k != 3) continue;
                key = "options.sharePresence." + (new String[]{"none", "limited", "all"})[FFDFriendsPreferences.sharing()] + ".tooltip";
            }
            FFDFriendsWidgets.tooltip(this, FFDGuiFriendsSettings.text(key, new Object[0]), x, y, button);
        }
    }

    public boolean func_73868_f() {
        return false;
    }
}

