/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.BlockSilverfish
 *  net.minecraft.block.BlockSilverfish$EnumType
 *  net.minecraft.block.BlockStone
 *  net.minecraft.block.BlockStone$EnumType
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.world.biome.Biome
 *  net.minecraftforge.common.BiomeDictionary
 *  net.minecraftforge.common.BiomeDictionary$Type
 */
package xy177.farmersfuturedelight.common.worldgen;

import net.minecraft.block.BlockSilverfish;
import net.minecraft.block.BlockStone;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDDeepslateOreCompat;
import xy177.farmersfuturedelight.common.world.noise.FFDXoroshiroRandom;
import xy177.farmersfuturedelight.common.worldgen.FFDModernStoneProvider;

public final class WorldGenModernOres {
    private static final int MIN_Y = -64;
    private static final int MAX_Y = 319;
    private final long worldSeed;
    private final FFDModernStoneProvider stones;

    public WorldGenModernOres(long worldSeed, FFDModernStoneProvider stones) {
        this.worldSeed = worldSeed;
        this.stones = stones;
    }

    public void generateChunk(int chunkX, int chunkZ, Access access) {
        int originRadius = WorldGenModernOres.originRadius();
        for (int originChunkX = chunkX - originRadius; originChunkX <= chunkX + originRadius; ++originChunkX) {
            for (int originChunkZ = chunkZ - originRadius; originChunkZ <= chunkZ + originRadius; ++originChunkZ) {
                this.generateFromOrigin(originChunkX, originChunkZ, access);
            }
        }
    }

