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
import com.canoestudio.retrofuturethewildupdate.client.model.ModelFrog;
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityFrog;

public final class RenderFrog
extends RenderLiving<EntityFrog> {
    private static final ResourceLocation[] TEXTURES = new ResourceLocation[EntityFrog.Variant.values().length];

    public RenderFrog(RenderManager manager) {
        super(manager, (ModelBase)new ModelFrog(), 0.3f);
    }

    protected ResourceLocation getEntityTexture(EntityFrog frog) {
        return TEXTURES[frog.getVariant().ordinal()];
    }

    static {
        for (EntityFrog.Variant variant : EntityFrog.Variant.values()) {
            RenderFrog.TEXTURES[variant.ordinal()] = new ResourceLocation("retrofuturethewildupdate", "textures/entity/frog/frog_" + variant.id + ".png");
        }
    }
}

