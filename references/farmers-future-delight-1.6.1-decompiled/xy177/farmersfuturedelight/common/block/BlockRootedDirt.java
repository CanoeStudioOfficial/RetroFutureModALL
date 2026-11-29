/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.IGrowable
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.EnumPlantType
 *  net.minecraftforge.common.IPlantable
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.IGrowable;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.EnumPlantType;
import net.minecraftforge.common.IPlantable;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.worldgen.FFDLushCaveBlockProvider;

public class BlockRootedDirt
extends Block
implements IGrowable {
    public BlockRootedDirt() {
        super(Material.field_151578_c);
        this.setRegistryName("farmers_future_delight", "rooted_dirt");
        this.func_149663_c("farmers_future_delight.rooted_dirt");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.5f);
        this.func_149672_a(FFDSounds.ROOTED_DIRT);
        this.setHarvestLevel("shovel", 0);
    }

    public boolean canSustainPlant(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing direction, IPlantable plantable) {
        if (direction == EnumFacing.UP) {
            EnumPlantType type = plantable.getPlantType(world, pos.func_177984_a());
            if (type == EnumPlantType.Plains) {
                return true;
            }
            if (type == EnumPlantType.Beach) {
                return world.func_180495_p(pos.func_177974_f()).func_185904_a() == Material.field_151586_h || world.func_180495_p(pos.func_177976_e()).func_185904_a() == Material.field_151586_h || world.func_180495_p(pos.func_177978_c()).func_185904_a() == Material.field_151586_h || world.func_180495_p(pos.func_177968_d()).func_185904_a() == Material.field_151586_h;
            }
        }
        return super.canSustainPlant(state, world, pos, direction, plantable);
    }

    public boolean func_176473_a(World world, BlockPos pos, IBlockState state, boolean isClient) {
        return FFDItems.isRootedDirtEnabled() && FFDLushCaveBlockProvider.get().hangingRoots() != null && world.func_175623_d(pos.func_177977_b());
    }

    public boolean func_180670_a(World world, Random random, BlockPos pos, IBlockState state) {
        return FFDItems.isRootedDirtEnabled() && FFDLushCaveBlockProvider.get().hangingRoots() != null;
    }

    public void func_176474_b(World world, Random random, BlockPos pos, IBlockState state) {
        BlockPos rootsPos = pos.func_177977_b();
        IBlockState roots = FFDLushCaveBlockProvider.get().hangingRoots();
        if (roots != null && world.func_175623_d(rootsPos) && roots.func_177230_c().func_176196_c(world, rootsPos)) {
            world.func_180501_a(rootsPos, roots, 3);
        }
    }
}

