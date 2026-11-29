/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.audio.ISound
 *  net.minecraft.client.audio.PositionedSoundRecord
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.GuiTextField
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.nbt.NBTTagString
 *  net.minecraft.util.NonNullList
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.text.TextFormatting
 */
package xy177.farmersfuturedelight.client;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.text.TextFormatting;
import xy177.farmersfuturedelight.common.network.FFDNetwork;
import xy177.farmersfuturedelight.common.tile.TileEntityCookingFurnace;

public final class CookingRecipeBook
extends Gui {
    private final Minecraft minecraft = Minecraft.func_71410_x();
    private final TileEntityCookingFurnace furnace;
    private final List<Entry> recipes = new ArrayList<Entry>();
    private final List<Collection> visible = new ArrayList<Collection>();
    private final List<Entry> overlay = new ArrayList<Entry>();
    private final List<ItemStack> fuels = new ArrayList<ItemStack>();
    private final Set<String> shown = new HashSet<String>();
    private final Map<String, Float> animations = new LinkedHashMap<String, Float>();
    private GuiTextField search;
    private int window;
    private int panelX;
    private int panelY;
    private int page;
    private int category;
    private int ticks;
    private int overlayX;
    private int overlayY;
    private boolean open;
    private boolean filtering;
    private boolean narrow;
    private String ghost = "";

    public CookingRecipeBook(TileEntityCookingFurnace furnace) {
        this.furnace = furnace;
    }

    public void init(int width, int height, int window) {
        this.window = window;
        this.narrow = width < 379;
        this.panelX = (width - 147) / 2 - (this.narrow ? 0 : 86);
        this.panelY = (height - 166) / 2;
        String previous = this.search == null ? "" : this.search.func_146179_b();
        this.search = new GuiTextField(0, this.minecraft.field_71466_p, this.panelX + 29, this.panelY + 16, 73, 8);
        this.search.func_146203_f(50);
        this.search.func_146185_a(false);
        this.search.func_146193_g(0xFFFFFF);
        this.search.func_146180_a(previous);
    }

    public int left(int width, int imageWidth) {
        return this.open && !this.narrow ? 177 + (width - imageWidth - 200) / 2 : (width - imageWidth) / 2;
    }

    public void setWindow(int window) {
        this.window = window;
    }

    public boolean hidesContainer() {
        return this.narrow && this.open;
    }

    public void request() {
        this.send("request");
    }

    public void apply(NBTTagCompound data) {
        if (data.func_74762_e("Window") != this.window) {
            return;
        }
        this.open = data.func_74767_n("Open");
        this.filtering = data.func_74767_n("Filter");
        this.ghost = data.func_74779_i("Ghost");
        this.recipes.clear();
        NBTTagList entries = data.func_150295_c("Recipes", 10);
        for (int index = 0; index < entries.func_74745_c(); ++index) {
            Entry entry = new Entry(entries.func_150305_b(index));
            if (entry.inputs.isEmpty()) continue;
            this.recipes.add(entry);
        }
        this.shown.removeIf(id -> this.recipes.stream().noneMatch(entry -> ((Entry)entry).id.equals(id) && ((Entry)entry).highlight));
        this.refresh(false);
    }

    public void tick() {
        ++this.ticks;
        if (this.search != null) {
            this.search.func_146178_a();
        }
    }

    private void refresh(boolean resetPage) {
        this.visible.clear();
        this.overlay.clear();
        LinkedHashMap<String, Collection> grouped = new LinkedHashMap<String, Collection>();
        if (this.category > 0 && !this.hasCategory(this.category)) {
            this.category = 0;
        }
        String query = this.search == null ? "" : this.search.func_146179_b().toLowerCase(Locale.ROOT);
        for (Entry entry2 : this.recipes) {
            if (!this.furnace.isSmoking() && this.category > 0 && entry2.category != this.category) continue;
            String key = entry2.group.isEmpty() ? "recipe:" + entry2.id : "group:" + entry2.category + ":" + entry2.group;
            grouped.computeIfAbsent(key, ignored -> new Collection()).entries.add(entry2);
        }
        for (Collection collection : grouped.values()) {
            boolean matches = query.isEmpty();
            for (Entry entry3 : collection.entries) {
                for (ItemStack output : entry3.outputs) {
                    if (!output.func_82833_r().toLowerCase(Locale.ROOT).contains(query) && !output.func_77973_b().getRegistryName().toString().contains(query)) continue;
                    matches = true;
                }
            }
            if (this.filtering) {
                collection.entries.removeIf(entry -> !((Entry)entry).craftable);
            }
            if (!matches || collection.entries.isEmpty()) continue;
            this.visible.add(collection);
        }
        this.page = resetPage ? 0 : Math.min(this.page, Math.max(0, (this.visible.size() - 1) / 20));
    }

    private static ResourceLocation texture(String path) {
        return new ResourceLocation("farmers_future_delight", "textures/gui/" + path);
    }

    private void sprite(String name, int left, int top, int width, int height) {
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        this.minecraft.func_110434_K().func_110577_a(CookingRecipeBook.texture("sprites/recipe_book/" + name + ".png"));
        CookingRecipeBook.func_146110_a((int)left, (int)top, (float)0.0f, (float)0.0f, (int)width, (int)height, (float)width, (float)height);
    }

    private void nineSlice(String path, int left, int top, int width, int height, int sourceWidth, int sourceHeight, int border) {
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        this.minecraft.func_110434_K().func_110577_a(CookingRecipeBook.texture("sprites/" + path + ".png"));
        for (int row = 0; row < 3; ++row) {
            int sourceTop;
            int n = row == 0 ? 0 : (sourceTop = row == 1 ? border : sourceHeight - border);
            int targetTop = top + (row == 0 ? 0 : (row == 1 ? border : height - border));
            int targetHeight = row == 1 ? height - border * 2 : border;
            int tileHeight = row == 1 ? sourceHeight - border * 2 : border;
            for (int column = 0; column < 3; ++column) {
                int sourceLeft;
                int n2 = column == 0 ? 0 : (sourceLeft = column == 1 ? border : sourceWidth - border);
                int targetLeft = left + (column == 0 ? 0 : (column == 1 ? border : width - border));
                int targetWidth = column == 1 ? width - border * 2 : border;
                int tileWidth = column == 1 ? sourceWidth - border * 2 : border;
                for (int offsetY = 0; offsetY < targetHeight; offsetY += tileHeight) {
                    for (int offsetX = 0; offsetX < targetWidth; offsetX += tileWidth) {
                        CookingRecipeBook.func_146110_a((int)(targetLeft + offsetX), (int)(targetTop + offsetY), (float)sourceLeft, (float)sourceTop, (int)Math.min(tileWidth, targetWidth - offsetX), (int)Math.min(tileHeight, targetHeight - offsetY), (float)sourceWidth, (float)sourceHeight);
                    }
                }
            }
        }
    }

    private boolean within(int mouseX, int mouseY, int left, int top, int width, int height) {
        return mouseX >= left && mouseX < left + width && mouseY >= top && mouseY < top + height;
    }

    public void render(int mouseX, int mouseY, int buttonX, int buttonY, float partialTicks) {
        int pages;
        RenderHelper.func_74518_a();
        GlStateManager.func_179097_i();
        if (!this.hidesContainer()) {
            this.sprite(this.within(mouseX, mouseY, buttonX, buttonY, 20, 18) ? "button_highlighted" : "button", buttonX, buttonY, 20, 18);
        }
        if (!this.open) {
            GlStateManager.func_179126_j();
            return;
        }
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        this.minecraft.func_110434_K().func_110577_a(CookingRecipeBook.texture("recipe_book.png"));
        CookingRecipeBook.func_146110_a((int)this.panelX, (int)this.panelY, (float)1.0f, (float)1.0f, (int)147, (int)166, (float)256.0f, (float)256.0f);
        this.nineSlice("widget/text_field" + (this.search.func_146206_l() ? "_highlighted" : ""), this.panelX + 25, this.panelY + 13, 81, 14, 200, 20, 1);
        this.search.func_146194_f();
        if (this.search.func_146179_b().isEmpty() && !this.search.func_146206_l()) {
            this.minecraft.field_71466_p.func_175063_a(TextFormatting.ITALIC + I18n.func_135052_a((String)"gui.recipebook.search_hint", (Object[])new Object[0]), (float)(this.panelX + 29), (float)(this.panelY + 16), 0x808080);
        }
        boolean filterHovered = this.within(mouseX, mouseY, this.panelX + 110, this.panelY + 12, 26, 16);
        this.sprite("furnace_filter_" + (this.filtering ? "enabled" : "disabled") + (filterHovered ? "_highlighted" : ""), this.panelX + 110, this.panelY + 12, 26, 16);
        List<Integer> tabs = this.tabs();
        for (int tab = 0; tab < tabs.size(); ++tab) {
            int index = tabs.get(tab);
            int tabY = this.panelY + 3 + 27 * tab;
            int iconOffset = index == this.category ? -2 : 0;
            this.sprite(index == this.category ? "tab_selected" : "tab", this.panelX - (index == this.category ? 32 : 30), tabY, 35, 27);
            RenderHelper.func_74520_c();
            if (index == 0) {
                this.minecraft.func_175599_af().func_180450_b(new ItemStack(Items.field_151111_aL), this.panelX - 21 + iconOffset, tabY + 5);
            } else if (this.furnace.isSmoking()) {
                this.minecraft.func_175599_af().func_180450_b(new ItemStack(Items.field_151147_al), this.panelX - 21 + iconOffset, tabY + 5);
            } else if (index == 1) {
                this.minecraft.func_175599_af().func_180450_b(new ItemStack(Blocks.field_150450_ax), this.panelX - 21 + iconOffset, tabY + 5);
            } else {
                this.minecraft.func_175599_af().func_180450_b(new ItemStack(Items.field_151037_a), this.panelX - 27 + iconOffset, tabY + 5);
                this.minecraft.func_175599_af().func_180450_b(new ItemStack((Item)Items.field_151149_ai), this.panelX - 16 + iconOffset, tabY + 5);
            }
            RenderHelper.func_74518_a();
            GlStateManager.func_179097_i();
        }
        NBTTagList seen = new NBTTagList();
        float now = (float)this.ticks + partialTicks;
        for (int index = this.page * 20; index < Math.min(this.visible.size(), (this.page + 1) * 20); ++index) {
            float remaining;
            Collection collection = this.visible.get(index);
            Entry entry = collection.current(this.ticks);
            int offset = index % 20;
            int left = this.panelX + 11 + offset % 5 * 25;
            int top = this.panelY + 31 + offset / 5 * 25;
            for (Entry member : collection.entries) {
                if (!member.highlight || !this.shown.add(member.id)) continue;
                seen.func_74742_a((NBTBase)new NBTTagString(member.id));
                this.animations.put(entry.id, Float.valueOf(now));
            }
            Float start = this.animations.get(entry.id);
            float f = remaining = start == null ? 0.0f : 15.0f - now + start.floatValue();
            if (remaining > 0.0f) {
                float scale = 1.0f + 0.1f * (float)Math.sin((double)(remaining / 15.0f) * Math.PI);
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b((float)(left + 8), (float)(top + 12), (float)0.0f);
                GlStateManager.func_179152_a((float)scale, (float)scale, (float)1.0f);
                GlStateManager.func_179109_b((float)(-left - 8), (float)(-top - 12), (float)0.0f);
            }
            this.sprite("slot_" + (collection.entries.size() > 1 ? "many_" : "") + (collection.craftable() ? "craftable" : "uncraftable"), left, top, 25, 25);
            RenderHelper.func_74520_c();
            int itemOffset = 4;
            if (collection.entries.size() > 1 && collection.sameOutput()) {
                this.minecraft.func_175599_af().func_180450_b(entry.output(this.ticks / collection.entries.size()), left + 5, top + 5);
                --itemOffset;
            }
            this.minecraft.func_175599_af().func_180450_b(entry.output(this.ticks / collection.entries.size()), left + itemOffset, top + itemOffset);
            RenderHelper.func_74518_a();
            GlStateManager.func_179097_i();
            if (!(remaining > 0.0f)) continue;
            GlStateManager.func_179121_F();
        }
        if (seen.func_74745_c() > 0) {
            NBTTagCompound request = this.request("seen");
            request.func_74782_a("Recipes", (NBTBase)seen);
            FFDNetwork.updateCookingBook(request);
        }
        if ((pages = (this.visible.size() + 19) / 20) > 1) {
            if (this.page > 0) {
                this.sprite(this.within(mouseX, mouseY, this.panelX + 38, this.panelY + 137, 12, 17) ? "page_backward_highlighted" : "page_backward", this.panelX + 38, this.panelY + 137, 12, 17);
            }
            if (this.page < pages - 1) {
                this.sprite(this.within(mouseX, mouseY, this.panelX + 93, this.panelY + 137, 12, 17) ? "page_forward_highlighted" : "page_forward", this.panelX + 93, this.panelY + 137, 12, 17);
            }
            String text = I18n.func_135052_a((String)"gui.recipebook.page", (Object[])new Object[]{this.page + 1, pages});
            this.minecraft.field_71466_p.func_78276_b(text, this.panelX + 73 - this.minecraft.field_71466_p.func_78256_a(text) / 2, this.panelY + 141, 0xFFFFFF);
        }
        this.renderOverlay(mouseX, mouseY);
        GlStateManager.func_179126_j();
    }

    private void renderOverlay(int mouseX, int mouseY) {
        if (this.overlay.isEmpty()) {
            return;
        }
        int columns = this.overlay.size() <= 16 ? 4 : 5;
        this.nineSlice("recipe_book/overlay_recipe", this.overlayX, this.overlayY, Math.min(columns, this.overlay.size()) * 25 + 8, (this.overlay.size() + columns - 1) / columns * 25 + 8, 32, 32, 4);
        for (int index = 0; index < this.overlay.size(); ++index) {
            Entry entry = this.overlay.get(index);
            int left = this.overlayX + 4 + index % columns * 25;
            int top = this.overlayY + 5 + index / columns * 25;
            this.sprite("furnace_overlay" + (entry.craftable ? "" : "_disabled") + (this.within(mouseX, mouseY, left, top, 24, 24) ? "_highlighted" : ""), left, top, 24, 24);
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)((float)left + 12.0f), (float)((float)top + 12.0f), (float)0.0f);
            GlStateManager.func_179152_a((float)0.375f, (float)0.375f, (float)1.0f);
            RenderHelper.func_74520_c();
            this.minecraft.func_175599_af().func_180450_b(entry.input(this.ticks), -8, -8);
            RenderHelper.func_74518_a();
            GlStateManager.func_179097_i();
            GlStateManager.func_179121_F();
        }
    }

    private void showOverlay(Collection collection, int left, int top) {
        this.overlay.clear();
        for (boolean craftable : new boolean[]{true, false}) {
            for (Entry entry : collection.entries) {
                if (entry.craftable != craftable) continue;
                this.overlay.add(entry);
            }
        }
        int columns = this.overlay.size() <= 16 ? 4 : 5;
        int rows = (this.overlay.size() + columns - 1) / columns;
        int centerX = this.panelX + 73;
        int centerY = this.panelY + 13 + 83;
        this.overlayX = left;
        this.overlayY = top;
        int right = left + Math.min(this.overlay.size(), columns) * 25;
        if (right > centerX + 50) {
            this.overlayX -= (right - centerX - 50) / 25 * 25;
        }
        if (top + rows * 25 > centerY + 50) {
            this.overlayY -= (int)Math.ceil((double)(top + rows * 25 - centerY - 50) / 25.0) * 25;
        }
        if (this.overlayY < centerY - 100) {
            this.overlayY -= (int)Math.ceil((double)(this.overlayY - centerY + 100) / 25.0) * 25;
        }
    }

    private boolean hasCategory(int value) {
        for (Entry entry : this.recipes) {
            if (this.filtering && !entry.craftable || !this.furnace.isSmoking() && entry.category != value) continue;
            return true;
        }
        return false;
    }

    private List<Integer> tabs() {
        ArrayList<Integer> result = new ArrayList<Integer>();
        result.add(0);
        for (int value = 1; value < (this.furnace.isSmoking() ? 2 : 3); ++value) {
            if (!this.hasCategory(value)) continue;
            result.add(value);
        }
        return result;
    }

    public boolean click(int mouseX, int mouseY, int button, int buttonX, int buttonY) {
        Collection collection;
        if (this.open && !this.overlay.isEmpty()) {
            Entry selected = this.overlayHovered(mouseX, mouseY);
            if (button == 0 && selected != null) {
                this.select(selected);
            }
            this.overlay.clear();
            return true;
        }
        if (this.open && button == 1 && (collection = this.hovered(mouseX, mouseY)) != null && collection.entries.size() > 1) {
            int offset = this.visible.indexOf(collection) % 20;
            this.showOverlay(collection, this.panelX + 11 + offset % 5 * 25, this.panelY + 31 + offset / 5 * 25);
            this.playClick();
            return true;
        }
        if (button != 0) {
            return this.contains(mouseX, mouseY);
        }
        if (!this.hidesContainer() && this.within(mouseX, mouseY, buttonX, buttonY, 20, 18)) {
            this.open = !this.open;
            this.overlay.clear();
            this.playClick();
            this.search.func_146195_b(false);
            this.settings();
            return true;
        }
        if (!this.open) {
            return false;
        }
        this.search.func_146192_a(mouseX, mouseY, button);
        this.search.func_146195_b(this.within(mouseX, mouseY, this.panelX + 8, this.panelY + 13, 98, 14));
        if (this.search.func_146206_l()) {
            return true;
        }
        if (this.within(mouseX, mouseY, this.panelX + 110, this.panelY + 12, 26, 16)) {
            this.filtering = !this.filtering;
            this.playClick();
            this.refresh(true);
            this.settings();
            return true;
        }
        List<Integer> tabs = this.tabs();
        for (int tab = 0; tab < tabs.size(); ++tab) {
            int index = tabs.get(tab);
            if (!this.within(mouseX, mouseY, this.panelX - 32, this.panelY + 3 + tab * 27, 37, 27)) continue;
            this.category = index;
            this.playClick();
            this.refresh(true);
            return true;
        }
        if (this.page > 0 && this.within(mouseX, mouseY, this.panelX + 38, this.panelY + 137, 12, 17)) {
            --this.page;
            this.playClick();
            return true;
        }
        if ((this.page + 1) * 20 < this.visible.size() && this.within(mouseX, mouseY, this.panelX + 93, this.panelY + 137, 12, 17)) {
            ++this.page;
            this.playClick();
            return true;
        }
        Collection collection2 = this.hovered(mouseX, mouseY);
        if (collection2 != null) {
            this.select(collection2.current(this.ticks));
            return true;
        }
        return this.within(mouseX, mouseY, this.panelX - 30, this.panelY, 177, 166);
    }

    private void select(Entry entry) {
        this.playClick();
        NBTTagCompound request = this.request("select");
        request.func_74778_a("Recipe", entry.id);
        request.func_74757_a("Maximum", GuiScreen.func_146272_n());
        FFDNetwork.updateCookingBook(request);
        if (this.narrow) {
            this.open = false;
            this.settings();
        }
    }

    public boolean key(char character, int key) {
        if (!this.open) {
            return false;
        }
        if (key == 1 && !this.overlay.isEmpty()) {
            this.overlay.clear();
            return true;
        }
        if (key == 1 && this.narrow) {
            this.open = false;
            this.settings();
            return true;
        }
        if (this.minecraft.field_71474_y.field_74310_D.isActiveAndMatches(key) && !this.search.func_146206_l()) {
            this.search.func_146195_b(true);
            return true;
        }
        if (!this.search.func_146206_l()) {
            return false;
        }
        if (key == 1) {
            this.search.func_146195_b(false);
            return true;
        }
        if (this.search.func_146201_a(character, key)) {
            this.refresh(true);
        }
        return true;
    }

    public boolean contains(int mouseX, int mouseY) {
        return this.open && (!this.overlay.isEmpty() || this.within(mouseX, mouseY, this.panelX - 32, this.panelY, 179, 166));
    }

    private Collection hovered(int mouseX, int mouseY) {
        if (!this.open) {
            return null;
        }
        for (int offset = 0; offset < 20; ++offset) {
            int index = this.page * 20 + offset;
            if (index >= this.visible.size() || !this.within(mouseX, mouseY, this.panelX + 11 + offset % 5 * 25, this.panelY + 31 + offset / 5 * 25, 25, 25)) continue;
            return this.visible.get(index);
        }
        return null;
    }

    private Entry overlayHovered(int mouseX, int mouseY) {
        int columns = this.overlay.size() <= 16 ? 4 : 5;
        for (int index = 0; index < this.overlay.size(); ++index) {
            if (!this.within(mouseX, mouseY, this.overlayX + 4 + index % columns * 25, this.overlayY + 5 + index / columns * 25, 24, 24)) continue;
            return this.overlay.get(index);
        }
        return null;
    }

    public ItemStack tooltip(int mouseX, int mouseY, int guiLeft, int guiTop) {
        if (!this.overlay.isEmpty()) {
            return ItemStack.field_190927_a;
        }
        Collection collection = this.hovered(mouseX, mouseY);
        if (collection != null) {
            return collection.current(this.ticks).output(this.ticks / collection.entries.size());
        }
        if (this.hidesContainer()) {
            return ItemStack.field_190927_a;
        }
        Entry entry = this.ghostEntry();
        if (entry == null) {
            return ItemStack.field_190927_a;
        }
        if (this.within(mouseX, mouseY, guiLeft + 56, guiTop + 17, 16, 16)) {
            return entry.input(this.ticks);
        }
        if (this.within(mouseX, mouseY, guiLeft + 112, guiTop + 31, 24, 24)) {
            return entry.output(this.ticks);
        }
        if (this.furnace.func_70301_a(1).func_190926_b() && this.within(mouseX, mouseY, guiLeft + 56, guiTop + 53, 16, 16)) {
            return this.fuel();
        }
        return ItemStack.field_190927_a;
    }

    public String filterTooltip(int mouseX, int mouseY) {
        return this.open && this.overlay.isEmpty() && this.within(mouseX, mouseY, this.panelX + 110, this.panelY + 12, 26, 16) ? I18n.func_135052_a((String)(this.filtering ? "gui.recipebook.toggleRecipes.smeltable" : "gui.recipebook.toggleRecipes.all"), (Object[])new Object[0]) : "";
    }

    public boolean hasMoreRecipes(int mouseX, int mouseY) {
        Collection collection = this.overlay.isEmpty() ? this.hovered(mouseX, mouseY) : null;
        return collection != null && collection.entries.size() > 1;
    }

    private Entry ghostEntry() {
        for (Entry entry : this.recipes) {
            if (!entry.id.equals(this.ghost)) continue;
            return entry;
        }
        return null;
    }

    private ItemStack fuel() {
        if (this.fuels.isEmpty()) {
            NonNullList variants = NonNullList.func_191196_a();
            for (Item item : Item.field_150901_e) {
                item.func_150895_a(CreativeTabs.field_78027_g, variants);
            }
            for (ItemStack stack : variants) {
                if (TileEntityCookingFurnace.getFuelTime(stack) <= 0) continue;
                this.fuels.add(stack.func_77946_l());
            }
        }
        return this.fuels.isEmpty() ? ItemStack.field_190927_a : this.fuels.get(this.ticks / 30 % this.fuels.size());
    }

    public void renderGhost(int guiLeft, int guiTop) {
        Entry entry = this.ghostEntry();
        if (entry == null) {
            return;
        }
        this.ghostItem(entry.input(this.ticks), guiLeft + 56, guiTop + 17, false);
        this.ghostItem(entry.output(this.ticks), guiLeft + 116, guiTop + 35, true);
        if (this.furnace.func_70301_a(1).func_190926_b()) {
            this.ghostItem(this.fuel(), guiLeft + 56, guiTop + 53, false);
        }
    }

    private void ghostItem(ItemStack stack, int left, int top, boolean result) {
        GlStateManager.func_179097_i();
        CookingRecipeBook.func_73734_a((int)(left - (result ? 4 : 0)), (int)(top - (result ? 4 : 0)), (int)(left + (result ? 20 : 16)), (int)(top + (result ? 20 : 16)), (int)0x30FF0000);
        RenderHelper.func_74520_c();
        this.minecraft.func_175599_af().func_180450_b(stack, left, top);
        RenderHelper.func_74518_a();
        GlStateManager.func_179097_i();
        CookingRecipeBook.func_73734_a((int)left, (int)top, (int)(left + 16), (int)(top + 16), (int)0x30FFFFFF);
        GlStateManager.func_179126_j();
    }

    public void clearGhost() {
        if (!this.ghost.isEmpty()) {
            this.ghost = "";
            this.send("clear");
        }
    }

    private NBTTagCompound request(String action) {
        NBTTagCompound result = new NBTTagCompound();
        result.func_74768_a("Window", this.window);
        result.func_74778_a("Action", action);
        return result;
    }

    private void send(String action) {
        FFDNetwork.updateCookingBook(this.request(action));
    }

    private void settings() {
        NBTTagCompound result = this.request("settings");
        result.func_74757_a("Open", this.open);
        result.func_74757_a("Filter", this.filtering);
        FFDNetwork.updateCookingBook(result);
    }

    private void playClick() {
        this.minecraft.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a((SoundEvent)SoundEvents.field_187909_gi, (float)1.0f));
    }

    private static final class Collection {
        private final List<Entry> entries = new ArrayList<Entry>();

        private Collection() {
        }

        private Entry current(int ticks) {
            return this.entries.get(ticks / 30 % this.entries.size());
        }

        private boolean craftable() {
            for (Entry entry : this.entries) {
                if (!entry.craftable) continue;
                return true;
            }
            return false;
        }

        private boolean sameOutput() {
            ItemStack first = (ItemStack)this.entries.get(0).outputs.get(0);
            for (Entry entry : this.entries) {
                for (ItemStack output : entry.outputs) {
                    if (ItemStack.func_179545_c((ItemStack)first, (ItemStack)output) && ItemStack.func_77970_a((ItemStack)first, (ItemStack)output)) continue;
                    return false;
                }
            }
            return true;
        }
    }

    private static final class Entry {
        private final String id;
        private final String group;
        private final boolean craftable;
        private final int category;
        private final boolean highlight;
        private final List<ItemStack> inputs = new ArrayList<ItemStack>();
        private final List<ItemStack> outputs = new ArrayList<ItemStack>();

        private Entry(NBTTagCompound data) {
            this.id = data.func_74779_i("Id");
            this.group = data.func_74779_i("Group");
            this.craftable = data.func_74767_n("Craftable");
            this.category = data.func_74762_e("Category");
            this.highlight = data.func_74767_n("Highlight");
            NBTTagList variants = data.func_150295_c("Variants", 10);
            for (int index = 0; index < variants.func_74745_c(); ++index) {
                NBTTagCompound variant = variants.func_150305_b(index);
                this.inputs.add(new ItemStack(variant.func_74775_l("Input")));
                this.outputs.add(new ItemStack(variant.func_74775_l("Output")));
            }
        }

        private ItemStack input(int ticks) {
            return this.inputs.get(ticks / 30 % this.inputs.size());
        }

        private ItemStack output(int ticks) {
            return this.outputs.get(ticks / 30 % this.outputs.size());
        }
    }
}

