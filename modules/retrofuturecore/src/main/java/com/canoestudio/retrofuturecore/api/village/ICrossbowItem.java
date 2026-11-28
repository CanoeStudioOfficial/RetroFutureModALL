package com.canoestudio.retrofuturecore.api.village;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public interface ICrossbowItem {
    boolean rfcIsCharged(ItemStack stack);

    int rfcChargeDuration(ItemStack stack);

    void rfcLoadProjectileForMob(ItemStack crossbow, ItemStack projectile);

    void rfcFireLoadedProjectiles(World world, EntityLivingBase shooter,
            ItemStack crossbow, float power);
}
