package com.canoestudio.retrofutureupdateaquatic;

import com.canoestudio.retrofuturecore.common.item.ItemBlockDriedKelp;
import com.canoestudio.retrofuturecore.common.RFCCreativeTabs;
import com.canoestudio.retrofuturecore.common.item.ItemCoralFan;
import com.canoestudio.retrofuturecore.common.item.ItemDriedKelp;
import com.canoestudio.retrofuturecore.common.item.ItemFishBucket;
import com.canoestudio.retrofuturecore.common.item.ItemHeartOfTheSea;
import com.canoestudio.retrofuturecore.common.item.ItemKelp;
import com.canoestudio.retrofuturecore.common.item.ItemSeagrass;
import com.canoestudio.retrofuturecore.common.item.ItemSeaPickle;
import com.canoestudio.retrofuturecore.common.item.ItemTrident;
import com.canoestudio.retrofuturecore.common.item.ItemTurtleEgg;
import com.canoestudio.retrofuturecore.common.item.ItemTurtleHelmet;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import com.canoestudio.retrofuturecore.common.registry.RFCSounds;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemSlab;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import com.canoestudio.retrofuturecore.common.block.BlockCoralBlock;
import com.canoestudio.retrofuturecore.common.block.BlockCoralPlant;
import com.canoestudio.retrofuturecore.common.block.BlockCoralWallFan;
import net.minecraft.block.BlockSlab;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class AquaticItems {
    public static final Item.ToolMaterial TRIDENT_MATERIAL = EnumHelper.addToolMaterial(
            "RFC_TRIDENT", 3, 250, 8.0F, 9.0F, 15);
    public static final ItemArmor.ArmorMaterial TURTLE_SCUTE_ARMOR = EnumHelper.addArmorMaterial(
            "turtle_scute", Tags.MOD_ID + ":turtle_scute", 25,
            new int[] {2, 5, 6, 2}, 9, AquaticSounds.TURTLE_ARMOR_EQUIP, 0.0F);

    public static final Item KELP = new ItemKelp(AquaticBlocks.KELP)
            .setRegistryName(Tags.MOD_ID, "kelp")
            .setTranslationKey(Tags.MOD_ID + ".kelp")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item DRIED_KELP = new ItemDriedKelp()
            .setRegistryName(Tags.MOD_ID, "dried_kelp")
            .setTranslationKey(Tags.MOD_ID + ".dried_kelp")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item DRIED_KELP_BLOCK = new ItemBlockDriedKelp(AquaticBlocks.DRIED_KELP_BLOCK)
            .setRegistryName(AquaticBlocks.DRIED_KELP_BLOCK.getRegistryName())
            .setTranslationKey(Tags.MOD_ID + ".dried_kelp_block")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item SEAGRASS = new ItemSeagrass(AquaticBlocks.SEAGRASS)
            .setRegistryName(Tags.MOD_ID, "seagrass")
            .setTranslationKey(Tags.MOD_ID + ".seagrass")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item SEA_PICKLE = new ItemSeaPickle(AquaticBlocks.SEA_PICKLE)
            .setRegistryName(Tags.MOD_ID, "sea_pickle")
            .setTranslationKey(Tags.MOD_ID + ".sea_pickle")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item[] CORAL_BLOCK_ITEMS = coralBlockItems(AquaticBlocks.CORAL_BLOCKS);
    public static final Item[] DEAD_CORAL_BLOCK_ITEMS =
            coralBlockItems(AquaticBlocks.DEAD_CORAL_BLOCKS);
    public static final Item[] CORAL_ITEMS = coralPlantItems(AquaticBlocks.CORALS);
    public static final Item[] DEAD_CORAL_ITEMS = coralPlantItems(AquaticBlocks.DEAD_CORALS);
    public static final Item[] CORAL_FAN_ITEMS = coralFanItems(
            AquaticBlocks.CORAL_FANS, AquaticBlocks.CORAL_WALL_FANS);
    public static final Item[] DEAD_CORAL_FAN_ITEMS = coralFanItems(
            AquaticBlocks.DEAD_CORAL_FANS, AquaticBlocks.DEAD_CORAL_WALL_FANS);
    public static final Item BLUE_ICE = blockItem(AquaticBlocks.BLUE_ICE);
    public static final Item[] PRISMARINE_STAIR_ITEMS =
            blockItems(AquaticBlocks.PRISMARINE_STAIRS);
    public static final Item[] PRISMARINE_SLAB_ITEMS = slabItems(
            AquaticBlocks.PRISMARINE_SLABS, AquaticBlocks.PRISMARINE_DOUBLE_SLABS);
    public static final Item PRISMARINE_WALL = blockItem(AquaticBlocks.PRISMARINE_WALL);
    public static final Item NAUTILUS_SHELL = simpleItem("nautilus_shell");
    public static final Item HEART_OF_THE_SEA = new ItemHeartOfTheSea()
            .setRegistryName(Tags.MOD_ID, "heart_of_the_sea")
            .setTranslationKey(Tags.MOD_ID + ".heart_of_the_sea")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item TRIDENT = new ItemTrident()
            .setRegistryName(Tags.MOD_ID, "trident")
            .setTranslationKey(Tags.MOD_ID + ".trident")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item CONDUIT = blockItem(AquaticBlocks.CONDUIT);
    public static final Item COD_BUCKET = fishBucket("cod");
    public static final Item SALMON_BUCKET = fishBucket("salmon");
    public static final Item PUFFERFISH_BUCKET = fishBucket("pufferfish");
    public static final Item TROPICAL_FISH_BUCKET = fishBucket("tropical_fish");
    public static final Item[] FISH_BUCKETS = {
            COD_BUCKET, SALMON_BUCKET, PUFFERFISH_BUCKET, TROPICAL_FISH_BUCKET
    };
    public static final Item TURTLE_EGG = new ItemTurtleEgg(AquaticBlocks.TURTLE_EGG)
            .setRegistryName(AquaticBlocks.TURTLE_EGG.getRegistryName())
            .setTranslationKey(Tags.MOD_ID + ".turtle_egg")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    public static final Item TURTLE_SCUTE = simpleItem("turtle_scute");
    public static final Item TURTLE_HELMET = new ItemTurtleHelmet(TURTLE_SCUTE_ARMOR)
            .setRegistryName(Tags.MOD_ID, "turtle_helmet")
            .setTranslationKey(Tags.MOD_ID + ".turtle_helmet")
            .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);

    private AquaticItems() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void register(RegistryEvent.Register<Item> event) {
        List<Item> items = new ArrayList<>();
        if (RFCItems.isKelpEnabled()) {
            add(items, KELP, DRIED_KELP, DRIED_KELP_BLOCK);
        }
        if (RFCItems.isSeagrassEnabled()) {
            items.add(SEAGRASS);
        }
        if (RFCItems.isSeaPickleEnabled()) {
            items.add(SEA_PICKLE);
        }
        if (RFCItems.isCoralEnabled()) {
            add(items, CORAL_BLOCK_ITEMS);
            add(items, DEAD_CORAL_BLOCK_ITEMS);
            add(items, CORAL_ITEMS);
            add(items, DEAD_CORAL_ITEMS);
            add(items, CORAL_FAN_ITEMS);
            add(items, DEAD_CORAL_FAN_ITEMS);
        }
        if (RFCItems.isBlueIceEnabled()) {
            items.add(BLUE_ICE);
        }
        if (RFCItems.isPrismarineDecorEnabled()) {
            add(items, PRISMARINE_STAIR_ITEMS);
            add(items, PRISMARINE_SLAB_ITEMS);
            items.add(PRISMARINE_WALL);
        }
        if (RFCItems.isConduitEnabled()) {
            add(items, NAUTILUS_SHELL, HEART_OF_THE_SEA, CONDUIT);
        }
        if (RFCItems.isFishEnabled()) {
            add(items, FISH_BUCKETS);
        }
        if (RFCItems.isTridentEnabled()) {
            items.add(TRIDENT);
        }
        if (RFCItems.isTurtleEnabled()) {
            add(items, TURTLE_EGG, TURTLE_SCUTE, TURTLE_HELMET);
        }
        for (Item item : items) {
            item.setCreativeTab(RFCCreativeTabs.forItem(item));
            if (!event.getRegistry().containsKey(item.getRegistryName())) {
                event.getRegistry().register(item);
            }
        }
    }

    @SubscribeEvent
    public static void remapLegacyIds(RegistryEvent.MissingMappings<Item> event) {
        for (RegistryEvent.MissingMappings.Mapping<Item> mapping : event.getAllMappings()) {
            if (!"farmers_future_delight".equals(mapping.key.getNamespace())
                    && !"retrofuturecore".equals(mapping.key.getNamespace())) {
                continue;
            }
            Item target = ForgeRegistries.ITEMS.getValue(
                    new ResourceLocation(Tags.MOD_ID, mapping.key.getPath()));
            if (target != null) {
                mapping.remap(target);
            }
        }
    }

    public static boolean isBlockRegistered(Block block) {
        return block != null && block.getRegistryName() != null
                && ForgeRegistries.BLOCKS.getValue(block.getRegistryName()) == block;
    }

    public static Block effectiveBlock(Block block) {
        return isBlockRegistered(block) ? block : null;
    }

    public static Item effectiveItem(Item item) {
        return item != null && item.getRegistryName() != null
                && ForgeRegistries.ITEMS.getValue(item.getRegistryName()) == item ? item : null;
    }

    public static ItemStack effectiveStack(Item item) {
        Item effective = effectiveItem(item);
        return effective == null ? ItemStack.EMPTY : new ItemStack(effective);
    }

    public static ItemStack effectiveStack(Item item, int count) {
        ItemStack stack = effectiveStack(item);
        if (!stack.isEmpty()) {
            stack.setCount(count);
        }
        return stack;
    }

    public static boolean isTridentStack(ItemStack stack) {
        return !stack.isEmpty() && isTridentItem(stack.getItem());
    }

    public static boolean isTridentItem(Item item) {
        if (item == null || item.getRegistryName() == null) {
            return false;
        }
        return item == TRIDENT || "trident".equals(item.getRegistryName().getPath());
    }

    public static boolean isPowderSnowEnabled() {
        return RFCItems.isPowderSnowEnabled();
    }

    public static boolean isKelpEnabled() {
        return RFCItems.isKelpEnabled();
    }

    public static boolean isSeagrassEnabled() {
        return RFCItems.isSeagrassEnabled();
    }

    public static boolean isSeaPickleEnabled() {
        return RFCItems.isSeaPickleEnabled();
    }

    public static boolean isCoralEnabled() {
        return RFCItems.isCoralEnabled();
    }

    public static boolean isTurtleEnabled() {
        return RFCItems.isTurtleEnabled();
    }

    private static Item simpleItem(String name) {
        return new Item().setRegistryName(Tags.MOD_ID, name)
                .setTranslationKey(Tags.MOD_ID + "." + name)
                .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    }

    private static Item fishBucket(String path) {
        return new ItemFishBucket(path).setRegistryName(Tags.MOD_ID, path + "_bucket")
                .setTranslationKey(Tags.MOD_ID + "." + path + "_bucket")
                .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    }

    private static Item[] coralBlockItems(
            BlockCoralBlock[] blocks) {
        Item[] items = new Item[blocks.length];
        for (int i = 0; i < blocks.length; i++) {
            items[i] = blockItem(blocks[i]);
        }
        return items;
    }

    private static Item[] coralPlantItems(
            BlockCoralPlant[] blocks) {
        Item[] items = new Item[blocks.length];
        for (int i = 0; i < blocks.length; i++) {
            items[i] = blockItem(blocks[i]);
        }
        return items;
    }

    private static Item[] coralFanItems(
            BlockCoralPlant[] floorFans,
            BlockCoralWallFan[] wallFans) {
        Item[] items = new Item[floorFans.length];
        for (int i = 0; i < floorFans.length; i++) {
            items[i] = new ItemCoralFan(floorFans[i], wallFans[i])
                    .setRegistryName(floorFans[i].getRegistryName())
                    .setTranslationKey(Tags.MOD_ID + "."
                            + floorFans[i].getRegistryName().getPath())
                    .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
        }
        return items;
    }

    private static Item[] blockItems(Block[] blocks) {
        Item[] items = new Item[blocks.length];
        for (int i = 0; i < blocks.length; i++) {
            items[i] = blockItem(blocks[i]);
        }
        return items;
    }

    private static Item blockItem(Block block) {
        return new ItemBlock(block).setRegistryName(block.getRegistryName())
                .setTranslationKey(Tags.MOD_ID + "." + block.getRegistryName().getPath())
                .setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
    }

    private static Item[] slabItems(BlockSlab[] slabs,
                                    BlockSlab[] doubleSlabs) {
        Item[] items = new Item[slabs.length];
        for (int i = 0; i < slabs.length; i++) {
            ItemSlab item = new ItemSlab(slabs[i], slabs[i], doubleSlabs[i]);
            item.setRegistryName(slabs[i].getRegistryName());
            item.setTranslationKey(Tags.MOD_ID + "." + slabs[i].getRegistryName().getPath());
            item.setCreativeTab(net.minecraft.creativetab.CreativeTabs.MISC);
            items[i] = item;
        }
        return items;
    }

    private static void add(List<Item> items, Item... values) {
        for (Item item : values) {
            items.add(item);
        }
    }

}
