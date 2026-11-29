/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  javax.annotation.Nullable
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.enchantment.EnchantmentData
 *  net.minecraft.enchantment.EnchantmentHelper
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.init.Items
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.ItemArmor
 *  net.minecraft.item.ItemArmor$ArmorMaterial
 *  net.minecraft.item.ItemEnchantedBook
 *  net.minecraft.item.ItemMap
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.JsonToNBT
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.potion.Potion
 *  net.minecraft.potion.PotionType
 *  net.minecraft.potion.PotionUtils
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.WeightedRandom
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.village.MerchantRecipe
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  net.minecraftforge.oredict.OreDictionary
 *  net.minecraftforge.registries.IForgeRegistryEntry
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.registry;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemEnchantedBook;
import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionType;
import net.minecraft.potion.PotionUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.WeightedRandom;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.registries.IForgeRegistryEntry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.common.item.FFDMapDecorations;
import xy177.farmersfuturedelight.common.item.ItemLeatherHorseArmor;
import xy177.farmersfuturedelight.common.item.ItemSuspiciousStew;
import xy177.farmersfuturedelight.common.registry.FFDModernItemLookup;
import xy177.farmersfuturedelight.common.registry.FFDModernMerchantRecipe;
import xy177.farmersfuturedelight.common.worldgen.FFDExplorationMaps;

final class FFDTradeItemModifiers {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Trade Data");
    private static final Set<String> TRADED_EQUIPMENT = new HashSet<String>();
    private static final List<Enchantment> TRADEABLE_ENCHANTMENTS = new ArrayList<Enchantment>();
    private static final Set<Enchantment> DOUBLE_PRICE_ENCHANTMENTS = new HashSet<Enchantment>();
    private static final List<PotionType> TRADEABLE_POTIONS = new ArrayList<PotionType>();
    private static final Set<String> REPORTED = new HashSet<String>();
    private static boolean loaded;

    private FFDTradeItemModifiers() {
    }

    static ItemStack stack(JsonObject definition) {
        return FFDTradeItemModifiers.stack(definition, new Random(0L));
    }

    static ItemStack stack(JsonObject definition, Random random) {
        JsonObject components;
        ItemStack stack = FFDTradeItemModifiers.resolveBase(definition, random);
        if (stack.func_190926_b()) {
            return stack;
        }
        int count = FFDTradeItemModifiers.chooseInt(definition, "count", random, 1);
        int metadata = FFDTradeItemModifiers.chooseInt(definition, "meta", random, stack.func_77960_j());
        ItemStack selected = new ItemStack(stack.func_77973_b(), count, metadata);
        if (stack.func_77942_o()) {
            selected.func_77982_d(stack.func_77978_p().func_74737_b());
        }
        stack = selected;
        if (definition.has("nbt")) {
            stack.func_77982_d(FFDTradeItemModifiers.chooseNbt(definition.get("nbt"), random));
        }
        if (definition.has("components") && (components = definition.getAsJsonObject("components")).has("minecraft:potion_contents")) {
            String potion = components.getAsJsonObject("minecraft:potion_contents").get("potion").getAsString();
            ResourceLocation id = new ResourceLocation(potion);
            if (!PotionType.field_185176_a.func_148741_d((Object)id)) {
                return ItemStack.field_190927_a;
            }
            PotionUtils.func_185188_a((ItemStack)stack, (PotionType)((PotionType)PotionType.field_185176_a.func_82594_a((Object)id)));
        }
        return stack;
    }

