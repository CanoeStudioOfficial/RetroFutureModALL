package com.canoestudio.retrofuturecore.common;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.UniversalBucket;

public final class RFCCreativeTabs {
    private static final Set<String> REDSTONE_BLOCKS = tokens(
            "button", "pressure_plate", "door", "trapdoor", "fence_gate",
            "target", "lightning_rod", "lectern", "observer", "piston",
            "repeater", "comparator", "redstone", "lever", "daylight_detector");
    private static final Set<String> DECORATION_BLOCKS = tokens(
            "azalea", "bamboo", "bell", "bush", "cactus", "campfire", "candle",
            "carpet", "cave_vines", "chest", "coral", "dripleaf", "fern",
            "flower", "flower_pot", "glass_pane", "glow_lichen", "grass",
            "hanging_roots", "honey_block", "kelp", "lantern", "leaves",
            "lily_pad", "moss", "mushroom", "nylium", "plant", "pot", "roots",
            "sapling", "seagrass", "sea_pickle", "sign", "spore_blossom",
            "sweet_berry", "torch", "vine", "wart");
    private static final Set<String> FUNCTIONAL_BLOCKS = tokens(
            "anvil", "barrel", "beacon", "bee_nest", "beehive", "bell",
            "blast_furnace", "bookshelf", "brewing_stand", "campfire",
            "cartography_table", "cauldron", "chest", "composter", "crafting",
            "furnace", "grindstone", "jigsaw", "lectern", "loom", "smithing",
            "smoker", "stonecutter", "table");
    private static final Set<String> COMBAT_ITEMS = tokens(
            "arrow", "axe", "boots", "bow", "chestplate", "crossbow", "helmet",
            "horse_armor", "leggings", "shield", "sword", "trident");
    private static final Set<String> TOOL_ITEMS = tokens(
            "bucket", "compass", "elytra", "firework", "fishing_rod", "flint",
            "goat_horn", "hoe", "map", "minecart", "music_disc", "pickaxe",
            "record", "shears", "shovel", "spyglass");

    private RFCCreativeTabs() {
    }

    public static CreativeTabs forBlock(Block block) {
        ResourceLocation id = block.getRegistryName();
        String path = id == null ? "" : id.getPath();
        if (contains(REDSTONE_BLOCKS, path)) {
            return CreativeTabs.REDSTONE;
        }
        Material material = block.getDefaultState().getMaterial();
        if (block instanceof BlockBush || material == Material.PLANTS
                || material == Material.VINE || material == Material.LEAVES
                || material == Material.CORAL || contains(DECORATION_BLOCKS, path)
                || contains(FUNCTIONAL_BLOCKS, path)) {
            return CreativeTabs.DECORATIONS;
        }
        return CreativeTabs.BUILDING_BLOCKS;
    }

    public static CreativeTabs forItem(Item item) {
        ResourceLocation id = item.getRegistryName();
        String path = id == null ? "" : id.getPath();
        if (item instanceof ItemBlock) {
            return forBlock(((ItemBlock) item).getBlock());
        }
        if (item instanceof ItemMonsterPlacer || path.endsWith("_spawn_egg")) {
            return CreativeTabs.MISC;
        }
        if (item instanceof ItemFood) {
            return CreativeTabs.FOOD;
        }
        if (item instanceof ItemArmor || item instanceof ItemSword
                || item instanceof ItemTool || contains(COMBAT_ITEMS, path)) {
            return CreativeTabs.COMBAT;
        }
        if (path.equals("potion") || path.contains("brewing") || path.endsWith("_bottle")) {
            return CreativeTabs.BREWING;
        }
        if (path.endsWith("_boat") || path.endsWith("_minecart") || path.endsWith("_rail")) {
            return CreativeTabs.TRANSPORTATION;
        }
        if (item instanceof ItemBucket || item instanceof UniversalBucket
                || contains(TOOL_ITEMS, path)) {
            return CreativeTabs.TOOLS;
        }
        if (contains(REDSTONE_BLOCKS, path)) {
            return CreativeTabs.REDSTONE;
        }
        if (contains(DECORATION_BLOCKS, path)) {
            return CreativeTabs.DECORATIONS;
        }
        return CreativeTabs.MISC;
    }

    private static Set<String> tokens(String... values) {
        return new HashSet<>(Arrays.asList(values));
    }

    private static boolean contains(Set<String> tokens, String path) {
        for (String token : tokens) {
            if (path.equals(token) || path.endsWith("_" + token)
                    || path.contains("_" + token + "_")) {
                return true;
            }
        }
        return false;
    }
}
