package com.canoestudio.retrofuturecore.common.entity;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import com.canoestudio.retrofuturecore.common.registry.RFCSounds;
import com.canoestudio.retrofutureupdateaquatic.AquaticEntityLootTables;
import com.canoestudio.retrofutureupdateaquatic.AquaticItems;
import com.canoestudio.retrofutureupdateaquatic.AquaticSounds;
import net.minecraft.util.ResourceLocation;

public class EntityCod extends EntitySchoolingFish {
    public EntityCod(World world) {
        super(world);
        setSize(0.5F, 0.3F);
    }

    @Override
    protected ItemStack getBucketStack() {
        return AquaticItems.effectiveStack(AquaticItems.COD_BUCKET);
    }

    @Override
    protected ResourceLocation getLootTable() {
        return AquaticEntityLootTables.COD;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return AquaticSounds.COD_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return AquaticSounds.COD_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return AquaticSounds.COD_DEATH;
    }

    @Override
    protected SoundEvent getFlopSound() {
        return AquaticSounds.COD_FLOP;
    }
}