    private void generateFromOrigin(int chunkX, int chunkZ, Access access) {
        this.placeCount(chunkX, chunkZ, 1L, FFDConfig.modernDirtCount, HeightRange.uniform(0, 160), Vein.DIRT, 33, 0.0f, Filter.ANY, access);
        this.placeCount(chunkX, chunkZ, 2L, FFDConfig.modernGravelCount, HeightRange.uniform(-64, 319), Vein.GRAVEL, 33, 0.0f, Filter.ANY, access);
        this.placeCount(chunkX, chunkZ, 3L, FFDConfig.modernGraniteLowerCount, HeightRange.uniform(0, 60), Vein.GRANITE, 64, 0.0f, Filter.ANY, access);
        this.placeRarity(chunkX, chunkZ, 4L, FFDConfig.modernGraniteUpperRarity, HeightRange.uniform(64, 128), Vein.GRANITE, 64, 0.0f, Filter.ANY, access);
        this.placeCount(chunkX, chunkZ, 5L, FFDConfig.modernDioriteLowerCount, HeightRange.uniform(0, 60), Vein.DIORITE, 64, 0.0f, Filter.ANY, access);
        this.placeRarity(chunkX, chunkZ, 6L, FFDConfig.modernDioriteUpperRarity, HeightRange.uniform(64, 128), Vein.DIORITE, 64, 0.0f, Filter.ANY, access);
        this.placeCount(chunkX, chunkZ, 7L, FFDConfig.modernAndesiteLowerCount, HeightRange.uniform(0, 60), Vein.ANDESITE, 64, 0.0f, Filter.ANY, access);
        this.placeRarity(chunkX, chunkZ, 8L, FFDConfig.modernAndesiteUpperRarity, HeightRange.uniform(64, 128), Vein.ANDESITE, 64, 0.0f, Filter.ANY, access);
        if (this.stones.hasTuff()) {
            this.placeCount(chunkX, chunkZ, 9L, FFDConfig.modernTuffCount, HeightRange.uniform(-64, 0), Vein.TUFF, 64, 0.0f, Filter.ANY, access);
        }
        this.placeCount(chunkX, chunkZ, 17L, FFDConfig.modernCoalUpperCount, HeightRange.uniform(136, 319), Vein.COAL, 17, 0.0f, Filter.ANY, access);
        this.placeCount(chunkX, chunkZ, 18L, FFDConfig.modernCoalLowerCount, HeightRange.trapezoid(0, 192), Vein.COAL, 17, 0.5f, Filter.ANY, access);
        this.placeCount(chunkX, chunkZ, 19L, FFDConfig.modernIronUpperCount, HeightRange.trapezoid(80, 384), Vein.IRON, 9, 0.0f, Filter.ANY, access);
        this.placeCount(chunkX, chunkZ, 20L, FFDConfig.modernIronMiddleCount, HeightRange.trapezoid(-24, 56), Vein.IRON, 9, 0.0f, Filter.ANY, access);
        this.placeCount(chunkX, chunkZ, 21L, FFDConfig.modernIronSmallCount, HeightRange.uniform(-64, 72), Vein.IRON, 4, 0.0f, Filter.ANY, access);
        this.placeCount(chunkX, chunkZ, 22L, FFDConfig.modernGoldCount, HeightRange.trapezoid(-64, 32), Vein.GOLD, 9, 0.5f, Filter.ANY, access);
        this.placeRandomCount(chunkX, chunkZ, 23L, FFDConfig.modernGoldLowerMaxCount, HeightRange.uniform(-64, -48), Vein.GOLD, 9, 0.5f, Filter.ANY, access);
        this.placeCount(chunkX, chunkZ, 24L, FFDConfig.modernGoldExtraCount, HeightRange.uniform(32, 256), Vein.GOLD, 9, 0.0f, Filter.BADLANDS, access);
        this.placeCount(chunkX, chunkZ, 25L, FFDConfig.modernRedstoneCount, HeightRange.uniform(-64, 15), Vein.REDSTONE, 8, 0.0f, Filter.ANY, access);
        this.placeCount(chunkX, chunkZ, 26L, FFDConfig.modernRedstoneLowerCount, HeightRange.trapezoid(-96, -32), Vein.REDSTONE, 8, 0.0f, Filter.ANY, access);
        this.placeCount(chunkX, chunkZ, 27L, FFDConfig.modernDiamondCount, HeightRange.trapezoid(-144, 16), Vein.DIAMOND, 4, 0.5f, Filter.ANY, access);
        this.placeCount(chunkX, chunkZ, 28L, FFDConfig.modernDiamondBuriedCount, HeightRange.trapezoid(-144, 16), Vein.DIAMOND, 8, 1.0f, Filter.ANY, access);
        this.placeRarity(chunkX, chunkZ, 29L, FFDConfig.modernDiamondLargeRarity, HeightRange.trapezoid(-144, 16), Vein.DIAMOND, 12, 0.7f, Filter.ANY, access);
        this.placeCount(chunkX, chunkZ, 30L, FFDConfig.modernLapisCount, HeightRange.trapezoid(-32, 32), Vein.LAPIS, 7, 0.0f, Filter.ANY, access);
        this.placeCount(chunkX, chunkZ, 31L, FFDConfig.modernLapisBuriedCount, HeightRange.uniform(-64, 64), Vein.LAPIS, 7, 1.0f, Filter.ANY, access);
        if (this.stones.hasCopperOre()) {
            this.placeCount(chunkX, chunkZ, 32L, FFDConfig.modernCopperCount, HeightRange.trapezoid(-16, 112), Vein.COPPER, 10, 0.0f, Filter.ANY, access);
        }
        this.placeCount(chunkX, chunkZ, 33L, FFDConfig.modernEmeraldCount, HeightRange.trapezoid(-16, 480), Vein.EMERALD, 3, 0.0f, Filter.MOUNTAIN, access);
        if (this.stones.hasDeepBase()) {
            this.placeCount(chunkX, chunkZ, 34L, FFDConfig.modernInfestedCount, HeightRange.uniform(-64, 63), Vein.INFESTED, 9, 0.0f, Filter.MOUNTAIN, access);
        }
        if (this.stones.hasDeepBase()) {
            for (FFDDeepslateOreCompat.Generation generation : FFDDeepslateOreCompat.generations()) {
                this.placeCompatCount(chunkX, chunkZ, generation, access);
            }
        }
    }

    public static int originRadius() {
        return Math.max(1, (WorldGenModernOres.maximumReach(WorldGenModernOres.scaledSize(64)) + 15) / 16);
    }

    private void placeCount(int chunkX, int chunkZ, long salt, int count, HeightRange height, Vein vein, int size, float discardChance, Filter filter, Access access) {
        FFDXoroshiroRandom random = this.random(chunkX, chunkZ, salt);
        this.placeAttempts(chunkX, chunkZ, count, height, vein, size, discardChance, filter, access, random);
    }

