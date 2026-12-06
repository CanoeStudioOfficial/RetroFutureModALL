package com.canoestudio.retrofuturelushcave.height;

import com.canoestudio.retrofuturelushcave.RetroFutureLushCave;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.chunk.BlockStateContainer;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.NibbleArray;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import javax.annotation.Nullable;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

public final class IdsCompat {

    static final String MOD_ID = "jeid";

    private static final String[] CONTAINER = {"org.dimdev.jeid.ducks.INewBlockStateContainer", "org.dimdev.jeid.INewBlockStateContainer"};
    private static final String CHUNK = "org.dimdev.jeid.INewChunk";

    private static final Map<File, int[]> LOST = Collections.synchronizedMap(new WeakHashMap<File, int[]>());
    private static final Map<Chunk, byte[]> GENERATED = new WeakHashMap<Chunk, byte[]>();

    private static boolean present;
    private static boolean biomes;
    @Nullable
    private static String refusal;
    @Nullable
    private static Method getPalette;
    @Nullable
    private static Method setPalette;
    @Nullable
    private static Method setAdd2;
    @Nullable
    private static Method getBiomes;
    @Nullable
    private static Method setBiomes;

    private IdsCompat() {
    }

    public static boolean present() {
        return present;
    }

    static String version() {
        ModContainer mod = Loader.instance().getIndexedModList().get(MOD_ID);
        return mod == null ? "?" : mod.getName() + " " + mod.getVersion();
    }

    static void init() {
        if (!Loader.isModLoaded(MOD_ID)) {
            return;
        }
        String why = resolveBiomes();
        if (why == null) {
            biomes = true;
            net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(IdsCompat.class);
        } else {
            RetroFutureLushCave.LOGGER.warn("{} is installed and {}; the Caves & Cliffs generator's surface biomes are "
                    + "left to it.", version(), why);
        }
        why = resolvePalette();
        if (why == null) {
            present = true;
            why = roundTrip();
        }
        if (why != null) {
            present = false;
            refusal = version() + " is installed and " + why + "; blocks below y 0 and above y 255 would be lost when "
                    + "chunks save (made for Just Enough IDs 1.0.3-1.0.4 and Roughly Enough IDs 2.0-2.3)";
            return;
        }
        RetroFutureLushCave.LOGGER.info("{}: sections below y 0 and above y 255 save with its block palette.", version());
    }

    @Nullable
    static String refusal() {
        return refusal;
    }

    @Nullable
    private static String resolvePalette() {
        ClassLoader loader = IdsCompat.class.getClassLoader();
        Class<?> container = null;
        for (String name : CONTAINER) {
            try {
                container = Class.forName(name, false, loader);
                break;
            } catch (Throwable ignored) {
                // The other name.
            }
        }
        if (container == null) {
            return "its block palette interface (INewBlockStateContainer) was not found";
        }
        if (!container.isAssignableFrom(BlockStateContainer.class)) {
            return "its block palette mixin is not on BlockStateContainer";
        }
        try {
            getPalette = container.getMethod("getTemporaryPalette");
            setPalette = container.getMethod("setTemporaryPalette", int[].class);
        } catch (Throwable t) {
            return "its block palette methods were not found (" + t + ")";
        }
        try {
            setAdd2 = container.getMethod("setLegacyAdd2", NibbleArray.class);
        } catch (Throwable ignored) {
            setAdd2 = null;
        }
        return null;
    }

    @Nullable
    private static String resolveBiomes() {
        try {
            Class<?> chunk = Class.forName(CHUNK, false, IdsCompat.class.getClassLoader());
            if (!chunk.isAssignableFrom(Chunk.class)) {
                return "its biome mixin is not on Chunk";
            }
            getBiomes = chunk.getMethod("getIntBiomeArray");
            setBiomes = chunk.getMethod("setIntBiomeArray", int[].class);
        } catch (Throwable t) {
            return "its biome interface (INewChunk) was not found (" + t + ")";
        }
        return null;
    }

    @Nullable
    private static String roundTrip() {
        List<IBlockState> states = new ArrayList<IBlockState>();
        for (Block block : Block.REGISTRY) {
            for (IBlockState s : block.getBlockState().getValidStates()) {
                // Only states a save keeps as they are (not ones whose properties come from the neighbors).
                try {
                    if (block.getStateFromMeta(block.getMetaFromState(s)) == s) {
                        states.add(s);
                    }
                } catch (RuntimeException ignored) {
                    // A block whose meta mapping throws is left out.
                }
            }
        }
        if (states.size() < 2) {
            return "the block state registry is empty";
        }
        ExtendedBlockStorage section = new ExtendedBlockStorage(-64, true);
        for (int i = 0; i < 4096; i++) {
            IBlockState state = i % 7 == 0 ? Blocks.AIR.getDefaultState() : states.get((i * 31) % states.size());
            if (Block.BLOCK_STATE_IDS.get(state) < 0) {
                state = Blocks.STONE.getDefaultState();
            }
            section.set(i & 15, i >> 8 & 15, i >> 4 & 15, state);
        }
        try {
            NBTTagCompound tag = HeightHooks.writeSection(section, true);
            ExtendedBlockStorage back = HeightHooks.readSection(tag, -4, true);
            for (int i = 0; i < 4096; i++) {
                int x = i & 15, y = i >> 8 & 15, z = i >> 4 & 15;
                IBlockState expected = section.get(x, y, z);
                IBlockState got = back.get(x, y, z);
                if (expected != got) {
                    return "a section saved and read back came out different (" + expected + " became " + got + ")";
                }
            }
        } catch (Throwable t) {
            return "saving and reading a section failed (" + t + ")";
        }
        return null;
    }

