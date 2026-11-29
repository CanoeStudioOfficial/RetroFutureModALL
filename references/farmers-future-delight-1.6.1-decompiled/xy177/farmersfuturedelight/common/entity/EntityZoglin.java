/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.entity;

import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.entity.EntityHoglin;

public final class EntityZoglin
extends EntityHoglin {
    public EntityZoglin(World world) {
        super(world);
        this.field_70178_ae = true;
    }

    @Override
    public boolean isZoglin() {
        return true;
    }
}

