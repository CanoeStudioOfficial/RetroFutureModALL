/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.BlockJukebox
 *  net.minecraft.block.BlockJukebox$TileEntityJukebox
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemRecord
 *  net.minecraft.item.ItemStack
 *  net.minecraft.tileentity.TileEntity
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IWorldEventListener
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraftforge.event.world.ChunkEvent$Load
 *  net.minecraftforge.event.world.ChunkEvent$Unload
 *  net.minecraftforge.event.world.WorldEvent$Load
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$WorldTickEvent
 */
package xy177.farmersfuturedelight.common;

import java.lang.reflect.Field;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.block.BlockJukebox;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemRecord;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IWorldEventListener;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import xy177.farmersfuturedelight.common.entity.EntityAllay;
import xy177.farmersfuturedelight.common.registry.FFDEntities;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDAllayJukeboxes
implements IWorldEventListener {
    public static final double DANCE_RADIUS_SQUARED = 100.0;
    private static final int PLAY_EVENT_INTERVAL = 20;
    private static final Map<World, FFDAllayJukeboxes> WORLDS = new WeakHashMap<World, FFDAllayJukeboxes>();
    private static final Map<String, Integer> SONG_LENGTHS = FFDAllayJukeboxes.createSongLengths();
    private static final String REMAINING_TICKS = "farmers_future_delight:jukebox_song_ticks";
    private static final Field RECORD_SOUND = ObfuscationReflectionHelper.findField(ItemRecord.class, (String)"field_185076_b");
    private final WorldServer world;
    private final Map<BlockPos, BlockJukebox.TileEntityJukebox> playing = new HashMap<BlockPos, BlockJukebox.TileEntityJukebox>();

    private FFDAllayJukeboxes(WorldServer world) {
        this.world = world;
    }

    private static Map<String, Integer> createSongLengths() {
        HashMap<String, Integer> lengths = new HashMap<String, Integer>();
        FFDAllayJukeboxes.addLength(lengths, "11", 71);
        FFDAllayJukeboxes.addLength(lengths, "13", 178);
        FFDAllayJukeboxes.addLength(lengths, "5", 178);
        FFDAllayJukeboxes.addLength(lengths, "blocks", 345);
        FFDAllayJukeboxes.addLength(lengths, "cat", 185);
        FFDAllayJukeboxes.addLength(lengths, "chirp", 185);
        FFDAllayJukeboxes.addLength(lengths, "far", 174);
        FFDAllayJukeboxes.addLength(lengths, "mall", 197);
        FFDAllayJukeboxes.addLength(lengths, "mellohi", 96);
        FFDAllayJukeboxes.addLength(lengths, "stal", 150);
        FFDAllayJukeboxes.addLength(lengths, "strad", 188);
        FFDAllayJukeboxes.addLength(lengths, "wait", 238);
        FFDAllayJukeboxes.addLength(lengths, "ward", 251);
        FFDAllayJukeboxes.addLength(lengths, "otherside", 195);
        FFDAllayJukeboxes.addLength(lengths, "pigstep", 149);
        FFDAllayJukeboxes.addLength(lengths, "relic", 218);
        FFDAllayJukeboxes.addLength(lengths, "creator", 176);
        FFDAllayJukeboxes.addLength(lengths, "creator_music_box", 73);
        FFDAllayJukeboxes.addLength(lengths, "lava_chicken", 134);
        FFDAllayJukeboxes.addLength(lengths, "flurry", 154);
        FFDAllayJukeboxes.addLength(lengths, "bounce", 234);
        FFDAllayJukeboxes.addLength(lengths, "precipice", 299);
        FFDAllayJukeboxes.addLength(lengths, "tears", 175);
        return Collections.unmodifiableMap(lengths);
    }

    private static void addLength(Map<String, Integer> lengths, String name, int seconds) {
        lengths.put(name, seconds * 20 + 20);
    }

    @SubscribeEvent
    public static void onWorldLoad(WorldEvent.Load event) {
        WorldServer world;
        if (event.getWorld() instanceof WorldServer && FFDEntities.isLocalAllayEnabled() && !WORLDS.containsKey(world = (WorldServer)event.getWorld())) {
            FFDAllayJukeboxes listener = new FFDAllayJukeboxes(world);
            WORLDS.put((World)world, listener);
            world.func_72954_a((IWorldEventListener)listener);
        }
    }

    @SubscribeEvent
    public static void onWorldUnload(WorldEvent.Unload event) {
        FFDAllayJukeboxes listener = WORLDS.remove(event.getWorld());
        if (listener != null) {
            event.getWorld().func_72848_b((IWorldEventListener)listener);
        }
    }

    @SubscribeEvent
    public static void onChunkUnload(ChunkEvent.Unload event) {
        FFDAllayJukeboxes listener = WORLDS.get(event.getWorld());
        if (listener != null && !listener.playing.isEmpty()) {
            for (BlockPos position : event.getChunk().func_177434_r().keySet()) {
                listener.playing.remove(position);
            }
        }
    }

    @SubscribeEvent
    public static void onChunkLoad(ChunkEvent.Load event) {
        FFDAllayJukeboxes listener = WORLDS.get(event.getWorld());
        if (listener != null) {
            listener.loadChunk(event.getChunk());
        }
    }

    @SubscribeEvent
    public static void onWorldTick(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.world instanceof WorldServer)) {
            return;
        }
        FFDAllayJukeboxes listener = WORLDS.get(event.world);
        if (listener != null && !listener.playing.isEmpty()) {
            listener.tickPlayback();
        }
    }

    public static boolean isPlaying(World world, BlockPos position) {
        FFDAllayJukeboxes listener = WORLDS.get(world);
        return listener != null && listener.playing.containsKey(position);
    }

    private void loadChunk(Chunk chunk) {
        for (TileEntity tile : chunk.func_177434_r().values()) {
            if (!(tile instanceof BlockJukebox.TileEntityJukebox) || !tile.getTileData().func_74764_b(REMAINING_TICKS) || ((BlockJukebox.TileEntityJukebox)tile).func_145856_a().func_190926_b()) continue;
            this.playing.put(tile.func_174877_v().func_185334_h(), (BlockJukebox.TileEntityJukebox)tile);
        }
    }

    private void tickPlayback() {
        Iterator<Map.Entry<BlockPos, BlockJukebox.TileEntityJukebox>> iterator = this.playing.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<BlockPos, BlockJukebox.TileEntityJukebox> entry = iterator.next();
            BlockPos position = entry.getKey();
            BlockJukebox.TileEntityJukebox jukebox = entry.getValue();
            int ticks = jukebox.getTileData().func_74762_e(REMAINING_TICKS);
            if (jukebox.func_145837_r() || !this.world.func_175667_e(position)) {
                iterator.remove();
                continue;
            }
            if (ticks == 0 || jukebox.func_145856_a().func_190926_b()) {
                iterator.remove();
                this.clearPlayback(position, jukebox);
                continue;
            }
            if (ticks > 0 ? ticks % 20 == 0 : this.world.func_82737_E() % 20L == 0L) {
                this.notifyAllays(position, true);
            }
            if (ticks <= 0) continue;
            jukebox.getTileData().func_74768_a(REMAINING_TICKS, ticks - 1);
            this.world.func_175646_b(position, (TileEntity)jukebox);
        }
    }

    private void start(BlockPos position, int itemId) {
        ResourceLocation sound;
        Item item = Item.func_150899_d((int)itemId);
        if (!(item instanceof ItemRecord) || !this.world.func_175667_e(position)) {
            return;
        }
        TileEntity tile = this.world.func_175625_s(position);
        if (!(tile instanceof BlockJukebox.TileEntityJukebox)) {
            return;
        }
        BlockJukebox.TileEntityJukebox jukebox = (BlockJukebox.TileEntityJukebox)tile;
        ItemStack record = jukebox.func_145856_a();
        if (record.func_190926_b() || record.func_77973_b() != item) {
            return;
        }
        try {
            sound = (ResourceLocation)SoundEvent.field_187505_a.func_177774_c((Object)((SoundEvent)RECORD_SOUND.get(item)));
        }
        catch (IllegalAccessException exception) {
            throw new IllegalStateException("Cannot read jukebox record sound", exception);
        }
        String path = sound == null ? "" : sound.func_110623_a();
        String name = path.substring(path.lastIndexOf(46) + 1);
        jukebox.getTileData().func_74768_a(REMAINING_TICKS, SONG_LENGTHS.getOrDefault(name, -1).intValue());
        this.world.func_175646_b(position, (TileEntity)jukebox);
        this.playing.put(position.func_185334_h(), jukebox);
    }

    private void stop(BlockPos position) {
        BlockJukebox.TileEntityJukebox jukebox = this.playing.remove(position);
        if (jukebox != null) {
            this.clearPlayback(position, jukebox);
        }
    }

    private void clearPlayback(BlockPos position, BlockJukebox.TileEntityJukebox jukebox) {
        jukebox.getTileData().func_82580_o(REMAINING_TICKS);
        this.world.func_175646_b(position, (TileEntity)jukebox);
        this.notifyAllays(position, false);
    }

    private void notifyAllays(BlockPos position, boolean active) {
        AxisAlignedBB bounds = new AxisAlignedBB(position).func_186662_g(10.0);
        for (EntityAllay allay : this.world.func_72872_a(EntityAllay.class, bounds)) {
            if (!(allay.func_174831_c(position) < 100.0)) continue;
            allay.setJukeboxPlaying(position, active);
        }
    }

    public void func_184376_a(World world, BlockPos position, IBlockState before, IBlockState after, int flags) {
        if (!(before.func_177230_c() != Blocks.field_150421_aI || after.func_177230_c() == Blocks.field_150421_aI && ((Boolean)after.func_177229_b((IProperty)BlockJukebox.field_176432_a)).booleanValue())) {
            this.stop(position);
        }
    }

    public void func_174959_b(BlockPos position) {
    }

    public void func_147585_a(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
    }

    public void func_184375_a(EntityPlayer player, SoundEvent sound, SoundCategory category, double positionX, double positionY, double positionZ, float volume, float pitch) {
    }

    public void func_184377_a(SoundEvent sound, BlockPos position) {
    }

    public void func_180442_a(int particle, boolean ignoreRange, double positionX, double positionY, double positionZ, double speedX, double speedY, double speedZ, int ... parameters) {
    }

    public void func_190570_a(int particle, boolean ignoreRange, boolean minimiseParticleLevel, double positionX, double positionY, double positionZ, double speedX, double speedY, double speedZ, int ... parameters) {
    }

    public void func_72703_a(Entity entity) {
    }

    public void func_72709_b(Entity entity) {
    }

    public void func_180440_a(int sound, BlockPos position, int data) {
    }

    public void func_180439_a(EntityPlayer player, int type, BlockPos position, int data) {
        if (type != 1010) {
            return;
        }
        if (data == 0) {
            this.stop(position);
        } else {
            this.start(position, data);
        }
    }

    public void func_180441_b(int breaker, BlockPos position, int progress) {
    }
}

