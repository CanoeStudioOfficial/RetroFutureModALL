/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Optional
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.village.MerchantRecipe
 *  net.minecraft.village.MerchantRecipeList
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  net.minecraftforge.fml.common.registry.VillagerRegistry
 *  net.minecraftforge.fml.common.registry.VillagerRegistry$VillagerCareer
 *  net.minecraftforge.fml.common.registry.VillagerRegistry$VillagerProfession
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.registry;

import com.google.common.base.Optional;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.registry.VillagerRegistry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDTradeConfiguration;
import xy177.farmersfuturedelight.common.registry.FFDVillagerHomes;
import xy177.farmersfuturedelight.common.registry.FFDVillagerProfessionRetention;
import xy177.farmersfuturedelight.common.registry.FFDVillagerRestocking;
import xy177.farmersfuturedelight.common.registry.FFDVillagerTypes;

public final class FFDProfessionWorkstations {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Profession Workstations");
    private static final Field CAREER_ID = ObfuscationReflectionHelper.findField(EntityVillager.class, (String)"field_175563_bv");
    private static final String CONFIG_FILE = "profession_workstations.json";
    private static final String DEFAULT_CHEST = "minecraft:chest";
    private static final String BINDING_TAG = "farmers_future_delight:workstation_binding";
    private static final String UNASSIGNED_TAG = "farmers_future_delight:workstation_unassigned";
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
    private static final Map<ResourceLocation, List<WorkstationMapping>> BY_PROFESSION = new LinkedHashMap<ResourceLocation, List<WorkstationMapping>>();
    private static File configurationDirectory;
    private static int existingProfessionMode;
    private static boolean loaded;

    private FFDProfessionWorkstations() {
    }

    public static synchronized void configure(File directory) throws IOException {
        configurationDirectory = directory;
        File config = new File(directory, CONFIG_FILE);
        File example = new File(directory, "_example_profession_workstations.json");
        if (!example.exists()) {
            try (InputStream input = FFDProfessionWorkstations.class.getResourceAsStream("/assets/farmers_future_delight/workstations/_example_profession_workstations.json");){
                if (input == null) {
                    throw new IOException("Missing profession workstation example");
                }
                try (FileOutputStream output = new FileOutputStream(example);){
                    int length;
                    byte[] buffer = new byte[8192];
                    while ((length = input.read(buffer)) != -1) {
                        output.write(buffer, 0, length);
                    }
                }
            }
        }
        if (!config.exists()) {
            Files.copy(example.toPath(), config.toPath(), new CopyOption[0]);
        }
    }

