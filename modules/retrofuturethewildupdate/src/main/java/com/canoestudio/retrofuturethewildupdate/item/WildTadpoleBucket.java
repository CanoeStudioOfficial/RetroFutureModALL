package com.canoestudio.retrofuturethewildupdate.item;

import com.canoestudio.retrofuturethewildupdate.WildSounds;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityTadpole;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;

public final class WildTadpoleBucket extends ItemBucket {
    public WildTadpoleBucket() {
        super(Blocks.FLOWING_WATER);
        setMaxStackSize(1);
        setContainerItem(Items.BUCKET);
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player,
                                                     EnumHand hand) {
        ItemStack original = player.getHeldItem(hand).copy();
        RayTraceResult hit = rayTrace(world, player, false);
        WildAquaticBucketPlacement.PlacementResult placement =
                WildAquaticBucketPlacement.empty(this, world, player, hand, hit,
                        WildSounds.BUCKET_EMPTY_TADPOLE,
                        SoundCategory.NEUTRAL);
        if (placement.action.getType()
                == net.minecraft.util.EnumActionResult.SUCCESS
                && placement.spawnPos != null && !world.isRemote) {
            spawnTadpole(world, placement.spawnPos, original);
        }
        return placement.action;
    }

    private static void spawnTadpole(World world, BlockPos pos, ItemStack bucket) {
        EntityTadpole tadpole = new EntityTadpole(world);
        tadpole.setLocationAndAngles(pos.getX() + 0.5D, pos.getY() + 0.1D,
                pos.getZ() + 0.5D, world.rand.nextFloat() * 360.0F, 0.0F);
        tadpole.onInitialSpawn(world.getDifficultyForLocation(pos), null);
        tadpole.readFromBucket(bucket);
        tadpole.enablePersistence();
        world.spawnEntity(tadpole);
    }
}
