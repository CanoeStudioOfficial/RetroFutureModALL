package com.canoestudio.retrofuturecore.core;

import javax.annotation.Nullable;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public final class RFCBlockRayTraceHooks {
    private RFCBlockRayTraceHooks() {
    }

    @Nullable
    public static RayTraceResult collisionRayTrace(Block block, IBlockState state, World world,
                                                   BlockPos pos, Vec3d start, Vec3d end) {
        if (state == null || world == null || pos == null || start == null || end == null) {
            return null;
        }
        AxisAlignedBB bounds = state.getBoundingBox(world, pos);
        if (bounds == null) {
            return null;
        }
        Vec3d localStart = start.subtract(pos.getX(), pos.getY(), pos.getZ());
        Vec3d localEnd = end.subtract(pos.getX(), pos.getY(), pos.getZ());
        RayTraceResult result = bounds.calculateIntercept(localStart, localEnd);
        if (result == null || result.hitVec == null) {
            return null;
        }
        return new RayTraceResult(result.hitVec.add(pos.getX(), pos.getY(), pos.getZ()),
                result.sideHit, pos);
    }
}
