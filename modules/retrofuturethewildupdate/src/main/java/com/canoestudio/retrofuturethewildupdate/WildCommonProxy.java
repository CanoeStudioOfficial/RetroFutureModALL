package com.canoestudio.retrofuturethewildupdate;

import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import com.canoestudio.retrofuturethewildupdate.tile.WildSculkCatalystTileEntity;
import com.canoestudio.retrofuturethewildupdate.tile.WildSculkSensorTileEntity;
import com.canoestudio.retrofuturethewildupdate.tile.WildSculkShriekerTileEntity;
import com.canoestudio.retrofuturethewildupdate.worldgen.MapGenWildAncientCity;
import com.canoestudio.retrofuturecore.api.biome.VerticalBiomeDefinition;
import com.canoestudio.retrofuturecore.api.biome.VerticalBiomeFeatureRegistry;
import com.canoestudio.retrofuturecore.common.world.biome.RFCVerticalBiome;
import com.canoestudio.retrofuturethewildupdate.common.worldgen.WildDeepDarkGeneration;

public class WildCommonProxy {
    public void preInit(FMLPreInitializationEvent event) {
        WildNetwork.init();
        MapGenWildAncientCity.init();
        VerticalBiomeFeatureRegistry.register(
                RFCVerticalBiome.DEEP_DARK.registryName(),
                VerticalBiomeDefinition.Stage.UNDERGROUND_DECORATION,
                WildDeepDarkGeneration::generate);
    }

    public void init(FMLInitializationEvent event) {
        WildAdvancements.init();
        WildRecipes.register();
        WildLootTables.register();
        WildBlocks.registerFireInfo();
        WildEntities.registerSpawns();
        GameRegistry.registerTileEntity(WildSculkCatalystTileEntity.class,
                Tags.MOD_ID + ":sculk_catalyst");
        GameRegistry.registerTileEntity(WildSculkShriekerTileEntity.class,
                Tags.MOD_ID + ":sculk_shrieker");
        GameRegistry.registerTileEntity(WildSculkSensorTileEntity.class,
                Tags.MOD_ID + ":sculk_sensor");
    }

    public void postInit(FMLPostInitializationEvent event) {
    }

    public void handleSculkParticles(int dimension, BlockPos pos, int effect) {
    }

    public void handleSonicBoom(int dimension, Vec3d start, Vec3d direction) {
    }

    public void handleVibration(int dimension, Vec3d origin,
                                BlockPos target, int ticks) {
    }

    public void handleLastDeathLocation(int dimension,
                                        BlockPos pos) {
    }
}
