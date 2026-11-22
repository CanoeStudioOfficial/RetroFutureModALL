package com.canoestudio.retrofutureupdateaquatic.event;

import com.canoestudio.retrofuturemccore.api.fluid.FluidloggedSupport;
import com.canoestudio.retrofutureupdateaquatic.RetroFutureUpdateAquatic;
import com.canoestudio.retrofutureupdateaquatic.block.BlockCoralFan;
import com.canoestudio.retrofutureupdateaquatic.block.ModBlocks;
import com.canoestudio.retrofutureupdateaquatic.sounds.ModSounds;
import java.util.Random;
import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockBush;
import net.minecraft.block.IGrowable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.dispenser.IBehaviorDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

/** Implements the 1.13 underwater bone-meal interaction. */
@Mod.EventBusSubscriber(modid = RetroFutureUpdateAquatic.ID)
public final class AquaticBonemeal {

    private AquaticBonemeal() {
    }

    public static void registerDispenserBehavior() {
        final IBehaviorDispenseItem previous = BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY
            .getObject(Items.DYE);
        BlockDispenser.DISPENSE_BEHAVIOR_REGISTRY.putObject(Items.DYE,
            new IBehaviorDispenseItem() {
                @Override
                public ItemStack dispense(IBlockSource source, ItemStack stack) {
                    EnumFacing facing = source.getBlockState().getValue(BlockDispenser.FACING);
                    BlockPos target = source.getBlockPos().offset(facing);
                    World world = source.getWorld();
                    if (stack.getMetadata() != 15 || !grow(stack, world, target, null)) {
                        return previous.dispense(source, stack);
                    }
                    world.playEvent(2005, target, 0);
                    world.playSound(null, target, ModSounds.BONE_MEAL_USE,
                        SoundCategory.BLOCKS, 1.0F, 1.0F);
                    world.playEvent(1000, source.getBlockPos(), 0);
                    world.playEvent(2000, source.getBlockPos(), particleData(facing));
                    return stack;
                }
            });
    }

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (event.getUseItem() == net.minecraftforge.fml.common.eventhandler.Event.Result.DENY
                || event.getUseBlock() == net.minecraftforge.fml.common.eventhandler.Event.Result.DENY
                || event.getFace() == null) {
            return;
        }
        ItemStack stack = event.getItemStack();
        if (stack.isEmpty() || stack.getItem() != Items.DYE || stack.getMetadata() != 15) {
            return;
        }
        BlockPos target = event.getPos().offset(event.getFace());
        if (!event.getEntityPlayer().canPlayerEdit(target, event.getFace(), stack)
                || !event.getWorld().isBlockModifiable(event.getEntityPlayer(), target)
                || !event.getWorld().getBlockState(event.getPos()).isSideSolid(event.getWorld(),
                    event.getPos(), event.getFace())) {
            return;
        }
        if (!grow(stack, event.getWorld(), target, event.getFace())) {
            return;
        }
        if (!event.getWorld().isRemote) {
            event.getWorld().playEvent(2005, target, 0);
            event.getWorld().playSound(null, target, ModSounds.BONE_MEAL_USE,
                SoundCategory.BLOCKS, 1.0F, 1.0F);
        }
        event.setCancellationResult(EnumActionResult.SUCCESS);
        event.setCanceled(true);
    }

    public static boolean grow(ItemStack stack, World world, BlockPos origin, EnumFacing face) {
        if (!world.isBlockLoaded(origin) || !isFullWater(world.getBlockState(origin))) {
            return false;
        }
        if (world.isRemote) {
            return true;
        }

        Random random = world.rand;
        java.util.List<IBlockState> warmOceanGrowth = new java.util.ArrayList<IBlockState>();
        warmOceanGrowth.add(ModBlocks.SEAGRASS.getDefaultState());
        for (ModBlocks.CoralSet coral : ModBlocks.corals()) {
            warmOceanGrowth.add(coral.livePlant.getDefaultState());
            warmOceanGrowth.add(coral.liveFan.getDefaultState());
        }

        attempts:
        for (int attempt = 0; attempt < 128; attempt++) {
            BlockPos target = origin;
            for (int step = 0; step < attempt / 16; step++) {
                target = target.add(random.nextInt(3) - 1,
                    (random.nextInt(3) - 1) * random.nextInt(3) / 2,
                    random.nextInt(3) - 1);
                if (!world.isBlockLoaded(target)
                        || world.getBlockState(target).isFullBlock()) {
                    continue attempts;
                }
            }

            IBlockState growth = ModBlocks.SEAGRASS.getDefaultState();
            boolean warmOcean = isWarmOcean(world, target);
            if (warmOcean && attempt == 0 && face != null && face.getAxis().isHorizontal()) {
                growth = randomCoralFan(random).withProperty(BlockCoralFan.FACING, face);
            } else if (warmOcean && random.nextInt(4) == 0) {
                growth = warmOceanGrowth.get(random.nextInt(warmOceanGrowth.size()));
            }
            if (growth.getBlock() instanceof BlockCoralFan
                    && growth.getValue(BlockCoralFan.FACING) != EnumFacing.UP) {
                for (int rotation = 0; !canPlace(world, target, growth) && rotation < 4; rotation++) {
                    growth = growth.withProperty(BlockCoralFan.FACING,
                        EnumFacing.Plane.HORIZONTAL.random(random));
                }
            }
            if (!canPlace(world, target, growth)) {
                continue;
            }

            IBlockState current = world.getBlockState(target);
            if (isFullWater(current)) {
                if (growth.getBlock() == ModBlocks.SEAGRASS && random.nextInt(10) == 0
                        && FluidloggedSupport.isWater(world, target.up())) {
                    ModBlocks.SEAGRASS.placeTallAt(world, target, 3);
                } else {
                    FluidloggedSupport.setFluidloggableBlock(world, target, growth, 3);
                }
            } else if (current.getBlock() == ModBlocks.SEAGRASS
                    && ((IGrowable) current.getBlock()).canGrow(world, target, current, false)
                    && random.nextInt(10) == 0) {
                ((IGrowable) current.getBlock()).grow(world, random, target, current);
            }
        }
        stack.shrink(1);
        return true;
    }

    private static boolean canPlace(World world, BlockPos pos, IBlockState state) {
        if (state.getBlock() instanceof BlockCoralFan) {
            return state.getBlock().canPlaceBlockOnSide(world, pos,
                state.getValue(BlockCoralFan.FACING));
        }
        if (state.getBlock() instanceof BlockBush) {
            return ((BlockBush) state.getBlock()).canBlockStay(world, pos, state);
        }
        return state.getBlock().canPlaceBlockAt(world, pos);
    }

    private static boolean isFullWater(IBlockState state) {
        if (!FluidloggedSupport.isWaterBlock(state)) {
            return false;
        }
        if (!state.getPropertyKeys().contains(BlockLiquid.LEVEL)) {
            return true;
        }
        int level = state.getValue(BlockLiquid.LEVEL).intValue();
        return level == 0 || level >= 8;
    }

    private static boolean isWarmOcean(World world, BlockPos pos) {
        return com.canoestudio.retrofutureupdateaquatic.world.biome.AquaticBiomes
            .isOceanOrBeach(world.getBiome(pos))
            && com.canoestudio.retrofutureupdateaquatic.world.biome.AquaticBiomes
                .isWarm(world.getBiome(pos));
    }

    private static IBlockState randomCoralFan(Random random) {
        ModBlocks.CoralSet[] sets = ModBlocks.corals().toArray(new ModBlocks.CoralSet[0]);
        return sets[random.nextInt(sets.length)].liveFan.getDefaultState();
    }

    private static int particleData(EnumFacing facing) {
        return facing.getXOffset() + 1 + (facing.getZOffset() + 1) * 3;
    }
}
