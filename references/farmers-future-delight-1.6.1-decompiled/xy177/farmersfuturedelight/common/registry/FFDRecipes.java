/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.FurnaceRecipes
 *  net.minecraftforge.fml.common.registry.GameRegistry
 */
package xy177.farmersfuturedelight.common.registry;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraftforge.fml.common.registry.GameRegistry;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.FFDFutureMcRecipes;
import xy177.farmersfuturedelight.common.registry.FFDCustomRawOres;
import xy177.farmersfuturedelight.common.registry.FFDCustomStrippedWoods;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDRawOreCompat;
import xy177.farmersfuturedelight.common.registry.FFDRawOreOreDictionaryCompat;
import xy177.farmersfuturedelight.common.registry.FFDRawOres;
import xy177.farmersfuturedelight.common.registry.FFDStoneDecor;

public final class FFDRecipes {
    private FFDRecipes() {
    }

    public static void init() {
        ItemStack pickle;
        FFDStoneDecor.registerSmelting();
        if (FFDItems.isItemRegistered(FFDItems.CRACKED_NETHER_BRICKS)) {
            GameRegistry.addSmelting((Block)Blocks.field_150385_bj, (ItemStack)new ItemStack(FFDItems.CRACKED_NETHER_BRICKS), (float)0.1f);
        }
        FFDRecipes.addSmelting(FFDItems.NETHER_GOLD_ORE, new ItemStack(Items.field_151043_k), 1.0f);
        FFDRecipes.addSmelting(FFDItems.BASALT, FFDItems.SMOOTH_BASALT, 0.1f);
        if (FFDItems.isBlackstoneEnabled()) {
            FFDRecipes.addSmelting(FFDItems.POLISHED_BLACKSTONE_BRICKS, FFDItems.CRACKED_POLISHED_BLACKSTONE_BRICKS, 0.1f);
        }
        FFDRawOreOreDictionaryCompat.register();
        FFDRawOreCompat.registerCraftingRecipes();
        if (FFDItems.isStrippedWoodEnabled()) {
            ItemStack charcoal = new ItemStack(Items.field_151044_h, 1, 1);
            for (Item wood : FFDItems.WOOD_ITEMS) {
                FFDRecipes.addSmelting(wood, charcoal, 0.15f);
            }
            for (Item log : FFDItems.STRIPPED_LOG_ITEMS) {
                FFDRecipes.addSmelting(log, charcoal, 0.15f);
            }
            for (Item wood : FFDItems.STRIPPED_WOOD_ITEMS) {
                FFDRecipes.addSmelting(wood, charcoal, 0.15f);
            }
            for (FFDCustomStrippedWoods.Entry entry : FFDCustomStrippedWoods.entries()) {
                ItemStack sourceOutput = FurnaceRecipes.func_77602_a().func_151395_a(entry.sourceStack());
                if (!ItemStack.func_179545_c((ItemStack)sourceOutput, (ItemStack)charcoal)) continue;
                FFDRecipes.addSmelting(entry.logItem(), charcoal, 0.15f);
                FFDRecipes.addSmelting(entry.woodItem(), charcoal, 0.15f);
            }
        }
        if (FFDItems.isKelpEnabled()) {
            FFDRecipes.addSmelting(FFDItems.KELP, FFDItems.DRIED_KELP, 0.1f);
        }
        if (FFDItems.isSeaPickleEnabled() && !(pickle = FFDItems.effectiveStack(FFDItems.SEA_PICKLE)).func_190926_b()) {
            GameRegistry.addSmelting((ItemStack)pickle, (ItemStack)new ItemStack(Items.field_151100_aR, 1, EnumDyeColor.LIME.func_176767_b()), (float)0.1f);
        }
        if (FFDItems.isDeepslateEnabled()) {
            FFDRecipes.addSmelting(FFDItems.COBBLED_DEEPSLATE, FFDItems.DEEPSLATE, 0.1f);
            FFDRecipes.addSmelting(FFDItems.DEEPSLATE_BRICKS, FFDItems.CRACKED_DEEPSLATE_BRICKS, 0.1f);
            FFDRecipes.addSmelting(FFDItems.DEEPSLATE_TILES, FFDItems.CRACKED_DEEPSLATE_TILES, 0.1f);
            FFDRecipes.addSmelting(FFDItems.DEEPSLATE_COAL_ORE, new ItemStack(Items.field_151044_h), 0.1f);
            FFDRecipes.addSmelting(FFDItems.DEEPSLATE_IRON_ORE, new ItemStack(Items.field_151042_j), 0.7f);
            FFDRecipes.addSmelting(FFDItems.DEEPSLATE_GOLD_ORE, new ItemStack(Items.field_151043_k), 1.0f);
            FFDRecipes.addSmelting(FFDItems.DEEPSLATE_REDSTONE_ORE, new ItemStack(Items.field_151137_ax), 0.7f);
            FFDRecipes.addSmelting(FFDItems.DEEPSLATE_LAPIS_ORE, new ItemStack(Items.field_151100_aR, 1, EnumDyeColor.BLUE.func_176767_b()), 0.2f);
            FFDRecipes.addSmelting(FFDItems.DEEPSLATE_DIAMOND_ORE, new ItemStack(Items.field_151045_i), 1.0f);
            FFDRecipes.addSmelting(FFDItems.DEEPSLATE_EMERALD_ORE, new ItemStack(Items.field_151166_bC), 1.0f);
        }
        if (FFDItems.isRawOreEnabled()) {
            for (int i = 0; i < FFDRawOres.NAMES.length; ++i) {
                if (FFDRawOres.isCopper(FFDRawOres.NAMES[i])) continue;
                FFDRecipes.addRawOreSmelting(i);
            }
        }
        if (FFDItems.isCopperEnabled()) {
            ItemStack copper = FFDItems.effectiveStack(FFDItems.COPPER_INGOT, FFDConfig.furnaceOutputAmount);
            FFDRecipes.addSmelting(FFDItems.RAW_COPPER, copper, 0.7f);
            FFDRecipes.addRawBlockSmelting(2, FFDItems.effectiveStack(FFDItems.COPPER_BLOCK));
            FFDRecipes.addSmelting(FFDItems.COPPER_ORE, FFDItems.COPPER_INGOT, 0.7f);
            if (FFDItems.isDeepslateEnabled()) {
                FFDRecipes.addSmelting(FFDItems.DEEPSLATE_COPPER_ORE, FFDItems.COPPER_INGOT, 0.7f);
            }
        }
        FFDRecipes.addCustomRawOreSmelting();
        FFDFutureMcRecipes.register();
    }

