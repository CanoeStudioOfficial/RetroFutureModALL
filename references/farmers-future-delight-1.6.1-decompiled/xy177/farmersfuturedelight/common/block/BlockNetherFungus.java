/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block$EnumOffsetType
 *  net.minecraft.block.IGrowable
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.IGrowable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.block.BlockNetherPlant;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.worldgen.FFDNetherBlockProvider;
import xy177.farmersfuturedelight.common.worldgen.WorldGenHugeFungus;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public class BlockNetherFungus
extends BlockNetherPlant
implements IGrowable {
    private final boolean warped;

    public BlockNetherFungus(boolean warped) {
        super(warped ? "warped_fungus" : "crimson_fungus", 8.0, 9.0, true);
        this.warped = warped;
    }

    public boolean func_176473_a(World world, BlockPos pos, IBlockState state, boolean isClient) {
        return this.isHugeFungusEnabled() && this.hasMatchingNylium(world, pos) && pos.func_177984_a().func_177956_o() < FFDHeightHooks.maxYExclusive(world);
    }

    public boolean func_180670_a(World world, Random random, BlockPos pos, IBlockState state) {
        return this.isHugeFungusEnabled() && random.nextFloat() < 0.4f;
    }

    public void func_176474_b(World world, Random random, BlockPos pos, IBlockState state) {
        if (!this.func_176473_a(world, pos, state, false)) {
            return;
        }
        world.func_175698_g(pos);
        if (!new WorldGenHugeFungus(this.warped, true).func_180709_b(world, random, pos)) {
            world.func_180501_a(pos, state, 3);
        }
    }

    @Override
    public boolean func_176196_c(World world, BlockPos pos) {
        return this.isPlantEnabled() && super.func_176196_c(world, pos);
    }

    @Override
    public boolean func_180671_f(World world, BlockPos pos, IBlockState state) {
        return this.isPlantEnabled() && super.func_180671_f(world, pos, state);
    }

    public boolean isWarped() {
        return this.warped;
    }

    @Override
    public Block.EnumOffsetType func_176218_Q() {
        return Block.EnumOffsetType.NONE;
    }

    private boolean hasMatchingNylium(World world, BlockPos pos) {
        return FFDNetherBlockProvider.get().isNylium(world.func_180495_p(pos.func_177977_b()), this.warped);
    }

    private boolean isPlantEnabled() {
        return this.warped ? FFDItems.isWarpedEnabled() : FFDItems.isCrimsonEnabled();
    }

    private boolean isHugeFungusEnabled() {
        return this.isPlantEnabled() && (this.warped ? FFDItems.isWarpedWoodEnabled() : FFDItems.isCrimsonWoodEnabled());
    }
}

