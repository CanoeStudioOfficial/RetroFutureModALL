/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.IntLinkedOpenHashSet
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.network.Packet
 *  net.minecraft.network.play.server.SPacketChunkData
 *  net.minecraft.server.management.PlayerChunkMapEntry
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.world.EnumSkyBlock
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.chunk.storage.ExtendedBlockStorage
 *  net.minecraftforge.event.world.ChunkDataEvent$Load
 *  net.minecraftforge.event.world.ChunkDataEvent$Save
 *  net.minecraftforge.event.world.ChunkEvent$Load
 *  net.minecraftforge.event.world.ChunkEvent$Unload
 *  net.minecraftforge.event.world.ChunkWatchEvent$Watch
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$WorldTickEvent
 */
package xy177.farmersfuturedelight.common.world.nether;

import it.unimi.dsi.fastutil.ints.IntLinkedOpenHashSet;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketChunkData;
import net.minecraft.server.management.PlayerChunkMapEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraftforge.event.world.ChunkDataEvent;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.event.world.ChunkWatchEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import xy177.farmersfuturedelight.common.world.nether.NetherGeneration;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class NetherChunkLighting {
    private static final String VERSION_TAG = "FFDNetherBlockLighting";
    private static final String DEFERRED_TAG = "FFDNetherBlockLightChecks";
    private static final long TICK_BUDGET_NANOS = 4000000L;
    private static final Set<Chunk> INITIALIZED = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
    private static final Map<Chunk, IntLinkedOpenHashSet> DEFERRED = new WeakHashMap<Chunk, IntLinkedOpenHashSet>();
    private static final Map<World, LinkedHashSet<Chunk>> PENDING = new IdentityHashMap<World, LinkedHashSet<Chunk>>();
    private static final ThreadLocal<Work> WORK = ThreadLocal.withInitial(() -> new Work());
    private static final int[] NEIGHBOR_X = new int[]{-1, 1, 0, 0};
    private static final int[] NEIGHBOR_Z = new int[]{0, 0, -1, 1};

    private NetherChunkLighting() {
    }

    public static void initialize(Chunk chunk) {
        NetherChunkLighting.initialize(chunk, false);
    }

    private static void initialize(Chunk chunk, boolean keepSavedLight) {
        Work work = WORK.get();
        work.load(chunk, true, keepSavedLight);
        work.propagate();
        work.store();
        INITIALIZED.add(chunk);
    }

    public static boolean isInitialized(Chunk chunk) {
        return INITIALIZED.contains(chunk);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @SubscribeEvent
    public static void read(ChunkDataEvent.Load event) {
        int[] checks;
        if (event.getWorld().field_72995_K || event.getWorld().field_73011_w.getDimension() != -1 || !NetherGeneration.isModern(event.getWorld())) {
            return;
        }
        if (event.getData().func_74762_e(VERSION_TAG) >= 1) {
            INITIALIZED.add(event.getChunk());
        }
        if ((checks = event.getData().func_74759_k(DEFERRED_TAG)).length != 0) {
            Map<Chunk, IntLinkedOpenHashSet> map = DEFERRED;
            synchronized (map) {
                DEFERRED.put(event.getChunk(), new IntLinkedOpenHashSet(checks));
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @SubscribeEvent
    public static void save(ChunkDataEvent.Save event) {
        if (event.getWorld().field_72995_K || event.getWorld().field_73011_w.getDimension() != -1 || !INITIALIZED.contains(event.getChunk())) {
            return;
        }
        event.getData().func_74768_a(VERSION_TAG, 1);
        Map<Chunk, IntLinkedOpenHashSet> map = DEFERRED;
        synchronized (map) {
            IntLinkedOpenHashSet checks = DEFERRED.get(event.getChunk());
            if (checks != null && !checks.isEmpty()) {
                event.getData().func_74783_a(DEFERRED_TAG, checks.toIntArray());
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @SubscribeEvent
    public static void load(ChunkEvent.Load event) {
        World world = event.getWorld();
        if (!(world instanceof WorldServer) || world.field_73011_w.getDimension() != -1 || !NetherGeneration.isModern(world)) {
            return;
        }
        Chunk chunk = event.getChunk();
        if (!INITIALIZED.contains(chunk)) {
            NetherChunkLighting.initialize(chunk, true);
            chunk.func_76630_e();
        }
        NetherChunkLighting.schedule(chunk);
        NetherChunkLighting.scheduleNeighbors(chunk);
        for (int offsetZ = -1; offsetZ <= 1; ++offsetZ) {
            for (int offsetX = -1; offsetX <= 1; ++offsetX) {
                Chunk nearby = NetherChunkLighting.loaded((WorldServer)world, chunk.field_76635_g + offsetX, chunk.field_76647_h + offsetZ);
                if (nearby == null || nearby == chunk) continue;
                Map<Chunk, IntLinkedOpenHashSet> map = DEFERRED;
                synchronized (map) {
                    if (DEFERRED.containsKey(nearby)) {
                        NetherChunkLighting.schedule(nearby);
                    }
                    continue;
                }
            }
        }
    }

    @SubscribeEvent
    public static void watch(ChunkWatchEvent.Watch event) {
        Chunk chunk = event.getChunkInstance();
        if (chunk == null || chunk.func_177412_p().field_73011_w.getDimension() != -1 || !INITIALIZED.contains(chunk)) {
            return;
        }
        int mask = 0;
        ExtendedBlockStorage[] storage = chunk.func_76587_i();
        block0: for (int index = 0; index < storage.length; ++index) {
            ExtendedBlockStorage section = storage[index];
            if (section == null || !section.func_76663_a()) continue;
            for (byte light : section.func_76661_k().func_177481_a()) {
                if (light == 0) continue;
                mask |= 1 << index;
                continue block0;
            }
        }
        if (mask != 0) {
            event.getPlayer().field_71135_a.func_147359_a((Packet)new SPacketChunkData(chunk, mask));
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void defer(World world, EnumSkyBlock type, BlockPos pos) {
        if (type != EnumSkyBlock.BLOCK || !(world instanceof WorldServer) || world.field_73011_w.getDimension() != -1 || pos.func_177956_o() < 0 || pos.func_177956_o() >= 256 || !NetherGeneration.isModern(world)) {
            return;
        }
        Chunk chunk = NetherChunkLighting.loaded((WorldServer)world, pos.func_177958_n() >> 4, pos.func_177952_p() >> 4);
        if (chunk == null) {
            return;
        }
        int local = pos.func_177956_o() << 8 | (pos.func_177952_p() & 0xF) << 4 | pos.func_177958_n() & 0xF;
        Map<Chunk, IntLinkedOpenHashSet> map = DEFERRED;
        synchronized (map) {
            if (DEFERRED.computeIfAbsent(chunk, key -> new IntLinkedOpenHashSet()).add(local)) {
                chunk.func_76630_e();
            }
        }
    }

    private static Chunk loaded(WorldServer world, int chunkX, int chunkZ) {
        return (Chunk)world.func_72863_F().field_73244_f.get(ChunkPos.func_77272_a((int)chunkX, (int)chunkZ));
    }

    private static boolean neighborsLoaded(WorldServer world, Chunk chunk) {
        for (int offsetZ = -1; offsetZ <= 1; ++offsetZ) {
            for (int offsetX = -1; offsetX <= 1; ++offsetX) {
                Chunk neighbor = NetherChunkLighting.loaded(world, chunk.field_76635_g + offsetX, chunk.field_76647_h + offsetZ);
                if (neighbor != null && !neighbor.func_76621_g()) continue;
                return false;
            }
        }
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void replay(WorldServer world, Chunk chunk, long deadline) {
        Map<Chunk, IntLinkedOpenHashSet> map = DEFERRED;
        synchronized (map) {
            IntLinkedOpenHashSet checks = DEFERRED.get(chunk);
            if (checks == null || !NetherChunkLighting.neighborsLoaded(world, chunk)) {
                return;
            }
            BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
            while (!checks.isEmpty() && System.nanoTime() < deadline) {
                int local = checks.removeFirstInt();
                pos.func_181079_c((chunk.field_76635_g << 4) + (local & 0xF), local >> 8, (chunk.field_76647_h << 4) + (local >> 4 & 0xF));
                if (world.func_180500_c(EnumSkyBlock.BLOCK, (BlockPos)pos)) continue;
                return;
            }
            chunk.func_76630_e();
            if (checks.isEmpty()) {
                DEFERRED.remove(chunk);
            } else {
                NetherChunkLighting.schedule(chunk);
            }
        }
    }

    private static void schedule(Chunk chunk) {
        PENDING.computeIfAbsent(chunk.func_177412_p(), world -> new LinkedHashSet()).add(chunk);
    }

    private static void scheduleNeighbors(Chunk chunk) {
        WorldServer world = (WorldServer)chunk.func_177412_p();
        for (int side = 0; side < 4; ++side) {
            Chunk neighbor = NetherChunkLighting.loaded(world, chunk.field_76635_g + NEIGHBOR_X[side], chunk.field_76647_h + NEIGHBOR_Z[side]);
            if (neighbor == null || !INITIALIZED.contains(neighbor)) continue;
            NetherChunkLighting.schedule(neighbor);
        }
    }

    @SubscribeEvent
    public static void tick(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.world instanceof WorldServer)) {
            return;
        }
        LinkedHashSet<Chunk> pending = PENDING.get(event.world);
        if (pending == null || pending.isEmpty()) {
            return;
        }
        WorldServer world = (WorldServer)event.world;
        long deadline = System.nanoTime() + 4000000L;
        do {
            Iterator iterator = pending.iterator();
            Chunk chunk = (Chunk)iterator.next();
            iterator.remove();
            if (NetherChunkLighting.loaded(world, chunk.field_76635_g, chunk.field_76647_h) != chunk) continue;
            NetherChunkLighting.replay(world, chunk, deadline);
            Work work = WORK.get();
            work.load(chunk, false, true);
            work.seedNeighbors();
            work.propagate();
            int changed = work.store();
            if (changed == 0) continue;
            NetherChunkLighting.scheduleNeighbors(chunk);
            PlayerChunkMapEntry entry = world.func_184164_w().func_187301_b(chunk.field_76635_g, chunk.field_76647_h);
            if (entry == null || !entry.func_187274_e() || entry.getWatchingPlayers().isEmpty()) continue;
            entry.func_187267_a((Packet)new SPacketChunkData(chunk, changed));
        } while (!pending.isEmpty() && System.nanoTime() < deadline);
    }

    @SubscribeEvent
    public static void unload(ChunkEvent.Unload event) {
        if (event.getWorld().field_72995_K) {
            return;
        }
        LinkedHashSet<Chunk> pending = PENDING.get(event.getWorld());
        if (pending != null) {
            pending.remove(event.getChunk());
        }
    }

    @SubscribeEvent
    public static void unload(WorldEvent.Unload event) {
        if (!event.getWorld().field_72995_K) {
            PENDING.remove(event.getWorld());
        }
    }

    private static final class Work {
        private final byte[] light = new byte[65536];
        private final byte[] opacity = new byte[65536];
        private final BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        private int[] queue = new int[65536];
        private int head;
        private int tail;
        private int dirtySections;
        private Chunk chunk;
        private ExtendedBlockStorage[] storage;

        private Work() {
        }

        private void load(Chunk source, boolean seedSources, boolean keepSavedLight) {
            this.chunk = source;
            this.storage = this.chunk.func_76587_i();
            this.tail = 0;
            this.head = 0;
            this.dirtySections = 0;
            Arrays.fill(this.light, (byte)0);
            Arrays.fill(this.opacity, (byte)0);
            for (int sectionIndex = 0; sectionIndex < this.storage.length && sectionIndex < 16; ++sectionIndex) {
                ExtendedBlockStorage section = this.storage[sectionIndex];
                if (section == null) continue;
                int base = sectionIndex << 12;
                if (keepSavedLight) {
                    byte[] stored = section.func_76661_k().func_177481_a();
                    for (int packed = 0; packed < stored.length; ++packed) {
                        this.light[base + packed * 2] = (byte)(stored[packed] & 0xF);
                        this.light[base + packed * 2 + 1] = (byte)((stored[packed] & 0xFF) >> 4);
                    }
                } else {
                    this.dirtySections |= 1 << sectionIndex;
                }
                if (!seedSources || !keepSavedLight && section.func_76663_a()) continue;
                boolean hasBlocks = !section.func_76663_a();
                for (int local = 0; local < 4096; ++local) {
                    int localZ;
                    int localY;
                    int localX;
                    IBlockState state;
                    int index = base + local;
                    if (hasBlocks && (state = section.func_177485_a(localX = local & 0xF, localY = local >> 8, localZ = local >> 4 & 0xF)).func_177230_c() != Blocks.field_150350_a) {
                        this.cursor.func_181079_c((this.chunk.field_76635_g << 4) + localX, index >> 8, (this.chunk.field_76647_h << 4) + localZ);
                        int emission = Math.min(15, state.getLightValue((IBlockAccess)this.chunk.func_177412_p(), (BlockPos)this.cursor));
                        if (emission > this.light[index]) {
                            this.light[index] = (byte)emission;
                            this.dirtySections |= 1 << sectionIndex;
                        }
                    }
                    if (this.light[index] <= 1) continue;
                    this.enqueue(index);
                }
            }
        }

        private void seedNeighbors() {
            WorldServer world = (WorldServer)this.chunk.func_177412_p();
            for (int side = 0; side < 4; ++side) {
                Chunk neighbor = NetherChunkLighting.loaded(world, this.chunk.field_76635_g + NEIGHBOR_X[side], this.chunk.field_76647_h + NEIGHBOR_Z[side]);
                if (neighbor == null) continue;
                ExtendedBlockStorage[] storage = neighbor.func_76587_i();
                for (int sectionIndex = 0; sectionIndex < storage.length && sectionIndex < 16; ++sectionIndex) {
                    ExtendedBlockStorage section = storage[sectionIndex];
                    if (section == null) continue;
                    for (int localY = 0; localY < 16; ++localY) {
                        for (int edge = 0; edge < 16; ++edge) {
                            int neighborX;
                            int localZ;
                            int localX;
                            int n = side == 0 ? 0 : (localX = side == 1 ? 15 : edge);
                            int n2 = side == 2 ? 0 : (localZ = side == 3 ? 15 : edge);
                            int n3 = side == 0 ? 15 : (neighborX = side == 1 ? 0 : edge);
                            int neighborZ = side == 2 ? 15 : (side == 3 ? 0 : edge);
                            this.increase(sectionIndex * 16 + localY << 8 | localZ << 4 | localX, section.func_76674_d(neighborX, localY, neighborZ));
                        }
                    }
                }
            }
        }

        private void enqueue(int index) {
            if (this.tail == this.queue.length) {
                this.queue = Arrays.copyOf(this.queue, this.queue.length * 2);
            }
            this.queue[this.tail++] = index;
        }

        private void increase(int index, int incoming) {
            int value;
            if (incoming <= this.light[index] + 1) {
                return;
            }
            int attenuation = this.opacity[index];
            if (attenuation == 0) {
                int localZ;
                int localX;
                IBlockState state;
                int sectionIndex = index >> 12;
                ExtendedBlockStorage section = sectionIndex < this.storage.length ? this.storage[sectionIndex] : null;
                attenuation = 1;
                if (section != null && !section.func_76663_a() && (state = section.func_177485_a(localX = index & 0xF, index >> 8 & 0xF, localZ = index >> 4 & 0xF)).func_177230_c() != Blocks.field_150350_a) {
                    this.cursor.func_181079_c((this.chunk.field_76635_g << 4) + localX, index >> 8, (this.chunk.field_76647_h << 4) + localZ);
                    attenuation = Math.max(1, Math.min(15, state.getLightOpacity((IBlockAccess)this.chunk.func_177412_p(), (BlockPos)this.cursor)));
                }
                this.opacity[index] = (byte)attenuation;
            }
            if ((value = incoming - attenuation) > this.light[index]) {
                this.light[index] = (byte)value;
                this.dirtySections |= 1 << (index >> 12);
                this.enqueue(index);
            }
        }

        private void propagate() {
            while (this.head < this.tail) {
                int index;
                byte value;
                if ((value = this.light[index = this.queue[this.head++]]) <= 1) continue;
                if ((index & 0xF) != 0) {
                    this.increase(index - 1, value);
                }
                if ((index & 0xF) != 15) {
                    this.increase(index + 1, value);
                }
                if ((index & 0xFF) >= 16) {
                    this.increase(index - 16, value);
                }
                if ((index & 0xFF) < 240) {
                    this.increase(index + 16, value);
                }
                if (index >= 256) {
                    this.increase(index - 256, value);
                }
                if (index >= 65280) continue;
                this.increase(index + 256, value);
            }
        }

        private int store() {
            int changed = 0;
            for (int sectionIndex = 0; sectionIndex < this.storage.length && this.dirtySections != 0; ++sectionIndex) {
                int flag = 1 << sectionIndex;
                if ((this.dirtySections & flag) == 0) continue;
                this.dirtySections &= ~flag;
                ExtendedBlockStorage section = this.storage[sectionIndex];
                if (section == null) {
                    this.storage[sectionIndex] = section = new ExtendedBlockStorage(sectionIndex * 16, false);
                }
                byte[] stored = section.func_76661_k().func_177481_a();
                int base = sectionIndex << 12;
                for (int packed = 0; packed < stored.length; ++packed) {
                    byte value = (byte)(this.light[base + packed * 2] | this.light[base + packed * 2 + 1] << 4);
                    if (stored[packed] == value) continue;
                    stored[packed] = value;
                    changed |= flag;
                }
            }
            if (changed != 0) {
                this.chunk.func_76630_e();
            }
            this.chunk = null;
            this.storage = null;
            return changed;
        }
    }
}

