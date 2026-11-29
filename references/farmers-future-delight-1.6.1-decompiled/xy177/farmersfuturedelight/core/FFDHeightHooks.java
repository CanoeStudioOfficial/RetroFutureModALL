/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.BlockPistonBase
 *  net.minecraft.block.material.EnumPushReaction
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.command.CommandBase
 *  net.minecraft.command.ICommandSender
 *  net.minecraft.command.NumberInvalidException
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.nbt.NBTBase
 *  net.minecraft.nbt.NBTTagCompound
 *  net.minecraft.nbt.NBTTagList
 *  net.minecraft.network.Packet
 *  net.minecraft.network.play.server.SPacketChunkData
 *  net.minecraft.server.management.PlayerChunkMapEntry
 *  net.minecraft.util.ClassInheritanceMultiMap
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Plane
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.util.math.MathHelper
 *  net.minecraft.world.EnumSkyBlock
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.NextTickListEntry
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 *  net.minecraft.world.WorldType
 *  net.minecraft.world.biome.Biome
 *  net.minecraft.world.chunk.Chunk
 *  net.minecraft.world.chunk.IChunkProvider
 *  net.minecraft.world.chunk.storage.ExtendedBlockStorage
 *  net.minecraft.world.gen.ChunkGeneratorDebug
 *  net.minecraft.world.gen.IChunkGenerator
 *  net.minecraft.world.gen.structure.StructureBoundingBox
 *  net.minecraft.world.gen.structure.StructureStart
 *  net.minecraftforge.common.config.Configuration
 *  net.minecraftforge.common.config.Property
 *  net.minecraftforge.fml.common.registry.GameRegistry
 */
package xy177.farmersfuturedelight.core;

import com.google.common.base.Predicate;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockPistonBase;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.NumberInvalidException;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketChunkData;
import net.minecraft.server.management.PlayerChunkMapEntry;
import net.minecraft.util.ClassInheritanceMultiMap;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.NextTickListEntry;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.world.gen.ChunkGeneratorDebug;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureStart;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.config.Property;
import net.minecraftforge.fml.common.registry.GameRegistry;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.world.deep.DeepCaves;
import xy177.farmersfuturedelight.common.world.modern.ModernChunkLighting;
import xy177.farmersfuturedelight.common.world.modern.ModernGenerationLifecycle;
import xy177.farmersfuturedelight.common.world.modern.ModernLightAccess;
import xy177.farmersfuturedelight.common.world.nether.NetherChunkLighting;
import xy177.farmersfuturedelight.common.world.nether.NetherGeneration;
import xy177.farmersfuturedelight.core.FFDCoreCompat;

public final class FFDHeightHooks {
    public static final String WORLD_TYPE_NAME = "ffd_cac";
    public static final int MIN_Y = -64;
    public static final int MAX_Y_EXCLUSIVE = 320;
    public static final int LEGACY_SECTION_COUNT = 16;
    public static final int EXTENDED_SECTION_COUNT = 24;
    public static final int FULL_SECTION_MASK = 0xFFFFFF;
    private static final int WORLDGEN_HEIGHT_NORMAL = 0;
    private static final int WORLDGEN_HEIGHT_LEGACY = 1;
    private static final int WORLDGEN_HEIGHT_EXTENDED = 2;
    private static final ThreadLocal<Integer> WORLDGEN_HEIGHT_SCOPE = new ThreadLocal();
    private static final ThreadLocal<ArrayDeque<Integer>> COMPAT_WORLDGEN_HEIGHT_SCOPES = new ThreadLocal();
    private static volatile World voxelMapWorld;
    private static final String WATER_LIGHTING_TAG = "FFDWaterLightingVersion";
    private static final int WATER_LIGHTING_VERSION = 3;
    private static final Set<Chunk> PENDING_WATER_RELIGHT;
    private static final Map<Chunk, Integer> PENDING_WATER_LIGHT_SYNC;

    private FFDHeightHooks() {
    }

    public static boolean isExtended(World world) {
        if (!FFDHeightHooks.isOverworld(world) || world.func_72912_H() == null) {
            return false;
        }
        WorldType type = world.func_72912_H().func_76067_t();
        return FFDHeightHooks.isExtended(type);
    }

    public static boolean isExtended(WorldType type) {
        return type != null && WORLD_TYPE_NAME.equals(type.func_77127_a());
    }

    private static boolean isOverworld(World world) {
        return world != null && world.field_73011_w != null && world.field_73011_w.getDimension() == 0;
    }

    private static boolean hasExtendedWorldType(World world) {
        if (world == null || world.func_72912_H() == null) {
            return false;
        }
        return FFDHeightHooks.isExtended(world.func_72912_H().func_76067_t());
    }

    private static boolean usesDepthsUpdateHeight(World world) {
        return FFDCoreCompat.isDepthsUpdateHeightCorePresent() && world != null && world.field_73011_w != null && world.field_73011_w.getDimension() == 0;
    }

    private static boolean usesExtendedHeight(World world) {
        return FFDHeightHooks.isOverworld(world) && (FFDCoreCompat.isCaveBiomesApiPresent() || FFDHeightHooks.usesDepthsUpdateHeight(world) || FFDHeightHooks.isExtended(world));
    }

    public static int sectionCount(World world) {
        return FFDHeightHooks.usesExtendedHeight(world) ? 24 : 16;
    }

    public static int minY(World world) {
        return FFDHeightHooks.usesExtendedHeight(world) && !FFDHeightHooks.usesLegacyWorldgenHeight() ? -64 : 0;
    }

    public static int minY(Chunk chunk) {
        return FFDHeightHooks.minY(chunk.func_177412_p());
    }

    public static int minY(Entity entity) {
        return entity == null ? 0 : FFDHeightHooks.minY(entity.field_70170_p);
    }

    public static int pathableY(double y, Entity entity) {
        return FFDHeightHooks.minY(entity) < 0 ? MathHelper.func_76128_c((double)y) : (int)y;
    }

    public static int batFlightMinTargetY(Entity entity) {
        return FFDHeightHooks.minY(entity) + 1;
    }

    public static int deadlyWorldFloorMinY(World world) {
        return FFDHeightHooks.minY(world) + 5;
    }

    public static void beginCompatStructure(StructureStart start, World world, StructureBoundingBox box) {
        boolean extended;
        String className = start == null ? "" : start.getClass().getName();
        boolean yungMineshaft = className.startsWith("com.yungnickyoung.minecraft.bettermineshafts.");
        boolean deeperDepths = className.equals("com.deeperdepths.common.world.chambers.WorldGenTrialChambers$Start") || className.equals("com.deeperdepths.common.world.ancient_cities.WorldGenAncientCities$Start");
        boolean villageNames = className.equals("astrotibs.villagenames.village.MapGenVillageVN$Start");
        boolean bl = extended = FFDHeightHooks.isExtended(world) && (yungMineshaft || deeperDepths || villageNames);
        if (extended && (yungMineshaft || deeperDepths) && box.field_78895_b > -64) {
            box.field_78895_b = -64;
        }
        FFDHeightHooks.beginCompatExtendedWorldgen(extended);
    }

    public static void beginIceAndFireWorldgen(World world) {
        FFDHeightHooks.beginCompatExtendedWorldgen(FFDHeightHooks.isExtended(world));
    }

    public static void beginDeeperDepthsStructure(World world) {
        FFDHeightHooks.beginCompatExtendedWorldgen(FFDHeightHooks.isExtended(world));
    }

    public static void beginDeadlyWorldGeneration(World world) {
        FFDHeightHooks.beginCompatExtendedWorldgen(FFDHeightHooks.isExtended(world));
    }

    public static void beginTaigaEezoWorldgen(IBlockState replacementBlock, World world) {
        FFDHeightHooks.beginCompatExtendedWorldgen(FFDHeightHooks.isTaigaEezo(replacementBlock) && FFDHeightHooks.isExtended(world));
    }

    public static int adjustTaigaEezoMinY(int original, IBlockState replacementBlock, World world) {
        return FFDHeightHooks.isTaigaEezo(replacementBlock) && FFDHeightHooks.isExtended(world) ? -64 : original;
    }

    public static int adjustTaigaEezoMaxY(int original, IBlockState replacementBlock, World world) {
        return FFDHeightHooks.isTaigaEezo(replacementBlock) && FFDHeightHooks.isExtended(world) ? -64 + original : original;
    }

    private static boolean isTaigaEezo(IBlockState state) {
        if (state == null || state.func_177230_c() == null) {
            return false;
        }
        ResourceLocation id = state.func_177230_c().getRegistryName();
        return id != null && "taiga".equals(id.func_110624_b()) && "eezo_ore".equals(id.func_110623_a());
    }

    public static void endExtendedWorldgenHeight() {
        ArrayDeque<Integer> scopes = COMPAT_WORLDGEN_HEIGHT_SCOPES.get();
        if (scopes == null || scopes.isEmpty()) {
            return;
        }
        int previousMode = scopes.removeLast();
        if (scopes.isEmpty()) {
            COMPAT_WORLDGEN_HEIGHT_SCOPES.remove();
        }
        if (previousMode == 0) {
            WORLDGEN_HEIGHT_SCOPE.remove();
        } else {
            WORLDGEN_HEIGHT_SCOPE.set(previousMode);
        }
    }

