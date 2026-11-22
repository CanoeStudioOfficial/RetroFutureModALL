package com.canoestudio.retrofuturemccore.internal.fluid;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;

import javax.annotation.Nullable;

import com.canoestudio.retrofuturemccore.api.fluid.WaterloggedBlockApi;
import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.common.util.Constants;
import net.minecraftforge.event.world.ChunkDataEvent;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

/** Persists non-water fluid names attached to universal waterlogged states. */
public final class RetroFluidloggedData {
    private static final String TAG = "RetroFluidloggedFluids";
    private static final String POS = "Pos";
    private static final String FLUID = "Fluid";
    private static final String LEVEL = "Level";
    private static final Object LOCK = new Object();
    private static final Map<World, Map<Long, Map<Long, String>>> DATA = new WeakHashMap<>();
    private static final Map<Chunk, Map<Long, String>> UNLOADED = new WeakHashMap<>();
    private static final Map<World, Map<Long, Map<Long, Integer>>> LEVELS = new WeakHashMap<>();
    private static final Map<Chunk, Map<Long, Integer>> UNLOADED_LEVELS = new WeakHashMap<>();

    private RetroFluidloggedData() {
    }

    public static World resolveWorld(IBlockAccess access) {
        return access instanceof World ? (World) access : null;
    }

    @Nullable
    public static Fluid get(IBlockAccess access, BlockPos pos) {
        if (access == null || pos == null) {
            return null;
        }
        World world = access instanceof World ? (World) access : null;
        if (world == null) {
            return null;
        }
        String name;
        synchronized (LOCK) {
            Map<Long, Map<Long, String>> worldData = DATA.get(world);
            Map<Long, String> chunkData = worldData == null ? null
                    : worldData.get(chunkKey(pos.getX() >> 4, pos.getZ() >> 4));
            name = chunkData == null ? null : chunkData.get(pos.toLong());
        }
        return name == null ? null : FluidRegistry.getFluid(name);
    }

    public static boolean has(IBlockAccess access, BlockPos pos) {
        return get(access, pos) != null;
    }

    public static void set(World world, BlockPos pos, @Nullable Fluid fluid) {
        set(world, pos, fluid, 0);
    }

    public static int getLevel(IBlockAccess access, BlockPos pos) {
        if (access == null || pos == null || !(access instanceof World)) {
            return 0;
        }
        World world = (World) access;
        synchronized (LOCK) {
            Map<Long, Map<Long, Integer>> worldData = LEVELS.get(world);
            Map<Long, Integer> chunkData = worldData == null ? null
                    : worldData.get(chunkKey(pos.getX() >> 4, pos.getZ() >> 4));
            Integer level = chunkData == null ? null : chunkData.get(pos.toLong());
            return level == null ? 0 : level;
        }
    }

    public static void set(World world, BlockPos pos, @Nullable Fluid fluid, int level) {
        if (world == null || pos == null) {
            return;
        }
        String name = fluid == null || fluid == FluidRegistry.WATER ? null : fluid.getName();
        synchronized (LOCK) {
            Map<Long, Map<Long, String>> worldData = dataFor(world, name != null);
            long chunkKey = chunkKey(pos.getX() >> 4, pos.getZ() >> 4);
            Map<Long, String> chunkData = worldData == null ? null : worldData.get(chunkKey);
            Map<Long, Map<Long, Integer>> levelWorldData = levelDataFor(world, name != null);
            Map<Long, Integer> levelChunkData = levelWorldData == null ? null
                    : levelWorldData.get(chunkKey);
            if (name == null) {
                if (chunkData != null) {
                    chunkData.remove(pos.toLong());
                    if (chunkData.isEmpty()) {
                        worldData.remove(chunkKey);
                    }
                }
                if (levelChunkData != null) {
                    levelChunkData.remove(pos.toLong());
                    if (levelChunkData.isEmpty()) {
                        levelWorldData.remove(chunkKey);
                    }
                }
            } else {
                if (chunkData == null) {
                    chunkData = new LinkedHashMap<>();
                    worldData.put(chunkKey, chunkData);
                }
                chunkData.put(pos.toLong(), name);
                if (levelChunkData == null) {
                    levelChunkData = new LinkedHashMap<>();
                    levelWorldData.put(chunkKey, levelChunkData);
                }
                levelChunkData.put(pos.toLong(), Math.max(0, Math.min(15, level)));
            }
        }
        if (!world.isRemote && world.isBlockLoaded(pos)) {
            world.getChunk(pos).markDirty();
            world.checkLight(pos);
        }
        if (world.isRemote) {
            world.markBlockRangeForRenderUpdate(pos, pos);
        }
    }

