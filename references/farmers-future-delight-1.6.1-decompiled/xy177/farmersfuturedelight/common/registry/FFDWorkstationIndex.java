/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.ChunkPos
 *  net.minecraft.world.IWorldEventListener
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.chunk.BlockStateContainer
 *  net.minecraft.world.chunk.BlockStatePaletteRegistry
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.chunk.IBlockStatePalette
 *  net.minecraft.world.chunk.storage.ExtendedBlockStorage
 *  net.minecraftforge.event.world.ChunkEvent$Unload
 *  net.minecraftforge.event.world.WorldEvent$Unload
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 */
package xy177.farmersfuturedelight.common.registry;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.IWorldEventListener;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.BlockStateContainer;
import net.minecraft.world.chunk.BlockStatePaletteRegistry;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IBlockStatePalette;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import xy177.farmersfuturedelight.common.registry.FFDProfessionWorkstations;

@Mod.EventBusSubscriber(modid="farmers_future_delight")
public final class FFDWorkstationIndex
implements IWorldEventListener {
    private static final Map<WorldServer, FFDWorkstationIndex> WORLDS = new WeakHashMap<WorldServer, FFDWorkstationIndex>();
    private static final Field PALETTE = ObfuscationReflectionHelper.findField(BlockStateContainer.class, (String)"field_186022_c");
    private final Map<Long, Set<BlockPos>> chunks = new HashMap<Long, Set<BlockPos>>();
    private static final Map<IBlockState, Boolean> MAPPED_STATES = new HashMap<IBlockState, Boolean>();

    private FFDWorkstationIndex() {
    }

    public static Set<BlockPos> getWorkstations(WorldServer world, Chunk chunk) {
        if (!chunk.func_150802_k()) {
            return FFDWorkstationIndex.scan(chunk);
        }
        FFDWorkstationIndex index = WORLDS.get(world);
        if (index == null) {
            index = new FFDWorkstationIndex();
            WORLDS.put(world, index);
            world.func_72954_a((IWorldEventListener)index);
        }
        return index.chunks.computeIfAbsent(ChunkPos.func_77272_a((int)chunk.field_76635_g, (int)chunk.field_76647_h), ignored -> FFDWorkstationIndex.scan(chunk));
    }

    private static Set<BlockPos> scan(Chunk chunk) {
        HashSet<BlockPos> positions = new HashSet<BlockPos>();
        for (ExtendedBlockStorage section : chunk.func_76587_i()) {
            if (section == null || section.func_76663_a() || !FFDWorkstationIndex.mayContainWorkstations(section.func_186049_g())) continue;
            for (int localY = 0; localY < 16; ++localY) {
                for (int localZ = 0; localZ < 16; ++localZ) {
                    for (int localX = 0; localX < 16; ++localX) {
                        if (!FFDWorkstationIndex.isWorkstation(section.func_177485_a(localX, localY, localZ))) continue;
                        positions.add(new BlockPos(chunk.field_76635_g * 16 + localX, section.func_76662_d() + localY, chunk.field_76647_h * 16 + localZ));
                    }
                }
            }
        }
        return positions;
    }

    private static boolean mayContainWorkstations(BlockStateContainer states) {
        try {
            IBlockStatePalette palette = (IBlockStatePalette)PALETTE.get(states);
            if (palette instanceof BlockStatePaletteRegistry) {
                return true;
            }
            for (int index = 0; index < 256; ++index) {
                IBlockState state = palette.func_186039_a(index);
                if (state == null) {
                    return false;
                }
                if (!FFDWorkstationIndex.isWorkstation(state)) continue;
                return true;
            }
            return false;
        }
        catch (IllegalAccessException exception) {
            throw new IllegalStateException("Cannot inspect workstation section palette", exception);
        }
    }

    private static boolean isWorkstation(IBlockState state) {
        return MAPPED_STATES.computeIfAbsent(state, candidate -> !FFDProfessionWorkstations.findMappings(candidate).isEmpty());
    }

    public void func_184376_a(World world, BlockPos position, IBlockState before, IBlockState after, int flags) {
        Set<BlockPos> positions = this.chunks.get(ChunkPos.func_77272_a((int)(position.func_177958_n() >> 4), (int)(position.func_177952_p() >> 4)));
        if (positions == null) {
            return;
        }
        if (FFDWorkstationIndex.isWorkstation(before)) {
            positions.remove(position);
        }
        if (FFDWorkstationIndex.isWorkstation(after)) {
            positions.add(position.func_185334_h());
        }
    }

    @SubscribeEvent
    public static void onChunkUnload(ChunkEvent.Unload event) {
        FFDWorkstationIndex index = WORLDS.get(event.getWorld());
        if (index != null) {
            index.chunks.remove(ChunkPos.func_77272_a((int)event.getChunk().field_76635_g, (int)event.getChunk().field_76647_h));
        }
    }

    @SubscribeEvent
    public static void onWorldUnload(WorldEvent.Unload event) {
        FFDWorkstationIndex index = WORLDS.remove(event.getWorld());
        if (index != null) {
            event.getWorld().func_72848_b((IWorldEventListener)index);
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
    }

    public void func_180441_b(int breaker, BlockPos position, int progress) {
    }
}

