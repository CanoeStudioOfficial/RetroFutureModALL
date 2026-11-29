/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.command.CommandException
 *  net.minecraft.nbt.JsonToNBT
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 */
package xy177.farmersfuturedelight.common.command;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.command.CommandException;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;

final class FFDNbtPath {
    private final List<Token> tokens;

    private FFDNbtPath(List<Token> tokens) {
        this.tokens = tokens;
    }

    static FFDNbtPath parse(String path) {
        if (path.isEmpty()) {
            throw new IllegalArgumentException(path);
        }
        ArrayList<Token> tokens = new ArrayList<Token>();
        int cursor = 0;
        boolean first = true;
        while (cursor < path.length()) {
            Object parsed;
            char current = path.charAt(cursor);
            if (current == '{') {
                if (!first) {
                    throw new IllegalArgumentException(path);
                }
                parsed = FFDNbtPath.parseFilter(path, cursor);
                tokens.add(Token.rootFilter(((ParsedFilter)parsed).filter));
                cursor = ((ParsedFilter)parsed).end;
            } else if (current == '[') {
                parsed = FFDNbtPath.parseBracket(path, cursor);
                tokens.add(((ParsedToken)parsed).token);
                cursor = ((ParsedToken)parsed).end;
            } else {
                String key;
                if (current == '\"' || current == '\'') {
                    ParsedString parsed2 = FFDNbtPath.parseQuoted(path, cursor);
                    key = parsed2.value;
                    cursor = parsed2.end;
                } else {
                    int keyStart = cursor;
                    while (cursor < path.length() && FFDNbtPath.isAllowedInUnquotedName(path.charAt(cursor))) {
                        ++cursor;
                    }
                    if (cursor == keyStart) {
                        throw new IllegalArgumentException(path);
                    }
                    key = path.substring(keyStart, cursor);
                }
                NBTTagCompound keyFilter = null;
                if (cursor < path.length() && path.charAt(cursor) == '{') {
                    ParsedFilter parsed3 = FFDNbtPath.parseFilter(path, cursor);
                    keyFilter = parsed3.filter;
                    cursor = parsed3.end;
                }
                tokens.add(Token.key(key, keyFilter));
            }
            first = false;
            if (cursor >= path.length() || path.charAt(cursor) == '[' || path.charAt(cursor) == '.' && ++cursor != path.length()) continue;
            throw new IllegalArgumentException(path);
        }
        return new FFDNbtPath(tokens);
    }

    private static ParsedString parseQuoted(String path, int start) {
        char quote = path.charAt(start);
        StringBuilder value = new StringBuilder();
        int cursor = start + 1;
        while (cursor < path.length()) {
            char character;
            if ((character = path.charAt(cursor++)) == '\\') {
                if (cursor == path.length()) {
                    throw new IllegalArgumentException(path);
                }
                value.append(path.charAt(cursor++));
                continue;
            }
            if (character == quote) {
                return new ParsedString(value.toString(), cursor);
            }
            value.append(character);
        }
        throw new IllegalArgumentException(path);
    }

    private static ParsedToken parseBracket(String path, int start) {
        int depth = 0;
        char quote = '\u0000';
        boolean escaped = false;
        for (int cursor = start + 1; cursor < path.length(); ++cursor) {
            char character = path.charAt(cursor);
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
            if (character == '\"' || character == '\'') {
                quote = character;
                continue;
            }
            if (character == '{') {
                ++depth;
                continue;
            }
            if (character == '}') {
                if (--depth >= 0) continue;
                throw new IllegalArgumentException(path);
            }
            if (character != ']' || depth != 0) continue;
            String index = path.substring(start + 1, cursor);
            if (index.isEmpty()) {
                return new ParsedToken(Token.wildcard(), cursor + 1);
            }
            if (index.charAt(0) == '{' && index.charAt(index.length() - 1) == '}') {
                return new ParsedToken(Token.filter(FFDNbtPath.parseCompound(index)), cursor + 1);
            }
            try {
                return new ParsedToken(Token.index(Integer.parseInt(index)), cursor + 1);
            }
            catch (NumberFormatException exception) {
                throw new IllegalArgumentException(path);
            }
        }
        throw new IllegalArgumentException(path);
    }

