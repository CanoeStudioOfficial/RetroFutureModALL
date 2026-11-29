/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonSerializationContext
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.JsonUtils
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.storage.loot.LootContext
 *  net.minecraft.world.storage.loot.conditions.LootCondition
 *  net.minecraft.world.storage.loot.functions.LootFunction
 *  net.minecraft.world.storage.loot.functions.LootFunction$Serializer
 */
package xy177.farmersfuturedelight.common.worldgen;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import java.util.Random;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunction;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public final class FFDEffectiveAquaticItemFunction
extends LootFunction {
    private final String item;

    private FFDEffectiveAquaticItemFunction(LootCondition[] conditions, String item) {
        super(conditions);
        this.item = item;
    }

    public ItemStack func_186553_a(ItemStack stack, Random rand, LootContext context) {
        Item local = "heart_of_the_sea".equals(this.item) ? FFDItems.HEART_OF_THE_SEA : null;
        ItemStack effective = local == null ? ItemStack.field_190927_a : FFDItems.effectiveStack(local);
        return effective.func_190926_b() ? stack : effective;
    }

    public static final class Serializer
    extends LootFunction.Serializer<FFDEffectiveAquaticItemFunction> {
        public Serializer() {
            super(new ResourceLocation("farmers_future_delight", "effective_aquatic_item"), FFDEffectiveAquaticItemFunction.class);
        }

        public void serialize(JsonObject object, FFDEffectiveAquaticItemFunction function, JsonSerializationContext context) {
            object.addProperty("item", function.item);
        }

        public FFDEffectiveAquaticItemFunction deserialize(JsonObject object, JsonDeserializationContext context, LootCondition[] conditions) {
            return new FFDEffectiveAquaticItemFunction(conditions, JsonUtils.func_151200_h((JsonObject)object, (String)"item"));
        }
    }
}

