/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiListExtended
 *  net.minecraft.client.gui.GuiListExtended$IGuiListEntry
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.GuiTextField
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.world.GameRules
 *  net.minecraft.world.GameRules$ValueType
 *  org.lwjgl.input.Keyboard
 */
package xy177.farmersfuturedelight.client.gui;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiListExtended;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.resources.I18n;
import net.minecraft.world.GameRules;
import org.lwjgl.input.Keyboard;
import xy177.farmersfuturedelight.client.FFDWorldCreation;

public final class FFDGuiGameRules
extends GuiScreen {
    private final GuiScreen parent;
    private final GameRules target;
    private final GameRules draft;
    private final GameRules defaults = FFDWorldCreation.defaults();
    private final List<RuleRow> rows = new ArrayList<RuleRow>();
    private RuleList list;
    private GuiButton done;
    private String hovered;

    public FFDGuiGameRules(GuiScreen parent, GameRules rules) {
        this.parent = parent;
        this.target = rules;
        this.draft = FFDWorldCreation.defaults();
        this.draft.func_82768_a(rules.func_82770_a());
    }

    public void func_73866_w_() {
        Keyboard.enableRepeatEvents((boolean)true);
        this.field_146292_n.clear();
        this.done = this.func_189646_b(new GuiButton(0, this.field_146294_l / 2 - 155, this.field_146295_m - 28, 150, 20, I18n.func_135052_a((String)"gui.done", (Object[])new Object[0])));
        this.func_189646_b(new GuiButton(1, this.field_146294_l / 2 + 5, this.field_146295_m - 28, 150, 20, I18n.func_135052_a((String)"gui.cancel", (Object[])new Object[0])));
        this.rows.clear();
        for (String key : this.draft.func_82763_b()) {
            this.rows.add(new RuleRow(key));
        }
        this.list = new RuleList();
    }

    public void func_146274_d() throws IOException {
        super.func_146274_d();
        this.list.func_178039_p();
    }

    protected void func_73864_a(int x, int y, int button) throws IOException {
        super.func_73864_a(x, y, button);
        if (y >= 33 && y < this.field_146295_m - 33) {
            this.list.func_148179_a(x, y, button);
        }
        for (RuleRow row : this.rows) {
            if (row.text == null) continue;
            row.text.func_146192_a(x, y, button);
            if (y >= 33 && y < this.field_146295_m - 33) continue;
            row.text.func_146195_b(false);
        }
    }

    protected void func_146286_b(int x, int y, int button) {
        super.func_146286_b(x, y, button);
        this.list.func_148181_b(x, y, button);
    }

    protected void func_73869_a(char c, int key) throws IOException {
        if (key == 1) {
            this.field_146297_k.func_147108_a(this.parent);
            return;
        }
        for (RuleRow row : this.rows) {
            if (row.text == null || !row.text.func_146206_l()) continue;
            row.text.func_146201_a(c, key);
            if (!row.valid()) break;
            this.draft.func_82764_b(row.key, row.text.func_146179_b());
            break;
        }
        this.done.field_146124_l = this.rows.stream().allMatch(RuleRow::valid);
    }

    public void func_73876_c() {
        for (RuleRow row : this.rows) {
            if (row.text == null) continue;
            row.text.func_146178_a();
        }
    }

    protected void func_146284_a(GuiButton button) {
        if (button.field_146127_k == 0 && this.done.field_146124_l) {
            this.target.func_82768_a(this.draft.func_82770_a());
        }
        if (button.field_146127_k == 0 || button.field_146127_k == 1) {
            this.field_146297_k.func_147108_a(this.parent);
        }
    }

    public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
        this.func_146276_q_();
        this.hovered = null;
        this.list.func_148128_a(mouseX, mouseY, partialTicks);
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a((String)"ffd.create.rules", (Object[])new Object[0]), this.field_146294_l / 2, 12, 0xFFFFFF);
        super.func_73863_a(mouseX, mouseY, partialTicks);
        if (this.hovered != null) {
            this.func_146279_a(this.hovered, mouseX, mouseY);
        }
    }

    public void func_146281_b() {
        Keyboard.enableRepeatEvents((boolean)false);
    }

    private final class RuleRow
    implements GuiListExtended.IGuiListEntry {
        final String key;
        final boolean numeric;
        final GuiButton toggle;
        final GuiButton reset;
        final GuiTextField text;

        RuleRow(String key) {
            this.key = key;
            this.numeric = FFDGuiGameRules.this.draft.func_180264_a(key, GameRules.ValueType.NUMERICAL_VALUE);
            boolean bool = FFDGuiGameRules.this.draft.func_180264_a(key, GameRules.ValueType.BOOLEAN_VALUE);
            this.toggle = bool ? new GuiButton(0, 0, 0, 70, 20, this.label()) : null;
            this.reset = new GuiButton(1, 0, 0, 48, 20, I18n.func_135052_a((String)"controls.reset", (Object[])new Object[0]));
            GuiTextField guiTextField = this.text = bool ? null : new GuiTextField(0, FFDGuiGameRules.this.field_146289_q, 0, 0, 70, 20);
            if (this.text != null) {
                this.text.func_146203_f(256);
                this.text.func_146180_a(FFDGuiGameRules.this.draft.func_82767_a(key));
            }
        }

        String label() {
            return I18n.func_135052_a((String)(FFDGuiGameRules.this.draft.func_82766_b(this.key) ? "options.on" : "options.off"), (Object[])new Object[0]);
        }

        boolean valid() {
            if (this.text == null || !this.numeric) {
                return true;
            }
            try {
                int value = Integer.parseInt(this.text.func_146179_b());
                if (this.key.equals("randomTickSpeed") || this.key.equals("spawnRadius") || this.key.equals("maxEntityCramming") || this.key.equals("maxCommandChainLength") || this.key.equals("playersSleepingPercentage")) {
                    return value >= 0;
                }
                return true;
            }
            catch (NumberFormatException ex) {
                return false;
            }
        }

        public void func_192634_a(int index, int x, int y, int listWidth, int slotHeight, int mouseX, int mouseY, boolean selected, float partialTicks) {
            String translation = "ffd.gamerule." + this.key;
            String title = I18n.func_188566_a((String)translation) ? I18n.func_135052_a((String)translation, (Object[])new Object[0]) : this.key;
            String clipped = FFDGuiGameRules.this.field_146289_q.func_78269_a(title, listWidth - 132);
            FFDGuiGameRules.this.field_146289_q.func_78276_b(clipped, x, y + 6, 0xFFFFFF);
            int inputX = x + listWidth - 126;
            if (this.text != null) {
                this.text.field_146209_f = inputX;
                this.text.field_146210_g = y;
                this.text.func_146193_g(this.valid() ? 0xFFFFFF : 0xFF5555);
                this.text.func_146194_f();
            } else {
                this.toggle.field_146128_h = inputX;
                this.toggle.field_146129_i = y;
                this.toggle.func_191745_a(FFDGuiGameRules.this.field_146297_k, mouseX, mouseY, partialTicks);
            }
            this.reset.field_146128_h = x + listWidth - 52;
            this.reset.field_146129_i = y;
            this.reset.field_146124_l = FFDGuiGameRules.this.defaults.func_82765_e(this.key) && !(this.text == null ? FFDGuiGameRules.this.draft.func_82767_a(this.key) : this.text.func_146179_b()).equals(FFDGuiGameRules.this.defaults.func_82767_a(this.key));
            this.reset.func_191745_a(FFDGuiGameRules.this.field_146297_k, mouseX, mouseY, partialTicks);
            if (mouseX >= x && mouseX < inputX - 3 && mouseY >= y && mouseY < y + 20 && mouseY >= 33 && mouseY < FFDGuiGameRules.this.field_146295_m - 33) {
                FFDGuiGameRules.this.hovered = this.key;
            }
        }

        public boolean func_148278_a(int index, int mouseX, int mouseY, int button, int relX, int relY) {
            if (button != 0) {
                return false;
            }
            if (this.toggle != null && this.toggle.func_146116_c(FFDGuiGameRules.this.field_146297_k, mouseX, mouseY)) {
                FFDGuiGameRules.this.draft.func_82764_b(this.key, Boolean.toString(!FFDGuiGameRules.this.draft.func_82766_b(this.key)));
                this.toggle.field_146126_j = this.label();
                return true;
            }
            if (this.reset.func_146116_c(FFDGuiGameRules.this.field_146297_k, mouseX, mouseY)) {
                FFDGuiGameRules.this.draft.func_82764_b(this.key, FFDGuiGameRules.this.defaults.func_82767_a(this.key));
                if (this.text != null) {
                    this.text.func_146180_a(FFDGuiGameRules.this.draft.func_82767_a(this.key));
                } else {
                    this.toggle.field_146126_j = this.label();
                }
                ((FFDGuiGameRules)FFDGuiGameRules.this).done.field_146124_l = FFDGuiGameRules.this.rows.stream().allMatch(RuleRow::valid);
                return true;
            }
            return false;
        }

        public void func_148277_b(int index, int x, int y, int button, int relX, int relY) {
            this.reset.func_146118_a(x, y);
            if (this.toggle != null) {
                this.toggle.func_146118_a(x, y);
            }
        }

        public void func_192633_a(int index, int x, int y, float partialTicks) {
        }
    }

    private final class RuleList
    extends GuiListExtended {
        RuleList() {
            super(FFDGuiGameRules.this.field_146297_k, FFDGuiGameRules.this.field_146294_l, FFDGuiGameRules.this.field_146295_m, 33, FFDGuiGameRules.this.field_146295_m - 33, 30);
        }

        protected int func_148127_b() {
            return FFDGuiGameRules.this.rows.size();
        }

        public GuiListExtended.IGuiListEntry func_148180_b(int index) {
            return (GuiListExtended.IGuiListEntry)FFDGuiGameRules.this.rows.get(index);
        }

        public int func_148139_c() {
            return Math.min(420, FFDGuiGameRules.this.field_146294_l - 30);
        }

        protected int func_148137_d() {
            return (FFDGuiGameRules.this.field_146294_l + this.func_148139_c()) / 2;
        }
    }
}

