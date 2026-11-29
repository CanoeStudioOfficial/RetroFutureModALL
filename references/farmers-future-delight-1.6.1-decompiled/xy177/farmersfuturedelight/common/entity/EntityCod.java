/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.DamageSource
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.entity;

import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDEntityLootTables;
import xy177.farmersfuturedelight.common.entity.EntitySchoolingFish;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class EntityCod
extends EntitySchoolingFish {
    public EntityCod(World world) {
        super(world);
        this.func_70105_a(0.5f, 0.3f);
    }

    @Override
    protected ItemStack getBucketStack() {
        return FFDItems.effectiveStack(FFDItems.COD_BUCKET);
    }

    protected ResourceLocation func_184647_J() {
        return FFDEntityLootTables.COD;
    }

    protected SoundEvent func_184639_G() {
        return FFDSounds.COD_AMBIENT;
    }

    protected SoundEvent func_184601_bQ(DamageSource source) {
        return FFDSounds.COD_HURT;
    }

    protected SoundEvent func_184615_bR() {
        return FFDSounds.COD_DEATH;
    }

    @Override
    protected SoundEvent getFlopSound() {
        return FFDSounds.COD_FLOP;
    }
}

