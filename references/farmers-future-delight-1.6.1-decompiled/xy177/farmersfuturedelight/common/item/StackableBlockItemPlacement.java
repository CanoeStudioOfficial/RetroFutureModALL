/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.advancements.CriteriaTriggers
 *  net.minecraft.block.Block
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.properties.PropertyInteger
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

final class StackableBlockItemPlacement {
    private StackableBlockItemPlacement() {
    }

    static EnumActionResult tryStack(EntityPlayer player, World world, BlockPos clickedPos, EnumFacing facing, EnumHand hand, Block block, PropertyInteger countProperty, int maximum, int updateFlags) {
        BlockPos target;
        if (player.func_70093_af()) {
            return EnumActionResult.PASS;
        }
        EnumActionResult clicked = StackableBlockItemPlacement.tryStackAt(player, world, clickedPos, facing, hand, block, countProperty, maximum, updateFlags);
        if (clicked != EnumActionResult.PASS) {
            return clicked;
        }
        IBlockState clickedState = world.func_180495_p(clickedPos);
        BlockPos blockPos = target = clickedState.func_177230_c().func_176200_f((IBlockAccess)world, clickedPos) ? clickedPos : clickedPos.func_177972_a(facing);
        if (target.equals((Object)clickedPos)) {
            return EnumActionResult.PASS;
        }
        return StackableBlockItemPlacement.tryStackAt(player, world, target, facing, hand, block, countProperty, maximum, updateFlags);
    }

    static EnumActionResult tryStackAt(EntityPlayer player, World world, BlockPos pos, EnumFacing facing, EnumHand hand, Block block, PropertyInteger countProperty, int maximum, int updateFlags) {
        IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() != block) {
            return EnumActionResult.PASS;
        }
        int count = (Integer)state.func_177229_b((IProperty)countProperty);
        if (count >= maximum) {
            return EnumActionResult.PASS;
        }
        ItemStack stack = player.func_184586_b(hand);
        if (stack.func_190926_b() || !player.func_175151_a(pos, facing, stack)) {
            return EnumActionResult.FAIL;
        }
        IBlockState next = state.func_177226_a((IProperty)countProperty, (Comparable)Integer.valueOf(count + 1));
        AxisAlignedBB collision = next.func_185890_d((IBlockAccess)world, pos);
        if (collision != null && !world.func_72855_b(collision.func_186670_a(pos))) {
            return EnumActionResult.FAIL;
        }
        if (!world.func_180501_a(pos, next, updateFlags)) {
            return EnumActionResult.FAIL;
        }
        SoundType sound = block.getSoundType(next, world, pos, (Entity)player);
        world.func_184133_a(player, pos, sound.func_185841_e(), SoundCategory.BLOCKS, (sound.func_185843_a() + 1.0f) / 2.0f, sound.func_185847_b() * 0.8f);
        if (player instanceof EntityPlayerMP) {
            CriteriaTriggers.field_193137_x.func_193173_a((EntityPlayerMP)player, pos, stack);
        }
        if (!player.field_71075_bZ.field_75098_d) {
            stack.func_190918_g(1);
        }
        return EnumActionResult.SUCCESS;
    }
}

