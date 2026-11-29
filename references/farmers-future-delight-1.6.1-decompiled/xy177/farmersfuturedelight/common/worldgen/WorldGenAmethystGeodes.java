/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Optional
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 */
package xy177.farmersfuturedelight.common.worldgen;

import com.google.common.base.Optional;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.block.BlockAmethystCluster;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.world.noise.FFDLegacyNormalNoise;

public final class WorldGenAmethystGeodes {
    private static final int SCAN_RADIUS = 16;
    private static final int INVALID_BLOCK_THRESHOLD = 1;
    private static final double FILLING = 1.7;
    private static final double INNER_LAYER = 2.2;
    private static final double MIDDLE_LAYER = 3.2;
    private static final double OUTER_LAYER = 4.2;
    private static final double BASE_CRACK_SIZE = 2.0;
    private static final int CRACK_POINT_OFFSET = 2;
    private static final double NOISE_MULTIPLIER = 0.05;
    private static final long FEATURE_SALT = 341873128712L;
    private static final int LEGACY_SHAPE_CACHE_SIZE = 16;
    private static final EnumFacing[] DIRECTIONS = EnumFacing.values();
    private final long worldSeed;
    private final long xSeed;
    private final long zSeed;
    private final FFDLegacyNormalNoise shapeNoise;
    private final IBlockState amethystBlock;
    private final IBlockState buddingAmethyst;
    private final IBlockState calcite;
    private final IBlockState smoothBasalt;
    private final IBlockState[] crystals;
    private final Map<Long, GeodeShape> legacyShapes = new LinkedHashMap<Long, GeodeShape>(16, 0.75f, true){

        @Override
        protected boolean removeEldestEntry(Map.Entry<Long, GeodeShape> eldest) {
            return this.size() > 16;
        }
    };

    public WorldGenAmethystGeodes(long worldSeed) {
        this.worldSeed = worldSeed;
        Random seedRandom = new Random(worldSeed);
        this.xSeed = WorldGenAmethystGeodes.odd(seedRandom.nextLong());
        this.zSeed = WorldGenAmethystGeodes.odd(seedRandom.nextLong());
        this.shapeNoise = new FFDLegacyNormalNoise(worldSeed);
        this.amethystBlock = WorldGenAmethystGeodes.resolve(FFDBlocks.AMETHYST_BLOCK, "amethyst_block");
        this.buddingAmethyst = WorldGenAmethystGeodes.resolve(FFDBlocks.BUDDING_AMETHYST, "budding_amethyst");
        this.calcite = WorldGenAmethystGeodes.resolve(FFDBlocks.CALCITE, "calcite");
        this.smoothBasalt = WorldGenAmethystGeodes.resolve(FFDBlocks.SMOOTH_BASALT, "smooth_basalt");
        this.crystals = new IBlockState[]{WorldGenAmethystGeodes.resolve(FFDBlocks.SMALL_AMETHYST_BUD, "small_amethyst_bud"), WorldGenAmethystGeodes.resolve(FFDBlocks.MEDIUM_AMETHYST_BUD, "medium_amethyst_bud"), WorldGenAmethystGeodes.resolve(FFDBlocks.LARGE_AMETHYST_BUD, "large_amethyst_bud"), WorldGenAmethystGeodes.resolve(FFDBlocks.AMETHYST_CLUSTER, "amethyst_cluster")};
    }

    public void generateChunk(int targetChunkX, int targetChunkZ, Access access) {
        this.generateChunk(targetChunkX, targetChunkZ, access, FFDConfig.amethystGeodeMinY, FFDConfig.amethystGeodeMaxY, true);
    }

