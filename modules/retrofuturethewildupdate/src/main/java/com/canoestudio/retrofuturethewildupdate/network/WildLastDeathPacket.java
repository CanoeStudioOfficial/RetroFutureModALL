package com.canoestudio.retrofuturethewildupdate.network;

import javax.annotation.Nullable;

import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

import com.canoestudio.retrofuturethewildupdate.RetroFutureTheWildUpdate;

public final class WildLastDeathPacket implements IMessage {
    private int dimension;
    private BlockPos pos;

    public WildLastDeathPacket() {
    }

    public WildLastDeathPacket(int dimension, @Nullable BlockPos pos) {
        this.dimension = dimension;
        this.pos = pos;
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        if (buffer.readBoolean()) {
            dimension = buffer.readInt();
            pos = new BlockPos(buffer.readInt(), buffer.readInt(),
                    buffer.readInt());
        }
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        buffer.writeBoolean(pos != null);
        if (pos != null) {
            buffer.writeInt(dimension);
            buffer.writeInt(pos.getX());
            buffer.writeInt(pos.getY());
            buffer.writeInt(pos.getZ());
        }
    }

    public static final class Handler
            implements IMessageHandler<WildLastDeathPacket, IMessage> {
        @Override
        public IMessage onMessage(WildLastDeathPacket message,
                                  MessageContext context) {
            RetroFutureTheWildUpdate.proxy.handleLastDeathLocation(
                    message.dimension, message.pos);
            return null;
        }
    }
}
