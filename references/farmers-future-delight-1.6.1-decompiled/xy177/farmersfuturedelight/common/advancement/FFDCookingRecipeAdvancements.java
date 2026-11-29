/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  javax.annotation.Nullable
 *  net.minecraft.advancements.Advancement$Builder
 *  net.minecraft.advancements.AdvancementList
 *  net.minecraft.advancements.AdvancementManager
 *  net.minecraft.advancements.CriteriaTriggers
 *  net.minecraft.advancements.critereon.ItemPredicate
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.inventory.InventoryCrafting
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.CraftingManager
 *  net.minecraft.item.crafting.IRecipe
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 *  net.minecraftforge.advancements.critereon.ItemPredicates
 */
package xy177.farmersfuturedelight.common.advancement;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementList;
import net.minecraft.advancements.AdvancementManager;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.advancements.critereon.ItemPredicates;
import xy177.farmersfuturedelight.api.WorkstationRecipes;
import xy177.farmersfuturedelight.common.registry.FFDCookingRecipeBook;

public final class FFDCookingRecipeAdvancements {
    private static final Map<WorkstationRecipes.Type, Map<ResourceLocation, RecipeToken>> TOKENS = new ConcurrentHashMap<WorkstationRecipes.Type, Map<ResourceLocation, RecipeToken>>();
    private static final Map<ResourceLocation, RecipeToken> REFERENCES = new ConcurrentHashMap<ResourceLocation, RecipeToken>();
    private static Set<ResourceLocation> defaults = Collections.emptySet();
    private static final ResourceLocation INGREDIENT = new ResourceLocation("farmers_future_delight", "cooking_ingredient");

    private FFDCookingRecipeAdvancements() {
    }

    public static void init() {
        ItemPredicates.register((ResourceLocation)INGREDIENT, json -> {
            final WorkstationRecipes.Type type = WorkstationRecipes.Type.valueOf(json.get("cookingType").getAsString());
            final ResourceLocation recipe = new ResourceLocation(json.get("recipe").getAsString());
            if (!FFDCookingRecipeBook.COOKING_TYPES.contains((Object)type)) {
                throw new IllegalArgumentException("Unsupported cooking recipe type " + (Object)((Object)type));
            }
            return new ItemPredicate(){

                public boolean func_192493_a(ItemStack stack) {
                    WorkstationRecipes.Recipe current = WorkstationRecipes.get(type, recipe);
                    return current != null && !stack.func_190926_b() && current.getIngredients().get(0).apply(stack);
                }
            };
        });
    }

    public static ResourceLocation defaultAdvancement(WorkstationRecipes.Type type, ResourceLocation recipe) {
        return new ResourceLocation("farmers_future_delight", "recipes/" + type.name().toLowerCase(Locale.ROOT) + "/" + recipe.func_110624_b() + "/" + recipe.func_110623_a());
    }

    public static boolean hasDefault(WorkstationRecipes.Type type, ResourceLocation recipe) {
        return defaults.contains(FFDCookingRecipeAdvancements.defaultAdvancement(type, recipe));
    }

    public static void loadAdvancements(AdvancementList list, Map<ResourceLocation, Advancement.Builder> builders) {
        HashSet<ResourceLocation> present = new HashSet<ResourceLocation>();
        for (WorkstationRecipes.Type type : FFDCookingRecipeBook.COOKING_TYPES) {
            for (WorkstationRecipes.Recipe recipe : WorkstationRecipes.getRecipes(type)) {
                ResourceLocation id = FFDCookingRecipeAdvancements.defaultAdvancement(type, recipe.getId());
                present.add(id);
                if (builders.containsKey(id)) continue;
                JsonObject json = new JsonObject();
                json.addProperty("parent", "minecraft:recipes/root");
                JsonObject criteria = new JsonObject();
                JsonObject input = new JsonObject();
                input.addProperty("trigger", "minecraft:inventory_changed");
                JsonObject conditions = new JsonObject();
                JsonArray items = new JsonArray();
                JsonObject ingredient = new JsonObject();
                ingredient.addProperty("type", INGREDIENT.toString());
                ingredient.addProperty("cookingType", type.name());
                ingredient.addProperty("recipe", recipe.getId().toString());
                items.add((JsonElement)ingredient);
                conditions.add("items", (JsonElement)items);
                input.add("conditions", (JsonElement)conditions);
                criteria.add("has_input", (JsonElement)input);
                JsonObject unlocked = new JsonObject();
                unlocked.addProperty("trigger", "minecraft:recipe_unlocked");
                JsonObject reference = new JsonObject();
                String alias = FFDCookingRecipeAdvancements.token(type, recipe.getId()).name.toString();
                reference.addProperty("recipe", alias);
                unlocked.add("conditions", (JsonElement)reference);
                criteria.add("has_the_recipe", (JsonElement)unlocked);
                json.add("criteria", (JsonElement)criteria);
                JsonArray alternatives = new JsonArray();
                alternatives.add("has_input");
                alternatives.add("has_the_recipe");
                JsonArray requirements = new JsonArray();
                requirements.add((JsonElement)alternatives);
                json.add("requirements", (JsonElement)requirements);
                JsonObject rewards = new JsonObject();
                JsonArray recipes = new JsonArray();
                recipes.add(alias);
                rewards.add("recipes", (JsonElement)recipes);
                json.add("rewards", (JsonElement)rewards);
                builders.put(id, (Advancement.Builder)AdvancementManager.field_192783_b.fromJson((JsonElement)json, Advancement.Builder.class));
            }
        }
        defaults = Collections.unmodifiableSet(present);
        list.func_192083_a(builders);
    }

