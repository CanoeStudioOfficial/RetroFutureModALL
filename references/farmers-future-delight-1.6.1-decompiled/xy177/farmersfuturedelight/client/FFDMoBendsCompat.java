/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.AbstractClientPlayer
 *  net.minecraft.client.model.ModelBase
 *  net.minecraft.client.model.ModelBiped
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.client.renderer.entity.Render
 *  net.minecraft.client.renderer.entity.RenderLivingBase
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.item.EnumAction
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumHandSide
 *  net.minecraft.util.math.MathHelper
 *  net.minecraftforge.client.event.RenderLivingEvent$Post
 *  net.minecraftforge.client.event.RenderLivingEvent$Pre
 *  net.minecraftforge.fml.common.Loader
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.client;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.fml.common.Loader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.common.FFDRiptide;
import xy177.farmersfuturedelight.common.item.ItemCrossbow;
import xy177.farmersfuturedelight.common.item.ItemSpyglass;
import xy177.farmersfuturedelight.common.item.ItemTrident;
import xy177.farmersfuturedelight.core.FFDGameplayHooks;

public final class FFDMoBendsCompat {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Mo' Bends Compat");
    private static PoseBridge bridge;
    private static boolean failed;
    private static RenderBridge renderBridge;
    private static boolean renderBridgeInitialized;

    private FFDMoBendsCompat() {
    }

    public static boolean finishReplacedRender(RenderLivingEvent.Pre<?> event) {
        if (!Loader.isModLoaded((String)"mobends")) {
            return true;
        }
        if (!renderBridgeInitialized) {
            renderBridgeInitialized = true;
            try {
                renderBridge = new RenderBridge();
            }
            catch (LinkageError | ReflectiveOperationException | RuntimeException exception) {
                LOGGER.warn("Unable to initialize Mo' Bends render completion; retaining original renderer", exception);
            }
        }
        if (renderBridge == null) {
            return false;
        }
        try {
            FFDMoBendsCompat.renderBridge.finish(event);
            return true;
        }
        catch (LinkageError | ReflectiveOperationException | RuntimeException exception) {
            renderBridge = null;
            LOGGER.warn("Unable to complete Mo' Bends render; retaining original renderer", exception);
            return false;
        }
    }

    public static boolean hasCustomPose(Object data, EntityLivingBase entity) {
        if (!(entity instanceof EntityPlayer)) {
            return false;
        }
        EntityPlayer player = (EntityPlayer)entity;
        return (FFDMoBendsCompat.hasBodyPose(player) || FFDMoBendsCompat.hasItemPose(player)) && FFDMoBendsCompat.getBridge(data) != null;
    }

    public static boolean hasBodyPose(EntityPlayer player) {
        return FFDRiptide.isActive(player) || FFDGameplayHooks.hasSwimmingPose(player) && !player.func_70090_H();
    }

    private static boolean hasItemPose(EntityPlayer player) {
        if (player.func_184587_cr() && player.func_184605_cv() > 0) {
            Item active = player.func_184607_cu().func_77973_b();
            return active instanceof ItemTrident || active instanceof ItemCrossbow || active instanceof ItemSpyglass;
        }
        return FFDMoBendsCompat.isChargedCrossbow(player.func_184614_ca()) || FFDMoBendsCompat.isChargedCrossbow(player.func_184592_cb());
    }

    public static EnumAction getItemUseAction(ItemStack stack) {
        Item item = stack.func_77973_b();
        return item instanceof ItemTrident || item instanceof ItemCrossbow || item instanceof ItemSpyglass ? EnumAction.NONE : stack.func_77975_n();
    }

    public static void applyPose(Object data, EntityLivingBase entity, float partialTicks) {
        if (!FFDMoBendsCompat.hasCustomPose(data, entity)) {
            return;
        }
        EntityPlayer player = (EntityPlayer)entity;
        try {
            FFDMoBendsCompat.bridge.apply(data, player, partialTicks);
        }
        catch (ReflectiveOperationException | RuntimeException exception) {
            failed = true;
            LOGGER.warn("Unable to apply Mo' Bends player pose compatibility", (Throwable)exception);
        }
    }

    private static PoseBridge getBridge(Object data) {
        if (failed) {
            return null;
        }
        if (bridge == null) {
            try {
                bridge = new PoseBridge(data.getClass());
            }
            catch (ReflectiveOperationException | RuntimeException exception) {
                failed = true;
                LOGGER.warn("Unable to initialize Mo' Bends player pose compatibility", (Throwable)exception);
            }
        }
        return bridge;
    }

