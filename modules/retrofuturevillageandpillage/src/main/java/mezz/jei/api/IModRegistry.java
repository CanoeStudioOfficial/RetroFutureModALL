package mezz.jei.api;

import java.util.Collection;

public interface IModRegistry {

    IJeiHelpers getJeiHelpers();

    void addRecipes(Collection<?> recipes, String recipeCategoryUid);

    void addRecipeCatalyst(Object catalystIngredient, String... recipeCategoryUids);

    <T> void addIngredientInfo(T ingredient, Class<? extends T> ingredientClass, String... descriptionKeys);
}
