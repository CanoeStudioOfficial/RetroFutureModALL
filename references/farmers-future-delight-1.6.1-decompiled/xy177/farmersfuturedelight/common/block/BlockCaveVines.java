/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.block.BlockCaveVinesBase;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.tile.TileEntityCaveVines;

public class BlockCaveVines
extends BlockCaveVinesBase {
    private static final int MAX_AGE = 25;
    private static final double GROWTH_CHANCE = 0.1;
    private static final float BERRIES_ON_GROWTH_CHANCE = 0.11f;

    public BlockCaveVines() {
        super("cave_vines");
        this.func_149675_a(true);
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (world.field_72995_K || !FFDItems.isGlowBerryEnabled()) {
            return;
        }
        int age = BlockCaveVines.getOrInitializeAge(world, pos, random);
        if (age < 25 && random.nextDouble() < 0.1 && world.func_175623_d(pos.func_177977_b())) {
            world.func_180501_a(pos, FFDBlocks.CAVE_VINES_PLANT.stateWithBerries(BlockCaveVines.hasBerries(state)), 2);
            BlockPos newHeadPos = pos.func_177977_b();
            world.func_180501_a(newHeadPos, this.stateWithBerries(random.nextFloat() < 0.11f), 3);
            BlockCaveVines.setAge(world, newHeadPos, age + 1);
        }
    }

    @Override
    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
        if (world.field_72995_K) {
            return;
        }
        if (!BlockCaveVines.canStay(world, pos)) {
            world.func_175655_b(pos, true);
        } else if (BlockCaveVines.isCaveVine(world.func_180495_p(pos.func_177977_b()))) {
            world.func_180501_a(pos, FFDBlocks.CAVE_VINES_PLANT.stateWithBerries(BlockCaveVines.hasBerries(state)), 2);
        }
    }

    public boolean hasTileEntity(IBlockState state) {
        return true;
    }

    public TileEntity createTileEntity(World world, IBlockState state) {
        return new TileEntityCaveVines();
    }

    public static void setAge(World world, BlockPos pos, int age) {
        TileEntity tile = world.func_175625_s(pos);
        if (!(tile instanceof TileEntityCaveVines)) {
            tile = new TileEntityCaveVines();
            world.func_175690_a(pos, tile);
        }
        ((TileEntityCaveVines)tile).setAge(age);
    }

    public static boolean stopGrowth(World world, BlockPos pos) {
        TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntityCaveVines && ((TileEntityCaveVines)tile).getAge() >= 25) {
            return false;
        }
        BlockCaveVines.setAge(world, pos, 25);
        return true;
    }

    private static int getOrInitializeAge(World world, BlockPos pos, Random random) {
        TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntityCaveVines && ((TileEntityCaveVines)tile).getAge() >= 0) {
            return ((TileEntityCaveVines)tile).getAge();
        }
        int age = random.nextInt(25);
        BlockCaveVines.setAge(world, pos, age);
        return age;
    }
}

