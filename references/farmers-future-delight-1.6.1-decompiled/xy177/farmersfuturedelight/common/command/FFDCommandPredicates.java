/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.Futures
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.CommandException
 *  net.minecraft.command.CommandExecuteAt
 *  net.minecraft.command.CommandResultStats$Type
 *  net.minecraft.command.EntityNotFoundException
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.nbt.JsonToNBT
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.scoreboard.Score
 *  net.minecraft.scoreboard.ScoreObjective
 *  net.minecraft.scoreboard.Scoreboard
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraft.util.text.TextFormatting
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.storage.loot.LootContext
 *  net.minecraft.world.storage.loot.LootContext$Builder
 *  net.minecraft.world.storage.loot.conditions.LootCondition
 *  net.minecraft.world.storage.loot.conditions.LootConditionManager$Serializer
 *  net.minecraftforge.common.DimensionManager
 *  net.minecraftforge.event.CommandEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common.command;

import com.google.common.util.concurrent.Futures;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Future;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandExecuteAt;
import net.minecraft.command.CommandResultStats;
import net.minecraft.command.EntityNotFoundException;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.conditions.LootConditionManager;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.event.CommandEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.api.CommandStorageApi;
import xy177.farmersfuturedelight.common.command.CommandData;
import xy177.farmersfuturedelight.common.command.ConditionResult;
import xy177.farmersfuturedelight.common.command.ContextSender;
import xy177.farmersfuturedelight.common.command.FFDCommandCoordinates;
import xy177.farmersfuturedelight.common.command.FFDCommandEntities;
import xy177.farmersfuturedelight.common.command.FFDNbtPath;
import xy177.farmersfuturedelight.common.world.biome.FFDBiomeCompatibility;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDCommandPredicates {
    private static final Gson CONDITION_GSON = new GsonBuilder().registerTypeHierarchyAdapter(LootCondition.class, (Object)new LootConditionManager.Serializer()).create();

    private FFDCommandPredicates() {
    }

    public static void recordResult(ICommandSender sender, int result) {
        sender.func_174794_a(CommandResultStats.Type.QUERY_RESULT, result);
        if (sender instanceof ContextSender) {
            ((ContextSender)sender).setCommandResult(result, true);
        }
    }

    @SubscribeEvent
    public static void onCommand(CommandEvent event) {
        if (!(event.getCommand() instanceof CommandExecuteAt)) {
            return;
        }
        String[] arguments = event.getParameters();
        if (!(arguments.length >= 2 && ("if".equals(arguments[0]) || "unless".equals(arguments[0]) || "as".equals(arguments[0]) || "at".equals(arguments[0]) || "in".equals(arguments[0]) || "positioned".equals(arguments[0]) || "align".equals(arguments[0]) || "rotated".equals(arguments[0]) || "facing".equals(arguments[0]) || "anchored".equals(arguments[0]) || "store".equals(arguments[0])))) {
            return;
        }
        event.setCanceled(true);
        MinecraftServer server = event.getSender().func_184102_h();
        if (server != null && !server.func_152345_ab()) {
            Futures.getUnchecked((Future)server.func_152344_a(() -> FFDCommandPredicates.executeConditionalCommand(event.getSender(), arguments)));
        } else {
            FFDCommandPredicates.executeConditionalCommand(event.getSender(), arguments);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static void executeConditionalCommand(ICommandSender sender, String[] arguments) {
        block64: {
            try {
                void var10_58;
                void var12_84;
                MinecraftServer server = sender.func_184102_h();
                if (server == null) {
                    throw new CommandException("commands.farmers_future_delight.predicate.unavailable", new Object[0]);
                }
                ArrayList<ContextSender> contexts = new ArrayList<ContextSender>();
                contexts.add(sender instanceof ContextSender ? (ContextSender)sender : new ContextSender(sender, sender.func_174793_f(), sender.func_130014_f_(), sender.func_174791_d()));
                ArrayList<ScoreStore> scoreStores = new ArrayList<ScoreStore>();
                ArrayList<DataStore> dataStores = new ArrayList<DataStore>();
                int cursor = 0;
                while (cursor < arguments.length && !"run".equals(arguments[cursor])) {
                    String subcommand = arguments[cursor];
                    if ("as".equals(subcommand) || "at".equals(subcommand)) {
                        if (cursor + 1 >= arguments.length) {
                            throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
                        }
                        ArrayList<ContextSender> expanded = new ArrayList<ContextSender>();
                        for (ContextSender contextSender : contexts) {
                            for (Entity entity : FFDCommandPredicates.getEntities(server, contextSender, arguments[cursor + 1])) {
                                expanded.add("as".equals(subcommand) ? contextSender.withExecutor(entity) : contextSender.at(entity));
                            }
                        }
                        contexts = expanded;
                        cursor += 2;
                        continue;
                    }
                    if ("in".equals(subcommand)) {
                        if (cursor + 1 >= arguments.length) {
                            throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
                        }
                        int dimensionId = FFDCommandPredicates.parseDimensionId(arguments[cursor + 1]);
                        if (!DimensionManager.isDimensionRegistered((int)dimensionId)) {
                            throw new CommandException("commands.farmers_future_delight.execute.dimension_invalid", new Object[]{arguments[cursor + 1]});
                        }
                        WorldServer targetWorld = server.func_71218_a(dimensionId);
                        if (targetWorld == null) {
                            throw new CommandException("commands.farmers_future_delight.execute.dimension_unloaded", new Object[]{arguments[cursor + 1]});
                        }
                        ArrayList<ContextSender> arrayList = new ArrayList<ContextSender>();
                        for (ContextSender contextSender : contexts) {
                            arrayList.add(contextSender.in((World)targetWorld));
                        }
                        contexts = arrayList;
                        cursor += 2;
                        continue;
                    }
                    if ("positioned".equals(subcommand)) {
                        if (cursor + 1 >= arguments.length) {
                            throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
                        }
                        if ("over".equals(arguments[cursor + 1])) {
                            if (cursor + 2 >= arguments.length) {
                                throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
                            }
                            String heightmap = FFDCommandPredicates.validateHeightmap(arguments[cursor + 2]);
                            ArrayList<ContextSender> positioned = new ArrayList<ContextSender>();
                            for (ContextSender context4 : contexts) {
                                Vec3d vec3d = context4.func_174791_d();
                                int x = (int)Math.floor(vec3d.field_72450_a);
                                int z = (int)Math.floor(vec3d.field_72449_c);
                                int y = FFDCommandPredicates.getHeightmapHeight(context4.func_130014_f_(), x, z, heightmap);
                                positioned.add(context4.positionedAt(new Vec3d(vec3d.field_72450_a, (double)y, vec3d.field_72449_c)));
                            }
                            contexts = positioned;
                            cursor += 3;
                            continue;
                        }
                        if ("as".equals(arguments[cursor + 1])) {
                            if (cursor + 2 >= arguments.length) {
                                throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
                            }
                            ArrayList<ContextSender> expanded = new ArrayList<ContextSender>();
                            for (ContextSender contextSender : contexts) {
                                for (Entity entity : FFDCommandPredicates.getEntities(server, contextSender, arguments[cursor + 2])) {
                                    expanded.add(contextSender.positionedAt(entity));
                                }
                            }
                            contexts = expanded;
                            cursor += 3;
                            continue;
                        }
                        if (cursor + 3 >= arguments.length) {
                            throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
                        }
                        FFDCommandPredicates.validateCoordinates(arguments, cursor + 1, true);
                        ArrayList<ContextSender> positioned = new ArrayList<ContextSender>();
                        for (ContextSender contextSender : contexts) {
                            positioned.add(contextSender.positionedAtFeet(FFDCommandPredicates.parseCoordinates(contextSender, arguments, cursor + 1, true)));
                        }
                        contexts = positioned;
                        cursor += 4;
                        continue;
                    }
                    if ("rotated".equals(subcommand)) {
                        if (cursor + 1 >= arguments.length) {
                            throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
                        }
                        if ("as".equals(arguments[cursor + 1])) {
                            if (cursor + 2 >= arguments.length) {
                                throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
                            }
                            ArrayList<ContextSender> rotated = new ArrayList<ContextSender>();
                            for (ContextSender contextSender : contexts) {
                                for (Entity entity : FFDCommandPredicates.getEntities(server, contextSender, arguments[cursor + 2])) {
                                    rotated.add(contextSender.withRotation(entity.field_70125_A, entity.field_70177_z));
                                }
                            }
                            contexts = rotated;
                            cursor += 3;
                            continue;
                        }
                        if (cursor + 2 >= arguments.length) {
                            throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
                        }
                        CommandBase.func_175761_b((double)0.0, (String)arguments[cursor + 1], (boolean)false);
                        CommandBase.func_175761_b((double)0.0, (String)arguments[cursor + 2], (boolean)false);
                        ArrayList<ContextSender> rotated = new ArrayList<ContextSender>();
                        for (ContextSender contextSender : contexts) {
                            double yaw = CommandBase.func_175761_b((double)contextSender.getYaw(), (String)arguments[cursor + 1], (boolean)false);
                            double pitch = CommandBase.func_175761_b((double)contextSender.getPitch(), (String)arguments[cursor + 2], (boolean)false);
                            rotated.add(contextSender.withRotation((float)pitch, (float)yaw));
                        }
                        contexts = rotated;
                        cursor += 3;
                        continue;
                    }
                    if ("facing".equals(subcommand)) {
                        if (cursor + 1 >= arguments.length) {
                            throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
                        }
                        if ("entity".equals(arguments[cursor + 1])) {
                            if (cursor + 3 >= arguments.length) {
                                throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
                            }
                            boolean targetEyes = FFDCommandPredicates.parseAnchor(arguments[cursor + 3]);
                            ArrayList<ContextSender> facing = new ArrayList<ContextSender>();
                            for (ContextSender context5 : contexts) {
                                for (Entity target2 : FFDCommandPredicates.getEntities(server, context5, arguments[cursor + 2])) {
                                    double targetY = target2.field_70163_u + (targetEyes ? (double)target2.func_70047_e() : 0.0);
                                    facing.add(context5.facing(new Vec3d(target2.field_70165_t, targetY, target2.field_70161_v)));
                                }
                            }
                            contexts = facing;
                            cursor += 4;
                            continue;
                        }
                        if (cursor + 3 >= arguments.length) {
                            throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
                        }
                        FFDCommandPredicates.validateCoordinates(arguments, cursor + 1, false);
                        ArrayList<ContextSender> facing = new ArrayList<ContextSender>();
                        for (ContextSender contextSender : contexts) {
                            facing.add(contextSender.facing(FFDCommandPredicates.parseCoordinates(contextSender, arguments, cursor + 1, false)));
                        }
                        contexts = facing;
                        cursor += 4;
                        continue;
                    }
                    if ("anchored".equals(subcommand)) {
                        if (cursor + 1 >= arguments.length) {
                            throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
                        }
                        boolean eyesAnchor = FFDCommandPredicates.parseAnchor(arguments[cursor + 1]);
                        ArrayList<ContextSender> anchored = new ArrayList<ContextSender>();
                        for (ContextSender context6 : contexts) {
                            anchored.add(context6.withEyesAnchor(eyesAnchor));
                        }
                        contexts = anchored;
                        cursor += 2;
                        continue;
                    }
                    if ("align".equals(subcommand)) {
                        if (cursor + 1 >= arguments.length) {
                            throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
                        }
                        ArrayList<ContextSender> aligned = new ArrayList<ContextSender>();
                        for (ContextSender contextSender : contexts) {
                            aligned.add(contextSender.positionedAt(FFDCommandPredicates.alignPosition(contextSender.func_174791_d(), arguments[cursor + 1])));
                        }
                        contexts = aligned;
                        cursor += 2;
                        continue;
                    }
                    if ("store".equals(subcommand)) {
                        if (cursor + 2 < arguments.length && "score".equals(arguments[cursor + 2])) {
                            ScoreStore store = FFDCommandPredicates.parseScoreStore(arguments, cursor);
                            scoreStores.add(store);
                            cursor += store.length;
                            continue;
                        }
                        DataStore store = FFDCommandPredicates.parseDataStore(arguments, cursor);
                        dataStores.add(store);
                        cursor += store.length;
                        continue;
                    }
                    if ("if".equals(subcommand) || "unless".equals(subcommand)) {
                        ArrayList<ContextSender> matching = new ArrayList<ContextSender>();
                        int conditionLength = FFDCommandPredicates.getConditionLength(arguments, cursor);
                        if (cursor + conditionLength > arguments.length) {
                            throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
                        }
                        for (ContextSender context7 : contexts) {
                            ConditionResult conditionResult = FFDCommandPredicates.evaluateCondition(server, context7, arguments, cursor);
                            if (conditionResult.matches != "if".equals(subcommand)) continue;
                            matching.add(context7);
                        }
                        contexts = matching;
                        cursor += conditionLength;
                        continue;
                    }
                    throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
                }
                if (cursor + 1 >= arguments.length || !"run".equals(arguments[cursor])) {
                    throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
                }
                ArrayList resolvedStores = new ArrayList();
                ArrayList resolvedDataStores = new ArrayList();
                if (!scoreStores.isEmpty()) {
                    for (ContextSender contextSender : contexts) {
                        ArrayList<ResolvedScoreStore> contextStores = new ArrayList<ResolvedScoreStore>();
                        for (ScoreStore store : scoreStores) {
                            contextStores.add(store.resolve(server, contextSender));
                        }
                        resolvedStores.add(contextStores);
                    }
                }
                if (!dataStores.isEmpty()) {
                    for (ContextSender contextSender : contexts) {
                        ArrayList<ResolvedDataStore> contextStores = new ArrayList<ResolvedDataStore>();
                        for (DataStore store : dataStores) {
                            contextStores.add(store.resolve(server, contextSender, arguments));
                        }
                        resolvedDataStores.add(contextStores);
                    }
                }
                String nestedCommand = String.join((CharSequence)" ", Arrays.copyOfRange(arguments, cursor + 1, arguments.length));
                boolean bl = false;
                boolean succeeded = false;
                boolean bl2 = false;
                while (var12_84 < contexts.size()) {
                    ContextSender context = (ContextSender)contexts.get((int)var12_84);
                    context.clearCommandResult();
                    int executions = server.func_71187_D().func_71556_a((ICommandSender)context, nestedCommand);
                    int result = context.getCommandResult(executions);
                    boolean contextSucceeded = context.didCommandSucceed(executions);
                    var10_58 += result;
                    succeeded |= contextSucceeded;
                    if (!scoreStores.isEmpty()) {
                        for (Object store : (List)resolvedStores.get((int)var12_84)) {
                            ((ResolvedScoreStore)store).apply(result, contextSucceeded);
                        }
                    }
                    if (!dataStores.isEmpty()) {
                        for (Object store : (List)resolvedDataStores.get((int)var12_84)) {
                            ((ResolvedDataStore)store).apply(result, contextSucceeded);
                        }
                    }
                    ++var12_84;
                }
                sender.func_174794_a(CommandResultStats.Type.SUCCESS_COUNT, (int)var10_58);
                if (sender instanceof ContextSender) {
                    ((ContextSender)sender).setCommandResult((int)var10_58, succeeded);
                }
            }
            catch (CommandException exception) {
                TextComponentTranslation message = new TextComponentTranslation(exception.getMessage(), exception.func_74844_a());
                message.func_150256_b().func_150238_a(TextFormatting.RED);
                sender.func_145747_a((ITextComponent)message);
                sender.func_174794_a(CommandResultStats.Type.SUCCESS_COUNT, 0);
                if (!(sender instanceof ContextSender)) break block64;
                ((ContextSender)sender).setCommandResult(0, false);
            }
        }
    }

    private static List<Entity> getEntities(MinecraftServer server, ICommandSender sender, String selector) throws CommandException {
        try {
            return FFDCommandEntities.getEntities(server, sender, selector);
        }
        catch (EntityNotFoundException exception) {
            return Collections.emptyList();
        }
    }

    private static int getConditionLength(String[] arguments, int cursor) throws CommandException {
        if (cursor + 1 >= arguments.length) {
            throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
        }
        String condition = arguments[cursor + 1];
        if ("score".equals(condition)) {
            if (cursor + 4 >= arguments.length) {
                throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
            }
            String operation = arguments[cursor + 4];
            if ("matches".equals(operation)) {
                if (cursor + 5 >= arguments.length) {
                    throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
                }
                FFDCommandPredicates.parseScoreRange(arguments[cursor + 5]);
                return 6;
            }
            if (!FFDCommandPredicates.isScoreOperation(operation) || cursor + 6 >= arguments.length) {
                throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
            }
            return 7;
        }
        if ("predicate".equals(condition) || "entity".equals(condition) || "dimension".equals(condition)) {
            return 3;
        }
        if ("loaded".equals(condition)) {
            return 5;
        }
        if ("biome".equals(condition)) {
            return 6;
        }
        if ("block".equals(condition)) {
            return 6;
        }
        if ("blocks".equals(condition)) {
            return 12;
        }
        if ("data".equals(condition)) {
            int target = cursor + 2;
            if (target >= arguments.length) {
                throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
            }
            if ("storage".equals(arguments[target])) {
                return 5;
            }
            if ("entity".equals(arguments[target])) {
                return 5;
            }
            if ("block".equals(arguments[target])) {
                return 7;
            }
        }
        throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
    }

    private static ScoreStore parseScoreStore(String[] arguments, int cursor) throws CommandException {
        if (cursor + 4 >= arguments.length || !"result".equals(arguments[cursor + 1]) && !"success".equals(arguments[cursor + 1]) || !"score".equals(arguments[cursor + 2])) {
            throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
        }
        return new ScoreStore("result".equals(arguments[cursor + 1]), arguments[cursor + 3], arguments[cursor + 4], 5);
    }

    private static DataStore parseDataStore(String[] arguments, int cursor) throws CommandException {
        if (cursor + 2 >= arguments.length || !"result".equals(arguments[cursor + 1]) && !"success".equals(arguments[cursor + 1])) {
            throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
        }
        int targetStart = cursor + ("data".equals(arguments[cursor + 2]) ? 3 : 2);
        int targetLength = CommandData.getExecuteStoreTargetLength(arguments, targetStart);
        int pathIndex = targetStart + targetLength;
        int typeIndex = pathIndex + 1;
        int scaleIndex = pathIndex + 2;
        if (scaleIndex >= arguments.length) {
            throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
        }
        String type = arguments[typeIndex];
        if (!("byte".equals(type) || "short".equals(type) || "int".equals(type) || "long".equals(type) || "float".equals(type) || "double".equals(type))) {
            throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
        }
        try {
            double scale = Double.parseDouble(arguments[scaleIndex]);
            if (!Double.isFinite(scale)) {
                throw new NumberFormatException();
            }
        }
        catch (NumberFormatException exception) {
            throw new CommandException("commands.farmers_future_delight.execute.invalid_scale", new Object[]{arguments[scaleIndex]});
        }
        return new DataStore("result".equals(arguments[cursor + 1]), targetStart, pathIndex, typeIndex, scaleIndex, scaleIndex - cursor + 1);
    }

    private static BlockPos parseBlockPosition(ContextSender sender, String[] arguments, int start) throws CommandException {
        return FFDCommandCoordinates.parseBlockPosition(sender, arguments, start);
    }

    private static Vec3d parseCoordinates(ContextSender sender, String[] arguments, int start, boolean centerBlock) throws CommandException {
        return FFDCommandCoordinates.parse(sender, arguments, start, centerBlock);
    }

    private static void validateCoordinates(String[] arguments, int start, boolean centerBlock) throws CommandException {
        FFDCommandCoordinates.validate(arguments, start, centerBlock);
    }

    private static Vec3d alignPosition(Vec3d position, String axes) throws CommandException {
        boolean alignX = false;
        boolean alignY = false;
        boolean alignZ = false;
        for (int index = 0; index < axes.length(); ++index) {
            char axis = axes.charAt(index);
            if (axis == 'x' && !alignX) {
                alignX = true;
                continue;
            }
            if (axis == 'y' && !alignY) {
                alignY = true;
                continue;
            }
            if (axis == 'z' && !alignZ) {
                alignZ = true;
                continue;
            }
            throw new CommandException("commands.farmers_future_delight.execute.invalid_axes", new Object[]{axes});
        }
        if (!(alignX || alignY || alignZ)) {
            throw new CommandException("commands.farmers_future_delight.execute.invalid_axes", new Object[]{axes});
        }
        return new Vec3d(alignX ? Math.floor(position.field_72450_a) : position.field_72450_a, alignY ? Math.floor(position.field_72448_b) : position.field_72448_b, alignZ ? Math.floor(position.field_72449_c) : position.field_72449_c);
    }

    private static String validateHeightmap(String value) throws CommandException {
        switch (value) {
            case "world_surface": 
            case "ocean_floor": 
            case "motion_blocking": 
            case "motion_blocking_no_leaves": {
                return value;
            }
        }
        throw new CommandException("commands.farmers_future_delight.execute.heightmap_invalid", new Object[]{value});
    }

    private static int getHeightmapHeight(World world, int x, int z, String heightmap) throws CommandException {
        int minimumY = FFDHeightHooks.minY(world);
        int maximumY = FFDHeightHooks.maxYExclusive(world);
        if (!world.func_175667_e(new BlockPos(x, minimumY, z))) {
            throw new CommandException("commands.farmers_future_delight.data.block_unloaded", new Object[]{x, minimumY, z});
        }
        for (int y = maximumY - 1; y >= minimumY; --y) {
            boolean matches;
            BlockPos position = new BlockPos(x, y, z);
            IBlockState state = world.func_180495_p(position);
            Material material = state.func_185904_a();
            boolean blocking = material.func_76230_c();
            boolean liquid = material.func_76224_d();
            switch (heightmap) {
                case "world_surface": {
                    matches = !state.func_177230_c().isAir(state, (IBlockAccess)world, position);
                    break;
                }
                case "ocean_floor": {
                    matches = blocking;
                    break;
                }
                case "motion_blocking": {
                    matches = blocking || liquid;
                    break;
                }
                case "motion_blocking_no_leaves": {
                    matches = blocking && material != Material.field_151584_j || liquid;
                    break;
                }
                default: {
                    throw new CommandException("commands.farmers_future_delight.execute.heightmap_invalid", new Object[]{heightmap});
                }
            }
            if (!matches) continue;
            return y + 1;
        }
        return minimumY;
    }

    private static ConditionResult evaluateCondition(MinecraftServer server, ContextSender sender, String[] arguments, int cursor) throws CommandException {
        int length;
        boolean result;
        String conditionType = arguments[cursor + 1];
        World senderWorld = sender.func_130014_f_();
        WorldServer world = senderWorld instanceof WorldServer ? (WorldServer)senderWorld : server.field_71305_c[0];
        Entity executor = sender.func_174793_f();
        if ("predicate".equals(conditionType)) {
            LootContext.Builder builder = new LootContext.Builder(world);
            if (executor != null) {
                builder.func_186472_a(executor);
            }
            if (executor instanceof EntityPlayer) {
                EntityPlayer player = (EntityPlayer)executor;
                builder.func_186470_a(player).func_186469_a(player.func_184817_da());
            }
            result = FFDCommandPredicates.testPredicate(world, FFDCommandPredicates.parseId(arguments[cursor + 2]), builder.func_186471_a(), world.field_73012_v, new ArrayList<ResourceLocation>());
            length = 3;
        } else if ("entity".equals(conditionType)) {
            result = !FFDCommandPredicates.getEntities(server, sender, arguments[cursor + 2]).isEmpty();
            length = 3;
        } else if ("score".equals(conditionType)) {
            if (cursor + 4 >= arguments.length) {
                throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
            }
            Scoreboard scoreboard = world.func_96441_U();
            Integer targetScore = FFDCommandPredicates.getScoreValue(scoreboard, server, sender, arguments[cursor + 2], arguments[cursor + 3]);
            String operation = arguments[cursor + 4];
            if ("matches".equals(operation)) {
                if (cursor + 5 >= arguments.length) {
                    throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
                }
                int[] range = FFDCommandPredicates.parseScoreRange(arguments[cursor + 5]);
                result = targetScore != null && targetScore >= range[0] && targetScore <= range[1];
                length = 6;
            } else {
                if (cursor + 6 >= arguments.length) {
                    throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
                }
                Integer sourceScore = FFDCommandPredicates.getScoreValue(scoreboard, server, sender, arguments[cursor + 5], arguments[cursor + 6]);
                result = targetScore != null && sourceScore != null && FFDCommandPredicates.compareScores(targetScore, sourceScore, operation);
                length = 7;
            }
        } else if ("dimension".equals(conditionType)) {
            result = world.field_73011_w.getDimension() == FFDCommandPredicates.parseDimensionId(arguments[cursor + 2]);
            length = 3;
        } else if ("loaded".equals(conditionType)) {
            BlockPos position = FFDCommandPredicates.parseBlockPosition(sender, arguments, cursor + 2);
            result = world.func_175667_e(position);
            length = 5;
        } else if ("biome".equals(conditionType)) {
            BlockPos position = FFDCommandPredicates.parseBlockPosition(sender, arguments, cursor + 2);
            ResourceLocation biomeId = FFDCommandPredicates.parseId(arguments[cursor + 5]);
            if (!FFDBiomeCompatibility.isKnown(biomeId)) {
                throw new CommandException("commands.farmers_future_delight.execute.biome_unknown", new Object[]{biomeId});
            }
            result = FFDBiomeCompatibility.matches((World)world, position, biomeId);
            length = 6;
        } else if ("block".equals(conditionType)) {
            if (cursor + 5 >= arguments.length) {
                throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
            }
            BlockPos position = FFDCommandPredicates.parseBlockPosition(sender, arguments, cursor + 2);
            result = FFDCommandPredicates.testBlock(world, position, arguments[cursor + 5]);
            length = 6;
        } else if ("blocks".equals(conditionType)) {
            if (cursor + 11 >= arguments.length) {
                throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
            }
            result = FFDCommandPredicates.testBlocks(world, sender, arguments, cursor + 2, arguments[cursor + 11]);
            length = 12;
        } else if ("data".equals(conditionType)) {
            FFDNbtPath path;
            int pathIndex;
            NBTTagCompound targetData;
            int targetIndex = cursor + 2;
            if (targetIndex >= arguments.length) {
                throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
            }
            if ("storage".equals(arguments[targetIndex])) {
                if (targetIndex + 2 >= arguments.length) {
                    throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
                }
                ResourceLocation storageId = FFDCommandPredicates.parseId(arguments[targetIndex + 1]);
                targetData = CommandStorageApi.get(server, storageId);
                pathIndex = targetIndex + 2;
            } else if ("entity".equals(arguments[targetIndex])) {
                if (targetIndex + 2 >= arguments.length) {
                    throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
                }
                Entity target = FFDCommandEntities.getEntity(server, sender, arguments[targetIndex + 1]);
                targetData = target.func_189511_e(new NBTTagCompound());
                pathIndex = targetIndex + 2;
            } else if ("block".equals(arguments[targetIndex])) {
                BlockPos position = FFDCommandPredicates.parseBlockPosition(sender, arguments, targetIndex + 1);
                if (!world.func_175667_e(position)) {
                    throw new CommandException("commands.farmers_future_delight.data.block_unloaded", new Object[]{position.func_177958_n(), position.func_177956_o(), position.func_177952_p()});
                }
                TileEntity tile = world.func_175625_s(position);
                if (tile == null) {
                    throw new CommandException("commands.farmers_future_delight.data.no_block_entity", new Object[]{position.func_177958_n(), position.func_177956_o(), position.func_177952_p()});
                }
                targetData = tile.func_189515_b(new NBTTagCompound());
                pathIndex = targetIndex + 4;
            } else {
                throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
            }
            if (pathIndex >= arguments.length) {
                throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
            }
            try {
                path = FFDNbtPath.parse(arguments[pathIndex]);
            }
            catch (IllegalArgumentException exception) {
                throw new CommandException("commands.farmers_future_delight.data.invalid_path", new Object[]{arguments[pathIndex]});
            }
            result = !path.get(targetData).isEmpty();
            length = pathIndex - cursor + 1;
        } else {
            throw new CommandException("commands.farmers_future_delight.execute.usage", new Object[0]);
        }
        return new ConditionResult(result, length);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static boolean testPredicate(WorldServer world, ResourceLocation id, LootContext context, Random random, List<ResourceLocation> references) throws CommandException {
        if (references.contains(id)) {
            throw new CommandException("commands.farmers_future_delight.predicate.circular", new Object[]{id});
        }
        references.add(id);
        try {
            JsonElement root = FFDCommandPredicates.readPredicate(world, id);
            boolean bl = FFDCommandPredicates.testNode(world, root, context, random, references);
            return bl;
        }
        finally {
            references.remove(references.size() - 1);
        }
    }

    private static boolean testNode(WorldServer world, JsonElement element, LootContext context, Random random, List<ResourceLocation> references) throws CommandException {
        String typeKey;
        if (element.isJsonArray()) {
            for (JsonElement value : element.getAsJsonArray()) {
                if (FFDCommandPredicates.testNode(world, value, context, random, references)) continue;
                return false;
            }
            return true;
        }
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
            return FFDCommandPredicates.testPredicate(world, FFDCommandPredicates.parseId(element.getAsString()), context, random, references);
        }
        if (!element.isJsonObject()) {
            throw new CommandException("commands.farmers_future_delight.predicate.invalid", new Object[0]);
        }
        JsonObject object = element.getAsJsonObject();
        if (object.has("conditions") && !object.has("condition") && !object.has("type")) {
            JsonElement conditions = object.get("conditions");
            if (!conditions.isJsonArray()) {
                throw new CommandException("commands.farmers_future_delight.predicate.invalid", new Object[0]);
            }
            return FFDCommandPredicates.testNode(world, conditions, context, random, references);
        }
        String string = typeKey = object.has("type") ? "type" : "condition";
        if (!object.has(typeKey) || !object.get(typeKey).isJsonPrimitive()) {
            throw new CommandException("commands.farmers_future_delight.predicate.invalid", new Object[0]);
        }
        String type = object.get(typeKey).getAsString();
        if ("minecraft:all_of".equals(type)) {
            return FFDCommandPredicates.testTerms(world, object, "terms", true, context, random, references);
        }
        if ("minecraft:any_of".equals(type)) {
            return FFDCommandPredicates.testTerms(world, object, "terms", false, context, random, references);
        }
        if ("minecraft:inverted".equals(type)) {
            JsonElement term = object.get("term");
            if (term == null) {
                throw new CommandException("commands.farmers_future_delight.predicate.invalid", new Object[0]);
            }
            return !FFDCommandPredicates.testNode(world, term, context, random, references);
        }
        if ("minecraft:reference".equals(type)) {
            JsonElement name = object.get("name");
            if (name == null || !name.isJsonPrimitive()) {
                throw new CommandException("commands.farmers_future_delight.predicate.invalid", new Object[0]);
            }
            ResourceLocation referenceId = FFDCommandPredicates.parseId(name.getAsString());
            return FFDCommandPredicates.testPredicate(world, referenceId, context, random, references);
        }
        if ("minecraft:weather_check".equals(type) || "weather_check".equals(type)) {
            return FFDCommandPredicates.testWeatherCheck(world, object);
        }
        if ("minecraft:time_check".equals(type) || "time_check".equals(type)) {
            return FFDCommandPredicates.testTimeCheck(world, object);
        }
        try {
            LootCondition condition;
            JsonObject legacy = object;
            if ("type".equals(typeKey)) {
                legacy = new JsonObject();
                for (Map.Entry property : object.entrySet()) {
                    if ("type".equals(property.getKey())) continue;
                    legacy.add((String)property.getKey(), (JsonElement)property.getValue());
                }
                legacy.addProperty("condition", type);
            }
            return (condition = (LootCondition)CONDITION_GSON.fromJson((JsonElement)legacy, LootCondition.class)) != null && condition.func_186618_a(random, context);
        }
        catch (RuntimeException exception) {
            throw new CommandException("commands.farmers_future_delight.predicate.invalid_type", new Object[]{type});
        }
    }

    private static boolean testWeatherCheck(WorldServer world, JsonObject object) throws CommandException {
        if (!(!object.has("raining") || object.get("raining").isJsonPrimitive() && object.getAsJsonPrimitive("raining").isBoolean())) {
            throw new CommandException("commands.farmers_future_delight.predicate.invalid", new Object[0]);
        }
        if (!(!object.has("thundering") || object.get("thundering").isJsonPrimitive() && object.getAsJsonPrimitive("thundering").isBoolean())) {
            throw new CommandException("commands.farmers_future_delight.predicate.invalid", new Object[0]);
        }
        if (object.has("raining") && object.get("raining").getAsBoolean() != world.func_72896_J()) {
            return false;
        }
        return !object.has("thundering") || object.get("thundering").getAsBoolean() == world.func_72911_I();
    }

    private static boolean testTimeCheck(WorldServer world, JsonObject object) throws CommandException {
        int testedTime;
        long time;
        JsonElement value;
        if (object.has("type") || object.has("clock")) {
            if (!(object.has("clock") && object.get("clock").isJsonPrimitive() && object.getAsJsonPrimitive("clock").isString())) {
                throw new CommandException("commands.farmers_future_delight.predicate.invalid", new Object[0]);
            }
            ResourceLocation clock = FFDCommandPredicates.parseId(object.get("clock").getAsString());
            if (!new ResourceLocation("minecraft", "overworld").equals((Object)clock)) {
                throw new CommandException("commands.farmers_future_delight.predicate.clock", new Object[]{clock});
            }
        }
        if ((value = object.get("value")) == null) {
            throw new CommandException("commands.farmers_future_delight.predicate.invalid", new Object[0]);
        }
        int[] range = FFDCommandPredicates.parseIntRange(value);
        long l = time = object.has("clock") ? world.func_73046_m().func_71218_a(0).func_72820_D() : world.func_72820_D();
        if (object.has("period")) {
            long period;
            try {
                JsonElement periodValue = object.get("period");
                if (!periodValue.isJsonPrimitive() || !periodValue.getAsJsonPrimitive().isNumber()) {
                    throw new NumberFormatException();
                }
                period = Long.parseLong(periodValue.getAsString());
            }
            catch (RuntimeException exception) {
                throw new CommandException("commands.farmers_future_delight.predicate.invalid", new Object[0]);
            }
            if (period <= 0L) {
                throw new CommandException("commands.farmers_future_delight.predicate.invalid", new Object[0]);
            }
            time %= period;
        }
        return (testedTime = (int)time) >= range[0] && testedTime <= range[1];
    }

    private static int[] parseIntRange(JsonElement element) throws CommandException {
        try {
            int max;
            if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isNumber()) {
                int exact = FFDCommandPredicates.parseInteger(element);
                return new int[]{exact, exact};
            }
            if (!element.isJsonObject()) {
                throw new NumberFormatException();
            }
            JsonObject object = element.getAsJsonObject();
            int min = object.has("min") ? FFDCommandPredicates.parseInteger(object.get("min")) : Integer.MIN_VALUE;
            int n = max = object.has("max") ? FFDCommandPredicates.parseInteger(object.get("max")) : Integer.MAX_VALUE;
            if (min > max) {
                throw new NumberFormatException();
            }
            return new int[]{min, max};
        }
        catch (RuntimeException exception) {
            throw new CommandException("commands.farmers_future_delight.predicate.invalid", new Object[0]);
        }
    }

    private static int parseInteger(JsonElement element) {
        if (element == null || !element.isJsonPrimitive() || !element.getAsJsonPrimitive().isNumber()) {
            throw new NumberFormatException();
        }
        return Integer.parseInt(element.getAsString());
    }

    private static boolean testTerms(WorldServer world, JsonObject object, String key, boolean all, LootContext context, Random random, List<ResourceLocation> references) throws CommandException {
        JsonElement terms = object.get(key);
        if (terms == null || !terms.isJsonArray()) {
            throw new CommandException("commands.farmers_future_delight.predicate.invalid", new Object[0]);
        }
        JsonArray values = terms.getAsJsonArray();
        for (JsonElement value : values) {
            boolean result = FFDCommandPredicates.testNode(world, value, context, random, references);
            if (all && !result) {
                return false;
            }
            if (all || !result) continue;
            return true;
        }
        return all;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static JsonElement readPredicate(WorldServer world, ResourceLocation id) throws CommandException {
        File root = new File(world.func_72860_G().func_75765_b(), "data");
        try {
            String canonicalRoot = root.getCanonicalPath() + File.separator;
            for (String directory : new String[]{"predicate", "predicates"}) {
                File file = new File(root, id.func_110624_b() + File.separator + directory + File.separator + id.func_110623_a() + ".json");
                if (!file.getCanonicalPath().startsWith(canonicalRoot)) {
                    throw new CommandException("commands.farmers_future_delight.predicate.invalid_id", new Object[]{id});
                }
                if (!file.isFile()) continue;
                try (BufferedReader reader = Files.newBufferedReader(file.toPath(), StandardCharsets.UTF_8);){
                    JsonElement jsonElement = new JsonParser().parse((Reader)reader);
                    return jsonElement;
                }
            }
            String[] stringArray = new String[]{"predicate", "predicates"};
            int n = stringArray.length;
            int n2 = 0;
            while (true) {
                block47: {
                    String directory;
                    if (n2 >= n) {
                        throw new CommandException("commands.farmers_future_delight.predicate.missing", new Object[]{id});
                    }
                    directory = stringArray[n2];
                    String resource = "/data/" + id.func_110624_b() + "/" + directory + "/" + id.func_110623_a() + ".json";
                    InputStream stream = FFDCommandPredicates.class.getResourceAsStream(resource);
                    Throwable throwable = null;
                    if (stream != null) {
                        InputStreamReader reader = new InputStreamReader(stream, StandardCharsets.UTF_8);
                        Throwable throwable2 = null;
                        try {
                            JsonElement jsonElement = new JsonParser().parse((Reader)reader);
                            return jsonElement;
                        }
                        catch (Throwable throwable3) {
                            try {
                                throwable2 = throwable3;
                                throw throwable3;
                            }
                            finally {
                                if (reader != null) {
                                    if (throwable2 != null) {
                                        try {
                                            ((Reader)reader).close();
                                        }
                                        catch (Throwable throwable4) {
                                            throwable2.addSuppressed(throwable4);
                                        }
                                    } else {
                                        ((Reader)reader).close();
                                    }
                                }
                            }
                        }
                    }
                    break block47;
                    {
                        catch (Throwable throwable5) {
                            throwable = throwable5;
                            throw throwable5;
                        }
                        catch (Throwable throwable6) {
                            throw throwable6;
                        }
                    }
                    finally {
                        if (stream != null) {
                            if (throwable != null) {
                                try {
                                    stream.close();
                                }
                                catch (Throwable throwable7) {
                                    throwable.addSuppressed(throwable7);
                                }
                            } else {
                                stream.close();
                            }
                        }
                    }
                }
                ++n2;
            }
        }
        catch (CommandException exception) {
            throw exception;
        }
        catch (Exception exception) {
            throw new CommandException("commands.farmers_future_delight.predicate.invalid", new Object[]{id});
        }
    }

    private static ResourceLocation parseId(String value) throws CommandException {
        try {
            return new ResourceLocation(value);
        }
        catch (RuntimeException exception) {
            throw new CommandException("commands.farmers_future_delight.predicate.invalid_id", new Object[]{value});
        }
    }

    private static int parseDimensionId(String value) throws CommandException {
        if ("minecraft:overworld".equals(value) || "overworld".equals(value)) {
            return 0;
        }
        if ("minecraft:the_nether".equals(value) || "the_nether".equals(value)) {
            return -1;
        }
        if ("minecraft:the_end".equals(value) || "the_end".equals(value)) {
            return 1;
        }
        try {
            return Integer.parseInt(value);
        }
        catch (NumberFormatException exception) {
            throw new CommandException("commands.farmers_future_delight.execute.dimension_invalid", new Object[]{value});
        }
    }

    private static boolean parseAnchor(String value) throws CommandException {
        if ("feet".equals(value)) {
            return false;
        }
        if ("eyes".equals(value)) {
            return true;
        }
        throw new CommandException("commands.farmers_future_delight.execute.invalid_anchor", new Object[]{value});
    }

    private static Integer getScoreValue(Scoreboard scoreboard, MinecraftServer server, ICommandSender sender, String holderName, String objectiveName) throws CommandException {
        String holder;
        ScoreObjective objective = scoreboard.func_96518_b(objectiveName);
        if (objective == null) {
            throw new CommandException("commands.farmers_future_delight.execute.score_objective", new Object[]{objectiveName});
        }
        String string = holder = holderName.startsWith("@") ? FFDCommandEntities.scoreHolder(FFDCommandEntities.getEntity(server, sender, holderName)) : CommandBase.func_184891_e((MinecraftServer)server, (ICommandSender)sender, (String)holderName);
        if (!scoreboard.func_178819_b(holder, objective)) {
            return null;
        }
        Score score = scoreboard.func_96529_a(holder, objective);
        return score.func_96652_c();
    }

    private static int[] parseScoreRange(String value) throws CommandException {
        int separator = value.indexOf("..");
        try {
            int upper;
            if (separator < 0) {
                int exact = Integer.parseInt(value);
                return new int[]{exact, exact};
            }
            if (value.indexOf("..", separator + 2) >= 0) {
                throw new NumberFormatException();
            }
            String minimum = value.substring(0, separator);
            String maximum = value.substring(separator + 2);
            if (minimum.isEmpty() && maximum.isEmpty()) {
                throw new NumberFormatException();
            }
            int lower = minimum.isEmpty() ? Integer.MIN_VALUE : Integer.parseInt(minimum);
            int n = upper = maximum.isEmpty() ? Integer.MAX_VALUE : Integer.parseInt(maximum);
            if (lower > upper) {
                throw new NumberFormatException();
            }
            return new int[]{lower, upper};
        }
        catch (NumberFormatException exception) {
            throw new CommandException("commands.farmers_future_delight.execute.score_range", new Object[]{value});
        }
    }

    private static boolean compareScores(int target, int source, String operation) throws CommandException {
        switch (operation) {
            case "<": {
                return target < source;
            }
            case "<=": {
                return target <= source;
            }
            case "=": {
                return target == source;
            }
            case ">=": {
                return target >= source;
            }
            case ">": {
                return target > source;
            }
        }
        throw new CommandException("commands.farmers_future_delight.execute.score_operation", new Object[]{operation});
    }

    private static boolean isScoreOperation(String operation) {
        return "<".equals(operation) || "<=".equals(operation) || "=".equals(operation) || ">=".equals(operation) || ">".equals(operation);
    }

    private static boolean testBlock(WorldServer world, BlockPos position, String input) throws CommandException {
        NBTTagCompound expected;
        int expectedDataStart;
        ResourceLocation blockId;
        if (!world.func_175667_e(position)) {
            throw new CommandException("commands.farmers_future_delight.data.block_unloaded", new Object[]{position.func_177958_n(), position.func_177956_o(), position.func_177952_p()});
        }
        int propertiesStart = input.indexOf(91);
        int dataStart = input.indexOf(123);
        if (dataStart >= 0 && (propertiesStart < 0 || dataStart < propertiesStart)) {
            propertiesStart = -1;
        }
        int idEnd = input.length();
        if (propertiesStart >= 0) {
            idEnd = Math.min(idEnd, propertiesStart);
        }
        if (dataStart >= 0) {
            idEnd = Math.min(idEnd, dataStart);
        }
        if (!Block.field_149771_c.func_148741_d((Object)(blockId = FFDCommandPredicates.parseBlockId(input.substring(0, idEnd))))) {
            throw new CommandException("commands.farmers_future_delight.execute.block_unknown", new Object[]{blockId});
        }
        Block block = (Block)Block.field_149771_c.func_82594_a((Object)blockId);
        int propertiesEnd = -1;
        if (propertiesStart >= 0 && ((propertiesEnd = input.indexOf(93, propertiesStart + 1)) < 0 || propertiesStart != idEnd || dataStart >= 0 && dataStart < propertiesEnd)) {
            throw new CommandException("commands.farmers_future_delight.execute.block_invalid", new Object[]{input});
        }
        int n = expectedDataStart = propertiesEnd >= 0 ? propertiesEnd + 1 : idEnd;
        if (dataStart >= 0 && dataStart != expectedDataStart) {
            throw new CommandException("commands.farmers_future_delight.execute.block_invalid", new Object[]{input});
        }
        if (dataStart < 0 && expectedDataStart != input.length()) {
            throw new CommandException("commands.farmers_future_delight.execute.block_invalid", new Object[]{input});
        }
        if (propertiesStart < 0 && idEnd != input.length() && dataStart < 0) {
            throw new CommandException("commands.farmers_future_delight.execute.block_invalid", new Object[]{input});
        }
        IBlockState state = world.func_180495_p(position);
        if (state.func_177230_c() != block) {
            return false;
        }
        if (propertiesStart >= 0) {
            String properties = input.substring(propertiesStart + 1, propertiesEnd);
            try {
                if (!CommandBase.func_190791_b((Block)block, (String)properties).apply((Object)state)) {
                    return false;
                }
            }
            catch (Exception exception) {
                throw new CommandException("commands.farmers_future_delight.execute.block_invalid", new Object[]{input});
            }
        }
        if (dataStart < 0) {
            return true;
        }
        if (!input.endsWith("}")) {
            throw new CommandException("commands.farmers_future_delight.execute.block_invalid", new Object[]{input});
        }
        try {
            expected = JsonToNBT.func_180713_a((String)input.substring(dataStart));
        }
        catch (Exception exception) {
            throw new CommandException("commands.farmers_future_delight.execute.block_invalid", new Object[]{input});
        }
        TileEntity tile = world.func_175625_s(position);
        if (tile == null) {
            return false;
        }
        NBTTagCompound actual = tile.func_189515_b(new NBTTagCompound());
        return FFDNbtPath.matchesCompound(expected, (NBTBase)actual);
    }

    private static boolean testBlocks(WorldServer world, ContextSender sender, String[] arguments, int start, String mode) throws CommandException {
        if (!"all".equals(mode) && !"masked".equals(mode)) {
            throw new CommandException("commands.farmers_future_delight.execute.block_invalid", new Object[]{mode});
        }
        BlockPos first = FFDCommandPredicates.parseBlockPosition(sender, arguments, start);
        BlockPos second = FFDCommandPredicates.parseBlockPosition(sender, arguments, start + 3);
        BlockPos destination = FFDCommandPredicates.parseBlockPosition(sender, arguments, start + 6);
        int minX = Math.min(first.func_177958_n(), second.func_177958_n());
        int minY = Math.min(first.func_177956_o(), second.func_177956_o());
        int minZ = Math.min(first.func_177952_p(), second.func_177952_p());
        int maxX = Math.max(first.func_177958_n(), second.func_177958_n());
        int maxY = Math.max(first.func_177956_o(), second.func_177956_o());
        int maxZ = Math.max(first.func_177952_p(), second.func_177952_p());
        long xSpan = (long)maxX - (long)minX + 1L;
        long ySpan = (long)maxY - (long)minY + 1L;
        long zSpan = (long)maxZ - (long)minZ + 1L;
        if (xSpan > 32768L || ySpan > 32768L || zSpan > 32768L || xSpan * ySpan * zSpan > 32768L) {
            throw new CommandException("commands.farmers_future_delight.execute.blocks_too_large", new Object[]{32768});
        }
        long destinationMaxX = (long)destination.func_177958_n() + xSpan - 1L;
        long destinationMaxY = (long)destination.func_177956_o() + ySpan - 1L;
        long destinationMaxZ = (long)destination.func_177952_p() + zSpan - 1L;
        if (destinationMaxX > 30000000L || destinationMaxY > 30000000L || destinationMaxZ > 30000000L) {
            throw new CommandException("commands.farmers_future_delight.execute.block_invalid", new Object[]{destination});
        }
        for (int y = minY; y <= maxY; ++y) {
            for (int z = minZ; z <= maxZ; ++z) {
                for (int x = minX; x <= maxX; ++x) {
                    long targetZ;
                    long targetY;
                    BlockPos sourcePos = new BlockPos(x, y, z);
                    if (!world.func_175667_e(sourcePos)) {
                        throw new CommandException("commands.farmers_future_delight.data.block_unloaded", new Object[]{x, y, z});
                    }
                    IBlockState sourceState = world.func_180495_p(sourcePos);
                    if ("masked".equals(mode) && sourceState.func_177230_c() == Blocks.field_150350_a) continue;
                    long targetX = (long)destination.func_177958_n() + (long)x - (long)minX;
                    BlockPos targetPos = new BlockPos((int)targetX, (int)(targetY = (long)destination.func_177956_o() + (long)y - (long)minY), (int)(targetZ = (long)destination.func_177952_p() + (long)z - (long)minZ));
                    if (!world.func_175667_e(targetPos)) {
                        throw new CommandException("commands.farmers_future_delight.data.block_unloaded", new Object[]{targetX, targetY, targetZ});
                    }
                    if (!sourceState.equals(world.func_180495_p(targetPos))) {
                        return false;
                    }
                    TileEntity sourceTile = world.func_175625_s(sourcePos);
                    if (sourceTile == null) continue;
                    TileEntity targetTile = world.func_175625_s(targetPos);
                    if (targetTile == null || sourceTile.getClass() != targetTile.getClass()) {
                        return false;
                    }
                    NBTTagCompound sourceData = sourceTile.func_189515_b(new NBTTagCompound());
                    NBTTagCompound targetData = targetTile.func_189515_b(new NBTTagCompound());
                    for (String key : new String[]{"id", "x", "y", "z"}) {
                        sourceData.func_82580_o(key);
                        targetData.func_82580_o(key);
                    }
                    if (sourceData.equals((Object)targetData)) continue;
                    return false;
                }
            }
        }
        return true;
    }

    private static ResourceLocation parseBlockId(String value) throws CommandException {
        try {
            return new ResourceLocation(value);
        }
        catch (RuntimeException exception) {
            throw new CommandException("commands.farmers_future_delight.execute.block_invalid", new Object[]{value});
        }
    }

    private static final class ResolvedScoreStore {
        private final Scoreboard scoreboard;
        private final ScoreObjective objective;
        private final List<String> targets;
        private final boolean storeResult;

        private ResolvedScoreStore(Scoreboard scoreboard, ScoreObjective objective, List<String> targets, boolean storeResult) {
            this.scoreboard = scoreboard;
            this.objective = objective;
            this.targets = targets;
            this.storeResult = storeResult;
        }

        private void apply(int commandResult, boolean succeeded) {
            int value = this.storeResult ? commandResult : (succeeded ? 1 : 0);
            for (String target : this.targets) {
                this.scoreboard.func_96529_a(target, this.objective).func_96647_c(value);
            }
        }
    }

    private static final class ScoreStore {
        private final boolean storeResult;
        private final String targets;
        private final String objectiveName;
        private final int length;

        private ScoreStore(boolean storeResult, String targets, String objectiveName, int length) {
            this.storeResult = storeResult;
            this.targets = targets;
            this.objectiveName = objectiveName;
            this.length = length;
        }

        private ResolvedScoreStore resolve(MinecraftServer server, ContextSender sender) throws CommandException {
            Scoreboard scoreboard = sender.func_130014_f_().func_96441_U();
            ScoreObjective objective = scoreboard.func_96518_b(this.objectiveName);
            if (objective == null) {
                throw new CommandException("commands.farmers_future_delight.execute.score_objective", new Object[]{this.objectiveName});
            }
            return new ResolvedScoreStore(scoreboard, objective, this.resolveTargets(server, sender), this.storeResult);
        }

        private List<String> resolveTargets(MinecraftServer server, ContextSender sender) throws CommandException {
            ArrayList<String> names = new ArrayList<String>();
            if ("*".equals(this.targets)) {
                LinkedHashSet<String> tracked = new LinkedHashSet<String>();
                for (Score score : sender.func_130014_f_().func_96441_U().func_96528_e()) {
                    tracked.add(score.func_96653_e());
                }
                names.addAll(tracked);
            } else if (this.targets.startsWith("@")) {
                for (Entity entity : FFDCommandEntities.getEntities(server, sender, this.targets)) {
                    names.add(FFDCommandEntities.scoreHolder(entity));
                }
            } else {
                names.add(this.targets);
            }
            return names;
        }
    }

    private static final class ResolvedDataStore {
        private final CommandData.ExecuteStoreTarget target;
        private final boolean storeResult;

        private ResolvedDataStore(CommandData.ExecuteStoreTarget target, boolean storeResult) {
            this.target = target;
            this.storeResult = storeResult;
        }

        private void apply(int commandResult, boolean succeeded) {
            try {
                this.target.apply(this.storeResult ? commandResult : (succeeded ? 1 : 0), true);
            }
            catch (CommandException commandException) {
                // empty catch block
            }
        }
    }

    private static final class DataStore {
        private final boolean storeResult;
        private final int targetStart;
        private final int pathIndex;
        private final int typeIndex;
        private final int scaleIndex;
        private final int length;

        private DataStore(boolean storeResult, int targetStart, int pathIndex, int typeIndex, int scaleIndex, int length) {
            this.storeResult = storeResult;
            this.targetStart = targetStart;
            this.pathIndex = pathIndex;
            this.typeIndex = typeIndex;
            this.scaleIndex = scaleIndex;
            this.length = length;
        }

        private ResolvedDataStore resolve(MinecraftServer server, ContextSender sender, String[] arguments) throws CommandException {
            return new ResolvedDataStore(CommandData.createExecuteStoreTarget(server, sender, arguments, this.targetStart, this.pathIndex, this.typeIndex, this.scaleIndex), this.storeResult);
        }
    }
}

