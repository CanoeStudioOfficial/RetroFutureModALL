/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.block.BlockSeaPickle;
import xy177.farmersfuturedelight.common.item.ItemUnderwaterPlant;
import xy177.farmersfuturedelight.common.item.StackableBlockItemPlacement;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public class ItemSeaPickle
extends ItemUnderwaterPlant {
    private final BlockSeaPickle seaPickle;

    public ItemSeaPickle(BlockSeaPickle block) {
        super((Block)block);
        this.seaPickle = block;
    }

    @Override
    protected boolean isFeatureEnabled() {
        return FFDItems.isSeaPickleEnabled();
    }

    @Override
    protected IBlockState getPlacementState(World world, BlockPos pos) {
        return this.seaPickle.getPlacementState(world, pos);
    }

    @Override
    public EnumActionResult func_180614_a(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        EnumActionResult stacked;
        if (this.isFeatureEnabled() && !player.func_70093_af() && (stacked = StackableBlockItemPlacement.tryStack(player, world, pos, facing, hand, (Block)this.seaPickle, BlockSeaPickle.PICKLES, 4, 10)) != EnumActionResult.PASS) {
            return stacked;
        }
        return super.func_180614_a(player, world, pos, hand, facing, hitX, hitY, hitZ);
    }

    @Override
    public boolean func_179222_a(World world, BlockPos pos, EnumFacing side, EntityPlayer player, ItemStack stack) {
        if (this.isFeatureEnabled()) {
            IBlockState state = world.func_180495_p(pos);
            if (state.func_177230_c() == this.seaPickle && (Integer)state.func_177229_b((IProperty)BlockSeaPickle.PICKLES) < 4) {
                return true;
            }
            BlockPos target = state.func_177230_c().func_176200_f((IBlockAccess)world, pos) ? pos : pos.func_177972_a(side);
            IBlockState targetState = world.func_180495_p(target);
            if (targetState.func_177230_c() == this.seaPickle && (Integer)targetState.func_177229_b((IProperty)BlockSeaPickle.PICKLES) < 4) {
                return true;
            }
        }
        return super.func_179222_a(world, pos, side, player, stack);
    }
}

