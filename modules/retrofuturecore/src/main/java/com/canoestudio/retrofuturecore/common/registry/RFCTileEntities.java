package com.canoestudio.retrofuturecore.common.registry;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.GameRegistry;

import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.api.lushcave.LushCavesContentSupport;
import com.canoestudio.retrofuturecore.common.tile.TileEntityCaveVines;
import com.canoestudio.retrofuturecore.common.tile.TileEntityNetherVines;

public final class RFCTileEntities {
    private RFCTileEntities() {
    }

    public static void register() {
        if (!LushCavesContentSupport.available()) {
            GameRegistry.registerTileEntity(TileEntityCaveVines.class,
                    new ResourceLocation(RetrofutureCore.MODID, "cave_vines"));
        }
        GameRegistry.registerTileEntity(TileEntityNetherVines.class,
                new ResourceLocation(RetrofutureCore.MODID, "nether_vines"));
    }
}
