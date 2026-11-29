/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.common.block.BlockPinkPetals;
import xy177.farmersfuturedelight.common.item.StackableBlockItemPlacement;

public final class ItemPinkPetals
extends ItemBlock {
    public ItemPinkPetals(BlockPinkPetals block) {
        super((Block)block);
        this.setRegistryName(block.getRegistryName());
    }

    public EnumActionResult func_180614_a(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing side, float hitX, float hitY, float hitZ) {
        EnumActionResult result = StackableBlockItemPlacement.tryStack(player, world, pos, side, hand, this.field_150939_a, BlockPinkPetals.AMOUNT, 4, 11);
        return result == EnumActionResult.PASS ? super.func_180614_a(player, world, pos, hand, side, hitX, hitY, hitZ) : result;
    }

    @SideOnly(value=Side.CLIENT)
    public boolean func_179222_a(World world, BlockPos pos, EnumFacing side, EntityPlayer player, ItemStack stack) {
        IBlockState state = world.func_180495_p(pos);
        BlockPos target = state.func_177230_c().func_176200_f((IBlockAccess)world, pos) ? pos : pos.func_177972_a(side);
        return !player.func_70093_af() && (this.canStack(state) || this.canStack(world.func_180495_p(target))) || super.func_179222_a(world, pos, side, player, stack);
    }

    private boolean canStack(IBlockState state) {
        return state.func_177230_c() == this.field_150939_a && (Integer)state.func_177229_b((IProperty)BlockPinkPetals.AMOUNT) < 4;
    }
}

