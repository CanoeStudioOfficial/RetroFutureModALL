/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package xy177.farmersfuturedelight.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import xy177.farmersfuturedelight.common.registry.FFDMerchantMenus;

public final class PacketMerchantSelect
implements IMessage {
    private int windowId;
    private int selection;

    public PacketMerchantSelect() {
    }

    public PacketMerchantSelect(int windowId, int selection) {
        this.windowId = windowId;
        this.selection = selection;
    }

    public void fromBytes(ByteBuf buffer) {
        this.windowId = buffer.readInt();
        this.selection = buffer.readInt();
    }

    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(this.windowId);
        buffer.writeInt(this.selection);
    }

    public static final class Handler
    implements IMessageHandler<PacketMerchantSelect, IMessage> {
        public IMessage onMessage(PacketMerchantSelect message, MessageContext context) {
            EntityPlayerMP player = context.getServerHandler().field_147369_b;
            player.func_71121_q().func_152344_a(() -> FFDMerchantMenus.select(player, message.windowId, message.selection));
            return null;
        }
    }
}

