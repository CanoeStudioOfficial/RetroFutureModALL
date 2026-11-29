/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.AbstractClientPlayer
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.client.model.ModelBiped
 *  net.minecraft.client.model.ModelRenderer
 *  net.minecraft.client.renderer.GlStateManager
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.MobEffects
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumHandSide
 *  net.minecraft.util.MovementInput
 *  net.minecraft.util.math.MathHelper
 *  net.minecraftforge.client.event.InputUpdateEvent
 */
package xy177.farmersfuturedelight.client;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.MovementInput;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.client.event.InputUpdateEvent;
import xy177.farmersfuturedelight.client.FFDClientOptions;
import xy177.farmersfuturedelight.client.FFDMoBendsCompat;
import xy177.farmersfuturedelight.common.FFDRiptide;
import xy177.farmersfuturedelight.common.compat.FFDWingsCompat;
import xy177.farmersfuturedelight.common.enchantment.EnchantmentSwiftSneak;
import xy177.farmersfuturedelight.common.item.ItemCrossbow;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.core.FFDGameplayHooks;

public final class FFDClientSwimmingHooks {
    private static final Map<EntityPlayer, AnimationState> ANIMATIONS = new WeakHashMap<EntityPlayer, AnimationState>();
    private static final Map<EntityPlayer, CameraState> CAMERAS = new WeakHashMap<EntityPlayer, CameraState>();
    private static final Map<EntityPlayerSP, InputState> INPUTS = new WeakHashMap<EntityPlayerSP, InputState>();
    private static final ThreadLocal<Integer> SUPPRESSED_MODELS = ThreadLocal.withInitial(() -> 0);

    private FFDClientSwimmingHooks() {
    }

    public static void updateSwimmingInput(InputUpdateEvent event) {
        boolean forcedLowPose;
        if (!(event.getEntityPlayer() instanceof EntityPlayerSP)) {
            return;
        }
        EntityPlayerSP player = (EntityPlayerSP)event.getEntityPlayer();
        MovementInput input = event.getMovementInput();
        boolean modernMovement = FFDGameplayHooks.isSwimmingSystemEnabled();
        if (modernMovement && FFDGameplayHooks.isSwimming((EntityPlayer)player)) {
            if (input.field_78899_d) {
                input.field_78902_a /= 0.3f;
                input.field_192832_b /= 0.3f;
            }
            return;
        }
        if (player.field_71075_bZ.field_75100_b) {
            return;
        }
        boolean bl = forcedLowPose = modernMovement && (player.field_70131_O == 1.5f || FFDGameplayHooks.hasSwimmingPose((EntityPlayer)player) && !player.func_70090_H());
        if (!input.field_78899_d && !forcedLowPose) {
            return;
        }
        float multiplier = EnchantmentSwiftSneak.sneakingSpeed((EntityPlayer)player);
        if (input.field_78899_d) {
            multiplier /= 0.3f;
        }
        input.field_78902_a *= multiplier;
        input.field_192832_b *= multiplier;
    }

    public static void updateLocalPlayer(EntityPlayerSP player) {
        boolean startedMoving;
        if (!FFDGameplayHooks.isSwimmingSystemEnabled() || player == null) {
            return;
        }
        InputState state = INPUTS.computeIfAbsent(player, key -> new InputState());
        if (state.sprintTimer > 0) {
            state.sprintTimer--;
        }
        boolean movingForward = player.field_71158_b.field_192832_b >= 0.8f;
        boolean canSwim = player.func_70090_H() && player.func_70055_a(Material.field_151586_h) && !player.field_71075_bZ.field_75100_b && !player.func_184218_aH();
        boolean canSprint = player.func_71024_bL().func_75116_a() > 6 || player.field_71075_bZ.field_75101_c;
        canSprint = canSprint && !player.func_184587_cr() && !player.func_70644_a(MobEffects.field_76440_q) && !player.field_71158_b.field_78899_d;
        boolean bl = startedMoving = movingForward && !state.wasMovingForward;
        if (canSwim && canSprint && startedMoving) {
            if (state.sprintTimer > 0) {
                state.swimSprinting = true;
            } else {
                state.sprintTimer = 7;
            }
        }
        if (canSwim && canSprint && movingForward && FFDClientOptions.effectiveKeyState(Minecraft.func_71410_x().field_71474_y.field_151444_V)) {
            state.swimSprinting = true;
        }
        if (canSwim && player.func_70051_ag() && movingForward) {
            state.swimSprinting = true;
        }
        if (!(player.func_70090_H() && movingForward && canSprint)) {
            state.swimSprinting = false;
        }
        if (state.swimSprinting) {
            player.func_70031_b(true);
        }
        FFDGameplayHooks.updateSwimmingState((EntityPlayer)player);
        if (FFDGameplayHooks.isSwimming((EntityPlayer)player) && player.field_71158_b.field_78899_d && !player.field_71075_bZ.field_75100_b) {
            player.field_70181_x -= 0.04 * player.func_110148_a(EntityLivingBase.SWIM_SPEED).func_111126_e();
        }
        if (FFDGameplayHooks.isSwimming((EntityPlayer)player)) {
            player.field_71109_bG += (0.0f - player.field_71109_bG) * 0.4f;
        }
        state.wasMovingForward = movingForward;
    }

