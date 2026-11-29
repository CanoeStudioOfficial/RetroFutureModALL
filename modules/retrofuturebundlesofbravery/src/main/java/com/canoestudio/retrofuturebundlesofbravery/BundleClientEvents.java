package com.canoestudio.retrofuturebundlesofbravery;

import java.util.Collections;
import java.util.List;

import com.google.common.collect.ImmutableList;
import org.lwjgl.input.Mouse;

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
import net.minecraft.client.util.ITooltipFlag;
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
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.client.config.GuiUtils;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

import com.canoestudio.retrofuturebundlesofbravery.item.ItemBundle;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID, value = Side.CLIENT)
public final class BundleClientEvents {
    private static final int COLUMNS = 4;
    private static final int CELL = 24;
    private static final int WIDTH = 96;
    private static final int PROGRESS_HEIGHT = 13;
    private static final String BUNDLE_TEXT =
            "item.retrofuturebundlesofbravery.bundle.";
    private static final ResourceLocation PROGRESS_BORDER =
            sprite("bundle_progressbar_border");
    private static final ResourceLocation PROGRESS_FILL =
            sprite("bundle_progressbar_fill");
    private static final ResourceLocation PROGRESS_FULL =
            sprite("bundle_progressbar_full");
    private static final ResourceLocation SLOT =
            sprite("slot_background");
    private static final ResourceLocation HIGHLIGHT_BACK =
            sprite("slot_highlight_back");
    private static final ResourceLocation HIGHLIGHT_FRONT =
            sprite("slot_highlight_front");
    private static final String GRID_SPACE =
            "                        ";
    private static final IBakedModel[][] OPEN_MODELS =
            new IBakedModel[17][2];
    private static GuiContainer hoveredGui;
    private static Slot hoveredSlot;

    private BundleClientEvents() {
    }

    public static String modelName(int metadata) {
        if (metadata == 0) {
            return "bundle";
        }
        EnumDyeColor color = EnumDyeColor.byMetadata(metadata - 1);
        return (color == EnumDyeColor.SILVER
                ? "light_gray" : color.getName()) + "_bundle";
    }

    private static ResourceLocation openTexture(int metadata,
                                                 int layer) {
        return new ResourceLocation(Tags.MOD_ID,
                "items/" + modelName(metadata)
                        + (layer == 0 ? "_open_back" : "_open_front"));
    }

    private static ResourceLocation sprite(String name) {
        return new ResourceLocation(Tags.MOD_ID,
                "textures/gui/sprites/container/bundle/" + name
                        + ".png");
    }

    @SubscribeEvent
    public static void stitchOpenModels(TextureStitchEvent.Pre event) {
        for (int metadata = 0; metadata < OPEN_MODELS.length; metadata++) {
            for (int layer = 0; layer < 2; layer++) {
                event.getMap().registerSprite(
                        openTexture(metadata, layer));
            }
        }
    }

    @SubscribeEvent
    public static void bakeOpenModels(ModelBakeEvent event) {
        TextureMap atlas = Minecraft.getMinecraft()
                .getTextureMapBlocks();
        for (int metadata = 0; metadata < OPEN_MODELS.length; metadata++) {
            for (int layer = 0; layer < 2; layer++) {
                ItemLayerModel model = new ItemLayerModel(
                        ImmutableList.of(openTexture(metadata, layer)));
                OPEN_MODELS[metadata][layer] = model.bake(
                        TRSRTransformation.identity(),
                        DefaultVertexFormats.ITEM,
                        texture -> atlas.getAtlasSprite(
                                texture.toString()));
            }
        }
    }

    public static void renderBundleGuiModel(RenderItem renderer,
                                            ItemStack stack,
                                            IBakedModel model) {
        ItemStack selected = ItemBundle.selectedStack(stack);
        if (selected.isEmpty()
                || stack.getMetadata() >= OPEN_MODELS.length) {
            renderer.renderItem(stack, model);
            return;
        }
        IBakedModel[] layers = OPEN_MODELS[stack.getMetadata()];
        GlStateManager.pushMatrix();
        GlStateManager.translate(0.0F, 0.0F, -1.0F);
        renderer.renderItem(stack, layers[0]);
        GlStateManager.popMatrix();
        IBakedModel selectedModel = renderer.getItemModelWithOverrides(
                selected, null, null);
        GlStateManager.pushMatrix();
        if (selectedModel.isGui3d()) {
            GlStateManager.enableLighting();
        }
        selectedModel = ForgeHooksClient.handleCameraTransforms(
                selectedModel, ItemCameraTransforms.TransformType.GUI,
                false);
        renderer.renderItem(selected, selectedModel);
        GlStateManager.popMatrix();
        GlStateManager.disableLighting();
        Minecraft.getMinecraft().getTextureManager().bindTexture(
                TextureMap.LOCATION_BLOCKS_TEXTURE);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.pushMatrix();
        GlStateManager.translate(0.0F, 0.0F, 1.0F);
        renderer.renderItem(stack, layers[1]);
        GlStateManager.popMatrix();
    }

