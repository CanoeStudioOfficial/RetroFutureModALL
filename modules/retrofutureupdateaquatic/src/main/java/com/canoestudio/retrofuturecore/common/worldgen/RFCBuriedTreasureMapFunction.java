package com.canoestudio.retrofuturecore.common.worldgen;

import java.util.Random;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunction;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.item.RFCTreasureMaps;
import com.canoestudio.retrofutureupdateaquatic.Tags;

public final class RFCBuriedTreasureMapFunction extends LootFunction {
    private static final ThreadLocal<BlockPos> ORIGIN = new ThreadLocal<>();

    private RFCBuriedTreasureMapFunction(LootCondition[] conditions) {
        super(conditions);
    }

    @Override
    public ItemStack apply(ItemStack stack, Random rand, LootContext context) {
        BlockPos origin = ORIGIN.get();
        if (origin == null) {
            return stack;
        }
        BlockPos target = RFCOceanStructureLocator.findBuriedTreasure(
                context.getWorld(), origin, 100);
        return target == null ? stack : RFCTreasureMaps.create(context.getWorld(), target);
    }

    static void begin(BlockPos origin) {
        ORIGIN.set(origin);
    }

    static void end() {
        ORIGIN.remove();
    }

    public static final class Serializer extends LootFunction.Serializer<RFCBuriedTreasureMapFunction> {
        public Serializer() {
            super(new ResourceLocation(Tags.MOD_ID, "buried_treasure_map"),
                    RFCBuriedTreasureMapFunction.class);
        }

        @Override
        public void serialize(JsonObject object, RFCBuriedTreasureMapFunction function,
                              JsonSerializationContext context) {
        }

        @Override
        public RFCBuriedTreasureMapFunction deserialize(JsonObject object,
                                                        JsonDeserializationContext context,
                                                        LootCondition[] conditions) {
            return new RFCBuriedTreasureMapFunction(conditions);
        }
    }
}