    public void generateChunk(int targetChunkX, int targetChunkZ, Access access, int minimumY, int maximumY, boolean validatePoints) {
        if (!this.hasRequiredBlocks()) {
            return;
        }
        for (int sourceChunkX = targetChunkX - 1; sourceChunkX <= targetChunkX + 1; ++sourceChunkX) {
            for (int sourceChunkZ = targetChunkZ - 1; sourceChunkZ <= targetChunkZ + 1; ++sourceChunkZ) {
                Random random = this.randomForChunk(sourceChunkX, sourceChunkZ);
                if (random.nextInt(FFDConfig.amethystGeodeRarity) != 0) continue;
                int originX = (sourceChunkX << 4) + random.nextInt(16);
                int originZ = (sourceChunkZ << 4) + random.nextInt(16);
                int originY = WorldGenAmethystGeodes.between(random, minimumY, maximumY);
                BlockPos origin = new BlockPos(originX, originY, originZ);
                long sourceKey = (long)sourceChunkX << 32 | (long)sourceChunkZ & 0xFFFFFFFFL;
                this.place(origin, random, access, validatePoints, sourceKey);
            }
        }
    }

    private void place(BlockPos origin, Random random, Access access, boolean validatePoints, long sourceKey) {
        int pointCount = WorldGenAmethystGeodes.between(random, FFDConfig.amethystGeodeDistributionMin, FFDConfig.amethystGeodeDistributionMax);
        double layerAdjustment = (double)pointCount / (double)FFDConfig.amethystGeodeOuterWallMax;
        double innerAir = WorldGenAmethystGeodes.inverseSqrt(1.7);
        double amethystLayer = WorldGenAmethystGeodes.inverseSqrt(2.2 + layerAdjustment);
        double calciteLayer = WorldGenAmethystGeodes.inverseSqrt(3.2 + layerAdjustment);
        double basaltLayer = WorldGenAmethystGeodes.inverseSqrt(4.2 + layerAdjustment);
        double crackSize = WorldGenAmethystGeodes.inverseSqrt(2.0 + random.nextDouble() / 2.0 + (pointCount > 3 ? layerAdjustment : 0.0));
        boolean generateCrack = random.nextFloat() < FFDConfig.amethystGeodeCrackChance;
        ArrayList<Point> points = new ArrayList<Point>(pointCount);
        int invalidPoints = 0;
        for (int i = 0; i < pointCount; ++i) {
            BlockPos pointPos = origin.func_177982_a(WorldGenAmethystGeodes.between(random, FFDConfig.amethystGeodeOuterWallMin, FFDConfig.amethystGeodeOuterWallMax), WorldGenAmethystGeodes.between(random, FFDConfig.amethystGeodeOuterWallMin, FFDConfig.amethystGeodeOuterWallMax), WorldGenAmethystGeodes.between(random, FFDConfig.amethystGeodeOuterWallMin, FFDConfig.amethystGeodeOuterWallMax));
            if (validatePoints && WorldGenAmethystGeodes.isInvalid(access.getState(pointPos)) && ++invalidPoints > 1) {
                return;
            }
            points.add(new Point(pointPos, WorldGenAmethystGeodes.between(random, FFDConfig.amethystGeodePointOffsetMin, FFDConfig.amethystGeodePointOffsetMax)));
        }
        ArrayList<BlockPos> crackPoints = new ArrayList<BlockPos>(3);
        if (generateCrack) {
            int crackOffset = pointCount * 2 + 1;
            switch (random.nextInt(4)) {
                case 0: {
                    WorldGenAmethystGeodes.addCrackPoints(crackPoints, origin, crackOffset, 0);
                    break;
                }
                case 1: {
                    WorldGenAmethystGeodes.addCrackPoints(crackPoints, origin, 0, crackOffset);
                    break;
                }
                case 2: {
                    WorldGenAmethystGeodes.addCrackPoints(crackPoints, origin, crackOffset, crackOffset);
                    break;
                }
                default: {
                    WorldGenAmethystGeodes.addCrackPoints(crackPoints, origin, 0, 0);
                }
            }
        }
        GeodeShape shape = validatePoints ? null : this.legacyShape(sourceKey, origin, points, crackPoints, basaltLayer);
        LinkedHashMap<BlockPos, IBlockState> staged = new LinkedHashMap<BlockPos, IBlockState>();
        HashSet<BlockPos> openedCracks = new HashSet<BlockPos>();
        ArrayList<BlockPos> potentialCrystals = new ArrayList<BlockPos>();
        int index = 0;
        for (int x = origin.func_177958_n() - 16; x <= origin.func_177958_n() + 16; ++x) {
            for (int y = origin.func_177956_o() - 16; y <= origin.func_177956_o() + 16; ++y) {
                for (int z = origin.func_177952_p() - 16; z <= origin.func_177952_p() + 16; ++z) {
                    double shellPotential;
                    int sampleIndex = index++;
                    BlockPos pos = shape == null ? new BlockPos(x, y, z) : null;
                    double noise = shape == null ? this.shapeNoise.sample(x, y, z) * 0.05 : 0.0;
                    double d = shellPotential = shape == null ? WorldGenAmethystGeodes.potential(pos, points, noise) : shape.shell[sampleIndex];
                    if (shellPotential < basaltLayer) continue;
                    if (pos == null) {
                        pos = new BlockPos(x, y, z);
                    }
                    if (shellPotential >= innerAir) {
                        WorldGenAmethystGeodes.stage(access, staged, pos, Blocks.field_150350_a.func_176223_P());
                        continue;
                    }
                    if (generateCrack) {
                        double d2 = shape == null ? WorldGenAmethystGeodes.potential(pos, crackPoints, 2, noise) : shape.cracks[sampleIndex];
                        if (d2 >= crackSize) {
                            WorldGenAmethystGeodes.stage(access, staged, pos, Blocks.field_150350_a.func_176223_P());
                            openedCracks.add(pos);
                            continue;
                        }
                    }
                    if (shellPotential >= amethystLayer) {
                        boolean budding = random.nextFloat() < FFDConfig.amethystGeodeBuddingChance;
                        WorldGenAmethystGeodes.stage(access, staged, pos, budding ? this.buddingAmethyst : this.amethystBlock);
                        if (!budding || !(random.nextFloat() < FFDConfig.amethystGeodeBudPlacementChance)) continue;
                        potentialCrystals.add(pos);
                        continue;
                    }
                    if (shellPotential >= calciteLayer) {
                        WorldGenAmethystGeodes.stage(access, staged, pos, this.calcite);
                        continue;
                    }
                    WorldGenAmethystGeodes.stage(access, staged, pos, this.smoothBasalt);
                }
            }
        }
        block9: for (BlockPos supportPos : potentialCrystals) {
            IBlockState crystal;
            if (!validatePoints && (!access.isTargetChunk(supportPos) || WorldGenAmethystGeodes.stateAt(access, staged, supportPos).func_177230_c() != this.buddingAmethyst.func_177230_c()) || (crystal = this.crystal(random.nextInt(4))) == null) continue;
            for (EnumFacing direction : DIRECTIONS) {
                BlockPos placePos = supportPos.func_177972_a(direction);
                IBlockState placeState = WorldGenAmethystGeodes.stateAt(access, staged, placePos);
                if (!WorldGenAmethystGeodes.canClusterGrowAt(placeState)) continue;
                IBlockState placed = WorldGenAmethystGeodes.withProperty(crystal, "level", "0");
                placed = WorldGenAmethystGeodes.withProperty(placed, "facing", direction.func_176610_l());
                placed = WorldGenAmethystGeodes.withProperty(placed, "waterlogged", Boolean.toString(WorldGenAmethystGeodes.isSourceWater(placeState)));
                staged.put(placePos, placed);
                continue block9;
            }
        }
        WorldGenAmethystGeodes.commit(access, staged, openedCracks);
    }

