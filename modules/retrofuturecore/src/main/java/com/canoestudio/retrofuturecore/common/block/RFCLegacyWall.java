package com.canoestudio.retrofuturecore.common.block;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBanner;
import net.minecraft.block.BlockBasePressurePlate;
import net.minecraft.block.BlockPane;
import net.minecraft.block.BlockSign;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.BlockTripWire;
import net.minecraft.block.BlockWall;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import com.canoestudio.retrofuturecore.core.RFCHeightHooks;

public final class RFCLegacyWall {
    private static final int POST = 256;
    private static final AxisAlignedBB POST_SUPPORT =
            new AxisAlignedBB(0.4375D, 0.0D, 0.4375D, 0.5625D, 1.0D, 0.5625D);

    private RFCLegacyWall() {
    }

    public static boolean isLegacyWall(Block block) {
        return block == Blocks.COBBLESTONE_WALL
                || block.getClass() == BlockFutureWall.class;
    }

    private static boolean isVanillaPane(Block block) {
        return block == Blocks.GLASS_PANE
                || block == Blocks.STAINED_GLASS_PANE
                || block == Blocks.IRON_BARS;
    }

    public static boolean connects(boolean original, Block block, IBlockAccess world,
                                   BlockPos pos, EnumFacing direction) {
        if (original || !direction.getAxis().isHorizontal()) {
            return original;
        }
        Block other = world.getBlockState(pos.offset(direction)).getBlock();
        return isLegacyWall(block)
                ? isVanillaPane(other)
                : isVanillaPane(block) && isLegacyWall(other);
    }

    public static int layout(IBlockState state, IBlockAccess world, BlockPos pos) {
        int ceiling = world instanceof World
                ? RFCHeightHooks.maxYExclusive((World) world)
                : RFCHeightHooks.MAX_Y_EXCLUSIVE;
        if (pos.getY() >= ceiling) {
            return POST;
        }
        BlockPos top = pos.up();
        IBlockState above = world.getBlockState(top);
        while (top.getY() < ceiling && isLegacyWall(above.getBlock())) {
            top = top.up();
            above = world.getBlockState(top);
        }
        List<AxisAlignedBB> support = Collections.emptyList();
        boolean postAbove = false;
        if (top.getY() < ceiling) {
            if (above.getBlock() instanceof BlockModernWall) {
                above = above.getActualState(world, top);
                postAbove = above.getValue(BlockModernWall.UP);
            } else if (above.getBlock() instanceof BlockWall) {
                above = above.getActualState(world, top);
                postAbove = above.getValue(BlockWall.UP);
            }
            support = BlockModernWall.bottomShape(above, world, top);
        }
        int value = POST;
        BlockPos current = top.down();
        while (current.getY() >= pos.getY()) {
            IBlockState actual = (current.equals(pos) ? state
                    : world.getBlockState(current)).getActualState(world, current);
            value = connectShape(actual, support, postAbove, above.getBlock());
            if (current.equals(pos)) {
                break;
            }
            support = boxes(value, true);
            postAbove = hasPost(value);
            above = actual;
            current = current.down();
        }
        return value;
    }

    private static int connectShape(IBlockState actual, List<AxisAlignedBB> support,
                                    boolean postAbove, Block above) {
        int layout = 0;
        for (EnumFacing side : EnumFacing.HORIZONTALS) {
            if (!actual.getValue(property(side))) {
                continue;
            }
            AxisAlignedBB strip = BlockModernWall.arm(side,
                    0.4375D, 0.5625D, 0.5625D, 1.0D);
            int height = BlockModernWall.covered(support, strip) ? 2 : 1;
            layout |= height << 2 * side.getHorizontalIndex();
        }
        int north = armHeight(layout, EnumFacing.NORTH);
        int east = armHeight(layout, EnumFacing.EAST);
        int south = armHeight(layout, EnumFacing.SOUTH);
        int west = armHeight(layout, EnumFacing.WEST);
        boolean asymmetric = north == 0 != (south == 0)
                || east == 0 != (west == 0);
        boolean tallPair = north == 2 && south == 2
                || east == 2 && west == 2;
        boolean override = above instanceof BlockTorch
                || above instanceof BlockTripWire || above instanceof BlockSign
                || above instanceof BlockBanner || above instanceof BlockBasePressurePlate
                || above == Blocks.REDSTONE_WIRE || above == Blocks.TRIPWIRE;
        if (postAbove || layout == 0 || asymmetric
                || !tallPair && (override
                || BlockModernWall.covered(support, POST_SUPPORT))) {
            layout |= POST;
        }
        return layout;
    }

    private static PropertyBool property(EnumFacing side) {
        switch (side) {
            case NORTH: return BlockWall.NORTH;
            case EAST: return BlockWall.EAST;
            case SOUTH: return BlockWall.SOUTH;
            default: return BlockWall.WEST;
        }
    }

    public static boolean hasPost(int layout) {
        return (layout & POST) != 0;
    }

    public static int armHeight(int layout, EnumFacing side) {
        return layout >> 2 * side.getHorizontalIndex() & 3;
    }

    static List<AxisAlignedBB> boxes(int layout, boolean collision) {
        List<AxisAlignedBB> boxes = new ArrayList<>(5);
        if (hasPost(layout)) {
            boxes.add(new AxisAlignedBB(0.25D, 0.0D, 0.25D, 0.75D,
                    collision ? 1.5D : 1.0D, 0.75D));
        }
        for (EnumFacing side : EnumFacing.HORIZONTALS) {
            int height = armHeight(layout, side);
            if (height <= 0) {
                continue;
            }
            boxes.add(BlockModernWall.arm(side, 0.3125D, 0.6875D, 0.6875D,
                    collision ? 1.5D : height == 2 ? 1.0D : 0.875D));
        }
        return boxes;
    }

    public static AxisAlignedBB bounds(IBlockState state, IBlockAccess world,
                                       BlockPos pos, boolean collision) {
        AxisAlignedBB bounds = null;
        for (AxisAlignedBB box : boxes(layout(state, world, pos), collision)) {
            bounds = bounds == null ? box : bounds.union(box);
        }
        return bounds;
    }

    public static boolean addCollisionBoxes(IBlockState state, World world,
                                            BlockPos pos, AxisAlignedBB query,
                                            List<AxisAlignedBB> result) {
        if (!isLegacyWall(state.getBlock())) {
            return false;
        }
        for (AxisAlignedBB box : boxes(layout(state, world, pos), true)) {
            AxisAlignedBB inWorld = box.offset(pos);
            if (query.intersects(inWorld)) {
                result.add(inWorld);
            }
        }
        return true;
    }

    public static RayTraceResult rayTrace(IBlockState state, World world,
                                          BlockPos pos, Vec3d start, Vec3d end) {
        RayTraceResult nearest = null;
        for (AxisAlignedBB box : boxes(layout(state, world, pos), false)) {
            RayTraceResult hit = box.offset(pos).calculateIntercept(start, end);
            if (hit != null && (nearest == null
                    || start.squareDistanceTo(hit.hitVec)
                    < start.squareDistanceTo(nearest.hitVec))) {
                nearest = new RayTraceResult(hit.hitVec, hit.sideHit, pos);
            }
        }
        return nearest;
    }
}
