package com.canoestudio.retrofuturemccore.api.entity;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.MathHelper;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraftforge.client.event.InputUpdateEvent;

/** Client-side rendering hooks paired with {@link RetroPlayerMovement}. */
public final class RetroPlayerClientHooks {

    private static final Map<EntityPlayerSP, InputState> INPUTS =
        new WeakHashMap<EntityPlayerSP, InputState>();

    private RetroPlayerClientHooks() {
    }

    public static void applySwimmingModelPose(ModelBiped model, float limbSwing,
            float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch,
            float scaleFactor, Entity entity) {
        if (!(entity instanceof EntityPlayer)
                || !RetroPlayerMovement.hasSwimmingPose((EntityPlayer) entity)) {
            return;
        }

        model.bipedHead.rotateAngleX = -(float) Math.PI / 4.0F;
        model.bipedBody.rotateAngleX = 0.0F;
        float cycle = limbSwing % 26.0F;
        if (cycle < 0.0F) {
            cycle += 26.0F;
        }
        if (cycle < 14.0F) {
            float arm = armAngle(cycle) / armAngle(14.0F);
            model.bipedLeftArm.rotateAngleX = 0.0F;
            model.bipedLeftArm.rotateAngleY = (float) Math.PI;
            model.bipedLeftArm.rotateAngleZ = (float) Math.PI + 1.8707964F * arm;
            model.bipedRightArm.rotateAngleX = 0.0F;
            model.bipedRightArm.rotateAngleY = (float) Math.PI;
            model.bipedRightArm.rotateAngleZ = (float) Math.PI - 1.8707964F * arm;
        } else if (cycle < 22.0F) {
            float progress = (cycle - 14.0F) / 8.0F;
            model.bipedLeftArm.rotateAngleX = (float) Math.PI / 2.0F * progress;
            model.bipedLeftArm.rotateAngleY = (float) Math.PI;
            model.bipedLeftArm.rotateAngleZ = 5.012389F - 1.8707964F * progress;
            model.bipedRightArm.rotateAngleX = (float) Math.PI / 2.0F * progress;
            model.bipedRightArm.rotateAngleY = (float) Math.PI;
            model.bipedRightArm.rotateAngleZ = 1.2707963F + 1.8707964F * progress;
        } else {
            float progress = (cycle - 22.0F) / 4.0F;
            float armX = (float) Math.PI / 2.0F * (1.0F - progress);
            model.bipedLeftArm.rotateAngleX = armX;
            model.bipedLeftArm.rotateAngleY = (float) Math.PI;
            model.bipedLeftArm.rotateAngleZ = (float) Math.PI;
            model.bipedRightArm.rotateAngleX = armX;
            model.bipedRightArm.rotateAngleY = (float) Math.PI;
            model.bipedRightArm.rotateAngleZ = (float) Math.PI;
        }
        model.bipedLeftLeg.rotateAngleX = 0.3F
            * MathHelper.cos(limbSwing * 0.33333334F + (float) Math.PI);
        model.bipedRightLeg.rotateAngleX = 0.3F * MathHelper.cos(limbSwing * 0.33333334F);
        ModelBiped.copyModelAngles(model.bipedHead, model.bipedHeadwear);
    }

    public static void applySwimmingRotation(Entity entity, float ageInTicks,
            float rotationYaw, float partialTicks) {
        if (!(entity instanceof EntityPlayer)
                || !RetroPlayerMovement.hasSwimmingPose((EntityPlayer) entity)) {
            return;
        }
        EntityPlayer player = (EntityPlayer) entity;
        float pitch = player.prevRotationPitch
            + (player.rotationPitch - player.prevRotationPitch) * partialTicks;
        GlStateManager.rotate(-90.0F - pitch, 1.0F, 0.0F, 0.0F);
        GlStateManager.translate(0.0F, -0.4F, 0.3F);
    }

    public static void updateSwimmingInput(InputUpdateEvent event) {
        if (!(event.getEntityPlayer() instanceof EntityPlayerSP)) {
            return;
        }
        EntityPlayerSP player = (EntityPlayerSP) event.getEntityPlayer();
        if (RetroPlayerMovement.isSwimming(player) && event.getMovementInput().sneak) {
            event.getMovementInput().moveStrafe /= 0.3F;
            event.getMovementInput().moveForward /= 0.3F;
        } else if (!event.getMovementInput().sneak && !player.capabilities.isFlying
                && (player.height == 1.5F || RetroPlayerMovement.hasSwimmingPose(player)
                && !player.isInWater())) {
            event.getMovementInput().moveStrafe *= 0.3F;
            event.getMovementInput().moveForward *= 0.3F;
        }
    }

    public static void updateLocalPlayer(EntityPlayerSP player) {
        if (player == null || !RetroPlayerMovement.isSwimmingEnabled()) {
            return;
        }
        InputState state = INPUTS.get(player);
        if (state == null) {
            state = new InputState();
            INPUTS.put(player, state);
        }
        if (state.sprintTimer > 0) {
            state.sprintTimer--;
        }
        boolean movingForward = player.movementInput.moveForward >= 0.8F;
        boolean canSwim = player.isInWater() && player.isInsideOfMaterial(
            Material.WATER)
            && !player.capabilities.isFlying && !player.isRiding();
        boolean canSprint = player.getFoodStats().getFoodLevel() > 6
            || player.capabilities.allowFlying;
        canSprint = canSprint && !player.isHandActive()
            && !player.isPotionActive(MobEffects.BLINDNESS) && !player.movementInput.sneak;
        boolean startedMoving = movingForward && !state.wasMovingForward;
        if (canSwim && canSprint && startedMoving) {
            if (state.sprintTimer > 0) {
                state.swimSprinting = true;
            } else {
                state.sprintTimer = 7;
            }
        }
        if (canSwim && canSprint && movingForward
                && Minecraft.getMinecraft().gameSettings.keyBindSprint.isKeyDown()) {
            state.swimSprinting = true;
        }
        if (canSwim && player.isSprinting() && movingForward) {
            state.swimSprinting = true;
        }
        if (!player.isInWater() || !movingForward || !canSprint) {
            state.swimSprinting = false;
        }
        if (state.swimSprinting) {
            player.setSprinting(true);
        }
        RetroPlayerMovement.updateSwimmingState(player);
        if (RetroPlayerMovement.isSwimming(player) && player.movementInput.sneak
                && !player.capabilities.isFlying) {
            player.motionY -= 0.04D;
        }
        if (RetroPlayerMovement.isSwimming(player)) {
            player.cameraYaw += (0.0F - player.cameraYaw) * 0.4F;
        }
        state.wasMovingForward = movingForward;
    }

    private static float armAngle(float value) {
        return -65.0F * value + value * value;
    }

    private static final class InputState {
        private int sprintTimer;
        private boolean wasMovingForward;
        private boolean swimSprinting;
    }
}
