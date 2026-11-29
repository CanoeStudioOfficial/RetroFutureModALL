/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package xy177.farmersfuturedelight.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import xy177.farmersfuturedelight.FarmerFutureDelight;

public final class PacketDripstoneParticle
implements IMessage {
    private double x;
    private double y;
    private double z;
    private boolean lava;

    public PacketDripstoneParticle() {
    }

    public PacketDripstoneParticle(double x, double y, double z, boolean lava) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.lava = lava;
    }

    public void fromBytes(ByteBuf buffer) {
        this.x = buffer.readDouble();
        this.y = buffer.readDouble();
        this.z = buffer.readDouble();
        this.lava = buffer.readBoolean();
    }

    public void toBytes(ByteBuf buffer) {
        buffer.writeDouble(this.x);
        buffer.writeDouble(this.y);
        buffer.writeDouble(this.z);
        buffer.writeBoolean(this.lava);
    }

    public static final class Handler
    implements IMessageHandler<PacketDripstoneParticle, IMessage> {
        public IMessage onMessage(PacketDripstoneParticle message, MessageContext context) {
            FarmerFutureDelight.proxy.handleDripstoneParticle(message.x, message.y, message.z, message.lava);
            return null;
        }
    }
}

