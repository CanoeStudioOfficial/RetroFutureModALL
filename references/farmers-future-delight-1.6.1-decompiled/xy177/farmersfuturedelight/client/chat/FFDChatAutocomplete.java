/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.gui.GuiTextField
 *  net.minecraft.network.Packet
 *  net.minecraft.network.play.client.CPacketTabComplete
 *  net.minecraft.util.text.TextFormatting
 *  net.minecraftforge.client.ClientCommandHandler
 *  org.lwjgl.input.Keyboard
 */
package xy177.farmersfuturedelight.client.chat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.CPacketTabComplete;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.client.ClientCommandHandler;
import org.lwjgl.input.Keyboard;

public final class FFDChatAutocomplete {
    private static final Pattern WHITESPACE = Pattern.compile("\\s+");
    private static final int MAX_VISIBLE = 10;
    private static final int ROW_HEIGHT = 12;
    private final Minecraft minecraft;
    private final GuiTextField textField;
    private final List<String> completions = new ArrayList<String>();
    private int selected;
    private int offset;
    private boolean tabActive;
    private Request pendingRequest;
    private Request queuedRequest;
    private Request tabRequest;
    private int tabOffset;
    private ClickBox clickBox = new ClickBox(0, 0, 0, 0);

    public FFDChatAutocomplete(GuiTextField textField) {
        this.minecraft = Minecraft.func_71410_x();
        this.textField = textField;
    }

    public boolean onKeyPress(int keyCode) {
        if (keyCode == 15) {
            return this.complete(Keyboard.isKeyDown((int)42) || Keyboard.isKeyDown((int)54));
        }
        if (this.completions.isEmpty() || !this.tabActive) {
            return false;
        }
        if (keyCode == 200) {
            this.select(this.selected == 0 ? this.completions.size() - 1 : this.selected - 1);
            return true;
        }
        if (keyCode == 208) {
            this.select((this.selected + 1) % this.completions.size());
            return true;
        }
        return false;
    }

    private boolean complete(boolean reverse) {
        if (this.completions.isEmpty()) {
            Request request;
            Request request2 = request = this.queuedRequest != null ? this.queuedRequest : this.pendingRequest;
            if (request == null || !request.matches(this.textField)) {
                return false;
            }
            if (this.tabRequest != request) {
                this.tabRequest = request;
                this.tabOffset = reverse ? -1 : 0;
            } else {
                this.tabOffset += reverse ? -1 : 1;
            }
            return true;
        }
        this.select(Math.floorMod(this.selected + (reverse ? -1 : (this.tabActive ? 1 : 0)), this.completions.size()));
        this.tabActive = true;
        return true;
    }

    public boolean onClick(int mouseX, int mouseY) {
        if (!this.clickBox.contains(mouseX, mouseY)) {
            return false;
        }
        int index = this.offset + (mouseY - this.clickBox.y) / 12;
        if (index >= 0 && index < this.completions.size()) {
            this.select(index);
            this.tabActive = true;
        }
        return true;
    }

    public boolean onScroll(int mouseX, int mouseY, int scroll) {
        if (!this.clickBox.contains(mouseX, mouseY)) {
            return false;
        }
        this.offset = Math.max(0, Math.min(this.offset + scroll, Math.max(0, this.completions.size() - 10)));
        return true;
    }

