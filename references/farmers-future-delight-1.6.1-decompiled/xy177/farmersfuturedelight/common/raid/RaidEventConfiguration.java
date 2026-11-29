/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonNull
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  net.minecraft.nbt.JsonToNBT
 *  net.minecraft.nbt.NBTException
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.BossInfo$Color
 *  net.minecraft.world.BossInfo$Overlay
 *  net.minecraft.world.EnumDifficulty
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.fml.common.eventhandler.Event
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.raid;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.BossInfo;
import net.minecraft.world.EnumDifficulty;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.Event;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.api.raid.RaidEventDefinition;
import xy177.farmersfuturedelight.api.raid.RaidEventRegistrationEvent;
import xy177.farmersfuturedelight.api.raid.RaidEventRegistry;
import xy177.farmersfuturedelight.api.raid.RaidScriptRules;

public final class RaidEventConfiguration {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Raid Events");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
    private static final int MAX_JSON_CHARACTERS = 0x100000;
    private static final List<Runnable> PENDING_SCRIPT_ACTIONS = new ArrayList<Runnable>();
    private static Path directory;
    private static boolean loading;
    private static boolean loaded;

    private RaidEventConfiguration() {
    }

    public static synchronized void configure(File configDirectory) {
        Path target;
        if (loading || loaded) {
            throw new IllegalStateException("Raid events have already started loading");
        }
        directory = target = Objects.requireNonNull(configDirectory, "configDirectory").toPath().resolve("farmers_future_delight").resolve("raids");
        try {
            Files.createDirectories(target, new FileAttribute[0]);
            RaidEventConfiguration.createIfMissing(target.resolve("events.json"), "{\"events\":[]}\n");
            RaidEventConfiguration.createIfMissing(target.resolve("_example.json"), GSON.toJson(RaidEventConfiguration.parseJson(RaidEventConfiguration.example())) + "\n");
        }
        catch (IOException | SecurityException exception) {
            LOGGER.error("Could not initialize raid event configuration at {}; defaults, API and scripts remain available", (Object)target, (Object)exception);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static synchronized void finishLoading(Collection<RaidEventDefinition> defaults) {
        if (loaded) {
            return;
        }
        if (loading) {
            throw new IllegalStateException("Recursive raid event loading");
        }
        if (directory == null) {
            throw new IllegalStateException("Configure raid events before loading");
        }
        ArrayList<RaidEventDefinition> defaultCopy = new ArrayList<RaidEventDefinition>(Objects.requireNonNull(defaults, "defaults"));
        for (RaidEventDefinition definition : defaultCopy) {
            Objects.requireNonNull(definition, "default definition");
        }
        loading = true;
        try {
            for (RaidEventDefinition definition : defaultCopy) {
                if (RaidEventRegistry.get(definition.getId()) != null) continue;
                RaidEventRegistry.register(definition);
            }
            MinecraftForge.EVENT_BUS.post((Event)new RaidEventRegistrationEvent());
            RaidEventConfiguration.loadPlayerConfiguration();
            while (!PENDING_SCRIPT_ACTIONS.isEmpty()) {
                ArrayList<Runnable> actions = new ArrayList<Runnable>(PENDING_SCRIPT_ACTIONS);
                PENDING_SCRIPT_ACTIONS.clear();
                for (Runnable action : actions) {
                    try {
                        action.run();
                    }
                    catch (RuntimeException exception) {
                        LOGGER.error("Rejected queued raid event script action; previous definition retained", (Throwable)exception);
                    }
                }
            }
            loaded = true;
        }
        finally {
            loading = false;
        }
    }

    public static synchronized void applyScriptAction(Runnable action) {
        Objects.requireNonNull(action, "action");
        if (loaded) {
            action.run();
        } else {
            PENDING_SCRIPT_ACTIONS.add(action);
        }
    }

    public static RaidEventDefinition parseDefinition(String json) {
        return RaidEventConfiguration.definition(RaidEventConfiguration.object(RaidEventConfiguration.parseJson(json), "event"));
    }

    public static synchronized boolean isLoaded() {
        return loaded;
    }

    public static String serializeDefinition(RaidEventDefinition definition) {
        Objects.requireNonNull(definition, "definition");
        JsonObject entry = new JsonObject();
        entry.addProperty("id", definition.getId().toString());
        if (definition.getScriptRules() != null) {
            entry.addProperty("scriptRules", definition.getScriptRules().write().toString());
        }
        RaidEventDefinition.Trigger source = definition.getTrigger();
        JsonObject trigger = new JsonObject();
        trigger.addProperty("type", source.getType().toString());
        JsonArray dimensions = new JsonArray();
        for (Integer n : source.getDimensions()) {
            dimensions.add((JsonElement)new JsonPrimitive((Number)n));
        }
        trigger.add("dimensions", (JsonElement)dimensions);
        JsonArray biomes = new JsonArray();
        for (ResourceLocation biome : source.getBiomes()) {
            biomes.add((JsonElement)new JsonPrimitive(biome.toString()));
        }
        trigger.add("biomes", (JsonElement)biomes);
        trigger.addProperty("requiresVillage", Boolean.valueOf(source.requiresVillage()));
        trigger.addProperty("minOmenLevel", (Number)source.getMinOmenLevel());
        trigger.addProperty("maxOmenLevel", (Number)source.getMaxOmenLevel());
        entry.add("trigger", (JsonElement)trigger);
        entry.addProperty("radius", (Number)definition.getRadius());
        RaidEventDefinition.Timing timing = definition.getTiming();
        JsonObject timing2 = new JsonObject();
        timing2.addProperty("preparationTicks", (Number)timing.getPreparationTicks());
        timing2.addProperty("waveDelayTicks", (Number)timing.getWaveDelayTicks());
        timing2.addProperty("victoryDelayTicks", (Number)timing.getVictoryDelayTicks());
        timing2.addProperty("celebrationTicks", (Number)timing.getCelebrationTicks());
        timing2.addProperty("timeoutTicks", (Number)timing.getTimeoutTicks());
        entry.add("timing", (JsonElement)timing2);
        RaidEventDefinition.BossBar sourceBar = definition.getBossBar();
        JsonObject bar = new JsonObject();
        bar.addProperty("enabled", Boolean.valueOf(sourceBar.isEnabled()));
        bar.addProperty("title", sourceBar.getTitle());
        bar.addProperty("victoryTitle", sourceBar.getVictoryTitle());
        bar.addProperty("defeatTitle", sourceBar.getDefeatTitle());
        bar.addProperty("color", sourceBar.getColor().name());
        bar.addProperty("overlay", sourceBar.getOverlay().name());
        entry.add("bossBar", (JsonElement)bar);
        entry.add("waves", (JsonElement)RaidEventConfiguration.serializeWaves(definition.getWaves()));
        entry.add("bonusWaves", (JsonElement)RaidEventConfiguration.serializeWaves(definition.getBonusWaves()));
        entry.addProperty("bonusOmenLevel", (Number)definition.getBonusOmenLevel());
        entry.add("victoryRewards", (JsonElement)RaidEventConfiguration.serializeRewards(definition.getVictoryRewards()));
        entry.add("defeatRewards", (JsonElement)RaidEventConfiguration.serializeRewards(definition.getDefeatRewards()));
        return GSON.toJson((JsonElement)entry);
    }

    private static JsonObject serializeWaves(Map<EnumDifficulty, List<RaidEventDefinition.Wave>> difficulties) {
        JsonObject result = new JsonObject();
        for (Map.Entry<EnumDifficulty, List<RaidEventDefinition.Wave>> difficulty : difficulties.entrySet()) {
            JsonArray waves = new JsonArray();
            for (RaidEventDefinition.Wave source : difficulty.getValue()) {
                JsonObject wave = new JsonObject();
                JsonArray participants = new JsonArray();
                for (RaidEventDefinition.Participant participant : source.getParticipants()) {
                    participants.add((JsonElement)RaidEventConfiguration.serializeParticipant(participant));
                }
                wave.add("participants", (JsonElement)participants);
                waves.add((JsonElement)wave);
            }
            result.add(difficulty.getKey().name().toLowerCase(Locale.ROOT), (JsonElement)waves);
        }
        return result;
    }

    private static JsonObject serializeParticipant(RaidEventDefinition.Participant source) {
        JsonObject participant = new JsonObject();
        participant.addProperty("entity", source.getEntity().toString());
        participant.addProperty("count", (Number)source.getCount());
        participant.addProperty("leader", Boolean.valueOf(source.isLeader()));
        participant.addProperty("nbt", source.getNbt().toString());
        JsonArray passengers = new JsonArray();
        for (RaidEventDefinition.Participant passenger : source.getPassengers()) {
            passengers.add((JsonElement)RaidEventConfiguration.serializeParticipant(passenger));
        }
        participant.add("passengers", (JsonElement)passengers);
        return participant;
    }

    private static JsonArray serializeRewards(List<RaidEventDefinition.Reward> sources) {
        JsonArray rewards = new JsonArray();
        for (RaidEventDefinition.Reward source : sources) {
            JsonObject reward = new JsonObject();
            reward.addProperty("type", source.getType().name().toLowerCase(Locale.ROOT));
            reward.addProperty("recipient", source.getRecipient().name().toLowerCase(Locale.ROOT));
            if (source.getId() != null) {
                reward.addProperty("id", source.getId().toString());
            }
            if (source.getType() == RaidEventDefinition.Reward.Type.EFFECT) {
                reward.addProperty("duration", (Number)source.getDuration());
                reward.addProperty("amplifier", (Number)source.getAmplifier());
            } else {
                reward.addProperty("amount", (Number)source.getAmount());
            }
            if (source.getType() == RaidEventDefinition.Reward.Type.ITEM) {
                reward.addProperty("metadata", (Number)source.getMetadata());
                reward.addProperty("nbt", source.getNbt().toString());
            }
            rewards.add((JsonElement)reward);
        }
        return rewards;
    }

    private static void loadPlayerConfiguration() {
        JsonArray events;
        try {
            JsonObject root = RaidEventConfiguration.object(RaidEventConfiguration.parseJson(RaidEventConfiguration.readFile(directory.resolve("events.json"))), "configuration");
            RaidEventConfiguration.fields(root, "events");
            events = RaidEventConfiguration.array(root, "events", true);
        }
        catch (IOException | RuntimeException exception) {
            LOGGER.error("Could not read raid event configuration; existing definitions retained", (Throwable)exception);
            return;
        }
        int index = 0;
        for (JsonElement element : events) {
            try {
                JsonObject entry = RaidEventConfiguration.object(element, "event");
                if (entry.has("remove")) {
                    RaidEventConfiguration.fields(entry, "id", "remove");
                    ResourceLocation id = RaidEventConfiguration.identifier(entry, "id");
                    if (!RaidEventConfiguration.bool(entry, "remove")) {
                        throw new IllegalArgumentException("remove must be true");
                    }
                    RaidEventRegistry.remove(id);
                } else {
                    RaidEventRegistry.registerData(RaidEventConfiguration.definition(entry));
                }
            }
            catch (RuntimeException exception) {
                LOGGER.error("Rejected raid event entry {} in events.json; previous definition retained", (Object)index, (Object)exception);
            }
            ++index;
        }
    }

    private static RaidEventDefinition definition(JsonObject entry) {
        RaidEventConfiguration.fields(entry, "id", "trigger", "radius", "timing", "bossBar", "waves", "bonusWaves", "bonusOmenLevel", "victoryRewards", "defeatRewards", "scriptRules");
        RaidEventDefinition.Builder builder = RaidEventDefinition.builder(RaidEventConfiguration.identifier(entry, "id"));
        if (entry.has("scriptRules")) {
            try {
                builder.scriptRules(new RaidScriptRules(JsonToNBT.func_180713_a((String)RaidEventConfiguration.string(entry, "scriptRules"))));
            }
            catch (NBTException exception) {
                throw new IllegalArgumentException("Invalid scriptRules NBT", exception);
            }
        }
        JsonObject trigger = RaidEventConfiguration.object(RaidEventConfiguration.required(entry, "trigger"), "trigger");
        RaidEventConfiguration.fields(trigger, "type", "dimensions", "biomes", "requiresVillage", "minOmenLevel", "maxOmenLevel");
        ArrayList<Integer> dimensions = new ArrayList<Integer>();
        for (Object dimension : RaidEventConfiguration.array(trigger, "dimensions", true)) {
            dimensions.add(RaidEventConfiguration.integer((JsonElement)dimension, "dimension"));
        }
        ArrayList<ResourceLocation> biomes = new ArrayList<ResourceLocation>();
        for (JsonElement biome : RaidEventConfiguration.array(trigger, "biomes", true)) {
            biomes.add(RaidEventDefinition.identifier(RaidEventConfiguration.string(biome, "biome")));
        }
        builder.trigger(new RaidEventDefinition.Trigger(RaidEventConfiguration.identifier(trigger, "type"), dimensions, biomes, RaidEventConfiguration.bool(trigger, "requiresVillage"), RaidEventConfiguration.integer(trigger, "minOmenLevel"), RaidEventConfiguration.integer(trigger, "maxOmenLevel")));
        JsonElement radius = RaidEventConfiguration.required(entry, "radius");
        if (!radius.isJsonPrimitive() || !radius.getAsJsonPrimitive().isNumber()) {
            throw new IllegalArgumentException("radius must be a number");
        }
        builder.radius(radius.getAsDouble());
        JsonObject timing = RaidEventConfiguration.object(RaidEventConfiguration.required(entry, "timing"), "timing");
        RaidEventConfiguration.fields(timing, "preparationTicks", "waveDelayTicks", "victoryDelayTicks", "celebrationTicks", "timeoutTicks");
        builder.timing(new RaidEventDefinition.Timing(RaidEventConfiguration.integer(timing, "preparationTicks"), RaidEventConfiguration.integer(timing, "waveDelayTicks"), RaidEventConfiguration.integer(timing, "victoryDelayTicks"), RaidEventConfiguration.integer(timing, "celebrationTicks"), RaidEventConfiguration.integer(timing, "timeoutTicks")));
        JsonObject bar = RaidEventConfiguration.object(RaidEventConfiguration.required(entry, "bossBar"), "bossBar");
        RaidEventConfiguration.fields(bar, "enabled", "title", "victoryTitle", "defeatTitle", "color", "overlay");
        builder.bossBar(new RaidEventDefinition.BossBar(RaidEventConfiguration.bool(bar, "enabled"), RaidEventConfiguration.string(bar, "title"), RaidEventConfiguration.string(bar, "victoryTitle"), RaidEventConfiguration.string(bar, "defeatTitle"), BossInfo.Color.valueOf((String)RaidEventConfiguration.string(bar, "color").toUpperCase(Locale.ROOT)), BossInfo.Overlay.valueOf((String)RaidEventConfiguration.string(bar, "overlay").toUpperCase(Locale.ROOT))));
        RaidEventConfiguration.waves(builder, RaidEventConfiguration.object(RaidEventConfiguration.required(entry, "waves"), "waves"), false);
        if (entry.has("bonusWaves")) {
            RaidEventConfiguration.waves(builder, RaidEventConfiguration.object(entry.get("bonusWaves"), "bonusWaves"), true);
        }
        builder.bonusOmenLevel(RaidEventConfiguration.integer(entry, "bonusOmenLevel"));
        builder.victoryRewards(RaidEventConfiguration.rewards(RaidEventConfiguration.array(entry, "victoryRewards", true)));
        builder.defeatRewards(RaidEventConfiguration.rewards(RaidEventConfiguration.array(entry, "defeatRewards", true)));
        return builder.build();
    }

    private static void waves(RaidEventDefinition.Builder builder, JsonObject difficulties, boolean bonus) {
        RaidEventConfiguration.fields(difficulties, "easy", "normal", "hard");
        for (Map.Entry difficulty : difficulties.entrySet()) {
            ArrayList<RaidEventDefinition.Wave> waves = new ArrayList<RaidEventDefinition.Wave>();
            if (!((JsonElement)difficulty.getValue()).isJsonArray()) {
                throw new IllegalArgumentException("Difficulty waves must be an array");
            }
            for (JsonElement waveValue : ((JsonElement)difficulty.getValue()).getAsJsonArray()) {
                JsonObject wave = RaidEventConfiguration.object(waveValue, "wave");
                RaidEventConfiguration.fields(wave, "participants");
                ArrayList<RaidEventDefinition.Participant> participants = new ArrayList<RaidEventDefinition.Participant>();
                for (JsonElement participant : RaidEventConfiguration.array(wave, "participants", true)) {
                    participants.add(RaidEventConfiguration.participant(RaidEventConfiguration.object(participant, "participant"), 0));
                }
                waves.add(new RaidEventDefinition.Wave(participants));
            }
            EnumDifficulty level = EnumDifficulty.valueOf((String)((String)difficulty.getKey()).toUpperCase(Locale.ROOT));
            if (bonus) {
                builder.bonusWaves(level, waves);
                continue;
            }
            builder.waves(level, waves);
        }
    }

    private static RaidEventDefinition.Participant participant(JsonObject value, int depth) {
        if (depth > 16) {
            throw new IllegalArgumentException("Passenger tree is too deep");
        }
        RaidEventConfiguration.fields(value, "entity", "count", "leader", "nbt", "passengers");
        ArrayList<RaidEventDefinition.Participant> passengers = new ArrayList<RaidEventDefinition.Participant>();
        for (JsonElement passenger : RaidEventConfiguration.array(value, "passengers", false)) {
            passengers.add(RaidEventConfiguration.participant(RaidEventConfiguration.object(passenger, "passenger"), depth + 1));
        }
        return new RaidEventDefinition.Participant(RaidEventConfiguration.identifier(value, "entity"), RaidEventConfiguration.integer(value, "count"), value.has("leader") && RaidEventConfiguration.bool(value, "leader"), RaidEventConfiguration.nbt(value), passengers);
    }

    private static List<RaidEventDefinition.Reward> rewards(JsonArray values) {
        ArrayList<RaidEventDefinition.Reward> rewards = new ArrayList<RaidEventDefinition.Reward>();
        block6: for (JsonElement value : values) {
            JsonObject reward = RaidEventConfiguration.object(value, "reward");
            RaidEventDefinition.Reward.Type type = RaidEventDefinition.Reward.Type.valueOf(RaidEventConfiguration.string(reward, "type").toUpperCase(Locale.ROOT));
            RaidEventDefinition.Reward.Recipient recipient = reward.has("recipient") ? RaidEventDefinition.Reward.Recipient.valueOf(RaidEventConfiguration.string(reward, "recipient").toUpperCase(Locale.ROOT)) : RaidEventDefinition.Reward.Recipient.HEROES;
            switch (type) {
                case ITEM: {
                    RaidEventConfiguration.fields(reward, "type", "recipient", "id", "amount", "metadata", "nbt");
                    rewards.add(RaidEventDefinition.Reward.item(recipient, RaidEventConfiguration.identifier(reward, "id"), RaidEventConfiguration.integer(reward, "amount"), reward.has("metadata") ? RaidEventConfiguration.integer(reward, "metadata") : 0, RaidEventConfiguration.nbt(reward)));
                    continue block6;
                }
                case LOOT_TABLE: {
                    RaidEventConfiguration.fields(reward, "type", "recipient", "id", "amount");
                    rewards.add(RaidEventDefinition.Reward.lootTable(recipient, RaidEventConfiguration.identifier(reward, "id"), RaidEventConfiguration.integer(reward, "amount")));
                    continue block6;
                }
                case EFFECT: {
                    RaidEventConfiguration.fields(reward, "type", "recipient", "id", "duration", "amplifier");
                    rewards.add(RaidEventDefinition.Reward.effect(recipient, RaidEventConfiguration.identifier(reward, "id"), RaidEventConfiguration.integer(reward, "duration"), RaidEventConfiguration.integer(reward, "amplifier")));
                    continue block6;
                }
                case EXPERIENCE: {
                    RaidEventConfiguration.fields(reward, "type", "recipient", "amount");
                    rewards.add(RaidEventDefinition.Reward.experience(recipient, RaidEventConfiguration.integer(reward, "amount")));
                    continue block6;
                }
            }
            throw new IllegalArgumentException("Unknown reward type");
        }
        return rewards;
    }

    private static NBTTagCompound nbt(JsonObject value) {
        if (!value.has("nbt")) {
            return new NBTTagCompound();
        }
        try {
            return JsonToNBT.func_180713_a((String)RaidEventConfiguration.string(value, "nbt"));
        }
        catch (NBTException exception) {
            throw new IllegalArgumentException("Invalid SNBT", exception);
        }
    }

    private static ResourceLocation identifier(JsonObject object, String key) {
        return RaidEventDefinition.identifier(RaidEventConfiguration.string(object, key));
    }

    private static JsonElement required(JsonObject object, String key) {
        JsonElement value = object.get(key);
        if (value == null || value.isJsonNull()) {
            throw new IllegalArgumentException("Missing " + key);
        }
        return value;
    }

    private static JsonObject object(JsonElement value, String name) {
        if (value == null || !value.isJsonObject()) {
            throw new IllegalArgumentException(name + " must be an object");
        }
        return value.getAsJsonObject();
    }

    private static JsonArray array(JsonObject object, String key, boolean mandatory) {
        if (!mandatory && !object.has(key)) {
            return new JsonArray();
        }
        JsonElement value = RaidEventConfiguration.required(object, key);
        if (!value.isJsonArray()) {
            throw new IllegalArgumentException(key + " must be an array");
        }
        return value.getAsJsonArray();
    }

    private static String string(JsonObject object, String key) {
        return RaidEventConfiguration.string(RaidEventConfiguration.required(object, key), key);
    }

    private static String string(JsonElement value, String name) {
        if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isString()) {
            throw new IllegalArgumentException(name + " must be a string");
        }
        return value.getAsString();
    }

    private static int integer(JsonObject object, String key) {
        return RaidEventConfiguration.integer(RaidEventConfiguration.required(object, key), key);
    }

    private static int integer(JsonElement value, String name) {
        if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isNumber()) {
            throw new IllegalArgumentException(name + " must be an integer");
        }
        return new BigDecimal(value.getAsString()).intValueExact();
    }

