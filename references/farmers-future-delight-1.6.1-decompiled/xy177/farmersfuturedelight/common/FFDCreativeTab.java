/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.enchantment.Enchantment
 *  net.minecraft.enchantment.EnchantmentData
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemEnchantedBook
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.NonNullList
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemEnchantedBook;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.common.FFDDeferredCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDCustomRawOres;
import xy177.farmersfuturedelight.common.registry.FFDDeepslateOreCompat;
import xy177.farmersfuturedelight.common.registry.FFDEnchantments;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public final class FFDCreativeTab
extends FFDDeferredCreativeTab {
    public static final FFDCreativeTab INSTANCE = new FFDCreativeTab();

    private FFDCreativeTab() {
        super("farmers_future_delight");
    }

    public ItemStack func_78016_d() {
        ItemStack berries = FFDItems.effectiveStack(FFDItems.SWEET_BERRIES);
        return berries.func_190926_b() ? new ItemStack(Items.field_151034_e) : berries;
    }

    public void func_78018_a(NonNullList<ItemStack> items) {
        super.func_78018_a(items);
        items.removeIf(stack -> !FFDItems.shouldDisplayInCreativeTab(stack));
        FFDCreativeTab.addRegisteredTridentEnchantmentBooks(items);
        FFDCreativeTab.regroupDeepslateOres(items);
        FFDCreativeTab.regroupRawOres(items);
        FFDCreativeTab.regroupWoodItems(items);
    }

    private static void addRegisteredTridentEnchantmentBooks(NonNullList<ItemStack> items) {
        FFDCreativeTab.addRegisteredEnchantmentBooks(items, FFDEnchantments.LOYALTY);
        FFDCreativeTab.addRegisteredEnchantmentBooks(items, FFDEnchantments.IMPALING);
        FFDCreativeTab.addRegisteredEnchantmentBooks(items, FFDEnchantments.RIPTIDE);
        FFDCreativeTab.addRegisteredEnchantmentBooks(items, FFDEnchantments.CHANNELING);
    }

    private static void addRegisteredEnchantmentBooks(NonNullList<ItemStack> items, Enchantment enchantment) {
        if (enchantment.getRegistryName() == null || ForgeRegistries.ENCHANTMENTS.getValue(enchantment.getRegistryName()) != enchantment) {
            return;
        }
        for (int level = enchantment.func_77319_d(); level <= enchantment.func_77325_b(); ++level) {
            items.add((Object)ItemEnchantedBook.func_92111_a((EnchantmentData)new EnchantmentData(enchantment, level)));
        }
    }

    private static void regroupDeepslateOres(NonNullList<ItemStack> items) {
        ArrayList<Item> order = new ArrayList<Item>();
        order.add(FFDItems.COPPER_ORE);
        order.add(FFDItems.DEEPSLATE_COAL_ORE);
        order.add(FFDItems.DEEPSLATE_IRON_ORE);
        order.add(FFDItems.DEEPSLATE_COPPER_ORE);
        order.add(FFDItems.DEEPSLATE_GOLD_ORE);
        order.add(FFDItems.DEEPSLATE_REDSTONE_ORE);
        order.add(FFDItems.DEEPSLATE_LAPIS_ORE);
        order.add(FFDItems.DEEPSLATE_DIAMOND_ORE);
        order.add(FFDItems.DEEPSLATE_EMERALD_ORE);
        order.addAll(FFDDeepslateOreCompat.items());
        FFDCreativeTab.regroupItems(items, order);
    }

    private static void regroupWoodItems(NonNullList<ItemStack> items) {
        ArrayList<Item> order = new ArrayList<Item>();
        Collections.addAll(order, FFDItems.CHERRY_LOG, FFDItems.CHERRY_WOOD, FFDItems.STRIPPED_CHERRY_LOG, FFDItems.STRIPPED_CHERRY_WOOD, FFDItems.CHERRY_PLANKS, FFDItems.CHERRY_STAIRS, FFDItems.CHERRY_SLAB, FFDItems.CHERRY_FENCE, FFDItems.CHERRY_FENCE_GATE, FFDItems.CHERRY_DOOR, FFDItems.CHERRY_TRAPDOOR, FFDItems.CHERRY_PRESSURE_PLATE, FFDItems.CHERRY_BUTTON, FFDItems.CHERRY_SIGN);
        Collections.addAll(order, FFDItems.MANGROVE_LOG, FFDItems.MANGROVE_WOOD, FFDItems.STRIPPED_MANGROVE_LOG, FFDItems.STRIPPED_MANGROVE_WOOD, FFDItems.MANGROVE_PLANKS, FFDItems.MANGROVE_STAIRS, FFDItems.MANGROVE_SLAB, FFDItems.MANGROVE_FENCE, FFDItems.MANGROVE_FENCE_GATE, FFDItems.MANGROVE_DOOR, FFDItems.MANGROVE_TRAPDOOR, FFDItems.MANGROVE_PRESSURE_PLATE, FFDItems.MANGROVE_BUTTON, FFDItems.MANGROVE_SIGN);
        Collections.addAll(order, FFDItems.BAMBOO_BLOCK, FFDItems.STRIPPED_BAMBOO_BLOCK, FFDItems.BAMBOO_PLANKS, FFDItems.BAMBOO_MOSAIC, FFDItems.BAMBOO_STAIRS, FFDItems.BAMBOO_MOSAIC_STAIRS, FFDItems.BAMBOO_SLAB, FFDItems.BAMBOO_MOSAIC_SLAB, FFDItems.BAMBOO_FENCE, FFDItems.BAMBOO_FENCE_GATE, FFDItems.BAMBOO_DOOR, FFDItems.BAMBOO_TRAPDOOR, FFDItems.BAMBOO_PRESSURE_PLATE, FFDItems.BAMBOO_BUTTON, FFDItems.BAMBOO_SIGN);
        Collections.addAll(order, FFDItems.FUTURE_BOATS);
        Collections.addAll(order, FFDItems.CRIMSON_STEM, FFDItems.WARPED_STEM);
        Collections.addAll(order, FFDItems.STRIPPED_LOG_ITEMS);
        Collections.addAll(order, FFDItems.STRIPPED_CRIMSON_STEM, FFDItems.STRIPPED_WARPED_STEM, FFDItems.CRIMSON_HYPHAE, FFDItems.WARPED_HYPHAE);
        Collections.addAll(order, FFDItems.STRIPPED_WOOD_ITEMS);
        Collections.addAll(order, FFDItems.STRIPPED_CRIMSON_HYPHAE, FFDItems.STRIPPED_WARPED_HYPHAE, FFDItems.CRIMSON_PLANKS, FFDItems.WARPED_PLANKS, FFDItems.CRIMSON_STAIRS, FFDItems.WARPED_STAIRS, FFDItems.CRIMSON_SLAB, FFDItems.WARPED_SLAB, FFDItems.CRIMSON_FENCE, FFDItems.WARPED_FENCE, FFDItems.CRIMSON_FENCE_GATE, FFDItems.WARPED_FENCE_GATE, FFDItems.CRIMSON_DOOR, FFDItems.WARPED_DOOR);
        Collections.addAll(order, FFDItems.OVERWORLD_TRAPDOOR_ITEMS);
        Collections.addAll(order, FFDItems.CRIMSON_TRAPDOOR, FFDItems.WARPED_TRAPDOOR);
        Collections.addAll(order, FFDItems.OVERWORLD_BUTTON_ITEMS);
        Collections.addAll(order, FFDItems.CRIMSON_BUTTON, FFDItems.WARPED_BUTTON);
        Collections.addAll(order, FFDItems.OVERWORLD_PRESSURE_PLATE_ITEMS);
        Collections.addAll(order, FFDItems.CRIMSON_PRESSURE_PLATE, FFDItems.WARPED_PRESSURE_PLATE);
        FFDCreativeTab.regroupItems(items, order);
    }

    private static void regroupItems(NonNullList<ItemStack> items, List<Item> order) {
        ArrayList<Object> grouped = new ArrayList<Object>();
        int firstIndex = -1;
        block0: for (Item item : order) {
            for (int index = 0; index < items.size(); ++index) {
                if (((ItemStack)items.get(index)).func_77973_b() != item) continue;
                if (firstIndex < 0 || index < firstIndex) {
                    firstIndex = index;
                }
                grouped.add(items.get(index));
                continue block0;
            }
        }
        if (firstIndex < 0) {
            return;
        }
        items.removeIf(stack -> order.contains(stack.func_77973_b()));
        items.addAll(firstIndex, grouped);
    }

    private static void regroupRawOres(NonNullList<ItemStack> items) {
        ArrayList<Object> rawOres = new ArrayList<Object>();
        ArrayList<Object> rawOreBlocks = new ArrayList<Object>();
        int firstRawIndex = -1;
        for (int i = 0; i < items.size(); ++i) {
            Item item = ((ItemStack)items.get(i)).func_77973_b();
            if (FFDCreativeTab.isRawOre(item)) {
                if (firstRawIndex < 0) {
                    firstRawIndex = i;
                }
                rawOres.add(items.get(i));
                continue;
            }
            if (!FFDCreativeTab.isRawOreBlock(item)) continue;
            if (firstRawIndex < 0) {
                firstRawIndex = i;
            }
            rawOreBlocks.add(items.get(i));
        }
        if (firstRawIndex < 0) {
            return;
        }
        items.removeIf(stack -> FFDCreativeTab.isRawOre(stack.func_77973_b()) || FFDCreativeTab.isRawOreBlock(stack.func_77973_b()));
        items.addAll(firstRawIndex, rawOres);
        items.addAll(firstRawIndex + rawOres.size(), rawOreBlocks);
    }

    private static boolean isRawOre(Item item) {
        for (Item rawOre : FFDItems.RAW_ORE_ITEMS) {
            if (item != rawOre) continue;
            return true;
        }
        for (FFDCustomRawOres.Entry entry : FFDCustomRawOres.entries()) {
            if (item != entry.item()) continue;
            return true;
        }
        return false;
    }

    private static boolean isRawOreBlock(Item item) {
        for (Item rawOreBlock : FFDItems.RAW_ORE_BLOCK_ITEMS) {
            if (item != rawOreBlock) continue;
            return true;
        }
        for (FFDCustomRawOres.Entry entry : FFDCustomRawOres.entries()) {
            if (item != entry.blockItem()) continue;
            return true;
        }
        return false;
    }
}

