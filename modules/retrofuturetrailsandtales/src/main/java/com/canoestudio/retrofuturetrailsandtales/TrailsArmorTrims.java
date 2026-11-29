package com.canoestudio.retrofuturetrailsandtales;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Stream;

import javax.annotation.Nullable;

import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.loot.LootEntry;
import net.minecraft.world.storage.loot.LootEntryEmpty;
import net.minecraft.world.storage.loot.LootEntryItem;
import net.minecraft.world.storage.loot.LootPool;
import net.minecraft.world.storage.loot.RandomValueRange;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunction;
import net.minecraft.world.storage.loot.functions.SetCount;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.oredict.OreIngredient;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraftforge.registries.IForgeRegistry;

import com.canoestudio.retrofuturecore.api.ArmorTrims;
import com.canoestudio.retrofuturecore.api.WorkstationRecipes;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import com.canoestudio.retrofuturetrailsandtales.item.ItemArmorTrimTemplate;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class TrailsArmorTrims {
    private static final LootCondition[] CONDITIONS = new LootCondition[0];
    private static final Map<ResourceLocation, Template> TEMPLATES =
            new LinkedHashMap<>();
    private static final Map<String, LootPoolSpec> LOOT =
            new LinkedHashMap<>();
    private static boolean inputsRegistered;
    private static final Ingredient ARMOR = new Ingredient(0) {
        @Override
        public boolean apply(@Nullable ItemStack stack) {
            return ArmorTrims.getArmor(stack) != null;
        }

        @Override
        public ItemStack[] getMatchingStacks() {
            return ArmorTrims.getArmorItems().stream()
                    .map(ItemStack::new).toArray(ItemStack[]::new);
        }

        @Override
        public boolean isSimple() {
            return false;
        }
    };
    private static final Ingredient MATERIAL = new Ingredient(0) {
        @Override
        public boolean apply(@Nullable ItemStack stack) {
            return ArmorTrims.findMaterial(stack) != null;
        }

        @Override
        public ItemStack[] getMatchingStacks() {
            return ArmorTrims.getMaterials().stream()
                    .flatMap(material ->
                            Arrays.stream(material.input.getMatchingStacks()))
                    .filter(stack -> !stack.isEmpty())
                    .toArray(ItemStack[]::new);
        }

        @Override
        public boolean isSimple() {
            return false;
        }
    };

    public static final Template SENTRY =
            template("sentry", "cobblestone", "pillager_outpost");
    public static final Template DUNE =
            template("dune", "sandstone", "desert_pyramid");
    public static final Template COAST =
            template("coast", "cobblestone", "shipwreck");
    public static final Template WILD =
            template("wild", "mossy_cobblestone", "jungle_temple");
    public static final Template WARD =
            template("ward", "cobbled_deepslate", "ancient_city");
    public static final Template EYE =
            template("eye", "end_stone", "stronghold");
    public static final Template VEX =
            template("vex", "cobblestone", "woodland_mansion");
    public static final Template TIDE =
            template("tide", "prismarine", "elder_guardian");
    public static final Template SNOUT =
            template("snout", "blackstone", "bastion");
    public static final Template RIB =
            template("rib", "netherrack", "nether_bridge");
    public static final Template SPIRE =
            template("spire", "purpur_block", "end_city");
    public static final Template WAYFINDER =
            template("wayfinder", "terracotta", "trail_ruins_rare");
    public static final Template SHAPER =
            template("shaper", "terracotta", "trail_ruins_rare");
    public static final Template SILENCE =
            template("silence", "cobbled_deepslate", "ancient_city");
    public static final Template RAISER =
            template("raiser", "terracotta", "trail_ruins_rare");
    public static final Template HOST =
            template("host", "terracotta", "trail_ruins_rare");

    static {
        chest(SENTRY, 3, 2, "pillager_outpost");
        chest(DUNE, 6, 2, "desert_pyramid");
        chest(COAST, 5, 2, "shipwreck_map", "shipwreck_supply",
                "shipwreck_treasure");
        chest(WILD, 2, 2, "jungle_temple");
        LOOT.put("chests/ancient_city", new LootPoolSpec(75,
                new LootChoice(WARD, 4, 1),
                new LootChoice(SILENCE, 1, 1)));
        chest(EYE, 9, 1, "stronghold_corridor");
        chest(EYE, 0, 1, "stronghold_library");
        chest(VEX, 1, 1, "woodland_mansion");
        chest(SNOUT, 11, 1, "bastion_bridge", "bastion_hoglin_stable",
                "bastion_other", "bastion_treasure");
        chest(RIB, 14, 1, "nether_bridge");
        chest(SPIRE, 14, 1, "end_city_treasure");
        LOOT.put("entities/elder_guardian", new LootPoolSpec(4,
                new LootChoice(TIDE, 1, 1)));
    }

    private TrailsArmorTrims() {
    }

    public static void registerItems(
            IForgeRegistry<Item> registry) {
        for (Template template : TEMPLATES.values()) {
            registry.register(template.item);
        }
    }

    public static void register() {
        registerInputs();
        for (Template template : TEMPLATES.values()) {
            ResourceLocation id = template.recipeId();
            if (WorkstationRecipes.get(WorkstationRecipes.Type.SMITHING,
                    id) == null) {
                WorkstationRecipes.register(
                        WorkstationRecipes.Type.SMITHING, id,
                        Arrays.asList(Ingredient.fromItem(template.item),
                                ARMOR, MATERIAL),
                        inputs -> {
                            ArmorTrims.Material material =
                                    ArmorTrims.findMaterial(inputs.get(2));
                            return material == null ? ItemStack.EMPTY
                                    : ArmorTrims.apply(inputs.get(1),
                                    template.item.pattern, material.id);
                        }, 1, 0.0F);
            }
        }
    }

    public static void addCopyRecipes(List<IRecipe> recipes) {
        for (Template template : TEMPLATES.values()) {
            ItemStack base = modernStack(template.copyBase);
            if (base.isEmpty()) {
                continue;
            }
            recipes.add(new ShapedOreRecipe(null,
                    new ItemStack(template.item, 2),
                    "#S#", "#C#", "###",
                    '#', Items.IRON_INGOT,
                    'S', template.item,
                    'C', base)
                    .setMirrored(false)
                    .setRegistryName(template.item.getRegistryName()));
        }
    }

    @SubscribeEvent
    public static void addLoot(LootTableLoadEvent event) {
        ResourceLocation id = event.getName();
        if (!"minecraft".equals(id.getNamespace())
                && !Tags.MOD_ID.equals(id.getNamespace())) {
            return;
        }
        LootPoolSpec spec = LOOT.get(id.getPath());
        if (spec == null || event.getTable().getPool(
                Tags.MOD_ID + ":armor_trims") != null) {
            return;
        }
        List<LootEntry> entries = new ArrayList<>();
        if (spec.empty > 0) {
            entries.add(new LootEntryEmpty(spec.empty, 0, CONDITIONS,
                    Tags.MOD_ID + ":empty"));
        }
        for (LootChoice choice : spec.choices) {
            LootFunction[] functions = choice.count > 1
                    ? new LootFunction[] {new SetCount(CONDITIONS,
                    new RandomValueRange(choice.count))}
                    : new LootFunction[0];
            entries.add(new LootEntryItem(choice.template.item,
                    choice.weight, 0, functions, CONDITIONS,
                    choice.template.item.getRegistryName().toString()));
        }
        event.getTable().addPool(new LootPool(
                entries.toArray(new LootEntry[0]), CONDITIONS,
                new RandomValueRange(1.0F), new RandomValueRange(0.0F),
                Tags.MOD_ID + ":armor_trims"));
    }

    @Nullable
    public static Template getTemplate(ResourceLocation pattern) {
        return TEMPLATES.get(pattern);
    }

    public static ItemArmorTrimTemplate[] items() {
        return TEMPLATES.values().stream().map(template -> template.item)
                .toArray(ItemArmorTrimTemplate[]::new);
    }

    private static Template template(String pattern,
                                     String copyBase,
                                     String source) {
        ItemArmorTrimTemplate item =
                new ItemArmorTrimTemplate(pattern);
        Template template = new Template(item, copyBase, source);
        ArmorTrims.registerPattern(item.pattern,
                template.translationKey());
        ArmorTrims.registerTemplate(item, item.pattern,
                "jei." + Tags.MOD_ID + ".armor_trim.source." + source);
        TEMPLATES.put(item.pattern, template);
        return template;
    }

    private static void chest(Template template, int empty, int count,
                              String... tables) {
        for (String table : tables) {
            LOOT.put("chests/" + table,
                    new LootPoolSpec(empty,
                            new LootChoice(template, 1, count)));
        }
    }

    private static void registerInputs() {
        if (inputsRegistered) {
            return;
        }
        armor(null, Items.LEATHER_HELMET, Items.LEATHER_CHESTPLATE,
                Items.LEATHER_LEGGINGS, Items.LEATHER_BOOTS,
                Items.CHAINMAIL_HELMET, Items.CHAINMAIL_CHESTPLATE,
                Items.CHAINMAIL_LEGGINGS, Items.CHAINMAIL_BOOTS);
        Item turtle = Item.getByNameOrId(
                "retrofutureupdateaquatic:turtle_helmet");
        if (turtle != null) {
            armor(null, turtle);
        }
        armor("iron", Items.IRON_HELMET, Items.IRON_CHESTPLATE,
                Items.IRON_LEGGINGS, Items.IRON_BOOTS);
        armor("gold", Items.GOLDEN_HELMET, Items.GOLDEN_CHESTPLATE,
                Items.GOLDEN_LEGGINGS, Items.GOLDEN_BOOTS);
        armor("diamond", Items.DIAMOND_HELMET, Items.DIAMOND_CHESTPLATE,
                Items.DIAMOND_LEGGINGS, Items.DIAMOND_BOOTS);
        armor("netherite", RFCItems.NETHERITE_HELMET,
                RFCItems.NETHERITE_CHESTPLATE,
                RFCItems.NETHERITE_LEGGINGS,
                RFCItems.NETHERITE_BOOTS);
        material("amethyst", effective(RFCItems.AMETHYST_SHARD),
                "gemAmethyst", 10116294, false);
        material("copper", effective(RFCItems.COPPER_INGOT),
                "ingotCopper", 11823181, false);
        material("diamond", new ItemStack(Items.DIAMOND),
                "gemDiamond", 7269586, true);
        material("emerald", new ItemStack(Items.EMERALD),
                "gemEmerald", 1155126, false);
        material("gold", new ItemStack(Items.GOLD_INGOT),
                "ingotGold", 14594349, true);
        material("iron", new ItemStack(Items.IRON_INGOT),
                "ingotIron", 0xECECEC, true);
        material("lapis", new ItemStack(Items.DYE, 1, 4),
                "gemLapis", 4288151, false);
        material("netherite", effective(RFCItems.NETHERITE_INGOT),
                "ingotNetherite", 6445145, true);
        material("quartz", new ItemStack(Items.QUARTZ),
                "gemQuartz", 14931140, false);
        material("redstone", new ItemStack(Items.REDSTONE),
                "dustRedstone", 9901575, false);
        inputsRegistered = true;
    }

    private static void armor(@Nullable String material, Item... items) {
        ResourceLocation id = material == null ? null
                : new ResourceLocation("minecraft", material);
        for (Item item : items) {
            if (item instanceof ItemArmor) {
                ArmorTrims.registerArmor(item,
                        ((ItemArmor) item).armorType, id);
            }
        }
    }

    private static void material(String name, ItemStack stack, String ore,
                                 int color, boolean darker) {
        Ingredient input = stack.isEmpty()
                ? new OreIngredient(ore)
                : combine(Ingredient.fromStacks(stack),
                new OreIngredient(ore));
        String path = "textures/palettes/trim/" + name;
        ArmorTrims.registerMaterial(new ResourceLocation("minecraft", name),
                input, "trim_material." + Tags.MOD_ID + "." + name, color,
                new ResourceLocation(Tags.MOD_ID, path + ".png"),
                darker ? new ResourceLocation(Tags.MOD_ID,
                        path + "_darker.png") : null);
    }

    private static Ingredient combine(Ingredient first,
                                      Ingredient second) {
        return new Ingredient(0) {
            @Override
            public boolean apply(@Nullable ItemStack input) {
                return first.apply(input) || second.apply(input);
            }

            @Override
            public ItemStack[] getMatchingStacks() {
                return Stream.concat(Arrays.stream(first.getMatchingStacks()),
                        Arrays.stream(second.getMatchingStacks()))
                        .toArray(ItemStack[]::new);
            }

            @Override
            public boolean isSimple() {
                return false;
            }
        };
    }

    private static ItemStack effective(Item item) {
        Item resolved = RFCItems.effectiveItem(item);
        return resolved == null ? ItemStack.EMPTY : new ItemStack(resolved);
    }

    private static ItemStack modernStack(String path) {
        Item item = Item.getByNameOrId("minecraft:" + path);
        if (item == null) {
            item = Item.getByNameOrId("retrofuturelushcave:" + path);
        }
        if (item == null) {
            item = Item.getByNameOrId("retrofuturenetherupdate:" + path);
        }
        return item == null ? ItemStack.EMPTY : new ItemStack(item);
    }

    private static final class LootChoice {
        final Template template;
        final int weight;
        final int count;

        LootChoice(Template template, int weight, int count) {
            this.template = template;
            this.weight = weight;
            this.count = count;
        }
    }

    private static final class LootPoolSpec {
        final int empty;
        final LootChoice[] choices;

        LootPoolSpec(int empty, LootChoice... choices) {
            this.empty = empty;
            this.choices = choices;
        }
    }

    public static final class Template {
        public final ItemArmorTrimTemplate item;
        public final String copyBase;
        public final String source;

        Template(ItemArmorTrimTemplate item, String copyBase,
                 String source) {
            this.item = item;
            this.copyBase = copyBase;
            this.source = source;
        }

        public ResourceLocation recipeId() {
            return new ResourceLocation(Tags.MOD_ID,
                    item.getRegistryName().getPath() + "_smithing_trim");
        }

        public String translationKey() {
            return "trim_pattern." + Tags.MOD_ID + "."
                    + item.pattern.getPath();
        }
    }
}
