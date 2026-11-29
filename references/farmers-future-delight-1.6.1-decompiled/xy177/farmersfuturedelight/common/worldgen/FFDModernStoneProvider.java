/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Optional
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockSilverfish
 *  net.minecraft.block.BlockSilverfish$EnumType
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.ResourceLocation
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package xy177.farmersfuturedelight.common.worldgen;

import com.google.common.base.Optional;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSilverfish;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import xy177.farmersfuturedelight.common.FFDCompat;
import xy177.farmersfuturedelight.common.FFDConfig;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;

public final class FFDModernStoneProvider {
    private static final Logger LOGGER = LogManager.getLogger((String)"FFD Modern Stone Provider");
    private static final boolean TRACE = Boolean.getBoolean("ffd.worldgen.traceStoneProvider");
    private final Block[] deepBaseBlocks;
    private final IBlockState deepslate;
    private final IBlockState tuff;
    private final IBlockState coalOre;
    private final IBlockState ironOre;
    private final IBlockState copperOre;
    private final IBlockState goldOre;
    private final IBlockState redstoneOre;
    private final IBlockState lapisOre;
    private final IBlockState diamondOre;
    private final IBlockState emeraldOre;
    private final IBlockState infestedDeepslate;
    private final IBlockState rawIronBlock;
    private final IBlockState rawCopperBlock;
    private final IBlockState normalCopperOre;
    private final IBlockState dripstoneBlock;
    private final IBlockState pointedDripstone;

    public FFDModernStoneProvider() {
        boolean localDeepslate = FFDItems.isBlockRegistered((Block)FFDBlocks.DEEPSLATE);
        boolean localCopper = FFDItems.isBlockRegistered(FFDBlocks.COPPER_ORE);
        this.deepslate = FFDModernStoneProvider.resolve(FFDConfig.deepslateMode, FFDCompat.Feature.DEEPSLATE, (Block)FFDBlocks.DEEPSLATE, "deepslate");
        this.tuff = FFDModernStoneProvider.resolve(FFDConfig.deepslateMode, FFDCompat.Feature.DEEPSLATE, FFDBlocks.TUFF, "tuff");
        this.coalOre = FFDModernStoneProvider.deepOre(FFDBlocks.DEEPSLATE_COAL_ORE, Blocks.field_150365_q, "deepslate_coal_ore");
        this.ironOre = FFDModernStoneProvider.deepOre(FFDBlocks.DEEPSLATE_IRON_ORE, Blocks.field_150366_p, "deepslate_iron_ore");
        this.normalCopperOre = FFDModernStoneProvider.resolve(FFDConfig.copperMode, FFDCompat.Feature.COPPER, FFDBlocks.COPPER_ORE, "copper_ore");
        this.copperOre = this.deepCopperOre(localDeepslate, localCopper);
        this.goldOre = FFDModernStoneProvider.deepOre(FFDBlocks.DEEPSLATE_GOLD_ORE, Blocks.field_150352_o, "deepslate_gold_ore");
        this.redstoneOre = FFDModernStoneProvider.deepOre(FFDBlocks.DEEPSLATE_REDSTONE_ORE, Blocks.field_150450_ax, "deepslate_redstone_ore");
        this.lapisOre = FFDModernStoneProvider.deepOre(FFDBlocks.DEEPSLATE_LAPIS_ORE, Blocks.field_150369_x, "deepslate_lapis_ore");
        this.diamondOre = FFDModernStoneProvider.deepOre(FFDBlocks.DEEPSLATE_DIAMOND_ORE, Blocks.field_150482_ag, "deepslate_diamond_ore");
        this.emeraldOre = FFDModernStoneProvider.deepOre(FFDBlocks.DEEPSLATE_EMERALD_ORE, Blocks.field_150412_bA, "deepslate_emerald_ore");
        IBlockState externalInfested = FFDModernStoneProvider.externalState(FFDConfig.deepslateMode, FFDCompat.Feature.DEEPSLATE, "infested_deepslate");
        this.infestedDeepslate = FFDItems.isBlockRegistered((Block)FFDBlocks.INFESTED_DEEPSLATE) ? FFDBlocks.INFESTED_DEEPSLATE.func_176223_P() : (externalInfested != null ? externalInfested : Blocks.field_150418_aU.func_176223_P().func_177226_a((IProperty)BlockSilverfish.field_176378_a, (Comparable)BlockSilverfish.EnumType.STONE));
        this.rawIronBlock = FFDModernStoneProvider.resolve(FFDConfig.rawOreMode, FFDCompat.Feature.RAW_ORE, FFDBlocks.RAW_IRON_BLOCK, "raw_iron_block");
        this.rawCopperBlock = FFDModernStoneProvider.resolve(FFDConfig.copperMode, FFDCompat.Feature.COPPER, FFDBlocks.RAW_COPPER_BLOCK, "raw_copper_block");
        this.dripstoneBlock = FFDModernStoneProvider.resolve(FFDConfig.dripstoneMode, FFDCompat.Feature.DRIPSTONE, FFDBlocks.DRIPSTONE_BLOCK, "dripstone_block");
        this.pointedDripstone = FFDModernStoneProvider.resolve(FFDConfig.dripstoneMode, FFDCompat.Feature.DRIPSTONE, (Block)FFDBlocks.POINTED_DRIPSTONE, "pointed_dripstone");
        this.deepBaseBlocks = FFDModernStoneProvider.blocksOf(this.deepslate, this.tuff);
        if (TRACE) {
            LOGGER.info("FFD_MODERN_STONES deepslate={} tuff={} coal={} iron={} copper={} gold={} redstone={} lapis={} diamond={} emerald={} infested={} raw_iron={} raw_copper={} normal_copper={}", new Object[]{FFDModernStoneProvider.id(this.deepslate), FFDModernStoneProvider.id(this.tuff), FFDModernStoneProvider.id(this.coalOre), FFDModernStoneProvider.id(this.ironOre), FFDModernStoneProvider.id(this.copperOre), FFDModernStoneProvider.id(this.goldOre), FFDModernStoneProvider.id(this.redstoneOre), FFDModernStoneProvider.id(this.lapisOre), FFDModernStoneProvider.id(this.diamondOre), FFDModernStoneProvider.id(this.emeraldOre), FFDModernStoneProvider.id(this.infestedDeepslate), FFDModernStoneProvider.id(this.rawIronBlock), FFDModernStoneProvider.id(this.rawCopperBlock), FFDModernStoneProvider.id(this.normalCopperOre)});
        }
    }

