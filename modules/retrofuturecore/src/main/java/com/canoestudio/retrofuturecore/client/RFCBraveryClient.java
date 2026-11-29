package com.canoestudio.retrofuturecore.client;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.api.RFCThemeAvailability;
import com.canoestudio.retrofuturecore.common.registry.RFCSounds;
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
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import org.apache.logging.log4j.LogManager;
import org.lwjgl.opengl.Display;

public final class RFCBraveryClient {
    private static final String TEXT =
            "retrofuturebundlesofbravery.options.bravery.";
    private static final int OPTIONS_BUTTON = 61102;
    private static final long MINUTE = 60_000_000_000L;
    private static final ResourceLocation GLINT =
            new ResourceLocation("textures/misc/enchanted_item_glint.png");

    private static long lastInput = System.nanoTime();
    private static Configuration options;
    private static boolean showSplash = true;
    private static boolean outline;
    private static boolean highContrast;
    private static boolean idleLimit = true;
    private static EntityPlayer dropPlayer;
    private static int dropTime;
    private static int dropCharge;
    private static GuiRecipeBook recipeBook;
    private static IRecipe lastRecipe;
    private static EntityPlayer airPlayer;
    private static int lastBubbleCount = 10;

    private RFCBraveryClient() {
    }

    private static boolean enabled() {
        return RFCThemeAvailability.bundlesOfBravery();
    }

    private static void loadOptions() {
        if (options != null || !enabled()) return;
        options = new Configuration(new File(Minecraft.getMinecraft().gameDir,
                "config/retrofuture-bravery-client.cfg"));
        options.load();
        showSplash = options.get("accessibility", "showSplash", true)
                .getBoolean();
        outline = options.get("accessibility", "visibleBlockOutline", false)
                .getBoolean();
        highContrast = options.get("accessibility", "highContrastTooltips", false)
                .getBoolean();
        idleLimit = options.get("video", "limitWhileIdle", true).getBoolean();
        if (options.hasChanged()) options.save();
    }

    public static String splash(String text) {
        loadOptions();
        return enabled() && showSplash ? text : "";
    }

    public static boolean highContrast() {
        loadOptions();
        return enabled() && highContrast;
    }

    public static int limitFramerate(int configured) {
        if (!enabled() || !Display.isCreated()) return configured;
        loadOptions();
        if (!Display.isVisible()) return Math.min(configured, 10);
        if (!idleLimit) return configured;
        long elapsed = System.nanoTime() - lastInput;
        if (elapsed >= MINUTE * 10L) return Math.min(configured, 10);
        return elapsed >= MINUTE ? Math.min(configured, 30) : configured;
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
        if (!enabled() || !(event.getGui() instanceof GuiVideoSettings)) return;
        GuiScreen screen = event.getGui();
        int middle = screen.width / 2;
        for (GuiButton button : event.getButtonList()) {
            if (button.id != 200) continue;
            button.x = middle + 2;
            button.setWidth(96);
            event.getButtonList().add(new GuiButton(OPTIONS_BUTTON,
                    middle - 98, button.y, 96, button.height,
                    I18n.format(TEXT + "button")));
            return;
        }
    }

    @SubscribeEvent
    public static void openOptions(GuiScreenEvent.ActionPerformedEvent.Pre event) {
        if (!enabled() || !(event.getGui() instanceof GuiVideoSettings)
                || event.getButton().id != OPTIONS_BUTTON) {
            return;
        }
        event.setCanceled(true);
        Minecraft.getMinecraft().displayGuiScreen(new DisplayOptions(event.getGui()));
    }

