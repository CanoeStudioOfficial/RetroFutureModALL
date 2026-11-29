/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.CommandException
 *  net.minecraft.command.EntityNotFoundException
 *  net.minecraft.command.EntitySelector
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.command.PlayerNotFoundException
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityList
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.JsonToNBT
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.Vec3d
 */
package xy177.farmersfuturedelight.common.command;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.EntityNotFoundException;
import net.minecraft.command.EntitySelector;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.PlayerNotFoundException;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Vec3d;
import xy177.farmersfuturedelight.common.command.ContextSender;

public final class FFDCommandEntities {
    private static final Pattern INTEGER = Pattern.compile("[0-9]+");
    private static final Pattern DECIMAL = Pattern.compile("(?:[0-9]+(?:\\.[0-9]*)?|\\.[0-9]+)");
    private static final Pattern COORDINATE = Pattern.compile("[+-]?(?:[0-9]+(?:\\.[0-9]*)?|\\.[0-9]+)");

    private FFDCommandEntities() {
    }

    public static List<Entity> getEntities(MinecraftServer server, ICommandSender sender, String selector) throws CommandException {
        List<Entity> entities;
        Selection selection = FFDCommandEntities.parse(sender, selector);
        List<Entity> list = entities = selection == null ? CommandBase.func_184890_c((MinecraftServer)server, (ICommandSender)sender, (String)selector) : FFDCommandEntities.select(sender, selector, selection, Entity.class);
        if (entities.isEmpty()) {
            throw new EntityNotFoundException(selector);
        }
        return entities;
    }

    public static Entity getEntity(MinecraftServer server, ICommandSender sender, String selector) throws CommandException {
        List<Entity> entities = FFDCommandEntities.getEntities(server, sender, selector);
        if (entities.size() != 1) {
            throw new EntityNotFoundException(selector);
        }
        return entities.get(0);
    }

    public static List<EntityPlayerMP> getPlayers(MinecraftServer server, ICommandSender sender, String selector) throws CommandException {
        Selection selection = FFDCommandEntities.parse(sender, selector);
        if (selection == null) {
            return CommandBase.func_193513_a((MinecraftServer)server, (ICommandSender)sender, (String)selector);
        }
        List<EntityPlayerMP> players = FFDCommandEntities.select(sender, selector, selection, EntityPlayerMP.class);
        if (players.isEmpty()) {
            throw new PlayerNotFoundException("commands.generic.player.notFound", new Object[]{selector});
        }
        return players;
    }

    public static EntityPlayerMP getPlayer(MinecraftServer server, ICommandSender sender, String selector) throws CommandException {
        List<EntityPlayerMP> players = FFDCommandEntities.getPlayers(server, sender, selector);
        if (players.size() != 1) {
            throw new PlayerNotFoundException("commands.generic.player.notFound", new Object[]{selector});
        }
        return players.get(0);
    }

    public static String scoreHolder(Entity entity) {
        return entity instanceof EntityPlayer ? entity.func_70005_c_() : entity.func_189512_bd();
    }

