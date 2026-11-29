/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.MathHelper;

public final class WorldGenModernCarvers {
    private static final int SOURCE_RANGE = 8;
    private static final int CARVER_RANGE = 4;
    private static final int MAX_DISTANCE = 112;
    private static final int MIN_Y = -63;
    private static final int MAX_Y = 312;
    private static final int HEIGHT = 376;
    private static final int SURFACE_PROTECTION_DEPTH = 4;
    private static final float CAVE_PROBABILITY = 0.15f;
    private static final float EXTRA_CAVE_PROBABILITY = 0.07f;
    private static final float CANYON_PROBABILITY = 0.01f;
    private final long worldSeed;
    private final Map<Long, SourcePlan> sourcePlans = new LinkedHashMap<Long, SourcePlan>(512, 0.75f, true){

        @Override
        protected boolean removeEldestEntry(Map.Entry<Long, SourcePlan> eldest) {
            return this.size() > 512;
        }
    };
    private final Map<Long, CarvingMask> carvingMasks = new LinkedHashMap<Long, CarvingMask>(128, 0.75f, true){

        @Override
        protected boolean removeEldestEntry(Map.Entry<Long, CarvingMask> eldest) {
            return this.size() > 128;
        }
    };

    public WorldGenModernCarvers(long worldSeed) {
        this.worldSeed = worldSeed;
    }

    public BitSet generate(int chunkX, int chunkZ, Access access) {
        return WorldGenModernCarvers.applyMask(this.maskForChunk(chunkX, chunkZ).bits, access);
    }

    public synchronized CarvingMask maskForChunk(int chunkX, int chunkZ) {
        long key = (long)chunkX & 0xFFFFFFFFL | (long)chunkZ << 32;
        CarvingMask cached = this.carvingMasks.get(key);
        if (cached != null) {
            return cached;
        }
        BitSet mask = new BitSet(96256);
        for (int sourceX = chunkX - 8; sourceX <= chunkX + 8; ++sourceX) {
            for (int sourceZ = chunkZ - 8; sourceZ <= chunkZ + 8; ++sourceZ) {
                for (PlannedFeature feature : this.sourcePlan(sourceX, sourceZ).features) {
                    feature.apply(mask, chunkX, chunkZ);
                }
            }
        }
        CarvingMask created = new CarvingMask(mask);
        this.carvingMasks.put(key, created);
        return created;
    }

    private synchronized SourcePlan sourcePlan(int sourceX, int sourceZ) {
        long key = (long)sourceX & 0xFFFFFFFFL | (long)sourceZ << 32;
        SourcePlan cached = this.sourcePlans.get(key);
        if (cached != null) {
            return cached;
        }
        ArrayList<PlannedFeature> features = new ArrayList<PlannedFeature>();
        WorldGenModernCarvers.planCaves(features, sourceX, sourceZ, WorldGenModernCarvers.largeFeatureRandom(this.worldSeed, sourceX, sourceZ), 0.15f, -56, 180);
        WorldGenModernCarvers.planCaves(features, sourceX, sourceZ, WorldGenModernCarvers.largeFeatureRandom(this.worldSeed + 1L, sourceX, sourceZ), 0.07f, -56, 47);
        WorldGenModernCarvers.planCanyon(features, sourceX, sourceZ, WorldGenModernCarvers.largeFeatureRandom(this.worldSeed + 2L, sourceX, sourceZ));
        SourcePlan created = new SourcePlan(features);
        this.sourcePlans.put(key, created);
        return created;
    }