    @SubscribeEvent
    public static void tooltip(RenderTooltipEvent.Color event) {
        if (!highContrast()) return;
        event.setBackground(-15723756);
        event.setBorderStart(-2363932);
        event.setBorderEnd(-6507095);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void blockOutline(DrawBlockHighlightEvent event) {
        loadOptions();
        RayTraceResult target = event.getTarget();
        if (!enabled() || !outline || target == null
                || target.typeOfHit != RayTraceResult.Type.BLOCK) {
            return;
        }
        EntityPlayer player = event.getPlayer();
        BlockPos pos = target.getBlockPos();
        IBlockState state = player.world.getBlockState(pos);
        if (state.getMaterial() == Material.AIR
                || !player.world.getWorldBorder().contains(pos)) {
            return;
        }
        float partialTicks = event.getPartialTicks();
        AxisAlignedBB box = state.getBoundingBox(player.world, pos).grow(0.002D)
                .offset(-interpolate(player.prevPosX, player.posX, partialTicks),
                        -interpolate(player.prevPosY, player.posY, partialTicks),
                        -interpolate(player.prevPosZ, player.posZ, partialTicks));
        GlStateManager.disableTexture2D();
        GlStateManager.disableDepth();
        GlStateManager.glLineWidth(5.0F);
        RenderGlobal.drawSelectionBoundingBox(box, 0.03F, 0.03F, 0.03F, 1.0F);
        GlStateManager.glLineWidth(2.0F);
        RenderGlobal.drawSelectionBoundingBox(box, 0.96F, 0.94F, 0.77F, 1.0F);
        GlStateManager.glLineWidth(1.0F);
        GlStateManager.enableDepth();
        GlStateManager.enableTexture2D();
        event.setCanceled(true);
    }

    private static double interpolate(double from, double to, float fraction) {
        return from + (to - from) * fraction;
    }

    @SubscribeEvent
    public static void breath(RenderGameOverlayEvent.Pre event) {
        if (!enabled() || event.getType() != RenderGameOverlayEvent.ElementType.AIR) {
            return;
        }
        Entity view = Minecraft.getMinecraft().getRenderViewEntity();
        if (!(view instanceof EntityPlayer)) return;
        EntityPlayer player = (EntityPlayer) view;
        boolean underwater = player.isInsideOfMaterial(Material.WATER);
        if (airPlayer != player || !underwater && player.getAir() >= 300) {
            airPlayer = player;
            lastBubbleCount = 10;
        }
        if (!underwater && player.getAir() >= 300) return;
        event.setCanceled(true);
        int air = player.getAir();
        int full = MathHelper.clamp(MathHelper.ceil(air / 30.0D), 0, 10);
        if (full < lastBubbleCount) {
            player.playSound(RFCSounds.AIR_BUBBLE_POP, 0.55F, 1.0F);
        }
        lastBubbleCount = full;
        int right = event.getResolution().getScaledWidth() / 2 + 90;
        int top = event.getResolution().getScaledHeight() - GuiIngameForge.right_height;
        for (int index = 0; index < 10; index++) {
            int y = air <= 0
                    ? top + (int) Math.round(Math.sin(
                            (player.ticksExisted - index) * 1.2D))
                    : top;
            int x = right - index * 8 - 7;
            int rim = index < full ? -7938842 : -11374209;
            Gui.drawRect(x + 2, y, x + 5, y + 1, rim);
            Gui.drawRect(x + 2, y + 6, x + 5, y + 7, rim);
            Gui.drawRect(x, y + 2, x + 2, y + 5, rim);
            Gui.drawRect(x + 5, y + 2, x + 7, y + 5, rim);
            if (index >= full) continue;
            Gui.drawRect(x + 2, y + 1, x + 5, y + 6, -13534056);
            Gui.drawRect(x + 2, y + 2, x + 3, y + 3, -3213838);
        }
        GuiIngameForge.right_height += 10;
    }

    public static boolean throttleCreativeDrop(Slot slot, int slotId,
                                               int button, ClickType type) {
        EntityPlayerSP player = Minecraft.getMinecraft().player;
        if (!enabled() || player == null
                || !player.capabilities.isCreativeMode) {
            return false;
        }
        boolean throwSlot = type == ClickType.THROW && slot != null
                && slot.getHasStack() && slot.canTakeStack(player);
        boolean throwCursor = slot == null && slotId == -999
                && (type == ClickType.PICKUP || type == ClickType.THROW)
                && (button == 0 || button == 1)
                && !player.inventory.getItemStack().isEmpty();
        if (!throwSlot && !throwCursor) return false;
        int tick = player.ticksExisted;
        dropCharge = dropPlayer != player || tick < dropTime
                ? 0 : Math.max(0, dropCharge - (tick - dropTime));
        dropPlayer = player;
        dropTime = tick;
        if (dropCharge >= 200) return true;
        dropCharge += 20;
        return false;
    }

    public static void rememberRecipe(GuiRecipeBook book, IRecipe recipe) {
        if (!enabled() || recipe == null) return;
        recipeBook = book;
        lastRecipe = recipe;
    }

    public static boolean repeatRecipe(GuiRecipeBook book, GuiTextField search,
                                       int key) {
        Minecraft client = Minecraft.getMinecraft();
        if (!enabled() || key != 57 && key != 28 && key != 156) {
            return false;
        }
        if (search != null && search.isFocused() || !book.isVisible()
                || book != recipeBook || lastRecipe == null
                || client.player == null || client.player.isSpectator()) {
            return false;
        }
        client.playerController.func_194338_a(
                client.player.openContainer.windowId, lastRecipe,
                GuiScreen.isShiftKeyDown(), client.player);
        return true;
    }

    public static void poseShield(ModelBiped model, Entity entity) {
        if (!enabled() || !(entity instanceof EntityPlayer)) return;
        EntityPlayer player = (EntityPlayer) entity;
        ItemStack active = player.getActiveItemStack();
        if (!player.isHandActive() || active.isEmpty()
                || !active.getItem().isShield(active, player)) {
            return;
        }
        boolean right = (player.getPrimaryHand() == EnumHandSide.RIGHT)
                == (player.getActiveHand() == net.minecraft.util.EnumHand.MAIN_HAND);
        ModelRenderer arm = right ? model.bipedRightArm : model.bipedLeftArm;
        arm.rotateAngleX = -0.94F + MathHelper.clamp(
                model.bipedHead.rotateAngleX, -1.4F, 0.44F);
        arm.rotateAngleY = (right ? -0.52F : 0.52F)
                + MathHelper.clamp(model.bipedHead.rotateAngleY, -0.62F, 0.62F);
    }

    public static void renderShield(ModelShield model, ItemStack stack) {
        model.render();
        if (!enabled() || !stack.isItemEnchanted()) return;
        Minecraft client = Minecraft.getMinecraft();
        GlStateManager.enableBlend();
        GlStateManager.disableAlpha();
        GlStateManager.depthFunc(514);
        GlStateManager.disableLighting();
        GlStateManager.tryBlendFuncSeparate(GlStateManager.SourceFactor.SRC_COLOR,
                GlStateManager.DestFactor.ONE, GlStateManager.SourceFactor.ONE,
                GlStateManager.DestFactor.ZERO);
        client.getTextureManager().bindTexture(GLINT);
        GlStateManager.color(0.27F, 0.15F, 0.38F, 1.0F);
        GlStateManager.matrixMode(5890);
        GlStateManager.pushMatrix();
        GlStateManager.scale(0.55F, 0.55F, 1.0F);
        GlStateManager.translate(0.0F,
                (Minecraft.getSystemTime() % 4500L) / 4500.0F, 0.0F);
        GlStateManager.rotate(22.0F, 0.0F, 0.0F, 1.0F);
        GlStateManager.matrixMode(5888);
        model.render();
        GlStateManager.matrixMode(5890);
        GlStateManager.popMatrix();
        GlStateManager.matrixMode(5888);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.tryBlendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA,
                GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA,
                GlStateManager.SourceFactor.ONE,
                GlStateManager.DestFactor.ZERO);
        GlStateManager.enableLighting();
        GlStateManager.enableAlpha();
        GlStateManager.depthFunc(515);
        GlStateManager.disableBlend();
    }

