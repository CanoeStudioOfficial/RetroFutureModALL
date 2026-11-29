/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.client.renderer.GlStateManager$DestFactor
 *  net.minecraft.client.renderer.GlStateManager$SourceFactor
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.client.renderer.entity.RenderLiving
 *  net.minecraft.client.renderer.entity.RenderLivingBase
 *  net.minecraft.client.renderer.entity.RenderManager
 *  net.minecraft.client.renderer.entity.layers.LayerRenderer
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.passive.AbstractHorse
 *  net.minecraft.entity.passive.EntityDonkey
 *  net.minecraft.entity.passive.EntityHorse
 *  net.minecraft.entity.passive.EntityMule
 *  net.minecraft.entity.passive.EntitySkeletonHorse
 *  net.minecraft.entity.passive.EntityZombieHorse
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemStack
 *  net.minecraft.network.datasync.DataParameter
 *  net.minecraft.util.ResourceLocation
 *  net.minecraftforge.client.event.RenderLivingEvent$Pre
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.client.render;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.AbstractHorse;
import net.minecraft.entity.passive.EntityDonkey;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityMule;
import net.minecraft.entity.passive.EntitySkeletonHorse;
import net.minecraft.entity.passive.EntityZombieHorse;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import xy177.farmersfuturedelight.client.model.ModelModernDonkey;
import xy177.farmersfuturedelight.client.model.ModelModernHorse;
import xy177.farmersfuturedelight.client.render.FFDModernHorseTextures;
import xy177.farmersfuturedelight.client.render.FFDRenderLayerBridge;
import xy177.farmersfuturedelight.client.render.LayerLeatherHorseArmor;
import xy177.farmersfuturedelight.common.item.ItemLeatherHorseArmor;
import xy177.farmersfuturedelight.common.registry.FFDItems;

