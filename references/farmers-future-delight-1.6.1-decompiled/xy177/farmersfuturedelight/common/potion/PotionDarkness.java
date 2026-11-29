/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Gui
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.potion.Potion
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.common.potion;

import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.common.registry.FFDPotions;

public final class PotionDarkness
extends Potion {
    private static final ResourceLocation ICON = new ResourceLocation("farmers_future_delight", "textures/mob_effect/darkness.png");

    public PotionDarkness() {
        super(true, 2696993);
        this.func_76390_b("effect.farmers_future_delight.darkness");
    }

    @SideOnly(value=Side.CLIENT)
    public void renderInventoryEffect(PotionEffect effect, Gui gui, int left, int top, float depth) {
        PotionDarkness.drawIcon(left + 6, top + 7, 1.0f);
    }

    @SideOnly(value=Side.CLIENT)
    public void renderHUDEffect(PotionEffect effect, Gui gui, int left, int top, float depth, float alpha) {
        PotionDarkness.drawIcon(left + 3, top + 3, alpha);
    }

    @SideOnly(value=Side.CLIENT)
    private static void drawIcon(int left, int top, float alpha) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(ICON);
        GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)alpha);
        Gui.func_146110_a((int)left, (int)top, (float)0.0f, (float)0.0f, (int)18, (int)18, (float)18.0f, (float)18.0f);
    }

    public static void applyAround(WorldServer world, Vec3d position, @Nullable Entity source, int radius) {
        for (EntityPlayer player : world.field_73010_i) {
            PotionEffect active;
            if (player.func_184812_l_() || player.func_175149_v() || !player.func_70089_S() || source != null && source.func_184191_r((Entity)player) || player.func_70092_e(position.field_72450_a, position.field_72448_b, position.field_72449_c) >= (double)(radius * radius) || (active = player.func_70660_b(FFDPotions.DARKNESS)) != null && active.func_76459_b() >= 200) continue;
            player.func_70690_d(new PotionEffect(FFDPotions.DARKNESS, 260, 0, false, false));
        }
    }
}

