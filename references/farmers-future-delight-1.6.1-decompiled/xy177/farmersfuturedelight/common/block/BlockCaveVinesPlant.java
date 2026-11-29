/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.block.BlockCaveVines;
import xy177.farmersfuturedelight.common.block.BlockCaveVinesBase;
import xy177.farmersfuturedelight.common.worldgen.FFDLushCaveBlockProvider;

public class BlockCaveVinesPlant
extends BlockCaveVinesBase {
    public BlockCaveVinesPlant() {
        super("cave_vines_plant");
    }

    @Override
    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
        IBlockState tip;
        if (world.field_72995_K) {
            return;
        }
        if (!BlockCaveVinesPlant.canStay(world, pos)) {
            world.func_175655_b(pos, true);
            return;
        }
        if (!BlockCaveVinesPlant.isCaveVine(world.func_180495_p(pos.func_177977_b())) && (tip = FFDLushCaveBlockProvider.get().caveVines(true, BlockCaveVinesPlant.hasBerries(state))) != null) {
            world.func_180501_a(pos, tip, 2);
            if (tip.func_177230_c() instanceof BlockCaveVines) {
                BlockCaveVines.setAge(world, pos, world.field_73012_v.nextInt(25));
            }
        }
    }
}