    public static void applyModelPose(ModelBiped model, float limbSwing, float limbSwingAmount, float ageInTicks, Entity entity) {
        float partialTicks;
        float animation;
        if (!(entity instanceof EntityPlayer) || SUPPRESSED_MODELS.get() > 0 || FFDMoBendsCompat.hasMutatedModel(model)) {
            return;
        }
        EntityPlayer player = (EntityPlayer)entity;
        FFDClientSwimmingHooks.applyTridentPose(model, limbSwing, limbSwingAmount, ageInTicks, player);
        if (FFDGameplayHooks.isSwimmingSystemEnabled() && (animation = FFDClientSwimmingHooks.getSwimAnimation(player, partialTicks = MathHelper.func_76131_a((float)(ageInTicks - (float)player.field_70173_aa), (float)0.0f, (float)1.0f))) > 0.0f) {
            float leftAnimation;
            EnumHandSide activeSide;
            model.field_78116_c.field_78795_f = FFDClientSwimmingHooks.rotLerp(animation, model.field_78116_c.field_78795_f, -0.7853982f);
            float cycle = limbSwing % 26.0f;
            if (cycle < 0.0f) {
                cycle += 26.0f;
            }
            float rightAnimation = (activeSide = FFDClientSwimmingHooks.activeSwingingSide(player)) == EnumHandSide.RIGHT && model.field_78095_p > 0.0f ? 0.0f : animation;
            float f = leftAnimation = activeSide == EnumHandSide.LEFT && model.field_78095_p > 0.0f ? 0.0f : animation;
            if (cycle < 14.0f) {
                FFDClientSwimmingHooks.applyArm(model.field_178724_i, leftAnimation, 0.0f, (float)Math.PI, (float)Math.PI + 1.8707964f * FFDClientSwimmingHooks.armAngle(cycle) / FFDClientSwimmingHooks.armAngle(14.0f));
                FFDClientSwimmingHooks.applyArm(model.field_178723_h, rightAnimation, 0.0f, (float)Math.PI, (float)Math.PI - 1.8707964f * FFDClientSwimmingHooks.armAngle(cycle) / FFDClientSwimmingHooks.armAngle(14.0f));
            } else if (cycle < 22.0f) {
                float progress = (cycle - 14.0f) / 8.0f;
                FFDClientSwimmingHooks.applyArm(model.field_178724_i, leftAnimation, 1.5707964f * progress, (float)Math.PI, 5.012389f - 1.8707964f * progress);
                FFDClientSwimmingHooks.applyArm(model.field_178723_h, rightAnimation, 1.5707964f * progress, (float)Math.PI, 1.2707963f + 1.8707964f * progress);
            } else {
                float progress = (cycle - 22.0f) / 4.0f;
                FFDClientSwimmingHooks.applyArm(model.field_178724_i, leftAnimation, 1.5707964f * (1.0f - progress), (float)Math.PI, (float)Math.PI);
                FFDClientSwimmingHooks.applyArm(model.field_178723_h, rightAnimation, 1.5707964f * (1.0f - progress), (float)Math.PI, (float)Math.PI);
            }
            model.field_178722_k.field_78795_f = FFDClientSwimmingHooks.lerp(animation, model.field_178722_k.field_78795_f, 0.3f * MathHelper.func_76134_b((float)(limbSwing * 0.33333334f + (float)Math.PI)));
            model.field_178721_j.field_78795_f = FFDClientSwimmingHooks.lerp(animation, model.field_178721_j.field_78795_f, 0.3f * MathHelper.func_76134_b((float)(limbSwing * 0.33333334f)));
            ModelBiped.func_178685_a((ModelRenderer)model.field_78116_c, (ModelRenderer)model.field_178720_f);
        }
        FFDClientSwimmingHooks.applyCrossbowPose(model, player);
        FFDClientSwimmingHooks.applySpyglassPose(model, player);
    }

