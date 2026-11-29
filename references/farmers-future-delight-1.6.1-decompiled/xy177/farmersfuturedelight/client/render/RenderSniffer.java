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
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.ResourceLocation;
import xy177.farmersfuturedelight.client.model.ModelSniffer;
import xy177.farmersfuturedelight.common.entity.EntitySniffer;

public final class RenderSniffer
extends RenderLiving<EntitySniffer> {
    private static final ResourceLocation ADULT = new ResourceLocation("farmers_future_delight", "textures/entity/sniffer/sniffer.png");
    private static final ResourceLocation BABY = new ResourceLocation("farmers_future_delight", "textures/entity/sniffer/snifflet.png");
    private final ModelSniffer adult;
    private final ModelSniffer baby;

    public RenderSniffer(RenderManager manager) {
        super(manager, (ModelBase)new ModelSniffer("sniffer"), 1.1f);
        this.adult = (ModelSniffer)this.field_77045_g;
        this.baby = new ModelSniffer("snifflet");
    }

    public void doRender(EntitySniffer entity, double x, double y, double z, float yaw, float partialTicks) {
        this.field_77045_g = entity.func_70631_g_() ? this.baby : this.adult;
        super.func_76986_a((EntityLiving)entity, x, y, z, yaw, partialTicks);
    }

    protected ResourceLocation getEntityTexture(EntitySniffer entity) {
        return entity.func_70631_g_() ? BABY : ADULT;
    }

    protected void preRenderCallback(EntitySniffer entity, float partialTickTime) {
        this.field_76989_e = entity.func_70631_g_() ? 0.55f : 1.1f;
    }
}

