/*
 * Decompiled with CFR 0.152.
 */
package xy177.farmersfuturedelight.common.world.modern;

import java.util.concurrent.CancellationException;
import xy177.farmersfuturedelight.common.world.modern.ModernNoiseContext;
import xy177.farmersfuturedelight.common.world.terrain.FFDModernWorldgenData;

public final class ModernNoiseChunk {
    private static final int WIDTH = 4;
    private static final int HEIGHT = 8;
    private static final int GRID_SIDE = 5;
    private static final int GRID_HEIGHT = 49;
    private static final int GRID_SIZE = 1225;
    private final double[][] values = new double[5][1225];
    public final int chunkX;
    public final int chunkZ;

    ModernNoiseChunk(ModernNoiseContext context, int chunkX, int chunkZ) {
        this.chunkX = chunkX;
        this.chunkZ = chunkZ;
        for (int gridX = 0; gridX < 5; ++gridX) {
            if (Thread.currentThread().isInterrupted()) {
                throw new CancellationException("Modern noise sampling interrupted");
            }
            for (int gridZ = 0; gridZ < 5; ++gridZ) {
                for (int gridY = 0; gridY < 49; ++gridY) {
                    int index = ModernNoiseChunk.index(gridX, gridY, gridZ);
                    double[] node = context.node((chunkX << 4) + gridX * 4, -64 + gridY * 8, (chunkZ << 4) + gridZ * 4);
                    for (int field = 0; field < this.values.length; ++field) {
                        this.values[field][index] = node[field];
                    }
                }
            }
        }
    }

    public double sample(int localX, int blockY, int localZ) {
        int cellX = Math.min(localX / 4, 3);
        int cellZ = Math.min(localZ / 4, 3);
        int cellY = Math.min(Math.max(Math.floorDiv(blockY - -64, 8), 0), 47);
        double fractionX = (double)(localX - cellX * 4) / 4.0;
        double fractionY = (double)(blockY - -64 - cellY * 8) / 8.0;
        double fractionZ = (double)(localZ - cellZ * 4) / 4.0;
        double main = this.interpolate(0, cellX, cellY, cellZ, fractionX, fractionY, fractionZ);
        double toggle = this.interpolate(1, cellX, cellY, cellZ, fractionX, fractionY, fractionZ);
        if (toggle >= -1000000.0 && toggle < 0.0) {
            return FFDModernWorldgenData.FinalDensityComponents.combine(main, toggle, 0.0, 0.0, 0.0);
        }
        return FFDModernWorldgenData.FinalDensityComponents.combine(main, toggle, this.interpolate(2, cellX, cellY, cellZ, fractionX, fractionY, fractionZ), this.interpolate(3, cellX, cellY, cellZ, fractionX, fractionY, fractionZ), this.interpolate(4, cellX, cellY, cellZ, fractionX, fractionY, fractionZ));
    }

    public Column column(int localX, int localZ) {
        return new Column(localX, localZ);
    }

    private double interpolate(int field, int cellX, int cellY, int cellZ, double fractionX, double fractionY, double fractionZ) {
        double[] grid = this.values[field];
        int first = ModernNoiseChunk.index(cellX, cellY, cellZ);
        double northLow = ModernNoiseChunk.lerp(fractionX, grid[first], grid[first + 1]);
        double northHigh = ModernNoiseChunk.lerp(fractionX, grid[first + 25], grid[first + 25 + 1]);
        double southLow = ModernNoiseChunk.lerp(fractionX, grid[first + 5], grid[first + 5 + 1]);
        double southHigh = ModernNoiseChunk.lerp(fractionX, grid[first + 25 + 5], grid[first + 25 + 5 + 1]);
        return ModernNoiseChunk.lerp(fractionZ, ModernNoiseChunk.lerp(fractionY, northLow, northHigh), ModernNoiseChunk.lerp(fractionY, southLow, southHigh));
    }

    private static int index(int gridX, int gridY, int gridZ) {
        return (gridY * 5 + gridZ) * 5 + gridX;
    }

    private static double lerp(double amount, double first, double second) {
        return first + amount * (second - first);
    }

    public final class Column {
        private final int cellX;
        private final int cellZ;
        private final double fractionX;
        private final double fractionZ;
        private final double[] edges = new double[20];
        private int cellY = Integer.MIN_VALUE;

        private Column(int localX, int localZ) {
            this.cellX = Math.min(localX / 4, 3);
            this.cellZ = Math.min(localZ / 4, 3);
            this.fractionX = (double)(localX - this.cellX * 4) / 4.0;
            this.fractionZ = (double)(localZ - this.cellZ * 4) / 4.0;
        }

        public double sample(int blockY) {
            int next = Math.min(Math.max(Math.floorDiv(blockY - -64, 8), 0), 47);
            if (next != this.cellY) {
                this.cellY = next;
                int first = ModernNoiseChunk.index(this.cellX, this.cellY, this.cellZ);
                for (int field = 0; field < ModernNoiseChunk.this.values.length; ++field) {
                    double[] grid = ModernNoiseChunk.this.values[field];
                    int offset = field * 4;
                    this.edges[offset] = ModernNoiseChunk.lerp(this.fractionX, grid[first], grid[first + 1]);
                    this.edges[offset + 1] = ModernNoiseChunk.lerp(this.fractionX, grid[first + 25], grid[first + 25 + 1]);
                    this.edges[offset + 2] = ModernNoiseChunk.lerp(this.fractionX, grid[first + 5], grid[first + 5 + 1]);
                    this.edges[offset + 3] = ModernNoiseChunk.lerp(this.fractionX, grid[first + 25 + 5], grid[first + 25 + 5 + 1]);
                }
            }
            double fractionY = (double)(blockY - -64 - this.cellY * 8) / 8.0;
            double main = this.interpolateColumn(0, fractionY);
            double toggle = this.interpolateColumn(1, fractionY);
            if (toggle >= -1000000.0 && toggle < 0.0) {
                return FFDModernWorldgenData.FinalDensityComponents.combine(main, toggle, 0.0, 0.0, 0.0);
            }
            return FFDModernWorldgenData.FinalDensityComponents.combine(main, toggle, this.interpolateColumn(2, fractionY), this.interpolateColumn(3, fractionY), this.interpolateColumn(4, fractionY));
        }

        private double interpolateColumn(int field, double fractionY) {
            int offset = field * 4;
            return ModernNoiseChunk.lerp(this.fractionZ, ModernNoiseChunk.lerp(fractionY, this.edges[offset], this.edges[offset + 1]), ModernNoiseChunk.lerp(fractionY, this.edges[offset + 2], this.edges[offset + 3]));
        }
    }
}