    private static void beginCompatExtendedWorldgen(boolean extended) {
        Integer previous;
        ArrayDeque<Integer> scopes = COMPAT_WORLDGEN_HEIGHT_SCOPES.get();
        if (scopes == null) {
            scopes = new ArrayDeque();
            COMPAT_WORLDGEN_HEIGHT_SCOPES.set(scopes);
        }
        scopes.addLast((previous = WORLDGEN_HEIGHT_SCOPE.get()) == null ? 0 : previous);
        if (extended) {
            WORLDGEN_HEIGHT_SCOPE.set(2);
        }
    }

    public static Property deadlyWorldHeightProperty(Configuration configuration, String category, String key, int defaultValue, String comment, int min, int max) {
        if (key != null && (key.endsWith("height_min") || key.endsWith("height_max"))) {
            min = Integer.MIN_VALUE;
        }
        return configuration.get(category, key, defaultValue, comment, min, max);
    }

    public static double corpseMinY(Entity entity) {
        return FFDHeightHooks.minY(entity);
    }

    public static int maxYExclusive(World world) {
        if (DeepCaves.isDeepCaves(world)) {
            return 129;
        }
        return FFDHeightHooks.usesExtendedHeight(world) && !FFDHeightHooks.usesLegacyWorldgenHeight() ? 320 : 256;
    }

    public static int maxYExclusive(Chunk chunk) {
        return FFDHeightHooks.maxYExclusive(chunk.func_177412_p());
    }

    public static int playerBuildLimit(World world) {
        return FFDHeightHooks.maxYExclusive(world);
    }

    public static int adjustProviderHeight(int originalHeight, World world) {
        return FFDHeightHooks.usesExtendedHeight(world) && !FFDHeightHooks.usesLegacyWorldgenHeight() ? 320 : originalHeight;
    }

    public static int netherApiGenerationHeight(World world) {
        return world.field_73011_w.getActualHeight();
    }

    public static int hbmBedrockY(World world, int relativeY) {
        return FFDHeightHooks.isExtended(world) ? -64 + relativeY : relativeY;
    }

    public static int portalSearchHeight(World world) {
        if (world != null && world.field_73011_w != null && world.field_73011_w.getDimension() == -1 && FFDHeightHooks.hasExtendedWorldType(world)) {
            return 128;
        }
        return world == null ? 256 : world.func_72940_L();
    }

    public static WorldgenHeightScope enterLegacyWorldgenHeight() {
        return new WorldgenHeightScope(1);
    }

    public static WorldgenHeightScope enterExtendedWorldgenHeight() {
        return new WorldgenHeightScope(2);
    }

    public static void generateLegacyWorld(int chunkX, int chunkZ, World world, IChunkGenerator chunkGenerator, IChunkProvider chunkProvider) {
        try (WorldgenHeightScope ignored = FFDHeightHooks.enterLegacyWorldgenHeight();){
            GameRegistry.generateWorld((int)chunkX, (int)chunkZ, (World)world, (IChunkGenerator)chunkGenerator, (IChunkProvider)chunkProvider);
        }
    }

    private static boolean usesLegacyWorldgenHeight() {
        Integer mode = WORLDGEN_HEIGHT_SCOPE.get();
        return mode != null && mode == 1;
    }

    public static double outOfWorldThreshold(double originalThreshold, Entity entity) {
        return FFDHeightHooks.usesExtendedHeight(entity.field_70170_p) ? (double)FFDHeightHooks.minY(entity.field_70170_p) - 64.0 : originalThreshold;
    }

    public static int adjustVoidTriggerY(Entity entity, int originalTriggerY) {
        if (entity == null || !FFDHeightHooks.isExtended(entity.field_70170_p)) {
            return originalTriggerY;
        }
        return originalTriggerY + FFDHeightHooks.minY(entity.field_70170_p);
    }

    public static int fallingBlockMinY(Entity entity) {
        return FFDHeightHooks.minY(entity.field_70170_p) + 1;
    }

    public static int fallingBlockMaxY(Entity entity) {
        return FFDHeightHooks.maxYExclusive(entity.field_70170_p);
    }

    public static boolean canPush(IBlockState blockState, World world, BlockPos pos, EnumFacing facing, boolean destroyBlocks, EnumFacing pistonFacing) {
        if (blockState == null || world == null || pos == null || facing == null || pistonFacing == null) {
            return false;
        }
        Block block = blockState.func_177230_c();
        if (block == Blocks.field_150343_Z || !world.func_175723_af().func_177746_a(pos)) {
            return false;
        }
        int minY = FFDHeightHooks.minY(world);
        int maxY = FFDHeightHooks.maxYExclusive(world) - 1;
        if (pos.func_177956_o() < minY || facing == EnumFacing.DOWN && pos.func_177956_o() == minY) {
            return false;
        }
        if (pos.func_177956_o() > maxY || facing == EnumFacing.UP && pos.func_177956_o() == maxY) {
            return false;
        }
        if (block != Blocks.field_150331_J && block != Blocks.field_150320_F) {
            if (blockState.func_185887_b(world, pos) == -1.0f) {
                return false;
            }
            EnumPushReaction reaction = blockState.func_185905_o();
            switch (reaction) {
                case BLOCK: {
                    return false;
                }
                case DESTROY: {
                    return destroyBlocks;
                }
                case PUSH_ONLY: {
                    return facing == pistonFacing;
                }
            }
        } else if (Boolean.TRUE.equals(blockState.func_177229_b((IProperty)BlockPistonBase.field_176320_b))) {
            return false;
        }
        return !block.hasTileEntity(blockState);
    }

    public static double playerSpawnCeiling(Entity entity) {
        return (double)FFDHeightHooks.maxYExclusive(entity.field_70170_p) - 1.0;
    }

    public static double playerTransferCeiling(Entity entity) {
        return FFDHeightHooks.maxYExclusive(entity.field_70170_p);
    }

    public static void prepareEntityToSpawn(Entity entity) {
        if (entity.field_70170_p == null) {
            return;
        }
        while (entity.field_70163_u > (double)FFDHeightHooks.minY(entity.field_70170_p) && entity.field_70163_u < (double)FFDHeightHooks.maxYExclusive(entity.field_70170_p)) {
            entity.func_70107_b(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v);
            if (entity.field_70170_p.func_184144_a(entity, entity.func_174813_aQ()).isEmpty()) break;
            entity.field_70163_u += 1.0;
        }
        entity.field_70159_w = 0.0;
        entity.field_70181_x = 0.0;
        entity.field_70179_y = 0.0;
        entity.field_70125_A = 0.0f;
    }

    public static boolean isOutsideBuildHeight(WorldType type, BlockPos pos) {
        int y = pos.func_177956_o();
        return FFDHeightHooks.isExtended(type) ? y < -64 || y >= 320 : y < 0 || y >= 256;
    }

    public static boolean isOutsideBuildHeight(World world, BlockPos pos) {
        int y = pos.func_177956_o();
        if (y > 128 && DeepCaves.isDeepCaves(world)) {
            return true;
        }
        return !(y >= 0 && y < 256 || y >= -64 && y < 320 && FFDHeightHooks.usesExtendedHeight(world) && !FFDHeightHooks.usesLegacyWorldgenHeight());
    }

    public static BlockPos parseBlockPos(ICommandSender sender, String[] args, int startIndex, boolean centerBlock) throws NumberInvalidException {
        BlockPos origin = sender.func_180425_c();
        World world = sender.func_130014_f_();
        return new BlockPos(CommandBase.func_175769_b((double)origin.func_177958_n(), (String)args[startIndex], (int)-30000000, (int)30000000, (boolean)centerBlock), CommandBase.func_175769_b((double)origin.func_177956_o(), (String)args[startIndex + 1], (int)FFDHeightHooks.minY(world), (int)FFDHeightHooks.maxYExclusive(world), (boolean)false), CommandBase.func_175769_b((double)origin.func_177952_p(), (String)args[startIndex + 2], (int)-30000000, (int)30000000, (boolean)centerBlock));
    }

    public static int minCommandY(ICommandSender sender) {
        return FFDHeightHooks.minY(sender.func_130014_f_());
    }

    public static int maxCommandY(ICommandSender sender) {
        return FFDHeightHooks.maxYExclusive(sender.func_130014_f_());
    }

    public static boolean isAreaLoaded(World world, int xStart, int yStart, int zStart, int xEnd, int yEnd, int zEnd, boolean allowEmpty) {
        int prepared = ModernLightAccess.areaLoaded(world, xStart, yStart, zStart, xEnd, yEnd, zEnd);
        if (prepared >= 0) {
            return prepared != 0;
        }
        int minimumY = FFDHeightHooks.minY(world);
        if (yEnd < minimumY || yStart >= FFDHeightHooks.maxYExclusive(world)) {
            return false;
        }
        int minChunkX = xStart >> 4;
        int minChunkZ = zStart >> 4;
        int maxChunkX = xEnd >> 4;
        int maxChunkZ = zEnd >> 4;
        BlockPos.MutableBlockPos probe = new BlockPos.MutableBlockPos();
        for (int chunkX = minChunkX; chunkX <= maxChunkX; ++chunkX) {
            for (int chunkZ = minChunkZ; chunkZ <= maxChunkZ; ++chunkZ) {
                probe.func_181079_c(chunkX << 4, minimumY, chunkZ << 4);
                if (world.func_175668_a((BlockPos)probe, allowEmpty)) continue;
                return false;
            }
        }
        return true;
    }

