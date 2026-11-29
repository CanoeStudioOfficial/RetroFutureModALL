/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  javax.annotation.Nullable
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EnumCreatureType
 *  net.minecraft.nbt.JsonToNBT
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.biome.Biome$SpawnListEntry
 *  net.minecraftforge.fml.common.registry.EntityEntry
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.raid;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.raid.FFDPatrolSpawner;
import xy177.farmersfuturedelight.common.registry.FFDEntities;

public final class RaiderSpawnConfiguration {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Raider Spawning");
    private static Path directory;
    private static Patrol patrol;
    private static Map<EnumCreatureType, List<Biome.SpawnListEntry>> outpost;

    private RaiderSpawnConfiguration() {
    }

    public static void configure(File configDirectory) {
        directory = configDirectory.toPath().resolve("farmers_future_delight").resolve("spawning");
        for (String name : Arrays.asList("patrols.json", "pillager_outpost.json")) {
            try {
                Files.createDirectories(directory, new FileAttribute[0]);
                Path file = directory.resolve(name);
                if (Files.exists(file, new LinkOption[0])) continue;
                InputStream input = RaiderSpawnConfiguration.resource(name);
                Throwable throwable = null;
                try {
                    Files.copy(input, file, new CopyOption[0]);
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                    throw throwable2;
                }
                finally {
                    if (input == null) continue;
                    if (throwable != null) {
                        try {
                            input.close();
                        }
                        catch (Throwable throwable3) {
                            throwable.addSuppressed(throwable3);
                        }
                        continue;
                    }
                    input.close();
                }
            }
            catch (IOException | SecurityException exception) {
                LOGGER.error("Could not create spawning configuration {}", (Object)name, (Object)exception);
            }
        }
    }

    public static void load() {
        patrol = RaiderSpawnConfiguration.loadPatrol(RaiderSpawnConfiguration.read("patrols.json"));
        outpost = RaiderSpawnConfiguration.loadOutpost(RaiderSpawnConfiguration.read("pillager_outpost.json"));
        FFDPatrolSpawner.clearDelays();
    }

    public static Patrol patrol() {
        return patrol;
    }

    @Nullable
    public static List<Biome.SpawnListEntry> outpostSpawns(EnumCreatureType type) {
        return outpost.get(type);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static JsonObject read(String name) {
        if (directory == null) return RaiderSpawnConfiguration.defaults(name);
        if (!Files.exists(directory.resolve(name), new LinkOption[0])) return RaiderSpawnConfiguration.defaults(name);
        Path file = directory.resolve(name);
        try {
            if (Files.size(file) > 0x100000L) {
                throw new IllegalArgumentException("JSON exceeds 1 MiB");
            }
            try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8);){
                JsonObject jsonObject = new JsonParser().parse((Reader)reader).getAsJsonObject();
                return jsonObject;
            }
        }
        catch (IOException | RuntimeException exception) {
            LOGGER.error("Invalid spawning configuration {}; using defaults", (Object)file, (Object)exception);
        }
        return RaiderSpawnConfiguration.defaults(name);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static JsonObject defaults(String name) {
        try (InputStreamReader reader = new InputStreamReader(RaiderSpawnConfiguration.resource(name), StandardCharsets.UTF_8);){
            JsonObject jsonObject = new JsonParser().parse((Reader)reader).getAsJsonObject();
            return jsonObject;
        }
        catch (IOException exception) {
            throw new IllegalStateException("Missing default spawning configuration " + name, exception);
        }
    }

    private static InputStream resource(String name) throws IOException {
        InputStream input = RaiderSpawnConfiguration.class.getResourceAsStream("/assets/farmers_future_delight/spawning/" + name);
        if (input == null) {
            throw new IOException("Missing spawning resource " + name);
        }
        return input;
    }

