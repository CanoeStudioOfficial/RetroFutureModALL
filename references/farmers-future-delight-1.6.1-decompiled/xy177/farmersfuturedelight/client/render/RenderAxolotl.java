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
import xy177.farmersfuturedelight.client.model.ModelAxolotl;
import xy177.farmersfuturedelight.client.model.ModelAxolotlBaby;
import xy177.farmersfuturedelight.common.entity.EntityAxolotl;

@SideOnly(value=Side.CLIENT)
public class RenderAxolotl
extends RenderLiving<EntityAxolotl> {
    private static final ResourceLocation[] ADULT_TEXTURES = RenderAxolotl.textures(false);
    private static final ResourceLocation[] BABY_TEXTURES = RenderAxolotl.textures(true);
    private final ModelBase adultModel;
    private final ModelBase babyModel = new ModelAxolotlBaby();

    public RenderAxolotl(RenderManager manager) {
        super(manager, (ModelBase)new ModelAxolotl(), 0.5f);
        this.adultModel = this.field_77045_g;
    }

    public void doRender(EntityAxolotl axolotl, double x, double y, double z, float entityYaw, float partialTicks) {
        this.field_77045_g = axolotl.func_70631_g_() ? this.babyModel : this.adultModel;
        this.field_76989_e = axolotl.func_70631_g_() ? 0.25f : 0.5f;
        super.func_76986_a((EntityLiving)axolotl, x, y, z, entityYaw, partialTicks);
    }

    protected ResourceLocation getEntityTexture(EntityAxolotl axolotl) {
        int id = axolotl.getVariant().getId();
        return axolotl.func_70631_g_() ? BABY_TEXTURES[id] : ADULT_TEXTURES[id];
    }

    private static ResourceLocation[] textures(boolean baby) {
        ResourceLocation[] textures = new ResourceLocation[EntityAxolotl.Variant.values().length];
        for (EntityAxolotl.Variant variant : EntityAxolotl.Variant.values()) {
            textures[variant.getId()] = new ResourceLocation("farmers_future_delight", "textures/entity/axolotl/axolotl_" + variant.getName() + (baby ? "_baby" : "") + ".png");
        }
        return textures;
    }
}