    public static int storageIndex(int y, World world) {
        if (FFDCoreCompat.isCaveBiomesApiPresent()) {
            return y >= -64 && y < 320 ? y - -64 >> 4 : -1;
        }
        if (FFDHeightHooks.usesDepthsUpdateHeight(world)) {
            int sectionY = y >> 4;
            if (sectionY >= 0 && sectionY < 16) {
                return sectionY;
            }
            if (sectionY >= 16 && sectionY < 20) {
                return sectionY;
            }
            if (sectionY >= -4 && sectionY < 0) {
                return 20 + (-1 - sectionY);
            }
            return -1;
        }
        if (!FFDHeightHooks.isExtended(world) || y >= 0 && y < 256) {
            return y >> 4;
        }
        if (y >= -64 && y < 0) {
            return 16 + (y - -64 >> 4);
        }
        if (y >= 256 && y < 320) {
            return 20 + (y - 256 >> 4);
        }
        return -1;
    }

    public static int storageIndexForChunk(int y, Chunk chunk) {
        return FFDHeightHooks.storageIndex(y, chunk.func_177412_p());
    }

    public static int storageIndexForSectionY(int sectionY, World world) {
        return FFDHeightHooks.storageIndex(sectionY << 4, world);
    }

    public static int storageIndexForSectionY(World world, int sectionY) {
        return FFDHeightHooks.storageIndexForSectionY(sectionY, world);
    }

    public static int realisticPhysicsSectionIndex(World world, int sectionY) {
        return FFDHeightHooks.usesExtendedHeight(world) ? sectionY - -4 : sectionY;
    }

    public static int realisticPhysicsSectionIndex(Chunk chunk, int sectionY) {
        return chunk == null ? sectionY : FFDHeightHooks.realisticPhysicsSectionIndex(chunk.func_177412_p(), sectionY);
    }

    public static int realisticPhysicsSectionY(World world, int index) {
        return FFDHeightHooks.usesExtendedHeight(world) ? index + -4 : index;
    }

    public static int realisticPhysicsSectionY(Chunk chunk, int index) {
        return chunk == null ? index : FFDHeightHooks.realisticPhysicsSectionY(chunk.func_177412_p(), index);
    }

    public static int realisticPhysicsStorageIndex(Chunk chunk, int index) {
        if (chunk == null || !FFDHeightHooks.usesExtendedHeight(chunk.func_177412_p())) {
            return index;
        }
        return FFDHeightHooks.storageIndexForSectionY(FFDHeightHooks.realisticPhysicsSectionY(chunk, index), chunk.func_177412_p());
    }

    public static int realisticPhysicsMinSection(World world) {
        return FFDHeightHooks.usesExtendedHeight(world) ? -4 : 0;
    }

    public static int realisticPhysicsMinSection(Chunk chunk) {
        return chunk == null ? 0 : FFDHeightHooks.realisticPhysicsMinSection(chunk.func_177412_p());
    }

    public static int realisticPhysicsMaxSection(World world) {
        return FFDHeightHooks.usesExtendedHeight(world) ? 20 : 16;
    }

    public static int realisticPhysicsMaxSection(Chunk chunk) {
        if (chunk == null) {
            return 15;
        }
        return FFDHeightHooks.usesExtendedHeight(chunk.func_177412_p()) ? 20 : chunk.func_76587_i().length - 1;
    }

    public static int realisticPhysicsMinY(World world) {
        return FFDHeightHooks.usesExtendedHeight(world) ? -64 : 0;
    }

    public static int realisticPhysicsMaxY(World world) {
        return FFDHeightHooks.usesExtendedHeight(world) ? 319 : 255;
    }

    public static int realisticPhysicsPlayerSectionIndex(EntityPlayer player) {
        if (player == null) {
            return 0;
        }
        return FFDHeightHooks.realisticPhysicsSectionIndex(player.field_70170_p, player.func_180425_c().func_177956_o() >> 4);
    }

    public static int minSectionY(World world) {
        return FFDHeightHooks.minY(world) >> 4;
    }

    public static int maxSectionYExclusive(World world) {
        return FFDHeightHooks.maxYExclusive(world) + 15 >> 4;
    }

    public static int maxYInclusive(World world) {
        return FFDHeightHooks.maxYExclusive(world) - 1;
    }

    public static int maxYInclusive(Chunk chunk) {
        return FFDHeightHooks.maxYExclusive(chunk) - 1;
    }

    public static int distantHorizonsMinNonEmptyHeight(Chunk chunk) {
        int minHeight = FFDHeightHooks.minY(chunk);
        boolean found = false;
        ExtendedBlockStorage[] storage = chunk.func_76587_i();
        for (int index = 0; index < storage.length; ++index) {
            ExtendedBlockStorage section = storage[index];
            if (section == null || section == Chunk.field_186036_a || section.func_76663_a()) continue;
            int sectionMinY = FFDHeightHooks.sectionBaseYForChunkIndex(index, chunk);
            minHeight = found ? Math.min(minHeight, sectionMinY) : sectionMinY;
            found = true;
        }
        return minHeight;
    }

    public static int distantHorizonsMaxNonEmptyHeight(Chunk chunk) {
        int maxHeight = FFDHeightHooks.minY(chunk) + 16;
        ExtendedBlockStorage[] storage = chunk.func_76587_i();
        for (int index = 0; index < storage.length; ++index) {
            ExtendedBlockStorage section = storage[index];
            if (section == null || section == Chunk.field_186036_a || section.func_76663_a()) continue;
            maxHeight = Math.max(maxHeight, FFDHeightHooks.sectionBaseYForChunkIndex(index, chunk) + 16);
        }
        return maxHeight;
    }

    public static int clampYToWorld(int y, World world) {
        return MathHelper.func_76125_a((int)y, (int)FFDHeightHooks.minY(world), (int)FFDHeightHooks.maxYInclusive(world));
    }

    public static int sectionMinYForStorageIndex(int storageIndex, World world) {
        return FFDHeightHooks.minSectionY(world) + storageIndex << 4;
    }

    public static int decodeXaeroHeight(int encodedHeight, int caveStart) {
        if (caveStart == -1 || caveStart == Integer.MAX_VALUE || caveStart == Integer.MIN_VALUE) {
            return encodedHeight & 0xFF;
        }
        return FFDHeightHooks.decodeXaeroHeightNearReference(encodedHeight, caveStart);
    }

    public static int decodeXaeroWorldMapHeight(int encodedHeight, int caveStart, int surfaceReference) {
        int reference = caveStart == Integer.MAX_VALUE || caveStart == Integer.MIN_VALUE ? surfaceReference : caveStart;
        return FFDHeightHooks.decodeXaeroHeightNearReference(encodedHeight, reference);
    }

    public static int decodeXaeroHeightNearReference(int encodedHeight, int referenceHeight) {
        int encoded = encodedHeight & 0xFF;
        int base = Math.floorDiv(referenceHeight, 256) * 256;
        int decoded = base + encoded;
        if (decoded > referenceHeight + 128) {
            decoded -= 256;
        } else if (decoded < referenceHeight - 128) {
            decoded += 256;
        }
        return decoded;
    }

    public static int decodeXaeroWorldMapHeightAt(int encodedHeight, int caveStart, World world, int chunkX, int chunkZ, int localX, int localZ) {
        if (caveStart != Integer.MAX_VALUE && caveStart != Integer.MIN_VALUE) {
            return FFDHeightHooks.decodeXaeroHeightNearReference(encodedHeight, caveStart);
        }
        return FFDHeightHooks.decodeXaeroSurfaceHeight(encodedHeight, world, chunkX, chunkZ, localX, localZ);
    }

    public static int decodeXaeroSurfaceHeight(int encodedHeight, World world, int chunkX, int chunkZ, int localX, int localZ) {
        if (!FFDHeightHooks.isExtended(world)) {
            return encodedHeight & 0xFF;
        }
        Chunk chunk = world.func_72863_F().func_186026_b(chunkX, chunkZ);
        if (chunk == null) {
            return encodedHeight & 0xFF;
        }
        int surfaceHeight = chunk.func_76611_b(localX & 0xF, localZ & 0xF);
        return FFDHeightHooks.decodeXaeroHeightNearReference(encodedHeight, surfaceHeight);
    }

    public static NBTTagList sortXaeroWorldMapSections(NBTTagList sections, World world) {
        if (!FFDHeightHooks.isExtended(world) || sections == null || sections.func_74745_c() < 2) {
            return sections;
        }
        ArrayList<NBTTagCompound> sorted = new ArrayList<NBTTagCompound>(sections.func_74745_c());
        boolean alreadySorted = true;
        int n = Integer.MIN_VALUE;
        for (int i = 0; i < sections.func_74745_c(); ++i) {
            byte by;
            NBTTagCompound section = sections.func_150305_b(i);
            byte sectionY = section.func_74771_c("Y");
            if (sectionY < by) {
                alreadySorted = false;
            }
            by = sectionY;
            sorted.add(section);
        }
        if (alreadySorted) {
            return sections;
        }
        Collections.sort(sorted, new Comparator<NBTTagCompound>(){

            @Override
            public int compare(NBTTagCompound left, NBTTagCompound right) {
                return Byte.compare(left.func_74771_c("Y"), right.func_74771_c("Y"));
            }
        });
        NBTTagList result = new NBTTagList();
        for (NBTTagCompound section : sorted) {
            result.func_74742_a((NBTBase)section);
        }
        return result;
    }

    public static ExtendedBlockStorage getStorageForSectionY(Chunk chunk, int sectionY) {
        int index = FFDHeightHooks.storageIndexForSectionY(sectionY, chunk.func_177412_p());
        ExtendedBlockStorage[] storage = chunk.func_76587_i();
        return index >= 0 && index < storage.length ? storage[index] : null;
    }