    private static Patrol loadPatrol(JsonObject json) {
        try {
            Patrol result = new Patrol();
            result.enabled = RaiderSpawnConfiguration.bool(json, "enabled", result.enabled);
            result.intervalMin = RaiderSpawnConfiguration.integer(json, "intervalMinTicks", result.intervalMin, 1, 0x7FFFFFFE);
            result.intervalMax = RaiderSpawnConfiguration.integer(json, "intervalMaxTicks", Math.max(result.intervalMin, result.intervalMax), result.intervalMin, 0x7FFFFFFE);
            result.chance = RaiderSpawnConfiguration.decimal(json, "spawnChance", result.chance, 0.0, 1.0);
            long l = result.minimumWorldTime = json.has("minimumWorldTime") ? json.get("minimumWorldTime").getAsBigDecimal().longValueExact() : result.minimumWorldTime;
            if (result.minimumWorldTime < 0L) {
                throw new IllegalArgumentException("minimumWorldTime must be nonnegative");
            }
            result.daytimeOnly = RaiderSpawnConfiguration.bool(json, "daytimeOnly", result.daytimeOnly);
            result.villageDistance = RaiderSpawnConfiguration.integer(json, "villageAvoidanceSections", result.villageDistance, -1, 6);
            result.offsetMin = RaiderSpawnConfiguration.integer(json, "playerOffsetMin", result.offsetMin, 0, 1024);
            result.offsetMax = RaiderSpawnConfiguration.integer(json, "playerOffsetMax", Math.max(result.offsetMin, result.offsetMax), result.offsetMin, 1024);
            result.memberSpread = RaiderSpawnConfiguration.integer(json, "memberSpread", result.memberSpread, 0, 64);
            result.loadedAreaRadius = RaiderSpawnConfiguration.integer(json, "loadedAreaRadius", result.loadedAreaRadius, 0, 64);
            result.maxBlockLight = RaiderSpawnConfiguration.integer(json, "maximumBlockLight", result.maxBlockLight, 0, 15);
            if (json.has("dimensions")) {
                result.dimensions.clear();
                for (JsonElement element : json.getAsJsonArray("dimensions")) {
                    result.dimensions.add(element.getAsBigDecimal().intValueExact());
                }
            }
            if (json.has("excludedBiomes")) {
                result.excludedBiomes.clear();
                for (JsonElement element : json.getAsJsonArray("excludedBiomes")) {
                    result.excludedBiomes.add(new ResourceLocation(element.getAsString()));
                }
            }
            JsonElement members = json.has("members") ? json.get("members") : RaiderSpawnConfiguration.defaults("patrols.json").get("members");
            int index = 0;
            for (JsonElement element : members.getAsJsonArray()) {
                try {
                    JsonObject entry = element.getAsJsonObject();
                    String name = entry.get("entity").getAsString();
                    EntityEntry entity = RaiderSpawnConfiguration.resolveEntity(name, true);
                    if (entity == null) {
                        ++index;
                        continue;
                    }
                    int min = RaiderSpawnConfiguration.integer(entry, "minCount", 1, 0, 1024);
                    int max = RaiderSpawnConfiguration.integer(entry, "maxCount", min, min, 1024);
                    boolean difficulty = RaiderSpawnConfiguration.bool(entry, "addLocalDifficulty", false);
                    boolean leader = RaiderSpawnConfiguration.bool(entry, "leader", false);
                    NBTTagCompound nbt = entry.has("nbt") ? JsonToNBT.func_180713_a((String)entry.get("nbt").getAsString()) : new NBTTagCompound();
                    result.members.add(new Member(entity, min, max, difficulty, leader, nbt));
                }
                catch (Exception exception) {
                    LOGGER.warn("Skipping invalid patrol member at index {}", (Object)index, (Object)exception);
                }
                ++index;
            }
            return result;
        }
        catch (RuntimeException exception) {
            LOGGER.error("Invalid patrol settings; using defaults", (Throwable)exception);
            if (json.equals((Object)RaiderSpawnConfiguration.defaults("patrols.json"))) {
                throw exception;
            }
            return RaiderSpawnConfiguration.loadPatrol(RaiderSpawnConfiguration.defaults("patrols.json"));
        }
    }

