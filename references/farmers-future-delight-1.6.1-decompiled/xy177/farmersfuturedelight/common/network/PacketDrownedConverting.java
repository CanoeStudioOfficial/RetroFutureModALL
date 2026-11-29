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

public final class PacketDrownedConverting
implements IMessage {
    private int dimension;
    private int entityId;
    private boolean converting;

    public PacketDrownedConverting() {
    }

    public PacketDrownedConverting(EntityLivingBase entity, boolean converting) {
        this.dimension = entity.field_71093_bK;
        this.entityId = entity.func_145782_y();
        this.converting = converting;
    }

    public void fromBytes(ByteBuf buffer) {
        this.dimension = buffer.readInt();
        this.entityId = buffer.readInt();
        this.converting = buffer.readBoolean();
    }

    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(this.dimension);
        buffer.writeInt(this.entityId);
        buffer.writeBoolean(this.converting);
    }

    public static final class Handler
    implements IMessageHandler<PacketDrownedConverting, IMessage> {
        public IMessage onMessage(PacketDrownedConverting message, MessageContext context) {
            FarmerFutureDelight.proxy.handleDrownedConverting(message.dimension, message.entityId, message.converting);
            return null;
        }
    }
}

