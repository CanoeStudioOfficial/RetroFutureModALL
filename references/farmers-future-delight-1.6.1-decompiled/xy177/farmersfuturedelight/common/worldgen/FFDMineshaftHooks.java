/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockFalling
 *  net.minecraft.block.BlockLog
 *  net.minecraft.block.BlockLog$EnumAxis
 *  net.minecraft.block.BlockNewLog
 *  net.minecraft.block.BlockOldLog
 *  net.minecraft.block.BlockPlanks
 *  net.minecraft.block.BlockPlanks$EnumType
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Axis
 *  net.minecraft.util.ResourceLocation
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.gen.structure.MapGenMineshaft$Type
 *  net.minecraft.world.gen.structure.StructureBoundingBox
 *  net.minecraft.world.gen.structure.StructureComponent
 *  net.minecraft.world.gen.structure.StructureMineshaftPieces$Corridor
 *  net.minecraft.world.gen.structure.StructureMineshaftStart
 *  net.minecraft.world.gen.structure.StructureStart
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.BlockLog;
import net.minecraft.block.BlockNewLog;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.MapGenMineshaft;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureMineshaftPieces;
import net.minecraft.world.gen.structure.StructureMineshaftStart;
import net.minecraft.world.gen.structure.StructureStart;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.world.ChunkGeneratorExtended;
import xy177.farmersfuturedelight.common.world.FFDWorldgenTerrain;
import xy177.farmersfuturedelight.common.worldgen.FFDStructureHooks;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public final class FFDMineshaftHooks {
    private static final ResourceLocation FUTURE_MC_CHAIN = new ResourceLocation("futuremc", "chain");
    private static final String YUNG_START_CLASS = "com.yungnickyoung.minecraft.bettermineshafts.world.MapGenBetterMineshaft$Start";
    private static final String YUNG_BIG_TUNNEL_CLASS = "com.yungnickyoung.minecraft.bettermineshafts.world.generator.pieces.BigTunnel";
    private static final String YUNG_SMALL_TUNNEL_CLASS = "com.yungnickyoung.minecraft.bettermineshafts.world.generator.pieces.SmallTunnel";
    private static final int YUNG_MAX_DOWN = 48;
    private static final int YUNG_MAX_UP = 64;
    private static final Map<String, Field> YUNG_FIELDS = new ConcurrentHashMap<String, Field>();

    private FFDMineshaftHooks() {
    }

    public static void adjustModernMineshaftHeight(StructureMineshaftStart start, World world, Random random, MapGenMineshaft.Type type, ChunkGeneratorExtended extendedGenerator) {
        FFDMineshaftHooks.adjustModernMineshaftHeight(start, world, random, type, (FFDWorldgenTerrain)extendedGenerator);
    }

    public static void adjustModernMineshaftHeight(StructureMineshaftStart start, World world, Random random, MapGenMineshaft.Type type, FFDWorldgenTerrain extendedGenerator) {
        int offset;
        if (start == null || world == null || random == null || !FFDHeightHooks.isExtended(world)) {
            return;
        }
        StructureBoundingBox bounds = start.func_75071_a();
        if (bounds == null) {
            return;
        }
        if (type == MapGenMineshaft.Type.MESA) {
            int centerX = bounds.field_78897_a + bounds.field_78893_d >> 1;
            int centerZ = bounds.field_78896_c + bounds.field_78892_f >> 1;
            int surface = extendedGenerator == null ? FFDStructureHooks.estimateModernSurfaceHeight(world, centerX, centerZ) : extendedGenerator.estimateModernSurfaceHeight(centerX, centerZ);
            int seaLevel = world.func_181545_F();
            int target = surface <= seaLevel ? seaLevel : seaLevel + random.nextInt(surface - seaLevel + 1);
            int centerY = bounds.field_78895_b + bounds.field_78894_e >> 1;
            offset = target - centerY;
        } else {
            int seaLevelMinusMargin = world.func_181545_F() - 10;
            int minimumMaxY = FFDHeightHooks.minY(world) + bounds.func_78882_c() + 1;
            int targetMaxY = minimumMaxY;
            if (targetMaxY < seaLevelMinusMargin) {
                targetMaxY += random.nextInt(seaLevelMinusMargin - targetMaxY);
            }
            offset = targetMaxY - bounds.field_78894_e;
        }
        bounds.func_78886_a(0, offset, 0);
        for (StructureComponent component : start.func_186161_c()) {
            component.func_181138_a(0, offset, 0);
        }
    }

    public static void addModernMineshaftSupports(StructureStart start, World world, StructureBoundingBox chunkBounds) {
        if (!FFDHeightHooks.isExtended(world) || start == null || chunkBounds == null) {
            return;
        }
        if (start instanceof StructureMineshaftStart) {
            for (StructureComponent component : start.func_186161_c()) {
                if (!(component instanceof StructureMineshaftPieces.Corridor)) continue;
                FFDMineshaftHooks.addModernCorridorSupports(component, world, chunkBounds);
            }
            return;
        }
        if (YUNG_START_CLASS.equals(start.getClass().getName())) {
            FFDMineshaftHooks.addYungMineshaftSupports(start, world, chunkBounds);
        }
    }

    private static void addYungMineshaftSupports(StructureStart start, World world, StructureBoundingBox chunkBounds) {
        for (StructureComponent component : start.func_186161_c()) {
            String className = component.getClass().getName();
            if (YUNG_BIG_TUNNEL_CLASS.equals(className)) {
                for (Integer support : FFDMineshaftHooks.readYungSupports(component, "bigSupports")) {
                    FFDMineshaftHooks.addYungSupport(component, world, chunkBounds, 1, support + 1, 4);
                    FFDMineshaftHooks.addYungSupport(component, world, chunkBounds, 7, support + 1, 4);
                }
                for (Integer support : FFDMineshaftHooks.readYungSupports(component, "smallSupports")) {
                    FFDMineshaftHooks.addYungSupport(component, world, chunkBounds, 2, support, 3);
                    FFDMineshaftHooks.addYungSupport(component, world, chunkBounds, 6, support, 3);
                }
                continue;
            }
            if (!YUNG_SMALL_TUNNEL_CLASS.equals(className)) continue;
            for (Integer support : FFDMineshaftHooks.readYungSupports(component, "supports")) {
                FFDMineshaftHooks.addYungSupport(component, world, chunkBounds, 1, support, 3);
                FFDMineshaftHooks.addYungSupport(component, world, chunkBounds, 3, support, 3);
            }
        }
    }

    private static void addYungSupport(StructureComponent component, World world, StructureBoundingBox chunkBounds, int localX, int localZ, int roofLocalY) {
        BlockPos floorAnchor = FFDMineshaftHooks.toWorldPos(component, localX, 0, localZ);
        if (!FFDMineshaftHooks.isInsideChunkXZ(chunkBounds, floorAnchor)) {
            return;
        }
        IBlockState anchorState = world.func_180495_p(floorAnchor);
        if (FFDMineshaftHooks.isStructureReplaceable(world, floorAnchor, anchorState)) {
            return;
        }
        IBlockState verticalState = world.func_180495_p(FFDMineshaftHooks.toWorldPos(component, localX, 1, localZ));
        SupportMaterial material = SupportMaterial.forStructure(anchorState, verticalState);
        BlockPos roofAnchor = FFDMineshaftHooks.toWorldPos(component, localX, roofLocalY, localZ);
        FFDMineshaftHooks.fillYungPillarDownOrChainUp(world, floorAnchor, roofAnchor, material, FFDMineshaftHooks.getChainState());
    }

    private static void fillYungPillarDownOrChainUp(World world, BlockPos floorAnchor, BlockPos roofAnchor, SupportMaterial material, IBlockState chainState) {
        boolean checkBelow = true;
        boolean checkAbove = chainState != null;
        int distance = 1;
        while (checkBelow || checkAbove) {
            if (checkBelow) {
                IBlockState belowState;
                boolean emptyBelow;
                BlockPos belowPos = floorAnchor.func_177979_c(distance);
                boolean bl = emptyBelow = FFDMineshaftHooks.isStructureReplaceable(world, belowPos, belowState = world.func_180495_p(belowPos)) && belowState.func_177230_c() != Blocks.field_150353_l && belowState.func_177230_c() != Blocks.field_150356_k;
                if (!emptyBelow && belowState.isSideSolid((IBlockAccess)world, belowPos, EnumFacing.UP)) {
                    FFDMineshaftHooks.fillColumn(world, floorAnchor.func_177958_n(), floorAnchor.func_177952_p(), floorAnchor.func_177956_o() - distance + 1, floorAnchor.func_177956_o(), material.logState);
                    return;
                }
                boolean bl2 = checkBelow = distance <= 48 && emptyBelow && belowPos.func_177956_o() > FFDHeightHooks.minY(world);
            }
            if (checkAbove) {
                IBlockState aboveState;
                BlockPos abovePos = roofAnchor.func_177981_b(distance);
                boolean emptyAbove = FFDMineshaftHooks.isStructureReplaceable(world, abovePos, aboveState = world.func_180495_p(abovePos));
                if (!emptyAbove && !(aboveState.func_177230_c() instanceof BlockFalling) && aboveState.isSideSolid((IBlockAccess)world, abovePos, EnumFacing.DOWN)) {
                    FFDMineshaftHooks.fillColumn(world, roofAnchor.func_177958_n(), roofAnchor.func_177952_p(), roofAnchor.func_177956_o() + 1, roofAnchor.func_177956_o() + distance, chainState);
                    return;
                }
                checkAbove = distance <= 64 && emptyAbove && abovePos.func_177956_o() < FFDHeightHooks.maxYExclusive(world);
            }
            ++distance;
        }
    }

    private static List<Integer> readYungSupports(StructureComponent component, String fieldName) {
        try {
            Object value;
            Field field = YUNG_FIELDS.get(FFDMineshaftHooks.fieldKey(component.getClass(), fieldName));
            if (field == null) {
                field = component.getClass().getDeclaredField(fieldName);
                field.setAccessible(true);
                Field previous = YUNG_FIELDS.putIfAbsent(FFDMineshaftHooks.fieldKey(component.getClass(), fieldName), field);
                if (previous != null) {
                    field = previous;
                }
            }
            if ((value = field.get(component)) instanceof List) {
                ArrayList<Integer> result = new ArrayList<Integer>();
                for (Object entry : (List)value) {
                    if (!(entry instanceof Number)) continue;
                    result.add(((Number)entry).intValue());
                }
                return result;
            }
        }
        catch (ReflectiveOperationException | RuntimeException exception) {
            // empty catch block
        }
        return Collections.emptyList();
    }

    private static String fieldKey(Class<?> type, String fieldName) {
        return type.getName() + '#' + fieldName;
    }

    public static void addModernCorridorSupports(StructureComponent corridor, World world, StructureBoundingBox chunkBounds) {
        if (!FFDHeightHooks.isExtended(world) || corridor == null || chunkBounds == null || corridor.func_74874_b() == null || corridor.func_186165_e() == null) {
            return;
        }
        StructureBoundingBox corridorBounds = corridor.func_74874_b();
        int length = (corridor.func_186165_e().func_176740_k() == EnumFacing.Axis.Z ? corridorBounds.func_78880_d() : corridorBounds.func_78883_b()) - 1;
        FFDMineshaftHooks.addDoubleSupport(corridor, world, chunkBounds, 2);
        if (length > 4) {
            FFDMineshaftHooks.addDoubleSupport(corridor, world, chunkBounds, length - 2);
        }
    }

    private static void addDoubleSupport(StructureComponent corridor, World world, StructureBoundingBox chunkBounds, int localZ) {
        FFDMineshaftHooks.addSupport(corridor, world, chunkBounds, 0, localZ);
        FFDMineshaftHooks.addSupport(corridor, world, chunkBounds, 2, localZ);
    }

    private static void addSupport(StructureComponent corridor, World world, StructureBoundingBox chunkBounds, int localX, int localZ) {
        BlockPos anchor = FFDMineshaftHooks.toWorldPos(corridor, localX, -1, localZ);
        if (!FFDMineshaftHooks.isInsideChunkXZ(chunkBounds, anchor)) {
            return;
        }
        IBlockState anchorState = world.func_180495_p(anchor);
        SupportMaterial material = SupportMaterial.forPlanks(anchorState);
        if (material == null) {
            return;
        }
        FFDMineshaftHooks.fillPillarDownOrChainUp(world, anchor, material, FFDMineshaftHooks.getChainState(), 20, 50);
    }

    private static void fillPillarDownOrChainUp(World world, BlockPos anchor, SupportMaterial material, IBlockState chainState, int maxDown, int maxUp) {
        boolean checkAbove;
        int anchorY = anchor.func_177956_o();
        int distance = 1;
        boolean checkBelow = true;
        boolean bl = checkAbove = chainState != null;
        while (checkBelow || checkAbove) {
            if (checkBelow) {
                IBlockState belowState;
                boolean emptyBelow;
                BlockPos belowPos = new BlockPos(anchor.func_177958_n(), anchorY - distance, anchor.func_177952_p());
                boolean bl2 = emptyBelow = FFDMineshaftHooks.isStructureReplaceable(world, belowPos, belowState = world.func_180495_p(belowPos)) && belowState.func_177230_c() != Blocks.field_150353_l && belowState.func_177230_c() != Blocks.field_150356_k;
                if (!emptyBelow && belowState.isSideSolid((IBlockAccess)world, belowPos, EnumFacing.UP)) {
                    FFDMineshaftHooks.fillColumn(world, anchor.func_177958_n(), anchor.func_177952_p(), anchorY - distance + 1, anchorY, material.logState);
                    return;
                }
                boolean bl3 = checkBelow = distance <= maxDown && emptyBelow && belowPos.func_177956_o() > FFDHeightHooks.minY(world);
            }
            if (checkAbove) {
                IBlockState aboveState;
                BlockPos abovePos = new BlockPos(anchor.func_177958_n(), anchorY + distance, anchor.func_177952_p());
                boolean emptyAbove = FFDMineshaftHooks.isStructureReplaceable(world, abovePos, aboveState = world.func_180495_p(abovePos));
                if (!emptyAbove && !(aboveState.func_177230_c() instanceof BlockFalling) && aboveState.isSideSolid((IBlockAccess)world, abovePos, EnumFacing.DOWN)) {
                    world.func_180501_a(anchor.func_177984_a(), material.fenceState, 2);
                    FFDMineshaftHooks.fillColumn(world, anchor.func_177958_n(), anchor.func_177952_p(), anchorY + 2, anchorY + distance, chainState);
                    return;
                }
                checkAbove = distance <= maxUp && emptyAbove && abovePos.func_177956_o() < FFDHeightHooks.maxYExclusive(world);
            }
            ++distance;
        }
    }

    private static void fillColumn(World world, int x, int z, int bottomInclusive, int topExclusive, IBlockState state) {
        for (int y = bottomInclusive; y < topExclusive; ++y) {
            world.func_180501_a(new BlockPos(x, y, z), state, 2);
        }
    }

    private static boolean isInsideChunkXZ(StructureBoundingBox chunkBounds, BlockPos pos) {
        return pos.func_177958_n() >= chunkBounds.field_78897_a && pos.func_177958_n() <= chunkBounds.field_78893_d && pos.func_177952_p() >= chunkBounds.field_78896_c && pos.func_177952_p() <= chunkBounds.field_78892_f;
    }

    private static boolean isStructureReplaceable(World world, BlockPos pos, IBlockState state) {
        Material material = state.func_185904_a();
        return material == Material.field_151579_a || material.func_76224_d() || state.func_177230_c().func_176200_f((IBlockAccess)world, pos);
    }

    private static IBlockState getChainState() {
        if (FFDItems.isIronChainEnabled()) {
            return FFDBlocks.IRON_CHAIN.func_176223_P();
        }
        Block externalChain = (Block)ForgeRegistries.BLOCKS.getValue(FUTURE_MC_CHAIN);
        return externalChain == null || externalChain == Blocks.field_150350_a ? null : externalChain.func_176223_P();
    }

    private static BlockPos toWorldPos(StructureComponent component, int x, int y, int z) {
        int worldZ;
        int worldX;
        StructureBoundingBox bounds = component.func_74874_b();
        EnumFacing facing = component.func_186165_e();
        switch (facing) {
            case NORTH: {
                worldX = bounds.field_78897_a + x;
                worldZ = bounds.field_78892_f - z;
                break;
            }
            case SOUTH: {
                worldX = bounds.field_78897_a + x;
                worldZ = bounds.field_78896_c + z;
                break;
            }
            case WEST: {
                worldX = bounds.field_78893_d - z;
                worldZ = bounds.field_78896_c + x;
                break;
            }
            case EAST: {
                worldX = bounds.field_78897_a + z;
                worldZ = bounds.field_78896_c + x;
                break;
            }
            default: {
                worldX = x;
                worldZ = z;
            }
        }
        return new BlockPos(worldX, bounds.field_78895_b + y, worldZ);
    }

    private static final class SupportMaterial {
        private final IBlockState logState;
        private final IBlockState fenceState;

        private SupportMaterial(IBlockState logState, IBlockState fenceState) {
            this.logState = logState;
            this.fenceState = fenceState;
        }

        private static SupportMaterial forPlanks(IBlockState state) {
            return state.func_177230_c() == Blocks.field_150344_f ? SupportMaterial.forStructure(state, Blocks.field_150350_a.func_176223_P()) : null;
        }

        private static SupportMaterial forStructure(IBlockState anchorState, IBlockState verticalState) {
            if (anchorState.func_177230_c() == Blocks.field_150344_f) {
                Block fence;
                BlockPlanks.EnumType type = (BlockPlanks.EnumType)anchorState.func_177229_b((IProperty)BlockPlanks.field_176383_a);
                Block log = type.ordinal() >= BlockPlanks.EnumType.ACACIA.ordinal() ? Blocks.field_150363_s : Blocks.field_150364_r;
                switch (type) {
                    case SPRUCE: {
                        fence = Blocks.field_180408_aP;
                        break;
                    }
                    case BIRCH: {
                        fence = Blocks.field_180404_aQ;
                        break;
                    }
                    case JUNGLE: {
                        fence = Blocks.field_180403_aR;
                        break;
                    }
                    case ACACIA: {
                        fence = Blocks.field_180405_aT;
                        break;
                    }
                    case DARK_OAK: {
                        fence = Blocks.field_180406_aS;
                        break;
                    }
                    default: {
                        fence = Blocks.field_180407_aO;
                    }
                }
                if (log == Blocks.field_150363_s) {
                    return new SupportMaterial(log.func_176223_P().func_177226_a((IProperty)BlockNewLog.field_176300_b, (Comparable)type).func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)BlockLog.EnumAxis.Y), fence.func_176223_P());
                }
                return new SupportMaterial(log.func_176223_P().func_177226_a((IProperty)BlockOldLog.field_176301_b, (Comparable)type).func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)BlockLog.EnumAxis.Y), fence.func_176223_P());
            }
            IBlockState supportState = verticalState.func_185904_a() == Material.field_151579_a || verticalState.func_185904_a().func_76224_d() ? anchorState : verticalState;
            return new SupportMaterial(anchorState, supportState);
        }
    }
}

