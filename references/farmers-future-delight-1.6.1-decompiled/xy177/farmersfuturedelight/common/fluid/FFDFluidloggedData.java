/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraftforge.event.world.ChunkDataEvent$Load
 *  net.minecraftforge.event.world.ChunkDataEvent$Save
 *  net.minecraftforge.event.world.ChunkEvent$Load
 *  net.minecraftforge.event.world.ChunkEvent$Unload
 *  net.minecraftforge.event.world.ChunkWatchEvent$Watch
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  net.minecraftforge.fluids.Fluid
 *  net.minecraftforge.fluids.FluidRegistry
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common.fluid;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.event.world.ChunkDataEvent;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.event.world.ChunkWatchEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.network.FFDNetwork;

public final class FFDFluidloggedData {
    private static final String NBT_DATA = "FFDFluidloggedFluids";
    private static final String NBT_POS = "Pos";
    private static final String NBT_FLUID = "Fluid";
    private static final Object LOCK = new Object();
    private static final Map<World, Map<Long, Map<Long, String>>> WORLD_DATA = new WeakHashMap<World, Map<Long, Map<Long, String>>>();
    private static final Map<Chunk, Map<Long, String>> UNLOADED_CHUNK_DATA = new WeakHashMap<Chunk, Map<Long, String>>();