    private static Selection parse(ICommandSender sender, String selector) throws CommandException {
        int limit;
        if (selector.length() < 2 || selector.charAt(0) != '@' || "pares".indexOf(selector.charAt(1)) < 0) {
            return null;
        }
        if (selector.length() == 2) {
            return null;
        }
        if (selector.charAt(2) != '[' || selector.charAt(selector.length() - 1) != ']') {
            throw FFDCommandEntities.invalid(selector);
        }
        String kind = selector.substring(1, 2);
        List<String> selectorArguments = FFDCommandEntities.splitSelectorArguments(selector.substring(3, selector.length() - 1), selector);
        boolean usesModernArguments = false;
        for (String argument : selectorArguments) {
            String name;
            int separator = argument.indexOf(61);
            if (separator <= 0 || !"limit".equals(name = argument.substring(0, separator).trim()) && !"sort".equals(name) && !"distance".equals(name) && !"type".equals(name) && !"nbt".equals(name)) continue;
            usesModernArguments = true;
            break;
        }
        if (!usesModernArguments) {
            return null;
        }
        int n = limit = "p".equals(kind) || "r".equals(kind) || "s".equals(kind) ? 1 : Integer.MAX_VALUE;
        String sort = "p".equals(kind) ? "nearest" : ("r".equals(kind) ? "random" : "arbitrary");
        Vec3d position = sender.func_174791_d();
        double originX = position.field_72450_a;
        double originY = position.field_72448_b;
        double originZ = position.field_72449_c;
        boolean worldLimited = false;
        DistanceRange distance = null;
        String entityType = null;
        ArrayList<NbtFilter> nbtFilters = new ArrayList<NbtFilter>();
        ArrayList<String> nativeArguments = new ArrayList<String>();
        HashSet<String> singleValueArguments = new HashSet<String>();
        for (String argument : selectorArguments) {
            int separator = argument.indexOf(61);
            if (separator <= 0) {
                throw FFDCommandEntities.invalid(selector);
            }
            String name = argument.substring(0, separator).trim();
            String value = argument.substring(separator + 1).trim();
            if ("limit".equals(name) || "sort".equals(name) || "distance".equals(name)) {
                if (!singleValueArguments.add(name)) {
                    throw FFDCommandEntities.invalid(selector);
                }
                if ("limit".equals(name)) {
                    limit = FFDCommandEntities.parseLimit(value, selector);
                    continue;
                }
                if ("sort".equals(name)) {
                    if (!("nearest".equals(value) || "furthest".equals(value) || "random".equals(value) || "arbitrary".equals(value))) {
                        throw FFDCommandEntities.invalid(selector);
                    }
                    sort = value;
                    continue;
                }
                distance = FFDCommandEntities.parseDistance(value, selector);
                worldLimited = true;
                continue;
            }
            if ("c".equals(name) || "r".equals(name) || "rm".equals(name)) {
                throw FFDCommandEntities.invalid(selector);
            }
            if ("x".equals(name) || "y".equals(name) || "z".equals(name)) {
                if (!singleValueArguments.add(name)) {
                    throw FFDCommandEntities.invalid(selector);
                }
                double coordinate = FFDCommandEntities.parseNumber(value, selector, false);
                if ("x".equals(name)) {
                    originX = coordinate;
                } else if ("y".equals(name)) {
                    originY = coordinate;
                } else {
                    originZ = coordinate;
                }
                worldLimited = true;
                continue;
            }
            if ("dx".equals(name) || "dy".equals(name) || "dz".equals(name)) {
                worldLimited = true;
            }
            if ("type".equals(name)) {
                if (!singleValueArguments.add(name) || value.isEmpty()) {
                    throw FFDCommandEntities.invalid(selector);
                }
                entityType = value;
                continue;
            }
            if ("nbt".equals(name)) {
                NBTTagCompound expected;
                boolean inverted = value.startsWith("!");
                String nbt = inverted ? value.substring(1) : value;
                try {
                    expected = JsonToNBT.func_180713_a((String)nbt);
                }
                catch (Exception exception) {
                    throw FFDCommandEntities.invalid(selector);
                }
                if (!(expected instanceof NBTTagCompound)) {
                    throw FFDCommandEntities.invalid(selector);
                }
                nbtFilters.add(new NbtFilter(expected, inverted));
                continue;
            }
            nativeArguments.add(name + "=" + value);
        }
        nativeArguments.add("c=0");
        String nativeKind = "p".equals(kind) || "r".equals(kind) ? "a" : kind;
        return new Selection("@" + nativeKind + "[" + String.join((CharSequence)",", nativeArguments) + "]", new Vec3d(originX, originY, originZ), limit, sort, distance, worldLimited, entityType, nbtFilters);
    }

    private static List<String> splitSelectorArguments(String input, String selector) throws CommandException {
        ArrayList<String> arguments = new ArrayList<String>();
        int start = 0;
        int squareDepth = 0;
        int curlyDepth = 0;
        char quote = '\u0000';
        boolean escaped = false;
        for (int index = 0; index < input.length(); ++index) {
            char character = input.charAt(index);
            if (quote != '\u0000') {
                if (escaped) {
                    escaped = false;
                    continue;
                }
                if (character == '\\') {
                    escaped = true;
                    continue;
                }
                if (character != quote) continue;
                quote = '\u0000';
                continue;
            }
            if (character == '\'' || character == '\"') {
                quote = character;
                continue;
            }
            if (character == '[') {
                ++squareDepth;
                continue;
            }
            if (character == ']') {
                if (--squareDepth >= 0) continue;
                throw FFDCommandEntities.invalid(selector);
            }
            if (character == '{') {
                ++curlyDepth;
                continue;
            }
            if (character == '}') {
                if (--curlyDepth >= 0) continue;
                throw FFDCommandEntities.invalid(selector);
            }
            if (character != ',' || squareDepth != 0 || curlyDepth != 0) continue;
            FFDCommandEntities.addSelectorArgument(arguments, input.substring(start, index), selector);
            start = index + 1;
        }
        if (quote != '\u0000' || squareDepth != 0 || curlyDepth != 0) {
            throw FFDCommandEntities.invalid(selector);
        }
        if (!input.isEmpty()) {
            FFDCommandEntities.addSelectorArgument(arguments, input.substring(start), selector);
        }
        return arguments;
    }