    public void render(int mouseX, int mouseY, FontRenderer font) {
        String selectedCompletion;
        int hovered;
        if (this.completions.isEmpty()) {
            this.clickBox = new ClickBox(0, 0, 0, 0);
            return;
        }
        int availableRows = Math.max(1, (this.textField.field_146210_g - 4) / 12);
        int visible = Math.min(Math.min(10, availableRows), this.completions.size() - this.offset);
        if (visible <= 0) {
            return;
        }
        String text = this.textField.func_146179_b();
        int cursor = this.textField.func_146198_h();
        int start = FFDChatAutocomplete.replacementStart(text, cursor);
        int textOrigin = this.textField.field_146209_f + (this.textField.func_146181_i() ? 4 : 0);
        int x = textOrigin + Math.min(font.func_78256_a(text.substring(0, start)), Math.max(0, this.textField.func_146200_o() - 2));
        int width = 0;
        for (int index = this.offset; index < this.offset + visible; ++index) {
            width = Math.max(width, font.func_78256_a(this.completions.get(index)));
        }
        int screenWidth = this.minecraft.field_71462_r == null ? this.textField.field_146209_f + this.textField.func_146200_o() : this.minecraft.field_71462_r.field_146294_l;
        int left = Math.max(2, Math.min(x, screenWidth - width - 8));
        int top = Math.max(2, this.textField.field_146210_g - visible * 12 - 3);
        int right = Math.min(screenWidth - 2, left + width + 6);
        int bottom = top + visible * 12;
        int n = hovered = mouseX >= left && mouseX < right && mouseY >= top && mouseY < bottom ? this.offset + (mouseY - top) / 12 : -1;
        if (hovered >= 0 && hovered < this.completions.size()) {
            this.selected = hovered;
        }
        String query = this.currentQuery();
        String string = selectedCompletion = this.selected >= 0 && this.selected < this.completions.size() ? this.completions.get(this.selected) : "";
        if (selectedCompletion.regionMatches(true, 0, query, 0, query.length()) && selectedCompletion.length() > query.length()) {
            int previewX = textOrigin + font.func_78256_a(text.substring(0, cursor));
            font.func_78276_b(selectedCompletion.substring(query.length()), previewX, this.textField.field_146210_g, -8355712);
        }
        Gui.func_73734_a((int)left, (int)top, (int)right, (int)bottom, (int)-805306368);
        for (int row = 0; row < visible; ++row) {
            int index;
            font.func_78276_b(this.completions.get(index), left + 3, top + row * 12 + 2, (index = this.offset + row) == this.selected ? -256 : -1);
        }
        this.clickBox = new ClickBox(left, top, right - left, bottom - top);
    }

    public void requestUpdate() {
        if (this.minecraft.field_71439_g == null || this.minecraft.field_71439_g.field_71174_a == null) {
            this.pendingRequest = null;
            this.clear();
            return;
        }
        String text = this.textField.func_146179_b();
        int cursor = this.textField.func_146198_h();
        if (cursor <= 0 || text.isEmpty()) {
            this.clear();
            return;
        }
        String prefix = text.substring(0, cursor);
        ClientCommandHandler.instance.autoComplete(prefix);
        String[] local = ClientCommandHandler.instance.latestAutoComplete;
        Request request = new Request(text, cursor, prefix, local == null ? new String[]{} : (String[])local.clone());
        this.completions.clear();
        this.selected = 0;
        this.offset = 0;
        this.tabActive = false;
        this.tabRequest = null;
        this.tabOffset = 0;
        if (this.pendingRequest == null) {
            this.sendRequest(request);
        } else {
            this.queuedRequest = request;
        }
    }

    public void setCompletions(String[] serverCompletions) {
        Request request = this.pendingRequest;
        this.pendingRequest = null;
        if (request == null) {
            return;
        }
        if (this.queuedRequest == null && request.matches(this.textField)) {
            String currentWord = FFDChatAutocomplete.currentWord(request.prefix);
            boolean commandRoot = currentWord.startsWith("/");
            LinkedHashSet<String> merged = new LinkedHashSet<String>();
            this.addMatches(merged, request.local, currentWord, commandRoot);
            this.addMatches(merged, serverCompletions, currentWord, commandRoot);
            this.completions.clear();
            this.completions.addAll(merged);
            Collections.sort(this.completions, new Comparator<String>(){

                @Override
                public int compare(String left, String right) {
                    int result = left.compareToIgnoreCase(right);
                    return result != 0 ? result : left.compareTo(right);
                }
            });
            this.selected = 0;
            this.offset = 0;
            this.tabActive = false;
            if (this.tabRequest == request && !this.completions.isEmpty()) {
                this.select(Math.floorMod(this.tabOffset, this.completions.size()));
                this.tabActive = true;
            }
        }
        if (this.tabRequest == request) {
            this.tabRequest = null;
        }
        this.sendQueuedRequest();
    }

