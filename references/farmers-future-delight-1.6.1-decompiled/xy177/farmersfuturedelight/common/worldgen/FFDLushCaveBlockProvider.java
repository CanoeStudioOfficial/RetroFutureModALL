/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Optional
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockDoublePlant$EnumBlockHalf
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.util.EnumFacing
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.common.worldgen;

import com.google.common.base.Optional;
import java.util.Collection;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.block.DripleafTilt;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;

public final class FFDLushCaveBlockProvider {
    private final IBlockState mossBlock = FFDLushCaveBlockProvider.resolve(FFDConfig.mossMode, FFDCompat.Feature.MOSS, FFDBlocks.MOSS_BLOCK, "moss_block");
    private final IBlockState mossCarpet = FFDLushCaveBlockProvider.resolve(FFDConfig.mossMode, FFDCompat.Feature.MOSS, FFDBlocks.MOSS_CARPET, "moss_carpet");
    private final IBlockState caveVines = FFDLushCaveBlockProvider.resolve(FFDConfig.glowBerryMode, FFDCompat.Feature.GLOW_BERRY, FFDBlocks.CAVE_VINES, "cave_vines");
    private final IBlockState caveVinesPlant = FFDLushCaveBlockProvider.resolve(FFDConfig.glowBerryMode, FFDCompat.Feature.GLOW_BERRY, FFDBlocks.CAVE_VINES_PLANT, "cave_vines_plant");
    private final IBlockState azalea = FFDLushCaveBlockProvider.resolve(FFDConfig.azaleaMode, FFDCompat.Feature.AZALEA, (Block)FFDBlocks.AZALEA, "azalea");
    private final IBlockState floweringAzalea = FFDLushCaveBlockProvider.resolve(FFDConfig.azaleaMode, FFDCompat.Feature.AZALEA, (Block)FFDBlocks.FLOWERING_AZALEA, "flowering_azalea");
    private final IBlockState azaleaLeaves = FFDLushCaveBlockProvider.resolve(FFDConfig.azaleaMode, FFDCompat.Feature.AZALEA, (Block)FFDBlocks.AZALEA_LEAVES, "azalea_leaves");
    private final IBlockState floweringAzaleaLeaves = FFDLushCaveBlockProvider.resolve(FFDConfig.azaleaMode, FFDCompat.Feature.AZALEA, (Block)FFDBlocks.FLOWERING_AZALEA_LEAVES, "flowering_azalea_leaves");
    private final IBlockState smallDripleaf = FFDLushCaveBlockProvider.resolve(FFDConfig.dripleafMode, FFDCompat.Feature.DRIPLEAF, FFDBlocks.SMALL_DRIPLEAF, "small_dripleaf");
    private final IBlockState bigDripleafStem = FFDLushCaveBlockProvider.resolve(FFDConfig.dripleafMode, FFDCompat.Feature.DRIPLEAF, FFDBlocks.BIG_DRIPLEAF_STEM, "big_dripleaf_stem");
    private final IBlockState bigDripleaf = FFDLushCaveBlockProvider.resolve(FFDConfig.dripleafMode, FFDCompat.Feature.DRIPLEAF, FFDBlocks.BIG_DRIPLEAF, "big_dripleaf");
    private final IBlockState bigDripleafWaterlogged;
    private final IBlockState rootedDirt;
    private final IBlockState hangingRoots;
    private final IBlockState sporeBlossom;

