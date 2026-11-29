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
 *  net.minecraft.block.BlockLog
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.CommandException
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.command.WrongUsageException
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.common.command;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLog;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.common.registry.FFDCustomStrippedWoods;

public final class CommandStrippedWood
extends CommandBase {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final String[] FAMILY_SUFFIXES = new String[]{"_hyphae", "_stem", "_wood", "_log"};

    public String func_71517_b() {
        return "ffd_strippedwood";
    }

    public String func_71518_a(ICommandSender sender) {
        return "/ffd_strippedwood <scan|generate> [all]";
    }

    public int func_82362_a() {
        return 2;
    }

    public void func_184881_a(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
        if (args.length < 1 || args.length > 2 || !"scan".equalsIgnoreCase(args[0]) && !"generate".equalsIgnoreCase(args[0]) || args.length == 2 && !"all".equalsIgnoreCase(args[1])) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        boolean all = args.length == 2;
        List<Candidate> candidates = CommandStrippedWood.scanCandidates(all);
        if ("scan".equalsIgnoreCase(args[0])) {
            CommandStrippedWood.sendScanSummary(sender, candidates, all);
            return;
        }
        CommandStrippedWood.generate(sender, candidates);
    }

    public List<String> func_184883_a(MinecraftServer server, ICommandSender sender, String[] args, BlockPos targetPos) {
        if (args.length == 1) {
            return CommandStrippedWood.func_71530_a((String[])args, (String[])new String[]{"scan", "generate"});
        }
        if (args.length == 2 && ("scan".equalsIgnoreCase(args[0]) || "generate".equalsIgnoreCase(args[0]))) {
            return CommandStrippedWood.func_71530_a((String[])args, (String[])new String[]{"all"});
        }
        return Collections.emptyList();
    }

    private static List<Candidate> scanCandidates(boolean all) {
        LinkedHashMap<String, Candidate> candidates = new LinkedHashMap<String, Candidate>();
        for (Block block : ForgeRegistries.BLOCKS) {
            List<Integer> metadata;
            Family family;
            ResourceLocation name = block.getRegistryName();
            if (name == null || "minecraft".equals(name.func_110624_b()) || !FFDCustomStrippedWoods.isWoodCandidate(block) || (family = CommandStrippedWood.family(block, all)) == null || (metadata = FFDCustomStrippedWoods.candidateMetadata(block)).isEmpty()) continue;
            String key = name.func_110624_b().toLowerCase(Locale.ROOT) + ":" + family.name;
            Candidate candidate2 = (Candidate)candidates.get(key);
            if (candidate2 == null) {
                candidate2 = new Candidate(name.func_110624_b(), family.name);
                candidates.put(key, candidate2);
            }
            for (Integer value : metadata) {
                String selector = "block:" + name + "@" + value;
                candidate2.add(family.wood ? candidate2.woods : candidate2.logs, selector);
            }
        }
        ArrayList<Candidate> result = new ArrayList<Candidate>(candidates.values());
        for (Candidate candidate3 : result) {
            candidate3.finish();
        }
        result.removeIf(candidate -> ((Candidate)candidate).logs.isEmpty() && ((Candidate)candidate).woods.isEmpty());
        result.sort(Comparator.comparing(rec$ -> ((Candidate)rec$).material()));
        return result;
    }

    private static Family family(Block block, boolean all) {
        ResourceLocation name = block.getRegistryName();
        String path = name.func_110623_a().toLowerCase(Locale.ROOT);
        boolean recognized = block instanceof BlockLog;
        boolean wood = false;
        String family = path;
        for (String suffix : FAMILY_SUFFIXES) {
            if (!path.endsWith(suffix) || path.length() <= suffix.length()) continue;
            recognized = true;
            family = path.substring(0, path.length() - suffix.length());
            wood = "_wood".equals(suffix) || "_hyphae".equals(suffix);
            break;
        }
        if (!recognized && !all) {
            return null;
        }
        if (family.isEmpty()) {
            family = path;
        }
        return new Family(CommandStrippedWood.normalize(family), wood);
    }

    private static String normalize(String value) {
        StringBuilder result = new StringBuilder();
        boolean underscore = false;
        for (int index = 0; index < value.length(); ++index) {
            char character = Character.toLowerCase(value.charAt(index));
            if (character >= 'a' && character <= 'z' || character >= '0' && character <= '9') {
                result.append(character);
                underscore = false;
                continue;
            }
            if (underscore || result.length() <= 0) continue;
            result.append('_');
            underscore = true;
        }
        while (result.length() > 0 && result.charAt(result.length() - 1) == '_') {
            result.deleteCharAt(result.length() - 1);
        }
        return result.length() == 0 ? "wood" : result.toString();
    }

    private static void sendScanSummary(ICommandSender sender, List<Candidate> candidates, boolean all) {
        sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.farmers_future_delight.strippedwood.scan_summary", new Object[]{candidates.size(), all ? "all" : "named families"}));
        for (Candidate candidate : candidates) {
            sender.func_145747_a((ITextComponent)new TextComponentString("- " + candidate.material() + " | log=" + candidate.logs.size() + " | wood=" + candidate.woods.size()));
        }
        if (candidates.isEmpty()) {
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.farmers_future_delight.strippedwood.none", new Object[0]));
        }
    }

    private static void generate(ICommandSender sender, List<Candidate> candidates) {
        File directory = FFDCustomStrippedWoods.definitionDirectory();
        if (directory == null || !directory.exists() && !directory.mkdirs()) {
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.farmers_future_delight.strippedwood.directory_error", new Object[0]));
            return;
        }
        int generated = 0;
        int skipped = 0;
        ArrayList<String> generatedFiles = new ArrayList<String>();
        ArrayList<String> skippedFiles = new ArrayList<String>();
        for (Candidate candidate : candidates) {
            File target = new File(directory, candidate.material() + ".json");
            if (target.exists() || FFDCustomStrippedWoods.get(candidate.material()) != null) {
                ++skipped;
                skippedFiles.add(target.getName());
                continue;
            }
            try {
                OutputStreamWriter writer = new OutputStreamWriter((OutputStream)new FileOutputStream(target), StandardCharsets.UTF_8);
                Throwable throwable = null;
                try {
                    GSON.toJson((JsonElement)candidate.json(), (Appendable)writer);
                    ++generated;
                    generatedFiles.add(target.getName());
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                    throw throwable2;
                }
                finally {
                    if (writer == null) continue;
                    if (throwable != null) {
                        try {
                            ((Writer)writer).close();
                        }
                        catch (Throwable throwable3) {
                            throwable.addSuppressed(throwable3);
                        }
                        continue;
                    }
                    ((Writer)writer).close();
                }
            }
            catch (Exception error) {
                ++skipped;
                skippedFiles.add(target.getName());
                sender.func_145747_a((ITextComponent)new TextComponentString("Could not write " + target.getName() + ": " + error.getMessage()));
            }
        }
        CommandStrippedWood.writeReport(candidates, generatedFiles, skippedFiles);
        sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.farmers_future_delight.strippedwood.generated", new Object[]{generated, skipped}));
        if (!generatedFiles.isEmpty()) {
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.farmers_future_delight.strippedwood.restart", new Object[0]));
        }
        if (!skippedFiles.isEmpty()) {
            sender.func_145747_a((ITextComponent)new TextComponentString("Skipped: " + String.join((CharSequence)", ", skippedFiles)));
        }
    }

    private static void writeReport(List<Candidate> candidates, List<String> generated, List<String> skipped) {
        File directory = FFDCustomStrippedWoods.generationDirectory();
        if (directory == null || !directory.exists() && !directory.mkdirs()) {
            return;
        }
        String timestamp = new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.ROOT).format(new Date());
        JsonObject root = new JsonObject();
        root.addProperty("generatedAt", timestamp);
        root.addProperty("source", "ffd_strippedwood generate");
        JsonArray entries = new JsonArray();
        for (Candidate candidate : candidates) {
            entries.add((JsonElement)candidate.json());
        }
        root.add("candidates", (JsonElement)entries);
        JsonArray generatedFiles = new JsonArray();
        for (String string : generated) {
            generatedFiles.add(string);
        }
        root.add("generatedFiles", (JsonElement)generatedFiles);
        JsonArray jsonArray = new JsonArray();
        for (String value : skipped) {
            jsonArray.add(value);
        }
        root.add("skippedFiles", (JsonElement)jsonArray);
        File file = new File(directory, "scan-" + timestamp + ".json");
        try (OutputStreamWriter writer = new OutputStreamWriter((OutputStream)new FileOutputStream(file), StandardCharsets.UTF_8);){
            GSON.toJson((JsonElement)root, (Appendable)writer);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private static final class Candidate {
        private final String modid;
        private final String family;
        private final Set<String> logs = new LinkedHashSet<String>();
        private final Set<String> woods = new LinkedHashSet<String>();
        private String material;

        private Candidate(String modid, String family) {
            this.modid = CommandStrippedWood.normalize(modid);
            this.family = CommandStrippedWood.normalize(family);
        }

        private void add(Set<String> selectors, String selector) {
            selectors.add(selector);
        }

        private void finish() {
            this.material = Candidate.materialName(this.modid, this.family);
        }

        private String material() {
            return this.material;
        }

        private JsonObject json() {
            JsonObject root = new JsonObject();
            root.addProperty("material", this.material);
            if (!this.logs.isEmpty()) {
                root.add("log", (JsonElement)this.array(this.logs));
            }
            if (!this.woods.isEmpty()) {
                root.add("wood", (JsonElement)this.array(this.woods));
            }
            root.addProperty("color", "auto");
            JsonObject guide = new JsonObject();
            guide.addProperty("en_us", "Generated from verified Material.WOOD rotated-pillar blocks. Review the selectors before enabling.");
            guide.addProperty("zh_cn", "\u7531\u5df2\u9a8c\u8bc1\u4e3a Material.WOOD \u7684\u65cb\u8f6c\u67f1\u6728\u5934\u65b9\u5757\u751f\u6210\uff0c\u8bf7\u542f\u7528\u524d\u5ba1\u6838\u9009\u62e9\u5668\u3002");
            root.add("_guide", (JsonElement)guide);
            return root;
        }

        private JsonArray array(Set<String> values) {
            JsonArray result = new JsonArray();
            for (String value : values) {
                result.add(value);
            }
            return result;
        }

        private static String materialName(String modid, String family) {
            String value = CommandStrippedWood.normalize(modid + "_" + family);
            if (value.length() <= 48) {
                return value;
            }
            String hash = Integer.toHexString(value.hashCode());
            if (hash.length() > 8) {
                hash = hash.substring(hash.length() - 8);
            }
            int prefixLength = 48 - hash.length() - 1;
            return value.substring(0, prefixLength) + "_" + hash;
        }
    }

    private static final class Family {
        private final String name;
        private final boolean wood;

        private Family(String name, boolean wood) {
            this.name = name;
            this.wood = wood;
        }
    }
}