    public static void onBlockStateChanged(World world, BlockPos pos, IBlockState oldState,
            IBlockState newState) {
        if (oldState != null && newState != null
                && (oldState.getBlock() != newState.getBlock()
                || !WaterloggedBlockApi.isWaterlogged(newState))) {
            set(world, pos, null);
        }
    }

    @SubscribeEvent
    public static void load(ChunkDataEvent.Load event) {
        NBTTagList entries = event.getData().getTagList(TAG, Constants.NBT.TAG_COMPOUND);
        Map<Long, String> loaded = new LinkedHashMap<>();
        for (int index = 0; index < entries.tagCount(); index++) {
            NBTTagCompound entry = entries.getCompoundTagAt(index);
            String name = entry.getString(FLUID);
            if (FluidRegistry.getFluid(name) != null) {
                loaded.put(entry.getLong(POS), name);
            }
        }
        putChunk(event.getWorld(), event.getChunk().x, event.getChunk().z, loaded);
        Map<Long, Integer> levels = new LinkedHashMap<>();
        for (int index = 0; index < entries.tagCount(); index++) {
            NBTTagCompound entry = entries.getCompoundTagAt(index);
            String name = entry.getString(FLUID);
            if (FluidRegistry.getFluid(name) != null) {
                levels.put(entry.getLong(POS), entry.getInteger(LEVEL));
            }
        }
        putLevelChunk(event.getWorld(), event.getChunk().x, event.getChunk().z, levels);
    }

    @SubscribeEvent
    public static void save(ChunkDataEvent.Save event) {
        if (event.getWorld().isRemote) {
            return;
        }
        Chunk chunk = event.getChunk();
        Map<Long, String> stored;
        Map<Long, Integer> storedLevels;
        synchronized (LOCK) {
            Map<Long, String> unloaded = UNLOADED.get(chunk);
            stored = unloaded == null ? snapshot(event.getWorld(), chunk.x, chunk.z)
                    : new LinkedHashMap<>(unloaded);
            Map<Long, Integer> unloadedLevels = UNLOADED_LEVELS.get(chunk);
            storedLevels = unloadedLevels == null
                    ? levelSnapshot(event.getWorld(), chunk.x, chunk.z)
                    : new LinkedHashMap<>(unloadedLevels);
        }
        NBTTagList entries = new NBTTagList();
        Map<Long, String> retained = new LinkedHashMap<>();
        for (Map.Entry<Long, String> entry : stored.entrySet()) {
            BlockPos pos = BlockPos.fromLong(entry.getKey());
            if (!WaterloggedBlockApi.isWaterlogged(chunk.getBlockState(pos))
                    || FluidRegistry.getFluid(entry.getValue()) == null) {
                removeLocal(event.getWorld(), pos);
                continue;
            }
            NBTTagCompound tag = new NBTTagCompound();
            tag.setLong(POS, entry.getKey());
            tag.setString(FLUID, entry.getValue());
            tag.setInteger(LEVEL, storedLevels.getOrDefault(entry.getKey(), 0));
            entries.appendTag(tag);
            retained.put(entry.getKey(), entry.getValue());
        }
        if (entries.tagCount() == 0) {
            event.getData().removeTag(TAG);
        } else {
            event.getData().setTag(TAG, entries);
        }
        synchronized (LOCK) {
            if (UNLOADED.containsKey(chunk)) {
                UNLOADED.put(chunk, retained);
            }
            if (UNLOADED_LEVELS.containsKey(chunk)) {
                Map<Long, Integer> retainedLevels = new LinkedHashMap<>();
                for (Long pos : retained.keySet()) {
                    retainedLevels.put(pos, storedLevels.getOrDefault(pos, 0));
                }
                UNLOADED_LEVELS.put(chunk, retainedLevels);
            }
        }
    }

    @SubscribeEvent
    public static void unload(ChunkEvent.Unload event) {
        synchronized (LOCK) {
            Map<Long, Map<Long, String>> worldData = DATA.get(event.getWorld());
            if (worldData != null) {
                Map<Long, String> removed = worldData.remove(
                        chunkKey(event.getChunk().x, event.getChunk().z));
                if (!event.getWorld().isRemote && removed != null) {
                    UNLOADED.put(event.getChunk(), removed);
                }
            }
            Map<Long, Map<Long, Integer>> levelData = LEVELS.get(event.getWorld());
            if (levelData != null) {
                Map<Long, Integer> removed = levelData.remove(
                        chunkKey(event.getChunk().x, event.getChunk().z));
                if (!event.getWorld().isRemote && removed != null) {
                    UNLOADED_LEVELS.put(event.getChunk(), removed);
                }
            }
        }
    }

