/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.advancements.CriteriaTriggers
 *  net.minecraft.block.BlockStandingSign
 *  net.minecraft.block.BlockWallSign
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemSign
 *  net.minecraft.item.ItemStack
 *  net.minecraft.network.Packet
 *  net.minecraft.network.play.server.SPacketBlockChange
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.tileentity.TileEntitySign
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.block.BlockStandingSign;
import net.minecraft.block.BlockWallSign;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemSign;
import net.minecraft.item.ItemStack;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketBlockChange;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.block.BlockWoodStandingSign;
import xy177.farmersfuturedelight.common.block.BlockWoodWallSign;
import xy177.farmersfuturedelight.common.block.IBlockWoodSign;
import xy177.farmersfuturedelight.core.FFDGameplayHooks;

public class ItemWoodSign
extends ItemSign {
    private final BlockWoodStandingSign standingSign;
    private final BlockWoodWallSign wallSign;

    public ItemWoodSign(BlockWoodStandingSign standingSign, BlockWoodWallSign wallSign) {
        this.standingSign = standingSign;
        this.wallSign = wallSign;
    }

    public int getItemBurnTime(ItemStack stack) {
        return this.standingSign.isNetherWood() ? 0 : 200;
    }

    public EnumActionResult func_180614_a(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        IBlockState placeState;
        IBlockWoodSign target;
        ItemStack stack;
        IBlockState clickedState = world.func_180495_p(pos);
        boolean replaceable = clickedState.func_177230_c().func_176200_f((IBlockAccess)world, pos);
        if (facing == EnumFacing.DOWN || !clickedState.func_185904_a().func_76220_a() && !replaceable) {
            return EnumActionResult.FAIL;
        }
        BlockPos placementPos = replaceable ? pos : pos.func_177972_a(facing);
        if (!player.func_175151_a(placementPos, facing, stack = player.func_184586_b(hand))) {
            return EnumActionResult.FAIL;
        }
        EnumFacing placementFacing = facing;
        IBlockWoodSign iBlockWoodSign = target = placementFacing == EnumFacing.UP ? this.standingSign : this.wallSign;
        if (!target.func_176198_a(world, placementPos, placementFacing)) {
            if (!replaceable || !this.standingSign.func_176198_a(world, placementPos, EnumFacing.UP)) {
                return EnumActionResult.FAIL;
            }
            placementFacing = EnumFacing.UP;
        }
        if (world.field_72995_K) {
            return EnumActionResult.SUCCESS;
        }
        pos = placementPos;
        if (placementFacing == EnumFacing.UP) {
            int rotation = MathHelper.func_76128_c((double)((double)((player.field_70177_z + 180.0f) * 16.0f / 360.0f) + 0.5)) & 0xF;
            placeState = this.standingSign.func_176223_P().func_177226_a((IProperty)BlockStandingSign.field_176413_a, (Comparable)Integer.valueOf(rotation));
        } else {
            placeState = this.wallSign.func_176223_P().func_177226_a((IProperty)BlockWallSign.field_176412_a, (Comparable)placementFacing);
        }
        placeState = FFDGameplayHooks.waterlogPlacedBlockState(placeState, world, pos);
        if (!world.func_180501_a(pos, placeState, 11)) {
            return EnumActionResult.FAIL;
        }
        TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileEntitySign && !ItemBlock.func_179224_a((World)world, (EntityPlayer)player, (BlockPos)pos, (ItemStack)stack)) {
            if (player instanceof EntityPlayerMP) {
                ((EntityPlayerMP)player).field_71135_a.func_147359_a((Packet)new SPacketBlockChange(world, pos));
            }
            player.func_175141_a((TileEntitySign)tile);
        }
        if (player instanceof EntityPlayerMP) {
            CriteriaTriggers.field_193137_x.func_193173_a((EntityPlayerMP)player, pos, stack);
        }
        if (!player.field_71075_bZ.field_75098_d) {
            stack.func_190918_g(1);
        }
        return EnumActionResult.SUCCESS;
    }
}