    public static synchronized void load() {
        JsonArray mappings;
        boolean migrated;
        JsonObject root;
        File file;
        block36: {
            if (loaded) {
                return;
            }
            loaded = true;
            if (configurationDirectory == null) {
                return;
            }
            file = new File(configurationDirectory, CONFIG_FILE);
            try (InputStreamReader reader = new InputStreamReader(Files.newInputStream(file.toPath(), new OpenOption[0]), StandardCharsets.UTF_8);){
                root = new JsonParser().parse((Reader)reader).getAsJsonObject();
            }
            catch (Exception exception) {
                LOGGER.error("Could not read profession workstation configuration {}; mappings are disabled", (Object)file, (Object)exception);
                return;
            }
            migrated = root.has("chestFallbackShare");
            root.remove("chestFallbackShare");
            if (root.has("existingProfessionMode")) {
                try {
                    int mode = root.get("existingProfessionMode").getAsBigDecimal().intValueExact();
                    if (mode >= 1 && mode <= 3) {
                        existingProfessionMode = mode;
                        break block36;
                    }
                    LOGGER.warn("Ignoring invalid existingProfessionMode {}; expected 1, 2 or 3", (Object)mode);
                }
                catch (RuntimeException exception) {
                    LOGGER.warn("Ignoring invalid existingProfessionMode; using mode 2", (Throwable)exception);
                }
            } else {
                root.addProperty("existingProfessionMode", (Number)existingProfessionMode);
                migrated = true;
            }
        }
        if (migrated) {
            try {
                Files.write(file.toPath(), GSON.toJson((JsonElement)root).getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
            }
            catch (IOException exception) {
                LOGGER.error("Could not save profession workstation configuration to {}", (Object)file, (Object)exception);
            }
        }
        try {
            mappings = root.getAsJsonArray("mappings");
        }
        catch (RuntimeException exception) {
            LOGGER.error("Skipping invalid profession mapping list in {}", (Object)file, (Object)exception);
            return;
        }
        if (mappings == null) {
            return;
        }
        FFDProfessionWorkstations.addGeneratedModProfessionDefaults(root, mappings, file);
        for (JsonElement element : mappings) {
            try {
                String career;
                JsonObject entry = element.getAsJsonObject();
                if (entry.has("enabled") && !entry.get("enabled").getAsBoolean()) continue;
                ResourceLocation professionId = new ResourceLocation(entry.get("profession").getAsString());
                VillagerRegistry.VillagerProfession profession = (VillagerRegistry.VillagerProfession)ForgeRegistries.VILLAGER_PROFESSIONS.getValue(professionId);
                if (profession == null) {
                    LOGGER.warn("Ignoring unknown villager profession {}", (Object)professionId);
                    continue;
                }
                String string = career = entry.has("career") ? entry.get("career").getAsString() : "*";
                if (!"*".equals(career) && !FFDProfessionWorkstations.careerNames(profession).contains(career)) {
                    LOGGER.warn("Ignoring unknown career {} for villager profession {}", (Object)career, (Object)professionId);
                    continue;
                }
                JsonArray workstations = entry.getAsJsonArray("workstations");
                if (workstations == null) continue;
                ArrayList<BlockStateMatcher> matchers = new ArrayList<BlockStateMatcher>();
                for (JsonElement workstation : workstations) {
                    try {
                        BlockStateMatcher matcher = BlockStateMatcher.parse(workstation.getAsJsonObject());
                        if (matcher == null) continue;
                        matchers.add(matcher);
                    }
                    catch (RuntimeException exception) {
                        LOGGER.warn("Skipping invalid workstation for {} career {}: {}", (Object)professionId, (Object)career, (Object)workstation, (Object)exception);
                    }
                }
                if (matchers.isEmpty()) continue;
                FFDProfessionWorkstations.addMapping(new WorkstationMapping(professionId, career, matchers));
            }
            catch (RuntimeException exception) {
                LOGGER.warn("Skipping invalid profession workstation mapping {}", (Object)element, (Object)exception);
            }
        }
        LOGGER.info("Loaded {} profession workstation mappings with conditional chest fallback", (Object)FFDProfessionWorkstations.countMappings());
    }

    public static synchronized List<WorkstationMapping> getMappings(ResourceLocation profession, @Nullable String career) {
        FFDProfessionWorkstations.load();
        List<WorkstationMapping> mappings = BY_PROFESSION.get(profession);
        if (mappings == null) {
            return Collections.emptyList();
        }
        ArrayList<WorkstationMapping> result = new ArrayList<WorkstationMapping>();
        for (WorkstationMapping mapping : mappings) {
            if (!mapping.matchesCareer(career)) continue;
            result.add(mapping);
        }
        return Collections.unmodifiableList(result);
    }

    @Nullable
    public static String getCareerName(EntityVillager villager) {
        VillagerRegistry.VillagerProfession profession = villager.getProfessionForge();
        if (profession == null) {
            return null;
        }
        try {
            int careerId = CAREER_ID.getInt(villager);
            return careerId <= 0 ? null : profession.getCareer(careerId - 1).getName();
        }
        catch (IllegalAccessException | RuntimeException exception) {
            LOGGER.warn("Could not read career for villager profession {}", (Object)profession.getRegistryName(), (Object)exception);
            return null;
        }
    }

    public static synchronized List<WorkstationMapping> getMappings(EntityVillager villager) {
        ResourceLocation professionId;
        VillagerRegistry.VillagerProfession profession = villager.getProfessionForge();
        ResourceLocation resourceLocation = professionId = profession == null ? null : profession.getRegistryName();
        if (professionId == null) {
            return Collections.emptyList();
        }
        return FFDProfessionWorkstations.getMappings(professionId, FFDProfessionWorkstations.getCareerName(villager));
    }

    @Nullable
    public static synchronized WorkstationMapping findMapping(EntityVillager villager, IBlockState state) {
        for (WorkstationMapping mapping : FFDProfessionWorkstations.getMappings(villager)) {
            if (!mapping.matches(state)) continue;
            return mapping;
        }
        return null;
    }

    public static synchronized List<WorkstationMapping> findMappings(IBlockState state) {
        FFDProfessionWorkstations.load();
        ArrayList<WorkstationMapping> result = new ArrayList<WorkstationMapping>();
        for (List<WorkstationMapping> mappings : BY_PROFESSION.values()) {
            for (WorkstationMapping mapping : mappings) {
                if (!mapping.matches(state)) continue;
                result.add(mapping);
            }
        }
        return Collections.unmodifiableList(result);
    }

    @Nullable
    public static synchronized WorkstationMapping chooseMapping(IBlockState state, Random random, int villagerCount, int chestFallbackVillagerCount) {
        return FFDProfessionWorkstations.chooseMapping(state, random);
    }

    @Nullable
    public static synchronized WorkstationMapping chooseMapping(IBlockState state, Random random) {
        List<WorkstationMapping> eligible = FFDProfessionWorkstations.findMappings(state);
        return eligible.isEmpty() ? null : eligible.get(random.nextInt(eligible.size()));
    }

    @Nullable
    public static synchronized WorkstationMapping getOrChooseBinding(EntityVillager villager, BlockPos position, IBlockState state, Random random, int villagerCount, int chestFallbackVillagerCount) {
        return FFDProfessionWorkstations.getOrChooseBinding(villager, position, state, random);
    }

    @Nullable
    public static synchronized WorkstationMapping getOrChooseBinding(EntityVillager villager, BlockPos position, IBlockState state, Random random) {
        WorkstationMapping selected;
        if (!FFDConfig.modernVillagerSystem || villager.field_70170_p.field_72995_K) {
            return null;
        }
        NBTTagCompound entityData = villager.getEntityData();
        if (entityData.func_74764_b(BINDING_TAG)) {
            NBTTagCompound binding;
            if (entityData.func_150297_b(BINDING_TAG, 10) && (binding = entityData.func_74775_l(BINDING_TAG)).func_74762_e("dimension") == villager.field_71093_bK && binding.func_74762_e("x") == position.func_177958_n() && binding.func_74762_e("y") == position.func_177956_o() && binding.func_74762_e("z") == position.func_177952_p()) {
                try {
                    ResourceLocation profession = new ResourceLocation(binding.func_74779_i("profession"));
                    String career = binding.func_74779_i("career");
                    for (WorkstationMapping mapping : FFDProfessionWorkstations.getMappings(profession, career)) {
                        if (!mapping.matches(state)) continue;
                        return mapping;
                    }
                }
                catch (RuntimeException exception) {
                    LOGGER.warn("Discarding invalid persisted villager workstation binding", (Throwable)exception);
                }
            }
            entityData.func_82580_o(BINDING_TAG);
        }
        if ((selected = FFDProfessionWorkstations.chooseMapping(state, random)) == null) {
            return null;
        }
        NBTTagCompound binding = new NBTTagCompound();
        binding.func_74768_a("dimension", villager.field_71093_bK);
        binding.func_74768_a("x", position.func_177958_n());
        binding.func_74768_a("y", position.func_177956_o());
        binding.func_74768_a("z", position.func_177952_p());
        binding.func_74778_a("profession", selected.getProfession().toString());
        binding.func_74778_a("career", selected.getCareer());
        entityData.func_74782_a(BINDING_TAG, (NBTBase)binding);
        return selected;
    }

    public static void markProfessionUnassigned(EntityVillager villager) {
        if (!FFDConfig.modernVillagerSystem) {
            return;
        }
        villager.getEntityData().func_74757_a(UNASSIGNED_TAG, true);
        villager.getEntityData().func_82580_o("farmers_future_delight:assigned_profession");
        FFDVillagerProfessionRetention.release(villager);
        villager.getEntityData().func_82580_o("farmers_future_delight:modern_trades");
        ObfuscationReflectionHelper.setPrivateValue(EntityVillager.class, (Object)villager, null, (String)"field_70963_i");
        ObfuscationReflectionHelper.setPrivateValue(EntityVillager.class, (Object)villager, (Object)0, (String)"field_175563_bv");
        ObfuscationReflectionHelper.setPrivateValue(EntityVillager.class, (Object)villager, (Object)0, (String)"field_175562_bw");
    }

    public static void onExplicitProfession(EntityVillager villager) {
        if (!FFDConfig.modernVillagerSystem) {
            FFDProfessionWorkstations.restoreLegacyState(villager);
            return;
        }
        villager.getEntityData().func_82580_o(UNASSIGNED_TAG);
        FFDVillagerProfessionRetention.onExplicitProfession(villager);
    }

    public static void setRandomProfession(EntityVillager villager, Random random) {
        VillagerRegistry.setRandomProfession((EntityVillager)villager, (Random)random);
        if (!FFDConfig.modernVillagerSystem) {
            FFDProfessionWorkstations.restoreLegacyState(villager);
            return;
        }
        ResourceLocation profession = villager.getProfessionForge().getRegistryName();
        if (villager.getClass() == EntityVillager.class && profession != null && !new ResourceLocation("minecraft:nitwit").equals((Object)profession)) {
            FFDProfessionWorkstations.markProfessionUnassigned(villager);
        }
    }

    public static void restoreUnassigned(EntityVillager villager, NBTTagCompound compound) {
        if (!FFDConfig.modernVillagerSystem) {
            NBTTagCompound forgeData = compound.func_74775_l("ForgeData");
            if (forgeData.func_74767_n(UNASSIGNED_TAG)) {
                villager.getEntityData().func_74757_a(UNASSIGNED_TAG, true);
            }
            FFDProfessionWorkstations.restoreLegacyState(villager);
            return;
        }
        FFDVillagerProfessionRetention.restore(villager, compound.func_74775_l("ForgeData"));
        if (compound.func_74775_l("ForgeData").func_74767_n(UNASSIGNED_TAG)) {
            villager.getEntityData().func_74757_a(UNASSIGNED_TAG, true);
        }
    }

    public static boolean isProfessionUnassigned(EntityVillager villager) {
        return FFDConfig.modernVillagerSystem && villager.getEntityData().func_74767_n(UNASSIGNED_TAG);
    }

    public static void restoreLegacyState(EntityVillager villager) {
        if (FFDConfig.modernVillagerSystem) {
            return;
        }
        NBTTagCompound data = villager.getEntityData();
        boolean wasUnassigned = data.func_74767_n(UNASSIGNED_TAG);
        boolean hadModernTrades = data.func_150297_b("farmers_future_delight:modern_trades", 10);
        data.func_82580_o(UNASSIGNED_TAG);
        data.func_82580_o(BINDING_TAG);
        data.func_82580_o("farmers_future_delight:profession_retention");
        data.func_82580_o("farmers_future_delight:assigned_profession");
        data.func_82580_o("farmers_future_delight:modern_trades");
        data.func_82580_o(FFDTradeConfiguration.getAppliedTag());
        if (hadModernTrades) {
            ObfuscationReflectionHelper.setPrivateValue(EntityVillager.class, (Object)villager, null, (String)"field_70963_i");
        }
        if (!wasUnassigned || villager.getProfessionForge() == null || FFDProfessionWorkstations.getCareerName(villager) != null) {
            return;
        }
        int career = villager.getProfessionForge().getRandomCareer(villager.func_70681_au());
        ObfuscationReflectionHelper.setPrivateValue(EntityVillager.class, (Object)villager, (Object)(career + 1), (String)"field_175563_bv");
        ObfuscationReflectionHelper.setPrivateValue(EntityVillager.class, (Object)villager, (Object)0, (String)"field_175562_bw");
    }

    public static void assignProfession(EntityVillager villager, WorkstationMapping mapping, Random random) {
        if (!FFDConfig.modernVillagerSystem) {
            return;
        }
        VillagerRegistry.VillagerProfession profession = (VillagerRegistry.VillagerProfession)ForgeRegistries.VILLAGER_PROFESSIONS.getValue(mapping.getProfession());
        if (profession == null) {
            return;
        }
        villager.setProfession(profession);
        int careerId = "*".equals(mapping.getCareer()) ? profession.getRandomCareer(random) + 1 : mapping.getCareerId() + 1;
        ObfuscationReflectionHelper.setPrivateValue(EntityVillager.class, (Object)villager, (Object)careerId, (String)"field_175563_bv");
        ObfuscationReflectionHelper.setPrivateValue(EntityVillager.class, (Object)villager, (Object)0, (String)"field_175562_bw");
        ObfuscationReflectionHelper.setPrivateValue(EntityVillager.class, (Object)villager, null, (String)"field_70963_i");
        if ("minecraft".equals(mapping.getProfession().func_110624_b()) || FFDVillagerTypes.MASON.equals((Object)mapping.getProfession())) {
            villager.getEntityData().func_82580_o(UNASSIGNED_TAG);
            FFDVillagerRestocking.enable(villager);
        }
        villager.getEntityData().func_82580_o(UNASSIGNED_TAG);
        FFDVillagerProfessionRetention.release(villager);
        FFDVillagerHomes.wake(villager);
        FFDVillagerTypes.sync(villager);
    }

    public static void completeExistingBinding(EntityVillager villager, WorkstationMapping mapping) {
        if (!FFDConfig.modernVillagerSystem) {
            return;
        }
        if (FFDProfessionWorkstations.getCareerName(villager) == null && !"*".equals(mapping.getCareer())) {
            ObfuscationReflectionHelper.setPrivateValue(EntityVillager.class, (Object)villager, (Object)(mapping.getCareerId() + 1), (String)"field_175563_bv");
        }
        if (FFDProfessionWorkstations.getExistingProfessionMode() != 1) {
            FFDVillagerProfessionRetention.release(villager);
        }
    }

    public static int selectBoundCareer(VillagerRegistry.VillagerProfession profession, Random random, EntityVillager villager) {
        if (!FFDConfig.modernVillagerSystem) {
            return profession.getRandomCareer(random);
        }
        NBTTagCompound binding = villager.getEntityData().func_74775_l(BINDING_TAG);
        if (String.valueOf(profession.getRegistryName()).equals(binding.func_74779_i("profession")) && FFDProfessionWorkstations.getCareerName(villager) != null) {
            try {
                return CAREER_ID.getInt(villager) - 1;
            }
            catch (IllegalAccessException exception) {
                LOGGER.warn("Could not preserve bound villager career", (Throwable)exception);
            }
        }
        return profession.getRandomCareer(random);
    }

    public static void resetUntradedAssignedProfession(EntityVillager villager) {
        if (!FFDConfig.modernVillagerSystem) {
            return;
        }
        FFDVillagerProfessionRetention.initialize(villager);
        if (FFDVillagerProfessionRetention.isProtected(villager)) {
            return;
        }
        NBTTagCompound data = villager.getEntityData();
        String assigned = data.func_74779_i("farmers_future_delight:assigned_profession");
        String profession = String.valueOf(villager.getProfessionForge().getRegistryName());
        if (assigned.isEmpty() || !assigned.equals(profession + "/" + FFDProfessionWorkstations.getCareerName(villager)) && !assigned.equals(profession + "/null") || "minecraft:nitwit".equals(profession) || data.func_74767_n("farmers_future_delight:has_traded") || data.func_74767_n("farmers_future_delight:legacy_trade_history_unknown") || FFDVillagerRestocking.getExperience(villager) != 0) {
            return;
        }
        int careerLevel = (Integer)ObfuscationReflectionHelper.getPrivateValue(EntityVillager.class, (Object)villager, (String)"field_175562_bw");
        if (careerLevel > 1) {
            return;
        }
        MerchantRecipeList recipes = (MerchantRecipeList)ObfuscationReflectionHelper.getPrivateValue(EntityVillager.class, (Object)villager, (String)"field_70963_i");
        if (recipes != null) {
            for (MerchantRecipe recipe : recipes) {
                if (recipe.func_180321_e() == 0) continue;
                return;
            }
        }
        ObfuscationReflectionHelper.setPrivateValue(EntityVillager.class, (Object)villager, null, (String)"field_70963_i");
        ObfuscationReflectionHelper.setPrivateValue(EntityVillager.class, (Object)villager, (Object)0, (String)"field_175563_bv");
        ObfuscationReflectionHelper.setPrivateValue(EntityVillager.class, (Object)villager, (Object)0, (String)"field_175562_bw");
        data.func_82580_o("farmers_future_delight:modern_trades");
        data.func_82580_o(FFDTradeConfiguration.getAppliedTag());
        data.func_82580_o("farmers_future_delight:assigned_profession");
        FFDProfessionWorkstations.markProfessionUnassigned(villager);
        FFDVillagerHomes.wake(villager);
        FFDVillagerTypes.sync(villager);
    }

    public static void rememberBinding(EntityVillager villager, BlockPos position, WorkstationMapping mapping) {
        if (!FFDConfig.modernVillagerSystem) {
            return;
        }
        NBTTagCompound binding = new NBTTagCompound();
        binding.func_74768_a("dimension", villager.field_71093_bK);
        binding.func_74768_a("x", position.func_177958_n());
        binding.func_74768_a("y", position.func_177956_o());
        binding.func_74768_a("z", position.func_177952_p());
        binding.func_74778_a("profession", mapping.getProfession().toString());
        binding.func_74778_a("career", mapping.getCareer());
        villager.getEntityData().func_74782_a(BINDING_TAG, (NBTBase)binding);
    }

    public static void clearBinding(EntityVillager villager) {
        villager.getEntityData().func_82580_o(BINDING_TAG);
    }

    public static synchronized double getChestFallbackShare() {
        FFDProfessionWorkstations.load();
        return 1.0;
    }

    public static synchronized int getExistingProfessionMode() {
        FFDProfessionWorkstations.load();
        return existingProfessionMode;
    }

    private static int countMappings() {
        int count = 0;
        for (List<WorkstationMapping> mappings : BY_PROFESSION.values()) {
            count += mappings.size();
        }
        return count;
    }

    private static void addMapping(WorkstationMapping mapping) {
        List mappings = BY_PROFESSION.computeIfAbsent(mapping.profession, key -> new ArrayList());
        for (int index = 0; index < mappings.size(); ++index) {
            WorkstationMapping existing = (WorkstationMapping)mappings.get(index);
            if (!existing.career.equals(mapping.career)) continue;
            ArrayList<BlockStateMatcher> combined = new ArrayList<BlockStateMatcher>(existing.workstations);
            for (BlockStateMatcher matcher : mapping.workstations) {
                if (combined.contains(matcher)) continue;
                combined.add(matcher);
            }
            mappings.set(index, new WorkstationMapping(mapping.profession, mapping.career, combined));
            return;
        }
        mappings.add(mapping);
    }

    private static void addGeneratedModProfessionDefaults(JsonObject root, JsonArray mappings, File file) {
        LinkedHashMap<String, Object> configured = new LinkedHashMap<String, Object>();
        for (JsonElement element : mappings) {
            try {
                JsonObject entry = element.getAsJsonObject();
                String profession = entry.get("profession").getAsString();
                String career = entry.has("career") ? entry.get("career").getAsString() : "*";
                configured.put(FFDProfessionWorkstations.mappingKey(profession, career), entry);
            }
            catch (RuntimeException entry) {}
        }
        boolean changed = false;
        Collection professions = ForgeRegistries.VILLAGER_PROFESSIONS.getValuesCollection();
        for (String profession : professions) {
            ResourceLocation id = profession.getRegistryName();
            if (id == null || "minecraft".equals(id.func_110624_b())) continue;
            List<String> careers = FFDProfessionWorkstations.careerNames((VillagerRegistry.VillagerProfession)profession);
            if (careers.isEmpty()) {
                careers = Collections.singletonList("*");
            }
            for (String career : careers) {
                if (configured.containsKey(FFDProfessionWorkstations.mappingKey(id.toString(), career)) || configured.containsKey(FFDProfessionWorkstations.mappingKey(id.toString(), "*"))) continue;
                JsonObject entry = new JsonObject();
                entry.addProperty("profession", id.toString());
                if (!"*".equals(career)) {
                    entry.addProperty("career", career);
                }
                entry.addProperty("enabled", Boolean.valueOf(true));
                boolean mason = FFDVillagerTypes.MASON.equals((Object)id);
                entry.addProperty("generatedFallback", Boolean.valueOf(!mason));
                JsonArray workstations = new JsonArray();
                JsonObject chest = new JsonObject();
                chest.addProperty("block", mason ? "farmers_future_delight:stonecutter" : DEFAULT_CHEST);
                workstations.add((JsonElement)chest);
                entry.add("workstations", (JsonElement)workstations);
                mappings.add((JsonElement)entry);
                configured.put(FFDProfessionWorkstations.mappingKey(id.toString(), career), entry);
                changed = true;
            }
        }
        if (!changed) {
            return;
        }
        root.add("mappings", (JsonElement)mappings);
        try {
            Files.write(file.toPath(), GSON.toJson((JsonElement)root).getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
        }
        catch (IOException exception) {
            LOGGER.error("Could not save generated mod profession workstation defaults to {}", (Object)file, (Object)exception);
        }
    }

    public static List<String> careerNames(VillagerRegistry.VillagerProfession profession) {
        VillagerRegistry.VillagerCareer first;
        ArrayList<String> careers = new ArrayList<String>();
        try {
            first = profession.getCareer(0);
        }
        catch (RuntimeException exception) {
            return careers;
        }
        for (int index = 0; index < 1024; ++index) {
            VillagerRegistry.VillagerCareer career;
            try {
                career = profession.getCareer(index);
            }
            catch (RuntimeException exception) {
                break;
            }
            if (index > 0 && career == first) break;
            careers.add(career.getName());
        }
        return careers;
    }

    private static String mappingKey(String profession, String career) {
        return profession + "/" + career;
    }

    static {
        existingProfessionMode = 2;
    }

    private static final class BlockStateMatcher {
        private final Block block;
        @Nullable
        private final Integer metadata;
        private final Map<String, String> properties;

        private BlockStateMatcher(Block block, @Nullable Integer metadata, Map<String, String> properties) {
            this.block = block;
            this.metadata = metadata;
            this.properties = Collections.unmodifiableMap(new LinkedHashMap<String, String>(properties));
        }

        @Nullable
        private static BlockStateMatcher parse(JsonObject entry) {
            IBlockState candidate;
            Integer metadata;
            Item local;
            Block block;
            ResourceLocation id = new ResourceLocation(entry.get("block").getAsString());
            Block block2 = block = ForgeRegistries.BLOCKS.containsKey(id) ? (Block)ForgeRegistries.BLOCKS.getValue(id) : null;
            if (block == null && "farmers_future_delight".equals(id.func_110624_b()) && (local = FFDItems.localBlockItem(id)) instanceof ItemBlock) {
                block = FFDItems.effectiveBlock(((ItemBlock)local).func_179223_d());
            }
            if (block == null || block.getRegistryName() == null) {
                LOGGER.warn("Ignoring unknown workstation block {}", (Object)id);
                return null;
            }
            Integer n = metadata = entry.has("meta") ? Integer.valueOf(entry.get("meta").getAsInt()) : null;
            if (metadata != null && (metadata < 0 || metadata > 15)) {
                throw new IllegalArgumentException("Metadata must be between 0 and 15");
            }
            LinkedHashMap<String, String> properties = new LinkedHashMap<String, String>();
            IBlockState iBlockState = candidate = metadata == null ? block.func_176223_P() : block.func_176203_a(metadata.intValue());
            if (entry.has("properties")) {
                JsonObject configuredProperties = entry.getAsJsonObject("properties");
                for (Map.Entry propertyEntry : configuredProperties.entrySet()) {
                    String name = (String)propertyEntry.getKey();
                    String value = ((JsonElement)propertyEntry.getValue()).getAsString();
                    IProperty<?> property = BlockStateMatcher.findProperty(candidate, name);
                    if (property == null) {
                        throw new IllegalArgumentException("Unknown block state property " + name);
                    }
                    candidate = BlockStateMatcher.withProperty(candidate, property, value);
                    properties.put(name, value);
                }
            }
            if (metadata != null && block.func_176201_c(candidate) != metadata.intValue()) {
                throw new IllegalArgumentException("Metadata and state properties conflict");
            }
            return new BlockStateMatcher(block, metadata, properties);
        }

        private boolean matches(IBlockState state) {
            if (state.func_177230_c() != this.block) {
                return false;
            }
            if (this.metadata != null && this.block.func_176201_c(state) != this.metadata.intValue()) {
                return false;
            }
            for (Map.Entry<String, String> entry : this.properties.entrySet()) {
                IProperty<?> property = BlockStateMatcher.findProperty(state, entry.getKey());
                if (property != null && entry.getValue().equals(state.func_177229_b(property).toString())) continue;
                return false;
            }
            return true;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BlockStateMatcher)) {
                return false;
            }
            BlockStateMatcher matcher = (BlockStateMatcher)other;
            return this.block == matcher.block && Objects.equals(this.metadata, matcher.metadata) && this.properties.equals(matcher.properties);
        }

        public int hashCode() {
            return Objects.hash(this.block, this.metadata, this.properties);
        }

        @Nullable
        private static IProperty<?> findProperty(IBlockState state, String name) {
            for (IProperty property : state.func_177227_a()) {
                if (!property.func_177701_a().equals(name)) continue;
                return property;
            }
            return null;
        }

        private static IBlockState withProperty(IBlockState state, IProperty property, String value) {
            Optional parsed = property.func_185929_b(value);
            if (!parsed.isPresent()) {
                throw new IllegalArgumentException("Invalid value " + value + " for block state property " + property.func_177701_a());
            }
            return state.func_177226_a(property, (Comparable)parsed.get());
        }
    }

