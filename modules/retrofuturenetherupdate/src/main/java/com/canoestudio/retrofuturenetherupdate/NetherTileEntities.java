package com.canoestudio.retrofuturenetherupdate;

import com.canoestudio.retrofuturecore.common.tile.TileEntityCampfire;
import com.canoestudio.retrofuturecore.common.tile.TileEntityJigsaw;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.registry.GameRegistry;

public final class NetherTileEntities {
    private NetherTileEntities() {
    }

    public static void register() {
        if (!Loader.isModLoaded("retrofuturevillageandpillage")) {
            GameRegistry.registerTileEntity(TileEntityCampfire.class,
                    new ResourceLocation(Tags.MOD_ID, "soul_campfire"));
            GameRegistry.registerTileEntity(TileEntityJigsaw.class,
                    new ResourceLocation(Tags.MOD_ID, "jigsaw"));
        }
    }
}
