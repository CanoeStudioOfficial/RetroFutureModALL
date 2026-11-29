/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockRotatedPillar
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.EnumFacing$AxisDirection
 *  net.minecraft.util.EnumFacing$Plane
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.gen.feature.WorldGenerator
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRotatedPillar;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.block.BlockModernLeaves;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.worldgen.BeeNestTreeGeneration;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class WorldGenCherryTree
extends WorldGenerator {
    public static final WorldGenCherryTree INSTANCE = new WorldGenCherryTree();
    private static final int WORLDGEN_FLAGS = 18;
    private static final float WIDE_BOTTOM_LAYER_HOLE_CHANCE = 0.25f;
    private static final float CORNER_HOLE_CHANCE = 0.25f;
    private static final float HANGING_LEAVES_CHANCE = 0.16666667f;
    private static final float HANGING_LEAVES_EXTENSION_CHANCE = 0.33333334f;

    private WorldGenCherryTree() {
        super(false);
    }

    public boolean func_180709_b(World world, Random random, BlockPos origin) {
        boolean hasSecondBranch;
        int branchCount;
        int height = 7 + random.nextInt(2) + random.nextInt(1);
        if (origin.func_177956_o() <= FFDHeightHooks.minY(world) || origin.func_177956_o() + height + 2 >= FFDHeightHooks.maxYExclusive(world)) {
            return false;
        }
        IBlockState root = world.func_180495_p(origin);
        if (!WorldGenCherryTree.isTreeReplaceable(world, origin) && root.func_177230_c() != FFDBlocks.CHERRY_SAPLING || !FFDBlocks.CHERRY_SAPLING.func_180671_f(world, origin, root)) {
            return false;
        }
        if (WorldGenCherryTree.getMaxFreeTreeHeight(world, origin, height) < height) {
            return false;
        }
        int firstBranchStart = Math.max(0, height - 1 - 4 + random.nextInt(2));
        int secondBranchStart = Math.max(0, height - 1 - 4 + random.nextInt(1));
        if (secondBranchStart >= firstBranchStart) {
            ++secondBranchStart;
        }
        boolean hasTopCrown = (branchCount = 1 + random.nextInt(3)) == 3;
        boolean bl = hasSecondBranch = branchCount >= 2;
        int trunkHeight = hasTopCrown ? height : (hasSecondBranch ? Math.max(firstBranchStart, secondBranchStart) + 1 : firstBranchStart + 1);
        LinkedHashMap<BlockPos, EnumFacing.Axis> logs = new LinkedHashMap<BlockPos, EnumFacing.Axis>();
        for (int y = 0; y < trunkHeight; ++y) {
            logs.put(origin.func_177981_b(y), EnumFacing.Axis.Y);
        }
        ArrayList<BlockPos> crowns = new ArrayList<BlockPos>(branchCount);
        if (hasTopCrown) {
            crowns.add(origin.func_177981_b(trunkHeight));
        }
        EnumFacing direction = EnumFacing.func_176731_b((int)random.nextInt(4));
        crowns.add(WorldGenCherryTree.buildBranch(random, origin, logs, direction, height, firstBranchStart, firstBranchStart < trunkHeight - 1));
        if (hasSecondBranch) {
            crowns.add(WorldGenCherryTree.buildBranch(random, origin, logs, direction.func_176734_d(), height, secondBranchStart, secondBranchStart < trunkHeight - 1));
        }
        for (Map.Entry entry : logs.entrySet()) {
            WorldGenCherryTree.placeLog(world, origin, (BlockPos)entry.getKey(), (EnumFacing.Axis)entry.getValue());
        }
        HashSet<BlockPos> leaves = new HashSet<BlockPos>();
        for (BlockPos crown : crowns) {
            WorldGenCherryTree.placeCrown(world, random, crown, leaves);
        }
        return true;
    }

    private static int getMaxFreeTreeHeight(World world, BlockPos origin, int height) {
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (int y = 0; y <= height + 1; ++y) {
            int radius = y < 1 ? 0 : 2;
            for (int dx = -radius; dx <= radius; ++dx) {
                for (int dz = -radius; dz <= radius; ++dz) {
                    cursor.func_181079_c(origin.func_177958_n() + dx, origin.func_177956_o() + y, origin.func_177952_p() + dz);
                    if (world.func_175667_e((BlockPos)cursor) && WorldGenCherryTree.isFreeTrunkPosition(world, (BlockPos)cursor)) continue;
                    return y - 2;
                }
            }
        }
        return height;
    }

    private static BlockPos buildBranch(Random random, BlockPos origin, Map<BlockPos, EnumFacing.Axis> logs, EnumFacing direction, int height, int start, boolean doubleBranch) {
        EnumFacing verticalDirection;
        int endY = height - 1 - 1 + random.nextInt(2);
        boolean extended = doubleBranch || endY < start;
        int horizontalLength = 2 + random.nextInt(3) + (extended ? 1 : 0);
        BlockPos end = origin.func_177967_a(direction, horizontalLength).func_177981_b(endY);
        BlockPos cursor = origin.func_177981_b(start);
        int initialLogs = extended ? 2 : 1;
        for (int index = 0; index < initialLogs; ++index) {
            cursor = cursor.func_177972_a(direction);
            logs.put(cursor, direction.func_176740_k());
        }
        EnumFacing enumFacing = verticalDirection = end.func_177956_o() > cursor.func_177956_o() ? EnumFacing.UP : EnumFacing.DOWN;
        while (!cursor.equals((Object)end)) {
            int distance = WorldGenCherryTree.manhattanDistance(cursor, end);
            float verticalChance = (float)Math.abs(end.func_177956_o() - cursor.func_177956_o()) / (float)distance;
            boolean moveVertically = random.nextFloat() < verticalChance;
            cursor = moveVertically ? cursor.func_177972_a(verticalDirection) : cursor.func_177972_a(direction);
            logs.put(cursor, moveVertically ? EnumFacing.Axis.Y : direction.func_176740_k());
        }
        return end.func_177984_a();
    }

    private static void placeCrown(World world, Random random, BlockPos center, Set<BlockPos> leaves) {
        WorldGenCherryTree.placeLeavesRow(world, random, center, 1, 2, false, leaves);
        WorldGenCherryTree.placeLeavesRow(world, random, center, 2, 1, false, leaves);
        WorldGenCherryTree.placeLeavesRow(world, random, center, 3, 0, false, leaves);
        WorldGenCherryTree.placeLeavesRowWithHangingLeaves(world, random, center, 3, -1, false, leaves);
        WorldGenCherryTree.placeLeavesRowWithHangingLeaves(world, random, center, 2, -2, false, leaves);
    }

    private static void placeLeavesRow(World world, Random random, BlockPos center, int radius, int localY, boolean large, Set<BlockPos> leaves) {
        int positiveLimit = radius + (large ? 1 : 0);
        for (int x = -radius; x <= positiveLimit; ++x) {
            for (int z = -radius; z <= positiveLimit; ++z) {
                if (WorldGenCherryTree.shouldSkipLocation(random, x, localY, z, radius)) continue;
                WorldGenCherryTree.placeLeaf(world, center.func_177982_a(x, localY, z), leaves);
            }
        }
    }

    private static boolean shouldSkipLocation(Random random, int x, int y, int z, int radius) {
        boolean corner;
        int localX = Math.abs(x);
        int localZ = Math.abs(z);
        if (y == -1 && (localX == radius || localZ == radius) && random.nextFloat() < 0.25f) {
            return true;
        }
        boolean bl = corner = localX == radius && localZ == radius;
        if (radius > 2) {
            return corner || localX + localZ > radius * 2 - 2 && random.nextFloat() < 0.25f;
        }
        return corner && random.nextFloat() < 0.25f;
    }

    private static void placeLeavesRowWithHangingLeaves(World world, Random random, BlockPos center, int radius, int localY, boolean large, Set<BlockPos> leaves) {
        WorldGenCherryTree.placeLeavesRow(world, random, center, radius, localY, large, leaves);
        int extra = large ? 1 : 0;
        BlockPos anchor = center.func_177977_b();
        for (EnumFacing side : EnumFacing.Plane.HORIZONTAL) {
            EnumFacing clockwise = side.func_176746_e();
            int start = clockwise.func_176743_c() == EnumFacing.AxisDirection.POSITIVE ? radius + extra : radius;
            BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos(center.func_177958_n(), center.func_177956_o() + localY - 1, center.func_177952_p());
            cursor.func_189534_c(clockwise, start).func_189534_c(side, -radius);
            for (int offset = -radius; offset < radius + extra; ++offset) {
                cursor.func_189536_c(EnumFacing.UP);
                boolean hasLeafAbove = leaves.contains(cursor.func_185334_h());
                cursor.func_189536_c(EnumFacing.DOWN);
                if (hasLeafAbove && WorldGenCherryTree.tryPlaceExtension(world, random, anchor, cursor, 0.16666667f, leaves)) {
                    cursor.func_189536_c(EnumFacing.DOWN);
                    WorldGenCherryTree.tryPlaceExtension(world, random, anchor, cursor, 0.33333334f, leaves);
                    cursor.func_189536_c(EnumFacing.UP);
                }
                cursor.func_189536_c(side);
            }
        }
    }

    private static boolean tryPlaceExtension(World world, Random random, BlockPos anchor, BlockPos.MutableBlockPos pos, float chance, Set<BlockPos> leaves) {
        if (WorldGenCherryTree.manhattanDistance((BlockPos)pos, anchor) >= 7 || random.nextFloat() > chance) {
            return false;
        }
        return WorldGenCherryTree.placeLeaf(world, (BlockPos)pos, leaves);
    }

    private static boolean placeLeaf(World world, BlockPos pos, Set<BlockPos> leaves) {
        if (!world.func_175667_e(pos) || !WorldGenCherryTree.isTreeReplaceable(world, pos)) {
            return false;
        }
        IBlockState leaf = FFDBlocks.CHERRY_LEAVES.func_176223_P();
        if (WaterloggedBlockApi.isWaterSource((IBlockAccess)world, pos)) {
            leaf = leaf.func_177226_a((IProperty)BlockModernLeaves.WATERLOGGED, (Comparable)Boolean.valueOf(true));
        }
        BlockPos immutable = pos.func_185334_h();
        leaves.add(immutable);
        world.func_180501_a(immutable, leaf, 18);
        BeeNestTreeGeneration.recordPlacement(world, immutable, leaf);
        return true;
    }

    private static void placeLog(World world, BlockPos origin, BlockPos pos, EnumFacing.Axis axis) {
        if (!world.func_175667_e(pos)) {
            return;
        }
        IBlockState current = world.func_180495_p(pos);
        if (!(WorldGenCherryTree.isTreeReplaceable(world, pos) || pos.equals((Object)origin) && current.func_177230_c() == FFDBlocks.CHERRY_SAPLING)) {
            return;
        }
        IBlockState log = FFDBlocks.CHERRY_LOG.func_176223_P().func_177226_a((IProperty)BlockRotatedPillar.field_176298_M, (Comparable)axis);
        world.func_180501_a(pos, log, 18);
        BeeNestTreeGeneration.recordPlacement(world, pos, log);
    }

    private static boolean isTreeReplaceable(World world, BlockPos pos) {
        IBlockState state = world.func_180495_p(pos);
        Block block = state.func_177230_c();
        return world.func_175623_d(pos) || block.isLeaves(state, (IBlockAccess)world, pos) || block.func_176200_f((IBlockAccess)world, pos) || state.func_185904_a() == Material.field_151585_k || state.func_185904_a() == Material.field_151582_l || state.func_185904_a() == Material.field_151586_h || block == Blocks.field_150395_bd || WaterloggedBlockApi.containsWater(state);
    }

    private static boolean isFreeTrunkPosition(World world, BlockPos pos) {
        return WorldGenCherryTree.isTreeReplaceable(world, pos);
    }

    private static int manhattanDistance(BlockPos first, BlockPos second) {
        return Math.abs(first.func_177958_n() - second.func_177958_n()) + Math.abs(first.func_177956_o() - second.func_177956_o()) + Math.abs(first.func_177952_p() - second.func_177952_p());
    }
}

