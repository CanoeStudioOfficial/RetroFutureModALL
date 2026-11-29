/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.SoundCategory
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.World
 *  net.minecraftforge.fml.common.ObfuscationReflectionHelper
 */
package xy177.farmersfuturedelight.common;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public final class FFDGrowthSounds {
    private FFDGrowthSounds() {
    }

    public static void initialize() {
        for (Block crop : new Block[]{Blocks.field_150464_aj, Blocks.field_150459_bM, Blocks.field_150469_bN, Blocks.field_185773_cZ}) {
            ObfuscationReflectionHelper.setPrivateValue(Block.class, (Object)crop, (Object)FFDSounds.CROP, (String)"field_149762_H");
        }
        for (Block stem : new Block[]{Blocks.field_150393_bb, Blocks.field_150394_bc}) {
            ObfuscationReflectionHelper.setPrivateValue(Block.class, (Object)stem, (Object)FFDSounds.HARD_CROP, (String)"field_149762_H");
        }
        ObfuscationReflectionHelper.setPrivateValue(Block.class, (Object)Blocks.field_150388_bm, (Object)FFDSounds.NETHER_WART, (String)"field_149762_H");
    }

    public static boolean onPlant(boolean placed, World world, BlockPos soil, EntityPlayer player) {
        if (placed) {
            BlockPos pos = soil.func_177984_a();
            IBlockState state = world.func_180495_p(pos);
            SoundType sound = state.func_177230_c().getSoundType(state, world, pos, (Entity)player);
            world.func_184133_a(player, pos, sound.func_185841_e(), SoundCategory.BLOCKS, (sound.func_185843_a() + 1.0f) / 2.0f, sound.func_185847_b() * 0.8f);
        }
        return placed;
    }

    public static boolean onBonemeal(boolean success, World world, BlockPos pos) {
        if (success && !world.field_72995_K) {
            world.func_184133_a(null, pos, FFDSounds.BONE_MEAL_USE, SoundCategory.BLOCKS, 1.0f, 1.0f);
        }
        return success;
    }
}