    // ---------------------------------------------------------------------------------------------
    // Blocks
    // ---------------------------------------------------------------------------------------------

    static void writePalette(BlockStateContainer data, NBTTagCompound tag) {
        if (!present) {
            return;
        }
        try {
            int[] palette = (int[]) getPalette.invoke(data);
            if (palette != null) {
                tag.setIntArray("Palette", palette);
            }
        } catch (Throwable t) {
            throw new IllegalStateException("Roughly Enough IDs palette", t);
        }
    }

    static void readPalette(BlockStateContainer data, NBTTagCompound tag) {
        if (!present) {
            return;
        }
        try {
            setPalette.invoke(data, (Object) (tag.hasKey("Palette", 11) ? tag.getIntArray("Palette") : null));
            if (setAdd2 != null) {
                setAdd2.invoke(data, tag.hasKey("Add2", 7) ? new NibbleArray(tag.getByteArray("Add2")) : null);
            }
        } catch (Throwable t) {
            throw new IllegalStateException("Roughly Enough IDs palette", t);
        }
    }

    static boolean paletteLost(NBTTagCompound level, NBTTagCompound section) {
        if (!present || section.hasKey("Palette", 11)) {
            return false;
        }
        NBTTagList vanilla = level.getTagList("Sections", 10);
        for (int i = 0; i < vanilla.tagCount(); i++) {
            if (vanilla.getCompoundTagAt(i).hasKey("Palette", 11)) {
                return true;
            }
        }
        return false;
    }

    static void keepLost(Chunk chunk, NBTTagList sections) {
        try {
            File world = chunk.getWorld().getSaveHandler().getWorldDirectory();
            String dim = chunk.getWorld().provider.getSaveFolder();
            File dir = new File(dim == null ? world : new File(world, dim), RetroFutureLushCave.MOD_ID + "_lost_sections");
            File file = new File(dir, "c." + chunk.x + "." + chunk.z + ".dat");
            if (!file.exists()) {
                NBTTagCompound tag = new NBTTagCompound();
                tag.setInteger("x", chunk.x);
                tag.setInteger("z", chunk.z);
                tag.setTag(HeightHooks.SECTIONS, sections);
                HeightHooks.writeData(file, tag);
            }
            int[] count;
            synchronized (LOST) {
                count = LOST.get(dir);
                if (count == null) {
                    count = new int[1];
                    LOST.put(dir, count);
                }
            }
            if (count[0]++ == 0) {
                RetroFutureLushCave.LOGGER.warn("Extended height: chunk {}, {} has sections below y 0 or above y 255 "
                        + "that Caves & Cliffs 1.1.5 or older saved under {} without their block palette; their blocks "
                        + "cannot be read back, so they are left empty. Their data is kept in {} (one file per chunk; "
                        + "further chunks are not logged).", chunk.x, chunk.z, version(), dir);
            }
        } catch (Throwable t) {
            RetroFutureLushCave.LOGGER.error("Extended height: could not keep the unreadable sections of chunk {}, {}.",
                    chunk.x, chunk.z, t);
        }
    }

    // ---------------------------------------------------------------------------------------------
    // Biomes
    // ---------------------------------------------------------------------------------------------

    public static byte[] biomeBytes(Chunk chunk) {
        if (!biomes) {
            return chunk.getBiomeArray();
        }
        int[] ids = intBiomes(chunk);
        byte[] out = new byte[ids.length];
        for (int i = 0; i < ids.length; i++) {
            out[i] = (byte) (ids[i] < 0 ? 255 : ids[i]);
        }
        return out;
    }

    @Nullable
    public static byte[] biomeBytes(NBTTagCompound level) {
        if (level.hasKey("Biomes", 7)) {
            return level.getByteArray("Biomes");
        }
        if (level.hasKey("Biomes", 11)) {
            int[] ids = level.getIntArray("Biomes");
            byte[] out = new byte[ids.length];
            for (int i = 0; i < ids.length; i++) {
                out[i] = (byte) (ids[i] < 0 ? 255 : ids[i]);
            }
            return out;
        }
        return null;
    }

    public static int[] intBiomes(Chunk chunk) {
        if (!biomes) {
            byte[] bytes = chunk.getBiomeArray();
            int[] out = new int[bytes.length];
            for (int i = 0; i < bytes.length; i++) {
                out[i] = bytes[i] & 255;
            }
            return out;
        }
        try {
            return (int[]) getBiomes.invoke(chunk);
        } catch (Throwable t) {
            throw new IllegalStateException("Roughly Enough IDs biomes", t);
        }
    }

    public static void generated(Chunk chunk, byte[] ids) {
        if (!biomes) {
            return;
        }
        byte[] copy = ids.clone();
        setIntBiomes(chunk, copy);
        synchronized (GENERATED) {
            GENERATED.put(chunk, copy);
        }
    }

    private static void setIntBiomes(Chunk chunk, byte[] biomes) {
        int[] ids = new int[biomes.length];
        for (int i = 0; i < biomes.length; i++) {
            int id = biomes[i] & 255;
            ids[i] = id == 255 ? -1 : id;
        }
        try {
            setBiomes.invoke(chunk, (Object) ids);
        } catch (Throwable t) {
            throw new IllegalStateException("Roughly Enough IDs biomes", t);
        }
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onChunkLoad(ChunkEvent.Load event) {
        if (event.getWorld().isRemote) {
            return;
        }
        byte[] ids;
        synchronized (GENERATED) {
            if (GENERATED.isEmpty()) {
                return;
            }
            ids = GENERATED.remove(event.getChunk());
        }
        if (ids != null) {
            setIntBiomes(event.getChunk(), ids);
        }
    }
}
