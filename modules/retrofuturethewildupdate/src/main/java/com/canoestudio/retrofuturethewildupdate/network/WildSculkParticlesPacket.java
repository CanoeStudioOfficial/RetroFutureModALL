package com.canoestudio.retrofuturethewildupdate.network;

import com.canoestudio.retrofuturethewildupdate.RetroFutureTheWildUpdate;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public final class WildSculkParticlesPacket implements IMessage {
    private int dimension;
    private BlockPos pos;
    private int effect;

    public WildSculkParticlesPacket() {
    }

    public WildSculkParticlesPacket(int dimension, BlockPos pos,
                                    int effect) {
        this.dimension = dimension;
        this.pos = pos.toImmutable();
        this.effect = effect;
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        dimension = buffer.readInt();
        pos = BlockPos.fromLong(buffer.readLong());
        effect = buffer.readShort();
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(dimension);
        buffer.writeLong(pos.toLong());
        buffer.writeShort(effect);
    }

    public static final class Handler
            implements IMessageHandler<WildSculkParticlesPacket, IMessage> {
        @Override
        public IMessage onMessage(WildSculkParticlesPacket message,
                                  MessageContext context) {
            if (message.effect >= -2 && message.effect < 384) {
                RetroFutureTheWildUpdate.proxy.handleSculkParticles(
                        message.dimension, message.pos, message.effect);
            }
            return null;
        }
    }
}
