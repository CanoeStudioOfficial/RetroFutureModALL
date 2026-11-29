/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.renderer.GlStateManager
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
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public final class PotionRaidEffect
extends Potion {
    private final ResourceLocation icon;

    public PotionRaidEffect(String name, int color, boolean beneficial) {
        super(false, color);
        this.setRegistryName("farmers_future_delight", name);
        this.func_76390_b("effect.farmers_future_delight." + name);
        if (beneficial) {
            this.func_188413_j();
        }
        this.icon = new ResourceLocation("farmers_future_delight", "textures/mob_effect/" + name + ".png");
    }

    @SideOnly(value=Side.CLIENT)
    public void renderInventoryEffect(PotionEffect effect, Gui gui, int x, int y, float z) {
        this.drawIcon(x + 6, y + 7, 1.0f);
    }

    @SideOnly(value=Side.CLIENT)
    public void renderHUDEffect(PotionEffect effect, Gui gui, int x, int y, float z, float alpha) {
        this.drawIcon(x + 3, y + 3, alpha);
    }

    @SideOnly(value=Side.CLIENT)
    private void drawIcon(int x, int y, float alpha) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(this.icon);
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)alpha);
        Gui.func_146110_a((int)x, (int)y, (float)0.0f, (float)0.0f, (int)18, (int)18, (float)18.0f, (float)18.0f);
    }
}

