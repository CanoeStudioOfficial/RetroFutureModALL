/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.CommandException
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.command.WrongUsageException
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.FurnaceRecipes
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraftforge.fluids.Fluid
 *  net.minecraftforge.fluids.FluidStack
 *  net.minecraftforge.fml.common.Loader
 *  net.minecraftforge.fml.common.ModContainer
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  net.minecraftforge.oredict.OreDictionary
 */
package xy177.farmersfuturedelight.common.command;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.oredict.OreDictionary;
import xy177.farmersfuturedelight.common.registry.FFDCustomRawOres;
import xy177.farmersfuturedelight.common.registry.FFDRawOres;

public final class CommandRawOre
extends CommandBase {
    private static final Pattern MATERIAL_PATTERN = Pattern.compile("[a-z0-9][a-z0-9_]{0,47}");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Set<String> BUILT_IN = Collections.unmodifiableSet(new HashSet<String>(Arrays.asList(FFDRawOres.NAMES)));
    private static final Set<String> EXCLUDED_MATERIALS = Collections.unmodifiableSet(new HashSet<String>(Arrays.asList("ancientdebris", "ancient_debris", "debris", "netherite", "netheritescrap", "netherite_scrap")));
    private static final String[] PRODUCT_PREFIXES = new String[]{"ingot", "gem", "dust", "crystal", "nugget"};
    private static final Map<String, Map<String, String>> LOCALIZATION_CACHE = new HashMap<String, Map<String, String>>();

    public String func_71517_b() {
        return "ffd_rawore";
    }

    public String func_71518_a(ICommandSender sender) {
        return "/ffd_rawore <scan|generate> [all]";
    }

    public int func_82362_a() {
        return 2;
    }

    public void func_184881_a(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
        if (args.length < 1 || args.length > 2 || !"scan".equalsIgnoreCase(args[0]) && !"generate".equalsIgnoreCase(args[0]) || args.length == 2 && !"all".equalsIgnoreCase(args[1])) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        boolean all = args.length == 2;
        List<Candidate> candidates = CommandRawOre.scanCandidates(all);
        if ("scan".equalsIgnoreCase(args[0])) {
            CommandRawOre.sendScanSummary(sender, candidates, all);
            return;
        }
        CommandRawOre.generate(sender, candidates, all);
    }

    public List<String> func_184883_a(MinecraftServer server, ICommandSender sender, String[] args, BlockPos targetPos) {
        if (args.length == 1) {
            return CommandRawOre.func_71530_a((String[])args, (String[])new String[]{"scan", "generate"});
        }
        if (args.length == 2 && ("scan".equalsIgnoreCase(args[0]) || "generate".equalsIgnoreCase(args[0]))) {
            return CommandRawOre.func_71530_a((String[])args, (String[])new String[]{"all"});
        }
        return Collections.emptyList();
    }

    private static List<Candidate> scanCandidates(boolean all) {
        LinkedHashMap<String, Candidate> candidates = new LinkedHashMap<String, Candidate>();
        Object[] names = OreDictionary.getOreNames();
        Arrays.sort(names);
        for (Object oreName : names) {
            List<ItemStack> valid;
            String material;
            if (oreName == null || !((String)oreName).startsWith("ore") || ((String)oreName).length() <= 3 || (material = CommandRawOre.canonicalMaterial(((String)oreName).substring(3))) == null || BUILT_IN.contains(material) || (valid = CommandRawOre.validSourceStacks((List<ItemStack>)OreDictionary.getOres((String)oreName))).isEmpty() || CommandRawOre.isExcludedOre((String)oreName, material, valid)) continue;
            Candidate candidate = (Candidate)candidates.get(material);
            if (candidate == null) {
                candidate = new Candidate(material);
                candidates.put(material, candidate);
            }
            candidate.oreNames.add(oreName);
            for (ItemStack stack : valid) {
                candidate.addSource(stack);
            }
        }
        ArrayList<Candidate> result = new ArrayList<Candidate>(candidates.values());
        for (Candidate candidate : result) {
            candidate.resolve(all);
        }
        Collections.sort(result, Comparator.comparing(value -> ((Candidate)value).material));
        return result;
    }

    private static List<ItemStack> validSourceStacks(List<ItemStack> stacks) {
        LinkedHashMap<String, ItemStack> unique = new LinkedHashMap<String, ItemStack>();
        for (ItemStack stack : stacks) {
            ResourceLocation blockName;
            if (stack == null || stack.func_190926_b() || !(stack.func_77973_b() instanceof ItemBlock)) continue;
            Block block = Block.func_149634_a((Item)stack.func_77973_b());
            ResourceLocation itemName = stack.func_77973_b().getRegistryName();
            ResourceLocation resourceLocation = blockName = block == null ? null : block.getRegistryName();
            if (block == null || itemName == null || blockName == null || !ForgeRegistries.ITEMS.containsKey(itemName) || !ForgeRegistries.BLOCKS.containsKey(blockName)) continue;
            unique.put(CommandRawOre.stackKey(stack), stack.func_77946_l());
        }
        return new ArrayList<ItemStack>(unique.values());
    }

    private static String canonicalMaterial(String suffix) {
        if (suffix == null || suffix.isEmpty()) {
            return null;
        }
        String material = suffix.replaceAll("[^A-Za-z0-9]+", "_").toLowerCase(Locale.ROOT).replaceAll("_+", "_");
        while (material.startsWith("_")) {
            material = material.substring(1);
        }
        while (material.endsWith("_")) {
            material = material.substring(0, material.length() - 1);
        }
        if ("aluminum".equals(material)) {
            material = "aluminium";
        } else if ("chrome".equals(material)) {
            material = "chromium";
        } else if ("mythril".equals(material)) {
            material = "mithril";
        } else if ("rose_gold".equals(material)) {
            material = "rosegold";
        }
        return MATERIAL_PATTERN.matcher(material).matches() ? material : null;
    }

    private static boolean isExcludedOre(String oreName, String material, List<ItemStack> sources) {
        String normalizedOreName = oreName.toLowerCase(Locale.ROOT).replace("_", "");
        if (EXCLUDED_MATERIALS.contains(material) || "oreancientdebris".equals(normalizedOreName) || "orenetherite".equals(normalizedOreName) || "orenetheritescrap".equals(normalizedOreName)) {
            return true;
        }
        for (ItemStack source : sources) {
            String path;
            ResourceLocation name = source.func_77973_b().getRegistryName();
            if (name == null || !(path = name.func_110623_a().toLowerCase(Locale.ROOT).replace("_", "")).contains("ancientdebris") && !path.contains("netheritescrap")) continue;
            return true;
        }
        return false;
    }

    private static boolean isExcludedStack(ItemStack stack) {
        if (stack == null || stack.func_190926_b() || stack.func_77973_b().getRegistryName() == null) {
            return false;
        }
        String path = stack.func_77973_b().getRegistryName().func_110623_a().toLowerCase(Locale.ROOT).replace("_", "");
        return path.contains("ancientdebris") || path.contains("netheritescrap");
    }

    private static boolean externalRawOreExists(String material) {
        ResourceLocation itemName = new ResourceLocation("raw_" + material);
        for (Item item : ForgeRegistries.ITEMS) {
            ResourceLocation name = item.getRegistryName();
            if (name == null || !itemName.func_110623_a().equals(name.func_110623_a()) || "farmers_future_delight".equals(name.func_110624_b())) continue;
            return true;
        }
        return false;
    }

    private static List<ProductMatch> productMatches(ItemStack output, String material) {
        ArrayList<ProductMatch> matches = new ArrayList<ProductMatch>();
        block0: for (String oreName : OreDictionary.getOreNames()) {
            String category = CommandRawOre.productCategory(oreName);
            if (category == null || !material.equals(CommandRawOre.canonicalMaterial(oreName.substring(category.length())))) continue;
            for (ItemStack candidate : OreDictionary.getOres((String)oreName)) {
                if (!CommandRawOre.sameItem(candidate, output)) continue;
                matches.add(new ProductMatch(category, oreName));
                continue block0;
            }
        }
        Collections.sort(matches, Comparator.comparingInt(value -> CommandRawOre.categoryRank(((ProductMatch)value).category)));
        return matches;
    }

    private static ProductMatch findDictionaryProduct(String material, boolean all) {
        LinkedHashMap<String, ProductMatch> byStack = new LinkedHashMap<String, ProductMatch>();
        for (String oreName : OreDictionary.getOreNames()) {
            List<ItemStack> stacks;
            String category = CommandRawOre.productCategory(oreName);
            if (category == null || !all && !"ingot".equals(category) || !material.equals(CommandRawOre.canonicalMaterial(oreName.substring(category.length()))) || (stacks = CommandRawOre.validItemStacks((List<ItemStack>)OreDictionary.getOres((String)oreName))).size() != 1) continue;
            ItemStack stack = stacks.get(0);
            byStack.put(CommandRawOre.stackKey(stack), new ProductMatch(category, oreName, stack));
        }
        if (byStack.size() != 1) {
            return null;
        }
        ProductMatch result = (ProductMatch)byStack.values().iterator().next();
        result.selector = "oredict:" + result.oreName;
        return result;
    }

    private static List<ItemStack> validItemStacks(List<ItemStack> stacks) {
        LinkedHashMap<String, ItemStack> unique = new LinkedHashMap<String, ItemStack>();
        for (ItemStack stack : stacks) {
            if (stack == null || stack.func_190926_b() || stack.func_77973_b() == Items.field_190931_a || stack.func_77973_b().getRegistryName() == null) continue;
            unique.put(CommandRawOre.stackKey(stack), stack.func_77946_l());
        }
        return new ArrayList<ItemStack>(unique.values());
    }

    private static List<ItemStack> noSilkTouchDrops(ItemStack source) {
        IBlockState state;
        if (source == null || source.func_190926_b() || !(source.func_77973_b() instanceof ItemBlock)) {
            return Collections.emptyList();
        }
        Block block = Block.func_149634_a((Item)source.func_77973_b());
        if (block == null) {
            return Collections.emptyList();
        }
        try {
            state = block.func_176203_a(source.func_77960_j());
        }
        catch (Throwable error) {
            state = block.func_176223_P();
        }
        LinkedHashMap<String, ItemStack> drops = new LinkedHashMap<String, ItemStack>();
        for (int seed = 0; seed < 4; ++seed) {
            try {
                int metadata;
                ItemStack drop;
                Item item = block.func_180660_a(state, new Random(seed), 0);
                if (item == null || item == Items.field_190931_a || (drop = new ItemStack(item, 1, metadata = block.func_180651_a(state))).func_190926_b() || drop.func_77973_b().getRegistryName() == null) continue;
                drops.put(CommandRawOre.stackKey(drop), drop);
                continue;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return new ArrayList<ItemStack>(drops.values());
    }

    private static boolean isIntermediateDrop(ItemStack drop) {
        ItemStack result = FurnaceRecipes.func_77602_a().func_151395_a(drop);
        return result != null && !result.func_190926_b() && !CommandRawOre.sameItem(result, drop);
    }

    private static String productCategory(String oreName) {
        for (String prefix : PRODUCT_PREFIXES) {
            if (!oreName.startsWith(prefix) || oreName.length() <= prefix.length()) continue;
            return prefix;
        }
        return null;
    }

    private static int categoryRank(String category) {
        for (int i = 0; i < PRODUCT_PREFIXES.length; ++i) {
            if (!PRODUCT_PREFIXES[i].equals(category)) continue;
            return i;
        }
        return Integer.MAX_VALUE;
    }

    private static boolean sameItem(ItemStack first, ItemStack second) {
        return first != null && second != null && !first.func_190926_b() && !second.func_190926_b() && first.func_77973_b() == second.func_77973_b() && first.func_77960_j() == second.func_77960_j();
    }

    private static String stackKey(ItemStack stack) {
        ResourceLocation name = stack.func_77973_b().getRegistryName();
        return (name == null ? "?" : name.toString()) + "@" + stack.func_77960_j();
    }

    private static String itemSelector(ItemStack stack) {
        ResourceLocation name = stack.func_77973_b().getRegistryName();
        return "item:" + name + "@" + stack.func_77960_j();
    }

    private static void sendScanSummary(ICommandSender sender, List<Candidate> candidates, boolean all) {
        Summary summary = CommandRawOre.summarize(candidates, all, false);
        CommandRawOre.send(sender, all ? "commands.farmers_future_delight.rawore.scan_mode_all" : "commands.farmers_future_delight.rawore.scan_mode_default", new Object[0]);
        CommandRawOre.send(sender, "commands.farmers_future_delight.rawore.candidates", candidates.size());
        CommandRawOre.send(sender, "commands.farmers_future_delight.rawore.summary", summary.high, summary.medium, summary.low);
        for (Candidate candidate : candidates) {
            if (candidate.resolution.status == Status.HIGH) continue;
            CommandRawOre.send(sender, "commands.farmers_future_delight.rawore.candidate_reason", candidate.material, candidate.resolution.reason.component());
        }
    }

    private static void generate(ICommandSender sender, List<Candidate> candidates, boolean all) {
        File definitionDirectory = FFDCustomRawOres.definitionDirectory();
        File generationDirectory = FFDCustomRawOres.generationDirectory();
        if (definitionDirectory == null || generationDirectory == null) {
            CommandRawOre.send(sender, "commands.farmers_future_delight.rawore.config_uninitialized", new Object[0]);
            return;
        }
        File drafts = new File(generationDirectory, "drafts");
        File reports = new File(generationDirectory, "reports");
        if (!definitionDirectory.exists()) {
            definitionDirectory.mkdirs();
        }
        if (!drafts.exists()) {
            drafts.mkdirs();
        }
        if (!reports.exists()) {
            reports.mkdirs();
        }
        Summary summary = CommandRawOre.summarize(candidates, all, true);
        StringBuilder report = new StringBuilder();
        report.append("Farmer's Future Delight raw ore generation report\n");
        report.append("Mode: ").append(all ? "all" : "default").append('\n');
        for (Candidate candidate : candidates) {
            File output;
            if (candidate.resolution.status == Status.HIGH) {
                output = new File(definitionDirectory, candidate.material + ".json");
                if (output.exists() || FFDCustomRawOres.get(candidate.material) != null) {
                    summary.existing++;
                    report.append("EXISTING ").append(candidate.material).append('\n');
                    continue;
                }
                try {
                    CommandRawOre.writeDefinition(output, candidate);
                    summary.generated++;
                    report.append("GENERATED ").append(candidate.material).append('\n');
                }
                catch (Exception error) {
                    summary.low++;
                    report.append("ERROR ").append(candidate.material).append(": ").append(error.getMessage()).append('\n');
                }
                continue;
            }
            if (candidate.resolution.status == Status.MEDIUM) {
                output = new File(drafts, "_" + candidate.material + ".json");
                if (!output.exists()) {
                    try {
                        CommandRawOre.writeDefinition(output, candidate);
                        report.append("DRAFT ").append(candidate.material).append('\n');
                    }
                    catch (Exception error) {
                        report.append("DRAFT_ERROR ").append(candidate.material).append(": ").append(error.getMessage()).append('\n');
                    }
                    continue;
                }
                report.append("DRAFT_EXISTS ").append(candidate.material).append('\n');
                continue;
            }
            report.append("REPORT ").append(candidate.material).append(": ").append(candidate.resolution.reason.reportText()).append('\n');
        }
        report.insert(report.indexOf("Mode:"), "Generated: " + summary.generated + "\n").insert(report.indexOf("Mode:"), "Drafts: " + summary.medium + "\n").insert(report.indexOf("Mode:"), "Reports: " + summary.low + "\n");
        File reportFile = new File(reports, "raw_ore_generation_" + new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.ROOT).format(new Date()) + ".txt");
        try (OutputStreamWriter writer = new OutputStreamWriter((OutputStream)new FileOutputStream(reportFile), StandardCharsets.UTF_8);){
            writer.write(report.toString());
        }
        catch (Exception error) {
            CommandRawOre.send(sender, "commands.farmers_future_delight.rawore.report_write_failed", error.getMessage());
        }
        CommandRawOre.send(sender, "commands.farmers_future_delight.rawore.generation_complete", summary.generated, summary.medium, summary.low, summary.existing);
        CommandRawOre.send(sender, "commands.farmers_future_delight.rawore.definition_directory", definitionDirectory.getPath());
        CommandRawOre.send(sender, "commands.farmers_future_delight.rawore.generation_directory", generationDirectory.getPath());
        CommandRawOre.send(sender, "commands.farmers_future_delight.rawore.restart_required", new Object[0]);
    }

    private static Summary summarize(List<Candidate> candidates, boolean all, boolean writing) {
        Summary summary = new Summary();
        for (Candidate candidate : candidates) {
            if (candidate.resolution.status == Status.HIGH) {
                if (writing) continue;
                summary.high++;
                continue;
            }
            if (candidate.resolution.status == Status.MEDIUM) {
                summary.medium++;
                continue;
            }
            summary.low++;
        }
        return summary;
    }

    private static void writeDefinition(File file, Candidate candidate) throws Exception {
        JsonObject json = new JsonObject();
        json.addProperty("material", candidate.material);
        JsonArray ores = new JsonArray();
        for (String oreName : candidate.oreNames) {
            ores.add("oredict:" + oreName);
        }
        json.add("ores", (JsonElement)ores);
        json.addProperty("smeltResult", candidate.resolution.selector);
        json.addProperty("color", "auto");
        JsonObject lang = new JsonObject();
        Map<String, String> productNames = CommandRawOre.localizedNames(candidate.resolution.stack);
        String englishName = productNames.get("en_us");
        if (englishName == null || englishName.trim().isEmpty()) {
            englishName = CommandRawOre.humanize(candidate.material);
        }
        String category = CommandRawOre.productCategoryFor(candidate.resolution.stack, candidate.material);
        englishName = CommandRawOre.stripProductSuffix(englishName, category, "en_us");
        lang.addProperty("en_us", CommandRawOre.generatedName("en_us", "item.farmers_future_delight.raw_ore.generated", englishName));
        String chineseName = productNames.get("zh_cn");
        if (chineseName != null && !chineseName.trim().isEmpty()) {
            chineseName = CommandRawOre.stripProductSuffix(chineseName, category, "zh_cn");
            lang.addProperty("zh_cn", CommandRawOre.generatedName("zh_cn", "item.farmers_future_delight.raw_ore.generated", chineseName));
        }
        json.add("lang", (JsonElement)lang);
        JsonObject blockLang = new JsonObject();
        blockLang.addProperty("en_us", CommandRawOre.generatedName("en_us", "tile.farmers_future_delight.raw_ore_block.generated", englishName));
        if (chineseName != null && !chineseName.trim().isEmpty()) {
            blockLang.addProperty("zh_cn", CommandRawOre.generatedName("zh_cn", "tile.farmers_future_delight.raw_ore_block.generated", chineseName));
        }
        json.add("blockLang", (JsonElement)blockLang);
        try (OutputStreamWriter writer = new OutputStreamWriter((OutputStream)new FileOutputStream(file), StandardCharsets.UTF_8);){
            GSON.toJson((JsonElement)json, (Appendable)writer);
        }
    }

    private static String humanize(String material) {
        String[] parts = material.split("_");
        StringBuilder result = new StringBuilder();
        for (String part : parts) {
            if (part.isEmpty()) continue;
            if (result.length() > 0) {
                result.append(' ');
            }
            result.append(Character.toUpperCase(part.charAt(0))).append(part.substring(1));
        }
        return result.toString();
    }

    private static String productCategoryFor(ItemStack stack, String material) {
        List<ProductMatch> matches = CommandRawOre.productMatches(stack, material);
        return matches.isEmpty() ? null : matches.get(0).category;
    }

    private static String stripProductSuffix(String name, String category, String language) {
        String[] values;
        if (name == null || name.trim().isEmpty() || category == null) {
            return name;
        }
        String suffixes = CommandRawOre.languageTranslations("farmers_future_delight", language).get("item.farmers_future_delight.raw_ore.generated.suffix." + category);
        if (suffixes == null || suffixes.trim().isEmpty()) {
            return name;
        }
        String result = name.trim();
        for (String value : values = suffixes.split("\\|")) {
            String suffix = value.trim();
            if (suffix.isEmpty() || !CommandRawOre.endsWithLocalized(result, suffix, language)) continue;
            result = result.substring(0, result.length() - suffix.length()).trim();
            break;
        }
        return result.isEmpty() ? name.trim() : result;
    }

    private static boolean endsWithLocalized(String value, String suffix, String language) {
        if (language != null && language.toLowerCase(Locale.ROOT).startsWith("en")) {
            return value.toLowerCase(Locale.ROOT).endsWith(suffix.toLowerCase(Locale.ROOT));
        }
        return value.endsWith(suffix);
    }

    private static String generatedName(String language, String key, String name) {
        String template = CommandRawOre.languageTranslations("farmers_future_delight", language).get(key);
        if (template == null || template.trim().isEmpty()) {
            return name;
        }
        return String.format(Locale.ROOT, template, name);
    }

    private static Map<String, String> localizedNames(ItemStack stack) {
        LinkedHashMap<String, String> result = new LinkedHashMap<String, String>();
        if (stack == null || stack.func_190926_b() || stack.func_77973_b().getRegistryName() == null) {
            return result;
        }
        ResourceLocation registryName = stack.func_77973_b().getRegistryName();
        block0: for (String language : new String[]{"en_us", "zh_cn"}) {
            Map<String, String> translations = CommandRawOre.languageTranslations(registryName.func_110624_b(), language);
            for (String key : CommandRawOre.localizationKeys(stack)) {
                String value = translations.get(key);
                if (value == null || value.trim().isEmpty()) continue;
                result.put(language, value.trim());
                continue block0;
            }
        }
        return result;
    }

    private static List<String> localizationKeys(ItemStack stack) {
        ResourceLocation name;
        String itemUnlocalized;
        LinkedHashSet<String> keys = new LinkedHashSet<String>();
        String unlocalized = stack.func_77977_a();
        if (unlocalized != null && !unlocalized.isEmpty()) {
            keys.add(unlocalized + ".name");
        }
        if ((itemUnlocalized = stack.func_77973_b().func_77667_c(stack)) != null && !itemUnlocalized.isEmpty()) {
            keys.add(itemUnlocalized + ".name");
        }
        if ((name = stack.func_77973_b().getRegistryName()) != null) {
            keys.add("item." + name.func_110624_b() + "." + name.func_110623_a() + ".name");
            keys.add("tile." + name.func_110624_b() + "." + name.func_110623_a() + ".name");
        }
        return new ArrayList<String>(keys);
    }

    private static Map<String, String> languageTranslations(String domain, String language) {
        String cacheKey = domain + "|" + language;
        Map<String, String> cached = LOCALIZATION_CACHE.get(cacheKey);
        if (cached != null) {
            return cached;
        }
        LinkedHashMap<String, String> translations = new LinkedHashMap<String, String>();
        String prefix = "assets/" + domain.toLowerCase(Locale.ROOT) + "/lang/";
        try {
            for (ModContainer container : Loader.instance().getActiveModList()) {
                File source = container.getSource();
                if (source == null || !source.exists()) continue;
                if (source.isDirectory()) {
                    File file = new File(source, prefix + language + ".lang");
                    if (!file.isFile()) continue;
                    CommandRawOre.readLang(CommandRawOre.fileInput(file), translations);
                    continue;
                }
                ZipFile zip = new ZipFile(source);
                Throwable throwable = null;
                try {
                    ZipEntry entry = CommandRawOre.findLanguageEntry(zip, prefix, language);
                    if (entry == null) continue;
                    InputStream input = zip.getInputStream(entry);
                    Throwable throwable2 = null;
                    try {
                        CommandRawOre.readLang(input, translations);
                    }
                    catch (Throwable throwable3) {
                        throwable2 = throwable3;
                        throw throwable3;
                    }
                    finally {
                        if (input == null) continue;
                        if (throwable2 != null) {
                            try {
                                input.close();
                            }
                            catch (Throwable throwable4) {
                                throwable2.addSuppressed(throwable4);
                            }
                            continue;
                        }
                        input.close();
                    }
                }
                catch (Throwable throwable5) {
                    throwable = throwable5;
                    throw throwable5;
                }
                finally {
                    if (zip == null) continue;
                    if (throwable != null) {
                        try {
                            zip.close();
                        }
                        catch (Throwable throwable6) {
                            throwable.addSuppressed(throwable6);
                        }
                        continue;
                    }
                    zip.close();
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        Map<String, String> immutable = Collections.unmodifiableMap(translations);
        LOCALIZATION_CACHE.put(cacheKey, immutable);
        return immutable;
    }

    private static ZipEntry findLanguageEntry(ZipFile zip, String prefix, String language) {
        String expected = (prefix + language + ".lang").toLowerCase(Locale.ROOT);
        Enumeration<? extends ZipEntry> entries = zip.entries();
        while (entries.hasMoreElements()) {
            ZipEntry entry = entries.nextElement();
            if (!entry.getName().toLowerCase(Locale.ROOT).equals(expected)) continue;
            return entry;
        }
        return null;
    }

    private static InputStream fileInput(File file) throws Exception {
        return new FileInputStream(file);
    }

    private static void readLang(InputStream input, Map<String, String> translations) throws Exception {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8));){
            String line;
            while ((line = reader.readLine()) != null) {
                int separator;
                if (line.length() > 0 && line.charAt(0) == '\ufeff') {
                    line = line.substring(1);
                }
                if ((line = line.trim()).isEmpty() || line.startsWith("#") || line.startsWith("//") || (separator = line.indexOf(61)) <= 0) continue;
                String key = line.substring(0, separator).trim();
                String value = line.substring(separator + 1).trim();
                if (key.isEmpty() || value.isEmpty()) continue;
                translations.put(key, value);
            }
        }
    }

    private static void send(ICommandSender sender, String key, Object ... args) {
        TextComponentTranslation message = new TextComponentTranslation(key, args);
        sender.func_145747_a(new TextComponentString("[FFD] ").func_150257_a((ITextComponent)message));
    }

    private static TinkerProduct findTinkerIngot(List<ItemStack> sources, String material) {
        try {
            Class<?> registry = Class.forName("slimeknights.tconstruct.library.TinkerRegistry");
            Class<?> smeltery = Class.forName("slimeknights.tconstruct.smeltery.TinkerSmeltery");
            Object castValue = CommandRawOre.staticField(smeltery, "castIngot");
            if (!(castValue instanceof ItemStack) || ((ItemStack)castValue).func_190926_b()) {
                return null;
            }
            ItemStack cast = (ItemStack)castValue;
            Fluid commonFluid = null;
            ItemStack commonOutput = ItemStack.field_190927_a;
            for (ItemStack source : sources) {
                Object melting = CommandRawOre.invokeStatic(registry, "getMelting", source);
                FluidStack fluidStack = CommandRawOre.asFluidStack(CommandRawOre.invoke(melting, "getResult", new Object[0]));
                if (fluidStack == null || fluidStack.getFluid() == null) {
                    return null;
                }
                Fluid fluid = fluidStack.getFluid();
                if (commonFluid != null && commonFluid != fluid) {
                    return null;
                }
                commonFluid = fluid;
                Object casting = CommandRawOre.invokeStatic(registry, "getTableCasting", cast, fluid);
                if (casting == null) {
                    return null;
                }
                ItemStack output = CommandRawOre.asItemStack(CommandRawOre.invoke(casting, "getResult", cast, fluid));
                if (output.func_190926_b()) {
                    output = CommandRawOre.asItemStack(CommandRawOre.invoke(casting, "getResult", new Object[0]));
                }
                if (output.func_190926_b() || CommandRawOre.isExcludedStack(output)) {
                    return null;
                }
                if (commonOutput.func_190926_b()) {
                    commonOutput = output.func_77946_l();
                    continue;
                }
                if (CommandRawOre.sameItem(commonOutput, output)) continue;
                return null;
            }
            if (commonOutput.func_190926_b()) {
                return null;
            }
            boolean ingot = false;
            for (ProductMatch match : CommandRawOre.productMatches(commonOutput, material)) {
                if (!"ingot".equals(match.category)) continue;
                ingot = true;
                break;
            }
            return ingot ? new TinkerProduct(CommandRawOre.itemSelector(commonOutput), commonOutput) : null;
        }
        catch (Throwable ignored) {
            return null;
        }
    }

    private static FluidStack asFluidStack(Object value) {
        return value instanceof FluidStack ? ((FluidStack)value).copy() : null;
    }

    private static ItemStack asItemStack(Object value) {
        return value instanceof ItemStack && !((ItemStack)value).func_190926_b() ? ((ItemStack)value).func_77946_l() : ItemStack.field_190927_a;
    }

    private static Object staticField(Class<?> type, String name) throws ReflectiveOperationException {
        Field field = type.getField(name);
        return field.get(null);
    }

    private static Object invokeStatic(Class<?> type, String name, Object ... args) {
        for (Method method : type.getMethods()) {
            if (!Modifier.isStatic(method.getModifiers()) || !method.getName().equals(name) || method.getParameterTypes().length != args.length || !CommandRawOre.matches(method.getParameterTypes(), args)) continue;
            try {
                return method.invoke(null, args);
            }
            catch (ReflectiveOperationException ignored) {
                return null;
            }
        }
        return null;
    }

    private static Object invoke(Object target, String name, Object ... args) {
        if (target == null) {
            return null;
        }
        for (Method method : target.getClass().getMethods()) {
            if (!method.getName().equals(name) || method.getParameterTypes().length != args.length || !CommandRawOre.matches(method.getParameterTypes(), args)) continue;
            try {
                return method.invoke(target, args);
            }
            catch (ReflectiveOperationException ignored) {
                return null;
            }
        }
        return null;
    }

    private static boolean matches(Class<?>[] parameterTypes, Object[] args) {
        for (int i = 0; i < parameterTypes.length; ++i) {
            if (args[i] == null || !(parameterTypes[i].isPrimitive() ? !CommandRawOre.primitiveWrapper(parameterTypes[i]).isInstance(args[i]) : !parameterTypes[i].isInstance(args[i]))) continue;
            return false;
        }
        return true;
    }

    private static Class<?> primitiveWrapper(Class<?> primitive) {
        if (primitive == Integer.TYPE) {
            return Integer.class;
        }
        if (primitive == Boolean.TYPE) {
            return Boolean.class;
        }
        if (primitive == Float.TYPE) {
            return Float.class;
        }
        if (primitive == Double.TYPE) {
            return Double.class;
        }
        if (primitive == Long.TYPE) {
            return Long.class;
        }
        if (primitive == Short.TYPE) {
            return Short.class;
        }
        if (primitive == Byte.TYPE) {
            return Byte.class;
        }
        if (primitive == Character.TYPE) {
            return Character.class;
        }
        return primitive;
    }

    private static final class Reason {
        private final String key;
        private final Object[] args;

        private Reason(String key, Object[] args) {
            this.key = key;
            this.args = args;
        }

        private static Reason of(String key, Object ... args) {
            return new Reason(key, args == null ? new Object[]{} : (Object[])args.clone());
        }

        private ITextComponent component() {
            return new TextComponentTranslation(this.key, this.args);
        }

        private String reportText() {
            String template = (String)CommandRawOre.languageTranslations("farmers_future_delight", "en_us").get(this.key);
            if (template == null || template.trim().isEmpty()) {
                return this.key;
            }
            try {
                return String.format(Locale.ROOT, template, this.args);
            }
            catch (RuntimeException error) {
                return this.key;
            }
        }
    }

    private static final class Resolution {
        private final Status status;
        private final String selector;
        private final ItemStack stack;
        private final Reason reason;

        private Resolution(Status status, String selector, ItemStack stack, Reason reason) {
            this.status = status;
            this.selector = selector;
            this.stack = stack;
            this.reason = reason;
        }

        private static Resolution low(String key, Object ... args) {
            return new Resolution(Status.LOW, null, ItemStack.field_190927_a, Reason.of(key, args));
        }
    }

    private static final class TinkerProduct {
        private final String selector;
        private final ItemStack stack;

        private TinkerProduct(String selector, ItemStack stack) {
            this.selector = selector;
            this.stack = stack;
        }
    }

    private static final class ProductMatch {
        private final String category;
        private final String oreName;
        private ItemStack stack;
        private String selector;

        private ProductMatch(String category, String oreName) {
            this(category, oreName, ItemStack.field_190927_a);
        }

        private ProductMatch(String category, String oreName, ItemStack stack) {
            this.category = category;
            this.oreName = oreName;
            this.stack = stack;
        }
    }

    private static final class Candidate {
        private final String material;
        private final Set<String> oreNames = new LinkedHashSet<String>();
        private final Map<String, ItemStack> sources = new LinkedHashMap<String, ItemStack>();
        private Resolution resolution;

        private Candidate(String material) {
            this.material = material;
        }

        private void addSource(ItemStack stack) {
            this.sources.put(CommandRawOre.stackKey(stack), stack.func_77946_l());
        }

        private void resolve(boolean all) {
            TinkerProduct tinker;
            if (FFDCustomRawOres.get(this.material) != null) {
                this.resolution = Resolution.low("commands.farmers_future_delight.rawore.reason.custom_definition", new Object[0]);
                return;
            }
            if (CommandRawOre.externalRawOreExists(this.material)) {
                this.resolution = Resolution.low("commands.farmers_future_delight.rawore.reason.external_raw_ore", new Object[]{this.material});
                return;
            }
            ArrayList<ItemStack> directDrops = new ArrayList<ItemStack>();
            ArrayList<ItemStack> sourceStacks = new ArrayList<ItemStack>(this.sources.values());
            for (ItemStack source : sourceStacks) {
                List variants = CommandRawOre.noSilkTouchDrops(source);
                if (variants.size() != 1) {
                    this.resolution = Resolution.low(variants.isEmpty() ? "commands.farmers_future_delight.rawore.reason.no_stable_drop" : "commands.farmers_future_delight.rawore.reason.multiple_drops", new Object[0]);
                    return;
                }
                ItemStack directDrop = (ItemStack)variants.get(0);
                if (!CommandRawOre.sameItem(directDrop, source) && CommandRawOre.isIntermediateDrop(directDrop)) {
                    this.resolution = Resolution.low("commands.farmers_future_delight.rawore.reason.intermediate_drop", new Object[0]);
                    return;
                }
                directDrops.add(directDrop);
            }
            ArrayList<ItemStack> outputs = new ArrayList<ItemStack>();
            boolean complete = true;
            for (ItemStack source : this.sources.values()) {
                ItemStack output = FurnaceRecipes.func_77602_a().func_151395_a(source);
                if (output == null || output.func_190926_b()) {
                    complete = false;
                    continue;
                }
                if (CommandRawOre.isExcludedStack(output)) {
                    this.resolution = Resolution.low("commands.farmers_future_delight.rawore.reason.excluded_chain", new Object[0]);
                    return;
                }
                if (Candidate.contains(outputs, output)) continue;
                outputs.add(output.func_77946_l());
            }
            TinkerProduct tinkerProduct = tinker = !all && Candidate.allDirectDropsAreSources(directDrops, sourceStacks) ? CommandRawOre.findTinkerIngot(sourceStacks, this.material) : null;
            if (outputs.size() > 1) {
                this.resolution = tinker != null ? new Resolution(Status.HIGH, tinker.selector, tinker.stack, Reason.of("commands.farmers_future_delight.rawore.reason.tinker_ingot", new Object[0])) : Resolution.low("commands.farmers_future_delight.rawore.reason.inconsistent_furnace", new Object[0]);
                return;
            }
            if (outputs.size() == 1) {
                ItemStack output = (ItemStack)outputs.get(0);
                List matches = CommandRawOre.productMatches(output, this.material);
                if (!matches.isEmpty()) {
                    ProductMatch match = (ProductMatch)matches.get(0);
                    if (!all && !"ingot".equals(match.category)) {
                        this.resolution = tinker != null ? new Resolution(Status.HIGH, tinker.selector, tinker.stack, Reason.of("commands.farmers_future_delight.rawore.reason.tinker_ingot", new Object[0])) : Resolution.low(Candidate.nonIngotReason(match.category), new Object[0]);
                        return;
                    }
                    if (!Candidate.allDirectDropsMatch(directDrops, sourceStacks, output)) {
                        this.resolution = tinker != null ? new Resolution(Status.HIGH, tinker.selector, tinker.stack, Reason.of("commands.farmers_future_delight.rawore.reason.tinker_ingot", new Object[0])) : Resolution.low("commands.farmers_future_delight.rawore.reason.drop_not_product", new Object[0]);
                        return;
                    }
                    this.resolution = new Resolution(complete ? Status.HIGH : Status.MEDIUM, CommandRawOre.itemSelector(output), output, Reason.of(complete ? "commands.farmers_future_delight.rawore.reason.furnace_complete" : "commands.farmers_future_delight.rawore.reason.furnace_partial", new Object[0]));
                    return;
                }
                this.resolution = tinker != null ? new Resolution(Status.HIGH, tinker.selector, tinker.stack, Reason.of("commands.farmers_future_delight.rawore.reason.tinker_ingot", new Object[0])) : Resolution.low("commands.farmers_future_delight.rawore.reason.no_product_tag", new Object[0]);
                return;
            }
            if (tinker != null) {
                this.resolution = new Resolution(Status.HIGH, tinker.selector, tinker.stack, Reason.of("commands.farmers_future_delight.rawore.reason.tinker_ingot", new Object[0]));
                return;
            }
            ProductMatch dictionary = CommandRawOre.findDictionaryProduct(this.material, all);
            if (dictionary != null) {
                if (!Candidate.allDirectDropsMatch(directDrops, sourceStacks, dictionary.stack)) {
                    this.resolution = Resolution.low("commands.farmers_future_delight.rawore.reason.drop_not_product", new Object[0]);
                    return;
                }
                this.resolution = new Resolution(Status.MEDIUM, dictionary.selector, dictionary.stack, Reason.of("commands.farmers_future_delight.rawore.reason.dictionary_product", new Object[0]));
            } else {
                this.resolution = Resolution.low(all ? "commands.farmers_future_delight.rawore.reason.no_unique_all_product" : "commands.farmers_future_delight.rawore.reason.no_unique_ingot", new Object[0]);
            }
        }

        private static String nonIngotReason(String category) {
            if ("gem".equals(category)) {
                return "commands.farmers_future_delight.rawore.reason.non_ingot_gem";
            }
            if ("dust".equals(category)) {
                return "commands.farmers_future_delight.rawore.reason.non_ingot_dust";
            }
            if ("crystal".equals(category)) {
                return "commands.farmers_future_delight.rawore.reason.non_ingot_crystal";
            }
            if ("nugget".equals(category)) {
                return "commands.farmers_future_delight.rawore.reason.non_ingot_nugget";
            }
            return "commands.farmers_future_delight.rawore.reason.non_ingot_other";
        }

        private static boolean allDirectDropsMatch(List<ItemStack> directDrops, List<ItemStack> sourceStacks, ItemStack expected) {
            if (directDrops.isEmpty() || directDrops.size() != sourceStacks.size() || expected == null || expected.func_190926_b()) {
                return false;
            }
            for (int i = 0; i < directDrops.size(); ++i) {
                ItemStack directDrop = directDrops.get(i);
                if (CommandRawOre.sameItem(directDrop, sourceStacks.get(i)) || CommandRawOre.sameItem(directDrop, expected)) continue;
                return false;
            }
            return true;
        }

        private static boolean allDirectDropsAreSources(List<ItemStack> directDrops, List<ItemStack> sourceStacks) {
            if (directDrops.isEmpty() || directDrops.size() != sourceStacks.size()) {
                return false;
            }
            for (int i = 0; i < directDrops.size(); ++i) {
                if (CommandRawOre.sameItem(directDrops.get(i), sourceStacks.get(i))) continue;
                return false;
            }
            return true;
        }

        private static boolean contains(List<ItemStack> stacks, ItemStack target) {
            for (ItemStack stack : stacks) {
                if (!CommandRawOre.sameItem(stack, target)) continue;
                return true;
            }
            return false;
        }
    }

    private static final class Summary {
        private int high;
        private int medium;
        private int low;
        private int generated;
        private int existing;

        private Summary() {
        }
    }

    private static enum Status {
        HIGH,
        MEDIUM,
        LOW;

    }
}

