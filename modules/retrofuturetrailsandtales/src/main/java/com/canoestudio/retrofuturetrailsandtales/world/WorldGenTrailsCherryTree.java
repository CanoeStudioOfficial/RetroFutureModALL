package com.canoestudio.retrofuturetrailsandtales.world;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;

import net.minecraft.block.Block;
import net.minecraft.block.BlockRotatedPillar;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

import com.canoestudio.retrofuturecore.core.RFCHeightHooks;
import com.canoestudio.retrofuturecore.api.WaterloggedBlockApi;
import com.canoestudio.retrofuturecore.common.worldgen
        .BeeNestTreeGeneration;
import com.canoestudio.retrofuturetrailsandtales.TrailsBlocks;
import com.canoestudio.retrofuturetrailsandtales.block.TrailsCherryLeaves;
import com.canoestudio.retrofuturetrailsandtales.block
        .TrailsCherrySaplingBlock;

public final class WorldGenTrailsCherryTree extends WorldGenerator {
    public static final WorldGenTrailsCherryTree INSTANCE =
            new WorldGenTrailsCherryTree();
    private static final int FLAGS = 18;

    private WorldGenTrailsCherryTree() {
        super(false);
    }

    @Override
    public boolean generate(World world, Random random,
                            BlockPos origin) {
        int height = 7 + random.nextInt(2) + random.nextInt(1);
        if (origin.getY() <= RFCHeightHooks.minY(world)
                || origin.getY() + height + 2
                >= RFCHeightHooks.maxYExclusive(world)) {
            return false;
        }
        IBlockState root = world.getBlockState(origin);
        if (!isTreeReplaceable(world, origin)
                && root.getBlock() != TrailsBlocks.CHERRY_SAPLING
                || !((TrailsCherrySaplingBlock)
                TrailsBlocks.CHERRY_SAPLING).canBlockStay(
                        world, origin, root)) {
            return false;
        }
        if (maxFreeTreeHeight(world, origin, height) < height) {
            return false;
        }
        int firstBranchStart = Math.max(
                0, height - 1 - 4 + random.nextInt(2));
        int secondBranchStart = Math.max(
                0, height - 1 - 4 + random.nextInt(1));
        if (secondBranchStart >= firstBranchStart) {
            secondBranchStart++;
        }
        int branchCount = 1 + random.nextInt(3);
        boolean topCrown = branchCount == 3;
        boolean secondBranch = branchCount >= 2;
        int trunkHeight = topCrown ? height
                : secondBranch
                ? Math.max(firstBranchStart, secondBranchStart) + 1
                : firstBranchStart + 1;
        LinkedHashMap<BlockPos, EnumFacing.Axis> logs =
                new LinkedHashMap<>();
        for (int y = 0; y < trunkHeight; y++) {
            logs.put(origin.up(y), EnumFacing.Axis.Y);
        }
        ArrayList<BlockPos> crowns = new ArrayList<>(branchCount);
        if (topCrown) {
            crowns.add(origin.up(trunkHeight));
        }
        EnumFacing direction =
                EnumFacing.byHorizontalIndex(random.nextInt(4));
        crowns.add(buildBranch(random, origin, logs, direction,
                height, firstBranchStart,
                firstBranchStart < trunkHeight - 1));
        if (secondBranch) {
            crowns.add(buildBranch(random, origin, logs,
                    direction.getOpposite(), height, secondBranchStart,
                    secondBranchStart < trunkHeight - 1));
        }
        for (Map.Entry<BlockPos, EnumFacing.Axis> entry
                : logs.entrySet()) {
            placeLog(world, origin, entry.getKey(),
                    entry.getValue());
        }
        Set<BlockPos> leaves = new HashSet<>();
        for (BlockPos crown : crowns) {
            placeCrown(world, random, crown, leaves);
        }
        return true;
    }

