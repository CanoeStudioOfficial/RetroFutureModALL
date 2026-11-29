/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.nbt.NBTUtil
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
 *  net.minecraftforge.fluids.BlockFluidBase
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$WorldTickEvent
 */
package xy177.farmersfuturedelight.common.fluid;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.event.world.ChunkDataEvent;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.event.world.ChunkWatchEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fluids.BlockFluidBase;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.block.WaterloggedPlantFluid;
import xy177.farmersfuturedelight.common.fluid.FFDFluidMigration;
import xy177.farmersfuturedelight.common.fluid.FFDFluidloggedData;
import xy177.farmersfuturedelight.common.network.FFDNetwork;

public final class FFDStoredFluidStates {
    public static final String TAG = "FFDContainedStates";
    private static final Map<World, Map<Long, Map<Long, NBTTagCompound>>> DATA = new WeakHashMap<World, Map<Long, Map<Long, NBTTagCompound>>>();
    private static final Map<Chunk, Map<Long, NBTTagCompound>> UNLOADED = new WeakHashMap<Chunk, Map<Long, NBTTagCompound>>();
    private static final Map<World, Set<Long>> DIRTY = new WeakHashMap<World, Set<Long>>();
    private static final Set<Block> RENDER_HOSTS = Collections.newSetFromMap(new ConcurrentHashMap());
    private static volatile boolean storedEntriesInitialized;

    private FFDStoredFluidStates() {
    }

    private static long key(int x, int z) {
        return (long)x & 0xFFFFFFFFL | (long)z << 32;
    }

    @Nullable
    public static IBlockState get(IBlockAccess access, BlockPos pos) {
        return storedEntriesInitialized ? FFDStoredFluidStates.getStoredState(access, pos) : null;
    }

    @Nullable
    private static synchronized IBlockState getStoredState(IBlockAccess access, BlockPos pos) {
        NBTTagCompound entry;
        World world = FFDFluidloggedData.resolveWorld(access);
        if (world == null) {
            return null;
        }
        Map<Long, Map<Long, NBTTagCompound>> chunks = DATA.get(world);
        Map<Long, NBTTagCompound> data = chunks == null ? null : chunks.get(FFDStoredFluidStates.key(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4));
        NBTTagCompound nBTTagCompound = entry = data == null ? null : (NBTTagCompound)data.get(pos.func_177986_g());
        if (entry == null || !entry.func_74779_i("Host").equals(String.valueOf(access.func_180495_p(pos).func_177230_c().getRegistryName()))) {
            return null;
        }
        try {
            IBlockState fluid = NBTUtil.func_190008_d((NBTTagCompound)entry.func_74775_l("State"));
            return WaterloggedBlockApi.getFluidForBlock(fluid.func_177230_c()) == null ? Blocks.field_150350_a.func_176223_P() : fluid;
        }
        catch (RuntimeException invalid) {
            return Blocks.field_150350_a.func_176223_P();
        }
    }

    public static boolean has(IBlockAccess access, BlockPos pos) {
        return FFDStoredFluidStates.get(access, pos) != null;
    }

    public static int level(IBlockAccess access, BlockPos pos) {
        IBlockState state = FFDStoredFluidStates.get(access, pos);
        if (state == null) {
            return 0;
        }
        if (state.func_177227_a().contains(BlockLiquid.field_176367_b)) {
            return (Integer)state.func_177229_b((IProperty)BlockLiquid.field_176367_b);
        }
        if (state.func_177227_a().contains(BlockFluidBase.LEVEL)) {
            return (Integer)state.func_177229_b((IProperty)BlockFluidBase.LEVEL);
        }
        return state.func_177230_c().func_176201_c(state);
    }

    public static IBlockState changed(IBlockState old, Chunk chunk, BlockPos pos, IBlockState next) {
        if (old != null && (old.func_177230_c() != next.func_177230_c() || WaterloggedBlockApi.isWaterlogged(old) && !WaterloggedBlockApi.isWaterlogged(next))) {
            FFDStoredFluidStates.remove(chunk.func_177412_p(), pos);
            if (!chunk.func_177412_p().field_72995_K) {
                FFDFluidMigration.hostChanged(chunk, pos);
            }
        }
        if (old != null && !chunk.func_177412_p().field_72995_K && WaterloggedBlockApi.getFluidForBlock(old.func_177230_c()) != null && WaterloggedPlantFluid.isSourceFluid(old) && FFDConfig.isAdditionalWaterloggingBlock(next.func_177230_c()) && FFDConfig.isFluidAllowed(WaterloggedBlockApi.getFluidForBlock(old.func_177230_c()))) {
            FFDStoredFluidStates.put(chunk, pos, old);
            FFDStoredFluidStates.sync(chunk.func_177412_p(), pos);
            chunk.func_177412_p().func_175684_a(pos, next.func_177230_c(), WaterloggedBlockApi.fluidTickRate(chunk.func_177412_p(), WaterloggedBlockApi.getFluidForBlock(old.func_177230_c())));
        }
        return old;
    }

