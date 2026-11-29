/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.block.model.ModelResourceLocation
 *  net.minecraft.item.Item
 *  net.minecraftforge.client.event.ModelRegistryEvent
 *  net.minecraftforge.client.model.ModelLoader
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.client.model;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import xy177.farmersfuturedelight.common.registry.FFDRaidContent;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class RaidItemModels {
    private RaidItemModels() {
    }

    @SubscribeEvent
    public static void register(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation((Item)FFDRaidContent.OMINOUS_BOTTLE, (int)0, (ModelResourceLocation)new ModelResourceLocation(FFDRaidContent.OMINOUS_BOTTLE.getRegistryName(), "inventory"));
    }
}

