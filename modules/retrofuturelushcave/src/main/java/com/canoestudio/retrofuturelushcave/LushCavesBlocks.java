package com.canoestudio.retrofuturelushcave;

import com.canoestudio.retrofuturecore.common.block.CopperWeathering;
import com.canoestudio.retrofuturecore.common.RFCCreativeTabs;
import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import com.canoestudio.retrofuturecore.common.registry.RFCCustomRawOres;
import com.canoestudio.retrofuturecore.common.registry.RFCDeepslateOreCompat;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class LushCavesBlocks {
    private LushCavesBlocks() {
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void register(RegistryEvent.Register<Block> event) {
        List<Block> blocks = new ArrayList<>();
        if (RFCItems.isMossEnabled()) {
            add(blocks, RFCBlocks.MOSS_BLOCK, RFCBlocks.MOSS_CARPET);
        }
        if (RFCItems.isGlowBerryEnabled()) {
            add(blocks, RFCBlocks.CAVE_VINES, RFCBlocks.CAVE_VINES_PLANT);
        }
        if (RFCItems.isAzaleaEnabled()) {
            add(blocks, RFCBlocks.AZALEA, RFCBlocks.FLOWERING_AZALEA,
                    RFCBlocks.POTTED_AZALEA_BUSH,
                    RFCBlocks.POTTED_FLOWERING_AZALEA_BUSH,
                    RFCBlocks.AZALEA_LEAVES,
                    RFCBlocks.FLOWERING_AZALEA_LEAVES);
        }
        if (RFCItems.isDripleafEnabled()) {
            add(blocks, RFCBlocks.SMALL_DRIPLEAF, RFCBlocks.BIG_DRIPLEAF_STEM,
                    RFCBlocks.BIG_DRIPLEAF, RFCBlocks.BIG_DRIPLEAF_WATERLOGGED);
        }
        if (RFCItems.isRootedDirtEnabled()) {
            blocks.add(RFCBlocks.ROOTED_DIRT);
        }
        if (RFCItems.isHangingRootsEnabled()) {
            blocks.add(RFCBlocks.HANGING_ROOTS);
        }
        if (RFCItems.isSporeBlossomEnabled()) {
            blocks.add(RFCBlocks.SPORE_BLOSSOM);
        }
        if (RFCItems.isGlowLichenEnabled()) {
            Collections.addAll(blocks, RFCBlocks.GLOW_LICHEN_VARIANTS);
        }
        if (RFCItems.isAmethystEnabled()) {
            add(blocks, RFCBlocks.AMETHYST_BLOCK, RFCBlocks.BUDDING_AMETHYST,
                    RFCBlocks.SMALL_AMETHYST_BUD, RFCBlocks.MEDIUM_AMETHYST_BUD,
                    RFCBlocks.LARGE_AMETHYST_BUD, RFCBlocks.AMETHYST_CLUSTER,
                    RFCBlocks.CALCITE, RFCBlocks.TINTED_GLASS);
        }
        if (RFCItems.isDripstoneEnabled()) {
            add(blocks, RFCBlocks.DRIPSTONE_BLOCK, RFCBlocks.POINTED_DRIPSTONE);
        }
        if (RFCItems.isLightEnabled()) {
            blocks.add(RFCBlocks.LIGHT);
        }
        if (RFCItems.isCandleEnabled()) {
            Collections.addAll(blocks, RFCBlocks.CANDLES);
            Collections.addAll(blocks, RFCBlocks.CANDLE_CAKES);
        }
        if (RFCItems.isPowderSnowEnabled()) {
            blocks.add(RFCBlocks.POWDER_SNOW);
            blocks.add(RFCBlocks.POWDER_SNOW_CAULDRON);
        }
        blocks.add(RFCBlocks.LAVA_CAULDRON);
        if (RFCItems.isDeepslateEnabled()) {
            addDeepslateBlocks(blocks);
            RFCDeepslateOreCompat.prepare(event.getRegistry());
            blocks.addAll(RFCDeepslateOreCompat.blocks());
        }
        if (RFCItems.isRawOreEnabled()) {
            Collections.addAll(blocks, RFCBlocks.RAW_ORE_BLOCKS);
            for (RFCCustomRawOres.Entry entry : RFCCustomRawOres.entries()) {
                if (entry.isEnabled()) {
                    blocks.add(entry.block());
                }
            }
        }
        if (RFCItems.isCopperEnabled()) {
            add(blocks, RFCBlocks.COPPER_ORE, RFCBlocks.RAW_COPPER_BLOCK);
            Collections.addAll(blocks, RFCBlocks.COPPER_BLOCKS);
            Collections.addAll(blocks, RFCBlocks.WAXED_COPPER_BLOCKS);
            Collections.addAll(blocks, RFCBlocks.CUT_COPPER_BLOCKS);
            Collections.addAll(blocks, RFCBlocks.WAXED_CUT_COPPER_BLOCKS);
            Collections.addAll(blocks, RFCBlocks.CUT_COPPER_STAIRS);
            Collections.addAll(blocks, RFCBlocks.WAXED_CUT_COPPER_STAIRS);
            Collections.addAll(blocks, RFCBlocks.CUT_COPPER_SLABS);
            Collections.addAll(blocks, RFCBlocks.WAXED_CUT_COPPER_SLABS);
            Collections.addAll(blocks, RFCBlocks.CUT_COPPER_DOUBLE_SLABS);
            Collections.addAll(blocks, RFCBlocks.WAXED_CUT_COPPER_DOUBLE_SLABS);
            Collections.addAll(blocks, RFCBlocks.LIGHTNING_RODS);
            Collections.addAll(blocks, RFCBlocks.WAXED_LIGHTNING_RODS);
            Collections.addAll(blocks, RFCBlocks.LIGHTNING_RODS_WATERLOGGED);
            Collections.addAll(blocks, RFCBlocks.WAXED_LIGHTNING_RODS_WATERLOGGED);
        }
        Set<Block> unique = Collections.newSetFromMap(new IdentityHashMap<>());
        for (Block block : blocks) {
            block.setCreativeTab(RFCCreativeTabs.forBlock(block));
            if (block != null && unique.add(block)
                    && !event.getRegistry().containsKey(block.getRegistryName())) {
                event.getRegistry().register(block);
            }
        }
        CopperWeathering.rebuildEffectiveMappings();
    }

    @SubscribeEvent
    public static void remapLegacyIds(RegistryEvent.MissingMappings<Block> event) {
        for (RegistryEvent.MissingMappings.Mapping<Block> mapping : event.getAllMappings()) {
            if (!"farmers_future_delight".equals(mapping.key.getNamespace())
                    && !"retrofuturecore".equals(mapping.key.getNamespace())) {
                continue;
            }
            Block target = ForgeRegistries.BLOCKS.getValue(
                    new ResourceLocation(Tags.MOD_ID, mapping.key.getPath()));
            if (target != null) {
                mapping.remap(target);
            }
        }
    }

    private static void addDeepslateBlocks(List<Block> blocks) {
        add(blocks, RFCBlocks.DEEPSLATE, RFCBlocks.COBBLED_DEEPSLATE,
                RFCBlocks.POLISHED_DEEPSLATE, RFCBlocks.DEEPSLATE_BRICKS,
                RFCBlocks.CRACKED_DEEPSLATE_BRICKS, RFCBlocks.DEEPSLATE_TILES,
                RFCBlocks.CRACKED_DEEPSLATE_TILES, RFCBlocks.CHISELED_DEEPSLATE,
                RFCBlocks.TUFF, RFCBlocks.INFESTED_DEEPSLATE,
                RFCBlocks.COBBLED_DEEPSLATE_STAIRS,
                RFCBlocks.POLISHED_DEEPSLATE_STAIRS,
                RFCBlocks.DEEPSLATE_BRICK_STAIRS, RFCBlocks.DEEPSLATE_TILE_STAIRS,
                RFCBlocks.COBBLED_DEEPSLATE_SLAB,
                RFCBlocks.COBBLED_DEEPSLATE_DOUBLE_SLAB,
                RFCBlocks.POLISHED_DEEPSLATE_SLAB,
                RFCBlocks.POLISHED_DEEPSLATE_DOUBLE_SLAB,
                RFCBlocks.DEEPSLATE_BRICK_SLAB,
                RFCBlocks.DEEPSLATE_BRICK_DOUBLE_SLAB,
                RFCBlocks.DEEPSLATE_TILE_SLAB,
                RFCBlocks.DEEPSLATE_TILE_DOUBLE_SLAB,
                RFCBlocks.COBBLED_DEEPSLATE_WALL,
                RFCBlocks.POLISHED_DEEPSLATE_WALL,
                RFCBlocks.DEEPSLATE_BRICK_WALL, RFCBlocks.DEEPSLATE_TILE_WALL,
                RFCBlocks.DEEPSLATE_COAL_ORE, RFCBlocks.DEEPSLATE_IRON_ORE,
                RFCBlocks.DEEPSLATE_COPPER_ORE, RFCBlocks.DEEPSLATE_GOLD_ORE,
                RFCBlocks.DEEPSLATE_REDSTONE_ORE, RFCBlocks.DEEPSLATE_LAPIS_ORE,
                RFCBlocks.DEEPSLATE_DIAMOND_ORE, RFCBlocks.DEEPSLATE_EMERALD_ORE);
    }

    private static void add(List<Block> blocks, Block... values) {
        Collections.addAll(blocks, values);
    }
}
