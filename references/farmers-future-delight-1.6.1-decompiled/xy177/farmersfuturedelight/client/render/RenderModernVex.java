/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.entity.RenderLiving
 *  net.minecraft.client.renderer.entity.RenderLivingBase
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.entity.layers.LayerHeldItem
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.entity.monster.EntityVex
 *  net.minecraft.util.EnumHandSide
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.monster.EntityVex;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.ResourceLocation;
import xy177.farmersfuturedelight.client.model.ModelModernVex;

public final class RenderModernVex
extends RenderLiving<EntityVex> {
    private static final ResourceLocation NORMAL = new ResourceLocation("farmers_future_delight", "textures/entity/illager/vex.png");
    private static final ResourceLocation CHARGING = new ResourceLocation("farmers_future_delight", "textures/entity/illager/vex_charging.png");

    public RenderModernVex(RenderManager manager) {
        this(manager, new ModelModernVex());
    }

    private RenderModernVex(RenderManager manager, final ModelModernVex model) {
        super(manager, (ModelBase)model, 0.3f);
        this.func_177094_a((LayerRenderer)new LayerHeldItem((RenderLivingBase)this){

            protected void func_191361_a(EnumHandSide hand) {
                model.translateToHand(hand, 0.0625f);
            }
        });
    }

    protected ResourceLocation getEntityTexture(EntityVex vex) {
        return vex.func_190647_dj() ? CHARGING : NORMAL;
    }
}

