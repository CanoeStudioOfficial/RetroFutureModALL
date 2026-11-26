package com.canoestudio.retrofuturecore.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.IMerchant;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.registry.RFCModernMerchantRecipe;
import com.canoestudio.retrofuturecore.common.registry.RFCModernVillagerTrades;
import com.canoestudio.retrofuturecore.common.registry.RFCVillagerRestocking;

public final class PacketMerchantState implements IMessage {
    private int windowId;
    private int level;
    private int experience;
    private boolean progress;
    private NBTTagCompound offers;

    public PacketMerchantState() {
    }

    public PacketMerchantState(int windowId, IMerchant merchant, MerchantRecipeList recipes) {
        this.windowId = windowId;
        if (merchant instanceof EntityVillager && RFCVillagerRestocking.isManaged((EntityVillager) merchant)
                && RFCModernVillagerTrades.canManage((EntityVillager) merchant)) {
            progress = true;
            level = RFCVillagerRestocking.getLevel((EntityVillager) merchant);
            experience = RFCVillagerRestocking.getExperience((EntityVillager) merchant);
        }
        offers = new NBTTagCompound();
        NBTTagList list = new NBTTagList();
        for (MerchantRecipe recipe : recipes) {
            NBTTagCompound entry = recipe.writeToTags();
            entry.setTag("buy", recipe.getItemToBuy().writeToNBT(new NBTTagCompound()));
            entry.setInteger("rfcBaseCost", recipe instanceof RFCModernMerchantRecipe
                    ? ((RFCModernMerchantRecipe) recipe).getBaseCost().getCount() : recipe.getItemToBuy().getCount());
            entry.setInteger("rfcExperience", recipe instanceof RFCModernMerchantRecipe
                    ? ((RFCModernMerchantRecipe) recipe).getVillagerExperience() : 0);
            list.appendTag(entry);
        }
        offers.setTag("Recipes", list);
    }

    public int getWindowId() {
        return windowId;
    }

    public int getLevel() {
        return level;
    }

    public int getExperience() {
        return experience;
    }

    public boolean showsProgress() {
        return progress;
    }

    public NBTTagCompound getOffers() {
        return offers;
    }

    @Override
    public void fromBytes(ByteBuf buffer) {
        windowId = buffer.readInt();
        level = buffer.readUnsignedByte();
        experience = buffer.readInt();
        progress = buffer.readBoolean();
        offers = ByteBufUtils.readTag(buffer);
        if (offers == null || offers.getTagList("Recipes", 10).tagCount() > 255) {
            throw new IllegalArgumentException("Invalid merchant offer payload");
        }
    }

    @Override
    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(windowId);
        buffer.writeByte(level);
        buffer.writeInt(experience);
        buffer.writeBoolean(progress);
        ByteBufUtils.writeTag(buffer, offers);
    }

    public static final class Handler implements IMessageHandler<PacketMerchantState, IMessage> {
        @Override
        public IMessage onMessage(PacketMerchantState message, MessageContext context) {
            RetrofutureCore.proxy.handleMerchantState(message);
            return null;
        }
    }
}
