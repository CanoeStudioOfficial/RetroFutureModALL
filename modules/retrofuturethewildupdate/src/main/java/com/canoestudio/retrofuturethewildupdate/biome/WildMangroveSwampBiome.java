package com.canoestudio.retrofuturethewildupdate.biome;

import java.util.Random;

import com.canoestudio.retrofuturecore.common.biome.ModernWaterBiome;
import com.canoestudio.retrofuturethewildupdate.Tags;
import com.canoestudio.retrofuturethewildupdate.WildBlocks;
import net.minecraft.entity.passive.EntityParrot;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.init.Biomes;
import net.minecraft.init.Blocks;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public final class WildMangroveSwampBiome extends Biome
        implements ModernWaterBiome {
    public WildMangroveSwampBiome() {
        super(new BiomeProperties("Mangrove Swamp").setTemperature(0.8F)
                .setRainfall(0.9F).setBaseHeight(-0.2F).setHeightVariation(0.1F));
        setRegistryName(Tags.MOD_ID, "mangrove_swamp");
        topBlock = WildBlocks.MUD.getDefaultState();
        decorator.treesPerChunk = 0;
        decorator.flowersPerChunk = 0;
        decorator.grassPerChunk = 0;
        decorator.deadBushPerChunk = 5;
        decorator.waterlilyPerChunk = 4;
        decorator.reedsPerChunk = 1;
        spawnableMonsterList.clear();
        spawnableCreatureList.clear();
    }

    @Override
    public int getModernWaterColor() {
        return 3832426;
    }

    @Override
    public int getModernWaterFogColor() {
        return 5077600;
    }

    @Override
    @SideOnly(Side.CLIENT)
    public int getFoliageColorAtPos(net.minecraft.util.math.BlockPos pos) {
        return Biomes.SWAMPLAND.getFoliageColorAtPos(pos);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public int getGrassColorAtPos(net.minecraft.util.math.BlockPos pos) {
        return 9285927;
    }

    @Override
    public int getSkyColorByTemp(float temperature) {
        return 0x78A7FF;
    }
}
