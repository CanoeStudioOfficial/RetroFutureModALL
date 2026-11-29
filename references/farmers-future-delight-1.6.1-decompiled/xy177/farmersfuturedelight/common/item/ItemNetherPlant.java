/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemStack
 *  net.minecraft.stats.StatList
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.tileentity.TileEntityFlowerPot
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityFlowerPot;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;

public class ItemNetherPlant
extends ItemBlock {
    private final Block pottedBlock;

    public ItemNetherPlant(Block block, Block pottedBlock) {
        super(block);
        this.pottedBlock = pottedBlock;
    }

    public int getItemBurnTime(ItemStack stack) {
        return this.field_150939_a == FFDBlocks.AZALEA || this.field_150939_a == FFDBlocks.FLOWERING_AZALEA ? 100 : super.getItemBurnTime(stack);
    }

    public EnumActionResult func_180614_a(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        TileEntity tileEntity;
        if (world.func_180495_p(pos).func_177230_c() == Blocks.field_150457_bL && (tileEntity = world.func_175625_s(pos)) instanceof TileEntityFlowerPot && ((TileEntityFlowerPot)tileEntity).func_184403_b().func_190926_b()) {
            world.func_180501_a(pos, this.pottedBlock.func_176223_P(), 3);
            player.func_71029_a(StatList.field_188088_V);
            if (!player.field_71075_bZ.field_75098_d) {
                player.func_184586_b(hand).func_190918_g(1);
            }
            return EnumActionResult.SUCCESS;
        }
        return super.func_180614_a(player, world, pos, hand, facing, hitX, hitY, hitZ);
    }
}

