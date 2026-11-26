package com.canoestudio.retrofutureupdateaquatic;

import com.canoestudio.retrofutureupdateaquatic.block.BlockCoralBlock;
import com.canoestudio.retrofutureupdateaquatic.block.BlockCoralPlant;
import com.canoestudio.retrofutureupdateaquatic.block.BlockCoralWallFan;
import com.canoestudio.retrofutureupdateaquatic.item.ItemCoralFan;
import com.canoestudio.retrofutureupdateaquatic.item.ItemKelp;
import com.canoestudio.retrofutureupdateaquatic.item.ItemSeaPickle;
import com.canoestudio.retrofutureupdateaquatic.item.ItemSeagrass;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.event.RegistryEvent.MissingMappings;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class AquaticItems {
    public static final Item NAUTILUS_SHELL = item("nautilus_shell");
    public static final Item HEART_OF_THE_SEA = new Item() {
        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return EnumRarity.UNCOMMON;
        }
    }.setRegistryName(Tags.MOD_ID, "heart_of_the_sea").setTranslationKey(
            Tags.MOD_ID + ".heart_of_the_sea").setCreativeTab(AquaticCreativeTab.INSTANCE);
    public static final Item TURTLE_SCUTE = item("turtle_scute");

    public static final Item KELP = new ItemKelp(AquaticBlocks.KELP)
            .setRegistryName(Tags.MOD_ID, "kelp")
            .setTranslationKey(Tags.MOD_ID + ".kelp")
            .setCreativeTab(AquaticCreativeTab.INSTANCE);
    public static final Item DRIED_KELP = new DriedKelpItem()
            .setRegistryName(Tags.MOD_ID, "dried_kelp")
            .setTranslationKey(Tags.MOD_ID + ".dried_kelp")
            .setCreativeTab(AquaticCreativeTab.INSTANCE);
    public static final Item DRIED_KELP_BLOCK = new ItemBlockDriedKelp()
            .setRegistryName(AquaticBlocks.DRIED_KELP_BLOCK.getRegistryName())
            .setTranslationKey(Tags.MOD_ID + ".dried_kelp_block")
            .setCreativeTab(AquaticCreativeTab.INSTANCE);
    public static final Item SEAGRASS = new ItemSeagrass(AquaticBlocks.SEAGRASS)
            .setRegistryName(Tags.MOD_ID, "seagrass")
            .setTranslationKey(Tags.MOD_ID + ".seagrass")
            .setCreativeTab(AquaticCreativeTab.INSTANCE);
    public static final Item SEA_PICKLE = new ItemSeaPickle(AquaticBlocks.SEA_PICKLE)
            .setRegistryName(Tags.MOD_ID, "sea_pickle")
            .setTranslationKey(Tags.MOD_ID + ".sea_pickle")
            .setCreativeTab(AquaticCreativeTab.INSTANCE);

    public static final Item[] CORAL_BLOCK_ITEMS = blockItems(AquaticBlocks.CORAL_BLOCKS);
    public static final Item[] DEAD_CORAL_BLOCK_ITEMS = blockItems(AquaticBlocks.DEAD_CORAL_BLOCKS);
    public static final Item[] CORAL_ITEMS = blockItems(AquaticBlocks.CORALS);
    public static final Item[] DEAD_CORAL_ITEMS = blockItems(AquaticBlocks.DEAD_CORALS);
    public static final Item[] CORAL_FAN_ITEMS = coralFanItems(
            AquaticBlocks.CORAL_FANS, AquaticBlocks.CORAL_WALL_FANS);
    public static final Item[] DEAD_CORAL_FAN_ITEMS = coralFanItems(
            AquaticBlocks.DEAD_CORAL_FANS, AquaticBlocks.DEAD_CORAL_WALL_FANS);

    private AquaticItems() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void register(RegistryEvent.Register<Item> event) {
        register(event, NAUTILUS_SHELL, HEART_OF_THE_SEA, TURTLE_SCUTE);
        if (AquaticConfig.isKelpEnabled()) {
            register(event, KELP, DRIED_KELP, DRIED_KELP_BLOCK);
        }
        if (AquaticConfig.isSeagrassEnabled()) {
            register(event, SEAGRASS);
        }
        if (AquaticConfig.isSeaPickleEnabled()) {
            register(event, SEA_PICKLE);
        }
        if (AquaticConfig.isCoralEnabled()) {
            register(event, CORAL_BLOCK_ITEMS);
            register(event, DEAD_CORAL_BLOCK_ITEMS);
            register(event, CORAL_ITEMS);
            register(event, DEAD_CORAL_ITEMS);
            register(event, CORAL_FAN_ITEMS);
            register(event, DEAD_CORAL_FAN_ITEMS);
        }
    }

    @SubscribeEvent
    public static void remapLegacyItemIds(MissingMappings<Item> event) {
        for (MissingMappings.Mapping<Item> mapping : event.getAllMappings()) {
            if (!"farmers_future_delight".equals(mapping.key.getNamespace())) {
                continue;
            }
            Item target = ForgeRegistries.ITEMS.getValue(
                    new net.minecraft.util.ResourceLocation(Tags.MOD_ID, mapping.key.getPath()));
            if (target != null) {
                mapping.remap(target);
            }
        }
    }

    public static boolean isKelpEnabled() {
        return AquaticConfig.isKelpEnabled();
    }

    public static boolean isSeagrassEnabled() {
        return AquaticConfig.isSeagrassEnabled();
    }

    public static boolean isSeaPickleEnabled() {
        return AquaticConfig.isSeaPickleEnabled();
    }

    public static boolean isCoralEnabled() {
        return AquaticConfig.isCoralEnabled();
    }

    public static boolean isBlockRegistered(net.minecraft.block.Block block) {
        return block != null && block.getRegistryName() != null
                && ForgeRegistries.BLOCKS.getValue(block.getRegistryName()) == block;
    }

    public static ItemStack effectiveStack(Item item) {
        return item != null && item.getRegistryName() != null
                && ForgeRegistries.ITEMS.getValue(item.getRegistryName()) == item
                        ? new ItemStack(item) : ItemStack.EMPTY;
    }

    public static ItemStack effectiveStack(Item item, int count) {
        ItemStack stack = effectiveStack(item);
        if (!stack.isEmpty()) {
            stack.setCount(count);
        }
        return stack;
    }

    public static List<Item> registeredItems() {
        List<Item> items = new ArrayList<>();
        addIfRegistered(items, NAUTILUS_SHELL, HEART_OF_THE_SEA, TURTLE_SCUTE,
                KELP, DRIED_KELP, DRIED_KELP_BLOCK, SEAGRASS, SEA_PICKLE);
        addIfRegistered(items, CORAL_BLOCK_ITEMS);
        addIfRegistered(items, DEAD_CORAL_BLOCK_ITEMS);
        addIfRegistered(items, CORAL_ITEMS);
        addIfRegistered(items, DEAD_CORAL_ITEMS);
        addIfRegistered(items, CORAL_FAN_ITEMS);
        addIfRegistered(items, DEAD_CORAL_FAN_ITEMS);
        return items;
    }

    private static Item item(String name) {
        return new Item().setRegistryName(Tags.MOD_ID, name)
                .setTranslationKey(Tags.MOD_ID + "." + name)
                .setCreativeTab(AquaticCreativeTab.INSTANCE);
    }

    private static Item[] blockItems(BlockCoralBlock[] blocks) {
        Item[] items = new Item[blocks.length];
        for (int index = 0; index < blocks.length; index++) {
            items[index] = blockItem(blocks[index]);
        }
        return items;
    }

    private static Item[] blockItems(BlockCoralPlant[] blocks) {
        Item[] items = new Item[blocks.length];
        for (int index = 0; index < blocks.length; index++) {
            items[index] = blockItem(blocks[index]);
        }
        return items;
    }

    private static Item blockItem(net.minecraft.block.Block block) {
        String path = block.getRegistryName().getPath();
        return new ItemBlock(block).setRegistryName(block.getRegistryName())
                .setTranslationKey(Tags.MOD_ID + "." + path)
                .setCreativeTab(AquaticCreativeTab.INSTANCE);
    }

    private static Item[] coralFanItems(BlockCoralPlant[] floorFans,
                                        BlockCoralWallFan[] wallFans) {
        Item[] items = new Item[floorFans.length];
        for (int index = 0; index < floorFans.length; index++) {
            BlockCoralPlant floor = floorFans[index];
            items[index] = new ItemCoralFan(floor, wallFans[index])
                    .setRegistryName(floor.getRegistryName())
                    .setTranslationKey(Tags.MOD_ID + "." + floor.getRegistryName().getPath())
                    .setCreativeTab(AquaticCreativeTab.INSTANCE);
        }
        return items;
    }

    private static void register(RegistryEvent.Register<Item> event, Item... items) {
        for (Item item : items) {
            if (!event.getRegistry().containsKey(item.getRegistryName())) {
                event.getRegistry().register(item);
            }
        }
    }

    private static void addIfRegistered(List<Item> output, Item... items) {
        for (Item item : items) {
            if (item.getRegistryName() != null
                    && ForgeRegistries.ITEMS.getValue(item.getRegistryName()) == item) {
                output.add(item);
            }
        }
    }

    private static final class DriedKelpItem extends ItemFood {
        private DriedKelpItem() {
            super(1, 0.3F, false);
        }

        @Override
        public int getMaxItemUseDuration(ItemStack stack) {
            return 16;
        }
    }
}
