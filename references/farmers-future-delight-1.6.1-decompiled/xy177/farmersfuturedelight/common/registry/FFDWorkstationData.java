/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.storage.MapStorage
 *  net.minecraft.world.storage.WorldSavedData
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldSavedData;

public final class FFDWorkstationData
extends WorldSavedData {
    private static final String DATA_NAME = "farmers_future_delight_workstations";
    private final Map<BlockPos, UUID> claims = new HashMap<BlockPos, UUID>();
    private final Map<BlockPos, Set<BlockPos>> sections = new HashMap<BlockPos, Set<BlockPos>>();

    public FFDWorkstationData(String name) {
        super(name);
    }

    public static FFDWorkstationData get(WorldServer world) {
        return FFDWorkstationData.get(world, DATA_NAME);
    }

    public static FFDWorkstationData getHomes(WorldServer world) {
        return FFDWorkstationData.get(world, "farmers_future_delight_villager_homes");
    }

    private static FFDWorkstationData get(WorldServer world, String name) {
        MapStorage storage = world.getPerWorldStorage();
        FFDWorkstationData data = (FFDWorkstationData)storage.func_75742_a(FFDWorkstationData.class, name);
        if (data == null) {
            data = new FFDWorkstationData(name);
            storage.func_75745_a(name, (WorldSavedData)data);
        }
        return data;
    }

    public synchronized boolean isClaimedByOther(BlockPos position, UUID villager) {
        UUID owner = this.claims.get(position);
        return owner != null && !owner.equals(villager);
    }

    public synchronized boolean isClaimed(BlockPos position) {
        return this.claims.containsKey(position);
    }

    public synchronized List<BlockPos> getClaimedPositions(BlockPos origin, int sectionRadius) {
        if (sectionRadius < 0 || sectionRadius > 6) {
            throw new IllegalArgumentException("Section radius must be between zero and six");
        }
        ArrayList<BlockPos> positions = new ArrayList<BlockPos>();
        BlockPos center = FFDWorkstationData.section(origin);
        for (int offsetX = -sectionRadius; offsetX <= sectionRadius; ++offsetX) {
            for (int offsetY = -sectionRadius; offsetY <= sectionRadius; ++offsetY) {
                for (int offsetZ = -sectionRadius; offsetZ <= sectionRadius; ++offsetZ) {
                    Set<BlockPos> entries = this.sections.get(center.func_177982_a(offsetX, offsetY, offsetZ));
                    if (entries == null) continue;
                    positions.addAll(entries);
                }
            }
        }
        return positions;
    }

    private static BlockPos section(BlockPos position) {
        return new BlockPos(position.func_177958_n() >> 4, position.func_177956_o() >> 4, position.func_177952_p() >> 4);
    }

    private void index(BlockPos position) {
        this.sections.computeIfAbsent(FFDWorkstationData.section(position), ignored -> new HashSet()).add(position);
    }

    private void unindex(BlockPos position) {
        BlockPos section = FFDWorkstationData.section(position);
        Set<BlockPos> entries = this.sections.get(section);
        if (entries == null) {
            return;
        }
        entries.remove(position);
        if (entries.isEmpty()) {
            this.sections.remove(section);
        }
    }

    public synchronized boolean claim(BlockPos position, UUID villager) {
        BlockPos immutablePosition = position.func_185334_h();
        UUID owner = this.claims.get(immutablePosition);
        if (owner != null && !owner.equals(villager)) {
            return false;
        }
        if (owner == null) {
            this.claims.put(immutablePosition, villager);
            this.index(immutablePosition);
            this.func_76185_a();
        }
        return true;
    }

    public synchronized void release(BlockPos position, UUID villager) {
        UUID owner = this.claims.get(position);
        if (villager.equals(owner)) {
            this.claims.remove(position);
            this.unindex(position);
            this.func_76185_a();
        }
    }

    public synchronized void releaseAt(BlockPos position) {
        if (this.claims.remove(position) != null) {
            this.unindex(position);
            this.func_76185_a();
        }
    }

    public synchronized void func_76184_a(NBTTagCompound compound) {
        this.claims.clear();
        this.sections.clear();
        NBTTagList savedClaims = compound.func_150295_c("Claims", 10);
        for (int index = 0; index < savedClaims.func_74745_c(); ++index) {
            NBTTagCompound entry = savedClaims.func_150305_b(index);
            try {
                BlockPos position = new BlockPos(entry.func_74762_e("X"), entry.func_74762_e("Y"), entry.func_74762_e("Z"));
                UUID owner = new UUID(entry.func_74763_f("Most"), entry.func_74763_f("Least"));
                this.claims.put(position, owner);
                this.index(position);
                continue;
            }
            catch (RuntimeException runtimeException) {
                // empty catch block
            }
        }
    }

    public synchronized NBTTagCompound func_189551_b(NBTTagCompound compound) {
        NBTTagList savedClaims = new NBTTagList();
        for (Map.Entry<BlockPos, UUID> claim : this.claims.entrySet()) {
            NBTTagCompound entry = new NBTTagCompound();
            BlockPos position = claim.getKey();
            UUID owner = claim.getValue();
            entry.func_74768_a("X", position.func_177958_n());
            entry.func_74768_a("Y", position.func_177956_o());
            entry.func_74768_a("Z", position.func_177952_p());
            entry.func_74772_a("Most", owner.getMostSignificantBits());
            entry.func_74772_a("Least", owner.getLeastSignificantBits());
            savedClaims.func_74742_a((NBTBase)entry);
        }
        compound.func_74782_a("Claims", (NBTBase)savedClaims);
        return compound;
    }
}

