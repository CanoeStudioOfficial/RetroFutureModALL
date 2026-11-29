/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.longs.Long2ObjectMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 *  javax.annotation.Nullable
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.util.math.Vec3d
 *  net.minecraft.util.math.Vec3i
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common.vibration;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDVibrations {
    private static final int RADIUS = 16;
    private static final Map<World, Long2ObjectMap<Set<Receiver>>> RECEIVERS = new IdentityHashMap<World, Long2ObjectMap<Set<Receiver>>>();

    private FFDVibrations() {
    }

    public static void track(World world, Receiver receiver) {
        if (world.field_72995_K) {
            return;
        }
        BlockPos pos = receiver.vibrationPosition();
        Long2ObjectMap chunks = RECEIVERS.computeIfAbsent(world, ignored -> new Long2ObjectOpenHashMap());
        ((Set)chunks.computeIfAbsent((Object)ChunkPos.func_77272_a((int)(pos.func_177958_n() >> 4), (int)(pos.func_177952_p() >> 4)), ignored -> Collections.newSetFromMap(new IdentityHashMap()))).add(receiver);
    }

    public static void untrack(World world, Receiver receiver) {
        FFDVibrations.untrack(world, receiver, receiver.vibrationPosition());
    }

    public static void untrack(World world, Receiver receiver, BlockPos registeredPosition) {
        Long2ObjectMap<Set<Receiver>> chunks = RECEIVERS.get(world);
        if (chunks == null) {
            return;
        }
        long key = ChunkPos.func_77272_a((int)(registeredPosition.func_177958_n() >> 4), (int)(registeredPosition.func_177952_p() >> 4));
        Set listeners = (Set)chunks.get(key);
        if (listeners != null && listeners.remove(receiver) && listeners.isEmpty()) {
            chunks.remove(key);
            if (chunks.isEmpty()) {
                RECEIVERS.remove(world);
            }
        }
    }

    @SubscribeEvent
    public static void onWorldUnload(WorldEvent.Unload event) {
        if (!event.getWorld().field_72995_K) {
            RECEIVERS.remove(event.getWorld());
        }
    }

    public static boolean hasReceivers(World world) {
        return !world.field_72995_K && RECEIVERS.containsKey(world);
    }

    public static void emit(World world, Event event, BlockPos pos, @Nullable Entity source, @Nullable IBlockState affectedState) {
        if (FFDVibrations.hasReceivers(world)) {
            FFDVibrations.emit(world, event, FFDVibrations.center(pos), source, affectedState);
        }
    }

    public static void emit(World world, Event event, Vec3d origin, @Nullable Entity source, @Nullable IBlockState affectedState) {
        if (event != Event.RESONATE) {
            FFDVibrations.dispatch(world, event, event.frequency, origin, source, affectedState);
        }
    }

    public static void resonate(World world, BlockPos pos, int frequency, @Nullable Entity source) {
        FFDVibrations.dispatch(world, Event.RESONATE, frequency, FFDVibrations.center(pos), source, null);
    }

    private static void dispatch(World world, Event event, int frequency, Vec3d origin, @Nullable Entity source, @Nullable IBlockState affectedState) {
        if (world.field_72995_K) {
            return;
        }
        Long2ObjectMap<Set<Receiver>> chunks = RECEIVERS.get(world);
        if (chunks == null) {
            return;
        }
        EntityPlayerMP avoiding = null;
        if (source != null && event.ignoreSneaking && source.func_70093_af()) {
            if (!(source instanceof EntityPlayerMP)) {
                return;
            }
            avoiding = (EntityPlayerMP)source;
            if (avoiding.func_175149_v() || !FFDAdvancements.AVOID_VIBRATION.hasListeners(avoiding)) {
                return;
            }
        } else if (FFDVibrations.dampens(affectedState)) {
            return;
        }
        BlockPos originBlock = new BlockPos(origin);
        int minChunkX = originBlock.func_177958_n() - 16 >> 4;
        int minChunkZ = originBlock.func_177952_p() - 16 >> 4;
        int maxChunkX = originBlock.func_177958_n() + 16 >> 4;
        int maxChunkZ = originBlock.func_177952_p() + 16 >> 4;
        long tick = world.func_82737_E();
        for (int chunkX = minChunkX; chunkX <= maxChunkX; ++chunkX) {
            for (int chunkZ = minChunkZ; chunkZ <= maxChunkZ; ++chunkZ) {
                Set receivers = (Set)chunks.get(ChunkPos.func_77272_a((int)chunkX, (int)chunkZ));
                if (receivers == null) continue;
                for (Receiver receiver : receivers) {
                    BlockPos pos = receiver.vibrationPosition();
                    int radius = receiver.vibrationRadius();
                    if (avoiding != null) {
                        if (!(pos.func_177951_i((Vec3i)originBlock) <= (double)(radius * radius)) || !receiver.canTriggerAvoidVibration()) continue;
                        FFDAdvancements.AVOID_VIBRATION.trigger(avoiding);
                        return;
                    }
                    double distance = receiver.vibrationLocation().func_72436_e(origin);
                    if (!(distance <= (double)(radius * radius)) || !receiver.accepts(event, frequency, originBlock, source) || FFDVibrations.occluded((WorldServer)world, originBlock, pos)) continue;
                    receiver.offer(event, frequency, origin, source, (float)Math.sqrt(distance), tick);
                }
            }
        }
    }

    public static Vec3d center(BlockPos pos) {
        return new Vec3d((double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.5, (double)pos.func_177952_p() + 0.5);
    }

    public static boolean dampens(@Nullable IBlockState state) {
        return state != null && (state.func_177230_c() == Blocks.field_150325_L || state.func_177230_c() == Blocks.field_150404_cg);
    }

    private static boolean occluded(WorldServer world, BlockPos origin, BlockPos destination) {
        if (origin.equals((Object)destination)) {
            return false;
        }
        Vec3d center = FFDVibrations.center(origin);
        Vec3d target = FFDVibrations.center(destination);
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (EnumFacing face : EnumFacing.field_82609_l) {
            Vec3d offset = center.func_72441_c((double)face.func_82601_c() * 1.0E-5, (double)face.func_96559_d() * 1.0E-5, (double)face.func_82599_e() * 1.0E-5);
            if (FFDVibrations.tracesWool(world, offset, target, cursor)) continue;
            return false;
        }
        return true;
    }

    private static boolean tracesWool(WorldServer world, Vec3d start, Vec3d end, BlockPos.MutableBlockPos cursor) {
        double nextY;
        double nextX;
        double dx = end.field_72450_a - start.field_72450_a;
        double dy = end.field_72448_b - start.field_72448_b;
        double dz = end.field_72449_c - start.field_72449_c;
        int stepX = Double.compare(dx, 0.0);
        int stepY = Double.compare(dy, 0.0);
        int stepZ = Double.compare(dz, 0.0);
        double strideX = stepX == 0 ? Double.POSITIVE_INFINITY : 1.0 / Math.abs(dx);
        double strideY = stepY == 0 ? Double.POSITIVE_INFINITY : 1.0 / Math.abs(dy);
        double strideZ = stepZ == 0 ? Double.POSITIVE_INFINITY : 1.0 / Math.abs(dz);
        int blockX = MathHelper.func_76128_c((double)start.field_72450_a);
        int blockY = MathHelper.func_76128_c((double)start.field_72448_b);
        int blockZ = MathHelper.func_76128_c((double)start.field_72449_c);
        double d = stepX == 0 ? strideX : (nextX = (stepX > 0 ? (double)(blockX + 1) - start.field_72450_a : start.field_72450_a - (double)blockX) * strideX);
        double d2 = stepY == 0 ? strideY : (nextY = (stepY > 0 ? (double)(blockY + 1) - start.field_72448_b : start.field_72448_b - (double)blockY) * strideY);
        double nextZ = stepZ == 0 ? strideZ : (stepZ > 0 ? (double)(blockZ + 1) - start.field_72449_c : start.field_72449_c - (double)blockZ) * strideZ;
        while (true) {
            cursor.func_181079_c(blockX, blockY, blockZ);
            if (world.func_175668_a((BlockPos)cursor, false) && world.func_180495_p((BlockPos)cursor).func_177230_c() == Blocks.field_150325_L) {
                return true;
            }
            if (nextX > 1.0 && nextY > 1.0 && nextZ > 1.0) {
                return false;
            }
            if (nextX < nextY && nextX < nextZ) {
                blockX += stepX;
                nextX += strideX;
                continue;
            }
            if (nextY < nextZ) {
                blockY += stepY;
                nextY += strideY;
                continue;
            }
            blockZ += stepZ;
            nextZ += strideZ;
        }
    }

    public static interface Receiver {
        public BlockPos vibrationPosition();

        default public Vec3d vibrationLocation() {
            return FFDVibrations.center(this.vibrationPosition());
        }

        public int vibrationRadius();

        default public boolean canTriggerAvoidVibration() {
            return false;
        }

        public boolean accepts(Event var1, int var2, BlockPos var3, @Nullable Entity var4);

        public void offer(Event var1, int var2, Vec3d var3, @Nullable Entity var4, float var5, long var6);
    }

    public static enum Event {
        STEP(1, true),
        SWIM(1, true),
        FLAP(1),
        PROJECTILE_LAND(2),
        HIT_GROUND(2, true),
        SPLASH(2),
        BOUNCE(2),
        ITEM_INTERACT_FINISH(3, true),
        PROJECTILE_SHOOT(3, true),
        INSTRUMENT_PLAY(3),
        ENTITY_ACTION(4),
        ELYTRA_GLIDE(4),
        UNEQUIP(4),
        ENTITY_DISMOUNT(5),
        EQUIP(5),
        ENTITY_INTERACT(6),
        SHEAR(6),
        ENTITY_MOUNT(6),
        ENTITY_DAMAGE(7),
        DRINK(8),
        EAT(8),
        CONTAINER_CLOSE(9),
        BLOCK_CLOSE(9),
        BLOCK_DEACTIVATE(9),
        BLOCK_DETACH(9),
        CONTAINER_OPEN(10),
        BLOCK_OPEN(10),
        BLOCK_ACTIVATE(10),
        BLOCK_ATTACH(10),
        PRIME_FUSE(10),
        NOTE_BLOCK_PLAY(10),
        BLOCK_CHANGE(11),
        BLOCK_DESTROY(12),
        FLUID_PICKUP(12),
        BLOCK_PLACE(13),
        FLUID_PLACE(13),
        ENTITY_PLACE(14),
        LIGHTNING_STRIKE(14),
        TELEPORT(14),
        ENTITY_DIE(15),
        EXPLODE(15),
        RESONATE(0),
        SENSOR_CLICK(0),
        SHRIEK(0);

        private final int frequency;
        private final boolean ignoreSneaking;

        private Event(int frequency) {
            this(frequency, false);
        }

        private Event(int frequency, boolean ignoreSneaking) {
            this.frequency = frequency;
            this.ignoreSneaking = ignoreSneaking;
        }
    }
}

