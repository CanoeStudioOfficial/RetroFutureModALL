/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.common.block;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.client.particle.ParticleCherryLeaf;
import xy177.farmersfuturedelight.common.block.BlockModernLeaves;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class BlockCherryLeaves
extends BlockModernLeaves {
    private static final int MAX_DISTANCE = 6;

    public BlockCherryLeaves() {
        super("cherry_leaves", FFDSounds.CHERRY_LEAVES, () -> FFDBlocks.CHERRY_SAPLING);
    }

    public MapColor func_180659_g(IBlockState state, IBlockAccess world, BlockPos pos) {
        return MapColor.field_151671_v;
    }

    @Override
    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block block, BlockPos fromPos) {
        super.func_189540_a(state, world, pos, block, fromPos);
        IBlockState current = world.func_180495_p(pos);
        if (!world.field_72995_K && current.func_177230_c() == this && ((Boolean)current.func_177229_b((IProperty)field_176237_a)).booleanValue() && !((Boolean)current.func_177229_b((IProperty)field_176236_b)).booleanValue()) {
            world.func_180501_a(pos, current.func_177226_a((IProperty)field_176236_b, (Comparable)Boolean.valueOf(true)), 4);
        }
    }

    @Override
    protected void tickDecay(World world, BlockPos pos, IBlockState state, Random random) {
        if (world.field_72995_K || !((Boolean)state.func_177229_b((IProperty)field_176237_a)).booleanValue() || !((Boolean)state.func_177229_b((IProperty)field_176236_b)).booleanValue() || !world.func_175707_a(pos.func_177982_a(-6, 0, -6), pos.func_177982_a(6, 0, 6))) {
            return;
        }
        if (BlockCherryLeaves.hasSupport(world, pos)) {
            world.func_180501_a(pos, state.func_177226_a((IProperty)field_176236_b, (Comparable)Boolean.valueOf(false)), 4);
        } else {
            this.func_176226_b(world, pos, state, 0);
            WaterloggedBlockApi.restoreFluid(world, pos, state, 3);
        }
    }

    private static boolean hasSupport(World world, BlockPos origin) {
        ArrayDeque<BlockPos> frontier = new ArrayDeque<BlockPos>();
        HashSet<BlockPos> visited = new HashSet<BlockPos>();
        frontier.add(origin);
        visited.add(origin);
        for (int distance = 1; distance <= 6 && !frontier.isEmpty(); ++distance) {
            int layerSize = frontier.size();
            for (int index = 0; index < layerSize; ++index) {
                BlockPos pos = (BlockPos)frontier.removeFirst();
                for (EnumFacing facing : EnumFacing.values()) {
                    BlockPos adjacent = pos.func_177972_a(facing);
                    if (!visited.add(adjacent)) continue;
                    IBlockState state = world.func_180495_p(adjacent);
                    Block block = state.func_177230_c();
                    if (block.canSustainLeaves(state, (IBlockAccess)world, adjacent)) {
                        return true;
                    }
                    if (distance >= 6 || !block.isLeaves(state, (IBlockAccess)world, adjacent)) continue;
                    frontier.addLast(adjacent);
                }
            }
        }
        return false;
    }

    @SideOnly(value=Side.CLIENT)
    public void func_180655_c(IBlockState state, World world, BlockPos pos, Random random) {
        if (random.nextInt(10) == 0 && !world.func_180495_p(pos.func_177977_b()).isSideSolid((IBlockAccess)world, pos.func_177977_b(), EnumFacing.UP)) {
            ParticleCherryLeaf.spawn(world, (double)pos.func_177958_n() + random.nextDouble(), (double)pos.func_177956_o() - 0.05, (double)pos.func_177952_p() + random.nextDouble(), random);
        }
    }
}

