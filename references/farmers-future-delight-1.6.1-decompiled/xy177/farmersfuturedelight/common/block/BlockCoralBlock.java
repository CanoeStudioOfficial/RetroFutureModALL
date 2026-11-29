/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.MapColor
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockCoralBlock
extends Block {
    private final int coralIndex;
    private final BlockCoralBlock deadVariant;

    public BlockCoralBlock(String name, int coralIndex, BlockCoralBlock deadVariant) {
        super(Material.field_151576_e, BlockCoralBlock.mapColor(coralIndex, deadVariant != null));
        this.coralIndex = coralIndex;
        this.deadVariant = deadVariant;
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(1.5f);
        this.func_149752_b(10.0f);
        this.setHarvestLevel("pickaxe", 0);
        this.func_149672_a(deadVariant == null ? SoundType.field_185851_d : FFDSounds.CORAL);
    }

    private static MapColor mapColor(int coralIndex, boolean alive) {
        if (!alive) {
            return MapColor.field_151670_w;
        }
        switch (coralIndex) {
            case 0: {
                return MapColor.field_151649_A;
            }
            case 1: {
                return MapColor.field_151671_v;
            }
            case 2: {
                return MapColor.field_151678_z;
            }
            case 3: {
                return MapColor.field_151645_D;
            }
            case 4: {
                return MapColor.field_151673_t;
            }
        }
        return MapColor.field_151670_w;
    }

    public boolean isAlive() {
        return this.deadVariant != null;
    }

    public void func_176213_c(World world, BlockPos pos, IBlockState state) {
        super.func_176213_c(world, pos, state);
        this.scheduleDeath(world, pos);
    }

    public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
        this.scheduleDeath(world, pos);
    }

    public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
        if (!world.field_72995_K && this.isAlive() && !BlockCoralBlock.hasWater(world, pos)) {
            world.func_180501_a(pos, this.deadVariant.func_176223_P(), 2);
        }
    }

    private void scheduleDeath(World world, BlockPos pos) {
        if (!world.field_72995_K && this.isAlive() && !BlockCoralBlock.hasWater(world, pos)) {
            world.func_175684_a(pos, (Block)this, 60 + world.field_73012_v.nextInt(40));
        }
    }

    private static boolean hasWater(World world, BlockPos pos) {
        for (EnumFacing facing : EnumFacing.values()) {
            if (!WaterloggedBlockApi.containsWater((IBlockAccess)world, pos.func_177972_a(facing))) continue;
            return true;
        }
        return false;
    }

    public Item func_180660_a(IBlockState state, Random random, int fortune) {
        return this.isAlive() ? FFDItems.DEAD_CORAL_BLOCK_ITEMS[this.coralIndex] : FFDItems.DEAD_CORAL_BLOCK_ITEMS[this.coralIndex];
    }

    public boolean canSilkHarvest(World world, BlockPos pos, IBlockState state, EntityPlayer player) {
        return true;
    }

    protected ItemStack func_180643_i(IBlockState state) {
        return FFDItems.effectiveStack(this.isAlive() ? FFDItems.CORAL_BLOCK_ITEMS[this.coralIndex] : FFDItems.DEAD_CORAL_BLOCK_ITEMS[this.coralIndex]);
    }

    public ItemStack func_185473_a(World world, BlockPos pos, IBlockState state) {
        return this.func_180643_i(state);
    }
}