    private static EnumHandSide poseHand(EntityPlayer player) {
        if (player.func_184587_cr() && player.func_184605_cv() > 0) {
            return player.func_184600_cs() == EnumHand.MAIN_HAND ? player.func_184591_cq() : player.func_184591_cq().func_188468_a();
        }
        return FFDMoBendsCompat.isChargedCrossbow(player.func_184614_ca()) ? player.func_184591_cq() : player.func_184591_cq().func_188468_a();
    }

    public static int getElytraFlyingTicks(EntityLivingBase entity) {
        return FFDGameplayHooks.shouldUseElytraPose(entity) ? entity.func_184599_cB() : 0;
    }

    public static boolean hasMutatedModel(ModelBiped model) {
        for (Class<?> type = model.field_78115_e.getClass(); type != null && type != ModelRenderer.class; type = type.getSuperclass()) {
            if (!"goblinbob.mobends.core.client.model.ModelPart".equals(type.getName())) continue;
            return true;
        }
        return false;
    }

    public static boolean hasMutatedPlayerModel(AbstractClientPlayer player) {
        Render renderer = Minecraft.func_71410_x().func_175598_ae().func_78713_a((Entity)player);
        if (!(renderer instanceof RenderLivingBase)) {
            return false;
        }
        ModelBase model = ((RenderLivingBase)renderer).func_177087_b();
        return model instanceof ModelBiped && FFDMoBendsCompat.hasMutatedModel((ModelBiped)model);
    }

    private static boolean isChargedCrossbow(ItemStack stack) {
        return !stack.func_190926_b() && stack.func_77973_b() instanceof ItemCrossbow && ItemCrossbow.isCharged(stack);
    }

    private static final class PoseBridge {
        private final ModelBiped pose = new ModelBiped(0.0f);
        private final Field[] parts;
        private final Field rotation;
        private final Field rightItem;
        private final Field leftItem;
        private final Field[] offsets;
        private final Field[] orientations;
        private final Method identity;
        private final Method orientX;
        private final Method rotateY;
        private final Method rotateZ;
        private final Method setSmoothness;
        private final Method smoothOrientX;
        private final Method smoothRotateY;
        private final Method smoothRotateZ;
        private final Method orientZero;
        private final Method zeroOffset;

        private PoseBridge(Class<?> dataType) throws ReflectiveOperationException {
            String[] names = new String[]{"head", "body", "rightArm", "leftArm", "rightLeg", "leftLeg", "rightForeArm", "leftForeArm", "rightForeLeg", "leftForeLeg"};
            this.parts = new Field[names.length];
            for (int index = 0; index < names.length; ++index) {
                this.parts[index] = dataType.getField(names[index]);
            }
            this.rotation = this.parts[0].getType().getField("rotation");
            Class<?> orientationType = this.rotation.getType();
            this.identity = orientationType.getMethod("identity", new Class[0]);
            this.orientX = orientationType.getMethod("orientInstantX", Float.TYPE);
            this.rotateY = orientationType.getMethod("rotateInstantY", Float.TYPE);
            this.rotateZ = orientationType.getMethod("rotateInstantZ", Float.TYPE);
            this.setSmoothness = orientationType.getMethod("setSmoothness", Float.TYPE);
            this.smoothOrientX = orientationType.getMethod("orientX", Float.TYPE);
            this.smoothRotateY = orientationType.getMethod("rotateY", Float.TYPE);
            this.smoothRotateZ = orientationType.getMethod("rotateZ", Float.TYPE);
            this.orientZero = orientationType.getMethod("orientZero", new Class[0]);
            this.rightItem = dataType.getField("renderRightItemRotation");
            this.leftItem = dataType.getField("renderLeftItemRotation");
            this.offsets = new Field[]{dataType.getField("globalOffset"), dataType.getField("localOffset")};
            this.orientations = new Field[]{dataType.getField("renderRotation"), dataType.getField("centerRotation")};
            this.zeroOffset = this.offsets[0].getType().getMethod("set", Float.TYPE, Float.TYPE, Float.TYPE);
        }

