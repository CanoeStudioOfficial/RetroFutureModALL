/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.entity.RenderBoat
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.entity.item.EntityBoat
 *  net.minecraft.util.ResourceLocation
 */
package com.canoestudio.retrofuturetrailsandtales.client.render;

import net.minecraft.client.renderer.entity.RenderBoat;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.util.ResourceLocation;
import com.canoestudio.retrofuturetrailsandtales.client.model.ModelTrailsFutureBoat;
import com.canoestudio.retrofuturetrailsandtales.common.entity.TrailsFutureBoat;

public final class RenderTrailsFutureBoat
extends RenderBoat {
    private final ModelTrailsFutureBoat boat = new ModelTrailsFutureBoat(false, false);
    private final ModelTrailsFutureBoat chestBoat = new ModelTrailsFutureBoat(false, true);
    private final ModelTrailsFutureBoat raft = new ModelTrailsFutureBoat(true, false);
    private final ModelTrailsFutureBoat chestRaft = new ModelTrailsFutureBoat(true, true);

    public RenderTrailsFutureBoat(RenderManager manager) {
        super(manager);
    }

    public void doRender(EntityBoat entity, double x, double y, double z, float yaw, float partialTicks) {
        this.selectModel((TrailsFutureBoat)entity);
        super.doRender(entity, x, y, z, yaw, partialTicks);
    }

    public void renderMultipass(EntityBoat entity, double x, double y, double z, float yaw, float partialTicks) {
        this.selectModel((TrailsFutureBoat)entity);
        super.renderMultipass(entity, x, y, z, yaw, partialTicks);
    }

    protected ResourceLocation getEntityTexture(EntityBoat entity) {
        TrailsFutureBoat futureBoat = (TrailsFutureBoat)entity;
        return futureBoat.getWood().texture(futureBoat.hasChest());
    }

    private void selectModel(TrailsFutureBoat entity) {
        this.modelBoat = entity.getWood() == TrailsFutureBoat.Wood.BAMBOO ? (entity.hasChest() ? this.chestRaft : this.raft) : (entity.hasChest() ? this.chestBoat : this.boat);
    }
}

