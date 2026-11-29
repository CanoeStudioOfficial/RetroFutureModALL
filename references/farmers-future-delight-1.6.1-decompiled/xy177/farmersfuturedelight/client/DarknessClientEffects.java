/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.GlStateManager$FogMode
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.init.MobEffects
 *  net.minecraft.util.math.MathHelper
 *  net.minecraftforge.client.event.EntityViewRenderEvent$FogColors
 *  net.minecraftforge.client.event.EntityViewRenderEvent$RenderFogEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$ClientTickEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.client;

import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.MobEffects;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.client.event.EntityViewRenderEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDPotions;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class DarknessClientEffects {
    private static final float FADE_PER_TICK = 0.05f;
    private static Entity camera;
    private static float previousStrength;
    private static float strength;

    private DarknessClientEffects() {
    }

    @SubscribeEvent
    public static void tick(TickEvent.ClientTickEvent event) {
        Entity view;
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        Minecraft minecraft = Minecraft.func_71410_x();
        Entity entity = view = minecraft.field_71441_e == null ? null : minecraft.func_175606_aa();
        if (view != camera) {
            camera = view;
            previousStrength = 0.0f;
            strength = 0.0f;
        }
        if (view == null || minecraft.func_147113_T()) {
            return;
        }
        boolean active = view instanceof EntityLivingBase && ((EntityLivingBase)view).func_70644_a(FFDPotions.DARKNESS);
        previousStrength = strength;
        strength = MathHelper.func_76131_a((float)(strength + (active ? 0.05f : -0.05f)), (float)0.0f, (float)1.0f);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void fogColor(EntityViewRenderEvent.FogColors event) {
        float darkness = DarknessClientEffects.darkness(event.getEntity(), (float)event.getRenderPartialTicks());
        if (darkness <= 0.0f) {
            return;
        }
        float light = 1.0f - darkness * 0.9f;
        event.setRed(event.getRed() * light);
        event.setGreen(event.getGreen() * light);
        event.setBlue(event.getBlue() * light);
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void fogDistance(EntityViewRenderEvent.RenderFogEvent event) {
        float darkness = DarknessClientEffects.darkness(event.getEntity(), (float)event.getRenderPartialTicks());
        if (darkness <= 0.0f || ((EntityLivingBase)camera).func_70644_a(MobEffects.field_76440_q)) {
            return;
        }
        Material material = event.getState().func_185904_a();
        if (material == Material.field_151586_h || material == Material.field_151587_i || event.getState().func_177230_c() == FFDBlocks.POWDER_SNOW) {
            return;
        }
        float far = event.getFarPlaneDistance();
        float end = far + (Math.min(far, 16.0f) - far) * darkness;
        float start = event.getFogMode() < 0 ? 0.0f : end * (0.75f - 0.5f * darkness);
        GlStateManager.func_187430_a((GlStateManager.FogMode)GlStateManager.FogMode.LINEAR);
        GlStateManager.func_179102_b((float)start);
        GlStateManager.func_179153_c((float)end);
    }

    public static void dimLightmap(int[] colors, float partialTicks) {
        float darkness = DarknessClientEffects.darkness(Minecraft.func_71410_x().func_175606_aa(), partialTicks);
        if (darkness <= 0.0f) {
            return;
        }
        float light = 1.0f - darkness * 0.65f;
        for (int index = 0; index < colors.length; ++index) {
            int color = colors[index];
            int red = (int)((float)(color >>> 16 & 0xFF) * light);
            int green = (int)((float)(color >>> 8 & 0xFF) * light);
            int blue = (int)((float)(color & 0xFF) * light);
            colors[index] = color & 0xFF000000 | red << 16 | green << 8 | blue;
        }
    }

    private static float darkness(Entity view, float partialTicks) {
        if (!(view instanceof EntityLivingBase) || view != camera) {
            return 0.0f;
        }
        float fade = previousStrength + (strength - previousStrength) * MathHelper.func_76131_a((float)partialTicks, (float)0.0f, (float)1.0f);
        if (fade <= 0.0f) {
            return 0.0f;
        }
        float phase = ((float)(view.field_70173_aa % 120) + partialTicks) * 0.05235988f;
        return fade * (0.8f + 0.2f * MathHelper.func_76134_b((float)phase));
    }
}

