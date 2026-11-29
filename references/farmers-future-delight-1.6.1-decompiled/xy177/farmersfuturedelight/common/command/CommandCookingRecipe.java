/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.CommandException
 *  net.minecraft.command.ICommand
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.command.WrongUsageException
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.crafting.CraftingManager
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 */
package xy177.farmersfuturedelight.common.command;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import xy177.farmersfuturedelight.api.WorkstationRecipes;
import xy177.farmersfuturedelight.common.command.FFDServerCommand;
import xy177.farmersfuturedelight.common.registry.FFDCookingRecipeBook;

public final class CommandCookingRecipe
extends FFDServerCommand {
    private final ICommand original;

    public CommandCookingRecipe(ICommand original) {
        this.original = original;
    }

    public String func_71517_b() {
        return this.original.func_71517_b();
    }

    public String func_71518_a(ICommandSender sender) {
        return this.original.func_71518_a(sender);
    }

    public List<String> func_71514_a() {
        return this.original.func_71514_a();
    }

    public int func_82362_a() {
        return this.original instanceof CommandBase ? ((CommandBase)this.original).func_82362_a() : 2;
    }

    public boolean func_184882_a(MinecraftServer server, ICommandSender sender) {
        return this.original.func_184882_a(server, sender);
    }

    public boolean func_82358_a(String[] args, int index) {
        return this.original.func_82358_a(args, index);
    }

    @Override
    protected void executeOnServerThread(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
        if (args.length < 3) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        boolean granted = "give".equalsIgnoreCase(args[0]);
        if (!granted && !"take".equalsIgnoreCase(args[0])) {
            this.original.func_184881_a(server, sender, args);
            return;
        }
        if ("*".equals(args[2])) {
            String[] targeted = (String[])args.clone();
            for (EntityPlayerMP player : CommandCookingRecipe.func_193513_a((MinecraftServer)server, (ICommandSender)sender, (String)args[1])) {
                targeted[1] = player.func_70005_c_();
                this.original.func_184881_a(server, sender, targeted);
                if (granted) {
                    FFDCookingRecipeBook.grantAll(player);
                    continue;
                }
                FFDCookingRecipeBook.revokeAll(player);
            }
            return;
        }
        ResourceLocation id = new ResourceLocation(args[2]);
        if (CraftingManager.func_193373_a((ResourceLocation)id) != null || !CommandCookingRecipe.isCookingRecipe(id)) {
            this.original.func_184881_a(server, sender, args);
            return;
        }
        for (EntityPlayerMP player : CommandCookingRecipe.func_193513_a((MinecraftServer)server, (ICommandSender)sender, (String)args[1])) {
            boolean changed = false;
            for (WorkstationRecipes.Type type : FFDCookingRecipeBook.COOKING_TYPES) {
                if (granted) {
                    changed |= FFDCookingRecipeBook.grant(player, type, id);
                    continue;
                }
                changed |= FFDCookingRecipeBook.revoke(player, type, id);
            }
            if (!changed) {
                throw new CommandException(granted ? "commands.recipe.alreadyHave" : "commands.recipe.dontHave", new Object[]{player.func_70005_c_(), id.toString()});
            }
            CommandCookingRecipe.func_152373_a((ICommandSender)sender, (ICommand)this, (String)(granted ? "commands.recipe.give.success.one" : "commands.recipe.take.success.one"), (Object[])new Object[]{granted ? player.func_70005_c_() : id.toString(), granted ? id.toString() : player.func_70005_c_()});
        }
    }

    private static boolean isCookingRecipe(ResourceLocation id) {
        for (WorkstationRecipes.Type type : FFDCookingRecipeBook.COOKING_TYPES) {
            if (WorkstationRecipes.get(type, id) == null) continue;
            return true;
        }
        return false;
    }

    public List<String> func_184883_a(MinecraftServer server, ICommandSender sender, String[] args, @Nullable BlockPos targetPos) {
        if (args.length != 3) {
            return this.original.func_184883_a(server, sender, args, targetPos);
        }
        LinkedHashSet completions = new LinkedHashSet(this.original.func_184883_a(server, sender, args, targetPos));
        completions.addAll(CommandCookingRecipe.func_71530_a((String[])args, (String[])new String[]{"*"}));
        LinkedHashSet<ResourceLocation> recipes = new LinkedHashSet<ResourceLocation>();
        for (WorkstationRecipes.Type type : FFDCookingRecipeBook.COOKING_TYPES) {
            for (WorkstationRecipes.Recipe recipe : WorkstationRecipes.getRecipes(type)) {
                recipes.add(recipe.getId());
            }
        }
        completions.addAll(CommandCookingRecipe.func_175762_a((String[])args, recipes));
        return new ArrayList<String>(completions);
    }
}

