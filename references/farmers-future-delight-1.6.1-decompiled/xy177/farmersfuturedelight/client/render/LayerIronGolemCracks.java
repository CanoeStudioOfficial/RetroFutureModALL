/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.ModelIronGolem
 *  net.minecraft.client.renderer.entity.RenderLivingBase
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.monster.EntityIronGolem
 *  net.minecraft.util.ResourceLocation
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelIronGolem;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.util.ResourceLocation;

public final class LayerIronGolemCracks
implements LayerRenderer<EntityIronGolem> {
    private static final ResourceLocation LOW = LayerIronGolemCracks.texture("low");
    private static final ResourceLocation MEDIUM = LayerIronGolemCracks.texture("medium");
    private static final ResourceLocation HIGH = LayerIronGolemCracks.texture("high");
    private final RenderLivingBase<?> renderer;
    private final ModelIronGolem model;

    public LayerIronGolemCracks(RenderLivingBase<?> renderer) {
        this.renderer = renderer;
        this.model = (ModelIronGolem)renderer.func_177087_b();
    }

    public void doRenderLayer(EntityIronGolem golem, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
        ResourceLocation texture;
        float healthRatio = golem.func_110143_aJ() / golem.func_110138_aP();
        Object object = healthRatio < 0.25f ? HIGH : (healthRatio < 0.5f ? MEDIUM : (texture = healthRatio < 0.75f ? LOW : null));
        if (texture == null) {
            return;
        }
        this.model.func_178686_a(this.renderer.func_177087_b());
        this.model.func_78086_a((EntityLivingBase)golem, limbSwing, limbSwingAmount, partialTicks);
        this.model.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, (Entity)golem);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(texture);
        this.model.func_78088_a((Entity)golem, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
    }

    public boolean func_177142_b() {
        return false;
    }

    private static ResourceLocation texture(String severity) {
        return new ResourceLocation("farmers_future_delight", "textures/entity/iron_golem/iron_golem_crackiness_" + severity + ".png");
    }
}

