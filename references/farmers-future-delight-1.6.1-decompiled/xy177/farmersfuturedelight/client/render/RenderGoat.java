/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.entity.RenderLiving
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.client.model.ModelGoat;
import xy177.farmersfuturedelight.client.model.ModelGoatBaby;
import xy177.farmersfuturedelight.common.entity.EntityGoat;

@SideOnly(value=Side.CLIENT)
public class RenderGoat
extends RenderLiving<EntityGoat> {
    private static final ResourceLocation ADULT_TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/goat/goat.png");
    private static final ResourceLocation BABY_TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/goat/goat_baby.png");
    private final ModelBase adultModel;
    private final ModelBase babyModel;

    public RenderGoat(RenderManager manager) {
        super(manager, (ModelBase)new ModelGoat(), 0.7f);
        this.adultModel = this.field_77045_g;
        this.babyModel = new ModelGoatBaby();
    }

    public void doRender(EntityGoat goat, double x, double y, double z, float entityYaw, float partialTicks) {
        this.field_77045_g = goat.func_70631_g_() ? this.babyModel : this.adultModel;
        this.field_76989_e = goat.func_70631_g_() ? 0.385f : 0.7f;
        super.func_76986_a((EntityLiving)goat, x, y, z, entityYaw, partialTicks);
    }

    protected ResourceLocation getEntityTexture(EntityGoat goat) {
        return goat.func_70631_g_() ? BABY_TEXTURE : ADULT_TEXTURE;
    }
}