        private void apply(Object data, EntityPlayer player, float partialTicks) throws ReflectiveOperationException {
            this.pose.field_78093_q = player.func_184218_aH() && player.func_184187_bx().shouldRiderSit();
            this.pose.field_78117_n = FFDGameplayHooks.shouldUseCrouchingModelPose(player.func_70093_af(), (Entity)player);
            this.pose.field_78095_p = player.func_70678_g(partialTicks);
            float amount = player.field_184618_aE + (player.field_70721_aZ - player.field_184618_aE) * partialTicks;
            float swing = player.field_184619_aG - player.field_70721_aZ * (1.0f - partialTicks);
            float pitch = player.field_70127_C + (player.field_70125_A - player.field_70127_C) * partialTicks;
            float yaw = MathHelper.func_76142_g((float)(player.field_70759_as - player.field_70761_aq));
            this.pose.func_78087_a(swing, amount, (float)player.field_70173_aa + partialTicks, yaw, pitch, 0.0625f, (Entity)player);
            if (FFDMoBendsCompat.hasBodyPose(player)) {
                int index;
                ModelRenderer[] sources = new ModelRenderer[]{this.pose.field_78116_c, this.pose.field_78115_e, this.pose.field_178723_h, this.pose.field_178724_i, this.pose.field_178721_j, this.pose.field_178722_k};
                for (index = 0; index < sources.length; ++index) {
                    this.copy(data, index, sources[index]);
                }
                for (index = sources.length; index < this.parts.length; ++index) {
                    this.identity.invoke(this.rotation.get(this.parts[index].get(data)), new Object[0]);
                }
                for (Field offset : this.offsets) {
                    this.zeroOffset.invoke(offset.get(data), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
                }
                for (Field orientation : this.orientations) {
                    this.identity.invoke(orientation.get(data), new Object[0]);
                }
                this.identity.invoke(this.rightItem.get(data), new Object[0]);
                this.identity.invoke(this.leftItem.get(data), new Object[0]);
                return;
            }
            Item active = player.func_184587_cr() ? player.func_184607_cu().func_77973_b() : null;
            boolean trident = active instanceof ItemTrident;
            boolean crossbow = active != null ? active instanceof ItemCrossbow : FFDMoBendsCompat.isChargedCrossbow(player.func_184614_ca()) || FFDMoBendsCompat.isChargedCrossbow(player.func_184592_cb());
            EnumHandSide side = FFDMoBendsCompat.poseHand(player);
            if (crossbow || side == EnumHandSide.RIGHT) {
                this.copy(data, 2, this.pose.field_178723_h, trident);
                this.reset(this.rotation.get(this.parts[6].get(data)), trident);
                this.reset(this.rightItem.get(data), trident);
            }
            if (crossbow || side == EnumHandSide.LEFT) {
                this.copy(data, 3, this.pose.field_178724_i, trident);
                this.reset(this.rotation.get(this.parts[7].get(data)), trident);
                this.reset(this.leftItem.get(data), trident);
            }
        }

        private void copy(Object data, int index, ModelRenderer source) throws ReflectiveOperationException {
            this.copy(data, index, source, false);
        }

        private void copy(Object data, int index, ModelRenderer source, boolean smooth) throws ReflectiveOperationException {
            Object target = this.rotation.get(this.parts[index].get(data));
            if (smooth) {
                this.setSmoothness.invoke(target, Float.valueOf(0.4f));
            }
            float degrees = 57.295776f;
            (smooth ? this.smoothOrientX : this.orientX).invoke(target, Float.valueOf(source.field_78795_f * degrees));
            (smooth ? this.smoothRotateY : this.rotateY).invoke(target, Float.valueOf(source.field_78796_g * degrees));
            (smooth ? this.smoothRotateZ : this.rotateZ).invoke(target, Float.valueOf(source.field_78808_h * degrees));
        }

        private void reset(Object target, boolean smooth) throws ReflectiveOperationException {
            if (smooth) {
                this.setSmoothness.invoke(target, Float.valueOf(0.4f));
                this.orientZero.invoke(target, new Object[0]);
            } else {
                this.identity.invoke(target, new Object[0]);
            }
        }
    }

    private static final class RenderBridge {
        private final Object handler;
        private final Method afterRender;

        private RenderBridge() throws ReflectiveOperationException {
            Class<?> type = Class.forName("goblinbob.mobends.core.client.event.EntityRenderHandler");
            this.handler = type.getConstructor(new Class[0]).newInstance(new Object[0]);
            this.afterRender = type.getMethod("afterLivingRender", RenderLivingEvent.Post.class);
        }

        private void finish(RenderLivingEvent.Pre<?> event) throws ReflectiveOperationException {
            this.afterRender.invoke(this.handler, new RenderLivingEvent.Post(event.getEntity(), event.getRenderer(), event.getPartialRenderTick(), event.getX(), event.getY(), event.getZ()));
        }
    }
}

