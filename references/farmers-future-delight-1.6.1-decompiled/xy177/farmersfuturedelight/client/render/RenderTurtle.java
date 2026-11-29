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
import xy177.farmersfuturedelight.client.model.ModelTurtle;
import xy177.farmersfuturedelight.client.model.ModelTurtleBaby;
import xy177.farmersfuturedelight.common.entity.EntityTurtle;

@SideOnly(value=Side.CLIENT)
public class RenderTurtle
extends RenderLiving<EntityTurtle> {
    private final ModelTurtle adultModel;
    private final ModelTurtleBaby babyModel;
    private static final ResourceLocation ADULT_TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/turtle/turtle.png");
    private static final ResourceLocation BABY_TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/turtle/turtle_baby.png");

    public RenderTurtle(RenderManager manager) {
        super(manager, (ModelBase)new ModelTurtle(), 0.7f);
        this.adultModel = (ModelTurtle)this.field_77045_g;
        this.babyModel = new ModelTurtleBaby();
    }

    public void doRender(EntityTurtle turtle, double x, double y, double z, float entityYaw, float partialTicks) {
        this.field_77045_g = turtle.func_70631_g_() ? this.babyModel : this.adultModel;
        super.func_76986_a((EntityLiving)turtle, x, y, z, entityYaw, partialTicks);
    }

    protected ResourceLocation getEntityTexture(EntityTurtle turtle) {
        return turtle.func_70631_g_() ? BABY_TEXTURE : ADULT_TEXTURE;
    }

    protected void preRenderCallback(EntityTurtle turtle, float partialTickTime) {
        this.field_76989_e = turtle.func_70631_g_() ? 0.1743f : 0.7f;
    }
}

