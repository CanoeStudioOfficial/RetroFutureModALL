/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.BlockStone
 *  net.minecraft.block.BlockStone$EnumType
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 */
package xy177.farmersfuturedelight.common.worldgen;

import javax.annotation.Nullable;
import net.minecraft.block.BlockStone;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import xy177.farmersfuturedelight.common.world.noise.FFDXoroshiroRandom;
import xy177.farmersfuturedelight.common.world.terrain.FFDDensityFunction;
import xy177.farmersfuturedelight.common.world.terrain.FFDModernWorldgenData;
import xy177.farmersfuturedelight.common.worldgen.FFDModernStoneProvider;

public final class WorldGenModernOreVeins {
    private static final float VEININESS_THRESHOLD = 0.4f;
    private static final int EDGE_ROUNDOFF_BEGIN = 20;
    private static final double MAX_EDGE_ROUNDOFF = 0.2;
    private static final float VEIN_SOLIDNESS = 0.7f;
    private static final float MIN_RICHNESS = 0.1f;
    private static final float MAX_RICHNESS = 0.3f;
    private static final float MAX_RICHNESS_THRESHOLD = 0.6f;
    private static final float RAW_ORE_BLOCK_CHANCE = 0.02f;
    private static final float MIN_GAP_NOISE = -0.3f;
    private final FFDModernWorldgenData.VeinDensityComponents density;
    private final FFDXoroshiroRandom.PositionalFactory oreRandom;
    private final VeinType copper;
    private final VeinType iron;

    public WorldGenModernOreVeins(FFDModernWorldgenData data, FFDModernStoneProvider stones) {
        this.density = data.veinDensityComponents();
        this.oreRandom = data.positionalFactory("minecraft:ore");
        IBlockState copperOre = stones.normalCopperOre();
        IBlockState rawCopperBlock = stones.rawCopperBlock();
        this.copper = new VeinType(copperOre, rawCopperBlock, Blocks.field_150348_b.func_176223_P().func_177226_a((IProperty)BlockStone.field_176247_a, (Comparable)BlockStone.EnumType.GRANITE), 0, 50);
        this.iron = new VeinType(stones.ironOre(), stones.rawIronBlock(), stones.tuff(), -60, -8);
    }

    @Nullable
    public IBlockState stateAt(int x, int y, int z) {
        return this.stateAt(x, y, z, this.density.toggleFunction().sample(x, y, z), this.density.ridgedFunction().sample(x, y, z));
    }

    public Sampler sampler(int startX, int startZ) {
        return new Sampler(startX, startZ);
    }

    @Nullable
    private IBlockState stateAt(int x, int y, int z, double toggle, double ridged) {
        int distanceFromEdge;
        double edgeRoundoff;
        if (y < -60 || y > 50) {
            return null;
        }
        VeinType type = toggle > 0.0 ? this.copper : this.iron;
        int distanceFromTop = type.maxY - y;
        int distanceFromBottom = y - type.minY;
        if (distanceFromBottom < 0 || distanceFromTop < 0 || type.ore == null) {
            return null;
        }
        double veininess = Math.abs(toggle);
        if (veininess + (edgeRoundoff = WorldGenModernOreVeins.clampedMap(distanceFromEdge = Math.min(distanceFromTop, distanceFromBottom), 0.0, 20.0, -0.2, 0.0)) < (double)0.4f) {
            return null;
        }
        FFDXoroshiroRandom random = this.oreRandom.at(x, y, z);
        if (random.nextFloat() > 0.7f || ridged >= 0.0) {
            return null;
        }
        double richness = WorldGenModernOreVeins.clampedMap(veininess, 0.4f, 0.6f, 0.1f, 0.3f);
        if ((double)random.nextFloat() < richness && this.density.gap().sample(x, y, z) > (double)-0.3f) {
            return random.nextFloat() < 0.02f && type.rawOreBlock != null ? type.rawOreBlock : type.ore;
        }
        return type.filler;
    }

    private static double clampedMap(double value, double fromMin, double fromMax, double toMin, double toMax) {
        if (value <= fromMin) {
            return toMin;
        }
        if (value >= fromMax) {
            return toMax;
        }
        return toMin + (value - fromMin) / (fromMax - fromMin) * (toMax - toMin);
    }

