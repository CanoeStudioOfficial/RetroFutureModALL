/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.entity.RenderBoat
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.entity.item.EntityBoat
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.renderer.entity.RenderBoat;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.util.ResourceLocation;
import xy177.farmersfuturedelight.client.model.ModelFutureBoat;
import xy177.farmersfuturedelight.common.entity.EntityFutureBoat;

public final class RenderFutureBoat
extends RenderBoat {
    private final ModelFutureBoat boat = new ModelFutureBoat(false, false);
    private final ModelFutureBoat chestBoat = new ModelFutureBoat(false, true);
    private final ModelFutureBoat raft = new ModelFutureBoat(true, false);
    private final ModelFutureBoat chestRaft = new ModelFutureBoat(true, true);

    public RenderFutureBoat(RenderManager manager) {
        super(manager);
    }

    public void func_76986_a(EntityBoat entity, double x, double y, double z, float yaw, float partialTicks) {
        this.selectModel((EntityFutureBoat)entity);
        super.func_76986_a(entity, x, y, z, yaw, partialTicks);
    }

    public void func_188300_b(EntityBoat entity, double x, double y, double z, float yaw, float partialTicks) {
        this.selectModel((EntityFutureBoat)entity);
        super.func_188300_b(entity, x, y, z, yaw, partialTicks);
    }

    protected ResourceLocation func_110775_a(EntityBoat entity) {
        EntityFutureBoat futureBoat = (EntityFutureBoat)entity;
        return futureBoat.getWood().texture(futureBoat.hasChest());
    }

    private void selectModel(EntityFutureBoat entity) {
        this.field_76998_a = entity.getWood() == EntityFutureBoat.Wood.BAMBOO ? (entity.hasChest() ? this.chestRaft : this.raft) : (entity.hasChest() ? this.chestBoat : this.boat);
    }
}

