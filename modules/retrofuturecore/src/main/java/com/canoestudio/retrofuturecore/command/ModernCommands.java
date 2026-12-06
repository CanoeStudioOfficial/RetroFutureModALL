package com.canoestudio.retrofuturecore.command;

import com.canoestudio.retrofuturecore.CoreConfig;
import com.canoestudio.retrofuturecore.command.random.RandomCommand;
import com.canoestudio.retrofuturecore.command.tick.TickEvents;

import net.minecraftforge.fml.common.event.FMLServerStartingEvent;

public final class ModernCommands {

    private ModernCommands() {
    }

    public static void serverStarting(FMLServerStartingEvent event) {
        CoreConfig.Commands on = CoreConfig.commands;
        // Always: it takes 1.21.11's names and tells other mods of a change under the old name (gamerules/GameRuleNames).
        event.registerServerCommand(new GameRuleCommand());
        com.canoestudio.retrofuturecore.gamerules.GameRuleNames.logCheck(event.getServer().getWorld(0).getGameRules());
        if (on.tick) {
            TickEvents.serverStarting(event);
        }
        if (on.random) {
            event.registerServerCommand(new RandomCommand());
        }
        if (on.attribute) {
            event.registerServerCommand(new com.canoestudio.retrofuturecore.attribute.AttributeCommand());
        }
        if (on.ride) {
            event.registerServerCommand(new RideCommand());
        }
        if (on.rotate) {
            event.registerServerCommand(new RotateCommand());
        }
        if (on.spectate) {
            event.registerServerCommand(new SpectateCommand());
        }
        if (on.teamMsg) {
            event.registerServerCommand(new TeamMsgCommand());
        }
        if (on.swing) {
            event.registerServerCommand(new com.canoestudio.retrofuturecore.command.swing.SwingCommand());
        }
    }

    public static void serverStopped() {
        TickEvents.serverStopped();
    }
}
