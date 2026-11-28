package com.canoestudio.retrofuturecore.api.village;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public final class CrossbowSupport {
    private CrossbowSupport() {
    }

    public static boolean isCrossbow(Item item) {
        return item instanceof ICrossbowItem;
    }

    public static boolean isCharged(ItemStack stack) {
        return !stack.isEmpty() && stack.getItem() instanceof ICrossbowItem
                && ((ICrossbowItem) stack.getItem()).rfcIsCharged(stack);
    }

    public static int chargeDuration(ItemStack stack) {
        return stack.isEmpty() || !(stack.getItem() instanceof ICrossbowItem)
                ? 25 : ((ICrossbowItem) stack.getItem()).rfcChargeDuration(stack);
    }

    public static void loadProjectileForMob(ItemStack crossbow, ItemStack projectile) {
        if (!crossbow.isEmpty() && crossbow.getItem() instanceof ICrossbowItem) {
            ((ICrossbowItem) crossbow.getItem()).rfcLoadProjectileForMob(
                    crossbow, projectile);
        }
    }

    public static void fireLoadedProjectiles(World world, EntityLivingBase shooter,
            ItemStack crossbow, float power) {
        if (!crossbow.isEmpty() && crossbow.getItem() instanceof ICrossbowItem) {
            ((ICrossbowItem) crossbow.getItem()).rfcFireLoadedProjectiles(
                    world, shooter, crossbow, power);
        }
    }
}
