/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemFood
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.block.BlockCaveVines;
import xy177.farmersfuturedelight.common.block.BlockCaveVinesBase;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public class ItemGlowBerries
extends ItemFood {
    public ItemGlowBerries() {
        super(2, 0.1f, false);
    }

    public EnumActionResult func_180614_a(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        if (facing != EnumFacing.DOWN) {
            return EnumActionResult.PASS;
        }
        BlockPos vinePos = pos.func_177977_b();
        ItemStack stack = player.func_184586_b(hand);
        if (!(FFDItems.isGlowBerryEnabled() && player.func_175151_a(vinePos, facing, stack) && world.func_175623_d(vinePos) && FFDBlocks.CAVE_VINES.func_176196_c(world, vinePos))) {
            return EnumActionResult.FAIL;
        }
        if (!world.field_72995_K) {
            boolean body = BlockCaveVinesBase.isCaveVine(world.func_180495_p(vinePos.func_177977_b()));
            IBlockState state = body ? FFDBlocks.CAVE_VINES_PLANT.func_176223_P() : FFDBlocks.CAVE_VINES.func_176223_P();
            world.func_180501_a(vinePos, state, 3);
            if (!body) {
                BlockCaveVines.setAge(world, vinePos, world.field_73012_v.nextInt(25));
            }
            SoundType sound = state.func_177230_c().getSoundType(state, world, vinePos, (Entity)player);
            world.func_184133_a(null, vinePos, sound.func_185841_e(), SoundCategory.BLOCKS, (sound.func_185843_a() + 1.0f) / 2.0f, sound.func_185847_b() * 0.8f);
            if (!player.field_71075_bZ.field_75098_d) {
                stack.func_190918_g(1);
            }
        }
        return EnumActionResult.SUCCESS;
    }

    public void func_150895_a(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (FFDItems.isGlowBerryEnabled() && this.func_194125_a(tab)) {
            items.add((Object)new ItemStack((Item)this));
        }
    }
}

