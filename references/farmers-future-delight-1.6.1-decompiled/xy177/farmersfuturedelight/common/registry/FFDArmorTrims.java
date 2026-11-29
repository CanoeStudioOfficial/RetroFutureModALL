/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemArmor
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.IRecipe
 *  net.minecraft.item.crafting.Ingredient
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.storage.loot.LootEntry
 *  net.minecraft.world.storage.loot.LootEntryEmpty
 *  net.minecraft.world.storage.loot.LootEntryItem
 *  net.minecraft.world.storage.loot.LootPool
 *  net.minecraft.world.storage.loot.RandomValueRange
 *  net.minecraft.world.storage.loot.conditions.LootCondition
 *  net.minecraft.world.storage.loot.functions.LootFunction
 *  net.minecraft.world.storage.loot.functions.SetCount
 *  net.minecraftforge.event.LootTableLoadEvent
 *  net.minecraftforge.oredict.OreIngredient
 *  net.minecraftforge.oredict.ShapedOreRecipe
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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
import net.minecraftforge.oredict.OreIngredient;
import net.minecraftforge.oredict.ShapedOreRecipe;
import xy177.farmersfuturedelight.api.ArmorTrims;
import xy177.farmersfuturedelight.api.WorkstationRecipes;
import xy177.farmersfuturedelight.common.item.ItemArmorTrimTemplate;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDModernItemLookup;

public final class FFDArmorTrims {
    private static final String MOD = "farmers_future_delight";
    private static final LootCondition[] CONDITIONS = new LootCondition[0];
    private static final Map<ResourceLocation, Template> TEMPLATES = new LinkedHashMap<ResourceLocation, Template>();
    private static final Map<String, LootPoolSpec> LOOT = new LinkedHashMap<String, LootPoolSpec>();
    private static boolean inputsRegistered;
    private static final Ingredient ARMOR;
    private static final Ingredient MATERIAL;

    private FFDArmorTrims() {
    }

    private static Template template(String pattern, String copyBase, String source) {
        Template template = new Template(new ItemArmorTrimTemplate(pattern), copyBase, source);
        TEMPLATES.put(template.item.pattern, template);
        return template;
    }

    private static void chest(Template template, int empty, int count, String ... tables) {
        for (String table : tables) {
            LOOT.put("chests/" + table, new LootPoolSpec(empty, new LootChoice(template, 1, count)));
        }
    }

    public static ItemArmorTrimTemplate[] items() {
        return (ItemArmorTrimTemplate[])TEMPLATES.values().stream().map(template -> template.item).toArray(ItemArmorTrimTemplate[]::new);
    }

    @Nullable
    public static Template getTemplate(ResourceLocation pattern) {
        return TEMPLATES.get(pattern);
    }

    public static boolean isTrimRecipe(WorkstationRecipes.Recipe recipe) {
        return recipe.getType() == WorkstationRecipes.Type.SMITHING && recipe.getIngredients().get(1) == ARMOR && recipe.getIngredients().get(2) == MATERIAL;
    }

    public static void addCopyRecipes(List<IRecipe> recipes) {
        for (Template template : TEMPLATES.values()) {
            ItemStack base = FFDModernItemLookup.resolve("minecraft:" + template.copyBase);
            if (base.func_190926_b()) continue;
            recipes.add((IRecipe)new ShapedOreRecipe(null, new ItemStack((Item)template.item, 2), new Object[]{"#S#", "#C#", "###", Character.valueOf('#'), Items.field_151045_i, Character.valueOf('S'), template.item, Character.valueOf('C'), base}).setMirrored(false).setRegistryName(template.item.getRegistryName()));
        }
    }

