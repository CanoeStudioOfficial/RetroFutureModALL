/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.common.ForgeChunkManager
 *  net.minecraftforge.common.ForgeChunkManager$LoadingCallback
 *  net.minecraftforge.common.ForgeChunkManager$Ticket
 *  net.minecraftforge.common.ForgeChunkManager$Type
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common.command;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.ForgeChunkManager;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.FarmerFutureDelight;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDForcedChunks
implements ForgeChunkManager.LoadingCallback {
    private static final String CHUNKS_KEY = "ForcedChunks";
    private static final int MAX_CHUNKS = 256;
    private static final Map<World, List<ForgeChunkManager.Ticket>> TICKETS = new WeakHashMap<World, List<ForgeChunkManager.Ticket>>();

    private FFDForcedChunks() {
    }

    public static void register() {
        ForgeChunkManager.setForcedChunkLoadingCallback((Object)FarmerFutureDelight.instance, (ForgeChunkManager.LoadingCallback)new FFDForcedChunks());
    }

    public static int add(WorldServer world, Set<Long> requested) throws CapacityException {
        ForgeChunkManager.Ticket ticket2;
        List<ForgeChunkManager.Ticket> tickets = FFDForcedChunks.tickets((World)world);
        Set<Long> existing = FFDForcedChunks.getChunks(tickets);
        ArrayList<Long> additions = new ArrayList<Long>();
        for (Long chunk : requested) {
            if (existing.contains(chunk)) continue;
            additions.add(chunk);
        }
        if (additions.isEmpty()) {
            return 0;
        }
        if (existing.size() + additions.size() > 256) {
            throw new CapacityException("max_chunks");
        }
        ArrayList<ForgeChunkManager.Ticket> created = new ArrayList<ForgeChunkManager.Ticket>();
        int available = 0;
        for (ForgeChunkManager.Ticket ticket2 : tickets) {
            available += Math.max(0, ticket2.getChunkListDepth() - ticket2.getModData().func_150295_c(CHUNKS_KEY, 10).func_74745_c());
        }
        for (int remaining = Math.max(0, additions.size() - available); remaining > 0; remaining -= ticket2.getChunkListDepth()) {
            ticket2 = ForgeChunkManager.requestTicket((Object)FarmerFutureDelight.instance, (World)world, (ForgeChunkManager.Type)ForgeChunkManager.Type.NORMAL);
            if (ticket2 == null) {
                for (ForgeChunkManager.Ticket allocated : created) {
                    ForgeChunkManager.releaseTicket((ForgeChunkManager.Ticket)allocated);
                    tickets.remove(allocated);
                }
                throw new CapacityException("tickets");
            }
            if (ticket2.getChunkListDepth() <= 0) {
                ForgeChunkManager.releaseTicket((ForgeChunkManager.Ticket)ticket2);
                for (ForgeChunkManager.Ticket allocated : created) {
                    ForgeChunkManager.releaseTicket((ForgeChunkManager.Ticket)allocated);
                    tickets.remove(allocated);
                }
                throw new CapacityException("tickets");
            }
            created.add(ticket2);
            tickets.add(ticket2);
        }
        int ticketIndex = 0;
        for (Long packedChunk : additions) {
            while (ticketIndex < tickets.size() && tickets.get(ticketIndex).getModData().func_150295_c(CHUNKS_KEY, 10).func_74745_c() >= tickets.get(ticketIndex).getChunkListDepth()) {
                ++ticketIndex;
            }
            if (ticketIndex >= tickets.size()) break;
            ForgeChunkManager.Ticket ticket3 = tickets.get(ticketIndex);
            ChunkPos chunk = FFDForcedChunks.unpack(packedChunk);
            ForgeChunkManager.forceChunk((ForgeChunkManager.Ticket)ticket3, (ChunkPos)chunk);
            NBTTagCompound entry = new NBTTagCompound();
            entry.func_74768_a("X", chunk.field_77276_a);
            entry.func_74768_a("Z", chunk.field_77275_b);
            NBTTagList chunks = ticket3.getModData().func_150295_c(CHUNKS_KEY, 10);
            chunks.func_74742_a((NBTBase)entry);
            ticket3.getModData().func_74782_a(CHUNKS_KEY, (NBTBase)chunks);
        }
        return additions.size();
    }

    public static int remove(WorldServer world, Set<Long> requested) {
        List<ForgeChunkManager.Ticket> tickets = FFDForcedChunks.tickets((World)world);
        int removed = 0;
        for (ForgeChunkManager.Ticket ticket : new ArrayList<ForgeChunkManager.Ticket>(tickets)) {
            NBTTagList oldChunks = ticket.getModData().func_150295_c(CHUNKS_KEY, 10);
            NBTTagList retained = new NBTTagList();
            for (int index = 0; index < oldChunks.func_74745_c(); ++index) {
                NBTTagCompound entry = oldChunks.func_150305_b(index);
                long packed = FFDForcedChunks.pack(entry.func_74762_e("X"), entry.func_74762_e("Z"));
                if (requested.contains(packed)) {
                    ForgeChunkManager.unforceChunk((ForgeChunkManager.Ticket)ticket, (ChunkPos)new ChunkPos(entry.func_74762_e("X"), entry.func_74762_e("Z")));
                    ++removed;
                    continue;
                }
                retained.func_74742_a((NBTBase)entry.func_74737_b());
            }
            if (retained.func_74745_c() == 0) {
                ForgeChunkManager.releaseTicket((ForgeChunkManager.Ticket)ticket);
                tickets.remove(ticket);
                continue;
            }
            ticket.getModData().func_74782_a(CHUNKS_KEY, (NBTBase)retained);
        }
        return removed;
    }

    public static Set<Long> getChunks(WorldServer world) {
        return FFDForcedChunks.getChunks(FFDForcedChunks.tickets((World)world));
    }

    public static boolean isForced(WorldServer world, BlockPos pos) {
        long chunk = FFDForcedChunks.pack(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4);
        return FFDForcedChunks.getChunks(world).contains(chunk);
    }

    public void ticketsLoaded(List<ForgeChunkManager.Ticket> loaded, World world) {
        ArrayList<ForgeChunkManager.Ticket> accepted = new ArrayList<ForgeChunkManager.Ticket>();
        int remaining = 256;
        for (ForgeChunkManager.Ticket ticket : loaded) {
            NBTTagList chunks = ticket.getModData().func_150295_c(CHUNKS_KEY, 10);
            if (chunks.func_74745_c() == 0 || chunks.func_74745_c() > remaining) {
                ForgeChunkManager.releaseTicket((ForgeChunkManager.Ticket)ticket);
                continue;
            }
            for (int index = 0; index < chunks.func_74745_c(); ++index) {
                NBTTagCompound entry = chunks.func_150305_b(index);
                ForgeChunkManager.forceChunk((ForgeChunkManager.Ticket)ticket, (ChunkPos)new ChunkPos(entry.func_74762_e("X"), entry.func_74762_e("Z")));
            }
            remaining -= chunks.func_74745_c();
            accepted.add(ticket);
        }
        TICKETS.put(world, accepted);
    }

    @SubscribeEvent
    public static void onWorldUnload(WorldEvent.Unload event) {
        TICKETS.remove(event.getWorld());
    }

    private static List<ForgeChunkManager.Ticket> tickets(World world) {
        List<ForgeChunkManager.Ticket> tickets = TICKETS.get(world);
        if (tickets == null) {
            tickets = new ArrayList<ForgeChunkManager.Ticket>();
            TICKETS.put(world, tickets);
        }
        return tickets;
    }

    private static Set<Long> getChunks(List<ForgeChunkManager.Ticket> tickets) {
        LinkedHashSet<Long> chunks = new LinkedHashSet<Long>();
        for (ForgeChunkManager.Ticket ticket : tickets) {
            NBTTagList entries = ticket.getModData().func_150295_c(CHUNKS_KEY, 10);
            for (int index = 0; index < entries.func_74745_c(); ++index) {
                NBTTagCompound entry = entries.func_150305_b(index);
                chunks.add(FFDForcedChunks.pack(entry.func_74762_e("X"), entry.func_74762_e("Z")));
            }
        }
        return chunks;
    }

    private static long pack(int x, int z) {
        return (long)x << 32 | (long)z & 0xFFFFFFFFL;
    }

    private static ChunkPos unpack(long packed) {
        return new ChunkPos((int)(packed >> 32), (int)packed);
    }

    public static final class CapacityException
    extends Exception {
        private final String reason;

        private CapacityException(String reason) {
            this.reason = reason;
        }

        public String getReason() {
            return this.reason;
        }
    }
}

