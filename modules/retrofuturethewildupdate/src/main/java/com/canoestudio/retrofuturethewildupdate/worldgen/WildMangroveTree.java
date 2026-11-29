package com.canoestudio.retrofuturethewildupdate.worldgen;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import com.canoestudio.retrofuturecore.api.WaterloggedBlockApi;
import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import com.canoestudio.retrofuturecore.common.worldgen.BeeNestTreeGeneration;
import com.canoestudio.retrofuturecore.core.RFCHeightHooks;
import com.canoestudio.retrofuturethewildupdate.WildBlocks;
import com.canoestudio.retrofuturethewildupdate.block.WildMangroveLeaves;
import com.canoestudio.retrofuturethewildupdate.block.WildMangrovePropagule;
import com.canoestudio.retrofuturethewildupdate.block.WildMangroveRoots;
import net.minecraft.block.Block;
import net.minecraft.block.BlockVine;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public final class WildMangroveTree extends WorldGenerator {
    private static final WildMangroveTree SHORT_TREE =
            new WildMangroveTree(false);
    private static final WildMangroveTree TALL_TREE =
            new WildMangroveTree(true);
    private static final int FLAGS = 18;
    private final boolean tall;

    private WildMangroveTree(boolean tall) {
        this.tall = tall;
    }

    public static boolean generate(World world, Random random, BlockPos base,
                                   boolean tall) {
        return BeeNestTreeGeneration.generate(
                tall ? TALL_TREE : SHORT_TREE,
                world, random, base, 0.01F);
    }

    @Override
    public boolean generate(World world, Random random, BlockPos base) {
        IBlockState baseState = world.getBlockState(base);
        if (!WildBlocks.MANGROVE_PROPAGULE.canBlockStay(world, base,
                WildBlocks.MANGROVE_PROPAGULE.getDefaultState())) {
            return false;
        }
        int flare = tall ? 3 : 2;
        BlockPos trunk = base.up(tall
                ? 3 + random.nextInt(5) : 1 + random.nextInt(3));
        int height = (tall ? 4 : 2) + random.nextInt(2)
                + random.nextInt(tall ? 10 : 5);
        if (!hasTrunkClearance(world, trunk, height, flare)) {
            return false;
        }

        Set<BlockPos> roots = new LinkedHashSet<>();
        BlockPos middle = base;
        while (middle.getY() < trunk.getY()) {
            if (!canGrow(world, middle, true)) {
                return false;
            }
            middle = middle.up();
        }
        roots.add(trunk.down());
        for (EnumFacing direction : EnumFacing.Plane.HORIZONTAL) {
            Set<BlockPos> branch = new LinkedHashSet<>();
            if (!traceRoot(world, random, trunk.offset(direction), trunk,
                    direction, branch, 0)) {
                return false;
            }
            roots.addAll(branch);
        }
        if (baseState.getBlock() == WildBlocks.MANGROVE_PROPAGULE
                && !roots.contains(base)) {
            WaterloggedBlockApi.restoreFluid(world, base, baseState, FLAGS);
        }
        for (BlockPos root : roots) {
            placeRoot(world, random, root);
        }

        IBlockState log = WildBlocks.MANGROVE_LOG.getDefaultState();
        List<BlockPos> foliage = new ArrayList<>();
        for (int layer = 0; layer < height; layer++) {
            BlockPos current = trunk.up(layer);
            world.setBlockState(current, log, FLAGS);
            BeeNestTreeGeneration.recordPlacement(world, current, log);
            if (layer < height - 1 && random.nextFloat() < 0.5F) {
                placeBranch(world, random, current,
                        EnumFacing.byHorizontalIndex(random.nextInt(4)),
                        height, tall, log, foliage);
            }
        }
        foliage.add(trunk.up(height));
        Set<BlockPos> leaves = placeLeaves(world, random, foliage);
        decorate(world, random, leaves);
        return true;
    }

    private static boolean hasTrunkClearance(World world, BlockPos trunk,
                                             int height, int flareHeight) {
        if (outsideHeight(world, trunk.up(height + 1))) {
            return false;
        }
        for (int layer = 0; layer <= height + 1; layer++) {
            int radius = layer < flareHeight ? 0 : 2;
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    if (!canGrow(world, trunk.add(dx, layer, dz), false)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private static boolean traceRoot(World world, Random random,
                                     BlockPos current, BlockPos trunk,
                                     EnumFacing facing, Set<BlockPos> branch,
                                     int length) {
        if (!canGrow(world, current, true) || branch.contains(current)) {
            return true;
        }
        if (length >= 15 || branch.size() > 15) {
            return false;
        }
        branch.add(current);
        int distance = Math.abs(current.getX() - trunk.getX())
                + Math.abs(current.getY() - trunk.getY())
                + Math.abs(current.getZ() - trunk.getZ());
        if (distance > 8) {
            return traceRoot(world, random, current.down(), trunk, facing,
                    branch, length + 1);
        }
        if (distance > 5) {
            boolean fork = random.nextFloat() < 0.2F;
            return traceRoot(world, random, current.down(), trunk, facing,
                    branch, length + 1)
                    && (!fork || traceRoot(world, random,
                            current.offset(facing).down(), trunk, facing,
                            branch, length + 1));
        }
        BlockPos next = random.nextFloat() < 0.2F || !random.nextBoolean()
                ? current.down() : current.offset(facing);
        return traceRoot(world, random, next, trunk, facing, branch,
                length + 1);
    }

    private static void placeRoot(World world, Random random, BlockPos pos) {
        Block current = world.getBlockState(pos).getBlock();
        if (current == WildBlocks.MUD
                || current == WildBlocks.MUDDY_MANGROVE_ROOTS) {
            world.setBlockState(pos,
                    WildBlocks.MUDDY_MANGROVE_ROOTS.getDefaultState(), FLAGS);
            return;
        }
        IBlockState roots = WildBlocks.MANGROVE_ROOTS.getDefaultState()
                .withProperty(WildMangroveRoots.WATERLOGGED,
                        WaterloggedBlockApi.isWaterSource(world, pos));
        world.setBlockState(pos, roots, FLAGS);
        BlockPos above = pos.up();
        if (random.nextBoolean()
                && RFCItems.isBlockRegistered(RFCBlocks.MOSS_CARPET)
                && world.isAirBlock(above)
                && RFCBlocks.MOSS_CARPET.canPlaceBlockAt(world, above)) {
            world.setBlockState(above,
                    RFCBlocks.MOSS_CARPET.getDefaultState(), FLAGS);
        }
    }

    private static void placeBranch(World world, Random random, BlockPos base,
                                    EnumFacing facing, int height,
                                    boolean tall, IBlockState log,
                                    List<BlockPos> foliage) {
        int steps = Math.min(height - 1,
                random.nextInt(tall ? 6 : 4));
        BlockPos tip = base;
        boolean placed = false;
        for (int step = 1; step <= steps; step++) {
            tip = base.offset(facing, step).up(step);
            placed = canGrow(world, tip, false);
            if (placed) {
                world.setBlockState(tip, log, FLAGS);
                BeeNestTreeGeneration.recordPlacement(world, tip, log);
            }
            foliage.add(tip);
        }
        BlockPos crown = placed ? tip.up() : tip;
        if (crown.getY() - base.getY() > 1) {
            foliage.add(crown);
            foliage.add(crown.down(2));
        }
    }

    private static Set<BlockPos> placeLeaves(World world, Random random,
                                             List<BlockPos> crowns) {
        Set<BlockPos> leaves = new LinkedHashSet<>();
        IBlockState state = WildBlocks.MANGROVE_LEAVES.getDefaultState();
        for (BlockPos crown : crowns) {
            for (int attempt = 0; attempt < 70; attempt++) {
                BlockPos pos = crown.add(random.nextInt(3) - random.nextInt(3),
                        random.nextInt(2) - random.nextInt(2),
                        random.nextInt(3) - random.nextInt(3));
                if (!available(world, pos) || !leaves.add(pos)) {
                    continue;
                }
                IBlockState leaf = state.withProperty(
                        WildMangroveLeaves.WATERLOGGED,
                        WaterloggedBlockApi.isWaterSource(world, pos));
                world.setBlockState(pos, leaf, FLAGS);
                BeeNestTreeGeneration.recordPlacement(world, pos, leaf);
            }
        }
        return leaves;
    }

    private static void decorate(World world, Random random,
                                 Set<BlockPos> leaves) {
        Set<BlockPos> hanging = new LinkedHashSet<>();
        for (BlockPos leaf : leaves) {
            for (EnumFacing side : EnumFacing.Plane.HORIZONTAL) {
                BlockPos cursor = leaf.offset(side);
                if (random.nextFloat() >= 0.125F
                        || !world.isBlockLoaded(cursor)
                        || !world.isAirBlock(cursor)) {
                    continue;
                }
                IBlockState vine = Blocks.VINE.getDefaultState()
                        .withProperty(BlockVine.getPropertyFor(
                                side.getOpposite()), true);
                int length = 0;
                while (length < 5 && !outsideHeight(world, cursor)
                        && world.isAirBlock(cursor)) {
                    world.setBlockState(cursor, vine, FLAGS);
                    length++;
                    cursor = cursor.down();
                }
            }
            BlockPos under = leaf.down();
            if (random.nextFloat() < 0.14F
                    && !outsideHeight(world, under.down())
                    && world.isAirBlock(under)
                    && world.isAirBlock(under.down())
                    && spacedPropagule(hanging, under)) {
                world.setBlockState(under,
                        WildMangrovePropagule.hanging(random.nextInt(5),
                                false), FLAGS);
                hanging.add(under);
            }
        }
    }

    private static boolean spacedPropagule(Set<BlockPos> hanging,
                                           BlockPos pos) {
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                if (hanging.contains(pos.add(dx, 0, dz))) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean canGrow(World world, BlockPos pos, boolean root) {
        if (!world.isBlockLoaded(pos) || outsideHeight(world, pos)) {
            return false;
        }
        IBlockState state = world.getBlockState(pos);
        Block block = state.getBlock();
        return world.isAirBlock(pos)
                || block == Blocks.WATER || block == Blocks.FLOWING_WATER
                || block == Blocks.VINE || block == Blocks.TALLGRASS
                || block == RFCBlocks.MOSS_CARPET
                || block == WildBlocks.MANGROVE_PROPAGULE
                || block == WildBlocks.MANGROVE_ROOTS
                || block == WildBlocks.MUD
                || block == WildBlocks.MUDDY_MANGROVE_ROOTS
                || (root ? block == Blocks.DIRT
                        : block.isLeaves(state, world, pos)
                        || block == WildBlocks.MANGROVE_LOG);
    }

    private static boolean available(World world, BlockPos pos) {
        if (!world.isBlockLoaded(pos) || outsideHeight(world, pos)) {
            return false;
        }
        IBlockState state = world.getBlockState(pos);
        Block block = state.getBlock();
        return world.isAirBlock(pos)
                || block == Blocks.VINE || block == Blocks.WATER
                || block == Blocks.FLOWING_WATER;
    }

    private static boolean outsideHeight(World world, BlockPos pos) {
        return RFCHeightHooks.isOutsideBuildHeight(world, pos);
    }
}