    @Nullable
    public static IRecipe resolveRecipe(ResourceLocation reference) {
        IRecipe crafting = CraftingManager.func_193373_a((ResourceLocation)reference);
        if (crafting != null) {
            return crafting;
        }
        RecipeToken token = FFDCookingRecipeAdvancements.resolveCookingRecipe(reference);
        if (token != null) {
            REFERENCES.put(reference, token);
        }
        return token;
    }

    @Nullable
    private static RecipeToken resolveCookingRecipe(ResourceLocation reference) {
        boolean blasting;
        if ("farmers_future_delight".equals(reference.func_110624_b()) && reference.func_110623_a().startsWith("cooking/")) {
            WorkstationRecipes.Type type;
            String[] parts = reference.func_110623_a().split("/", 4);
            if (parts.length != 4 || parts[2].isEmpty() || parts[3].isEmpty()) {
                return null;
            }
            if ("smoking".equals(parts[1])) {
                type = WorkstationRecipes.Type.SMOKING;
            } else if ("blasting".equals(parts[1])) {
                type = WorkstationRecipes.Type.BLASTING;
            } else {
                return null;
            }
            ResourceLocation recipe = new ResourceLocation(parts[2], parts[3]);
            return WorkstationRecipes.get(type, recipe) == null ? null : FFDCookingRecipeAdvancements.token(type, recipe);
        }
        boolean smoking = WorkstationRecipes.get(WorkstationRecipes.Type.SMOKING, reference) != null;
        boolean bl = blasting = WorkstationRecipes.get(WorkstationRecipes.Type.BLASTING, reference) != null;
        if (smoking == blasting) {
            return null;
        }
        return FFDCookingRecipeAdvancements.token(smoking ? WorkstationRecipes.Type.SMOKING : WorkstationRecipes.Type.BLASTING, reference);
    }

    private static RecipeToken token(WorkstationRecipes.Type type, ResourceLocation recipe) {
        return TOKENS.computeIfAbsent(type, ignored -> new ConcurrentHashMap()).computeIfAbsent(recipe, ignored -> new RecipeToken(type, recipe));
    }

    public static void unlockRecipes(EntityPlayerMP player, ResourceLocation[] recipes) {
        ArrayList<ResourceLocation> crafting = new ArrayList<ResourceLocation>();
        for (ResourceLocation reference : recipes) {
            if (CraftingManager.func_193373_a((ResourceLocation)reference) != null) {
                crafting.add(reference);
                continue;
            }
            RecipeToken token = REFERENCES.get(reference);
            if (token == null) {
                token = FFDCookingRecipeAdvancements.resolveCookingRecipe(reference);
            }
            if (token == null) {
                crafting.add(reference);
                continue;
            }
            FFDCookingRecipeAdvancements.unlockCraftingRecipes(player, crafting);
            FFDCookingRecipeBook.grant(player, token.type, token.recipe);
        }
        FFDCookingRecipeAdvancements.unlockCraftingRecipes(player, crafting);
    }

    private static void unlockCraftingRecipes(EntityPlayerMP player, List<ResourceLocation> recipes) {
        if (recipes.isEmpty()) {
            return;
        }
        player.func_193102_a(recipes.toArray(new ResourceLocation[recipes.size()]));
        recipes.clear();
    }

    public static void trigger(EntityPlayerMP player, WorkstationRecipes.Type type, ResourceLocation recipe) {
        CriteriaTriggers.field_192126_f.func_192225_a(player, (IRecipe)FFDCookingRecipeAdvancements.token(type, recipe));
    }

    private static final class RecipeToken
    implements IRecipe {
        private final WorkstationRecipes.Type type;
        private final ResourceLocation recipe;
        private final ResourceLocation name;

        private RecipeToken(WorkstationRecipes.Type type, ResourceLocation recipe) {
            this.type = type;
            this.recipe = recipe;
            this.name = new ResourceLocation("farmers_future_delight", "cooking/" + type.name().toLowerCase(Locale.ROOT) + "/" + recipe.func_110624_b() + "/" + recipe.func_110623_a());
        }

        public boolean func_77569_a(InventoryCrafting inventory, World world) {
            return false;
        }

        public ItemStack func_77572_b(InventoryCrafting inventory) {
            return ItemStack.field_190927_a;
        }

        public boolean func_194133_a(int width, int height) {
            return false;
        }

        public ItemStack func_77571_b() {
            return ItemStack.field_190927_a;
        }

        public boolean func_192399_d() {
            return true;
        }

        public IRecipe setRegistryName(ResourceLocation name) {
            throw new UnsupportedOperationException("Cooking advancement tokens cannot be registered or renamed");
        }

        public ResourceLocation getRegistryName() {
            return this.name;
        }

        public Class<IRecipe> getRegistryType() {
            return IRecipe.class;
        }
    }
}

