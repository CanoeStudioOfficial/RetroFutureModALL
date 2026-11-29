/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.resources.I18n
 */
package xy177.farmersfuturedelight.client;

import java.io.IOException;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import xy177.farmersfuturedelight.common.network.FFDNetwork;

public final class FluidMigrationScreen
extends GuiScreen {
    private final String token;
    private final String host;
    private final String fluid;
    private final boolean convertible;
    private boolean confirmingDiscard;
    private List<String> lines;

    public FluidMigrationScreen(String token, String host, String fluid, boolean convertible) {
        this.token = token;
        this.host = host;
        this.fluid = fluid;
        this.convertible = convertible;
    }

    public void func_73866_w_() {
        this.lines = this.field_146289_q.func_78271_c(I18n.func_135052_a((String)"ffd.migration.explain", (Object[])new Object[]{this.host, this.fluid}) + "\n" + I18n.func_135052_a((String)(this.convertible ? "ffd.migration.config_hint" : "ffd.migration.missing"), (Object[])new Object[0]), Math.min(this.field_146294_l - 40, 560));
        this.field_146292_n.clear();
        int buttonWidth = Math.min(150, (this.field_146294_l - 30) / 2);
        GuiButton convert = new GuiButton(0, this.field_146294_l / 2 - buttonWidth - 5, this.field_146295_m - 76, buttonWidth, 20, I18n.func_135052_a((String)"ffd.migration.convert", (Object[])new Object[0]));
        convert.field_146124_l = this.convertible;
        this.field_146292_n.add(convert);
        this.field_146292_n.add(new GuiButton(1, this.field_146294_l / 2 + 5, this.field_146295_m - 76, buttonWidth, 20, I18n.func_135052_a((String)"ffd.migration.discard", (Object[])new Object[0])));
        this.field_146292_n.add(new GuiButton(2, this.field_146294_l / 2 - 100, this.field_146295_m - 48, I18n.func_135052_a((String)"ffd.migration.later", (Object[])new Object[0])));
    }

    protected void func_146284_a(GuiButton button) throws IOException {
        if (button.field_146127_k == 2) {
            this.field_146297_k.func_147108_a(null);
        } else if (button.field_146127_k == 1 && !this.confirmingDiscard) {
            this.confirmingDiscard = true;
            button.field_146126_j = I18n.func_135052_a((String)"ffd.migration.confirm_discard", (Object[])new Object[0]);
        } else {
            FFDNetwork.answerMigration(this.token, button.field_146127_k == 0);
            this.field_146297_k.func_147108_a(null);
        }
    }

    public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
        this.func_146276_q_();
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a((String)"ffd.migration.title", (Object[])new Object[0]), this.field_146294_l / 2, 24, 0xFFFFFF);
        int lineHeight = this.field_146289_q.field_78288_b + 3;
        float scale = Math.min(1.0f, (float)Math.max(1, this.field_146295_m - 126) / (float)(this.lines.size() * lineHeight));
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)((float)this.field_146294_l / 2.0f), (float)46.0f, (float)0.0f);
        GlStateManager.func_179152_a((float)scale, (float)scale, (float)1.0f);
        int y = 0;
        for (String line : this.lines) {
            this.field_146289_q.func_78276_b(line, -Math.min(this.field_146294_l - 40, 560) / 2, y, 0xFFFFFF);
            y += lineHeight;
        }
        GlStateManager.func_179121_F();
        super.func_73863_a(mouseX, mouseY, partialTicks);
    }

    public boolean func_73868_f() {
        return true;
    }
}

