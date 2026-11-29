/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.Block
 *  net.minecraft.block.Block$EnumOffsetType
 *  net.minecraft.block.BlockBush
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.init.Blocks
 *  net.minecraft.init.MobEffects
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.EnumDifficulty
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 *  net.minecraftforge.common.IPlantable
 */
package xy177.farmersfuturedelight.common.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.IPlantable;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.block.BlockPinkPetals;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDItems;
import xy177.farmersfuturedelight.common.worldgen.FFDLushCaveBlockProvider;

public class BlockFutureFlower
extends BlockBush {
    private static final AxisAlignedBB SHAPE = new AxisAlignedBB(0.3125, 0.0, 0.3125, 0.6875, 0.625, 0.6875);
    private final boolean witherRose;
    private static volatile Block[] effectiveBeeFlowers;

    public BlockFutureFlower(String name, boolean witherRose) {
        this.witherRose = witherRose;
        this.setRegistryName("farmers_future_delight", name);
        this.func_149663_c("farmers_future_delight." + name);
        this.func_149711_c(0.0f);
        this.func_149672_a(SoundType.field_185850_c);
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149675_a(false);
    }

    public boolean func_176196_c(World world, BlockPos pos) {
        return !world.func_180495_p(pos).func_185904_a().func_76224_d() && world.func_180495_p(pos).func_177230_c().func_176200_f((IBlockAccess)world, pos) && this.func_180671_f(world, pos, this.func_176223_P());
    }

    public boolean func_180671_f(World world, BlockPos pos, IBlockState state) {
        IBlockState below = world.func_180495_p(pos.func_177977_b());
        Block support = below.func_177230_c();
        return support == Blocks.field_150349_c || support == Blocks.field_150346_d || support == Blocks.field_150391_bh || support == Blocks.field_150458_ak || FFDLushCaveBlockProvider.get().isMossBlock(below) || FFDLushCaveBlockProvider.get().isRootedDirt(below) || this.witherRose && (support == Blocks.field_150424_aL || support == Blocks.field_150425_aM || support == FFDItems.effectiveBlock(FFDBlocks.SOUL_SOIL)) || support.canSustainPlant(below, (IBlockAccess)world, pos.func_177977_b(), EnumFacing.UP, (IPlantable)this);
    }

    public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess world, BlockPos pos) {
        return SHAPE.func_191194_a(state.func_191059_e(world, pos));
    }

    public AxisAlignedBB func_180640_a(IBlockState state, World world, BlockPos pos) {
        return this.func_185496_a(state, (IBlockAccess)world, pos).func_186670_a(pos);
    }

    public Block.EnumOffsetType func_176218_Q() {
        return Block.EnumOffsetType.XZ;
    }

    public void func_180634_a(World world, BlockPos pos, IBlockState state, Entity entity) {
        PotionEffect effect;
        EntityLivingBase living;
        if (this.witherRose && !world.field_72995_K && world.func_175659_aa() != EnumDifficulty.PEACEFUL && entity instanceof EntityLivingBase && (living = (EntityLivingBase)entity).func_70687_e(effect = new PotionEffect(MobEffects.field_82731_v, 40))) {
            living.func_70690_d(effect);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public static boolean isFlower(Block block) {
        if (block instanceof BlockFutureFlower) return true;
        if (block instanceof BlockPinkPetals) {
            return true;
        }
        if (block.getRegistryName() == null) {
            return false;
        }
        Block[] flowers = effectiveBeeFlowers;
        if (flowers == null) {
            Class<BlockFutureFlower> clazz = BlockFutureFlower.class;
            // MONITORENTER : xy177.farmersfuturedelight.common.block.BlockFutureFlower.class
            flowers = effectiveBeeFlowers;
            if (flowers == null) {
                effectiveBeeFlowers = flowers = new Block[]{FFDItems.effectiveBlock((Block)FFDBlocks.CORNFLOWER), FFDItems.effectiveBlock((Block)FFDBlocks.LILY_OF_THE_VALLEY), FFDItems.effectiveBlock((Block)FFDBlocks.WITHER_ROSE)};
            }
            // MONITOREXIT : clazz
        }
        Block[] blockArray = flowers;
        int n = blockArray.length;
        int n2 = 0;
        while (n2 < n) {
            Block flower = blockArray[n2];
            if (flower == block) {
                return true;
            }
            ++n2;
        }
        return false;
    }

    public void func_180655_c(IBlockState state, World world, BlockPos pos, Random random) {
        if (!this.witherRose) {
            return;
        }
        AxisAlignedBB bounds = this.func_185496_a(state, (IBlockAccess)world, pos);
        for (int attempt = 0; attempt < 3; ++attempt) {
            if (!random.nextBoolean()) continue;
            world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, (double)pos.func_177958_n() + (bounds.field_72340_a + bounds.field_72336_d) * 0.5 + random.nextDouble() / 5.0, (double)pos.func_177956_o() + 0.5 - random.nextDouble(), (double)pos.func_177952_p() + (bounds.field_72339_c + bounds.field_72334_f) * 0.5 + random.nextDouble() / 5.0, 0.0, 0.0, 0.0, new int[0]);
        }
    }
}

