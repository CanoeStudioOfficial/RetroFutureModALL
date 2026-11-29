package com.canoestudio.retrofuturetrailsandtales.item;

import com.canoestudio.retrofuturetrailsandtales.Tags;
import com.canoestudio.retrofuturetrailsandtales.TrailsSounds;
import com.canoestudio.retrofuturetrailsandtales.block.TrailsSuspiciousBlock;
import com.canoestudio.retrofuturetrailsandtales.tile.TrailsBrushableTileEntity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public final class TrailsBrushItem extends Item {
    private static final int USE_DURATION = 200;

    public TrailsBrushItem() {
        setMaxStackSize(1);
        setMaxDamage(64);
        addPropertyOverride(new ResourceLocation("use_cycle"),
                (stack, world, entity) -> entity != null
                        && entity.isHandActive()
                        && entity.getActiveItemStack() == stack
                        ? (USE_DURATION - entity.getItemInUseCount()) % 10 / 10.0F
                        : 0.0F);
    }

    @Override
    public int getMaxItemUseDuration(ItemStack stack) {
        return USE_DURATION;
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World world,
                                                    EntityPlayer player,
                                                    EnumHand hand) {
        ItemStack stack = player.getHeldItem(hand);
        RayTraceResult hit = target(player);
        if (hit == null || !(world.getBlockState(hit.getBlockPos()).getBlock()
                instanceof TrailsSuspiciousBlock)) {
            return new ActionResult<>(EnumActionResult.PASS, stack);
        }
        player.setActiveHand(hand);
        return new ActionResult<>(EnumActionResult.SUCCESS, stack);
    }

    @Override
    public void onUsingTick(ItemStack stack, EntityLivingBase user,
                            int count) {
        if (!(user instanceof EntityPlayer) || count < 0) {
            user.stopActiveHand();
            return;
        }
        EntityPlayer player = (EntityPlayer) user;
        RayTraceResult hit = target(player);
        if (hit == null) {
            player.stopActiveHand();
            return;
        }
        int elapsed = USE_DURATION - count + 1;
        if (elapsed % 10 != 5) {
            return;
        }
        World world = player.world;
        BlockPos pos = hit.getBlockPos();
        if (!(world.getBlockState(pos).getBlock()
                instanceof TrailsSuspiciousBlock)) {
            player.stopActiveHand();
            return;
        }
        TrailsSuspiciousBlock block =
                (TrailsSuspiciousBlock) world.getBlockState(pos).getBlock();
        world.playSound(player, pos, block.getBrushSound(),
                SoundCategory.BLOCKS, 1.0F, 1.0F);
        if (world.isRemote) {
            dust(player, hit);
            return;
        }
        TileEntity tile = world.getTileEntity(pos);
        if (tile instanceof TrailsBrushableTileEntity
                && ((TrailsBrushableTileEntity) tile).brush(player,
                        hit.sideHit)) {
            stack.damageItem(1, player);
        }
    }

    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack,
                                               ItemStack newStack,
                                               boolean slotChanged) {
        return slotChanged || oldStack.getItem() != newStack.getItem();
    }

    private static RayTraceResult target(EntityPlayer player) {
        Vec3d eye = player.getPositionEyes(1.0F);
        Vec3d look = player.getLook(1.0F);
        double reach = player.getAttributeMap()
                .getAttributeInstance(EntityPlayer.REACH_DISTANCE).getAttributeValue();
        Vec3d end = eye.add(look.scale(reach));
        RayTraceResult hit = player.world.rayTraceBlocks(eye, end, false,
                true, false);
        return hit != null && hit.typeOfHit == RayTraceResult.Type.BLOCK
                ? hit : null;
    }

    private static void dust(EntityPlayer player, RayTraceResult hit) {
        Vec3d location = hit.hitVec;
        World world = player.world;
        int count = 7 + world.rand.nextInt(5);
        for (int particle = 0; particle < count; ++particle) {
            world.spawnParticle(EnumParticleTypes.BLOCK_CRACK,
                    location.x, location.y, location.z,
                    world.rand.nextGaussian() * 0.12D,
                    world.rand.nextGaussian() * 0.12D,
                    world.rand.nextGaussian() * 0.12D,
                    net.minecraft.block.Block.getStateId(
                            world.getBlockState(hit.getBlockPos())));
        }
        if (player.ticksExisted % 20 == 0) {
            world.playSound(player, player.getPosition(),
                    TrailsSounds.BRUSH_GENERIC, SoundCategory.PLAYERS,
                    0.25F, 1.0F);
        }
    }
}
