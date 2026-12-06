package mezz.jei.api.gui;

import mezz.jei.api.ingredients.IIngredients;

public interface IGuiIngredientGroup<T> {

    void set(IIngredients ingredients);

    void init(int slotIndex, boolean input, int xPosition, int yPosition);

    void setBackground(int slotIndex, IDrawable background);
}
