/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.init.Biomes
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.common.world.biome;

import net.minecraft.init.Biomes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.common.registry.FFDBiomes;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeManager;
import xy177.farmersfuturedelight.common.world.deep.DeepCaves;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class FFDBiomeCompatibility {
    private FFDBiomeCompatibility() {
    }

    public static boolean isKnown(ResourceLocation biomeId) {
        return ForgeRegistries.BIOMES.containsKey(biomeId) || FFDVerticalBiome.byRegistryName(biomeId) != FFDVerticalBiome.NONE || "minecraft".equals(biomeId.func_110624_b()) && (FFDBiomeCompatibility.verticalBiome(biomeId.func_110623_a()) != FFDVerticalBiome.NONE || "cherry_grove".equals(biomeId.func_110623_a()) || "mangrove_swamp".equals(biomeId.func_110623_a()));
    }

    public static boolean matches(World world, BlockPos position, ResourceLocation biomeId) {
        FFDVerticalBiome vertical;
        boolean hasVerticalCaves;
        boolean bl = hasVerticalCaves = FFDHeightHooks.isExtended(world) || DeepCaves.isDeepCaves(world);
        if (hasVerticalCaves && FFDVerticalBiome.byRegistryName(biomeId) != FFDVerticalBiome.NONE && biomeId.equals((Object)(vertical = FFDVerticalBiomeManager.getBiome(world, position)).registryName())) {
            return true;
        }
        Biome actual = world.func_180494_b(position);
        ResourceLocation actualId = (ResourceLocation)Biome.field_185377_q.func_177774_c((Object)actual);
        if (biomeId.equals((Object)actualId) || FFDBiomeCompatibility.matchesLegacyBiome(biomeId, actual)) {
            return true;
        }
        if (!"minecraft".equals(biomeId.func_110624_b()) || !hasVerticalCaves) {
            return false;
        }
        FFDVerticalBiome vertical2 = FFDVerticalBiomeManager.getBiome(world, position);
        if (vertical2.isMountain()) {
            vertical2 = FFDVerticalBiome.adaptSurface(vertical2, actual, position);
        }
        return vertical2 != FFDVerticalBiome.NONE && "farmers_future_delight".equals(vertical2.registryName().func_110624_b()) && biomeId.func_110623_a().equals(vertical2.registryPath());
    }

    private static boolean matchesLegacyBiome(ResourceLocation expected, Biome actual) {
        if (!"minecraft".equals(expected.func_110624_b())) {
            return false;
        }
        switch (expected.func_110623_a()) {
            case "jungle": {
                return actual == Biomes.field_76782_w || actual == Biomes.field_185446_X;
            }
            case "sparse_jungle": {
                return actual == Biomes.field_150574_L || actual == Biomes.field_185447_Y;
            }
            case "bamboo_jungle": {
                return actual == FFDBiomes.BAMBOO_JUNGLE;
            }
            case "cherry_grove": {
                return actual == FFDBiomes.CHERRY_GROVE;
            }
            case "mangrove_swamp": {
                return actual == FFDBiomes.MANGROVE_SWAMP;
            }
        }
        return false;
    }

    private static FFDVerticalBiome verticalBiome(String path) {
        return FFDVerticalBiome.byRegistryName(new ResourceLocation("farmers_future_delight", path));
    }
}

