package com.canoestudio.retrofuturethewildupdate;

import com.canoestudio.retrofuturethewildupdate.network.WildChestBoatPacket;
import com.canoestudio.retrofuturethewildupdate.network.WildSculkParticlesPacket;
import com.canoestudio.retrofuturethewildupdate.network.WildSonicBoomPacket;
import com.canoestudio.retrofuturethewildupdate.network.WildVibrationPacket;
import com.canoestudio.retrofuturethewildupdate.network.WildLastDeathPacket;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;

public final class WildNetwork {
    public static final int SCULK_SHRIEK = -2;
    public static final int SCULK_BLOOM = -1;
    private static final SimpleNetworkWrapper CHANNEL =
            NetworkRegistry.INSTANCE.newSimpleChannel(
                    Tags.MOD_ID + ":wild");
    private static boolean initialized;

    private WildNetwork() {
    }

    public static void init() {
        if (!initialized) {
            initialized = true;
            CHANNEL.registerMessage(WildChestBoatPacket.Handler.class,
                    WildChestBoatPacket.class, 0, Side.SERVER);
            CHANNEL.registerMessage(WildSculkParticlesPacket.Handler.class,
                    WildSculkParticlesPacket.class, 1, Side.CLIENT);
            CHANNEL.registerMessage(WildSonicBoomPacket.Handler.class,
                    WildSonicBoomPacket.class, 2, Side.CLIENT);
            CHANNEL.registerMessage(WildVibrationPacket.Handler.class,
                    WildVibrationPacket.class, 3, Side.CLIENT);
            CHANNEL.registerMessage(WildLastDeathPacket.Handler.class,
                    WildLastDeathPacket.class, 4, Side.CLIENT);
        }
    }

    public static void openChestBoatInventory() {
        CHANNEL.sendToServer(new WildChestBoatPacket());
    }

    public static void sendSonicBoom(World world, Vec3d start, Vec3d direction) {
        if (world == null || world.isRemote || direction == null
                || direction.lengthSquared() < 1.0E-7D) {
            return;
        }
        CHANNEL.sendToAllAround(
                new WildSonicBoomPacket(world.provider.getDimension(),
                        start, direction),
                target(world, start, 64.0D));
    }

    public static void sendSculkParticles(World world, BlockPos pos,
                                          int effect) {
        if (world == null || world.isRemote || pos == null) {
            return;
        }
        CHANNEL.sendToAllAround(
                new WildSculkParticlesPacket(
                        world.provider.getDimension(), pos, effect),
                target(world, new Vec3d(pos.getX() + 0.5D,
                        pos.getY() + 0.5D, pos.getZ() + 0.5D), 64.0D));
    }

    public static void sendVibration(World world, Vec3d origin, BlockPos destination,
                                     int remaining) {
        if (world == null || world.isRemote || origin == null || destination == null) {
            return;
        }
        CHANNEL.sendToAllAround(
                new WildVibrationPacket(
                        world.provider.getDimension(), origin,
                        destination, remaining),
                target(world, origin, 64.0D));
    }

    public static void sendLastDeath(EntityPlayerMP player, int dimension,
                                     BlockPos pos) {
        CHANNEL.sendTo(new WildLastDeathPacket(dimension, pos), player);
    }

    private static NetworkRegistry.TargetPoint target(World world,
                                                      Vec3d pos,
                                                      double range) {
        return new NetworkRegistry.TargetPoint(
                world.provider.getDimension(), pos.x, pos.y, pos.z, range);
    }
}
