/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package xy177.farmersfuturedelight.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import xy177.farmersfuturedelight.FarmerFutureDelight;

public final class PacketVibration
implements IMessage {
    private int dimension;
    private Vec3d origin;
    private BlockPos target;
    private int ticks;

    public PacketVibration() {
    }

    public PacketVibration(int dimension, Vec3d origin, BlockPos target, int ticks) {
        this.dimension = dimension;
        this.origin = origin;
        this.target = target;
        this.ticks = ticks;
    }

    public void fromBytes(ByteBuf buffer) {
        this.dimension = buffer.readInt();
        this.origin = new Vec3d(buffer.readDouble(), buffer.readDouble(), buffer.readDouble());
        this.target = BlockPos.func_177969_a((long)buffer.readLong());
        this.ticks = buffer.readUnsignedByte();
    }

    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(this.dimension);
        buffer.writeDouble(this.origin.field_72450_a);
        buffer.writeDouble(this.origin.field_72448_b);
        buffer.writeDouble(this.origin.field_72449_c);
        buffer.writeLong(this.target.func_177986_g());
        buffer.writeByte(this.ticks);
    }

    public static final class Handler
    implements IMessageHandler<PacketVibration, IMessage> {
        public IMessage onMessage(PacketVibration message, MessageContext context) {
            if (message.ticks >= 1 && message.ticks <= 16) {
                FarmerFutureDelight.proxy.handleVibration(message.dimension, message.origin, message.target, message.ticks);
            }
            return null;
        }
    }
}

