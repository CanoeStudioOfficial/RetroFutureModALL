/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.audio.ISound
 *  net.minecraft.client.audio.PositionedSoundRecord
 *  net.minecraft.client.audio.SoundHandler
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.GuiScreenBook
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.nbt.NBTTagString
 *  net.minecraft.util.ChatAllowedCharacters
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.MathHelper
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 */
package xy177.farmersfuturedelight.client;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiScreenBook;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import xy177.farmersfuturedelight.client.GuiLecternBook;
import xy177.farmersfuturedelight.client.GuiModernButton;
import xy177.farmersfuturedelight.client.GuiModernTextSelection;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class GuiWritableBookEditor
extends GuiScreenBook {
    private static final int MAX_PAGE_LENGTH = 1024;
    private static final int TEXT_X = 35;
    private static final int TEXT_Y = 30;
    private static final int TEXT_WIDTH = 114;
    private static final int TEXT_HEIGHT = 126;
    private static final int CURSOR_BLINK_TICKS = 6;
    private final NBTTagList pages = (NBTTagList)ObfuscationReflectionHelper.getPrivateValue(GuiScreenBook.class, (Object)((Object)this), (String)"field_146483_y");
    private int cursor;
    private int selectionAnchor = 0;
    private int activePage = -1;
    private int updateCount;
    private int scrollLine;
    private boolean draggingSelection;

    public static void playPageTurn(SoundHandler handler) {
        if (Minecraft.func_71410_x().field_71462_r instanceof GuiLecternBook) {
            return;
        }
        handler.func_147682_a((ISound)PositionedSoundRecord.func_184371_a((SoundEvent)FFDSounds.BOOK_PAGE_TURN, (float)1.0f));
    }

    public GuiWritableBookEditor(EntityPlayer player, ItemStack book) {
        super(player, book, true);
    }

    public void func_73866_w_() {
        super.func_73866_w_();
        for (int index = 0; index < this.field_146292_n.size(); ++index) {
            GuiButton button = (GuiButton)this.field_146292_n.get(index);
            if (button.field_146127_k != 1 && button.field_146127_k != 2) continue;
            button.field_146128_h = (this.field_146294_l - 192) / 2 + (button.field_146127_k == 1 ? 116 : 43);
            button.field_146129_i = 159;
        }
        this.updateCursorPage();
    }

    public void func_73876_c() {
        super.func_73876_c();
        ++this.updateCount;
        this.updateCursorPage();
    }

    protected void func_146284_a(GuiButton button) throws IOException {
        super.func_146284_a(button);
        this.updateCursorPage();
    }

    protected void func_73869_a(char typedChar, int keyCode) throws IOException {
        if (this.isSigning()) {
            super.func_73869_a(typedChar, keyCode);
            return;
        }
        if (keyCode == 1) {
            super.func_73869_a(typedChar, keyCode);
            return;
        }
        this.updateCursorPage();
        String page = this.currentPage();
        boolean shift = GuiScreen.func_146272_n();
        if (GuiScreen.func_146271_m()) {
            if (keyCode == 30) {
                this.selectionAnchor = 0;
                this.cursor = page.length();
                return;
            }
            if (keyCode == 46 || keyCode == 45) {
                GuiScreen.func_146275_d((String)this.selectedText(page));
                if (keyCode == 45) {
                    this.replaceSelection(page, "");
                }
                return;
            }
            if (keyCode == 47) {
                this.insertText(page, GuiScreen.func_146277_j());
                return;
            }
        }
        if (keyCode == 203) {
            this.moveCursor(this.cursor - (GuiScreen.func_146271_m() ? this.previousWordLength(page) : 1), shift);
        } else if (keyCode == 205) {
            this.moveCursor(this.cursor + (GuiScreen.func_146271_m() ? this.nextWordLength(page) : 1), shift);
        } else if (keyCode == 200 || keyCode == 208) {
            this.moveCursorVertically(page, keyCode == 200 ? -1 : 1, shift);
        } else if (keyCode == 199) {
            this.moveCursor(this.lineStart(page, this.cursor), shift);
        } else if (keyCode == 207) {
            this.moveCursor(this.lineEnd(page, this.cursor), shift);
        } else if (keyCode == 14) {
            if (this.hasSelection()) {
                this.replaceSelection(page, "");
            } else if (this.cursor > 0) {
                this.selectionAnchor = this.cursor - 1;
                this.replaceSelection(page, "");
            }
        } else if (keyCode == 211) {
            if (this.hasSelection()) {
                this.replaceSelection(page, "");
            } else if (this.cursor < page.length()) {
                this.selectionAnchor = this.cursor + 1;
                this.replaceSelection(page, "");
            }
        } else if (keyCode == 28 || keyCode == 156) {
            this.insertText(page, "\n");
        } else if (ChatAllowedCharacters.func_71566_a((char)typedChar)) {
            this.insertText(page, Character.toString(typedChar));
        }
    }

    protected void func_73864_a(int mouseX, int mouseY, int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        this.updateCursorPage();
        if (mouseButton == 0 && this.isTextPosition(mouseX, mouseY)) {
            this.selectionAnchor = this.cursor = this.cursorAtPosition(this.currentPage(), mouseX, mouseY);
            this.draggingSelection = true;
        }
    }

    protected void func_146273_a(int mouseX, int mouseY, int clickedMouseButton, long timeSinceLastClick) {
        super.func_146273_a(mouseX, mouseY, clickedMouseButton, timeSinceLastClick);
        if (this.draggingSelection) {
            this.cursor = this.cursorAtPosition(this.currentPage(), mouseX, mouseY);
        }
    }

    protected void func_146286_b(int mouseX, int mouseY, int state) {
        super.func_146286_b(mouseX, mouseY, state);
        this.draggingSelection = false;
    }

    public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
        LineSpan line;
        if (this.isSigning()) {
            super.func_73863_a(mouseX, mouseY, partialTicks);
            return;
        }
        this.updateCursorPage();
        String page = this.currentPage();
        List<LineSpan> lines = this.wrappedLines(page);
        int visibleLineCount = Math.max(1, 126 / this.field_146289_q.field_78288_b);
        int firstVisibleLine = Math.min(this.scrollLine, Math.max(0, lines.size() - visibleLineCount));
        int lastVisibleLine = Math.min(lines.size(), firstVisibleLine + visibleLineCount);
        this.func_146276_q_();
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(new ResourceLocation("farmers_future_delight", "textures/gui/container/writable_book.png"));
        this.func_73729_b((this.field_146294_l - 192) / 2, 2, 0, 0, 192, 192);
        String indicator = I18n.func_135052_a((String)"book.pageIndicator", (Object[])new Object[]{this.activePage + 1, this.pages.func_74745_c()});
        this.field_146289_q.func_78276_b(indicator, (this.field_146294_l - 192) / 2 + 148 - this.field_146289_q.func_78256_a(indicator), 18, 0);
        int left = (this.field_146294_l - 192) / 2 + 35;
        int top = 32;
        for (int lineIndex = firstVisibleLine; lineIndex < lastVisibleLine; ++lineIndex) {
            LineSpan line2 = lines.get(lineIndex);
            this.field_146289_q.func_78276_b(page.substring(line2.start, line2.end), left, top + (lineIndex - firstVisibleLine) * this.field_146289_q.field_78288_b, 0);
        }
        if (this.hasSelection()) {
            int selectionStart = Math.min(this.cursor, this.selectionAnchor);
            int selectionEnd = Math.max(this.cursor, this.selectionAnchor);
            for (int lineIndex = firstVisibleLine; lineIndex < lastVisibleLine; ++lineIndex) {
                int end;
                LineSpan line3 = lines.get(lineIndex);
                int start = Math.max(selectionStart, line3.start);
                if (start >= (end = Math.min(selectionEnd, line3.end))) continue;
                int x1 = left + this.field_146289_q.func_78256_a(page.substring(line3.start, start));
                int x2 = left + this.field_146289_q.func_78256_a(page.substring(line3.start, end));
                GuiModernTextSelection.draw(x1, top + (lineIndex - firstVisibleLine) * this.field_146289_q.field_78288_b, x2, top + (lineIndex - firstVisibleLine + 1) * this.field_146289_q.field_78288_b);
            }
        }
        if (this.updateCount / 6 % 2 == 0 && (line = this.lineForCursor(lines, this.cursor)) != null && lines.indexOf(line) >= firstVisibleLine && lines.indexOf(line) < lastVisibleLine) {
            int x = left + this.field_146289_q.func_78256_a(page.substring(line.start, this.cursor));
            int y = top + (lines.indexOf(line) - firstVisibleLine) * this.field_146289_q.field_78288_b;
            GuiWritableBookEditor.func_73734_a((int)x, (int)y, (int)(x + 1), (int)(y + this.field_146289_q.field_78288_b), (int)-14671840);
        }
        for (GuiButton button : this.field_146292_n) {
            if (!button.field_146125_m) continue;
            if (button.field_146127_k == 1 || button.field_146127_k == 2) {
                boolean hovered = mouseX >= button.field_146128_h && mouseY >= button.field_146129_i && mouseX < button.field_146128_h + button.field_146120_f && mouseY < button.field_146129_i + button.field_146121_g;
                this.field_146297_k.func_110434_K().func_110577_a(new ResourceLocation("farmers_future_delight", "textures/gui/sprites/widget/page_" + (button.field_146127_k == 1 ? "forward" : "backward") + (hovered ? "_highlighted" : "") + ".png"));
                GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                GuiWritableBookEditor.func_146110_a((int)button.field_146128_h, (int)button.field_146129_i, (float)0.0f, (float)0.0f, (int)23, (int)13, (float)23.0f, (float)13.0f);
                continue;
            }
            GuiModernButton modern = new GuiModernButton(button.field_146127_k, button.field_146128_h, button.field_146129_i, button.field_146120_f, button.field_146126_j);
            modern.field_146124_l = button.field_146124_l;
            modern.func_191745_a(this.field_146297_k, mouseX, mouseY, partialTicks);
        }
    }

    private void updateCursorPage() {
        int page = (Integer)ObfuscationReflectionHelper.getPrivateValue(GuiScreenBook.class, (Object)((Object)this), (String)"field_146484_x");
        if (page != this.activePage) {
            this.activePage = page;
            this.selectionAnchor = this.cursor = this.currentPage().length();
            this.scrollLine = 0;
            this.draggingSelection = false;
        }
        this.cursor = MathHelper.func_76125_a((int)this.cursor, (int)0, (int)this.currentPage().length());
        this.selectionAnchor = MathHelper.func_76125_a((int)this.selectionAnchor, (int)0, (int)this.currentPage().length());
        this.ensureCursorVisible(this.currentPage());
    }

    private String currentPage() {
        if (this.pages == null || this.activePage < 0 || this.activePage >= this.pages.func_74745_c()) {
            return "";
        }
        return this.pages.func_150307_f(this.activePage);
    }

    private boolean isSigning() {
        return (Boolean)ObfuscationReflectionHelper.getPrivateValue(GuiScreenBook.class, (Object)((Object)this), (String)"field_146480_s");
    }

    private boolean hasSelection() {
        return this.cursor != this.selectionAnchor;
    }

    private String selectedText(String page) {
        return page.substring(Math.min(this.cursor, this.selectionAnchor), Math.max(this.cursor, this.selectionAnchor));
    }

    private void moveCursor(int position, boolean extendSelection) {
        this.cursor = MathHelper.func_76125_a((int)position, (int)0, (int)this.currentPage().length());
        if (!extendSelection) {
            this.selectionAnchor = this.cursor;
        }
    }

    private void replaceSelection(String page, String inserted) {
        String updated;
        int start = Math.min(this.cursor, this.selectionAnchor);
        int end = Math.max(this.cursor, this.selectionAnchor);
        int remaining = Math.max(0, 1024 - page.length());
        if (inserted.length() > remaining) {
            inserted = inserted.substring(0, remaining);
        }
        if (this.wrappedLines(updated = page.substring(0, start) + inserted + page.substring(end)).size() > 126 / this.field_146289_q.field_78288_b) {
            return;
        }
        this.setCurrentPage(updated);
        this.selectionAnchor = this.cursor = start + inserted.length();
    }

    private void insertText(String page, String inserted) {
        StringBuilder filtered = new StringBuilder();
        for (int index = 0; index < inserted.length(); ++index) {
            char character = inserted.charAt(index);
            if (character != '\n' && !ChatAllowedCharacters.func_71566_a((char)character)) continue;
            filtered.append(character);
        }
        this.replaceSelection(page, filtered.toString());
    }

    private void setCurrentPage(String value) {
        if (this.activePage < 0 || this.activePage >= this.pages.func_74745_c()) {
            return;
        }
        this.pages.func_150304_a(this.activePage, (NBTBase)new NBTTagString(value));
        ObfuscationReflectionHelper.setPrivateValue(GuiScreenBook.class, (Object)((Object)this), (Object)true, (String)"field_146481_r");
    }

    private void moveCursorVertically(String page, int direction, boolean extendSelection) {
        List<LineSpan> lines = this.wrappedLines(page);
        LineSpan current = this.lineForCursor(lines, this.cursor);
        if (current == null) {
            return;
        }
        int currentLine = lines.indexOf(current);
        int targetLine = currentLine + direction;
        if (targetLine < 0 || targetLine >= lines.size()) {
            return;
        }
        int column = this.cursor - current.start;
        LineSpan target = lines.get(targetLine);
        this.moveCursor(Math.min(target.start + column, target.end), extendSelection);
    }

    private int previousWordLength(String page) {
        int position;
        for (position = this.cursor; position > 0 && Character.isWhitespace(page.charAt(position - 1)); --position) {
        }
        while (position > 0 && !Character.isWhitespace(page.charAt(position - 1))) {
            --position;
        }
        return this.cursor - position;
    }

    private int nextWordLength(String page) {
        int position;
        for (position = this.cursor; position < page.length() && !Character.isWhitespace(page.charAt(position)); ++position) {
        }
        while (position < page.length() && Character.isWhitespace(page.charAt(position))) {
            ++position;
        }
        return position - this.cursor;
    }

    private int lineStart(String page, int position) {
        int start = Math.max(page.lastIndexOf(10, Math.max(0, position - 1)) + 1, 0);
        for (LineSpan line : this.wrappedLines(page)) {
            if (position < line.start || position > line.end) continue;
            return line.start;
        }
        return start;
    }

    private int lineEnd(String page, int position) {
        for (LineSpan line : this.wrappedLines(page)) {
            if (position < line.start || position > line.end) continue;
            return line.end;
        }
        int end = page.indexOf(10, position);
        return end < 0 ? page.length() : end;
    }

    private boolean isTextPosition(int mouseX, int mouseY) {
        int left = (this.field_146294_l - 192) / 2 + 35;
        int top = 32;
        return mouseX >= left && mouseX <= left + 114 && mouseY >= top && mouseY <= top + 126;
    }

    private int cursorAtPosition(String page, int mouseX, int mouseY) {
        List<LineSpan> lines = this.wrappedLines(page);
        int left = (this.field_146294_l - 192) / 2 + 35;
        int top = 32;
        int lineIndex = MathHelper.func_76125_a((int)(this.scrollLine + (mouseY - top) / this.field_146289_q.field_78288_b), (int)0, (int)Math.max(0, lines.size() - 1));
        LineSpan line = lines.isEmpty() ? new LineSpan(0, 0) : lines.get(lineIndex);
        int targetX = mouseX - left;
        for (int index = line.start; index < line.end; ++index) {
            int after;
            int before = this.field_146289_q.func_78256_a(page.substring(line.start, index));
            if (targetX >= (before + (after = this.field_146289_q.func_78256_a(page.substring(line.start, index + 1)))) / 2) continue;
            return index;
        }
        return line.end;
    }

    private LineSpan lineForCursor(List<LineSpan> lines, int position) {
        for (LineSpan line : lines) {
            if (position < line.start || position > line.end) continue;
            return line;
        }
        return lines.isEmpty() ? null : lines.get(lines.size() - 1);
    }

    private void ensureCursorVisible(String page) {
        List<LineSpan> lines = this.wrappedLines(page);
        int visibleLineCount = Math.max(1, 126 / this.field_146289_q.field_78288_b);
        LineSpan line = this.lineForCursor(lines, this.cursor);
        if (line == null) {
            return;
        }
        int cursorLine = lines.indexOf(line);
        if (cursorLine < this.scrollLine) {
            this.scrollLine = cursorLine;
        }
        if (cursorLine >= this.scrollLine + visibleLineCount) {
            this.scrollLine = cursorLine - visibleLineCount + 1;
        }
        this.scrollLine = MathHelper.func_76125_a((int)this.scrollLine, (int)0, (int)Math.max(0, lines.size() - visibleLineCount));
    }

    private List<LineSpan> wrappedLines(String page) {
        ArrayList<LineSpan> lines = new ArrayList<LineSpan>();
        int start = 0;
        while (start < page.length()) {
            int end;
            int lastSpace = -1;
            for (end = start; end < page.length() && page.charAt(end) != '\n' && this.field_146289_q.func_78256_a(page.substring(start, end + 1)) <= 114; ++end) {
                if (!Character.isWhitespace(page.charAt(end))) continue;
                lastSpace = end;
            }
            if (end < page.length() && !Character.isWhitespace(page.charAt(end)) && lastSpace > start) {
                end = lastSpace;
            }
            if (end == start && page.charAt(end) != '\n') {
                ++end;
            }
            lines.add(new LineSpan(start, end));
            start = end;
            if (start >= page.length() || !Character.isWhitespace(page.charAt(start))) continue;
            ++start;
        }
        if (lines.isEmpty() || page.endsWith("\n")) {
            lines.add(new LineSpan(page.length(), page.length()));
        }
        return lines;
    }

    private static final class LineSpan {
        private final int start;
        private final int end;

        private LineSpan(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }
}

