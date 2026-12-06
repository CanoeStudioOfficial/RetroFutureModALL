package com.canoestudio.retrofuturelushcave.height.compat;

import com.canoestudio.retrofuturelushcave.RetroFutureLushCave;
import com.canoestudio.retrofuturelushcave.height.Heights;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.lang.reflect.Method;

public final class OtgHooks {

    private static Method ofState;
    private static boolean failed;

    private OtgHooks() {
    }

    public static Object above(World world, int x, int y, int z) {
        IBlockState state = Blocks.AIR.getDefaultState();
        BlockPos pos = new BlockPos(x, y, z);
        if (world != null && y < Heights.maxY(world) && world.isBlockLoaded(pos, false)) {
            state = world.getBlockState(pos);
        }
        try {
            if (ofState == null) {
                if (failed) {
                    return null;
                }
                ofState = Class.forName("com.pg85.otg.forge.materials.ForgeMaterialData")
                        .getMethod("ofMinecraftBlockState", IBlockState.class);
            }
            return ofState.invoke(null, state);
        } catch (ReflectiveOperationException | RuntimeException e) {
            if (!failed) {
                failed = true;
                RetroFutureLushCave.LOGGER.error("OTG above y 255: could not reach OTG's ForgeMaterialData", e);
            }
            return null;
        }
    }
}
