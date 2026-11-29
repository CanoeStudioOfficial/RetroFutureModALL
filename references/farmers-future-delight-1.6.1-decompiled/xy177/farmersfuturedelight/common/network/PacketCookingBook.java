/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package xy177.farmersfuturedelight.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.registry.FFDCookingRecipeBook;

public final class PacketCookingBook
implements IMessage {
    private NBTTagCompound data;

    public PacketCookingBook() {
    }

    public PacketCookingBook(NBTTagCompound data) {
        this.data = data.func_74737_b();
    }

    public void fromBytes(ByteBuf buffer) {
        this.data = ByteBufUtils.readTag((ByteBuf)buffer);
        if (this.data == null) {
            throw new IllegalArgumentException("Missing cooking book payload");
        }
    }

    public void toBytes(ByteBuf buffer) {
        ByteBufUtils.writeTag((ByteBuf)buffer, (NBTTagCompound)this.data);
    }

    public static final class ClientHandler
    implements IMessageHandler<PacketCookingBook, IMessage> {
        public IMessage onMessage(PacketCookingBook message, MessageContext context) {
            FarmerFutureDelight.proxy.handleCookingBook(message.data);
            return null;
        }
    }

    public static final class ServerHandler
    implements IMessageHandler<PacketCookingBook, IMessage> {
        public IMessage onMessage(PacketCookingBook message, MessageContext context) {
            EntityPlayerMP player = context.getServerHandler().field_147369_b;
            player.func_71121_q().func_152344_a(() -> FFDCookingRecipeBook.handle(player, message.data));
            return null;
        }
    }
}

