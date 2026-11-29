/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.World
 *  net.minecraft.world.biome.Biome
 *  net.minecraftforge.common.BiomeDictionary
 *  net.minecraftforge.common.BiomeDictionary$Type
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import xy177.farmersfuturedelight.common.biome.BiomeModernOcean;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.world.biome.FFDModernBiomeResolver;

public final class WorldGenModernIcebergs {
    private static final int WORLDGEN_FLAGS = 18;
    private static final int MAX_RADIUS = 11;
    private static final long PACKED_SALT = 5279139339141531472L;
    private static final long BLUE_SALT = 5279139339141531458L;
    private static final IBlockState AIR = Blocks.field_150350_a.func_176223_P();
    private static final IBlockState WATER = Blocks.field_150355_j.func_176223_P();
    private static final IBlockState PACKED_ICE = Blocks.field_150403_cj.func_176223_P();
    private static final IBlockState SNOW_BLOCK = Blocks.field_150433_aE.func_176223_P();
    private final long worldSeed;
    private final FFDModernBiomeResolver resolver;

    public WorldGenModernIcebergs(long worldSeed) {
        this(worldSeed, null);
    }

    public WorldGenModernIcebergs(long worldSeed, FFDModernBiomeResolver resolver) {
        this.worldSeed = worldSeed;
        this.resolver = resolver;
    }

    public void generate(World world, int targetChunkX, int targetChunkZ) {
        int minX = targetChunkX << 4;
        int minZ = targetChunkZ << 4;
        int maxX = minX + 15;
        int maxZ = minZ + 15;
        for (int sourceX = targetChunkX - 1; sourceX <= targetChunkX + 1; ++sourceX) {
            for (int sourceZ = targetChunkZ - 1; sourceZ <= targetChunkZ + 1; ++sourceZ) {
                this.generateCandidate(world, sourceX, sourceZ, minX, minZ, maxX, maxZ, 16, 5279139339141531472L, PACKED_ICE);
                Block blueIce = FFDItems.effectiveBlock(FFDBlocks.BLUE_ICE);
                if (blueIce == null) continue;
                this.generateCandidate(world, sourceX, sourceZ, minX, minZ, maxX, maxZ, 200, 5279139339141531458L, blueIce.func_176223_P());
            }
        }
    }

    private void generateCandidate(World world, int sourceChunkX, int sourceChunkZ, int minX, int minZ, int maxX, int maxZ, int chance, long salt, IBlockState icebergState) {
        Random random = this.chunkRandom(sourceChunkX, sourceChunkZ, salt);
        if (random.nextInt(chance) != 0) {
            return;
        }
        int originX = (sourceChunkX << 4) + random.nextInt(16);
        int originZ = (sourceChunkZ << 4) + random.nextInt(16);
        if (originX + 11 < minX || originX - 11 > maxX || originZ + 11 < minZ || originZ - 11 > maxZ || !this.isFrozenOcean(world, originX, originZ)) {
            return;
        }
        IcebergPlan plan = new IcebergPlan(random, new BlockPos(originX, 63, originZ), icebergState);
        plan.generate();
        plan.apply(world, minX, minZ, maxX, maxZ);
    }

