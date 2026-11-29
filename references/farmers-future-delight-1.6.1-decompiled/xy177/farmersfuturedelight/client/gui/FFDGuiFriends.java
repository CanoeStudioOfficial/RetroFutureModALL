/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.GuiTextField
 *  net.minecraft.client.gui.GuiUtilRenderComponents
 *  net.minecraft.client.gui.GuiYesNo
 *  net.minecraft.client.gui.ScaledResolution
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.Style
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraft.util.text.TextFormatting
 *  net.minecraft.util.text.event.ClickEvent
 *  net.minecraft.util.text.event.ClickEvent$Action
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 *  org.lwjgl.opengl.GL11
 */
package xy177.farmersfuturedelight.client.gui;

import java.io.IOException;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.GuiUtilRenderComponents;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.event.ClickEvent;
import org.lwjgl.BufferUtils;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;
import xy177.farmersfuturedelight.client.FFDModernMenus;
import xy177.farmersfuturedelight.client.friends.FFDFriendsClient;
import xy177.farmersfuturedelight.client.friends.FFDFriendsService;
import xy177.farmersfuturedelight.client.friends.FFDFriendsSkins;
import xy177.farmersfuturedelight.client.friends.FFDFriendsWidgets;
import xy177.farmersfuturedelight.client.gui.FFDGuiFriendsSettings;