    private void placeRandomCount(int chunkX, int chunkZ, long salt, int maximumCount, HeightRange height, Vein vein, int size, float discardChance, Filter filter, Access access) {
        FFDXoroshiroRandom random = this.random(chunkX, chunkZ, salt);
        int count = maximumCount <= 0 ? 0 : random.nextInt(maximumCount + 1);
        this.placeAttempts(chunkX, chunkZ, count, height, vein, size, discardChance, filter, access, random);
    }

    private void placeRarity(int chunkX, int chunkZ, long salt, int rarity, HeightRange height, Vein vein, int size, float discardChance, Filter filter, Access access) {
        FFDXoroshiroRandom random = this.random(chunkX, chunkZ, salt);
        if (rarity <= 0 || random.nextInt(rarity) != 0) {
            return;
        }
        this.placeAttempts(chunkX, chunkZ, 1, height, vein, size, discardChance, filter, access, random);
    }

    private void placeAttempts(int chunkX, int chunkZ, int count, HeightRange height, Vein vein, int size, float discardChance, Filter filter, Access access, FFDXoroshiroRandom random) {
        int scaledSize = WorldGenModernOres.scaledSize(size);
        int startX = chunkX << 4;
        int startZ = chunkZ << 4;
        for (int attempt = 0; attempt < count; ++attempt) {
            int x = startX + random.nextInt(16);
            int y = height.sample(random);
            int z = startZ + random.nextInt(16);
            if (filter != Filter.ANY && !filter.matches(access.getBiome(x, z))) continue;
            this.generateVein(x, y, z, scaledSize, vein, discardChance, access, random);
        }
    }

    private void placeCompatCount(int chunkX, int chunkZ, FFDDeepslateOreCompat.Generation generation, Access access) {
        FFDXoroshiroRandom random = this.random(chunkX, chunkZ, generation.salt());
        int count = generation.count();
        int size = WorldGenModernOres.scaledSize(generation.size());
        int startX = chunkX << 4;
        int startZ = chunkZ << 4;
        for (int attempt = 0; attempt < count; ++attempt) {
            int x = startX + random.nextInt(16);
            int y = new HeightRange(generation.minY(), generation.maxY(), generation.trapezoid(), generation.plateau()).sample(random);
            int z = startZ + random.nextInt(16);
            this.generateCompatVein(x, y, z, size, generation.state(), -64, -1, generation.discardChance(), access, random);
        }
    }

    private void generateCompatVein(int originX, int originY, int originZ, int size, IBlockState replacement, int minimumY, int maximumY, float discardChance, Access access, FFDXoroshiroRandom random) {
        int index;
        int reach = WorldGenModernOres.maximumReach(size);
        if (originX + reach < access.targetMinX() || originX - reach > access.targetMaxX() || originZ + reach < access.targetMinZ() || originZ - reach > access.targetMaxZ() || originY + reach < minimumY || originY - reach > maximumY) {
            return;
        }
        float angle = random.nextFloat() * (float)Math.PI;
        float horizontalRadius = (float)size / 8.0f;
        double startX = (double)originX + Math.sin(angle) * (double)horizontalRadius;
        double endX = (double)originX - Math.sin(angle) * (double)horizontalRadius;
        double startZ = (double)originZ + Math.cos(angle) * (double)horizontalRadius;
        double endZ = (double)originZ - Math.cos(angle) * (double)horizontalRadius;
        double startY = originY + random.nextInt(3) - 2;
        double endY = originY + random.nextInt(3) - 2;
        double[] spheres = new double[size * 4];
        for (index = 0; index < size; ++index) {
            float progress = (float)index / (float)size;
            double centerX = WorldGenModernOres.lerp(progress, startX, endX);
            double centerY = WorldGenModernOres.lerp(progress, startY, endY);
            double centerZ = WorldGenModernOres.lerp(progress, startZ, endZ);
            double randomScale = random.nextDouble() * (double)size / 16.0;
            double radius = ((Math.sin(Math.PI * (double)progress) + 1.0) * randomScale + 1.0) / 2.0;
            int offset = index * 4;
            spheres[offset] = centerX;
            spheres[offset + 1] = centerY;
            spheres[offset + 2] = centerZ;
            spheres[offset + 3] = radius;
        }
        WorldGenModernOres.removeContainedSpheres(spheres, size);
        for (index = 0; index < size; ++index) {
            int offset = index * 4;
            double radius = spheres[offset + 3];
            if (radius < 0.0) continue;
            double centerX = spheres[offset];
            double centerY = spheres[offset + 1];
            double centerZ = spheres[offset + 2];
            int minX = Math.max(access.targetMinX(), WorldGenModernOres.floor(centerX - radius));
            int maxX = Math.min(access.targetMaxX(), WorldGenModernOres.floor(centerX + radius));
            int minY = Math.max(minimumY, WorldGenModernOres.floor(centerY - radius));
            int maxY = Math.min(maximumY, WorldGenModernOres.floor(centerY + radius));
            int minZ = Math.max(access.targetMinZ(), WorldGenModernOres.floor(centerZ - radius));
            int maxZ = Math.min(access.targetMaxZ(), WorldGenModernOres.floor(centerZ + radius));
            for (int x = minX; x <= maxX; ++x) {
                double normalizedX = ((double)x + 0.5 - centerX) / radius;
                double xSquared = normalizedX * normalizedX;
                if (xSquared >= 1.0) continue;
                for (int y = minY; y <= maxY; ++y) {
                    double normalizedY = ((double)y + 0.5 - centerY) / radius;
                    double xySquared = xSquared + normalizedY * normalizedY;
                    if (xySquared >= 1.0) continue;
                    for (int z = minZ; z <= maxZ; ++z) {
                        IBlockState current;
                        double normalizedZ = ((double)z + 0.5 - centerZ) / radius;
                        if (xySquared + normalizedZ * normalizedZ >= 1.0 || !this.stones.isDeepslateBase(current = access.getState(x, y, z)) || !(discardChance <= 0.0f) && !(random.nextFloat() >= discardChance) && WorldGenModernOres.isAdjacentToAir(access, x, y, z)) continue;
                        access.setState(x, y, z, replacement);
                    }
                }
            }
        }
    }

