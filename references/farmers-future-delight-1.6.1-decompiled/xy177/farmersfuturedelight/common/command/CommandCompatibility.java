/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.CommandException
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.command.WrongUsageException
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentTranslation
 *  org.apache.logging.log4j.LogManager
 */
package xy177.farmersfuturedelight.common.command;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import org.apache.logging.log4j.LogManager;
import xy177.farmersfuturedelight.common.FFDConfig;

public final class CommandCompatibility
extends CommandBase {
    public String func_71517_b() {
        return "ffd_compat";
    }

    public String func_71518_a(ICommandSender sender) {
        return "/ffd_compat preset";
    }

    public int func_82362_a() {
        return 2;
    }

    public void func_184881_a(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
        int count;
        if (args.length != 1 || !"preset".equalsIgnoreCase(args[0])) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        try {
            count = FFDConfig.applyAgreedAutoCompatibilityPreset();
        }
        catch (IOException failure) {
            LogManager.getLogger((String)"FFD Auto Compatibility").error("Could not save the agreed compatibility preset", (Throwable)failure);
            throw new CommandException("commands.farmers_future_delight.compat.save_failed", new Object[0]);
        }
        sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.farmers_future_delight.compat.applied", new Object[]{count}));
    }

    public List<String> func_184883_a(MinecraftServer server, ICommandSender sender, String[] args, BlockPos targetPos) {
        return args.length == 1 ? CommandCompatibility.func_71530_a((String[])args, (String[])new String[]{"preset"}) : Collections.emptyList();
    }
}

