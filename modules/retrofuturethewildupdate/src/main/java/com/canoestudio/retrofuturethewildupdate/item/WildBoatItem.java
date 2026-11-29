package com.canoestudio.retrofuturethewildupdate.item;

import java.util.List;

import com.canoestudio.retrofuturethewildupdate.common.entity.EntityChestBoat;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityFutureBoat;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public final class WildBoatItem extends Item {
    private final EntityFutureBoat.Wood wood;
    private final boolean chest;

    public WildBoatItem(EntityFutureBoat.Wood wood, boolean chest) {
        this.wood = wood;
        this.chest = chest;
        setMaxStackSize(1);
    }

    @Override
    public ActionResult<ItemStack> onItemRightClick(World world,
                                                    EntityPlayer player,
                                                    EnumHand hand) {
        ItemStack stack = player.getHeldItem(hand);
        RayTraceResult hit = rayTrace(world, player, true);
        if (hit == null || hit.typeOfHit != RayTraceResult.Type.BLOCK) {
            return new ActionResult<>(EnumActionResult.PASS, stack);
        }
        Vec3d look = player.getLook(1.0F).scale(5.0D);
        List<Entity> entities = world.getEntitiesInAABBexcluding(player,
                player.getEntityBoundingBox().expand(look.x, look.y, look.z)
                        .grow(1.0D),
                entity -> EntitySelectors.NOT_SPECTATING.apply(entity)
                        && entity.canBeCollidedWith());
        for (Entity entity : entities) {
            if (entity.getEntityBoundingBox().grow(entity.getCollisionBorderSize())
                    .contains(player.getPositionEyes(1.0F))) {
                return new ActionResult<>(EnumActionResult.PASS, stack);
            }
        }
        EntityFutureBoat boat = createBoat(world, stack,
                hit.hitVec.x, hit.hitVec.y, hit.hitVec.z,
                player.rotationYaw);
        if (!world.getCollisionBoxes(boat,
                boat.getEntityBoundingBox().grow(-0.1D)).isEmpty()
                || !world.isRemote && !world.spawnEntity(boat)) {
            return new ActionResult<>(EnumActionResult.FAIL, stack);
        }
        if (!world.isRemote && !player.capabilities.isCreativeMode) {
            stack.shrink(1);
        }
        player.addStat(StatList.getObjectUseStats(this));
        return new ActionResult<>(EnumActionResult.SUCCESS, stack);
    }

    public EntityFutureBoat createBoat(World world, ItemStack stack,
                                       double x, double y, double z,
                                       float yaw) {
        EntityFutureBoat boat = chest
                ? new EntityChestBoat(world) : new EntityFutureBoat(world);
        boat.setWood(wood);
        boat.setLocationAndAngles(x, y, z, yaw, 0.0F);
        if (stack.hasDisplayName()) {
            boat.setCustomNameTag(stack.getDisplayName());
        }
        return boat;
    }
}
