package com.canoestudio.retrofuturecore.common.registry;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.GameRegistry;

import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.tile.TileEntityBeehive;
import com.canoestudio.retrofuturecore.common.tile.TileEntityCaveVines;
import com.canoestudio.retrofuturecore.common.tile.TileEntityConduit;
import com.canoestudio.retrofuturecore.common.tile.TileEntityNetherVines;

public final class RFCTileEntities {
    private RFCTileEntities() {
    }

    public static void register() {
        GameRegistry.registerTileEntity(com.canoestudio.retrofuturecore.common.tile.TileEntityJigsaw.class,
                new ResourceLocation(RetrofutureCore.MODID, "jigsaw"));
        GameRegistry.registerTileEntity(com.canoestudio.retrofuturecore.common.tile.TileEntityCampfire.class,
                new ResourceLocation(RetrofutureCore.MODID, "campfire"));
        GameRegistry.registerTileEntity(com.canoestudio.retrofuturecore.common.tile.TileEntityCookingFurnace.class,
                new ResourceLocation(RetrofutureCore.MODID, "cooking_furnace"));
        GameRegistry.registerTileEntity(com.canoestudio.retrofuturecore.common.tile.TileEntityComposter.class,
                new ResourceLocation(RetrofutureCore.MODID, "composter"));
        GameRegistry.registerTileEntity(com.canoestudio.retrofuturecore.common.tile.TileEntityBarrel.class,
                new ResourceLocation(RetrofutureCore.MODID, "barrel"));
        GameRegistry.registerTileEntity(com.canoestudio.retrofuturecore.common.tile.TileEntityStonecutter.class,
                new ResourceLocation(RetrofutureCore.MODID, "stonecutter"));
        GameRegistry.registerTileEntity(com.canoestudio.retrofuturecore.common.tile.TileEntityGrindstone.class,
                new ResourceLocation(RetrofutureCore.MODID, "grindstone"));
        GameRegistry.registerTileEntity(com.canoestudio.retrofuturecore.common.tile.TileEntityCartographyTable.class,
                new ResourceLocation(RetrofutureCore.MODID, "cartography_table"));
        GameRegistry.registerTileEntity(com.canoestudio.retrofuturecore.common.tile.TileEntityLectern.class,
                new ResourceLocation(RetrofutureCore.MODID, "lectern"));
        GameRegistry.registerTileEntity(com.canoestudio.retrofuturecore.common.tile.TileEntityBell.class,
                new ResourceLocation(RetrofutureCore.MODID, "bell"));
        GameRegistry.registerTileEntity(TileEntityBeehive.class,
                new ResourceLocation(RetrofutureCore.MODID, "beehive"));
        GameRegistry.registerTileEntity(TileEntityCaveVines.class,
                new ResourceLocation(RetrofutureCore.MODID, "cave_vines"));
        GameRegistry.registerTileEntity(TileEntityNetherVines.class,
                new ResourceLocation(RetrofutureCore.MODID, "nether_vines"));
        GameRegistry.registerTileEntity(TileEntityConduit.class,
                new ResourceLocation(RetrofutureCore.MODID, "conduit"));
    }
}
