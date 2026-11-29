/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockVine
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Plane
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.gen.feature.WorldGenerator
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.BlockVine;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.block.BlockMangroveRoots;
import xy177.farmersfuturedelight.common.block.BlockModernLeaves;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.worldgen.BeeNestTreeGeneration;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class WorldGenMangroveTree
extends WorldGenerator {
    private static final WorldGenMangroveTree SHORT_TREE = new WorldGenMangroveTree(false);
    private static final WorldGenMangroveTree TALL_TREE = new WorldGenMangroveTree(true);
    private static final int FLAGS = 18;
    private static final int MAX_ROOT_WIDTH = 8;
    private static final int MAX_ROOT_LENGTH = 15;
    private final boolean tall;

    private WorldGenMangroveTree(boolean tall) {
        this.tall = tall;
    }

    public static boolean generate(World world, Random random, BlockPos base, boolean tall) {
        return BeeNestTreeGeneration.generate(tall ? TALL_TREE : SHORT_TREE, world, random, base, 0.01f);
    }

    public boolean func_180709_b(World world, Random random, BlockPos base) {
        int height;
        if (!FFDBlocks.MANGROVE_PROPAGULE.func_180671_f(world, base, FFDBlocks.MANGROVE_PROPAGULE.func_176223_P())) {
            return false;
        }
        BlockPos trunk = base.func_177981_b(this.tall ? 3 + random.nextInt(5) : 1 + random.nextInt(3));
        if (!WorldGenMangroveTree.hasTrunkClearance(world, trunk, height = (this.tall ? 4 : 2) + random.nextInt(2) + random.nextInt(this.tall ? 10 : 5), this.tall ? 3 : 2)) {
            return false;
        }
        LinkedHashSet<BlockPos> roots = new LinkedHashSet<BlockPos>();
        Object middle = base;
        while (middle.func_177956_o() < trunk.func_177956_o()) {
            if (!WorldGenMangroveTree.canGrow(world, (BlockPos)middle, true)) {
                return false;
            }
            middle = middle.func_177984_a();
        }
        roots.add(trunk.func_177977_b());
        for (Object direction : EnumFacing.Plane.HORIZONTAL) {
            LinkedHashSet<BlockPos> branch;
            BlockPos start = trunk.func_177972_a((EnumFacing)direction);
            if (!WorldGenMangroveTree.traceRoot(world, random, start, trunk, (EnumFacing)direction, branch = new LinkedHashSet<BlockPos>(), 0)) {
                return false;
            }
            roots.addAll(branch);
        }
        IBlockState baseState = world.func_180495_p(base);
        if (baseState.func_177230_c() == FFDBlocks.MANGROVE_PROPAGULE && !roots.contains(base)) {
            WaterloggedBlockApi.restoreFluid(world, base, baseState, 18);
        }
        for (BlockPos root : roots) {
            WorldGenMangroveTree.placeRoot(world, random, root);
        }
        IBlockState log = FFDBlocks.MANGROVE_LOG.func_176223_P();
        ArrayList<BlockPos> foliage = new ArrayList<BlockPos>();
        for (int layer = 0; layer < height; ++layer) {
            BlockPos current = trunk.func_177981_b(layer);
            world.func_180501_a(current, log, 18);
            BeeNestTreeGeneration.recordPlacement(world, current, log);
            if (layer >= height - 1 || !(random.nextFloat() < 0.5f)) continue;
            EnumFacing facing = EnumFacing.func_176731_b((int)random.nextInt(4));
            WorldGenMangroveTree.placeBranch(world, random, current, facing, height, this.tall, log, foliage);
        }
        foliage.add(trunk.func_177981_b(height));
        Set<BlockPos> leaves = WorldGenMangroveTree.placeLeaves(world, random, foliage);
        WorldGenMangroveTree.decorate(world, random, leaves);
        return true;
    }

    private static boolean hasTrunkClearance(World world, BlockPos trunk, int height, int flareHeight) {
        if (FFDHeightHooks.isOutsideBuildHeight(world, trunk.func_177981_b(height + 1))) {
            return false;
        }
        for (int layer = 0; layer <= height + 1; ++layer) {
            int radius = layer < flareHeight ? 0 : 2;
            for (int dx = -radius; dx <= radius; ++dx) {
                for (int dz = -radius; dz <= radius; ++dz) {
                    if (WorldGenMangroveTree.canGrow(world, trunk.func_177982_a(dx, layer, dz), false)) continue;
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean traceRoot(World world, Random random, BlockPos current, BlockPos trunk, EnumFacing facing, Set<BlockPos> branch, int length) {
        if (!WorldGenMangroveTree.canGrow(world, current, true) || branch.contains(current)) {
            return true;
        }
        if (length >= 15 || branch.size() > 15) {
            return false;
        }
        branch.add(current);
        int distance = Math.abs(current.func_177958_n() - trunk.func_177958_n()) + Math.abs(current.func_177956_o() - trunk.func_177956_o()) + Math.abs(current.func_177952_p() - trunk.func_177952_p());
        if (distance > 8) {
            return WorldGenMangroveTree.traceRoot(world, random, current.func_177977_b(), trunk, facing, branch, length + 1);
        }
        if (distance > 5) {
            boolean fork = random.nextFloat() < 0.2f;
            return WorldGenMangroveTree.traceRoot(world, random, current.func_177977_b(), trunk, facing, branch, length + 1) && (!fork || WorldGenMangroveTree.traceRoot(world, random, current.func_177972_a(facing).func_177977_b(), trunk, facing, branch, length + 1));
        }
        BlockPos next = random.nextFloat() < 0.2f || !random.nextBoolean() ? current.func_177977_b() : current.func_177972_a(facing);
        return WorldGenMangroveTree.traceRoot(world, random, next, trunk, facing, branch, length + 1);
    }

    private static void placeRoot(World world, Random random, BlockPos pos) {
        Block current = world.func_180495_p(pos).func_177230_c();
        if (current == FFDBlocks.MUD || current == FFDBlocks.MUDDY_MANGROVE_ROOTS) {
            world.func_180501_a(pos, FFDBlocks.MUDDY_MANGROVE_ROOTS.func_176223_P(), 18);
        } else {
            world.func_180501_a(pos, FFDBlocks.MANGROVE_ROOTS.func_176223_P().func_177226_a((IProperty)BlockMangroveRoots.WATERLOGGED, (Comparable)Boolean.valueOf(WaterloggedBlockApi.isWaterSource((IBlockAccess)world, pos))), 18);
            BlockPos above = pos.func_177984_a();
            if (random.nextBoolean() && FFDItems.isBlockRegistered(FFDBlocks.MOSS_CARPET) && world.func_175623_d(above) && FFDBlocks.MOSS_CARPET.func_176196_c(world, above)) {
                world.func_180501_a(above, FFDBlocks.MOSS_CARPET.func_176223_P(), 18);
            }
        }
    }

    private static void placeBranch(World world, Random random, BlockPos base, EnumFacing facing, int height, boolean tall, IBlockState log, List<BlockPos> foliage) {
        BlockPos crown;
        int steps = Math.min(height - 1, random.nextInt(tall ? 6 : 4));
        BlockPos tip = base;
        boolean placed = false;
        for (int step = 1; step <= steps; ++step) {
            tip = base.func_177967_a(facing, step).func_177981_b(step);
            placed = WorldGenMangroveTree.canGrow(world, tip, false);
            if (placed) {
                world.func_180501_a(tip, log, 18);
                BeeNestTreeGeneration.recordPlacement(world, tip, log);
            }
            foliage.add(tip);
        }
        BlockPos blockPos = crown = placed ? tip.func_177984_a() : tip;
        if (crown.func_177956_o() - base.func_177956_o() > 1) {
            foliage.add(crown);
            foliage.add(crown.func_177979_c(2));
        }
    }

    private static Set<BlockPos> placeLeaves(World world, Random random, List<BlockPos> crowns) {
        LinkedHashSet<BlockPos> leaves = new LinkedHashSet<BlockPos>();
        IBlockState state = FFDBlocks.MANGROVE_LEAVES.func_176223_P();
        for (BlockPos crown : crowns) {
            for (int attempt = 0; attempt < 70; ++attempt) {
                BlockPos pos = crown.func_177982_a(random.nextInt(3) - random.nextInt(3), random.nextInt(2) - random.nextInt(2), random.nextInt(3) - random.nextInt(3));
                if (!WorldGenMangroveTree.available(world, pos) || !leaves.add(pos)) continue;
                IBlockState leaf = state.func_177226_a((IProperty)BlockModernLeaves.WATERLOGGED, (Comparable)Boolean.valueOf(WaterloggedBlockApi.isWaterSource((IBlockAccess)world, pos)));
                world.func_180501_a(pos, leaf, 18);
                BeeNestTreeGeneration.recordPlacement(world, pos, leaf);
            }
        }
        return leaves;
    }

    private static void decorate(World world, Random random, Set<BlockPos> leaves) {
        LinkedHashSet<BlockPos> hanging = new LinkedHashSet<BlockPos>();
        for (BlockPos leaf : leaves) {
            for (EnumFacing side : EnumFacing.Plane.HORIZONTAL) {
                BlockPos cursor = leaf.func_177972_a(side);
                if (random.nextFloat() >= 0.125f || !world.func_175667_e(cursor) || !world.func_175623_d(cursor)) continue;
                IBlockState vine = Blocks.field_150395_bd.func_176223_P().func_177226_a((IProperty)BlockVine.func_176267_a((EnumFacing)side.func_176734_d()), (Comparable)Boolean.valueOf(true));
                int length = 0;
                while (length < 5 && !FFDHeightHooks.isOutsideBuildHeight(world, cursor) && world.func_175623_d(cursor)) {
                    world.func_180501_a(cursor, vine, 18);
                    ++length;
                    cursor = cursor.func_177977_b();
                }
            }
            BlockPos under = leaf.func_177977_b();
            if (!(random.nextFloat() < 0.14f) || FFDHeightHooks.isOutsideBuildHeight(world, under.func_177977_b()) || !world.func_175623_d(under) || !world.func_175623_d(under.func_177977_b()) || !WorldGenMangroveTree.spacedPropagule(hanging, under)) continue;
            world.func_180501_a(under, FFDBlocks.MANGROVE_PROPAGULE.hanging(random.nextInt(5), false), 18);
            hanging.add(under);
        }
    }

    private static boolean spacedPropagule(Set<BlockPos> hanging, BlockPos pos) {
        for (int dx = -1; dx <= 1; ++dx) {
            for (int dz = -1; dz <= 1; ++dz) {
                if (!hanging.contains(pos.func_177982_a(dx, 0, dz))) continue;
                return false;
            }
        }
        return true;
    }

    private static boolean canGrow(World world, BlockPos pos, boolean root) {
        if (!world.func_175667_e(pos) || FFDHeightHooks.isOutsideBuildHeight(world, pos)) {
            return false;
        }
        IBlockState state = world.func_180495_p(pos);
        Block block = state.func_177230_c();
        return world.func_175623_d(pos) || block == Blocks.field_150355_j || block == Blocks.field_150358_i || block == Blocks.field_150395_bd || block == Blocks.field_150329_H || block == FFDBlocks.MOSS_CARPET || block == FFDBlocks.MANGROVE_PROPAGULE || block == FFDBlocks.MANGROVE_ROOTS || block == FFDBlocks.MUD || block == FFDBlocks.MUDDY_MANGROVE_ROOTS || (root ? block == Blocks.field_150431_aC : block.isLeaves(state, (IBlockAccess)world, pos) || block == FFDBlocks.MANGROVE_LOG);
    }

    private static boolean available(World world, BlockPos pos) {
        if (!world.func_175667_e(pos) || FFDHeightHooks.isOutsideBuildHeight(world, pos)) {
            return false;
        }
        Block block = world.func_180495_p(pos).func_177230_c();
        return world.func_175623_d(pos) || block == Blocks.field_150395_bd || block == Blocks.field_150355_j || block == Blocks.field_150358_i;
    }
}