    private static void applyCrossbowPose(ModelBiped model, EntityPlayer player) {
        ItemStack activeStack;
        ItemStack itemStack = activeStack = player.func_184587_cr() ? player.func_184607_cu() : ItemStack.field_190927_a;
        if (!activeStack.func_190926_b() && activeStack.func_77973_b() != FFDItems.CROSSBOW) {
            return;
        }
        if (!activeStack.func_190926_b() && activeStack.func_77973_b() == FFDItems.CROSSBOW) {
            boolean holdingRight;
            boolean bl = holdingRight = FFDClientSwimmingHooks.activeHandSide(player) == EnumHandSide.RIGHT;
            if (ItemCrossbow.isCharged(activeStack)) {
                FFDClientSwimmingHooks.applyCrossbowHold(model, holdingRight);
            } else {
                FFDClientSwimmingHooks.applyCrossbowCharge(model, holdingRight, ItemCrossbow.getChargeDuration(activeStack), FFDItems.CROSSBOW.func_77626_a(activeStack) - player.func_184605_cv());
            }
            return;
        }
        ItemStack mainHand = player.func_184586_b(EnumHand.MAIN_HAND);
        if (!mainHand.func_190926_b() && mainHand.func_77973_b() == FFDItems.CROSSBOW && ItemCrossbow.isCharged(mainHand)) {
            FFDClientSwimmingHooks.applyCrossbowHold(model, player.func_184591_cq() == EnumHandSide.RIGHT);
            return;
        }
        ItemStack offHand = player.func_184586_b(EnumHand.OFF_HAND);
        if (!offHand.func_190926_b() && offHand.func_77973_b() == FFDItems.CROSSBOW && ItemCrossbow.isCharged(offHand)) {
            FFDClientSwimmingHooks.applyCrossbowHold(model, player.func_184591_cq() != EnumHandSide.RIGHT);
        }
    }

    private static void applyCrossbowHold(ModelBiped model, boolean holdingRight) {
        ModelRenderer holdingArm = holdingRight ? model.field_178723_h : model.field_178724_i;
        ModelRenderer shootingArm = holdingRight ? model.field_178724_i : model.field_178723_h;
        holdingArm.field_78796_g = (holdingRight ? -0.3f : 0.3f) + model.field_78116_c.field_78796_g;
        shootingArm.field_78796_g = (holdingRight ? 0.6f : -0.6f) + model.field_78116_c.field_78796_g;
        holdingArm.field_78795_f = -1.5707964f + model.field_78116_c.field_78795_f + 0.1f;
        shootingArm.field_78795_f = -1.5f + model.field_78116_c.field_78795_f;
    }

    private static void applyCrossbowCharge(ModelBiped model, boolean holdingRight, int chargeDuration, int elapsed) {
        ModelRenderer holdingArm = holdingRight ? model.field_178723_h : model.field_178724_i;
        ModelRenderer pullingArm = holdingRight ? model.field_178724_i : model.field_178723_h;
        holdingArm.field_78796_g = holdingRight ? -0.8f : 0.8f;
        pullingArm.field_78795_f = -0.97079635f;
        holdingArm.field_78795_f = -0.97079635f;
        float progress = MathHelper.func_76131_a((float)((float)elapsed / (float)chargeDuration), (float)0.0f, (float)1.0f);
        pullingArm.field_78796_g = MathHelper.func_76131_a((float)(0.4f + 0.45f * progress), (float)0.4f, (float)0.85f) * (holdingRight ? 1.0f : -1.0f);
        pullingArm.field_78795_f += (-1.5707964f - pullingArm.field_78795_f) * progress;
    }

    private static EnumHandSide activeHandSide(EntityPlayer player) {
        return player.func_184600_cs() == EnumHand.MAIN_HAND ? player.func_184591_cq() : player.func_184591_cq().func_188468_a();
    }

