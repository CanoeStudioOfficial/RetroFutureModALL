/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.monster.EntityZombieVillager
 *  net.minecraft.entity.passive.EntityMooshroom
 *  net.minecraft.entity.passive.EntityVillager
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.fml.common.network.NetworkRegistry
 *  net.minecraftforge.fml.common.network.NetworkRegistry$TargetPoint
 *  net.minecraftforge.fml.common.network.simpleimpl.IMessage
 *  net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper
 *  net.minecraftforge.fml.relauncher.Side
 */
package xy177.farmersfuturedelight.common.network;

import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityZombieVillager;
import net.minecraft.entity.passive.EntityMooshroom;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.network.PacketAgeLockState;
import xy177.farmersfuturedelight.common.network.PacketBundleScroll;
import xy177.farmersfuturedelight.common.network.PacketChestBoatInventory;
import xy177.farmersfuturedelight.common.network.PacketCookingBook;
import xy177.farmersfuturedelight.common.network.PacketDripstoneParticle;
import xy177.farmersfuturedelight.common.network.PacketDrownedConverting;
import xy177.farmersfuturedelight.common.network.PacketFluidMigration;
import xy177.farmersfuturedelight.common.network.PacketFluidloggedChunk;
import xy177.farmersfuturedelight.common.network.PacketFluidloggedUpdate;
import xy177.farmersfuturedelight.common.network.PacketImmediateRespawnRule;
import xy177.farmersfuturedelight.common.network.PacketJigsawEdit;
import xy177.farmersfuturedelight.common.network.PacketLastDeathLocation;
import xy177.farmersfuturedelight.common.network.PacketMapDecorations;
import xy177.farmersfuturedelight.common.network.PacketMerchantSelect;
import xy177.farmersfuturedelight.common.network.PacketMerchantState;
import xy177.farmersfuturedelight.common.network.PacketMooshroomState;
import xy177.farmersfuturedelight.common.network.PacketRedstoneDots;
import xy177.farmersfuturedelight.common.network.PacketRiptideState;
import xy177.farmersfuturedelight.common.network.PacketSculkParticles;
import xy177.farmersfuturedelight.common.network.PacketSignText;
import xy177.farmersfuturedelight.common.network.PacketSonicBoom;
import xy177.farmersfuturedelight.common.network.PacketStoredFluidChunk;
import xy177.farmersfuturedelight.common.network.PacketVerticalBiomes;
import xy177.farmersfuturedelight.common.network.PacketVibration;
import xy177.farmersfuturedelight.common.network.PacketVillagerState;
import xy177.farmersfuturedelight.common.world.biome.FFDVerticalBiomeData;

public final class FFDNetwork {
    private static final SimpleNetworkWrapper CHANNEL = NetworkRegistry.INSTANCE.newSimpleChannel("ffd_biomes");

    private FFDNetwork() {
    }

