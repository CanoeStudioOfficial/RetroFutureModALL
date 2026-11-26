package com.canoestudio.retrofuturecore.common;

import java.lang.reflect.Method;
import java.util.List;

import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.fml.common.Loader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;

public final class RFCFutureMcRecipes {
    private static final Logger LOGGER = LogManager.getLogger("RetrofutureCore");
    private static final String FUTURE_MC = "futuremc";

    private RFCFutureMcRecipes() {
    }

    public static void register() {
        if (!Loader.isModLoaded(FUTURE_MC)) {
            return;
        }

        try {
            RecipeApi stonecutter = RecipeApi.open(
                    "thedarkcolour.futuremc.recipe.stonecutter.StonecutterRecipes");
            RecipeApi blastFurnace = RecipeApi.open(
                    "thedarkcolour.futuremc.recipe.furnace.BlastFurnaceRecipes");
            RecipeApi smoker = RecipeApi.open(
                    "thedarkcolour.futuremc.recipe.furnace.SmokerRecipes");
            int stonecutterRecipes = registerStonecutterRecipes(stonecutter);
            int blastFurnaceRecipes = registerBlastFurnaceRecipes(blastFurnace);
            int smokerRecipes = RFCItems.isKelpEnabled()
                    ? addIfLocalOutput(smoker, RFCItems.KELP, RFCItems.DRIED_KELP, 1) : 0;
            LOGGER.info("Registered {} Future MC stonecutter recipes, {} blast furnace recipes and {} smoker recipes",
                    stonecutterRecipes, blastFurnaceRecipes, smokerRecipes);
        } catch (ReflectiveOperationException | LinkageError | RuntimeException exception) {
            LOGGER.warn("Could not register optional Future MC recipes", exception);
        }
    }

    private static int registerStonecutterRecipes(RecipeApi api)
            throws ReflectiveOperationException {
        int added = 0;
        if (RFCItems.isPrismarineDecorEnabled()) {
            for (int index = 0; index < RFCItems.PRISMARINE_STAIR_ITEMS.length; index++) {
                ItemStack input = new ItemStack(Blocks.PRISMARINE, 1, index);
                if (RFCItems.isItemRegistered(RFCItems.PRISMARINE_STAIR_ITEMS[index])) {
                    added += api.add(input, new ItemStack(RFCItems.PRISMARINE_STAIR_ITEMS[index]));
                }
                if (RFCItems.isItemRegistered(RFCItems.PRISMARINE_SLAB_ITEMS[index])) {
                    added += api.add(input, new ItemStack(RFCItems.PRISMARINE_SLAB_ITEMS[index], 2));
                }
            }
        }
        if (RFCItems.isDeepslateEnabled()) {
            Item[] blocks = {
                    RFCItems.COBBLED_DEEPSLATE,
                    RFCItems.POLISHED_DEEPSLATE,
                    RFCItems.DEEPSLATE_BRICKS,
                    RFCItems.DEEPSLATE_TILES
            };
            Item[] stairs = {
                    RFCItems.COBBLED_DEEPSLATE_STAIRS,
                    RFCItems.POLISHED_DEEPSLATE_STAIRS,
                    RFCItems.DEEPSLATE_BRICK_STAIRS,
                    RFCItems.DEEPSLATE_TILE_STAIRS
            };
            Item[] slabs = {
                    RFCItems.COBBLED_DEEPSLATE_SLAB,
                    RFCItems.POLISHED_DEEPSLATE_SLAB,
                    RFCItems.DEEPSLATE_BRICK_SLAB,
                    RFCItems.DEEPSLATE_TILE_SLAB
            };
            Item[] walls = {
                    RFCItems.COBBLED_DEEPSLATE_WALL,
                    RFCItems.POLISHED_DEEPSLATE_WALL,
                    RFCItems.DEEPSLATE_BRICK_WALL,
                    RFCItems.DEEPSLATE_TILE_WALL
            };

            added += addDeepslateConversions(api, RFCItems.DEEPSLATE, 0,
                    blocks, stairs, slabs, walls);
            added += addDeepslateConversions(api, RFCItems.COBBLED_DEEPSLATE, 0,
                    blocks, stairs, slabs, walls);
            added += addDeepslateConversions(api, RFCItems.POLISHED_DEEPSLATE, 1,
                    blocks, stairs, slabs, walls);
            added += addDeepslateConversions(api, RFCItems.DEEPSLATE_BRICKS, 2,
                    blocks, stairs, slabs, walls);
            added += addDeepslateConversions(api, RFCItems.DEEPSLATE_TILES, 3,
                    blocks, stairs, slabs, walls);
            added += addIfLocalOutput(api, RFCItems.DEEPSLATE,
                    RFCItems.CHISELED_DEEPSLATE, 1);
            added += addIfLocalOutput(api, RFCItems.COBBLED_DEEPSLATE,
                    RFCItems.CHISELED_DEEPSLATE, 1);
        }

        if (RFCItems.isCopperEnabled()) {
            added += addCopperConversions(api, RFCItems.COPPER_BLOCK_ITEMS,
                    RFCItems.CUT_COPPER_ITEMS, RFCItems.CUT_COPPER_STAIR_ITEMS,
                    RFCItems.CUT_COPPER_SLAB_ITEMS);
            added += addCopperConversions(api, RFCItems.WAXED_COPPER_BLOCK_ITEMS,
                    RFCItems.WAXED_CUT_COPPER_ITEMS, RFCItems.WAXED_CUT_COPPER_STAIR_ITEMS,
                    RFCItems.WAXED_CUT_COPPER_SLAB_ITEMS);
        }
        return added;
    }

