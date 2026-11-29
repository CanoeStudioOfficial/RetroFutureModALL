/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockFire
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.init.Blocks
 *  net.minecraft.pathfinding.PathNodeType
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFire;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLiving;
import net.minecraft.init.Blocks;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.core.FFDSoulFireHooks;

public final class BlockSoulFire
extends BlockFire {
    public BlockSoulFire() {
        this.setRegistryName("farmers_future_delight", "soul_fire");
        this.func_149663_c("farmers_future_delight.soul_fire");
        this.func_149715_a(0.6666667f);
        this.func_149672_a(SoundType.field_185854_g);
        this.func_149675_a(false);
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        return FFDSoulFireHooks.isSoulBase(world.func_180495_p(pos.func_177977_b()));
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        if (world.field_73011_w.func_186058_p().func_186068_a() <= 0 && Blocks.field_150427_aO.func_176548_d(world, pos)) {
            return;
        }
        if (!this.func_176196_c(world, pos)) {
            world.func_175698_g(pos);
        }
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block block, BlockPos fromPos) {
        if (!this.func_176196_c(world, pos)) {
            world.func_175698_g(pos);
        }
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (!this.func_176196_c(world, pos)) {
            world.func_175698_g(pos);
        }
    }

    public IBlockState func_176221_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return this.func_176223_P();
    }

    public boolean isBurning(IBlockAccess world, BlockPos pos) {
        return true;
    }

    public PathNodeType getAiPathNodeType(IBlockState state, IBlockAccess world, BlockPos pos, @Nullable EntityLiving entity) {
        return PathNodeType.DAMAGE_FIRE;
    }

    public boolean canCatchFire(IBlockAccess world, BlockPos pos, EnumFacing face) {
        return true;
    }
}

