package com.canoestudio.retrofuturecore.client.render;

import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.client.model.ModelModernVex;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.entity.monster.EntityVex;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.ResourceLocation;

public final class RenderModernVex extends RenderLiving<EntityVex> {
    private static final ResourceLocation NORMAL = texture("vex.png");
    private static final ResourceLocation CHARGING = texture("vex_charging.png");

    public RenderModernVex(RenderManager manager) {
        this(manager, new ModelModernVex());
    }

    private RenderModernVex(RenderManager manager, final ModelModernVex model) {
        super(manager, model, 0.3F);
        addLayer(new LayerHeldItem(this) {
            @Override
            protected void translateToHand(EnumHandSide hand) {
                model.translateToHand(hand, 0.0625F);
            }
        });
    }

    private static ResourceLocation texture(String name) {
        return new ResourceLocation(RetrofutureCore.MODID,
                "textures/entity/illager/" + name);
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityVex vex) {
        return vex.isCharging() ? CHARGING : NORMAL;
    }
}
