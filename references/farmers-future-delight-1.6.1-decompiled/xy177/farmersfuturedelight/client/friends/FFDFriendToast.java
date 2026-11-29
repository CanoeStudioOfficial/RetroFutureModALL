/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.toasts.GuiToast
 *  net.minecraft.client.gui.toasts.IToast
 *  net.minecraft.client.gui.toasts.IToast$Visibility
 */
package xy177.farmersfuturedelight.client.friends;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.toasts.GuiToast;
import net.minecraft.client.gui.toasts.IToast;
import xy177.farmersfuturedelight.client.friends.FFDFriendsWidgets;

public final class FFDFriendToast
implements IToast {
    private final String key;
    private final String name;

    public FFDFriendToast(String key, String name) {
        this.key = key;
        this.name = name;
    }

    public IToast.Visibility func_193653_a(GuiToast manager, long elapsed) {
        FFDFriendsWidgets.sprite("toast_background", 0, 0, 160, 32, 160, 32);
        FFDFriendsWidgets.sprite("friends", 7, 8, 16, 16, 16, 16);
        Minecraft mc = manager.func_192989_b();
        mc.field_71466_p.func_78276_b(FFDFriendsWidgets.text("gui.friends.open", new Object[0]), 28, 5, 0xFFFFFF);
        String message = FFDFriendsWidgets.text(this.key, this.name);
        mc.field_71466_p.func_78279_b(message, 28, 15, 126, 0xCCCCCC);
        return elapsed < 5000L ? IToast.Visibility.SHOW : IToast.Visibility.HIDE;
    }
}

