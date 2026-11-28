package com.canoestudio.retrofuturevillageandpillage;

import com.canoestudio.retrofuturecore.common.tile.TileEntityBarrel;
import com.canoestudio.retrofuturecore.common.tile.TileEntityBell;
import com.canoestudio.retrofuturecore.common.tile.TileEntityCampfire;
import com.canoestudio.retrofuturecore.common.tile.TileEntityCartographyTable;
import com.canoestudio.retrofuturecore.common.tile.TileEntityComposter;
import com.canoestudio.retrofuturecore.common.tile.TileEntityCookingFurnace;
import com.canoestudio.retrofuturecore.common.tile.TileEntityGrindstone;
import com.canoestudio.retrofuturecore.common.tile.TileEntityJigsaw;
import com.canoestudio.retrofuturecore.common.tile.TileEntityLectern;
import com.canoestudio.retrofuturecore.common.tile.TileEntityStonecutter;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.tileentity.TileEntity;

public final class VillageTileEntities {
    private VillageTileEntities() {
    }

    public static void register() {
        register(TileEntityJigsaw.class, "jigsaw");
        register(TileEntityCampfire.class, "campfire");
        register(TileEntityCookingFurnace.class, "cooking_furnace");
        register(TileEntityComposter.class, "composter");
        register(TileEntityBarrel.class, "barrel");
        register(TileEntityStonecutter.class, "stonecutter");
        register(TileEntityGrindstone.class, "grindstone");
        register(TileEntityCartographyTable.class, "cartography_table");
        register(TileEntityLectern.class, "lectern");
        register(TileEntityBell.class, "bell");
    }

    private static void register(Class<? extends TileEntity> type,
            String name) {
        GameRegistry.registerTileEntity(type, new ResourceLocation(Tags.MOD_ID, name));
    }
}
