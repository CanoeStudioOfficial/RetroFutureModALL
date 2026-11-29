/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.gui.GuiButton
 *  net.minecraft.client.gui.GuiListWorldSelectionEntry
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.GuiTextField
 *  net.minecraft.client.gui.GuiVideoSettings
 *  net.minecraft.client.gui.GuiWorldSelection
 *  net.minecraft.client.gui.GuiYesNo
 *  net.minecraft.client.gui.recipebook.GuiRecipeBook
 *  net.minecraft.client.model.ModelBiped
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.client.model.ModelShield
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.GlStateManager$DestFactor
 *  net.minecraft.client.renderer.GlStateManager$SourceFactor
 *  net.minecraft.client.renderer.RenderGlobal
 *  net.minecraft.client.renderer.block.model.BakedQuad
 *  net.minecraft.client.renderer.block.model.IBakedModel
 *  net.minecraft.client.renderer.block.model.ModelResourceLocation
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.inventory.ClickType
 *  net.minecraft.inventory.Slot
 *  net.minecraft.item.ItemStack
 *  net.minecraft.item.crafting.IRecipe
 *  net.minecraft.nbt.CompressedStreamTools
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumHandSide
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.RayTraceResult$Type
 *  net.minecraft.world.storage.WorldSummary
 *  net.minecraftforge.client.GuiIngameForge
 *  net.minecraftforge.client.event.DrawBlockHighlightEvent
 *  net.minecraftforge.client.event.GuiScreenEvent$ActionPerformedEvent$Pre
 *  net.minecraftforge.client.event.GuiScreenEvent$InitGuiEvent$Post
 *  net.minecraftforge.client.event.GuiScreenEvent$KeyboardInputEvent$Pre
 *  net.minecraftforge.client.event.GuiScreenEvent$MouseInputEvent$Pre
 *  net.minecraftforge.client.event.ModelBakeEvent
 *  net.minecraftforge.client.event.MouseEvent
 *  net.minecraftforge.client.event.RenderGameOverlayEvent$ElementType
 *  net.minecraftforge.client.event.RenderGameOverlayEvent$Pre
 *  net.minecraftforge.client.event.RenderTooltipEvent$Color
 *  net.minecraftforge.client.model.BakedModelWrapper
 *  net.minecraftforge.common.config.Configuration
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.InputEvent$KeyInputEvent
 *  net.minecraftforge.fml.relauncher.Side
 *  org.apache.logging.log4j.LogManager
 *  org.lwjgl.opengl.Display
 */
package xy177.farmersfuturedelight.client;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiListWorldSelectionEntry;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.GuiVideoSettings;
import net.minecraft.client.gui.GuiWorldSelection;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.recipebook.GuiRecipeBook;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelShield;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.storage.WorldSummary;
import net.minecraftforge.client.GuiIngameForge;
import net.minecraftforge.client.event.DrawBlockHighlightEvent;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.client.event.MouseEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.client.event.RenderTooltipEvent;
import net.minecraftforge.client.model.BakedModelWrapper;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.relauncher.Side;
import org.apache.logging.log4j.LogManager;
import org.lwjgl.opengl.Display;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

@Mod.EventBusSubscriber(value={Side.CLIENT}, modid="farmers_future_delight")
public final class FFDBraveryClient {
    private static final String TEXT = "ffd.options.bravery.";
    private static final int OPTIONS_BUTTON = 61102;
    private static final long MINUTE = 60000000000L;
    private static final ResourceLocation GLINT = new ResourceLocation("textures/misc/enchanted_item_glint.png");
    private static long lastInput = System.nanoTime();
    private static Configuration options;
    private static boolean showSplash;
    private static boolean outline;
    private static boolean highContrast;
    private static boolean idleLimit;
    private static EntityPlayer dropPlayer;
    private static int dropTime;
    private static int dropCharge;
    private static GuiRecipeBook recipeBook;
    private static IRecipe lastRecipe;
    private static EntityPlayer airPlayer;
    private static int lastBubbleCount;

