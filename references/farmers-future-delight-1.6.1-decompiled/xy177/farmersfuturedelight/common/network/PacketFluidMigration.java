/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package xy177.farmersfuturedelight.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.fluid.FFDFluidMigration;

public final class PacketFluidMigration
implements IMessage {
    private String token;
    private String host;
    private String fluid;
    private boolean convert;

    public PacketFluidMigration() {
    }

    public PacketFluidMigration(String token, String host, String fluid, boolean convert) {
        this.token = token;
        this.host = host;
        this.fluid = fluid;
        this.convert = convert;
    }

    public void fromBytes(ByteBuf buf) {
        this.token = ByteBufUtils.readUTF8String((ByteBuf)buf);
        this.host = ByteBufUtils.readUTF8String((ByteBuf)buf);
        this.fluid = ByteBufUtils.readUTF8String((ByteBuf)buf);
        this.convert = buf.readBoolean();
        if (this.token.length() > 36 || this.host.length() > 256 || this.fluid.length() > 256) {
            throw new IllegalArgumentException("Invalid migration response");
        }
    }

    public void toBytes(ByteBuf buf) {
        ByteBufUtils.writeUTF8String((ByteBuf)buf, (String)this.token);
        ByteBufUtils.writeUTF8String((ByteBuf)buf, (String)this.host);
        ByteBufUtils.writeUTF8String((ByteBuf)buf, (String)this.fluid);
        buf.writeBoolean(this.convert);
    }

    public static final class ServerHandler
    implements IMessageHandler<PacketFluidMigration, IMessage> {
        public IMessage onMessage(PacketFluidMigration msg, MessageContext ctx) {
            EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
            player.func_71121_q().func_152344_a(() -> player.func_145747_a((ITextComponent)new TextComponentTranslation(FFDFluidMigration.decide(player.func_184102_h(), (ICommandSender)player, msg.token, msg.convert), new Object[0])));
            return null;
        }
    }

    public static final class ClientHandler
    implements IMessageHandler<PacketFluidMigration, IMessage> {
        public IMessage onMessage(PacketFluidMigration msg, MessageContext ctx) {
            FarmerFutureDelight.proxy.handleMigrationPrompt(msg.token, msg.host, msg.fluid, msg.convert);
            return null;
        }
    }
}

