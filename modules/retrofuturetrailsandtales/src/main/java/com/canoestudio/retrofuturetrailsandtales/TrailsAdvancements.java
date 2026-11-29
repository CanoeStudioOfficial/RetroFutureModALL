package com.canoestudio.retrofuturetrailsandtales;

import net.minecraft.entity.player.EntityPlayerMP;

public final class TrailsAdvancements {
    public static final Trigger FEED_SNIFFLET = new Trigger();
    public static final Trigger SNIFFER_DIGS = new Trigger();

    private TrailsAdvancements() {
    }

    public static final class Trigger {
        public void trigger(EntityPlayerMP player) {
        }
    }
}
