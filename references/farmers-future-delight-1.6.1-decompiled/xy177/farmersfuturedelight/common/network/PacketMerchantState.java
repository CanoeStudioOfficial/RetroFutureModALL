/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  net.minecraft.entity.IMerchant
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.village.MerchantRecipe
 *  net.minecraft.village.MerchantRecipeList
 *  net.minecraftforge.fml.common.network.ByteBufUtils
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler
 *  net.minecraftforge.fml.common.network.simpleimpl.MessageContext
 */
package xy177.farmersfuturedelight.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.IMerchant;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.registry.FFDModernMerchantRecipe;
import xy177.farmersfuturedelight.common.registry.FFDModernVillagerTrades;
import xy177.farmersfuturedelight.common.registry.FFDVillagerRestocking;

public final class PacketMerchantState
implements IMessage {
    private int windowId;
    private int level;
    private int experience;
    private boolean progress;
    private NBTTagCompound offers;

    public PacketMerchantState() {
    }

    public PacketMerchantState(int windowId, IMerchant merchant, MerchantRecipeList recipes) {
        this.windowId = windowId;
        if (merchant instanceof EntityVillager && FFDVillagerRestocking.isManaged((EntityVillager)merchant) && FFDModernVillagerTrades.canManage((EntityVillager)merchant)) {
            this.progress = true;
            this.level = FFDVillagerRestocking.getLevel((EntityVillager)merchant);
            this.experience = FFDVillagerRestocking.getExperience((EntityVillager)merchant);
        }
        this.offers = new NBTTagCompound();
        NBTTagList list = new NBTTagList();
        for (MerchantRecipe recipe : recipes) {
            NBTTagCompound entry = recipe.func_77395_g();
            entry.func_74782_a("buy", (NBTBase)recipe.func_77394_a().func_77955_b(new NBTTagCompound()));
            entry.func_74768_a("ffdBaseCost", recipe instanceof FFDModernMerchantRecipe ? ((FFDModernMerchantRecipe)recipe).getBaseCost().func_190916_E() : recipe.func_77394_a().func_190916_E());
            entry.func_74768_a("ffdExperience", recipe instanceof FFDModernMerchantRecipe ? ((FFDModernMerchantRecipe)recipe).getVillagerExperience() : 0);
            list.func_74742_a((NBTBase)entry);
        }
        this.offers.func_74782_a("Recipes", (NBTBase)list);
    }

    public int getWindowId() {
        return this.windowId;
    }

    public int getLevel() {
        return this.level;
    }

    public int getExperience() {
        return this.experience;
    }

    public boolean showsProgress() {
        return this.progress;
    }

    public NBTTagCompound getOffers() {
        return this.offers;
    }

    public void fromBytes(ByteBuf buffer) {
        this.windowId = buffer.readInt();
        this.level = buffer.readUnsignedByte();
        this.experience = buffer.readInt();
        this.progress = buffer.readBoolean();
        this.offers = ByteBufUtils.readTag((ByteBuf)buffer);
        if (this.offers == null || this.offers.func_150295_c("Recipes", 10).func_74745_c() > 255) {
            throw new IllegalArgumentException("Invalid merchant offer payload");
        }
    }

    public void toBytes(ByteBuf buffer) {
        buffer.writeInt(this.windowId);
        buffer.writeByte(this.level);
        buffer.writeInt(this.experience);
        buffer.writeBoolean(this.progress);
        ByteBufUtils.writeTag((ByteBuf)buffer, (NBTTagCompound)this.offers);
    }

    public static final class Handler
    implements IMessageHandler<PacketMerchantState, IMessage> {
        public IMessage onMessage(PacketMerchantState message, MessageContext context) {
            FarmerFutureDelight.proxy.handleMerchantState(message);
            return null;
        }
    }
}

