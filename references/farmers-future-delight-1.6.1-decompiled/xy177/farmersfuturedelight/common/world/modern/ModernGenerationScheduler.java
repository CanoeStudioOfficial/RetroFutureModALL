/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.init.Biomes
 */
package xy177.farmersfuturedelight.common.world.modern;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BiFunction;
import net.minecraft.init.Biomes;
import xy177.farmersfuturedelight.common.world.modern.ModernGenerationCache;
import xy177.farmersfuturedelight.common.world.modern.ModernGenerationInput;
import xy177.farmersfuturedelight.common.world.modern.ModernGenerationSettings;
import xy177.farmersfuturedelight.common.world.modern.ModernNoiseContext;
import xy177.farmersfuturedelight.common.world.modern.ModernProtoChunk;
import xy177.farmersfuturedelight.common.world.modern.ModernTerrainProfiler;
import xy177.farmersfuturedelight.common.worldgen.FFDModernStoneProvider;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureBeard;

public final class ModernGenerationScheduler
implements AutoCloseable {
    private final ModernGenerationSettings settings;
    private final BiFunction<Integer, Integer, ModernGenerationInput> inputs;
    private final long seed;
    private final boolean skylight;
    private final Thread owner = Thread.currentThread();
    private final ModernGenerationCache cache = new ModernGenerationCache();
    private final ModernNoiseContext synchronousContext;
    private final ThreadLocal<ModernNoiseContext> contexts;
    private final ThreadPoolExecutor executor;
    private final Map<Long, Task> tasks = new LinkedHashMap<Long, Task>(32, 0.75f, true);
    private final Map<Long, Boolean> consumed = new LinkedHashMap<Long, Boolean>(4096, 0.75f, true){

        @Override
        protected boolean removeEldestEntry(Map.Entry<Long, Boolean> eldest) {
            return this.size() > 4096;
        }
    };
    private final AtomicLong completed = new AtomicLong();
    private final AtomicLong calculationNanos = new AtomicLong();
    private final AtomicLong calculationCpuNanos = new AtomicLong();
    private final AtomicLong baseNanos = new AtomicLong();
    private final ThreadMXBean threadMetrics = ManagementFactory.getThreadMXBean();
    private long requests;
    private long reused;
    private long waitNanos;
    private long inputNanos;
    private long sequence;
    private int peakPending;
    private boolean closed;
    private int previousX;
    private int previousZ;
    private boolean hasPrevious;
    private int focusX;
    private int focusZ;
    private long playerDeadline = Long.MAX_VALUE;
    private int explicitGenerationDepth;

    public ModernGenerationScheduler(long seed, boolean skylight, FFDModernStoneProvider stones, ModernGenerationSettings settings) {
        this(seed, skylight, stones, settings, null);
    }

    public ModernGenerationScheduler(long seed, boolean skylight, FFDModernStoneProvider stones, ModernGenerationSettings settings, BiFunction<Integer, Integer, ModernGenerationInput> inputs) {
        this(seed, skylight, stones, settings, inputs, false);
    }

    public static ModernGenerationScheduler deepCaves(long seed, FFDModernStoneProvider stones, BiFunction<Integer, Integer, FFDStructureBeard> terrain) {
        return new ModernGenerationScheduler(seed, false, stones, ModernGenerationSettings.deepCavesDefaults(), (chunkX, chunkZ) -> new ModernGenerationInput((int)chunkX, (int)chunkZ, Biomes.field_76772_c, (FFDStructureBeard)terrain.apply((Integer)chunkX, (Integer)chunkZ)), true);
    }

    private ModernGenerationScheduler(long seed, boolean skylight, FFDModernStoneProvider stones, ModernGenerationSettings settings, BiFunction<Integer, Integer, ModernGenerationInput> inputs, boolean deepCaves) {
        this.seed = seed;
        this.inputs = inputs;
        this.skylight = skylight;
        this.settings = settings;
        this.synchronousContext = settings.workers == 0 ? new ModernNoiseContext(seed, stones, this.cache, deepCaves) : null;
        this.contexts = ThreadLocal.withInitial(() -> new ModernNoiseContext(seed, stones, this.cache, deepCaves));
        if (settings.workers == 0) {
            this.executor = null;
        } else {
            AtomicInteger threadNumber = new AtomicInteger();
            this.executor = new ThreadPoolExecutor(settings.workers, settings.workers, 30L, TimeUnit.SECONDS, new PriorityBlockingQueue(), runnable -> {
                Thread thread = new Thread(runnable, "FFD-Worldgen-" + threadNumber.incrementAndGet());
                thread.setDaemon(true);
                return thread;
            }){

                @Override
                protected void terminated() {
                    ModernGenerationScheduler.this.cache.clear();
                    super.terminated();
                }
            };
            this.executor.allowCoreThreadTimeOut(true);
        }
    }

    public ModernProtoChunk take(int chunkX, int chunkZ) {
        this.checkOwner();
        ++this.requests;
        long key = ModernGenerationScheduler.key(chunkX, chunkZ);
        Task task = this.tasks.get(key);
        if (task != null) {
            ++this.reused;
            if (!task.started && this.executor != null && this.executor.remove(task)) {
                task.priority = 0;
                this.executor.execute(task);
            }
        } else {
            this.makeRoom();
            task = this.createTask(chunkX, chunkZ, 0);
            this.tasks.put(key, task);
            this.peakPending = Math.max(this.peakPending, this.tasks.size());
            if (this.executor == null) {
                task.run();
            } else {
                this.executor.execute(task);
            }
        }
        long start = System.nanoTime();
        try {
            ModernProtoChunk result = (ModernProtoChunk)task.get();
            this.consumed.put(key, Boolean.TRUE);
            ModernProtoChunk modernProtoChunk = result;
            return modernProtoChunk;
        }
        catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted awaiting modern chunk " + chunkX + "," + chunkZ, exception);
        }
        catch (CancellationException | ExecutionException exception) {
            throw new IllegalStateException("Modern generation failed at " + chunkX + "," + chunkZ + " seed=" + this.seed, exception instanceof ExecutionException ? exception.getCause() : exception);
        }
        finally {
            this.waitNanos += System.nanoTime() - start;
            this.tasks.remove(key);
        }
    }

    public void beginPlayerTick() {
        this.checkOwner();
        this.playerDeadline = System.nanoTime() + 15000000L;
    }

    public boolean canPreparePlayerChunk() {
        this.checkOwner();
        return System.nanoTime() < this.playerDeadline;
    }

    void beginExplicitGeneration() {
        this.checkOwner();
        ++this.explicitGenerationDepth;
    }

    void endExplicitGeneration() {
        this.checkOwner();
        --this.explicitGenerationDepth;
    }

    public boolean requestReady(int chunkX, int chunkZ) {
        this.checkOwner();
        if (this.executor == null) {
            return true;
        }
        long key = ModernGenerationScheduler.key(chunkX, chunkZ);
        Task task = this.tasks.get(key);
        if (task == null) {
            if (this.tasks.size() >= this.settings.capacity) {
                Iterator<Task> iterator = this.tasks.values().iterator();
                boolean reserved = false;
                while (iterator.hasNext()) {
                    Task candidate = iterator.next();
                    if (candidate.priority == 0 || !candidate.isDone() && candidate.started) continue;
                    candidate.cancel(false);
                    this.executor.remove(candidate);
                    iterator.remove();
                    reserved = true;
                    break;
                }
                if (!reserved) {
                    return false;
                }
            }
            task = this.createTask(chunkX, chunkZ, 0);
            this.tasks.put(key, task);
            this.peakPending = Math.max(this.peakPending, this.tasks.size());
            this.executor.execute(task);
        } else if (task.priority != 0) {
            if (!task.started && this.executor.remove(task)) {
                task.priority = 0;
                this.executor.execute(task);
            } else {
                task.priority = 0;
            }
        }
        return task.isDone();
    }

    public void prefetch(int chunkX, int chunkZ) {
        this.checkOwner();
        if (this.executor == null || this.explicitGenerationDepth != 0) {
            return;
        }
        this.focusX = chunkX;
        this.focusZ = chunkZ;
        int directionX = 0;
        int directionZ = 1;
        if (this.hasPrevious && Math.abs((long)chunkX - (long)this.previousX) + Math.abs((long)chunkZ - (long)this.previousZ) == 1L) {
            directionX = chunkX - this.previousX;
            directionZ = chunkZ - this.previousZ;
        }
        this.previousX = chunkX;
        this.previousZ = chunkZ;
        this.hasPrevious = true;
        int sideX = directionZ == 0 ? 0 : 1;
        int sideZ = directionX == 0 ? 0 : 1;
        int offered = 0;
        for (int distance = 1; distance <= this.settings.lookahead && offered < this.settings.lookahead; ++distance) {
            if (this.offer(chunkX + directionX * distance, chunkZ + directionZ * distance)) {
                ++offered;
            }
            if (offered < this.settings.lookahead && distance == 1 && this.offer(chunkX + sideX, chunkZ + sideZ)) {
                ++offered;
            }
            if (offered >= this.settings.lookahead || !this.offer(chunkX + directionX * distance + sideX, chunkZ + directionZ * distance + sideZ)) continue;
            ++offered;
        }
    }

    private boolean offer(int chunkX, int chunkZ) {
        long key = ModernGenerationScheduler.key(chunkX, chunkZ);
        if (this.tasks.containsKey(key) || this.consumed.containsKey(key)) {
            return false;
        }
        if (this.tasks.size() >= this.settings.capacity) {
            long distance = this.distance(chunkX, chunkZ);
            FutureTask farthest = null;
            long farthestKey = 0L;
            for (Map.Entry<Long, Task> entry : this.tasks.entrySet()) {
                Task candidate = entry.getValue();
                long candidateDistance = this.distance(candidate.chunkX, candidate.chunkZ);
                if (candidate.priority == 0 || candidateDistance <= distance || !candidate.isDone() && candidate.started) continue;
                farthest = candidate;
                farthestKey = entry.getKey();
                distance = candidateDistance;
            }
            if (farthest == null) {
                return false;
            }
            farthest.cancel(false);
            this.executor.remove(farthest);
            this.tasks.remove(farthestKey);
        }
        Task task = this.createTask(chunkX, chunkZ, 1);
        this.tasks.put(key, task);
        this.peakPending = Math.max(this.peakPending, this.tasks.size());
        this.executor.execute(task);
        return true;
    }

    private long distance(int chunkX, int chunkZ) {
        return Math.abs((long)chunkX - (long)this.focusX) + Math.abs((long)chunkZ - (long)this.focusZ);
    }

    private void makeRoom() {
        if (this.tasks.size() < this.settings.capacity) {
            return;
        }
        Iterator<Task> iterator = this.tasks.values().iterator();
        while (iterator.hasNext()) {
            Task candidate = iterator.next();
            if (!candidate.isDone() && candidate.started) continue;
            candidate.cancel(false);
            if (this.executor != null) {
                this.executor.remove(candidate);
            }
            iterator.remove();
            return;
        }
        throw new IllegalStateException("Modern generation capacity exhausted by running tasks");
    }

    public Map<String, Long> statistics() {
        this.checkOwner();
        LinkedHashMap<String, Long> result = new LinkedHashMap<String, Long>();
        result.put("requests", this.requests);
        result.put("reused", this.reused);
        result.put("completed", this.completed.get());
        result.put("calculationNanos", this.calculationNanos.get());
        result.put("calculationCpuNanos", this.calculationCpuNanos.get());
        result.put("baseNanos", this.baseNanos.get());
        result.put("inputNanos", this.inputNanos);
        result.put("waitNanos", this.waitNanos);
        result.put("pending", Long.valueOf(this.tasks.size()));
        result.put("peakPending", Long.valueOf(this.peakPending));
        result.put("workers", Long.valueOf(this.settings.workers));
        this.cache.statistics(result);
        result.putAll(ModernTerrainProfiler.snapshot());
        return result;
    }

    @Override
    public void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        for (Task task : this.tasks.values()) {
            task.cancel(true);
        }
        this.tasks.clear();
        this.consumed.clear();
        if (this.executor != null) {
            this.executor.shutdownNow();
        } else {
            this.cache.clear();
        }
        this.contexts.remove();
    }

    private void checkOwner() {
        if (this.closed) {
            throw new IllegalStateException("Modern generation scheduler is closed");
        }
        if (Thread.currentThread() != this.owner) {
            throw new IllegalStateException("Modern generation requests require the world thread");
        }
    }

    private static long key(int chunkX, int chunkZ) {
        return (long)chunkX << 32 ^ (long)chunkZ & 0xFFFFFFFFL;
    }

    private Task createTask(int chunkX, int chunkZ, int priority) {
        long inputStart = System.nanoTime();
        ModernGenerationInput input = this.inputs == null ? null : this.inputs.apply(chunkX, chunkZ);
        this.inputNanos += System.nanoTime() - inputStart;
        return new Task(() -> {
            long start = System.nanoTime();
            long cpuStart = this.threadMetrics.isCurrentThreadCpuTimeSupported() && this.threadMetrics.isThreadCpuTimeEnabled() ? this.threadMetrics.getCurrentThreadCpuTime() : -1L;
            ModernNoiseContext context = this.executor == null ? this.synchronousContext : this.contexts.get();
            FFDStructureBeard terrain = input == null ? FFDStructureBeard.EMPTY : input.structureTerrain;
            ModernProtoChunk result = ModernProtoChunk.generate(context, chunkX, chunkZ, this.skylight, terrain);
            this.baseNanos.addAndGet(System.nanoTime() - start);
            if (input != null) {
                context.finish(result, input, this.skylight);
            }
            this.calculationNanos.addAndGet(System.nanoTime() - start);
            if (cpuStart >= 0L) {
                this.calculationCpuNanos.addAndGet(this.threadMetrics.getCurrentThreadCpuTime() - cpuStart);
            }
            this.completed.incrementAndGet();
            return result;
        }, priority, this.sequence++, chunkX, chunkZ);
    }

    private static final class Task
    extends FutureTask<ModernProtoChunk>
    implements Comparable<Task> {
        private final long order;
        private final int chunkX;
        private final int chunkZ;
        private int priority;
        private volatile boolean started;

        private Task(Callable<ModernProtoChunk> action, int priority, long order, int chunkX, int chunkZ) {
            super(action);
            this.priority = priority;
            this.order = order;
            this.chunkX = chunkX;
            this.chunkZ = chunkZ;
        }

        @Override
        public void run() {
            this.started = true;
            super.run();
        }

        @Override
        public int compareTo(Task other) {
            int comparison = Integer.compare(this.priority, other.priority);
            return comparison == 0 ? Long.compare(this.order, other.order) : comparison;
        }
    }
}