    public static int getSectionBasedHeight(Chunk chunk, int startY) {
        ExtendedBlockStorage section;
        int sectionY;
        World world = chunk.func_177412_p();
        int minSectionY = FFDHeightHooks.minSectionY(world);
        int maxSectionY = FFDHeightHooks.maxSectionYExclusive(world) - 1;
        int startSectionY = MathHelper.func_76125_a((int)Math.floorDiv(startY, 16), (int)minSectionY, (int)maxSectionY);
        for (sectionY = maxSectionY; sectionY >= startSectionY; --sectionY) {
            section = FFDHeightHooks.getStorageForSectionY(chunk, sectionY);
            if (section == null || section == Chunk.field_186036_a || section.func_76663_a()) continue;
            return (sectionY << 4) + 15;
        }
        for (sectionY = startSectionY - 1; sectionY >= minSectionY; --sectionY) {
            section = FFDHeightHooks.getStorageForSectionY(chunk, sectionY);
            if (section == null || section == Chunk.field_186036_a || section.func_76663_a()) continue;
            return (sectionY << 4) + 15;
        }
        return FFDHeightHooks.minY(world) - 1;
    }

    public static int getXaeroSurfaceHeight(Chunk chunk, int localX, int localZ) {
        World world = chunk.func_177412_p();
        if (!FFDHeightHooks.isExtended(world)) {
            return chunk.func_76611_b(localX & 0xF, localZ & 0xF);
        }
        int x = localX & 0xF;
        int z = localZ & 0xF;
        for (int sectionY = FFDHeightHooks.maxSectionYExclusive(world) - 1; sectionY >= FFDHeightHooks.minSectionY(world); --sectionY) {
            ExtendedBlockStorage section = FFDHeightHooks.getStorageForSectionY(chunk, sectionY);
            if (section == null || section == Chunk.field_186036_a || section.func_76663_a()) continue;
            int sectionBaseY = sectionY << 4;
            for (int offsetY = 15; offsetY >= 0; --offsetY) {
                int y = sectionBaseY + offsetY;
                if (chunk.func_177437_b(FFDHeightHooks.toWorldPos(chunk, x, y, z)) == 0) continue;
                return y + 1;
            }
        }
        return FFDHeightHooks.minY(world);
    }

    public static int getVoxelMapBlockHeight(boolean nether, boolean caves, World world, int x, int z, int playerHeight) {
        int height = world.func_175726_f(new BlockPos(x, playerHeight, z)).func_76611_b(x & 0xF, z & 0xF);
        if (!nether && !caves || height <= playerHeight) {
            return height;
        }
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos(x, playerHeight, z);
        IBlockState state = world.func_180495_p((BlockPos)cursor);
        if (state.func_185891_c() == 0 && state.func_185904_a() != Material.field_151587_i) {
            for (int y = playerHeight - 1; y >= FFDHeightHooks.minY(world); --y) {
                cursor.func_185336_p(y);
                state = world.func_180495_p((BlockPos)cursor);
                if (state.func_185891_c() <= 0 && state.func_185904_a() != Material.field_151587_i) continue;
                return y + 1;
            }
            return FFDHeightHooks.minY(world);
        }
        int ceiling = nether ? Math.min(127, FFDHeightHooks.maxYExclusive(world)) : FFDHeightHooks.maxYExclusive(world);
        for (int y = playerHeight + 1; y <= playerHeight + 10 && y < ceiling; ++y) {
            cursor.func_185336_p(y);
            state = world.func_180495_p((BlockPos)cursor);
            if (state.func_185891_c() != 0 || state.func_185904_a() == Material.field_151587_i) continue;
            return y;
        }
        return -1;
    }

    public static int[] getVoxelMapSeafloorHeight(World world, int x, int z, int height) {
        int seafloorHeight = height;
        int underwaterTransparentHeight = -1;
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos(x, seafloorHeight - 1, z);
        IBlockState state = world.func_180495_p((BlockPos)cursor);
        while (state.func_185891_c() < 5 && state.func_185904_a() != Material.field_151586_h && seafloorHeight > FFDHeightHooks.minY(world) + 1) {
            cursor.func_185336_p(--seafloorHeight - 1);
            state = world.func_180495_p((BlockPos)cursor);
            Material material = state.func_185904_a();
            if (!material.func_76230_c() || material == Material.field_151588_w || underwaterTransparentHeight != -1) continue;
            underwaterTransparentHeight = seafloorHeight;
        }
        return new int[]{seafloorHeight, underwaterTransparentHeight};
    }

    public static void setVoxelMapWorld(World world) {
        voxelMapWorld = world;
    }

    public static int encodeVoxelMapHeight(int height) {
        World world = voxelMapWorld;
        if (!FFDHeightHooks.isExtended(world)) {
            return height;
        }
        if (height < FFDHeightHooks.minY(world)) {
            return 0;
        }
        return MathHelper.func_76125_a((int)(height - FFDHeightHooks.minY(world) + 1), (int)1, (int)255);
    }

    public static int decodeVoxelMapHeight(int encoded) {
        World world = voxelMapWorld;
        if (!FFDHeightHooks.isExtended(world) || encoded == 0) {
            return encoded;
        }
        return FFDHeightHooks.minY(world) + encoded - 1;
    }

    public static boolean isSectionVisuallyEmpty(World world, int chunkX, int sectionY, int chunkZ) {
        Chunk chunk = world.func_72964_e(chunkX, chunkZ);
        if (chunk.func_76621_g()) {
            return true;
        }
        ExtendedBlockStorage section = FFDHeightHooks.getStorageForSectionY(chunk, sectionY);
        return section == Chunk.field_186036_a || section.func_76663_a();
    }

    public static int entitySectionIndexForChunk(int sectionY, Chunk chunk) {
        return FFDHeightHooks.storageIndexForSectionY(sectionY, chunk.func_177412_p());
    }

    public static int sectionYForStorageIndex(int index, World world) {
        if (FFDCoreCompat.isCaveBiomesApiPresent()) {
            return -4 + index;
        }
        if (FFDHeightHooks.usesDepthsUpdateHeight(world)) {
            if (index >= 0 && index < 20) {
                return index;
            }
            if (index >= 20 && index < 24) {
                return -1 - (index - 20);
            }
            return Integer.MIN_VALUE;
        }
        if (!FFDHeightHooks.isExtended(world) || index < 16) {
            return index;
        }
        if (index < 20) {
            return -4 + index - 16;
        }
        return 16 + index - 20;
    }

    public static int sectionBaseYForStorageIndex(int index, World world) {
        return FFDHeightHooks.sectionYForStorageIndex(index, world) << 4;
    }

    public static int sectionBaseYForChunkIndex(int index, Chunk chunk) {
        return FFDHeightHooks.sectionBaseYForStorageIndex(index, chunk.func_177412_p());
    }

    public static int fullSectionMask(Chunk chunk) {
        return FFDHeightHooks.usesExtendedHeight(chunk.func_177412_p()) ? 0xFFFFFF : 65535;
    }

    public static int normalizeSectionMask(Chunk chunk, int mask) {
        return FFDHeightHooks.usesExtendedHeight(chunk.func_177412_p()) && mask == 65535 ? 0xFFFFFF : mask;
    }

    public static int packLocalBlockChange(int x, int y, int z) {
        return (x & 0xF) << 12 | (z & 0xF) << 8 | y & 0xFF | (y & 0xF00) << 8;
    }

    public static int unpackLocalBlockY(int packed) {
        int y = packed & 0xFF | packed >> 8 & 0xF00;
        return y << 20 >> 20;
    }

    public static IBlockState getBlockState(Chunk chunk, int x, int y, int z) {
        World world = chunk.func_177412_p();
        if (world.func_175624_G() == WorldType.field_180272_g) {
            if (y == 60) {
                return Blocks.field_180401_cv.func_176223_P();
            }
            if (y == 70) {
                IBlockState state = ChunkGeneratorDebug.func_177461_b((int)x, (int)z);
                return state == null ? Blocks.field_150350_a.func_176223_P() : state;
            }
            return Blocks.field_150350_a.func_176223_P();
        }
        int index = FFDHeightHooks.storageIndex(y, world);
        ExtendedBlockStorage[] storage = chunk.func_76587_i();
        if (index < 0 || index >= storage.length) {
            return Blocks.field_150350_a.func_176223_P();
        }
        ExtendedBlockStorage section = storage[index];
        return section == Chunk.field_186036_a ? Blocks.field_150350_a.func_176223_P() : section.func_177485_a(x & 0xF, y & 0xF, z & 0xF);
    }

    public static ExtendedBlockStorage getTopStorage(Chunk chunk) {
        ExtendedBlockStorage top = null;
        for (ExtendedBlockStorage section : chunk.func_76587_i()) {
            if (section == Chunk.field_186036_a || top != null && section.func_76662_d() <= top.func_76662_d()) continue;
            top = section;
        }
        return top;
    }

    public static int getTopFilledSegment(Chunk chunk) {
        ExtendedBlockStorage top = FFDHeightHooks.getTopStorage(chunk);
        return top == null ? FFDHeightHooks.minY(chunk.func_177412_p()) : top.func_76662_d();
    }

    public static int getWorldLight(World world, BlockPos pos) {
        if (pos.func_177956_o() < FFDHeightHooks.minY(world)) {
            return 0;
        }
        if (pos.func_177956_o() >= FFDHeightHooks.maxYExclusive(world)) {
            pos = new BlockPos(pos.func_177958_n(), FFDHeightHooks.maxYExclusive(world) - 1, pos.func_177952_p());
        }
        return world.func_175726_f(pos).func_177443_a(pos, 0);
    }

