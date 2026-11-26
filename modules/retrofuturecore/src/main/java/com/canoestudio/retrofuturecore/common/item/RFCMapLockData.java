package com.canoestudio.retrofuturecore.common.item;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.World;
import net.minecraft.world.storage.MapData;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldSavedData;

public final class RFCMapLockData extends WorldSavedData {
    private static final String DATA_NAME = "rfc_locked_maps";
    private static final String STACK_LOCK_KEY = "RFCLockedMap";
    private static final Map<MapStorage, RFCMapLockData> CACHE = new WeakHashMap<>();
    private final Set<Integer> lockedMaps = new HashSet<>();

    public RFCMapLockData() {
        this(DATA_NAME);
    }

    public RFCMapLockData(String name) {
        super(name);
    }

    public static boolean isLocked(World world, MapData mapData) {
        if (world == null || world.isRemote || mapData == null) {
            return false;
        }
        int mapId = mapId(mapData.mapName);
        RFCMapLockData data = get(world);
        return mapId >= 0 && data != null && data.lockedMaps.contains(mapId);
    }

    public static boolean isLocked(World world, ItemStack stack, MapData mapData) {
        NBTTagCompound tag = stack.getTagCompound();
        if (tag != null && tag.getBoolean(STACK_LOCK_KEY)) {
            return true;
        }
        return isLocked(world, mapData);
    }

    public static boolean lockCopy(World world, ItemStack result) {
        if (world == null || world.isRemote || result.isEmpty()
                || !(result.getItem() instanceof ItemMap)) {
            return false;
        }
        MapData original = ((ItemMap) result.getItem()).getMapData(result, world);
        if (original == null) {
            return false;
        }
        int mapId = world.getUniqueDataId("map");
        MapData lockedCopy = new MapData("map_" + mapId);
        lockedCopy.readFromNBT(original.writeToNBT(new NBTTagCompound()).copy());
        lockedCopy.mapDecorations.putAll(original.mapDecorations);
        lockedCopy.markDirty();
        world.setData(lockedCopy.mapName, lockedCopy);
        result.setItemDamage(mapId);
        RFCMapLockData data = get(world);
        if (data != null && data.lockedMaps.add(mapId)) {
            data.markDirty();
        }
        NBTTagCompound stackTag = result.getTagCompound();
        if (stackTag == null) {
            stackTag = new NBTTagCompound();
        }
        stackTag.setBoolean(STACK_LOCK_KEY, true);
        result.setTagCompound(stackTag);
        return true;
    }

    public static boolean shouldSkipUpdate(World world, MapData mapData) {
        return isLocked(world, mapData);
    }

    private static synchronized RFCMapLockData get(World world) {
        MapStorage storage = world.getMapStorage();
        if (storage == null) {
            return null;
        }
        RFCMapLockData data = CACHE.get(storage);
        if (data == null) {
            data = (RFCMapLockData) storage.getOrLoadData(RFCMapLockData.class, DATA_NAME);
            if (data == null) {
                data = new RFCMapLockData();
                storage.setData(DATA_NAME, data);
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
        } catch (NumberFormatException ignored) {
            return -1;
        }
    }

    @Override
    public void readFromNBT(NBTTagCompound tag) {
        lockedMaps.clear();
        NBTTagList maps = tag.getTagList("maps", 3);
        for (int index = 0; index < maps.tagCount(); index++) {
            lockedMaps.add(maps.getIntAt(index));
        }
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound tag) {
        NBTTagList maps = new NBTTagList();
        for (int mapId : lockedMaps) {
            maps.appendTag(new NBTTagInt(mapId));
        }
        tag.setTag("maps", maps);
        return tag;
    }
}
