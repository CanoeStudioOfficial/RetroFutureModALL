/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.inventory.Container
 *  net.minecraft.inventory.Slot
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package xy177.farmersfuturedelight.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import xy177.farmersfuturedelight.common.item.ItemBundle;

public final class PacketBundleScroll
implements IMessage {
    private int window;
    private int slot;
    private int selection;

    public PacketBundleScroll() {
    }

    public PacketBundleScroll(int window, int slot, int selection) {
        this.window = window;
        this.slot = slot;
        this.selection = selection;
    }

    public void fromBytes(ByteBuf buffer) {
        this.window = buffer.readUnsignedByte();
        this.slot = buffer.readShort();
        this.selection = buffer.readByte();
    }

    public void toBytes(ByteBuf buffer) {
        buffer.writeByte(this.window);
        buffer.writeShort(this.slot);
        buffer.writeByte(this.selection);
    }

    public static final class Handler
    implements IMessageHandler<PacketBundleScroll, IMessage> {
        public IMessage onMessage(PacketBundleScroll message, MessageContext context) {
            EntityPlayerMP player = context.getServerHandler().field_147369_b;
            player.func_71121_q().func_152344_a(() -> {
                Container container = player.field_71070_bA;
                if (player.func_175149_v() || container.field_75152_c != message.window || !container.func_75129_b((EntityPlayer)player) || !container.func_75145_c((EntityPlayer)player) || message.slot < 0 || message.slot >= container.field_75151_b.size()) {
                    return;
                }
                Slot slot = container.func_75139_a(message.slot);
                if (slot.func_82869_a((EntityPlayer)player) && slot.func_75214_a(slot.func_75211_c()) && ItemBundle.select(slot.func_75211_c(), message.selection)) {
                    slot.func_75218_e();
                    container.func_75142_b();
                }
            });
            return null;
        }
    }
}

