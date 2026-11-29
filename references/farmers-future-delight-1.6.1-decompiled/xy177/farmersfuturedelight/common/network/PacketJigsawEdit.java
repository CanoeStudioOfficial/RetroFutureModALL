/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package xy177.farmersfuturedelight.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import xy177.farmersfuturedelight.common.tile.TileEntityJigsaw;
import xy177.farmersfuturedelight.common.worldgen.FFDJigsawPlacement;

public final class PacketJigsawEdit
implements IMessage {
    private BlockPos position;
    private NBTTagCompound definition;
    private boolean generate;
    private boolean keepJigsaws;
    private int levels;

    public PacketJigsawEdit() {
    }

    public PacketJigsawEdit(BlockPos position, NBTTagCompound definition, boolean generate, boolean keepJigsaws, int levels) {
        this.position = position;
        this.definition = definition.func_74737_b();
        this.generate = generate;
        this.keepJigsaws = keepJigsaws;
        this.levels = levels;
    }

    public void toBytes(ByteBuf buffer) {
        buffer.writeLong(this.position.func_177986_g());
        ByteBufUtils.writeTag((ByteBuf)buffer, (NBTTagCompound)this.definition);
        buffer.writeBoolean(this.generate);
        buffer.writeBoolean(this.keepJigsaws);
        buffer.writeInt(this.levels);
    }

    public void fromBytes(ByteBuf buffer) {
        this.position = BlockPos.func_177969_a((long)buffer.readLong());
        this.definition = ByteBufUtils.readTag((ByteBuf)buffer);
        this.generate = buffer.readBoolean();
        this.keepJigsaws = buffer.readBoolean();
        this.levels = buffer.readInt();
    }

    public static final class Handler
    implements IMessageHandler<PacketJigsawEdit, IMessage> {
        public IMessage onMessage(PacketJigsawEdit message, MessageContext context) {
            EntityPlayerMP player = context.getServerHandler().field_147369_b;
            player.func_71121_q().func_152344_a(() -> Handler.apply(player, message));
            return null;
        }

        private static void apply(EntityPlayerMP player, PacketJigsawEdit message) {
            if (!player.func_189808_dh() || message.definition == null || message.levels < 0 || message.levels > 20 || player.func_174831_c(message.position) > 64.0 || !player.field_70170_p.func_175667_e(message.position)) {
                return;
            }
            TileEntity tile = player.field_70170_p.func_175625_s(message.position);
            if (!(tile instanceof TileEntityJigsaw)) {
                return;
            }
            try {
                ((TileEntityJigsaw)tile).configure(message.definition);
                if (message.generate) {
                    int pieces = FFDJigsawPlacement.generate(player.func_71121_q(), (TileEntityJigsaw)tile, message.levels, message.keepJigsaws);
                    player.func_146105_b((ITextComponent)new TextComponentTranslation("gui.farmers_future_delight.jigsaw.generated", new Object[]{pieces}), false);
                }
            }
            catch (IllegalArgumentException exception) {
                player.func_146105_b((ITextComponent)new TextComponentTranslation("gui.farmers_future_delight.jigsaw.error", new Object[]{exception.getMessage()}), false);
            }
        }
    }
}

