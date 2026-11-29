/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.gui.ScaledResolution
 *  net.minecraft.client.gui.inventory.GuiContainer
 *  net.minecraft.client.gui.inventory.GuiContainerCreative
 *  net.minecraft.client.renderer.BufferBuilder
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.client.renderer.RenderItem
 *  net.minecraft.client.renderer.Tessellator
 *  net.minecraft.client.renderer.block.model.IBakedModel
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType
 *  net.minecraft.client.renderer.texture.TextureMap
 *  net.minecraft.client.renderer.vertex.DefaultVertexFormats
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.inventory.Container
 *  net.minecraft.inventory.Slot
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumHandSide
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.text.TextFormatting
 *  net.minecraftforge.client.ForgeHooksClient
 *  net.minecraftforge.client.event.GuiOpenEvent
 *  net.minecraftforge.client.event.GuiScreenEvent$DrawScreenEvent$Post
 *  net.minecraftforge.client.event.GuiScreenEvent$MouseInputEvent$Pre
 *  net.minecraftforge.client.event.ModelBakeEvent
 *  net.minecraftforge.client.event.RenderSpecificHandEvent
 *  net.minecraftforge.client.event.RenderTooltipEvent$PostText
 *  net.minecraftforge.client.event.TextureStitchEvent$Pre
 *  net.minecraftforge.client.model.ItemLayerModel
 *  net.minecraftforge.common.model.IModelState
 *  net.minecraftforge.common.model.TRSRTransformation
 *  net.minecraftforge.event.entity.player.ItemTooltipEvent
 *  net.minecraftforge.fml.client.config.GuiUtils
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.Side
 *  org.lwjgl.input.Mouse
 */
package xy177.farmersfuturedelight.client;

