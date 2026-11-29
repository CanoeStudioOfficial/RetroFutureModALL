/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.entity.RenderLiving
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.client.render.ModelRavager;
import xy177.farmersfuturedelight.common.entity.EntityRavager;

@SideOnly(value=Side.CLIENT)
public class RenderRavager
extends RenderLiving<EntityRavager> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/illager/ravager.png");

    public RenderRavager(RenderManager manager) {
        super(manager, (ModelBase)new ModelRavager(), 1.1f);
    }

    protected ResourceLocation getEntityTexture(EntityRavager entity) {
        return TEXTURE;
    }
}

