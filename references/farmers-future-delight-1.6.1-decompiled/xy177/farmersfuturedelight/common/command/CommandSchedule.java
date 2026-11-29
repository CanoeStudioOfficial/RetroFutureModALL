/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.command.CommandException
 *  net.minecraft.command.ICommand
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.command.WrongUsageException
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 */
package xy177.farmersfuturedelight.common.command;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import xy177.farmersfuturedelight.common.command.FFDCommandPredicates;
import xy177.farmersfuturedelight.common.command.FFDServerCommand;
import xy177.farmersfuturedelight.common.scheduler.FFDFunctionScheduler;

public final class CommandSchedule
extends FFDServerCommand {
    private static final Pattern TIME_PATTERN = Pattern.compile("^([+-]?(?:\\d+(?:\\.\\d*)?|\\.\\d+)(?:[eE][+-]?\\d+)?)([dst]?)$");

    public String func_71517_b() {
        return "schedule";
    }

    public String func_71518_a(ICommandSender sender) {
        return "commands.farmers_future_delight.schedule.usage";
    }

    public int func_82362_a() {
        return 2;
    }

    @Override
    protected void executeOnServerThread(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
        long dueTime;
        String mode;
        if (args.length == 2 && "clear".equals(args[0])) {
            String target = CommandSchedule.parseClearTarget(args[1]);
            int removed = FFDFunctionScheduler.clear(server, target);
            if (removed == 0) {
                throw new CommandException("commands.farmers_future_delight.schedule.cleared_none", new Object[]{target});
            }
            CommandSchedule.func_152373_a((ICommandSender)sender, (ICommand)this, (String)"commands.farmers_future_delight.schedule.cleared", (Object[])new Object[]{target, removed});
            FFDCommandPredicates.recordResult(sender, removed);
            return;
        }
        if (args.length != 3 && args.length != 4 || !"function".equals(args[0])) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        String target = CommandSchedule.parseTarget(server, args[1]);
        int delay = CommandSchedule.parseDelay(args[2]);
        String string = mode = args.length == 4 ? args[3] : "replace";
        if (!"append".equals(mode) && !"replace".equals(mode)) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        try {
            dueTime = FFDFunctionScheduler.schedule(server, target, delay, "replace".equals(mode));
        }
        catch (ArithmeticException exception) {
            throw new CommandException("commands.farmers_future_delight.schedule.invalid_time", new Object[]{args[2]});
        }
        CommandSchedule.func_152373_a((ICommandSender)sender, (ICommand)this, (String)"commands.farmers_future_delight.schedule.scheduled", (Object[])new Object[]{target, delay});
        FFDCommandPredicates.recordResult(sender, (int)Math.floorMod(dueTime, Integer.MAX_VALUE));
    }

    public List<String> func_184883_a(MinecraftServer server, ICommandSender sender, String[] args, @Nullable BlockPos targetPos) {
        if (args.length == 1) {
            return CommandSchedule.func_71530_a((String[])args, (String[])new String[]{"function", "clear"});
        }
        if (args.length == 2 && "clear".equals(args[0])) {
            ArrayList<String> targets = new ArrayList<String>(FFDFunctionScheduler.getTargets(server));
            Collections.sort(targets);
            return CommandSchedule.func_175762_a((String[])args, targets);
        }
        if (args.length == 2 && "function".equals(args[0])) {
            ArrayList<String> functions = new ArrayList<String>();
            for (Map.Entry entry : server.func_193030_aL().func_193066_d().entrySet()) {
                functions.add(((ResourceLocation)entry.getKey()).toString());
            }
            Collections.sort(functions);
            return CommandSchedule.func_175762_a((String[])args, functions);
        }
        if (args.length == 4 && "function".equals(args[0])) {
            return CommandSchedule.func_71530_a((String[])args, (String[])new String[]{"append", "replace"});
        }
        return Collections.emptyList();
    }

    private static String parseTarget(MinecraftServer server, String value) throws CommandException {
        boolean exists;
        ResourceLocation id;
        boolean tag = value.startsWith("#");
        String idValue = tag ? value.substring(1) : value;
        try {
            id = new ResourceLocation(idValue);
        }
        catch (RuntimeException exception) {
            throw new CommandException("commands.farmers_future_delight.schedule.invalid_target", new Object[]{value});
        }
        boolean bl = tag ? FFDFunctionScheduler.hasFunctionTag(server, id) : (exists = server.func_193030_aL().func_193058_a(id) != null);
        if (!exists) {
            throw new CommandException("commands.farmers_future_delight.schedule.invalid_target", new Object[]{value});
        }
        return (tag ? "#" : "") + id;
    }

    private static String parseClearTarget(String value) throws CommandException {
        boolean tag = value.startsWith("#");
        String idValue = tag ? value.substring(1) : value;
        try {
            ResourceLocation id = new ResourceLocation(idValue);
            return (tag ? "#" : "") + id;
        }
        catch (RuntimeException exception) {
            throw new CommandException("commands.farmers_future_delight.schedule.invalid_target", new Object[]{value});
        }
    }

    private static int parseDelay(String value) throws CommandException {
        Matcher matcher = TIME_PATTERN.matcher(value);
        if (!matcher.matches()) {
            throw new CommandException("commands.farmers_future_delight.schedule.invalid_time", new Object[]{value});
        }
        try {
            float amount = Float.parseFloat(matcher.group(1));
            String unit = matcher.group(2);
            float multiplier = "d".equals(unit) ? 24000.0f : ("s".equals(unit) ? 20.0f : 1.0f);
            if (Float.isNaN(amount) || Float.isInfinite(amount)) {
                throw new NumberFormatException();
            }
            int ticks = Math.round(amount * multiplier);
            if (ticks < 0) {
                throw new NumberFormatException();
            }
            if (ticks == 0) {
                throw new CommandException("commands.farmers_future_delight.schedule.same_tick", new Object[0]);
            }
            return ticks;
        }
        catch (NumberFormatException exception) {
            throw new CommandException("commands.farmers_future_delight.schedule.invalid_time", new Object[]{value});
        }
    }
}