    private FFDBraveryClient() {
    }

    private static void loadOptions() {
        if (options != null) {
            return;
        }
        options = new Configuration(new File(Minecraft.func_71410_x().field_71412_D, "config/ffd-client.cfg"));
        options.load();
        showSplash = options.get("accessibility", "showSplash", true).getBoolean();
        outline = options.get("accessibility", "visibleBlockOutline", false).getBoolean();
        highContrast = options.get("accessibility", "highContrastTooltips", false).getBoolean();
        idleLimit = options.get("video", "limitWhileIdle", true).getBoolean();
        if (options.hasChanged()) {
            options.save();
        }
    }

    public static String splash(String text) {
        FFDBraveryClient.loadOptions();
        return showSplash ? text : "";
    }

    public static boolean highContrast() {
        FFDBraveryClient.loadOptions();
        return highContrast;
    }

    public static int limitFramerate(int configured) {
        if (!Display.isCreated()) {
            return configured;
        }
        FFDBraveryClient.loadOptions();
        if (!Display.isVisible()) {
            return Math.min(configured, 10);
        }
        if (!idleLimit) {
            return configured;
        }
        long elapsed = System.nanoTime() - lastInput;
        if (elapsed >= 600000000000L) {
            return Math.min(configured, 10);
        }
        return elapsed >= 60000000000L ? Math.min(configured, 30) : configured;
    }

    @SubscribeEvent
    public static void keyboard(InputEvent.KeyInputEvent event) {
        lastInput = System.nanoTime();
    }

    @SubscribeEvent
    public static void mouse(MouseEvent event) {
        lastInput = System.nanoTime();
    }

    @SubscribeEvent
    public static void guiKeyboard(GuiScreenEvent.KeyboardInputEvent.Pre event) {
        lastInput = System.nanoTime();
    }

    @SubscribeEvent
    public static void guiMouse(GuiScreenEvent.MouseInputEvent.Pre event) {
        lastInput = System.nanoTime();
    }

    @SubscribeEvent
    public static void videoOptions(GuiScreenEvent.InitGuiEvent.Post event) {
        if (!(event.getGui() instanceof GuiVideoSettings)) {
            return;
        }
        int middle = event.getGui().field_146294_l / 2;
        for (GuiButton button : event.getButtonList()) {
            if (button.field_146127_k != 200) continue;
            button.field_146128_h = middle + 2;
            button.func_175211_a(96);
            event.getButtonList().add(new GuiButton(61102, middle - 98, button.field_146129_i, 96, button.field_146121_g, I18n.func_135052_a((String)"ffd.options.bravery.button", (Object[])new Object[0])));
            return;
        }
    }

    @SubscribeEvent
    public static void openOptions(GuiScreenEvent.ActionPerformedEvent.Pre event) {
        if (!(event.getGui() instanceof GuiVideoSettings) || event.getButton().field_146127_k != 61102) {
            return;
        }
        event.setCanceled(true);
        Minecraft.func_71410_x().func_147108_a((GuiScreen)new DisplayOptions(event.getGui()));
    }