    private static boolean isAllowedInUnquotedName(char character) {
        return character != ' ' && character != '\"' && character != '\'' && character != '[' && character != ']' && character != '.' && character != '{' && character != '}';
    }

    List<NBTBase> get(NBTTagCompound root) {
        Token token;
        List<NBTTagCompound> current = Collections.singletonList(root);
        Iterator<Token> iterator = this.tokens.iterator();
        while (iterator.hasNext() && !(current = FFDNbtPath.select(current, token = iterator.next())).isEmpty()) {
        }
        return current;
    }

    int set(NBTTagCompound root, NBTBase value) {
        List<NBTBase> parents = this.getOrCreateParents(root);
        Token last = this.tokens.get(this.tokens.size() - 1);
        int changed = 0;
        for (NBTBase parent : parents) {
            NBTTagList list;
            if (last.kind == 0 && parent instanceof NBTTagCompound) {
                NBTTagCompound compound = (NBTTagCompound)parent;
                NBTBase existing = compound.func_74781_a(last.key);
                if (last.filter != null && (existing == null || !FFDNbtPath.matchesCompound(last.filter, existing)) || value.equals((Object)existing)) continue;
                compound.func_74782_a(last.key, value.func_74737_b());
                ++changed;
                continue;
            }
            if (last.kind == 1 && parent instanceof NBTTagList) {
                list = (NBTTagList)parent;
                int index = FFDNbtPath.resolveIndex(last.index, list.func_74745_c());
                if (index < 0 || index >= list.func_74745_c() || list.func_150303_d() != 0 && list.func_150303_d() != value.func_74732_a() || value.equals((Object)list.func_179238_g(index))) continue;
                list.func_150304_a(index, value.func_74737_b());
                ++changed;
                continue;
            }
            if (last.kind == 2 && parent instanceof NBTTagList) {
                list = (NBTTagList)parent;
                if (list.func_150303_d() != 0 && list.func_150303_d() != value.func_74732_a()) continue;
                if (list.func_74745_c() == 0) {
                    list.func_74742_a(value.func_74737_b());
                    ++changed;
                    continue;
                }
                for (int index = 0; index < list.func_74745_c(); ++index) {
                    if (value.equals((Object)list.func_179238_g(index))) continue;
                    list.func_150304_a(index, value.func_74737_b());
                    ++changed;
                }
                continue;
            }
            if (last.kind != 3 || !(parent instanceof NBTTagList)) continue;
            list = (NBTTagList)parent;
            if (list.func_74745_c() == 0) {
                list.func_74742_a(value.func_74737_b());
                ++changed;
                continue;
            }
            for (int index = 0; index < list.func_74745_c(); ++index) {
                NBTBase existing = list.func_179238_g(index);
                if (!FFDNbtPath.matchesCompound(last.filter, existing) || value.equals((Object)existing) || list.func_150303_d() != value.func_74732_a()) continue;
                list.func_150304_a(index, value.func_74737_b());
                ++changed;
            }
        }
        return changed;
    }

    int merge(NBTTagCompound root, NBTTagCompound value) {
        int changed = 0;
        for (NBTBase target : this.getOrCreate(root, (NBTBase)new NBTTagCompound())) {
            if (!(target instanceof NBTTagCompound)) continue;
            NBTTagCompound compound = (NBTTagCompound)target;
            NBTTagCompound before = compound.func_74737_b();
            compound.func_179237_a(value);
            if (compound.equals((Object)before)) continue;
            ++changed;
        }
        return changed;
    }