    private static void planCaves(List<PlannedFeature> features, int sourceX, int sourceZ, Random random, float probability, int minY, int maxY) {
        if (random.nextFloat() > probability) {
            return;
        }
        int caveCount = WorldGenModernCarvers.veryBiasedToBottom(random, 0, 14);
        for (int cave = 0; cave < caveCount; ++cave) {
            double x = sourceX * 16 + random.nextInt(16);
            double y = WorldGenModernCarvers.betweenInclusive(random, minY, maxY);
            double z = sourceZ * 16 + random.nextInt(16);
            double horizontalMultiplier = WorldGenModernCarvers.uniform(random, 0.7f, 1.4f);
            double verticalMultiplier = WorldGenModernCarvers.uniform(random, 0.8f, 1.3f);
            double floorLevel = WorldGenModernCarvers.uniform(random, -1.0f, -0.4f);
            int tunnelCount = 1;
            if (random.nextInt(4) == 0) {
                double roomVerticalMultiplier = WorldGenModernCarvers.uniform(random, 0.1f, 0.9f);
                float roomThickness = 1.0f + random.nextFloat() * 6.0f;
                double horizontalRadius = 1.5 + (double)(MathHelper.func_76126_a((float)1.5707964f) * roomThickness);
                features.add(new SingleShapeFeature(Shape.cave(x + 1.0, y, z, horizontalRadius, horizontalRadius * roomVerticalMultiplier, floorLevel)));
                tunnelCount += random.nextInt(4);
            }
            for (int tunnel = 0; tunnel < tunnelCount; ++tunnel) {
                float horizontalRotation = random.nextFloat() * ((float)Math.PI * 2);
                float verticalRotation = (random.nextFloat() - 0.5f) / 4.0f;
                float thickness = WorldGenModernCarvers.caveThickness(random);
                int distance = 112 - random.nextInt(28);
                features.add(WorldGenModernCarvers.planTunnel(random.nextLong(), x, y, z, horizontalMultiplier, verticalMultiplier, thickness, horizontalRotation, verticalRotation, 0, distance, 1.0, floorLevel));
            }
        }
    }

    private static float caveThickness(Random random) {
        float thickness = WorldGenModernCarvers.trapezoid(random, 0.0f, 3.0f, 1.0f);
        if (random.nextInt(10) == 0) {
            thickness *= random.nextFloat() * random.nextFloat() * 3.0f + 1.0f;
        }
        return thickness;
    }

