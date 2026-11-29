package com.canoestudio.retrofuturetrailsandtales;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import com.canoestudio.retrofuturecore.common.RFCCreativeTabs;
import com.canoestudio.retrofuturetrailsandtales.block.TrailsChiseledBookshelfBlock;
import com.canoestudio.retrofuturetrailsandtales.block.TrailsCherryLeaves;
import com.canoestudio.retrofuturetrailsandtales.block.TrailsCherrySaplingBlock;
import com.canoestudio.retrofuturetrailsandtales.block.TrailsDecoratedPotBlock;
import com.canoestudio.retrofuturetrailsandtales.block.TrailsBambooBlock;
import com.canoestudio.retrofuturetrailsandtales.block.TrailsBambooSaplingBlock;
import com.canoestudio.retrofuturetrailsandtales.block.TrailsHangingSignBlock;
import com.canoestudio.retrofuturetrailsandtales.block.TrailsPitcherCropBlock;
import com.canoestudio.retrofuturetrailsandtales.block.TrailsPinkPetalsBlock;
import com.canoestudio.retrofuturetrailsandtales.block.TrailsPitcherPlantBlock;
import com.canoestudio.retrofuturetrailsandtales.block.TrailsSnifferEggBlock;
import com.canoestudio.retrofuturetrailsandtales.block.TrailsSuspiciousBlock;
import com.canoestudio.retrofuturetrailsandtales.block.TrailsTorchflowerCropBlock;
import com.canoestudio.retrofuturetrailsandtales.block
        .TrailsWoodStandingSign;
import com.canoestudio.retrofuturetrailsandtales.block
        .TrailsWoodWallSign;
