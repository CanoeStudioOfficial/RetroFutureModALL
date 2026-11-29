/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.advancements.CriteriaTriggers
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.ActionResult
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.RayTraceResult$Type
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.BlockSnapshot
 *  net.minecraftforge.event.ForgeEventFactory
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.block.SoundType;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraftforge.common.util.BlockSnapshot;
import net.minecraftforge.event.ForgeEventFactory;
import xy177.farmersfuturedelight.common.block.BlockBigDripleaf;
import xy177.farmersfuturedelight.common.block.BlockBigDripleafStem;
import xy177.farmersfuturedelight.common.block.DripleafPlacement;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public class ItemBigDripleaf
extends Item {
    public EnumActionResult func_180614_a(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        BlockPos plantPos = DripleafPlacement.canReplace(world, pos) ? pos : pos.func_177972_a(facing);
        ItemStack stack = player.func_184586_b(hand);
        if (!FFDItems.isDripleafEnabled() || stack.func_190926_b() || !player.func_175151_a(plantPos, facing, stack) || !DripleafPlacement.canPlaceHead(world, plantPos)) {
            return EnumActionResult.FAIL;
        }
        IBlockState below = world.func_180495_p(plantPos.func_177977_b());
        EnumFacing plantFacing = player.func_174811_aO().func_176734_d();
        if (BlockBigDripleaf.isBigDripleaf(below)) {
            plantFacing = (EnumFacing)below.func_177229_b((IProperty)BlockBigDripleaf.FACING);
        } else if (below.func_177230_c() == FFDBlocks.BIG_DRIPLEAF_STEM) {
            plantFacing = (EnumFacing)below.func_177229_b((IProperty)BlockBigDripleafStem.FACING);
        }
        IBlockState placedState = DripleafPlacement.headState(world, plantPos, plantFacing);
        BlockSnapshot targetSnapshot = BlockSnapshot.getBlockSnapshot((World)world, (BlockPos)plantPos);
        BlockSnapshot belowSnapshot = BlockSnapshot.getBlockSnapshot((World)world, (BlockPos)plantPos.func_177977_b());
        if (!world.func_180501_a(plantPos, placedState, 11)) {
            return EnumActionResult.FAIL;
        }
        if (ForgeEventFactory.onPlayerBlockPlace((EntityPlayer)player, (BlockSnapshot)targetSnapshot, (EnumFacing)facing, (EnumHand)hand).isCanceled()) {
            targetSnapshot.restore(true, false);
            belowSnapshot.restore(true, false);
            return EnumActionResult.FAIL;
        }
        world.func_180501_a(plantPos, placedState, 11);
        IBlockState current = world.func_180495_p(plantPos);
        SoundType sound = current.func_177230_c().getSoundType(current, world, plantPos, (Entity)player);
        world.func_184133_a(player, plantPos, sound.func_185841_e(), SoundCategory.BLOCKS, (sound.func_185843_a() + 1.0f) / 2.0f, sound.func_185847_b() * 0.8f);
        if (player instanceof EntityPlayerMP) {
            CriteriaTriggers.field_193137_x.func_193173_a((EntityPlayerMP)player, plantPos, stack);
        }
        player.func_71029_a(StatList.func_188057_b((Item)this));
        if (!player.field_71075_bZ.field_75098_d) {
            stack.func_190918_g(1);
        }
        return EnumActionResult.SUCCESS;
    }

    public ActionResult<ItemStack> func_77659_a(World world, EntityPlayer player, EnumHand hand) {
        ItemStack stack = player.func_184586_b(hand);
        RayTraceResult hit = this.func_77621_a(world, player, false);
        if (hit == null || hit.field_72313_a != RayTraceResult.Type.BLOCK) {
            return new ActionResult(EnumActionResult.PASS, (Object)stack);
        }
        EnumActionResult result = this.func_180614_a(player, world, hit.func_178782_a(), hand, hit.field_178784_b, 0.5f, 0.5f, 0.5f);
        return new ActionResult(result, (Object)stack);
    }

    public void func_150895_a(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (FFDItems.isDripleafEnabled() && this.func_194125_a(tab)) {
            items.add((Object)new ItemStack((Item)this));
        }
    }
}

