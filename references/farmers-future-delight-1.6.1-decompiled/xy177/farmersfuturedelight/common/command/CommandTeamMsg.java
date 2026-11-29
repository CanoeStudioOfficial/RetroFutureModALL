/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.command.CommandException
 *  net.minecraft.command.EntityNotFoundException
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.command.WrongUsageException
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.scoreboard.ScorePlayerTeam
 *  net.minecraft.scoreboard.Team
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraft.util.text.event.ClickEvent
 *  net.minecraft.util.text.event.ClickEvent$Action
 *  net.minecraft.util.text.event.HoverEvent
 *  net.minecraft.util.text.event.HoverEvent$Action
 */
package xy177.farmersfuturedelight.common.command;

import java.util.Arrays;
import java.util.List;
import net.minecraft.command.CommandException;
import net.minecraft.command.EntityNotFoundException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Team;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraft.util.text.event.HoverEvent;
import xy177.farmersfuturedelight.common.command.FFDCommandPredicates;
import xy177.farmersfuturedelight.common.command.FFDServerCommand;

public final class CommandTeamMsg
extends FFDServerCommand {
    public String func_71517_b() {
        return "teammsg";
    }

    public List<String> func_71514_a() {
        return Arrays.asList("tm");
    }

    public String func_71518_a(ICommandSender sender) {
        return "commands.farmers_future_delight.teammsg.usage";
    }

    public int func_82362_a() {
        return 0;
    }

    @Override
    protected void executeOnServerThread(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
        if (args.length == 0) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        Entity source = sender.func_174793_f();
        if (source == null) {
            throw new EntityNotFoundException("commands.generic.entity.notFound");
        }
        Team team = source.func_96124_cp();
        if (team == null) {
            throw new CommandException("commands.farmers_future_delight.teammsg.no_team", new Object[0]);
        }
        ITextComponent message = CommandTeamMsg.func_147178_a((ICommandSender)sender, (String[])args, (int)0);
        TextComponentString teamName = new TextComponentString("[" + (team instanceof ScorePlayerTeam ? ((ScorePlayerTeam)team).func_96669_c() : team.func_96661_b()) + "]");
        teamName.func_150256_b().func_150241_a(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/teammsg ")).func_150209_a(new HoverEvent(HoverEvent.Action.SHOW_TEXT, (ITextComponent)new TextComponentTranslation("commands.farmers_future_delight.teammsg.hover", new Object[0])));
        if (team instanceof ScorePlayerTeam) {
            teamName.func_150256_b().func_150238_a(((ScorePlayerTeam)team).func_178775_l());
        }
        int receivers = 0;
        for (EntityPlayerMP receiver : server.func_184103_al().func_181057_v()) {
            if (receiver != source && receiver.func_96124_cp() != team) continue;
            String translation = receiver == source ? "commands.farmers_future_delight.teammsg.sent" : "commands.farmers_future_delight.teammsg.text";
            receiver.func_145747_a((ITextComponent)new TextComponentTranslation(translation, new Object[]{teamName.func_150259_f(), source.func_145748_c_(), message.func_150259_f()}));
            ++receivers;
        }
        FFDCommandPredicates.recordResult(sender, receivers);
    }
}

