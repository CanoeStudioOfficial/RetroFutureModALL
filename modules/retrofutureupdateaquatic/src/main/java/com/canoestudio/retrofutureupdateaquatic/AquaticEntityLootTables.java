package com.canoestudio.retrofutureupdateaquatic;

import com.canoestudio.retrofuturecore.common.RFCEntityLootTables;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.loot.LootEntryItem;
import net.minecraft.world.storage.loot.LootPool;
import net.minecraft.world.storage.loot.LootTableList;
import net.minecraft.world.storage.loot.RandomValueRange;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.conditions.RandomChanceWithLooting;
import net.minecraft.world.storage.loot.functions.LootFunction;
import net.minecraft.world.storage.loot.functions.LootingEnchantBonus;
import net.minecraft.world.storage.loot.functions.SetCount;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class AquaticEntityLootTables {
    public static final ResourceLocation DROWNED = table("drowned");
    public static final ResourceLocation COD = table("cod");
    public static final ResourceLocation SALMON = table("salmon");
    public static final ResourceLocation PUFFERFISH = table("pufferfish");
    public static final ResourceLocation TROPICAL_FISH = table("tropical_fish");
    public static final ResourceLocation DOLPHIN = table("dolphin");
    public static final ResourceLocation TURTLE = table("turtle");

    private AquaticEntityLootTables() {
    }

    public static void register() {
        for (ResourceLocation name : new ResourceLocation[]{
                DROWNED, COD, SALMON, PUFFERFISH, TROPICAL_FISH, DOLPHIN, TURTLE}) {
            if (!LootTableList.getAll().contains(name)) {
                LootTableList.register(name);
            }
        }
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onLoad(LootTableLoadEvent event) {
        if (DROWNED.equals(event.getName())) {
            addPool(event, "copper_ingot", RFCItems.effectiveStack(RFCItems.COPPER_INGOT),
                    new LootFunction[0],
                    new LootCondition[]{RFCEntityLootTables.playerCredit(),
                            new RandomChanceWithLooting(0.11F, 0.02F)});
        } else if (TURTLE.equals(event.getName())) {
            addPool(event, "seagrass", AquaticItems.effectiveStack(AquaticItems.SEAGRASS),
                    counted(0, 2), new LootCondition[0]);
        }
    }

    private static LootFunction[] counted(float min, float max) {
        return new LootFunction[]{
                new SetCount(new LootCondition[0], new RandomValueRange(min, max)),
                new LootingEnchantBonus(new LootCondition[0],
                        new RandomValueRange(0, 1), 0)};
    }

    private static void addPool(LootTableLoadEvent event, String name, ItemStack stack,
            LootFunction[] functions, LootCondition[] conditions) {
        if (stack.isEmpty() || event.getTable().getPool(name) != null) {
            return;
        }
        event.getTable().addPool(new LootPool(
                new LootEntryItem[]{new LootEntryItem(stack.getItem(), 1, 0, functions,
                        new LootCondition[0], name)},
                conditions, new RandomValueRange(1), new RandomValueRange(0), name));
    }

    private static ResourceLocation table(String name) {
        return new ResourceLocation(Tags.MOD_ID, "entities/" + name);
    }
}
