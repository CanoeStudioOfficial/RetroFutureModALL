package com.canoestudio.retrofuturenetherupdate;

import com.canoestudio.retrofuturecore.common.RFCConfig;
import com.canoestudio.retrofuturecore.common.RFCCreativeTabs;
import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class NetherItems {
    private NetherItems() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void register(RegistryEvent.Register<Item> event) {
        List<Item> items = new ArrayList<>();
        if (RFCConfig.netheriteMode != RFCConfig.FeatureMode.DISABLED) {
            Collections.addAll(items, RFCItems.NETHERITE_ITEMS);
        }
        if (RFCConfig.soulFireMode != RFCConfig.FeatureMode.DISABLED) {
            addBlockItem(items, RFCBlocks.SOUL_SOIL, RFCItems.SOUL_SOIL);
            addBlockItem(items, RFCBlocks.SOUL_TORCH, RFCItems.SOUL_TORCH);
            addBlockItem(items, RFCBlocks.SOUL_LANTERN, RFCItems.SOUL_LANTERN);
            addBlockItem(items, RFCBlocks.SOUL_CAMPFIRE, RFCItems.SOUL_CAMPFIRE);
        }
        if (RFCConfig.crimsonMode != RFCConfig.FeatureMode.DISABLED) {
            addBlockItem(items, RFCBlocks.CRIMSON_NYLIUM, RFCItems.CRIMSON_NYLIUM);
            addBlockItem(items, RFCBlocks.CRIMSON_FUNGUS, RFCItems.CRIMSON_FUNGUS);
            addBlockItem(items, RFCBlocks.CRIMSON_ROOTS, RFCItems.CRIMSON_ROOTS);
            addBlockItem(items, RFCBlocks.WEEPING_VINES, RFCItems.WEEPING_VINES);
        }
        if (RFCConfig.warpedMode != RFCConfig.FeatureMode.DISABLED) {
            addBlockItem(items, RFCBlocks.WARPED_NYLIUM, RFCItems.WARPED_NYLIUM);
            addBlockItem(items, RFCBlocks.WARPED_FUNGUS, RFCItems.WARPED_FUNGUS);
            addBlockItem(items, RFCBlocks.WARPED_ROOTS, RFCItems.WARPED_ROOTS);
            addBlockItem(items, RFCBlocks.NETHER_SPROUTS, RFCItems.NETHER_SPROUTS);
            addBlockItem(items, RFCBlocks.TWISTING_VINES, RFCItems.TWISTING_VINES);
        }
        if (RFCConfig.crimsonWoodMode != RFCConfig.FeatureMode.DISABLED) {
            addBlockItem(items, RFCBlocks.CRIMSON_STEM, RFCItems.CRIMSON_STEM);
            addBlockItem(items, RFCBlocks.STRIPPED_CRIMSON_STEM,
                    RFCItems.STRIPPED_CRIMSON_STEM);
            addBlockItem(items, RFCBlocks.CRIMSON_HYPHAE, RFCItems.CRIMSON_HYPHAE);
            addBlockItem(items, RFCBlocks.STRIPPED_CRIMSON_HYPHAE,
                    RFCItems.STRIPPED_CRIMSON_HYPHAE);
            addBlockItem(items, RFCBlocks.CRIMSON_PLANKS, RFCItems.CRIMSON_PLANKS);
            addBlockItem(items, RFCBlocks.CRIMSON_STAIRS, RFCItems.CRIMSON_STAIRS);
            addBlockItem(items, RFCBlocks.CRIMSON_SLAB, RFCItems.CRIMSON_SLAB);
            addBlockItem(items, RFCBlocks.CRIMSON_FENCE, RFCItems.CRIMSON_FENCE);
            addBlockItem(items, RFCBlocks.CRIMSON_FENCE_GATE, RFCItems.CRIMSON_FENCE_GATE);
            addBlockItem(items, RFCBlocks.CRIMSON_DOOR, RFCItems.CRIMSON_DOOR);
            addBlockItem(items, RFCBlocks.CRIMSON_TRAPDOOR, RFCItems.CRIMSON_TRAPDOOR);
            addBlockItem(items, RFCBlocks.CRIMSON_BUTTON, RFCItems.CRIMSON_BUTTON);
            addBlockItem(items, RFCBlocks.CRIMSON_PRESSURE_PLATE,
                    RFCItems.CRIMSON_PRESSURE_PLATE);
            addBlockItem(items, RFCBlocks.CRIMSON_SIGN, RFCItems.CRIMSON_SIGN);
        }
        if (RFCConfig.warpedWoodMode != RFCConfig.FeatureMode.DISABLED) {
            addBlockItem(items, RFCBlocks.WARPED_STEM, RFCItems.WARPED_STEM);
            addBlockItem(items, RFCBlocks.STRIPPED_WARPED_STEM,
                    RFCItems.STRIPPED_WARPED_STEM);
            addBlockItem(items, RFCBlocks.WARPED_HYPHAE, RFCItems.WARPED_HYPHAE);
            addBlockItem(items, RFCBlocks.STRIPPED_WARPED_HYPHAE,
                    RFCItems.STRIPPED_WARPED_HYPHAE);
            addBlockItem(items, RFCBlocks.WARPED_WART_BLOCK, RFCItems.WARPED_WART_BLOCK);
            addBlockItem(items, RFCBlocks.WARPED_PLANKS, RFCItems.WARPED_PLANKS);
            addBlockItem(items, RFCBlocks.WARPED_STAIRS, RFCItems.WARPED_STAIRS);
            addBlockItem(items, RFCBlocks.WARPED_SLAB, RFCItems.WARPED_SLAB);
            addBlockItem(items, RFCBlocks.WARPED_FENCE, RFCItems.WARPED_FENCE);
            addBlockItem(items, RFCBlocks.WARPED_FENCE_GATE, RFCItems.WARPED_FENCE_GATE);
            addBlockItem(items, RFCBlocks.WARPED_DOOR, RFCItems.WARPED_DOOR);
            addBlockItem(items, RFCBlocks.WARPED_TRAPDOOR, RFCItems.WARPED_TRAPDOOR);
            addBlockItem(items, RFCBlocks.WARPED_BUTTON, RFCItems.WARPED_BUTTON);
            addBlockItem(items, RFCBlocks.WARPED_PRESSURE_PLATE,
                    RFCItems.WARPED_PRESSURE_PLATE);
            addBlockItem(items, RFCBlocks.WARPED_SIGN, RFCItems.WARPED_SIGN);
        }
        if (RFCConfig.crimsonWoodMode != RFCConfig.FeatureMode.DISABLED
                || RFCConfig.warpedWoodMode != RFCConfig.FeatureMode.DISABLED) {
            addBlockItem(items, RFCBlocks.SHROOMLIGHT, RFCItems.SHROOMLIGHT);
        }
        if (RFCConfig.blackstoneMode != RFCConfig.FeatureMode.DISABLED) {
            Collections.addAll(items, RFCItems.BLACKSTONE, RFCItems.POLISHED_BLACKSTONE,
                    RFCItems.POLISHED_BLACKSTONE_BRICKS,
                    RFCItems.CRACKED_POLISHED_BLACKSTONE_BRICKS,
                    RFCItems.CHISELED_POLISHED_BLACKSTONE, RFCItems.GILDED_BLACKSTONE,
                    RFCItems.BLACKSTONE_STAIRS, RFCItems.POLISHED_BLACKSTONE_STAIRS,
                    RFCItems.POLISHED_BLACKSTONE_BRICK_STAIRS,
                    RFCItems.BLACKSTONE_WALL, RFCItems.POLISHED_BLACKSTONE_WALL,
                    RFCItems.POLISHED_BLACKSTONE_BRICK_WALL,
                    RFCItems.POLISHED_BLACKSTONE_BUTTON,
                    RFCItems.POLISHED_BLACKSTONE_PRESSURE_PLATE,
                    RFCItems.BLACKSTONE_SLAB, RFCItems.POLISHED_BLACKSTONE_SLAB,
                    RFCItems.POLISHED_BLACKSTONE_BRICK_SLAB);
        }
        if (RFCConfig.quartzBricksMode != RFCConfig.FeatureMode.DISABLED) {
            addBlockItem(items, RFCBlocks.QUARTZ_BRICKS, RFCItems.QUARTZ_BRICKS);
        }
        if (RFCConfig.cryingObsidianMode != RFCConfig.FeatureMode.DISABLED) {
            addBlockItem(items, RFCBlocks.CRYING_OBSIDIAN, RFCItems.CRYING_OBSIDIAN);
        }
        if (RFCConfig.basaltMode != RFCConfig.FeatureMode.DISABLED) {
            addBlockItem(items, RFCBlocks.BASALT, RFCItems.BASALT);
            addBlockItem(items, RFCBlocks.POLISHED_BASALT, RFCItems.POLISHED_BASALT);
            addBlockItem(items, RFCBlocks.SMOOTH_BASALT, RFCItems.SMOOTH_BASALT);
        }
        if (RFCConfig.netherGoldOreMode != RFCConfig.FeatureMode.DISABLED) {
            addBlockItem(items, RFCBlocks.NETHER_GOLD_ORE, RFCItems.NETHER_GOLD_ORE);
        }
        if (RFCConfig.ironChainMode != RFCConfig.FeatureMode.DISABLED) {
            addBlockItem(items, RFCBlocks.IRON_CHAIN, RFCItems.IRON_CHAIN);
        }
        if (RFCConfig.netherBricksMode != RFCConfig.FeatureMode.DISABLED) {
            addBlockItem(items, RFCBlocks.CHISELED_NETHER_BRICKS,
                    RFCItems.CHISELED_NETHER_BRICKS);
            addBlockItem(items, RFCBlocks.CRACKED_NETHER_BRICKS,
                    RFCItems.CRACKED_NETHER_BRICKS);
        }
        if (RFCConfig.targetMode != RFCConfig.FeatureMode.DISABLED) {
            addBlockItem(items, RFCBlocks.TARGET, RFCItems.TARGET);
        }
        if (RFCConfig.lodestoneMode != RFCConfig.FeatureMode.DISABLED) {
            addBlockItem(items, RFCBlocks.LODESTONE, RFCItems.LODESTONE);
        }
        if (RFCConfig.respawnAnchorMode != RFCConfig.FeatureMode.DISABLED) {
            addBlockItem(items, RFCBlocks.RESPAWN_ANCHOR, RFCItems.RESPAWN_ANCHOR);
        }
        if (RFCConfig.loomMode != RFCConfig.FeatureMode.DISABLED) {
            items.add(RFCItems.PIGLIN_BANNER_PATTERN);
        }
        items.add(RFCItems.MUSIC_DISC_PIGSTEP);
        if (RFCConfig.striderMode != RFCConfig.FeatureMode.DISABLED) {
            items.add(RFCItems.WARPED_FUNGUS_ON_A_STICK);
        }
        for (Item item : items) {
            item.setCreativeTab(RFCCreativeTabs.forItem(item));
            if (item != null && item.getRegistryName() != null
                    && !event.getRegistry().containsKey(item.getRegistryName())) {
                event.getRegistry().register(item);
            }
        }
    }

    private static void addBlockItem(List<Item> items, Block block, Item item) {
        if (NetherBlocks.registered(block)) {
            items.add(item);
        }
    }
}