    public static final class WorkstationMapping {
        private final ResourceLocation profession;
        private final String career;
        private final List<BlockStateMatcher> workstations;

        private WorkstationMapping(ResourceLocation profession, String career, List<BlockStateMatcher> workstations) {
            this.profession = profession;
            this.career = career;
            this.workstations = Collections.unmodifiableList(new ArrayList<BlockStateMatcher>(workstations));
        }

        public ResourceLocation getProfession() {
            return this.profession;
        }

        public String getCareer() {
            return this.career;
        }

        public List<IBlockState> getMatchingStates() {
            ArrayList<IBlockState> result = new ArrayList<IBlockState>();
            for (BlockStateMatcher matcher : this.workstations) {
                for (IBlockState state : matcher.block.func_176194_O().func_177619_a()) {
                    if (!matcher.matches(state) || result.contains(state)) continue;
                    result.add(state);
                }
            }
            return Collections.unmodifiableList(result);
        }

        public int getCareerId() {
            VillagerRegistry.VillagerProfession registered = (VillagerRegistry.VillagerProfession)ForgeRegistries.VILLAGER_PROFESSIONS.getValue(this.profession);
            if (registered == null || "*".equals(this.career)) {
                return 0;
            }
            List<String> names = FFDProfessionWorkstations.careerNames(registered);
            return names.indexOf(this.career);
        }

        public boolean matchesCareer(@Nullable String candidate) {
            return candidate == null || "*".equals(this.career) || this.career.equals(candidate);
        }

        public boolean matches(IBlockState state) {
            for (BlockStateMatcher matcher : this.workstations) {
                if (!matcher.matches(state)) continue;
                return true;
            }
            return false;
        }

        public boolean usesOrdinaryChestFallback() {
            if (this.workstations.isEmpty()) {
                return false;
            }
            for (BlockStateMatcher matcher : this.workstations) {
                if (FFDProfessionWorkstations.DEFAULT_CHEST.equals(matcher.block.getRegistryName().toString())) continue;
                return false;
            }
            return true;
        }
    }
}

