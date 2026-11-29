/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.advancements.CriteriaTriggers
 *  net.minecraft.block.Block
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemStack
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.block.BlockHangingSign;
import xy177.farmersfuturedelight.common.tile.TileEntityHangingSign;
import xy177.farmersfuturedelight.core.FFDGameplayHooks;

public final class ItemHangingSign
extends Item {
    private final BlockHangingSign ceiling;
    private final BlockHangingSign wall;

    public ItemHangingSign(BlockHangingSign ceiling, BlockHangingSign wall) {
        this.ceiling = ceiling;
        this.wall = wall;
        this.setRegistryName(ceiling.getRegistryName());
        this.func_77655_b("farmers_future_delight." + ceiling.getWoodName() + "_hanging_sign");
        this.func_77637_a(FFDCreativeTab.INSTANCE);
        this.func_77625_d(16);
    }

    public int getItemBurnTime(ItemStack stack) {
        return this.ceiling.isNetherWood() ? 0 : 200;
    }

    public EnumActionResult func_180614_a(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing face, float hitX, float hitY, float hitZ) {
        boolean attached;
        ItemStack stack;
        if (face == EnumFacing.UP) {
            return EnumActionResult.FAIL;
        }
        IBlockState clicked = world.func_180495_p(pos);
        BlockPos target = clicked.func_177230_c().func_176200_f((IBlockAccess)world, pos) ? pos : pos.func_177972_a(face);
        if (!player.func_175151_a(target, face, stack = player.func_184586_b(hand))) {
            return EnumActionResult.FAIL;
        }
        EnumFacing forward = player.func_174811_aO().func_176734_d();
        BlockHangingSign block = face == EnumFacing.DOWN ? this.ceiling : this.wall;
        boolean bl = attached = block == this.ceiling && this.ceiling.useCenterChain(world, target, forward, player.func_70093_af());
        int rotation = face == EnumFacing.DOWN ? (attached ? MathHelper.func_76128_c((double)((double)((player.field_70177_z + 180.0f) * 16.0f / 360.0f) + 0.5)) & 0xF : forward.func_176736_b() * 4) : (forward.func_176740_k() == face.func_176740_k() ? ItemHangingSign.nearestPerpendicular(player.field_70177_z, face) : forward).func_176736_b();
        IBlockState state = block.func_176203_a(rotation);
        if (!block.canSurvive(state, world, target) || !world.func_190527_a((Block)block, target, false, face, (Entity)player)) {
            return EnumActionResult.FAIL;
        }
        if (world.field_72995_K) {
            return EnumActionResult.SUCCESS;
        }
        if (!world.func_180501_a(target, state = FFDGameplayHooks.waterlogPlacedBlockState(state, world, target), 11)) {
            return EnumActionResult.FAIL;
        }
        boolean appliedNBT = ItemBlock.func_179224_a((World)world, (EntityPlayer)player, (BlockPos)target, (ItemStack)stack);
        TileEntity tile = world.func_175625_s(target);
        if (tile instanceof TileEntityHangingSign) {
            TileEntityHangingSign sign = (TileEntityHangingSign)tile;
            sign.setAttached(attached);
            if (!appliedNBT) {
                BlockHangingSign.openEditor(player, sign);
            }
        }
        SoundType sound = block.getSoundType(state, world, target, (Entity)player);
        world.func_184133_a(null, target, sound.func_185841_e(), SoundCategory.BLOCKS, (sound.func_185843_a() + 1.0f) / 2.0f, sound.func_185847_b() * 0.8f);
        if (player instanceof EntityPlayerMP) {
            CriteriaTriggers.field_193137_x.func_193173_a((EntityPlayerMP)player, target, stack);
        }
        if (!player.field_71075_bZ.field_75098_d) {
            stack.func_190918_g(1);
        }
        return EnumActionResult.SUCCESS;
    }

    private static EnumFacing nearestPerpendicular(float yaw, EnumFacing face) {
        double radians = Math.toRadians(yaw);
        return face.func_176740_k() == EnumFacing.Axis.X ? (Math.cos(radians) < 0.0 ? EnumFacing.SOUTH : EnumFacing.NORTH) : (Math.sin(radians) < 0.0 ? EnumFacing.WEST : EnumFacing.EAST);
    }
}

