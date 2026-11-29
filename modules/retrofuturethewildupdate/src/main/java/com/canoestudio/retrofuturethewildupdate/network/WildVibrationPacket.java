package com.canoestudio.retrofuturethewildupdate.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

import com.canoestudio.retrofuturethewildupdate.RetroFutureTheWildUpdate;

public final class WildVibrationPacket implements IMessage {
    private int dimension;
    private Vec3d origin;
    private BlockPos target;
    private int ticks;

    public WildVibrationPacket() {
    }

    public WildVibrationPacket(int dimension, Vec3d origin,
                               BlockPos target, int ticks) {
        this.dimension = dimension;
        this.origin = origin;
        this.target = target;
        this.ticks = ticks;
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        dimension = buffer.readInt();
        origin = new Vec3d(buffer.readDouble(), buffer.readDouble(),
                buffer.readDouble());
        target = BlockPos.fromLong(buffer.readLong());
        ticks = buffer.readUnsignedByte();
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(dimension);
        buffer.writeDouble(origin.x);
        buffer.writeDouble(origin.y);
        buffer.writeDouble(origin.z);
        buffer.writeLong(target.toLong());
        buffer.writeByte(ticks);
    }

    public static final class Handler
            implements IMessageHandler<WildVibrationPacket, IMessage> {
        @Override
        public IMessage onMessage(WildVibrationPacket message,
                                  MessageContext context) {
            if (message.ticks >= 1 && message.ticks <= 16) {
                RetroFutureTheWildUpdate.proxy.handleVibration(
                        message.dimension, message.origin,
                        message.target, message.ticks);
            }
            return null;
        }
    }
}
