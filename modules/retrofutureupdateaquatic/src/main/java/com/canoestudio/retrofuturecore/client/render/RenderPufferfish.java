package com.canoestudio.retrofuturecore.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.client.model.ModelPufferfish;
import com.canoestudio.retrofuturecore.common.entity.EntityPufferfish;
import com.canoestudio.retrofutureupdateaquatic.Tags;

public class RenderPufferfish extends RenderLiving<EntityPufferfish> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(
            Tags.MOD_ID, "textures/entity/fish/pufferfish.png");
    private final ModelBase[] models = {
            new ModelPufferfish(0), new ModelPufferfish(1), new ModelPufferfish(2)
    };

    public RenderPufferfish(RenderManager manager) {
        super(manager, new ModelPufferfish(2), 0.1F);
    }

    @Override
    public void doRender(EntityPufferfish entity, double x, double y, double z, float entityYaw,
                         float partialTicks) {
        int state = entity.getPuffState();
        mainModel = models[state];
        shadowSize = 0.1F + 0.1F * state;
        super.doRender(entity, x, y, z, entityYaw, partialTicks);
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityPufferfish entity) {
        return TEXTURE;
    }

    @Override
    protected void applyRotations(EntityPufferfish entity, float ageInTicks, float rotationYaw,
                                  float partialTicks) {
        GlStateManager.translate(0.0F, MathHelper.cos(ageInTicks * 0.05F) * 0.08F, 0.0F);
        super.applyRotations(entity, ageInTicks, rotationYaw, partialTicks);
    }
}
