/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.block.Block
 *  net.minecraft.block.SoundType
 *  net.minecraft.block.material.Material
 *  net.minecraft.block.state.IBlockState
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.EntityLiving
 *  net.minecraft.entity.EntityLivingBase
 *  net.minecraft.entity.item.EntityBoat
 *  net.minecraft.entity.item.EntityMinecart
 *  net.minecraft.entity.item.EntityTNTPrimed
 *  net.minecraft.entity.player.EntityPlayerMP
 *  net.minecraft.pathfinding.PathNodeType
 *  net.minecraft.util.BlockRenderLayer
 *  net.minecraft.util.EnumFacing
 *  net.minecraft.util.EnumParticleTypes
 *  net.minecraft.util.math.AxisAlignedBB
 *  net.minecraft.util.math.BlockPos
 *  net.minecraft.world.IBlockAccess
 *  net.minecraft.world.World
 */
package xy177.farmersfuturedelight.common.block;

import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xy177.farmersfuturedelight.common.FFDCreativeTab;
import xy177.farmersfuturedelight.common.advancement.FFDAdvancements;
import xy177.farmersfuturedelight.common.registry.FFDBlocks;
import xy177.farmersfuturedelight.common.registry.FFDSounds;

public class BlockHoney
extends Block {
    private static final AxisAlignedBB AABB = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.9375, 0.9375);
    private static final SoundType HONEY_SOUND = new SoundType(1.0f, 1.0f, FFDSounds.HONEY_BLOCK_BREAK, FFDSounds.HONEY_BLOCK_STEP, FFDSounds.HONEY_BLOCK_PLACE, FFDSounds.HONEY_BLOCK_HIT, FFDSounds.HONEY_BLOCK_FALL);

    public BlockHoney() {
        super(Material.field_151571_B);
        this.setRegistryName("farmers_future_delight", "honey_block");
        this.func_149663_c("farmers_future_delight.honey_block");
        this.func_149647_a(FFDCreativeTab.INSTANCE);
        this.func_149711_c(0.0f);
        this.func_149672_a(HONEY_SOUND);
    }

    public AxisAlignedBB func_180646_a(IBlockState blockState, IBlockAccess worldIn, BlockPos pos) {
        return AABB;
    }

    public boolean func_149662_c(IBlockState state) {
        return false;
    }

    public boolean func_149686_d(IBlockState state) {
        return false;
    }

    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.TRANSLUCENT;
    }

    public boolean func_176225_a(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side) {
        if (world.func_180495_p(pos.func_177972_a(side)).func_177230_c() == this) {
            return false;
        }
        return super.func_176225_a(state, world, pos, side);
    }

    public boolean isStickyBlock(IBlockState state) {
        return true;
    }

    public PathNodeType getAiPathNodeType(IBlockState state, IBlockAccess world, BlockPos pos, @Nullable EntityLiving entity) {
        return PathNodeType.DANGER_OTHER;
    }

    public void func_180658_a(World world, BlockPos pos, Entity entity, float fallDistance) {
        entity.func_184185_a(FFDSounds.HONEY_BLOCK_SLIDE, 1.0f, 1.0f);
        if (world.field_72995_K) {
            BlockHoney.spawnParticles(entity, 10);
        }
        entity.func_180430_e(fallDistance, 0.2f);
    }

    public void func_180634_a(World world, BlockPos pos, IBlockState state, Entity entity) {
        if (BlockHoney.isSliding(pos, entity)) {
            if (!world.field_72995_K && entity instanceof EntityPlayerMP) {
                FFDAdvancements.STICKY_SITUATION.trigger((EntityPlayerMP)entity);
            }
            BlockHoney.updateVelocity(entity);
            BlockHoney.slideParticles(world, entity);
        } else {
            entity.field_70159_w *= 0.4;
            entity.field_70179_y *= 0.4;
        }
    }

    private static void updateVelocity(Entity entity) {
        double oldMotionY = BlockHoney.getOldMotionY(entity.field_70181_x);
        if (oldMotionY < -0.13) {
            double factor = -0.05 / oldMotionY;
            entity.field_70159_w *= factor;
            entity.field_70181_x = BlockHoney.getNewMotionY(-0.05);
            entity.field_70179_y *= factor;
        } else {
            entity.field_70181_x = BlockHoney.getNewMotionY(-0.05);
        }
        entity.field_70143_R = 0.0f;
    }

    private static double getOldMotionY(double motionY) {
        return motionY / (double)0.98f + 0.08;
    }

    private static double getNewMotionY(double motionY) {
        return (motionY - 0.08) * (double)0.98f;
    }

    private static boolean isSliding(BlockPos pos, Entity entity) {
        if (entity.field_70122_E || entity.field_70163_u > (double)pos.func_177956_o() + 0.9375 - 1.0E-7 || BlockHoney.getOldMotionY(entity.field_70181_x) >= -0.08) {
            return false;
        }
        double xDistance = Math.abs((double)pos.func_177958_n() + 0.5 - entity.field_70165_t);
        double zDistance = Math.abs((double)pos.func_177952_p() + 0.5 - entity.field_70161_v);
        double edge = 0.4375 + (double)(entity.field_70130_N / 2.0f);
        return xDistance + 1.0E-7 > edge || zDistance + 1.0E-7 > edge;
    }

    private static void slideParticles(World world, Entity entity) {
        if (!BlockHoney.hasSlideParticles(entity)) {
            return;
        }
        if (world.field_73012_v.nextInt(5) == 0) {
            entity.func_184185_a(FFDSounds.HONEY_BLOCK_SLIDE, 1.0f, 1.0f);
        }
        if (world.field_72995_K && world.field_73012_v.nextInt(5) == 0) {
            BlockHoney.spawnParticles(entity, 5);
        }
    }

    private static boolean hasSlideParticles(Entity entity) {
        return entity instanceof EntityLivingBase || entity instanceof EntityMinecart || entity instanceof EntityTNTPrimed || entity instanceof EntityBoat;
    }

    private static void spawnParticles(Entity entity, int count) {
        for (int i = 0; i < count; ++i) {
            entity.field_70170_p.func_175688_a(EnumParticleTypes.BLOCK_CRACK, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, 0.0, 0.0, 0.0, new int[]{Block.func_176210_f((IBlockState)FFDBlocks.HONEY_BLOCK.func_176223_P())});
        }
    }
}

