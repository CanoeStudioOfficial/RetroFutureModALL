package com.canoestudio.retrofuturethewildupdate.block;

import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import com.canoestudio.retrofuturethewildupdate.WildBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.init.PotionTypes;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionUtils;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

public final class WildMudBlock extends Block {
    private static final AxisAlignedBB COLLISION =
            new AxisAlignedBB(0.0D, 0.0D, 0.0D, 1.0D, 0.875D, 1.0D);

    public WildMudBlock() {
        super(Material.GROUND, MapColor.CYAN);
        setHardness(0.5F);
        setResistance(0.16666667F);
        setSoundType(SoundType.GROUND);
        setHarvestLevel("shovel", 0);
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(IBlockState state,
                                                  IBlockAccess world,
                                                  BlockPos pos) {
        return COLLISION;
    }

    @Override
    public boolean causesSuffocation(IBlockState state) {
        return false;
    }

    public static boolean moisten(World world, BlockPos pos, ItemStack stack) {
        if (stack.getItem() != Items.POTIONITEM
                || PotionUtils.getPotionFromItem(stack) != PotionTypes.WATER) {
            return false;
        }
        IBlockState state = world.getBlockState(pos);
        Block block = state.getBlock();
        if ((block != net.minecraft.init.Blocks.DIRT
                || state.getValue(BlockDirt.VARIANT)
                        == BlockDirt.DirtType.PODZOL)
                && block != RFCBlocks.ROOTED_DIRT) {
            return false;
        }
        if (!world.isRemote) {
            if (!world.setBlockState(pos, WildBlocks.MUD.getDefaultState(), 3)) {
                return false;
            }
            world.playSound((EntityPlayer) null, pos, SoundEvents.ITEM_BOTTLE_EMPTY,
                    SoundCategory.BLOCKS, 1.0F, 1.0F);
            if (world instanceof WorldServer) {
                ((WorldServer) world).spawnParticle(EnumParticleTypes.WATER_SPLASH,
                        pos.getX() + 0.5D, pos.getY() + 1.0D, pos.getZ() + 0.5D,
                        5, 0.3D, 0.0D, 0.3D, 0.0D);
            }
        }
        return true;
    }
}