import com.canoestudio.retrofuturetrailsandtales.block
        .TrailsPiglinHeadBlock;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class TrailsBlocks {
    private static final List<Block> ALL = new ArrayList<>();

    public static final Block CHERRY_LOG =
            pillar("cherry_log", Material.WOOD, 2.0F, SoundType.WOOD);
    public static final Block CHERRY_WOOD =
            pillar("cherry_wood", Material.WOOD, 2.0F, SoundType.WOOD);
    public static final Block STRIPPED_CHERRY_LOG =
            pillar("stripped_cherry_log", Material.WOOD, 2.0F, SoundType.WOOD);
    public static final Block STRIPPED_CHERRY_WOOD =
            pillar("stripped_cherry_wood", Material.WOOD, 2.0F, SoundType.WOOD);
    public static final Block CHERRY_PLANKS =
            simple("cherry_planks", Material.WOOD, 2.0F, 3.0F, SoundType.WOOD);
    public static final Block CHERRY_STAIRS = stairs("cherry_stairs",
            CHERRY_PLANKS.getDefaultState(), SoundType.WOOD);
    public static final TrailsBlockTypes.HalfSlab CHERRY_SLAB =
            slab("cherry_slab", new TrailsBlockTypes.HalfSlab(Material.WOOD,
                    SoundType.WOOD), SoundType.WOOD);
    public static final TrailsBlockTypes.DoubleSlab CHERRY_DOUBLE_SLAB =
            doubleSlab("cherry_double_slab",
                    new TrailsBlockTypes.DoubleSlab(Material.WOOD, SoundType.WOOD),
                    SoundType.WOOD);
    public static final Block CHERRY_FENCE = setup(
            new TrailsBlockTypes.WoodFence(SoundType.WOOD), "cherry_fence",
            2.0F, 3.0F, SoundType.WOOD);
    public static final Block CHERRY_FENCE_GATE = setup(
            new TrailsBlockTypes.WoodFenceGate(SoundType.WOOD),
            "cherry_fence_gate", 2.0F, 3.0F, SoundType.WOOD);
    public static final Block CHERRY_DOOR = setup(
            new TrailsBlockTypes.DoorBlock(SoundType.WOOD), "cherry_door",
            3.0F, 3.0F, SoundType.WOOD);
    public static final Block CHERRY_TRAPDOOR = setup(
            new TrailsBlockTypes.TrapDoorBlock(SoundType.WOOD),
            "cherry_trapdoor", 3.0F, 3.0F, SoundType.WOOD);
    public static final Block CHERRY_BUTTON = setup(
            new TrailsBlockTypes.TrailsButton(), "cherry_button",
            0.5F, 0.5F, SoundType.WOOD);
    public static final Block CHERRY_PRESSURE_PLATE = setup(
            new TrailsBlockTypes.TrailsPressurePlate(),
            "cherry_pressure_plate", 0.5F, 0.5F, SoundType.WOOD);
    public static final Block CHERRY_LEAVES = setup(
            new TrailsCherryLeaves(),
            "cherry_leaves", 0.2F, 0.2F, TrailsSounds.CHERRY_LEAVES);
    public static final Block CHERRY_SAPLING = setup(
            new TrailsCherrySaplingBlock(),
            "cherry_sapling", 0.0F, 0.0F, SoundType.PLANT);
    public static final Block PINK_PETALS = setup(
            new TrailsPinkPetalsBlock(), "pink_petals",
            0.0F, 0.0F, SoundType.PLANT);

    public static final Block BAMBOO = setup(new TrailsBambooBlock(),
            "bamboo", 1.0F, 1.0F, TrailsSounds.BAMBOO);
    public static final Block BAMBOO_SAPLING =
            setup(new TrailsBambooSaplingBlock(),
                    "bamboo_sapling", 1.0F, 1.0F,
                    TrailsSounds.BAMBOO_SAPLING);
    public static final Block BAMBOO_BLOCK =
            pillar("bamboo_block", Material.WOOD, 2.0F, SoundType.WOOD);
    public static final Block STRIPPED_BAMBOO_BLOCK =
            pillar("stripped_bamboo_block", Material.WOOD, 2.0F, SoundType.WOOD);
    public static final Block BAMBOO_PLANKS =
            simple("bamboo_planks", Material.WOOD, 2.0F, 3.0F, SoundType.WOOD);
    public static final Block BAMBOO_MOSAIC =
            simple("bamboo_mosaic", Material.WOOD, 2.0F, 3.0F, SoundType.WOOD);
    public static final Block BAMBOO_STAIRS = stairs("bamboo_stairs",
            BAMBOO_PLANKS.getDefaultState(), SoundType.WOOD);
    public static final Block BAMBOO_MOSAIC_STAIRS = stairs("bamboo_mosaic_stairs",
            BAMBOO_MOSAIC.getDefaultState(), SoundType.WOOD);
    public static final TrailsBlockTypes.HalfSlab BAMBOO_SLAB =
            slab("bamboo_slab", new TrailsBlockTypes.HalfSlab(Material.WOOD,
                    SoundType.WOOD), SoundType.WOOD);
    public static final TrailsBlockTypes.DoubleSlab BAMBOO_DOUBLE_SLAB =
            doubleSlab("bamboo_double_slab",
                    new TrailsBlockTypes.DoubleSlab(Material.WOOD, SoundType.WOOD),
                    SoundType.WOOD);
    public static final TrailsBlockTypes.HalfSlab BAMBOO_MOSAIC_SLAB =
            slab("bamboo_mosaic_slab", new TrailsBlockTypes.HalfSlab(
                    Material.WOOD, SoundType.WOOD), SoundType.WOOD);
    public static final TrailsBlockTypes.DoubleSlab BAMBOO_MOSAIC_DOUBLE_SLAB =
            doubleSlab("bamboo_mosaic_double_slab",
                    new TrailsBlockTypes.DoubleSlab(Material.WOOD, SoundType.WOOD),
                    SoundType.WOOD);
    public static final Block BAMBOO_FENCE = setup(
            new TrailsBlockTypes.WoodFence(SoundType.WOOD), "bamboo_fence",
            2.0F, 3.0F, SoundType.WOOD);
    public static final Block BAMBOO_FENCE_GATE = setup(
            new TrailsBlockTypes.WoodFenceGate(SoundType.WOOD),
            "bamboo_fence_gate", 2.0F, 3.0F, SoundType.WOOD);
    public static final Block BAMBOO_DOOR = setup(
            new TrailsBlockTypes.DoorBlock(SoundType.WOOD), "bamboo_door",
            3.0F, 3.0F, SoundType.WOOD);
    public static final Block BAMBOO_TRAPDOOR = setup(
            new TrailsBlockTypes.TrapDoorBlock(SoundType.WOOD),
            "bamboo_trapdoor", 3.0F, 3.0F, SoundType.WOOD);
    public static final Block BAMBOO_BUTTON = setup(
            new TrailsBlockTypes.TrailsButton(), "bamboo_button",
            0.5F, 0.5F, SoundType.WOOD);
    public static final Block BAMBOO_PRESSURE_PLATE = setup(
            new TrailsBlockTypes.TrailsPressurePlate(),
            "bamboo_pressure_plate", 0.5F, 0.5F, SoundType.WOOD);

    public static final Block DECORATED_POT = setup(
            new TrailsDecoratedPotBlock(),
            "decorated_pot", 0.0F, 0.0F, SoundType.STONE);
    public static final Block CHISELED_BOOKSHELF = setup(
            new TrailsChiseledBookshelfBlock(),
            "chiseled_bookshelf", 1.5F, 3.0F, SoundType.WOOD);
    public static final Block SUSPICIOUS_SAND = setup(
            new TrailsSuspiciousBlock("suspicious_sand", Blocks.SAND,
                    net.minecraft.block.material.MapColor.SAND,
                    SoundType.SAND,
                    TrailsSounds.BRUSH_SAND,
                    TrailsSounds.BRUSH_SAND_COMPLETE),
            "suspicious_sand", 0.25F, 0.25F, SoundType.SAND);
    public static final Block SUSPICIOUS_GRAVEL = setup(
            new TrailsSuspiciousBlock("suspicious_gravel", Blocks.GRAVEL,
                    net.minecraft.block.material.MapColor.STONE,
                    SoundType.GROUND,
                    TrailsSounds.BRUSH_GRAVEL,
                    TrailsSounds.BRUSH_GRAVEL_COMPLETE),
            "suspicious_gravel", 0.25F, 0.25F, SoundType.GROUND);
    public static final Block TORCHFLOWER_CROP = noItem(setup(
            new TrailsTorchflowerCropBlock(),
            "torchflower_crop", 0.0F, 0.0F, SoundType.PLANT));
    public static final Block PITCHER_CROP = noItem(setup(
            new TrailsPitcherCropBlock(),
            "pitcher_crop", 0.0F, 0.0F, SoundType.PLANT));
    public static final Block TORCHFLOWER = setup(
            new TrailsBlockTypes.PlantBlock(SoundType.PLANT),
            "torchflower", 0.0F, 0.0F, SoundType.PLANT);
    public static final Block PITCHER_PLANT = setup(
            new TrailsPitcherPlantBlock(),
            "pitcher_plant", 0.0F, 0.0F, SoundType.PLANT);
    public static final Block SNIFFER_EGG = setup(new TrailsSnifferEggBlock(),
            "sniffer_egg", 0.5F, 0.5F, SoundType.GROUND);
    public static final Block PIGLIN_HEAD = setup(
            new TrailsPiglinHeadBlock(),
            "piglin_head", 1.0F, 1.0F, SoundType.STONE);
    public static final Block POTTED_CHERRY_SAPLING = noItem(simple(
            "potted_cherry_sapling", Material.CIRCUITS, 0.0F, 0.0F,
            SoundType.STONE));
    public static final Block POTTED_TORCHFLOWER = noItem(simple(
            "potted_torchflower", Material.CIRCUITS, 0.0F, 0.0F,
            SoundType.STONE));
    public static final Block POTTED_BAMBOO = noItem(simple(
            "potted_bamboo", Material.CIRCUITS, 0.0F, 0.0F,
            SoundType.STONE));

    public static final Block[] OAK_HANGING_SIGNS =
            hangingPair("oak", SoundType.WOOD);
    public static final Block[] SPRUCE_HANGING_SIGNS =
            hangingPair("spruce", SoundType.WOOD);
    public static final Block[] BIRCH_HANGING_SIGNS =
            hangingPair("birch", SoundType.WOOD);
    public static final Block[] JUNGLE_HANGING_SIGNS =
            hangingPair("jungle", SoundType.WOOD);
    public static final Block[] ACACIA_HANGING_SIGNS =
            hangingPair("acacia", SoundType.WOOD);
    public static final Block[] DARK_OAK_HANGING_SIGNS =
            hangingPair("dark_oak", SoundType.WOOD);
    public static final Block[] MANGROVE_HANGING_SIGNS =
            hangingPair("mangrove", SoundType.WOOD);
    public static final Block[] CHERRY_HANGING_SIGNS =
            hangingPair("cherry", SoundType.WOOD);
    public static final Block[] BAMBOO_HANGING_SIGNS =
            hangingPair("bamboo", SoundType.WOOD);
    public static final Block[] CRIMSON_HANGING_SIGNS =
            hangingPair("crimson", SoundType.WOOD);
    public static final Block[] WARPED_HANGING_SIGNS =
            hangingPair("warped", SoundType.WOOD);
    public static final TrailsWoodStandingSign CHERRY_SIGN =
            sign("cherry");
    public static final TrailsWoodWallSign CHERRY_WALL_SIGN =
            wallSign("cherry");
    public static final TrailsWoodStandingSign BAMBOO_SIGN =
            sign("bamboo");
    public static final TrailsWoodWallSign BAMBOO_WALL_SIGN =
            wallSign("bamboo");

    private TrailsBlocks() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void register(RegistryEvent.Register<Block> event) {
        for (Block block : ALL) {
            block.setCreativeTab(RFCCreativeTabs.forBlock(block));
            if (!event.getRegistry().containsKey(block.getRegistryName())) {
                event.getRegistry().register(block);
            }
        }
    }

    public static List<Block> all() {
        return Collections.unmodifiableList(ALL);
    }

    public static boolean hasItem(Block block) {
        return block != CHERRY_DOUBLE_SLAB && block != BAMBOO_DOUBLE_SLAB
                && block != BAMBOO_MOSAIC_DOUBLE_SLAB
                && block != TORCHFLOWER_CROP && block != PITCHER_CROP
                && block != POTTED_CHERRY_SAPLING
                && block != POTTED_TORCHFLOWER && block != POTTED_BAMBOO
                && !isWallHangingSign(block)
                && block != CHERRY_WALL_SIGN
                && block != BAMBOO_WALL_SIGN;
    }

    private static Block simple(String name, Material material, float hardness,
                                float resistance, SoundType sound) {
        Block block = new SimpleTrailsBlock(material, sound);
        block.setRegistryName(Tags.MOD_ID, name);
        block.setTranslationKey(Tags.MOD_ID + "." + name);
        block.setCreativeTab(CreativeTabs.MISC);
        block.setHardness(hardness);
        block.setResistance(resistance);
        ALL.add(block);
        return block;
    }

    private static Block pillar(String name, Material material, float hardness,
                                SoundType sound) {
        return setup(new TrailsBlockTypes.PillarBlock(material, sound),
                name, hardness, hardness, sound);
    }

    private static Block stairs(String name, IBlockState base, SoundType sound) {
        return setup(new TrailsBlockTypes.StairsBlock(base, sound), name,
                2.0F, 3.0F, sound);
    }

    private static TrailsBlockTypes.HalfSlab slab(String name,
            TrailsBlockTypes.HalfSlab block, SoundType sound) {
        return setup(block, name, 2.0F, 3.0F, sound);
    }

    private static TrailsBlockTypes.DoubleSlab doubleSlab(String name,
            TrailsBlockTypes.DoubleSlab block, SoundType sound) {
        setup(block, name, 2.0F, 3.0F, sound).setCreativeTab(null);
        return block;
    }

    private static <T extends Block> T setup(T block, String name, float hardness,
                                             float resistance, SoundType sound) {
        block.setRegistryName(Tags.MOD_ID, name);
        block.setTranslationKey(Tags.MOD_ID + "." + name);
        block.setCreativeTab(CreativeTabs.MISC);
        block.setHardness(hardness);
        block.setResistance(resistance);
        ALL.add(block);
        return block;
    }

    private static <T extends Block> T noItem(T block) {
        block.setCreativeTab(null);
        return block;
    }

    private static Block[] hangingPair(String wood, SoundType sound) {
        TrailsHangingSignBlock ceiling =
                setup(new TrailsHangingSignBlock.Ceiling(wood, sound),
                        wood + "_hanging_sign", 1.0F, 1.0F, sound);
        TrailsHangingSignBlock wall =
                noItem(setup(new TrailsHangingSignBlock.Wall(wood, sound),
                        wood + "_wall_hanging_sign",
                        1.0F, 1.0F, sound));
        return new Block[] {ceiling, wall};
    }

    private static TrailsWoodStandingSign sign(String wood) {
        return setup(new TrailsWoodStandingSign(wood),
                wood + "_sign", 1.0F, 1.0F, SoundType.WOOD);
    }

    private static TrailsWoodWallSign wallSign(String wood) {
        return noItem(setup(new TrailsWoodWallSign(wood),
                wood + "_wall_sign", 1.0F, 1.0F, SoundType.WOOD));
    }

    private static boolean isWallHangingSign(Block block) {
        return block instanceof TrailsHangingSignBlock
                && ((TrailsHangingSignBlock) block).isWall();
    }

    private static final class SimpleTrailsBlock extends Block {
        private SimpleTrailsBlock(Material material, SoundType sound) {
            super(material);
            setSoundType(sound);
        }
    }
}
