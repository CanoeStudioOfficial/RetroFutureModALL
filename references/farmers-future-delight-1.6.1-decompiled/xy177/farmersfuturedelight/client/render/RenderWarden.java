/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.GlStateManager$DestFactor
 *  net.minecraft.client.renderer.GlStateManager$SourceFactor
 *  net.minecraft.client.renderer.OpenGlHelper
 *  net.minecraft.client.renderer.entity.RenderLiving
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client.render;

import com.google.common.collect.ImmutableSet;
import java.util.Set;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import xy177.farmersfuturedelight.client.model.ModelWarden;
import xy177.farmersfuturedelight.common.entity.EntityWarden;

public final class RenderWarden
extends RenderLiving<EntityWarden> {
    private static final ResourceLocation BASE = RenderWarden.texture("warden");
    private static final ResourceLocation BIOLUMINESCENT = RenderWarden.texture("warden_bioluminescent_layer");
    private static final ResourceLocation SPOTS_ONE = RenderWarden.texture("warden_pulsating_spots_1");
    private static final ResourceLocation SPOTS_TWO = RenderWarden.texture("warden_pulsating_spots_2");
    private static final ResourceLocation HEART = RenderWarden.texture("warden_heart");
    private static final Set<String> GLOW_MESHES = ImmutableSet.of((Object)"head", (Object)"left_arm", (Object)"right_arm", (Object)"left_leg", (Object)"right_leg");
    private static final Set<String> SPOT_MESHES = ImmutableSet.builder().addAll(GLOW_MESHES).add((Object)"body").build();
    private static final Set<String> TENDRILS = ImmutableSet.of((Object)"left_tendril", (Object)"right_tendril");
    private static final Set<String> CHEST = ImmutableSet.of((Object)"body");

    public RenderWarden(RenderManager manager) {
        super(manager, (ModelBase)new ModelWarden(), 0.9f);
        this.func_177094_a(new GlowLayer());
    }

    private static ResourceLocation texture(String name) {
        return new ResourceLocation("farmers_future_delight", "textures/entity/warden/" + name + ".png");
    }

    protected ResourceLocation getEntityTexture(EntityWarden warden) {
        return BASE;
    }

    private final class GlowLayer
    implements LayerRenderer<EntityWarden> {
        private GlowLayer() {
        }

        public void doRenderLayer(EntityWarden warden, float swing, float amount, float partialTicks, float age, float yaw, float pitch, float scale) {
            if (warden.func_82150_aj()) {
                return;
            }
            float previousLightX = OpenGlHelper.lastBrightnessX;
            float previousLightY = OpenGlHelper.lastBrightnessY;
            OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)240.0f, (float)240.0f);
            GlStateManager.func_179147_l();
            GlStateManager.func_187428_a((GlStateManager.SourceFactor)GlStateManager.SourceFactor.SRC_ALPHA, (GlStateManager.DestFactor)GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, (GlStateManager.SourceFactor)GlStateManager.SourceFactor.ONE, (GlStateManager.DestFactor)GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            GlStateManager.func_179089_o();
            GlStateManager.func_179140_f();
            GlStateManager.func_179132_a((boolean)false);
            GlStateManager.func_179092_a((int)516, (float)0.003921569f);
            this.draw(BIOLUMINESCENT, GLOW_MESHES, scale, 1.0f);
            float pulse = MathHelper.func_76134_b((float)(age * 0.045f)) * 0.25f;
            this.draw(SPOTS_ONE, SPOT_MESHES, scale, pulse);
            this.draw(SPOTS_TWO, SPOT_MESHES, scale, -pulse);
            this.draw(BASE, TENDRILS, scale, warden.getTendrilAnimation(partialTicks));
            this.draw(HEART, CHEST, scale, warden.getHeartAnimation(partialTicks));
            GlStateManager.func_179092_a((int)516, (float)0.1f);
            GlStateManager.func_179132_a((boolean)true);
            GlStateManager.func_179145_e();
            GlStateManager.func_179129_p();
            GlStateManager.func_179084_k();
            GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
            OpenGlHelper.func_77475_a((int)OpenGlHelper.field_77476_b, (float)previousLightX, (float)previousLightY);
        }

        private void draw(ResourceLocation texture, Set<String> meshes, float scale, float alpha) {
            if (alpha <= 0.0f) {
                return;
            }
            RenderWarden.this.func_110776_a(texture);
            GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)alpha);
            ((ModelWarden)RenderWarden.this.field_77045_g).renderGlow(scale, meshes);
        }

        public boolean func_177142_b() {
            return false;
        }
    }
}

