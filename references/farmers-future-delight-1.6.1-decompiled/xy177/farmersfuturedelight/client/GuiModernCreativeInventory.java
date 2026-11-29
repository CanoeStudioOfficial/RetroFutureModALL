/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.inventory.GuiContainerCreative
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.creativetab.CreativeTabs
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.ItemStack
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 */
package xy177.farmersfuturedelight.client;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import xy177.farmersfuturedelight.client.FFDCreativeInventory;

public final class GuiModernCreativeInventory
extends GuiContainerCreative {
    private static final Field PAGE = ObfuscationReflectionHelper.findField(GuiContainerCreative.class, (String)"tabPage");
    private static final Field PAGES = ObfuscationReflectionHelper.findField(GuiContainerCreative.class, (String)"maxPages");
    private static final Field SELECTED = ObfuscationReflectionHelper.findField(GuiContainerCreative.class, (String)"field_147058_w");
    private static final Method SELECT_TAB = ObfuscationReflectionHelper.findMethod(GuiContainerCreative.class, (String)"func_147050_b", Void.TYPE, (Class[])new Class[]{CreativeTabs.class});
    private long layoutGeneration = -1L;
    private CreativeTabs selectedTabSnapshot;

    public GuiModernCreativeInventory(EntityPlayer player) {
        super(player);
    }

    public static void restoreSelection(CreativeTabs[] previousTabs) {
        try {
            int selected = SELECTED.getInt(null);
            CreativeTabs tab = selected >= 0 && selected < previousTabs.length ? previousTabs[selected] : null;
            SELECTED.setInt(null, tab == null ? -1 : tab.func_78021_a());
        }
        catch (IllegalAccessException exception) {
            throw new IllegalStateException("Unable to preserve creative inventory selection", exception);
        }
    }

    public void func_73866_w_() {
        try {
            PAGE.setInt(null, Math.max(0, Math.min(this.page(), FFDCreativeInventory.maxPage())));
            if (!this.selectedTabVisible()) {
                SELECTED.setInt(null, FFDCreativeInventory.firstTab(this.page()).func_78021_a());
            }
        }
        catch (IllegalAccessException exception) {
            throw new IllegalStateException("Unable to restore creative inventory selection", exception);
        }
        super.func_73866_w_();
        this.selectedTabSnapshot = this.selectedTab();
        this.synchronizeLayout();
    }

    public void func_73876_c() {
        if (this.layoutGeneration != FFDCreativeInventory.tabSnapshotGeneration()) {
            this.synchronizeLayout();
        }
        super.func_73876_c();
        this.selectedTabSnapshot = this.selectedTab();
    }

    public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
        if (this.layoutGeneration != FFDCreativeInventory.tabSnapshotGeneration()) {
            this.synchronizeLayout();
        }
        super.func_73863_a(mouseX, mouseY, partialTicks);
    }

    private CreativeTabs selectedTab() {
        int selected = this.func_147056_g();
        return selected >= 0 && selected < CreativeTabs.field_78032_a.length ? CreativeTabs.field_78032_a[selected] : null;
    }

    private boolean selectedTabVisible() {
        return FFDCreativeInventory.pageOf(this.selectedTab()) >= 0;
    }

    private void synchronizeLayout() {
        try {
            int pages = FFDCreativeInventory.maxPage();
            PAGES.setInt((Object)this, pages);
            PAGE.setInt(null, Math.max(0, Math.min(this.page(), pages)));
            if (!this.selectedTabVisible()) {
                SELECT_TAB.invoke((Object)this, FFDCreativeInventory.firstTab(this.page()));
            } else if (this.selectedTabSnapshot != this.selectedTab()) {
                SELECT_TAB.invoke((Object)this, this.selectedTab());
            }
            this.selectedTabSnapshot = this.selectedTab();
            this.field_146292_n.removeIf(button -> button.field_146127_k == 101 || button.field_146127_k == 102);
            if (pages > 0) {
                this.field_146292_n.add(new GuiButton(101, this.field_147003_i, this.field_147009_r - 50, 20, 20, "<"));
                this.field_146292_n.add(new GuiButton(102, this.field_147003_i + this.field_146999_f - 20, this.field_147009_r - 50, 20, 20, ">"));
            }
            this.layoutGeneration = FFDCreativeInventory.tabSnapshotGeneration();
        }
        catch (IllegalAccessException | InvocationTargetException exception) {
            throw new IllegalStateException("Unable to synchronize creative inventory pages", exception);
        }
    }

    protected void func_146284_a(GuiButton button) throws IOException {
        if (this.layoutGeneration != FFDCreativeInventory.tabSnapshotGeneration()) {
            this.synchronizeLayout();
        }
        super.func_146284_a(button);
    }

    private int page() {
        try {
            return PAGE.getInt(null);
        }
        catch (IllegalAccessException exception) {
            throw new IllegalStateException("Unable to read creative inventory page", exception);
        }
    }

    public static int column(CreativeTabs tab) {
        if (!FFDCreativeInventory.modern() && FFDCreativeInventory.pageOf(tab) == 0) {
            return tab.func_78020_k();
        }
        int index = FFDCreativeInventory.modernIndex(tab);
        if (index >= 0) {
            return index < 5 ? index : index - 5;
        }
        if (tab == CreativeTabs.field_192395_m) {
            return 5;
        }
        if (tab == CreativeTabs.field_78027_g || tab == CreativeTabs.field_78036_m) {
            return 6;
        }
        int extra = FFDCreativeInventory.extraIndex(tab);
        return extra < 0 ? -1 : extra % 5;
    }

    public static boolean top(CreativeTabs tab) {
        if (!FFDCreativeInventory.modern() && FFDCreativeInventory.pageOf(tab) == 0) {
            return tab.func_78023_l();
        }
        int index = FFDCreativeInventory.modernIndex(tab);
        if (index >= 0) {
            return index < 5;
        }
        if (tab == CreativeTabs.field_192395_m || tab == CreativeTabs.field_78027_g) {
            return true;
        }
        if (tab == CreativeTabs.field_78036_m) {
            return false;
        }
        int extra = FFDCreativeInventory.extraIndex(tab);
        return extra >= 0 && extra % 10 < 5;
    }

    private boolean visible(CreativeTabs tab) {
        return FFDCreativeInventory.pageOf(tab) >= 0 && (tab == CreativeTabs.field_78027_g || tab == CreativeTabs.field_78036_m || FFDCreativeInventory.pageOf(tab) == this.page());
    }

    private int tabX(CreativeTabs tab) {
        int column = GuiModernCreativeInventory.column(tab);
        if (!FFDCreativeInventory.modern()) {
            return tab.func_192394_m() ? this.field_146999_f - 28 * (6 - column) + 2 : column * 29;
        }
        return column >= 5 ? this.field_146999_f - 27 * (7 - column) + 1 : column * 27;
    }

    protected boolean func_147049_a(CreativeTabs tab, int mouseX, int mouseY) {
        int y;
        if (!this.visible(tab)) {
            return false;
        }
        int x = this.tabX(tab);
        int n = y = GuiModernCreativeInventory.top(tab) ? -32 : this.field_147000_g;
        return mouseX >= x && mouseX <= x + (FFDCreativeInventory.modern() ? 26 : 28) && mouseY >= y && mouseY <= y + 32;
    }

    protected boolean func_147052_b(CreativeTabs tab, int mouseX, int mouseY) {
        int y;
        if (!this.visible(tab)) {
            return false;
        }
        int x = this.tabX(tab);
        if (!this.func_146978_c(x + 3, (y = GuiModernCreativeInventory.top(tab) ? -32 : this.field_147000_g) + 3, FFDCreativeInventory.modern() ? 21 : 23, 27, mouseX, mouseY)) {
            return false;
        }
        this.func_146279_a(I18n.func_135052_a((String)tab.func_78024_c(), (Object[])new Object[0]), mouseX, mouseY);
        return true;
    }

    protected void func_147051_a(CreativeTabs tab) {
        if (!this.visible(tab)) {
            return;
        }
        boolean selected = tab.func_78021_a() == this.func_147056_g();
        boolean top = GuiModernCreativeInventory.top(tab);
        int column = GuiModernCreativeInventory.column(tab);
        boolean modern = FFDCreativeInventory.modern();
        int x = this.field_147003_i + this.tabX(tab) - (!modern && tab.func_192394_m() ? 2 : 0);
        int y = this.field_147009_r + (top ? -28 : this.field_147000_g - 4);
        int textureX = (modern ? (column == 0 ? 0 : (column == 6 ? 5 : 1)) : column) * 28;
        int textureY = (selected ? 32 : 0) + (top ? 0 : 64);
        GlStateManager.func_179140_f();
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GlStateManager.func_179147_l();
        GuiModernCreativeInventory.func_152125_a((int)x, (int)y, (float)textureX, (float)textureY, (int)28, (int)32, (int)(modern ? 26 : 28), (int)32, (float)256.0f, (float)256.0f);
        this.field_73735_i = 100.0f;
        this.field_146296_j.field_77023_b = 100.0f;
        GlStateManager.func_179145_e();
        GlStateManager.func_179091_B();
        ItemStack icon = tab.func_151244_d();
        this.field_146296_j.func_180450_b(icon, x + (modern ? 5 : 6), y + (top ? 9 : 7));
        this.field_146296_j.func_175030_a(this.field_146289_q, icon, x + (modern ? 5 : 6), y + (top ? 9 : 7));
        GlStateManager.func_179140_f();
        this.field_146296_j.field_77023_b = 0.0f;
        this.field_73735_i = 0.0f;
    }
}

