/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.nbt.NBTTagLong
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.world.World
 *  net.minecraft.world.gen.structure.StructureStart
 *  net.minecraft.world.storage.MapStorage
 *  net.minecraft.world.storage.WorldSavedData
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureStart;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldSavedData;

public final class FFDStructureMapReferences
extends WorldSavedData {
    private static final String DATA_NAME = "ffd_structure_map_references";
    private final Map<String, Set<Long>> references = new HashMap<String, Set<Long>>();

    public FFDStructureMapReferences() {
        this(DATA_NAME);
    }

    public FFDStructureMapReferences(String name) {
        super(name);
    }

    static FFDStructureMapReferences get(World world) {
        MapStorage storage = world.getPerWorldStorage();
        FFDStructureMapReferences data = (FFDStructureMapReferences)storage.func_75742_a(FFDStructureMapReferences.class, DATA_NAME);
        if (data == null) {
            data = new FFDStructureMapReferences();
            storage.func_75745_a(DATA_NAME, (WorldSavedData)data);
        }
        return data;
    }

    boolean contains(String structure, int chunkX, int chunkZ) {
        Set<Long> claimed = this.references.get(structure);
        return claimed != null && claimed.contains(ChunkPos.func_77272_a((int)chunkX, (int)chunkZ));
    }

    void claim(String structure, StructureStart start) {
        if (this.references.computeIfAbsent(structure, ignored -> new HashSet()).add(ChunkPos.func_77272_a((int)start.func_143019_e(), (int)start.func_143018_f()))) {
            this.func_76185_a();
        }
    }

    public void func_76184_a(NBTTagCompound tag) {
        this.references.clear();
        for (String name : tag.func_150296_c()) {
            HashSet<Long> claimed = new HashSet<Long>();
            NBTTagList positions = tag.func_150295_c(name, 4);
            for (int index = 0; index < positions.func_74745_c(); ++index) {
                claimed.add(((NBTTagLong)positions.func_179238_g(index)).func_150291_c());
            }
            this.references.put(name, claimed);
        }
    }

    public NBTTagCompound func_189551_b(NBTTagCompound tag) {
        for (Map.Entry<String, Set<Long>> entry : this.references.entrySet()) {
            NBTTagList positions = new NBTTagList();
            for (long position : entry.getValue()) {
                positions.func_74742_a((NBTBase)new NBTTagLong(position));
            }
            tag.func_74782_a(entry.getKey(), (NBTBase)positions);
        }
        return tag;
    }
}

