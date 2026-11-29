/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.passive.EntityMooshroom
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package xy177.farmersfuturedelight.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.passive.EntityMooshroom;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import xy177.farmersfuturedelight.FarmerFutureDelight;

public final class PacketMooshroomState
implements IMessage {
    private int dimension;
    private int entityId;
    private boolean brown;

    public PacketMooshroomState() {
    }

    public PacketMooshroomState(EntityMooshroom entity, boolean brown) {
        this.dimension = entity.field_71093_bK;
        this.entityId = entity.func_145782_y();
        this.brown = brown;
    }

    public void fromBytes(ByteBuf buffer) {
        this.dimension = buffer.readInt();
        this.entityId = buffer.readInt();
        this.brown = buffer.readBoolean();
    }

    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(this.dimension);
        buffer.writeInt(this.entityId);
        buffer.writeBoolean(this.brown);
    }

    public static final class Handler
    implements IMessageHandler<PacketMooshroomState, IMessage> {
        public IMessage onMessage(PacketMooshroomState message, MessageContext context) {
            FarmerFutureDelight.proxy.handleMooshroomState(message.dimension, message.entityId, message.brown);
            return null;
        }
    }
}

