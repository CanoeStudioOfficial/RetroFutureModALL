package com.canoestudio.retrofutureupdateaquatic;

import com.canoestudio.retrofuturecore.aquatic.AquaticHookProvider;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

final class UpdateAquaticHooks implements AquaticHookProvider {
    private static final ResourceLocation CONDUIT_POWER_ID =
            new ResourceLocation(Tags.MOD_ID, "conduit_power");
    private static final ResourceLocation DOLPHINS_GRACE_ID =
            new ResourceLocation(Tags.MOD_ID, "dolphins_grace");
    private static final ResourceLocation EXTERNAL_CONDUIT_POWER_ID =
            new ResourceLocation("oe", "conduit_power");
    private static final ResourceLocation EXTERNAL_DOLPHINS_GRACE_ID =
            new ResourceLocation("oe", "dolphins_grace");
    private static final ResourceLocation BUBBLE_COLUMN_ID =
            new ResourceLocation(Tags.MOD_ID, "bubble_column");

    @Override
    public boolean hasConduitPower(EntityLivingBase entity) {
        return hasEffect(entity, CONDUIT_POWER_ID)
                || hasEffect(entity, EXTERNAL_CONDUIT_POWER_ID);
    }

    @Override
    public boolean isInBubbleColumn(EntityLivingBase entity) {
        if (entity == null || entity.world == null) {
            return false;
        }
        Block bubbleColumn = ForgeRegistries.BLOCKS.getValue(BUBBLE_COLUMN_ID);
        if (bubbleColumn == null) {
            return false;
        }
        BlockPos eye = new BlockPos(entity.posX,
                entity.posY + entity.getEyeHeight(), entity.posZ);
        return entity.world.getBlockState(eye).getBlock() == bubbleColumn;
    }

    @Override
    public boolean updateBreathingInWater(boolean submerged, EntityLivingBase entity) {
        if (submerged && isInBubbleColumn(entity)) {
            return false;
        }
        if (submerged && entity instanceof EntityPlayer && entity.isEntityAlive()
                && entity.getAir() < 300
                && (((EntityPlayer) entity).capabilities.disableDamage
                        || entity.isPotionActive(MobEffects.WATER_BREATHING)
                        || hasConduitPower(entity))) {
            entity.setAir(Math.min(300, entity.getAir() + 4));
        }
        return submerged;
    }

    @Override
    public int recoverAirSupply(int original, EntityLivingBase entity) {
        return entity instanceof EntityPlayer && isInBubbleColumn(entity)
                ? Math.min(original, entity.getAir() + 4) : original;
    }

    @Override
    public float dolphinsGraceWaterDrag(EntityLivingBase entity, float drag) {
        return hasEffect(entity, DOLPHINS_GRACE_ID)
                || hasEffect(entity, EXTERNAL_DOLPHINS_GRACE_ID) ? 0.96F : drag;
    }

    @Override
    public float getBoatBubbleAngle(EntityBoat boat, float partialTicks) {
        return BubbleColumnEvents.getBoatBubbleAngle(boat, partialTicks);
    }

    private static boolean hasEffect(EntityLivingBase entity, ResourceLocation id) {
        if (entity == null) {
            return false;
        }
        Potion potion = ForgeRegistries.POTIONS.getValue(id);
        PotionEffect effect = potion == null ? null : entity.getActivePotionEffect(potion);
        return effect != null;
    }
}
