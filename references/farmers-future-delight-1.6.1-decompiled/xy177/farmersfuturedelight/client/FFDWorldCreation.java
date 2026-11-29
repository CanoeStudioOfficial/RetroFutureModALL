/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.audio.SoundHandler
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiCreateWorld
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.GuiTextField
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.world.EnumDifficulty
 *  net.minecraft.world.GameRules
 *  net.minecraft.world.WorldSettings
 *  net.minecraft.world.WorldType
 *  net.minecraft.world.storage.WorldInfo
 *  net.minecraftforge.client.event.GuiScreenEvent$ActionPerformedEvent$Post
 *  net.minecraftforge.client.event.GuiScreenEvent$ActionPerformedEvent$Pre
 *  net.minecraftforge.client.event.GuiScreenEvent$InitGuiEvent$Post
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.client;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiCreateWorld;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.GameRules;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldType;
import net.minecraft.world.storage.WorldInfo;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import xy177.farmersfuturedelight.client.FFDModernMenus;
import xy177.farmersfuturedelight.client.gui.FFDGuiGameRules;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.FFDPortingGameRules;
import xy177.farmersfuturedelight.core.FFDGameplayHooks;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class FFDWorldCreation {
    private static final int FIRST_TAB = 19810;
    private static final int DIFFICULTY = 19813;
    private static final int RULES = 19814;
    private static final Map<GuiCreateWorld, State> STATES = new WeakHashMap<GuiCreateWorld, State>();
    private static final ThreadLocal<State> CREATING = new ThreadLocal();
    private static final Method MORE = ObfuscationReflectionHelper.findMethod(GuiCreateWorld.class, (String)"func_146316_a", Void.TYPE, (Class[])new Class[]{Boolean.TYPE});

    private FFDWorldCreation() {
    }

    public static GameRules defaults() {
        GameRules rules = new GameRules();
        FFDGameplayHooks.ensureSleepingPercentageRule(rules);
        FFDGameplayHooks.ensurePortingGameRules(rules);
        FFDPortingGameRules.ensure(rules);
        return rules;
    }

    private static boolean enabled(GuiScreen screen) {
        return FFDConfig.modernCreateWorldScreen && screen.getClass() == GuiCreateWorld.class;
    }

    @SubscribeEvent(priority=EventPriority.LOW)
    public static void initialize(GuiScreenEvent.InitGuiEvent.Post event) {
        if (!FFDWorldCreation.enabled(event.getGui())) {
            return;
        }
        GuiCreateWorld screen = (GuiCreateWorld)event.getGui();
        State state = STATES.computeIfAbsent(screen, key -> new State());
        state.buttons = event.getButtonList();
        for (int i = 0; i < 3; ++i) {
            state.buttons.add(new TabButton(19810 + i, I18n.func_135052_a((String)("ffd.create.tab." + i), (Object[])new Object[0])));
        }
        state.buttons.add(new GuiButton(19813, 0, 0, 210, 20, ""));
        state.buttons.add(new GuiButton(19814, 0, 0, 210, 20, I18n.func_135052_a((String)"ffd.create.rules", (Object[])new Object[0])));
        FFDWorldCreation.layout(screen, state);
    }

    private static <T> T get(GuiCreateWorld screen, String name) {
        return (T)ObfuscationReflectionHelper.getPrivateValue(GuiCreateWorld.class, (Object)screen, (String)name);
    }

    private static void layout(GuiCreateWorld screen, State state) {
        try {
            MORE.invoke((Object)screen, state.tab != 0);
        }
        catch (ReflectiveOperationException ex) {
            throw new IllegalStateException(ex);
        }
        GuiTextField name = (GuiTextField)FFDWorldCreation.get(screen, "field_146333_g");
        GuiTextField seed = (GuiTextField)FFDWorldCreation.get(screen, "field_146335_h");
        int center = screen.field_146294_l / 2;
        int contentHeight = state.tab == 0 ? 117 : (state.tab == 1 ? 113 : 76);
        int first = 24 + (int)((float)(screen.field_146295_m - 33 - 24 - contentHeight) / 6.0f);
        int tabsWidth = Math.min(400, screen.field_146294_l) - 28;
        int tabWidth = (tabsWidth / 3 + 1) / 2 * 2;
        int tabsLeft = ((screen.field_146294_l - tabsWidth) / 2 + 1) / 2 * 2;
        name.field_146209_f = center - 104;
        name.field_146210_g = first + 13;
        name.field_146218_h = 208;
        name.func_146189_e(state.tab == 0);
        seed.field_146209_f = center - 154;
        seed.field_146210_g = first + 41;
        seed.field_146218_h = 308;
        seed.func_146189_e(state.tab == 1);
        boolean hardcore = (Boolean)FFDWorldCreation.get(screen, "field_146337_w");
        WorldType type = WorldType.field_77139_a[(Integer)FFDWorldCreation.get(screen, "field_146331_K")];
        for (GuiButton b : state.buttons) {
            if (b.field_146127_k >= 19810 && b.field_146127_k < 19813) {
                b.field_146128_h = tabsLeft + (b.field_146127_k - 19810) * tabWidth;
                b.field_146120_f = tabWidth;
                ((TabButton)b).selected = b.field_146127_k - 19810 == state.tab;
                b.field_146124_l = true;
                continue;
            }
            if (b.field_146127_k > 8 && b.field_146127_k != 19813 && b.field_146127_k != 19814) continue;
            if (b.field_146127_k == 0 || b.field_146127_k == 1) {
                b.field_146128_h = (screen.field_146294_l - 308) / 2 + (b.field_146127_k == 0 ? 0 : 158);
                b.field_146129_i = screen.field_146295_m - 27;
                continue;
            }
            b.field_146125_m = false;
            if (state.tab == 0 && (b.field_146127_k == 2 || b.field_146127_k == 6 || b.field_146127_k == 19813)) {
                b.field_146125_m = true;
                b.field_146128_h = center - 105;
                b.field_146120_f = 210;
                b.field_146129_i = first + (b.field_146127_k == 2 ? 41 : (b.field_146127_k == 19813 ? 69 : 97));
                if (b.field_146127_k == 19813) {
                    b.field_146124_l = !hardcore;
                    b.field_146126_j = I18n.func_135052_a((String)"options.difficulty", (Object[])new Object[0]) + ": " + I18n.func_135052_a((String)(hardcore ? EnumDifficulty.HARD : state.difficulty).func_151526_b(), (Object[])new Object[0]);
                }
                if (b.field_146127_k != 6) continue;
                b.field_146124_l = !hardcore && type != WorldType.field_180272_g;
                b.field_146126_j = I18n.func_135052_a((String)"ffd.create.allow_commands", (Object[])new Object[0]) + ": " + I18n.func_135052_a((String)((Boolean)FFDWorldCreation.get(screen, "field_146340_t") != false && !hardcore ? "options.on" : "options.off"), (Object[])new Object[0]);
                continue;
            }
            if (state.tab == 1 && (b.field_146127_k == 4 || b.field_146127_k == 5 || b.field_146127_k == 7 || b.field_146127_k == 8)) {
                b.field_146125_m = true;
                if (b.field_146127_k == 4 && type == WorldType.field_180271_f) {
                    b.field_146125_m = false;
                }
                b.field_146128_h = center + (b.field_146127_k == 8 ? 5 : (b.field_146127_k == 4 || b.field_146127_k == 7 ? 111 : -155));
                int n = b.field_146120_f = b.field_146127_k == 4 || b.field_146127_k == 7 ? 44 : 150;
                b.field_146129_i = first + (b.field_146127_k == 4 ? 69 : (b.field_146127_k == 7 ? 93 : 0));
                if (b.field_146127_k == 8) {
                    boolean bl = b.field_146124_l = type.isCustomizable() && type != WorldType.field_180272_g;
                }
                if (b.field_146127_k == 4) {
                    boolean bl = b.field_146124_l = type != WorldType.field_180272_g;
                }
                if (b.field_146127_k != 7) continue;
                b.field_146124_l = !hardcore && type != WorldType.field_180272_g;
                continue;
            }
            if (state.tab != 2 || b.field_146127_k != 19814) continue;
            b.field_146125_m = true;
            b.field_146128_h = center - 105;
            b.field_146120_f = 210;
            b.field_146129_i = first;
        }
    }

    @SubscribeEvent(priority=EventPriority.HIGH)
    public static void action(GuiScreenEvent.ActionPerformedEvent.Pre event) {
        if (!FFDWorldCreation.enabled(event.getGui()) || !event.getButton().field_146124_l) {
            return;
        }
        GuiCreateWorld screen = (GuiCreateWorld)event.getGui();
        State state = STATES.get(screen);
        if (state == null) {
            return;
        }
        int id = event.getButton().field_146127_k;
        if (id >= 19810 && id < 19813) {
            event.setCanceled(true);
            if (state.tab == id - 19810) {
                return;
            }
            state.tab = id - 19810;
            ((GuiTextField)FFDWorldCreation.get(screen, "field_146333_g")).func_146195_b(state.tab == 0);
            ((GuiTextField)FFDWorldCreation.get(screen, "field_146335_h")).func_146195_b(state.tab == 1);
            FFDWorldCreation.layout(screen, state);
        } else if (id == 19813) {
            event.setCanceled(true);
            state.difficulty = EnumDifficulty.func_151523_a((int)(state.difficulty.func_151525_a() + 1));
            FFDWorldCreation.layout(screen, state);
        } else if (id == 19814) {
            event.setCanceled(true);
            Minecraft.func_71410_x().func_147108_a((GuiScreen)new FFDGuiGameRules((GuiScreen)screen, state.rules));
        }
    }

    @SubscribeEvent
    public static void afterAction(GuiScreenEvent.ActionPerformedEvent.Post event) {
        if (FFDWorldCreation.enabled(event.getGui()) && STATES.containsKey(event.getGui())) {
            FFDWorldCreation.layout((GuiCreateWorld)event.getGui(), STATES.get(event.getGui()));
        }
    }

    public static boolean draw(GuiCreateWorld screen, int mouseX, int mouseY, float partialTicks) {
        if (!FFDWorldCreation.enabled((GuiScreen)screen)) {
            return false;
        }
        State state = STATES.get(screen);
        if (state == null) {
            return false;
        }
        screen.func_146276_q_();
        FFDWorldCreation.tile("tab_header_background", 0, 0, screen.field_146294_l, 24, 16, 16);
        FFDWorldCreation.tile("footer_separator", 0, screen.field_146295_m - 35, screen.field_146294_l, 2, 32, 2);
        GuiButton firstTab = null;
        GuiButton lastTab = null;
        for (GuiButton b : state.buttons) {
            if (!(b instanceof TabButton)) continue;
            if (firstTab == null) {
                firstTab = b;
            }
            lastTab = b;
        }
        if (firstTab != null) {
            FFDWorldCreation.tile("header_separator", 0, 22, firstTab.field_146128_h, 2, 32, 2);
            FFDWorldCreation.tile("header_separator", lastTab.field_146128_h + lastTab.field_146120_f, 22, screen.field_146294_l - lastTab.field_146128_h - lastTab.field_146120_f, 2, 32, 2);
        }
        GuiTextField input = (GuiTextField)FFDWorldCreation.get(screen, state.tab == 0 ? "field_146333_g" : "field_146335_h");
        FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        if (state.tab != 2) {
            font.func_175063_a(I18n.func_135052_a((String)(state.tab == 0 ? "selectWorld.enterName" : "selectWorld.enterSeed"), (Object[])new Object[0]), (float)input.field_146209_f, (float)(input.field_146210_g - 13), 0xFFFFFF);
            FFDWorldCreation.drawInput(input);
        }
        for (GuiButton b : state.buttons) {
            if (b.getClass() != GuiButton.class || b.field_146127_k > 8 && b.field_146127_k != 19813 && b.field_146127_k != 19814) {
                b.func_191745_a(Minecraft.func_71410_x(), mouseX, mouseY, partialTicks);
                continue;
            }
            if (!b.field_146125_m) continue;
            String text = b.field_146126_j;
            if (state.tab == 1 && (b.field_146127_k == 4 || b.field_146127_k == 7)) {
                font.func_175063_a(I18n.func_135052_a((String)(b.field_146127_k == 4 ? "ffd.create.structures" : "ffd.create.bonus_chest"), (Object[])new Object[0]), (float)(screen.field_146294_l / 2 - 155), (float)(b.field_146129_i + 6), b.field_146124_l ? 0xFFFFFF : 0xA0A0A0);
                boolean on = b.field_146127_k == 4 ? (Boolean)FFDWorldCreation.get(screen, "field_146341_s") : (Boolean)FFDWorldCreation.get(screen, "field_146338_v") != false && (Boolean)FFDWorldCreation.get(screen, "field_146337_w") == false;
                text = I18n.func_135052_a((String)(on ? "options.on" : "options.off"), (Object[])new Object[0]);
            }
            FFDWorldCreation.drawButton(b, text, mouseX, mouseY);
        }
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void drawInput(GuiTextField input) {
        if (!input.func_146176_q()) {
            return;
        }
        FFDWorldCreation.widget(input.func_146206_l() ? "text_field_highlighted" : "text_field", input.field_146209_f, input.field_146210_g, input.field_146218_h, input.field_146219_i, 200, 20, 1, 1, 1, 1);
        int x = input.field_146209_f;
        int y = input.field_146210_g;
        int width = input.field_146218_h;
        boolean background = input.func_146181_i();
        try {
            input.func_146185_a(false);
            input.field_146209_f += 4;
            input.field_146210_g += (input.field_146219_i - 8) / 2;
            input.field_146218_h -= 8;
            input.func_146194_f();
        }
        finally {
            input.field_146209_f = x;
            input.field_146210_g = y;
            input.field_146218_h = width;
            input.func_146185_a(background);
        }
    }

    private static void tile(String texture, int x, int y, int width, int height, int tileWidth, int tileHeight) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y, (float)0.0f);
        FFDModernMenus.tile(texture, 0, 0, width, height, tileWidth, tileHeight);
        GlStateManager.func_179121_F();
    }

    private static void drawButton(GuiButton button, String text, int mouseX, int mouseY) {
        boolean hover;
        boolean bl = hover = mouseX >= button.field_146128_h && mouseX < button.field_146128_h + button.field_146120_f && mouseY >= button.field_146129_i && mouseY < button.field_146129_i + button.field_146121_g;
        String texture = !button.field_146124_l ? "button_disabled" : (hover ? "button_highlighted" : "button");
        int border = button.field_146124_l ? 3 : 1;
        FFDWorldCreation.widget(texture, button.field_146128_h, button.field_146129_i, button.field_146120_f, button.field_146121_g, 200, 20, border, border, border, border);
        button.func_73732_a(Minecraft.func_71410_x().field_71466_p, text, button.field_146128_h + button.field_146120_f / 2, button.field_146129_i + (button.field_146121_g - 8) / 2, button.field_146124_l ? 0xFFFFFF : 0xA0A0A0);
    }

    private static void widget(String texture, int x, int y, int width, int height, int sourceWidth, int sourceHeight, int left, int top, int right, int bottom) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(new ResourceLocation("farmers_future_delight", "textures/gui/create_world/" + texture + ".png"));
        GlStateManager.func_179147_l();
        GlStateManager.func_179120_a((int)770, (int)771, (int)1, (int)0);
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        int[] xs = new int[]{x, x + left, x + width - right, x + width};
        int[] ys = new int[]{y, y + top, y + height - bottom, y + height};
        int[] us = new int[]{0, left, sourceWidth - right, sourceWidth};
        int[] vs = new int[]{0, top, sourceHeight - bottom, sourceHeight};
        for (int row = 0; row < 3; ++row) {
            for (int column = 0; column < 3; ++column) {
                int tileWidth = us[column + 1] - us[column];
                int tileHeight = vs[row + 1] - vs[row];
                if (tileWidth <= 0 || tileHeight <= 0) continue;
                for (int dy = ys[row]; dy < ys[row + 1]; dy += tileHeight) {
                    for (int dx = xs[column]; dx < xs[column + 1]; dx += tileWidth) {
                        int w = Math.min(tileWidth, xs[column + 1] - dx);
                        int h = Math.min(tileHeight, ys[row + 1] - dy);
                        Gui.func_152125_a((int)dx, (int)dy, (float)us[column], (float)vs[row], (int)w, (int)h, (int)w, (int)h, (float)sourceWidth, (float)sourceHeight);
                    }
                }
            }
        }
        GlStateManager.func_179084_k();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void launch(Minecraft mc, String folder, String name, WorldSettings settings, GuiCreateWorld screen) {
        State state = STATES.get(screen);
        if (state != null && FFDWorldCreation.enabled((GuiScreen)screen)) {
            CREATING.set(state);
        }
        try {
            mc.func_71371_a(folder, name, settings);
        }
        finally {
            CREATING.remove();
        }
    }

    public static WorldInfo prepare(WorldInfo info) {
        State state = CREATING.get();
        if (state != null) {
            info.func_82574_x().func_82768_a(state.rules.func_82770_a());
            info.func_176144_a(info.func_76093_s() ? EnumDifficulty.HARD : state.difficulty);
        }
        return info;
    }

    public static void recreate(GuiCreateWorld screen, WorldInfo original) {
        if (!FFDWorldCreation.enabled((GuiScreen)screen)) {
            return;
        }
        State state = STATES.computeIfAbsent(screen, key -> new State());
        state.rules.func_82768_a(original.func_82574_x().func_82770_a());
        if (original.func_176130_y() != null) {
            state.difficulty = original.func_176130_y();
        }
    }

    private static final class TabButton
    extends GuiButton {
        boolean selected;

        TabButton(int id, String text) {
            super(id, 0, 0, 124, 24, text);
        }

        public void func_191745_a(Minecraft mc, int mouseX, int mouseY, float partialTicks) {
            if (!this.field_146125_m) {
                return;
            }
            boolean bl = this.field_146123_n = mouseX >= this.field_146128_h && mouseX < this.field_146128_h + this.field_146120_f && mouseY >= this.field_146129_i && mouseY < this.field_146129_i + this.field_146121_g;
            FFDWorldCreation.widget(this.selected ? (this.field_146123_n ? "tab_selected_highlighted" : "tab_selected") : (this.field_146123_n ? "tab_highlighted" : "tab"), this.field_146128_h, this.field_146129_i, this.field_146120_f, this.field_146121_g, 130, 24, 2, 2, 2, 0);
            if (this.selected) {
                FFDWorldCreation.tile("menu_background", this.field_146128_h + 2, this.field_146129_i + 2, this.field_146120_f - 4, this.field_146121_g - 2, 32, 32);
                int lineWidth = Math.min(mc.field_71466_p.func_78256_a(this.field_146126_j), this.field_146120_f - 4);
                int lineX = this.field_146128_h + (this.field_146120_f - lineWidth) / 2;
                Gui.func_73734_a((int)lineX, (int)(this.field_146129_i + this.field_146121_g - 2), (int)(lineX + lineWidth), (int)(this.field_146129_i + this.field_146121_g - 1), (int)-1);
            }
            this.func_73732_a(mc.field_71466_p, this.field_146126_j, this.field_146128_h + this.field_146120_f / 2, this.field_146129_i + (this.selected ? 0 : 3) + (this.field_146121_g - (this.selected ? 0 : 3) - 9) / 2, 0xFFFFFF);
        }

        public void func_146113_a(SoundHandler soundHandler) {
        }
    }

    private static final class State {
        int tab;
        EnumDifficulty difficulty = EnumDifficulty.NORMAL;
        final GameRules rules = FFDWorldCreation.defaults();
        List<GuiButton> buttons;

        private State() {
        }
    }
}

