package com.canoestudio.retrofuturethewildupdate;

import com.canoestudio.retrofuturethewildupdate.biome.WildGenLayerMangroveSwamp;
import com.canoestudio.retrofuturethewildupdate.worldgen.MapGenWildAncientCity;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraftforge.event.terraingen.PopulateChunkEvent;
import net.minecraftforge.event.terraingen.WorldTypeEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class WildWorldGenerator {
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

    @SubscribeEvent
    public static void unload(WorldEvent.Unload event) {
        MapGenWildAncientCity.unload(event.getWorld());
    }
}
