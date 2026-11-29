/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.nbt.NBTTagString
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 */
package xy177.farmersfuturedelight.common.world.biome;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiome;

public final class FFDVerticalBiomeData {
    public static final int CELL_SIZE = 4;
    public static final int CELLS_X = 4;
    public static final int CELLS_Z = 4;
    public static final int CELLS_Y = 96;
    public static final int ENTRY_COUNT = 1536;
    private final FFDVerticalBiome[] palette;
    private final String[] names;
    private final byte[] biomes;
    private final int[] wideBiomes;
    private Long zoomSeed;

    public FFDVerticalBiomeData(byte[] legacyBiomes) {
        this(FFDVerticalBiomeData.expand(legacyBiomes));
    }

    public FFDVerticalBiomeData(int[] entries) {
        int index;
        FFDVerticalBiomeData.checkLength(entries.length);
        LinkedHashMap<FFDVerticalBiome, Integer> indices = new LinkedHashMap<FFDVerticalBiome, Integer>();
        int[] cells = new int[entries.length];
        for (index = 0; index < entries.length; ++index) {
            FFDVerticalBiome biome = FFDVerticalBiome.byId(entries[index]);
            Integer paletteIndex = (Integer)indices.get(biome);
            if (paletteIndex == null) {
                paletteIndex = indices.size();
                indices.put(biome, paletteIndex);
            }
            cells[index] = paletteIndex;
        }
        this.palette = indices.keySet().toArray(new FFDVerticalBiome[0]);
        this.names = new String[this.palette.length];
        for (index = 0; index < this.names.length; ++index) {
            this.names[index] = this.palette[index] == FFDVerticalBiome.NONE ? "" : this.palette[index].registryName().toString();
        }
        this.biomes = this.palette.length <= 256 ? FFDVerticalBiomeData.compact(cells) : null;
        this.wideBiomes = (int[])(this.biomes == null ? cells : null);
    }

    private FFDVerticalBiomeData(String[] names, int[] cells) {
        this.names = names;
        this.palette = new FFDVerticalBiome[names.length];
        for (int index = 0; index < names.length; ++index) {
            this.palette[index] = names[index].isEmpty() ? FFDVerticalBiome.NONE : FFDVerticalBiome.byRegistryName(new ResourceLocation(names[index]));
        }
        this.biomes = names.length <= 256 ? FFDVerticalBiomeData.compact(cells) : null;
        this.wideBiomes = (int[])(this.biomes == null ? cells : null);
    }

    public FFDVerticalBiome get(BlockPos pos) {
        return this.get(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }

    public FFDVerticalBiome get(int blockX, int blockY, int blockZ) {
        if (blockY < -64 || blockY >= 320) {
            return FFDVerticalBiome.NONE;
        }
        int cellX = Math.floorMod(blockX, 16) / 4;
        int cellY = Math.floorDiv(blockY - -64, 4);
        int cellZ = Math.floorMod(blockZ, 16) / 4;
        return this.palette[this.cell(FFDVerticalBiomeData.index(cellX, cellY, cellZ))];
    }

    public byte[] toByteArray() {
        byte[] result = new byte[1536];
        for (int index = 0; index < result.length; ++index) {
            int id = this.palette[this.cell(index)].id();
            if (id > 255) {
                throw new IllegalStateException("Use paletted NBT for extended vertical biome IDs");
            }
            result[index] = (byte)id;
        }
        return result;
    }

    public boolean contains(FFDVerticalBiome biome) {
        for (FFDVerticalBiome entry : this.palette) {
            if (entry != biome) continue;
            return true;
        }
        return false;
    }

    public NBTTagCompound toNBT() {
        NBTTagCompound result = new NBTTagCompound();
        if (this.zoomSeed != null) {
            result.func_74772_a("ZoomSeed", this.zoomSeed.longValue());
        }
        NBTTagList entries = new NBTTagList();
        for (String name : this.names) {
            entries.func_74742_a((NBTBase)new NBTTagString(name));
        }
        result.func_74782_a("Palette", (NBTBase)entries);
        if (this.biomes != null) {
            result.func_74773_a("Cells", Arrays.copyOf(this.biomes, this.biomes.length));
        } else {
            result.func_74783_a("Cells", Arrays.copyOf(this.wideBiomes, this.wideBiomes.length));
        }
        return result;
    }

    public static FFDVerticalBiomeData fromNBT(NBTTagCompound data) {
        int[] cells;
        if (data == null || !data.func_150297_b("Palette", 9)) {
            throw new IllegalArgumentException("Missing vertical biome palette");
        }
        NBTTagList entries = data.func_150295_c("Palette", 8);
        if (entries.func_74745_c() < 1 || entries.func_74745_c() > 1536) {
            throw new IllegalArgumentException("Invalid vertical biome palette size");
        }
        String[] names = new String[entries.func_74745_c()];
        HashSet<String> unique = new HashSet<String>();
        for (int index = 0; index < names.length; ++index) {
            String name = entries.func_150307_f(index);
            if (name.length() > 256 || !unique.add(name)) {
                throw new IllegalArgumentException("Invalid vertical biome palette entry");
            }
            names[index] = name;
        }
        if (data.func_150297_b("Cells", 7)) {
            cells = FFDVerticalBiomeData.expand(data.func_74770_j("Cells"));
        } else if (data.func_150297_b("Cells", 11)) {
            cells = (int[])data.func_74759_k("Cells").clone();
            FFDVerticalBiomeData.checkLength(cells.length);
        } else {
            throw new IllegalArgumentException("Missing vertical biome cells");
        }
        for (Object cell : (String)cells) {
            if (cell >= 0 && cell < names.length) continue;
            throw new IllegalArgumentException("Vertical biome palette index out of range");
        }
        FFDVerticalBiomeData result = new FFDVerticalBiomeData(names, cells);
        if (data.func_150297_b("ZoomSeed", 4)) {
            result.zoomSeed = data.func_74763_f("ZoomSeed");
        }
        return result;
    }

    public void setZoomSeed(long seed) {
        this.zoomSeed = seed;
    }

    @Nullable
    public Long getZoomSeed() {
        return this.zoomSeed;
    }

    private int cell(int index) {
        return this.biomes == null ? this.wideBiomes[index] : this.biomes[index] & 0xFF;
    }

    private static int[] expand(byte[] values) {
        FFDVerticalBiomeData.checkLength(values.length);
        int[] result = new int[values.length];
        for (int index = 0; index < values.length; ++index) {
            result[index] = values[index] & 0xFF;
        }
        return result;
    }

    private static byte[] compact(int[] values) {
        byte[] result = new byte[values.length];
        for (int index = 0; index < values.length; ++index) {
            result[index] = (byte)values[index];
        }
        return result;
    }

    private static void checkLength(int length) {
        if (length != 1536) {
            throw new IllegalArgumentException("Expected 1536 vertical biome entries, got " + length);
        }
    }

    static int index(int cellX, int cellY, int cellZ) {
        return (cellY * 4 + cellZ) * 4 + cellX;
    }
}

