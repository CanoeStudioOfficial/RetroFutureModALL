/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.EntityLiving
 *  net.minecraftforge.fml.common.eventhandler.Event
 */
package xy177.farmersfuturedelight.api.raid;

import java.util.Objects;
import net.minecraft.entity.EntityLiving;
import net.minecraftforge.fml.common.eventhandler.Event;
import xy177.farmersfuturedelight.api.raid.RaidEventContext;

public final class RaidParticipantEvent
extends Event {
    private final EntityLiving entity;
    private final RaidEventContext context;
    private final boolean leader;

    public RaidParticipantEvent(EntityLiving entity, RaidEventContext context, boolean leader) {
        this.entity = Objects.requireNonNull(entity, "entity");
        this.context = Objects.requireNonNull(context, "context");
        this.leader = leader;
    }

    public EntityLiving getEntity() {
        return this.entity;
    }

    public RaidEventContext getContext() {
        return this.context;
    }

    public boolean isLeader() {
        return this.leader;
    }
}