    private void generateVein(int originX, int originY, int originZ, int size, Vein vein, float discardChance, Access access, FFDXoroshiroRandom random) {
        int index;
        int reach = WorldGenModernOres.maximumReach(size);
        if (originX + reach < access.targetMinX() || originX - reach > access.targetMaxX() || originZ + reach < access.targetMinZ() || originZ - reach > access.targetMaxZ() || originY + reach < -64 || originY - reach > 319) {
            return;
        }
        float angle = random.nextFloat() * (float)Math.PI;
        float horizontalRadius = (float)size / 8.0f;
        double startX = (double)originX + Math.sin(angle) * (double)horizontalRadius;
        double endX = (double)originX - Math.sin(angle) * (double)horizontalRadius;
        double startZ = (double)originZ + Math.cos(angle) * (double)horizontalRadius;
        double endZ = (double)originZ - Math.cos(angle) * (double)horizontalRadius;
        double startY = originY + random.nextInt(3) - 2;
        double endY = originY + random.nextInt(3) - 2;
        double[] spheres = new double[size * 4];
        for (index = 0; index < size; ++index) {
            float progress = (float)index / (float)size;
            double centerX = WorldGenModernOres.lerp(progress, startX, endX);
            double centerY = WorldGenModernOres.lerp(progress, startY, endY);
            double centerZ = WorldGenModernOres.lerp(progress, startZ, endZ);
            double randomScale = random.nextDouble() * (double)size / 16.0;
            double radius = ((Math.sin(Math.PI * (double)progress) + 1.0) * randomScale + 1.0) / 2.0;
            int offset = index * 4;
            spheres[offset] = centerX;
            spheres[offset + 1] = centerY;
            spheres[offset + 2] = centerZ;
            spheres[offset + 3] = radius;
        }
        WorldGenModernOres.removeContainedSpheres(spheres, size);
        for (index = 0; index < size; ++index) {
            int offset = index * 4;
            double radius = spheres[offset + 3];
            if (radius < 0.0) continue;
            double centerX = spheres[offset];
            double centerY = spheres[offset + 1];
            double centerZ = spheres[offset + 2];
            int minX = Math.max(access.targetMinX(), WorldGenModernOres.floor(centerX - radius));
            int maxX = Math.min(access.targetMaxX(), WorldGenModernOres.floor(centerX + radius));
            int minY = Math.max(-64, WorldGenModernOres.floor(centerY - radius));
            int maxY = Math.min(319, WorldGenModernOres.floor(centerY + radius));
            int minZ = Math.max(access.targetMinZ(), WorldGenModernOres.floor(centerZ - radius));
            int maxZ = Math.min(access.targetMaxZ(), WorldGenModernOres.floor(centerZ + radius));
            for (int x = minX; x <= maxX; ++x) {
                double normalizedX = ((double)x + 0.5 - centerX) / radius;
                double xSquared = normalizedX * normalizedX;
                if (xSquared >= 1.0) continue;
                for (int y = minY; y <= maxY; ++y) {
                    double normalizedY = ((double)y + 0.5 - centerY) / radius;
                    double xySquared = xSquared + normalizedY * normalizedY;
                    if (xySquared >= 1.0) continue;
                    for (int z = minZ; z <= maxZ; ++z) {
                        IBlockState current;
                        IBlockState replacement;
                        double normalizedZ = ((double)z + 0.5 - centerZ) / radius;
                        if (xySquared + normalizedZ * normalizedZ >= 1.0 || (replacement = this.replacement(current = access.getState(x, y, z), vein)) == null || discardChance > 0.0f && random.nextFloat() < discardChance && WorldGenModernOres.isAdjacentToAir(access, x, y, z)) continue;
                        access.setState(x, y, z, replacement);
                    }
                }
            }
        }
    }

