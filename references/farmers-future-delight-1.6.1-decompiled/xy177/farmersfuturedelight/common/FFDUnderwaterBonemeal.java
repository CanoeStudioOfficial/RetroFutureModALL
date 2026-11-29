/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockBush
 *  net.minecraft.block.BlockLiquid
 *  net.minecraft.block.IGrowable
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumFacing$Plane
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common;

import java.util.ArrayList;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.IGrowable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.block.BlockCoralWallFan;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.worldgen.WorldGenCoralReefs;

public final class FFDUnderwaterBonemeal {
    private FFDUnderwaterBonemeal() {
    }

    public static EnumActionResult onItemUse(EnumActionResult original, EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing face) {
        if (original != EnumActionResult.PASS) {
            return original;
        }
        ItemStack stack = player.func_184586_b(hand);
        BlockPos target = pos.func_177972_a(face);
        if (!(stack.func_77973_b() == Items.field_151100_aR && stack.func_77960_j() == 15 && player.func_175151_a(target, face, stack) && world.func_175660_a(player, target) && world.func_180495_p(pos).isSideSolid((IBlockAccess)world, pos, face) && FFDUnderwaterBonemeal.grow(stack, world, target, face))) {
            return original;
        }
        if (!world.field_72995_K) {
            world.func_175718_b(2005, target, 0);
            world.func_184133_a(null, target, FFDSounds.BONE_MEAL_USE, SoundCategory.BLOCKS, 1.0f, 1.0f);
        }
        return EnumActionResult.SUCCESS;
    }

    public static boolean grow(ItemStack stack, World world, BlockPos origin, EnumFacing face) {
        if (!(FFDItems.isBlockRegistered((Block)FFDBlocks.SEAGRASS) && FFDItems.isSeagrassEnabled() && world.func_175667_e(origin) && FFDUnderwaterBonemeal.isFullWater(world.func_180495_p(origin)))) {
            return false;
        }
        if (world.field_72995_K) {
            return true;
        }
        ArrayList<IBlockState> underwaterPlants = new ArrayList<IBlockState>();
        ArrayList<IBlockState> wallCorals = new ArrayList<IBlockState>();
        underwaterPlants.add(FFDBlocks.SEAGRASS.func_176223_P());
        Block[][] blockArrayArray = new Block[][]{FFDBlocks.CORALS, FFDBlocks.CORAL_FANS, FFDBlocks.CORAL_WALL_FANS};
        int n = blockArrayArray.length;
        for (int i = 0; i < n; ++i) {
            Block[] group;
            for (Block block : group = blockArrayArray[i]) {
                IBlockState wet;
                if (!FFDItems.isBlockRegistered(block) || (wet = WaterloggedBlockApi.withWaterlogged(block.func_176223_P(), true)) == null) continue;
                underwaterPlants.add(wet);
                if (!(block instanceof BlockCoralWallFan)) continue;
                wallCorals.add(wet);
            }
        }
        Random random = world.field_73012_v;
        block2: for (int attempt = 0; attempt < 128; ++attempt) {
            BlockPos target = origin;
            IBlockState growth = FFDBlocks.SEAGRASS.func_176223_P();
            for (int step = 0; step < attempt / 16; ++step) {
                if (!world.func_175667_e(target = target.func_177982_a(random.nextInt(3) - 1, (random.nextInt(3) - 1) * random.nextInt(3) / 2, random.nextInt(3) - 1)) || world.func_180495_p(target).func_185917_h()) continue block2;
            }
            if (WorldGenCoralReefs.isWarmOceanClimate(world, target.func_177958_n(), target.func_177952_p())) {
                if (attempt == 0 && face != null && face.func_176740_k().func_176722_c()) {
                    if (!wallCorals.isEmpty()) {
                        growth = ((IBlockState)wallCorals.get(random.nextInt(wallCorals.size()))).func_177226_a((IProperty)BlockCoralWallFan.FACING, (Comparable)face);
                    }
                } else if (random.nextInt(4) == 0) {
                    growth = (IBlockState)underwaterPlants.get(random.nextInt(underwaterPlants.size()));
                }
            }
            if (growth.func_177230_c() instanceof BlockCoralWallFan) {
                for (int rotation = 0; !FFDUnderwaterBonemeal.canPlace(world, target, growth) && rotation < 4; ++rotation) {
                    growth = growth.func_177226_a((IProperty)BlockCoralWallFan.FACING, (Comparable)EnumFacing.Plane.HORIZONTAL.func_179518_a(random));
                }
            }
            if (!FFDUnderwaterBonemeal.canPlace(world, target, growth)) continue;
            IBlockState current = world.func_180495_p(target);
            if (FFDUnderwaterBonemeal.isFullWater(current)) {
                world.func_180501_a(target, growth, 3);
                continue;
            }
            if (current.func_177230_c() != FFDBlocks.SEAGRASS || !((IGrowable)current.func_177230_c()).func_176473_a(world, target, current, false) || random.nextInt(10) != 0) continue;
            ((IGrowable)current.func_177230_c()).func_176474_b(world, random, target, current);
        }
        stack.func_190918_g(1);
        return true;
    }

    private static boolean canPlace(World world, BlockPos pos, IBlockState state) {
        return state.func_177230_c() instanceof BlockCoralWallFan ? state.func_177230_c().func_176198_a(world, pos, (EnumFacing)state.func_177229_b((IProperty)BlockCoralWallFan.FACING)) : (state.func_177230_c() instanceof BlockBush ? ((BlockBush)state.func_177230_c()).func_180671_f(world, pos, state) : state.func_177230_c().func_176196_c(world, pos));
    }

    private static boolean isFullWater(IBlockState state) {
        return !(state.func_177230_c() != Blocks.field_150355_j && state.func_177230_c() != Blocks.field_150358_i || (Integer)state.func_177229_b((IProperty)BlockLiquid.field_176367_b) != 0 && (Integer)state.func_177229_b((IProperty)BlockLiquid.field_176367_b) < 8);
    }
}

