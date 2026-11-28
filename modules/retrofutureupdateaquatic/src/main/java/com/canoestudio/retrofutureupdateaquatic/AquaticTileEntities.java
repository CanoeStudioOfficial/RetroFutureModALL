package com.canoestudio.retrofutureupdateaquatic;

import com.canoestudio.retrofuturecore.common.tile.TileEntityConduit;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.GameRegistry;

public final class AquaticTileEntities {
    private AquaticTileEntities() {
    }

    public static void register() {
        if (RFCItems.isConduitEnabled()) {
            GameRegistry.registerTileEntity(TileEntityConduit.class,
                    new ResourceLocation(Tags.MOD_ID, "conduit"));
        }
    }
}
