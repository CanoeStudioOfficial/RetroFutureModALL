/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.entity.RenderLiving
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.entity.passive.EntityBat
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.util.ResourceLocation;
import xy177.farmersfuturedelight.client.model.ModelCaveBat;

public final class RenderCaveBat
extends RenderLiving<EntityBat> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/cave_bat.png");

    public RenderCaveBat(RenderManager manager) {
        super(manager, (ModelBase)new ModelCaveBat(), 0.25f);
    }

    protected ResourceLocation getEntityTexture(EntityBat bat) {
        return TEXTURE;
    }
}

