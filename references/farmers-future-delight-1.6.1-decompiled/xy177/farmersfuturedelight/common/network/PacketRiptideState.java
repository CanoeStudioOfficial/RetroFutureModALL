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

public final class PacketRiptideState
implements IMessage {
    private int entityId;
    private int ticks;

    public PacketRiptideState() {
    }

    public PacketRiptideState(int entityId, int ticks) {
        this.entityId = entityId;
        this.ticks = ticks;
    }

    public void fromBytes(ByteBuf buffer) {
        this.entityId = buffer.readInt();
        this.ticks = buffer.readUnsignedByte();
    }

    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(this.entityId);
        buffer.writeByte(this.ticks);
    }

    public static final class Handler
    implements IMessageHandler<PacketRiptideState, IMessage> {
        public IMessage onMessage(PacketRiptideState message, MessageContext context) {
            FarmerFutureDelight.proxy.handleRiptideState(message.entityId, message.ticks);
            return null;
        }
    }
}

