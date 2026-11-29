/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 */
package xy177.farmersfuturedelight.common.world.terrain;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.IntBinaryOperator;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import xy177.farmersfuturedelight.common.world.noise.FFDXoroshiroRandom;
import xy177.farmersfuturedelight.common.world.terrain.FFDModernWorldgenData;
import xy177.farmersfuturedelight.common.world.terrain.FFDNoiseRouter;

public final class FFDModernAquifer {
    private static final int WAY_BELOW_MIN_Y = -4064;
    private static final double FLOWING_UPDATE_SIMILARITY = FFDModernAquifer.similarity(100, 144);
    private static final int[][] SURFACE_OFFSETS = new int[][]{{0, 0}, {-2, -1}, {-1, -1}, {0, -1}, {1, -1}, {-3, 0}, {-2, 0}, {-1, 0}, {1, 0}, {-2, 1}, {-1, 1}, {0, 1}, {1, 1}};
    private final FFDModernWorldgenData data;
    private final IntBinaryOperator surfaceSampler;
    private final FFDNoiseRouter router;
    private final FFDXoroshiroRandom.PositionalFactory randomFactory;
    private final FluidStatus[] statusCache;
    private final int[] locationX;
    private final int[] locationY;
    private final int[] locationZ;
    private final boolean[] locationInitialized;
    private final int[] distances = new int[4];
    private final int[] closest = new int[4];
    private final double[] barrierNoise = new double[1];
    private final Map<Long, Integer> preliminarySurfaceCache = new HashMap<Long, Integer>();
    private final int minGridX;
    private final int minGridY;
    private final int minGridZ;
    private final int gridSizeX;
    private final int gridSizeZ;
    private final int skipSamplingAboveY;
    private boolean shouldScheduleFluidUpdate;

    public FFDModernAquifer(FFDModernWorldgenData data, int chunkX, int chunkZ) {
        this(data, chunkX, chunkZ, data::preliminarySurfaceLevel);
    }

    public FFDModernAquifer(FFDModernWorldgenData data, int chunkX, int chunkZ, IntBinaryOperator surfaceSampler) {
        this.data = data;
        this.surfaceSampler = surfaceSampler;
        this.router = data.router();
        this.randomFactory = data.positionalFactory("minecraft:aquifer");
        int minBlockX = chunkX << 4;
        int minBlockZ = chunkZ << 4;
        int maxBlockX = minBlockX + 15;
        int maxBlockZ = minBlockZ + 15;
        this.minGridX = FFDModernAquifer.gridX(minBlockX - 5);
        int maxGridX = FFDModernAquifer.gridX(maxBlockX - 5) + 1;
        this.gridSizeX = maxGridX - this.minGridX + 1;
        this.minGridY = FFDModernAquifer.gridY(-63) - 1;
        int maxGridY = FFDModernAquifer.gridY(321) + 1;
        int gridSizeY = maxGridY - this.minGridY + 1;
        this.minGridZ = FFDModernAquifer.gridZ(minBlockZ - 5);
        int maxGridZ = FFDModernAquifer.gridZ(maxBlockZ - 5) + 1;
        this.gridSizeZ = maxGridZ - this.minGridZ + 1;
        int size = this.gridSizeX * gridSizeY * this.gridSizeZ;
        this.statusCache = new FluidStatus[size];
        this.locationX = new int[size];
        this.locationY = new int[size];
        this.locationZ = new int[size];
        this.locationInitialized = new boolean[size];
        int maxSurface = Integer.MIN_VALUE;
        int minSampleX = FFDModernAquifer.fromGridX(this.minGridX, 0);
        int minSampleZ = FFDModernAquifer.fromGridZ(this.minGridZ, 0);
        int maxSampleX = FFDModernAquifer.fromGridX(maxGridX, 9);
        int maxSampleZ = FFDModernAquifer.fromGridZ(maxGridZ, 9);
        for (int z = minSampleZ; z <= maxSampleZ; z += 4) {
            for (int x = minSampleX; x <= maxSampleX; x += 4) {
                maxSurface = Math.max(maxSurface, this.preliminarySurfaceLevel(x, z));
            }
        }
        int skipGridY = FFDModernAquifer.gridY(maxSurface + 8 + 12) + 1;
        this.skipSamplingAboveY = FFDModernAquifer.fromGridY(skipGridY, 11) - 1;
    }

