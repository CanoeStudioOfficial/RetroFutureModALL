package com.canoestudio.retrofuturelushcave.deepslate;

import com.canoestudio.retrofuturelushcave.RetroFutureLushCave;
import com.canoestudio.retrofuturelushcave.ModConfig;
import com.canoestudio.retrofuturelushcave.common.ModSounds;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.registries.IForgeRegistry;

import javax.annotation.Nullable;
import java.io.File;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Pattern;

@Mod.EventBusSubscriber(modid = RetroFutureLushCave.MOD_ID)
public final class ModdedOres {

    public static final String PREFIX = "deepslate/";

    public static final String FORMAT_KEY = "gui." + RetroFutureLushCave.MOD_ID + ".deepslate_ore";
    public static final String LOWERCASE_KEY = FORMAT_KEY + ".lowercase";

    private static final Pattern ORE_WORD = Pattern.compile("(^|[_./-])ores?($|[_./-])|^ore[a-z]|[a-z]ores?$");
    private static final Pattern NOT_ORE = Pattern.compile("(^|[_./-])(core|store|spore|shore|score|more|chore|snore|swore|bore|"
            + "lore|fore|adore|ignore|explore|restore|sycamore|hardcore|folklore|semaphore|sophomore)s?($|[_./-])");
    private static final Pattern NETHER_END = Pattern.compile("nether|hell|(^|[_./-])end($|[_./-])|endstone|end_stone|theend|"
            + "(^|[_./-])ender_?ore|^oreend|^oreender");

    private static final Pattern NETHER_END_NAME = Pattern.compile("nether|hell|ender|endstone|end_stone|glowstone|soulsand|soul_sand");

    private static final Set<String> KNOWN_END = new HashSet<String>(java.util.Arrays.asList(
            "biomesoplenty:gem_ore:0", "quark:biotite_ore:0", "synctum:obsidiansynctumore:0"));

    public static final class Form {
        public final ResourceLocation originalName;
        public final int meta;
        public final IBlockState original;
        public final float originalHardness;
        BlockModdedDeepslateOre block;
        ItemModdedDeepslateOre item;
        volatile boolean confirmed;
        boolean netherOrEnd;
        boolean notStone;
        final Set<String> oreNames = new TreeSet<String>();
        private final Set<String> registeredNames = new HashSet<String>();
        boolean smelting;
        boolean included;

        Form(ResourceLocation originalName, int meta, IBlockState original, float originalHardness) {
            this.originalName = originalName;
            this.meta = meta;
            this.original = original;
            this.originalHardness = originalHardness;
        }

        public BlockModdedDeepslateOre block() {
            return this.block;
        }

        public ItemModdedDeepslateOre item() {
            return this.item;
        }

        public boolean confirmed() {
            return this.confirmed;
        }

        public boolean included() {
            return this.included;
        }

        public Set<String> oreNames() {
            return Collections.unmodifiableSet(this.oreNames);
        }

        Item originalItem() {
            return Item.getItemFromBlock(this.original.getBlock());
        }

        int originalItemMeta() {
            Item i = originalItem();
            return i.getHasSubtypes() ? this.meta : 0;
        }

        public ItemStack originalStack() {
            Item i = originalItem();
            return i == Items.AIR ? ItemStack.EMPTY : new ItemStack(i, 1, originalItemMeta());
        }

        ItemStack swapSelf(ItemStack s) {
            Item i = originalItem();
            if (!s.isEmpty() && i != Items.AIR && s.getItem() == i && (!i.getHasSubtypes() || s.getMetadata() == originalItemMeta())) {
                return new ItemStack(this.item, s.getCount());
            }
            return s;
        }

        @SuppressWarnings("deprecation")
        String displayName() {
            ItemStack o = originalStack();
            String name;
            try {
                name = o.isEmpty() ? this.original.getBlock().getLocalizedName() : o.getDisplayName();
            } catch (RuntimeException e) {
                name = this.originalName.getPath();
            }
            if (net.minecraft.util.text.translation.I18n.canTranslate(LOWERCASE_KEY)
                    && "true".equals(net.minecraft.util.text.translation.I18n.translateToLocal(LOWERCASE_KEY).trim())
                    && !name.isEmpty()) {
                int first = name.codePointAt(0);
                name = new String(Character.toChars(Character.toLowerCase(first))) + name.substring(Character.charCount(first));
            }
            if (!net.minecraft.util.text.translation.I18n.canTranslate(FORMAT_KEY)) {
                return "Deepslate " + name;
            }
            return net.minecraft.util.text.translation.I18n.translateToLocalFormatted(FORMAT_KEY, name);
        }

