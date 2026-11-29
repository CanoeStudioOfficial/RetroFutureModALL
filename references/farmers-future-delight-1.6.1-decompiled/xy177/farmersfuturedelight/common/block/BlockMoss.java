/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockDoublePlant$EnumPlantType
 *  net.minecraft.block.BlockTallGrass
 *  net.minecraft.block.BlockTallGrass$EnumType
 *  net.minecraft.block.IGrowable
 *  net.minecraft.block.material.EnumPushReaction
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.IPlantable
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockTallGrass;
import net.minecraft.block.IGrowable;
import net.minecraft.block.material.EnumPushReaction;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.IPlantable;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.worldgen.FFDLushCaveBlockProvider;

public class BlockMoss
extends Block
implements IGrowable {
    private static final int VERTICAL_RANGE = 5;

    public BlockMoss() {
        super(Material.field_151577_b);
        this.setRegistryName("farmers_future_delight", "moss_block");
        this.func_149663_c("farmers_future_delight.moss_block");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.1f);
        this.func_149672_a(FFDSounds.MOSS);
    }

    public boolean func_176473_a(World world, BlockPos pos, IBlockState state, boolean isClient) {
        return FFDItems.isMossEnabled() && world.func_175623_d(pos.func_177984_a());
    }

    public boolean func_180670_a(World world, Random random, BlockPos pos, IBlockState state) {
        return FFDItems.isMossEnabled();
    }

    public void func_176474_b(World world, Random random, BlockPos pos, IBlockState state) {
        if (!this.func_176473_a(world, pos, state, false)) {
            return;
        }
        BlockPos origin = pos.func_177984_a();
        int xRadius = 2 + random.nextInt(2);
        int zRadius = 2 + random.nextInt(2);
        for (int offsetX = -xRadius; offsetX <= xRadius; ++offsetX) {
            boolean xEdge = Math.abs(offsetX) == xRadius;
            for (int offsetZ = -zRadius; offsetZ <= zRadius; ++offsetZ) {
                BlockPos ground;
                IBlockState groundState;
                BlockPos surface;
                boolean zEdge;
                boolean bl = zEdge = Math.abs(offsetZ) == zRadius;
                if (xEdge && zEdge || (xEdge || zEdge) && random.nextFloat() > 0.75f || (surface = BlockMoss.findSurface(world, origin.func_177982_a(offsetX, 0, offsetZ))) == null || !(groundState = world.func_180495_p(ground = surface.func_177977_b())).isSideSolid((IBlockAccess)world, ground, EnumFacing.UP) || !BlockMoss.isMossReplaceable(groundState)) continue;
                if (groundState.func_177230_c() != this) {
                    world.func_180501_a(ground, this.func_176223_P(), 2);
                }
                if (!(random.nextFloat() < 0.6f)) continue;
                BlockMoss.placeVegetation(world, random, surface);
            }
        }
    }

    private static BlockPos findSurface(World world, BlockPos start) {
        BlockPos cursor = start;
        int offset = 0;
        while (world.func_175623_d(cursor) && offset++ < 5) {
            cursor = cursor.func_177977_b();
        }
        offset = 0;
        while (!world.func_175623_d(cursor) && offset++ < 5) {
            cursor = cursor.func_177984_a();
        }
        return world.func_175623_d(cursor) ? cursor : null;
    }

    private static void placeVegetation(World world, Random random, BlockPos pos) {
        if (!world.func_175623_d(pos)) {
            return;
        }
        int roll = random.nextInt(96);
        FFDLushCaveBlockProvider blocks = FFDLushCaveBlockProvider.get();
        if (roll < 4) {
            IBlockState flowering = blocks.azalea(true);
            if (flowering != null && flowering.func_177230_c().func_176196_c(world, pos)) {
                world.func_180501_a(pos, flowering, 3);
            }
        } else if (roll < 11) {
            IBlockState azalea = blocks.azalea(false);
            if (azalea != null && azalea.func_177230_c().func_176196_c(world, pos)) {
                world.func_180501_a(pos, azalea, 3);
            }
        } else if (roll < 36) {
            IBlockState carpet = blocks.mossCarpet();
            if (carpet != null && carpet.func_177230_c().func_176196_c(world, pos)) {
                world.func_180501_a(pos, carpet, 3);
            }
        } else if (roll < 86) {
            world.func_180501_a(pos, Blocks.field_150329_H.func_176223_P().func_177226_a((IProperty)BlockTallGrass.field_176497_a, (Comparable)BlockTallGrass.EnumType.GRASS), 3);
        } else if (world.func_175623_d(pos.func_177984_a())) {
            Blocks.field_150398_cm.func_176491_a(world, pos, BlockDoublePlant.EnumPlantType.GRASS, 3);
        }
    }

    public static boolean isMossReplaceable(IBlockState state) {
        Block block = state.func_177230_c();
        FFDLushCaveBlockProvider blocks = FFDLushCaveBlockProvider.get();
        return block == Blocks.field_150348_b || block == Blocks.field_150346_d || block == Blocks.field_150349_c || block == Blocks.field_150391_bh || blocks.isRootedDirt(state) || blocks.isMossBlock(state) || blocks.isCaveVine(state);
    }

    public boolean canSustainPlant(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing direction, IPlantable plantable) {
        if (direction == EnumFacing.UP && (plantable == Blocks.field_150329_H || plantable == Blocks.field_150398_cm)) {
            return true;
        }
        return super.canSustainPlant(state, world, pos, direction, plantable);
    }

    public EnumPushReaction func_149656_h(IBlockState state) {
        return EnumPushReaction.DESTROY;
    }
}

