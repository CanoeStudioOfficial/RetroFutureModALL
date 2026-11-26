package com.canoestudio.retrofuturecore.common.entity.ai;

import net.minecraft.entity.ai.EntityAIAvoidEntity;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.entity.player.EntityPlayer;
import com.canoestudio.retrofuturecore.common.entity.RFCOcelotTrust;

public class EntityAIOcelotAvoidUntrustedPlayer extends EntityAIAvoidEntity<EntityPlayer> {
    public EntityAIOcelotAvoidUntrustedPlayer(final EntityOcelot ocelot) {
        super(ocelot, EntityPlayer.class, 16.0F, 0.8D, 1.33D);
    }

    @Override
    public boolean shouldExecute() {
        return !RFCOcelotTrust.isTrusting((EntityOcelot) entity) && super.shouldExecute();
    }

    @Override
    public boolean shouldContinueExecuting() {
        return !RFCOcelotTrust.isTrusting((EntityOcelot) entity)
                && super.shouldContinueExecuting();
    }
}
