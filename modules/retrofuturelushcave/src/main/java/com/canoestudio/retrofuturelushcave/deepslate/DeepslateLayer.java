package com.canoestudio.retrofuturelushcave.deepslate;

import com.canoestudio.retrofuturelushcave.RetroFutureLushCave;
import com.canoestudio.retrofuturelushcave.ModConfig;
import com.canoestudio.retrofuturelushcave.common.Owners;

import net.minecraft.block.Block;
import net.minecraft.block.BlockRotatedPillar;
import net.minecraft.block.BlockSilverfish;
import net.minecraft.block.BlockStone;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.SPacketChunkData;
import net.minecraft.server.management.PlayerChunkMapEntry;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraftforge.event.world.ChunkDataEvent;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.fml.common.IWorldGenerator;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.WeakHashMap;

@Mod.EventBusSubscriber(modid = RetroFutureLushCave.MOD_ID)
public final class DeepslateLayer implements IWorldGenerator {

    static final byte NEVER = 0, PENDING = 1, DONE = 2;
    private static final String KEY = "deepslate";

    private static final Map<Chunk, State> STATES = new WeakHashMap<Chunk, State>();

    private static Map<IBlockState, IBlockState> swaps;
    private static Map<IBlockState, IBlockState> oreSwaps;
    private static int sweepTicks;

    static final class State {
        byte status;
        boolean populated;

        State(byte status, boolean populated) {
            this.status = status;
            this.populated = populated;
        }
    }

    // ---------------------------------------------------------------------------------------------
    // Tracking

    static boolean eligible(World world) {
        if (world.isRemote || !ModConfig.deepslate.generate
                // deepslate.ores alone: the ores go in another mod's deepslate, when there is one.
                || !DeepslateContent.enabled() && (!DeepslateContent.oresEnabled() || DeepslateContent.host() == null)
                || com.canoestudio.retrofuturelushcave.terrain.ModernTerrain.owns(world)
                // A superflat world's layers are exactly its preset's, whatever skipWorldTypes says.
                || com.canoestudio.retrofuturecore.worldgen.FlatWorlds.isFlat(world)) {
            return false;
        }
        int dim = world.provider.getDimension();
        boolean dimOk = false;
        for (int d : ModConfig.deepslate.dimensions) {
            dimOk |= d == dim;
        }
        if (!dimOk || Arrays.asList(ModConfig.deepslate.skipWorldTypes).contains(world.getWorldType().getName())) {
            return false;
        }
        // A hybrid world (RTG, OTG with y -64..319): its own terrain from y 0 up gets the layer, 1.18's below has its own.
        // So does an extended dimension (height.dimensions): its terrain is all from y 0 up.
        return com.canoestudio.retrofuturecore.terrain.WorldHeights.minY(world) >= 0 || dim != 0
                || com.canoestudio.retrofuturelushcave.upgrade.WorldUpgrade.of(world) != null
                && com.canoestudio.retrofuturelushcave.upgrade.WorldUpgrade.of(world).hybrid();
    }

    public static int status(Chunk chunk) {
        State s = STATES.get(chunk);
        return s == null ? -1 : s.status;
    }

    @SubscribeEvent
    public static void dataLoad(ChunkDataEvent.Load event) {
        if (event.getWorld().isRemote) {
            return;
        }
        NBTTagCompound tag = event.getData().getCompoundTag(RetroFutureLushCave.MOD_ID);
        byte status = tag.hasKey(KEY) ? tag.getByte(KEY) : NEVER;
        STATES.put(event.getChunk(), new State(status, event.getChunk().isTerrainPopulated()));
    }

    @SubscribeEvent
    public static void dataSave(ChunkDataEvent.Save event) {
        State s = STATES.get(event.getChunk());
        if (s == null) {
            return;
        }
        NBTTagCompound root = event.getData();
        NBTTagCompound tag = root.getCompoundTag(RetroFutureLushCave.MOD_ID);
        tag.setByte(KEY, s.status);
        root.setTag(RetroFutureLushCave.MOD_ID, tag);
    }

