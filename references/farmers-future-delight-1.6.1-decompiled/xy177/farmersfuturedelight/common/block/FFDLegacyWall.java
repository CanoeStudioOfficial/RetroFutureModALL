/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockBanner
 *  net.minecraft.block.BlockBasePressurePlate
 *  net.minecraft.block.BlockSign
 *  net.minecraft.block.BlockTorch
 *  net.minecraft.block.BlockTripWire
 *  net.minecraft.block.BlockWall
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyBool
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBanner;
import net.minecraft.block.BlockBasePressurePlate;
import net.minecraft.block.BlockSign;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.BlockTripWire;
import net.minecraft.block.BlockWall;
import net.minecraft.block.properties.IProperty;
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
import xy177.farmersfuturedelight.common.block.BlockFutureWall;
import xy177.farmersfuturedelight.common.block.BlockModernWall;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class FFDLegacyWall {
    private static final int POST = 256;
    private static final AxisAlignedBB POST_SUPPORT = new AxisAlignedBB(0.4375, 0.0, 0.4375, 0.5625, 1.0, 0.5625);

    private FFDLegacyWall() {
    }

    public static boolean isLegacyWall(Block block) {
        return block == Blocks.field_150463_bK || block.getClass() == BlockFutureWall.class;
    }

    private static boolean isVanillaPane(Block block) {
        return block == Blocks.field_150410_aZ || block == Blocks.field_150397_co || block == Blocks.field_150411_aY;
    }

    public static boolean connects(boolean original, Block block, IBlockAccess world, BlockPos pos, EnumFacing direction) {
        if (original || !direction.func_176740_k().func_176722_c()) {
            return original;
        }
        if (FFDLegacyWall.isLegacyWall(block)) {
            return FFDLegacyWall.isVanillaPane(world.func_180495_p(pos.func_177972_a(direction)).func_177230_c());
        }
        return FFDLegacyWall.isVanillaPane(block) && FFDLegacyWall.isLegacyWall(world.func_180495_p(pos.func_177972_a(direction)).func_177230_c());
    }

    public static int layout(IBlockState state, IBlockAccess world, BlockPos pos) {
        int ceiling;
        int n = ceiling = world instanceof World ? FFDHeightHooks.maxYExclusive((World)world) : 320;
        if (pos.func_177956_o() >= ceiling) {
            return 256;
        }
        BlockPos top = pos.func_177984_a();
        IBlockState above = world.func_180495_p(top);
        while (top.func_177956_o() < ceiling && FFDLegacyWall.isLegacyWall(above.func_177230_c())) {
            top = top.func_177984_a();
            above = world.func_180495_p(top);
        }
        List<AxisAlignedBB> support = Collections.emptyList();
        boolean postAbove = false;
        if (top.func_177956_o() < ceiling) {
            if (above.func_177230_c() instanceof BlockModernWall) {
                above = above.func_185899_b(world, top);
                postAbove = (Boolean)above.func_177229_b((IProperty)BlockModernWall.UP);
            } else if (above.func_177230_c() instanceof BlockWall) {
                postAbove = (above = above.func_185899_b(world, top)).func_177227_a().contains(BlockWall.field_176256_a) && (Boolean)above.func_177229_b((IProperty)BlockWall.field_176256_a) != false;
            }
            support = BlockModernWall.bottomShape(above, world, top);
        }
        int layout = 256;
        BlockPos current = top.func_177977_b();
        while (current.func_177956_o() >= pos.func_177956_o()) {
            IBlockState actual = (current.equals((Object)pos) ? state : world.func_180495_p(current)).func_185899_b(world, current);
            layout = FFDLegacyWall.connectShape(actual, support, postAbove, above.func_177230_c());
            if (current.equals((Object)pos)) break;
            support = FFDLegacyWall.boxes(layout, true);
            postAbove = FFDLegacyWall.hasPost(layout);
            above = actual;
            current = current.func_177977_b();
        }
        return layout;
    }

    private static int connectShape(IBlockState actual, List<AxisAlignedBB> support, boolean postAbove, Block above) {
        boolean override;
        int layout = 0;
        for (EnumFacing side : EnumFacing.field_176754_o) {
            if (!((Boolean)actual.func_177229_b((IProperty)FFDLegacyWall.property(side))).booleanValue()) continue;
            AxisAlignedBB strip = BlockModernWall.arm(side, 0.4375, 0.5625, 0.5625, 1.0);
            int height = BlockModernWall.covered(support, strip) ? 2 : 1;
            layout |= height << 2 * side.func_176736_b();
        }
        int north = FFDLegacyWall.armHeight(layout, EnumFacing.NORTH);
        int east = FFDLegacyWall.armHeight(layout, EnumFacing.EAST);
        int south = FFDLegacyWall.armHeight(layout, EnumFacing.SOUTH);
        int west = FFDLegacyWall.armHeight(layout, EnumFacing.WEST);
        boolean asymmetric = north == 0 != (south == 0) || east == 0 != (west == 0);
        boolean tallPair = north == 2 && south == 2 || east == 2 && west == 2;
        boolean bl = override = above instanceof BlockTorch || above instanceof BlockTripWire || above instanceof BlockSign || above instanceof BlockBanner || above instanceof BlockBasePressurePlate || above == Blocks.field_150338_P || above == Blocks.field_150337_Q;
        if (postAbove || layout == 0 || asymmetric || !tallPair && (override || BlockModernWall.covered(support, POST_SUPPORT))) {
            layout |= 0x100;
        }
        return layout;
    }

    private static PropertyBool property(EnumFacing side) {
        switch (side) {
            case NORTH: {
                return BlockWall.field_176254_b;
            }
            case EAST: {
                return BlockWall.field_176257_M;
            }
            case SOUTH: {
                return BlockWall.field_176258_N;
            }
        }
        return BlockWall.field_176259_O;
    }

    public static boolean hasPost(int layout) {
        return (layout & 0x100) != 0;
    }

    public static int armHeight(int layout, EnumFacing side) {
        return layout >> 2 * side.func_176736_b() & 3;
    }

    static List<AxisAlignedBB> boxes(int layout, boolean collision) {
        ArrayList<AxisAlignedBB> boxes = new ArrayList<AxisAlignedBB>(5);
        if (FFDLegacyWall.hasPost(layout)) {
            boxes.add(new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, collision ? 1.5 : 1.0, 0.75));
        }
        for (EnumFacing side : EnumFacing.field_176754_o) {
            int height = FFDLegacyWall.armHeight(layout, side);
            if (height <= 0) continue;
            boxes.add(BlockModernWall.arm(side, 0.3125, 0.6875, 0.6875, collision ? 1.5 : (height == 2 ? 1.0 : 0.875)));
        }
        return boxes;
    }

    public static AxisAlignedBB bounds(IBlockState state, IBlockAccess world, BlockPos pos, boolean collision) {
        AxisAlignedBB bounds = null;
        for (AxisAlignedBB box : FFDLegacyWall.boxes(FFDLegacyWall.layout(state, world, pos), collision)) {
            bounds = bounds == null ? box : bounds.func_111270_a(box);
        }
        return bounds;
    }

    public static boolean addCollisionBoxes(IBlockState state, World world, BlockPos pos, AxisAlignedBB query, List<AxisAlignedBB> result) {
        if (!FFDLegacyWall.isLegacyWall(state.func_177230_c())) {
            return false;
        }
        for (AxisAlignedBB box : FFDLegacyWall.boxes(FFDLegacyWall.layout(state, (IBlockAccess)world, pos), true)) {
            AxisAlignedBB inWorld = box.func_186670_a(pos);
            if (!query.func_72326_a(inWorld)) continue;
            result.add(inWorld);
        }
        return true;
    }

    public static RayTraceResult rayTrace(IBlockState state, World world, BlockPos pos, Vec3d start, Vec3d end) {
        RayTraceResult nearest = null;
        for (AxisAlignedBB box : FFDLegacyWall.boxes(FFDLegacyWall.layout(state, (IBlockAccess)world, pos), false)) {
            RayTraceResult hit = box.func_186670_a(pos).func_72327_a(start, end);
            if (hit == null || nearest != null && !(start.func_72436_e(hit.field_72307_f) < start.func_72436_e(nearest.field_72307_f))) continue;
            nearest = new RayTraceResult(hit.field_72307_f, hit.field_178784_b, pos);
        }
        return nearest;
    }
}

