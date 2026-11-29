/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockLog
 *  net.minecraft.block.BlockLog$EnumAxis
 *  net.minecraft.block.BlockOldLog
 *  net.minecraft.block.BlockPlanks$EnumType
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraft.world.gen.feature.WorldGenerator
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.ArrayList;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLog;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;
import xy177.farmersfuturedelight.common.block.BlockAzalea;
import xy177.farmersfuturedelight.common.worldgen.FFDLushCaveBlockProvider;
import xy177.farmersfuturedelight.core.FFDHeightHooks;

public class WorldGenAzaleaTree
extends WorldGenerator {
    public static final WorldGenAzaleaTree INSTANCE = new WorldGenAzaleaTree();

    private WorldGenAzaleaTree() {
        super(false);
    }

    public boolean func_180709_b(World world, Random random, BlockPos pos) {
        if (!WorldGenAzaleaTree.lushBlocks().hasAzalea()) {
            return false;
        }
        int height = 4 + random.nextInt(3);
        if (pos.func_177956_o() <= FFDHeightHooks.minY(world) || pos.func_177956_o() + height + 4 >= FFDHeightHooks.maxYExclusive(world) || !BlockAzalea.canGrowOn(world.func_180495_p(pos.func_177977_b()))) {
            return false;
        }
        EnumFacing bend = EnumFacing.func_176731_b((int)random.nextInt(4));
        ArrayList<BlockPos> logs = new ArrayList<BlockPos>();
        ArrayList<BlockPos> foliagePoints = new ArrayList<BlockPos>();
        BlockPos cursor = pos;
        int logHeight = height - 1;
        for (int index = 0; index <= logHeight; ++index) {
            if (index + 1 >= logHeight + random.nextInt(2)) {
                cursor = cursor.func_177972_a(bend);
            }
            logs.add(cursor);
            if (index >= 3) {
                foliagePoints.add(cursor);
            }
            cursor = cursor.func_177984_a();
        }
        int bendLength = 1 + random.nextInt(2);
        for (int index = 0; index <= bendLength; ++index) {
            logs.add(cursor);
            foliagePoints.add(cursor);
            cursor = cursor.func_177972_a(bend);
        }
        for (BlockPos logPos : logs) {
            if (WorldGenAzaleaTree.canReplace(world, logPos)) continue;
            return false;
        }
        if (WorldGenAzaleaTree.lushBlocks().hasRootedDirt()) {
            world.func_180501_a(pos.func_177977_b(), WorldGenAzaleaTree.lushBlocks().rootedDirt(), 2);
        }
        for (BlockPos logPos : logs) {
            world.func_180501_a(logPos, WorldGenAzaleaTree.oakLog(), 2);
        }
        for (BlockPos foliagePoint : foliagePoints) {
            WorldGenAzaleaTree.placeRandomFoliage(world, random, foliagePoint);
        }
        return true;
    }

    private static void placeRandomFoliage(World world, Random random, BlockPos origin) {
        for (int attempt = 0; attempt < 50; ++attempt) {
            BlockPos leavesPos = origin.func_177982_a(random.nextInt(3) - random.nextInt(3), random.nextInt(2) - random.nextInt(2), random.nextInt(3) - random.nextInt(3));
            if (!WorldGenAzaleaTree.canReplace(world, leavesPos)) continue;
            IBlockState leaves = random.nextInt(4) == 0 ? WorldGenAzaleaTree.lushBlocks().azaleaLeaves(true) : WorldGenAzaleaTree.lushBlocks().azaleaLeaves(false);
            world.func_180501_a(leavesPos, leaves, 2);
        }
    }

    private static IBlockState oakLog() {
        return Blocks.field_150364_r.func_176223_P().func_177226_a((IProperty)BlockOldLog.field_176301_b, (Comparable)BlockPlanks.EnumType.OAK).func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)BlockLog.EnumAxis.Y);
    }

    private static boolean canReplace(World world, BlockPos pos) {
        IBlockState state = world.func_180495_p(pos);
        Block block = state.func_177230_c();
        return state.func_185904_a() != Material.field_151586_h && (world.func_175623_d(pos) || block.func_176200_f((IBlockAccess)world, pos) || state.func_185904_a() == Material.field_151584_j || WorldGenAzaleaTree.lushBlocks().isHangingRoots(state) || WorldGenAzaleaTree.lushBlocks().isCaveVine(state));
    }

    private static FFDLushCaveBlockProvider lushBlocks() {
        return FFDLushCaveBlockProvider.get();
    }
}