        @Override
        public String toString() {
            return this.originalName + (this.meta != 0 ? ":" + this.meta : "");
        }
    }

    private static final List<Form> FORMS = new ArrayList<Form>();
    private static final Map<Block, List<Form>> BY_BLOCK = new IdentityHashMap<Block, List<Form>>();
    private static final Map<IBlockState, Form> BY_STATE = new HashMap<IBlockState, Form>();
    private static final Map<Block, Form> BY_FORM = new IdentityHashMap<Block, Form>();
    private static final Map<String, String> LEFT_OUT = new java.util.TreeMap<String, String>();

    private ModdedOres() {
    }

    public static boolean enabled() {
        return DeepslateContent.oresEnabled() && ModConfig.deepslate.moddedOres;
    }

    public static List<Form> forms() {
        return Collections.unmodifiableList(FORMS);
    }

    @Nullable
    public static Form form(Block block) {
        return BY_FORM.get(block);
    }

    public static boolean isForm(Block block) {
        return BY_FORM.containsKey(block);
    }

    @Nullable
    public static IBlockState deepslateForm(IBlockState stoneOre) {
        Form f = BY_STATE.get(stoneOre);
        return f != null && f.confirmed ? f.block.getDefaultState() : null;
    }

    static void addSwaps(Map<IBlockState, IBlockState> swaps) {
        for (Map.Entry<IBlockState, Form> e : BY_STATE.entrySet()) {
            if (e.getValue().confirmed && !swaps.containsKey(e.getKey())) {
                swaps.put(e.getKey(), e.getValue().block.getDefaultState());
            }
        }
    }

    // ---------------------------------------------------------------------------------------------
    // Finding candidates

    static boolean familyNamespace(String ns) {
        return "minecraft".equals(ns) || RetroFutureLushCave.MOD_ID.equals(ns) || ns.endsWith("backport")
                || ns.startsWith("retrofuturecore");
    }

    public static boolean oreName(String path) {
        String p = path.toLowerCase(Locale.ROOT);
        return ORE_WORD.matcher(p).find() && !NOT_ORE.matcher(p).find();
    }

    static boolean netherOrEnd(String name) {
        return NETHER_END.matcher(name.toLowerCase(Locale.ROOT)).find();
    }

    private static boolean netherOrEndByState(Block b, IBlockState st) {
        try {
            if (NETHER_END_NAME.matcher(b.getTranslationKey().toLowerCase(Locale.ROOT)).find()) {
                return true;
            }
            for (Comparable<?> v : st.getProperties().values()) {
                String s = v.toString().toLowerCase(Locale.ROOT);
                if (NETHER_END_NAME.matcher(s).find() || NETHER_END.matcher(s).find()) {
                    return true;
                }
            }
        } catch (RuntimeException ignored) {
            // Told later, by the ore dictionary.
        }
        return false;
    }

    private static boolean listed(Set<String> list, ResourceLocation name, int meta) {
        return list.contains(name.getNamespace() + ":*") || list.contains(name.toString())
                || list.contains(name + ":" + meta);
    }

    private static boolean namedAnyMeta(Set<String> list, ResourceLocation name) {
        if (list.contains(name.toString())) {
            return true;
        }
        String prefix = name + ":";
        for (String s : list) {
            if (s.startsWith(prefix)) {
                return true;
            }
        }
        return false;
    }

    private static boolean listedAnyMeta(Set<String> list, ResourceLocation name) {
        if (list.isEmpty()) {
            return false;
        }
        if (list.contains(name.getNamespace() + ":*") || list.contains(name.toString())) {
            return true;
        }
        String prefix = name + ":";
        for (String s : list) {
            if (s.startsWith(prefix)) {
                return true;
            }
        }
        return false;
    }

