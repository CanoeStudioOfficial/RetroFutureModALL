/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemBucket
 *  net.minecraft.item.ItemStack
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.ActionResult
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.SoundEvent
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.RayTraceResult
 *  net.minecraft.util.math.RayTraceResult$Type
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.event.ForgeEventFactory
 *  net.minecraftforge.fluids.FluidRegistry
 *  net.minecraftforge.fml.common.Loader
 */
package xy177.farmersfuturedelight.common.item;

import java.lang.reflect.Method;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fml.common.Loader;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;

final class FFDAquaticBucketPlacement {
    private FFDAquaticBucketPlacement() {
    }

    static PlacementResult empty(ItemBucket bucket, World world, EntityPlayer player, EnumHand hand, @Nullable RayTraceResult hit, SoundEvent waterloggedSound, SoundCategory soundCategory) {
        IBlockState targetState;
        IBlockState targetWetState;
        EnumFacing side;
        ItemStack held = player.func_184586_b(hand);
        ActionResult eventResult = ForgeEventFactory.onBucketUse((EntityPlayer)player, (World)world, (ItemStack)held, (RayTraceResult)hit);
        if (eventResult != null) {
            BlockPos spawnPos = eventResult.func_188397_a() == EnumActionResult.SUCCESS ? FFDAquaticBucketPlacement.findWaterDestination(world, hit) : null;
            return new PlacementResult(eventResult, spawnPos);
        }
        if (hit == null || hit.field_72313_a != RayTraceResult.Type.BLOCK) {
            return FFDAquaticBucketPlacement.result(EnumActionResult.PASS, held, null);
        }
        BlockPos clickedPos = hit.func_178782_a();
        EnumFacing enumFacing = side = hit.field_178784_b == null ? EnumFacing.UP : hit.field_178784_b;
        if (!world.func_175660_a(player, clickedPos)) {
            return FFDAquaticBucketPlacement.result(EnumActionResult.FAIL, held, null);
        }
        IBlockState clickedState = world.func_180495_p(clickedPos);
        IBlockState wetState = WaterloggedBlockApi.withWaterlogged(clickedState, true);
        if (wetState != null && !WaterloggedBlockApi.isWaterlogged(clickedState)) {
            if (!player.func_175151_a(clickedPos, side, held)) {
                return FFDAquaticBucketPlacement.result(EnumActionResult.FAIL, held, null);
            }
            if (world.field_73011_w.func_177500_n()) {
                BlockPos target = FFDAquaticBucketPlacement.placementPos(world, hit);
                return FFDAquaticBucketPlacement.placeNormally(bucket, world, player, held, side, target);
            }
            if (!world.func_180501_a(clickedPos, wetState, 11)) {
                return FFDAquaticBucketPlacement.result(EnumActionResult.FAIL, held, null);
            }
            world.func_175684_a(clickedPos, wetState.func_177230_c(), 5);
            world.func_184133_a(player, clickedPos, waterloggedSound, soundCategory, 1.0f, 1.0f);
            player.func_71029_a(StatList.func_188057_b((Item)bucket));
            return FFDAquaticBucketPlacement.success(player, held, clickedPos);
        }
        BlockPos target = FFDAquaticBucketPlacement.placementPos(world, hit);
        if (target != null && (targetWetState = WaterloggedBlockApi.withWaterlogged(targetState = world.func_180495_p(target), true)) != null && !WaterloggedBlockApi.isWaterlogged(targetState)) {
            if (!player.func_175151_a(target, side, held)) {
                return FFDAquaticBucketPlacement.result(EnumActionResult.FAIL, held, null);
            }
            if (world.field_73011_w.func_177500_n()) {
                return FFDAquaticBucketPlacement.placeNormally(bucket, world, player, held, side, target);
            }
            if (!world.func_180501_a(target, targetWetState, 11)) {
                return FFDAquaticBucketPlacement.result(EnumActionResult.FAIL, held, null);
            }
            world.func_175684_a(target, targetWetState.func_177230_c(), 5);
            world.func_184133_a(player, target, waterloggedSound, soundCategory, 1.0f, 1.0f);
            player.func_71029_a(StatList.func_188057_b((Item)bucket));
            return FFDAquaticBucketPlacement.success(player, held, target);
        }
        PlacementResult fluidlogged = FluidloggedApi.tryEmpty(bucket, world, player, held, hit);
        if (fluidlogged != null) {
            return fluidlogged;
        }
        return FFDAquaticBucketPlacement.placeNormally(bucket, world, player, held, side, FFDAquaticBucketPlacement.placementPos(world, hit));
    }

    private static PlacementResult placeNormally(ItemBucket bucket, World world, EntityPlayer player, ItemStack held, EnumFacing side, @Nullable BlockPos target) {
        if (target == null || !world.func_175660_a(player, target) || !player.func_175151_a(target, side, held)) {
            return FFDAquaticBucketPlacement.result(EnumActionResult.FAIL, held, null);
        }
        if (!bucket.func_180616_a(player, world, target)) {
            return FFDAquaticBucketPlacement.result(EnumActionResult.FAIL, held, null);
        }
        player.func_71029_a(StatList.func_188057_b((Item)bucket));
        return FFDAquaticBucketPlacement.success(player, held, target);
    }

