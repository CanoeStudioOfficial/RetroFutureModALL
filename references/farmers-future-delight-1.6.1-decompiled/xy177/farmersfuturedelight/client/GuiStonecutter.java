/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.audio.ISound
 *  net.minecraft.client.audio.PositionedSoundRecord
 *  net.minecraft.client.gui.inventory.GuiContainer
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.entity.player.InventoryPlayer
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.inventory.Container
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  org.lwjgl.input.Mouse
 */
package xy177.farmersfuturedelight.client;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import org.lwjgl.input.Mouse;
import xy177.farmersfuturedelight.api.WorkstationRecipes;
import xy177.farmersfuturedelight.common.inventory.ContainerStonecutter;
import xy177.farmersfuturedelight.common.tile.TileEntityStonecutter;

public class GuiStonecutter
extends GuiContainer {
    private final InventoryPlayer playerInventory;
    private final TileEntityStonecutter stonecutter;
    private final ResourceLocation background = new ResourceLocation("farmers_future_delight", "textures/gui/container/stonecutter.png");
    private static final ResourceLocation RECIPE = GuiStonecutter.sprite("recipe");
    private static final ResourceLocation RECIPE_HIGHLIGHTED = GuiStonecutter.sprite("recipe_highlighted");
    private static final ResourceLocation RECIPE_SELECTED = GuiStonecutter.sprite("recipe_selected");
    private static final ResourceLocation SCROLLER = GuiStonecutter.sprite("scroller");
    private static final ResourceLocation SCROLLER_DISABLED = GuiStonecutter.sprite("scroller_disabled");
    private int startIndex;
    private float scrollOffset;
    private boolean scrolling;
    private List<ResourceLocation> displayedRecipes = new ArrayList<ResourceLocation>();

    public GuiStonecutter(InventoryPlayer inventory, TileEntityStonecutter stonecutter) {
        super((Container)new ContainerStonecutter(inventory, stonecutter));
        this.playerInventory = inventory;
        this.stonecutter = ((ContainerStonecutter)this.field_147002_h).getWorkInventory();
        this.field_146999_f = 176;
        this.field_147000_g = 166;
    }

    public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        if (this.isRecipeArea(mouseX, mouseY)) {
            ItemStack stack = this.recipeAt(mouseX, mouseY);
            if (!stack.func_190926_b()) {
                this.func_146285_a(stack, mouseX, mouseY);
            }
        } else {
            this.func_191948_b(mouseX, mouseY);
        }
    }

    protected void func_146979_b(int mouseX, int mouseY) {
        this.field_146289_q.func_78276_b(this.stonecutter.func_145748_c_().func_150260_c(), 8, 6, 0x404040);
        this.field_146289_q.func_78276_b(this.playerInventory.func_145748_c_().func_150260_c(), 8, this.field_147000_g - 94, 0x404040);
    }

    protected void func_146976_a(float partialTicks, int mouseX, int mouseY) {
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(this.background);
        GuiStonecutter.func_146110_a((int)this.field_147003_i, (int)this.field_147009_r, (float)0.0f, (float)0.0f, (int)this.field_146999_f, (int)this.field_147000_g, (float)256.0f, (float)256.0f);
        List<WorkstationRecipes.Recipe> recipes = this.stonecutter.getMatchingRecipes();
        ArrayList<ResourceLocation> recipeIds = new ArrayList<ResourceLocation>();
        for (WorkstationRecipes.Recipe recipe : recipes) {
            recipeIds.add(recipe.getId());
        }
        if (!this.displayedRecipes.equals(recipeIds)) {
            this.displayedRecipes = recipeIds;
            this.startIndex = 0;
            this.scrollOffset = 0.0f;
        }
        int visibleEnd = Math.min(recipes.size(), this.startIndex + 12);
        for (int index = this.startIndex; index < visibleEnd; ++index) {
            int offset = index - this.startIndex;
            int x = this.field_147003_i + 52 + offset % 4 * 16;
            int y = this.field_147009_r + 15 + offset / 4 * 18;
            boolean selected = index == this.stonecutter.getSelectedRecipeIndex();
            boolean hovered = mouseX >= x && mouseX < x + 16 && mouseY >= y && mouseY < y + 16;
            this.field_146297_k.func_110434_K().func_110577_a(selected ? RECIPE_SELECTED : (hovered ? RECIPE_HIGHLIGHTED : RECIPE));
            GuiStonecutter.func_146110_a((int)x, (int)y, (float)0.0f, (float)0.0f, (int)16, (int)18, (float)16.0f, (float)18.0f);
            ItemStack result = recipes.get(index).assemble(Collections.singletonList(this.stonecutter.func_70301_a(0)));
            if (result.func_190926_b()) continue;
            RenderHelper.func_74520_c();
            this.field_146296_j.func_180450_b(result, x, y + 1);
            RenderHelper.func_74518_a();
        }
        this.field_146297_k.func_110434_K().func_110577_a(recipes.size() > 12 ? SCROLLER : SCROLLER_DISABLED);
        int thumbY = this.field_147009_r + 15 + Math.round(this.scrollOffset * 39.0f);
        GuiStonecutter.func_146110_a((int)(this.field_147003_i + 119), (int)thumbY, (float)0.0f, (float)0.0f, (int)12, (int)15, (float)12.0f, (float)15.0f);
    }

    protected void func_73864_a(int mouseX, int mouseY, int mouseButton) throws IOException {
        int index;
        if (mouseButton == 0 && this.isRecipeArea(mouseX, mouseY) && (index = this.recipeIndexAt(mouseX, mouseY)) >= 0 && index < this.stonecutter.getMatchingRecipes().size()) {
            this.field_146297_k.field_71442_b.func_78756_a(this.field_147002_h.field_75152_c, index);
            this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a((SoundEvent)SoundEvents.field_187909_gi, (float)1.0f));
            return;
        }
        if (mouseButton == 0 && this.isScrollBar(mouseX, mouseY) && this.stonecutter.getMatchingRecipes().size() > 12) {
            this.scrolling = true;
            return;
        }
        super.func_73864_a(mouseX, mouseY, mouseButton);
    }

    protected void func_146273_a(int mouseX, int mouseY, int clickedMouseButton, long timeSinceLastClick) {
        if (this.scrolling && this.stonecutter.getMatchingRecipes().size() > 12) {
            this.updateScroll(mouseY);
            return;
        }
        super.func_146273_a(mouseX, mouseY, clickedMouseButton, timeSinceLastClick);
    }

    protected void func_146286_b(int mouseX, int mouseY, int state) {
        this.scrolling = false;
        super.func_146286_b(mouseX, mouseY, state);
    }

    public void func_146274_d() throws IOException {
        super.func_146274_d();
        int wheel = Mouse.getEventDWheel();
        if (wheel != 0 && this.stonecutter.getMatchingRecipes().size() > 12) {
            this.scrollOffset = Math.max(0.0f, Math.min(1.0f, this.scrollOffset - Math.signum(wheel) / (float)this.getOffscreenRows()));
            this.updateStartIndex();
        }
    }

    private boolean isRecipeArea(int mouseX, int mouseY) {
        return mouseX >= this.field_147003_i + 52 && mouseX < this.field_147003_i + 116 && mouseY >= this.field_147009_r + 14 && mouseY < this.field_147009_r + 68;
    }

    private boolean isScrollBar(int mouseX, int mouseY) {
        return mouseX >= this.field_147003_i + 119 && mouseX < this.field_147003_i + 131 && mouseY >= this.field_147009_r + 14 && mouseY < this.field_147009_r + 68;
    }

    private int recipeIndexAt(int mouseX, int mouseY) {
        int column = (mouseX - this.field_147003_i - 52) / 16;
        int row = (mouseY - this.field_147009_r - 14) / 18;
        if (column < 0 || column >= 4 || row < 0 || row >= 3) {
            return -1;
        }
        return this.startIndex + row * 4 + column;
    }

    private static ResourceLocation sprite(String name) {
        return new ResourceLocation("farmers_future_delight", "textures/gui/sprites/container/stonecutter/" + name + ".png");
    }

    private ItemStack recipeAt(int mouseX, int mouseY) {
        int index = this.recipeIndexAt(mouseX, mouseY);
        List<WorkstationRecipes.Recipe> recipes = this.stonecutter.getMatchingRecipes();
        return index >= 0 && index < recipes.size() ? recipes.get(index).assemble(Collections.singletonList(this.stonecutter.func_70301_a(0))) : ItemStack.field_190927_a;
    }

    private int getOffscreenRows() {
        return Math.max(1, (this.stonecutter.getMatchingRecipes().size() + 3) / 4 - 3);
    }

    private void updateScroll(int mouseY) {
        this.scrollOffset = Math.max(0.0f, Math.min(1.0f, ((float)(mouseY - this.field_147009_r) - 21.5f) / 39.0f));
        this.updateStartIndex();
    }

    private void updateStartIndex() {
        int offscreenRows = this.getOffscreenRows();
        this.startIndex = Math.round(this.scrollOffset * (float)offscreenRows) * 4;
    }
}