    public void clear() {
        if (this.pendingRequest != null) {
            this.pendingRequest.cancelled = true;
        }
        this.queuedRequest = null;
        this.tabRequest = null;
        this.tabOffset = 0;
        this.completions.clear();
        this.selected = 0;
        this.offset = 0;
        this.tabActive = false;
        this.clickBox = new ClickBox(0, 0, 0, 0);
    }

    private void addMatches(Set<String> output, String[] values, String currentWord, boolean commandRoot) {
        if (values == null) {
            return;
        }
        String query = commandRoot ? currentWord.substring(1) : currentWord;
        for (String value : values) {
            if (value == null || value.isEmpty()) continue;
            value = TextFormatting.func_110646_a((String)value);
            if (commandRoot && value.startsWith("/")) {
                value = value.substring(1);
            }
            if (!value.regionMatches(true, 0, query, 0, query.length())) continue;
            output.add(value);
        }
    }

    private void select(int index) {
        if (index < 0 || index >= this.completions.size()) {
            return;
        }
        this.selected = index;
        if (this.selected < this.offset) {
            this.offset = this.selected;
        } else if (this.selected >= this.offset + 10) {
            this.offset = this.selected - 10 + 1;
        }
        String text = this.textField.func_146179_b();
        int cursor = this.textField.func_146198_h();
        int start = FFDChatAutocomplete.replacementStart(text, cursor);
        StringBuilder updated = new StringBuilder(text);
        updated.replace(start, cursor, this.completions.get(this.selected));
        this.textField.func_146180_a(updated.toString());
        this.textField.func_146190_e(start + this.completions.get(this.selected).length());
    }

    private void sendRequest(Request request) {
        this.pendingRequest = request;
        this.minecraft.field_71439_g.field_71174_a.func_147297_a((Packet)new CPacketTabComplete(request.prefix, null, false));
    }

    private void sendQueuedRequest() {
        if (this.queuedRequest != null && this.minecraft.field_71439_g != null && this.minecraft.field_71439_g.field_71174_a != null) {
            Request next = this.queuedRequest;
            this.queuedRequest = null;
            this.sendRequest(next);
        }
    }

    private String currentPrefix() {
        String text = this.textField.func_146179_b();
        return text.substring(0, Math.min(this.textField.func_146198_h(), text.length()));
    }

    private static String currentWord(String prefix) {
        return prefix.substring(FFDChatAutocomplete.wordStart(prefix, prefix.length()));
    }

    private String currentQuery() {
        String word = FFDChatAutocomplete.currentWord(this.currentPrefix());
        return word.startsWith("/") ? word.substring(1) : word;
    }

    private static int replacementStart(String text, int cursor) {
        int start = FFDChatAutocomplete.wordStart(text, cursor);
        return start == 0 && text.startsWith("/") ? 1 : start;
    }

    private static int wordStart(String text, int cursor) {
        int end = Math.min(Math.max(cursor, 0), text.length());
        Matcher matcher = WHITESPACE.matcher(text.substring(0, end));
        int start = 0;
        while (matcher.find()) {
            start = matcher.end();
        }
        return start;
    }

    private static final class ClickBox {
        private final int x;
        private final int y;
        private final int width;
        private final int height;

        private ClickBox(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }

        private boolean contains(int mouseX, int mouseY) {
            return mouseX >= this.x && mouseX < this.x + this.width && mouseY >= this.y && mouseY < this.y + this.height;
        }
    }

    private static final class Request {
        private final String text;
        private final int cursor;
        private final String prefix;
        private final String[] local;
        private boolean cancelled;

        private Request(String text, int cursor, String prefix, String[] local) {
            this.text = text;
            this.cursor = cursor;
            this.prefix = prefix;
            this.local = local;
        }

        private boolean matches(GuiTextField field) {
            return !this.cancelled && this.cursor == field.func_146198_h() && this.text.equals(field.func_146179_b()) && this.prefix.equals(this.text.substring(0, this.cursor));
        }
    }
}

