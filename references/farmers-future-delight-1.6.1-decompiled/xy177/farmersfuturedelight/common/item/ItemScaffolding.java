/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.text.Style
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraft.util.text.TextFormatting
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.block.BlockScaffolding;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public class ItemScaffolding
extends ItemBlock {
    public ItemScaffolding(Block block) {
        super(block);
    }

    public int getItemBurnTime(ItemStack stack) {
        return 50;
    }

    public EnumActionResult func_180614_a(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing face, float hitX, float hitY, float hitZ) {
        BlockPos destination = this.placementPosition(world, pos, face, player);
        ItemStack stack = player.func_184586_b(hand);
        if (destination == null || stack.func_190926_b() || !player.func_175151_a(destination, face, stack) || !world.func_175723_af().func_177746_a(destination)) {
            return EnumActionResult.FAIL;
        }
        IBlockState state = this.field_150939_a.getStateForPlacement(world, destination, face, hitX, hitY, hitZ, 0, (EntityLivingBase)player, hand);
        if (!this.placeBlockAt(stack, player, world, destination, face, hitX, hitY, hitZ, state)) {
            return EnumActionResult.FAIL;
        }
        SoundType sound = this.field_150939_a.getSoundType(state, world, destination, (Entity)player);
        world.func_184133_a(player, destination, sound.func_185841_e(), SoundCategory.BLOCKS, (sound.func_185843_a() + 1.0f) / 2.0f, sound.func_185847_b() * 0.8f);
        if (!player.field_71075_bZ.field_75098_d) {
            stack.func_190918_g(1);
        }
        return EnumActionResult.SUCCESS;
    }

    public BlockPos placementPosition(World world, BlockPos pos, EnumFacing face, EntityPlayer player) {
        if (world.func_180495_p(pos).func_177230_c() == this.field_150939_a) {
            boolean inside = new AxisAlignedBB(pos).func_72318_a(player.func_174824_e(1.0f));
            EnumFacing direction = player.func_70093_af() ? (inside ? face.func_176734_d() : face) : (face == EnumFacing.UP ? player.func_174811_aO() : EnumFacing.UP);
            BlockPos destination = pos.func_177972_a(direction);
            int horizontalDistance = 0;
            while (horizontalDistance < 7 && !FFDHeightHooks.isOutsideBuildHeight(world, destination)) {
                IBlockState replaced = world.func_180495_p(destination);
                if (replaced.func_177230_c() != this.field_150939_a) {
                    return replaced.func_177230_c().func_176200_f((IBlockAccess)world, destination) ? destination : null;
                }
                destination = destination.func_177972_a(direction);
                if (!direction.func_176740_k().func_176722_c()) continue;
                ++horizontalDistance;
            }
            if (!world.field_72995_K && destination.func_177956_o() >= FFDHeightHooks.maxYExclusive(world)) {
                player.func_146105_b(new TextComponentTranslation("build.tooHigh", new Object[]{FFDHeightHooks.maxYExclusive(world) - 1}).func_150255_a(new Style().func_150238_a(TextFormatting.RED)), true);
            }
            return null;
        }
        BlockPos destination = world.func_180495_p(pos).func_177230_c().func_176200_f((IBlockAccess)world, pos) ? pos : pos.func_177972_a(face);
        return !FFDHeightHooks.isOutsideBuildHeight(world, destination) && world.func_180495_p(destination).func_177230_c().func_176200_f((IBlockAccess)world, destination) && BlockScaffolding.distance((IBlockAccess)world, destination) < 7 ? destination : null;
    }

    public boolean func_179222_a(World world, BlockPos pos, EnumFacing face, EntityPlayer player, ItemStack stack) {
        return this.placementPosition(world, pos, face, player) != null;
    }
}

