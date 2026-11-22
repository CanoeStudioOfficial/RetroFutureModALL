package com.canoestudio.retrofuturemccore.client;

import com.canoestudio.retrofuturemccore.api.fluid.RetroFluidCompat;
import com.canoestudio.retrofuturemccore.api.fluid.WaterloggedBlockApi;
import com.canoestudio.retrofuturemccore.client.model.WaterloggedPlantBakedModel;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

/** Installs the variable-height water model only for the local fallback path. */
public final class WaterloggedPlantModelHandler {
    @SubscribeEvent
    public void onModelBake(ModelBakeEvent event) {
        if (RetroFluidCompat.isFluidloggedAvailable()) {
            return;
        }
        for (ModelResourceLocation location : event.getModelRegistry().getKeys()) {
            if (!WaterloggedBlockApi.isRenderedModel(location)) {
                continue;
            }
            IBakedModel model = event.getModelRegistry().getObject(location);
            if (model != null && !(model instanceof WaterloggedPlantBakedModel)) {
                event.getModelRegistry().putObject(location, new WaterloggedPlantBakedModel(model));
            }
        }
    }
}