    private GeodeShape legacyShape(long sourceKey, BlockPos origin, List<Point> points, List<BlockPos> crackPoints, double basaltLayer) {
        GeodeShape shape = this.legacyShapes.get(sourceKey);
        if (shape != null && shape.matches(origin, points, crackPoints, basaltLayer)) {
            return shape;
        }
        int length = 35937;
        double[] shell = new double[length];
        double[] cracks = crackPoints.isEmpty() ? null : new double[length];
        int index = 0;
        for (int x = origin.func_177958_n() - 16; x <= origin.func_177958_n() + 16; ++x) {
            for (int y = origin.func_177956_o() - 16; y <= origin.func_177956_o() + 16; ++y) {
                for (int z = origin.func_177952_p() - 16; z <= origin.func_177952_p() + 16; ++z) {
                    BlockPos pos = new BlockPos(x, y, z);
                    double noise = this.shapeNoise.sample(x, y, z) * 0.05;
                    shell[index] = WorldGenAmethystGeodes.potential(pos, points, noise);
                    if (cracks != null && shell[index] >= basaltLayer) {
                        cracks[index] = WorldGenAmethystGeodes.potential(pos, crackPoints, 2, noise);
                    }
                    ++index;
                }
            }
        }
        shape = new GeodeShape(origin, points, crackPoints, basaltLayer, shell, cracks);
        this.legacyShapes.put(sourceKey, shape);
        return shape;
    }

