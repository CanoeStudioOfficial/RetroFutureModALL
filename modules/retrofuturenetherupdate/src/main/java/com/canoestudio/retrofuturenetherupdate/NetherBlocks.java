package com.canoestudio.retrofuturenetherupdate;

import com.canoestudio.retrofuturecore.common.RFCConfig;
import com.canoestudio.retrofuturecore.common.RFCCreativeTabs;
import com.canoestudio.retrofuturecore.common.block.BlockJigsaw;
import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class NetherBlocks {
    public static final Block JIGSAW = new BlockJigsaw(Tags.MOD_ID);

    private NetherBlocks() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void register(RegistryEvent.Register<Block> event) {
        List<Block> blocks = new ArrayList<>();
        if (!Loader.isModLoaded("retrofuturevillageandpillage")) {
            add(blocks, JIGSAW);
        }
        if (RFCConfig.netheriteMode != RFCConfig.FeatureMode.DISABLED) {
            add(blocks, RFCBlocks.ANCIENT_DEBRIS, RFCBlocks.NETHERITE_BLOCK);
        }
        if (RFCConfig.quartzBricksMode != RFCConfig.FeatureMode.DISABLED) {
            add(blocks, RFCBlocks.QUARTZ_BRICKS);
        }
        if (RFCConfig.cryingObsidianMode != RFCConfig.FeatureMode.DISABLED) {
            add(blocks, RFCBlocks.CRYING_OBSIDIAN);
        }
        if (RFCConfig.netherBricksMode != RFCConfig.FeatureMode.DISABLED) {
            add(blocks, RFCBlocks.CHISELED_NETHER_BRICKS, RFCBlocks.CRACKED_NETHER_BRICKS);
        }
        if (RFCConfig.targetMode != RFCConfig.FeatureMode.DISABLED) {
            add(blocks, RFCBlocks.TARGET);
        }
        if (RFCConfig.lodestoneMode != RFCConfig.FeatureMode.DISABLED) {
            add(blocks, RFCBlocks.LODESTONE);
        }
        if (RFCConfig.respawnAnchorMode != RFCConfig.FeatureMode.DISABLED) {
            add(blocks, RFCBlocks.RESPAWN_ANCHOR);
        }
        if (RFCConfig.basaltMode != RFCConfig.FeatureMode.DISABLED) {
            add(blocks, RFCBlocks.BASALT, RFCBlocks.POLISHED_BASALT, RFCBlocks.SMOOTH_BASALT);
        }
        if (RFCConfig.netherGoldOreMode != RFCConfig.FeatureMode.DISABLED) {
            add(blocks, RFCBlocks.NETHER_GOLD_ORE);
        }
        if (RFCConfig.ironChainMode != RFCConfig.FeatureMode.DISABLED) {
            add(blocks, RFCBlocks.IRON_CHAIN);
        }
        if (RFCConfig.soulFireMode != RFCConfig.FeatureMode.DISABLED) {
            add(blocks, RFCBlocks.SOUL_SOIL, RFCBlocks.SOUL_FIRE, RFCBlocks.SOUL_TORCH,
                    RFCBlocks.SOUL_LANTERN, RFCBlocks.SOUL_CAMPFIRE);
        }
        if (RFCConfig.crimsonMode != RFCConfig.FeatureMode.DISABLED) {
            add(blocks, RFCBlocks.CRIMSON_NYLIUM, RFCBlocks.CRIMSON_FUNGUS,
                    RFCBlocks.CRIMSON_ROOTS, RFCBlocks.POTTED_CRIMSON_FUNGUS,
                    RFCBlocks.POTTED_CRIMSON_ROOTS, RFCBlocks.WEEPING_VINES,
                    RFCBlocks.WEEPING_VINES_PLANT);
        }
        if (RFCConfig.warpedMode != RFCConfig.FeatureMode.DISABLED) {
            add(blocks, RFCBlocks.WARPED_NYLIUM, RFCBlocks.WARPED_FUNGUS,
                    RFCBlocks.WARPED_ROOTS, RFCBlocks.POTTED_WARPED_FUNGUS,
                    RFCBlocks.POTTED_WARPED_ROOTS, RFCBlocks.NETHER_SPROUTS,
                    RFCBlocks.TWISTING_VINES, RFCBlocks.TWISTING_VINES_PLANT);
        }
        if (RFCConfig.crimsonWoodMode != RFCConfig.FeatureMode.DISABLED) {
            add(blocks, RFCBlocks.CRIMSON_STEM, RFCBlocks.STRIPPED_CRIMSON_STEM,
                    RFCBlocks.CRIMSON_HYPHAE, RFCBlocks.STRIPPED_CRIMSON_HYPHAE,
                    RFCBlocks.CRIMSON_PLANKS, RFCBlocks.CRIMSON_STAIRS,
                    RFCBlocks.CRIMSON_SLAB, RFCBlocks.CRIMSON_DOUBLE_SLAB,
                    RFCBlocks.CRIMSON_FENCE, RFCBlocks.CRIMSON_FENCE_GATE,
                    RFCBlocks.CRIMSON_DOOR, RFCBlocks.CRIMSON_TRAPDOOR,
                    RFCBlocks.CRIMSON_TRAPDOOR_WATERLOGGED, RFCBlocks.CRIMSON_BUTTON,
                    RFCBlocks.CRIMSON_PRESSURE_PLATE, RFCBlocks.CRIMSON_SIGN,
                    RFCBlocks.CRIMSON_WALL_SIGN);
        }
        if (RFCConfig.warpedWoodMode != RFCConfig.FeatureMode.DISABLED) {
            add(blocks, RFCBlocks.WARPED_STEM, RFCBlocks.STRIPPED_WARPED_STEM,
                    RFCBlocks.WARPED_HYPHAE, RFCBlocks.STRIPPED_WARPED_HYPHAE,
                    RFCBlocks.WARPED_WART_BLOCK, RFCBlocks.WARPED_PLANKS,
                    RFCBlocks.WARPED_STAIRS, RFCBlocks.WARPED_SLAB,
                    RFCBlocks.WARPED_DOUBLE_SLAB, RFCBlocks.WARPED_FENCE,
                    RFCBlocks.WARPED_FENCE_GATE, RFCBlocks.WARPED_DOOR,
                    RFCBlocks.WARPED_TRAPDOOR, RFCBlocks.WARPED_TRAPDOOR_WATERLOGGED,
                    RFCBlocks.WARPED_BUTTON, RFCBlocks.WARPED_PRESSURE_PLATE,
                    RFCBlocks.WARPED_SIGN, RFCBlocks.WARPED_WALL_SIGN);
        }
        if (RFCConfig.crimsonWoodMode != RFCConfig.FeatureMode.DISABLED
                || RFCConfig.warpedWoodMode != RFCConfig.FeatureMode.DISABLED) {
            add(blocks, RFCBlocks.SHROOMLIGHT);
        }
        if (RFCConfig.blackstoneMode != RFCConfig.FeatureMode.DISABLED) {
            Collections.addAll(blocks, RFCBlocks.BLACKSTONE, RFCBlocks.POLISHED_BLACKSTONE,
                    RFCBlocks.POLISHED_BLACKSTONE_BRICKS,
                    RFCBlocks.CRACKED_POLISHED_BLACKSTONE_BRICKS,
                    RFCBlocks.CHISELED_POLISHED_BLACKSTONE, RFCBlocks.GILDED_BLACKSTONE,
                    RFCBlocks.BLACKSTONE_STAIRS, RFCBlocks.POLISHED_BLACKSTONE_STAIRS,
                    RFCBlocks.POLISHED_BLACKSTONE_BRICK_STAIRS, RFCBlocks.BLACKSTONE_WALL,
                    RFCBlocks.POLISHED_BLACKSTONE_WALL,
                    RFCBlocks.POLISHED_BLACKSTONE_BRICK_WALL,
                    RFCBlocks.POLISHED_BLACKSTONE_BUTTON,
                    RFCBlocks.POLISHED_BLACKSTONE_PRESSURE_PLATE,
                    RFCBlocks.BLACKSTONE_SLAB, RFCBlocks.POLISHED_BLACKSTONE_SLAB,
                    RFCBlocks.POLISHED_BLACKSTONE_BRICK_SLAB,
                    RFCBlocks.BLACKSTONE_DOUBLE_SLAB,
                    RFCBlocks.POLISHED_BLACKSTONE_DOUBLE_SLAB,
                    RFCBlocks.POLISHED_BLACKSTONE_BRICK_DOUBLE_SLAB);
        }
        for (Block block : blocks) {
            block.setCreativeTab(RFCCreativeTabs.forBlock(block));
            if (block.getRegistryName() != null
                    && !event.getRegistry().containsKey(block.getRegistryName())) {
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
        Collections.addAll(blocks, values);
    }
}