    @SubscribeEvent
    public static void bakeSpawner(ModelBakeEvent event) {
        if (!enabled()) return;
        for (String variant : new String[]{"normal", "inventory"}) {
            ModelResourceLocation location = new ModelResourceLocation(
                    Blocks.MOB_SPAWNER.getRegistryName(), variant);
            IBakedModel model = event.getModelRegistry().getObject(location);
            if (model == null || model == event.getModelManager().getMissingModel()) {
                continue;
            }
            event.getModelRegistry().putObject(location, new SpawnerCage(model));
        }
    }

    public static boolean openRecovery(GuiListWorldSelectionEntry entry,
                                       WorldSummary summary,
                                       GuiWorldSelection parent) {
        if (!enabled()) return false;
        Minecraft client = Minecraft.getMinecraft();
        Path main = client.getSaveLoader()
                .getFile(summary.getFileName(), "level.dat").toPath();
        Path backup = main.resolveSibling("level.dat_old");
        if (validSave(main) || !validSave(backup)) return false;
        client.displayGuiScreen(new GuiYesNo((confirm, id) -> {
            if (!confirm) {
                client.displayGuiScreen(parent);
                return;
            }
            try {
                restoreSave(main, backup);
                entry.joinWorld();
            } catch (IOException ex) {
                LogManager.getLogger(RetrofutureCore.NAME)
                        .error("Could not restore {}", main, ex);
                client.displayGuiScreen(new GuiYesNo(
                        (closed, ignored) -> client.displayGuiScreen(parent),
                        I18n.format(TEXT + "recovery_failed"),
                        summary.getDisplayName(),
                        I18n.format("gui.done"), I18n.format("gui.back"), 0));
            }
        }, I18n.format(TEXT + "recovery_title"),
                I18n.format(TEXT + "recovery_message",
                        summary.getDisplayName()),
                I18n.format(TEXT + "recover"),
                I18n.format("gui.cancel"), 0));
        return true;
    }