    int insert(NBTTagCompound root, int requestedIndex, List<NBTBase> values) throws CommandException {
        int changed = 0;
        for (NBTBase target : this.getOrCreate(root, (NBTBase)new NBTTagList())) {
            long resolved;
            if (!(target instanceof NBTTagList) || values.isEmpty()) continue;
            NBTTagList list = (NBTTagList)target;
            int size = list.func_74745_c();
            long l = resolved = requestedIndex < 0 ? (long)size + (long)requestedIndex + 1L : (long)requestedIndex;
            if (resolved < 0L || resolved > (long)size) {
                throw new CommandException("commands.farmers_future_delight.data.invalid_index", new Object[]{requestedIndex});
            }
            ArrayList<NBTBase> updated = new ArrayList<NBTBase>();
            for (int index = 0; index < size; ++index) {
                updated.add(list.func_179238_g(index).func_74737_b());
            }
            int insertion = (int)resolved;
            int listType = list.func_150303_d();
            boolean inserted = false;
            for (NBTBase value : values) {
                if (listType != 0 && listType != value.func_74732_a()) continue;
                if (insertion > updated.size()) {
                    throw new CommandException("commands.farmers_future_delight.data.invalid_index", new Object[]{insertion});
                }
                updated.add(insertion++, value.func_74737_b());
                listType = value.func_74732_a();
                inserted = true;
            }
            if (!inserted) continue;
            while (list.func_74745_c() > 0) {
                list.func_74744_a(0);
            }
            for (NBTBase value : updated) {
                list.func_74742_a(value);
            }
            ++changed;
        }
        return changed;
    }

    int remove(NBTTagCompound root) {
        List<NBTBase> parents = this.parents(root);
        Token last = this.tokens.get(this.tokens.size() - 1);
        int removed = 0;
        for (NBTBase parent : parents) {
            NBTTagList list;
            if (last.kind == 0 && parent instanceof NBTTagCompound) {
                NBTTagCompound compound = (NBTTagCompound)parent;
                NBTBase value = compound.func_74781_a(last.key);
                if (value == null || last.filter != null && !FFDNbtPath.matchesCompound(last.filter, value)) continue;
                compound.func_82580_o(last.key);
                ++removed;
                continue;
            }
            if (last.kind == 1 && parent instanceof NBTTagList) {
                list = (NBTTagList)parent;
                int index = FFDNbtPath.resolveIndex(last.index, list.func_74745_c());
                if (index < 0 || index >= list.func_74745_c()) continue;
                list.func_74744_a(index);
                ++removed;
                continue;
            }
            if (last.kind == 2 && parent instanceof NBTTagList) {
                list = (NBTTagList)parent;
                removed += list.func_74745_c();
                while (list.func_74745_c() > 0) {
                    list.func_74744_a(0);
                }
                continue;
            }
            if (last.kind != 3 || !(parent instanceof NBTTagList)) continue;
            list = (NBTTagList)parent;
            for (int index = list.func_74745_c() - 1; index >= 0; --index) {
                if (!FFDNbtPath.matchesCompound(last.filter, list.func_179238_g(index))) continue;
                list.func_74744_a(index);
                ++removed;
            }
        }
        return removed;
    }

    private List<NBTBase> parents(NBTTagCompound root) {
        if (this.tokens.size() == 1) {
            return Collections.singletonList(root);
        }
        List<NBTTagCompound> current = Collections.singletonList(root);
        for (int index = 0; index < this.tokens.size() - 1; ++index) {
            current = FFDNbtPath.select(current, this.tokens.get(index));
        }
        return current;
    }

    private List<NBTBase> getOrCreateParents(NBTTagCompound root) {
        List<NBTTagCompound> current = Collections.singletonList(root);
        for (int index = 0; index < this.tokens.size() - 1 && !(current = FFDNbtPath.getOrCreate(current, this.tokens.get(index), FFDNbtPath.preferredParent(this.tokens.get(index + 1)))).isEmpty(); ++index) {
        }
        return current;
    }

    private List<NBTBase> getOrCreate(NBTTagCompound root, NBTBase value) {
        List<NBTBase> parents = this.getOrCreateParents(root);
        return FFDNbtPath.getOrCreate(parents, this.tokens.get(this.tokens.size() - 1), value);
    }

    private static NBTBase preferredParent(Token token) {
        return token.kind == 0 ? new NBTTagCompound() : new NBTTagList();
    }

