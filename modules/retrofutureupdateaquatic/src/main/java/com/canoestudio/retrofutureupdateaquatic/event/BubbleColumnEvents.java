package com.canoestudio.retrofutureupdateaquatic.event;

import com.canoestudio.retrofutureupdateaquatic.RetroFutureUpdateAquatic;
import com.canoestudio.retrofutureupdateaquatic.block.BlockBubbleColumn;
import com.canoestudio.retrofutureupdateaquatic.block.ModBlocks;
import com.canoestudio.retrofuturemccore.api.fluid.FluidloggedSupport;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

/** Keeps bubble columns synchronized when 1.12 water blocks change. */
@Mod.EventBusSubscriber(modid = RetroFutureUpdateAquatic.ID)
public final class BubbleColumnEvents {

    private static final Map<World, Set<BlockPos>> PENDING = new WeakHashMap<World, Set<BlockPos>>();
    private static final Map<EntityBoat, BoatState> BOATS = new WeakHashMap<EntityBoat, BoatState>();

    private BubbleColumnEvents() {
    }

    @SubscribeEvent
    public static void onNeighborNotify(BlockEvent.NeighborNotifyEvent event) {
        if (!event.getWorld().isRemote && isRelevant(event.getState(), event.getWorld(), event.getPos())) {
            queue(event.getWorld(), event.getPos());
        }
    }

    @SubscribeEvent
    public static void onPlace(BlockEvent.PlaceEvent event) {
        if (!event.getWorld().isRemote) {
            queue(event.getWorld(), event.getPos());
        }
    }

    @SubscribeEvent
    public static void onBreak(BlockEvent.BreakEvent event) {
        if (!event.getWorld().isRemote) {
            queue(event.getWorld(), event.getPos());
        }
    }

    @SubscribeEvent
    public static void onFluidPlace(BlockEvent.FluidPlaceBlockEvent event) {
        if (!event.getWorld().isRemote) {
            queue(event.getWorld(), event.getPos());
            queue(event.getWorld(), event.getLiquidPos());
        }
    }

    @SubscribeEvent
    public static void onWorldTick(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        if (!event.world.isRemote) {
            Set<BlockPos> pending;
            synchronized (PENDING) {
                pending = PENDING.remove(event.world);
            }
            if (pending != null) {
                for (BlockPos pos : pending) {
                    BlockBubbleColumn.refreshFromChange(event.world, pos);
                }
            }
        }
        applyColumnMotion(event.world);
        tickBoats(event.world);
    }

    public static void touchBoat(EntityBoat boat, boolean drag) {
        synchronized (BOATS) {
            BoatState state = BOATS.get(boat);
            if (state == null) {
                state = new BoatState();
                BOATS.put(boat, state);
            }
            state.touched = true;
            state.drag = drag;
            if (!boat.world.isRemote && state.ticks == 0) {
                state.ticks = 60;
            }
        }
    }

    private static void queue(World world, BlockPos pos) {
        if (pos == null) {
            return;
        }
        synchronized (PENDING) {
            Set<BlockPos> positions = PENDING.get(world);
            if (positions == null) {
                positions = new LinkedHashSet<BlockPos>();
                PENDING.put(world, positions);
            }
            positions.add(pos.toImmutable());
        }
    }

    private static boolean isRelevant(IBlockState state, World world, BlockPos pos) {
        return state.getBlock() == ModBlocks.BUBBLE_COLUMN
            || state.getBlock() == net.minecraft.init.Blocks.SOUL_SAND
            || state.getBlock() == net.minecraft.init.Blocks.MAGMA
            || state.getMaterial() == Material.WATER
            || world.getBlockState(pos.up()).getBlock() == ModBlocks.BUBBLE_COLUMN
            || world.getBlockState(pos.down()).getBlock() == ModBlocks.BUBBLE_COLUMN;
    }

    private static void tickBoats(World world) {
        synchronized (BOATS) {
            Iterator<Map.Entry<EntityBoat, BoatState>> iterator = BOATS.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry<EntityBoat, BoatState> entry = iterator.next();
                EntityBoat boat = entry.getKey();
                BoatState state = entry.getValue();
                if (boat == null || boat.isDead || boat.world != world) {
                    iterator.remove();
                    continue;
                }
                if (!state.touched) {
                    iterator.remove();
                    continue;
                }
                state.touched = false;
                if (world.isRemote) {
                    iterator.remove();
                    continue;
                }
                if (state.ticks > 0) {
                    state.ticks--;
                }
                if (state.ticks == 0) {
                    if (state.drag) {
                        boat.motionY -= 0.7D;
                        boat.removePassengers();
                    } else {
                        boat.motionY = 0.6D;
                    }
                    iterator.remove();
                }
            }
        }
    }

    private static void applyColumnMotion(World world) {
        for (Entity entity : world.loadedEntityList) {
            if (entity.isDead) {
                continue;
            }
            AxisAlignedBB bounds = entity.getEntityBoundingBox();
            int minX = MathHelper.floor(bounds.minX);
            int maxX = MathHelper.floor(bounds.maxX + 0.999D);
            int minY = MathHelper.floor(bounds.minY);
            int maxY = MathHelper.floor(bounds.maxY + 0.999D);
            int minZ = MathHelper.floor(bounds.minZ);
            int maxZ = MathHelper.floor(bounds.maxZ + 0.999D);
            boolean applied = false;
            for (int x = minX; x <= maxX && !applied; x++) {
                for (int y = minY; y <= maxY && !applied; y++) {
                    for (int z = minZ; z <= maxZ; z++) {
                        BlockPos pos = new BlockPos(x, y, z);
                        IBlockState state = world.getBlockState(pos);
                        if (state.getBlock() == ModBlocks.BUBBLE_COLUMN) {
                            ((BlockBubbleColumn) state.getBlock()).applyEntityMotion(world, pos, state, entity);
                            applied = true;
                            break;
                        }
                    }
                }
            }
        }
    }

    private static final class BoatState {
        private int ticks;
        private boolean drag;
        private boolean touched;
    }
}
