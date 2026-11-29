package com.canoestudio.retrofuturetrailsandtales;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemDoor;
import net.minecraft.item.ItemSlab;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import com.canoestudio.retrofuturecore.common.RFCCreativeTabs;
import com.canoestudio.retrofuturetrailsandtales.item.ItemTrailsDecoratedPot;
import com.canoestudio.retrofuturetrailsandtales.item.ItemTrailsHangingSign;
import com.canoestudio.retrofuturetrailsandtales.item.ItemTrailsFutureBoat;
import com.canoestudio.retrofuturetrailsandtales.item.TrailsBrushItem;
import com.canoestudio.retrofuturetrailsandtales.item
        .ItemTrailsWoodSign;
import com.canoestudio.retrofuturetrailsandtales.item
        .ItemTrailsPiglinHead;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class TrailsItems {
    private static final List<Item> ALL = new ArrayList<>();

    public static final Item TORCHFLOWER_SEEDS = simple("torchflower_seeds");
    public static final Item PITCHER_POD = simple("pitcher_pod");
    public static final Item MUSIC_DISC_RELIC =
            simple(new TrailsMusicDisc("relic", TrailsSounds.MUSIC_DISC_RELIC),
                    "music_disc_relic");
    public static final Item BRUSH = simple(new TrailsBrushItem(), "brush");
    public static final Item[] POTTERY_SHERDS = {
            sherd("angler"), sherd("archer"), sherd("arms_up"),
            sherd("blade"), sherd("brewer"), sherd("burn"),
            sherd("danger"), sherd("explorer"), sherd("friend"),
            sherd("heart"), sherd("heartbreak"), sherd("howl"),
            sherd("miner"), sherd("mourner"), sherd("plenty"),
            sherd("prize"), sherd("sheaf"), sherd("shelter"),
            sherd("skull"), sherd("snort")
    };
    public static final Item SNIFFER_EGG = blockItem(TrailsBlocks.SNIFFER_EGG);
    public static final Item PIGLIN_HEAD =
            piglinHeadItem(TrailsBlocks.PIGLIN_HEAD);
    public static final Item DECORATED_POT =
            decoratedPotItem(TrailsBlocks.DECORATED_POT);
    public static final Item[] FUTURE_BOATS = futureBoats();
    public static final Item OAK_HANGING_SIGN =
            hanging("oak", TrailsBlocks.OAK_HANGING_SIGNS);
    public static final Item SPRUCE_HANGING_SIGN =
            hanging("spruce", TrailsBlocks.SPRUCE_HANGING_SIGNS);
    public static final Item BIRCH_HANGING_SIGN =
            hanging("birch", TrailsBlocks.BIRCH_HANGING_SIGNS);
    public static final Item JUNGLE_HANGING_SIGN =
            hanging("jungle", TrailsBlocks.JUNGLE_HANGING_SIGNS);
    public static final Item ACACIA_HANGING_SIGN =
            hanging("acacia", TrailsBlocks.ACACIA_HANGING_SIGNS);
    public static final Item DARK_OAK_HANGING_SIGN =
            hanging("dark_oak", TrailsBlocks.DARK_OAK_HANGING_SIGNS);
    public static final Item MANGROVE_HANGING_SIGN =
            hanging("mangrove", TrailsBlocks.MANGROVE_HANGING_SIGNS);
    public static final Item CHERRY_HANGING_SIGN =
            hanging("cherry", TrailsBlocks.CHERRY_HANGING_SIGNS);
    public static final Item BAMBOO_HANGING_SIGN =
            hanging("bamboo", TrailsBlocks.BAMBOO_HANGING_SIGNS);
    public static final Item CRIMSON_HANGING_SIGN =
            hanging("crimson", TrailsBlocks.CRIMSON_HANGING_SIGNS);
    public static final Item WARPED_HANGING_SIGN =
            hanging("warped", TrailsBlocks.WARPED_HANGING_SIGNS);
    public static final Item CHERRY_SIGN = woodSign("cherry");
    public static final Item BAMBOO_SIGN = woodSign("bamboo");

    private TrailsItems() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void register(RegistryEvent.Register<Item> event) {
        for (Block block : TrailsBlocks.all()) {
            if (!TrailsBlocks.hasItem(block) || hasItemFor(block)) {
                continue;
            }
            Item item;
            if (block == TrailsBlocks.CHERRY_DOOR) {
                item = new ItemDoor(block);
            } else if (block == TrailsBlocks.BAMBOO_DOOR) {
                item = new ItemDoor(block);
            } else if (block == TrailsBlocks.CHERRY_SLAB) {
                item = new ItemSlab(block, TrailsBlocks.CHERRY_SLAB,
                        TrailsBlocks.CHERRY_DOUBLE_SLAB);
            } else if (block == TrailsBlocks.BAMBOO_SLAB) {
                item = new ItemSlab(block, TrailsBlocks.BAMBOO_SLAB,
                        TrailsBlocks.BAMBOO_DOUBLE_SLAB);
            } else if (block == TrailsBlocks.BAMBOO_MOSAIC_SLAB) {
                item = new ItemSlab(block, TrailsBlocks.BAMBOO_MOSAIC_SLAB,
                        TrailsBlocks.BAMBOO_MOSAIC_DOUBLE_SLAB);
            } else if (block == TrailsBlocks.DECORATED_POT) {
                item = new ItemTrailsDecoratedPot(block);
            } else {
                item = new ItemBlock(block);
            }
            item.setRegistryName(block.getRegistryName());
            item.setTranslationKey(block.getTranslationKey());
            item.setCreativeTab(CreativeTabs.MISC);
            ALL.add(item);
        }
        for (Item item : TrailsArmorTrims.items()) {
            item.setCreativeTab(RFCCreativeTabs.forItem(item));
            if (!event.getRegistry().containsKey(item.getRegistryName())) {
                event.getRegistry().register(item);
            }
        }
        for (Item item : ALL) {
            item.setCreativeTab(RFCCreativeTabs.forItem(item));
            if (!event.getRegistry().containsKey(item.getRegistryName())) {
                event.getRegistry().register(item);
            }
        }
        TrailsRecipes.registerOres();
    }

    public static List<Item> all() {
        return Collections.unmodifiableList(ALL);
    }

    public static Block itemSlabFor(Block slab) {
        if (slab == TrailsBlocks.CHERRY_DOUBLE_SLAB) {
            return TrailsBlocks.CHERRY_SLAB;
        }
        if (slab == TrailsBlocks.BAMBOO_DOUBLE_SLAB) {
            return TrailsBlocks.BAMBOO_SLAB;
        }
        if (slab == TrailsBlocks.BAMBOO_MOSAIC_DOUBLE_SLAB) {
            return TrailsBlocks.BAMBOO_MOSAIC_SLAB;
        }
        return slab;
    }

    public static boolean isPotterySherd(Item item) {
        for (Item sherd : POTTERY_SHERDS) {
            if (sherd == item) {
                return true;
            }
        }
        return false;
    }

    private static Item blockItem(Block block) {
        Item item = block == TrailsBlocks.DECORATED_POT
                ? new ItemTrailsDecoratedPot(block) : new ItemBlock(block);
        item.setRegistryName(block.getRegistryName());
        item.setTranslationKey(block.getTranslationKey());
        item.setCreativeTab(CreativeTabs.MISC);
        ALL.add(item);
        return item;
    }

    private static Item decoratedPotItem(Block block) {
        return blockItem(block);
    }

    private static Item piglinHeadItem(Block block) {
        Item item = new ItemTrailsPiglinHead(block);
        item.setRegistryName(block.getRegistryName());
        item.setTranslationKey(block.getTranslationKey());
        item.setCreativeTab(CreativeTabs.MISC);
        ALL.add(item);
        return item;
    }

    private static Item hanging(String name, Block[] blocks) {
        Item item = new ItemTrailsHangingSign(
                (com.canoestudio.retrofuturetrailsandtales.block
                        .TrailsHangingSignBlock) blocks[0],
                (com.canoestudio.retrofuturetrailsandtales.block
                        .TrailsHangingSignBlock) blocks[1]);
        item.setRegistryName(Tags.MOD_ID, name + "_hanging_sign");
        item.setTranslationKey(Tags.MOD_ID + "." + name + "_hanging_sign");
        item.setCreativeTab(CreativeTabs.MISC);
        ALL.add(item);
        return item;
    }

    private static Item woodSign(String name) {
        Item item = new ItemTrailsWoodSign(
                name.equals("cherry") ? TrailsBlocks.CHERRY_SIGN
                        : TrailsBlocks.BAMBOO_SIGN,
                name.equals("cherry") ? TrailsBlocks.CHERRY_WALL_SIGN
                        : TrailsBlocks.BAMBOO_WALL_SIGN);
        item.setRegistryName(Tags.MOD_ID, name + "_sign");
        item.setTranslationKey(Tags.MOD_ID + "." + name + "_sign");
        item.setCreativeTab(CreativeTabs.MISC);
        ALL.add(item);
        return item;
    }


    private static Item simple(String name) {
        return simple(new Item(), name);
    }

    private static Item simple(Item item, String name) {
        item.setRegistryName(Tags.MOD_ID, name);
        item.setTranslationKey(Tags.MOD_ID + "." + name);
        item.setCreativeTab(CreativeTabs.MISC);
        ALL.add(item);
        return item;
    }

    private static Item sherd(String name) {
        return simple(name + "_pottery_sherd");
    }

    private static Item[] futureBoats() {
        ItemTrailsFutureBoat[] items =
                ItemTrailsFutureBoat.createItems();
        for (Item item : items) {
            item.setCreativeTab(CreativeTabs.MISC);
            ALL.add(item);
        }
        return items;
    }

    private static boolean hasItemFor(Block block) {
        for (Item item : ALL) {
            if (block.getRegistryName().equals(item.getRegistryName())) {
                return true;
            }
        }
        return false;
    }
}