    @Nullable
    public IBlockState computeSubstance(int x, int y, int z, double density) {
        if (density > 0.0) {
            this.shouldScheduleFluidUpdate = false;
            return null;
        }
        FluidStatus global = FFDModernAquifer.globalFluid(y);
        if (y > this.skipSamplingAboveY) {
            this.shouldScheduleFluidUpdate = false;
            return global.at(y);
        }
        if (global.at(y).func_177230_c() == Blocks.field_150353_l) {
            this.shouldScheduleFluidUpdate = false;
            return Blocks.field_150353_l.func_176223_P();
        }
        int anchorX = FFDModernAquifer.gridX(x - 5);
        int anchorY = FFDModernAquifer.gridY(y + 1);
        int anchorZ = FFDModernAquifer.gridZ(z - 5);
        Arrays.fill(this.distances, Integer.MAX_VALUE);
        this.barrierNoise[0] = Double.NaN;
        for (int offsetX = 0; offsetX <= 1; ++offsetX) {
            for (int offsetY = -1; offsetY <= 1; ++offsetY) {
                for (int offsetZ = 0; offsetZ <= 1; ++offsetZ) {
                    int gridX = anchorX + offsetX;
                    int gridY = anchorY + offsetY;
                    int gridZ = anchorZ + offsetZ;
                    int index = this.index(gridX, gridY, gridZ);
                    this.ensureLocation(index, gridX, gridY, gridZ);
                    int dx = this.locationX[index] - x;
                    int dy = this.locationY[index] - y;
                    int dz = this.locationZ[index] - z;
                    FFDModernAquifer.insertClosest(index, dx * dx + dy * dy + dz * dz, this.closest, this.distances);
                }
            }
        }
        FluidStatus first = this.status(this.closest[0]);
        double similarity12 = FFDModernAquifer.similarity(this.distances[0], this.distances[1]);
        IBlockState actualFluid = first.at(y);
        if (similarity12 <= 0.0) {
            this.shouldScheduleFluidUpdate = similarity12 >= FLOWING_UPDATE_SIMILARITY && !first.equals(this.status(this.closest[1]));
            return actualFluid;
        }
        if (actualFluid.func_177230_c() == Blocks.field_150355_j && FFDModernAquifer.globalFluid(y - 1).at(y - 1).func_177230_c() == Blocks.field_150353_l) {
            this.shouldScheduleFluidUpdate = true;
            return actualFluid;
        }
        FluidStatus second = this.status(this.closest[1]);
        if (density + similarity12 * this.pressure(x, y, z, this.barrierNoise, first, second) > 0.0) {
            this.shouldScheduleFluidUpdate = false;
            return null;
        }
        FluidStatus third = this.status(this.closest[2]);
        double similarity13 = FFDModernAquifer.similarity(this.distances[0], this.distances[2]);
        if (similarity13 > 0.0 && density + similarity12 * similarity13 * this.pressure(x, y, z, this.barrierNoise, first, third) > 0.0) {
            this.shouldScheduleFluidUpdate = false;
            return null;
        }
        double similarity23 = FFDModernAquifer.similarity(this.distances[1], this.distances[2]);
        if (similarity23 > 0.0 && density + similarity12 * similarity23 * this.pressure(x, y, z, this.barrierNoise, second, third) > 0.0) {
            this.shouldScheduleFluidUpdate = false;
            return null;
        }
        this.shouldScheduleFluidUpdate = !first.equals(second) || similarity23 >= FLOWING_UPDATE_SIMILARITY && !second.equals(third) || similarity13 >= FLOWING_UPDATE_SIMILARITY && !first.equals(third) || similarity13 >= FLOWING_UPDATE_SIMILARITY && FFDModernAquifer.similarity(this.distances[0], this.distances[3]) >= FLOWING_UPDATE_SIMILARITY && !first.equals(this.status(this.closest[3]));
        return actualFluid;
    }

    public boolean shouldScheduleFluidUpdate() {
        return this.shouldScheduleFluidUpdate;
    }

    private void ensureLocation(int index, int gridX, int gridY, int gridZ) {
        if (this.locationInitialized[index]) {
            return;
        }
        FFDXoroshiroRandom random = this.randomFactory.at(gridX, gridY, gridZ);
        this.locationX[index] = FFDModernAquifer.fromGridX(gridX, random.nextInt(10));
        this.locationY[index] = FFDModernAquifer.fromGridY(gridY, random.nextInt(9));
        this.locationZ[index] = FFDModernAquifer.fromGridZ(gridZ, random.nextInt(10));
        this.locationInitialized[index] = true;
    }

