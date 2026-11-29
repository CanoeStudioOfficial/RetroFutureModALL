/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.entity.RenderLiving
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.util.ResourceLocation
 */
package com.canoestudio.retrofuturetrailsandtales.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.ResourceLocation;
import com.canoestudio.retrofuturetrailsandtales.client.model.ModelSniffer;
import com.canoestudio.retrofuturetrailsandtales.common.entity.EntitySniffer;

public final class RenderSniffer
extends RenderLiving<EntitySniffer> {
    private static final ResourceLocation ADULT = new ResourceLocation("retrofuturetrailsandtales", "textures/entity/sniffer/sniffer.png");
    private static final ResourceLocation BABY = new ResourceLocation("retrofuturetrailsandtales", "textures/entity/sniffer/snifflet.png");
    private final ModelSniffer adult;
    private final ModelSniffer baby;

    public RenderSniffer(RenderManager manager) {
        super(manager, (ModelBase)new ModelSniffer("sniffer"), 1.1f);
        this.adult = (ModelSniffer)this.mainModel;
        this.baby = new ModelSniffer("snifflet");
    }

    public void doRender(EntitySniffer entity, double x, double y, double z, float yaw, float partialTicks) {
        this.mainModel = entity.isChild() ? this.baby : this.adult;
        super.doRender(entity, x, y, z, yaw, partialTicks);
    }

    protected ResourceLocation getEntityTexture(EntitySniffer entity) {
        return entity.isChild() ? BABY : ADULT;
    }

    protected void preRenderCallback(EntitySniffer entity, float partialTickTime) {
        this.shadowSize = entity.isChild() ? 0.55f : 1.1f;
    }
}

