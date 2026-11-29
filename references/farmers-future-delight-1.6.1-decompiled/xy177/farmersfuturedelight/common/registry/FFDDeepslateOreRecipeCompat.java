/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraftforge.fml.common.Loader
 *  net.minecraftforge.oredict.OreDictionary
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.registry;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.oredict.OreDictionary;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.common.registry.FFDDeepslateOreCompat;

final class FFDDeepslateOreRecipeCompat {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Deep Ore Recipe Compatibility");
    private static boolean registered;

    private FFDDeepslateOreRecipeCompat() {
    }

    static void register(List<FFDDeepslateOreCompat.RecipePair> pairs) {
        if (registered || pairs.isEmpty()) {
            return;
        }
        registered = true;
        if (Loader.isModLoaded((String)"mekanism")) {
            FFDDeepslateOreRecipeCompat.registerMekanism(pairs);
        }
        if (Loader.isModLoaded((String)"thermalexpansion")) {
            FFDDeepslateOreRecipeCompat.registerThermalExpansion(pairs);
        }
        if (Loader.isModLoaded((String)"immersiveengineering")) {
            FFDDeepslateOreRecipeCompat.registerImmersiveEngineering(pairs);
        }
        if (Loader.isModLoaded((String)"techreborn")) {
            FFDDeepslateOreRecipeCompat.registerTechReborn(pairs);
        }
    }

