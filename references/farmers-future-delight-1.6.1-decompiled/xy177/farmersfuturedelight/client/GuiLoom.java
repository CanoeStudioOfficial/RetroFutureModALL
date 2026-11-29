/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.audio.ISound
 *  net.minecraft.client.audio.PositionedSoundRecord
 *  net.minecraft.client.gui.inventory.GuiContainer
 *  net.minecraft.client.renderer.BannerTextures
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.inventory.Container
 *  net.minecraft.inventory.Slot
 *  net.minecraft.item.EnumDyeColor
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.tileentity.BannerPattern
 *  net.minecraft.tileentity.TileEntityBanner
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  org.lwjgl.input.Mouse
 */
package xy177.farmersfuturedelight.client;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.BannerTextures;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.BannerPattern;
import net.minecraft.tileentity.TileEntityBanner;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import org.lwjgl.input.Mouse;
import xy177.farmersfuturedelight.common.inventory.ContainerLoom;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class GuiLoom
extends GuiContainer {
    private static final ResourceLocation BACKGROUND = new ResourceLocation("farmers_future_delight", "textures/gui/container/loom.png");
    private static final ResourceLocation PATTERN = new ResourceLocation("farmers_future_delight", "textures/gui/sprites/container/loom/pattern.png");
    private static final ResourceLocation PATTERN_HIGHLIGHTED = new ResourceLocation("farmers_future_delight", "textures/gui/sprites/container/loom/pattern_highlighted.png");
    private static final ResourceLocation PATTERN_SELECTED = new ResourceLocation("farmers_future_delight", "textures/gui/sprites/container/loom/pattern_selected.png");
    private static final ResourceLocation SCROLLER = new ResourceLocation("farmers_future_delight", "textures/gui/sprites/container/loom/scroller.png");
    private static final ResourceLocation SCROLLER_DISABLED = new ResourceLocation("farmers_future_delight", "textures/gui/sprites/container/loom/scroller_disabled.png");
    private static final ResourceLocation ERROR = new ResourceLocation("farmers_future_delight", "textures/gui/sprites/container/loom/error.png");
    private static final ResourceLocation PATTERN_SLOT = new ResourceLocation("farmers_future_delight", "textures/gui/sprites/container/slot/banner_pattern.png");
    private static final ResourceLocation BANNER_SLOT = new ResourceLocation("farmers_future_delight", "textures/gui/sprites/container/slot/banner.png");
    private static final ResourceLocation DYE_SLOT = new ResourceLocation("farmers_future_delight", "textures/gui/sprites/container/slot/dye.png");
    private static final ResourceLocation[] EMPTY_SLOTS = new ResourceLocation[]{BANNER_SLOT, DYE_SLOT, PATTERN_SLOT};
    private static final Map<BannerPattern, ResourceLocation> PATTERN_TEXTURES = new EnumMap<BannerPattern, ResourceLocation>(BannerPattern.class);
    private final ContainerLoom container;
    private int patternOffset;

    public GuiLoom(ContainerLoom container) {
        super((Container)container);
        this.container = container;
        this.field_146999_f = 176;
        this.field_147000_g = 166;
    }

    public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }

    protected void func_146979_b(int mouseX, int mouseY) {
        this.field_146289_q.func_78276_b(I18n.func_135052_a((String)"container.farmers_future_delight.loom", (Object[])new Object[0]), 8, 4, 0x404040);
        this.field_146289_q.func_78276_b(I18n.func_135052_a((String)"container.inventory", (Object[])new Object[0]), 8, this.field_147000_g - 94, 0x404040);
    }

    protected void func_146976_a(float partialTicks, int mouseX, int mouseY) {
        GlStateManager.func_179140_f();
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(BACKGROUND);
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        for (int index = 0; index < EMPTY_SLOTS.length; ++index) {
            Slot slot = this.container.func_75139_a(index);
            if (slot.func_75216_d()) continue;
            this.field_146297_k.func_110434_K().func_110577_a(EMPTY_SLOTS[index]);
            GuiLoom.func_146110_a((int)(this.field_147003_i + slot.field_75223_e), (int)(this.field_147009_r + slot.field_75221_f), (float)0.0f, (float)0.0f, (int)16, (int)16, (float)16.0f, (float)16.0f);
        }
        this.drawPatternSelector(mouseX, mouseY);
        ItemStack output = this.container.func_75139_a(3).func_75211_c();
        if (!output.func_190926_b()) {
            this.drawBanner(output, this.field_147003_i + 141, this.field_147009_r + 8, 20, 40);
        } else if (this.hasMaxPatterns()) {
            this.field_146297_k.func_110434_K().func_110577_a(ERROR);
            GuiLoom.func_146110_a((int)(this.field_147003_i + 138), (int)(this.field_147009_r + 52), (float)0.0f, (float)0.0f, (int)26, (int)26, (float)26.0f, (float)26.0f);
        }
    }

    private void drawPatternSelector(int mouseX, int mouseY) {
        List<BannerPattern> patterns = this.container.getSelectablePatterns();
        int scrollRows = Math.max(0, (patterns.size() + 3) / 4 - 4);
        this.patternOffset = Math.min(this.patternOffset, scrollRows * 4);
        boolean displayPatterns = this.displaysPatterns();
        int visibleCount = displayPatterns ? Math.min(16, patterns.size() - this.patternOffset) : 0;
        int left = this.field_147003_i + 60;
        int top = this.field_147009_r + 13;
        for (int visibleIndex = 0; visibleIndex < visibleCount; ++visibleIndex) {
            boolean hovered;
            int patternIndex = this.patternOffset + visibleIndex;
            int x = left + visibleIndex % 4 * 14;
            int y = top + visibleIndex / 4 * 14;
            boolean selected = patternIndex == this.container.getSelectedIndex();
            boolean bl = hovered = mouseX >= x && mouseX < x + 14 && mouseY >= y && mouseY < y + 14;
            ResourceLocation frame = selected ? PATTERN_SELECTED : (hovered ? PATTERN_HIGHLIGHTED : PATTERN);
            this.field_146297_k.func_110434_K().func_110577_a(frame);
            GuiLoom.func_146110_a((int)x, (int)y, (float)0.0f, (float)0.0f, (int)14, (int)14, (float)14.0f, (float)14.0f);
            this.drawPattern(patterns.get(patternIndex), x + 4, y + 2);
        }
        boolean hasMore = displayPatterns && scrollRows > 0;
        this.field_146297_k.func_110434_K().func_110577_a(hasMore ? SCROLLER : SCROLLER_DISABLED);
        int thumbOffset = !hasMore ? 0 : (int)(41.0f * (float)this.patternOffset / (float)(scrollRows * 4));
        GuiLoom.func_146110_a((int)(this.field_147003_i + 119), (int)(top + thumbOffset), (float)0.0f, (float)0.0f, (int)12, (int)15, (float)12.0f, (float)15.0f);
    }

    private boolean hasMaxPatterns() {
        NBTTagCompound data = this.container.getBanner().func_179543_a("BlockEntityTag");
        return TileEntityBanner.func_175113_c((ItemStack)this.container.getBanner()) >= this.container.getLayerLimit();
    }

    private boolean displaysPatterns() {
        return !this.container.getBanner().func_190926_b() && !this.container.getDye().func_190926_b() && this.container.func_75139_a(1).func_75214_a(this.container.getDye()) && !this.hasMaxPatterns() && !this.container.getSelectablePatterns().isEmpty();
    }

    private void drawPattern(BannerPattern pattern, int x, int y) {
        ResourceLocation texture = PATTERN_TEXTURES.get(pattern);
        if (texture == null && (texture = BannerTextures.field_178466_c.func_187478_a("ffd_loom_" + pattern.func_190993_b(), Arrays.asList(BannerPattern.BASE, pattern), Arrays.asList(EnumDyeColor.GRAY, EnumDyeColor.WHITE))) != null) {
            PATTERN_TEXTURES.put(pattern, texture);
        }
        if (texture != null) {
            this.field_146297_k.func_110434_K().func_110577_a(texture);
            GuiLoom.func_152125_a((int)x, (int)y, (float)0.0f, (float)1.0f, (int)21, (int)40, (int)5, (int)10, (float)64.0f, (float)64.0f);
        }
    }

    private void drawBanner(ItemStack stack, int x, int y, int width, int height) {
        int index;
        NBTTagCompound blockTag = stack.func_179543_a("BlockEntityTag");
        int baseColor = blockTag != null && blockTag.func_150297_b("Base", 3) ? blockTag.func_74762_e("Base") : stack.func_77960_j();
        ArrayList<BannerPattern> patterns = new ArrayList<BannerPattern>();
        ArrayList<EnumDyeColor> colors = new ArrayList<EnumDyeColor>();
        patterns.add(BannerPattern.BASE);
        colors.add(EnumDyeColor.func_176766_a((int)baseColor));
        if (blockTag != null) {
            NBTTagList layers = blockTag.func_150295_c("Patterns", 10);
            for (index = 0; index < layers.func_74745_c(); ++index) {
                NBTTagCompound layer = layers.func_150305_b(index);
                BannerPattern pattern = BannerPattern.func_190994_a((String)layer.func_74779_i("Pattern"));
                if (pattern == null) continue;
                patterns.add(pattern);
                colors.add(EnumDyeColor.func_176766_a((int)layer.func_74762_e("Color")));
            }
        }
        StringBuilder textureKey = new StringBuilder("ffd_loom_preview_");
        for (index = 0; index < patterns.size(); ++index) {
            textureKey.append(((BannerPattern)patterns.get(index)).func_190993_b()).append(((EnumDyeColor)colors.get(index)).func_176767_b()).append('_');
        }
        ResourceLocation texture = BannerTextures.field_178466_c.func_187478_a(textureKey.toString(), patterns, colors);
        if (texture != null) {
            this.field_146297_k.func_110434_K().func_110577_a(texture);
            GuiLoom.func_152125_a((int)x, (int)y, (float)1.0f, (float)1.0f, (int)20, (int)40, (int)width, (int)height, (float)64.0f, (float)64.0f);
        }
    }

    protected void func_73864_a(int mouseX, int mouseY, int mouseButton) throws IOException {
        int listX = mouseX - this.field_147003_i - 60;
        int listY = mouseY - this.field_147009_r - 13;
        if (this.displaysPatterns() && mouseButton == 0 && listX >= 0 && listX < 56 && listY >= 0 && listY < 56) {
            int visibleIndex = listY / 14 * 4 + listX / 14;
            int patternIndex = this.patternOffset + visibleIndex;
            if (this.container.func_75140_a((EntityPlayer)this.field_146297_k.field_71439_g, patternIndex)) {
                this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a((SoundEvent)FFDSounds.LOOM_SELECT_PATTERN, (float)1.0f));
                this.field_146297_k.field_71442_b.func_78756_a(this.container.field_75152_c, patternIndex);
            }
            return;
        }
        if (this.displaysPatterns() && mouseButton == 0 && listX >= 59 && listX < 71 && listY >= 0 && listY < 56) {
            int maxRow = Math.max(0, (this.container.getSelectablePatterns().size() + 3) / 4 - 4);
            int row = Math.round((float)((listY - 7) * maxRow) / 41.0f);
            this.patternOffset = Math.max(0, Math.min(maxRow, row)) * 4;
            return;
        }
        super.func_73864_a(mouseX, mouseY, mouseButton);
    }

    public void func_146274_d() throws IOException {
        int wheel = Mouse.getEventDWheel();
        if (wheel != 0) {
            int mouseX = Mouse.getX() * this.field_146294_l / this.field_146297_k.field_71443_c;
            int mouseY = this.field_146295_m - Mouse.getY() * this.field_146295_m / this.field_146297_k.field_71440_d - 1;
            int listX = mouseX - this.field_147003_i - 60;
            int listY = mouseY - this.field_147009_r - 13;
            if (this.displaysPatterns() && listX >= 0 && listX < 56 && listY >= 0 && listY < 56) {
                int direction = wheel > 0 ? -1 : 1;
                int maxOffset = Math.max(0, (this.container.getSelectablePatterns().size() + 3) / 4 - 4) * 4;
                this.patternOffset = Math.max(0, Math.min(maxOffset, this.patternOffset + direction * 4));
                return;
            }
        }
        super.func_146274_d();
    }
}

