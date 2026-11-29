/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.CommandException
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.server.MinecraftServer
 */
package xy177.farmersfuturedelight.common.command;

import java.util.concurrent.ExecutionException;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;

public abstract class FFDServerCommand
extends CommandBase {
    public final void func_184881_a(MinecraftServer server, ICommandSender sender, String[] arguments) throws CommandException {
        if (server.func_152345_ab()) {
            this.executeOnServerThread(server, sender, arguments);
            return;
        }
        try {
            server.func_175586_a(() -> {
                this.executeOnServerThread(server, sender, arguments);
                return null;
            }).get();
        }
        catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new CommandException("commands.generic.exception", new Object[0]);
        }
        catch (ExecutionException exception) {
            Throwable cause = exception.getCause();
            if (cause instanceof CommandException) {
                throw (CommandException)cause;
            }
            if (cause instanceof RuntimeException) {
                throw (RuntimeException)cause;
            }
            if (cause instanceof Error) {
                throw (Error)cause;
            }
            throw new CommandException("commands.generic.exception", new Object[0]);
        }
    }

    protected abstract void executeOnServerThread(MinecraftServer var1, ICommandSender var2, String[] var3) throws CommandException;
}