public final class FFDGuiFriends
extends GuiScreen {
    private final GuiScreen parent;
    private final FFDFriendsClient client = FFDFriendsClient.INSTANCE;
    private final List<Row> rows = new ArrayList<Row>();
    private final IntBuffer scissor = BufferUtils.createIntBuffer((int)16);
    private List<ITextComponent> footerLines;
    private List<ITextComponent> emptyLines;
    private GuiTextField name;
    private GuiButton send;
    private GuiButton friendsTab;
    private GuiButton pendingTab;
    private GuiButton enable;
    private int left;
    private int top;
    private int panelWidth;
    private int bottom;
    private int listTop;
    private int rowsHeight;
    private int tab;
    private int scroll;
    private int selected;
    private int focus = -1;
    private boolean dragging;
    private int version = -1;

    public FFDGuiFriends(GuiScreen parent) {
        this.parent = parent;
    }

    public GuiScreen previous() {
        return this.parent;
    }

    private static String text(String key, Object ... args) {
        return FFDFriendsWidgets.text(key, args);
    }

    public void func_73866_w_() {
        String input;
        String string = input = this.name == null ? "" : this.name.func_146179_b();
        if (this.parent != null) {
            this.parent.func_146280_a(this.field_146297_k, this.field_146294_l, this.field_146295_m);
        }
        this.field_146289_q = FFDFriendsWidgets.font();
        Keyboard.enableRepeatEvents((boolean)true);
        this.panelWidth = Math.min(220, this.field_146294_l - 32);
        this.left = (this.field_146294_l - this.panelWidth) / 2;
        this.top = 40;
        this.bottom = this.field_146295_m - 40;
        this.field_146292_n.clear();
        this.friendsTab = this.func_189646_b(new FFDFriendsWidgets.Tab(0, this.left, this.top - 27, this.panelWidth / 2, FFDGuiFriends.text("gui.friends.tab_friends", new Object[0])));
        this.pendingTab = this.func_189646_b(new FFDFriendsWidgets.Tab(1, this.left + this.panelWidth / 2, this.top - 27, this.panelWidth - this.panelWidth / 2, FFDGuiFriends.text("gui.friends.requests_count", 0)));
        this.name = new NameField(this.left + 8, this.top + 3, this.panelWidth - 39);
        this.name.func_146203_f(16);
        this.name.func_146180_a(input);
        this.name.func_146195_b(this.focus == 0);
        this.send = this.func_189646_b(new FFDFriendsWidgets.Button(2, this.left + this.panelWidth - 28, this.top + 3, 20, FFDGuiFriends.text("gui.friends.send_request", new Object[0]), "send_request", 15, 15));
        this.enable = this.func_189646_b(new FFDFriendsWidgets.Button(5, this.left + (this.panelWidth - 160) / 2, this.top + (this.bottom - this.top) / 2 + 20, 160, FFDGuiFriends.text("options.friendsList.confirm.turnOn", new Object[0])));
        this.footerLines = this.linkedText("gui.friends.manage_account_footer");
        this.rebuild();
        this.updateScreenState();
        this.client.refresh();
    }

    private List<ITextComponent> linkedText(String key) {
        ITextComponent link = new TextComponentTranslation("ffd.friends.vanilla.gui.friends.empty_state.link", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.GRAY).func_150228_d(Boolean.valueOf(true)).func_150241_a(new ClickEvent(ClickEvent.Action.OPEN_URL, "https://aka.ms/MinecraftJavaXboxPrivacyAndSafety")));
        String value = FFDGuiFriends.text(key, "\u0001");
        int marker = value.indexOf(1);
        ITextComponent message = new TextComponentString(marker < 0 ? value : value.substring(0, marker)).func_150255_a(new Style().func_150238_a(TextFormatting.GRAY));
        if (marker >= 0) {
            message.func_150257_a(link).func_150258_a(value.substring(marker + 1));
        }
        return GuiUtilRenderComponents.func_178908_a((ITextComponent)message, (int)(this.panelWidth - 16), (FontRenderer)this.field_146289_q, (boolean)false, (boolean)true);
    }

    private void rebuild() {
        this.version = this.client.revision();
        this.rows.clear();
        this.rowsHeight = 0;
        this.listTop = this.top + (this.tab == 0 ? 44 : 0);
        this.emptyLines = this.linkedText(this.tab == 0 ? "gui.friends.empty_state" : "gui.friends.pending.empty");
        FFDFriendsService.Data data = this.client.data();
        if (this.tab == 0) {
            ArrayList<FFDFriendsService.Friend> list = new ArrayList<FFDFriendsService.Friend>(data.friends);
            list.sort(Comparator.comparingInt(friend -> this.order(friend.id)));
            for (FFDFriendsService.Friend friend2 : list) {
                this.addRow(friend2, 0);
            }
        } else {
            if (!data.incoming.isEmpty()) {
                this.rowsHeight += 9;
            }
            for (FFDFriendsService.Friend friend3 : data.incoming) {
                this.addRow(friend3, 1);
            }
            if (!data.outgoing.isEmpty()) {
                this.rowsHeight += 9;
            }
            for (FFDFriendsService.Friend friend3 : data.outgoing) {
                this.addRow(friend3, 2);
            }
        }
        this.selected = Math.min(this.selected, Math.max(0, this.rows.size() - 1));
        this.scroll = Math.min(this.scroll, this.maxScroll());
        this.pendingTab.field_146126_j = FFDGuiFriends.text("gui.friends.requests_count", data.incoming.size());
    }

    private void addRow(FFDFriendsService.Friend friend, int kind) {
        this.rows.add(new Row(friend, kind, this.rowsHeight));
        this.rowsHeight += 28;
    }

    private int order(UUID id) {
        String state;
        switch (state = this.client.presence().getOrDefault(id, "OFFLINE")) {
            case "PLAYING_HOSTED_SERVER": {
                return 0;
            }
            case "PLAYING_SERVER": {
                return 1;
            }
            case "PLAYING_REALMS": {
                return 2;
            }
            case "PLAYING_OFFLINE": {
                return 3;
            }
            case "ONLINE": {
                return 4;
            }
        }
        return 5;
    }

    private int contentHeight() {
        if (this.rows.isEmpty()) {
            return (this.tab == 0 ? 56 : 0) + this.emptyLines.size() * 9;
        }
        return this.rowsHeight + (this.tab == 0 ? this.footerLines.size() * 9 : 0);
    }

    private int maxScroll() {
        if (!this.client.ready() || !this.client.data().enabled || this.client.error() != null) {
            return 0;
        }
        return Math.max(0, this.contentHeight() - (this.bottom - this.listTop));
    }

    public void func_73876_c() {
        this.name.func_146178_a();
        if (this.version != this.client.revision()) {
            this.rebuild();
        }
        this.updateScreenState();
    }

    private boolean validName() {
        String value = this.name.func_146179_b();
        if (!value.matches("[A-Za-z0-9_]{1,16}") || value.equalsIgnoreCase(this.field_146297_k.func_110432_I().func_111285_a())) {
            return false;
        }
        for (FFDFriendsService.Friend friend : this.client.data().friends) {
            if (!friend.name.equalsIgnoreCase(value)) continue;
            return false;
        }
        for (FFDFriendsService.Friend friend : this.client.data().incoming) {
            if (!friend.name.equalsIgnoreCase(value)) continue;
            return false;
        }
        for (FFDFriendsService.Friend friend : this.client.data().outgoing) {
            if (!friend.name.equalsIgnoreCase(value)) continue;
            return false;
        }
        return true;
    }

    public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
        if (this.parent != null) {
            this.parent.func_73863_a(-1, -1, partialTicks);
        } else {
            this.func_146276_q_();
        }
        FFDModernMenus.blurOverlay(this);
        FFDFriendsWidgets.panel("background", this.left - 8, this.top - 8, this.panelWidth + 16, this.bottom - this.top + 17, 236, 34, 8);
        this.updateScreenState();
        if (this.tab == 0) {
            this.name.func_146194_f();
            String label = FFDGuiFriends.text("gui.friends.my_profile_name", new Object[0]);
            this.field_146289_q.func_175063_a(label, (float)(this.left + 8), (float)(this.top + 29), 0xA0A0A0);
            this.field_146289_q.func_175063_a(this.field_146289_q.func_78269_a(this.field_146297_k.func_110432_I().func_111285_a(), Math.max(0, this.panelWidth - 16 - this.field_146289_q.func_78256_a(label))), (float)(this.left + 8 + this.field_146289_q.func_78256_a(label)), (float)(this.top + 29), 0xFFFFFF);
            FFDFriendsWidgets.sprite("list_separator_top", this.left, this.listTop - 2, this.panelWidth, 2, 32, 2);
        }
        if (this.client.error() != null) {
            String key = "ffd.friends.error." + this.client.error().name().toLowerCase(Locale.ROOT);
            this.centeredText(I18n.func_135052_a((String)key, (Object[])new Object[0]), this.listTop + (this.bottom - this.listTop - 24) / 2, 0xFF7777);
        } else if (!this.client.ready()) {
            this.func_73732_a(this.field_146289_q, FFDGuiFriends.text(this.tab == 0 ? "gui.friends.loading_friends" : "gui.friends.loading_requests", new Object[0]), this.field_146294_l / 2, this.listTop + (this.bottom - this.listTop) / 2 - 4, 0xA0A0A0);
        } else if (!this.client.data().enabled) {
            this.centeredText(FFDGuiFriends.text("options.friendsList.confirm.message", FFDGuiFriends.text("options.friendsList.confirm.message.link", new Object[0])), this.listTop + 8, 0xA0A0A0);
        } else {
            this.drawList(mouseX, mouseY, partialTicks);
        }
        super.func_73863_a(mouseX, mouseY, partialTicks);
        if (this.client.actionError() != null) {
            String message = I18n.func_135052_a((String)("ffd.friends.error." + this.client.actionError().name().toLowerCase(Locale.ROOT)), (Object[])new Object[0]);
            Gui.func_73734_a((int)this.left, (int)(this.bottom - 12), (int)(this.left + this.panelWidth), (int)this.bottom, (int)-298305480);
            this.field_146289_q.func_175063_a(this.field_146289_q.func_78269_a(message, this.panelWidth - 8), (float)(this.left + 4), (float)(this.bottom - 10), 0xFF7777);
            if (mouseX >= this.left && mouseX < this.left + this.panelWidth && mouseY >= this.bottom - 12 && mouseY < this.bottom) {
                FFDFriendsWidgets.tooltip(this, message, mouseX, mouseY, this.bottom - 12, 12);
            }
        }
        if (this.send.field_146125_m && this.send.func_146115_a()) {
            FFDFriendsWidgets.tooltip(this, FFDGuiFriends.text(this.name.func_146179_b().trim().isEmpty() ? "gui.friends.empty_nickname" : "gui.friends.send_request", new Object[0]), mouseX, mouseY, this.send);
        }
        for (Row row : this.rows) {
            for (GuiButton button : row.buttons) {
                if (!button.field_146125_m || !button.func_146115_a() || mouseY < this.listTop || mouseY >= this.bottom) continue;
                FFDFriendsWidgets.tooltip(this, button.field_146126_j, mouseX, mouseY, button);
            }
        }
        if (this.tab == 0 && mouseX >= this.left + 8 && mouseX < this.left + this.panelWidth - 8 && mouseY >= this.top + 29 && mouseY < this.top + 38) {
            FFDFriendsWidgets.tooltip(this, FFDGuiFriends.text("gui.friends.copy_to_clipboard", new Object[0]), mouseX, mouseY, this.top + 29, 9);
        }
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
    }

    private void centeredText(String message, int y, int color) {
        for (String line : this.field_146289_q.func_78271_c(message, this.panelWidth - 24)) {
            this.func_73732_a(this.field_146289_q, line, this.field_146294_l / 2, y, color);
            y += 9;
        }
    }

    private void updateScreenState() {
        boolean enabled = this.client.ready() && this.client.data().enabled && this.client.error() == null;
        this.name.func_146189_e(this.tab == 0);
        this.name.func_146184_c(enabled && !this.client.busy());
        this.send.field_146125_m = this.tab == 0;
        this.send.field_146124_l = enabled && this.client.canAct() && this.validName();
        this.enable.field_146125_m = this.client.ready() && !this.client.data().enabled && this.client.error() == null;
        this.enable.field_146124_l = this.client.canAct();
        ((FFDFriendsWidgets.Tab)this.friendsTab).selected = this.tab == 0;
        ((FFDFriendsWidgets.Tab)this.pendingTab).selected = this.tab == 1;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void drawList(int mouseX, int mouseY, float partialTicks) {
        this.scissor.clear();
        GL11.glGetInteger((int)3088, (IntBuffer)this.scissor);
        boolean previous = GL11.glIsEnabled((int)3089);
        int scale = new ScaledResolution(this.field_146297_k).func_78325_e();
        int x = this.left * scale;
        int y = this.field_146297_k.field_71440_d - this.bottom * scale;
        int w = this.panelWidth * scale;
        int h = Math.max(0, this.bottom - this.listTop) * scale;
        if (previous) {
            int right = Math.min(x + w, this.scissor.get(0) + this.scissor.get(2));
            int upper = Math.min(y + h, this.scissor.get(1) + this.scissor.get(3));
            x = Math.max(x, this.scissor.get(0));
            y = Math.max(y, this.scissor.get(1));
            w = Math.max(0, right - x);
            h = Math.max(0, upper - y);
        }
        GL11.glEnable((int)3089);
        GL11.glScissor((int)x, (int)y, (int)w, (int)h);
        try {
            if (this.rows.isEmpty()) {
                this.drawEmpty();
            } else {
                int lastKind = -1;
                for (int i = 0; i < this.rows.size(); ++i) {
                    Row row = this.rows.get(i);
                    int rowY = this.listTop + row.offset - this.scroll;
                    if (this.tab == 1 && row.kind != lastKind) {
                        this.func_73732_a(this.field_146289_q, TextFormatting.BOLD.toString() + TextFormatting.UNDERLINE + FFDGuiFriends.text(row.kind == 1 ? "gui.friends.pending.received" : "gui.friends.pending.sent", new Object[0]), this.field_146294_l / 2, rowY - 9, 0xFFFFFF);
                    }
                    lastKind = row.kind;
                    boolean visible = rowY + 28 > this.listTop && rowY < this.bottom;
                    for (GuiButton button : row.buttons) {
                        button.field_146125_m = visible;
                    }
                    if (!visible) continue;
                    if (this.focus == 3 && this.selected == i) {
                        Gui.func_73734_a((int)(this.left + 4), (int)rowY, (int)(this.left + this.panelWidth - 4), (int)(rowY + 28), (int)0x44444444);
                    }
                    this.avatar(row.friend, this.left + 8, rowY + 2);
                    int nameWidth = this.panelWidth - (row.kind == 1 ? 90 : 66);
                    this.field_146289_q.func_175063_a(this.field_146289_q.func_78269_a(row.friend.name, nameWidth), (float)(this.left + 36), (float)(rowY + (row.kind == 0 ? 5 : 10)), 0xFFFFFF);
                    if (row.kind == 0) {
                        String state = "gui.friends.presence.status." + this.client.presence().getOrDefault(row.friend.id, "OFFLINE").toLowerCase(Locale.ROOT);
                        this.field_146289_q.func_175063_a(this.field_146289_q.func_78269_a(FFDGuiFriends.text(state, new Object[0]), nameWidth), (float)(this.left + 36), (float)(rowY + 16), this.order(row.friend.id) < 5 ? 65280 : 0xA0A0A0);
                    }
                    for (GuiButton button : row.buttons) {
                        button.field_146129_i = rowY + 4;
                        button.field_146124_l = this.client.canAct();
                        button.func_191745_a(this.field_146297_k, mouseX, mouseY, partialTicks);
                    }
                }
                if (this.tab == 0) {
                    this.drawLinkedLines(this.footerLines, this.listTop + this.rowsHeight - this.scroll);
                }
            }
        }
        finally {
            GL11.glScissor((int)this.scissor.get(0), (int)this.scissor.get(1), (int)this.scissor.get(2), (int)this.scissor.get(3));
            if (!previous) {
                GL11.glDisable((int)3089);
            }
        }
        if (this.maxScroll() > 0) {
            int thumb = this.thumbHeight();
            int sy = this.listTop + (this.bottom - this.listTop - thumb) * this.scroll / this.maxScroll();
            FFDFriendsWidgets.panel("scrollbar_background", this.left + this.panelWidth - 6, this.listTop, 6, this.bottom - this.listTop, 6, 32, 1);
            FFDFriendsWidgets.panel("scrollbar", this.left + this.panelWidth - 6, sy, 6, thumb, 6, 32, 1);
        }
    }

    private void drawEmpty() {
        int content = this.contentHeight();
        int y = this.listTop + Math.max(0, (this.bottom - this.listTop - content) / 2) - this.scroll;
        if (this.tab == 0) {
            FFDFriendsWidgets.sprite("illustrations_00", this.left + (this.panelWidth - 128) / 2, y, 128, 48, 128, 48);
            y += 56;
        }
        this.drawLinkedLines(this.emptyLines, y);
    }

    private void drawLinkedLines(List<ITextComponent> lines, int y) {
        for (ITextComponent line : lines) {
            String value = line.func_150254_d();
            this.field_146289_q.func_175063_a(value, (float)(this.left + (this.panelWidth - this.field_146289_q.func_78256_a(value)) / 2), (float)y, 0xA0A0A0);
            y += 9;
        }
    }

    private ITextComponent linkedAt(int x, int y) {
        int firstY;
        List<ITextComponent> lines;
        if (y < this.listTop || y >= this.bottom) {
            return null;
        }
        if (this.rows.isEmpty()) {
            lines = this.emptyLines;
            firstY = this.listTop + Math.max(0, (this.bottom - this.listTop - this.contentHeight()) / 2) + (this.tab == 0 ? 56 : 0) - this.scroll;
        } else {
            if (this.tab != 0) {
                return null;
            }
            lines = this.footerLines;
            firstY = this.listTop + this.rowsHeight - this.scroll;
        }
        int row = (y - firstY) / 9;
        if (y < firstY || row >= lines.size()) {
            return null;
        }
        ITextComponent line = lines.get(row);
        int start = this.left + (this.panelWidth - this.field_146289_q.func_78256_a(line.func_150254_d())) / 2;
        for (ITextComponent part : line) {
            int end = start + this.field_146289_q.func_78256_a(part.func_150256_b().func_150218_j() + part.func_150261_e());
            if (x >= start && x < end && part.func_150256_b().func_150235_h() != null) {
                return part;
            }
            start = end;
        }
        return null;
    }

    private void avatar(FFDFriendsService.Friend friend, int x, int y) {
        this.field_146297_k.func_110434_K().func_110577_a(FFDFriendsSkins.skin(friend));
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GlStateManager.func_179147_l();
        Gui.func_152125_a((int)x, (int)y, (float)8.0f, (float)8.0f, (int)8, (int)8, (int)24, (int)24, (float)64.0f, (float)64.0f);
        Gui.func_152125_a((int)x, (int)y, (float)40.0f, (float)8.0f, (int)8, (int)8, (int)24, (int)24, (float)64.0f, (float)64.0f);
    }

    private void selectTab(int value) {
        this.tab = value;
        this.selected = 0;
        this.scroll = 0;
        this.name.func_146195_b(false);
        this.rebuild();
        this.updateScreenState();
    }

    protected void func_146284_a(GuiButton button) {
        if (!button.field_146124_l || !button.field_146125_m) {
            return;
        }
        if (button.field_146127_k == 0 || button.field_146127_k == 1) {
            this.focus = 2;
            this.selectTab(button.field_146127_k);
        } else if (button.field_146127_k == 2 && this.validName()) {
            String submitted = this.name.func_146179_b();
            this.client.change(null, submitted, true, success -> {
                if (this.name.func_146179_b().equals(submitted)) {
                    this.name.func_146180_a("");
                }
            });
        } else if (button.field_146127_k == 5) {
            FFDGuiFriendsSettings.confirmEnabled(this);
        }
    }

    protected void func_73864_a(int x, int y, int button) throws IOException {
        ITextComponent link;
        if (x < this.left - 8 || x > this.left + this.panelWidth + 8 || y < this.top - 27 || y > this.bottom + 16) {
            this.field_146297_k.func_147108_a(this.parent);
            return;
        }
        super.func_73864_a(x, y, button);
        if (this.field_146297_k.field_71462_r != this || button != 0) {
            return;
        }
        if (this.name.func_146176_q()) {
            this.name.func_146192_a(x, y, button);
        }
        if (this.name.func_146206_l()) {
            this.focus = 0;
        }
        if (!this.client.ready() || !this.client.data().enabled || this.client.error() != null) {
            return;
        }
        if (x >= this.left + this.panelWidth - 6 && x < this.left + this.panelWidth && y >= this.listTop && y < this.bottom && this.maxScroll() > 0) {
            this.dragging = true;
            this.drag(y);
            return;
        }
        if (this.tab == 0 && y >= this.top + 29 && y < this.top + 38 && x >= this.left + 8 && x < this.left + this.panelWidth - 8) {
            FFDGuiFriends.func_146275_d((String)this.field_146297_k.func_110432_I().func_111285_a());
        }
        if ((link = this.linkedAt(x, y)) != null && this.func_175276_a(link)) {
            return;
        }
        if (y < this.listTop || y >= this.bottom) {
            return;
        }
        for (Row row : this.rows) {
            for (int j = 0; j < row.buttons.size(); ++j) {
                if (!row.buttons.get(j).func_146116_c(this.field_146297_k, x, y)) continue;
                row.buttons.get(j).func_146113_a(this.field_146297_k.func_147118_V());
                this.perform(row, j == 0 && row.kind == 1);
                return;
            }
        }
    }

    private void perform(Row row, boolean accept) {
        if (!this.client.canAct()) {
            return;
        }
        UUID selectedAccount = this.client.account();
        if (row.kind == 0) {
            this.field_146297_k.func_147108_a((GuiScreen)new GuiYesNo((yes, id) -> {
                this.field_146297_k.func_147108_a((GuiScreen)this);
                if (yes && selectedAccount != null && selectedAccount.equals(this.client.account())) {
                    this.client.change(row.friend.id, null, false, null);
                }
            }, FFDGuiFriends.text("gui.friends.confirm_title", new Object[0]), FFDGuiFriends.text("gui.friends.confirm_unfriend", new Object[0]), 0));
        } else {
            this.client.change(row.friend.id, null, accept, null);
        }
    }

    public void func_146274_d() throws IOException {
        super.func_146274_d();
        int delta = Mouse.getEventDWheel();
        int x = Mouse.getEventX() * this.field_146294_l / this.field_146297_k.field_71443_c;
        int y = this.field_146295_m - Mouse.getEventY() * this.field_146295_m / this.field_146297_k.field_71440_d - 1;
        if (delta != 0 && x >= this.left && x < this.left + this.panelWidth && y >= this.listTop && y < this.bottom) {
            this.scroll = Math.max(0, Math.min(this.maxScroll(), this.scroll - Integer.signum(delta) * 10));
        }
    }

    private int thumbHeight() {
        int available = this.bottom - this.listTop;
        return Math.max(1, Math.min(available - 8, Math.max(32, available * available / Math.max(1, this.contentHeight()))));
    }

    private void drag(int y) {
        int thumb = this.thumbHeight();
        this.scroll = Math.max(0, Math.min(this.maxScroll(), (y - this.listTop - thumb / 2) * this.maxScroll() / Math.max(1, this.bottom - this.listTop - thumb)));
    }

    protected void func_146273_a(int x, int y, int button, long elapsed) {
        if (this.dragging && button == 0) {
            this.drag(y);
        }
    }

    protected void func_146286_b(int x, int y, int button) {
        this.dragging = false;
        super.func_146286_b(x, y, button);
    }

    protected void func_73869_a(char c, int key) throws IOException {
        if (key == 1) {
            this.field_146297_k.func_147108_a(this.parent);
            return;
        }
        if (key == 15) {
            this.focus = this.focus + (FFDGuiFriends.func_146272_n() ? 3 : 1) & 3;
            if (this.tab == 1 && this.focus < 2) {
                this.focus = FFDGuiFriends.func_146272_n() ? 3 : 2;
            }
            this.name.func_146195_b(this.focus == 0 && this.tab == 0);
            return;
        }
        if (this.name.func_146206_l() && this.name.func_146176_q()) {
            if (key == 28 || key == 156) {
                this.func_146284_a(this.send);
            } else {
                this.name.func_146201_a(c, key);
            }
            return;
        }
        if (key == 19) {
            this.client.refresh();
            return;
        }
        if (this.focus == 2 && (key == 203 || key == 205)) {
            this.selectTab(1 - this.tab);
            return;
        }
        if (this.focus == 3 && (key == 200 || key == 208)) {
            this.selected = Math.max(0, Math.min(this.rows.size() - 1, this.selected + (key == 200 ? -1 : 1)));
            if (!this.rows.isEmpty()) {
                int offset = this.rows.get((int)this.selected).offset;
                this.scroll = Math.max(0, Math.min(this.maxScroll(), Math.max(offset - (this.bottom - this.listTop) + 28, Math.min(this.scroll, offset))));
            }
        } else if (key == 28 || key == 156) {
            if (this.focus == 3 && !this.rows.isEmpty() && this.client.ready() && this.client.data().enabled && this.client.error() == null) {
                this.perform(this.rows.get(this.selected), this.rows.get((int)this.selected).kind == 1);
            } else if (this.focus == 1) {
                this.func_146284_a(this.send);
            }
        } else if (this.focus == 3 && key == 211 && !this.rows.isEmpty() && this.client.error() == null) {
            this.perform(this.rows.get(this.selected), false);
        }
    }

    public void func_146281_b() {
        Keyboard.enableRepeatEvents((boolean)false);
    }

    public boolean func_73868_f() {
        return false;
    }

    private static final class NameField
    extends GuiTextField {
        NameField(int x, int y, int width) {
            super(0, FFDFriendsWidgets.font(), x, y, width, 20);
            this.func_146185_a(false);
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void func_146194_f() {
            if (!this.func_146176_q()) {
                return;
            }
            Gui.func_73734_a((int)this.field_146209_f, (int)this.field_146210_g, (int)(this.field_146209_f + this.field_146218_h), (int)(this.field_146210_g + this.field_146219_i), (int)(this.func_146206_l() ? -1 : -6250336));
            Gui.func_73734_a((int)(this.field_146209_f + 1), (int)(this.field_146210_g + 1), (int)(this.field_146209_f + this.field_146218_h - 1), (int)(this.field_146210_g + this.field_146219_i - 1), (int)-16777216);
            int oldX = this.field_146209_f;
            int oldY = this.field_146210_g;
            int oldWidth = this.field_146218_h;
            int oldHeight = this.field_146219_i;
            this.field_146209_f += 4;
            this.field_146210_g += 6;
            this.field_146218_h -= 8;
            this.field_146219_i = 8;
            try {
                if (this.func_146179_b().isEmpty()) {
                    FFDFriendsWidgets.font().func_175063_a(FFDFriendsWidgets.font().func_78269_a(FFDGuiFriends.text("gui.friends.enter_nickname", new Object[0]), this.field_146218_h), (float)this.field_146209_f, (float)this.field_146210_g, 0x707070);
                }
                super.func_146194_f();
            }
            finally {
                this.field_146209_f = oldX;
                this.field_146210_g = oldY;
                this.field_146218_h = oldWidth;
                this.field_146219_i = oldHeight;
            }
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public boolean func_146192_a(int mouseX, int mouseY, int button) {
            if (button == 0 && mouseX >= this.field_146209_f && mouseX < this.field_146209_f + this.field_146218_h && mouseY >= this.field_146210_g && mouseY < this.field_146210_g + this.field_146219_i) {
                int oldX = this.field_146209_f;
                int oldWidth = this.field_146218_h;
                this.field_146209_f += 4;
                this.field_146218_h -= 8;
                try {
                    boolean bl = super.func_146192_a(Math.max(this.field_146209_f, Math.min(mouseX, this.field_146209_f + this.field_146218_h - 1)), mouseY, button);
                    return bl;
                }
                finally {
                    this.field_146209_f = oldX;
                    this.field_146218_h = oldWidth;
                }
            }
            return super.func_146192_a(mouseX, mouseY, button);
        }
    }

    private final class Row {
        final FFDFriendsService.Friend friend;
        final int kind;
        final int offset;
        final List<GuiButton> buttons = new ArrayList<GuiButton>();

        Row(FFDFriendsService.Friend friend, int kind, int offset) {
            this.friend = friend;
            this.kind = kind;
            this.offset = offset;
            int right = FFDGuiFriends.this.left + FFDGuiFriends.this.panelWidth - 8;
            if (kind == 1) {
                this.buttons.add(new FFDFriendsWidgets.Button(0, right - 44, 0, 20, FFDGuiFriends.text("gui.friends.accept", new Object[0]), "accept", 18, 18));
            }
            this.buttons.add(new FFDFriendsWidgets.Button(1, right - 20, 0, 20, FFDGuiFriends.text(kind == 0 ? "gui.friends.unfriend" : (kind == 1 ? "gui.friends.decline" : "gui.friends.cancel_request"), new Object[0]), kind == 0 ? "remove" : (kind == 1 ? "reject" : "cancel"), kind == 0 ? 13 : (kind == 1 ? 18 : 12), kind == 0 ? 11 : (kind == 1 ? 18 : 12)));
            for (GuiButton button : this.buttons) {
                button.field_146125_m = false;
            }
        }
    }
}