    private static ItemStack resolveBase(JsonObject definition, Random random) {
        ArrayList<ItemStack> candidates = new ArrayList<ItemStack>();
        if (definition.has("items")) {
            for (JsonElement element : definition.getAsJsonArray("items")) {
                JsonObject candidate;
                if (element.isJsonPrimitive()) {
                    candidates.add(FFDModernItemLookup.resolve(element.getAsString()));
                    continue;
                }
                if (!element.isJsonObject() || !(candidate = element.getAsJsonObject()).has("id")) continue;
                candidates.add(FFDTradeItemModifiers.resolveCandidate(candidate, random));
            }
        } else if (definition.has("ore")) {
            JsonElement ores = definition.get("ore");
            if (ores.isJsonArray()) {
                for (JsonElement element : ores.getAsJsonArray()) {
                    FFDTradeItemModifiers.addOreCandidates(candidates, element.getAsString());
                }
            } else {
                FFDTradeItemModifiers.addOreCandidates(candidates, ores.getAsString());
            }
        } else if (definition.has("id")) {
            JsonElement id = definition.get("id");
            if (id.isJsonArray()) {
                for (JsonElement element : id.getAsJsonArray()) {
                    if (!element.isJsonPrimitive()) continue;
                    candidates.add(FFDModernItemLookup.resolve(element.getAsString()));
                }
            } else {
                candidates.add(FFDModernItemLookup.resolve(id.getAsString()));
            }
        }
        candidates.removeIf(ItemStack::func_190926_b);
        return candidates.isEmpty() ? ItemStack.field_190927_a : ((ItemStack)candidates.get(random.nextInt(candidates.size()))).func_77946_l();
    }

    private static ItemStack resolveCandidate(JsonObject candidate, Random random) {
        ItemStack stack = FFDModernItemLookup.resolve(candidate.get("id").getAsString());
        if (stack.func_190926_b()) {
            return stack;
        }
        int metadata = candidate.has("meta") ? FFDTradeItemModifiers.chooseIntValue(candidate.get("meta"), random, stack.func_77960_j()) : stack.func_77960_j();
        ItemStack result = new ItemStack(stack.func_77973_b(), 1, metadata);
        if (candidate.has("nbt")) {
            result.func_77982_d(FFDTradeItemModifiers.chooseNbt(candidate.get("nbt"), random));
        }
        return result;
    }

    private static void addOreCandidates(List<ItemStack> candidates, String oreName) {
        NonNullList ores = OreDictionary.getOres((String)oreName, (boolean)false);
        for (ItemStack stack : ores) {
            if (stack.func_190926_b()) continue;
            candidates.add(stack.func_77946_l());
        }
    }

    @Nullable
    static MerchantRecipe create(JsonObject definition, Random random, boolean modernVillager) {
        return FFDTradeItemModifiers.create(definition, random, modernVillager, null);
    }