    private static void insertClosest(int index, int distance, int[] closest, int[] distances) {
        for (int i = 0; i < distances.length; ++i) {
            if (distances[i] < distance) continue;
            for (int move = distances.length - 1; move > i; --move) {
                distances[move] = distances[move - 1];
                closest[move] = closest[move - 1];
            }
            distances[i] = distance;
            closest[i] = index;
            return;
        }
    }

    private FluidStatus status(int index) {
        FluidStatus cached = this.statusCache[index];
        if (cached == null) {
            this.statusCache[index] = cached = this.computeFluid(this.locationX[index], this.locationY[index], this.locationZ[index]);
        }
        return cached;
    }

    private FluidStatus computeFluid(int x, int y, int z) {
        FluidStatus global = FFDModernAquifer.globalFluid(y);
        int lowestSurface = Integer.MAX_VALUE;
        int topOfCell = y + 12;
        int bottomOfCell = y - 12;
        boolean centerUnderGlobalFluid = false;
        for (int[] offset : SURFACE_OFFSETS) {
            boolean aboveSurface;
            boolean center;
            int sampleX = x + offset[0] * 16;
            int sampleZ = z + offset[1] * 16;
            int preliminarySurface = this.preliminarySurfaceLevel(sampleX, sampleZ);
            int adjustedSurface = preliminarySurface + 8;
            boolean bl = center = offset[0] == 0 && offset[1] == 0;
            if (center && bottomOfCell > adjustedSurface) {
                return global;
            }
            boolean bl2 = aboveSurface = topOfCell > adjustedSurface;
            if ((aboveSurface || center) && FFDModernAquifer.globalFluid(adjustedSurface).at(adjustedSurface).func_177230_c() != Blocks.field_150350_a) {
                if (center) {
                    centerUnderGlobalFluid = true;
                }
                if (aboveSurface) {
                    return FFDModernAquifer.globalFluid(adjustedSurface);
                }
            }
            lowestSurface = Math.min(lowestSurface, preliminarySurface);
        }
        int level = this.computeSurfaceLevel(x, y, z, global, lowestSurface, centerUnderGlobalFluid);
        return new FluidStatus(level, this.computeFluidType(x, y, z, global, level));
    }

    private int computeSurfaceLevel(int x, int y, int z, FluidStatus global, int lowestSurface, boolean centerUnderGlobalFluid) {
        double fullyFlooded;
        double partiallyFlooded;
        if (this.router.erosion.sample(x, y, z) < (double)-0.225f && this.router.depth.sample(x, y, z) > (double)0.9f) {
            partiallyFlooded = -1.0;
            fullyFlooded = -1.0;
        } else {
            int distanceBelowSurface = lowestSurface + 8 - y;
            double factor = centerUnderGlobalFluid ? FFDModernAquifer.clampedMap(distanceBelowSurface, 0.0, 64.0, 1.0, 0.0) : 0.0;
            double floodedness = FFDModernAquifer.clamp(this.router.fluidLevelFloodedness.sample(x, y, z), -1.0, 1.0);
            double fullyThreshold = FFDModernAquifer.map(factor, 1.0, 0.0, -0.3, 0.8);
            double partiallyThreshold = FFDModernAquifer.map(factor, 1.0, 0.0, -0.8, 0.4);
            partiallyFlooded = floodedness - partiallyThreshold;
            fullyFlooded = floodedness - fullyThreshold;
        }
        if (fullyFlooded > 0.0) {
            return global.level;
        }
        return partiallyFlooded > 0.0 ? this.randomizedSurfaceLevel(x, y, z, lowestSurface) : -4064;
    }

    private int randomizedSurfaceLevel(int x, int y, int z, int lowestSurface) {
        int cellX = Math.floorDiv(x, 16);
        int cellY = Math.floorDiv(y, 40);
        int cellZ = Math.floorDiv(z, 16);
        int middleY = cellY * 40 + 20;
        double spread = this.router.fluidLevelSpread.sample(cellX, cellY, cellZ) * 10.0;
        int quantized = (int)Math.floor(spread / 3.0) * 3;
        return Math.min(lowestSurface, middleY + quantized);
    }

    private IBlockState computeFluidType(int x, int y, int z, FluidStatus global, int level) {
        double lava;
        IBlockState type = global.type;
        if (level <= -10 && level != -4064 && type.func_177230_c() != Blocks.field_150353_l && Math.abs(lava = this.router.lava.sample(Math.floorDiv(x, 64), Math.floorDiv(y, 40), Math.floorDiv(z, 64))) > 0.3) {
            type = Blocks.field_150353_l.func_176223_P();
        }
        return type;
    }