    private FFDFluidloggedData() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Nullable
    public static Fluid get(IBlockAccess access, BlockPos pos) {
        String name;
        World world = FFDFluidloggedData.resolveWorld(access);
        if (world == null) {
            return null;
        }
        Object object = LOCK;
        synchronized (object) {
            Map<Long, Map<Long, String>> worldData = FFDFluidloggedData.dataFor(world, false);
            Map<Long, String> chunkData = worldData == null ? null : worldData.get(FFDFluidloggedData.chunkKey(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4));
            name = chunkData == null ? null : (String)chunkData.get(pos.func_177986_g());
        }
        return name == null ? null : FluidRegistry.getFluid((String)name);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void set(World world, BlockPos pos, @Nullable Fluid fluid) {
        boolean changed;
        if (world == null || pos == null) {
            return;
        }
        String name = fluid == null || fluid == FluidRegistry.WATER ? null : fluid.getName();
        Object object = LOCK;
        synchronized (object) {
            Map<Long, String> chunkData;
            Map<Long, Map<Long, String>> worldData = FFDFluidloggedData.dataFor(world, name != null);
            long chunkKey = FFDFluidloggedData.chunkKey(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4);
            Map<Long, String> map = chunkData = worldData == null ? null : worldData.get(chunkKey);
            if (name == null) {
                boolean bl = changed = chunkData != null && chunkData.remove(pos.func_177986_g()) != null;
                if (chunkData != null && chunkData.isEmpty()) {
                    worldData.remove(chunkKey);
                }
            } else {
                String previous;
                if (chunkData == null) {
                    chunkData = new LinkedHashMap<Long, String>();
                    worldData.put(chunkKey, chunkData);
                }
                changed = !name.equals(previous = chunkData.put(pos.func_177986_g(), name));
            }
        }
        if (!changed) {
            return;
        }
        Chunk chunk = world.func_175726_f(pos);
        chunk.func_76630_e();
        if (!world.field_72995_K) {
            world.func_175664_x(pos);
            FFDNetwork.sendFluidloggedUpdate(world, pos, name);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static Map<Long, String> snapshot(World world, int chunkX, int chunkZ) {
        Object object = LOCK;
        synchronized (object) {
            Map<Long, Map<Long, String>> worldData = FFDFluidloggedData.dataFor(world, false);
            Map<Long, String> chunkData = worldData == null ? null : worldData.get(FFDFluidloggedData.chunkKey(chunkX, chunkZ));
            return chunkData == null ? new LinkedHashMap<Long, String>() : new LinkedHashMap<Long, String>(chunkData);
        }
    }

    @SubscribeEvent
    public static void loadChunkData(ChunkDataEvent.Load event) {
        NBTTagList list = event.getData().func_150295_c(NBT_DATA, 10);
        LinkedHashMap<Long, String> loaded = new LinkedHashMap<Long, String>();
        for (int index = 0; index < list.func_74745_c(); ++index) {
            NBTTagCompound entry = list.func_150305_b(index);
            String fluidName = entry.func_74779_i(NBT_FLUID);
            if (FluidRegistry.getFluid((String)fluidName) == null) continue;
            loaded.put(entry.func_74763_f(NBT_POS), fluidName);
        }
        FFDFluidloggedData.putChunk(event.getWorld(), event.getChunk().field_76635_g, event.getChunk().field_76647_h, loaded);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @SubscribeEvent
    public static void saveChunkData(ChunkDataEvent.Save event) {
        LinkedHashMap<Long, String> stored;
        if (event.getWorld().field_72995_K) {
            return;
        }
        Chunk chunk = event.getChunk();
        Object object = LOCK;
        synchronized (object) {
            Map<Long, String> unloaded = UNLOADED_CHUNK_DATA.get(chunk);
            stored = unloaded == null ? FFDFluidloggedData.snapshot(event.getWorld(), chunk.field_76635_g, chunk.field_76647_h) : new LinkedHashMap<Long, String>(unloaded);
        }
        NBTTagList list = new NBTTagList();
        LinkedHashMap retained = new LinkedHashMap();
        for (Map.Entry entry : stored.entrySet()) {
            BlockPos pos = BlockPos.func_177969_a((long)((Long)entry.getKey()));
            IBlockState state = chunk.func_177435_g(pos);
            if (!WaterloggedBlockApi.isWaterlogged(state) || FluidRegistry.getFluid((String)((String)entry.getValue())) == null) {
                FFDFluidloggedData.removeLocal(event.getWorld(), pos);
                continue;
            }
            NBTTagCompound tag = new NBTTagCompound();
            tag.func_74772_a(NBT_POS, ((Long)entry.getKey()).longValue());
            tag.func_74778_a(NBT_FLUID, (String)entry.getValue());
            list.func_74742_a((NBTBase)tag);
            retained.put(entry.getKey(), entry.getValue());
        }
        if (list.func_74745_c() > 0) {
            event.getData().func_74782_a(NBT_DATA, (NBTBase)list);
        } else {
            event.getData().func_82580_o(NBT_DATA);
        }
        Object object2 = LOCK;
        synchronized (object2) {
            if (UNLOADED_CHUNK_DATA.containsKey(chunk)) {
                UNLOADED_CHUNK_DATA.put(chunk, retained);
            }
        }
    }

    @SubscribeEvent
    public static void watchChunk(ChunkWatchEvent.Watch event) {
        Chunk chunk = event.getChunkInstance();
        if (chunk != null) {
            FFDNetwork.sendFluidloggedChunk(event.getPlayer(), chunk.func_177412_p(), chunk.field_76635_g, chunk.field_76647_h, FFDFluidloggedData.snapshot(chunk.func_177412_p(), chunk.field_76635_g, chunk.field_76647_h));
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @SubscribeEvent
    public static void unloadChunk(ChunkEvent.Unload event) {
        Object object = LOCK;
        synchronized (object) {
            Map<Long, Map<Long, String>> worldData = FFDFluidloggedData.dataFor(event.getWorld(), false);
            if (worldData != null) {
                Map<Long, String> removed = worldData.remove(FFDFluidloggedData.chunkKey(event.getChunk().field_76635_g, event.getChunk().field_76647_h));
                if (!event.getWorld().field_72995_K && removed != null) {
                    UNLOADED_CHUNK_DATA.put(event.getChunk(), removed);
                }
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @SubscribeEvent
    public static void loadChunk(ChunkEvent.Load event) {
        Object object = LOCK;
        synchronized (object) {
            Map<Long, String> retained = UNLOADED_CHUNK_DATA.remove(event.getChunk());
            if (retained != null) {
                FFDFluidloggedData.putChunk(event.getWorld(), event.getChunk().field_76635_g, event.getChunk().field_76647_h, retained);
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
            UNLOADED_CHUNK_DATA.keySet().removeIf(chunk -> chunk.func_177412_p() == event.getWorld());
        }
    }

    public static void receiveChunk(World world, int chunkX, int chunkZ, Map<Long, String> fluids) {
        FFDFluidloggedData.putChunk(world, chunkX, chunkZ, fluids);
        world.func_147458_c(chunkX << 4, -64, chunkZ << 4, (chunkX << 4) + 15, 319, (chunkZ << 4) + 15);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void receiveUpdate(World world, BlockPos pos, @Nullable String fluidName) {
        Fluid fluid = fluidName == null || fluidName.isEmpty() ? null : FluidRegistry.getFluid((String)fluidName);
        Object object = LOCK;
        synchronized (object) {
            Map<Long, String> chunkData;
            Map<Long, Map<Long, String>> worldData = FFDFluidloggedData.dataFor(world, fluid != null);
            long chunkKey = FFDFluidloggedData.chunkKey(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4);
            Map<Long, String> map = chunkData = worldData == null ? null : worldData.get(chunkKey);
            if (fluid == null) {
                if (chunkData != null) {
                    chunkData.remove(pos.func_177986_g());
                    if (chunkData.isEmpty()) {
                        worldData.remove(chunkKey);
                    }
                }
            } else {
                if (chunkData == null) {
                    chunkData = new LinkedHashMap<Long, String>();
                    worldData.put(chunkKey, chunkData);
                }
                chunkData.put(pos.func_177986_g(), fluid.getName());
            }
        }
        world.func_175704_b(pos, pos);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void putChunk(World world, int chunkX, int chunkZ, Map<Long, String> data) {
        Object object = LOCK;
        synchronized (object) {
            Map<Long, Map<Long, String>> worldData = FFDFluidloggedData.dataFor(world, !data.isEmpty());
            if (worldData == null) {
                return;
            }
            long key = FFDFluidloggedData.chunkKey(chunkX, chunkZ);
            if (data.isEmpty()) {
                worldData.remove(key);
            } else {
                worldData.put(key, new LinkedHashMap<Long, String>(data));
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void removeLocal(World world, BlockPos pos) {
        Object object = LOCK;
        synchronized (object) {
            Map<Long, Map<Long, String>> worldData = FFDFluidloggedData.dataFor(world, false);
            if (worldData == null) {
                return;
            }
            long key = FFDFluidloggedData.chunkKey(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4);
            Map<Long, String> chunkData = worldData.get(key);
            if (chunkData != null) {
                chunkData.remove(pos.func_177986_g());
                if (chunkData.isEmpty()) {
                    worldData.remove(key);
                }
            }
        }
    }

    @Nullable
    public static World resolveWorld(IBlockAccess access) {
        if (access instanceof World) {
            return (World)access;
        }
        World clientWorld = FarmerFutureDelight.proxy.getClientWorld();
        return clientWorld != null && clientWorld.field_73011_w != null ? clientWorld : null;
    }

    @Nullable
    private static Map<Long, Map<Long, String>> dataFor(World world, boolean create) {
        Map<Long, Map<Long, String>> data = WORLD_DATA.get(world);
        if (data == null && create) {
            data = new HashMap<Long, Map<Long, String>>();
            WORLD_DATA.put(world, data);
        }
        return data;
    }

    private static long chunkKey(int chunkX, int chunkZ) {
        return (long)chunkX & 0xFFFFFFFFL | (long)chunkZ << 32;
    }
}

