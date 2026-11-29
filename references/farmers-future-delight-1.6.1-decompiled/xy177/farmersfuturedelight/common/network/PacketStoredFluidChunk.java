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

public final class PacketStoredFluidChunk
implements IMessage {
    private int dimension;
    private int x;
    private int z;
    private NBTTagCompound data;
    private boolean replace;

    public PacketStoredFluidChunk() {
    }

    public PacketStoredFluidChunk(int dimension, int x, int z, NBTTagCompound data, boolean replace) {
        this.dimension = dimension;
        this.x = x;
        this.z = z;
        this.data = data;
        this.replace = replace;
    }

    public void fromBytes(ByteBuf buf) {
        this.dimension = buf.readInt();
        this.x = buf.readInt();
        this.z = buf.readInt();
        this.replace = buf.readBoolean();
        this.data = ByteBufUtils.readTag((ByteBuf)buf);
    }

    public void toBytes(ByteBuf buf) {
        buf.writeInt(this.dimension);
        buf.writeInt(this.x);
        buf.writeInt(this.z);
        buf.writeBoolean(this.replace);
        ByteBufUtils.writeTag((ByteBuf)buf, (NBTTagCompound)this.data);
    }

    public static final class Handler
    implements IMessageHandler<PacketStoredFluidChunk, IMessage> {
        public IMessage onMessage(PacketStoredFluidChunk msg, MessageContext ctx) {
            if (msg.data != null) {
                FarmerFutureDelight.proxy.handleStoredFluidChunk(msg.dimension, msg.x, msg.z, msg.data, msg.replace);
            }
            return null;
        }
    }
}

