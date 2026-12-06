package mezz.jei.api.ingredients;

public interface IIngredientBlacklist {

    <V> void addIngredientToBlacklist(V ingredient);
}