    private static void addSelectorArgument(List<String> arguments, String argument, String selector) throws CommandException {
        String trimmed = argument.trim();
        if (trimmed.isEmpty()) {
            throw FFDCommandEntities.invalid(selector);
        }
        arguments.add(trimmed);
    }

    private static int parseLimit(String value, String selector) throws CommandException {
        if (!INTEGER.matcher(value).matches()) {
            throw FFDCommandEntities.invalid(selector);
        }
        try {
            int limit = Integer.parseInt(value);
            if (limit <= 0) {
                throw FFDCommandEntities.invalid(selector);
            }
            return limit;
        }
        catch (NumberFormatException exception) {
            throw FFDCommandEntities.invalid(selector);
        }
    }

    private static double parseNumber(String value, String selector, boolean nonNegative) throws CommandException {
        if (!(nonNegative ? DECIMAL : COORDINATE).matcher(value).matches()) {
            throw FFDCommandEntities.invalid(selector);
        }
        try {
            double number = Double.parseDouble(value);
            if (!Double.isFinite(number) || nonNegative && number < 0.0) {
                throw FFDCommandEntities.invalid(selector);
            }
            return number;
        }
        catch (NumberFormatException exception) {
            throw FFDCommandEntities.invalid(selector);
        }
    }

    private static DistanceRange parseDistance(String value, String selector) throws CommandException {
        double maximum;
        int separator = value.indexOf("..");
        if (separator < 0) {
            double exact = FFDCommandEntities.parseNumber(value, selector, true);
            return new DistanceRange(exact, exact);
        }
        if (value.indexOf("..", separator + 2) >= 0) {
            throw FFDCommandEntities.invalid(selector);
        }
        String minimumText = value.substring(0, separator);
        String maximumText = value.substring(separator + 2);
        if (minimumText.isEmpty() && maximumText.isEmpty()) {
            throw FFDCommandEntities.invalid(selector);
        }
        double minimum = minimumText.isEmpty() ? 0.0 : FFDCommandEntities.parseNumber(minimumText, selector, true);
        double d = maximum = maximumText.isEmpty() ? Double.POSITIVE_INFINITY : FFDCommandEntities.parseNumber(maximumText, selector, true);
        if (minimum > maximum) {
            throw FFDCommandEntities.invalid(selector);
        }
        return new DistanceRange(minimum, maximum);
    }

    private static <TargetEntity extends Entity> List<TargetEntity> select(ICommandSender sender, String selector, Selection selection, Class<TargetEntity> entityClass) throws CommandException {
        ContextSender candidateSender = new ContextSender(sender, sender.func_174793_f(), sender.func_130014_f_(), selection.origin);
        ArrayList<Entity> candidates = new ArrayList<Entity>(EntitySelector.func_179656_b((ICommandSender)candidateSender, (String)selection.nativeSelector, entityClass));
        if (selection.entityType != null) {
            ResourceLocation entityType;
            boolean inverted = selection.entityType.startsWith("!");
            try {
                String type;
                String string = type = inverted ? selection.entityType.substring(1) : selection.entityType;
                if (type.startsWith("#") || type.isEmpty()) {
                    throw new IllegalArgumentException(type);
                }
                entityType = new ResourceLocation(type);
            }
            catch (IllegalArgumentException exception) {
                throw FFDCommandEntities.invalid(selector);
            }
            candidates.removeIf(entity -> EntityList.func_180123_a((Entity)entity, (ResourceLocation)entityType) == inverted);
        }
        if (!selection.nbtFilters.isEmpty()) {
            candidates.removeIf(entity -> {
                NBTTagCompound entityData = entity.func_189511_e(new NBTTagCompound());
                entityData.func_82580_o("id");
                UUID uuid = entity.func_110124_au();
                long most = uuid.getMostSignificantBits();
                long least = uuid.getLeastSignificantBits();
                entityData.func_74783_a("UUID", new int[]{(int)(most >> 32), (int)most, (int)(least >> 32), (int)least});
                entityData.func_82580_o("UUIDMost");
                entityData.func_82580_o("UUIDLeast");
                FFDCommandEntities.addSelectedItemData(entity, entityData);
                for (NbtFilter filter : selection.nbtFilters) {
                    boolean matches = FFDCommandEntities.matchesCompound(filter.expected, entityData);
                    if (matches != filter.inverted) continue;
                    return true;
                }
                return false;
            });
        }
        candidates.removeIf(entity -> selection.worldLimited && entity.func_130014_f_() != sender.func_130014_f_() || selection.distance != null && !selection.distance.contains(FFDCommandEntities.distance(entity, selection.origin)));
        if ("nearest".equals(selection.sort) || "furthest".equals(selection.sort)) {
            Comparator<Entity> comparator = Comparator.comparingDouble(entity -> FFDCommandEntities.distance(entity, selection.origin));
            candidates.sort("furthest".equals(selection.sort) ? comparator.reversed() : comparator);
        } else if ("random".equals(selection.sort)) {
            Collections.shuffle(candidates, sender.func_130014_f_().field_73012_v);
        }
        return candidates.size() > selection.limit ? new ArrayList<Entity>(candidates.subList(0, selection.limit)) : candidates;
    }

