package com.canoestudio.retrofuturethewildupdate;

import net.minecraft.block.Block;
import net.minecraft.block.BlockStandingSign;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;

public final class WildSignItem extends Item {
    private final Block standing;
    private final Block wall;

    public WildSignItem(Block standing, Block wall) {
        this.standing = standing;
        this.wall = wall;
        maxStackSize = 16;
    }

    @Override
    public EnumActionResult onItemUse(EntityPlayer player, World world, BlockPos pos,
                                      EnumHand hand, EnumFacing facing, float hitX,
                                      float hitY, float hitZ) {
        ItemStack stack = player.getHeldItem(hand);
        if (facing == EnumFacing.DOWN || !player.canPlayerEdit(pos.offset(facing), facing, stack)) {
            return EnumActionResult.FAIL;
        }
        BlockPos placed = pos.offset(facing);
        if (!standing.canPlaceBlockAt(world, placed)) {
            return EnumActionResult.FAIL;
        }
        int rotation = MathHelper.floor((player.rotationYaw + 180.0F) * 16.0F / 360.0F + 0.5D) & 15;
        IBlockState state = standing.getDefaultState()
                .withProperty(BlockStandingSign.ROTATION, rotation);
        if (!world.setBlockState(placed, state, 11)) {
            return EnumActionResult.FAIL;
        }
        world.updateComparatorOutputLevel(placed, standing);
        TileEntity tile = world.getTileEntity(placed);
        if (tile instanceof TileEntitySign) {
            TileEntitySign sign = (TileEntitySign) tile;
            for (int line = 0; line < sign.signText.length; line++) {
                sign.signText[line] = new TextComponentString("");
            }
            sign.markDirty();
        }
        stack.shrink(1);
        return EnumActionResult.SUCCESS;
    }
}