    public static void registerInputs() {
        if (inputsRegistered) {
            return;
        }
        FFDArmorTrims.armor(null, new Item[]{Items.field_151024_Q, Items.field_151027_R, Items.field_151026_S, Items.field_151021_T, Items.field_151020_U, Items.field_151023_V, Items.field_151022_W, Items.field_151029_X, FFDItems.TURTLE_HELMET});
        FFDArmorTrims.armor("iron", new Item[]{Items.field_151028_Y, Items.field_151030_Z, Items.field_151165_aa, Items.field_151167_ab});
        FFDArmorTrims.armor("gold", new Item[]{Items.field_151169_ag, Items.field_151171_ah, Items.field_151149_ai, Items.field_151151_aj});
        FFDArmorTrims.armor("diamond", new Item[]{Items.field_151161_ac, Items.field_151163_ad, Items.field_151173_ae, Items.field_151175_af});
        FFDArmorTrims.armor("netherite", FFDItems.NETHERITE_HELMET, FFDItems.NETHERITE_CHESTPLATE, FFDItems.NETHERITE_LEGGINGS, FFDItems.NETHERITE_BOOTS);
        FFDArmorTrims.material("amethyst", FFDItems.effectiveStack(FFDItems.AMETHYST_SHARD), "gemAmethyst", 10116294, false);
        FFDArmorTrims.material("copper", FFDItems.effectiveStack(FFDItems.COPPER_INGOT), "ingotCopper", 11823181, false);
        FFDArmorTrims.material("diamond", new ItemStack(Items.field_151045_i), "gemDiamond", 7269586, true);
        FFDArmorTrims.material("emerald", new ItemStack(Items.field_151166_bC), "gemEmerald", 1155126, false);
        FFDArmorTrims.material("gold", new ItemStack(Items.field_151043_k), "ingotGold", 14594349, true);
        FFDArmorTrims.material("iron", new ItemStack(Items.field_151042_j), "ingotIron", 0xECECEC, true);
        FFDArmorTrims.material("lapis", new ItemStack(Items.field_151100_aR, 1, 4), "gemLapis", 4288151, false);
        FFDArmorTrims.material("netherite", FFDItems.effectiveStack(FFDItems.NETHERITE_INGOT), "ingotNetherite", 6445145, true);
        FFDArmorTrims.material("quartz", new ItemStack(Items.field_151128_bU), "gemQuartz", 14931140, false);
        FFDArmorTrims.material("redstone", new ItemStack(Items.field_151137_ax), "dustRedstone", 9901575, false);
        inputsRegistered = true;
    }

    static void registerRecipes() {
        FFDArmorTrims.registerInputs();
        for (Template template : TEMPLATES.values()) {
            ResourceLocation id = template.recipeId();
            if (WorkstationRecipes.get(WorkstationRecipes.Type.SMITHING, id) != null) continue;
            WorkstationRecipes.register(WorkstationRecipes.Type.SMITHING, id, Arrays.asList(Ingredient.func_193367_a((Item)template.item), ARMOR, MATERIAL), inputs -> {
                ArmorTrims.Material material = ArmorTrims.findMaterial((ItemStack)inputs.get(2));
                return material == null ? ItemStack.field_190927_a : ArmorTrims.apply((ItemStack)inputs.get(1), template.item.pattern, material.id);
            }, 1, 0.0f);
        }
    }

    private static void armor(@Nullable String material, Item ... items) {
        ResourceLocation id = material == null ? null : new ResourceLocation("minecraft", material);
        for (Item item : items) {
            if (!FFDItems.isItemRegistered(item)) continue;
            ArmorTrims.registerArmor(item, ((ItemArmor)item).field_77881_a, id);
        }
    }

    private static void material(String name, ItemStack stack, String ore, int color, boolean darker) {
        OreIngredient dictionary = new OreIngredient(ore);
        OreIngredient input = stack.func_190926_b() ? dictionary : FFDArmorTrims.trimMaterialIngredient(stack, (Ingredient)dictionary);
        String path = "textures/palettes/trim/" + name;
        ArmorTrims.registerMaterial(new ResourceLocation("minecraft", name), (Ingredient)input, "trim_material.farmers_future_delight." + name, color, new ResourceLocation(MOD, path + ".png"), darker ? new ResourceLocation(MOD, path + "_darker.png") : null);
    }

    private static Ingredient trimMaterialIngredient(ItemStack stack, final Ingredient dictionary) {
        final Ingredient base = Ingredient.func_193369_a((ItemStack[])new ItemStack[]{stack});
        return new Ingredient(0){

            public boolean apply(@Nullable ItemStack input) {
                return base.apply(input) || dictionary.apply(input);
            }

            public ItemStack[] func_193365_a() {
                return (ItemStack[])Stream.concat(Arrays.stream(base.func_193365_a()), Arrays.stream(dictionary.func_193365_a())).toArray(ItemStack[]::new);
            }

            public boolean isSimple() {
                return false;
            }
        };
    }

    public static void addLoot(LootTableLoadEvent event) {
        ResourceLocation id = event.getName();
        String domain = id.func_110624_b();
        if (!"minecraft".equals(domain) && !MOD.equals(domain)) {
            return;
        }
        LootPoolSpec spec = LOOT.get(id.func_110623_a());
        if (spec == null || event.getTable().getPool("farmers_future_delight:armor_trims") != null) {
            return;
        }
        ArrayList<Object> entries = new ArrayList<Object>();
        if (spec.empty > 0) {
            entries.add(new LootEntryEmpty(spec.empty, 0, CONDITIONS, "farmers_future_delight:empty"));
        }
        for (LootChoice choice : spec.choices) {
            LootFunction[] lootFunctionArray;
            if (choice.count > 1) {
                LootFunction[] lootFunctionArray2 = new LootFunction[1];
                lootFunctionArray = lootFunctionArray2;
                lootFunctionArray2[0] = new SetCount(CONDITIONS, new RandomValueRange((float)choice.count));
            } else {
                lootFunctionArray = new LootFunction[]{};
            }
            LootFunction[] functions = lootFunctionArray;
            entries.add(new LootEntryItem((Item)choice.template.item, choice.weight, 0, functions, CONDITIONS, choice.template.item.getRegistryName().toString()));
        }
        event.getTable().addPool(new LootPool(entries.toArray(new LootEntry[0]), CONDITIONS, new RandomValueRange(1.0f), new RandomValueRange(0.0f), "farmers_future_delight:armor_trims"));
    }