@Mod.EventBusSubscriber(modid="farmers_future_delight", value={Side.CLIENT})
public final class RenderModernHorse
extends RenderLiving<AbstractHorse> {
    private static final DataParameter<ItemStack> ARMOR_STACK = (DataParameter)ObfuscationReflectionHelper.getPrivateValue(EntityHorse.class, null, (String)"HORSE_ARMOR_STACK");
    private static final Map<String, RenderModernHorse> RENDERERS = new HashMap<String, RenderModernHorse>();
    private final FFDRenderLayerBridge<AbstractHorse> externalLayers = new FFDRenderLayerBridge();
    private final ResourceLocation bodyTexture;

    private RenderModernHorse(RenderManager manager, String variant) {
        super(manager, "horse".equals(variant) ? new ModelModernHorse(0.0f, false) : new ModelModernDonkey(variant, false), 0.75f);
        boolean donkeyModel = !"horse".equals(variant);
        this.bodyTexture = donkeyModel ? RenderModernHorse.texture(variant) : null;
        this.func_177094_a(new Equipment(donkeyModel ? new ModelModernDonkey(variant, true) : new ModelModernHorse(0.0f, true), RenderModernHorse.texture(donkeyModel ? "equipment/" + variant + "_saddle" : "equipment/saddle")));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void renderHorse(RenderLivingEvent.Pre<?> event) {
        String variant;
        Class<?> type = event.getEntity().getClass();
        if (event.getEntity().func_70631_g_() || event.getRenderer() instanceof RenderModernHorse || !event.getRenderer().getClass().getName().startsWith("net.minecraft.client.renderer.entity.")) {
            return;
        }
        if (type == EntityDonkey.class) {
            variant = "donkey";
        } else if (type == EntityMule.class) {
            variant = "mule";
        } else if (type == EntityHorse.class || type == EntitySkeletonHorse.class || type == EntityZombieHorse.class) {
            variant = "horse";
        } else {
            return;
        }
        AbstractHorse horse = (AbstractHorse)event.getEntity();
        if (horse instanceof EntityHorse && RenderModernHorse.armorName(RenderModernHorse.armor((EntityHorse)horse)) == null) {
            return;
        }
        List layers = (List)ObfuscationReflectionHelper.getPrivateValue(RenderLivingBase.class, (Object)event.getRenderer(), (String)"field_177097_h");
        for (LayerRenderer layer : layers) {
            if (layer.getClass().getName().startsWith("net.minecraft.client.renderer.entity.") || layer.getClass() == LayerLeatherHorseArmor.class || FFDRenderLayerBridge.supports(layer)) continue;
            return;
        }
        RenderModernHorse renderer = RENDERERS.computeIfAbsent(variant, key -> new RenderModernHorse(Minecraft.func_71410_x().func_175598_ae(), (String)key));
        if (!renderer.externalLayers.synchronize((RenderLivingBase<AbstractHorse>)renderer, layers, renderer.field_177097_h)) {
            return;
        }
        if (!FFDRenderLayerBridge.cancelOriginalRender(event)) {
            return;
        }
        boolean outlines = (Boolean)ObfuscationReflectionHelper.getPrivateValue(Render.class, (Object)event.getRenderer(), (String)"field_188301_f");
        renderer.func_188297_a(outlines);
        try {
            renderer.func_76986_a((EntityLiving)horse, event.getX(), event.getY(), event.getZ(), horse.field_70177_z, event.getPartialRenderTick());
        }
        finally {
            renderer.func_188297_a(false);
        }
    }

    private static ItemStack armor(EntityHorse horse) {
        return (ItemStack)horse.func_184212_Q().func_187225_a(ARMOR_STACK);
    }

    private static String armorName(ItemStack stack) {
        if (stack.func_190926_b()) {
            return "";
        }
        if (stack.func_77973_b() == Items.field_151138_bX) {
            return "iron";
        }
        if (stack.func_77973_b() == Items.field_151136_bY) {
            return "gold";
        }
        if (stack.func_77973_b() == Items.field_151125_bZ) {
            return "diamond";
        }
        if (stack.func_77973_b() == FFDItems.LEATHER_HORSE_ARMOR) {
            return "leather";
        }
        if (stack.func_77973_b() == FFDItems.NETHERITE_HORSE_ARMOR) {
            return "netherite";
        }
        return null;
    }

    private static ResourceLocation texture(String path) {
        return new ResourceLocation("farmers_future_delight", "textures/entity/horse/" + path + ".png");
    }

    protected ResourceLocation getEntityTexture(AbstractHorse horse) {
        if (this.bodyTexture != null) {
            return this.bodyTexture;
        }
        if (horse instanceof EntitySkeletonHorse) {
            return RenderModernHorse.texture("horse_skeleton");
        }
        if (horse instanceof EntityZombieHorse) {
            return RenderModernHorse.texture("horse_zombie");
        }
        return FFDModernHorseTextures.get((EntityHorse)horse, false);
    }

    protected void preRenderCallback(AbstractHorse horse, float partialTicks) {
        if (horse instanceof EntityHorse) {
            GlStateManager.func_179152_a((float)1.1f, (float)1.1f, (float)1.1f);
        }
    }

    private final class Equipment
    implements LayerRenderer<AbstractHorse> {
        private final ModelModernHorse armorModel = new ModelModernHorse(0.1f, false);
        private final ModelBase saddleModel;
        private final ResourceLocation saddleTexture;

        private Equipment(ModelBase saddleModel, ResourceLocation saddleTexture) {
            this.saddleModel = saddleModel;
            this.saddleTexture = saddleTexture;
        }

        public void doRenderLayer(AbstractHorse horse, float swing, float amount, float partial, float age, float yaw, float pitch, float scale) {
            EntityHorse normalHorse;
            ItemStack stack;
            String name;
            if (horse.func_82150_aj()) {
                return;
            }
            GlStateManager.func_179141_d();
            GlStateManager.func_179092_a((int)516, (float)0.1f);
            GlStateManager.func_179147_l();
            GlStateManager.func_187401_a((GlStateManager.SourceFactor)GlStateManager.SourceFactor.SRC_ALPHA, (GlStateManager.DestFactor)GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            if (horse instanceof EntityHorse && (name = RenderModernHorse.armorName(stack = RenderModernHorse.armor(normalHorse = (EntityHorse)horse))) != null && !name.isEmpty()) {
                this.armorModel.func_178686_a(RenderModernHorse.this.field_77045_g);
                this.armorModel.func_78086_a((EntityLivingBase)horse, swing, amount, partial);
                int color = "leather".equals(name) ? ItemLeatherHorseArmor.getColor(stack) : 0xFFFFFF;
                GlStateManager.func_179131_c((float)((float)(color >> 16 & 0xFF) / 255.0f), (float)((float)(color >> 8 & 0xFF) / 255.0f), (float)((float)(color & 0xFF) / 255.0f), (float)1.0f);
                RenderModernHorse.this.func_110776_a(RenderModernHorse.texture("equipment/" + name));
                this.armorModel.func_78088_a((Entity)horse, swing, amount, age, yaw, pitch, scale);
                GlStateManager.func_179131_c((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                if ("leather".equals(name)) {
                    RenderModernHorse.this.func_110776_a(RenderModernHorse.texture("equipment/leather_overlay"));
                    this.armorModel.func_78088_a((Entity)horse, swing, amount, age, yaw, pitch, scale);
                }
            }
            if (horse.func_110257_ck()) {
                this.saddleModel.func_178686_a(RenderModernHorse.this.field_77045_g);
                this.saddleModel.func_78086_a((EntityLivingBase)horse, swing, amount, partial);
                RenderModernHorse.this.func_110776_a(this.saddleTexture);
                this.saddleModel.func_78088_a((Entity)horse, swing, amount, age, yaw, pitch, scale);
            }
            GlStateManager.func_179084_k();
        }

        public boolean func_177142_b() {
            return false;
        }
    }
}

