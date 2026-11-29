/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.util.math.BlockPos
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package xy177.farmersfuturedelight.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import xy177.farmersfuturedelight.FarmerFutureDelight;

public final class PacketFluidloggedUpdate
implements IMessage {
    private int dimension;
    private long position;
    private String fluidName;

    public PacketFluidloggedUpdate() {
    }

    public PacketFluidloggedUpdate(int dimension, BlockPos pos, String fluidName) {
        this.dimension = dimension;
        this.position = pos.func_177986_g();
        this.fluidName = fluidName == null ? "" : fluidName;
    }

    public void fromBytes(ByteBuf buffer) {
        this.dimension = buffer.readInt();
        this.position = buffer.readLong();
        this.fluidName = ByteBufUtils.readUTF8String((ByteBuf)buffer);
    }

    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(this.dimension);
        buffer.writeLong(this.position);
        ByteBufUtils.writeUTF8String((ByteBuf)buffer, (String)this.fluidName);
    }

    public static final class Handler
    implements IMessageHandler<PacketFluidloggedUpdate, IMessage> {
        public IMessage onMessage(PacketFluidloggedUpdate message, MessageContext context) {
            FarmerFutureDelight.proxy.handleFluidloggedUpdate(message.dimension, BlockPos.func_177969_a((long)message.position), message.fluidName);
            return null;
        }
    }
}

