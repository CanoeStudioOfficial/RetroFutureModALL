/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.ActionResult
 *  net.minecraft.util.EntitySelectors
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.RayTraceResult$Type
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 */
package com.canoestudio.retrofuturetrailsandtales.item;

import java.util.ArrayList;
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

import com.canoestudio.retrofuturetrailsandtales.common.entity.TrailsChestBoat;
import com.canoestudio.retrofuturetrailsandtales.common.entity.TrailsFutureBoat;

public final class ItemTrailsFutureBoat
extends Item {
    private final TrailsFutureBoat.Wood wood;
    private final boolean chest;

    private ItemTrailsFutureBoat(TrailsFutureBoat.Wood wood, boolean chest) {
        this.wood = wood;
        this.chest = chest;
        String path = wood.path(chest);
        this.setRegistryName("retrofuturetrailsandtales", path);
        this.setTranslationKey("retrofuturetrailsandtales." + path);
        
        this.setMaxStackSize(1);
    }

    public static ItemTrailsFutureBoat[] createItems() {
        ArrayList<ItemTrailsFutureBoat> items = new ArrayList<ItemTrailsFutureBoat>();
        for (TrailsFutureBoat.Wood wood : TrailsFutureBoat.Wood.values()) {
            if (wood != TrailsFutureBoat.Wood.CHERRY
                    && wood != TrailsFutureBoat.Wood.BAMBOO) {
                continue;
            }
            items.add(new ItemTrailsFutureBoat(wood, false));
            items.add(new ItemTrailsFutureBoat(wood, true));
        }
        return items.toArray(new ItemTrailsFutureBoat[0]);
    }

    public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand) {
        ItemStack stack = player.getHeldItem(hand);
        RayTraceResult hit = this.rayTrace(world, player, true);
        if (hit == null || hit.typeOfHit != RayTraceResult.Type.BLOCK) {
            return new ActionResult(EnumActionResult.PASS, (Object)stack);
        }
        Vec3d look = player.getLookVec().scale(5.0);
        Vec3d eyes = player.getPositionEyes(1.0f);
        for (Entity entity : world.getEntitiesInAABBexcluding((Entity)player, player.getEntityBoundingBox().expand(look.x, look.y, look.z).grow(1.0), other -> EntitySelectors.NOT_SPECTATING.apply(other) && other.canBeCollidedWith())) {
            if (!entity.getEntityBoundingBox().grow((double)entity.getCollisionBorderSize()).contains(eyes)) continue;
            return new ActionResult(EnumActionResult.PASS, (Object)stack);
        }
        TrailsFutureBoat boat = this.createBoat(world, stack, hit.hitVec.x, hit.hitVec.y, hit.hitVec.z, player.rotationYaw);
        if (!world.getCollisionBoxes((Entity)boat, boat.getEntityBoundingBox().grow(-0.1)).isEmpty() || !world.isRemote && !world.spawnEntity((Entity)boat)) {
            return new ActionResult(EnumActionResult.FAIL, (Object)stack);
        }
        if (!world.isRemote && !player.capabilities.isCreativeMode) {
            stack.shrink(1);
        }
        player.addStat(StatList.getObjectUseStats((Item)this));
        return new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }

    public TrailsFutureBoat createBoat(World world, ItemStack stack, double x, double y, double z, float yaw) {
        TrailsFutureBoat boat = this.chest ? new TrailsChestBoat(world) : new TrailsFutureBoat(world);
        boat.setWood(this.wood);
        boat.setLocationAndAngles(x, y, z, yaw, 0.0f);
        if (stack.hasDisplayName()) {
            boat.setCustomNameTag(stack.getDisplayName());
        }
        return boat;
    }
}

