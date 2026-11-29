package com.canoestudio.retrofuturetrailsandtales;

import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

import com.canoestudio.retrofuturetrailsandtales.common.TrailsDecoratedPotRecipe;
import com.canoestudio.retrofuturetrailsandtales.tile.TrailsBrushableTileEntity;
import com.canoestudio.retrofuturetrailsandtales.tile.TrailsChiseledBookshelfTileEntity;
import com.canoestudio.retrofuturetrailsandtales.tile.TrailsDecoratedPotTileEntity;
import com.canoestudio.retrofuturetrailsandtales.tile.TrailsHangingSignTileEntity;

public class TrailsCommonProxy {
    public void preInit(FMLPreInitializationEvent event) {
    }

    public void init(FMLInitializationEvent event) {
        GameRegistry.registerTileEntity(TrailsBrushableTileEntity.class,
                Tags.MOD_ID + ":brushable");
        GameRegistry.registerTileEntity(TrailsDecoratedPotTileEntity.class,
                Tags.MOD_ID + ":decorated_pot");
        GameRegistry.registerTileEntity(
                TrailsChiseledBookshelfTileEntity.class,
                Tags.MOD_ID + ":chiseled_bookshelf");
        GameRegistry.registerTileEntity(TrailsHangingSignTileEntity.class,
                Tags.MOD_ID + ":hanging_sign");
        ForgeRegistries.RECIPES.register(new TrailsDecoratedPotRecipe());
    }

    public void postInit(FMLPostInitializationEvent event) {
    }
}
