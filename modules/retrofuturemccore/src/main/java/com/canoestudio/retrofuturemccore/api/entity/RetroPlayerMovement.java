package com.canoestudio.retrofuturemccore.api.entity;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.block.material.Material;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.potion.Potion;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import com.canoestudio.retrofuturemccore.api.fluid.FluidloggedSupport;

/**
 * 1.12.2-compatible player movement API used by aquatic content modules.
 * The companion coremod calls these methods; content modules only register
 * the feature and its optional speed potion through this API.
 */
public final class RetroPlayerMovement {

    private static boolean swimmingEnabled;
    private static Potion dolphinsGrace;
    private static DataParameter<Byte> entityFlags;
    private static boolean entityFlagsResolved;
    private static Method setSizeMethod;
    private static boolean setSizeResolved;
    private static SoundEvent swimSound;
    private static SoundEvent splashSound;
    private static SoundEvent highSpeedSplashSound;

    private RetroPlayerMovement() {
    }

    public static void enableSwimming(Potion dolphinsGracePotion) {
        swimmingEnabled = true;
        dolphinsGrace = dolphinsGracePotion;
    }

    public static void setSwimmingSounds(SoundEvent swim, SoundEvent splash,
            SoundEvent highSpeedSplash) {
        swimSound = swim;
        splashSound = splash;
        highSpeedSplashSound = highSpeedSplash;
    }

    public static SoundEvent getSwimSound(SoundEvent original) {
        return swimmingEnabled && swimSound != null ? swimSound : original;
    }

    public static SoundEvent getSplashSound(SoundEvent original, EntityPlayer player) {
        if (!swimmingEnabled || player == null || splashSound == null) {
            return original;
        }
        Entity passenger = player.getControllingPassenger();
        Entity moving = player.isBeingRidden() && passenger != null ? passenger : player;
        float multiplier = moving == player ? 0.2F : 0.9F;
        double speed = moving.motionX * moving.motionX * 0.2D
            + moving.motionY * moving.motionY
            + moving.motionZ * moving.motionZ * 0.2D;
        float volume = Math.min(1.0F, (float) Math.sqrt(speed) * multiplier);
        return volume < 0.25F || highSpeedSplashSound == null
            ? splashSound : highSpeedSplashSound;
    }

    public static boolean isSwimmingEnabled() {
        return swimmingEnabled;
    }

    public static void updateSwimmingState(EntityPlayer player) {
        if (!swimmingEnabled || player == null) {
            return;
        }
        boolean swimming = shouldSwim(player);
        setSwimming(player, swimming);
        float targetHeight = getTargetHeight(player);
        if (Math.abs(player.height - targetHeight) > 0.001F
                && (targetHeight <= player.height || canFitAtHeight(player, targetHeight))) {
            setSize(player, 0.6F, targetHeight);
        }
    }

    private static boolean shouldSwim(EntityPlayer player) {
        if (player.capabilities.isFlying || player.isSpectator() || player.isRiding()
                || player.isPlayerSleeping() || !player.isInWater()) {
            return false;
        }
        boolean alreadySwimming = isSwimming(player);
        return player.isSprinting()
            && (alreadySwimming || player.isInsideOfMaterial(Material.WATER));
    }

    private static float getTargetHeight(EntityPlayer player) {
        if (player.isPlayerSleeping() || player.isSpectator() || player.isRiding()) {
            return 1.8F;
        }
        if (canFitAtHeight(player, 0.6F)) {
            if (isSwimming(player) || !player.isElytraFlying()
                    && !canFitAtHeight(player, 1.8F)
                    && !canFitAtHeight(player, 1.5F)) {
                return 0.6F;
            }
        } else if (player.height == 0.6F) {
            return 0.6F;
        }
        if (!player.isElytraFlying() && !canFitAtHeight(player, 1.8F)
                && canFitAtHeight(player, 1.5F)) {
            return 1.5F;
        }
        return 1.8F;
    }

    public static boolean hasSwimmingPose(EntityPlayer player) {
        return swimmingEnabled && player != null && player.height == 0.6F
            && !player.isElytraFlying() && !player.isPlayerSleeping();
    }

