package com.canoestudio.retrofuturemccore.network.message;

import io.netty.buffer.ByteBuf;

import com.canoestudio.retrofuturemccore.RetroFutureMCCore;
import com.canoestudio.retrofuturemccore.internal.fluid.RetroFluidMigration;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public final class MessageFluidMigration implements IMessage {
    private String token;
    private String host;
    private String fluid;
    private boolean convert;

    public MessageFluidMigration() {
    }

    public MessageFluidMigration(String token, String host, String fluid, boolean convert) {
        this.token = token;
        this.host = host;
        this.fluid = fluid;
        this.convert = convert;
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        token = ByteBufUtils.readUTF8String(buffer);
        host = ByteBufUtils.readUTF8String(buffer);
        fluid = ByteBufUtils.readUTF8String(buffer);
        convert = buffer.readBoolean();
        if (token.length() > 36 || host.length() > 256 || fluid.length() > 256) {
            throw new IllegalArgumentException("Invalid migration response");
        }
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        ByteBufUtils.writeUTF8String(buffer, token);
        ByteBufUtils.writeUTF8String(buffer, host);
        ByteBufUtils.writeUTF8String(buffer, fluid);
        buffer.writeBoolean(convert);
    }

    public static final class ClientHandler implements IMessageHandler<MessageFluidMigration, IMessage> {
        @Override
        public IMessage onMessage(MessageFluidMigration message, MessageContext context) {
            RetroFutureMCCore.PROXY.handleMigrationPrompt(
                    message.token, message.host, message.fluid, message.convert);
            return null;
        }
    }

    public static final class ServerHandler implements IMessageHandler<MessageFluidMigration, IMessage> {
        @Override
        public IMessage onMessage(final MessageFluidMigration message, MessageContext context) {
            final EntityPlayerMP player = context.getServerHandler().player;
            player.getServerWorld().addScheduledTask(new Runnable() {
                @Override
                public void run() {
                    player.sendMessage(new TextComponentTranslation(RetroFluidMigration.decide(
                            player.getServer(), player, message.token, message.convert)));
                }
            });
            return null;
        }
    }
}
