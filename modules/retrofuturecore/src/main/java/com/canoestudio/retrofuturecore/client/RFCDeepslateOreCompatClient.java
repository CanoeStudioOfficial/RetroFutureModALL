package com.canoestudio.retrofuturecore.client;

import java.util.HashMap;
import java.util.Map;

import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.model.ModelLoader;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.api.lushcave.LushCavesContentSupport;
import com.canoestudio.retrofuturecore.common.registry.RFCDeepslateOreCompat;

public final class RFCDeepslateOreCompatClient {
    private RFCDeepslateOreCompatClient() {
    }

    public static void registerModels() {
        for (RFCDeepslateOreCompat.EntryView entry : RFCDeepslateOreCompat.clientEntries()) {
            ModelLoader.setCustomModelResourceLocation(entry.item(), 0,
                    new ModelResourceLocation(LushCavesContentSupport.MODID + ":"
                            + entry.modelPath(), "inventory"));
            ModelLoader.setCustomStateMapper(entry.block(), block -> {
                Map<IBlockState, ModelResourceLocation> models = new HashMap<>();
                ModelResourceLocation location = new ModelResourceLocation(
                        LushCavesContentSupport.MODID + ":" + entry.modelPath(), "normal");
                for (IBlockState state : block.getBlockState().getValidStates()) {
                    models.put(state, location);
                }
                return models;
            });
        }
    }
}