    private double pressure(int x, int y, int z, double[] barrierNoise, FluidStatus first, FluidStatus second) {
        double noise;
        double gradient;
        IBlockState firstType = first.at(y);
        IBlockState secondType = second.at(y);
        if (firstType.func_177230_c() == Blocks.field_150353_l && secondType.func_177230_c() == Blocks.field_150355_j || firstType.func_177230_c() == Blocks.field_150355_j && secondType.func_177230_c() == Blocks.field_150353_l) {
            return 2.0;
        }
        int levelDifference = Math.abs(first.level - second.level);
        if (levelDifference == 0) {
            return 0.0;
        }
        double averageLevel = 0.5 * (double)(first.level + second.level);
        double aboveAverage = (double)y + 0.5 - averageLevel;
        double distanceFromEdge = (double)levelDifference / 2.0 - Math.abs(aboveAverage);
        if (aboveAverage > 0.0) {
            double center = distanceFromEdge;
            gradient = center > 0.0 ? center / 1.5 : center / 2.5;
        } else {
            double center = 3.0 + distanceFromEdge;
            double d = gradient = center > 0.0 ? center / 3.0 : center / 10.0;
        }
        if (gradient < -2.0 || gradient > 2.0) {
            noise = 0.0;
        } else {
            if (Double.isNaN(barrierNoise[0])) {
                barrierNoise[0] = this.router.barrier.sample(x, y, z);
            }
            noise = barrierNoise[0];
        }
        return 2.0 * (noise + gradient);
    }

    private int preliminarySurfaceLevel(int x, int z) {
        int quantizedZ;
        int quantizedX = Math.floorDiv(x, 4) * 4;
        long key = (long)quantizedX << 32 ^ (long)(quantizedZ = Math.floorDiv(z, 4) * 4) & 0xFFFFFFFFL;
        Integer cached = this.preliminarySurfaceCache.get(key);
        if (cached == null) {
            cached = this.surfaceSampler.applyAsInt(quantizedX, quantizedZ);
            this.preliminarySurfaceCache.put(key, cached);
        }
        return cached;
    }

    private int index(int gridX, int gridY, int gridZ) {
        int x = gridX - this.minGridX;
        int y = gridY - this.minGridY;
        int z = gridZ - this.minGridZ;
        return (y * this.gridSizeZ + z) * this.gridSizeX + x;
    }

    private static FluidStatus globalFluid(int y) {
        return y < -54 ? FluidStatus.LAVA : FluidStatus.WATER;
    }

    private static double similarity(int firstDistance, int secondDistance) {
        return 1.0 - (double)(secondDistance - firstDistance) / 25.0;
    }

    private static int gridX(int block) {
        return block >> 4;
    }

    private static int gridY(int block) {
        return Math.floorDiv(block, 12);
    }

    private static int gridZ(int block) {
        return block >> 4;
    }

    private static int fromGridX(int grid, int offset) {
        return (grid << 4) + offset;
    }

    private static int fromGridY(int grid, int offset) {
        return grid * 12 + offset;
    }

    private static int fromGridZ(int grid, int offset) {
        return (grid << 4) + offset;
    }

    private static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }

    private static double clampedMap(double value, double fromMin, double fromMax, double toMin, double toMax) {
        return FFDModernAquifer.map(FFDModernAquifer.clamp(value, Math.min(fromMin, fromMax), Math.max(fromMin, fromMax)), fromMin, fromMax, toMin, toMax);
    }

    private static double map(double value, double fromMin, double fromMax, double toMin, double toMax) {
        return toMin + (value - fromMin) / (fromMax - fromMin) * (toMax - toMin);
    }

    private static final class FluidStatus {
        static final FluidStatus WATER = new FluidStatus(63, Blocks.field_150355_j.func_176223_P());
        static final FluidStatus LAVA = new FluidStatus(-54, Blocks.field_150353_l.func_176223_P());
        final int level;
        final IBlockState type;

        FluidStatus(int level, IBlockState type) {
            this.level = level;
            this.type = type;
        }

        IBlockState at(int y) {
            return y < this.level ? this.type : Blocks.field_150350_a.func_176223_P();
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FluidStatus)) {
                return false;
            }
            FluidStatus status = (FluidStatus)other;
            return this.level == status.level && this.type == status.type;
        }

        public int hashCode() {
            return 31 * this.level + System.identityHashCode(this.type);
        }
    }
}

