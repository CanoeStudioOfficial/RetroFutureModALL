package com.canoestudio.retrofuturecore.common.entity;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import com.canoestudio.retrofuturecore.common.registry.RFCSounds;

public class EntityCod extends EntitySchoolingFish {
    public EntityCod(World world) {
        super(world);
        setSize(0.5F, 0.3F);
    }

    @Override
    protected ItemStack getBucketStack() {
        return RFCItems.effectiveStack(RFCItems.COD_BUCKET);
    }

    @Override
    protected net.minecraft.util.ResourceLocation getLootTable() {
        return com.canoestudio.retrofuturecore.common.RFCEntityLootTables.COD;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return RFCSounds.COD_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return RFCSounds.COD_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return RFCSounds.COD_DEATH;
    }

    @Override
    protected SoundEvent getFlopSound() {
        return RFCSounds.COD_FLOP;
    }
}