    public static int getWorldLight(World world, BlockPos pos, boolean checkNeighbors) {
        if (pos.func_177958_n() < -30000000 || pos.func_177952_p() < -30000000 || pos.func_177958_n() >= 30000000 || pos.func_177952_p() >= 30000000) {
            return 15;
        }
        if (checkNeighbors && pos.func_177956_o() >= FFDHeightHooks.minY(world) && pos.func_177956_o() < FFDHeightHooks.maxYExclusive(world) && world.func_180495_p(pos).func_185916_f()) {
            int light = FFDHeightHooks.getWorldLight(world, pos.func_177984_a(), false);
            light = Math.max(light, FFDHeightHooks.getWorldLight(world, pos.func_177974_f(), false));
            light = Math.max(light, FFDHeightHooks.getWorldLight(world, pos.func_177976_e(), false));
            light = Math.max(light, FFDHeightHooks.getWorldLight(world, pos.func_177968_d(), false));
            return Math.max(light, FFDHeightHooks.getWorldLight(world, pos.func_177978_c(), false));
        }
        if (pos.func_177956_o() < FFDHeightHooks.minY(world)) {
            return 0;
        }
        if (pos.func_177956_o() >= FFDHeightHooks.maxYExclusive(world)) {
            pos = new BlockPos(pos.func_177958_n(), FFDHeightHooks.maxYExclusive(world) - 1, pos.func_177952_p());
        }
        return world.func_175726_f(pos).func_177443_a(pos, world.func_175657_ab());
    }

    public static int getWorldLightFromNeighborsFor(World world, EnumSkyBlock type, BlockPos pos) {
        if (!world.field_73011_w.func_191066_m() && type == EnumSkyBlock.SKY) {
            return 0;
        }
        if (pos.func_177956_o() < FFDHeightHooks.minY(world)) {
            pos = new BlockPos(pos.func_177958_n(), FFDHeightHooks.minY(world), pos.func_177952_p());
        }
        if (!world.func_175701_a(pos) || !world.func_175667_e(pos)) {
            return type.field_77198_c;
        }
        if (world.func_180495_p(pos).func_185916_f()) {
            int light = FFDHeightHooks.getWorldLightFor(world, type, pos.func_177984_a());
            light = Math.max(light, FFDHeightHooks.getWorldLightFor(world, type, pos.func_177974_f()));
            light = Math.max(light, FFDHeightHooks.getWorldLightFor(world, type, pos.func_177976_e()));
            light = Math.max(light, FFDHeightHooks.getWorldLightFor(world, type, pos.func_177968_d()));
            return Math.max(light, FFDHeightHooks.getWorldLightFor(world, type, pos.func_177978_c()));
        }
        return world.func_175726_f(pos).func_177413_a(type, pos);
    }

    public static int getWorldLightFor(World world, EnumSkyBlock type, BlockPos pos) {
        int prepared = ModernLightAccess.light(world, type, pos);
        if (prepared >= 0) {
            return prepared;
        }
        if (pos.func_177956_o() < FFDHeightHooks.minY(world)) {
            pos = new BlockPos(pos.func_177958_n(), FFDHeightHooks.minY(world), pos.func_177952_p());
        }
        if (!world.func_175701_a(pos) || !world.func_175667_e(pos)) {
            return type.field_77198_c;
        }
        return world.func_175726_f(pos).func_177413_a(type, pos);
    }

    public static int getWorldHeight(World world, int x, int z) {
        if (x >= -30000000 && z >= -30000000 && x < 30000000 && z < 30000000) {
            BlockPos probe = new BlockPos(x, FFDHeightHooks.minY(world), z);
            int height = world.func_175668_a(probe, true) ? world.func_72964_e(x >> 4, z >> 4).func_76611_b(x & 0xF, z & 0xF) : FFDHeightHooks.minY(world);
            return FFDHeightHooks.usesLegacyWorldgenHeight() ? MathHelper.func_76125_a((int)height, (int)0, (int)255) : height;
        }
        return world.func_181545_F() + 1;
    }

    public static void decorateBiome(Biome biome, World world, Random random, BlockPos pos) {
        try (WorldgenHeightScope ignored = FFDHeightHooks.enterLegacyWorldgenHeight();){
            biome.func_180624_a(world, random, pos);
        }
    }

    public static int getChunksLowestHorizon(World world, int x, int z) {
        if (x >= -30000000 && z >= -30000000 && x < 30000000 && z < 30000000) {
            BlockPos probe = new BlockPos(x, FFDHeightHooks.minY(world), z);
            return world.func_175668_a(probe, true) ? world.func_72964_e(x >> 4, z >> 4).func_177442_v() : FFDHeightHooks.minY(world);
        }
        return world.func_181545_F() + 1;
    }

    public static BlockPos getTopSolidOrLiquidBlock(World world, BlockPos pos) {
        BlockPos below;
        IBlockState state;
        Chunk chunk = world.func_175726_f(pos);
        int minY = FFDHeightHooks.minY(world);
        BlockPos cursor = new BlockPos(pos.func_177958_n(), Math.min(FFDHeightHooks.maxYExclusive(world), chunk.func_76625_h() + 16), pos.func_177952_p());
        while (cursor.func_177956_o() > minY && (!(state = chunk.func_177435_g(below = cursor.func_177977_b())).func_185904_a().func_76230_c() || state.func_177230_c().isLeaves(state, (IBlockAccess)world, below) || state.func_177230_c().isFoliage((IBlockAccess)world, below))) {
            cursor = below;
        }
        return cursor;
    }

    public static boolean canBlockFreezeBody(World world, BlockPos pos, boolean noWaterAdj) {
        Biome biome = world.func_180494_b(pos);
        if (biome.func_180626_a(pos) >= 0.15f || FFDHeightHooks.isOutsideBuildHeight(world, pos) || world.func_175642_b(EnumSkyBlock.BLOCK, pos) >= 10) {
            return false;
        }
        IBlockState state = world.func_180495_p(pos);
        Block block = state.func_177230_c();
        if (block != Blocks.field_150355_j && block != Blocks.field_150358_i || (Integer)state.func_177229_b((IProperty)BlockLiquid.field_176367_b) != 0) {
            return false;
        }
        if (!noWaterAdj) {
            return true;
        }
        return world.func_180495_p(pos.func_177976_e()).func_185904_a() != Material.field_151586_h || world.func_180495_p(pos.func_177974_f()).func_185904_a() != Material.field_151586_h || world.func_180495_p(pos.func_177978_c()).func_185904_a() != Material.field_151586_h || world.func_180495_p(pos.func_177968_d()).func_185904_a() != Material.field_151586_h;
    }

    public static boolean canSnowAtBody(World world, BlockPos pos, boolean checkLight) {
        Biome biome = world.func_180494_b(pos);
        if (biome.func_180626_a(pos) >= 0.15f) {
            return false;
        }
        if (!checkLight) {
            return true;
        }
        if (FFDHeightHooks.isOutsideBuildHeight(world, pos) || world.func_175642_b(EnumSkyBlock.BLOCK, pos) >= 10) {
            return false;
        }
        IBlockState state = world.func_180495_p(pos);
        return state.func_177230_c().isAir(state, (IBlockAccess)world, pos) && Blocks.field_150431_aC.func_176196_c(world, pos);
    }

    public static IBlockState getChunkCacheBlockState(World world, int chunkX, int chunkZ, Chunk[][] chunks, BlockPos pos) {
        int z;
        if (FFDHeightHooks.isOutsideBuildHeight(world, pos)) {
            return Blocks.field_150350_a.func_176223_P();
        }
        int x = (pos.func_177958_n() >> 4) - chunkX;
        return FFDHeightHooks.isChunkCacheIndexValid(chunks, x, z = (pos.func_177952_p() >> 4) - chunkZ) ? chunks[x][z].func_177435_g(pos) : (ModernGenerationLifecycle.isActive(world) ? Blocks.field_180401_cv.func_176223_P() : Blocks.field_150350_a.func_176223_P());
    }

    public static int getChunkCacheLightForExt(World world, int chunkX, int chunkZ, Chunk[][] chunks, EnumSkyBlock type, BlockPos pos) {
        if (type == EnumSkyBlock.SKY && !world.field_73011_w.func_191066_m()) {
            return 0;
        }
        if (FFDHeightHooks.isOutsideBuildHeight(world, pos)) {
            return type.field_77198_c;
        }
        IBlockState state = FFDHeightHooks.getChunkCacheBlockState(world, chunkX, chunkZ, chunks, pos);
        if (state.func_185916_f()) {
            int light = 0;
            for (EnumFacing facing : EnumFacing.values()) {
                if ((light = Math.max(light, FFDHeightHooks.getChunkCacheLightFor(world, chunkX, chunkZ, chunks, type, pos.func_177972_a(facing)))) < 15) continue;
                return light;
            }
            return light;
        }
        return FFDHeightHooks.getChunkCacheLightFor(world, chunkX, chunkZ, chunks, type, pos);
    }

    public static int getChunkCacheLightFor(World world, int chunkX, int chunkZ, Chunk[][] chunks, EnumSkyBlock type, BlockPos pos) {
        int z;
        if (FFDHeightHooks.isOutsideBuildHeight(world, pos)) {
            return type.field_77198_c;
        }
        int x = (pos.func_177958_n() >> 4) - chunkX;
        return FFDHeightHooks.isChunkCacheIndexValid(chunks, x, z = (pos.func_177952_p() >> 4) - chunkZ) ? chunks[x][z].func_177413_a(type, pos) : type.field_77198_c;
    }

