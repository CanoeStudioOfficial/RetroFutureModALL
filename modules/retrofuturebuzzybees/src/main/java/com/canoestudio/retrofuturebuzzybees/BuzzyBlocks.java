package com.canoestudio.retrofuturebuzzybees;

import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import com.canoestudio.retrofuturecore.common.RFCCreativeTabs;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class BuzzyBlocks {
    public static final Block HONEY_BLOCK = RFCBlocks.HONEY_BLOCK;
    public static final Block HONEYCOMB_BLOCK = RFCBlocks.HONEYCOMB_BLOCK;
    public static final Block BEE_NEST = RFCBlocks.BEE_NEST;
    public static final Block BEEHIVE = RFCBlocks.BEEHIVE;

    private BuzzyBlocks() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void register(RegistryEvent.Register<Block> event) {
        if (!RFCItems.isHoneyEnabled()) {
            return;
        }
        List<Block> blocks = new ArrayList<>();
        add(blocks, HONEY_BLOCK, HONEYCOMB_BLOCK, BEE_NEST, BEEHIVE);
        for (Block block : blocks) {
            block.setCreativeTab(RFCCreativeTabs.forBlock(block));
            if (!event.getRegistry().containsKey(block.getRegistryName())) {
                event.getRegistry().register(block);
            }
        }
    }

    public static boolean registered(Block block) {
        return block != null && block.getRegistryName() != null
                && ForgeRegistries.BLOCKS
                        .getValue(block.getRegistryName()) == block;
    }

    private static void add(List<Block> blocks, Block... values) {
        for (Block value : values) {
            blocks.add(value);
        }
    }
}