    // ---------------------------------------------------------------------------------------------
    // The include list (deepslate.moddedOresInclude): ores by name, for both streams

    private static final Pattern INCLUDE_ENTRY = Pattern.compile("[a-z0-9_.-]+:(\\*|[a-z0-9_./-]+(:[0-9]{1,2})?)");
    @Nullable
    private static Set<String> include;
    private static final Set<String> WARNED = new HashSet<String>();

    private static synchronized Set<String> include() {
        if (include == null) {
            Set<String> s = new LinkedHashSet<String>();
            for (String e : ModConfig.deepslate.moddedOresInclude) {
                String t = e == null ? "" : e.trim().toLowerCase(Locale.ROOT);
                if (t.isEmpty()) {
                    continue;
                }
                if (!INCLUDE_ENTRY.matcher(t).matches()) {
                    RetroFutureLushCave.LOGGER.warn("deepslate.moddedOresInclude: \"{}\" is not modid:name, modid:name:meta or "
                            + "modid:*; ignored.", e);
                    continue;
                }
                s.add(t);
            }
            include = s;
        }
        return include;
    }

    public static boolean included(ResourceLocation name, int meta) {
        Set<String> in = include();
        return !in.isEmpty() && listed(in, name, meta);
    }

    private static boolean rockCube(Block b, IBlockState st, float hardness) {
        try {
            return st.getBlock() == b && st.getMaterial() == Material.ROCK && st.isOpaqueCube() && st.isFullCube()
                    && !b.hasTileEntity(st) && hardness >= 0;
        } catch (RuntimeException e) {
            return false;
        }
    }

    @Nullable
    private static String netherOrEndReason(ResourceLocation name, Block b, @Nullable IBlockState st, int meta) {
        if (netherOrEnd(name.getPath())) {
            return "Nether or End ore";
        }
        if (name.getNamespace().contains("nether")) {
            return "Nether or End ore (a Nether mod's)";
        }
        if (st != null && (KNOWN_END.contains(name + ":" + meta) || netherOrEndByState(b, st))) {
            return "Nether or End ore";
        }
        return null;
    }

    private static void includedLeftOut(String what, String reason) {
        synchronized (LEFT_OUT) {
            LEFT_OUT.put(what, reason + "; listed in deepslate.moddedOresInclude, which takes only Overworld ores in stone");
        }
        synchronized (WARNED) {
            if (!WARNED.add(what)) {
                return;
            }
        }
        RetroFutureLushCave.LOGGER.warn("deepslate.moddedOresInclude lists {}, left out: {}.", what, reason);
    }

    public static boolean includedOre(Block b, IBlockState st) {
        ResourceLocation name = b.getRegistryName();
        if (name == null || familyNamespace(name.getNamespace()) || include().isEmpty()) {
            return false;
        }
        int meta;
        try {
            meta = b.getMetaFromState(st);
        } catch (RuntimeException e) {
            return false;
        }
        if (!included(name, meta) || !rockCube(b, st, field(b, "blockHardness", "field_149782_v"))) {
            return false;
        }
        String why = netherOrEndReason(name, b, st, meta);
        if (why != null) {
            if (namedAnyMeta(include(), name) || oreName(name.getPath())) {
                includedLeftOut(name + (meta != 0 ? ":" + meta : ""), why);
            }
            return false;
        }
        return true;
    }

