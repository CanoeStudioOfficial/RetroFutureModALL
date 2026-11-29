/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.GuiTextField
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraftforge.fml.client.config.GuiSlider
 */
package xy177.farmersfuturedelight.client;

import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.resources.I18n;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.client.config.GuiSlider;
import xy177.farmersfuturedelight.common.block.BlockJigsaw;
import xy177.farmersfuturedelight.common.network.FFDNetwork;
import xy177.farmersfuturedelight.common.network.PacketJigsawEdit;
import xy177.farmersfuturedelight.common.tile.TileEntityJigsaw;
import xy177.farmersfuturedelight.common.worldgen.FFDJigsawPlacement;

public final class GuiJigsawEditor
extends GuiScreen {
    private static final String[] KEYS = new String[]{"pool", "name", "target", "final_state", "selection_priority", "placement_priority"};
    private final TileEntityJigsaw tile;
    private final NBTTagCompound values;
    private final GuiTextField[] fields = new GuiTextField[6];
    private GuiButton done;
    private GuiButton generate;
    private GuiSlider levels;
    private int levelsValue;
    private boolean aligned;
    private boolean keepJigsaws = true;
    private boolean jointVisible;

    public GuiJigsawEditor(TileEntityJigsaw tile) {
        this.tile = tile;
        this.values = tile.getDefinition();
        this.values.func_74778_a("selection_priority", Integer.toString(this.values.func_74762_e("selection_priority")));
        this.values.func_74778_a("placement_priority", Integer.toString(this.values.func_74762_e("placement_priority")));
        this.aligned = "aligned".equals(this.values.func_74779_i("joint"));
    }

    public void func_73866_w_() {
        int index;
        if (this.levels != null) {
            this.levelsValue = this.levels.getValueInt();
        }
        for (index = 0; index < this.fields.length; ++index) {
            if (this.fields[index] == null) continue;
            this.values.func_74778_a(KEYS[index], this.fields[index].func_146179_b());
        }
        this.field_146292_n.clear();
        for (index = 0; index < this.fields.length; ++index) {
            int fieldX = index < 4 ? this.field_146294_l / 2 - 153 : this.field_146294_l / 2 - 153 + (index - 4) * 103;
            int fieldY = index < 4 ? 20 + index * 35 : 160;
            int fieldWidth = index < 4 ? 300 : 98;
            GuiTextField field = new GuiTextField(index, this.field_146289_q, fieldX, fieldY, fieldWidth, 20);
            field.func_146203_f(index < 3 ? 128 : (index == 3 ? 256 : 3));
            field.func_146180_a(this.values.func_74779_i(KEYS[index]));
            field.func_146195_b(index == 0);
            this.fields[index] = field;
        }
        this.jointVisible = this.tile.func_145831_w() != null && ((BlockJigsaw.Orientation)((Object)this.tile.func_145831_w().func_180495_p((BlockPos)this.tile.func_174877_v()).func_177229_b(BlockJigsaw.ORIENTATION))).front.func_176740_k() == EnumFacing.Axis.Y;
        GuiButton joint = new GuiButton(2, this.field_146294_l / 2 + 54, 160, 100, 20, this.jointText());
        joint.field_146125_m = this.jointVisible;
        joint.field_146124_l = this.jointVisible;
        this.field_146292_n.add(joint);
        this.levels = new GuiSlider(5, this.field_146294_l / 2 - 154, 185, 100, 20, I18n.func_135052_a((String)"gui.farmers_future_delight.jigsaw.levels", (Object[])new Object[0]) + ": ", "", 0.0, 20.0, (double)this.levelsValue, false, true, slider -> {});
        this.field_146292_n.add(this.levels);
        this.field_146292_n.add(new GuiButton(3, this.field_146294_l / 2 - 50, 185, 100, 20, this.keepText()));
        this.generate = this.func_189646_b(new GuiButton(1, this.field_146294_l / 2 + 54, 185, 100, 20, I18n.func_135052_a((String)"gui.farmers_future_delight.jigsaw.generate", (Object[])new Object[0])));
        this.done = this.func_189646_b(new GuiButton(0, this.field_146294_l / 2 - 154, 210, 150, 20, I18n.func_135052_a((String)"gui.done", (Object[])new Object[0])));
        this.func_189646_b(new GuiButton(4, this.field_146294_l / 2 + 4, 210, 150, 20, I18n.func_135052_a((String)"gui.cancel", (Object[])new Object[0])));
        this.validateFields();
    }

    private String jointText() {
        return I18n.func_135052_a((String)("gui.farmers_future_delight.jigsaw." + (this.aligned ? "aligned" : "rollable")), (Object[])new Object[0]);
    }

    private String keepText() {
        return I18n.func_135052_a((String)"gui.farmers_future_delight.jigsaw.keep", (Object[])new Object[0]) + ": " + I18n.func_135052_a((String)(this.keepJigsaws ? "options.on" : "options.off"), (Object[])new Object[0]);
    }

    public void func_73876_c() {
        for (GuiTextField field : this.fields) {
            field.func_146178_a();
        }
    }

    private NBTTagCompound definition() {
        NBTTagCompound data = new NBTTagCompound();
        for (int index = 0; index < 4; ++index) {
            data.func_74778_a(KEYS[index], this.fields[index].func_146179_b());
        }
        data.func_74768_a("selection_priority", Integer.parseInt(this.fields[4].func_146179_b()));
        data.func_74768_a("placement_priority", Integer.parseInt(this.fields[5].func_146179_b()));
        data.func_74778_a("joint", this.aligned ? "aligned" : "rollable");
        return data;
    }

    private void validateFields() {
        boolean valid = true;
        try {
            for (int index = 0; index < 3; ++index) {
                if (this.fields[index].func_146179_b().isEmpty()) {
                    throw new IllegalArgumentException();
                }
                new ResourceLocation(this.fields[index].func_146179_b());
            }
            FFDJigsawPlacement.parseFinalState(this.fields[3].func_146179_b());
            Integer.parseInt(this.fields[4].func_146179_b());
            Integer.parseInt(this.fields[5].func_146179_b());
        }
        catch (IllegalArgumentException exception) {
            valid = false;
        }
        this.done.field_146124_l = valid;
        this.generate.field_146124_l = valid;
    }

    protected void func_146284_a(GuiButton button) {
        if (button.field_146127_k == 2) {
            this.aligned = !this.aligned;
            button.field_146126_j = this.jointText();
        } else if (button.field_146127_k == 3) {
            this.keepJigsaws = !this.keepJigsaws;
            button.field_146126_j = this.keepText();
        } else if (button.field_146127_k == 4) {
            this.field_146297_k.func_147108_a(null);
        } else if ((button.field_146127_k == 0 || button.field_146127_k == 1) && button.field_146124_l) {
            FFDNetwork.editJigsaw(new PacketJigsawEdit(this.tile.func_174877_v(), this.definition(), button.field_146127_k == 1, this.keepJigsaws, this.levels.getValueInt()));
            this.field_146297_k.func_147108_a(null);
        }
    }

    protected void func_73869_a(char typedChar, int keyCode) throws IOException {
        if (keyCode == 15) {
            int selected = -1;
            for (int index = 0; index < this.fields.length; ++index) {
                if (this.fields[index].func_146206_l()) {
                    selected = index;
                }
                this.fields[index].func_146195_b(false);
            }
            this.fields[Math.floorMod(selected + (GuiJigsawEditor.func_146272_n() ? -1 : 1), this.fields.length)].func_146195_b(true);
        } else if (keyCode == 28 || keyCode == 156) {
            if (this.done.field_146124_l) {
                this.func_146284_a(this.done);
            }
        } else {
            for (GuiTextField field : this.fields) {
                field.func_146201_a(typedChar, keyCode);
            }
            super.func_73869_a(typedChar, keyCode);
        }
        this.validateFields();
    }

    protected void func_73864_a(int mouseX, int mouseY, int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        for (GuiTextField field : this.fields) {
            field.func_146192_a(mouseX, mouseY, mouseButton);
        }
    }

    public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
        this.func_146276_q_();
        for (int index = 0; index < this.fields.length; ++index) {
            this.func_73731_b(this.field_146289_q, I18n.func_135052_a((String)("gui.farmers_future_delight.jigsaw." + KEYS[index]), (Object[])new Object[0]), this.fields[index].field_146209_f, index < 4 ? 10 + index * 35 : 150, 0xA0A0A0);
            this.fields[index].func_146194_f();
        }
        if (this.jointVisible) {
            this.func_73731_b(this.field_146289_q, I18n.func_135052_a((String)"gui.farmers_future_delight.jigsaw.joint", (Object[])new Object[0]), this.field_146294_l / 2 + 53, 150, 0xA0A0A0);
        }
        super.func_73863_a(mouseX, mouseY, partialTicks);
    }

    public boolean func_73868_f() {
        return false;
    }
}