    private static double distance(Entity entity, Vec3d origin) {
        return Math.hypot(Math.hypot(entity.field_70165_t - origin.field_72450_a, entity.field_70163_u - origin.field_72448_b), entity.field_70161_v - origin.field_72449_c);
    }

    private static boolean matchesCompound(NBTTagCompound expected, NBTTagCompound actual) {
        for (String key : expected.func_150296_c()) {
            if (actual.func_74764_b(key) && FFDCommandEntities.matchesTag(expected.func_74781_a(key), actual.func_74781_a(key))) continue;
            return false;
        }
        return true;
    }

    private static void addSelectedItemData(Entity entity, NBTTagCompound entityData) {
        if (!(entity instanceof EntityPlayer)) {
            return;
        }
        ItemStack stack = ((EntityPlayer)entity).func_184614_ca();
        if (stack.func_190926_b() || stack.func_77973_b().getRegistryName() == null) {
            return;
        }
        NBTTagCompound selectedItem = new NBTTagCompound();
        selectedItem.func_74778_a("id", stack.func_77973_b().getRegistryName().toString());
        selectedItem.func_74768_a("count", stack.func_190916_E());
        entityData.func_74782_a("SelectedItem", (NBTBase)selectedItem);
    }

    private static boolean matchesTag(NBTBase expected, NBTBase actual) {
        if (expected instanceof NBTTagCompound) {
            return actual instanceof NBTTagCompound && FFDCommandEntities.matchesCompound((NBTTagCompound)expected, (NBTTagCompound)actual);
        }
        if (expected instanceof NBTTagList) {
            if (!(actual instanceof NBTTagList)) {
                return false;
            }
            NBTTagList expectedList = (NBTTagList)expected;
            NBTTagList actualList = (NBTTagList)actual;
            if (expectedList.func_74745_c() == 0) {
                return actualList.func_74745_c() == 0;
            }
            if (actualList.func_74745_c() < expectedList.func_74745_c()) {
                return false;
            }
            for (int expectedIndex = 0; expectedIndex < expectedList.func_74745_c(); ++expectedIndex) {
                boolean found = false;
                for (int actualIndex = 0; actualIndex < actualList.func_74745_c(); ++actualIndex) {
                    if (!FFDCommandEntities.matchesTag(expectedList.func_179238_g(expectedIndex), actualList.func_179238_g(actualIndex))) continue;
                    found = true;
                    break;
                }
                if (found) continue;
                return false;
            }
            return true;
        }
        return expected.equals((Object)actual);
    }

    private static CommandException invalid(String selector) {
        return new CommandException("commands.farmers_future_delight.selector.invalid", new Object[]{selector});
    }

    private static final class DistanceRange {
        private final double minimum;
        private final double maximum;

        private DistanceRange(double minimum, double maximum) {
            this.minimum = minimum;
            this.maximum = maximum;
        }

        private boolean contains(double distance) {
            return distance >= this.minimum && distance <= this.maximum;
        }
    }

    private static final class NbtFilter {
        private final NBTTagCompound expected;
        private final boolean inverted;

        private NbtFilter(NBTTagCompound expected, boolean inverted) {
            this.expected = expected;
            this.inverted = inverted;
        }
    }

    private static final class Selection {
        private final String nativeSelector;
        private final Vec3d origin;
        private final int limit;
        private final String sort;
        private final DistanceRange distance;
        private final boolean worldLimited;
        private final String entityType;
        private final List<NbtFilter> nbtFilters;

        private Selection(String nativeSelector, Vec3d origin, int limit, String sort, DistanceRange distance, boolean worldLimited, String entityType, List<NbtFilter> nbtFilters) {
            this.nativeSelector = nativeSelector;
            this.origin = origin;
            this.limit = limit;
            this.sort = sort;
            this.distance = distance;
            this.worldLimited = worldLimited;
            this.entityType = entityType;
            this.nbtFilters = nbtFilters;
        }
    }
}