    private static void applySpyglassPose(ModelBiped model, EntityPlayer player) {
        if (!player.func_184587_cr() || player.func_184605_cv() <= 0 || player.func_184607_cu().func_190926_b() || player.func_184607_cu().func_77973_b() != FFDItems.SPYGLASS) {
            return;
        }
        EnumHandSide activeSide = player.func_184600_cs() == EnumHand.MAIN_HAND ? player.func_184591_cq() : player.func_184591_cq().func_188468_a();
        ModelRenderer arm = activeSide == EnumHandSide.RIGHT ? model.field_178723_h : model.field_178724_i;
        float crouch = player.func_70093_af() ? 0.2617994f : 0.0f;
        arm.field_78795_f = MathHelper.func_76131_a((float)(model.field_78116_c.field_78795_f - 1.9198622f - crouch), (float)-2.4f, (float)3.3f);
        if (model.field_78117_n) {
            arm.field_78795_f += 0.4f;
        }
        arm.field_78796_g = model.field_78116_c.field_78796_g + (activeSide == EnumHandSide.RIGHT ? -0.2617994f : 0.2617994f);
        arm.field_78808_h = 0.0f;
    }

    private static void applyTridentPose(ModelBiped model, float limbSwing, float limbSwingAmount, float ageInTicks, EntityPlayer player) {
        EnumHandSide activeSide;
        if (!player.func_184587_cr() || player.func_184605_cv() <= 0 || player.func_184607_cu().func_190926_b() || player.func_184607_cu().func_77973_b() != FFDItems.TRIDENT) {
            return;
        }
        float speed = 1.0f;
        if (player.func_184599_cB() > 4) {
            speed = (float)(player.field_70159_w * player.field_70159_w + player.field_70181_x * player.field_70181_x + player.field_70179_y * player.field_70179_y) / 0.2f;
            speed = speed * speed * speed;
            speed = Math.max(speed, 1.0f);
        }
        float rightX = MathHelper.func_76134_b((float)(limbSwing * 0.6662f + (float)Math.PI)) * limbSwingAmount / speed;
        float leftX = MathHelper.func_76134_b((float)(limbSwing * 0.6662f)) * limbSwingAmount / speed;
        if (model.field_78093_q) {
            rightX -= 0.62831855f;
            leftX -= 0.62831855f;
        }
        EnumHandSide enumHandSide = activeSide = player.func_184600_cs() == EnumHand.MAIN_HAND ? player.func_184591_cq() : player.func_184591_cq().func_188468_a();
        if (activeSide == EnumHandSide.RIGHT) {
            rightX = rightX * 0.5f - (float)Math.PI;
        } else {
            leftX = leftX * 0.5f - (float)Math.PI;
        }
        if (model.field_78117_n) {
            rightX += 0.4f;
            leftX += 0.4f;
        }
        float idleX = MathHelper.func_76126_a((float)(ageInTicks * 0.067f)) * 0.05f;
        float idleZ = MathHelper.func_76134_b((float)(ageInTicks * 0.09f)) * 0.05f + 0.05f;
        model.field_178723_h.field_78795_f = rightX + idleX;
        model.field_178723_h.field_78796_g = 0.0f;
        model.field_178723_h.field_78808_h = idleZ;
        model.field_178724_i.field_78795_f = leftX - idleX;
        model.field_178724_i.field_78796_g = 0.0f;
        model.field_178724_i.field_78808_h = -idleZ;
    }

    public static void applyPlayerRotations(AbstractClientPlayer player, float partialTicks) {
        if (player == null || FFDGameplayHooks.shouldUseElytraPose((EntityLivingBase)player) || FFDMoBendsCompat.hasMutatedPlayerModel(player) && !FFDMoBendsCompat.hasBodyPose((EntityPlayer)player)) {
            return;
        }
        if (FFDRiptide.isActive((EntityPlayer)player)) {
            GlStateManager.func_179114_b((float)(-90.0f - player.field_70125_A), (float)1.0f, (float)0.0f, (float)0.0f);
            GlStateManager.func_179114_b((float)(((float)player.field_70173_aa + partialTicks) * -75.0f), (float)0.0f, (float)1.0f, (float)0.0f);
            return;
        }
        if (!FFDGameplayHooks.isSwimmingSystemEnabled()) {
            return;
        }
        float animation = FFDClientSwimmingHooks.getSwimAnimation((EntityPlayer)player, partialTicks);
        if (animation <= 0.0f) {
            return;
        }
        float target = player.func_70090_H() ? -90.0f - player.field_70125_A : -90.0f;
        GlStateManager.func_179114_b((float)FFDClientSwimmingHooks.lerp(animation, 0.0f, target), (float)1.0f, (float)0.0f, (float)0.0f);
        GlStateManager.func_179109_b((float)0.0f, (float)(-animation), (float)(0.3f * animation));
    }

