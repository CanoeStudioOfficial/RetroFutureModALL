/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockRedstoneWire
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.init.Blocks
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.nbt.NBTTagLong
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Plane
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraftforge.event.entity.player.PlayerInteractEvent$RightClickBlock
 *  net.minecraftforge.event.world.ChunkDataEvent$Load
 *  net.minecraftforge.event.world.ChunkDataEvent$Save
 *  net.minecraftforge.event.world.ChunkEvent$Unload
 *  net.minecraftforge.event.world.ChunkWatchEvent$Watch
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRedstoneWire;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.world.ChunkDataEvent;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.event.world.ChunkWatchEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.FarmerFutureDelight;
import xy177.farmersfuturedelight.common.network.FFDNetwork;
import xy177.farmersfuturedelight.core.FFDRedstoneAccess;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDRedstoneWire {
    private static final String KEY = "FFDRedstoneDots";
    private static final Map<World, Map<Long, Set<Long>>> DOTS = new WeakHashMap<World, Map<Long, Set<Long>>>();

    private FFDRedstoneWire() {
    }

    private static IProperty property(EnumFacing facing) {
        switch (facing) {
            case NORTH: {
                return BlockRedstoneWire.field_176348_a;
            }
            case SOUTH: {
                return BlockRedstoneWire.field_176349_M;
            }
            case WEST: {
                return BlockRedstoneWire.field_176350_N;
            }
        }
        return BlockRedstoneWire.field_176347_b;
    }

    private static Set<Long> dots(World world, int chunkX, int chunkZ) {
        Map<Long, Set<Long>> chunks = DOTS.get(world);
        return chunks == null ? null : chunks.get(ChunkPos.func_77272_a((int)chunkX, (int)chunkZ));
    }

    public static boolean isDot(World world, BlockPos pos) {
        Set<Long> positions = FFDRedstoneWire.dots(world, pos.func_177958_n() >> 4, pos.func_177952_p() >> 4);
        return positions != null && positions.contains(pos.func_177986_g());
    }

    private static boolean connected(IBlockState state, EnumFacing facing) {
        Comparable value;
        IProperty property = FFDRedstoneWire.property(facing);
        return !"none".equals(property.func_177702_a(value = state.func_177229_b(property)));
    }

    private static boolean isolated(IBlockState state) {
        for (EnumFacing facing : EnumFacing.Plane.HORIZONTAL) {
            if (!FFDRedstoneWire.connected(state, facing)) continue;
            return false;
        }
        return true;
    }

    private static Comparable side(IProperty property) {
        for (Object value : property.func_177700_c()) {
            Comparable comparable = (Comparable)value;
            if (!"side".equals(property.func_177702_a(comparable))) continue;
            return comparable;
        }
        return null;
    }

    private static IBlockState raw(IBlockState state, IBlockAccess world, BlockPos pos) {
        return ((FFDRedstoneAccess)Blocks.field_150488_af).ffd$getWireState(state, world, pos);
    }

    public static IBlockState actual(IBlockState state, IBlockAccess world, BlockPos pos) {
        boolean eastWest;
        boolean dot;
        boolean empty = FFDRedstoneWire.isolated(state);
        boolean bl = dot = world instanceof World ? FFDRedstoneWire.isDot((World)world, pos) : FarmerFutureDelight.proxy.isRedstoneDot(pos);
        if (empty && dot) {
            return state;
        }
        boolean northSouth = FFDRedstoneWire.connected(state, EnumFacing.NORTH) || FFDRedstoneWire.connected(state, EnumFacing.SOUTH);
        boolean bl2 = eastWest = FFDRedstoneWire.connected(state, EnumFacing.EAST) || FFDRedstoneWire.connected(state, EnumFacing.WEST);
        if (!eastWest) {
            if (!FFDRedstoneWire.connected(state, EnumFacing.NORTH)) {
                state = state.func_177226_a((IProperty)BlockRedstoneWire.field_176348_a, FFDRedstoneWire.side((IProperty)BlockRedstoneWire.field_176348_a));
            }
            if (!FFDRedstoneWire.connected(state, EnumFacing.SOUTH)) {
                state = state.func_177226_a((IProperty)BlockRedstoneWire.field_176349_M, FFDRedstoneWire.side((IProperty)BlockRedstoneWire.field_176349_M));
            }
        }
        if (!northSouth) {
            if (!FFDRedstoneWire.connected(state, EnumFacing.EAST)) {
                state = state.func_177226_a((IProperty)BlockRedstoneWire.field_176347_b, FFDRedstoneWire.side((IProperty)BlockRedstoneWire.field_176347_b));
            }
            if (!FFDRedstoneWire.connected(state, EnumFacing.WEST)) {
                state = state.func_177226_a((IProperty)BlockRedstoneWire.field_176350_N, FFDRedstoneWire.side((IProperty)BlockRedstoneWire.field_176350_N));
            }
        }
        return state;
    }

    public static int power(BlockRedstoneWire wire, IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side) {
        if (!wire.func_149744_f(state) || side == EnumFacing.DOWN) {
            return 0;
        }
        int power = (Integer)state.func_177229_b((IProperty)BlockRedstoneWire.field_176351_O);
        if (power == 0 || side == EnumFacing.UP) {
            return power;
        }
        IBlockState connectionState = FFDRedstoneWire.actual(FFDRedstoneWire.raw(state, world, pos), world, pos);
        return FFDRedstoneWire.connected(connectionState, side.func_176734_d()) ? power : 0;
    }

    private static void setDot(World world, BlockPos pos, boolean dot) {
        boolean changed;
        Map chunks = DOTS.computeIfAbsent(world, ignored -> new HashMap());
        long chunk = ChunkPos.func_77272_a((int)(pos.func_177958_n() >> 4), (int)(pos.func_177952_p() >> 4));
        Set positions = chunks.computeIfAbsent(chunk, ignored -> new HashSet());
        boolean bl = changed = dot ? positions.add(pos.func_177986_g()) : positions.remove(pos.func_177986_g());
        if (positions.isEmpty()) {
            chunks.remove(chunk);
        }
        if (!changed) {
            return;
        }
        world.func_175646_b(pos, null);
        if (world instanceof WorldServer) {
            for (EntityPlayerMP player : ((WorldServer)world).func_73046_m().func_184103_al().func_181057_v()) {
                if (player.field_70170_p != world || !((WorldServer)world).func_184164_w().func_72694_a(player, pos.func_177958_n() >> 4, pos.func_177952_p() >> 4)) continue;
                FFDNetwork.sendRedstoneDots(player, pos.func_177958_n() >> 4, pos.func_177952_p() >> 4, FFDRedstoneWire.snapshot(world, pos.func_177958_n() >> 4, pos.func_177952_p() >> 4));
            }
        }
        world.func_175704_b(pos, pos);
    }

    public static void changed(World world, BlockPos pos) {
        IBlockState state;
        if (!(world.field_72995_K || !FFDRedstoneWire.isDot(world, pos) || (state = world.func_180495_p(pos)).func_177230_c() == Blocks.field_150488_af && FFDRedstoneWire.isolated(FFDRedstoneWire.raw(state, (IBlockAccess)world, pos)))) {
            FFDRedstoneWire.setDot(world, pos, false);
        }
    }

    public static void removed(World world, BlockPos pos) {
        if (!world.field_72995_K) {
            FFDRedstoneWire.setDot(world, pos, false);
        }
    }

    @SubscribeEvent
    public static void interact(PlayerInteractEvent.RightClickBlock event) {
        IBlockState state = event.getWorld().func_180495_p(event.getPos());
        if (event.getEntityPlayer().func_70093_af() || !event.getEntityPlayer().field_71075_bZ.field_75099_e || state.func_177230_c() != Blocks.field_150488_af || !FFDRedstoneWire.isolated(FFDRedstoneWire.raw(state, (IBlockAccess)event.getWorld(), event.getPos()))) {
            return;
        }
        if (!event.getWorld().field_72995_K) {
            FFDRedstoneWire.setDot(event.getWorld(), event.getPos(), !FFDRedstoneWire.isDot(event.getWorld(), event.getPos()));
            for (EnumFacing facing : EnumFacing.values()) {
                BlockPos neighbor = event.getPos().func_177972_a(facing);
                event.getWorld().func_175685_c(neighbor, (Block)Blocks.field_150488_af, false);
            }
            event.getWorld().func_175685_c(event.getPos(), (Block)Blocks.field_150488_af, false);
        }
        event.setCanceled(true);
        event.setCancellationResult(EnumActionResult.SUCCESS);
    }

    public static long[] snapshot(World world, int chunkX, int chunkZ) {
        Set<Long> positions = FFDRedstoneWire.dots(world, chunkX, chunkZ);
        return positions == null ? new long[]{} : positions.stream().mapToLong(Long::longValue).toArray();
    }

    public static void apply(World world, int chunkX, int chunkZ, long[] positions) {
        Map chunks = DOTS.computeIfAbsent(world, ignored -> new HashMap());
        long chunk = ChunkPos.func_77272_a((int)chunkX, (int)chunkZ);
        HashSet<Long> values = new HashSet<Long>();
        for (long value : positions) {
            BlockPos pos = BlockPos.func_177969_a((long)value);
            if (pos.func_177958_n() >> 4 != chunkX || pos.func_177952_p() >> 4 != chunkZ) continue;
            values.add(value);
        }
        if (values.isEmpty()) {
            chunks.remove(chunk);
        } else {
            chunks.put(chunk, values);
        }
        if (world.field_72995_K) {
            world.func_175704_b(new BlockPos(chunkX * 16, -64, chunkZ * 16), new BlockPos(chunkX * 16 + 15, 319, chunkZ * 16 + 15));
        }
    }

    @SubscribeEvent
    public static void load(ChunkDataEvent.Load event) {
        NBTTagList list = event.getData().func_150295_c(KEY, 4);
        long[] positions = new long[list.func_74745_c()];
        for (int index = 0; index < positions.length; ++index) {
            positions[index] = ((NBTTagLong)list.func_179238_g(index)).func_150291_c();
        }
        FFDRedstoneWire.apply(event.getWorld(), event.getChunk().field_76635_g, event.getChunk().field_76647_h, positions);
    }

    @SubscribeEvent
    public static void save(ChunkDataEvent.Save event) {
        NBTTagList list = new NBTTagList();
        for (long pos : FFDRedstoneWire.snapshot(event.getWorld(), event.getChunk().field_76635_g, event.getChunk().field_76647_h)) {
            list.func_74742_a((NBTBase)new NBTTagLong(pos));
        }
        event.getData().func_74782_a(KEY, (NBTBase)list);
    }

    @SubscribeEvent
    public static void watch(ChunkWatchEvent.Watch event) {
        FFDNetwork.sendRedstoneDots(event.getPlayer(), event.getChunk().field_77276_a, event.getChunk().field_77275_b, FFDRedstoneWire.snapshot(event.getPlayer().field_70170_p, event.getChunk().field_77276_a, event.getChunk().field_77275_b));
    }

    @SubscribeEvent
    public static void unload(ChunkEvent.Unload event) {
        if (!event.getWorld().field_72995_K) {
            return;
        }
        Map<Long, Set<Long>> chunks = DOTS.get(event.getWorld());
        if (chunks != null) {
            chunks.remove(ChunkPos.func_77272_a((int)event.getChunk().field_76635_g, (int)event.getChunk().field_76647_h));
        }
    }

    @SubscribeEvent
    public static void unload(WorldEvent.Unload event) {
        DOTS.remove(event.getWorld());
    }
}

