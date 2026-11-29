/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.World
 *  net.minecraft.world.storage.loot.LootEntry
 *  net.minecraft.world.storage.loot.LootEntryItem
 *  net.minecraft.world.storage.loot.LootPool
 *  net.minecraft.world.storage.loot.LootTable
 *  net.minecraft.world.storage.loot.LootTableList
 *  net.minecraft.world.storage.loot.RandomValueRange
 *  net.minecraft.world.storage.loot.conditions.LootCondition
 *  net.minecraft.world.storage.loot.functions.LootFunction
 *  net.minecraft.world.storage.loot.functions.SetCount
 *  net.minecraftforge.event.LootTableLoadEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common;

import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraft.world.storage.loot.LootEntry;
import net.minecraft.world.storage.loot.LootEntryItem;
import net.minecraft.world.storage.loot.LootPool;
import net.minecraft.world.storage.loot.LootTable;
import net.minecraft.world.storage.loot.LootTableList;
import net.minecraft.world.storage.loot.RandomValueRange;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunction;
import net.minecraft.world.storage.loot.functions.SetCount;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.common.FFDFishing;
import xy177.farmersfuturedelight.common.registry.FFDArmorTrims;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.worldgen.FFDModernLootTable;
import xy177.farmersfuturedelight.common.worldgen.FFDNetherStructures;
import xy177.farmersfuturedelight.common.worldgen.FFDOceanStructures;
import xy177.farmersfuturedelight.common.worldgen.FFDSuspiciousStewLootFunction;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDLootEvents {
    private static final String GLOW_BERRIES_ENTRY = "farmers_future_delight:glow_berries";
    private static final String OTHERSIDE_DUNGEON_ENTRY = "farmers_future_delight:otherside_simple_dungeon";
    private static final String OTHERSIDE_STRONGHOLD_ENTRY = "farmers_future_delight:otherside_stronghold_corridor";
    private static final String NAUTILUS_SHELL_ENTRY = "farmers_future_delight:nautilus_shell_fishing_treasure";
    private static final String SUSPICIOUS_STEW_ENTRY = "farmers_future_delight:suspicious_stew";
    private static final String NETHERITE_TEMPLATE_ENTRY = "farmers_future_delight:netherite_upgrade_template";
    private static final ResourceLocation NETHER_BRIDGE_LOOT = new ResourceLocation("minecraft", "chests/nether_bridge");

    private FFDLootEvents() {
    }

    @SubscribeEvent
    public static void onLootTableLoad(LootTableLoadEvent event) {
        FFDArmorTrims.addLoot(event);
        FFDFishing.adjust(event);
        if (FFDItems.isGlowBerryEnabled() && LootTableList.field_186424_f.equals((Object)event.getName())) {
            FFDLootEvents.addGlowBerries(event);
        } else if (FFDItems.isOthersideEnabled() && LootTableList.field_186422_d.equals((Object)event.getName())) {
            FFDLootEvents.addOtherside(event, 2, OTHERSIDE_DUNGEON_ENTRY);
        } else if (FFDItems.isOthersideEnabled() && LootTableList.field_186428_j.equals((Object)event.getName())) {
            FFDLootEvents.addOtherside(event, 1, OTHERSIDE_STRONGHOLD_ENTRY);
        }
        if (FFDItems.isNetheriteEnabled() && NETHER_BRIDGE_LOOT.equals((Object)event.getName())) {
            FFDLootEvents.addNetheriteTemplate(event);
        }
        if ((FFDOceanStructures.isOceanLootTable(event.getName()) || FFDNetherStructures.isLootTable(event.getName())) && !(event.getTable() instanceof FFDModernLootTable)) {
            event.setTable((LootTable)new FFDModernLootTable(event.getTable()));
        }
        if (!FFDItems.effectiveStack(FFDItems.SUSPICIOUS_STEW).func_190926_b() && FFDOceanStructures.SHIPWRECK_SUPPLY_LOOT.equals((Object)event.getName())) {
            FFDLootEvents.addSuspiciousStew(event);
        }
        if (LootTableList.field_186389_an.equals((Object)event.getName())) {
            FFDLootEvents.addNautilusShell(event);
        }
    }

    private static void addGlowBerries(LootTableLoadEvent event) {
        LootPool pool = event.getTable().getPool("pool1");
        ItemStack berries = FFDItems.effectiveStack(FFDItems.GLOW_BERRIES);
        if (pool == null || berries.func_190926_b() || pool.getEntry(GLOW_BERRIES_ENTRY) != null) {
            return;
        }
        LootFunction[] functions = new LootFunction[]{new SetCount(new LootCondition[0], new RandomValueRange(3.0f, 6.0f))};
        pool.addEntry((LootEntry)new LootEntryItem(berries.func_77973_b(), 15, 0, functions, new LootCondition[0], GLOW_BERRIES_ENTRY));
    }

    private static void addOtherside(LootTableLoadEvent event, int weight, String entryName) {
        LootPool pool = event.getTable().getPool("pool1");
        ItemStack disc = FFDItems.effectiveStack(FFDItems.MUSIC_DISC_OTHERSIDE);
        if (pool == null || disc.func_190926_b() || pool.getEntry(entryName) != null) {
            return;
        }
        pool.addEntry((LootEntry)new LootEntryItem(disc.func_77973_b(), weight, 0, new LootFunction[0], new LootCondition[0], entryName));
    }

    private static void addNautilusShell(LootTableLoadEvent event) {
        LootPool pool = event.getTable().getPool("main");
        ItemStack shell = FFDItems.effectiveStack(FFDItems.NAUTILUS_SHELL);
        if (pool == null || shell.func_190926_b() || pool.getEntry(NAUTILUS_SHELL_ENTRY) != null) {
            return;
        }
        pool.addEntry((LootEntry)new LootEntryItem(shell.func_77973_b(), 1, 0, new LootFunction[0], new LootCondition[0], NAUTILUS_SHELL_ENTRY));
    }

    private static void addSuspiciousStew(LootTableLoadEvent event) {
        LootPool pool = event.getTable().getPool("supplies");
        if (pool == null || pool.getEntry(SUSPICIOUS_STEW_ENTRY) != null) {
            return;
        }
        LootFunction[] functions = new LootFunction[]{new FFDSuspiciousStewLootFunction(new LootCondition[0])};
        pool.addEntry((LootEntry)new LootEntryItem(FFDItems.effectiveStack(FFDItems.SUSPICIOUS_STEW).func_77973_b(), 10, 0, functions, new LootCondition[0], SUSPICIOUS_STEW_ENTRY));
    }

    private static void addNetheriteTemplate(LootTableLoadEvent event) {
        LootPool pool = event.getTable().getPool("pool0");
        if (pool == null) {
            pool = event.getTable().getPool("main");
        }
        ItemStack template = FFDItems.effectiveStack(FFDItems.NETHERITE_UPGRADE_SMITHING_TEMPLATE);
        if (pool == null || template.func_190926_b() || pool.getEntry(NETHERITE_TEMPLATE_ENTRY) != null) {
            return;
        }
        pool.addEntry((LootEntry)new LootEntryItem(template.func_77973_b(), 1, 0, new LootFunction[0], new LootCondition[]{(random, context) -> !FFDNetherStructures.generatesBastions((World)context.getWorld())}, NETHERITE_TEMPLATE_ENTRY));
    }
}

