/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.util.math.Vec3d
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package xy177.farmersfuturedelight.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import xy177.farmersfuturedelight.FarmerFutureDelight;

public final class PacketSonicBoom
implements IMessage {
    private int dimension;
    private Vec3d start;
    private Vec3d direction;

    public PacketSonicBoom() {
    }

    public PacketSonicBoom(int dimension, Vec3d start, Vec3d direction) {
        this.dimension = dimension;
        this.start = start;
        this.direction = direction;
    }

    public void fromBytes(ByteBuf buffer) {
        this.dimension = buffer.readInt();
        this.start = new Vec3d(buffer.readDouble(), buffer.readDouble(), buffer.readDouble());
        this.direction = new Vec3d((double)buffer.readFloat(), (double)buffer.readFloat(), (double)buffer.readFloat());
    }

    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(this.dimension);
        buffer.writeDouble(this.start.field_72450_a).writeDouble(this.start.field_72448_b).writeDouble(this.start.field_72449_c);
        buffer.writeFloat((float)this.direction.field_72450_a).writeFloat((float)this.direction.field_72448_b).writeFloat((float)this.direction.field_72449_c);
    }

    public static final class Handler
    implements IMessageHandler<PacketSonicBoom, IMessage> {
        public IMessage onMessage(PacketSonicBoom message, MessageContext context) {
            if (message.direction.func_189985_c() <= 1024.0) {
                FarmerFutureDelight.proxy.handleSonicBoom(message.dimension, message.start, message.direction);
            }
            return null;
        }
    }
}