    private static int addDeepslateConversions(RecipeApi api, Item input, int firstFamily,
                                                Item[] blocks, Item[] stairs,
                                                Item[] slabs, Item[] walls)
            throws ReflectiveOperationException {
        int added = 0;
        ItemStack inputStack = RFCItems.effectiveStack(input);
        if (inputStack.isEmpty()) {
            return 0;
        }
        for (int i = firstFamily; i < blocks.length; i++) {
            if (input != blocks[i] && RFCItems.isItemRegistered(blocks[i])) {
                added += api.add(inputStack, new ItemStack(blocks[i]));
            }
            if (RFCItems.isItemRegistered(stairs[i])) {
                added += api.add(inputStack, new ItemStack(stairs[i]));
            }
            if (RFCItems.isItemRegistered(slabs[i])) {
                added += api.add(inputStack, new ItemStack(slabs[i], 2));
            }
            if (RFCItems.isItemRegistered(walls[i])) {
                added += api.add(inputStack, new ItemStack(walls[i]));
            }
        }
        return added;
    }

    private static int addCopperConversions(RecipeApi api, Item[] blocks, Item[] cut,
                                             Item[] stairs, Item[] slabs)
            throws ReflectiveOperationException {
        int added = 0;
        for (int i = 0; i < blocks.length; i++) {
            ItemStack block = RFCItems.effectiveStack(blocks[i]);
            ItemStack cutBlock = RFCItems.effectiveStack(cut[i]);
            if (!block.isEmpty() && RFCItems.isItemRegistered(cut[i])) {
                added += api.add(block, new ItemStack(cut[i], 4));
            }
            if (!block.isEmpty() && RFCItems.isItemRegistered(stairs[i])) {
                added += api.add(block, new ItemStack(stairs[i], 4));
            }
            if (!block.isEmpty() && RFCItems.isItemRegistered(slabs[i])) {
                added += api.add(block, new ItemStack(slabs[i], 8));
            }
            if (!cutBlock.isEmpty() && RFCItems.isItemRegistered(stairs[i])) {
                added += api.add(cutBlock, new ItemStack(stairs[i]));
            }
            if (!cutBlock.isEmpty() && RFCItems.isItemRegistered(slabs[i])) {
                added += api.add(cutBlock, new ItemStack(slabs[i], 2));
            }
        }
        return added;
    }