    @Nullable
    private static BlockPos placementPos(World world, RayTraceResult hit) {
        if (hit.field_72313_a != RayTraceResult.Type.BLOCK) {
            return null;
        }
        BlockPos pos = hit.func_178782_a();
        boolean replaceable = world.func_180495_p(pos).func_177230_c().func_176200_f((IBlockAccess)world, pos);
        return replaceable && hit.field_178784_b == EnumFacing.UP ? pos : pos.func_177972_a(hit.field_178784_b);
    }

    @Nullable
    private static BlockPos findWaterDestination(World world, @Nullable RayTraceResult hit) {
        if (hit == null || hit.field_72313_a != RayTraceResult.Type.BLOCK) {
            return null;
        }
        BlockPos clickedPos = hit.func_178782_a();
        if (FFDAquaticBucketPlacement.containsWater(world, clickedPos)) {
            return clickedPos;
        }
        BlockPos target = FFDAquaticBucketPlacement.placementPos(world, hit);
        return target != null && FFDAquaticBucketPlacement.containsWater(world, target) ? target : null;
    }

    private static boolean containsWater(World world, BlockPos pos) {
        IBlockState state = world.func_180495_p(pos);
        if (state.func_185904_a() == Material.field_151586_h || WaterloggedBlockApi.containsWater((IBlockAccess)world, pos)) {
            return true;
        }
        return FluidloggedApi.containsWater(world, pos);
    }

    private static PlacementResult success(EntityPlayer player, ItemStack held, BlockPos spawnPos) {
        ItemStack result = player.field_71075_bZ.field_75098_d ? held : new ItemStack(Items.field_151133_ar);
        return FFDAquaticBucketPlacement.result(EnumActionResult.SUCCESS, result, spawnPos);
    }

    private static PlacementResult result(EnumActionResult type, ItemStack stack, @Nullable BlockPos spawnPos) {
        return new PlacementResult(new ActionResult(type, (Object)stack), spawnPos);
    }

    private static final class FluidloggedApi {
        private static boolean unavailable;
        private static Method placeFluid;
        private static Method getFluidState;
        private static Method getFluid;

        private FluidloggedApi() {
        }

        @Nullable
        private static PlacementResult tryEmpty(ItemBucket bucket, World world, EntityPlayer player, ItemStack held, RayTraceResult hit) {
            if (unavailable || !Loader.isModLoaded((String)"fluidlogged_api")) {
                return null;
            }
            try {
                FluidloggedApi.initialize();
                ItemStack carrier = new ItemStack(Items.field_151131_as);
                ActionResult external = (ActionResult)placeFluid.invoke(null, world, player, Blocks.field_150358_i, carrier, hit, bucket);
                if (external.func_188397_a() != EnumActionResult.SUCCESS) {
                    return new PlacementResult(new ActionResult(external.func_188397_a(), (Object)held), null);
                }
                BlockPos spawnPos = FFDAquaticBucketPlacement.findWaterDestination(world, hit);
                if (spawnPos == null) {
                    return FFDAquaticBucketPlacement.result(EnumActionResult.FAIL, held, null);
                }
                return FFDAquaticBucketPlacement.success(player, held, spawnPos);
            }
            catch (LinkageError | ReflectiveOperationException exception) {
                unavailable = true;
                return null;
            }
        }

        private static void initialize() throws ReflectiveOperationException {
            if (placeFluid != null) {
                return;
            }
            Class<?> hooks = Class.forName("git.jbredwards.fluidlogged_api.mod.asm.plugins.vanilla.item.PluginItemBucket$Hooks");
            placeFluid = hooks.getMethod("placeFluid", World.class, EntityPlayer.class, Block.class, ItemStack.class, RayTraceResult.class, Item.class);
            Class<?> utils = Class.forName("git.jbredwards.fluidlogged_api.api.util.FluidloggedUtils");
            Class<?> fluidState = Class.forName("git.jbredwards.fluidlogged_api.api.util.FluidState");
            getFluidState = utils.getMethod("getFluidState", IBlockAccess.class, BlockPos.class);
            getFluid = fluidState.getMethod("getFluid", new Class[0]);
        }

        private static boolean containsExternalWater(World world, BlockPos pos) throws ReflectiveOperationException {
            Object state = getFluidState.invoke(null, world, pos);
            Object fluid = getFluid.invoke(state, new Object[0]);
            return fluid == FluidRegistry.WATER;
        }

        private static boolean containsWater(World world, BlockPos pos) {
            if (unavailable || !Loader.isModLoaded((String)"fluidlogged_api")) {
                return false;
            }
            try {
                FluidloggedApi.initialize();
                return FluidloggedApi.containsExternalWater(world, pos);
            }
            catch (LinkageError | ReflectiveOperationException exception) {
                unavailable = true;
                return false;
            }
        }
    }

    static final class PlacementResult {
        final ActionResult<ItemStack> action;
        @Nullable
        final BlockPos spawnPos;

        private PlacementResult(ActionResult<ItemStack> action, @Nullable BlockPos spawnPos) {
            this.action = action;
            this.spawnPos = spawnPos;
        }
    }
}

