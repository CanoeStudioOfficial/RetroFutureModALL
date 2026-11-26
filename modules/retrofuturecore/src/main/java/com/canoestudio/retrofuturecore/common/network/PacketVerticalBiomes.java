package com.canoestudio.retrofuturecore.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.world.biome.RFCVerticalBiomeData;

public final class PacketVerticalBiomes implements IMessage {
    private int dimension;
    private int chunkX;
    private int chunkZ;
    private RFCVerticalBiomeData biomes;

    public PacketVerticalBiomes() {
    }

    public PacketVerticalBiomes(int dimension, int chunkX, int chunkZ,
                                RFCVerticalBiomeData data) {
        this.dimension = dimension;
        this.chunkX = chunkX;
        this.chunkZ = chunkZ;
        biomes = data;
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        dimension = buffer.readInt();
        chunkX = buffer.readInt();
        chunkZ = buffer.readInt();
        biomes = RFCVerticalBiomeData.fromNBT(ByteBufUtils.readTag(buffer));
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(dimension);
        buffer.writeInt(chunkX);
        buffer.writeInt(chunkZ);
        ByteBufUtils.writeTag(buffer, biomes.toNBT());
    }

    public static final class Handler implements IMessageHandler<PacketVerticalBiomes, IMessage> {
        @Override
        public IMessage onMessage(PacketVerticalBiomes message, MessageContext context) {
            RetrofutureCore.proxy.handleVerticalBiomes(message.dimension, message.chunkX,
                    message.chunkZ, message.biomes);
            return null;
        }
    }
}