    @SubscribeEvent
    public static void load(ChunkEvent.Load event) {
        World world = event.getWorld();
        if (world.isRemote) {
            return;
        }
        Chunk chunk = event.getChunk();
        State s = STATES.get(chunk);
        if (s == null) {
            // No saved data was read: the chunk was just generated.
            STATES.put(chunk, new State(eligible(world) ? PENDING : NEVER, false));
            return;
        }
        if (s.populated) {
            tryAround(world, chunk.x, chunk.z);
        }
    }

    @Override
    public void generate(Random random, int chunkX, int chunkZ, World world, IChunkGenerator generator, IChunkProvider provider) {
        Chunk chunk = provider.getLoadedChunk(chunkX, chunkZ);
        if (chunk == null) {
            return;
        }
        State s = STATES.get(chunk);
        if (s == null) {
            s = new State(eligible(world) ? PENDING : NEVER, true);
            STATES.put(chunk, s);
        }
        s.populated = true;
        tryAround(world, chunkX, chunkZ);
    }

    @SubscribeEvent
    public static void tick(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.world.isRemote || event.world.provider.getDimension() != 0
                || ++sweepTicks < 200) {
            return;
        }
        sweepTicks = 0;
        for (World world : net.minecraftforge.common.DimensionManager.getWorlds()) {
            sweep(world);
        }
    }

    public static void sweep(World world) {
        List<Chunk> waiting = new ArrayList<Chunk>();
        for (Map.Entry<Chunk, State> e : STATES.entrySet()) {
            if (e.getKey().getWorld() == world && e.getValue().status == PENDING && e.getValue().populated) {
                waiting.add(e.getKey());
            }
        }
        for (Chunk c : waiting) {
            tryConvert(world, c.x, c.z);
        }
    }

    private static void tryAround(World world, int x, int z) {
        tryConvert(world, x, z);
        tryConvert(world, x + 1, z);
        tryConvert(world, x, z + 1);
        tryConvert(world, x + 1, z + 1);
    }

    private static boolean populated(World world, int x, int z) {
        Chunk c = world.getChunkProvider().getLoadedChunk(x, z);
        if (c == null) {
            return false;
        }
        State s = STATES.get(c);
        return s != null ? s.populated : c.isTerrainPopulated();
    }

    private static void tryConvert(World world, int x, int z) {
        Chunk chunk = world.getChunkProvider().getLoadedChunk(x, z);
        if (chunk == null) {
            return;
        }
        State s = STATES.get(chunk);
        if (s == null || s.status != PENDING || !s.populated
                || !populated(world, x - 1, z) || !populated(world, x, z - 1) || !populated(world, x - 1, z - 1)) {
            return;
        }
        s.status = DONE;
        int mask = convert(world, chunk);
        chunk.markDirty();
        if (mask != 0 && world instanceof WorldServer) {
            PlayerChunkMapEntry entry = ((WorldServer) world).getPlayerChunkMap().getEntry(x, z);
            if (entry != null && entry.isSentToPlayers()) {
                entry.sendPacket(new SPacketChunkData(chunk, mask));
            }
        }
    }

    // ---------------------------------------------------------------------------------------------
    // The swap

    private static Map<IBlockState, IBlockState> swaps() {
        if (swaps == null) {
            Map<IBlockState, IBlockState> m = new HashMap<IBlockState, IBlockState>();
            List<IBlockState> rock = new ArrayList<IBlockState>();
            if (DeepslateContent.enabled()) {
                IBlockState deep = DeepslateContent.deepslate.getDefaultState().withProperty(BlockRotatedPillar.AXIS, EnumFacing.Axis.Y);
                // 1.18's granite, diorite and andesite blobs replace stone only, never deepslate, so the layer
                // has none: every variant of 1.12's stone block becomes deepslate.
                for (BlockStone.EnumType t : BlockStone.EnumType.values()) {
                    m.put(Blocks.STONE.getDefaultState().withProperty(BlockStone.VARIANT, t), deep);
                    rock.add(Blocks.STONE.getDefaultState().withProperty(BlockStone.VARIANT, t));
                }
                rock.add(Blocks.MONSTER_EGG.getDefaultState().withProperty(BlockSilverfish.VARIANT, BlockSilverfish.EnumType.STONE));
                m.put(Blocks.MONSTER_EGG.getDefaultState().withProperty(BlockSilverfish.VARIANT, BlockSilverfish.EnumType.STONE),
                        DeepslateContent.infestedDeepslate.getDefaultState().withProperty(BlockRotatedPillar.AXIS, EnumFacing.Axis.Y));
            }
            // The ores (deepslate.ores): none when that is off, so stone ores stay as they are in the deepslate.
            for (Map.Entry<String, String> e : DeepslateContent.ORE_NAMES.entrySet()) {
                Block stone = ForgeRegistries.BLOCKS.getValue(new ResourceLocation(e.getKey()));
                Block ours = DeepslateContent.BLOCKS.get(e.getValue());
                if (stone != null && ours != null) {
                    m.put(stone.getDefaultState(), ours.getDefaultState());
                }
            }
            Block lit = DeepslateContent.BLOCKS.get("deepslate_redstone_ore");
            if (lit != null) {
                m.put(Blocks.LIT_REDSTONE_ORE.getDefaultState(), lit.getDefaultState().withProperty(BlockDeepslateRedstoneOre.LIT, true));
            }
            // Stream Cu's copper ore, looked up by name: present only when that stream is on.
            Block copper = Owners.ourBlock("copper_ore");
            Block deepCopper = Owners.ourBlock("deepslate_copper_ore");
            if (copper != null && deepCopper != null) {
                m.put(copper.getDefaultState(), deepCopper.getDefaultState());
            }
            // Stream O1: other mods' confirmed stone ores become their deepslate forms.
            ModdedOres.addSwaps(m);
            Map<IBlockState, IBlockState> ores = new HashMap<IBlockState, IBlockState>(m);
            for (IBlockState r : rock) {
                ores.remove(r);
            }
            oreSwaps = ores;
            swaps = m;
        }
        return swaps;
    }

    private static Map<IBlockState, IBlockState> oreSwaps() {
        swaps();
        return oreSwaps;
    }

    public static int convert(World world, Chunk chunk) {
        if (!DeepslateContent.enabled()) {
            return oresOnly(chunk);
        }
        int top = Math.max(1, Math.min(ModConfig.deepslate.layerTop, 128));
        int full = Math.max(0, Math.min(ModConfig.deepslate.layerFull, top));
        Random r = new Random(world.getSeed() ^ (chunk.x * 341873128712L + chunk.z * 132897987541L) ^ 0x2D5EE9L);
        Map<IBlockState, IBlockState> m = swaps();
        ExtendedBlockStorage[] storage = chunk.getBlockStorageArray();
        int mask = 0;
        for (int y = 0; y < top; y++) {
            ExtendedBlockStorage s = storage[y >> 4];
            if (s == Chunk.NULL_BLOCK_STORAGE) {
                y |= 15;
                continue;
            }
            int span = top - full;
            for (int x = 0; x < 16; x++) {
                for (int z = 0; z < 16; z++) {
                    // Below layerFull always; above it, a chance falling linearly to 1/span at the top.
                    boolean take = y < full || r.nextInt(span) < top - y;
                    if (!take) {
                        continue;
                    }
                    IBlockState swap = m.get(s.get(x, y & 15, z));
                    if (swap != null) {
                        s.set(x, y & 15, z, swap);
                        mask |= 1 << (y >> 4);
                    }
                }
            }
        }
        if (ModConfig.deepslate.tuff && full > 2 && r.nextInt(2) == 0) {
            IBlockState tuff = DeepslateContent.BLOCKS.get("tuff").getDefaultState();
            int cx = 3 + r.nextInt(10), cz = 3 + r.nextInt(10), cy = 1 + r.nextInt(full - 1);
            int rx = 2 + r.nextInt(3), ry = 1 + r.nextInt(2), rz = 2 + r.nextInt(3);
            for (int x = Math.max(0, cx - rx); x <= Math.min(15, cx + rx); x++) {
                for (int y = Math.max(0, cy - ry); y <= Math.min(top - 1, cy + ry); y++) {
                    for (int z = Math.max(0, cz - rz); z <= Math.min(15, cz + rz); z++) {
                        double dx = (x - cx) / (rx + 0.5), dy = (y - cy) / (ry + 0.5), dz = (z - cz) / (rz + 0.5);
                        ExtendedBlockStorage s = storage[y >> 4];
                        if (dx * dx + dy * dy + dz * dz <= 1 && s != Chunk.NULL_BLOCK_STORAGE
                                && s.get(x, y & 15, z).getBlock() == DeepslateContent.deepslate) {
                            s.set(x, y & 15, z, tuff);
                            mask |= 1 << (y >> 4);
                        }
                    }
                }
            }
        }
        return mask;
    }

    public static int oresOnly(Chunk chunk) {
        Block host = DeepslateContent.host();
        Map<IBlockState, IBlockState> m = oreSwaps();
        if (host == null || m.isEmpty()) {
            return 0;
        }
        ExtendedBlockStorage[] storage = chunk.getBlockStorageArray();
        int height = Math.min(storage.length, 16) << 4;
        java.util.ArrayDeque<int[]> queue = new java.util.ArrayDeque<int[]>();
        for (int y = 0; y < height; y++) {
            ExtendedBlockStorage s = storage[y >> 4];
            if (s == Chunk.NULL_BLOCK_STORAGE) {
                y |= 15;
                continue;
            }
            for (int x = 0; x < 16; x++) {
                for (int z = 0; z < 16; z++) {
                    if (m.containsKey(s.get(x, y & 15, z)) && touches(storage, x, y, z, host, height)) {
                        queue.add(new int[] {x, y, z});
                    }
                }
            }
        }
        int mask = 0;
        while (!queue.isEmpty()) {
            int[] p = queue.poll();
            ExtendedBlockStorage s = storage[p[1] >> 4];
            IBlockState swap = m.get(s.get(p[0], p[1] & 15, p[2]));
            if (swap == null) {
                continue;
            }
            s.set(p[0], p[1] & 15, p[2], swap);
            mask |= 1 << (p[1] >> 4);
            for (EnumFacing f : EnumFacing.values()) {
                int x = p[0] + f.getXOffset(), y = p[1] + f.getYOffset(), z = p[2] + f.getZOffset();
                if (x < 0 || x > 15 || z < 0 || z > 15 || y < 0 || y >= height) {
                    continue;
                }
                ExtendedBlockStorage n = storage[y >> 4];
                if (n != Chunk.NULL_BLOCK_STORAGE && m.containsKey(n.get(x, y & 15, z))) {
                    queue.add(new int[] {x, y, z});
                }
            }
        }
        return mask;
    }

    private static boolean touches(ExtendedBlockStorage[] storage, int x0, int y0, int z0, Block host, int height) {
        for (EnumFacing f : EnumFacing.values()) {
            int x = x0 + f.getXOffset(), y = y0 + f.getYOffset(), z = z0 + f.getZOffset();
            if (x < 0 || x > 15 || z < 0 || z > 15 || y < 0 || y >= height) {
                continue;
            }
            ExtendedBlockStorage n = storage[y >> 4];
            if (n != Chunk.NULL_BLOCK_STORAGE && n.get(x, y & 15, z).getBlock() == host) {
                return true;
            }
        }
        return false;
    }
}
