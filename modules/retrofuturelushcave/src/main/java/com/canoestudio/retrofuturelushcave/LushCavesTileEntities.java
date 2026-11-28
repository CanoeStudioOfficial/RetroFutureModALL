package com.canoestudio.retrofuturelushcave;

import com.canoestudio.retrofuturecore.common.tile.TileEntityCaveVines;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.GameRegistry;

public final class LushCavesTileEntities {
    private LushCavesTileEntities() {
    }

    public static void register() {
        GameRegistry.registerTileEntity(TileEntityCaveVines.class,
                new ResourceLocation(Tags.MOD_ID, "cave_vines"));
    }
}
