/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.advancements.CriteriaTriggers
 *  net.minecraft.block.Block
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemBlock
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.Ingredient
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.event.entity.player.PlayerEvent$Clone
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$PlayerTickEvent
 */
package xy177.farmersfuturedelight.common.registry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import xy177.farmersfuturedelight.api.WorkstationRecipes;
import xy177.farmersfuturedelight.common.advancement.FFDCookingRecipeAdvancements;
import xy177.farmersfuturedelight.common.inventory.ContainerCookingFurnace;
import xy177.farmersfuturedelight.common.network.FFDNetwork;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.tile.TileEntityCookingFurnace;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDCookingRecipeBook {
    public static final List<WorkstationRecipes.Type> COOKING_TYPES = Collections.unmodifiableList(Arrays.asList(WorkstationRecipes.Type.SMOKING, WorkstationRecipes.Type.BLASTING));
    private static final String DATA = "farmers_future_delight:cooking_recipe_book";
    private static final Map<EntityPlayerMP, State> STATES = new WeakHashMap<EntityPlayerMP, State>();

    private FFDCookingRecipeBook() {
    }

    private static NBTTagCompound data(EntityPlayerMP player) {
        NBTTagCompound root = player.getEntityData();
        if (!root.func_150297_b(DATA, 10)) {
            root.func_74782_a(DATA, (NBTBase)new NBTTagCompound());
        }
        return root.func_74775_l(DATA);
    }

    private static NBTTagCompound known(EntityPlayerMP player, WorkstationRecipes.Type type) {
        String key;
        NBTTagCompound root = FFDCookingRecipeBook.data(player);
        if (!root.func_150297_b(key = type.name() + "Known", 10)) {
            root.func_74782_a(key, (NBTBase)new NBTTagCompound());
        }
        return root.func_74775_l(key);
    }

    private static NBTTagCompound discovered(EntityPlayerMP player, WorkstationRecipes.Type type) {
        String key;
        NBTTagCompound root = FFDCookingRecipeBook.data(player);
        if (!root.func_150297_b(key = type.name() + "Discovered", 10)) {
            root.func_74782_a(key, (NBTBase)new NBTTagCompound());
        }
        return root.func_74775_l(key);
    }

    private static NBTTagCompound highlights(EntityPlayerMP player, WorkstationRecipes.Type type) {
        String key;
        NBTTagCompound root = FFDCookingRecipeBook.data(player);
        if (!root.func_150297_b(key = type.name() + "Highlights", 10)) {
            root.func_74782_a(key, (NBTBase)new NBTTagCompound());
        }
        return root.func_74775_l(key);
    }

    public static boolean isKnown(EntityPlayerMP player, WorkstationRecipes.Type type, ResourceLocation recipe) {
        return FFDCookingRecipeBook.known(player, type).func_74767_n(recipe.toString());
    }

    private static boolean setKnown(EntityPlayerMP player, WorkstationRecipes.Type type, ResourceLocation recipe, boolean granted) {
        NBTTagCompound known;
        boolean changed;
        if (!COOKING_TYPES.contains((Object)type) || WorkstationRecipes.get(type, recipe) == null) {
            return false;
        }
        if (granted) {
            FFDCookingRecipeBook.discovered(player, type).func_74757_a(recipe.toString(), true);
        }
        boolean bl = changed = (known = FFDCookingRecipeBook.known(player, type)).func_74767_n(recipe.toString()) != granted;
        if (granted) {
            known.func_74757_a(recipe.toString(), true);
        } else {
            known.func_82580_o(recipe.toString());
        }
        if (changed && granted) {
            FFDCookingRecipeBook.highlights(player, type).func_74757_a(recipe.toString(), true);
            STATES.computeIfAbsent(player, ignored -> new State()).unlocks.computeIfAbsent(type, ignored -> new LinkedHashSet()).add(recipe);
            FFDCookingRecipeAdvancements.trigger(player, type, recipe);
        } else if (!granted) {
            FFDCookingRecipeBook.highlights(player, type).func_82580_o(recipe.toString());
        }
        return changed;
    }

    public static boolean grant(EntityPlayerMP player, WorkstationRecipes.Type type, ResourceLocation recipe) {
        boolean changed = FFDCookingRecipeBook.setKnown(player, type, recipe, true);
        if (changed) {
            FFDCookingRecipeBook.synchronize(player);
        }
        return changed;
    }

    public static int grant(EntityPlayerMP player, WorkstationRecipes.Type type, Iterable<ResourceLocation> recipes) {
        int changed = 0;
        for (ResourceLocation recipe : recipes) {
            if (!FFDCookingRecipeBook.setKnown(player, type, recipe, true)) continue;
            ++changed;
        }
        if (changed > 0) {
            FFDCookingRecipeBook.synchronize(player);
        }
        return changed;
    }

    public static boolean revoke(EntityPlayerMP player, WorkstationRecipes.Type type, ResourceLocation recipe) {
        boolean changed = FFDCookingRecipeBook.setKnown(player, type, recipe, false);
        if (changed) {
            FFDCookingRecipeBook.synchronize(player);
        }
        return changed;
    }

    public static int grantAll(EntityPlayerMP player) {
        return FFDCookingRecipeBook.setAllKnown(player, true);
    }

    public static int revokeAll(EntityPlayerMP player) {
        return FFDCookingRecipeBook.setAllKnown(player, false);
    }

    private static int setAllKnown(EntityPlayerMP player, boolean granted) {
        int changed = 0;
        for (WorkstationRecipes.Type type : COOKING_TYPES) {
            for (WorkstationRecipes.Recipe recipe : WorkstationRecipes.getRecipes(type)) {
                if (!FFDCookingRecipeBook.setKnown(player, type, recipe.getId(), granted)) continue;
                ++changed;
            }
        }
        if (changed > 0) {
            FFDCookingRecipeBook.synchronize(player);
        }
        return changed;
    }

    private static void synchronize(EntityPlayerMP player) {
        State state = STATES.computeIfAbsent(player, ignored -> new State());
        FFDCookingRecipeBook.sendUnlocks(player, state);
        state.ghost = "";
        if (player.field_71070_bA instanceof ContainerCookingFurnace) {
            FFDCookingRecipeBook.send(player, (ContainerCookingFurnace)player.field_71070_bA);
        }
    }

    public static void discover(EntityPlayerMP player) {
        CriteriaTriggers.field_192125_e.func_192208_a(player, player.field_71071_by);
        for (WorkstationRecipes.Type type : COOKING_TYPES) {
            NBTTagCompound discovered = FFDCookingRecipeBook.discovered(player, type);
            for (WorkstationRecipes.Recipe recipe : WorkstationRecipes.getRecipes(type)) {
                if (FFDCookingRecipeAdvancements.hasDefault(type, recipe.getId()) || discovered.func_74767_n(recipe.getId().toString()) || !FFDCookingRecipeBook.hasIngredient(player, recipe)) continue;
                FFDCookingRecipeBook.setKnown(player, type, recipe.getId(), true);
            }
        }
        FFDCookingRecipeBook.sendUnlocks(player, STATES.computeIfAbsent(player, ignored -> new State()));
    }

    private static void sendUnlocks(EntityPlayerMP player, State state) {
        if (state.unlocks.isEmpty()) {
            return;
        }
        EnumMap pending = new EnumMap(state.unlocks);
        state.unlocks.clear();
        NBTTagList entries = new NBTTagList();
        for (Map.Entry group : pending.entrySet()) {
            ItemStack station = new ItemStack((Block)(group.getKey() == WorkstationRecipes.Type.SMOKING ? FFDBlocks.SMOKER : FFDBlocks.BLAST_FURNACE));
            block1: for (ResourceLocation id : (Set)group.getValue()) {
                WorkstationRecipes.Recipe recipe = WorkstationRecipes.get((WorkstationRecipes.Type)((Object)group.getKey()), id);
                if (recipe == null || !FFDCookingRecipeBook.isKnown(player, (WorkstationRecipes.Type)((Object)group.getKey()), id)) continue;
                ArrayList<ItemStack> inputs = new ArrayList<ItemStack>();
                Collections.addAll(inputs, recipe.getIngredients().get(0).func_193365_a());
                if (inputs.isEmpty()) {
                    inputs.addAll(FFDCookingRecipeBook.inventory(player));
                }
                for (ItemStack input : inputs) {
                    ItemStack output;
                    if (input.func_190926_b() || !recipe.getIngredients().get(0).apply(input) || (output = recipe.assemble(Collections.singletonList(input))).func_190926_b()) continue;
                    NBTTagCompound entry = new NBTTagCompound();
                    entry.func_74778_a("Id", id.toString());
                    entry.func_74778_a("Type", ((WorkstationRecipes.Type)((Object)group.getKey())).name());
                    entry.func_74782_a("Station", (NBTBase)station.serializeNBT());
                    entry.func_74782_a("Output", (NBTBase)output.serializeNBT());
                    entries.func_74742_a((NBTBase)entry);
                    continue block1;
                }
            }
        }
        if (entries.func_74745_c() == 0) {
            return;
        }
        NBTTagCompound notification = new NBTTagCompound();
        notification.func_74778_a("Action", "unlock");
        notification.func_74782_a("Recipes", (NBTBase)entries);
        FFDNetwork.sendCookingBook(player, notification);
    }

    private static boolean hasIngredient(EntityPlayerMP player, WorkstationRecipes.Recipe recipe) {
        Ingredient ingredient = recipe.getIngredients().get(0);
        for (int slot = 0; slot < player.field_71071_by.func_70302_i_(); ++slot) {
            if (!ingredient.apply(player.field_71071_by.func_70301_a(slot))) continue;
            return true;
        }
        return false;
    }

    @SubscribeEvent
    public static void onClone(PlayerEvent.Clone event) {
        NBTTagCompound original = event.getOriginal().getEntityData();
        if (original.func_150297_b(DATA, 10)) {
            event.getEntityPlayer().getEntityData().func_74782_a(DATA, (NBTBase)original.func_74775_l(DATA).func_74737_b());
        }
    }

    @SubscribeEvent
    public static void onTick(TickEvent.PlayerTickEvent event) {
        boolean changed;
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof EntityPlayerMP)) {
            return;
        }
        EntityPlayerMP player = (EntityPlayerMP)event.player;
        State state = STATES.computeIfAbsent(player, ignored -> new State());
        List<WorkstationRecipes.Recipe> smoking = WorkstationRecipes.getRecipes(WorkstationRecipes.Type.SMOKING);
        List<WorkstationRecipes.Recipe> blasting = WorkstationRecipes.getRecipes(WorkstationRecipes.Type.BLASTING);
        boolean bl = changed = state.captureInventory(player) || state.smoking != smoking || state.blasting != blasting;
        if (changed) {
            FFDCookingRecipeBook.discover(player);
        }
        state.smoking = smoking;
        state.blasting = blasting;
        if (!(player.field_71070_bA instanceof ContainerCookingFurnace)) {
            state.window = -1;
            state.ghost = "";
            return;
        }
        ContainerCookingFurnace menu = (ContainerCookingFurnace)player.field_71070_bA;
        boolean slotsChanged = state.capture(menu.getFurnace());
        if (slotsChanged || state.window != menu.field_75152_c) {
            state.ghost = "";
        }
        if (changed || slotsChanged || state.window != menu.field_75152_c) {
            state.window = menu.field_75152_c;
            FFDCookingRecipeBook.send(player, menu);
        }
    }

    public static void handle(EntityPlayerMP player, NBTTagCompound request) {
        if (!(player.field_71070_bA instanceof ContainerCookingFurnace) || player.func_175149_v()) {
            return;
        }
        ContainerCookingFurnace menu = (ContainerCookingFurnace)player.field_71070_bA;
        if (menu.field_75152_c != request.func_74762_e("Window") || !menu.func_75145_c((EntityPlayer)player)) {
            return;
        }
        State state = STATES.computeIfAbsent(player, ignored -> new State());
        String action = request.func_74779_i("Action");
        if ("settings".equals(action)) {
            String key = menu.getFurnace().getRecipeType().name();
            FFDCookingRecipeBook.data(player).func_74757_a(key + "Open", request.func_74767_n("Open"));
            FFDCookingRecipeBook.data(player).func_74757_a(key + "Filter", request.func_74767_n("Filter"));
        } else if ("select".equals(action)) {
            ResourceLocation id;
            String name = request.func_74779_i("Recipe");
            if (name.isEmpty() || name.length() > 256) {
                return;
            }
            try {
                id = new ResourceLocation(name);
            }
            catch (IllegalArgumentException ignored2) {
                return;
            }
            WorkstationRecipes.Type type = menu.getFurnace().getRecipeType();
            WorkstationRecipes.Recipe recipe = WorkstationRecipes.get(type, id);
            if (recipe == null || !FFDCookingRecipeBook.isKnown(player, type, id)) {
                return;
            }
            String ghost = FFDCookingRecipeBook.place(player, menu, recipe, request.func_74767_n("Maximum"));
            if (ghost != null) {
                state.ghost = ghost;
            }
        } else {
            if ("seen".equals(action)) {
                NBTTagList entries = request.func_150295_c("Recipes", 8);
                if (entries.func_74745_c() > 256) {
                    return;
                }
                NBTTagCompound highlights = FFDCookingRecipeBook.highlights(player, menu.getFurnace().getRecipeType());
                for (int index = 0; index < entries.func_74745_c(); ++index) {
                    String id = entries.func_150307_f(index);
                    if (id.length() > 256) continue;
                    highlights.func_82580_o(id);
                }
                return;
            }
            if ("clear".equals(action)) {
                state.ghost = "";
            } else if (!"request".equals(action)) {
                return;
            }
        }
        FFDCookingRecipeBook.discover(player);
        state.capture(menu.getFurnace());
        state.window = menu.field_75152_c;
        state.captureInventory(player);
        FFDCookingRecipeBook.send(player, menu);
    }

    private static boolean same(ItemStack first, ItemStack second) {
        return !first.func_190926_b() && !second.func_190926_b() && ItemStack.func_179545_c((ItemStack)first, (ItemStack)second) && ItemStack.func_77970_a((ItemStack)first, (ItemStack)second);
    }

    private static boolean usable(ItemStack stack) {
        return !stack.func_190926_b() && !stack.func_77951_h() && !stack.func_77948_v() && !stack.func_82837_s();
    }

    private static List<ItemStack> inventory(EntityPlayerMP player) {
        ArrayList<ItemStack> result = new ArrayList<ItemStack>();
        for (ItemStack stack : player.field_71071_by.field_70462_a) {
            result.add(stack.func_77946_l());
        }
        return result;
    }

    private static boolean returnStack(List<ItemStack> inventory, ItemStack source) {
        for (int pass = 0; pass < 2 && !source.func_190926_b(); ++pass) {
            for (int slot = 0; slot < inventory.size() && !source.func_190926_b(); ++slot) {
                int count;
                ItemStack target = inventory.get(slot);
                if ((pass != 0 ? !target.func_190926_b() : !FFDCookingRecipeBook.same(target, source)) || (count = Math.min(source.func_190916_E(), Math.min(64, source.func_77976_d()) - target.func_190916_E())) <= 0) continue;
                if (target.func_190926_b()) {
                    inventory.set(slot, source.func_77979_a(count));
                    continue;
                }
                target.func_190917_f(count);
                source.func_190918_g(count);
            }
        }
        return source.func_190926_b();
    }

    private static List<ItemStack> available(List<ItemStack> inventory, ItemStack current) {
        LinkedHashMap<StackKey, ItemStack> counts = new LinkedHashMap<StackKey, ItemStack>();
        ArrayList<ItemStack> sources = new ArrayList<ItemStack>(inventory);
        sources.add(0, current);
        for (ItemStack stack : sources) {
            if (!FFDCookingRecipeBook.usable(stack)) continue;
            StackKey key = new StackKey(stack);
            ItemStack previous = (ItemStack)counts.get(key);
            if (previous == null) {
                counts.put(key, stack.func_77946_l());
                continue;
            }
            previous.func_190917_f(stack.func_190916_E());
        }
        return new ArrayList<ItemStack>(counts.values());
    }

    private static ItemStack bestInput(List<ItemStack> available, Ingredient ingredient) {
        ItemStack best = ItemStack.field_190927_a;
        for (ItemStack candidate : available) {
            if (!ingredient.apply(candidate) || candidate.func_190916_E() <= best.func_190916_E()) continue;
            best = candidate;
        }
        return best;
    }

    public static String place(EntityPlayerMP player, ContainerCookingFurnace menu, WorkstationRecipes.Recipe recipe, boolean maximum) {
        int amount;
        ItemStack input;
        TileEntityCookingFurnace furnace = menu.getFurnace();
        if (!menu.func_75145_c((EntityPlayer)player) || recipe.getType() != furnace.getRecipeType()) {
            return null;
        }
        List<ItemStack> planned = FFDCookingRecipeBook.inventory(player);
        ItemStack candidate = FFDCookingRecipeBook.bestInput(FFDCookingRecipeBook.available(planned, input = furnace.func_70301_a(0)), recipe.getIngredients().get(0));
        int n = candidate.func_190926_b() ? 0 : (maximum ? Math.min(candidate.func_190916_E(), candidate.func_77976_d()) : (amount = recipe.matches(Collections.singletonList(input)) ? input.func_190916_E() + 1 : 1));
        if (!(candidate.func_190926_b() || amount <= candidate.func_190916_E() && amount <= candidate.func_77976_d())) {
            return null;
        }
        ArrayList<ItemStack> drops = new ArrayList<ItemStack>();
        for (int slot : new int[]{0, 2}) {
            ItemStack returned = furnace.func_70301_a(slot).func_77946_l();
            if (FFDCookingRecipeBook.returnStack(planned, returned)) continue;
            if (!player.func_184812_l_()) {
                return null;
            }
            drops.add(returned);
        }
        if (amount > 0) {
            int needed = amount;
            for (ItemStack stack : planned) {
                if (!FFDCookingRecipeBook.usable(stack) || !FFDCookingRecipeBook.same(stack, candidate)) continue;
                int taken = Math.min(needed, stack.func_190916_E());
                stack.func_190918_g(taken);
                if ((needed -= taken) != 0) continue;
                break;
            }
            if (needed != 0) {
                return null;
            }
        }
        for (int slot = 0; slot < planned.size(); ++slot) {
            player.field_71071_by.field_70462_a.set(slot, (Object)planned.get(slot));
        }
        ItemStack placed = candidate.func_77946_l();
        placed.func_190920_e(amount);
        furnace.func_70299_a(0, placed);
        furnace.func_70299_a(2, ItemStack.field_190927_a);
        for (ItemStack drop : drops) {
            player.func_71019_a(drop, false);
        }
        player.field_71071_by.func_70296_d();
        menu.func_75142_b();
        return amount == 0 ? recipe.getId().toString() : "";
    }

    public static NBTTagCompound snapshot(EntityPlayerMP player, ContainerCookingFurnace menu) {
        TileEntityCookingFurnace furnace = menu.getFurnace();
        NBTTagCompound result = new NBTTagCompound();
        result.func_74768_a("Window", menu.field_75152_c);
        String type = furnace.getRecipeType().name();
        result.func_74757_a("Open", FFDCookingRecipeBook.data(player).func_74767_n(type + "Open"));
        result.func_74757_a("Filter", FFDCookingRecipeBook.data(player).func_74767_n(type + "Filter"));
        result.func_74778_a("Ghost", STATES.computeIfAbsent(player, ignored -> new State()).ghost);
        NBTTagList entries = new NBTTagList();
        List<ItemStack> inventory = FFDCookingRecipeBook.inventory(player);
        List<ItemStack> available = FFDCookingRecipeBook.available(inventory, furnace.func_70301_a(0));
        for (WorkstationRecipes.Recipe recipe : WorkstationRecipes.getRecipes(furnace.getRecipeType())) {
            if (!FFDCookingRecipeBook.isKnown(player, furnace.getRecipeType(), recipe.getId())) continue;
            Ingredient ingredient = recipe.getIngredients().get(0);
            ArrayList<ItemStack> inputs = new ArrayList<ItemStack>();
            Collections.addAll(inputs, ingredient.func_193365_a());
            for (ItemStack itemStack : inventory) {
                if (itemStack.func_190926_b() || !ingredient.apply(itemStack) || !inputs.stream().noneMatch(existing -> FFDCookingRecipeBook.same(existing, itemStack))) continue;
                inputs.add(itemStack);
            }
            NBTTagList variants = new NBTTagList();
            for (ItemStack input : inputs) {
                ItemStack output;
                if (input.func_190926_b() || (output = recipe.assemble(Collections.singletonList(input))).func_190926_b()) continue;
                NBTTagCompound variant = new NBTTagCompound();
                ItemStack displayInput = input.func_77946_l();
                displayInput.func_190920_e(1);
                variant.func_74782_a("Input", (NBTBase)displayInput.serializeNBT());
                variant.func_74782_a("Output", (NBTBase)output.serializeNBT());
                variants.func_74742_a((NBTBase)variant);
            }
            if (variants.func_74745_c() == 0) continue;
            NBTTagCompound nBTTagCompound = new NBTTagCompound();
            nBTTagCompound.func_74778_a("Id", recipe.getId().toString());
            nBTTagCompound.func_74778_a("Group", recipe.getGroup());
            nBTTagCompound.func_74757_a("Highlight", FFDCookingRecipeBook.highlights(player, furnace.getRecipeType()).func_74767_n(recipe.getId().toString()));
            nBTTagCompound.func_74782_a("Variants", (NBTBase)variants);
            nBTTagCompound.func_74757_a("Craftable", !FFDCookingRecipeBook.bestInput(available, ingredient).func_190926_b());
            ItemStack output = new ItemStack(variants.func_150305_b(0).func_74775_l("Output"));
            nBTTagCompound.func_74768_a("Category", output.func_77973_b() instanceof ItemBlock ? 1 : 2);
            entries.func_74742_a((NBTBase)nBTTagCompound);
        }
        result.func_74782_a("Recipes", (NBTBase)entries);
        return result;
    }

    private static void send(EntityPlayerMP player, ContainerCookingFurnace menu) {
        FFDNetwork.sendCookingBook(player, FFDCookingRecipeBook.snapshot(player, menu));
    }

    private static final class State {
        private final Map<WorkstationRecipes.Type, Set<ResourceLocation>> unlocks = new EnumMap<WorkstationRecipes.Type, Set<ResourceLocation>>(WorkstationRecipes.Type.class);
        private int window = -1;
        private String ghost = "";
        private List<WorkstationRecipes.Recipe> smoking;
        private List<WorkstationRecipes.Recipe> blasting;
        private final List<ItemStack> slots = new ArrayList<ItemStack>(Collections.nCopies(3, ItemStack.field_190927_a));
        private final List<ItemStack> inventory = new ArrayList<ItemStack>();

        private State() {
        }

        private boolean captureInventory(EntityPlayerMP player) {
            boolean changed;
            boolean bl = changed = this.inventory.size() != player.field_71071_by.func_70302_i_();
            while (this.inventory.size() < player.field_71071_by.func_70302_i_()) {
                this.inventory.add(ItemStack.field_190927_a);
            }
            for (int slot = 0; slot < player.field_71071_by.func_70302_i_(); ++slot) {
                ItemStack current = player.field_71071_by.func_70301_a(slot);
                if (ItemStack.func_77989_b((ItemStack)current, (ItemStack)this.inventory.get(slot))) continue;
                changed = true;
                this.inventory.set(slot, current.func_77946_l());
            }
            return changed;
        }

        private boolean capture(TileEntityCookingFurnace furnace) {
            boolean changed = false;
            for (int slot = 0; slot < 3; ++slot) {
                ItemStack current = furnace.func_70301_a(slot);
                if (ItemStack.func_77989_b((ItemStack)current, (ItemStack)this.slots.get(slot))) continue;
                changed = true;
                this.slots.set(slot, current.func_77946_l());
            }
            return changed;
        }
    }

    private static final class StackKey {
        private final Item item;
        private final int metadata;
        private final NBTTagCompound tag;

        private StackKey(ItemStack stack) {
            this.item = stack.func_77973_b();
            this.metadata = stack.func_77960_j();
            this.tag = stack.func_77978_p();
        }

        public boolean equals(Object other) {
            if (!(other instanceof StackKey)) {
                return false;
            }
            StackKey key = (StackKey)other;
            return this.item == key.item && this.metadata == key.metadata && Objects.equals(this.tag, key.tag);
        }

        public int hashCode() {
            return Objects.hash(this.item, this.metadata, this.tag);
        }
    }
}

