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
import xy177.farmersfuturedelight.client.model.ModelHoglin;
import xy177.farmersfuturedelight.common.entity.EntityHoglin;

public final class RenderHoglin<T extends EntityHoglin>
extends RenderLiving<T> {
    private final ModelBase adultModel = new ModelHoglin(false);
    private final ModelBase babyModel = new ModelHoglin(true);

    public RenderHoglin(RenderManager manager) {
        super(manager, (ModelBase)new ModelHoglin(false), 0.7f);
    }

    public void doRender(T hoglin, double posX, double posY, double posZ, float entityYaw, float partialTicks) {
        this.field_77045_g = hoglin.func_70631_g_() ? this.babyModel : this.adultModel;
        this.field_76989_e = hoglin.func_70631_g_() ? 0.35f : 0.7f;
        super.func_76986_a(hoglin, posX, posY, posZ, entityYaw, partialTicks);
    }

    protected ResourceLocation getEntityTexture(T hoglin) {
        return new ResourceLocation("farmers_future_delight", "textures/entity/hoglin/" + (((EntityHoglin)((Object)hoglin)).isZoglin() ? "zoglin" : "hoglin") + (hoglin.func_70631_g_() ? "_baby" : "") + ".png");
    }

    protected void applyRotations(T hoglin, float ageInTicks, float rotationYaw, float partialTicks) {
        if (((EntityHoglin)((Object)hoglin)).isConverting()) {
            rotationYaw += (float)(Math.cos((double)ageInTicks * 3.25) * Math.PI * 0.4);
        }
        super.func_77043_a(hoglin, ageInTicks, rotationYaw, partialTicks);
    }
}

