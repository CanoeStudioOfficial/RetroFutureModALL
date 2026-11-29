/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelBiped
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType
 *  net.minecraft.client.renderer.entity.RenderBiped
 *  net.minecraft.client.renderer.entity.RenderLivingBase
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.entity.layers.LayerBipedArmor
 *  net.minecraft.client.renderer.entity.layers.LayerHeldItem
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.inventory.EntityEquipmentSlot
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumHandSide
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.client.ForgeHooksClient
 */
package xy177.farmersfuturedelight.client.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.RenderBiped;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.ForgeHooksClient;
import xy177.farmersfuturedelight.client.model.ModelBabyDrowned;
import xy177.farmersfuturedelight.client.model.ModelDrowned;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.entity.EntityDrowned;

public class RenderDrowned
extends RenderBiped<EntityDrowned> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/zombie/drowned.png");
    private static final ResourceLocation BABY_TEXTURE = new ResourceLocation("farmers_future_delight", "textures/entity/zombie/drowned_baby.png");
    private static final ResourceLocation OUTER = new ResourceLocation("farmers_future_delight", "textures/entity/zombie/drowned_outer_layer.png");
    private static final ResourceLocation BABY_OUTER = new ResourceLocation("farmers_future_delight", "textures/entity/zombie/drowned_outer_layer_baby.png");
    private final ModelBase adultModel;
    private final ModelBase babyModel = new ModelBabyDrowned(0.0f);

    public RenderDrowned(RenderManager manager) {
        super(manager, (ModelBiped)new ModelDrowned(0.0f, 0.0f, 64, 64), 0.5f);
        this.adultModel = this.field_77045_g;
        this.field_177097_h.removeIf(layer -> layer.getClass() == LayerHeldItem.class);
        this.func_177094_a(new DrownedHeldItemLayer(this));
        this.func_177094_a((LayerRenderer)new DrownedArmorLayer(this));
        this.func_177094_a(new OuterLayer(this));
    }

    public void doRender(EntityDrowned drowned, double x, double y, double z, float entityYaw, float partialTicks) {
        this.field_77045_g = RenderDrowned.modernBaby(drowned) ? this.babyModel : this.adultModel;
        this.field_76989_e = 0.5f;
        super.func_76986_a((EntityLiving)drowned, x, y, z, entityYaw, partialTicks);
    }

    protected ResourceLocation getEntityTexture(EntityDrowned entity) {
        return RenderDrowned.modernBaby(entity) ? BABY_TEXTURE : TEXTURE;
    }

    private static boolean modernBaby(EntityDrowned entity) {
        return entity.func_70631_g_() && FFDConfig.modernBabyModels;
    }

    protected void applyRotations(EntityDrowned drowned, float ageInTicks, float rotationYaw, float partialTicks) {
        super.func_77043_a((EntityLivingBase)drowned, ageInTicks, rotationYaw, partialTicks);
        float swimAmount = drowned.getSwimAmount(partialTicks);
        if (swimAmount > 0.0f) {
            float pitch = drowned.field_70127_C + (drowned.field_70125_A - drowned.field_70127_C) * partialTicks;
            float center = drowned.field_70131_O * 0.5f;
            GlStateManager.func_179109_b((float)0.0f, (float)center, (float)0.0f);
            GlStateManager.func_179114_b((float)(swimAmount * (-10.0f - pitch)), (float)1.0f, (float)0.0f, (float)0.0f);
            GlStateManager.func_179109_b((float)0.0f, (float)(-center), (float)0.0f);
        }
    }

    private static final class OuterLayer
    implements LayerRenderer<EntityDrowned> {
        private final RenderDrowned renderer;
        private final ModelDrowned adultModel = new ModelDrowned(0.25f, 0.0f, 64, 64);
        private final ModelDrowned babyModel = new ModelBabyDrowned(0.25f);

        private OuterLayer(RenderDrowned renderer) {
            this.renderer = renderer;
        }

        public void doRenderLayer(EntityDrowned drowned, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
            ModelDrowned model = RenderDrowned.modernBaby(drowned) ? this.babyModel : this.adultModel;
            this.renderer.func_110776_a(RenderDrowned.modernBaby(drowned) ? BABY_OUTER : OUTER);
            model.func_178686_a(this.renderer.func_177087_b());
            model.func_78086_a((EntityLivingBase)drowned, limbSwing, limbSwingAmount, partialTicks);
            model.func_78088_a((Entity)drowned, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
        }

        public boolean func_177142_b() {
            return true;
        }
    }

    private static final class DrownedArmorLayer
    extends LayerBipedArmor {
        private DrownedArmorLayer(RenderDrowned renderer) {
            super((RenderLivingBase)renderer);
        }

        protected void func_177177_a() {
            this.field_177189_c = new ModelDrowned(0.5f, true);
            this.field_177186_d = new ModelDrowned(1.0f, true);
        }

        protected ModelBiped getArmorModelHook(EntityLivingBase entity, ItemStack itemStack, EntityEquipmentSlot slot, ModelBiped model) {
            return ForgeHooksClient.getArmorModel((EntityLivingBase)entity, (ItemStack)itemStack, (EntityEquipmentSlot)slot, (ModelBiped)model);
        }
    }

    private static final class DrownedHeldItemLayer
    implements LayerRenderer<EntityDrowned> {
        private final RenderDrowned renderer;

        private DrownedHeldItemLayer(RenderDrowned renderer) {
            this.renderer = renderer;
        }

        public void doRenderLayer(EntityDrowned drowned, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
            ItemStack left;
            boolean rightPrimary = drowned.func_184591_cq() == EnumHandSide.RIGHT;
            ItemStack right = rightPrimary ? drowned.func_184614_ca() : drowned.func_184592_cb();
            ItemStack itemStack = left = rightPrimary ? drowned.func_184592_cb() : drowned.func_184614_ca();
            if (right.func_190926_b() && left.func_190926_b()) {
                return;
            }
            GlStateManager.func_179094_E();
            this.renderHeldItem(drowned, right, ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, EnumHandSide.RIGHT);
            this.renderHeldItem(drowned, left, ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, EnumHandSide.LEFT);
            GlStateManager.func_179121_F();
        }

        private void renderHeldItem(EntityDrowned drowned, ItemStack stack, ItemCameraTransforms.TransformType transform, EnumHandSide hand) {
            if (stack.func_190926_b()) {
                return;
            }
            GlStateManager.func_179094_E();
            if (drowned.func_70631_g_() && !RenderDrowned.modernBaby(drowned)) {
                GlStateManager.func_179109_b((float)0.0f, (float)0.75f, (float)0.0f);
                GlStateManager.func_179152_a((float)0.5f, (float)0.5f, (float)0.5f);
            }
            if (drowned.func_70093_af()) {
                GlStateManager.func_179109_b((float)0.0f, (float)0.2f, (float)0.0f);
            }
            ((ModelBiped)this.renderer.func_177087_b()).func_187073_a(0.0625f, hand);
            GlStateManager.func_179114_b((float)-90.0f, (float)1.0f, (float)0.0f, (float)0.0f);
            GlStateManager.func_179114_b((float)180.0f, (float)0.0f, (float)1.0f, (float)0.0f);
            boolean left = hand == EnumHandSide.LEFT;
            boolean child = RenderDrowned.modernBaby(drowned);
            GlStateManager.func_179109_b((float)(child ? 0.0f : (left ? -1.0f : 1.0f) / 16.0f), (float)(child ? 0.0625f : 0.125f), (float)(child ? -0.28125f : -0.625f));
            Minecraft.func_71410_x().func_175597_ag().func_187462_a((EntityLivingBase)drowned, stack, transform, left);
            GlStateManager.func_179121_F();
        }

        public boolean func_177142_b() {
            return false;
        }
    }
}

