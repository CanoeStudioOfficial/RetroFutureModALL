package com.canoestudio.retrofuturecore.api.client;

import net.minecraft.world.World;

public final class RFCParticleBridge {
    private static volatile Factory factory;

    private RFCParticleBridge() {
    }

    public static void install(Factory particleFactory) {
        factory = particleFactory;
    }

    public static void spawnConduit(World world, double x, double y, double z,
                                    double motionX, double motionY, double motionZ) {
        Factory current = factory;
        if (current != null) {
            current.spawnConduit(world, x, y, z, motionX, motionY, motionZ);
        }
    }

    public static void spawnBubbleColumn(World world, double x, double y, double z,
                                         double motionX, double motionY, double motionZ) {
        Factory current = factory;
        if (current != null) {
            current.spawnBubbleColumn(world, x, y, z, motionX, motionY, motionZ);
        }
    }

    public interface Factory {
        void spawnConduit(World world, double x, double y, double z,
                          double motionX, double motionY, double motionZ);

        void spawnBubbleColumn(World world, double x, double y, double z,
                               double motionX, double motionY, double motionZ);
    }
}
