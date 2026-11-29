/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.inventory.InventoryCrafting
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.IRecipe
 *  net.minecraft.item.crafting.Ingredient
 *  net.minecraft.item.crafting.RecipeFireworks
 *  net.minecraft.item.crafting.RecipeRepairItem
 *  net.minecraft.item.crafting.RecipesArmorDyes
 *  net.minecraft.item.crafting.RecipesBanners$RecipeAddPattern
 *  net.minecraft.item.crafting.ShapedRecipes
 *  net.minecraft.item.crafting.ShapelessRecipes
 *  net.minecraft.item.crafting.ShulkerBoxRecipes$ShulkerBoxColoring
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 *  net.minecraftforge.event.RegistryEvent$Register
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.oredict.OreIngredient
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.IForgeRegistryEntry
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.ArrayList;
import java.util.Collection;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.crafting.RecipeFireworks;
import net.minecraft.item.crafting.RecipeRepairItem;
import net.minecraft.item.crafting.RecipesArmorDyes;
import net.minecraft.item.crafting.RecipesBanners;
import net.minecraft.item.crafting.ShapedRecipes;
import net.minecraft.item.crafting.ShapelessRecipes;
import net.minecraft.item.crafting.ShulkerBoxRecipes;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.oredict.OreIngredient;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryEntry;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDModernItemLookup;
import xy177.farmersfuturedelight.common.registry.FFDRecipeArmorDyes;
import xy177.farmersfuturedelight.common.registry.FFDRecipeLegacyDyeGate;
import xy177.farmersfuturedelight.common.registry.FFDRecipeRepairItem;
import xy177.farmersfuturedelight.common.registry.RecipeShulkerBoxDyeing;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDVanillaRecipeUpdates {
    private FFDVanillaRecipeUpdates() {
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void register(RegistryEvent.Register<IRecipe> event) {
        ItemStack bowl = new ItemStack(Items.field_151054_z);
        ItemStack rabbit = new ItemStack(Items.field_179559_bp);
        ItemStack carrot = new ItemStack(Items.field_151172_bF);
        ItemStack potato = new ItemStack(Items.field_151168_bH);
        ItemStack[] mushrooms = new ItemStack[]{new ItemStack((Block)Blocks.field_150338_P), new ItemStack((Block)Blocks.field_150337_Q)};
        String[] names = new String[]{"brown", "red"};
        for (int index = 0; index < mushrooms.length; ++index) {
            ItemStack output = new ItemStack(Items.field_179560_bq);
            ShapedRecipes original = new ShapedRecipes("rabbit_stew", 3, 3, FFDVanillaRecipeUpdates.ingredients(ItemStack.field_190927_a, rabbit, ItemStack.field_190927_a, carrot, potato, mushrooms[index], ItemStack.field_190927_a, bowl, ItemStack.field_190927_a), output);
            ShapelessRecipes replacement = new ShapelessRecipes("rabbit_stew", output, FFDVanillaRecipeUpdates.ingredients(potato, rabbit, bowl, carrot, mushrooms[index]));
            FFDVanillaRecipeUpdates.replaceUnchanged((IForgeRegistry<IRecipe>)event.getRegistry(), "rabbit_stew_from_" + names[index] + "_mushroom", original, (IRecipe)replacement);
        }
        ItemStack beetroot = new ItemStack(Items.field_185164_cV);
        ItemStack soup = new ItemStack(Items.field_185165_cW);
        FFDVanillaRecipeUpdates.replaceUnchanged((IForgeRegistry<IRecipe>)event.getRegistry(), "beetroot_soup", FFDVanillaRecipeUpdates.shaped(3, 3, soup, beetroot, beetroot, beetroot, beetroot, beetroot, beetroot, ItemStack.field_190927_a, bowl, ItemStack.field_190927_a), (IRecipe)new ShapelessRecipes("", soup, FFDVanillaRecipeUpdates.ingredients(bowl, beetroot, beetroot, beetroot, beetroot, beetroot, beetroot)));
        ItemStack brick = new ItemStack(Blocks.field_150385_bj);
        ItemStack fence = new ItemStack(Blocks.field_150386_bk, 6);
        FFDVanillaRecipeUpdates.replaceUnchanged((IForgeRegistry<IRecipe>)event.getRegistry(), "nether_brick_fence", FFDVanillaRecipeUpdates.shaped(3, 2, fence, brick, brick, brick, brick, brick, brick), (IRecipe)FFDVanillaRecipeUpdates.shaped(3, 2, fence, brick, new ItemStack(Items.field_151130_bT), brick, brick, new ItemStack(Items.field_151130_bT), brick));
        if (FFDItems.isLocalCrossbowEnabled()) {
            event.getRegistry().register(FFDVanillaRecipeUpdates.shaped(3, 3, new ItemStack(FFDItems.CROSSBOW), new ItemStack(Items.field_151055_y), new ItemStack(Item.func_150898_a((Block)Blocks.field_150479_bC)), new ItemStack(Items.field_151055_y), new ItemStack(Items.field_151007_F), new ItemStack(Items.field_151042_j), new ItemStack(Items.field_151007_F), ItemStack.field_190927_a, new ItemStack(Items.field_151055_y), ItemStack.field_190927_a).setRegistryName("farmers_future_delight", "crossbow"));
        }
        FFDVanillaRecipeUpdates.updateSeparatedDyeRecipes((IForgeRegistry<IRecipe>)event.getRegistry());
        FFDVanillaRecipeUpdates.updateMinecartRecipes((IForgeRegistry<IRecipe>)event.getRegistry());
        FFDVanillaRecipeUpdates.updateStoneDecorRecipes((IForgeRegistry<IRecipe>)event.getRegistry());
        FFDVanillaRecipeUpdates.updateSignRecipe((IForgeRegistry<IRecipe>)event.getRegistry());
        FFDVanillaRecipeUpdates.preferWoodVariants((IForgeRegistry<IRecipe>)event.getRegistry(), "trapdoor", "trapdoor", new ItemStack(Blocks.field_150415_aT, 2), 3, 2);
        FFDVanillaRecipeUpdates.preferWoodVariants((IForgeRegistry<IRecipe>)event.getRegistry(), "wooden_button", "button", new ItemStack(Blocks.field_150471_bO), 1, 1);
        FFDVanillaRecipeUpdates.preferWoodVariants((IForgeRegistry<IRecipe>)event.getRegistry(), "wooden_pressure_plate", "pressure_plate", new ItemStack(Blocks.field_150452_aw), 2, 1);
        FFDVanillaRecipeUpdates.preferWoodVariants((IForgeRegistry<IRecipe>)event.getRegistry(), "sign", "sign", new ItemStack(Items.field_151155_ap, 3), 3, 3);
        ResourceLocation dyeId = new ResourceLocation("minecraft", "armordye");
        IRecipe armorDye = (IRecipe)event.getRegistry().getValue(dyeId);
        if (armorDye != null && armorDye.getClass() == RecipesArmorDyes.class) {
            event.getRegistry().register(new FFDRecipeArmorDyes(false).setRegistryName(dyeId));
        }
        ResourceLocation repairId = new ResourceLocation("minecraft", "repairitem");
        IRecipe repair = (IRecipe)event.getRegistry().getValue(repairId);
        if (repair != null && repair.getClass() == RecipeRepairItem.class) {
            event.getRegistry().register(new FFDRecipeRepairItem().setRegistryName(repairId));
        }
        FFDVanillaRecipeUpdates.replaceLegacyDyeRecipe((IForgeRegistry<IRecipe>)event.getRegistry(), "banneraddpattern", RecipesBanners.RecipeAddPattern.class);
        FFDVanillaRecipeUpdates.replaceShulkerBoxColoringRecipes((IForgeRegistry<IRecipe>)event.getRegistry());
        FFDVanillaRecipeUpdates.replaceLegacyDyeRecipe((IForgeRegistry<IRecipe>)event.getRegistry(), "fireworks", RecipeFireworks.class);
    }

    private static void replaceShulkerBoxColoringRecipes(IForgeRegistry<IRecipe> registry) {
        ResourceLocation originalId = new ResourceLocation("minecraft", "shulkerboxcoloring");
        IRecipe original = (IRecipe)registry.getValue(originalId);
        if (original == null || original.getClass() != ShulkerBoxRecipes.ShulkerBoxColoring.class) {
            return;
        }
        boolean first = true;
        for (EnumDyeColor color : EnumDyeColor.values()) {
            RecipeShulkerBoxDyeing recipe = new RecipeShulkerBoxDyeing(color);
            ResourceLocation recipeId = first ? originalId : new ResourceLocation("farmers_future_delight", "shulker_box_coloring_" + color.func_176610_l());
            registry.register(new FFDRecipeLegacyDyeGate(recipe).setRegistryName(recipeId));
            first = false;
        }
    }

    private static void replaceLegacyDyeRecipe(IForgeRegistry<IRecipe> registry, String path, Class<? extends IRecipe> expectedClass) {
        ResourceLocation id = new ResourceLocation("minecraft", path);
        IRecipe recipe = (IRecipe)registry.getValue(id);
        if (recipe != null && recipe.getClass() == expectedClass) {
            registry.register(new FFDRecipeLegacyDyeGate(recipe).setRegistryName(id));
        }
    }

    private static void updateStoneDecorRecipes(IForgeRegistry<IRecipe> registry) {
        if (FFDConfig.stoneDecorMode == FFDConfig.FeatureMode.DISABLED) {
            return;
        }
        ItemStack smoothStone = FFDModernItemLookup.resolve("minecraft:smooth_stone");
        if (!smoothStone.func_190926_b()) {
            ItemStack stone = new ItemStack(Blocks.field_150348_b);
            ItemStack slab = new ItemStack((Block)Blocks.field_150333_U, 6, 0);
            FFDVanillaRecipeUpdates.replaceUnchanged(registry, "stone_slab", FFDVanillaRecipeUpdates.shaped(3, 1, slab, stone, stone, stone), (IRecipe)FFDVanillaRecipeUpdates.shaped(3, 1, slab, smoothStone, smoothStone, smoothStone));
        }
        FFDVanillaRecipeUpdates.narrowStoneRecipe(registry, "sandstone_slab", Blocks.field_150322_A, 3, new ItemStack((Block)Blocks.field_150333_U, 6, 1), false, 0, 1);
        FFDVanillaRecipeUpdates.narrowStoneRecipe(registry, "red_sandstone_slab", Blocks.field_180395_cM, 3, new ItemStack((Block)Blocks.field_180389_cP, 6), false, 0, 1);
        FFDVanillaRecipeUpdates.narrowStoneRecipe(registry, "stone_brick_slab", Blocks.field_150417_aV, 4, new ItemStack((Block)Blocks.field_150333_U, 6, 5), false, 0);
        FFDVanillaRecipeUpdates.narrowStoneRecipe(registry, "stone_brick_stairs", Blocks.field_150417_aV, 4, new ItemStack(Blocks.field_150390_bg, 4), true, 0);
    }

    private static void updateSignRecipe(IForgeRegistry<IRecipe> registry) {
        if (!FFDItems.isStrippedWoodEnabled()) {
            return;
        }
        ResourceLocation id = new ResourceLocation("minecraft", "sign");
        IRecipe recipe = (IRecipe)registry.getValue(id);
        if (recipe == null || recipe.getClass() != ShapedRecipes.class) {
            return;
        }
        ShapedRecipes original = (ShapedRecipes)recipe;
        if (original.field_77576_b != 3 || original.field_77577_c != 3 || original.func_77571_b().func_77973_b() != Items.field_151155_ap || original.func_77571_b().func_190916_E() != 3) {
            return;
        }
        for (int slot = 0; slot < 9; ++slot) {
            Ingredient ingredient = (Ingredient)original.field_77574_d.get(slot);
            if (!(slot < 6 ? !FFDVanillaRecipeUpdates.isPlankIngredient(ingredient) : (slot == 7 ? !FFDVanillaRecipeUpdates.isSingleItemIngredient(ingredient, Items.field_151055_y) : ingredient.func_193365_a().length != 0))) continue;
            return;
        }
        ItemStack oakPlanks = new ItemStack(Blocks.field_150344_f, 1, 0);
        NonNullList<Ingredient> oakIngredients = FFDVanillaRecipeUpdates.ingredients(oakPlanks, oakPlanks, oakPlanks, oakPlanks, oakPlanks, oakPlanks, ItemStack.field_190927_a, new ItemStack(Items.field_151055_y), ItemStack.field_190927_a);
        registry.register(new ShapedRecipes(original.func_193358_e(), 3, 3, oakIngredients, original.func_77571_b()).setRegistryName(id));
    }

    private static void preferWoodVariants(final IForgeRegistry<IRecipe> registry, String name, String suffix, ItemStack output, int width, int height) {
        ResourceLocation id = new ResourceLocation("minecraft", name);
        IRecipe recipe = (IRecipe)registry.getValue(id);
        if (recipe == null || recipe.getClass() != ShapedRecipes.class || !ItemStack.func_77989_b((ItemStack)recipe.func_77571_b(), (ItemStack)output)) {
            return;
        }
        ShapedRecipes original = (ShapedRecipes)recipe;
        if (original.field_77576_b != width || original.field_77577_c != height) {
            return;
        }
        for (int slot = 0; slot < original.field_77574_d.size(); ++slot) {
            Ingredient ingredient = (Ingredient)original.field_77574_d.get(slot);
            if (!("sign".equals(suffix) && slot >= 6 ? (slot == 7 ? !FFDVanillaRecipeUpdates.isSingleItemIngredient(ingredient, Items.field_151055_y) : ingredient != Ingredient.field_193370_a) : !FFDVanillaRecipeUpdates.isPlankIngredient(ingredient) && !FFDVanillaRecipeUpdates.isOrePlankIngredient(ingredient))) continue;
            return;
        }
        final ArrayList<ResourceLocation> variants = new ArrayList<ResourceLocation>();
        for (String wood : new String[]{"cherry", "mangrove", "bamboo", "crimson", "warped"}) {
            ResourceLocation variant = new ResourceLocation("farmers_future_delight", wood + "_" + suffix);
            if (!registry.containsKey(variant)) continue;
            variants.add(variant);
        }
        if (variants.isEmpty()) {
            return;
        }
        registry.register(new ShapedRecipes(original.func_193358_e(), width, height, original.field_77574_d, output){

            public boolean func_77569_a(InventoryCrafting inventory, World world) {
                if (!super.func_77569_a(inventory, world)) {
                    return false;
                }
                for (ResourceLocation variant : variants) {
                    IRecipe specific = (IRecipe)registry.getValue(variant);
                    if (specific == null || !specific.func_77569_a(inventory, world)) continue;
                    return false;
                }
                return true;
            }
        }.setRegistryName(id));
    }

    private static boolean isOrePlankIngredient(Ingredient ingredient) {
        ItemStack[] accepted;
        if (ingredient.getClass() != OreIngredient.class) {
            return false;
        }
        OreIngredient planks = new OreIngredient("plankWood");
        for (ItemStack stack : accepted = ingredient.func_193365_a()) {
            if (planks.apply(stack)) continue;
            return false;
        }
        for (int meta = 0; meta < 6; ++meta) {
            if (ingredient.apply(new ItemStack(Blocks.field_150344_f, 1, meta))) continue;
            return false;
        }
        return accepted.length != 0;
    }

    private static boolean isPlankIngredient(Ingredient ingredient) {
        ItemStack[] stacks = ingredient.func_193365_a();
        if (stacks.length == 0) {
            return false;
        }
        Item plankItem = Item.func_150898_a((Block)Blocks.field_150344_f);
        for (ItemStack stack : stacks) {
            int metadata = stack.func_77960_j();
            if (stack.func_77973_b() == plankItem && (metadata == Short.MAX_VALUE || metadata >= 0 && metadata <= 5)) continue;
            return false;
        }
        return true;
    }

    private static boolean isSingleItemIngredient(Ingredient ingredient, Item item) {
        ItemStack[] stacks = ingredient.func_193365_a();
        return stacks.length == 1 && stacks[0].func_77973_b() == item && stacks[0].func_77960_j() == 0;
    }

    private static void narrowStoneRecipe(IForgeRegistry<IRecipe> registry, String path, Block material, int originalVariants, ItemStack output, boolean stairs, int ... variants) {
        int[] nArray;
        ItemStack[] originalStacks = new ItemStack[originalVariants];
        for (int index = 0; index < originalVariants; ++index) {
            originalStacks[index] = new ItemStack(material, 1, index);
        }
        ItemStack[] newStacks = new ItemStack[variants.length];
        for (int index = 0; index < variants.length; ++index) {
            newStacks[index] = new ItemStack(material, 1, variants[index]);
        }
        NonNullList original = NonNullList.func_191196_a();
        NonNullList replacement = NonNullList.func_191196_a();
        if (stairs) {
            int[] nArray2 = new int[6];
            nArray2[0] = 0;
            nArray2[1] = 3;
            nArray2[2] = 4;
            nArray2[3] = 6;
            nArray2[4] = 7;
            nArray = nArray2;
            nArray2[5] = 8;
        } else {
            int[] nArray3 = new int[3];
            nArray3[0] = 0;
            nArray3[1] = 1;
            nArray = nArray3;
            nArray3[2] = 2;
        }
        int[] slots = nArray;
        int size = stairs ? 9 : 3;
        for (int index = 0; index < size; ++index) {
            boolean occupied = false;
            for (int slot : slots) {
                occupied |= slot == index;
            }
            original.add((Object)(occupied ? Ingredient.func_193369_a((ItemStack[])originalStacks) : Ingredient.field_193370_a));
            replacement.add((Object)(occupied ? Ingredient.func_193369_a((ItemStack[])newStacks) : Ingredient.field_193370_a));
        }
        FFDVanillaRecipeUpdates.replaceUnchanged(registry, path, new ShapedRecipes("", 3, stairs ? 3 : 1, original, output), (IRecipe)new ShapedRecipes("", 3, stairs ? 3 : 1, replacement, output));
    }

    private static void updateSeparatedDyeRecipes(IForgeRegistry<IRecipe> registry) {
        FFDVanillaRecipeUpdates.updateDyeColorRecipes(registry, "black", EnumDyeColor.BLACK, FFDItems.BLACK_DYE);
        FFDVanillaRecipeUpdates.updateDyeColorRecipes(registry, "blue", EnumDyeColor.BLUE, FFDItems.BLUE_DYE);
        FFDVanillaRecipeUpdates.updateDyeColorRecipes(registry, "brown", EnumDyeColor.BROWN, FFDItems.BROWN_DYE);
        FFDVanillaRecipeUpdates.updateDyeColorRecipes(registry, "white", EnumDyeColor.WHITE, FFDItems.WHITE_DYE);
        for (EnumDyeColor color : EnumDyeColor.values()) {
            FFDVanillaRecipeUpdates.updateRecoloringRecipes(registry, color);
        }
        FFDVanillaRecipeUpdates.updateDarkPrismarineRecipe(registry);
        FFDVanillaRecipeUpdates.updateDyeMixRecipes(registry);
        FFDVanillaRecipeUpdates.restoreDyeMaterialRecipe(registry, "writable_book", FFDVanillaRecipeUpdates.shapeless("", new ItemStack(Items.field_151099_bA), new ItemStack(Items.field_151122_aG), FFDVanillaRecipeUpdates.legacyDye(EnumDyeColor.BLACK), new ItemStack(Items.field_151008_G)), 1);
        FFDVanillaRecipeUpdates.restoreDyeMaterialRecipe(registry, "cookie", (IRecipe)FFDVanillaRecipeUpdates.shaped(3, 1, new ItemStack(Items.field_151106_aX, 8), new ItemStack(Items.field_151015_O), FFDVanillaRecipeUpdates.legacyDye(EnumDyeColor.BROWN), new ItemStack(Items.field_151015_O)), 1);
        ItemStack[] lapis = new ItemStack[9];
        ItemStack[] boneMeal = new ItemStack[9];
        for (int index = 0; index < 9; ++index) {
            lapis[index] = FFDVanillaRecipeUpdates.legacyDye(EnumDyeColor.BLUE);
            boneMeal[index] = FFDVanillaRecipeUpdates.legacyDye(EnumDyeColor.WHITE);
        }
        FFDVanillaRecipeUpdates.restoreDyeMaterialRecipe(registry, "lapis_block", (IRecipe)FFDVanillaRecipeUpdates.shaped(3, 3, new ItemStack(Blocks.field_150368_y), lapis), 0, 1, 2, 3, 4, 5, 6, 7, 8);
        FFDVanillaRecipeUpdates.restoreDyeMaterialRecipe(registry, "bone_block", (IRecipe)FFDVanillaRecipeUpdates.shaped(3, 3, new ItemStack(Blocks.field_189880_di), boneMeal), 0, 1, 2, 3, 4, 5, 6, 7, 8);
    }

    private static void updateMinecartRecipes(IForgeRegistry<IRecipe> registry) {
        ItemStack minecart = new ItemStack(Items.field_151143_au);
        FFDVanillaRecipeUpdates.updateChestMinecartRecipe(registry, minecart);
        FFDVanillaRecipeUpdates.updateMinecartRecipe(registry, "furnace_minecart", new ItemStack(Blocks.field_150460_al), minecart, Items.field_151109_aJ);
        FFDVanillaRecipeUpdates.updateMinecartRecipe(registry, "hopper_minecart", new ItemStack((Block)Blocks.field_150438_bZ), minecart, Items.field_151140_bW);
        FFDVanillaRecipeUpdates.updateMinecartRecipe(registry, "tnt_minecart", new ItemStack(Blocks.field_150335_W), minecart, Items.field_151142_bV);
    }

    private static void updateChestMinecartRecipe(IForgeRegistry<IRecipe> registry, ItemStack cart) {
        ResourceLocation id = new ResourceLocation("minecraft", "chest_minecart");
        IRecipe existing = (IRecipe)registry.getValue(id);
        ItemStack result = new ItemStack(Items.field_151108_aI);
        if (existing == null || existing.getClass() != ShapedRecipes.class || !existing.func_193358_e().isEmpty() || !ItemStack.func_77989_b((ItemStack)existing.func_77571_b(), (ItemStack)result)) {
            return;
        }
        ShapedRecipes shaped = (ShapedRecipes)existing;
        if (shaped.field_77576_b != 1 || shaped.field_77577_c != 2 || shaped.func_192400_c().size() != 2 || !FFDVanillaRecipeUpdates.isSingleItemIngredient((Ingredient)shaped.func_192400_c().get(1), cart.func_77973_b())) {
            return;
        }
        Ingredient chest = (Ingredient)shaped.func_192400_c().get(0);
        if (chest.getClass() == OreIngredient.class && FFDVanillaRecipeUpdates.sameMatchingStacks(chest, (Ingredient)new OreIngredient("chestWood"))) {
            registry.register(new ShapelessRecipes(shaped.func_193358_e(), result, shaped.func_192400_c()).setRegistryName(id));
        } else {
            FFDVanillaRecipeUpdates.updateMinecartRecipe(registry, "chest_minecart", new ItemStack((Block)Blocks.field_150486_ae), cart, Items.field_151108_aI);
        }
    }

    private static boolean sameMatchingStacks(Ingredient first, Ingredient second) {
        ItemStack[] b;
        ItemStack[] a = first.func_193365_a();
        if (a.length != (b = second.func_193365_a()).length) {
            return false;
        }
        for (int i = 0; i < a.length; ++i) {
            if (ItemStack.func_77989_b((ItemStack)a[i], (ItemStack)b[i])) continue;
            return false;
        }
        return true;
    }

    private static void updateMinecartRecipe(IForgeRegistry<IRecipe> registry, String id, ItemStack block, ItemStack cart, Item output) {
        ItemStack result = new ItemStack(output);
        FFDVanillaRecipeUpdates.replaceUnchanged(registry, id, FFDVanillaRecipeUpdates.shaped(1, 2, result, block, cart), FFDVanillaRecipeUpdates.shapeless("", result, block, cart));
    }

    private static void updateRecoloringRecipes(IForgeRegistry<IRecipe> registry, EnumDyeColor color) {
        ItemStack legacy = FFDVanillaRecipeUpdates.legacyDye(color);
        ItemStack separated = FFDVanillaRecipeUpdates.separatedDyeForLegacy(legacy);
        Ingredient dye = separated.func_190926_b() ? Ingredient.func_193369_a((ItemStack[])new ItemStack[]{legacy}) : FFDVanillaRecipeUpdates.separatedDyeIngredient(color, separated.func_77973_b());
        Item wool = Item.func_150898_a((Block)Blocks.field_150325_L);
        Item carpet = Item.func_150898_a((Block)Blocks.field_150404_cg);
        IRecipe woolRecipe = FFDVanillaRecipeUpdates.recoloringRecipe("wool", wool, color, dye);
        IRecipe bedRecipe = FFDVanillaRecipeUpdates.recoloringRecipe("bed_dye", Items.field_151104_aV, color, dye);
        if (color == EnumDyeColor.WHITE) {
            registry.register((IForgeRegistryEntry)woolRecipe.setRegistryName(new ResourceLocation("farmers_future_delight", "wool_dye_white")));
            registry.register((IForgeRegistryEntry)bedRecipe.setRegistryName(new ResourceLocation("farmers_future_delight", "bed_dye_white")));
        } else {
            String vanillaColor = color == EnumDyeColor.SILVER ? "light_gray" : color.func_176610_l();
            FFDVanillaRecipeUpdates.replaceDyeRecipe(registry, vanillaColor + "_wool", FFDVanillaRecipeUpdates.shapeless("wool", woolRecipe.func_77571_b(), legacy, new ItemStack(wool)), woolRecipe);
            FFDVanillaRecipeUpdates.replaceDyeRecipe(registry, vanillaColor + "_bed_from_white_bed", FFDVanillaRecipeUpdates.shapeless("dyed_bed", bedRecipe.func_77571_b(), new ItemStack(Items.field_151104_aV), legacy), bedRecipe);
        }
        registry.register((IForgeRegistryEntry)FFDVanillaRecipeUpdates.recoloringRecipe("carpet_dye", carpet, color, dye).setRegistryName(new ResourceLocation("farmers_future_delight", "carpet_dye_" + color.func_176610_l())));
    }

    private static IRecipe recoloringRecipe(String group, Item item, EnumDyeColor target, Ingredient dye) {
        ArrayList<ItemStack> colors = new ArrayList<ItemStack>(15);
        for (EnumDyeColor source : EnumDyeColor.values()) {
            if (source == target) continue;
            colors.add(new ItemStack(item, 1, source.func_176765_a()));
        }
        NonNullList inputs = NonNullList.func_191196_a();
        inputs.add((Object)dye);
        inputs.add((Object)Ingredient.func_193369_a((ItemStack[])colors.toArray(new ItemStack[0])));
        return new ShapelessRecipes(group, new ItemStack(item, 1, target.func_176765_a()), inputs);
    }

    private static void updateDarkPrismarineRecipe(IForgeRegistry<IRecipe> registry) {
        ItemStack[] inputs = FFDVanillaRecipeUpdates.repeated(9, new ItemStack(Items.field_179562_cC));
        inputs[4] = FFDVanillaRecipeUpdates.legacyDye(EnumDyeColor.BLACK);
        ShapedRecipes expected = FFDVanillaRecipeUpdates.shaped("", 3, 3, new ItemStack(Blocks.field_180397_cI, 1, 2), inputs);
        FFDVanillaRecipeUpdates.replaceDyeRecipe(registry, "dark_prismarine", (IRecipe)expected, FFDVanillaRecipeUpdates.replaceIngredient(expected, 4, FFDVanillaRecipeUpdates.separatedDyeIngredient(EnumDyeColor.BLACK, FFDItems.BLACK_DYE)));
    }

    private static void updateDyeColorRecipes(IForgeRegistry<IRecipe> registry, String color, EnumDyeColor dyeColor, Item dyeItem) {
        Ingredient dye = FFDVanillaRecipeUpdates.separatedDyeIngredient(dyeColor, dyeItem);
        ItemStack stainedGlass = new ItemStack((Block)Blocks.field_150399_cn, 8, dyeColor.func_176765_a());
        ItemStack stainedClay = new ItemStack(Blocks.field_150406_ce, 8, dyeColor.func_176765_a());
        ItemStack concrete = new ItemStack(Blocks.field_192444_dS, 8, dyeColor.func_176765_a());
        ItemStack glass = new ItemStack(Blocks.field_150359_w);
        ItemStack clay = new ItemStack(Blocks.field_150405_ch);
        ItemStack[] glassInputs = FFDVanillaRecipeUpdates.repeated(9, glass);
        ItemStack[] clayInputs = FFDVanillaRecipeUpdates.repeated(9, clay);
        glassInputs[4] = FFDVanillaRecipeUpdates.legacyDye(dyeColor);
        clayInputs[4] = FFDVanillaRecipeUpdates.legacyDye(dyeColor);
        ShapedRecipes expectedGlass = FFDVanillaRecipeUpdates.shaped("stained_glass", 3, 3, stainedGlass, glassInputs);
        ShapedRecipes expectedClay = FFDVanillaRecipeUpdates.shaped("stained_hardened_clay", 3, 3, stainedClay, clayInputs);
        FFDVanillaRecipeUpdates.replaceDyeRecipe(registry, color + "_stained_glass", (IRecipe)expectedGlass, FFDVanillaRecipeUpdates.replaceIngredient(expectedGlass, 4, dye));
        FFDVanillaRecipeUpdates.replaceDyeRecipe(registry, color + "_stained_hardened_clay", (IRecipe)expectedClay, FFDVanillaRecipeUpdates.replaceIngredient(expectedClay, 4, dye));
        IRecipe expectedConcrete = FFDVanillaRecipeUpdates.shapeless("concrete_powder", concrete, FFDVanillaRecipeUpdates.legacyDye(dyeColor), new ItemStack((Block)Blocks.field_150354_m), new ItemStack((Block)Blocks.field_150354_m), new ItemStack((Block)Blocks.field_150354_m), new ItemStack((Block)Blocks.field_150354_m), new ItemStack(Blocks.field_150351_n), new ItemStack(Blocks.field_150351_n), new ItemStack(Blocks.field_150351_n), new ItemStack(Blocks.field_150351_n));
        FFDVanillaRecipeUpdates.replaceDyeRecipe(registry, color + "_concrete_powder", expectedConcrete, FFDVanillaRecipeUpdates.replaceIngredient((ShapelessRecipes)expectedConcrete, 0, dye));
    }

    private static void updateDyeMixRecipes(IForgeRegistry<IRecipe> registry) {
        FFDVanillaRecipeUpdates.replaceDyeMix(registry, "gray_dye", 8, 2, new ItemStack(Items.field_151100_aR, 1, 0), new ItemStack(Items.field_151100_aR, 1, 15));
        FFDVanillaRecipeUpdates.replaceDyeMix(registry, "purple_dye", 5, 2, new ItemStack(Items.field_151100_aR, 1, 4), new ItemStack(Items.field_151100_aR, 1, 1));
        FFDVanillaRecipeUpdates.replaceDyeMix(registry, "cyan_dye", 6, 2, new ItemStack(Items.field_151100_aR, 1, 4), new ItemStack(Items.field_151100_aR, 1, 2));
        FFDVanillaRecipeUpdates.replaceDyeMix(registry, "light_blue_dye_from_lapis_bonemeal", 12, 2, new ItemStack(Items.field_151100_aR, 1, 4), new ItemStack(Items.field_151100_aR, 1, 15));
        FFDVanillaRecipeUpdates.replaceDyeMix(registry, "light_gray_dye_from_ink_bonemeal", 7, 3, new ItemStack(Items.field_151100_aR, 1, 0), new ItemStack(Items.field_151100_aR, 1, 15), new ItemStack(Items.field_151100_aR, 1, 15));
        FFDVanillaRecipeUpdates.replaceDyeMix(registry, "light_gray_dye_from_gray_bonemeal", 7, 2, new ItemStack(Items.field_151100_aR, 1, 8), new ItemStack(Items.field_151100_aR, 1, 15));
        FFDVanillaRecipeUpdates.replaceDyeMix(registry, "lime_dye", 10, 2, new ItemStack(Items.field_151100_aR, 1, 2), new ItemStack(Items.field_151100_aR, 1, 15));
        FFDVanillaRecipeUpdates.replaceDyeMix(registry, "magenta_dye_from_lapis_ink_bonemeal", 13, 4, new ItemStack(Items.field_151100_aR, 1, 4), new ItemStack(Items.field_151100_aR, 1, 1), new ItemStack(Items.field_151100_aR, 1, 1), new ItemStack(Items.field_151100_aR, 1, 15));
        FFDVanillaRecipeUpdates.replaceDyeMix(registry, "magenta_dye_from_lapis_red_pink", 13, 3, new ItemStack(Items.field_151100_aR, 1, 4), new ItemStack(Items.field_151100_aR, 1, 1), new ItemStack(Items.field_151100_aR, 1, 9));
        FFDVanillaRecipeUpdates.replaceDyeMix(registry, "pink_dye_from_red_bonemeal", 9, 2, new ItemStack(Items.field_151100_aR, 1, 1), new ItemStack(Items.field_151100_aR, 1, 15));
    }

    private static void replaceDyeMix(IForgeRegistry<IRecipe> registry, String path, int outputColor, int outputCount, ItemStack ... inputs) {
        int separator = path.indexOf("_from");
        String group = separator < 0 ? "" : path.substring(0, separator);
        IRecipe expected = FFDVanillaRecipeUpdates.shapeless(group, new ItemStack(Items.field_151100_aR, outputCount, outputColor), inputs);
        NonNullList updated = NonNullList.func_191196_a();
        for (ItemStack input : inputs) {
            ItemStack separated = FFDVanillaRecipeUpdates.separatedDyeForLegacy(input);
            updated.add((Object)(separated.func_190926_b() ? Ingredient.func_193369_a((ItemStack[])new ItemStack[]{input}) : FFDVanillaRecipeUpdates.separatedDyeIngredient(input.func_77960_j(), separated.func_77973_b())));
        }
        ShapelessRecipes replacement = new ShapelessRecipes(expected.func_193358_e(), expected.func_77571_b(), updated);
        FFDVanillaRecipeUpdates.replaceDyeRecipe(registry, path, expected, (IRecipe)replacement);
    }

    private static void restoreDyeMaterialRecipe(IForgeRegistry<IRecipe> registry, String path, IRecipe expected, int ... dyeSlots) {
        ShapelessRecipes replacement;
        NonNullList updated = NonNullList.func_191196_a();
        updated.addAll((Collection)expected.func_192400_c());
        for (int slot : dyeSlots) {
            ItemStack input = ((Ingredient)expected.func_192400_c().get(slot)).func_193365_a()[0];
            updated.set(slot, (Object)Ingredient.func_193369_a((ItemStack[])new ItemStack[]{input}));
        }
        if (expected.getClass() == ShapedRecipes.class) {
            ShapedRecipes shaped = (ShapedRecipes)expected;
            replacement = new ShapedRecipes(shaped.func_193358_e(), shaped.field_77576_b, shaped.field_77577_c, updated, shaped.func_77571_b());
        } else {
            replacement = new ShapelessRecipes(expected.func_193358_e(), expected.func_77571_b(), updated);
        }
        FFDVanillaRecipeUpdates.replaceDyeRecipe(registry, path, expected, (IRecipe)replacement);
    }

    private static void replaceDyeRecipe(IForgeRegistry<IRecipe> registry, String path, IRecipe expected, IRecipe replacement) {
        ResourceLocation id = new ResourceLocation("minecraft", path);
        IRecipe existing = (IRecipe)registry.getValue(id);
        if (!FFDVanillaRecipeUpdates.sameRecipe(existing, expected)) {
            return;
        }
        registry.register((IForgeRegistryEntry)replacement.setRegistryName(id));
    }

    private static boolean sameRecipe(IRecipe existing, IRecipe expected) {
        if (existing == null || existing.getClass() != expected.getClass() || !ItemStack.func_77989_b((ItemStack)existing.func_77571_b(), (ItemStack)expected.func_77571_b()) || !existing.func_193358_e().equals(expected.func_193358_e()) || existing.func_192400_c().size() != expected.func_192400_c().size()) {
            return false;
        }
        if (existing instanceof ShapedRecipes) {
            ShapedRecipes actual = (ShapedRecipes)existing;
            ShapedRecipes original = (ShapedRecipes)expected;
            if (actual.field_77576_b != original.field_77576_b || actual.field_77577_c != original.field_77577_c) {
                return false;
            }
        }
        for (int index = 0; index < expected.func_192400_c().size(); ++index) {
            ItemStack[] actual = ((Ingredient)existing.func_192400_c().get(index)).func_193365_a();
            ItemStack[] original = ((Ingredient)expected.func_192400_c().get(index)).func_193365_a();
            for (ItemStack candidate : actual) {
                boolean allowed = false;
                for (ItemStack stack : original) {
                    if (ItemStack.func_77989_b((ItemStack)stack, (ItemStack)candidate)) {
                        allowed = true;
                        break;
                    }
                    ItemStack separated = FFDVanillaRecipeUpdates.separatedDyeForLegacy(stack);
                    if (separated.func_190926_b() || !ItemStack.func_77989_b((ItemStack)separated, (ItemStack)candidate)) continue;
                    allowed = true;
                    break;
                }
                if (allowed) continue;
                return false;
            }
            for (ItemStack stack : original) {
                boolean found = false;
                for (ItemStack candidate : actual) {
                    if (!ItemStack.func_77989_b((ItemStack)stack, (ItemStack)candidate)) continue;
                    found = true;
                    break;
                }
                if (found) continue;
                return false;
            }
        }
        return true;
    }

    private static IRecipe replaceIngredient(ShapedRecipes original, int slot, Ingredient ingredient) {
        NonNullList inputs = NonNullList.func_191196_a();
        inputs.addAll((Collection)original.field_77574_d);
        inputs.set(slot, (Object)ingredient);
        return new ShapedRecipes(original.func_193358_e(), original.field_77576_b, original.field_77577_c, inputs, original.func_77571_b());
    }

    private static IRecipe replaceIngredient(ShapelessRecipes original, int slot, Ingredient ingredient) {
        NonNullList inputs = NonNullList.func_191196_a();
        inputs.addAll((Collection)original.func_192400_c());
        inputs.set(slot, (Object)ingredient);
        return new ShapelessRecipes(original.func_193358_e(), original.func_77571_b(), inputs);
    }

    private static IRecipe shapeless(String group, ItemStack output, ItemStack ... inputs) {
        return new ShapelessRecipes(group, output, FFDVanillaRecipeUpdates.ingredients(inputs));
    }

    private static ShapedRecipes shaped(String group, int width, int height, ItemStack output, ItemStack ... inputs) {
        return new ShapedRecipes(group, width, height, FFDVanillaRecipeUpdates.ingredients(inputs), output);
    }

    private static Ingredient separatedDyeIngredient(EnumDyeColor color, Item dyeItem) {
        return FFDVanillaRecipeUpdates.separatedDyeIngredient(color.func_176767_b(), dyeItem);
    }

    private static Ingredient separatedDyeIngredient(int legacyMetadata, Item dyeItem) {
        if (FFDConfig.legacyDyeCompatibility) {
            return Ingredient.func_193369_a((ItemStack[])new ItemStack[]{new ItemStack(dyeItem), new ItemStack(Items.field_151100_aR, 1, legacyMetadata)});
        }
        return Ingredient.func_193369_a((ItemStack[])new ItemStack[]{new ItemStack(dyeItem)});
    }

    private static ItemStack legacyDye(EnumDyeColor color) {
        return new ItemStack(Items.field_151100_aR, 1, color.func_176767_b());
    }

    private static ItemStack[] repeated(int count, ItemStack stack) {
        ItemStack[] result = new ItemStack[count];
        for (int index = 0; index < count; ++index) {
            result[index] = stack.func_77946_l();
        }
        return result;
    }

    private static ItemStack separatedDyeForLegacy(ItemStack legacy) {
        if (legacy.func_77973_b() != Items.field_151100_aR) {
            return ItemStack.field_190927_a;
        }
        int metadata = legacy.func_77960_j();
        if (metadata == EnumDyeColor.BLACK.func_176767_b()) {
            return new ItemStack(FFDItems.BLACK_DYE);
        }
        if (metadata == EnumDyeColor.BLUE.func_176767_b()) {
            return new ItemStack(FFDItems.BLUE_DYE);
        }
        if (metadata == EnumDyeColor.BROWN.func_176767_b()) {
            return new ItemStack(FFDItems.BROWN_DYE);
        }
        if (metadata == EnumDyeColor.WHITE.func_176767_b()) {
            return new ItemStack(FFDItems.WHITE_DYE);
        }
        return ItemStack.field_190927_a;
    }

    private static ShapedRecipes shaped(int width, int height, ItemStack output, ItemStack ... inputs) {
        return new ShapedRecipes("", width, height, FFDVanillaRecipeUpdates.ingredients(inputs), output);
    }

    private static NonNullList<Ingredient> ingredients(ItemStack ... inputs) {
        NonNullList ingredients = NonNullList.func_191196_a();
        for (ItemStack input : inputs) {
            ingredients.add((Object)(input.func_190926_b() ? Ingredient.field_193370_a : Ingredient.func_193369_a((ItemStack[])new ItemStack[]{input})));
        }
        return ingredients;
    }

    private static void replaceUnchanged(IForgeRegistry<IRecipe> registry, String path, ShapedRecipes original, IRecipe replacement) {
        ResourceLocation id = new ResourceLocation("minecraft", path);
        IRecipe existing = (IRecipe)registry.getValue(id);
        if (existing == null || existing.getClass() != ShapedRecipes.class || !ItemStack.func_77989_b((ItemStack)existing.func_77571_b(), (ItemStack)original.func_77571_b())) {
            return;
        }
        ShapedRecipes shaped = (ShapedRecipes)existing;
        if (shaped.field_77576_b != original.field_77576_b || shaped.field_77577_c != original.field_77577_c || !shaped.func_193358_e().equals(original.func_193358_e())) {
            return;
        }
        for (int index = 0; index < original.field_77574_d.size(); ++index) {
            ItemStack[] actual;
            if (((Ingredient)shaped.field_77574_d.get(index)).getClass() != ((Ingredient)original.field_77574_d.get(index)).getClass()) {
                return;
            }
            ItemStack[] expected = ((Ingredient)original.field_77574_d.get(index)).func_193365_a();
            if (expected.length != (actual = ((Ingredient)shaped.field_77574_d.get(index)).func_193365_a()).length) {
                return;
            }
            for (int stackIndex = 0; stackIndex < expected.length; ++stackIndex) {
                if (ItemStack.func_77989_b((ItemStack)expected[stackIndex], (ItemStack)actual[stackIndex])) continue;
                return;
            }
        }
        registry.register((IForgeRegistryEntry)replacement.setRegistryName(id));
    }
}

