package com.canoestudio.retrofutureupdateaquatic;

import com.canoestudio.retrofutureupdateaquatic.block.BlockCoralPlant;
import com.canoestudio.retrofutureupdateaquatic.block.BlockCoralWallFan;
import com.canoestudio.retrofutureupdateaquatic.block.BlockKelp;
import com.canoestudio.retrofutureupdateaquatic.block.BlockKelpYoung;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.client.renderer.block.statemap.StateMap;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(modid = Tags.MOD_ID, value = Side.CLIENT)
public final class AquaticClientEvents {
    private AquaticClientEvents() {
    }

    @SubscribeEvent
    public static void registerModels(ModelRegistryEvent event) {
        for (Item item : AquaticItems.registeredItems()) {
            ModelLoader.setCustomModelResourceLocation(item, 0,
                    new ModelResourceLocation(item.getRegistryName(), "inventory"));
        }
        if (AquaticConfig.isKelpEnabled()) {
            mapper(AquaticBlocks.KELP,
                    new StateMap.Builder().ignore(BlockLiquid.LEVEL, BlockKelp.AGE).build());
            mapper(AquaticBlocks.KELP_YOUNG,
                    new StateMap.Builder().ignore(BlockLiquid.LEVEL, BlockKelpYoung.AGE).build());
            mapper(AquaticBlocks.KELP_PLANT,
                    new StateMap.Builder().ignore(BlockLiquid.LEVEL).build());
        }
        if (AquaticConfig.isSeagrassEnabled()) {
            mapper(AquaticBlocks.SEAGRASS,
                    new StateMap.Builder().ignore(BlockLiquid.LEVEL).build());
            mapper(AquaticBlocks.TALL_SEAGRASS,
                    new StateMap.Builder().ignore(BlockLiquid.LEVEL).build());
        }
        if (AquaticConfig.isSeaPickleEnabled()) {
            mapper(AquaticBlocks.SEA_PICKLE,
                    new StateMap.Builder().ignore(BlockLiquid.LEVEL).build());
        }
        if (AquaticConfig.isCoralEnabled()) {
            mapper(AquaticBlocks.CORALS, BlockCoralPlant.WATERLOGGED);
            mapper(AquaticBlocks.DEAD_CORALS, BlockCoralPlant.WATERLOGGED);
            mapper(AquaticBlocks.CORAL_FANS, BlockCoralPlant.WATERLOGGED);
            mapper(AquaticBlocks.DEAD_CORAL_FANS, BlockCoralPlant.WATERLOGGED);
            mapper(AquaticBlocks.CORAL_WALL_FANS, BlockCoralWallFan.WATERLOGGED);
            mapper(AquaticBlocks.DEAD_CORAL_WALL_FANS, BlockCoralWallFan.WATERLOGGED);
        }
    }

    private static void mapper(Block[] blocks, net.minecraft.block.properties.IProperty<?> property) {
        for (Block block : blocks) {
            mapper(block, new StateMap.Builder().ignore(BlockLiquid.LEVEL, property).build());
        }
    }

    private static void mapper(Block block, StateMapperBase mapper) {
        ModelLoader.setCustomStateMapper(block, mapper);
    }
}
