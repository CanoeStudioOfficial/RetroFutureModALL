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

public final class PacketImmediateRespawnRule
implements IMessage {
    private boolean enabled;

    public PacketImmediateRespawnRule() {
    }

    public PacketImmediateRespawnRule(boolean enabled) {
        this.enabled = enabled;
    }

    public void fromBytes(ByteBuf buffer) {
        this.enabled = buffer.readBoolean();
    }

    public void toBytes(ByteBuf buffer) {
        buffer.writeBoolean(this.enabled);
    }

    public static final class Handler
    implements IMessageHandler<PacketImmediateRespawnRule, IMessage> {
        public IMessage onMessage(PacketImmediateRespawnRule message, MessageContext context) {
            FarmerFutureDelight.proxy.handleImmediateRespawnRule(message.enabled);
            return null;
        }
    }
}

