/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.monster.EntityZombieVillager
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package xy177.farmersfuturedelight.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.monster.EntityZombieVillager;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.registry.FFDVillagerTypes;
import xy177.farmersfuturedelight.common.registry.FFDZombieVillagerState;

public final class PacketVillagerState
implements IMessage {
    private int dimension;
    private int entityId;
    private NBTTagCompound state;

    public PacketVillagerState() {
    }

    public PacketVillagerState(EntityVillager villager) {
        this.dimension = villager.field_71093_bK;
        this.entityId = villager.func_145782_y();
        this.state = FFDVillagerTypes.clientState(villager);
    }

    public PacketVillagerState(EntityZombieVillager zombie) {
        this.dimension = zombie.field_71093_bK;
        this.entityId = zombie.func_145782_y();
        this.state = FFDZombieVillagerState.clientState(zombie);
    }

    public void fromBytes(ByteBuf buffer) {
        this.dimension = buffer.readInt();
        this.entityId = buffer.readInt();
        this.state = ByteBufUtils.readTag((ByteBuf)buffer);
    }

    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(this.dimension);
        buffer.writeInt(this.entityId);
        ByteBufUtils.writeTag((ByteBuf)buffer, (NBTTagCompound)this.state);
    }

    public static final class Handler
    implements IMessageHandler<PacketVillagerState, IMessage> {
        public IMessage onMessage(PacketVillagerState message, MessageContext context) {
            if (message.state != null) {
                FarmerFutureDelight.proxy.handleVillagerState(message.dimension, message.entityId, message.state);
            }
            return null;
        }
    }
}