    public static boolean mayContain(Block block) {
        return RENDER_HOSTS.contains(block) || FFDConfig.isAdditionalWaterloggingBlock(block);
    }

    public static synchronized void put(Chunk chunk, BlockPos pos, IBlockState fluid) {
        storedEntriesInitialized = true;
        NBTTagCompound entry = new NBTTagCompound();
        entry.func_74772_a("Pos", pos.func_177986_g());
        Block host = chunk.func_177435_g(pos).func_177230_c();
        entry.func_74778_a("Host", String.valueOf(host.getRegistryName()));
        entry.func_74782_a("State", (NBTBase)NBTUtil.func_190009_a((NBTTagCompound)new NBTTagCompound(), (IBlockState)fluid));
        DATA.computeIfAbsent(chunk.func_177412_p(), ignored -> new HashMap()).computeIfAbsent(FFDStoredFluidStates.key(chunk.field_76635_g, chunk.field_76647_h), ignored -> new LinkedHashMap()).put(pos.func_177986_g(), entry);
        RENDER_HOSTS.add(host);
        chunk.func_76630_e();
    }

    public static void set(World world, BlockPos pos, IBlockState fluid) {
        FFDStoredFluidStates.put(world.func_175726_f(pos), pos, fluid);
        FFDStoredFluidStates.sync(world, pos);
    }

    public static synchronized void remove(World world, BlockPos pos) {
        Map<Long, NBTTagCompound> data;
        Map<Long, Map<Long, NBTTagCompound>> chunks = DATA.get(world);
        Map<Long, NBTTagCompound> map = data = chunks == null ? null : chunks.get(FFDStoredFluidStates.key(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4));
        if (data != null && data.remove(pos.func_177986_g()) != null && world.func_175667_e(pos)) {
            world.func_175726_f(pos).func_76630_e();
            FFDStoredFluidStates.sync(world, pos);
        }
    }

    public static synchronized void sync(World world, BlockPos pos) {
        if (!world.field_72995_K) {
            DIRTY.computeIfAbsent(world, ignored -> new HashSet()).add(FFDStoredFluidStates.key(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4));
            world.func_175664_x(pos);
        } else {
            world.func_175704_b(pos, pos);
        }
    }

