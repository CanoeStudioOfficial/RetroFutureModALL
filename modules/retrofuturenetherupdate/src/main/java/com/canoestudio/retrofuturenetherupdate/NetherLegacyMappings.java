package com.canoestudio.retrofuturenetherupdate;

import com.canoestudio.retrofuturecore.api.netherupdate.NetherUpdateContentSupport;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class NetherLegacyMappings {
    private static final String CORE = "retrofuturecore";
    private static final String VILLAGE = "retrofuturevillageandpillage";
    private static final Set<String> WOOD_SIGNS = Collections.unmodifiableSet(
            new HashSet<>(Arrays.asList(
                    "spruce_sign", "spruce_wall_sign",
                    "birch_sign", "birch_wall_sign",
                    "jungle_sign", "jungle_wall_sign",
                    "acacia_sign", "acacia_wall_sign",
                    "dark_oak_sign", "dark_oak_wall_sign")));

    private NetherLegacyMappings() {
    }

    @SubscribeEvent
    public static void remapBlocks(RegistryEvent.MissingMappings<Block> event) {
        for (RegistryEvent.MissingMappings.Mapping<Block> mapping : event.getAllMappings()) {
            Block target = blockTarget(mapping.key);
            if (target != null) {
                mapping.remap(target);
            }
        }
    }

    @SubscribeEvent
    public static void remapItems(RegistryEvent.MissingMappings<Item> event) {
        for (RegistryEvent.MissingMappings.Mapping<Item> mapping : event.getAllMappings()) {
            Item target = itemTarget(mapping.key);
            if (target != null) {
                mapping.remap(target);
            }
        }
    }

    @SubscribeEvent
    public static void remapBiomes(RegistryEvent.MissingMappings<Biome> event) {
        for (RegistryEvent.MissingMappings.Mapping<Biome> mapping : event.getAllMappings()) {
            if (!CORE.equals(mapping.key.getNamespace())) {
                continue;
            }
            Biome target = ForgeRegistries.BIOMES.getValue(
                    NetherUpdateContentSupport.id(mapping.key.getPath()));
            if (target != null) {
                mapping.remap(target);
            }
        }
    }

    @SubscribeEvent
    public static void remapEntities(RegistryEvent.MissingMappings<EntityEntry> event) {
        for (RegistryEvent.MissingMappings.Mapping<EntityEntry> mapping
                : event.getAllMappings()) {
            if (!CORE.equals(mapping.key.getNamespace())) {
                continue;
            }
            EntityEntry target = ForgeRegistries.ENTITIES.getValue(
                    NetherUpdateContentSupport.id(mapping.key.getPath()));
            if (target != null) {
                mapping.remap(target);
            }
        }
    }

    @SubscribeEvent
    public static void remapSounds(RegistryEvent.MissingMappings<SoundEvent> event) {
        for (RegistryEvent.MissingMappings.Mapping<SoundEvent> mapping
                : event.getAllMappings()) {
            if (!CORE.equals(mapping.key.getNamespace())) {
                continue;
            }
            SoundEvent target = ForgeRegistries.SOUND_EVENTS.getValue(
                    NetherUpdateContentSupport.id(mapping.key.getPath()));
            if (target != null) {
                mapping.remap(target);
            }
        }
    }

    private static Block blockTarget(ResourceLocation key) {
        if (CORE.equals(key.getNamespace())) {
            String path = key.getPath();
            if (path.startsWith("waterlogged_state/")) {
                String[] parts = path.split("/", 3);
                if (parts.length == 3 && VILLAGE.equals(parts[1])
                        && WOOD_SIGNS.contains(parts[2])) {
                    return block(new ResourceLocation(CORE, parts[2]));
                }
                return null;
            }
            Block target = NetherUpdateContentSupport.block(path);
            return target != null ? target : block(new ResourceLocation(CORE, path));
        }
        if (VILLAGE.equals(key.getNamespace()) && WOOD_SIGNS.contains(key.getPath())) {
            return block(new ResourceLocation(CORE, key.getPath()));
        }
        return null;
    }

    private static Item itemTarget(ResourceLocation key) {
        if (CORE.equals(key.getNamespace())) {
            Item target = NetherUpdateContentSupport.item(key.getPath());
            return target != null ? target : item(new ResourceLocation(CORE, key.getPath()));
        }
        if (VILLAGE.equals(key.getNamespace()) && WOOD_SIGNS.contains(key.getPath())) {
            return item(new ResourceLocation(CORE, key.getPath()));
        }
        return null;
    }

    private static Block block(ResourceLocation id) {
        return id == null ? null : ForgeRegistries.BLOCKS.getValue(id);
    }

    private static Item item(ResourceLocation id) {
        return id == null ? null : ForgeRegistries.ITEMS.getValue(id);
    }
}