    private static float field(Block b, String mcp, String srg) {
        try {
            return ReflectionHelper.findField(Block.class, mcp, srg).getFloat(b);
        } catch (ReflectiveOperationException | RuntimeException e) {
            return Float.NaN;
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        if (!enabled()) {
            return;
        }
        IForgeRegistry<Block> r = event.getRegistry();
        Set<String> exclude = new HashSet<String>();
        for (String s : ModConfig.deepslate.moddedOresExclude) {
            exclude.add(s.trim().toLowerCase(Locale.ROOT));
        }
        Set<String> include = include();
        SoundType sound = ModSounds.type("block.deepslate");
        for (Block b : new ArrayList<Block>(r.getValuesCollection())) {
            ResourceLocation name = b.getRegistryName();
            if (name == null || familyNamespace(name.getNamespace())) {
                continue;
            }
            // An included block skips the name filter.
            boolean anyIncluded = listedAnyMeta(include, name);
            boolean byName = oreName(name.getPath());
            if (!byName && !anyIncluded) {
                continue;
            }
            // Named outright (not only through modid:*): what is left out of it is reported, as an ore-named block's is.
            boolean named = anyIncluded && namedAnyMeta(include, name);
            String why = netherOrEndReason(name, b, null, 0);
            if (why != null) {
                if (named || anyIncluded && byName) {
                    includedLeftOut(name.toString(), why);
                } else if (byName) {
                    LEFT_OUT.put(name.toString(), why);
                }
                continue;
            }
            if (name.getPath().toLowerCase(Locale.ROOT).contains("deepslate")) {
                LEFT_OUT.put(name.toString(), "already a deepslate ore");
                continue;
            }
            Set<Integer> metas = new TreeSet<Integer>();
            for (IBlockState s : b.getBlockState().getValidStates()) {
                try {
                    metas.add(b.getMetaFromState(s));
                } catch (RuntimeException ignored) {
                    // A state the block can't save: never generated as an ore either.
                }
            }
            float hardness = field(b, "blockHardness", "field_149782_v");
            float resistance = field(b, "blockResistance", "field_149781_w");
            for (int meta : metas) {
                boolean inc = anyIncluded && listed(include, name, meta);
                if (!byName && !inc) {
                    continue;
                }
                String what = name + (meta != 0 ? ":" + meta : "");
                IBlockState st;
                try {
                    st = b.getStateFromMeta(meta);
                } catch (RuntimeException e) {
                    continue;
                }
                if (!rockCube(b, st, hardness)) {
                    // Only an ore named outright is reported: modid:* takes the mod's rock blocks and nothing else.
                    if (named && (include.contains(name.toString()) || include.contains(name + ":" + meta))) {
                        LEFT_OUT.put(what, "listed in deepslate.moddedOresInclude, but not a full block of rock without a tile entity");
                    }
                    continue;
                }
                if (listed(exclude, name, meta)) {
                    LEFT_OUT.put(what, "excluded by deepslate.moddedOresExclude");
                    continue;
                }
                why = netherOrEndReason(name, b, st, meta);
                if (why != null) {
                    if (inc) {
                        includedLeftOut(what, why);
                    } else {
                        LEFT_OUT.put(what, why);
                    }
                    continue;
                }
                if (!com.canoestudio.retrofuturelushcave.common.BlockIds.room(r, "the deepslate form of " + what)) {
                    LEFT_OUT.put(what, "no block ids left (install JustEnoughIDs or RoughlyEnoughIDs)");
                    continue;
                }
                Form f = new Form(name, meta, st, hardness);
                if (inc) {
                    // Confirmed without an ore dictionary name; a Nether or End one, or a shovel's, still drops out.
                    f.included = true;
                    f.confirmed = true;
                }
                // 1.18: deepslate ores are 4.5 against stone ores' 3, so 1.5 times; never below 4.5. Blast resistance stays.
                float ours = Math.max(4.5F, hardness * 1.5F);
                float res = resistance >= 0 ? resistance / 3.0F : 3.0F;
                BlockModdedDeepslateOre block = new BlockModdedDeepslateOre(f, sound, ours, res);
                f.block = block;
                String path = PREFIX + name.getNamespace() + "/" + name.getPath() + (meta != 0 ? "_" + meta : "");
                block.setRegistryName(new ResourceLocation(RetroFutureLushCave.MOD_ID, path));
                block.setTranslationKey(RetroFutureLushCave.MOD_ID + ".deepslate_ore");
                r.register(block);
                FORMS.add(f);
                BY_FORM.put(block, f);
                List<Form> list = BY_BLOCK.get(b);
                if (list == null) {
                    list = new ArrayList<Form>();
                    BY_BLOCK.put(b, list);
                }
                list.add(f);
                for (IBlockState s : b.getBlockState().getValidStates()) {
                    try {
                        if (b.getMetaFromState(s) == meta) {
                            BY_STATE.put(s, f);
                        }
                    } catch (RuntimeException ignored) {
                        // As above.
                    }
                }
            }
        }
        for (String e : include) {
            String[] p = e.split(":");
            boolean found = "*".equals(p[1]) ? Loader.isModLoaded(p[0]) : r.containsKey(new ResourceLocation(p[0], p[1]));
            if (!found) {
                LEFT_OUT.put(e, "listed in deepslate.moddedOresInclude, but no such " + ("*".equals(p[1]) ? "mod" : "block"));
                RetroFutureLushCave.LOGGER.warn("deepslate.moddedOresInclude lists {}: no such {}.", e, "*".equals(p[1]) ? "mod" : "block");
            }
        }
        RetroFutureLushCave.LOGGER.info("Modded ores: {} candidates for deepslate forms.", FORMS.size());
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void registerItems(RegistryEvent.Register<Item> event) {
        if (FORMS.isEmpty()) {
            return;
        }
        IForgeRegistry<Item> r = event.getRegistry();
        for (Form f : FORMS) {
            f.item = new ItemModdedDeepslateOre(f.block);
            f.item.setRegistryName(f.block.getRegistryName());
            r.register(f.item);
        }
        sweepOreDictionary();
    }

    // ---------------------------------------------------------------------------------------------
    // Confirming them, ore dictionary and smelting

    @SubscribeEvent
    public static void oreRegistered(OreDictionary.OreRegisterEvent event) {
        if (!FORMS.isEmpty()) {
            consider(event.getName(), event.getOre());
        }
    }

    private static void sweepOreDictionary() {
        for (String name : OreDictionary.getOreNames()) {
            if (name.startsWith("ore")) {
                for (ItemStack s : new ArrayList<ItemStack>(OreDictionary.getOres(name, false))) {
                    consider(name, s);
                }
            }
        }
    }

    private static void consider(String name, ItemStack stack) {
        if (!name.startsWith("ore") || stack.isEmpty() || !(stack.getItem() instanceof ItemBlock)) {
            return;
        }
        List<Form> forms = BY_BLOCK.get(((ItemBlock) stack.getItem()).getBlock());
        if (forms == null) {
            return;
        }
        boolean wild = stack.getMetadata() == OreDictionary.WILDCARD_VALUE;
        int meta = wild ? -1 : stack.getItem().getMetadata(stack.getMetadata());
        boolean netherEnd = netherOrEnd(name) || NETHER_END_NAME.matcher(name.toLowerCase(Locale.ROOT)).find();
        for (Form f : forms) {
            if (!wild && f.meta != meta) {
                continue;
            }
            if (netherEnd || netherOrEndKey(f)) {
                f.netherOrEnd = true;
                f.confirmed = false;
                continue;
            }
            if (f.netherOrEnd) {
                continue;
            }
            if (!stoneHost(f)) {
                f.notStone = true;
                f.confirmed = false;
                continue;
            }
            f.confirmed = true;
            f.oreNames.add(name);
            if (f.item != null && f.registeredNames.add(name)) {
                OreDictionary.registerOre(name, new ItemStack(f.item));
            }
            ModdedRawOres.oreConfirmed(f, name);
        }
    }

    private static boolean stoneHost(Form f) {
        try {
            String tool = f.original.getBlock().getHarvestTool(f.original);
            return tool == null || "pickaxe".equals(tool);
        } catch (RuntimeException e) {
            return true;
        }
    }

    private static boolean netherOrEndKey(Form f) {
        try {
            ItemStack o = f.originalStack();
            String key = o.isEmpty() ? f.original.getBlock().getTranslationKey() : o.getTranslationKey();
            return NETHER_END_NAME.matcher(key.toLowerCase(Locale.ROOT)).find();
        } catch (RuntimeException e) {
            return false;
        }
    }

    public static void postInit() {
        if (FORMS.isEmpty()) {
            return;
        }
        sweepOreDictionary();
        // A harvest tool set in init or later.
        for (Form f : FORMS) {
            if (f.confirmed && !stoneHost(f)) {
                f.notStone = true;
                f.confirmed = false;
            }
            // An included ore has no ore dictionary name to be told by: its item's translation key (Ender ... Ore).
            if (f.included && f.confirmed && netherOrEndKey(f)) {
                f.netherOrEnd = true;
                f.confirmed = false;
            }
            if (f.included && !f.confirmed) {
                includedLeftOut(f.toString(), f.netherOrEnd ? "Nether or End ore" : f.notStone
                        ? "not mined with a pickaxe (a sand or gravel ore)" : "not an ore");
            }
        }
        FurnaceRecipes furnace = FurnaceRecipes.instance();
        for (Form f : FORMS) {
            if (f.smelting || !f.confirmed) {
                continue;
            }
            ItemStack o = f.originalStack();
            ItemStack result = o.isEmpty() ? ItemStack.EMPTY : furnace.getSmeltingResult(o);
            if (!result.isEmpty() && furnace.getSmeltingResult(new ItemStack(f.item)).isEmpty()) {
                furnace.addSmeltingRecipe(new ItemStack(f.item), result.copy(), furnace.getSmeltingExperience(result));
                f.smelting = true;
            }
        }
        ModdedRawOres.activate();
        RawOreMachines.run();
    }

    public static void loadComplete() {
        if (!enabled()) {
            return;
        }
        postInit();
        List<String> ores = new ArrayList<String>();
        for (Form f : FORMS) {
            if (f.confirmed) {
                ores.add(f.toString());
            }
        }
        RetroFutureLushCave.LOGGER.info("Modded ores with deepslate forms ({}): {}", ores.size(), ores);
        if (ModdedRawOres.enabled()) {
            RawOreMachines.loadComplete();
            RetroFutureLushCave.LOGGER.info("Raw ores for other mods' ores: {}", ModdedRawOres.report());
        }
        try {
            writeReport(new File(Loader.instance().getConfigDir(), RetroFutureLushCave.MOD_ID + "-modded-ores.txt"));
        } catch (Exception e) {
            RetroFutureLushCave.LOGGER.warn("Could not write the modded ore report.", e);
        }
    }

    private static void writeReport(File file) throws Exception {
        PrintWriter out = new PrintWriter(new OutputStreamWriter(new java.io.FileOutputStream(file), StandardCharsets.UTF_8));
        try {
            out.println("# Caves & Cliffs Backport: other mods' ores and their deepslate forms.");
            out.println("# Written at every game start. Leave an ore out with deepslate.moddedOresExclude (modid:name, modid:name:meta or modid:*).");
            out.println("# Add an ore its mod gives no ore* ore dictionary name with deepslate.moddedOresInclude (the same forms); it is marked \"included by config\".");
            out.println("#");
            out.println("# Deepslate forms (generated in deepslate):");
            for (Form f : FORMS) {
                if (f.confirmed) {
                    out.println(f + "\t-> " + f.block.getRegistryName() + "\thardness " + f.block.getBlockHardness(f.block.getDefaultState(), null, null)
                            + "\t" + String.join(" ", f.oreNames) + (f.smelting ? "\tsmelts" : "") + (f.included ? "\tincluded by config" : ""));
                }
            }
            out.println();
            out.println("# Candidates that are not ores (no ore* ore dictionary name, a Nether or End one, or not mined with a pickaxe): never generated, hidden.");
            for (Form f : FORMS) {
                if (!f.confirmed) {
                    out.println(f + "\t-> " + f.block.getRegistryName() + (f.netherOrEnd ? "\tNether or End ore"
                            : f.notStone ? "\tnot mined with a pickaxe (a sand or gravel ore)" : "\tnot in the ore dictionary"));
                }
            }
            if (ModdedRawOres.enabled()) {
                out.println();
                out.println("# Raw ores (deepslate.moddedRawOres): metal -> raw item, what it smelts into, the mods whose ores drop it, its ore names.");
                for (String line : ModdedRawOres.report()) {
                    out.println(line);
                }
                for (String line : RawOreMachines.report()) {
                    out.println(line);
                }
            }
            out.println();
            out.println("# Left out:");
            synchronized (LEFT_OUT) {
                for (Map.Entry<String, String> e : LEFT_OUT.entrySet()) {
                    out.println(e.getKey() + "\t" + e.getValue());
                }
            }
        } finally {
            out.close();
        }
    }

    public static Set<Block> originals() {
        return new LinkedHashSet<Block>(BY_BLOCK.keySet());
    }

    @Nullable
    public static String leftOut(String name) {
        return LEFT_OUT.get(name);
    }
}
