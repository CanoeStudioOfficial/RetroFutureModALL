package com.canoestudio.retrofuturetrailsandtales.item;

import com.canoestudio.retrofuturetrailsandtales.block.TrailsHangingSignBlock;
import com.canoestudio.retrofuturetrailsandtales.tile.TrailsHangingSignTileEntity;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class ItemTrailsHangingSign extends Item {
    private final TrailsHangingSignBlock ceiling;
    private final TrailsHangingSignBlock wall;

    public ItemTrailsHangingSign(TrailsHangingSignBlock ceiling,
                                 TrailsHangingSignBlock wall) {
        this.ceiling = ceiling;
        this.wall = wall;
        setMaxStackSize(16);
    }

    @Override
    public EnumActionResult onItemUse(EntityPlayer player, World world,
                                      BlockPos pos, EnumHand hand,
                                      EnumFacing face, float hitX, float hitY,
                                      float hitZ) {
        if (face == EnumFacing.UP) {
            return EnumActionResult.FAIL;
        }
        IBlockState clicked = world.getBlockState(pos);
        BlockPos target = clicked.getBlock().isReplaceable(world, pos)
                ? pos : pos.offset(face);
        ItemStack stack = player.getHeldItem(hand);
        TrailsHangingSignBlock block =
                face == EnumFacing.DOWN ? ceiling : wall;
        IBlockState state = block.getStateForPlacement(world, target,
                face, hitX, hitY, hitZ, 0, player, hand);
        if (!block.canPlaceBlockAt(world, target)
                || !world.mayPlace(block, target, false, face, player)) {
            return EnumActionResult.FAIL;
        }
        if (world.isRemote) {
            return EnumActionResult.SUCCESS;
        }
        world.setBlockState(target, state, 11);
        ItemBlock.setTileEntityNBT(world, player, target, stack);
        TileEntity tile = world.getTileEntity(target);
        if (tile instanceof TrailsHangingSignTileEntity) {
            TrailsHangingSignTileEntity sign =
                    (TrailsHangingSignTileEntity) tile;
            sign.setAttached(face == EnumFacing.DOWN
                    && player.isSneaking());
            player.openEditSign(sign);
        }
        SoundType sound = block.getSoundType(state, world, target, player);
        world.playSound(null, target, sound.getPlaceSound(),
                SoundCategory.BLOCKS, (sound.getVolume() + 1.0F) / 2.0F,
                sound.getPitch() * 0.8F);
        if (!player.capabilities.isCreativeMode) {
            stack.shrink(1);
        }
        return EnumActionResult.SUCCESS;
    }
}
