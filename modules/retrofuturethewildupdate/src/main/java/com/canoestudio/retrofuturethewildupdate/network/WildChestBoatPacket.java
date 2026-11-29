package com.canoestudio.retrofuturethewildupdate.network;

import com.canoestudio.retrofuturethewildupdate.common.entity.EntityChestBoat;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public final class WildChestBoatPacket implements IMessage {
    @Override
    public void fromBytes(ByteBuf buffer) {
    }

    @Override
    public void toBytes(ByteBuf buffer) {
    }

    public static final class Handler
            implements IMessageHandler<WildChestBoatPacket, IMessage> {
        @Override
        public IMessage onMessage(WildChestBoatPacket message,
                                  MessageContext context) {
            EntityPlayerMP player = context.getServerHandler().player;
            player.getServerWorld().addScheduledTask(() -> {
                Entity vehicle = player.getRidingEntity();
                if (player.isEntityAlive() && !player.isSpectator()
                        && vehicle instanceof EntityChestBoat) {
                    ((EntityChestBoat) vehicle).openStorage(player);
                }
            });
            return null;
        }
    }
}
