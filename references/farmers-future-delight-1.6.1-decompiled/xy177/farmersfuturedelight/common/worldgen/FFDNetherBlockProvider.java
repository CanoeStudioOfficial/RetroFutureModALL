/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraftforge.fml.common.registry.ForgeRegistries
 */
package xy177.farmersfuturedelight.common.worldgen;

import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;

public final class FFDNetherBlockProvider {
    private final IBlockState crimsonNylium = FFDNetherBlockProvider.resolve(FFDConfig.crimsonMode, FFDCompat.Feature.CRIMSON, FFDBlocks.CRIMSON_NYLIUM, "crimson_nylium");
    private final IBlockState crimsonFungus = FFDNetherBlockProvider.resolve(FFDConfig.crimsonMode, FFDCompat.Feature.CRIMSON, (Block)FFDBlocks.CRIMSON_FUNGUS, "crimson_fungus");
    private final IBlockState crimsonRoots = FFDNetherBlockProvider.resolve(FFDConfig.crimsonMode, FFDCompat.Feature.CRIMSON, (Block)FFDBlocks.CRIMSON_ROOTS, "crimson_roots");
    private final IBlockState weepingVines = FFDNetherBlockProvider.resolve(FFDConfig.crimsonMode, FFDCompat.Feature.CRIMSON, FFDBlocks.WEEPING_VINES, "weeping_vines");
    private final IBlockState weepingVinesPlant = FFDNetherBlockProvider.resolve(FFDConfig.crimsonMode, FFDCompat.Feature.CRIMSON, FFDBlocks.WEEPING_VINES_PLANT, "weeping_vines_plant");
    private final IBlockState warpedNylium = FFDNetherBlockProvider.resolve(FFDConfig.warpedMode, FFDCompat.Feature.WARPED, FFDBlocks.WARPED_NYLIUM, "warped_nylium");
    private final IBlockState warpedFungus = FFDNetherBlockProvider.resolve(FFDConfig.warpedMode, FFDCompat.Feature.WARPED, (Block)FFDBlocks.WARPED_FUNGUS, "warped_fungus");
    private final IBlockState warpedRoots = FFDNetherBlockProvider.resolve(FFDConfig.warpedMode, FFDCompat.Feature.WARPED, (Block)FFDBlocks.WARPED_ROOTS, "warped_roots");
    private final IBlockState netherSprouts = FFDNetherBlockProvider.resolve(FFDConfig.warpedMode, FFDCompat.Feature.WARPED, (Block)FFDBlocks.NETHER_SPROUTS, "nether_sprouts");
    private final IBlockState twistingVines = FFDNetherBlockProvider.resolve(FFDConfig.warpedMode, FFDCompat.Feature.WARPED, FFDBlocks.TWISTING_VINES, "twisting_vines");
    private final IBlockState twistingVinesPlant = FFDNetherBlockProvider.resolve(FFDConfig.warpedMode, FFDCompat.Feature.WARPED, FFDBlocks.TWISTING_VINES_PLANT, "twisting_vines_plant");
    private final IBlockState crimsonStem = FFDNetherBlockProvider.resolve(FFDConfig.crimsonWoodMode, FFDCompat.Feature.CRIMSON_WOOD, (Block)FFDBlocks.CRIMSON_STEM, "crimson_stem");
    private final IBlockState warpedStem = FFDNetherBlockProvider.resolve(FFDConfig.warpedWoodMode, FFDCompat.Feature.WARPED_WOOD, (Block)FFDBlocks.WARPED_STEM, "warped_stem");
    private final IBlockState netherWartBlock = Blocks.field_189878_dg.func_176223_P();
    private final IBlockState warpedWartBlock = FFDNetherBlockProvider.resolve(FFDConfig.warpedWoodMode, FFDCompat.Feature.WARPED_WOOD, FFDBlocks.WARPED_WART_BLOCK, "warped_wart_block");
    private final IBlockState shroomlight;

    private FFDNetherBlockProvider() {
        IBlockState crimsonLight = FFDNetherBlockProvider.resolve(FFDConfig.crimsonWoodMode, FFDCompat.Feature.CRIMSON_WOOD, FFDBlocks.SHROOMLIGHT, "shroomlight");
        this.shroomlight = crimsonLight != null ? crimsonLight : FFDNetherBlockProvider.resolve(FFDConfig.warpedWoodMode, FFDCompat.Feature.WARPED_WOOD, FFDBlocks.SHROOMLIGHT, "shroomlight");
    }

    public static FFDNetherBlockProvider get() {
        return Holder.INSTANCE;
    }

    public IBlockState nylium(boolean warped) {
        return warped ? this.warpedNylium : this.crimsonNylium;
    }

    public IBlockState fungus(boolean warped) {
        return warped ? this.warpedFungus : this.crimsonFungus;
    }

    public IBlockState roots(boolean warped) {
        return warped ? this.warpedRoots : this.crimsonRoots;
    }

    public IBlockState sprouts() {
        return this.netherSprouts;
    }

    public IBlockState vine(boolean warped, boolean tip) {
        if (warped) {
            return tip ? this.twistingVines : this.twistingVinesPlant;
        }
        return tip ? this.weepingVines : this.weepingVinesPlant;
    }

    public IBlockState stem(boolean warped) {
        return warped ? this.warpedStem : this.crimsonStem;
    }

    public IBlockState wart(boolean warped) {
        return warped ? this.warpedWartBlock : this.netherWartBlock;
    }

    public IBlockState shroomlight() {
        return this.shroomlight;
    }

    public boolean isNylium(IBlockState state) {
        return FFDNetherBlockProvider.matches(state, this.crimsonNylium) || FFDNetherBlockProvider.matches(state, this.warpedNylium);
    }

    public boolean isNylium(IBlockState state, boolean warped) {
        return FFDNetherBlockProvider.matches(state, this.nylium(warped));
    }

    public boolean isWart(IBlockState state, boolean warped) {
        return FFDNetherBlockProvider.matches(state, this.wart(warped));
    }

    public boolean isFungus(IBlockState state, boolean warped) {
        return FFDNetherBlockProvider.matches(state, this.fungus(warped));
    }

    public boolean isVine(IBlockState state, boolean warped) {
        return FFDNetherBlockProvider.matches(state, this.vine(warped, true)) || FFDNetherBlockProvider.matches(state, this.vine(warped, false));
    }

    @Nullable
    private static IBlockState resolve(FFDConfig.FeatureMode mode, FFDCompat.Feature feature, Block local, String path) {
        if (mode == FFDConfig.FeatureMode.DISABLED) {
            return null;
        }
        if (FFDCompat.isLocalBlockEnabled(mode, feature, local, path)) {
            return FFDNetherBlockProvider.isRegistered(local) ? local.func_176223_P() : null;
        }
        return FFDCompat.getExternalBlockState(feature, path);
    }

    private static boolean isRegistered(Block block) {
        return block.getRegistryName() != null && ForgeRegistries.BLOCKS.getValue(block.getRegistryName()) == block;
    }

    private static boolean matches(IBlockState state, @Nullable IBlockState target) {
        return target != null && state.func_177230_c() == target.func_177230_c();
    }

    private static final class Holder {
        private static final FFDNetherBlockProvider INSTANCE = new FFDNetherBlockProvider();

        private Holder() {
        }
    }
}

