package com.canoestudio.retrofuturecore.common.worldgen;

import java.util.Collection;

import javax.annotation.Nullable;

import com.google.common.base.Optional;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import com.canoestudio.retrofuturecore.common.RFCCompat;
import com.canoestudio.retrofuturecore.common.RFCConfig;
import com.canoestudio.retrofuturecore.common.block.BlockBigDripleaf;
import com.canoestudio.retrofuturecore.common.block.BlockBigDripleafStem;
import com.canoestudio.retrofuturecore.common.block.BlockSmallDripleaf;
import com.canoestudio.retrofuturecore.common.block.DripleafTilt;
import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;

public final class RFCLushCaveBlockProvider {
    private final IBlockState mossBlock;
    private final IBlockState mossCarpet;
    private final IBlockState caveVines;
    private final IBlockState caveVinesPlant;
    private final IBlockState azalea;
    private final IBlockState floweringAzalea;
    private final IBlockState azaleaLeaves;
    private final IBlockState floweringAzaleaLeaves;
    private final IBlockState smallDripleaf;
    private final IBlockState bigDripleafStem;
    private final IBlockState bigDripleaf;
    private final IBlockState bigDripleafWaterlogged;
    private final IBlockState rootedDirt;
    private final IBlockState hangingRoots;
    private final IBlockState sporeBlossom;

    private RFCLushCaveBlockProvider() {
        mossBlock = resolve(RFCConfig.mossMode, RFCCompat.Feature.MOSS,
                RFCBlocks.MOSS_BLOCK, "moss_block");
        mossCarpet = resolve(RFCConfig.mossMode, RFCCompat.Feature.MOSS,
                RFCBlocks.MOSS_CARPET, "moss_carpet");
        caveVines = resolve(RFCConfig.glowBerryMode, RFCCompat.Feature.GLOW_BERRY,
                RFCBlocks.CAVE_VINES, "cave_vines");
        caveVinesPlant = resolve(RFCConfig.glowBerryMode, RFCCompat.Feature.GLOW_BERRY,
                RFCBlocks.CAVE_VINES_PLANT, "cave_vines_plant");
        azalea = resolve(RFCConfig.azaleaMode, RFCCompat.Feature.AZALEA,
                RFCBlocks.AZALEA, "azalea");
        floweringAzalea = resolve(RFCConfig.azaleaMode, RFCCompat.Feature.AZALEA,
                RFCBlocks.FLOWERING_AZALEA, "flowering_azalea");
        azaleaLeaves = resolve(RFCConfig.azaleaMode, RFCCompat.Feature.AZALEA,
                RFCBlocks.AZALEA_LEAVES, "azalea_leaves");
        floweringAzaleaLeaves = resolve(RFCConfig.azaleaMode, RFCCompat.Feature.AZALEA,
                RFCBlocks.FLOWERING_AZALEA_LEAVES, "flowering_azalea_leaves");
        smallDripleaf = resolve(RFCConfig.dripleafMode, RFCCompat.Feature.DRIPLEAF,
                RFCBlocks.SMALL_DRIPLEAF, "small_dripleaf");
        bigDripleafStem = resolve(RFCConfig.dripleafMode, RFCCompat.Feature.DRIPLEAF,
                RFCBlocks.BIG_DRIPLEAF_STEM, "big_dripleaf_stem");
        bigDripleaf = resolve(RFCConfig.dripleafMode, RFCCompat.Feature.DRIPLEAF,
                RFCBlocks.BIG_DRIPLEAF, "big_dripleaf");
        IBlockState externalWaterlogged = externalState(RFCConfig.dripleafMode,
                RFCCompat.Feature.DRIPLEAF, "big_dripleaf_waterlogged");
        bigDripleafWaterlogged = RFCConfig.dripleafMode == RFCConfig.FeatureMode.DISABLED
                ? null : isRegistered(RFCBlocks.BIG_DRIPLEAF_WATERLOGGED)
                && RFCCompat.isLocalBlockEnabled(RFCConfig.dripleafMode,
                        RFCCompat.Feature.DRIPLEAF, RFCBlocks.BIG_DRIPLEAF_WATERLOGGED,
                        "big_dripleaf")
                ? RFCBlocks.BIG_DRIPLEAF_WATERLOGGED.getDefaultState()
                : externalWaterlogged != null ? externalWaterlogged : bigDripleaf;
        rootedDirt = resolve(RFCConfig.rootedDirtMode, RFCCompat.Feature.ROOTED_DIRT,
                RFCBlocks.ROOTED_DIRT, "rooted_dirt");
        hangingRoots = resolve(RFCConfig.hangingRootsMode, RFCCompat.Feature.HANGING_ROOTS,
                RFCBlocks.HANGING_ROOTS, "hanging_roots");
        sporeBlossom = resolve(RFCConfig.sporeBlossomMode, RFCCompat.Feature.SPORE_BLOSSOM,
                RFCBlocks.SPORE_BLOSSOM, "spore_blossom");
    }

    public static RFCLushCaveBlockProvider get() {
        return Holder.INSTANCE;
    }

    public boolean hasMoss() {
        return mossBlock != null && mossCarpet != null;
    }

    public boolean hasCaveVines() {
        return caveVines != null && caveVinesPlant != null;
    }

    public boolean hasAzalea() {
        return azalea != null && floweringAzalea != null
                && azaleaLeaves != null && floweringAzaleaLeaves != null;
    }

    public boolean hasDripleaf() {
        return smallDripleaf != null && bigDripleafStem != null && bigDripleaf != null;
    }