    public static void init() {
        CHANNEL.registerMessage(PacketVerticalBiomes.Handler.class, PacketVerticalBiomes.class, 0, Side.CLIENT);
        CHANNEL.registerMessage(PacketDripstoneParticle.Handler.class, PacketDripstoneParticle.class, 1, Side.CLIENT);
        CHANNEL.registerMessage(PacketRiptideState.Handler.class, PacketRiptideState.class, 2, Side.CLIENT);
        CHANNEL.registerMessage(PacketFluidloggedChunk.Handler.class, PacketFluidloggedChunk.class, 3, Side.CLIENT);
        CHANNEL.registerMessage(PacketFluidloggedUpdate.Handler.class, PacketFluidloggedUpdate.class, 4, Side.CLIENT);
        CHANNEL.registerMessage(PacketStoredFluidChunk.Handler.class, PacketStoredFluidChunk.class, 5, Side.CLIENT);
        CHANNEL.registerMessage(PacketFluidMigration.ClientHandler.class, PacketFluidMigration.class, 6, Side.CLIENT);
        CHANNEL.registerMessage(PacketFluidMigration.ServerHandler.class, PacketFluidMigration.class, 7, Side.SERVER);
        CHANNEL.registerMessage(PacketDrownedConverting.Handler.class, PacketDrownedConverting.class, 8, Side.CLIENT);
        CHANNEL.registerMessage(PacketMooshroomState.Handler.class, PacketMooshroomState.class, 9, Side.CLIENT);
        CHANNEL.registerMessage(PacketSignText.Handler.class, PacketSignText.class, 10, Side.SERVER);
        CHANNEL.registerMessage(PacketMerchantState.Handler.class, PacketMerchantState.class, 11, Side.CLIENT);
        CHANNEL.registerMessage(PacketMerchantSelect.Handler.class, PacketMerchantSelect.class, 12, Side.SERVER);
        CHANNEL.registerMessage(PacketVillagerState.Handler.class, PacketVillagerState.class, 13, Side.CLIENT);
        CHANNEL.registerMessage(PacketJigsawEdit.Handler.class, PacketJigsawEdit.class, 14, Side.SERVER);
        CHANNEL.registerMessage(PacketMapDecorations.Handler.class, PacketMapDecorations.class, 15, Side.CLIENT);
        CHANNEL.registerMessage(PacketImmediateRespawnRule.Handler.class, PacketImmediateRespawnRule.class, 16, Side.CLIENT);
        CHANNEL.registerMessage(PacketCookingBook.ClientHandler.class, PacketCookingBook.class, 17, Side.CLIENT);
        CHANNEL.registerMessage(PacketCookingBook.ServerHandler.class, PacketCookingBook.class, 18, Side.SERVER);
        CHANNEL.registerMessage(PacketRedstoneDots.Handler.class, PacketRedstoneDots.class, 20, Side.CLIENT);
        CHANNEL.registerMessage(PacketAgeLockState.Handler.class, PacketAgeLockState.class, 19, Side.CLIENT);
        CHANNEL.registerMessage(PacketChestBoatInventory.Handler.class, PacketChestBoatInventory.class, 21, Side.SERVER);
        CHANNEL.registerMessage(PacketVibration.Handler.class, PacketVibration.class, 22, Side.CLIENT);
        CHANNEL.registerMessage(PacketSculkParticles.Handler.class, PacketSculkParticles.class, 23, Side.CLIENT);
        CHANNEL.registerMessage(PacketLastDeathLocation.Handler.class, PacketLastDeathLocation.class, 24, Side.CLIENT);
        CHANNEL.registerMessage(PacketSonicBoom.Handler.class, PacketSonicBoom.class, 25, Side.CLIENT);
        CHANNEL.registerMessage(PacketBundleScroll.Handler.class, PacketBundleScroll.class, 26, Side.SERVER);
    }

    public static void sendBundleScroll(int window, int slot, int selection) {
        CHANNEL.sendToServer((IMessage)new PacketBundleScroll(window, slot, selection));
    }

    public static void sendLastDeathLocation(EntityPlayerMP player, int dimension, @Nullable BlockPos pos) {
        CHANNEL.sendTo((IMessage)new PacketLastDeathLocation(dimension, pos), player);
    }

    public static void openChestBoatInventory() {
        CHANNEL.sendToServer((IMessage)new PacketChestBoatInventory());
    }

    public static void sendRedstoneDots(EntityPlayerMP player, int chunkX, int chunkZ, long[] positions) {
        CHANNEL.sendTo((IMessage)new PacketRedstoneDots(player.field_71093_bK, chunkX, chunkZ, positions), player);
    }

    public static void sendAgeLockState(EntityLivingBase entity) {
        CHANNEL.sendToAllTracking((IMessage)new PacketAgeLockState(entity), (Entity)entity);
    }

    public static void sendAgeLockState(EntityPlayerMP player, EntityLivingBase entity) {
        CHANNEL.sendTo((IMessage)new PacketAgeLockState(entity), player);
    }

