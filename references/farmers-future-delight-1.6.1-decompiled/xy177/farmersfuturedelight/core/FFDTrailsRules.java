/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.BlockDoublePlant
 *  net.minecraft.block.BlockDoublePlant$EnumPlantType
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.properties.IProperty
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.item.EntityItem
 *  net.minecraft.entity.item.EntityMinecart
 *  net.minecraft.entity.item.EntityMinecartChest
 *  net.minecraft.entity.item.EntityMinecartFurnace
 *  net.minecraft.entity.item.EntityMinecartHopper
 *  net.minecraft.entity.item.EntityMinecartTNT
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.Items
 *  net.minecraft.item.Item
 *  net.minecraft.item.ItemStack
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.ForgeHooks
 */
package xy177.farmersfuturedelight.core;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.SoundType;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.item.EntityMinecartChest;
import net.minecraft.entity.item.EntityMinecartFurnace;
import net.minecraft.entity.item.EntityMinecartHopper;
import net.minecraft.entity.item.EntityMinecartTNT;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;
import xy177.farmersfuturedelight.api.WaterloggedBlockApi;
import xy177.farmersfuturedelight.common.block.BlockGlowLichen;
import xy177.farmersfuturedelight.common.block.BlockSculkVein;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.core.FFDGameplayHooks;

public final class FFDTrailsRules {
    private FFDTrailsRules() {
    }

    private static Item combinedMinecart(EntityMinecart cart) {
        Class<?> type = cart.getClass();
        if (type == EntityMinecartChest.class) {
            return Items.field_151108_aI;
        }
        if (type == EntityMinecartFurnace.class) {
            return Items.field_151109_aJ;
        }
        if (type == EntityMinecartHopper.class) {
            return Items.field_151140_bW;
        }
        if (type == EntityMinecartTNT.class) {
            return Items.field_151142_bV;
        }
        return null;
    }

    public static Item minecartDrop(Item original, EntityMinecart cart) {
        Item combined = FFDTrailsRules.combinedMinecart(cart);
        return combined == null ? original : combined;
    }

    public static EntityItem dropMinecartBlock(EntityMinecart cart, ItemStack stack, float offset) {
        return FFDTrailsRules.combinedMinecart(cart) == null ? cart.func_70099_a(stack, offset) : null;
    }

    public static EntityItem dropMinecartBlock(EntityMinecart cart, Item item, int count, float offset) {
        return FFDTrailsRules.combinedMinecart(cart) == null ? cart.func_145778_a(item, count, offset) : null;
    }

    public static void playMuffledWadingStep(Entity entity, BlockPos support) {
        if (!(entity instanceof EntityPlayer) || !entity.field_70122_E || FFDGameplayHooks.isSwimming((EntityPlayer)entity)) {
            return;
        }
        IBlockState floor = entity.field_70170_p.func_180495_p(support);
        if (!(floor.func_177230_c().isAir(floor, (IBlockAccess)entity.field_70170_p, support) || floor.func_185904_a().func_76224_d() && !WaterloggedBlockApi.isWaterlogged((IBlockAccess)entity.field_70170_p, support))) {
            FFDTrailsRules.playBlockStep(entity, support, floor, 0.05f, 0.8f);
        }
    }

    public static boolean playLayeredStep(Entity entity, BlockPos support) {
        boolean combination;
        if (!(entity instanceof EntityPlayer)) {
            return false;
        }
        BlockPos surfacePos = support.func_177984_a();
        IBlockState surface = entity.field_70170_p.func_180495_p(surfacePos);
        Block block = surface.func_177230_c();
        boolean bl = combination = block == Blocks.field_150404_cg || block == Blocks.field_150431_aC || block == FFDBlocks.MOSS_CARPET || block == FFDBlocks.NETHER_SPROUTS || block == FFDBlocks.WARPED_ROOTS || block == FFDBlocks.CRIMSON_ROOTS;
        if (!(combination || block == Blocks.field_150392_bi || block == FFDBlocks.POWDER_SNOW || block instanceof BlockSculkVein || block instanceof BlockGlowLichen || block == FFDBlocks.SMALL_AMETHYST_BUD || block == FFDBlocks.PINK_PETALS)) {
            return false;
        }
        FFDTrailsRules.playBlockStep(entity, surfacePos, surface, 0.15f, 1.0f);
        if (combination) {
            FFDTrailsRules.playBlockStep(entity, support, entity.field_70170_p.func_180495_p(support), 0.05f, 0.8f);
        }
        return true;
    }

