package com.canoestudio.retrofuturecore.common.block;

import net.minecraft.block.BlockBush;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

import com.canoestudio.retrofuturecore.RetrofutureCore;
import com.canoestudio.retrofuturecore.common.RFCCreativeTab;
import com.canoestudio.retrofuturecore.common.registry.RFCSounds;
import com.canoestudio.retrofuturecore.common.worldgen.RFCLushCaveBlockProvider;
import com.canoestudio.retrofuturecore.common.worldgen.RFCNetherBlockProvider;

public class BlockNetherPlant extends BlockBush {
    private final AxisAlignedBB shape;
    private final boolean supportsMycelium;

    public BlockNetherPlant(String name) {
        this(name, 12.0D, 13.0D, false);
    }

    public BlockNetherPlant(String name, double width, double height) {
        this(name, width, height, false);
    }

    protected BlockNetherPlant(String name, double width, double height,
                               boolean supportsMycelium) {
        super(Material.PLANTS);
        double inset = (16.0D - width) / 32.0D;
        this.shape = new AxisAlignedBB(inset, 0.0D, inset,
                1.0D - inset, height / 16.0D, 1.0D - inset);
        this.supportsMycelium = supportsMycelium;
        setRegistryName(com.canoestudio.retrofuturecore.api.netherupdate.NetherUpdateContentSupport.MODID, name);
        setTranslationKey(com.canoestudio.retrofuturecore.api.netherupdate.NetherUpdateContentSupport.MODID + "." + name);
        setCreativeTab(RFCCreativeTab.INSTANCE);
        setHardness(0.0F);
        setSoundType(name.endsWith("_fungus") ? RFCSounds.FUNGUS
                : "nether_sprouts".equals(name) ? RFCSounds.NETHER_SPROUTS : RFCSounds.ROOTS);
        setLightOpacity(0);
    }

    @Override
    public boolean canPlaceBlockAt(World world, BlockPos pos) {
        return world.isAirBlock(pos)
                && canSustainNetherVegetation(world.getBlockState(pos.down()), supportsMycelium);
    }

    @Override
    public boolean canBlockStay(World world, BlockPos pos, IBlockState state) {
        return canSustainNetherVegetation(world.getBlockState(pos.down()), supportsMycelium);
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess source, BlockPos pos) {
        return shape;
    }

    @Override
    public BlockRenderLayer getRenderLayer() {
        return BlockRenderLayer.CUTOUT;
    }

    @Override
    public EnumOffsetType getOffsetType() {
        return EnumOffsetType.XZ;
    }

    @Override
    public net.minecraftforge.common.EnumPlantType getPlantType(net.minecraft.world.IBlockAccess world,
                                                                 BlockPos pos) {
        return net.minecraftforge.common.EnumPlantType.Nether;
    }

    public static boolean canSustainNylium(IBlockState state, boolean warped) {
        return RFCNetherBlockProvider.get().isNylium(state, warped);
    }

    public static boolean canSustainNetherVegetation(IBlockState state) {
        return canSustainNetherVegetation(state, false);
    }

    public static boolean canSustainNetherFungus(IBlockState state) {
        return canSustainNetherVegetation(state, true);
    }

    private static boolean canSustainNetherVegetation(IBlockState state,
                                                        boolean supportsMycelium) {
        net.minecraft.block.Block block = state.getBlock();
        return block == net.minecraft.init.Blocks.DIRT
                || block == net.minecraft.init.Blocks.GRASS
                || block == net.minecraft.init.Blocks.FARMLAND
                || RFCLushCaveBlockProvider.get().isMossBlock(state)
                || RFCLushCaveBlockProvider.get().isRootedDirt(state)
                || RFCNetherBlockProvider.get().isNylium(state)
                || supportsMycelium && block == net.minecraft.init.Blocks.MYCELIUM;
    }
}