    private static int maxFreeTreeHeight(World world,
                                         BlockPos origin, int height) {
        BlockPos.MutableBlockPos cursor =
                new BlockPos.MutableBlockPos();
        for (int y = 0; y <= height + 1; y++) {
            int radius = y < 1 ? 0 : 2;
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    cursor.setPos(origin.getX() + dx,
                            origin.getY() + y, origin.getZ() + dz);
                    if (world.isBlockLoaded(cursor)
                            && isTreeReplaceable(world, cursor)) {
                        continue;
                    }
                    return y - 2;
                }
            }
        }
        return height;
    }

    private static BlockPos buildBranch(
            Random random, BlockPos origin,
            Map<BlockPos, EnumFacing.Axis> logs,
            EnumFacing direction, int height, int start,
            boolean doubleBranch) {
        int endY = height - 1 - 1 + random.nextInt(2);
        boolean extended = doubleBranch || endY < start;
        int length = 2 + random.nextInt(3)
                + (extended ? 1 : 0);
        BlockPos end = origin.offset(direction, length).up(endY);
        BlockPos cursor = origin.up(start);
        int initialLogs = extended ? 2 : 1;
        for (int index = 0; index < initialLogs; index++) {
            cursor = cursor.offset(direction);
            logs.put(cursor, direction.getAxis());
        }
        EnumFacing vertical =
                end.getY() > cursor.getY()
                        ? EnumFacing.UP : EnumFacing.DOWN;
        while (!cursor.equals(end)) {
            int distance = manhattan(cursor, end);
            float verticalChance = distance == 0 ? 0.0F
                    : (float) Math.abs(end.getY() - cursor.getY())
                    / distance;
            boolean moveVertically =
                    random.nextFloat() < verticalChance;
            cursor = moveVertically
                    ? cursor.offset(vertical)
                    : cursor.offset(direction);
            logs.put(cursor,
                    moveVertically ? EnumFacing.Axis.Y
                            : direction.getAxis());
        }
        return end.up();
    }

    private static void placeCrown(World world, Random random,
                                   BlockPos center,
                                   Set<BlockPos> leaves) {
        placeLeavesRow(world, random, center, 1, 2, leaves);
        placeLeavesRow(world, random, center, 2, 1, leaves);
        placeLeavesRow(world, random, center, 3, 0, leaves);
        placeLeavesRowWithHanging(world, random, center, 3, -1,
                leaves);
        placeLeavesRowWithHanging(world, random, center, 2, -2,
                leaves);
    }

    private static void placeLeavesRow(World world, Random random,
                                       BlockPos center, int radius,
                                       int localY,
                                       Set<BlockPos> leaves) {
        for (int x = -radius; x <= radius; x++) {
            for (int z = -radius; z <= radius; z++) {
                if (shouldSkip(random, x, localY, z, radius)) {
                    continue;
                }
                placeLeaf(world, center.add(x, localY, z), leaves);
            }
        }
    }

    private static boolean shouldSkip(Random random, int x, int y,
                                      int z, int radius) {
        int localX = Math.abs(x);
        int localZ = Math.abs(z);
        if (y == -1 && (localX == radius || localZ == radius)
                && random.nextFloat() < 0.25F) {
            return true;
        }
        boolean corner = localX == radius && localZ == radius;
        if (radius > 2) {
            return corner || localX + localZ > radius * 2 - 2
                    && random.nextFloat() < 0.25F;
        }
        return corner && random.nextFloat() < 0.25F;
    }

    private static void placeLeavesRowWithHanging(
            World world, Random random, BlockPos center, int radius,
            int localY, Set<BlockPos> leaves) {
        placeLeavesRow(world, random, center, radius, localY, leaves);
        BlockPos anchor = center.down();
        for (EnumFacing side : EnumFacing.Plane.HORIZONTAL) {
            EnumFacing clockwise = side.rotateY();
            int start = clockwise.getAxisDirection()
                    == EnumFacing.AxisDirection.POSITIVE
                    ? radius : radius;
            BlockPos.MutableBlockPos cursor =
                    new BlockPos.MutableBlockPos(center.getX(),
                            center.getY() + localY - 1,
                            center.getZ());
            cursor.move(clockwise, start).move(side, -radius);
            for (int offset = -radius; offset < radius; offset++) {
                cursor.move(EnumFacing.UP);
                boolean hasLeafAbove = leaves.contains(cursor.toImmutable());
                cursor.move(EnumFacing.DOWN);
                if (hasLeafAbove && tryExtension(world, random,
                        anchor, cursor, 0.16666667F, leaves)) {
                    cursor.move(EnumFacing.DOWN);
                    tryExtension(world, random, anchor, cursor,
                            0.33333334F, leaves);
                    cursor.move(EnumFacing.UP);
                }
                cursor.move(side);
            }
        }
    }

    private static boolean tryExtension(
            World world, Random random, BlockPos anchor,
            BlockPos.MutableBlockPos pos, float chance,
            Set<BlockPos> leaves) {
        if (manhattan(pos, anchor) >= 7
                || random.nextFloat() > chance) {
            return false;
        }
        return placeLeaf(world, pos, leaves);
    }

    private static boolean placeLeaf(World world, BlockPos pos,
                                     Set<BlockPos> leaves) {
        if (!world.isBlockLoaded(pos)
                || !isTreeReplaceable(world, pos)) {
            return false;
        }
        BlockPos immutable = pos.toImmutable();
        leaves.add(immutable);
        IBlockState leaf = TrailsBlocks.CHERRY_LEAVES.getDefaultState();
        if (WaterloggedBlockApi.isWaterSource(world, pos)) {
            leaf = leaf.withProperty(TrailsCherryLeaves.WATERLOGGED, true);
        }
        world.setBlockState(immutable, leaf, FLAGS);
        BeeNestTreeGeneration.recordPlacement(world, immutable, leaf);
        return true;
    }

    private static void placeLog(World world, BlockPos origin,
                                 BlockPos pos, EnumFacing.Axis axis) {
        if (!world.isBlockLoaded(pos)) {
            return;
        }
        IBlockState current = world.getBlockState(pos);
        if (!(isTreeReplaceable(world, pos)
                || pos.equals(origin)
                && current.getBlock()
                == TrailsBlocks.CHERRY_SAPLING)) {
            return;
        }
        IBlockState log = TrailsBlocks.CHERRY_LOG
                .getDefaultState().withProperty(
                        BlockRotatedPillar.AXIS, axis);
        world.setBlockState(pos, log, FLAGS);
        BeeNestTreeGeneration.recordPlacement(world, pos, log);
    }

    private static boolean isTreeReplaceable(World world,
                                             BlockPos pos) {
        IBlockState state = world.getBlockState(pos);
        Block block = state.getBlock();
        return world.isAirBlock(pos)
                || block.isLeaves(state, world, pos)
                || block.isReplaceable(world, pos)
                || state.getMaterial() == Material.PLANTS
                || state.getMaterial() == Material.VINE
                || state.getMaterial() == Material.WATER
                || block == Blocks.DEADBUSH
                || WaterloggedBlockApi.containsWater(state);
    }

    private static int manhattan(BlockPos first, BlockPos second) {
        return Math.abs(first.getX() - second.getX())
                + Math.abs(first.getY() - second.getY())
                + Math.abs(first.getZ() - second.getZ());
    }
}
