package com.canoestudio.retrofuturecore.common.registry;

import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraftforge.fml.common.registry.GameRegistry;
import com.canoestudio.retrofuturecore.common.RFCCompat;
import com.canoestudio.retrofuturecore.common.RFCConfig;
import com.canoestudio.retrofuturecore.common.RFCFutureMcRecipes;

public final class RFCRecipes {
    private RFCRecipes() {
    }

    public static void init() {
        RFCStoneDecor.registerSmelting();
        if (RFCItems.isItemRegistered(RFCItems.CRACKED_NETHER_BRICKS)) {
            GameRegistry.addSmelting(net.minecraft.init.Blocks.NETHER_BRICK,
                    new ItemStack(RFCItems.CRACKED_NETHER_BRICKS), 0.1F);
        }
        addSmelting(RFCItems.NETHER_GOLD_ORE,new ItemStack(Items.GOLD_INGOT),1.0F);
        addSmelting(RFCItems.BASALT,RFCItems.SMOOTH_BASALT,.1F);
        if (RFCItems.isBlackstoneEnabled()) {
            addSmelting(RFCItems.POLISHED_BLACKSTONE_BRICKS, RFCItems.CRACKED_POLISHED_BLACKSTONE_BRICKS, 0.1F);
        }
        RFCRawOreOreDictionaryCompat.register();
        RFCRawOreCompat.registerCraftingRecipes();
        if (RFCItems.isStrippedWoodEnabled()) {
            ItemStack charcoal = new ItemStack(Items.COAL, 1, 1);
            for (Item wood : RFCItems.WOOD_ITEMS) {
                addSmelting(wood, charcoal, 0.15F);
            }
            for (Item log : RFCItems.STRIPPED_LOG_ITEMS) {
                addSmelting(log, charcoal, 0.15F);
            }
            for (Item wood : RFCItems.STRIPPED_WOOD_ITEMS) {
                addSmelting(wood, charcoal, 0.15F);
            }
            for (RFCCustomStrippedWoods.Entry entry : RFCCustomStrippedWoods.entries()) {
                ItemStack sourceOutput = FurnaceRecipes.instance().getSmeltingResult(entry.sourceStack());
                if (ItemStack.areItemsEqual(sourceOutput, charcoal)) {
                    addSmelting(entry.logItem(), charcoal, 0.15F);
                    addSmelting(entry.woodItem(), charcoal, 0.15F);
                }
            }
        }
        if (RFCItems.isKelpEnabled()) {
            addSmelting(RFCItems.KELP, RFCItems.DRIED_KELP, 0.1F);
        }
        if (RFCItems.isSeaPickleEnabled()) {
            ItemStack pickle = RFCItems.effectiveStack(RFCItems.SEA_PICKLE);
            if (!pickle.isEmpty()) {
                GameRegistry.addSmelting(pickle,
                        new ItemStack(Items.DYE, 1, EnumDyeColor.LIME.getDyeDamage()), 0.1F);
            }
        }
        if (RFCItems.isDeepslateEnabled()) {
            addSmelting(RFCItems.COBBLED_DEEPSLATE, RFCItems.DEEPSLATE, 0.1F);
            addSmelting(RFCItems.DEEPSLATE_BRICKS, RFCItems.CRACKED_DEEPSLATE_BRICKS, 0.1F);
            addSmelting(RFCItems.DEEPSLATE_TILES, RFCItems.CRACKED_DEEPSLATE_TILES, 0.1F);
            addSmelting(RFCItems.DEEPSLATE_COAL_ORE, new ItemStack(Items.COAL), 0.1F);
            addSmelting(RFCItems.DEEPSLATE_IRON_ORE, new ItemStack(Items.IRON_INGOT), 0.7F);
            addSmelting(RFCItems.DEEPSLATE_GOLD_ORE, new ItemStack(Items.GOLD_INGOT), 1.0F);
            addSmelting(RFCItems.DEEPSLATE_REDSTONE_ORE, new ItemStack(Items.REDSTONE), 0.7F);
            addSmelting(RFCItems.DEEPSLATE_LAPIS_ORE, new ItemStack(Items.DYE, 1,
                    net.minecraft.item.EnumDyeColor.BLUE.getDyeDamage()), 0.2F);
            addSmelting(RFCItems.DEEPSLATE_DIAMOND_ORE, new ItemStack(Items.DIAMOND), 1.0F);
            addSmelting(RFCItems.DEEPSLATE_EMERALD_ORE, new ItemStack(Items.EMERALD), 1.0F);
        }
        if (RFCItems.isRawOreEnabled()) {
            for (int i = 0; i < RFCRawOres.NAMES.length; i++) {
                if (!RFCRawOres.isCopper(RFCRawOres.NAMES[i])) {
                    addRawOreSmelting(i);
                }
            }
        }
        if (RFCItems.isCopperEnabled()) {
            ItemStack copper = RFCItems.effectiveStack(RFCItems.COPPER_INGOT,
                    RFCConfig.furnaceOutputAmount);
            addSmelting(RFCItems.RAW_COPPER, copper, 0.7F);
            addRawBlockSmelting(2, RFCItems.effectiveStack(RFCItems.COPPER_BLOCK));
            addSmelting(RFCItems.COPPER_ORE, RFCItems.COPPER_INGOT, 0.7F);
            if (RFCItems.isDeepslateEnabled()) {
                addSmelting(RFCItems.DEEPSLATE_COPPER_ORE, RFCItems.COPPER_INGOT, 0.7F);
            }
        }
        addCustomRawOreSmelting();
        RFCFutureMcRecipes.register();
    }

