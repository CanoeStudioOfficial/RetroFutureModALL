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
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeData;

public final class PacketVerticalBiomes
implements IMessage {
    private int dimension;
    private int chunkX;
    private int chunkZ;
    private FFDVerticalBiomeData biomes;

    public PacketVerticalBiomes() {
    }

    public PacketVerticalBiomes(int dimension, int chunkX, int chunkZ, FFDVerticalBiomeData data) {
        this.dimension = dimension;
        this.chunkX = chunkX;
        this.chunkZ = chunkZ;
        this.biomes = data;
    }

    public void fromBytes(ByteBuf buffer) {
        this.dimension = buffer.readInt();
        this.chunkX = buffer.readInt();
        this.chunkZ = buffer.readInt();
        this.biomes = FFDVerticalBiomeData.fromNBT(ByteBufUtils.readTag((ByteBuf)buffer));
    }

    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(this.dimension);
        buffer.writeInt(this.chunkX);
        buffer.writeInt(this.chunkZ);
        ByteBufUtils.writeTag((ByteBuf)buffer, (NBTTagCompound)this.biomes.toNBT());
    }

    public static final class Handler
    implements IMessageHandler<PacketVerticalBiomes, IMessage> {
        public IMessage onMessage(PacketVerticalBiomes message, MessageContext context) {
            FarmerFutureDelight.proxy.handleVerticalBiomes(message.dimension, message.chunkX, message.chunkZ, message.biomes);
            return null;
        }
    }
}

