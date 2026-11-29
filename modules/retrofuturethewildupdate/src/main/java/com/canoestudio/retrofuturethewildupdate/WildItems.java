package com.canoestudio.retrofuturethewildupdate;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemDoor;
import net.minecraft.item.ItemSlab;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import com.canoestudio.retrofuturecore.common.RFCCreativeTabs;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import com.canoestudio.retrofuturethewildupdate.item.WildRecoveryCompass;
import com.canoestudio.retrofuturethewildupdate.item.WildBoatItem;
import com.canoestudio.retrofuturethewildupdate.item.WildDiscFragment;
import com.canoestudio.retrofuturethewildupdate.item.WildTadpoleBucket;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityFutureBoat;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class WildItems {
    private static final List<Item> ALL = new ArrayList<>();
    private static final Map<Block, Item> ITEMS_BY_BLOCK = new IdentityHashMap<>();

    public static final Item ECHO_SHARD = simple("echo_shard");
    public static final Item RECOVERY_COMPASS =
            simple(new WildRecoveryCompass(), "recovery_compass");
    public static final Item DISC_FRAGMENT_5 =
            simple(new WildDiscFragment(), "disc_fragment_5");
    public static final Item MUSIC_DISC_5 =
            simple(new WildMusicDisc("5", WildSounds.MUSIC_DISC_5), "music_disc_5");
    public static final Item TADPOLE_BUCKET =
            simple(new WildTadpoleBucket(), "tadpole_bucket");
    public static final Item AMETHYST_SHARD = RFCItems.AMETHYST_SHARD;
    public static final Item MANGROVE_BOAT =
            simple(new WildBoatItem(EntityFutureBoat.Wood.MANGROVE, false),
                    "mangrove_boat");
    public static final Item OAK_CHEST_BOAT =
            simple(new WildBoatItem(EntityFutureBoat.Wood.OAK, true),
                    "oak_chest_boat");
    public static final Item SPRUCE_CHEST_BOAT =
            simple(new WildBoatItem(EntityFutureBoat.Wood.SPRUCE, true),
                    "spruce_chest_boat");
    public static final Item BIRCH_CHEST_BOAT =
            simple(new WildBoatItem(EntityFutureBoat.Wood.BIRCH, true),
                    "birch_chest_boat");
    public static final Item JUNGLE_CHEST_BOAT =
            simple(new WildBoatItem(EntityFutureBoat.Wood.JUNGLE, true),
                    "jungle_chest_boat");
    public static final Item ACACIA_CHEST_BOAT =
            simple(new WildBoatItem(EntityFutureBoat.Wood.ACACIA, true),
                    "acacia_chest_boat");
    public static final Item DARK_OAK_CHEST_BOAT =
            simple(new WildBoatItem(EntityFutureBoat.Wood.DARK_OAK, true),
                    "dark_oak_chest_boat");
    public static final Item MANGROVE_CHEST_BOAT =
            simple(new WildBoatItem(EntityFutureBoat.Wood.MANGROVE, true),
                    "mangrove_chest_boat");

    private static boolean registered;

    private WildItems() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void register(RegistryEvent.Register<Item> event) {
        if (registered) {
            return;
        }
        registered = true;
        for (Block block : WildBlocks.all()) {
            if (!hasBlockItem(block)) {
                continue;
            }
            Item item = blockItem(block);
            if (item != null) {
                ITEMS_BY_BLOCK.put(block, item);
                register(event, item);
            }
        }
        for (Item item : ALL) {
            register(event, item);
        }
    }

    public static List<Item> all() {
        List<Item> result = new ArrayList<>(ITEMS_BY_BLOCK.values());
        result.addAll(ALL);
        return Collections.unmodifiableList(result);
    }

    public static boolean isAmethystEnabled() {
        return RFCItems.isAmethystEnabled();
    }

    public static Item effectiveItem(Item item) {
        return RFCItems.effectiveItem(item);
    }

    public static Item amethystShard() {
        return RFCItems.AMETHYST_SHARD;
    }

    public static Block itemSlabFor(Block slab) {
        if (slab == WildBlocks.MANGROVE_DOUBLE_SLAB) {
            return WildBlocks.MANGROVE_SLAB;
        }
        if (slab == WildBlocks.MUD_BRICK_DOUBLE_SLAB) {
            return WildBlocks.MUD_BRICK_SLAB;
        }
        return slab;
    }

    private static void register(RegistryEvent.Register<Item> event, Item item) {
        if (item == null || item.getRegistryName() == null) {
            return;
        }
        item.setCreativeTab(RFCCreativeTabs.forItem(item));
        if (!event.getRegistry().containsKey(item.getRegistryName())) {
            event.getRegistry().register(item);
        }
    }

    private static boolean hasBlockItem(Block block) {
        return block.getCreativeTab() != null
                && block != WildBlocks.MANGROVE_WALL_SIGN
                && block != WildBlocks.POTTED_MANGROVE_PROPAGULE
                && block != WildBlocks.MANGROVE_DOUBLE_SLAB
                && block != WildBlocks.MUD_BRICK_DOUBLE_SLAB;
    }

    private static Item blockItem(Block block) {
        if (block == WildBlocks.MANGROVE_SIGN) {
            return named(new WildSignItem(WildBlocks.MANGROVE_SIGN,
                    WildBlocks.MANGROVE_WALL_SIGN),
                    "mangrove_sign");
        }
        if (block == WildBlocks.MANGROVE_DOOR) {
            return named(new ItemDoor(block), "mangrove_door");
        }
        if (block == WildBlocks.MANGROVE_SLAB) {
            return named(new ItemSlab(block, WildBlocks.MANGROVE_SLAB,
                    WildBlocks.MANGROVE_DOUBLE_SLAB), "mangrove_slab");
        }
        if (block == WildBlocks.MUD_BRICK_SLAB) {
            return named(new ItemSlab(block, WildBlocks.MUD_BRICK_SLAB,
                    WildBlocks.MUD_BRICK_DOUBLE_SLAB), "mud_brick_slab");
        }
        return named(new ItemBlock(block), block.getRegistryName().getPath());
    }

    private static Item simple(String name) {
        return simple(new Item(), name);
    }

    private static Item simple(Item item, String name) {
        Item result = named(item, name);
        result.setCreativeTab(CreativeTabs.MISC);
        ALL.add(result);
        return result;
    }

    private static Item named(Item item, String name) {
        item.setRegistryName(Tags.MOD_ID, name);
        item.setTranslationKey(Tags.MOD_ID + "." + name);
        return item;
    }
}