    private boolean isFrozenOcean(World world, int x, int z) {
        if (this.resolver != null) {
            FFDModernBiomeResolver.Sample sample = this.resolver.sampleFuzzy(x, z);
            return this.resolver.matches(sample, "minecraft:frozen_ocean") || this.resolver.matches(sample, "minecraft:deep_frozen_ocean");
        }
        Biome biome = world.func_180494_b(new BlockPos(x, 0, z));
        if (biome instanceof BiomeModernOcean) {
            BiomeModernOcean.Type type = ((BiomeModernOcean)biome).getType();
            return type == BiomeModernOcean.Type.FROZEN || type == BiomeModernOcean.Type.DEEP_FROZEN;
        }
        return BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.OCEAN) && BiomeDictionary.hasType((Biome)biome, (BiomeDictionary.Type)BiomeDictionary.Type.SNOWY);
    }

    private Random chunkRandom(int chunkX, int chunkZ, long salt) {
        Random random = new Random(this.worldSeed);
        long xSeed = random.nextLong() / 2L * 2L + 1L;
        long zSeed = random.nextLong() / 2L * 2L + 1L;
        random.setSeed((long)chunkX * xSeed + (long)chunkZ * zSeed ^ this.worldSeed ^ salt);
        return random;
    }

    private static final class IcebergPlan {
        private final Random random;
        private final BlockPos origin;
        private final IBlockState icebergState;
        private final Map<BlockPos, IBlockState> states = new HashMap<BlockPos, IBlockState>();

        private IcebergPlan(Random random, BlockPos origin, IBlockState icebergState) {
            this.random = random;
            this.origin = origin;
            this.icebergState = icebergState;
        }

        private void generate() {
            boolean cutOut;
            int y;
            int z;
            int x;
            int overWaterHeight;
            boolean snowOnTop = this.random.nextDouble() > 0.7;
            double shapeAngle = this.random.nextDouble() * Math.PI * 2.0;
            int shapeEllipseA = 11 - this.random.nextInt(5);
            int shapeEllipseC = 3 + this.random.nextInt(3);
            boolean ellipse = this.random.nextDouble() > 0.7;
            int n = overWaterHeight = ellipse ? this.random.nextInt(6) + 6 : this.random.nextInt(15) + 3;
            if (!ellipse && this.random.nextDouble() > 0.9) {
                overWaterHeight += this.random.nextInt(19) + 7;
            }
            int underWaterHeight = Math.min(overWaterHeight + this.random.nextInt(11), 18);
            int width = Math.min(overWaterHeight + this.random.nextInt(7) - this.random.nextInt(5), 11);
            int a = ellipse ? shapeEllipseA : 11;
            for (x = -a; x < a; ++x) {
                for (z = -a; z < a; ++z) {
                    for (y = 0; y < overWaterHeight; ++y) {
                        int radius;
                        int n2 = radius = ellipse ? IcebergPlan.heightDependentRadiusEllipse(y, overWaterHeight, width) : this.heightDependentRadiusRound(y, overWaterHeight, width);
                        if (!ellipse && x >= radius) continue;
                        this.generateBlock(overWaterHeight, x, y, z, radius, a, ellipse, shapeEllipseC, shapeAngle, snowOnTop);
                    }
                }
            }
            this.smooth(width, overWaterHeight, ellipse, shapeEllipseA);
            for (x = -a; x < a; ++x) {
                for (z = -a; z < a; ++z) {
                    for (y = -1; y > -underWaterHeight; --y) {
                        int newA = ellipse ? MathHelper.func_76123_f((float)((float)a * (1.0f - (float)Math.pow(y, 2.0) / ((float)underWaterHeight * 8.0f)))) : a;
                        int radius = this.heightDependentRadiusSteep(-y, underWaterHeight, width);
                        if (x >= radius) continue;
                        this.generateBlock(underWaterHeight, x, y, z, radius, newA, ellipse, shapeEllipseC, shapeAngle, snowOnTop);
                    }
                }
            }
            boolean bl = ellipse ? this.random.nextDouble() > 0.1 : (cutOut = this.random.nextDouble() > 0.7);
            if (cutOut) {
                this.generateCutOut(width, overWaterHeight, ellipse, shapeEllipseA, shapeAngle, shapeEllipseC);
            }
        }

        private void generateCutOut(int width, int height, boolean ellipse, int shapeEllipseA, double shapeAngle, int shapeEllipseC) {
            int y;
            int signX = this.random.nextBoolean() ? -1 : 1;
            int signZ = this.random.nextBoolean() ? -1 : 1;
            int xOff = this.random.nextInt(Math.max(width / 2 - 2, 1));
            if (this.random.nextBoolean()) {
                xOff = width / 2 + 1 - this.random.nextInt(Math.max(width - width / 2 - 1, 1));
            }
            int zOff = this.random.nextInt(Math.max(width / 2 - 2, 1));
            if (this.random.nextBoolean()) {
                zOff = width / 2 + 1 - this.random.nextInt(Math.max(width - width / 2 - 1, 1));
            }
            if (ellipse) {
                zOff = xOff = this.random.nextInt(Math.max(shapeEllipseA - 5, 1));
            }
            BlockPos localOrigin = new BlockPos(signX * xOff, 0, signZ * zOff);
            double angle = ellipse ? shapeAngle + 1.5707963267948966 : this.random.nextDouble() * Math.PI * 2.0;
            for (y = 0; y < height - 3; ++y) {
                this.carve(this.heightDependentRadiusRound(y, height, width), y, false, angle, localOrigin, shapeEllipseA, shapeEllipseC);
            }
            for (y = -1; y > -height + this.random.nextInt(5); --y) {
                this.carve(this.heightDependentRadiusSteep(-y, height, width), y, true, angle, localOrigin, shapeEllipseA, shapeEllipseC);
            }
        }

        private void carve(int radius, int y, boolean underwater, double angle, BlockPos localOrigin, int shapeEllipseA, int shapeEllipseC) {
            int a = radius + 1 + shapeEllipseA / 3;
            int c = Math.min(radius - 3, 3) + shapeEllipseC / 2 - 1;
            for (int x = -a; x < a; ++x) {
                for (int z = -a; z < a; ++z) {
                    BlockPos pos;
                    if (IcebergPlan.signedDistanceEllipse(x, z, localOrigin, a, c, angle) >= 0.0 || !this.isIcebergState(this.stateAt(pos = this.origin.func_177982_a(x, y, z)))) continue;
                    this.states.put(pos, underwater ? WATER : AIR);
                }
            }
        }

        private void generateBlock(int height, int x, int y, int z, int radius, int a, boolean ellipse, int shapeEllipseC, double shapeAngle, boolean snowOnTop) {
            double compare;
            double distance;
            double d = distance = ellipse ? IcebergPlan.signedDistanceEllipse(x, z, BlockPos.field_177992_a, a, IcebergPlan.getEllipseC(y, height, shapeEllipseC), shapeAngle) : this.signedDistanceCircle(x, z, radius);
            if (distance >= 0.0) {
                return;
            }
            double d2 = compare = ellipse ? -0.5 : -6.0 - (double)this.random.nextInt(3);
            if (distance > compare && this.random.nextDouble() > 0.9) {
                return;
            }
            boolean randomness = !ellipse || this.random.nextDouble() > 0.05;
            int divisor = ellipse ? 3 : 2;
            IBlockState state = snowOnTop && (double)(height - y) <= (double)this.random.nextInt(Math.max(1, height / divisor)) + (double)height * 0.6 && randomness ? SNOW_BLOCK : this.icebergState;
            this.states.put(this.origin.func_177982_a(x, y, z), state);
        }

        private void smooth(int width, int height, boolean ellipse, int shapeEllipseA) {
            int a = ellipse ? shapeEllipseA : width / 2;
            for (int x = -a; x <= a; ++x) {
                for (int z = -a; z <= a; ++z) {
                    for (int y = 0; y <= height; ++y) {
                        BlockPos pos = this.origin.func_177982_a(x, y, z);
                        if (!this.isIcebergState(this.stateAt(pos))) continue;
                        if (this.stateAt(pos.func_177977_b()).func_177230_c() == Blocks.field_150350_a) {
                            this.states.put(pos, AIR);
                            this.states.put(pos.func_177984_a(), AIR);
                            continue;
                        }
                        int openSides = 0;
                        if (!this.isIcebergState(this.stateAt(pos.func_177976_e()))) {
                            ++openSides;
                        }
                        if (!this.isIcebergState(this.stateAt(pos.func_177974_f()))) {
                            ++openSides;
                        }
                        if (!this.isIcebergState(this.stateAt(pos.func_177978_c()))) {
                            ++openSides;
                        }
                        if (!this.isIcebergState(this.stateAt(pos.func_177968_d()))) {
                            ++openSides;
                        }
                        if (openSides < 3) continue;
                        this.states.put(pos, AIR);
                    }
                }
            }
        }

        private IBlockState stateAt(BlockPos pos) {
            IBlockState state = this.states.get(pos);
            if (state != null) {
                return state;
            }
            return pos.func_177956_o() <= 63 ? WATER : AIR;
        }

        private double signedDistanceCircle(int x, int z, int radius) {
            float offset = 10.0f * MathHelper.func_76131_a((float)this.random.nextFloat(), (float)0.2f, (float)0.8f) / (float)radius;
            return offset + (float)(x * x) + (float)(z * z) - (float)(radius * radius);
        }

        private static double signedDistanceEllipse(int x, int z, BlockPos localOrigin, int a, int c, double angle) {
            double translatedX = x - localOrigin.func_177958_n();
            double translatedZ = z - localOrigin.func_177952_p();
            double cos = Math.cos(angle);
            double sin = Math.sin(angle);
            return Math.pow((translatedX * cos - translatedZ * sin) / (double)a, 2.0) + Math.pow((translatedX * sin + translatedZ * cos) / (double)c, 2.0) - 1.0;
        }

        private int heightDependentRadiusRound(int y, int height, int width) {
            float scaleFactor = 3.5f - this.random.nextFloat();
            float scale = (1.0f - (float)Math.pow(y, 2.0) / ((float)height * scaleFactor)) * (float)width;
            if (height > 15 + this.random.nextInt(5)) {
                int adjustedY = y < 3 + this.random.nextInt(6) ? y / 2 : y;
                scale = (1.0f - (float)adjustedY / ((float)height * scaleFactor * 0.4f)) * (float)width;
            }
            return MathHelper.func_76123_f((float)(scale / 2.0f));
        }

        private static int heightDependentRadiusEllipse(int y, int height, int width) {
            float scale = (1.0f - (float)Math.pow(y, 2.0) / (float)height) * (float)width;
            return MathHelper.func_76123_f((float)(scale / 2.0f));
        }

        private int heightDependentRadiusSteep(int y, int height, int width) {
            float scaleFactor = 1.0f + this.random.nextFloat() / 2.0f;
            float scale = (1.0f - (float)y / ((float)height * scaleFactor)) * (float)width;
            return MathHelper.func_76123_f((float)(scale / 2.0f));
        }

        private static int getEllipseC(int y, int height, int shapeEllipseC) {
            int c = shapeEllipseC;
            if (y > 0 && height - y <= 3) {
                c -= 4 - (height - y);
            }
            return c;
        }

        private void apply(World world, int minX, int minZ, int maxX, int maxZ) {
            for (Map.Entry<BlockPos, IBlockState> entry : this.states.entrySet()) {
                IBlockState current;
                BlockPos pos = entry.getKey();
                if (pos.func_177958_n() < minX || pos.func_177958_n() > maxX || pos.func_177952_p() < minZ || pos.func_177952_p() > maxZ || !this.isReplaceable(current = world.func_180495_p(pos))) continue;
                IBlockState desired = entry.getValue();
                if (desired.func_177230_c() == Blocks.field_150433_aE && IcebergPlan.isWater(current)) {
                    desired = PACKED_ICE;
                }
                if (current == desired) continue;
                world.func_180501_a(pos, desired, 18);
            }
        }

        private boolean isReplaceable(IBlockState state) {
            Block block = state.func_177230_c();
            return block == Blocks.field_150350_a || block == Blocks.field_150433_aE || block == Blocks.field_150431_aC || block == Blocks.field_150432_aD || this.isIcebergState(state) || IcebergPlan.isWater(state);
        }

        private static boolean isWater(IBlockState state) {
            Block block = state.func_177230_c();
            return block == Blocks.field_150355_j || block == Blocks.field_150358_i;
        }

        private boolean isIcebergState(IBlockState state) {
            Block block = state.func_177230_c();
            return block == Blocks.field_150403_cj || block == Blocks.field_150433_aE || block == this.icebergState.func_177230_c();
        }
    }
}

