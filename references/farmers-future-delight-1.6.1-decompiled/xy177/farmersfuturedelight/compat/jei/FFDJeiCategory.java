/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  mezz.jei.api.IGuiHelper
 *  mezz.jei.api.gui.IDrawable
 *  mezz.jei.api.gui.IDrawableAnimated
 *  mezz.jei.api.gui.IDrawableAnimated$StartDirection
 *  mezz.jei.api.gui.IDrawableStatic
 *  mezz.jei.api.gui.IGuiItemStackGroup
 *  mezz.jei.api.gui.IRecipeLayout
 *  mezz.jei.api.ingredients.IIngredients
 *  mezz.jei.api.ingredients.VanillaTypes
 *  mezz.jei.api.recipe.IRecipeCategory
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.compat.jei;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.gui.IDrawableAnimated;
import mezz.jei.api.gui.IDrawableStatic;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IRecipeCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import xy177.farmersfuturedelight.compat.jei.FFDJeiRecipe;

public final class FFDJeiCategory
implements IRecipeCategory<FFDJeiRecipe> {
    final String name;
    private final IDrawable background;
    private final IDrawable icon;
    private final IDrawable slot;
    private final IDrawable arrow;
    private final IGuiHelper helper;
    private final IDrawableStatic progressTexture;
    private final IDrawableAnimated flame;

    FFDJeiCategory(IGuiHelper helper, String name, ItemStack machine) {
        int width;
        this.name = name;
        this.helper = helper;
        int n = "trades".equals(name) ? 180 : ("composting".equals(name) ? 120 : ("smithing".equals(name) ? 108 : (width = "loom".equals(name) || "professions".equals(name) ? 144 : 82)));
        int height = "trades".equals(name) ? 118 : ("professions".equals(name) ? 60 : ("composting".equals(name) ? 18 : ("smithing".equals(name) ? 28 : ("stonecutting".equals(name) ? 34 : ("campfire_cooking".equals(name) ? 44 : ("loom".equals(name) ? 60 : 54))))));
        this.background = helper.createBlankDrawable(width, height);
        this.icon = helper.createDrawableIngredient((Object)machine);
        this.slot = helper.getSlotDrawable();
        ResourceLocation furnace = new ResourceLocation("minecraft", "textures/gui/container/furnace.png");
        this.arrow = helper.createDrawable(furnace, 79, 34, 24, 17);
        this.progressTexture = helper.createDrawable(furnace, 176, 14, 24, 17);
        this.flame = helper.createAnimatedDrawable(helper.createDrawable(furnace, 176, 0, 14, 14), 300, IDrawableAnimated.StartDirection.TOP, true);
    }

    public String getUid() {
        return "farmers_future_delight:" + this.name;
    }

    public String getTitle() {
        return I18n.func_135052_a((String)("jei.farmers_future_delight." + this.name.toLowerCase(Locale.ROOT)), (Object[])new Object[0]);
    }

    public String getModName() {
        return "Farmer's Future Delight";
    }

    public IDrawable getBackground() {
        return this.background;
    }

    public IDrawable getIcon() {
        return this.icon;
    }

    private boolean isCooking() {
        return "smoking".equals(this.name) || "blasting".equals(this.name) || "campfire_cooking".equals(this.name);
    }

    public void drawExtras(Minecraft minecraft) {
        if (!("trades".equals(this.name) || "composting".equals(this.name) || "professions".equals(this.name))) {
            int arrowX;
            int n = "smithing".equals(this.name) ? 60 : (arrowX = "loom".equals(this.name) ? 53 : 26);
            int arrowY = "smithing".equals(this.name) ? 6 : ("campfire_cooking".equals(this.name) ? 7 : ("stonecutting".equals(this.name) ? 9 : ("loom".equals(this.name) ? 23 : 17)));
            this.arrow.draw(minecraft, arrowX, arrowY);
            if (this.isCooking()) {
                this.flame.draw(minecraft, 1, "campfire_cooking".equals(this.name) ? 28 : 20);
                if (!"campfire_cooking".equals(this.name)) {
                    this.slot.draw(minecraft, 0, 36);
                }
            }
        }
    }

    public void setRecipe(IRecipeLayout layout, FFDJeiRecipe recipe, IIngredients ingredients) {
        int y;
        int index;
        if ("trades".equals(this.name)) {
            recipe.tradeArrow = this.arrow;
        }
        if (this.isCooking() && recipe.cookingProgress == null) {
            recipe.cookingProgress = this.helper.createAnimatedDrawable(this.progressTexture, Math.max(1, recipe.processingTime), IDrawableAnimated.StartDirection.LEFT, false);
        }
        IGuiItemStackGroup stacks = layout.getItemStacks();
        ArrayList<ItemStack> focusedBases = new ArrayList<ItemStack>();
        ArrayList<ItemStack> focusedOutputs = new ArrayList<ItemStack>();
        if (recipe.armorTrim && layout.getFocus() != null && layout.getFocus().getValue() instanceof ItemStack) {
            ItemStack focused = (ItemStack)layout.getFocus().getValue();
            for (index = 0; index < recipe.inputs.get(1).size(); ++index) {
                ItemStack base = recipe.inputs.get(1).get(index);
                if (base.func_77973_b() != focused.func_77973_b()) continue;
                focusedBases.add(base);
                focusedOutputs.add(recipe.outputs.get(0).get(index));
            }
        }
        int inputCount = recipe.inputs.size();
        for (index = 0; index < inputCount; ++index) {
            int x;
            if ("trades".equals(this.name)) {
                boolean header;
                boolean bl = header = recipe.headerStart >= 0 && index >= recipe.headerStart;
                x = header ? 4 + (index - recipe.headerStart) * 20 : (index % 2 == 0 ? 4 : 29);
                y = header ? 0 : 22 + index / 2 * 23;
            } else if ("smithing".equals(this.name)) {
                x = index * 18;
                y = 5;
            } else {
                int n = x = "loom".equals(this.name) ? 15 : 0;
                y = "loom".equals(this.name) ? 20 : ("campfire_cooking".equals(this.name) || "stonecutting".equals(this.name) ? 8 : 0);
            }
            stacks.init(index, true, x, y);
            stacks.setBackground(index, this.slot);
            stacks.set(index, index == 1 && !focusedBases.isEmpty() ? focusedBases : (List)ingredients.getInputs(VanillaTypes.ITEM).get(index));
        }
        for (index = 0; index < recipe.outputs.size(); ++index) {
            int x;
            if ("loom".equals(this.name)) continue;
            int n = "trades".equals(this.name) ? 95 : ("professions".equals(this.name) ? 102 : (x = "smithing".equals(this.name) ? 90 : 60));
            y = "trades".equals(this.name) ? 22 + index * 23 : ("professions".equals(this.name) ? 29 : ("smithing".equals(this.name) ? 5 : ("campfire_cooking".equals(this.name) || "stonecutting".equals(this.name) ? 8 : 18)));
            stacks.init(inputCount + index, false, x, y);
            stacks.setBackground(inputCount + index, this.slot);
            stacks.set(inputCount + index, !focusedOutputs.isEmpty() ? focusedOutputs : (List)ingredients.getOutputs(VanillaTypes.ITEM).get(index));
        }
    }
}

