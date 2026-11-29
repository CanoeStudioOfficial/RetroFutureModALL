/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package xy177.farmersfuturedelight.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import xy177.farmersfuturedelight.FarmerFutureDelight;

public final class PacketMapDecorations
implements IMessage {
    private String mapName;
    private NBTTagCompound decorations;

    public PacketMapDecorations() {
    }

    public PacketMapDecorations(String mapName, NBTTagCompound decorations) {
        this.mapName = mapName;
        this.decorations = decorations;
    }

    public void fromBytes(ByteBuf buffer) {
        this.mapName = ByteBufUtils.readUTF8String((ByteBuf)buffer);
        this.decorations = ByteBufUtils.readTag((ByteBuf)buffer);
    }

    public void toBytes(ByteBuf buffer) {
        ByteBufUtils.writeUTF8String((ByteBuf)buffer, (String)this.mapName);
        ByteBufUtils.writeTag((ByteBuf)buffer, (NBTTagCompound)this.decorations);
    }

    public static final class Handler
    implements IMessageHandler<PacketMapDecorations, IMessage> {
        public IMessage onMessage(PacketMapDecorations message, MessageContext context) {
            if (message.decorations != null) {
                FarmerFutureDelight.proxy.handleMapDecorations(message.mapName, message.decorations);
            }
            return null;
        }
    }
}