    private static List<NBTBase> getOrCreate(List<NBTBase> sources, Token token, NBTBase child) {
        ArrayList<NBTBase> selected = new ArrayList<NBTBase>();
        for (NBTBase source : sources) {
            NBTTagList list;
            if (token.kind == 4 && FFDNbtPath.matchesCompound(token.filter, source)) {
                selected.add(source);
                continue;
            }
            if (token.kind == 0 && source instanceof NBTTagCompound) {
                NBTTagCompound compound = (NBTTagCompound)source;
                NBTBase value = compound.func_74781_a(token.key);
                if (value == null) {
                    value = token.filter == null ? child.func_74737_b() : token.filter.func_74737_b();
                    compound.func_74782_a(token.key, value);
                    selected.add(value);
                    continue;
                }
                if (token.filter != null && !FFDNbtPath.matchesCompound(token.filter, value)) continue;
                selected.add(value);
                continue;
            }
            if (token.kind == 1 && source instanceof NBTTagList) {
                list = (NBTTagList)source;
                int index = FFDNbtPath.resolveIndex(token.index, list.func_74745_c());
                if (index < 0 || index >= list.func_74745_c()) continue;
                selected.add(list.func_179238_g(index));
                continue;
            }
            if (token.kind == 2 && source instanceof NBTTagList) {
                list = (NBTTagList)source;
                if (list.func_74745_c() == 0) {
                    list.func_74742_a(child.func_74737_b());
                    selected.add(list.func_179238_g(0));
                    continue;
                }
                for (int index = 0; index < list.func_74745_c(); ++index) {
                    selected.add(list.func_179238_g(index));
                }
                continue;
            }
            if (token.kind != 3 || !(source instanceof NBTTagList)) continue;
            list = (NBTTagList)source;
            boolean found = false;
            for (int index = 0; index < list.func_74745_c(); ++index) {
                NBTBase value = list.func_179238_g(index);
                if (!FFDNbtPath.matchesCompound(token.filter, value)) continue;
                selected.add(value);
                found = true;
            }
            if (found) continue;
            NBTTagCompound value = token.filter.func_74737_b();
            list.func_74742_a((NBTBase)value);
            selected.add((NBTBase)value);
        }
        return selected;
    }

    private static List<NBTBase> select(List<NBTBase> sources, Token token) {
        ArrayList<NBTBase> selected = new ArrayList<NBTBase>();
        for (NBTBase source : sources) {
            int index;
            NBTTagList list;
            if (token.kind == 4 && FFDNbtPath.matchesCompound(token.filter, source)) {
                selected.add(source);
                continue;
            }
            if (token.kind == 0 && source instanceof NBTTagCompound) {
                NBTBase value = ((NBTTagCompound)source).func_74781_a(token.key);
                if (value == null || token.filter != null && !FFDNbtPath.matchesCompound(token.filter, value)) continue;
                selected.add(value);
                continue;
            }
            if (token.kind == 1 && source instanceof NBTTagList) {
                list = (NBTTagList)source;
                index = FFDNbtPath.resolveIndex(token.index, list.func_74745_c());
                if (index < 0 || index >= list.func_74745_c()) continue;
                selected.add(list.func_179238_g(index));
                continue;
            }
            if (token.kind == 2 && source instanceof NBTTagList) {
                list = (NBTTagList)source;
                for (index = 0; index < list.func_74745_c(); ++index) {
                    selected.add(list.func_179238_g(index));
                }
                continue;
            }
            if (token.kind != 3 || !(source instanceof NBTTagList)) continue;
            list = (NBTTagList)source;
            for (index = 0; index < list.func_74745_c(); ++index) {
                NBTBase value = list.func_179238_g(index);
                if (!FFDNbtPath.matchesCompound(token.filter, value)) continue;
                selected.add(value);
            }
        }
        return selected;
    }

    private static int resolveIndex(int requestedIndex, int size) {
        return requestedIndex < 0 ? size + requestedIndex : requestedIndex;
    }

