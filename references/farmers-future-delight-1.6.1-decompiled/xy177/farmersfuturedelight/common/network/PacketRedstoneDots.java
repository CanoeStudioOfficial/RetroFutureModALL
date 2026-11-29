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

public final class PacketRedstoneDots
implements IMessage {
    private int dimension;
    private int chunkX;
    private int chunkZ;
    private long[] positions;

    public PacketRedstoneDots() {
    }

    public PacketRedstoneDots(int dimension, int chunkX, int chunkZ, long[] positions) {
        this.dimension = dimension;
        this.chunkX = chunkX;
        this.chunkZ = chunkZ;
        this.positions = positions;
    }

    public void fromBytes(ByteBuf buffer) {
        this.dimension = buffer.readInt();
        this.chunkX = buffer.readInt();
        this.chunkZ = buffer.readInt();
        int count = buffer.readInt();
        if (count < 0 || count > 131072 || count > buffer.readableBytes() / 8) {
            throw new IllegalArgumentException("Invalid redstone positions");
        }
        this.positions = new long[count];
        for (int index = 0; index < count; ++index) {
            this.positions[index] = buffer.readLong();
        }
    }

    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(this.dimension);
        buffer.writeInt(this.chunkX);
        buffer.writeInt(this.chunkZ);
        buffer.writeInt(this.positions.length);
        for (long pos : this.positions) {
            buffer.writeLong(pos);
        }
    }

    public static final class Handler
    implements IMessageHandler<PacketRedstoneDots, IMessage> {
        public IMessage onMessage(PacketRedstoneDots message, MessageContext context) {
            FarmerFutureDelight.proxy.handleRedstoneDots(message.dimension, message.chunkX, message.chunkZ, message.positions);
            return null;
        }
    }
}

