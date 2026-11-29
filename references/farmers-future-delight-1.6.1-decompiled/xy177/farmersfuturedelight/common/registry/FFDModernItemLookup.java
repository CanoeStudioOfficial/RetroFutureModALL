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
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public final class FFDModernItemLookup {
    private static final Map<String, ItemStack> LEGACY;

    private FFDModernItemLookup() {
    }

    private static void map(String name, ItemStack stack) {
        LEGACY.put(name, stack);
    }

    public static ItemStack resolve(String name) {
        ResourceLocation id = new ResourceLocation(name);
        if (!"minecraft".equals(id.func_110624_b())) {
            Item item = (Item)ForgeRegistries.ITEMS.getValue(id);
            return item == null || item == Items.field_190931_a ? ItemStack.field_190927_a : new ItemStack(item);
        }
        String path = id.func_110623_a();
        if ("stone_stairs".equals(path) || "stone_slab".equals(path)) {
            Item local = FFDItems.localBlockItem(new ResourceLocation("farmers_future_delight", path));
            return local == null ? ItemStack.field_190927_a : FFDItems.effectiveStack(local);
        }
        ItemStack mapped = LEGACY.get(path);
        if (mapped != null) {
            return mapped.func_77946_l();
        }
        if ("kelp".equals(path)) {
            return FFDItems.effectiveStack(FFDItems.KELP);
        }
        if ("white_dye".equals(path)) {
            return FFDItems.effectiveStack(FFDItems.WHITE_DYE);
        }
        if ("blue_dye".equals(path)) {
            return FFDItems.effectiveStack(FFDItems.BLUE_DYE);
        }
        if ("brown_dye".equals(path)) {
            return FFDItems.effectiveStack(FFDItems.BROWN_DYE);
        }
        if ("black_dye".equals(path)) {
            return FFDItems.effectiveStack(FFDItems.BLACK_DYE);
        }
        if ("tropical_fish_bucket".equals(path)) {
            return FFDItems.effectiveStack(FFDItems.TROPICAL_FISH_BUCKET);
        }
        if ("pufferfish_bucket".equals(path)) {
            return FFDItems.effectiveStack(FFDItems.PUFFERFISH_BUCKET);
        }
        if ("nautilus_shell".equals(path)) {
            return FFDItems.effectiveStack(FFDItems.NAUTILUS_SHELL);
        }
        if ("sea_pickle".equals(path)) {
            return FFDItems.effectiveStack(FFDItems.SEA_PICKLE);
        }
        if ("dried_kelp".equals(path)) {
            return FFDItems.effectiveStack(FFDItems.DRIED_KELP);
        }
        if ("sweet_berries".equals(path)) {
            return FFDItems.effectiveStack(FFDItems.SWEET_BERRIES);
        }
        if ("glow_berries".equals(path)) {
            return FFDItems.effectiveStack(FFDItems.GLOW_BERRIES);
        }
        if ("music_disc_otherside".equals(path)) {
            return FFDItems.effectiveStack(FFDItems.MUSIC_DISC_OTHERSIDE);
        }
        if ("raw_gold".equals(path)) {
            return FFDItems.effectiveStack(FFDItems.RAW_GOLD);
        }
        if ("raw_iron".equals(path)) {
            return FFDItems.effectiveStack(FFDItems.RAW_IRON);
        }
        if ("raw_copper".equals(path)) {
            return FFDItems.effectiveStack(FFDItems.RAW_COPPER);
        }
        if ("pumpkin".equals(path)) {
            return FFDItems.effectiveStack(FFDItems.PUMPKIN);
        }
        if ("golden_dandelion".equals(path)) {
            return FFDItems.effectiveStack(FFDItems.GOLDEN_DANDELION);
        }
        Item item = (Item)ForgeRegistries.ITEMS.getValue(id);
        if (item != null && item != Items.field_190931_a) {
            return new ItemStack(item);
        }
        ResourceLocation localId = new ResourceLocation("farmers_future_delight", path);
        item = FFDItems.localBlockItem(localId);
        if (item != null) {
            return FFDItems.effectiveStack(item);
        }
        item = (Item)ForgeRegistries.ITEMS.getValue(localId);
        if (item != null && item != Items.field_190931_a) {
            return new ItemStack(item);
        }
        return ItemStack.field_190927_a;
    }

    static {
        int index;
        LEGACY = new HashMap<String, ItemStack>();
        FFDModernItemLookup.map("cod", new ItemStack(Items.field_151115_aP));
        FFDModernItemLookup.map("salmon", new ItemStack(Items.field_151115_aP, 1, 1));
        FFDModernItemLookup.map("tropical_fish", new ItemStack(Items.field_151115_aP, 1, 2));
        FFDModernItemLookup.map("pufferfish", new ItemStack(Items.field_151115_aP, 1, 3));
        FFDModernItemLookup.map("cooked_cod", new ItemStack(Items.field_179566_aV));
        FFDModernItemLookup.map("cooked_salmon", new ItemStack(Items.field_179566_aV, 1, 1));
        FFDModernItemLookup.map("charcoal", new ItemStack(Items.field_151044_h, 1, 1));
        FFDModernItemLookup.map("sugar_cane", new ItemStack(Items.field_151120_aE));
        FFDModernItemLookup.map("terracotta", new ItemStack(Blocks.field_150405_ch));
        FFDModernItemLookup.map("stone_brick_stairs", new ItemStack(Blocks.field_150390_bg));
        FFDModernItemLookup.map("cobblestone_stairs", new ItemStack(Blocks.field_150446_ar));
        FFDModernItemLookup.map("mossy_cobblestone", new ItemStack(Blocks.field_150341_Y));
        FFDModernItemLookup.map("cobblestone_wall", new ItemStack(Blocks.field_150463_bK));
        FFDModernItemLookup.map("mossy_cobblestone_wall", new ItemStack(Blocks.field_150463_bK, 1, 1));
        FFDModernItemLookup.map("smooth_stone_slab", new ItemStack((Block)Blocks.field_150333_U, 1, 0));
        FFDModernItemLookup.map("sandstone_slab", new ItemStack((Block)Blocks.field_150333_U, 1, 1));
        FFDModernItemLookup.map("cobblestone_slab", new ItemStack((Block)Blocks.field_150333_U, 1, 3));
        FFDModernItemLookup.map("brick_slab", new ItemStack((Block)Blocks.field_150333_U, 1, 4));
        FFDModernItemLookup.map("stone_brick_slab", new ItemStack((Block)Blocks.field_150333_U, 1, 5));
        FFDModernItemLookup.map("nether_brick_slab", new ItemStack((Block)Blocks.field_150333_U, 1, 6));
        FFDModernItemLookup.map("quartz_slab", new ItemStack((Block)Blocks.field_150333_U, 1, 7));
        FFDModernItemLookup.map("red_sandstone_slab", new ItemStack((Block)Blocks.field_180389_cP));
        FFDModernItemLookup.map("lapis_lazuli", new ItemStack(Items.field_151100_aR, 1, 4));
        FFDModernItemLookup.map("bone_meal", new ItemStack(Items.field_151100_aR, 1, 15));
        FFDModernItemLookup.map("cocoa_beans", new ItemStack(Items.field_151100_aR, 1, 3));
        FFDModernItemLookup.map("nether_brick", new ItemStack(Items.field_151130_bT));
        FFDModernItemLookup.map("nether_quartz_ore", new ItemStack(Blocks.field_150449_bY));
        FFDModernItemLookup.map("bricks", new ItemStack(Blocks.field_150336_V));
        FFDModernItemLookup.map("nether_bricks", new ItemStack(Blocks.field_150385_bj));
        FFDModernItemLookup.map("red_nether_bricks", new ItemStack(Blocks.field_189879_dh));
        FFDModernItemLookup.map("stone_bricks", new ItemStack(Blocks.field_150417_aV));
        FFDModernItemLookup.map("mossy_stone_bricks", new ItemStack(Blocks.field_150417_aV, 1, 1));
        FFDModernItemLookup.map("cracked_stone_bricks", new ItemStack(Blocks.field_150417_aV, 1, 2));
        FFDModernItemLookup.map("chiseled_stone_bricks", new ItemStack(Blocks.field_150417_aV, 1, 3));
        FFDModernItemLookup.map("end_stone_bricks", new ItemStack(Blocks.field_185772_cY));
        FFDModernItemLookup.map("chiseled_sandstone", new ItemStack(Blocks.field_150322_A, 1, 1));
        FFDModernItemLookup.map("cut_sandstone", new ItemStack(Blocks.field_150322_A, 1, 2));
        FFDModernItemLookup.map("chiseled_red_sandstone", new ItemStack(Blocks.field_180395_cM, 1, 1));
        FFDModernItemLookup.map("cut_red_sandstone", new ItemStack(Blocks.field_180395_cM, 1, 2));
        FFDModernItemLookup.map("prismarine_bricks", new ItemStack(Blocks.field_180397_cI, 1, 1));
        FFDModernItemLookup.map("dark_prismarine", new ItemStack(Blocks.field_180397_cI, 1, 2));
        FFDModernItemLookup.map("chiseled_quartz_block", new ItemStack(Blocks.field_150371_ca, 1, 1));
        FFDModernItemLookup.map("quartz_pillar", new ItemStack(Blocks.field_150371_ca, 1, 2));
        FFDModernItemLookup.map("dandelion", new ItemStack((Block)Blocks.field_150327_N));
        FFDModernItemLookup.map("dead_bush", new ItemStack((Block)Blocks.field_150330_I));
        FFDModernItemLookup.map("snow_block", new ItemStack(Blocks.field_150433_aE));
        FFDModernItemLookup.map("short_grass", new ItemStack((Block)Blocks.field_150329_H, 1, 1));
        FFDModernItemLookup.map("fern", new ItemStack((Block)Blocks.field_150329_H, 1, 2));
        FFDModernItemLookup.map("melon", new ItemStack(Blocks.field_150440_ba));
        FFDModernItemLookup.map("melon_slice", new ItemStack(Items.field_151127_ba));
        FFDModernItemLookup.map("lily_pad", new ItemStack(Blocks.field_150392_bi));
        FFDModernItemLookup.map("carved_pumpkin", new ItemStack(Blocks.field_150423_aK));
        FFDModernItemLookup.map("podzol", new ItemStack(Blocks.field_150346_d, 1, 2));
        FFDModernItemLookup.map("red_sand", new ItemStack((Block)Blocks.field_150354_m, 1, 1));
        FFDModernItemLookup.map("ocean_monument_map", new ItemStack((Item)Items.field_151098_aY));
        FFDModernItemLookup.map("woodland_mansion_map", new ItemStack((Item)Items.field_151098_aY));
        FFDModernItemLookup.map("taiga_village_map", new ItemStack((Item)Items.field_151098_aY));
        FFDModernItemLookup.map("snowy_village_map", new ItemStack((Item)Items.field_151098_aY));
        FFDModernItemLookup.map("savanna_village_map", new ItemStack((Item)Items.field_151098_aY));
        FFDModernItemLookup.map("plains_village_map", new ItemStack((Item)Items.field_151098_aY));
        FFDModernItemLookup.map("desert_village_map", new ItemStack((Item)Items.field_151098_aY));
        FFDModernItemLookup.map("swamp_hut_map", new ItemStack((Item)Items.field_151098_aY));
        FFDModernItemLookup.map("jungle_pyramid_map", new ItemStack((Item)Items.field_151098_aY));
        String[] stones = new String[]{"stone", "granite", "polished_granite", "diorite", "polished_diorite", "andesite", "polished_andesite"};
        for (int index2 = 0; index2 < stones.length; ++index2) {
            FFDModernItemLookup.map(stones[index2], new ItemStack(Blocks.field_150348_b, 1, index2));
        }
        String[] flowers = new String[]{"poppy", "blue_orchid", "allium", "azure_bluet", "red_tulip", "orange_tulip", "white_tulip", "pink_tulip", "oxeye_daisy"};
        for (int index3 = 0; index3 < flowers.length; ++index3) {
            FFDModernItemLookup.map(flowers[index3], new ItemStack((Block)Blocks.field_150328_O, 1, index3));
        }
        String[] doublePlants = new String[]{"sunflower", "lilac", "tall_grass", "large_fern", "rose_bush", "peony"};
        for (index = 0; index < doublePlants.length; ++index) {
            FFDModernItemLookup.map(doublePlants[index], new ItemStack((Block)Blocks.field_150398_cm, 1, index));
        }
        for (index = 0; index < FFDBlocks.OVERWORLD_WOOD_NAMES.length; ++index) {
            String wood = FFDBlocks.OVERWORLD_WOOD_NAMES[index];
            FFDModernItemLookup.map(wood + "_leaves", new ItemStack((Block)(index < 4 ? Blocks.field_150362_t : Blocks.field_150361_u), 1, index % 4));
            FFDModernItemLookup.map(wood + "_log", new ItemStack(index < 4 ? Blocks.field_150364_r : Blocks.field_150363_s, 1, index % 4));
            FFDModernItemLookup.map(wood + "_sapling", new ItemStack(Blocks.field_150345_g, 1, index));
            FFDModernItemLookup.map(wood + "_planks", new ItemStack(Blocks.field_150344_f, 1, index));
            FFDModernItemLookup.map(wood + "_slab", new ItemStack((Block)Blocks.field_150376_bx, 1, index));
        }
        for (EnumDyeColor color : EnumDyeColor.values()) {
            String name = color == EnumDyeColor.SILVER ? "light_gray" : color.func_176610_l();
            FFDModernItemLookup.map(name + "_wool", new ItemStack(Blocks.field_150325_L, 1, color.func_176765_a()));
            FFDModernItemLookup.map(name + "_carpet", new ItemStack(Blocks.field_150404_cg, 1, color.func_176765_a()));
            FFDModernItemLookup.map(name + "_terracotta", new ItemStack(Blocks.field_150406_ce, 1, color.func_176765_a()));
            FFDModernItemLookup.map(name + "_stained_glass_pane", new ItemStack((Block)Blocks.field_150397_co, 1, color.func_176765_a()));
            if (color == EnumDyeColor.WHITE || color == EnumDyeColor.BLUE || color == EnumDyeColor.BROWN || color == EnumDyeColor.BLACK) continue;
            FFDModernItemLookup.map(name + "_dye", new ItemStack(Items.field_151100_aR, 1, color.func_176767_b()));
        }
    }
}