    private FFDLushCaveBlockProvider() {
        IBlockState externalWaterlogged = FFDLushCaveBlockProvider.externalState(FFDConfig.dripleafMode, FFDCompat.Feature.DRIPLEAF, "big_dripleaf_waterlogged");
        this.bigDripleafWaterlogged = FFDConfig.dripleafMode == FFDConfig.FeatureMode.DISABLED ? null : (FFDLushCaveBlockProvider.isRegistered(FFDBlocks.BIG_DRIPLEAF_WATERLOGGED) && FFDCompat.isLocalBlockEnabled(FFDConfig.dripleafMode, FFDCompat.Feature.DRIPLEAF, FFDBlocks.BIG_DRIPLEAF_WATERLOGGED, "big_dripleaf") ? FFDBlocks.BIG_DRIPLEAF_WATERLOGGED.func_176223_P() : (externalWaterlogged != null ? externalWaterlogged : this.bigDripleaf));
        this.rootedDirt = FFDLushCaveBlockProvider.resolve(FFDConfig.rootedDirtMode, FFDCompat.Feature.ROOTED_DIRT, FFDBlocks.ROOTED_DIRT, "rooted_dirt");
        this.hangingRoots = FFDLushCaveBlockProvider.resolve(FFDConfig.hangingRootsMode, FFDCompat.Feature.HANGING_ROOTS, FFDBlocks.HANGING_ROOTS, "hanging_roots");
        this.sporeBlossom = FFDLushCaveBlockProvider.resolve(FFDConfig.sporeBlossomMode, FFDCompat.Feature.SPORE_BLOSSOM, FFDBlocks.SPORE_BLOSSOM, "spore_blossom");
    }

    public static FFDLushCaveBlockProvider get() {
        return Holder.INSTANCE;
    }

    public boolean hasMoss() {
        return this.mossBlock != null && this.mossCarpet != null;
    }

    public boolean hasCaveVines() {
        return this.caveVines != null && this.caveVinesPlant != null;
    }

    public boolean hasAzalea() {
        return this.azalea != null && this.floweringAzalea != null && this.azaleaLeaves != null && this.floweringAzaleaLeaves != null;
    }

    public boolean hasDripleaf() {
        return this.smallDripleaf != null && this.bigDripleafStem != null && this.bigDripleaf != null;
    }

    public boolean hasRootedDirt() {
        return this.rootedDirt != null;
    }

    public boolean hasHangingRoots() {
        return this.hangingRoots != null;
    }

    public boolean hasSporeBlossom() {
        return this.sporeBlossom != null;
    }

    public IBlockState mossBlock() {
        return this.mossBlock;
    }

    public IBlockState mossCarpet() {
        return this.mossCarpet;
    }

    public IBlockState azalea(boolean flowering) {
        return flowering ? this.floweringAzalea : this.azalea;
    }

    public IBlockState azaleaLeaves(boolean flowering) {
        return flowering ? this.floweringAzaleaLeaves : this.azaleaLeaves;
    }

    public IBlockState rootedDirt() {
        return this.rootedDirt;
    }

    public IBlockState hangingRoots() {
        return this.hangingRoots;
    }

    public IBlockState sporeBlossom() {
        return this.sporeBlossom;
    }

    public IBlockState caveVines(boolean tip, boolean berries) {
        IBlockState state = tip ? this.caveVines : this.caveVinesPlant;
        state = FFDLushCaveBlockProvider.withProperty(state, "berries", Boolean.toString(berries));
        return berries ? FFDLushCaveBlockProvider.withLargestIntegerProperty(state, "age") : state;
    }

    public IBlockState smallDripleaf(EnumFacing facing, BlockDoublePlant.EnumBlockHalf half, boolean waterlogged) {
        IBlockState state = FFDLushCaveBlockProvider.withProperty(this.smallDripleaf, "facing", facing.func_176610_l());
        state = FFDLushCaveBlockProvider.withProperty(state, "half", half == BlockDoublePlant.EnumBlockHalf.LOWER ? "lower" : "upper");
        return FFDLushCaveBlockProvider.withProperty(state, "waterlogged", Boolean.toString(waterlogged));
    }

    public IBlockState bigDripleafStem(EnumFacing facing, boolean waterlogged) {
        IBlockState state = FFDLushCaveBlockProvider.withProperty(this.bigDripleafStem, "facing", facing.func_176610_l());
        return FFDLushCaveBlockProvider.withProperty(state, "waterlogged", Boolean.toString(waterlogged));
    }

    public IBlockState bigDripleaf(EnumFacing facing, boolean waterlogged) {
        IBlockState state = waterlogged ? this.bigDripleafWaterlogged : this.bigDripleaf;
        state = FFDLushCaveBlockProvider.withProperty(state, "facing", facing.func_176610_l());
        state = FFDLushCaveBlockProvider.withProperty(state, "tilt", DripleafTilt.NONE.func_176610_l());
        return FFDLushCaveBlockProvider.withProperty(state, "waterlogged", Boolean.toString(waterlogged));
    }