    private static boolean validSave(Path file) {
        if (!Files.isRegularFile(file, new LinkOption[0])) return false;
        try (InputStream in = Files.newInputStream(file)) {
            return CompressedStreamTools.readCompressed(in)
                    .hasKey("Data", 10);
        } catch (IOException ex) {
            return false;
        }
    }

    private static void restoreSave(Path main, Path backup) throws IOException {
        if (validSave(main)) return;
        if (!validSave(backup)) {
            throw new IOException("Unreadable world backup " + backup);
        }
        Path staged = Files.createTempFile(
                main.getParent(), "level-recovery-", ".dat");
        try {
            Files.copy(backup, staged, StandardCopyOption.REPLACE_EXISTING);
            if (!validSave(staged)) {
                throw new IOException("Unreadable staged world data " + staged);
            }
            if (Files.exists(main, new LinkOption[0])) {
                Path damaged = Files.createTempFile(
                        main.getParent(), "level-damaged-", ".dat");
                Files.copy(main, damaged, StandardCopyOption.REPLACE_EXISTING);
            }
            Files.move(staged, main, StandardCopyOption.ATOMIC_MOVE,
                    StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(staged);
        }
    }

    private static final class DisplayOptions extends GuiScreen {
        private final GuiScreen parent;

        private DisplayOptions(GuiScreen parent) {
            this.parent = parent;
        }

        @Override
        public void initGui() {
            loadOptions();
            buttonList.clear();
            String[] labels = new String[]{
                    label("splash", showSplash),
                    label("outline", outline),
                    label("contrast", highContrast),
                    I18n.format(TEXT + "fps", I18n.format(
                            TEXT + (idleLimit ? "afk" : "minimized")))};
            for (int index = 0; index < labels.length; index++) {
                buttonList.add(new GuiButton(index,
                        width / 2 - 103, 30 + index * 22,
                        206, 20, labels[index]));
            }
            buttonList.add(new GuiButton(200, width / 2 - 103,
                    height - 27, 206, 20, I18n.format("gui.done")));
        }

        private String label(String key, boolean on) {
            return I18n.format(TEXT + key,
                    I18n.format(on ? "options.on" : "options.off"));
        }

        @Override
        protected void actionPerformed(GuiButton button) throws IOException {
            switch (button.id) {
                case 0:
                    options.get("accessibility", "showSplash", true)
                            .set(showSplash = !showSplash);
                    break;
                case 1:
                    options.get("accessibility", "visibleBlockOutline", false)
                            .set(outline = !outline);
                    break;
                case 2:
                    options.get("accessibility", "highContrastTooltips", false)
                            .set(highContrast = !highContrast);
                    break;
                case 3:
                    options.get("video", "limitWhileIdle", true)
                            .set(idleLimit = !idleLimit);
                    break;
                default:
                    mc.displayGuiScreen(parent);
                    return;
            }
            options.save();
            initGui();
        }

        @Override
        protected void keyTyped(char character, int key) throws IOException {
            if (key == 1) {
                mc.displayGuiScreen(parent);
            } else {
                super.keyTyped(character, key);
            }
        }

        @Override
        public void drawScreen(int mouseX, int mouseY, float partialTicks) {
            drawDefaultBackground();
            drawCenteredString(fontRenderer, I18n.format(TEXT + "button"),
                    width / 2, 10, 0xFFFFFF);
            super.drawScreen(mouseX, mouseY, partialTicks);
        }
    }

    private static final class SpawnerCage
            extends BakedModelWrapper<IBakedModel> {
        private SpawnerCage(IBakedModel original) {
            super(original);
        }

        @Override
        public List<BakedQuad> getQuads(IBlockState state, EnumFacing side,
                                        long seed) {
            List<BakedQuad> faces = originalModel.getQuads(state, side, seed);
            if (faces.isEmpty()) return faces;
            List<BakedQuad> result = new ArrayList<>(faces.size() * 2);
            result.addAll(faces);
            for (BakedQuad face : faces) {
                int[] source = face.getVertexData();
                int[] reversed = new int[source.length];
                int stride = source.length / 4;
                for (int vertex = 0; vertex < 4; vertex++) {
                    System.arraycopy(source, vertex * stride, reversed,
                            (3 - vertex) * stride, stride);
                }
                result.add(new BakedQuad(reversed, face.getTintIndex(),
                        face.getFace().getOpposite(), face.getSprite(),
                        face.shouldApplyDiffuseLighting(), face.getFormat()));
            }
            return result;
        }
    }
}
