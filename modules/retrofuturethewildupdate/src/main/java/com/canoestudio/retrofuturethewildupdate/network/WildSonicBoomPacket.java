package com.canoestudio.retrofuturethewildupdate.network;

import com.canoestudio.retrofuturethewildupdate.RetroFutureTheWildUpdate;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public final class WildSonicBoomPacket implements IMessage {
    private int dimension;
    private Vec3d start;
    private Vec3d direction;

    public WildSonicBoomPacket() {
    }

    public WildSonicBoomPacket(int dimension, Vec3d start,
                               Vec3d direction) {
        this.dimension = dimension;
        this.start = start;
        this.direction = direction;
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        dimension = buffer.readInt();
        start = new Vec3d(buffer.readDouble(), buffer.readDouble(),
                buffer.readDouble());
        direction = new Vec3d(buffer.readDouble(), buffer.readDouble(),
                buffer.readDouble());
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(dimension);
        buffer.writeDouble(start.x);
        buffer.writeDouble(start.y);
        buffer.writeDouble(start.z);
        buffer.writeDouble(direction.x);
        buffer.writeDouble(direction.y);
        buffer.writeDouble(direction.z);
    }

    public static final class Handler
            implements IMessageHandler<WildSonicBoomPacket, IMessage> {
        @Override
        public IMessage onMessage(WildSonicBoomPacket message,
                                  MessageContext context) {
            RetroFutureTheWildUpdate.proxy.handleSonicBoom(
                    message.dimension, message.start, message.direction);
            return null;
        }
    }
}
