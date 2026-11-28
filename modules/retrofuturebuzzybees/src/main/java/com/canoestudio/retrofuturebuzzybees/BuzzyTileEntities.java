package com.canoestudio.retrofuturebuzzybees;

import com.canoestudio.retrofuturecore.api.buzzybees.BuzzyBeesContentSupport;
import com.canoestudio.retrofuturecore.common.tile.TileEntityBeehive;
import net.minecraftforge.fml.common.registry.GameRegistry;

public final class BuzzyTileEntities {
    private BuzzyTileEntities() {
    }

    public static void register() {
        GameRegistry.registerTileEntity(TileEntityBeehive.class,
                BuzzyBeesContentSupport.id("beehive"));
    }
}
