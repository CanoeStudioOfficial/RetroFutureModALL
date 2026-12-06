package mezz.jei.api;

public interface IModPlugin {

    default void registerCategories(mezz.jei.api.recipe.IRecipeCategoryRegistration registry) {
    }

    default void register(IModRegistry registry) {
    }

    default void onRuntimeAvailable(IJeiRuntime jeiRuntime) {
    }
}
