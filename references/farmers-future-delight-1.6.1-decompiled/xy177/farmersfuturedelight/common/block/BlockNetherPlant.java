/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.Block$EnumOffsetType
 *  net.minecraft.block.BlockBush
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.EnumPlantType
 */
package xy177.farmersfuturedelight.common.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.EnumPlantType;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.registry.FFDSounds;
import xy177.farmersfuturedelight.common.worldgen.FFDLushCaveBlockProvider;
import xy177.farmersfuturedelight.common.worldgen.FFDNetherBlockProvider;

public class BlockNetherPlant
extends BlockBush {
    private final AxisAlignedBB shape;
    private final boolean supportsMycelium;

    public BlockNetherPlant(String name) {
        this(name, 12.0, 13.0, false);
    }

    public BlockNetherPlant(String name, double width, double height) {
        this(name, width, height, false);
    }

    protected BlockNetherPlant(String name, double width, double height, boolean supportsMycelium) {
        super(Material.field_151585_k);
        double inset = (16.0 - width) / 32.0;
        this.shape = new AxisAlignedBB(inset, 0.0, inset, 1.0 - inset, height / 16.0, 1.0 - inset);
        this.supportsMycelium = supportsMycelium;
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.0f);
        this.func_149672_a(name.endsWith("_fungus") ? FFDSounds.FUNGUS : ("nether_sprouts".equals(name) ? FFDSounds.NETHER_SPROUTS : FFDSounds.ROOTS));
        this.func_149713_g(0);
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        return world.func_175623_d(pos) && BlockNetherPlant.canSustainNetherVegetation(world.func_180495_p(pos.func_177977_b()), this.supportsMycelium);
    }

    public boolean func_180671_f(World world, BlockPos pos, IBlockState state) {
        return BlockNetherPlant.canSustainNetherVegetation(world.func_180495_p(pos.func_177977_b()), this.supportsMycelium);
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
        return this.shape;
    }

    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }

    public Block.EnumOffsetType func_176218_Q() {
        return Block.EnumOffsetType.XZ;
    }

    public EnumPlantType getPlantType(IBlockAccess world, BlockPos pos) {
        return EnumPlantType.Nether;
    }

    public static boolean canSustainNylium(IBlockState state, boolean warped) {
        return FFDNetherBlockProvider.get().isNylium(state, warped);
    }

    public static boolean canSustainNetherVegetation(IBlockState state) {
        return BlockNetherPlant.canSustainNetherVegetation(state, false);
    }

    public static boolean canSustainNetherFungus(IBlockState state) {
        return BlockNetherPlant.canSustainNetherVegetation(state, true);
    }

    private static boolean canSustainNetherVegetation(IBlockState state, boolean supportsMycelium) {
        Block block = state.func_177230_c();
        return block == Blocks.field_150346_d || block == Blocks.field_150349_c || block == Blocks.field_150458_ak || FFDLushCaveBlockProvider.get().isMossBlock(state) || FFDLushCaveBlockProvider.get().isRootedDirt(state) || FFDNetherBlockProvider.get().isNylium(state) || supportsMycelium && block == Blocks.field_150391_bh;
    }
}

