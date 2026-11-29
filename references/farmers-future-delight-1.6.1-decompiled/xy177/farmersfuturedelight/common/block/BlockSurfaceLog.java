/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import net.minecraft.block.SoundType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.block.BlockStrippedLog;

public final class BlockSurfaceLog
extends BlockStrippedLog {
    public BlockSurfaceLog(String name, MapColor mapColor) {
        this(name, mapColor, SoundType.field_185848_a);
    }

    public BlockSurfaceLog(String name, MapColor mapColor, SoundType sound) {
        super(name, mapColor);
        this.func_149672_a(sound);
    }

    public boolean isWood(IBlockAccess world, BlockPos pos) {
        return true;
    }

    public boolean canSustainLeaves(IBlockState state, IBlockAccess world, BlockPos pos) {
        return true;
    }

    public void func_180663_b(World world, BlockPos pos, IBlockState state) {
        super.func_180663_b(world, pos, state);
        if (!world.func_175707_a(pos.func_177982_a(-1, 0, -1), pos.func_177982_a(1, 0, 1))) {
            return;
        }
        for (BlockPos.MutableBlockPos neighbor : BlockPos.func_177975_b((BlockPos)pos.func_177982_a(-1, -1, -1), (BlockPos)pos.func_177982_a(1, 1, 1))) {
            IBlockState leaves = world.func_180495_p((BlockPos)neighbor);
            leaves.func_177230_c().beginLeavesDecay(leaves, world, (BlockPos)neighbor);
        }
    }
}

