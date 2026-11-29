/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.entity;

import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.entity.EntityPiglin;

public final class EntityPiglinBrute
extends EntityPiglin {
    public EntityPiglinBrute(World world) {
        super(world);
        this.func_110163_bv();
    }

    @Override
    public boolean isBrute() {
        return true;
    }
}

