/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.util.text.TextFormatting
 *  net.minecraft.world.EnumDifficulty
 *  net.minecraftforge.event.CommandEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.PlayerEvent$PlayerLoggedInEvent
 */
package xy177.farmersfuturedelight.common.raid;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.EnumDifficulty;
import net.minecraftforge.event.CommandEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import xy177.farmersfuturedelight.api.raid.RaidEventDefinition;
import xy177.farmersfuturedelight.api.raid.RaidEventRegistry;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class RaidScriptValidation {
    private static final Set<String> FAILURES = new LinkedHashSet<String>();
    private static final Map<String, Set<Integer>> REFERENCES = new LinkedHashMap<String, Set<Integer>>();
    private static final Pattern BUILDER = Pattern.compile("\\b(?:val|var)\\s+(\\w+)\\s*=\\s*\\w+\\.(create|get)\\s*\\(\\s*\"([^\"]+)\"\\s*\\)");
    private static final Pattern WAVE_EDIT = Pattern.compile("\\b(\\w+)\\.(setRestTime|setLoop|setWaveMobCount)\\s*\\(\\s*(\\d+)");
    private static final Pattern WAVE_CALL = Pattern.compile("\\.(isInRaidWave|onWave|onRaidWave|getRaidElapsedTicks)\\s*\\(\\s*\"([^\"]+)\"\\s*,\\s*(\\d+)(?:\\s*,\\s*(\\d+))?");

    private RaidScriptValidation() {
    }

    public static synchronized void record(String id, String reason) {
        FAILURES.add(id + ": " + reason);
    }

    public static synchronized void reference(String id, int number) {
        REFERENCES.computeIfAbsent(id, key -> new LinkedHashSet()).add(number);
    }

    public static boolean knownWave(String id, int wave) {
        RaidEventDefinition definition;
        try {
            definition = RaidEventRegistry.get(RaidEventDefinition.identifier(id));
        }
        catch (IllegalArgumentException exception) {
            return false;
        }
        if (definition == null || wave <= 0) {
            return false;
        }
        for (EnumDifficulty difficulty : definition.getWaves().keySet()) {
            if (!(definition.getScriptRules() != null ? definition.getScriptRules().numbers(definition, difficulty, 255).contains(wave) : wave <= definition.getWaves(difficulty).size() + definition.getBonusWaves(difficulty).size())) continue;
            return true;
        }
        return false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static List<String> check(Path scripts) {
        Class<RaidScriptValidation> clazz = RaidScriptValidation.class;
        synchronized (RaidScriptValidation.class) {
            LinkedHashSet<String> errors = new LinkedHashSet<String>(FAILURES);
            for (Map.Entry<String, Set<Integer>> entry : REFERENCES.entrySet()) {
                for (int wave : entry.getValue()) {
                    if (RaidScriptValidation.knownWave(entry.getKey(), wave)) continue;
                    errors.add("Undefined raid wave " + entry.getKey() + " / " + wave);
                }
            }
            // ** MonitorExit[var2_1] (shouldn't be in output)
            if (Files.isDirectory(scripts, new LinkOption[0])) {
                try {
                    Stream<Path> paths = Files.walk(scripts, new FileVisitOption[0]);
                    Object object = null;
                    try {
                        paths.filter(path -> path.toString().endsWith(".zs")).forEach(path -> {
                            try {
                                if (Files.size(path) > 0x100000L) {
                                    return;
                                }
                                String source = RaidScriptValidation.stripComments(new String(Files.readAllBytes(path), StandardCharsets.UTF_8));
                                LinkedHashMap<String, String> builders = new LinkedHashMap<String, String>();
                                Matcher declarations = BUILDER.matcher(source);
                                while (declarations.find()) {
                                    builders.put(declarations.group(1), declarations.group(3));
                                }
                                Matcher edits = WAVE_EDIT.matcher(source);
                                while (edits.find()) {
                                    String id = (String)builders.get(edits.group(1));
                                    if (id == null) continue;
                                    RaidScriptValidation.checkNumber(errors, path, source, edits.start(), id, edits.group(3));
                                }
                                Matcher calls = WAVE_CALL.matcher(source);
                                while (calls.find()) {
                                    if (!calls.group(1).equals("getRaidElapsedTicks") || !calls.group(3).equals("0")) {
                                        RaidScriptValidation.checkNumber(errors, path, source, calls.start(), calls.group(2), calls.group(3));
                                    }
                                    if (!calls.group(1).equals("isInRaidWave") || calls.group(4) == null) continue;
                                    RaidScriptValidation.checkNumber(errors, path, source, calls.start(), calls.group(2), calls.group(4));
                                }
                            }
                            catch (IOException exception) {
                                errors.add("Could not read " + path.getFileName());
                            }
                        });
                    }
                    catch (Throwable throwable) {
                        object = throwable;
                        throw throwable;
                    }
                    finally {
                        if (paths != null) {
                            if (object != null) {
                                try {
                                    paths.close();
                                }
                                catch (Throwable throwable) {
                                    ((Throwable)object).addSuppressed(throwable);
                                }
                            } else {
                                paths.close();
                            }
                        }
                    }
                }
                catch (IOException exception) {
                    errors.add("Could not read raid scripts: " + exception.getMessage());
                }
            }
            return new ArrayList<String>(errors);
        }
    }

    private static void checkNumber(Set<String> errors, Path file, String source, int offset, String id, String number) {
        int wave;
        try {
            wave = Integer.parseInt(number);
        }
        catch (NumberFormatException exception) {
            wave = -1;
        }
        if (!RaidScriptValidation.knownWave(id, wave)) {
            int line = 1;
            for (int index = 0; index < offset; ++index) {
                if (source.charAt(index) != '\n') continue;
                ++line;
            }
            errors.add(file.getFileName() + ":" + line + ": Undefined raid wave " + id + " / " + number);
        }
    }

    private static String stripComments(String input) {
        StringBuilder output = new StringBuilder(input);
        char quote = '\u0000';
        boolean line = false;
        boolean block = false;
        for (int index = 0; index < input.length(); ++index) {
            char next;
            char value = input.charAt(index);
            char c = next = index + 1 < input.length() ? input.charAt(index + 1) : (char)'\u0000';
            if (line || block) {
                if (value != '\n' && value != '\r') {
                    output.setCharAt(index, ' ');
                }
                if (line && value == '\n') {
                    line = false;
                }
                if (!block || value != '*' || next != '/') continue;
                output.setCharAt(++index, ' ');
                block = false;
                continue;
            }
            if (quote != '\u0000') {
                if (value == '\\') {
                    ++index;
                    continue;
                }
                if (value != quote) continue;
                quote = '\u0000';
                continue;
            }
            if (value == '\"' || value == '\'') {
                quote = value;
                continue;
            }
            if ((value != '/' || next != '/' && next != '*') && value != '#') continue;
            line = value == '#' || next == '/';
            block = !line;
            output.setCharAt(index, ' ');
            if (value != '/') continue;
            output.setCharAt(++index, ' ');
        }
        return output.toString();
    }

    private static void report(ICommandSender sender, String message) {
        TextComponentString text = new TextComponentString("[FFD] " + message);
        text.func_150256_b().func_150238_a(TextFormatting.RED);
        sender.func_145747_a((ITextComponent)text);
    }

    @SubscribeEvent
    public static void command(CommandEvent event) {
        String[] arguments = event.getParameters();
        if (!event.getCommand().func_71517_b().equals("crafttweaker") && !event.getCommand().func_71517_b().equals("ct")) {
            return;
        }
        if (arguments.length == 0 || !arguments[0].equals("syntax") || event.getSender().func_184102_h() == null) {
            return;
        }
        event.getSender().func_184102_h().func_152344_a(() -> {
            for (String error : RaidScriptValidation.check(event.getSender().func_184102_h().func_71209_f("scripts").toPath())) {
                RaidScriptValidation.report(event.getSender(), error);
            }
        });
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @SubscribeEvent
    public static void login(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.player instanceof EntityPlayerMP)) {
            return;
        }
        Class<RaidScriptValidation> clazz = RaidScriptValidation.class;
        synchronized (RaidScriptValidation.class) {
            for (String error : FAILURES) {
                RaidScriptValidation.report((ICommandSender)event.player, error);
            }
            // ** MonitorExit[var1_1] (shouldn't be in output)
            return;
        }
    }
}

