/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockBush
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.inventory.GuiContainerCreative
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemArmor
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemBucket
 *  net.minecraft.item.ItemFood
 *  net.minecraft.item.ItemMonsterPlacer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.ItemSword
 *  net.minecraft.item.ItemTool
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.client.event.GuiOpenEvent
 *  net.minecraftforge.fluids.UniversalBucket
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.client;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraftforge.fluids.UniversalBucket;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import xy177.farmersfuturedelight.client.GuiModernCreativeInventory;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.FFDDeferredCreativeTab;
import xy177.farmersfuturedelight.common.raid.FFDRaidCaptains;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureBanners;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class FFDCreativeInventory {
    private static final CreativeTabs[] ORIGINALS = new CreativeTabs[]{CreativeTabs.field_78030_b, CreativeTabs.field_78031_c, CreativeTabs.field_78028_d, CreativeTabs.field_78029_e, CreativeTabs.field_78026_f, CreativeTabs.field_78040_i, CreativeTabs.field_78037_j, CreativeTabs.field_78039_h, CreativeTabs.field_78038_k};
    private static final String[] CATEGORIES = new String[]{"building_blocks", "colored_blocks", "natural_blocks", "functional_blocks", "redstone_blocks", "tools_and_utilities", "combat", "food_and_drinks", "ingredients", "spawn_eggs"};
    private static final CreativeTabs[] MODERN_TABS = new CreativeTabs[]{CreativeTabs.field_78030_b, CreativeTabs.field_78031_c, CreativeTabs.field_78029_e, CreativeTabs.field_78026_f, CreativeTabs.field_78028_d, CreativeTabs.field_78040_i, CreativeTabs.field_78037_j, CreativeTabs.field_78039_h, CreativeTabs.field_78038_k};
    private static final String[] WOODS = new String[]{"oak", "spruce", "birch", "jungle", "acacia", "dark_oak"};
    private static final String[] COLORS = new String[]{"white", "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray", "light_gray", "cyan", "purple", "blue", "brown", "green", "red", "black"};
    private static final Map<String, List<String>> ORDER = FFDCreativeInventory.loadOrder("creative_inventory_order.json");
    private static final Map<String, List<String>> CLASSIC_ORDER = FFDCreativeInventory.loadOrder("classic_creative_inventory_order.json");
    private static final String[] CLASSIC_NAMES = new String[]{"building_blocks", "decorations", "redstone", "transportation", "misc", "tools", "combat", "food", "brewing"};
    private static FFDDeferredCreativeTab spawnEggs;
    private static boolean gathering;
    private static List<CreativeTabs> extraTabsSnapshot;
    private static List<CreativeTabs> firstPageSnapshot;
    private static Map<CreativeTabs, Integer> extraTabIndices;
    private static Map<CreativeTabs, Integer> tabPages;
    private static CreativeTabs[] creativeTabsSnapshot;
    private static FFDConfig.CreativeInventoryMode snapshotMode;
    private static boolean ffdHasItemsSnapshot;
    private static boolean spawnEggsHasItemsSnapshot;
    private static boolean tabSnapshotReady;
    private static long tabSnapshotGeneration;

    private FFDCreativeInventory() {
    }

    public static boolean modern() {
        return FFDConfig.creativeInventoryMode == FFDConfig.CreativeInventoryMode.MODERN;
    }

    public static void install() {
        if (FFDCreativeInventory.modern() && spawnEggs == null) {
            spawnEggs = new FFDDeferredCreativeTab("farmers_future_delight.spawn_eggs"){

                public ItemStack func_78016_d() {
                    ItemStack egg = new ItemStack(Items.field_151063_bx);
                    ItemMonsterPlacer.func_185078_a((ItemStack)egg, (ResourceLocation)new ResourceLocation("minecraft", "creeper"));
                    return egg;
                }

                public void func_78018_a(NonNullList<ItemStack> items) {
                    FFDCreativeInventory.afterDisplay(this, items);
                }
            };
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void open(GuiOpenEvent event) {
        if (event.getGui() != null && event.getGui().getClass() == GuiContainerCreative.class) {
            FFDCreativeInventory.install();
            FFDCreativeInventory.refreshTabSnapshot();
            event.setGui((GuiScreen)new GuiModernCreativeInventory((EntityPlayer)Minecraft.func_71410_x().field_71439_g));
        }
    }

    public static void afterDisplay(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (gathering || FFDConfig.creativeInventoryMode == FFDConfig.CreativeInventoryMode.MOD_TAB) {
            return;
        }
        if (tab == FFDCreativeTab.INSTANCE) {
            items.removeIf(stack -> FFDCreativeInventory.managed(stack) && (FFDCreativeInventory.modern() ? !FFDCreativeInventory.categories(stack).isEmpty() : FFDCreativeInventory.classicTab(stack) != FFDCreativeTab.INSTANCE));
            return;
        }
        if (FFDCreativeInventory.modern()) {
            int category = FFDCreativeInventory.modernIndex(tab);
            if (category < 0) {
                return;
            }
            List<Entry> source = FFDCreativeInventory.collect(true);
            ArrayList<ItemStack> selected = new ArrayList<ItemStack>();
            for (Entry entry : source) {
                String namespace = entry.stack.func_77973_b().getRegistryName().func_110624_b();
                List<String> groups = FFDCreativeInventory.categories(entry.stack);
                if ("minecraft".equals(namespace) || "farmers_future_delight".equals(namespace)) {
                    if (!groups.contains(CATEGORIES[category]) && (!groups.isEmpty() || "farmers_future_delight".equals(namespace) || FFDCreativeInventory.modernDestination(entry.tab) != tab)) continue;
                    FFDCreativeInventory.addUnique(selected, entry.stack);
                    continue;
                }
                if (FFDCreativeInventory.displayTab(entry.tab, entry.stack) != tab) continue;
                FFDCreativeInventory.addUnique(selected, entry.stack);
            }
            selected.sort(Comparator.comparingInt(stack -> FFDCreativeInventory.rank(stack, CATEGORIES[category])));
            items.clear();
            items.addAll(selected);
        } else if (Arrays.asList(ORIGINALS).contains(tab)) {
            ArrayList<ItemStack> additions = new ArrayList<ItemStack>();
            for (Entry entry : FFDCreativeInventory.collect(false)) {
                if (!FFDCreativeInventory.managed(entry.stack) || FFDCreativeInventory.classicTab(entry.stack) != tab) continue;
                additions.add(entry.stack);
            }
            FFDCreativeInventory.insertClassic(tab, items, additions);
        }
    }

    private static boolean calculateHasItems(CreativeTabs tab) {
        if (tab == null) {
            return false;
        }
        NonNullList items = NonNullList.func_191196_a();
        tab.func_78018_a(items);
        for (ItemStack stack : items) {
            if (stack.func_190926_b()) continue;
            return true;
        }
        return false;
    }

    public static void refreshTabSnapshot() {
        FFDCreativeInventory.install();
        ffdHasItemsSnapshot = FFDCreativeInventory.calculateHasItems(FFDCreativeTab.INSTANCE);
        spawnEggsHasItemsSnapshot = FFDCreativeInventory.modern() && spawnEggs != null && FFDCreativeInventory.calculateHasItems(spawnEggs);
        CreativeTabs[] previousTabs = CreativeTabs.field_78032_a;
        FFDCreativeTab.INSTANCE.setRegistered(ffdHasItemsSnapshot);
        if (spawnEggs != null) {
            spawnEggs.setRegistered(spawnEggsHasItemsSnapshot);
        }
        if (previousTabs != CreativeTabs.field_78032_a) {
            GuiModernCreativeInventory.restoreSelection(previousTabs);
        }
        ArrayList<CreativeTabs> firstPage = new ArrayList<CreativeTabs>();
        if (FFDCreativeInventory.modern()) {
            Collections.addAll(firstPage, MODERN_TABS);
            if (spawnEggsHasItemsSnapshot) {
                firstPage.add(spawnEggs);
            }
            Collections.addAll(firstPage, CreativeTabs.field_192395_m, CreativeTabs.field_78027_g, CreativeTabs.field_78036_m);
        } else {
            for (CreativeTabs tab : CreativeTabs.field_78032_a) {
                if (tab == null || tab.func_78021_a() >= 12) continue;
                firstPage.add(tab);
            }
        }
        ArrayList<CreativeTabs> result = new ArrayList<CreativeTabs>();
        for (CreativeTabs tab : CreativeTabs.field_78032_a) {
            if (tab == null || tab == spawnEggs || firstPage.contains(tab)) continue;
            result.add(tab);
        }
        IdentityHashMap<CreativeTabs, Integer> indices = new IdentityHashMap<CreativeTabs, Integer>();
        IdentityHashMap<CreativeTabs, Integer> pages = new IdentityHashMap<CreativeTabs, Integer>();
        for (CreativeTabs tab : firstPage) {
            pages.put(tab, 0);
        }
        for (int index = 0; index < result.size(); ++index) {
            CreativeTabs tab;
            tab = (CreativeTabs)result.get(index);
            indices.put(tab, index);
            pages.put(tab, 1 + index / 10);
        }
        firstPageSnapshot = Collections.unmodifiableList(firstPage);
        extraTabsSnapshot = Collections.unmodifiableList(result);
        extraTabIndices = indices;
        tabPages = pages;
        creativeTabsSnapshot = (CreativeTabs[])CreativeTabs.field_78032_a.clone();
        snapshotMode = FFDConfig.creativeInventoryMode;
        tabSnapshotReady = true;
        ++tabSnapshotGeneration;
    }

    private static void ensureTabSnapshot() {
        if (!tabSnapshotReady || snapshotMode != FFDConfig.creativeInventoryMode || creativeTabsSnapshot == null || creativeTabsSnapshot.length != CreativeTabs.field_78032_a.length) {
            FFDCreativeInventory.refreshTabSnapshot();
            return;
        }
        for (int index = 0; index < creativeTabsSnapshot.length; ++index) {
            if (creativeTabsSnapshot[index] == CreativeTabs.field_78032_a[index]) continue;
            FFDCreativeInventory.refreshTabSnapshot();
            return;
        }
    }

    private static boolean managed(ItemStack stack) {
        ResourceLocation id = stack.func_77973_b().getRegistryName();
        return id != null && "farmers_future_delight".equals(id.func_110624_b()) || stack.func_77973_b() == Items.field_151134_bR;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static List<Entry> collect(boolean vanilla) {
        ArrayList<Entry> result = new ArrayList<Entry>();
        gathering = true;
        try {
            if (vanilla) {
                for (CreativeTabs tab : ORIGINALS) {
                    FFDCreativeInventory.collect(tab, result);
                }
            }
            FFDCreativeInventory.collect(FFDCreativeTab.INSTANCE, result);
        }
        finally {
            gathering = false;
        }
        return result;
    }

    private static void collect(CreativeTabs tab, List<Entry> result) {
        NonNullList stacks = NonNullList.func_191196_a();
        tab.func_78018_a(stacks);
        for (ItemStack stack : stacks) {
            if (stack.func_190926_b() || stack.func_77973_b().getRegistryName() == null) continue;
            result.add(new Entry(stack, tab));
        }
    }

    private static void addUnique(List<ItemStack> items, ItemStack stack) {
        for (ItemStack existing : items) {
            if (!ItemStack.func_77989_b((ItemStack)existing, (ItemStack)stack)) continue;
            return;
        }
        items.add(stack);
    }

    public static void addOminousBanner(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (tab == CreativeTabs.field_78031_c || tab == CreativeTabs.field_78027_g) {
            FFDCreativeInventory.addUnique(items, FFDRaidCaptains.createBanner());
        }
    }

    private static void insertClassic(CreativeTabs tab, NonNullList<ItemStack> items, List<ItemStack> additions) {
        List<String> order = CLASSIC_ORDER.getOrDefault(CLASSIC_NAMES[Arrays.asList(ORIGINALS).indexOf(tab)], Collections.emptyList());
        additions.sort(Comparator.comparingInt(stack -> FFDCreativeInventory.classicRank(stack, order)));
        for (ItemStack addition : additions) {
            int index;
            boolean exists = false;
            for (ItemStack existing : items) {
                if (!ItemStack.func_77989_b((ItemStack)existing, (ItemStack)addition)) continue;
                exists = true;
            }
            if (exists) continue;
            int wanted = FFDCreativeInventory.classicRank(addition, order);
            if (wanted == Integer.MAX_VALUE) {
                items.add((Object)addition);
                continue;
            }
            int insertion = -1;
            for (index = 0; index < items.size(); ++index) {
                if (FFDCreativeInventory.classicRank((ItemStack)items.get(index), order) > wanted) continue;
                insertion = index + 1;
            }
            if (insertion < 0) {
                for (index = 0; index < items.size(); ++index) {
                    if (FFDCreativeInventory.classicRank((ItemStack)items.get(index), order) >= Integer.MAX_VALUE) continue;
                    insertion = index;
                    break;
                }
            }
            if (insertion < 0) {
                insertion = items.size();
            }
            items.add(insertion, (Object)addition);
        }
    }

    private static int classicRank(ItemStack stack, List<String> order) {
        int result;
        String id = FFDCreativeInventory.modernId(stack);
        if (id.equals("iron_chain")) {
            id = "chain";
        }
        if ((result = order.indexOf(id)) < 0 && id.contains("deepslate") && id.endsWith("_ore")) {
            result = order.indexOf("deepslate_iron_ore");
        }
        if (result < 0 && id.startsWith("raw_")) {
            result = order.indexOf(id.endsWith("_block") ? "raw_iron_block" : "raw_iron");
        }
        return result < 0 ? Integer.MAX_VALUE : result;
    }

    public static CreativeTabs classicTab(ItemStack stack) {
        String id = FFDCreativeInventory.modernId(stack);
        Item item = stack.func_77973_b();
        if (item == Items.field_151134_bR) {
            return CreativeTabs.field_78037_j;
        }
        String classicId = id.equals("iron_chain") ? "chain" : id;
        for (int index = 0; index < ORIGINALS.length; ++index) {
            if (!CLASSIC_ORDER.get(CLASSIC_NAMES[index]).contains(classicId)) continue;
            return ORIGINALS[index];
        }
        if (item == Items.field_151134_bR || item instanceof ItemArmor || item instanceof ItemSword || id.equals("trident") || id.equals("crossbow") || id.endsWith("_horse_armor")) {
            return CreativeTabs.field_78037_j;
        }
        if (item instanceof ItemFood || FFDCreativeInventory.categories(stack).contains("food_and_drinks")) {
            return CreativeTabs.field_78039_h;
        }
        if (item instanceof ItemMonsterPlacer || id.endsWith("_spawn_egg")) {
            return CreativeTabs.field_78026_f;
        }
        if (id.endsWith("_boat") || id.endsWith("_raft")) {
            return CreativeTabs.field_78029_e;
        }
        if (id.endsWith("_door") || id.endsWith("_trapdoor") || id.endsWith("_button") || id.endsWith("_pressure_plate") || id.endsWith("_fence_gate") || id.equals("target") || id.equals("lightning_rod") || id.equals("lectern")) {
            return CreativeTabs.field_78028_d;
        }
        if (item instanceof ItemTool || id.endsWith("_hoe") || id.equals("spyglass") || id.equals("goat_horn") || id.equals("brush") || id.equals("warped_fungus_on_a_stick") || id.endsWith("_bucket") || id.endsWith("_sign") || id.endsWith("_music_disc") || id.startsWith("music_disc_")) {
            return CreativeTabs.field_78040_i;
        }
        if (item instanceof ItemBlock) {
            Block block = ((ItemBlock)item).func_179223_d();
            Material material = block.func_176223_P().func_185904_a();
            if (block instanceof BlockBush || material == Material.field_151585_k || material == Material.field_151582_l || material == Material.field_151584_j || material == Material.field_151589_v || id.contains("coral") || id.endsWith("_mushroom") || id.endsWith("roots") || id.equals("kelp") || FFDCreativeInventory.categories(stack).contains("functional_blocks") && !id.equals("tinted_glass")) {
                return CreativeTabs.field_78031_c;
            }
            if (id.equals("light") || id.equals("jigsaw") || id.startsWith("infested_")) {
                return FFDCreativeTab.INSTANCE;
            }
            return CreativeTabs.field_78030_b;
        }
        if (FFDCreativeInventory.categories(stack).contains("ingredients")) {
            return CreativeTabs.field_78026_f;
        }
        if (FFDCreativeInventory.categories(stack).contains("natural_blocks")) {
            return CreativeTabs.field_78031_c;
        }
        if (FFDCreativeInventory.categories(stack).contains("building_blocks")) {
            return CreativeTabs.field_78030_b;
        }
        return FFDCreativeTab.INSTANCE;
    }

    public static List<String> categories(ItemStack stack) {
        String shared = FFDCreativeInventory.sharedCategory(stack);
        if (shared != null) {
            return Collections.singletonList(shared);
        }
        String id = FFDCreativeInventory.modernId(stack);
        ArrayList<String> result = new ArrayList<String>();
        for (Map.Entry<String, List<String>> entry : ORDER.entrySet()) {
            if (!entry.getValue().contains(id)) continue;
            result.add(entry.getKey());
        }
        if (result.isEmpty() && stack.func_77973_b().getRegistryName() != null && "farmers_future_delight".equals(stack.func_77973_b().getRegistryName().func_110624_b())) {
            if (id.contains("deepslate") && id.endsWith("_ore") || id.startsWith("raw_") && id.endsWith("_block")) {
                result.add("natural_blocks");
            } else if (id.startsWith("raw_")) {
                result.add("ingredients");
            } else if (id.endsWith("_banner_pattern")) {
                result.add("ingredients");
            } else if (id.equals("goat_horn") || id.equals("brush")) {
                result.add("tools_and_utilities");
            } else if (id.endsWith("_spawn_egg")) {
                result.add("spawn_eggs");
            }
        }
        return result;
    }

    private static String sharedCategory(ItemStack stack) {
        Item item = stack.func_77973_b();
        if (item instanceof ItemMonsterPlacer) {
            return "spawn_eggs";
        }
        if (item instanceof ItemBucket || item instanceof UniversalBucket) {
            return "tools_and_utilities";
        }
        return null;
    }

    private static int rank(ItemStack stack, String category) {
        String id = FFDCreativeInventory.modernId(stack);
        List order = ORDER.getOrDefault(category, Collections.emptyList());
        int result = order.indexOf(id);
        if (result >= 0) {
            return result * 2;
        }
        if (id.contains("deepslate") && id.endsWith("_ore")) {
            result = order.indexOf("deepslate_iron_ore");
        } else if (id.startsWith("raw_")) {
            result = order.indexOf(id.endsWith("_block") ? "raw_iron_block" : "raw_iron");
        }
        return result < 0 ? Integer.MAX_VALUE : result * 2 + 1;
    }

    public static String modernId(ItemStack stack) {
        ResourceLocation resource = stack.func_77973_b().getRegistryName();
        if (resource == null) {
            return "";
        }
        String id = resource.func_110623_a();
        if (!"minecraft".equals(resource.func_110624_b())) {
            if (id.equals("glowing_item_frame")) {
                return "glow_item_frame";
            }
            if (id.endsWith("_raw_ore")) {
                return "raw_" + id.substring(0, id.length() - 8);
            }
            if (id.endsWith("_raw_ore_block")) {
                return "raw_" + id.substring(0, id.length() - 14) + "_block";
            }
            return id;
        }
        int meta = stack.func_77960_j();
        switch (id) {
            case "stone": {
                return FFDCreativeInventory.variant(meta, "stone", "granite", "polished_granite", "diorite", "polished_diorite", "andesite", "polished_andesite");
            }
            case "dirt": {
                return FFDCreativeInventory.variant(meta, "dirt", "coarse_dirt", "podzol");
            }
            case "planks": 
            case "sapling": {
                return WOODS[Math.floorMod(meta, 6)] + "_" + (id.equals("planks") ? "planks" : "sapling");
            }
            case "log": 
            case "leaves": {
                return WOODS[meta & 3] + "_" + id;
            }
            case "log2": 
            case "leaves2": {
                return WOODS[4 + (meta & 1)] + "_" + (id.equals("log2") ? "log" : "leaves");
            }
            case "wooden_slab": {
                return WOODS[Math.floorMod(meta, 6)] + "_slab";
            }
            case "sand": {
                return meta == 1 ? "red_sand" : "sand";
            }
            case "sponge": {
                return meta == 1 ? "wet_sponge" : "sponge";
            }
            case "sandstone": {
                return FFDCreativeInventory.variant(meta, "sandstone", "chiseled_sandstone", "cut_sandstone");
            }
            case "red_sandstone": {
                return FFDCreativeInventory.variant(meta, "red_sandstone", "chiseled_red_sandstone", "cut_red_sandstone");
            }
            case "stonebrick": {
                return FFDCreativeInventory.variant(meta, "stone_bricks", "mossy_stone_bricks", "cracked_stone_bricks", "chiseled_stone_bricks");
            }
            case "monster_egg": {
                return "infested_" + FFDCreativeInventory.variant(meta, "stone", "cobblestone", "stone_bricks", "mossy_stone_bricks", "cracked_stone_bricks", "chiseled_stone_bricks");
            }
            case "stone_slab": {
                return FFDCreativeInventory.variant(meta & 7, "smooth_stone_slab", "sandstone_slab", "petrified_oak_slab", "cobblestone_slab", "brick_slab", "stone_brick_slab", "nether_brick_slab", "quartz_slab");
            }
            case "stone_slab2": {
                return "red_sandstone_slab";
            }
            case "quartz_block": {
                return FFDCreativeInventory.variant(meta, "quartz_block", "chiseled_quartz_block", "quartz_pillar");
            }
            case "prismarine": {
                return FFDCreativeInventory.variant(meta, "prismarine", "prismarine_bricks", "dark_prismarine");
            }
            case "cobblestone_wall": {
                return meta == 1 ? "mossy_cobblestone_wall" : "cobblestone_wall";
            }
            case "wool": 
            case "stained_glass": 
            case "stained_glass_pane": 
            case "carpet": 
            case "concrete": 
            case "concrete_powder": 
            case "bed": {
                return COLORS[meta & 0xF] + "_" + id;
            }
            case "stained_hardened_clay": {
                return COLORS[meta & 0xF] + "_terracotta";
            }
            case "banner": {
                return FFDStructureBanners.isOminous(stack) ? "ominous_banner" : COLORS[15 - (meta & 0xF)] + "_banner";
            }
            case "dye": {
                return FFDCreativeInventory.variant(meta, "ink_sac", "red_dye", "green_dye", "cocoa_beans", "lapis_lazuli", "purple_dye", "cyan_dye", "light_gray_dye", "gray_dye", "pink_dye", "lime_dye", "yellow_dye", "light_blue_dye", "magenta_dye", "orange_dye", "bone_meal");
            }
            case "red_flower": {
                return FFDCreativeInventory.variant(meta, "poppy", "blue_orchid", "allium", "azure_bluet", "red_tulip", "orange_tulip", "white_tulip", "pink_tulip", "oxeye_daisy");
            }
            case "double_plant": {
                return FFDCreativeInventory.variant(meta, "sunflower", "lilac", "tall_grass", "large_fern", "rose_bush", "peony");
            }
            case "tallgrass": {
                return FFDCreativeInventory.variant(meta, "dead_bush", "short_grass", "fern");
            }
            case "fish": {
                return FFDCreativeInventory.variant(meta, "cod", "salmon", "tropical_fish", "pufferfish");
            }
            case "cooked_fish": {
                return meta == 1 ? "cooked_salmon" : "cooked_cod";
            }
            case "coal": {
                return meta == 1 ? "charcoal" : "coal";
            }
            case "golden_apple": {
                return meta == 1 ? "enchanted_golden_apple" : "golden_apple";
            }
            case "skull": {
                return FFDCreativeInventory.variant(meta, "skeleton_skull", "wither_skeleton_skull", "zombie_head", "player_head", "creeper_head", "dragon_head");
            }
            case "spawn_egg": {
                ResourceLocation entity = ItemMonsterPlacer.func_190908_h((ItemStack)stack);
                return entity == null ? "spawn_egg" : entity.func_110623_a().replace("evocation_illager", "evoker").replace("vindication_illager", "vindicator").replace("zombie_pigman", "zombified_piglin") + "_spawn_egg";
            }
            case "wooden_door": {
                return "oak_door";
            }
            case "trapdoor": {
                return "oak_trapdoor";
            }
            case "wooden_button": {
                return "oak_button";
            }
            case "wooden_pressure_plate": {
                return "oak_pressure_plate";
            }
            case "fence": {
                return "oak_fence";
            }
            case "fence_gate": {
                return "oak_fence_gate";
            }
            case "boat": {
                return "oak_boat";
            }
            case "sign": {
                return "oak_sign";
            }
            case "brick_block": {
                return "bricks";
            }
            case "nether_brick": {
                return "nether_bricks";
            }
            case "red_nether_brick": {
                return "red_nether_bricks";
            }
            case "netherbrick": {
                return "nether_brick";
            }
            case "end_bricks": {
                return "end_stone_bricks";
            }
            case "hardened_clay": {
                return "terracotta";
            }
            case "yellow_flower": {
                return "dandelion";
            }
            case "deadbush": {
                return "dead_bush";
            }
            case "waterlily": {
                return "lily_pad";
            }
            case "reeds": {
                return "sugar_cane";
            }
            case "grass": {
                return "grass_block";
            }
            case "grass_path": {
                return "dirt_path";
            }
            case "snow_layer": {
                return "snow";
            }
            case "snow": {
                return "snow_block";
            }
            case "web": {
                return "cobweb";
            }
            case "slime": {
                return "slime_block";
            }
            case "magma": {
                return "magma_block";
            }
            case "lit_pumpkin": {
                return "jack_o_lantern";
            }
            case "pumpkin": {
                return "carved_pumpkin";
            }
            case "golden_rail": {
                return "powered_rail";
            }
            case "quartz_ore": {
                return "nether_quartz_ore";
            }
            case "noteblock": {
                return "note_block";
            }
            case "silver_shulker_box": {
                return "light_gray_shulker_box";
            }
            case "silver_glazed_terracotta": {
                return "light_gray_glazed_terracotta";
            }
            case "stone_stairs": {
                return "cobblestone_stairs";
            }
            case "stone_brick_stairs": {
                return "stone_brick_stairs";
            }
            case "melon_block": {
                return "melon";
            }
            case "melon": {
                return "melon_slice";
            }
            case "speckled_melon": {
                return "glistering_melon_slice";
            }
            case "fireworks": {
                return "firework_rocket";
            }
            case "firework_charge": {
                return "firework_star";
            }
            case "potion": {
                return "potion";
            }
            case "chorus_fruit_popped": {
                return "popped_chorus_fruit";
            }
            case "slime_ball": {
                return "slime_ball";
            }
            case "record_13": 
            case "record_cat": 
            case "record_blocks": 
            case "record_chirp": 
            case "record_far": 
            case "record_mall": 
            case "record_mellohi": 
            case "record_stal": 
            case "record_strad": 
            case "record_ward": 
            case "record_11": 
            case "record_wait": {
                return "music_disc_" + id.substring(7);
            }
        }
        return id;
    }

    private static String variant(int meta, String ... values) {
        return values[Math.floorMod(meta, values.length)];
    }

    public static int modernIndex(CreativeTabs tab) {
        if (tab == spawnEggs && tab != null) {
            return 9;
        }
        for (int index = 0; index < MODERN_TABS.length; ++index) {
            if (MODERN_TABS[index] != tab) continue;
            return index;
        }
        return -1;
    }

    private static CreativeTabs modernDestination(CreativeTabs original) {
        if (original == CreativeTabs.field_78031_c) {
            return CreativeTabs.field_78026_f;
        }
        if (original == CreativeTabs.field_78029_e) {
            return CreativeTabs.field_78040_i;
        }
        if (original == CreativeTabs.field_78026_f) {
            return CreativeTabs.field_78038_k;
        }
        if (original == CreativeTabs.field_78038_k) {
            return CreativeTabs.field_78039_h;
        }
        return original;
    }

    public static CreativeTabs displayTab(CreativeTabs original, ItemStack stack) {
        List<String> groups;
        if (FFDConfig.creativeInventoryMode == FFDConfig.CreativeInventoryMode.MOD_TAB) {
            return original;
        }
        ResourceLocation id = stack.func_77973_b().getRegistryName();
        if (id == null) {
            return original;
        }
        if (!FFDCreativeInventory.modern()) {
            return "farmers_future_delight".equals(id.func_110624_b()) ? FFDCreativeInventory.classicTab(stack) : original;
        }
        String shared = FFDCreativeInventory.sharedCategory(stack);
        if (shared != null && Arrays.asList(ORIGINALS).contains(original)) {
            return "spawn_eggs".equals(shared) ? spawnEggs : CreativeTabs.field_78040_i;
        }
        if (("minecraft".equals(id.func_110624_b()) || "farmers_future_delight".equals(id.func_110624_b())) && !(groups = FFDCreativeInventory.categories(stack)).isEmpty()) {
            int index = Arrays.asList(CATEGORIES).indexOf(groups.get(0));
            return index == 9 ? spawnEggs : MODERN_TABS[index];
        }
        return FFDCreativeInventory.modernDestination(original);
    }

    public static String tabLabel(String original, CreativeTabs tab) {
        int index = FFDCreativeInventory.modern() ? FFDCreativeInventory.modernIndex(tab) : -1;
        return index < 0 ? original : "itemGroup.farmers_future_delight." + CATEGORIES[index];
    }

    public static ItemStack tabIcon(ItemStack original, CreativeTabs tab) {
        if (!FFDCreativeInventory.modern()) {
            return original;
        }
        switch (FFDCreativeInventory.modernIndex(tab)) {
            case 0: {
                return new ItemStack(Blocks.field_150336_V);
            }
            case 1: {
                return new ItemStack(Blocks.field_150325_L, 1, 9);
            }
            case 2: {
                return new ItemStack((Block)Blocks.field_150349_c);
            }
            case 3: {
                return new ItemStack(Items.field_151155_ap);
            }
            case 4: {
                return new ItemStack(Items.field_151137_ax);
            }
            case 5: {
                return new ItemStack(Items.field_151046_w);
            }
            case 6: {
                Item sword = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("farmers_future_delight", "netherite_sword"));
                return new ItemStack(sword == null || sword == Items.field_190931_a ? Items.field_151048_u : sword);
            }
            case 7: {
                return new ItemStack(Items.field_151153_ao);
            }
            case 8: {
                return new ItemStack(Items.field_151042_j);
            }
        }
        return original;
    }

    public static List<CreativeTabs> extraTabs() {
        FFDCreativeInventory.ensureTabSnapshot();
        return extraTabsSnapshot;
    }

    public static int tabPage(int original, CreativeTabs tab) {
        return FFDCreativeInventory.pageOf(tab);
    }

    public static int pageOf(CreativeTabs tab) {
        FFDCreativeInventory.ensureTabSnapshot();
        Integer page = tabPages.get(tab);
        return page == null ? -1 : page;
    }

    public static int extraIndex(CreativeTabs tab) {
        FFDCreativeInventory.ensureTabSnapshot();
        Integer index = extraTabIndices.get(tab);
        return index == null ? -1 : index;
    }

    public static int maxPage() {
        FFDCreativeInventory.ensureTabSnapshot();
        return (extraTabsSnapshot.size() + 9) / 10;
    }

    public static long tabSnapshotGeneration() {
        FFDCreativeInventory.ensureTabSnapshot();
        return tabSnapshotGeneration;
    }

    public static CreativeTabs firstTab(int page) {
        FFDCreativeInventory.ensureTabSnapshot();
        int index = (page - 1) * 10;
        return page > 0 && index < extraTabsSnapshot.size() ? extraTabsSnapshot.get(index) : CreativeTabs.field_78030_b;
    }

    public static Object[] pageTabs(Object[] original, int from, int to) {
        FFDCreativeInventory.ensureTabSnapshot();
        int page = Math.max(0, from / 10);
        if (page == 0) {
            return firstPageSnapshot.toArray(new CreativeTabs[0]);
        }
        int start = Math.min(extraTabsSnapshot.size(), (page - 1) * 10);
        return extraTabsSnapshot.subList(start, Math.min(extraTabsSnapshot.size(), start + 10)).toArray(new CreativeTabs[0]);
    }

    private static Map<String, List<String>> loadOrder(String file) {
        LinkedHashMap<String, List<String>> result = new LinkedHashMap<String, List<String>>();
        try (InputStreamReader reader = new InputStreamReader(FFDCreativeInventory.class.getResourceAsStream("/assets/farmers_future_delight/" + file), StandardCharsets.UTF_8);){
            JsonObject data = new JsonParser().parse((Reader)reader).getAsJsonObject();
            for (Map.Entry entry : data.entrySet()) {
                ArrayList<String> items = new ArrayList<String>();
                for (JsonElement item : ((JsonElement)entry.getValue()).getAsJsonArray()) {
                    items.add(item.getAsString());
                }
                result.put((String)entry.getKey(), (List<String>)items);
            }
        }
        catch (Exception exception) {
            throw new IllegalStateException("Unable to load creative inventory ordering", exception);
        }
        return result;
    }

    static {
        extraTabsSnapshot = Collections.emptyList();
        firstPageSnapshot = Collections.emptyList();
        extraTabIndices = Collections.emptyMap();
        tabPages = Collections.emptyMap();
    }

    private static final class Entry {
        private final ItemStack stack;
        private final CreativeTabs tab;

        private Entry(ItemStack stack, CreativeTabs tab) {
            this.stack = stack;
            this.tab = tab;
        }
    }
}

