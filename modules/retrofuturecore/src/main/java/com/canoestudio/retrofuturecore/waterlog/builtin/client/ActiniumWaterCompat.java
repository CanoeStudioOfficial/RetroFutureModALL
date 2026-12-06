package com.canoestudio.retrofuturecore.waterlog.builtin.client;

import com.canoestudio.retrofuturecore.waterlog.builtin.BuiltinWater;
import com.canoestudio.retrofuturecore.waterlog.builtin.Holders;
import com.canoestudio.retrofuturecore.waterlog.builtin.WaterHooks;
import com.canoestudio.retrofuturecore.waterlog.builtin.WaterStore;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

/**
 * Compatibility with Actinium's fast chunk renderer (patch P119).
 *
 * <p>Actinium meshes most blocks straight from their baked model and never calls
 * {@code BlockRendererDispatcher.renderBlock}, which is where P110 draws the water kept in a block. Blocks that
 * can hold kept water are therefore sent through the vanilla dispatcher path instead, where P110 draws their
 * water with the water block id. This costs the fast path only for those blocks, and only while the built-in
 * waterlogging runs: with Fluidlogged API installed nothing here applies.
 */
public final class ActiniumWaterCompat {

    private ActiniumWaterCompat() {
    }

    /**
     * Actinium's {@code SnowRealMagicCompat.shouldForceVanillaRender(Block)} head: a block that can hold kept water
     * also falls back to the vanilla dispatcher, so P110 sees it in the translucent layer.
     */
    public static boolean forceVanilla(Block block) {
        return block != null && BuiltinWater.activeClient() && Holders.holds(block);
    }

    /**
     * Actinium's {@code VintageChunkBuildContext.beginVanillaBlockRender} head: when the position holds kept water,
     * the vanilla buffer context is built from the water block, so the water quads get the water shader id and fluid
     * material instead of the carrying block's. Blocks with their own translucent model keep their identity, since
     * P110 draws that model through the same buffer.
     */
    public static IBlockState waterIdentity(IBlockAccess access, BlockPos pos, IBlockState state,
                                            BlockRenderLayer layer) {
        if (access == null || state == null || layer != BlockRenderLayer.TRANSLUCENT
                || !BuiltinWater.activeClient() || state.getMaterial() == Material.WATER
                || !Holders.holds(state.getBlock()) || WaterHooks.ownTranslucent(state)) {
            return state;
        }
        return WaterStore.has(access, pos) ? WaterHooks.WATER : state;
    }
}
