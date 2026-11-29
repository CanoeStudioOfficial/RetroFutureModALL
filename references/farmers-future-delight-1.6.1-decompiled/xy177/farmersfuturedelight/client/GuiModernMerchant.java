/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.audio.ISound
 *  net.minecraft.client.audio.PositionedSoundRecord
 *  net.minecraft.client.gui.GuiMerchant
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.gui.inventory.GuiContainer
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.client.resources.I18n
 *  net.minecraft.entity.IMerchant
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.SoundEvents
 *  net.minecraft.inventory.ContainerMerchant
 *  net.minecraft.inventory.Slot
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.village.MerchantRecipe
 *  net.minecraft.village.MerchantRecipeList
 *  org.lwjgl.input.Mouse
 */
package xy177.farmersfuturedelight.client;

import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.GuiMerchant;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.IMerchant;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.ContainerMerchant;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.MathHelper;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;
import org.lwjgl.input.Mouse;
import xy177.farmersfuturedelight.common.network.FFDNetwork;
import xy177.farmersfuturedelight.common.network.PacketMerchantState;

public final class GuiModernMerchant
extends GuiContainer {
    private static final ResourceLocation BACKGROUND = new ResourceLocation("farmers_future_delight", "textures/gui/container/modern_villager.png");
    private static final int[] LEVEL_XP = new int[]{0, 10, 70, 150, 250};
    private final IMerchant merchant;
    private PacketMerchantState state;
    private MerchantRecipeList offers;
    private int selection;
    private int scroll;
    private boolean dragging;

    private GuiModernMerchant(GuiMerchant original, PacketMerchantState state) {
        super(original.field_147002_h);
        this.merchant = original.func_147035_g();
        this.field_146999_f = 276;
        this.field_147000_g = 166;
        for (int index = 0; index < this.field_147002_h.field_75151_b.size(); ++index) {
            Slot slot = (Slot)this.field_147002_h.field_75151_b.get(index);
            slot.field_75223_e += 100;
            if (index >= 3) continue;
            slot.field_75221_f -= 16;
        }
        this.update(state);
    }

    public static void receive(PacketMerchantState packet) {
        Minecraft client = Minecraft.func_71410_x();
        if (client.field_71439_g == null || client.field_71439_g.field_71070_bA.field_75152_c != packet.getWindowId()) {
            return;
        }
        if (client.field_71462_r instanceof GuiModernMerchant) {
            ((GuiModernMerchant)client.field_71462_r).update(packet);
        } else if (client.field_71462_r != null && client.field_71462_r.getClass() == GuiMerchant.class) {
            GuiModernMerchant screen = new GuiModernMerchant((GuiMerchant)client.field_71462_r, packet);
            client.func_147108_a((GuiScreen)screen);
            screen.merchant.func_70932_a_((EntityPlayer)client.field_71439_g);
        }
    }

    private void update(PacketMerchantState packet) {
        this.state = packet;
        this.offers = new MerchantRecipeList(packet.getOffers());
        this.merchant.func_70930_a(this.offers);
        this.selection = MathHelper.func_76125_a((int)this.selection, (int)0, (int)Math.max(0, this.offers.size() - 1));
        this.scroll = MathHelper.func_76125_a((int)this.scroll, (int)0, (int)Math.max(0, this.offers.size() - 7));
        ((ContainerMerchant)this.field_147002_h).func_75175_c(this.selection);
    }

    public void func_73863_a(int mouseX, int mouseY, float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
        int localX = mouseX - this.field_147003_i;
        int localY = mouseY - this.field_147009_r;
        int row = (localY - 18) / 20;
        if (localY >= 18 && row < 7 && row + this.scroll < this.offers.size()) {
            ItemStack hovered;
            MerchantRecipe offer = (MerchantRecipe)this.offers.get(row + this.scroll);
            ItemStack itemStack = localX >= 10 && localX < 35 ? offer.func_77394_a() : (localX >= 40 && localX < 57 ? offer.func_77396_b() : (hovered = localX >= 73 && localX < 90 ? offer.func_77397_d() : ItemStack.field_190927_a));
            if (!hovered.func_190926_b()) {
                this.func_146285_a(hovered, mouseX, mouseY);
            }
        }
        if (!this.offers.isEmpty() && ((MerchantRecipe)this.offers.get(this.selection)).func_82784_g() && this.state.showsProgress() && localX >= 186 && localX < 208 && localY >= 35 && localY < 56) {
            this.func_146279_a(I18n.func_135052_a((String)"ffd.merchant.deprecated", (Object[])new Object[0]), mouseX, mouseY);
        }
    }

    protected void func_146979_b(int mouseX, int mouseY) {
        String title = this.merchant.func_145748_c_().func_150260_c();
        if (this.state.showsProgress() && this.state.getLevel() >= 1 && this.state.getLevel() <= 5) {
            title = I18n.func_135052_a((String)"ffd.merchant.title", (Object[])new Object[]{title, I18n.func_135052_a((String)("ffd.merchant.level." + this.state.getLevel()), (Object[])new Object[0])});
        }
        this.field_146289_q.func_78276_b(title, 187 - this.field_146289_q.func_78256_a(title) / 2, 6, 0x404040);
        String trades = I18n.func_135052_a((String)"ffd.merchant.trades", (Object[])new Object[0]);
        this.field_146289_q.func_78276_b(trades, 48 - this.field_146289_q.func_78256_a(trades) / 2, 6, 0x404040);
        this.field_146289_q.func_78276_b(I18n.func_135052_a((String)"container.inventory", (Object[])new Object[0]), 107, 72, 0x404040);
    }

    protected void func_146976_a(float partialTicks, int mouseX, int mouseY) {
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(BACKGROUND);
        GuiModernMerchant.func_146110_a((int)this.field_147003_i, (int)this.field_147009_r, (float)0.0f, (float)0.0f, (int)this.field_146999_f, (int)this.field_147000_g, (float)512.0f, (float)256.0f);
        boolean canScroll = this.offers.size() > 7;
        int handle = canScroll ? (int)(113.0f * (float)this.scroll / (float)(this.offers.size() - 7)) : 0;
        this.sprite(canScroll ? "scroller" : "scroller_disabled", this.field_147003_i + 94, this.field_147009_r + 18 + handle, 6, 27);
        if (!this.offers.isEmpty() && ((MerchantRecipe)this.offers.get(this.selection)).func_82784_g()) {
            this.sprite("out_of_stock", this.field_147003_i + 182, this.field_147009_r + 35, 28, 21);
        }
        this.drawExperience();
        NBTTagList metadata = this.state.getOffers().func_150295_c("Recipes", 10);
        for (int row = 0; row < 7 && row + this.scroll < this.offers.size(); ++row) {
            int top = this.field_147009_r + 18 + row * 20;
            boolean hovered = mouseX >= this.field_147003_i + 5 && mouseX < this.field_147003_i + 93 && mouseY >= top && mouseY < top + 20;
            this.drawButton(this.field_147003_i + 5, top, hovered);
            MerchantRecipe offer = (MerchantRecipe)this.offers.get(row + this.scroll);
            ItemStack cost = offer.func_77394_a();
            ItemStack base = cost.func_77946_l();
            base.func_190920_e(metadata.func_150305_b(row + this.scroll).func_74762_e("ffdBaseCost"));
            int itemY = top + 1;
            RenderHelper.func_74520_c();
            this.field_146296_j.func_180450_b(cost, this.field_147003_i + 10, itemY);
            if (base.func_190916_E() == cost.func_190916_E()) {
                this.field_146296_j.func_180453_a(this.field_146289_q, cost, this.field_147003_i + 10, itemY, null);
            } else {
                this.field_146296_j.func_180453_a(this.field_146289_q, base, this.field_147003_i + 10, itemY, base.func_190916_E() == 1 ? "1" : null);
                this.field_146296_j.func_180453_a(this.field_146289_q, cost, this.field_147003_i + 24, itemY, cost.func_190916_E() == 1 ? "1" : null);
            }
            this.renderStack(offer.func_77396_b(), this.field_147003_i + 40, itemY);
            this.renderStack(offer.func_77397_d(), this.field_147003_i + 73, itemY);
            RenderHelper.func_74518_a();
            if (base.func_190916_E() != cost.func_190916_E()) {
                this.sprite("discount_strikethrough", this.field_147003_i + 17, itemY + 12, 9, 2);
            }
            this.sprite(offer.func_82784_g() ? "trade_arrow_out_of_stock" : "trade_arrow", this.field_147003_i + 60, itemY + 3, 10, 9);
        }
    }

    private void renderStack(ItemStack stack, int left, int top) {
        if (stack.func_190926_b()) {
            return;
        }
        this.field_146296_j.func_180450_b(stack, left, top);
        this.field_146296_j.func_180453_a(this.field_146289_q, stack, left, top, null);
    }

    private void drawExperience() {
        int level = this.state.getLevel();
        if (!this.state.showsProgress() || level < 1 || level >= 5 || this.offers.isEmpty()) {
            return;
        }
        int left = this.field_147003_i + 136;
        int top = this.field_147009_r + 16;
        this.sprite("experience_bar_background", left, top, 102, 5);
        float scale = 102.0f / (float)(LEVEL_XP[level] - LEVEL_XP[level - 1]);
        int width = MathHelper.func_76125_a((int)MathHelper.func_76141_d((float)((float)(this.state.getExperience() - LEVEL_XP[level - 1]) * scale)), (int)0, (int)102);
        this.bindSprite("experience_bar_current");
        GuiModernMerchant.func_146110_a((int)left, (int)top, (float)0.0f, (float)0.0f, (int)width, (int)5, (float)102.0f, (float)5.0f);
        int gain = this.field_147002_h.func_75139_a(2).func_75216_d() ? this.state.getOffers().func_150295_c("Recipes", 10).func_150305_b(this.selection).func_74762_e("ffdExperience") : 0;
        int future = Math.min(102 - width, MathHelper.func_76141_d((float)((float)gain * scale)));
        if (future > 0) {
            this.bindSprite("experience_bar_result");
            GuiModernMerchant.func_146110_a((int)(left + width), (int)top, (float)width, (float)0.0f, (int)future, (int)5, (float)102.0f, (float)5.0f);
        }
    }

    private void drawButton(int left, int top, boolean hovered) {
        this.field_146297_k.func_110434_K().func_110577_a(new ResourceLocation("farmers_future_delight", "textures/gui/sprites/widget/button" + (hovered ? "_highlighted" : "") + ".png"));
        GuiModernMerchant.func_146110_a((int)left, (int)top, (float)0.0f, (float)0.0f, (int)44, (int)20, (float)200.0f, (float)20.0f);
        GuiModernMerchant.func_146110_a((int)(left + 44), (int)top, (float)156.0f, (float)0.0f, (int)44, (int)20, (float)200.0f, (float)20.0f);
    }

    private void sprite(String name, int left, int top, int width, int height) {
        this.bindSprite(name);
        GuiModernMerchant.func_146110_a((int)left, (int)top, (float)0.0f, (float)0.0f, (int)width, (int)height, (float)width, (float)height);
    }

    private void bindSprite(String name) {
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(new ResourceLocation("farmers_future_delight", "textures/gui/sprites/container/villager/" + name + ".png"));
    }

    protected void func_73864_a(int mouseX, int mouseY, int mouseButton) throws IOException {
        int left = mouseX - this.field_147003_i;
        int top = mouseY - this.field_147009_r;
        if (mouseButton == 0 && left >= 5 && left < 93 && top >= 18 && top < 158) {
            int index = (top - 18) / 20 + this.scroll;
            if (index < this.offers.size()) {
                this.selection = index;
                ((ContainerMerchant)this.field_147002_h).func_75175_c(index);
                FFDNetwork.selectMerchantTrade(this.field_147002_h.field_75152_c, index);
                this.field_146297_k.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a((SoundEvent)SoundEvents.field_187909_gi, (float)1.0f));
            }
            return;
        }
        if (mouseButton == 0 && this.offers.size() > 7 && left >= 94 && left < 100 && top >= 18 && top <= 158) {
            this.dragging = true;
            this.moveScroller(mouseY);
            return;
        }
        super.func_73864_a(mouseX, mouseY, mouseButton);
    }

    protected void func_146273_a(int mouseX, int mouseY, int clickedMouseButton, long timeSinceLastClick) {
        if (this.dragging) {
            this.moveScroller(mouseY);
        } else {
            super.func_146273_a(mouseX, mouseY, clickedMouseButton, timeSinceLastClick);
        }
    }

    protected void func_146286_b(int mouseX, int mouseY, int state) {
        this.dragging = false;
        super.func_146286_b(mouseX, mouseY, state);
    }

    private void moveScroller(int mouseY) {
        this.scroll = MathHelper.func_76125_a((int)Math.round(((float)(mouseY - this.field_147009_r - 18) - 13.5f) / 113.0f * (float)(this.offers.size() - 7)), (int)0, (int)Math.max(0, this.offers.size() - 7));
    }

    public void func_146274_d() throws IOException {
        super.func_146274_d();
        int wheel = Mouse.getEventDWheel();
        if (wheel != 0 && this.offers.size() > 7) {
            this.scroll = MathHelper.func_76125_a((int)(this.scroll - Integer.signum(wheel)), (int)0, (int)(this.offers.size() - 7));
        }
    }
}

