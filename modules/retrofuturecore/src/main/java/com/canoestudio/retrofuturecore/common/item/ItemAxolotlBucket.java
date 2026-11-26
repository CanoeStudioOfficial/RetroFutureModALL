package com.canoestudio.retrofuturecore.common.item;

import javax.annotation.Nullable;

import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.EntityEntry;

import com.canoestudio.retrofuturecore.common.RFCCompat;
import com.canoestudio.retrofuturecore.common.entity.EntityAxolotl;
import com.canoestudio.retrofuturecore.common.registry.RFCEntities;
import com.canoestudio.retrofuturecore.common.registry.RFCSounds;

public class ItemAxolotlBucket extends ItemBucket {
    public ItemAxolotlBucket() {
        super(Blocks.FLOWING_WATER);
        setMaxStackSize(1);
        setContainerItem(Items.BUCKET);
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player,
                                                     EnumHand hand) {
        ItemStack original = player.getHeldItem(hand).copy();
        RayTraceResult hit = rayTrace(world, player, false);
        RFCAquaticBucketPlacement.PlacementResult placement =
                RFCAquaticBucketPlacement.empty(this, world, player, hand, hit,
                        RFCSounds.BUCKET_EMPTY_AXOLOTL, SoundCategory.BLOCKS);
        if (placement.action.getType() == EnumActionResult.SUCCESS
                && placement.spawnPos != null && !world.isRemote) {
            spawnAxolotl(world, placement.spawnPos, original);
        }
        return placement.action;
    }

    public static boolean spawnAxolotl(World world, BlockPos pos, ItemStack bucket) {
        Entity axolotl;
        if (RFCEntities.isLocalAxolotlEnabled()) {
            axolotl = new EntityAxolotl(world);
        } else {
            EntityEntry external = RFCCompat.getExternalEntityEntry(
                    RFCCompat.Feature.AXOLOTL, "axolotl");
            axolotl = external == null ? null : external.newInstance(world);
        }
        if (axolotl == null) {
            return false;
        }
        axolotl.setLocationAndAngles(pos.getX() + 0.5D, pos.getY() + 0.1D,
                pos.getZ() + 0.5D, world.rand.nextFloat() * 360.0F, 0.0F);
        if (axolotl instanceof EntityLiving) {
            ((EntityLiving) axolotl).onInitialSpawn(
                    world.getDifficultyForLocation(pos), null);
        }
        if (axolotl instanceof EntityAxolotl) {
            ((EntityAxolotl) axolotl).readFromBucket(bucket);
        }
        if (axolotl instanceof EntityLiving) {
            ((EntityLiving) axolotl).enablePersistence();
        }
        return world.spawnEntity(axolotl);
    }

    @Override
    public boolean tryPlaceContainedLiquid(@Nullable EntityPlayer player, World world,
                                            BlockPos pos) {
        IBlockState state = world.getBlockState(pos);
        Material material = state.getMaterial();
        boolean nonSolid = !material.isSolid();
        boolean replaceable = state.getBlock().isReplaceable(world, pos);
        if (!world.isAirBlock(pos) && !nonSolid && !replaceable) {
            return false;
        }
        if (world.provider.doesWaterVaporize()) {
            world.playSound(player, pos, net.minecraft.init.SoundEvents.BLOCK_FIRE_EXTINGUISH,
                    SoundCategory.BLOCKS, 0.5F,
                    2.6F + (world.rand.nextFloat() - world.rand.nextFloat()) * 0.8F);
            for (int i = 0; i < 8; i++) {
                world.spawnParticle(EnumParticleTypes.SMOKE_LARGE,
                        pos.getX() + Math.random(), pos.getY() + Math.random(),
                        pos.getZ() + Math.random(), 0.0D, 0.0D, 0.0D);
            }
            return true;
        }
        if (!world.isRemote && (nonSolid || replaceable) && !material.isLiquid()) {
            world.destroyBlock(pos, true);
        }
        world.playSound(player, pos, RFCSounds.BUCKET_EMPTY_AXOLOTL,
                SoundCategory.BLOCKS, 1.0F, 1.0F);
        world.setBlockState(pos, Blocks.FLOWING_WATER.getDefaultState(), 11);
        return true;
    }
}
