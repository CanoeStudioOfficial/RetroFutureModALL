/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.command.CommandException
 *  net.minecraft.command.CommandResultStats$Type
 *  net.minecraft.command.ICommand
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.command.WrongUsageException
 *  net.minecraft.entity.Entity
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.math.BlockPos
 */
package xy177.farmersfuturedelight.common.command;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeSet;
import javax.annotation.Nullable;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandResultStats;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.Entity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;
import xy177.farmersfuturedelight.common.command.FFDCommandEntities;
import xy177.farmersfuturedelight.common.command.FFDServerCommand;

public final class CommandTag
extends FFDServerCommand {
    public String func_71517_b() {
        return "tag";
    }

    public String func_71518_a(ICommandSender sender) {
        return "commands.farmers_future_delight.tag.usage";
    }

    public int func_82362_a() {
        return 2;
    }

    @Override
    protected void executeOnServerThread(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
        if (args.length < 2 || args.length > 3) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        List<Entity> targets = FFDCommandEntities.getEntities(server, sender, args[0]);
        String operation = args[1];
        if ("list".equals(operation)) {
            if (args.length != 2) {
                throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
            }
            this.listTags(sender, targets);
            return;
        }
        if (args.length != 3 || !"add".equals(operation) && !"remove".equals(operation)) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        String tag = args[2];
        int changed = 0;
        for (Entity target : targets) {
            boolean success = "add".equals(operation) ? target.func_184211_a(tag) : target.func_184197_b(tag);
            if (!success) continue;
            ++changed;
        }
        if (changed == 0) {
            throw new CommandException("commands.farmers_future_delight.tag.unchanged", new Object[]{tag});
        }
        sender.func_174794_a(CommandResultStats.Type.SUCCESS_COUNT, changed);
        CommandTag.func_152373_a((ICommandSender)sender, (ICommand)this, (String)("commands.farmers_future_delight.tag." + operation + ".success"), (Object[])new Object[]{tag, changed});
    }

    public List<String> func_184883_a(MinecraftServer server, ICommandSender sender, String[] args, @Nullable BlockPos targetPos) {
        if (args.length == 2) {
            return CommandTag.func_71530_a((String[])args, (String[])new String[]{"add", "list", "remove"});
        }
        if (args.length == 3 && ("add".equals(args[1]) || "remove".equals(args[1]))) {
            TreeSet tags = new TreeSet();
            try {
                for (Entity target : FFDCommandEntities.getEntities(server, sender, args[0])) {
                    tags.addAll(target.func_184216_O());
                }
            }
            catch (CommandException ignored) {
                return Collections.emptyList();
            }
            return CommandTag.func_175762_a((String[])args, new ArrayList(tags));
        }
        return Collections.emptyList();
    }

    private void listTags(ICommandSender sender, List<Entity> targets) {
        TreeSet tags = new TreeSet();
        for (Entity target : targets) {
            tags.addAll(target.func_184216_O());
        }
        if (tags.isEmpty()) {
            CommandTag.func_152373_a((ICommandSender)sender, (ICommand)this, (String)"commands.farmers_future_delight.tag.list_empty", (Object[])new Object[]{targets.size()});
        } else {
            CommandTag.func_152373_a((ICommandSender)sender, (ICommand)this, (String)"commands.farmers_future_delight.tag.list", (Object[])new Object[]{targets.size(), tags.size(), String.join((CharSequence)", ", tags)});
        }
        sender.func_174794_a(CommandResultStats.Type.SUCCESS_COUNT, tags.size());
    }
}

