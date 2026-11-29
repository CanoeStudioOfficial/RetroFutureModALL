/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.renderer.block.model.ModelResourceLocation
 *  net.minecraft.item.Item
 *  net.minecraftforge.client.model.ModelLoader
 */
package xy177.farmersfuturedelight.client;

import java.util.HashMap;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import xy177.farmersfuturedelight.common.registry.FFDDeepslateOreCompat;

public final class FFDDeepslateOreCompatClient {
    private FFDDeepslateOreCompatClient() {
    }

    public static void registerModels() {
        for (FFDDeepslateOreCompat.EntryView entry : FFDDeepslateOreCompat.clientEntries()) {
            ModelLoader.setCustomModelResourceLocation((Item)entry.item(), (int)0, (ModelResourceLocation)new ModelResourceLocation("farmers_future_delight:" + entry.modelPath(), "inventory"));
            ModelLoader.setCustomStateMapper((Block)entry.block(), block -> {
                HashMap<IBlockState, ModelResourceLocation> models = new HashMap<IBlockState, ModelResourceLocation>();
                ModelResourceLocation location = new ModelResourceLocation("farmers_future_delight:" + entry.modelPath(), "normal");
                for (IBlockState state : block.func_176194_O().func_177619_a()) {
                    models.put(state, location);
                }
                return models;
            });
        }
    }
}

