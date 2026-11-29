/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package xy177.farmersfuturedelight.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.entity.FFDAgeLock;

public final class PacketAgeLockState
implements IMessage {
    private int dimension;
    private int entityId;
    private boolean locked;
    private int timer;

    public PacketAgeLockState() {
    }

    public PacketAgeLockState(EntityLivingBase entity) {
        this.dimension = entity.field_71093_bK;
        this.entityId = entity.func_145782_y();
        this.locked = FFDAgeLock.isLocked(entity);
        this.timer = FFDAgeLock.feedbackTicks(entity);
    }

    public void fromBytes(ByteBuf buffer) {
        this.dimension = buffer.readInt();
        this.entityId = buffer.readInt();
        this.locked = buffer.readBoolean();
        this.timer = buffer.readUnsignedByte();
    }

    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(this.dimension);
        buffer.writeInt(this.entityId);
        buffer.writeBoolean(this.locked);
        buffer.writeByte(this.timer);
    }

    public static final class Handler
    implements IMessageHandler<PacketAgeLockState, IMessage> {
        public IMessage onMessage(PacketAgeLockState message, MessageContext context) {
            FarmerFutureDelight.proxy.handleAgeLockState(message.dimension, message.entityId, message.locked, message.timer);
            return null;
        }
    }
}

