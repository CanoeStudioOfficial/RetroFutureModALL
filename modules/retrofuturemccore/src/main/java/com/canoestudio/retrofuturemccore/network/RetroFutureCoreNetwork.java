package com.canoestudio.retrofuturemccore.network;

import com.canoestudio.retrofuturemccore.Tags;
import com.canoestudio.retrofuturemccore.internal.config.RetroWaterloggingConfig;
import com.canoestudio.retrofuturemccore.network.message.MessageFluidMigration;
import com.canoestudio.retrofuturemccore.network.message.MessageStoredFluidChunk;
import com.canoestudio.retrofuturemccore.network.message.MessageSyncEntityComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;

public final class RetroFutureCoreNetwork {

    public static final SimpleNetworkWrapper CHANNEL = NetworkRegistry.INSTANCE.newSimpleChannel(Tags.MOD_ID);

    private static int discriminator;

    private RetroFutureCoreNetwork() {
    }

    public static void registerMessages() {
        CHANNEL.registerMessage(MessageSyncEntityComponent.Handler.class, MessageSyncEntityComponent.class,
                discriminator++, Side.CLIENT);
        CHANNEL.registerMessage(MessageStoredFluidChunk.Handler.class, MessageStoredFluidChunk.class,
                discriminator++, Side.CLIENT);
        CHANNEL.registerMessage(MessageFluidMigration.ClientHandler.class, MessageFluidMigration.class,
                discriminator++, Side.CLIENT);
        CHANNEL.registerMessage(MessageFluidMigration.ServerHandler.class, MessageFluidMigration.class,
                discriminator++, Side.SERVER);
    }

    public static void sendTo(IMessage message, EntityPlayerMP player) {
        CHANNEL.sendTo(message, player);
    }

    public static void sendToTrackingAndSelf(IMessage message, Entity entity) {
        CHANNEL.sendToAllTracking(message, entity);
        if (entity instanceof EntityPlayerMP) {
            CHANNEL.sendTo(message, (EntityPlayerMP) entity);
        }
    }

    public static void sendStoredFluidChunk(EntityPlayerMP player, int chunkX, int chunkZ,
            NBTTagCompound data) {
        NBTTagList entries = data.getTagList("Entries", 10);
        for (int start = 0; start == 0 || start < entries.tagCount(); start += 128) {
            NBTTagCompound batch = new NBTTagCompound();
            NBTTagList part = new NBTTagList();
            for (int index = start; index < Math.min(start + 128, entries.tagCount()); index++) {
                part.appendTag(entries.getCompoundTagAt(index));
            }
            batch.setTag("Entries", part);
            if (start == 0) {
                batch.setTag("Policy", RetroWaterloggingConfig.fluidPolicy());
            }
            CHANNEL.sendTo(new MessageStoredFluidChunk(player.dimension, chunkX, chunkZ,
                    batch, start == 0), player);
        }
    }

    public static void sendStoredFluidChunk(World world, int chunkX, int chunkZ,
            NBTTagCompound data) {
        if (!(world instanceof WorldServer)) {
            return;
        }
        WorldServer server = (WorldServer) world;
        for (EntityPlayerMP player : server.getMinecraftServer().getPlayerList().getPlayers()) {
            if (player.world == world && server.getPlayerChunkMap().isPlayerWatchingChunk(player, chunkX, chunkZ)) {
                sendStoredFluidChunk(player, chunkX, chunkZ, data);
            }
        }
    }

    public static void syncFluidPolicy(MinecraftServer server) {
        for (EntityPlayerMP player : server.getPlayerList().getPlayers()) {
            NBTTagCompound data = new NBTTagCompound();
            data.setTag("Policy", RetroWaterloggingConfig.fluidPolicy());
            sendStoredFluidChunk(player, 0, 0, data);
        }
    }

    public static void sendMigrationPrompt(EntityPlayerMP player, String token,
            String host, String fluid, boolean convertible) {
        CHANNEL.sendTo(new MessageFluidMigration(token, host, fluid, convertible), player);
    }

    public static void answerMigration(String token, boolean convert) {
        CHANNEL.sendToServer(new MessageFluidMigration(token, "", "", convert));
    }
}