    @Nullable
    static MerchantRecipe create(JsonObject definition, Random random, boolean modernVillager, @Nullable EntityVillager merchant) {
        int maxUses;
        int baseCount;
        FFDTradeItemModifiers.load();
        JsonObject wants = definition.getAsJsonObject("wants");
        ItemStack input = FFDTradeItemModifiers.stack(wants, random);
        ItemStack secondary = definition.has("additional_wants") ? FFDTradeItemModifiers.stack(definition.getAsJsonObject("additional_wants"), random) : ItemStack.field_190927_a;
        ItemStack output = FFDTradeItemModifiers.stack(definition.getAsJsonObject("gives"), random);
        if (input.func_190926_b() || output.func_190926_b() || definition.has("additional_wants") && secondary.func_190926_b()) {
            return null;
        }
        int additionalCost = 0;
        if (definition.has("given_item_modifier")) {
            JsonArray modifiers;
            JsonElement modifier = definition.get("given_item_modifier");
            if (modifier.isJsonArray()) {
                modifiers = modifier.getAsJsonArray();
            } else {
                modifiers = new JsonArray();
                modifiers.add(modifier);
            }
            for (JsonElement element : modifiers) {
                JsonObject rule = element.getAsJsonObject();
                String type = rule.get("type").getAsString();
                if ("minecraft:set_potion".equals(type)) {
                    ResourceLocation id = new ResourceLocation(rule.get("id").getAsString());
                    if (!PotionType.field_185176_a.func_148741_d((Object)id)) {
                        return null;
                    }
                    PotionUtils.func_185188_a((ItemStack)output, (PotionType)((PotionType)PotionType.field_185176_a.func_82594_a((Object)id)));
                    continue;
                }
                if ("minecraft:enchant_with_levels".equals(type)) {
                    JsonObject levels = rule.getAsJsonObject("levels");
                    int minimum = levels.get("min").getAsInt();
                    int level = minimum + random.nextInt(levels.get("max").getAsInt() - minimum + 1);
                    for (EnchantmentData enchantment : FFDTradeItemModifiers.enchantments(random, output, level)) {
                        output.func_77966_a(enchantment.field_76302_b, enchantment.field_76303_c);
                    }
                    if (!FFDTradeItemModifiers.additionalPrice(rule)) continue;
                    additionalCost = level;
                    continue;
                }
                if ("minecraft:enchant_randomly".equals(type)) {
                    if (TRADEABLE_ENCHANTMENTS.isEmpty()) {
                        return null;
                    }
                    Enchantment enchantment = TRADEABLE_ENCHANTMENTS.get(random.nextInt(TRADEABLE_ENCHANTMENTS.size()));
                    int level = enchantment.func_77319_d() + random.nextInt(enchantment.func_77325_b() - enchantment.func_77319_d() + 1);
                    if (output.func_77973_b() == Items.field_151122_aG || output.func_77973_b() == Items.field_151134_bR) {
                        output = new ItemStack(Items.field_151134_bR);
                        ItemEnchantedBook.func_92115_a((ItemStack)output, (EnchantmentData)new EnchantmentData(enchantment, level));
                    } else {
                        output.func_77966_a(enchantment, level);
                    }
                    if (FFDTradeItemModifiers.additionalPrice(rule)) {
                        additionalCost = 2 + random.nextInt(5 + level * 10) + 3 * level;
                    }
                    if (!definition.has("double_trade_price_enchantments") || !DOUBLE_PRICE_ENCHANTMENTS.contains(enchantment)) continue;
                    additionalCost *= 2;
                    continue;
                }
                if ("minecraft:set_random_potion".equals(type)) {
                    if (TRADEABLE_POTIONS.isEmpty()) {
                        return null;
                    }
                    PotionUtils.func_185188_a((ItemStack)output, (PotionType)TRADEABLE_POTIONS.get(random.nextInt(TRADEABLE_POTIONS.size())));
                    continue;
                }
                if ("minecraft:set_stew_effect".equals(type)) {
                    if (!(output.func_77973_b() instanceof ItemSuspiciousStew)) {
                        return null;
                    }
                    JsonArray effects = rule.getAsJsonArray("effects");
                    JsonObject selected = effects.get(random.nextInt(effects.size())).getAsJsonObject();
                    Potion effect = Potion.func_180142_b((String)selected.get("type").getAsString());
                    if (effect == null) {
                        return null;
                    }
                    int duration = selected.get("duration").getAsInt();
                    NBTTagCompound entry = new NBTTagCompound();
                    entry.func_74778_a("EffectId", effect.getRegistryName().toString());
                    entry.func_74768_a("Duration", effect.func_76403_b() ? duration : duration * 20);
                    NBTTagList entries = new NBTTagList();
                    entries.func_74742_a((NBTBase)entry);
                    output.func_77983_a("Effects", (NBTBase)entries);
                    continue;
                }
                if ("minecraft:set_random_dyes".equals(type)) {
                    if (!(output.func_77973_b() instanceof ItemLeatherHorseArmor || output.func_77973_b() instanceof ItemArmor && ((ItemArmor)output.func_77973_b()).func_82812_d() == ItemArmor.ArmorMaterial.LEATHER)) {
                        return null;
                    }
                    int dyes = 1 + (random.nextFloat() < 0.75f ? 1 : 0) + (random.nextFloat() < 0.75f ? 1 : 0);
                    FFDTradeItemModifiers.dyeArmor(output, random, dyes);
                    continue;
                }
                if ("minecraft:exploration_map".equals(type)) {
                    if (merchant == null || !(merchant.field_70170_p instanceof WorldServer)) {
                        return null;
                    }
                    BlockPos position = FFDExplorationMaps.find((WorldServer)merchant.field_70170_p, merchant.func_180425_c(), rule);
                    if (position == null) {
                        return null;
                    }
                    byte zoom = (byte)(rule.has("zoom") ? rule.get("zoom").getAsInt() : 2);
                    output = ItemMap.func_190906_a((World)merchant.field_70170_p, (double)position.func_177958_n(), (double)position.func_177952_p(), (byte)zoom, (boolean)true, (boolean)true);
                    ItemMap.func_190905_a((World)merchant.field_70170_p, (ItemStack)output);
                    FFDMapDecorations.addTarget(output, merchant.field_70170_p, position, rule.has("decoration") ? rule.get("decoration").getAsString() : "minecraft:mansion");
                    String name = definition.getAsJsonObject("gives").get("id").getAsString();
                    output.func_190924_f("ffd.map." + new ResourceLocation(name).func_110623_a());
                    continue;
                }
                if ("minecraft:filtered".equals(type)) {
                    JsonObject predicates = rule.getAsJsonObject("item_filter").getAsJsonObject("predicates");
                    if (predicates.has("minecraft:map_id")) {
                        if (output.func_77973_b() instanceof ItemMap) continue;
                        return null;
                    }
                    if (predicates.has("minecraft:enchantments") || predicates.has("minecraft:stored_enchantments")) {
                        if (output.func_77948_v() || ItemEnchantedBook.func_92110_g((ItemStack)output).func_74745_c() != 0) continue;
                        return null;
                    }
                    if (predicates.has("minecraft:dyed_color")) {
                        if (!(output.func_77973_b() instanceof ItemLeatherHorseArmor ? !ItemLeatherHorseArmor.hasColor(output) : !(output.func_77973_b() instanceof ItemArmor) || !((ItemArmor)output.func_77973_b()).func_82816_b_(output))) continue;
                        return null;
                    }
                    if (REPORTED.add(rule.toString())) {
                        LOGGER.warn("Unsupported trade item filter {}; affected offer skipped", (Object)rule);
                    }
                    return null;
                }
                if (REPORTED.add(type)) {
                    LOGGER.warn("Trade modifier {} still requires an adapter; affected offers are skipped", (Object)type);
                }
                return null;
            }
        }
        if ((baseCount = input.func_190916_E()) + additionalCost < 1) {
            return null;
        }
        input.func_190920_e(Math.min(input.func_77976_d(), baseCount + additionalCost));
        int n = maxUses = definition.has("max_uses") ? FFDTradeItemModifiers.chooseIntValue(definition.get("max_uses"), random, 4) : 4;
        if (maxUses < 1 || maxUses > 1000000) {
            return null;
        }
        MerchantRecipe recipe = new MerchantRecipe(input, secondary, output, 0, maxUses);
        if (!modernVillager) {
            return recipe;
        }
        NBTTagCompound compound = recipe.func_77395_g();
        NBTTagCompound data = new NBTTagCompound();
        data.func_74768_a("experience", definition.has("xp") ? FFDTradeItemModifiers.chooseIntValue(definition.get("xp"), random, 1) : 1);
        data.func_74776_a("priceMultiplier", definition.has("reputation_discount") ? definition.get("reputation_discount").getAsFloat() : 0.0f);
        compound.func_74782_a("farmers_future_delight:offer", (NBTBase)data);
        return new FFDModernMerchantRecipe(compound);
    }