    public static FFDModernStoneProvider get() {
        return Holder.INSTANCE;
    }

    @Nullable
    public IBlockState deepslate() {
        return this.deepslate;
    }

    @Nullable
    public IBlockState tuff() {
        return this.tuff;
    }

    public IBlockState coalOre() {
        return this.coalOre;
    }

    public IBlockState ironOre() {
        return this.ironOre;
    }

    @Nullable
    public IBlockState copperOre() {
        return this.copperOre;
    }

    public IBlockState goldOre() {
        return this.goldOre;
    }

    public IBlockState redstoneOre() {
        return this.redstoneOre;
    }

    public IBlockState lapisOre() {
        return this.lapisOre;
    }

    public IBlockState diamondOre() {
        return this.diamondOre;
    }

    public IBlockState emeraldOre() {
        return this.emeraldOre;
    }

    public IBlockState infestedDeepslate() {
        return this.infestedDeepslate;
    }

    @Nullable
    public IBlockState rawIronBlock() {
        return this.rawIronBlock;
    }

    @Nullable
    public IBlockState rawCopperBlock() {
        return this.rawCopperBlock;
    }

    @Nullable
    public IBlockState normalCopperOre() {
        return this.normalCopperOre;
    }

    @Nullable
    public IBlockState dripstoneBlock() {
        return this.dripstoneBlock;
    }

    @Nullable
    public IBlockState pointedDripstone(EnumFacing direction, String thickness) {
        if (this.pointedDripstone == null) {
            return null;
        }
        IBlockState state = FFDModernStoneProvider.withProperty(this.pointedDripstone, "vertical_direction", direction.func_176610_l());
        return FFDModernStoneProvider.withProperty(state, "thickness", thickness);
    }

    public boolean isDripstoneBlock(IBlockState state) {
        return this.dripstoneBlock != null && state.func_177230_c() == this.dripstoneBlock.func_177230_c();
    }

    public boolean isPointedDripstone(IBlockState state) {
        return this.pointedDripstone != null && state.func_177230_c() == this.pointedDripstone.func_177230_c();
    }

    public boolean isDeepBase(IBlockState state) {
        Block block = state.func_177230_c();
        for (Block deepBase : this.deepBaseBlocks) {
            if (block != deepBase) continue;
            return true;
        }
        return false;
    }

    public boolean isDeepslateBase(IBlockState state) {
        return this.deepslate != null && state.func_177230_c() == this.deepslate.func_177230_c();
    }