    public boolean hasRootedDirt() {
        return rootedDirt != null;
    }

    public boolean hasHangingRoots() {
        return hangingRoots != null;
    }

    public boolean hasSporeBlossom() {
        return sporeBlossom != null;
    }

    public IBlockState mossBlock() {
        return mossBlock;
    }

    public IBlockState mossCarpet() {
        return mossCarpet;
    }

    public IBlockState azalea(boolean flowering) {
        return flowering ? floweringAzalea : azalea;
    }

    public IBlockState azaleaLeaves(boolean flowering) {
        return flowering ? floweringAzaleaLeaves : azaleaLeaves;
    }

    public IBlockState rootedDirt() {
        return rootedDirt;
    }

    public IBlockState hangingRoots() {
        return hangingRoots;
    }

    public IBlockState sporeBlossom() {
        return sporeBlossom;
    }

    public IBlockState caveVines(boolean tip, boolean berries) {
        IBlockState state = tip ? caveVines : caveVinesPlant;
        state = withProperty(state, "berries", Boolean.toString(berries));
        return berries ? withLargestIntegerProperty(state, "age") : state;
    }

    public IBlockState smallDripleaf(EnumFacing facing, BlockDoublePlant.EnumBlockHalf half,
                                     boolean waterlogged) {
        IBlockState state = withProperty(smallDripleaf, "facing", facing.getName());
        state = withProperty(state, "half", half == BlockDoublePlant.EnumBlockHalf.LOWER
                ? "lower" : "upper");
        return withProperty(state, "waterlogged", Boolean.toString(waterlogged));
    }

    public IBlockState bigDripleafStem(EnumFacing facing, boolean waterlogged) {
        IBlockState state = withProperty(bigDripleafStem, "facing", facing.getName());
        return withProperty(state, "waterlogged", Boolean.toString(waterlogged));
    }

    public IBlockState bigDripleaf(EnumFacing facing, boolean waterlogged) {
        IBlockState state = waterlogged ? bigDripleafWaterlogged : bigDripleaf;
        state = withProperty(state, "facing", facing.getName());
        state = withProperty(state, "tilt", DripleafTilt.NONE.getName());
        return withProperty(state, "waterlogged", Boolean.toString(waterlogged));
    }

    public boolean isMossBlock(IBlockState state) {
        return matches(state, mossBlock);
    }

    public boolean isRootedDirt(IBlockState state) {
        return matches(state, rootedDirt);
    }

    public boolean isHangingRoots(IBlockState state) {
        return matches(state, hangingRoots);
    }

    public boolean isCaveVine(IBlockState state) {
        return matches(state, caveVines) || matches(state, caveVinesPlant);
    }

    public boolean isSmallDripleaf(IBlockState state) {
        return matches(state, smallDripleaf);
    }

    public boolean isBigDripleafStem(IBlockState state) {
        return matches(state, bigDripleafStem);
    }

    public boolean isBigDripleaf(IBlockState state) {
        return matches(state, bigDripleaf) || matches(state, bigDripleafWaterlogged);
    }

    public boolean isFloweringAzalea(IBlockState state) {
        return matches(state, floweringAzalea) || matches(state, floweringAzaleaLeaves);
    }

    public boolean isSporeBlossom(IBlockState state) {
        return matches(state, sporeBlossom);
    }

    @Nullable
    private static IBlockState resolve(RFCConfig.FeatureMode mode, RFCCompat.Feature feature,
                                       Block local, String... externalPaths) {
        if (mode == RFCConfig.FeatureMode.DISABLED) {
            return null;
        }
        if (RFCCompat.isLocalBlockEnabled(mode, feature, local, externalPaths)) {
            return isRegistered(local) ? local.getDefaultState() : null;
        }
        return RFCCompat.getExternalBlockState(feature, externalPaths);
    }

    @Nullable
    private static IBlockState externalState(RFCConfig.FeatureMode mode,
                                              RFCCompat.Feature feature,
                                              String... paths) {
        return mode == RFCConfig.FeatureMode.AUTO
                ? RFCCompat.getExternalBlockState(feature, paths) : null;
    }

    private static boolean isRegistered(Block block) {
        return block.getRegistryName() != null
                && ForgeRegistries.BLOCKS.getValue(block.getRegistryName()) == block;
    }

    private static boolean matches(IBlockState state, @Nullable IBlockState target) {
        return target != null && state.getBlock() == target.getBlock();
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static IBlockState withProperty(@Nullable IBlockState state, String name,
                                            String value) {
        if (state == null) {
            return null;
        }
        for (IProperty property : state.getPropertyKeys()) {
            if (!name.equals(property.getName())) {
                continue;
            }
            Optional parsed = property.parseValue(value);
            if (parsed.isPresent()) {
                return state.withProperty(property, (Comparable) parsed.get());
            }
        }
        return state;
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static IBlockState withLargestIntegerProperty(IBlockState state, String name) {
        for (IProperty property : state.getPropertyKeys()) {
            if (!name.equals(property.getName())) {
                continue;
            }
            Collection values = property.getAllowedValues();
            Comparable largest = null;
            for (Object value : values) {
                if (value instanceof Integer && (largest == null
                        || ((Integer) value) > ((Integer) largest))) {
                    largest = (Comparable) value;
                }
            }
            if (largest != null) {
                return state.withProperty(property, largest);
            }
        }
        return state;
    }

    private static final class Holder {
        private static final RFCLushCaveBlockProvider INSTANCE =
                new RFCLushCaveBlockProvider();
    }
}