    public static boolean isChunkCacheSideSolid(World world, int chunkX, int chunkZ, Chunk[][] chunks, BlockPos pos, EnumFacing side, boolean defaultValue) {
        int z;
        if (FFDHeightHooks.isOutsideBuildHeight(world, pos)) {
            return defaultValue;
        }
        int x = (pos.func_177958_n() >> 4) - chunkX;
        if (!FFDHeightHooks.isChunkCacheIndexValid(chunks, x, z = (pos.func_177952_p() >> 4) - chunkZ)) {
            return defaultValue;
        }
        IBlockState state = chunks[x][z].func_177435_g(pos);
        return state.func_177230_c().isSideSolid(state, (IBlockAccess)world, pos, side);
    }

    private static boolean isChunkCacheIndexValid(Chunk[][] chunks, int x, int z) {
        return x >= 0 && x < chunks.length && z >= 0 && z < chunks[x].length && chunks[x][z] != null;
    }

    public static BlockPos getRandomChunkPosition(World world, int chunkX, int chunkZ) {
        Chunk chunk = world.func_72964_e(chunkX, chunkZ);
        int x = chunkX * 16 + world.field_73012_v.nextInt(16);
        int z = chunkZ * 16 + world.field_73012_v.nextInt(16);
        int height = chunk.func_177433_f(new BlockPos(x, FFDHeightHooks.minY(world), z));
        if (!FFDHeightHooks.isExtended(world)) {
            int top = MathHelper.func_154354_b((int)(height + 1), (int)16);
            int y = world.field_73012_v.nextInt(top > 0 ? top : chunk.func_76625_h() + 16 - 1);
            return new BlockPos(x, y, z);
        }
        int minY = FFDHeightHooks.minY(world);
        int topExclusive = minY + MathHelper.func_154354_b((int)(height + 1 - minY), (int)16);
        int range = Math.max(1, topExclusive - minY);
        return new BlockPos(x, minY + world.field_73012_v.nextInt(range), z);
    }

    public static List<NextTickListEntry> getPendingBlockUpdates(WorldServer world, Chunk chunk, boolean remove) {
        int minX = (chunk.field_76635_g << 4) - 2;
        int maxX = minX + 18;
        int minZ = (chunk.field_76647_h << 4) - 2;
        int maxZ = minZ + 18;
        return world.func_175712_a(new StructureBoundingBox(minX, FFDHeightHooks.minY((World)world), minZ, maxX, FFDHeightHooks.maxYExclusive((World)world), maxZ), remove);
    }

    public static int getLightFor(Chunk chunk, EnumSkyBlock type, BlockPos pos) {
        World world = chunk.func_177412_p();
        if (type == EnumSkyBlock.SKY && !world.field_73011_w.func_191066_m()) {
            return 0;
        }
        int index = FFDHeightHooks.storageIndex(pos.func_177956_o(), world);
        ExtendedBlockStorage[] storage = chunk.func_76587_i();
        if (index < 0 || index >= storage.length) {
            return type.field_77198_c;
        }
        ExtendedBlockStorage section = storage[index];
        if (section == Chunk.field_186036_a) {
            return chunk.func_177444_d(pos) ? type.field_77198_c : 0;
        }
        return type == EnumSkyBlock.SKY ? (section.func_76671_l() == null ? 0 : section.func_76670_c(pos.func_177958_n() & 0xF, pos.func_177956_o() & 0xF, pos.func_177952_p() & 0xF)) : (type == EnumSkyBlock.BLOCK ? section.func_76674_d(pos.func_177958_n() & 0xF, pos.func_177956_o() & 0xF, pos.func_177952_p() & 0xF) : type.field_77198_c);
    }

