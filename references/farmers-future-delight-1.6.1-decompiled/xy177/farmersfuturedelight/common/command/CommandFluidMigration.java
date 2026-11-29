/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.CommandException
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.command.WrongUsageException
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentTranslation
 */
package xy177.farmersfuturedelight.common.command;

import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import xy177.farmersfuturedelight.common.fluid.FFDFluidMigration;

public final class CommandFluidMigration
extends CommandBase {
    public String func_71517_b() {
        return "ffd_fluidmigration";
    }

    public String func_71518_a(ICommandSender sender) {
        return "/ffd_fluidmigration status | <convert|discard> <token>";
    }

    public boolean func_184882_a(MinecraftServer server, ICommandSender sender) {
        return FFDFluidMigration.canDecide(server, sender);
    }

    public void func_184881_a(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
        if (args.length == 1 && "status".equals(args[0])) {
            FFDFluidMigration.status(server, sender);
        } else if (args.length == 2 && ("convert".equals(args[0]) || "discard".equals(args[0]))) {
            sender.func_145747_a((ITextComponent)new TextComponentTranslation(FFDFluidMigration.decide(server, sender, args[1], "convert".equals(args[0])), new Object[0]));
        } else {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
    }
}

