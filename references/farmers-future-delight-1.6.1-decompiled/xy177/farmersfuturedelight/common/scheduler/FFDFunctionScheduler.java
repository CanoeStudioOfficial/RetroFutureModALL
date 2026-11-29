/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  net.minecraft.advancements.FunctionManager
 *  net.minecraft.command.FunctionObject
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.storage.MapStorage
 *  net.minecraft.world.storage.WorldSavedData
 *  net.minecraftforge.fml.common.FMLCommonHandler
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$ServerTickEvent
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.scheduler;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.File;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import net.minecraft.advancements.FunctionManager;
import net.minecraft.command.FunctionObject;
import net.minecraft.command.ICommandSender;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.common.FFDConfig;

public final class FFDFunctionScheduler
extends WorldSavedData {
    private static final String DATA_NAME = "ffd_scheduled_functions";
    private static final Logger LOGGER = LogManager.getLogger();
    private static final Comparator<ScheduledFunction> ENTRY_ORDER = Comparator.comparingLong(entry -> ScheduledFunction.access$200(entry)).thenComparingLong(entry -> ScheduledFunction.access$400(entry));
    private final Queue<ScheduledFunction> entries = new PriorityQueue<ScheduledFunction>(ENTRY_ORDER);
    private long nextSequence;

    public FFDFunctionScheduler(String name) {
        super(name);
    }

    public static long schedule(MinecraftServer server, String target, long delay, boolean replace) {
        WorldServer world = server.field_71305_c[0];
        FFDFunctionScheduler data = FFDFunctionScheduler.get(world);
        long dueTime = Math.addExact(world.func_82737_E(), delay);
        if (replace) {
            data.entries.removeIf(entry -> ((ScheduledFunction)entry).target.equals(target));
        } else if (data.entries.stream().anyMatch(entry -> ((ScheduledFunction)entry).target.equals(target) && ((ScheduledFunction)entry).dueTime == dueTime)) {
            return dueTime;
        }
        data.entries.add(new ScheduledFunction(target, dueTime, data.nextSequence++));
        data.func_76185_a();
        return dueTime;
    }

    public static int clear(MinecraftServer server, String target) {
        FFDFunctionScheduler data = FFDFunctionScheduler.get(server.field_71305_c[0]);
        int previousSize = data.entries.size();
        data.entries.removeIf(entry -> ((ScheduledFunction)entry).target.equals(target));
        int removed = previousSize - data.entries.size();
        if (removed > 0) {
            data.func_76185_a();
        }
        return removed;
    }

    public static boolean hasFunctionTag(MinecraftServer server, ResourceLocation tag) {
        return FFDFunctionScheduler.readTag(server.field_71305_c[0], tag, new HashSet<ResourceLocation>()) != null;
    }

    public static Set<String> getTargets(MinecraftServer server) {
        LinkedHashSet<String> targets = new LinkedHashSet<String>();
        for (ScheduledFunction entry : FFDFunctionScheduler.get((WorldServer)server.field_71305_c[0]).entries) {
            targets.add(entry.target);
        }
        return targets;
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.side.isClient()) {
            return;
        }
        MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server == null) {
            return;
        }
        WorldServer[] worlds = server.field_71305_c;
        if (worlds == null || worlds.length == 0 || worlds[0] == null) {
            return;
        }
        WorldServer world = worlds[0];
        FFDFunctionScheduler data = FFDFunctionScheduler.get(world);
        long currentTime = world.func_82737_E();
        while (!data.entries.isEmpty() && data.entries.peek().dueTime <= currentTime) {
            ScheduledFunction entry = data.entries.remove();
            data.func_76185_a();
            FFDFunctionScheduler.executeTarget(server, world, entry.target);
        }
    }

    public void func_76184_a(NBTTagCompound compound) {
        this.entries.clear();
        this.nextSequence = 0L;
        NBTTagList list = compound.func_150295_c("Entries", 10);
        for (int index = 0; index < list.func_74745_c(); ++index) {
            NBTTagCompound entry = list.func_150305_b(index);
            if (!entry.func_150297_b("Target", 8) || !entry.func_150297_b("DueTime", 4)) continue;
            this.entries.add(new ScheduledFunction(entry.func_74779_i("Target"), entry.func_74763_f("DueTime"), this.nextSequence++));
        }
    }

    public NBTTagCompound func_189551_b(NBTTagCompound compound) {
        NBTTagList list = new NBTTagList();
        ArrayList<ScheduledFunction> orderedEntries = new ArrayList<ScheduledFunction>(this.entries);
        Collections.sort(orderedEntries, ENTRY_ORDER);
        for (ScheduledFunction entry : orderedEntries) {
            NBTTagCompound serialized = new NBTTagCompound();
            serialized.func_74778_a("Target", entry.target);
            serialized.func_74772_a("DueTime", entry.dueTime);
            list.func_74742_a((NBTBase)serialized);
        }
        compound.func_74782_a("Entries", (NBTBase)list);
        return compound;
    }

    private static FFDFunctionScheduler get(WorldServer world) {
        MapStorage storage = world.getPerWorldStorage();
        FFDFunctionScheduler data = (FFDFunctionScheduler)storage.func_75742_a(FFDFunctionScheduler.class, DATA_NAME);
        if (data == null) {
            data = new FFDFunctionScheduler(DATA_NAME);
            storage.func_75745_a(DATA_NAME, (WorldSavedData)data);
        }
        return data;
    }

    private static void executeTarget(MinecraftServer server, WorldServer world, String target) {
        if (target.startsWith("#")) {
            ResourceLocation tag;
            try {
                tag = new ResourceLocation(target.substring(1));
            }
            catch (RuntimeException exception) {
                return;
            }
            HashSet<ResourceLocation> visited = new HashSet<ResourceLocation>();
            List<ResourceLocation> functions = FFDFunctionScheduler.readTag(world, tag, visited);
            if (functions == null) {
                LOGGER.warn("Skipping invalid scheduled function tag {}", (Object)tag);
                return;
            }
            for (ResourceLocation function : functions) {
                FFDFunctionScheduler.executeFunction(server.func_193030_aL(), server, target, function);
            }
            return;
        }
        try {
            FFDFunctionScheduler.executeFunction(server.func_193030_aL(), server, target, new ResourceLocation(target));
        }
        catch (RuntimeException exception) {
            LOGGER.warn("Skipping invalid scheduled function target {}", (Object)target, (Object)exception);
        }
    }

    private static void executeFunction(FunctionManager manager, MinecraftServer server, String name, ResourceLocation id) {
        FunctionObject function = manager.func_193058_a(id);
        if (function != null) {
            manager.func_194019_a(function, (ICommandSender)new ScheduledFunctionSender(server, name));
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static List<ResourceLocation> readTag(WorldServer world, ResourceLocation tag, Set<ResourceLocation> visited) {
        Throwable throwable;
        LinkedHashSet<ResourceLocation> functions = new LinkedHashSet<ResourceLocation>();
        if (!visited.add(tag)) {
            return null;
        }
        File file = FFDFunctionScheduler.getTagFile(world, tag);
        try {
            if (!FFDFunctionScheduler.isFunctionTagFile(world, tag)) {
                List<ResourceLocation> list = null;
                return list;
            }
            throwable = null;
            try (BufferedReader reader = Files.newBufferedReader(file.toPath(), StandardCharsets.UTF_8);){
                List<ResourceLocation> list;
                block72: {
                    JsonElement parsed = new JsonParser().parse((Reader)reader);
                    if (!parsed.isJsonObject()) {
                        List<ResourceLocation> list2 = null;
                        return list2;
                    }
                    JsonObject object = parsed.getAsJsonObject();
                    JsonElement valuesElement = object.get("values");
                    if (valuesElement == null || !valuesElement.isJsonArray()) {
                        List<ResourceLocation> list3 = null;
                        return list3;
                    }
                    JsonArray values = valuesElement.getAsJsonArray();
                    Iterator iterator = values.iterator();
                    while (iterator.hasNext()) {
                        ResourceLocation id;
                        boolean nestedTag;
                        String value;
                        JsonElement valueElement = (JsonElement)iterator.next();
                        boolean required = true;
                        if (valueElement.isJsonPrimitive() && valueElement.getAsJsonPrimitive().isString()) {
                            value = valueElement.getAsString();
                        } else {
                            if (!valueElement.isJsonObject()) {
                                List<ResourceLocation> member = null;
                                return member;
                            }
                            JsonObject member = valueElement.getAsJsonObject();
                            JsonElement idElement = member.get("id");
                            if (idElement == null || !idElement.isJsonPrimitive() || !idElement.getAsJsonPrimitive().isString()) {
                                list = null;
                                return list;
                            }
                            value = idElement.getAsString();
                            if (member.has("required")) {
                                JsonElement requirement = member.get("required");
                                if (!requirement.isJsonPrimitive() || !requirement.getAsJsonPrimitive().isBoolean()) {
                                    List<ResourceLocation> list4 = null;
                                    return list4;
                                }
                                required = requirement.getAsBoolean();
                            }
                        }
                        if (value.startsWith("?")) {
                            required = false;
                            value = value.substring(1);
                        }
                        if (nestedTag = value.startsWith("#")) {
                            value = value.substring(1);
                        }
                        try {
                            id = new ResourceLocation(value);
                        }
                        catch (RuntimeException exception) {
                            List<ResourceLocation> list5 = null;
                            if (reader != null) {
                                if (throwable != null) {
                                    try {
                                        ((Reader)reader).close();
                                    }
                                    catch (Throwable throwable2) {
                                        throwable.addSuppressed(throwable2);
                                    }
                                } else {
                                    ((Reader)reader).close();
                                }
                            }
                            visited.remove(tag);
                            return list5;
                        }
                        if (nestedTag) {
                            List<ResourceLocation> nested = FFDFunctionScheduler.readTag(world, id, visited);
                            if (nested != null) {
                                functions.addAll(nested);
                                continue;
                            }
                            if (!required) continue;
                            List<ResourceLocation> list6 = null;
                            return list6;
                        }
                        if (world.func_193037_A().func_193058_a(id) != null) {
                            functions.add(id);
                            continue;
                        }
                        if (!required) {
                            continue;
                        }
                        break block72;
                    }
                    return new ArrayList<ResourceLocation>(functions);
                }
                list = null;
                return list;
            }
            catch (Throwable throwable3) {
                throwable = throwable3;
                throw throwable3;
            }
        }
        catch (Exception exception) {
            LOGGER.warn("Unable to load scheduled function tag {}", (Object)tag, (Object)exception);
            throwable = null;
            return throwable;
        }
        finally {
            visited.remove(tag);
        }
    }

    private static File getTagFile(WorldServer world, ResourceLocation tag) {
        File root = new File(world.func_72860_G().func_75765_b(), "data");
        File modern = new File(root, tag.func_110624_b() + "/tags/function/" + tag.func_110623_a() + ".json");
        return modern.isFile() ? modern : new File(root, "tags/functions/" + tag.func_110624_b() + "/" + tag.func_110623_a() + ".json");
    }

    private static boolean isFunctionTagFile(WorldServer world, ResourceLocation tag) {
        File root = new File(world.func_72860_G().func_75765_b(), "data");
        File file = FFDFunctionScheduler.getTagFile(world, tag);
        try {
            return file.isFile() && file.getCanonicalPath().startsWith(root.getCanonicalPath() + File.separator);
        }
        catch (Exception exception) {
            return false;
        }
    }

    private static final class ScheduledFunctionSender
    implements ICommandSender {
        private final MinecraftServer server;
        private final String name;

        private ScheduledFunctionSender(MinecraftServer server, String name) {
            this.server = server;
            this.name = name;
        }

        public String func_70005_c_() {
            return this.name;
        }

        public boolean func_70003_b(int permissionLevel, String commandName) {
            return FFDConfig.canScheduledFunctionUseCommand(permissionLevel);
        }

        public World func_130014_f_() {
            return this.server.field_71305_c[0];
        }

        public MinecraftServer func_184102_h() {
            return this.server;
        }

        public BlockPos func_180425_c() {
            return BlockPos.field_177992_a;
        }

        public Vec3d func_174791_d() {
            return Vec3d.field_186680_a;
        }
    }

    private static final class ScheduledFunction {
        private final String target;
        private final long dueTime;
        private final long sequence;

        private ScheduledFunction(String target, long dueTime, long sequence) {
            this.target = target;
            this.dueTime = dueTime;
            this.sequence = sequence;
        }
    }
}

