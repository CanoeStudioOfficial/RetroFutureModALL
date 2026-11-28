package com.canoestudio.retrofuturecore.common.block;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.block.IGrowable;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.EnumPlantType;
import net.minecraftforge.common.IPlantable;

import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.api.lushcave.LushCavesContentSupport;
import com.canoestudio.retrofuturecore.common.RFCCreativeTab;
import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import com.canoestudio.retrofuturecore.common.registry.RFCSounds;
import com.canoestudio.retrofuturecore.common.worldgen.RFCLushCaveBlockProvider;

public class BlockRootedDirt extends Block implements IGrowable {
    public BlockRootedDirt() {
        super(Material.GROUND);
        setRegistryName(LushCavesContentSupport.MODID, "rooted_dirt");
        setTranslationKey(LushCavesContentSupport.MODID + ".rooted_dirt");
        setCreativeTab(RFCCreativeTab.INSTANCE);
        setHardness(0.5F);
        setSoundType(RFCSounds.ROOTED_DIRT);
        setHarvestLevel("shovel", 0);
    }

    @Override
    public boolean canSustainPlant(IBlockState state, IBlockAccess world, BlockPos pos,
                                   EnumFacing direction, IPlantable plantable) {
        if (direction == EnumFacing.UP) {
            EnumPlantType type = plantable.getPlantType(world, pos.up());
            if (type == EnumPlantType.Plains) {
                return true;
            }
            if (type == EnumPlantType.Beach) {
                return world.getBlockState(pos.east()).getMaterial() == Material.WATER
                        || world.getBlockState(pos.west()).getMaterial() == Material.WATER
                        || world.getBlockState(pos.north()).getMaterial() == Material.WATER
                        || world.getBlockState(pos.south()).getMaterial() == Material.WATER;
            }
        }
        return super.canSustainPlant(state, world, pos, direction, plantable);
    }

    @Override
    public boolean canGrow(World world, BlockPos pos, IBlockState state, boolean isClient) {
        return RFCItems.isRootedDirtEnabled()
                && RFCLushCaveBlockProvider.get().hangingRoots() != null
                && world.isAirBlock(pos.down());
    }

    @Override
    public boolean canUseBonemeal(World world, Random random, BlockPos pos, IBlockState state) {
        return RFCItems.isRootedDirtEnabled()
                && RFCLushCaveBlockProvider.get().hangingRoots() != null;
    }

    @Override
    public void grow(World world, Random random, BlockPos pos, IBlockState state) {
        BlockPos rootsPos = pos.down();
        IBlockState roots = RFCLushCaveBlockProvider.get().hangingRoots();
        if (roots != null && world.isAirBlock(rootsPos)
                && roots.getBlock().canPlaceBlockAt(world, rootsPos)) {
            world.setBlockState(rootsPos, roots, 3);
        }
    }
}
