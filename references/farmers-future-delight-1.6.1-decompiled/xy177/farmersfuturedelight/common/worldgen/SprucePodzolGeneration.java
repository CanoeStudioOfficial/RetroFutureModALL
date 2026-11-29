/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockDirt
 *  net.minecraft.block.BlockDirt$DirtType
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraftforge.oredict.OreDictionary
 */
package xy177.farmersfuturedelight.common.worldgen;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.oredict.OreDictionary;
import xy177.farmersfuturedelight.common.worldgen.FFDLushCaveBlockProvider;

public final class SprucePodzolGeneration {
    private static final IBlockState PODZOL = Blocks.field_150346_d.func_176223_P().func_177226_a((IProperty)BlockDirt.field_176386_a, (Comparable)BlockDirt.DirtType.PODZOL);

    private SprucePodzolGeneration() {
    }

    public static void decorate(World world, Random random, BlockPos origin) {
        for (int trunkX = 0; trunkX < 2; ++trunkX) {
            for (int trunkZ = 0; trunkZ < 2; ++trunkZ) {
                BlockPos trunk = origin.func_177982_a(trunkX, 0, trunkZ);
                SprucePodzolGeneration.placeCircle(world, trunk.func_177976_e().func_177978_c());
                SprucePodzolGeneration.placeCircle(world, trunk.func_177965_g(2).func_177978_c());
                SprucePodzolGeneration.placeCircle(world, trunk.func_177976_e().func_177970_e(2));
                SprucePodzolGeneration.placeCircle(world, trunk.func_177965_g(2).func_177970_e(2));
                for (int attempt = 0; attempt < 5; ++attempt) {
                    int offset = random.nextInt(64);
                    int offsetX = offset % 8;
                    int offsetZ = offset / 8;
                    if (offsetX != 0 && offsetX != 7 && offsetZ != 0 && offsetZ != 7) continue;
                    SprucePodzolGeneration.placeCircle(world, trunk.func_177982_a(-3 + offsetX, 0, -3 + offsetZ));
                }
            }
        }
    }

    private static void placeCircle(World world, BlockPos center) {
        for (int offsetX = -2; offsetX <= 2; ++offsetX) {
            block1: for (int offsetZ = -2; offsetZ <= 2; ++offsetZ) {
                if (Math.abs(offsetX) == 2 && Math.abs(offsetZ) == 2) continue;
                BlockPos column = center.func_177982_a(offsetX, 0, offsetZ);
                for (int offsetY = 2; offsetY >= -3; --offsetY) {
                    BlockPos target = column.func_177981_b(offsetY);
                    IBlockState state = world.func_180495_p(target);
                    if (SprucePodzolGeneration.canReplace(state)) {
                        world.func_180501_a(target, PODZOL, 3);
                        continue block1;
                    }
                    if (!world.func_175623_d(target) && offsetY < 0) continue block1;
                }
            }
        }
    }

    private static boolean canReplace(IBlockState state) {
        Block block = state.func_177230_c();
        FFDLushCaveBlockProvider provider = FFDLushCaveBlockProvider.get();
        if (block == Blocks.field_150349_c || block == Blocks.field_150346_d || block == Blocks.field_150391_bh || provider.isMossBlock(state) || provider.isRootedDirt(state)) {
            return true;
        }
        ItemStack stack = new ItemStack(block, 1, block.func_176201_c(state));
        if (stack.func_190926_b()) {
            return false;
        }
        for (int ore : OreDictionary.getOreIDs((ItemStack)stack)) {
            if (!"dirt".equals(OreDictionary.getOreName((int)ore))) continue;
            return true;
        }
        return false;
    }
}

