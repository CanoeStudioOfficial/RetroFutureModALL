/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.entity.projectile.EntityArrow
 *  net.minecraft.entity.projectile.EntityThrowable
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$PlayerTickEvent
 */
package xy177.farmersfuturedelight.common.vibration;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import xy177.farmersfuturedelight.common.entity.EntityWarden;
import xy177.farmersfuturedelight.common.vibration.FFDVibrations;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDWardenWarning {
    private static final String KEY = "FFDWardenWarning";
    private static final int WARNING_RANGE = 16;
    public static final int MAX_LEVEL = 4;
    private static final int COOLDOWN = 200;
    private static final int DECAY = 12000;

    private FFDWardenWarning() {
    }

    @Nullable
    public static EntityPlayerMP player(@Nullable Entity source) {
        if (source instanceof EntityPlayerMP) {
            return (EntityPlayerMP)source;
        }
        if (source == null) {
            return null;
        }
        if (source.func_184179_bs() instanceof EntityPlayerMP) {
            return (EntityPlayerMP)source.func_184179_bs();
        }
        if (source instanceof EntityArrow && ((EntityArrow)source).field_70250_c instanceof EntityPlayerMP) {
            return (EntityPlayerMP)((EntityArrow)source).field_70250_c;
        }
        if (source instanceof EntityThrowable && ((EntityThrowable)source).func_85052_h() instanceof EntityPlayerMP) {
            return (EntityPlayerMP)((EntityThrowable)source).func_85052_h();
        }
        if (source instanceof EntityItem && ((EntityItem)source).func_145798_i() != null && source.field_70170_p instanceof WorldServer) {
            EntityPlayer owner = source.field_70170_p.func_72924_a(((EntityItem)source).func_145798_i());
            return owner instanceof EntityPlayerMP ? (EntityPlayerMP)owner : null;
        }
        return null;
    }

    public static boolean eligible(@Nullable EntityPlayerMP player) {
        return player != null && player.func_70089_S() && !player.func_175149_v();
    }

    public static int warn(WorldServer world, BlockPos pos, EntityPlayerMP source) {
        if (EntityWarden.hasNearbyWarden(world, pos)) {
            return 0;
        }
        Vec3d center = FFDVibrations.center(pos);
        List players = world.func_175647_a(EntityPlayerMP.class, new AxisAlignedBB(pos).func_186662_g(16.0), player -> FFDWardenWarning.eligible(player) && player.func_70092_e(center.field_72450_a, center.field_72448_b, center.field_72449_c) < 256.0);
        if (!players.contains(source)) {
            players.add(source);
        }
        int highest = 0;
        for (EntityPlayerMP player2 : players) {
            NBTTagCompound warning = FFDWardenWarning.persistent((EntityPlayer)player2).func_74775_l(KEY);
            if (warning.func_74762_e("Cooldown") > 0) {
                return 0;
            }
            highest = Math.max(highest, warning.func_74762_e("Level"));
        }
        int level = Math.min(4, highest + 1);
        for (EntityPlayerMP player3 : players) {
            NBTTagCompound warning = new NBTTagCompound();
            warning.func_74768_a("Level", level);
            warning.func_74768_a("Cooldown", 200);
            warning.func_74768_a("UntilDecay", 12000);
            NBTTagCompound persisted = FFDWardenWarning.persistent((EntityPlayer)player3);
            persisted.func_74782_a(KEY, (NBTBase)warning);
            player3.getEntityData().func_74782_a("PlayerPersisted", (NBTBase)persisted);
        }
        return level;
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        int untilDecay;
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof EntityPlayerMP)) {
            return;
        }
        NBTTagCompound persisted = FFDWardenWarning.persistent(event.player);
        if (!persisted.func_150297_b(KEY, 10)) {
            return;
        }
        NBTTagCompound warning = persisted.func_74775_l(KEY);
        int cooldown = warning.func_74762_e("Cooldown");
        if (cooldown > 0) {
            warning.func_74768_a("Cooldown", cooldown - 1);
        }
        if ((untilDecay = warning.func_74762_e("UntilDecay") - 1) <= 0) {
            int level = warning.func_74762_e("Level") - 1;
            if (level <= 0) {
                persisted.func_82580_o(KEY);
                return;
            }
            warning.func_74768_a("Level", level);
            untilDecay = 12000;
        }
        warning.func_74768_a("UntilDecay", untilDecay);
    }

    private static NBTTagCompound persistent(EntityPlayer player) {
        return player.getEntityData().func_74775_l("PlayerPersisted");
    }
}

