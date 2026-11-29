/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonSerializationContext
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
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
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunction;
import xy177.farmersfuturedelight.common.item.FFDTreasureMaps;
import xy177.farmersfuturedelight.common.worldgen.FFDOceanStructureLocator;

public final class FFDBuriedTreasureMapFunction
extends LootFunction {
    private static final ThreadLocal<BlockPos> ORIGIN = new ThreadLocal();

    private FFDBuriedTreasureMapFunction(LootCondition[] conditions) {
        super(conditions);
    }

    public ItemStack func_186553_a(ItemStack stack, Random rand, LootContext context) {
        BlockPos origin = ORIGIN.get();
        if (origin == null) {
            return stack;
        }
        BlockPos target = FFDOceanStructureLocator.findBuriedTreasure((World)context.getWorld(), origin, 100);
        return target == null ? stack : FFDTreasureMaps.create((World)context.getWorld(), target);
    }

    static void begin(BlockPos origin) {
        ORIGIN.set(origin);
    }

    static void end() {
        ORIGIN.remove();
    }

    public static final class Serializer
    extends LootFunction.Serializer<FFDBuriedTreasureMapFunction> {
        public Serializer() {
            super(new ResourceLocation("farmers_future_delight", "buried_treasure_map"), FFDBuriedTreasureMapFunction.class);
        }

        public void serialize(JsonObject object, FFDBuriedTreasureMapFunction function, JsonSerializationContext context) {
        }

        public FFDBuriedTreasureMapFunction deserialize(JsonObject object, JsonDeserializationContext context, LootCondition[] conditions) {
            return new FFDBuriedTreasureMapFunction(conditions);
        }
    }
}