    private static final class VeinType {
        @Nullable
        private final IBlockState ore;
        @Nullable
        private final IBlockState rawOreBlock;
        @Nullable
        private final IBlockState filler;
        private final int minY;
        private final int maxY;

        private VeinType(@Nullable IBlockState ore, @Nullable IBlockState rawOreBlock, @Nullable IBlockState filler, int minY, int maxY) {
            this.ore = ore;
            this.rawOreBlock = rawOreBlock;
            this.filler = filler;
            this.minY = minY;
            this.maxY = maxY;
        }
    }

    public final class Sampler {
        private static final int GRID_X = 5;
        private static final int GRID_Y = 49;
        private static final int GRID_Z = 5;
        private final int startX;
        private final int startZ;
        private final Grid toggle;
        private final Grid ridgeA;
        private final Grid ridgeB;

        private Sampler(int startX, int startZ) {
            this.startX = startX;
            this.startZ = startZ;
            this.toggle = new Grid(WorldGenModernOreVeins.this.density.toggle(), startX, startZ);
            this.ridgeA = new Grid(WorldGenModernOreVeins.this.density.ridgeA(), startX, startZ);
            this.ridgeB = new Grid(WorldGenModernOreVeins.this.density.ridgeB(), startX, startZ);
        }

        @Nullable
        public IBlockState stateAt(int x, int y, int z) {
            if (y < -60 || y > 50) {
                return null;
            }
            int localX = x - this.startX;
            int localZ = z - this.startZ;
            double toggleValue = this.interpolate(this.toggle, localX, y, localZ);
            double ridgedValue = WorldGenModernOreVeins.this.density.combineRidged(this.interpolate(this.ridgeA, localX, y, localZ), this.interpolate(this.ridgeB, localX, y, localZ));
            return WorldGenModernOreVeins.this.stateAt(x, y, z, toggleValue, ridgedValue);
        }

        private double interpolate(Grid grid, int localX, int y, int localZ) {
            int cellX = Math.min(localX / 4, 3);
            int cellY = Math.min(Math.max((y - -64) / 8, 0), 47);
            int cellZ = Math.min(localZ / 4, 3);
            int x0 = cellX * 4;
            int y0 = -64 + cellY * 8;
            int z0 = cellZ * 4;
            double fx = (double)(localX - x0) / 4.0;
            double fy = (double)(y - y0) / 8.0;
            double fz = (double)(localZ - z0) / 4.0;
            double x00 = this.lerp(fx, grid.value(cellX, cellY, cellZ), grid.value(cellX + 1, cellY, cellZ));
            double x10 = this.lerp(fx, grid.value(cellX, cellY + 1, cellZ), grid.value(cellX + 1, cellY + 1, cellZ));
            double x01 = this.lerp(fx, grid.value(cellX, cellY, cellZ + 1), grid.value(cellX + 1, cellY, cellZ + 1));
            double x11 = this.lerp(fx, grid.value(cellX, cellY + 1, cellZ + 1), grid.value(cellX + 1, cellY + 1, cellZ + 1));
            return this.lerp(fz, this.lerp(fy, x00, x10), this.lerp(fy, x01, x11));
        }

        private double lerp(double amount, double first, double second) {
            return first + amount * (second - first);
        }

        private final class Grid {
            private final double[] values = new double[1225];
            private final boolean[] sampled = new boolean[this.values.length];
            private final FFDDensityFunction function;
            private final int gridStartX;
            private final int gridStartZ;

            private Grid(FFDDensityFunction function, int gridStartX, int gridStartZ) {
                this.function = function;
                this.gridStartX = gridStartX;
                this.gridStartZ = gridStartZ;
            }

            private double value(int cellX, int cellY, int cellZ) {
                int index = (cellY * 5 + cellZ) * 5 + cellX;
                if (!this.sampled[index]) {
                    this.sampled[index] = true;
                    this.values[index] = this.function.sample(this.gridStartX + cellX * 4, -64 + cellY * 8, this.gridStartZ + cellZ * 4);
                }
                return this.values[index];
            }
        }
    }
}

