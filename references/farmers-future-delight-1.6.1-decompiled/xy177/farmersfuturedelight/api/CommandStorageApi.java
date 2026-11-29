/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.storage.MapStorage
 *  net.minecraft.world.storage.WorldSavedData
 */
package xy177.farmersfuturedelight.api;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldSavedData;

public final class CommandStorageApi {
    private static final String DATA_NAME = "ffd_command_storage";

    private CommandStorageApi() {
    }

    public static NBTTagCompound get(MinecraftServer server, ResourceLocation id) {
        return CommandStorageApi.getData(server.field_71305_c[0]).values.func_74775_l(id.toString()).func_74737_b();
    }

    public static void set(MinecraftServer server, ResourceLocation id, NBTTagCompound value) {
        StorageData data = CommandStorageApi.getData(server.field_71305_c[0]);
        data.values.func_74782_a(id.toString(), (NBTBase)value.func_74737_b());
        data.func_76185_a();
    }

    public static void merge(MinecraftServer server, ResourceLocation id, NBTTagCompound value) {
        NBTTagCompound current = CommandStorageApi.get(server, id);
        current.func_179237_a(value);
        CommandStorageApi.set(server, id, current);
    }

    public static boolean remove(MinecraftServer server, ResourceLocation id) {
        StorageData data = CommandStorageApi.getData(server.field_71305_c[0]);
        if (!data.values.func_74764_b(id.toString())) {
            return false;
        }
        data.values.func_82580_o(id.toString());
        data.func_76185_a();
        return true;
    }

    public static Set<String> getIds(MinecraftServer server) {
        return Collections.unmodifiableSet(new HashSet(CommandStorageApi.getData(server.field_71305_c[0]).values.func_150296_c()));
    }

    private static StorageData getData(WorldServer world) {
        MapStorage storage = world.getPerWorldStorage();
        StorageData data = (StorageData)storage.func_75742_a(StorageData.class, DATA_NAME);
        if (data == null) {
            data = new StorageData(DATA_NAME);
            storage.func_75745_a(DATA_NAME, (WorldSavedData)data);
        }
        return data;
    }

    public static final class StorageData
    extends WorldSavedData {
        private NBTTagCompound values = new NBTTagCompound();

        public StorageData(String name) {
            super(name);
        }

        public void func_76184_a(NBTTagCompound compound) {
            this.values = compound.func_74775_l("Values").func_74737_b();
        }

        public NBTTagCompound func_189551_b(NBTTagCompound compound) {
            compound.func_74782_a("Values", (NBTBase)this.values.func_74737_b());
            return compound;
        }
    }
}

