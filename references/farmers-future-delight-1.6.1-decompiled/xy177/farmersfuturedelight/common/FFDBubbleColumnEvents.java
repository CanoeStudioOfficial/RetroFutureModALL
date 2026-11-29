/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.item.EntityBoat
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.World
 *  net.minecraftforge.event.world.BlockEvent$BreakEvent
 *  net.minecraftforge.event.world.BlockEvent$FluidPlaceBlockEvent
 *  net.minecraftforge.event.world.BlockEvent$NeighborNotifyEvent
 *  net.minecraftforge.event.world.BlockEvent$PlaceEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$Phase
 *  net.minecraftforge.fml.common.gameevent.TickEvent$WorldTickEvent
 */
package xy177.farmersfuturedelight.common;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import xy177.farmersfuturedelight.common.block.BlockBubbleColumn;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDBubbleColumnEvents {
    private static final Map<World, Set<BlockPos>> PENDING = new WeakHashMap<World, Set<BlockPos>>();
    private static final Map<EntityBoat, BoatState> BOATS = new WeakHashMap<EntityBoat, BoatState>();

    private FFDBubbleColumnEvents() {
    }

    @SubscribeEvent
    public static void onNeighborNotify(BlockEvent.NeighborNotifyEvent event) {
        if (event.getWorld().field_72995_K || !FFDBubbleColumnEvents.isRelevantChange(event.getWorld(), event.getPos(), event.getState())) {
            return;
        }
        FFDBubbleColumnEvents.queue(event.getWorld(), event.getPos());
    }

    @SubscribeEvent
    public static void onPlace(BlockEvent.PlaceEvent event) {
        if (!event.getWorld().field_72995_K) {
            FFDBubbleColumnEvents.queue(event.getWorld(), event.getPos());
        }
    }

    @SubscribeEvent
    public static void onBreak(BlockEvent.BreakEvent event) {
        if (!event.getWorld().field_72995_K) {
            FFDBubbleColumnEvents.queue(event.getWorld(), event.getPos());
        }
    }

    @SubscribeEvent
    public static void onFluidPlace(BlockEvent.FluidPlaceBlockEvent event) {
        if (!event.getWorld().field_72995_K) {
            FFDBubbleColumnEvents.queue(event.getWorld(), event.getPos());
            FFDBubbleColumnEvents.queue(event.getWorld(), event.getLiquidPos());
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @SubscribeEvent
    public static void onWorldTick(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        if (!event.world.field_72995_K) {
            Set<BlockPos> pending;
            Map<World, Set<BlockPos>> map = PENDING;
            synchronized (map) {
                pending = PENDING.remove(event.world);
            }
            if (pending != null) {
                for (BlockPos pos : pending) {
                    BlockBubbleColumn.refreshFromChange(event.world, pos);
                }
            }
        }
        FFDBubbleColumnEvents.tickBoats(event.world);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void touchBoat(EntityBoat boat, boolean drag) {
        if (boat == null || !FFDItems.isBlockRegistered(FFDBlocks.BUBBLE_COLUMN)) {
            return;
        }
        Map<EntityBoat, BoatState> map = BOATS;
        synchronized (map) {
            BoatState state = BOATS.get(boat);
            if (state == null) {
                state = new BoatState();
                BOATS.put(boat, state);
            }
            state.touched = true;
            state.drag = drag;
            if (!boat.field_70170_p.field_72995_K && state.ticks == 0) {
                state.ticks = 60;
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static float getBoatBubbleAngle(EntityBoat boat, float partialTicks) {
        Map<EntityBoat, BoatState> map = BOATS;
        synchronized (map) {
            BoatState state = BOATS.get(boat);
            return state == null ? 0.0f : state.anglePrevious + (state.angle - state.anglePrevious) * partialTicks;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void queue(World world, BlockPos pos) {
        if (!FFDItems.isBlockRegistered(FFDBlocks.BUBBLE_COLUMN)) {
            return;
        }
        Map<World, Set<BlockPos>> map = PENDING;
        synchronized (map) {
            PENDING.computeIfAbsent(world, key -> new LinkedHashSet()).add(pos.func_185334_h());
        }
    }

    private static boolean isRelevant(IBlockState state) {
        return state.func_177230_c() == FFDBlocks.BUBBLE_COLUMN || state.func_177230_c() == Blocks.field_150425_aM || state.func_177230_c() == Blocks.field_189877_df || state.func_185904_a() == Material.field_151586_h;
    }

    private static boolean isRelevantChange(World world, BlockPos pos, IBlockState state) {
        return FFDBubbleColumnEvents.isRelevant(state) || FFDBubbleColumnEvents.isRelevant(world.func_180495_p(pos.func_177984_a())) || FFDBubbleColumnEvents.isRelevant(world.func_180495_p(pos.func_177977_b()));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void tickBoats(World world) {
        Map<EntityBoat, BoatState> map = BOATS;
        synchronized (map) {
            Iterator<Map.Entry<EntityBoat, BoatState>> iterator = BOATS.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry<EntityBoat, BoatState> entry = iterator.next();
                EntityBoat boat = entry.getKey();
                BoatState state = entry.getValue();
                if (boat == null || boat.field_70128_L) {
                    iterator.remove();
                    continue;
                }
                if (boat.field_70170_p != world) continue;
                if (world.field_72995_K) {
                    state.anglePrevious = state.angle;
                    state.multiplier = MathHelper.func_76131_a((float)(state.multiplier + (state.touched ? 0.05f : -0.1f)), (float)0.0f, (float)1.0f);
                    state.angle = 10.0f * MathHelper.func_76126_a((float)(0.5f * (float)boat.field_70173_aa)) * state.multiplier;
                    state.touched = false;
                    if (state.multiplier != 0.0f) continue;
                    iterator.remove();
                    continue;
                }
                if (!state.touched) {
                    iterator.remove();
                    continue;
                }
                state.touched = false;
                if (state.ticks > 0) {
                    state.ticks--;
                }
                if (state.ticks != 0) continue;
                FFDBubbleColumnEvents.applyBoatMotion(boat, state.drag);
                iterator.remove();
            }
        }
    }

    private static void applyBoatMotion(EntityBoat boat, boolean drag) {
        if (drag) {
            boat.field_70181_x -= 0.7;
            boat.func_184226_ay();
            return;
        }
        boat.field_70181_x = 0.6;
    }

    private static final class BoatState {
        private int ticks;
        private boolean drag;
        private boolean touched;
        private float multiplier;
        private float angle;
        private float anglePrevious;

        private BoatState() {
        }
    }
}

