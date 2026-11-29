/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.chunk.ChunkPrimer
 */
package xy177.farmersfuturedelight.common.world.nether;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.chunk.ChunkPrimer;

public final class NetherCarvers {
    private static final float[] SINE = NetherCarvers.sineTable();
    private final long seed;
    private final Map<Long, List<Path>> plans = new LinkedHashMap<Long, List<Path>>(512, 0.75f, true){

        @Override
        protected boolean removeEldestEntry(Map.Entry<Long, List<Path>> eldest) {
            return this.size() > 512;
        }
    };

    public NetherCarvers(long seed) {
        this.seed = seed;
    }

    public void apply(ChunkPrimer primer, int chunkX, int chunkZ) {
        BitSet mask = this.mask(chunkX, chunkZ);
        int index = mask.nextSetBit(0);
        while (index >= 0) {
            int localX = index & 0xF;
            int blockY = index >> 8;
            int localZ = index >> 4 & 0xF;
            if (primer.func_177856_a(localX, blockY, localZ).func_177230_c() != Blocks.field_150357_h) {
                primer.func_177855_a(localX, blockY, localZ, (blockY < 32 ? Blocks.field_150353_l : Blocks.field_150350_a).func_176223_P());
            }
            index = mask.nextSetBit(index + 1);
        }
    }

    public BitSet mask(int chunkX, int chunkZ) {
        BitSet mask = new BitSet(32768);
        for (int offsetX = -8; offsetX <= 8; ++offsetX) {
            for (int offsetZ = -8; offsetZ <= 8; ++offsetZ) {
                for (Path path : this.source(chunkX + offsetX, chunkZ + offsetZ)) {
                    path.apply(mask, chunkX, chunkZ);
                }
            }
        }
        return mask;
    }

    private List<Path> source(int sourceX, int sourceZ) {
        long key = (long)sourceX & 0xFFFFFFFFL | (long)sourceZ << 32;
        List<Path> cached = this.plans.get(key);
        if (cached != null) {
            return cached;
        }
        ArrayList<Path> paths = new ArrayList<Path>();
        Random random = new Random(this.seed);
        long first = random.nextLong();
        long second = random.nextLong();
        random.setSeed((long)sourceX * first ^ (long)sourceZ * second ^ this.seed);
        if (random.nextFloat() <= 0.2f) {
            int count = random.nextInt(random.nextInt(random.nextInt(10) + 1) + 1);
            for (int cave = 0; cave < count; ++cave) {
                double blockX = sourceX * 16 + random.nextInt(16);
                double blockY = random.nextInt(127);
                double blockZ = sourceZ * 16 + random.nextInt(16);
                int tunnels = 1;
                if (random.nextInt(4) == 0) {
                    float thickness = 1.0f + random.nextFloat() * 6.0f;
                    double radius = 1.5 + (double)(NetherCarvers.sin(1.5707963705062866) * thickness);
                    Path room = new Path();
                    room.shapes.add(new Shape(blockX + 1.0, blockY, blockZ, radius, radius * 0.5, -1, 0, 0.0f, true));
                    paths.add(room);
                    tunnels += random.nextInt(4);
                }
                for (int tunnel = 0; tunnel < tunnels; ++tunnel) {
                    float yaw = random.nextFloat() * ((float)Math.PI * 2);
                    float pitch = (random.nextFloat() - 0.5f) / 4.0f;
                    float thickness = random.nextFloat() * 4.0f + random.nextFloat() * 2.0f;
                    int distance = 112 - random.nextInt(28);
                    paths.add(NetherCarvers.tunnel(random.nextLong(), blockX, blockY, blockZ, thickness, yaw, pitch, 0, distance, 5.0));
                }
            }
        }
        this.plans.put(key, paths);
        return paths;
    }

