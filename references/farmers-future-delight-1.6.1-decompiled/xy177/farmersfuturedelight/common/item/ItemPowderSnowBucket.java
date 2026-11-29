/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class ItemPowderSnowBucket
extends Item {
    public ItemPowderSnowBucket() {
        this.func_77625_d(1);
        this.func_77642_a(Items.field_151133_ar);
    }

    @SideOnly(value=Side.CLIENT)
    public void func_150895_a(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            items.add((Object)new ItemStack((Item)this));
        }
    }

    public EnumActionResult func_180614_a(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        ItemStack stack;
        Block powderSnow = FFDItems.effectiveBlock(FFDBlocks.POWDER_SNOW);
        if (powderSnow == null) {
            return EnumActionResult.FAIL;
        }
        IBlockState clickedState = world.func_180495_p(pos);
        if (clickedState.func_177230_c() == powderSnow || !clickedState.func_177230_c().func_176200_f((IBlockAccess)world, pos)) {
            pos = pos.func_177972_a(facing);
        }
        if ((stack = player.func_184586_b(hand)).func_190926_b() || !player.func_175151_a(pos, facing, stack) || !world.func_190527_a(powderSnow, pos, true, facing, (Entity)player)) {
            return EnumActionResult.FAIL;
        }
        IBlockState placementState = powderSnow.getStateForPlacement(world, pos, facing, hitX, hitY, hitZ, stack.func_77960_j(), (EntityLivingBase)player, hand);
        if (!world.func_180501_a(pos, placementState, 11)) {
            return EnumActionResult.FAIL;
        }
        IBlockState placedState = world.func_180495_p(pos);
        if (placedState.func_177230_c() == powderSnow) {
            powderSnow.func_180633_a(world, pos, placedState, (EntityLivingBase)player, stack);
        }
        world.func_184133_a(player, pos, FFDSounds.BUCKET_EMPTY_POWDER_SNOW, SoundCategory.BLOCKS, 1.0f, 1.0f);
        if (!world.field_72995_K && !player.field_71075_bZ.field_75098_d) {
            player.func_184611_a(hand, new ItemStack(Items.field_151133_ar));
        }
        return EnumActionResult.SUCCESS;
    }
}

