package com.canoestudio.retrofuturelushcave.terrain;

import com.canoestudio.retrofuturecore.compat.DynamicTrees;
import com.canoestudio.retrofuturelushcave.RetroFutureLushCave;
import com.canoestudio.retrofuturelushcave.lush.LushCaveGenerator;
import com.canoestudio.retrofuturelushcave.terrain.core.Decorator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;

import javax.annotation.Nullable;

final class DynamicTreesGate implements Decorator.TreeGate {

    private final World world;
    private final BiomeMap map;

    private DynamicTreesGate(World world, BiomeMap map) {
        this.world = world;
        this.map = map;
    }

    @Nullable
    static Decorator.TreeGate of(World world, BiomeMap map) {
        if (!DynamicTrees.loaded()) {
            return null;
        }
        RetroFutureLushCave.LOGGER.info("Dynamic Trees is installed: the 1.18 trees step aside in the biomes where it "
                + "grows its own.");
        return new DynamicTreesGate(world, map);
    }

    @Override
    public boolean allows(int cx, int cz, int kind) {
        if (kind != CACTUS) {
            return true;
        }
        // The chunk being generated is not in the world yet, so this is the biome provider's answer, the column's own.
        return !DynamicTrees.replacesCactus(this.world, new BlockPos((cx << 4) + 16, 0, (cz << 4) + 16));
    }

    private final java.util.Map<Long, java.util.List<Object[]>> handed = new java.util.concurrent.ConcurrentHashMap<>();
    private final java.util.Map<String, Boolean> species = new java.util.concurrent.ConcurrentHashMap<>();

    @Override
    public boolean hand(String name, int x, int y, int z) {
        if (!this.species.computeIfAbsent(name, DynamicTreesGate::installed)) {
            return false;
        }
        // Population of chunk (cx, cz) decorates the square from (cx * 16 + 8, cz * 16 + 8): the chunk whose
        // population covers this spot grows it, with every chunk the tree can reach in the world.
        long key = net.minecraft.util.math.ChunkPos.asLong((x - 8) >> 4, (z - 8) >> 4);
        this.handed.computeIfAbsent(key, k -> java.util.Collections.synchronizedList(new java.util.ArrayList<Object[]>()))
                .add(new Object[] {new BlockPos(x, y, z), name});
        return true;
    }

    @Override
    public boolean handRooted(String name, int x, int y, int z, int rootY) {
        if (!LushCaveGenerator.dynamicAzaleas(this.world)) {
            return false;
        }
        long key = net.minecraft.util.math.ChunkPos.asLong((x - 8) >> 4, (z - 8) >> 4);
        this.handed.computeIfAbsent(key, k -> java.util.Collections.synchronizedList(new java.util.ArrayList<Object[]>()))
                .add(new Object[] {new BlockPos(x, y, z), name, rootY});
        return true;
    }

    private static boolean installed(String name) {
        int colon = name.indexOf(':');
        // The species' tree family: the tall mangrove is a mangrove, the creaking pale oak a pale oak.
        String family = name.substring(colon + 1).replace("tall", "").replace("creaking", "");
        net.minecraft.block.Block branch = net.minecraftforge.fml.common.registry.ForgeRegistries.BLOCKS.getValue(
                new net.minecraft.util.ResourceLocation(name.substring(0, colon), family + "branch"));
        return branch != null && branch != net.minecraft.init.Blocks.AIR;
    }

    private final java.util.ArrayDeque<Object[]> waiting = new java.util.ArrayDeque<Object[]>();
    private boolean growing;

    void growHanded(int cx, int cz, java.util.Random random) {
        java.util.List<Object[]> trees = this.handed.remove(net.minecraft.util.math.ChunkPos.asLong(cx, cz));
        if (trees == null) {
            return;
        }
        synchronized (trees) {
            this.waiting.addAll(trees);
        }
        if (this.growing) {
            return;
        }
        this.growing = true;
        try {
            Object[] t;
            while ((t = this.waiting.poll()) != null) {
                BlockPos pos = (BlockPos) t[0];
                java.util.Random r = new java.util.Random(this.world.getSeed() ^ pos.toLong());
                if (t.length < 3) {
                    DynamicTrees.grow(this.world, pos, r, (String) t[1]);
                } else if (LushCaveGenerator.growDynamicAzalea(this.world, pos, r)) {
                    // A root system's tree grew: its rooted dirt down to the cave and hanging roots, inside the
                    // populating chunk's 32x32 window (the tree's spot is in its middle 16x16).
                    int minX = (((pos.getX() - 8) >> 4) << 4), minZ = (((pos.getZ() - 8) >> 4) << 4);
                    LushCaveGenerator.placeRoots(this.world, r, new BlockPos(pos.getX(), (Integer) t[2], pos.getZ()),
                            pos.getY(), minX, minZ);
                }
            }
        } finally {
            this.growing = false;
        }
    }

    @Override
    public boolean allowsAt(int x, int z, int biome, int kind) {
        if (kind != TREES && kind != CACTUS) {
            return true;
        }
        Biome legacy = this.map.biome(biome, x, z);
        return kind == TREES ? !DynamicTrees.replacesTrees(this.world, legacy) : !DynamicTrees.replacesCactus(this.world, legacy);
    }
}
