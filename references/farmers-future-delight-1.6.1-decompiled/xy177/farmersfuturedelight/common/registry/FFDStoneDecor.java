/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.FurnaceRecipes
 *  net.minecraft.item.crafting.IRecipe
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraftforge.fml.common.registry.GameRegistry
 *  net.minecraftforge.oredict.ShapedOreRecipe
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.oredict.ShapedOreRecipe;
import xy177.farmersfuturedelight.common.block.BlockFutureSlab;
import xy177.farmersfuturedelight.common.block.BlockFutureStairs;
import xy177.farmersfuturedelight.common.block.BlockFutureStone;
import xy177.farmersfuturedelight.common.block.BlockModernWall;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public final class FFDStoneDecor {
    private static final List<Block> BLOCKS = new ArrayList<Block>();
    private static final List<Entry> ENTRIES = new ArrayList<Entry>();
    private static final Map<Block, ItemStack> WALLS = new LinkedHashMap<Block, ItemStack>();
    private static final Map<Block, Item> ITEMS = new IdentityHashMap<Block, Item>();
    public static final Block SMOOTH_STONE = FFDStoneDecor.smooth("smooth_stone", MapColor.field_151665_m);
    public static final Block SMOOTH_SANDSTONE = FFDStoneDecor.smooth("smooth_sandstone", MapColor.field_151658_d);
    public static final Block SMOOTH_RED_SANDSTONE = FFDStoneDecor.smooth("smooth_red_sandstone", MapColor.field_151676_q);
    public static final Block SMOOTH_QUARTZ = FFDStoneDecor.smooth("smooth_quartz", MapColor.field_151677_p);

    private FFDStoneDecor() {
    }

    private static Block smooth(String name, MapColor color) {
        BlockFutureStone block = new BlockFutureStone(name, 2.0f, 6.0f, SoundType.field_185851_d).setMapColor(color);
        BLOCKS.add(block);
        return block;
    }

    private static void family(String name, Block material, int metadata, float hardness, float resistance, boolean hasStairs) {
        IBlockState base = material.func_176203_a(metadata);
        BlockFutureStairs stairs = hasStairs ? new BlockFutureStairs(name + "_stairs", base, SoundType.field_185851_d) : null;
        BlockFutureSlab.Half slab = new BlockFutureSlab.Half(name + "_slab", SoundType.field_185851_d);
        BlockFutureSlab.Double doubleSlab = new BlockFutureSlab.Double(name + "_double_slab", SoundType.field_185851_d, slab);
        if (stairs != null) {
            BLOCKS.add((Block)stairs);
        }
        BLOCKS.add((Block)slab);
        BLOCKS.add((Block)doubleSlab);
        slab.setMapColor(base.func_185909_g(null, BlockPos.field_177992_a));
        doubleSlab.setMapColor(base.func_185909_g(null, BlockPos.field_177992_a));
        for (Block block : new Block[]{stairs, slab, doubleSlab}) {
            if (block == null) continue;
            block.func_149711_c(hardness);
            block.func_149752_b(resistance / 3.0f);
        }
        ENTRIES.add(new Entry(material, metadata, stairs, slab, doubleSlab));
    }

    private static void wall(String name, Block material, int metadata, float hardness, float resistance) {
        FFDStoneDecor.wall(name, material, metadata, new ItemStack(material, 1, metadata), hardness, resistance);
    }

    private static void wall(String name, Block material, int metadata, ItemStack recipeMaterial, float hardness, float resistance) {
        BlockModernWall block = new BlockModernWall(name + "_wall", material.func_176203_a(metadata), hardness, resistance);
        BLOCKS.add(block);
        WALLS.put(block, recipeMaterial);
    }

    public static List<Block> blocks() {
        return Collections.unmodifiableList(BLOCKS);
    }

    public static List<Entry> entries() {
        return Collections.unmodifiableList(ENTRIES);
    }

    public static boolean contains(Block block) {
        return BLOCKS.contains(block);
    }

    public static Item[] createItems() {
        ArrayList<Item> items = new ArrayList<Item>();
        for (Block block : new Block[]{SMOOTH_STONE, SMOOTH_SANDSTONE, SMOOTH_RED_SANDSTONE, SMOOTH_QUARTZ}) {
            items.add(FFDStoneDecor.remember(block, (Item)FFDItems.blockItem(block)));
        }
        for (Entry entry : ENTRIES) {
            if (entry.stairs != null) {
                items.add(FFDStoneDecor.remember((Block)entry.stairs, (Item)FFDItems.blockItem((Block)entry.stairs)));
            }
            items.add(FFDStoneDecor.remember((Block)entry.slab, (Item)FFDItems.slabItem(entry.slab, entry.doubleSlab)));
        }
        for (Block wall : WALLS.keySet()) {
            items.add(FFDStoneDecor.remember(wall, (Item)FFDItems.blockItem(wall)));
        }
        return items.toArray(new Item[0]);
    }

    private static Item remember(Block block, Item item) {
        ITEMS.put(block, item);
        return item;
    }

    public static ItemStack materialStack(Entry entry) {
        Item local = ITEMS.get(entry.material);
        return local == null ? new ItemStack(entry.material, 1, entry.metadata) : FFDItems.effectiveStack(local);
    }

    public static void addRecipes(List<IRecipe> recipes) {
        ResourceLocation group = new ResourceLocation("farmers_future_delight", "stone_decor");
        for (Entry entry : ENTRIES) {
            ItemStack material = FFDStoneDecor.materialStack(entry);
            if (material.func_190926_b()) continue;
            if (entry.stairs != null) {
                FFDStoneDecor.addRecipe(recipes, group, ITEMS.get(entry.stairs), 4, material, "#  ", "## ", "###");
            }
            FFDStoneDecor.addRecipe(recipes, group, ITEMS.get(entry.slab), 6, material, "###");
        }
        for (Map.Entry entry : WALLS.entrySet()) {
            FFDStoneDecor.addRecipe(recipes, group, ITEMS.get(entry.getKey()), 6, (ItemStack)entry.getValue(), "###", "###");
        }
    }

    private static void addRecipe(List<IRecipe> recipes, ResourceLocation group, Item output, int count, ItemStack material, String ... rows) {
        if (!FFDItems.isItemRegistered(output)) {
            return;
        }
        Object[] definition = new Object[rows.length + 2];
        System.arraycopy(rows, 0, definition, 0, rows.length);
        definition[rows.length] = Character.valueOf('#');
        definition[rows.length + 1] = material;
        recipes.add((IRecipe)new ShapedOreRecipe(group, new ItemStack(output, count), definition).setRegistryName(output.getRegistryName()));
    }

    public static void registerSmelting() {
        Block[] inputs = new Block[]{Blocks.field_150348_b, Blocks.field_150322_A, Blocks.field_180395_cM, Blocks.field_150371_ca};
        Block[] outputs = new Block[]{SMOOTH_STONE, SMOOTH_SANDSTONE, SMOOTH_RED_SANDSTONE, SMOOTH_QUARTZ};
        for (int index = 0; index < inputs.length; ++index) {
            Item output = ITEMS.get(outputs[index]);
            ItemStack input = new ItemStack(inputs[index], 1, 0);
            if (!FFDItems.isItemRegistered(output) || !FurnaceRecipes.func_77602_a().func_151395_a(input).func_190926_b()) continue;
            GameRegistry.addSmelting((ItemStack)input, (ItemStack)new ItemStack(output), (float)0.1f);
        }
    }

    static {
        FFDStoneDecor.family("polished_granite", Blocks.field_150348_b, 2, 1.5f, 6.0f, true);
        FFDStoneDecor.family("smooth_red_sandstone", SMOOTH_RED_SANDSTONE, 0, 2.0f, 6.0f, true);
        FFDStoneDecor.family("mossy_stone_brick", Blocks.field_150417_aV, 1, 1.5f, 6.0f, true);
        FFDStoneDecor.family("polished_diorite", Blocks.field_150348_b, 4, 1.5f, 6.0f, true);
        FFDStoneDecor.family("mossy_cobblestone", Blocks.field_150341_Y, 0, 2.0f, 6.0f, true);
        FFDStoneDecor.family("end_stone_brick", Blocks.field_185772_cY, 0, 3.0f, 9.0f, true);
        FFDStoneDecor.family("stone", Blocks.field_150348_b, 0, 1.5f, 6.0f, true);
        FFDStoneDecor.family("smooth_sandstone", SMOOTH_SANDSTONE, 0, 2.0f, 6.0f, true);
        FFDStoneDecor.family("smooth_quartz", SMOOTH_QUARTZ, 0, 2.0f, 6.0f, true);
        FFDStoneDecor.family("granite", Blocks.field_150348_b, 1, 1.5f, 6.0f, true);
        FFDStoneDecor.family("andesite", Blocks.field_150348_b, 5, 1.5f, 6.0f, true);
        FFDStoneDecor.family("red_nether_brick", Blocks.field_189879_dh, 0, 2.0f, 6.0f, true);
        FFDStoneDecor.family("polished_andesite", Blocks.field_150348_b, 6, 1.5f, 6.0f, true);
        FFDStoneDecor.family("diorite", Blocks.field_150348_b, 3, 1.5f, 6.0f, true);
        FFDStoneDecor.family("cut_sandstone", Blocks.field_150322_A, 2, 0.8f, 0.8f, false);
        FFDStoneDecor.family("cut_red_sandstone", Blocks.field_180395_cM, 2, 0.8f, 0.8f, false);
        FFDStoneDecor.wall("brick", Blocks.field_150336_V, 0, 2.0f, 6.0f);
        FFDStoneDecor.wall("prismarine", Blocks.field_180397_cI, 0, 1.5f, 6.0f);
        FFDStoneDecor.wall("red_sandstone", Blocks.field_180395_cM, 0, 0.8f, 0.8f);
        FFDStoneDecor.wall("mossy_stone_brick", Blocks.field_150417_aV, 1, 1.5f, 6.0f);
        FFDStoneDecor.wall("granite", Blocks.field_150348_b, 1, 1.5f, 6.0f);
        FFDStoneDecor.wall("stone_brick", Blocks.field_150417_aV, 0, 1.5f, 6.0f);
        FFDStoneDecor.wall("nether_brick", Blocks.field_150385_bj, 0, new ItemStack(Items.field_151130_bT), 2.0f, 6.0f);
        FFDStoneDecor.wall("andesite", Blocks.field_150348_b, 5, 1.5f, 6.0f);
        FFDStoneDecor.wall("red_nether_brick", Blocks.field_189879_dh, 0, 2.0f, 6.0f);
        FFDStoneDecor.wall("sandstone", Blocks.field_150322_A, 0, 0.8f, 0.8f);
        FFDStoneDecor.wall("end_stone_brick", Blocks.field_185772_cY, 0, 3.0f, 9.0f);
        FFDStoneDecor.wall("diorite", Blocks.field_150348_b, 3, 1.5f, 6.0f);
    }

    public static final class Entry {
        public final Block material;
        public final int metadata;
        public final BlockFutureStairs stairs;
        public final BlockFutureSlab.Half slab;
        public final BlockFutureSlab.Double doubleSlab;

        private Entry(Block material, int metadata, BlockFutureStairs stairs, BlockFutureSlab.Half slab, BlockFutureSlab.Double doubleSlab) {
            this.material = material;
            this.metadata = metadata;
            this.stairs = stairs;
            this.slab = slab;
            this.doubleSlab = doubleSlab;
        }
    }
}

