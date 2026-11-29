/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.command.CommandException
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.command.PlayerNotFoundException
 *  net.minecraft.command.WrongUsageException
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraftforge.common.ForgeHooks
 */
package xy177.farmersfuturedelight.common.command;

import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.PlayerNotFoundException;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraftforge.common.ForgeHooks;
import xy177.farmersfuturedelight.common.command.FFDCommandEntities;
import xy177.farmersfuturedelight.common.command.FFDCommandPredicates;
import xy177.farmersfuturedelight.common.command.FFDServerCommand;

public final class CommandSpectate
extends FFDServerCommand {
    public String func_71517_b() {
        return "spectate";
    }

    public String func_71518_a(ICommandSender sender) {
        return "commands.farmers_future_delight.spectate.usage";
    }

    public int func_82362_a() {
        return 2;
    }

    @Override
    protected void executeOnServerThread(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
        EntityPlayerMP player;
        Entity target;
        if (args.length > 2) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        Entity entity2 = target = args.length == 0 ? null : FFDCommandEntities.getEntity(server, sender, args[0]);
        if (args.length >= 2) {
            player = FFDCommandEntities.getPlayer(server, sender, args[1]);
        } else if (sender.func_174793_f() instanceof EntityPlayerMP) {
            player = (EntityPlayerMP)sender.func_174793_f();
        } else {
            throw new PlayerNotFoundException("commands.generic.player.unspecified");
        }
        if (target == player) {
            throw new CommandException("commands.farmers_future_delight.spectate.self", new Object[0]);
        }
        if (!player.func_175149_v()) {
            throw new CommandException("commands.farmers_future_delight.spectate.not_spectator", new Object[]{player.func_70005_c_()});
        }
        if (target != null && target.field_70128_L) {
            throw new CommandException("commands.farmers_future_delight.spectate.invalid_target", new Object[]{target.func_70005_c_()});
        }
        if (target != null && target.field_70170_p != player.field_70170_p) {
            if (!ForgeHooks.onTravelToDimension((Entity)player, (int)target.field_71093_bK)) {
                throw new CommandException("commands.farmers_future_delight.spectate.invalid_target", new Object[]{target.func_70005_c_()});
            }
            player.func_184210_p();
            server.func_184103_al().transferPlayerToDimension(player, target.field_71093_bK, (world, entity, yaw) -> entity.func_70012_b(target.field_70165_t, target.field_70163_u, target.field_70161_v, player.field_70177_z, player.field_70125_A));
        }
        player.func_175399_e(target);
        FFDCommandPredicates.recordResult(sender, 1);
        if (target == null) {
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.farmers_future_delight.spectate.stopped", new Object[0]));
        } else {
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.farmers_future_delight.spectate.started", new Object[]{target.func_145748_c_()}));
        }
    }
}