    @SubscribeEvent
    public static void loadChunk(ChunkEvent.Load event) {
        synchronized (LOCK) {
            Map<Long, String> retained = UNLOADED.remove(event.getChunk());
            if (retained != null) {
                putChunk(event.getWorld(), event.getChunk().x, event.getChunk().z, retained);
            }
            Map<Long, Integer> retainedLevels = UNLOADED_LEVELS.remove(event.getChunk());
            if (retainedLevels != null) {
                putLevelChunk(event.getWorld(), event.getChunk().x, event.getChunk().z,
                        retainedLevels);
            }
        }
    }

    @SubscribeEvent
    public static void unloadWorld(WorldEvent.Unload event) {
        synchronized (LOCK) {
            DATA.remove(event.getWorld());
            LEVELS.remove(event.getWorld());
            UNLOADED.keySet().removeIf(chunk -> chunk.getWorld() == event.getWorld());
            UNLOADED_LEVELS.keySet().removeIf(chunk -> chunk.getWorld() == event.getWorld());
        }
    }

    private static Map<Long, String> snapshot(World world, int chunkX, int chunkZ) {
        synchronized (LOCK) {
            Map<Long, Map<Long, String>> worldData = DATA.get(world);
            Map<Long, String> chunkData = worldData == null ? null
                    : worldData.get(chunkKey(chunkX, chunkZ));
            return chunkData == null ? new LinkedHashMap<>() : new LinkedHashMap<>(chunkData);
        }
    }

    private static Map<Long, Integer> levelSnapshot(World world, int chunkX, int chunkZ) {
        synchronized (LOCK) {
            Map<Long, Map<Long, Integer>> worldData = LEVELS.get(world);
            Map<Long, Integer> chunkData = worldData == null ? null
                    : worldData.get(chunkKey(chunkX, chunkZ));
            return chunkData == null ? new LinkedHashMap<>() : new LinkedHashMap<>(chunkData);
        }
    }

    private static void removeLocal(World world, BlockPos pos) {
        synchronized (LOCK) {
            Map<Long, Map<Long, String>> worldData = DATA.get(world);
            long key = chunkKey(pos.getX() >> 4, pos.getZ() >> 4);
            if (worldData != null) {
                Map<Long, String> chunkData = worldData.get(key);
                if (chunkData != null) {
                    chunkData.remove(pos.toLong());
                    if (chunkData.isEmpty()) {
                        worldData.remove(key);
                    }
                }
            }
            Map<Long, Map<Long, Integer>> levelWorldData = LEVELS.get(world);
            if (levelWorldData != null) {
                Map<Long, Integer> levelChunkData = levelWorldData.get(key);
                if (levelChunkData != null) {
                    levelChunkData.remove(pos.toLong());
                    if (levelChunkData.isEmpty()) {
                        levelWorldData.remove(key);
                    }
                }
            }
        }
    }

    private static void putChunk(World world, int chunkX, int chunkZ, Map<Long, String> data) {
        synchronized (LOCK) {
            Map<Long, Map<Long, String>> worldData = dataFor(world, !data.isEmpty());
            if (worldData == null) {
                return;
            }
            long key = chunkKey(chunkX, chunkZ);
            if (data.isEmpty()) {
                worldData.remove(key);
            } else {
                worldData.put(key, new LinkedHashMap<>(data));
            }
        }
    }

    private static void putLevelChunk(World world, int chunkX, int chunkZ,
            Map<Long, Integer> data) {
        synchronized (LOCK) {
            Map<Long, Map<Long, Integer>> worldData = levelDataFor(world, !data.isEmpty());
            if (worldData == null) {
                return;
            }
            long key = chunkKey(chunkX, chunkZ);
            if (data.isEmpty()) {
                worldData.remove(key);
            } else {
                worldData.put(key, new LinkedHashMap<>(data));
            }
        }
    }

    private static Map<Long, Map<Long, String>> dataFor(World world, boolean create) {
        Map<Long, Map<Long, String>> data = DATA.get(world);
        if (data == null && create) {
            data = new HashMap<>();
            DATA.put(world, data);
        }
        return data;
    }

    private static Map<Long, Map<Long, Integer>> levelDataFor(World world, boolean create) {
        Map<Long, Map<Long, Integer>> data = LEVELS.get(world);
        if (data == null && create) {
            data = new HashMap<>();
            LEVELS.put(world, data);
        }
        return data;
    }

    private static long chunkKey(int chunkX, int chunkZ) {
        return chunkX & 0xFFFFFFFFL | (long) chunkZ << 32;
    }
}