    public static boolean handleSwimmingTravel(EntityPlayer player, float strafe, float vertical,
            float forward) {
        updateSwimmingState(player);
        if (!swimmingEnabled || player == null || !isSwimming(player) || player.height > 0.61F
                || player.isRiding() || player.capabilities.isFlying || !isInWater(player)) {
            return false;
        }
        if (!player.isServerWorld() && !player.canPassengerSteer()) {
            return false;
        }

        double startX = player.posX;
        double startY = player.posY;
        double startZ = player.posZ;
        Vec3d look = player.getLookVec();
        double lookY = look.y;
        double response = lookY < -0.2D ? 0.085D : 0.06D;
        BlockPos upper = new BlockPos(player.posX, player.posY + 0.9D, player.posZ);
        if (lookY <= 0.0D || player.motionY > 0.0D || FluidloggedSupport.isWater(player.world, upper)) {
            player.motionY += (lookY - player.motionY) * response;
        }

        float drag = player.isSprinting() ? 0.9F : 0.8F;
        float acceleration = 0.02F;
        int depthStrider = Math.min(3, EnchantmentHelper.getDepthStriderModifier(player));
        if (!player.onGround) {
            depthStrider /= 2;
        }
        if (depthStrider > 0) {
            drag += (0.54600006F - drag) * depthStrider / 3.0F;
            acceleration += (player.getAIMoveSpeed() - acceleration) * depthStrider / 3.0F;
        }
        if (dolphinsGrace != null && player.isPotionActive(dolphinsGrace)) {
            drag = 0.96F;
        }
        player.moveRelative(strafe, vertical, forward, acceleration);
        player.move(MoverType.SELF, player.motionX, player.motionY, player.motionZ);
        if (player.collidedHorizontally && player.isOnLadder()) {
            player.motionY = 0.2D;
        }
        player.motionX *= drag;
        player.motionY *= 0.8D;
        player.motionZ *= drag;
        if (!player.hasNoGravity() && !player.isSprinting()) {
            player.motionY -= 0.005D;
        }
        if (player.collidedHorizontally && player.isOffsetPositionInLiquid(
                player.motionX, player.motionY + 0.6D - player.posY + startY, player.motionZ)) {
            player.motionY = 0.3D;
        }
        player.addMovementStat(player.posX - startX, player.posY - startY, player.posZ - startZ);
        player.prevLimbSwingAmount = player.limbSwingAmount;
        double movedX = player.posX - player.prevPosX;
        double movedZ = player.posZ - player.prevPosZ;
        float limbSpeed = (float) Math.sqrt(movedX * movedX + movedZ * movedZ) * 4.0F;
        player.limbSwingAmount += (Math.min(1.0F, limbSpeed) - player.limbSwingAmount) * 0.4F;
        player.limbSwing += player.limbSwingAmount;
        return true;
    }

    public static float getEyeHeight(EntityPlayer player, float original) {
        if (!swimmingEnabled || player == null || player.isPlayerSleeping() || player.isRiding()) {
            return original;
        }
        if (hasSwimmingPose(player) || player.isElytraFlying()) {
            return 0.4F;
        }
        return player.height == 1.5F ? 1.27F : original;
    }

    private static boolean isInWater(EntityPlayer player) {
        return FluidloggedSupport.isEntityInWater(player) || player.isInWater();
    }

    public static boolean isSwimming(EntityPlayer player) {
        DataParameter<Byte> flags = getEntityFlags();
        return flags != null && (player.getDataManager().get(flags).byteValue() & 16) != 0;
    }

    private static void setSwimming(EntityPlayer player, boolean swimming) {
        DataParameter<Byte> flags = getEntityFlags();
        if (flags == null) {
            return;
        }
        byte value = player.getDataManager().get(flags).byteValue();
        byte updated = swimming ? (byte) (value | 16) : (byte) (value & ~16);
        if (value != updated) {
            player.getDataManager().set(flags, Byte.valueOf(updated));
        }
    }

    @SuppressWarnings("unchecked")
    private static DataParameter<Byte> getEntityFlags() {
        if (entityFlagsResolved) {
            return entityFlags;
        }
        entityFlagsResolved = true;
        for (String name : new String[] {"FLAGS", "field_184240_ax", "i"}) {
            try {
                Field field = Entity.class.getDeclaredField(name);
                field.setAccessible(true);
                entityFlags = (DataParameter<Byte>) field.get(null);
                break;
            } catch (ReflectiveOperationException | RuntimeException ignored) {
            }
        }
        return entityFlags;
    }

    private static boolean canFitAtHeight(EntityPlayer player, float height) {
        AxisAlignedBB bounds = player.getEntityBoundingBox();
        AxisAlignedBB candidate = new AxisAlignedBB(bounds.minX, bounds.minY, bounds.minZ,
            bounds.maxX, bounds.minY + height, bounds.maxZ).shrink(1.0E-7D);
        return player.world.getCollisionBoxes(player, candidate).isEmpty();
    }

    private static void setSize(EntityPlayer player, float width, float height) {
        if (!setSizeResolved) {
            setSizeResolved = true;
            for (String name : new String[] {"setSize", "func_70105_a", "a"}) {
                try {
                    setSizeMethod = Entity.class.getDeclaredMethod(name, Float.TYPE, Float.TYPE);
                    setSizeMethod.setAccessible(true);
                    break;
                } catch (ReflectiveOperationException ignored) {
                    // Try the next mapping name.
                }
            }
        }
        if (setSizeMethod != null) {
            try {
                setSizeMethod.invoke(player, Float.valueOf(width), Float.valueOf(height));
            } catch (ReflectiveOperationException ignored) {
            }
        }
    }
}