    private static void addSmelting(Item input, Item output, float experience) {
        if (FFDItems.isItemRegistered(output)) {
            FFDRecipes.addSmelting(input, new ItemStack(output), experience);
        }
    }

    private static void addSmelting(Item input, ItemStack output, float experience) {
        if (input != null && FFDItems.isItemRegistered(input) && output != null && !output.func_190926_b()) {
            GameRegistry.addSmelting((ItemStack)new ItemStack(input), (ItemStack)output, (float)experience);
        }
    }

    private static void addRawOreSmelting(int index) {
        Item raw = FFDItems.RAW_ORE_ITEMS[index];
        if (!FFDItems.isItemRegistered(raw)) {
            return;
        }
        String name = FFDRawOres.NAMES[index];
        ItemStack output = "iron".equals(name) ? new ItemStack(Items.field_151042_j) : ("gold".equals(name) ? new ItemStack(Items.field_151043_k) : ("copper".equals(name) ? FFDItems.effectiveStack(FFDItems.COPPER_INGOT) : FFDRecipes.firstOreStack(FFDRawOres.refinedOreNames(name))));
        if (output.func_190926_b()) {
            return;
        }
        output.func_190920_e(FFDConfig.furnaceOutputAmount);
        FFDRecipes.addSmelting(raw, output, "gold".equals(name) ? 1.0f : 0.7f);
        FFDRecipes.addRawBlockSmelting(index, FFDRecipes.refinedBlockStack(name));
    }

    private static ItemStack firstOreStack(String[] names) {
        for (String name : names) {
            ItemStack stack = FFDCompat.firstOreDictionaryStack(name);
            if (stack.func_190926_b()) continue;
            return stack;
        }
        return ItemStack.field_190927_a;
    }

    private static ItemStack refinedBlockStack(String name) {
        String[] refinedNames;
        if ("iron".equals(name)) {
            return new ItemStack(Blocks.field_150339_S);
        }
        if ("gold".equals(name)) {
            return new ItemStack(Blocks.field_150340_R);
        }
        for (String refinedName : refinedNames = FFDRawOres.refinedOreNames(name)) {
            String suffix = refinedName.startsWith("ingot") ? refinedName.substring("ingot".length()) : FFDRawOres.capitalize(name);
            ItemStack stack = FFDCompat.firstOreDictionaryStack("block" + suffix);
            if (stack.func_190926_b()) continue;
            return stack;
        }
        return ItemStack.field_190927_a;
    }

    private static void addRawBlockSmelting(int index, ItemStack output) {
        if (!FFDConfig.rawBlockSmelt || output.func_190926_b() || !FFDItems.isItemRegistered(FFDItems.RAW_ORE_BLOCK_ITEMS[index])) {
            return;
        }
        GameRegistry.addSmelting((ItemStack)new ItemStack(FFDItems.RAW_ORE_BLOCK_ITEMS[index]), (ItemStack)output, (float)("gold".equals(FFDRawOres.NAMES[index]) ? 1.0f : 0.7f));
    }

    private static void addCustomRawOreSmelting() {
        for (FFDCustomRawOres.Entry entry : FFDCustomRawOres.entries()) {
            ItemStack raw = entry.rawStack();
            ItemStack output = entry.resolveSmeltResult();
            if (raw.func_190926_b() || output.func_190926_b()) continue;
            output.func_190920_e(FFDConfig.furnaceOutputAmount);
            GameRegistry.addSmelting((ItemStack)raw, (ItemStack)output, (float)0.7f);
            if (!FFDConfig.rawBlockSmelt) continue;
            ItemStack rawBlock = entry.blockStack();
            ItemStack refinedBlock = entry.resolveRefinedBlock();
            if (rawBlock.func_190926_b() || refinedBlock.func_190926_b()) continue;
            GameRegistry.addSmelting((ItemStack)rawBlock, (ItemStack)refinedBlock, (float)0.7f);
        }
    }
}

