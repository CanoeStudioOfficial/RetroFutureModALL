/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.entity.RenderLiving
 *  net.minecraft.client.renderer.entity.RenderLivingBase
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.ResourceLocation;
import xy177.farmersfuturedelight.client.model.ModelBabyDolphin;
import xy177.farmersfuturedelight.client.model.ModelDolphin;
import xy177.farmersfuturedelight.client.render.DolphinCarriedItemLayer;
import xy177.farmersfuturedelight.common.entity.EntityDolphin;

public class RenderDolphin
extends RenderLiving<EntityDolphin> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/dolphin.png");
    private static final ResourceLocation BABY_TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/dolphin_baby.png");
    private final ModelBase adultModel;
    private final ModelBase babyModel = new ModelBabyDolphin();

    public RenderDolphin(RenderManager manager) {
        super(manager, (ModelBase)new ModelDolphin(), 0.7f);
        this.adultModel = this.field_77045_g;
        this.func_177094_a(new DolphinCarriedItemLayer((RenderLivingBase<?>)this));
    }

    public void doRender(EntityDolphin dolphin, double x, double y, double z, float entityYaw, float partialTicks) {
        this.field_77045_g = dolphin.func_70631_g_() ? this.babyModel : this.adultModel;
        this.field_76989_e = dolphin.func_70631_g_() ? 0.455f : 0.7f;
        super.func_76986_a((EntityLiving)dolphin, x, y, z, entityYaw, partialTicks);
    }

    protected ResourceLocation getEntityTexture(EntityDolphin entity) {
        return entity.func_70631_g_() ? BABY_TEXTURE : TEXTURE;
    }
}