    private static void addSmelting(net.minecraft.item.Item input,
                                    net.minecraft.item.Item output, float experience) {
        if (RFCItems.isItemRegistered(output)) {
            addSmelting(input, new ItemStack(output), experience);
        }
    }

    private static void addSmelting(net.minecraft.item.Item input,
                                    ItemStack output, float experience) {
        if (input != null && RFCItems.isItemRegistered(input) && output != null && !output.isEmpty()) {
            GameRegistry.addSmelting(new ItemStack(input), output, experience);
        }
    }

    private static void addRawOreSmelting(int index) {
        net.minecraft.item.Item raw = RFCItems.RAW_ORE_ITEMS[index];
        if (!RFCItems.isItemRegistered(raw)) {
            return;
        }
        String name = RFCRawOres.NAMES[index];
        ItemStack output;
        if ("iron".equals(name)) {
            output = new ItemStack(Items.IRON_INGOT);
        } else if ("gold".equals(name)) {
            output = new ItemStack(Items.GOLD_INGOT);
        } else if ("copper".equals(name)) {
            output = RFCItems.effectiveStack(RFCItems.COPPER_INGOT);
        } else {
            output = firstOreStack(RFCRawOres.refinedOreNames(name));
        }
        if (output.isEmpty()) {
            return;
        }
        output.setCount(RFCConfig.furnaceOutputAmount);
        addSmelting(raw, output, "gold".equals(name) ? 1.0F : 0.7F);
        addRawBlockSmelting(index, refinedBlockStack(name));
    }

    private static ItemStack firstOreStack(String[] names) {
        for (String name : names) {
            ItemStack stack = RFCCompat.firstOreDictionaryStack(name);
            if (!stack.isEmpty()) {
                return stack;
            }
        }
        return ItemStack.EMPTY;
    }

    private static ItemStack refinedBlockStack(String name) {
        if ("iron".equals(name)) {
            return new ItemStack(net.minecraft.init.Blocks.IRON_BLOCK);
        }
        if ("gold".equals(name)) {
            return new ItemStack(net.minecraft.init.Blocks.GOLD_BLOCK);
        }
        String[] refinedNames = RFCRawOres.refinedOreNames(name);
        for (String refinedName : refinedNames) {
            String suffix = refinedName.startsWith("ingot")
                    ? refinedName.substring("ingot".length()) : RFCRawOres.capitalize(name);
            ItemStack stack = RFCCompat.firstOreDictionaryStack("block" + suffix);
            if (!stack.isEmpty()) {
                return stack;
            }
        }
        return ItemStack.EMPTY;
    }

    private static void addRawBlockSmelting(int index, ItemStack output) {
        if (!RFCConfig.rawBlockSmelt || output.isEmpty()
                || !RFCItems.isItemRegistered(RFCItems.RAW_ORE_BLOCK_ITEMS[index])) {
            return;
        }
        GameRegistry.addSmelting(new ItemStack(RFCItems.RAW_ORE_BLOCK_ITEMS[index]),
                output, "gold".equals(RFCRawOres.NAMES[index]) ? 1.0F : 0.7F);
    }

    private static void addCustomRawOreSmelting() {
        for (RFCCustomRawOres.Entry entry : RFCCustomRawOres.entries()) {
            ItemStack raw = entry.rawStack();
            ItemStack output = entry.resolveSmeltResult();
            if (raw.isEmpty() || output.isEmpty()) {
                continue;
            }
            output.setCount(RFCConfig.furnaceOutputAmount);
            GameRegistry.addSmelting(raw, output, 0.7F);
            if (RFCConfig.rawBlockSmelt) {
                ItemStack rawBlock = entry.blockStack();
                ItemStack refinedBlock = entry.resolveRefinedBlock();
                if (!rawBlock.isEmpty() && !refinedBlock.isEmpty()) {
                    GameRegistry.addSmelting(rawBlock, refinedBlock, 0.7F);
                }
            }
        }
    }
}
