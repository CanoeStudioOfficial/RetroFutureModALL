package com.canoestudio.retrofutureupdateaquatic;

import com.canoestudio.retrofuturecore.api.WaterloggedBlockApi;
import com.canoestudio.retrofuturecore.common.RFCCreativeTabs;
import com.canoestudio.retrofuturecore.common.block.BlockBlueIce;
import com.canoestudio.retrofuturecore.common.block.BlockBubbleColumn;
import com.canoestudio.retrofuturecore.common.block.BlockConduit;
import com.canoestudio.retrofuturecore.common.block.BlockCoralBlock;
import com.canoestudio.retrofuturecore.common.block.BlockCoralPlant;
import com.canoestudio.retrofuturecore.common.block.BlockCoralWallFan;
import com.canoestudio.retrofuturecore.common.block.BlockDriedKelp;
import com.canoestudio.retrofuturecore.common.block.BlockFutureSlab;
import com.canoestudio.retrofuturecore.common.block.BlockFutureStairs;
import com.canoestudio.retrofuturecore.common.block.BlockKelp;
import com.canoestudio.retrofuturecore.common.block.BlockKelpPlant;
import com.canoestudio.retrofuturecore.common.block.BlockKelpYoung;
import com.canoestudio.retrofuturecore.common.block.BlockModernWall;
import com.canoestudio.retrofuturecore.common.block.BlockSeagrass;
import com.canoestudio.retrofuturecore.common.block.BlockSeaPickle;
import com.canoestudio.retrofuturecore.common.block.BlockTallSeagrass;
import com.canoestudio.retrofuturecore.common.block.BlockTurtleEgg;
import com.canoestudio.retrofuturecore.common.registry.RFCItems;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class AquaticBlocks {
    public static final String[] CORAL_NAMES = {"tube", "brain", "bubble", "fire", "horn"};

    public static final BlockKelpYoung KELP_YOUNG = new BlockKelpYoung();
    public static final BlockKelp KELP = new BlockKelp();
    public static final BlockKelpPlant KELP_PLANT = new BlockKelpPlant();
    public static final BlockDriedKelp DRIED_KELP_BLOCK = new BlockDriedKelp();
    public static final BlockSeagrass SEAGRASS = new BlockSeagrass();
    public static final BlockTallSeagrass TALL_SEAGRASS = new BlockTallSeagrass();
    public static final BlockSeaPickle SEA_PICKLE = new BlockSeaPickle();
    public static final BlockCoralBlock[] DEAD_CORAL_BLOCKS = coralBlocks(null);
    public static final BlockCoralBlock[] CORAL_BLOCKS = coralBlocks(DEAD_CORAL_BLOCKS);
    public static final BlockCoralPlant[] DEAD_CORALS = corals(false, null);
    public static final BlockCoralPlant[] CORALS = corals(false, DEAD_CORALS);
    public static final BlockCoralWallFan[] DEAD_CORAL_WALL_FANS = coralWallFans(null);
    public static final BlockCoralWallFan[] CORAL_WALL_FANS = coralWallFans(DEAD_CORAL_WALL_FANS);
    public static final BlockCoralPlant[] DEAD_CORAL_FANS = corals(true, null);
    public static final BlockCoralPlant[] CORAL_FANS = corals(true, DEAD_CORAL_FANS);
    public static final BlockTurtleEgg TURTLE_EGG = new BlockTurtleEgg();
    public static final BlockBlueIce BLUE_ICE = new BlockBlueIce();
    public static final BlockConduit CONDUIT = new BlockConduit();
    public static final BlockBubbleColumn BUBBLE_COLUMN = new BlockBubbleColumn();
    public static final BlockFutureStairs[] PRISMARINE_STAIRS = prismarineStairs();
    public static final BlockFutureSlab.Half[] PRISMARINE_SLABS = prismarineSlabs();
    public static final BlockFutureSlab.Double[] PRISMARINE_DOUBLE_SLABS =
            prismarineDoubleSlabs(PRISMARINE_SLABS);
    public static final BlockModernWall PRISMARINE_WALL = new BlockModernWall(
            Tags.MOD_ID, "prismarine_wall",
            Blocks.PRISMARINE.getDefaultState(), 1.5F, 6.0F);

    private AquaticBlocks() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void register(RegistryEvent.Register<Block> event) {
        List<Block> blocks = new ArrayList<>();
        if (RFCItems.isKelpEnabled()) {
            add(blocks, KELP_YOUNG, KELP, KELP_PLANT, DRIED_KELP_BLOCK);
        }
        if (RFCItems.isSeagrassEnabled()) {
            add(blocks, SEAGRASS, TALL_SEAGRASS);
        }
        if (RFCItems.isSeaPickleEnabled()) {
            blocks.add(SEA_PICKLE);
        }
        if (RFCItems.isCoralEnabled()) {
            add(blocks, DEAD_CORAL_BLOCKS);
            add(blocks, CORAL_BLOCKS);
            add(blocks, DEAD_CORALS);
            add(blocks, CORALS);
            add(blocks, DEAD_CORAL_FANS);
            add(blocks, CORAL_FANS);
            add(blocks, DEAD_CORAL_WALL_FANS);
            add(blocks, CORAL_WALL_FANS);
        }
        if (RFCItems.isBlueIceEnabled()) {
            blocks.add(BLUE_ICE);
        }
        if (RFCItems.isConduitEnabled()) {
            blocks.add(CONDUIT);
        }
        if (RFCItems.isBubbleColumnEnabled()) {
            blocks.add(BUBBLE_COLUMN);
        }
        if (RFCItems.isPrismarineDecorEnabled()) {
            add(blocks, PRISMARINE_STAIRS);
            add(blocks, PRISMARINE_SLABS);
            add(blocks, PRISMARINE_DOUBLE_SLABS);
            blocks.add(PRISMARINE_WALL);
        }
        if (RFCItems.isTurtleEnabled()) {
            blocks.add(TURTLE_EGG);
        }
        for (Block block : blocks) {
            block.setCreativeTab(RFCCreativeTabs.forBlock(block));
            if (!event.getRegistry().containsKey(block.getRegistryName())) {
                event.getRegistry().register(block);
            }
        }
        registerWaterloggedBlocks();
    }

    @SubscribeEvent
    public static void remapLegacyIds(RegistryEvent.MissingMappings<Block> event) {
        for (RegistryEvent.MissingMappings.Mapping<Block> mapping : event.getAllMappings()) {
            if (!"farmers_future_delight".equals(mapping.key.getNamespace())
                    && !"retrofuturecore".equals(mapping.key.getNamespace())) {
                continue;
            }
            Block target = ForgeRegistries.BLOCKS.getValue(
                    new ResourceLocation(Tags.MOD_ID, mapping.key.getPath()));
            if (target != null) {
                mapping.remap(target);
            }
        }
    }

    public static List<Block> templateBlocks() {
        List<Block> blocks = new ArrayList<>();
        add(blocks, KELP, KELP_PLANT, DRIED_KELP_BLOCK, SEAGRASS, TALL_SEAGRASS);
        blocks.add(SEA_PICKLE);
        add(blocks, CORAL_BLOCKS);
        add(blocks, DEAD_CORAL_BLOCKS);
        add(blocks, CORALS);
        add(blocks, DEAD_CORALS);
        add(blocks, CORAL_FANS);
        add(blocks, DEAD_CORAL_FANS);
        add(blocks, CORAL_WALL_FANS);
        add(blocks, DEAD_CORAL_WALL_FANS);
        blocks.add(PRISMARINE_WALL);
        blocks.add(TURTLE_EGG);
        return blocks;
    }

    private static void registerWaterloggedBlocks() {
        for (Block block : templateBlocks()) {
            if (ForgeRegistries.BLOCKS.getValue(block.getRegistryName()) == block) {
                WaterloggedBlockApi.registerRenderedBlock(block);
                WaterloggedBlockApi.registerWaterColorBlock(block);
            }
        }
    }

    private static void add(List<Block> blocks, Block... values) {
        for (Block block : values) {
            blocks.add(block);
        }
    }

    private static BlockCoralBlock[] coralBlocks(BlockCoralBlock[] deadVariants) {
        BlockCoralBlock[] blocks = new BlockCoralBlock[CORAL_NAMES.length];
        for (int i = 0; i < blocks.length; i++) {
            String prefix = deadVariants == null ? "dead_" : "";
            blocks[i] = new BlockCoralBlock(prefix + CORAL_NAMES[i] + "_coral_block", i,
                    deadVariants == null ? null : deadVariants[i]);
        }
        return blocks;
    }

    private static BlockCoralPlant[] corals(boolean fan, BlockCoralPlant[] deadVariants) {
        BlockCoralPlant[] blocks = new BlockCoralPlant[CORAL_NAMES.length];
        for (int i = 0; i < blocks.length; i++) {
            String prefix = deadVariants == null ? "dead_" : "";
            String suffix = fan ? "_coral_fan" : "_coral";
            blocks[i] = new BlockCoralPlant(prefix + CORAL_NAMES[i] + suffix, i, fan,
                    deadVariants == null ? null : deadVariants[i]);
        }
        return blocks;
    }

    private static BlockCoralWallFan[] coralWallFans(BlockCoralWallFan[] deadVariants) {
        BlockCoralWallFan[] blocks = new BlockCoralWallFan[CORAL_NAMES.length];
        for (int i = 0; i < blocks.length; i++) {
            String prefix = deadVariants == null ? "dead_" : "";
            blocks[i] = new BlockCoralWallFan(prefix + CORAL_NAMES[i]
                    + "_coral_wall_fan", i, deadVariants == null ? null : deadVariants[i]);
        }
        return blocks;
    }

    private static BlockFutureStairs[] prismarineStairs() {
        IBlockState[] states = {
                Blocks.PRISMARINE.getStateFromMeta(0),
                Blocks.PRISMARINE.getStateFromMeta(1),
                Blocks.PRISMARINE.getStateFromMeta(2)
        };
        String[] names = {"prismarine_stairs", "prismarine_brick_stairs",
                "dark_prismarine_stairs"};
        BlockFutureStairs[] stairs = new BlockFutureStairs[names.length];
        for (int i = 0; i < names.length; i++) {
            stairs[i] = new BlockFutureStairs(Tags.MOD_ID, names[i], states[i],
                    SoundType.STONE);
            stairs[i].setHardness(1.5F);
            stairs[i].setResistance(10.0F);
        }
        return stairs;
    }

    private static BlockFutureSlab.Half[] prismarineSlabs() {
        String[] names = {"prismarine_slab", "prismarine_brick_slab",
                "dark_prismarine_slab"};
        BlockFutureSlab.Half[] slabs = new BlockFutureSlab.Half[names.length];
        for (int i = 0; i < names.length; i++) {
            slabs[i] = new BlockFutureSlab.Half(Tags.MOD_ID, names[i],
                    SoundType.STONE);
            slabs[i].setHardness(1.5F);
            slabs[i].setResistance(10.0F);
        }
        return slabs;
    }

    private static BlockFutureSlab.Double[] prismarineDoubleSlabs(
            BlockFutureSlab.Half[] itemSlabs) {
        String[] names = {"prismarine_double_slab", "prismarine_brick_double_slab",
                "dark_prismarine_double_slab"};
        BlockFutureSlab.Double[] slabs = new BlockFutureSlab.Double[names.length];
        for (int i = 0; i < names.length; i++) {
            slabs[i] = new BlockFutureSlab.Double(Tags.MOD_ID, names[i],
                    SoundType.STONE, itemSlabs[i]);
            slabs[i].setHardness(1.5F);
            slabs[i].setResistance(10.0F);
        }
        return slabs;
    }
}
