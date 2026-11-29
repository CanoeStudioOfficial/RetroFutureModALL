/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.gen.structure.MapGenStronghold
 *  net.minecraft.world.gen.structure.StructureStart
 */
package xy177.farmersfuturedelight.common.world.modern;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.structure.MapGenStronghold;
import net.minecraft.world.gen.structure.StructureStart;
import xy177.farmersfuturedelight.common.world.biome.FFDModernBiomeProvider;
import xy177.farmersfuturedelight.common.world.modern.ModernGenerationLifecycle;

public final class ModernStructurePreparation {
    private static final Map<World, Map<MapGenStronghold, Preparation>> PREPARATIONS = new IdentityHashMap<World, Map<MapGenStronghold, Preparation>>();

    private ModernStructurePreparation() {
    }

    public static boolean skipStronghold(MapGenStronghold generator, World world, boolean initialized, double spacing, int count, int spread, int chunkX, int chunkZ) {
        Map preparations;
        boolean skip;
        if (initialized || world == null || generator.getClass() != MapGenStronghold.class || !ModernGenerationLifecycle.isActive(world) || spacing > 1024.0) {
            return false;
        }
        double minimumRadius = spacing * 2.75 - 12.0;
        boolean bl = skip = minimumRadius > 0.0 && (double)chunkX * (double)chunkX + (double)chunkZ * (double)chunkZ < minimumRadius * minimumRadius;
        if (skip && count <= 4096 && world.func_72959_q() instanceof FFDModernBiomeProvider && !(preparations = PREPARATIONS.computeIfAbsent(world, ignored -> new IdentityHashMap())).containsKey(generator)) {
            preparations.put(generator, new Preparation(world, generator, spacing, count, spread));
        }
        return skip;
    }

    public static boolean applyPositions(MapGenStronghold generator, World world, ChunkPos[] coordinates, Map<Long, StructureStart> existing, double spacing, int spread) {
        Preparation preparation;
        Map<MapGenStronghold, Preparation> preparations = PREPARATIONS.get(world);
        Preparation preparation2 = preparation = preparations == null ? null : preparations.remove(generator);
        if (preparation == null) {
            return false;
        }
        if (!preparation.positions.isDone() || preparation.positions.isCancelled() || spacing != preparation.spacing || spread != preparation.spread || coordinates.length != preparation.count || !generator.field_151546_e.equals(preparation.allowed)) {
            preparation.positions.cancel(true);
            return false;
        }
        try {
            ChunkPos[] prepared = (ChunkPos[])preparation.positions.get();
            int index = 0;
            for (StructureStart start : existing.values()) {
                if (index >= coordinates.length) continue;
                coordinates[index++] = new ChunkPos(start.func_143019_e(), start.func_143018_f());
            }
            if (existing.size() < coordinates.length) {
                System.arraycopy(prepared, existing.size(), coordinates, existing.size(), coordinates.length - existing.size());
            }
            return true;
        }
        catch (InterruptedException failure) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted stronghold preparation", failure);
        }
        catch (ExecutionException failure) {
            throw new IllegalStateException("Stronghold preparation failed", failure.getCause());
        }
    }

    public static void close(World world) {
        Map<MapGenStronghold, Preparation> preparations = PREPARATIONS.remove(world);
        if (preparations != null) {
            for (Preparation preparation : preparations.values()) {
                preparation.positions.cancel(true);
            }
        }
    }

    private static final class Preparation {
        private final double spacing;
        private final int count;
        private final int spread;
        private final List<Biome> allowed;
        private final FutureTask<ChunkPos[]> positions;

        private Preparation(World world, MapGenStronghold generator, double spacing, int count, int spread) {
            this.spacing = spacing;
            this.count = count;
            this.spread = spread;
            this.allowed = new ArrayList<Biome>(generator.field_151546_e);
            FFDModernBiomeProvider provider = FFDModernBiomeProvider.snapshot(world);
            long seed = world.func_72905_C();
            this.positions = new FutureTask<ChunkPos[]>(() -> this.calculate(provider, seed));
            Thread worker = new Thread(this.positions, "FFD-Stronghold-Preparation");
            worker.setDaemon(true);
            worker.start();
        }

        private ChunkPos[] calculate(FFDModernBiomeProvider provider, long seed) {
            ChunkPos[] coordinates = new ChunkPos[this.count];
            Random random = new Random(seed);
            double angle = random.nextDouble() * Math.PI * 2.0;
            int ring = 0;
            int inRing = 0;
            int ringSpread = this.spread;
            for (int index = 0; index < this.count; ++index) {
                int chunkZ;
                if (Thread.currentThread().isInterrupted()) {
                    throw new CancellationException();
                }
                double radius = 4.0 * this.spacing + this.spacing * (double)ring * 6.0 + (random.nextDouble() - 0.5) * this.spacing * 2.5;
                int chunkX = (int)Math.round(Math.cos(angle) * radius);
                BlockPos position = provider.func_180630_a((chunkX << 4) + 8, ((chunkZ = (int)Math.round(Math.sin(angle) * radius)) << 4) + 8, 112, this.allowed, random);
                if (position != null) {
                    chunkX = position.func_177958_n() >> 4;
                    chunkZ = position.func_177952_p() >> 4;
                }
                coordinates[index] = new ChunkPos(chunkX, chunkZ);
                angle += Math.PI * 2 / (double)ringSpread;
                if (++inRing != ringSpread) continue;
                inRing = 0;
                ringSpread += 2 * ringSpread / (++ring + 1);
                ringSpread = Math.min(ringSpread, this.count - index);
                angle += random.nextDouble() * Math.PI * 2.0;
            }
            return coordinates;
        }
    }
}