    private static boolean additionalPrice(JsonObject modifier) {
        return modifier.has("include_additional_cost_component") && modifier.get("include_additional_cost_component").getAsBoolean();
    }

    private static int chooseInt(JsonObject entry, String key, Random random, int defaultValue) {
        if (entry.has(key)) {
            return FFDTradeItemModifiers.chooseIntValue(entry.get(key), random, defaultValue);
        }
        String capitalized = Character.toUpperCase(key.charAt(0)) + key.substring(1);
        String minimumKey = "min" + capitalized;
        String maximumKey = "max" + capitalized;
        if (entry.has(minimumKey) || entry.has(maximumKey)) {
            int minimum = entry.has(minimumKey) ? entry.get(minimumKey).getAsInt() : defaultValue;
            int maximum = entry.has(maximumKey) ? entry.get(maximumKey).getAsInt() : minimum;
            return FFDTradeItemModifiers.chooseInt(minimum, maximum, random);
        }
        return defaultValue;
    }

    private static int chooseIntValue(JsonElement element, Random random, int defaultValue) {
        if (element.isJsonArray()) {
            JsonArray values = element.getAsJsonArray();
            if (values.size() == 0) {
                throw new IllegalArgumentException("Trade choice set is empty");
            }
            return values.get(random.nextInt(values.size())).getAsInt();
        }
        if (element.isJsonObject()) {
            JsonObject range = element.getAsJsonObject();
            if (range.has("type") && "weighted".equals(range.get("type").getAsString())) {
                JsonArray values = range.getAsJsonArray("values");
                int total = 0;
                for (JsonElement value : values) {
                    JsonObject entry = value.getAsJsonObject();
                    total += Math.max(0, entry.has("weight") ? entry.get("weight").getAsInt() : 1);
                }
                if (total <= 0) {
                    throw new IllegalArgumentException("Trade value has no positive weight");
                }
                int selected = random.nextInt(total);
                for (JsonElement value : values) {
                    JsonObject entry = value.getAsJsonObject();
                    if ((selected -= Math.max(0, entry.has("weight") ? entry.get("weight").getAsInt() : 1)) >= 0) continue;
                    return FFDTradeItemModifiers.chooseIntValue(entry.get("value"), random, defaultValue);
                }
                throw new IllegalArgumentException("Trade value has no selectable entry");
            }
            int minimum = range.has("min") ? range.get("min").getAsInt() : defaultValue;
            int maximum = range.has("max") ? range.get("max").getAsInt() : minimum;
            return FFDTradeItemModifiers.chooseInt(minimum, maximum, random);
        }
        return element.getAsInt();
    }

