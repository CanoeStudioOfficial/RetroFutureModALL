/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.Ingredient
 *  net.minecraftforge.fml.common.Loader
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common;

import java.lang.reflect.Method;
import java.util.List;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.fml.common.Loader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public final class FFDFutureMcRecipes {
    private static final Logger LOGGER = LogManager.getLogger((String)"Farmer's Future Delight");
    private static final String FUTURE_MC = "futuremc";

    private FFDFutureMcRecipes() {
    }

    public static void register() {
        if (!Loader.isModLoaded((String)FUTURE_MC)) {
            return;
        }
        try {
            RecipeApi stonecutter = RecipeApi.open("thedarkcolour.futuremc.recipe.stonecutter.StonecutterRecipes");
            RecipeApi blastFurnace = RecipeApi.open("thedarkcolour.futuremc.recipe.furnace.BlastFurnaceRecipes");
            RecipeApi smoker = RecipeApi.open("thedarkcolour.futuremc.recipe.furnace.SmokerRecipes");
            int stonecutterRecipes = FFDFutureMcRecipes.registerStonecutterRecipes(stonecutter);
            int blastFurnaceRecipes = FFDFutureMcRecipes.registerBlastFurnaceRecipes(blastFurnace);
            int smokerRecipes = FFDItems.isKelpEnabled() ? FFDFutureMcRecipes.addIfLocalOutput(smoker, FFDItems.KELP, FFDItems.DRIED_KELP, 1) : 0;
            LOGGER.info("Registered {} Future MC stonecutter recipes, {} blast furnace recipes and {} smoker recipes", (Object)stonecutterRecipes, (Object)blastFurnaceRecipes, (Object)smokerRecipes);
        }
        catch (LinkageError | ReflectiveOperationException | RuntimeException exception) {
            LOGGER.warn("Could not register optional Future MC recipes", exception);
        }
    }

    private static int registerStonecutterRecipes(RecipeApi api) throws ReflectiveOperationException {
        int added = 0;
        if (FFDItems.isPrismarineDecorEnabled()) {
            for (int index = 0; index < FFDItems.PRISMARINE_STAIR_ITEMS.length; ++index) {
                ItemStack input = new ItemStack(Blocks.field_180397_cI, 1, index);
                if (FFDItems.isItemRegistered(FFDItems.PRISMARINE_STAIR_ITEMS[index])) {
                    added += api.add(input, new ItemStack(FFDItems.PRISMARINE_STAIR_ITEMS[index]));
                }
                if (!FFDItems.isItemRegistered(FFDItems.PRISMARINE_SLAB_ITEMS[index])) continue;
                added += api.add(input, new ItemStack(FFDItems.PRISMARINE_SLAB_ITEMS[index], 2));
            }
        }
        if (FFDItems.isDeepslateEnabled()) {
            Item[] blocks = new Item[]{FFDItems.COBBLED_DEEPSLATE, FFDItems.POLISHED_DEEPSLATE, FFDItems.DEEPSLATE_BRICKS, FFDItems.DEEPSLATE_TILES};
            Item[] stairs = new Item[]{FFDItems.COBBLED_DEEPSLATE_STAIRS, FFDItems.POLISHED_DEEPSLATE_STAIRS, FFDItems.DEEPSLATE_BRICK_STAIRS, FFDItems.DEEPSLATE_TILE_STAIRS};
            Item[] slabs = new Item[]{FFDItems.COBBLED_DEEPSLATE_SLAB, FFDItems.POLISHED_DEEPSLATE_SLAB, FFDItems.DEEPSLATE_BRICK_SLAB, FFDItems.DEEPSLATE_TILE_SLAB};
            Item[] walls = new Item[]{FFDItems.COBBLED_DEEPSLATE_WALL, FFDItems.POLISHED_DEEPSLATE_WALL, FFDItems.DEEPSLATE_BRICK_WALL, FFDItems.DEEPSLATE_TILE_WALL};
            added += FFDFutureMcRecipes.addDeepslateConversions(api, FFDItems.DEEPSLATE, 0, blocks, stairs, slabs, walls);
            added += FFDFutureMcRecipes.addDeepslateConversions(api, FFDItems.COBBLED_DEEPSLATE, 0, blocks, stairs, slabs, walls);
            added += FFDFutureMcRecipes.addDeepslateConversions(api, FFDItems.POLISHED_DEEPSLATE, 1, blocks, stairs, slabs, walls);
            added += FFDFutureMcRecipes.addDeepslateConversions(api, FFDItems.DEEPSLATE_BRICKS, 2, blocks, stairs, slabs, walls);
            added += FFDFutureMcRecipes.addDeepslateConversions(api, FFDItems.DEEPSLATE_TILES, 3, blocks, stairs, slabs, walls);
            added += FFDFutureMcRecipes.addIfLocalOutput(api, FFDItems.DEEPSLATE, FFDItems.CHISELED_DEEPSLATE, 1);
            added += FFDFutureMcRecipes.addIfLocalOutput(api, FFDItems.COBBLED_DEEPSLATE, FFDItems.CHISELED_DEEPSLATE, 1);
        }
        if (FFDItems.isCopperEnabled()) {
            added += FFDFutureMcRecipes.addCopperConversions(api, FFDItems.COPPER_BLOCK_ITEMS, FFDItems.CUT_COPPER_ITEMS, FFDItems.CUT_COPPER_STAIR_ITEMS, FFDItems.CUT_COPPER_SLAB_ITEMS);
            added += FFDFutureMcRecipes.addCopperConversions(api, FFDItems.WAXED_COPPER_BLOCK_ITEMS, FFDItems.WAXED_CUT_COPPER_ITEMS, FFDItems.WAXED_CUT_COPPER_STAIR_ITEMS, FFDItems.WAXED_CUT_COPPER_SLAB_ITEMS);
        }
        return added;
    }

    private static int addDeepslateConversions(RecipeApi api, Item input, int firstFamily, Item[] blocks, Item[] stairs, Item[] slabs, Item[] walls) throws ReflectiveOperationException {
        int added = 0;
        ItemStack inputStack = FFDItems.effectiveStack(input);
        if (inputStack.func_190926_b()) {
            return 0;
        }
        for (int i = firstFamily; i < blocks.length; ++i) {
            if (input != blocks[i] && FFDItems.isItemRegistered(blocks[i])) {
                added += api.add(inputStack, new ItemStack(blocks[i]));
            }
            if (FFDItems.isItemRegistered(stairs[i])) {
                added += api.add(inputStack, new ItemStack(stairs[i]));
            }
            if (FFDItems.isItemRegistered(slabs[i])) {
                added += api.add(inputStack, new ItemStack(slabs[i], 2));
            }
            if (!FFDItems.isItemRegistered(walls[i])) continue;
            added += api.add(inputStack, new ItemStack(walls[i]));
        }
        return added;
    }

    private static int addCopperConversions(RecipeApi api, Item[] blocks, Item[] cut, Item[] stairs, Item[] slabs) throws ReflectiveOperationException {
        int added = 0;
        for (int i = 0; i < blocks.length; ++i) {
            ItemStack block = FFDItems.effectiveStack(blocks[i]);
            ItemStack cutBlock = FFDItems.effectiveStack(cut[i]);
            if (!block.func_190926_b() && FFDItems.isItemRegistered(cut[i])) {
                added += api.add(block, new ItemStack(cut[i], 4));
            }
            if (!block.func_190926_b() && FFDItems.isItemRegistered(stairs[i])) {
                added += api.add(block, new ItemStack(stairs[i], 4));
            }
            if (!block.func_190926_b() && FFDItems.isItemRegistered(slabs[i])) {
                added += api.add(block, new ItemStack(slabs[i], 8));
            }
            if (!cutBlock.func_190926_b() && FFDItems.isItemRegistered(stairs[i])) {
                added += api.add(cutBlock, new ItemStack(stairs[i]));
            }
            if (cutBlock.func_190926_b() || !FFDItems.isItemRegistered(slabs[i])) continue;
            added += api.add(cutBlock, new ItemStack(slabs[i], 2));
        }
        return added;
    }

    private static int registerBlastFurnaceRecipes(RecipeApi api) throws ReflectiveOperationException {
        int added = 0;
        if (FFDItems.isDeepslateEnabled()) {
            added += FFDFutureMcRecipes.addEffectiveInput(api, FFDItems.DEEPSLATE_COAL_ORE, new ItemStack(Items.field_151044_h));
            added += FFDFutureMcRecipes.addEffectiveInput(api, FFDItems.DEEPSLATE_IRON_ORE, new ItemStack(Items.field_151042_j));
            added += FFDFutureMcRecipes.addEffectiveInput(api, FFDItems.DEEPSLATE_GOLD_ORE, new ItemStack(Items.field_151043_k));
            added += FFDFutureMcRecipes.addEffectiveInput(api, FFDItems.DEEPSLATE_REDSTONE_ORE, new ItemStack(Items.field_151137_ax));
            added += FFDFutureMcRecipes.addEffectiveInput(api, FFDItems.DEEPSLATE_LAPIS_ORE, new ItemStack(Items.field_151100_aR, 1, EnumDyeColor.BLUE.func_176767_b()));
            added += FFDFutureMcRecipes.addEffectiveInput(api, FFDItems.DEEPSLATE_DIAMOND_ORE, new ItemStack(Items.field_151045_i));
            added += FFDFutureMcRecipes.addEffectiveInput(api, FFDItems.DEEPSLATE_EMERALD_ORE, new ItemStack(Items.field_151166_bC));
        }
        if (FFDItems.isRawOreEnabled()) {
            added += FFDFutureMcRecipes.addEffectiveInput(api, FFDItems.RAW_IRON, new ItemStack(Items.field_151042_j));
            added += FFDFutureMcRecipes.addEffectiveInput(api, FFDItems.RAW_GOLD, new ItemStack(Items.field_151043_k));
        }
        if (FFDItems.isCopperEnabled() && FFDItems.isItemRegistered(FFDItems.COPPER_INGOT)) {
            ItemStack copperIngot = new ItemStack(FFDItems.COPPER_INGOT);
            added += FFDFutureMcRecipes.addEffectiveInput(api, FFDItems.RAW_COPPER, copperIngot);
            added += FFDFutureMcRecipes.addEffectiveInput(api, FFDItems.COPPER_ORE, copperIngot);
            if (FFDItems.isDeepslateEnabled()) {
                added += FFDFutureMcRecipes.addEffectiveInput(api, FFDItems.DEEPSLATE_COPPER_ORE, copperIngot);
            }
        }
        return added;
    }

    private static int addIfLocalOutput(RecipeApi api, Item input, Item output, int count) throws ReflectiveOperationException {
        if (!FFDItems.isItemRegistered(output)) {
            return 0;
        }
        return FFDFutureMcRecipes.addEffectiveInput(api, input, new ItemStack(output, count));
    }

    private static int addEffectiveInput(RecipeApi api, Item input, ItemStack output) throws ReflectiveOperationException {
        ItemStack effectiveInput = FFDItems.effectiveStack(input);
        return effectiveInput.func_190926_b() ? 0 : api.add(effectiveInput, output);
    }

    private static final class RecipeApi {
        private final Object instance;
        private final Method getRecipes;
        private final Method addRecipe;
        private final Method isSameRecipe;
        private final Method getOutput;

        private RecipeApi(Object instance, Method getRecipes, Method addRecipe, Method isSameRecipe, Method getOutput) {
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
            return new RecipeApi(instance, recipeClass.getMethod("getRecipes", new Class[0]), recipeClass.getMethod("addRecipe", Ingredient.class, ItemStack.class), simpleRecipeClass.getMethod("isSameRecipe", ItemStack.class, ItemStack.class), simpleRecipeClass.getMethod("getOutput", new Class[0]));
        }

        private int add(ItemStack input, ItemStack output) throws ReflectiveOperationException {
            List recipes = (List)this.getRecipes.invoke(this.instance, new Object[0]);
            for (Object recipe : recipes) {
                ItemStack existingOutput;
                if (!Boolean.TRUE.equals(this.isSameRecipe.invoke(recipe, input, output)) || (existingOutput = (ItemStack)this.getOutput.invoke(recipe, new Object[0])).func_190916_E() != output.func_190916_E()) continue;
                return 0;
            }
            this.addRecipe.invoke(this.instance, Ingredient.func_193369_a((ItemStack[])new ItemStack[]{input.func_77946_l()}), output.func_77946_l());
            return 1;
        }
    }
}

