package com.canoestudio.retrofuturethewildupdate.potion;

import javax.annotation.Nullable;

import com.canoestudio.retrofuturethewildupdate.WildPotions;
import com.canoestudio.retrofuturethewildupdate.Tags;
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

public final class PotionDarkness extends Potion {
    private static final ResourceLocation ICON = new ResourceLocation(Tags.MOD_ID,
            "textures/mob_effect/darkness.png");

    public PotionDarkness() {
        super(true, 2696993);
        setPotionName("effect.retrofuturethewildupdate.darkness");
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void renderInventoryEffect(PotionEffect effect, Gui gui,
                                      int x, int y, float z) {
        drawIcon(x + 6, y + 7, 1.0F);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void renderHUDEffect(PotionEffect effect, Gui gui,
                                int x, int y, float z, float alpha) {
        drawIcon(x + 3, y + 3, alpha);
    }

    @SideOnly(Side.CLIENT)
    private static void drawIcon(int x, int y, float alpha) {
        Minecraft.getMinecraft().getTextureManager().bindTexture(ICON);
        GlStateManager.color(1.0F, 1.0F, 1.0F, alpha);
        Gui.drawModalRectWithCustomSizedTexture(x, y, 0.0F, 0.0F,
                18, 18, 18.0F, 18.0F);
    }

    public static void applyAround(WorldServer world, Vec3d position,
                                   @Nullable Entity source, int radius) {
        for (EntityPlayer player : world.playerEntities) {
            PotionEffect active = player.getActivePotionEffect(WildPotions.DARKNESS);
            if (player.isCreative() || player.isSpectator() || !player.isEntityAlive()
                    || source != null && source.isOnSameTeam(player)
                    || player.getDistanceSq(position.x, position.y, position.z)
                            >= radius * radius
                    || active != null && active.getDuration() >= 200) {
                continue;
            }
            player.addPotionEffect(new PotionEffect(WildPotions.DARKNESS, 260, 0,
                    false, false));
        }
    }
}
