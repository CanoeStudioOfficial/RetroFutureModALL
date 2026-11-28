package com.canoestudio.retrofuturecore.common.worldgen;

import java.util.Random;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunction;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import com.canoestudio.retrofutureupdateaquatic.AquaticItems;
import com.canoestudio.retrofutureupdateaquatic.Tags;

public final class RFCEffectiveAquaticItemFunction extends LootFunction {
    private final String item;

    private RFCEffectiveAquaticItemFunction(LootCondition[] conditions, String item) {
        super(conditions);
        this.item = item;
    }

    @Override
    public ItemStack apply(ItemStack stack, Random rand, LootContext context) {
        Item local = "heart_of_the_sea".equals(item) ? AquaticItems.HEART_OF_THE_SEA : null;
        ItemStack effective = local == null ? ItemStack.EMPTY : AquaticItems.effectiveStack(local);
        return effective.isEmpty() ? stack : effective;
    }

    public static final class Serializer extends LootFunction.Serializer<RFCEffectiveAquaticItemFunction> {
        public Serializer() {
            super(new ResourceLocation(Tags.MOD_ID, "effective_aquatic_item"),
                    RFCEffectiveAquaticItemFunction.class);
        }

        @Override
        public void serialize(JsonObject object, RFCEffectiveAquaticItemFunction function,
                              JsonSerializationContext context) {
            object.addProperty("item", function.item);
        }

        @Override
        public RFCEffectiveAquaticItemFunction deserialize(JsonObject object,
                                                           JsonDeserializationContext context,
                                                           LootCondition[] conditions) {
            return new RFCEffectiveAquaticItemFunction(conditions,
                    JsonUtils.getString(object, "item"));
        }
    }
}
