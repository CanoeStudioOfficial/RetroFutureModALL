/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.util.math.BlockPos
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package xy177.farmersfuturedelight.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import xy177.farmersfuturedelight.FarmerFutureDelight;

public final class PacketSculkParticles
implements IMessage {
    public static final int SHRIEK = -2;
    private int dimension;
    private BlockPos pos;
    private int effect;

    public PacketSculkParticles() {
    }

    public PacketSculkParticles(int dimension, BlockPos pos, int effect) {
        this.dimension = dimension;
        this.pos = pos.func_185334_h();
        this.effect = effect;
    }

    public void fromBytes(ByteBuf buffer) {
        this.dimension = buffer.readInt();
        this.pos = BlockPos.func_177969_a((long)buffer.readLong());
        this.effect = buffer.readShort();
    }

    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(this.dimension);
        buffer.writeLong(this.pos.func_177986_g());
        buffer.writeShort(this.effect);
    }

    public static final class Handler
    implements IMessageHandler<PacketSculkParticles, IMessage> {
        public IMessage onMessage(PacketSculkParticles message, MessageContext context) {
            if (message.effect >= -2 && message.effect < 384) {
                FarmerFutureDelight.proxy.handleSculkParticles(message.dimension, message.pos, message.effect);
            }
            return null;
        }
    }
}