    public static void setLightFor(Chunk chunk, EnumSkyBlock type, BlockPos pos, int value) {
        World world = chunk.func_177412_p();
        if (type == EnumSkyBlock.SKY && !world.field_73011_w.func_191066_m()) {
            return;
        }
        int index = FFDHeightHooks.storageIndex(pos.func_177956_o(), world);
        ExtendedBlockStorage[] storage = chunk.func_76587_i();
        if (index < 0 || index >= storage.length) {
            return;
        }
        ExtendedBlockStorage section = storage[index];
        if (section == Chunk.field_186036_a) {
            storage[index] = section = new ExtendedBlockStorage(pos.func_177956_o() >> 4 << 4, world.field_73011_w.func_191066_m());
            chunk.func_76603_b();
        }
        if (type == EnumSkyBlock.SKY) {
            int previous = section.func_76670_c(pos.func_177958_n() & 0xF, pos.func_177956_o() & 0xF, pos.func_177952_p() & 0xF);
            section.func_76657_c(pos.func_177958_n() & 0xF, pos.func_177956_o() & 0xF, pos.func_177952_p() & 0xF, value);
            if (previous != value) {
                FFDHeightHooks.queueWaterLightSync(chunk, pos, index);
            }
        } else if (type == EnumSkyBlock.BLOCK) {
            int previous = section.func_76674_d(pos.func_177958_n() & 0xF, pos.func_177956_o() & 0xF, pos.func_177952_p() & 0xF);
            section.func_76677_d(pos.func_177958_n() & 0xF, pos.func_177956_o() & 0xF, pos.func_177952_p() & 0xF, value);
            if (previous != value) {
                FFDHeightHooks.queueWaterLightSync(chunk, pos, index);
            }
        }
        chunk.func_76630_e();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void queueWaterLightSync(Chunk chunk, BlockPos pos, int section) {
        IBlockState state;
        World world = chunk.func_177412_p();
        if (!(world instanceof WorldServer)) {
            return;
        }
        PlayerChunkMapEntry entry = ((WorldServer)world).func_184164_w().func_187301_b(chunk.field_76635_g, chunk.field_76647_h);
        if (entry == null || !entry.func_187274_e() || entry.getWatchingPlayers().isEmpty() || PENDING_WATER_RELIGHT.contains(chunk)) {
            return;
        }
        if (!(world.field_73011_w.getDimension() == -1 && NetherGeneration.isModern(world) || (state = chunk.func_177435_g(pos)).func_185904_a() == Material.field_151586_h || WaterloggedBlockApi.isWaterlogged(state))) {
            return;
        }
        Map<Chunk, Integer> map = PENDING_WATER_LIGHT_SYNC;
        synchronized (map) {
            Integer pending = PENDING_WATER_LIGHT_SYNC.get(chunk);
            PENDING_WATER_LIGHT_SYNC.put(chunk, (pending == null ? 0 : pending) | 1 << section);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void syncWaterLighting(World world) {
        if (!(world instanceof WorldServer)) {
            return;
        }
        ArrayList<AbstractMap.SimpleImmutableEntry<Chunk, Integer>> pendingChunks = new ArrayList<AbstractMap.SimpleImmutableEntry<Chunk, Integer>>();
        Map<Chunk, Integer> map = PENDING_WATER_LIGHT_SYNC;
        synchronized (map) {
            Iterator<Map.Entry<Chunk, Integer>> iterator = PENDING_WATER_LIGHT_SYNC.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry<Chunk, Integer> pending = iterator.next();
                Chunk chunk = pending.getKey();
                if (chunk.func_177412_p() != world) continue;
                int sections = pending.getValue();
                iterator.remove();
                pendingChunks.add(new AbstractMap.SimpleImmutableEntry<Chunk, Integer>(chunk, sections));
            }
        }
        for (Map.Entry entry : pendingChunks) {
            Chunk chunk = (Chunk)entry.getKey();
            PlayerChunkMapEntry entry2 = ((WorldServer)world).func_184164_w().func_187301_b(chunk.field_76635_g, chunk.field_76647_h);
            if (entry2 == null || entry2.func_187266_f() != chunk || !entry2.func_187274_e() || entry2.getWatchingPlayers().isEmpty() || PENDING_WATER_RELIGHT.contains(chunk)) continue;
            entry2.func_187267_a((Packet)new SPacketChunkData(chunk, ((Integer)entry.getValue()).intValue()));
        }
    }

    public static int getLightSubtracted(Chunk chunk, BlockPos pos, int amount) {
        World world = chunk.func_177412_p();
        int index = FFDHeightHooks.storageIndex(pos.func_177956_o(), world);
        ExtendedBlockStorage[] storage = chunk.func_76587_i();
        if (index < 0 || index >= storage.length) {
            return 0;
        }
        ExtendedBlockStorage section = storage[index];
        if (section == Chunk.field_186036_a) {
            return world.field_73011_w.func_191066_m() && chunk.func_177444_d(pos) && amount < EnumSkyBlock.SKY.field_77198_c ? EnumSkyBlock.SKY.field_77198_c - amount : 0;
        }
        int x = pos.func_177958_n() & 0xF;
        int y = pos.func_177956_o() & 0xF;
        int z = pos.func_177952_p() & 0xF;
        int sky = world.field_73011_w.func_191066_m() ? section.func_76670_c(x, y, z) - amount : 0;
        return Math.max(sky, section.func_76674_d(x, y, z));
    }

    public static void generateHeightMap(Chunk chunk, int[] precipitationHeightMap) {
        World world = chunk.func_177412_p();
        int minY = FFDHeightHooks.minY(world);
        int topExclusive = Math.min(FFDHeightHooks.maxYExclusive(world), FFDHeightHooks.getTopFilledSegment(chunk) + 16);
        int[] heightMap = chunk.func_177445_q();
        Arrays.fill(heightMap, minY);
        Arrays.fill(precipitationHeightMap, -999);
        for (int x = 0; x < 16; ++x) {
            block1: for (int z = 0; z < 16; ++z) {
                for (int y = topExclusive; y > minY; --y) {
                    if (chunk.func_177437_b(FFDHeightHooks.toWorldPos(chunk, x, y - 1, z)) == 0) continue;
                    heightMap[z << 4 | x] = y;
                    continue block1;
                }
            }
        }
        chunk.func_177420_a(heightMap);
        chunk.func_76630_e();
    }

    public static void generateSkylightMap(Chunk chunk, int[] precipitationHeightMap) {
        World world = chunk.func_177412_p();
        int minY = FFDHeightHooks.minY(world);
        int topSectionY = FFDHeightHooks.getTopFilledSegment(chunk);
        int topExclusive = Math.min(FFDHeightHooks.maxYExclusive(world), topSectionY + 16);
        int[] heightMap = chunk.func_177445_q();
        Arrays.fill(heightMap, minY);
        Arrays.fill(precipitationHeightMap, -999);
        for (int x = 0; x < 16; ++x) {
            block1: for (int z = 0; z < 16; ++z) {
                for (int y = topExclusive; y > minY; --y) {
                    if (chunk.func_177437_b(new BlockPos(x, y - 1, z)) == 0) continue;
                    heightMap[z << 4 | x] = y;
                    break;
                }
                if (!world.field_73011_w.func_191066_m()) continue;
                int skyLight = 15;
                for (int y = topExclusive - 1; y >= minY && skyLight > 0; --y) {
                    ExtendedBlockStorage section;
                    int opacity = chunk.func_177437_b(FFDHeightHooks.toWorldPos(chunk, x, y, z));
                    if (opacity == 0 && skyLight != 15) {
                        opacity = 1;
                    }
                    if ((skyLight -= opacity) <= 0) continue block1;
                    int index = FFDHeightHooks.storageIndex(y, world);
                    ExtendedBlockStorage extendedBlockStorage = section = index < 0 ? Chunk.field_186036_a : chunk.func_76587_i()[index];
                    if (section == Chunk.field_186036_a) continue;
                    section.func_76657_c(x, y & 0xF, z, skyLight);
                }
            }
        }
        chunk.func_177420_a(heightMap);
        chunk.func_76630_e();
    }

    public static void relightBlock(Chunk chunk, int x, int y, int z) {
        int to;
        int from;
        int newHeight;
        World world = chunk.func_177412_p();
        int minY = FFDHeightHooks.minY(world);
        int[] heightMap = chunk.func_177445_q();
        int oldHeight = heightMap[z << 4 | x];
        for (newHeight = Math.max(y, oldHeight); newHeight > minY && chunk.func_177437_b(FFDHeightHooks.toWorldPos(chunk, x, newHeight - 1, z)) == 0; --newHeight) {
        }
        if (newHeight == oldHeight) {
            return;
        }
        world.func_72975_g(x + chunk.field_76635_g * 16, z + chunk.field_76647_h * 16, newHeight, oldHeight);
        heightMap[z << 4 | x] = newHeight;
        int worldX = chunk.field_76635_g * 16 + x;
        int worldZ = chunk.field_76647_h * 16 + z;
        ExtendedBlockStorage[] storage = chunk.func_76587_i();
        if (world.field_73011_w.func_191066_m()) {
            from = Math.min(newHeight, oldHeight);
            to = Math.max(newHeight, oldHeight);
            int light = newHeight < oldHeight ? 15 : 0;
            for (int currentY = from; currentY < to; ++currentY) {
                int index = FFDHeightHooks.storageIndex(currentY, world);
                if (index < 0 || storage[index] == Chunk.field_186036_a) continue;
                storage[index].func_76657_c(x, currentY & 0xF, z, light);
                world.func_175679_n(new BlockPos(worldX, currentY, worldZ));
            }
            int skyLight = 15;
            for (int currentY = newHeight - 1; currentY >= minY && skyLight > 0; --currentY) {
                int opacity = chunk.func_177437_b(FFDHeightHooks.toWorldPos(chunk, x, currentY, z));
                skyLight -= opacity == 0 ? 1 : opacity;
                skyLight = Math.max(0, skyLight);
                int index = FFDHeightHooks.storageIndex(currentY, world);
                if (index < 0 || storage[index] == Chunk.field_186036_a) continue;
                storage[index].func_76657_c(x, currentY & 0xF, z, skyLight);
            }
        }
        chunk.func_177420_a(heightMap);
        if (world.field_73011_w.func_191066_m()) {
            from = Math.min(oldHeight, newHeight);
            to = Math.max(oldHeight, newHeight);
            for (EnumFacing facing : EnumFacing.Plane.HORIZONTAL) {
                FFDHeightHooks.updateSkylightNeighborHeight(world, worldX + facing.func_82601_c(), worldZ + facing.func_82599_e(), from, to);
            }
            FFDHeightHooks.updateSkylightNeighborHeight(world, worldX, worldZ, from, to);
        }
        chunk.func_76630_e();
    }

    private static BlockPos toWorldPos(Chunk chunk, int localX, int y, int localZ) {
        return new BlockPos((chunk.field_76635_g << 4) + localX, y, (chunk.field_76647_h << 4) + localZ);
    }

    private static void updateSkylightNeighborHeight(World world, int x, int z, int startY, int endY) {
        if (endY <= startY || !world.func_175697_a(new BlockPos(x, FFDHeightHooks.minY(world), z), 16)) {
            return;
        }
        for (int y = startY; y < endY; ++y) {
            world.func_180500_c(EnumSkyBlock.SKY, new BlockPos(x, y, z));
        }
    }

    public static BlockPos getPrecipitationHeight(Chunk chunk, int[] precipitationHeightMap, BlockPos pos) {
        int localZ;
        int localX = pos.func_177958_n() & 0xF;
        int key = localX | (localZ = pos.func_177952_p() & 0xF) << 4;
        if (precipitationHeightMap[key] == -999) {
            World world = chunk.func_177412_p();
            int minY = FFDHeightHooks.minY(world);
            int topY = Math.min(FFDHeightHooks.maxYExclusive(world) - 1, FFDHeightHooks.getTopFilledSegment(chunk) + 15);
            int result = minY;
            BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos(pos.func_177958_n(), topY, pos.func_177952_p());
            for (int y = topY; y >= minY; --y) {
                cursor.func_185336_p(y);
                IBlockState state = chunk.func_177435_g((BlockPos)cursor);
                Material material = state.func_185904_a();
                if (!material.func_76230_c() && !material.func_76224_d()) continue;
                result = y + 1;
                break;
            }
            precipitationHeightMap[key] = result;
        }
        return new BlockPos(pos.func_177958_n(), precipitationHeightMap[key], pos.func_177952_p());
    }

    public static boolean isEmptyBetween(Chunk chunk, int startY, int endY) {
        World world = chunk.func_177412_p();
        int minY = FFDHeightHooks.minY(world);
        int maxY = FFDHeightHooks.maxYExclusive(world) - 1;
        if ((startY = Math.max(startY, minY)) > (endY = Math.min(endY, maxY))) {
            return true;
        }
        int startSectionY = Math.floorDiv(startY, 16);
        int endSectionY = Math.floorDiv(endY, 16);
        ExtendedBlockStorage[] storage = chunk.func_76587_i();
        for (int sectionY = startSectionY; sectionY <= endSectionY; ++sectionY) {
            int index = FFDHeightHooks.storageIndexForSectionY(sectionY, world);
            if (index < 0 || storage[index] == Chunk.field_186036_a || storage[index].func_76663_a()) continue;
            return false;
        }
        return true;
    }

    public static int totalRelightChecks(World world) {
        return FFDHeightHooks.sectionCount(world) * 16 * 16;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void loadWaterLighting(Chunk chunk, NBTTagCompound data) {
        if (!chunk.func_177412_p().field_72995_K && data.func_74762_e(WATER_LIGHTING_TAG) < 3) {
            boolean repairedBubbleColumns = FFDHeightHooks.repairBubbleColumnHeightMap(chunk);
            if (data.func_74762_e(WATER_LIGHTING_TAG) >= 2 && !repairedBubbleColumns) {
                return;
            }
            PENDING_WATER_RELIGHT.add(chunk);
            Map<Chunk, Integer> map = PENDING_WATER_LIGHT_SYNC;
            synchronized (map) {
                PENDING_WATER_LIGHT_SYNC.remove(chunk);
            }
            chunk.func_76613_n();
        }
    }

    private static boolean repairBubbleColumnHeightMap(Chunk chunk) {
        int[] heights = chunk.func_177445_q();
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int column = 0; column < heights.length; ++column) {
            pos.func_181079_c((chunk.field_76635_g << 4) + (column & 0xF), heights[column], (chunk.field_76647_h << 4) + (column >> 4));
            if (chunk.func_177435_g((BlockPos)pos).func_177230_c() != FFDBlocks.BUBBLE_COLUMN) continue;
            chunk.func_76603_b();
            return true;
        }
        return false;
    }

    public static void saveWaterLighting(Chunk chunk, NBTTagCompound data) {
        if (!chunk.func_177412_p().field_72995_K && !PENDING_WATER_RELIGHT.contains(chunk)) {
            data.func_74768_a(WATER_LIGHTING_TAG, 3);
        }
    }

    public static int enqueueRelightChecks(Chunk chunk, int queuedLightChecks) {
        World world = chunk.func_177412_p();
        int sectionCount = FFDHeightHooks.sectionCount(world);
        int totalChecks = FFDHeightHooks.totalRelightChecks(world);
        if (!world.field_72995_K && world.field_73011_w.getDimension() == -1 && NetherChunkLighting.isInitialized(chunk)) {
            if (PENDING_WATER_RELIGHT.remove(chunk)) {
                chunk.func_76630_e();
            }
            return totalChecks;
        }
        if (queuedLightChecks >= totalChecks) {
            return queuedLightChecks;
        }
        boolean updatingWater = PENDING_WATER_RELIGHT.contains(chunk);
        ExtendedBlockStorage[] storage = chunk.func_76587_i();
        for (int batch = 0; batch < 8 && queuedLightChecks < totalChecks; ++batch, ++queuedLightChecks) {
            int sectionIndex = queuedLightChecks % sectionCount;
            int localX = queuedLightChecks / sectionCount % 16;
            int localZ = queuedLightChecks / (sectionCount * 16);
            int baseY = FFDHeightHooks.sectionBaseYForStorageIndex(sectionIndex, world);
            ExtendedBlockStorage section = storage[sectionIndex];
            for (int localY = 0; localY < 16; ++localY) {
                IBlockState state;
                BlockPos pos = new BlockPos((chunk.field_76635_g << 4) + localX, baseY + localY, (chunk.field_76647_h << 4) + localZ);
                boolean edge = localY == 0 || localY == 15 || localX == 0 || localX == 15 || localZ == 0 || localZ == 15;
                IBlockState iBlockState = state = section == Chunk.field_186036_a ? Blocks.field_150350_a.func_176223_P() : section.func_177485_a(localX, localY, localZ);
                if ((section != Chunk.field_186036_a || !edge) && (section == Chunk.field_186036_a || !state.func_177230_c().isAir(state, (IBlockAccess)world, pos) && state.func_185904_a() != Material.field_151586_h)) continue;
                if (updatingWater && state.func_185904_a() == Material.field_151586_h && !world.func_175648_a(pos, 17, false)) {
                    return queuedLightChecks;
                }
                for (EnumFacing facing : EnumFacing.values()) {
                    BlockPos neighbor = pos.func_177972_a(facing);
                    if (world.func_180495_p(neighbor).getLightValue((IBlockAccess)world, neighbor) <= 0) continue;
                    world.func_175664_x(neighbor);
                }
                world.func_175664_x(pos);
            }
        }
        if (queuedLightChecks >= totalChecks && PENDING_WATER_RELIGHT.remove(chunk)) {
            PlayerChunkMapEntry entry;
            chunk.func_76630_e();
            if (world instanceof WorldServer && (entry = ((WorldServer)world).func_184164_w().func_187301_b(chunk.field_76635_g, chunk.field_76647_h)) != null && !entry.getWatchingPlayers().isEmpty()) {
                entry.func_187267_a((Packet)new SPacketChunkData(chunk, FFDHeightHooks.fullSectionMask(chunk)));
            }
        }
        return queuedLightChecks;
    }

    public static boolean checkChunkColumnLight(Chunk chunk, int x, int z) {
        int y;
        World world = chunk.func_177412_p();
        if (chunk.getClass() == Chunk.class && ModernGenerationLifecycle.isActive(world)) {
            return ModernChunkLighting.checkColumn(chunk, x, z);
        }
        int minY = FFDHeightHooks.minY(world);
        int topY = FFDHeightHooks.getTopFilledSegment(chunk) + 15;
        boolean foundOpaque = false;
        boolean foundFullOpaqueBelowSea = false;
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos((chunk.field_76635_g << 4) + x, minY, (chunk.field_76647_h << 4) + z);
        for (y = topY; y > world.func_181545_F() || y > minY && !foundFullOpaqueBelowSea; --y) {
            cursor.func_185336_p(y);
            int opacity = chunk.func_177437_b((BlockPos)cursor);
            if (opacity == 255 && y < world.func_181545_F()) {
                foundFullOpaqueBelowSea = true;
            }
            if (!foundOpaque && opacity > 0) {
                foundOpaque = true;
                continue;
            }
            if (!foundOpaque) continue;
            IBlockState state = chunk.func_177435_g((BlockPos)cursor);
            if (opacity != 0 && state.func_185904_a() != Material.field_151586_h && chunk.func_177413_a(EnumSkyBlock.BLOCK, (BlockPos)cursor) <= 0 && chunk.func_177413_a(EnumSkyBlock.SKY, (BlockPos)cursor) <= 0 && !WaterloggedBlockApi.isWaterlogged(state) || world.func_175664_x((BlockPos)cursor)) continue;
            return false;
        }
        for (y = cursor.func_177956_o(); y > minY; --y) {
            cursor.func_185336_p(y);
            IBlockState state = chunk.func_177435_g((BlockPos)cursor);
            if (state.getLightValue((IBlockAccess)world, (BlockPos)cursor) <= 0 && state.func_185904_a() != Material.field_151586_h && chunk.func_177413_a(EnumSkyBlock.BLOCK, (BlockPos)cursor) <= 0 && chunk.func_177413_a(EnumSkyBlock.SKY, (BlockPos)cursor) <= 0 && !WaterloggedBlockApi.isWaterlogged(state) || world.func_175664_x((BlockPos)cursor)) continue;
            return false;
        }
        return true;
    }

    public static void getEntitiesWithinAABBForEntity(Chunk chunk, Entity excluded, AxisAlignedBB bounds, List<Entity> output, Predicate<? super Entity> filter) {
        World world = chunk.func_177412_p();
        int minSectionY = MathHelper.func_76128_c((double)((bounds.field_72338_b - World.MAX_ENTITY_RADIUS) / 16.0));
        int maxSectionY = MathHelper.func_76128_c((double)((bounds.field_72337_e + World.MAX_ENTITY_RADIUS) / 16.0));
        int worldMinSectionY = FFDHeightHooks.minY(world) >> 4;
        int worldMaxSectionY = FFDHeightHooks.maxYExclusive(world) - 1 >> 4;
        minSectionY = MathHelper.func_76125_a((int)minSectionY, (int)worldMinSectionY, (int)worldMaxSectionY);
        maxSectionY = MathHelper.func_76125_a((int)maxSectionY, (int)worldMinSectionY, (int)worldMaxSectionY);
        ClassInheritanceMultiMap[] entityLists = chunk.func_177429_s();
        for (int sectionY = minSectionY; sectionY <= maxSectionY; ++sectionY) {
            ClassInheritanceMultiMap section;
            int storageIndex = FFDHeightHooks.storageIndexForSectionY(sectionY, world);
            if (storageIndex < 0 || storageIndex >= entityLists.length || (section = entityLists[storageIndex]).isEmpty()) continue;
            for (Entity entity : section) {
                Entity[] parts;
                if (entity == excluded || !entity.func_174813_aQ().func_72326_a(bounds)) continue;
                if (filter == null || filter.apply((Object)entity)) {
                    output.add(entity);
                }
                if ((parts = entity.func_70021_al()) == null) continue;
                for (Entity part : parts) {
                    if (part == excluded || !part.func_174813_aQ().func_72326_a(bounds) || filter != null && !filter.apply((Object)part)) continue;
                    output.add(part);
                }
            }
        }
    }

    public static <T extends Entity> void getEntitiesOfTypeWithinAABB(Chunk chunk, Class<? extends T> type, AxisAlignedBB bounds, List<T> output, Predicate<? super T> filter) {
        World world = chunk.func_177412_p();
        int minSectionY = MathHelper.func_76128_c((double)((bounds.field_72338_b - World.MAX_ENTITY_RADIUS) / 16.0));
        int maxSectionY = MathHelper.func_76128_c((double)((bounds.field_72337_e + World.MAX_ENTITY_RADIUS) / 16.0));
        int worldMinSectionY = FFDHeightHooks.minY(world) >> 4;
        int worldMaxSectionY = FFDHeightHooks.maxYExclusive(world) - 1 >> 4;
        minSectionY = MathHelper.func_76125_a((int)minSectionY, (int)worldMinSectionY, (int)worldMaxSectionY);
        maxSectionY = MathHelper.func_76125_a((int)maxSectionY, (int)worldMinSectionY, (int)worldMaxSectionY);
        ClassInheritanceMultiMap[] entityLists = chunk.func_177429_s();
        for (int sectionY = minSectionY; sectionY <= maxSectionY; ++sectionY) {
            int storageIndex = FFDHeightHooks.storageIndexForSectionY(sectionY, world);
            if (storageIndex < 0 || storageIndex >= entityLists.length) continue;
            ClassInheritanceMultiMap section = entityLists[storageIndex];
            for (Entity entity : section.func_180215_b(type)) {
                if (!entity.func_174813_aQ().func_72326_a(bounds) || filter != null && !filter.apply((Object)entity)) continue;
                output.add(entity);
            }
        }
    }

    static {
        PENDING_WATER_RELIGHT = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        PENDING_WATER_LIGHT_SYNC = new WeakHashMap<Chunk, Integer>();
    }

    public static final class WorldgenHeightScope
    implements AutoCloseable {
        private final int previousMode;
        private boolean closed;

        private WorldgenHeightScope(int mode) {
            Integer previous = (Integer)WORLDGEN_HEIGHT_SCOPE.get();
            this.previousMode = previous == null ? 0 : previous;
            WORLDGEN_HEIGHT_SCOPE.set(mode);
        }

        @Override
        public void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            if (this.previousMode == 0) {
                WORLDGEN_HEIGHT_SCOPE.remove();
            } else {
                WORLDGEN_HEIGHT_SCOPE.set(this.previousMode);
            }
        }
    }
}

