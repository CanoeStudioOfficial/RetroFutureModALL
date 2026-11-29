package com.canoestudio.retrofuturetrailsandtales.world;

import com.canoestudio.retrofuturetrailsandtales.Tags;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeJungle;
import net.minecraftforge.common.BiomeManager;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import com.canoestudio.retrofuturecore.common.biome.ModernWaterBiome;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class TrailsBiomes {
    public static final Biome CHERRY_GROVE = new CherryGrove();
    public static final Biome BAMBOO_JUNGLE = new BambooJungle();

    private TrailsBiomes() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void register(RegistryEvent.Register<Biome> event) {
        event.getRegistry().register(CHERRY_GROVE);
        event.getRegistry().register(BAMBOO_JUNGLE);
        BiomeDictionary.addTypes(CHERRY_GROVE,
                BiomeDictionary.Type.FOREST,
                BiomeDictionary.Type.HILLS,
                BiomeDictionary.Type.LUSH);
        BiomeDictionary.addTypes(BAMBOO_JUNGLE,
                BiomeDictionary.Type.JUNGLE,
                BiomeDictionary.Type.FOREST,
                BiomeDictionary.Type.HOT,
                BiomeDictionary.Type.WET);
    }

    public static void addToOverworld() {
        BiomeManager.addBiome(BiomeManager.BiomeType.COOL,
                new BiomeManager.BiomeEntry(CHERRY_GROVE, 8));
        BiomeManager.addBiome(BiomeManager.BiomeType.WARM,
                new BiomeManager.BiomeEntry(BAMBOO_JUNGLE, 7));
    }

    public static final class CherryGrove extends Biome
            implements ModernWaterBiome {
        public CherryGrove() {
            super(new BiomeProperties("Cherry Grove")
                    .setTemperature(0.5F).setRainfall(0.8F)
                    .setWaterColor(0x5DB7EF)
                    .setBaseHeight(0.1F).setHeightVariation(0.2F));
            setRegistryName(Tags.MOD_ID, "cherry_grove");
            topBlock = Blocks.GRASS.getDefaultState();
            fillerBlock = Blocks.DIRT.getDefaultState();
            decorator.treesPerChunk = 0;
            decorator.extraTreeChance = 0.0F;
            decorator.flowersPerChunk = 0;
            decorator.grassPerChunk = 4;
            spawnableCreatureList.clear();
            spawnableCreatureList.add(new SpawnListEntry(
                    EntityPig.class, 1, 1, 2));
            spawnableCreatureList.add(new SpawnListEntry(
                    EntityRabbit.class, 2, 2, 6));
            spawnableCreatureList.add(new SpawnListEntry(
                    EntitySheep.class, 2, 2, 4));
        }

        @Override
        public int getSkyColorByTemp(float temperature) {
            return 0x7BA4FF;
        }

        @SideOnly(Side.CLIENT)
        @Override
        public int getGrassColorAtPos(BlockPos pos) {
            return 0xB6DB61;
        }

        @SideOnly(Side.CLIENT)
        @Override
        public int getFoliageColorAtPos(BlockPos pos) {
            return 0xB6DB61;
        }

        @Override
        public int getModernWaterColor() {
            return 0x5DB7EF;
        }

        @Override
        public int getModernWaterFogColor() {
            return 0x5DB7EF;
        }
    }

    public static final class BambooJungle extends BiomeJungle {
        public BambooJungle() {
            super(false, new BiomeProperties("Bamboo Jungle")
                    .setTemperature(0.95F).setRainfall(0.9F)
                    .setWaterColor(0x3F76E4));
            setRegistryName(Tags.MOD_ID, "bamboo_jungle");
        }
    }
}
