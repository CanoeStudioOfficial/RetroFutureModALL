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
import xy177.farmersfuturedelight.client.model.ModelBee;
import xy177.farmersfuturedelight.client.model.ModelBeeBaby;
import xy177.farmersfuturedelight.common.entity.EntityBee;

@SideOnly(value=Side.CLIENT)
public class RenderBee
extends RenderLiving<EntityBee> {
    private static final ResourceLocation BEE = RenderBee.texture("bee.png");
    private static final ResourceLocation BEE_NECTAR = RenderBee.texture("bee_nectar.png");
    private static final ResourceLocation BEE_ANGRY = RenderBee.texture("bee_angry.png");
    private static final ResourceLocation BEE_ANGRY_NECTAR = RenderBee.texture("bee_angry_nectar.png");
    private static final ResourceLocation BEE_BABY = RenderBee.texture("bee_baby.png");
    private static final ResourceLocation BEE_BABY_NECTAR = RenderBee.texture("bee_nectar_baby.png");
    private static final ResourceLocation BEE_BABY_ANGRY = RenderBee.texture("bee_angry_baby.png");
    private static final ResourceLocation BEE_BABY_ANGRY_NECTAR = RenderBee.texture("bee_angry_nectar_baby.png");
    private final ModelBase adultModel;
    private final ModelBase babyModel = new ModelBeeBaby();

    public RenderBee(RenderManager manager) {
        super(manager, (ModelBase)new ModelBee(), 0.4f);
        this.adultModel = this.field_77045_g;
    }

    public void doRender(EntityBee bee, double x, double y, double z, float entityYaw, float partialTicks) {
        this.field_77045_g = bee.func_70631_g_() ? this.babyModel : this.adultModel;
        this.field_76989_e = bee.func_70631_g_() ? 0.2f : 0.4f;
        super.func_76986_a((EntityLiving)bee, x, y, z, entityYaw, partialTicks);
    }

    protected ResourceLocation getEntityTexture(EntityBee bee) {
        if (bee.func_70631_g_()) {
            if (bee.getAnger() > 0) {
                return bee.hasNectar() ? BEE_BABY_ANGRY_NECTAR : BEE_BABY_ANGRY;
            }
            return bee.hasNectar() ? BEE_BABY_NECTAR : BEE_BABY;
        }
        if (bee.getAnger() > 0) {
            return bee.hasNectar() ? BEE_ANGRY_NECTAR : BEE_ANGRY;
        }
        return bee.hasNectar() ? BEE_NECTAR : BEE;
    }

    protected void preRenderCallback(EntityBee bee, float partialTickTime) {
    }

    private static ResourceLocation texture(String name) {
        return new ResourceLocation("farmers_future_delight", "textures/entity/bee/" + name);
    }
}

