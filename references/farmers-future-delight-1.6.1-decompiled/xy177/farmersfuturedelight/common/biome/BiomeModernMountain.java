/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.passive.EntityDonkey
 *  net.minecraft.entity.passive.EntityRabbit
 *  net.minecraft.entity.passive.EntitySheep
 *  net.minecraft.entity.passive.EntityWolf
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.biome.Biome$BiomeProperties
 *  net.minecraft.world.biome.Biome$SpawnListEntry
 */
package xy177.farmersfuturedelight.common.biome;

import net.minecraft.entity.passive.EntityDonkey;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.world.biome.Biome;
import xy177.farmersfuturedelight.common.biome.ModernWaterBiome;

public final class BiomeModernMountain
extends Biome
implements ModernWaterBiome {
    private final int skyColor;
    private final int modernWaterColor;

    public BiomeModernMountain(String registryName, String displayName, float temperature, float rainfall, int skyColor, int waterColor, boolean snow, SpawnProfile spawnProfile) {
        super(BiomeModernMountain.properties(displayName, temperature, rainfall, waterColor, snow));
        this.skyColor = skyColor;
        this.modernWaterColor = waterColor;
        this.setRegistryName("farmers_future_delight", registryName);
        this.configureCreatureSpawns(spawnProfile);
    }

    private static Biome.BiomeProperties properties(String name, float temperature, float rainfall, int waterColor, boolean snow) {
        Biome.BiomeProperties properties = new Biome.BiomeProperties(name).func_185410_a(temperature).func_185395_b(rainfall).func_185402_a(0xFFFFFF).func_185398_c(0.1f).func_185400_d(0.2f);
        return snow ? properties.func_185411_b() : properties;
    }

    @Override
    public int getModernWaterColor() {
        return this.modernWaterColor;
    }

    @Override
    public int getModernWaterFogColor() {
        return 329011;
    }

    private void configureCreatureSpawns(SpawnProfile profile) {
        this.field_76762_K.clear();
        switch (profile) {
            case MEADOW: {
                this.field_76762_K.add(new Biome.SpawnListEntry(EntityDonkey.class, 1, 1, 2));
                this.field_76762_K.add(new Biome.SpawnListEntry(EntityRabbit.class, 2, 2, 6));
                this.field_76762_K.add(new Biome.SpawnListEntry(EntitySheep.class, 2, 2, 4));
                break;
            }
            case GROVE: {
                this.field_76762_K.add(new Biome.SpawnListEntry(EntityWolf.class, 1, 1, 1));
                this.field_76762_K.add(new Biome.SpawnListEntry(EntityRabbit.class, 8, 2, 3));
                break;
            }
            case SNOWY_SLOPES: {
                this.field_76762_K.add(new Biome.SpawnListEntry(EntityRabbit.class, 4, 2, 3));
                break;
            }
        }
    }

    public int func_76731_a(float currentTemperature) {
        return this.skyColor;
    }

    public static enum SpawnProfile {
        MEADOW,
        GROVE,
        SNOWY_SLOPES,
        EMPTY;

    }
}