import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.client.event.RenderSpecificHandEvent;
import net.minecraftforge.client.event.RenderTooltipEvent;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.client.model.ItemLayerModel;
import net.minecraftforge.common.model.IModelState;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.client.config.GuiUtils;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import org.lwjgl.input.Mouse;
import xy177.farmersfuturedelight.common.item.ItemBundle;
import xy177.farmersfuturedelight.common.network.FFDNetwork;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class BundleClientEvents {
    private static final int COLUMNS = 4;
    private static final int CELL = 24;
    private static final int WIDTH = 96;
    private static final int PROGRESS_HEIGHT = 13;
    private static final String BUNDLE_TEXT = "item.farmers_future_delight.bundle.";
    private static final String SPRITES = "textures/gui/sprites/container/bundle/";
    private static final ResourceLocation PROGRESS_BORDER = new ResourceLocation("farmers_future_delight", "textures/gui/sprites/container/bundle/bundle_progressbar_border.png");
    private static final ResourceLocation PROGRESS_FILL = new ResourceLocation("farmers_future_delight", "textures/gui/sprites/container/bundle/bundle_progressbar_fill.png");
    private static final ResourceLocation PROGRESS_FULL = new ResourceLocation("farmers_future_delight", "textures/gui/sprites/container/bundle/bundle_progressbar_full.png");
    private static final ResourceLocation SLOT = new ResourceLocation("farmers_future_delight", "textures/gui/sprites/container/bundle/slot_background.png");
    private static final ResourceLocation HIGHLIGHT_BACK = new ResourceLocation("farmers_future_delight", "textures/gui/sprites/container/bundle/slot_highlight_back.png");
    private static final ResourceLocation HIGHLIGHT_FRONT = new ResourceLocation("farmers_future_delight", "textures/gui/sprites/container/bundle/slot_highlight_front.png");
    private static final String GRID_SPACE = "                        ";
    private static final IBakedModel[][] OPEN_MODELS = new IBakedModel[17][2];
    private static GuiContainer hoveredGui;
    private static Slot hoveredSlot;

    private BundleClientEvents() {
    }

    public static String modelName(int metadata) {
        if (metadata == 0) {
            return "bundle";
        }
        EnumDyeColor color = EnumDyeColor.func_176764_b((int)(metadata - 1));
        return (color == EnumDyeColor.SILVER ? "light_gray" : color.func_176610_l()) + "_bundle";
    }

    private static ResourceLocation openTexture(int metadata, int layer) {
        return new ResourceLocation("farmers_future_delight", "items/" + BundleClientEvents.modelName(metadata) + (layer == 0 ? "_open_back" : "_open_front"));
    }

    @SubscribeEvent
    public static void stitchOpenModels(TextureStitchEvent.Pre event) {
        for (int metadata = 0; metadata < OPEN_MODELS.length; ++metadata) {
            for (int layer = 0; layer < 2; ++layer) {
                event.getMap().func_174942_a(BundleClientEvents.openTexture(metadata, layer));
            }
        }
    }

    @SubscribeEvent
    public static void bakeOpenModels(ModelBakeEvent event) {
        TextureMap atlas = Minecraft.func_71410_x().func_147117_R();
        for (int metadata = 0; metadata < OPEN_MODELS.length; ++metadata) {
            for (int layer = 0; layer < 2; ++layer) {
                ItemLayerModel model = new ItemLayerModel(ImmutableList.of((Object)BundleClientEvents.openTexture(metadata, layer)));
                BundleClientEvents.OPEN_MODELS[metadata][layer] = model.bake((IModelState)TRSRTransformation.identity(), DefaultVertexFormats.field_176599_b, texture -> atlas.func_110572_b(texture.toString()));
            }
        }
    }

    public static void renderBundleGuiModel(RenderItem renderer, ItemStack stack, IBakedModel model) {
        ItemStack selected = ItemBundle.selectedStack(stack);
        if (selected.func_190926_b() || stack.func_77960_j() >= OPEN_MODELS.length) {
            renderer.func_180454_a(stack, model);
            return;
        }
        IBakedModel[] layers = OPEN_MODELS[stack.func_77960_j()];
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)0.0f, (float)0.0f, (float)-1.0f);
        renderer.func_180454_a(stack, layers[0]);
        GlStateManager.func_179121_F();
        IBakedModel selectedModel = renderer.func_184393_a(selected, null, null);
        GlStateManager.func_179094_E();
        if (selectedModel.func_177556_c()) {
            GlStateManager.func_179145_e();
        }
        selectedModel = ForgeHooksClient.handleCameraTransforms((IBakedModel)selectedModel, (ItemCameraTransforms.TransformType)ItemCameraTransforms.TransformType.GUI, (boolean)false);
        renderer.func_180454_a(selected, selectedModel);
        GlStateManager.func_179121_F();
        GlStateManager.func_179140_f();
        Minecraft.func_71410_x().func_110434_K().func_110577_a(TextureMap.field_110575_b);
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)0.0f, (float)0.0f, (float)1.0f);
        renderer.func_180454_a(stack, layers[1]);
        GlStateManager.func_179121_F();
    }

    @SubscribeEvent
    public static void renderUsingBundle(RenderSpecificHandEvent event) {
        Minecraft client = Minecraft.func_71410_x();
        if (client.field_71439_g == null || !ItemBundle.isBundle(event.getItemStack()) || !client.field_71439_g.func_184587_cr() || client.field_71439_g.func_184600_cs() != event.getHand()) {
            return;
        }
        EnumHandSide arm = event.getHand() == EnumHand.MAIN_HAND ? client.field_71439_g.func_184591_cq() : client.field_71439_g.func_184591_cq().func_188468_a();
        boolean right = arm == EnumHandSide.RIGHT;
        int sign = right ? 1 : -1;
        float swing = event.getSwingProgress();
        float swingRoot = MathHelper.func_76129_c((float)swing) * (float)Math.PI;
        float rotation = MathHelper.func_76126_a((float)swingRoot);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)((float)sign * 0.56f), (float)(-0.52f - 0.6f * event.getEquipProgress()), (float)-0.72f);
        GlStateManager.func_179109_b((float)(-0.4f * (float)sign * rotation), (float)(0.2f * MathHelper.func_76126_a((float)(swingRoot * 2.0f))), (float)(-0.2f * MathHelper.func_76126_a((float)(swing * (float)Math.PI))));
        GlStateManager.func_179114_b((float)((float)sign * (45.0f - 20.0f * MathHelper.func_76126_a((float)(swing * swing * (float)Math.PI)))), (float)0.0f, (float)1.0f, (float)0.0f);
        GlStateManager.func_179114_b((float)((float)sign * rotation * -20.0f), (float)0.0f, (float)0.0f, (float)1.0f);
        GlStateManager.func_179114_b((float)(rotation * -80.0f), (float)1.0f, (float)0.0f, (float)0.0f);
        GlStateManager.func_179114_b((float)((float)sign * -45.0f), (float)0.0f, (float)1.0f, (float)0.0f);
        client.func_175597_ag().func_187462_a((EntityLivingBase)client.field_71439_g, event.getItemStack(), right ? ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND : ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, !right);
        GlStateManager.func_179121_F();
        event.setCanceled(true);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void reserveGrid(ItemTooltipEvent event) {
        if (!ItemBundle.isBundle(event.getItemStack())) {
            return;
        }
        int size = ItemBundle.contents(event.getItemStack()).size();
        FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        List lines = event.getToolTip();
        lines.addAll(Math.min(1, lines.size()), Collections.nCopies(BundleClientEvents.tooltipLines(size, font), GRID_SPACE));
    }

    @SubscribeEvent
    public static void drawGrid(RenderTooltipEvent.PostText event) {
        int gridLine;
        ItemStack bundle = event.getStack();
        if (!ItemBundle.isBundle(bundle)) {
            return;
        }
        List lines = event.getLines();
        for (gridLine = 0; gridLine < lines.size() && !GRID_SPACE.equals(TextFormatting.func_110646_a((String)((String)lines.get(gridLine)))); ++gridLine) {
        }
        if (gridLine == lines.size()) {
            return;
        }
        List<ItemStack> stacks = ItemBundle.contents(bundle);
        Minecraft client = Minecraft.func_71410_x();
        FontRenderer font = event.getFontRenderer();
        int shown = ItemBundle.previewSize(stacks.size());
        int rows = BundleClientEvents.gridRows(stacks.size());
        int selected = ItemBundle.selected(bundle, stacks.size());
        boolean overflow = stacks.size() > 12;
        int x = event.getX() + (event.getWidth() - 96) / 2;
        int y = event.getY() + gridLine * 10 + 2;
        RenderItem renderer = client.func_175599_af();
        float depth = renderer.field_77023_b;
        renderer.field_77023_b = 400.0f;
        for (int index = 0; index < shown; ++index) {
            int cell = index + (overflow ? 1 : 0);
            int left = x + 96 - (cell % 4 + 1) * 24;
            int top = y + (rows - 1 - cell / 4) * 24;
            int stackIndex = shown - 1 - index;
            ItemStack stack = stacks.get(stackIndex);
            BundleClientEvents.drawSprite(stackIndex == selected ? HIGHLIGHT_BACK : SLOT, left, top, 24, 24, 24, 0);
            GlStateManager.func_179126_j();
            RenderHelper.func_74520_c();
            renderer.func_180450_b(stack, left + 4, top + 4);
            renderer.func_180453_a(font, stack, left + 4, top + 4, null);
            if (stackIndex != selected) continue;
            BundleClientEvents.drawSprite(HIGHLIGHT_FRONT, left, top, 24, 24, 24, 0);
        }
        RenderHelper.func_74518_a();
        GlStateManager.func_179097_i();
        if (overflow) {
            int hidden = 0;
            for (int index = shown; index < stacks.size(); ++index) {
                hidden += stacks.get(index).func_190916_E();
            }
            BundleClientEvents.drawCentered(font, "+" + hidden, x + 96 - 12, y + (rows - 1) * 24 + 10);
        }
        int contentHeight = rows * 24;
        if (stacks.isEmpty()) {
            for (String line : BundleClientEvents.emptyDescription(font)) {
                font.func_78276_b(line, x, y + contentHeight, 0xAAAAAA);
                contentHeight += font.field_78288_b;
            }
        }
        int progressY = y + contentHeight + 4;
        int progressWidth = ItemBundle.progressWidth(stacks);
        if (progressWidth > 0) {
            BundleClientEvents.drawSprite(progressWidth == 94 ? PROGRESS_FULL : PROGRESS_FILL, x + 1, progressY, progressWidth, 13, 6, 2);
        }
        BundleClientEvents.drawSprite(PROGRESS_BORDER, x, progressY, 96, 13, 12, 2);
        if (stacks.isEmpty() || progressWidth == 94) {
            BundleClientEvents.drawCentered(font, I18n.func_135052_a((String)(BUNDLE_TEXT + (stacks.isEmpty() ? "empty" : "full")), (Object[])new Object[0]), x + 48, progressY + 3);
        }
        renderer.field_77023_b = depth;
        GlStateManager.func_179126_j();
        if (selected >= 0) {
            ItemStack stack = stacks.get(selected);
            String name = stack.func_77953_t().field_77937_e + stack.func_82833_r() + TextFormatting.RESET;
            ScaledResolution screen = new ScaledResolution(client);
            int nameY = event.getY() >= 22 ? event.getY() - 6 : event.getY() + event.getHeight() + 22;
            GuiUtils.drawHoveringText((ItemStack)ItemStack.field_190927_a, Collections.singletonList(name), (int)(x + (96 - font.func_78256_a(name)) / 2 - 12), (int)nameY, (int)screen.func_78326_a(), (int)screen.func_78328_b(), (int)-1, (FontRenderer)font);
        }
    }

    private static int gridRows(int size) {
        return (Math.min(size, 12) + 4 - 1) / 4;
    }

    private static List<String> emptyDescription(FontRenderer font) {
        return font.func_78271_c(I18n.func_135052_a((String)"item.farmers_future_delight.bundle.empty.description", (Object[])new Object[0]), 96);
    }

    private static int tooltipLines(int size, FontRenderer font) {
        int height = size == 0 ? BundleClientEvents.emptyDescription(font).size() * font.field_78288_b : BundleClientEvents.gridRows(size) * 24;
        return (height + 13 + 8 + 9) / 10;
    }

    private static void drawCentered(FontRenderer font, String text, int x, int y) {
        font.func_175063_a(text, (float)x - (float)font.func_78256_a(text) / 2.0f, (float)y, 0xFFFFFF);
    }

    private static void drawSprite(ResourceLocation texture, int left, int top, int width, int height, int size, int border) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(texture);
        GlStateManager.func_179140_f();
        GlStateManager.func_179097_i();
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179120_a((int)770, (int)771, (int)1, (int)0);
        Tessellator tessellator = Tessellator.func_178181_a();
        BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        if (border == 0) {
            BundleClientEvents.spriteQuad(buffer, left, top, width, height, 0, 0, size);
        } else {
            int horizontalBorder = Math.min(border, width / 2);
            int verticalBorder = Math.min(border, height / 2);
            int inner = size - 2 * border;
            int[] columns = new int[]{horizontalBorder, width - 2 * horizontalBorder, horizontalBorder};
            int[] rows = new int[]{verticalBorder, height - 2 * verticalBorder, verticalBorder};
            int[] u = new int[]{0, border, size - horizontalBorder};
            int[] v = new int[]{0, border, size - verticalBorder};
            int y = top;
            for (int row = 0; row < rows.length; ++row) {
                int x = left;
                int tileHeight = row == 1 ? inner : verticalBorder;
                for (int column = 0; column < columns.length; ++column) {
                    int tileWidth = column == 1 ? inner : horizontalBorder;
                    for (int dy = 0; dy < rows[row]; dy += tileHeight) {
                        for (int dx = 0; dx < columns[column]; dx += tileWidth) {
                            BundleClientEvents.spriteQuad(buffer, x + dx, y + dy, Math.min(tileWidth, columns[column] - dx), Math.min(tileHeight, rows[row] - dy), u[column], v[row], size);
                        }
                    }
                    x += columns[column];
                }
                y += rows[row];
            }
        }
        tessellator.func_78381_a();
        GlStateManager.func_179084_k();
    }

    private static void spriteQuad(BufferBuilder buffer, int x, int y, int width, int height, int u, int v, int size) {
        double u0 = (double)u / (double)size;
        double v0 = (double)v / (double)size;
        double u1 = (double)(u + width) / (double)size;
        double v1 = (double)(v + height) / (double)size;
        buffer.func_181662_b((double)x, (double)(y + height), 400.0).func_187315_a(u0, v1).func_181675_d();
        buffer.func_181662_b((double)(x + width), (double)(y + height), 400.0).func_187315_a(u1, v1).func_181675_d();
        buffer.func_181662_b((double)(x + width), (double)y, 400.0).func_187315_a(u1, v0).func_181675_d();
        buffer.func_181662_b((double)x, (double)y, 400.0).func_187315_a(u0, v0).func_181675_d();
    }

    @SubscribeEvent
    public static void updateHoveredSlot(GuiScreenEvent.DrawScreenEvent.Post event) {
        if (!(event.getGui() instanceof GuiContainer)) {
            return;
        }
        GuiContainer gui = (GuiContainer)event.getGui();
        Slot slot = gui.getSlotUnderMouse();
        if (hoveredGui != gui || hoveredSlot != slot) {
            BundleClientEvents.clearSelection();
            hoveredGui = gui;
            hoveredSlot = slot;
        }
        Minecraft client = Minecraft.func_71410_x();
        if (client.field_71439_g != null && !client.field_71439_g.field_71071_by.func_70445_o().func_190926_b() && slot != null && ItemBundle.isBundle(slot.func_75211_c())) {
            ItemStack stack = slot.func_75211_c();
            GuiUtils.drawHoveringText((ItemStack)stack, (List)gui.func_191927_a(stack), (int)event.getMouseX(), (int)event.getMouseY(), (int)gui.field_146294_l, (int)gui.field_146295_m, (int)-1, (FontRenderer)client.field_71466_p);
        }
    }

    @SubscribeEvent
    public static void closeContainer(GuiOpenEvent event) {
        if (hoveredGui != event.getGui()) {
            BundleClientEvents.clearSelection();
        }
    }

    private static void clearSelection() {
        if (hoveredSlot != null) {
            BundleClientEvents.select(hoveredGui, hoveredSlot, -1);
        }
        hoveredGui = null;
        hoveredSlot = null;
    }

    @SubscribeEvent
    public static void scroll(GuiScreenEvent.MouseInputEvent.Pre event) {
        if (!(event.getGui() instanceof GuiContainer)) {
            return;
        }
        int wheel = Mouse.getEventDWheel();
        if (wheel == 0) {
            return;
        }
        GuiContainer gui = (GuiContainer)event.getGui();
        Slot slot = gui.getSlotUnderMouse();
        if (slot == null || !ItemBundle.isBundle(slot.func_75211_c())) {
            return;
        }
        ItemStack bundle = slot.func_75211_c();
        int size = ItemBundle.contents(bundle).size();
        int shown = ItemBundle.previewSize(size);
        if (shown == 0) {
            return;
        }
        int current = ItemBundle.selected(bundle, size);
        int selection = Math.floorMod(Math.max(-1, current - Integer.signum(wheel)), shown);
        if (BundleClientEvents.canSelect(gui, slot)) {
            BundleClientEvents.select(gui, slot, selection);
            event.setCanceled(true);
        }
    }

    private static boolean canSelect(GuiContainer gui, Slot slot) {
        EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        return player != null && !player.func_175149_v() && slot.func_82869_a((EntityPlayer)player) && slot.func_75214_a(slot.func_75211_c()) && (gui instanceof GuiContainerCreative ? slot.field_75224_c == player.field_71071_by : gui.field_147002_h == player.field_71070_bA);
    }

    private static void select(GuiContainer gui, Slot slot, int index) {
        if (!BundleClientEvents.canSelect(gui, slot) || !ItemBundle.select(slot.func_75211_c(), index)) {
            return;
        }
        Minecraft client = Minecraft.func_71410_x();
        EntityPlayerSP player = client.field_71439_g;
        Container container = gui.field_147002_h;
        if (gui instanceof GuiContainerCreative) {
            for (Slot inventorySlot : player.field_71069_bz.field_75151_b) {
                if (inventorySlot.field_75224_c != slot.field_75224_c || inventorySlot.getSlotIndex() != slot.getSlotIndex()) continue;
                client.field_71442_b.func_78761_a(slot.func_75211_c(), inventorySlot.field_75222_d);
                break;
            }
        } else {
            FFDNetwork.sendBundleScroll(container.field_75152_c, slot.field_75222_d, index);
        }
    }
}

