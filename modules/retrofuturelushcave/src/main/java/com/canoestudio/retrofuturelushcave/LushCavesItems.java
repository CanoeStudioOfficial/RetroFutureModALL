package com.canoestudio.retrofuturelushcave;

import com.canoestudio.retrofuturecore.common.registry.RFCDeepslateOreCompat;
import com.canoestudio.retrofuturecore.common.RFCCreativeTabs;
import com.canoestudio.retrofuturecore.common.registry.RFCCustomRawOres;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import com.canoestudio.retrofuturecore.common.registry.RFCEntities;
import com.canoestudio.retrofuturecore.common.registry.RFCRawOreOreDictionaryCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class LushCavesItems {
    private LushCavesItems() {
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void register(RegistryEvent.Register<Item> event) {
        RFCRawOreOreDictionaryCompat.register();
        RFCDeepslateOreCompat.registerItems();
        List<Item> items = new ArrayList<>();
        if (RFCItems.isMossEnabled()) {
            add(items, RFCItems.MOSS_BLOCK, RFCItems.MOSS_CARPET);
        }
        if (RFCItems.isGlowBerryEnabled()) {
            items.add(RFCItems.GLOW_BERRIES);
        }
        if (RFCItems.isAzaleaEnabled()) {
            add(items, RFCItems.AZALEA, RFCItems.FLOWERING_AZALEA,
                    RFCItems.AZALEA_LEAVES, RFCItems.FLOWERING_AZALEA_LEAVES);
        }
        if (RFCItems.isDripleafEnabled()) {
            add(items, RFCItems.SMALL_DRIPLEAF, RFCItems.BIG_DRIPLEAF);
        }
        if (RFCItems.isRootedDirtEnabled()) {
            items.add(RFCItems.ROOTED_DIRT);
        }
        if (RFCItems.isHangingRootsEnabled()) {
            items.add(RFCItems.HANGING_ROOTS);
        }
        if (RFCItems.isSporeBlossomEnabled()) {
            items.add(RFCItems.SPORE_BLOSSOM);
        }
        if (RFCItems.isGlowLichenEnabled()) {
            items.add(RFCItems.GLOW_LICHEN);
        }
        if (RFCEntities.isGlowSquidEnabled()) {
            items.add(RFCItems.GLOW_INK_SAC);
        }
        if (RFCItems.isGlowItemFrameEnabled()) {
            items.add(RFCItems.GLOW_ITEM_FRAME);
        }
        if (RFCItems.isAxolotlEnabled()) {
            items.add(RFCItems.AXOLOTL_BUCKET);
        }
        if (RFCItems.isGoatEnabled()) {
            items.add(RFCItems.GOAT_HORN);
        }
        if (RFCItems.isAmethystEnabled()) {
            add(items, RFCItems.AMETHYST_BLOCK, RFCItems.BUDDING_AMETHYST,
                    RFCItems.SMALL_AMETHYST_BUD, RFCItems.MEDIUM_AMETHYST_BUD,
                    RFCItems.LARGE_AMETHYST_BUD, RFCItems.AMETHYST_CLUSTER,
                    RFCItems.CALCITE, RFCItems.TINTED_GLASS,
                    RFCItems.AMETHYST_SHARD);
        }
        if (RFCItems.isDripstoneEnabled()) {
            add(items, RFCItems.DRIPSTONE_BLOCK, RFCItems.POINTED_DRIPSTONE);
        }
        if (RFCItems.isLightEnabled()) {
            items.add(RFCItems.LIGHT);
        }
        if (RFCItems.isCandleEnabled()) {
            Collections.addAll(items, RFCItems.CANDLE_ITEMS);
        }
        if (RFCItems.isPowderSnowEnabled()) {
            add(items, RFCItems.POWDER_SNOW, RFCItems.POWDER_SNOW_BUCKET);
        }
        if (RFCItems.isDeepslateEnabled()) {
            addDeepslateItems(items);
            items.addAll(RFCDeepslateOreCompat.items());
        }
        if (RFCItems.isRawOreEnabled()) {
            Collections.addAll(items, RFCItems.RAW_ORE_ITEMS);
            Collections.addAll(items, RFCItems.RAW_ORE_BLOCK_ITEMS);
            for (RFCCustomRawOres.Entry entry : RFCCustomRawOres.entries()) {
                if (entry.isEnabled()) {
                    items.add(entry.item());
                    items.add(entry.blockItem());
                }
            }
        }
        if (RFCItems.isCopperEnabled()) {
            add(items, RFCItems.COPPER_ORE, RFCItems.RAW_COPPER,
                    RFCItems.RAW_COPPER_BLOCK, RFCItems.COPPER_INGOT,
                    RFCItems.SPYGLASS);
            Collections.addAll(items, RFCItems.COPPER_BLOCK_ITEMS);
            Collections.addAll(items, RFCItems.WAXED_COPPER_BLOCK_ITEMS);
            Collections.addAll(items, RFCItems.CUT_COPPER_ITEMS);
            Collections.addAll(items, RFCItems.WAXED_CUT_COPPER_ITEMS);
            Collections.addAll(items, RFCItems.CUT_COPPER_STAIR_ITEMS);
            Collections.addAll(items, RFCItems.WAXED_CUT_COPPER_STAIR_ITEMS);
            Collections.addAll(items, RFCItems.CUT_COPPER_SLAB_ITEMS);
            Collections.addAll(items, RFCItems.WAXED_CUT_COPPER_SLAB_ITEMS);
            Collections.addAll(items, RFCItems.LIGHTNING_ROD_ITEMS);
            Collections.addAll(items, RFCItems.WAXED_LIGHTNING_ROD_ITEMS);
        }
        Set<Item> unique = Collections.newSetFromMap(new IdentityHashMap<>());
        for (Item item : items) {
            item.setCreativeTab(RFCCreativeTabs.forItem(item));
            if (item != null && unique.add(item) && RFCItems.shouldRegisterItem(item)
                    && !event.getRegistry().containsKey(item.getRegistryName())) {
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

    private static void addDeepslateItems(List<Item> items) {
        add(items, RFCItems.DEEPSLATE, RFCItems.COBBLED_DEEPSLATE,
                RFCItems.POLISHED_DEEPSLATE, RFCItems.DEEPSLATE_BRICKS,
                RFCItems.CRACKED_DEEPSLATE_BRICKS, RFCItems.DEEPSLATE_TILES,
                RFCItems.CRACKED_DEEPSLATE_TILES, RFCItems.CHISELED_DEEPSLATE,
                RFCItems.TUFF, RFCItems.INFESTED_DEEPSLATE,
                RFCItems.COBBLED_DEEPSLATE_STAIRS,
                RFCItems.POLISHED_DEEPSLATE_STAIRS,
                RFCItems.DEEPSLATE_BRICK_STAIRS, RFCItems.DEEPSLATE_TILE_STAIRS,
                RFCItems.COBBLED_DEEPSLATE_SLAB, RFCItems.POLISHED_DEEPSLATE_SLAB,
                RFCItems.DEEPSLATE_BRICK_SLAB, RFCItems.DEEPSLATE_TILE_SLAB,
                RFCItems.COBBLED_DEEPSLATE_WALL, RFCItems.POLISHED_DEEPSLATE_WALL,
                RFCItems.DEEPSLATE_BRICK_WALL, RFCItems.DEEPSLATE_TILE_WALL,
                RFCItems.DEEPSLATE_COAL_ORE, RFCItems.DEEPSLATE_IRON_ORE,
                RFCItems.DEEPSLATE_GOLD_ORE, RFCItems.DEEPSLATE_REDSTONE_ORE,
                RFCItems.DEEPSLATE_LAPIS_ORE, RFCItems.DEEPSLATE_DIAMOND_ORE,
                RFCItems.DEEPSLATE_EMERALD_ORE);
    }

    private static void add(List<Item> items, Item... values) {
        Collections.addAll(items, values);
    }
}