    private static int chooseInt(int minimum, int maximum, Random random) {
        if (minimum > maximum) {
            throw new IllegalArgumentException("Trade range minimum exceeds maximum");
        }
        return minimum + random.nextInt(maximum - minimum + 1);
    }

    private static NBTTagCompound chooseNbt(JsonElement element, Random random) {
        if (element.isJsonArray()) {
            JsonArray values = element.getAsJsonArray();
            if (values.size() == 0) {
                throw new IllegalArgumentException("Trade NBT choice set is empty");
            }
            return FFDTradeItemModifiers.parseNbt(values.get(random.nextInt(values.size())).getAsString());
        }
        return FFDTradeItemModifiers.parseNbt(element.getAsString());
    }

    private static NBTTagCompound parseNbt(String value) {
        try {
            return JsonToNBT.func_180713_a((String)value);
        }
        catch (Exception exception) {
            throw new IllegalArgumentException("Invalid trade stack NBT", exception);
        }
    }

    private static void load() {
        if (loaded) {
            return;
        }
        loaded = true;
        try (InputStream stream = FFDTradeItemModifiers.class.getResourceAsStream("/assets/farmers_future_delight/trades/trade_tags.json");){
            Enchantment enchantment;
            if (stream == null) {
                throw new IllegalStateException("Missing trade tags");
            }
            JsonObject root = new JsonParser().parse((Reader)new InputStreamReader(stream, StandardCharsets.UTF_8)).getAsJsonObject();
            for (JsonElement element : root.getAsJsonArray("tradedEquipment")) {
                TRADED_EQUIPMENT.add(element.getAsString());
            }
            for (JsonElement element : root.getAsJsonArray("enchantments")) {
                enchantment = FFDTradeItemModifiers.resolveEnchantment(element.getAsString());
                if (enchantment == null) continue;
                TRADEABLE_ENCHANTMENTS.add(enchantment);
            }
            for (JsonElement element : root.getAsJsonArray("doublePrice")) {
                enchantment = FFDTradeItemModifiers.resolveEnchantment(element.getAsString());
                if (enchantment == null) continue;
                DOUBLE_PRICE_ENCHANTMENTS.add(enchantment);
            }
            for (JsonElement element : root.getAsJsonArray("potions")) {
                ResourceLocation id = new ResourceLocation(element.getAsString());
                if (!PotionType.field_185176_a.func_148741_d((Object)id)) continue;
                TRADEABLE_POTIONS.add((PotionType)PotionType.field_185176_a.func_82594_a((Object)id));
            }
        }
        catch (Exception exception) {
            LOGGER.error("Cannot load vanilla trade tags", (Throwable)exception);
        }
    }

