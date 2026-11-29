/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockBush
 *  net.minecraft.block.IGrowable
 *  net.minecraft.block.material.EnumPushReaction
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.List;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.IGrowable;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.worldgen.FFDLushCaveBlockProvider;
import xy177.farmersfuturedelight.common.worldgen.WorldGenAzaleaTree;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public class BlockAzalea
extends BlockBush
implements IGrowable {
    private static final AxisAlignedBB AZALEA_AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);
    private static final AxisAlignedBB STEM_AABB = new AxisAlignedBB(0.375, 0.0, 0.375, 0.625, 0.5, 0.625);
    private static final AxisAlignedBB CROWN_AABB = new AxisAlignedBB(0.0, 0.5, 0.0, 1.0, 1.0, 1.0);
    private final boolean flowering;

    public BlockAzalea(boolean flowering) {
        super(Material.field_151585_k);
        this.flowering = flowering;
        String name = flowering ? "flowering_azalea" : "azalea";
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.0f);
        this.func_149672_a(flowering ? FFDSounds.FLOWERING_AZALEA : FFDSounds.AZALEA);
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        return FFDItems.isAzaleaEnabled() && world.func_180495_p(pos).func_177230_c().func_176200_f((IBlockAccess)world, pos) && BlockAzalea.canGrowOn(world.func_180495_p(pos.func_177977_b()));
    }

    public boolean func_180671_f(World world, BlockPos pos, IBlockState state) {
        return FFDItems.isAzaleaEnabled() && BlockAzalea.canGrowOn(world.func_180495_p(pos.func_177977_b()));
    }

    public boolean func_176473_a(World world, BlockPos pos, IBlockState state, boolean isClient) {
        return FFDItems.isAzaleaEnabled() && pos.func_177956_o() + 6 < FFDHeightHooks.maxYExclusive(world) && !world.func_180495_p(pos.func_177984_a()).func_185904_a().func_76224_d();
    }

    public boolean func_180670_a(World world, Random random, BlockPos pos, IBlockState state) {
        return FFDItems.isAzaleaEnabled() && random.nextFloat() < 0.45f;
    }

    public void func_176474_b(World world, Random random, BlockPos pos, IBlockState state) {
        world.func_180501_a(pos, Blocks.field_150350_a.func_176223_P(), 4);
        if (!WorldGenAzaleaTree.INSTANCE.func_180709_b(world, random, pos)) {
            world.func_180501_a(pos, state, 4);
        }
    }

    public static boolean canGrowOn(IBlockState state) {
        Block block = state.func_177230_c();
        return block == Blocks.field_150349_c || block == Blocks.field_150346_d || block == Blocks.field_150391_bh || block == Blocks.field_150458_ak || block == Blocks.field_150435_aG || FFDLushCaveBlockProvider.get().isMossBlock(state) || FFDLushCaveBlockProvider.get().isRootedDirt(state);
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
        return AZALEA_AABB;
    }

    public boolean isFlowering() {
        return this.flowering;
    }

    public void func_185477_a(IBlockState state, World world, BlockPos pos, AxisAlignedBB entityBox, List<AxisAlignedBB> collidingBoxes, @Nullable Entity entity, boolean isActualState) {
        BlockAzalea.func_185492_a((BlockPos)pos, (AxisAlignedBB)entityBox, collidingBoxes, (AxisAlignedBB)STEM_AABB);
        BlockAzalea.func_185492_a((BlockPos)pos, (AxisAlignedBB)entityBox, collidingBoxes, (AxisAlignedBB)CROWN_AABB);
    }

    public AxisAlignedBB func_180646_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return AZALEA_AABB;
    }

    public EnumPushReaction func_149656_h(IBlockState state) {
        return EnumPushReaction.DESTROY;
    }
}

