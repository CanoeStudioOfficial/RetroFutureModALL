/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonSerializationContext
 *  com.google.gson.JsonSyntaxException
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.enchantment.EnchantmentData
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemEnchantedBook
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.storage.loot.LootContext
 *  net.minecraft.world.storage.loot.conditions.LootCondition
 *  net.minecraft.world.storage.loot.functions.LootFunction
 *  net.minecraft.world.storage.loot.functions.LootFunction$Serializer
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.common.worldgen;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.init.Items;
import net.minecraft.item.ItemEnchantedBook;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunction;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.common.item.ItemGoatHorn;
import xy177.farmersfuturedelight.common.registry.FFDModernItemLookup;

public final class FFDModernStructureItemFunction
extends LootFunction {
    private final String item;
    private final List<String> enchantments;
    private final int[] instruments;

    private FFDModernStructureItemFunction(LootCondition[] conditions, String item, List<String> enchantments, int[] instruments) {
        super(conditions);
        this.item = item;
        this.enchantments = enchantments;
        this.instruments = instruments;
    }

    public ItemStack func_186553_a(ItemStack stack, Random random, LootContext context) {
        if (!this.item.isEmpty()) {
            int count = stack.func_190916_E();
            stack = FFDModernItemLookup.resolve(this.item);
            if (stack.func_190926_b()) {
                return stack;
            }
            stack.func_190920_e(count);
        }
        if (stack.func_190926_b()) {
            return stack;
        }
        if (!this.enchantments.isEmpty()) {
            ArrayList<Enchantment> eligible = new ArrayList<Enchantment>();
            for (String name : this.enchantments) {
                ResourceLocation id = new ResourceLocation("minecraft:sweeping_edge".equals(name) ? "minecraft:sweeping" : name);
                Enchantment enchantment = (Enchantment)ForgeRegistries.ENCHANTMENTS.getValue(id);
                if (enchantment == null && "minecraft".equals(id.func_110624_b())) {
                    enchantment = (Enchantment)ForgeRegistries.ENCHANTMENTS.getValue(new ResourceLocation("farmers_future_delight", id.func_110623_a()));
                }
                if (enchantment == null && "soul_speed".equals(id.func_110623_a())) {
                    for (Enchantment candidate : ForgeRegistries.ENCHANTMENTS.getValuesCollection()) {
                        if (candidate.getRegistryName() == null || !"soul_speed".equals(candidate.getRegistryName().func_110623_a())) continue;
                        enchantment = candidate;
                        break;
                    }
                }
                if (enchantment == null || stack.func_77973_b() != Items.field_151122_aG && !enchantment.func_92089_a(stack)) continue;
                eligible.add(enchantment);
            }
            if (!eligible.isEmpty()) {
                Enchantment enchantment = (Enchantment)eligible.get(random.nextInt(eligible.size()));
                int level = enchantment.func_77319_d() + random.nextInt(enchantment.func_77325_b() - enchantment.func_77319_d() + 1);
                if (stack.func_77973_b() == Items.field_151122_aG) {
                    stack = ItemEnchantedBook.func_92111_a((EnchantmentData)new EnchantmentData(enchantment, level));
                } else {
                    stack.func_77966_a(enchantment, level);
                }
            }
        }
        if (this.instruments.length > 0 && stack.func_77973_b() instanceof ItemGoatHorn) {
            stack.func_77964_b(this.instruments[random.nextInt(this.instruments.length)]);
        }
        return stack;
    }

    public static final class Serializer
    extends LootFunction.Serializer<FFDModernStructureItemFunction> {
        public Serializer() {
            super(new ResourceLocation("farmers_future_delight", "modern_structure_item"), FFDModernStructureItemFunction.class);
        }

        public void serialize(JsonObject object, FFDModernStructureItemFunction function, JsonSerializationContext context) {
            JsonArray entries;
            if (!function.item.isEmpty()) {
                object.addProperty("item", function.item);
            }
            if (!function.enchantments.isEmpty()) {
                entries = new JsonArray();
                for (String name : function.enchantments) {
                    entries.add(name);
                }
                object.add("enchantments", (JsonElement)entries);
            }
            if (function.instruments.length > 0) {
                entries = new JsonArray();
                for (Object instrument : (Object)function.instruments) {
                    entries.add((Number)((int)instrument));
                }
                object.add("instruments", (JsonElement)entries);
            }
        }

        public FFDModernStructureItemFunction deserialize(JsonObject object, JsonDeserializationContext context, LootCondition[] conditions) {
            String item = object.has("item") ? object.get("item").getAsString() : "";
            ArrayList<String> enchantments = new ArrayList<String>();
            if (object.has("enchantments")) {
                for (JsonElement entry : object.getAsJsonArray("enchantments")) {
                    String value = entry.getAsString();
                    new ResourceLocation(value);
                    enchantments.add(value);
                }
            }
            int[] instruments = new int[object.has("instruments") ? object.getAsJsonArray("instruments").size() : 0];
            for (int index = 0; index < instruments.length; ++index) {
                instruments[index] = object.getAsJsonArray("instruments").get(index).getAsInt();
                if (instruments[index] >= 0 && instruments[index] < 8) continue;
                throw new JsonSyntaxException("Invalid goat horn instrument");
            }
            return new FFDModernStructureItemFunction(conditions, item, enchantments, instruments);
        }
    }
}