    private static Map<EnumCreatureType, List<Biome.SpawnListEntry>> loadOutpost(JsonObject json) {
        EnumMap result = new EnumMap(EnumCreatureType.class);
        try {
            for (Map.Entry category : json.getAsJsonObject("spawnLists").entrySet()) {
                EnumCreatureType type;
                try {
                    type = EnumCreatureType.valueOf((String)((String)category.getKey()).toUpperCase(Locale.ROOT));
                }
                catch (IllegalArgumentException exception) {
                    LOGGER.warn("Skipping unknown outpost spawn category {}", category.getKey());
                    continue;
                }
                ArrayList<Biome.SpawnListEntry> entries = new ArrayList<Biome.SpawnListEntry>();
                long weight = 0L;
                int index = 0;
                for (JsonElement element : ((JsonElement)category.getValue()).getAsJsonArray()) {
                    try {
                        JsonObject entry = element.getAsJsonObject();
                        EntityEntry entity = RaiderSpawnConfiguration.resolveEntity(entry.get("entity").getAsString(), false);
                        if (entity == null) {
                            ++index;
                            continue;
                        }
                        int entryWeight = RaiderSpawnConfiguration.integer(entry, "weight", 1, 1, Integer.MAX_VALUE);
                        if (weight + (long)entryWeight > Integer.MAX_VALUE) {
                            throw new IllegalArgumentException("Total spawn weight exceeds Integer.MAX_VALUE");
                        }
                        int min = RaiderSpawnConfiguration.integer(entry, "minCount", 1, 1, 1024);
                        int max = RaiderSpawnConfiguration.integer(entry, "maxCount", min, min, 1024);
                        entries.add(new Biome.SpawnListEntry(entity.getEntityClass().asSubclass(EntityLiving.class), entryWeight, min, max));
                        weight += (long)entryWeight;
                    }
                    catch (RuntimeException exception) {
                        LOGGER.warn("Skipping invalid outpost spawn {} at index {}", category.getKey(), (Object)index, (Object)exception);
                    }
                    ++index;
                }
                result.put(type, Collections.unmodifiableList(entries));
            }
        }
        catch (RuntimeException exception) {
            LOGGER.error("Invalid outpost settings; using defaults", (Throwable)exception);
            if (json.equals((Object)RaiderSpawnConfiguration.defaults("pillager_outpost.json"))) {
                throw exception;
            }
            return RaiderSpawnConfiguration.loadOutpost(RaiderSpawnConfiguration.defaults("pillager_outpost.json"));
        }
        return Collections.unmodifiableMap(result);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Nullable
    private static EntityEntry resolveEntity(String name, boolean patrolMember) {
        Class type;
        EntityEntry entry;
        ResourceLocation id = new ResourceLocation(name);
        if (id.equals((Object)new ResourceLocation("minecraft:pillager"))) {
            if (FFDEntities.isLocalPillagerEnabled()) {
                entry = (EntityEntry)ForgeRegistries.ENTITIES.getValue(FFDEntities.PILLAGER_ID);
            } else {
                if (patrolMember || FFDConfig.pillagerMode != FFDConfig.FeatureMode.AUTO) return null;
                entry = FFDCompat.getExternalEntityEntry(FFDCompat.Feature.PILLAGER, "pillager");
            }
        } else {
            entry = (EntityEntry)ForgeRegistries.ENTITIES.getValue(id);
        }
        Class clazz = type = entry == null ? null : entry.getEntityClass();
        if (type != null && EntityLiving.class.isAssignableFrom(type)) return entry;
        LOGGER.warn("Skipping unregistered or non-living spawn entity {}", (Object)name);
        return null;
    }

    private static int integer(JsonObject json, String name, int fallback, int min, int max) {
        if (!json.has(name)) {
            return fallback;
        }
        if (!json.get(name).isJsonPrimitive() || !json.get(name).getAsJsonPrimitive().isNumber()) {
            throw new IllegalArgumentException(name + " must be an integer");
        }
        int value = json.get(name).getAsBigDecimal().intValueExact();
        if (value < min || value > max) {
            throw new IllegalArgumentException(name + " must be in " + min + ".." + max);
        }
        return value;
    }

    private static double decimal(JsonObject json, String name, double fallback, double min, double max) {
        if (!json.has(name)) {
            return fallback;
        }
        if (!json.get(name).isJsonPrimitive() || !json.get(name).getAsJsonPrimitive().isNumber()) {
            throw new IllegalArgumentException(name + " must be a number");
        }
        double value = json.get(name).getAsDouble();
        if (!Double.isFinite(value) || value < min || value > max) {
            throw new IllegalArgumentException(name + " must be in " + min + ".." + max);
        }
        return value;
    }

    private static boolean bool(JsonObject json, String name, boolean fallback) {
        if (!json.has(name)) {
            return fallback;
        }
        if (!json.get(name).isJsonPrimitive() || !json.get(name).getAsJsonPrimitive().isBoolean()) {
            throw new IllegalArgumentException(name + " must be a boolean");
        }
        return json.get(name).getAsBoolean();
    }

    static int between(Random random, int min, int max) {
        return min + random.nextInt(max - min + 1);
    }

    static {
        patrol = new Patrol();
        outpost = Collections.emptyMap();
    }

    public static final class Member {
        public final EntityEntry entity;
        public final int minCount;
        public final int maxCount;
        public final boolean addLocalDifficulty;
        public final boolean leader;
        public final NBTTagCompound nbt;

        private Member(EntityEntry entity, int minCount, int maxCount, boolean addLocalDifficulty, boolean leader, NBTTagCompound nbt) {
            this.entity = entity;
            this.minCount = minCount;
            this.maxCount = maxCount;
            this.addLocalDifficulty = addLocalDifficulty;
            this.leader = leader;
            this.nbt = nbt;
        }
    }

    public static final class Patrol {
        public boolean enabled = true;
        public int intervalMin = 12000;
        public int intervalMax = 13199;
        public double chance = 0.2;
        public long minimumWorldTime = 120000L;
        public boolean daytimeOnly = true;
        public int villageDistance = 2;
        public int offsetMin = 24;
        public int offsetMax = 47;
        public int memberSpread = 4;
        public int loadedAreaRadius = 10;
        public int maxBlockLight = 8;
        public final Set<Integer> dimensions = new HashSet<Integer>(Collections.singletonList(0));
        public final Set<ResourceLocation> excludedBiomes = new HashSet<ResourceLocation>(Arrays.asList(new ResourceLocation("minecraft:mushroom_island"), new ResourceLocation("minecraft:mushroom_island_shore")));
        public final List<Member> members = new ArrayList<Member>();
    }
}

