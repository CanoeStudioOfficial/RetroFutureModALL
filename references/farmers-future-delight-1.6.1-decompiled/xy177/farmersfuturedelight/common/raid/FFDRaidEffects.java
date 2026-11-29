/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.EnumDifficulty
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.event.entity.living.PotionEvent$PotionAddedEvent
 *  net.minecraftforge.event.entity.living.PotionEvent$PotionExpiryEvent
 *  net.minecraftforge.event.entity.living.PotionEvent$PotionRemoveEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$WorldTickEvent
 */
package xy177.farmersfuturedelight.common.raid;

import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.entity.living.PotionEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import xy177.farmersfuturedelight.common.raid.FFDRaidManager;
import xy177.farmersfuturedelight.common.raid.RaidVillages;
import xy177.farmersfuturedelight.common.registry.FFDRaidContent;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDRaidEffects {
    public static final String ANCHOR_TAG = "FFDRaidOmenPosition";
    private static final String EXPIRED_TAG = "FFDRaidOmenExpired";

    private FFDRaidEffects() {
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onRemoved(PotionEvent.PotionRemoveEvent event) {
        if (event.getPotion() == FFDRaidContent.RAID_OMEN && !event.isCanceled()) {
            event.getEntityLiving().getEntityData().func_82580_o(ANCHOR_TAG);
            event.getEntityLiving().getEntityData().func_82580_o(EXPIRED_TAG);
        }
    }

    @SubscribeEvent
    public static void onExpired(PotionEvent.PotionExpiryEvent event) {
        if (!event.getEntityLiving().field_70170_p.field_72995_K && event.getPotionEffect() != null && event.getPotionEffect().func_188419_a() == FFDRaidContent.RAID_OMEN) {
            event.getEntityLiving().getEntityData().func_74768_a(EXPIRED_TAG, event.getPotionEffect().func_76458_c() + 1);
        }
    }

    @SubscribeEvent
    public static void onAdded(PotionEvent.PotionAddedEvent event) {
        if (event.getEntityLiving().field_70170_p.field_72995_K || event.getOldPotionEffect() != null) {
            return;
        }
        if (event.getPotionEffect().func_188419_a() == FFDRaidContent.BAD_OMEN) {
            event.getEntityLiving().field_70170_p.func_184133_a(null, event.getEntityLiving().func_180425_c(), FFDRaidContent.BAD_OMEN_APPLY, SoundCategory.PLAYERS, 1.0f, 1.0f);
        } else if (event.getPotionEffect().func_188419_a() == FFDRaidContent.RAID_OMEN) {
            event.getEntityLiving().field_70170_p.func_184133_a(null, event.getEntityLiving().func_180425_c(), FFDRaidContent.RAID_OMEN_APPLY, SoundCategory.PLAYERS, 1.0f, 1.0f);
        }
    }

    @SubscribeEvent
    public static void onWorldTick(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.world instanceof WorldServer)) {
            return;
        }
        WorldServer world = (WorldServer)event.world;
        for (EntityPlayer player : new ArrayList(world.field_73010_i)) {
            PotionEffect badOmen;
            if (!(player instanceof EntityPlayerMP)) continue;
            EntityPlayerMP serverPlayer = (EntityPlayerMP)player;
            NBTTagCompound data = player.getEntityData();
            if (data.func_150297_b(EXPIRED_TAG, 99)) {
                int level = data.func_74762_e(EXPIRED_TAG);
                data.func_82580_o(EXPIRED_TAG);
                if (!player.func_70644_a(FFDRaidContent.RAID_OMEN)) {
                    if (data.func_150297_b(ANCHOR_TAG, 10) && player.func_70089_S() && !player.func_175149_v()) {
                        NBTTagCompound anchor = data.func_74775_l(ANCHOR_TAG);
                        FFDRaidManager.createOrExtend(serverPlayer, new BlockPos(anchor.func_74762_e("X"), anchor.func_74762_e("Y"), anchor.func_74762_e("Z")), Math.max(1, Math.min(5, level)));
                    }
                    data.func_82580_o(ANCHOR_TAG);
                }
            }
            if ((badOmen = player.func_70660_b(FFDRaidContent.BAD_OMEN)) == null || !player.func_70089_S() || player.func_175149_v() || world.func_175659_aa() == EnumDifficulty.PEACEFUL || !RaidVillages.isVillage(world, player.func_180425_c()) || !FFDRaidManager.canAcceptOmen(world, player.func_180425_c())) continue;
            int amplifier = badOmen.func_76458_c();
            player.func_184589_d(FFDRaidContent.BAD_OMEN);
            if (player.func_70644_a(FFDRaidContent.BAD_OMEN)) continue;
            player.func_70690_d(new PotionEffect(FFDRaidContent.RAID_OMEN, 600, amplifier));
            if (!player.func_70644_a(FFDRaidContent.RAID_OMEN)) continue;
            BlockPos position = player.func_180425_c();
            NBTTagCompound anchor = new NBTTagCompound();
            anchor.func_74768_a("X", position.func_177958_n());
            anchor.func_74768_a("Y", position.func_177956_o());
            anchor.func_74768_a("Z", position.func_177952_p());
            data.func_74782_a(ANCHOR_TAG, (NBTBase)anchor);
        }
    }
}