    private static void removeContainedSpheres(double[] spheres, int size) {
        for (int first = 0; first < size - 1; ++first) {
            int firstOffset = first * 4;
            if (spheres[firstOffset + 3] <= 0.0) continue;
            for (int second = first + 1; second < size; ++second) {
                double dz;
                double dy;
                double dx;
                double radiusDifference;
                int secondOffset = second * 4;
                if (spheres[secondOffset + 3] <= 0.0 || (radiusDifference = spheres[firstOffset + 3] - spheres[secondOffset + 3]) * radiusDifference <= (dx = spheres[firstOffset] - spheres[secondOffset]) * dx + (dy = spheres[firstOffset + 1] - spheres[secondOffset + 1]) * dy + (dz = spheres[firstOffset + 2] - spheres[secondOffset + 2]) * dz) continue;
                if (radiusDifference > 0.0) {
                    spheres[secondOffset + 3] = -1.0;
                    continue;
                }
                spheres[firstOffset + 3] = -1.0;
            }
        }
    }

    private IBlockState replacement(IBlockState current, Vein vein) {
        boolean baseStone;
        boolean deep = this.stones.isDeepBase(current);
        boolean bl = baseStone = current.func_177230_c() == Blocks.field_150348_b || deep;
        if (!baseStone) {
            return null;
        }
        switch (vein) {
            case DIRT: {
                return Blocks.field_150346_d.func_176223_P();
            }
            case GRAVEL: {
                return Blocks.field_150351_n.func_176223_P();
            }
            case GRANITE: {
                return Blocks.field_150348_b.func_176223_P().func_177226_a((IProperty)BlockStone.field_176247_a, (Comparable)BlockStone.EnumType.GRANITE);
            }
            case DIORITE: {
                return Blocks.field_150348_b.func_176223_P().func_177226_a((IProperty)BlockStone.field_176247_a, (Comparable)BlockStone.EnumType.DIORITE);
            }
            case ANDESITE: {
                return Blocks.field_150348_b.func_176223_P().func_177226_a((IProperty)BlockStone.field_176247_a, (Comparable)BlockStone.EnumType.ANDESITE);
            }
            case TUFF: {
                return this.stones.tuff();
            }
            case COAL: {
                return deep ? this.stones.coalOre() : Blocks.field_150365_q.func_176223_P();
            }
            case IRON: {
                return deep ? this.stones.ironOre() : Blocks.field_150366_p.func_176223_P();
            }
            case COPPER: {
                IBlockState copper = this.stones.normalCopperOre();
                if (copper == null) {
                    return null;
                }
                return deep ? this.stones.copperOre() : copper;
            }
            case GOLD: {
                return deep ? this.stones.goldOre() : Blocks.field_150352_o.func_176223_P();
            }
            case REDSTONE: {
                return deep ? this.stones.redstoneOre() : Blocks.field_150450_ax.func_176223_P();
            }
            case LAPIS: {
                return deep ? this.stones.lapisOre() : Blocks.field_150369_x.func_176223_P();
            }
            case DIAMOND: {
                return deep ? this.stones.diamondOre() : Blocks.field_150482_ag.func_176223_P();
            }
            case EMERALD: {
                return deep ? this.stones.emeraldOre() : Blocks.field_150412_bA.func_176223_P();
            }
            case INFESTED: {
                return deep ? this.stones.infestedDeepslate() : Blocks.field_150418_aU.func_176223_P().func_177226_a((IProperty)BlockSilverfish.field_176378_a, (Comparable)BlockSilverfish.EnumType.STONE);
            }
        }
        return null;
    }

