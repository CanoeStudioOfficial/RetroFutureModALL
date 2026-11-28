package com.canoestudio.retrofuturebuzzybees;

import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import com.canoestudio.retrofuturecore.common.RFCCreativeTabs;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class BuzzyItems {
    public static final Item HONEY_BOTTLE = RFCItems.HONEY_BOTTLE;
    public static final Item HONEYCOMB = RFCItems.HONEYCOMB;
    public static final Item HONEY_BLOCK = RFCItems.HONEY_BLOCK;
    public static final Item HONEYCOMB_BLOCK = RFCItems.HONEYCOMB_BLOCK;
    public static final Item BEE_NEST = RFCItems.BEE_NEST;
    public static final Item BEEHIVE = RFCItems.BEEHIVE;

    private BuzzyItems() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void register(RegistryEvent.Register<Item> event) {
        if (!RFCItems.isHoneyEnabled()) {
            return;
        }
        List<Item> items = new ArrayList<>();
        add(items, HONEY_BOTTLE, HONEYCOMB);
        if (BuzzyBlocks.registered(BuzzyBlocks.HONEY_BLOCK)) {
            add(items, HONEY_BLOCK, HONEYCOMB_BLOCK, BEE_NEST, BEEHIVE);
        }
        for (Item item : items) {
            item.setCreativeTab(RFCCreativeTabs.forItem(item));
            if (item.getRegistryName() != null
                    && !event.getRegistry().containsKey(item.getRegistryName())) {
                event.getRegistry().register(item);
            }
        }
    }

    private static void add(List<Item> items, Item... values) {
        for (Item value : values) {
            items.add(value);
        }
    }
}
