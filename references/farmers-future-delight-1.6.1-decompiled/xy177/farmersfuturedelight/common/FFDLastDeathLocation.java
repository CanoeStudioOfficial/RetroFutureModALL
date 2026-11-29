/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.math.BlockPos
 *  net.minecraftforge.event.entity.living.LivingDeathEvent
 *  net.minecraftforge.event.entity.player.PlayerEvent$Clone
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.PlayerEvent$PlayerChangedDimensionEvent
 *  net.minecraftforge.fml.common.gameevent.PlayerEvent$PlayerLoggedInEvent
 *  net.minecraftforge.fml.common.gameevent.PlayerEvent$PlayerRespawnEvent
 */
package xy177.farmersfuturedelight.common;

import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import xy177.farmersfuturedelight.common.network.FFDNetwork;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDLastDeathLocation {
    private static final String KEY = "FFDLastDeathLocation";

    private FFDLastDeathLocation() {
    }

    public static void set(EntityPlayer player, int dimension, @Nullable BlockPos pos) {
        if (pos == null) {
            player.getEntityData().func_82580_o(KEY);
            return;
        }
        NBTTagCompound location = new NBTTagCompound();
        location.func_74768_a("Dimension", dimension);
        location.func_74768_a("X", pos.func_177958_n());
        location.func_74768_a("Y", pos.func_177956_o());
        location.func_74768_a("Z", pos.func_177952_p());
        player.getEntityData().func_74782_a(KEY, (NBTBase)location);
    }

    @Nullable
    public static BlockPos target(EntityPlayer player) {
        NBTTagCompound data = player.getEntityData();
        if (!data.func_150297_b(KEY, 10)) {
            return null;
        }
        NBTTagCompound location = data.func_74775_l(KEY);
        return location.func_74762_e("Dimension") == player.field_70170_p.field_73011_w.getDimension() ? FFDLastDeathLocation.position(location) : null;
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onDeath(LivingDeathEvent event) {
        if (event.getEntityLiving() instanceof EntityPlayerMP) {
            EntityPlayerMP player = (EntityPlayerMP)event.getEntityLiving();
            FFDLastDeathLocation.set((EntityPlayer)player, player.field_70170_p.field_73011_w.getDimension(), player.func_180425_c());
        }
    }

    @SubscribeEvent
    public static void onClone(PlayerEvent.Clone event) {
        NBTTagCompound original = event.getOriginal().getEntityData();
        if (original.func_150297_b(KEY, 10)) {
            event.getEntityPlayer().getEntityData().func_74782_a(KEY, (NBTBase)original.func_74775_l(KEY).func_74737_b());
        }
    }

    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        FFDLastDeathLocation.sync(event.player);
    }

    @SubscribeEvent
    public static void onRespawn(PlayerEvent.PlayerRespawnEvent event) {
        FFDLastDeathLocation.sync(event.player);
    }

    @SubscribeEvent
    public static void onChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        FFDLastDeathLocation.sync(event.player);
    }

    private static void sync(EntityPlayer player) {
        if (!(player instanceof EntityPlayerMP)) {
            return;
        }
        NBTTagCompound data = player.getEntityData();
        NBTTagCompound location = data.func_74775_l(KEY);
        BlockPos pos = data.func_150297_b(KEY, 10) ? FFDLastDeathLocation.position(location) : null;
        FFDNetwork.sendLastDeathLocation((EntityPlayerMP)player, location.func_74762_e("Dimension"), pos);
    }

    private static BlockPos position(NBTTagCompound location) {
        return new BlockPos(location.func_74762_e("X"), location.func_74762_e("Y"), location.func_74762_e("Z"));
    }
}

