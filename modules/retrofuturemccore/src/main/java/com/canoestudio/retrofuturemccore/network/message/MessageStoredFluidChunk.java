package com.canoestudio.retrofuturemccore.network.message;

import io.netty.buffer.ByteBuf;

import com.canoestudio.retrofuturemccore.RetroFutureMCCore;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public final class MessageStoredFluidChunk implements IMessage {
    private int dimension;
    private int chunkX;
    private int chunkZ;
    private NBTTagCompound data;
    private boolean replace;

    public MessageStoredFluidChunk() {
    }

    public MessageStoredFluidChunk(int dimension, int chunkX, int chunkZ,
            NBTTagCompound data, boolean replace) {
        this.dimension = dimension;
        this.chunkX = chunkX;
        this.chunkZ = chunkZ;
        this.data = data;
        this.replace = replace;
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        dimension = buffer.readInt();
        chunkX = buffer.readInt();
        chunkZ = buffer.readInt();
        replace = buffer.readBoolean();
        data = ByteBufUtils.readTag(buffer);
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(dimension);
        buffer.writeInt(chunkX);
        buffer.writeInt(chunkZ);
        buffer.writeBoolean(replace);
        ByteBufUtils.writeTag(buffer, data);
    }

    public static final class Handler implements IMessageHandler<MessageStoredFluidChunk, IMessage> {
        @Override
        public IMessage onMessage(MessageStoredFluidChunk message, MessageContext context) {
            if (message.data != null) {
                RetroFutureMCCore.PROXY.handleStoredFluidChunk(
                        message.dimension, message.chunkX, message.chunkZ,
                        message.data, message.replace);
            }
            return null;
        }
    }
}
