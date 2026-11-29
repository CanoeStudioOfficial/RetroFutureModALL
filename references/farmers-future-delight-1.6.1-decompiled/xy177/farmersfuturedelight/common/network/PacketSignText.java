/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.tileentity.TileEntitySign
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package xy177.farmersfuturedelight.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import xy177.farmersfuturedelight.common.FFDSignText;

public final class PacketSignText
implements IMessage {
    private BlockPos position;
    private boolean back;
    private String[] lines;

    public PacketSignText() {
    }

    public PacketSignText(BlockPos position, boolean back, String[] lines) {
        this.position = position;
        this.back = back;
        this.lines = (String[])lines.clone();
    }

    public void fromBytes(ByteBuf buffer) {
        this.position = BlockPos.func_177969_a((long)buffer.readLong());
        this.back = buffer.readBoolean();
        this.lines = new String[4];
        for (int index = 0; index < this.lines.length; ++index) {
            this.lines[index] = ByteBufUtils.readUTF8String((ByteBuf)buffer);
        }
    }

    public void toBytes(ByteBuf buffer) {
        buffer.writeLong(this.position.func_177986_g());
        buffer.writeBoolean(this.back);
        for (int index = 0; index < 4; ++index) {
            ByteBufUtils.writeUTF8String((ByteBuf)buffer, (String)(index < this.lines.length ? this.lines[index] : ""));
        }
    }

    public static final class Handler
    implements IMessageHandler<PacketSignText, IMessage> {
        public IMessage onMessage(PacketSignText message, MessageContext context) {
            EntityPlayerMP player = context.getServerHandler().field_147369_b;
            player.func_71121_q().func_152344_a(() -> Handler.apply(message, player));
            return null;
        }

        private static void apply(PacketSignText message, EntityPlayerMP player) {
            TileEntity tile = player.field_70170_p.func_175625_s(message.position);
            if (!(tile instanceof TileEntitySign) || FFDSignText.isWaxed((TileEntitySign)tile)) {
                return;
            }
            TileEntitySign sign = (TileEntitySign)tile;
            if (sign.func_145911_b() != player || player.func_70092_e((double)message.position.func_177958_n() + 0.5, (double)message.position.func_177956_o() + 0.5, (double)message.position.func_177952_p() + 0.5) > 64.0) {
                return;
            }
            ITextComponent[] text = new ITextComponent[4];
            ITextComponent[] previous = message.back ? FFDSignText.getBackText(sign) : sign.field_145915_a;
            for (int index = 0; index < text.length; ++index) {
                String value = message.lines != null && index < message.lines.length ? message.lines[index] : "";
                text[index] = new TextComponentString(value.length() > 90 ? value.substring(0, 90) : value);
                if (previous[index] == null) continue;
                text[index].func_150255_a(previous[index].func_150256_b().func_150232_l());
            }
            if (message.back) {
                FFDSignText.setBackText(sign, text);
            } else {
                System.arraycopy(text, 0, sign.field_145915_a, 0, sign.field_145915_a.length);
                sign.func_70296_d();
            }
            sign.func_145912_a(null);
            player.field_70170_p.func_184138_a(message.position, player.field_70170_p.func_180495_p(message.position), player.field_70170_p.func_180495_p(message.position), 3);
        }
    }
}