    private static void commit(Access access, Map<BlockPos, IBlockState> staged, Set<BlockPos> openedCracks) {
        for (Map.Entry<BlockPos, IBlockState> entry : staged.entrySet()) {
            BlockPos pos = entry.getKey();
            if (!access.isTargetChunk(pos)) continue;
            IBlockState state = entry.getValue();
            access.setState(pos, state);
            if (!WorldGenAmethystGeodes.isWaterlogged(state)) continue;
            access.markFluidUpdate(pos);
        }
        for (BlockPos crack : openedCracks) {
            for (EnumFacing direction : DIRECTIONS) {
                IBlockState state;
                BlockPos adjacent = crack.func_177972_a(direction);
                if (!access.isTargetChunk(adjacent) || !WorldGenAmethystGeodes.isFluid(state = WorldGenAmethystGeodes.stateAt(access, staged, adjacent)) && !WorldGenAmethystGeodes.isWaterlogged(state)) continue;
                access.markFluidUpdate(adjacent);
            }
        }
    }

    private static void stage(Access access, Map<BlockPos, IBlockState> staged, BlockPos pos, IBlockState state) {
        if (WorldGenAmethystGeodes.canReplace(WorldGenAmethystGeodes.stateAt(access, staged, pos))) {
            staged.put(pos, state);
        }
    }

    private static IBlockState stateAt(Access access, Map<BlockPos, IBlockState> staged, BlockPos pos) {
        IBlockState state = staged.get(pos);
        return state == null ? access.getState(pos) : state;
    }

    private static boolean canReplace(IBlockState state) {
        Block block = state.func_177230_c();
        return block != Blocks.field_150357_h && block != Blocks.field_150474_ac && block != Blocks.field_150486_ae && block != Blocks.field_150378_br;
    }

    private static boolean isInvalid(IBlockState state) {
        Block block = state.func_177230_c();
        return block == Blocks.field_150350_a || block == Blocks.field_150357_h || block == Blocks.field_150355_j || block == Blocks.field_150358_i || block == Blocks.field_150353_l || block == Blocks.field_150356_k || block == Blocks.field_150432_aD || block == Blocks.field_150403_cj;
    }

    private static boolean canClusterGrowAt(IBlockState state) {
        return state.func_177230_c() == Blocks.field_150350_a || WorldGenAmethystGeodes.isSourceWater(state);
    }

    private static boolean isSourceWater(IBlockState state) {
        Block block = state.func_177230_c();
        return (block == Blocks.field_150355_j || block == Blocks.field_150358_i) && state.func_177227_a().contains(BlockLiquid.field_176367_b) && (Integer)state.func_177229_b((IProperty)BlockLiquid.field_176367_b) == 0;
    }

    private static boolean isFluid(IBlockState state) {
        Block block = state.func_177230_c();
        return block == Blocks.field_150355_j || block == Blocks.field_150358_i || block == Blocks.field_150353_l || block == Blocks.field_150356_k;
    }

    private static double potential(BlockPos pos, List<Point> points, double noise) {
        double sum = 0.0;
        for (Point point : points) {
            double dx = pos.func_177958_n() - point.pos.func_177958_n();
            double dy = pos.func_177956_o() - point.pos.func_177956_o();
            double dz = pos.func_177952_p() - point.pos.func_177952_p();
            sum += WorldGenAmethystGeodes.inverseSqrt(dx * dx + dy * dy + dz * dz + (double)point.offset) + noise;
        }
        return sum;
    }

