package com.canoestudio.retrofuturetrailsandtales.item;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.block.BlockStandingSign;
import net.minecraft.block.BlockWallSign;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemSign;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.server.SPacketBlockChange;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

import com.canoestudio.retrofuturecore.core.RFCGameplayHooks;
import com.canoestudio.retrofuturetrailsandtales.block
        .TrailsWoodStandingSign;
import com.canoestudio.retrofuturetrailsandtales.block
        .TrailsWoodWallSign;

public final class ItemTrailsWoodSign extends ItemSign {
    private final TrailsWoodStandingSign standingSign;
    private final TrailsWoodWallSign wallSign;

    public ItemTrailsWoodSign(TrailsWoodStandingSign standingSign,
                              TrailsWoodWallSign wallSign) {
        this.standingSign = standingSign;
        this.wallSign = wallSign;
    }

    @Override
    public int getItemBurnTime(ItemStack stack) {
        return 200;
    }

    @Override
    public EnumActionResult onItemUse(EntityPlayer player, World world,
                                      BlockPos pos, EnumHand hand,
                                      EnumFacing facing, float hitX,
                                      float hitY, float hitZ) {
        IBlockState clicked = world.getBlockState(pos);
        boolean replaceable =
                clicked.getBlock().isReplaceable(world, pos);
        if (facing == EnumFacing.DOWN
                || !clicked.getMaterial().isSolid() && !replaceable) {
            return EnumActionResult.FAIL;
        }
        BlockPos target = replaceable ? pos : pos.offset(facing);
        ItemStack stack = player.getHeldItem(hand);
        if (!player.canPlayerEdit(target, facing, stack)) {
            return EnumActionResult.FAIL;
        }
        EnumFacing placementFacing = facing;
        if (placementFacing == EnumFacing.UP
                ? !standingSign.canPlaceBlockAt(world, target)
                : !wallSign.canPlaceBlockOnSide(
                world, target, placementFacing)) {
            if (!replaceable || !standingSign.canPlaceBlockAt(
                    world, target)) {
                return EnumActionResult.FAIL;
            }
            placementFacing = EnumFacing.UP;
        }
        if (world.isRemote) {
            return EnumActionResult.SUCCESS;
        }
        IBlockState state = placementFacing == EnumFacing.UP
                ? standingSign.getDefaultState().withProperty(
                BlockStandingSign.ROTATION,
                MathHelper.floor((player.rotationYaw + 180.0F)
                        * 16.0F / 360.0F + 0.5D) & 15)
                : wallSign.getDefaultState().withProperty(
                BlockWallSign.FACING, placementFacing);
        state = RFCGameplayHooks.waterlogPlacedBlockState(state, world, target);
        if (!world.setBlockState(target, state, 11)) {
            return EnumActionResult.FAIL;
        }
        TileEntity tile = world.getTileEntity(target);
        if (tile instanceof TileEntitySign
                && !ItemBlock.setTileEntityNBT(
                world, player, target, stack)) {
            if (player instanceof EntityPlayerMP) {
                ((EntityPlayerMP) player).connection.sendPacket(
                        new SPacketBlockChange(world, target));
            }
            player.openEditSign((TileEntitySign) tile);
        }
        if (player instanceof EntityPlayerMP) {
            CriteriaTriggers.PLACED_BLOCK.trigger(
                    (EntityPlayerMP) player, target, stack);
        }
        if (!player.capabilities.isCreativeMode) {
            stack.shrink(1);
        }
        return EnumActionResult.SUCCESS;
    }
}
