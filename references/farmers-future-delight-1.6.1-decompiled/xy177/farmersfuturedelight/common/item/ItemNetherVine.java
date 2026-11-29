/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.advancements.CriteriaTriggers
 *  net.minecraft.block.Block
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemStack
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.BlockSnapshot
 *  net.minecraftforge.event.ForgeEventFactory
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.util.BlockSnapshot;
import net.minecraftforge.event.ForgeEventFactory;
import xy177.farmersfuturedelight.common.block.BlockNetherVine;
import xy177.farmersfuturedelight.common.worldgen.FFDNetherBlockProvider;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public class ItemNetherVine
extends ItemBlock {
    private final boolean growsUpward;

    public ItemNetherVine(BlockNetherVine block) {
        super((Block)block);
        this.growsUpward = block.growsUpward();
    }

    public EnumActionResult func_180614_a(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        if (this.isHead(world.func_180495_p(pos))) {
            return this.extendVine(player, world, pos, hand, facing);
        }
        return super.func_180614_a(player, world, pos, hand, facing, hitX, hitY, hitZ);
    }

    public static EnumActionResult extendHeldVine(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing facing, boolean growsUpward) {
        ItemStack stack = player.func_184586_b(hand);
        if (!(stack.func_77973_b() instanceof ItemNetherVine) || ((ItemNetherVine)stack.func_77973_b()).growsUpward != growsUpward) {
            return EnumActionResult.PASS;
        }
        return ((ItemNetherVine)stack.func_77973_b()).extendVine(player, world, pos, hand, facing);
    }

    private EnumActionResult extendVine(EntityPlayer player, World world, BlockPos start, EnumHand hand, EnumFacing facing) {
        EnumFacing direction;
        IBlockState head = FFDNetherBlockProvider.get().vine(this.growsUpward, true);
        IBlockState body = FFDNetherBlockProvider.get().vine(this.growsUpward, false);
        if (head == null || body == null) {
            return EnumActionResult.FAIL;
        }
        if (world.func_180495_p(start).func_177230_c() != head.func_177230_c()) {
            return EnumActionResult.PASS;
        }
        EnumFacing enumFacing = direction = this.growsUpward ? EnumFacing.UP : EnumFacing.DOWN;
        if (facing != direction) {
            return EnumActionResult.FAIL;
        }
        BlockPos target = start.func_177972_a(direction);
        if (FFDHeightHooks.isOutsideBuildHeight(world, target) || !world.func_175623_d(target)) {
            return EnumActionResult.FAIL;
        }
        ItemStack stack = player.func_184586_b(hand);
        if (stack.func_190926_b() || !player.func_175151_a(target, direction, stack) || !world.func_190527_a(head.func_177230_c(), target, false, direction, (Entity)player)) {
            return EnumActionResult.FAIL;
        }
        BlockSnapshot targetSnapshot = BlockSnapshot.getBlockSnapshot((World)world, (BlockPos)target);
        BlockSnapshot terminalSnapshot = BlockSnapshot.getBlockSnapshot((World)world, (BlockPos)start);
        if (!world.func_180501_a(target, head, 11)) {
            return EnumActionResult.FAIL;
        }
        if (ForgeEventFactory.onPlayerBlockPlace((EntityPlayer)player, (BlockSnapshot)targetSnapshot, (EnumFacing)facing, (EnumHand)hand).isCanceled()) {
            targetSnapshot.restore(true, false);
            terminalSnapshot.restore(true, false);
            return EnumActionResult.FAIL;
        }
        if (world.func_180495_p(start) != body && !world.func_180501_a(start, body, 11)) {
            targetSnapshot.restore(true, false);
            terminalSnapshot.restore(true, false);
            return EnumActionResult.FAIL;
        }
        IBlockState placed = world.func_180495_p(target);
        if (placed.func_177230_c() == head.func_177230_c()) {
            placed.func_177230_c().func_180633_a(world, target, placed, (EntityLivingBase)player, stack);
        }
        SoundType sound = placed.func_177230_c().getSoundType(placed, world, target, (Entity)player);
        world.func_184133_a(player, target, sound.func_185841_e(), SoundCategory.BLOCKS, (sound.func_185843_a() + 1.0f) / 2.0f, sound.func_185847_b() * 0.8f);
        if (player instanceof EntityPlayerMP) {
            CriteriaTriggers.field_193137_x.func_193173_a((EntityPlayerMP)player, target, stack);
        }
        player.func_71029_a(StatList.func_188057_b((Item)this));
        if (!player.field_71075_bZ.field_75098_d) {
            stack.func_190918_g(1);
        }
        return EnumActionResult.SUCCESS;
    }

    private boolean isHead(IBlockState state) {
        IBlockState head = FFDNetherBlockProvider.get().vine(this.growsUpward, true);
        return head != null && state.func_177230_c() == head.func_177230_c();
    }

    public int getItemBurnTime(ItemStack stack) {
        return 0;
    }
}

