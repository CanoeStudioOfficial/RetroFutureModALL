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
package com.canoestudio.retrofuturethewildupdate;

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
import com.canoestudio.retrofuturethewildupdate.common.entity.EntityAllay;
import com.canoestudio.retrofuturethewildupdate.WildEntities;

@Mod.EventBusSubscriber(modid="retrofuturethewildupdate")
public final class WildAllayJukeboxes
implements IWorldEventListener {
    public static final double DANCE_RADIUS_SQUARED = 100.0;
    private static final int PLAY_EVENT_INTERVAL = 20;
    private static final Map<World, WildAllayJukeboxes> WORLDS = new WeakHashMap<World, WildAllayJukeboxes>();
    private static final Map<String, Integer> SONG_LENGTHS = WildAllayJukeboxes.createSongLengths();
    private static final String REMAINING_TICKS = "retrofuturethewildupdate:jukebox_song_ticks";
    private static final Field RECORD_SOUND = ObfuscationReflectionHelper.findField(ItemRecord.class, "field_185076_b");
    private final WorldServer world;
    private final Map<BlockPos, BlockJukebox.TileEntityJukebox> playing = new HashMap<BlockPos, BlockJukebox.TileEntityJukebox>();

    private WildAllayJukeboxes(WorldServer world) {
        this.world = world;
    }

    private static Map<String, Integer> createSongLengths() {
        HashMap<String, Integer> lengths = new HashMap<String, Integer>();
        WildAllayJukeboxes.addLength(lengths, "11", 71);
        WildAllayJukeboxes.addLength(lengths, "13", 178);
        WildAllayJukeboxes.addLength(lengths, "5", 178);
        WildAllayJukeboxes.addLength(lengths, "blocks", 345);
        WildAllayJukeboxes.addLength(lengths, "cat", 185);
        WildAllayJukeboxes.addLength(lengths, "chirp", 185);
        WildAllayJukeboxes.addLength(lengths, "far", 174);
        WildAllayJukeboxes.addLength(lengths, "mall", 197);
        WildAllayJukeboxes.addLength(lengths, "mellohi", 96);
        WildAllayJukeboxes.addLength(lengths, "stal", 150);
        WildAllayJukeboxes.addLength(lengths, "strad", 188);
        WildAllayJukeboxes.addLength(lengths, "wait", 238);
        WildAllayJukeboxes.addLength(lengths, "ward", 251);
        WildAllayJukeboxes.addLength(lengths, "otherside", 195);
        WildAllayJukeboxes.addLength(lengths, "pigstep", 149);
        WildAllayJukeboxes.addLength(lengths, "relic", 218);
        WildAllayJukeboxes.addLength(lengths, "creator", 176);
        WildAllayJukeboxes.addLength(lengths, "creator_music_box", 73);
        WildAllayJukeboxes.addLength(lengths, "lava_chicken", 134);
        WildAllayJukeboxes.addLength(lengths, "flurry", 154);
        WildAllayJukeboxes.addLength(lengths, "bounce", 234);
        WildAllayJukeboxes.addLength(lengths, "precipice", 299);
        WildAllayJukeboxes.addLength(lengths, "tears", 175);
        return Collections.unmodifiableMap(lengths);
    }

    private static void addLength(Map<String, Integer> lengths, String name, int seconds) {
        lengths.put(name, seconds * 20 + 20);
    }

    @SubscribeEvent
    public static void onWorldLoad(WorldEvent.Load event) {
        WorldServer world;
        if (event.getWorld() instanceof WorldServer && WildEntities.isLocalAllayEnabled() && !WORLDS.containsKey(world = (WorldServer)event.getWorld())) {
            WildAllayJukeboxes listener = new WildAllayJukeboxes(world);
            WORLDS.put((World)world, listener);
            world.addEventListener((IWorldEventListener)listener);
        }
    }

    @SubscribeEvent
    public static void onWorldUnload(WorldEvent.Unload event) {
        WildAllayJukeboxes listener = WORLDS.remove(event.getWorld());
        if (listener != null) {
            event.getWorld().removeEventListener((IWorldEventListener)listener);
        }
    }

    @SubscribeEvent
    public static void onChunkUnload(ChunkEvent.Unload event) {
        WildAllayJukeboxes listener = WORLDS.get(event.getWorld());
        if (listener != null && !listener.playing.isEmpty()) {
            for (BlockPos position : event.getChunk().getTileEntityMap().keySet()) {
                listener.playing.remove(position);
            }
        }
    }

    @SubscribeEvent
    public static void onChunkLoad(ChunkEvent.Load event) {
        WildAllayJukeboxes listener = WORLDS.get(event.getWorld());
        if (listener != null) {
            listener.loadChunk(event.getChunk());
        }
    }

    @SubscribeEvent
    public static void onWorldTick(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.world instanceof WorldServer)) {
            return;
        }
        WildAllayJukeboxes listener = WORLDS.get(event.world);
        if (listener != null && !listener.playing.isEmpty()) {
            listener.tickPlayback();
        }
    }

    public static boolean isPlaying(World world, BlockPos position) {
        WildAllayJukeboxes listener = WORLDS.get(world);
        return listener != null && listener.playing.containsKey(position);
    }

    private void loadChunk(Chunk chunk) {
        for (TileEntity tile : chunk.getTileEntityMap().values()) {
            if (!(tile instanceof BlockJukebox.TileEntityJukebox) || !tile.getTileData().hasKey(REMAINING_TICKS) || ((BlockJukebox.TileEntityJukebox)tile).getRecord().isEmpty()) continue;
            this.playing.put(tile.getPos().toImmutable(), (BlockJukebox.TileEntityJukebox)tile);
        }
    }

    private void tickPlayback() {
        Iterator<Map.Entry<BlockPos, BlockJukebox.TileEntityJukebox>> iterator = this.playing.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<BlockPos, BlockJukebox.TileEntityJukebox> entry = iterator.next();
            BlockPos position = entry.getKey();
            BlockJukebox.TileEntityJukebox jukebox = entry.getValue();
            int ticks = jukebox.getTileData().getInteger(REMAINING_TICKS);
            if (jukebox.isInvalid() || !this.world.isBlockLoaded(position)) {
                iterator.remove();
                continue;
            }
            if (ticks == 0 || jukebox.getRecord().isEmpty()) {
                iterator.remove();
                this.clearPlayback(position, jukebox);
                continue;
            }
            if (ticks > 0 ? ticks % 20 == 0 : this.world.getTotalWorldTime() % 20L == 0L) {
                this.notifyAllays(position, true);
            }
            if (ticks <= 0) continue;
            jukebox.getTileData().setInteger(REMAINING_TICKS, ticks - 1);
            this.world.markChunkDirty(position, (TileEntity)jukebox);
        }
    }

    private void start(BlockPos position, int itemId) {
        ResourceLocation sound;
        Item item = Item.getItemById((int)itemId);
        if (!(item instanceof ItemRecord) || !this.world.isBlockLoaded(position)) {
            return;
        }
        TileEntity tile = this.world.getTileEntity(position);
        if (!(tile instanceof BlockJukebox.TileEntityJukebox)) {
            return;
        }
        BlockJukebox.TileEntityJukebox jukebox = (BlockJukebox.TileEntityJukebox)tile;
        ItemStack record = jukebox.getRecord();
        if (record.isEmpty() || record.getItem() != item) {
            return;
        }
        try {
            sound = (ResourceLocation)SoundEvent.REGISTRY.getNameForObject(((SoundEvent)RECORD_SOUND.get(item)));
        }
        catch (IllegalAccessException exception) {
            throw new IllegalStateException("Cannot read jukebox record sound", exception);
        }
        String path = sound == null ? "" : sound.getPath();
        String name = path.substring(path.lastIndexOf(46) + 1);
        jukebox.getTileData().setInteger(REMAINING_TICKS, SONG_LENGTHS.getOrDefault(name, -1).intValue());
        this.world.markChunkDirty(position, (TileEntity)jukebox);
        this.playing.put(position.toImmutable(), jukebox);
    }

    private void stop(BlockPos position) {
        BlockJukebox.TileEntityJukebox jukebox = this.playing.remove(position);
        if (jukebox != null) {
            this.clearPlayback(position, jukebox);
        }
    }

    private void clearPlayback(BlockPos position, BlockJukebox.TileEntityJukebox jukebox) {
        jukebox.getTileData().removeTag(REMAINING_TICKS);
        this.world.markChunkDirty(position, (TileEntity)jukebox);
        this.notifyAllays(position, false);
    }

    private void notifyAllays(BlockPos position, boolean active) {
        AxisAlignedBB bounds = new AxisAlignedBB(position).grow(10.0);
        for (EntityAllay allay : this.world.getEntitiesWithinAABB(EntityAllay.class, bounds)) {
            if (!(allay.getDistanceSqToCenter(position) < 100.0)) continue;
            allay.setJukeboxPlaying(position, active);
        }
    }

    public void notifyBlockUpdate(World world, BlockPos position, IBlockState before, IBlockState after, int flags) {
        if (!(before.getBlock() != Blocks.JUKEBOX || after.getBlock() == Blocks.JUKEBOX && ((Boolean)after.getValue((IProperty)BlockJukebox.HAS_RECORD)).booleanValue())) {
            this.stop(position);
        }
    }

    public void notifyLightSet(BlockPos position) {
    }

    public void markBlockRangeForRenderUpdate(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
    }

    public void playSoundToAllNearExcept(EntityPlayer player, SoundEvent sound, SoundCategory category, double positionX, double positionY, double positionZ, float volume, float pitch) {
    }

    public void playRecord(SoundEvent sound, BlockPos position) {
    }

    public void spawnParticle(int particle, boolean ignoreRange, double positionX, double positionY, double positionZ, double speedX, double speedY, double speedZ, int ... parameters) {
    }

    public void spawnParticle(int particle, boolean ignoreRange, boolean minimiseParticleLevel, double positionX, double positionY, double positionZ, double speedX, double speedY, double speedZ, int ... parameters) {
    }

    public void onEntityAdded(Entity entity) {
    }

    public void onEntityRemoved(Entity entity) {
    }

    public void broadcastSound(int sound, BlockPos position, int data) {
    }

    public void playEvent(EntityPlayer player, int type, BlockPos position, int data) {
        if (type != 1010) {
            return;
        }
        if (data == 0) {
            this.stop(position);
        } else {
            this.start(position, data);
        }
    }

    public void sendBlockBreakProgress(int breaker, BlockPos position, int progress) {
    }
}