    private static boolean isAdjacentToAir(Access access, int x, int y, int z) {
        return access.getState(x - 1, y, z).func_177230_c() == Blocks.field_150350_a || access.getState(x + 1, y, z).func_177230_c() == Blocks.field_150350_a || access.getState(x, y - 1, z).func_177230_c() == Blocks.field_150350_a || access.getState(x, y + 1, z).func_177230_c() == Blocks.field_150350_a || access.getState(x, y, z - 1).func_177230_c() == Blocks.field_150350_a || access.getState(x, y, z + 1).func_177230_c() == Blocks.field_150350_a;
    }

    private FFDXoroshiroRandom random(int chunkX, int chunkZ, long salt) {
        long mixed = WorldGenModernOres.mix64(this.worldSeed ^ salt * -7046029254386353131L ^ (long)chunkX * 341873128712L ^ (long)chunkZ * 132897987541L);
        return new FFDXoroshiroRandom(mixed);
    }

    private static int scaledSize(int size) {
        return Math.max(1, Math.round((float)(size * FFDConfig.modernOreVeinSizePercent) / 100.0f));
    }

    private static int maximumReach(int size) {
        return (int)Math.ceil((double)size / 8.0 + (double)size / 16.0 + 1.0);
    }

    private static double lerp(double amount, double start, double end) {
        return start + amount * (end - start);
    }

    private static int floor(double value) {
        int integer = (int)value;
        return value < (double)integer ? integer - 1 : integer;
    }

    private static long mix64(long value) {
        value = (value ^ value >>> 30) * -4658895280553007687L;
        value = (value ^ value >>> 27) * -7723592293110705685L;
        return value ^ value >>> 31;
    }

    private static final class HeightRange {
        private final int minimum;
        private final int maximum;
        private final boolean trapezoid;
        private final int plateau;

        private HeightRange(int minimum, int maximum, boolean trapezoid, int plateau) {
            this.minimum = minimum;
            this.maximum = maximum;
            this.trapezoid = trapezoid;
            this.plateau = plateau;
        }

        static HeightRange uniform(int minimum, int maximum) {
            return new HeightRange(minimum, maximum, false, 0);
        }

        static HeightRange trapezoid(int minimum, int maximum) {
            return new HeightRange(minimum, maximum, true, 0);
        }

        int sample(FFDXoroshiroRandom random) {
            int range = this.maximum - this.minimum;
            if (!this.trapezoid || range <= 0 || this.plateau >= range) {
                return this.minimum + (range <= 0 ? 0 : random.nextInt(range + 1));
            }
            int middle = (range - this.plateau) / 2;
            return this.minimum + random.nextInt(range - middle + 1) + random.nextInt(middle + 1);
        }
    }

    private static enum Filter {
        ANY{

            @Override
            boolean matches(Biome biome) {
                return true;
            }
        }
        ,
        BADLANDS{

            @Override
            boolean matches(Biome biome) {
                return BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.MESA);
            }
        }
        ,
        MOUNTAIN{

            @Override
            boolean matches(Biome biome) {
                return BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.MOUNTAIN);
            }
        };


        abstract boolean matches(Biome var1);
    }

    private static enum Vein {
        DIRT,
        GRAVEL,
        GRANITE,
        DIORITE,
        ANDESITE,
        TUFF,
        COAL,
        IRON,
        COPPER,
        GOLD,
        REDSTONE,
        LAPIS,
        DIAMOND,
        EMERALD,
        INFESTED;

    }

    public static interface Access {
        public IBlockState getState(int var1, int var2, int var3);

        public void setState(int var1, int var2, int var3, IBlockState var4);

        public Biome getBiome(int var1, int var2);

        public int targetMinX();

        public int targetMaxX();

        public int targetMinZ();

        public int targetMaxZ();
    }
}

