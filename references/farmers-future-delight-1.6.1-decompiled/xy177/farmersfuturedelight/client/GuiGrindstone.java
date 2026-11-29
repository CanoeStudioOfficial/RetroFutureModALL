/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.inventory.GuiContainer
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.inventory.Container
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.client;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.util.ResourceLocation;
import xy177.farmersfuturedelight.common.inventory.ContainerGrindstone;
import xy177.farmersfuturedelight.common.tile.TileEntityGrindstone;

public class GuiGrindstone
extends GuiContainer {
    private static final ResourceLocation BACKGROUND = new ResourceLocation("farmers_future_delight", "textures/gui/container/grindstone.png");
    private static final ResourceLocation ERROR = new ResourceLocation("farmers_future_delight", "textures/gui/sprites/container/grindstone/error.png");
    private final InventoryPlayer playerInventory;
    private final TileEntityGrindstone grindstone;

    public GuiGrindstone(InventoryPlayer playerInventory, TileEntityGrindstone grindstone) {
        super((Container)new ContainerGrindstone(playerInventory, grindstone));
        this.playerInventory = playerInventory;
        this.grindstone = ((ContainerGrindstone)this.field_147002_h).getWorkInventory();
        this.field_146999_f = 176;
        this.field_147000_g = 166;
    }

    public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }

    protected void func_146979_b(int mouseX, int mouseY) {
        this.field_146289_q.func_78276_b(this.grindstone.func_145748_c_().func_150260_c(), 8, 6, 0x404040);
        this.field_146289_q.func_78276_b(this.playerInventory.func_145748_c_().func_150260_c(), 8, this.field_147000_g - 94, 0x404040);
    }

    protected void func_146976_a(float partialTicks, int mouseX, int mouseY) {
        GlStateManager.func_179140_f();
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(BACKGROUND);
        GuiGrindstone.func_146110_a((int)this.field_147003_i, (int)this.field_147009_r, (float)0.0f, (float)0.0f, (int)this.field_146999_f, (int)this.field_147000_g, (float)256.0f, (float)256.0f);
        if (!(this.grindstone.func_70301_a(0).func_190926_b() && this.grindstone.func_70301_a(1).func_190926_b() || !this.field_147002_h.func_75139_a(2).func_75211_c().func_190926_b())) {
            this.field_146297_k.func_110434_K().func_110577_a(ERROR);
            GuiGrindstone.func_146110_a((int)(this.field_147003_i + 92), (int)(this.field_147009_r + 31), (float)0.0f, (float)0.0f, (int)28, (int)21, (float)28.0f, (float)21.0f);
        }
    }
}