    public boolean isMossBlock(IBlockState state) {
        return FFDLushCaveBlockProvider.matches(state, this.mossBlock);
    }

    public boolean isRootedDirt(IBlockState state) {
        return FFDLushCaveBlockProvider.matches(state, this.rootedDirt);
    }

    public boolean isHangingRoots(IBlockState state) {
        return FFDLushCaveBlockProvider.matches(state, this.hangingRoots);
    }

    public boolean isCaveVine(IBlockState state) {
        return FFDLushCaveBlockProvider.matches(state, this.caveVines) || FFDLushCaveBlockProvider.matches(state, this.caveVinesPlant);
    }

    public boolean isSmallDripleaf(IBlockState state) {
        return FFDLushCaveBlockProvider.matches(state, this.smallDripleaf);
    }

    public boolean isBigDripleafStem(IBlockState state) {
        return FFDLushCaveBlockProvider.matches(state, this.bigDripleafStem);
    }

    public boolean isBigDripleaf(IBlockState state) {
        return FFDLushCaveBlockProvider.matches(state, this.bigDripleaf) || FFDLushCaveBlockProvider.matches(state, this.bigDripleafWaterlogged);
    }

    public boolean isFloweringAzalea(IBlockState state) {
        return FFDLushCaveBlockProvider.matches(state, this.floweringAzalea) || FFDLushCaveBlockProvider.matches(state, this.floweringAzaleaLeaves);
    }

    public boolean isSporeBlossom(IBlockState state) {
        return FFDLushCaveBlockProvider.matches(state, this.sporeBlossom);
    }

    @Nullable
    private static IBlockState resolve(FFDConfig.FeatureMode mode, FFDCompat.Feature feature, Block local, String ... externalPaths) {
        if (mode == FFDConfig.FeatureMode.DISABLED) {
            return null;
        }
        if (FFDCompat.isLocalBlockEnabled(mode, feature, local, externalPaths)) {
            return FFDLushCaveBlockProvider.isRegistered(local) ? local.func_176223_P() : null;
        }
        return FFDCompat.getExternalBlockState(feature, externalPaths);
    }

    @Nullable
    private static IBlockState externalState(FFDConfig.FeatureMode mode, FFDCompat.Feature feature, String ... paths) {
        return mode == FFDConfig.FeatureMode.AUTO ? FFDCompat.getExternalBlockState(feature, paths) : null;
    }

    private static boolean isRegistered(Block block) {
        return block.getRegistryName() != null && ForgeRegistries.BLOCKS.getValue(block.getRegistryName()) == block;
    }

    private static boolean matches(IBlockState state, @Nullable IBlockState target) {
        return target != null && state.func_177230_c() == target.func_177230_c();
    }

    private static IBlockState withProperty(@Nullable IBlockState state, String name, String value) {
        if (state == null) {
            return null;
        }
        for (IProperty property : state.func_177227_a()) {
            Optional parsed;
            if (!name.equals(property.func_177701_a()) || !(parsed = property.func_185929_b(value)).isPresent()) continue;
            return state.func_177226_a(property, (Comparable)parsed.get());
        }
        return state;
    }

    private static IBlockState withLargestIntegerProperty(IBlockState state, String name) {
        for (IProperty property : state.func_177227_a()) {
            if (!name.equals(property.func_177701_a())) continue;
            Collection values = property.func_177700_c();
            Comparable largest = null;
            for (Object value : values) {
                if (!(value instanceof Integer) || largest != null && (Integer)value <= (Integer)largest) continue;
                largest = (Comparable)value;
            }
            if (largest == null) continue;
            return state.func_177226_a(property, largest);
        }
        return state;
    }

    private static final class Holder {
        private static final FFDLushCaveBlockProvider INSTANCE = new FFDLushCaveBlockProvider();

        private Holder() {
        }
    }
}

