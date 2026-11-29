/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.item.ItemMap
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagInt
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.world.World
 *  net.minecraft.world.storage.MapData
 *  net.minecraft.world.storage.MapStorage
 *  net.minecraft.world.storage.WorldSavedData
 */
package xy177.farmersfuturedelight.common.item;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.World;
import net.minecraft.world.storage.MapData;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldSavedData;

public final class FFDMapLockData
extends WorldSavedData {
    private static final String DATA_NAME = "ffd_locked_maps";
    private static final String STACK_LOCK_KEY = "FFDLockedMap";
    private static final Map<MapStorage, FFDMapLockData> CACHE = new WeakHashMap<MapStorage, FFDMapLockData>();
    private final Set<Integer> lockedMaps = new HashSet<Integer>();

    public FFDMapLockData() {
        this(DATA_NAME);
    }

    public FFDMapLockData(String name) {
        super(name);
    }

    public static boolean isLocked(World world, MapData mapData) {
        if (world == null || world.field_72995_K || mapData == null) {
            return false;
        }
        int mapId = FFDMapLockData.mapId(mapData.field_76190_i);
        FFDMapLockData data = FFDMapLockData.get(world);
        return mapId >= 0 && data != null && data.lockedMaps.contains(mapId);
    }

    public static boolean isLocked(World world, ItemStack stack, MapData mapData) {
        NBTTagCompound tag = stack.func_77978_p();
        if (tag != null && tag.func_74767_n(STACK_LOCK_KEY)) {
            return true;
        }
        return FFDMapLockData.isLocked(world, mapData);
    }

    public static boolean lockCopy(World world, ItemStack result) {
        NBTTagCompound stackTag;
        if (world == null || world.field_72995_K || result.func_190926_b() || !(result.func_77973_b() instanceof ItemMap)) {
            return false;
        }
        MapData original = ((ItemMap)result.func_77973_b()).func_77873_a(result, world);
        if (original == null) {
            return false;
        }
        int mapId = world.func_72841_b("map");
        MapData lockedCopy = new MapData("map_" + mapId);
        lockedCopy.func_76184_a(original.func_189551_b(new NBTTagCompound()).func_74737_b());
        lockedCopy.field_76203_h.clear();
        lockedCopy.field_76203_h.putAll(original.field_76203_h);
        lockedCopy.func_76185_a();
        world.func_72823_a(lockedCopy.field_76190_i, (WorldSavedData)lockedCopy);
        result.func_77964_b(mapId);
        FFDMapLockData data = FFDMapLockData.get(world);
        if (data != null && data.lockedMaps.add(mapId)) {
            data.func_76185_a();
        }
        if ((stackTag = result.func_77978_p()) == null) {
            stackTag = new NBTTagCompound();
        }
        stackTag.func_74757_a(STACK_LOCK_KEY, true);
        result.func_77982_d(stackTag);
        return true;
    }

    public static boolean shouldSkipUpdate(World world, MapData mapData) {
        return FFDMapLockData.isLocked(world, mapData);
    }

    private static synchronized FFDMapLockData get(World world) {
        MapStorage storage = world.func_175693_T();
        if (storage == null) {
            return null;
        }
        FFDMapLockData data = CACHE.get(storage);
        if (data == null) {
            data = (FFDMapLockData)storage.func_75742_a(FFDMapLockData.class, DATA_NAME);
            if (data == null) {
                data = new FFDMapLockData();
                storage.func_75745_a(DATA_NAME, (WorldSavedData)data);
            }
            CACHE.put(storage, data);
        }
        return data;
    }

    private static int mapId(String name) {
        if (name == null || !name.startsWith("map_")) {
            return -1;
        }
        try {
            return Integer.parseInt(name.substring(4));
        }
        catch (NumberFormatException ignored) {
            return -1;
        }
    }

    public void func_76184_a(NBTTagCompound tag) {
        this.lockedMaps.clear();
        NBTTagList maps = tag.func_150295_c("maps", 3);
        for (int index = 0; index < maps.func_74745_c(); ++index) {
            this.lockedMaps.add(maps.func_186858_c(index));
        }
    }

    public NBTTagCompound func_189551_b(NBTTagCompound tag) {
        NBTTagList maps = new NBTTagList();
        for (int mapId : this.lockedMaps) {
            maps.func_74742_a((NBTBase)new NBTTagInt(mapId));
        }
        tag.func_74782_a("maps", (NBTBase)maps);
        return tag;
    }
}

