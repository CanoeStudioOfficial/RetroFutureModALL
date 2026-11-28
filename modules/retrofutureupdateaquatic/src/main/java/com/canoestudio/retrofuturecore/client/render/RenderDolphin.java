package com.canoestudio.retrofuturecore.client.render;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.client.model.ModelBabyDolphin;
import com.canoestudio.retrofuturecore.client.model.ModelDolphin;
import com.canoestudio.retrofuturecore.common.entity.EntityDolphin;
import com.canoestudio.retrofutureupdateaquatic.Tags;

public class RenderDolphin extends RenderLiving<EntityDolphin> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(
            Tags.MOD_ID, "textures/entity/dolphin.png");
    private static final ResourceLocation BABY_TEXTURE = new ResourceLocation(
            Tags.MOD_ID, "textures/entity/dolphin_baby.png");
    private final ModelBase adultModel;
    private final ModelBase babyModel = new ModelBabyDolphin();

    public RenderDolphin(RenderManager manager) {
        super(manager, new ModelDolphin(), 0.7F);
        adultModel = mainModel;
        addLayer(new DolphinCarriedItemLayer(this));
    }

    @Override
    public void doRender(EntityDolphin dolphin, double x, double y, double z,
                         float entityYaw, float partialTicks) {
        mainModel = dolphin.isChild() ? babyModel : adultModel;
        shadowSize = dolphin.isChild() ? 0.455F : 0.7F;
        super.doRender(dolphin, x, y, z, entityYaw, partialTicks);
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityDolphin entity) {
        return entity.isChild() ? BABY_TEXTURE : TEXTURE;
    }
}