    @SubscribeEvent
    public static void tooltip(RenderTooltipEvent.Color event) {
        if (!FFDBraveryClient.highContrast()) {
            return;
        }
        event.setBackground(-15723756);
        event.setBorderStart(-2363932);
        event.setBorderEnd(-6507095);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void blockOutline(DrawBlockHighlightEvent event) {
        FFDBraveryClient.loadOptions();
        RayTraceResult target = event.getTarget();
        if (!outline || target == null || target.field_72313_a != RayTraceResult.Type.BLOCK) {
            return;
        }
        EntityPlayer player = event.getPlayer();
        BlockPos pos = target.func_178782_a();
        IBlockState state = player.field_70170_p.func_180495_p(pos);
        if (state.func_185904_a() == Material.field_151579_a || !player.field_70170_p.func_175723_af().func_177746_a(pos)) {
            return;
        }
        float time = event.getPartialTicks();
        AxisAlignedBB box = state.func_185918_c(player.field_70170_p, pos).func_186662_g(0.002).func_72317_d(-FFDBraveryClient.interpolate(player.field_70142_S, player.field_70165_t, time), -FFDBraveryClient.interpolate(player.field_70137_T, player.field_70163_u, time), -FFDBraveryClient.interpolate(player.field_70136_U, player.field_70161_v, time));
        GlStateManager.func_179090_x();
        GlStateManager.func_179132_a((boolean)false);
        GlStateManager.func_187441_d((float)5.0f);
        RenderGlobal.func_189697_a((AxisAlignedBB)box, (float)0.03f, (float)0.03f, (float)0.03f, (float)1.0f);
        GlStateManager.func_187441_d((float)2.0f);
        RenderGlobal.func_189697_a((AxisAlignedBB)box, (float)0.96f, (float)0.94f, (float)0.77f, (float)1.0f);
        GlStateManager.func_187441_d((float)1.0f);
        GlStateManager.func_179132_a((boolean)true);
        GlStateManager.func_179098_w();
        event.setCanceled(true);
    }

    private static double interpolate(double from, double to, float fraction) {
        return from + (to - from) * (double)fraction;
    }

    @SubscribeEvent
    public static void breath(RenderGameOverlayEvent.Pre event) {
        if (event.getType() != RenderGameOverlayEvent.ElementType.AIR) {
            return;
        }
        Entity view = Minecraft.func_71410_x().func_175606_aa();
        if (!(view instanceof EntityPlayer)) {
            return;
        }
        EntityPlayer player = (EntityPlayer)view;
        if (airPlayer != player || !player.func_70055_a(Material.field_151586_h) && player.func_70086_ai() >= 300) {
            airPlayer = player;
            lastBubbleCount = 10;
        }
        if (!player.func_70055_a(Material.field_151586_h) && player.func_70086_ai() >= 300) {
            return;
        }
        event.setCanceled(true);
        int air = player.func_70086_ai();
        int full = MathHelper.func_76125_a((int)MathHelper.func_76143_f((double)((double)air / 30.0)), (int)0, (int)10);
        if (full < lastBubbleCount) {
            player.func_184185_a(FFDSounds.AIR_BUBBLE_POP, 0.55f, 1.0f);
        }
        lastBubbleCount = full;
        int right = event.getResolution().func_78326_a() / 2 + 90;
        int top = event.getResolution().func_78328_b() - GuiIngameForge.right_height;
        for (int index = 0; index < 10; ++index) {
            int y = air <= 0 ? top + (int)Math.round(Math.sin((double)(player.field_70173_aa - index) * 1.2)) : top;
            int x = right - index * 8 - 7;
            int rim = index < full ? -7938842 : -11374209;
            Gui.func_73734_a((int)(x + 2), (int)y, (int)(x + 5), (int)(y + 1), (int)rim);
            Gui.func_73734_a((int)(x + 2), (int)(y + 6), (int)(x + 5), (int)(y + 7), (int)rim);
            Gui.func_73734_a((int)x, (int)(y + 2), (int)(x + 2), (int)(y + 5), (int)rim);
            Gui.func_73734_a((int)(x + 5), (int)(y + 2), (int)(x + 7), (int)(y + 5), (int)rim);
            if (index >= full) continue;
            Gui.func_73734_a((int)(x + 2), (int)(y + 1), (int)(x + 5), (int)(y + 6), (int)-13534056);
            Gui.func_73734_a((int)(x + 2), (int)(y + 2), (int)(x + 3), (int)(y + 3), (int)-3213838);
        }
        GuiIngameForge.right_height += 10;
    }

    public static boolean throttleCreativeDrop(Slot slot, int slotId, int button, ClickType type) {
        boolean throwCursor;
        EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        if (player == null || !player.field_71075_bZ.field_75098_d) {
            return false;
        }
        boolean throwSlot = type == ClickType.THROW && slot != null && slot.func_75216_d() && slot.func_82869_a((EntityPlayer)player);
        boolean bl = throwCursor = !(slot != null || slotId != -999 || type != ClickType.PICKUP && type != ClickType.THROW || button != 0 && button != 1 || player.field_71071_by.func_70445_o().func_190926_b());
        if (!throwSlot && !throwCursor) {
            return false;
        }
        int tick = player.field_70173_aa;
        dropCharge = dropPlayer != player || tick < dropTime ? 0 : Math.max(0, dropCharge - (tick - dropTime));
        dropPlayer = player;
        dropTime = tick;
        if (dropCharge >= 200) {
            return true;
        }
        dropCharge += 20;
        return false;
    }

    public static void rememberRecipe(GuiRecipeBook book, IRecipe recipe) {
        if (recipe == null) {
            return;
        }
        recipeBook = book;
        lastRecipe = recipe;
    }

    public static boolean repeatRecipe(GuiRecipeBook book, GuiTextField search, int key) {
        Minecraft mc = Minecraft.func_71410_x();
        if (key != 57 && key != 28 && key != 156) {
            return false;
        }
        if (search != null && search.func_146206_l() || !book.func_191878_b() || book != recipeBook || lastRecipe == null || mc.field_71439_g == null || mc.field_71439_g.func_175149_v()) {
            return false;
        }
        mc.field_71442_b.func_194338_a(mc.field_71439_g.field_71070_bA.field_75152_c, lastRecipe, GuiScreen.func_146272_n(), (EntityPlayer)mc.field_71439_g);
        return true;
    }

    public static void poseShield(ModelBiped model, Entity entity) {
        if (!(entity instanceof EntityPlayer)) {
            return;
        }
        EntityPlayer player = (EntityPlayer)entity;
        ItemStack active = player.func_184607_cu();
        if (!player.func_184587_cr() || active.func_190926_b() || !active.func_77973_b().isShield(active, (EntityLivingBase)player)) {
            return;
        }
        boolean right = player.func_184591_cq() == EnumHandSide.RIGHT == (player.func_184600_cs() == EnumHand.MAIN_HAND);
        ModelRenderer arm = right ? model.field_178723_h : model.field_178724_i;
        arm.field_78795_f = -0.94f + MathHelper.func_76131_a((float)model.field_78116_c.field_78795_f, (float)-1.4f, (float)0.44f);
        arm.field_78796_g = (right ? -0.52f : 0.52f) + MathHelper.func_76131_a((float)model.field_78116_c.field_78796_g, (float)-0.62f, (float)0.62f);
    }

    public static void renderShield(ModelShield model, ItemStack stack) {
        model.func_187062_a();
        if (!stack.func_77962_s()) {
            return;
        }
        Minecraft client = Minecraft.func_71410_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179132_a((boolean)false);
        GlStateManager.func_179143_c((int)514);
        GlStateManager.func_179140_f();
        GlStateManager.func_187401_a((GlStateManager.SourceFactor)GlStateManager.SourceFactor.SRC_COLOR, (GlStateManager.DestFactor)GlStateManager.DestFactor.ONE);
        client.func_110434_K().func_110577_a(GLINT);
        GlStateManager.func_179131_c((float)0.27f, (float)0.15f, (float)0.38f, (float)1.0f);
        GlStateManager.func_179128_n((int)5890);
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a((float)0.55f, (float)0.55f, (float)1.0f);
        GlStateManager.func_179109_b((float)0.0f, (float)((float)(Minecraft.func_71386_F() % 4500L) / 4500.0f), (float)0.0f);
        GlStateManager.func_179114_b((float)22.0f, (float)0.0f, (float)0.0f, (float)1.0f);
        GlStateManager.func_179128_n((int)5888);
        model.func_187062_a();
        GlStateManager.func_179128_n((int)5890);
        GlStateManager.func_179121_F();
        GlStateManager.func_179128_n((int)5888);
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GlStateManager.func_187401_a((GlStateManager.SourceFactor)GlStateManager.SourceFactor.SRC_ALPHA, (GlStateManager.DestFactor)GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179084_k();
        GlStateManager.func_179145_e();
        GlStateManager.func_179143_c((int)515);
        GlStateManager.func_179132_a((boolean)true);
    }

    @SubscribeEvent
    public static void bakeSpawner(ModelBakeEvent event) {
        for (String variant : new String[]{"normal", "inventory"}) {
            ModelResourceLocation location = new ModelResourceLocation(Blocks.field_150474_ac.getRegistryName(), variant);
            IBakedModel model = (IBakedModel)event.getModelRegistry().func_82594_a((Object)location);
            if (model == null || model == event.getModelManager().func_174951_a()) continue;
            event.getModelRegistry().func_82595_a((Object)location, (Object)new SpawnerCage(model));
        }
    }

    public static boolean openRecovery(GuiListWorldSelectionEntry entry, WorldSummary summary, GuiWorldSelection parent) {
        Minecraft mc = Minecraft.func_71410_x();
        Path main = mc.func_71359_d().func_186352_b(summary.func_75786_a(), "level.dat").toPath();
        Path backup = main.resolveSibling("level.dat_old");
        if (FFDBraveryClient.validSave(main) || !FFDBraveryClient.validSave(backup)) {
            return false;
        }
        mc.func_147108_a((GuiScreen)new GuiYesNo((confirm, id) -> {
            if (!confirm) {
                mc.func_147108_a((GuiScreen)parent);
                return;
            }
            try {
                FFDBraveryClient.restoreSave(main, backup);
                entry.func_186774_a();
            }
            catch (IOException ex) {
                LogManager.getLogger((String)"FFD").error("Could not restore {}", (Object)main, (Object)ex);
                mc.func_147108_a((GuiScreen)new GuiYesNo((closed, ignored) -> mc.func_147108_a((GuiScreen)parent), I18n.func_135052_a((String)"ffd.options.bravery.recovery_failed", (Object[])new Object[0]), summary.func_75788_b(), I18n.func_135052_a((String)"gui.done", (Object[])new Object[0]), I18n.func_135052_a((String)"gui.back", (Object[])new Object[0]), 0));
            }
        }, I18n.func_135052_a((String)"ffd.options.bravery.recovery_title", (Object[])new Object[0]), I18n.func_135052_a((String)"ffd.options.bravery.recovery_message", (Object[])new Object[]{summary.func_75788_b()}), I18n.func_135052_a((String)"ffd.options.bravery.recover", (Object[])new Object[0]), I18n.func_135052_a((String)"gui.cancel", (Object[])new Object[0]), 0));
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean validSave(Path file) {
        if (!Files.isRegularFile(file, new LinkOption[0])) {
            return false;
        }
        try (InputStream in = Files.newInputStream(file, new OpenOption[0]);){
            boolean bl = CompressedStreamTools.func_74796_a((InputStream)in).func_150297_b("Data", 10);
            return bl;
        }
        catch (IOException ex) {
            return false;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void restoreSave(Path main, Path backup) throws IOException {
        if (FFDBraveryClient.validSave(main)) {
            return;
        }
        if (!FFDBraveryClient.validSave(backup)) {
            throw new IOException("Unreadable world backup " + backup);
        }
        Path staged = Files.createTempFile(main.getParent(), "level-recovery-", ".dat", new FileAttribute[0]);
        try {
            Files.copy(backup, staged, StandardCopyOption.REPLACE_EXISTING);
            if (!FFDBraveryClient.validSave(staged)) {
                throw new IOException("Unreadable staged world data " + staged);
            }
            if (Files.exists(main, new LinkOption[0])) {
                Path damaged = Files.createTempFile(main.getParent(), "level-damaged-", ".dat", new FileAttribute[0]);
                Files.copy(main, damaged, StandardCopyOption.REPLACE_EXISTING);
            }
            Files.move(staged, main, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        }
        finally {
            Files.deleteIfExists(staged);
        }
    }

    static {
        lastBubbleCount = 10;
    }

    private static final class DisplayOptions
    extends GuiScreen {
        private final GuiScreen parent;

        DisplayOptions(GuiScreen parent) {
            this.parent = parent;
        }

        public void func_73866_w_() {
            FFDBraveryClient.loadOptions();
            this.field_146292_n.clear();
            String[] labels = new String[]{this.label("splash", showSplash), this.label("outline", outline), this.label("contrast", highContrast), I18n.func_135052_a((String)"ffd.options.bravery.fps", (Object[])new Object[]{I18n.func_135052_a((String)(FFDBraveryClient.TEXT + (idleLimit ? "afk" : "minimized")), (Object[])new Object[0])})};
            for (int index = 0; index < labels.length; ++index) {
                this.field_146292_n.add(new GuiButton(index, this.field_146294_l / 2 - 103, 30 + index * 22, 206, 20, labels[index]));
            }
            this.field_146292_n.add(new GuiButton(200, this.field_146294_l / 2 - 103, this.field_146295_m - 27, 206, 20, I18n.func_135052_a((String)"gui.done", (Object[])new Object[0])));
        }

        private String label(String key, boolean on) {
            return I18n.func_135052_a((String)(FFDBraveryClient.TEXT + key), (Object[])new Object[]{I18n.func_135052_a((String)(on ? "options.on" : "options.off"), (Object[])new Object[0])});
        }

        protected void func_146284_a(GuiButton button) {
            switch (button.field_146127_k) {
                case 0: {
                    options.get("accessibility", "showSplash", true).set(showSplash = !showSplash);
                    break;
                }
                case 1: {
                    options.get("accessibility", "visibleBlockOutline", false).set(outline = !outline);
                    break;
                }
                case 2: {
                    options.get("accessibility", "highContrastTooltips", false).set(highContrast = !highContrast);
                    break;
                }
                case 3: {
                    options.get("video", "limitWhileIdle", true).set(idleLimit = !idleLimit);
                    break;
                }
                default: {
                    this.field_146297_k.func_147108_a(this.parent);
                    return;
                }
            }
            options.save();
            this.func_73866_w_();
        }

        protected void func_73869_a(char character, int key) throws IOException {
            if (key == 1) {
                this.field_146297_k.func_147108_a(this.parent);
            } else {
                super.func_73869_a(character, key);
            }
        }

        public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
            this.func_146276_q_();
            this.func_73732_a(this.field_146289_q, I18n.func_135052_a((String)"ffd.options.bravery.button", (Object[])new Object[0]), this.field_146294_l / 2, 10, 0xFFFFFF);
            super.func_73863_a(mouseX, mouseY, partialTicks);
        }
    }

    private static final class SpawnerCage
    extends BakedModelWrapper<IBakedModel> {
        SpawnerCage(IBakedModel original) {
            super(original);
        }

        public List<BakedQuad> func_188616_a(IBlockState state, EnumFacing side, long seed) {
            List faces = this.originalModel.func_188616_a(state, side, seed);
            if (faces.isEmpty()) {
                return faces;
            }
            ArrayList<BakedQuad> result = new ArrayList<BakedQuad>(faces.size() * 2);
            result.addAll(faces);
            for (BakedQuad face : faces) {
                int[] source = face.func_178209_a();
                int[] reversed = new int[source.length];
                int stride = source.length / 4;
                for (int vertex = 0; vertex < 4; ++vertex) {
                    System.arraycopy(source, vertex * stride, reversed, (3 - vertex) * stride, stride);
                }
                result.add(new BakedQuad(reversed, face.func_178211_c(), face.func_178210_d().func_176734_d(), face.func_187508_a(), face.shouldApplyDiffuseLighting(), face.getFormat()));
            }
            return result;
        }
    }
}