    private static boolean bool(JsonObject object, String key) {
        JsonElement value = RaidEventConfiguration.required(object, key);
        if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isBoolean()) {
            throw new IllegalArgumentException(key + " must be a boolean");
        }
        return value.getAsBoolean();
    }

    private static void fields(JsonObject object, String ... names) {
        HashSet<String> allowed = new HashSet<String>(Arrays.asList(names));
        for (Map.Entry entry : object.entrySet()) {
            if (allowed.contains(entry.getKey())) continue;
            throw new IllegalArgumentException("Unknown field " + (String)entry.getKey());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static JsonElement parseJson(String text) {
        if (text == null) throw new IllegalArgumentException("JSON is too large");
        if (text.length() > 0x100000) {
            throw new IllegalArgumentException("JSON is too large");
        }
        try (JsonReader reader = new JsonReader((Reader)new StringReader(text));){
            reader.setLenient(false);
            JsonElement value = RaidEventConfiguration.readJson(reader, 0);
            if (reader.peek() != JsonToken.END_DOCUMENT) {
                throw new IllegalArgumentException("Trailing JSON data");
            }
            JsonElement jsonElement = value;
            return jsonElement;
        }
        catch (IOException exception) {
            throw new IllegalArgumentException("Invalid strict JSON", exception);
        }
    }

    private static JsonElement readJson(JsonReader reader, int depth) throws IOException {
        if (depth > 64) {
            throw new IllegalArgumentException("JSON nesting is too deep");
        }
        switch (reader.peek()) {
            case BEGIN_OBJECT: {
                JsonObject object = new JsonObject();
                reader.beginObject();
                while (reader.hasNext()) {
                    String key = reader.nextName();
                    if (object.has(key)) {
                        throw new IllegalArgumentException("Duplicate JSON field " + key);
                    }
                    object.add(key, RaidEventConfiguration.readJson(reader, depth + 1));
                }
                reader.endObject();
                return object;
            }
            case BEGIN_ARRAY: {
                JsonArray array = new JsonArray();
                reader.beginArray();
                while (reader.hasNext()) {
                    if (array.size() >= 1024) {
                        throw new IllegalArgumentException("JSON array is too large");
                    }
                    array.add(RaidEventConfiguration.readJson(reader, depth + 1));
                }
                reader.endArray();
                return array;
            }
            case STRING: {
                return new JsonPrimitive(reader.nextString());
            }
            case NUMBER: {
                return new JsonPrimitive((Number)new BigDecimal(reader.nextString()));
            }
            case BOOLEAN: {
                return new JsonPrimitive(Boolean.valueOf(reader.nextBoolean()));
            }
            case NULL: {
                reader.nextNull();
                return JsonNull.INSTANCE;
            }
        }
        throw new IllegalArgumentException("Expected a JSON value");
    }

    private static String readFile(Path path) throws IOException {
        StringBuilder result = new StringBuilder();
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8);){
            int length;
            char[] buffer = new char[4096];
            while ((length = reader.read(buffer)) != -1) {
                if (result.length() + length > 0x100000) {
                    throw new IOException("JSON is too large");
                }
                result.append(buffer, 0, length);
            }
        }
        return result.toString();
    }

    private static void createIfMissing(Path path, String text) throws IOException {
        block2: {
            try {
                Files.write(path, text.getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE_NEW);
            }
            catch (FileAlreadyExistsException exception) {
                if (Files.isRegularFile(path, new LinkOption[0])) break block2;
                throw exception;
            }
        }
    }

    private static String example() {
        return String.join((CharSequence)"\n", "{\"events\":[{", "\"id\":\"example:night_watch\",", "\"trigger\":{\"type\":\"farmers_future_delight:manual\",\"dimensions\":[0],\"biomes\":[],", "\"requiresVillage\":false,\"minOmenLevel\":0,\"maxOmenLevel\":5},", "\"radius\":48,", "\"timing\":{\"preparationTicks\":100,\"waveDelayTicks\":100,\"victoryDelayTicks\":20,", "\"celebrationTicks\":100,\"timeoutTicks\":12000},", "\"bossBar\":{\"enabled\":true,\"title\":\"example.raid.title\",", "\"victoryTitle\":\"example.raid.victory\",\"defeatTitle\":\"example.raid.defeat\",", "\"color\":\"RED\",\"overlay\":\"PROGRESS\"},", "\"waves\":{\"normal\":[{\"participants\":[{\"entity\":\"minecraft:zombie\",", "\"count\":2,\"leader\":false,\"nbt\":\"{}\",\"passengers\":[]}]}]},", "\"bonusWaves\":{\"normal\":[{\"participants\":[{\"entity\":\"minecraft:zombie\",\"count\":1}]}]},", "\"bonusOmenLevel\":2,", "\"victoryRewards\":[{\"type\":\"item\",\"id\":\"minecraft:emerald\",\"amount\":1,\"recipient\":\"heroes\"}],", "\"defeatRewards\":[]", "},{\"id\":\"example:removed_event\",\"remove\":true}]}");
    }
}

