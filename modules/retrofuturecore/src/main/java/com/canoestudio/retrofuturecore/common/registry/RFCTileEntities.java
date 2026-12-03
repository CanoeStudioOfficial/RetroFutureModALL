package com.canoestudio.retrofuturecore.common.registry;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.GameRegistry;

import com.canoestudio.retrofuturecore.RetroFutureCore;
import com.canoestudio.retrofuturecore.api.lushcave.LushCavesContentSupport;
import com.canoestudio.retrofuturecore.api.netherupdate.NetherUpdateContentSupport;
import com.canoestudio.retrofuturecore.api.village.VillageContentSupport;
import com.canoestudio.retrofuturecore.common.tile.TileEntityCaveVines;
import com.canoestudio.retrofuturecore.common.tile.TileEntityNetherVines;
import com.canoestudio.retrofuturecore.common.tile.TileEntityJigsaw;

public final class RFCTileEntities {
    private RFCTileEntities() {
    }

    public static void register() {
        if (!VillageContentSupport.available()
                && !NetherUpdateContentSupport.available()) {
            GameRegistry.registerTileEntity(TileEntityJigsaw.class,
                    new ResourceLocation(RetroFutureCore.MODID, "jigsaw"));
        }
        if (!LushCavesContentSupport.available()) {
            GameRegistry.registerTileEntity(TileEntityCaveVines.class,
                    new ResourceLocation(RetroFutureCore.MODID, "cave_vines"));
        }
        GameRegistry.registerTileEntity(TileEntityNetherVines.class,
                new ResourceLocation(RetroFutureCore.MODID, "nether_vines"));
    }
}
