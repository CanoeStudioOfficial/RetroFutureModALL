/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.EntityCreature
 *  net.minecraft.entity.ai.EntityAIAvoidEntity
 *  net.minecraft.entity.passive.EntityOcelot
 *  net.minecraft.entity.player.EntityPlayer
 */
package xy177.farmersfuturedelight.common.entity.ai;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.entity.player.EntityPlayer;
import xy177.farmersfuturedelight.common.entity.FFDOcelotTrust;

public class EntityAIOcelotAvoidUntrustedPlayer
extends EntityAIAvoidEntity<EntityPlayer> {
    public EntityAIOcelotAvoidUntrustedPlayer(EntityOcelot ocelot) {
        super((EntityCreature)ocelot, EntityPlayer.class, 16.0f, 0.8, 1.33);
    }

    public boolean func_75250_a() {
        return !FFDOcelotTrust.isTrusting((EntityOcelot)this.field_75380_a) && super.func_75250_a();
    }

    public boolean func_75253_b() {
        return !FFDOcelotTrust.isTrusting((EntityOcelot)this.field_75380_a) && super.func_75253_b();
    }
}

