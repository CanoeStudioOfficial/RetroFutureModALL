/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.SharedMonsterAttributes
 *  net.minecraft.entity.ai.attributes.IAttributeInstance
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.ItemStack
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.event.entity.living.LivingHurtEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$PlayerTickEvent
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.common;

import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import xy177.farmersfuturedelight.common.entity.EntityTrident;
import xy177.farmersfuturedelight.common.network.FFDNetwork;
import xy177.farmersfuturedelight.common.registry.FFDEnchantments;
import xy177.farmersfuturedelight.common.registry.FFDItems;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDRiptide {
    private static final String TICKS_TAG = "farmers_future_delight.riptideTicks";
    private static final Map<EntityPlayer, AxisAlignedBB> PREVIOUS_BOUNDS = new WeakHashMap<EntityPlayer, AxisAlignedBB>();

    private FFDRiptide() {
    }

    public static void start(EntityPlayer player, int ticks) {
        FFDRiptide.setTicks(player, ticks);
        if (!player.field_70170_p.field_72995_K && player instanceof EntityPlayerMP && player.field_70170_p instanceof WorldServer) {
            FFDNetwork.sendRiptideState((EntityPlayerMP)player, ticks);
        }
    }

    public static void setClientTicks(EntityPlayer player, int ticks) {
        FFDRiptide.setTicks(player, ticks);
    }

    public static int getTicks(EntityPlayer player) {
        return player == null ? 0 : player.getEntityData().func_74762_e(TICKS_TAG);
    }

    public static boolean isActive(EntityPlayer player) {
        return FFDRiptide.getTicks(player) > 0;
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        int remaining;
        int ticks = FFDRiptide.getTicks(event.player);
        if (ticks <= 0) {
            PREVIOUS_BOUNDS.remove(event.player);
            return;
        }
        if (event.phase == TickEvent.Phase.START) {
            if (event.side == Side.SERVER) {
                PREVIOUS_BOUNDS.put(event.player, event.player.func_174813_aQ());
            }
            return;
        }
        if (event.side == Side.CLIENT) {
            FFDRiptide.setTicks(event.player, ticks - 1);
            return;
        }
        AxisAlignedBB previous = PREVIOUS_BOUNDS.remove(event.player);
        AxisAlignedBB area = previous == null ? event.player.func_174813_aQ() : previous.func_111270_a(event.player.func_174813_aQ());
        boolean hit = FFDRiptide.attackFirstTarget(event.player, area);
        int n = remaining = hit || event.player.field_70123_F ? 0 : ticks - 1;
        if (hit) {
            event.player.field_70159_w *= -0.2;
            event.player.field_70181_x *= -0.2;
            event.player.field_70179_y *= -0.2;
        }
        FFDRiptide.setTicks(event.player, remaining);
        if (remaining <= 0 && event.player instanceof EntityPlayerMP && event.player.field_70170_p instanceof WorldServer) {
            FFDNetwork.sendRiptideState((EntityPlayerMP)event.player, 0);
        }
    }

    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        Entity source = event.getSource().func_76346_g();
        if (!(source instanceof EntityLivingBase) || event.getSource().func_76364_f() instanceof EntityTrident) {
            return;
        }
        ItemStack held = ((EntityLivingBase)source).func_184614_ca();
        if (!FFDItems.isTridentStack(held) || !FFDEnchantments.isImpalingDamageTarget(event.getEntityLiving())) {
            return;
        }
        int level = FFDEnchantments.getImpaling(held);
        if (level > 0) {
            event.setAmount(event.getAmount() + (float)level * 2.5f);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static boolean attackFirstTarget(EntityPlayer player, AxisAlignedBB area) {
        List entities = player.field_70170_p.func_72839_b((Entity)player, area);
        for (Entity entity : entities) {
            if (!(entity instanceof EntityLivingBase) || !entity.func_70067_L() || entity.field_70128_L || entity.func_184223_x((Entity)player) || entity instanceof EntityPlayer && !player.func_96122_a((EntityPlayer)entity)) continue;
            IAttributeInstance damage = player.func_110148_a(SharedMonsterAttributes.field_111264_e);
            double baseDamage = damage.func_111125_b();
            damage.func_111128_a(baseDamage - 1.0);
            try {
                player.func_71059_n(entity);
            }
            finally {
                damage.func_111128_a(baseDamage);
            }
            return true;
        }
        return false;
    }

    private static void setTicks(EntityPlayer player, int ticks) {
        NBTTagCompound data = player.getEntityData();
        if (ticks > 0) {
            data.func_74768_a(TICKS_TAG, ticks);
        } else {
            data.func_82580_o(TICKS_TAG);
        }
    }
}

