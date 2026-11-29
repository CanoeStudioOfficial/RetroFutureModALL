/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.advancements.CriteriaTriggers
 *  net.minecraft.block.Block
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ActionResult
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.RayTraceResult$Type
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.BlockSnapshot
 *  net.minecraftforge.event.ForgeEventFactory
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.BlockSnapshot;
import net.minecraftforge.event.ForgeEventFactory;

public abstract class ItemUnderwaterPlant
extends ItemBlock {
    protected ItemUnderwaterPlant(Block block) {
        super(block);
        this.func_77656_e(0);
    }

    protected abstract boolean isFeatureEnabled();

    protected IBlockState getPlacementState(World world, BlockPos pos) {
        return this.field_150939_a.func_176223_P();
    }

    public EnumActionResult func_180614_a(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        return this.place(player, world, pos.func_177972_a(facing), facing, hand);
    }

    public ActionResult<ItemStack> func_77659_a(World world, EntityPlayer player, EnumHand hand) {
        ItemStack stack = player.func_184586_b(hand);
        RayTraceResult hit = this.func_77621_a(world, player, false);
        if (hit != null && hit.field_72313_a == RayTraceResult.Type.BLOCK) {
            EnumActionResult result = this.place(player, world, hit.func_178782_a().func_177972_a(hit.field_178784_b), hit.field_178784_b, hand);
            return new ActionResult(result, (Object)stack);
        }
        return new ActionResult(EnumActionResult.PASS, (Object)stack);
    }

    protected EnumActionResult place(EntityPlayer player, World world, BlockPos pos, EnumFacing side, EnumHand hand) {
        ItemStack stack = player.func_184586_b(hand);
        if (!this.isFeatureEnabled() || stack.func_190926_b() || !player.func_175151_a(pos, side, stack) || !this.field_150939_a.func_176196_c(world, pos)) {
            return EnumActionResult.FAIL;
        }
        IBlockState state = this.getPlacementState(world, pos);
        BlockSnapshot snapshot = BlockSnapshot.getBlockSnapshot((World)world, (BlockPos)pos);
        if (!world.func_180501_a(pos, state, 11)) {
            return EnumActionResult.FAIL;
        }
        if (ForgeEventFactory.onPlayerBlockPlace((EntityPlayer)player, (BlockSnapshot)snapshot, (EnumFacing)side, (EnumHand)hand).isCanceled()) {
            snapshot.restore(true, false);
            return EnumActionResult.FAIL;
        }
        world.func_180501_a(pos, state, 11);
        SoundType sound = state.func_177230_c().getSoundType(state, world, pos, (Entity)player);
        world.func_184133_a(player, pos, sound.func_185841_e(), SoundCategory.BLOCKS, (sound.func_185843_a() + 1.0f) / 2.0f, sound.func_185847_b() * 0.8f);
        if (player instanceof EntityPlayerMP) {
            CriteriaTriggers.field_193137_x.func_193173_a((EntityPlayerMP)player, pos, stack);
        }
        if (!player.field_71075_bZ.field_75098_d) {
            stack.func_190918_g(1);
        }
        return EnumActionResult.SUCCESS;
    }

    public void func_150895_a(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (this.isFeatureEnabled() && this.func_194125_a(tab)) {
            items.add((Object)new ItemStack((Item)this));
        }
    }

    public boolean func_179222_a(World world, BlockPos pos, EnumFacing side, EntityPlayer player, ItemStack stack) {
        IBlockState clicked = world.func_180495_p(pos);
        BlockPos target = clicked.func_177230_c().func_176200_f((IBlockAccess)world, pos) ? pos : pos.func_177972_a(side);
        return this.isFeatureEnabled() && this.field_150939_a.func_176196_c(world, target);
    }
}

