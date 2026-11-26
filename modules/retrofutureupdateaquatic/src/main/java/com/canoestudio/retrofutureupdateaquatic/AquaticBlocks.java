package com.canoestudio.retrofutureupdateaquatic;

import com.canoestudio.retrofuturecore.fluid.WaterloggedBlockApi;
import com.canoestudio.retrofutureupdateaquatic.block.BlockCoralBlock;
import com.canoestudio.retrofutureupdateaquatic.block.BlockCoralPlant;
import com.canoestudio.retrofutureupdateaquatic.block.BlockCoralWallFan;
import com.canoestudio.retrofutureupdateaquatic.block.BlockKelp;
import com.canoestudio.retrofutureupdateaquatic.block.BlockKelpPlant;
import com.canoestudio.retrofutureupdateaquatic.block.BlockKelpYoung;
import com.canoestudio.retrofutureupdateaquatic.block.BlockSeaPickle;
import com.canoestudio.retrofutureupdateaquatic.block.BlockSeagrass;
import com.canoestudio.retrofutureupdateaquatic.block.BlockTallSeagrass;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.event.RegistryEvent.MissingMappings;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID)
public final class AquaticBlocks {
    public static final String[] CORAL_NAMES = {"tube", "brain", "bubble", "fire", "horn"};

    public static final BlockKelpYoung KELP_YOUNG = new BlockKelpYoung();
    public static final BlockKelp KELP = new BlockKelp();
    public static final BlockKelpPlant KELP_PLANT = new BlockKelpPlant();
    public static final Block DRIED_KELP_BLOCK = new DriedKelpBlock();
    public static final BlockSeagrass SEAGRASS = new BlockSeagrass();
    public static final BlockTallSeagrass TALL_SEAGRASS = new BlockTallSeagrass();
    public static final BlockSeaPickle SEA_PICKLE = new BlockSeaPickle();
    public static final BlockCoralBlock[] DEAD_CORAL_BLOCKS = coralBlocks(null);
    public static final BlockCoralBlock[] CORAL_BLOCKS = coralBlocks(DEAD_CORAL_BLOCKS);
    public static final BlockCoralPlant[] DEAD_CORALS = corals(false, null);
    public static final BlockCoralPlant[] CORALS = corals(false, DEAD_CORALS);
    public static final BlockCoralPlant[] DEAD_CORAL_FANS = corals(true, null);
    public static final BlockCoralPlant[] CORAL_FANS = corals(true, DEAD_CORAL_FANS);
    public static final BlockCoralWallFan[] DEAD_CORAL_WALL_FANS = coralWallFans(null);
    public static final BlockCoralWallFan[] CORAL_WALL_FANS = coralWallFans(DEAD_CORAL_WALL_FANS);
    public static final BubbleColumnBlock BUBBLE_COLUMN = new BubbleColumnBlock();

    private AquaticBlocks() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void register(RegistryEvent.Register<Block> event) {
        if (AquaticConfig.isKelpEnabled()) {
            register(event, KELP_YOUNG, KELP, KELP_PLANT, DRIED_KELP_BLOCK);
        }
        if (AquaticConfig.isSeagrassEnabled()) {
            register(event, SEAGRASS, TALL_SEAGRASS);
        }
        if (AquaticConfig.isSeaPickleEnabled()) {
            register(event, SEA_PICKLE);
        }
        if (AquaticConfig.isCoralEnabled()) {
            register(event, DEAD_CORAL_BLOCKS);
            register(event, CORAL_BLOCKS);
            register(event, DEAD_CORALS);
            register(event, CORALS);
            register(event, DEAD_CORAL_FANS);
            register(event, CORAL_FANS);
            register(event, DEAD_CORAL_WALL_FANS);
            register(event, CORAL_WALL_FANS);
        }
        if (AquaticConfig.isBubbleColumnEnabled()) {
            register(event, BUBBLE_COLUMN);
        }
        for (Block block : registeredAquaticBlocks()) {
            WaterloggedBlockApi.registerRenderedBlock(block);
            WaterloggedBlockApi.registerWaterColorBlock(block);
        }
    }

    @SubscribeEvent
    public static void remapLegacyBlockIds(MissingMappings<Block> event) {
        for (MissingMappings.Mapping<Block> mapping : event.getAllMappings()) {
            if (!"farmers_future_delight".equals(mapping.key.getNamespace())) {
                continue;
            }
            Block target = ForgeRegistries.BLOCKS.getValue(
                    new ResourceLocation(Tags.MOD_ID, mapping.key.getPath()));
            if (target != null) {
                mapping.remap(target);
            }
        }
    }

    private static List<Block> registeredAquaticBlocks() {
        List<Block> blocks = new ArrayList<>();
        addIfRegistered(blocks, KELP_YOUNG, KELP, KELP_PLANT, DRIED_KELP_BLOCK,
                SEAGRASS, TALL_SEAGRASS, SEA_PICKLE, BUBBLE_COLUMN);
        addIfRegistered(blocks, DEAD_CORAL_BLOCKS);
        addIfRegistered(blocks, CORAL_BLOCKS);
        addIfRegistered(blocks, DEAD_CORALS);
        addIfRegistered(blocks, CORALS);
        addIfRegistered(blocks, DEAD_CORAL_FANS);
        addIfRegistered(blocks, CORAL_FANS);
        addIfRegistered(blocks, DEAD_CORAL_WALL_FANS);
        addIfRegistered(blocks, CORAL_WALL_FANS);
        return blocks;
    }

    private static void addIfRegistered(List<Block> output, Block... blocks) {
        for (Block block : blocks) {
            if (ForgeRegistries.BLOCKS.getValue(block.getRegistryName()) == block) {
                output.add(block);
            }
        }
    }

    private static void register(RegistryEvent.Register<Block> event, Block... blocks) {
        for (Block block : blocks) {
            if (!event.getRegistry().containsKey(block.getRegistryName())) {
                event.getRegistry().register(block);
            }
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

    private static final class DriedKelpBlock extends Block {
        private DriedKelpBlock() {
            super(Material.WOOD, MapColor.GREEN);
            setRegistryName(Tags.MOD_ID, "dried_kelp_block");
            setTranslationKey(Tags.MOD_ID + ".dried_kelp_block");
            setCreativeTab(AquaticCreativeTab.INSTANCE);
            setHardness(0.5F);
            setResistance(25.0F / 6.0F);
            setSoundType(SoundType.PLANT);
        }
    }
}