    private static int registerBlastFurnaceRecipes(RecipeApi api)
            throws ReflectiveOperationException {
        int added = 0;
        if (RFCItems.isDeepslateEnabled()) {
            added += addEffectiveInput(api, RFCItems.DEEPSLATE_COAL_ORE,
                    new ItemStack(Items.COAL));
            added += addEffectiveInput(api, RFCItems.DEEPSLATE_IRON_ORE,
                    new ItemStack(Items.IRON_INGOT));
            added += addEffectiveInput(api, RFCItems.DEEPSLATE_GOLD_ORE,
                    new ItemStack(Items.GOLD_INGOT));
            added += addEffectiveInput(api, RFCItems.DEEPSLATE_REDSTONE_ORE,
                    new ItemStack(Items.REDSTONE));
            added += addEffectiveInput(api, RFCItems.DEEPSLATE_LAPIS_ORE,
                    new ItemStack(Items.DYE, 1, EnumDyeColor.BLUE.getDyeDamage()));
            added += addEffectiveInput(api, RFCItems.DEEPSLATE_DIAMOND_ORE,
                    new ItemStack(Items.DIAMOND));
            added += addEffectiveInput(api, RFCItems.DEEPSLATE_EMERALD_ORE,
                    new ItemStack(Items.EMERALD));
        }
        if (RFCItems.isRawOreEnabled()) {
            added += addEffectiveInput(api, RFCItems.RAW_IRON,
                    new ItemStack(Items.IRON_INGOT));
            added += addEffectiveInput(api, RFCItems.RAW_GOLD,
                    new ItemStack(Items.GOLD_INGOT));
        }
        if (RFCItems.isCopperEnabled() && RFCItems.isItemRegistered(RFCItems.COPPER_INGOT)) {
            ItemStack copperIngot = new ItemStack(RFCItems.COPPER_INGOT);
            added += addEffectiveInput(api, RFCItems.RAW_COPPER, copperIngot);
            added += addEffectiveInput(api, RFCItems.COPPER_ORE, copperIngot);
            if (RFCItems.isDeepslateEnabled()) {
                added += addEffectiveInput(api, RFCItems.DEEPSLATE_COPPER_ORE,
                        copperIngot);
            }
        }
        return added;
    }

    private static int addIfLocalOutput(RecipeApi api, Item input, Item output, int count)
            throws ReflectiveOperationException {
        if (!RFCItems.isItemRegistered(output)) {
            return 0;
        }
        return addEffectiveInput(api, input, new ItemStack(output, count));
    }

    private static int addEffectiveInput(RecipeApi api, Item input, ItemStack output)
            throws ReflectiveOperationException {
        ItemStack effectiveInput = RFCItems.effectiveStack(input);
        return effectiveInput.isEmpty() ? 0 : api.add(effectiveInput, output);
    }

    private static final class RecipeApi {
        private final Object instance;
        private final Method getRecipes;
        private final Method addRecipe;
        private final Method isSameRecipe;
        private final Method getOutput;

        private RecipeApi(Object instance, Method getRecipes, Method addRecipe,
                          Method isSameRecipe, Method getOutput) {
            this.instance = instance;
            this.getRecipes = getRecipes;
            this.addRecipe = addRecipe;
            this.isSameRecipe = isSameRecipe;
            this.getOutput = getOutput;
        }

        private static RecipeApi open(String recipeClassName) throws ReflectiveOperationException {
            Class<?> recipeClass = Class.forName(recipeClassName);
            Class<?> simpleRecipeClass = Class.forName("thedarkcolour.futuremc.recipe.SimpleRecipe");
            Object instance = recipeClass.getField("INSTANCE").get(null);
            return new RecipeApi(instance,
                    recipeClass.getMethod("getRecipes"),
                    recipeClass.getMethod("addRecipe", Ingredient.class, ItemStack.class),
                    simpleRecipeClass.getMethod("isSameRecipe", ItemStack.class, ItemStack.class),
                    simpleRecipeClass.getMethod("getOutput"));
        }

        private int add(ItemStack input, ItemStack output) throws ReflectiveOperationException {
            List<?> recipes = (List<?>) getRecipes.invoke(instance);
            for (Object recipe : recipes) {
                if (Boolean.TRUE.equals(isSameRecipe.invoke(recipe, input, output))) {
                    ItemStack existingOutput = (ItemStack) getOutput.invoke(recipe);
                    if (existingOutput.getCount() == output.getCount()) {
                        return 0;
                    }
                }
            }
            addRecipe.invoke(instance, Ingredient.fromStacks(input.copy()), output.copy());
            return 1;
        }
    }
}
