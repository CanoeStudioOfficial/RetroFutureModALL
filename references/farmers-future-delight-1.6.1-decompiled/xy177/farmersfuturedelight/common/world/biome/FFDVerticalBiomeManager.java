/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraftforge.event.world.ChunkDataEvent$Load
 *  net.minecraftforge.event.world.ChunkDataEvent$Save
 *  net.minecraftforge.event.world.ChunkEvent$Unload
 *  net.minecraftforge.event.world.ChunkWatchEvent$Watch
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  org.apache.logging.log4j.LogManager
 */
package xy177.farmersfuturedelight.common.world.biome;

import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.event.world.ChunkDataEvent;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.event.world.ChunkWatchEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.apache.logging.log4j.LogManager;
import xy177.farmersfuturedelight.common.network.FFDNetwork;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeData;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeSampler;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeZoomer;
import xy177.farmersfuturedelight.common.world.deep.DeepCaves;
import xy177.farmersfuturedelight.common.world.nether.NetherApiCompat;
import xy177.farmersfuturedelight.common.world.nether.NetherGeneration;
import xy177.farmersfuturedelight.common.world.terrain.FFDModernWorldgenData;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class FFDVerticalBiomeManager {
    private static final String NBT_VERSION = "FFDVerticalBiomeVersion";
    private static final String NBT_DATA = "FFDVerticalBiomes";
    private static final int DATA_VERSION = 4;
    private static final Object LOCK = new Object();
    private static final Map<World, Map<Long, FFDVerticalBiomeData>> WORLD_DATA = new WeakHashMap<World, Map<Long, FFDVerticalBiomeData>>();
    private static final Map<World, FFDVerticalBiomeSampler> SAMPLERS = new WeakHashMap<World, FFDVerticalBiomeSampler>();
    private static final Map<World, Long> ZOOM_SEEDS = new WeakHashMap<World, Long>();

    private FFDVerticalBiomeManager() {
    }

    private static boolean supported(World world) {
        return FFDHeightHooks.isExtended(world) || NetherGeneration.isModern(world) || DeepCaves.isDeepCaves(world);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void put(World world, int chunkX, int chunkZ, FFDVerticalBiomeData data) {
        Object object = LOCK;
        synchronized (object) {
            if (world.field_72995_K && data.getZoomSeed() != null) {
                ZOOM_SEEDS.put(world, data.getZoomSeed());
            } else if (!world.field_72995_K && (NetherGeneration.isModern(world) || DeepCaves.isDeepCaves(world))) {
                data.setZoomSeed(FFDVerticalBiomeManager.zoomSeed(world));
            }
            FFDVerticalBiomeManager.dataFor(world, true).put(FFDVerticalBiomeManager.chunkKey(chunkX, chunkZ), data);
        }
    }

    public static FFDVerticalBiome getBiome(World world, BlockPos pos) {
        FFDVerticalBiome biome;
        if (NetherApiCompat.isWorld(world)) {
            return NetherApiCompat.verticalBiome(world, pos);
        }
        if (!FFDVerticalBiomeManager.supported(world)) {
            return FFDVerticalBiome.NONE;
        }
        int height = pos.func_177956_o();
        if (DeepCaves.isDeepCaves(world)) {
            if (height < 0 || height >= 126) {
                return FFDVerticalBiome.NONE;
            }
            height -= 64;
        }
        if ((biome = FFDVerticalBiomeZoomer.getBiome(FFDVerticalBiomeManager.zoomSeed(world), pos.func_177958_n(), height, pos.func_177952_p(), (quartX, quartY, quartZ) -> FFDVerticalBiomeManager.rawBiome(world, quartX, quartY, quartZ))) == FFDVerticalBiome.NONE && world.field_72995_K && NetherGeneration.isModern(world)) {
            return FFDVerticalBiomeManager.rawBiome(world, pos.func_177958_n() >> 2, height >> 2, pos.func_177952_p() >> 2);
        }
        return biome;
    }

    public static boolean isBiome(World world, BlockPos pos, FFDVerticalBiome biome) {
        return FFDVerticalBiomeManager.getBiome(world, pos) == biome;
    }

    @SubscribeEvent
    public static void loadChunkData(ChunkDataEvent.Load event) {
        byte[] legacy;
        World world = event.getWorld();
        if (!FFDVerticalBiomeManager.supported(world)) {
            return;
        }
        Chunk chunk = event.getChunk();
        NBTTagCompound nbt = event.getData();
        FFDVerticalBiomeData stored = null;
        if (nbt.func_74762_e(NBT_VERSION) == 4 && nbt.func_150297_b(NBT_DATA, 10)) {
            try {
                stored = FFDVerticalBiomeData.fromNBT(nbt.func_74775_l(NBT_DATA));
            }
            catch (IllegalArgumentException exception) {
                LogManager.getLogger((String)"FFD Vertical Biomes").warn("Invalid vertical biome data in chunk {}, {}", (Object)chunk.field_76635_g, (Object)chunk.field_76647_h, (Object)exception);
            }
        } else if (nbt.func_74762_e(NBT_VERSION) == 3 && nbt.func_150297_b(NBT_DATA, 7) && (legacy = nbt.func_74770_j(NBT_DATA)).length == 1536) {
            stored = new FFDVerticalBiomeData(legacy);
        }
        if (stored != null) {
            FFDVerticalBiomeManager.put(world, chunk.field_76635_g, chunk.field_76647_h, stored);
        } else if (!world.field_72995_K) {
            FFDVerticalBiomeManager.getOrGenerate(world, chunk.field_76635_g, chunk.field_76647_h);
        }
    }

    @SubscribeEvent
    public static void saveChunkData(ChunkDataEvent.Save event) {
        World world = event.getWorld();
        if (!FFDVerticalBiomeManager.supported(world) || world.field_72995_K) {
            return;
        }
        Chunk chunk = event.getChunk();
        FFDVerticalBiomeData data = FFDVerticalBiomeManager.getOrGenerate(world, chunk.field_76635_g, chunk.field_76647_h);
        if (data != null) {
            event.getData().func_74768_a(NBT_VERSION, 4);
            event.getData().func_74782_a(NBT_DATA, (NBTBase)data.toNBT());
        }
    }

    @SubscribeEvent
    public static void watchChunk(ChunkWatchEvent.Watch event) {
        Chunk chunk = event.getChunkInstance();
        if (chunk == null || !FFDVerticalBiomeManager.supported(chunk.func_177412_p())) {
            return;
        }
        FFDVerticalBiomeData data = FFDVerticalBiomeManager.getOrGenerate(chunk.func_177412_p(), chunk.field_76635_g, chunk.field_76647_h);
        if (data != null) {
            FFDNetwork.sendVerticalBiomes(event.getPlayer(), chunk.func_177412_p().field_73011_w.getDimension(), chunk.field_76635_g, chunk.field_76647_h, data);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @SubscribeEvent
    public static void unloadChunk(ChunkEvent.Unload event) {
        Chunk chunk = event.getChunk();
        Object object = LOCK;
        synchronized (object) {
            Map<Long, FFDVerticalBiomeData> worldData = FFDVerticalBiomeManager.dataFor(event.getWorld(), false);
            if (worldData != null) {
                worldData.remove(FFDVerticalBiomeManager.chunkKey(chunk.field_76635_g, chunk.field_76647_h));
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @SubscribeEvent
    public static void unloadWorld(WorldEvent.Unload event) {
        Object object = LOCK;
        synchronized (object) {
            WORLD_DATA.remove(event.getWorld());
            SAMPLERS.remove(event.getWorld());
            ZOOM_SEEDS.remove(event.getWorld());
        }
    }

    public static void receiveClientData(World world, int chunkX, int chunkZ, byte[] data) {
        NetherGeneration.activateClient(world);
        if (FFDVerticalBiomeManager.supported(world) && data.length == 1536) {
            FFDVerticalBiomeManager.put(world, chunkX, chunkZ, new FFDVerticalBiomeData(data));
        }
    }

    public static void receiveClientData(World world, int chunkX, int chunkZ, FFDVerticalBiomeData data) {
        NetherGeneration.activateClient(world);
        if (FFDVerticalBiomeManager.supported(world)) {
            FFDVerticalBiomeManager.put(world, chunkX, chunkZ, data);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Nullable
    private static FFDVerticalBiomeData getOrGenerate(World world, int chunkX, int chunkZ) {
        Object object = LOCK;
        synchronized (object) {
            Map<Long, FFDVerticalBiomeData> worldData = FFDVerticalBiomeManager.dataFor(world, true);
            long key = FFDVerticalBiomeManager.chunkKey(chunkX, chunkZ);
            FFDVerticalBiomeData existing = worldData.get(key);
            if (existing != null || world.field_72995_K) {
                return existing;
            }
            if (NetherGeneration.isModern(world)) {
                FFDVerticalBiomeData generated = NetherGeneration.source(world).sampleChunk(chunkX, chunkZ);
                generated.setZoomSeed(FFDVerticalBiomeManager.zoomSeed(world));
                worldData.put(key, generated);
                return generated;
            }
            FFDVerticalBiomeSampler sampler = SAMPLERS.get(world);
            if (sampler == null) {
                sampler = new FFDVerticalBiomeSampler(new FFDModernWorldgenData(world.func_72905_C()));
                SAMPLERS.put(world, sampler);
            }
            FFDVerticalBiomeData generated = sampler.sampleChunk(chunkX, chunkZ);
            if (DeepCaves.isDeepCaves(world)) {
                generated.setZoomSeed(FFDVerticalBiomeManager.zoomSeed(world));
            }
            worldData.put(key, generated);
            return generated;
        }
    }

    @Nullable
    private static Map<Long, FFDVerticalBiomeData> dataFor(World world, boolean create) {
        Map<Long, FFDVerticalBiomeData> data = WORLD_DATA.get(world);
        if (data == null && create) {
            data = new HashMap<Long, FFDVerticalBiomeData>();
            WORLD_DATA.put(world, data);
        }
        return data;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static long zoomSeed(World world) {
        Object object = LOCK;
        synchronized (object) {
            Long seed = ZOOM_SEEDS.get(world);
            if (seed == null) {
                seed = FFDVerticalBiomeZoomer.obfuscateSeed(world.func_72905_C());
                ZOOM_SEEDS.put(world, seed);
            }
            return seed;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static FFDVerticalBiome rawBiome(World world, int quartX, int quartY, int quartZ) {
        FFDVerticalBiomeSampler sampler;
        FFDVerticalBiomeData data;
        if (NetherGeneration.isModern(world)) {
            quartY = Math.max(0, Math.min(63, quartY));
        }
        int chunkX = Math.floorDiv(quartX, 4);
        int chunkZ = Math.floorDiv(quartZ, 4);
        Object object = LOCK;
        synchronized (object) {
            Map<Long, FFDVerticalBiomeData> worldData = FFDVerticalBiomeManager.dataFor(world, false);
            FFDVerticalBiomeData fFDVerticalBiomeData = data = worldData == null ? null : worldData.get(FFDVerticalBiomeManager.chunkKey(chunkX, chunkZ));
            if (data != null) {
                return data.get(quartX * 4, quartY * 4, quartZ * 4);
            }
            if (world.field_72995_K) {
                return FFDVerticalBiome.NONE;
            }
            if (NetherGeneration.isModern(world)) {
                return NetherGeneration.source(world).sample(quartX, quartY, quartZ);
            }
            sampler = SAMPLERS.get(world);
            if (sampler == null) {
                sampler = new FFDVerticalBiomeSampler(new FFDModernWorldgenData(world.func_72905_C()));
                SAMPLERS.put(world, sampler);
            }
        }
        data = sampler.sampleChunk(chunkX, chunkZ);
        return data == null ? FFDVerticalBiome.NONE : data.get(quartX * 4, quartY * 4, quartZ * 4);
    }

    private static long chunkKey(int chunkX, int chunkZ) {
        return (long)chunkX & 0xFFFFFFFFL | (long)chunkZ << 32;
    }
}