    private static double potential(BlockPos pos, List<BlockPos> points, int offset, double noise) {
        double sum = 0.0;
        for (BlockPos point : points) {
            double dx = pos.func_177958_n() - point.func_177958_n();
            double dy = pos.func_177956_o() - point.func_177956_o();
            double dz = pos.func_177952_p() - point.func_177952_p();
            sum += WorldGenAmethystGeodes.inverseSqrt(dx * dx + dy * dy + dz * dz + (double)offset) + noise;
        }
        return sum;
    }

    private static void addCrackPoints(List<BlockPos> points, BlockPos origin, int x, int z) {
        points.add(origin.func_177982_a(x, 7, z));
        points.add(origin.func_177982_a(x, 5, z));
        points.add(origin.func_177982_a(x, 1, z));
    }

    private IBlockState crystal(int index) {
        return this.crystals[index];
    }

    private boolean hasRequiredBlocks() {
        return this.amethystBlock != null && this.buddingAmethyst != null && this.calcite != null && this.smoothBasalt != null;
    }

    private static IBlockState resolve(Block local, String path) {
        if (FFDConfig.amethystMode == FFDConfig.FeatureMode.DISABLED) {
            return null;
        }
        if (FFDItems.isBlockRegistered(local)) {
            return local.func_176223_P();
        }
        return FFDCompat.getExternalBlockState(FFDCompat.Feature.AMETHYST, path);
    }

    private static IBlockState withProperty(IBlockState state, String name, String value) {
        for (IProperty property : state.func_177227_a()) {
            Optional parsed;
            if (!name.equals(property.func_177701_a()) || !(parsed = property.func_185929_b(value)).isPresent()) continue;
            return state.func_177226_a(property, (Comparable)parsed.get());
        }
        return state;
    }

    private static boolean isWaterlogged(IBlockState state) {
        if (BlockAmethystCluster.isWaterlogged(state)) {
            return true;
        }
        for (IProperty property : state.func_177227_a()) {
            if (!"waterlogged".equals(property.func_177701_a()) || !Boolean.TRUE.equals(state.func_177229_b(property))) continue;
            return true;
        }
        return false;
    }

    private Random randomForChunk(int chunkX, int chunkZ) {
        long seed = (long)chunkX * this.xSeed + (long)chunkZ * this.zSeed ^ this.worldSeed ^ 0x4F9939F508L;
        return new Random(seed);
    }

    private static int between(Random random, int min, int max) {
        return min + random.nextInt(max - min + 1);
    }

    private static long odd(long value) {
        return value / 2L * 2L + 1L;
    }

    private static double inverseSqrt(double value) {
        return 1.0 / Math.sqrt(value);
    }

    private static final class GeodeShape {
        private final BlockPos origin;
        private final List<Point> points;
        private final List<BlockPos> crackPoints;
        private final double basaltLayer;
        private final double[] shell;
        private final double[] cracks;

        private GeodeShape(BlockPos origin, List<Point> points, List<BlockPos> crackPoints, double basaltLayer, double[] shell, double[] cracks) {
            this.origin = origin;
            this.points = points;
            this.crackPoints = crackPoints;
            this.basaltLayer = basaltLayer;
            this.shell = shell;
            this.cracks = cracks;
        }

        private boolean matches(BlockPos candidateOrigin, List<Point> candidatePoints, List<BlockPos> candidateCracks, double candidateBasaltLayer) {
            if (!this.origin.equals((Object)candidateOrigin) || this.basaltLayer != candidateBasaltLayer || this.points.size() != candidatePoints.size() || !this.crackPoints.equals(candidateCracks)) {
                return false;
            }
            for (int index = 0; index < this.points.size(); ++index) {
                if (this.points.get(index).pos.equals((Object)candidatePoints.get(index).pos) && this.points.get(index).offset == candidatePoints.get(index).offset) continue;
                return false;
            }
            return true;
        }
    }

    private static final class Point {
        private final BlockPos pos;
        private final int offset;

        private Point(BlockPos pos, int offset) {
            this.pos = pos;
            this.offset = offset;
        }
    }

    public static interface Access {
        public IBlockState getState(BlockPos var1);

        public boolean isTargetChunk(BlockPos var1);

        public void setState(BlockPos var1, IBlockState var2);

        public void markFluidUpdate(BlockPos var1);
    }
}

