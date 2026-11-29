package com.canoestudio.retrofuturethewildupdate.client.render;

import com.canoestudio.retrofuturethewildupdate.client.model.ModelFutureBoat;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityFutureBoat;
import net.minecraft.client.renderer.entity.RenderBoat;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.util.ResourceLocation;

public final class RenderFutureBoat extends RenderBoat {
    private final ModelFutureBoat boat = new ModelFutureBoat(false, false);
    private final ModelFutureBoat chestBoat = new ModelFutureBoat(false, true);
    private final ModelFutureBoat raft = new ModelFutureBoat(true, false);
    private final ModelFutureBoat chestRaft = new ModelFutureBoat(true, true);

    public RenderFutureBoat(RenderManager manager) {
        super(manager);
    }

    @Override
    public void doRender(EntityBoat entity, double x, double y, double z,
                         float yaw, float partialTicks) {
        selectModel((EntityFutureBoat) entity);
        super.doRender(entity, x, y, z, yaw, partialTicks);
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityBoat entity) {
        EntityFutureBoat future = (EntityFutureBoat) entity;
        return future.getWood().texture(future.hasChest());
    }

    private void selectModel(EntityFutureBoat entity) {
        modelBoat = entity.getWood() == EntityFutureBoat.Wood.BAMBOO
                ? entity.hasChest() ? chestRaft : raft
                : entity.hasChest() ? chestBoat : boat;
    }
}
