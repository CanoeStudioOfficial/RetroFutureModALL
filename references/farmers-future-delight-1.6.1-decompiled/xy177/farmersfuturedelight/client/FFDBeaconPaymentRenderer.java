/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.gui.inventory.GuiBeacon
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.RenderHelper
 *  net.minecraft.client.renderer.RenderItem
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.client.event.GuiScreenEvent$DrawScreenEvent$Post
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.inventory.GuiBeacon;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import xy177.farmersfuturedelight.common.registry.FFDItems;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class FFDBeaconPaymentRenderer {
    private static final ResourceLocation BACKGROUND = new ResourceLocation("minecraft", "textures/gui/container/beacon.png");

    private FFDBeaconPaymentRenderer() {
    }

    @SubscribeEvent
    public static void drawPayment(GuiScreenEvent.DrawScreenEvent.Post event) {
        if (!(event.getGui() instanceof GuiBeacon)) {
            return;
        }
        ItemStack payment = FFDItems.effectiveStack(FFDItems.NETHERITE_INGOT);
        if (payment.func_190926_b() || !payment.func_77973_b().isBeaconPayment(payment)) {
            return;
        }
        Minecraft minecraft = Minecraft.func_71410_x();
        int left = (event.getGui().field_146294_l - 230) / 2;
        int top = (event.getGui().field_146295_m - 219) / 2;
        GlStateManager.func_179123_a();
        GlStateManager.func_179140_f();
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        minecraft.func_110434_K().func_110577_a(BACKGROUND);
        Gui.func_146110_a((int)(left + 36), (int)(top + 108), (float)58.0f, (float)108.0f, (int)5, (int)18, (float)256.0f, (float)256.0f);
        RenderHelper.func_74520_c();
        RenderItem renderer = minecraft.func_175599_af();
        float previousLevel = renderer.field_77023_b;
        renderer.field_77023_b = 100.0f;
        renderer.func_180450_b(payment, left + 20, top + 109);
        renderer.field_77023_b = previousLevel;
        RenderHelper.func_74518_a();
        GlStateManager.func_179099_b();
    }
}

