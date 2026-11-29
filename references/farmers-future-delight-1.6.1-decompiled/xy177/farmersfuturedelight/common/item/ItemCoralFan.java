/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.advancements.CriteriaTriggers
 *  net.minecraft.block.Block
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.util.BlockSnapshot
 *  net.minecraftforge.event.ForgeEventFactory
 */
package xy177.farmersfuturedelight.common.item;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.BlockSnapshot;
import net.minecraftforge.event.ForgeEventFactory;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.block.BlockCoralPlant;
import xy177.farmersfuturedelight.common.block.BlockCoralWallFan;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public class ItemCoralFan
extends ItemBlock {
    private final BlockCoralPlant floorFan;
    private final BlockCoralWallFan wallFan;

    public ItemCoralFan(BlockCoralPlant floorFan, BlockCoralWallFan wallFan) {
        super((Block)floorFan);
        this.floorFan = floorFan;
        this.wallFan = wallFan;
    }

    public EnumActionResult func_180614_a(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
        BlockPos target;
        ItemStack stack = player.func_184586_b(hand);
        if (!FFDItems.isCoralEnabled() || stack.func_190926_b()) {
            return EnumActionResult.FAIL;
        }
        IBlockState clicked = world.func_180495_p(pos);
        BlockPos blockPos = target = clicked.func_177230_c().func_176200_f((IBlockAccess)world, pos) ? pos : pos.func_177972_a(facing);
        if (!player.func_175151_a(target, facing, stack)) {
            return EnumActionResult.FAIL;
        }
        IBlockState placement = this.getPlacementState(world, target, facing);
        if (placement == null) {
            return EnumActionResult.FAIL;
        }
        BlockSnapshot snapshot = BlockSnapshot.getBlockSnapshot((World)world, (BlockPos)target);
        if (!world.func_180501_a(target, placement, 11)) {
            return EnumActionResult.FAIL;
        }
        if (ForgeEventFactory.onPlayerBlockPlace((EntityPlayer)player, (BlockSnapshot)snapshot, (EnumFacing)facing, (EnumHand)hand).isCanceled()) {
            snapshot.restore(true, false);
            return EnumActionResult.FAIL;
        }
        world.func_180501_a(target, placement, 11);
        SoundType sound = placement.func_177230_c().getSoundType(placement, world, target, (Entity)player);
        world.func_184133_a(player, target, sound.func_185841_e(), SoundCategory.BLOCKS, (sound.func_185843_a() + 1.0f) / 2.0f, sound.func_185847_b() * 0.8f);
        if (player instanceof EntityPlayerMP) {
            CriteriaTriggers.field_193137_x.func_193173_a((EntityPlayerMP)player, target, stack);
        }
        if (!player.field_71075_bZ.field_75098_d) {
            stack.func_190918_g(1);
        }
        return EnumActionResult.SUCCESS;
    }

    private IBlockState getPlacementState(World world, BlockPos pos, EnumFacing facing) {
        boolean waterlogged = WaterloggedBlockApi.isWaterSource((IBlockAccess)world, pos);
        if (facing == EnumFacing.UP && this.floorFan.func_176196_c(world, pos)) {
            return this.floorFan.func_176223_P().func_177226_a((IProperty)BlockCoralPlant.WATERLOGGED, (Comparable)Boolean.valueOf(waterlogged));
        }
        if (facing.func_176740_k().func_176722_c() && this.wallFan.func_176198_a(world, pos, facing)) {
            return this.wallFan.func_176223_P().func_177226_a((IProperty)BlockCoralWallFan.FACING, (Comparable)facing).func_177226_a((IProperty)BlockCoralWallFan.WATERLOGGED, (Comparable)Boolean.valueOf(waterlogged));
        }
        return null;
    }

    public boolean func_179222_a(World world, BlockPos pos, EnumFacing side, EntityPlayer player, ItemStack stack) {
        IBlockState clicked = world.func_180495_p(pos);
        BlockPos target = clicked.func_177230_c().func_176200_f((IBlockAccess)world, pos) ? pos : pos.func_177972_a(side);
        return FFDItems.isCoralEnabled() && this.getPlacementState(world, target, side) != null;
    }
}

