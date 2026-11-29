/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.GlStateManager$DestFactor
 *  net.minecraft.client.renderer.GlStateManager$SourceFactor
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.text.TextFormatting
 *  net.minecraft.world.GameType
 *  org.lwjgl.input.Keyboard
 */
package xy177.farmersfuturedelight.client;

import java.io.IOException;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.GameType;
import org.lwjgl.input.Keyboard;
import xy177.farmersfuturedelight.client.FFDGameModeSwitcher;

public final class GuiGameModeSwitcher
extends GuiScreen {
    private static final ResourceLocation BACKGROUND = GuiGameModeSwitcher.texture("gamemode_switcher");
    private static final ResourceLocation SLOT = GuiGameModeSwitcher.texture("gamemode_slot");
    private static final ResourceLocation SELECTION = GuiGameModeSwitcher.texture("gamemode_selection");
    private static final ResourceLocation ADVENTURE = GuiGameModeSwitcher.texture("gamemode_adventure");
    private static final GameType[] MODES = new GameType[]{GameType.CREATIVE, GameType.SURVIVAL, GameType.ADVENTURE, GameType.SPECTATOR};
    private final EntityPlayerSP owner;
    private final GameType initialSelection;
    private GameType selected;
    private int firstMouseX;
    private int firstMouseY;
    private boolean mousePositionSet;

    public GuiGameModeSwitcher(GameType initialSelection) {
        this.initialSelection = initialSelection;
        this.selected = initialSelection;
        this.owner = Minecraft.func_71410_x().field_71439_g;
    }

    private static ResourceLocation texture(String name) {
        return new ResourceLocation("farmers_future_delight", "textures/gui/" + name + ".png");
    }

    public void func_73866_w_() {
        this.selected = this.initialSelection;
        this.mousePositionSet = false;
    }

    public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a((GlStateManager.SourceFactor)GlStateManager.SourceFactor.SRC_ALPHA, (GlStateManager.DestFactor)GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, (GlStateManager.SourceFactor)GlStateManager.SourceFactor.ONE, (GlStateManager.DestFactor)GlStateManager.DestFactor.ZERO);
        this.field_146297_k.func_110434_K().func_110577_a(BACKGROUND);
        GuiGameModeSwitcher.func_146110_a((int)(this.field_146294_l / 2 - 62), (int)(this.field_146295_m / 2 - 58), (float)0.0f, (float)0.0f, (int)125, (int)75, (float)128.0f, (float)128.0f);
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a((String)("gameMode." + this.selected.func_77149_b()), (Object[])new Object[0]), this.field_146294_l / 2, this.field_146295_m / 2 - 51, 0xFFFFFF);
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a((String)"debug.farmers_future_delight.gamemodes.select_next", (Object[])new Object[]{TextFormatting.AQUA + "F4" + TextFormatting.RESET}), this.field_146294_l / 2, this.field_146295_m / 2 + 5, 0xFFFFFF);
        if (!this.mousePositionSet) {
            this.firstMouseX = mouseX;
            this.firstMouseY = mouseY;
            this.mousePositionSet = true;
        }
        boolean mouseMoved = this.firstMouseX != mouseX || this.firstMouseY != mouseY;
        for (int index = 0; index < MODES.length; ++index) {
            int slotX = this.field_146294_l / 2 - 59 + index * 31;
            int slotY = this.field_146295_m / 2 - 31;
            this.field_146297_k.func_110434_K().func_110577_a(SLOT);
            GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            GuiGameModeSwitcher.func_146110_a((int)slotX, (int)slotY, (float)0.0f, (float)0.0f, (int)26, (int)26, (float)26.0f, (float)26.0f);
            if (this.selected == MODES[index]) {
                this.field_146297_k.func_110434_K().func_110577_a(SELECTION);
                GuiGameModeSwitcher.func_146110_a((int)slotX, (int)slotY, (float)0.0f, (float)0.0f, (int)26, (int)26, (float)26.0f, (float)26.0f);
            }
            if (MODES[index] == GameType.ADVENTURE) {
                this.field_146297_k.func_110434_K().func_110577_a(ADVENTURE);
                GuiGameModeSwitcher.func_146110_a((int)(slotX + 5), (int)(slotY + 5), (float)0.0f, (float)0.0f, (int)16, (int)16, (float)16.0f, (float)16.0f);
            } else {
                ItemStack icon = MODES[index] == GameType.CREATIVE ? new ItemStack((Block)Blocks.field_150349_c) : new ItemStack(MODES[index] == GameType.SURVIVAL ? Items.field_151040_l : Items.field_151061_bv);
                RenderHelper.func_74520_c();
                this.field_146296_j.func_180450_b(icon, slotX + 5, slotY + 5);
                RenderHelper.func_74518_a();
            }
            if (!mouseMoved || mouseX < slotX || mouseX >= slotX + 26 || mouseY < slotY || mouseY >= slotY + 26) continue;
            this.selected = MODES[index];
        }
        GlStateManager.func_179084_k();
    }

    protected void func_73869_a(char typedChar, int keyCode) throws IOException {
        if (keyCode == 62) {
            this.cycleSelection();
        } else {
            super.func_73869_a(typedChar, keyCode);
        }
    }

    void cycleSelection() {
        for (int index = 0; index < MODES.length; ++index) {
            if (MODES[index] != this.selected) continue;
            this.selected = MODES[(index + 1) % MODES.length];
            this.mousePositionSet = false;
            return;
        }
    }

    public void func_146282_l() throws IOException {
        if (Keyboard.getEventKey() == 61 && !Keyboard.getEventKeyState()) {
            this.confirmSelection();
            return;
        }
        super.func_146282_l();
    }

    void confirmSelection() {
        if (this.field_146297_k.field_71439_g == this.owner && FFDGameModeSwitcher.canSwitch(this.field_146297_k) && this.selected != this.field_146297_k.field_71442_b.func_178889_l()) {
            this.field_146297_k.field_71439_g.func_71165_d("/gamemode " + this.selected.func_77149_b());
        }
        this.field_146297_k.func_147108_a(null);
    }

    public void func_73876_c() {
        if (this.field_146297_k.field_71439_g != this.owner || !FFDGameModeSwitcher.canSwitch(this.field_146297_k)) {
            this.field_146297_k.func_147108_a(null);
        }
    }

    public void func_146281_b() {
        FFDGameModeSwitcher.screenClosed();
    }

    public boolean func_73868_f() {
        return false;
    }
}