    @Nullable
    private static Enchantment resolveEnchantment(String name) {
        Enchantment enchantment;
        ResourceLocation id = new ResourceLocation(name);
        if ("minecraft:sweeping_edge".equals(name)) {
            id = new ResourceLocation("sweeping");
        }
        return (enchantment = (Enchantment)ForgeRegistries.ENCHANTMENTS.getValue(id)) != null ? enchantment : (Enchantment)ForgeRegistries.ENCHANTMENTS.getValue(new ResourceLocation("farmers_future_delight", id.func_110623_a()));
    }

    private static List<EnchantmentData> enchantments(Random random, ItemStack stack, int level) {
        ArrayList<EnchantmentData> result = new ArrayList<EnchantmentData>();
        int enchantability = stack.func_77973_b().getItemEnchantability(stack);
        if (enchantability <= 0) {
            return result;
        }
        level += 1 + random.nextInt(enchantability / 4 + 1) + random.nextInt(enchantability / 4 + 1);
        float variation = (random.nextFloat() + random.nextFloat() - 1.0f) * 0.15f;
        List candidates = EnchantmentHelper.func_185291_a((int)level, (ItemStack)stack, (boolean)true);
        candidates.removeIf(enchantment -> {
            String name;
            ResourceLocation id = ForgeRegistries.ENCHANTMENTS.getKey((IForgeRegistryEntry)enchantment.field_76302_b);
            String string = name = id == null ? "" : id.toString();
            if ("minecraft:sweeping".equals(name)) {
                name = "minecraft:sweeping_edge";
            }
            return !TRADED_EQUIPMENT.contains(name);
        });
        if (candidates.isEmpty()) {
            return result;
        }
        result.add((EnchantmentData)WeightedRandom.func_76271_a((Random)random, (List)candidates));
        for (level = MathHelper.func_76125_a((int)Math.round((float)level + (float)level * variation), (int)1, (int)Integer.MAX_VALUE); random.nextInt(50) <= level; level /= 2) {
            EnchantmentHelper.func_185282_a((List)candidates, (EnchantmentData)((EnchantmentData)result.get(result.size() - 1)));
            if (candidates.isEmpty()) break;
            result.add((EnchantmentData)WeightedRandom.func_76271_a((Random)random, (List)candidates));
        }
        return result;
    }

    private static void dyeArmor(ItemStack stack, Random random, int count) {
        int red = 0;
        int green = 0;
        int blue = 0;
        int brightness = 0;
        for (int index = 0; index < count; ++index) {
            float[] color = EnumDyeColor.func_176764_b((int)random.nextInt(16)).func_193349_f();
            int colorRed = (int)(color[0] * 255.0f);
            int colorGreen = (int)(color[1] * 255.0f);
            int colorBlue = (int)(color[2] * 255.0f);
            red += colorRed;
            green += colorGreen;
            blue += colorBlue;
            brightness += Math.max(colorRed, Math.max(colorGreen, colorBlue));
        }
        float maximum = Math.max(red /= count, Math.max(green /= count, blue /= count));
        float intensity = (float)brightness / (float)count;
        red = (int)((float)red * intensity / maximum);
        green = (int)((float)green * intensity / maximum);
        blue = (int)((float)blue * intensity / maximum);
        int color = red << 16 | green << 8 | blue;
        if (stack.func_77973_b() instanceof ItemLeatherHorseArmor) {
            ItemLeatherHorseArmor.setColor(stack, color);
        } else {
            ((ItemArmor)stack.func_77973_b()).func_82813_b(stack, color);
        }
    }
}

