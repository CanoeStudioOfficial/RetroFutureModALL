/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.IGrowable
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.IGrowable;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.worldgen.NetherForestFeatures;

public class BlockNetherNylium
extends Block
implements IGrowable {
    private final boolean warped;

    public BlockNetherNylium(boolean warped) {
        super(Material.field_151577_b);
        this.warped = warped;
        String name = warped ? "warped_nylium" : "crimson_nylium";
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.4f);
        this.func_149672_a(FFDSounds.NYLIUM);
        this.setHarvestLevel("pickaxe", 0);
        this.func_149675_a(true);
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (!world.field_72995_K && world.func_180495_p(pos.func_177984_a()).getLightOpacity((IBlockAccess)world, pos.func_177984_a()) >= 15) {
            world.func_180501_a(pos, Blocks.field_150424_aL.func_176223_P(), 3);
        }
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return Item.func_150898_a((Block)Blocks.field_150424_aL);
    }

    public boolean func_176473_a(World world, BlockPos pos, IBlockState state, boolean isClient) {
        return this.isEnabled() && world.func_175623_d(pos.func_177984_a());
    }

    public boolean func_180670_a(World world, Random random, BlockPos pos, IBlockState state) {
        return this.isEnabled() && world.func_175623_d(pos.func_177984_a());
    }

    public void func_176474_b(World world, Random random, BlockPos pos, IBlockState state) {
        if (this.isEnabled()) {
            NetherForestFeatures.growNyliumVegetation(world, random, pos, this.warped);
        }
    }

    public boolean isWarped() {
        return this.warped;
    }

    private boolean isEnabled() {
        return this.warped ? FFDItems.isWarpedEnabled() : FFDItems.isCrimsonEnabled();
    }
}