    private static void playBlockStep(Entity entity, BlockPos pos, IBlockState state, float volume, float pitch) {
        SoundType sound = state.func_177230_c().getSoundType(state, entity.field_70170_p, pos, entity);
        entity.func_184185_a(sound.func_185844_d(), sound.func_185843_a() * volume, sound.func_185847_b() * pitch);
    }

    public static float getEnchantPower(World world, BlockPos bookshelf, BlockPos table) {
        BlockPos gap = new BlockPos(table.func_177958_n() + (bookshelf.func_177958_n() - table.func_177958_n()) / 2, bookshelf.func_177956_o(), table.func_177952_p() + (bookshelf.func_177952_p() - table.func_177952_p()) / 2);
        return FFDTrailsRules.isEnchantingGap(world, gap) ? ForgeHooks.getEnchantPower((World)world, (BlockPos)bookshelf) : 0.0f;
    }

    private static boolean isEnchantingGap(World world, BlockPos pos) {
        IBlockState state = world.func_180495_p(pos);
        Block block = state.func_177230_c();
        if (block == Blocks.field_150398_cm) {
            BlockDoublePlant.EnumPlantType type = (BlockDoublePlant.EnumPlantType)state.func_185899_b((IBlockAccess)world, pos).func_177229_b((IProperty)BlockDoublePlant.field_176493_a);
            return type == BlockDoublePlant.EnumPlantType.GRASS || type == BlockDoublePlant.EnumPlantType.FERN;
        }
        return block.isAir(state, (IBlockAccess)world, pos) || block == Blocks.field_150355_j || block == Blocks.field_150358_i || block == Blocks.field_150353_l || block == Blocks.field_150356_k || block == Blocks.field_150329_H || block == Blocks.field_150330_I || block == Blocks.field_150480_ab || block == Blocks.field_150431_aC || block == Blocks.field_150395_bd || block == Blocks.field_189881_dj || block == FFDBlocks.LIGHT || block == FFDBlocks.SEAGRASS || block == FFDBlocks.TALL_SEAGRASS || block == FFDBlocks.SOUL_FIRE || block instanceof BlockGlowLichen || block == FFDBlocks.BUBBLE_COLUMN || block == FFDBlocks.WARPED_ROOTS || block == FFDBlocks.NETHER_SPROUTS || block == FFDBlocks.CRIMSON_ROOTS || block == FFDBlocks.HANGING_ROOTS;
    }

    public static void enchantingParticles(World world, BlockPos table, Random random) {
        for (int x = -2; x <= 2; ++x) {
            for (int z = -2; z <= 2; ++z) {
                if (Math.abs(x) != 2 && Math.abs(z) != 2) continue;
                for (int y = 0; y <= 1; ++y) {
                    if (random.nextInt(16) != 0 || !(FFDTrailsRules.getEnchantPower(world, table.func_177982_a(x, y, z), table) > 0.0f)) continue;
                    world.func_175688_a(EnumParticleTypes.ENCHANTMENT_TABLE, (double)table.func_177958_n() + 0.5, (double)table.func_177956_o() + 2.0, (double)table.func_177952_p() + 0.5, (double)((float)x + random.nextFloat()) - 0.5, (double)((float)y - random.nextFloat() - 1.0f), (double)((float)z + random.nextFloat()) - 0.5, new int[0]);
                }
            }
        }
    }
}

