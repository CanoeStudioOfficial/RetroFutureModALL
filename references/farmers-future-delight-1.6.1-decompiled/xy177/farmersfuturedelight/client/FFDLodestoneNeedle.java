/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Items
 *  net.minecraft.item.IItemPropertyGetter
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 */
package xy177.farmersfuturedelight.client;

import java.util.Random;
import java.util.function.BiFunction;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import xy177.farmersfuturedelight.common.FFDLastDeathLocation;
import xy177.farmersfuturedelight.common.FFDLodestoneCompass;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public final class FFDLodestoneNeedle {
    private FFDLodestoneNeedle() {
    }

    public static void install(boolean lodestoneEnabled) {
        ResourceLocation angle = new ResourceLocation("angle");
        if (lodestoneEnabled) {
            IItemPropertyGetter original = Items.field_151111_aL.func_185045_a(angle);
            IItemPropertyGetter lodestone = FFDLodestoneNeedle.needle((stack, entity) -> FFDLodestoneCompass.target(stack, entity.field_70170_p));
            Items.field_151111_aL.func_185043_a(angle, (stack, world, holder) -> FFDLodestoneCompass.isBound(stack) ? lodestone.func_185085_a(stack, world, holder) : original.func_185085_a(stack, world, holder));
        }
        FFDItems.RECOVERY_COMPASS.func_185043_a(angle, FFDLodestoneNeedle.needle((stack, entity) -> entity instanceof EntityPlayer ? FFDLastDeathLocation.target((EntityPlayer)entity) : null));
    }

    private static IItemPropertyGetter needle(BiFunction<ItemStack, Entity, BlockPos> target) {
        Wobbler tracked = new Wobbler();
        Wobbler untracked = new Wobbler();
        Random random = new Random();
        return (stack, world, holder) -> {
            EntityLivingBase entity;
            Object object = entity = holder != null ? holder : stack.func_82836_z();
            if (entity == null) {
                return 0.0f;
            }
            if (world == null) {
                world = entity.field_70170_p;
            }
            BlockPos pos = (BlockPos)target.apply(stack, (Entity)entity);
            long time = world.func_82737_E();
            if (pos == null || pos.func_177957_d(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v) < 1.0E-5) {
                if (untracked.lastTick != time) {
                    untracked.update(time, random.nextFloat());
                }
                int seed = System.identityHashCode(stack) * 1327217883;
                return MathHelper.func_188207_b((float)(untracked.angle + (float)seed / 2.1474836E9f), (float)1.0f);
            }
            double yaw = holder != null ? (double)holder.field_70177_z : (double)(180 + entity.func_174811_aO().func_176736_b() * 90);
            double direction = Math.atan2((double)pos.func_177952_p() + 0.5 - entity.field_70161_v, (double)pos.func_177958_n() + 0.5 - entity.field_70165_t);
            float heading = MathHelper.func_188207_b((float)((float)(0.75 - yaw / 360.0)), (float)1.0f);
            if (holder != null && holder == Minecraft.func_71410_x().field_71439_g) {
                if (tracked.lastTick != time) {
                    tracked.update(time, heading);
                }
                heading = tracked.angle;
            }
            return MathHelper.func_188207_b((float)(heading + (float)(direction / (Math.PI * 2))), (float)1.0f);
        };
    }

    private static final class Wobbler {
        private long lastTick = Long.MIN_VALUE;
        private float angle;
        private float velocity;

        private Wobbler() {
        }

        private void update(long time, float target) {
            this.lastTick = time;
            float difference = MathHelper.func_188207_b((float)(target - this.angle + 0.5f), (float)1.0f) - 0.5f;
            this.velocity = (this.velocity + difference * 0.1f) * 0.8f;
            this.angle = MathHelper.func_188207_b((float)(this.angle + this.velocity), (float)1.0f);
        }
    }
}

