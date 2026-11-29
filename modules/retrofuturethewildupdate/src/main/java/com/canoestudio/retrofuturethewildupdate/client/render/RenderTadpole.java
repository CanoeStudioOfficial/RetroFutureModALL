/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.entity.RenderLiving
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.util.ResourceLocation
 */
package com.canoestudio.retrofuturethewildupdate.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import com.canoestudio.retrofuturethewildupdate.client.model.ModelTadpole;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityTadpole;

public final class RenderTadpole
extends RenderLiving<EntityTadpole> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("retrofuturethewildupdate", "textures/entity/tadpole/tadpole.png");

    public RenderTadpole(RenderManager manager) {
        super(manager, (ModelBase)new ModelTadpole(), 0.14f);
    }

    protected ResourceLocation getEntityTexture(EntityTadpole tadpole) {
        return TEXTURE;
    }
}

