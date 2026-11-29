/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.entity.RenderLiving
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import xy177.farmersfuturedelight.client.model.ModelTadpole;
import xy177.farmersfuturedelight.common.entity.EntityTadpole;

public final class RenderTadpole
extends RenderLiving<EntityTadpole> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/tadpole/tadpole.png");

    public RenderTadpole(RenderManager manager) {
        super(manager, (ModelBase)new ModelTadpole(), 0.14f);
    }

    protected ResourceLocation getEntityTexture(EntityTadpole tadpole) {
        return TEXTURE;
    }
}

