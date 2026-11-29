package com.canoestudio.retrofuturetrailsandtales;

import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import net.minecraft.block.Block;
import net.minecraft.block.BlockPlanks;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import net.minecraftforge.registries.IForgeRegistry;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class TrailsRecipes {
    private static final String[] VANILLA_WOODS = {
            "oak", "spruce", "birch", "jungle", "acacia", "dark_oak"
    };

    private TrailsRecipes() {
    }

    public static void registerOres() {
        ore("plankWood", TrailsBlocks.CHERRY_PLANKS,
                TrailsBlocks.BAMBOO_PLANKS, TrailsBlocks.BAMBOO_MOSAIC);
        ore("slabWood", TrailsBlocks.CHERRY_SLAB,
                TrailsBlocks.BAMBOO_SLAB,
                TrailsBlocks.BAMBOO_MOSAIC_SLAB);
        ore("stairWood", TrailsBlocks.CHERRY_STAIRS,
                TrailsBlocks.BAMBOO_STAIRS,
                TrailsBlocks.BAMBOO_MOSAIC_STAIRS);
        ore("fenceWood", TrailsBlocks.CHERRY_FENCE,
                TrailsBlocks.BAMBOO_FENCE);
        ore("fenceGateWood", TrailsBlocks.CHERRY_FENCE_GATE,
                TrailsBlocks.BAMBOO_FENCE_GATE);
        ore("doorWood", TrailsBlocks.CHERRY_DOOR,
                TrailsBlocks.BAMBOO_DOOR);
        ore("trapdoorWood", TrailsBlocks.CHERRY_TRAPDOOR,
                TrailsBlocks.BAMBOO_TRAPDOOR);
        ore("buttonWood", TrailsBlocks.CHERRY_BUTTON,
                TrailsBlocks.BAMBOO_BUTTON);
        ore("pressurePlateWood", TrailsBlocks.CHERRY_PRESSURE_PLATE,
                TrailsBlocks.BAMBOO_PRESSURE_PLATE);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void register(RegistryEvent.Register<IRecipe> event) {
        IForgeRegistry<IRecipe> registry = event.getRegistry();
        addHangingSignRecipes(registry);
        add(registry, "chiseled_bookshelf",
                new ShapedOreRecipe(null,
                        new ItemStack(TrailsBlocks.CHISELED_BOOKSHELF),
                        "PPP", "SSS", "PPP",
                        'P', "plankWood", 'S', "slabWood"));
        add(registry, "orange_dye_from_torchflower",
                new ShapelessOreRecipe(null,
                        new ItemStack(Items.DYE, 1,
                                EnumDyeColor.ORANGE.getDyeDamage()),
                        TrailsBlocks.TORCHFLOWER));
        add(registry, "cyan_dye_from_pitcher_plant",
                new ShapelessOreRecipe(null,
                        new ItemStack(Items.DYE, 2,
                                EnumDyeColor.CYAN.getDyeDamage()),
                        TrailsBlocks.PITCHER_PLANT));
        addCherryRecipes(registry);
        addBambooRecipes(registry);
        addBoatRecipes(registry);
    }

    private static void addCherryRecipes(IForgeRegistry<IRecipe> registry) {
        String wood = "cherry";
        ItemStack planks = new ItemStack(TrailsBlocks.CHERRY_PLANKS);
        addWoodShapes(registry, wood, planks,
                item(TrailsBlocks.CHERRY_STAIRS),
                item(TrailsBlocks.CHERRY_SLAB),
                item(TrailsBlocks.CHERRY_FENCE),
                item(TrailsBlocks.CHERRY_FENCE_GATE),
                item(TrailsBlocks.CHERRY_DOOR),
                item(TrailsBlocks.CHERRY_TRAPDOOR),
                item(TrailsBlocks.CHERRY_BUTTON),
                item(TrailsBlocks.CHERRY_PRESSURE_PLATE));
        add(registry, "cherry_sign",
                shaped(woodGroup(wood), new ItemStack(
                                TrailsBlocks.CHERRY_SIGN, 3),
                        "PPP", "PPP", " S ",
                        'P', planks, 'S', Items.STICK));
        conversion(registry, wood + "_planks_from_log", planks,
                TrailsBlocks.CHERRY_LOG);
        conversion(registry, wood + "_planks_from_wood", planks,
                TrailsBlocks.CHERRY_WOOD);
        conversion(registry, wood + "_planks_from_stripped_log", planks,
                TrailsBlocks.STRIPPED_CHERRY_LOG);
        conversion(registry, wood + "_planks_from_stripped_wood", planks,
                TrailsBlocks.STRIPPED_CHERRY_WOOD);
        add(registry, "cherry_wood",
                shaped(woodGroup(wood),
                        new ItemStack(TrailsBlocks.CHERRY_WOOD, 3),
                        "LL", "LL", 'L', TrailsBlocks.CHERRY_LOG));
        add(registry, "stripped_cherry_wood",
                shaped(woodGroup(wood),
                        new ItemStack(TrailsBlocks.STRIPPED_CHERRY_WOOD, 3),
                        "LL", "LL", 'L',
                        TrailsBlocks.STRIPPED_CHERRY_LOG));
        add(registry, "pink_dye_from_petals",
                new ShapelessOreRecipe(woodGroup(wood),
                        new ItemStack(Items.DYE, 1,
                                EnumDyeColor.PINK.getDyeDamage()),
                        TrailsBlocks.PINK_PETALS));
    }

    private static void addBambooRecipes(IForgeRegistry<IRecipe> registry) {
        String wood = "bamboo";
        ItemStack bamboo = new ItemStack(TrailsBlocks.BAMBOO);
        add(registry, "bamboo_block",
                new ShapelessOreRecipe(woodGroup(wood),
                        new ItemStack(TrailsBlocks.BAMBOO_BLOCK),
                        bamboo, bamboo, bamboo,
                        bamboo, bamboo, bamboo,
                        bamboo, bamboo, bamboo));
        conversionCount(registry, "bamboo_planks",
                new ItemStack(TrailsBlocks.BAMBOO_PLANKS, 2),
                TrailsBlocks.BAMBOO_BLOCK);
        conversionCount(registry, "bamboo_planks_from_stripped_block",
                new ItemStack(TrailsBlocks.BAMBOO_PLANKS, 2),
                TrailsBlocks.STRIPPED_BAMBOO_BLOCK);
        ItemStack planks = new ItemStack(TrailsBlocks.BAMBOO_PLANKS);
        addWoodShapes(registry, wood, planks,
                item(TrailsBlocks.BAMBOO_STAIRS),
                item(TrailsBlocks.BAMBOO_SLAB),
                item(TrailsBlocks.BAMBOO_FENCE),
                item(TrailsBlocks.BAMBOO_FENCE_GATE),
                item(TrailsBlocks.BAMBOO_DOOR),
                item(TrailsBlocks.BAMBOO_TRAPDOOR),
                item(TrailsBlocks.BAMBOO_BUTTON),
                item(TrailsBlocks.BAMBOO_PRESSURE_PLATE));
        add(registry, "bamboo_sign",
                shaped(woodGroup(wood),
                        new ItemStack(TrailsBlocks.BAMBOO_SIGN, 3),
                        "PPP", "PPP", " S ",
                        'P', planks, 'S', Items.STICK));
        add(registry, "bamboo_mosaic",
                shaped(woodGroup(wood),
                        new ItemStack(TrailsBlocks.BAMBOO_MOSAIC),
                        "S", "S", 'S', TrailsBlocks.BAMBOO_SLAB));
        add(registry, "bamboo_mosaic_stairs",
                shaped(woodGroup(wood),
                        new ItemStack(TrailsBlocks.BAMBOO_MOSAIC_STAIRS, 4),
                        "M  ", "MM ", "MMM",
                        'M', TrailsBlocks.BAMBOO_MOSAIC));
        add(registry, "bamboo_mosaic_slab",
                shaped(woodGroup(wood),
                        new ItemStack(TrailsBlocks.BAMBOO_MOSAIC_SLAB, 6),
                        "MMM", 'M', TrailsBlocks.BAMBOO_MOSAIC));
    }

    private static void addBoatRecipes(IForgeRegistry<IRecipe> registry) {
        if (TrailsItems.FUTURE_BOATS.length < 4) {
            return;
        }
        conversion(registry, "cherry_chest_boat",
                new ItemStack(
                        TrailsItems.FUTURE_BOATS[1]),
                new ItemStack(TrailsItems.FUTURE_BOATS[0]),
                Blocks.CHEST);
        conversion(registry, "bamboo_chest_raft",
                new ItemStack(
                        TrailsItems.FUTURE_BOATS[3]),
                new ItemStack(TrailsItems.FUTURE_BOATS[2]),
                Blocks.CHEST);
    }

    private static void addHangingSignRecipes(
            IForgeRegistry<IRecipe> registry) {
        Item chain = RFCItems.effectiveItem(RFCItems.IRON_CHAIN);
        if (chain == null) {
            return;
        }
        addHanging(registry, "oak", TrailsItems.OAK_HANGING_SIGN,
                vanillaLog(BlockPlanks.EnumType.OAK));
        addHanging(registry, "spruce", TrailsItems.SPRUCE_HANGING_SIGN,
                vanillaLog(BlockPlanks.EnumType.SPRUCE));
        addHanging(registry, "birch", TrailsItems.BIRCH_HANGING_SIGN,
                vanillaLog(BlockPlanks.EnumType.BIRCH));
        addHanging(registry, "jungle", TrailsItems.JUNGLE_HANGING_SIGN,
                vanillaLog(BlockPlanks.EnumType.JUNGLE));
        addHanging(registry, "acacia", TrailsItems.ACACIA_HANGING_SIGN,
                vanillaLog(BlockPlanks.EnumType.ACACIA));
        addHanging(registry, "dark_oak",
                TrailsItems.DARK_OAK_HANGING_SIGN,
                vanillaLog(BlockPlanks.EnumType.DARK_OAK));
        addHanging(registry, "mangrove",
                TrailsItems.MANGROVE_HANGING_SIGN,
                stack("retrofuturelushcave:stripped_mangrove_log"));
        addHanging(registry, "cherry", TrailsItems.CHERRY_HANGING_SIGN,
                new ItemStack(TrailsBlocks.STRIPPED_CHERRY_LOG));
        addHanging(registry, "bamboo", TrailsItems.BAMBOO_HANGING_SIGN,
                new ItemStack(TrailsBlocks.STRIPPED_BAMBOO_BLOCK));
        addHanging(registry, "crimson",
                TrailsItems.CRIMSON_HANGING_SIGN,
                stack("retrofuturenetherupdate:stripped_crimson_stem"));
        addHanging(registry, "warped", TrailsItems.WARPED_HANGING_SIGN,
                stack("retrofuturenetherupdate:stripped_warped_stem"));
    }

    private static void addHanging(IForgeRegistry<IRecipe> registry,
                                   String wood, Item sign,
                                   ItemStack stripped) {
        if (stripped.isEmpty()) {
            return;
        }
        Item chain = RFCItems.effectiveItem(RFCItems.IRON_CHAIN);
        ShapedOreRecipe recipe = shaped(
                new net.minecraft.util.ResourceLocation(Tags.MOD_ID,
                        "wooden_hanging_sign"),
                new ItemStack(sign, 6),
                "C C", "LLL", "LLL",
                'C', chain, 'L', stripped);
        recipe.setRegistryName(sign.getRegistryName());
        if (!registry.containsKey(recipe.getRegistryName())) {
            registry.register(recipe);
        }
    }

    private static void addWoodShapes(IForgeRegistry<IRecipe> registry,
                                      String wood, ItemStack planks,
                                      Item stairs, Item slab, Item fence,
                                      Item fenceGate, Item door,
                                      Item trapdoor, Item button,
                                      Item pressurePlate) {
        net.minecraft.util.ResourceLocation group = woodGroup(wood);
        add(registry, wood + "_stairs",
                shaped(group, new ItemStack(stairs, 4),
                        "P  ", "PP ", "PPP", 'P', planks));
        add(registry, wood + "_slab",
                shaped(group, new ItemStack(slab, 6),
                        "PPP", 'P', planks));
        add(registry, wood + "_fence",
                shaped(group, new ItemStack(fence, 3),
                        "PSP", "PSP", 'P', planks, 'S', Items.STICK));
        add(registry, wood + "_fence_gate",
                shaped(group, new ItemStack(fenceGate),
                        "SPS", "SPS", 'P', planks, 'S', Items.STICK));
        add(registry, wood + "_door",
                shaped(group, new ItemStack(door, 3),
                        "PP", "PP", "PP", 'P', planks));
        add(registry, wood + "_trapdoor",
                shaped(group, new ItemStack(trapdoor, 2),
                        "PPP", "PPP", 'P', planks));
        add(registry, wood + "_button",
                new ShapelessOreRecipe(group,
                        new ItemStack(button), planks));
        add(registry, wood + "_pressure_plate",
                shaped(group, new ItemStack(pressurePlate),
                        "PP", 'P', planks));
    }

    private static ShapedOreRecipe shaped(
            net.minecraft.util.ResourceLocation group, ItemStack output,
            Object... recipe) {
        return new ShapedOreRecipe(group, output, recipe);
    }

    private static void conversion(IForgeRegistry<IRecipe> registry,
                                   String name, ItemStack output,
                                   Object... inputs) {
        add(registry, name, new ShapelessOreRecipe(
                new net.minecraft.util.ResourceLocation(Tags.MOD_ID,
                        "wood_conversion"), output, inputs));
    }

    private static void conversionCount(
            IForgeRegistry<IRecipe> registry, String name,
            ItemStack output, Object input) {
        conversion(registry, name, output, input);
    }

    private static void add(IForgeRegistry<IRecipe> registry,
                            String name, IRecipe recipe) {
        recipe.setRegistryName(new net.minecraft.util.ResourceLocation(
                Tags.MOD_ID, name));
        if (!registry.containsKey(recipe.getRegistryName())) {
            registry.register(recipe);
        }
    }

    private static net.minecraft.util.ResourceLocation woodGroup(
            String wood) {
        return new net.minecraft.util.ResourceLocation(Tags.MOD_ID,
                wood + "_wood");
    }

    private static Item item(Block block) {
        return Item.getItemFromBlock(block);
    }

    private static void ore(String name, Block... blocks) {
        for (Block block : blocks) {
            Item item = Item.getItemFromBlock(block);
            if (item != Items.AIR) {
                OreDictionary.registerOre(name, new ItemStack(item));
            }
        }
    }

    private static ItemStack vanillaLog(BlockPlanks.EnumType type) {
        Block block = type.getMetadata() < 4 ? Blocks.LOG : Blocks.LOG2;
        return new ItemStack(block, 1, type.getMetadata() & 3);
    }

    private static ItemStack stack(String id) {
        Item item = Item.getByNameOrId(id);
        return item == null ? ItemStack.EMPTY : new ItemStack(item);
    }
}
