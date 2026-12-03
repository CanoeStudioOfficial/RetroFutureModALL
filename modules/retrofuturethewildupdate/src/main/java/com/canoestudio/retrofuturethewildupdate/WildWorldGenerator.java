package com.canoestudio.retrofuturethewildupdate;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

import com.canoestudio.retrofuturethewildupdate.biome.WildGenLayerMangroveSwamp;
import com.canoestudio.retrofuturethewildupdate.worldgen.MapGenWildAncientCity;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeProvider;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraftforge.event.terraingen.PopulateChunkEvent;
import net.minecraftforge.event.terraingen.WorldTypeEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class WildWorldGenerator {
    private static final Set<World> BIOME_LAYERS_APPLIED =
            Collections.newSetFromMap(
                    Collections.synchronizedMap(
                            new IdentityHashMap<World, Boolean>()));

    private WildWorldGenerator() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void addMangroveSwampBiome(WorldTypeEvent.InitBiomeGens event) {
        net.minecraft.world.gen.layer.GenLayer[] layers =
                event.getNewBiomeGens();
        if (layers == null || layers.length < 2) {
            return;
        }
        for (int index = 0; index < Math.min(3, layers.length); index++) {
            if (layers[index] != null) {
                layers[index] = new WildGenLayerMangroveSwamp(
                        event.getSeed(), layers[index],
                        index == 1 ? 1 : 4);
                layers[index].initWorldGenSeed(event.getSeed());
            }
        }
        event.setNewBiomeGens(layers);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void populate(PopulateChunkEvent.Pre event) {
        World world = event.getWorld();
        if (world.provider.getDimension() == 0) {
            WildMangroveGeneration.generate(world, event.getChunkX(),
                    event.getChunkZ());
        }
        MapGenWildAncientCity.populate(world, event.getChunkX(),
                event.getChunkZ());
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void ensureBiomeLayers(WorldEvent.Load event) {
        World world = event.getWorld();
        if (world.provider.getDimension() != 0
                || world.getBiomeProvider().getClass()
                != BiomeProvider.class
                || !BIOME_LAYERS_APPLIED.add(world)) {
            return;
        }
        applyBiomeLayers(world.getBiomeProvider(),
                world.getSeed(), 4, "field_76944_d");
        applyBiomeLayers(world.getBiomeProvider(),
                world.getSeed(), 1, "field_76945_e");
    }

    private static void applyBiomeLayers(BiomeProvider provider,
                                         long seed, int blockScale,
                                         String fieldName) {
        GenLayer current = ObfuscationReflectionHelper.getPrivateValue(
                BiomeProvider.class, provider, fieldName);
        if (current == null) {
            return;
        }
        GenLayer replacement = new WildGenLayerMangroveSwamp(
                seed, current, blockScale);
        replacement.initWorldGenSeed(seed);
        ObfuscationReflectionHelper.setPrivateValue(
                BiomeProvider.class, provider, replacement, fieldName);
    }

    @SubscribeEvent
    public static void unload(WorldEvent.Unload event) {
        MapGenWildAncientCity.unload(event.getWorld());
    }
}