    public static void sendCookingBook(EntityPlayerMP player, NBTTagCompound data) {
        CHANNEL.sendTo((IMessage)new PacketCookingBook(data), player);
    }

    public static void updateCookingBook(NBTTagCompound data) {
        CHANNEL.sendToServer((IMessage)new PacketCookingBook(data));
    }

    public static void sendMapDecorations(EntityPlayerMP player, String mapName, NBTTagCompound decorations) {
        CHANNEL.sendTo((IMessage)new PacketMapDecorations(mapName, decorations), player);
    }

    public static void sendImmediateRespawnRule(EntityPlayerMP player, boolean enabled) {
        CHANNEL.sendTo((IMessage)new PacketImmediateRespawnRule(enabled), player);
    }

    public static void editJigsaw(PacketJigsawEdit packet) {
        CHANNEL.sendToServer((IMessage)packet);
    }

    public static void sendVillagerState(EntityVillager villager) {
        CHANNEL.sendToAllTracking((IMessage)new PacketVillagerState(villager), (Entity)villager);
    }

    public static void sendVillagerState(EntityPlayerMP player, EntityVillager villager) {
        CHANNEL.sendTo((IMessage)new PacketVillagerState(villager), player);
    }

    public static void sendMerchantState(EntityPlayerMP player, PacketMerchantState packet) {
        CHANNEL.sendTo((IMessage)packet, player);
    }

    public static void sendVillagerState(EntityZombieVillager zombie) {
        CHANNEL.sendToAllTracking((IMessage)new PacketVillagerState(zombie), (Entity)zombie);
    }

    public static void sendVillagerState(EntityPlayerMP player, EntityZombieVillager zombie) {
        CHANNEL.sendTo((IMessage)new PacketVillagerState(zombie), player);
    }

    public static void selectMerchantTrade(int windowId, int selection) {
        CHANNEL.sendToServer((IMessage)new PacketMerchantSelect(windowId, selection));
    }

    public static void sendSignText(PacketSignText packet) {
        CHANNEL.sendToServer((IMessage)packet);
    }

    public static void sendVerticalBiomes(EntityPlayerMP player, int dimension, int chunkX, int chunkZ, FFDVerticalBiomeData data) {
        CHANNEL.sendTo((IMessage)new PacketVerticalBiomes(dimension, chunkX, chunkZ, data), player);
    }

    public static void sendStoredFluidChunk(EntityPlayerMP player, int x, int z, NBTTagCompound data) {
        NBTTagList entries = data.func_150295_c("Entries", 10);
        for (int start = 0; start == 0 || start < entries.func_74745_c(); start += 128) {
            NBTTagCompound batch = new NBTTagCompound();
            NBTTagList part = new NBTTagList();
            for (int i = start; i < Math.min(start + 128, entries.func_74745_c()); ++i) {
                part.func_74742_a((NBTBase)entries.func_150305_b(i));
            }
            batch.func_74782_a("Entries", (NBTBase)part);
            if (start == 0) {
                batch.func_74782_a("Policy", (NBTBase)FFDConfig.fluidPolicy());
            }
            CHANNEL.sendTo((IMessage)new PacketStoredFluidChunk(player.field_71093_bK, x, z, batch, start == 0), player);
        }
    }

    public static void sendStoredFluidChunk(World world, int x, int z, NBTTagCompound data) {
        if (!(world instanceof WorldServer)) {
            return;
        }
        WorldServer server = (WorldServer)world;
        for (EntityPlayerMP player : server.func_73046_m().func_184103_al().func_181057_v()) {
            if (player.field_70170_p != world || !server.func_184164_w().func_72694_a(player, x, z)) continue;
            FFDNetwork.sendStoredFluidChunk(player, x, z, data);
        }
    }

    public static void syncFluidPolicy(MinecraftServer server) {
        for (EntityPlayerMP player : server.func_184103_al().func_181057_v()) {
            NBTTagCompound data = new NBTTagCompound();
            data.func_74782_a("Policy", (NBTBase)FFDConfig.fluidPolicy());
            CHANNEL.sendTo((IMessage)new PacketStoredFluidChunk(player.field_71093_bK, 0, 0, data, false), player);
        }
    }

