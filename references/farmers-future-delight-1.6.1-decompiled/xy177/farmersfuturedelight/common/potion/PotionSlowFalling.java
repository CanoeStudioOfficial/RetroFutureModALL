/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.potion.Potion
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.common.potion;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class PotionSlowFalling
extends Potion {
    private static final ResourceLocation ICON = new ResourceLocation("farmers_future_delight", "textures/mob_effect/slow_falling.png");

    public PotionSlowFalling() {
        super(false, 15978425);
        this.func_76390_b("effect.farmers_future_delight.slow_falling");
        this.func_188413_j();
    }

    public void func_76394_a(EntityLivingBase entity, int amplifier) {
        entity.field_70143_R = 0.0f;
    }

    public boolean func_76397_a(int duration, int amplifier) {
        return true;
    }

    @SideOnly(value=Side.CLIENT)
    public void renderInventoryEffect(PotionEffect effect, Gui gui, int x, int y, float z) {
        PotionSlowFalling.drawIcon(x + 6, y + 7, 1.0f);
    }

    @SideOnly(value=Side.CLIENT)
    public void renderHUDEffect(PotionEffect effect, Gui gui, int x, int y, float z, float alpha) {
        PotionSlowFalling.drawIcon(x + 3, y + 3, alpha);
    }

    @SideOnly(value=Side.CLIENT)
    private static void drawIcon(int x, int y, float alpha) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(ICON);
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)alpha);
        Gui.func_146110_a((int)x, (int)y, (float)0.0f, (float)0.0f, (int)18, (int)18, (float)18.0f, (float)18.0f);
    }
}

