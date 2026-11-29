/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTPrimitive
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.nbt.NBTTagLong
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.text.ITextComponent
 *  net.minecraft.util.text.TextComponentString
 *  net.minecraft.util.text.TextComponentTranslation
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.chunk.storage.ExtendedBlockStorage
 *  net.minecraft.world.storage.WorldSavedData
 *  net.minecraftforge.event.world.ChunkDataEvent$Load
 *  net.minecraftforge.event.world.ChunkDataEvent$Save
 *  net.minecraftforge.fluids.Fluid
 *  net.minecraftforge.fml.common.Loader
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.PlayerEvent$PlayerLoggedOutEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$WorldTickEvent
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.fluid;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTPrimitive;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraftforge.event.world.ChunkDataEvent;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.fluid.FFDFluidloggedData;
import xy177.farmersfuturedelight.common.fluid.FFDStoredFluidStates;
import xy177.farmersfuturedelight.common.network.FFDNetwork;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class FFDFluidMigration {
    public static final String CAPABILITY = "fluidlogged_api:fluid_states";
    public static final String PENDING_TAG = "FFDFluidMigrationPending";
    private static final Logger LOG = LogManager.getLogger((String)"FFD Fluid Migration");
    private static final Map<Chunk, NBTTagCompound> PENDING = new WeakHashMap<Chunk, NBTTagCompound>();
    private static final Map<World, Map<Long, Chunk>> QUEUED = new WeakHashMap<World, Map<Long, Chunk>>();
    private static final Map<String, Offer> OFFERS = new LinkedHashMap<String, Offer>();
    private static final Map<UUID, String> NOTIFIED = new HashMap<UUID, String>();
    private static final int MAX_PER_TICK = 16;

    private FFDFluidMigration() {
    }

    public static synchronized void load(ChunkDataEvent.Load event) {
        NBTTagCompound pending;
        if (event.getWorld().field_72995_K || Loader.isModLoaded((String)"fluidlogged_api")) {
            return;
        }
        NBTTagCompound root = event.getData();
        NBTTagCompound nBTTagCompound = pending = root.func_150297_b(PENDING_TAG, 10) ? root.func_74775_l(PENDING_TAG).func_74737_b() : null;
        if (pending == null) {
            NBTTagCompound level = root.func_150297_b("Level", 10) ? root.func_74775_l("Level") : root;
            NBTBase old = level.func_74775_l("ForgeCaps").func_74781_a(CAPABILITY);
            if (old == null) {
                return;
            }
            pending = FFDFluidMigration.decode(event.getChunk(), old);
        }
        if (!pending.func_82582_d()) {
            PENDING.put(event.getChunk(), pending);
        }
    }

    public static NBTTagCompound decode(Chunk chunk, NBTBase old) {
        NBTTagCompound compound;
        NBTTagCompound pending = new NBTTagCompound();
        NBTTagList entries = new NBTTagList();
        NBTTagList list = null;
        if (old instanceof NBTTagList) {
            list = (NBTTagList)old;
        } else if (old instanceof NBTTagCompound && ((compound = (NBTTagCompound)old).func_74762_e("version") == 1 || compound.func_74762_e("version") == 2) && compound.func_150297_b("data", 9)) {
            list = (NBTTagList)compound.func_74781_a("data");
        }
        if (list == null || list.func_74745_c() > 0 && list.func_150303_d() != 10) {
            pending.func_74782_a("Unparsed", old.func_74737_b());
            return pending;
        }
        NBTTagList malformed = new NBTTagList();
        for (NBTBase raw : list) {
            BlockPos pos;
            if (!(raw instanceof NBTTagCompound)) {
                malformed.func_74742_a(raw.func_74737_b());
                continue;
            }
            NBTTagCompound tag = (NBTTagCompound)raw;
            if (!tag.func_150297_b("id", 8) || !tag.func_150297_b("pos", 3) && !tag.func_150297_b("pos", 4) || tag.func_74764_b("meta") && !tag.func_150297_b("meta", 99)) {
                malformed.func_74742_a((NBTBase)tag.func_74737_b());
                continue;
            }
            NBTPrimitive number = (NBTPrimitive)tag.func_74781_a("pos");
            int packed = number.func_150287_d();
            BlockPos blockPos = pos = number instanceof NBTTagLong ? BlockPos.func_177969_a((long)number.func_150291_c()) : new BlockPos(chunk.field_76635_g << 4 | packed & 0xF, (packed & 0xFFFF) >>> 8, chunk.field_76647_h << 4 | packed >> 4 & 0xF);
            if (pos.func_177958_n() >> 4 != chunk.field_76635_g || pos.func_177952_p() >> 4 != chunk.field_76647_h || FFDHeightHooks.isOutsideBuildHeight(chunk.func_177412_p(), pos) || !(number instanceof NBTTagLong) && (packed < 0 || packed > 65535)) {
                malformed.func_74742_a((NBTBase)tag.func_74737_b());
                continue;
            }
            NBTTagCompound entry = tag.func_74737_b();
            entry.func_74772_a("Pos", pos.func_177986_g());
            entry.func_74778_a("Host", String.valueOf(chunk.func_177435_g(pos).func_177230_c().getRegistryName()));
            entries.func_74742_a((NBTBase)entry);
        }
        if (entries.func_74745_c() > 0) {
            pending.func_74782_a("Entries", (NBTBase)entries);
        }
        if (malformed.func_74745_c() > 0) {
            pending.func_74782_a("Unparsed", (NBTBase)malformed);
        }
        return pending;
    }

    public static synchronized void save(ChunkDataEvent.Save event) {
        if (Loader.isModLoaded((String)"fluidlogged_api")) {
            return;
        }
        NBTTagCompound pending = PENDING.get(event.getChunk());
        if (pending != null && !pending.func_82582_d()) {
            event.getData().func_74782_a(PENDING_TAG, (NBTBase)pending.func_74737_b());
        } else {
            event.getData().func_82580_o(PENDING_TAG);
        }
        NBTTagCompound level = event.getData().func_150297_b("Level", 10) ? event.getData().func_74775_l("Level") : event.getData();
        level.func_74775_l("ForgeCaps").func_82580_o(CAPABILITY);
    }

    public static synchronized void queue(Chunk chunk) {
        if (chunk.func_177412_p().field_72995_K || !PENDING.containsKey(chunk)) {
            return;
        }
        QUEUED.computeIfAbsent(chunk.func_177412_p(), ignored -> new LinkedHashMap()).put((long)chunk.field_76635_g & 0xFFFFFFFFL | (long)chunk.field_76647_h << 32, chunk);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @SubscribeEvent
    public static void tick(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.world.field_72995_K || Loader.isModLoaded((String)"fluidlogged_api")) {
            return;
        }
        ArrayList<Chunk> work = new ArrayList<Chunk>();
        Class<FFDFluidMigration> clazz = FFDFluidMigration.class;
        synchronized (FFDFluidMigration.class) {
            Map<Long, Chunk> queued = QUEUED.get(event.world);
            if (queued != null) {
                Iterator<Chunk> iterator = queued.values().iterator();
                while (iterator.hasNext() && work.size() < 16) {
                    work.add(iterator.next());
                    iterator.remove();
                }
            }
            // ** MonitorExit[var2_2] (shouldn't be in output)
            for (Chunk chunk : work) {
                if (!chunk.func_177410_o()) continue;
                FFDFluidMigration.process(chunk);
            }
            if (event.world.func_82737_E() % 40L == 0L) {
                FFDFluidMigration.notifyPlayers((WorldServer)event.world);
            }
            return;
        }
    }

    public static synchronized void process(Chunk chunk) {
        if (Loader.isModLoaded((String)"fluidlogged_api") || chunk.func_177412_p().field_72995_K) {
            return;
        }
        NBTTagCompound pending = PENDING.get(chunk);
        if (pending == null) {
            return;
        }
        NBTTagList list = pending.func_150295_c("Entries", 10);
        NBTTagList retained = new NBTTagList();
        Decisions decisions = FFDFluidMigration.decisions(chunk.func_177412_p());
        for (NBTBase raw : list) {
            boolean hostAllowed;
            NBTTagCompound entry = (NBTTagCompound)raw;
            BlockPos pos = BlockPos.func_177969_a((long)entry.func_74763_f("Pos"));
            IBlockState host = chunk.func_177435_g(pos);
            String pair = entry.func_74779_i("Host") + "|" + entry.func_74779_i("id");
            if (decisions.discarded.func_74764_b(pair)) continue;
            IBlockState fluidState = FFDFluidMigration.resolveFluid(entry);
            Fluid fluid = fluidState == null ? null : WaterloggedBlockApi.getFluidForBlock(fluidState.func_177230_c());
            boolean hostMatches = FFDFluidMigration.hostMatches(chunk, entry);
            boolean bl = hostAllowed = WaterloggedBlockApi.canBeWaterlogged(host) || FFDConfig.isAdditionalWaterloggingBlock(host.func_177230_c());
            if (fluid != null && hostMatches && hostAllowed && FFDConfig.isFluidAllowed(fluid)) {
                FFDFluidMigration.migrate(chunk, pos, host, fluidState);
                continue;
            }
            retained.func_74742_a((NBTBase)entry);
            boolean exists = false;
            for (Offer offer : OFFERS.values()) {
                if (offer.world != chunk.func_177412_p() || !offer.pair.equals(pair)) continue;
                exists = true;
            }
            if (exists) continue;
            Offer offer = new Offer(chunk.func_177412_p(), pair, entry, fluid != null && hostMatches);
            OFFERS.put(offer.token, offer);
            LOG.warn("Fluidlogged API migration needs a decision: {}. {}. /ffd_fluidmigration convert {} OR /ffd_fluidmigration discard {}", (Object)pair, (Object)(offer.convertible ? "Conversion changes only required configuration" : "Missing fluid/host: restore the providing mod or explicitly discard"), (Object)offer.token, (Object)offer.token);
        }
        pending.func_82580_o("Entries");
        if (retained.func_74745_c() > 0) {
            pending.func_74782_a("Entries", (NBTBase)retained);
        }
        if (pending.func_74764_b("Unparsed")) {
            LOG.warn("Unrecognized Fluidlogged API data at {},{} preserved in {}. No data discarded.", (Object)chunk.field_76635_g, (Object)chunk.field_76647_h, (Object)PENDING_TAG);
        }
        if (pending.func_82582_d()) {
            PENDING.remove(chunk);
        }
        FFDFluidMigration.pruneOffers();
        chunk.func_76630_e();
    }

    private static void pruneOffers() {
        OFFERS.values().removeIf(offer -> {
            for (Map.Entry<Chunk, NBTTagCompound> item : PENDING.entrySet()) {
                if (item.getKey().func_177412_p() != offer.world) continue;
                for (NBTBase raw : item.getValue().func_150295_c("Entries", 10)) {
                    NBTTagCompound entry = (NBTTagCompound)raw;
                    if (!offer.pair.equals(entry.func_74779_i("Host") + "|" + entry.func_74779_i("id"))) continue;
                    return false;
                }
            }
            return true;
        });
        for (Offer offer2 : OFFERS.values()) {
            FFDFluidMigration.refreshOffer(offer2);
        }
        NOTIFIED.values().removeIf(token -> !OFFERS.containsKey(token));
    }

    private static boolean hostMatches(Chunk chunk, NBTTagCompound entry) {
        IBlockState host = chunk.func_177435_g(BlockPos.func_177969_a((long)entry.func_74763_f("Pos")));
        return host.func_177230_c() != Blocks.field_150350_a && WaterloggedBlockApi.getFluidForBlock(host.func_177230_c()) == null && !entry.func_74767_n("HostChanged") && entry.func_74779_i("Host").equals(String.valueOf(host.func_177230_c().getRegistryName()));
    }

    private static void refreshOffer(Offer offer) {
        offer.convertible = false;
        for (Map.Entry<Chunk, NBTTagCompound> item : PENDING.entrySet()) {
            Chunk chunk = item.getKey();
            if (chunk.func_177412_p() != offer.world || !chunk.func_177410_o()) continue;
            for (NBTBase raw : item.getValue().func_150295_c("Entries", 10)) {
                NBTTagCompound entry = (NBTTagCompound)raw;
                if (!offer.pair.equals(entry.func_74779_i("Host") + "|" + entry.func_74779_i("id")) || !FFDFluidMigration.hostMatches(chunk, entry) || FFDFluidMigration.resolveFluid(entry) == null) continue;
                offer.entry = entry.func_74737_b();
                offer.convertible = true;
                return;
            }
        }
    }

    public static synchronized void hostChanged(Chunk chunk, BlockPos pos) {
        NBTTagCompound pending = PENDING.get(chunk);
        if (pending == null) {
            return;
        }
        for (NBTBase raw : pending.func_150295_c("Entries", 10)) {
            NBTTagCompound entry = (NBTTagCompound)raw;
            if (entry.func_74763_f("Pos") != pos.func_177986_g()) continue;
            entry.func_74757_a("HostChanged", true);
            chunk.func_76630_e();
        }
    }

    private static void migrate(Chunk chunk, BlockPos pos, IBlockState host, IBlockState fluid) {
        IBlockState wet = WaterloggedBlockApi.withWaterlogged(host, true);
        if (wet != null && wet != host) {
            int index = FFDHeightHooks.storageIndexForSectionY(pos.func_177956_o() >> 4, chunk.func_177412_p());
            ExtendedBlockStorage storage = chunk.func_76587_i()[index];
            if (storage != null) {
                storage.func_177484_a(pos.func_177958_n() & 0xF, pos.func_177956_o() & 0xF, pos.func_177952_p() & 0xF, wet);
            }
        }
        FFDStoredFluidStates.put(chunk, pos, fluid);
        FFDFluidloggedData.set(chunk.func_177412_p(), pos, null);
        if (chunk.func_177410_o()) {
            World world = chunk.func_177412_p();
            world.func_184138_a(pos, host, chunk.func_177435_g(pos), 2);
            FFDStoredFluidStates.sync(world, pos);
            world.func_175684_a(pos, host.func_177230_c(), WaterloggedBlockApi.fluidTickRate(world, WaterloggedBlockApi.getFluidForBlock(fluid.func_177230_c())));
        }
    }

    public static IBlockState resolveFluid(NBTTagCompound entry) {
        try {
            ResourceLocation id = new ResourceLocation(entry.func_74779_i("id"));
            if (!ForgeRegistries.BLOCKS.containsKey(id)) {
                return null;
            }
            Block block = (Block)ForgeRegistries.BLOCKS.getValue(id);
            int meta = entry.func_74762_e("meta");
            if (meta < 0 || meta > 15 || WaterloggedBlockApi.getFluidForBlock(block) == null) {
                return null;
            }
            return block.func_176203_a(meta);
        }
        catch (RuntimeException invalid) {
            return null;
        }
    }

    public static boolean canDecide(MinecraftServer server, ICommandSender sender) {
        if (!(sender instanceof EntityPlayerMP)) {
            return sender.func_70003_b(2, "ffd_fluidmigration");
        }
        EntityPlayerMP player = (EntityPlayerMP)sender;
        return server.func_71264_H() && player.func_70005_c_().equals(server.func_71214_G()) || player.func_70003_b(2, "ffd_fluidmigration");
    }

    public static synchronized String decide(MinecraftServer server, ICommandSender sender, String token, boolean convert) {
        if (!FFDFluidMigration.canDecide(server, sender)) {
            return "ffd.migration.denied";
        }
        FFDFluidMigration.pruneOffers();
        Offer offer = OFFERS.get(token);
        if (offer == null || offer.world.func_73046_m() != server) {
            return "ffd.migration.expired";
        }
        IBlockState fluid = FFDFluidMigration.resolveFluid(offer.entry);
        if (convert) {
            if (!offer.convertible || fluid == null) {
                return "ffd.migration.missing";
            }
            Block host = Block.func_149684_b((String)offer.entry.func_74779_i("Host"));
            try {
                FFDConfig.allowMigratedFluid(host, WaterloggedBlockApi.getFluidForBlock(fluid.func_177230_c()));
            }
            catch (IOException | RuntimeException failure) {
                LOG.error("Migration configuration was not saved; retained all pending data", (Throwable)failure);
                return "ffd.migration.save_failed";
            }
            FFDNetwork.syncFluidPolicy(server);
        } else {
            Decisions decisions = FFDFluidMigration.decisions(offer.world);
            decisions.discarded.func_74757_a(offer.pair, true);
            decisions.func_76185_a();
        }
        OFFERS.remove(token);
        NOTIFIED.values().removeIf(value -> value.equals(token));
        for (Chunk chunk : new ArrayList<Chunk>(PENDING.keySet())) {
            if (chunk.func_177412_p().func_73046_m() != server || !chunk.func_177410_o()) continue;
            FFDFluidMigration.queue(chunk);
        }
        return convert ? "ffd.migration.converted" : "ffd.migration.discarded";
    }

    private static synchronized void notifyPlayers(WorldServer world) {
        FFDFluidMigration.pruneOffers();
        for (Offer offer : OFFERS.values()) {
            if (offer.world != world) continue;
            for (EntityPlayerMP player : world.func_73046_m().func_184103_al().func_181057_v()) {
                if (!FFDFluidMigration.canDecide(world.func_73046_m(), (ICommandSender)player) || NOTIFIED.containsKey(player.func_110124_au())) continue;
                NOTIFIED.put(player.func_110124_au(), offer.token);
                FFDNetwork.sendMigrationPrompt(player, offer.token, offer.entry.func_74779_i("Host"), offer.entry.func_74779_i("id"), offer.convertible);
            }
        }
    }

    public static synchronized void status(MinecraftServer server, ICommandSender sender) {
        if (!FFDFluidMigration.canDecide(server, sender)) {
            return;
        }
        FFDFluidMigration.pruneOffers();
        Offer first = null;
        for (Offer offer : OFFERS.values()) {
            if (offer.world.func_73046_m() != server) continue;
            if (first == null) {
                first = offer;
            }
            sender.func_145747_a((ITextComponent)new TextComponentString(offer.pair + " : /ffd_fluidmigration convert " + offer.token + " | /ffd_fluidmigration discard " + offer.token));
        }
        if (first == null) {
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("ffd.migration.none", new Object[0]));
        } else if (sender instanceof EntityPlayerMP) {
            NOTIFIED.remove(((EntityPlayerMP)sender).func_110124_au());
            Offer offer = first;
            NOTIFIED.put(((EntityPlayerMP)sender).func_110124_au(), offer.token);
            FFDNetwork.sendMigrationPrompt((EntityPlayerMP)sender, offer.token, offer.entry.func_74779_i("Host"), offer.entry.func_74779_i("id"), offer.convertible);
        }
        int unparsed = 0;
        for (NBTTagCompound pending : PENDING.values()) {
            if (!pending.func_74764_b("Unparsed")) continue;
            ++unparsed;
        }
        if (unparsed > 0) {
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("ffd.migration.unparsed", new Object[]{unparsed}));
        }
    }

    @SubscribeEvent
    public static synchronized void logout(PlayerEvent.PlayerLoggedOutEvent event) {
        NOTIFIED.remove(event.player.func_110124_au());
    }

    public static synchronized void unload(World world) {
        QUEUED.remove(world);
        PENDING.keySet().removeIf(chunk -> chunk.func_177412_p() == world);
        OFFERS.values().removeIf(offer -> offer.world == world);
        NOTIFIED.clear();
    }

    private static Decisions decisions(World world) {
        Decisions result = (Decisions)world.func_175693_T().func_75742_a(Decisions.class, "ffd_fluid_migration");
        if (result == null) {
            result = new Decisions("ffd_fluid_migration");
            world.func_175693_T().func_75745_a("ffd_fluid_migration", (WorldSavedData)result);
        }
        return result;
    }

    private static final class Offer {
        final String token = UUID.randomUUID().toString();
        final World world;
        final String pair;
        NBTTagCompound entry;
        boolean convertible;

        Offer(World world, String pair, NBTTagCompound entry, boolean convertible) {
            this.world = world;
            this.pair = pair;
            this.entry = entry.func_74737_b();
            this.convertible = convertible;
        }
    }

    public static final class Decisions
    extends WorldSavedData {
        private NBTTagCompound discarded = new NBTTagCompound();

        public Decisions(String name) {
            super(name);
        }

        public void func_76184_a(NBTTagCompound nbt) {
            this.discarded = nbt.func_74775_l("Discarded").func_74737_b();
        }

        public NBTTagCompound func_189551_b(NBTTagCompound nbt) {
            nbt.func_74782_a("Discarded", (NBTBase)this.discarded.func_74737_b());
            return nbt;
        }
    }
}