    private static ParsedFilter parseFilter(String path, int start) {
        int depth = 0;
        char quote = '\u0000';
        boolean escaped = false;
        for (int cursor = start; cursor < path.length(); ++cursor) {
            char character = path.charAt(cursor);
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
            if (character == '\"' || character == '\'') {
                quote = character;
                continue;
            }
            if (character == '{') {
                ++depth;
                continue;
            }
            if (character != '}' || --depth != 0) continue;
            String text = path.substring(start, cursor + 1);
            return new ParsedFilter(FFDNbtPath.parseCompound(text), cursor + 1);
        }
        throw new IllegalArgumentException(path);
    }

    private static NBTTagCompound parseCompound(String text) {
        try {
            NBTTagCompound value = JsonToNBT.func_180713_a((String)text);
            if (value instanceof NBTTagCompound) {
                return value;
            }
        }
        catch (Exception exception) {
            throw new IllegalArgumentException(text);
        }
        throw new IllegalArgumentException(text);
    }

    static boolean matchesCompound(NBTTagCompound expected, NBTBase actual) {
        if (!(actual instanceof NBTTagCompound)) {
            return false;
        }
        NBTTagCompound compound = (NBTTagCompound)actual;
        for (String key : expected.func_150296_c()) {
            NBTBase expectedValue = expected.func_74781_a(key);
            NBTBase actualValue = compound.func_74781_a(key);
            if (actualValue != null && FFDNbtPath.matchesTag(expectedValue, actualValue)) continue;
            return false;
        }
        return true;
    }

    private static boolean matchesTag(NBTBase expected, NBTBase actual) {
        if (expected instanceof NBTTagCompound) {
            return FFDNbtPath.matchesCompound((NBTTagCompound)expected, actual);
        }
        if (expected instanceof NBTTagList && actual instanceof NBTTagList) {
            NBTTagList expectedList = (NBTTagList)expected;
            NBTTagList actualList = (NBTTagList)actual;
            if (expectedList.func_74745_c() == 0) {
                return actualList.func_74745_c() == 0;
            }
            if (expectedList.func_74745_c() > actualList.func_74745_c()) {
                return false;
            }
            for (int expectedIndex = 0; expectedIndex < expectedList.func_74745_c(); ++expectedIndex) {
                boolean found = false;
                for (int actualIndex = 0; actualIndex < actualList.func_74745_c(); ++actualIndex) {
                    if (!FFDNbtPath.matchesTag(expectedList.func_179238_g(expectedIndex), actualList.func_179238_g(actualIndex))) continue;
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

    private static final class ParsedFilter {
        private final NBTTagCompound filter;
        private final int end;

        private ParsedFilter(NBTTagCompound filter, int end) {
            this.filter = filter;
            this.end = end;
        }
    }

    private static final class Token {
        private static final int KEY = 0;
        private static final int INDEX = 1;
        private static final int WILDCARD = 2;
        private static final int FILTER = 3;
        private static final int ROOT_FILTER = 4;
        private final int kind;
        private final String key;
        private final int index;
        private final NBTTagCompound filter;

        private Token(int kind, String key, int index, NBTTagCompound filter) {
            this.kind = kind;
            this.key = key;
            this.index = index;
            this.filter = filter;
        }

        private static Token key(String key, NBTTagCompound filter) {
            return new Token(0, key, -1, filter);
        }

        private static Token index(int index) {
            return new Token(1, null, index, null);
        }

        private static Token wildcard() {
            return new Token(2, null, -1, null);
        }

        private static Token filter(NBTTagCompound filter) {
            return new Token(3, null, -1, filter);
        }

        private static Token rootFilter(NBTTagCompound filter) {
            return new Token(4, null, -1, filter);
        }
    }

    private static final class ParsedToken {
        private final Token token;
        private final int end;

        private ParsedToken(Token token, int end) {
            this.token = token;
            this.end = end;
        }
    }

    private static final class ParsedString {
        private final String value;
        private final int end;

        private ParsedString(String value, int end) {
            this.value = value;
            this.end = end;
        }
    }
}

