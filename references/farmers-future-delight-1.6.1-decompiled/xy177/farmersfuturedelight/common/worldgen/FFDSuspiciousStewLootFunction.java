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
 *  net.minecraft.item.ItemStack
 *  net.minecraft.potion.Potion
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.potion.PotionUtils
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.storage.loot.LootContext
 *  net.minecraft.world.storage.loot.conditions.LootCondition
 *  net.minecraft.world.storage.loot.functions.LootFunction
 *  net.minecraft.world.storage.loot.functions.LootFunction$Serializer
 */
package xy177.farmersfuturedelight.common.worldgen;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSyntaxException;
import java.util.Collections;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunction;
import xy177.farmersfuturedelight.common.item.ItemSuspiciousStew;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public final class FFDSuspiciousStewLootFunction
extends LootFunction {
    private static final Effect[] EFFECTS = new Effect[]{new Effect("night_vision", 7, 10), new Effect("jump_boost", 7, 10), new Effect("weakness", 6, 8), new Effect("blindness", 5, 7), new Effect("poison", 10, 20), new Effect("saturation", 7, 10)};
    private final Effect[] effects;

    public FFDSuspiciousStewLootFunction(LootCondition[] conditions) {
        this(conditions, EFFECTS);
    }

    private FFDSuspiciousStewLootFunction(LootCondition[] conditions, Effect[] effects) {
        super(conditions);
        this.effects = effects;
    }

    public ItemStack func_186553_a(ItemStack stack, Random random, LootContext context) {
        Effect selected = this.effects[random.nextInt(this.effects.length)];
        Potion potion = Potion.func_180142_b((String)selected.id);
        ItemStack stew = FFDItems.effectiveStack(FFDItems.SUSPICIOUS_STEW);
        if (stew.func_190926_b() || potion == null) {
            return stack;
        }
        int duration = selected.minimum + random.nextInt(selected.maximum - selected.minimum + 1);
        if (!potion.func_76403_b()) {
            duration *= 20;
        }
        stew = stew.func_77973_b() == FFDItems.SUSPICIOUS_STEW ? ((ItemSuspiciousStew)stew.func_77973_b()).createStack(potion, duration) : PotionUtils.func_185184_a((ItemStack)stew, Collections.singletonList(new PotionEffect(potion, duration)));
        stew.func_190920_e(stack.func_190916_E());
        return stew;
    }

    private static final class Effect {
        private final String id;
        private final int minimum;
        private final int maximum;

        private Effect(String id, int minimum, int maximum) {
            this.id = id;
            this.minimum = minimum;
            this.maximum = maximum;
        }
    }

    public static final class Serializer
    extends LootFunction.Serializer<FFDSuspiciousStewLootFunction> {
        public Serializer() {
            super(new ResourceLocation("farmers_future_delight", "suspicious_stew_effect"), FFDSuspiciousStewLootFunction.class);
        }

        public void serialize(JsonObject object, FFDSuspiciousStewLootFunction function, JsonSerializationContext context) {
            if (function.effects == EFFECTS) {
                return;
            }
            JsonArray entries = new JsonArray();
            for (Effect effect : function.effects) {
                JsonObject entry = new JsonObject();
                entry.addProperty("id", effect.id);
                entry.addProperty("min", (Number)effect.minimum);
                entry.addProperty("max", (Number)effect.maximum);
                entries.add((JsonElement)entry);
            }
            object.add("effects", (JsonElement)entries);
        }

        public FFDSuspiciousStewLootFunction deserialize(JsonObject object, JsonDeserializationContext context, LootCondition[] conditions) {
            if (!object.has("effects")) {
                return new FFDSuspiciousStewLootFunction(conditions);
            }
            JsonArray entries = object.getAsJsonArray("effects");
            if (entries.size() < 1 || entries.size() > 64) {
                throw new JsonSyntaxException("Invalid stew effect count");
            }
            Effect[] effects = new Effect[entries.size()];
            for (int index = 0; index < effects.length; ++index) {
                JsonObject entry = entries.get(index).getAsJsonObject();
                String id = entry.get("id").getAsString();
                int minimum = entry.get("min").getAsInt();
                int maximum = entry.get("max").getAsInt();
                if (Potion.func_180142_b((String)id) == null || minimum < 1 || maximum < minimum || maximum > 0x6666666) {
                    throw new JsonSyntaxException("Invalid stew effect " + id);
                }
                effects[index] = new Effect(id, minimum, maximum);
            }
            return new FFDSuspiciousStewLootFunction(conditions, effects);
        }
    }
}

