/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Optional
 *  net.minecraft.block.Block
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.stats.StatList
 *  net.minecraft.util.EnumActionResult
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumHand
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.util.math.BlockPos$MutableBlockPos
 *  net.minecraft.world.World
 *  net.minecraft.world.WorldServer
 */
package xy177.farmersfuturedelight.common.block;

import com.google.common.base.Optional;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.block.IWeatheringCopper;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class CopperWeathering {
    private static final float DAILY_ATTEMPT_CHANCE = 0.05688889f;
    private static final int SCAN_DISTANCE = 4;
    private static final Map<Block, Block> NEXT = new IdentityHashMap<Block, Block>();
    private static final Map<Block, Block> PREVIOUS = new IdentityHashMap<Block, Block>();
    private static final Map<Block, Block> WAXED = new IdentityHashMap<Block, Block>();
    private static final Map<Block, Block> UNWAXED = new IdentityHashMap<Block, Block>();

    private CopperWeathering() {
    }

    public static void registerWeatheringSequence(Block ... blocks) {
        int i = 0;
        while (i + 1 < blocks.length) {
            NEXT.put(blocks[i], blocks[i + 1]);
            PREVIOUS.put(blocks[i + 1], blocks[i]);
            ++i;
        }
    }

    public static void registerWaxedPair(Block unwaxed, Block waxed) {
        WAXED.put(unwaxed, waxed);
        UNWAXED.put(waxed, unwaxed);
    }

    public static void rebuildEffectiveMappings() {
        NEXT.clear();
        PREVIOUS.clear();
        WAXED.clear();
        UNWAXED.clear();
        CopperWeathering.registerEffectiveFamily(FFDBlocks.COPPER_BLOCKS, FFDBlocks.WAXED_COPPER_BLOCKS);
        CopperWeathering.registerEffectiveFamily(FFDBlocks.CUT_COPPER_BLOCKS, FFDBlocks.WAXED_CUT_COPPER_BLOCKS);
        CopperWeathering.registerEffectiveFamily((Block[])FFDBlocks.CUT_COPPER_STAIRS, (Block[])FFDBlocks.WAXED_CUT_COPPER_STAIRS);
        CopperWeathering.registerEffectiveFamily((Block[])FFDBlocks.CUT_COPPER_SLABS, (Block[])FFDBlocks.WAXED_CUT_COPPER_SLABS);
        CopperWeathering.registerEffectiveFamily((Block[])FFDBlocks.CUT_COPPER_DOUBLE_SLABS, (Block[])FFDBlocks.WAXED_CUT_COPPER_DOUBLE_SLABS);
        CopperWeathering.registerEffectiveFamily((Block[])FFDBlocks.LIGHTNING_RODS, (Block[])FFDBlocks.WAXED_LIGHTNING_RODS);
        CopperWeathering.registerEffectiveFamily((Block[])FFDBlocks.LIGHTNING_RODS_WATERLOGGED, (Block[])FFDBlocks.WAXED_LIGHTNING_RODS_WATERLOGGED);
    }

    private static void registerEffectiveFamily(Block[] unwaxed, Block[] waxed) {
        for (int index = 0; index < unwaxed.length; ++index) {
            Block effectiveUnwaxed = FFDItems.effectiveBlock(unwaxed[index]);
            Block effectiveWaxed = FFDItems.effectiveBlock(waxed[index]);
            if (FFDItems.isBlockRegistered(unwaxed[index]) && effectiveWaxed != null) {
                WAXED.put(unwaxed[index], effectiveWaxed);
            }
            if (FFDItems.isBlockRegistered(waxed[index]) && effectiveUnwaxed != null) {
                UNWAXED.put(waxed[index], effectiveUnwaxed);
            }
            if (index + 1 >= unwaxed.length) continue;
            Block effectiveNext = FFDItems.effectiveBlock(unwaxed[index + 1]);
            if (FFDItems.isBlockRegistered(unwaxed[index]) && effectiveNext != null) {
                NEXT.put(unwaxed[index], effectiveNext);
            }
            if (!FFDItems.isBlockRegistered(unwaxed[index + 1]) || effectiveUnwaxed == null) continue;
            PREVIOUS.put(unwaxed[index + 1], effectiveUnwaxed);
        }
    }

    public static IBlockState getNext(IBlockState state) {
        return CopperWeathering.transform(state, NEXT.get(state.func_177230_c()));
    }

    public static IBlockState getPrevious(IBlockState state) {
        return CopperWeathering.transform(state, PREVIOUS.get(state.func_177230_c()));
    }

    public static IBlockState getWaxed(IBlockState state) {
        return CopperWeathering.transform(state, WAXED.get(state.func_177230_c()));
    }

    public static IBlockState getUnwaxed(IBlockState state) {
        return CopperWeathering.transform(state, UNWAXED.get(state.func_177230_c()));
    }

    public static IBlockState getFirst(IBlockState state) {
        Block first = state.func_177230_c();
        Block previous = PREVIOUS.get(first);
        while (previous != null) {
            first = previous;
            previous = PREVIOUS.get(first);
        }
        return CopperWeathering.transform(state, first);
    }

    public static boolean isWaxed(Block block) {
        return UNWAXED.containsKey(block);
    }

    public static EnumActionResult tryWax(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing facing) {
        EnumFacing editFace;
        ItemStack stack = player.func_184586_b(hand);
        IBlockState waxedState = CopperWeathering.getWaxed(world.func_180495_p(pos));
        if (waxedState == null) {
            return EnumActionResult.PASS;
        }
        EnumFacing enumFacing = editFace = facing == null ? EnumFacing.UP : facing;
        if (!player.func_175151_a(pos, editFace, stack)) {
            return EnumActionResult.FAIL;
        }
        if (!world.field_72995_K) {
            world.func_180501_a(pos, waxedState, 11);
            world.func_184133_a(null, pos, FFDSounds.HONEYCOMB_WAX_ON, SoundCategory.BLOCKS, 1.0f, 1.0f);
            CopperWeathering.spawnWaxOnParticles(world, pos);
            if (!player.field_71075_bZ.field_75098_d) {
                stack.func_190918_g(1);
            }
            player.func_71029_a(StatList.func_188057_b((Item)stack.func_77973_b()));
            if (player instanceof EntityPlayerMP) {
                FFDAdvancements.WAX_ON.trigger((EntityPlayerMP)player);
            }
        }
        return EnumActionResult.SUCCESS;
    }

    public static void spawnWaxOnParticles(World world, BlockPos pos) {
        if (world instanceof WorldServer) {
            ((WorldServer)world).func_175739_a(EnumParticleTypes.VILLAGER_HAPPY, (double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.5, (double)pos.func_177952_p() + 0.5, 7, 0.35, 0.35, 0.35, 0.02, new int[0]);
        }
    }

    public static void spawnBlockParticles(World world, BlockPos pos, IBlockState state) {
        if (world instanceof WorldServer) {
            ((WorldServer)world).func_175739_a(EnumParticleTypes.BLOCK_DUST, (double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.5, (double)pos.func_177952_p() + 0.5, 9, 0.35, 0.35, 0.35, 0.05, new int[]{Block.func_176210_f((IBlockState)state)});
        }
    }

    public static void spawnLightningCleanParticles(World world, BlockPos pos) {
        if (world instanceof WorldServer) {
            ((WorldServer)world).func_175739_a(EnumParticleTypes.FIREWORKS_SPARK, (double)pos.func_177958_n() + 0.5, (double)pos.func_177956_o() + 0.5, (double)pos.func_177952_p() + 0.5, 5, 0.35, 0.35, 0.35, 0.02, new int[0]);
        }
    }

    public static void tryWeather(World world, BlockPos pos, IBlockState state, Random random) {
        IBlockState next;
        float modifier;
        if (world.field_72995_K || random.nextFloat() >= 0.05688889f || !(state.func_177230_c() instanceof IWeatheringCopper)) {
            return;
        }
        IWeatheringCopper copper = (IWeatheringCopper)state.func_177230_c();
        if (copper.isWaxed() || copper.getWeatherState() == WeatherState.OXIDIZED) {
            return;
        }
        int ownAge = copper.getWeatherState().ordinal();
        int sameAgeCount = 0;
        int olderCount = 0;
        BlockPos min = pos.func_177982_a(-4, -4, -4);
        BlockPos max = pos.func_177982_a(4, 4, 4);
        for (BlockPos.MutableBlockPos nearby : BlockPos.func_177975_b((BlockPos)min, (BlockPos)max)) {
            IWeatheringCopper nearbyCopper;
            Block nearbyBlock;
            if (nearby.equals((Object)pos) || CopperWeathering.manhattanDistance(pos, (BlockPos)nearby) > 4 || !((nearbyBlock = world.func_180495_p((BlockPos)nearby).func_177230_c()) instanceof IWeatheringCopper) || (nearbyCopper = (IWeatheringCopper)nearbyBlock).isWaxed()) continue;
            int nearbyAge = nearbyCopper.getWeatherState().ordinal();
            if (nearbyAge < ownAge) {
                return;
            }
            if (nearbyAge > ownAge) {
                ++olderCount;
                continue;
            }
            ++sameAgeCount;
        }
        float chance = (float)(olderCount + 1) / (float)(olderCount + sameAgeCount + 1);
        float f = modifier = copper.getWeatherState() == WeatherState.UNAFFECTED ? 0.75f : 1.0f;
        if (random.nextFloat() < chance * chance * modifier && (next = CopperWeathering.getNext(state)) != null) {
            world.func_180501_a(pos, next, 3);
        }
    }

    private static int manhattanDistance(BlockPos first, BlockPos second) {
        return Math.abs(first.func_177958_n() - second.func_177958_n()) + Math.abs(first.func_177956_o() - second.func_177956_o()) + Math.abs(first.func_177952_p() - second.func_177952_p());
    }

    private static IBlockState transform(IBlockState state, Block target) {
        if (target == null) {
            return null;
        }
        IBlockState result = target.func_176223_P();
        block0: for (IProperty sourceProperty : state.func_177227_a()) {
            for (IProperty targetProperty : result.func_177227_a()) {
                if (!targetProperty.func_177701_a().equals(sourceProperty.func_177701_a())) continue;
                result = CopperWeathering.copyProperty(result, state, sourceProperty, targetProperty);
                continue block0;
            }
        }
        return result;
    }

    private static IBlockState copyProperty(IBlockState target, IBlockState source, IProperty sourceProperty, IProperty targetProperty) {
        Comparable value = source.func_177229_b(sourceProperty);
        Optional parsed = targetProperty.func_185929_b(sourceProperty.func_177702_a(value));
        return parsed.isPresent() ? target.func_177226_a(targetProperty, (Comparable)parsed.get()) : target;
    }

    public static enum WeatherState {
        UNAFFECTED,
        EXPOSED,
        WEATHERED,
        OXIDIZED;

    }
}

