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
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.WorldServer
 */
package xy177.farmersfuturedelight.common.command;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldServer;
import xy177.farmersfuturedelight.common.command.FFDForcedChunks;
import xy177.farmersfuturedelight.common.command.FFDServerCommand;

public final class CommandForceLoad
extends FFDServerCommand {
    public String func_71517_b() {
        return "forceload";
    }

    public String func_71518_a(ICommandSender sender) {
        return "commands.farmers_future_delight.forceload.usage";
    }

    public int func_82362_a() {
        return 2;
    }

    @Override
    protected void executeOnServerThread(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
        WorldServer world;
        WorldServer worldServer = world = sender.func_130014_f_() instanceof WorldServer ? (WorldServer)sender.func_130014_f_() : server.field_71305_c[0];
        if (args.length == 1 && "query".equals(args[0])) {
            CommandForceLoad.func_152373_a((ICommandSender)sender, (ICommand)this, (String)"commands.farmers_future_delight.forceload.query", (Object[])new Object[]{FFDForcedChunks.getChunks(world).size(), world.field_73011_w.getDimension()});
            return;
        }
        if (args.length == 3 && "query".equals(args[0])) {
            BlockPos position = CommandForceLoad.parseColumnPos(sender, args, 1);
            CommandForceLoad.func_152373_a((ICommandSender)sender, (ICommand)this, (String)"commands.farmers_future_delight.forceload.query_position", (Object[])new Object[]{position.func_177958_n(), position.func_177952_p(), FFDForcedChunks.isForced(world, position), world.field_73011_w.getDimension()});
            return;
        }
        if (args.length == 2 && "remove".equals(args[0]) && "all".equals(args[1])) {
            Set<Long> chunks = FFDForcedChunks.getChunks(world);
            int removed = FFDForcedChunks.remove(world, chunks);
            CommandForceLoad.func_152373_a((ICommandSender)sender, (ICommand)this, (String)"commands.farmers_future_delight.forceload.removed_all", (Object[])new Object[]{removed, world.field_73011_w.getDimension()});
            return;
        }
        if (args.length != 3 && args.length != 5) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        String operation = args[0];
        if (!"add".equals(operation) && !"remove".equals(operation)) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        BlockPos first = CommandForceLoad.parseColumnPos(sender, args, 1);
        BlockPos second = args.length == 5 ? CommandForceLoad.parseColumnPos(sender, args, 3) : first;
        Set<Long> requested = CommandForceLoad.getChunkRange(first, second);
        if ("add".equals(operation)) {
            int changed;
            try {
                changed = FFDForcedChunks.add(world, requested);
            }
            catch (FFDForcedChunks.CapacityException exception) {
                throw new CommandException("commands.farmers_future_delight.forceload." + exception.getReason(), new Object[0]);
            }
            if (changed == 0) {
                throw new CommandException("commands.farmers_future_delight.forceload.unchanged", new Object[0]);
            }
            CommandForceLoad.func_152373_a((ICommandSender)sender, (ICommand)this, (String)"commands.farmers_future_delight.forceload.added", (Object[])new Object[]{changed});
        } else {
            int changed = FFDForcedChunks.remove(world, requested);
            if (changed == 0) {
                throw new CommandException("commands.farmers_future_delight.forceload.unchanged", new Object[0]);
            }
            CommandForceLoad.func_152373_a((ICommandSender)sender, (ICommand)this, (String)"commands.farmers_future_delight.forceload.removed", (Object[])new Object[]{changed});
        }
    }

    public List<String> func_184883_a(MinecraftServer server, ICommandSender sender, String[] args, @Nullable BlockPos targetPos) {
        if (args.length == 1) {
            return CommandForceLoad.func_71530_a((String[])args, (String[])new String[]{"add", "query", "remove"});
        }
        if (args.length == 2 && "remove".equals(args[0])) {
            return CommandForceLoad.func_71530_a((String[])args, (String[])new String[]{"all"});
        }
        return Collections.emptyList();
    }

    private static Set<Long> getChunkRange(BlockPos first, BlockPos second) throws CommandException {
        int minX = Math.min(first.func_177958_n() >> 4, second.func_177958_n() >> 4);
        int maxX = Math.max(first.func_177958_n() >> 4, second.func_177958_n() >> 4);
        int minZ = Math.min(first.func_177952_p() >> 4, second.func_177952_p() >> 4);
        int maxZ = Math.max(first.func_177952_p() >> 4, second.func_177952_p() >> 4);
        long count = ((long)maxX - (long)minX + 1L) * ((long)maxZ - (long)minZ + 1L);
        if (count > 256L) {
            throw new CommandException("commands.farmers_future_delight.forceload.max_area", new Object[0]);
        }
        LinkedHashSet<Long> chunks = new LinkedHashSet<Long>();
        for (int chunkX = minX; chunkX <= maxX; ++chunkX) {
            for (int chunkZ = minZ; chunkZ <= maxZ; ++chunkZ) {
                chunks.add((long)chunkX << 32 | (long)chunkZ & 0xFFFFFFFFL);
            }
        }
        return chunks;
    }

    private static BlockPos parseColumnPos(ICommandSender sender, String[] args, int start) throws CommandException {
        if (start + 1 >= args.length) {
            throw new WrongUsageException("commands.farmers_future_delight.forceload.usage", new Object[0]);
        }
        return CommandForceLoad.func_175757_a((ICommandSender)sender, (String[])new String[]{args[start], "0", args[start + 1]}, (int)0, (boolean)false);
    }
}