    private IBlockState deepCopperOre(boolean localDeepslate, boolean localCopper) {
        if (this.normalCopperOre == null) {
            return null;
        }
        if (FFDItems.isBlockRegistered(FFDBlocks.DEEPSLATE_COPPER_ORE)) {
            return FFDBlocks.DEEPSLATE_COPPER_ORE.func_176223_P();
        }
        IBlockState external = FFDModernStoneProvider.externalState(FFDConfig.deepslateMode, FFDCompat.Feature.DEEPSLATE, "deepslate_copper_ore");
        if (external == null) {
            external = FFDModernStoneProvider.externalState(FFDConfig.copperMode, FFDCompat.Feature.COPPER, "deepslate_copper_ore");
        }
        return external != null ? external : this.normalCopperOre();
    }

    private static IBlockState deepOre(Block local, Block fallback, String path) {
        if (FFDItems.isBlockRegistered(local)) {
            return local.func_176223_P();
        }
        IBlockState external = FFDModernStoneProvider.externalState(FFDConfig.deepslateMode, FFDCompat.Feature.DEEPSLATE, path);
        return external != null ? external : fallback.func_176223_P();
    }

    private static Block[] blocksOf(IBlockState ... states) {
        Block[] blocks = new Block[states.length];
        int count = 0;
        for (IBlockState state : states) {
            if (state == null) continue;
            Block block = state.func_177230_c();
            boolean duplicate = false;
            for (int index = 0; index < count; ++index) {
                duplicate |= blocks[index] == block;
            }
            if (duplicate) continue;
            blocks[count++] = block;
        }
        Block[] result = new Block[count];
        System.arraycopy(blocks, 0, result, 0, count);
        return result;
    }

    @Nullable
    private static IBlockState resolve(FFDConfig.FeatureMode mode, FFDCompat.Feature feature, Block local, String ... externalPaths) {
        if (mode == FFDConfig.FeatureMode.DISABLED) {
            return null;
        }
        if (FFDCompat.isLocalBlockEnabled(mode, feature, local, externalPaths)) {
            return local.func_176223_P();
        }
        return FFDCompat.getExternalBlockState(feature, externalPaths);
    }

    @Nullable
    private static IBlockState externalState(FFDConfig.FeatureMode mode, FFDCompat.Feature feature, String ... paths) {
        return mode == FFDConfig.FeatureMode.AUTO ? FFDCompat.getExternalBlockState(feature, paths) : null;
    }

    public boolean hasDeepBase() {
        return this.deepslate != null;
    }

    public boolean hasTuff() {
        return this.tuff != null;
    }

    public boolean hasCopperOre() {
        return this.normalCopperOre() != null;
    }

    public IBlockState oreFor(DeepOre ore) {
        switch (ore) {
            case COAL: {
                return this.coalOre;
            }
            case IRON: {
                return this.ironOre;
            }
            case COPPER: {
                return this.copperOre;
            }
            case GOLD: {
                return this.goldOre;
            }
            case REDSTONE: {
                return this.redstoneOre;
            }
            case LAPIS: {
                return this.lapisOre;
            }
            case DIAMOND: {
                return this.diamondOre;
            }
            case EMERALD: {
                return this.emeraldOre;
            }
            case INFESTED: {
                return this.infestedDeepslate;
            }
        }
        throw new IllegalArgumentException("Unknown deep ore " + (Object)((Object)ore));
    }

    @Nullable
    public static IBlockState optionalState(String ... ids) {
        for (String id : ids) {
            ResourceLocation key = new ResourceLocation(id);
            Block block = (Block)Block.field_149771_c.func_82594_a((Object)key);
            if (block == null || !key.equals(Block.field_149771_c.func_177774_c((Object)block))) continue;
            return block.func_176223_P();
        }
        return null;
    }

    private static String id(@Nullable IBlockState state) {
        return state == null ? "none" : String.valueOf(Block.field_149771_c.func_177774_c((Object)state.func_177230_c()));
    }

    private static IBlockState withProperty(IBlockState state, String name, String value) {
        for (IProperty property : state.func_177227_a()) {
            Optional parsed;
            if (!name.equals(property.func_177701_a()) || !(parsed = property.func_185929_b(value)).isPresent()) continue;
            return state.func_177226_a(property, (Comparable)parsed.get());
        }
        return state;
    }

    private static final class Holder {
        private static final FFDModernStoneProvider INSTANCE = new FFDModernStoneProvider();

        private Holder() {
        }
    }

    public static enum DeepOre {
        COAL,
        IRON,
        COPPER,
        GOLD,
        REDSTONE,
        LAPIS,
        DIAMOND,
        EMERALD,
        INFESTED;

    }
}