    private static void registerMekanism(List<FFDDeepslateOreCompat.RecipePair> pairs) {
        try {
            Class<?> recipeTypeClass = Class.forName("mekanism.common.recipe.RecipeHandler$Recipe");
            Object values = FFDDeepslateOreRecipeCompat.invokeStatic(recipeTypeClass, "values", new Object[0]);
            if (!(values instanceof Iterable)) {
                return;
            }
            for (Object recipeType : (Iterable)values) {
                Object mapValue = FFDDeepslateOreRecipeCompat.invoke(recipeType, "get", new Object[0]);
                if (!(mapValue instanceof Map)) continue;
                Map recipes = (Map)mapValue;
                ArrayList snapshot = new ArrayList(recipes.values());
                for (Object recipe : snapshot) {
                    for (FFDDeepslateOreCompat.RecipePair pair : pairs) {
                        Object copy = FFDDeepslateOreRecipeCompat.invoke(recipe, "copy", new Object[0]);
                        Object input = FFDDeepslateOreRecipeCompat.invoke(copy, "getInput", new Object[0]);
                        if (copy == null || input == null || !FFDDeepslateOreRecipeCompat.replaceItemStacks(input, pair.source(), pair.deep())) continue;
                        FFDDeepslateOreRecipeCompat.refreshMekanismInput(input);
                        if (recipes.containsKey(input)) continue;
                        FFDDeepslateOreRecipeCompat.invoke(recipeType, "put", copy);
                    }
                }
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("Mekanism deep-ore recipe compatibility was unavailable", ignored);
        }
    }

    private static void refreshMekanismInput(Object input) {
        if (!"mekanism.common.recipe.inputs.ItemStackInput".equals(input.getClass().getName())) {
            return;
        }
        try {
            Field hash = input.getClass().getDeclaredField("ingredientHash");
            hash.setAccessible(true);
            Object value = FFDDeepslateOreRecipeCompat.invoke(input, "hashIngredients", new Object[0]);
            if (value instanceof Integer) {
                hash.setInt(input, (Integer)value);
            }
            Field wild = input.getClass().getDeclaredField("wildVersion");
            wild.setAccessible(true);
            wild.set(input, null);
        }
        catch (ReflectiveOperationException reflectiveOperationException) {
            // empty catch block
        }
    }

    private static void registerThermalExpansion(List<FFDDeepslateOreCompat.RecipePair> pairs) {
        try {
            Class<?> furnace = Class.forName("cofh.thermalexpansion.util.managers.machine.FurnaceManager");
            Class<?> pulverizer = Class.forName("cofh.thermalexpansion.util.managers.machine.PulverizerManager");
            Class<?> smelter = Class.forName("cofh.thermalexpansion.util.managers.machine.SmelterManager");
            Class<?> crucible = Class.forName("cofh.thermalexpansion.util.managers.machine.CrucibleManager");
            for (FFDDeepslateOreCompat.RecipePair pair : pairs) {
                FFDDeepslateOreRecipeCompat.copyThermalFurnace(furnace, pair, false);
                FFDDeepslateOreRecipeCompat.copyThermalFurnace(furnace, pair, true);
                FFDDeepslateOreRecipeCompat.copyThermalPulverizer(pulverizer, pair);
                FFDDeepslateOreRecipeCompat.copyThermalSmelter(smelter, pair);
                FFDDeepslateOreRecipeCompat.copyThermalCrucible(crucible, pair);
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("Thermal Expansion deep-ore recipe compatibility was unavailable", ignored);
        }
    }

    private static void copyThermalFurnace(Class<?> manager, FFDDeepslateOreCompat.RecipePair pair, boolean pyrolysis) {
        ItemStack source = pair.source();
        ItemStack deep = pair.deep();
        Object recipe = FFDDeepslateOreRecipeCompat.invokeStatic(manager, "getRecipe", source, pyrolysis);
        if (recipe == null || FFDDeepslateOreRecipeCompat.isTrue(FFDDeepslateOreRecipeCompat.invokeStatic(manager, "recipeExists", deep, pyrolysis))) {
            return;
        }
        ItemStack input = FFDDeepslateOreRecipeCompat.stack(FFDDeepslateOreRecipeCompat.invoke(recipe, "getInput", new Object[0]));
        ItemStack output = FFDDeepslateOreRecipeCompat.stack(FFDDeepslateOreRecipeCompat.invoke(recipe, "getOutput", new Object[0]));
        if (input.func_190926_b() || output.func_190926_b()) {
            return;
        }
        deep.func_190920_e(input.func_190916_E());
        int energy = FFDDeepslateOreRecipeCompat.integer(FFDDeepslateOreRecipeCompat.invoke(recipe, "getEnergy", new Object[0]));
        if (pyrolysis) {
            FFDDeepslateOreRecipeCompat.invokeStatic(manager, "addRecipePyrolysis", energy, deep, output, FFDDeepslateOreRecipeCompat.integer(FFDDeepslateOreRecipeCompat.invoke(recipe, "getCreosote", new Object[0])));
        } else {
            FFDDeepslateOreRecipeCompat.invokeStatic(manager, "addRecipe", energy, deep, output);
        }
    }

    private static void copyThermalPulverizer(Class<?> manager, FFDDeepslateOreCompat.RecipePair pair) {
        ItemStack source = pair.source();
        ItemStack deep = pair.deep();
        Object recipe = FFDDeepslateOreRecipeCompat.invokeStatic(manager, "getRecipe", source);
        if (recipe == null || FFDDeepslateOreRecipeCompat.isTrue(FFDDeepslateOreRecipeCompat.invokeStatic(manager, "recipeExists", deep))) {
            return;
        }
        ItemStack input = FFDDeepslateOreRecipeCompat.stack(FFDDeepslateOreRecipeCompat.invoke(recipe, "getInput", new Object[0]));
        ItemStack primary = FFDDeepslateOreRecipeCompat.stack(FFDDeepslateOreRecipeCompat.invoke(recipe, "getPrimaryOutput", new Object[0]));
        ItemStack secondary = FFDDeepslateOreRecipeCompat.stack(FFDDeepslateOreRecipeCompat.invoke(recipe, "getSecondaryOutput", new Object[0]));
        if (input.func_190926_b() || primary.func_190926_b()) {
            return;
        }
        deep.func_190920_e(input.func_190916_E());
        FFDDeepslateOreRecipeCompat.invokeStatic(manager, "addRecipe", FFDDeepslateOreRecipeCompat.integer(FFDDeepslateOreRecipeCompat.invoke(recipe, "getEnergy", new Object[0])), deep, primary, secondary, FFDDeepslateOreRecipeCompat.integer(FFDDeepslateOreRecipeCompat.invoke(recipe, "getSecondaryOutputChance", new Object[0])));
    }

    private static void copyThermalSmelter(Class<?> manager, FFDDeepslateOreCompat.RecipePair pair) {
        Object recipes = FFDDeepslateOreRecipeCompat.invokeStatic(manager, "getRecipeList", new Object[0]);
        if (recipes == null || !recipes.getClass().isArray()) {
            return;
        }
        int length = Array.getLength(recipes);
        for (int index = 0; index < length; ++index) {
            ItemStack newSecondary;
            Object recipe = Array.get(recipes, index);
            ItemStack primaryInput = FFDDeepslateOreRecipeCompat.stack(FFDDeepslateOreRecipeCompat.invoke(recipe, "getPrimaryInput", new Object[0]));
            ItemStack secondaryInput = FFDDeepslateOreRecipeCompat.stack(FFDDeepslateOreRecipeCompat.invoke(recipe, "getSecondaryInput", new Object[0]));
            boolean replacePrimary = FFDDeepslateOreRecipeCompat.matches(pair.source(), primaryInput);
            boolean replaceSecondary = FFDDeepslateOreRecipeCompat.matches(pair.source(), secondaryInput);
            if (!replacePrimary && !replaceSecondary) continue;
            ItemStack newPrimary = replacePrimary ? FFDDeepslateOreRecipeCompat.sized(pair.deep(), primaryInput.func_190916_E()) : primaryInput;
            ItemStack itemStack = newSecondary = replaceSecondary ? FFDDeepslateOreRecipeCompat.sized(pair.deep(), secondaryInput.func_190916_E()) : secondaryInput;
            if (FFDDeepslateOreRecipeCompat.isTrue(FFDDeepslateOreRecipeCompat.invokeStatic(manager, "recipeExists", newPrimary, newSecondary))) continue;
            FFDDeepslateOreRecipeCompat.invokeStatic(manager, "addRecipe", FFDDeepslateOreRecipeCompat.integer(FFDDeepslateOreRecipeCompat.invoke(recipe, "getEnergy", new Object[0])), newPrimary, newSecondary, FFDDeepslateOreRecipeCompat.stack(FFDDeepslateOreRecipeCompat.invoke(recipe, "getPrimaryOutput", new Object[0])), FFDDeepslateOreRecipeCompat.stack(FFDDeepslateOreRecipeCompat.invoke(recipe, "getSecondaryOutput", new Object[0])), FFDDeepslateOreRecipeCompat.integer(FFDDeepslateOreRecipeCompat.invoke(recipe, "getSecondaryOutputChance", new Object[0])));
        }
    }

    private static void copyThermalCrucible(Class<?> manager, FFDDeepslateOreCompat.RecipePair pair) {
        ItemStack source = pair.source();
        ItemStack deep = pair.deep();
        Object recipe = FFDDeepslateOreRecipeCompat.invokeStatic(manager, "getRecipe", source);
        if (recipe == null || FFDDeepslateOreRecipeCompat.isTrue(FFDDeepslateOreRecipeCompat.invokeStatic(manager, "recipeExists", deep))) {
            return;
        }
        ItemStack input = FFDDeepslateOreRecipeCompat.stack(FFDDeepslateOreRecipeCompat.invoke(recipe, "getInput", new Object[0]));
        Object output = FFDDeepslateOreRecipeCompat.invoke(recipe, "getOutput", new Object[0]);
        if (input.func_190926_b() || output == null) {
            return;
        }
        deep.func_190920_e(input.func_190916_E());
        FFDDeepslateOreRecipeCompat.invokeStatic(manager, "addRecipe", FFDDeepslateOreRecipeCompat.integer(FFDDeepslateOreRecipeCompat.invoke(recipe, "getEnergy", new Object[0])), deep, FFDDeepslateOreRecipeCompat.copy(output));
    }

    private static void registerImmersiveEngineering(List<FFDDeepslateOreCompat.RecipePair> pairs) {
        try {
            Class<?> crusher = Class.forName("blusunrize.immersiveengineering.api.crafting.CrusherRecipe");
            for (FFDDeepslateOreCompat.RecipePair pair : pairs) {
                ItemStack source = pair.source();
                ItemStack deep = pair.deep();
                Object recipe = FFDDeepslateOreRecipeCompat.invokeStatic(crusher, "findRecipe", source);
                if (recipe == null || FFDDeepslateOreRecipeCompat.invokeStatic(crusher, "findRecipe", deep) != null) continue;
                Object input = FFDDeepslateOreRecipeCompat.field(recipe, "input");
                int inputSize = FFDDeepslateOreRecipeCompat.integer(FFDDeepslateOreRecipeCompat.field(input, "inputSize"));
                ItemStack output = FFDDeepslateOreRecipeCompat.stack(FFDDeepslateOreRecipeCompat.field(recipe, "output"));
                if (inputSize <= 0 || output.func_190926_b()) continue;
                deep.func_190920_e(inputSize);
                Object added = FFDDeepslateOreRecipeCompat.invokeStatic(crusher, "addRecipe", output, deep, FFDDeepslateOreRecipeCompat.integer(FFDDeepslateOreRecipeCompat.invoke(recipe, "getTotalProcessEnergy", new Object[0])));
                ItemStack[] secondary = FFDDeepslateOreRecipeCompat.itemStackArray(FFDDeepslateOreRecipeCompat.field(recipe, "secondaryOutput"));
                float[] chances = FFDDeepslateOreRecipeCompat.floatArray(FFDDeepslateOreRecipeCompat.field(recipe, "secondaryChance"));
                if (added == null || secondary.length != chances.length || secondary.length <= 0) continue;
                Object[] values = new Object[secondary.length * 2];
                for (int index = 0; index < secondary.length; ++index) {
                    values[index * 2] = secondary[index].func_77946_l();
                    values[index * 2 + 1] = Float.valueOf(chances[index]);
                }
                FFDDeepslateOreRecipeCompat.invoke(added, "addToSecondaryOutput", new Object[]{values});
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("Immersive Engineering deep-ore recipe compatibility was unavailable", ignored);
        }
    }

    private static void registerTechReborn(List<FFDDeepslateOreCompat.RecipePair> pairs) {
        FFDDeepslateOreRecipeCompat.registerTechRebornGrinder(pairs);
        FFDDeepslateOreRecipeCompat.registerTechRebornIndustrialGrinder(pairs);
    }

    private static void registerTechRebornGrinder(List<FFDDeepslateOreCompat.RecipePair> pairs) {
        try {
            Class<?> recipesClass = Class.forName("techreborn.api.recipe.Recipes");
            Object handler = FFDDeepslateOreRecipeCompat.staticField(recipesClass, "grinder");
            Object recipesValue = FFDDeepslateOreRecipeCompat.invoke(handler, "getRecipes", new Object[0]);
            if (!(recipesValue instanceof Collection)) {
                return;
            }
            ArrayList recipes = new ArrayList((Collection)recipesValue);
            Class<?> itemInput = Class.forName("reborncore.api.praescriptum.ingredients.input.ItemStackInputIngredient");
            for (Object recipe : recipes) {
                for (FFDDeepslateOreCompat.RecipePair pair : pairs) {
                    Object fluidOutputs;
                    List<Object> inputs = FFDDeepslateOreRecipeCompat.copyTechRebornInputs(recipe, pair, itemInput);
                    if (inputs == null || FFDDeepslateOreRecipeCompat.invoke(handler, "getRecipe", inputs) != null) continue;
                    Object copy = FFDDeepslateOreRecipeCompat.invoke(handler, "createRecipe", new Object[0]);
                    FFDDeepslateOreRecipeCompat.invoke(copy, "withInput", inputs);
                    Object itemOutputs = FFDDeepslateOreRecipeCompat.invoke(recipe, "getItemOutputs", new Object[0]);
                    if (itemOutputs != null && itemOutputs.getClass().isArray()) {
                        for (int index = 0; index < Array.getLength(itemOutputs); ++index) {
                            FFDDeepslateOreRecipeCompat.invoke(copy, "withOutput", FFDDeepslateOreRecipeCompat.stack(Array.get(itemOutputs, index)));
                        }
                    }
                    if ((fluidOutputs = FFDDeepslateOreRecipeCompat.invoke(recipe, "getFluidOutputs", new Object[0])) != null && fluidOutputs.getClass().isArray()) {
                        for (int index = 0; index < Array.getLength(fluidOutputs); ++index) {
                            FFDDeepslateOreRecipeCompat.invoke(copy, "withOutput", FFDDeepslateOreRecipeCompat.copy(Array.get(fluidOutputs, index)));
                        }
                    }
                    FFDDeepslateOreRecipeCompat.invoke(copy, "withEnergyCostPerTick", FFDDeepslateOreRecipeCompat.integer(FFDDeepslateOreRecipeCompat.invoke(recipe, "getEnergyCostPerTick", new Object[0])));
                    FFDDeepslateOreRecipeCompat.invoke(copy, "withOperationDuration", FFDDeepslateOreRecipeCompat.integer(FFDDeepslateOreRecipeCompat.invoke(recipe, "getOperationDuration", new Object[0])));
                    Object metadata = FFDDeepslateOreRecipeCompat.invoke(recipe, "getMetadata", new Object[0]);
                    if (metadata instanceof NBTTagCompound) {
                        FFDDeepslateOreRecipeCompat.invoke(copy, "withMetadata", ((NBTTagCompound)metadata).func_74737_b());
                    }
                    FFDDeepslateOreRecipeCompat.invoke(copy, "withNBT", FFDDeepslateOreRecipeCompat.isTrue(FFDDeepslateOreRecipeCompat.invoke(recipe, "shouldUseNBT", new Object[0])));
                    FFDDeepslateOreRecipeCompat.invoke(handler, "addRecipe", copy, false);
                }
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("Tech Reborn grinder deep-ore compatibility was unavailable", ignored);
        }
    }

    private static List<Object> copyTechRebornInputs(Object recipe, FFDDeepslateOreCompat.RecipePair pair, Class<?> itemInput) {
        Object value = FFDDeepslateOreRecipeCompat.invoke(recipe, "getInputIngredients", new Object[0]);
        if (!(value instanceof Collection)) {
            return null;
        }
        ArrayList<Object> inputs = new ArrayList<Object>();
        boolean replaced = false;
        for (Object ingredient : (Collection)value) {
            Object unspecific = FFDDeepslateOreRecipeCompat.invoke(ingredient, "getUnspecific", new Object[0]);
            if (unspecific instanceof ItemStack && FFDDeepslateOreRecipeCompat.matches(pair.source(), (ItemStack)unspecific)) {
                ItemStack deep = FFDDeepslateOreRecipeCompat.sized(pair.deep(), ((ItemStack)unspecific).func_190916_E());
                Object replacement = FFDDeepslateOreRecipeCompat.invokeStatic(itemInput, "copyOf", deep, FFDDeepslateOreRecipeCompat.isTrue(FFDDeepslateOreRecipeCompat.invoke(ingredient, "isConsumable", new Object[0])));
                if (replacement == null) {
                    return null;
                }
                inputs.add(replacement);
                replaced = true;
                continue;
            }
            inputs.add(FFDDeepslateOreRecipeCompat.invoke(ingredient, "copy", new Object[0]));
        }
        return replaced ? inputs : null;
    }

    private static void registerTechRebornIndustrialGrinder(List<FFDDeepslateOreCompat.RecipePair> pairs) {
        try {
            Class<?> handler = Class.forName("reborncore.api.recipe.RecipeHandler");
            Object listValue = FFDDeepslateOreRecipeCompat.staticField(handler, "recipeList");
            if (!(listValue instanceof List)) {
                return;
            }
            List liveRecipes = (List)listValue;
            ArrayList snapshot = new ArrayList(liveRecipes);
            for (Object recipe : snapshot) {
                if (!"IndustrialGrinder".equals(String.valueOf(FFDDeepslateOreRecipeCompat.invoke(recipe, "getUserFreindlyName", new Object[0])))) continue;
                for (FFDDeepslateOreCompat.RecipePair pair : pairs) {
                    Object copy;
                    List<Object> inputs;
                    Object inputsValue = FFDDeepslateOreRecipeCompat.invoke(recipe, "getInputs", new Object[0]);
                    if (!(inputsValue instanceof List) || (inputs = FFDDeepslateOreRecipeCompat.replaceTechRebornLegacyInputs((List)inputsValue, pair)) == null || FFDDeepslateOreRecipeCompat.containsLegacyRecipe(liveRecipes, recipe, inputs) || (copy = FFDDeepslateOreRecipeCompat.invoke(recipe, "clone", new Object[0])) == null || !FFDDeepslateOreRecipeCompat.setField(copy, "inputs", new ArrayList<Object>(inputs))) continue;
                    FFDDeepslateOreRecipeCompat.invokeStatic(handler, "addRecipe", copy);
                }
            }
        }
        catch (Throwable ignored) {
            LOGGER.debug("Tech Reborn industrial grinder deep-ore compatibility was unavailable", ignored);
        }
    }

    private static List<Object> replaceTechRebornLegacyInputs(List<?> inputs, FFDDeepslateOreCompat.RecipePair pair) {
        ArrayList<Object> result = new ArrayList<Object>();
        boolean replaced = false;
        for (Object input : inputs) {
            if (input instanceof ItemStack && FFDDeepslateOreRecipeCompat.matches(pair.source(), (ItemStack)input)) {
                result.add(FFDDeepslateOreRecipeCompat.sized(pair.deep(), ((ItemStack)input).func_190916_E()));
                replaced = true;
                continue;
            }
            if (input instanceof ItemStack) {
                result.add(((ItemStack)input).func_77946_l());
                continue;
            }
            result.add(input);
        }
        return replaced ? result : null;
    }

    private static boolean containsLegacyRecipe(List<?> recipes, Object template, List<Object> inputs) {
        String name = String.valueOf(FFDDeepslateOreRecipeCompat.invoke(template, "getRecipeName", new Object[0]));
        for (Object recipe : recipes) {
            Object value;
            if (!name.equals(String.valueOf(FFDDeepslateOreRecipeCompat.invoke(recipe, "getRecipeName", new Object[0]))) || !((value = FFDDeepslateOreRecipeCompat.invoke(recipe, "getInputs", new Object[0])) instanceof List) || !FFDDeepslateOreRecipeCompat.sameInputs((List)value, inputs)) continue;
            return true;
        }
        return false;
    }

    private static boolean sameInputs(List<?> left, List<?> right) {
        if (left.size() != right.size()) {
            return false;
        }
        for (int index = 0; index < left.size(); ++index) {
            ItemStack b;
            ItemStack a;
            Object first = left.get(index);
            Object second = right.get(index);
            if (!(first instanceof ItemStack && second instanceof ItemStack ? !ItemStack.func_179545_c((ItemStack)(a = (ItemStack)first), (ItemStack)(b = (ItemStack)second)) || !ItemStack.func_77970_a((ItemStack)a, (ItemStack)b) || a.func_190916_E() != b.func_190916_E() : (first == null ? second != null : !first.equals(second)))) continue;
            return false;
        }
        return true;
    }

    private static boolean replaceItemStacks(Object input, ItemStack source, ItemStack deep) {
        boolean replaced = false;
        for (Class<?> type = input.getClass(); type != null; type = type.getSuperclass()) {
            for (Field field : type.getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers()) || !ItemStack.class.isAssignableFrom(field.getType())) continue;
                try {
                    field.setAccessible(true);
                    Object value = field.get(input);
                    if (!(value instanceof ItemStack) || !FFDDeepslateOreRecipeCompat.matches(source, (ItemStack)value)) continue;
                    field.set(input, FFDDeepslateOreRecipeCompat.sized(deep, ((ItemStack)value).func_190916_E()));
                    replaced = true;
                }
                catch (ReflectiveOperationException reflectiveOperationException) {
                    // empty catch block
                }
            }
        }
        return replaced;
    }

    private static boolean matches(ItemStack source, ItemStack candidate) {
        return !source.func_190926_b() && !candidate.func_190926_b() && (OreDictionary.itemMatches((ItemStack)source, (ItemStack)candidate, (boolean)false) || OreDictionary.itemMatches((ItemStack)candidate, (ItemStack)source, (boolean)false)) && ItemStack.func_77970_a((ItemStack)source, (ItemStack)candidate);
    }

    private static ItemStack sized(ItemStack stack, int count) {
        ItemStack copy = stack.func_77946_l();
        copy.func_190920_e(count);
        return copy;
    }

    private static ItemStack stack(Object value) {
        return value instanceof ItemStack ? ((ItemStack)value).func_77946_l() : ItemStack.field_190927_a;
    }

    private static ItemStack[] itemStackArray(Object value) {
        if (!(value instanceof ItemStack[])) {
            return new ItemStack[0];
        }
        ItemStack[] source = (ItemStack[])value;
        ItemStack[] copy = new ItemStack[source.length];
        for (int index = 0; index < source.length; ++index) {
            copy[index] = source[index].func_77946_l();
        }
        return copy;
    }

    private static float[] floatArray(Object value) {
        return value instanceof float[] ? (float[])((float[])value).clone() : new float[]{};
    }

    private static int integer(Object value) {
        return value instanceof Number ? ((Number)value).intValue() : 0;
    }

    private static boolean isTrue(Object value) {
        return Boolean.TRUE.equals(value);
    }

    private static Object copy(Object value) {
        return FFDDeepslateOreRecipeCompat.invoke(value, "copy", new Object[0]);
    }

    private static Object staticField(Class<?> type, String name) throws ReflectiveOperationException {
        Field field = type.getField(name);
        return field.get(null);
    }

    private static Object field(Object target, String name) {
        if (target == null) {
            return null;
        }
        for (Class<?> type = target.getClass(); type != null; type = type.getSuperclass()) {
            try {
                Field field = type.getDeclaredField(name);
                field.setAccessible(true);
                return field.get(target);
            }
            catch (ReflectiveOperationException reflectiveOperationException) {
                continue;
            }
        }
        return null;
    }

    private static boolean setField(Object target, String name, Object value) {
        if (target == null) {
            return false;
        }
        for (Class<?> type = target.getClass(); type != null; type = type.getSuperclass()) {
            try {
                Field field = type.getDeclaredField(name);
                field.setAccessible(true);
                field.set(target, value);
                return true;
            }
            catch (ReflectiveOperationException reflectiveOperationException) {
                continue;
            }
        }
        return false;
    }

    private static Object invokeStatic(Class<?> type, String name, Object ... args) {
        return FFDDeepslateOreRecipeCompat.invokeMethod(null, type, name, args);
    }

    private static Object invoke(Object target, String name, Object ... args) {
        return target == null ? null : FFDDeepslateOreRecipeCompat.invokeMethod(target, target.getClass(), name, args);
    }

    private static Object invokeMethod(Object target, Class<?> type, String name, Object[] args) {
        for (Class<?> current = type; current != null; current = current.getSuperclass()) {
            for (Method method : current.getDeclaredMethods()) {
                if (!method.getName().equals(name) || Modifier.isStatic(method.getModifiers()) != (target == null) || method.getParameterTypes().length != args.length || !FFDDeepslateOreRecipeCompat.matches(method.getParameterTypes(), args)) continue;
                try {
                    method.setAccessible(true);
                    return method.invoke(target, args);
                }
                catch (ReflectiveOperationException ignored) {
                    return null;
                }
            }
        }
        return null;
    }

    private static boolean matches(Class<?>[] parameterTypes, Object[] args) {
        for (int index = 0; index < parameterTypes.length; ++index) {
            if (args[index] == null) continue;
            Class<?> parameter = parameterTypes[index];
            if (parameter.isPrimitive()) {
                parameter = FFDDeepslateOreRecipeCompat.wrapper(parameter);
            }
            if (parameter.isInstance(args[index])) continue;
            return false;
        }
        return true;
    }

    private static Class<?> wrapper(Class<?> primitive) {
        if (primitive == Integer.TYPE) {
            return Integer.class;
        }
        if (primitive == Boolean.TYPE) {
            return Boolean.class;
        }
        if (primitive == Float.TYPE) {
            return Float.class;
        }
        if (primitive == Double.TYPE) {
            return Double.class;
        }
        if (primitive == Long.TYPE) {
            return Long.class;
        }
        if (primitive == Short.TYPE) {
            return Short.class;
        }
        if (primitive == Byte.TYPE) {
            return Byte.class;
        }
        if (primitive == Character.TYPE) {
            return Character.class;
        }
        return primitive;
    }
}