    private static Path tunnel(long tunnelSeed, double blockX, double blockY, double blockZ, float thickness, float yaw, float pitch, int step, int distance, double scaleY) {
        Random random = new Random(tunnelSeed);
        int split = random.nextInt(distance / 2) + distance / 4;
        boolean steep = random.nextInt(6) == 0;
        float deltaPitch = 0.0f;
        float deltaYaw = 0.0f;
        Path path = new Path();
        for (int current = step; current < distance; ++current) {
            double radius = 1.5 + (double)(NetherCarvers.sin((float)Math.PI * (float)current / (float)distance) * thickness);
            blockX += (double)(NetherCarvers.cos(yaw) * NetherCarvers.cos(pitch));
            blockY += (double)NetherCarvers.sin(pitch);
            blockZ += (double)(NetherCarvers.sin(yaw) * NetherCarvers.cos(pitch));
            pitch *= steep ? 0.92f : 0.7f;
            pitch += deltaPitch * 0.1f;
            yaw += deltaYaw * 0.1f;
            deltaPitch *= 0.9f;
            deltaYaw *= 0.75f;
            deltaPitch += (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 2.0f;
            deltaYaw += (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 4.0f;
            if (current == split && thickness > 1.0f) {
                path.children.add(NetherCarvers.tunnel(random.nextLong(), blockX, blockY, blockZ, random.nextFloat() * 0.5f + 0.5f, yaw - 1.5707964f, pitch / 3.0f, current, distance, 1.0));
                path.children.add(NetherCarvers.tunnel(random.nextLong(), blockX, blockY, blockZ, random.nextFloat() * 0.5f + 0.5f, yaw + 1.5707964f, pitch / 3.0f, current, distance, 1.0));
                return path;
            }
            if (random.nextInt(4) == 0) continue;
            path.shapes.add(new Shape(blockX, blockY, blockZ, radius, radius * scaleY, current, distance, thickness, false));
        }
        return path;
    }

    private static float[] sineTable() {
        float[] values = new float[65536];
        for (int index = 0; index < values.length; ++index) {
            values[index] = (float)Math.sin((double)index / 10430.378350470453);
        }
        return values;
    }

    private static float sin(double value) {
        return SINE[(int)((long)(value * 10430.378350470453) & 0xFFFFL)];
    }

    private static float cos(double value) {
        return SINE[(int)((long)(value * 10430.378350470453 + 16384.0) & 0xFFFFL)];
    }

    private static final class Shape {
        private final double blockX;
        private final double blockY;
        private final double blockZ;
        private final double radius;
        private final double radiusY;
        private final int step;
        private final int distance;
        private final float thickness;
        private final boolean room;

        private Shape(double blockX, double blockY, double blockZ, double radius, double radiusY, int step, int distance, float thickness, boolean room) {
            this.blockX = blockX;
            this.blockY = blockY;
            this.blockZ = blockZ;
            this.radius = radius;
            this.radiusY = radiusY;
            this.step = step;
            this.distance = distance;
            this.thickness = thickness;
            this.room = room;
        }

        private boolean canReach(int chunkX, int chunkZ) {
            double deltaX = this.blockX - (double)(chunkX * 16 + 8);
            double deltaZ = this.blockZ - (double)(chunkZ * 16 + 8);
            double remaining = this.distance - this.step;
            double limit = this.thickness + 2.0f + 16.0f;
            return deltaX * deltaX + deltaZ * deltaZ - remaining * remaining <= limit * limit;
        }

        private void apply(BitSet mask, int chunkX, int chunkZ) {
            double margin = 16.0 + this.radius * 2.0;
            if (Math.abs(this.blockX - (double)(chunkX * 16 + 8)) > margin || Math.abs(this.blockZ - (double)(chunkZ * 16 + 8)) > margin) {
                return;
            }
            int minX = Math.max(0, MathHelper.func_76128_c((double)(this.blockX - this.radius)) - chunkX * 16 - 1);
            int maxX = Math.min(15, MathHelper.func_76128_c((double)(this.blockX + this.radius)) - chunkX * 16);
            int minZ = Math.max(0, MathHelper.func_76128_c((double)(this.blockZ - this.radius)) - chunkZ * 16 - 1);
            int maxZ = Math.min(15, MathHelper.func_76128_c((double)(this.blockZ + this.radius)) - chunkZ * 16);
            int minY = Math.max(1, MathHelper.func_76128_c((double)(this.blockY - this.radiusY)) - 1);
            int maxY = Math.min(120, MathHelper.func_76128_c((double)(this.blockY + this.radiusY)) + 1);
            for (int localX = minX; localX <= maxX; ++localX) {
                double normalizedX = ((double)(chunkX * 16 + localX) + 0.5 - this.blockX) / this.radius;
                for (int localZ = minZ; localZ <= maxZ; ++localZ) {
                    double normalizedZ = ((double)(chunkZ * 16 + localZ) + 0.5 - this.blockZ) / this.radius;
                    if (normalizedX * normalizedX + normalizedZ * normalizedZ >= 1.0) continue;
                    for (int worldY = maxY; worldY > minY; --worldY) {
                        double normalizedY = ((double)worldY - 0.5 - this.blockY) / this.radiusY;
                        if (!(normalizedY > (double)-0.7f) || !(normalizedX * normalizedX + normalizedY * normalizedY + normalizedZ * normalizedZ < 1.0)) continue;
                        mask.set(worldY * 256 + localZ * 16 + localX);
                    }
                }
            }
        }
    }

    private static final class Path {
        private final List<Shape> shapes = new ArrayList<Shape>();
        private final List<Path> children = new ArrayList<Path>(2);

        private Path() {
        }

        private void apply(BitSet mask, int chunkX, int chunkZ) {
            for (Shape shape : this.shapes) {
                if (!shape.room && !shape.canReach(chunkX, chunkZ)) {
                    return;
                }
                shape.apply(mask, chunkX, chunkZ);
            }
            for (Path child : this.children) {
                child.apply(mask, chunkX, chunkZ);
            }
        }
    }
}

