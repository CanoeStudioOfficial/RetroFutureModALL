package com.canoestudio.retrofuturevillageandpillage;

import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import com.canoestudio.retrofuturecore.common.RFCCreativeTabs;
import com.canoestudio.retrofuturecore.common.registry.RFCRaidContent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class VillageItems {
    public static final Item BAMBOO = RFCItems.BAMBOO;
    public static final Item SCAFFOLDING = RFCItems.SCAFFOLDING;
    public static final Item CROSSBOW = RFCItems.CROSSBOW;
    public static final Item SWEET_BERRIES = RFCItems.SWEET_BERRIES;

    private VillageItems() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void register(RegistryEvent.Register<Item> event) {
        List<Item> items = new ArrayList<>();
        items.add(RFCRaidContent.OMINOUS_BOTTLE);
        Collections.addAll(items, RFCItems.CAMPFIRE,
                RFCItems.SMOKER, RFCItems.BLAST_FURNACE, RFCItems.BARREL,
                RFCItems.COMPOSTER, RFCItems.STONECUTTER, RFCItems.GRINDSTONE,
                RFCItems.CARTOGRAPHY_TABLE, RFCItems.LOOM, RFCItems.LECTERN,
                RFCItems.FLETCHING_TABLE, RFCItems.SMITHING_TABLE, RFCItems.BELL,
                RFCItems.JIGSAW, RFCItems.LANTERN);
        if (VillageBlocks.registered(VillageBlocks.BAMBOO)) {
            items.add(BAMBOO);
        }
        if (VillageBlocks.registered(VillageBlocks.SCAFFOLDING)) {
            items.add(SCAFFOLDING);
        }
        if (registered(CROSSBOW)) {
            items.add(CROSSBOW);
        }
        if (registered(SWEET_BERRIES)) {
            items.add(SWEET_BERRIES);
        }
        for (Item item : items) {
            item.setCreativeTab(RFCCreativeTabs.forItem(item));
            if (registered(item) && !event.getRegistry().containsKey(item.getRegistryName())) {
                event.getRegistry().register(item);
            }
        }
    }

    public static boolean registered(Item item) {
        return item != null && item.getRegistryName() != null;
    }

    public static ItemStack effectiveStack(Item item) {
        return registered(item) ? new ItemStack(item) : ItemStack.EMPTY;
    }
}
