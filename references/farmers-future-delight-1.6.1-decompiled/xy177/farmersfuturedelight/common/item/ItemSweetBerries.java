/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.advancements.CriteriaTriggers
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.ItemFood
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.EnumPlantType
 *  net.minecraftforge.common.IPlantable
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.EnumPlantType;
import net.minecraftforge.common.IPlantable;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public class ItemSweetBerries
extends ItemFood
implements IPlantable {
    public ItemSweetBerries() {
        super(2, 0.1f, false);
    }

    public EnumPlantType getPlantType(IBlockAccess world, BlockPos pos) {
        return EnumPlantType.Plains;
    }

    public IBlockState getPlant(IBlockAccess world, BlockPos pos) {
        return FFDBlocks.SWEET_BERRY_BUSH.func_176223_P();
    }

    public EnumActionResult func_180614_a(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        if (!FFDItems.isSweetBerryEnabled()) {
            return EnumActionResult.PASS;
        }
        IBlockState clickedState = world.func_180495_p(pos);
        BlockPos plantPos = clickedState.func_177230_c().func_176200_f((IBlockAccess)world, pos) ? pos : pos.func_177972_a(facing);
        IBlockState replacedState = world.func_180495_p(plantPos);
        IBlockState state = FFDBlocks.SWEET_BERRY_BUSH.func_176223_P();
        if (!(player.func_175151_a(plantPos, facing, player.func_184586_b(hand)) && replacedState.func_177230_c().func_176200_f((IBlockAccess)world, plantPos) && FFDBlocks.SWEET_BERRY_BUSH.func_176196_c(world, plantPos))) {
            return EnumActionResult.FAIL;
        }
        if (!world.field_72995_K) {
            world.func_180501_a(plantPos, state, 3);
            SoundType sound = state.func_177230_c().getSoundType(state, world, plantPos, (Entity)player);
            world.func_184133_a(null, plantPos, sound.func_185841_e(), SoundCategory.BLOCKS, (sound.func_185843_a() + 1.0f) / 2.0f, sound.func_185847_b() * 0.8f);
            ItemStack held = player.func_184586_b(hand);
            if (player instanceof EntityPlayerMP) {
                CriteriaTriggers.field_193137_x.func_193173_a((EntityPlayerMP)player, plantPos, held);
            }
            if (!player.field_71075_bZ.field_75098_d) {
                held.func_190918_g(1);
            }
        }
        return EnumActionResult.SUCCESS;
    }
}

