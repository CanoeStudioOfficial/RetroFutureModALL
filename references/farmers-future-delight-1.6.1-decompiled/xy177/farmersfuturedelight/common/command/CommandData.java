/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.command.CommandException
 *  net.minecraft.command.ICommand
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.command.WrongUsageException
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.nbt.JsonToNBT
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTPrimitive
 *  net.minecraft.nbt.NBTTagByte
 *  net.minecraft.nbt.NBTTagByteArray
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagDouble
 *  net.minecraft.nbt.NBTTagFloat
 *  net.minecraft.nbt.NBTTagInt
 *  net.minecraft.nbt.NBTTagIntArray
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.nbt.NBTTagLong
 *  net.minecraft.nbt.NBTTagShort
 *  net.minecraft.nbt.NBTTagString
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.command;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTPrimitive;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagByteArray;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.server.MinecraftServer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.api.CommandStorageApi;
import xy177.farmersfuturedelight.common.command.FFDCommandCoordinates;
import xy177.farmersfuturedelight.common.command.FFDCommandEntities;
import xy177.farmersfuturedelight.common.command.FFDCommandPredicates;
import xy177.farmersfuturedelight.common.command.FFDNbtPath;
import xy177.farmersfuturedelight.common.command.FFDServerCommand;

public final class CommandData
extends FFDServerCommand {
    public String func_71517_b() {
        return "data";
    }

    public String func_71518_a(ICommandSender sender) {
        return "commands.farmers_future_delight.data.usage";
    }

    public int func_82362_a() {
        return 2;
    }

    @Override
    protected void executeOnServerThread(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
        if (args.length < 2) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        if (!("get".equals(args[0]) || "merge".equals(args[0]) || "remove".equals(args[0]) || "modify".equals(args[0]))) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        ParsedTarget parsed = CommandData.parseTarget(server, sender, args, 1);
        if ("get".equals(args[0])) {
            this.executeGet(sender, parsed.target, args, parsed.nextIndex);
        } else if ("merge".equals(args[0])) {
            this.executeMerge(sender, parsed.target, args, parsed.nextIndex);
        } else if ("remove".equals(args[0])) {
            this.executeRemove(sender, parsed.target, args, parsed.nextIndex);
        } else {
            this.executeModify(server, sender, parsed.target, args, parsed.nextIndex);
        }
    }

    public List<String> func_184883_a(MinecraftServer server, ICommandSender sender, String[] args, @Nullable BlockPos targetPos) {
        if (args.length == 1) {
            return CommandData.func_71530_a((String[])args, (String[])new String[]{"get", "merge", "modify", "remove"});
        }
        if (args.length == 2 && ("get".equals(args[0]) || "merge".equals(args[0]) || "modify".equals(args[0]) || "remove".equals(args[0]))) {
            return CommandData.func_71530_a((String[])args, (String[])new String[]{"entity", "block", "storage"});
        }
        if (args.length == 3 && "storage".equals(args[1])) {
            ArrayList<String> ids = new ArrayList<String>(CommandStorageApi.getIds(server));
            Collections.sort(ids);
            return CommandData.func_175762_a((String[])args, ids);
        }
        if (args.length == 3 && "entity".equals(args[1])) {
            return CommandData.func_71530_a((String[])args, (String[])new String[]{"@s", "@p", "@a", "@e"});
        }
        if (args.length >= 3 && "modify".equals(args[0])) {
            int sourceModeIndex;
            int targetEnd = CommandData.targetEndIndex(args, 1);
            if (targetEnd < 0) {
                return Collections.emptyList();
            }
            int operationIndex = targetEnd + 1;
            if (args.length <= operationIndex) {
                return Collections.emptyList();
            }
            if (args.length == operationIndex + 1) {
                return CommandData.func_71530_a((String[])args, (String[])new String[]{"set", "merge", "append", "prepend", "insert"});
            }
            String operation = args[operationIndex];
            int n = sourceModeIndex = "insert".equals(operation) ? operationIndex + 2 : operationIndex + 1;
            if (args.length <= sourceModeIndex) {
                return Collections.emptyList();
            }
            if (args.length == sourceModeIndex + 1) {
                return "set".equals(operation) ? CommandData.func_71530_a((String[])args, (String[])new String[]{"value", "from", "string"}) : CommandData.func_71530_a((String[])args, (String[])new String[]{"value", "from"});
            }
            if ("from".equals(args[sourceModeIndex]) || "string".equals(args[sourceModeIndex])) {
                int sourceTargetIndex = sourceModeIndex + 1;
                if (args.length == sourceTargetIndex + 1) {
                    return CommandData.func_71530_a((String[])args, (String[])new String[]{"entity", "block", "storage"});
                }
                if (args.length == sourceTargetIndex + 2 && "storage".equals(args[sourceTargetIndex])) {
                    ArrayList<String> ids = new ArrayList<String>(CommandStorageApi.getIds(server));
                    Collections.sort(ids);
                    return CommandData.func_175762_a((String[])args, ids);
                }
                if (args.length == sourceTargetIndex + 2 && "entity".equals(args[sourceTargetIndex])) {
                    return CommandData.func_71530_a((String[])args, (String[])new String[]{"@s", "@p", "@a", "@e"});
                }
            }
        }
        return Collections.emptyList();
    }

    private static int targetEndIndex(String[] args, int startIndex) {
        if (startIndex >= args.length) {
            return -1;
        }
        if ("storage".equals(args[startIndex])) {
            return args.length > startIndex + 2 ? startIndex + 2 : -1;
        }
        if ("entity".equals(args[startIndex])) {
            return args.length > startIndex + 2 ? startIndex + 2 : -1;
        }
        if ("block".equals(args[startIndex])) {
            return args.length > startIndex + 4 ? startIndex + 4 : -1;
        }
        return -1;
    }

    private void executeGet(ICommandSender sender, DataTarget target, String[] args, int startIndex) throws CommandException {
        List<NBTTagCompound> values;
        if (args.length > startIndex + 2) {
            throw new WrongUsageException("commands.farmers_future_delight.data.usage", new Object[0]);
        }
        NBTTagCompound data = target.read();
        String pathText = "";
        if (args.length > startIndex) {
            pathText = args[startIndex];
            values = CommandData.parsePath(pathText).get(data);
            if (values.isEmpty()) {
                throw new CommandException("commands.farmers_future_delight.data.path_missing", new Object[]{pathText});
            }
            if (values.size() != 1) {
                throw new CommandException("commands.farmers_future_delight.data.path_multiple", new Object[]{pathText});
            }
        } else {
            values = Collections.singletonList(data);
        }
        double scale = 1.0;
        if (args.length == startIndex + 2) {
            try {
                scale = Double.parseDouble(args[startIndex + 1]);
            }
            catch (NumberFormatException exception) {
                throw new CommandException("commands.farmers_future_delight.data.invalid_scale", new Object[]{args[startIndex + 1]});
            }
            if (values.size() != 1 || !CommandData.isNumeric((NBTBase)values.get(0))) {
                throw new CommandException("commands.farmers_future_delight.data.not_single_number", new Object[]{pathText});
            }
            double result = ((NBTPrimitive)values.get(0)).func_150286_g() * scale;
            CommandData.func_152373_a((ICommandSender)sender, (ICommand)this, (String)"commands.farmers_future_delight.data.get_scaled", (Object[])new Object[]{target.displayName(), pathText, scale, (int)Math.floor(result)});
            FFDCommandPredicates.recordResult(sender, (int)Math.floor(result));
            return;
        }
        StringBuilder output = new StringBuilder();
        for (NBTBase nBTBase : values) {
            if (output.length() > 0) {
                output.append(", ");
            }
            output.append(nBTBase);
        }
        CommandData.func_152373_a((ICommandSender)sender, (ICommand)this, (String)"commands.farmers_future_delight.data.get", (Object[])new Object[]{target.displayName(), pathText, output.toString()});
        FFDCommandPredicates.recordResult(sender, args.length > startIndex ? CommandData.getDataResult((NBTBase)values.get(0), pathText) : 1);
    }

    private void executeMerge(ICommandSender sender, DataTarget target, String[] args, int startIndex) throws CommandException {
        if (args.length <= startIndex) {
            throw new WrongUsageException("commands.farmers_future_delight.data.usage", new Object[0]);
        }
        NBTTagCompound value = CommandData.parseCompound(args, startIndex);
        NBTTagCompound before = target.read();
        NBTTagCompound after = before.func_74737_b();
        after.func_179237_a(value);
        if (after.equals((Object)before)) {
            throw new CommandException("commands.farmers_future_delight.data.unchanged", new Object[0]);
        }
        target.write(after);
        CommandData.func_152373_a((ICommandSender)sender, (ICommand)this, (String)"commands.farmers_future_delight.data.modified", (Object[])new Object[]{target.displayName()});
        FFDCommandPredicates.recordResult(sender, 1);
    }

    private void executeRemove(ICommandSender sender, DataTarget target, String[] args, int startIndex) throws CommandException {
        if (args.length != startIndex + 1) {
            throw new WrongUsageException("commands.farmers_future_delight.data.usage", new Object[0]);
        }
        NBTTagCompound data = target.read();
        int removed = CommandData.parsePath(args[startIndex]).remove(data);
        if (removed == 0) {
            throw new CommandException("commands.farmers_future_delight.data.path_missing", new Object[]{args[startIndex]});
        }
        target.write(data);
        CommandData.func_152373_a((ICommandSender)sender, (ICommand)this, (String)"commands.farmers_future_delight.data.modified", (Object[])new Object[]{target.displayName()});
        FFDCommandPredicates.recordResult(sender, removed);
    }

    private void executeModify(MinecraftServer server, ICommandSender sender, DataTarget target, String[] args, int startIndex) throws CommandException {
        int changed;
        if (args.length < startIndex + 3) {
            throw new WrongUsageException("commands.farmers_future_delight.data.usage", new Object[0]);
        }
        FFDNbtPath targetPath = CommandData.parsePath(args[startIndex]);
        String operation = args[startIndex + 1];
        int sourceModeIndex = startIndex + 2;
        int insertionIndex = 0;
        if ("insert".equals(operation)) {
            if (args.length < startIndex + 4) {
                throw new WrongUsageException("commands.farmers_future_delight.data.usage", new Object[0]);
            }
            try {
                insertionIndex = Integer.parseInt(args[startIndex + 2]);
            }
            catch (NumberFormatException exception) {
                throw new CommandException("commands.farmers_future_delight.data.invalid_index", new Object[]{args[startIndex + 2]});
            }
            sourceModeIndex = startIndex + 3;
        } else if (!("set".equals(operation) || "merge".equals(operation) || "append".equals(operation) || "prepend".equals(operation))) {
            throw new WrongUsageException("commands.farmers_future_delight.data.usage", new Object[0]);
        }
        List<NBTBase> source = "set".equals(operation) && sourceModeIndex < args.length && "string".equals(args[sourceModeIndex]) ? CommandData.parseStringSource(server, sender, args, sourceModeIndex + 1) : CommandData.parseSource(server, sender, args, sourceModeIndex);
        NBTTagCompound data = target.read();
        if ("set".equals(operation)) {
            changed = source.isEmpty() ? 0 : targetPath.set(data, source.get(source.size() - 1));
        } else if ("merge".equals(operation)) {
            NBTTagCompound merged = new NBTTagCompound();
            for (NBTBase value : source) {
                if (!(value instanceof NBTTagCompound)) {
                    throw new CommandException("commands.farmers_future_delight.data.expected_compound", new Object[]{value.toString()});
                }
                merged.func_179237_a((NBTTagCompound)value);
            }
            changed = targetPath.merge(data, merged);
        } else {
            int index = "prepend".equals(operation) ? 0 : ("append".equals(operation) ? -1 : insertionIndex);
            changed = targetPath.insert(data, index, source);
        }
        if (changed == 0) {
            throw new CommandException("commands.farmers_future_delight.data.unchanged", new Object[0]);
        }
        target.write(data);
        CommandData.func_152373_a((ICommandSender)sender, (ICommand)this, (String)"commands.farmers_future_delight.data.modified", (Object[])new Object[]{target.displayName()});
        FFDCommandPredicates.recordResult(sender, changed);
    }

    private static List<NBTBase> parseSource(MinecraftServer server, ICommandSender sender, String[] args, int index) throws CommandException {
        if (index >= args.length) {
            throw new WrongUsageException("commands.farmers_future_delight.data.usage", new Object[0]);
        }
        if ("value".equals(args[index])) {
            if (index + 1 >= args.length) {
                throw new WrongUsageException("commands.farmers_future_delight.data.usage", new Object[0]);
            }
            return Collections.singletonList(CommandData.parseValue(args, index + 1));
        }
        if ("from".equals(args[index])) {
            ParsedTarget parsed = CommandData.parseTarget(server, sender, args, index + 1);
            NBTTagCompound source = parsed.target.read();
            if (parsed.nextIndex == args.length) {
                return Collections.singletonList(source);
            }
            if (parsed.nextIndex + 1 != args.length) {
                throw new WrongUsageException("commands.farmers_future_delight.data.usage", new Object[0]);
            }
            return CommandData.parsePath(args[parsed.nextIndex]).get(source);
        }
        throw new WrongUsageException("commands.farmers_future_delight.data.usage", new Object[0]);
    }

    private static List<NBTBase> parseStringSource(MinecraftServer server, ICommandSender sender, String[] args, int index) throws CommandException {
        List<NBTTagCompound> values;
        ParsedTarget parsed = CommandData.parseTarget(server, sender, args, index);
        NBTTagCompound source = parsed.target.read();
        Integer substringStart = null;
        Integer substringEnd = null;
        if (parsed.nextIndex == args.length) {
            values = Collections.singletonList(source);
        } else {
            int trailing = args.length - parsed.nextIndex;
            if (trailing < 1 || trailing > 3) {
                throw new WrongUsageException("commands.farmers_future_delight.data.usage", new Object[0]);
            }
            values = CommandData.parsePath(args[parsed.nextIndex]).get(source);
            if (values.isEmpty()) {
                throw new CommandException("commands.farmers_future_delight.data.path_missing", new Object[]{args[parsed.nextIndex]});
            }
            if (trailing >= 2) {
                substringStart = CommandData.parseSubstringIndex(args[parsed.nextIndex + 1]);
                substringEnd = trailing == 3 ? Integer.valueOf(CommandData.parseSubstringIndex(args[parsed.nextIndex + 2])) : null;
            }
        }
        ArrayList<NBTBase> result = new ArrayList<NBTBase>(values.size());
        for (NBTBase nBTBase : values) {
            String text = CommandData.getStringValue(nBTBase);
            if (substringStart != null) {
                int absoluteEnd;
                int absoluteStart;
                int length = text.length();
                int n = absoluteStart = substringStart >= 0 ? substringStart : length + substringStart;
                int n2 = substringEnd == null ? length : (absoluteEnd = substringEnd >= 0 ? substringEnd : length + substringEnd);
                if (absoluteStart < 0 || absoluteEnd > length || absoluteStart > absoluteEnd) {
                    throw new CommandException("commands.farmers_future_delight.data.invalid_substring", new Object[]{absoluteStart, absoluteEnd});
                }
                text = text.substring(absoluteStart, absoluteEnd);
            }
            result.add((NBTBase)new NBTTagString(text));
        }
        return result;
    }

    private static String getStringValue(NBTBase value) throws CommandException {
        if (value instanceof NBTTagString) {
            return ((NBTTagString)value).func_150285_a_();
        }
        if (CommandData.isNumeric(value)) {
            return value.toString();
        }
        throw new CommandException("commands.farmers_future_delight.data.expected_value", new Object[]{value.toString()});
    }

    private static int parseSubstringIndex(String value) throws CommandException {
        try {
            return Integer.parseInt(value);
        }
        catch (NumberFormatException exception) {
            throw new CommandException("commands.farmers_future_delight.data.invalid_substring_index", new Object[]{value});
        }
    }

    private static ParsedTarget parseTarget(MinecraftServer server, ICommandSender sender, String[] args, int startIndex) throws CommandException {
        if (startIndex >= args.length) {
            throw new WrongUsageException("commands.farmers_future_delight.data.usage", new Object[0]);
        }
        String type = args[startIndex];
        if ("storage".equals(type)) {
            if (startIndex + 1 >= args.length) {
                throw new WrongUsageException("commands.farmers_future_delight.data.usage", new Object[0]);
            }
            ResourceLocation id = CommandData.parseId(args[startIndex + 1]);
            return new ParsedTarget(new StorageTarget(server, id), startIndex + 2);
        }
        if ("block".equals(type)) {
            if (startIndex + 3 >= args.length) {
                throw new WrongUsageException("commands.farmers_future_delight.data.usage", new Object[0]);
            }
            BlockPos position = FFDCommandCoordinates.parseBlockPosition(sender, args, startIndex + 1);
            return new ParsedTarget(new BlockTarget(sender.func_130014_f_(), position), startIndex + 4);
        }
        if ("entity".equals(type)) {
            if (startIndex + 1 >= args.length) {
                throw new WrongUsageException("commands.farmers_future_delight.data.usage", new Object[0]);
            }
            Entity entity = FFDCommandEntities.getEntity(server, sender, args[startIndex + 1]);
            return new ParsedTarget(new EntityTarget(entity), startIndex + 2);
        }
        throw new WrongUsageException("commands.farmers_future_delight.data.usage", new Object[0]);
    }

    static int getExecuteStoreTargetLength(String[] args, int startIndex) throws CommandException {
        if (startIndex >= args.length) {
            throw new WrongUsageException("commands.farmers_future_delight.data.usage", new Object[0]);
        }
        String type = args[startIndex];
        if (("storage".equals(type) || "entity".equals(type)) && startIndex + 1 < args.length) {
            return 2;
        }
        if ("block".equals(type) && startIndex + 3 < args.length) {
            return 4;
        }
        throw new WrongUsageException("commands.farmers_future_delight.data.usage", new Object[0]);
    }

    static ExecuteStoreTarget createExecuteStoreTarget(MinecraftServer server, ICommandSender sender, String[] args, int targetStart, int pathIndex, int typeIndex, int scaleIndex) throws CommandException {
        double scale;
        ParsedTarget parsed = CommandData.parseTarget(server, sender, args, targetStart);
        if (parsed.nextIndex != pathIndex || typeIndex >= args.length || scaleIndex >= args.length) {
            throw new WrongUsageException("commands.farmers_future_delight.data.usage", new Object[0]);
        }
        FFDNbtPath path = CommandData.parsePath(args[pathIndex]);
        String type = args[typeIndex];
        if (!("byte".equals(type) || "short".equals(type) || "int".equals(type) || "long".equals(type) || "float".equals(type) || "double".equals(type))) {
            throw new WrongUsageException("commands.farmers_future_delight.data.usage", new Object[0]);
        }
        try {
            scale = Double.parseDouble(args[scaleIndex]);
            if (!Double.isFinite(scale)) {
                throw new NumberFormatException();
            }
        }
        catch (NumberFormatException exception) {
            throw new CommandException("commands.farmers_future_delight.execute.invalid_scale", new Object[]{args[scaleIndex]});
        }
        return new ExecuteStoreTarget(parsed.target, path, type, scale);
    }

    private static TileEntity getBlockEntity(World world, BlockPos position) throws CommandException {
        if (!world.func_175667_e(position)) {
            throw new CommandException("commands.farmers_future_delight.data.block_unloaded", new Object[]{position.func_177958_n(), position.func_177956_o(), position.func_177952_p()});
        }
        TileEntity tile = world.func_175625_s(position);
        if (tile == null) {
            throw new CommandException("commands.farmers_future_delight.data.no_block_entity", new Object[]{position.func_177958_n(), position.func_177956_o(), position.func_177952_p()});
        }
        return tile;
    }

    private static void preserveTag(NBTTagCompound target, NBTTagCompound original, String key) {
        if (original.func_74764_b(key)) {
            target.func_74782_a(key, original.func_74781_a(key).func_74737_b());
        } else {
            target.func_82580_o(key);
        }
    }

    private static NBTTagCompound parseCompound(String[] args, int start) throws CommandException {
        String text = String.join((CharSequence)" ", Arrays.copyOfRange(args, start, args.length));
        try {
            return JsonToNBT.func_180713_a((String)text);
        }
        catch (Exception exception) {
            throw new CommandException("commands.farmers_future_delight.data.invalid_nbt", new Object[]{text});
        }
    }

    private static NBTBase parseValue(String[] args, int start) throws CommandException {
        String text = String.join((CharSequence)" ", Arrays.copyOfRange(args, start, args.length));
        try {
            return JsonToNBT.func_180713_a((String)text);
        }
        catch (Exception exception) {
            try {
                NBTTagCompound wrapper = JsonToNBT.func_180713_a((String)("{value:" + text + "}"));
                NBTBase value = wrapper.func_74781_a("value");
                if (value != null) {
                    return value;
                }
            }
            catch (Exception nested) {
                throw new CommandException("commands.farmers_future_delight.data.invalid_nbt", new Object[]{text});
            }
            throw new CommandException("commands.farmers_future_delight.data.invalid_value", new Object[0]);
        }
    }

    private static ResourceLocation parseId(String value) throws CommandException {
        try {
            return new ResourceLocation(value);
        }
        catch (RuntimeException exception) {
            throw new CommandException("commands.farmers_future_delight.data.invalid_id", new Object[]{value});
        }
    }

    private static FFDNbtPath parsePath(String value) throws CommandException {
        try {
            return FFDNbtPath.parse(value);
        }
        catch (IllegalArgumentException exception) {
            throw new CommandException("commands.farmers_future_delight.data.invalid_path", new Object[]{value});
        }
    }

    private static boolean isNumeric(NBTBase value) {
        return value.func_74732_a() >= 1 && value.func_74732_a() <= 6;
    }

    private static int getDataResult(NBTBase value, String path) throws CommandException {
        if (CommandData.isNumeric(value)) {
            return (int)Math.floor(((NBTPrimitive)value).func_150286_g());
        }
        if (value instanceof NBTTagList) {
            return ((NBTTagList)value).func_74745_c();
        }
        if (value instanceof NBTTagCompound) {
            return ((NBTTagCompound)value).func_150296_c().size();
        }
        if (value instanceof NBTTagString) {
            return ((NBTTagString)value).func_150285_a_().length();
        }
        if (value instanceof NBTTagByteArray) {
            return ((NBTTagByteArray)value).func_150292_c().length;
        }
        if (value instanceof NBTTagIntArray) {
            return ((NBTTagIntArray)value).func_150302_c().length;
        }
        throw new CommandException("commands.farmers_future_delight.data.path_missing", new Object[]{path});
    }

    private static final class EntityTarget
    implements DataTarget {
        private final Entity entity;

        private EntityTarget(Entity entity) {
            this.entity = entity;
        }

        @Override
        public NBTTagCompound read() {
            return this.entity.func_189511_e(new NBTTagCompound());
        }

        @Override
        public void write(NBTTagCompound data) throws CommandException {
            if (this.entity instanceof EntityPlayer) {
                throw new CommandException("commands.farmers_future_delight.data.player_unsupported", new Object[0]);
            }
            NBTTagCompound original = this.entity.func_189511_e(new NBTTagCompound());
            NBTTagCompound updated = data.func_74737_b();
            CommandData.preserveTag(updated, original, "id");
            CommandData.preserveTag(updated, original, "UUID");
            CommandData.preserveTag(updated, original, "UUIDMost");
            CommandData.preserveTag(updated, original, "UUIDLeast");
            if (updated.equals((Object)original)) {
                throw new CommandException("commands.farmers_future_delight.data.unchanged", new Object[0]);
            }
            this.entity.func_70020_e(updated);
        }

        @Override
        public String displayName() {
            return this.entity.func_70005_c_();
        }
    }

    private static final class BlockTarget
    implements DataTarget {
        private final World world;
        private final BlockPos position;

        private BlockTarget(World world, BlockPos position) {
            this.world = world;
            this.position = position;
        }

        @Override
        public NBTTagCompound read() throws CommandException {
            return CommandData.getBlockEntity(this.world, this.position).func_189515_b(new NBTTagCompound());
        }

        @Override
        public void write(NBTTagCompound data) throws CommandException {
            TileEntity tile = CommandData.getBlockEntity(this.world, this.position);
            NBTTagCompound original = tile.func_189515_b(new NBTTagCompound());
            NBTTagCompound updated = data.func_74737_b();
            CommandData.preserveTag(updated, original, "id");
            CommandData.preserveTag(updated, original, "x");
            CommandData.preserveTag(updated, original, "y");
            CommandData.preserveTag(updated, original, "z");
            if (updated.equals((Object)original)) {
                throw new CommandException("commands.farmers_future_delight.data.unchanged", new Object[0]);
            }
            tile.func_145839_a(updated);
            tile.func_70296_d();
            IBlockState state = this.world.func_180495_p(this.position);
            this.world.func_184138_a(this.position, state, state, 3);
        }

        @Override
        public String displayName() {
            return this.position.toString();
        }
    }

    private static final class StorageTarget
    implements DataTarget {
        private final MinecraftServer server;
        private final ResourceLocation id;

        private StorageTarget(MinecraftServer server, ResourceLocation id) {
            this.server = server;
            this.id = id;
        }

        @Override
        public NBTTagCompound read() {
            return CommandStorageApi.get(this.server, this.id);
        }

        @Override
        public void write(NBTTagCompound data) {
            CommandStorageApi.set(this.server, this.id, data);
        }

        @Override
        public String displayName() {
            return this.id.toString();
        }
    }

    private static final class ParsedTarget {
        private final DataTarget target;
        private final int nextIndex;

        private ParsedTarget(DataTarget target, int nextIndex) {
            this.target = target;
            this.nextIndex = nextIndex;
        }
    }

    static final class ExecuteStoreTarget {
        private final DataTarget target;
        private final FFDNbtPath path;
        private final String type;
        private final double scale;

        private ExecuteStoreTarget(DataTarget target, FFDNbtPath path, String type, double scale) {
            this.target = target;
            this.path = path;
            this.type = type;
            this.scale = scale;
        }

        void apply(int commandResult, boolean storeResult) throws CommandException {
            NBTTagDouble numeric;
            int value = storeResult ? commandResult : (commandResult == 0 ? 0 : 1);
            double scaled = (double)value * this.scale;
            switch (this.type) {
                case "byte": {
                    numeric = new NBTTagByte((byte)scaled);
                    break;
                }
                case "short": {
                    numeric = new NBTTagShort((short)scaled);
                    break;
                }
                case "int": {
                    numeric = new NBTTagInt((int)scaled);
                    break;
                }
                case "long": {
                    numeric = new NBTTagLong((long)scaled);
                    break;
                }
                case "float": {
                    numeric = new NBTTagFloat((float)scaled);
                    break;
                }
                default: {
                    numeric = new NBTTagDouble(scaled);
                }
            }
            NBTTagCompound data = this.target.read();
            if (this.path.set(data, (NBTBase)numeric) > 0) {
                this.target.write(data);
            }
        }
    }

    private static interface DataTarget {
        public NBTTagCompound read() throws CommandException;

        public void write(NBTTagCompound var1) throws CommandException;

        public String displayName();
    }
}