    private static TunnelFeature planTunnel(long tunnelSeed, double x, double y, double z, double horizontalMultiplier, double verticalMultiplier, float thickness, float horizontalRotation, float verticalRotation, int step, int distance, double yScale, double floorLevel) {
        Random random = new Random(tunnelSeed);
        int splitPoint = random.nextInt(distance / 2) + distance / 4;
        boolean steep = random.nextInt(6) == 0;
        float verticalDelta = 0.0f;
        float horizontalDelta = 0.0f;
        ArrayList<Shape> shapes = new ArrayList<Shape>();
        for (int currentStep = step; currentStep < distance; ++currentStep) {
            double horizontalRadius = 1.5 + (double)(MathHelper.func_76126_a((float)((float)Math.PI * (float)currentStep / (float)distance)) * thickness);
            double verticalRadius = horizontalRadius * yScale;
            float verticalCos = MathHelper.func_76134_b((float)verticalRotation);
            x += (double)(MathHelper.func_76134_b((float)horizontalRotation) * verticalCos);
            y += (double)MathHelper.func_76126_a((float)verticalRotation);
            z += (double)(MathHelper.func_76126_a((float)horizontalRotation) * verticalCos);
            verticalRotation *= steep ? 0.92f : 0.7f;
            verticalRotation += horizontalDelta * 0.1f;
            horizontalRotation += verticalDelta * 0.1f;
            horizontalDelta *= 0.9f;
            verticalDelta *= 0.75f;
            horizontalDelta += (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 2.0f;
            verticalDelta += (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 4.0f;
            if (currentStep == splitPoint && thickness > 1.0f) {
                TunnelFeature firstBranch = WorldGenModernCarvers.planTunnel(random.nextLong(), x, y, z, horizontalMultiplier, verticalMultiplier, random.nextFloat() * 0.5f + 0.5f, horizontalRotation - 1.5707964f, verticalRotation / 3.0f, currentStep, distance, 1.0, floorLevel);
                TunnelFeature secondBranch = WorldGenModernCarvers.planTunnel(random.nextLong(), x, y, z, horizontalMultiplier, verticalMultiplier, random.nextFloat() * 0.5f + 0.5f, horizontalRotation + 1.5707964f, verticalRotation / 3.0f, currentStep, distance, 1.0, floorLevel);
                return new TunnelFeature(shapes, firstBranch, secondBranch);
            }
            if (random.nextInt(4) == 0) continue;
            shapes.add(Shape.caveTunnel(x, y, z, horizontalRadius * horizontalMultiplier, verticalRadius * verticalMultiplier, floorLevel, currentStep, distance, thickness));
        }
        return new TunnelFeature(shapes, null, null);
    }

    private static void planCanyon(List<PlannedFeature> features, int sourceX, int sourceZ, Random random) {
        if (random.nextFloat() > 0.01f) {
            return;
        }
        double x = sourceX * 16 + random.nextInt(16);
        double y = WorldGenModernCarvers.betweenInclusive(random, 10, 67);
        double z = sourceZ * 16 + random.nextInt(16);
        float horizontalRotation = random.nextFloat() * ((float)Math.PI * 2);
        float verticalRotation = WorldGenModernCarvers.uniform(random, -0.125f, 0.125f);
        float thickness = WorldGenModernCarvers.trapezoid(random, 0.0f, 6.0f, 2.0f);
        int distance = (int)(112.0f * WorldGenModernCarvers.uniform(random, 0.75f, 1.0f));
        features.add(WorldGenModernCarvers.planCanyonTunnel(random.nextLong(), x, y, z, thickness, horizontalRotation, verticalRotation, distance));
    }

    private static TunnelFeature planCanyonTunnel(long tunnelSeed, double x, double y, double z, float thickness, float horizontalRotation, float verticalRotation, int distance) {
        Random random = new Random(tunnelSeed);
        float[] widthFactors = WorldGenModernCarvers.canyonWidthFactors(random);
        float verticalDelta = 0.0f;
        float horizontalDelta = 0.0f;
        ArrayList<Shape> shapes = new ArrayList<Shape>();
        for (int currentStep = 0; currentStep < distance; ++currentStep) {
            double horizontalRadius = 1.5 + (double)(MathHelper.func_76126_a((float)((float)Math.PI * (float)currentStep / (float)distance)) * thickness);
            double verticalRadius = horizontalRadius * 3.0;
            horizontalRadius *= (double)WorldGenModernCarvers.uniform(random, 0.75f, 1.0f);
            verticalRadius *= (double)WorldGenModernCarvers.uniform(random, 0.75f, 1.0f);
            float verticalCos = MathHelper.func_76134_b((float)verticalRotation);
            x += (double)(MathHelper.func_76134_b((float)horizontalRotation) * verticalCos);
            y += (double)MathHelper.func_76126_a((float)verticalRotation);
            z += (double)(MathHelper.func_76126_a((float)horizontalRotation) * verticalCos);
            verticalRotation *= 0.7f;
            verticalRotation += horizontalDelta * 0.05f;
            horizontalRotation += verticalDelta * 0.05f;
            horizontalDelta *= 0.8f;
            verticalDelta *= 0.5f;
            horizontalDelta += (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 2.0f;
            verticalDelta += (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 4.0f;
            if (random.nextInt(4) == 0) continue;
            shapes.add(Shape.canyon(x, y, z, horizontalRadius, verticalRadius, widthFactors, currentStep, distance, thickness));
        }
        return new TunnelFeature(shapes, null, null);
    }

    private static float[] canyonWidthFactors(Random random) {
        float[] factors = new float[384];
        float factor = 1.0f;
        for (int index = 0; index < factors.length; ++index) {
            if (index == 0 || random.nextInt(3) == 0) {
                factor = 1.0f + random.nextFloat() * random.nextFloat();
            }
            factors[index] = factor * factor;
        }
        return factors;
    }

    private static void applyShape(BitSet mask, int chunkX, int chunkZ, Shape shape) {
        double x = shape.x;
        double y = shape.y;
        double z = shape.z;
        double horizontalRadius = shape.horizontalRadius;
        double verticalRadius = shape.verticalRadius;
        double centerX = (double)(chunkX * 16) + 8.0;
        double centerZ = (double)(chunkZ * 16) + 8.0;
        double maxDelta = 16.0 + horizontalRadius * 2.0;
        if (Math.abs(x - centerX) > maxDelta || Math.abs(z - centerZ) > maxDelta) {
            return;
        }
        int chunkMinX = chunkX * 16;
        int chunkMinZ = chunkZ * 16;
        int minX = Math.max(MathHelper.func_76128_c((double)(x - horizontalRadius)) - chunkMinX - 1, 0);
        int maxX = Math.min(MathHelper.func_76128_c((double)(x + horizontalRadius)) - chunkMinX, 15);
        int minY = Math.max(MathHelper.func_76128_c((double)(y - verticalRadius)) - 1, -63);
        int maxY = Math.min(MathHelper.func_76128_c((double)(y + verticalRadius)) + 1, 312);
        int minZ = Math.max(MathHelper.func_76128_c((double)(z - horizontalRadius)) - chunkMinZ - 1, 0);
        int maxZ = Math.min(MathHelper.func_76128_c((double)(z + horizontalRadius)) - chunkMinZ, 15);
        for (int localX = minX; localX <= maxX; ++localX) {
            int worldX = chunkMinX + localX;
            double normalizedX = ((double)worldX + 0.5 - x) / horizontalRadius;
            for (int localZ = minZ; localZ <= maxZ; ++localZ) {
                int worldZ = chunkMinZ + localZ;
                double normalizedZ = ((double)worldZ + 0.5 - z) / horizontalRadius;
                if (normalizedX * normalizedX + normalizedZ * normalizedZ >= 1.0) continue;
                for (int worldY = maxY; worldY > minY; --worldY) {
                    double normalizedY = ((double)worldY - 0.5 - y) / verticalRadius;
                    if (shape.shouldSkip(normalizedX, normalizedY, normalizedZ, worldY)) continue;
                    mask.set(WorldGenModernCarvers.maskIndex(localX, worldY, localZ));
                }
            }
        }
    }

    private static BitSet applyMask(BitSet mask, Access access) {
        BitSet carvedPositions = new BitSet(96256);
        for (int localX = 0; localX < 16; ++localX) {
            for (int localZ = 0; localZ < 16; ++localZ) {
                for (int y = 312; y >= -63; --y) {
                    IBlockState below;
                    if (!mask.get(WorldGenModernCarvers.maskIndex(localX, y, localZ)) || y > access.surfaceY(localX, localZ) - 4) continue;
                    IBlockState previous = access.getState(localX, y, localZ);
                    IBlockState carved = access.carveState(localX, y, localZ);
                    if (carved == null) continue;
                    access.setState(localX, y, localZ, carved);
                    carvedPositions.set(WorldGenModernCarvers.maskIndex(localX, y, localZ));
                    if (access.shouldScheduleFluidUpdate()) {
                        access.scheduleFluidUpdate(localX, y, localZ);
                    }
                    if (previous.func_177230_c() != Blocks.field_150349_c && previous.func_177230_c() != Blocks.field_150391_bh || y <= -63 || (below = access.getState(localX, y - 1, localZ)).func_177230_c() != Blocks.field_150346_d) continue;
                    access.setState(localX, y - 1, localZ, previous);
                }
            }
        }
        return carvedPositions;
    }

    private static boolean canReach(int chunkX, int chunkZ, double x, double z, int currentStep, int totalSteps, float thickness) {
        double offsetX = x - ((double)(chunkX * 16) + 8.0);
        double offsetZ = z - ((double)(chunkZ * 16) + 8.0);
        double remaining = totalSteps - currentStep;
        double radius = thickness + 18.0f;
        return offsetX * offsetX + offsetZ * offsetZ - remaining * remaining <= radius * radius;
    }

    private static int veryBiasedToBottom(Random random, int min, int max) {
        return min + random.nextInt(random.nextInt(random.nextInt(max - min + 1) + 1) + 1);
    }

    private static int betweenInclusive(Random random, int min, int max) {
        return min + random.nextInt(max - min + 1);
    }

    private static float uniform(Random random, float min, float max) {
        return min + random.nextFloat() * (max - min);
    }

    private static float trapezoid(Random random, float min, float max, float plateau) {
        float range = max - min;
        float firstSlope = (range - plateau) / 2.0f;
        float secondSlope = range - firstSlope;
        return min + random.nextFloat() * secondSlope + random.nextFloat() * firstSlope;
    }

    private static Random largeFeatureRandom(long seed, int chunkX, int chunkZ) {
        Random random = new Random(seed);
        long xScale = random.nextLong();
        long zScale = random.nextLong();
        random.setSeed((long)chunkX * xScale ^ (long)chunkZ * zScale ^ seed);
        return random;
    }

    private static int maskIndex(int localX, int y, int localZ) {
        return ((y - -63) * 16 + localZ) * 16 + localX;
    }

    public static int localXAt(int maskIndex) {
        return maskIndex & 0xF;
    }

    public static int localZAt(int maskIndex) {
        return maskIndex >> 4 & 0xF;
    }

    public static int blockYAt(int maskIndex) {
        return (maskIndex >> 8) + -63;
    }

    public static interface Access {
        public IBlockState getState(int var1, int var2, int var3);

        public void setState(int var1, int var2, int var3, IBlockState var4);

        @Nullable
        public IBlockState carveState(int var1, int var2, int var3);

        public boolean shouldScheduleFluidUpdate();

        public void scheduleFluidUpdate(int var1, int var2, int var3);

        public int surfaceY(int var1, int var2);
    }

    private static final class Shape {
        private static final int CAVE = 0;
        private static final int CANYON = 1;
        private final double x;
        private final double y;
        private final double z;
        private final double horizontalRadius;
        private final double verticalRadius;
        private final int type;
        private final double floorLevel;
        private final float[] widthFactors;
        private final boolean limitedReach;
        private final int currentStep;
        private final int totalSteps;
        private final float thickness;

        private Shape(double x, double y, double z, double horizontalRadius, double verticalRadius, int type, double floorLevel, float[] widthFactors, boolean limitedReach, int currentStep, int totalSteps, float thickness) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.horizontalRadius = horizontalRadius;
            this.verticalRadius = verticalRadius;
            this.type = type;
            this.floorLevel = floorLevel;
            this.widthFactors = widthFactors;
            this.limitedReach = limitedReach;
            this.currentStep = currentStep;
            this.totalSteps = totalSteps;
            this.thickness = thickness;
        }

        private static Shape cave(double x, double y, double z, double horizontalRadius, double verticalRadius, double floorLevel) {
            return new Shape(x, y, z, horizontalRadius, verticalRadius, 0, floorLevel, null, false, 0, 0, 0.0f);
        }

        private static Shape caveTunnel(double x, double y, double z, double horizontalRadius, double verticalRadius, double floorLevel, int currentStep, int totalSteps, float thickness) {
            return new Shape(x, y, z, horizontalRadius, verticalRadius, 0, floorLevel, null, true, currentStep, totalSteps, thickness);
        }

        private static Shape canyon(double x, double y, double z, double horizontalRadius, double verticalRadius, float[] widthFactors, int currentStep, int totalSteps, float thickness) {
            return new Shape(x, y, z, horizontalRadius, verticalRadius, 1, 0.0, widthFactors, true, currentStep, totalSteps, thickness);
        }

        private boolean shouldSkip(double normalizedX, double normalizedY, double normalizedZ, int worldY) {
            if (this.type == 0) {
                return normalizedY <= this.floorLevel || normalizedX * normalizedX + normalizedY * normalizedY + normalizedZ * normalizedZ >= 1.0;
            }
            int index = worldY - -63;
            return index < 0 || index >= this.widthFactors.length || (normalizedX * normalizedX + normalizedZ * normalizedZ) * (double)this.widthFactors[index] + normalizedY * normalizedY / 6.0 >= 1.0;
        }
    }

    private static final class TunnelFeature
    implements PlannedFeature {
        private final List<Shape> shapes;
        private final TunnelFeature firstBranch;
        private final TunnelFeature secondBranch;

        private TunnelFeature(List<Shape> shapes, TunnelFeature firstBranch, TunnelFeature secondBranch) {
            this.shapes = shapes;
            this.firstBranch = firstBranch;
            this.secondBranch = secondBranch;
        }

        @Override
        public void apply(BitSet mask, int chunkX, int chunkZ) {
            for (Shape shape : this.shapes) {
                if (!WorldGenModernCarvers.canReach(chunkX, chunkZ, shape.x, shape.z, shape.currentStep, shape.totalSteps, shape.thickness)) {
                    return;
                }
                WorldGenModernCarvers.applyShape(mask, chunkX, chunkZ, shape);
            }
            if (this.firstBranch != null) {
                this.firstBranch.apply(mask, chunkX, chunkZ);
                this.secondBranch.apply(mask, chunkX, chunkZ);
            }
        }
    }

    private static final class SingleShapeFeature
    implements PlannedFeature {
        private final Shape shape;

        private SingleShapeFeature(Shape shape) {
            this.shape = shape;
        }

        @Override
        public void apply(BitSet mask, int chunkX, int chunkZ) {
            WorldGenModernCarvers.applyShape(mask, chunkX, chunkZ, this.shape);
        }
    }

    private static interface PlannedFeature {
        public void apply(BitSet var1, int var2, int var3);
    }

    private static final class SourcePlan {
        private final List<PlannedFeature> features;

        private SourcePlan(List<PlannedFeature> features) {
            this.features = features;
        }
    }

    public static final class CarvingMask {
        private final BitSet bits;
        private int[][] edgeEntries;

        private CarvingMask(BitSet bits) {
            this.bits = bits;
        }

        public boolean contains(int localX, int y, int localZ) {
            return y >= -63 && y <= 312 && this.bits.get(WorldGenModernCarvers.maskIndex(localX & 0xF, y, localZ & 0xF));
        }

        public synchronized int[] edgeEntries(int edge, boolean xAxis) {
            int cacheIndex;
            if (this.edgeEntries == null) {
                this.edgeEntries = new int[4][];
            }
            if (this.edgeEntries[cacheIndex = (xAxis ? 0 : 1) * 2 + (edge & 1)] == null) {
                ArrayList<Integer> values = new ArrayList<Integer>();
                int fixed = edge & 0xF;
                for (int offset = 0; offset < 16; ++offset) {
                    for (int y = -63; y <= 312; ++y) {
                        int localZ;
                        int localX = xAxis ? fixed : offset;
                        int n = localZ = xAxis ? offset : fixed;
                        if (!this.bits.get(WorldGenModernCarvers.maskIndex(localX, y, localZ))) continue;
                        values.add(offset << 9 | y - -63);
                    }
                }
                int[] result = new int[values.size()];
                for (int i = 0; i < result.length; ++i) {
                    result[i] = (Integer)values.get(i);
                }
                this.edgeEntries[cacheIndex] = result;
            }
            return this.edgeEntries[cacheIndex];
        }
    }
}

