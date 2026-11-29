/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldProviderHell
 *  net.minecraft.world.gen.ChunkGeneratorHell
 *  net.minecraft.world.gen.IChunkGenerator
 *  net.minecraft.world.storage.MapStorage
 *  net.minecraft.world.storage.WorldSavedData
 *  net.minecraftforge.fml.common.Loader
 */
package xy177.farmersfuturedelight.common.world.nether;

import java.io.File;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.world.WorldProviderHell;
import net.minecraft.world.gen.ChunkGeneratorHell;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraftforge.fml.common.Loader;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.world.nether.ChunkGeneratorNether;
import xy177.farmersfuturedelight.common.world.nether.NetherBiomeSource;

public final class NetherGeneration {
    public static final int MIN_Y = 0;
    public static final int BUILD_HEIGHT = 256;
    public static final int GENERATION_HEIGHT = 128;
    public static final int SEA_LEVEL = 32;
    private static final String DATA_NAME = "ffd_nether_generation";
    private static final String ENGINE = "modern_nether_v1";
    private static final long PLAYER_CHUNK_BUDGET_NANOS = 10000000L;
    private static final Map<World, NetherBiomeSource> SOURCES = Collections.synchronizedMap(new WeakHashMap());
    private static final Set<World> CLIENT_WORLDS = Collections.newSetFromMap(Collections.synchronizedMap(new WeakHashMap()));
    private static final Map<World, Long> PLAYER_DEADLINES = new WeakHashMap<World, Long>();

    private NetherGeneration() {
    }

    public static IChunkGenerator create(World world, boolean structures, long seed) {
        if (FFDConfig.modernNetherGenerationMode == FFDConfig.FeatureMode.DISABLED || world.field_73011_w.getClass() != WorldProviderHell.class || FFDConfig.modernNetherGenerationMode == FFDConfig.FeatureMode.AUTO && Loader.isModLoaded((String)"nether_api")) {
            return new ChunkGeneratorHell(world, structures, seed);
        }
        MapStorage storage = new MapStorage(world.func_72860_G());
        GenerationData data = (GenerationData)storage.func_75742_a(GenerationData.class, DATA_NAME);
        if (data == null) {
            data = new GenerationData(DATA_NAME);
            File region = new File(world.func_72860_G().func_75765_b(), "DIM-1/region");
            File[] existing = region.listFiles((directory, name) -> name.endsWith(".mca"));
            data.engine = existing == null || existing.length == 0 ? ENGINE : "legacy";
            storage.func_75745_a(DATA_NAME, (WorldSavedData)data);
            data.func_76185_a();
            storage.func_75744_a();
        }
        if (!ENGINE.equals(data.engine) && FFDConfig.modernNetherGenerationMode != FFDConfig.FeatureMode.ENABLED) {
            return new ChunkGeneratorHell(world, structures, seed);
        }
        if (!ENGINE.equals(data.engine)) {
            data.engine = ENGINE;
            data.func_76185_a();
            storage.func_75744_a();
        }
        NetherBiomeSource source = new NetherBiomeSource(seed);
        SOURCES.put(world, source);
        return new ChunkGeneratorNether(world, structures, seed, source);
    }

    public static boolean isModern(World world) {
        return world != null && (world.field_72995_K ? CLIENT_WORLDS.contains(world) : SOURCES.containsKey(world));
    }

    public static NetherBiomeSource source(World world) {
        return SOURCES.get(world);
    }

    public static void beginPlayerTick(World world) {
        if (world.field_73011_w.getDimension() == -1 && NetherGeneration.isModern(world)) {
            PLAYER_DEADLINES.put(world, System.nanoTime() + 10000000L);
        }
    }

    public static boolean canPreparePlayerChunk(World world) {
        if (world.field_73011_w.getDimension() != -1) {
            return true;
        }
        Long deadline = PLAYER_DEADLINES.get(world);
        return deadline == null || System.nanoTime() < deadline;
    }

    public static void activateClient(World world) {
        if (world.field_72995_K && world.field_73011_w.getDimension() == -1) {
            CLIENT_WORLDS.add(world);
        }
    }

    public static final class GenerationData
    extends WorldSavedData {
        private String engine;

        public GenerationData(String name) {
            super(name);
        }

        public void func_76184_a(NBTTagCompound data) {
            this.engine = data.func_74779_i("Engine");
        }

        public NBTTagCompound func_189551_b(NBTTagCompound data) {
            data.func_74778_a("Engine", this.engine);
            return data;
        }
    }
}

