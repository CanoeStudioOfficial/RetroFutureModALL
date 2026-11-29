package com.canoestudio.retrofuturetrailsandtales;

import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

import com.canoestudio.retrofuturetrailsandtales.common.TrailsDecoratedPotRecipe;
import com.canoestudio.retrofuturecore.common.worldgen.RFCTrailsArchaeology;
import com.canoestudio.retrofuturecore.api.WorkstationRecipes;
import com.canoestudio.retrofuturetrailsandtales.tile.TrailsBrushableTileEntity;
import com.canoestudio.retrofuturetrailsandtales.tile.TrailsChiseledBookshelfTileEntity;
import com.canoestudio.retrofuturetrailsandtales.tile.TrailsDecoratedPotTileEntity;
import com.canoestudio.retrofuturetrailsandtales.tile.TrailsHangingSignTileEntity;
import com.canoestudio.retrofuturetrailsandtales.tile
        .TrailsPiglinHeadTileEntity;

public class TrailsCommonProxy {
    public void preInit(FMLPreInitializationEvent event) {
    }

    public void init(FMLInitializationEvent event) {
        TrailsAdvancements.init();
        WorkstationRecipes.addCraftListener((player, recipe, output) -> {
            if (player instanceof net.minecraft.entity.player.EntityPlayerMP) {
                TrailsAdvancementEvents.onWorkstationCrafted(
                        (net.minecraft.entity.player.EntityPlayerMP) player,
                        recipe, output);
            }
        });
        RFCTrailsArchaeology.registerLootTables();
        GameRegistry.registerTileEntity(TrailsBrushableTileEntity.class,
                Tags.MOD_ID + ":brushable");
        GameRegistry.registerTileEntity(TrailsDecoratedPotTileEntity.class,
                Tags.MOD_ID + ":decorated_pot");
        GameRegistry.registerTileEntity(
                TrailsChiseledBookshelfTileEntity.class,
                Tags.MOD_ID + ":chiseled_bookshelf");
        GameRegistry.registerTileEntity(TrailsHangingSignTileEntity.class,
                Tags.MOD_ID + ":hanging_sign");
        GameRegistry.registerTileEntity(TrailsPiglinHeadTileEntity.class,
                Tags.MOD_ID + ":piglin_head");
        TrailsArmorTrims.register();
        ForgeRegistries.RECIPES.register(new TrailsDecoratedPotRecipe());
        java.util.List<net.minecraft.item.crafting.IRecipe> trimCopies =
                new java.util.ArrayList<>();
        TrailsArmorTrims.addCopyRecipes(trimCopies);
        for (net.minecraft.item.crafting.IRecipe recipe : trimCopies) {
            ForgeRegistries.RECIPES.register(recipe);
        }
    }

    public void postInit(FMLPostInitializationEvent event) {
    }
}