    @SubscribeEvent
    public static synchronized void flush(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.world.field_72995_K) {
            return;
        }
        Set<Long> dirty = DIRTY.remove(event.world);
        if (dirty != null) {
            for (long key : dirty) {
                FFDNetwork.sendStoredFluidChunk(event.world, (int)key, (int)(key >> 32), FFDStoredFluidStates.snapshot(event.world, (int)key, (int)(key >> 32)));
            }
        }
    }

    public static synchronized NBTTagCompound snapshot(World world, int x, int z) {
        Map<Long, Map<Long, NBTTagCompound>> chunks = DATA.get(world);
        return FFDStoredFluidStates.encode(chunks == null ? null : chunks.get(FFDStoredFluidStates.key(x, z)));
    }

    private static NBTTagCompound encode(Map<Long, NBTTagCompound> entries) {
        NBTTagList list = new NBTTagList();
        if (entries != null) {
            for (NBTTagCompound entry : entries.values()) {
                list.func_74742_a((NBTBase)entry.func_74737_b());
            }
        }
        NBTTagCompound result = new NBTTagCompound();
        result.func_74782_a("Entries", (NBTBase)list);
        return result;
    }

    private static synchronized void read(World world, int x, int z, NBTTagCompound root, boolean replace) {
        Map chunks = DATA.computeIfAbsent(world, ignored -> new HashMap());
        LinkedHashMap<Long, NBTTagCompound> entries = replace ? new LinkedHashMap<Long, NBTTagCompound>() : (Map)chunks.getOrDefault(FFDStoredFluidStates.key(x, z), new LinkedHashMap());
        NBTTagList list = root.func_150295_c("Entries", 10);
        if (list.func_74745_c() > 0) {
            storedEntriesInitialized = true;
        }
        for (int i = 0; i < list.func_74745_c(); ++i) {
            NBTTagCompound entry = list.func_150305_b(i);
            BlockPos pos = BlockPos.func_177969_a((long)entry.func_74763_f("Pos"));
            if (pos.func_177958_n() >> 4 != x || pos.func_177952_p() >> 4 != z) continue;
            entries.put(pos.func_177986_g(), entry.func_74737_b());
            Block block = Block.func_149684_b((String)entry.func_74779_i("Host"));
            if (block == null) continue;
            RENDER_HOSTS.add(block);
        }
        chunks.put(FFDStoredFluidStates.key(x, z), entries);
    }

    public static void receive(World world, int x, int z, NBTTagCompound root, boolean replace) {
        if (root.func_150297_b("Policy", 10)) {
            FFDConfig.receiveFluidPolicy(world, root.func_74775_l("Policy"));
        }
        if (!root.func_150297_b("Entries", 9)) {
            return;
        }
        FFDStoredFluidStates.read(world, x, z, root, replace);
        world.func_147458_c(x << 4, -64, z << 4, (x << 4) + 15, 319, (z << 4) + 15);
    }

    @SubscribeEvent
    public static void load(ChunkDataEvent.Load event) {
        FFDStoredFluidStates.read(event.getWorld(), event.getChunk().field_76635_g, event.getChunk().field_76647_h, event.getData().func_74775_l(TAG), true);
        FFDFluidMigration.load(event);
    }

    @SubscribeEvent
    public static synchronized void save(ChunkDataEvent.Save event) {
        if (event.getWorld().field_72995_K) {
            return;
        }
        Chunk chunk = event.getChunk();
        NBTTagCompound root = UNLOADED.containsKey(chunk) ? FFDStoredFluidStates.encode(UNLOADED.get(chunk)) : FFDStoredFluidStates.snapshot(event.getWorld(), chunk.field_76635_g, chunk.field_76647_h);
        event.getData().func_74782_a(TAG, (NBTBase)root);
        FFDFluidMigration.save(event);
    }

    @SubscribeEvent
    public static void watch(ChunkWatchEvent.Watch event) {
        Chunk chunk = event.getChunkInstance();
        if (chunk != null) {
            FFDNetwork.sendStoredFluidChunk(event.getPlayer(), chunk.field_76635_g, chunk.field_76647_h, FFDStoredFluidStates.snapshot(chunk.func_177412_p(), chunk.field_76635_g, chunk.field_76647_h));
        }
    }

    @SubscribeEvent
    public static synchronized void unload(ChunkEvent.Unload event) {
        Map<Long, NBTTagCompound> entries;
        Map<Long, Map<Long, NBTTagCompound>> chunks = DATA.get(event.getWorld());
        if (chunks != null && (entries = chunks.remove(FFDStoredFluidStates.key(event.getChunk().field_76635_g, event.getChunk().field_76647_h))) != null && !event.getWorld().field_72995_K) {
            UNLOADED.put(event.getChunk(), entries);
        }
    }

    @SubscribeEvent
    public static synchronized void reload(ChunkEvent.Load event) {
        Map<Long, NBTTagCompound> entries = UNLOADED.remove(event.getChunk());
        if (entries != null) {
            DATA.computeIfAbsent(event.getWorld(), ignored -> new HashMap()).put(FFDStoredFluidStates.key(event.getChunk().field_76635_g, event.getChunk().field_76647_h), entries);
        }
        if (!event.getWorld().field_72995_K) {
            Map<Long, NBTTagCompound> loaded;
            Map<Long, Map<Long, NBTTagCompound>> chunks = DATA.get(event.getWorld());
            Map<Long, NBTTagCompound> map = loaded = chunks == null ? null : chunks.get(FFDStoredFluidStates.key(event.getChunk().field_76635_g, event.getChunk().field_76647_h));
            if (loaded != null) {
                Iterator iterator = loaded.keySet().iterator();
                while (iterator.hasNext()) {
                    long packed = (Long)iterator.next();
                    BlockPos pos = BlockPos.func_177969_a((long)packed);
                    event.getWorld().func_175684_a(pos, event.getChunk().func_177435_g(pos).func_177230_c(), 5);
                }
            }
        }
        FFDFluidMigration.queue(event.getChunk());
    }

    @SubscribeEvent
    public static synchronized void unloadWorld(WorldEvent.Unload event) {
        DATA.remove(event.getWorld());
        DIRTY.remove(event.getWorld());
        UNLOADED.keySet().removeIf(chunk -> chunk.func_177412_p() == event.getWorld());
        FFDFluidMigration.unload(event.getWorld());
    }
}

