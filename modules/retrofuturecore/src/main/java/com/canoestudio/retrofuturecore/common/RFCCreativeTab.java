package com.canoestudio.retrofuturecore.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemEnchantedBook;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.registry.RFCCustomRawOres;
import com.canoestudio.retrofuturecore.common.registry.RFCDeepslateOreCompat;
import com.canoestudio.retrofuturecore.common.registry.RFCEnchantments;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;

public final class RFCCreativeTab extends RFCDeferredCreativeTab {
    public static final RFCCreativeTab INSTANCE = new RFCCreativeTab();

    private RFCCreativeTab() {
        super(RetrofutureCore.MODID);
    }

    @Override
    public ItemStack createIcon() {
        ItemStack berries = com.canoestudio.retrofuturecore.api.village
                .VillageContentSupport.stack("sweet_berries");
        return berries.isEmpty() ? new ItemStack(Items.APPLE) : berries;
    }

    @Override
    public void displayAllRelevantItems(NonNullList<ItemStack> items) {
        super.displayAllRelevantItems(items);
        items.removeIf(stack -> !RFCItems.shouldDisplayInCreativeTab(stack));
        addRegisteredTridentEnchantmentBooks(items);
        regroupDeepslateOres(items);
        regroupRawOres(items);
        regroupWoodItems(items);
    }

    private static void addRegisteredTridentEnchantmentBooks(NonNullList<ItemStack> items) {
        addRegisteredEnchantmentBooks(items, RFCEnchantments.LOYALTY);
        addRegisteredEnchantmentBooks(items, RFCEnchantments.IMPALING);
        addRegisteredEnchantmentBooks(items, RFCEnchantments.RIPTIDE);
        addRegisteredEnchantmentBooks(items, RFCEnchantments.CHANNELING);
    }

    private static void addRegisteredEnchantmentBooks(NonNullList<ItemStack> items,
                                                      Enchantment enchantment) {
        if (enchantment.getRegistryName() == null
                || ForgeRegistries.ENCHANTMENTS.getValue(enchantment.getRegistryName())
                != enchantment) {
            return;
        }
        for (int level = enchantment.getMinLevel(); level <= enchantment.getMaxLevel(); level++) {
            items.add(ItemEnchantedBook.getEnchantedItemStack(
                    new EnchantmentData(enchantment, level)));
        }
    }

    private static void regroupDeepslateOres(NonNullList<ItemStack> items) {
        List<Item> order = new ArrayList<>();
        order.add(RFCItems.COPPER_ORE);
        order.add(RFCItems.DEEPSLATE_COAL_ORE);
        order.add(RFCItems.DEEPSLATE_IRON_ORE);
        order.add(RFCItems.DEEPSLATE_COPPER_ORE);
        order.add(RFCItems.DEEPSLATE_GOLD_ORE);
        order.add(RFCItems.DEEPSLATE_REDSTONE_ORE);
        order.add(RFCItems.DEEPSLATE_LAPIS_ORE);
        order.add(RFCItems.DEEPSLATE_DIAMOND_ORE);
        order.add(RFCItems.DEEPSLATE_EMERALD_ORE);
        order.addAll(RFCDeepslateOreCompat.items());
        regroupItems(items, order);
    }

    private static void regroupWoodItems(NonNullList<ItemStack> items) {
        List<Item> order = new ArrayList<>();
        Collections.addAll(order, RFCItems.CRIMSON_STEM, RFCItems.WARPED_STEM);
        Collections.addAll(order, RFCItems.STRIPPED_LOG_ITEMS);
        Collections.addAll(order, RFCItems.STRIPPED_CRIMSON_STEM, RFCItems.STRIPPED_WARPED_STEM,
                RFCItems.CRIMSON_HYPHAE, RFCItems.WARPED_HYPHAE);
        Collections.addAll(order, RFCItems.STRIPPED_WOOD_ITEMS);
        Collections.addAll(order, RFCItems.STRIPPED_CRIMSON_HYPHAE, RFCItems.STRIPPED_WARPED_HYPHAE,
                RFCItems.CRIMSON_PLANKS, RFCItems.WARPED_PLANKS,
                RFCItems.CRIMSON_STAIRS, RFCItems.WARPED_STAIRS,
                RFCItems.CRIMSON_SLAB, RFCItems.WARPED_SLAB,
                RFCItems.CRIMSON_FENCE, RFCItems.WARPED_FENCE,
                RFCItems.CRIMSON_FENCE_GATE, RFCItems.WARPED_FENCE_GATE,
                RFCItems.CRIMSON_DOOR, RFCItems.WARPED_DOOR);
        Collections.addAll(order, RFCItems.OVERWORLD_TRAPDOOR_ITEMS);
        Collections.addAll(order, RFCItems.CRIMSON_TRAPDOOR, RFCItems.WARPED_TRAPDOOR);
        Collections.addAll(order, RFCItems.OVERWORLD_BUTTON_ITEMS);
        Collections.addAll(order, RFCItems.CRIMSON_BUTTON, RFCItems.WARPED_BUTTON);
        Collections.addAll(order, RFCItems.OVERWORLD_PRESSURE_PLATE_ITEMS);
        Collections.addAll(order, RFCItems.CRIMSON_PRESSURE_PLATE, RFCItems.WARPED_PRESSURE_PLATE);
        regroupItems(items, order);
    }

    private static void regroupItems(NonNullList<ItemStack> items, List<Item> order) {
        List<ItemStack> grouped = new ArrayList<>();
        int firstIndex = -1;
        for (Item item : order) {
            for (int index = 0; index < items.size(); index++) {
                if (items.get(index).getItem() == item) {
                    if (firstIndex < 0 || index < firstIndex) {
                        firstIndex = index;
                    }
                    grouped.add(items.get(index));
                    break;
                }
            }
        }
        if (firstIndex < 0) {
            return;
        }
        items.removeIf(stack -> order.contains(stack.getItem()));
        items.addAll(firstIndex, grouped);
    }

    private static void regroupRawOres(NonNullList<ItemStack> items) {
        List<ItemStack> rawOres = new ArrayList<>();
        List<ItemStack> rawOreBlocks = new ArrayList<>();
        int firstRawIndex = -1;
        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i).getItem();
            if (isRawOre(item)) {
                if (firstRawIndex < 0) {
                    firstRawIndex = i;
                }
                rawOres.add(items.get(i));
            } else if (isRawOreBlock(item)) {
                if (firstRawIndex < 0) {
                    firstRawIndex = i;
                }
                rawOreBlocks.add(items.get(i));
            }
        }
        if (firstRawIndex < 0) {
            return;
        }
        items.removeIf(stack -> isRawOre(stack.getItem()) || isRawOreBlock(stack.getItem()));
        items.addAll(firstRawIndex, rawOres);
        items.addAll(firstRawIndex + rawOres.size(), rawOreBlocks);
    }

    private static boolean isRawOre(Item item) {
        for (Item rawOre : RFCItems.RAW_ORE_ITEMS) {
            if (item == rawOre) {
                return true;
            }
        }
        for (RFCCustomRawOres.Entry entry : RFCCustomRawOres.entries()) {
            if (item == entry.item()) {
                return true;
            }
        }
        return false;
    }

    private static boolean isRawOreBlock(Item item) {
        for (Item rawOreBlock : RFCItems.RAW_ORE_BLOCK_ITEMS) {
            if (item == rawOreBlock) {
                return true;
            }
        }
        for (RFCCustomRawOres.Entry entry : RFCCustomRawOres.entries()) {
            if (item == entry.blockItem()) {
                return true;
            }
        }
        return false;
    }
}
