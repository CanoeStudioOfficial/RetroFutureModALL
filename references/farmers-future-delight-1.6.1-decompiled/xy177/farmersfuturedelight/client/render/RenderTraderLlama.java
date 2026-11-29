/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.ModelLlama
 *  net.minecraft.client.renderer.entity.RenderLlama
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.entity.layers.LayerLlamaDecor
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.passive.EntityLlama
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.fml.relauncher.Side
 *  net.minecraftforge.fml.relauncher.SideOnly
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.model.ModelLlama;
import net.minecraft.client.renderer.entity.RenderLlama;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerLlamaDecor;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.passive.EntityLlama;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import xy177.farmersfuturedelight.client.render.ModelBabyTraderLlama;
import xy177.farmersfuturedelight.common.FFDConfig;

@SideOnly(value=Side.CLIENT)
public class RenderTraderLlama
extends RenderLlama {
    private static final ResourceLocation TRADER_DECOR = new ResourceLocation("farmers_future_delight", "textures/entity/trader_llama.png");
    private static final ResourceLocation TRADER_BABY_DECOR = new ResourceLocation("farmers_future_delight", "textures/entity/trader_llama_baby.png");
    private static final ResourceLocation[] BABY_TEXTURES = new ResourceLocation[]{RenderTraderLlama.babyTexture("creamy"), RenderTraderLlama.babyTexture("white"), RenderTraderLlama.babyTexture("brown"), RenderTraderLlama.babyTexture("gray")};
    private final ModelLlama adultModel;
    private final ModelBabyTraderLlama babyModel = new ModelBabyTraderLlama(0.0f);

    public RenderTraderLlama(RenderManager manager) {
        super(manager);
        this.adultModel = (ModelLlama)this.field_77045_g;
        this.field_177097_h.removeIf(layer -> layer instanceof LayerLlamaDecor);
        this.func_177094_a(new TraderDecorLayer());
    }

    private static ResourceLocation babyTexture(String variant) {
        return new ResourceLocation("farmers_future_delight", "textures/entity/llama_" + variant + "_baby.png");
    }

    public void doRender(EntityLlama entity, double positionX, double positionY, double positionZ, float yaw, float partialTicks) {
        this.field_77045_g = RenderTraderLlama.modernBaby(entity) ? this.babyModel : this.adultModel;
        super.func_76986_a((EntityLiving)entity, positionX, positionY, positionZ, yaw, partialTicks);
    }

    protected ResourceLocation func_110775_a(EntityLlama entity) {
        return RenderTraderLlama.modernBaby(entity) ? BABY_TEXTURES[Math.max(0, Math.min(3, entity.func_190719_dM()))] : super.func_110775_a(entity);
    }

    private static boolean modernBaby(EntityLlama entity) {
        return entity.func_70631_g_() && FFDConfig.modernBabyModels;
    }

    private final class TraderDecorLayer
    implements LayerRenderer<EntityLlama> {
        private final ModelLlama model = new ModelLlama(0.5f);
        private final ModelBabyTraderLlama babyDecor = new ModelBabyTraderLlama(0.5f);
        private final LayerLlamaDecor carpet = new LayerLlamaDecor((RenderLlama)RenderTraderLlama.this);

        private TraderDecorLayer() {
        }

        public void doRenderLayer(EntityLlama entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
            if (!entity.func_70631_g_() && entity.func_190717_dN()) {
                this.carpet.func_177141_a(entity, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scale);
                return;
            }
            RenderTraderLlama.this.func_110776_a(RenderTraderLlama.modernBaby(entity) ? TRADER_BABY_DECOR : TRADER_DECOR);
            ModelBabyTraderLlama decoration = RenderTraderLlama.modernBaby(entity) ? this.babyDecor : this.model;
            decoration.func_178686_a(RenderTraderLlama.this.func_177087_b());
            decoration.func_78088_a((Entity)entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
        }

        public boolean func_177142_b() {
            return false;
        }
    }
}

