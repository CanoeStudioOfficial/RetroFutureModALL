/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  javax.annotation.Nullable
 *  net.minecraft.util.math.BlockPos
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package xy177.farmersfuturedelight.common.network;

import io.netty.buffer.ByteBuf;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import xy177.farmersfuturedelight.FarmerFutureDelight;

public final class PacketLastDeathLocation
implements IMessage {
    private int dimension;
    private BlockPos pos;

    public PacketLastDeathLocation() {
    }

    public PacketLastDeathLocation(int dimension, @Nullable BlockPos pos) {
        this.dimension = dimension;
        this.pos = pos;
    }

    public void fromBytes(ByteBuf buffer) {
        if (buffer.readBoolean()) {
            this.dimension = buffer.readInt();
            this.pos = new BlockPos(buffer.readInt(), buffer.readInt(), buffer.readInt());
        }
    }

    public void toBytes(ByteBuf buffer) {
        buffer.writeBoolean(this.pos != null);
        if (this.pos != null) {
            buffer.writeInt(this.dimension);
            buffer.writeInt(this.pos.func_177958_n());
            buffer.writeInt(this.pos.func_177956_o());
            buffer.writeInt(this.pos.func_177952_p());
        }
    }

    public static final class Handler
    implements IMessageHandler<PacketLastDeathLocation, IMessage> {
        public IMessage onMessage(PacketLastDeathLocation message, MessageContext context) {
            FarmerFutureDelight.proxy.handleLastDeathLocation(message.dimension, message.pos);
            return null;
        }
    }
}

