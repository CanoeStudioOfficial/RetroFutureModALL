package com.canoestudio.retrofuturecore.common.block;

import java.util.Random;

import java.util.List;

import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.IGrowable;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import javax.annotation.Nullable;
import net.minecraft.world.World;

import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.api.lushcave.LushCavesContentSupport;
import com.canoestudio.retrofuturecore.common.RFCCreativeTab;
import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import com.canoestudio.retrofuturecore.common.registry.RFCSounds;
import com.canoestudio.retrofuturecore.common.worldgen.WorldGenAzaleaTree;
import com.canoestudio.retrofuturecore.common.worldgen.RFCLushCaveBlockProvider;
import com.canoestudio.retrofuturecore.core.RFCHeightHooks;

public class BlockAzalea extends BlockBush implements IGrowable {
    private static final AxisAlignedBB AZALEA_AABB =
            new AxisAlignedBB(0.0D, 0.0D, 0.0D, 1.0D, 1.0D, 1.0D);
    private static final AxisAlignedBB STEM_AABB =
            new AxisAlignedBB(0.375D, 0.0D, 0.375D, 0.625D, 0.5D, 0.625D);
    private static final AxisAlignedBB CROWN_AABB =
            new AxisAlignedBB(0.0D, 0.5D, 0.0D, 1.0D, 1.0D, 1.0D);
    private final boolean flowering;

    public BlockAzalea(boolean flowering) {
        super(Material.PLANTS);
        this.flowering = flowering;
        String name = flowering ? "flowering_azalea" : "azalea";
        setRegistryName(LushCavesContentSupport.MODID, name);
        setTranslationKey(LushCavesContentSupport.MODID + "." + name);
        setCreativeTab(RFCCreativeTab.INSTANCE);
        setHardness(0.0F);
        setSoundType(flowering ? RFCSounds.FLOWERING_AZALEA : RFCSounds.AZALEA);
    }

    @Override
    public boolean canPlaceBlockAt(World world, BlockPos pos) {
        return RFCItems.isAzaleaEnabled()
                && world.getBlockState(pos).getBlock().isReplaceable(world, pos)
                && canGrowOn(world.getBlockState(pos.down()));
    }

    @Override
    public boolean canBlockStay(World world, BlockPos pos, IBlockState state) {
        return RFCItems.isAzaleaEnabled() && canGrowOn(world.getBlockState(pos.down()));
    }

    @Override
    public boolean canGrow(World world, BlockPos pos, IBlockState state, boolean isClient) {
        return RFCItems.isAzaleaEnabled()
                && pos.getY() + 6 < RFCHeightHooks.maxYExclusive(world)
                && !world.getBlockState(pos.up()).getMaterial().isLiquid();
    }

    @Override
    public boolean canUseBonemeal(World world, Random random, BlockPos pos, IBlockState state) {
        return RFCItems.isAzaleaEnabled() && random.nextFloat() < 0.45F;
    }

    @Override
    public void grow(World world, Random random, BlockPos pos, IBlockState state) {
        world.setBlockState(pos, Blocks.AIR.getDefaultState(), 4);
        if (!WorldGenAzaleaTree.INSTANCE.generate(world, random, pos)) {
            world.setBlockState(pos, state, 4);
        }
    }

    public static boolean canGrowOn(IBlockState state) {
        Block block = state.getBlock();
        return block == Blocks.GRASS || block == Blocks.DIRT || block == Blocks.MYCELIUM
                || block == Blocks.FARMLAND || block == Blocks.CLAY
                || RFCLushCaveBlockProvider.get().isMossBlock(state)
                || RFCLushCaveBlockProvider.get().isRootedDirt(state);
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, net.minecraft.world.IBlockAccess source,
                                        BlockPos pos) {
        return AZALEA_AABB;
    }

    public boolean isFlowering() {
        return flowering;
    }

    @Override
    public void addCollisionBoxToList(IBlockState state, World world, BlockPos pos,
                                      AxisAlignedBB entityBox, List<AxisAlignedBB> collidingBoxes,
                                      @Nullable Entity entity, boolean isActualState) {
        addCollisionBoxToList(pos, entityBox, collidingBoxes, STEM_AABB);
        addCollisionBoxToList(pos, entityBox, collidingBoxes, CROWN_AABB);
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(IBlockState state,
                                                  net.minecraft.world.IBlockAccess world,
                                                  BlockPos pos) {
        return AZALEA_AABB;
    }

    @Override
    public EnumPushReaction getPushReaction(IBlockState state) {
        return EnumPushReaction.DESTROY;
    }
}
