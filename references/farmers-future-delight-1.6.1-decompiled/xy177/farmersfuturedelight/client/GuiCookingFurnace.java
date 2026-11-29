/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.inventory.GuiContainer
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.inventory.ClickType
 *  net.minecraft.inventory.Container
 *  net.minecraft.inventory.Slot
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.client;

import java.io.IOException;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import xy177.farmersfuturedelight.client.CookingRecipeBook;
import xy177.farmersfuturedelight.client.CookingRecipeToast;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.inventory.ContainerCookingFurnace;
import xy177.farmersfuturedelight.common.tile.TileEntityCookingFurnace;

public class GuiCookingFurnace
extends GuiContainer {
    private final InventoryPlayer playerInventory;
    private final TileEntityCookingFurnace furnace;
    private final ResourceLocation background;
    private final ResourceLocation flame;
    private final ResourceLocation progress;
    private final CookingRecipeBook recipeBook;

    public GuiCookingFurnace(InventoryPlayer inventory, TileEntityCookingFurnace furnace) {
        super((Container)new ContainerCookingFurnace(inventory, furnace));
        this.playerInventory = inventory;
        this.furnace = furnace;
        this.recipeBook = FFDConfig.cookingRecipeBook ? new CookingRecipeBook(furnace) : null;
        String name = furnace.isSmoking() ? "smoker" : "blast_furnace";
        this.background = GuiCookingFurnace.texture("container/" + name + ".png");
        this.flame = GuiCookingFurnace.texture("sprites/container/" + name + "/lit_progress.png");
        this.progress = GuiCookingFurnace.texture("sprites/container/" + name + "/burn_progress.png");
    }

    public void func_73866_w_() {
        super.func_73866_w_();
        if (this.recipeBook == null) {
            return;
        }
        this.recipeBook.init(this.field_146294_l, this.field_146295_m, this.field_147002_h.field_75152_c);
        this.field_147003_i = this.recipeBook.left(this.field_146294_l, this.field_146999_f);
        this.recipeBook.request();
    }

    public static void receiveBook(NBTTagCompound data) {
        if (!FFDConfig.cookingRecipeBook) {
            return;
        }
        if ("unlock".equals(data.func_74779_i("Action"))) {
            CookingRecipeToast.receive(data);
            return;
        }
        if (Minecraft.func_71410_x().field_71462_r instanceof GuiCookingFurnace) {
            GuiCookingFurnace screen = (GuiCookingFurnace)Minecraft.func_71410_x().field_71462_r;
            if (screen.recipeBook == null) {
                return;
            }
            screen.recipeBook.setWindow(screen.field_147002_h.field_75152_c);
            screen.recipeBook.apply(data);
            screen.field_147003_i = screen.recipeBook.left(screen.field_146294_l, screen.field_146999_f);
        }
    }

    public void func_73876_c() {
        super.func_73876_c();
        if (this.recipeBook == null) {
            return;
        }
        this.recipeBook.setWindow(this.field_147002_h.field_75152_c);
        this.recipeBook.tick();
    }

    private static ResourceLocation texture(String path) {
        return new ResourceLocation("farmers_future_delight", "textures/gui/" + path);
    }

    public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
        this.func_146276_q_();
        if (this.recipeBook == null) {
            super.func_73863_a(mouseX, mouseY, partialTicks);
            this.func_191948_b(mouseX, mouseY);
            return;
        }
        if (!this.recipeBook.hidesContainer()) {
            super.func_73863_a(mouseX, mouseY, partialTicks);
            this.recipeBook.renderGhost(this.field_147003_i, this.field_147009_r);
        } else {
            this.func_146976_a(partialTicks, mouseX, mouseY);
        }
        this.recipeBook.render(mouseX, mouseY, this.field_147003_i + 20, this.field_146295_m / 2 - 49, partialTicks);
        ItemStack tooltip = this.recipeBook.tooltip(mouseX, mouseY, this.field_147003_i, this.field_147009_r);
        if (!tooltip.func_190926_b()) {
            List lines = this.func_191927_a(tooltip);
            if (this.recipeBook.hasMoreRecipes(mouseX, mouseY)) {
                lines.add(I18n.func_135052_a((String)"gui.recipebook.moreRecipes", (Object[])new Object[0]));
            }
            this.func_146283_a(lines, mouseX, mouseY);
        } else if (!this.recipeBook.hidesContainer() && !this.recipeBook.contains(mouseX, mouseY)) {
            this.func_191948_b(mouseX, mouseY);
        }
        String filter = this.recipeBook.filterTooltip(mouseX, mouseY);
        if (!filter.isEmpty()) {
            this.func_146279_a(filter, mouseX, mouseY);
        }
    }

    protected void func_73864_a(int mouseX, int mouseY, int button) throws IOException {
        if (this.recipeBook != null && this.recipeBook.click(mouseX, mouseY, button, this.field_147003_i + 20, this.field_146295_m / 2 - 49)) {
            this.field_147003_i = this.recipeBook.left(this.field_146294_l, this.field_146999_f);
            return;
        }
        if (this.recipeBook == null || !this.recipeBook.hidesContainer()) {
            super.func_73864_a(mouseX, mouseY, button);
        }
    }

    protected void func_73869_a(char character, int key) throws IOException {
        if (this.recipeBook != null && this.recipeBook.key(character, key)) {
            this.field_147003_i = this.recipeBook.left(this.field_146294_l, this.field_146999_f);
            return;
        }
        super.func_73869_a(character, key);
    }

    protected void func_184098_a(Slot slot, int slotId, int button, ClickType type) {
        super.func_184098_a(slot, slotId, button, type);
        if (this.recipeBook != null && slot != null && slot.field_75222_d < 3) {
            this.recipeBook.clearGhost();
        }
    }

    protected boolean func_193983_c(int mouseX, int mouseY, int left, int top) {
        return (this.recipeBook == null || !this.recipeBook.contains(mouseX, mouseY)) && super.func_193983_c(mouseX, mouseY, left, top);
    }

    protected boolean func_146978_c(int left, int top, int width, int height, int mouseX, int mouseY) {
        return (this.recipeBook == null || !this.recipeBook.hidesContainer()) && super.func_146978_c(left, top, width, height, mouseX, mouseY);
    }

    protected void func_146979_b(int mouseX, int mouseY) {
        String title = this.furnace.func_145748_c_().func_150260_c();
        this.field_146289_q.func_78276_b(title, (this.field_146999_f - this.field_146289_q.func_78256_a(title)) / 2, 6, 0x404040);
        this.field_146289_q.func_78276_b(this.playerInventory.func_145748_c_().func_150260_c(), 8, this.field_147000_g - 94, 0x404040);
    }

    protected void func_146976_a(float partialTicks, int mouseX, int mouseY) {
        int total;
        int width;
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(this.background);
        GuiCookingFurnace.func_146110_a((int)this.field_147003_i, (int)this.field_147009_r, (float)0.0f, (float)0.0f, (int)this.field_146999_f, (int)this.field_147000_g, (float)256.0f, (float)256.0f);
        int fuel = this.furnace.func_174887_a_(1);
        if (fuel > 0 && this.furnace.func_174887_a_(0) > 0) {
            int height = Math.min(14, (int)Math.ceil(13.0 * (double)this.furnace.func_174887_a_(0) / (double)fuel) + 1);
            this.field_146297_k.func_110434_K().func_110577_a(this.flame);
            GuiCookingFurnace.func_146110_a((int)(this.field_147003_i + 56), (int)(this.field_147009_r + 50 - height), (float)0.0f, (float)(14 - height), (int)14, (int)height, (float)14.0f, (float)14.0f);
        }
        int n = width = (total = this.furnace.func_174887_a_(3)) > 0 ? Math.min(24, (int)Math.ceil(24.0 * (double)this.furnace.func_174887_a_(2) / (double)total)) : 0;
        if (width > 0) {
            this.field_146297_k.func_110434_K().func_110577_a(this.progress);
            GuiCookingFurnace.func_146110_a((int)(this.field_147003_i + 79), (int)(this.field_147009_r + 34), (float)0.0f, (float)0.0f, (int)width, (int)16, (float)24.0f, (float)16.0f);
        }
    }
}