    @SubscribeEvent
    public static void renderUsingBundle(RenderSpecificHandEvent event) {
        Minecraft client = Minecraft.getMinecraft();
        if (client.player == null
                || !ItemBundle.isBundle(event.getItemStack())
                || !client.player.isHandActive()
                || client.player.getActiveHand() != event.getHand()) {
            return;
        }
        EnumHandSide arm = event.getHand() == EnumHand.MAIN_HAND
                ? client.player.getPrimaryHand()
                : client.player.getPrimaryHand().opposite();
        boolean right = arm == EnumHandSide.RIGHT;
        int sign = right ? 1 : -1;
        float swing = event.getSwingProgress();
        float swingRoot = MathHelper.sqrt(swing) * (float) Math.PI;
        float rotation = MathHelper.sin(swingRoot);
        GlStateManager.pushMatrix();
        GlStateManager.translate(sign * 0.56F,
                -0.52F - 0.6F * event.getEquipProgress(), -0.72F);
        GlStateManager.translate(-0.4F * sign * rotation,
                0.2F * MathHelper.sin(swingRoot * 2.0F),
                -0.2F * MathHelper.sin(swing * (float) Math.PI));
        GlStateManager.rotate(sign * (45.0F - 20.0F
                * MathHelper.sin(swing * swing * (float) Math.PI)),
                0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(sign * rotation * -20.0F,
                0.0F, 0.0F, 1.0F);
        GlStateManager.rotate(rotation * -80.0F,
                1.0F, 0.0F, 0.0F);
        GlStateManager.rotate(sign * -45.0F,
                0.0F, 1.0F, 0.0F);
        client.getItemRenderer().renderItemSide(client.player,
                event.getItemStack(), right
                        ? ItemCameraTransforms.TransformType
                        .FIRST_PERSON_RIGHT_HAND
                        : ItemCameraTransforms.TransformType
                        .FIRST_PERSON_LEFT_HAND,
                !right);
        GlStateManager.popMatrix();
        event.setCanceled(true);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void reserveGrid(ItemTooltipEvent event) {
        if (!ItemBundle.isBundle(event.getItemStack())) {
            return;
        }
        int size = ItemBundle.contents(event.getItemStack()).size();
        FontRenderer font = Minecraft.getMinecraft().fontRenderer;
        List<String> lines = event.getToolTip();
        lines.addAll(Math.min(1, lines.size()), Collections.nCopies(
                tooltipLines(size, font), GRID_SPACE));
    }

    @SubscribeEvent
    public static void drawGrid(RenderTooltipEvent.PostText event) {
        ItemStack bundle = event.getStack();
        if (!ItemBundle.isBundle(bundle)) {
            return;
        }
        List<String> lines = event.getLines();
        int gridLine = 0;
        while (gridLine < lines.size()
                && !GRID_SPACE.equals(
                TextFormatting.getTextWithoutFormattingCodes(
                        lines.get(gridLine)))) {
            gridLine++;
        }
        if (gridLine == lines.size()) {
            return;
        }
        List<ItemStack> stacks = ItemBundle.contents(bundle);
        Minecraft client = Minecraft.getMinecraft();
        FontRenderer font = event.getFontRenderer();
        int shown = ItemBundle.previewSize(stacks.size());
        int rows = gridRows(stacks.size());
        int selected = ItemBundle.selected(bundle, stacks.size());
        boolean overflow = stacks.size() > 12;
        int x = event.getX() + (event.getWidth() - WIDTH) / 2;
        int y = event.getY() + gridLine * 10 + 2;
        RenderItem renderer = client.getRenderItem();
        float depth = renderer.zLevel;
        renderer.zLevel = 400.0F;
        for (int index = 0; index < shown; index++) {
            int cell = index + (overflow ? 1 : 0);
            int left = x + WIDTH - (cell % COLUMNS + 1) * CELL;
            int top = y + (rows - 1 - cell / COLUMNS) * CELL;
            int stackIndex = shown - 1 - index;
            ItemStack stack = stacks.get(stackIndex);
            drawSprite(stackIndex == selected
                            ? HIGHLIGHT_BACK : SLOT,
                    left, top, CELL, CELL, CELL, 0);
            GlStateManager.disableLighting();
            RenderHelper.enableGUIStandardItemLighting();
            renderer.renderItemAndEffectIntoGUI(stack,
                    left + 4, top + 4);
            renderer.renderItemOverlays(font, stack,
                    left + 4, top + 4);
            if (stackIndex == selected) {
                drawSprite(HIGHLIGHT_FRONT, left, top,
                        CELL, CELL, CELL, 0);
            }
        }
        RenderHelper.disableStandardItemLighting();
        GlStateManager.disableDepth();
        if (overflow) {
            int hidden = 0;
            for (int index = shown; index < stacks.size(); index++) {
                hidden += stacks.get(index).getCount();
            }
            drawCentered(font, "+" + hidden,
                    x + WIDTH - 12,
                    y + (rows - 1) * CELL + 10);
        }
        int contentHeight = rows * CELL;
        if (stacks.isEmpty()) {
            for (String line : emptyDescription(font)) {
                font.drawString(line, x, y + contentHeight,
                        0xAAAAAA);
                contentHeight += font.FONT_HEIGHT;
            }
        }
        int progressY = y + contentHeight + 4;
        int progressWidth = ItemBundle.progressWidth(stacks);
        if (progressWidth > 0) {
            drawSprite(progressWidth == 94
                            ? PROGRESS_FULL : PROGRESS_FILL,
                    x + 1, progressY, progressWidth,
                    PROGRESS_HEIGHT, 6, 2);
        }
        drawSprite(PROGRESS_BORDER, x, progressY, WIDTH,
                PROGRESS_HEIGHT, 12, 2);
        if (stacks.isEmpty() || progressWidth == 94) {
            drawCentered(font, I18n.format(BUNDLE_TEXT
                            + (stacks.isEmpty() ? "empty" : "full")),
                    x + WIDTH / 2, progressY + 3);
        }
        renderer.zLevel = depth;
        GlStateManager.enableDepth();
        if (selected >= 0) {
            ItemStack stack = stacks.get(selected);
            String name = stack.getRarity().color
                    + stack.getDisplayName() + TextFormatting.RESET;
            ScaledResolution screen = new ScaledResolution(client);
            int nameY = event.getY() >= 22
                    ? event.getY() - 6
                    : event.getY() + event.getHeight() + 22;
            GuiUtils.drawHoveringText(ItemStack.EMPTY,
                    Collections.singletonList(name),
                    (int) (x + (WIDTH - font.getStringWidth(name))
                            / 2.0F - 12.0F),
                    nameY, screen.getScaledWidth(),
                    screen.getScaledHeight(), -1, font);
        }
    }

    private static int gridRows(int size) {
        return (Math.min(size, 12) + COLUMNS - 1) / COLUMNS;
    }

    private static List<String> emptyDescription(FontRenderer font) {
        return font.listFormattedStringToWidth(I18n.format(
                BUNDLE_TEXT + "empty.description"), WIDTH);
    }

    private static int tooltipLines(int size, FontRenderer font) {
        int height = size == 0
                ? emptyDescription(font).size() * font.FONT_HEIGHT
                : gridRows(size) * CELL;
        return (height + PROGRESS_HEIGHT + 17) / 10;
    }

    private static void drawCentered(FontRenderer font, String text,
                                     int x, int y) {
        font.drawStringWithShadow(text,
                x - font.getStringWidth(text) / 2.0F,
                y, 0xFFFFFF);
    }

    private static void drawSprite(ResourceLocation texture,
                                   int left, int top, int width,
                                   int height, int size, int border) {
        Minecraft.getMinecraft().getTextureManager()
                .bindTexture(texture);
        GlStateManager.disableLighting();
        GlStateManager.disableDepth();
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder buffer = tessellator.getBuffer();
        buffer.begin(7, DefaultVertexFormats.POSITION_TEX);
        if (border == 0) {
            spriteQuad(buffer, left, top, width, height, 0, 0,
                    size);
        } else {
            int horizontalBorder = Math.min(border, width / 2);
            int verticalBorder = Math.min(border, height / 2);
            int innerWidth = width - 2 * horizontalBorder;
            int innerHeight = height - 2 * verticalBorder;
            spriteQuad(buffer, left, top, horizontalBorder,
                    verticalBorder, 0, 0, size);
            spriteQuad(buffer, left + horizontalBorder, top,
                    innerWidth, verticalBorder, border, 0, size);
            spriteQuad(buffer, left + width - horizontalBorder,
                    top, horizontalBorder, verticalBorder,
                    size - horizontalBorder, 0, size);
            spriteQuad(buffer, left, top + verticalBorder,
                    horizontalBorder, innerHeight, 0, border, size);
            spriteQuad(buffer, left + horizontalBorder,
                    top + verticalBorder, innerWidth, innerHeight,
                    border, border, size);
            spriteQuad(buffer, left + width - horizontalBorder,
                    top + verticalBorder, horizontalBorder,
                    innerHeight, size - horizontalBorder, border,
                    size);
            spriteQuad(buffer, left, top + height - verticalBorder,
                    horizontalBorder, verticalBorder, 0,
                    size - verticalBorder, size);
            spriteQuad(buffer, left + horizontalBorder,
                    top + height - verticalBorder, innerWidth,
                    verticalBorder, border, size - verticalBorder,
                    size);
            spriteQuad(buffer, left + width - horizontalBorder,
                    top + height - verticalBorder, horizontalBorder,
                    verticalBorder, size - horizontalBorder,
                    size - verticalBorder, size);
        }
        tessellator.draw();
        GlStateManager.disableBlend();
    }

    private static void spriteQuad(BufferBuilder buffer, int x, int y,
                                   int width, int height, int u, int v,
                                   int size) {
        double u0 = (double) u / size;
        double v0 = (double) v / size;
        double u1 = (double) (u + width) / size;
        double v1 = (double) (v + height) / size;
        buffer.pos(x, y + height, 400.0D)
                .tex(u0, v1).endVertex();
        buffer.pos(x + width, y + height, 400.0D)
                .tex(u1, v1).endVertex();
        buffer.pos(x + width, y, 400.0D)
                .tex(u1, v0).endVertex();
        buffer.pos(x, y, 400.0D)
                .tex(u0, v0).endVertex();
    }

    @SubscribeEvent
    public static void updateHoveredSlot(
            GuiScreenEvent.DrawScreenEvent.Post event) {
        if (!(event.getGui() instanceof GuiContainer)) {
            return;
        }
        GuiContainer gui = (GuiContainer) event.getGui();
        Slot slot = gui.getSlotUnderMouse();
        if (hoveredGui != gui || hoveredSlot != slot) {
            clearSelection();
            hoveredGui = gui;
            hoveredSlot = slot;
        }
        Minecraft client = Minecraft.getMinecraft();
        if (client.player != null
                && !client.player.inventory.getItemStack().isEmpty()
                && slot != null
                && ItemBundle.isBundle(slot.getStack())) {
            GuiUtils.drawHoveringText(slot.getStack(),
                    slot.getStack().getTooltip(client.player,
                            client.gameSettings.advancedItemTooltips
                                    ? ITooltipFlag.TooltipFlags.ADVANCED
                                    : ITooltipFlag.TooltipFlags.NORMAL),
                    event.getMouseX(), event.getMouseY(),
                    gui.width, gui.height, -1,
                    client.fontRenderer);
        }
    }

    @SubscribeEvent
    public static void closeContainer(GuiOpenEvent event) {
        if (hoveredGui != event.getGui()) {
            clearSelection();
        }
    }

    private static void clearSelection() {
        if (hoveredSlot != null) {
            select(hoveredGui, hoveredSlot, -1);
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
        GuiContainer gui = (GuiContainer) event.getGui();
        Slot slot = gui.getSlotUnderMouse();
        if (slot == null || !ItemBundle.isBundle(slot.getStack())) {
            return;
        }
        ItemStack bundle = slot.getStack();
        int size = ItemBundle.contents(bundle).size();
        int shown = ItemBundle.previewSize(size);
        if (shown == 0) {
            return;
        }
        int current = ItemBundle.selected(bundle, size);
        int selection = Math.floorMod(
                Math.max(-1, current - Integer.signum(wheel)),
                shown);
        if (canSelect(gui, slot)) {
            select(gui, slot, selection);
            event.setCanceled(true);
        }
    }

    private static boolean canSelect(GuiContainer gui, Slot slot) {
        EntityPlayerSP player = Minecraft.getMinecraft().player;
        return player != null && !player.isSpectator()
                && slot.canTakeStack(player)
                && slot.isItemValid(slot.getStack())
                && (gui instanceof GuiContainerCreative
                ? slot.inventory == player.inventory
                : gui.inventorySlots == player.openContainer);
    }

    private static void select(GuiContainer gui, Slot slot,
                               int index) {
        if (!canSelect(gui, slot)
                || !ItemBundle.select(slot.getStack(), index)) {
            return;
        }
        Minecraft client = Minecraft.getMinecraft();
        EntityPlayerSP player = client.player;
        Container container = gui.inventorySlots;
        if (gui instanceof GuiContainerCreative) {
            for (Slot inventorySlot
                    : player.openContainer.inventorySlots) {
                if (inventorySlot.inventory != slot.inventory
                        || inventorySlot.getSlotIndex()
                        != slot.getSlotIndex()) {
                    continue;
                }
                client.playerController.sendSlotPacket(
                        slot.getStack(), inventorySlot.slotNumber);
                break;
            }
        } else {
            BundleNetwork.sendScroll(container.windowId,
                    slot.slotNumber, index);
        }
    }
}