    public static void sendMigrationPrompt(EntityPlayerMP player, String token, String host, String fluid, boolean convertible) {
        CHANNEL.sendTo((IMessage)new PacketFluidMigration(token, host, fluid, convertible), player);
    }

    public static void answerMigration(String token, boolean convert) {
        CHANNEL.sendToServer((IMessage)new PacketFluidMigration(token, "", "", convert));
    }

    public static void sendDripstoneParticle(WorldServer world, double x, double y, double z, boolean lava) {
        CHANNEL.sendToAllAround((IMessage)new PacketDripstoneParticle(x, y, z, lava), new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), x, y, z, 32.0));
    }

    public static void sendVibration(World world, Vec3d origin, BlockPos target, int ticks) {
        int dimension = world.field_73011_w.getDimension();
        CHANNEL.sendToAllAround((IMessage)new PacketVibration(dimension, origin, target, ticks), new NetworkRegistry.TargetPoint(dimension, origin.field_72450_a, origin.field_72448_b, origin.field_72449_c, 32.0));
    }

    public static void sendSculkParticles(World world, BlockPos pos, int effect) {
        int dimension = world.field_73011_w.getDimension();
        CHANNEL.sendToAllAround((IMessage)new PacketSculkParticles(dimension, pos, effect), new NetworkRegistry.TargetPoint(dimension, (double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.5, (double)pos.func_177952_p() + 0.5, 64.0));
    }

    public static void sendSonicBoom(World world, Vec3d start, Vec3d direction) {
        int dimension = world.field_73011_w.getDimension();
        CHANNEL.sendToAllAround((IMessage)new PacketSonicBoom(dimension, start, direction), new NetworkRegistry.TargetPoint(dimension, start.field_72450_a, start.field_72448_b, start.field_72449_c, 64.0));
    }

    public static void sendRiptideState(EntityPlayerMP player, int ticks) {
        PacketRiptideState packet = new PacketRiptideState(player.func_145782_y(), ticks);
        CHANNEL.sendToAllTracking((IMessage)packet, (Entity)player);
        CHANNEL.sendTo((IMessage)packet, player);
    }

    public static void sendDrownedConverting(EntityLivingBase entity, boolean converting) {
        PacketDrownedConverting packet = new PacketDrownedConverting(entity, converting);
        CHANNEL.sendToAllTracking((IMessage)packet, (Entity)entity);
        if (entity instanceof EntityPlayerMP) {
            CHANNEL.sendTo((IMessage)packet, (EntityPlayerMP)entity);
        }
    }

    public static void sendDrownedConverting(EntityPlayerMP player, EntityLivingBase entity, boolean converting) {
        if (converting) {
            CHANNEL.sendTo((IMessage)new PacketDrownedConverting(entity, true), player);
        }
    }

    public static void sendMooshroomState(EntityMooshroom entity, boolean brown) {
        CHANNEL.sendToAllTracking((IMessage)new PacketMooshroomState(entity, brown), (Entity)entity);
    }

    public static void sendMooshroomState(EntityPlayerMP player, EntityMooshroom entity, boolean brown) {
        CHANNEL.sendTo((IMessage)new PacketMooshroomState(entity, brown), player);
    }

    public static void sendFluidloggedChunk(EntityPlayerMP player, World world, int chunkX, int chunkZ, Map<Long, String> fluids) {
        CHANNEL.sendTo((IMessage)new PacketFluidloggedChunk(world.field_73011_w.getDimension(), chunkX, chunkZ, fluids), player);
    }

    public static void sendFluidloggedUpdate(World world, BlockPos pos, String fluidName) {
        CHANNEL.sendToAllAround((IMessage)new PacketFluidloggedUpdate(world.field_73011_w.getDimension(), pos, fluidName), new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), (double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.5, (double)pos.func_177952_p() + 0.5, 256.0));
    }
}

