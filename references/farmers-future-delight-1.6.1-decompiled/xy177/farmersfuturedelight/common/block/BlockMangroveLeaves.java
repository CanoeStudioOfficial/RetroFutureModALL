/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.IGrowable
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.IGrowable;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.block.BlockModernLeaves;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;

public final class BlockMangroveLeaves
extends BlockModernLeaves
implements IGrowable {
    public BlockMangroveLeaves() {
        super("mangrove_leaves", SoundType.field_185850_c, () -> Blocks.field_150350_a);
    }

    public boolean func_176473_a(World world, BlockPos pos, IBlockState state, boolean client) {
        return world.func_175623_d(pos.func_177977_b());
    }

    public boolean func_180670_a(World world, Random random, BlockPos pos, IBlockState state) {
        return true;
    }

    public void func_176474_b(World world, Random random, BlockPos pos, IBlockState state) {
        if (world.func_175623_d(pos.func_177977_b())) {
            world.func_180501_a(pos.func_177977_b(), FFDBlocks.MANGROVE_PROPAGULE.hanging(0, false), 3);
        }
    }
}

