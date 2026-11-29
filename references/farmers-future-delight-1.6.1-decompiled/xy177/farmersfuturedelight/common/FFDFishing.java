/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonSerializationContext
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.projectile.EntityFishHook
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.storage.loot.LootContext
 *  net.minecraft.world.storage.loot.LootEntry
 *  net.minecraft.world.storage.loot.LootEntryItem
 *  net.minecraft.world.storage.loot.LootPool
 *  net.minecraft.world.storage.loot.LootTableList
 *  net.minecraft.world.storage.loot.conditions.LootCondition
 *  net.minecraft.world.storage.loot.conditions.LootCondition$Serializer
 *  net.minecraft.world.storage.loot.conditions.LootConditionManager
 *  net.minecraft.world.storage.loot.functions.LootFunction
 *  net.minecraftforge.event.LootTableLoadEvent
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 */
package xy177.farmersfuturedelight.common;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.LootEntry;
import net.minecraft.world.storage.loot.LootEntryItem;
import net.minecraft.world.storage.loot.LootPool;
import net.minecraft.world.storage.loot.LootTableList;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.conditions.LootConditionManager;
import net.minecraft.world.storage.loot.functions.LootFunction;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;

public final class FFDFishing {
    private static final Field CONDITIONS = ObfuscationReflectionHelper.findField(LootEntry.class, (String)"field_186366_e");
    private static final Field CATCHABLE = ObfuscationReflectionHelper.findField(EntityFishHook.class, (String)"field_146045_ax");
    private static final Field APPROACH = ObfuscationReflectionHelper.findField(EntityFishHook.class, (String)"field_146038_az");
    private static final Field STATE = ObfuscationReflectionHelper.findField(EntityFishHook.class, (String)"field_190627_av");
    private static final String OPEN = "FFDOpenWater";
    private static final String OUT = "FFDOutOfWater";

    private FFDFishing() {
    }

    public static void register() {
        LootConditionManager.func_186639_a((LootCondition.Serializer)new OpenWater.Serializer());
    }

    public static void update(EntityFishHook hook) {
        if (hook.field_70170_p.field_72995_K) {
            return;
        }
        try {
            if (!"BOBBING".equals(STATE.get(hook).toString())) {
                return;
            }
            int out = hook.getEntityData().func_74762_e(OUT);
            boolean active = CATCHABLE.getInt(hook) > 0 || APPROACH.getInt(hook) > 0;
            boolean open = !hook.getEntityData().func_74764_b(OPEN) || hook.getEntityData().func_74767_n(OPEN);
            open = !active || open && out < 10 && FFDFishing.calculate(hook.field_70170_p, hook.func_180425_c());
            boolean water = WaterloggedBlockApi.containsWater((IBlockAccess)hook.field_70170_p, hook.func_180425_c());
            hook.getEntityData().func_74768_a(OUT, water ? Math.max(0, out - 1) : Math.min(10, out + 1));
            hook.getEntityData().func_74757_a(OPEN, open);
        }
        catch (IllegalAccessException exception) {
            throw new IllegalStateException("Unable to update fishing water", exception);
        }
    }

    public static boolean isOpen(EntityFishHook hook) {
        return (!hook.getEntityData().func_74764_b(OPEN) || hook.getEntityData().func_74767_n(OPEN)) && FFDFishing.calculate(hook.field_70170_p, hook.func_180425_c());
    }

    public static boolean calculate(World world, BlockPos center) {
        int previous = -1;
        for (int offsetY = -1; offsetY <= 2; ++offsetY) {
            int layer = -1;
            for (BlockPos pos : BlockPos.func_177980_a((BlockPos)center.func_177982_a(-2, offsetY, -2), (BlockPos)center.func_177982_a(2, offsetY, 2))) {
                int type;
                if (!world.func_175667_e(pos)) {
                    return false;
                }
                IBlockState state = world.func_180495_p(pos);
                int n = state.func_177230_c().isAir(state, (IBlockAccess)world, pos) || state.func_177230_c() == Blocks.field_150392_bi ? 0 : (type = WaterloggedBlockApi.isWaterSource((IBlockAccess)world, pos) && state.func_185890_d((IBlockAccess)world, pos) == null ? 1 : -1);
                if (type == -1 || layer != -1 && layer != type) {
                    return false;
                }
                layer = type;
            }
            if (layer == 0 && previous == -1 || layer == 1 && previous == 0) {
                return false;
            }
            previous = layer;
        }
        return true;
    }

    public static void adjust(LootTableLoadEvent event) {
        LootPool pool = event.getTable().getPool("main");
        if (pool == null) {
            return;
        }
        if (LootTableList.field_186387_al.equals((Object)event.getName())) {
            LootEntry entry = pool.getEntry("minecraft:gameplay/fishing/treasure");
            if (entry == null) {
                return;
            }
            try {
                LootCondition[] conditions;
                for (LootCondition condition : conditions = (LootCondition[])CONDITIONS.get(entry)) {
                    if (!(condition instanceof OpenWater)) continue;
                    return;
                }
                LootCondition[] updated = Arrays.copyOf(conditions, conditions.length + 1);
                updated[conditions.length] = new OpenWater();
                CONDITIONS.set(entry, updated);
            }
            catch (IllegalAccessException exception) {
                throw new IllegalStateException("Unable to extend fishing treasure conditions", exception);
            }
        } else if (LootTableList.field_186389_an.equals((Object)event.getName())) {
            pool.removeEntry("minecraft:waterlily");
        } else if (LootTableList.field_186388_am.equals((Object)event.getName()) && pool.getEntry("minecraft:waterlily") == null) {
            pool.addEntry((LootEntry)new LootEntryItem(Item.func_150898_a((Block)Blocks.field_150392_bi), 17, 0, new LootFunction[0], new LootCondition[0], "minecraft:waterlily"));
        }
    }

    public static final class OpenWater
    implements LootCondition {
        public boolean func_186618_a(Random random, LootContext context) {
            return context.func_186493_a() instanceof EntityFishHook && FFDFishing.isOpen((EntityFishHook)context.func_186493_a());
        }

        public static final class Serializer
        extends LootCondition.Serializer<OpenWater> {
            public Serializer() {
                super(new ResourceLocation("farmers_future_delight", "open_water"), OpenWater.class);
            }

            public void serialize(JsonObject object, OpenWater condition, JsonSerializationContext context) {
            }

            public OpenWater deserialize(JsonObject object, JsonDeserializationContext context) {
                return new OpenWater();
            }
        }
    }
}

