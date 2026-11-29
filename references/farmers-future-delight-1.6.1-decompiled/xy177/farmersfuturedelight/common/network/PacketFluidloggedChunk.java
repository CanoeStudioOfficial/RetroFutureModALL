/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package xy177.farmersfuturedelight.common.network;

import io.netty.buffer.ByteBuf;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import xy177.farmersfuturedelight.FarmerFutureDelight;

public final class PacketFluidloggedChunk
implements IMessage {
    private int dimension;
    private int chunkX;
    private int chunkZ;
    private Map<Long, String> fluids = new LinkedHashMap<Long, String>();

    public PacketFluidloggedChunk() {
    }

    public PacketFluidloggedChunk(int dimension, int chunkX, int chunkZ, Map<Long, String> fluids) {
        this.dimension = dimension;
        this.chunkX = chunkX;
        this.chunkZ = chunkZ;
        this.fluids.putAll(fluids);
    }

    public void fromBytes(ByteBuf buffer) {
        this.dimension = buffer.readInt();
        this.chunkX = buffer.readInt();
        this.chunkZ = buffer.readInt();
        int count = ByteBufUtils.readVarInt((ByteBuf)buffer, (int)3);
        if (count < 0 || count > 65536) {
            throw new IllegalArgumentException("Invalid fluidlogged entry count: " + count);
        }
        this.fluids = new LinkedHashMap<Long, String>();
        for (int index = 0; index < count; ++index) {
            this.fluids.put(buffer.readLong(), ByteBufUtils.readUTF8String((ByteBuf)buffer));
        }
    }

    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(this.dimension);
        buffer.writeInt(this.chunkX);
        buffer.writeInt(this.chunkZ);
        ByteBufUtils.writeVarInt((ByteBuf)buffer, (int)this.fluids.size(), (int)3);
        for (Map.Entry<Long, String> entry : this.fluids.entrySet()) {
            buffer.writeLong(entry.getKey().longValue());
            ByteBufUtils.writeUTF8String((ByteBuf)buffer, (String)entry.getValue());
        }
    }

    public static final class Handler
    implements IMessageHandler<PacketFluidloggedChunk, IMessage> {
        public IMessage onMessage(PacketFluidloggedChunk message, MessageContext context) {
            FarmerFutureDelight.proxy.handleFluidloggedChunk(message.dimension, message.chunkX, message.chunkZ, message.fluids);
            return null;
        }
    }
}