    public static float smoothCameraEyeHeight(Entity entity, float eyeHeight, float partialTicks) {
        if (!FFDGameplayHooks.isSwimmingSystemEnabled() || !(entity instanceof EntityPlayer)) {
            return eyeHeight;
        }
        EntityPlayer player = (EntityPlayer)entity;
        if (FFDWingsCompat.hasFlightPose(player)) {
            CAMERAS.remove(player);
            return eyeHeight;
        }
        CameraState state = CAMERAS.computeIfAbsent(player, key -> new CameraState(player.field_70173_aa, eyeHeight));
        int elapsed = Math.max(0, player.field_70173_aa - state.lastTick);
        if (elapsed > 20) {
            state.previous = eyeHeight;
            state.current = eyeHeight;
        } else {
            for (int tick = 0; tick < elapsed; ++tick) {
                state.previous = state.current;
                CameraState cameraState = state;
                cameraState.current = cameraState.current + (eyeHeight - state.current) * 0.5f;
            }
        }
        state.lastTick = player.field_70173_aa;
        return FFDClientSwimmingHooks.lerp(MathHelper.func_76131_a((float)partialTicks, (float)0.0f, (float)1.0f), state.previous, state.current);
    }

    public static void beginFirstPersonArm() {
        SUPPRESSED_MODELS.set(SUPPRESSED_MODELS.get() + 1);
    }

    public static void endFirstPersonArm() {
        SUPPRESSED_MODELS.set(Math.max(0, SUPPRESSED_MODELS.get() - 1));
    }

    private static float getSwimAnimation(EntityPlayer player, float partialTicks) {
        if (FFDWingsCompat.hasFlightPose(player)) {
            ANIMATIONS.remove(player);
            return 0.0f;
        }
        AnimationState state = ANIMATIONS.computeIfAbsent(player, key -> new AnimationState(player.field_70173_aa));
        int elapsed = Math.max(0, player.field_70173_aa - state.lastTick);
        if (elapsed > 0) {
            boolean swimming = FFDGameplayHooks.hasSwimmingPose(player);
            for (int tick = 0; tick < Math.min(elapsed, 20); ++tick) {
                state.previous = state.current;
                state.current = swimming ? Math.min(1.0f, state.current + 0.09f) : Math.max(0.0f, state.current - 0.09f);
            }
            if (elapsed > 20) {
                state.previous = swimming ? 1.0f : 0.0f;
                state.current = state.previous;
            }
            state.lastTick = player.field_70173_aa;
        }
        return FFDClientSwimmingHooks.lerp(partialTicks, state.previous, state.current);
    }

    private static EnumHandSide activeSwingingSide(EntityPlayer player) {
        EnumHandSide side = player.func_184591_cq();
        return player.field_184622_au == EnumHand.MAIN_HAND ? side : side.func_188468_a();
    }

    private static void applyArm(ModelRenderer arm, float animation, float x, float y, float z) {
        arm.field_78795_f = FFDClientSwimmingHooks.rotLerp(animation, arm.field_78795_f, x);
        arm.field_78796_g = FFDClientSwimmingHooks.rotLerp(animation, arm.field_78796_g, y);
        arm.field_78808_h = FFDClientSwimmingHooks.rotLerp(animation, arm.field_78808_h, z);
    }

    private static float armAngle(float value) {
        return -65.0f * value + value * value;
    }

    private static float rotLerp(float amount, float current, float target) {
        float delta = (target - current) % ((float)Math.PI * 2);
        if (delta < (float)(-Math.PI)) {
            delta += (float)Math.PI * 2;
        }
        if (delta >= (float)Math.PI) {
            delta -= (float)Math.PI * 2;
        }
        return current + amount * delta;
    }

    private static float lerp(float amount, float start, float end) {
        return start + amount * (end - start);
    }

    private static final class CameraState {
        private int lastTick;
        private float previous;
        private float current;

        private CameraState(int lastTick, float eyeHeight) {
            this.lastTick = lastTick;
            this.previous = eyeHeight;
            this.current = eyeHeight;
        }
    }

    private static final class InputState {
        private int sprintTimer;
        private boolean wasMovingForward;
        private boolean swimSprinting;

        private InputState() {
        }
    }

    private static final class AnimationState {
        private int lastTick;
        private float previous;
        private float current;

        private AnimationState(int lastTick) {
            this.lastTick = lastTick;
        }
    }
}