    static {
        ARMOR = new Ingredient(0){

            public boolean apply(@Nullable ItemStack stack) {
                return ArmorTrims.getArmor(stack) != null;
            }

            public ItemStack[] func_193365_a() {
                return (ItemStack[])ArmorTrims.getArmorItems().stream().map(ItemStack::new).toArray(ItemStack[]::new);
            }

            public boolean isSimple() {
                return false;
            }
        };
        MATERIAL = new Ingredient(0){

            public boolean apply(@Nullable ItemStack stack) {
                return ArmorTrims.findMaterial(stack) != null;
            }

            public ItemStack[] func_193365_a() {
                return (ItemStack[])ArmorTrims.getMaterials().stream().flatMap(material -> Arrays.stream(material.input.func_193365_a())).filter(stack -> !stack.func_190926_b()).toArray(ItemStack[]::new);
            }

            public boolean isSimple() {
                return false;
            }
        };
        Template sentry = FFDArmorTrims.template("sentry", "cobblestone", "pillager_outpost");
        Template dune = FFDArmorTrims.template("dune", "sandstone", "desert_pyramid");
        Template coast = FFDArmorTrims.template("coast", "cobblestone", "shipwreck");
        Template wild = FFDArmorTrims.template("wild", "mossy_cobblestone", "jungle_temple");
        Template ward = FFDArmorTrims.template("ward", "cobbled_deepslate", "ancient_city");
        Template eye = FFDArmorTrims.template("eye", "end_stone", "stronghold");
        Template vex = FFDArmorTrims.template("vex", "cobblestone", "woodland_mansion");
        Template tide = FFDArmorTrims.template("tide", "prismarine", "elder_guardian");
        Template snout = FFDArmorTrims.template("snout", "blackstone", "bastion");
        Template rib = FFDArmorTrims.template("rib", "netherrack", "nether_bridge");
        Template spire = FFDArmorTrims.template("spire", "purpur_block", "end_city");
        FFDArmorTrims.template("wayfinder", "terracotta", "trail_ruins_rare");
        FFDArmorTrims.template("shaper", "terracotta", "trail_ruins_rare");
        Template silence = FFDArmorTrims.template("silence", "cobbled_deepslate", "ancient_city");
        FFDArmorTrims.template("raiser", "terracotta", "trail_ruins_rare");
        FFDArmorTrims.template("host", "terracotta", "trail_ruins_rare");
        FFDArmorTrims.chest(sentry, 3, 2, "pillager_outpost");
        FFDArmorTrims.chest(dune, 6, 2, "desert_pyramid");
        FFDArmorTrims.chest(coast, 5, 2, "shipwreck_map", "shipwreck_supply", "shipwreck_treasure");
        FFDArmorTrims.chest(wild, 2, 2, "jungle_temple");
        LOOT.put("chests/ancient_city", new LootPoolSpec(75, new LootChoice(ward, 4, 1), new LootChoice(silence, 1, 1)));
        FFDArmorTrims.chest(eye, 9, 1, "stronghold_corridor");
        FFDArmorTrims.chest(eye, 0, 1, "stronghold_library");
        FFDArmorTrims.chest(vex, 1, 1, "woodland_mansion");
        FFDArmorTrims.chest(snout, 11, 1, "bastion_bridge", "bastion_hoglin_stable", "bastion_other", "bastion_treasure");
        FFDArmorTrims.chest(rib, 14, 1, "nether_bridge");
        FFDArmorTrims.chest(spire, 14, 1, "end_city_treasure");
        LOOT.put("entities/elder_guardian", new LootPoolSpec(4, new LootChoice(tide, 1, 1)));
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

        LootPoolSpec(int empty, LootChoice ... choices) {
            this.empty = empty;
            this.choices = choices;
        }
    }

    public static final class Template {
        public final ItemArmorTrimTemplate item;
        public final String copyBase;
        public final String source;

        private Template(ItemArmorTrimTemplate item, String copyBase, String source) {
            this.item = item;
            this.copyBase = copyBase;
            this.source = source;
        }

        public ResourceLocation recipeId() {
            return new ResourceLocation(FFDArmorTrims.MOD, this.item.getRegistryName().func_110623_a() + "_smithing_trim");
        }

        public String translationKey() {
            return "trim_pattern.farmers_future_delight." + this.item.pattern.func_110623_a();
        }
    }
}

