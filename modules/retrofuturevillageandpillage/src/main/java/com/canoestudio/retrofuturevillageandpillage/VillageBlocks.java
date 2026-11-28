package com.canoestudio.retrofuturevillageandpillage;

import com.canoestudio.retrofuturecore.common.RFCConfig;
import com.canoestudio.retrofuturecore.common.RFCCreativeTabs;
import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class VillageBlocks {
    public static final Block CAMPFIRE = RFCBlocks.CAMPFIRE;
    public static final Block SOUL_CAMPFIRE = RFCBlocks.SOUL_CAMPFIRE;
    public static final Block SMOKER = RFCBlocks.SMOKER;
    public static final Block BLAST_FURNACE = RFCBlocks.BLAST_FURNACE;
    public static final Block BARREL = RFCBlocks.BARREL;
    public static final Block COMPOSTER = RFCBlocks.COMPOSTER;
    public static final Block STONECUTTER = RFCBlocks.STONECUTTER;
    public static final Block GRINDSTONE = RFCBlocks.GRINDSTONE;
    public static final Block CARTOGRAPHY_TABLE = RFCBlocks.CARTOGRAPHY_TABLE;
    public static final Block LOOM = RFCBlocks.LOOM;
    public static final Block LECTERN = RFCBlocks.LECTERN;
    public static final Block FLETCHING_TABLE = RFCBlocks.FLETCHING_TABLE;
    public static final Block SMITHING_TABLE = RFCBlocks.SMITHING_TABLE;
    public static final Block BELL = RFCBlocks.BELL;
    public static final Block JIGSAW = RFCBlocks.JIGSAW;
    public static final Block SWEET_BERRY_BUSH = RFCBlocks.SWEET_BERRY_BUSH;
    public static final Block LANTERN = RFCBlocks.LANTERN;
    public static final Block SOUL_LANTERN = RFCBlocks.SOUL_LANTERN;
    public static final Block BAMBOO = RFCBlocks.BAMBOO;
    public static final Block BAMBOO_SAPLING = RFCBlocks.BAMBOO_SAPLING;
    public static final Block SCAFFOLDING = RFCBlocks.SCAFFOLDING;
    public static final Block POTTED_BAMBOO = RFCBlocks.POTTED_BAMBOO;

    private VillageBlocks() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void register(RegistryEvent.Register<Block> event) {
        List<Block> blocks = new ArrayList<>();
        if (RFCConfig.bambooMode != RFCConfig.FeatureMode.DISABLED) {
            add(blocks, BAMBOO, BAMBOO_SAPLING, POTTED_BAMBOO);
        }
        if (RFCConfig.scaffoldingMode != RFCConfig.FeatureMode.DISABLED) {
            blocks.add(SCAFFOLDING);
        }
        if (RFCConfig.sweetBerryMode != RFCConfig.FeatureMode.DISABLED) {
            blocks.add(SWEET_BERRY_BUSH);
        }
        if (RFCConfig.lanternMode != RFCConfig.FeatureMode.DISABLED) {
            blocks.add(LANTERN);
        }
        if (RFCConfig.campfireMode != RFCConfig.FeatureMode.DISABLED) {
            blocks.add(CAMPFIRE);
        }
        add(blocks, SMOKER, BLAST_FURNACE, BARREL, COMPOSTER, STONECUTTER,
                GRINDSTONE, CARTOGRAPHY_TABLE, LOOM, LECTERN, FLETCHING_TABLE,
                SMITHING_TABLE, BELL, JIGSAW);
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
        for (Block block : values) {
            blocks.add(block);
        }
    }
}
