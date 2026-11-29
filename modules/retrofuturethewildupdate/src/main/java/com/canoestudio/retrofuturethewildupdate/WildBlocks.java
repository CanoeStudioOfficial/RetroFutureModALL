package com.canoestudio.retrofuturethewildupdate;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import net.minecraft.block.Block;
import net.minecraft.block.BlockStandingSign;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.BlockWallSign;
import net.minecraft.block.BlockFire;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import com.canoestudio.retrofuturecore.common.RFCCreativeTabs;
import com.canoestudio.retrofuturecore.common.block.BlockFutureStone;
import com.canoestudio.retrofuturecore.common.registry.RFCBlocks;
import com.canoestudio.retrofuturethewildupdate.block.WildSculkCatalystBlock;
import com.canoestudio.retrofuturethewildupdate.block.WildSculkSensorBlock;
import com.canoestudio.retrofuturethewildupdate.block.WildSculkShriekerBlock;
import com.canoestudio.retrofuturethewildupdate.block.WildSculkVeinBlock;
import com.canoestudio.retrofuturethewildupdate.block.WildFrogspawnBlock;
import com.canoestudio.retrofuturethewildupdate.block.WildMangroveLeaves;
import com.canoestudio.retrofuturethewildupdate.block.WildMangrovePropagule;
import com.canoestudio.retrofuturethewildupdate.block.WildMangroveRoots;
import com.canoestudio.retrofuturethewildupdate.block.WildMudBlock;
import com.canoestudio.retrofuturethewildupdate.block.WildReinforcedDeepslateBlock;
import com.canoestudio.retrofuturethewildupdate.block.WildSculkBlock;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class WildBlocks {
    private static final List<Block> ALL = new ArrayList<>();

    public static final Block HONEY_BLOCK = Blocks.SLIME_BLOCK;
    public static final WildSculkBlock SCULK = setup(
            new WildSculkBlock(1),
            "sculk", 0.2F, 0.33333334F, WildSounds.SCULK);
    public static final Block CHISELED_SOULSHALE =
            new BlockFutureStone(Tags.MOD_ID, "chiseled_soulshale",
                    2.0F, 6.0F, WildSounds.CHISELED_SOULSHALE);
    public static final WildSculkVeinBlock SCULK_VEIN = setup(
            new WildSculkVeinBlock(0),
            "sculk_vein", 0.2F, 0.33333334F, WildSounds.SCULK_VEIN);
    public static final WildSculkVeinBlock SCULK_VEIN_1 = noItem(setup(
            new WildSculkVeinBlock(1),
            "sculk_vein_1", 0.2F, 0.33333334F, WildSounds.SCULK_VEIN));
    public static final WildSculkVeinBlock SCULK_VEIN_2 = noItem(setup(
            new WildSculkVeinBlock(2),
            "sculk_vein_2", 0.2F, 0.33333334F, WildSounds.SCULK_VEIN));
    public static final WildSculkVeinBlock SCULK_VEIN_3 = noItem(setup(
            new WildSculkVeinBlock(3),
            "sculk_vein_3", 0.2F, 0.33333334F, WildSounds.SCULK_VEIN));
    public static final WildSculkVeinBlock[] SCULK_VEINS = {
            SCULK_VEIN, SCULK_VEIN_1, SCULK_VEIN_2, SCULK_VEIN_3
    };

    static {
        ALL.add(CHISELED_SOULSHALE);
        SCULK_VEIN_1.setTranslationKey(Tags.MOD_ID + ".sculk_vein");
        SCULK_VEIN_2.setTranslationKey(Tags.MOD_ID + ".sculk_vein");
        SCULK_VEIN_3.setTranslationKey(Tags.MOD_ID + ".sculk_vein");
    }
    public static final Block SCULK_CATALYST =
            setup(new WildSculkCatalystBlock(), "sculk_catalyst",
                    3.0F, 5.0F, WildSounds.SCULK_CATALYST);
    public static final Block SCULK_SHRIEKER =
            setup(new WildSculkShriekerBlock(), "sculk_shrieker",
                    3.0F, 5.0F, WildSounds.SCULK_SHRIEKER);
    public static final Block SCULK_SENSOR =
            setup(new WildSculkSensorBlock.Normal(), "sculk_sensor",
                    1.5F, 2.5F, WildSounds.SCULK_SENSOR);
    public static final Block CALIBRATED_SCULK_SENSOR =
            setup(new WildSculkSensorBlock.Calibrated(),
                    "calibrated_sculk_sensor", 1.5F, 2.5F,
                    WildSounds.SCULK_SENSOR);

    public static final Block OCHRE_FROGLIGHT =
            pillar("ochre_froglight", Material.GLASS, 0.3F,
                    WildSounds.FROGLIGHT, 15);
    public static final Block VERDANT_FROGLIGHT =
            pillar("verdant_froglight", Material.GLASS, 0.3F,
                    WildSounds.FROGLIGHT, 15);
    public static final Block PEARLESCENT_FROGLIGHT =
            pillar("pearlescent_froglight", Material.GLASS, 0.3F,
                    WildSounds.FROGLIGHT, 15);
    public static final Block FROGSPAWN =
            setup(new WildFrogspawnBlock(),
                    "frogspawn", 0.0F, 0.0F, SoundType.SLIME);

    public static final Block MANGROVE_LOG =
            log("mangrove_log", net.minecraft.block.material.MapColor.BROWN);
    public static final Block MANGROVE_WOOD =
            log("mangrove_wood", net.minecraft.block.material.MapColor.BROWN);
    public static final Block STRIPPED_MANGROVE_LOG =
            log("stripped_mangrove_log",
                    net.minecraft.block.material.MapColor.RED);
    public static final Block STRIPPED_MANGROVE_WOOD =
            log("stripped_mangrove_wood",
                    net.minecraft.block.material.MapColor.RED);
    public static final Block MANGROVE_PLANKS =
            simple("mangrove_planks", Material.WOOD, 2.0F, 3.0F, SoundType.WOOD);
    public static final Block MANGROVE_STAIRS = stairs(
            "mangrove_stairs", MANGROVE_PLANKS.getDefaultState(), SoundType.WOOD);
    public static final WildBlockTypes.HalfSlab MANGROVE_SLAB =
            wildSlab("mangrove_slab", new WildBlockTypes.HalfSlab(Material.WOOD, SoundType.WOOD),
                    SoundType.WOOD, 2.0F, 3.0F);
    public static final WildBlockTypes.DoubleSlab MANGROVE_DOUBLE_SLAB =
            wildSlab("mangrove_double_slab",
                    new WildBlockTypes.DoubleSlab(Material.WOOD, SoundType.WOOD),
                    SoundType.WOOD, 2.0F, 3.0F);
    public static final Block MANGROVE_FENCE = setup(new WildBlockTypes.WoodFence(SoundType.WOOD),
            "mangrove_fence", 2.0F, 3.0F, SoundType.WOOD);
    public static final Block MANGROVE_FENCE_GATE = setup(
            new WildBlockTypes.WoodFenceGate(SoundType.WOOD),
            "mangrove_fence_gate", 2.0F, 3.0F, SoundType.WOOD);
    public static final Block MANGROVE_DOOR =
            setup(new WildBlockTypes.DoorBlock(SoundType.WOOD),
                    "mangrove_door", 3.0F, 3.0F, SoundType.WOOD);
    public static final Block MANGROVE_TRAPDOOR =
            setup(new WildBlockTypes.TrapDoorBlock(SoundType.WOOD),
            "mangrove_trapdoor", 3.0F, 3.0F, SoundType.WOOD);
    public static final Block MANGROVE_PRESSURE_PLATE = setup(
            new WildBlockTypes.WildPressurePlate(),
            "mangrove_pressure_plate", 0.5F, 0.5F, SoundType.WOOD);
    public static final Block MANGROVE_BUTTON = setup(new WildBlockTypes.WildButton(),
            "mangrove_button", 0.5F, 0.5F, SoundType.WOOD);
    public static final WildMangroveLeaves MANGROVE_LEAVES = setup(
            new WildMangroveLeaves(),
            "mangrove_leaves", 0.2F, 0.2F, SoundType.PLANT);
    public static final WildMangrovePropagule MANGROVE_PROPAGULE = setup(
            new WildMangrovePropagule(),
            "mangrove_propagule", 0.0F, 0.0F, SoundType.PLANT);
    public static final Block POTTED_MANGROVE_PROPAGULE = noItem(
            simple("potted_mangrove_propagule", Material.CIRCUITS, 0.0F, 0.0F, SoundType.STONE));
    public static final WildMangroveRoots MANGROVE_ROOTS = setup(
            new WildMangroveRoots(),
            "mangrove_roots", 0.7F, 0.7F, WildSounds.MANGROVE_ROOTS);
    public static final Block MUDDY_MANGROVE_ROOTS =
            setup(new WildBlockTypes.PillarBlock(Material.GROUND,
                            MapColor.BROWN, WildSounds.MUDDY_MANGROVE_ROOTS),
                    "muddy_mangrove_roots", 0.7F, 0.7F,
                    WildSounds.MUDDY_MANGROVE_ROOTS);
    public static final Block MANGROVE_SIGN =
            setup(new BlockStandingSign(), "mangrove_sign", 1.0F, 1.0F, SoundType.WOOD);
    public static final Block MANGROVE_WALL_SIGN =
            noItem(setup(new BlockWallSign(), "mangrove_wall_sign", 1.0F, 1.0F, SoundType.WOOD));

    public static final Block MUD =
            setup(new WildMudBlock(), "mud", 0.5F, 0.16666667F,
                    SoundType.GROUND);
    public static final Block PACKED_MUD =
            simple("packed_mud", Material.GROUND, 1.0F, 3.0F,
                    SoundType.GROUND);
    public static final Block MUD_BRICKS =
            simple("mud_bricks", Material.ROCK, 1.5F, 3.0F, SoundType.STONE);
    public static final Block MUD_BRICK_STAIRS = stairs(
            "mud_brick_stairs", MUD_BRICKS.getDefaultState(), SoundType.STONE);
    public static final WildBlockTypes.HalfSlab MUD_BRICK_SLAB =
            wildSlab("mud_brick_slab",
                    new WildBlockTypes.HalfSlab(Material.ROCK, SoundType.STONE),
                    SoundType.STONE, 1.5F, 3.0F);
    public static final WildBlockTypes.DoubleSlab MUD_BRICK_DOUBLE_SLAB =
            wildSlab("mud_brick_double_slab",
                    new WildBlockTypes.DoubleSlab(Material.ROCK, SoundType.STONE),
                    SoundType.STONE, 1.5F, 3.0F);
    public static final Block MUD_BRICK_WALL = setup(
            new com.canoestudio.retrofuturecore.common.block.BlockModernWall(
                    Tags.MOD_ID, "mud_brick_wall",
                    MUD_BRICKS.getDefaultState(), 1.5F, 3.0F),
            "mud_brick_wall", 1.5F, 3.0F, SoundType.STONE);

    public static final WildReinforcedDeepslateBlock REINFORCED_DEEPSLATE =
            setup(new WildReinforcedDeepslateBlock(),
                    "reinforced_deepslate", 55.0F, 2000.0F,
                    com.canoestudio.retrofuturecore.common.registry
                            .RFCSounds.DEEPSLATE);

    private WildBlocks() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void register(RegistryEvent.Register<Block> event) {
        for (Block block : ALL) {
            if (block.getCreativeTab() != null) {
                block.setCreativeTab(RFCCreativeTabs.forBlock(block));
            }
            if (!event.getRegistry().containsKey(block.getRegistryName())) {
                event.getRegistry().register(block);
            }
        }
    }

    @SubscribeEvent
    public static void remapMissingBlocks(
            RegistryEvent.MissingMappings<Block> event) {
        for (RegistryEvent.MissingMappings.Mapping<Block> mapping
                : event.getMappings()) {
            String path = mapping.key.getPath();
            if ("mangrove_slab_double".equals(path)) {
                mapping.remap(MANGROVE_DOUBLE_SLAB);
            } else if ("mud_brick_slab_double".equals(path)) {
                mapping.remap(MUD_BRICK_DOUBLE_SLAB);
            }
        }
    }

    public static List<Block> all() {
        return Collections.unmodifiableList(ALL);
    }

    public static void registerFireInfo() {
        BlockFire fire = (BlockFire) Blocks.FIRE;
        for (Block block : new Block[] {
                MANGROVE_LOG, MANGROVE_WOOD,
                STRIPPED_MANGROVE_LOG, STRIPPED_MANGROVE_WOOD
        }) {
            fire.setFireInfo(block, 5, 5);
        }
        for (Block block : new Block[] {
                MANGROVE_PLANKS, MANGROVE_STAIRS, MANGROVE_SLAB,
                MANGROVE_DOUBLE_SLAB, MANGROVE_FENCE,
                MANGROVE_FENCE_GATE, MANGROVE_ROOTS
        }) {
            fire.setFireInfo(block, 5, 20);
        }
        fire.setFireInfo(MANGROVE_LEAVES, 30, 60);
    }

    public static boolean isDoubleSlab(Block block) {
        return block == MANGROVE_DOUBLE_SLAB || block == MUD_BRICK_DOUBLE_SLAB;
    }

    private static Block simple(String name, Material material, float hardness,
                                float resistance, SoundType sound) {
        return setup(new WildBlockTypes.SimpleBlock(material, sound),
                name, hardness, resistance, sound);
    }

    private static Block pillar(String name, Material material, float hardness,
                                SoundType sound, int light) {
        WildBlockTypes.PillarBlock block = new WildBlockTypes.PillarBlock(material, sound);
        setup(block, name, hardness, hardness, sound);
        if (light > 0) {
            block.setLightLevel(light / 15.0F);
        }
        return block;
    }

    private static Block log(String name,
                             net.minecraft.block.material.MapColor color) {
        return setup(new WildBlockTypes.LogBlock(color, SoundType.WOOD),
                name, 2.0F, 3.3333333F, SoundType.WOOD);
    }

    private static Block stairs(String name, IBlockState model, SoundType sound) {
        WildBlockTypes.StairsBlock block = new WildBlockTypes.StairsBlock(model, sound);
        setup(block, name, 2.0F, 3.0F, sound);
        return block;
    }

    private static <T extends WildBlockTypes.WildSlab> T wildSlab(
            String name, T slab, SoundType sound, float hardness, float resistance) {
        setup(slab, name, hardness, resistance, sound);
        if (slab.isDouble()) {
            slab.setCreativeTab(null);
        }
        return slab;
    }

    private static Block glowing(Block block, int level) {
        block.setLightLevel(level / 15.0F);
        return block;
    }

    private static <T extends Block> T noItem(T block) {
        block.setCreativeTab(null);
        return block;
    }

    private static <T extends Block> T setup(T block, String name, float hardness,
                                             float resistance, SoundType sound) {
        net.minecraft.util.ResourceLocation id =
                new net.minecraft.util.ResourceLocation(Tags.MOD_ID, name);
        if (block.getRegistryName() == null) {
            block.setRegistryName(id);
        } else if (!id.equals(block.getRegistryName())) {
            throw new IllegalStateException("Block registry mismatch for "
                    + block.getRegistryName() + " and " + id);
        }
        block.setTranslationKey(Tags.MOD_ID + "." + name);
        block.setCreativeTab(CreativeTabs.MISC);
        block.setHardness(hardness);
        block.setResistance(resistance);
        ALL.add(block);
        return block;
    }
}
